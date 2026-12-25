.class public final Lcom/ar/music/app/data/LyricsKt;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final LYRIC_STYLES:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lq2/o;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 8

    new-instance v0, Lq2/o;

    const-string v1, "Karaoke"

    const-string v2, "Word-by-word fill sweeps across each line in sync with the song."

    const-string v3, "karaoke"

    invoke-direct {v0, v3, v1, v2}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lq2/o;

    const-string v2, "Apple"

    const-string v3, "Bold focus line blooms and sharpens while neighbours soften away."

    const-string v4, "apple"

    invoke-direct {v1, v4, v2, v3}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, Lq2/o;

    const-string v3, "Holo"

    const-string v4, "Iridescent chrome gradient with a travelling glass shimmer on the active words."

    const-string v5, "holo"

    invoke-direct {v2, v5, v3, v4}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, Lq2/o;

    const-string v4, "Classic"

    const-string v5, "Editorial serif lyric sheet with a warm ink highlight \u2014 quiet and refined."

    const-string v6, "classic"

    invoke-direct {v3, v6, v4, v5}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v4, Lq2/o;

    const-string v5, "Minimal"

    const-string v6, "Monospaced centre column with a single accent marker on the current line."

    const-string v7, "minimal"

    invoke-direct {v4, v7, v5, v6}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v0, v1, v2, v3, v4}, [Lq2/o;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lcom/ar/music/app/data/LyricsKt;->LYRIC_STYLES:Ljava/util/List;

    return-void
.end method

.method public static final getLYRIC_STYLES()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lq2/o;",
            ">;"
        }
    .end annotation

    sget-object v0, Lcom/ar/music/app/data/LyricsKt;->LYRIC_STYLES:Ljava/util/List;

    return-object v0
.end method

.method public static final lyricStyleLabel(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    const-string v0, "id"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v0, Lcom/ar/music/app/data/LyricsKt;->LYRIC_STYLES:Ljava/util/List;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Lq2/o;

    iget-object v2, v2, Lq2/o;->d:Ljava/lang/Object;

    invoke-static {v2, p0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    check-cast v1, Lq2/o;

    if-eqz v1, :cond_2

    iget-object p0, v1, Lq2/o;->e:Ljava/lang/Object;

    check-cast p0, Ljava/lang/String;

    if-nez p0, :cond_3

    :cond_2
    const-string p0, "Karaoke"

    :cond_3
    return-object p0
.end method
