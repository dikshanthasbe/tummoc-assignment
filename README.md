
# 🏗️ Minimal DevOps Pipeline: Flask Web App

This repository contains a complete, automated CI/CD pipeline and Infrastructure as Code (IaC) setup for a Python Flask application. It transitions a manual deployment process into a modern, containerized workflow.

---

## 📂 Project Structure

```text
.
├── app/                 # Application Source Code
│   ├── tests/           # Unit tests
│   │   └── test.py      # Pytest scripts
│   ├── app.py           # Flask Application
│   └── requirements.txt # Python Dependencies
├── terraform/           # Infrastructure as Code
│   └── main.tf          # AWS Resource Definitions
├── Dockerfile           # Containerization configuration
├── jenkins.groovy       # CI/CD Pipeline Definition
└── README.md            # Project Documentation
```

---

## 🚀 Getting Started

### 1. Infrastructure Provisioning (IaC)
The infrastructure is managed via **Terraform**. To provision the environment (VPC, Security Groups, and EC2 instance):
```bash
cd terraform
terraform init
terraform plan
terraform apply
```

### 2. CI/CD Pipeline (Jenkins)
The `jenkins.groovy` script at the root defines the automation lifecycle. 
1. **Lint Stage:** Uses `flake8` to ensure code follows PEP 8 standards.
2. **Test Stage:** Executes unit tests in the `app/tests/` directory.
3. **Build Stage:** Builds a Docker image using the root `Dockerfile`.
4. **Deploy Stage:** Deploys the container to the target environment.

### 3. Containerization
The app is containerized using **Docker** for environmental consistency.
* **Build:** `docker build -t flask-app .`
* **Run:** `docker run -p 80:5000 flask-app`

---

## 📊 Monitoring & Observability
To move away from "black box" deployments, we implement a monitoring stack using **Prometheus** and **Grafana**.

### Strategy:
1. **Metrics Collection:** The Flask app is instrumented using the `prometheus_client` library to expose internal metrics at `/metrics`.
2. **Time-Series Storage:** A Prometheus server is configured to scrape the application endpoint every 15 seconds.
3. **Dashboards:** Grafana provides a visual layer to track:
    * **Request Volume:** Monitoring traffic spikes.
    * **Error Rates:** Immediate visibility into 4xx/5xx status codes.
    * **Latency:** Tracking response time distribution.
    * **Resource Usage:** CPU and RAM consumption of the container.

---

## 🛠️ Tech Stack
* **Backend:** Python / Flask
* **CI/CD:** Jenkins (Groovy Pipeline)
* **IaC:** Terraform (AWS Provider)
* **Containerization:** Docker
* **Monitoring:** Prometheus & Grafana
```
