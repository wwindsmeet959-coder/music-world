.class public final LD0/a;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LD0/a;->e:I

    iput-object p2, p0, LD0/a;->f:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method

.method public constructor <init>(LD2/e;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, LD0/a;->e:I

    .line 2
    check-cast p1, LE2/m;

    iput-object p1, p0, LD0/a;->f:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    move-object/from16 v1, p0

    move-object/from16 v0, p2

    const/16 v6, 0x8

    const-wide v7, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    const/4 v9, 0x7

    const/4 v10, 0x6

    const/4 v11, 0x0

    const/4 v12, 0x2

    const/4 v13, 0x3

    const/4 v14, 0x0

    const/4 v15, 0x1

    iget v2, v1, LD0/a;->e:I

    packed-switch v2, :pswitch_data_0

    move-object/from16 v2, p1

    check-cast v2, Lo0/s;

    check-cast v0, Lb0/c;

    iget-wide v2, v0, Lb0/c;->a:J

    iget-object v0, v1, LD0/a;->f:Ljava/lang/Object;

    check-cast v0, Ly/m0;

    invoke-interface {v0, v2, v3}, Ly/m0;->e(J)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    move-object/from16 v2, p1

    check-cast v2, LJ/p;

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    and-int/2addr v0, v13

    if-ne v0, v12, :cond_1

    invoke-virtual {v2}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, LJ/p;->Q()V

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v0, v1, LD0/a;->f:Ljava/lang/Object;

    check-cast v0, Lv0/a;

    invoke-virtual {v0, v2, v14}, Lv0/a;->a(LJ/p;I)V

    :goto_1
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_1
    move-object/from16 v2, p1

    check-cast v2, Lc0/r;

    check-cast v0, Lf0/b;

    iget-object v3, v1, LD0/a;->f:Ljava/lang/Object;

    check-cast v3, Lu0/Z;

    iget-object v4, v3, Lu0/Z;->o:Lu0/D;

    invoke-virtual {v4}, Lu0/D;->E()Z

    move-result v4

    if-eqz v4, :cond_2

    iget-object v4, v3, Lu0/Z;->o:Lu0/D;

    invoke-static {v4}, Lu0/G;->a(Lu0/D;)Lu0/f0;

    move-result-object v4

    check-cast v4, Lv0/t;

    invoke-virtual {v4}, Lv0/t;->getSnapshotObserver()Lu0/h0;

    move-result-object v4

    sget-object v5, Lu0/Z;->H:Lc0/M;

    sget-object v5, Lu0/e;->h:Lu0/e;

    new-instance v6, Lh3/e;

    invoke-direct {v6, v3, v2, v0, v10}, Lh3/e;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v4, v3, v5, v6}, Lu0/h0;->a(Lu0/g0;LD2/c;LD2/a;)V

    iput-boolean v14, v3, Lu0/Z;->F:Z

    goto :goto_2

    :cond_2
    iput-boolean v15, v3, Lu0/Z;->F:Z

    :goto_2
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_2
    move-object/from16 v2, p1

    check-cast v2, LJ/p;

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    and-int/2addr v0, v13

    if-ne v0, v12, :cond_4

    invoke-virtual {v2}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_3

    :cond_3
    invoke-virtual {v2}, LJ/p;->Q()V

    goto :goto_4

    :cond_4
    :goto_3
    sget-object v0, Lt/P;->a:Lt/P;

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iget-object v4, v1, LD0/a;->f:Ljava/lang/Object;

    check-cast v4, LR/a;

    invoke-virtual {v4, v0, v2, v3}, LR/a;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_4
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_3
    move-object/from16 v2, p1

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    check-cast v0, LP0/k;

    iget-object v3, v1, LD0/a;->f:Ljava/lang/Object;

    check-cast v3, LV/g;

    invoke-virtual {v3, v14, v2, v0}, LV/g;->a(IILP0/k;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :pswitch_4
    move-object/from16 v2, p1

    check-cast v2, LJ/p;

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    and-int/2addr v0, v13

    if-ne v0, v12, :cond_6

    invoke-virtual {v2}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_5

    goto :goto_5

    :cond_5
    invoke-virtual {v2}, LJ/p;->Q()V

    goto :goto_8

    :cond_6
    :goto_5
    iget-object v0, v1, LD0/a;->f:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v3

    move v4, v14

    :goto_6
    if-ge v4, v3, :cond_a

    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LD2/e;

    iget v6, v2, LJ/p;->P:I

    sget-object v7, Lu0/k;->c:Lu0/j;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, Lu0/j;->c:Lu0/i;

    invoke-virtual {v2}, LJ/p;->Z()V

    iget-boolean v8, v2, LJ/p;->O:Z

    if-eqz v8, :cond_7

    invoke-virtual {v2, v7}, LJ/p;->m(LD2/a;)V

    goto :goto_7

    :cond_7
    invoke-virtual {v2}, LJ/p;->i0()V

    :goto_7
    sget-object v7, Lu0/j;->g:Lu0/h;

    iget-boolean v8, v2, LJ/p;->O:Z

    if-nez v8, :cond_8

    invoke-virtual {v2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v8, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_9

    :cond_8
    invoke-static {v6, v2, v6, v7}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_9
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-interface {v5, v2, v6}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v2, v15}, LJ/p;->q(Z)V

    add-int/2addr v4, v15

    goto :goto_6

    :cond_a
    :goto_8
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_5
    move-object/from16 v2, p1

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    iget-object v3, v1, LD0/a;->f:Ljava/lang/Object;

    check-cast v3, Lr/n0;

    invoke-virtual {v3}, LV/p;->w0()LQ2/w;

    move-result-object v4

    new-instance v5, Lr/l0;

    invoke-direct {v5, v3, v2, v0, v11}, Lr/l0;-><init>(Lr/n0;FFLu2/d;)V

    invoke-static {v4, v11, v11, v5, v13}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_6
    move-object/from16 v2, p1

    check-cast v2, Lo0/s;

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    invoke-virtual {v2}, Lo0/s;->a()V

    iget-object v2, v1, LD0/a;->f:Ljava/lang/Object;

    check-cast v2, LE2/t;

    iput v0, v2, LE2/t;->d:F

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_7
    move-object/from16 v2, p1

    check-cast v2, LV/q;

    check-cast v0, LV/o;

    instance-of v3, v0, LV/l;

    if-eqz v3, :cond_b

    check-cast v0, LV/l;

    iget-object v0, v0, LV/l;->c:LE2/m;

    invoke-static {v13, v0}, LE2/A;->d(ILjava/lang/Object;)V

    sget-object v3, LV/n;->a:LV/n;

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iget-object v5, v1, LD0/a;->f:Ljava/lang/Object;

    check-cast v5, LJ/p;

    invoke-interface {v0, v3, v5, v4}, LD2/f;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV/q;

    invoke-static {v5, v0}, LV/a;->c(LJ/p;LV/q;)LV/q;

    move-result-object v0

    :cond_b
    invoke-interface {v2, v0}, LV/q;->c(LV/q;)LV/q;

    move-result-object v0

    return-object v0

    :pswitch_8
    move-object/from16 v2, p1

    check-cast v2, Ljava/util/Set;

    check-cast v0, LT/i;

    :goto_9
    iget-object v0, v1, LD0/a;->f:Ljava/lang/Object;

    check-cast v0, LT/w;

    iget-object v3, v0, LT/w;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v4

    if-nez v4, :cond_c

    move-object v5, v2

    check-cast v5, Ljava/util/Collection;

    goto :goto_a

    :cond_c
    instance-of v5, v4, Ljava/util/Set;

    if-eqz v5, :cond_d

    new-array v5, v12, [Ljava/util/Set;

    aput-object v4, v5, v14

    aput-object v2, v5, v15

    invoke-static {v5}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    goto :goto_a

    :cond_d
    instance-of v5, v4, Ljava/util/List;

    if-eqz v5, :cond_11

    move-object v5, v4

    check-cast v5, Ljava/util/Collection;

    invoke-static {v2}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v6

    invoke-static {v5, v6}, Lr2/l;->Q(Ljava/util/Collection;Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object v5

    :cond_e
    :goto_a
    invoke-virtual {v3, v4, v5}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_10

    invoke-static {v0}, LT/w;->a(LT/w;)Z

    move-result v2

    if-eqz v2, :cond_f

    new-instance v2, LA/z;

    const/16 v3, 0x10

    invoke-direct {v2, v3, v0}, LA/z;-><init>(ILjava/lang/Object;)V

    iget-object v0, v0, LT/w;->a:LE2/m;

    invoke-interface {v0, v2}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_f
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :cond_10
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v6

    if-eq v6, v4, :cond_e

    goto :goto_9

    :cond_11
    const-string v0, "Unexpected notification"

    invoke-static {v0}, LJ/d;->z(Ljava/lang/String;)V

    throw v11

    :pswitch_9
    move-object/from16 v2, p1

    check-cast v2, LS/b;

    iget-object v3, v1, LD0/a;->f:Ljava/lang/Object;

    check-cast v3, LE2/m;

    invoke-interface {v3, v2, v0}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v3

    :goto_b
    if-ge v14, v3, :cond_14

    invoke-interface {v0, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    if-eqz v4, :cond_13

    iget-object v5, v2, LS/b;->e:LS/k;

    if-eqz v5, :cond_13

    invoke-interface {v5, v4}, LS/k;->a(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_12

    goto :goto_c

    :cond_12
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v2, "item can\'t be saved"

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_13
    :goto_c
    add-int/2addr v14, v15

    goto :goto_b

    :cond_14
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_15

    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    :cond_15
    return-object v11

    :pswitch_a
    move-object/from16 v2, p1

    check-cast v2, Ljava/util/Set;

    check-cast v0, LT/i;

    instance-of v0, v2, LL/f;

    if-eqz v0, :cond_19

    move-object v0, v2

    check-cast v0, LL/f;

    iget-object v0, v0, LL/f;->d:Ll/D;

    iget-object v10, v0, Ll/D;->b:[Ljava/lang/Object;

    iget-object v0, v0, Ll/D;->a:[J

    array-length v11, v0

    sub-int/2addr v11, v12

    if-ltz v11, :cond_1d

    move v12, v14

    :goto_d
    aget-wide v14, v0, v12

    not-long v3, v14

    shl-long/2addr v3, v9

    and-long/2addr v3, v14

    and-long/2addr v3, v7

    cmp-long v3, v3, v7

    if-eqz v3, :cond_18

    sub-int v3, v12, v11

    not-int v3, v3

    ushr-int/lit8 v3, v3, 0x1f

    rsub-int/lit8 v3, v3, 0x8

    const/4 v4, 0x0

    :goto_e
    if-ge v4, v3, :cond_17

    const-wide/16 v18, 0xff

    and-long v20, v14, v18

    const-wide/16 v16, 0x80

    cmp-long v5, v20, v16

    if-gez v5, :cond_16

    shl-int/lit8 v5, v12, 0x3

    add-int/2addr v5, v4

    aget-object v5, v10, v5

    instance-of v13, v5, LT/z;

    if-eqz v13, :cond_1c

    check-cast v5, LT/z;

    const/4 v13, 0x4

    invoke-virtual {v5, v13}, LT/z;->d(I)Z

    move-result v5

    if-eqz v5, :cond_16

    goto :goto_10

    :cond_16
    shr-long/2addr v14, v6

    const/4 v5, 0x1

    add-int/2addr v4, v5

    const/4 v13, 0x3

    goto :goto_e

    :cond_17
    const/4 v5, 0x1

    if-ne v3, v6, :cond_1d

    goto :goto_f

    :cond_18
    const/4 v5, 0x1

    :goto_f
    if-eq v12, v11, :cond_1d

    add-int/2addr v12, v5

    const/4 v13, 0x3

    goto :goto_d

    :cond_19
    move-object v0, v2

    check-cast v0, Ljava/lang/Iterable;

    instance-of v3, v0, Ljava/util/Collection;

    if-eqz v3, :cond_1a

    move-object v3, v0

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_1a

    goto :goto_11

    :cond_1a
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, LT/z;

    if-eqz v4, :cond_1c

    check-cast v3, LT/z;

    const/4 v4, 0x4

    invoke-virtual {v3, v4}, LT/z;->d(I)Z

    move-result v3

    if-eqz v3, :cond_1b

    :cond_1c
    :goto_10
    iget-object v0, v1, LD0/a;->f:Ljava/lang/Object;

    check-cast v0, LS2/e;

    invoke-interface {v0, v2}, LS2/t;->l(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1d
    :goto_11
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_b
    move-object/from16 v2, p1

    check-cast v2, Ljava/util/Set;

    check-cast v0, LT/i;

    iget-object v0, v1, LD0/a;->f:Ljava/lang/Object;

    check-cast v0, LJ/z0;

    iget-object v3, v0, LJ/z0;->b:Ljava/lang/Object;

    monitor-enter v3

    :try_start_0
    iget-object v4, v0, LJ/z0;->r:LT2/Q;

    invoke-virtual {v4}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LJ/t0;

    sget-object v5, LJ/t0;->h:LJ/t0;

    invoke-virtual {v4, v5}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v4

    if-ltz v4, :cond_26

    iget-object v4, v0, LJ/z0;->g:Ll/D;

    instance-of v5, v2, LL/f;

    if-eqz v5, :cond_22

    check-cast v2, LL/f;

    iget-object v2, v2, LL/f;->d:Ll/D;

    iget-object v5, v2, Ll/D;->b:[Ljava/lang/Object;

    iget-object v2, v2, Ll/D;->a:[J

    array-length v10, v2

    sub-int/2addr v10, v12

    if-ltz v10, :cond_25

    const/4 v11, 0x0

    :goto_12
    aget-wide v12, v2, v11

    not-long v14, v12

    shl-long/2addr v14, v9

    and-long/2addr v14, v12

    and-long/2addr v14, v7

    cmp-long v14, v14, v7

    if-eqz v14, :cond_21

    sub-int v14, v11, v10

    not-int v14, v14

    ushr-int/lit8 v14, v14, 0x1f

    rsub-int/lit8 v14, v14, 0x8

    const/4 v15, 0x0

    :goto_13
    if-ge v15, v14, :cond_20

    const-wide/16 v18, 0xff

    and-long v21, v12, v18

    const-wide/16 v16, 0x80

    cmp-long v21, v21, v16

    if-gez v21, :cond_1f

    const/16 v20, 0x3

    shl-int/lit8 v21, v11, 0x3

    add-int v21, v21, v15

    aget-object v7, v5, v21

    instance-of v8, v7, LT/z;

    if-eqz v8, :cond_1e

    move-object v8, v7

    check-cast v8, LT/z;

    const/4 v9, 0x1

    invoke-virtual {v8, v9}, LT/z;->d(I)Z

    move-result v8

    if-nez v8, :cond_1e

    goto :goto_14

    :catchall_0
    move-exception v0

    goto :goto_17

    :cond_1e
    invoke-virtual {v4, v7}, Ll/D;->a(Ljava/lang/Object;)Z

    goto :goto_14

    :cond_1f
    const/16 v20, 0x3

    :goto_14
    shr-long/2addr v12, v6

    const/4 v7, 0x1

    add-int/2addr v15, v7

    const-wide v7, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    const/4 v9, 0x7

    goto :goto_13

    :cond_20
    const/4 v7, 0x1

    const-wide/16 v16, 0x80

    const-wide/16 v18, 0xff

    const/16 v20, 0x3

    if-ne v14, v6, :cond_25

    goto :goto_15

    :cond_21
    const/4 v7, 0x1

    const-wide/16 v16, 0x80

    const-wide/16 v18, 0xff

    const/16 v20, 0x3

    :goto_15
    if-eq v11, v10, :cond_25

    add-int/2addr v11, v7

    const-wide v7, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    const/4 v9, 0x7

    goto :goto_12

    :cond_22
    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_16
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_25

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    instance-of v6, v5, LT/z;

    if-eqz v6, :cond_23

    move-object v6, v5

    check-cast v6, LT/z;

    const/4 v7, 0x1

    invoke-virtual {v6, v7}, LT/z;->d(I)Z

    move-result v6

    if-nez v6, :cond_24

    goto :goto_16

    :cond_23
    const/4 v7, 0x1

    :cond_24
    invoke-virtual {v4, v5}, Ll/D;->a(Ljava/lang/Object;)Z

    goto :goto_16

    :cond_25
    invoke-virtual {v0}, LJ/z0;->t()LQ2/f;

    move-result-object v11
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_26
    monitor-exit v3

    if-eqz v11, :cond_27

    sget-object v0, Lq2/y;->a:Lq2/y;

    check-cast v11, LQ2/h;

    invoke-virtual {v11, v0}, LQ2/h;->resumeWith(Ljava/lang/Object;)V

    :cond_27
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :goto_17
    monitor-exit v3

    throw v0

    :pswitch_c
    move v7, v15

    move-object/from16 v2, p1

    check-cast v2, Landroid/graphics/RectF;

    check-cast v0, Landroid/graphics/RectF;

    invoke-static {v2}, Lc0/p;->H(Landroid/graphics/RectF;)Lb0/d;

    move-result-object v2

    invoke-static {v0}, Lc0/p;->H(Landroid/graphics/RectF;)Lb0/d;

    move-result-object v0

    iget-object v3, v1, LD0/a;->f:Ljava/lang/Object;

    check-cast v3, LC/r;

    iget v3, v3, LC/r;->d:I

    packed-switch v3, :pswitch_data_1

    invoke-virtual {v2}, Lb0/d;->a()J

    move-result-wide v2

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2, v3}, Lb0/c;->d(J)F

    move-result v4

    iget v5, v0, Lb0/d;->a:F

    cmpl-float v4, v4, v5

    if-ltz v4, :cond_28

    invoke-static {v2, v3}, Lb0/c;->d(J)F

    move-result v4

    iget v5, v0, Lb0/d;->c:F

    cmpg-float v4, v4, v5

    if-gez v4, :cond_28

    invoke-static {v2, v3}, Lb0/c;->e(J)F

    move-result v4

    iget v5, v0, Lb0/d;->b:F

    cmpl-float v4, v4, v5

    if-ltz v4, :cond_28

    invoke-static {v2, v3}, Lb0/c;->e(J)F

    move-result v2

    iget v0, v0, Lb0/d;->d:F

    cmpg-float v0, v2, v0

    if-gez v0, :cond_28

    move v14, v7

    goto :goto_18

    :cond_28
    const/4 v14, 0x0

    goto :goto_18

    :pswitch_d
    invoke-virtual {v2, v0}, Lb0/d;->f(Lb0/d;)Z

    move-result v14

    :goto_18
    invoke-static {v14}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x4
        :pswitch_d
    .end packed-switch
.end method
