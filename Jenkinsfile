pipeline {
    agent any

    options {
        skipDefaultCheckout(true)
        disableConcurrentBuilds()
        buildDiscarder(logRotator(numToKeepStr: '10'))
        timeout(time: 15, unit: 'MINUTES')
    }

    stages {
        stage('Checkout') {
            steps {
                deleteDir()
                script {
                    def revision = checkout scm
                    env.GIT_COMMIT = revision.GIT_COMMIT
                }
            }
        }
        stage('Contexte') {
            steps {
                echo "Branche : ${env.BRANCH_NAME} ; commit : ${env.GIT_COMMIT}"
                script {
                    if (isUnix()) {
                        sh 'java -version && mvn -version'
                    } else {
                        bat 'java -version && call mvn -version'
                    }
                }
            }
        }
        stage('Compiler') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'mvn -B -ntp clean compile'
                    } else {
                        bat 'call mvn -B -ntp clean compile'
                    }
                }
            }
        }
        stage('Tests') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'mvn -B -ntp test'
                    } else {
                        bat 'call mvn -B -ntp test'
                    }
                }
            }
            post {
                always {
                    junit testResults: 'target/surefire-reports/TEST-*.xml', allowEmptyResults: false
                }
            }
        }
        stage('JAR') {
            steps {
                script {
                    // Les tests viennent de réussir dans le stage précédent.
                    if (isUnix()) {
                        sh 'mvn -B -ntp -DskipTests package'
                    } else {
                        bat 'call mvn -B -ntp -DskipTests package'
                    }
                }
            }
        }
        stage('Executer') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'java -jar target/multibranch-pipeline-1.0.0.jar'
                    } else {
                        bat 'java -jar target/multibranch-pipeline-1.0.0.jar'
                    }
                }
            }
        }
        stage('Livrer main') {
            when { branch 'main' }
            steps {
                writeFile file: 'target/provenance.txt',
                    text: "Branche=${env.BRANCH_NAME}\nCommit=${env.GIT_COMMIT}\nBuild=${env.BUILD_NUMBER}\n"
                archiveArtifacts artifacts: 'target/multibranch-pipeline-1.0.0.jar,target/provenance.txt',
                    fingerprint: true
            }
        }
    }

    post {
        success { echo "SUCCESS pour la branche ${env.BRANCH_NAME}" }
        failure { echo "FAILURE pour la branche ${env.BRANCH_NAME} : consulter le journal et JUnit." }
    }
}
