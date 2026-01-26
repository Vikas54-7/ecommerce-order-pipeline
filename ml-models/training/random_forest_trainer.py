"""
Random Forest model training for fraud detection
"""
import pandas as pd
import numpy as np
from sklearn.ensemble import RandomForestClassifier
from sklearn.model_selection import train_test_split, GridSearchCV
from sklearn.metrics import classification_report, confusion_matrix, roc_auc_score
import joblib
from datetime import datetime

class RandomForestTrainer:
    def __init__(self, data_path, model_output_path):
        self.data_path = data_path
        self.model_output_path = model_output_path
        self.model = None
        
    def load_data(self):
        """Load Brazilian E-Commerce dataset"""
        print(f"Loading data from {self.data_path}")
        # Placeholder - in production would load from Kaggle
        return self.generate_sample_data()
    
    def generate_sample_data(self):
        """Generate sample data for demonstration"""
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
    
    def engineer_features(self, df):
        """Engineer features for fraud detection"""
        print("Engineering features...")
        
        # Amount ratio features
        df['amount_ratio'] = df['amount'] / (df['amount'].mean() + 1)
        
        # Velocity features
        df['transactions_per_day'] = df['transaction_count'] / (df['account_age'] + 1)
        
        return df
    
    def train(self):
        """Train Random Forest model"""
        print("\n" + "="*50)
        print("TRAINING RANDOM FOREST MODEL")
        print("="*50 + "\n")
        
        # Load and prepare data
        df = self.load_data()
        df = self.engineer_features(df)
        
        feature_cols = [
            'amount', 'amount_ratio', 'account_age', 
            'transaction_count', 'transactions_per_day',
            'is_first_purchase', 'hour_of_day', 'is_weekend'
        ]
        
        X = df[feature_cols]
        y = df['is_fraud']
        
        # Split data
        X_train, X_test, y_train, y_test = train_test_split(
            X, y, test_size=0.2, random_state=42, stratify=y
        )
        
        print(f"Training set: {len(X_train)} samples")
        print(f"Test set: {len(X_test)} samples")
        print(f"Fraud rate: {y.mean()*100:.2f}%\n")
        
        # Hyperparameter tuning
        param_grid = {
            'n_estimators': [100, 150],
            'max_depth': [10, 15],
            'min_samples_split': [2, 5]
        }
        
        rf = RandomForestClassifier(random_state=42, class_weight='balanced')
        
        print("Running GridSearchCV...")
        grid_search = GridSearchCV(
            rf, param_grid, cv=3, scoring='f1', n_jobs=-1, verbose=1
        )
        
        grid_search.fit(X_train, y_train)
        
        self.model = grid_search.best_estimator_
        print(f"\nBest parameters: {grid_search.best_params_}")
        
        # Evaluate
        y_pred = self.model.predict(X_test)
        y_proba = self.model.predict_proba(X_test)[:, 1]
        
        print("\n" + "="*50)
        print("MODEL EVALUATION")
        print("="*50 + "\n")
        print(classification_report(y_test, y_pred))
        print(f"ROC-AUC Score: {roc_auc_score(y_test, y_proba):.4f}")
        
        # Feature importance
        feature_importance = pd.DataFrame({
            'feature': feature_cols,
            'importance': self.model.feature_importances_
        }).sort_values('importance', ascending=False)
        
        print("\nTop Features:")
        print(feature_importance.head(5))
        
        return self.model
    
    def save_model(self):
        """Save trained model"""
        timestamp = datetime.now().strftime("%Y%m%d_%H%M%S")
        model_file = f"{self.model_output_path}/random_forest_{timestamp}.pkl"
        
        joblib.dump(self.model, model_file)
        print(f"\n✓ Model saved: {model_file}")

if __name__ == "__main__":
    trainer = RandomForestTrainer(
        data_path="data/brazilian-ecommerce.csv",
        model_output_path="ml-models/models"
    )
    
    trainer.train()
    trainer.save_model()
    
    print("\n" + "="*50)
    print("✓ RANDOM FOREST TRAINING COMPLETED")
    print("="*50)