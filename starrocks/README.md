\# StarRocks Configuration



\## Overview



StarRocks is used for real-time OLAP analytics on fraud detection results.



\## Architecture



\- \*\*FE (Frontend)\*\*: Query coordinator (port 9030)

\- \*\*BE (Backend)\*\*: Data storage and processing (port 8040)

\- \*\*Materialized Views\*\*: Pre-computed aggregations for fast queries



\## Setup

```bash

\# Start StarRocks with Docker Compose

docker-compose up -d starrocks-fe starrocks-be



\# Connect to StarRocks

mysql -h 127.0.0.1 -P 9030 -u root



\# Run schema files

source starrocks/schema/01\_create\_database.sql

source starrocks/schema/02\_transactions\_table.sql

source starrocks/schema/03\_fraud\_scores\_table.sql

source starrocks/schema/04\_materialized\_views.sql

```



\## Performance



\- \*\*Query Latency\*\*: 200ms (reduced from 8s with materialized views)

\- \*\*Partitioning\*\*: By timestamp (monthly partitions)

\- \*\*Distribution\*\*: 12 buckets by transaction\_id

\- \*\*Replication\*\*: Single replica for development



\## Tables



\### 1. transactions

\- Real-time transaction data

\- 18 columns

\- Partitioned by timestamp



\### 2. fraud\_scores

\- Fraud detection results

\- Multi-layer scores (rule-based, RF, XGBoost)

\- Includes recommendations



\### 3. Materialized Views

\- `fraud\_stats\_hourly`: Fraud statistics aggregated by hour

\- `user\_fraud\_patterns`: Per-user fraud patterns



\## Queries

```sql

-- Fraud rate by hour

SELECT hour, risk\_level, transaction\_count 

FROM fraud\_stats\_hourly 

ORDER BY hour DESC 

LIMIT 24;



-- High-risk users

SELECT user\_id, avg\_fraud\_score, high\_risk\_count 

FROM user\_fraud\_patterns 

WHERE high\_risk\_count > 5 

ORDER BY avg\_fraud\_score DESC;

```

