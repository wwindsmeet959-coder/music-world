.class Lcom/ar/music/app/data/db/DownloadDao_Impl$3;
.super Landroidx/room/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/db/DownloadDao_Impl;-><init>(Landroidx/room/v;)V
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
.field final synthetic this$0:Lcom/ar/music/app/data/db/DownloadDao_Impl;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/db/DownloadDao_Impl;Landroidx/room/v;)V
    .locals 0

    iput-object p1, p0, Lcom/ar/music/app/data/db/DownloadDao_Impl$3;->this$0:Lcom/ar/music/app/data/db/DownloadDao_Impl;

    invoke-direct {p0, p2}, Landroidx/room/j;-><init>(Landroidx/room/v;)V

    return-void
.end method


# virtual methods
.method public bind(Ly1/e;Lcom/ar/music/app/data/db/DownloadEntity;)V
    .locals 3

    .line 2
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/DownloadEntity;->getTrackId()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    invoke-interface {p1, v1, v0}, Ly1/c;->h(ILjava/lang/String;)V

    const/4 v0, 0x2

    .line 3
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/DownloadEntity;->getVideoId()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Ly1/c;->h(ILjava/lang/String;)V

    const/4 v0, 0x3

    .line 4
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/DownloadEntity;->getTitle()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Ly1/c;->h(ILjava/lang/String;)V

    const/4 v0, 0x4

    .line 5
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/DownloadEntity;->getArtist()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Ly1/c;->h(ILjava/lang/String;)V

    const/4 v0, 0x5

    .line 6
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/DownloadEntity;->getFilePath()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Ly1/c;->h(ILjava/lang/String;)V

    .line 7
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/DownloadEntity;->getMimeType()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x6

    if-nez v0, :cond_0

    .line 8
    invoke-interface {p1, v1}, Ly1/c;->s(I)V

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/DownloadEntity;->getMimeType()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v1, v0}, Ly1/c;->h(ILjava/lang/String;)V

    .line 10
    :goto_0
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/DownloadEntity;->getQuality()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x7

    if-nez v0, :cond_1

    .line 11
    invoke-interface {p1, v1}, Ly1/c;->s(I)V

    goto :goto_1

    .line 12
    :cond_1
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/DownloadEntity;->getQuality()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v1, v0}, Ly1/c;->h(ILjava/lang/String;)V

    :goto_1
    const/16 v0, 0x8

    .line 13
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/DownloadEntity;->getSizeBytes()J

    move-result-wide v1

    invoke-interface {p1, v0, v1, v2}, Ly1/c;->E(IJ)V

    const/16 v0, 0x9

    .line 14
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/DownloadEntity;->getCreatedAt()J

    move-result-wide v1

    invoke-interface {p1, v0, v1, v2}, Ly1/c;->E(IJ)V

    const/16 v0, 0xa

    .line 15
    invoke-virtual {p2}, Lcom/ar/music/app/data/db/DownloadEntity;->getTrackId()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, v0, p2}, Ly1/c;->h(ILjava/lang/String;)V

    return-void
.end method

.method public bridge synthetic bind(Ly1/e;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/ar/music/app/data/db/DownloadEntity;

    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/db/DownloadDao_Impl$3;->bind(Ly1/e;Lcom/ar/music/app/data/db/DownloadEntity;)V

    return-void
.end method

.method public createQuery()Ljava/lang/String;
    .locals 1

    const-string v0, "UPDATE `downloads` SET `trackId` = ?,`videoId` = ?,`title` = ?,`artist` = ?,`filePath` = ?,`mimeType` = ?,`quality` = ?,`sizeBytes` = ?,`createdAt` = ? WHERE `trackId` = ?"

    return-object v0
.end method
