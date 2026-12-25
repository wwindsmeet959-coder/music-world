.class public final LT/E;
.super LT/i;
.source "SourceFile"


# instance fields
.field public final e:LT/i;

.field public final f:Z

.field public g:LD2/c;

.field public final h:J


# direct methods
.method public constructor <init>(LT/i;LD2/c;Z)V
    .locals 2

    sget-object v0, LT/n;->h:LT/n;

    const/4 v1, 0x0

    invoke-direct {p0, v1, v0}, LT/i;-><init>(ILT/n;)V

    iput-object p1, p0, LT/E;->e:LT/i;

    iput-boolean p3, p0, LT/E;->f:Z

    if-eqz p1, :cond_0

    invoke-virtual {p1}, LT/i;->f()LD2/c;

    move-result-object p1

    if-nez p1, :cond_1

    :cond_0
    sget-object p1, LT/p;->i:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LT/c;

    iget-object p1, p1, LT/d;->e:LD2/c;

    :cond_1
    invoke-static {p2, p1, v1}, LT/p;->l(LD2/c;LD2/c;Z)LD2/c;

    move-result-object p1

    iput-object p1, p0, LT/E;->g:LD2/c;

    invoke-static {}, LJ/d;->C()J

    move-result-wide p1

    iput-wide p1, p0, LT/E;->h:J

    return-void
.end method


# virtual methods
.method public final c()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, LT/i;->c:Z

    iget-boolean v0, p0, LT/E;->f:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, LT/E;->e:LT/i;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LT/i;->c()V

    :cond_0
    return-void
.end method

.method public final d()I
    .locals 1

    invoke-virtual {p0}, LT/E;->u()LT/i;

    move-result-object v0

    invoke-virtual {v0}, LT/i;->d()I

    move-result v0

    return v0
.end method

.method public final e()LT/n;
    .locals 1

    invoke-virtual {p0}, LT/E;->u()LT/i;

    move-result-object v0

    invoke-virtual {v0}, LT/i;->e()LT/n;

    move-result-object v0

    return-object v0
.end method

.method public final f()LD2/c;
    .locals 1

    iget-object v0, p0, LT/E;->g:LD2/c;

    return-object v0
.end method

.method public final g()Z
    .locals 1

    invoke-virtual {p0}, LT/E;->u()LT/i;

    move-result-object v0

    invoke-virtual {v0}, LT/i;->g()Z

    move-result v0

    return v0
.end method

.method public final i()LD2/c;
    .locals 1

    const/4 v0, 0x0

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

    invoke-virtual {p0}, LT/E;->u()LT/i;

    move-result-object v0

    invoke-virtual {v0}, LT/i;->m()V

    return-void
.end method

.method public final n(LT/y;)V
    .locals 1

    invoke-virtual {p0}, LT/E;->u()LT/i;

    move-result-object v0

    invoke-virtual {v0, p1}, LT/i;->n(LT/y;)V

    return-void
.end method

.method public final t(LD2/c;)LT/i;
    .locals 3

    iget-object v0, p0, LT/E;->g:LD2/c;

    const/4 v1, 0x1

    invoke-static {p1, v0, v1}, LT/p;->l(LD2/c;LD2/c;Z)LD2/c;

    move-result-object p1

    invoke-virtual {p0}, LT/E;->u()LT/i;

    move-result-object v0

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, LT/i;->t(LD2/c;)LT/i;

    move-result-object v0

    invoke-static {v0, p1, v1}, LT/p;->h(LT/i;LD2/c;Z)LT/i;

    move-result-object p1

    return-object p1
.end method

.method public final u()LT/i;
    .locals 1

    iget-object v0, p0, LT/E;->e:LT/i;

    if-nez v0, :cond_0

    sget-object v0, LT/p;->i:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LT/i;

    :cond_0
    return-object v0
.end method
