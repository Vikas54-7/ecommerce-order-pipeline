variable "aws_region" {
  description = "AWS region"
  type        = string
  default     = "us-east-1"
}

variable "project_name" {
  description = "Project name"
  type        = string
  default     = "fraud-detection"
}

variable "environment" {
  description = "Environment (dev/staging/prod)"
  type        = string
  default     = "prod"
}

variable "vpc_cidr" {
  description = "VPC CIDR block"
  type        = string
  default     = "10.0.0.0/16"
}

variable "emr_instance_type" {
  description = "EMR instance type"
  type        = string
  default     = "r5.4xlarge"
}

variable "emr_instance_count" {
  description = "Number of EMR instances"
  type        = number
  default     = 5
}

variable "key_name" {
  description = "EC2 Key Pair name"
  type        = string
  default     = "fraud-detection-key"
}