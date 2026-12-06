pipeline {
    agent { label 'docker-agent' }

    options {
        disableConcurrentBuilds()
        skipDefaultCheckout(true)
        timestamps()
        timeout(time: 45, unit: 'MINUTES')
    }

    environment {
        IMAGE_NAME = 'devops-cicd-project'
        IMAGE_TAG = "jenkins-${env.BUILD_NUMBER}"
    }

    stages {
        stage('Checkout') {
            steps {
                deleteDir()
                checkout scm
            }
        }

        stage('Verify Java') {
            steps {
                sh '''#!/usr/bin/env bash
                    set -euo pipefail
                    java -version
                    java_spec_version="$(java -XshowSettings:properties -version 2>&1 |
                      sed -n 's/^[[:space:]]*java.specification.version = //p')"
                    test "$java_spec_version" = "21"
                '''
            }
        }

        stage('Verify Maven') {
            steps {
                sh '''#!/usr/bin/env bash
                    set -euo pipefail
                    maven_info="$(mvn -version)"
                    printf '%s\\n' "$maven_info"
                    [[ "$maven_info" == *"Apache Maven "* ]]
                    [[ "$maven_info" == *"Java version: 21"* ]]
                '''
            }
        }

        stage('Verify Docker and Trivy') {
            steps {
                sh '''#!/usr/bin/env bash
                    set -euo pipefail
                    docker version --format 'Docker Engine {{.Server.Version}}'
                    trivy --version
                '''
            }
        }

        stage('Maven Clean Verify') {
            steps {
                sh 'mvn -B clean verify'
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build --tag "${IMAGE_NAME}:${IMAGE_TAG}" .'
            }
        }

        stage('Trivy Filesystem Scan') {
            steps {
                sh '''#!/usr/bin/env bash
                    set -euo pipefail
                    trivy fs \
                      --scanners vuln,misconfig \
                      --severity HIGH,CRITICAL \
                      --ignore-unfixed \
                      --skip-files .env \
                      --skip-files .env.neon \
                      --skip-dirs .git \
                      --skip-dirs secrets \
                      --skip-dirs target \
                      --skip-dirs oracleJdk-27 \
                      --format json \
                      --output trivy-fs-results.json \
                      --exit-code 1 .
                    trivy fs \
                      --scanners secret \
                      --skip-files .env \
                      --skip-files .env.neon \
                      --skip-dirs .git \
                      --skip-dirs secrets \
                      --skip-dirs target \
                      --skip-dirs oracleJdk-27 \
                      --format json \
                      --exit-code 1 . |
                    python3 -c '
                    import json
                    import sys
                    report = json.load(sys.stdin)
                    safe = {
                        "SchemaVersion": report.get("SchemaVersion"),
                        "ArtifactName": report.get("ArtifactName"),
                        "ArtifactType": report.get("ArtifactType"),
                        "Results": [],
                    }
                    for result in report.get("Results", []):
                        item = {
                            key: result[key]
                            for key in ("Target", "Class", "Type")
                            if key in result
                        }
                        findings = []
                        for finding in result.get("Secrets") or []:
                            findings.append({
                                key: finding[key]
                                for key in (
                                    "RuleID", "Category", "Severity",
                                    "Title", "StartLine", "EndLine"
                                )
                                if key in finding
                            })
                        if findings:
                            item["Secrets"] = findings
                        safe["Results"].append(item)
                    print(json.dumps(safe))
                    ' > trivy-secret-results.json
                '''
            }
        }

        stage('Trivy Image Scan') {
            steps {
                sh '''#!/usr/bin/env bash
                    set -euo pipefail
                    # Maven dependencies are scanned from pom.xml; OS-only avoids the large Trivy Java DB.
                    trivy image \
                      --scanners vuln \
                      --pkg-types os \
                      --skip-java-db-update \
                      --severity HIGH,CRITICAL \
                      --ignore-unfixed \
                      --format json \
                      --output trivy-image-results.json \
                      --exit-code 1 \
                      "${IMAGE_NAME}:${IMAGE_TAG}"
                '''
            }
        }

    }

    post {
        always {
            junit testResults: 'target/surefire-reports/*.xml',
                  allowEmptyResults: true
            archiveArtifacts artifacts: 'target/site/jacoco/**',
                             fingerprint: true,
                             allowEmptyArchive: true
            archiveArtifacts artifacts: 'target/devops-cicd-project-1.0-SNAPSHOT.jar,target/surefire-reports/*.xml,trivy-fs-results.json,trivy-secret-results.json,trivy-image-results.json',
                             fingerprint: true,
                             allowEmptyArchive: true
            echo "Build #${env.BUILD_NUMBER} finished with result: ${currentBuild.currentResult}"
            deleteDir()
        }
    }
}
