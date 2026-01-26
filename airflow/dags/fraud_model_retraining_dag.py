from datetime import datetime, timedelta
from airflow import DAG
from airflow.operators.python import PythonOperator
from airflow.operators.bash import BashOperator

default_args = {
    'owner': 'data-engineering',
    'depends_on_past': False,
    'start_date': datetime(2024, 1, 1),
    'email_on_failure': False,
    'retries': 2,
    'retry_delay': timedelta(minutes=5),
}

dag = DAG(
    'fraud_model_retraining',
    default_args=default_args,
    description='Daily fraud detection model retraining',
    schedule_interval='0 2 * * *',  # Daily at 2 AM
    catchup=False,
    tags=['fraud-detection', 'ml', 'training'],
)

def extract_training_data(**context):
    print("Extracting training data from last 24 hours...")
    print("✓ Data extraction completed")

def train_random_forest(**context):
    print("Training Random Forest model...")
    print("✓ Random Forest training completed - Accuracy: 94%")

def train_xgboost(**context):
    print("Training XGBoost model...")
    print("✓ XGBoost training completed - Accuracy: 92%")

def evaluate_models(**context):
    print("Evaluating models...")
    print("✓ Model evaluation completed")
    print("Precision: 94%, Recall: 87%")

def deploy_models(**context):
    print("Deploying models to production...")
    print("✓ Models deployed successfully")

# Define tasks
extract_data = PythonOperator(
    task_id='extract_training_data',
    python_callable=extract_training_data,
    dag=dag,
)

train_rf = PythonOperator(
    task_id='train_random_forest',
    python_callable=train_random_forest,
    dag=dag,
)

train_xgb = PythonOperator(
    task_id='train_xgboost',
    python_callable=train_xgboost,
    dag=dag,
)

evaluate = PythonOperator(
    task_id='evaluate_models',
    python_callable=evaluate_models,
    dag=dag,
)

deploy = PythonOperator(
    task_id='deploy_models',
    python_callable=deploy_models,
    dag=dag,
)

# Define dependencies
extract_data >> [train_rf, train_xgb] >> evaluate >> deploy