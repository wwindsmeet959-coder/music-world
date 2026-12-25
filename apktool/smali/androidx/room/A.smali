.class public abstract Landroidx/room/A;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final database:Landroidx/room/v;

.field private final lock:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final stmt$delegate:Lq2/f;


# direct methods
.method public constructor <init>(Landroidx/room/v;)V
    .locals 1

    const-string v0, "database"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/room/A;->database:Landroidx/room/v;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Landroidx/room/A;->lock:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance p1, LA/z;

    const/16 v0, 0x13

    invoke-direct {p1, v0, p0}, LA/z;-><init>(ILjava/lang/Object;)V

    invoke-static {p1}, Lq2/a;->d(LD2/a;)Lq2/n;

    move-result-object p1

    iput-object p1, p0, Landroidx/room/A;->stmt$delegate:Lq2/f;

    return-void
.end method

.method public static final access$createNewStatement(Landroidx/room/A;)Ly1/e;
    .locals 1

    invoke-virtual {p0}, Landroidx/room/A;->createQuery()Ljava/lang/String;

    move-result-object v0

    iget-object p0, p0, Landroidx/room/A;->database:Landroidx/room/v;

    invoke-virtual {p0, v0}, Landroidx/room/v;->compileStatement(Ljava/lang/String;)Ly1/e;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public acquire()Ly1/e;
    .locals 3

    invoke-virtual {p0}, Landroidx/room/A;->assertNotMainThread()V

    iget-object v0, p0, Landroidx/room/A;->lock:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/room/A;->stmt$delegate:Lq2/f;

    invoke-interface {v0}, Lq2/f;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ly1/e;

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroidx/room/A;->createQuery()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Landroidx/room/A;->database:Landroidx/room/v;

    invoke-virtual {v1, v0}, Landroidx/room/v;->compileStatement(Ljava/lang/String;)Ly1/e;

    move-result-object v0

    :goto_0
    return-object v0
.end method

.method public assertNotMainThread()V
    .locals 1

    iget-object v0, p0, Landroidx/room/A;->database:Landroidx/room/v;

    invoke-virtual {v0}, Landroidx/room/v;->assertNotMainThread()V

    return-void
.end method

.method public abstract createQuery()Ljava/lang/String;
.end method

.method public release(Ly1/e;)V
    .locals 1

    const-string v0, "statement"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Landroidx/room/A;->stmt$delegate:Lq2/f;

    invoke-interface {v0}, Lq2/f;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ly1/e;

    if-ne p1, v0, :cond_0

    iget-object p1, p0, Landroidx/room/A;->lock:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    :cond_0
    return-void
.end method
