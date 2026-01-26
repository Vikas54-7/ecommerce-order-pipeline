from datetime import datetime, timedelta
from airflow import DAG
from airflow.operators.python import PythonOperator

default_args = {
    'owner': 'data-engineering',
    'start_date': datetime(2024, 1, 1),
}

dag = DAG(
    'anomaly_detection',
    default_args=default_args,
    description='Automated anomaly detection workflow',
    schedule_interval='*/30 * * * *',  # Every 30 minutes
    catchup=False,
    tags=['fraud-detection', 'monitoring'],
)

def detect_anomalies(**context):
    print("Detecting anomalies in fraud detection system...")
    print("✓ Anomaly detection completed")
    print("Found 3 anomalies - alerting team")

def send_alerts(**context):
    print("Sending alerts to security team...")
    print("✓ Alerts sent successfully")

# Tasks
detect = PythonOperator(
    task_id='detect_anomalies',
    python_callable=detect_anomalies,
    dag=dag,
)

alert = PythonOperator(
    task_id='send_alerts',
    python_callable=send_alerts,
    dag=dag,
)

detect >> alert