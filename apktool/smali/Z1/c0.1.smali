.class public abstract LZ1/c0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Map;
.implements Ljava/io/Serializable;


# instance fields
.field public transient d:LZ1/i0;

.field public transient e:LZ1/i0;

.field public transient f:LZ1/T;


# direct methods
.method public static a()LZ1/b0;
    .locals 2

    new-instance v0, LZ1/b0;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, LZ1/b0;-><init>(I)V

    return-object v0
.end method

.method public static b(Ljava/util/Map;)LZ1/c0;
    .locals 2

    instance-of v0, p0, LZ1/c0;

    if-eqz v0, :cond_0

    instance-of v0, p0, Ljava/util/SortedMap;

    if-nez v0, :cond_0

    check-cast p0, LZ1/c0;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p0

    instance-of v0, p0, Ljava/util/Collection;

    if-eqz v0, :cond_1

    move-object v0, p0

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x4

    :goto_0
    new-instance v1, LZ1/b0;

    invoke-direct {v1, v0}, LZ1/b0;-><init>(I)V

    check-cast p0, Ljava/util/Set;

    invoke-virtual {v1, p0}, LZ1/b0;->e(Ljava/util/Set;)LZ1/b0;

    const/4 p0, 0x1

    invoke-virtual {v1, p0}, LZ1/b0;->a(Z)LZ1/E0;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public abstract c()LZ1/B0;
.end method

.method public final clear()V
    .locals 1

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0
.end method

.method public final containsKey(Ljava/lang/Object;)Z
    .locals 0

    invoke-virtual {p0, p1}, LZ1/c0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public final containsValue(Ljava/lang/Object;)Z
    .locals 1

    invoke-virtual {p0}, LZ1/c0;->g()LZ1/T;

    move-result-object v0

    invoke-virtual {v0, p1}, LZ1/T;->contains(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public abstract d()LZ1/C0;
.end method

.method public abstract e()LZ1/T;
.end method

.method public final bridge synthetic entrySet()Ljava/util/Set;
    .locals 1

    invoke-virtual {p0}, LZ1/c0;->f()LZ1/i0;

    move-result-object v0

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    invoke-static {p1, p0}, LZ1/y;->e(Ljava/lang/Object;Ljava/util/Map;)Z

    move-result p1

    return p1
.end method

.method public final f()LZ1/i0;
    .locals 1

    iget-object v0, p0, LZ1/c0;->d:LZ1/i0;

    if-nez v0, :cond_0

    invoke-virtual {p0}, LZ1/c0;->c()LZ1/B0;

    move-result-object v0

    iput-object v0, p0, LZ1/c0;->d:LZ1/i0;

    :cond_0
    return-object v0
.end method

.method public g()LZ1/T;
    .locals 1

    iget-object v0, p0, LZ1/c0;->f:LZ1/T;

    if-nez v0, :cond_0

    invoke-virtual {p0}, LZ1/c0;->e()LZ1/T;

    move-result-object v0

    iput-object v0, p0, LZ1/c0;->f:LZ1/T;

    :cond_0
    return-object v0
.end method

.method public abstract get(Ljava/lang/Object;)Ljava/lang/Object;
.end method

.method public final getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p0, p1}, LZ1/c0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    return-object p1

    :cond_0
    return-object p2
.end method

.method public final hashCode()I
    .locals 1

    invoke-virtual {p0}, LZ1/c0;->f()LZ1/i0;

    move-result-object v0

    invoke-static {v0}, LZ1/y;->i(Ljava/util/Set;)I

    move-result v0

    return v0
.end method

.method public final isEmpty()Z
    .locals 1

    invoke-interface {p0}, Ljava/util/Map;->size()I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final keySet()Ljava/util/Set;
    .locals 1

    iget-object v0, p0, LZ1/c0;->e:LZ1/i0;

    if-nez v0, :cond_0

    invoke-virtual {p0}, LZ1/c0;->d()LZ1/C0;

    move-result-object v0

    iput-object v0, p0, LZ1/c0;->e:LZ1/i0;

    :cond_0
    return-object v0
.end method

.method public final put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method

.method public final putAll(Ljava/util/Map;)V
    .locals 0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method

.method public final remove(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    invoke-static {p0}, LZ1/y;->u(Ljava/util/Map;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic values()Ljava/util/Collection;
    .locals 1

    invoke-virtual {p0}, LZ1/c0;->g()LZ1/T;

    move-result-object v0

    return-object v0
.end method
