.class public final Lcom/ar/music/app/data/db/ProfileDao_Impl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ar/music/app/data/db/ProfileDao;


# instance fields
.field private final __db:Landroidx/room/v;

.field private final __preparedStmtOfDelete:Landroidx/room/A;

.field private final __upsertionAdapterOfProfileEntity:Landroidx/room/l;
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

    iput-object p1, p0, Lcom/ar/music/app/data/db/ProfileDao_Impl;->__db:Landroidx/room/v;

    new-instance v0, Lcom/ar/music/app/data/db/ProfileDao_Impl$1;

    invoke-direct {v0, p0, p1}, Lcom/ar/music/app/data/db/ProfileDao_Impl$1;-><init>(Lcom/ar/music/app/data/db/ProfileDao_Impl;Landroidx/room/v;)V

    iput-object v0, p0, Lcom/ar/music/app/data/db/ProfileDao_Impl;->__preparedStmtOfDelete:Landroidx/room/A;

    new-instance v0, Landroidx/room/l;

    new-instance v1, Lcom/ar/music/app/data/db/ProfileDao_Impl$2;

    invoke-direct {v1, p0, p1}, Lcom/ar/music/app/data/db/ProfileDao_Impl$2;-><init>(Lcom/ar/music/app/data/db/ProfileDao_Impl;Landroidx/room/v;)V

    new-instance v2, Lcom/ar/music/app/data/db/ProfileDao_Impl$3;

    invoke-direct {v2, p0, p1}, Lcom/ar/music/app/data/db/ProfileDao_Impl$3;-><init>(Lcom/ar/music/app/data/db/ProfileDao_Impl;Landroidx/room/v;)V

    invoke-direct {v0, v1, v2}, Landroidx/room/l;-><init>(Landroidx/room/k;Landroidx/room/j;)V

    iput-object v0, p0, Lcom/ar/music/app/data/db/ProfileDao_Impl;->__upsertionAdapterOfProfileEntity:Landroidx/room/l;

    return-void
.end method

.method public static bridge synthetic a(Lcom/ar/music/app/data/db/ProfileDao_Impl;)Landroidx/room/v;
    .locals 0

    iget-object p0, p0, Lcom/ar/music/app/data/db/ProfileDao_Impl;->__db:Landroidx/room/v;

    return-object p0
.end method

.method public static bridge synthetic b(Lcom/ar/music/app/data/db/ProfileDao_Impl;)Landroidx/room/A;
    .locals 0

    iget-object p0, p0, Lcom/ar/music/app/data/db/ProfileDao_Impl;->__preparedStmtOfDelete:Landroidx/room/A;

    return-object p0
.end method

.method public static bridge synthetic c(Lcom/ar/music/app/data/db/ProfileDao_Impl;)Landroidx/room/l;
    .locals 0

    iget-object p0, p0, Lcom/ar/music/app/data/db/ProfileDao_Impl;->__upsertionAdapterOfProfileEntity:Landroidx/room/l;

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
.method public delete(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/db/ProfileDao_Impl;->__db:Landroidx/room/v;

    new-instance v1, Lcom/ar/music/app/data/db/ProfileDao_Impl$4;

    invoke-direct {v1, p0, p1}, Lcom/ar/music/app/data/db/ProfileDao_Impl$4;-><init>(Lcom/ar/music/app/data/db/ProfileDao_Impl;Ljava/lang/String;)V

    invoke-static {v0, v1, p2}, Landroidx/room/h;->b(Landroidx/room/v;Ljava/util/concurrent/Callable;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public findById(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    const-string v0, "SELECT * FROM profiles WHERE id = ?"

    const/4 v1, 0x1

    invoke-static {v1, v0}, Landroidx/room/y;->b(ILjava/lang/String;)Landroidx/room/y;

    move-result-object v0

    invoke-virtual {v0, v1, p1}, Landroidx/room/y;->h(ILjava/lang/String;)V

    new-instance p1, Landroid/os/CancellationSignal;

    invoke-direct {p1}, Landroid/os/CancellationSignal;-><init>()V

    iget-object v1, p0, Lcom/ar/music/app/data/db/ProfileDao_Impl;->__db:Landroidx/room/v;

    new-instance v2, Lcom/ar/music/app/data/db/ProfileDao_Impl$7;

    invoke-direct {v2, p0, v0}, Lcom/ar/music/app/data/db/ProfileDao_Impl$7;-><init>(Lcom/ar/music/app/data/db/ProfileDao_Impl;Landroidx/room/y;)V

    invoke-static {v1, p1, v2, p2}, Landroidx/room/h;->a(Landroidx/room/v;Landroid/os/CancellationSignal;Ljava/util/concurrent/Callable;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public findByUsername(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    const-string v0, "SELECT * FROM profiles WHERE username = ? LIMIT 1"

    const/4 v1, 0x1

    invoke-static {v1, v0}, Landroidx/room/y;->b(ILjava/lang/String;)Landroidx/room/y;

    move-result-object v0

    invoke-virtual {v0, v1, p1}, Landroidx/room/y;->h(ILjava/lang/String;)V

    new-instance p1, Landroid/os/CancellationSignal;

    invoke-direct {p1}, Landroid/os/CancellationSignal;-><init>()V

    iget-object v1, p0, Lcom/ar/music/app/data/db/ProfileDao_Impl;->__db:Landroidx/room/v;

    new-instance v2, Lcom/ar/music/app/data/db/ProfileDao_Impl$8;

    invoke-direct {v2, p0, v0}, Lcom/ar/music/app/data/db/ProfileDao_Impl$8;-><init>(Lcom/ar/music/app/data/db/ProfileDao_Impl;Landroidx/room/y;)V

    invoke-static {v1, p1, v2, p2}, Landroidx/room/h;->a(Landroidx/room/v;Landroid/os/CancellationSignal;Ljava/util/concurrent/Callable;Lu2/d;)Ljava/lang/Object;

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

    const-string v0, "SELECT * FROM profiles ORDER BY createdAt ASC"

    const/4 v1, 0x0

    invoke-static {v1, v0}, Landroidx/room/y;->b(ILjava/lang/String;)Landroidx/room/y;

    move-result-object v0

    iget-object v1, p0, Lcom/ar/music/app/data/db/ProfileDao_Impl;->__db:Landroidx/room/v;

    const-string v2, "profiles"

    filled-new-array {v2}, [Ljava/lang/String;

    move-result-object v2

    new-instance v3, Lcom/ar/music/app/data/db/ProfileDao_Impl$6;

    invoke-direct {v3, p0, v0}, Lcom/ar/music/app/data/db/ProfileDao_Impl$6;-><init>(Lcom/ar/music/app/data/db/ProfileDao_Impl;Landroidx/room/y;)V

    new-instance v0, Landroidx/room/e;

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, Landroidx/room/e;-><init>(Landroidx/room/v;[Ljava/lang/String;Ljava/util/concurrent/Callable;Lu2/d;)V

    new-instance v1, LA/G;

    invoke-direct {v1, v0}, LA/G;-><init>(LD2/e;)V

    return-object v1
.end method

.method public upsert(Lcom/ar/music/app/data/db/ProfileEntity;Lu2/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ar/music/app/data/db/ProfileEntity;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/db/ProfileDao_Impl;->__db:Landroidx/room/v;

    new-instance v1, Lcom/ar/music/app/data/db/ProfileDao_Impl$5;

    invoke-direct {v1, p0, p1}, Lcom/ar/music/app/data/db/ProfileDao_Impl$5;-><init>(Lcom/ar/music/app/data/db/ProfileDao_Impl;Lcom/ar/music/app/data/db/ProfileEntity;)V

    invoke-static {v0, v1, p2}, Landroidx/room/h;->b(Landroidx/room/v;Ljava/util/concurrent/Callable;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
