.class public final LZ1/P;
.super LZ1/b0;
.source "SourceFile"


# virtual methods
.method public final b()LZ1/c0;
    .locals 2

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "Not supported for bimaps"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final bridge synthetic c()LZ1/c0;
    .locals 1

    invoke-virtual {p0}, LZ1/P;->f()LZ1/y0;

    move-result-object v0

    return-object v0
.end method

.method public final d(Ljava/lang/Object;Ljava/lang/Object;)LZ1/b0;
    .locals 0

    invoke-super {p0, p1, p2}, LZ1/b0;->d(Ljava/lang/Object;Ljava/lang/Object;)LZ1/b0;

    return-object p0
.end method

.method public final e(Ljava/util/Set;)LZ1/b0;
    .locals 0

    check-cast p1, Ljava/util/Set;

    invoke-super {p0, p1}, LZ1/b0;->e(Ljava/util/Set;)LZ1/b0;

    return-object p0
.end method

.method public final f()LZ1/y0;
    .locals 3

    iget v0, p0, LZ1/b0;->b:I

    if-nez v0, :cond_0

    sget-object v0, LZ1/y0;->l:LZ1/y0;

    return-object v0

    :cond_0
    new-instance v0, LZ1/y0;

    iget-object v1, p0, LZ1/b0;->a:[Ljava/lang/Object;

    iget v2, p0, LZ1/b0;->b:I

    invoke-direct {v0, v1, v2}, LZ1/y0;-><init>([Ljava/lang/Object;I)V

    return-object v0
.end method

.method public final g(Landroidx/media3/common/TrackGroup;Ljava/lang/String;)V
    .locals 0

    invoke-super {p0, p1, p2}, LZ1/b0;->d(Ljava/lang/Object;Ljava/lang/Object;)LZ1/b0;

    return-void
.end method
