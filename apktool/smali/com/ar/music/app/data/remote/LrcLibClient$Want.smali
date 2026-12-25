.class final Lcom/ar/music/app/data/remote/LrcLibClient$Want;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ar/music/app/data/remote/LrcLibClient;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Want"
.end annotation


# instance fields
.field private final album:Ljava/lang/String;

.field private final artist:Ljava/lang/String;

.field private final durationSec:I

.field private final title:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 1

    const-string v0, "title"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "artist"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->title:Ljava/lang/String;

    iput-object p2, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->artist:Ljava/lang/String;

    iput-object p3, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->album:Ljava/lang/String;

    iput p4, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->durationSec:I

    return-void
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/remote/LrcLibClient$Want;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)Lcom/ar/music/app/data/remote/LrcLibClient$Want;
    .locals 0

    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_0

    iget-object p1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->title:Ljava/lang/String;

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    iget-object p2, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->artist:Ljava/lang/String;

    :cond_1
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_2

    iget-object p3, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->album:Ljava/lang/String;

    :cond_2
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_3

    iget p4, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->durationSec:I

    :cond_3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lcom/ar/music/app/data/remote/LrcLibClient$Want;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->title:Ljava/lang/String;

    return-object v0
.end method

.method public final component2()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->artist:Ljava/lang/String;

    return-object v0
.end method

.method public final component3()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->album:Ljava/lang/String;

    return-object v0
.end method

.method public final component4()I
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->durationSec:I

    return v0
.end method

.method public final copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lcom/ar/music/app/data/remote/LrcLibClient$Want;
    .locals 1

    const-string v0, "title"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "artist"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;

    invoke-direct {v0, p1, p2, p3, p4}, Lcom/ar/music/app/data/remote/LrcLibClient$Want;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/remote/LrcLibClient$Want;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/remote/LrcLibClient$Want;

    iget-object v1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->title:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->title:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->artist:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->artist:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->album:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->album:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget v1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->durationSec:I

    iget p1, p1, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->durationSec:I

    if-eq v1, p1, :cond_5

    return v2

    :cond_5
    return v0
.end method

.method public final getAlbum()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->album:Ljava/lang/String;

    return-object v0
.end method

.method public final getArtist()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->artist:Ljava/lang/String;

    return-object v0
.end method

.method public final getDurationSec()I
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->durationSec:I

    return v0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->title:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->title:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->artist:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->album:Ljava/lang/String;

    if-nez v2, :cond_0

    const/4 v2, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    :goto_0
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget v1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->durationSec:I

    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 7

    iget-object v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->title:Ljava/lang/String;

    iget-object v1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->artist:Ljava/lang/String;

    iget-object v2, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->album:Ljava/lang/String;

    iget v3, p0, Lcom/ar/music/app/data/remote/LrcLibClient$Want;->durationSec:I

    const-string v4, "Want(title="

    const-string v5, ", artist="

    const-string v6, ", album="

    invoke-static {v4, v0, v5, v1, v6}, LB/j;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", durationSec="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
