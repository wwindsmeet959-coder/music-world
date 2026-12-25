.class public final LJ/V0;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:Ll/D;

.field public e:LD2/c;

.field public f:LS2/i;

.field public g:LT/h;

.field public h:Ljava/lang/Object;

.field public i:I

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:LD2/a;


# direct methods
.method public constructor <init>(LD2/a;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LJ/V0;->k:LD2/a;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, LJ/V0;

    iget-object v1, p0, LJ/V0;->k:LD2/a;

    invoke-direct {v0, v1, p2}, LJ/V0;-><init>(LD2/a;Lu2/d;)V

    iput-object p1, v0, LJ/V0;->j:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LT2/g;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LJ/V0;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LJ/V0;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LJ/V0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, Lv2/a;->d:Lv2/a;

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    move-object/from16 v1, p0

    const/4 v0, 0x0

    const/4 v2, 0x2

    const/4 v3, 0x3

    const/4 v4, 0x1

    sget-object v5, Lv2/a;->d:Lv2/a;

    iget v6, v1, LJ/V0;->i:I

    const/4 v7, 0x0

    if-eqz v6, :cond_3

    if-eq v6, v4, :cond_2

    if-eq v6, v2, :cond_1

    if-ne v6, v3, :cond_0

    iget-object v6, v1, LJ/V0;->h:Ljava/lang/Object;

    iget-object v8, v1, LJ/V0;->g:LT/h;

    iget-object v9, v1, LJ/V0;->f:LS2/i;

    iget-object v10, v1, LJ/V0;->e:LD2/c;

    iget-object v11, v1, LJ/V0;->d:Ll/D;

    iget-object v12, v1, LJ/V0;->j:Ljava/lang/Object;

    check-cast v12, LT2/g;

    :try_start_0
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move v2, v3

    move/from16 v16, v4

    move-object v4, v5

    goto/16 :goto_a

    :catchall_0
    move-exception v0

    goto/16 :goto_c

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    iget-object v6, v1, LJ/V0;->h:Ljava/lang/Object;

    iget-object v8, v1, LJ/V0;->g:LT/h;

    iget-object v9, v1, LJ/V0;->f:LS2/i;

    iget-object v10, v1, LJ/V0;->e:LD2/c;

    iget-object v11, v1, LJ/V0;->d:Ll/D;

    iget-object v12, v1, LJ/V0;->j:Ljava/lang/Object;

    check-cast v12, LT2/g;

    :try_start_1
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move-object/from16 v13, p1

    goto/16 :goto_1

    :cond_2
    iget-object v6, v1, LJ/V0;->h:Ljava/lang/Object;

    iget-object v8, v1, LJ/V0;->g:LT/h;

    iget-object v9, v1, LJ/V0;->f:LS2/i;

    iget-object v10, v1, LJ/V0;->e:LD2/c;

    iget-object v11, v1, LJ/V0;->d:Ll/D;

    iget-object v12, v1, LJ/V0;->j:Ljava/lang/Object;

    check-cast v12, LT2/g;

    :try_start_2
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :cond_3
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object v6, v1, LJ/V0;->j:Ljava/lang/Object;

    move-object v12, v6

    check-cast v12, LT2/g;

    new-instance v11, Ll/D;

    invoke-direct {v11}, Ll/D;-><init>()V

    new-instance v10, LJ/U0;

    invoke-direct {v10, v11, v0}, LJ/U0;-><init>(Ll/D;I)V

    const v6, 0x7fffffff

    const/4 v8, 0x6

    invoke-static {v6, v8, v7}, LS2/l;->a(IILS2/a;)LS2/e;

    move-result-object v9

    new-instance v6, LD0/a;

    invoke-direct {v6, v2, v9}, LD0/a;-><init>(ILjava/lang/Object;)V

    sget-object v8, LT/p;->a:LI0/h;

    sget-object v8, LT/o;->g:LT/o;

    invoke-static {v8}, LT/p;->f(LD2/c;)Ljava/lang/Object;

    sget-object v8, LT/p;->b:Ljava/lang/Object;

    monitor-enter v8

    :try_start_3
    sget-object v13, LT/p;->g:Ljava/lang/Object;

    check-cast v13, Ljava/util/List;

    invoke-static {v13, v6}, Lr2/l;->R(Ljava/util/List;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v13

    sput-object v13, LT/p;->g:Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_8

    monitor-exit v8

    new-instance v8, LT/h;

    invoke-direct {v8, v6}, LT/h;-><init>(LD2/e;)V

    :try_start_4
    invoke-static {}, LT/p;->k()LT/i;

    move-result-object v6

    invoke-virtual {v6, v10}, LT/i;->t(LD2/c;)LT/i;

    move-result-object v6

    iget-object v13, v1, LJ/V0;->k:LD2/a;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :try_start_5
    invoke-virtual {v6}, LT/i;->j()LT/i;

    move-result-object v14
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_7

    :try_start_6
    invoke-interface {v13}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v13
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    :try_start_7
    invoke-static {v14}, LT/i;->p(LT/i;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_7

    :try_start_8
    invoke-virtual {v6}, LT/i;->c()V

    iput-object v12, v1, LJ/V0;->j:Ljava/lang/Object;

    iput-object v11, v1, LJ/V0;->d:Ll/D;

    iput-object v10, v1, LJ/V0;->e:LD2/c;

    iput-object v9, v1, LJ/V0;->f:LS2/i;

    iput-object v8, v1, LJ/V0;->g:LT/h;

    iput-object v13, v1, LJ/V0;->h:Ljava/lang/Object;

    iput v4, v1, LJ/V0;->i:I

    invoke-interface {v12, v13, v1}, LT2/g;->emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v5, :cond_4

    return-object v5

    :cond_4
    move-object v6, v13

    :goto_0
    iput-object v12, v1, LJ/V0;->j:Ljava/lang/Object;

    iput-object v11, v1, LJ/V0;->d:Ll/D;

    iput-object v10, v1, LJ/V0;->e:LD2/c;

    iput-object v9, v1, LJ/V0;->f:LS2/i;

    iput-object v8, v1, LJ/V0;->g:LT/h;

    iput-object v6, v1, LJ/V0;->h:Ljava/lang/Object;

    iput v2, v1, LJ/V0;->i:I

    invoke-interface {v9, v1}, LS2/s;->a(Lw2/i;)Ljava/lang/Object;

    move-result-object v13

    if-ne v13, v5, :cond_5

    return-object v5

    :cond_5
    :goto_1
    check-cast v13, Ljava/util/Set;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    move v14, v0

    :goto_2
    if-nez v14, :cond_b

    :try_start_9
    iget-object v14, v11, Ll/D;->b:[Ljava/lang/Object;

    iget-object v15, v11, Ll/D;->a:[J

    array-length v0, v15
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    sub-int/2addr v0, v2

    if-ltz v0, :cond_9

    move-object/from16 p1, v8

    const/4 v2, 0x0

    :goto_3
    :try_start_a
    aget-wide v7, v15, v2

    move-object/from16 v17, v5

    not-long v4, v7

    const/16 v18, 0x7

    shl-long v4, v4, v18

    and-long/2addr v4, v7

    const-wide v18, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long v4, v4, v18

    cmp-long v4, v4, v18

    if-eqz v4, :cond_8

    sub-int v4, v2, v0

    not-int v4, v4

    ushr-int/lit8 v4, v4, 0x1f

    const/16 v5, 0x8

    rsub-int/lit8 v4, v4, 0x8

    const/4 v5, 0x0

    :goto_4
    if-ge v5, v4, :cond_7

    const-wide/16 v19, 0xff

    and-long v19, v7, v19

    const-wide/16 v21, 0x80

    cmp-long v19, v19, v21

    if-gez v19, :cond_6

    shl-int/lit8 v19, v2, 0x3

    add-int v19, v19, v5

    aget-object v3, v14, v19

    invoke-interface {v13, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_6

    const/16 v16, 0x1

    goto :goto_7

    :cond_6
    const/16 v3, 0x8

    shr-long/2addr v7, v3

    const/16 v16, 0x1

    add-int/lit8 v5, v5, 0x1

    const/4 v3, 0x3

    goto :goto_4

    :cond_7
    const/16 v3, 0x8

    const/16 v16, 0x1

    if-ne v4, v3, :cond_a

    goto :goto_5

    :cond_8
    const/16 v16, 0x1

    :goto_5
    if-eq v2, v0, :cond_a

    add-int/lit8 v2, v2, 0x1

    move/from16 v4, v16

    move-object/from16 v5, v17

    const/4 v3, 0x3

    goto :goto_3

    :cond_9
    move/from16 v16, v4

    move-object/from16 v17, v5

    move-object/from16 p1, v8

    :cond_a
    const/4 v14, 0x0

    goto :goto_8

    :catchall_1
    move-exception v0

    move-object/from16 p1, v8

    :goto_6
    move-object/from16 v8, p1

    goto/16 :goto_c

    :cond_b
    move/from16 v16, v4

    move-object/from16 v17, v5

    move-object/from16 p1, v8

    :goto_7
    move/from16 v14, v16

    :goto_8
    invoke-interface {v9}, LS2/s;->g()Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, LS2/k;

    if-nez v2, :cond_c

    goto :goto_9

    :cond_c
    const/4 v0, 0x0

    :goto_9
    move-object v13, v0

    check-cast v13, Ljava/util/Set;

    if-nez v13, :cond_f

    if-eqz v14, :cond_e

    invoke-virtual {v11}, Ll/D;->b()V

    invoke-static {}, LT/p;->k()LT/i;

    move-result-object v0

    invoke-virtual {v0, v10}, LT/i;->t(LD2/c;)LT/i;

    move-result-object v2

    iget-object v0, v1, LJ/V0;->k:LD2/a;
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    :try_start_b
    invoke-virtual {v2}, LT/i;->j()LT/i;

    move-result-object v3
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    :try_start_c
    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    :try_start_d
    invoke-static {v3}, LT/i;->p(LT/i;)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_5

    :try_start_e
    invoke-virtual {v2}, LT/i;->c()V

    invoke-static {v0, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_e

    iput-object v12, v1, LJ/V0;->j:Ljava/lang/Object;

    iput-object v11, v1, LJ/V0;->d:Ll/D;

    iput-object v10, v1, LJ/V0;->e:LD2/c;

    iput-object v9, v1, LJ/V0;->f:LS2/i;
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_2

    move-object/from16 v8, p1

    :try_start_f
    iput-object v8, v1, LJ/V0;->g:LT/h;

    iput-object v0, v1, LJ/V0;->h:Ljava/lang/Object;

    const/4 v2, 0x3

    iput v2, v1, LJ/V0;->i:I

    invoke-interface {v12, v0, v1}, LT2/g;->emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object v3
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_0

    move-object/from16 v4, v17

    if-ne v3, v4, :cond_d

    return-object v4

    :cond_d
    move-object v6, v0

    :goto_a
    move v3, v2

    move-object v5, v4

    move/from16 v4, v16

    const/4 v0, 0x0

    const/4 v2, 0x2

    const/4 v7, 0x0

    goto/16 :goto_0

    :catchall_2
    move-exception v0

    goto :goto_6

    :cond_e
    move-object/from16 v8, p1

    move-object/from16 v4, v17

    const/4 v2, 0x3

    goto :goto_a

    :catchall_3
    move-exception v0

    move-object/from16 v8, p1

    move-object v4, v0

    :try_start_10
    invoke-static {v3}, LT/i;->p(LT/i;)V

    throw v4
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_4

    :catchall_4
    move-exception v0

    goto :goto_b

    :catchall_5
    move-exception v0

    move-object/from16 v8, p1

    :goto_b
    :try_start_11
    invoke-virtual {v2}, LT/i;->c()V

    throw v0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_0

    :cond_f
    move-object/from16 v8, p1

    move/from16 v4, v16

    move-object/from16 v5, v17

    const/4 v0, 0x0

    const/4 v2, 0x2

    const/4 v3, 0x3

    const/4 v7, 0x0

    goto/16 :goto_2

    :catchall_6
    move-exception v0

    move-object v2, v0

    :try_start_12
    invoke-static {v14}, LT/i;->p(LT/i;)V

    throw v2
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_7

    :catchall_7
    move-exception v0

    :try_start_13
    invoke-virtual {v6}, LT/i;->c()V

    throw v0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_0

    :goto_c
    invoke-virtual {v8}, LT/h;->a()V

    throw v0

    :catchall_8
    move-exception v0

    monitor-exit v8

    throw v0
.end method
