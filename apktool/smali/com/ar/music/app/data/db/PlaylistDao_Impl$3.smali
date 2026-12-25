.class Lcom/ar/music/app/data/db/PlaylistDao_Impl$3;
.super Landroidx/room/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/db/PlaylistDao_Impl;-><init>(Landroidx/room/v;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/room/j;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/ar/music/app/data/db/PlaylistDao_Impl;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/db/PlaylistDao_Impl;Landroidx/room/v;)V
    .locals 0

    iput-object p1, p0, Lcom/ar/music/app/data/db/PlaylistDao_Impl$3;->this$0:Lcom/ar/music/app/data/db/PlaylistDao_Impl;

    invoke-direct {p0, p2}, Landroidx/room/j;-><init>(Landroidx/room/v;)V

    return-void
.end method


# virtual methods
.method public bind(Ly1/e;Lcom/ar/music/app/data/db/PlaylistEntity;)V
    .locals 3

    .line 2
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/PlaylistEntity;->getId()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    invoke-interface {p1, v1, v0}, Ly1/c;->h(ILjava/lang/String;)V

    const/4 v0, 0x2

    .line 3
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/PlaylistEntity;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Ly1/c;->h(ILjava/lang/String;)V

    const/4 v0, 0x3

    .line 4
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/PlaylistEntity;->getDescription()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Ly1/c;->h(ILjava/lang/String;)V

    const/4 v0, 0x4

    .line 5
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/PlaylistEntity;->getTrackIdsJson()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Ly1/c;->h(ILjava/lang/String;)V

    const/4 v0, 0x5

    .line 6
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/PlaylistEntity;->getPaletteKey()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Ly1/c;->h(ILjava/lang/String;)V

    const/4 v0, 0x6

    .line 7
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/PlaylistEntity;->getArtStyle()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Ly1/c;->h(ILjava/lang/String;)V

    const/4 v0, 0x7

    .line 8
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/PlaylistEntity;->getCreatedAt()J

    move-result-wide v1

    invoke-interface {p1, v0, v1, v2}, Ly1/c;->E(IJ)V

    const/16 v0, 0x8

    .line 9
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/PlaylistEntity;->getId()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, v0, p2}, Ly1/c;->h(ILjava/lang/String;)V

    return-void
.end method

.method public bridge synthetic bind(Ly1/e;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/ar/music/app/data/db/PlaylistEntity;

    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/db/PlaylistDao_Impl$3;->bind(Ly1/e;Lcom/ar/music/app/data/db/PlaylistEntity;)V

    return-void
.end method

.method public createQuery()Ljava/lang/String;
    .locals 1

    const-string v0, "UPDATE `user_playlists` SET `id` = ?,`name` = ?,`description` = ?,`trackIdsJson` = ?,`paletteKey` = ?,`artStyle` = ?,`createdAt` = ? WHERE `id` = ?"

    return-object v0
.end method
