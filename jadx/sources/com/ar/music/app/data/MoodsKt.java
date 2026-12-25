package com.ar.music.app.data;

import N2.l;
import N2.o;
import java.util.List;
import java.util.Map;
import p064q2.i;
import p067r2.m;
import p067r2.x;

/* JADX INFO: loaded from: classes.dex */
public final class MoodsKt {
    private static final List<i> PATTERNS = m.u(new i("devotional", new l("\\b(devotional|bhajan|bhajans|bhakti|bhagwan|bhagat|god|gods|allah|khuda|krishna|kanha|kanhaiya|radha|shiva|shiv|mahadev|bhole|ganesh|ganpati|ganesha|bappa|rama|ram|raghav|hanuman|bajrang|durga|mata|lakshmi|saraswati|sai|guru|waheguru|gurbani|shabad|kirtan|aarti|mantra|chalisa|stotram|prayer|prayers|spiritual|worship|mandir|temple|masjid|dargah|sufi|qawwali|hamd|naat|jai)\\b", 0)), new i("sad", new l("\\b(sad|sadness|heartbreak|heartbreaks|heartbroken|heart ?break|heart ?broken|breakup|breakups|break up|broken|tears|tear|cry|crying|cried|lonely|loneliness|alone|aloneness|goodbye|farewell|regret|regrets|sorrow|grief|pain|pains|hurt|hurts|hurting|missing|depressed|depression|melancholy|melancholic|melancholia|tragic|tragedy|unrequited|dard|gam|gham|tanha|tanhai|tanhaai|akela|akeli|judai|judaai|ruswai|ruswaiyan|ruswa|bewafa|bewafai|ansu|aansu|ansoo|aansoo|rona|rota|roti|rote|khoya|khoyi|toota|tooti|tuta|tuti|majboor|barbaad|barbad|naseeb|intezar|intezaar|juda|dhoka|zakhm|ashk|fariyaad|fariyad|shikayat|ashq|dil ?ka ?dard)\\b", 0)), new i("party", new l("\\b(party|parties|dance|dancing|club|clubs|disco|dj|remix|remixes|bhangra|garba|dhamaka|celebration|celebrate|night ?out|banger|anthem|shots|booze|drink|drinks|daaru|daroo|sharaab|sharab|nach|nachna|nachle|nakhra|thumak|jashn|sangeet|holi|new ?year|birthday|wedding ?song)\\b", 0)), new i("workout", new l("\\b(workout|workouts|gym|fitness|exercise|training|cardio|pump|beast ?mode|hustle|power|motivation|motivational|energize|energetic|sprint|sweat|bodybuilding|boxing|zumba|aerobics?|gym ?music|running ?music)\\b", 0)), new i("focus", new l("\\b(focus|focused|study|studying|concentration|concentrate|instrumental|piano|meditation|meditate|mindful|mindfulness|yoga|reading|coding|deep ?work|work ?music|study ?music)\\b", 0)), new i("chill", new l("\\b(chill|chilled|chilling|relax|relaxing|relaxation|laid ?back|soft|acoustic|peaceful|calm|slow|sleep|sleepy|bedtime|lullaby|lofi|lo-fi|rain|rainy|monsoon|coffee|sunset|breeze|unwind|stress ?relief|soothing|mellow|dreamy|ambient|spa|waves|ocean|moonlight|evening)\\b", 0)), new i("intense", new l("\\b(intense|angry|anger|rage|aggressive|hardcore|metal|rock|rocker|revenge|fight|war|savage|hard|heavy|thunder|riot|scream|punk|rap|hip ?hop|hip-hop|trap|drill|gangsta|gaming|boss ?fight)\\b", 0)), new i("nostalgic", new l("\\b(nostalgia|nostalgic|retro|old|oldschool|old ?school|classic|classics|90s|80s|70s|60s|90's|80's|yaadein|yaade|purane|purana|memory|memories|childhood|throwback|evergreen|golden ?era)\\b", 0)), new i("romantic", new l("\\b(love|loves|loving|romance|romantic|valentine|kiss|hug|darling|sweetheart|girlfriend|boyfriend|pyar|pyaar|ishq|ishqa|mohabbat|mohabat|mohbbat|sanam|mehboob|mehbooba|channa|mereya|sajna|sajani|saiyaan|saajan|prem|prema|rishta|rishte|wafa|wafaa|milan|dulhan|dulha|banno|kashish|jaan|jaana|dil|dilbar|mahiya|ve|sajni)\\b", 0)), new i("happy", new l("\\b(happy|happiness|joy|joyful|feel ?good|good ?vibes|sunshine|sunny|smile|smiling|celebrate|celebration|fun|funny|cheerful|bright|summer|vacation|holiday|festival|diwali|eid|christmas|khushi|khush|masti|mazza|mazaa|anand|sukoon|hasi|hansi)\\b", 0)));
    private static final Map<String, String> MOOD_SEARCH_QUERIES = x.o(new i("sad", "sad songs"), new i("romantic", "romantic love songs"), new i("party", "party dance songs"), new i("chill", "chill lofi songs"), new i("happy", "feel good happy songs"), new i("focus", "focus study instrumental music"), new i("workout", "workout gym songs"), new i("devotional", "devotional bhajan songs"), new i("intense", "intense rock rap songs"), new i("nostalgic", "old classic 90s songs"), new i("normal", "top popular songs"));

    public static final String detectMoodId(String str) {
        if (str == null) {
            str = "";
        }
        if (o.G0(str)) {
            return "normal";
        }
        for (i iVar : PATTERNS) {
            String str2 = (String) iVar.f10128d;
            if (((l) iVar.f10129e).a(str)) {
                return str2;
            }
        }
        return "normal";
    }

    public static final Map<String, String> getMOOD_SEARCH_QUERIES() {
        return MOOD_SEARCH_QUERIES;
    }

    public static final boolean isMoodId(String str) {
        return str != null && ModelsKt.getMOOD_DEFS().containsKey(str);
    }

    public static final String moodFromQuery(String str) {
        if (str == null) {
            str = "";
        }
        String string = o.b1(str).toString();
        if (string.length() == 0) {
            return null;
        }
        String strDetectMoodId = detectMoodId(string);
        if (E2.l.a(strDetectMoodId, "normal")) {
            return null;
        }
        return strDetectMoodId;
    }

    public static final String resolveTrackMood(Track track) {
        if (track == null) {
            return "normal";
        }
        if (isMoodId(track.getMood())) {
            return track.getMood();
        }
        String strDetectMoodId = detectMoodId(track.getTitle() + " " + track.getAlbumTitle() + " " + track.getArtistLine() + " " + p067r2.l.M(track.getArtists(), " ", null, null, null, 62));
        return !E2.l.a(strDetectMoodId, "normal") ? strDetectMoodId : detectMoodId(track.getTitle());
    }
}
