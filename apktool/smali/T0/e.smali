.class public final LT0/e;
.super Lp3/l;
.source "SourceFile"


# virtual methods
.method public final X(LT0/f;LT0/f;)V
    .locals 0

    iput-object p2, p1, LT0/f;->b:LT0/f;

    return-void
.end method

.method public final Y(LT0/f;Ljava/lang/Thread;)V
    .locals 0

    iput-object p2, p1, LT0/f;->a:Ljava/lang/Thread;

    return-void
.end method

.method public final s(LT0/g;LT0/c;LT0/c;)Z
    .locals 1

    monitor-enter p1

    :try_start_0
    iget-object v0, p1, LT0/g;->e:LT0/c;

    if-ne v0, p2, :cond_0

    iput-object p3, p1, LT0/g;->e:LT0/c;

    monitor-exit p1

    const/4 p1, 0x1

    return p1

    :catchall_0
    move-exception p2

    goto :goto_0

    :cond_0
    monitor-exit p1

    const/4 p1, 0x0

    return p1

    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public final t(LT0/g;Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1

    monitor-enter p1

    :try_start_0
    iget-object v0, p1, LT0/g;->d:Ljava/lang/Object;

    if-ne v0, p2, :cond_0

    iput-object p3, p1, LT0/g;->d:Ljava/lang/Object;

    monitor-exit p1

    const/4 p1, 0x1

    return p1

    :catchall_0
    move-exception p2

    goto :goto_0

    :cond_0
    monitor-exit p1

    const/4 p1, 0x0

    return p1

    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public final u(LT0/g;LT0/f;LT0/f;)Z
    .locals 1

    monitor-enter p1

    :try_start_0
    iget-object v0, p1, LT0/g;->f:LT0/f;

    if-ne v0, p2, :cond_0

    iput-object p3, p1, LT0/g;->f:LT0/f;

    monitor-exit p1

    const/4 p1, 0x1

    return p1

    :catchall_0
    move-exception p2

    goto :goto_0

    :cond_0
    monitor-exit p1

    const/4 p1, 0x0

    return p1

    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method
