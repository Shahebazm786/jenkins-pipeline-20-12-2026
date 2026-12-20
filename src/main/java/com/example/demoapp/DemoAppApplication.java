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
                  <title>StreamFlix — Unlimited movies, TV shows, and more</title>
                  <style>
                    :root{--bg:#000;--panel:#141414;--card:#1f1f1f;--text:#fff;--muted:#b3b3b3;--red:#e50914;--red-hover:#f6121d;--line:#2d2d2d}
                    *{box-sizing:border-box}
                    body{margin:0;background:var(--bg);color:var(--text);font-family:Inter,ui-sans-serif,system-ui,-apple-system,Segoe UI,Roboto,Arial,sans-serif;line-height:1.45}
                    a{color:inherit;text-decoration:none}
                    .hero{position:relative;min-height:88vh;display:flex;flex-direction:column;background:linear-gradient(180deg,rgba(0,0,0,.78) 0%,rgba(0,0,0,.45) 45%,rgba(0,0,0,.92) 100%),url('https://images.unsplash.com/photo-1489599849927-2ee91cede3ba?auto=format&fit=crop&w=1800&q=80') center/cover}
                    .topbar{max-width:1240px;width:100%;margin:0 auto;padding:24px 32px;display:flex;align-items:center;justify-content:space-between;gap:16px}
                    .logo{font-size:clamp(24px,3.2vw,36px);font-weight:900;letter-spacing:.08em;color:var(--red);text-transform:uppercase}
                    .nav-right{display:flex;align-items:center;gap:12px}
                    .pill{background:rgba(20,20,20,.78);border:1px solid rgba(255,255,255,.3);color:#fff;padding:8px 14px;border-radius:4px;font-size:13px}
                    .btn-red{background:var(--red);color:#fff;border:none;border-radius:4px;padding:10px 18px;font-weight:700;font-size:14px;cursor:pointer;display:inline-flex;align-items:center;justify-content:center;gap:8px}
                    .btn-red:hover{background:var(--red-hover)}
                    .hero-inner{max-width:760px;margin:auto;padding:48px 24px 80px;text-align:center}
                    h1{font-size:clamp(34px,5.6vw,60px);line-height:1.1;letter-spacing:-.02em;margin:0 0 16px;font-weight:900}
                    .sub{font-size:clamp(18px,2.2vw,24px);margin:0 0 12px;font-weight:500}
                    .desc{color:#d4d4d4;font-size:16px;margin:0 0 26px}
                    .signup{display:flex;gap:10px;max-width:580px;margin:0 auto;flex-wrap:wrap;justify-content:center}
                    .signup input{flex:1 1 280px;min-height:54px;padding:0 16px;border-radius:4px;border:1px solid rgba(255,255,255,.35);background:rgba(22,22,22,.82);color:#fff;font-size:15px;outline:none}
                    .signup .btn-red{min-height:54px;padding:0 26px;font-size:18px}
                    .divider{height:8px;background:#232323}
                    .section{max-width:1240px;margin:0 auto;padding:64px 32px}
                    .section h2{font-size:clamp(24px,3vw,34px);margin:0 0 22px;font-weight:800}
                    .row{display:grid;grid-template-columns:repeat(5,1fr);gap:16px}
                    .tile{position:relative;aspect-ratio:2/2.85;border-radius:8px;overflow:hidden;background:var(--card);border:1px solid var(--line)}
                    .tile:after{content:"";position:absolute;inset:0;background:linear-gradient(180deg,transparent 48%,rgba(0,0,0,.9) 100%)}
                    .t1{background:url('https://images.unsplash.com/photo-1536440136628-849c177e76a1?auto=format&fit=crop&w=700&q=80') center/cover}
                    .t2{background:url('https://images.unsplash.com/photo-1440404653325-ab127d49abc1?auto=format&fit=crop&w=700&q=80') center/cover}
                    .t3{background:url('https://images.unsplash.com/photo-1517604931442-7e0c8ed2963c?auto=format&fit=crop&w=700&q=80') center/cover}
                    .t4{background:url('https://images.unsplash.com/photo-1535016120720-40c646be5580?auto=format&fit=crop&w=700&q=80') center/cover}
                    .t5{background:url('https://images.unsplash.com/photo-1485846234645-a62644f84728?auto=format&fit=crop&w=700&q=80') center/cover}
                    .rank{position:absolute;left:8px;bottom:4px;z-index:2;font-size:64px;line-height:1;font-weight:900;color:#000;-webkit-text-stroke:2px #fff}
                    .tile-label{position:relative;z-index:2;height:100%;display:flex;align-items:flex-end;padding:12px 12px 12px 62px;font-weight:700;font-size:14px}
                    .reasons{display:grid;grid-template-columns:repeat(4,1fr);gap:16px}
                    .reason{background:linear-gradient(145deg,#192147,#121214);border:1px solid var(--line);border-radius:14px;padding:24px;min-height:210px;display:flex;flex-direction:column;justify-content:space-between}
                    .reason h3{margin:0 0 10px;font-size:20px}
                    .reason p{margin:0;color:var(--muted);font-size:14px}
                    .faq{display:grid;gap:8px}
                    details{background:var(--panel);border:1px solid var(--line);border-radius:4px}
                    summary{list-style:none;cursor:pointer;padding:22px 24px;font-size:18px;font-weight:600;display:flex;justify-content:space-between;align-items:center}
                    summary::-webkit-details-marker{display:none}
                    summary:after{content:"+";font-size:28px;font-weight:300}
                    details[open] summary:after{content:"×"}
                    details .ans{padding:0 24px 22px;color:#d4d4d4;font-size:16px;border-top:1px solid var(--line)}
                    footer{max-width:1240px;margin:0 auto;padding:48px 32px 64px;color:var(--muted);font-size:13px}
                    .foot-grid{display:grid;grid-template-columns:repeat(4,1fr);gap:12px;margin:20px 0 28px}
                    .foot-grid a{text-decoration:underline}
                    @media(max-width:960px){.row{grid-template-columns:repeat(3,1fr)}.reasons{grid-template-columns:repeat(2,1fr)}.foot-grid{grid-template-columns:repeat(2,1fr)}}
                    @media(max-width:600px){.topbar,.section,footer{padding-left:18px;padding-right:18px}.row{grid-template-columns:repeat(2,1fr)}.reasons,.foot-grid{grid-template-columns:1fr}}
                  </style>
                </head>
                <body>
                  <header class="hero">
                    <div class="topbar">
                      <a class="logo" href="/">STREAMFLIX</a>
                      <div class="nav-right">
                        <span class="pill">English</span>
                        <a class="btn-red" href="#faq">Sign In</a>
                      </div>
                    </div>
                    <div class="hero-inner">
                      <h1>Unlimited movies, TV shows, and more</h1>
                      <p class="sub">Starts at ₹149. Cancel at any time.</p>
                      <p class="desc">Ready to watch? Enter your email to create or restart your membership.</p>
                      <form class="signup" action="/api/preview" method="get">
                        <input type="email" name="email" placeholder="Email address" aria-label="Email address" required>
                        <button class="btn-red" type="submit">Get Started &gt;</button>
                      </form>
                    </div>
                  </header>
                  <div class="divider"></div>
                  <section class="section">
                    <h2>Trending Now</h2>
                    <div class="row">
                      <article class="tile t1"><span class="rank">1</span><div class="tile-label">Night Signal</div></article>
                      <article class="tile t2"><span class="rank">2</span><div class="tile-label">Red Horizon</div></article>
                      <article class="tile t3"><span class="rank">3</span><div class="tile-label">Glass Harbor</div></article>
                      <article class="tile t4"><span class="rank">4</span><div class="tile-label">Zero Hour</div></article>
                      <article class="tile t5"><span class="rank">5</span><div class="tile-label">Afterglow</div></article>
                    </div>
                  </section>
                  <div class="divider"></div>
                  <section class="section">
                    <h2>More Reasons to Join</h2>
                    <div class="reasons">
                      <div class="reason"><div><h3>Enjoy on your TV</h3><p>Watch on smart TVs, PlayStation, Xbox, Chromecast, Apple TV, Blu-ray players and more.</p></div><div>TV</div></div>
                      <div class="reason"><div><h3>Download your shows</h3><p>Save your favourites easily and always have something to watch offline.</p></div><div>DL</div></div>
                      <div class="reason"><div><h3>Watch everywhere</h3><p>Stream unlimited movies and TV shows on your phone, tablet, laptop, and TV.</p></div><div>ALL</div></div>
                      <div class="reason"><div><h3>Create profiles for kids</h3><p>Send kids on adventures with their favourite characters in a space made just for them.</p></div><div>KIDS</div></div>
                    </div>
                  </section>
                  <div class="divider"></div>
                  <section class="section" id="faq">
                    <h2>Frequently Asked Questions</h2>
                    <div class="faq">
                      <details><summary>What is StreamFlix?</summary><div class="ans">A Spring Boot demo
