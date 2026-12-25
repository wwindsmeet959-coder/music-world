.class public final Lcom/google/common/util/concurrent/h;
.super Lcom/google/common/util/concurrent/a;
.source "SourceFile"


# virtual methods
.method public final a(Lcom/google/common/util/concurrent/q;Lcom/google/common/util/concurrent/e;Lcom/google/common/util/concurrent/e;)Z
    .locals 1

    monitor-enter p1

    :try_start_0
    invoke-static {p1}, Lcom/google/common/util/concurrent/q;->access$700(Lcom/google/common/util/concurrent/q;)Lcom/google/common/util/concurrent/e;

    move-result-object v0

    if-ne v0, p2, :cond_0

    invoke-static {p1, p3}, Lcom/google/common/util/concurrent/q;->access$702(Lcom/google/common/util/concurrent/q;Lcom/google/common/util/concurrent/e;)Lcom/google/common/util/concurrent/e;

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

.method public final b(Lcom/google/common/util/concurrent/q;Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1

    monitor-enter p1

    :try_start_0
    invoke-static {p1}, Lcom/google/common/util/concurrent/q;->access$300(Lcom/google/common/util/concurrent/q;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, p2, :cond_0

    invoke-static {p1, p3}, Lcom/google/common/util/concurrent/q;->access$302(Lcom/google/common/util/concurrent/q;Ljava/lang/Object;)Ljava/lang/Object;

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

.method public final c(Lcom/google/common/util/concurrent/q;Lcom/google/common/util/concurrent/p;Lcom/google/common/util/concurrent/p;)Z
    .locals 1

    monitor-enter p1

    :try_start_0
    invoke-static {p1}, Lcom/google/common/util/concurrent/q;->access$800(Lcom/google/common/util/concurrent/q;)Lcom/google/common/util/concurrent/p;

    move-result-object v0

    if-ne v0, p2, :cond_0

    invoke-static {p1, p3}, Lcom/google/common/util/concurrent/q;->access$802(Lcom/google/common/util/concurrent/q;Lcom/google/common/util/concurrent/p;)Lcom/google/common/util/concurrent/p;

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

.method public final d(Lcom/google/common/util/concurrent/q;)Lcom/google/common/util/concurrent/e;
    .locals 2

    sget-object v0, Lcom/google/common/util/concurrent/e;->d:Lcom/google/common/util/concurrent/e;

    monitor-enter p1

    :try_start_0
    invoke-static {p1}, Lcom/google/common/util/concurrent/q;->access$700(Lcom/google/common/util/concurrent/q;)Lcom/google/common/util/concurrent/e;

    move-result-object v1

    if-eq v1, v0, :cond_0

    invoke-static {p1, v0}, Lcom/google/common/util/concurrent/q;->access$702(Lcom/google/common/util/concurrent/q;Lcom/google/common/util/concurrent/e;)Lcom/google/common/util/concurrent/e;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p1

    return-object v1

    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public final e(Lcom/google/common/util/concurrent/q;)Lcom/google/common/util/concurrent/p;
    .locals 2

    sget-object v0, Lcom/google/common/util/concurrent/p;->c:Lcom/google/common/util/concurrent/p;

    monitor-enter p1

    :try_start_0
    invoke-static {p1}, Lcom/google/common/util/concurrent/q;->access$800(Lcom/google/common/util/concurrent/q;)Lcom/google/common/util/concurrent/p;

    move-result-object v1

    if-eq v1, v0, :cond_0

    invoke-static {p1, v0}, Lcom/google/common/util/concurrent/q;->access$802(Lcom/google/common/util/concurrent/q;Lcom/google/common/util/concurrent/p;)Lcom/google/common/util/concurrent/p;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p1

    return-object v1

    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public final f(Lcom/google/common/util/concurrent/p;Lcom/google/common/util/concurrent/p;)V
    .locals 0

    iput-object p2, p1, Lcom/google/common/util/concurrent/p;->b:Lcom/google/common/util/concurrent/p;

    return-void
.end method

.method public final g(Lcom/google/common/util/concurrent/p;Ljava/lang/Thread;)V
    .locals 0

    iput-object p2, p1, Lcom/google/common/util/concurrent/p;->a:Ljava/lang/Thread;

    return-void
.end method
