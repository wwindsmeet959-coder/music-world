.class public final LT2/Q;
.super LU2/b;
.source "SourceFile"

# interfaces
.implements LT2/y;
.implements LT2/f;
.implements LU2/q;


# static fields
.field public static final synthetic i:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;


# instance fields
.field private volatile synthetic _state$volatile:Ljava/lang/Object;

.field public h:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const-class v0, Ljava/lang/Object;

    const-string v1, "_state$volatile"

    const-class v2, LT2/Q;

    invoke-static {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    move-result-object v0

    sput-object v0, LT2/Q;->i:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LT2/Q;->_state$volatile:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final b()LU2/d;
    .locals 1

    new-instance v0, LT2/S;

    invoke-direct {v0}, LT2/S;-><init>()V

    return-object v0
.end method

.method public final c()[LU2/d;
    .locals 1

    const/4 v0, 0x2

    new-array v0, v0, [LT2/S;

    return-object v0
.end method

.method public final collect(LT2/g;Lu2/d;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v0, p2

    instance-of v1, v0, LT2/P;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, LT2/P;

    iget v2, v1, LT2/P;->k:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, LT2/P;->k:I

    move-object/from16 v2, p0

    goto :goto_0

    :cond_0
    new-instance v1, LT2/P;

    move-object/from16 v2, p0

    invoke-direct {v1, v2, v0}, LT2/P;-><init>(LT2/Q;Lu2/d;)V

    :goto_0
    iget-object v0, v1, LT2/P;->i:Ljava/lang/Object;

    sget-object v3, Lv2/a;->d:Lv2/a;

    iget v4, v1, LT2/P;->k:I

    const/4 v6, 0x3

    const/4 v7, 0x2

    const/4 v8, 0x1

    if-eqz v4, :cond_4

    if-eq v4, v8, :cond_3

    if-eq v4, v7, :cond_2

    if-ne v4, v6, :cond_1

    iget-object v4, v1, LT2/P;->h:Ljava/lang/Object;

    iget-object v9, v1, LT2/P;->g:LQ2/X;

    iget-object v10, v1, LT2/P;->f:LT2/S;

    iget-object v11, v1, LT2/P;->e:LT2/g;

    iget-object v12, v1, LT2/P;->d:LT2/Q;

    :try_start_0
    invoke-static {v0}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v0, v4

    goto :goto_2

    :catchall_0
    move-exception v0

    goto/16 :goto_7

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v4, v1, LT2/P;->h:Ljava/lang/Object;

    iget-object v9, v1, LT2/P;->g:LQ2/X;

    iget-object v10, v1, LT2/P;->f:LT2/S;

    iget-object v11, v1, LT2/P;->e:LT2/g;

    iget-object v12, v1, LT2/P;->d:LT2/Q;

    :try_start_1
    invoke-static {v0}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_5

    :cond_3
    iget-object v10, v1, LT2/P;->f:LT2/S;

    iget-object v4, v1, LT2/P;->e:LT2/g;

    iget-object v12, v1, LT2/P;->d:LT2/Q;

    :try_start_2
    invoke-static {v0}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_1

    :cond_4
    invoke-static {v0}, Lq2/a;->e(Ljava/lang/Object;)V

    invoke-virtual/range {p0 .. p0}, LU2/b;->a()LU2/d;

    move-result-object v0

    check-cast v0, LT2/S;

    move-object/from16 v4, p1

    move-object v10, v0

    move-object v12, v2

    :goto_1
    :try_start_3
    invoke-interface {v1}, Lu2/d;->getContext()Lu2/i;

    move-result-object v0

    sget-object v9, LQ2/t;->e:LQ2/t;

    invoke-interface {v0, v9}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v0

    check-cast v0, LQ2/X;

    move-object v9, v0

    move-object v11, v4

    const/4 v0, 0x0

    :cond_5
    :goto_2
    sget-object v4, LT2/Q;->i:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v4, v12}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-eqz v9, :cond_7

    invoke-interface {v9}, LQ2/X;->isActive()Z

    move-result v13

    if-eqz v13, :cond_6

    goto :goto_3

    :cond_6
    invoke-interface {v9}, LQ2/X;->C()Ljava/util/concurrent/CancellationException;

    move-result-object v0

    throw v0

    :cond_7
    :goto_3
    if-eqz v0, :cond_8

    invoke-virtual {v0, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_b

    :cond_8
    sget-object v0, LU2/c;->b:LV2/u;

    if-ne v4, v0, :cond_9

    const/4 v0, 0x0

    goto :goto_4

    :cond_9
    move-object v0, v4

    :goto_4
    iput-object v12, v1, LT2/P;->d:LT2/Q;

    iput-object v11, v1, LT2/P;->e:LT2/g;

    iput-object v10, v1, LT2/P;->f:LT2/S;

    iput-object v9, v1, LT2/P;->g:LQ2/X;

    iput-object v4, v1, LT2/P;->h:Ljava/lang/Object;

    iput v7, v1, LT2/P;->k:I

    invoke-interface {v11, v0, v1}, LT2/g;->emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_a

    return-object v3

    :cond_a
    :goto_5
    move-object v0, v4

    :cond_b
    iget-object v4, v10, LT2/S;->a:Ljava/util/concurrent/atomic/AtomicReference;

    sget-object v13, LT2/F;->b:LV2/u;

    invoke-virtual {v4, v13}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4}, LE2/l;->b(Ljava/lang/Object;)V

    sget-object v14, LT2/F;->c:LV2/u;

    if-ne v4, v14, :cond_c

    goto :goto_2

    :cond_c
    iput-object v12, v1, LT2/P;->d:LT2/Q;

    iput-object v11, v1, LT2/P;->e:LT2/g;

    iput-object v10, v1, LT2/P;->f:LT2/S;

    iput-object v9, v1, LT2/P;->g:LQ2/X;

    iput-object v0, v1, LT2/P;->h:Ljava/lang/Object;

    iput v6, v1, LT2/P;->k:I

    new-instance v4, LQ2/h;

    invoke-static {v1}, Ld1/S;->m(Lu2/d;)Lu2/d;

    move-result-object v14

    invoke-direct {v4, v8, v14}, LQ2/h;-><init>(ILu2/d;)V

    invoke-virtual {v4}, LQ2/h;->r()V

    iget-object v14, v10, LT2/S;->a:Ljava/util/concurrent/atomic/AtomicReference;

    :cond_d
    invoke-virtual {v14, v13, v4}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v15

    sget-object v5, Lq2/y;->a:Lq2/y;

    if-eqz v15, :cond_e

    goto :goto_6

    :cond_e
    invoke-virtual {v14}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v15

    if-eq v15, v13, :cond_d

    invoke-virtual {v4, v5}, LQ2/h;->resumeWith(Ljava/lang/Object;)V

    :goto_6
    invoke-virtual {v4}, LQ2/h;->q()Ljava/lang/Object;

    move-result-object v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-ne v4, v3, :cond_f

    move-object v5, v4

    :cond_f
    if-ne v5, v3, :cond_5

    return-object v3

    :goto_7
    invoke-virtual {v12, v10}, LU2/b;->d(LU2/d;)V

    throw v0
.end method

.method public final e(Lu2/i;ILS2/a;)LT2/f;
    .locals 1

    if-ltz p2, :cond_0

    const/4 v0, 0x2

    if-ge p2, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, -0x2

    if-ne p2, v0, :cond_1

    :goto_0
    sget-object v0, LS2/a;->e:LS2/a;

    if-ne p3, v0, :cond_1

    move-object p1, p0

    goto :goto_1

    :cond_1
    invoke-static {p0, p1, p2, p3}, LT2/F;->k(LT2/B;Lu2/i;ILS2/a;)LT2/f;

    move-result-object p1

    :goto_1
    return-object p1
.end method

.method public final emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;
    .locals 0

    if-nez p1, :cond_0

    sget-object p1, LU2/c;->b:LV2/u;

    :cond_0
    const/4 p2, 0x0

    invoke-virtual {p0, p2, p1}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method

.method public final g()V
    .locals 2

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "MutableStateFlow.resetReplayCache is not supported"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 2

    sget-object v0, LU2/c;->b:LV2/u;

    sget-object v1, LT2/Q;->i:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v1, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_0

    const/4 v1, 0x0

    :cond_0
    return-object v1
.end method

.method public final h(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1

    sget-object v0, LU2/c;->b:LV2/u;

    if-nez p1, :cond_0

    move-object p1, v0

    :cond_0
    if-nez p2, :cond_1

    move-object p2, v0

    :cond_1
    invoke-virtual {p0, p1, p2}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final i(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 9

    monitor-enter p0

    :try_start_0
    sget-object v0, LT2/Q;->i:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz p1, :cond_0

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez p1, :cond_0

    monitor-exit p0

    return v2

    :catchall_0
    move-exception p1

    goto/16 :goto_5

    :cond_0
    :try_start_1
    invoke-static {v1, p2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const/4 v1, 0x1

    if-eqz p1, :cond_1

    monitor-exit p0

    return v1

    :cond_1
    :try_start_2
    invoke-virtual {v0, p0, p2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    iget p1, p0, LT2/Q;->h:I

    and-int/lit8 p2, p1, 0x1

    if-nez p2, :cond_b

    add-int/2addr p1, v1

    iput p1, p0, LT2/Q;->h:I

    iget-object p2, p0, LU2/b;->d:[LU2/d;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    :goto_0
    check-cast p2, [LT2/S;

    if-eqz p2, :cond_9

    array-length v0, p2

    move v3, v2

    :goto_1
    if-ge v3, v0, :cond_9

    aget-object v4, p2, v3

    if-eqz v4, :cond_8

    iget-object v4, v4, LT2/S;->a:Ljava/util/concurrent/atomic/AtomicReference;

    :goto_2
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_2

    goto :goto_3

    :cond_2
    sget-object v6, LT2/F;->c:LV2/u;

    if-ne v5, v6, :cond_3

    goto :goto_3

    :cond_3
    sget-object v7, LT2/F;->b:LV2/u;

    if-ne v5, v7, :cond_6

    :cond_4
    invoke-virtual {v4, v5, v6}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v7

    if-eq v7, v5, :cond_4

    goto :goto_2

    :cond_6
    invoke-virtual {v4, v5, v7}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7

    check-cast v5, LQ2/h;

    sget-object v4, Lq2/y;->a:Lq2/y;

    invoke-virtual {v5, v4}, LQ2/h;->resumeWith(Ljava/lang/Object;)V

    goto :goto_3

    :cond_7
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v6

    if-eq v6, v5, :cond_6

    goto :goto_2

    :cond_8
    :goto_3
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_9
    monitor-enter p0

    :try_start_3
    iget p2, p0, LT2/Q;->h:I

    if-ne p2, p1, :cond_a

    add-int/2addr p1, v1

    iput p1, p0, LT2/Q;->h:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    monitor-exit p0

    return v1

    :catchall_1
    move-exception p1

    goto :goto_4

    :cond_a
    :try_start_4
    iget-object p1, p0, LU2/b;->d:[LU2/d;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    monitor-exit p0

    move v8, p2

    move-object p2, p1

    move p1, v8

    goto :goto_0

    :goto_4
    monitor-exit p0

    throw p1

    :cond_b
    add-int/lit8 p1, p1, 0x2

    :try_start_5
    iput p1, p0, LT2/Q;->h:I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    monitor-exit p0

    return v1

    :goto_5
    monitor-exit p0

    throw p1
.end method

.method public final j(Ljava/lang/Object;)Z
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0, p1}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    const/4 p1, 0x1

    return p1
.end method
