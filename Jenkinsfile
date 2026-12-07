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
        DOCKERHUB_IMAGE = 'hhmystic/java-devops-app'
    }

    stages {
        stage('Checkout') {
            steps {
                deleteDir()
                checkout scm
            }
        }

        stage('Resolve Image Tag') {
            steps {
                sh '''#!/usr/bin/env bash
                    set -euo pipefail
                    image_sha="$(git rev-parse HEAD)"
                    printf 'Resolved commit SHA: %s\\n' "$image_sha"
                    printf '%s' "$image_sha" > .image-sha
                '''
                script {
                    env.IMAGE_SHA = readFile('.image-sha').trim()
                }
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

        stage('Generate SBOM') {
            steps {
                sh '''#!/usr/bin/env bash
                    set -euo pipefail
                    if command -v syft >/dev/null 2>&1; then
                        syft "${IMAGE_NAME}:${IMAGE_TAG}" -o spdx-json=sbom.spdx.json
                    else
                        echo "Syft is not installed; SBOM generation skipped."
                        printf '{"note":"syft not installed"}' > sbom.spdx.json
                    fi
                '''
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
                '''
            }
        }

        stage('Trivy Secret Scan') {
            steps {
                sh '''#!/usr/bin/env bash
                    set -euo pipefail
                    raw_report=trivy-secret-raw.json
                    sanitized_report=trivy-secret-results.json
                    trap 'rm -f -- "$raw_report"' EXIT

                    if trivy fs --quiet \
                      --scanners secret \
                      --skip-files .env \
                      --skip-files .env.neon \
                      --skip-dirs .git \
                      --skip-dirs secrets \
                      --skip-dirs target \
                      --skip-dirs oracleJdk-27 \
                      --format json \
                      --output "$raw_report" \
                      --exit-code 1 .; then
                        scan_status=0
                    else
                        scan_status=$?
                    fi

                    python3 scripts/sanitize_trivy_secrets.py \
                      "$raw_report" "$sanitized_report"

                    if (( scan_status != 0 )); then
                        printf 'Trivy secret scan failed with exit code %s.\\n' "$scan_status" >&2
                        exit "$scan_status"
                    fi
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

        stage('Docker Hub Push') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials',
                    usernameVariable: 'DOCKERHUB_USERNAME',
                    passwordVariable: 'DOCKERHUB_TOKEN'
                )]) {
                    sh '''#!/usr/bin/env bash
                        set -euo pipefail
                        set +x

                        docker_config="$(mktemp -d)"
                        export DOCKER_CONFIG="$docker_config"
                        cleanup() {
                            status=$?
                            trap - EXIT
                            if ! docker logout >/dev/null 2>&1 && (( status == 0 )); then
                                status=1
                            fi
                            rm -f -- "$docker_config/config.json" || status=1
                            rmdir -- "$docker_config" || status=1
                            exit "$status"
                        }
                        trap cleanup EXIT

                        printf '%s' "$DOCKERHUB_TOKEN" |
                          docker login --username "$DOCKERHUB_USERNAME" --password-stdin
                        docker tag "${IMAGE_NAME}:${IMAGE_TAG}" "${DOCKERHUB_IMAGE}:${IMAGE_TAG}"
                        docker tag "${IMAGE_NAME}:${IMAGE_TAG}" "${DOCKERHUB_IMAGE}:latest"
                        docker tag "${IMAGE_NAME}:${IMAGE_TAG}" "${DOCKERHUB_IMAGE}:${IMAGE_SHA}"
                        docker push "${DOCKERHUB_IMAGE}:${IMAGE_TAG}"
                        docker push "${DOCKERHUB_IMAGE}:latest"
                        docker push "${DOCKERHUB_IMAGE}:${IMAGE_SHA}"
                    '''
                }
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
            archiveArtifacts artifacts: 'target/devops-cicd-project-1.0-SNAPSHOT.jar,target/surefire-reports/*.xml,trivy-fs-results.json,trivy-secret-results.json,trivy-image-results.json,sbom.spdx.json',
                             fingerprint: true,
                             allowEmptyArchive: true
            echo "Build #${env.BUILD_NUMBER} finished with result: ${currentBuild.currentResult}"
            deleteDir()
        }
    }
}
