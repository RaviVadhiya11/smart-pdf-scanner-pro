from pathlib import Path
p = Path('app/src/main/java/com/pixelfire/smartpdfscanner')
m = (p/'MainActivity.kt').read_text()
c = (p/'SupabaseCloud.kt').read_text()
g = Path('app/build.gradle.kts').read_text()
ai = Path('supabase/functions/docnexa-oppo-ai/index.ts').read_text()
sql = Path('supabase/migrations/202612240001_docnexa_oppo_ai_quota.sql').read_text()
assert 'com.android.billingclient' not in m + g
assert 'docnexa-play-billing' not in c
assert 'docnexa-oppo-ai' in c
assert 'private fun hasAdvancedToolsAccess(): Boolean = true' in m
assert 'adsConsentAllowed || hasAdvancedToolsAccess()' not in m
assert 'AdLoader.Builder' in m and 'adsConsentAllowed' in m
assert 'reserve_docnexa_oppo_ai' in ai and ai.index('reserve_docnexa_oppo_ai') < ai.index('const response = await fetch(OPENAI_API_URL')
assert 'for update' in sql and 'g >= 100' in sql and 'u >= 3' in sql
assert 'grant execute on function public.reserve_docnexa_oppo_ai(uuid) to service_role' in sql
print('OPPO source checks passed; runtime and DB tests are separate.')

assert 'oppoBannerUnit' in m and 'InterstitialAd.load' in m and 'RewardedAd.load' in m
assert 'oppoDoneTapped' in m and 'oppoExportsSinceAd < 3' in m and '180_000L' in m
assert 'oppoAdBreakUntil = oppoNow() + 15 * 60_000L' in m
assert 'oppoDebugAds()' in m and 'canRequestOppoAds()' in m
print('OPPO ad integration source checks passed.')

import xml.etree.ElementTree as ET
import re
prod = {node.attrib['name']: (node.text or '').strip() for node in ET.parse('app/src/main/res/values/oppo_ads.xml').getroot().findall('string')}
native = {node.attrib['name']: (node.text or '').strip() for node in ET.parse('app/src/main/res/values/ads.xml').getroot().findall('string')}
units = [native['native_ad_unit_id']] + [prod['oppo_' + format + '_ad_unit_id'] for format in ('banner','interstitial','rewarded')]
assert len(set(units)) == 4
assert all(re.fullmatch(r'ca-app-pub-9813341758678162/\d{10}', unit) for unit in units)
assert 'ca-app-pub-9813341758678162~2064738083' in Path('app/src/main/AndroidManifest.xml').read_text()
print('All four distinct owner AdMob production IDs validated; debug uses demo IDs.')
