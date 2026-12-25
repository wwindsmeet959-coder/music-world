.class public abstract LZ1/Q;
.super LZ1/c0;
.source "SourceFile"


# virtual methods
.method public final e()LZ1/T;
    .locals 2

    new-instance v0, Ljava/lang/AssertionError;

    const-string v1, "should never be called"

    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0
.end method

.method public final g()LZ1/T;
    .locals 2

    move-object v0, p0

    check-cast v0, LZ1/y0;

    iget-object v0, v0, LZ1/y0;->k:LZ1/y0;

    iget-object v1, v0, LZ1/c0;->e:LZ1/i0;

    if-nez v1, :cond_0

    invoke-virtual {v0}, LZ1/y0;->d()LZ1/C0;

    move-result-object v1

    iput-object v1, v0, LZ1/c0;->e:LZ1/i0;

    :cond_0
    return-object v1
.end method

.method public final values()Ljava/util/Collection;
    .locals 2

    move-object v0, p0

    check-cast v0, LZ1/y0;

    iget-object v0, v0, LZ1/y0;->k:LZ1/y0;

    iget-object v1, v0, LZ1/c0;->e:LZ1/i0;

    if-nez v1, :cond_0

    invoke-virtual {v0}, LZ1/y0;->d()LZ1/C0;

    move-result-object v1

    iput-object v1, v0, LZ1/c0;->e:LZ1/i0;

    :cond_0
    return-object v1
.end method
