.class public final LZ1/p;
.super LZ1/m;
.source "SourceFile"

# interfaces
.implements Ljava/util/Set;


# instance fields
.field public final synthetic i:LZ1/O;


# direct methods
.method public constructor <init>(LZ1/O;Ljava/lang/Object;Ljava/util/Set;)V
    .locals 1

    iput-object p1, p0, LZ1/p;->i:LZ1/O;

    const/4 v0, 0x0

    invoke-direct {p0, p1, p2, p3, v0}, LZ1/m;-><init>(LZ1/q;Ljava/lang/Object;Ljava/util/Collection;LZ1/m;)V

    return-void
.end method


# virtual methods
.method public final removeAll(Ljava/util/Collection;)Z
    .locals 3

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    invoke-virtual {p0}, LZ1/m;->size()I

    move-result v0

    iget-object v1, p0, LZ1/m;->e:Ljava/util/Collection;

    check-cast v1, Ljava/util/Set;

    invoke-static {v1, p1}, LZ1/y;->n(Ljava/util/Set;Ljava/util/Collection;)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object v1, p0, LZ1/m;->e:Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v1

    iget-object v2, p0, LZ1/p;->i:LZ1/O;

    sub-int/2addr v1, v0

    iget v0, v2, LZ1/q;->i:I

    add-int/2addr v0, v1

    iput v0, v2, LZ1/q;->i:I

    invoke-virtual {p0}, LZ1/m;->h()V

    :cond_1
    return p1
.end method
