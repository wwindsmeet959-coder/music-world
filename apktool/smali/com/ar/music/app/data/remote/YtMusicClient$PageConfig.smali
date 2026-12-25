.class final Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ar/music/app/data/remote/YtMusicClient;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "PageConfig"
.end annotation


# instance fields
.field private final loadedAt:J

.field private final region:Ljava/lang/String;

.field private final version:Ljava/lang/String;

.field private final visitor:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 1

    const-string v0, "version"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "region"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->version:Ljava/lang/String;

    iput-object p2, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->visitor:Ljava/lang/String;

    iput-object p3, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->region:Ljava/lang/String;

    iput-wide p4, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->loadedAt:J

    return-void
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/Object;)Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;
    .locals 3

    and-int/lit8 p7, p6, 0x1

    if-eqz p7, :cond_0

    iget-object p1, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->version:Ljava/lang/String;

    :cond_0
    and-int/lit8 p7, p6, 0x2

    if-eqz p7, :cond_1

    iget-object p2, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->visitor:Ljava/lang/String;

    :cond_1
    move-object p7, p2

    and-int/lit8 p2, p6, 0x4

    if-eqz p2, :cond_2

    iget-object p3, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->region:Ljava/lang/String;

    :cond_2
    move-object v0, p3

    and-int/lit8 p2, p6, 0x8

    if-eqz p2, :cond_3

    iget-wide p4, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->loadedAt:J

    :cond_3
    move-wide v1, p4

    move-object p2, p0

    move-object p3, p1

    move-object p4, p7

    move-object p5, v0

    move-wide p6, v1

    invoke-virtual/range {p2 .. p7}, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->version:Ljava/lang/String;

    return-object v0
.end method

.method public final component2()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->visitor:Ljava/lang/String;

    return-object v0
.end method

.method public final component3()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->region:Ljava/lang/String;

    return-object v0
.end method

.method public final component4()J
    .locals 2

    iget-wide v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->loadedAt:J

    return-wide v0
.end method

.method public final copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;
    .locals 7

    const-string v0, "version"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "region"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;

    move-object v1, v0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-wide v5, p4

    invoke-direct/range {v1 .. v6}, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;

    iget-object v1, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->version:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->version:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->visitor:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->visitor:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->region:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->region:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-wide v3, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->loadedAt:J

    iget-wide v5, p1, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->loadedAt:J

    cmp-long p1, v3, v5

    if-eqz p1, :cond_5

    return v2

    :cond_5
    return v0
.end method

.method public final getLoadedAt()J
    .locals 2

    iget-wide v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->loadedAt:J

    return-wide v0
.end method

.method public final getRegion()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->region:Ljava/lang/String;

    return-object v0
.end method

.method public final getVersion()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->version:Ljava/lang/String;

    return-object v0
.end method

.method public final getVisitor()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->visitor:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->version:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->visitor:Ljava/lang/String;

    if-nez v2, :cond_0

    const/4 v2, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    :goto_0
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->region:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-wide v1, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->loadedAt:J

    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 8

    iget-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->version:Ljava/lang/String;

    iget-object v1, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->visitor:Ljava/lang/String;

    iget-object v2, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->region:Ljava/lang/String;

    iget-wide v3, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PageConfig;->loadedAt:J

    const-string v5, "PageConfig(version="

    const-string v6, ", visitor="

    const-string v7, ", region="

    invoke-static {v5, v0, v6, v1, v7}, LB/j;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", loadedAt="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
