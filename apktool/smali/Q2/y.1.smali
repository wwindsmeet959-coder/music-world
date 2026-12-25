.class public abstract LQ2/y;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LV2/u;

.field public static final b:LV2/u;

.field public static final c:LV2/u;

.field public static final d:LV2/u;

.field public static final e:LV2/u;

.field public static final f:LV2/u;

.field public static final g:LV2/u;

.field public static final h:LV2/u;

.field public static final i:LQ2/H;

.field public static final j:LQ2/H;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, LV2/u;

    const-string v1, "RESUME_TOKEN"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LQ2/y;->a:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "REMOVED_TASK"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LQ2/y;->b:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "CLOSED_EMPTY"

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LQ2/y;->c:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "COMPLETING_ALREADY"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LQ2/y;->d:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "COMPLETING_WAITING_CHILDREN"

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LQ2/y;->e:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "COMPLETING_RETRY"

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LQ2/y;->f:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "TOO_LATE_TO_CANCEL"

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LQ2/y;->g:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "SEALED"

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LQ2/y;->h:LV2/u;

    new-instance v0, LQ2/H;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LQ2/H;-><init>(Z)V

    sput-object v0, LQ2/y;->i:LQ2/H;

    new-instance v0, LQ2/H;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LQ2/H;-><init>(Z)V

    sput-object v0, LQ2/y;->j:LQ2/H;

    return-void
.end method

.method public static final a(Lu2/i;)LV2/c;
    .locals 3

    new-instance v0, LV2/c;

    sget-object v1, LQ2/t;->e:LQ2/t;

    invoke-interface {p0, v1}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, LQ2/Z;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, LQ2/Z;-><init>(LQ2/X;)V

    invoke-interface {p0, v1}, Lu2/i;->z(Lu2/i;)Lu2/i;

    move-result-object p0

    :goto_0
    invoke-direct {v0, p0}, LV2/c;-><init>(Lu2/i;)V

    return-object v0
.end method

.method public static b()LQ2/m0;
    .locals 2

    new-instance v0, LQ2/m0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LQ2/Z;-><init>(LQ2/X;)V

    return-object v0
.end method

.method public static final c(LQ2/w;Ljava/util/concurrent/CancellationException;)V
    .locals 2

    invoke-interface {p0}, LQ2/w;->n()Lu2/i;

    move-result-object v0

    sget-object v1, LQ2/t;->e:LQ2/t;

    invoke-interface {v0, v1}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v0

    check-cast v0, LQ2/X;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, LQ2/X;->b(Ljava/util/concurrent/CancellationException;)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Scope cannot be cancelled because it does not have a job: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static final d(LQ2/X;Lw2/i;)Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    invoke-interface {p0, v0}, LQ2/X;->b(Ljava/util/concurrent/CancellationException;)V

    invoke-interface {p0, p1}, LQ2/X;->B(Lw2/c;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, Lv2/a;->d:Lv2/a;

    if-ne p0, p1, :cond_0

    goto :goto_0

    :cond_0
    sget-object p0, Lq2/y;->a:Lq2/y;

    :goto_0
    return-object p0
.end method

.method public static final e(LD2/e;Lu2/d;)Ljava/lang/Object;
    .locals 2

    new-instance v0, LV2/r;

    invoke-interface {p1}, Lu2/d;->getContext()Lu2/i;

    move-result-object v1

    invoke-direct {v0, p1, v1}, LV2/r;-><init>(Lu2/d;Lu2/i;)V

    invoke-static {v0, v0, p0}, La/a;->A0(LV2/r;LV2/r;LD2/e;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final f(JLw2/c;)Ljava/lang/Object;
    .locals 4

    const-wide/16 v0, 0x0

    cmp-long v0, p0, v0

    sget-object v1, Lq2/y;->a:Lq2/y;

    if-gtz v0, :cond_0

    return-object v1

    :cond_0
    new-instance v0, LQ2/h;

    invoke-static {p2}, Ld1/S;->m(Lu2/d;)Lu2/d;

    move-result-object p2

    const/4 v2, 0x1

    invoke-direct {v0, v2, p2}, LQ2/h;-><init>(ILu2/d;)V

    invoke-virtual {v0}, LQ2/h;->r()V

    const-wide v2, 0x7fffffffffffffffL

    cmp-long p2, p0, v2

    if-gez p2, :cond_3

    iget-object p2, v0, LQ2/h;->h:Lu2/i;

    sget-object v2, Lu2/e;->d:Lu2/e;

    invoke-interface {p2, v2}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object p2

    instance-of v2, p2, LQ2/C;

    if-eqz v2, :cond_1

    check-cast p2, LQ2/C;

    goto :goto_0

    :cond_1
    const/4 p2, 0x0

    :goto_0
    if-nez p2, :cond_2

    sget-object p2, LQ2/A;->a:LQ2/C;

    :cond_2
    invoke-interface {p2, p0, p1, v0}, LQ2/C;->n(JLQ2/h;)V

    :cond_3
    invoke-virtual {v0}, LQ2/h;->q()Ljava/lang/Object;

    move-result-object p0

    sget-object p1, Lv2/a;->d:Lv2/a;

    if-ne p0, p1, :cond_4

    return-object p0

    :cond_4
    return-object v1
.end method

.method public static final g(Lu2/i;)V
    .locals 1

    sget-object v0, LQ2/t;->e:LQ2/t;

    invoke-interface {p0, v0}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object p0

    check-cast p0, LQ2/X;

    if-eqz p0, :cond_1

    invoke-interface {p0}, LQ2/X;->isActive()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p0}, LQ2/X;->C()Ljava/util/concurrent/CancellationException;

    move-result-object p0

    throw p0

    :cond_1
    :goto_0
    return-void
.end method

.method public static final h(Lu2/i;Lu2/i;Z)Lu2/i;
    .locals 3

    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    new-instance v0, LQ2/q;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LQ2/q;-><init>(I)V

    invoke-interface {p0, p2, v0}, Lu2/i;->A(Ljava/lang/Object;LD2/e;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    new-instance v1, LQ2/q;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, LQ2/q;-><init>(I)V

    invoke-interface {p1, p2, v1}, Lu2/i;->A(Ljava/lang/Object;LD2/e;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez v0, :cond_0

    if-nez p2, :cond_0

    invoke-interface {p0, p1}, Lu2/i;->z(Lu2/i;)Lu2/i;

    move-result-object p0

    return-object p0

    :cond_0
    sget-object v0, Lu2/j;->d:Lu2/j;

    new-instance v1, LQ2/q;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, LQ2/q;-><init>(I)V

    invoke-interface {p0, v0, v1}, Lu2/i;->A(Ljava/lang/Object;LD2/e;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lu2/i;

    if-eqz p2, :cond_1

    check-cast p1, Lu2/i;

    new-instance p2, LQ2/q;

    const/4 v1, 0x2

    invoke-direct {p2, v1}, LQ2/q;-><init>(I)V

    invoke-interface {p1, v0, p2}, Lu2/i;->A(Ljava/lang/Object;LD2/e;)Ljava/lang/Object;

    move-result-object p1

    :cond_1
    check-cast p1, Lu2/i;

    invoke-interface {p0, p1}, Lu2/i;->z(Lu2/i;)Lu2/i;

    move-result-object p0

    return-object p0
.end method

.method public static final i(Ljava/lang/Object;)Ljava/lang/String;
    .locals 0

    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final j(Lu2/i;)LQ2/X;
    .locals 3

    sget-object v0, LQ2/t;->e:LQ2/t;

    invoke-interface {p0, v0}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v0

    check-cast v0, LQ2/X;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Current context doesn\'t contain Job in it: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final k(Lu2/d;)LQ2/h;
    .locals 6

    instance-of v0, p0, LV2/f;

    if-nez v0, :cond_0

    new-instance v0, LQ2/h;

    const/4 v1, 0x1

    invoke-direct {v0, v1, p0}, LQ2/h;-><init>(ILu2/d;)V

    return-object v0

    :cond_0
    move-object v0, p0

    check-cast v0, LV2/f;

    :cond_1
    :goto_0
    sget-object v1, LV2/f;->k:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    sget-object v3, LV2/a;->c:LV2/u;

    const/4 v4, 0x0

    if-nez v2, :cond_2

    invoke-virtual {v1, v0, v3}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v2, v4

    goto :goto_1

    :cond_2
    instance-of v5, v2, LQ2/h;

    if-eqz v5, :cond_8

    :cond_3
    invoke-virtual {v1, v0, v2, v3}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_7

    check-cast v2, LQ2/h;

    :goto_1
    if-eqz v2, :cond_6

    sget-object v0, LQ2/h;->j:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v3, v1, LQ2/o;

    if-eqz v3, :cond_4

    check-cast v1, LQ2/o;

    iget-object v1, v1, LQ2/o;->d:Ljava/lang/Object;

    if-eqz v1, :cond_4

    invoke-virtual {v2}, LQ2/h;->n()V

    goto :goto_2

    :cond_4
    const v1, 0x1fffffff

    sget-object v3, LQ2/h;->i:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    invoke-virtual {v3, v2, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->set(Ljava/lang/Object;I)V

    sget-object v1, LQ2/b;->a:LQ2/b;

    invoke-virtual {v0, v2, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v4, v2

    :goto_2
    if-nez v4, :cond_5

    goto :goto_3

    :cond_5
    return-object v4

    :cond_6
    :goto_3
    new-instance v0, LQ2/h;

    const/4 v1, 0x2

    invoke-direct {v0, v1, p0}, LQ2/h;-><init>(ILu2/d;)V

    return-object v0

    :cond_7
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-eq v5, v2, :cond_3

    goto :goto_0

    :cond_8
    if-eq v2, v3, :cond_1

    instance-of v1, v2, Ljava/lang/Throwable;

    if-eqz v1, :cond_9

    goto :goto_0

    :cond_9
    new-instance p0, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Inconsistent state "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final l(Ljava/lang/Throwable;Lu2/i;)V
    .locals 3

    :try_start_0
    sget-object v0, LQ2/t;->d:LQ2/t;

    invoke-interface {p1, v0}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v0

    check-cast v0, LQ2/u;

    if-eqz v0, :cond_0

    invoke-interface {v0, p0, p1}, LQ2/u;->G(Ljava/lang/Throwable;Lu2/i;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    goto :goto_0

    :cond_0
    invoke-static {p0, p1}, LV2/a;->f(Ljava/lang/Throwable;Lu2/i;)V

    return-void

    :goto_0
    if-ne p0, v0, :cond_1

    goto :goto_1

    :cond_1
    new-instance v1, Ljava/lang/RuntimeException;

    const-string v2, "Exception while trying to handle coroutine exception"

    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v1, p0}, Lq2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    move-object p0, v1

    :goto_1
    invoke-static {p0, p1}, LV2/a;->f(Ljava/lang/Throwable;Lu2/i;)V

    return-void
.end method

.method public static final m(LQ2/X;ZLQ2/b0;)LQ2/G;
    .locals 10

    instance-of v0, p0, LQ2/f0;

    if-eqz v0, :cond_0

    check-cast p0, LQ2/f0;

    invoke-virtual {p0, p1, p2}, LQ2/f0;->O(ZLQ2/b0;)LQ2/G;

    move-result-object p0

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, LQ2/b0;->j()Z

    move-result v0

    new-instance v9, LQ2/a0;

    const-string v6, "invoke(Ljava/lang/Throwable;)V"

    const/4 v7, 0x0

    const/4 v2, 0x1

    const-class v4, LQ2/b0;

    const-string v5, "invoke"

    const/4 v8, 0x0

    move-object v1, v9

    move-object v3, p2

    invoke-direct/range {v1 .. v8}, LQ2/a0;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-interface {p0, v0, p1, v9}, LQ2/X;->u(ZZLQ2/a0;)LQ2/G;

    move-result-object p0

    :goto_0
    return-object p0
.end method

.method public static final n(LQ2/w;)Z
    .locals 1

    invoke-interface {p0}, LQ2/w;->n()Lu2/i;

    move-result-object p0

    sget-object v0, LQ2/t;->e:LQ2/t;

    invoke-interface {p0, v0}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object p0

    check-cast p0, LQ2/X;

    if-eqz p0, :cond_0

    invoke-interface {p0}, LQ2/X;->isActive()Z

    move-result p0

    goto :goto_0

    :cond_0
    const/4 p0, 0x1

    :goto_0
    return p0
.end method

.method public static final o(Lu2/i;)Z
    .locals 1

    sget-object v0, LQ2/t;->e:LQ2/t;

    invoke-interface {p0, v0}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object p0

    check-cast p0, LQ2/X;

    if-eqz p0, :cond_0

    invoke-interface {p0}, LQ2/X;->isActive()Z

    move-result p0

    goto :goto_0

    :cond_0
    const/4 p0, 0x1

    :goto_0
    return p0
.end method

.method public static final p(I)Z
    .locals 2

    const/4 v0, 0x1

    if-eq p0, v0, :cond_1

    const/4 v1, 0x2

    if-ne p0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :cond_1
    :goto_0
    return v0
.end method

.method public static q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;
    .locals 1

    and-int/lit8 v0, p4, 0x1

    if-eqz v0, :cond_0

    sget-object p1, Lu2/j;->d:Lu2/j;

    :cond_0
    and-int/lit8 p4, p4, 0x2

    if-eqz p4, :cond_1

    sget-object p2, LQ2/x;->d:LQ2/x;

    :cond_1
    invoke-static {p0, p1}, LQ2/y;->r(LQ2/w;Lu2/i;)Lu2/i;

    move-result-object p0

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p1, LQ2/x;->e:LQ2/x;

    if-ne p2, p1, :cond_2

    new-instance p1, LQ2/g0;

    invoke-direct {p1, p0, p3}, LQ2/g0;-><init>(Lu2/i;LD2/e;)V

    goto :goto_0

    :cond_2
    new-instance p1, LQ2/B;

    const/4 p4, 0x1

    const/4 v0, 0x1

    invoke-direct {p1, p0, p4, v0}, LQ2/B;-><init>(Lu2/i;ZI)V

    :goto_0
    invoke-virtual {p1, p2, p1, p3}, LQ2/a;->e0(LQ2/x;LQ2/a;LD2/e;)V

    return-object p1
.end method

.method public static final r(LQ2/w;Lu2/i;)Lu2/i;
    .locals 1

    invoke-interface {p0}, LQ2/w;->n()Lu2/i;

    move-result-object p0

    const/4 v0, 0x1

    invoke-static {p0, p1, v0}, LQ2/y;->h(Lu2/i;Lu2/i;Z)Lu2/i;

    move-result-object p0

    sget-object p1, LQ2/F;->a:LX2/e;

    if-eq p0, p1, :cond_0

    sget-object v0, Lu2/e;->d:Lu2/e;

    invoke-interface {p0, v0}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-interface {p0, p1}, Lu2/i;->z(Lu2/i;)Lu2/i;

    move-result-object p0

    :cond_0
    return-object p0
.end method

.method public static final s(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    instance-of v0, p0, LQ2/p;

    if-eqz v0, :cond_0

    check-cast p0, LQ2/p;

    iget-object p0, p0, LQ2/p;->a:Ljava/lang/Throwable;

    invoke-static {p0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object p0

    :cond_0
    return-object p0
.end method

.method public static final t(LQ2/h;Lu2/d;Z)V
    .locals 2

    sget-object v0, LQ2/h;->j:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0, v0}, LQ2/h;->f(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-static {v1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object p0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, v0}, LQ2/h;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    :goto_0
    if-eqz p2, :cond_5

    const-string p2, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>"

    invoke-static {p2, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p1, LV2/f;

    iget-object p2, p1, LV2/f;->h:Lw2/c;

    invoke-interface {p2}, Lu2/d;->getContext()Lu2/i;

    move-result-object v0

    iget-object p1, p1, LV2/f;->j:Ljava/lang/Object;

    invoke-static {v0, p1}, LV2/a;->n(Lu2/i;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    sget-object v1, LV2/a;->d:LV2/u;

    if-eq p1, v1, :cond_1

    invoke-static {p2, v0, p1}, LQ2/y;->x(Lu2/d;Lu2/i;Ljava/lang/Object;)LQ2/s0;

    move-result-object v1

    goto :goto_1

    :cond_1
    const/4 v1, 0x0

    :goto_1
    :try_start_0
    invoke-interface {p2, p0}, Lu2/d;->resumeWith(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_2

    invoke-virtual {v1}, LQ2/s0;->f0()Z

    move-result p0

    if-eqz p0, :cond_6

    :cond_2
    invoke-static {v0, p1}, LV2/a;->i(Lu2/i;Ljava/lang/Object;)V

    goto :goto_2

    :catchall_0
    move-exception p0

    if-eqz v1, :cond_3

    invoke-virtual {v1}, LQ2/s0;->f0()Z

    move-result p2

    if-eqz p2, :cond_4

    :cond_3
    invoke-static {v0, p1}, LV2/a;->i(Lu2/i;Ljava/lang/Object;)V

    :cond_4
    throw p0

    :cond_5
    invoke-interface {p1, p0}, Lu2/d;->resumeWith(Ljava/lang/Object;)V

    :cond_6
    :goto_2
    return-void
.end method

.method public static final u(LR2/d;LD2/e;)Ljava/lang/Object;
    .locals 6

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    sget-object v1, Lu2/e;->d:Lu2/e;

    invoke-virtual {p0, v1}, LQ2/s;->f(Lu2/h;)Lu2/g;

    move-result-object v2

    check-cast v2, Lu2/f;

    sget-object v3, Lu2/j;->d:Lu2/j;

    const/4 v4, 0x1

    if-nez v2, :cond_0

    invoke-static {}, LQ2/o0;->a()LQ2/M;

    move-result-object v2

    invoke-static {p0, v2}, Lf/b;->n(Lu2/g;Lu2/i;)Lu2/i;

    move-result-object p0

    invoke-static {v3, p0, v4}, LQ2/y;->h(Lu2/i;Lu2/i;Z)Lu2/i;

    move-result-object p0

    sget-object v3, LQ2/F;->a:LX2/e;

    if-eq p0, v3, :cond_2

    invoke-interface {p0, v1}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v1

    if-nez v1, :cond_2

    invoke-interface {p0, v3}, Lu2/i;->z(Lu2/i;)Lu2/i;

    move-result-object p0

    goto :goto_0

    :cond_0
    instance-of v5, v2, LQ2/M;

    if-eqz v5, :cond_1

    check-cast v2, LQ2/M;

    :cond_1
    sget-object v2, LQ2/o0;->a:Ljava/lang/ThreadLocal;

    invoke-virtual {v2}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LQ2/M;

    invoke-static {v3, p0, v4}, LQ2/y;->h(Lu2/i;Lu2/i;Z)Lu2/i;

    move-result-object p0

    sget-object v3, LQ2/F;->a:LX2/e;

    if-eq p0, v3, :cond_2

    invoke-interface {p0, v1}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v1

    if-nez v1, :cond_2

    invoke-interface {p0, v3}, Lu2/i;->z(Lu2/i;)Lu2/i;

    move-result-object p0

    :cond_2
    :goto_0
    new-instance v1, LQ2/c;

    invoke-direct {v1, p0, v0, v2}, LQ2/c;-><init>(Lu2/i;Ljava/lang/Thread;LQ2/M;)V

    sget-object p0, LQ2/x;->d:LQ2/x;

    invoke-virtual {v1, p0, v1, p1}, LQ2/a;->e0(LQ2/x;LQ2/a;LD2/e;)V

    const/4 p0, 0x0

    iget-object p1, v1, LQ2/c;->h:LQ2/M;

    if-eqz p1, :cond_3

    sget v0, LQ2/M;->i:I

    invoke-virtual {p1, p0}, LQ2/M;->Y(Z)V

    :cond_3
    :goto_1
    :try_start_0
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v0

    if-nez v0, :cond_9

    if-eqz p1, :cond_4

    invoke-virtual {p1}, LQ2/M;->a0()J

    move-result-wide v2

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_4

    :cond_4
    const-wide v2, 0x7fffffffffffffffL

    :goto_2
    sget-object v0, LQ2/f0;->d:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    instance-of v4, v4, LQ2/S;

    if-eqz v4, :cond_5

    invoke-static {v1, v2, v3}, Ljava/util/concurrent/locks/LockSupport;->parkNanos(Ljava/lang/Object;J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :cond_5
    if-eqz p1, :cond_6

    sget v2, LQ2/M;->i:I

    invoke-virtual {p1, p0}, LQ2/M;->V(Z)V

    :cond_6
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, LQ2/y;->w(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    instance-of p1, p0, LQ2/p;

    if-eqz p1, :cond_7

    move-object p1, p0

    check-cast p1, LQ2/p;

    goto :goto_3

    :cond_7
    const/4 p1, 0x0

    :goto_3
    if-nez p1, :cond_8

    return-object p0

    :cond_8
    iget-object p0, p1, LQ2/p;->a:Ljava/lang/Throwable;

    throw p0

    :cond_9
    :try_start_1
    new-instance v0, Ljava/lang/InterruptedException;

    invoke-direct {v0}, Ljava/lang/InterruptedException;-><init>()V

    invoke-virtual {v1, v0}, LQ2/f0;->r(Ljava/lang/Object;)Z

    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_4
    if-eqz p1, :cond_a

    sget v1, LQ2/M;->i:I

    invoke-virtual {p1, p0}, LQ2/M;->V(Z)V

    :cond_a
    throw v0
.end method

.method public static final v(Lu2/d;)Ljava/lang/String;
    .locals 3

    instance-of v0, p0, LV2/f;

    if-eqz v0, :cond_0

    check-cast p0, LV2/f;

    invoke-virtual {p0}, LV2/f;->toString()Ljava/lang/String;

    move-result-object p0

    goto :goto_2

    :cond_0
    const/16 v0, 0x40

    :try_start_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {p0}, LQ2/y;->i(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    invoke-static {v1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v1

    :goto_0
    invoke-static {v1}, Lq2/l;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v2

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {p0}, LQ2/y;->i(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    :goto_1
    move-object p0, v1

    check-cast p0, Ljava/lang/String;

    :goto_2
    return-object p0
.end method

.method public static final w(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    instance-of v0, p0, LQ2/T;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, LQ2/T;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_2

    iget-object v0, v0, LQ2/T;->a:LQ2/S;

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    move-object p0, v0

    :cond_2
    :goto_1
    return-object p0
.end method

.method public static final x(Lu2/d;Lu2/i;Ljava/lang/Object;)LQ2/s0;
    .locals 2

    instance-of v0, p0, Lw2/d;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    sget-object v0, LQ2/t0;->d:LQ2/t0;

    invoke-interface {p1, v0}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v0

    if-eqz v0, :cond_4

    check-cast p0, Lw2/d;

    :cond_1
    instance-of v0, p0, LQ2/D;

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    invoke-interface {p0}, Lw2/d;->getCallerFrame()Lw2/d;

    move-result-object p0

    if-nez p0, :cond_3

    goto :goto_0

    :cond_3
    instance-of v0, p0, LQ2/s0;

    if-eqz v0, :cond_1

    move-object v1, p0

    check-cast v1, LQ2/s0;

    :goto_0
    if-eqz v1, :cond_4

    invoke-virtual {v1, p1, p2}, LQ2/s0;->g0(Lu2/i;Ljava/lang/Object;)V

    :cond_4
    return-object v1
.end method

.method public static final y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;
    .locals 4

    invoke-interface {p2}, Lu2/d;->getContext()Lu2/i;

    move-result-object v0

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    new-instance v2, LQ2/q;

    const/4 v3, 0x0

    invoke-direct {v2, v3}, LQ2/q;-><init>(I)V

    invoke-interface {p0, v1, v2}, Lu2/i;->A(Ljava/lang/Object;LD2/e;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    invoke-interface {v0, p0}, Lu2/i;->z(Lu2/i;)Lu2/i;

    move-result-object p0

    goto :goto_0

    :cond_0
    invoke-static {v0, p0, v2}, LQ2/y;->h(Lu2/i;Lu2/i;Z)Lu2/i;

    move-result-object p0

    :goto_0
    invoke-static {p0}, LQ2/y;->g(Lu2/i;)V

    if-ne p0, v0, :cond_1

    new-instance v0, LV2/r;

    invoke-direct {v0, p2, p0}, LV2/r;-><init>(Lu2/d;Lu2/i;)V

    invoke-static {v0, v0, p1}, La/a;->A0(LV2/r;LV2/r;LD2/e;)Ljava/lang/Object;

    move-result-object p0

    goto :goto_1

    :cond_1
    sget-object v1, Lu2/e;->d:Lu2/e;

    invoke-interface {p0, v1}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v3

    invoke-interface {v0, v1}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v0

    invoke-static {v3, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v0, LQ2/s0;

    invoke-direct {v0, p2, p0}, LQ2/s0;-><init>(Lu2/d;Lu2/i;)V

    const/4 p0, 0x0

    iget-object p2, v0, LQ2/a;->f:Lu2/i;

    invoke-static {p2, p0}, LV2/a;->n(Lu2/i;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    :try_start_0
    invoke-static {v0, v0, p1}, La/a;->A0(LV2/r;LV2/r;LD2/e;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {p2, p0}, LV2/a;->i(Lu2/i;Ljava/lang/Object;)V

    move-object p0, p1

    goto :goto_1

    :catchall_0
    move-exception p1

    invoke-static {p2, p0}, LV2/a;->i(Lu2/i;Ljava/lang/Object;)V

    throw p1

    :cond_2
    new-instance v0, LQ2/D;

    invoke-direct {v0, p2, p0}, LV2/r;-><init>(Lu2/d;Lu2/i;)V

    :try_start_1
    invoke-static {p1, v0, v0}, Ld1/S;->h(LD2/e;Lu2/d;Lu2/d;)Lu2/d;

    move-result-object p0

    invoke-static {p0}, Ld1/S;->m(Lu2/d;)Lu2/d;

    move-result-object p0

    sget-object p1, Lq2/y;->a:Lq2/y;

    invoke-static {p1, p0}, LV2/a;->j(Ljava/lang/Object;Lu2/d;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :cond_3
    sget-object p0, LQ2/D;->h:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->get(Ljava/lang/Object;)I

    move-result p1

    if-eqz p1, :cond_6

    const/4 p0, 0x2

    if-ne p1, p0, :cond_5

    sget-object p0, LQ2/f0;->d:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, LQ2/y;->w(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    instance-of p1, p0, LQ2/p;

    if-nez p1, :cond_4

    goto :goto_1

    :cond_4
    check-cast p0, LQ2/p;

    iget-object p0, p0, LQ2/p;->a:Ljava/lang/Throwable;

    throw p0

    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Already suspended"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_6
    const/4 p1, 0x1

    invoke-virtual {p0, v0, v2, p1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    move-result p0

    if-eqz p0, :cond_3

    sget-object p0, Lv2/a;->d:Lv2/a;

    :goto_1
    return-object p0

    :catchall_1
    move-exception p0

    invoke-static {p0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object p1

    invoke-virtual {v0, p1}, LQ2/a;->resumeWith(Ljava/lang/Object;)V

    throw p0
.end method

.method public static final z(LI0/d;)Ljava/lang/Object;
    .locals 7

    invoke-interface {p0}, Lu2/d;->getContext()Lu2/i;

    move-result-object v0

    invoke-static {v0}, LQ2/y;->g(Lu2/i;)V

    invoke-static {p0}, Ld1/S;->m(Lu2/d;)Lu2/d;

    move-result-object p0

    instance-of v1, p0, LV2/f;

    if-eqz v1, :cond_0

    check-cast p0, LV2/f;

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    sget-object v1, Lq2/y;->a:Lq2/y;

    sget-object v2, Lv2/a;->d:Lv2/a;

    if-nez p0, :cond_1

    move-object p0, v1

    goto :goto_2

    :cond_1
    iget-object v3, p0, LV2/f;->g:LQ2/s;

    invoke-virtual {v3, v0}, LQ2/s;->T(Lu2/i;)Z

    move-result v4

    const/4 v5, 0x1

    if-eqz v4, :cond_2

    iput-object v1, p0, LV2/f;->i:Ljava/lang/Object;

    iput v5, p0, LQ2/E;->f:I

    invoke-virtual {v3, v0, p0}, LQ2/s;->S(Lu2/i;Ljava/lang/Runnable;)V

    goto :goto_1

    :cond_2
    new-instance v4, LQ2/v0;

    sget-object v6, LQ2/v0;->e:LQ2/t;

    invoke-direct {v4, v6}, Lu2/a;-><init>(Lu2/h;)V

    invoke-interface {v0, v4}, Lu2/i;->z(Lu2/i;)Lu2/i;

    move-result-object v0

    iput-object v1, p0, LV2/f;->i:Ljava/lang/Object;

    iput v5, p0, LQ2/E;->f:I

    invoke-virtual {v3, v0, p0}, LQ2/s;->S(Lu2/i;Ljava/lang/Runnable;)V

    :goto_1
    move-object p0, v2

    :goto_2
    if-ne p0, v2, :cond_3

    return-object p0

    :cond_3
    return-object v1
.end method
