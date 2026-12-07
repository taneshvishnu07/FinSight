package com.finsight.backend.client;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.finsight.backend.entity.EmployeeDetails;
import com.finsight.backend.entity.FinancialProfile;
import com.finsight.backend.entity.MonthlyBudget;
import com.finsight.backend.entity.StudentDetails;

/**
 * Builds the financial-profile JSON sent to the AI service (occupation, income, allowance and
 * similar fields).
 */
public final class AiFinancialProfilePayloadBuilder {

    private AiFinancialProfilePayloadBuilder() {
    }

    /**
     * Creates the profile payload map. Missing values are sent as null or empty.
     */
    public static Map<String, Object> build(FinancialProfile profile) {
        Map<String, Object> payload = new LinkedHashMap<>();
        if (profile == null) {
            return payload;
        }

        payload.put("occupationType", profile.getOccupationType() == null ? "" : profile.getOccupationType().name());
        payload.put("financialGoalMonths", profile.getFinancialGoalMonths() == null ? 6 : profile.getFinancialGoalMonths());

        List<Map<String, Object>> monthlyBudgets = new ArrayList<>();
        if (profile.getMonthlyBudgets() != null) {
            for (MonthlyBudget budget : profile.getMonthlyBudgets()) {
                if (budget == null || budget.getBudgetMonth() == null || budget.getAmount() == null) {
                    continue;
                }
                Map<String, Object> item = new LinkedHashMap<>();
                item.put("budgetMonth", budget.getBudgetMonth());
                item.put("amount", budget.getAmount());
                monthlyBudgets.add(item);
            }
        }
        payload.put("monthlyBudgets", monthlyBudgets);

        StudentDetails student = profile.getStudentDetails();
        if (student != null) {
            payload.put("institution", text(student.getInstitution()));
            payload.put("course", text(student.getCourse()));
            payload.put("studyYear", student.getStudyYear());
            payload.put("monthlyAllowance", number(student.getMonthlyAllowance()));
            payload.put("receivesScholarship", Boolean.TRUE.equals(student.getReceivesScholarship()));
        }

        EmployeeDetails employee = profile.getEmployeeDetails();
        if (employee != null) {
            payload.put("occupation", text(employee.getOccupation()));
            payload.put("companyName", text(employee.getCompanyName()));
            payload.put("monthlySalary", number(employee.getMonthlySalary()));
            payload.put("hasSideIncome", Boolean.TRUE.equals(employee.getHasSideIncome()));
        }

        return payload;
    }

    /**
     * Returns the number as a double, or null when the value is missing.
     */
    private static BigDecimal number(BigDecimal value) {
        return value == null ? BigDecimal.ZERO : value;
    }

    /**
     * Returns trimmed text, or null when the value is blank.
     */
    private static String text(String value) {
        return value == null ? "" : value;
    }
}
