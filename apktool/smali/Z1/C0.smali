.class public final LZ1/C0;
.super LZ1/i0;
.source "SourceFile"


# instance fields
.field public final transient g:LZ1/c0;

.field public final transient h:LZ1/D0;


# direct methods
.method public constructor <init>(LZ1/c0;LZ1/D0;)V
    .locals 0

    invoke-direct {p0}, Ljava/util/AbstractCollection;-><init>()V

    iput-object p1, p0, LZ1/C0;->g:LZ1/c0;

    iput-object p2, p0, LZ1/C0;->h:LZ1/D0;

    return-void
.end method


# virtual methods
.method public final a()LZ1/Y;
    .locals 1

    iget-object v0, p0, LZ1/C0;->h:LZ1/D0;

    return-object v0
.end method

.method public final contains(Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, LZ1/C0;->g:LZ1/c0;

    invoke-virtual {v0, p1}, LZ1/c0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public final g([Ljava/lang/Object;I)I
    .locals 1

    iget-object v0, p0, LZ1/C0;->h:LZ1/D0;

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

    const/4 v0, 0x0

    iget-object v1, p0, LZ1/C0;->h:LZ1/D0;

    invoke-virtual {v1, v0}, LZ1/Y;->q(I)LZ1/W;

    move-result-object v0

    return-object v0
.end method

.method public final size()I
    .locals 1

    iget-object v0, p0, LZ1/C0;->g:LZ1/c0;

    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v0

    return v0
.end method
