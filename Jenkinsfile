pipeline {
  agent any
  environment {
    MAVEN_HOME = tool name: 'M3', type: 'maven'
  }
  stages {
    stage('Checkout') {
      steps { checkout scm }
    }
    stage('Build') {
      steps {
        sh "${MAVEN_HOME}/bin/mvn -B -DskipTests clean package"
      }
    }
    stage('Run Tests') {
      steps {
        sh "${MAVEN_HOME}/bin/mvn -B -Dheadless=true test"
      }
      post {
        always {
          archiveArtifacts artifacts: 'target/surefire-reports/**/*.xml', fingerprint: true
        }
      }
    }
  }
}
