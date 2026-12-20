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
                  <meta name="theme-color" content="#000000">
                  <title>StreamFlix — Unlimited movies, TV shows &amp; labs</title>
                  <style>
                    :root{--bg:#000;--panel:#141414;--card:#1f1f1f;--text:#fff;--muted:#b3b3b3;--red:#e50914;--red-hover:#f6121d;--line:#2d2d2d}
                    *{box-sizing:border-box}
                    body{margin:0;background:var(--bg);color:var(--text);font-family:Inter,ui-sans-serif,system-ui,-apple-system,Segoe UI,Roboto,Arial,sans-serif;line-height:1.45}
                    a{color:inherit;text-decoration:none}
                    .hero{position:relative;min-height:84vh;display:flex;flex-direction:column;background:linear-gradient(180deg,rgba(0,0,0,.82) 0%,rgba(0,0,0,.48) 45%,rgba(0,0,0,.94) 100%),url('https://images.unsplash.com/photo-1489599849927-2ee91cede3ba?auto=format&fit=crop&w=1800&q=80') center/cover}
                    .topbar{max-width:1240px;width:100%;margin:0 auto;padding:22px 32px;display:flex;align-items:center;justify-content:space-between;gap:16px;flex-wrap:wrap}
                    .logo{font-size:clamp(22px,3vw,34px);font-weight:900;letter-spacing:.08em;color:var(--red);text-transform:uppercase}
                    .nav-right{display:flex;align-items:center;gap:10px;flex-wrap:wrap}
                    .search{width:200px;background:rgba(20,20,20,.82);border:1px solid rgba(255,255,255,.3);border-radius:4px;color:#fff;padding:8px 12px;font-size:13px;outline:none}
                    .pill{background:rgba(20,20,20,.78);border:1px solid rgba(255,255,255,.3);color:#fff;padding:8px 14px;border-radius:4px;font-size:13px}
                    .btn-red{background:var(--red);color:#fff;border:none;border-radius:4px;padding:10px 18px;font-weight:700;font-size:14px;cursor:pointer;display:inline-flex;align-items:center;justify-content:center;gap:8px}
                    .btn-red:hover{background:var(--red-hover)}
                    .btn-ghost{background:rgba(255,255,255,.14);color:#fff;border:1px solid rgba(255,255,255,.35);border-radius:4px;padding:12px 20px;font-weight:700;font-size:15px;cursor:pointer}
                    .hero-inner{max-width:780px;margin:auto;padding:44px 24px 72px;text-align:center}
                    h1{font-size:clamp(34px,5.5vw,60px);line-height:1.1;letter-spacing:-.02em;margin:0 0 16px;font-weight:900}
                    .sub{font-size:clamp(18px,2.2vw,24px);margin:0 0 12px;font-weight:500}
                    .desc{color:#d4d4d4;font-size:16px;margin:0 0 24px}
                    .signup{display:flex;gap:10px;max-width:580px;margin:0 auto 18px;flex-wrap:wrap;justify-content:center}
                    .signup input{flex:1 1 280px;min-height:54px;padding:0 16px;border-radius:4px;border:1px solid rgba(255,255,255,.35);background:rgba(22,22,22,.85);color:#fff;font-size:15px;outline:none}
                    .signup .btn-red{min-height:54px;padding:0 26px;font-size:18px}
                    .hero-cta{display:flex;gap:12px;justify-content:center;flex-wrap:wrap}
                    .divider{height:8px;background:#232323}
                    .section{max-width:1240px;margin:0 auto;padding:56px 32px}
                    .section h2{font-size:clamp(24px,3vw,34px);margin:0 0 22px;font-weight:800}
                    .row{display:grid;grid-template-columns:repeat(5,1fr);gap:16px}
                    .tile{position:relative;aspect-ratio:2/2.85;border-radius:8px;overflow:hidden;background:var(--card);border:1px solid var(--line);cursor:pointer;transition:transform .2s ease}
                    .tile:hover{transform:translateY(-5px)}
                    .tile[hidden]{display:none}
                    .tile:after{content:"";position:absolute;inset:0;background:linear-gradient(180deg,transparent 46%,rgba(0,0,0,.92) 100%)}
                    .t1{background:url('https://images.unsplash.com/photo-1536440136628-849c177e76a1?auto=format&fit=crop&w=700&q=80') center/cover}
                    .t2{background:url('https://images.unsplash.com/photo-1440404653325-ab127d49abc1?auto=format&fit=crop&w=700&q=80') center/cover}
                    .t3{background:url('https://images.unsplash.com/photo-1517604931442-7e0c8ed2963c?auto=format&fit=crop&w=700&q=80') center/cover}
                    .t4{background:url('https://images.unsplash.com/photo-1535016120720-40c646be5580?auto=format&fit=crop&w=700&q=80') center/cover}
                    .t5{background:url('https://images.unsplash.com/photo-1485846234645-a62644f84728?auto=format&fit=crop&w=700&q=80') center/cover}
                    .rank{position:absolute;left:8px;bottom:4px;z-index:2;font-size:64px;line-height:1;font-weight:900;color:#000;-webkit-text-stroke:2px #fff}
                    .tile-label{position:relative;z-index:2;height:100%;display:flex;align-items:flex-end;padding:12px 12px 12px 62px;font-weight:700;font-size:14px}
                    .play-badge{position:absolute;top:12px;right:12px;z-index:2;background:rgba(0,0,0,.78);border:1px solid rgba(255,255,255,.35);color:#fff;border-radius:999px;padding:5px 10px;font-size:11px;font-weight:700}
                    .reasons{display:grid;grid-template-columns:repeat(4,1fr);gap:16px}
                    .reason{background:linear-gradient(145deg,#192147,#121214);border:1px solid var(--line);border-radius:14px;padding:24px;min-height:190px;display:flex;flex-direction:column;justify-content:space-between}
                    .reason h3{margin:0 0 10px;font-size:20px}
                    .reason p{margin:0;color:var(--muted);font-size:14px}
                    .faq{display:grid;gap:8px}
                    details{background:var(--panel);border:1px solid var(--line);border-radius:4px}
                    summary{list-style:none;cursor:pointer;padding:22px 24px;font-size:18px;font-weight:600;display:flex;justify-content:space-between;align-items:center}
                    summary::-webkit-details-marker{display:none}
                    summary:after{content:"+";font-size:28px;font-weight:300}
                    details[open] summary:after{content:"×"}
                    details .ans{padding:0 24px 22px;color:#d4d4d4;font-size:16px;border-top:1px solid var(--line)}
                    dialog{border:1px solid var(--line);border-radius:12px;background:#111;color:#fff;width:min(920px,calc(100vw - 32px));padding:0;box-shadow:0 28px 90px #000}
                    dialog::backdrop{background:rgba(0,0,0,.84)}
                    .player-top{display:flex;justify-content:space-between;align-items:center;padding:14px 18px;border-bottom:1px solid var(--line)}
                    .player-close{background:var(--red);color:#fff;border:none;border-radius:4px;padding:7px 12px;font-weight:700;cursor:pointer}
                    video{width:100%;max-height:70vh;display:block;background:#000}
                    footer{max-width:1240px;margin:0 auto;padding:48px 32px 64px;color:var(--muted);font-size:13px}
                    .foot-grid{display:grid;grid-template-columns:repeat(4,1fr);gap:12px;margin:20px 0 28px}
                    .foot-grid a{text-decoration:underline}
                    @media(max-width:960px){.row{grid-template-columns:repeat(3,1fr)}.reasons,.foot-grid{grid-template-columns:repeat(2,1fr)}}
                    @media(max-width:600px){.topbar,.section,footer{padding-left:18px;padding-right:18px}.row{grid-template-columns:repeat(2,1fr)}.reasons,.foot-grid{grid-template-columns:1fr}.search{display:none}}
                  </style>
                </head>
                <body>
                  <header class="hero">
                    <div class="topbar">
                      <a class="logo" href="/">STREAMFLIX</a>
                      <div class="nav-right">
                        <input id="titleSearch" class="search" placeholder="Search titles" aria-label="Search titles">
                        <span class="pill">English</span>
                        <button class="btn-red" type="button" id="openHeroPlayer">Play Trailer</button>
                      </div>
                    </div>
                    <div class="hero-inner">
                      <h1>Unlimited movies, TV shows, and more</h1>
                      <p class="sub">Starts at ₹149. Cancel at any time.</p>
                      <p class="desc">Ready to watch? Enter your email to preview membership or click any card below to stream sample video.</p>
                      <form class="signup" action="/api/preview" method="get">
                        <input type="email" name="email" placeholder="Email address" aria-label="Email address" required>
                        <button class="btn-red" type="submit">Get Started &gt;</button>
                      </form>
                      <div class="hero-cta">
                        <button class="btn-ghost" type="button" id="openHeroPlayerSecondary">▶ Watch Featured Stream</button>
                        <a class="btn-ghost" href="#trending">Browse Trending</a>
                      </div>
                    </div>
                  </header>
                  <div class="divider"></div>
                  <section class="section" id="trending">
                    <h2>Trending Now</h2>
                    <div class="row">
                      <article class="tile t1" data-title="Big Buck Bunny (Demo)" data-src="https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4"><span class="play-badge">▶ Play</span><span class="rank">1</span><div class="tile-label">Big Buck Bunny</div></article>
                      <article class="tile t2" data-title="Elephant's Dream (Demo)" data-src="https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4"><span class="play-badge">▶ Play</span><span class="rank">2</span><div class="tile-label">Elephant's Dream</div></article>
                      <article class="tile t3" data-title="Sintel (Demo)" data-src="https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/Sintel.mp4"><span class="play-badge">▶ Play</span><span class="rank">3</span><div class="tile-label">Sintel</div></article>
                      <article class="tile t4" data-title="Tears of Steel (Demo)" data-src="https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/TearsOfSteel.mp4"><span class="play-badge">▶ Play</span><span class="rank">4</span><div class="tile-label">Tears of Steel</div></article>
                      <article class="tile t5" data-title="For Bigger Blazes (Demo)" data-src="https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4"><span class="play-badge">▶ Play</span><span class="rank">5</span><div class="tile-label">For Bigger Blazes</div></article>
                    </div>
                  </section>
                  <div class="divider"></div>
                  <section class="section">
                    <h2>More Reasons to Join</h2>
                    <div class="reasons">
                      <div class="reason"><div><h3>Enjoy on your TV</h3><p>Watch on smart TVs, browsers, and Kubernetes-backed lab nodes.</p></div><div>TV</div></div>
                      <div class="reason"><div><h3>Download your shows</h3><p>Test range requests, caching, and CDN delivery in your lab.</p></div><div>DL</div></div>
                      <div class="reason"><div><h3>Watch everywhere</h3><p>Responsive layout built for desktop, tablet, and mobile viewports.</p></div><div>ALL</div></div>
                      <div class="reason"><div><h3>CI/CD verified</h3><p>Includes /health, /ready, and /api/info endpoints for Jenkins.</p></div><div>CI</div></div>
                    </div>
                  </section>
                  <div class="divider"></div>
                  <section class="section" id="faq">
                    <h2>Frequently Asked Questions</h2>
                    <div class="faq">
                      <details><summary>Is this an official Netflix app?</summary><div class="ans">No. It is an educational UI/streaming replica built for Java, Jenkins CI/CD, Docker, and Kubernetes demos.</div></details>
                      <details><summary>How does video playback work?</summary><div class="ans">Clicking any tile opens an HTML5 <code>&lt;video&gt;</code> modal streaming public Blender/Google test MP4 clips.</div></details>
                      <details><summary>Which endpoints does Jenkins check?</summary><div class="ans">Use <code>/health</code> and <code>/ready</code> for container probes and <code>/api/info</code> for JSON checks.</div></details>
                    </div>
                  </section>
                  <footer>
                    <div>Demo streaming lab · StreamFlix Replica</div>
                    <div class="foot-grid">
                      <a href="/health">Health Check</a>
                      <a href="/ready">Ready Check</a>
                      <a href="/api/info">API Info</a>
                      <a href="/">Home</a>
                    </div>
                    <div>Jenkins CI/CD · Maven · SonarQube · Docker · Kubernetes</div>
                  </footer>
                  <dialog id="playerModal">
                    <div class="player-top">
                      <strong id="playerTitle">Now Playing</strong>
                      <button class="player-close" type="button" id="closePlayer">Close</button>
                    </div>
                    <video id="videoPlayer" controls preload="metadata" playsinline></video>
                  </dialog>
                  <script>
                    const modal = document.getElementById('playerModal');
                    const video = document.getElementById('videoPlayer');
                    const titleEl = document.getElementById('playerTitle');
                    function openVideo(title, src) {
                      titleEl.textContent = title;
                      video.src = src;
                      modal.showModal();
                      video.play().catch(() => {});
                    }
                    document.querySelectorAll('.tile').forEach(tile => {
                      tile.addEventListener('click', () => openVideo(tile.dataset.title, tile.dataset.src));
                    });
                    const featuredSrc = 'https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4';
                    document.getElementById('openHeroPlayer')?.addEventListener('click', () => openVideo('Featured Trailer — Big Buck Bunny', featuredSrc));
                    document.getElementById('openHeroPlayerSecondary')?.addEventListener('click', () => openVideo('Featured Trailer — Big Buck Bunny', featuredSrc));
                    document.getElementById('closePlayer')?.addEventListener('click', () => {
                      video.pause();
                      video.removeAttribute('src');
                      video.load();
                      modal.close();
                    });
                    document.getElementById('titleSearch')?.addEventListener('input', (e) => {
                      const q = e.target.value.trim().toLowerCase();
                      document.querySelectorAll('.tile').forEach(t => {
                        t.hidden = q.length > 0 && !t.dataset.title.toLowerCase().includes(q);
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

        @GetMapping(value = "/api/info", produces = MediaType.APPLICATION_JSON_VALUE)
        public String info() {
            return "{\"app\":\"streamflix-replica\",\"status\":\"UP\",\"player\":\"html5-video\"}";
        }

        @GetMapping(value = "/api/preview", produces = MediaType.APPLICATION_JSON_VALUE)
        public String preview() {
            return "{\"accepted\":true,\"message\":\"Demo signup received (no external storage)\"}";
        }
    }
}
