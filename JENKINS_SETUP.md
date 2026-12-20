# Jenkins setup for Cinewave UI

This project keeps the original deployment contract: Spring Boot on port 8080, Docker image build/push, and Kubernetes deployment through the NodePort service on port 30080.

## 1. Prepare Jenkins tools

In **Manage Jenkins → Tools**, configure:

- A JDK installation named `jdk` (Java 17)
- A Maven installation named `maven3`

On the Jenkins agent, verify that these commands work for the Jenkins user:

```bash
java -version
mvn -version
docker version
kubectl version --client
```

## 2. Add Jenkins credentials

Create these credentials in **Manage Jenkins → Credentials**:

| Credential ID | Type | Use |
|---|---|---|
| `dockerhub-credentials` | Username with password | Push the image to Docker Hub |
| `kubeconfig` | Secret file | Access the target Kubernetes cluster |

Do not commit passwords, tokens, or kubeconfig content into Git.

## 3. Update the image name

Edit the `environment` block in `Jenkinsfile` and replace the placeholder with the Docker Hub repository owned by your account:

```groovy
environment {
    DOCKER_IMAGE = 'your-dockerhub-user/cinewave-ui'
    SONAR_PROJECT_KEY = 'cinewave-ui'
    SONAR_PROJECT_NAME = 'Cinewave UI'
}
```

Also update the image placeholder in `k8s/deployment.yaml` to match the same repository, or keep the current placeholder because the pipeline replaces it during deployment.

## 4. Create the Jenkins pipeline job

1. Select **New Item**.
2. Enter a job name such as `cinewave-ui-pipeline`.
3. Select **Pipeline** and click **OK**.
4. Under **Pipeline**, choose **Pipeline script from SCM**.
5. Choose **Git**, enter the GitHub repository URL, and select the branch (usually `*/main`).
6. Set **Script Path** to `Jenkinsfile`.
7. Save the job.

## 5. Optional GitHub webhook

For automatic builds, add a GitHub webhook pointing to:

```text
https://YOUR-JENKINS-HOST/github-webhook/
```

In the Jenkins job, enable **GitHub hook trigger for GITScm polling**. If Jenkins is private, expose the webhook endpoint through a secure reverse proxy or use a scheduled poll instead.

## 6. Pipeline stages

The Groovy pipeline runs these stages in order:

1. **Git Checkout** — loads the repository.
2. **Compile** — verifies the Java source compiles.
3. **SonarQube Analysis** — publishes static-analysis results using the server named `SonarQube`.
4. **Build and Test** — creates `target/demoapp.jar` and publishes JUnit reports.
5. **Docker Build** — builds the movie UI image with the build number tag.
6. **Push to Docker Hub** — pushes both the immutable build tag and `latest`.
7. **Deploy to Kubernetes** — applies the manifest and waits for rollout completion.

## 7. First-run checklist

- Confirm the Kubernetes namespace and service port in `k8s/deployment.yaml`.
- Confirm `deployment/demoapp` matches the deployment name in the manifest.
- Confirm the Kubernetes cluster can pull the Docker Hub image. For a private image, add an image pull secret.
- Confirm the NodePort is reachable at `http://<node-ip>:30080/`.
- Confirm the health check at `http://<node-ip>:30080/health` returns `OK`.

## 8. Useful console commands

```bash
kubectl get deployments,pods,services
kubectl rollout status deployment/demoapp
kubectl logs deployment/demoapp --tail=100
curl http://<node-ip>:30080/health
```
