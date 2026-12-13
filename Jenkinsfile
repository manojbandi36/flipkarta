pipeline{
  agent any
  stages{
    stage('cloning stage'){
      steps{
        checkout scm
      }
    }
    stage('build stage'){
      steps{
        sh 'mvn install'
      }
    }
    stage('compile'){
      steps{
        sh 'mvn clean compile'
      }
    }
    stage('Run tests'){
      steps{
        sh 'mvn test'
      }
    }
    stage('package as war'){
      steps{
        sh 'mvn package'
      }
    }
    stage('deployment stage'){
      steps{
        sh 'scp target/flipkarta-jenkins.war root@172.31.47.243:/root/tomcat/apache-tomcat-10.1.63/webapps'
      }
  }
}
}

