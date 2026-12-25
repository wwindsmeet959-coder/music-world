.class public abstract LV/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu0/m;


# instance fields
.field public d:LV/p;

.field public e:LV2/c;

.field public f:I

.field public g:I

.field public h:LV/p;

.field public i:LV/p;

.field public j:Lu0/c0;

.field public k:Lu0/Z;

.field public l:Z

.field public m:Z

.field public n:Z

.field public o:Z

.field public p:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p0, p0, LV/p;->d:LV/p;

    const/4 v0, -0x1

    iput v0, p0, LV/p;->g:I

    return-void
.end method


# virtual methods
.method public A0()V
    .locals 0

    return-void
.end method

.method public B0()V
    .locals 0

    return-void
.end method

.method public C0()V
    .locals 0

    return-void
.end method

.method public D0()V
    .locals 1

    iget-boolean v0, p0, LV/p;->p:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LV/p;->C0()V

    return-void

    :cond_0
    const-string v0, "reset() called on an unattached node"

    invoke-static {v0}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public E0()V
    .locals 2

    iget-boolean v0, p0, LV/p;->p:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-boolean v0, p0, LV/p;->n:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, p0, LV/p;->n:Z

    invoke-virtual {p0}, LV/p;->A0()V

    const/4 v0, 0x1

    iput-boolean v0, p0, LV/p;->o:Z

    return-void

    :cond_0
    const-string v0, "Must run runAttachLifecycle() only once after markAsAttached()"

    invoke-static {v0}, Ld1/r;->r(Ljava/lang/String;)V

    throw v1

    :cond_1
    const-string v0, "Must run markAsAttached() prior to runAttachLifecycle"

    invoke-static {v0}, Ld1/r;->r(Ljava/lang/String;)V

    throw v1
.end method

.method public F0()V
    .locals 2

    iget-boolean v0, p0, LV/p;->p:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    iget-object v0, p0, LV/p;->k:Lu0/Z;

    if-eqz v0, :cond_1

    iget-boolean v0, p0, LV/p;->o:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, p0, LV/p;->o:Z

    invoke-virtual {p0}, LV/p;->B0()V

    return-void

    :cond_0
    const-string v0, "Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()"

    invoke-static {v0}, Ld1/r;->r(Ljava/lang/String;)V

    throw v1

    :cond_1
    const-string v0, "detach invoked on a node without a coordinator"

    invoke-static {v0}, Ld1/r;->r(Ljava/lang/String;)V

    throw v1

    :cond_2
    const-string v0, "node detached multiple times"

    invoke-static {v0}, Ld1/r;->r(Ljava/lang/String;)V

    throw v1
.end method

.method public G0(LV/p;)V
    .locals 0

    iput-object p1, p0, LV/p;->d:LV/p;

    return-void
.end method

.method public H0(Lu0/Z;)V
    .locals 0

    iput-object p1, p0, LV/p;->k:Lu0/Z;

    return-void
.end method

.method public final w0()LQ2/w;
    .locals 3

    iget-object v0, p0, LV/p;->e:LV2/c;

    if-nez v0, :cond_0

    invoke-static {p0}, Lu0/f;->w(Lu0/m;)Lu0/f0;

    move-result-object v0

    check-cast v0, Lv0/t;

    invoke-virtual {v0}, Lv0/t;->getCoroutineContext()Lu2/i;

    move-result-object v0

    invoke-static {p0}, Lu0/f;->w(Lu0/m;)Lu0/f0;

    move-result-object v1

    check-cast v1, Lv0/t;

    invoke-virtual {v1}, Lv0/t;->getCoroutineContext()Lu2/i;

    move-result-object v1

    sget-object v2, LQ2/t;->e:LQ2/t;

    invoke-interface {v1, v2}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v1

    check-cast v1, LQ2/X;

    new-instance v2, LQ2/Z;

    invoke-direct {v2, v1}, LQ2/Z;-><init>(LQ2/X;)V

    invoke-interface {v0, v2}, Lu2/i;->z(Lu2/i;)Lu2/i;

    move-result-object v0

    invoke-static {v0}, LQ2/y;->a(Lu2/i;)LV2/c;

    move-result-object v0

    iput-object v0, p0, LV/p;->e:LV2/c;

    :cond_0
    return-object v0
.end method

.method public x0()Z
    .locals 1

    instance-of v0, p0, Lp/H;

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public y0()V
    .locals 2

    iget-boolean v0, p0, LV/p;->p:Z

    const/4 v1, 0x0

    if-nez v0, :cond_1

    iget-object v0, p0, LV/p;->k:Lu0/Z;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, LV/p;->p:Z

    iput-boolean v0, p0, LV/p;->n:Z

    return-void

    :cond_0
    const-string v0, "attach invoked on a node without a coordinator"

    invoke-static {v0}, Ld1/r;->r(Ljava/lang/String;)V

    throw v1

    :cond_1
    const-string v0, "node attached multiple times"

    invoke-static {v0}, Ld1/r;->r(Ljava/lang/String;)V

    throw v1
.end method

.method public z0()V
    .locals 5

    iget-boolean v0, p0, LV/p;->p:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    iget-boolean v0, p0, LV/p;->n:Z

    if-nez v0, :cond_2

    iget-boolean v0, p0, LV/p;->o:Z

    if-nez v0, :cond_1

    const/4 v0, 0x0

    iput-boolean v0, p0, LV/p;->p:Z

    iget-object v0, p0, LV/p;->e:LV2/c;

    if-eqz v0, :cond_0

    new-instance v2, LJ/V;

    const-string v3, "The Modifier.Node was detached"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, LJ/V;-><init>(Ljava/lang/String;I)V

    invoke-static {v0, v2}, LQ2/y;->c(LQ2/w;Ljava/util/concurrent/CancellationException;)V

    iput-object v1, p0, LV/p;->e:LV2/c;

    :cond_0
    return-void

    :cond_1
    const-string v0, "Must run runDetachLifecycle() before markAsDetached()"

    invoke-static {v0}, Ld1/r;->r(Ljava/lang/String;)V

    throw v1

    :cond_2
    const-string v0, "Must run runAttachLifecycle() before markAsDetached()"

    invoke-static {v0}, Ld1/r;->r(Ljava/lang/String;)V

    throw v1

    :cond_3
    const-string v0, "Cannot detach a node that is not attached"

    invoke-static {v0}, Ld1/r;->r(Ljava/lang/String;)V

    throw v1
.end method
