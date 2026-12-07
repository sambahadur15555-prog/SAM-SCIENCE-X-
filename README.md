# SAM SCIENCE LAB X

Class XI learning APK. Class XII is intentionally excluded and will be a separate future project.

## Features in this starter release
- Dark cyber-science interface
- Six subject modules: Biology, Chemistry, Physics, Mathematics, English and Nepali
- Chapter lesson pages with key terms and Nepali meanings
- MCQ chapter quiz engine with explanations and score
- Local progress persistence using Android SQLite
- ChatGPT and YouTube external links
- Offline-first bundled starter content

## Build with GitHub Actions
1. Create a GitHub repository named `SAM-SCIENCE-X`.
2. Upload/push the complete contents of this folder to the `main` branch.
3. Open the repository's **Actions** tab.
4. Select **Build SAM SCIENCE LAB X APK** and run it, or let the workflow run after push.
5. Open the successful workflow run and download artifact `SAM-SCIENCE-LAB-X-debug`.
6. Extract the ZIP and install `app-debug.apk` on your Android phone.

## Termux push commands
After extracting this project into `~/SAM-SCIENCE-X`, run:

```bash
cd ~/SAM-SCIENCE-X
git init
git add .
git commit -m "Build SAM SCIENCE LAB X Class XI"
git branch -M main
git remote add origin https://github.com/YOUR_GITHUB_USERNAME/SAM-SCIENCE-X.git
git push -u origin main
```

Replace `YOUR_GITHUB_USERNAME` with your GitHub username. If the repository already exists locally, do not repeat `git init`; use `git add .`, `git commit`, and `git push`.

## Content accuracy
The included chapters and questions are starter examples, not a complete transcription of NEB/CDC textbooks or past papers. Expand chapter content only from verified, legally usable source material. Keep source title, edition/year and page reference when importing learning material.

## Compatibility
- minSdk 23
- compileSdk 35
- Android Gradle Plugin 8.7.3
- Gradle 8.9
- Java 17
