"""
FinSight AI service (FastAPI).

The Spring Boot backend calls these endpoints over HTTP. Each endpoint hands the
transactions to one
agent and returns that agent's result as JSON. Run locally with:
python -m uvicorn app.main:app --host 127.0.0.1 --port 8000
"""

from __future__ import annotations

from typing import Any

from fastapi import Body, FastAPI
from pydantic import BaseModel, Field

from app.behaviour.behaviour_analyzer import behaviour_analyzer
from app.classification.transaction_classifier import transaction_classifier
from app.forecasting.expense_forecaster import expense_forecaster
from app.anomaly.unusual_spending_detector import unusual_spending_detector
from app.subscription.subscription_detector import subscription_detector
from app.recommendation.recommendation_agent import recommendation_agent
from app.alert.alert_agent import alert_agent

app = FastAPI(title="FinSight AI Service", version="1.0.0")


def _as_dict(payload: Any) -> dict[str, Any]:
    """Returns the payload if it is a dictionary, otherwise an empty dictionary."""
    if isinstance(payload, dict):
        return payload
    return {}


def _transactions(payload: Any) -> list[dict[str, Any]]:
    """
    Extracts the list of transaction dictionaries from the request body. The body can be a
    plain list or an object with a 'transactions' key.
    """
    if isinstance(payload, list):
        return [item for item in payload if isinstance(item, dict)]
    if isinstance(payload, dict):
        values = payload.get("transactions", [])
        if isinstance(values, list):
            return [item for item in values if isinstance(item, dict)]
    return []


def _analysis_payload(payload: Any) -> dict[str, Any]:
    """
    Returns the request body as a dictionary (transactions, profile, subscription and
    anomaly results).
    """
    return _as_dict(payload)


class TransactionRequest(BaseModel):
    """Request body that only contains transactions."""
    transactions: list[dict[str, Any]] = Field(default_factory=list)


class ForecastRequest(BaseModel):
    """
    Request body for the forecast: transactions and how many months to forecast (1 to 12).
    """
    transactions: list[dict[str, Any]] = Field(default_factory=list)
    monthsAhead: int = Field(default=1, ge=1, le=12)


class AnalysisRequest(BaseModel):
    """
    Request body for recommendations and alerts: transactions, the financial profile, and
    the subscription and anomaly results.
    """
    transactions: list[dict[str, Any]] = Field(default_factory=list)
    financialProfile: dict[str, Any] = Field(default_factory=dict)
    subscriptionAnalysis: dict[str, Any] = Field(default_factory=dict)
    anomalyAnalysis: dict[str, Any] = Field(default_factory=dict)


@app.get("/health")
def health() -> dict[str, str]:
    """
    Health check. The backend calls this before an analysis to make sure the AI service is
    running.
    """
    return {"status": "UP", "service": "finsight-ai-service"}


@app.post("/api/classification")
def classify_transactions(payload: Any = Body(default=None)) -> dict[str, Any]:
    """Classification agent: assigns a category to each transaction description."""
    return transaction_classifier.classify(_transactions(payload))


@app.post("/api/behaviour-analysis")
def analyse_behaviour(payload: Any = Body(default=None)) -> dict[str, Any]:
    """Behaviour agent: category totals and spending clusters."""
    return behaviour_analyzer.analyze(_transactions(payload))


@app.post("/api/forecast")
def forecast_expenses(payload: Any = Body(default=None)) -> dict[str, Any]:
    """Forecasting agent: expected expenses for the next monthsAhead months."""
    data = _as_dict(payload)
    months_ahead = data.get("monthsAhead", 1)
    try:
        months_ahead = max(int(months_ahead), 1)
    except (TypeError, ValueError):
        months_ahead = 1
    return expense_forecaster.forecast(_transactions(payload), months_ahead)


@app.post("/api/unusual-spending")
def detect_unusual_spending(payload: Any = Body(default=None)) -> dict[str, Any]:
    """Anomaly agent: finds unusually large discretionary expenses."""
    return unusual_spending_detector.detect(_transactions(payload))


@app.post("/api/subscriptions")
def detect_subscriptions(payload: Any = Body(default=None)) -> dict[str, Any]:
    """Subscription agent: finds recurring monthly subscription payments."""
    return subscription_detector.detect(_transactions(payload))


@app.post("/api/recommendations")
def generate_recommendations(payload: Any = Body(default=None)) -> dict[str, Any]:
    """
    Recommendation agent: personalised suggestions from transactions, profile, subscriptions
    and anomalies.
    """
    data = _analysis_payload(payload)
    return recommendation_agent.generate(
        _transactions(payload),
        data.get("subscriptionAnalysis") or {},
        data.get("anomalyAnalysis") or {},
        data.get("financialProfile") or {},
    )


@app.post("/api/alerts")
def generate_alerts(payload: Any = Body(default=None)) -> dict[str, Any]:
    """Alert agent: warnings about budgets, savings, unusual purchases and subscriptions."""
    data = _analysis_payload(payload)
    return alert_agent.generate(
        _transactions(payload),
        data.get("subscriptionAnalysis") or {},
        data.get("anomalyAnalysis") or {},
        data.get("financialProfile") or {},
    )
