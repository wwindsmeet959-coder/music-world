.class public final LZ1/h0;
.super LZ1/S;
.source "SourceFile"


# virtual methods
.method public final b(Ljava/lang/Object;)LZ1/S;
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0, p1}, LZ1/S;->a(Ljava/lang/Object;)V

    return-object p0
.end method

.method public final h()LZ1/i0;
    .locals 3

    iget v0, p0, LZ1/S;->b:I

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    iget-object v2, p0, LZ1/S;->a:[Ljava/lang/Object;

    invoke-static {v2, v0}, LZ1/i0;->n([Ljava/lang/Object;I)LZ1/i0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    move-result v2

    iput v2, p0, LZ1/S;->b:I

    iput-boolean v1, p0, LZ1/S;->c:Z

    return-object v0

    :cond_0
    iget-object v0, p0, LZ1/S;->a:[Ljava/lang/Object;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    sget v1, LZ1/i0;->f:I

    new-instance v1, LZ1/M0;

    invoke-direct {v1, v0}, LZ1/M0;-><init>(Ljava/lang/Object;)V

    return-object v1

    :cond_1
    sget v0, LZ1/i0;->f:I

    sget-object v0, LZ1/F0;->m:LZ1/F0;

    return-object v0
.end method
