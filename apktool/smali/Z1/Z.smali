.class public abstract LZ1/Z;
.super LZ1/w;
.source "SourceFile"

# interfaces
.implements LZ1/n0;
.implements Ljava/io/Serializable;


# instance fields
.field public final transient h:LZ1/E0;


# direct methods
.method public constructor <init>()V
    .locals 1

    sget-object v0, LZ1/E0;->j:LZ1/E0;

    invoke-direct {p0}, LZ1/w;-><init>()V

    iput-object v0, p0, LZ1/Z;->h:LZ1/E0;

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Collection;
    .locals 1

    iget-object v0, p0, LZ1/u;->d:Ljava/util/Collection;

    if-nez v0, :cond_0

    new-instance v0, LZ1/f0;

    invoke-direct {v0, p0}, LZ1/f0;-><init>(LZ1/Z;)V

    iput-object v0, p0, LZ1/u;->d:Ljava/util/Collection;

    :cond_0
    check-cast v0, LZ1/T;

    return-object v0
.end method

.method public final d(Ljava/lang/Object;)Z
    .locals 0

    if-eqz p1, :cond_0

    invoke-super {p0, p1}, LZ1/u;->d(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public final f(Ljava/lang/Object;)LZ1/Y;
    .locals 1

    iget-object v0, p0, LZ1/Z;->h:LZ1/E0;

    invoke-virtual {v0, p1}, LZ1/E0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LZ1/Y;

    if-nez p1, :cond_0

    sget-object p1, LZ1/Y;->e:LZ1/W;

    sget-object p1, LZ1/z0;->h:LZ1/z0;

    :cond_0
    return-object p1
.end method

.method public final bridge synthetic get(Ljava/lang/Object;)Ljava/util/Collection;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ1/Z;->f(Ljava/lang/Object;)LZ1/Y;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic get(Ljava/lang/Object;)Ljava/util/List;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, LZ1/Z;->f(Ljava/lang/Object;)LZ1/Y;

    move-result-object p1

    return-object p1
.end method

.method public final put(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method

.method public final remove(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method

.method public final size()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final values()Ljava/util/Collection;
    .locals 1

    iget-object v0, p0, LZ1/u;->f:Ljava/util/Collection;

    if-nez v0, :cond_0

    new-instance v0, LZ1/g0;

    invoke-direct {v0, p0}, LZ1/g0;-><init>(LZ1/Z;)V

    iput-object v0, p0, LZ1/u;->f:Ljava/util/Collection;

    :cond_0
    check-cast v0, LZ1/T;

    return-object v0
.end method
