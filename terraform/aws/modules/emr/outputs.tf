output "cluster_id" {
  value = aws_emr_cluster.fraud_detection.id
}

output "master_public_dns" {
  value = aws_emr_cluster.fraud_detection.master_public_dns
}