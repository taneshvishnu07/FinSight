# FinSight: A Multi-Agent AI System for Financial Behaviour Analysis & Hidden Cost Detection

FinSight is a web-based personal financial analysis system developed as a final-year software engineering project. It helps users understand their spending behaviour by combining transaction classification, behavioural analysis, subscription detection, unusual-spending detection, expense forecasting, personalised recommendations, and financial alerts in one application.

Rather than focusing only on recording transactions, FinSight analyses patterns across a user's transaction history and financial profile to highlight spending behaviour that may otherwise be difficult to notice.

## Main Features

- Landing page, registration, and login
- Financial profile with Student, Employee, and Others occupation categories
- Separate monthly budget settings for each month
- CSV transaction upload with a minimum three-month transaction history
- Transaction classification using a trained TF-IDF/Logistic Regression model
- Spending behaviour analysis using K-Means clustering
- Recurring subscription detection
- Unusual spending detection using Isolation Forest
- Short-term expense forecasting using a Random Forest-based model
- Personalised recommendations with recommendation-basis labels and priority levels
- Financial alerts with an alert notification on the dashboard
- Financial health overview with score, status, and explanation of contributing factors
- Dashboard with spending summaries and month-to-month comparisons
- Financial Report with charts, forecasts, key insights, and priority insights
- User Guide for first-time users
- Profile and Settings with financial-profile and password updates

## Technology Stack

### Backend

- Java 21
- Spring Boot 3.5.4
- Spring Data JPA / Hibernate
- Spring Security with JWT
- MySQL
- Maven
- REST APIs

### AI Service

- Python 3.11
- FastAPI
- Uvicorn
- pandas
- NumPy
- scikit-learn
- joblib
- Pydantic
- Trained transaction-classification model stored in `backend/ai-service/models/`

### Frontend

- HTML5
- CSS3
- JavaScript
- Chart.js
- Bootstrap Icons

## System Architecture

FinSight uses a separated backend and AI-service architecture. The Spring Boot backend manages authentication, user profiles, transaction storage, analysis workflows, API endpoints, and the web interface. The Python FastAPI service provides the specialised AI processing components.

```text
User
  |
  v
FinSight Web Interface
  |
  v
Spring Boot Backend
  |----------------------|
  |                      |
  v                      v
MySQL Database       Python AI Service
                     |
                     +-- Transaction Classification
                     +-- Spending Behaviour Analysis
                     +-- Subscription Detection
                     +-- Unusual Spending Detection
                     +-- Expense Forecasting
                     +-- Recommendation Generation
```

## Multi-Agent AI Components

### Transaction Classification Agent

Classifies transaction descriptions into financial categories using a TF-IDF and Logistic Regression pipeline. The trained model is stored as `transaction_classifier.joblib`.

### Spending Behaviour Analysis Agent

Examines spending patterns, category totals, and month-to-month changes. K-Means clustering groups expenses to identify meaningful spending behaviour.

### Subscription Detection Agent

Detects recurring payments by checking payment intervals, amount stability, and recurrence, and identifies subscriptions that may require review. Categories that are normally recurring household or lifestyle expenses are treated separately from true subscriptions.

### Financial Forecasting Agent

Uses historical monthly expenses to estimate upcoming spending. A Random Forest model combined with a trend component is used when at least three months of data are available, and a weighted moving average is used otherwise.

### Unusual Spending Detection Agent

Identifies unusual transactions using Isolation Forest, while excluding categories treated as essential payments by the project rules. Each detected transaction includes a severity level and a short reason.

### Recommendation Generation Agent

Generates recommendations using transaction behaviour, financial-profile information, monthly budgets, savings patterns, subscriptions, and other analysis results. Each recommendation includes a priority level (high, medium, or low) and an indication of the main basis used to generate it.

## Project Structure

```text
FinSight/
├── .gitignore
├── README.md
├── backend/
│   ├── .env.example
│   ├── .gitignore
│   ├── .gitattributes
│   ├── pom.xml
│   ├── mvnw
│   ├── mvnw.cmd
│   ├── .mvn/
│   │   └── wrapper/
│   ├── ai-service/
│   │   ├── app/
│   │   │   ├── anomaly/
│   │   │   ├── behaviour/
│   │   │   ├── classification/
│   │   │   ├── forecasting/
│   │   │   ├── recommendation/
│   │   │   ├── subscription/
│   │   │   ├── data_loader.py
│   │   │   └── main.py
│   │   ├── data/
│   │   ├── models/
│   │   ├── tests/
│   │   ├── env.example
│   │   └── requirements.txt
│   ├── database/
│   │   ├── README.md
│   │   └── monthly_budgets_reconstruct.sql
│   └── src/main/
│       ├── java/com/finsight/backend/
│       └── resources/static/
└── test-data/
    ├── student_transactions_3_months.csv
    ├── employee_transactions_3_months.csv
    └── others_transactions_3_months.csv
```

Generated files such as Maven `target/`, Python `__pycache__/`, IDE metadata, and local environment files should not be committed to the project repository.

## Prerequisites

Install the following before running FinSight locally:

- JDK 21
- MySQL 8.x
- Python 3.11
- A Python virtual environment or Conda environment

Maven does not need to be installed separately because the project includes the Maven Wrapper.

## Local Database Setup

Make sure MySQL is running on `localhost:3306`. The development configuration connects to a database named `finsight` and creates it automatically if it does not exist. You can also create it manually:

```sql
CREATE DATABASE finsight;
```

The development configuration uses Hibernate schema updates to create or update the required tables when the application starts.

The SQL file `backend/database/monthly_budgets_reconstruct.sql` is provided only for repairing an older database structure when required. See `backend/database/README.md` for details.

## Local AI Service Setup

Open a terminal in `backend/ai-service` and install the Python dependencies:

```powershell
pip install -r requirements.txt
```

Start the AI service:

```powershell
python -m uvicorn app.main:app --host 127.0.0.1 --port 8000
```

The AI service health endpoint is:

```text
http://127.0.0.1:8000/health
```

To run the AI service tests:

```powershell
python -m pytest tests
```

## Local Spring Boot Setup

Configure the required environment variables before starting the backend:

```text
DB_USERNAME=your_mysql_username
DB_PASSWORD=your_mysql_password
JWT_SECRET=your_long_random_base64_secret
JWT_EXPIRATION=86400000
FINSIGHT_AI_SERVICE_URL=http://127.0.0.1:8000
SPRING_PROFILES_ACTIVE=dev
```

A template is provided in `backend/.env.example`. `JWT_SECRET` must be a Base64 string, and you can generate one with `openssl rand -base64 32` (macOS/Linux) or the PowerShell command below. `JWT_EXPIRATION`, `FINSIGHT_AI_SERVICE_URL` and `SPRING_PROFILES_ACTIVE` are optional because they have defaults.

```powershell
[Convert]::ToBase64String((1..32 | ForEach-Object { Get-Random -Maximum 256 }))
```

Never commit real secrets to the repository.

Then open another terminal:

```powershell
cd backend
.\mvnw.cmd clean spring-boot:run
```

Open the application at:

```text
http://localhost:8080
```

For a production deployment, activate the `prod` profile and provide `DATABASE_URL`, `DATABASE_USERNAME`, `DATABASE_PASSWORD`, `JWT_SECRET`, and `FINSIGHT_AI_SERVICE_URL`.

## Recommended Test Flow

Use one of the included three-month CSV files to test the complete workflow:

```text
Register
  -> Login
  -> Financial Profile
  -> Set monthly budgets
  -> Upload 3-month CSV
  -> Start Analysis
  -> View Analysis
  -> Financial Report
  -> Dashboard
  -> Transactions
  -> Subscription
  -> Unusual Spending
  -> Recommendation
  -> Alerts
```

The included student, employee, and others datasets cover April, May, and June 2026 and contain different spending patterns for testing the analysis features.

## Data Input Scope

The current version accepts transaction data through CSV upload and requires at least three months of transaction history for analysis. A sample file with the expected columns is available from the Transactions page (`sample-transactions-template.csv`).

The required CSV columns are `Date`, `Description`, and `Amount`. The optional columns are `Type`, `Category`, and `Payment Method`.

The included `transaction_classifier.joblib` model is required by the transaction-classification component and is therefore kept in the project.

## Author

**Tanesh Vishnu**

## Disclaimer

FinSight is an academic software project developed for educational and demonstration purposes. Its analysis, forecasts, recommendations, and alerts are generated from the available transaction data and user-provided financial profile information and should not be treated as professional financial advice.
