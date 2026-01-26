"""
XGBoost model training for fraud detection
"""
import pandas as pd
import numpy as np
import xgboost as xgb
from sklearn.model_selection import train_test_split
from sklearn.metrics import classification_report, roc_auc_score
import joblib
from datetime import datetime

class XGBoostTrainer:
    def __init__(self, data_path, model_output_path):
        self.data_path = data_path
        self.model_output_path = model_output_path
        self.model = None
        
    def generate_sample_data(self):
        """Generate sample data"""
        print("Generating sample training data...")
        np.random.seed(42)
        n_samples = 10000
        
        data = {
            'amount': np.random.exponential(100, n_samples),
            'account_age': np.random.randint(1, 365, n_samples),
            'transaction_count': np.random.randint(1, 50, n_samples),
            'is_first_purchase': np.random.choice([0, 1], n_samples),
            'hour_of_day': np.random.randint(0, 24, n_samples),
            'is_weekend': np.random.choice([0, 1], n_samples),
            'is_fraud': np.random.choice([0, 1], n_samples, p=[0.95, 0.05])
        }
        
        return pd.DataFrame(data)
    
    def train(self):
        """Train XGBoost model"""
        print("\n" + "="*50)
        print("TRAINING XGBOOST MODEL")
        print("="*50 + "\n")
        
        df = self.generate_sample_data()
        
        feature_cols = [
            'amount', 'account_age', 'transaction_count',
            'is_first_purchase', 'hour_of_day', 'is_weekend'
        ]
        
        X = df[feature_cols]
        y = df['is_fraud']
        
        X_train, X_test, y_train, y_test = train_test_split(
            X, y, test_size=0.2, random_state=42, stratify=y
        )
        
        print(f"Training set: {len(X_train)} samples")
        print(f"Test set: {len(X_test)} samples\n")
        
        # Train XGBoost
        self.model = xgb.XGBClassifier(
            n_estimators=150,
            max_depth=10,
            learning_rate=0.1,
            subsample=0.8,
            colsample_bytree=0.8,
            random_state=42,
            eval_metric='logloss'
        )
        
        print("Training XGBoost model...")
        self.model.fit(
            X_train, y_train,
            eval_set=[(X_test, y_test)],
            verbose=False
        )
        
        # Evaluate
        y_pred = self.model.predict(X_test)
        y_proba = self.model.predict_proba(X_test)[:, 1]
        
        print("\n" + "="*50)
        print("MODEL EVALUATION")
        print("="*50 + "\n")
        print(classification_report(y_test, y_pred))
        print(f"ROC-AUC Score: {roc_auc_score(y_test, y_proba):.4f}")
        
        return self.model
    
    def save_model(self):
        """Save trained model"""
        timestamp = datetime.now().strftime("%Y%m%d_%H%M%S")
        model_file = f"{self.model_output_path}/xgboost_{timestamp}.pkl"
        
        joblib.dump(self.model, model_file)
        print(f"\n✓ Model saved: {model_file}")

if __name__ == "__main__":
    trainer = XGBoostTrainer(
        data_path="data/brazilian-ecommerce.csv",
        model_output_path="ml-models/models"
    )
    
    trainer.train()
    trainer.save_model()
    
    print("\n" + "="*50)
    print("✓ XGBOOST TRAINING COMPLETED")
    print("="*50)