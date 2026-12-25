.class public final Lcom/ar/music/app/data/remote/StreamResolver;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ar/music/app/data/remote/StreamResolver$App;,
        Lcom/ar/music/app/data/remote/StreamResolver$Companion;,
        Lcom/ar/music/app/data/remote/StreamResolver$Refused;,
        Lcom/ar/music/app/data/remote/StreamResolver$Visitor;
    }
.end annotation


# static fields
.field public static final $stable:I

.field private static final API:Ljava/lang/String; = "https://www.youtube.com/youtubei/v1"

.field public static final Companion:Lcom/ar/music/app/data/remote/StreamResolver$Companion;

.field private static final EXPIRY_MARGIN_MS:J = 0xea60L

.field private static final JSON_MEDIA_TYPE:Lh3/q;

.field private static final REFUSED_MS:J = 0x927c0L

.field private static final REGION_RE:LN2/l;

.field private static final VIDEO_ID_RE:LN2/l;

.field private static final VISITOR_TTL_MS:J = 0x1499700L


# instance fields
.field private final apps:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/StreamResolver$App;",
            ">;"
        }
    .end annotation
.end field

.field private final client:Lh3/s;

.field private volatile lastServed:Ljava/lang/String;

.field private final refused:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "Lcom/ar/music/app/data/remote/StreamResolver$Refused;",
            ">;"
        }
    .end annotation
.end field

.field private final resolved:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "Lcom/ar/music/app/data/remote/ResolvedStream;",
            ">;"
        }
    .end annotation
.end field

.field private final servedVia:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final visitors:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "Lcom/ar/music/app/data/remote/StreamResolver$Visitor;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/ar/music/app/data/remote/StreamResolver$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ar/music/app/data/remote/StreamResolver$Companion;-><init>(LE2/g;)V

    sput-object v0, Lcom/ar/music/app/data/remote/StreamResolver;->Companion:Lcom/ar/music/app/data/remote/StreamResolver$Companion;

    const/16 v0, 0x8

    sput v0, Lcom/ar/music/app/data/remote/StreamResolver;->$stable:I

    new-instance v0, LN2/l;

    const-string v1, "^[A-Za-z0-9_-]{11}$"

    invoke-direct {v0, v1}, LN2/l;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/ar/music/app/data/remote/StreamResolver;->VIDEO_ID_RE:LN2/l;

    new-instance v0, LN2/l;

    const-string v1, "^[A-Za-z]{2}$"

    invoke-direct {v0, v1}, LN2/l;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/ar/music/app/data/remote/StreamResolver;->REGION_RE:LN2/l;

    sget-object v0, Lh3/q;->c:Ljava/util/regex/Pattern;

    const-string v0, "application/json; charset=utf-8"

    invoke-static {v0}, Lr2/x;->i(Ljava/lang/String;)Lh3/q;

    move-result-object v0

    sput-object v0, Lcom/ar/music/app/data/remote/StreamResolver;->JSON_MEDIA_TYPE:Lh3/q;

    return-void
.end method

.method public constructor <init>(Lh3/s;)V
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "client"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, Lcom/ar/music/app/data/remote/StreamResolver;->client:Lh3/s;

    new-instance v1, Lcom/ar/music/app/data/remote/StreamResolver$App;

    new-instance v2, Lq2/i;

    const-string v9, "deviceMake"

    const-string v10, "Apple"

    invoke-direct {v2, v9, v10}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, Lq2/i;

    const-string v11, "deviceModel"

    const-string v4, "RealityDevice14,1"

    invoke-direct {v3, v11, v4}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v4, Lq2/i;

    const-string v12, "osName"

    const-string v5, "visionOS"

    invoke-direct {v4, v12, v5}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v5, Lq2/i;

    const-string v13, "osVersion"

    const-string v6, "25.6.0.23O471"

    invoke-direct {v5, v13, v6}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v3, v4, v5}, [Lq2/i;

    move-result-object v2

    invoke-static {v2}, Lr2/x;->m([Lq2/i;)Ljava/util/LinkedHashMap;

    move-result-object v8

    const-string v4, "VISIONOS"

    const/16 v5, 0x65

    const-string v6, "1.02"

    const-string v7, "com.google.visionos.youtube/1.02(RealityDevice14,1; U; CPU visionOS 25_6_0 like Mac OS X; US)"

    move-object v3, v1

    invoke-direct/range {v3 .. v8}, Lcom/ar/music/app/data/remote/StreamResolver$App;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    new-instance v2, Lcom/ar/music/app/data/remote/StreamResolver$App;

    new-instance v3, Lq2/i;

    invoke-direct {v3, v9, v10}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v4, Lq2/i;

    const-string v5, "iPhone16,2"

    invoke-direct {v4, v11, v5}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v5, Lq2/i;

    const-string v6, "iPhone"

    invoke-direct {v5, v12, v6}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v6, Lq2/i;

    const-string v7, "18.7.2.22H124"

    invoke-direct {v6, v13, v7}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v3, v4, v5, v6}, [Lq2/i;

    move-result-object v3

    invoke-static {v3}, Lr2/x;->m([Lq2/i;)Ljava/util/LinkedHashMap;

    move-result-object v19

    const-string v15, "IOS"

    const/16 v16, 0x5

    const-string v17, "21.03.2"

    const-string v18, "com.google.ios.youtube/21.03.2(iPhone16,2; U; CPU iOS 18_7_2 like Mac OS X; US)"

    move-object v14, v2

    invoke-direct/range {v14 .. v19}, Lcom/ar/music/app/data/remote/StreamResolver$App;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    new-instance v10, Lcom/ar/music/app/data/remote/StreamResolver$App;

    new-instance v3, Lq2/i;

    const-string v4, "Oculus"

    invoke-direct {v3, v9, v4}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v4, Lq2/i;

    const-string v5, "Quest 3"

    invoke-direct {v4, v11, v5}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v5, 0x20

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    new-instance v6, Lq2/i;

    const-string v7, "androidSdkVersion"

    invoke-direct {v6, v7, v5}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v5, Lq2/i;

    const-string v7, "Android"

    invoke-direct {v5, v12, v7}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v7, Lq2/i;

    const-string v8, "12L"

    invoke-direct {v7, v13, v8}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v3, v4, v6, v5, v7}, [Lq2/i;

    move-result-object v3

    invoke-static {v3}, Lr2/x;->m([Lq2/i;)Ljava/util/LinkedHashMap;

    move-result-object v8

    const-string v4, "ANDROID_VR"

    const/16 v5, 0x1c

    const-string v6, "1.65.10"

    const-string v7, "com.google.android.apps.youtube.vr.oculus/1.65.10 (Linux; U; Android 12L; eureka-user Build/SQ3A.220605.009.A1) gzip"

    move-object v3, v10

    invoke-direct/range {v3 .. v8}, Lcom/ar/music/app/data/remote/StreamResolver$App;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    filled-new-array {v1, v2, v10}, [Lcom/ar/music/app/data/remote/StreamResolver$App;

    move-result-object v1

    invoke-static {v1}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    iput-object v1, v0, Lcom/ar/music/app/data/remote/StreamResolver;->apps:Ljava/util/List;

    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v1, v0, Lcom/ar/music/app/data/remote/StreamResolver;->visitors:Ljava/util/concurrent/ConcurrentHashMap;

    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v1, v0, Lcom/ar/music/app/data/remote/StreamResolver;->resolved:Ljava/util/concurrent/ConcurrentHashMap;

    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v1, v0, Lcom/ar/music/app/data/remote/StreamResolver;->servedVia:Ljava/util/concurrent/ConcurrentHashMap;

    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v1, v0, Lcom/ar/music/app/data/remote/StreamResolver;->refused:Ljava/util/concurrent/ConcurrentHashMap;

    return-void
.end method

.method public static synthetic a(LE2/s;Lcom/ar/music/app/data/remote/StreamResolver;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/ar/music/app/data/remote/StreamResolver;->serves$lambda$37(LE2/s;Lcom/ar/music/app/data/remote/StreamResolver;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private final itagString(Lorg/json/JSONObject;)Ljava/lang/String;
    .locals 1

    const-string v0, "itag"

    invoke-static {p1, v0}, Lcom/ar/music/app/data/remote/StreamResolverKt;->optLongOrNull(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Long;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_1

    :cond_0
    const-string p1, "null"

    :cond_1
    return-object p1
.end method

.method private final notFound()Lcom/ar/music/app/data/remote/StreamOutcome;
    .locals 9

    new-instance v0, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    new-instance v8, Lcom/ar/music/app/data/remote/StreamFailure;

    const/16 v6, 0xe

    const/4 v7, 0x0

    const-string v2, "not_found"

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v1, v8

    invoke-direct/range {v1 .. v7}, Lcom/ar/music/app/data/remote/StreamFailure;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;ILE2/g;)V

    invoke-direct {v0, v8}, Lcom/ar/music/app/data/remote/StreamOutcome$Err;-><init>(Lcom/ar/music/app/data/remote/StreamFailure;)V

    return-object v0
.end method

.method private final playableStream(Lorg/json/JSONObject;Lcom/ar/music/app/data/remote/StreamResolver$App;Ljava/lang/String;)Lcom/ar/music/app/data/remote/ResolvedStream;
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "url"

    invoke-static {v1, v2}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v2, "mimeType"

    invoke-static {v1, v2}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "contentLength"

    invoke-static {v1, v3}, Lcom/ar/music/app/data/remote/StreamResolverKt;->optLongOrNull(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v3

    if-nez v3, :cond_0

    const-string v3, "clen"

    invoke-direct {v0, v5, v3}, Lcom/ar/music/app/data/remote/StreamResolver;->queryLong(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v3

    :cond_0
    move-object v11, v3

    const-string v3, "expire"

    invoke-direct {v0, v5, v3}, Lcom/ar/music/app/data/remote/StreamResolver;->queryLong(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v3

    const-string v4, "opus"

    const/4 v6, 0x0

    invoke-static {v2, v4, v6}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v7

    const/4 v8, 0x0

    if-eqz v7, :cond_1

    :goto_0
    move-object v9, v4

    goto :goto_1

    :cond_1
    const-string v4, "mp4"

    invoke-static {v2, v4, v6}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    if-eqz v4, :cond_3

    const-string v4, "mp4a.40.5"

    invoke-static {v2, v4, v6}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    if-eqz v4, :cond_2

    const-string v4, "aac-he"

    goto :goto_0

    :cond_2
    const-string v4, "aac"

    goto :goto_0

    :cond_3
    move-object v9, v8

    :goto_1
    const-string v4, "bitrate"

    invoke-static {v1, v4}, Lcom/ar/music/app/data/remote/StreamResolverKt;->optDoubleOrNull(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Double;

    move-result-object v4

    if-eqz v4, :cond_4

    invoke-virtual {v4}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v6

    const-wide v12, 0x408f400000000000L    # 1000.0

    div-double/2addr v6, v12

    invoke-static {v6, v7}, LG2/a;->G(D)I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    move-object v10, v4

    goto :goto_2

    :cond_4
    move-object v10, v8

    :goto_2
    const-string v4, "audioSampleRate"

    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    if-eqz v4, :cond_6

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, LN2/u;->k0(Ljava/lang/String;)Ljava/lang/Double;

    move-result-object v4

    if-eqz v4, :cond_5

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v6

    double-to-int v4, v6

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    goto :goto_3

    :cond_5
    move-object v4, v8

    :goto_3
    move-object v12, v4

    goto :goto_4

    :cond_6
    move-object v12, v8

    :goto_4
    const-string v4, "itag"

    invoke-static {v1, v4}, Lcom/ar/music/app/data/remote/StreamResolverKt;->optLongOrNull(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v1

    if-eqz v1, :cond_7

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    long-to-int v1, v6

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    move-object v13, v1

    goto :goto_5

    :cond_7
    move-object v13, v8

    :goto_5
    new-instance v1, Lcom/ar/music/app/data/remote/ResolvedStream;

    invoke-virtual/range {p2 .. p2}, Lcom/ar/music/app/data/remote/StreamResolver$App;->getUserAgent()Ljava/lang/String;

    move-result-object v6

    const/16 v4, 0x3b

    invoke-static {v2, v4}, LN2/o;->Y0(Ljava/lang/String;C)Ljava/lang/String;

    move-result-object v7

    if-eqz v3, :cond_8

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    const-wide/16 v14, 0x3e8

    mul-long/2addr v2, v14

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    goto :goto_6

    :cond_8
    move-object v2, v8

    :goto_6
    invoke-virtual/range {p2 .. p2}, Lcom/ar/music/app/data/remote/StreamResolver$App;->getName()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ":"

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v14

    move-object v3, v1

    move-object/from16 v4, p3

    move-object v8, v9

    move-object v9, v10

    move-object v10, v12

    move-object v12, v2

    invoke-direct/range {v3 .. v14}, Lcom/ar/music/app/data/remote/ResolvedStream;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;)V

    return-object v1
.end method

.method private final probeRange(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 3

    new-instance v0, LD0/p;

    invoke-direct {v0}, LD0/p;-><init>()V

    invoke-virtual {v0, p1}, LD0/p;->q(Ljava/lang/String;)V

    const-string p1, "User-Agent"

    invoke-virtual {v0, p1, p2}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "bytes="

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "Range"

    invoke-virtual {v0, p2, p1}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "GET"

    const/4 p2, 0x0

    invoke-virtual {v0, p1, p2}, LD0/p;->p(Ljava/lang/String;LF0/f;)V

    invoke-virtual {v0}, LD0/p;->h()Lh3/u;

    move-result-object p1

    iget-object p3, p0, Lcom/ar/music/app/data/remote/StreamResolver;->client:Lh3/s;

    invoke-virtual {p3, p1}, Lh3/s;->a(Lh3/u;)Ll3/h;

    move-result-object p1

    sget-object p3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    iget-object v0, p1, Ll3/h;->g:Ll3/g;

    const-wide/16 v1, 0x8

    invoke-virtual {v0, v1, v2, p3}, Lu3/L;->g(JLjava/util/concurrent/TimeUnit;)Lu3/L;

    const/4 p3, 0x0

    :try_start_0
    invoke-virtual {p1}, Ll3/h;->e()Lh3/w;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    invoke-virtual {p1}, Lh3/w;->c()Z

    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    if-nez v0, :cond_0

    move v0, p3

    goto :goto_2

    :cond_0
    :try_start_2
    iget-object v0, p1, Lh3/w;->j:LH1/n;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LH1/n;->i()Lu3/j;

    move-result-object v0

    invoke-interface {v0}, Lu3/j;->Q()Ljava/io/InputStream;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    const/4 v1, 0x2

    :try_start_3
    new-array v1, v1, [B

    invoke-virtual {v0, v1}, Ljava/io/InputStream;->read([B)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    invoke-static {v0, p2}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_0

    :catchall_1
    move-exception v1

    :try_start_5
    throw v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :catchall_2
    move-exception v2

    :try_start_6
    invoke-static {v0, v1}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :goto_0
    :try_start_7
    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    :cond_1
    :goto_1
    const/4 v0, 0x1

    :goto_2
    :try_start_8
    invoke-static {p1, p2}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_0

    move p3, v0

    goto :goto_3

    :catchall_3
    move-exception p2

    :try_start_9
    throw p2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    :catchall_4
    move-exception v0

    :try_start_a
    invoke-static {p1, p2}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v0
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_0

    :catch_0
    :goto_3
    return p3
.end method

.method private final queryLong(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Long;
    .locals 6

    const/4 v0, 0x0

    const/4 v1, 0x1

    const/16 v2, 0x3f

    const-string v3, ""

    invoke-static {p1, v2, v3}, LN2/o;->V0(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    const/4 v3, 0x0

    if-nez v2, :cond_0

    return-object v3

    :cond_0
    new-array v2, v1, [C

    const/16 v4, 0x26

    aput-char v4, v2, v0

    invoke-static {p1, v2}, LN2/o;->S0(Ljava/lang/String;[C)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v2, v0, v4}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p1

    add-int/2addr p1, v1

    invoke-virtual {v2, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    const-string p2, "substring(...)"

    invoke-static {p2, p1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p1}, LN2/u;->k0(Ljava/lang/String;)Ljava/lang/Double;

    move-result-object p2

    if-nez p2, :cond_3

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    if-nez p1, :cond_2

    const-wide/16 p1, 0x0

    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p2

    goto :goto_0

    :cond_2
    move-object p2, v3

    :cond_3
    :goto_0
    if-eqz p2, :cond_4

    invoke-virtual {p2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide p1

    double-to-long p1, p1

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    :cond_4
    return-object v3
.end method

.method public static synthetic resolve$default(Lcom/ar/music/app/data/remote/StreamResolver;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)Lcom/ar/music/app/data/remote/StreamOutcome;
    .locals 0

    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    const-string p3, "US"

    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ar/music/app/data/remote/StreamResolver;->resolve(Ljava/lang/String;ZLjava/lang/String;)Lcom/ar/music/app/data/remote/StreamOutcome;

    move-result-object p0

    return-object p0
.end method

.method private final serves(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Z
    .locals 10

    new-instance v6, LE2/s;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    new-instance v7, Ljava/lang/Thread;

    new-instance v8, Landroidx/media3/exoplayer/audio/h;

    const/4 v5, 0x1

    move-object v0, v8

    move-object v1, v6

    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/audio/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    const-string v0, "ar-stream-probe"

    invoke-direct {v7, v8, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    invoke-virtual {v7}, Ljava/lang/Thread;->start()V

    const/4 v0, 0x1

    if-eqz p3, :cond_0

    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    const-wide/16 v3, 0x2

    cmp-long v1, v1, v3

    if-lez v1, :cond_0

    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    const/4 v3, 0x2

    int-to-long v3, v3

    sub-long/2addr v1, v3

    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    const-wide/16 v8, 0x1

    sub-long/2addr v3, v8

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p3, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, "-"

    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-direct {p0, p1, p2, p3}, Lcom/ar/music/app/data/remote/StreamResolver;->probeRange(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    goto :goto_0

    :cond_0
    move p1, v0

    :goto_0
    const-wide/16 p2, 0x2134

    :try_start_0
    invoke-virtual {v7, p2, p3}, Ljava/lang/Thread;->join(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p2

    invoke-static {p2}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_1
    iget-boolean p2, v6, LE2/s;->d:Z

    if-eqz p2, :cond_1

    if-eqz p1, :cond_1

    goto :goto_2

    :cond_1
    const/4 v0, 0x0

    :goto_2
    return v0
.end method

.method private static final serves$lambda$37(LE2/s;Lcom/ar/music/app/data/remote/StreamResolver;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, "0-"

    invoke-direct {p1, p2, p3, v0}, Lcom/ar/music/app/data/remote/StreamResolver;->probeRange(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    iput-boolean p1, p0, LE2/s;->d:Z

    return-void
.end method

.method private final tryApp(Lcom/ar/music/app/data/remote/StreamResolver$App;Ljava/lang/String;ZLjava/lang/String;)Lcom/ar/music/app/data/remote/StreamOutcome;
    .locals 11

    invoke-direct {p0, p1}, Lcom/ar/music/app/data/remote/StreamResolver;->visitorFor(Lcom/ar/music/app/data/remote/StreamResolver$App;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/StreamResolver$App;->getName()Ljava/lang/String;

    move-result-object v2

    const-string v3, "clientName"

    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v2, "clientVersion"

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/StreamResolver$App;->getVersion()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/StreamResolver$App;->getDevice()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v1, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_0

    :cond_0
    const-string v2, "hl"

    const-string v3, "en"

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    sget-object v2, Lcom/ar/music/app/data/remote/StreamResolver;->REGION_RE:LN2/l;

    invoke-virtual {v2, p4}, LN2/l;->d(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_1

    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p4, v2}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p4

    const-string v2, "toUpperCase(...)"

    invoke-static {v2, p4}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    const-string p4, "US"

    :goto_1
    const-string v2, "gl"

    invoke-virtual {v1, v2, p4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    if-eqz v0, :cond_2

    const-string p4, "visitorData"

    invoke-virtual {v1, p4, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_2
    new-instance p4, Lorg/json/JSONObject;

    invoke-direct {p4}, Lorg/json/JSONObject;-><init>()V

    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    const-string v3, "client"

    invoke-virtual {v2, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    const-string v3, "lockedSafetyMode"

    const/4 v4, 0x0

    invoke-virtual {v1, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v3, "user"

    invoke-virtual {v2, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "context"

    invoke-virtual {p4, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "videoId"

    invoke-virtual {p4, v1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v2, "contentCheckOk"

    const/4 v3, 0x1

    invoke-virtual {p4, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v2, "racyCheckOk"

    invoke-virtual {p4, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    const-string v5, "html5Preference"

    const-string v6, "HTML5_PREF_WANTS"

    invoke-virtual {v3, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v5, "contentPlaybackContext"

    invoke-virtual {v2, v5, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v3, "playbackContext"

    invoke-virtual {p4, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    new-instance v2, LD0/p;

    invoke-direct {v2}, LD0/p;-><init>()V

    const-string v3, "https://www.youtube.com/youtubei/v1/player?prettyPrint=false"

    invoke-virtual {v2, v3}, LD0/p;->q(Ljava/lang/String;)V

    invoke-virtual {p4}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p4

    const-string v3, "toString(...)"

    invoke-static {v3, p4}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v3, Lcom/ar/music/app/data/remote/StreamResolver;->JSON_MEDIA_TYPE:Lh3/q;

    invoke-static {p4, v3}, Ld1/d;->g(Ljava/lang/String;Lh3/q;)LF0/f;

    move-result-object p4

    const-string v3, "POST"

    invoke-virtual {v2, v3, p4}, LD0/p;->p(Ljava/lang/String;LF0/f;)V

    const-string p4, "Content-Type"

    const-string v3, "application/json"

    invoke-virtual {v2, p4, v3}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-string p4, "User-Agent"

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/StreamResolver$App;->getUserAgent()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, p4, v3}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/StreamResolver$App;->getId()I

    move-result p4

    invoke-static {p4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p4

    const-string v3, "X-Youtube-Client-Name"

    invoke-virtual {v2, v3, p4}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-string p4, "X-Youtube-Client-Version"

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/StreamResolver$App;->getVersion()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, p4, v3}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    if-eqz v0, :cond_3

    const-string p4, "X-Goog-Visitor-Id"

    invoke-virtual {v2, p4, v0}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    :cond_3
    invoke-virtual {v2}, LD0/p;->h()Lh3/u;

    move-result-object p4

    iget-object v0, p0, Lcom/ar/music/app/data/remote/StreamResolver;->client:Lh3/s;

    invoke-virtual {v0, p4}, Lh3/s;->a(Lh3/u;)Ll3/h;

    move-result-object p4

    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    iget-object v2, p4, Ll3/h;->g:Ll3/g;

    const-wide/16 v5, 0xa

    invoke-virtual {v2, v5, v6, v0}, Lu3/L;->g(JLjava/util/concurrent/TimeUnit;)Lu3/L;

    :try_start_0
    invoke-virtual {p4}, Ll3/h;->e()Lh3/w;

    move-result-object p4
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    const/16 v0, 0x1ad

    const/4 v2, 0x0

    iget v3, p4, Lh3/w;->g:I

    if-ne v3, v0, :cond_6

    :try_start_1
    const-string p1, "Retry-After"

    invoke-static {p4, p1}, Lh3/w;->b(Lh3/w;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_4

    invoke-static {p1}, LN2/u;->k0(Ljava/lang/String;)Ljava/lang/Double;

    move-result-object p1

    goto :goto_2

    :catchall_0
    move-exception p1

    goto/16 :goto_17

    :cond_4
    move-object p1, v2

    :goto_2
    if-eqz p1, :cond_5

    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide p2

    invoke-static {p2, p3}, Ljava/lang/Double;->isInfinite(D)Z

    move-result v0

    if-nez v0, :cond_5

    invoke-static {p2, p3}, Ljava/lang/Double;->isNaN(D)Z

    move-result p2

    if-nez p2, :cond_5

    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide p1

    const/16 p3, 0x3e8

    int-to-double v0, p3

    mul-double/2addr p1, v0

    double-to-long p1, p1

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    move-object v6, p1

    goto :goto_3

    :cond_5
    move-object v6, v2

    :goto_3
    new-instance p1, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    new-instance p2, Lcom/ar/music/app/data/remote/StreamFailure;

    const-string v4, "rate_limited"

    const/4 v5, 0x0

    const/4 v7, 0x0

    const/16 v8, 0xa

    const/4 v9, 0x0

    move-object v3, p2

    invoke-direct/range {v3 .. v9}, Lcom/ar/music/app/data/remote/StreamFailure;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;ILE2/g;)V

    invoke-direct {p1, p2}, Lcom/ar/music/app/data/remote/StreamOutcome$Err;-><init>(Lcom/ar/music/app/data/remote/StreamFailure;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-static {p4, v2}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    return-object p1

    :cond_6
    :try_start_2
    invoke-virtual {p4}, Lh3/w;->c()Z

    move-result v0

    if-nez v0, :cond_7

    new-instance p1, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    new-instance p2, Lcom/ar/music/app/data/remote/StreamFailure;

    const-string v5, "server"

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x6

    const/4 v10, 0x0

    move-object v4, p2

    invoke-direct/range {v4 .. v10}, Lcom/ar/music/app/data/remote/StreamFailure;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;ILE2/g;)V

    invoke-direct {p1, p2}, Lcom/ar/music/app/data/remote/StreamOutcome$Err;-><init>(Lcom/ar/music/app/data/remote/StreamFailure;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-static {p4, v2}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    return-object p1

    :cond_7
    :try_start_3
    new-instance v0, Lorg/json/JSONObject;

    iget-object v3, p4, Lh3/w;->j:LH1/n;

    if-eqz v3, :cond_8

    invoke-virtual {v3}, LH1/n;->j()Ljava/lang/String;

    move-result-object v3

    goto :goto_4

    :cond_8
    move-object v3, v2

    :goto_4
    if-nez v3, :cond_9

    const-string v3, ""

    :cond_9
    invoke-direct {v0, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    const-string v3, "playabilityStatus"

    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v3

    if-eqz v3, :cond_a

    const-string v5, "status"

    invoke-static {v3, v5}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    goto :goto_5

    :cond_a
    move-object v5, v2

    :goto_5
    const-string v6, "ERROR"

    invoke-static {v5, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_b

    new-instance p1, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    new-instance p2, Lcom/ar/music/app/data/remote/StreamFailure;

    const-string v4, "not_found"

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v8, 0xe

    const/4 v9, 0x0

    const/4 v5, 0x0

    move-object v3, p2

    invoke-direct/range {v3 .. v9}, Lcom/ar/music/app/data/remote/StreamFailure;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;ILE2/g;)V

    invoke-direct {p1, p2}, Lcom/ar/music/app/data/remote/StreamOutcome$Err;-><init>(Lcom/ar/music/app/data/remote/StreamFailure;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    invoke-static {p4, v2}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    return-object p1

    :cond_b
    :try_start_5
    const-string v6, "OK"

    invoke-static {v5, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_11

    if-eqz v3, :cond_e

    const-string p1, "reason"

    invoke-static {v3, p1}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_e

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p2

    if-lez p2, :cond_c

    goto :goto_6

    :cond_c
    move-object p1, v2

    :goto_6
    if-nez p1, :cond_d

    goto :goto_8

    :cond_d
    :goto_7
    move-object v5, p1

    goto :goto_b

    :cond_e
    :goto_8
    if-eqz v5, :cond_10

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result p1

    if-lez p1, :cond_f

    goto :goto_9

    :cond_f
    move-object v5, v2

    :goto_9
    move-object p1, v5

    goto :goto_a

    :cond_10
    move-object p1, v2

    :goto_a
    if-nez p1, :cond_d

    const-string p1, "unplayable"

    goto :goto_7

    :goto_b
    new-instance p1, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    new-instance p2, Lcom/ar/music/app/data/remote/StreamFailure;

    const-string v4, "not_playable"

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v8, 0xc

    const/4 v9, 0x0

    move-object v3, p2

    invoke-direct/range {v3 .. v9}, Lcom/ar/music/app/data/remote/StreamFailure;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;ILE2/g;)V

    invoke-direct {p1, p2}, Lcom/ar/music/app/data/remote/StreamOutcome$Err;-><init>(Lcom/ar/music/app/data/remote/StreamFailure;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    invoke-static {p4, v2}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    return-object p1

    :cond_11
    :try_start_6
    const-string v3, "videoDetails"

    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v3

    if-eqz v3, :cond_12

    invoke-static {v3, v1}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_c

    :cond_12
    move-object v1, v2

    :goto_c
    if-eqz v1, :cond_14

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_13

    goto :goto_d

    :cond_13
    invoke-virtual {v1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_14

    new-instance p1, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    new-instance p2, Lcom/ar/music/app/data/remote/StreamFailure;

    const-string v4, "not_playable"

    const-string v5, "another video"

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v8, 0xc

    const/4 v9, 0x0

    move-object v3, p2

    invoke-direct/range {v3 .. v9}, Lcom/ar/music/app/data/remote/StreamFailure;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;ILE2/g;)V

    invoke-direct {p1, p2}, Lcom/ar/music/app/data/remote/StreamOutcome$Err;-><init>(Lcom/ar/music/app/data/remote/StreamFailure;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    invoke-static {p4, v2}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    return-object p1

    :cond_14
    :goto_d
    :try_start_7
    const-string v1, "streamingData"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    if-eqz v0, :cond_15

    const-string v1, "adaptiveFormats"

    invoke-static {v0, v1}, Lcom/ar/music/app/data/remote/JsonExtKt;->arr(Lorg/json/JSONObject;Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v0

    if-eqz v0, :cond_15

    invoke-static {v0}, Lcom/ar/music/app/data/remote/JsonExtKt;->objects(Lorg/json/JSONArray;)Ljava/util/List;

    move-result-object v0

    if-nez v0, :cond_16

    :cond_15
    sget-object v0, Lr2/t;->d:Lr2/t;

    :cond_16
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_17
    :goto_e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    const-string v5, "url"

    if-eqz v3, :cond_19

    :try_start_8
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v6, v3

    check-cast v6, Lorg/json/JSONObject;

    const-string v7, "mimeType"

    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v7

    instance-of v8, v7, Ljava/lang/String;

    if-eqz v8, :cond_18

    check-cast v7, Ljava/lang/String;

    goto :goto_f

    :cond_18
    move-object v7, v2

    :goto_f
    if-eqz v7, :cond_17

    const-string v8, "audio/"

    invoke-static {v7, v4, v8}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_17

    invoke-static {v6, v5}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    if-lez v5, :cond_17

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_e

    :cond_19
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1a
    :goto_10
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1e

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v6, v3

    check-cast v6, Lorg/json/JSONObject;

    const-string v7, "isDrc"

    invoke-virtual {v6, v7, v4}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v7

    if-eqz v7, :cond_1b

    goto :goto_10

    :cond_1b
    const-string v7, "xtags"

    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v6

    instance-of v7, v6, Ljava/lang/String;

    if-eqz v7, :cond_1c

    check-cast v6, Ljava/lang/String;

    goto :goto_11

    :cond_1c
    move-object v6, v2

    :goto_11
    if-eqz v6, :cond_1d

    sget-object v7, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v6, v7}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v6

    const-string v7, "toLowerCase(...)"

    invoke-static {v7, v6}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v7, "drc"

    invoke-static {v6, v7, v4}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v6

    if-nez v6, :cond_1a

    :cond_1d
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_10

    :cond_1e
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1f

    new-instance p1, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    new-instance p2, Lcom/ar/music/app/data/remote/StreamFailure;

    const-string v4, "not_playable"

    const-string v5, "no audio"

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v8, 0xc

    const/4 v9, 0x0

    move-object v3, p2

    invoke-direct/range {v3 .. v9}, Lcom/ar/music/app/data/remote/StreamFailure;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;ILE2/g;)V

    invoke-direct {p1, p2}, Lcom/ar/music/app/data/remote/StreamOutcome$Err;-><init>(Lcom/ar/music/app/data/remote/StreamFailure;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    invoke-static {p4, v2}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    return-object p1

    :cond_1f
    if-eqz p3, :cond_24

    :try_start_9
    new-instance p3, Lcom/ar/music/app/data/remote/StreamResolver$tryApp$lambda$25$$inlined$sortedBy$1;

    invoke-direct {p3}, Lcom/ar/music/app/data/remote/StreamResolver$tryApp$lambda$25$$inlined$sortedBy$1;-><init>()V

    invoke-static {v0, p3}, Lr2/l;->T(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object p3

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_20
    :goto_12
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_22

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Lorg/json/JSONObject;

    const-string v6, "bitrate"

    invoke-static {v4, v6}, Lcom/ar/music/app/data/remote/StreamResolverKt;->optDoubleOrNull(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Double;

    move-result-object v4

    if-eqz v4, :cond_21

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v6

    goto :goto_13

    :cond_21
    const-wide/16 v6, 0x0

    :goto_13
    const-wide v8, 0x40ed4c0000000000L    # 60000.0

    cmpl-double v4, v6, v8

    if-ltz v4, :cond_20

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_12

    :cond_22
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_23

    goto :goto_14

    :cond_23
    move-object p3, v0

    goto :goto_14

    :cond_24
    new-instance p3, Lcom/ar/music/app/data/remote/StreamResolver$tryApp$lambda$25$$inlined$compareByDescending$1;

    invoke-direct {p3}, Lcom/ar/music/app/data/remote/StreamResolver$tryApp$lambda$25$$inlined$compareByDescending$1;-><init>()V

    new-instance v1, Lcom/ar/music/app/data/remote/StreamResolver$tryApp$lambda$25$$inlined$thenByDescending$1;

    invoke-direct {v1, p3}, Lcom/ar/music/app/data/remote/StreamResolver$tryApp$lambda$25$$inlined$thenByDescending$1;-><init>(Ljava/util/Comparator;)V

    invoke-static {v0, v1}, Lr2/l;->T(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object p3

    :goto_14
    iget-object v0, p0, Lcom/ar/music/app/data/remote/StreamResolver;->refused:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p2}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ar/music/app/data/remote/StreamResolver$Refused;

    if-eqz v0, :cond_25

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    invoke-virtual {v0}, Lcom/ar/music/app/data/remote/StreamResolver$Refused;->getAt()J

    move-result-wide v6

    sub-long/2addr v3, v6

    const-wide/32 v6, 0x927c0

    cmp-long v1, v3, v6

    if-gez v1, :cond_25

    invoke-virtual {v0}, Lcom/ar/music/app/data/remote/StreamResolver$Refused;->getVideos()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Lr2/l;->b0(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v0

    goto :goto_15

    :cond_25
    sget-object v0, Lr2/v;->d:Lr2/v;

    :goto_15
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :cond_26
    :goto_16
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_27

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/StreamResolver$App;->getName()Ljava/lang/String;

    move-result-object v6

    invoke-direct {p0, v4}, Lcom/ar/music/app/data/remote/StreamResolver;->itagString(Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v4

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, ":"

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v0, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_26

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_16

    :cond_27
    const/4 p3, 0x2

    invoke-static {v1, p3}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object p3

    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :cond_28
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2a

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/json/JSONObject;

    invoke-static {v0, v5}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v3, "contentLength"

    invoke-static {v0, v3}, Lcom/ar/music/app/data/remote/StreamResolverKt;->optLongOrNull(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v3

    if-nez v3, :cond_29

    const-string v3, "clen"

    invoke-direct {p0, v1, v3}, Lcom/ar/music/app/data/remote/StreamResolver;->queryLong(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v3

    :cond_29
    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/StreamResolver$App;->getUserAgent()Ljava/lang/String;

    move-result-object v4

    invoke-direct {p0, v1, v4, v3}, Lcom/ar/music/app/data/remote/StreamResolver;->serves(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Z

    move-result v1

    if-eqz v1, :cond_28

    new-instance p3, Lcom/ar/music/app/data/remote/StreamOutcome$Ok;

    invoke-direct {p0, v0, p1, p2}, Lcom/ar/music/app/data/remote/StreamResolver;->playableStream(Lorg/json/JSONObject;Lcom/ar/music/app/data/remote/StreamResolver$App;Ljava/lang/String;)Lcom/ar/music/app/data/remote/ResolvedStream;

    move-result-object p1

    invoke-direct {p3, p1}, Lcom/ar/music/app/data/remote/StreamOutcome$Ok;-><init>(Lcom/ar/music/app/data/remote/ResolvedStream;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    invoke-static {p4, v2}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    return-object p3

    :cond_2a
    :try_start_a
    new-instance p1, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    new-instance p2, Lcom/ar/music/app/data/remote/StreamFailure;

    const-string v4, "not_playable"

    const-string v5, "refused"

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v8, 0xc

    const/4 v9, 0x0

    move-object v3, p2

    invoke-direct/range {v3 .. v9}, Lcom/ar/music/app/data/remote/StreamFailure;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;ILE2/g;)V

    invoke-direct {p1, p2}, Lcom/ar/music/app/data/remote/StreamOutcome$Err;-><init>(Lcom/ar/music/app/data/remote/StreamFailure;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    invoke-static {p4, v2}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    return-object p1

    :catch_0
    :try_start_b
    new-instance p1, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    new-instance p2, Lcom/ar/music/app/data/remote/StreamFailure;

    const-string v4, "server"

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v8, 0xe

    const/4 v9, 0x0

    const/4 v5, 0x0

    move-object v3, p2

    invoke-direct/range {v3 .. v9}, Lcom/ar/music/app/data/remote/StreamFailure;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;ILE2/g;)V

    invoke-direct {p1, p2}, Lcom/ar/music/app/data/remote/StreamOutcome$Err;-><init>(Lcom/ar/music/app/data/remote/StreamFailure;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    invoke-static {p4, v2}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    return-object p1

    :goto_17
    :try_start_c
    throw p1
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    :catchall_1
    move-exception p2

    invoke-static {p4, p1}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw p2

    :catch_1
    move-exception p1

    new-instance p2, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    new-instance p3, Lcom/ar/music/app/data/remote/StreamFailure;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const-string v1, "network"

    const/16 v5, 0xc

    const/4 v6, 0x0

    move-object v0, p3

    invoke-direct/range {v0 .. v6}, Lcom/ar/music/app/data/remote/StreamFailure;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;ILE2/g;)V

    invoke-direct {p2, p3}, Lcom/ar/music/app/data/remote/StreamOutcome$Err;-><init>(Lcom/ar/music/app/data/remote/StreamFailure;)V

    return-object p2

    :catch_2
    new-instance p1, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    new-instance p2, Lcom/ar/music/app/data/remote/StreamFailure;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const-string v1, "offline"

    const/4 v2, 0x0

    const/16 v5, 0xe

    const/4 v6, 0x0

    move-object v0, p2

    invoke-direct/range {v0 .. v6}, Lcom/ar/music/app/data/remote/StreamFailure;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;ILE2/g;)V

    invoke-direct {p1, p2}, Lcom/ar/music/app/data/remote/StreamOutcome$Err;-><init>(Lcom/ar/music/app/data/remote/StreamFailure;)V

    return-object p1
.end method

.method private final visitorFor(Lcom/ar/music/app/data/remote/StreamResolver$App;)Ljava/lang/String;
    .locals 6

    iget-object v0, p0, Lcom/ar/music/app/data/remote/StreamResolver;->visitors:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/StreamResolver$App;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ar/music/app/data/remote/StreamResolver$Visitor;

    if-eqz v0, :cond_0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-virtual {v0}, Lcom/ar/music/app/data/remote/StreamResolver$Visitor;->getAt()J

    move-result-wide v3

    sub-long/2addr v1, v3

    const-wide/32 v3, 0x1499700

    cmp-long v1, v1, v3

    if-gez v1, :cond_0

    invoke-virtual {v0}, Lcom/ar/music/app/data/remote/StreamResolver$Visitor;->getValue()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 v0, 0x0

    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    const-string v2, "clientName"

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/StreamResolver$App;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v2, "clientVersion"

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/StreamResolver$App;->getVersion()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/StreamResolver$App;->getDevice()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v1, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_0

    :cond_1
    const-string v2, "hl"

    const-string v3, "en"

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v2, "gl"

    const-string v3, "US"

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    const-string v3, "context"

    new-instance v4, Lorg/json/JSONObject;

    invoke-direct {v4}, Lorg/json/JSONObject;-><init>()V

    const-string v5, "client"

    invoke-virtual {v4, v5, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    new-instance v1, LD0/p;

    invoke-direct {v1}, LD0/p;-><init>()V

    const-string v3, "https://www.youtube.com/youtubei/v1/visitor_id?prettyPrint=false"

    invoke-virtual {v1, v3}, LD0/p;->q(Ljava/lang/String;)V

    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "toString(...)"

    invoke-static {v3, v2}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v3, Lcom/ar/music/app/data/remote/StreamResolver;->JSON_MEDIA_TYPE:Lh3/q;

    invoke-static {v2, v3}, Ld1/d;->g(Ljava/lang/String;Lh3/q;)LF0/f;

    move-result-object v2

    const-string v3, "POST"

    invoke-virtual {v1, v3, v2}, LD0/p;->p(Ljava/lang/String;LF0/f;)V

    const-string v2, "Content-Type"

    const-string v3, "application/json"

    invoke-virtual {v1, v2, v3}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, "User-Agent"

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/StreamResolver$App;->getUserAgent()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, "X-Youtube-Client-Name"

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/StreamResolver$App;->getId()I

    move-result v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, "X-Youtube-Client-Version"

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/StreamResolver$App;->getVersion()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1}, LD0/p;->h()Lh3/u;

    move-result-object v1

    iget-object v2, p0, Lcom/ar/music/app/data/remote/StreamResolver;->client:Lh3/s;

    invoke-virtual {v2, v1}, Lh3/s;->a(Lh3/u;)Ll3/h;

    move-result-object v1

    iget-object v2, v1, Ll3/h;->g:Ll3/g;

    sget-object v3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v4, 0x8

    invoke-virtual {v2, v4, v5, v3}, Lu3/L;->g(JLjava/util/concurrent/TimeUnit;)Lu3/L;

    invoke-virtual {v1}, Ll3/h;->e()Lh3/w;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    invoke-virtual {v1}, Lh3/w;->c()Z

    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-nez v2, :cond_2

    move-object v2, v0

    goto :goto_4

    :cond_2
    :try_start_2
    new-instance v2, Lorg/json/JSONObject;

    iget-object v3, v1, Lh3/w;->j:LH1/n;

    if-eqz v3, :cond_3

    invoke-virtual {v3}, LH1/n;->j()Ljava/lang/String;

    move-result-object v3

    goto :goto_1

    :catchall_0
    move-exception v2

    goto :goto_2

    :cond_3
    move-object v3, v0

    :goto_1
    if-nez v3, :cond_4

    const-string v3, ""

    :cond_4
    invoke-direct {v2, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v3, "responseContext"

    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    if-eqz v2, :cond_5

    const-string v3, "visitorData"

    invoke-static {v2, v3}, Lcom/ar/music/app/data/remote/JsonExtKt;->text(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_5

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-lez v3, :cond_5

    goto :goto_3

    :cond_5
    move-object v2, v0

    goto :goto_3

    :goto_2
    :try_start_3
    invoke-static {v2}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v2

    :goto_3
    instance-of v3, v2, Lq2/k;

    if-eqz v3, :cond_6

    move-object v2, v0

    :cond_6
    check-cast v2, Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_4
    :try_start_4
    invoke-static {v1, v0}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    if-eqz v2, :cond_7

    iget-object v1, p0, Lcom/ar/music/app/data/remote/StreamResolver;->visitors:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/StreamResolver$App;->getName()Ljava/lang/String;

    move-result-object p1

    new-instance v3, Lcom/ar/music/app/data/remote/StreamResolver$Visitor;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-direct {v3, v2, v4, v5}, Lcom/ar/music/app/data/remote/StreamResolver$Visitor;-><init>(Ljava/lang/String;J)V

    invoke-interface {v1, p1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    :cond_7
    move-object v0, v2

    goto :goto_5

    :catchall_1
    move-exception p1

    :try_start_5
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :catchall_2
    move-exception v2

    :try_start_6
    invoke-static {v1, p1}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v2
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    :catch_0
    :goto_5
    return-object v0
.end method


# virtual methods
.method public final forgetStream(Ljava/lang/String;)V
    .locals 8

    const-string v0, "videoId"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/ar/music/app/data/remote/StreamResolver;->resolved:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    const-string v1, "<get-keys>(...)"

    invoke-static {v1, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v0, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/4 v4, 0x0

    const-string v5, "|"

    if-eqz v3, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v6, v3

    check-cast v6, Ljava/lang/String;

    invoke-static {v6, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_1

    invoke-static {v6}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {p1, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v6, v4, v5}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_0

    :cond_1
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    iget-object v3, p0, Lcom/ar/music/app/data/remote/StreamResolver;->resolved:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v3, v2}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_3
    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iget-object v2, p0, Lcom/ar/music/app/data/remote/StreamResolver;->servedVia:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentHashMap;->keySet()Ljava/util/Set;

    move-result-object v2

    invoke-static {v1, v2}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v2, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_4
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v6, v3

    check-cast v6, Ljava/lang/String;

    invoke-static {v6}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {p1, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v6, v4, v7}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_4

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_5
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_6
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_7

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    iget-object v3, p0, Lcom/ar/music/app/data/remote/StreamResolver;->servedVia:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v3, v2}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-eqz v2, :cond_6

    invoke-interface {v0, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_7
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_9

    iget-object v1, p0, Lcom/ar/music/app/data/remote/StreamResolver;->refused:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ar/music/app/data/remote/StreamResolver$Refused;

    if-eqz v1, :cond_8

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-virtual {v1}, Lcom/ar/music/app/data/remote/StreamResolver$Refused;->getAt()J

    move-result-wide v4

    sub-long/2addr v2, v4

    const-wide/32 v4, 0x927c0

    cmp-long v2, v2, v4

    if-gez v2, :cond_8

    invoke-virtual {v1}, Lcom/ar/music/app/data/remote/StreamResolver$Refused;->getVideos()Ljava/util/Set;

    move-result-object v1

    goto :goto_4

    :cond_8
    new-instance v1, Ljava/util/LinkedHashSet;

    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    :goto_4
    iget-object v2, p0, Lcom/ar/music/app/data/remote/StreamResolver;->refused:Ljava/util/concurrent/ConcurrentHashMap;

    new-instance v3, Ljava/util/LinkedHashSet;

    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v3, v1}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    invoke-interface {v3, v0}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    new-instance v4, Lcom/ar/music/app/data/remote/StreamResolver$Refused;

    invoke-direct {v4, v3, v0, v1}, Lcom/ar/music/app/data/remote/StreamResolver$Refused;-><init>(Ljava/util/Set;J)V

    invoke-interface {v2, p1, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_9
    return-void
.end method

.method public final rangeBytesFor(Lcom/ar/music/app/data/remote/ResolvedStream;)I
    .locals 3

    const-string v0, "stream"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/high16 v0, 0x200000

    :try_start_0
    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/ResolvedStream;->getUrl()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    const-string v1, "c"

    invoke-virtual {p1, v1}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "ANDROID_VR"

    invoke-static {p1, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    if-eqz p1, :cond_0

    const-string v1, "TVHTML5_SIMPLY"

    const/4 v2, 0x0

    invoke-static {p1, v2, v1}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result p1

    const/4 v1, 0x1

    if-ne p1, v1, :cond_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    move p1, v0

    goto :goto_1

    :cond_1
    :goto_0
    const/high16 p1, 0x100000

    :goto_1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    :goto_2
    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object p1

    :goto_3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    instance-of v1, p1, Lq2/k;

    if-eqz v1, :cond_2

    move-object p1, v0

    :cond_2
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    return p1
.end method

.method public final resolve(Ljava/lang/String;ZLjava/lang/String;)Lcom/ar/music/app/data/remote/StreamOutcome;
    .locals 10

    const-string v0, "videoId"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "region"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v0, Lcom/ar/music/app/data/remote/StreamResolver;->VIDEO_ID_RE:LN2/l;

    invoke-virtual {v0, p1}, LN2/l;->d(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-direct {p0}, Lcom/ar/music/app/data/remote/StreamResolver;->notFound()Lcom/ar/music/app/data/remote/StreamOutcome;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "|"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/ar/music/app/data/remote/StreamResolver;->resolved:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ar/music/app/data/remote/ResolvedStream;

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Lcom/ar/music/app/data/remote/ResolvedStream;->getExpiresAtMs()Ljava/lang/Long;

    move-result-object v2

    if-eqz v2, :cond_2

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    sub-long/2addr v2, v4

    const-wide/32 v4, 0xea60

    cmp-long v2, v2, v4

    if-lez v2, :cond_1

    goto :goto_0

    :cond_1
    iget-object v1, p0, Lcom/ar/music/app/data/remote/StreamResolver;->resolved:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1, v0}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_2
    :goto_0
    new-instance p1, Lcom/ar/music/app/data/remote/StreamOutcome$Ok;

    invoke-direct {p1, v1}, Lcom/ar/music/app/data/remote/StreamOutcome$Ok;-><init>(Lcom/ar/music/app/data/remote/ResolvedStream;)V

    return-object p1

    :cond_3
    :goto_1
    iget-object v1, p0, Lcom/ar/music/app/data/remote/StreamResolver;->lastServed:Ljava/lang/String;

    iget-object v2, p0, Lcom/ar/music/app/data/remote/StreamResolver;->apps:Ljava/util/List;

    new-instance v3, Lcom/ar/music/app/data/remote/StreamResolver$resolve$$inlined$sortedBy$1;

    invoke-direct {v3, v1}, Lcom/ar/music/app/data/remote/StreamResolver$resolve$$inlined$sortedBy$1;-><init>(Ljava/lang/String;)V

    invoke-static {v2, v3}, Lr2/l;->T(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v1

    new-instance v9, Lcom/ar/music/app/data/remote/StreamFailure;

    const/16 v7, 0xe

    const/4 v8, 0x0

    const-string v3, "not_playable"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v2, v9

    invoke-direct/range {v2 .. v8}, Lcom/ar/music/app/data/remote/StreamFailure;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;ILE2/g;)V

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_4
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_b

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ar/music/app/data/remote/StreamResolver$App;

    invoke-direct {p0, v2, p1, p2, p3}, Lcom/ar/music/app/data/remote/StreamResolver;->tryApp(Lcom/ar/music/app/data/remote/StreamResolver$App;Ljava/lang/String;ZLjava/lang/String;)Lcom/ar/music/app/data/remote/StreamOutcome;

    move-result-object v3

    instance-of v4, v3, Lcom/ar/music/app/data/remote/StreamOutcome$Ok;

    if-eqz v4, :cond_5

    invoke-virtual {v2}, Lcom/ar/music/app/data/remote/StreamResolver$App;->getName()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/ar/music/app/data/remote/StreamResolver;->lastServed:Ljava/lang/String;

    iget-object p1, p0, Lcom/ar/music/app/data/remote/StreamResolver;->resolved:Ljava/util/concurrent/ConcurrentHashMap;

    move-object p2, v3

    check-cast p2, Lcom/ar/music/app/data/remote/StreamOutcome$Ok;

    invoke-virtual {p2}, Lcom/ar/music/app/data/remote/StreamOutcome$Ok;->getStream()Lcom/ar/music/app/data/remote/ResolvedStream;

    move-result-object p3

    invoke-interface {p1, v0, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, p0, Lcom/ar/music/app/data/remote/StreamResolver;->servedVia:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {p2}, Lcom/ar/music/app/data/remote/StreamOutcome$Ok;->getStream()Lcom/ar/music/app/data/remote/ResolvedStream;

    move-result-object p2

    invoke-virtual {p2}, Lcom/ar/music/app/data/remote/ResolvedStream;->getServedVia()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v3

    :cond_5
    instance-of v2, v3, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    if-eqz v2, :cond_a

    move-object v2, v3

    check-cast v2, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    invoke-virtual {v2}, Lcom/ar/music/app/data/remote/StreamOutcome$Err;->getError()Lcom/ar/music/app/data/remote/StreamFailure;

    move-result-object v9

    invoke-virtual {v9}, Lcom/ar/music/app/data/remote/StreamFailure;->getType()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v4

    const v5, -0x60e696c5

    if-eq v4, v5, :cond_8

    const v5, -0x5c4df21d

    if-eq v4, v5, :cond_7

    const v5, 0x604afb16

    if-eq v4, v5, :cond_6

    goto :goto_2

    :cond_6
    const-string v4, "not_found"

    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    goto :goto_3

    :cond_7
    const-string v4, "offline"

    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_9

    goto :goto_2

    :cond_8
    const-string v4, "rate_limited"

    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_9

    goto :goto_2

    :cond_9
    :goto_3
    return-object v3

    :cond_a
    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1

    :cond_b
    new-instance p1, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    invoke-direct {p1, v9}, Lcom/ar/music/app/data/remote/StreamOutcome$Err;-><init>(Lcom/ar/music/app/data/remote/StreamFailure;)V

    return-object p1
.end method
