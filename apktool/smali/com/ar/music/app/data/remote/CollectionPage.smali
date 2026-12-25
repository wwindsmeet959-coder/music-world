.class public final Lcom/ar/music/app/data/remote/CollectionPage;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final browseId:Ljava/lang/String;

.field private final header:Lcom/ar/music/app/data/remote/HeaderInfo;

.field private final shelves:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/Shelf;",
            ">;"
        }
    .end annotation
.end field

.field private final tracks:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/RawTrack;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/ar/music/app/data/remote/HeaderInfo;Ljava/util/List;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/ar/music/app/data/remote/HeaderInfo;",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/Shelf;",
            ">;",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/RawTrack;",
            ">;)V"
        }
    .end annotation

    const-string v0, "browseId"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "shelves"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "tracks"

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/data/remote/CollectionPage;->browseId:Ljava/lang/String;

    iput-object p2, p0, Lcom/ar/music/app/data/remote/CollectionPage;->header:Lcom/ar/music/app/data/remote/HeaderInfo;

    iput-object p3, p0, Lcom/ar/music/app/data/remote/CollectionPage;->shelves:Ljava/util/List;

    iput-object p4, p0, Lcom/ar/music/app/data/remote/CollectionPage;->tracks:Ljava/util/List;

    return-void
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/remote/CollectionPage;Ljava/lang/String;Lcom/ar/music/app/data/remote/HeaderInfo;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/ar/music/app/data/remote/CollectionPage;
    .locals 0

    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_0

    iget-object p1, p0, Lcom/ar/music/app/data/remote/CollectionPage;->browseId:Ljava/lang/String;

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    iget-object p2, p0, Lcom/ar/music/app/data/remote/CollectionPage;->header:Lcom/ar/music/app/data/remote/HeaderInfo;

    :cond_1
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_2

    iget-object p3, p0, Lcom/ar/music/app/data/remote/CollectionPage;->shelves:Ljava/util/List;

    :cond_2
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_3

    iget-object p4, p0, Lcom/ar/music/app/data/remote/CollectionPage;->tracks:Ljava/util/List;

    :cond_3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ar/music/app/data/remote/CollectionPage;->copy(Ljava/lang/String;Lcom/ar/music/app/data/remote/HeaderInfo;Ljava/util/List;Ljava/util/List;)Lcom/ar/music/app/data/remote/CollectionPage;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/CollectionPage;->browseId:Ljava/lang/String;

    return-object v0
.end method

.method public final component2()Lcom/ar/music/app/data/remote/HeaderInfo;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/CollectionPage;->header:Lcom/ar/music/app/data/remote/HeaderInfo;

    return-object v0
.end method

.method public final component3()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/Shelf;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/remote/CollectionPage;->shelves:Ljava/util/List;

    return-object v0
.end method

.method public final component4()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/RawTrack;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/remote/CollectionPage;->tracks:Ljava/util/List;

    return-object v0
.end method

.method public final copy(Ljava/lang/String;Lcom/ar/music/app/data/remote/HeaderInfo;Ljava/util/List;Ljava/util/List;)Lcom/ar/music/app/data/remote/CollectionPage;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/ar/music/app/data/remote/HeaderInfo;",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/Shelf;",
            ">;",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/RawTrack;",
            ">;)",
            "Lcom/ar/music/app/data/remote/CollectionPage;"
        }
    .end annotation

    const-string v0, "browseId"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "shelves"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "tracks"

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/ar/music/app/data/remote/CollectionPage;

    invoke-direct {v0, p1, p2, p3, p4}, Lcom/ar/music/app/data/remote/CollectionPage;-><init>(Ljava/lang/String;Lcom/ar/music/app/data/remote/HeaderInfo;Ljava/util/List;Ljava/util/List;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/remote/CollectionPage;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/remote/CollectionPage;

    iget-object v1, p0, Lcom/ar/music/app/data/remote/CollectionPage;->browseId:Ljava/lang/String;

    iget-object v3, p1, Lcom/ar/music/app/data/remote/CollectionPage;->browseId:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ar/music/app/data/remote/CollectionPage;->header:Lcom/ar/music/app/data/remote/HeaderInfo;

    iget-object v3, p1, Lcom/ar/music/app/data/remote/CollectionPage;->header:Lcom/ar/music/app/data/remote/HeaderInfo;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/ar/music/app/data/remote/CollectionPage;->shelves:Ljava/util/List;

    iget-object v3, p1, Lcom/ar/music/app/data/remote/CollectionPage;->shelves:Ljava/util/List;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/ar/music/app/data/remote/CollectionPage;->tracks:Ljava/util/List;

    iget-object p1, p1, Lcom/ar/music/app/data/remote/CollectionPage;->tracks:Ljava/util/List;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    return v2

    :cond_5
    return v0
.end method

.method public final getBrowseId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/CollectionPage;->browseId:Ljava/lang/String;

    return-object v0
.end method

.method public final getHeader()Lcom/ar/music/app/data/remote/HeaderInfo;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/CollectionPage;->header:Lcom/ar/music/app/data/remote/HeaderInfo;

    return-object v0
.end method

.method public final getShelves()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/Shelf;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/remote/CollectionPage;->shelves:Ljava/util/List;

    return-object v0
.end method

.method public final getTracks()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/remote/RawTrack;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/remote/CollectionPage;->tracks:Ljava/util/List;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/ar/music/app/data/remote/CollectionPage;->browseId:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/remote/CollectionPage;->header:Lcom/ar/music/app/data/remote/HeaderInfo;

    if-nez v2, :cond_0

    const/4 v2, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Lcom/ar/music/app/data/remote/HeaderInfo;->hashCode()I

    move-result v2

    :goto_0
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ar/music/app/data/remote/CollectionPage;->shelves:Ljava/util/List;

    invoke-static {v2, v0, v1}, LB/j;->c(Ljava/util/List;II)I

    move-result v0

    iget-object v1, p0, Lcom/ar/music/app/data/remote/CollectionPage;->tracks:Ljava/util/List;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    iget-object v0, p0, Lcom/ar/music/app/data/remote/CollectionPage;->browseId:Ljava/lang/String;

    iget-object v1, p0, Lcom/ar/music/app/data/remote/CollectionPage;->header:Lcom/ar/music/app/data/remote/HeaderInfo;

    iget-object v2, p0, Lcom/ar/music/app/data/remote/CollectionPage;->shelves:Ljava/util/List;

    iget-object v3, p0, Lcom/ar/music/app/data/remote/CollectionPage;->tracks:Ljava/util/List;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "CollectionPage(browseId="

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", header="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", shelves="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", tracks="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
