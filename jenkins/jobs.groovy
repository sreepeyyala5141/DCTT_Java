def repositoryUrl = 'https://github.com/sreepeyyala5141/GitDemo.git'
def branch = 'develop'

folder('DCTT') {
    description('DCTT Cucumber Selenium Test jobs')
}

pipelineJob('DCTT/DCTT-All-Tests') {
    description('Runs the complete DCTT Cucumber/TestNG suite')
    logRotator {
        numToKeep(20)
        artifactNumToKeep(14)
    }
    parameters {
        choiceParam('BROWSER', ['chrome', 'firefox', 'edge'], 'Browser used for Selenium')
        choiceParam('HEADLESS', ['true', 'false'], 'Run in headless mode')
        stringParam('CUCUMBER_TAGS', '', 'Cucumber tag expression')
        stringParam('THREADS', '1', 'Number of Maven scenario threads')
        stringParam('REMOTE_URL', '', 'Optional Selenium Grid URL')
        passwordParam('DEMO_PASSWORD', '', 'Optional demo password override')
    }
    definition {
        cpsScm {
            scm {
                git {
                    remote {
                        url(repositoryUrl)
                    }
                    branch(branch)
                }
            }
            scriptPath('DCTT/Jenkinsfile')
        }
    }
}

pipelineJob('DCTT/DCTT-Smoke-Tests') {
    description('Runs DCTT @smoke scenarios')
    logRotator {
        numToKeep(20)
        artifactNumToKeep(14)
    }
    parameters {
        choiceParam('BROWSER', ['chrome', 'firefox', 'edge'], 'Browser used for Selenium')
        choiceParam('HEADLESS', ['true', 'false'], 'Run in headless mode')
        stringParam('CUCUMBER_TAGS', '@smoke', 'Cucumber tag expression')
        stringParam('THREADS', '1', 'Number of Maven scenario threads')
        stringParam('REMOTE_URL', '', 'Optional Selenium Grid URL')
        passwordParam('DEMO_PASSWORD', '', 'Optional demo password override')
    }
    triggers {
        scm('H/15 * * * *')
    }
    definition {
        cpsScm {
            scm {
                git {
                    remote {
                        url(repositoryUrl)
                    }
                    branch(branch)
                }
            }
            scriptPath('DCTT/Jenkinsfile')
        }
    }
}
