.class public final LS2/q;
.super LQ2/a;
.source "SourceFile"

# interfaces
.implements LS2/r;
.implements LS2/i;


# instance fields
.field public final g:LS2/e;


# direct methods
.method public constructor <init>(Lu2/i;LS2/e;)V
    .locals 1

    const/4 v0, 0x1

    invoke-direct {p0, p1, v0}, LQ2/a;-><init>(Lu2/i;Z)V

    iput-object p2, p0, LS2/q;->g:LS2/e;

    return-void
.end method


# virtual methods
.method public final a(Lw2/i;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LS2/q;->g:LS2/e;

    invoke-virtual {v0, p1}, LS2/e;->a(Lw2/i;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final b(Ljava/util/concurrent/CancellationException;)V
    .locals 2

    sget-object v0, LQ2/f0;->d:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, LQ2/p;

    if-nez v1, :cond_2

    instance-of v1, v0, LQ2/e0;

    if-eqz v1, :cond_0

    check-cast v0, LQ2/e0;

    invoke-virtual {v0}, LQ2/e0;->d()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    if-nez p1, :cond_1

    new-instance p1, LQ2/Y;

    invoke-virtual {p0}, LQ2/a;->w()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-direct {p1, v0, v1, p0}, LQ2/Y;-><init>(Ljava/lang/String;Ljava/lang/Throwable;LQ2/f0;)V

    :cond_1
    invoke-virtual {p0, p1}, LS2/q;->s(Ljava/util/concurrent/CancellationException;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public final c0(Ljava/lang/Throwable;Z)V
    .locals 2

    const/4 v0, 0x0

    iget-object v1, p0, LS2/q;->g:LS2/e;

    invoke-virtual {v1, p1, v0}, LS2/e;->i(Ljava/lang/Throwable;Z)Z

    move-result v0

    if-nez v0, :cond_0

    if-nez p2, :cond_0

    iget-object p2, p0, LQ2/a;->f:Lu2/i;

    invoke-static {p1, p2}, LQ2/y;->l(Ljava/lang/Throwable;Lu2/i;)V

    :cond_0
    return-void
.end method

.method public final d0(Ljava/lang/Object;)V
    .locals 2

    check-cast p1, Lq2/y;

    const/4 p1, 0x0

    iget-object v0, p0, LS2/q;->g:LS2/e;

    const/4 v1, 0x0

    invoke-virtual {v0, v1, p1}, LS2/e;->i(Ljava/lang/Throwable;Z)Z

    return-void
.end method

.method public final g()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LS2/q;->g:LS2/e;

    invoke-virtual {v0}, LS2/e;->g()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final iterator()LS2/c;
    .locals 2

    iget-object v0, p0, LS2/q;->g:LS2/e;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LS2/c;

    invoke-direct {v1, v0}, LS2/c;-><init>(LS2/e;)V

    return-object v1
.end method

.method public final l(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LS2/q;->g:LS2/e;

    invoke-interface {v0, p1}, LS2/t;->l(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final m(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LS2/q;->g:LS2/e;

    invoke-interface {v0, p1, p2}, LS2/t;->m(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final s(Ljava/util/concurrent/CancellationException;)V
    .locals 2

    const/4 v0, 0x1

    iget-object v1, p0, LS2/q;->g:LS2/e;

    invoke-virtual {v1, p1, v0}, LS2/e;->i(Ljava/lang/Throwable;Z)Z

    invoke-virtual {p0, p1}, LQ2/f0;->r(Ljava/lang/Object;)Z

    return-void
.end method
