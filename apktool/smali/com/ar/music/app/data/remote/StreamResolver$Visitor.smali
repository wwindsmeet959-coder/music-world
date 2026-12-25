.class final Lcom/ar/music/app/data/remote/StreamResolver$Visitor;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ar/music/app/data/remote/StreamResolver;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Visitor"
.end annotation


# instance fields
.field private final at:J

.field private final value:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;J)V
    .locals 1

    const-string v0, "value"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/data/remote/StreamResolver$Visitor;->value:Ljava/lang/String;

    iput-wide p2, p0, Lcom/ar/music/app/data/remote/StreamResolver$Visitor;->at:J

    return-void
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/remote/StreamResolver$Visitor;Ljava/lang/String;JILjava/lang/Object;)Lcom/ar/music/app/data/remote/StreamResolver$Visitor;
    .locals 0

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    iget-object p1, p0, Lcom/ar/music/app/data/remote/StreamResolver$Visitor;->value:Ljava/lang/String;

    :cond_0
    and-int/lit8 p4, p4, 0x2

    if-eqz p4, :cond_1

    iget-wide p2, p0, Lcom/ar/music/app/data/remote/StreamResolver$Visitor;->at:J

    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ar/music/app/data/remote/StreamResolver$Visitor;->copy(Ljava/lang/String;J)Lcom/ar/music/app/data/remote/StreamResolver$Visitor;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/StreamResolver$Visitor;->value:Ljava/lang/String;

    return-object v0
.end method

.method public final component2()J
    .locals 2

    iget-wide v0, p0, Lcom/ar/music/app/data/remote/StreamResolver$Visitor;->at:J

    return-wide v0
.end method

.method public final copy(Ljava/lang/String;J)Lcom/ar/music/app/data/remote/StreamResolver$Visitor;
    .locals 1

    const-string v0, "value"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/ar/music/app/data/remote/StreamResolver$Visitor;

    invoke-direct {v0, p1, p2, p3}, Lcom/ar/music/app/data/remote/StreamResolver$Visitor;-><init>(Ljava/lang/String;J)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/remote/StreamResolver$Visitor;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/remote/StreamResolver$Visitor;

    iget-object v1, p0, Lcom/ar/music/app/data/remote/StreamResolver$Visitor;->value:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/remote/StreamResolver$Visitor;->value:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-wide v3, p0, Lcom/ar/music/app/data/remote/StreamResolver$Visitor;->at:J

    iget-wide v5, p1, Lcom/ar/music/app/data/remote/StreamResolver$Visitor;->at:J

    cmp-long p1, v3, v5

    if-eqz p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public final getAt()J
    .locals 2

    iget-wide v0, p0, Lcom/ar/music/app/data/remote/StreamResolver$Visitor;->at:J

    return-wide v0
.end method

.method public final getValue()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/StreamResolver$Visitor;->value:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/ar/music/app/data/remote/StreamResolver$Visitor;->value:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v1, p0, Lcom/ar/music/app/data/remote/StreamResolver$Visitor;->at:J

    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    iget-object v0, p0, Lcom/ar/music/app/data/remote/StreamResolver$Visitor;->value:Ljava/lang/String;

    iget-wide v1, p0, Lcom/ar/music/app/data/remote/StreamResolver$Visitor;->at:J

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Visitor(value="

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", at="

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
