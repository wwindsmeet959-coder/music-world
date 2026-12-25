.class public abstract LU2/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public d:[LU2/d;

.field public e:I

.field public f:I

.field public g:LU2/z;


# virtual methods
.method public final a()LU2/d;
    .locals 4

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LU2/b;->d:[LU2/d;

    if-nez v0, :cond_0

    invoke-virtual {p0}, LU2/b;->c()[LU2/d;

    move-result-object v0

    iput-object v0, p0, LU2/b;->d:[LU2/d;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    iget v1, p0, LU2/b;->e:I

    array-length v2, v0

    if-lt v1, v2, :cond_1

    array-length v1, v0

    mul-int/lit8 v1, v1, 0x2

    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    const-string v1, "copyOf(...)"

    invoke-static {v1, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    move-object v1, v0

    check-cast v1, [LU2/d;

    iput-object v1, p0, LU2/b;->d:[LU2/d;

    check-cast v0, [LU2/d;

    :cond_1
    :goto_0
    iget v1, p0, LU2/b;->f:I

    :cond_2
    aget-object v2, v0, v1

    if-nez v2, :cond_3

    invoke-virtual {p0}, LU2/b;->b()LU2/d;

    move-result-object v2

    aput-object v2, v0, v1

    :cond_3
    add-int/lit8 v1, v1, 0x1

    array-length v3, v0

    if-lt v1, v3, :cond_4

    const/4 v1, 0x0

    :cond_4
    invoke-virtual {v2, p0}, LU2/d;->a(LU2/b;)Z

    move-result v3

    if-eqz v3, :cond_2

    iput v1, p0, LU2/b;->f:I

    iget v0, p0, LU2/b;->e:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    iput v0, p0, LU2/b;->e:I

    iget-object v0, p0, LU2/b;->g:LU2/z;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    if-eqz v0, :cond_5

    invoke-virtual {v0, v1}, LU2/z;->v(I)V

    :cond_5
    return-object v2

    :goto_1
    monitor-exit p0

    throw v0
.end method

.method public abstract b()LU2/d;
.end method

.method public abstract c()[LU2/d;
.end method

.method public final d(LU2/d;)V
    .locals 6

    monitor-enter p0

    :try_start_0
    iget v0, p0, LU2/b;->e:I

    const/4 v1, -0x1

    add-int/2addr v0, v1

    iput v0, p0, LU2/b;->e:I

    iget-object v2, p0, LU2/b;->g:LU2/z;

    const/4 v3, 0x0

    if-nez v0, :cond_0

    iput v3, p0, LU2/b;->f:I

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    :goto_0
    const-string v0, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>"

    invoke-static {v0, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p1, p0}, LU2/d;->b(LU2/b;)[Lu2/d;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    array-length v0, p1

    :goto_1
    if-ge v3, v0, :cond_2

    aget-object v4, p1, v3

    if-eqz v4, :cond_1

    sget-object v5, Lq2/y;->a:Lq2/y;

    invoke-interface {v4, v5}, Lu2/d;->resumeWith(Ljava/lang/Object;)V

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_2
    if-eqz v2, :cond_3

    invoke-virtual {v2, v1}, LU2/z;->v(I)V

    :cond_3
    return-void

    :goto_2
    monitor-exit p0

    throw p1
.end method

.method public final f()LU2/z;
    .locals 5

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LU2/b;->g:LU2/z;

    if-nez v0, :cond_0

    new-instance v0, LU2/z;

    iget v1, p0, LU2/b;->e:I

    sget-object v2, LS2/a;->e:LS2/a;

    const/4 v3, 0x1

    const v4, 0x7fffffff

    invoke-direct {v0, v3, v4, v2}, LT2/E;-><init>(IILS2/a;)V

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, LT2/E;->j(Ljava/lang/Object;)Z

    iput-object v0, p0, LU2/b;->g:LU2/z;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p0

    return-object v0

    :goto_1
    monitor-exit p0

    throw v0
.end method
