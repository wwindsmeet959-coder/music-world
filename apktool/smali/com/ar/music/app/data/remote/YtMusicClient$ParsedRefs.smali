.class final Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ar/music/app/data/remote/YtMusicClient;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ParsedRefs"
.end annotation


# instance fields
.field private final album:Lcom/ar/music/app/data/remote/YtMusicClient$AlbumRef;

.field private final artists:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;Lcom/ar/music/app/data/remote/YtMusicClient$AlbumRef;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;",
            ">;",
            "Lcom/ar/music/app/data/remote/YtMusicClient$AlbumRef;",
            ")V"
        }
    .end annotation

    const-string v0, "artists"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->artists:Ljava/util/List;

    iput-object p2, p0, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->album:Lcom/ar/music/app/data/remote/YtMusicClient$AlbumRef;

    return-void
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;Ljava/util/List;Lcom/ar/music/app/data/remote/YtMusicClient$AlbumRef;ILjava/lang/Object;)Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    iget-object p1, p0, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->artists:Ljava/util/List;

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    iget-object p2, p0, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->album:Lcom/ar/music/app/data/remote/YtMusicClient$AlbumRef;

    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->copy(Ljava/util/List;Lcom/ar/music/app/data/remote/YtMusicClient$AlbumRef;)Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->artists:Ljava/util/List;

    return-object v0
.end method

.method public final component2()Lcom/ar/music/app/data/remote/YtMusicClient$AlbumRef;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->album:Lcom/ar/music/app/data/remote/YtMusicClient$AlbumRef;

    return-object v0
.end method

.method public final copy(Ljava/util/List;Lcom/ar/music/app/data/remote/YtMusicClient$AlbumRef;)Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;",
            ">;",
            "Lcom/ar/music/app/data/remote/YtMusicClient$AlbumRef;",
            ")",
            "Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;"
        }
    .end annotation

    const-string v0, "artists"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;

    invoke-direct {v0, p1, p2}, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;-><init>(Ljava/util/List;Lcom/ar/music/app/data/remote/YtMusicClient$AlbumRef;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;

    iget-object v1, p0, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->artists:Ljava/util/List;

    iget-object v3, p1, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->artists:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->album:Lcom/ar/music/app/data/remote/YtMusicClient$AlbumRef;

    iget-object p1, p1, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->album:Lcom/ar/music/app/data/remote/YtMusicClient$AlbumRef;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public final getAlbum()Lcom/ar/music/app/data/remote/YtMusicClient$AlbumRef;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->album:Lcom/ar/music/app/data/remote/YtMusicClient$AlbumRef;

    return-object v0
.end method

.method public final getArtists()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/YtMusicClient$ArtistRef;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->artists:Ljava/util/List;

    return-object v0
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->artists:Ljava/util/List;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->album:Lcom/ar/music/app/data/remote/YtMusicClient$AlbumRef;

    if-nez v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Lcom/ar/music/app/data/remote/YtMusicClient$AlbumRef;->hashCode()I

    move-result v1

    :goto_0
    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    iget-object v0, p0, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->artists:Ljava/util/List;

    iget-object v1, p0, Lcom/ar/music/app/data/remote/YtMusicClient$ParsedRefs;->album:Lcom/ar/music/app/data/remote/YtMusicClient$AlbumRef;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "ParsedRefs(artists="

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", album="

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
