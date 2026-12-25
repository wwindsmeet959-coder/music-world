.class public final LZ1/g0;
.super LZ1/T;
.source "SourceFile"


# instance fields
.field public final transient e:LZ1/Z;


# direct methods
.method public constructor <init>(LZ1/Z;)V
    .locals 0

    invoke-direct {p0}, Ljava/util/AbstractCollection;-><init>()V

    iput-object p1, p0, LZ1/g0;->e:LZ1/Z;

    return-void
.end method


# virtual methods
.method public final contains(Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, LZ1/g0;->e:LZ1/Z;

    invoke-virtual {v0, p1}, LZ1/Z;->d(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final g([Ljava/lang/Object;I)I
    .locals 2

    iget-object v0, p0, LZ1/g0;->e:LZ1/Z;

    iget-object v0, v0, LZ1/Z;->h:LZ1/E0;

    invoke-virtual {v0}, LZ1/c0;->g()LZ1/T;

    move-result-object v0

    invoke-virtual {v0}, LZ1/T;->l()LZ1/O0;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LZ1/T;

    invoke-virtual {v1, p1, p2}, LZ1/T;->g([Ljava/lang/Object;I)I

    move-result p2

    goto :goto_0

    :cond_0
    return p2
.end method

.method public final l()LZ1/O0;
    .locals 2

    iget-object v0, p0, LZ1/g0;->e:LZ1/Z;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LZ1/e0;

    invoke-direct {v1, v0}, LZ1/e0;-><init>(LZ1/Z;)V

    return-object v1
.end method

.method public final size()I
    .locals 1

    iget-object v0, p0, LZ1/g0;->e:LZ1/Z;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    return v0
.end method
