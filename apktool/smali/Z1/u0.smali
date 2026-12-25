.class public final LZ1/u0;
.super LZ1/b;
.source "SourceFile"


# instance fields
.field public transient j:LZ1/t0;


# virtual methods
.method public final g()Ljava/util/Map;
    .locals 2

    iget-object v0, p0, LZ1/q;->h:Ljava/util/Map;

    instance-of v1, v0, Ljava/util/NavigableMap;

    if-eqz v1, :cond_0

    new-instance v1, LZ1/h;

    check-cast v0, Ljava/util/NavigableMap;

    invoke-direct {v1, p0, v0}, LZ1/h;-><init>(LZ1/u0;Ljava/util/NavigableMap;)V

    goto :goto_0

    :cond_0
    instance-of v1, v0, Ljava/util/SortedMap;

    if-eqz v1, :cond_1

    new-instance v1, LZ1/k;

    check-cast v0, Ljava/util/SortedMap;

    invoke-direct {v1, p0, v0}, LZ1/k;-><init>(LZ1/u0;Ljava/util/SortedMap;)V

    goto :goto_0

    :cond_1
    new-instance v1, LZ1/f;

    invoke-direct {v1, p0, v0}, LZ1/f;-><init>(LZ1/q;Ljava/util/Map;)V

    :goto_0
    return-object v1
.end method

.method public final h()Ljava/util/Collection;
    .locals 1

    iget-object v0, p0, LZ1/u0;->j:LZ1/t0;

    invoke-virtual {v0}, LZ1/t0;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    return-object v0
.end method

.method public final i()Ljava/util/Set;
    .locals 2

    iget-object v0, p0, LZ1/q;->h:Ljava/util/Map;

    instance-of v1, v0, Ljava/util/NavigableMap;

    if-eqz v1, :cond_0

    new-instance v1, LZ1/i;

    check-cast v0, Ljava/util/NavigableMap;

    invoke-direct {v1, p0, v0}, LZ1/i;-><init>(LZ1/u0;Ljava/util/NavigableMap;)V

    goto :goto_0

    :cond_0
    instance-of v1, v0, Ljava/util/SortedMap;

    if-eqz v1, :cond_1

    new-instance v1, LZ1/l;

    check-cast v0, Ljava/util/SortedMap;

    invoke-direct {v1, p0, v0}, LZ1/l;-><init>(LZ1/u0;Ljava/util/SortedMap;)V

    goto :goto_0

    :cond_1
    new-instance v1, LZ1/g;

    invoke-direct {v1, p0, v0}, LZ1/g;-><init>(LZ1/q;Ljava/util/Map;)V

    :goto_0
    return-object v1
.end method
