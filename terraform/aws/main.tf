terraform {
  required_version = ">= 1.6.0"
  
  required_providers {
    aws = {
      source  = "hashicorp/aws"
      version = "~> 5.0"
    }
  }
}

provider "aws" {
  region = var.aws_region
}

# VPC Module
module "vpc" {
  source = "./modules/vpc"
  
  project_name = var.project_name
  environment  = var.environment
  vpc_cidr     = var.vpc_cidr
}

# EMR Module
module "emr" {
  source = "./modules/emr"
  
  project_name      = var.project_name
  environment       = var.environment
  subnet_id         = module.vpc.private_subnet_ids[0]
  emr_master_sg_id  = module.vpc.emr_master_sg_id
  emr_slave_sg_id   = module.vpc.emr_slave_sg_id
  key_name          = var.key_name
  instance_type     = var.emr_instance_type
  instance_count    = var.emr_instance_count
}

# S3 Bucket for Spark JARs
resource "aws_s3_bucket" "spark_jars" {
  bucket = "${var.project_name}-spark-jars-${var.environment}"
  
  tags = {
    Name        = "${var.project_name}-spark-jars"
    Environment = var.environment
    Project     = var.project_name
  }
}

# S3 Bucket for Logs
resource "aws_s3_bucket" "logs" {
  bucket = "${var.project_name}-logs-${var.environment}"
  
  tags = {
    Name        = "${var.project_name}-logs"
    Environment = var.environment
    Project     = var.project_name
  }
}