.class public final LT/f;
.super LT/i;
.source "SourceFile"


# instance fields
.field public final e:LD2/c;

.field public final f:LT/i;


# direct methods
.method public constructor <init>(ILT/n;LD2/c;LT/i;)V
    .locals 0

    invoke-direct {p0, p1, p2}, LT/i;-><init>(ILT/n;)V

    iput-object p3, p0, LT/f;->e:LD2/c;

    iput-object p4, p0, LT/f;->f:LT/i;

    invoke-virtual {p4}, LT/i;->k()V

    return-void
.end method


# virtual methods
.method public final c()V
    .locals 3

    iget-boolean v0, p0, LT/i;->c:Z

    if-nez v0, :cond_2

    iget v0, p0, LT/i;->b:I

    iget-object v1, p0, LT/f;->f:LT/i;

    invoke-virtual {v1}, LT/i;->d()I

    move-result v2

    if-eq v0, v2, :cond_0

    invoke-virtual {p0}, LT/i;->a()V

    :cond_0
    invoke-virtual {v1}, LT/i;->l()V

    const/4 v0, 0x1

    iput-boolean v0, p0, LT/i;->c:Z

    sget-object v0, LT/p;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget v1, p0, LT/i;->d:I

    if-ltz v1, :cond_1

    invoke-static {v1}, LT/p;->u(I)V

    const/4 v1, -0x1

    iput v1, p0, LT/i;->d:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1

    :cond_2
    :goto_0
    return-void
.end method

.method public final f()LD2/c;
    .locals 1

    iget-object v0, p0, LT/f;->e:LD2/c;

    return-object v0
.end method

.method public final g()Z
    .locals 1

    const/4 v0, 0x1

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
    .locals 0

    return-void
.end method

.method public final n(LT/y;)V
    .locals 1

    sget-object p1, LT/p;->a:LI0/h;

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Cannot modify a state object in a read-only snapshot"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final t(LD2/c;)LT/i;
    .locals 5

    new-instance v0, LT/f;

    iget v1, p0, LT/i;->b:I

    iget-object v2, p0, LT/i;->a:LT/n;

    const/4 v3, 0x1

    iget-object v4, p0, LT/f;->e:LD2/c;

    invoke-static {p1, v4, v3}, LT/p;->l(LD2/c;LD2/c;Z)LD2/c;

    move-result-object p1

    iget-object v3, p0, LT/f;->f:LT/i;

    invoke-direct {v0, v1, v2, p1, v3}, LT/f;-><init>(ILT/n;LD2/c;LT/i;)V

    return-object v0
.end method
