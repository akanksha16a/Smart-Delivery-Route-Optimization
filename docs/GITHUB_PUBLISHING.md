# Publish the project to GitHub (Windows)

## 1. Create a repository
1. Sign in to GitHub in a browser.
2. Click **New repository**.
3. Repository name: `smart-delivery-route-optimization`.
4. Choose Private or Public according to your institution's rules.
5. Do not initialize with a README if you already have this project README.
6. Create repository and copy its HTTPS URL, for example `https://github.com/YOUR-USERNAME/smart-delivery-route-optimization.git`.

## 2. Install and configure Git
Install Git for Windows. Open a new PowerShell terminal and verify:
```powershell
git --version
```
Set commit identity (use your own account details):
```powershell
git config --global user.name "Your Name"
git config --global user.email "your-verified-email@example.com"
```
Use Git Credential Manager/browser sign-in when prompted. Never put a GitHub password or personal access token in a source file.

## 3. Review files before committing
From the extracted project root:
```powershell
cd C:\Projects\Smart_Delivery_Route_Optimization
```
Check `.gitignore` and ensure `.env` is not tracked. Never commit passwords, database dumps with personal information, API keys, tokens, private keys, or local IDE files. The provided sample datasets are academic inputs; follow the institution's sharing/privacy rules before publishing them publicly.

## 4. Initialize, commit and push
```powershell
git init
git add .
git status
```
Review the staged file list carefully. Then:
```powershell
git commit -m "Initial commit: Smart Delivery Route Optimization System"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/smart-delivery-route-optimization.git
git push -u origin main
```
Replace the URL with the repository URL copied from GitHub. Complete browser authentication if prompted.

## 5. Verify and maintain
Refresh the GitHub repository page. Confirm README renders and frontend/backend/database/docs folders appear. Copy the repository URL into the workbook submission evidence area if appropriate. For later updates:
```powershell
git add .
git status
git commit -m "Describe the change"
git push
```

## 6. Recommended README content
The root `README.md` already documents the project overview, folder structure, data files, baseline metrics, heuristic and assumptions, Windows setup, tests and limitations. Add your screenshots and actual run results only after generating them.
