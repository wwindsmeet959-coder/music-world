.class public abstract Lf/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Lh0/b;Ljava/lang/String;LV/q;LV/d;Ls0/j;FLc0/l;LJ/p;I)V
    .locals 17

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v0, p7

    move/from16 v8, p8

    const v1, 0x441d0e20

    invoke-virtual {v0, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v8, 0x6

    if-nez v1, :cond_1

    move-object/from16 v1, p0

    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 v4, 0x4

    goto :goto_0

    :cond_0
    const/4 v4, 0x2

    :goto_0
    or-int/2addr v4, v8

    goto :goto_1

    :cond_1
    move-object/from16 v1, p0

    move v4, v8

    :goto_1
    and-int/lit8 v5, v8, 0x30

    const/16 v6, 0x20

    if-nez v5, :cond_3

    invoke-virtual {v0, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    move v5, v6

    goto :goto_2

    :cond_2
    const/16 v5, 0x10

    :goto_2
    or-int/2addr v4, v5

    :cond_3
    and-int/lit16 v5, v8, 0x180

    if-nez v5, :cond_5

    invoke-virtual {v0, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_4

    const/16 v5, 0x100

    goto :goto_3

    :cond_4
    const/16 v5, 0x80

    :goto_3
    or-int/2addr v4, v5

    :cond_5
    or-int/lit16 v4, v4, 0xc00

    and-int/lit16 v5, v8, 0x6000

    if-nez v5, :cond_7

    move-object/from16 v5, p4

    invoke-virtual {v0, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_6

    const/16 v7, 0x4000

    goto :goto_4

    :cond_6
    const/16 v7, 0x2000

    :goto_4
    or-int/2addr v4, v7

    goto :goto_5

    :cond_7
    move-object/from16 v5, p4

    :goto_5
    const/high16 v7, 0x1b0000

    or-int/2addr v4, v7

    const v7, 0x92493

    and-int/2addr v7, v4

    const v9, 0x92492

    if-ne v7, v9, :cond_9

    invoke-virtual/range {p7 .. p7}, LJ/p;->C()Z

    move-result v7

    if-nez v7, :cond_8

    goto :goto_6

    :cond_8
    invoke-virtual/range {p7 .. p7}, LJ/p;->Q()V

    move-object/from16 v4, p3

    move/from16 v6, p5

    move-object/from16 v7, p6

    goto/16 :goto_a

    :cond_9
    :goto_6
    sget-object v7, LV/b;->h:LV/i;

    sget-object v9, LV/n;->a:LV/n;

    const/4 v10, 0x0

    const/4 v15, 0x1

    if-eqz v2, :cond_d

    const v11, 0x3e0116d7

    invoke-virtual {v0, v11}, LJ/p;->V(I)V

    and-int/lit8 v4, v4, 0x70

    if-ne v4, v6, :cond_a

    move v4, v15

    goto :goto_7

    :cond_a
    move v4, v10

    :goto_7
    invoke-virtual/range {p7 .. p7}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v4, :cond_b

    sget-object v4, LJ/l;->a:LJ/W;

    if-ne v6, v4, :cond_c

    :cond_b
    new-instance v6, LB0/k;

    const/4 v4, 0x3

    invoke-direct {v6, v2, v4}, LB0/k;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v0, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_c
    check-cast v6, LD2/c;

    invoke-static {v9, v6}, LB0/j;->a(LV/q;LD2/c;)LV/q;

    move-result-object v9

    invoke-virtual {v0, v10}, LJ/p;->q(Z)V

    goto :goto_8

    :cond_d
    const v4, 0x3e033709

    invoke-virtual {v0, v4}, LJ/p;->V(I)V

    invoke-virtual {v0, v10}, LJ/p;->q(Z)V

    :goto_8
    invoke-interface {v3, v9}, LV/q;->c(LV/q;)LV/q;

    move-result-object v4

    invoke-static {v4}, LG2/a;->o(LV/q;)LV/q;

    move-result-object v9

    const/4 v4, 0x2

    const/high16 v6, 0x3f800000    # 1.0f

    const/16 v16, 0x0

    move-object/from16 v10, p0

    move-object v11, v7

    move-object/from16 v12, p4

    move v13, v6

    move-object/from16 v14, v16

    move v6, v15

    move v15, v4

    invoke-static/range {v9 .. v15}, Landroidx/compose/ui/draw/a;->d(LV/q;Lh0/b;LV/d;Ls0/j;FLc0/l;I)LV/q;

    move-result-object v4

    sget-object v9, Lp/X;->a:Lp/X;

    iget v10, v0, LJ/p;->P:I

    invoke-static {v0, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    invoke-virtual/range {p7 .. p7}, LJ/p;->n()LJ/n0;

    move-result-object v11

    sget-object v12, Lu0/k;->c:Lu0/j;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v12, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p7 .. p7}, LJ/p;->Z()V

    iget-boolean v13, v0, LJ/p;->O:Z

    if-eqz v13, :cond_e

    invoke-virtual {v0, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_9

    :cond_e
    invoke-virtual/range {p7 .. p7}, LJ/p;->i0()V

    :goto_9
    sget-object v12, Lu0/j;->f:Lu0/h;

    invoke-static {v12, v0, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v9, Lu0/j;->e:Lu0/h;

    invoke-static {v9, v0, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v9, Lu0/j;->d:Lu0/h;

    invoke-static {v9, v0, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    iget-boolean v9, v0, LJ/p;->O:Z

    if-nez v9, :cond_f

    invoke-virtual/range {p7 .. p7}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v9, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_10

    :cond_f
    invoke-static {v10, v0, v10, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_10
    invoke-virtual {v0, v6}, LJ/p;->q(Z)V

    move-object v4, v7

    move-object/from16 v7, v16

    const/high16 v6, 0x3f800000    # 1.0f

    :goto_a
    invoke-virtual/range {p7 .. p7}, LJ/p;->u()LJ/s0;

    move-result-object v9

    if-eqz v9, :cond_11

    new-instance v10, Lp/Y;

    move-object v0, v10

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v5, p4

    move/from16 v8, p8

    invoke-direct/range {v0 .. v8}, Lp/Y;-><init>(Lh0/b;Ljava/lang/String;LV/q;LV/d;Ls0/j;FLc0/l;I)V

    iput-object v10, v9, LJ/s0;->d:LD2/e;

    :cond_11
    return-void
.end method

.method public static final b(Ljava/util/List;Lh1/k;Lw2/c;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p2, Lh1/e;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lh1/e;

    iget v1, v0, Lh1/e;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lh1/e;->g:I

    goto :goto_0

    :cond_0
    new-instance v0, Lh1/e;

    invoke-direct {v0, p2}, Lw2/c;-><init>(Lu2/d;)V

    :goto_0
    iget-object p2, v0, Lh1/e;->f:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lh1/e;->g:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Lh1/e;->e:Ljava/util/Iterator;

    iget-object p1, v0, Lh1/e;->d:Ljava/io/Serializable;

    check-cast p1, LE2/w;

    :try_start_0
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p2

    goto :goto_3

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget-object p0, v0, Lh1/e;->d:Ljava/io/Serializable;

    check-cast p0, Ljava/util/List;

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    new-instance v2, Lh1/g;

    const/4 v5, 0x0

    invoke-direct {v2, p0, p2, v5}, Lh1/g;-><init>(Ljava/util/List;Ljava/util/ArrayList;Lu2/d;)V

    iput-object p2, v0, Lh1/e;->d:Ljava/io/Serializable;

    iput v4, v0, Lh1/e;->g:I

    invoke-virtual {p1, v2, v0}, Lh1/k;->a(Lh1/g;Lw2/c;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v1, :cond_4

    goto :goto_4

    :cond_4
    move-object p0, p2

    :goto_1
    new-instance p1, LE2/w;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_5
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_7

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LD2/c;

    :try_start_1
    iput-object p1, v0, Lh1/e;->d:Ljava/io/Serializable;

    iput-object p0, v0, Lh1/e;->e:Ljava/util/Iterator;

    iput v3, v0, Lh1/e;->g:I

    invoke-interface {p2, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p2, v1, :cond_5

    goto :goto_4

    :goto_3
    iget-object v2, p1, LE2/w;->d:Ljava/lang/Object;

    if-nez v2, :cond_6

    iput-object p2, p1, LE2/w;->d:Ljava/lang/Object;

    goto :goto_2

    :cond_6
    check-cast v2, Ljava/lang/Throwable;

    invoke-static {v2, p2}, Lq2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    goto :goto_2

    :cond_7
    iget-object p0, p1, LE2/w;->d:Ljava/lang/Object;

    check-cast p0, Ljava/lang/Throwable;

    if-nez p0, :cond_8

    sget-object v1, Lq2/y;->a:Lq2/y;

    :goto_4
    return-object v1

    :cond_8
    throw p0
.end method

.method public static final c(Lo0/A;Lw2/a;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p1, Lr/Q;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lr/Q;

    iget v1, v0, Lr/Q;->f:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lr/Q;->f:I

    goto :goto_0

    :cond_0
    new-instance v0, Lr/Q;

    invoke-direct {v0, p1}, Lw2/c;-><init>(Lu2/d;)V

    :goto_0
    iget-object p1, v0, Lr/Q;->e:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lr/Q;->f:I

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Lr/Q;->d:Lo0/A;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lo0/A;->h:Lo0/C;

    iget-object p1, p1, Lo0/C;->v:Lo0/i;

    iget-object p1, p1, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v2

    move v5, v4

    :goto_1
    if-ge v5, v2, :cond_6

    invoke-interface {p1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lo0/s;

    iget-boolean v6, v6, Lo0/s;->d:Z

    if-eqz v6, :cond_5

    :goto_2
    sget-object p1, Lo0/j;->f:Lo0/j;

    iput-object p0, v0, Lr/Q;->d:Lo0/A;

    iput v3, v0, Lr/Q;->f:I

    invoke-virtual {p0, p1, v0}, Lo0/A;->c(Lo0/j;Lw2/a;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    :goto_3
    check-cast p1, Lo0/i;

    iget-object p1, p1, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v2

    move v5, v4

    :goto_4
    if-ge v5, v2, :cond_6

    invoke-interface {p1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lo0/s;

    iget-boolean v6, v6, Lo0/s;->d:Z

    if-eqz v6, :cond_4

    goto :goto_2

    :cond_4
    add-int/lit8 v5, v5, 0x1

    goto :goto_4

    :cond_5
    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    :cond_6
    sget-object p0, Lq2/y;->a:Lq2/y;

    return-object p0
.end method

.method public static final d(Lo0/C;LD2/e;Lu2/d;)Ljava/lang/Object;
    .locals 3

    invoke-interface {p2}, Lu2/d;->getContext()Lu2/i;

    move-result-object v0

    new-instance v1, Lr/S;

    const/4 v2, 0x0

    invoke-direct {v1, v0, p1, v2}, Lr/S;-><init>(Lu2/i;LD2/e;Lu2/d;)V

    invoke-virtual {p0, v1, p2}, Lo0/C;->I0(LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, Lv2/a;->d:Lv2/a;

    if-ne p0, p1, :cond_0

    return-object p0

    :cond_0
    sget-object p0, Lq2/y;->a:Lq2/y;

    return-object p0
.end method

.method public static e(Ls2/g;)Ls2/g;
    .locals 1

    iget-object v0, p0, Ls2/g;->d:Ls2/e;

    invoke-virtual {v0}, Ls2/e;->b()Ls2/e;

    iget v0, v0, Ls2/e;->l:I

    if-lez v0, :cond_0

    goto :goto_0

    :cond_0
    sget-object p0, Ls2/g;->e:Ls2/g;

    :goto_0
    return-object p0
.end method

.method public static final f(II)Z
    .locals 0

    if-ne p0, p1, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static final g(ILjava/lang/Object;Lu/i;)I
    .locals 1

    if-eqz p1, :cond_2

    invoke-virtual {p2}, Lu/i;->c()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, Lu/i;->c()I

    move-result v0

    if-ge p0, v0, :cond_1

    invoke-virtual {p2, p0}, Lu/i;->d(I)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    return p0

    :cond_1
    iget-object p2, p2, Lu/i;->d:LC/l;

    invoke-virtual {p2, p1}, LC/l;->b(Ljava/lang/Object;)I

    move-result p1

    const/4 p2, -0x1

    if-eq p1, p2, :cond_2

    return p1

    :cond_2
    :goto_0
    return p0
.end method

.method public static h(Ljava/lang/String;)Lh3/t;
    .locals 2

    const-string v0, "http/1.0"

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p0, Lh3/t;->e:Lh3/t;

    goto :goto_0

    :cond_0
    const-string v0, "http/1.1"

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object p0, Lh3/t;->f:Lh3/t;

    goto :goto_0

    :cond_1
    const-string v0, "h2_prior_knowledge"

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object p0, Lh3/t;->i:Lh3/t;

    goto :goto_0

    :cond_2
    const-string v0, "h2"

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    sget-object p0, Lh3/t;->h:Lh3/t;

    goto :goto_0

    :cond_3
    const-string v0, "spdy/3.1"

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    sget-object p0, Lh3/t;->g:Lh3/t;

    goto :goto_0

    :cond_4
    const-string v0, "quic"

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    sget-object p0, Lh3/t;->j:Lh3/t;

    :goto_0
    return-object p0

    :cond_5
    new-instance v0, Ljava/io/IOException;

    const-string v1, "Unexpected protocol: "

    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static i(Lu2/g;Lu2/h;)Lu2/g;
    .locals 1

    const-string v0, "key"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p0}, Lu2/g;->getKey()Lu2/h;

    move-result-object v0

    invoke-static {v0, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return-object p0
.end method

.method public static final j(Landroid/database/Cursor;Ljava/lang/String;)I
    .locals 7

    const-string v0, "c"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p0, p1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v0

    if-ltz v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "`"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x60

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v0

    if-ltz v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, -0x1

    :goto_0
    if-ltz v0, :cond_2

    return v0

    :cond_2
    :try_start_0
    invoke-interface {p0}, Landroid/database/Cursor;->getColumnNames()[Ljava/lang/String;

    move-result-object p0

    const-string v0, "c.columnNames"

    invoke-static {v0, p0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, ""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    array-length v2, p0

    const/4 v3, 0x0

    move v4, v3

    :goto_1
    if-ge v3, v2, :cond_4

    aget-object v5, p0, v3

    const/4 v6, 0x1

    add-int/2addr v4, v6

    if-le v4, v6, :cond_3

    const-string v6, ", "

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    :cond_3
    const/4 v6, 0x0

    invoke-static {v0, v5, v6}, LE1/b;->s(Ljava/lang/StringBuilder;Ljava/lang/Object;LD2/c;)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_4
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v0, "toString(...)"

    invoke-static {v0, p0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p0

    const-string v0, "RoomCursorUtil"

    const-string v1, "Cannot collect column names for debug purposes"

    invoke-static {v0, v1, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const-string p0, "unknown"

    :goto_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "column \'"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\' does not exist. Available columns: "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static k(Lu2/g;Lu2/h;)Lu2/i;
    .locals 1

    const-string v0, "key"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p0}, Lu2/g;->getKey()Lu2/h;

    move-result-object v0

    invoke-static {v0, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    sget-object p0, Lu2/j;->d:Lu2/j;

    :cond_0
    return-object p0
.end method

.method public static final l(LJ/p;)Lh0/b;
    .locals 52

    move-object/from16 v1, p0

    const/4 v2, 0x2

    const/4 v4, 0x0

    const/4 v5, 0x1

    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:LJ/Y0;

    invoke-virtual {v1, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    sget-object v6, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:LJ/z;

    invoke-virtual {v1, v6}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    sget-object v7, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->d:LJ/Y0;

    invoke-virtual {v1, v7}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lz0/d;

    monitor-enter v7

    :try_start_0
    iget-object v8, v7, Lz0/d;->a:Ll/s;

    const v9, 0x7f060001

    invoke-virtual {v8, v9}, Ll/s;->f(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroid/util/TypedValue;

    if-nez v8, :cond_0

    new-instance v8, Landroid/util/TypedValue;

    invoke-direct {v8}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {v6, v9, v8, v5}, Landroid/content/res/Resources;->getValue(ILandroid/util/TypedValue;Z)V

    iget-object v10, v7, Lz0/d;->a:Ll/s;

    invoke-virtual {v10, v9}, Ll/s;->d(I)I

    move-result v11

    iget-object v12, v10, Ll/s;->c:[Ljava/lang/Object;

    aget-object v13, v12, v11

    iget-object v10, v10, Ll/s;->b:[I

    aput v9, v10, v11

    aput-object v8, v12, v11
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_28

    :cond_0
    :goto_0
    monitor-exit v7

    iget-object v7, v8, Landroid/util/TypedValue;->string:Ljava/lang/CharSequence;

    if-eqz v7, :cond_3b

    const-string v10, ".xml"

    invoke-static {v10, v7}, LN2/o;->z0(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    move-result v10

    if-ne v10, v5, :cond_3b

    const v7, -0x2fdd6c65

    invoke-virtual {v1, v7}, LJ/p;->V(I)V

    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v7

    iget v8, v8, Landroid/util/TypedValue;->changingConfigurations:I

    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:LJ/Y0;

    invoke-virtual {v1, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v10, v0

    check-cast v10, Lz0/c;

    new-instance v11, Lz0/b;

    invoke-direct {v11, v7}, Lz0/b;-><init>(Landroid/content/res/Resources$Theme;)V

    iget-object v0, v10, Lz0/c;->a:Ljava/util/HashMap;

    invoke-virtual {v0, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lz0/a;

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    if-nez v0, :cond_3a

    invoke-virtual {v6, v9}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    move-result-object v9

    invoke-interface {v9}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-result v0

    :goto_2
    if-eq v0, v2, :cond_2

    if-eq v0, v5, :cond_2

    invoke-interface {v9}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-result v0

    goto :goto_2

    :cond_2
    if-ne v0, v2, :cond_39

    invoke-interface {v9}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v0

    const-string v12, "vector"

    invoke-static {v0, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_38

    invoke-static {v9}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v12

    new-instance v13, Lj0/a;

    invoke-direct {v13, v9}, Lj0/a;-><init>(Landroid/content/res/XmlResourceParser;)V

    sget-object v0, Lj0/b;->a:[I

    invoke-static {v6, v7, v12, v0}, LW0/b;->e(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v14

    invoke-virtual {v14}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v0

    invoke-virtual {v13, v0}, Lj0/a;->b(I)V

    const-string v0, "autoMirrored"

    invoke-static {v9, v0}, LW0/b;->b(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v0

    const/4 v15, 0x5

    if-nez v0, :cond_3

    move/from16 v25, v4

    goto :goto_3

    :cond_3
    invoke-virtual {v14, v15, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v0

    move/from16 v25, v0

    :goto_3
    invoke-virtual {v14}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v0

    invoke-virtual {v13, v0}, Lj0/a;->b(I)V

    const-string v0, "viewportWidth"

    const/4 v3, 0x7

    const/4 v15, 0x0

    invoke-virtual {v13, v14, v0, v3, v15}, Lj0/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v20

    const-string v0, "viewportHeight"

    const/16 v3, 0x8

    invoke-virtual {v13, v14, v0, v3, v15}, Lj0/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v21

    cmpg-float v0, v20, v15

    if-lez v0, :cond_37

    cmpg-float v0, v21, v15

    if-lez v0, :cond_36

    const/4 v3, 0x3

    invoke-virtual {v14, v3, v15}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v16

    invoke-virtual {v14}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v0

    invoke-virtual {v13, v0}, Lj0/a;->b(I)V

    invoke-virtual {v14, v2, v15}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v17

    invoke-virtual {v14}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v0

    invoke-virtual {v13, v0}, Lj0/a;->b(I)V

    invoke-virtual {v14, v5}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v0

    if-eqz v0, :cond_b

    new-instance v0, Landroid/util/TypedValue;

    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {v14, v5, v0}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    iget v0, v0, Landroid/util/TypedValue;->type:I

    if-ne v0, v2, :cond_4

    sget-wide v18, Lc0/u;->h:J

    move-wide/from16 v22, v18

    goto/16 :goto_8

    :cond_4
    const-string v0, "tint"

    invoke-static {v9, v0}, LW0/b;->b(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_9

    new-instance v0, Landroid/util/TypedValue;

    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {v14, v5, v0}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    iget v15, v0, Landroid/util/TypedValue;->type:I

    if-eq v15, v2, :cond_8

    const/16 v3, 0x1c

    if-lt v15, v3, :cond_5

    const/16 v3, 0x1f

    if-gt v15, v3, :cond_5

    iget v0, v0, Landroid/util/TypedValue;->data:I

    invoke-static {v0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v0

    goto :goto_6

    :cond_5
    invoke-virtual {v14}, Landroid/content/res/TypedArray;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v14, v5, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    sget-object v15, LW0/c;->a:Ljava/lang/ThreadLocal;

    :try_start_1
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    move-result-object v3

    invoke-static {v3}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v15

    :goto_4
    invoke-interface {v3}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-result v4

    if-eq v4, v2, :cond_6

    if-eq v4, v5, :cond_6

    goto :goto_4

    :cond_6
    if-ne v4, v2, :cond_7

    invoke-static {v0, v3, v15, v7}, LW0/c;->a(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroid/content/res/ColorStateList;

    move-result-object v0

    goto :goto_6

    :cond_7
    new-instance v0, Lorg/xmlpull/v1/XmlPullParserException;

    const-string v3, "No start tag found"

    invoke-direct {v0, v3}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    :catch_0
    move-exception v0

    const-string v3, "CSLCompat"

    const-string v4, "Failed to inflate ColorStateList."

    invoke-static {v3, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_5

    :cond_8
    new-instance v1, Ljava/lang/UnsupportedOperationException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Failed to resolve attribute at index 1: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_9
    :goto_5
    const/4 v0, 0x0

    :goto_6
    invoke-virtual {v14}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v3

    invoke-virtual {v13, v3}, Lj0/a;->b(I)V

    if-eqz v0, :cond_a

    invoke-virtual {v0}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result v0

    invoke-static {v0}, Lc0/p;->c(I)J

    move-result-wide v3

    :goto_7
    move-wide/from16 v22, v3

    goto :goto_8

    :cond_a
    sget-wide v3, Lc0/u;->h:J

    goto :goto_7

    :cond_b
    sget-wide v3, Lc0/u;->h:J

    goto :goto_7

    :goto_8
    const/4 v0, 0x6

    const/4 v3, -0x1

    invoke-virtual {v14, v0, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v4

    invoke-virtual {v14}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v15

    invoke-virtual {v13, v15}, Lj0/a;->b(I)V

    const/16 v15, 0x9

    if-eq v4, v3, :cond_c

    const/4 v3, 0x3

    if-eq v4, v3, :cond_e

    const/4 v3, 0x5

    if-eq v4, v3, :cond_c

    if-eq v4, v15, :cond_d

    packed-switch v4, :pswitch_data_0

    :cond_c
    const/16 v24, 0x5

    goto :goto_9

    :pswitch_0
    const/16 v24, 0xc

    goto :goto_9

    :pswitch_1
    const/16 v3, 0xe

    move/from16 v24, v3

    goto :goto_9

    :pswitch_2
    const/16 v24, 0xd

    goto :goto_9

    :cond_d
    move/from16 v24, v15

    goto :goto_9

    :cond_e
    const/16 v24, 0x3

    :goto_9
    invoke-virtual {v6}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v3

    iget v3, v3, Landroid/util/DisplayMetrics;->density:F

    div-float v18, v16, v3

    invoke-virtual {v6}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v3

    iget v3, v3, Landroid/util/DisplayMetrics;->density:F

    div-float v19, v17, v3

    invoke-virtual {v14}, Landroid/content/res/TypedArray;->recycle()V

    new-instance v3, Li0/e;

    const/16 v26, 0x1

    const/16 v17, 0x0

    move-object/from16 v16, v3

    invoke-direct/range {v16 .. v26}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    const/4 v4, 0x0

    :goto_a
    invoke-interface {v9}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    move-result v14

    if-eq v14, v5, :cond_f

    invoke-interface {v9}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    move-result v14

    if-ge v14, v5, :cond_10

    invoke-interface {v9}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    move-result v14

    const/4 v15, 0x3

    if-ne v14, v15, :cond_11

    :cond_f
    move-object v5, v3

    move/from16 v23, v8

    move-object/from16 v22, v10

    move-object/from16 v21, v11

    goto/16 :goto_25

    :cond_10
    const/4 v15, 0x3

    :cond_11
    iget-object v14, v13, Lj0/a;->a:Landroid/content/res/XmlResourceParser;

    invoke-interface {v14}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    move-result v0

    const-string v5, "group"

    if-eq v0, v2, :cond_16

    if-eq v0, v15, :cond_12

    move-object v5, v3

    move-object v1, v6

    move/from16 v23, v8

    move-object/from16 v24, v9

    move-object/from16 v22, v10

    move-object/from16 v21, v11

    const/16 v6, 0xd

    const/4 v14, -0x1

    const/16 v15, 0x9

    move v11, v2

    :goto_b
    const/4 v2, 0x1

    goto/16 :goto_24

    :cond_12
    invoke-interface {v14}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_15

    const/4 v5, 0x1

    add-int/2addr v4, v5

    const/4 v0, 0x0

    :goto_c
    if-ge v0, v4, :cond_14

    iget-boolean v14, v3, Li0/e;->k:Z

    if-nez v14, :cond_13

    iget-object v14, v3, Li0/e;->i:Ljava/util/ArrayList;

    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    move-result v15

    sub-int/2addr v15, v5

    invoke-virtual {v14, v15}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Li0/d;

    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    move-result v18

    add-int/lit8 v2, v18, -0x1

    invoke-virtual {v14, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Li0/d;

    iget-object v2, v2, Li0/d;->j:Ljava/util/List;

    new-instance v5, Li0/F;

    iget-object v14, v15, Li0/d;->a:Ljava/lang/String;

    move/from16 v20, v4

    iget v4, v15, Li0/d;->b:F

    iget v1, v15, Li0/d;->c:F

    move-object/from16 v21, v11

    iget v11, v15, Li0/d;->d:F

    move-object/from16 v22, v10

    iget v10, v15, Li0/d;->e:F

    move/from16 v23, v8

    iget v8, v15, Li0/d;->f:F

    move-object/from16 v24, v9

    iget v9, v15, Li0/d;->g:F

    move-object/from16 v25, v3

    iget v3, v15, Li0/d;->h:F

    move-object/from16 v26, v6

    iget-object v6, v15, Li0/d;->i:Ljava/util/List;

    iget-object v15, v15, Li0/d;->j:Ljava/util/List;

    move-object/from16 v27, v5

    move-object/from16 v28, v14

    move/from16 v29, v4

    move/from16 v30, v1

    move/from16 v31, v11

    move/from16 v32, v10

    move/from16 v33, v8

    move/from16 v34, v9

    move/from16 v35, v3

    move-object/from16 v36, v6

    move-object/from16 v37, v15

    invoke-direct/range {v27 .. v37}, Li0/F;-><init>(Ljava/lang/String;FFFFFFFLjava/util/List;Ljava/util/List;)V

    invoke-interface {v2, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const/4 v1, 0x1

    add-int/2addr v0, v1

    move v5, v1

    move/from16 v4, v20

    move-object/from16 v11, v21

    move-object/from16 v10, v22

    move/from16 v8, v23

    move-object/from16 v9, v24

    move-object/from16 v3, v25

    move-object/from16 v6, v26

    const/4 v2, 0x2

    move-object/from16 v1, p0

    goto :goto_c

    :cond_13
    const-string v0, "ImageVector.Builder is single use, create a new instance to create a new ImageVector"

    invoke-static {v0}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 v1, 0x0

    throw v1

    :cond_14
    move/from16 v23, v8

    move-object/from16 v24, v9

    move-object/from16 v22, v10

    move-object/from16 v21, v11

    move v11, v2

    move v2, v5

    move-object v1, v6

    const/4 v4, 0x0

    const/16 v6, 0xd

    const/4 v14, -0x1

    const/16 v15, 0x9

    move-object v5, v3

    goto/16 :goto_24

    :cond_15
    move/from16 v23, v8

    move-object/from16 v24, v9

    move-object/from16 v22, v10

    move-object/from16 v21, v11

    move v11, v2

    move-object v5, v3

    move-object v1, v6

    const/4 v2, 0x1

    const/16 v6, 0xd

    :goto_d
    const/4 v14, -0x1

    const/16 v15, 0x9

    goto/16 :goto_24

    :cond_16
    move-object/from16 v25, v3

    move-object/from16 v26, v6

    move/from16 v23, v8

    move-object/from16 v24, v9

    move-object/from16 v22, v10

    move-object/from16 v21, v11

    invoke-interface {v14}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_18

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    sget-object v36, Lr2/t;->d:Lr2/t;

    const-string v2, ""

    iget-object v3, v13, Lj0/a;->c:LA/G;

    const v6, -0x624e8b7e

    if-eq v1, v6, :cond_31

    const/4 v6, 0x4

    const v8, 0x346425

    const/high16 v9, 0x3f800000    # 1.0f

    if-eq v1, v8, :cond_1c

    const v3, 0x5e0f67f

    if-eq v1, v3, :cond_17

    goto :goto_e

    :cond_17
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_19

    :cond_18
    :goto_e
    move-object/from16 v5, v25

    move-object/from16 v1, v26

    :goto_f
    const/4 v2, 0x1

    const/16 v6, 0xd

    const/4 v11, 0x2

    goto :goto_d

    :cond_19
    sget-object v0, Lj0/b;->b:[I

    move-object/from16 v1, v26

    invoke-static {v1, v7, v12, v0}, LW0/b;->e(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v3

    invoke-virtual {v13, v3}, Lj0/a;->b(I)V

    const-string v3, "rotation"

    const/4 v5, 0x5

    const/4 v8, 0x0

    invoke-virtual {v13, v0, v3, v5, v8}, Lj0/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v29

    const/4 v3, 0x1

    invoke-virtual {v0, v3, v8}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v30

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v3

    invoke-virtual {v13, v3}, Lj0/a;->b(I)V

    const/4 v3, 0x2

    invoke-virtual {v0, v3, v8}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v31

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v3

    invoke-virtual {v13, v3}, Lj0/a;->b(I)V

    const-string v3, "scaleX"

    const/4 v5, 0x3

    invoke-virtual {v13, v0, v3, v5, v9}, Lj0/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v32

    const-string v3, "scaleY"

    invoke-virtual {v13, v0, v3, v6, v9}, Lj0/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v33

    const-string v3, "translateX"

    const/4 v5, 0x6

    invoke-virtual {v13, v0, v3, v5, v8}, Lj0/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v34

    const-string v3, "translateY"

    const/4 v5, 0x7

    invoke-virtual {v13, v0, v3, v5, v8}, Lj0/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v35

    const/4 v3, 0x0

    invoke-virtual {v0, v3}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v3

    invoke-virtual {v13, v3}, Lj0/a;->b(I)V

    if-nez v5, :cond_1a

    move-object/from16 v28, v2

    goto :goto_10

    :cond_1a
    move-object/from16 v28, v5

    :goto_10
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    sget v0, Li0/G;->a:I

    move-object/from16 v5, v25

    iget-boolean v0, v5, Li0/e;->k:Z

    if-nez v0, :cond_1b

    new-instance v0, Li0/d;

    const/16 v37, 0x200

    move-object/from16 v27, v0

    invoke-direct/range {v27 .. v37}, Li0/d;-><init>(Ljava/lang/String;FFFFFFFLjava/util/List;I)V

    iget-object v2, v5, Li0/e;->i:Ljava/util/ArrayList;

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_f

    :cond_1b
    const-string v0, "ImageVector.Builder is single use, create a new instance to create a new ImageVector"

    invoke-static {v0}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 v1, 0x0

    throw v1

    :cond_1c
    move-object/from16 v5, v25

    move-object/from16 v1, v26

    const-string v8, "path"

    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1d

    goto/16 :goto_f

    :cond_1d
    sget-object v0, Lj0/b;->c:[I

    invoke-static {v1, v7, v12, v0}, LW0/b;->e(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v8

    invoke-virtual {v13, v8}, Lj0/a;->b(I)V

    const-string v8, "pathData"

    invoke-static {v14, v8}, LW0/b;->b(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_30

    const/4 v8, 0x0

    invoke-virtual {v0, v8}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v8

    invoke-virtual {v13, v8}, Lj0/a;->b(I)V

    if-nez v10, :cond_1e

    move-object/from16 v38, v2

    :goto_11
    const/4 v2, 0x2

    goto :goto_12

    :cond_1e
    move-object/from16 v38, v10

    goto :goto_11

    :goto_12
    invoke-virtual {v0, v2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v2

    invoke-virtual {v13, v2}, Lj0/a;->b(I)V

    if-nez v8, :cond_1f

    sget v2, Li0/G;->a:I

    :goto_13
    move-object/from16 v39, v36

    goto :goto_14

    :cond_1f
    invoke-static {v3, v8}, LA/G;->t(LA/G;Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v36

    goto :goto_13

    :goto_14
    const-string v2, "fillColor"

    iget-object v3, v13, Lj0/a;->a:Landroid/content/res/XmlResourceParser;

    const/4 v8, 0x1

    invoke-static {v0, v3, v7, v2, v8}, LW0/b;->a(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Landroid/content/res/Resources$Theme;Ljava/lang/String;I)LN1/h;

    move-result-object v2

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v3

    invoke-virtual {v13, v3}, Lj0/a;->b(I)V

    const-string v3, "fillAlpha"

    const/16 v8, 0xc

    invoke-virtual {v13, v0, v3, v8, v9}, Lj0/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v42

    const-string v3, "strokeLineCap"

    iget-object v10, v13, Lj0/a;->a:Landroid/content/res/XmlResourceParser;

    invoke-static {v10, v3}, LW0/b;->b(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_20

    const/4 v3, -0x1

    const/16 v10, 0x8

    goto :goto_15

    :cond_20
    const/4 v3, -0x1

    const/16 v10, 0x8

    invoke-virtual {v0, v10, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v11

    move v3, v11

    :goto_15
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v11

    invoke-virtual {v13, v11}, Lj0/a;->b(I)V

    if-eqz v3, :cond_23

    const/4 v11, 0x1

    if-eq v3, v11, :cond_22

    const/4 v11, 0x2

    if-eq v3, v11, :cond_21

    :goto_16
    const/16 v46, 0x0

    goto :goto_17

    :cond_21
    move/from16 v46, v11

    goto :goto_17

    :cond_22
    const/4 v11, 0x2

    const/16 v46, 0x1

    goto :goto_17

    :cond_23
    const/4 v11, 0x2

    goto :goto_16

    :goto_17
    const-string v3, "strokeLineJoin"

    iget-object v14, v13, Lj0/a;->a:Landroid/content/res/XmlResourceParser;

    invoke-static {v14, v3}, LW0/b;->b(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_24

    const/4 v3, -0x1

    const/4 v14, -0x1

    const/16 v15, 0x9

    goto :goto_18

    :cond_24
    const/4 v14, -0x1

    const/16 v15, 0x9

    invoke-virtual {v0, v15, v14}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v3

    :goto_18
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v8

    invoke-virtual {v13, v8}, Lj0/a;->b(I)V

    if-eqz v3, :cond_26

    const/4 v8, 0x1

    if-eq v3, v8, :cond_25

    move/from16 v47, v11

    goto :goto_19

    :cond_25
    const/16 v47, 0x1

    goto :goto_19

    :cond_26
    const/16 v47, 0x0

    :goto_19
    const-string v3, "strokeMiterLimit"

    const/16 v8, 0xa

    invoke-virtual {v13, v0, v3, v8, v9}, Lj0/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v48

    const-string v3, "strokeColor"

    iget-object v8, v13, Lj0/a;->a:Landroid/content/res/XmlResourceParser;

    const/4 v10, 0x3

    invoke-static {v0, v8, v7, v3, v10}, LW0/b;->a(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Landroid/content/res/Resources$Theme;Ljava/lang/String;I)LN1/h;

    move-result-object v3

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v8

    invoke-virtual {v13, v8}, Lj0/a;->b(I)V

    const-string v8, "strokeAlpha"

    const/16 v10, 0xb

    invoke-virtual {v13, v0, v8, v10, v9}, Lj0/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v44

    const-string v8, "strokeWidth"

    invoke-virtual {v13, v0, v8, v6, v9}, Lj0/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v45

    const-string v6, "trimPathEnd"

    const/4 v8, 0x6

    invoke-virtual {v13, v0, v6, v8, v9}, Lj0/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v50

    const-string v6, "trimPathOffset"

    const/4 v9, 0x7

    const/4 v10, 0x0

    invoke-virtual {v13, v0, v6, v9, v10}, Lj0/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v51

    const-string v6, "trimPathStart"

    const/4 v8, 0x5

    invoke-virtual {v13, v0, v6, v8, v10}, Lj0/a;->a(Landroid/content/res/TypedArray;Ljava/lang/String;IF)F

    move-result v49

    const-string v6, "fillType"

    iget-object v8, v13, Lj0/a;->a:Landroid/content/res/XmlResourceParser;

    invoke-static {v8, v6}, LW0/b;->b(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v6

    if-nez v6, :cond_27

    const/16 v6, 0xd

    const/16 v16, 0x0

    goto :goto_1a

    :cond_27
    const/16 v6, 0xd

    const/4 v8, 0x0

    invoke-virtual {v0, v6, v8}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v16

    :goto_1a
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v8

    invoke-virtual {v13, v8}, Lj0/a;->b(I)V

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    iget-object v0, v2, LN1/h;->f:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Shader;

    if-eqz v0, :cond_28

    goto :goto_1b

    :cond_28
    iget v8, v2, LN1/h;->e:I

    if-eqz v8, :cond_2a

    :goto_1b
    if-eqz v0, :cond_29

    new-instance v2, Lc0/q;

    invoke-direct {v2, v0}, Lc0/q;-><init>(Landroid/graphics/Shader;)V

    move-object/from16 v41, v2

    goto :goto_1c

    :cond_29
    new-instance v0, Lc0/S;

    iget v2, v2, LN1/h;->e:I

    invoke-static {v2}, Lc0/p;->c(I)J

    move-result-wide v9

    invoke-direct {v0, v9, v10}, Lc0/S;-><init>(J)V

    move-object/from16 v41, v0

    goto :goto_1c

    :cond_2a
    const/16 v41, 0x0

    :goto_1c
    iget-object v0, v3, LN1/h;->f:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Shader;

    if-eqz v0, :cond_2b

    goto :goto_1d

    :cond_2b
    iget v2, v3, LN1/h;->e:I

    if-eqz v2, :cond_2d

    :goto_1d
    if-eqz v0, :cond_2c

    new-instance v2, Lc0/q;

    invoke-direct {v2, v0}, Lc0/q;-><init>(Landroid/graphics/Shader;)V

    move-object/from16 v43, v2

    goto :goto_1e

    :cond_2c
    new-instance v0, Lc0/S;

    iget v2, v3, LN1/h;->e:I

    invoke-static {v2}, Lc0/p;->c(I)J

    move-result-wide v2

    invoke-direct {v0, v2, v3}, Lc0/S;-><init>(J)V

    move-object/from16 v43, v0

    goto :goto_1e

    :cond_2d
    const/16 v43, 0x0

    :goto_1e
    if-nez v16, :cond_2e

    const/16 v40, 0x0

    goto :goto_1f

    :cond_2e
    const/16 v40, 0x1

    :goto_1f
    iget-boolean v0, v5, Li0/e;->k:Z

    if-nez v0, :cond_2f

    iget-object v0, v5, Li0/e;->i:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v3, 0x1

    sub-int/2addr v2, v3

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li0/d;

    iget-object v0, v0, Li0/d;->j:Ljava/util/List;

    new-instance v2, Li0/J;

    move-object/from16 v37, v2

    invoke-direct/range {v37 .. v51}, Li0/J;-><init>(Ljava/lang/String;Ljava/util/List;ILc0/p;FLc0/p;FFIIFFFF)V

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_b

    :cond_2f
    const-string v0, "ImageVector.Builder is single use, create a new instance to create a new ImageVector"

    invoke-static {v0}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 v1, 0x0

    throw v1

    :cond_30
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "No path data available"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_31
    move-object/from16 v5, v25

    move-object/from16 v1, v26

    const/16 v6, 0xd

    const/4 v11, 0x2

    const/4 v14, -0x1

    const/16 v15, 0x9

    const-string v8, "clip-path"

    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_32

    goto/16 :goto_b

    :cond_32
    sget-object v0, Lj0/b;->d:[I

    invoke-static {v1, v7, v12, v0}, LW0/b;->e(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v8

    invoke-virtual {v13, v8}, Lj0/a;->b(I)V

    const/4 v8, 0x0

    invoke-virtual {v0, v8}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v8

    invoke-virtual {v13, v8}, Lj0/a;->b(I)V

    if-nez v9, :cond_33

    move-object/from16 v38, v2

    :goto_20
    const/4 v2, 0x1

    goto :goto_21

    :cond_33
    move-object/from16 v38, v9

    goto :goto_20

    :goto_21
    invoke-virtual {v0, v2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->getChangingConfigurations()I

    move-result v2

    invoke-virtual {v13, v2}, Lj0/a;->b(I)V

    if-nez v8, :cond_34

    sget v2, Li0/G;->a:I

    :goto_22
    move-object/from16 v46, v36

    goto :goto_23

    :cond_34
    invoke-static {v3, v8}, LA/G;->t(LA/G;Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v36

    goto :goto_22

    :goto_23
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    iget-boolean v0, v5, Li0/e;->k:Z

    if-nez v0, :cond_35

    new-instance v0, Li0/d;

    const/16 v47, 0x200

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/high16 v42, 0x3f800000    # 1.0f

    const/high16 v43, 0x3f800000    # 1.0f

    const/16 v44, 0x0

    const/16 v45, 0x0

    move-object/from16 v37, v0

    invoke-direct/range {v37 .. v47}, Li0/d;-><init>(Ljava/lang/String;FFFFFFFLjava/util/List;I)V

    iget-object v2, v5, Li0/e;->i:Ljava/util/ArrayList;

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/4 v2, 0x1

    add-int/2addr v4, v2

    goto :goto_24

    :cond_35
    const-string v0, "ImageVector.Builder is single use, create a new instance to create a new ImageVector"

    invoke-static {v0}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 v1, 0x0

    throw v1

    :goto_24
    invoke-interface/range {v24 .. v24}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-object v6, v1

    move-object v3, v5

    move-object/from16 v10, v22

    move/from16 v8, v23

    move-object/from16 v9, v24

    const/4 v0, 0x6

    move-object/from16 v1, p0

    move v5, v2

    move v2, v11

    move-object/from16 v11, v21

    goto/16 :goto_a

    :goto_25
    new-instance v0, Lz0/a;

    invoke-virtual {v5}, Li0/e;->b()Li0/f;

    move-result-object v1

    move/from16 v2, v23

    invoke-direct {v0, v1, v2}, Lz0/a;-><init>(Li0/f;I)V

    move-object/from16 v1, v22

    iget-object v1, v1, Lz0/c;->a:Ljava/util/HashMap;

    new-instance v2, Ljava/lang/ref/WeakReference;

    invoke-direct {v2, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    move-object/from16 v3, v21

    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_26

    :cond_36
    new-instance v0, Lorg/xmlpull/v1/XmlPullParserException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v14}, Landroid/content/res/TypedArray;->getPositionDescription()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "<VectorGraphic> tag requires viewportHeight > 0"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_37
    new-instance v0, Lorg/xmlpull/v1/XmlPullParserException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v14}, Landroid/content/res/TypedArray;->getPositionDescription()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "<VectorGraphic> tag requires viewportWidth > 0"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_38
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_39
    new-instance v0, Lorg/xmlpull/v1/XmlPullParserException;

    const-string v1, "No start tag found"

    invoke-direct {v0, v1}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3a
    :goto_26
    iget-object v0, v0, Lz0/a;->a:Li0/f;

    move-object/from16 v2, p0

    invoke-static {v0, v2}, Li0/b;->c(Li0/f;LJ/p;)Li0/I;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v2, v1}, LJ/p;->q(Z)V

    goto :goto_27

    :cond_3b
    move-object v2, v1

    move-object v1, v6

    const v3, -0x2fdb0c43

    invoke-virtual {v2, v3}, LJ/p;->V(I)V

    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v0

    invoke-virtual {v2, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v2, v9}, LJ/p;->e(I)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-virtual {v2, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v3

    invoke-virtual/range {p0 .. p0}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_3c

    sget-object v0, LJ/l;->a:LJ/W;

    if-ne v3, v0, :cond_3d

    :cond_3c
    const/4 v3, 0x0

    :try_start_2
    invoke-virtual {v1, v9, v3}, Landroid/content/res/Resources;->getDrawable(ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable"

    invoke-static {v1, v0}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v0, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {v0}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    move-result-object v0

    new-instance v3, Lc0/g;

    invoke-direct {v3, v0}, Lc0/g;-><init>(Landroid/graphics/Bitmap;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    invoke-virtual {v2, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3d
    move-object v5, v3

    check-cast v5, Lc0/g;

    new-instance v0, Lh0/a;

    iget-object v1, v5, Lc0/g;->a:Landroid/graphics/Bitmap;

    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v1

    iget-object v3, v5, Lc0/g;->a:Landroid/graphics/Bitmap;

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v3

    invoke-static {v1, v3}, Lp3/d;->f(II)J

    move-result-wide v8

    const-wide/16 v6, 0x0

    move-object v4, v0

    invoke-direct/range {v4 .. v9}, Lh0/a;-><init>(Lc0/g;JJ)V

    const/4 v1, 0x0

    invoke-virtual {v2, v1}, LJ/p;->q(Z)V

    :goto_27
    return-object v0

    :catch_1
    move-exception v0

    new-instance v1, LB1/c;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Error attempting to load resource: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    :goto_28
    monitor-exit v7

    throw v0

    :pswitch_data_0
    .packed-switch 0xe
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static m(Ljava/lang/String;)LC/l;
    .locals 8

    const-string v0, "statusLine"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "HTTP/1."

    const/4 v1, 0x0

    invoke-static {p0, v1, v0}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v0

    sget-object v2, Lh3/t;->e:Lh3/t;

    const/4 v3, 0x4

    const/16 v4, 0x20

    const-string v5, "Unexpected status line: "

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v1, 0x9

    if-lt v0, v1, :cond_1

    const/16 v0, 0x8

    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    move-result v0

    if-ne v0, v4, :cond_1

    const/4 v0, 0x7

    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    move-result v0

    add-int/lit8 v0, v0, -0x30

    if-eqz v0, :cond_3

    const/4 v2, 0x1

    if-ne v0, v2, :cond_0

    sget-object v2, Lh3/t;->f:Lh3/t;

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/net/ProtocolException;

    invoke-virtual {v5, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    new-instance v0, Ljava/net/ProtocolException;

    invoke-virtual {v5, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    const-string v0, "ICY "

    invoke-static {p0, v1, v0}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_7

    move v1, v3

    :cond_3
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    add-int/lit8 v6, v1, 0x3

    if-lt v0, v6, :cond_6

    :try_start_0
    invoke-virtual {p0, v1, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    const-string v7, "this as java.lang.String\u2026ing(startIndex, endIndex)"

    invoke-static {v7, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v7

    if-le v7, v6, :cond_5

    invoke-virtual {p0, v6}, Ljava/lang/String;->charAt(I)C

    move-result v6

    if-ne v6, v4, :cond_4

    add-int/2addr v1, v3

    invoke-virtual {p0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    const-string v1, "this as java.lang.String).substring(startIndex)"

    invoke-static {v1, p0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    new-instance v0, Ljava/net/ProtocolException;

    invoke-virtual {v5, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_5
    const-string p0, ""

    :goto_1
    new-instance v1, LC/l;

    invoke-direct {v1, v2, v0, p0}, LC/l;-><init>(Lh3/t;ILjava/lang/String;)V

    return-object v1

    :catch_0
    new-instance v0, Ljava/net/ProtocolException;

    invoke-virtual {v5, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_6
    new-instance v0, Ljava/net/ProtocolException;

    invoke-virtual {v5, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_7
    new-instance v0, Ljava/net/ProtocolException;

    invoke-virtual {v5, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static n(Lu2/g;Lu2/i;)Lu2/i;
    .locals 1

    const-string v0, "context"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v0, Lu2/j;->d:Lu2/j;

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    sget-object v0, Lu2/b;->g:Lu2/b;

    invoke-interface {p1, p0, v0}, Lu2/i;->A(Ljava/lang/Object;LD2/e;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lu2/i;

    :goto_0
    return-object p0
.end method
