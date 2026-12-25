.class public final Lcom/ar/music/app/data/LyricCue;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final endMs:I

.field private final startMs:I

.field private final text:Ljava/lang/String;

.field private final words:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/LyricWordCue;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(IILjava/lang/String;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/LyricWordCue;",
            ">;)V"
        }
    .end annotation

    const-string v0, "text"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "words"

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/ar/music/app/data/LyricCue;->startMs:I

    iput p2, p0, Lcom/ar/music/app/data/LyricCue;->endMs:I

    iput-object p3, p0, Lcom/ar/music/app/data/LyricCue;->text:Ljava/lang/String;

    iput-object p4, p0, Lcom/ar/music/app/data/LyricCue;->words:Ljava/util/List;

    return-void
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/LyricCue;IILjava/lang/String;Ljava/util/List;ILjava/lang/Object;)Lcom/ar/music/app/data/LyricCue;
    .locals 0

    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_0

    iget p1, p0, Lcom/ar/music/app/data/LyricCue;->startMs:I

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    iget p2, p0, Lcom/ar/music/app/data/LyricCue;->endMs:I

    :cond_1
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_2

    iget-object p3, p0, Lcom/ar/music/app/data/LyricCue;->text:Ljava/lang/String;

    :cond_2
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_3

    iget-object p4, p0, Lcom/ar/music/app/data/LyricCue;->words:Ljava/util/List;

    :cond_3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ar/music/app/data/LyricCue;->copy(IILjava/lang/String;Ljava/util/List;)Lcom/ar/music/app/data/LyricCue;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()I
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/LyricCue;->startMs:I

    return v0
.end method

.method public final component2()I
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/LyricCue;->endMs:I

    return v0
.end method

.method public final component3()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LyricCue;->text:Ljava/lang/String;

    return-object v0
.end method

.method public final component4()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/LyricWordCue;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/LyricCue;->words:Ljava/util/List;

    return-object v0
.end method

.method public final copy(IILjava/lang/String;Ljava/util/List;)Lcom/ar/music/app/data/LyricCue;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/LyricWordCue;",
            ">;)",
            "Lcom/ar/music/app/data/LyricCue;"
        }
    .end annotation

    const-string v0, "text"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "words"

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/ar/music/app/data/LyricCue;

    invoke-direct {v0, p1, p2, p3, p4}, Lcom/ar/music/app/data/LyricCue;-><init>(IILjava/lang/String;Ljava/util/List;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/LyricCue;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/LyricCue;

    iget v1, p0, Lcom/ar/music/app/data/LyricCue;->startMs:I

    iget v3, p1, Lcom/ar/music/app/data/LyricCue;->startMs:I

    if-eq v1, v3, :cond_2

    return v2

    :cond_2
    iget v1, p0, Lcom/ar/music/app/data/LyricCue;->endMs:I

    iget v3, p1, Lcom/ar/music/app/data/LyricCue;->endMs:I

    if-eq v1, v3, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/ar/music/app/data/LyricCue;->text:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/LyricCue;->text:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/ar/music/app/data/LyricCue;->words:Ljava/util/List;

    iget-object p1, p1, Lcom/ar/music/app/data/LyricCue;->words:Ljava/util/List;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    return v2

    :cond_5
    return v0
.end method

.method public final getEndMs()I
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/LyricCue;->endMs:I

    return v0
.end method

.method public final getStartMs()I
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/LyricCue;->startMs:I

    return v0
.end method

.method public final getText()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/LyricCue;->text:Ljava/lang/String;

    return-object v0
.end method

.method public final getWords()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/LyricWordCue;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/LyricCue;->words:Ljava/util/List;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget v0, p0, Lcom/ar/music/app/data/LyricCue;->startMs:I

    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget v2, p0, Lcom/ar/music/app/data/LyricCue;->endMs:I

    invoke-static {v2, v0, v1}, Lo/j;->a(III)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/LyricCue;->text:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v1, p0, Lcom/ar/music/app/data/LyricCue;->words:Ljava/util/List;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    iget v0, p0, Lcom/ar/music/app/data/LyricCue;->startMs:I

    iget v1, p0, Lcom/ar/music/app/data/LyricCue;->endMs:I

    iget-object v2, p0, Lcom/ar/music/app/data/LyricCue;->text:Ljava/lang/String;

    iget-object v3, p0, Lcom/ar/music/app/data/LyricCue;->words:Ljava/util/List;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "LyricCue(startMs="

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", endMs="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", text="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", words="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
