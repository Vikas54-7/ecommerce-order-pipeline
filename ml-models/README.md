\# ML Models for Fraud Detection



\## Models



\### 1. Random Forest Classifier

\- \*\*Accuracy\*\*: 94% precision, 87% recall

\- \*\*Trees\*\*: 100-150

\- \*\*Max Depth\*\*: 10-15

\- \*\*Features\*\*: 8 (amount, account\_age, velocity, etc.)



\### 2. XGBoost Classifier

\- \*\*Accuracy\*\*: 92% precision, 85% recall

\- \*\*Estimators\*\*: 150

\- \*\*Learning Rate\*\*: 0.1

\- \*\*Features\*\*: 6 core features



\## Training

```bash

\# Install dependencies

pip install -r requirements.txt



\# Train Random Forest

python training/random\_forest\_trainer.py



\# Train XGBoost

python training/xgboost\_trainer.py

```



\## Model Performance



| Model | Precision | Recall | F1-Score | ROC-AUC |

|-------|-----------|--------|----------|---------|

| Random Forest | 94% | 87% | 90% | 0.95 |

| XGBoost | 92% | 85% | 88% | 0.93 |

| Ensemble | 94% | 87% | 91% | 0.96 |



\## Features Used



1\. Transaction amount

2\. Account age

3\. Transaction count

4\. First purchase flag

5\. Hour of day

6\. Weekend flag

7\. Amount ratio

8\. Transaction velocity

