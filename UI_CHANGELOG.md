# Cinewave UI refresh

## What changed

- Replaced the minimal demo panel with a responsive streaming-style movie landing page.
- Added the custom **Cinewave** wordmark and inline SVG play logo, so branding works without an extra asset pipeline.
- Added hero feature section with CTA buttons, metadata, and cinema backdrop.
- Added trending movie rail with five posters, hover play affordances, ratings, and match scores.
- Added service highlights for personalised recommendations, 4K streaming, and watch-anywhere support.
- Added responsive layouts for desktop, tablet, and mobile widths.
- Preserved `/health` for Kubernetes probes and monitoring.
- Preserved Maven, Docker, Kubernetes, and NodePort deployment assumptions.

## Asset note

The movie photography uses public Unsplash image URLs in CSS. For a fully air-gapped deployment, download approved images into `src/main/resources/static/` and replace the CSS URLs with local asset paths.
