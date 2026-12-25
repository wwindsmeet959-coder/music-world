.class public final LZ1/O;
.super LZ1/q;
.source "SourceFile"


# instance fields
.field public final transient j:I


# direct methods
.method public constructor <init>()V
    .locals 1

    const/16 v0, 0xc

    invoke-static {v0}, LZ1/D;->a(I)LZ1/D;

    move-result-object v0

    invoke-direct {p0, v0}, LZ1/q;-><init>(Ljava/util/Map;)V

    const/4 v0, 0x2

    iput v0, p0, LZ1/O;->j:I

    iput v0, p0, LZ1/O;->j:I

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Collection;
    .locals 1

    invoke-super {p0}, LZ1/q;->a()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/util/Set;

    return-object v0
.end method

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

    invoke-super {p0, p1}, LZ1/q;->get(Ljava/lang/Object;)Ljava/util/Collection;

    move-result-object p1

    check-cast p1, Ljava/util/Set;

    return-object p1
.end method

.method public final h()Ljava/util/Collection;
    .locals 1

    iget v0, p0, LZ1/O;->j:I

    invoke-static {v0}, LZ1/F;->a(I)LZ1/F;

    move-result-object v0

    return-object v0
.end method

.method public final j(Ljava/lang/Object;Ljava/util/Collection;)Ljava/util/Collection;
    .locals 1

    new-instance v0, LZ1/p;

    check-cast p2, Ljava/util/Set;

    invoke-direct {v0, p0, p1, p2}, LZ1/p;-><init>(LZ1/O;Ljava/lang/Object;Ljava/util/Set;)V

    return-object v0
.end method

.method public final k(Ljava/lang/Object;)Ljava/util/Set;
    .locals 0

    invoke-super {p0, p1}, LZ1/q;->get(Ljava/lang/Object;)Ljava/util/Collection;

    move-result-object p1

    check-cast p1, Ljava/util/Set;

    return-object p1
.end method
