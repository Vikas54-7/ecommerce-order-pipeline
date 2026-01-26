output "vpc_id" {
  value = aws_vpc.main.id
}

output "private_subnet_ids" {
  value = aws_subnet.private[*].id
}

output "public_subnet_id" {
  value = aws_subnet.public.id
}

output "emr_master_sg_id" {
  value = aws_security_group.emr_master.id
}

output "emr_slave_sg_id" {
  value = aws_security_group.emr_slave.id
}