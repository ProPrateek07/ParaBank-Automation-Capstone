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
                sh 'mvn clean'
            }
        }
        
        stage('Compile') {
            steps {
                echo 'Compiling the project...'
                sh 'mvn compile'
            }
        }
        
        stage('Run Tests') {
            steps {
                script {
                    echo "Running ${params.TEST_SUITE} tests on ${params.BROWSER} browser..."
                    
                    if (params.TEST_SUITE == 'smoke') {
                        sh "mvn test -Dbrowser=${params.BROWSER} -Dcucumber.filter.tags='@Smoke'"
                    } else {
                        sh "mvn test -Dbrowser=${params.BROWSER} -Dcucumber.filter.tags='@Regression'"
                    }
                }
            }
        }
    }
    
    post {
        always {
            echo 'Publishing test reports...'
            
            // Publish HTML Reports
            publishHTML([
                allowMissing: false,
                alwaysLinkToLastBuild: true,
                keepAll: true,
                reportDir: 'reports',
                reportFiles: 'ExtentReport.html',
                reportName: 'Extent Test Report',
                reportTitles: 'ParaBank Automation Test Report'
            ])
            
            // Archive artifacts
            archiveArtifacts artifacts: 'reports/**,screenshots/**', allowEmptyArchive: true
            
            // Clean workspace
            echo 'Test execution completed!'
        }
        
        success {
            echo 'Build and tests completed successfully! ✅'
            emailext(
                subject: "SUCCESS: ParaBank Automation - Build #${env.BUILD_NUMBER}",
                body: """
                    <p>Build Status: <b style='color:green'>SUCCESS</b></p>
                    <p>Build Number: ${env.BUILD_NUMBER}</p>
                    <p>Test Suite: ${params.TEST_SUITE}</p>
                    <p>Browser: ${params.BROWSER}</p>
                    <p>Check console output at: ${env.BUILD_URL}</p>
                """,
                to: 'team@example.com',
                mimeType: 'text/html'
            )
        }
        
        failure {
            echo 'Build or tests failed! ❌'
            emailext(
                subject: "FAILURE: ParaBank Automation - Build #${env.BUILD_NUMBER}",
                body: """
                    <p>Build Status: <b style='color:red'>FAILURE</b></p>
                    <p>Build Number: ${env.BUILD_NUMBER}</p>
                    <p>Test Suite: ${params.TEST_SUITE}</p>
                    <p>Browser: ${params.BROWSER}</p>
                    <p>Check console output at: ${env.BUILD_URL}</p>
                    <p>Please check the attached reports and screenshots.</p>
                """,
                to: 'team@example.com',
                mimeType: 'text/html'
            )
        }
    }
}
