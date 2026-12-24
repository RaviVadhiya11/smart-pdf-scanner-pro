# DocNexa — OPPO Free + AdMob edition

This branch is independent of main (Google Play). Do not merge it into main.

- Same app ID `com.pixelfire.smartpdfscanner` and existing upload keystore to preserve the existing Firebase/OAuth configuration and signing identity. Version 1.9.8-oppo, code 27. Same-package variants cannot coexist; a cross-store update requires matching signing certificates and compatible version codes. Google Play App Signing can use a different certificate. Decide distribution/update behavior before publishing.
- Local advanced PDF, image and invoice tools are free. Account ownership and memory safeguards remain intact.
- Google Play Billing dependency, client, paid plan UI and purchase verification calls removed.
- AdMob Native, anchored adaptive Banner, Interstitial and optional Rewarded formats are implemented. Existing UMP consent and Native ID retained. Debug builds use official demo ad units for all four formats. Release builds use the existing production native ID; the other three are disabled until you fill the corresponding production IDs in `app/src/main/res/values/oppo_ads.xml`. Never publish demo ad IDs as production inventory.
- Banner appears on the home footer separated from navigation. Interstitial is eligible only after the user taps Done on three completed export sessions, at least 180 seconds after the last full-screen ad or app launch; an absent/stale ad never blocks a tool. Rewarded viewing is explicitly optional via Home overflow → Optional ad break; an earned callback activates a 15-minute, nontransferable ad-free break in the current app session. No purchase, no ad-click requirement, no paid tool restrictions. The break ends if the activity/app session is destroyed. Consent, connectivity, unlocked foreground, cache expiration and load failure are respected.
- Create three distinct OPPO AdMob units for Banner, Interstitial, Rewarded, insert their actual IDs in the XML resource; if using own IDs for release-device testing, register test devices in AdMob and never interact with live ads. Test no fill, consent refusal/revocation, app lock and backgrounding, Done pacing, optional reward completion and skip, and banner disposal. Confirm ad unit configured to grant the described in-app reward.
- Existing Google Play Services, ML Kit, Firebase and optional Drive integrations remain; test on OPPO devices with Google Play Services. No guarantee of operation on devices without GMS.

## Build
Push to oppo-free triggers Build DocNexa OPPO Free, using the existing repository signing secrets. It checks debug and release unit tests/lint, APK signing and 16 KB alignment. It additionally checks that Play Billing permission and dependency are absent from the release. The artifact DocNexa-OPPO-Free-Android-Builds contains app-release.apk (and a debug APK / AAB). Never upload the debug APK. Never disclose the signing keys.

## Deploy the separate OPPO AI quota before releasing
1. In the existing Supabase project, review and apply `supabase/migrations/202612240001_docnexa_oppo_ai_quota.sql`.
2. Deploy **only** the new `docnexa-oppo-ai` Edge Function, using the established authenticated user configuration. Keep the original `docnexa-ai` and Play Billing functions unchanged. Configure server-side OPENAI_API_KEY, optionally OPPO_OPENAI_MODEL (otherwise existing OPENAI_MODEL or the existing default); validate that model is available. Supabase service-role credentials remain server-side.
3. OPPO AI fails closed if the endpoint or quota RPC is unavailable. It requires a signed-in user, sends only selected document text (up to 30,000 characters), and atomically reserves one attempt before calling OpenAI. Limits are 3 attempts per account and 100 attempts across all OPPO users per UTC day; failed upstream attempts count. Maximum output 1200 tokens. This is a request cap, not a guaranteed spend cap. The original Google Play AI endpoint is separate and unaffected, so the limits do not govern calls to that endpoint.
4. Test authenticated requests 1-3, fourth blocked, concurrent requests, different users, unauthenticated requests, failure when quota RPC unavailable, and reset at UTC midnight. Test assistant in app. Do not publish until tests pass.
5. Publish an OPPO-specific privacy policy (see docs/oppo-privacy-policy.html) at a public URL separately; main Pages deployment is intentionally not modified. Verify disclosure of remote AI, consent, diagnostics, account deletion and ad data. Verify OPPO listing requirements, actual device behavior, and AdMob readiness.

## Important
No production app listing or Supabase deployment is performed by this branch. A successful CI build is not a physical-device test or store approval. The app still requires an active validated internet connection.
