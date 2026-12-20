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
                    .signup input{flex:1 1 280px;min-height:54px;padding:0 16px;border-radius:4px;border:1px solid rgba(255,255,255,.35);background:rgba(22
