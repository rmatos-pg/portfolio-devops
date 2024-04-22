module "compute" {
  source = "../modules/compute"

  name          = "portfolio-app"
  instance_type = "t3.small"
}

module "database" {
  source = "../modules/database"

  name          = "portfolio-db"
  engine        = "postgres"
  instance_class = "db.t3.micro"
}
