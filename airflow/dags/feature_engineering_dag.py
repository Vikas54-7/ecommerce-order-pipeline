from datetime import datetime, timedelta
from airflow import DAG
from airflow.operators.python import PythonOperator

default_args = {
    'owner': 'data-engineering',
    'start_date': datetime(2024, 1, 1),
    'retries': 1,
    'retry_delay': timedelta(minutes=2),
}

dag = DAG(
    'feature_engineering_hourly',
    default_args=default_args,
    description='Hourly feature engineering for fraud detection',
    schedule_interval='0 * * * *',  # Every hour
    catchup=False,
    tags=['fraud-detection', 'features'],
)

def compute_velocity_features(**context):
    print("Computing velocity features...")
    print("✓ Velocity features computed")

def compute_device_features(**context):
    print("Computing device fingerprint features...")
    print("✓ Device features computed")

def compute_geo_features(**context):
    print("Computing geographic features...")
    print("✓ Geographic features computed")

def update_feature_store(**context):
    print("Updating feature store...")
    print("✓ Feature store updated")

# Define tasks
velocity = PythonOperator(
    task_id='compute_velocity_features',
    python_callable=compute_velocity_features,
    dag=dag,
)

device = PythonOperator(
    task_id='compute_device_features',
    python_callable=compute_device_features,
    dag=dag,
)

geo = PythonOperator(
    task_id='compute_geo_features',
    python_callable=compute_geo_features,
    dag=dag,
)

update_store = PythonOperator(
    task_id='update_feature_store',
    python_callable=update_feature_store,
    dag=dag,
)

# Dependencies
[velocity, device, geo] >> update_store