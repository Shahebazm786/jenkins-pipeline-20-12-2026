package com.example.demoapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class DemoAppApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoAppApplication.class, args);
    }

    @RestController
    static class HomeController {
        @GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
        public ResponseEntity<String> home() {
            String html = """
                <!DOCTYPE html>
                <html lang="en">
                <head>
                  <meta charset="UTF-8">
                  <meta name="viewport" content="width=device-width, initial-scale=1">
                  <meta name="theme-color" content="#08090d">
                  <title>Shahebaz Learn Studio — DevOps, Networking, Java &amp; Security</title>
                  <style>
                    :root{--bg:#08090d;--panel:#11131b;--panel2:#171923;--text:#f7f7f4;--muted:#a4a7b2;--line:#292c38;--pink:#ff4d8d;--purple:#8d6bff;--cyan:#71e5e0;--ok:#34d399}
                    *{box-sizing:border-box}
                    body{margin:0;background:var(--bg);color:var(--text);font-family:Inter,ui-sans-serif,system-ui,-apple-system,Segoe UI,Roboto,Arial,sans-serif;line-height:1.5}
                    a{color:inherit;text-decoration:none}
                    .shell{max-width:1240px;margin:0 auto;padding:0 24px 56px}
                    .nav{min-height:76px;display:flex;align-items:center;justify-content:space-between;gap:20px;flex-wrap:wrap;border-bottom:1px solid var(--line)}
                    .brand{display:flex;align-items:center;gap:12px;font-weight:800;letter-spacing:-.03em;font-size:20px}
                    .brand-mark{width:36px;height:36px;border-radius:10px;display:grid;place-items:center;background:linear-gradient(135deg,var(--pink),var(--purple));font-weight:900}
                    .nav-links{display:flex;gap:18px;flex-wrap:wrap;color:var(--muted);font-size:14px}
                    .nav-links a:hover,.pill:hover{color:#fff}
                    .nav-actions{display:flex;align-items:center;gap:10px;flex-wrap:wrap}
                    .search{width:220px;background:var(--panel);border:1px solid var(--line);border-radius:99px;color:#fff;padding:9px 14px;font-size:13px;outline:none}
                    .pill{background:var(--panel);border:1px solid var(--line);border-radius:99px;padding:8px 13px;font-size:12px;color:var(--cyan)}
                    .hero{margin-top:24px;border:1px solid var(--line);border-radius:24px;padding:44px 36px;background:radial-gradient(circle at 85% 20%,rgba(141,107,255,.22),transparent 42%),radial-gradient(circle at 15% 80%,rgba(255,77,141,.18),transparent 45%),linear-gradient(145deg,#121520,#0b0d13)}
                    .eyebrow{display:inline-flex;align-items:center;gap:8px;font-size:11px;letter-spacing:.16em;text-transform:uppercase;color:#ffabc9;font-weight:800}
                    .dot{width:8px;height:8px;border-radius:50%;background:var(--ok)}
                    h1{margin:14px 0 12px;font-size:clamp(32px,5vw,56px);line-height:1.03;letter-spacing:-.04em}
                    .hero p{max-width:760px;color:#d0d3de;font-size:16px;margin:0 0 22px}
                    .badges{display:flex;gap:10px;flex-wrap:wrap;margin-bottom:24px}
                    .badge{border:1px solid var(--line);background:rgba(255,255,255,.04);padding:6px 11px;border-radius:8px;font-size:12px;color:#e5e7eb}
                    .actions{display:flex;gap:12px;flex-wrap:wrap}
                    .btn{padding:11px 18px;border-radius:10px;font-weight:700;font-size:14px;border:1px solid transparent;cursor:pointer}
                    .btn-primary{background:#fff;color:#0b0d13}
                    .btn-ghost{background:var(--panel2);border-color:var(--line);color:#fff}
                    .section{margin-top:34px}
                    .section-head{display:flex;justify-content:space-between;align-items:baseline;gap:16px;flex-wrap:wrap;margin-bottom:14px}
                    .section h2{margin:0;font-size:22px;letter-spacing:-.02em}
                    .section small{color:var(--muted)}
                    .grid{display:grid;grid-template-columns:repeat(3,1fr);gap:16px}
                    .card{background:var(--panel);border:1px solid var(--line);border-radius:16px;padding:20px;display:flex;flex-direction:column;gap:10px}
                    .card[hidden]{display:none}
                    .card-top{display:flex;justify-content:space-between;align-items:center;gap:8px}
                    .domain{font-size:11px;text-transform:uppercase;letter-spacing:.12em;color:var(--pink);font-weight:800}
                    .port{font-size:11px;color:var(--cyan);background:rgba(113,229,224,.08);border:1px solid rgba(113,229,224,.25);padding:3px 8px;border-radius:99px}
                    .card h3{margin:0;font-size:18px}
                    .card p{margin:0;color:var(--muted);font-size:14px}
                    .cmds{margin:0;padding-left:18px;color:#d6d9e2;font-size:12.5px;font-family:ui-monospace,SFMono-Regular,Menlo,Consolas,monospace}
                    .cmds li{margin:4px 0;word-break:break-word}
                    .table-wrap{overflow-x:auto;border:1px solid var(--line);border-radius:16px;background:var(--panel)}
                    table{width:100%;border-collapse:collapse;font-size:13.5px}
                    th,td{padding:12px 14px;text-align:left;border-bottom:1px solid var(--line)}
                    th{color:#fff;background:var(--panel2);font-weight:700}
                    td{color:#cfd3de}
                    tr:last-child td{border-bottom:none}
                    .note{margin-top:16px;padding:16px 18px;border-radius:14px;border:1px solid var(--line);background:#10131c;color:var(--muted);font-size:13.5px}
                    footer{margin-top:36px;padding-top:20px;border-top:1px solid var(--line);display:flex;justify-content:space-between;gap:16px;flex-wrap:wrap;color:var(--muted);font-size:12.5px}
                    @media(max-width:960px){.grid{grid-template-columns:repeat(2,1fr)}}
                    @media(max-width:640px){.grid{grid-template-columns:1fr}.hero{padding:30px 20px}.search{width:100%}}
                  </style>
                </head>
                <body>
                  <div class="shell">
                    <nav class="nav">
                      <a class="brand" href="/"><span class="brand-mark">SL</span><span>Learn Studio Lab</span></a>
                      <div class="nav-links">
                        <a href="#devops">DevOps</a>
                        <a href="#networking">Networking</a>
                        <a href="#java">Java &amp; JVM</a>
                        <a href="#security">Cybersecurity</a>
                        <a href="#endpoints">Endpoints</a>
                      </div>
                      <div class="nav-actions">
                        <input id="topicFilter" class="search" type="search" placeholder="Filter tools, ports, topics..." aria-label="Filter topics">
                        <a class="pill" href="/health">/health</a>
                        <a class="pill" href="/api/stack">/api/stack</a>
                      </div>
                    </nav>
                    <main>
                      <section class="hero">
                        <div class="eyebrow"><span class="dot"></span> Educational Reference App · jenkins-demo-app</div>
                        <h1>DevOps, Networking, Java &amp; Cybersecurity Atlas</h1>
                        <p>Final classroom build served by Spring Boot on EC2 (<code>13.203.154.190:30080</code>) for practicing CI/CD pipelines, static analysis, containerization, Kubernetes routing, Linux/Windows administration, and defense-in-depth.</p>
                        <div class="badges">
                          <span class="badge">Jenkins CI/CD</span>
                          <span class="badge">Maven &amp; JDK 17/21</span>
                          <span class="badge">SonarQube</span>
                          <span class="badge">Docker &amp; Minikube</span>
                          <span class="badge">Terraform &amp; AWS ap-south-1</span>
                          <span class="badge">RHEL / Rocky / AlmaLinux</span>
                          <span class="badge">Active Directory &amp; Proxmox</span>
                          <span class="badge">OWASP &amp; CEH Concepts</span>
                        </div>
                        <div class="actions">
                          <a class="btn btn-primary" href="#devops">Explore Lab Cards</a>
                          <a class="btn btn-ghost" href="/api/stack">Inspect JSON Stack</a>
                          <a class="btn btn-ghost" href="/health">Check Health Probe</a>
                        </div>
                      </section>
                      <section class="section" id="devops">
                        <div class="section-head">
                          <h2>Core Engineering &amp; Security Modules</h2>
                          <small>Use the search box above to filter by tool, protocol, or command</small>
                        </div>
                        <div class="grid" id="cardsGrid">
                          <article class="card" data-tags="jenkins cicd pipeline maven webhook sukhda-project build">
                            <div class="card-top"><span class="domain">DevOps &amp; CI/CD</span><span class="port">:8080</span></div>
                            <h3>Jenkins &amp; Maven</h3>
                            <p>Automated checkout, compilation, packaging, and webhook-triggered quality gates.</p>
                            <ul class="cmds">
                              <li>mvn -B -e -U clean package -DskipTests</li>
                              <li>Webhook: /sonarqube-webhook/</li>
                            </ul>
                          </article>
                          <article class="card" data-tags="sonarqube sast quality gate coverage code analysis">
                            <div class="card-top"><span class="domain">Code Quality</span><span class="port">:9000</span></div>
                            <h3>SonarQube</h3>
                            <p>Static analysis over compiled Java classes and source trees before image promotion.</p>
                            <ul class="cmds">
                              <li>sonar.java.binaries=target/classes</li>
                              <li>Verify Quality Gate before push</li>
                            </ul>
                          </article>
                          <article class="card" data-tags="docker kubernetes minikube nodeport 30080 deployment probes">
                            <div class="card-top"><span class="domain">Containers &amp; K8s</span><span class="port">:30080</span></div>
                            <h3>Docker &amp; Kubernetes</h3>
                            <p>Containerized Spring Boot workloads behind ClusterIP, Endpoints, and NodePort services.</p>
                            <ul class="cmds">
                              <li>kubectl get svc,endpoints,pods</li>
                              <li>kubectl rollout status deploy/jenkins-demo-app</li>
                            </ul>
                          </article>
                          <article class="card" data-tags="networking dns ip osi subnet cidr tcp udp routing firewall">
                            <div class="card-top"><span class="domain">Networking</span><span class="port">L3/L4/L7</span></div>
                            <h3>DNS, IP &amp; OSI Model</h3>
                            <p>End-to-end packet flow across CIDR subnets, NAT/port-forwarding, TLS, and security groups.</p>
                            <ul class="cmds">
                              <li>ss -tulpn | grep -E '8080|9000|30080'</li>
                              <li>curl -i http://127.0.0.1:30080/health</li>
                            </ul>
                          </article>
                          <article class="card" data-tags="java spring boot jvm gc threads restcontroller actuator">
                            <div class="card-top"><span class="domain">Backend Runtime</span><span class="port">JDK 17/21</span></div>
                            <h3>Java &amp; Spring Boot</h3>
                            <p>Embedded servlet container serving HTML and JSON health/metadata endpoints.</p>
                            <ul class="cmds">
                              <li>Text blocks require Java 15+</li>
                              <li>Endpoints: /, /health, /ready, /api/stack</li>
                            </ul>
                          </article>
                          <article class="card" data-tags="cybersecurity owasp csp headers xss clickjacking ceh defense">
                            <div class="card-top"><span class="domain">Cybersecurity</span><span class="port">AppSec</span></div>
                            <h3>OWASP &amp; Hardening</h3>
                            <p>Response headers, least-privilege service accounts, secret hygiene, and attack-surface review.</p>
                            <ul class="cmds">
                              <li>X-Content-Type-Options: nosniff</li>
                              <li>X-Frame-Options: DENY</li>
                            </ul>
                          </article>
                          <article class="card" data-tags="aws terraform cloudformation s3 ec2 vpc ap-south-1 iam">
                            <div class="card-top"><span class="domain">Cloud &amp; IaC</span><span class="port">ap-south-1</span></div>
                            <h3>AWS &amp; Terraform</h3>
                            <p>Declarative VPC, Security Group, S3 static hosting, and EKS/EC2 infrastructure patterns.</p>
                            <ul class="cmds">
                              <li>terraform validate &amp;&amp; terraform plan</li>
                              <li>Allow TCP 8080/30080 only as needed</li>
                            </ul>
                          </article>
                          <article class="card" data-tags="linux rhel rocky almalinux centos systemd wsl2 shell">
                            <div class="card-top"><span class="domain">OS Administration</span><span class="port">Linux</span></div>
                            <h3>RHEL / Rocky / AlmaLinux</h3>
                            <p>Service units, user permissions, SELinux/firewall checks, and WSL2 developer workflows.</p>
                            <ul class="cmds">
                              <li>sudo -u jenkins kubectl ...</li>
                              <li>journalctl -u jenkins -n 100</li>
                            </ul>
                          </article>
                          <article class="card" data-tags="windows server active directory virtualization proxmox vmware sophos">
                            <div class="card-top"><span class="domain">Infra &amp; Virt</span><span class="port">Hypervisor</span></div>
                            <h3>AD, Proxmox &amp; Firewalls</h3>
                            <p>Directory identity, hypervisor snapshots, VLAN segmentation, and perimeter policy audits.</p>
                            <ul class="cmds">
                              <li>Segment mgmt, CI, and workload VLANs</li>
                              <li>Back up state &amp; configs before upgrades</li>
                            </ul>
                          </article>
                        </div>
                      </section>
                      <section class="section" id="endpoints">
                        <div class="section-head">
                          <h2>Application &amp; Pipeline Verification Matrix</h2>
                          <small>Quick reference for smoke tests and lab grading</small>
                        </div>
                        <div class="table-wrap">
                          <table>
                            <thead>
                              <tr><th>Route / Check</th><th>Purpose</th><th>Expected Result</th></tr>
                            </thead>
                            <tbody>
                              <tr><td><code>/</code></td><td>Educational portal HTML + security headers</td><td>HTTP 200 with <code>nosniff</code>, <code>DENY</code>, <code>no-referrer</code></td></tr>
                              <tr><td><code>/health</code></td><td>Liveness probe &amp; Jenkins smoke check</td><td>HTTP 200 with body <code>OK</code></td></tr>
                              <tr><td><code>/ready</code></td><td>Readiness probe for Kubernetes rollouts</td><td>HTTP 200 with body <code>READY</code></td></tr>
                              <tr><td><code>/api/stack</code></td><td>JSON metadata for CI/CD &amp; lab inventory</td><td>HTTP 200 with JSON curriculum summary</td></tr>
                            </tbody>
                          </table>
                        </div>
                        <div class="note">
                          <strong>Lab Note:</strong> Keep external access to <code>:30080</code> scoped to your lab IP in AWS Security Groups when possible, and pair this controller with Spring Security / TLS termination before any non-classroom exposure.
                        </div>
                      </section>
                    </main>
                    <footer>
                      <span>◈ Shahebaz Learn Studio · Educational Lab Build</span>
                      <span>Jenkins · Maven · SonarQube · Docker · Kubernetes · AWS</span>
                    </footer>
                  </div>
                  <script>
                    const input = document.getElementById('topicFilter');
                    const cards = [...document.querySelectorAll('#cardsGrid .card')];
                    input?.addEventListener('input', () => {
                      const q = input.value.trim().toLowerCase();
                      cards.forEach(card => {
                        const hay = (card.dataset.tags + ' ' + card.innerText).toLowerCase();
                        card.hidden = q.length > 0 && !hay.includes(q);
                      });
                    });
                  </script>
                </body>
                </html>
                """;

            return ResponseEntity.ok()
                .header("X-Content-Type-Options", "nosniff")
                .header("X-Frame-Options", "DENY")
                .header("Referrer-Policy", "no-referrer")
                .body(html);
        }

        @GetMapping("/health")
        public String health() {
            return "OK";
        }

        @GetMapping("/ready")
        public String ready() {
            return "READY";
        }

        @GetMapping(value = "/api/stack", produces = MediaType.APPLICATION_JSON_VALUE)
        public String stack() {
            return "{\"app\":\"jenkins-demo-app\",\"status\":\"UP\",\"region\":\"ap-south-1\","
                 + "\"domains\":[\"devops\",\"networking\",\"java\",\"cybersecurity\",\"cloud-iac\",\"virtualization\"],"
                 + "\"tools\":[\"jenkins\",\"maven\",\"sonarqube\",\"docker\",\"kubernetes\",\"terraform\",\"linux\",\"active-directory\"]}";
        }
    }
}
