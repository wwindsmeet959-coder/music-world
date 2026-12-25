.class public final Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ar/music/app/data/remote/LrcLibClient;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "LrcLine"
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private endMs:Ljava/lang/Long;

.field private startMs:J

.field private final text:Ljava/lang/String;

.field private final words:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(JLjava/lang/Long;Ljava/lang/String;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/lang/Long;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;",
            ">;)V"
        }
    .end annotation

    const-string v0, "text"

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "words"

    invoke-static {v0, p5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-wide p1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->startMs:J

    .line 3
    iput-object p3, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->endMs:Ljava/lang/Long;

    .line 4
    iput-object p4, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->text:Ljava/lang/String;

    .line 5
    iput-object p5, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->words:Ljava/util/List;

    return-void
.end method

.method public synthetic constructor <init>(JLjava/lang/Long;Ljava/lang/String;Ljava/util/List;ILE2/g;)V
    .locals 6

    and-int/lit8 p7, p6, 0x2

    if-eqz p7, :cond_0

    const/4 p3, 0x0

    :cond_0
    move-object v3, p3

    and-int/lit8 p3, p6, 0x8

    if-eqz p3, :cond_1

    .line 6
    new-instance p5, Ljava/util/ArrayList;

    invoke-direct {p5}, Ljava/util/ArrayList;-><init>()V

    :cond_1
    move-object v5, p5

    move-object v0, p0

    move-wide v1, p1

    move-object v4, p4

    .line 7
    invoke-direct/range {v0 .. v5}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;-><init>(JLjava/lang/Long;Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;JLjava/lang/Long;Ljava/lang/String;Ljava/util/List;ILjava/lang/Object;)Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;
    .locals 6

    and-int/lit8 p7, p6, 0x1

    if-eqz p7, :cond_0

    iget-wide p1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->startMs:J

    :cond_0
    move-wide v1, p1

    and-int/lit8 p1, p6, 0x2

    if-eqz p1, :cond_1

    iget-object p3, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->endMs:Ljava/lang/Long;

    :cond_1
    move-object v3, p3

    and-int/lit8 p1, p6, 0x4

    if-eqz p1, :cond_2

    iget-object p4, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->text:Ljava/lang/String;

    :cond_2
    move-object v4, p4

    and-int/lit8 p1, p6, 0x8

    if-eqz p1, :cond_3

    iget-object p5, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->words:Ljava/util/List;

    :cond_3
    move-object v5, p5

    move-object v0, p0

    invoke-virtual/range {v0 .. v5}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->copy(JLjava/lang/Long;Ljava/lang/String;Ljava/util/List;)Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()J
    .locals 2

    iget-wide v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->startMs:J

    return-wide v0
.end method

.method public final component2()Ljava/lang/Long;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->endMs:Ljava/lang/Long;

    return-object v0
.end method

.method public final component3()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->text:Ljava/lang/String;

    return-object v0
.end method

.method public final component4()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->words:Ljava/util/List;

    return-object v0
.end method

.method public final copy(JLjava/lang/Long;Ljava/lang/String;Ljava/util/List;)Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/lang/Long;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;",
            ">;)",
            "Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;"
        }
    .end annotation

    const-string v0, "text"

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "words"

    invoke-static {v0, p5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;

    move-object v1, v0

    move-wide v2, p1

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-direct/range {v1 .. v6}, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;-><init>(JLjava/lang/Long;Ljava/lang/String;Ljava/util/List;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;

    iget-wide v3, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->startMs:J

    iget-wide v5, p1, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->startMs:J

    cmp-long v1, v3, v5

    if-eqz v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->endMs:Ljava/lang/Long;

    iget-object v3, p1, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->endMs:Ljava/lang/Long;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->text:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->text:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->words:Ljava/util/List;

    iget-object p1, p1, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->words:Ljava/util/List;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    return v2

    :cond_5
    return v0
.end method

.method public final getEndMs()Ljava/lang/Long;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->endMs:Ljava/lang/Long;

    return-object v0
.end method

.method public final getStartMs()J
    .locals 2

    iget-wide v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->startMs:J

    return-wide v0
.end method

.method public final getText()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->text:Ljava/lang/String;

    return-object v0
.end method

.method public final getWords()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/LrcLibClient$LrcWord;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->words:Ljava/util/List;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-wide v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->startMs:J

    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->endMs:Ljava/lang/Long;

    if-nez v2, :cond_0

    const/4 v2, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_0
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->text:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->words:Ljava/util/List;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final setEndMs(Ljava/lang/Long;)V
    .locals 0

    iput-object p1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->endMs:Ljava/lang/Long;

    return-void
.end method

.method public final setStartMs(J)V
    .locals 0

    iput-wide p1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->startMs:J

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 7

    iget-wide v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->startMs:J

    iget-object v2, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->endMs:Ljava/lang/Long;

    iget-object v3, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->text:Ljava/lang/String;

    iget-object v4, p0, Lcom/ar/music/app/data/remote/LrcLibClient$LrcLine;->words:Ljava/util/List;

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "LrcLine(startMs="

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, ", endMs="

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", text="

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", words="

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
