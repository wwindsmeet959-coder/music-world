.class public abstract LV2/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LV2/u;

.field public static final b:LV2/u;

.field public static final c:LV2/u;

.field public static final d:LV2/u;

.field public static final e:LQ2/q;

.field public static final f:LQ2/q;

.field public static final g:LQ2/q;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, LV2/u;

    const-string v1, "CLOSED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LV2/a;->a:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "UNDEFINED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LV2/a;->b:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "REUSABLE_CLAIMED"

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LV2/a;->c:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "NO_THREAD_ELEMENTS"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LV2/a;->d:LV2/u;

    new-instance v0, LQ2/q;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, LQ2/q;-><init>(I)V

    sput-object v0, LV2/a;->e:LQ2/q;

    new-instance v0, LQ2/q;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, LQ2/q;-><init>(I)V

    sput-object v0, LV2/a;->f:LQ2/q;

    new-instance v0, LQ2/q;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, LQ2/q;-><init>(I)V

    sput-object v0, LV2/a;->g:LQ2/q;

    return-void
.end method

.method public static final a(LD2/c;Ljava/lang/Object;Lu2/i;)V
    .locals 1

    const/4 v0, 0x0

    invoke-static {p0, p1, v0}, LV2/a;->b(LD2/c;Ljava/lang/Object;LB1/c;)LB1/c;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-static {p0, p2}, LQ2/y;->l(Ljava/lang/Throwable;Lu2/i;)V

    :cond_0
    return-void
.end method

.method public static final b(LD2/c;Ljava/lang/Object;LB1/c;)LB1/c;
    .locals 2

    :try_start_0
    invoke-interface {p0, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    if-eq v0, p0, :cond_0

    invoke-static {p2, p0}, Lq2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :goto_0
    return-object p2

    :cond_0
    new-instance p2, LB1/c;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Exception in undelivered element handler for "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object p2
.end method

.method public static final c(I)V
    .locals 1

    const/4 v0, 0x1

    if-lt p0, v0, :cond_0

    return-void

    :cond_0
    const-string v0, "Expected positive parallelism level, but got "

    invoke-static {p0, v0}, LB/j;->g(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final d(LV2/s;JLD2/e;)Ljava/lang/Object;
    .locals 4

    :goto_0
    iget-wide v0, p0, LV2/s;->c:J

    cmp-long v0, v0, p1

    if-ltz v0, :cond_1

    invoke-virtual {p0}, LV2/s;->c()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    return-object p0

    :cond_1
    :goto_1
    sget-object v0, LV2/b;->a:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, LV2/a;->a:LV2/u;

    if-ne v0, v1, :cond_2

    return-object v1

    :cond_2
    check-cast v0, LV2/b;

    check-cast v0, LV2/s;

    if-eqz v0, :cond_4

    :cond_3
    :goto_2
    move-object p0, v0

    goto :goto_0

    :cond_4
    iget-wide v0, p0, LV2/s;->c:J

    const-wide/16 v2, 0x1

    add-long/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p3, v0, p0}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV2/s;

    :cond_5
    sget-object v1, LV2/b;->a:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    const/4 v2, 0x0

    invoke-virtual {v1, p0, v2, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-virtual {p0}, LV2/s;->c()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-virtual {p0}, LV2/b;->d()V

    goto :goto_2

    :cond_6
    invoke-virtual {v1, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_5

    goto :goto_0
.end method

.method public static final e(Ljava/lang/Object;)LV2/s;
    .locals 1

    sget-object v0, LV2/a;->a:LV2/u;

    if-eq p0, v0, :cond_0

    check-cast p0, LV2/s;

    return-object p0

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "Does not contain segment"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final f(Ljava/lang/Throwable;Lu2/i;)V
    .locals 4

    sget-object v0, LV2/d;->a:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LQ2/u;

    :try_start_0
    invoke-interface {v1, p0, p1}, LQ2/u;->G(Ljava/lang/Throwable;Lu2/i;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    if-ne p0, v1, :cond_0

    move-object v2, p0

    goto :goto_1

    :cond_0
    new-instance v2, Ljava/lang/RuntimeException;

    const-string v3, "Exception while trying to handle coroutine exception"

    invoke-direct {v2, v3, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v2, p0}, Lq2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :goto_1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Thread;->getUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    move-result-object v3

    invoke-interface {v3, v1, v2}, Ljava/lang/Thread$UncaughtExceptionHandler;->uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    goto :goto_0

    :cond_1
    :try_start_1
    new-instance v0, LV2/e;

    invoke-direct {v0, p1}, LV2/e;-><init>(Lu2/i;)V

    invoke-static {p0, v0}, Lq2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Thread;->getUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    move-result-object v0

    invoke-interface {v0, p1, p0}, Ljava/lang/Thread$UncaughtExceptionHandler;->uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    return-void
.end method

.method public static final g(Ljava/lang/Object;)Z
    .locals 1

    sget-object v0, LV2/a;->a:LV2/u;

    if-ne p0, v0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static final h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    if-nez p0, :cond_0

    move-object p0, p1

    goto :goto_0

    :cond_0
    instance-of v0, p0, Ljava/util/ArrayList;

    if-eqz v0, :cond_1

    move-object v0, p0

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object p0, v0

    :goto_0
    return-object p0
.end method

.method public static final i(Lu2/i;Ljava/lang/Object;)V
    .locals 2

    sget-object v0, LV2/a;->d:LV2/u;

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    instance-of v0, p1, LV2/x;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    check-cast p1, LV2/x;

    iget-object p0, p1, LV2/x;->b:[LQ2/n0;

    array-length v0, p0

    add-int/lit8 v0, v0, -0x1

    if-gez v0, :cond_1

    return-void

    :cond_1
    aget-object p0, p0, v0

    invoke-static {v1}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object p0, p1, LV2/x;->a:[Ljava/lang/Object;

    aget-object p0, p0, v0

    throw v1

    :cond_2
    sget-object p1, LV2/a;->f:LQ2/q;

    invoke-interface {p0, v1, p1}, Lu2/i;->A(Ljava/lang/Object;LD2/e;)Ljava/lang/Object;

    move-result-object p0

    const-string p1, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>"

    invoke-static {p1, p0}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p0}, Lm0/a;->k(Ljava/lang/Object;)V

    throw v1
.end method

.method public static final j(Ljava/lang/Object;Lu2/d;)V
    .locals 6

    instance-of v0, p1, LV2/f;

    if-eqz v0, :cond_9

    check-cast p1, LV2/f;

    invoke-static {p0}, Lq2/l;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-nez v0, :cond_0

    move-object v1, p0

    goto :goto_0

    :cond_0
    new-instance v1, LQ2/p;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, LQ2/p;-><init>(Ljava/lang/Throwable;Z)V

    :goto_0
    iget-object v0, p1, LV2/f;->g:LQ2/s;

    iget-object v2, p1, LV2/f;->h:Lw2/c;

    invoke-interface {v2}, Lu2/d;->getContext()Lu2/i;

    move-result-object v3

    invoke-virtual {v0, v3}, LQ2/s;->T(Lu2/i;)Z

    move-result v3

    const/4 v4, 0x1

    if-eqz v3, :cond_1

    iput-object v1, p1, LV2/f;->i:Ljava/lang/Object;

    iput v4, p1, LQ2/E;->f:I

    invoke-interface {v2}, Lu2/d;->getContext()Lu2/i;

    move-result-object p0

    invoke-virtual {v0, p0, p1}, LQ2/s;->R(Lu2/i;Ljava/lang/Runnable;)V

    goto/16 :goto_5

    :cond_1
    invoke-static {}, LQ2/o0;->a()LQ2/M;

    move-result-object v0

    invoke-virtual {v0}, LQ2/M;->Z()Z

    move-result v3

    if-eqz v3, :cond_2

    iput-object v1, p1, LV2/f;->i:Ljava/lang/Object;

    iput v4, p1, LQ2/E;->f:I

    invoke-virtual {v0, p1}, LQ2/M;->W(LQ2/E;)V

    goto :goto_5

    :cond_2
    invoke-virtual {v0, v4}, LQ2/M;->Y(Z)V

    :try_start_0
    invoke-interface {v2}, Lu2/d;->getContext()Lu2/i;

    move-result-object v1

    sget-object v3, LQ2/t;->e:LQ2/t;

    invoke-interface {v1, v3}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v1

    check-cast v1, LQ2/X;

    if-eqz v1, :cond_3

    invoke-interface {v1}, LQ2/X;->isActive()Z

    move-result v3

    if-nez v3, :cond_3

    invoke-interface {v1}, LQ2/X;->C()Ljava/util/concurrent/CancellationException;

    move-result-object p0

    invoke-static {p0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object p0

    invoke-virtual {p1, p0}, LV2/f;->resumeWith(Ljava/lang/Object;)V

    goto :goto_2

    :catchall_0
    move-exception p0

    goto :goto_4

    :cond_3
    iget-object v1, p1, LV2/f;->j:Ljava/lang/Object;

    invoke-interface {v2}, Lu2/d;->getContext()Lu2/i;

    move-result-object v3

    invoke-static {v3, v1}, LV2/a;->n(Lu2/i;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    sget-object v5, LV2/a;->d:LV2/u;

    if-eq v1, v5, :cond_4

    invoke-static {v2, v3, v1}, LQ2/y;->x(Lu2/d;Lu2/i;Ljava/lang/Object;)LQ2/s0;

    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :cond_4
    const/4 v5, 0x0

    :goto_1
    :try_start_1
    invoke-interface {v2, p0}, Lu2/d;->resumeWith(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz v5, :cond_5

    :try_start_2
    invoke-virtual {v5}, LQ2/s0;->f0()Z

    move-result p0

    if-eqz p0, :cond_6

    :cond_5
    invoke-static {v3, v1}, LV2/a;->i(Lu2/i;Ljava/lang/Object;)V

    :cond_6
    :goto_2
    invoke-virtual {v0}, LQ2/M;->b0()Z

    move-result p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-nez p0, :cond_6

    :goto_3
    invoke-virtual {v0, v4}, LQ2/M;->V(Z)V

    goto :goto_5

    :catchall_1
    move-exception p0

    if-eqz v5, :cond_7

    :try_start_3
    invoke-virtual {v5}, LQ2/s0;->f0()Z

    move-result v2

    if-eqz v2, :cond_8

    :cond_7
    invoke-static {v3, v1}, LV2/a;->i(Lu2/i;Ljava/lang/Object;)V

    :cond_8
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_4
    :try_start_4
    invoke-virtual {p1, p0}, LQ2/E;->i(Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    goto :goto_3

    :catchall_2
    move-exception p0

    invoke-virtual {v0, v4}, LQ2/M;->V(Z)V

    throw p0

    :cond_9
    invoke-interface {p1, p0}, Lu2/d;->resumeWith(Ljava/lang/Object;)V

    :goto_5
    return-void
.end method

.method public static final k(Ljava/lang/String;JJJ)J
    .locals 4

    sget v0, LV2/v;->a:I

    :try_start_0
    invoke-static {p0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-static {v0}, LN2/v;->u0(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object p1

    const/16 p2, 0x27

    const-string v1, "System property \'"

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    cmp-long p1, p3, v2

    if-gtz p1, :cond_1

    cmp-long p1, v2, p5

    if-gtz p1, :cond_1

    move-wide p1, v2

    :goto_1
    return-wide p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "\' should be in range "

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3, p4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p0, ".."

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p5, p6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p0, ", but is \'"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "\' has unrecognized value \'"

    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static l(Ljava/lang/String;IIII)I
    .locals 7

    and-int/lit8 v0, p4, 0x4

    if-eqz v0, :cond_0

    const/4 p2, 0x1

    :cond_0
    and-int/lit8 p4, p4, 0x8

    if-eqz p4, :cond_1

    const p3, 0x7fffffff

    :cond_1
    int-to-long v1, p1

    int-to-long v3, p2

    int-to-long v5, p3

    move-object v0, p0

    invoke-static/range {v0 .. v6}, LV2/a;->k(Ljava/lang/String;JJJ)J

    move-result-wide p0

    long-to-int p0, p0

    return p0
.end method

.method public static final m(Lu2/i;)Ljava/lang/Object;
    .locals 2

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    sget-object v1, LV2/a;->e:LQ2/q;

    invoke-interface {p0, v0, v1}, Lu2/i;->A(Ljava/lang/Object;LD2/e;)Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, LE2/l;->b(Ljava/lang/Object;)V

    return-object p0
.end method

.method public static final n(Lu2/i;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    if-nez p1, :cond_0

    invoke-static {p0}, LV2/a;->m(Lu2/i;)Ljava/lang/Object;

    move-result-object p1

    :cond_0
    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    if-ne p1, v0, :cond_1

    sget-object p0, LV2/a;->d:LV2/u;

    goto :goto_0

    :cond_1
    instance-of v0, p1, Ljava/lang/Integer;

    if-eqz v0, :cond_2

    new-instance v0, LV2/x;

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    invoke-direct {v0, p1, p0}, LV2/x;-><init>(ILu2/i;)V

    sget-object p1, LV2/a;->g:LQ2/q;

    invoke-interface {p0, v0, p1}, Lu2/i;->A(Ljava/lang/Object;LD2/e;)Ljava/lang/Object;

    move-result-object p0

    :goto_0
    return-object p0

    :cond_2
    invoke-static {p1}, Lm0/a;->k(Ljava/lang/Object;)V

    const/4 p0, 0x0

    throw p0
.end method
