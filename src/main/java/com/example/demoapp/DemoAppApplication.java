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
                  <title>LabForge — DevOps, Java &amp; Cybersecurity</title>
                  <style>
                    :root{--bg:#08090d;--panel:#11131b;--panel2:#171923;--text:#f7f7f4;--muted:#a4a7b2;--line:#292c38;--pink:#ff4d8d;--purple:#8d6bff;--cyan:#71e5e0}
                    *{box-sizing:border-box} body{margin:0;background:var(--bg);color:var(--text);font-family:Inter,ui-sans-serif,system-ui,-apple-system,Segoe UI,Roboto,Arial,sans-serif;line-height:1.45}
                    body:before{content:"";position:fixed;inset:0;pointer-events:none;opacity:.18;background-image:radial-gradient(#fff .55px,transparent .55px);background-size:5px 5px;mix-blend-mode:soft-light}
                    a{color:inherit;text-decoration:none}.shell{max-width:1240px;margin:auto;padding:0 28px}.nav{height:82px;display:flex;align-items:center;justify-content:space-between;gap:32px;position:relative;z-index:2}.brand{display:flex;align-items:center;gap:12px;font-weight:800;letter-spacing:-.04em;font-size:22px}.brand-mark{width:38px;height:38px;display:grid;place-items:center;border-radius:12px;background:linear-gradient(135deg,var(--pink),#ff8958);box-shadow:0 8px 25px #ff4d8d44}.brand-mark svg{width:21px;fill:white}.nav-links{display:flex;gap:27px;color:var(--muted);font-size:14px}.nav-links a:first-child{color:#fff}.nav-actions{display:flex;align-items:center;gap:16px}.search{width:200px;background:#13151d;border:1px solid var(--line);border-radius:99px;color:#fff;padding:10px 15px;outline:none}.search::placeholder{color:#707582}.avatar{width:34px;height:34px;border-radius:50%;background:linear-gradient(135deg,#fdc4d8,#856bff);border:2px solid #fff5;display:grid;place-items:center;font-size:11px;font-weight:800;color:#17131e}.hamb{display:none}
                    .hero{min-height:480px;border-radius:28px;overflow:hidden;position:relative;background:linear-gradient(90deg,#17111a 0%,#17111acc 38%,#17111a1a 74%),linear-gradient(180deg,#0000 45%,var(--bg) 100%),url('https://images.unsplash.com/photo-1555066931-4365d14bab8c?auto=format&fit=crop&w=1800&q=85') center/cover;box-shadow:0 26px 80px #0008}.hero:after{content:"";position:absolute;inset:0;background:linear-gradient(90deg,#141018f2 0%,#141018b0 43%,transparent 80%)}.hero-content{position:relative;z-index:1;padding:72px 64px 56px;max-width:620px}.eyebrow{display:inline-flex;align-items:center;gap:8px;text-transform:uppercase;font-size:11px;letter-spacing:.18em;color:#ffabc9;font-weight:800}.eyebrow span{height:7px;width:7px;border-radius:50%;background:var(--pink);box-shadow:0 0 15px var(--pink)}h1{font-size:clamp(42px,6vw,74px);line-height:.97;letter-spacing:-.065em;margin:18px 0 22px}.hero p{color:#d0cad1;max-width:500px;font-size:16px}.meta{display:flex;gap:14px;flex-wrap:wrap;align-items:center;color:#d5d5db;font-size:13px;margin:22px 0}.meta b{color:#fff}.tag{padding:4px 8px;border:1px solid #ffffff33;border-radius:5px;font-size:11px}.buttons{display:flex;gap:12px}.btn{display:inline-flex;align-items:center;gap:9px;padding:13px 19px;border-radius:10px;font-weight:750;font-size:14px;cursor:pointer;border:1px solid transparent}.btn-primary{background:#fff;color:#111;box-shadow:0 10px 25px #0005}.btn-primary:hover{background:#ffeff5}.btn-ghost{background:#ffffff12;border-color:#ffffff30;color:#fff}.btn-ghost:hover{background:#ffffff20}
                    .section{padding:38px 0 0}.section-head{display:flex;align-items:end;justify-content:space-between;margin-bottom:17px}.section h2{font-size:22px;margin:0;letter-spacing:-.035em}.section-head a{font-size:13px;color:var(--pink);font-weight:700}.rail{display:grid;grid-template-columns:repeat(5,1fr);gap:17px}.movie{min-width:0}.poster{aspect-ratio:2/2.85;border-radius:14px;position:relative;overflow:hidden;background:var(--panel2);box-shadow:0 15px 30px #0005;transition:transform .25s ease,box-shadow .25s ease}.poster:hover{transform:translateY(-6px);box-shadow:0 22px 35px #0008}.poster:after{content:"";position:absolute;inset:0;background:linear-gradient(180deg,transparent 50%,#000b 100%)}.poster1{background:linear-gradient(180deg,#1110 38%,#161426cc),url('https://images.unsplash.com/photo-1518770660439-4636190af475?auto=format&fit=crop&w=700&q=80') center/cover}.poster2{background:linear-gradient(180deg,#1110 38%,#102130dd),url('https://images.unsplash.com/photo-1558494949-ef010cbdcc31?auto=format&fit=crop&w=700&q=80') center/cover}.poster3{background:linear-gradient(180deg,#1110 38%,#341b21dd),url('https://images.unsplash.com/photo-1526374965328-7f61d4dc18c5?auto=format&fit=crop&w=700&q=80') center/cover}.poster4{background:linear-gradient(180deg,#1110 38%,#201d37dd),url('https://images.unsplash.com/photo-1563986768609-322da13575f3?auto=format&fit=crop&w=700&q=80') center/cover}.poster5{background:linear-gradient(180deg,#1110 38%,#2d1a12dd),url('https://images.unsplash.com/photo-1504639725590-34d0984388bd?auto=format&fit=crop&w=700&q=80') center/cover}.poster-copy{position:absolute;z-index:1;bottom:13px;left:14px;right:12px}.poster-copy strong{display:block;font-size:15px}.poster-copy small{display:block;color:#c7c6ce;margin-top:3px;font-size:11px}.play{position:absolute;z-index:2;right:12px;top:12px;width:31px;height:31px;border-radius:50%;display:grid;place-items:center;background:#fff;color:#111;font-size:12px;opacity:0;transform:translateY(5px);transition:.2s}.poster:hover .play{opacity:1;transform:none}.rating{color:#ffd166;font-size:11px;margin-top:8px}.rating span{color:#9498a5;margin-left:5px}
                    .strip{margin:38px 0 54px;display:grid;grid-template-columns:1.3fr 1fr 1fr;gap:14px}.mini{border:1px solid var(--line);border-radius:16px;padding:18px;background:linear-gradient(135deg,#161826,#101117);display:flex;align-items:center;gap:14px}.mini-icon{width:38px;height:38px;border-radius:11px;display:grid;place-items:center;background:#ff4d8d1c;color:#ff89b4;font-weight:900}.mini strong{display:block;font-size:14px}.mini small{color:var(--muted);font-size:11px}.footer{border-top:1px solid var(--line);padding:26px 0 34px;color:#757987;font-size:12px;display:flex;justify-content:space-between;gap:20px}.footer b{color:#c7c8ce}
                    @media(max-width:900px){.nav-links{display:none}.search{width:145px}.hero-content{padding:58px 38px}.rail{grid-template-columns:repeat(3,1fr)}.strip{grid-template-columns:1fr}.hero{min-height:460px}}
                    @media(max-width:600px){.shell{padding:0 16px}.nav{height:70px}.search{display:none}.hamb{display:block;font-size:23px}.hero{border-radius:20px;min-height:520px;background-position:62% center}.hero-content{padding:44px 25px}.hero p{font-size:14px}.rail{display:flex;overflow-x:auto;padding-bottom:10px;scroll-snap-type:x mandatory}.movie{flex:0 0 160px;scroll-snap-align:start}.section{padding-top:30px}.footer{display:block}.footer span{display:block;margin-top:8px}}
                  </style>
                </head>
                <body>
                  <div class="shell">
                    <nav class="nav"><a class="brand" href="#"><span class="brand-mark"><svg viewBox="0 0 24 24"><path d="M7 3.5 19 12 7 20.5v-17Z"/></svg></span>LABFORGE</a><div class="nav-links"><a href="#">Overview</a><a href="#labs">DevOps</a><a href="#labs">Java</a><a href="#labs">Security</a></div><div class="nav-actions"><input class="search" placeholder="Search labs" aria-label="Search labs"><span class="avatar">LF</span><span class="hamb">☰</span></div></nav>
                    <main>
                      <section class="hero"><div class="hero-content"><div class="eyebrow"><span></span> Hands-on engineering track</div><h1>Build pipelines.<br>Harden the stack.</h1><p>Practice Spring Boot services, CI/CD automation, container rollouts, JVM tuning, and OWASP defense in one lab app.</p><div class="meta"><b>LAB 01</b><span class="tag">CORE</span><span>45 min</span><span>Java · Docker · AppSec</span></div><div class="buttons"><a class="btn btn-primary" href="#labs">▶ &nbsp;Explore labs</a><a class="btn btn-ghost" href="/health">✓ &nbsp;Health check</a></div></div></section>
                      <section class="section" id="labs"><div class="section-head"><h2>Core lab modules</h2><a href="/api/info">API info →</a></div><div class="rail">
                        <article class="movie"><div class="poster poster1"><span class="play">▶</span><div class="poster-copy"><strong>Spring Boot REST</strong><small>Java · Maven</small></div></div><div class="rating">★ Lab 01 <span>Controllers &amp; DI</span></div></article>
                        <article class="movie"><div class="poster poster2"><span class="play">▶</span><div class="poster-copy"><strong>Jenkins CI/CD</strong><small>Pipelines · Build</small></div></div><div class="rating">★ Lab 02 <span>Automation</span></div></article>
                        <article class="movie"><div class="poster poster3"><span class="play">▶</span><div class="poster-copy"><strong>Docker &amp; K8s</strong><small>Images · Probes</small></div></div><div class="rating">★ Lab 03 <span>Containers</span></div></article>
                        <article class="movie"><div class="poster poster4"><span class="play">▶</span><div class="poster-copy"><strong>OWASP Defense</strong><small>Headers · Auth</small></div></div><div class="rating">★ Lab 04 <span>AppSec</span></div></article>
                        <article class="movie"><div class="poster poster5"><span class="play">▶</span><div class="poster-copy"><strong>JVM Diagnostics</strong><small>GC · Threads</small></div></div><div class="rating">★ Lab 05 <span>Observability</span></div></article>
                      </div></section>
                      <section class="strip">
                        <div class="mini"><div class="mini-icon">CI</div><div><strong>Pipeline verification</strong><small>Built for Jenkins CI/CD · Maven · Docker · Kubernetes</small></div></div>
                        <div class="mini"><div class="mini-icon">JVM</div><div><strong>Runtime telemetry</strong><small>Health endpoints and predictable startup</small></div></div>
                        <div class="mini"><div class="mini-icon">SEC</div><div><strong>Baseline hardening</strong><small>Safe response headers for classroom demos</small></div></div>
                      </section>
                    </main>
                    <footer class="footer"><b>◈ LABFORGE</b><span>Curriculum: DevOps · Java · Cybersecurity</span><span>Educational Lab Edition</span></footer>
                  </div>
                </body></html>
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

        @GetMapping(value = "/api/info", produces = MediaType.APPLICATION_JSON_VALUE)
        public String info() {
            return "{\"app\":\"labforge\",\"status\":\"UP\",\"tracks\":[\"devops\",\"java\",\"cybersecurity\"]}";
        }
    }
}
