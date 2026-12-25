.class public final Lcom/ar/music/app/data/MoodsKt;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final MOOD_SEARCH_QUERIES:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final PATTERNS:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lq2/i;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 33

    new-instance v0, LN2/l;

    const-string v1, "\\b(devotional|bhajan|bhajans|bhakti|bhagwan|bhagat|god|gods|allah|khuda|krishna|kanha|kanhaiya|radha|shiva|shiv|mahadev|bhole|ganesh|ganpati|ganesha|bappa|rama|ram|raghav|hanuman|bajrang|durga|mata|lakshmi|saraswati|sai|guru|waheguru|gurbani|shabad|kirtan|aarti|mantra|chalisa|stotram|prayer|prayers|spiritual|worship|mandir|temple|masjid|dargah|sufi|qawwali|hamd|naat|jai)\\b"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LN2/l;-><init>(Ljava/lang/String;I)V

    new-instance v3, Lq2/i;

    const-string v1, "devotional"

    invoke-direct {v3, v1, v0}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, LN2/l;

    const-string v4, "\\b(sad|sadness|heartbreak|heartbreaks|heartbroken|heart ?break|heart ?broken|breakup|breakups|break up|broken|tears|tear|cry|crying|cried|lonely|loneliness|alone|aloneness|goodbye|farewell|regret|regrets|sorrow|grief|pain|pains|hurt|hurts|hurting|missing|depressed|depression|melancholy|melancholic|melancholia|tragic|tragedy|unrequited|dard|gam|gham|tanha|tanhai|tanhaai|akela|akeli|judai|judaai|ruswai|ruswaiyan|ruswa|bewafa|bewafai|ansu|aansu|ansoo|aansoo|rona|rota|roti|rote|khoya|khoyi|toota|tooti|tuta|tuti|majboor|barbaad|barbad|naseeb|intezar|intezaar|juda|dhoka|zakhm|ashk|fariyaad|fariyad|shikayat|ashq|dil ?ka ?dard)\\b"

    invoke-direct {v0, v4, v2}, LN2/l;-><init>(Ljava/lang/String;I)V

    new-instance v4, Lq2/i;

    const-string v13, "sad"

    invoke-direct {v4, v13, v0}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, LN2/l;

    const-string v5, "\\b(party|parties|dance|dancing|club|clubs|disco|dj|remix|remixes|bhangra|garba|dhamaka|celebration|celebrate|night ?out|banger|anthem|shots|booze|drink|drinks|daaru|daroo|sharaab|sharab|nach|nachna|nachle|nakhra|thumak|jashn|sangeet|holi|new ?year|birthday|wedding ?song)\\b"

    invoke-direct {v0, v5, v2}, LN2/l;-><init>(Ljava/lang/String;I)V

    new-instance v5, Lq2/i;

    const-string v14, "party"

    invoke-direct {v5, v14, v0}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, LN2/l;

    const-string v6, "\\b(workout|workouts|gym|fitness|exercise|training|cardio|pump|beast ?mode|hustle|power|motivation|motivational|energize|energetic|sprint|sweat|bodybuilding|boxing|zumba|aerobics?|gym ?music|running ?music)\\b"

    invoke-direct {v0, v6, v2}, LN2/l;-><init>(Ljava/lang/String;I)V

    new-instance v6, Lq2/i;

    const-string v15, "workout"

    invoke-direct {v6, v15, v0}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, LN2/l;

    const-string v7, "\\b(focus|focused|study|studying|concentration|concentrate|instrumental|piano|meditation|meditate|mindful|mindfulness|yoga|reading|coding|deep ?work|work ?music|study ?music)\\b"

    invoke-direct {v0, v7, v2}, LN2/l;-><init>(Ljava/lang/String;I)V

    new-instance v7, Lq2/i;

    const-string v12, "focus"

    invoke-direct {v7, v12, v0}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, LN2/l;

    const-string v8, "\\b(chill|chilled|chilling|relax|relaxing|relaxation|laid ?back|soft|acoustic|peaceful|calm|slow|sleep|sleepy|bedtime|lullaby|lofi|lo-fi|rain|rainy|monsoon|coffee|sunset|breeze|unwind|stress ?relief|soothing|mellow|dreamy|ambient|spa|waves|ocean|moonlight|evening)\\b"

    invoke-direct {v0, v8, v2}, LN2/l;-><init>(Ljava/lang/String;I)V

    new-instance v8, Lq2/i;

    const-string v11, "chill"

    invoke-direct {v8, v11, v0}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, LN2/l;

    const-string v9, "\\b(intense|angry|anger|rage|aggressive|hardcore|metal|rock|rocker|revenge|fight|war|savage|hard|heavy|thunder|riot|scream|punk|rap|hip ?hop|hip-hop|trap|drill|gangsta|gaming|boss ?fight)\\b"

    invoke-direct {v0, v9, v2}, LN2/l;-><init>(Ljava/lang/String;I)V

    new-instance v9, Lq2/i;

    const-string v10, "intense"

    invoke-direct {v9, v10, v0}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, LN2/l;

    move-object/from16 v16, v10

    const-string v10, "\\b(nostalgia|nostalgic|retro|old|oldschool|old ?school|classic|classics|90s|80s|70s|60s|90\'s|80\'s|yaadein|yaade|purane|purana|memory|memories|childhood|throwback|evergreen|golden ?era)\\b"

    invoke-direct {v0, v10, v2}, LN2/l;-><init>(Ljava/lang/String;I)V

    new-instance v10, Lq2/i;

    const-string v2, "nostalgic"

    invoke-direct {v10, v2, v0}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, LN2/l;

    move-object/from16 v18, v11

    const-string v11, "\\b(love|loves|loving|romance|romantic|valentine|kiss|hug|darling|sweetheart|girlfriend|boyfriend|pyar|pyaar|ishq|ishqa|mohabbat|mohabat|mohbbat|sanam|mehboob|mehbooba|channa|mereya|sajna|sajani|saiyaan|saajan|prem|prema|rishta|rishte|wafa|wafaa|milan|dulhan|dulha|banno|kashish|jaan|jaana|dil|dilbar|mahiya|ve|sajni)\\b"

    move-object/from16 v19, v12

    const/4 v12, 0x0

    invoke-direct {v0, v11, v12}, LN2/l;-><init>(Ljava/lang/String;I)V

    new-instance v11, Lq2/i;

    const-string v12, "romantic"

    invoke-direct {v11, v12, v0}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, LN2/l;

    move-object/from16 v20, v12

    const-string v12, "\\b(happy|happiness|joy|joyful|feel ?good|good ?vibes|sunshine|sunny|smile|smiling|celebrate|celebration|fun|funny|cheerful|bright|summer|vacation|holiday|festival|diwali|eid|christmas|khushi|khush|masti|mazza|mazaa|anand|sukoon|hasi|hansi)\\b"

    move-object/from16 v21, v2

    const/4 v2, 0x0

    invoke-direct {v0, v12, v2}, LN2/l;-><init>(Ljava/lang/String;I)V

    new-instance v12, Lq2/i;

    const-string v2, "happy"

    invoke-direct {v12, v2, v0}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v0, v16

    move-object/from16 v0, v18

    move-object/from16 v17, v1

    move-object/from16 v18, v15

    move-object/from16 v1, v19

    move-object/from16 v15, v20

    filled-new-array/range {v3 .. v12}, [Lq2/i;

    move-result-object v3

    invoke-static {v3}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    sput-object v3, Lcom/ar/music/app/data/MoodsKt;->PATTERNS:Ljava/util/List;

    new-instance v3, Lq2/i;

    const-string v4, "sad songs"

    invoke-direct {v3, v13, v4}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v4, Lq2/i;

    const-string v5, "romantic love songs"

    invoke-direct {v4, v15, v5}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v5, Lq2/i;

    const-string v6, "party dance songs"

    invoke-direct {v5, v14, v6}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v6, Lq2/i;

    const-string v7, "chill lofi songs"

    invoke-direct {v6, v0, v7}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, Lq2/i;

    const-string v7, "feel good happy songs"

    invoke-direct {v0, v2, v7}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, Lq2/i;

    const-string v7, "focus study instrumental music"

    invoke-direct {v2, v1, v7}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lq2/i;

    const-string v7, "workout gym songs"

    move-object/from16 v8, v18

    invoke-direct {v1, v8, v7}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v7, Lq2/i;

    const-string v8, "devotional bhajan songs"

    move-object/from16 v9, v17

    invoke-direct {v7, v9, v8}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v8, Lq2/i;

    const-string v9, "intense rock rap songs"

    move-object/from16 v10, v16

    invoke-direct {v8, v10, v9}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v9, Lq2/i;

    const-string v10, "old classic 90s songs"

    move-object/from16 v11, v21

    invoke-direct {v9, v11, v10}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v10, Lq2/i;

    const-string v11, "normal"

    const-string v12, "top popular songs"

    invoke-direct {v10, v11, v12}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v22, v3

    move-object/from16 v23, v4

    move-object/from16 v24, v5

    move-object/from16 v25, v6

    move-object/from16 v26, v0

    move-object/from16 v27, v2

    move-object/from16 v28, v1

    move-object/from16 v29, v7

    move-object/from16 v30, v8

    move-object/from16 v31, v9

    move-object/from16 v32, v10

    filled-new-array/range {v22 .. v32}, [Lq2/i;

    move-result-object v0

    invoke-static {v0}, Lr2/x;->o([Lq2/i;)Ljava/util/Map;

    move-result-object v0

    sput-object v0, Lcom/ar/music/app/data/MoodsKt;->MOOD_SEARCH_QUERIES:Ljava/util/Map;

    return-void
.end method

.method public static final detectMoodId(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    if-nez p0, :cond_0

    const-string p0, ""

    :cond_0
    invoke-static {p0}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v0

    const-string v1, "normal"

    if-eqz v0, :cond_1

    return-object v1

    :cond_1
    sget-object v0, Lcom/ar/music/app/data/MoodsKt;->PATTERNS:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lq2/i;

    iget-object v3, v2, Lq2/i;->d:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    iget-object v2, v2, Lq2/i;->e:Ljava/lang/Object;

    check-cast v2, LN2/l;

    invoke-virtual {v2, p0}, LN2/l;->a(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_2

    return-object v3

    :cond_3
    return-object v1
.end method

.method public static final getMOOD_SEARCH_QUERIES()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    sget-object v0, Lcom/ar/music/app/data/MoodsKt;->MOOD_SEARCH_QUERIES:Ljava/util/Map;

    return-object v0
.end method

.method public static final isMoodId(Ljava/lang/String;)Z
    .locals 1

    if-eqz p0, :cond_0

    invoke-static {}, Lcom/ar/music/app/data/ModelsKt;->getMOOD_DEFS()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, p0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static final moodFromQuery(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    if-nez p0, :cond_0

    const-string p0, ""

    :cond_0
    invoke-static {p0}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_1

    return-object v1

    :cond_1
    invoke-static {p0}, Lcom/ar/music/app/data/MoodsKt;->detectMoodId(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string v0, "normal"

    invoke-static {p0, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    move-object v1, p0

    :goto_0
    return-object v1
.end method

.method public static final resolveTrackMood(Lcom/ar/music/app/data/Track;)Ljava/lang/String;
    .locals 10

    const-string v0, "normal"

    if-nez p0, :cond_0

    return-object v0

    :cond_0
    invoke-virtual {p0}, Lcom/ar/music/app/data/Track;->getMood()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/ar/music/app/data/MoodsKt;->isMoodId(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {p0}, Lcom/ar/music/app/data/Track;->getMood()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_1
    invoke-virtual {p0}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0}, Lcom/ar/music/app/data/Track;->getAlbumTitle()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0}, Lcom/ar/music/app/data/Track;->getArtistLine()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0}, Lcom/ar/music/app/data/Track;->getArtists()Ljava/util/List;

    move-result-object v4

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-string v5, " "

    const/4 v6, 0x0

    const/16 v9, 0x3e

    invoke-static/range {v4 .. v9}, Lr2/l;->M(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/c;I)Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " "

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/ar/music/app/data/MoodsKt;->detectMoodId(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    return-object v1

    :cond_2
    invoke-virtual {p0}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/ar/music/app/data/MoodsKt;->detectMoodId(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
