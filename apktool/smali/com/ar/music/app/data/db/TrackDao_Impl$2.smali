.class Lcom/ar/music/app/data/db/TrackDao_Impl$2;
.super Landroidx/room/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/db/TrackDao_Impl;-><init>(Landroidx/room/v;)V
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
.field final synthetic this$0:Lcom/ar/music/app/data/db/TrackDao_Impl;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/db/TrackDao_Impl;Landroidx/room/v;)V
    .locals 0

    iput-object p1, p0, Lcom/ar/music/app/data/db/TrackDao_Impl$2;->this$0:Lcom/ar/music/app/data/db/TrackDao_Impl;

    invoke-direct {p0, p2}, Landroidx/room/j;-><init>(Landroidx/room/v;)V

    return-void
.end method


# virtual methods
.method public bind(Ly1/e;Lcom/ar/music/app/data/db/TrackEntity;)V
    .locals 4

    .line 2
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/TrackEntity;->getId()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    invoke-interface {p1, v1, v0}, Ly1/c;->h(ILjava/lang/String;)V

    .line 3
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/TrackEntity;->getVideoId()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x2

    if-nez v0, :cond_0

    .line 4
    invoke-interface {p1, v1}, Ly1/c;->s(I)V

    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/TrackEntity;->getVideoId()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v1, v0}, Ly1/c;->h(ILjava/lang/String;)V

    :goto_0
    const/4 v0, 0x3

    .line 6
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/TrackEntity;->getTitle()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Ly1/c;->h(ILjava/lang/String;)V

    const/4 v0, 0x4

    .line 7
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/TrackEntity;->getArtistsJson()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Ly1/c;->h(ILjava/lang/String;)V

    const/4 v0, 0x5

    .line 8
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/TrackEntity;->getArtistLine()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Ly1/c;->h(ILjava/lang/String;)V

    const/4 v0, 0x6

    .line 9
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/TrackEntity;->getAlbumTitle()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Ly1/c;->h(ILjava/lang/String;)V

    .line 10
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/TrackEntity;->getDurationSec()I

    move-result v0

    int-to-long v0, v0

    const/4 v2, 0x7

    invoke-interface {p1, v2, v0, v1}, Ly1/c;->E(IJ)V

    .line 11
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/TrackEntity;->getArtworkUrl()Ljava/lang/String;

    move-result-object v0

    const/16 v1, 0x8

    if-nez v0, :cond_1

    .line 12
    invoke-interface {p1, v1}, Ly1/c;->s(I)V

    goto :goto_1

    .line 13
    :cond_1
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/TrackEntity;->getArtworkUrl()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v1, v0}, Ly1/c;->h(ILjava/lang/String;)V

    .line 14
    :goto_1
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/TrackEntity;->getPlays()Ljava/lang/String;

    move-result-object v0

    const/16 v1, 0x9

    if-nez v0, :cond_2

    .line 15
    invoke-interface {p1, v1}, Ly1/c;->s(I)V

    goto :goto_2

    .line 16
    :cond_2
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/TrackEntity;->getPlays()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v1, v0}, Ly1/c;->h(ILjava/lang/String;)V

    .line 17
    :goto_2
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/TrackEntity;->getExplicit()Z

    move-result v0

    const/16 v1, 0xa

    int-to-long v2, v0

    .line 18
    invoke-interface {p1, v1, v2, v3}, Ly1/c;->E(IJ)V

    const/16 v0, 0xb

    .line 19
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/TrackEntity;->getMood()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Ly1/c;->h(ILjava/lang/String;)V

    const/16 v0, 0xc

    .line 20
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/TrackEntity;->getProviderId()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Ly1/c;->h(ILjava/lang/String;)V

    const/16 v0, 0xd

    .line 21
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/TrackEntity;->getPaletteKey()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Ly1/c;->h(ILjava/lang/String;)V

    const/16 v0, 0xe

    .line 22
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/TrackEntity;->getArtStyle()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Ly1/c;->h(ILjava/lang/String;)V

    .line 23
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/TrackEntity;->isDemo()Z

    move-result v0

    const/16 v1, 0xf

    int-to-long v2, v0

    .line 24
    invoke-interface {p1, v1, v2, v3}, Ly1/c;->E(IJ)V

    const/16 v0, 0x10

    .line 25
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/TrackEntity;->getId()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, v0, p2}, Ly1/c;->h(ILjava/lang/String;)V

    return-void
.end method

.method public bridge synthetic bind(Ly1/e;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/ar/music/app/data/db/TrackEntity;

    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/db/TrackDao_Impl$2;->bind(Ly1/e;Lcom/ar/music/app/data/db/TrackEntity;)V

    return-void
.end method

.method public createQuery()Ljava/lang/String;
    .locals 1

    const-string v0, "UPDATE `tracks` SET `id` = ?,`videoId` = ?,`title` = ?,`artistsJson` = ?,`artistLine` = ?,`albumTitle` = ?,`durationSec` = ?,`artworkUrl` = ?,`plays` = ?,`explicit` = ?,`mood` = ?,`providerId` = ?,`paletteKey` = ?,`artStyle` = ?,`isDemo` = ? WHERE `id` = ?"

    return-object v0
.end method
