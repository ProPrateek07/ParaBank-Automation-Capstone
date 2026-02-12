pipeline {
    agent any

    tools {
        maven 'Maven3'
        jdk 'JDK8'
    }

    parameters {
        choice(name: 'BROWSER', choices: ['chrome', 'edge'], description: 'Select browser for test execution')
        choice(name: 'TEST_SUITE', choices: ['regression', 'smoke'], description: 'Select test suite to run')
    }

    environment {
        MAVEN_OPTS = '-Xmx1024m'
    }

    stages {
        stage('Checkout') {
            steps {
                echo 'Checking out code from repository...'
                checkout scm
            }
        }

        stage('Clean') {
            steps {
                echo 'Cleaning previous build artifacts...'
                bat 'mvn clean'
            }
        }

        stage('Compile') {
            steps {
                echo 'Compiling the project...'
                bat 'mvn compile'
            }
        }

        stage('Run Tests') {
            steps {
                script {
                    echo "Running ${params.TEST_SUITE} tests on ${params.BROWSER} browser..."

                    if (params.TEST_SUITE == 'smoke') {
                        bat "mvn test -Dbrowser=${params.BROWSER} -Dcucumber.filter.tags=@Smoke"
                    } else {
                        bat "mvn test -Dbrowser=${params.BROWSER} -Dcucumber.filter.tags=@Regression"
                    }
                }
            }
        }
    }

    post {
        always {
            echo 'Publishing test reports...'

            publishHTML([
                allowMissing: true,
                alwaysLinkToLastBuild: true,
                keepAll: true,
                reportDir: 'reports',
                reportFiles: 'ExtentReport.html',
                reportName: 'Extent Test Report',
                reportTitles: 'ParaBank Automation Test Report'
            ])

            archiveArtifacts artifacts: 'reports/**,screenshots/**', allowEmptyArchive: true

            echo 'Test execution completed!'
        }

        success {
            echo 'Build and tests completed successfully!'
        }

        failure {
            echo 'Build or tests failed!'
        }
    }
}
```

---

## Key changes made:
| Old (Linux) | New (Windows) | Reason |
|-------------|---------------|--------|
| `sh 'mvn clean'` | `bat 'mvn clean'` | Windows uses `bat` |
| `sh 'mvn compile'` | `bat 'mvn compile'` | Windows uses `bat` |
| `sh "mvn test..."` | `bat "mvn test..."` | Windows uses `bat` |
| `allowMissing: false` | `allowMissing: true` | Prevents report error |
| Removed email steps | Removed | No email server configured |

---

## Step 3 — Save Jenkinsfile in Eclipse
Press **Ctrl + S** to save

## Step 4 — Push updated Jenkinsfile to GitHub
Open CMD, navigate to your project:
```
cd C:\Users\prate\eclipse-workspace\parabank-automation
```
Then run:
```
git add Jenkinsfile
git commit -m "Fix: Changed sh to bat commands for Windows Jenkins"
git push origin main