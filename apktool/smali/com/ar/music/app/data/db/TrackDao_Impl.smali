.class public final Lcom/ar/music/app/data/db/TrackDao_Impl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ar/music/app/data/db/TrackDao;


# instance fields
.field private final __db:Landroidx/room/v;

.field private final __upsertionAdapterOfTrackEntity:Landroidx/room/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/room/l;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/room/v;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/data/db/TrackDao_Impl;->__db:Landroidx/room/v;

    new-instance v0, Landroidx/room/l;

    new-instance v1, Lcom/ar/music/app/data/db/TrackDao_Impl$1;

    invoke-direct {v1, p0, p1}, Lcom/ar/music/app/data/db/TrackDao_Impl$1;-><init>(Lcom/ar/music/app/data/db/TrackDao_Impl;Landroidx/room/v;)V

    new-instance v2, Lcom/ar/music/app/data/db/TrackDao_Impl$2;

    invoke-direct {v2, p0, p1}, Lcom/ar/music/app/data/db/TrackDao_Impl$2;-><init>(Lcom/ar/music/app/data/db/TrackDao_Impl;Landroidx/room/v;)V

    invoke-direct {v0, v1, v2}, Landroidx/room/l;-><init>(Landroidx/room/k;Landroidx/room/j;)V

    iput-object v0, p0, Lcom/ar/music/app/data/db/TrackDao_Impl;->__upsertionAdapterOfTrackEntity:Landroidx/room/l;

    return-void
.end method

.method public static bridge synthetic a(Lcom/ar/music/app/data/db/TrackDao_Impl;)Landroidx/room/v;
    .locals 0

    iget-object p0, p0, Lcom/ar/music/app/data/db/TrackDao_Impl;->__db:Landroidx/room/v;

    return-object p0
.end method

.method public static bridge synthetic b(Lcom/ar/music/app/data/db/TrackDao_Impl;)Landroidx/room/l;
    .locals 0

    iget-object p0, p0, Lcom/ar/music/app/data/db/TrackDao_Impl;->__upsertionAdapterOfTrackEntity:Landroidx/room/l;

    return-object p0
.end method

.method public static getRequiredConverters()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "*>;>;"
        }
    .end annotation

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public byIds(Ljava/util/List;Lu2/d;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "SELECT * FROM tracks WHERE id IN ("

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    invoke-static {v1, v0}, Ld1/r;->b(ILjava/lang/StringBuilder;)V

    const-string v2, ")"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Landroidx/room/y;->b(ILjava/lang/String;)Landroidx/room/y;

    move-result-object v0

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 v1, 0x1

    move v2, v1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v0, v2, v3}, Landroidx/room/y;->h(ILjava/lang/String;)V

    add-int/2addr v2, v1

    goto :goto_0

    :cond_0
    new-instance p1, Landroid/os/CancellationSignal;

    invoke-direct {p1}, Landroid/os/CancellationSignal;-><init>()V

    iget-object v1, p0, Lcom/ar/music/app/data/db/TrackDao_Impl;->__db:Landroidx/room/v;

    new-instance v2, Lcom/ar/music/app/data/db/TrackDao_Impl$6;

    invoke-direct {v2, p0, v0}, Lcom/ar/music/app/data/db/TrackDao_Impl$6;-><init>(Lcom/ar/music/app/data/db/TrackDao_Impl;Landroidx/room/y;)V

    invoke-static {v1, p1, v2, p2}, Landroidx/room/h;->a(Landroidx/room/v;Landroid/os/CancellationSignal;Ljava/util/concurrent/Callable;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public count(Lu2/d;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    const-string v0, "SELECT COUNT(*) FROM tracks"

    const/4 v1, 0x0

    invoke-static {v1, v0}, Landroidx/room/y;->b(ILjava/lang/String;)Landroidx/room/y;

    move-result-object v0

    new-instance v1, Landroid/os/CancellationSignal;

    invoke-direct {v1}, Landroid/os/CancellationSignal;-><init>()V

    iget-object v2, p0, Lcom/ar/music/app/data/db/TrackDao_Impl;->__db:Landroidx/room/v;

    new-instance v3, Lcom/ar/music/app/data/db/TrackDao_Impl$7;

    invoke-direct {v3, p0, v0}, Lcom/ar/music/app/data/db/TrackDao_Impl$7;-><init>(Lcom/ar/music/app/data/db/TrackDao_Impl;Landroidx/room/y;)V

    invoke-static {v2, v1, v3, p1}, Landroidx/room/h;->a(Landroidx/room/v;Landroid/os/CancellationSignal;Ljava/util/concurrent/Callable;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public observeAll()LT2/f;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LT2/f;"
        }
    .end annotation

    const-string v0, "SELECT * FROM tracks"

    const/4 v1, 0x0

    invoke-static {v1, v0}, Landroidx/room/y;->b(ILjava/lang/String;)Landroidx/room/y;

    move-result-object v0

    iget-object v1, p0, Lcom/ar/music/app/data/db/TrackDao_Impl;->__db:Landroidx/room/v;

    const-string v2, "tracks"

    filled-new-array {v2}, [Ljava/lang/String;

    move-result-object v2

    new-instance v3, Lcom/ar/music/app/data/db/TrackDao_Impl$5;

    invoke-direct {v3, p0, v0}, Lcom/ar/music/app/data/db/TrackDao_Impl$5;-><init>(Lcom/ar/music/app/data/db/TrackDao_Impl;Landroidx/room/y;)V

    new-instance v0, Landroidx/room/e;

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, Landroidx/room/e;-><init>(Landroidx/room/v;[Ljava/lang/String;Ljava/util/concurrent/Callable;Lu2/d;)V

    new-instance v1, LA/G;

    invoke-direct {v1, v0}, LA/G;-><init>(LD2/e;)V

    return-object v1
.end method

.method public prune(Ljava/util/List;Lu2/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackDao_Impl;->__db:Landroidx/room/v;

    new-instance v1, Lcom/ar/music/app/data/db/TrackDao_Impl$8;

    invoke-direct {v1, p0, p1}, Lcom/ar/music/app/data/db/TrackDao_Impl$8;-><init>(Lcom/ar/music/app/data/db/TrackDao_Impl;Ljava/util/List;)V

    invoke-static {v0, v1, p2}, Landroidx/room/h;->b(Landroidx/room/v;Ljava/util/concurrent/Callable;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public upsert(Lcom/ar/music/app/data/db/TrackEntity;Lu2/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ar/music/app/data/db/TrackEntity;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackDao_Impl;->__db:Landroidx/room/v;

    new-instance v1, Lcom/ar/music/app/data/db/TrackDao_Impl$3;

    invoke-direct {v1, p0, p1}, Lcom/ar/music/app/data/db/TrackDao_Impl$3;-><init>(Lcom/ar/music/app/data/db/TrackDao_Impl;Lcom/ar/music/app/data/db/TrackEntity;)V

    invoke-static {v0, v1, p2}, Landroidx/room/h;->b(Landroidx/room/v;Ljava/util/concurrent/Callable;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public upsertAll(Ljava/util/List;Lu2/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/db/TrackEntity;",
            ">;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/db/TrackDao_Impl;->__db:Landroidx/room/v;

    new-instance v1, Lcom/ar/music/app/data/db/TrackDao_Impl$4;

    invoke-direct {v1, p0, p1}, Lcom/ar/music/app/data/db/TrackDao_Impl$4;-><init>(Lcom/ar/music/app/data/db/TrackDao_Impl;Ljava/util/List;)V

    invoke-static {v0, v1, p2}, Landroidx/room/h;->b(Landroidx/room/v;Ljava/util/concurrent/Callable;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
