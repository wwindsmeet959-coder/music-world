package com.ar.music.app.data

private val PATTERNS: List<Pair<String, Regex>> = listOf(
    "devotional" to Regex("""\b(devotional|bhajan|bhajans|bhakti|bhagwan|bhagat|god|gods|allah|khuda|krishna|kanha|kanhaiya|radha|shiva|shiv|mahadev|bhole|ganesh|ganpati|ganesha|bappa|rama|ram|raghav|hanuman|bajrang|durga|mata|lakshmi|saraswati|sai|guru|waheguru|gurbani|shabad|kirtan|aarti|mantra|chalisa|stotram|prayer|prayers|spiritual|worship|mandir|temple|masjid|dargah|sufi|qawwali|hamd|naat|jai)\b"""),
    "sad" to Regex("""\b(sad|sadness|heartbreak|heartbreaks|heartbroken|heart ?break|heart ?broken|breakup|breakups|break up|broken|tears|tear|cry|crying|cried|lonely|loneliness|alone|aloneness|goodbye|farewell|regret|regrets|sorrow|grief|pain|pains|hurt|hurts|hurting|missing|depressed|depression|melancholy|melancholic|melancholia|tragic|tragedy|unrequited|dard|gam|gham|tanha|tanhai|tanhaai|akela|akeli|judai|judaai|ruswai|ruswaiyan|ruswa|bewafa|bewafai|ansu|aansu|ansoo|aansoo|rona|rota|roti|rote|khoya|khoyi|toota|tooti|tuta|tuti|majboor|barbaad|barbad|naseeb|intezar|intezaar|juda|dhoka|zakhm|ashk|fariyaad|fariyad|shikayat|ashq|dil ?ka ?dard)\b"""),
    "party" to Regex("""\b(party|parties|dance|dancing|club|clubs|disco|dj|remix|remixes|bhangra|garba|dhamaka|celebration|celebrate|night ?out|banger|anthem|shots|booze|drink|drinks|daaru|daroo|sharaab|sharab|nach|nachna|nachle|nakhra|thumak|jashn|sangeet|holi|new ?year|birthday|wedding ?song)\b"""),
    "workout" to Regex("""\b(workout|workouts|gym|fitness|exercise|training|cardio|pump|beast ?mode|hustle|power|motivation|motivational|energize|energetic|sprint|sweat|bodybuilding|boxing|zumba|aerobics?|gym ?music|running ?music)\b"""),
    "focus" to Regex("""\b(focus|focused|study|studying|concentration|concentrate|instrumental|piano|meditation|meditate|mindful|mindfulness|yoga|reading|coding|deep ?work|work ?music|study ?music)\b"""),
    "chill" to Regex("""\b(chill|chilled|chilling|relax|relaxing|relaxation|laid ?back|soft|acoustic|peaceful|calm|slow|sleep|sleepy|bedtime|lullaby|lofi|lo-fi|rain|rainy|monsoon|coffee|sunset|breeze|unwind|stress ?relief|soothing|mellow|dreamy|ambient|spa|waves|ocean|moonlight|evening)\b"""),
    "intense" to Regex("""\b(intense|angry|anger|rage|aggressive|hardcore|metal|rock|rocker|revenge|fight|war|savage|hard|heavy|thunder|riot|scream|punk|rap|hip ?hop|hip-hop|trap|drill|gangsta|gaming|boss ?fight)\b"""),
    "nostalgic" to Regex("""\b(nostalgia|nostalgic|retro|old|oldschool|old ?school|classic|classics|90s|80s|70s|60s|90's|80's|yaadein|yaade|purane|purana|memory|memories|childhood|throwback|evergreen|golden ?era)\b"""),
    "romantic" to Regex("""\b(love|loves|loving|romance|romantic|valentine|kiss|hug|darling|sweetheart|girlfriend|boyfriend|pyar|pyaar|ishq|ishqa|mohabbat|mohabat|mohbbat|sanam|mehboob|mehbooba|channa|mereya|sajna|sajani|saiyaan|saajan|prem|prema|rishta|rishte|wafa|wafaa|milan|dulhan|dulha|banno|kashish|jaan|jaana|dil|dilbar|mahiya|ve|sajni)\b"""),
    "happy" to Regex("""\b(happy|happiness|joy|joyful|feel ?good|good ?vibes|sunshine|sunny|smile|smiling|celebrate|celebration|fun|funny|cheerful|bright|summer|vacation|holiday|festival|diwali|eid|christmas|khushi|khush|masti|mazza|mazaa|anand|sukoon|hasi|hansi)\b"""),
)

val MOOD_SEARCH_QUERIES: Map<String, String> = mapOf(
    "sad" to "sad songs",
    "romantic" to "romantic love songs",
    "party" to "party dance songs",
    "chill" to "chill lofi songs",
    "happy" to "feel good happy songs",
    "focus" to "focus study instrumental music",
    "workout" to "workout gym songs",
    "devotional" to "devotional bhajan songs",
    "intense" to "intense rock rap songs",
    "nostalgic" to "old classic 90s songs",
    "normal" to "top popular songs",
)

fun detectMoodId(text: String?): String {
    val input = text ?: ""
    if (input.isBlank()) return "normal"
    for ((mood, pattern) in PATTERNS) {
        if (pattern.containsMatchIn(input)) return mood
    }
    return "normal"
}

fun isMoodId(value: String?): Boolean = value != null && MOOD_DEFS.containsKey(value)

fun moodFromQuery(query: String?): String? {
    val trimmed = (query ?: "").trim()
    if (trimmed.isEmpty()) return null
    val detected = detectMoodId(trimmed)
    return if (detected == "normal") null else detected
}

fun resolveTrackMood(track: Track?): String {
    if (track == null) return "normal"
    if (isMoodId(track.mood)) return track.mood
    val detected = detectMoodId(
        track.title + " " + track.albumTitle + " " + track.artistLine + " " +
            track.artists.joinToString(" ", transform = { it })
    )
    return if (detected != "normal") detected else detectMoodId(track.title)
}
