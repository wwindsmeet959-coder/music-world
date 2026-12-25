.class public final Lcom/ar/music/app/data/remote/LrcLibClient;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;,
        Lcom/ar/music/app/data/remote/LrcLibClient$Companion;,
        Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;,
        Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;,
        Lcom/ar/music/app/data/remote/LrcLibClient$Want;
    }
.end annotation


# static fields
.field public static final $stable:I

.field private static final BRACKET_ROUND_RE:LN2/l;

.field private static final BRACKET_SQUARE_RE:LN2/l;

.field private static final COMBINING_RE:LN2/l;

.field public static final Companion:Lcom/ar/music/app/data/remote/LrcLibClient$Companion;

.field private static final DASH_SUFFIX_RE:LN2/l;

.field private static final LINE_BREAK:LN2/l;

.field private static final LINE_TS:LN2/l;

.field private static final META_TAG:LN2/l;

.field private static final MIN_INTERVAL_MS:J = 0xfaL

.field private static final MISS_TTL_MS:J = 0x1b7740L

.field private static final NON_WORD_RE:LN2/l;

.field private static final OFFSET_TAG:LN2/l;

.field private static final SYNCED_TTL_MS:J = 0x1499700L

.field private static final TRAILING_WS_RE:LN2/l;

.field private static final WHITESPACE_RE:LN2/l;

.field private static final WORD_TS:LN2/l;


# instance fields
.field private final base:Ljava/lang/String;

.field private volatile blockedUntil:J

.field private final cache:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;",
            ">;"
        }
    .end annotation
.end field

.field private final client:Lh3/s;

.field private final gate:LY2/a;

.field private lastAsked:J

.field private refusals:I

.field private final userAgent:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/ar/music/app/data/remote/LrcLibClient$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ar/music/app/data/remote/LrcLibClient$Companion;-><init>(LE2/g;)V

    sput-object v0, Lcom/ar/music/app/data/remote/LrcLibClient;->Companion:Lcom/ar/music/app/data/remote/LrcLibClient$Companion;

    const/16 v0, 0x8

    sput v0, Lcom/ar/music/app/data/remote/LrcLibClient;->$stable:I

    new-instance v0, LN2/l;

    const-string v1, "\\r?\\n"

    invoke-direct {v0, v1}, LN2/l;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/ar/music/app/data/remote/LrcLibClient;->LINE_BREAK:LN2/l;

    new-instance v0, LN2/l;

    const-string v1, "\\[(\\d{1,3}):(\\d{2})(?:[.:](\\d{1,3}))?\\]"

    invoke-direct {v0, v1}, LN2/l;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/ar/music/app/data/remote/LrcLibClient;->LINE_TS:LN2/l;

    new-instance v0, LN2/l;

    const-string v1, "<(\\d{1,3}):(\\d{2})(?:[.:](\\d{1,3}))?>"

    invoke-direct {v0, v1}, LN2/l;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/ar/music/app/data/remote/LrcLibClient;->WORD_TS:LN2/l;

    new-instance v0, LN2/l;

    const-string v1, "^\\[(ti|ar|al|au|by|offset|length|re|ve|tool|encoding|language|#):"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LN2/l;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/ar/music/app/data/remote/LrcLibClient;->META_TAG:LN2/l;

    new-instance v0, LN2/l;

    const-string v1, "^\\[offset:\\s*([+-]?\\d+)\\s*\\]$"

    invoke-direct {v0, v1, v2}, LN2/l;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/ar/music/app/data/remote/LrcLibClient;->OFFSET_TAG:LN2/l;

    new-instance v0, LN2/l;

    const-string v1, "[\\u0300-\\u036f]"

    invoke-direct {v0, v1}, LN2/l;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/ar/music/app/data/remote/LrcLibClient;->COMBINING_RE:LN2/l;

    new-instance v0, LN2/l;

    const-string v1, "\\((?:from|feat\\.?|ft\\.?|with|remaster(?:ed)?|live|version|edit|music video)[^)]*\\)"

    invoke-direct {v0, v1, v2}, LN2/l;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/ar/music/app/data/remote/LrcLibClient;->BRACKET_ROUND_RE:LN2/l;

    new-instance v0, LN2/l;

    const-string v1, "\\[[^\\]]*\\]"

    invoke-direct {v0, v1}, LN2/l;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/ar/music/app/data/remote/LrcLibClient;->BRACKET_SQUARE_RE:LN2/l;

    new-instance v0, LN2/l;

    const-string v1, "\\s+-\\s+.*$"

    invoke-direct {v0, v1}, LN2/l;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/ar/music/app/data/remote/LrcLibClient;->DASH_SUFFIX_RE:LN2/l;

    new-instance v0, LN2/l;

    const-string v1, "[^a-z0-9\\u3040-\\u30ff\\u4e00-\\u9fff\\uac00-\\ud7af]+"

    invoke-direct {v0, v1}, LN2/l;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/ar/music/app/data/remote/LrcLibClient;->NON_WORD_RE:LN2/l;

    new-instance v0, LN2/l;

    const-string v1, "\\s+"

    invoke-direct {v0, v1}, LN2/l;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/ar/music/app/data/remote/LrcLibClient;->WHITESPACE_RE:LN2/l;

    new-instance v0, LN2/l;

    const-string v1, "\\s+$"

    invoke-direct {v0, v1}, LN2/l;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/ar/music/app/data/remote/LrcLibClient;->TRAILING_WS_RE:LN2/l;

    return-void
.end method

.method public constructor <init>(Lh3/s;)V
    .locals 1

    const-string v0, "client"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/data/remote/LrcLibClient;->client:Lh3/s;

    const-string p1, "https://lrclib.net"

    iput-object p1, p0, Lcom/ar/music/app/data/remote/LrcLibClient;->base:Ljava/lang/String;

    const-string p1, "AR-MUSIC/1.0 (Android music app; lyrics via LRCLIB)"

    iput-object p1, p0, Lcom/ar/music/app/data/remote/LrcLibClient;->userAgent:Ljava/lang/String;

    invoke-static {}, LY2/d;->a()LY2/c;

    move-result-object p1

    iput-object p1, p0, Lcom/ar/music/app/data/remote/LrcLibClient;->gate:LY2/a;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/data/remote/LrcLibClient;->cache:Ljava/util/HashMap;

    return-void
.end method

.method public static final synthetic access$lrclibGet(Lcom/ar/music/app/data/remote/LrcLibClient;Ljava/lang/String;Ljava/util/Map;Lu2/d;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lcom/ar/music/app/data/remote/LrcLibClient;->lrclibGet(Ljava/lang/String;Ljava/util/Map;Lu2/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final artistMatch(Ljava/lang/String;Ljava/lang/String;)D
    .locals 8

    invoke-direct {p0, p1}, Lcom/ar/music/app/data/remote/LrcLibClient;->normText(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p2}, Lcom/ar/music/app/data/remote/LrcLibClient;->normText(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    const-wide/16 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_1

    :goto_0
    return-wide v1

    :cond_1
    sget-object v0, Lcom/ar/music/app/data/remote/LrcLibClient;->WHITESPACE_RE:LN2/l;

    invoke-virtual {v0, p1}, LN2/l;->f(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    const/4 v5, 0x1

    if-eqz v4, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v6, v4

    check-cast v6, Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-le v6, v5, :cond_2

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    sget-object v0, Lcom/ar/music/app/data/remote/LrcLibClient;->WHITESPACE_RE:LN2/l;

    invoke-virtual {v0, p2}, LN2/l;->f(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_4
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, Ljava/lang/String;

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v7

    if-le v7, v5, :cond_4

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_5
    invoke-static {v4}, Lr2/l;->b0(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v0

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_6

    return-wide v1

    :cond_6
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/4 v2, 0x0

    move v4, v2

    :cond_7
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_8

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-interface {v0, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7

    add-int/lit8 v4, v4, 0x1

    goto :goto_3

    :cond_8
    invoke-static {p2, p1, v2}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-nez v1, :cond_a

    invoke-static {p1, p2, v2}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-eqz p1, :cond_9

    goto :goto_4

    :cond_9
    int-to-double p1, v4

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v1

    invoke-interface {v0}, Ljava/util/Set;->size()I

    move-result v0

    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    invoke-static {v5, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    int-to-double v0, v0

    div-double/2addr p1, v0

    return-wide p1

    :cond_a
    :goto_4
    const-wide/high16 p1, 0x3ff0000000000000L    # 1.0

    return-wide p1
.end method

.method private final buildDoc(Lorg/json/JSONObject;)Lorg/json/JSONObject;
    .locals 23

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    const-string v3, "name"

    const-string v4, "LRCLIB"

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v2

    const-string v3, "url"

    const-string v4, "https://lrclib.net"

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v2

    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    const-string v4, "trackName"

    invoke-static {v1, v4}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "title"

    invoke-virtual {v3, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v4, "artistName"

    invoke-static {v1, v4}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "artist"

    invoke-virtual {v3, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v4, "albumName"

    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5

    if-eqz v5, :cond_1

    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5

    sget-object v6, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    if-ne v5, v6, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v1, v4}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    goto :goto_1

    :cond_1
    :goto_0
    sget-object v4, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    :goto_1
    const-string v5, "album"

    invoke-virtual {v3, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v4, "duration"

    invoke-direct {v0, v1, v4}, Lcom/ar/music/app/data/remote/LrcLibClient;->numberOrZero(Lorg/json/JSONObject;Ljava/lang/String;)D

    move-result-wide v4

    const-string v6, "durationSec"

    invoke-virtual {v3, v6, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    const-string v4, "instrumental"

    const/4 v5, 0x0

    invoke-virtual {v1, v4, v5}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v6

    const-string v7, "matched"

    const-string v8, "plain"

    const-string v9, "lines"

    const-string v10, "hasWordSync"

    const-string v11, "synced"

    const-string v12, "attribution"

    const-string v13, "lrclib"

    const-string v14, "provider"

    const-string v15, "found"

    const-string v5, "id"

    const/4 v0, 0x1

    if-eqz v6, :cond_3

    new-instance v6, Lorg/json/JSONObject;

    invoke-direct {v6}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {v6, v15, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    invoke-virtual {v6, v14, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v6, v12, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_2

    sget-object v1, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    :cond_2
    invoke-virtual {v6, v5, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const/4 v1, 0x0

    invoke-virtual {v6, v11, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    invoke-virtual {v6, v4, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    invoke-virtual {v6, v10, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    new-instance v0, Lorg/json/JSONArray;

    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    invoke-virtual {v6, v9, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    new-instance v0, Lorg/json/JSONArray;

    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    invoke-virtual {v6, v8, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v6, v7, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    return-object v6

    :cond_3
    const-string v6, "syncedLyrics"

    invoke-static {v1, v6}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v16, v3

    move-object/from16 v3, p0

    invoke-virtual {v3, v0}, Lcom/ar/music/app/data/remote/LrcLibClient;->parseLrc$app_release(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v17

    if-nez v17, :cond_4

    const/16 v17, 0x1

    goto :goto_2

    :cond_4
    const/16 v17, 0x0

    :goto_2
    const/16 v18, 0x0

    move-object/from16 v19, v0

    if-nez v17, :cond_e

    const-string v0, "lyricsfile"

    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v20, v7

    if-eqz v0, :cond_d

    sget-object v7, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    if-eq v0, v7, :cond_d

    :try_start_0
    instance-of v7, v0, Lorg/json/JSONObject;

    if-eqz v7, :cond_5

    check-cast v0, Lorg/json/JSONObject;

    move-object/from16 v21, v8

    move-object/from16 v22, v9

    goto :goto_4

    :catch_0
    move-object/from16 v21, v8

    :catch_1
    move-object/from16 v22, v9

    :catch_2
    move-object/from16 v0, v19

    goto/16 :goto_7

    :cond_5
    instance-of v7, v0, Ljava/lang/String;

    if-eqz v7, :cond_7

    move-object v7, v0

    check-cast v7, Ljava/lang/String;

    invoke-static {v7}, LN2/o;->c1(Ljava/lang/String;)Ljava/lang/CharSequence;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v7
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    move-object/from16 v21, v8

    :try_start_1
    const-string v8, "{"
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    move-object/from16 v22, v9

    const/4 v9, 0x0

    :try_start_2
    invoke-static {v7, v9, v8}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_6

    new-instance v7, Lorg/json/JSONObject;

    check-cast v0, Ljava/lang/String;

    invoke-direct {v7, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    move-object v0, v7

    goto :goto_4

    :cond_6
    :goto_3
    move-object/from16 v0, v18

    goto :goto_4

    :cond_7
    move-object/from16 v21, v8

    move-object/from16 v22, v9

    goto :goto_3

    :goto_4
    if-eqz v0, :cond_8

    invoke-virtual {v0, v6}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v6

    if-nez v6, :cond_b

    :cond_8
    if-eqz v0, :cond_9

    const-string v6, "lrc"

    invoke-virtual {v0, v6}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v6

    goto :goto_5

    :cond_9
    move-object/from16 v6, v18

    :goto_5
    if-nez v6, :cond_b

    if-eqz v0, :cond_a

    const-string v6, "lyrics"

    invoke-virtual {v0, v6}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v6

    goto :goto_6

    :cond_a
    move-object/from16 v6, v18

    :cond_b
    :goto_6
    instance-of v0, v6, Ljava/lang/String;

    if-eqz v0, :cond_f

    check-cast v6, Ljava/lang/String;

    invoke-virtual {v3, v6}, Lcom/ar/music/app/data/remote/LrcLibClient;->parseLrc$app_release(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    if-eqz v0, :cond_c

    :try_start_3
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v6
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    if-nez v6, :cond_c

    const/4 v6, 0x1

    goto :goto_a

    :cond_c
    const/4 v6, 0x0

    goto :goto_a

    :catch_3
    :goto_7
    move/from16 v6, v17

    goto :goto_a

    :cond_d
    :goto_8
    move-object/from16 v21, v8

    move-object/from16 v22, v9

    goto :goto_9

    :cond_e
    move-object/from16 v20, v7

    goto :goto_8

    :cond_f
    :goto_9
    move/from16 v6, v17

    move-object/from16 v0, v19

    :goto_a
    sget-object v7, Lr2/t;->d:Lr2/t;

    if-nez v6, :cond_10

    const-string v8, "plainLyrics"

    invoke-static {v1, v8}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v9

    if-lez v9, :cond_10

    invoke-static {v1, v8}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    sget-object v9, Lcom/ar/music/app/data/remote/LrcLibClient;->LINE_BREAK:LN2/l;

    invoke-virtual {v9, v8}, LN2/l;->f(Ljava/lang/String;)Ljava/util/List;

    move-result-object v8

    invoke-direct {v3, v8}, Lcom/ar/music/app/data/remote/LrcLibClient;->trimBlankLines(Ljava/util/List;)Ljava/util/List;

    move-result-object v8

    goto :goto_b

    :cond_10
    move-object v8, v7

    :goto_b
    if-nez v6, :cond_11

    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_11

    return-object v18

    :cond_11
    if-eqz v6, :cond_14

    if-eqz v0, :cond_14

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_12

    goto :goto_c

    :cond_12
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :cond_13
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v17

    if-eqz v17, :cond_14

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;

    invoke-virtual/range {v17 .. v17}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->getWords()Ljava/util/List;

    move-result-object v17

    invoke-interface/range {v17 .. v17}, Ljava/util/Collection;->isEmpty()Z

    move-result v17

    if-nez v17, :cond_13

    move-object/from16 v17, v7

    const/4 v9, 0x1

    goto :goto_d

    :cond_14
    :goto_c
    move-object/from16 v17, v7

    const/4 v9, 0x0

    :goto_d
    new-instance v7, Lorg/json/JSONObject;

    invoke-direct {v7}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v18, v8

    const/4 v8, 0x1

    invoke-virtual {v7, v15, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    invoke-virtual {v7, v14, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v7, v12, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v1, v5}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_15

    sget-object v1, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    :cond_15
    invoke-virtual {v7, v5, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v7, v11, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v1, "estimated"

    const/4 v2, 0x0

    invoke-virtual {v7, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    invoke-virtual {v7, v4, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    invoke-virtual {v7, v10, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    if-eqz v6, :cond_17

    if-nez v0, :cond_16

    move-object/from16 v0, v17

    :cond_16
    invoke-direct {v3, v0}, Lcom/ar/music/app/data/remote/LrcLibClient;->linesToJson(Ljava/util/List;)Lorg/json/JSONArray;

    move-result-object v0

    :goto_e
    move-object/from16 v1, v22

    goto :goto_f

    :cond_17
    new-instance v0, Lorg/json/JSONArray;

    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    goto :goto_e

    :goto_f
    invoke-virtual {v7, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    new-instance v0, Lorg/json/JSONArray;

    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    invoke-interface/range {v18 .. v18}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_10
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_18

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v0, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    goto :goto_10

    :cond_18
    move-object/from16 v2, v21

    invoke-virtual {v7, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-object/from16 v0, v16

    move-object/from16 v1, v20

    invoke-virtual {v7, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    return-object v7
.end method

.method private final buildUrl(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient;->base:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "<this>"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lh3/n;

    invoke-direct {v0}, Lh3/n;-><init>()V

    const/4 v1, 0x0

    invoke-virtual {v0, v1, p1}, Lh3/n;->c(Lh3/o;Ljava/lang/String;)V

    invoke-virtual {v0}, Lh3/n;->a()Lh3/o;

    move-result-object p1

    invoke-virtual {p1}, Lh3/o;->f()Lh3/n;

    move-result-object p1

    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Ljava/lang/String;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const-string v2, "name"

    invoke-static {v2, v3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v2, p1, Lh3/n;->g:Ljava/util/ArrayList;

    if-nez v2, :cond_0

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, p1, Lh3/n;->g:Ljava/util/ArrayList;

    :cond_0
    iget-object v2, p1, Lh3/n;->g:Ljava/util/ArrayList;

    invoke-static {v2}, LE2/l;->b(Ljava/lang/Object;)V

    const/4 v9, 0x1

    const/16 v11, 0xdb

    const/4 v4, 0x0

    const/4 v5, 0x0

    const-string v6, " !\"#$&\'(),/:;<=>?@[]\\^`{|}~"

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v10, 0x0

    invoke-static/range {v3 .. v11}, Lh3/b;->b(Ljava/lang/String;IILjava/lang/String;ZZZZI)Ljava/lang/String;

    move-result-object v3

    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v2, p1, Lh3/n;->g:Ljava/util/ArrayList;

    invoke-static {v2}, LE2/l;->b(Ljava/lang/Object;)V

    if-eqz v0, :cond_1

    const/4 v10, 0x1

    const/16 v12, 0xdb

    const/4 v5, 0x0

    const/4 v6, 0x0

    const-string v7, " !\"#$&\'(),/:;<=>?@[]\\^`{|}~"

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v11, 0x0

    move-object v4, v0

    invoke-static/range {v4 .. v12}, Lh3/b;->b(Ljava/lang/String;IILjava/lang/String;ZZZZI)Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    :cond_1
    move-object v0, v1

    :goto_1
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    invoke-virtual {p1}, Lh3/n;->a()Lh3/o;

    move-result-object p1

    iget-object p1, p1, Lh3/o;->h:Ljava/lang/String;

    return-object p1
.end method

.method private final fracToMs(Ljava/lang/String;)J
    .locals 3

    const-wide/16 v0, 0x0

    if-eqz p1, :cond_1

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "000"

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v2, 0x3

    invoke-static {v2, p1}, LN2/o;->a1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LN2/v;->u0(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    :cond_1
    :goto_0
    return-wide v0
.end method

.method private final linesToJson(Ljava/util/List;)Lorg/json/JSONArray;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;",
            ">;)",
            "Lorg/json/JSONArray;"
        }
    .end annotation

    new-instance v0, Lorg/json/JSONArray;

    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;

    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {v1}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->getStartMs()J

    move-result-wide v3

    const-string v5, "startMs"

    invoke-virtual {v2, v5, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    invoke-virtual {v1}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->getEndMs()Ljava/lang/Long;

    move-result-object v3

    const-string v4, "endMs"

    if-eqz v3, :cond_0

    invoke-virtual {v1}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->getEndMs()Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {v2, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_0
    invoke-virtual {v1}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->getText()Ljava/lang/String;

    move-result-object v3

    const-string v6, "text"

    invoke-virtual {v2, v6, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    new-instance v3, Lorg/json/JSONArray;

    invoke-direct {v3}, Lorg/json/JSONArray;-><init>()V

    invoke-virtual {v1}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->getWords()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;

    new-instance v8, Lorg/json/JSONObject;

    invoke-direct {v8}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {v7}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->getStartMs()J

    move-result-wide v9

    invoke-virtual {v8, v5, v9, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    invoke-virtual {v7}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->getEndMs()Ljava/lang/Long;

    move-result-object v9

    if-eqz v9, :cond_1

    invoke-virtual {v7}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->getEndMs()Ljava/lang/Long;

    move-result-object v9

    invoke-virtual {v8, v4, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_1
    invoke-virtual {v7}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->getText()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v8, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v3, v8}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    goto :goto_1

    :cond_2
    const-string v1, "words"

    invoke-virtual {v2, v1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v0, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    goto :goto_0

    :cond_3
    return-object v0
.end method

.method private final lrclibGet(Ljava/lang/String;Ljava/util/Map;Lu2/d;)Ljava/lang/Object;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p3

    const-string v2, "LRCLIB answered "

    instance-of v3, v0, Lcom/ar/music/app/data/remote/LrcLibClient$lrclibGet$1;

    if-eqz v3, :cond_0

    move-object v3, v0

    check-cast v3, Lcom/ar/music/app/data/remote/LrcLibClient$lrclibGet$1;

    iget v4, v3, Lcom/ar/music/app/data/remote/LrcLibClient$lrclibGet$1;->label:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v3, Lcom/ar/music/app/data/remote/LrcLibClient$lrclibGet$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v3, Lcom/ar/music/app/data/remote/LrcLibClient$lrclibGet$1;

    invoke-direct {v3, v1, v0}, Lcom/ar/music/app/data/remote/LrcLibClient$lrclibGet$1;-><init>(Lcom/ar/music/app/data/remote/LrcLibClient;Lu2/d;)V

    :goto_0
    iget-object v0, v3, Lcom/ar/music/app/data/remote/LrcLibClient$lrclibGet$1;->result:Ljava/lang/Object;

    sget-object v4, Lv2/a;->d:Lv2/a;

    iget v5, v3, Lcom/ar/music/app/data/remote/LrcLibClient$lrclibGet$1;->label:I

    const/4 v6, 0x0

    const-string v7, "LRCLIB asked us to slow down."

    const-string v8, "rate_limited"

    const/4 v9, 0x2

    const/4 v10, 0x1

    if-eqz v5, :cond_3

    if-eq v5, v10, :cond_2

    if-ne v5, v9, :cond_1

    iget-object v4, v3, Lcom/ar/music/app/data/remote/LrcLibClient$lrclibGet$1;->L$3:Ljava/lang/Object;

    check-cast v4, LY2/a;

    iget-object v5, v3, Lcom/ar/music/app/data/remote/LrcLibClient$lrclibGet$1;->L$2:Ljava/lang/Object;

    check-cast v5, Ljava/util/Map;

    iget-object v9, v3, Lcom/ar/music/app/data/remote/LrcLibClient$lrclibGet$1;->L$1:Ljava/lang/Object;

    check-cast v9, Ljava/lang/String;

    iget-object v3, v3, Lcom/ar/music/app/data/remote/LrcLibClient$lrclibGet$1;->L$0:Ljava/lang/Object;

    check-cast v3, Lcom/ar/music/app/data/remote/LrcLibClient;

    :try_start_0
    invoke-static {v0}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v0, v7

    goto/16 :goto_2

    :catchall_0
    move-exception v0

    goto/16 :goto_c

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v5, v3, Lcom/ar/music/app/data/remote/LrcLibClient$lrclibGet$1;->L$3:Ljava/lang/Object;

    check-cast v5, LY2/a;

    iget-object v11, v3, Lcom/ar/music/app/data/remote/LrcLibClient$lrclibGet$1;->L$2:Ljava/lang/Object;

    check-cast v11, Ljava/util/Map;

    iget-object v12, v3, Lcom/ar/music/app/data/remote/LrcLibClient$lrclibGet$1;->L$1:Ljava/lang/Object;

    check-cast v12, Ljava/lang/String;

    iget-object v13, v3, Lcom/ar/music/app/data/remote/LrcLibClient$lrclibGet$1;->L$0:Ljava/lang/Object;

    check-cast v13, Lcom/ar/music/app/data/remote/LrcLibClient;

    invoke-static {v0}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {v0}, Lq2/a;->e(Ljava/lang/Object;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v11

    iget-wide v13, v1, Lcom/ar/music/app/data/remote/LrcLibClient;->blockedUntil:J

    cmp-long v0, v11, v13

    if-ltz v0, :cond_10

    iget-object v0, v1, Lcom/ar/music/app/data/remote/LrcLibClient;->gate:LY2/a;

    iput-object v1, v3, Lcom/ar/music/app/data/remote/LrcLibClient$lrclibGet$1;->L$0:Ljava/lang/Object;

    move-object/from16 v5, p1

    iput-object v5, v3, Lcom/ar/music/app/data/remote/LrcLibClient$lrclibGet$1;->L$1:Ljava/lang/Object;

    move-object/from16 v11, p2

    iput-object v11, v3, Lcom/ar/music/app/data/remote/LrcLibClient$lrclibGet$1;->L$2:Ljava/lang/Object;

    iput-object v0, v3, Lcom/ar/music/app/data/remote/LrcLibClient$lrclibGet$1;->L$3:Ljava/lang/Object;

    iput v10, v3, Lcom/ar/music/app/data/remote/LrcLibClient$lrclibGet$1;->label:I

    check-cast v0, LY2/c;

    invoke-virtual {v0, v6, v3}, LY2/c;->c(Ljava/lang/Object;Lw2/c;)Ljava/lang/Object;

    move-result-object v12

    if-ne v12, v4, :cond_4

    return-object v4

    :cond_4
    move-object v13, v1

    move-object v12, v5

    move-object v5, v0

    :goto_1
    :try_start_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v14

    move-object v0, v7

    iget-wide v6, v13, Lcom/ar/music/app/data/remote/LrcLibClient;->blockedUntil:J

    cmp-long v6, v14, v6

    if-ltz v6, :cond_f

    iget-wide v6, v13, Lcom/ar/music/app/data/remote/LrcLibClient;->lastAsked:J

    const-wide/16 v14, 0xfa

    add-long/2addr v6, v14

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v14

    sub-long/2addr v6, v14

    const-wide/16 v14, 0x0

    cmp-long v14, v6, v14

    if-lez v14, :cond_6

    iput-object v13, v3, Lcom/ar/music/app/data/remote/LrcLibClient$lrclibGet$1;->L$0:Ljava/lang/Object;

    iput-object v12, v3, Lcom/ar/music/app/data/remote/LrcLibClient$lrclibGet$1;->L$1:Ljava/lang/Object;

    iput-object v11, v3, Lcom/ar/music/app/data/remote/LrcLibClient$lrclibGet$1;->L$2:Ljava/lang/Object;

    iput-object v5, v3, Lcom/ar/music/app/data/remote/LrcLibClient$lrclibGet$1;->L$3:Ljava/lang/Object;

    iput v9, v3, Lcom/ar/music/app/data/remote/LrcLibClient$lrclibGet$1;->label:I

    invoke-static {v6, v7, v3}, LQ2/y;->f(JLw2/c;)Ljava/lang/Object;

    move-result-object v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne v3, v4, :cond_5

    return-object v4

    :cond_5
    move-object v4, v5

    move-object v5, v11

    move-object v9, v12

    move-object v3, v13

    :goto_2
    move-object v13, v3

    move-object v11, v5

    move-object v12, v9

    goto :goto_4

    :goto_3
    move-object v4, v5

    goto/16 :goto_c

    :catchall_1
    move-exception v0

    goto :goto_3

    :cond_6
    move-object v4, v5

    :goto_4
    :try_start_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    iput-wide v5, v13, Lcom/ar/music/app/data/remote/LrcLibClient;->lastAsked:J

    invoke-direct {v13, v12, v11}, Lcom/ar/music/app/data/remote/LrcLibClient;->buildUrl(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v3

    new-instance v5, LD0/p;

    invoke-direct {v5}, LD0/p;-><init>()V

    invoke-virtual {v5, v3}, LD0/p;->q(Ljava/lang/String;)V

    const-string v3, "User-Agent"

    iget-object v6, v13, Lcom/ar/music/app/data/remote/LrcLibClient;->userAgent:Ljava/lang/String;

    invoke-virtual {v5, v3, v6}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-string v3, "Accept"

    const-string v6, "application/json"

    invoke-virtual {v5, v3, v6}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-string v3, "GET"

    const/4 v6, 0x0

    invoke-virtual {v5, v3, v6}, LD0/p;->p(Ljava/lang/String;LF0/f;)V

    invoke-virtual {v5}, LD0/p;->h()Lh3/u;

    move-result-object v3

    iget-object v5, v13, Lcom/ar/music/app/data/remote/LrcLibClient;->client:Lh3/s;

    invoke-virtual {v5, v3}, Lh3/s;->a(Lh3/u;)Ll3/h;

    move-result-object v3

    iget-object v5, v3, Ll3/h;->g:Ll3/g;

    sget-object v6, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v11, 0x9

    invoke-virtual {v5, v11, v12, v6}, Lu3/L;->g(JLjava/util/concurrent/TimeUnit;)Lu3/L;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    invoke-virtual {v3}, Ll3/h;->e()Lh3/w;

    move-result-object v3
    :try_end_3
    .catch Ljava/net/UnknownHostException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    iget v5, v3, Lh3/w;->g:I

    const/16 v6, 0x194

    if-ne v5, v6, :cond_7

    const/4 v0, 0x0

    :goto_5
    const/4 v2, 0x0

    goto/16 :goto_a

    :cond_7
    const/16 v6, 0x1ad

    if-ne v5, v6, :cond_a

    const-string v2, "Retry-After"

    invoke-static {v3, v2}, Lh3/w;->b(Lh3/w;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_8

    invoke-static {v2}, LN2/u;->k0(Ljava/lang/String;)Ljava/lang/Double;

    move-result-object v2

    goto :goto_6

    :catchall_2
    move-exception v0

    move-object v2, v0

    goto/16 :goto_b

    :cond_8
    const/4 v2, 0x0

    :goto_6
    iget v5, v13, Lcom/ar/music/app/data/remote/LrcLibClient;->refusals:I

    add-int/2addr v5, v10

    iput v5, v13, Lcom/ar/music/app/data/remote/LrcLibClient;->refusals:I

    if-eqz v2, :cond_9

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Double;->isInfinite(D)Z

    move-result v7

    if-nez v7, :cond_9

    invoke-static {v5, v6}, Ljava/lang/Double;->isNaN(D)Z

    move-result v5

    if-nez v5, :cond_9

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v5

    const-wide/16 v11, 0x0

    cmpl-double v5, v5, v11

    if-lez v5, :cond_9

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v5

    const-wide v9, 0x408f400000000000L    # 1000.0

    :goto_7
    mul-double/2addr v5, v9

    goto :goto_8

    :cond_9
    iget v2, v13, Lcom/ar/music/app/data/remote/LrcLibClient;->refusals:I

    sub-int/2addr v2, v10

    const/4 v5, 0x4

    invoke-static {v2, v5}, Ljava/lang/Math;->min(II)I

    move-result v2

    int-to-double v5, v2

    const-wide/high16 v9, 0x4000000000000000L    # 2.0

    invoke-static {v9, v10, v5, v6}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v5

    const-wide v9, 0x40dd4c0000000000L    # 30000.0

    goto :goto_7

    :goto_8
    const-wide v9, 0x41224f8000000000L    # 600000.0

    invoke-static {v9, v10, v5, v6}, Ljava/lang/Math;->min(DD)D

    move-result-wide v5

    invoke-static {v5, v6}, LG2/a;->I(D)J

    move-result-wide v5

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v9

    add-long/2addr v9, v5

    iput-wide v9, v13, Lcom/ar/music/app/data/remote/LrcLibClient;->blockedUntil:J

    new-instance v2, Lcom/ar/music/app/data/remote/LyricsProblem;

    new-instance v7, Ljava/lang/Long;

    invoke-direct {v7, v5, v6}, Ljava/lang/Long;-><init>(J)V

    invoke-direct {v2, v8, v0, v7}, Lcom/ar/music/app/data/remote/LyricsProblem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V

    throw v2

    :cond_a
    invoke-virtual {v3}, Lh3/w;->c()Z

    move-result v0

    if-eqz v0, :cond_e

    const/4 v0, 0x0

    iput v0, v13, Lcom/ar/music/app/data/remote/LrcLibClient;->refusals:I

    iget-object v2, v3, Lh3/w;->j:LH1/n;

    if-eqz v2, :cond_b

    invoke-virtual {v2}, LH1/n;->j()Ljava/lang/String;

    move-result-object v2

    goto :goto_9

    :cond_b
    const/4 v2, 0x0

    :goto_9
    if-nez v2, :cond_c

    const-string v2, ""
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :cond_c
    :try_start_5
    invoke-static {v2}, LN2/o;->c1(Ljava/lang/String;)Ljava/lang/CharSequence;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    const-string v6, "["

    invoke-static {v5, v0, v6}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_d

    new-instance v0, Lorg/json/JSONArray;

    invoke-direct {v0, v2}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    goto/16 :goto_5

    :cond_d
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    goto/16 :goto_5

    :goto_a
    :try_start_6
    invoke-static {v3, v2}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    check-cast v4, LY2/c;

    invoke-virtual {v4, v2}, LY2/c;->e(Ljava/lang/Object;)V

    return-object v0

    :catch_0
    :try_start_7
    new-instance v0, Lcom/ar/music/app/data/remote/LyricsProblem;

    const-string v6, "failed"

    const-string v7, "LRCLIB returned an unreadable answer."

    const/4 v10, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x4

    move-object v5, v0

    invoke-direct/range {v5 .. v10}, Lcom/ar/music/app/data/remote/LyricsProblem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;ILE2/g;)V

    throw v0

    :cond_e
    new-instance v0, Lcom/ar/music/app/data/remote/LyricsProblem;

    const-string v12, "failed"

    iget v5, v3, Lh3/w;->g:I

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, "."

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    const/16 v16, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x4

    move-object v11, v0

    invoke-direct/range {v11 .. v16}, Lcom/ar/music/app/data/remote/LyricsProblem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;ILE2/g;)V

    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    :goto_b
    :try_start_8
    throw v2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    :catchall_3
    move-exception v0

    move-object v5, v0

    :try_start_9
    invoke-static {v3, v2}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v5

    :catch_1
    new-instance v0, Lcom/ar/music/app/data/remote/LyricsProblem;

    const-string v7, "failed"

    const-string v8, "LRCLIB request failed."

    const/4 v11, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x4

    move-object v6, v0

    invoke-direct/range {v6 .. v11}, Lcom/ar/music/app/data/remote/LyricsProblem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;ILE2/g;)V

    throw v0

    :catch_2
    new-instance v0, Lcom/ar/music/app/data/remote/LyricsProblem;

    const-string v13, "offline"

    const-string v14, "Cannot reach LRCLIB."

    const/16 v17, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x4

    move-object v12, v0

    invoke-direct/range {v12 .. v17}, Lcom/ar/music/app/data/remote/LyricsProblem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;ILE2/g;)V

    throw v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    :cond_f
    :try_start_a
    new-instance v2, Lcom/ar/music/app/data/remote/LyricsProblem;

    iget-wide v3, v13, Lcom/ar/music/app/data/remote/LrcLibClient;->blockedUntil:J

    sub-long/2addr v3, v14

    new-instance v6, Ljava/lang/Long;

    invoke-direct {v6, v3, v4}, Ljava/lang/Long;-><init>(J)V

    invoke-direct {v2, v8, v0, v6}, Lcom/ar/music/app/data/remote/LyricsProblem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V

    throw v2
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    :goto_c
    check-cast v4, LY2/c;

    const/4 v2, 0x0

    invoke-virtual {v4, v2}, LY2/c;->e(Ljava/lang/Object;)V

    throw v0

    :cond_10
    move-object v0, v7

    new-instance v2, Lcom/ar/music/app/data/remote/LyricsProblem;

    iget-wide v3, v1, Lcom/ar/music/app/data/remote/LrcLibClient;->blockedUntil:J

    sub-long/2addr v3, v11

    new-instance v5, Ljava/lang/Long;

    invoke-direct {v5, v3, v4}, Ljava/lang/Long;-><init>(J)V

    invoke-direct {v2, v8, v0, v5}, Lcom/ar/music/app/data/remote/LyricsProblem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V

    throw v2
.end method

.method private final normText(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    const-string v0, ""

    if-nez p1, :cond_0

    move-object p1, v0

    :cond_0
    sget-object v1, Ljava/text/Normalizer$Form;->NFD:Ljava/text/Normalizer$Form;

    invoke-static {p1, v1}, Ljava/text/Normalizer;->normalize(Ljava/lang/CharSequence;Ljava/text/Normalizer$Form;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LE2/l;->b(Ljava/lang/Object;)V

    sget-object v1, Lcom/ar/music/app/data/remote/LrcLibClient;->COMBINING_RE:LN2/l;

    invoke-virtual {v1, p1, v0}, LN2/l;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p1, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "toLowerCase(...)"

    invoke-static {v0, p1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v0, Lcom/ar/music/app/data/remote/LrcLibClient;->BRACKET_ROUND_RE:LN2/l;

    const-string v1, " "

    invoke-virtual {v0, p1, v1}, LN2/l;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    sget-object v0, Lcom/ar/music/app/data/remote/LrcLibClient;->BRACKET_SQUARE_RE:LN2/l;

    invoke-virtual {v0, p1, v1}, LN2/l;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    sget-object v0, Lcom/ar/music/app/data/remote/LrcLibClient;->DASH_SUFFIX_RE:LN2/l;

    invoke-virtual {v0, p1, v1}, LN2/l;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    sget-object v0, Lcom/ar/music/app/data/remote/LrcLibClient;->NON_WORD_RE:LN2/l;

    invoke-virtual {v0, p1, v1}, LN2/l;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final numberOrZero(Lorg/json/JSONObject;Ljava/lang/String;)D
    .locals 2

    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    const-wide/16 v0, 0x0

    if-nez p1, :cond_0

    return-wide v0

    :cond_0
    sget-object p2, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    if-ne p1, p2, :cond_1

    return-wide v0

    :cond_1
    instance-of p2, p1, Ljava/lang/Number;

    if-eqz p2, :cond_2

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v0

    goto :goto_0

    :cond_2
    instance-of p2, p1, Ljava/lang/String;

    if-eqz p2, :cond_3

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, LN2/u;->k0(Ljava/lang/String;)Ljava/lang/Double;

    move-result-object p1

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v0

    :cond_3
    :goto_0
    return-wide v0
.end method

.method private final parseWords(Ljava/lang/String;)Lq2/i;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lq2/i;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sget-object v1, Lcom/ar/music/app/data/remote/LrcLibClient;->WORD_TS:LN2/l;

    invoke-static {v1, p1}, LN2/l;->c(LN2/l;Ljava/lang/String;)LM2/i;

    move-result-object v1

    new-instance v2, LM2/h;

    invoke-direct {v2, v1}, LM2/h;-><init>(LM2/i;)V

    const/4 v1, 0x0

    const/4 v3, 0x0

    move-object v4, v3

    :goto_0
    invoke-virtual {v2}, LM2/h;->hasNext()Z

    move-result v5

    const-string v6, "substring(...)"

    if-eqz v5, :cond_2

    invoke-virtual {v2}, LM2/h;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LN2/i;

    invoke-virtual {v5}, LN2/i;->b()LK2/d;

    move-result-object v7

    iget v7, v7, LK2/b;->d:I

    invoke-virtual {p1, v1, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    invoke-static {v6, v1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    if-eqz v4, :cond_0

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->getText()Ljava/lang/String;

    move-result-object v6

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v1}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->setText(Ljava/lang/String;)V

    :cond_0
    invoke-virtual {v5}, LN2/i;->b()LK2/d;

    move-result-object v1

    iget v1, v1, LK2/b;->e:I

    const/4 v4, 0x1

    add-int/2addr v1, v4

    invoke-virtual {v5}, LN2/i;->a()Ljava/util/List;

    move-result-object v6

    check-cast v6, LN2/h;

    invoke-virtual {v6, v4}, LN2/h;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v5}, LN2/i;->a()Ljava/util/List;

    move-result-object v6

    check-cast v6, LN2/h;

    const/4 v7, 0x2

    invoke-virtual {v6, v7}, LN2/h;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-virtual {v5}, LN2/i;->a()Ljava/util/List;

    move-result-object v5

    const/4 v7, 0x3

    check-cast v5, LN2/h;

    invoke-virtual {v5, v7}, LN2/h;->get(I)Ljava/lang/Object;

    move-result-object v5

    move-object v7, v5

    check-cast v7, Ljava/lang/String;

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v7

    if-lez v7, :cond_1

    goto :goto_1

    :cond_1
    move-object v5, v3

    :goto_1
    check-cast v5, Ljava/lang/String;

    invoke-direct {p0, v4, v6, v5}, Lcom/ar/music/app/data/remote/LrcLibClient;->tsToMs(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)J

    move-result-wide v8

    new-instance v4, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;

    const/4 v10, 0x0

    const-string v11, ""

    const/4 v12, 0x2

    const/4 v13, 0x0

    move-object v7, v4

    invoke-direct/range {v7 .. v13}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;-><init>(JLjava/lang/Long;Ljava/lang/String;ILE2/g;)V

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    if-eqz v4, :cond_3

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->getText()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v6, v1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v1}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->setText(Ljava/lang/String;)V

    :cond_3
    sget-object v1, Lcom/ar/music/app/data/remote/LrcLibClient;->WORD_TS:LN2/l;

    const-string v2, ""

    invoke-virtual {v1, p1, v2}, LN2/l;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "[ \\t]+"

    invoke-static {v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v1

    const-string v2, "compile(...)"

    invoke-static {v2, v1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p1

    const-string v1, " "

    invoke-virtual {p1, v1}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v2, "replaceAll(...)"

    invoke-static {v2, p1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_4
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->getText()Ljava/lang/String;

    move-result-object v5

    sget-object v6, Lcom/ar/music/app/data/remote/LrcLibClient;->WHITESPACE_RE:LN2/l;

    invoke-virtual {v6, v5, v1}, LN2/l;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v5

    if-lez v5, :cond_5

    new-instance v5, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->getStartMs()J

    move-result-wide v7

    const/4 v12, 0x0

    const/4 v9, 0x0

    const/4 v11, 0x2

    move-object v6, v5

    invoke-direct/range {v6 .. v12}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;-><init>(JLjava/lang/Long;Ljava/lang/String;ILE2/g;)V

    goto :goto_3

    :cond_5
    move-object v5, v3

    :goto_3
    if-eqz v5, :cond_4

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_6
    new-instance v0, Lq2/i;

    invoke-direct {v0, p1, v2}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v0
.end method

.method private final rawText(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    if-eqz p1, :cond_1

    sget-object v0, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_1
    :goto_0
    const-string p1, ""

    return-object p1
.end method

.method private final scoreRecord(Lorg/json/JSONObject;Lcom/ar/music/app/data/remote/LrcLibClient$Want;)D
    .locals 13

    invoke-virtual {p2}, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->getDurationSec()I

    move-result v0

    int-to-double v0, v0

    const-string v2, "duration"

    invoke-direct {p0, p1, v2}, Lcom/ar/music/app/data/remote/LrcLibClient;->numberOrZero(Lorg/json/JSONObject;Ljava/lang/String;)D

    move-result-wide v2

    const-wide/16 v4, 0x0

    cmpl-double v6, v0, v4

    if-lez v6, :cond_0

    cmpl-double v7, v2, v4

    if-lez v7, :cond_0

    sub-double v7, v0, v2

    invoke-static {v7, v8}, Ljava/lang/Math;->abs(D)D

    move-result-wide v7

    goto :goto_0

    :cond_0
    move-wide v7, v4

    :goto_0
    if-lez v6, :cond_1

    cmpl-double v9, v2, v4

    if-lez v9, :cond_1

    const-wide v9, 0x3faeb851eb851eb8L    # 0.06

    mul-double/2addr v0, v9

    const-wide/high16 v9, 0x4024000000000000L    # 10.0

    invoke-static {v9, v10, v0, v1}, Ljava/lang/Math;->max(DD)D

    move-result-wide v0

    cmpl-double v0, v7, v0

    if-lez v0, :cond_1

    return-wide v4

    :cond_1
    invoke-virtual {p2}, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->getTitle()Ljava/lang/String;

    move-result-object v0

    const-string v1, "trackName"

    invoke-static {p1, v1}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v0, v1}, Lcom/ar/music/app/data/remote/LrcLibClient;->titleMatch(Ljava/lang/String;Ljava/lang/String;)D

    move-result-wide v0

    invoke-virtual {p2}, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->getArtist()Ljava/lang/String;

    move-result-object v9

    const-string v10, "artistName"

    invoke-static {p1, v10}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-direct {p0, v9, v10}, Lcom/ar/music/app/data/remote/LrcLibClient;->artistMatch(Ljava/lang/String;Ljava/lang/String;)D

    move-result-wide v9

    const-wide/high16 v11, 0x3fe0000000000000L    # 0.5

    cmpg-double v11, v0, v11

    if-ltz v11, :cond_8

    const-wide v11, 0x3fd5c28f5c28f5c3L    # 0.34

    cmpg-double v11, v9, v11

    if-gez v11, :cond_2

    goto/16 :goto_2

    :cond_2
    const-wide v11, 0x4046800000000000L    # 45.0

    mul-double/2addr v0, v11

    const-wide/high16 v11, 0x403c000000000000L    # 28.0

    mul-double/2addr v9, v11

    add-double/2addr v9, v0

    const-string v0, "syncedLyrics"

    invoke-static {p1, v0}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-lez v0, :cond_3

    goto :goto_1

    :cond_3
    const-string v0, "lyricsfile"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/ar/music/app/data/remote/LrcLibClient;->rawText(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-lez v0, :cond_4

    :goto_1
    const-wide/high16 v0, 0x403a000000000000L    # 26.0

    add-double/2addr v9, v0

    :cond_4
    const-string v0, "hasWordSync"

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_5

    const-wide/high16 v0, 0x4020000000000000L    # 8.0

    add-double/2addr v9, v0

    :cond_5
    if-lez v6, :cond_6

    cmpl-double v0, v2, v4

    if-lez v0, :cond_6

    const-wide v0, 0x400199999999999aL    # 2.2

    mul-double/2addr v7, v0

    const-wide/high16 v0, 0x4030000000000000L    # 16.0

    sub-double/2addr v0, v7

    invoke-static {v4, v5, v0, v1}, Ljava/lang/Math;->max(DD)D

    move-result-wide v0

    add-double/2addr v9, v0

    :cond_6
    invoke-virtual {p2}, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->getAlbum()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_7

    const-string v0, "albumName"

    invoke-static {p1, v0}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    if-lez v1, :cond_7

    invoke-virtual {p2}, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->getAlbum()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p0, p2}, Lcom/ar/music/app/data/remote/LrcLibClient;->normText(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, v0}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/ar/music/app/data/remote/LrcLibClient;->normText(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p2, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_7

    const-wide/high16 p1, 0x4018000000000000L    # 6.0

    add-double/2addr v9, p1

    :cond_7
    return-wide v9

    :cond_8
    :goto_2
    return-wide v4
.end method

.method private final titleMatch(Ljava/lang/String;Ljava/lang/String;)D
    .locals 4

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {p0, p1}, Lcom/ar/music/app/data/remote/LrcLibClient;->normText(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p2}, Lcom/ar/music/app/data/remote/LrcLibClient;->normText(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_1

    :goto_0
    const-wide/16 p1, 0x0

    return-wide p1

    :cond_1
    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const-wide/high16 p1, 0x3ff0000000000000L    # 1.0

    return-wide p1

    :cond_2
    invoke-static {p1, p2, v1}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_6

    invoke-static {p2, p1, v1}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_3

    goto :goto_2

    :cond_3
    const/16 v2, 0x20

    new-array v3, v0, [C

    aput-char v2, v3, v1

    invoke-static {p1, v3}, LN2/o;->S0(Ljava/lang/String;[C)Ljava/util/List;

    move-result-object p1

    invoke-static {p1}, Lr2/l;->b0(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object p1

    new-array v3, v0, [C

    aput-char v2, v3, v1

    invoke-static {p2, v3}, LN2/o;->S0(Ljava/lang/String;[C)Ljava/util/List;

    move-result-object p2

    invoke-static {p2}, Lr2/l;->b0(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object p2

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_4
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {p2, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    add-int/2addr v1, v0

    goto :goto_1

    :cond_5
    int-to-double v0, v1

    invoke-interface {p1}, Ljava/util/Set;->size()I

    move-result p1

    invoke-interface {p2}, Ljava/util/Set;->size()I

    move-result p2

    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    move-result p1

    int-to-double p1, p1

    div-double/2addr v0, p1

    return-wide v0

    :cond_6
    :goto_2
    const-wide p1, 0x3fe999999999999aL    # 0.8

    return-wide p1
.end method

.method private final trimBlankLines(Ljava/util/List;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p1, v1}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    sget-object v2, Lcom/ar/music/app/data/remote/LrcLibClient;->TRAILING_WS_RE:LN2/l;

    const-string v3, ""

    invoke-virtual {v2, v1, v3}, LN2/l;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-static {v0}, Lr2/l;->Z(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p1

    :goto_1
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_1

    invoke-static {p1}, Lr2/l;->H(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    goto :goto_1

    :cond_1
    :goto_2
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    invoke-static {p1}, Lr2/l;->N(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    goto :goto_2

    :cond_2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    add-int/lit8 v4, v1, 0x1

    if-ltz v1, :cond_5

    move-object v5, v3

    check-cast v5, Ljava/lang/String;

    invoke-static {v5}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    if-lez v5, :cond_3

    goto :goto_4

    :cond_3
    if-lez v1, :cond_4

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_4

    :goto_4
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_4
    move v1, v4

    goto :goto_3

    :cond_5
    invoke-static {}, Lr2/m;->x()V

    const/4 p1, 0x0

    throw p1

    :cond_6
    return-object v0
.end method

.method private final tsToMs(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)J
    .locals 4

    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v0

    const-wide/32 v2, 0xea60

    mul-long/2addr v0, v2

    invoke-static {p2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide p1

    const-wide/16 v2, 0x3e8

    mul-long/2addr p1, v2

    add-long/2addr p1, v0

    invoke-direct {p0, p3}, Lcom/ar/music/app/data/remote/LrcLibClient;->fracToMs(Ljava/lang/String;)J

    move-result-wide v0

    add-long/2addr p1, v0

    return-wide p1
.end method


# virtual methods
.method public final lookupLyrics(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILu2/d;)Ljava/lang/Object;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "I",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p5

    instance-of v2, v0, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;

    if-eqz v2, :cond_0

    move-object v2, v0

    check-cast v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;

    iget v3, v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->label:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;

    invoke-direct {v2, v1, v0}, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;-><init>(Lcom/ar/music/app/data/remote/LrcLibClient;Lu2/d;)V

    :goto_0
    iget-object v0, v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->result:Ljava/lang/Object;

    sget-object v3, Lv2/a;->d:Lv2/a;

    iget v4, v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->label:I

    const/4 v5, 0x1

    const/4 v8, 0x2

    const/4 v9, 0x0

    if-eqz v4, :cond_3

    if-eq v4, v5, :cond_2

    if-ne v4, v8, :cond_1

    iget-object v3, v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->L$4:Ljava/lang/Object;

    check-cast v3, Lorg/json/JSONObject;

    iget-object v4, v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->L$3:Ljava/lang/Object;

    check-cast v4, Lorg/json/JSONObject;

    iget-object v5, v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->L$2:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    iget-object v8, v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->L$1:Ljava/lang/Object;

    check-cast v8, Lcom/ar/music/app/data/remote/LrcLibClient$Want;

    iget-object v2, v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->L$0:Ljava/lang/Object;

    check-cast v2, Lcom/ar/music/app/data/remote/LrcLibClient;

    invoke-static {v0}, Lq2/a;->e(Ljava/lang/Object;)V

    const-wide/16 v17, 0x0

    goto/16 :goto_a

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v4, v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->L$4:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    iget-object v5, v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->L$3:Ljava/lang/Object;

    check-cast v5, Lcom/ar/music/app/data/remote/LrcLibClient$Want;

    iget-object v11, v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->L$2:Ljava/lang/Object;

    check-cast v11, Ljava/lang/String;

    iget-object v12, v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->L$1:Ljava/lang/Object;

    check-cast v12, Ljava/lang/String;

    iget-object v13, v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->L$0:Ljava/lang/Object;

    check-cast v13, Lcom/ar/music/app/data/remote/LrcLibClient;

    invoke-static {v0}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_3
    invoke-static {v0}, Lq2/a;->e(Ljava/lang/Object;)V

    invoke-static/range {p1 .. p1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v12

    invoke-static/range {p2 .. p2}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-static/range {p3 .. p3}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    if-lez p4, :cond_4

    move/from16 v4, p4

    goto :goto_1

    :cond_4
    move v4, v9

    :goto_1
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v13

    if-lez v13, :cond_5

    move-object v13, v0

    goto :goto_2

    :cond_5
    const/4 v13, 0x0

    :goto_2
    new-instance v14, Lcom/ar/music/app/data/remote/LrcLibClient$Want;

    invoke-direct {v14, v12, v11, v13, v4}, Lcom/ar/music/app/data/remote/LrcLibClient$Want;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-virtual {v12}, Ljava/lang/String;->length()I

    move-result v13

    if-nez v13, :cond_6

    goto :goto_3

    :cond_6
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v13

    if-nez v13, :cond_7

    goto :goto_3

    :cond_7
    const-string v13, "unknown artist"

    invoke-virtual {v11, v13}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v13

    if-eqz v13, :cond_8

    :goto_3
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    const-string v2, "found"

    invoke-virtual {v0, v2, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    move-result-object v0

    const-string v2, "provider"

    const-string v3, "lrclib"

    invoke-virtual {v0, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    const-string v2, "reason"

    const-string v3, "metadata"

    invoke-virtual {v0, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    const-string v2, "put(...)"

    invoke-static {v2, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    return-object v0

    :cond_8
    invoke-direct {v1, v12}, Lcom/ar/music/app/data/remote/LrcLibClient;->normText(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-direct {v1, v11}, Lcom/ar/music/app/data/remote/LrcLibClient;->normText(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    invoke-direct {v1, v0}, Lcom/ar/music/app/data/remote/LrcLibClient;->normText(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const-string v8, "lrclib:"

    const-string v6, "|"

    const-string v7, "|"

    invoke-static {v8, v13, v6, v15, v7}, LB/j;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, "|"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    iget-object v8, v1, Lcom/ar/music/app/data/remote/LrcLibClient;->cache:Ljava/util/HashMap;

    monitor-enter v8

    :try_start_0
    iget-object v10, v1, Lcom/ar/music/app/data/remote/LrcLibClient;->cache:Ljava/util/HashMap;

    invoke-virtual {v10, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;

    if-eqz v10, :cond_9

    invoke-virtual {v10}, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->getAt()J

    move-result-wide v19

    sub-long v6, v6, v19

    invoke-virtual {v10}, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->getTtl()J

    move-result-wide v19

    cmp-long v6, v6, v19

    if-gez v6, :cond_9

    invoke-virtual {v10}, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->getValue()Lorg/json/JSONObject;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v8

    return-object v0

    :catchall_0
    move-exception v0

    goto/16 :goto_15

    :cond_9
    monitor-exit v8

    invoke-virtual {v14}, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->getDurationSec()I

    move-result v6

    if-lez v6, :cond_12

    const-string v6, "track_name"

    new-instance v7, Lq2/i;

    invoke-direct {v7, v6, v12}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v6, "artist_name"

    new-instance v8, Lq2/i;

    invoke-direct {v8, v6, v11}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v6, "duration"

    invoke-virtual {v14}, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->getDurationSec()I

    move-result v10

    invoke-static {v10}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v10

    new-instance v13, Lq2/i;

    invoke-direct {v13, v6, v10}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v7, v8, v13}, [Lq2/i;

    move-result-object v6

    invoke-static {v6}, Lr2/x;->m([Lq2/i;)Ljava/util/LinkedHashMap;

    move-result-object v6

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v7

    if-lez v7, :cond_a

    const-string v7, "album_name"

    invoke-interface {v6, v7, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_a
    const-string v0, "/api/get"

    iput-object v1, v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->L$0:Ljava/lang/Object;

    iput-object v12, v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->L$1:Ljava/lang/Object;

    iput-object v11, v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->L$2:Ljava/lang/Object;

    iput-object v14, v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->L$3:Ljava/lang/Object;

    iput-object v4, v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->L$4:Ljava/lang/Object;

    iput v5, v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->label:I

    invoke-direct {v1, v0, v6, v2}, Lcom/ar/music/app/data/remote/LrcLibClient;->lrclibGet(Ljava/lang/String;Ljava/util/Map;Lu2/d;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_b

    return-object v3

    :cond_b
    move-object v13, v1

    move-object v5, v14

    :goto_4
    instance-of v6, v0, Lorg/json/JSONArray;

    if-eqz v6, :cond_c

    check-cast v0, Lorg/json/JSONArray;

    invoke-virtual {v0, v9}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    move-result-object v0

    goto :goto_5

    :cond_c
    instance-of v6, v0, Lorg/json/JSONObject;

    if-eqz v6, :cond_d

    check-cast v0, Lorg/json/JSONObject;

    goto :goto_5

    :cond_d
    const/4 v0, 0x0

    :goto_5
    if-eqz v0, :cond_10

    const-string v6, "trackName"

    invoke-static {v0, v6}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-lez v6, :cond_10

    invoke-direct {v13, v0, v5}, Lcom/ar/music/app/data/remote/LrcLibClient;->scoreRecord(Lorg/json/JSONObject;Lcom/ar/music/app/data/remote/LrcLibClient$Want;)D

    move-result-wide v6

    const-wide/16 v17, 0x0

    cmpl-double v6, v6, v17

    if-lez v6, :cond_e

    const-string v7, "instrumental"

    invoke-virtual {v0, v7, v9}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v7

    if-eqz v7, :cond_e

    invoke-direct {v13, v0}, Lcom/ar/music/app/data/remote/LrcLibClient;->buildDoc(Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object v0

    :goto_6
    move-object v8, v5

    move-object v5, v4

    move-object v4, v0

    const/4 v0, 0x0

    goto :goto_9

    :cond_e
    if-lez v6, :cond_11

    invoke-direct {v13, v0}, Lcom/ar/music/app/data/remote/LrcLibClient;->buildDoc(Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object v0

    if-eqz v0, :cond_f

    const-string v6, "synced"

    invoke-virtual {v0, v6, v9}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v6

    if-eqz v6, :cond_f

    goto :goto_6

    :cond_f
    if-eqz v0, :cond_11

    move-object v8, v5

    :goto_7
    move-object v5, v4

    :goto_8
    const/4 v4, 0x0

    goto :goto_9

    :cond_10
    const-wide/16 v17, 0x0

    :cond_11
    move-object v8, v5

    const/4 v0, 0x0

    goto :goto_7

    :cond_12
    const-wide/16 v17, 0x0

    move-object v13, v1

    move-object v5, v4

    move-object v8, v14

    const/4 v0, 0x0

    goto :goto_8

    :goto_9
    if-nez v4, :cond_1c

    const-string v6, "track_name"

    new-instance v7, Lq2/i;

    invoke-direct {v7, v6, v12}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v6, "artist_name"

    new-instance v10, Lq2/i;

    invoke-direct {v10, v6, v11}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v7, v10}, [Lq2/i;

    move-result-object v6

    invoke-static {v6}, Lr2/x;->m([Lq2/i;)Ljava/util/LinkedHashMap;

    move-result-object v6

    const-string v7, "/api/search"

    iput-object v13, v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->L$0:Ljava/lang/Object;

    iput-object v8, v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->L$1:Ljava/lang/Object;

    iput-object v5, v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->L$2:Ljava/lang/Object;

    iput-object v4, v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->L$3:Ljava/lang/Object;

    iput-object v0, v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->L$4:Ljava/lang/Object;

    const/4 v10, 0x2

    iput v10, v2, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->label:I

    invoke-direct {v13, v7, v6, v2}, Lcom/ar/music/app/data/remote/LrcLibClient;->lrclibGet(Ljava/lang/String;Ljava/util/Map;Lu2/d;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v3, :cond_13

    return-object v3

    :cond_13
    move-object v3, v0

    move-object v0, v2

    move-object v2, v13

    :goto_a
    instance-of v6, v0, Lorg/json/JSONArray;

    if-eqz v6, :cond_14

    check-cast v0, Lorg/json/JSONArray;

    goto :goto_b

    :cond_14
    const/4 v0, 0x0

    :goto_b
    if-eqz v0, :cond_1a

    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    move-result v6

    if-lez v6, :cond_1a

    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    move-result v6

    move v7, v9

    const/4 v10, 0x0

    :goto_c
    if-ge v7, v6, :cond_18

    invoke-virtual {v0, v7}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    move-result-object v11

    if-nez v11, :cond_15

    goto :goto_d

    :cond_15
    const-string v12, "syncedLyrics"

    invoke-static {v11, v12}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v12}, Ljava/lang/String;->length()I

    move-result v12

    if-nez v12, :cond_16

    const-string v12, "plainLyrics"

    invoke-static {v11, v12}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v12}, Ljava/lang/String;->length()I

    move-result v12

    if-nez v12, :cond_16

    const-string v12, "instrumental"

    invoke-virtual {v11, v12, v9}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v12

    if-nez v12, :cond_16

    const-string v12, "lyricsfile"

    invoke-virtual {v11, v12}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v12

    invoke-direct {v2, v12}, Lcom/ar/music/app/data/remote/LrcLibClient;->rawText(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v12}, Ljava/lang/String;->length()I

    move-result v12

    if-nez v12, :cond_16

    goto :goto_d

    :cond_16
    invoke-direct {v2, v11, v8}, Lcom/ar/music/app/data/remote/LrcLibClient;->scoreRecord(Lorg/json/JSONObject;Lcom/ar/music/app/data/remote/LrcLibClient$Want;)D

    move-result-wide v12

    cmpl-double v14, v12, v17

    if-lez v14, :cond_17

    move-object v10, v11

    move-wide/from16 v17, v12

    :cond_17
    :goto_d
    add-int/lit8 v7, v7, 0x1

    goto :goto_c

    :cond_18
    if-eqz v10, :cond_1a

    const-wide v6, 0x4046800000000000L    # 45.0

    cmpl-double v0, v17, v6

    if-ltz v0, :cond_1a

    invoke-direct {v2, v10}, Lcom/ar/music/app/data/remote/LrcLibClient;->buildDoc(Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object v0

    if-eqz v0, :cond_1b

    const-string v6, "synced"

    invoke-virtual {v0, v6, v9}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v6

    if-nez v6, :cond_19

    const-string v6, "instrumental"

    invoke-virtual {v0, v6, v9}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v6

    if-eqz v6, :cond_1b

    :cond_19
    move-object v4, v0

    :cond_1a
    move-object v13, v2

    move-object v0, v3

    goto :goto_e

    :cond_1b
    if-eqz v0, :cond_1a

    move-object v13, v2

    :cond_1c
    :goto_e
    if-nez v4, :cond_1d

    if-nez v0, :cond_1e

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    const-string v2, "found"

    invoke-virtual {v0, v2, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    move-result-object v0

    const-string v2, "provider"

    const-string v3, "lrclib"

    invoke-virtual {v0, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    const-string v2, "reason"

    const-string v3, "not_found"

    invoke-virtual {v0, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    goto :goto_f

    :cond_1d
    move-object v0, v4

    :cond_1e
    :goto_f
    const-string v2, "found"

    invoke-virtual {v0, v2, v9}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_1f

    const-wide/32 v2, 0x1499700

    :goto_10
    move-wide/from16 v17, v2

    goto :goto_11

    :cond_1f
    const-wide/32 v2, 0x1b7740

    goto :goto_10

    :goto_11
    iget-object v2, v13, Lcom/ar/music/app/data/remote/LrcLibClient;->cache:Ljava/util/HashMap;

    monitor-enter v2

    :try_start_1
    iget-object v3, v13, Lcom/ar/music/app/data/remote/LrcLibClient;->cache:Ljava/util/HashMap;

    new-instance v4, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v15

    move-object v14, v4

    move-object/from16 v19, v0

    invoke-direct/range {v14 .. v19}, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;-><init>(JJLorg/json/JSONObject;)V

    invoke-interface {v3, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v3, v13, Lcom/ar/music/app/data/remote/LrcLibClient;->cache:Ljava/util/HashMap;

    invoke-virtual {v3}, Ljava/util/HashMap;->size()I

    move-result v3

    const/16 v4, 0x190

    if-le v3, v4, :cond_21

    iget-object v3, v13, Lcom/ar/music/app/data/remote/LrcLibClient;->cache:Ljava/util/HashMap;

    invoke-virtual {v3}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object v3

    const-string v4, "<get-entries>(...)"

    invoke-static {v4, v3}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v3, Ljava/lang/Iterable;

    new-instance v4, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$lambda$6$$inlined$sortedBy$1;

    invoke-direct {v4}, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$lambda$6$$inlined$sortedBy$1;-><init>()V

    invoke-static {v3, v4}, Lr2/l;->T(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v3

    const/16 v4, 0x64

    invoke-static {v3, v4}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v3

    new-instance v4, Ljava/util/ArrayList;

    const/16 v5, 0xa

    invoke-static {v3, v5}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_12
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_20

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map$Entry;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_12

    :catchall_1
    move-exception v0

    goto :goto_14

    :cond_20
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_13
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_21

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    iget-object v5, v13, Lcom/ar/music/app/data/remote/LrcLibClient;->cache:Ljava/util/HashMap;

    invoke-virtual {v5, v4}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_13

    :cond_21
    monitor-exit v2

    return-object v0

    :goto_14
    monitor-exit v2

    throw v0

    :goto_15
    monitor-exit v8

    throw v0
.end method

.method public final parseLrc$app_release(Ljava/lang/String;)Ljava/util/List;
    .locals 23
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;",
            ">;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const/4 v2, 0x0

    if-eqz v1, :cond_18

    invoke-static/range {p1 .. p1}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_0

    goto/16 :goto_c

    :cond_0
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    sget-object v4, Lcom/ar/music/app/data/remote/LrcLibClient;->LINE_BREAK:LN2/l;

    invoke-virtual {v4, v1}, LN2/l;->f(Ljava/lang/String;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    const-wide/16 v6, 0x0

    :cond_2
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    const/4 v9, 0x0

    const/4 v10, 0x1

    if-eqz v8, :cond_a

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-static {v8}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v11

    if-nez v11, :cond_3

    goto :goto_0

    :cond_3
    sget-object v11, Lcom/ar/music/app/data/remote/LrcLibClient;->META_TAG:LN2/l;

    invoke-virtual {v11, v8}, LN2/l;->a(Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_4

    sget-object v11, Lcom/ar/music/app/data/remote/LrcLibClient;->OFFSET_TAG:LN2/l;

    invoke-virtual {v11, v9, v8}, LN2/l;->b(ILjava/lang/String;)LN2/i;

    move-result-object v8

    if-eqz v8, :cond_2

    invoke-virtual {v8}, LN2/i;->a()Ljava/util/List;

    move-result-object v6

    check-cast v6, LN2/h;

    invoke-virtual {v6, v10}, LN2/h;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-static {v6}, LN2/v;->u0(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v6

    if-eqz v6, :cond_1

    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    goto :goto_0

    :cond_4
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    sget-object v12, Lcom/ar/music/app/data/remote/LrcLibClient;->LINE_TS:LN2/l;

    invoke-static {v12, v8}, LN2/l;->c(LN2/l;Ljava/lang/String;)LM2/i;

    move-result-object v12

    new-instance v13, LM2/h;

    invoke-direct {v13, v12}, LM2/h;-><init>(LM2/i;)V

    :goto_1
    invoke-virtual {v13}, LM2/h;->hasNext()Z

    move-result v12

    const-string v14, "substring(...)"

    if-eqz v12, :cond_7

    invoke-virtual {v13}, LM2/h;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LN2/i;

    invoke-virtual {v12}, LN2/i;->b()LK2/d;

    move-result-object v15

    iget v15, v15, LK2/b;->d:I

    if-le v15, v9, :cond_5

    invoke-virtual {v12}, LN2/i;->b()LK2/d;

    move-result-object v15

    iget v15, v15, LK2/b;->d:I

    invoke-virtual {v8, v9, v15}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v15

    invoke-static {v14, v15}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v15}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v15

    invoke-virtual {v15}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v15}, Ljava/lang/String;->length()I

    move-result v15

    if-lez v15, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {v12}, LN2/i;->a()Ljava/util/List;

    move-result-object v9

    check-cast v9, LN2/h;

    invoke-virtual {v9, v10}, LN2/h;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    invoke-virtual {v12}, LN2/i;->a()Ljava/util/List;

    move-result-object v14

    check-cast v14, LN2/h;

    const/4 v15, 0x2

    invoke-virtual {v14, v15}, LN2/h;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/String;

    invoke-virtual {v12}, LN2/i;->a()Ljava/util/List;

    move-result-object v15

    const/4 v4, 0x3

    check-cast v15, LN2/h;

    invoke-virtual {v15, v4}, LN2/h;->get(I)Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    if-lez v5, :cond_6

    goto :goto_2

    :cond_6
    move-object v4, v2

    :goto_2
    check-cast v4, Ljava/lang/String;

    invoke-direct {v0, v9, v14, v4}, Lcom/ar/music/app/data/remote/LrcLibClient;->tsToMs(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-virtual {v11, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v12}, LN2/i;->b()LK2/d;

    move-result-object v4

    iget v4, v4, LK2/b;->e:I

    add-int/lit8 v9, v4, 0x1

    goto :goto_1

    :cond_7
    :goto_3
    invoke-virtual {v11}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_2

    invoke-virtual {v8, v9}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v4

    invoke-static {v14, v4}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {v0, v4}, Lcom/ar/music/app/data/remote/LrcLibClient;->parseWords(Ljava/lang/String;)Lq2/i;

    move-result-object v4

    iget-object v5, v4, Lq2/i;->d:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    iget-object v4, v4, Lq2/i;->e:Ljava/lang/Object;

    check-cast v4, Ljava/util/List;

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v8

    if-nez v8, :cond_8

    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v8

    if-nez v8, :cond_2

    :cond_8
    invoke-virtual {v11}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_4
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_2

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->longValue()J

    move-result-wide v9

    new-instance v11, Ljava/util/ArrayList;

    const/16 v12, 0xa

    invoke-static {v4, v12}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v12

    invoke-direct {v11, v12}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :goto_5
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_9

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    move-object/from16 v16, v13

    check-cast v16, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;

    invoke-virtual/range {v16 .. v16}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->getStartMs()J

    move-result-wide v13

    sub-long v17, v13, v6

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x6

    const/16 v22, 0x0

    invoke-static/range {v16 .. v22}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->copy$default(Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;JLjava/lang/Long;Ljava/lang/String;ILjava/lang/Object;)Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;

    move-result-object v13

    invoke-virtual {v11, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_9
    invoke-static {v11}, Lr2/l;->Z(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v21

    new-instance v11, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;

    sub-long v17, v9, v6

    const/16 v19, 0x0

    move-object/from16 v16, v11

    move-object/from16 v20, v5

    invoke-direct/range {v16 .. v21}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;-><init>(JLjava/lang/Long;Ljava/lang/String;Ljava/util/List;)V

    invoke-virtual {v3, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_a
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_b

    return-object v2

    :cond_b
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-le v1, v10, :cond_c

    new-instance v1, Lcom/ar/music/app/data/remote/LrcLibClient$parseLrc$$inlined$sortBy$1;

    invoke-direct {v1}, Lcom/ar/music/app/data/remote/LrcLibClient$parseLrc$$inlined$sortBy$1;-><init>()V

    invoke-static {v3, v1}, Lr2/q;->A(Ljava/util/List;Ljava/util/Comparator;)V

    :cond_c
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_d
    :goto_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_f

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;

    invoke-static {v1}, Lr2/l;->O(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;

    if-eqz v5, :cond_e

    invoke-virtual {v5}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->getStartMs()J

    move-result-wide v6

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->getStartMs()J

    move-result-wide v10

    cmp-long v6, v6, v10

    if-nez v6, :cond_e

    invoke-virtual {v5}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->getText()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->getText()Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_d

    :cond_e
    new-instance v5, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->getStartMs()J

    move-result-wide v6

    const-wide/16 v10, 0x0

    invoke-static {v10, v11, v6, v7}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v6

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->getText()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->getWords()Ljava/util/List;

    move-result-object v4

    invoke-static {v4}, Lr2/l;->Z(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v15

    const/4 v13, 0x0

    move-object v10, v5

    move-wide v11, v6

    invoke-direct/range {v10 .. v15}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;-><init>(JLjava/lang/Long;Ljava/lang/String;Ljava/util/List;)V

    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_f
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_10

    return-object v2

    :cond_10
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v3

    move v4, v9

    :cond_11
    :goto_7
    if-ge v4, v3, :cond_17

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;

    add-int/lit8 v4, v4, 0x1

    invoke-static {v4, v1}, Lr2/l;->J(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;

    if-eqz v6, :cond_12

    invoke-virtual {v6}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->getStartMs()J

    move-result-wide v6

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    goto :goto_8

    :cond_12
    move-object v6, v2

    :goto_8
    invoke-virtual {v5}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->getWords()Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_15

    invoke-virtual {v5}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->getWords()Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/Collection;->size()I

    move-result v7

    move v8, v9

    :goto_9
    if-ge v8, v7, :cond_14

    invoke-virtual {v5}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->getWords()Ljava/util/List;

    move-result-object v10

    invoke-interface {v10, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;

    invoke-virtual {v5}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->getWords()Ljava/util/List;

    move-result-object v11

    add-int/lit8 v8, v8, 0x1

    invoke-static {v8, v11}, Lr2/l;->J(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;

    invoke-virtual {v10}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->getStartMs()J

    move-result-wide v12

    const-wide/16 v14, 0x0

    invoke-static {v14, v15, v12, v13}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v12

    invoke-virtual {v10, v12, v13}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->setStartMs(J)V

    if-eqz v11, :cond_13

    invoke-virtual {v11}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->getStartMs()J

    move-result-wide v11

    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v11

    goto :goto_a

    :cond_13
    move-object v11, v6

    :goto_a
    invoke-virtual {v10, v11}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->setEndMs(Ljava/lang/Long;)V

    goto :goto_9

    :cond_14
    const-wide/16 v14, 0x0

    invoke-virtual {v5}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->getWords()Ljava/util/List;

    move-result-object v7

    invoke-static {v7}, Lr2/l;->N(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;

    if-nez v6, :cond_16

    invoke-virtual {v7}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->getEndMs()Ljava/lang/Long;

    move-result-object v8

    if-eqz v8, :cond_16

    invoke-virtual {v7}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->getEndMs()Ljava/lang/Long;

    move-result-object v6

    goto :goto_b

    :cond_15
    const-wide/16 v14, 0x0

    :cond_16
    :goto_b
    invoke-virtual {v5, v6}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->setEndMs(Ljava/lang/Long;)V

    invoke-virtual {v5}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->getEndMs()Ljava/lang/Long;

    move-result-object v6

    if-eqz v6, :cond_11

    invoke-virtual {v5}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->getEndMs()Ljava/lang/Long;

    move-result-object v6

    invoke-static {v6}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    invoke-virtual {v5}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->getStartMs()J

    move-result-wide v10

    cmp-long v6, v6, v10

    if-gtz v6, :cond_11

    invoke-virtual {v5, v2}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->setEndMs(Ljava/lang/Long;)V

    goto/16 :goto_7

    :cond_17
    return-object v1

    :cond_18
    :goto_c
    return-object v2
.end method
