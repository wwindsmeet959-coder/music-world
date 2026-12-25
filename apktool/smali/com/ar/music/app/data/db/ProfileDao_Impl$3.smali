.class Lcom/ar/music/app/data/db/ProfileDao_Impl$3;
.super Landroidx/room/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/db/ProfileDao_Impl;-><init>(Landroidx/room/v;)V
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
.field final synthetic this$0:Lcom/ar/music/app/data/db/ProfileDao_Impl;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/db/ProfileDao_Impl;Landroidx/room/v;)V
    .locals 0

    iput-object p1, p0, Lcom/ar/music/app/data/db/ProfileDao_Impl$3;->this$0:Lcom/ar/music/app/data/db/ProfileDao_Impl;

    invoke-direct {p0, p2}, Landroidx/room/j;-><init>(Landroidx/room/v;)V

    return-void
.end method


# virtual methods
.method public bind(Ly1/e;Lcom/ar/music/app/data/db/ProfileEntity;)V
    .locals 4

    .line 2
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/ProfileEntity;->getId()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    invoke-interface {p1, v1, v0}, Ly1/c;->h(ILjava/lang/String;)V

    const/4 v0, 0x2

    .line 3
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/ProfileEntity;->getUsername()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Ly1/c;->h(ILjava/lang/String;)V

    const/4 v0, 0x3

    .line 4
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/ProfileEntity;->getDisplayName()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Ly1/c;->h(ILjava/lang/String;)V

    const/4 v0, 0x4

    .line 5
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/ProfileEntity;->getBio()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Ly1/c;->h(ILjava/lang/String;)V

    const/4 v0, 0x5

    .line 6
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/ProfileEntity;->getLocation()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Ly1/c;->h(ILjava/lang/String;)V

    .line 7
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/ProfileEntity;->getAvatarFile()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x6

    if-nez v0, :cond_0

    .line 8
    invoke-interface {p1, v1}, Ly1/c;->s(I)V

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/ProfileEntity;->getAvatarFile()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v1, v0}, Ly1/c;->h(ILjava/lang/String;)V

    :goto_0
    const/4 v0, 0x7

    .line 10
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/ProfileEntity;->getThemeKey()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Ly1/c;->h(ILjava/lang/String;)V

    const/16 v0, 0x8

    .line 11
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/ProfileEntity;->getGenresJson()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Ly1/c;->h(ILjava/lang/String;)V

    const/16 v0, 0x9

    .line 12
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/ProfileEntity;->getArtistsJson()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Ly1/c;->h(ILjava/lang/String;)V

    .line 13
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/ProfileEntity;->isPrivate()Z

    move-result v0

    const/16 v1, 0xa

    int-to-long v2, v0

    .line 14
    invoke-interface {p1, v1, v2, v3}, Ly1/c;->E(IJ)V

    .line 15
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/ProfileEntity;->getShowListeningHistory()Z

    move-result v0

    const/16 v1, 0xb

    int-to-long v2, v0

    .line 16
    invoke-interface {p1, v1, v2, v3}, Ly1/c;->E(IJ)V

    .line 17
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/ProfileEntity;->getShowRecentlyPlayed()Z

    move-result v0

    const/16 v1, 0xc

    int-to-long v2, v0

    .line 18
    invoke-interface {p1, v1, v2, v3}, Ly1/c;->E(IJ)V

    .line 19
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/ProfileEntity;->getShowProfilePicture()Z

    move-result v0

    const/16 v1, 0xd

    int-to-long v2, v0

    .line 20
    invoke-interface {p1, v1, v2, v3}, Ly1/c;->E(IJ)V

    const/16 v0, 0xe

    .line 21
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/ProfileEntity;->getCreatedAt()J

    move-result-wide v1

    invoke-interface {p1, v0, v1, v2}, Ly1/c;->E(IJ)V

    const/16 v0, 0xf

    .line 22
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/ProfileEntity;->getUpdatedAt()J

    move-result-wide v1

    invoke-interface {p1, v0, v1, v2}, Ly1/c;->E(IJ)V

    const/16 v0, 0x10

    .line 23
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/ProfileEntity;->getId()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, v0, p2}, Ly1/c;->h(ILjava/lang/String;)V

    return-void
.end method

.method public bridge synthetic bind(Ly1/e;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/ar/music/app/data/db/ProfileEntity;

    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/db/ProfileDao_Impl$3;->bind(Ly1/e;Lcom/ar/music/app/data/db/ProfileEntity;)V

    return-void
.end method

.method public createQuery()Ljava/lang/String;
    .locals 1

    const-string v0, "UPDATE `profiles` SET `id` = ?,`username` = ?,`displayName` = ?,`bio` = ?,`location` = ?,`avatarFile` = ?,`themeKey` = ?,`genresJson` = ?,`artistsJson` = ?,`isPrivate` = ?,`showListeningHistory` = ?,`showRecentlyPlayed` = ?,`showProfilePicture` = ?,`createdAt` = ?,`updatedAt` = ? WHERE `id` = ?"

    return-object v0
.end method
