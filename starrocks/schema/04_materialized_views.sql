-- Materialized view for fraud statistics by hour
CREATE MATERIALIZED VIEW fraud_stats_hourly AS
SELECT 
    DATE_TRUNC('hour', timestamp) as hour,
    risk_level,
    COUNT(*) as transaction_count,
    AVG(fraud_score) as avg_fraud_score,
    SUM(CASE WHEN recommendation = 'BLOCK' THEN 1 ELSE 0 END) as blocked_count
FROM fraud_detection.fraud_scores
GROUP BY DATE_TRUNC('hour', timestamp), risk_level;

-- Materialized view for user fraud patterns
CREATE MATERIALIZED VIEW user_fraud_patterns AS
SELECT 
    user_id,
    COUNT(*) as total_transactions,
    AVG(fraud_score) as avg_fraud_score,
    MAX(fraud_score) as max_fraud_score,
    SUM(CASE WHEN risk_level = 'HIGH' THEN 1 ELSE 0 END) as high_risk_count
FROM fraud_detection.fraud_scores
GROUP BY user_id;