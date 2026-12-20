pipeline {
    agent any

    options {
        timestamps()
        disableConcurrentBuilds()
        buildDiscarder(logRotator(numToKeepStr: '20', artifactDaysToKeepStr: '14'))
        timeout(time: 45, unit: 'MINUTES')
    }

    parameters {
        choice(name: 'BROWSER', choices: ['chrome', 'firefox', 'edge'], description: 'Browser used for Selenium')
        choice(name: 'HEADLESS', choices: ['true', 'false'], description: 'Run Chrome/Firefox/Edge in headless mode')
        string(name: 'CUCUMBER_TAGS', defaultValue: '', description: 'Cucumber tag expression, for example @smoke')
        string(name: 'THREADS', defaultValue: '1', description: 'Number of Maven scenario threads')
        string(name: 'REMOTE_URL', defaultValue: '', description: 'Optional Selenium Grid URL')
        password(name: 'DEMO_PASSWORD', defaultValue: '', description: 'Optional demo password override')
    }

    environment {
        MAVEN_ARGS = '-B'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
                script {
                    env.PROJECT_DIR = fileExists('DCTT/pom.xml') ? 'DCTT' : '.'
                }
            }
        }

        stage('Verify Tools') {
            steps {
                dir(env.PROJECT_DIR) {
                    bat '''
                        java -version
                        mvn --version
                    '''
                }
            }
        }

        stage('Run DCTT Tests') {
            steps {
                script {
                    def mavenCommand = "${env.MAVEN_ARGS} clean test"
                    mavenCommand += " -Dbrowser=${params.BROWSER}"
                    mavenCommand += " -Dheadless=${params.HEADLESS}"
                    mavenCommand += " -Dthreads=${params.THREADS}"

                    if (params.CUCUMBER_TAGS?.trim()) {
                        mavenCommand += " \"-Dcucumber.filter.tags=${params.CUCUMBER_TAGS.trim()}\""
                    }
                    if (params.REMOTE_URL?.trim()) {
                        mavenCommand += " \"-Dremote.url=${params.REMOTE_URL.trim()}\""
                    }
                    if (params.DEMO_PASSWORD) {
                        mavenCommand += " -Ddemo.password=\"${params.DEMO_PASSWORD}\""
                    }

                    dir(env.PROJECT_DIR) {
                        bat "mvn ${mavenCommand}"
                    }
                }
            }
        }
    }

    post {
        always {
            dir(env.PROJECT_DIR ?: '.') {
                junit testResults: 'target/surefire-reports/*.xml', allowEmptyResults: true
                archiveArtifacts artifacts: 'target/cucumber-reports/**,target/surefire-reports/**', allowEmptyArchive: true
                publishHTML([
                    allowMissing: true,
                    alwaysLinkToLastBuild: true,
                    keepAll: true,
                    reportDir: 'target/cucumber-reports',
                    reportFiles: 'report.html',
                    reportName: 'DCTT Cucumber Report'
                ])
            }
        }
    }
}
