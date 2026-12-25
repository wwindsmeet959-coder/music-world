.class final Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ar/music/app/data/remote/LrcLibClient;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "CacheEntry"
.end annotation


# instance fields
.field private final at:J

.field private final ttl:J

.field private final value:Lorg/json/JSONObject;


# direct methods
.method public constructor <init>(JJLorg/json/JSONObject;)V
    .locals 1

    const-string v0, "value"

    invoke-static {v0, p5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->at:J

    iput-wide p3, p0, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->ttl:J

    iput-object p5, p0, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->value:Lorg/json/JSONObject;

    return-void
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;JJLorg/json/JSONObject;ILjava/lang/Object;)Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;
    .locals 6

    and-int/lit8 p7, p6, 0x1

    if-eqz p7, :cond_0

    iget-wide p1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->at:J

    :cond_0
    move-wide v1, p1

    and-int/lit8 p1, p6, 0x2

    if-eqz p1, :cond_1

    iget-wide p3, p0, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->ttl:J

    :cond_1
    move-wide v3, p3

    and-int/lit8 p1, p6, 0x4

    if-eqz p1, :cond_2

    iget-object p5, p0, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->value:Lorg/json/JSONObject;

    :cond_2
    move-object v5, p5

    move-object v0, p0

    invoke-virtual/range {v0 .. v5}, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->copy(JJLorg/json/JSONObject;)Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()J
    .locals 2

    iget-wide v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->at:J

    return-wide v0
.end method

.method public final component2()J
    .locals 2

    iget-wide v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->ttl:J

    return-wide v0
.end method

.method public final component3()Lorg/json/JSONObject;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->value:Lorg/json/JSONObject;

    return-object v0
.end method

.method public final copy(JJLorg/json/JSONObject;)Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;
    .locals 7

    const-string v0, "value"

    invoke-static {v0, p5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;

    move-object v1, v0

    move-wide v2, p1

    move-wide v4, p3

    move-object v6, p5

    invoke-direct/range {v1 .. v6}, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;-><init>(JJLorg/json/JSONObject;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;

    iget-wide v3, p0, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->at:J

    iget-wide v5, p1, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->at:J

    cmp-long v1, v3, v5

    if-eqz v1, :cond_2

    return v2

    :cond_2
    iget-wide v3, p0, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->ttl:J

    iget-wide v5, p1, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->ttl:J

    cmp-long v1, v3, v5

    if-eqz v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->value:Lorg/json/JSONObject;

    iget-object p1, p1, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->value:Lorg/json/JSONObject;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    return v2

    :cond_4
    return v0
.end method

.method public final getAt()J
    .locals 2

    iget-wide v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->at:J

    return-wide v0
.end method

.method public final getTtl()J
    .locals 2

    iget-wide v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->ttl:J

    return-wide v0
.end method

.method public final getValue()Lorg/json/JSONObject;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->value:Lorg/json/JSONObject;

    return-object v0
.end method

.method public hashCode()I
    .locals 4

    iget-wide v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->at:J

    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-wide v2, p0, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->ttl:J

    invoke-static {v0, v2, v3, v1}, Lm0/a;->c(IJI)I

    move-result v0

    iget-object v1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->value:Lorg/json/JSONObject;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 7

    iget-wide v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->at:J

    iget-wide v2, p0, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->ttl:J

    iget-object v4, p0, Lcom/ar/music/app/data/remote/LrcLibClient$CacheEntry;->value:Lorg/json/JSONObject;

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "CacheEntry(at="

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, ", ttl="

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, ", value="

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
