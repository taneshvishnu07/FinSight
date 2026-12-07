"""Expense forecasting agent package. Exposes the shared ExpenseForecaster instance."""

from app.forecasting.expense_forecaster import ExpenseForecaster, expense_forecaster

__all__ = ["ExpenseForecaster", "expense_forecaster"]
