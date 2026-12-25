.class public final Lcom/ar/music/app/data/remote/ResolvedStream;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final $stable:I


# instance fields
.field private final bitrateKbps:Ljava/lang/Integer;

.field private final codec:Ljava/lang/String;

.field private final contentLength:Ljava/lang/Long;

.field private final expiresAtMs:Ljava/lang/Long;

.field private final itag:Ljava/lang/Integer;

.field private final mimeType:Ljava/lang/String;

.field private final sampleRateHz:Ljava/lang/Integer;

.field private final servedVia:Ljava/lang/String;

.field private final url:Ljava/lang/String;

.field private final userAgent:Ljava/lang/String;

.field private final videoId:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;)V
    .locals 1

    const-string v0, "videoId"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "url"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "userAgent"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "mimeType"

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "servedVia"

    invoke-static {v0, p11}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->videoId:Ljava/lang/String;

    iput-object p2, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->url:Ljava/lang/String;

    iput-object p3, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->userAgent:Ljava/lang/String;

    iput-object p4, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->mimeType:Ljava/lang/String;

    iput-object p5, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->codec:Ljava/lang/String;

    iput-object p6, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->bitrateKbps:Ljava/lang/Integer;

    iput-object p7, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->sampleRateHz:Ljava/lang/Integer;

    iput-object p8, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->contentLength:Ljava/lang/Long;

    iput-object p9, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->expiresAtMs:Ljava/lang/Long;

    iput-object p10, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->itag:Ljava/lang/Integer;

    iput-object p11, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->servedVia:Ljava/lang/String;

    return-void
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/remote/ResolvedStream;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/Object;)Lcom/ar/music/app/data/remote/ResolvedStream;
    .locals 12

    move-object v0, p0

    move/from16 v1, p12

    and-int/lit8 v2, v1, 0x1

    if-eqz v2, :cond_0

    iget-object v2, v0, Lcom/ar/music/app/data/remote/ResolvedStream;->videoId:Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object v2, p1

    :goto_0
    and-int/lit8 v3, v1, 0x2

    if-eqz v3, :cond_1

    iget-object v3, v0, Lcom/ar/music/app/data/remote/ResolvedStream;->url:Ljava/lang/String;

    goto :goto_1

    :cond_1
    move-object v3, p2

    :goto_1
    and-int/lit8 v4, v1, 0x4

    if-eqz v4, :cond_2

    iget-object v4, v0, Lcom/ar/music/app/data/remote/ResolvedStream;->userAgent:Ljava/lang/String;

    goto :goto_2

    :cond_2
    move-object v4, p3

    :goto_2
    and-int/lit8 v5, v1, 0x8

    if-eqz v5, :cond_3

    iget-object v5, v0, Lcom/ar/music/app/data/remote/ResolvedStream;->mimeType:Ljava/lang/String;

    goto :goto_3

    :cond_3
    move-object/from16 v5, p4

    :goto_3
    and-int/lit8 v6, v1, 0x10

    if-eqz v6, :cond_4

    iget-object v6, v0, Lcom/ar/music/app/data/remote/ResolvedStream;->codec:Ljava/lang/String;

    goto :goto_4

    :cond_4
    move-object/from16 v6, p5

    :goto_4
    and-int/lit8 v7, v1, 0x20

    if-eqz v7, :cond_5

    iget-object v7, v0, Lcom/ar/music/app/data/remote/ResolvedStream;->bitrateKbps:Ljava/lang/Integer;

    goto :goto_5

    :cond_5
    move-object/from16 v7, p6

    :goto_5
    and-int/lit8 v8, v1, 0x40

    if-eqz v8, :cond_6

    iget-object v8, v0, Lcom/ar/music/app/data/remote/ResolvedStream;->sampleRateHz:Ljava/lang/Integer;

    goto :goto_6

    :cond_6
    move-object/from16 v8, p7

    :goto_6
    and-int/lit16 v9, v1, 0x80

    if-eqz v9, :cond_7

    iget-object v9, v0, Lcom/ar/music/app/data/remote/ResolvedStream;->contentLength:Ljava/lang/Long;

    goto :goto_7

    :cond_7
    move-object/from16 v9, p8

    :goto_7
    and-int/lit16 v10, v1, 0x100

    if-eqz v10, :cond_8

    iget-object v10, v0, Lcom/ar/music/app/data/remote/ResolvedStream;->expiresAtMs:Ljava/lang/Long;

    goto :goto_8

    :cond_8
    move-object/from16 v10, p9

    :goto_8
    and-int/lit16 v11, v1, 0x200

    if-eqz v11, :cond_9

    iget-object v11, v0, Lcom/ar/music/app/data/remote/ResolvedStream;->itag:Ljava/lang/Integer;

    goto :goto_9

    :cond_9
    move-object/from16 v11, p10

    :goto_9
    and-int/lit16 v1, v1, 0x400

    if-eqz v1, :cond_a

    iget-object v1, v0, Lcom/ar/music/app/data/remote/ResolvedStream;->servedVia:Ljava/lang/String;

    goto :goto_a

    :cond_a
    move-object/from16 v1, p11

    :goto_a
    move-object p1, v2

    move-object p2, v3

    move-object p3, v4

    move-object/from16 p4, v5

    move-object/from16 p5, v6

    move-object/from16 p6, v7

    move-object/from16 p7, v8

    move-object/from16 p8, v9

    move-object/from16 p9, v10

    move-object/from16 p10, v11

    move-object/from16 p11, v1

    invoke-virtual/range {p0 .. p11}, Lcom/ar/music/app/data/remote/ResolvedStream;->copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;)Lcom/ar/music/app/data/remote/ResolvedStream;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->videoId:Ljava/lang/String;

    return-object v0
.end method

.method public final component10()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->itag:Ljava/lang/Integer;

    return-object v0
.end method

.method public final component11()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->servedVia:Ljava/lang/String;

    return-object v0
.end method

.method public final component2()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->url:Ljava/lang/String;

    return-object v0
.end method

.method public final component3()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->userAgent:Ljava/lang/String;

    return-object v0
.end method

.method public final component4()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->mimeType:Ljava/lang/String;

    return-object v0
.end method

.method public final component5()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->codec:Ljava/lang/String;

    return-object v0
.end method

.method public final component6()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->bitrateKbps:Ljava/lang/Integer;

    return-object v0
.end method

.method public final component7()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->sampleRateHz:Ljava/lang/Integer;

    return-object v0
.end method

.method public final component8()Ljava/lang/Long;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->contentLength:Ljava/lang/Long;

    return-object v0
.end method

.method public final component9()Ljava/lang/Long;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->expiresAtMs:Ljava/lang/Long;

    return-object v0
.end method

.method public final copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;)Lcom/ar/music/app/data/remote/ResolvedStream;
    .locals 13

    const-string v0, "videoId"

    move-object v2, p1

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "url"

    move-object v3, p2

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "userAgent"

    move-object/from16 v4, p3

    invoke-static {v0, v4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "mimeType"

    move-object/from16 v5, p4

    invoke-static {v0, v5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "servedVia"

    move-object/from16 v12, p11

    invoke-static {v0, v12}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/ar/music/app/data/remote/ResolvedStream;

    move-object v1, v0

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    invoke-direct/range {v1 .. v12}, Lcom/ar/music/app/data/remote/ResolvedStream;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/remote/ResolvedStream;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/remote/ResolvedStream;

    iget-object v1, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->videoId:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/remote/ResolvedStream;->videoId:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->url:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/remote/ResolvedStream;->url:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->userAgent:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/remote/ResolvedStream;->userAgent:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->mimeType:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/remote/ResolvedStream;->mimeType:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->codec:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/remote/ResolvedStream;->codec:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->bitrateKbps:Ljava/lang/Integer;

    iget-object v3, p1, Lcom/ar/music/app/data/remote/ResolvedStream;->bitrateKbps:Ljava/lang/Integer;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget-object v1, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->sampleRateHz:Ljava/lang/Integer;

    iget-object v3, p1, Lcom/ar/music/app/data/remote/ResolvedStream;->sampleRateHz:Ljava/lang/Integer;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    return v2

    :cond_8
    iget-object v1, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->contentLength:Ljava/lang/Long;

    iget-object v3, p1, Lcom/ar/music/app/data/remote/ResolvedStream;->contentLength:Ljava/lang/Long;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    return v2

    :cond_9
    iget-object v1, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->expiresAtMs:Ljava/lang/Long;

    iget-object v3, p1, Lcom/ar/music/app/data/remote/ResolvedStream;->expiresAtMs:Ljava/lang/Long;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    return v2

    :cond_a
    iget-object v1, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->itag:Ljava/lang/Integer;

    iget-object v3, p1, Lcom/ar/music/app/data/remote/ResolvedStream;->itag:Ljava/lang/Integer;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    return v2

    :cond_b
    iget-object v1, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->servedVia:Ljava/lang/String;

    iget-object p1, p1, Lcom/ar/music/app/data/remote/ResolvedStream;->servedVia:Ljava/lang/String;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_c

    return v2

    :cond_c
    return v0
.end method

.method public final getBitrateKbps()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->bitrateKbps:Ljava/lang/Integer;

    return-object v0
.end method

.method public final getCodec()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->codec:Ljava/lang/String;

    return-object v0
.end method

.method public final getContentLength()Ljava/lang/Long;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->contentLength:Ljava/lang/Long;

    return-object v0
.end method

.method public final getExpiresAtMs()Ljava/lang/Long;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->expiresAtMs:Ljava/lang/Long;

    return-object v0
.end method

.method public final getItag()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->itag:Ljava/lang/Integer;

    return-object v0
.end method

.method public final getMimeType()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->mimeType:Ljava/lang/String;

    return-object v0
.end method

.method public final getSampleRateHz()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->sampleRateHz:Ljava/lang/Integer;

    return-object v0
.end method

.method public final getServedVia()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->servedVia:Ljava/lang/String;

    return-object v0
.end method

.method public final getUrl()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->url:Ljava/lang/String;

    return-object v0
.end method

.method public final getUserAgent()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->userAgent:Ljava/lang/String;

    return-object v0
.end method

.method public final getVideoId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->videoId:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 4

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->videoId:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->url:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->userAgent:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->mimeType:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->codec:Ljava/lang/String;

    const/4 v3, 0x0

    if-nez v2, :cond_0

    move v2, v3

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    :goto_0
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->bitrateKbps:Ljava/lang/Integer;

    if-nez v2, :cond_1

    move v2, v3

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_1
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->sampleRateHz:Ljava/lang/Integer;

    if-nez v2, :cond_2

    move v2, v3

    goto :goto_2

    :cond_2
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_2
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->contentLength:Ljava/lang/Long;

    if-nez v2, :cond_3

    move v2, v3

    goto :goto_3

    :cond_3
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_3
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->expiresAtMs:Ljava/lang/Long;

    if-nez v2, :cond_4

    move v2, v3

    goto :goto_4

    :cond_4
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_4
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->itag:Ljava/lang/Integer;

    if-nez v2, :cond_5

    goto :goto_5

    :cond_5
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v3

    :goto_5
    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget-object v1, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->servedVia:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 14

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->videoId:Ljava/lang/String;

    iget-object v1, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->url:Ljava/lang/String;

    iget-object v2, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->userAgent:Ljava/lang/String;

    iget-object v3, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->mimeType:Ljava/lang/String;

    iget-object v4, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->codec:Ljava/lang/String;

    iget-object v5, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->bitrateKbps:Ljava/lang/Integer;

    iget-object v6, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->sampleRateHz:Ljava/lang/Integer;

    iget-object v7, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->contentLength:Ljava/lang/Long;

    iget-object v8, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->expiresAtMs:Ljava/lang/Long;

    iget-object v9, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->itag:Ljava/lang/Integer;

    iget-object v10, p0, Lcom/ar/music/app/data/remote/ResolvedStream;->servedVia:Ljava/lang/String;

    const-string v11, "ResolvedStream(videoId="

    const-string v12, ", url="

    const-string v13, ", userAgent="

    invoke-static {v11, v0, v12, v1, v13}, LB/j;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", mimeType="

    const-string v11, ", codec="

    invoke-static {v0, v2, v1, v3, v11}, Lm0/a;->l(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", bitrateKbps="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", sampleRateHz="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", contentLength="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", expiresAtMs="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", itag="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", servedVia="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-static {v0, v10, v1}, LB/j;->n(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
