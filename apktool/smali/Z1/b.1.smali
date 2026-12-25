.class public abstract LZ1/b;
.super LZ1/q;
.source "SourceFile"

# interfaces
.implements LZ1/n0;


# virtual methods
.method public final b()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, LZ1/u;->g:Ljava/util/Map;

    if-nez v0, :cond_0

    invoke-virtual {p0}, LZ1/q;->g()Ljava/util/Map;

    move-result-object v0

    iput-object v0, p0, LZ1/u;->g:Ljava/util/Map;

    :cond_0
    return-object v0
.end method

.method public final get(Ljava/lang/Object;)Ljava/util/Collection;
    .locals 0

    .line 1
    invoke-super {p0, p1}, LZ1/q;->get(Ljava/lang/Object;)Ljava/util/Collection;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    return-object p1
.end method

.method public final get(Ljava/lang/Object;)Ljava/util/List;
    .locals 0

    .line 2
    invoke-super {p0, p1}, LZ1/q;->get(Ljava/lang/Object;)Ljava/util/Collection;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    return-object p1
.end method

.method public final j(Ljava/lang/Object;Ljava/util/Collection;)Ljava/util/Collection;
    .locals 2

    check-cast p2, Ljava/util/List;

    instance-of v0, p2, Ljava/util/RandomAccess;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    new-instance v0, LZ1/j;

    invoke-direct {v0, p0, p1, p2, v1}, LZ1/o;-><init>(LZ1/q;Ljava/lang/Object;Ljava/util/List;LZ1/m;)V

    goto :goto_0

    :cond_0
    new-instance v0, LZ1/o;

    invoke-direct {v0, p0, p1, p2, v1}, LZ1/o;-><init>(LZ1/q;Ljava/lang/Object;Ljava/util/List;LZ1/m;)V

    :goto_0
    return-object v0
.end method
