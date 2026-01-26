-- Fraud scores table
CREATE TABLE IF NOT EXISTS fraud_detection.fraud_scores (
    transaction_id VARCHAR(100),
    user_id VARCHAR(100),
    fraud_score DOUBLE,
    risk_level VARCHAR(20),
    recommendation VARCHAR(20),
    rule_based_score DOUBLE,
    random_forest_score DOUBLE,
    xgboost_score DOUBLE,
    factors VARCHAR(1000),
    confidence DOUBLE,
    processing_time_ms BIGINT,
    timestamp DATETIME,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
)
DUPLICATE KEY(transaction_id, timestamp)
PARTITION BY RANGE(timestamp) (
    PARTITION p20240101 VALUES LESS THAN ("2024-02-01"),
    PARTITION p20240201 VALUES LESS THAN ("2024-03-01"),
    PARTITION p20240301 VALUES LESS THAN ("2024-04-01")
)
DISTRIBUTED BY HASH(transaction_id) BUCKETS 12
PROPERTIES (
    "replication_num" = "1",
    "storage_medium" = "SSD"
);