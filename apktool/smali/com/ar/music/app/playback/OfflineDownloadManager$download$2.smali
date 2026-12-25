.class final Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/playback/OfflineDownloadManager;->download(Lcom/ar/music/app/data/Track;LD2/c;Lu2/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lw2/i;",
        "LD2/e;"
    }
.end annotation

.annotation runtime Lw2/e;
    c = "com.ar.music.app.playback.OfflineDownloadManager$download$2"
    f = "OfflineDownloadManager.kt"
    l = {
        0x25,
        0x39
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field final synthetic $onProgress:LD2/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LD2/c;"
        }
    .end annotation
.end field

.field final synthetic $track:Lcom/ar/music/app/data/Track;

.field L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/ar/music/app/playback/OfflineDownloadManager;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/Track;Lcom/ar/music/app/playback/OfflineDownloadManager;LD2/c;Lu2/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ar/music/app/data/Track;",
            "Lcom/ar/music/app/playback/OfflineDownloadManager;",
            "LD2/c;",
            "Lu2/d;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->$track:Lcom/ar/music/app/data/Track;

    iput-object p2, p0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->this$0:Lcom/ar/music/app/playback/OfflineDownloadManager;

    iput-object p3, p0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->$onProgress:LD2/c;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lu2/d;",
            ")",
            "Lu2/d;"
        }
    .end annotation

    new-instance p1, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;

    iget-object v0, p0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->$track:Lcom/ar/music/app/data/Track;

    iget-object v1, p0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->this$0:Lcom/ar/music/app/playback/OfflineDownloadManager;

    iget-object v2, p0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->$onProgress:LD2/c;

    invoke-direct {p1, v0, v1, v2, p2}, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;-><init>(Lcom/ar/music/app/data/Track;Lcom/ar/music/app/playback/OfflineDownloadManager;LD2/c;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(LQ2/w;Lu2/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQ2/w;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->invoke(LQ2/w;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    move-object/from16 v0, p0

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_1

    if-ne v2, v3, :cond_0

    iget-object v1, v0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->L$0:Ljava/lang/Object;

    check-cast v1, Lcom/ar/music/app/data/DownloadRecord;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_1

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    iget-object v2, v0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->L$0:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object/from16 v4, p1

    :cond_2
    move-object v7, v2

    goto :goto_0

    :cond_3
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object v2, v0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->$track:Lcom/ar/music/app/data/Track;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getVideoId()Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_4

    iget-object v2, v0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->$track:Lcom/ar/music/app/data/Track;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v2

    const-string v5, "ytm-"

    invoke-static {v2, v5}, LN2/o;->O0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    :cond_4
    invoke-static {v2}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    new-instance v5, Ljava/io/File;

    iget-object v6, v0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->this$0:Lcom/ar/music/app/playback/OfflineDownloadManager;

    invoke-static {v6}, Lcom/ar/music/app/playback/OfflineDownloadManager;->access$getDir(Lcom/ar/music/app/playback/OfflineDownloadManager;)Ljava/io/File;

    move-result-object v6

    const-string v7, ".download"

    invoke-static {v2, v7}, LB/j;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-direct {v5, v6, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    iget-object v6, v0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->this$0:Lcom/ar/music/app/playback/OfflineDownloadManager;

    invoke-static {v6}, Lcom/ar/music/app/playback/OfflineDownloadManager;->access$getApi$p(Lcom/ar/music/app/playback/OfflineDownloadManager;)Lcom/ar/music/app/data/remote/ArApi;

    move-result-object v6

    iget-object v7, v0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->$track:Lcom/ar/music/app/data/Track;

    iget-object v8, v0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->$onProgress:LD2/c;

    iput-object v2, v0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->L$0:Ljava/lang/Object;

    iput v4, v0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->label:I

    invoke-virtual {v6, v7, v5, v8, v0}, Lcom/ar/music/app/data/remote/ArApi;->downloadToFile(Lcom/ar/music/app/data/Track;Ljava/io/File;LD2/c;Lu2/d;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v1, :cond_2

    return-object v1

    :goto_0
    check-cast v4, Lcom/ar/music/app/data/remote/DownloadedAudio;

    iget-object v2, v0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->this$0:Lcom/ar/music/app/playback/OfflineDownloadManager;

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/DownloadedAudio;->getMimeType()Ljava/lang/String;

    move-result-object v5

    invoke-static {v2, v5}, Lcom/ar/music/app/playback/OfflineDownloadManager;->access$extensionFor(Lcom/ar/music/app/playback/OfflineDownloadManager;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    new-instance v5, Ljava/io/File;

    iget-object v6, v0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->this$0:Lcom/ar/music/app/playback/OfflineDownloadManager;

    invoke-static {v6}, Lcom/ar/music/app/playback/OfflineDownloadManager;->access$getDir(Lcom/ar/music/app/playback/OfflineDownloadManager;)Ljava/io/File;

    move-result-object v6

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v9, "."

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-direct {v5, v6, v8}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    move-result v6

    if-eqz v6, :cond_5

    invoke-virtual {v5}, Ljava/io/File;->delete()Z

    :cond_5
    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/DownloadedAudio;->getFile()Ljava/io/File;

    move-result-object v6

    invoke-virtual {v6, v5}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    move-result v6

    if-nez v6, :cond_6

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/DownloadedAudio;->getFile()Ljava/io/File;

    move-result-object v6

    invoke-static {v6, v5}, LB2/c;->f0(Ljava/io/File;Ljava/io/File;)V

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/DownloadedAudio;->getFile()Ljava/io/File;

    move-result-object v6

    invoke-virtual {v6}, Ljava/io/File;->delete()Z

    :cond_6
    iget-object v6, v0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->this$0:Lcom/ar/music/app/playback/OfflineDownloadManager;

    iget-object v8, v0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->$track:Lcom/ar/music/app/data/Track;

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/DownloadedAudio;->getMimeType()Ljava/lang/String;

    move-result-object v9

    invoke-static {v6, v5, v8, v9, v2}, Lcom/ar/music/app/playback/OfflineDownloadManager;->access$publishToDeviceDownloads(Lcom/ar/music/app/playback/OfflineDownloadManager;Ljava/io/File;Lcom/ar/music/app/data/Track;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v2, Lcom/ar/music/app/data/DownloadRecord;

    iget-object v6, v0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->$track:Lcom/ar/music/app/data/Track;

    invoke-virtual {v6}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v6

    iget-object v8, v0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->$track:Lcom/ar/music/app/data/Track;

    invoke-virtual {v8}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v8

    iget-object v9, v0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->$track:Lcom/ar/music/app/data/Track;

    invoke-virtual {v9}, Lcom/ar/music/app/data/Track;->getArtistLineDisplay()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v10

    const-string v11, "getAbsolutePath(...)"

    invoke-static {v11, v10}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/DownloadedAudio;->getMimeType()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/DownloadedAudio;->getQuality()Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_7

    const-string v4, "High quality"

    :cond_7
    move-object v12, v4

    invoke-virtual {v5}, Ljava/io/File;->length()J

    move-result-wide v13

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v15

    move-object v5, v2

    invoke-direct/range {v5 .. v16}, Lcom/ar/music/app/data/DownloadRecord;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJ)V

    iget-object v4, v0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->this$0:Lcom/ar/music/app/playback/OfflineDownloadManager;

    invoke-static {v4}, Lcom/ar/music/app/playback/OfflineDownloadManager;->access$getDownloadDao$p(Lcom/ar/music/app/playback/OfflineDownloadManager;)Lcom/ar/music/app/data/db/DownloadDao;

    move-result-object v4

    new-instance v15, Lcom/ar/music/app/data/db/DownloadEntity;

    invoke-virtual {v2}, Lcom/ar/music/app/data/DownloadRecord;->getTrackId()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2}, Lcom/ar/music/app/data/DownloadRecord;->getVideoId()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v2}, Lcom/ar/music/app/data/DownloadRecord;->getTitle()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v2}, Lcom/ar/music/app/data/DownloadRecord;->getArtist()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v2}, Lcom/ar/music/app/data/DownloadRecord;->getFilePath()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v2}, Lcom/ar/music/app/data/DownloadRecord;->getMimeType()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v2}, Lcom/ar/music/app/data/DownloadRecord;->getQuality()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v2}, Lcom/ar/music/app/data/DownloadRecord;->getSizeBytes()J

    move-result-wide v13

    invoke-virtual {v2}, Lcom/ar/music/app/data/DownloadRecord;->getCreatedAt()J

    move-result-wide v16

    move-object v5, v15

    move-object/from16 v18, v15

    move-wide/from16 v15, v16

    invoke-direct/range {v5 .. v16}, Lcom/ar/music/app/data/db/DownloadEntity;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJ)V

    iput-object v2, v0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->L$0:Ljava/lang/Object;

    iput v3, v0, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;->label:I

    move-object/from16 v3, v18

    invoke-interface {v4, v3, v0}, Lcom/ar/music/app/data/db/DownloadDao;->upsert(Lcom/ar/music/app/data/db/DownloadEntity;Lu2/d;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v1, :cond_8

    return-object v1

    :cond_8
    move-object v1, v2

    :goto_1
    return-object v1
.end method
