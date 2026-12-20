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
                  <title>Shahebaz Learn Studio — DevOps, Java &amp; Security Labs</title>
                  <style>
                    :root{--bg:#08090d;--panel:#11131b;--panel2:#171923;--text:#f7f7f4;--muted:#a4a7b2;--line:#292c38;--pink:#ff4d8d;--purple:#8d6bff;--cyan:#71e5e0}
                    *{box-sizing:border-box} body{margin:0;background:var(--bg);color:var(--text);font-family:Inter,ui-sans-serif,system-ui,-apple-system,Segoe UI,Roboto,Arial,sans-serif;line-height:1.45}
                    body:before{content:"";position:fixed;inset:0;pointer-events:none;opacity:.18;background-image:radial-gradient(#fff .55px,transparent .55px);background-size:5px 5px;mix-blend-mode:soft-light}
                    a{color:inherit;text-decoration:none}.shell{max-width:1240px;margin:auto;padding:0 28px}.nav{height:82px;display:flex;align-items:center;justify-content:space-between;gap:32px;position:relative;z-index:2}.brand{display:flex;align-items:center;gap:12px;font-weight:800;letter-spacing:-.04em;font-size:22px}.brand-mark{width:38px;height:38px;display:grid;place-items:center;border-radius:12px;background:linear-gradient(135deg,var(--pink),#ff8958);box-shadow:0 8px 25px #ff4d8d44}.brand-mark svg{width:21px;fill:white}.nav-links{display:flex;gap:27px;color:var(--muted);font-size:14px}.nav-links a:first-child{color:#fff}.nav-actions{display:flex;align-items:center;gap:16px}.search{width:210px;background:#13151d;border:1px solid var(--line);border-radius:99px;color:#fff;padding:10px 15px;outline:none}.search::placeholder{color:#707582}.avatar{width:34px;height:34px;border-radius:50%;background:linear-gradient(135deg,#fdc4d8,#856bff);border:2px solid #fff5;display:grid;place-items:center;font-size:11px;font-weight:800;color:#17131e}.hamb{display:none}
                    .hero{min-height:480px;border-radius:28px;overflow:hidden;position:relative;background:linear-gradient(90deg,#17111a 0%,#17111acc 38%,#17111a1a 74%),linear-gradient(180deg,#0000 45%,var(--bg) 100%),url('https://images.unsplash.com/photo-1555066931-4365d14bab8c?auto=format&fit=crop&w=1800&q=85') center/cover;box-shadow:0 26px 80px #0008}.hero:after{content:"";position:absolute;inset:0;background:linear-gradient(90deg,#141018f2 0%,#141018b0 43%,transparent 80%)}.hero-content{position:relative;z-index:1;padding:72px 64px 56px;max-width:620px}.eyebrow{display:inline-flex;align-items:center;gap:8px;text-transform:uppercase;font-size:11px;letter-spacing:.18em;color:#ffabc9;font-weight:800}.eyebrow span{height:7px;width:7px;border-radius:50%;background:var(--pink);box-shadow:0 0 15px var(--pink)}h1{font-size:clamp(42px,6vw,74px);line-height:.97;letter-spacing:-.065em;margin:18px 0 22px}.hero p{color:#d0cad1;max-width:490px;font-size:16px}.meta{display:flex;gap:14px;flex-wrap:wrap;align-items:center;color:#d5d5db;font-size:13px;margin:22px 0}.meta b{color:#fff}.tag{padding:4px 8px;border:1px solid #ffffff33;border-radius:5px;font-size:11px}.buttons{display:flex;gap:12px;flex-wrap:wrap}.btn{display:inline-flex;align-items:center;gap:9px;padding:13px 19px;border-radius:10px;font-weight:750;font-size:14px;cursor:pointer;border:1px solid transparent}.btn-primary{background:#fff;color:#111;box-shadow:0 10px 25px #0005}.btn-primary:hover{background:#ffeff5}.btn-ghost{background:#ffffff12;border-color:#ffffff30;color:#fff}.btn-ghost:hover{background:#ffffff20}
                    .section{padding:38px 0 0}.section-head{display:flex;align-items:end;justify-content:space-between;margin-bottom:17px}.section h2{font-size:22px;margin:0;letter-spacing:-.
