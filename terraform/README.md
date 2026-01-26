\# Terraform Infrastructure



\## AWS EMR Deployment



\### Prerequisites

```bash

\# Install Terraform

brew install terraform  # macOS

\# or

choco install terraform  # Windows



\# Configure AWS CLI

aws configure

```



\### Deploy

```bash

cd terraform/aws



\# Initialize

terraform init



\# Plan

terraform plan



\# Apply

terraform apply

```



\### Resources Created



\- \*\*VPC\*\*: 10.0.0.0/16

\- \*\*Subnets\*\*: 2 private, 1 public

\- \*\*EMR Cluster\*\*: 5x r5.4xlarge instances

\- \*\*S3 Buckets\*\*: Spark JARs, Logs

\- \*\*Security Groups\*\*: EMR master and slave

\- \*\*IAM Roles\*\*: EMR service and EC2



\### Configuration



Edit `terraform/aws/variables.tf`:

```hcl

emr\_instance\_type  = "r5.4xlarge"  # Change instance type

emr\_instance\_count = 5              # Change cluster size

aws\_region         = "us-east-1"    # Change region

```



\### Costs



Estimated monthly cost: \*\*~$3,500\*\* (5x r5.4xlarge 24/7)



For development: Use `r5.xlarge` (~$700/month)



\### Destroy

```bash

terraform destroy

```



\## Azure Databricks



Coming soon...

