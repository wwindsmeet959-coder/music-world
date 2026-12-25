.class public abstract LQ2/E;
.super LX2/i;
.source "SourceFile"


# instance fields
.field public f:I


# direct methods
.method public constructor <init>(I)V
    .locals 3

    const-wide/16 v0, 0x0

    const/4 v2, 0x0

    invoke-direct {p0, v0, v1, v2}, LX2/i;-><init>(JZ)V

    iput p1, p0, LQ2/E;->f:I

    return-void
.end method


# virtual methods
.method public b(Ljava/util/concurrent/CancellationException;)V
    .locals 0

    return-void
.end method

.method public abstract c()Lu2/d;
.end method

.method public f(Ljava/lang/Object;)Ljava/lang/Throwable;
    .locals 2

    instance-of v0, p1, LQ2/p;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, LQ2/p;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_1

    iget-object v1, p1, LQ2/p;->a:Ljava/lang/Throwable;

    :cond_1
    return-object v1
.end method

.method public g(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    return-object p1
.end method

.method public final i(Ljava/lang/Throwable;)V
    .locals 3

    new-instance v0, LC2/a;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Fatal exception in coroutines machinery for "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ". Please read KDoc to \'handleFatalException\' method and report this incident to maintainers"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Ljava/lang/Error;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {p0}, LQ2/E;->c()Lu2/d;

    move-result-object p1

    invoke-interface {p1}, Lu2/d;->getContext()Lu2/i;

    move-result-object p1

    invoke-static {v0, p1}, LQ2/y;->l(Ljava/lang/Throwable;Lu2/i;)V

    return-void
.end method

.method public abstract j()Ljava/lang/Object;
.end method

.method public final run()V
    .locals 9

    :try_start_0
    invoke-virtual {p0}, LQ2/E;->c()Lu2/d;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>"

    invoke-static {v1, v0}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v0, LV2/f;

    iget-object v1, v0, LV2/f;->h:Lw2/c;

    iget-object v0, v0, LV2/f;->j:Ljava/lang/Object;

    invoke-interface {v1}, Lu2/d;->getContext()Lu2/i;

    move-result-object v2

    invoke-static {v2, v0}, LV2/a;->n(Lu2/i;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    sget-object v3, LV2/a;->d:LV2/u;

    const/4 v4, 0x0

    if-eq v0, v3, :cond_0

    invoke-static {v1, v2, v0}, LQ2/y;->x(Lu2/d;Lu2/i;Ljava/lang/Object;)LQ2/s0;

    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_4

    :cond_0
    move-object v3, v4

    :goto_0
    :try_start_1
    invoke-interface {v1}, Lu2/d;->getContext()Lu2/i;

    move-result-object v5

    invoke-virtual {p0}, LQ2/E;->j()Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {p0, v6}, LQ2/E;->f(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v7

    if-nez v7, :cond_1

    iget v8, p0, LQ2/E;->f:I

    invoke-static {v8}, LQ2/y;->p(I)Z

    move-result v8

    if-eqz v8, :cond_1

    sget-object v4, LQ2/t;->e:LQ2/t;

    invoke-interface {v5, v4}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v4

    check-cast v4, LQ2/X;

    goto :goto_1

    :catchall_1
    move-exception v1

    goto :goto_3

    :cond_1
    :goto_1
    if-eqz v4, :cond_2

    invoke-interface {v4}, LQ2/X;->isActive()Z

    move-result v5

    if-nez v5, :cond_2

    invoke-interface {v4}, LQ2/X;->C()Ljava/util/concurrent/CancellationException;

    move-result-object v4

    invoke-virtual {p0, v4}, LQ2/E;->b(Ljava/util/concurrent/CancellationException;)V

    invoke-static {v4}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v4

    invoke-interface {v1, v4}, Lu2/d;->resumeWith(Ljava/lang/Object;)V

    goto :goto_2

    :cond_2
    if-eqz v7, :cond_3

    invoke-static {v7}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v4

    invoke-interface {v1, v4}, Lu2/d;->resumeWith(Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    invoke-virtual {p0, v6}, LQ2/E;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-interface {v1, v4}, Lu2/d;->resumeWith(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :goto_2
    if-eqz v3, :cond_4

    :try_start_2
    invoke-virtual {v3}, LQ2/s0;->f0()Z

    move-result v1

    if-eqz v1, :cond_7

    :cond_4
    invoke-static {v2, v0}, LV2/a;->i(Lu2/i;Ljava/lang/Object;)V

    goto :goto_5

    :goto_3
    if-eqz v3, :cond_5

    invoke-virtual {v3}, LQ2/s0;->f0()Z

    move-result v3

    if-eqz v3, :cond_6

    :cond_5
    invoke-static {v2, v0}, LV2/a;->i(Lu2/i;Ljava/lang/Object;)V

    :cond_6
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_4
    invoke-virtual {p0, v0}, LQ2/E;->i(Ljava/lang/Throwable;)V

    :cond_7
    :goto_5
    return-void
.end method
