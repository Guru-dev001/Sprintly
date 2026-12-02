# Sprintly - build the signed Android update from GitHub

This repo contains the Sprintly v32 app (light theme by default, dark theme available in Settings) plus three home-screen widgets that follow the app theme (Today's Routine, Sprintly Notes 2x2 fixed size with swipe, Sprintly To-do).

## One-time setup: signing secrets (never put the key or password in the repo)
1. On your computer, turn your key into text:
   - Windows PowerShell: `[Convert]::ToBase64String([IO.File]::ReadAllBytes("sprintly-release.p12")) | Set-Clipboard`
   - Mac/Linux: `base64 -w0 sprintly-release.p12`
2. GitHub repo > Settings > Secrets and variables > Actions > New repository secret:
   - `SIGNING_KEYSTORE_BASE64` = the text from step 1
   - `SIGNING_KEYSTORE_PASSWORD` = your key password (alias is `sprintly`)

## Build
1. Upload everything in this folder to your repo (keep `.github`, `native`).
2. Repo > Actions > **Build Android APK** > Run workflow.
3. When green, download **Sprintly-apk** > `Sprintly-update.apk` and install it over the previous version.
   It uses the same key, so your data stays.

## Widgets
Long-press the home screen > Widgets > Sprintly. Open the app once after updating so the widgets fill with your data.
Tick/untick a habit or delete a note on the widget; the app applies it the next time it opens.

## Widgets follow the phone theme
Widgets switch between light and dark with the phone's own setting (Sprintly red accent, soft rounded cards, round check boxes).

## Google sign-in (login page: "Continue with Google")
One-time setup, about 10 minutes:
1. Google Cloud Console > APIs & Services > Credentials > Configure the OAuth consent screen (External, add your email as a test user, or publish).
2. Create **OAuth client ID** > **Web application**. Copy its Client ID (ends in `.apps.googleusercontent.com`). Also copy the Client secret.
3. Create **OAuth client ID** > **Android**: package name `com.sprintly.app`, SHA-1 of your release key. Get the SHA-1 with:
   `keytool -list -v -keystore sprintly-release.p12 -storetype PKCS12 -alias sprintly`
4. Supabase > Authentication > Providers > **Google**: switch on, paste the Web Client ID and secret, and switch on **Skip nonce checks**. Save.
5. GitHub repo > Settings > Secrets > Actions > new secret `GOOGLE_WEB_CLIENT_ID` = the Web Client ID from step 2.
6. Run **Build Android APK** again and install it. In the browser version the same button uses the normal Google redirect (add your site URL under Supabase > Authentication > URL Configuration).

## Cloud sync database (one-time)
In Supabase > SQL Editor, run `supabase_setup.sql` from this repo. It creates the `user_data`, `daily_progress` and `push_subscriptions` tables with row-level security so each user only sees their own rows.

## What changed in v32
- Sync: edits that could not be uploaded are kept and retried; a pull no longer overwrites them. Guest data is carried into the first account you sign in with.
- The app reloads itself when the date changes while it is open.
- Future days can no longer be ticked. Streak = days with at least half of the habits done.
- Unfinished to-dos from the last 7 days move to today once.
- Notifications are rescheduled when you tick a habit; no duplicate pop-up on the phone.
- Widgets: ticks are matched by habit name (safe after reordering); Notes widget is fixed 2x2.
