pipeline {
  agent none
  tools {
    maven 'Maven3'
    jdk 'jdk11'
  }
  stages {
    stage('Checkout') {
      agent { label 'compile' }
      steps {
        checkout scm
      }
    }
    stage('Compile / Package (no tests)') {
      agent { label 'compile' }
      steps {
        sh 'mvn -B -DskipTests clean package'
        stash name: 'built-project', includes: '**/*'
      }
    }
    stage('Run Tests on test node') {
      agent { label 'test' }
      steps {
        unstash 'built-project'
        sh 'mvn -B test'
      }
      post {
        always {
          junit 'target/surefire-reports/*.xml'
        }
      }
    }
  }
}
