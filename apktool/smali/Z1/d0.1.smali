.class public final LZ1/d0;
.super LZ1/O0;
.source "SourceFile"


# instance fields
.field public final d:LZ1/O0;

.field public e:Ljava/lang/Object;

.field public f:LZ1/O0;


# direct methods
.method public constructor <init>(LZ1/Z;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-object p1, p1, LZ1/Z;->h:LZ1/E0;

    invoke-virtual {p1}, LZ1/c0;->f()LZ1/i0;

    move-result-object p1

    invoke-virtual {p1}, LZ1/T;->l()LZ1/O0;

    move-result-object p1

    iput-object p1, p0, LZ1/d0;->d:LZ1/O0;

    const/4 p1, 0x0

    iput-object p1, p0, LZ1/d0;->e:Ljava/lang/Object;

    sget-object p1, LZ1/k0;->g:LZ1/k0;

    iput-object p1, p0, LZ1/d0;->f:LZ1/O0;

    return-void
.end method


# virtual methods
.method public final hasNext()Z
    .locals 1

    iget-object v0, p0, LZ1/d0;->f:LZ1/O0;

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LZ1/d0;->d:LZ1/O0;

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method

.method public final next()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, LZ1/d0;->f:LZ1/O0;

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, LZ1/d0;->d:LZ1/O0;

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    iput-object v1, p0, LZ1/d0;->e:Ljava/lang/Object;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LZ1/T;

    invoke-virtual {v0}, LZ1/T;->l()LZ1/O0;

    move-result-object v0

    iput-object v0, p0, LZ1/d0;->f:LZ1/O0;

    :cond_0
    iget-object v0, p0, LZ1/d0;->e:Ljava/lang/Object;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, LZ1/d0;->f:LZ1/O0;

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    new-instance v2, LZ1/U;

    invoke-direct {v2, v0, v1}, LZ1/U;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v2
.end method
