output "emr_cluster_id" {
  description = "EMR Cluster ID"
  value       = module.emr.cluster_id
}

output "emr_master_public_dns" {
  description = "EMR Master node public DNS"
  value       = module.emr.master_public_dns
}

output "s3_spark_jars_bucket" {
  description = "S3 bucket for Spark JARs"
  value       = aws_s3_bucket.spark_jars.id
}

output "s3_logs_bucket" {
  description = "S3 bucket for logs"
  value       = aws_s3_bucket.logs.id
}

output "vpc_id" {
  description = "VPC ID"
  value       = module.vpc.vpc_id
}