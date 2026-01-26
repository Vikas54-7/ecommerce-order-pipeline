-- Transactions table for real-time ingestion
CREATE TABLE IF NOT EXISTS fraud_detection.transactions (
    transaction_id VARCHAR(100),
    user_id VARCHAR(100),
    amount DECIMAL(18, 2),
    currency VARCHAR(10),
    payment_method VARCHAR(50),
    merchant_id VARCHAR(100),
    device_fingerprint VARCHAR(200),
    ip_address VARCHAR(50),
    timestamp DATETIME,
    billing_country VARCHAR(50),
    shipping_country VARCHAR(50),
    is_first_purchase BOOLEAN,
    account_age INT,
    previous_transaction_count INT,
    average_transaction_amount DECIMAL(18, 2),
    hour_of_day INT,
    day_of_week INT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
)
DUPLICATE KEY(transaction_id)
PARTITION BY RANGE(timestamp) (
    PARTITION p20240101 VALUES LESS THAN ("2024-02-01"),
    PARTITION p20240201 VALUES LESS THAN ("2024-03-01"),
    PARTITION p20240301 VALUES LESS THAN ("2024-04-01"),
    PARTITION p20240401 VALUES LESS THAN ("2024-05-01")
)
DISTRIBUTED BY HASH(transaction_id) BUCKETS 12
PROPERTIES (
    "replication_num" = "1",
    "storage_medium" = "SSD"
);