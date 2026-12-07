/* FinSight File Notes: Loads alerts and controls the persistent alert popup shown across the application. */
/** Alert helpers shared by the Alerts page and the popup that appears on every page. Alerts are created
 * on the server during the analysis, and this file only displays them.
 */
window.FinSightAlerts={
 // Sort order: CRITICAL, HIGH, MEDIUM, LOW; newest first within the same level.
 /** Sort order: CRITICAL, HIGH, MEDIUM, LOW, with the newest first inside the same level. */
 bySeverity(a,b){
   const rank={CRITICAL:0,HIGH:1,MEDIUM:2,LOW:3};
   const r=x=>rank[String(x?.severity||"LOW").toUpperCase()]??4;
   return r(a)-r(b)||(new Date(b?.createdAt||0)-new Date(a?.createdAt||0))||0;
 },
 // Maps an alert to the page where the user can act on it.
 /** Chooses the page the alert's action button opens (for example unusual spending alerts open the
  * Unusual Transactions page).
  */
 actionFor(x){
   const type=String(x?.type||"").toUpperCase(),title=String(x?.title||"").toLowerCase();
   if(type==="UNUSUAL_SPENDING"||title.includes("unusual"))return {href:"unusual-spending.html",label:"Review transactions",icon:"bi-exclamation-triangle"};
   if(type==="SUBSCRIPTION"||title.includes("subscription")||title.includes("recurring"))return {href:"subscriptions.html",label:"Review recurring payments",icon:"bi-repeat"};
   if(type==="BUDGET"&&title.includes("monthly budget"))return {href:"profile.html",label:"Review budget",icon:"bi-wallet2"};
   if(title.includes("income"))return {href:"transactions.html#allTransactions",label:"Check transactions",icon:"bi-receipt"};
   if(type==="BUDGET"||type==="LOW_BALANCE"||type==="FINANCIAL_GOAL"||title.includes("savings")||title.includes("spending"))return {href:"recommendations.html",label:"View recommendations",icon:"bi-lightbulb"};
   return {href:"report.html",label:"View report",icon:"bi-bar-chart"};
 },
 getDismissed(){try{return new Set(JSON.parse(localStorage.getItem("finsight_dismissed_alert_ids")||"[]").map(String));}catch{return new Set();}},
 saveDismissed(s){localStorage.setItem("finsight_dismissed_alert_ids",JSON.stringify([...s].slice(-300)));},
 getDismissedAnalyses(){try{return new Set(JSON.parse(localStorage.getItem("finsight_dismissed_robot_analyses")||"[]").map(String));}catch{return new Set();}},
 saveDismissedAnalysis(id){if(id==null)return;const s=this.getDismissedAnalyses();s.add(String(id));localStorage.setItem("finsight_dismissed_robot_analyses",JSON.stringify([...s].slice(-100)));},
 /** Loads the alerts of an upload (the latest upload when none is given). Returns an empty list while an analysis is running. */
 async get(uploadId){
   if(isAnalysisRunning())return {alerts:[],unreadCount:0};
   const id=uploadId||await resolveLatestUploadId();
   if(!id)return {alerts:[],unreadCount:0};
   return API.getAlerts(id);
 },
 /** Shows the alert popup (the assistant) on app pages when there are alerts the user has not
  * dismissed.
  */
 async showOnDashboard(){
   const appPages=["dashboard.html","transactions.html","report.html","subscriptions.html","unusual-spending.html","recommendations.html","alerts.html"];
   const currentPage=location.pathname.split("/").pop()||"dashboard.html";
   if(!appPages.includes(currentPage))return;

   const mount=qs("#robotAlertMount");
   if(!mount)return;

   // The popup is tied to the latest completed analysis. A new analysis starts
   // a new popup lifecycle; X, Later, and View alerts dismiss it for that analysis.
   const requestedUploadId=Number(localStorage.getItem("finsight_robot_alert_upload_id")||latestUploadIdFromStorage());
   if(!requestedUploadId)return;

   let data=null;
   try{
     data=await this.get(requestedUploadId);
   }catch(e){
     console.warn("Alert popup",e);
     return;
   }

   try{
     const dismissed=this.getDismissed();
     const lastAnalysis=(()=>{try{return JSON.parse(localStorage.getItem("finsight_last_analysis")||"null");}catch{return null;}})();
     const analysisId=data?.analysisId ?? lastAnalysis?.analysisId;
     const allItems=Array.isArray(data?.alerts)?data.alerts:[];
     const items=allItems.filter(x=>x && String(x.type||"").toUpperCase()!=="LARGE_TRANSACTION" && x.id!=null && !dismissed.has(String(x.id))).sort(FinSightAlerts.bySeverity);
     if(!items.length)return;
     if(analysisId!=null && this.getDismissedAnalyses().has(String(analysisId)))return;

     const count=items.length;
     mount.innerHTML=`<aside class="robot-alert" role="dialog" aria-live="polite" aria-label="FinSight financial alerts">
       <button class="robot-close" id="closeRobot" aria-label="Close alert popup">×</button>
       <span class="robot-avatar" aria-hidden="true"><i class="bi bi-exclamation-triangle-fill"></i></span>
       <div class="robot-copy">
         <h3>You have ${count} alert${count===1?"":"s"}</h3>
         <p>FinSight found ${count===1?"something":"some items"} worth checking in your latest analysis.</p>
         <div class="robot-actions"><a href="alerts.html" id="viewRobotAlerts">View alerts</a><button id="dismissRobot" type="button">Later</button></div>
       </div>
     </aside>`;

     const dismiss=()=>{
       items.forEach(x=>dismissed.add(String(x.id)));
       this.saveDismissed(dismissed);
       this.saveDismissedAnalysis(analysisId);
       localStorage.removeItem("finsight_show_robot_alert");
       mount.replaceChildren();
     };
     qs("#closeRobot")?.addEventListener("click",dismiss);
     qs("#dismissRobot")?.addEventListener("click",dismiss);
     qs("#viewRobotAlerts")?.addEventListener("click",()=>dismiss());
   }catch(e){console.warn("Alert popup",e);}
 },
 /** Draws the Alerts page: sorted alerts, action buttons and the Mark read buttons. */
 async initPage(){
   const mount=qs("#alertPageList");
   if(!mount)return;
   if(isAnalysisRunning()){showAnalysisPendingPage();return;}
   try{
     const id=await resolveLatestUploadId();
     if(!id){mount.innerHTML="<p class='muted'>Upload transactions to start receiving alerts.</p>";return;}
     const data=await API.getAlerts(id),list=(data.alerts||[]).filter(x=>String(x.type||"").toUpperCase()!=="LARGE_TRANSACTION").sort(FinSightAlerts.bySeverity);
     qs("#readAllAlerts")?.classList.toggle("hidden",list.every(x=>x.isRead));
     mount.innerHTML=list.map(x=>`<div class="alert-item ${x.isRead?"read":""}"><div class="left"><div class="item-icon"><i class="bi bi-bell"></i></div><div><h3>${esc(prettyText(x.title||prettyLabel(x.type)||"Financial alert"))}</h3><p>${esc(prettyText(x.message||""))}</p><small class="muted">${esc(formatDateTime(x.createdAt))}</small><div class="alert-action-row">${(a=>`<a class="alert-action-btn" href="${esc(a.href)}"><i class="bi ${esc(a.icon)}"></i>${esc(a.label)}<i class="bi bi-arrow-right"></i></a>`)(this.actionFor(x))}</div></div></div><div class="item-value"><small class="severity ${String(x.severity||"LOW").toLowerCase()}">${esc(x.severity||"LOW")}</small><div class="alert-actions">${!x.isRead?`<button class="btn btn-light mark-read" data-alert="${esc(x.id)}">Mark read</button>`:""}</div></div></div>`).join("")||"<p class='muted'>You're all clear. No active alerts.</p>";
     qsa(".mark-read").forEach(b=>b.addEventListener("click",async()=>{try{await API.markAlertRead(id,Number(b.dataset.alert));await this.initPage();}catch(e){alert(e.message);}}));
     qs("#readAllAlerts")?.addEventListener("click",async()=>{try{await API.markAllAlertsRead(id);await this.initPage();}catch(e){alert(e.message);}});
   }catch(e){mount.innerHTML=`<p class='muted error-text'>${esc(e.message)}</p>`;}
 }
};
document.addEventListener("DOMContentLoaded",()=>{
  window.FinSightAlerts?.initPage();
  window.FinSightAlerts?.showOnDashboard();
});
