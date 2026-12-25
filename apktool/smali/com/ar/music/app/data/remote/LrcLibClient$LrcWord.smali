.class public final Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ar/music/app/data/remote/LrcLibClient;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "LrcWord"
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private endMs:Ljava/lang/Long;

.field private startMs:J

.field private text:Ljava/lang/String;


# direct methods
.method public constructor <init>(JLjava/lang/Long;Ljava/lang/String;)V
    .locals 1

    const-string v0, "text"

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-wide p1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->startMs:J

    .line 3
    iput-object p3, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->endMs:Ljava/lang/Long;

    .line 4
    iput-object p4, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->text:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(JLjava/lang/Long;Ljava/lang/String;ILE2/g;)V
    .locals 0

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    const/4 p3, 0x0

    :cond_0
    and-int/lit8 p5, p5, 0x4

    if-eqz p5, :cond_1

    .line 5
    const-string p4, ""

    .line 6
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;-><init>(JLjava/lang/Long;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;JLjava/lang/Long;Ljava/lang/String;ILjava/lang/Object;)Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;
    .locals 0

    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_0

    iget-wide p1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->startMs:J

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    iget-object p3, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->endMs:Ljava/lang/Long;

    :cond_1
    and-int/lit8 p5, p5, 0x4

    if-eqz p5, :cond_2

    iget-object p4, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->text:Ljava/lang/String;

    :cond_2
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->copy(JLjava/lang/Long;Ljava/lang/String;)Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()J
    .locals 2

    iget-wide v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->startMs:J

    return-wide v0
.end method

.method public final component2()Ljava/lang/Long;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->endMs:Ljava/lang/Long;

    return-object v0
.end method

.method public final component3()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->text:Ljava/lang/String;

    return-object v0
.end method

.method public final copy(JLjava/lang/Long;Ljava/lang/String;)Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;
    .locals 1

    const-string v0, "text"

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;

    invoke-direct {v0, p1, p2, p3, p4}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;-><init>(JLjava/lang/Long;Ljava/lang/String;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;

    iget-wide v3, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->startMs:J

    iget-wide v5, p1, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->startMs:J

    cmp-long v1, v3, v5

    if-eqz v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->endMs:Ljava/lang/Long;

    iget-object v3, p1, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->endMs:Ljava/lang/Long;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->text:Ljava/lang/String;

    iget-object p1, p1, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->text:Ljava/lang/String;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    return v2

    :cond_4
    return v0
.end method

.method public final getEndMs()Ljava/lang/Long;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->endMs:Ljava/lang/Long;

    return-object v0
.end method

.method public final getStartMs()J
    .locals 2

    iget-wide v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->startMs:J

    return-wide v0
.end method

.method public final getText()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->text:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 2

    iget-wide v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->startMs:J

    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->endMs:Ljava/lang/Long;

    if-nez v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    :goto_0
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->text:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final setEndMs(Ljava/lang/Long;)V
    .locals 0

    iput-object p1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->endMs:Ljava/lang/Long;

    return-void
.end method

.method public final setStartMs(J)V
    .locals 0

    iput-wide p1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->startMs:J

    return-void
.end method

.method public final setText(Ljava/lang/String;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object p1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->text:Ljava/lang/String;

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    iget-wide v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->startMs:J

    iget-object v2, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->endMs:Ljava/lang/Long;

    iget-object v3, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;->text:Ljava/lang/String;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "LrcWord(startMs="

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, ", endMs="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", text="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
