.class public final LZ1/B0;
.super LZ1/i0;
.source "SourceFile"


# instance fields
.field public final transient g:LZ1/c0;

.field public final transient h:[Ljava/lang/Object;

.field public final transient i:I

.field public final transient j:I


# direct methods
.method public constructor <init>(LZ1/c0;[Ljava/lang/Object;II)V
    .locals 0

    invoke-direct {p0}, Ljava/util/AbstractCollection;-><init>()V

    iput-object p1, p0, LZ1/B0;->g:LZ1/c0;

    iput-object p2, p0, LZ1/B0;->h:[Ljava/lang/Object;

    iput p3, p0, LZ1/B0;->i:I

    iput p4, p0, LZ1/B0;->j:I

    return-void
.end method


# virtual methods
.method public final contains(Ljava/lang/Object;)Z
    .locals 3

    instance-of v0, p1, Ljava/util/Map$Entry;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, Ljava/util/Map$Entry;

    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object v2, p0, LZ1/B0;->g:LZ1/c0;

    invoke-virtual {v2, v0}, LZ1/c0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 v1, 0x1

    :cond_0
    return v1
.end method

.method public final g([Ljava/lang/Object;I)I
    .locals 1

    invoke-virtual {p0}, LZ1/i0;->a()LZ1/Y;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, LZ1/Y;->g([Ljava/lang/Object;I)I

    move-result p1

    return p1
.end method

.method public final k()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final l()LZ1/O0;
    .locals 2

    invoke-virtual {p0}, LZ1/i0;->a()LZ1/Y;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LZ1/Y;->q(I)LZ1/W;

    move-result-object v0

    return-object v0
.end method

.method public final p()LZ1/Y;
    .locals 1

    new-instance v0, LZ1/A0;

    invoke-direct {v0, p0}, LZ1/A0;-><init>(LZ1/B0;)V

    return-object v0
.end method

.method public final size()I
    .locals 1

    iget v0, p0, LZ1/B0;->j:I

    return v0
.end method
