\# Kubernetes Deployment for Fraud Detection



\## Architecture



\- \*\*Replicas\*\*: 3 (auto-scales to 10)

\- \*\*HPA\*\*: CPU and Memory based auto-scaling

\- \*\*Service\*\*: ClusterIP (internal)

\- \*\*Probes\*\*: Liveness and Readiness checks

\- \*\*Resources\*\*: 500m-1000m CPU, 1Gi-2Gi Memory per pod



\## Deployment



\### Using Helm

```bash

\# Create namespace

kubectl apply -f manifests/namespace.yaml



\# Install with Helm

helm install fraud-detection ./helm/fraud-detection \\

&nbsp; --namespace fraud-detection \\

&nbsp; --create-namespace



\# Verify deployment

kubectl get pods -n fraud-detection

kubectl get hpa -n fraud-detection

```



\### Scaling

```bash

\# Manual scaling

kubectl scale deployment fraud-detection --replicas=5 -n fraud-detection



\# Check HPA status

kubectl get hpa -n fraud-detection

```



\## Monitoring

```bash

\# Check pod status

kubectl get pods -n fraud-detection -w



\# View logs

kubectl logs -f deployment/fraud-detection -n fraud-detection



\# Check resource usage

kubectl top pods -n fraud-detection

```



\## Configuration



Edit `helm/fraud-detection/values.yaml` to customize:

\- Replica count

\- Resource limits

\- Auto-scaling thresholds

\- Kafka configuration

\- Circuit breaker settings



\## Performance



\- \*\*Target\*\*: 100K+ transactions/hour

\- \*\*Latency\*\*: <100ms p95

\- \*\*Availability\*\*: 99.9%

\- \*\*Auto-scaling\*\*: Based on CPU (70%) and Memory (80%)

