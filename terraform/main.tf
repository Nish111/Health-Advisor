# AWS Infrastructure for Health Advisor
# Provider configuration
provider "aws" {
  region = "us-east-1"
}

# VPC and Networking
resource "aws_vpc" "main" {
  cidr_block = "10.0.0.0/16"
  enable_dns_hostnames = true
}

resource "aws_subnet" "public" {
  vpc_id = aws_vpc.main.id
  cidr_block = "10.0.1.0/24"
  availability_zone = "us-east-1a"
}

# ECS Cluster
resource "aws_ecs_cluster" "health_cluster" {
  name = "health-advisor-cluster"
}

# Fargate Task Definition
resource "aws_ecs_task_definition" "app" {
  family                   = "health-advisor-app"
  network_mode             = "awsvpc"
  requires_compatibilities = ["FARGATE"]
  cpu                      = "256"
  memory                   = "512"

  container_definitions = jsonencode([
    {
      name  = "health-advisor"
      image = "your-docker-repo/health-advisor:latest"
      portMappings = [
        {
          containerPort = 8081
          hostPort      = 8081
        }
      ]
      environment = [
        { name = "SPRING_PROFILES_ACTIVE", value = "prod" }
      ]
    }
  ])
}

# RDS Managed Database (PostgreSQL)
resource "aws_db_instance" "postgres" {
  allocated_storage    = 20
  engine               = "postgres"
  engine_version       = "15.3"
  instance_class       = "db.t3.micro"
  db_name              = "healthdb"
  username             = "healthadmin"
  password             = "securepassword123"
  skip_final_snapshot  = true
}
