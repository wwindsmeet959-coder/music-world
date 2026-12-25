.class final Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ar/music/app/data/remote/YtMusicClient;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "PlaylistRef"
.end annotation


# instance fields
.field private final artworkUrl:Ljava/lang/String;

.field private final browseId:Ljava/lang/String;

.field private final title:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, "browseId"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "title"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->browseId:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->title:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->artworkUrl:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILE2/g;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 5
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;
    .locals 0

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    iget-object p1, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->browseId:Ljava/lang/String;

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    iget-object p2, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->title:Ljava/lang/String;

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    iget-object p3, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->artworkUrl:Ljava/lang/String;

    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->browseId:Ljava/lang/String;

    return-object v0
.end method

.method public final component2()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->title:Ljava/lang/String;

    return-object v0
.end method

.method public final component3()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->artworkUrl:Ljava/lang/String;

    return-object v0
.end method

.method public final copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;
    .locals 1

    const-string v0, "browseId"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "title"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;

    invoke-direct {v0, p1, p2, p3}, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;

    iget-object v1, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->browseId:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->browseId:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->title:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->title:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->artworkUrl:Ljava/lang/String;

    iget-object p1, p1, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->artworkUrl:Ljava/lang/String;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    return v2

    :cond_4
    return v0
.end method

.method public final getArtworkUrl()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->artworkUrl:Ljava/lang/String;

    return-object v0
.end method

.method public final getBrowseId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->browseId:Ljava/lang/String;

    return-object v0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->title:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->browseId:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->title:Ljava/lang/String;

    invoke-static {v0, v1, v2}, LB/j;->b(IILjava/lang/String;)I

    move-result v0

    iget-object v1, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->artworkUrl:Ljava/lang/String;

    if-nez v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    :goto_0
    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    iget-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->browseId:Ljava/lang/String;

    iget-object v1, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->title:Ljava/lang/String;

    iget-object v2, p0, Lcom/ar/music/app/data/remote/YtMusicClient$PlaylistRef;->artworkUrl:Ljava/lang/String;

    const-string v3, "PlaylistRef(browseId="

    const-string v4, ", title="

    const-string v5, ", artworkUrl="

    invoke-static {v3, v0, v4, v1, v5}, LB/j;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ")"

    invoke-static {v0, v2, v1}, LB/j;->n(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
