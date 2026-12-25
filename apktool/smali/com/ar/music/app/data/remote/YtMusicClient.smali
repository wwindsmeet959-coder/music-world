.class public final Lcom/ar/music/app/data/remote/YtMusicClient;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ar/music/app/data/remote/YtMusicClient$AlbumRef;,
        Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;,
        Lcom/ar/music/app/data/remote/YtMusicClient$Attempt;,
        Lcom/ar/music/app/data/remote/YtMusicClient$BrowseEntry;,
        Lcom/ar/music/app/data/remote/YtMusicClient$CacheEntry;,
        Lcom/ar/music/app/data/remote/YtMusicClient$Chip;,
        Lcom/ar/music/app/data/remote/YtMusicClient$Companion;,
        Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;,
        Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;,
        Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;
    }
.end annotation


# static fields
.field public static final $stable:I

.field private static final API:Ljava/lang/String; = "https://music.youtube.com/youtubei/v1/"

.field private static final ARTIST_SPLIT_RE:LN2/l;

.field private static final BROWSE_ID_RE:LN2/l;

.field private static final BROWSE_TTL_MS:J = 0xdbba0L

.field private static final CLIENT_ID:Ljava/lang/String; = "67"

.field private static final CLIENT_NAME:Ljava/lang/String; = "WEB_REMIX"

.field private static final CLOCK_RE:LN2/l;

.field private static final CLOCK_SEGMENT_RE:LN2/l;

.field private static final CONFIG_RETRY_MS:J = 0x493e0L

.field private static final CONFIG_TTL_MS:J = 0x1499700L

.field public static final Companion:Lcom/ar/music/app/data/remote/YtMusicClient$Companion;

.field private static final FALLBACK_CLIENT_VERSION:Ljava/lang/String; = "1.20261031.09.00"

.field private static final FEAT_RE:LN2/l;

.field private static final FT_RE:LN2/l;

.field private static final JSON_MEDIA_TYPE:Lh3/q;

.field private static final MOOD_CATEGORY_TITLES:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field private static final ORIGIN:Ljava/lang/String; = "https://music.youtube.com"

.field private static final PARAM_SONGS:Ljava/lang/String; = "EgWKAQIIAWoKEAkQBRAKEAMQBA%3D%3D"

.field private static final PLAYS_RE:LN2/l;

.field private static final RADIO_SEARCH_TTL_MS:J = 0x927c0L

.field private static final REGION_ONLY_RE:LN2/l;

.field private static final REGION_RE:LN2/l;

.field private static final THUMB_SIZE_RE:LN2/l;

.field private static final TRENDING_TTL_MS:J = 0x493e0L

.field private static final TYPE_LABELS:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final UA:Ljava/lang/String; = "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36"

.field private static final VERSION_RE:LN2/l;

.field private static final VISITOR_RE:LN2/l;

.field private static final YEAR_RE:LN2/l;


# instance fields
.field private final browseCache:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/ar/music/app/data/remote/YtMusicClient$BrowseEntry;",
            ">;"
        }
    .end annotation
.end field

.field private final client:Lh3/s;

.field private volatile config:Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;

.field private final latestCache:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/ar/music/app/data/remote/YtMusicClient$CacheEntry<",
            "Lcom/ar/music/app/data/remote/LatestResult;",
            ">;>;"
        }
    .end annotation
.end field

.field private volatile refusedLanguage:Ljava/lang/String;

.field private volatile refusedRegion:Ljava/lang/String;

.field private final trendingCache:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/ar/music/app/data/remote/YtMusicClient$CacheEntry<",
            "Lcom/ar/music/app/data/remote/TrendingResult;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 13

    new-instance v0, Lcom/ar/music/app/data/remote/YtMusicClient$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ar/music/app/data/remote/YtMusicClient$Companion;-><init>(LE2/g;)V

    sput-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->Companion:Lcom/ar/music/app/data/remote/YtMusicClient$Companion;

    const/16 v0, 0x8

    sput v0, Lcom/ar/music/app/data/remote/YtMusicClient;->$stable:I

    sget-object v0, Lh3/q;->c:Ljava/util/regex/Pattern;

    const-string v0, "application/json; charset=utf-8"

    invoke-static {v0}, Lr2/x;->i(Ljava/lang/String;)Lh3/q;

    move-result-object v0

    sput-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->JSON_MEDIA_TYPE:Lh3/q;

    new-instance v0, LN2/l;

    const-string v1, "\"INNERTUBE_CLIENT_VERSION\"\\s*:\\s*\"([0-9][0-9.]{4,40})\""

    invoke-direct {v0, v1}, LN2/l;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->VERSION_RE:LN2/l;

    new-instance v0, LN2/l;

    const-string v1, "\"VISITOR_DATA\"\\s*:\\s*\"([A-Za-z0-9%_=\\-]{8,2000})\""

    invoke-direct {v0, v1}, LN2/l;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->VISITOR_RE:LN2/l;

    new-instance v0, LN2/l;

    const-string v1, "\"INNERTUBE_CONTEXT_GL\"\\s*:\\s*\"([A-Za-z]{2})\""

    invoke-direct {v0, v1}, LN2/l;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->REGION_RE:LN2/l;

    new-instance v0, LN2/l;

    const-string v1, "^[A-Za-z]{2}$"

    invoke-direct {v0, v1}, LN2/l;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->REGION_ONLY_RE:LN2/l;

    new-instance v0, LN2/l;

    const-string v1, "^\\s*(\\d+):(\\d{2})(?::(\\d{2}))?\\s*$"

    invoke-direct {v0, v1}, LN2/l;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->CLOCK_RE:LN2/l;

    new-instance v0, LN2/l;

    const-string v1, "^\\d+:\\d{2}(:\\d{2})?$"

    invoke-direct {v0, v1}, LN2/l;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->CLOCK_SEGMENT_RE:LN2/l;

    new-instance v0, LN2/l;

    const-string v1, "^\\d{4}$"

    invoke-direct {v0, v1}, LN2/l;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->YEAR_RE:LN2/l;

    new-instance v0, LN2/l;

    const-string v1, "plays?$"

    invoke-direct {v0, v1}, LN2/l;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->PLAYS_RE:LN2/l;

    new-instance v0, LN2/l;

    const-string v1, "=w\\d+-h\\d+"

    invoke-direct {v0, v1}, LN2/l;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->THUMB_SIZE_RE:LN2/l;

    new-instance v0, LN2/l;

    const-string v1, "^[A-Za-z0-9_-]{4,80}$"

    invoke-direct {v0, v1}, LN2/l;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->BROWSE_ID_RE:LN2/l;

    new-instance v0, LN2/l;

    const-string v1, "\\s+feat\\.?\\s+"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LN2/l;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->FEAT_RE:LN2/l;

    new-instance v0, LN2/l;

    const-string v1, "\\s+ft\\.?\\s+"

    invoke-direct {v0, v1, v2}, LN2/l;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->FT_RE:LN2/l;

    new-instance v0, LN2/l;

    const-string v1, "\\s*,\\s*|\\s+&\\s+|\\s+x\\s+|\\s+with\\s+"

    invoke-direct {v0, v1, v2}, LN2/l;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->ARTIST_SPLIT_RE:LN2/l;

    const-string v9, "Artist"

    const-string v10, "Profile"

    const-string v3, "Song"

    const-string v4, "Video"

    const-string v5, "Album"

    const-string v6, "Single"

    const-string v7, "EP"

    const-string v8, "Playlist"

    const-string v11, "Podcast"

    const-string v12, "Episode"

    filled-new-array/range {v3 .. v12}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lr2/A;->p([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->TYPE_LABELS:Ljava/util/Set;

    const-string v0, "Sad"

    invoke-static {v0}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    new-instance v1, Lq2/i;

    const-string v2, "sad"

    invoke-direct {v1, v2, v0}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v0, "Romance"

    invoke-static {v0}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    new-instance v2, Lq2/i;

    const-string v3, "romantic"

    invoke-direct {v2, v3, v0}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v0, "Party"

    const-string v3, "Dance & electronic"

    filled-new-array {v0, v3}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    new-instance v3, Lq2/i;

    const-string v4, "party"

    invoke-direct {v3, v4, v0}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v0, "Feel good"

    invoke-static {v0}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    new-instance v4, Lq2/i;

    const-string v5, "happy"

    invoke-direct {v4, v5, v0}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v0, "Chill"

    const-string v5, "Sleep"

    filled-new-array {v0, v5}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    new-instance v5, Lq2/i;

    const-string v6, "chill"

    invoke-direct {v5, v6, v0}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v0, "Focus"

    invoke-static {v0}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    new-instance v6, Lq2/i;

    const-string v7, "focus"

    invoke-direct {v6, v7, v0}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v0, "Workout"

    const-string v7, "Energize"

    filled-new-array {v0, v7}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    new-instance v7, Lq2/i;

    const-string v8, "workout"

    invoke-direct {v7, v8, v0}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v0, "Devotional"

    const-string v8, "Ghazal/sufi"

    filled-new-array {v0, v8}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    new-instance v8, Lq2/i;

    const-string v9, "devotional"

    invoke-direct {v8, v9, v0}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v0, "Decades"

    invoke-static {v0}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    new-instance v9, Lq2/i;

    const-string v10, "nostalgic"

    invoke-direct {v9, v10, v0}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v0, "Gaming"

    const-string v10, "Desi hip-hop"

    filled-new-array {v0, v10}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    new-instance v10, Lq2/i;

    const-string v11, "intense"

    invoke-direct {v10, v11, v0}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v0, Lr2/t;->d:Lr2/t;

    new-instance v11, Lq2/i;

    const-string v12, "normal"

    invoke-direct {v11, v12, v0}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array/range {v1 .. v11}, [Lq2/i;

    move-result-object v0

    invoke-static {v0}, Lr2/x;->o([Lq2/i;)Ljava/util/Map;

    move-result-object v0

    sput-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->MOOD_CATEGORY_TITLES:Ljava/util/Map;

    return-void
.end method

.method public constructor <init>(Lh3/s;)V
    .locals 1

    const-string v0, "client"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->client:Lh3/s;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->browseCache:Ljava/util/HashMap;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->latestCache:Ljava/util/HashMap;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->trendingCache:Ljava/util/HashMap;

    return-void
.end method

.method public static synthetic a(Ljava/util/ArrayList;Lorg/json/JSONObject;)Lq2/y;
    .locals 0

    invoke-static {p0, p1}, Lcom/ar/music/app/data/remote/YtMusicClient;->extractShelves$lambda$49(Ljava/util/List;Lorg/json/JSONObject;)Lq2/y;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getARTIST_SPLIT_RE$cp()LN2/l;
    .locals 1

    sget-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->ARTIST_SPLIT_RE:LN2/l;

    return-object v0
.end method

.method public static final synthetic access$getFEAT_RE$cp()LN2/l;
    .locals 1

    sget-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->FEAT_RE:LN2/l;

    return-object v0
.end method

.method public static final synthetic access$getFT_RE$cp()LN2/l;
    .locals 1

    sget-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->FT_RE:LN2/l;

    return-object v0
.end method

.method public static final synthetic access$getMOOD_CATEGORY_TITLES$cp()Ljava/util/Map;
    .locals 1

    sget-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->MOOD_CATEGORY_TITLES:Ljava/util/Map;

    return-object v0
.end method

.method private final attempt(Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;)Lcom/ar/music/app/data/remote/YtMusicClient$Attempt;
    .locals 19

    move-object/from16 v0, p3

    invoke-direct/range {p0 .. p0}, Lcom/ar/music/app/data/remote/YtMusicClient;->pageConfig()Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;

    move-result-object v1

    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    const-string v3, "clientName"

    const-string v4, "WEB_REMIX"

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v1}, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->getVersion()Ljava/lang/String;

    move-result-object v3

    const-string v4, "clientVersion"

    invoke-virtual {v2, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v3, "hl"

    invoke-virtual {v2, v3, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v3, "gl"

    move-object/from16 v4, p4

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v1}, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->getVisitor()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_0

    const-string v3, "visitorData"

    invoke-virtual {v1}, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->getVisitor()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_0
    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    new-instance v4, Lorg/json/JSONObject;

    invoke-direct {v4}, Lorg/json/JSONObject;-><init>()V

    const-string v5, "client"

    invoke-virtual {v4, v5, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    const-string v5, "user"

    invoke-virtual {v4, v5, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v2, "context"

    invoke-virtual {v3, v2, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual/range {p2 .. p2}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    move-object/from16 v5, p2

    invoke-virtual {v5, v4}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v3, v4, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_0

    :cond_1
    new-instance v2, LD0/p;

    invoke-direct {v2}, LD0/p;-><init>()V

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "https://music.youtube.com/youtubei/v1/"

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move-object/from16 v5, p1

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "?prettyPrint=false"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, LD0/p;->q(Ljava/lang/String;)V

    invoke-virtual {v3}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, "toString(...)"

    invoke-static {v4, v3}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v4, Lcom/ar/music/app/data/remote/YtMusicClient;->JSON_MEDIA_TYPE:Lh3/q;

    invoke-static {v3, v4}, Ld1/d;->g(Ljava/lang/String;Lh3/q;)LF0/f;

    move-result-object v3

    const-string v4, "POST"

    invoke-virtual {v2, v4, v3}, LD0/p;->p(Ljava/lang/String;LF0/f;)V

    const-string v3, "Content-Type"

    const-string v4, "application/json"

    invoke-virtual {v2, v3, v4}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-string v3, "Accept"

    invoke-virtual {v2, v3, v4}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-string v3, "Accept-Language"

    invoke-virtual {v2, v3, v0}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "User-Agent"

    const-string v3, "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36"

    invoke-virtual {v2, v0, v3}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "Origin"

    const-string v3, "https://music.youtube.com"

    invoke-virtual {v2, v0, v3}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "X-Origin"

    invoke-virtual {v2, v0, v3}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "Referer"

    const-string v3, "https://music.youtube.com/"

    invoke-virtual {v2, v0, v3}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "X-Youtube-Client-Name"

    const-string v3, "67"

    invoke-virtual {v2, v0, v3}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "X-Youtube-Client-Version"

    invoke-virtual {v1}, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->getVersion()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v0, v3}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1}, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->getVisitor()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2

    const-string v0, "X-Goog-Visitor-Id"

    invoke-virtual {v1}, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->getVisitor()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v0, v1}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    invoke-virtual {v2}, LD0/p;->h()Lh3/u;

    move-result-object v0

    move-object/from16 v1, p0

    iget-object v2, v1, Lcom/ar/music/app/data/remote/YtMusicClient;->client:Lh3/s;

    invoke-virtual {v2, v0}, Lh3/s;->a(Lh3/u;)Ll3/h;

    move-result-object v0

    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    iget-object v3, v0, Ll3/h;->g:Ll3/g;

    const-wide/16 v4, 0xa

    invoke-virtual {v3, v4, v5, v2}, Lu3/L;->g(JLjava/util/concurrent/TimeUnit;)Lu3/L;

    :try_start_0
    invoke-virtual {v0}, Ll3/h;->e()Lh3/w;

    move-result-object v2
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    const/16 v0, 0x190

    const/4 v3, 0x0

    iget v4, v2, Lh3/w;->g:I

    if-ne v4, v0, :cond_3

    :try_start_1
    sget-object v0, Lcom/ar/music/app/data/remote/YtMusicClient$Attempt$Stale;->INSTANCE:Lcom/ar/music/app/data/remote/YtMusicClient$Attempt$Stale;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-static {v2, v3}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    return-object v0

    :catchall_0
    move-exception v0

    move-object v3, v0

    goto/16 :goto_3

    :cond_3
    const/16 v0, 0x1ad

    if-ne v4, v0, :cond_6

    :try_start_2
    const-string v0, "Retry-After"

    invoke-static {v2, v0}, Lh3/w;->b(Lh3/w;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-static {v0}, LN2/u;->k0(Ljava/lang/String;)Ljava/lang/Double;

    move-result-object v0

    goto :goto_1

    :cond_4
    move-object v0, v3

    :goto_1
    if-eqz v0, :cond_5

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Double;->isInfinite(D)Z

    move-result v6

    if-nez v6, :cond_5

    invoke-static {v4, v5}, Ljava/lang/Double;->isNaN(D)Z

    move-result v4

    if-nez v4, :cond_5

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v3

    const/16 v0, 0x3e8

    int-to-double v5, v0

    mul-double/2addr v3, v5

    double-to-long v3, v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    :cond_5
    move-object v8, v3

    new-instance v0, Lcom/ar/music/app/data/remote/MusicException;

    const-string v5, "rate_limited"

    const-string v6, "The music service is rate-limiting requests."

    const/4 v10, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x4

    move-object v4, v0

    invoke-direct/range {v4 .. v10}, Lcom/ar/music/app/data/remote/MusicException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;ILE2/g;)V

    throw v0

    :cond_6
    invoke-virtual {v2}, Lh3/w;->c()Z

    move-result v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-eqz v0, :cond_9

    :try_start_3
    new-instance v0, Lorg/json/JSONObject;

    iget-object v4, v2, Lh3/w;->j:LH1/n;

    if-eqz v4, :cond_7

    invoke-virtual {v4}, LH1/n;->j()Ljava/lang/String;

    move-result-object v4

    goto :goto_2

    :cond_7
    move-object v4, v3

    :goto_2
    if-nez v4, :cond_8

    const-string v4, ""

    :cond_8
    invoke-direct {v0, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    new-instance v4, Lcom/ar/music/app/data/remote/YtMusicClient$Attempt$Json;

    invoke-direct {v4, v0}, Lcom/ar/music/app/data/remote/YtMusicClient$Attempt$Json;-><init>(Lorg/json/JSONObject;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    invoke-static {v2, v3}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    return-object v4

    :catch_0
    :try_start_5
    new-instance v0, Lcom/ar/music/app/data/remote/MusicException;

    const-string v6, "server"

    const-string v7, "The music service returned an unreadable answer."

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v10, 0xc

    const/4 v11, 0x0

    move-object v5, v0

    invoke-direct/range {v5 .. v11}, Lcom/ar/music/app/data/remote/MusicException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;ILE2/g;)V

    throw v0

    :cond_9
    new-instance v0, Lcom/ar/music/app/data/remote/MusicException;

    const-string v13, "server"

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "The music service answered "

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v14

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    const/16 v18, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x8

    move-object v12, v0

    invoke-direct/range {v12 .. v18}, Lcom/ar/music/app/data/remote/MusicException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;ILE2/g;)V

    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :goto_3
    :try_start_6
    throw v3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :catchall_1
    move-exception v0

    move-object v4, v0

    invoke-static {v2, v3}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v4

    :catch_1
    new-instance v0, Lcom/ar/music/app/data/remote/MusicException;

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-string v6, "network"

    const-string v7, "The music service could not be reached."

    const/16 v10, 0xc

    const/4 v11, 0x0

    move-object v5, v0

    invoke-direct/range {v5 .. v11}, Lcom/ar/music/app/data/remote/MusicException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;ILE2/g;)V

    throw v0

    :catch_2
    new-instance v0, Lcom/ar/music/app/data/remote/MusicException;

    const/4 v15, 0x0

    const/16 v16, 0x0

    const-string v13, "offline"

    const-string v14, "The music service is unreachable."

    const/16 v17, 0xc

    const/16 v18, 0x0

    move-object v12, v0

    invoke-direct/range {v12 .. v18}, Lcom/ar/music/app/data/remote/MusicException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;ILE2/g;)V

    throw v0
.end method

.method public static synthetic b(Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;)Ljava/lang/CharSequence;
    .locals 0

    invoke-static {p0}, Lcom/ar/music/app/data/remote/YtMusicClient;->parseBrowseCard$lambda$41(Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;)Ljava/lang/CharSequence;

    move-result-object p0

    return-object p0
.end method

.method private final browseCached(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;
    .locals 6

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-object v2, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->browseCache:Ljava/util/HashMap;

    monitor-enter v2

    :try_start_0
    iget-object v3, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->browseCache:Ljava/util/HashMap;

    invoke-virtual {v3, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ar/music/app/data/remote/YtMusicClient$BrowseEntry;

    if-eqz v3, :cond_0

    invoke-virtual {v3}, Lcom/ar/music/app/data/remote/YtMusicClient$BrowseEntry;->getAt()J

    move-result-wide v4

    sub-long/2addr v0, v4

    const-wide/32 v4, 0xdbba0

    cmp-long v0, v0, v4

    if-gez v0, :cond_0

    invoke-virtual {v3}, Lcom/ar/music/app/data/remote/YtMusicClient$BrowseEntry;->getJson()Lorg/json/JSONObject;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v2

    return-object p1

    :catchall_0
    move-exception p1

    goto/16 :goto_3

    :cond_0
    monitor-exit v2

    const-string v0, "browse"

    invoke-direct {p0, v0, p2}, Lcom/ar/music/app/data/remote/YtMusicClient;->call(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object p2

    iget-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->browseCache:Ljava/util/HashMap;

    monitor-enter v0

    :try_start_1
    iget-object v1, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->browseCache:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->size()I

    move-result v1

    const/16 v2, 0xdc

    if-le v1, v2, :cond_2

    iget-object v1, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->browseCache:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object v1

    const-string v2, "<get-entries>(...)"

    invoke-static {v2, v1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v1, Ljava/lang/Iterable;

    new-instance v2, Lcom/ar/music/app/data/remote/YtMusicClient$browseCached$lambda$63$$inlined$sortedBy$1;

    invoke-direct {v2}, Lcom/ar/music/app/data/remote/YtMusicClient$browseCached$lambda$63$$inlined$sortedBy$1;-><init>()V

    invoke-static {v1, v2}, Lr2/l;->T(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v1

    const/16 v2, 0x3c

    invoke-static {v1, v2}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v1

    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v1, v3}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :catchall_1
    move-exception p1

    goto :goto_2

    :cond_1
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    iget-object v3, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->browseCache:Ljava/util/HashMap;

    invoke-virtual {v3, v2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->browseCache:Ljava/util/HashMap;

    new-instance v2, Lcom/ar/music/app/data/remote/YtMusicClient$BrowseEntry;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    invoke-direct {v2, p2, v3, v4}, Lcom/ar/music/app/data/remote/YtMusicClient$BrowseEntry;-><init>(Lorg/json/JSONObject;J)V

    invoke-interface {v1, p1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit v0

    return-object p2

    :goto_2
    monitor-exit v0

    throw p1

    :goto_3
    monitor-exit v2

    throw p1
.end method

.method public static synthetic c(Lcom/ar/music/app/data/remote/YtMusicClient;Ljava/util/LinkedHashMap;Lorg/json/JSONObject;)Lq2/y;
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/ar/music/app/data/remote/YtMusicClient;->getMoodChips$lambda$81(Lcom/ar/music/app/data/remote/YtMusicClient;Ljava/util/LinkedHashMap;Lorg/json/JSONObject;)Lq2/y;

    move-result-object p0

    return-object p0
.end method

.method private final call(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;
    .locals 7

    invoke-direct {p0}, Lcom/ar/music/app/data/remote/YtMusicClient;->pageConfig()Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;

    move-result-object v0

    invoke-direct {p0}, Lcom/ar/music/app/data/remote/YtMusicClient;->languageOf()Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;->regionOf(Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, p1, p2, v1, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;->attempt(Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;)Lcom/ar/music/app/data/remote/YtMusicClient$Attempt;

    move-result-object v0

    instance-of v1, v0, Lcom/ar/music/app/data/remote/YtMusicClient$Attempt$Json;

    if-eqz v1, :cond_0

    check-cast v0, Lcom/ar/music/app/data/remote/YtMusicClient$Attempt$Json;

    invoke-virtual {v0}, Lcom/ar/music/app/data/remote/YtMusicClient$Attempt$Json;->getJson()Lorg/json/JSONObject;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->config:Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;

    invoke-direct {p0}, Lcom/ar/music/app/data/remote/YtMusicClient;->pageConfig()Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;

    move-result-object v0

    invoke-direct {p0}, Lcom/ar/music/app/data/remote/YtMusicClient;->languageOf()Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;->regionOf(Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {p0, p1, p2, v1, v2}, Lcom/ar/music/app/data/remote/YtMusicClient;->attempt(Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;)Lcom/ar/music/app/data/remote/YtMusicClient$Attempt;

    move-result-object v3

    instance-of v4, v3, Lcom/ar/music/app/data/remote/YtMusicClient$Attempt$Json;

    if-eqz v4, :cond_1

    check-cast v3, Lcom/ar/music/app/data/remote/YtMusicClient$Attempt$Json;

    invoke-virtual {v3}, Lcom/ar/music/app/data/remote/YtMusicClient$Attempt$Json;->getJson()Lorg/json/JSONObject;

    move-result-object p1

    return-object p1

    :cond_1
    const-string v3, "en"

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_3

    invoke-direct {p0, p1, p2, v3, v2}, Lcom/ar/music/app/data/remote/YtMusicClient;->attempt(Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;)Lcom/ar/music/app/data/remote/YtMusicClient$Attempt;

    move-result-object v4

    instance-of v5, v4, Lcom/ar/music/app/data/remote/YtMusicClient$Attempt$Json;

    if-eqz v5, :cond_2

    iput-object v1, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->refusedLanguage:Ljava/lang/String;

    check-cast v4, Lcom/ar/music/app/data/remote/YtMusicClient$Attempt$Json;

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/YtMusicClient$Attempt$Json;->getJson()Lorg/json/JSONObject;

    move-result-object p1

    return-object p1

    :cond_2
    move-object v1, v3

    :cond_3
    const-string v3, "US"

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    invoke-direct {p0, p1, p2, v1, v3}, Lcom/ar/music/app/data/remote/YtMusicClient;->attempt(Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;)Lcom/ar/music/app/data/remote/YtMusicClient$Attempt;

    move-result-object p1

    instance-of p2, p1, Lcom/ar/music/app/data/remote/YtMusicClient$Attempt$Json;

    if-eqz p2, :cond_4

    invoke-direct {p0, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;->regionOf(Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->refusedRegion:Ljava/lang/String;

    check-cast p1, Lcom/ar/music/app/data/remote/YtMusicClient$Attempt$Json;

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/YtMusicClient$Attempt$Json;->getJson()Lorg/json/JSONObject;

    move-result-object p1

    return-object p1

    :cond_4
    new-instance p1, Lcom/ar/music/app/data/remote/MusicException;

    const/16 v5, 0xc

    const/4 v6, 0x0

    const-string v1, "server"

    const-string v2, "The music service refused the request."

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p1

    invoke-direct/range {v0 .. v6}, Lcom/ar/music/app/data/remote/MusicException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;ILE2/g;)V

    throw p1
.end method

.method private final cleanRegion(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    sget-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->REGION_ONLY_RE:LN2/l;

    invoke-virtual {v0, p1}, LN2/l;->d(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p1, v0}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "toUpperCase(...)"

    invoke-static {v0, p1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    const-string p1, ""

    :goto_0
    return-object p1
.end method

.method private final columnOf(Lorg/json/JSONArray;I)Lorg/json/JSONObject;
    .locals 0

    if-eqz p1, :cond_0

    invoke-static {p1, p2}, Lcom/ar/music/app/data/remote/JsonExtKt;->objAt(Lorg/json/JSONArray;I)Lorg/json/JSONObject;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return-object p1
.end method

.method public static synthetic d(LE2/w;Ljava/lang/String;Lorg/json/JSONObject;)Lq2/y;
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/ar/music/app/data/remote/YtMusicClient;->findRenderer$lambda$54(LE2/w;Ljava/lang/String;Lorg/json/JSONObject;)Lq2/y;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic e(Ljava/util/ArrayList;Lorg/json/JSONObject;)Lq2/y;
    .locals 0

    invoke-static {p0, p1}, Lcom/ar/music/app/data/remote/YtMusicClient;->pickThumb$lambda$12(Ljava/util/List;Lorg/json/JSONObject;)Lq2/y;

    move-result-object p0

    return-object p0
.end method

.method private final explicitOf(Lorg/json/JSONObject;)Z
    .locals 3

    const/4 v0, 0x0

    if-eqz p1, :cond_3

    const-string v1, "badges"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object p1

    if-eqz p1, :cond_3

    invoke-static {p1}, Lcom/ar/music/app/data/remote/JsonExtKt;->objects(Lorg/json/JSONArray;)Ljava/util/List;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_1

    :cond_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lorg/json/JSONObject;

    const-string v2, "musicInlineBadgeRenderer"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    if-eqz v1, :cond_2

    const-string v2, "icon"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    if-eqz v1, :cond_2

    const-string v2, "iconType"

    invoke-static {v1, v2}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_2
    const/4 v1, 0x0

    :goto_0
    const-string v2, "MUSIC_EXPLICIT_BADGE"

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_3
    :goto_1
    return v0
.end method

.method private final extractBrowseItems(Lorg/json/JSONObject;)Lq2/i;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            ")",
            "Lq2/i;"
        }
    .end annotation

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    new-instance v2, Ljava/util/HashSet;

    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    new-instance v4, Ljava/util/HashSet;

    invoke-direct {v4}, Ljava/util/HashSet;-><init>()V

    new-instance v8, Lcom/ar/music/app/data/remote/b;

    move-object v0, v8

    move-object v1, p0

    move-object v3, v6

    move-object v5, v7

    invoke-direct/range {v0 .. v5}, Lcom/ar/music/app/data/remote/b;-><init>(Lcom/ar/music/app/data/remote/YtMusicClient;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/util/HashSet;Ljava/util/ArrayList;)V

    const/4 v0, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x2

    invoke-static {p1, v1, v8, v2, v0}, Lcom/ar/music/app/data/remote/JsonExtKt;->walk$default(Ljava/lang/Object;ILD2/c;ILjava/lang/Object;)V

    new-instance p1, Lq2/i;

    invoke-direct {p1, v6, v7}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p1
.end method

.method private static final extractBrowseItems$lambda$48(Lcom/ar/music/app/data/remote/YtMusicClient;Ljava/util/HashSet;Ljava/util/List;Ljava/util/HashSet;Ljava/util/List;Lorg/json/JSONObject;)Lq2/y;
    .locals 2

    const-string v0, "o"

    invoke-static {v0, p5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "musicResponsiveListItemRenderer"

    invoke-virtual {p5, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-direct {p0, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;->parseBrowseSong(Lorg/json/JSONObject;)Lcom/ar/music/app/data/remote/RawTrack;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/ar/music/app/data/remote/RawTrack;->getVideoId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-interface {p2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_0
    const-string p1, "musicTwoRowItemRenderer"

    invoke-virtual {p5, p1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-direct {p0, p1}, Lcom/ar/music/app/data/remote/YtMusicClient;->parseBrowseCard(Lorg/json/JSONObject;)Lcom/ar/music/app/data/remote/BrowseCard;

    move-result-object p0

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Lcom/ar/music/app/data/remote/BrowseCard;->getKind()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0}, Lcom/ar/music/app/data/remote/BrowseCard;->getBrowseId()Ljava/lang/String;

    move-result-object p2

    new-instance p5, Ljava/lang/StringBuilder;

    invoke-direct {p5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ":"

    invoke-virtual {p5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p5, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p3, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-interface {p4, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_1
    sget-object p0, Lq2/y;->a:Lq2/y;

    return-object p0
.end method

.method private final extractShelves(Lorg/json/JSONObject;)Ljava/util/List;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            ")",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/Shelf;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    new-instance v1, LV1/g2;

    const/4 v2, 0x3

    invoke-direct {v1, v2, v0}, LV1/g2;-><init>(ILjava/util/ArrayList;)V

    const/4 v2, 0x0

    const/4 v3, 0x2

    const/4 v4, 0x0

    invoke-static {p1, v2, v1, v3, v4}, Lcom/ar/music/app/data/remote/JsonExtKt;->walk$default(Ljava/lang/Object;ILD2/c;ILjava/lang/Object;)V

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    new-instance v2, Ljava/util/IdentityHashMap;

    invoke-direct {v2}, Ljava/util/IdentityHashMap;-><init>()V

    invoke-static {v2}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    move-result-object v2

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/16 v5, 0xa

    if-eqz v3, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lorg/json/JSONObject;

    invoke-interface {v2, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    const-string v6, "contents"

    invoke-virtual {v3, v6}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v3

    if-eqz v3, :cond_1

    invoke-static {v3}, Lcom/ar/music/app/data/remote/JsonExtKt;->objects(Lorg/json/JSONArray;)Ljava/util/List;

    move-result-object v3

    goto :goto_0

    :cond_1
    move-object v3, v4

    :goto_0
    if-nez v3, :cond_2

    sget-object v3, Lr2/t;->d:Lr2/t;

    :cond_2
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_3
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lorg/json/JSONObject;

    invoke-direct {p0, v6}, Lcom/ar/music/app/data/remote/YtMusicClient;->extractBrowseItems(Lorg/json/JSONObject;)Lq2/i;

    move-result-object v7

    iget-object v8, v7, Lq2/i;->d:Ljava/lang/Object;

    check-cast v8, Ljava/util/List;

    iget-object v7, v7, Lq2/i;->e:Ljava/lang/Object;

    check-cast v7, Ljava/util/List;

    new-instance v9, Ljava/util/ArrayList;

    invoke-static {v8, v5}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v10

    invoke-direct {v9, v10}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_2
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_4

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/ar/music/app/data/remote/RawTrack;

    new-instance v11, Lcom/ar/music/app/data/remote/ShelfItem$Song;

    invoke-direct {v11, v10}, Lcom/ar/music/app/data/remote/ShelfItem$Song;-><init>(Lcom/ar/music/app/data/remote/RawTrack;)V

    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_4
    new-instance v8, Ljava/util/ArrayList;

    invoke-static {v7, v5}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v10

    invoke-direct {v8, v10}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_3
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_5

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/ar/music/app/data/remote/BrowseCard;

    new-instance v11, Lcom/ar/music/app/data/remote/ShelfItem$Card;

    invoke-direct {v11, v10}, Lcom/ar/music/app/data/remote/ShelfItem$Card;-><init>(Lcom/ar/music/app/data/remote/BrowseCard;)V

    invoke-virtual {v8, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_5
    invoke-static {v9, v8}, Lr2/l;->Q(Ljava/util/Collection;Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object v7

    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v8

    if-nez v8, :cond_3

    new-instance v8, Lcom/ar/music/app/data/remote/Shelf;

    invoke-direct {p0, v6}, Lcom/ar/music/app/data/remote/YtMusicClient;->shelfTitle(Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v6

    invoke-direct {v8, v6, v7}, Lcom/ar/music/app/data/remote/Shelf;-><init>(Ljava/lang/String;Ljava/util/List;)V

    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_6
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-direct {p0, p1}, Lcom/ar/music/app/data/remote/YtMusicClient;->extractBrowseItems(Lorg/json/JSONObject;)Lq2/i;

    move-result-object p1

    iget-object v0, p1, Lq2/i;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    iget-object p1, p1, Lq2/i;->e:Ljava/lang/Object;

    check-cast p1, Ljava/util/List;

    new-instance v2, Ljava/util/ArrayList;

    invoke-static {v0, v5}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_7

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ar/music/app/data/remote/RawTrack;

    new-instance v4, Lcom/ar/music/app/data/remote/ShelfItem$Song;

    invoke-direct {v4, v3}, Lcom/ar/music/app/data/remote/ShelfItem$Song;-><init>(Lcom/ar/music/app/data/remote/RawTrack;)V

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_7
    new-instance v0, Ljava/util/ArrayList;

    invoke-static {p1, v5}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_8

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ar/music/app/data/remote/BrowseCard;

    new-instance v4, Lcom/ar/music/app/data/remote/ShelfItem$Card;

    invoke-direct {v4, v3}, Lcom/ar/music/app/data/remote/ShelfItem$Card;-><init>(Lcom/ar/music/app/data/remote/BrowseCard;)V

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_8
    invoke-static {v2, v0}, Lr2/l;->Q(Ljava/util/Collection;Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_9

    new-instance v0, Lcom/ar/music/app/data/remote/Shelf;

    const-string v2, ""

    invoke-direct {v0, v2, p1}, Lcom/ar/music/app/data/remote/Shelf;-><init>(Ljava/lang/String;Ljava/util/List;)V

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_9
    return-object v1
.end method

.method private static final extractShelves$lambda$49(Ljava/util/List;Lorg/json/JSONObject;)Lq2/y;
    .locals 1

    const-string v0, "o"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "sectionListRenderer"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    if-eqz p1, :cond_0

    const-string v0, "contents"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_0
    sget-object p0, Lq2/y;->a:Lq2/y;

    return-object p0
.end method

.method public static synthetic f(Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;)Ljava/lang/CharSequence;
    .locals 0

    invoke-static {p0}, Lcom/ar/music/app/data/remote/YtMusicClient;->parseBrowseSong$lambda$34(Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;)Ljava/lang/CharSequence;

    move-result-object p0

    return-object p0
.end method

.method private final findRenderer(Lorg/json/JSONObject;Ljava/lang/String;)Lorg/json/JSONObject;
    .locals 4

    new-instance v0, LE2/w;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, LR2/c;

    const/16 v2, 0xa

    invoke-direct {v1, v0, p2, v2}, LR2/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    const/4 p2, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x2

    invoke-static {p1, v2, v1, v3, p2}, Lcom/ar/music/app/data/remote/JsonExtKt;->walk$default(Ljava/lang/Object;ILD2/c;ILjava/lang/Object;)V

    iget-object p1, v0, LE2/w;->d:Ljava/lang/Object;

    check-cast p1, Lorg/json/JSONObject;

    return-object p1
.end method

.method private static final findRenderer$lambda$54(LE2/w;Ljava/lang/String;Lorg/json/JSONObject;)Lq2/y;
    .locals 1

    const-string v0, "o"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LE2/w;->d:Ljava/lang/Object;

    if-nez v0, :cond_0

    invoke-virtual {p2, p1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    iput-object p1, p0, LE2/w;->d:Ljava/lang/Object;

    :cond_0
    sget-object p0, Lq2/y;->a:Lq2/y;

    return-object p0
.end method

.method private final firstWatchVideoId(Ljava/util/List;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lorg/json/JSONObject;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/json/JSONObject;

    invoke-direct {p0, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;->watchVideoId(Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method private final formDataFor(Ljava/lang/String;)Lorg/json/JSONObject;
    .locals 2

    sget-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->REGION_ONLY_RE:LN2/l;

    invoke-virtual {v0, p1}, LN2/l;->d(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p1, v0}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "toUpperCase(...)"

    invoke-static {v0, p1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    new-instance v1, Lorg/json/JSONArray;

    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    invoke-virtual {v1, p1}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    move-result-object p1

    const-string v1, "selectedValues"

    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public static synthetic g(Lorg/json/JSONObject;)Ljava/lang/CharSequence;
    .locals 0

    invoke-static {p0}, Lcom/ar/music/app/data/remote/YtMusicClient;->runsText$lambda$8(Lorg/json/JSONObject;)Ljava/lang/CharSequence;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic getBrowseShelves$default(Lcom/ar/music/app/data/remote/YtMusicClient;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/util/List;
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/remote/YtMusicClient;->getBrowseShelves(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method private final getCategoryPlaylists(Ljava/lang/String;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;",
            ">;"
        }
    .end annotation

    invoke-direct {p0}, Lcom/ar/music/app/data/remote/YtMusicClient;->getMoodChips()Ljava/util/Map;

    move-result-object v0

    invoke-static {p1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p1, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p1

    const-string v2, "toLowerCase(...)"

    invoke-static {v2, p1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ar/music/app/data/remote/YtMusicClient$Chip;

    if-nez p1, :cond_0

    sget-object p1, Lr2/t;->d:Lr2/t;

    return-object p1

    :cond_0
    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/YtMusicClient$Chip;->getTitle()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v1, "mood-cat|"

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    const-string v2, "browseId"

    const-string v3, "FEmusic_moods_and_genres_category"

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v2, "params"

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/YtMusicClient$Chip;->getParams()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, v2, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-direct {p0, v0, v1}, Lcom/ar/music/app/data/remote/YtMusicClient;->browseCached(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object p1

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-direct {p0, p1}, Lcom/ar/music/app/data/remote/YtMusicClient;->extractShelves(Lorg/json/JSONObject;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_7

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ar/music/app/data/remote/Shelf;

    invoke-virtual {v2}, Lcom/ar/music/app/data/remote/Shelf;->getItems()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_2
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ar/music/app/data/remote/ShelfItem;

    instance-of v4, v3, Lcom/ar/music/app/data/remote/ShelfItem$Card;

    if-eqz v4, :cond_3

    check-cast v3, Lcom/ar/music/app/data/remote/ShelfItem$Card;

    goto :goto_1

    :cond_3
    const/4 v3, 0x0

    :goto_1
    if-eqz v3, :cond_2

    invoke-virtual {v3}, Lcom/ar/music/app/data/remote/ShelfItem$Card;->getCard()Lcom/ar/music/app/data/remote/BrowseCard;

    move-result-object v3

    if-nez v3, :cond_4

    goto :goto_0

    :cond_4
    invoke-virtual {v3}, Lcom/ar/music/app/data/remote/BrowseCard;->getKind()Ljava/lang/String;

    move-result-object v4

    const-string v5, "playlist"

    invoke-static {v4, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-virtual {v3}, Lcom/ar/music/app/data/remote/BrowseCard;->getBrowseId()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    move-result v4

    if-nez v4, :cond_5

    goto :goto_0

    :cond_5
    invoke-virtual {v3}, Lcom/ar/music/app/data/remote/BrowseCard;->getBrowseId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6

    goto :goto_0

    :cond_6
    new-instance v4, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;

    invoke-virtual {v3}, Lcom/ar/music/app/data/remote/BrowseCard;->getBrowseId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3}, Lcom/ar/music/app/data/remote/BrowseCard;->getTitle()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3}, Lcom/ar/music/app/data/remote/BrowseCard;->getArtworkUrl()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v4, v5, v6, v3}, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_7
    return-object v1
.end method

.method private final getChartPlaylists()Ljava/util/List;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-static {p0, v3, v2, v3}, Lcom/ar/music/app/data/remote/YtMusicClient;->getCharts$default(Lcom/ar/music/app/data/remote/YtMusicClient;Ljava/lang/String;ILjava/lang/Object;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ar/music/app/data/remote/Shelf;

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/Shelf;->getItems()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_1
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ar/music/app/data/remote/ShelfItem;

    instance-of v6, v5, Lcom/ar/music/app/data/remote/ShelfItem$Card;

    if-eqz v6, :cond_2

    check-cast v5, Lcom/ar/music/app/data/remote/ShelfItem$Card;

    goto :goto_1

    :cond_2
    move-object v5, v3

    :goto_1
    if-eqz v5, :cond_1

    invoke-virtual {v5}, Lcom/ar/music/app/data/remote/ShelfItem$Card;->getCard()Lcom/ar/music/app/data/remote/BrowseCard;

    move-result-object v5

    if-nez v5, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {v5}, Lcom/ar/music/app/data/remote/BrowseCard;->getKind()Ljava/lang/String;

    move-result-object v6

    const-string v7, "playlist"

    invoke-static {v6, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    invoke-virtual {v5}, Lcom/ar/music/app/data/remote/BrowseCard;->getBrowseId()Ljava/lang/String;

    move-result-object v6

    invoke-interface {v6}, Ljava/lang/CharSequence;->length()I

    move-result v6

    if-nez v6, :cond_4

    goto :goto_0

    :cond_4
    invoke-virtual {v5}, Lcom/ar/music/app/data/remote/BrowseCard;->getBrowseId()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v1, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_5

    goto :goto_0

    :cond_5
    new-instance v6, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;

    invoke-virtual {v5}, Lcom/ar/music/app/data/remote/BrowseCard;->getBrowseId()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5}, Lcom/ar/music/app/data/remote/BrowseCard;->getTitle()Ljava/lang/String;

    move-result-object v9

    const/4 v11, 0x4

    const/4 v12, 0x0

    const/4 v10, 0x0

    move-object v7, v6

    invoke-direct/range {v7 .. v12}, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILE2/g;)V

    invoke-interface {v0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_6
    return-object v0
.end method

.method public static synthetic getCharts$default(Lcom/ar/music/app/data/remote/YtMusicClient;Ljava/lang/String;ILjava/lang/Object;)Ljava/util/List;
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    :cond_0
    invoke-virtual {p0, p1}, Lcom/ar/music/app/data/remote/YtMusicClient;->getCharts(Ljava/lang/String;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic getCollection$default(Lcom/ar/music/app/data/remote/YtMusicClient;Ljava/lang/String;ZILjava/lang/Object;)Lcom/ar/music/app/data/remote/CollectionPage;
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/remote/YtMusicClient;->getCollection(Ljava/lang/String;Z)Lcom/ar/music/app/data/remote/CollectionPage;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic getLatestSongs$default(Lcom/ar/music/app/data/remote/YtMusicClient;IILjava/lang/Object;)Lcom/ar/music/app/data/remote/LatestResult;
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/16 p1, 0xc

    :cond_0
    invoke-virtual {p0, p1}, Lcom/ar/music/app/data/remote/YtMusicClient;->getLatestSongs(I)Lcom/ar/music/app/data/remote/LatestResult;

    move-result-object p0

    return-object p0
.end method

.method private final getMoodChips()Ljava/util/Map;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/ar/music/app/data/remote/YtMusicClient$Chip;",
            ">;"
        }
    .end annotation

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    const-string v1, "browseId"

    const-string v2, "FEmusic_moods_and_genres"

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "put(...)"

    invoke-static {v1, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v1, "moods-catalog"

    invoke-direct {p0, v1, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;->browseCached(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object v0

    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v2, LR2/c;

    const/16 v3, 0xc

    invoke-direct {v2, p0, v1, v3}, LR2/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x2

    invoke-static {v0, v4, v2, v5, v3}, Lcom/ar/music/app/data/remote/JsonExtKt;->walk$default(Ljava/lang/Object;ILD2/c;ILjava/lang/Object;)V

    return-object v1
.end method

.method private static final getMoodChips$lambda$81(Lcom/ar/music/app/data/remote/YtMusicClient;Ljava/util/LinkedHashMap;Lorg/json/JSONObject;)Lq2/y;
    .locals 4

    const-string v0, "o"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "musicNavigationButtonRenderer"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p2

    sget-object v0, Lq2/y;->a:Lq2/y;

    if-nez p2, :cond_0

    return-object v0

    :cond_0
    const-string v1, "buttonText"

    invoke-virtual {p2, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    const-string v3, "runs"

    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-static {v1}, Lcom/ar/music/app/data/remote/JsonExtKt;->objects(Lorg/json/JSONArray;)Ljava/util/List;

    move-result-object v1

    goto :goto_0

    :cond_1
    move-object v1, v2

    :goto_0
    if-nez v1, :cond_2

    sget-object v1, Lr2/t;->d:Lr2/t;

    :cond_2
    invoke-direct {p0, v1}, Lcom/ar/music/app/data/remote/YtMusicClient;->runsText(Ljava/util/List;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v1, "clickCommand"

    invoke-virtual {p2, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p2

    if-eqz p2, :cond_3

    const-string v1, "browseEndpoint"

    invoke-virtual {p2, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p2

    if-eqz p2, :cond_3

    const-string v1, "params"

    invoke-static {p2, v1}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_3

    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    move-result v1

    if-lez v1, :cond_3

    move-object v2, p2

    :cond_3
    sget-object p2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p0, p2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p2

    const-string v1, "toLowerCase(...)"

    invoke-static {v1, p2}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result v1

    if-lez v1, :cond_4

    if-eqz v2, :cond_4

    invoke-virtual {p1, p2}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    new-instance v1, Lcom/ar/music/app/data/remote/YtMusicClient$Chip;

    invoke-direct {v1, p0, v2}, Lcom/ar/music/app/data/remote/YtMusicClient$Chip;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {p1, p2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    return-object v0
.end method

.method public static synthetic getRadioTracks$default(Lcom/ar/music/app/data/remote/YtMusicClient;Ljava/lang/String;ILjava/util/Set;ILjava/lang/Object;)Lcom/ar/music/app/data/remote/RadioResult;
    .locals 0

    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_0

    const/16 p2, 0x14

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    sget-object p3, Lr2/v;->d:Lr2/v;

    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ar/music/app/data/remote/YtMusicClient;->getRadioTracks(Ljava/lang/String;ILjava/util/Set;)Lcom/ar/music/app/data/remote/RadioResult;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic getRecommendations$default(Lcom/ar/music/app/data/remote/YtMusicClient;Ljava/util/List;Ljava/util/List;Ljava/util/List;IILjava/lang/Object;)Ljava/util/List;
    .locals 0

    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_0

    sget-object p3, Lr2/t;->d:Lr2/t;

    :cond_0
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_1

    const/16 p4, 0x10

    :cond_1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ar/music/app/data/remote/YtMusicClient;->getRecommendations(Ljava/util/List;Ljava/util/List;Ljava/util/List;I)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic getTrendingSongs$default(Lcom/ar/music/app/data/remote/YtMusicClient;IILjava/lang/Object;)Lcom/ar/music/app/data/remote/TrendingResult;
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/16 p1, 0xc

    :cond_0
    invoke-virtual {p0, p1}, Lcom/ar/music/app/data/remote/YtMusicClient;->getTrendingSongs(I)Lcom/ar/music/app/data/remote/TrendingResult;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic h(Ljava/util/ArrayList;Lorg/json/JSONObject;)Lq2/y;
    .locals 0

    invoke-static {p0, p1}, Lcom/ar/music/app/data/remote/YtMusicClient;->searchSongs$lambda$22(Ljava/util/List;Lorg/json/JSONObject;)Lq2/y;

    move-result-object p0

    return-object p0
.end method

.method private final headerInfo(Lorg/json/JSONObject;)Lcom/ar/music/app/data/remote/HeaderInfo;
    .locals 13

    const-string v0, "musicResponsiveHeaderRenderer"

    invoke-direct {p0, p1, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;->findRenderer(Lorg/json/JSONObject;Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    const-string v0, "musicDetailHeaderRenderer"

    invoke-direct {p0, p1, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;->findRenderer(Lorg/json/JSONObject;Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    const-string p1, "title"

    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    const-string v2, "runs"

    if-eqz p1, :cond_1

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-static {p1}, Lcom/ar/music/app/data/remote/JsonExtKt;->objects(Lorg/json/JSONArray;)Ljava/util/List;

    move-result-object p1

    goto :goto_0

    :cond_1
    move-object p1, v1

    :goto_0
    sget-object v3, Lr2/t;->d:Lr2/t;

    if-nez p1, :cond_2

    move-object p1, v3

    :cond_2
    invoke-direct {p0, p1}, Lcom/ar/music/app/data/remote/YtMusicClient;->runsText(Ljava/util/List;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    const-string p1, "subtitle"

    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    if-eqz p1, :cond_3

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object p1

    if-eqz p1, :cond_3

    invoke-static {p1}, Lcom/ar/music/app/data/remote/JsonExtKt;->objects(Lorg/json/JSONArray;)Ljava/util/List;

    move-result-object p1

    goto :goto_1

    :cond_3
    move-object p1, v1

    :goto_1
    if-nez p1, :cond_4

    goto :goto_2

    :cond_4
    move-object v3, p1

    :goto_2
    invoke-direct {p0, v3}, Lcom/ar/music/app/data/remote/YtMusicClient;->refsFromRuns(Ljava/util/List;)Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;

    move-result-object p1

    invoke-direct {p0, v3}, Lcom/ar/music/app/data/remote/YtMusicClient;->splitSegments(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_6

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, Ljava/lang/String;

    sget-object v8, Lcom/ar/music/app/data/remote/YtMusicClient;->YEAR_RE:LN2/l;

    invoke-virtual {v8, v7}, LN2/l;->d(Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_5

    goto :goto_3

    :cond_6
    move-object v6, v1

    :goto_3
    check-cast v6, Ljava/lang/String;

    invoke-direct {p0, v3}, Lcom/ar/music/app/data/remote/YtMusicClient;->runsText(Ljava/util/List;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->getArtists()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_7

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->getArtists()Ljava/util/List;

    move-result-object v7

    new-instance v11, Lcom/ar/music/app/data/remote/a;

    const/4 v2, 0x1

    invoke-direct {v11, v2}, Lcom/ar/music/app/data/remote/a;-><init>(I)V

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-string v8, ", "

    const/16 v12, 0x1e

    :goto_4
    invoke-static/range {v7 .. v12}, Lr2/l;->M(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/c;I)Ljava/lang/String;

    move-result-object v2

    move-object v7, v2

    goto :goto_6

    :cond_7
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_8
    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_9

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v8, v4

    check-cast v8, Ljava/lang/String;

    invoke-static {v8, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_8

    invoke-virtual {v7, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_9
    const/4 v10, 0x0

    const/4 v11, 0x0

    const-string v8, " \u2022 "

    const/4 v9, 0x0

    const/16 v12, 0x3e

    goto :goto_4

    :goto_6
    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->getArtists()Ljava/util/List;

    move-result-object p1

    new-instance v8, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {p1, v2}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v8, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_7
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_a

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;

    invoke-virtual {v2}, Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v8, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_a
    if-eqz v6, :cond_b

    invoke-static {v6}, LN2/v;->t0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v1

    :cond_b
    move-object v9, v1

    invoke-direct {p0, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;->pickThumb(Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v10

    new-instance p1, Lcom/ar/music/app/data/remote/HeaderInfo;

    move-object v4, p1

    move-object v6, v3

    invoke-direct/range {v4 .. v10}, Lcom/ar/music/app/data/remote/HeaderInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;)V

    return-object p1
.end method

.method private static final headerInfo$lambda$56(Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;)Ljava/lang/CharSequence;
    .locals 1

    const-string v0, "it"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;->getName()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic i(Lcom/ar/music/app/data/remote/YtMusicClient;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/util/HashSet;Ljava/util/ArrayList;Lorg/json/JSONObject;)Lq2/y;
    .locals 0

    invoke-static/range {p0 .. p5}, Lcom/ar/music/app/data/remote/YtMusicClient;->extractBrowseItems$lambda$48(Lcom/ar/music/app/data/remote/YtMusicClient;Ljava/util/HashSet;Ljava/util/List;Ljava/util/HashSet;Ljava/util/List;Lorg/json/JSONObject;)Lq2/y;

    move-result-object p0

    return-object p0
.end method

.method private final isArtistBrowseId(Ljava/lang/String;)Z
    .locals 2

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    const-string v1, "MPRE"

    invoke-static {p1, v0, v1}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "VL"

    invoke-static {p1, v0, v1}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "OLAK"

    invoke-static {p1, v0, v1}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "FEmusic"

    invoke-static {p1, v0, v1}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_1

    const/4 v0, 0x1

    :cond_1
    :goto_0
    return v0
.end method

.method public static synthetic j(Lcom/ar/music/app/data/remote/YtMusicClient;Ljava/util/ArrayList;Lorg/json/JSONObject;)Lq2/y;
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/ar/music/app/data/remote/YtMusicClient;->searchSuggestions$lambda$24(Lcom/ar/music/app/data/remote/YtMusicClient;Ljava/util/List;Lorg/json/JSONObject;)Lq2/y;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic k(Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;)Ljava/lang/CharSequence;
    .locals 0

    invoke-static {p0}, Lcom/ar/music/app/data/remote/YtMusicClient;->headerInfo$lambda$56(Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;)Ljava/lang/CharSequence;

    move-result-object p0

    return-object p0
.end method

.method private final languageOf()Ljava/lang/String;
    .locals 2

    const-string v0, "en"

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->refusedLanguage:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    :goto_0
    return-object v0
.end method

.method private final loadConfig()Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;
    .locals 12

    const/4 v0, 0x0

    :try_start_0
    new-instance v1, LD0/p;

    invoke-direct {v1}, LD0/p;-><init>()V

    const-string v2, "https://music.youtube.com/"

    invoke-virtual {v1, v2}, LD0/p;->q(Ljava/lang/String;)V

    const-string v2, "User-Agent"

    const-string v3, "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36"

    invoke-virtual {v1, v2, v3}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, "Accept-Language"

    const-string v3, "en-US,en;q=0.9"

    invoke-virtual {v1, v2, v3}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, "GET"

    invoke-virtual {v1, v2, v0}, LD0/p;->p(Ljava/lang/String;LF0/f;)V

    invoke-virtual {v1}, LD0/p;->h()Lh3/u;

    move-result-object v1

    iget-object v2, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->client:Lh3/s;

    invoke-virtual {v2, v1}, Lh3/s;->a(Lh3/u;)Ll3/h;

    move-result-object v1

    iget-object v2, v1, Ll3/h;->g:Ll3/g;

    sget-object v3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v4, 0x9

    invoke-virtual {v2, v4, v5, v3}, Lu3/L;->g(JLjava/util/concurrent/TimeUnit;)Lu3/L;

    invoke-virtual {v1}, Ll3/h;->e()Lh3/w;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    invoke-virtual {v1}, Lh3/w;->c()Z

    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez v2, :cond_0

    :try_start_2
    invoke-static {v1, v0}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    return-object v0

    :cond_0
    :try_start_3
    iget-object v2, v1, Lh3/w;->j:LH1/n;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, LH1/n;->j()Ljava/lang/String;

    move-result-object v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v2

    goto/16 :goto_5

    :cond_1
    move-object v2, v0

    :goto_0
    const-string v3, ""

    if-nez v2, :cond_2

    move-object v2, v3

    :cond_2
    :try_start_4
    invoke-static {v1, v0}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    sget-object v1, Lcom/ar/music/app/data/remote/YtMusicClient;->VERSION_RE:LN2/l;

    const/4 v4, 0x0

    invoke-virtual {v1, v4, v2}, LN2/l;->b(ILjava/lang/String;)LN2/i;

    move-result-object v1

    if-eqz v1, :cond_7

    invoke-virtual {v1}, LN2/i;->a()Ljava/util/List;

    move-result-object v1

    check-cast v1, LN2/h;

    const/4 v5, 0x1

    invoke-virtual {v1, v5}, LN2/h;->get(I)Ljava/lang/Object;

    move-result-object v1

    move-object v7, v1

    check-cast v7, Ljava/lang/String;

    if-nez v7, :cond_3

    goto :goto_4

    :cond_3
    sget-object v1, Lcom/ar/music/app/data/remote/YtMusicClient;->VISITOR_RE:LN2/l;

    invoke-virtual {v1, v4, v2}, LN2/l;->b(ILjava/lang/String;)LN2/i;

    move-result-object v1

    if-eqz v1, :cond_4

    invoke-virtual {v1}, LN2/i;->a()Ljava/util/List;

    move-result-object v1

    check-cast v1, LN2/h;

    invoke-virtual {v1, v5}, LN2/h;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v6

    if-lez v6, :cond_4

    move-object v8, v1

    goto :goto_1

    :cond_4
    move-object v8, v0

    :goto_1
    sget-object v1, Lcom/ar/music/app/data/remote/YtMusicClient;->REGION_RE:LN2/l;

    invoke-virtual {v1, v4, v2}, LN2/l;->b(ILjava/lang/String;)LN2/i;

    move-result-object v1

    if-eqz v1, :cond_5

    invoke-virtual {v1}, LN2/i;->a()Ljava/util/List;

    move-result-object v1

    check-cast v1, LN2/h;

    invoke-virtual {v1, v5}, LN2/h;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    goto :goto_2

    :cond_5
    move-object v1, v0

    :goto_2
    if-nez v1, :cond_6

    goto :goto_3

    :cond_6
    move-object v3, v1

    :goto_3
    invoke-direct {p0, v3}, Lcom/ar/music/app/data/remote/YtMusicClient;->cleanRegion(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    new-instance v1, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v10

    move-object v6, v1

    invoke-direct/range {v6 .. v11}, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    move-object v0, v1

    goto :goto_6

    :cond_7
    :goto_4
    return-object v0

    :goto_5
    :try_start_5
    throw v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :catchall_1
    move-exception v3

    :try_start_6
    invoke-static {v1, v2}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v3
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    :catch_0
    :goto_6
    return-object v0
.end method

.method private final navBrowseId(Lorg/json/JSONObject;)Ljava/lang/String;
    .locals 2

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    const-string v1, "navigationEndpoint"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    if-eqz p1, :cond_0

    const-string v1, "browseEndpoint"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    if-eqz p1, :cond_0

    const-string v1, "browseId"

    invoke-static {p1, v1}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    if-lez v1, :cond_0

    move-object v0, p1

    :cond_0
    return-object v0
.end method

.method private final normalizeItem(Lorg/json/JSONObject;)Lcom/ar/music/app/data/remote/RawTrack;
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "flexColumns"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v2

    const/4 v3, 0x0

    invoke-direct {v0, v2, v3}, Lcom/ar/music/app/data/remote/YtMusicClient;->columnOf(Lorg/json/JSONArray;I)Lorg/json/JSONObject;

    move-result-object v4

    invoke-direct {v0, v4}, Lcom/ar/music/app/data/remote/YtMusicClient;->runsOfColumn(Lorg/json/JSONObject;)Ljava/util/List;

    move-result-object v4

    const/4 v5, 0x1

    invoke-direct {v0, v2, v5}, Lcom/ar/music/app/data/remote/YtMusicClient;->columnOf(Lorg/json/JSONArray;I)Lorg/json/JSONObject;

    move-result-object v6

    invoke-direct {v0, v6}, Lcom/ar/music/app/data/remote/YtMusicClient;->runsOfColumn(Lorg/json/JSONObject;)Ljava/util/List;

    move-result-object v6

    invoke-direct {v0, v4}, Lcom/ar/music/app/data/remote/YtMusicClient;->runsText(Ljava/util/List;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v10

    const-string v7, "playlistItemData"

    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v7

    const/4 v8, 0x0

    if-eqz v7, :cond_2

    const-string v9, "videoId"

    invoke-static {v7, v9}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_2

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v9

    if-lez v9, :cond_0

    goto :goto_0

    :cond_0
    move-object v7, v8

    :goto_0
    if-nez v7, :cond_1

    goto :goto_1

    :cond_1
    move-object v9, v7

    goto :goto_2

    :cond_2
    :goto_1
    invoke-direct {v0, v4}, Lcom/ar/music/app/data/remote/YtMusicClient;->firstWatchVideoId(Ljava/util/List;)Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_3

    invoke-direct {v0, v6}, Lcom/ar/music/app/data/remote/YtMusicClient;->firstWatchVideoId(Ljava/util/List;)Ljava/lang/String;

    move-result-object v4

    :cond_3
    move-object v9, v4

    :goto_2
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v4

    if-nez v4, :cond_4

    goto/16 :goto_e

    :cond_4
    if-eqz v9, :cond_13

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v4

    if-nez v4, :cond_5

    goto/16 :goto_e

    :cond_5
    const-string v4, ""

    filled-new-array {v4}, [Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lr2/m;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v7

    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_3
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_7

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lorg/json/JSONObject;

    const-string v12, "text"

    invoke-static {v11, v12}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    invoke-static {v11}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v12

    invoke-virtual {v12}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v12

    const-string v13, "\u2022"

    invoke-static {v12, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_6

    invoke-interface {v7, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_6
    invoke-static {v7}, Lr2/m;->t(Ljava/util/List;)I

    move-result v12

    invoke-static {v7}, Lr2/l;->N(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v13

    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-interface {v7, v12, v11}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :cond_7
    new-instance v4, Ljava/util/ArrayList;

    const/16 v6, 0xa

    invoke-static {v7, v6}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_4
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_8

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-static {v7}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_8
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_9
    :goto_5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_a

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v11, v7

    check-cast v11, Ljava/lang/String;

    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v11

    if-lez v11, :cond_9

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_a
    invoke-static {v6}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    if-eqz v4, :cond_d

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v7

    if-lez v7, :cond_b

    goto :goto_6

    :cond_b
    move-object v4, v8

    :goto_6
    if-nez v4, :cond_c

    goto :goto_8

    :cond_c
    :goto_7
    move-object v12, v4

    goto :goto_9

    :cond_d
    :goto_8
    const-string v4, "Unknown artist"

    goto :goto_7

    :goto_9
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v4

    const-string v7, "Single"

    move v14, v3

    move-object v13, v7

    :goto_a
    if-ge v5, v4, :cond_11

    sget-object v3, Lcom/ar/music/app/data/remote/YtMusicClient;->CLOCK_SEGMENT_RE:LN2/l;

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/CharSequence;

    invoke-virtual {v3, v11}, LN2/l;->d(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_e

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-direct {v0, v3}, Lcom/ar/music/app/data/remote/YtMusicClient;->parseClock(Ljava/lang/String;)I

    move-result v3

    move v14, v3

    goto :goto_c

    :cond_e
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_f

    goto :goto_b

    :cond_f
    invoke-virtual {v13, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_10

    :goto_b
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    move-object v13, v3

    check-cast v13, Ljava/lang/String;

    :cond_10
    :goto_c
    add-int/lit8 v5, v5, 0x1

    goto :goto_a

    :cond_11
    const/4 v3, 0x2

    invoke-direct {v0, v2, v3}, Lcom/ar/music/app/data/remote/YtMusicClient;->columnOf(Lorg/json/JSONArray;I)Lorg/json/JSONObject;

    move-result-object v2

    invoke-direct {v0, v2}, Lcom/ar/music/app/data/remote/YtMusicClient;->runsOfColumn(Lorg/json/JSONObject;)Ljava/util/List;

    move-result-object v2

    invoke-direct {v0, v2}, Lcom/ar/music/app/data/remote/YtMusicClient;->runsText(Ljava/util/List;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    sget-object v3, Lcom/ar/music/app/data/remote/YtMusicClient;->PLAYS_RE:LN2/l;

    invoke-virtual {v3, v2}, LN2/l;->a(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_12

    move-object/from16 v16, v2

    goto :goto_d

    :cond_12
    move-object/from16 v16, v8

    :goto_d
    new-instance v2, Lcom/ar/music/app/data/remote/RawTrack;

    sget-object v3, Lcom/ar/music/app/data/remote/YtMusicClient;->Companion:Lcom/ar/music/app/data/remote/YtMusicClient$Companion;

    invoke-virtual {v3, v12}, Lcom/ar/music/app/data/remote/YtMusicClient$Companion;->splitArtists(Ljava/lang/String;)Ljava/util/List;

    move-result-object v11

    invoke-direct/range {p0 .. p1}, Lcom/ar/music/app/data/remote/YtMusicClient;->pickThumb(Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v15

    invoke-direct/range {p0 .. p1}, Lcom/ar/music/app/data/remote/YtMusicClient;->explicitOf(Lorg/json/JSONObject;)Z

    move-result v17

    const/16 v20, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x200

    move-object v8, v2

    invoke-direct/range {v8 .. v20}, Lcom/ar/music/app/data/remote/RawTrack;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;ILE2/g;)V

    return-object v2

    :cond_13
    :goto_e
    return-object v8
.end method

.method private final pageConfig()Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;
    .locals 7

    iget-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->config:Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;

    if-eqz v0, :cond_0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-virtual {v0}, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->getLoadedAt()J

    move-result-wide v3

    sub-long/2addr v1, v3

    const-wide/32 v3, 0x1499700

    cmp-long v1, v1, v3

    if-gez v1, :cond_0

    return-object v0

    :cond_0
    invoke-direct {p0}, Lcom/ar/music/app/data/remote/YtMusicClient;->loadConfig()Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;

    move-result-object v0

    if-nez v0, :cond_1

    new-instance v0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    const-wide/32 v3, 0x1450320

    sub-long v5, v1, v3

    const-string v2, "1.20261031.09.00"

    const/4 v3, 0x0

    const-string v4, ""

    move-object v1, v0

    invoke-direct/range {v1 .. v6}, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    :cond_1
    iput-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->config:Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;

    return-object v0
.end method

.method private final parseBrowseCard(Lorg/json/JSONObject;)Lcom/ar/music/app/data/remote/BrowseCard;
    .locals 24

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "title"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    const-string v3, "runs"

    if-eqz v2, :cond_0

    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-static {v2}, Lcom/ar/music/app/data/remote/JsonExtKt;->objects(Lorg/json/JSONArray;)Ljava/util/List;

    move-result-object v2

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    sget-object v5, Lr2/t;->d:Lr2/t;

    if-nez v2, :cond_1

    move-object v2, v5

    :cond_1
    invoke-direct {v0, v2}, Lcom/ar/music/app/data/remote/YtMusicClient;->runsText(Ljava/util/List;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v10

    const-string v6, "navigationEndpoint"

    invoke-virtual {v1, v6}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v7

    if-nez v7, :cond_4

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lorg/json/JSONObject;

    invoke-virtual {v7, v6}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v7

    if-eqz v7, :cond_2

    goto :goto_1

    :cond_3
    const/4 v7, 0x0

    :cond_4
    :goto_1
    if-eqz v7, :cond_5

    const-string v2, "browseEndpoint"

    invoke-virtual {v7, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    if-eqz v2, :cond_5

    const-string v6, "browseId"

    invoke-static {v2, v6}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_5

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v6

    if-lez v6, :cond_5

    move-object v9, v2

    goto :goto_2

    :cond_5
    const/4 v9, 0x0

    :goto_2
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_7

    :cond_6
    :goto_3
    const/4 v1, 0x0

    goto/16 :goto_12

    :cond_7
    if-eqz v9, :cond_6

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_8

    goto :goto_3

    :cond_8
    const-string v2, "FEmusic"

    const/4 v6, 0x0

    invoke-static {v9, v6, v2}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_9

    goto :goto_3

    :cond_9
    const-string v2, "subtitle"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    if-eqz v2, :cond_a

    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v2

    if-eqz v2, :cond_a

    invoke-static {v2}, Lcom/ar/music/app/data/remote/JsonExtKt;->objects(Lorg/json/JSONArray;)Ljava/util/List;

    move-result-object v2

    goto :goto_4

    :cond_a
    const/4 v2, 0x0

    :goto_4
    if-nez v2, :cond_b

    goto :goto_5

    :cond_b
    move-object v5, v2

    :goto_5
    invoke-direct {v0, v5}, Lcom/ar/music/app/data/remote/YtMusicClient;->refsFromRuns(Ljava/util/List;)Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;

    move-result-object v2

    invoke-direct {v0, v5}, Lcom/ar/music/app/data/remote/YtMusicClient;->splitSegments(Ljava/util/List;)Ljava/util/List;

    move-result-object v3

    invoke-static {v3}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    if-eqz v5, :cond_c

    sget-object v7, Lcom/ar/music/app/data/remote/YtMusicClient;->TYPE_LABELS:Ljava/util/Set;

    invoke-interface {v7, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_c

    goto :goto_6

    :cond_c
    const/4 v5, 0x0

    :goto_6
    if-eqz v5, :cond_d

    invoke-static {v3}, Lr2/l;->F(Ljava/util/List;)Ljava/util/List;

    move-result-object v3

    :cond_d
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_e
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_f

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    move-object v11, v8

    check-cast v11, Ljava/lang/String;

    sget-object v12, Lcom/ar/music/app/data/remote/YtMusicClient;->YEAR_RE:LN2/l;

    invoke-virtual {v12, v11}, LN2/l;->d(Ljava/lang/CharSequence;)Z

    move-result v11

    if-eqz v11, :cond_e

    goto :goto_7

    :cond_f
    const/4 v8, 0x0

    :goto_7
    check-cast v8, Ljava/lang/String;

    if-eqz v8, :cond_10

    invoke-static {v8}, LN2/v;->t0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v7

    move-object v14, v7

    goto :goto_8

    :cond_10
    const/4 v14, 0x0

    :goto_8
    const-string v7, "MPRE"

    invoke-static {v9, v6, v7}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v7

    const-string v11, "Artist"

    const-string v12, "Playlist"

    const-string v13, "Album"

    const-string v15, "playlist"

    const-string v4, "album"

    if-eqz v7, :cond_12

    :cond_11
    :goto_9
    move-object v6, v4

    goto :goto_c

    :cond_12
    const-string v7, "VL"

    invoke-static {v9, v6, v7}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v7

    if-nez v7, :cond_17

    const-string v7, "OLAK"

    invoke-static {v9, v6, v7}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_13

    goto :goto_b

    :cond_13
    const-string v7, "UC"

    invoke-static {v9, v6, v7}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v6

    const-string v7, "artist"

    if-eqz v6, :cond_15

    :cond_14
    :goto_a
    move-object v6, v7

    goto :goto_c

    :cond_15
    invoke-static {v5, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_11

    const-string v6, "Single"

    invoke-static {v5, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_11

    const-string v6, "EP"

    invoke-static {v5, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_16

    goto :goto_9

    :cond_16
    invoke-static {v5, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_18

    :cond_17
    :goto_b
    move-object v6, v15

    goto :goto_c

    :cond_18
    invoke-static {v5, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_14

    const-string v6, "Profile"

    invoke-static {v5, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_19

    goto :goto_a

    :cond_19
    const/4 v6, 0x0

    :goto_c
    if-nez v6, :cond_1a

    const/4 v7, 0x0

    return-object v7

    :cond_1a
    invoke-virtual {v2}, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->getArtists()Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_1b

    invoke-virtual {v2}, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->getArtists()Ljava/util/List;

    move-result-object v17

    new-instance v3, Lcom/ar/music/app/data/remote/a;

    const/4 v7, 0x0

    invoke-direct {v3, v7}, Lcom/ar/music/app/data/remote/a;-><init>(I)V

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-string v18, ", "

    const/16 v22, 0x1e

    move-object/from16 v21, v3

    invoke-static/range {v17 .. v22}, Lr2/l;->M(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/c;I)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v23, v11

    goto :goto_e

    :cond_1b
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_d
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v17

    if-eqz v17, :cond_1d

    move-object/from16 v23, v11

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    move-object/from16 v17, v3

    move-object v3, v11

    check-cast v3, Ljava/lang/String;

    invoke-static {v3, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1c

    invoke-virtual {v7, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1c
    move-object/from16 v3, v17

    move-object/from16 v11, v23

    goto :goto_d

    :cond_1d
    move-object/from16 v23, v11

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-string v18, " \u2022 "

    const/16 v19, 0x0

    const/16 v22, 0x3e

    move-object/from16 v17, v7

    invoke-static/range {v17 .. v22}, Lr2/l;->M(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/c;I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v7

    if-nez v7, :cond_1e

    const-string v3, "Unknown artist"

    :cond_1e
    :goto_e
    if-nez v5, :cond_21

    invoke-virtual {v6, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1f

    move-object v11, v13

    goto :goto_f

    :cond_1f
    invoke-virtual {v6, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_20

    move-object v11, v12

    goto :goto_f

    :cond_20
    move-object/from16 v11, v23

    goto :goto_f

    :cond_21
    move-object v11, v5

    :goto_f
    const-string v4, "thumbnailRenderer"

    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v4

    if-eqz v4, :cond_22

    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    const-string v7, "thumbnail"

    invoke-virtual {v5, v7, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v4

    goto :goto_10

    :cond_22
    const/4 v4, 0x0

    :goto_10
    invoke-virtual {v2}, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->getArtists()Ljava/util/List;

    move-result-object v2

    new-instance v13, Ljava/util/ArrayList;

    const/16 v5, 0xa

    invoke-static {v2, v5}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v13, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_11
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_23

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;

    invoke-virtual {v5}, Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;->getName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v13, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_11

    :cond_23
    invoke-direct {v0, v4}, Lcom/ar/music/app/data/remote/YtMusicClient;->pickThumb(Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v15

    invoke-direct/range {p0 .. p1}, Lcom/ar/music/app/data/remote/YtMusicClient;->explicitOf(Lorg/json/JSONObject;)Z

    move-result v16

    new-instance v1, Lcom/ar/music/app/data/remote/BrowseCard;

    move-object v7, v1

    move-object v8, v6

    move-object v12, v3

    invoke-direct/range {v7 .. v16}, Lcom/ar/music/app/data/remote/BrowseCard;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Z)V

    :goto_12
    return-object v1
.end method

.method private static final parseBrowseCard$lambda$41(Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;)Ljava/lang/CharSequence;
    .locals 1

    const-string v0, "it"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;->getName()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private final parseBrowseSong(Lorg/json/JSONObject;)Lcom/ar/music/app/data/remote/RawTrack;
    .locals 22

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "flexColumns"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v2

    const/4 v3, 0x0

    invoke-direct {v0, v2, v3}, Lcom/ar/music/app/data/remote/YtMusicClient;->columnOf(Lorg/json/JSONArray;I)Lorg/json/JSONObject;

    move-result-object v4

    invoke-direct {v0, v4}, Lcom/ar/music/app/data/remote/YtMusicClient;->runsOfColumn(Lorg/json/JSONObject;)Ljava/util/List;

    move-result-object v4

    const/4 v5, 0x1

    invoke-direct {v0, v2, v5}, Lcom/ar/music/app/data/remote/YtMusicClient;->columnOf(Lorg/json/JSONArray;I)Lorg/json/JSONObject;

    move-result-object v5

    invoke-direct {v0, v5}, Lcom/ar/music/app/data/remote/YtMusicClient;->runsOfColumn(Lorg/json/JSONObject;)Ljava/util/List;

    move-result-object v5

    const/4 v6, 0x2

    invoke-direct {v0, v2, v6}, Lcom/ar/music/app/data/remote/YtMusicClient;->columnOf(Lorg/json/JSONArray;I)Lorg/json/JSONObject;

    move-result-object v2

    invoke-direct {v0, v2}, Lcom/ar/music/app/data/remote/YtMusicClient;->runsOfColumn(Lorg/json/JSONObject;)Ljava/util/List;

    move-result-object v2

    invoke-direct {v0, v4}, Lcom/ar/music/app/data/remote/YtMusicClient;->runsText(Ljava/util/List;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v9

    const-string v6, "playlistItemData"

    invoke-virtual {v1, v6}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v6

    const-string v7, "videoId"

    const/4 v8, 0x0

    if-eqz v6, :cond_2

    invoke-static {v6, v7}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_2

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v10

    if-lez v10, :cond_0

    goto :goto_0

    :cond_0
    move-object v6, v8

    :goto_0
    if-nez v6, :cond_1

    goto :goto_1

    :cond_1
    move-object v4, v6

    goto :goto_3

    :cond_2
    :goto_1
    const-string v6, "overlay"

    invoke-virtual {v1, v6}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v6

    if-eqz v6, :cond_3

    const-string v10, "musicItemThumbnailOverlayRenderer"

    invoke-virtual {v6, v10}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v6

    if-eqz v6, :cond_3

    const-string v10, "content"

    invoke-virtual {v6, v10}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v6

    if-eqz v6, :cond_3

    const-string v10, "musicPlayButtonRenderer"

    invoke-virtual {v6, v10}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v6

    if-eqz v6, :cond_3

    const-string v10, "playNavigationEndpoint"

    invoke-virtual {v6, v10}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v6

    if-eqz v6, :cond_3

    const-string v10, "watchEndpoint"

    invoke-virtual {v6, v10}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v6

    if-eqz v6, :cond_3

    invoke-static {v6, v7}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_3

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v7

    if-lez v7, :cond_3

    goto :goto_2

    :cond_3
    move-object v6, v8

    :goto_2
    if-nez v6, :cond_1

    invoke-direct {v0, v4}, Lcom/ar/music/app/data/remote/YtMusicClient;->firstWatchVideoId(Ljava/util/List;)Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_4

    invoke-direct {v0, v5}, Lcom/ar/music/app/data/remote/YtMusicClient;->firstWatchVideoId(Ljava/util/List;)Ljava/lang/String;

    move-result-object v4

    :cond_4
    :goto_3
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v6

    if-nez v6, :cond_5

    goto/16 :goto_12

    :cond_5
    if-eqz v4, :cond_1f

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v6

    if-nez v6, :cond_6

    goto/16 :goto_12

    :cond_6
    invoke-static {v5, v2}, Lr2/l;->Q(Ljava/util/Collection;Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object v2

    invoke-direct {v0, v2}, Lcom/ar/music/app/data/remote/YtMusicClient;->refsFromRuns(Ljava/util/List;)Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;

    move-result-object v2

    invoke-direct {v0, v5}, Lcom/ar/music/app/data/remote/YtMusicClient;->splitSegments(Ljava/util/List;)Ljava/util/List;

    move-result-object v5

    invoke-static {v5}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    if-eqz v6, :cond_7

    sget-object v7, Lcom/ar/music/app/data/remote/YtMusicClient;->TYPE_LABELS:Ljava/util/Set;

    invoke-interface {v7, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_7

    goto :goto_4

    :cond_7
    move-object v6, v8

    :goto_4
    if-eqz v6, :cond_8

    invoke-static {v5}, Lr2/l;->F(Ljava/util/List;)Ljava/util/List;

    move-result-object v5

    :cond_8
    const-string v6, "fixedColumns"

    invoke-virtual {v1, v6}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v6

    if-eqz v6, :cond_9

    invoke-static {v6}, Lcom/ar/music/app/data/remote/JsonExtKt;->objects(Lorg/json/JSONArray;)Ljava/util/List;

    move-result-object v6

    goto :goto_5

    :cond_9
    move-object v6, v8

    :goto_5
    sget-object v7, Lr2/t;->d:Lr2/t;

    if-nez v6, :cond_a

    move-object v6, v7

    :cond_a
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_b
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_e

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lorg/json/JSONObject;

    const-string v11, "musicResponsiveListItemFixedColumnRenderer"

    invoke-virtual {v10, v11}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v10

    if-eqz v10, :cond_c

    const-string v11, "text"

    invoke-virtual {v10, v11}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v10

    if-eqz v10, :cond_c

    const-string v11, "runs"

    invoke-virtual {v10, v11}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v10

    if-eqz v10, :cond_c

    invoke-static {v10}, Lcom/ar/music/app/data/remote/JsonExtKt;->objects(Lorg/json/JSONArray;)Ljava/util/List;

    move-result-object v10

    goto :goto_6

    :cond_c
    move-object v10, v8

    :goto_6
    if-nez v10, :cond_d

    move-object v10, v7

    :cond_d
    invoke-direct {v0, v10}, Lcom/ar/music/app/data/remote/YtMusicClient;->runsText(Ljava/util/List;)Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v10

    sget-object v11, Lcom/ar/music/app/data/remote/YtMusicClient;->CLOCK_SEGMENT_RE:LN2/l;

    invoke-virtual {v11, v10}, LN2/l;->d(Ljava/lang/CharSequence;)Z

    move-result v11

    if-eqz v11, :cond_b

    invoke-direct {v0, v10}, Lcom/ar/music/app/data/remote/YtMusicClient;->parseClock(Ljava/lang/String;)I

    move-result v3

    :cond_e
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_f
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_10

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v10, v7

    check-cast v10, Ljava/lang/String;

    sget-object v11, Lcom/ar/music/app/data/remote/YtMusicClient;->PLAYS_RE:LN2/l;

    invoke-virtual {v11, v10}, LN2/l;->a(Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_f

    goto :goto_7

    :cond_10
    move-object v7, v8

    :goto_7
    move-object v15, v7

    check-cast v15, Ljava/lang/String;

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_11
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_12

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v10, v7

    check-cast v10, Ljava/lang/String;

    sget-object v11, Lcom/ar/music/app/data/remote/YtMusicClient;->CLOCK_SEGMENT_RE:LN2/l;

    invoke-virtual {v11, v10}, LN2/l;->d(Ljava/lang/CharSequence;)Z

    move-result v10

    if-eqz v10, :cond_11

    goto :goto_8

    :cond_12
    move-object v7, v8

    :goto_8
    check-cast v7, Ljava/lang/String;

    if-nez v3, :cond_13

    if-eqz v7, :cond_13

    invoke-direct {v0, v7}, Lcom/ar/music/app/data/remote/YtMusicClient;->parseClock(Ljava/lang/String;)I

    move-result v3

    :cond_13
    move v13, v3

    invoke-virtual {v2}, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->getAlbum()Lcom/ar/music/app/data/remote/YtMusicClient$AlbumRef;

    move-result-object v3

    if-eqz v3, :cond_15

    invoke-virtual {v3}, Lcom/ar/music/app/data/remote/YtMusicClient$AlbumRef;->getTitle()Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_14

    goto :goto_a

    :cond_14
    :goto_9
    move-object v12, v3

    goto :goto_c

    :cond_15
    :goto_a
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_16
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_17

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v10, v6

    check-cast v10, Ljava/lang/String;

    invoke-static {v10, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_16

    invoke-static {v10, v15}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_16

    sget-object v11, Lcom/ar/music/app/data/remote/YtMusicClient;->YEAR_RE:LN2/l;

    invoke-virtual {v11, v10}, LN2/l;->d(Ljava/lang/CharSequence;)Z

    move-result v10

    if-nez v10, :cond_16

    goto :goto_b

    :cond_17
    move-object v6, v8

    :goto_b
    check-cast v6, Ljava/lang/String;

    if-nez v6, :cond_18

    const-string v3, "Single"

    goto :goto_9

    :cond_18
    move-object v12, v6

    :goto_c
    invoke-virtual {v2}, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->getArtists()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_19

    invoke-virtual {v2}, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->getArtists()Ljava/util/List;

    move-result-object v16

    new-instance v3, Lcom/ar/music/app/data/remote/a;

    const/4 v5, 0x2

    invoke-direct {v3, v5}, Lcom/ar/music/app/data/remote/a;-><init>(I)V

    const/16 v18, 0x0

    const/16 v19, 0x0

    const-string v17, ", "

    const/16 v21, 0x1e

    move-object/from16 v20, v3

    invoke-static/range {v16 .. v21}, Lr2/l;->M(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/c;I)Ljava/lang/String;

    move-result-object v3

    :goto_d
    move-object v11, v3

    goto :goto_f

    :cond_19
    invoke-static {v5}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    if-eqz v3, :cond_1c

    invoke-virtual {v3, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1a

    move-object v8, v3

    :cond_1a
    if-nez v8, :cond_1b

    goto :goto_e

    :cond_1b
    move-object v11, v8

    goto :goto_f

    :cond_1c
    :goto_e
    const-string v3, "Unknown artist"

    goto :goto_d

    :goto_f
    invoke-virtual {v2}, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->getArtists()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_1e

    invoke-virtual {v2}, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->getArtists()Ljava/util/List;

    move-result-object v2

    new-instance v3, Ljava/util/ArrayList;

    const/16 v5, 0xa

    invoke-static {v2, v5}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_10
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1d

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;

    invoke-virtual {v5}, Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;->getName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_10

    :cond_1d
    move-object v10, v3

    goto :goto_11

    :cond_1e
    sget-object v2, Lcom/ar/music/app/data/remote/YtMusicClient;->Companion:Lcom/ar/music/app/data/remote/YtMusicClient$Companion;

    invoke-virtual {v2, v11}, Lcom/ar/music/app/data/remote/YtMusicClient$Companion;->splitArtists(Ljava/lang/String;)Ljava/util/List;

    move-result-object v2

    move-object v10, v2

    :goto_11
    invoke-direct/range {p0 .. p1}, Lcom/ar/music/app/data/remote/YtMusicClient;->pickThumb(Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v14

    invoke-direct/range {p0 .. p1}, Lcom/ar/music/app/data/remote/YtMusicClient;->explicitOf(Lorg/json/JSONObject;)Z

    move-result v16

    new-instance v1, Lcom/ar/music/app/data/remote/RawTrack;

    const/16 v17, 0x0

    move-object v7, v1

    move-object v8, v4

    invoke-direct/range {v7 .. v17}, Lcom/ar/music/app/data/remote/RawTrack;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V

    return-object v1

    :cond_1f
    :goto_12
    return-object v8
.end method

.method private static final parseBrowseSong$lambda$34(Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;)Ljava/lang/CharSequence;
    .locals 1

    const-string v0, "it"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;->getName()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private final parseClock(Ljava/lang/String;)I
    .locals 4

    sget-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->CLOCK_RE:LN2/l;

    if-nez p1, :cond_0

    const-string p1, ""

    :cond_0
    const/4 v1, 0x0

    invoke-virtual {v0, v1, p1}, LN2/l;->b(ILjava/lang/String;)LN2/i;

    move-result-object p1

    if-nez p1, :cond_1

    return v1

    :cond_1
    invoke-virtual {p1}, LN2/i;->a()Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x3

    check-cast v0, LN2/h;

    invoke-virtual {v0, v1}, LN2/h;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-lez v1, :cond_2

    invoke-virtual {p1}, LN2/i;->a()Ljava/util/List;

    move-result-object v1

    check-cast v1, LN2/h;

    invoke-virtual {v1, v3}, LN2/h;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v1

    mul-int/lit16 v1, v1, 0xe10

    invoke-virtual {p1}, LN2/i;->a()Ljava/util/List;

    move-result-object p1

    check-cast p1, LN2/h;

    invoke-virtual {p1, v2}, LN2/h;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p1

    mul-int/lit8 p1, p1, 0x3c

    add-int/2addr p1, v1

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    add-int/2addr v0, p1

    goto :goto_0

    :cond_2
    invoke-virtual {p1}, LN2/i;->a()Ljava/util/List;

    move-result-object v0

    check-cast v0, LN2/h;

    invoke-virtual {v0, v3}, LN2/h;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    mul-int/lit8 v0, v0, 0x3c

    invoke-virtual {p1}, LN2/i;->a()Ljava/util/List;

    move-result-object p1

    check-cast p1, LN2/h;

    invoke-virtual {p1, v2}, LN2/h;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p1

    add-int/2addr v0, p1

    :goto_0
    return v0
.end method

.method private final pickDiverse(Ljava/util/List;I)Ljava/util/List;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/RawTrack;",
            ">;I)",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/RawTrack;",
            ">;"
        }
    .end annotation

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    new-instance v8, Ljava/util/HashSet;

    invoke-direct {v8}, Ljava/util/HashSet;-><init>()V

    new-instance v9, Ljava/util/HashMap;

    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    const/4 v6, 0x1

    move-object v0, p1

    move-object v1, v7

    move v2, p2

    move-object v3, v8

    move-object v4, p0

    move-object v5, v9

    invoke-static/range {v0 .. v6}, Lcom/ar/music/app/data/remote/YtMusicClient;->pickDiverse$fill(Ljava/util/List;Ljava/util/ArrayList;ILjava/util/HashSet;Lcom/ar/music/app/data/remote/YtMusicClient;Ljava/util/HashMap;I)V

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-ge v0, p2, :cond_0

    const/4 v6, 0x2

    move-object v0, p1

    move-object v1, v7

    move v2, p2

    move-object v3, v8

    move-object v4, p0

    move-object v5, v9

    invoke-static/range {v0 .. v6}, Lcom/ar/music/app/data/remote/YtMusicClient;->pickDiverse$fill(Ljava/util/List;Ljava/util/ArrayList;ILjava/util/HashSet;Lcom/ar/music/app/data/remote/YtMusicClient;Ljava/util/HashMap;I)V

    :cond_0
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-ge v0, p2, :cond_1

    const v6, 0x7fffffff

    move-object v0, p1

    move-object v1, v7

    move v2, p2

    move-object v3, v8

    move-object v4, p0

    move-object v5, v9

    invoke-static/range {v0 .. v6}, Lcom/ar/music/app/data/remote/YtMusicClient;->pickDiverse$fill(Ljava/util/List;Ljava/util/ArrayList;ILjava/util/HashSet;Lcom/ar/music/app/data/remote/YtMusicClient;Ljava/util/HashMap;I)V

    :cond_1
    return-object v7
.end method

.method private static final pickDiverse$fill(Ljava/util/List;Ljava/util/ArrayList;ILjava/util/HashSet;Lcom/ar/music/app/data/remote/YtMusicClient;Ljava/util/HashMap;I)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/RawTrack;",
            ">;",
            "Ljava/util/ArrayList<",
            "Lcom/ar/music/app/data/remote/RawTrack;",
            ">;I",
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/ar/music/app/data/remote/YtMusicClient;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;I)V"
        }
    .end annotation

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ar/music/app/data/remote/RawTrack;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-lt v1, p2, :cond_1

    return-void

    :cond_1
    invoke-virtual {v0}, Lcom/ar/music/app/data/remote/RawTrack;->getVideoId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p3, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-direct {p4, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;->primaryArtistKey(Lcom/ar/music/app/data/remote/RawTrack;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p5, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    if-eqz v2, :cond_2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    goto :goto_1

    :cond_2
    const/4 v2, 0x0

    :goto_1
    if-ge v2, p6, :cond_0

    invoke-virtual {v0}, Lcom/ar/music/app/data/remote/RawTrack;->getVideoId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p3, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {p5, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    return-void
.end method

.method private final pickThumb(Lorg/json/JSONObject;)Ljava/lang/String;
    .locals 6

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/4 v1, 0x0

    if-eqz p1, :cond_0

    const-string v2, "thumbnail"

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    new-instance v2, LV1/g2;

    const/4 v3, 0x2

    invoke-direct {v2, v3, v0}, LV1/g2;-><init>(ILjava/util/ArrayList;)V

    const/4 v3, 0x0

    const/4 v4, 0x2

    invoke-static {p1, v3, v2, v4, v1}, Lcom/ar/music/app/data/remote/JsonExtKt;->walk$default(Ljava/lang/Object;ILD2/c;ILjava/lang/Object;)V

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const-string v4, "url"

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Lorg/json/JSONObject;

    invoke-virtual {v5, v4}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    instance-of v4, v4, Ljava/lang/String;

    if-eqz v4, :cond_1

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_3

    return-object v1

    :cond_3
    new-instance v0, Lcom/ar/music/app/data/remote/YtMusicClient$pickThumb$$inlined$sortedByDescending$1;

    invoke-direct {v0}, Lcom/ar/music/app/data/remote/YtMusicClient$pickThumb$$inlined$sortedByDescending$1;-><init>()V

    invoke-static {p1, v0}, Lr2/l;->T(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lorg/json/JSONObject;

    invoke-static {p1, v4}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    sget-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->THUMB_SIZE_RE:LN2/l;

    const-string v1, "=w544-h544"

    invoke-virtual {v0, p1, v1}, LN2/l;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private static final pickThumb$lambda$12(Ljava/util/List;Lorg/json/JSONObject;)Lq2/y;
    .locals 1

    const-string v0, "o"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "thumbnails"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-static {p1}, Lcom/ar/music/app/data/remote/JsonExtKt;->objects(Lorg/json/JSONArray;)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/json/JSONObject;

    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    sget-object p0, Lq2/y;->a:Lq2/y;

    return-object p0
.end method

.method private final playableLength(Lcom/ar/music/app/data/remote/RawTrack;)Z
    .locals 1

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/RawTrack;->getDurationSec()I

    move-result p1

    const/16 v0, 0x384

    if-gt p1, v0, :cond_1

    if-lez p1, :cond_0

    const/16 v0, 0x1e

    if-lt p1, v0, :cond_1

    :cond_0
    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method private final primaryArtistKey(Lcom/ar/music/app/data/remote/RawTrack;)Ljava/lang/String;
    .locals 5

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/RawTrack;->getArtists()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-nez v0, :cond_6

    :cond_1
    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/RawTrack;->getArtistLine()Ljava/lang/String;

    move-result-object p1

    const-string v0, "[,&]"

    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    const-string v2, "compile(...)"

    invoke-static {v2, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v2, "input"

    invoke-static {v2, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v2, 0x0

    invoke-static {v2}, LN2/o;->Q0(I)V

    invoke-virtual {v0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    move-result v3

    if-nez v3, :cond_2

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    goto :goto_1

    :cond_2
    new-instance v3, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    :cond_3
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->start()I

    move-result v4

    invoke-virtual {p1, v2, v4}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v0}, Ljava/util/regex/Matcher;->end()I

    move-result v2

    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    move-result v4

    if-nez v4, :cond_3

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    invoke-virtual {p1, v2, v0}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v3, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object p1, v3

    :goto_1
    invoke-static {p1}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    if-eqz p1, :cond_4

    invoke-static {p1}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_4

    move-object v1, p1

    :cond_4
    if-nez v1, :cond_5

    const-string v0, "unknown"

    goto :goto_2

    :cond_5
    move-object v0, v1

    :cond_6
    :goto_2
    invoke-static {v0}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p1, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "toLowerCase(...)"

    invoke-static {v0, p1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    return-object p1
.end method

.method private final refsFromRuns(Ljava/util/List;)Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lorg/json/JSONObject;",
            ">;)",
            "Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 v2, 0x0

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lorg/json/JSONObject;

    invoke-direct {p0, v3}, Lcom/ar/music/app/data/remote/YtMusicClient;->navBrowseId(Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "text"

    invoke-static {v3, v5}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    if-eqz v4, :cond_0

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v5

    if-nez v5, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v5

    if-nez v5, :cond_2

    goto :goto_0

    :cond_2
    const-string v5, "\u2022"

    invoke-virtual {v3, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_0

    const-string v5, "\u00b7"

    invoke-virtual {v3, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    goto :goto_0

    :cond_3
    const/4 v5, 0x0

    const-string v6, "MPRE"

    invoke-static {v4, v5, v6}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_4

    if-nez v2, :cond_0

    new-instance v2, Lcom/ar/music/app/data/remote/YtMusicClient$AlbumRef;

    invoke-direct {v2, v4, v3}, Lcom/ar/music/app/data/remote/YtMusicClient$AlbumRef;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_4
    invoke-direct {p0, v4}, Lcom/ar/music/app/data/remote/YtMusicClient;->isArtistBrowseId(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-virtual {v1, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    new-instance v5, Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;

    invoke-direct {v5, v4, v3}, Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_5
    new-instance p1, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;

    invoke-direct {p1, v0, v2}, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;-><init>(Ljava/util/List;Lcom/ar/music/app/data/remote/YtMusicClient$AlbumRef;)V

    return-object p1
.end method

.method private final regionOf(Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;)Ljava/lang/String;
    .locals 2

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->getRegion()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v0

    const-string v1, "US"

    if-nez v0, :cond_0

    move-object p1, v1

    :cond_0
    iget-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->refusedRegion:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    move-object v1, p1

    :goto_0
    return-object v1
.end method

.method private final runsOfColumn(Lorg/json/JSONObject;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            ")",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;"
        }
    .end annotation

    if-eqz p1, :cond_0

    const-string v0, "musicResponsiveListItemFlexColumnRenderer"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    if-eqz p1, :cond_0

    const-string v0, "text"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    if-eqz p1, :cond_0

    const-string v0, "runs"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-static {p1}, Lcom/ar/music/app/data/remote/JsonExtKt;->objects(Lorg/json/JSONArray;)Ljava/util/List;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-nez p1, :cond_1

    sget-object p1, Lr2/t;->d:Lr2/t;

    :cond_1
    return-object p1
.end method

.method private final runsText(Ljava/util/List;)Ljava/lang/String;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lorg/json/JSONObject;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    new-instance v4, Lcom/ar/music/app/data/remote/a;

    const/4 v0, 0x3

    invoke-direct {v4, v0}, Lcom/ar/music/app/data/remote/a;-><init>(I)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const-string v1, ""

    const/16 v5, 0x1e

    move-object v0, p1

    invoke-static/range {v0 .. v5}, Lr2/l;->M(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/c;I)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private static final runsText$lambda$8(Lorg/json/JSONObject;)Ljava/lang/CharSequence;
    .locals 1

    const-string v0, "it"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "text"

    invoke-static {p0, v0}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic searchSongs$default(Lcom/ar/music/app/data/remote/YtMusicClient;Ljava/lang/String;IILjava/lang/Object;)Ljava/util/List;
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/16 p2, 0x14

    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/remote/YtMusicClient;->searchSongs(Ljava/lang/String;I)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method private static final searchSongs$lambda$22(Ljava/util/List;Lorg/json/JSONObject;)Lq2/y;
    .locals 1

    const-string v0, "o"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "musicResponsiveListItemRenderer"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_0
    sget-object p0, Lq2/y;->a:Lq2/y;

    return-object p0
.end method

.method private static final searchSuggestions$lambda$24(Lcom/ar/music/app/data/remote/YtMusicClient;Ljava/util/List;Lorg/json/JSONObject;)Lq2/y;
    .locals 1

    const-string v0, "o"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "searchSuggestionRenderer"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p2

    if-eqz p2, :cond_0

    const-string v0, "suggestion"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p2

    if-eqz p2, :cond_0

    const-string v0, "runs"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object p2

    if-eqz p2, :cond_0

    invoke-static {p2}, Lcom/ar/music/app/data/remote/JsonExtKt;->objects(Lorg/json/JSONArray;)Ljava/util/List;

    move-result-object p2

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    if-eqz p2, :cond_1

    invoke-direct {p0, p2}, Lcom/ar/music/app/data/remote/YtMusicClient;->runsText(Ljava/util/List;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result p2

    if-lez p2, :cond_1

    invoke-interface {p1, p0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1

    invoke-interface {p1, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_1
    sget-object p0, Lq2/y;->a:Lq2/y;

    return-object p0
.end method

.method private final shelfTitle(Lorg/json/JSONObject;)Ljava/lang/String;
    .locals 6

    const-string v0, "musicCarouselShelfRenderer"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "header"

    const-string v2, "title"

    const/4 v3, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v3

    :goto_0
    const-string v4, "musicShelfRenderer"

    invoke-virtual {p1, v4}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v4

    if-eqz v4, :cond_1

    invoke-virtual {v4, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v4

    goto :goto_1

    :cond_1
    move-object v4, v3

    :goto_1
    const-string v5, "gridRenderer"

    invoke-virtual {p1, v5}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    if-eqz p1, :cond_2

    const-string v1, "gridHeaderRenderer"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    goto :goto_2

    :cond_2
    move-object p1, v3

    :goto_2
    const-string v1, "runs"

    if-eqz v0, :cond_3

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-static {v0}, Lcom/ar/music/app/data/remote/JsonExtKt;->objects(Lorg/json/JSONArray;)Ljava/util/List;

    move-result-object v0

    goto :goto_3

    :cond_3
    move-object v0, v3

    :goto_3
    sget-object v2, Lr2/t;->d:Lr2/t;

    if-nez v0, :cond_4

    move-object v0, v2

    :cond_4
    invoke-direct {p0, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;->runsText(Ljava/util/List;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v5

    if-lez v5, :cond_5

    return-object v0

    :cond_5
    if-eqz v4, :cond_6

    invoke-virtual {v4, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v0

    if-eqz v0, :cond_6

    invoke-static {v0}, Lcom/ar/music/app/data/remote/JsonExtKt;->objects(Lorg/json/JSONArray;)Ljava/util/List;

    move-result-object v0

    goto :goto_4

    :cond_6
    move-object v0, v3

    :goto_4
    if-nez v0, :cond_7

    move-object v0, v2

    :cond_7
    invoke-direct {p0, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;->runsText(Ljava/util/List;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v4

    if-lez v4, :cond_8

    return-object v0

    :cond_8
    if-eqz p1, :cond_9

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object p1

    if-eqz p1, :cond_9

    invoke-static {p1}, Lcom/ar/music/app/data/remote/JsonExtKt;->objects(Lorg/json/JSONArray;)Ljava/util/List;

    move-result-object v3

    :cond_9
    if-nez v3, :cond_a

    goto :goto_5

    :cond_a
    move-object v2, v3

    :goto_5
    invoke-direct {p0, v2}, Lcom/ar/music/app/data/remote/YtMusicClient;->runsText(Ljava/util/List;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final shelfTracks(Ljava/util/List;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/Shelf;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/RawTrack;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ar/music/app/data/remote/Shelf;

    invoke-virtual {v1}, Lcom/ar/music/app/data/remote/Shelf;->getItems()Ljava/util/List;

    move-result-object v1

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, Lcom/ar/music/app/data/remote/ShelfItem$Song;

    if-eqz v4, :cond_0

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v2, v3}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ar/music/app/data/remote/ShelfItem$Song;

    invoke-virtual {v3}, Lcom/ar/music/app/data/remote/ShelfItem$Song;->getTrack()Lcom/ar/music/app/data/remote/RawTrack;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_2
    invoke-static {v1, v0}, Lr2/r;->B(Ljava/lang/Iterable;Ljava/util/AbstractCollection;)V

    goto :goto_0

    :cond_3
    return-object v0
.end method

.method private final shuffle(Ljava/util/List;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/RawTrack;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/RawTrack;",
            ">;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, Lr2/l;->a0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1

    invoke-static {p1}, Ljava/util/Collections;->shuffle(Ljava/util/List;)V

    return-object p1
.end method

.method private final shufflePlaylists(Ljava/util/List;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;",
            ">;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, Lr2/l;->a0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1

    invoke-static {p1}, Ljava/util/Collections;->shuffle(Ljava/util/List;)V

    return-object p1
.end method

.method private final splitSegments(Ljava/util/List;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lorg/json/JSONObject;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    const-string v0, ""

    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lr2/m;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lorg/json/JSONObject;

    const-string v3, "text"

    invoke-static {v2, v3}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, "\u2022"

    invoke-static {v3, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1

    const-string v4, "\u00b7"

    invoke-static {v3, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_1

    :cond_0
    invoke-static {v1}, Lr2/m;->t(Ljava/util/List;)I

    move-result v3

    invoke-static {v1}, Lr2/l;->N(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v3, v2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    :goto_1
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    new-instance p1, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {v1, v0}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_4
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_4

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_5
    return-object v0
.end method

.method private final watchVideoId(Lorg/json/JSONObject;)Ljava/lang/String;
    .locals 2

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    const-string v1, "navigationEndpoint"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    if-eqz p1, :cond_0

    const-string v1, "watchEndpoint"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    goto :goto_0

    :cond_0
    move-object p1, v0

    :goto_0
    if-eqz p1, :cond_1

    const-string v1, "videoId"

    invoke-static {p1, v1}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    if-lez v1, :cond_1

    move-object v0, p1

    :cond_1
    return-object v0
.end method


# virtual methods
.method public final getArtist(Ljava/lang/String;)Lcom/ar/music/app/data/remote/ArtistPage;
    .locals 14

    const-string v0, "browseId"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    sget-object p1, Lcom/ar/music/app/data/remote/YtMusicClient;->BROWSE_ID_RE:LN2/l;

    invoke-virtual {p1, v2}, LN2/l;->d(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_b

    const-string p1, "artist|"

    invoke-virtual {p1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {v1, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "put(...)"

    invoke-static {v1, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0, p1, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;->browseCached(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/ar/music/app/data/remote/YtMusicClient;->extractShelves(Lorg/json/JSONObject;)Ljava/util/List;

    move-result-object v4

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ar/music/app/data/remote/Shelf;

    invoke-virtual {v3}, Lcom/ar/music/app/data/remote/Shelf;->getItems()Ljava/util/List;

    move-result-object v3

    invoke-static {v3, v0}, Lr2/r;->B(Ljava/lang/Iterable;Ljava/util/AbstractCollection;)V

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    invoke-direct {p0, p1}, Lcom/ar/music/app/data/remote/YtMusicClient;->headerInfo(Lorg/json/JSONObject;)Lcom/ar/music/app/data/remote/HeaderInfo;

    move-result-object v3

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_1
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_2

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    instance-of v7, v6, Lcom/ar/music/app/data/remote/ShelfItem$Song;

    if-eqz v7, :cond_1

    invoke-virtual {p1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    new-instance v5, Ljava/util/ArrayList;

    const/16 v6, 0xa

    invoke-static {p1, v6}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/ar/music/app/data/remote/ShelfItem$Song;

    invoke-virtual {v7}, Lcom/ar/music/app/data/remote/ShelfItem$Song;->getTrack()Lcom/ar/music/app/data/remote/RawTrack;

    move-result-object v7

    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_3
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_4
    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_5

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, Lcom/ar/music/app/data/remote/RawTrack;

    invoke-virtual {v8}, Lcom/ar/music/app/data/remote/RawTrack;->getVideoId()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v1, v8}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_4

    invoke-virtual {p1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_5
    const/16 v1, 0x1e

    invoke-static {p1, v1}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v5

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_6
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    instance-of v7, v1, Lcom/ar/music/app/data/remote/ShelfItem$Card;

    if-eqz v7, :cond_6

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_7
    new-instance v0, Ljava/util/ArrayList;

    invoke-static {p1, v6}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_8

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ar/music/app/data/remote/ShelfItem$Card;

    invoke-virtual {v1}, Lcom/ar/music/app/data/remote/ShelfItem$Card;->getCard()Lcom/ar/music/app/data/remote/BrowseCard;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_8
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_9
    :goto_6
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lcom/ar/music/app/data/remote/BrowseCard;

    invoke-virtual {v1}, Lcom/ar/music/app/data/remote/BrowseCard;->getKind()Ljava/lang/String;

    move-result-object v1

    const-string v7, "album"

    invoke-static {v1, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_9

    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_a
    new-instance p1, Lcom/ar/music/app/data/remote/ArtistPage;

    move-object v1, p1

    invoke-direct/range {v1 .. v6}, Lcom/ar/music/app/data/remote/ArtistPage;-><init>(Ljava/lang/String;Lcom/ar/music/app/data/remote/HeaderInfo;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    return-object p1

    :cond_b
    new-instance p1, Lcom/ar/music/app/data/remote/MusicException;

    const/4 v10, 0x0

    const/4 v11, 0x0

    const-string v8, "not_found"

    const-string v9, "Invalid browse id."

    const/16 v12, 0xc

    const/4 v13, 0x0

    move-object v7, p1

    invoke-direct/range {v7 .. v13}, Lcom/ar/music/app/data/remote/MusicException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;ILE2/g;)V

    throw p1
.end method

.method public final getBrowseShelves(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/Shelf;",
            ">;"
        }
    .end annotation

    const-string v0, "browseId"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {v1, v0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    if-eqz p2, :cond_1

    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-direct {p0, p2}, Lcom/ar/music/app/data/remote/YtMusicClient;->formDataFor(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    if-eqz v1, :cond_1

    const-string v2, "formData"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_1
    :goto_0
    if-nez p2, :cond_2

    const-string p2, ""

    :cond_2
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "|"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-direct {p0, p1, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;->browseCached(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/ar/music/app/data/remote/YtMusicClient;->extractShelves(Lorg/json/JSONObject;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public final getCharts(Ljava/lang/String;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/Shelf;",
            ">;"
        }
    .end annotation

    if-eqz p1, :cond_1

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    sget-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->REGION_ONLY_RE:LN2/l;

    invoke-virtual {v0, p1}, LN2/l;->d(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p1, v0}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "toUpperCase(...)"

    invoke-static {v0, p1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x0

    :goto_1
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    const-string v1, "browseId"

    const-string v2, "FEmusic_charts"

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    if-eqz p1, :cond_2

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    new-instance v2, Lorg/json/JSONArray;

    invoke-direct {v2}, Lorg/json/JSONArray;-><init>()V

    invoke-virtual {v2, p1}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    move-result-object v2

    const-string v3, "selectedValues"

    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v1

    const-string v2, "formData"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_2
    if-nez p1, :cond_3

    const-string p1, ""

    :cond_3
    const-string v1, "charts|"

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-direct {p0, p1, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;->browseCached(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/ar/music/app/data/remote/YtMusicClient;->extractShelves(Lorg/json/JSONObject;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public final getCollection(Ljava/lang/String;Z)Lcom/ar/music/app/data/remote/CollectionPage;
    .locals 10

    const-string v0, "browseId"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    sget-object v1, Lcom/ar/music/app/data/remote/YtMusicClient;->BROWSE_ID_RE:LN2/l;

    invoke-virtual {v1, p1}, LN2/l;->d(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_1

    if-eqz p2, :cond_0

    const-string p2, "VL"

    invoke-static {p1, p2}, LN2/o;->O0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :cond_0
    const-string p2, "collection|"

    invoke-static {p2, p1}, LB/j;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {v1, v0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "put(...)"

    invoke-static {v1, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0, p2, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;->browseCached(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object p2

    invoke-direct {p0, p2}, Lcom/ar/music/app/data/remote/YtMusicClient;->extractShelves(Lorg/json/JSONObject;)Ljava/util/List;

    move-result-object v0

    new-instance v1, Lcom/ar/music/app/data/remote/CollectionPage;

    invoke-direct {p0, p2}, Lcom/ar/music/app/data/remote/YtMusicClient;->headerInfo(Lorg/json/JSONObject;)Lcom/ar/music/app/data/remote/HeaderInfo;

    move-result-object p2

    invoke-direct {p0, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;->shelfTracks(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    invoke-direct {v1, p1, p2, v0, v2}, Lcom/ar/music/app/data/remote/CollectionPage;-><init>(Ljava/lang/String;Lcom/ar/music/app/data/remote/HeaderInfo;Ljava/util/List;Ljava/util/List;)V

    return-object v1

    :cond_1
    new-instance p1, Lcom/ar/music/app/data/remote/MusicException;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const-string v4, "not_found"

    const-string v5, "Invalid browse id."

    const/16 v8, 0xc

    const/4 v9, 0x0

    move-object v3, p1

    invoke-direct/range {v3 .. v9}, Lcom/ar/music/app/data/remote/MusicException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;ILE2/g;)V

    throw p1
.end method

.method public final getHome()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/Shelf;",
            ">;"
        }
    .end annotation

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    const-string v1, "browseId"

    const-string v2, "FEmusic_home"

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "put(...)"

    invoke-static {v1, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v1, "home"

    invoke-direct {p0, v1, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;->browseCached(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;->extractShelves(Lorg/json/JSONObject;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final getLatestSongs(I)Lcom/ar/music/app/data/remote/LatestResult;
    .locals 10

    const/4 v0, 0x1

    const/16 v1, 0x18

    invoke-static {p1, v0, v1}, LE1/b;->C(III)I

    move-result p1

    invoke-static {}, Ljava/time/Year;->now()Ljava/time/Year;

    move-result-object v0

    invoke-virtual {v0}, Ljava/time/Year;->getValue()I

    move-result v0

    const-string v1, "latest|"

    const-string v2, "|"

    invoke-static {v0, p1, v1, v2}, Lm0/a;->d(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->latestCache:Ljava/util/HashMap;

    monitor-enter v2

    :try_start_0
    iget-object v3, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->latestCache:Ljava/util/HashMap;

    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ar/music/app/data/remote/YtMusicClient$CacheEntry;

    if-eqz v3, :cond_0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-virtual {v3}, Lcom/ar/music/app/data/remote/YtMusicClient$CacheEntry;->getAt()J

    move-result-wide v6

    sub-long/2addr v4, v6

    const-wide/32 v6, 0x927c0

    cmp-long v4, v4, v6

    if-gez v4, :cond_0

    invoke-virtual {v3}, Lcom/ar/music/app/data/remote/YtMusicClient$CacheEntry;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ar/music/app/data/remote/LatestResult;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v2

    return-object p1

    :catchall_0
    move-exception p1

    goto/16 :goto_6

    :cond_0
    monitor-exit v2

    const-string v2, "latest songs "

    invoke-static {v0, v2}, LB/j;->g(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "new songs "

    invoke-static {v0, v3}, LB/j;->g(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "new music "

    invoke-static {v0, v4}, LB/j;->g(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v4

    filled-new-array {v2, v3, v4}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    new-instance v3, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v2, v4}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    add-int/lit8 v5, p1, 0x4

    :try_start_1
    invoke-virtual {p0, v4, v5}, Lcom/ar/music/app/data/remote/YtMusicClient;->searchSongs(Ljava/lang/String;I)Ljava/util/List;

    move-result-object v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v4

    invoke-static {v4}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v4

    :goto_1
    sget-object v5, Lr2/t;->d:Lr2/t;

    instance-of v6, v4, Lq2/k;

    if-eqz v6, :cond_1

    move-object v4, v5

    :cond_1
    check-cast v4, Ljava/util/List;

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    new-instance v4, Ljava/util/HashSet;

    invoke-direct {v4}, Ljava/util/HashSet;-><init>()V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-nez v6, :cond_3

    const/4 v5, 0x0

    goto :goto_3

    :cond_3
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    :cond_4
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_5

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/List;

    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v7

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/Integer;->compareTo(Ljava/lang/Object;)I

    move-result v8

    if-gez v8, :cond_4

    move-object v6, v7

    goto :goto_2

    :cond_5
    move-object v5, v6

    :goto_3
    const/4 v6, 0x0

    if-eqz v5, :cond_6

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    goto :goto_4

    :cond_6
    move v5, v6

    :goto_4
    if-ge v6, v5, :cond_c

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_7
    :goto_5
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_b

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/util/List;

    invoke-static {v6, v8}, Lr2/l;->J(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/ar/music/app/data/remote/RawTrack;

    if-nez v8, :cond_8

    goto :goto_5

    :cond_8
    invoke-virtual {v8}, Lcom/ar/music/app/data/remote/RawTrack;->getVideoId()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v9

    if-nez v9, :cond_9

    goto :goto_5

    :cond_9
    invoke-virtual {v8}, Lcom/ar/music/app/data/remote/RawTrack;->getVideoId()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v4, v9}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_7

    invoke-direct {p0, v8}, Lcom/ar/music/app/data/remote/YtMusicClient;->playableLength(Lcom/ar/music/app/data/remote/RawTrack;)Z

    move-result v9

    if-nez v9, :cond_a

    goto :goto_5

    :cond_a
    invoke-virtual {v8}, Lcom/ar/music/app/data/remote/RawTrack;->getVideoId()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v4, v9}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_b
    add-int/lit8 v6, v6, 0x1

    goto :goto_4

    :cond_c
    new-instance v3, Lcom/ar/music/app/data/remote/LatestResult;

    invoke-direct {p0, v2}, Lcom/ar/music/app/data/remote/YtMusicClient;->shuffle(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    invoke-direct {p0, v2, p1}, Lcom/ar/music/app/data/remote/YtMusicClient;->pickDiverse(Ljava/util/List;I)Ljava/util/List;

    move-result-object p1

    invoke-direct {v3, p1, v0}, Lcom/ar/music/app/data/remote/LatestResult;-><init>(Ljava/util/List;I)V

    iget-object p1, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->latestCache:Ljava/util/HashMap;

    monitor-enter p1

    :try_start_2
    iget-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->latestCache:Ljava/util/HashMap;

    new-instance v2, Lcom/ar/music/app/data/remote/YtMusicClient$CacheEntry;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-direct {v2, v4, v5, v3}, Lcom/ar/music/app/data/remote/YtMusicClient$CacheEntry;-><init>(JLjava/lang/Object;)V

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    monitor-exit p1

    return-object v3

    :catchall_2
    move-exception v0

    monitor-exit p1

    throw v0

    :goto_6
    monitor-exit v2

    throw p1
.end method

.method public final getNewReleases()Lq2/i;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lq2/i;"
        }
    .end annotation

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    const-string v1, "browseId"

    const-string v2, "FEmusic_new_releases_albums"

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    const-string v2, "put(...)"

    invoke-static {v2, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v3, "new-albums"

    invoke-direct {p0, v3, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;->browseCached(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object v0

    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    const-string v4, "FEmusic_new_releases_videos"

    invoke-virtual {v3, v1, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v1

    invoke-static {v2, v1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v2, "new-videos"

    invoke-direct {p0, v2, v1}, Lcom/ar/music/app/data/remote/YtMusicClient;->browseCached(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object v1

    invoke-direct {p0, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;->extractShelves(Lorg/json/JSONObject;)Ljava/util/List;

    move-result-object v0

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ar/music/app/data/remote/Shelf;

    invoke-virtual {v3}, Lcom/ar/music/app/data/remote/Shelf;->getItems()Ljava/util/List;

    move-result-object v3

    invoke-static {v3, v2}, Lr2/r;->B(Ljava/lang/Iterable;Ljava/util/AbstractCollection;)V

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, Lcom/ar/music/app/data/remote/ShelfItem$Card;

    if-eqz v4, :cond_1

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v0, v3}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ar/music/app/data/remote/ShelfItem$Card;

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/ShelfItem$Card;->getCard()Lcom/ar/music/app/data/remote/BrowseCard;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_4
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_5

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, Lcom/ar/music/app/data/remote/BrowseCard;

    invoke-virtual {v5}, Lcom/ar/music/app/data/remote/BrowseCard;->getKind()Ljava/lang/String;

    move-result-object v5

    const-string v6, "album"

    invoke-static {v5, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_5
    invoke-direct {p0, v1}, Lcom/ar/music/app/data/remote/YtMusicClient;->extractShelves(Lorg/json/JSONObject;)Ljava/util/List;

    move-result-object v1

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ar/music/app/data/remote/Shelf;

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/Shelf;->getItems()Ljava/util/List;

    move-result-object v4

    invoke-static {v4, v2}, Lr2/r;->B(Ljava/lang/Iterable;Ljava/util/AbstractCollection;)V

    goto :goto_4

    :cond_6
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_7
    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_8

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, Lcom/ar/music/app/data/remote/ShelfItem$Song;

    if-eqz v5, :cond_7

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_8
    new-instance v2, Ljava/util/ArrayList;

    invoke-static {v1, v3}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_9

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ar/music/app/data/remote/ShelfItem$Song;

    invoke-virtual {v3}, Lcom/ar/music/app/data/remote/ShelfItem$Song;->getTrack()Lcom/ar/music/app/data/remote/RawTrack;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_9
    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_a
    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_b

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, Lcom/ar/music/app/data/remote/BrowseCard;

    invoke-virtual {v5}, Lcom/ar/music/app/data/remote/BrowseCard;->getBrowseId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_a

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_b
    new-instance v0, Lq2/i;

    invoke-direct {v0, v3, v2}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v0
.end method

.method public final getRadioTracks(Ljava/lang/String;ILjava/util/Set;)Lcom/ar/music/app/data/remote/RadioResult;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/ar/music/app/data/remote/RadioResult;"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p3

    const-string v3, "moodId"

    invoke-static {v3, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v3, "exclude"

    invoke-static {v3, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v3, Lcom/ar/music/app/data/remote/YtMusicClient;->MOOD_CATEGORY_TITLES:Ljava/util/Map;

    invoke-interface {v3, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    :goto_0
    move-object v15, v0

    goto :goto_1

    :cond_0
    const-string v0, "normal"

    goto :goto_0

    :goto_1
    const/16 v0, 0x1e

    const/4 v14, 0x1

    move/from16 v3, p2

    invoke-static {v3, v14, v0}, LE1/b;->C(III)I

    move-result v13

    move-object v0, v2

    check-cast v0, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/ArrayList;

    const/16 v12, 0xa

    invoke-static {v0, v12}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-static {v3}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, "ytm-"

    invoke-static {v3, v4}, LN2/o;->O0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_2
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    if-lez v4, :cond_2

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_3
    invoke-static {v0}, Lr2/l;->b0(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v11

    sget-object v0, Lcom/ar/music/app/data/remote/YtMusicClient;->MOOD_CATEGORY_TITLES:Ljava/util/Map;

    invoke-interface {v0, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    sget-object v2, Lr2/t;->d:Lr2/t;

    if-nez v0, :cond_4

    move-object v0, v2

    :cond_4
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_6

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    :try_start_0
    invoke-direct {v1, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;->getCategoryPlaylists(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_5

    :catchall_0
    move-exception v0

    move-object v5, v0

    invoke-static {v5}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    :goto_5
    instance-of v5, v0, Lq2/k;

    if-eqz v5, :cond_5

    move-object v0, v2

    :cond_5
    check-cast v0, Ljava/util/Collection;

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    goto :goto_4

    :cond_6
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_8

    :try_start_1
    invoke-direct/range {p0 .. p0}, Lcom/ar/music/app/data/remote/YtMusicClient;->getChartPlaylists()Ljava/util/List;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_6

    :catchall_1
    move-exception v0

    move-object v4, v0

    invoke-static {v4}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    :goto_6
    instance-of v4, v0, Lq2/k;

    if-eqz v4, :cond_7

    move-object v0, v2

    :cond_7
    check-cast v0, Ljava/util/Collection;

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    :cond_8
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_9
    :goto_7
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_a

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;

    invoke-virtual {v6}, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->getBrowseId()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_9

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_a
    invoke-direct {v1, v4}, Lcom/ar/music/app/data/remote/YtMusicClient;->shufflePlaylists(Ljava/util/List;)Ljava/util/List;

    move-result-object v10

    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_b

    new-instance v0, Lcom/ar/music/app/data/remote/RadioResult;

    invoke-direct {v0, v15, v2}, Lcom/ar/music/app/data/remote/RadioResult;-><init>(Ljava/lang/String;Ljava/util/List;)V

    return-object v0

    :cond_b
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    new-instance v8, Ljava/util/HashSet;

    invoke-direct {v8}, Ljava/util/HashSet;-><init>()V

    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v0

    int-to-double v2, v13

    const-wide/high16 v4, 0x4020000000000000L    # 8.0

    div-double/2addr v2, v4

    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v2

    double-to-int v2, v2

    add-int/2addr v2, v14

    const/4 v3, 0x2

    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    const/4 v3, 0x6

    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    move-result v2

    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    move-result v7

    const/16 v16, 0x0

    move/from16 v0, v16

    move v2, v0

    :goto_8
    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v3

    if-ge v0, v3, :cond_16

    if-ge v2, v7, :cond_16

    add-int/lit8 v6, v0, 0x2

    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v3

    invoke-static {v6, v3}, Ljava/lang/Math;->min(II)I

    move-result v3

    invoke-interface {v10, v0, v3}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v0

    new-instance v5, Ljava/util/ArrayList;

    invoke-static {v0, v12}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v5, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_9
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_d

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;

    :try_start_2
    invoke-virtual {v0}, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->getBrowseId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0, v14}, Lcom/ar/music/app/data/remote/YtMusicClient;->getCollection(Ljava/lang/String;Z)Lcom/ar/music/app/data/remote/CollectionPage;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_a

    :catchall_2
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    :goto_a
    instance-of v4, v0, Lq2/k;

    if-eqz v4, :cond_c

    const/4 v0, 0x0

    :cond_c
    check-cast v0, Lcom/ar/music/app/data/remote/CollectionPage;

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_9

    :cond_d
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v0

    move/from16 v4, v16

    :goto_b
    if-ge v4, v0, :cond_13

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ar/music/app/data/remote/CollectionPage;

    if-nez v3, :cond_e

    move/from16 v29, v4

    move-object/from16 v21, v5

    move/from16 v22, v6

    move/from16 v23, v7

    move-object/from16 v24, v8

    move-object v3, v9

    move-object/from16 v25, v10

    move-object/from16 v19, v11

    move/from16 v31, v13

    move/from16 v20, v14

    goto/16 :goto_d

    :cond_e
    add-int/lit8 v17, v2, 0x1

    invoke-virtual {v3}, Lcom/ar/music/app/data/remote/CollectionPage;->getTracks()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v18

    :cond_f
    :goto_c
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_12

    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ar/music/app/data/remote/RawTrack;

    invoke-virtual {v2}, Lcom/ar/music/app/data/remote/RawTrack;->getVideoId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_10

    goto :goto_c

    :cond_10
    invoke-virtual {v2}, Lcom/ar/music/app/data/remote/RawTrack;->getVideoId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v8, v3}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_f

    invoke-virtual {v2}, Lcom/ar/music/app/data/remote/RawTrack;->getVideoId()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v11, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_f

    invoke-direct {v1, v2}, Lcom/ar/music/app/data/remote/YtMusicClient;->playableLength(Lcom/ar/music/app/data/remote/RawTrack;)Z

    move-result v3

    if-nez v3, :cond_11

    goto :goto_c

    :cond_11
    invoke-virtual {v2}, Lcom/ar/music/app/data/remote/RawTrack;->getVideoId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v8, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/4 v3, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x1ff

    const/16 v28, 0x0

    move/from16 v29, v4

    move-object/from16 v4, v21

    move-object/from16 v21, v5

    move-object/from16 v5, v22

    move/from16 v22, v6

    move-object/from16 v6, v23

    move/from16 v23, v7

    move-object/from16 v7, v24

    move-object/from16 v24, v8

    move/from16 v8, v25

    move-object/from16 v30, v9

    move-object/from16 v9, v26

    move-object/from16 v25, v10

    move-object/from16 v10, v19

    move-object/from16 v19, v11

    move/from16 v11, v20

    move-object v12, v15

    move/from16 v31, v13

    move/from16 v13, v27

    move/from16 v20, v14

    move-object/from16 v14, v28

    invoke-static/range {v2 .. v14}, Lcom/ar/music/app/data/remote/RawTrack;->copy$default(Lcom/ar/music/app/data/remote/RawTrack;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)Lcom/ar/music/app/data/remote/RawTrack;

    move-result-object v2

    move-object/from16 v3, v30

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object v9, v3

    move-object/from16 v11, v19

    move/from16 v14, v20

    move-object/from16 v5, v21

    move/from16 v6, v22

    move/from16 v7, v23

    move-object/from16 v8, v24

    move-object/from16 v10, v25

    move/from16 v4, v29

    move/from16 v13, v31

    const/16 v12, 0xa

    goto/16 :goto_c

    :cond_12
    move/from16 v29, v4

    move-object/from16 v21, v5

    move/from16 v22, v6

    move/from16 v23, v7

    move-object/from16 v24, v8

    move-object v3, v9

    move-object/from16 v25, v10

    move-object/from16 v19, v11

    move/from16 v31, v13

    move/from16 v20, v14

    move/from16 v2, v17

    :goto_d
    add-int/lit8 v4, v29, 0x1

    move-object v9, v3

    move-object/from16 v11, v19

    move/from16 v14, v20

    move-object/from16 v5, v21

    move/from16 v6, v22

    move/from16 v7, v23

    move-object/from16 v8, v24

    move-object/from16 v10, v25

    move/from16 v13, v31

    const/16 v12, 0xa

    goto/16 :goto_b

    :cond_13
    move/from16 v22, v6

    move/from16 v23, v7

    move-object/from16 v24, v8

    move-object v3, v9

    move-object/from16 v25, v10

    move-object/from16 v19, v11

    move/from16 v31, v13

    move/from16 v20, v14

    new-instance v0, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v3, v4}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v0, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_e
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_14

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/ar/music/app/data/remote/RawTrack;

    invoke-direct {v1, v6}, Lcom/ar/music/app/data/remote/YtMusicClient;->primaryArtistKey(Lcom/ar/music/app/data/remote/RawTrack;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_e

    :cond_14
    invoke-static {v0}, Lr2/l;->b0(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->size()I

    move-result v0

    move/from16 v5, v31

    mul-int/lit8 v13, v5, 0x2

    if-lt v0, v13, :cond_15

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-ge v0, v13, :cond_17

    :cond_15
    move-object v9, v3

    move v12, v4

    move v13, v5

    move-object/from16 v11, v19

    move/from16 v14, v20

    move/from16 v0, v22

    move/from16 v7, v23

    move-object/from16 v8, v24

    move-object/from16 v10, v25

    goto/16 :goto_8

    :cond_16
    move-object v3, v9

    move v5, v13

    :cond_17
    new-instance v0, Lcom/ar/music/app/data/remote/RadioResult;

    invoke-direct {v1, v3}, Lcom/ar/music/app/data/remote/YtMusicClient;->shuffle(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    invoke-direct {v1, v2, v5}, Lcom/ar/music/app/data/remote/YtMusicClient;->pickDiverse(Ljava/util/List;I)Ljava/util/List;

    move-result-object v2

    invoke-direct {v0, v15, v2}, Lcom/ar/music/app/data/remote/RadioResult;-><init>(Ljava/lang/String;Ljava/util/List;)V

    return-object v0
.end method

.method public final getRecommendations(Ljava/util/List;Ljava/util/List;Ljava/util/List;I)Ljava/util/List;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;I)",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/RawTrack;",
            ">;"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p3

    const-string v3, "moods"

    invoke-static {v3, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v3, "artists"

    move-object/from16 v4, p2

    invoke-static {v3, v4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v3, "exclude"

    invoke-static {v3, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v3, 0x1

    const/16 v5, 0x1e

    move/from16 v6, p4

    invoke-static {v6, v3, v5}, LE1/b;->C(III)I

    move-result v3

    new-instance v5, Ljava/util/ArrayList;

    const/16 v6, 0xa

    invoke-static {v2, v6}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface/range {p3 .. p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-static {v7}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v7

    const-string v8, "ytm-"

    invoke-static {v7, v8}, LN2/o;->O0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_1
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_2

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, Ljava/lang/String;

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v8

    if-lez v8, :cond_1

    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    invoke-static {v2}, Lr2/l;->b0(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v2

    new-instance v5, Ljava/util/ArrayList;

    invoke-static {v0, v6}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface/range {p1 .. p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    const-string v8, "toLowerCase(...)"

    if-eqz v7, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-static {v7}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v7

    sget-object v9, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v7, v9}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v8, v7}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_4
    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_5

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v9, v7

    check-cast v9, Ljava/lang/String;

    sget-object v10, Lcom/ar/music/app/data/remote/YtMusicClient;->MOOD_CATEGORY_TITLES:Ljava/util/Map;

    invoke-interface {v10, v9}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_4

    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_5
    invoke-static {v0}, Lr2/l;->E(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    const/4 v5, 0x2

    invoke-static {v0, v5}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v0

    invoke-static/range {p2 .. p2}, Lr2/l;->E(Ljava/util/List;)Ljava/util/List;

    move-result-object v4

    new-instance v7, Ljava/util/ArrayList;

    invoke-static {v4, v6}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v9

    invoke-direct {v7, v9}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_6

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    invoke-static {v9}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_6
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_7
    :goto_5
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_8

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    move-object v10, v9

    check-cast v10, Ljava/lang/String;

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v10

    if-lez v10, :cond_7

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_8
    invoke-static {v4, v5}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v4

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v7

    const/4 v9, 0x0

    if-nez v7, :cond_9

    int-to-double v10, v3

    const-wide v12, 0x3fe70a3d70a3d70aL    # 0.72

    mul-double/2addr v10, v12

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v7

    int-to-double v12, v7

    div-double/2addr v10, v12

    invoke-static {v10, v11}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v10

    double-to-int v7, v10

    const/4 v10, 0x5

    invoke-static {v10, v7}, Ljava/lang/Math;->max(II)I

    move-result v7

    goto :goto_6

    :cond_9
    move v7, v9

    :goto_6
    new-instance v10, Ljava/util/ArrayList;

    invoke-static {v0, v6}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v11

    invoke-direct {v10, v11}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :goto_7
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    sget-object v12, Lr2/t;->d:Lr2/t;

    if-eqz v0, :cond_b

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    add-int/lit8 v13, v7, 0x2

    :try_start_0
    invoke-virtual {v1, v0, v13, v2}, Lcom/ar/music/app/data/remote/YtMusicClient;->getRadioTracks(Ljava/lang/String;ILjava/util/Set;)Lcom/ar/music/app/data/remote/RadioResult;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ar/music/app/data/remote/RadioResult;->getTracks()Ljava/util/List;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_8

    :catchall_0
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    :goto_8
    instance-of v13, v0, Lq2/k;

    if-eqz v13, :cond_a

    goto :goto_9

    :cond_a
    move-object v12, v0

    :goto_9
    check-cast v12, Ljava/util/List;

    invoke-virtual {v10, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_b
    new-instance v7, Ljava/util/ArrayList;

    invoke-static {v4, v6}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v7, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_a
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_12

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    :try_start_1
    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v0, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v8, v6}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " songs"

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/16 v11, 0x8

    invoke-virtual {v1, v0, v11}, Lcom/ar/music/app/data/remote/YtMusicClient;->searchSongs(Ljava/lang/String;I)Ljava/util/List;

    move-result-object v0

    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_10

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    move-object v14, v13

    check-cast v14, Lcom/ar/music/app/data/remote/RawTrack;

    invoke-virtual {v14}, Lcom/ar/music/app/data/remote/RawTrack;->getArtistLine()Ljava/lang/String;

    move-result-object v15

    sget-object v5, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v15, v5}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v8, v5}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v5, v6, v9}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_f

    invoke-virtual {v14}, Lcom/ar/music/app/data/remote/RawTrack;->getArtists()Ljava/util/List;

    move-result-object v5

    if-eqz v5, :cond_c

    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v14

    if-eqz v14, :cond_c

    goto :goto_c

    :catchall_1
    move-exception v0

    goto :goto_e

    :cond_c
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_d
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_e

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/String;

    sget-object v15, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v14, v15}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v14

    invoke-static {v8, v14}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v14, v6, v9}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v14

    if-eqz v14, :cond_d

    goto :goto_d

    :cond_e
    :goto_c
    const/4 v5, 0x2

    goto :goto_b

    :cond_f
    :goto_d
    invoke-virtual {v11, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_c

    :goto_e
    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v11

    :cond_10
    instance-of v0, v11, Lq2/k;

    if-eqz v0, :cond_11

    move-object v11, v12

    :cond_11
    check-cast v11, Ljava/util/List;

    invoke-virtual {v7, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/4 v5, 0x2

    goto/16 :goto_a

    :cond_12
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v10}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    const/4 v6, 0x0

    if-nez v5, :cond_13

    move-object v5, v6

    goto :goto_10

    :cond_13
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    :cond_14
    :goto_f
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_15

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/util/List;

    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v8

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/lang/Integer;->compareTo(Ljava/lang/Object;)I

    move-result v11

    if-gez v11, :cond_14

    move-object v5, v8

    goto :goto_f

    :cond_15
    :goto_10
    if-eqz v5, :cond_16

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v4

    goto :goto_11

    :cond_16
    move v4, v9

    :goto_11
    move v5, v9

    :goto_12
    if-ge v5, v4, :cond_19

    invoke-virtual {v10}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_17
    :goto_13
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_18

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/util/List;

    invoke-static {v5, v11}, Lr2/l;->J(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lcom/ar/music/app/data/remote/RawTrack;

    if-eqz v11, :cond_17

    invoke-virtual {v0, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_13

    :cond_18
    add-int/lit8 v5, v5, 0x1

    goto :goto_12

    :cond_19
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-nez v8, :cond_1a

    goto :goto_15

    :cond_1a
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    :cond_1b
    :goto_14
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_1c

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/util/List;

    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v8

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v6, v8}, Ljava/lang/Integer;->compareTo(Ljava/lang/Object;)I

    move-result v10

    if-gez v10, :cond_1b

    move-object v6, v8

    goto :goto_14

    :cond_1c
    :goto_15
    if-eqz v6, :cond_1d

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v5

    goto :goto_16

    :cond_1d
    move v5, v9

    :goto_16
    move v6, v9

    :goto_17
    if-ge v6, v5, :cond_20

    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_1e
    :goto_18
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_1f

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/util/List;

    invoke-static {v6, v10}, Lr2/l;->J(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/ar/music/app/data/remote/RawTrack;

    if-eqz v10, :cond_1e

    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_18

    :cond_1f
    add-int/lit8 v6, v6, 0x1

    goto :goto_17

    :cond_20
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    move v6, v9

    move v7, v6

    :cond_21
    :goto_19
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v8

    if-lt v6, v8, :cond_27

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v8

    if-ge v7, v8, :cond_22

    goto :goto_1b

    :cond_22
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_23
    :goto_1a
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_26

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, Lcom/ar/music/app/data/remote/RawTrack;

    invoke-virtual {v7}, Lcom/ar/music/app/data/remote/RawTrack;->getVideoId()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v8

    if-nez v8, :cond_24

    goto :goto_1a

    :cond_24
    invoke-virtual {v7}, Lcom/ar/music/app/data/remote/RawTrack;->getVideoId()Ljava/lang/String;

    move-result-object v8

    invoke-interface {v2, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_23

    invoke-virtual {v7}, Lcom/ar/music/app/data/remote/RawTrack;->getVideoId()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v0, v8}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_23

    invoke-direct {v1, v7}, Lcom/ar/music/app/data/remote/YtMusicClient;->playableLength(Lcom/ar/music/app/data/remote/RawTrack;)Z

    move-result v7

    if-nez v7, :cond_25

    goto :goto_1a

    :cond_25
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1a

    :cond_26
    invoke-direct {v1, v4, v3}, Lcom/ar/music/app/data/remote/YtMusicClient;->pickDiverse(Ljava/util/List;I)Ljava/util/List;

    move-result-object v0

    return-object v0

    :cond_27
    :goto_1b
    move v10, v9

    const/4 v8, 0x2

    :goto_1c
    if-ge v10, v8, :cond_28

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v11

    if-ge v6, v11, :cond_28

    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    invoke-virtual {v5, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v6, v6, 0x1

    add-int/lit8 v10, v10, 0x1

    goto :goto_1c

    :cond_28
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v10

    if-ge v7, v10, :cond_21

    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v10

    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v7, v7, 0x1

    goto :goto_19
.end method

.method public final getTrendingSongs(I)Lcom/ar/music/app/data/remote/TrendingResult;
    .locals 9

    const/4 v0, 0x1

    const/16 v1, 0x18

    invoke-static {p1, v0, v1}, LE1/b;->C(III)I

    move-result v4

    const-string p1, "trending|"

    invoke-static {v4, p1}, LB/j;->g(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v1, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->trendingCache:Ljava/util/HashMap;

    monitor-enter v1

    :try_start_0
    iget-object v2, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->trendingCache:Ljava/util/HashMap;

    invoke-virtual {v2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ar/music/app/data/remote/YtMusicClient$CacheEntry;

    if-eqz v2, :cond_0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    invoke-virtual {v2}, Lcom/ar/music/app/data/remote/YtMusicClient$CacheEntry;->getAt()J

    move-result-wide v7

    sub-long/2addr v5, v7

    const-wide/32 v7, 0x493e0

    cmp-long v3, v5, v7

    if-gez v3, :cond_0

    invoke-virtual {v2}, Lcom/ar/music/app/data/remote/YtMusicClient$CacheEntry;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ar/music/app/data/remote/TrendingResult;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    return-object p1

    :catchall_0
    move-exception p1

    goto/16 :goto_3

    :cond_0
    monitor-exit v1

    :try_start_1
    invoke-direct {p0}, Lcom/ar/music/app/data/remote/YtMusicClient;->getChartPlaylists()Ljava/util/List;

    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception v1

    invoke-static {v1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v1

    :goto_0
    sget-object v2, Lr2/t;->d:Lr2/t;

    instance-of v3, v1, Lq2/k;

    if-eqz v3, :cond_1

    move-object v1, v2

    :cond_1
    check-cast v1, Ljava/util/List;

    const/4 v2, 0x3

    invoke-static {v1, v2}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :catch_0
    :cond_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_8

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;

    :try_start_2
    invoke-virtual {v2}, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->getBrowseId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;->getCollection(Ljava/lang/String;Z)Lcom/ar/music/app/data/remote/CollectionPage;

    move-result-object v3

    new-instance v5, Ljava/util/HashSet;

    invoke-direct {v5}, Ljava/util/HashSet;-><init>()V

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v3}, Lcom/ar/music/app/data/remote/CollectionPage;->getTracks()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_3
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_6

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/ar/music/app/data/remote/RawTrack;

    invoke-virtual {v7}, Lcom/ar/music/app/data/remote/RawTrack;->getVideoId()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v8

    if-nez v8, :cond_4

    goto :goto_1

    :cond_4
    invoke-virtual {v7}, Lcom/ar/music/app/data/remote/RawTrack;->getVideoId()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_3

    invoke-direct {p0, v7}, Lcom/ar/music/app/data/remote/YtMusicClient;->playableLength(Lcom/ar/music/app/data/remote/RawTrack;)Z

    move-result v8

    if-nez v8, :cond_5

    goto :goto_1

    :cond_5
    invoke-virtual {v7}, Lcom/ar/music/app/data/remote/RawTrack;->getVideoId()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v7

    if-lt v7, v4, :cond_3

    :cond_6
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_2

    invoke-virtual {v2}, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->getTitle()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_7

    const-string v2, "Popular right now"

    :cond_7
    new-instance v3, Lcom/ar/music/app/data/remote/TrendingResult;

    invoke-direct {v3, v2, v6}, Lcom/ar/music/app/data/remote/TrendingResult;-><init>(Ljava/lang/String;Ljava/util/List;)V

    iget-object v2, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->trendingCache:Ljava/util/HashMap;

    monitor-enter v2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    :try_start_3
    iget-object v5, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->trendingCache:Ljava/util/HashMap;

    new-instance v6, Lcom/ar/music/app/data/remote/YtMusicClient$CacheEntry;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    invoke-direct {v6, v7, v8, v3}, Lcom/ar/music/app/data/remote/YtMusicClient$CacheEntry;-><init>(JLjava/lang/Object;)V

    invoke-interface {v5, p1, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :try_start_4
    monitor-exit v2

    return-object v3

    :catchall_2
    move-exception v3

    monitor-exit v2

    throw v3
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    :cond_8
    :try_start_5
    const-string v3, "normal"

    const/4 v7, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x4

    move-object v2, p0

    invoke-static/range {v2 .. v7}, Lcom/ar/music/app/data/remote/YtMusicClient;->getRadioTracks$default(Lcom/ar/music/app/data/remote/YtMusicClient;Ljava/lang/String;ILjava/util/Set;ILjava/lang/Object;)Lcom/ar/music/app/data/remote/RadioResult;

    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    goto :goto_2

    :catchall_3
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    :goto_2
    instance-of v1, v0, Lq2/k;

    const/4 v2, 0x0

    if-eqz v1, :cond_9

    move-object v0, v2

    :cond_9
    check-cast v0, Lcom/ar/music/app/data/remote/RadioResult;

    if-eqz v0, :cond_a

    invoke-virtual {v0}, Lcom/ar/music/app/data/remote/RadioResult;->getTracks()Ljava/util/List;

    move-result-object v2

    :cond_a
    if-nez v2, :cond_b

    sget-object v2, Lr2/t;->d:Lr2/t;

    :cond_b
    new-instance v0, Lcom/ar/music/app/data/remote/TrendingResult;

    const-string v1, "Popular right now"

    invoke-direct {v0, v1, v2}, Lcom/ar/music/app/data/remote/TrendingResult;-><init>(Ljava/lang/String;Ljava/util/List;)V

    iget-object v1, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->trendingCache:Ljava/util/HashMap;

    monitor-enter v1

    :try_start_6
    iget-object v2, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->trendingCache:Ljava/util/HashMap;

    new-instance v3, Lcom/ar/music/app/data/remote/YtMusicClient$CacheEntry;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-direct {v3, v4, v5, v0}, Lcom/ar/music/app/data/remote/YtMusicClient$CacheEntry;-><init>(JLjava/lang/Object;)V

    invoke-interface {v2, p1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    monitor-exit v1

    return-object v0

    :catchall_4
    move-exception p1

    monitor-exit v1

    throw p1

    :goto_3
    monitor-exit v1

    throw p1
.end method

.method public final ping()Z
    .locals 1

    invoke-direct {p0}, Lcom/ar/music/app/data/remote/YtMusicClient;->loadConfig()Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    iput-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient;->config:Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;

    const/4 v0, 0x1

    return v0
.end method

.method public final searchSongs(Ljava/lang/String;I)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I)",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/RawTrack;",
            ">;"
        }
    .end annotation

    const-string v0, "query"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    const/16 v1, 0xa0

    invoke-static {v1, p1}, LN2/o;->a1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_0

    sget-object p1, Lr2/t;->d:Lr2/t;

    return-object p1

    :cond_0
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {v1, v0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p1, "params"

    const-string v0, "EgWKAQIIAWoKEAkQBRAKEAMQBA%3D%3D"

    invoke-virtual {v1, p1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p1, "search"

    invoke-direct {p0, p1, v1}, Lcom/ar/music/app/data/remote/YtMusicClient;->call(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object p1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    new-instance v1, LV1/g2;

    const/4 v2, 0x4

    invoke-direct {v1, v2, v0}, LV1/g2;-><init>(ILjava/util/ArrayList;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x2

    invoke-static {p1, v3, v1, v4, v2}, Lcom/ar/music/app/data/remote/JsonExtKt;->walk$default(Ljava/lang/Object;ILD2/c;ILjava/lang/Object;)V

    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    const/4 v2, 0x1

    const/16 v3, 0x28

    invoke-static {p2, v2, v3}, LE1/b;->C(III)I

    move-result p2

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lorg/json/JSONObject;

    invoke-direct {p0, v2}, Lcom/ar/music/app/data/remote/YtMusicClient;->normalizeItem(Lorg/json/JSONObject;)Lcom/ar/music/app/data/remote/RawTrack;

    move-result-object v2

    if-nez v2, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {v2}, Lcom/ar/music/app/data/remote/RawTrack;->getVideoId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-lt v2, p2, :cond_1

    :cond_3
    return-object v1
.end method

.method public final searchSuggestions(Ljava/lang/String;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    const-string v0, "input"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    const/16 v1, 0x78

    invoke-static {v1, p1}, LN2/o;->a1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_0

    sget-object p1, Lr2/t;->d:Lr2/t;

    return-object p1

    :cond_0
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {v1, v0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p1, "music/get_search_suggestions"

    invoke-direct {p0, p1, v1}, Lcom/ar/music/app/data/remote/YtMusicClient;->call(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object p1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    new-instance v1, LR2/c;

    const/16 v2, 0xb

    invoke-direct {v1, p0, v0, v2}, LR2/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x2

    invoke-static {p1, v3, v1, v4, v2}, Lcom/ar/music/app/data/remote/JsonExtKt;->walk$default(Ljava/lang/Object;ILD2/c;ILjava/lang/Object;)V

    const/16 p1, 0x8

    invoke-static {v0, p1}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method
