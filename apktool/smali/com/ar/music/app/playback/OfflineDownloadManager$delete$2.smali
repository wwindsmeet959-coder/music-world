.class final Lcom/ar/music/app/playback/OfflineDownloadManager$delete$2;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/playback/OfflineDownloadManager;->delete(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;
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
    c = "com.ar.music.app.playback.OfflineDownloadManager$delete$2"
    f = "OfflineDownloadManager.kt"
    l = {
        0x4a,
        0x4e
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field final synthetic $trackId:Ljava/lang/String;

.field private synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/ar/music/app/playback/OfflineDownloadManager;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/playback/OfflineDownloadManager;Ljava/lang/String;Lu2/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ar/music/app/playback/OfflineDownloadManager;",
            "Ljava/lang/String;",
            "Lu2/d;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ar/music/app/playback/OfflineDownloadManager$delete$2;->this$0:Lcom/ar/music/app/playback/OfflineDownloadManager;

    iput-object p2, p0, Lcom/ar/music/app/playback/OfflineDownloadManager$delete$2;->$trackId:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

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

    new-instance v0, Lcom/ar/music/app/playback/OfflineDownloadManager$delete$2;

    iget-object v1, p0, Lcom/ar/music/app/playback/OfflineDownloadManager$delete$2;->this$0:Lcom/ar/music/app/playback/OfflineDownloadManager;

    iget-object v2, p0, Lcom/ar/music/app/playback/OfflineDownloadManager$delete$2;->$trackId:Ljava/lang/String;

    invoke-direct {v0, v1, v2, p2}, Lcom/ar/music/app/playback/OfflineDownloadManager$delete$2;-><init>(Lcom/ar/music/app/playback/OfflineDownloadManager;Ljava/lang/String;Lu2/d;)V

    iput-object p1, v0, Lcom/ar/music/app/playback/OfflineDownloadManager$delete$2;->L$0:Ljava/lang/Object;

    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/playback/OfflineDownloadManager$delete$2;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lcom/ar/music/app/playback/OfflineDownloadManager$delete$2;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lcom/ar/music/app/playback/OfflineDownloadManager$delete$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/playback/OfflineDownloadManager$delete$2;->invoke(LQ2/w;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lcom/ar/music/app/playback/OfflineDownloadManager$delete$2;->label:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, Lcom/ar/music/app/playback/OfflineDownloadManager$delete$2;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/ar/music/app/data/DownloadRecord;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_3

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Lcom/ar/music/app/playback/OfflineDownloadManager$delete$2;->L$0:Ljava/lang/Object;

    check-cast v1, LQ2/w;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/ar/music/app/playback/OfflineDownloadManager$delete$2;->L$0:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    iget-object v1, p0, Lcom/ar/music/app/playback/OfflineDownloadManager$delete$2;->this$0:Lcom/ar/music/app/playback/OfflineDownloadManager;

    invoke-static {v1}, Lcom/ar/music/app/playback/OfflineDownloadManager;->access$getDownloadDao$p(Lcom/ar/music/app/playback/OfflineDownloadManager;)Lcom/ar/music/app/data/db/DownloadDao;

    move-result-object v1

    iget-object v4, p0, Lcom/ar/music/app/playback/OfflineDownloadManager$delete$2;->$trackId:Ljava/lang/String;

    iput-object p1, p0, Lcom/ar/music/app/playback/OfflineDownloadManager$delete$2;->L$0:Ljava/lang/Object;

    iput v3, p0, Lcom/ar/music/app/playback/OfflineDownloadManager$delete$2;->label:I

    invoke-interface {v1, v4, p0}, Lcom/ar/music/app/data/db/DownloadDao;->byTrackId(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    check-cast p1, Lcom/ar/music/app/data/db/DownloadEntity;

    if-eqz p1, :cond_4

    invoke-static {p1}, Lcom/ar/music/app/data/db/DbKt;->toModel(Lcom/ar/music/app/data/db/DownloadEntity;)Lcom/ar/music/app/data/DownloadRecord;

    move-result-object p1

    goto :goto_1

    :cond_4
    const/4 p1, 0x0

    :goto_1
    if-eqz p1, :cond_5

    :try_start_0
    new-instance v1, Ljava/io/File;

    invoke-virtual {p1}, Lcom/ar/music/app/data/DownloadRecord;->getFilePath()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->delete()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v1

    invoke-static {v1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :cond_5
    :goto_2
    iget-object v1, p0, Lcom/ar/music/app/playback/OfflineDownloadManager$delete$2;->this$0:Lcom/ar/music/app/playback/OfflineDownloadManager;

    invoke-static {v1}, Lcom/ar/music/app/playback/OfflineDownloadManager;->access$getDownloadDao$p(Lcom/ar/music/app/playback/OfflineDownloadManager;)Lcom/ar/music/app/data/db/DownloadDao;

    move-result-object v1

    iget-object v3, p0, Lcom/ar/music/app/playback/OfflineDownloadManager$delete$2;->$trackId:Ljava/lang/String;

    iput-object p1, p0, Lcom/ar/music/app/playback/OfflineDownloadManager$delete$2;->L$0:Ljava/lang/Object;

    iput v2, p0, Lcom/ar/music/app/playback/OfflineDownloadManager$delete$2;->label:I

    invoke-interface {v1, v3, p0}, Lcom/ar/music/app/data/db/DownloadDao;->delete(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_6

    return-object v0

    :cond_6
    move-object v0, p1

    :goto_3
    return-object v0
.end method
