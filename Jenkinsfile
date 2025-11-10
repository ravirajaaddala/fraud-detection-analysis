pipeline {
  agent any
  environment {
    PROJECT_ID = 'crack-adapter-477717-u2'
    IMAGE_NAME = "fraud-detection-repo/fraud-detection-analysis-app"
    CLUSTER_NAME = 'autopilot-cluster-1'
    CLUSTER_ZONE = 'us-central1'
    GCP_CRED_ID  = 'addalaravirajagcpauthkey'
    GOOGLE_APPLICATION_CREDENTIALS = 'C:\\iam everything\\Learning\\GCP\\jenkins-gcp-key.json'

    // Optional toggle: use local Docker build instead of Cloud Build
    USE_LOCAL_DOCKER = 'false'
  }

  stages {
    stage('Build') {
      steps {
        bat '.\\mvnw clean package -DskipTests'
        bat 'dir target\\*.jar' // Validate JAR presence
      }
    }

    stage('Docker Build & Push') {
      steps {
        bat 'gcloud config set project %PROJECT_ID%'
        bat 'gcloud auth configure-docker us-central1-docker.pkg.dev'

        script {
          if (env.USE_LOCAL_DOCKER == 'true') {
            bat "docker build -t us-central1-docker.pkg.dev/%PROJECT_ID%/%IMAGE_NAME%:latest ."
            bat "docker push us-central1-docker.pkg.dev/%PROJECT_ID%/%IMAGE_NAME%:latest"
          } else {
            bat "gcloud builds submit --tag us-central1-docker.pkg.dev/%PROJECT_ID%/%IMAGE_NAME%:latest ."
          }
        }
      }
    }

    stage('Deploy to GKE') {
      steps {
        bat 'gcloud container clusters get-credentials %CLUSTER_NAME% --zone %CLUSTER_ZONE%'
        bat 'kubectl apply -f deployment.yml'
        bat 'kubectl apply -f service.yml'
      }
    }
  }
}