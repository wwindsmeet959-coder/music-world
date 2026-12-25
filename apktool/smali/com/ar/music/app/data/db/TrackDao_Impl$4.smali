.class Lcom/ar/music/app/data/db/TrackDao_Impl$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/db/TrackDao_Impl;->upsertAll(Ljava/util/List;Lu2/d;)Ljava/lang/Object;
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

.field final synthetic val$tracks:Ljava/util/List;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/db/TrackDao_Impl;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ar/music/app/data/db/TrackDao_Impl$4;->this$0:Lcom/ar/music/app/data/db/TrackDao_Impl;

    iput-object p2, p0, Lcom/ar/music/app/data/db/TrackDao_Impl$4;->val$tracks:Ljava/util/List;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ar/music/app/data/db/TrackDao_Impl$4;->call()Lq2/y;

    move-result-object v0

    return-object v0
.end method

.method public call()Lq2/y;
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackDao_Impl$4;->this$0:Lcom/ar/music/app/data/db/TrackDao_Impl;

    invoke-static {v0}, Lcom/ar/music/app/data/db/TrackDao_Impl;->a(Lcom/ar/music/app/data/db/TrackDao_Impl;)Landroidx/room/v;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/room/v;->beginTransaction()V

    .line 3
    :try_start_0
    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackDao_Impl$4;->this$0:Lcom/ar/music/app/data/db/TrackDao_Impl;

    invoke-static {v0}, Lcom/ar/music/app/data/db/TrackDao_Impl;->b(Lcom/ar/music/app/data/db/TrackDao_Impl;)Landroidx/room/l;

    move-result-object v0

    iget-object v1, p0, Lcom/ar/music/app/data/db/TrackDao_Impl$4;->val$tracks:Ljava/util/List;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    const-string v2, "entities"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 5
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    :try_start_1
    iget-object v3, v0, Landroidx/room/l;->a:Landroidx/room/k;

    invoke-virtual {v3, v2}, Landroidx/room/k;->insert(Ljava/lang/Object;)V
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteConstraintException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catch_0
    move-exception v3

    .line 7
    :try_start_2
    invoke-static {v3}, Landroidx/room/l;->a(Landroid/database/sqlite/SQLiteConstraintException;)V

    .line 8
    iget-object v3, v0, Landroidx/room/l;->b:Landroidx/room/j;

    invoke-virtual {v3, v2}, Landroidx/room/j;->handle(Ljava/lang/Object;)I

    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackDao_Impl$4;->this$0:Lcom/ar/music/app/data/db/TrackDao_Impl;

    invoke-static {v0}, Lcom/ar/music/app/data/db/TrackDao_Impl;->a(Lcom/ar/music/app/data/db/TrackDao_Impl;)Landroidx/room/v;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/room/v;->setTransactionSuccessful()V

    .line 10
    sget-object v0, Lq2/y;->a:Lq2/y;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 11
    iget-object v1, p0, Lcom/ar/music/app/data/db/TrackDao_Impl$4;->this$0:Lcom/ar/music/app/data/db/TrackDao_Impl;

    invoke-static {v1}, Lcom/ar/music/app/data/db/TrackDao_Impl;->a(Lcom/ar/music/app/data/db/TrackDao_Impl;)Landroidx/room/v;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/room/v;->endTransaction()V

    return-object v0

    :catchall_0
    move-exception v0

    iget-object v1, p0, Lcom/ar/music/app/data/db/TrackDao_Impl$4;->this$0:Lcom/ar/music/app/data/db/TrackDao_Impl;

    invoke-static {v1}, Lcom/ar/music/app/data/db/TrackDao_Impl;->a(Lcom/ar/music/app/data/db/TrackDao_Impl;)Landroidx/room/v;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/room/v;->endTransaction()V

    .line 12
    throw v0
.end method
