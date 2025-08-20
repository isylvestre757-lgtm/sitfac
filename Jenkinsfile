pipeline {
    agent any
    tools {
       
        jdk 'openjdk-8'
    }
    stages {
                stage ('checkout') {
                    steps {
                        checkout scm
                    }
                }

                stage ('Show version JAVA') {
                    steps {  
                            sh "java -version"
                        
                    }
                
                }
 

                stage('clean') {
                     steps { 
                        sh "chmod +x mvnw"
                        sh "./mvnw clean"
                     }
                }
                
                stage('packaging') {
                     steps { 
                        sh "./mvnw verify -Pprod -DskipTests"
                        archiveArtifacts artifacts: '**/target/*.war', fingerprint: true
                     }
                 }


                stage('Deploy') {
                       steps { 
                            sh "cp /var/lib/jenkins/workspace/sitfac/target/sitfac-1.1.4.war /home/srvgestamo/script/sitfac"   
                            
                            /* sh "cd /home/srvgestamo/script/sitfac && ./restart_sitfac.sh" */

                       }
                    
                    
                }

           }
}

 
