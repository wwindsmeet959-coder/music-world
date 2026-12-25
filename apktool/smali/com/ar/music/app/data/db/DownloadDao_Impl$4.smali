.class Lcom/ar/music/app/data/db/DownloadDao_Impl$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/db/DownloadDao_Impl;->delete(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Lq2/y;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/ar/music/app/data/db/DownloadDao_Impl;

.field final synthetic val$trackId:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/db/DownloadDao_Impl;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ar/music/app/data/db/DownloadDao_Impl$4;->this$0:Lcom/ar/music/app/data/db/DownloadDao_Impl;

    iput-object p2, p0, Lcom/ar/music/app/data/db/DownloadDao_Impl$4;->val$trackId:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ar/music/app/data/db/DownloadDao_Impl$4;->call()Lq2/y;

    move-result-object v0

    return-object v0
.end method

.method public call()Lq2/y;
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/ar/music/app/data/db/DownloadDao_Impl$4;->this$0:Lcom/ar/music/app/data/db/DownloadDao_Impl;

    invoke-static {v0}, Lcom/ar/music/app/data/db/DownloadDao_Impl;->b(Lcom/ar/music/app/data/db/DownloadDao_Impl;)Landroidx/room/A;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/room/A;->acquire()Ly1/e;

    move-result-object v0

    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, Lcom/ar/music/app/data/db/DownloadDao_Impl$4;->val$trackId:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Ly1/c;->h(ILjava/lang/String;)V

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/ar/music/app/data/db/DownloadDao_Impl$4;->this$0:Lcom/ar/music/app/data/db/DownloadDao_Impl;

    invoke-static {v1}, Lcom/ar/music/app/data/db/DownloadDao_Impl;->a(Lcom/ar/music/app/data/db/DownloadDao_Impl;)Landroidx/room/v;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/room/v;->beginTransaction()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    :try_start_1
    invoke-interface {v0}, Ly1/e;->o()I

    .line 6
    iget-object v1, p0, Lcom/ar/music/app/data/db/DownloadDao_Impl$4;->this$0:Lcom/ar/music/app/data/db/DownloadDao_Impl;

    invoke-static {v1}, Lcom/ar/music/app/data/db/DownloadDao_Impl;->a(Lcom/ar/music/app/data/db/DownloadDao_Impl;)Landroidx/room/v;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/room/v;->setTransactionSuccessful()V

    .line 7
    sget-object v1, Lq2/y;->a:Lq2/y;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 8
    :try_start_2
    iget-object v2, p0, Lcom/ar/music/app/data/db/DownloadDao_Impl$4;->this$0:Lcom/ar/music/app/data/db/DownloadDao_Impl;

    invoke-static {v2}, Lcom/ar/music/app/data/db/DownloadDao_Impl;->a(Lcom/ar/music/app/data/db/DownloadDao_Impl;)Landroidx/room/v;

    move-result-object v2

    invoke-virtual {v2}, Landroidx/room/v;->endTransaction()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 9
    iget-object v2, p0, Lcom/ar/music/app/data/db/DownloadDao_Impl$4;->this$0:Lcom/ar/music/app/data/db/DownloadDao_Impl;

    invoke-static {v2}, Lcom/ar/music/app/data/db/DownloadDao_Impl;->b(Lcom/ar/music/app/data/db/DownloadDao_Impl;)Landroidx/room/A;

    move-result-object v2

    invoke-virtual {v2, v0}, Landroidx/room/A;->release(Ly1/e;)V

    return-object v1

    :catchall_0
    move-exception v1

    goto :goto_0

    :catchall_1
    move-exception v1

    .line 10
    :try_start_3
    iget-object v2, p0, Lcom/ar/music/app/data/db/DownloadDao_Impl$4;->this$0:Lcom/ar/music/app/data/db/DownloadDao_Impl;

    invoke-static {v2}, Lcom/ar/music/app/data/db/DownloadDao_Impl;->a(Lcom/ar/music/app/data/db/DownloadDao_Impl;)Landroidx/room/v;

    move-result-object v2

    invoke-virtual {v2}, Landroidx/room/v;->endTransaction()V

    .line 11
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 12
    :goto_0
    iget-object v2, p0, Lcom/ar/music/app/data/db/DownloadDao_Impl$4;->this$0:Lcom/ar/music/app/data/db/DownloadDao_Impl;

    invoke-static {v2}, Lcom/ar/music/app/data/db/DownloadDao_Impl;->b(Lcom/ar/music/app/data/db/DownloadDao_Impl;)Landroidx/room/A;

    move-result-object v2

    invoke-virtual {v2, v0}, Landroidx/room/A;->release(Ly1/e;)V

    .line 13
    throw v1
.end method
