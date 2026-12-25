.class Lcom/ar/music/app/data/db/TrackDao_Impl$8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/db/TrackDao_Impl;->prune(Ljava/util/List;Lu2/d;)Ljava/lang/Object;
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
.field final synthetic this$0:Lcom/ar/music/app/data/db/TrackDao_Impl;

.field final synthetic val$keep:Ljava/util/List;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/db/TrackDao_Impl;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ar/music/app/data/db/TrackDao_Impl$8;->this$0:Lcom/ar/music/app/data/db/TrackDao_Impl;

    iput-object p2, p0, Lcom/ar/music/app/data/db/TrackDao_Impl$8;->val$keep:Ljava/util/List;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1

    .line 16
    invoke-virtual {p0}, Lcom/ar/music/app/data/db/TrackDao_Impl$8;->call()Lq2/y;

    move-result-object v0

    return-object v0
.end method

.method public call()Lq2/y;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 2
    const-string v1, "DELETE FROM tracks WHERE id NOT IN ("

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3
    iget-object v1, p0, Lcom/ar/music/app/data/db/TrackDao_Impl$8;->val$keep:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    .line 4
    invoke-static {v1, v0}, Ld1/r;->b(ILjava/lang/StringBuilder;)V

    .line 5
    const-string v1, ") AND id NOT IN (SELECT trackId FROM downloads)"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/ar/music/app/data/db/TrackDao_Impl$8;->this$0:Lcom/ar/music/app/data/db/TrackDao_Impl;

    invoke-static {v1}, Lcom/ar/music/app/data/db/TrackDao_Impl;->a(Lcom/ar/music/app/data/db/TrackDao_Impl;)Landroidx/room/v;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroidx/room/v;->compileStatement(Ljava/lang/String;)Ly1/e;

    move-result-object v0

    .line 8
    iget-object v1, p0, Lcom/ar/music/app/data/db/TrackDao_Impl$8;->val$keep:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/4 v2, 0x1

    move v3, v2

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 9
    invoke-interface {v0, v3, v4}, Ly1/c;->h(ILjava/lang/String;)V

    add-int/2addr v3, v2

    goto :goto_0

    .line 10
    :cond_0
    iget-object v1, p0, Lcom/ar/music/app/data/db/TrackDao_Impl$8;->this$0:Lcom/ar/music/app/data/db/TrackDao_Impl;

    invoke-static {v1}, Lcom/ar/music/app/data/db/TrackDao_Impl;->a(Lcom/ar/music/app/data/db/TrackDao_Impl;)Landroidx/room/v;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/room/v;->beginTransaction()V

    .line 11
    :try_start_0
    invoke-interface {v0}, Ly1/e;->o()I

    .line 12
    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackDao_Impl$8;->this$0:Lcom/ar/music/app/data/db/TrackDao_Impl;

    invoke-static {v0}, Lcom/ar/music/app/data/db/TrackDao_Impl;->a(Lcom/ar/music/app/data/db/TrackDao_Impl;)Landroidx/room/v;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/room/v;->setTransactionSuccessful()V

    .line 13
    sget-object v0, Lq2/y;->a:Lq2/y;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    iget-object v1, p0, Lcom/ar/music/app/data/db/TrackDao_Impl$8;->this$0:Lcom/ar/music/app/data/db/TrackDao_Impl;

    invoke-static {v1}, Lcom/ar/music/app/data/db/TrackDao_Impl;->a(Lcom/ar/music/app/data/db/TrackDao_Impl;)Landroidx/room/v;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/room/v;->endTransaction()V

    return-object v0

    :catchall_0
    move-exception v0

    iget-object v1, p0, Lcom/ar/music/app/data/db/TrackDao_Impl$8;->this$0:Lcom/ar/music/app/data/db/TrackDao_Impl;

    invoke-static {v1}, Lcom/ar/music/app/data/db/TrackDao_Impl;->a(Lcom/ar/music/app/data/db/TrackDao_Impl;)Landroidx/room/v;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/room/v;->endTransaction()V

    .line 15
    throw v0
.end method
