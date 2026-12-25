.class public abstract LQ2/a;
.super LQ2/f0;
.source "SourceFile"

# interfaces
.implements Lu2/d;
.implements LQ2/w;


# instance fields
.field public final f:Lu2/i;


# direct methods
.method public constructor <init>(Lu2/i;Z)V
    .locals 0

    invoke-direct {p0, p2}, LQ2/f0;-><init>(Z)V

    sget-object p2, LQ2/t;->e:LQ2/t;

    invoke-interface {p1, p2}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object p2

    check-cast p2, LQ2/X;

    invoke-virtual {p0, p2}, LQ2/f0;->N(LQ2/X;)V

    invoke-interface {p1, p0}, Lu2/i;->z(Lu2/i;)Lu2/i;

    move-result-object p1

    iput-object p1, p0, LQ2/a;->f:Lu2/i;

    return-void
.end method


# virtual methods
.method public final M(LB1/c;)V
    .locals 1

    iget-object v0, p0, LQ2/a;->f:Lu2/i;

    invoke-static {p1, v0}, LQ2/y;->l(Ljava/lang/Throwable;Lu2/i;)V

    return-void
.end method

.method public final U(Ljava/lang/Object;)V
    .locals 2

    instance-of v0, p1, LQ2/p;

    if-eqz v0, :cond_1

    check-cast p1, LQ2/p;

    iget-object v0, p1, LQ2/p;->a:Ljava/lang/Throwable;

    sget-object v1, LQ2/p;->b:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    invoke-virtual {v1, p1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->get(Ljava/lang/Object;)I

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-virtual {p0, v0, p1}, LQ2/a;->c0(Ljava/lang/Throwable;Z)V

    goto :goto_1

    :cond_1
    invoke-virtual {p0, p1}, LQ2/a;->d0(Ljava/lang/Object;)V

    :goto_1
    return-void
.end method

.method public c0(Ljava/lang/Throwable;Z)V
    .locals 0

    return-void
.end method

.method public d0(Ljava/lang/Object;)V
    .locals 0

    return-void
.end method

.method public final e0(LQ2/x;LQ2/a;LD2/e;)V
    .locals 3

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    sget-object v0, Lq2/y;->a:Lq2/y;

    if-eqz p1, :cond_3

    const/4 v1, 0x1

    if-eq p1, v1, :cond_4

    const/4 v1, 0x2

    if-eq p1, v1, :cond_2

    const/4 v0, 0x3

    if-ne p1, v0, :cond_1

    :try_start_0
    iget-object p1, p0, LQ2/a;->f:Lu2/i;

    const/4 v0, 0x0

    invoke-static {p1, v0}, LV2/a;->n(Lu2/i;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    instance-of v2, p3, Lw2/a;

    if-nez v2, :cond_0

    invoke-static {p3, p2, p0}, Ld1/S;->t(LD2/e;Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object p2

    goto :goto_0

    :catchall_0
    move-exception p2

    goto :goto_1

    :cond_0
    invoke-static {v1, p3}, LE2/A;->d(ILjava/lang/Object;)V

    invoke-interface {p3, p2, p0}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_0
    :try_start_2
    invoke-static {p1, v0}, LV2/a;->i(Lu2/i;Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    sget-object p1, Lv2/a;->d:Lv2/a;

    if-eq p2, p1, :cond_4

    invoke-virtual {p0, p2}, LQ2/a;->resumeWith(Ljava/lang/Object;)V

    goto :goto_3

    :catchall_1
    move-exception p1

    goto :goto_2

    :goto_1
    :try_start_3
    invoke-static {p1, v0}, LV2/a;->i(Lu2/i;Ljava/lang/Object;)V

    throw p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_2
    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object p1

    invoke-virtual {p0, p1}, LQ2/a;->resumeWith(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1

    :cond_2
    const-string p1, "<this>"

    invoke-static {p1, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p3, p2, p0}, Ld1/S;->h(LD2/e;Lu2/d;Lu2/d;)Lu2/d;

    move-result-object p1

    invoke-static {p1}, Ld1/S;->m(Lu2/d;)Lu2/d;

    move-result-object p1

    invoke-interface {p1, v0}, Lu2/d;->resumeWith(Ljava/lang/Object;)V

    goto :goto_3

    :cond_3
    :try_start_4
    invoke-static {p3, p2, p0}, Ld1/S;->h(LD2/e;Lu2/d;Lu2/d;)Lu2/d;

    move-result-object p1

    invoke-static {p1}, Ld1/S;->m(Lu2/d;)Lu2/d;

    move-result-object p1

    invoke-static {v0, p1}, LV2/a;->j(Ljava/lang/Object;Lu2/d;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :cond_4
    :goto_3
    return-void

    :catchall_2
    move-exception p1

    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object p2

    invoke-virtual {p0, p2}, LQ2/a;->resumeWith(Ljava/lang/Object;)V

    throw p1
.end method

.method public final getContext()Lu2/i;
    .locals 1

    iget-object v0, p0, LQ2/a;->f:Lu2/i;

    return-object v0
.end method

.method public final n()Lu2/i;
    .locals 1

    iget-object v0, p0, LQ2/a;->f:Lu2/i;

    return-object v0
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 2

    invoke-static {p1}, Lq2/l;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, LQ2/p;

    const/4 v1, 0x0

    invoke-direct {p1, v0, v1}, LQ2/p;-><init>(Ljava/lang/Throwable;Z)V

    :goto_0
    invoke-virtual {p0, p1}, LQ2/f0;->R(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, LQ2/y;->e:LV2/u;

    if-ne p1, v0, :cond_1

    return-void

    :cond_1
    invoke-virtual {p0, p1}, LQ2/a;->p(Ljava/lang/Object;)V

    return-void
.end method

.method public final w()Ljava/lang/String;
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    const-string v1, " was cancelled"

    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
