.class public final Lm1/d;
.super Ld1/L;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lm1/e;


# direct methods
.method public constructor <init>(Lm1/e;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lm1/d;->a:Lm1/e;

    return-void
.end method


# virtual methods
.method public final n(Ljava/lang/Throwable;)V
    .locals 1

    iget-object v0, p0, Lm1/d;->a:Lm1/e;

    iget-object v0, v0, Lm1/e;->a:Lm1/h;

    invoke-virtual {v0, p1}, Lm1/h;->e(Ljava/lang/Throwable;)V

    return-void
.end method

.method public final o(Lh1/m;)V
    .locals 6

    iget-object v0, p0, Lm1/d;->a:Lm1/e;

    iput-object p1, v0, Lm1/e;->c:Lh1/m;

    new-instance p1, LI0/h;

    iget-object v1, v0, Lm1/e;->c:Lh1/m;

    iget-object v2, v0, Lm1/e;->a:Lm1/h;

    iget-object v3, v2, Lm1/h;->g:LI0/E;

    iget-object v2, v2, Lm1/h;->i:Lm1/c;

    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x22

    if-lt v4, v5, :cond_0

    invoke-static {}, Lm1/k;->a()Ljava/util/Set;

    move-result-object v4

    goto :goto_0

    :cond_0
    invoke-static {}, Ld1/S;->k()Ljava/util/Set;

    move-result-object v4

    :goto_0
    invoke-direct {p1, v1, v3, v2, v4}, LI0/h;-><init>(Lh1/m;LI0/E;Lm1/c;Ljava/util/Set;)V

    iput-object p1, v0, Lm1/e;->b:LI0/h;

    iget-object p1, v0, Lm1/e;->a:Lm1/h;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p1, Lm1/h;->a:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->lock()V

    const/4 v1, 0x1

    :try_start_0
    iput v1, p1, Lm1/h;->c:I

    iget-object v1, p1, Lm1/h;->b:Ll/f;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    iget-object v1, p1, Lm1/h;->b:Ll/f;

    invoke-virtual {v1}, Ll/f;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v1, p1, Lm1/h;->a:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    iget-object v1, p1, Lm1/h;->d:Landroid/os/Handler;

    new-instance v2, Lm1/f;

    iget p1, p1, Lm1/h;->c:I

    const/4 v3, 0x0

    invoke-direct {v2, v0, p1, v3}, Lm1/f;-><init>(Ljava/util/List;ILjava/lang/Throwable;)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    :catchall_0
    move-exception v0

    iget-object p1, p1, Lm1/h;->a:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {p1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    throw v0
.end method
