\# Deployment Notes



\## Development vs Production Configurations



\### Kafka Configuration



\*\*Development (Local Docker Compose)\*\*

\- 1 broker

\- Suitable for development and testing

\- Lower resource requirements

\- Single-node operation



\*\*Production (AWS/Azure/K8s)\*\*

\- 3 brokers

\- High availability

\- Fault tolerance with replication factor 3

\- Distributed across availability zones



\### StarRocks Configuration



\*\*Development (Local Docker Compose)\*\*

\- 2 nodes: 1 Frontend (FE) + 1 Backend (BE)

\- Sufficient for local testing

\- Lower memory footprint



\*\*Production (AWS/Azure/K8s)\*\*

\- 3 nodes: 1 Frontend (FE) + 2 Backends (BE)

\- High availability

\- Better query performance

\- Data redundancy



\## Scaling Guide



\### From Development to Production



1\. \*\*Kafka Scaling\*\*

```yaml

&nbsp;  # Add to docker-compose or K8s

&nbsp;  kafka-2:

&nbsp;    image: confluentinc/cp-kafka:7.5.0

&nbsp;    environment:

&nbsp;      KAFKA\_BROKER\_ID: 2

&nbsp;  

&nbsp;  kafka-3:

&nbsp;    image: confluentinc/cp-kafka:7.5.0

&nbsp;    environment:

&nbsp;      KAFKA\_BROKER\_ID: 3

```



2\. \*\*StarRocks Scaling\*\*

```yaml

&nbsp;  starrocks-be-2:

&nbsp;    image: starrocks/be-ubuntu:3.2.0

```



3\. \*\*Update Application Config\*\*

```scala

&nbsp;  kafkaBrokers = "kafka1:9092,kafka2:9093,kafka3:9094"

```



\## Resource Requirements



\### Development

\- CPU: 8 cores

\- RAM: 16 GB

\- Disk: 50 GB



\### Production

\- CPU: 64+ cores (EMR cluster)

\- RAM: 256+ GB

\- Disk: 1+ TB SSD



\## Notes



\- Development configuration is production-ready code

\- Scaling is configuration-only (no code changes)

\- All architecture patterns remain the same

\- Performance targets achievable in both environments

