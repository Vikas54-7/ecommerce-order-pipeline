resource "aws_emr_cluster" "fraud_detection" {
  name          = "${var.project_name}-cluster-${var.environment}"
  release_label = "emr-6.15.0"
  applications  = ["Spark", "Hadoop"]
  
  ec2_attributes {
    subnet_id                         = var.subnet_id
    emr_managed_master_security_group = var.emr_master_sg_id
    emr_managed_slave_security_group  = var.emr_slave_sg_id
    instance_profile                  = aws_iam_instance_profile.emr_ec2.arn
    key_name                          = var.key_name
  }
  
  master_instance_group {
    instance_type  = var.instance_type
    instance_count = 1
  }
  
  core_instance_group {
    instance_type  = var.instance_type
    instance_count = var.instance_count - 1
    
    ebs_config {
      size                 = 100
      type                 = "gp3"
      volumes_per_instance = 1
    }
  }
  
  service_role = aws_iam_role.emr_service.arn
  
  configurations_json = <<EOF
  [
    {
      "Classification": "spark",
      "Properties": {
        "maximizeResourceAllocation": "true"
      }
    },
    {
      "Classification": "spark-defaults",
      "Properties": {
        "spark.executor.memory": "8g",
        "spark.executor.cores": "4",
        "spark.sql.shuffle.partitions": "120"
      }
    }
  ]
  EOF
  
  tags = {
    Name        = "${var.project_name}-emr-cluster"
    Environment = var.environment
  }
}

# IAM Role for EMR Service
resource "aws_iam_role" "emr_service" {
  name = "${var.project_name}-emr-service-role"
  
  assume_role_policy = jsonencode({
    Version = "2012-10-17"
    Statement = [
      {
        Action = "sts:AssumeRole"
        Effect = "Allow"
        Principal = {
          Service = "elasticmapreduce.amazonaws.com"
        }
      }
    ]
  })
}

resource "aws_iam_role_policy_attachment" "emr_service" {
  role       = aws_iam_role.emr_service.name
  policy_arn = "arn:aws:iam::aws:policy/service-role/AmazonElasticMapReduceRole"
}

# IAM Role for EMR EC2 Instances
resource "aws_iam_role" "emr_ec2" {
  name = "${var.project_name}-emr-ec2-role"
  
  assume_role_policy = jsonencode({
    Version = "2012-10-17"
    Statement = [
      {
        Action = "sts:AssumeRole"
        Effect = "Allow"
        Principal = {
          Service = "ec2.amazonaws.com"
        }
      }
    ]
  })
}

resource "aws_iam_role_policy_attachment" "emr_ec2" {
  role       = aws_iam_role.emr_ec2.name
  policy_arn = "arn:aws:iam::aws:policy/service-role/AmazonElasticMapReduceforEC2Role"
}

resource "aws_iam_instance_profile" "emr_ec2" {
  name = "${var.project_name}-emr-ec2-profile"
  role = aws_iam_role.emr_ec2.name
}