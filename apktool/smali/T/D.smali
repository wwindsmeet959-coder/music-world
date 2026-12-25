.class public final LT/D;
.super LT/d;
.source "SourceFile"


# instance fields
.field public final o:LT/d;

.field public final p:Z

.field public final q:Z

.field public r:LD2/c;

.field public s:LD2/c;

.field public final t:J


# direct methods
.method public constructor <init>(LT/d;LD2/c;LD2/c;ZZ)V
    .locals 2

    sget-object v0, LT/n;->h:LT/n;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, LT/d;->x()LD2/c;

    move-result-object v1

    if-nez v1, :cond_1

    :cond_0
    sget-object v1, LT/p;->i:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LT/c;

    iget-object v1, v1, LT/d;->e:LD2/c;

    :cond_1
    invoke-static {p2, v1, p4}, LT/p;->l(LD2/c;LD2/c;Z)LD2/c;

    move-result-object p2

    if-eqz p1, :cond_2

    invoke-virtual {p1}, LT/d;->i()LD2/c;

    move-result-object v1

    if-nez v1, :cond_3

    :cond_2
    sget-object v1, LT/p;->i:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LT/c;

    iget-object v1, v1, LT/d;->f:LD2/c;

    :cond_3
    invoke-static {p3, v1}, LT/p;->b(LD2/c;LD2/c;)LD2/c;

    move-result-object p3

    const/4 v1, 0x0

    invoke-direct {p0, v1, v0, p2, p3}, LT/d;-><init>(ILT/n;LD2/c;LD2/c;)V

    iput-object p1, p0, LT/D;->o:LT/d;

    iput-boolean p4, p0, LT/D;->p:Z

    iput-boolean p5, p0, LT/D;->q:Z

    iget-object p1, p0, LT/d;->e:LD2/c;

    iput-object p1, p0, LT/D;->r:LD2/c;

    iget-object p1, p0, LT/d;->f:LD2/c;

    iput-object p1, p0, LT/D;->s:LD2/c;

    invoke-static {}, LJ/d;->C()J

    move-result-wide p1

    iput-wide p1, p0, LT/D;->t:J

    return-void
.end method


# virtual methods
.method public final A(Ll/D;)V
    .locals 0

    invoke-static {}, LT/u;->g()V

    const/4 p1, 0x0

    throw p1
.end method

.method public final B(LD2/c;LD2/c;)LT/d;
    .locals 8

    iget-object v0, p0, LT/D;->r:LD2/c;

    const/4 v1, 0x1

    invoke-static {p1, v0, v1}, LT/p;->l(LD2/c;LD2/c;Z)LD2/c;

    move-result-object v4

    iget-object p1, p0, LT/D;->s:LD2/c;

    invoke-static {p2, p1}, LT/p;->b(LD2/c;LD2/c;)LD2/c;

    move-result-object v5

    iget-boolean p1, p0, LT/D;->p:Z

    if-nez p1, :cond_0

    invoke-virtual {p0}, LT/D;->C()LT/d;

    move-result-object p1

    const/4 p2, 0x0

    invoke-virtual {p1, p2, v5}, LT/d;->B(LD2/c;LD2/c;)LT/d;

    move-result-object v3

    new-instance p1, LT/D;

    const/4 v6, 0x0

    const/4 v7, 0x1

    move-object v2, p1

    invoke-direct/range {v2 .. v7}, LT/D;-><init>(LT/d;LD2/c;LD2/c;ZZ)V

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, LT/D;->C()LT/d;

    move-result-object p1

    invoke-virtual {p1, v4, v5}, LT/d;->B(LD2/c;LD2/c;)LT/d;

    move-result-object p1

    :goto_0
    return-object p1
.end method

.method public final C()LT/d;
    .locals 1

    iget-object v0, p0, LT/D;->o:LT/d;

    if-nez v0, :cond_0

    sget-object v0, LT/p;->i:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LT/d;

    :cond_0
    return-object v0
.end method

.method public final c()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, LT/i;->c:Z

    iget-boolean v0, p0, LT/D;->q:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, LT/D;->o:LT/d;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LT/d;->c()V

    :cond_0
    return-void
.end method

.method public final d()I
    .locals 1

    invoke-virtual {p0}, LT/D;->C()LT/d;

    move-result-object v0

    invoke-virtual {v0}, LT/i;->d()I

    move-result v0

    return v0
.end method

.method public final e()LT/n;
    .locals 1

    invoke-virtual {p0}, LT/D;->C()LT/d;

    move-result-object v0

    invoke-virtual {v0}, LT/i;->e()LT/n;

    move-result-object v0

    return-object v0
.end method

.method public final f()LD2/c;
    .locals 1

    iget-object v0, p0, LT/D;->r:LD2/c;

    return-object v0
.end method

.method public final g()Z
    .locals 1

    invoke-virtual {p0}, LT/D;->C()LT/d;

    move-result-object v0

    invoke-virtual {v0}, LT/d;->g()Z

    move-result v0

    return v0
.end method

.method public final h()I
    .locals 1

    invoke-virtual {p0}, LT/D;->C()LT/d;

    move-result-object v0

    invoke-virtual {v0}, LT/d;->h()I

    move-result v0

    return v0
.end method

.method public final i()LD2/c;
    .locals 1

    iget-object v0, p0, LT/D;->s:LD2/c;

    return-object v0
.end method

.method public final k()V
    .locals 1

    invoke-static {}, LT/u;->g()V

    const/4 v0, 0x0

    throw v0
.end method

.method public final l()V
    .locals 1

    invoke-static {}, LT/u;->g()V

    const/4 v0, 0x0

    throw v0
.end method

.method public final m()V
    .locals 1

    invoke-virtual {p0}, LT/D;->C()LT/d;

    move-result-object v0

    invoke-virtual {v0}, LT/d;->m()V

    return-void
.end method

.method public final n(LT/y;)V
    .locals 1

    invoke-virtual {p0}, LT/D;->C()LT/d;

    move-result-object v0

    invoke-virtual {v0, p1}, LT/d;->n(LT/y;)V

    return-void
.end method

.method public final q(I)V
    .locals 0

    invoke-static {}, LT/u;->g()V

    const/4 p1, 0x0

    throw p1
.end method

.method public final r(LT/n;)V
    .locals 0

    invoke-static {}, LT/u;->g()V

    const/4 p1, 0x0

    throw p1
.end method

.method public final s(I)V
    .locals 1

    invoke-virtual {p0}, LT/D;->C()LT/d;

    move-result-object v0

    invoke-virtual {v0, p1}, LT/d;->s(I)V

    return-void
.end method

.method public final t(LD2/c;)LT/i;
    .locals 3

    iget-object v0, p0, LT/D;->r:LD2/c;

    const/4 v1, 0x1

    invoke-static {p1, v0, v1}, LT/p;->l(LD2/c;LD2/c;Z)LD2/c;

    move-result-object p1

    iget-boolean v0, p0, LT/D;->p:Z

    if-nez v0, :cond_0

    invoke-virtual {p0}, LT/D;->C()LT/d;

    move-result-object v0

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, LT/d;->t(LD2/c;)LT/i;

    move-result-object v0

    invoke-static {v0, p1, v1}, LT/p;->h(LT/i;LD2/c;Z)LT/i;

    move-result-object p1

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, LT/D;->C()LT/d;

    move-result-object v0

    invoke-virtual {v0, p1}, LT/d;->t(LD2/c;)LT/i;

    move-result-object p1

    :goto_0
    return-object p1
.end method

.method public final v()LT/u;
    .locals 1

    invoke-virtual {p0}, LT/D;->C()LT/d;

    move-result-object v0

    invoke-virtual {v0}, LT/d;->v()LT/u;

    move-result-object v0

    return-object v0
.end method

.method public final w()Ll/D;
    .locals 1

    invoke-virtual {p0}, LT/D;->C()LT/d;

    move-result-object v0

    invoke-virtual {v0}, LT/d;->w()Ll/D;

    move-result-object v0

    return-object v0
.end method

.method public final x()LD2/c;
    .locals 1

    iget-object v0, p0, LT/D;->r:LD2/c;

    return-object v0
.end method
