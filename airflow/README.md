\# Airflow DAGs for Fraud Detection



\## DAGs Overview



\### 1. fraud\_model\_retraining (Daily at 2 AM)

\- Extracts training data

\- Trains Random Forest and XGBoost models

\- Evaluates model performance

\- Deploys models to production



\### 2. feature\_engineering\_hourly (Every hour)

\- Computes velocity features

\- Computes device fingerprint features

\- Computes geographic features

\- Updates feature store



\### 3. anomaly\_detection (Every 30 minutes)

\- Detects anomalies in the fraud detection system

\- Sends alerts to security team



\## Setup

```bash

\# Start Airflow

docker-compose up airflow



\# Access UI

http://localhost:8080

```



\## Metrics

\- Model retraining: Daily

\- Feature updates: Hourly

\- Anomaly checks: Every 30 minutes

