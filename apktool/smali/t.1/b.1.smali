.class public abstract Lt/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lt/g0;

.field public static final b:Lt/g0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lt/g0;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lt/g0;-><init>(I)V

    sput-object v0, Lt/b;->a:Lt/g0;

    new-instance v0, Lt/g0;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Lt/g0;-><init>(I)V

    sput-object v0, Lt/b;->b:Lt/g0;

    return-void
.end method

.method public static final a(LV/q;LV/d;ZLR/a;LJ/p;I)V
    .locals 10

    const v0, 0x6a3450fd

    invoke-virtual {p4, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p5, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p4, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p5

    goto :goto_1

    :cond_1
    move v0, p5

    :goto_1
    or-int/lit16 v0, v0, 0x1b0

    and-int/lit16 v1, p5, 0xc00

    const/16 v2, 0x800

    if-nez v1, :cond_3

    invoke-virtual {p4, p3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    move v1, v2

    goto :goto_2

    :cond_2
    const/16 v1, 0x400

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, v0, 0x493

    const/16 v3, 0x492

    if-ne v1, v3, :cond_5

    invoke-virtual {p4}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_4

    :cond_4
    invoke-virtual {p4}, LJ/p;->Q()V

    :goto_3
    move-object v6, p1

    move v7, p2

    goto :goto_6

    :cond_5
    :goto_4
    sget-object p1, LV/b;->d:LV/i;

    const/4 p2, 0x0

    invoke-static {p1, p2}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v1

    and-int/lit16 v3, v0, 0x1c00

    if-ne v3, v2, :cond_6

    const/4 v2, 0x1

    goto :goto_5

    :cond_6
    move v2, p2

    :goto_5
    invoke-virtual {p4, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    invoke-virtual {p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_7

    sget-object v2, LJ/l;->a:LJ/W;

    if-ne v3, v2, :cond_8

    :cond_7
    new-instance v3, LG/o;

    const/4 v2, 0x5

    invoke-direct {v3, v1, p3, v2}, LG/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p4, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_8
    check-cast v3, LD2/e;

    and-int/lit8 v0, v0, 0xe

    invoke-static {p0, v3, p4, v0}, Ls0/W;->b(LV/q;LD2/e;LJ/p;I)V

    goto :goto_3

    :goto_6
    invoke-virtual {p4}, LJ/p;->u()LJ/s0;

    move-result-object p1

    if-eqz p1, :cond_9

    new-instance p2, Lt/s;

    move-object v4, p2

    move-object v5, p0

    move-object v8, p3

    move v9, p5

    invoke-direct/range {v4 .. v9}, Lt/s;-><init>(LV/q;LV/d;ZLR/a;I)V

    iput-object p2, p1, LJ/s0;->d:LD2/e;

    :cond_9
    return-void
.end method

.method public static final b(LJ/p;LV/q;)V
    .locals 5

    sget-object v0, Lt/m;->c:Lt/m;

    iget v1, p0, LJ/p;->P:I

    invoke-static {p0, p1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object p1

    invoke-virtual {p0}, LJ/p;->n()LJ/n0;

    move-result-object v2

    sget-object v3, Lu0/k;->c:Lu0/j;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, Lu0/j;->b:Lu0/i;

    iget-object v4, p0, LJ/p;->a:LI0/h;

    invoke-virtual {p0}, LJ/p;->Z()V

    iget-boolean v4, p0, LJ/p;->O:Z

    if-eqz v4, :cond_0

    invoke-virtual {p0, v3}, LJ/p;->m(LD2/a;)V

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, LJ/p;->i0()V

    :goto_0
    sget-object v3, Lu0/j;->f:Lu0/h;

    invoke-static {v3, p0, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lu0/j;->e:Lu0/h;

    invoke-static {v0, p0, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lu0/j;->d:Lu0/h;

    invoke-static {v0, p0, p1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object p1, Lu0/j;->g:Lu0/h;

    iget-boolean v0, p0, LJ/p;->O:Z

    if-nez v0, :cond_1

    invoke-virtual {p0}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v0, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    :cond_1
    invoke-static {v1, p0, v1, p1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_2
    const/4 p1, 0x1

    invoke-virtual {p0, p1}, LJ/p;->q(Z)V

    return-void
.end method

.method public static d(IJ)J
    .locals 4

    const/4 v0, 0x1

    if-ne p0, v0, :cond_0

    invoke-static {p1, p2}, LP0/a;->j(J)I

    move-result v1

    goto :goto_0

    :cond_0
    invoke-static {p1, p2}, LP0/a;->i(J)I

    move-result v1

    :goto_0
    if-ne p0, v0, :cond_1

    invoke-static {p1, p2}, LP0/a;->h(J)I

    move-result v2

    goto :goto_1

    :cond_1
    invoke-static {p1, p2}, LP0/a;->g(J)I

    move-result v2

    :goto_1
    if-ne p0, v0, :cond_2

    invoke-static {p1, p2}, LP0/a;->i(J)I

    move-result v3

    goto :goto_2

    :cond_2
    invoke-static {p1, p2}, LP0/a;->j(J)I

    move-result v3

    :goto_2
    if-ne p0, v0, :cond_3

    invoke-static {p1, p2}, LP0/a;->g(J)I

    move-result p0

    goto :goto_3

    :cond_3
    invoke-static {p1, p2}, LP0/a;->h(J)I

    move-result p0

    :goto_3
    invoke-static {v1, v2, v3, p0}, Lp3/l;->d(IIII)J

    move-result-wide p0

    return-wide p0
.end method

.method public static e(IJ)J
    .locals 2

    invoke-static {p1, p2}, LP0/a;->h(J)I

    move-result v0

    and-int/lit8 p0, p0, 0x4

    const/4 v1, 0x0

    if-eqz p0, :cond_0

    invoke-static {p1, p2}, LP0/a;->i(J)I

    move-result p0

    goto :goto_0

    :cond_0
    move p0, v1

    :goto_0
    invoke-static {p1, p2}, LP0/a;->g(J)I

    move-result p1

    invoke-static {v1, v0, p0, p1}, Lp3/l;->d(IIII)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final f(Ls0/G;)Lt/c0;
    .locals 1

    invoke-interface {p0}, Ls0/G;->j()Ljava/lang/Object;

    move-result-object p0

    instance-of v0, p0, Lt/c0;

    if-eqz v0, :cond_0

    check-cast p0, Lt/c0;

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return-object p0
.end method

.method public static final g(Lt/c0;)F
    .locals 0

    if-eqz p0, :cond_0

    iget p0, p0, Lt/c0;->a:F

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static final h(LV/q;)LV/q;
    .locals 3

    new-instance v0, Lt/M;

    const/4 v1, 0x3

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Lt/M;-><init>(II)V

    invoke-static {p0, v0}, LV/a;->b(LV/q;LD2/f;)LV/q;

    move-result-object p0

    return-object p0
.end method

.method public static final i(Lt/b0;IIIIILs0/J;Ljava/util/List;[Ls0/Q;II[II)Ls0/I;
    .locals 42

    move-object/from16 v0, p0

    move/from16 v1, p1

    move/from16 v2, p3

    move/from16 v3, p4

    move/from16 v4, p5

    move-object/from16 v5, p7

    move/from16 v10, p10

    int-to-long v6, v4

    sub-int v8, v10, p9

    new-array v9, v8, [I

    move/from16 v13, p9

    const/4 v12, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    :goto_0
    if-ge v13, v10, :cond_5

    invoke-interface {v5, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v19

    move-object/from16 v11, v19

    check-cast v11, Ls0/G;

    invoke-static {v11}, Lt/b;->f(Ls0/G;)Lt/c0;

    move-result-object v19

    invoke-static/range {v19 .. v19}, Lt/b;->g(Lt/c0;)F

    move-result v19

    const/16 v18, 0x0

    cmpl-float v20, v19, v18

    if-lez v20, :cond_0

    add-float v12, v12, v19

    add-int/lit8 v14, v14, 0x1

    move-wide/from16 v21, v6

    move/from16 v20, v8

    goto :goto_5

    :cond_0
    sub-int v16, v2, v15

    aget-object v19, p8, v13

    if-nez v19, :cond_3

    move/from16 v20, v8

    const v8, 0x7fffffff

    if-ne v2, v8, :cond_1

    move-wide/from16 v21, v6

    const/4 v1, 0x0

    const v8, 0x7fffffff

    goto :goto_2

    :cond_1
    if-gez v16, :cond_2

    const/4 v8, 0x0

    goto :goto_1

    :cond_2
    move/from16 v8, v16

    :goto_1
    move-wide/from16 v21, v6

    const/4 v1, 0x0

    :goto_2
    invoke-interface {v0, v1, v1, v8, v3}, Lt/b0;->c(ZIII)J

    move-result-wide v5

    invoke-interface {v11, v5, v6}, Ls0/G;->c(J)Ls0/Q;

    move-result-object v19

    :goto_3
    move-object/from16 v1, v19

    goto :goto_4

    :cond_3
    move-wide/from16 v21, v6

    move/from16 v20, v8

    goto :goto_3

    :goto_4
    invoke-interface {v0, v1}, Lt/b0;->i(Ls0/Q;)I

    move-result v5

    invoke-interface {v0, v1}, Lt/b0;->d(Ls0/Q;)I

    move-result v6

    sub-int v7, v13, p9

    aput v5, v9, v7

    sub-int v7, v16, v5

    if-gez v7, :cond_4

    const/4 v7, 0x0

    :cond_4
    invoke-static {v4, v7}, Ljava/lang/Math;->min(II)I

    move-result v16

    add-int v5, v5, v16

    add-int/2addr v15, v5

    move/from16 v5, v17

    invoke-static {v5, v6}, Ljava/lang/Math;->max(II)I

    move-result v5

    aput-object v1, p8, v13

    move/from16 v17, v5

    :goto_5
    add-int/lit8 v13, v13, 0x1

    move/from16 v1, p1

    move-object/from16 v5, p7

    move/from16 v8, v20

    move-wide/from16 v6, v21

    goto :goto_0

    :cond_5
    move-wide/from16 v21, v6

    move/from16 v20, v8

    move/from16 v5, v17

    if-nez v14, :cond_6

    sub-int v15, v15, v16

    move/from16 v7, p1

    move-object/from16 v16, v9

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v9, v0

    goto/16 :goto_e

    :cond_6
    const v1, 0x7fffffff

    if-eq v2, v1, :cond_7

    move v1, v2

    goto :goto_6

    :cond_7
    move/from16 v1, p1

    :goto_6
    add-int/lit8 v4, v14, -0x1

    int-to-long v6, v4

    mul-long v6, v6, v21

    sub-int v4, v1, v15

    move v8, v5

    int-to-long v4, v4

    sub-long/2addr v4, v6

    const-wide/16 v23, 0x0

    cmp-long v11, v4, v23

    if-gez v11, :cond_8

    move-wide/from16 v4, v23

    :cond_8
    long-to-float v11, v4

    div-float/2addr v11, v12

    move/from16 v13, p9

    move-wide/from16 v23, v4

    move/from16 p5, v8

    :goto_7
    const-string v8, "weightedSize "

    move-object/from16 v16, v9

    const-string v9, "weightUnitSpace "

    const-string v3, "totalWeight "

    move-object/from16 v17, v8

    const-string v8, "remainingToTarget "

    move-object/from16 v19, v9

    const-string v9, "arrangementSpacingTotal "

    move/from16 v25, v12

    const-string v12, "fixedSpace "

    move-object/from16 v26, v3

    const-string v3, "weightChildrenCount "

    move-wide/from16 v27, v4

    const-string v4, "arrangementSpacingPx "

    const-string v5, "targetSpace "

    move-object/from16 v29, v8

    const-string v8, "mainAxisMin "

    if-ge v13, v10, :cond_9

    move-object/from16 v0, p7

    invoke-interface {v0, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v30

    check-cast v30, Ls0/G;

    invoke-static/range {v30 .. v30}, Lt/b;->f(Ls0/G;)Lt/c0;

    move-result-object v30

    invoke-static/range {v30 .. v30}, Lt/b;->g(Lt/c0;)F

    move-result v10

    move-wide/from16 v30, v6

    mul-float v6, v11, v10

    :try_start_0
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    move-result v3
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    int-to-long v3, v3

    sub-long v23, v23, v3

    add-int/lit8 v13, v13, 0x1

    move-object/from16 v0, p0

    move/from16 v3, p4

    move/from16 v10, p10

    move-object/from16 v9, v16

    move/from16 v12, v25

    move-wide/from16 v4, v27

    move-wide/from16 v6, v30

    goto :goto_7

    :catch_0
    move-exception v0

    move-object v7, v0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v13, Ljava/lang/StringBuilder;

    move-object/from16 v16, v7

    const-string v7, "This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/297974033 mainAxisMax "

    invoke-direct {v13, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v13, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v7, p1

    invoke-virtual {v13, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-wide/from16 v1, v21

    invoke-virtual {v13, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-wide/from16 v1, v30

    invoke-virtual {v13, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-object/from16 v1, v29

    invoke-virtual {v13, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-wide/from16 v1, v27

    invoke-virtual {v13, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-object/from16 v1, v26

    invoke-virtual {v13, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v25

    invoke-virtual {v13, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-object/from16 v1, v19

    invoke-virtual {v13, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, "itemWeight "

    invoke-virtual {v13, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-object/from16 v10, v17

    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v6}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    move-object/from16 v1, v16

    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    move-result-object v0

    throw v0

    :cond_9
    move-object/from16 v0, p7

    move-wide/from16 v32, v6

    move-wide/from16 v34, v27

    move/from16 v7, p1

    move-object/from16 v40, v19

    move-object/from16 v19, v9

    move-wide/from16 v9, v21

    move-object/from16 v21, v26

    move-object/from16 v22, v40

    move/from16 v6, p5

    move-object/from16 p5, v12

    move/from16 v26, v15

    const/4 v13, 0x0

    move/from16 v12, p9

    move/from16 v15, p10

    :goto_8
    if-ge v12, v15, :cond_f

    aget-object v27, p8, v12

    if-nez v27, :cond_e

    invoke-interface {v0, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v27

    move-object/from16 v0, v27

    check-cast v0, Ls0/G;

    invoke-static {v0}, Lt/b;->f(Ls0/G;)Lt/c0;

    move-result-object v15

    move/from16 v27, v14

    invoke-static {v15}, Lt/b;->g(Lt/c0;)F

    move-result v14

    const/16 v18, 0x0

    cmpl-float v28, v14, v18

    if-lez v28, :cond_d

    move-object/from16 v28, v3

    invoke-static/range {v23 .. v24}, Ljava/lang/Long;->signum(J)I

    move-result v3

    move-wide/from16 v30, v9

    int-to-long v9, v3

    sub-long v23, v23, v9

    mul-float v9, v11, v14

    invoke-static {v9}, Ljava/lang/Math;->round(F)I

    move-result v10

    add-int/2addr v10, v3

    move/from16 v36, v3

    const/4 v3, 0x0

    invoke-static {v3, v10}, Ljava/lang/Math;->max(II)I

    move-result v10

    const/4 v3, 0x1

    if-eqz v15, :cond_a

    :try_start_1
    iget-boolean v15, v15, Lt/c0;->b:Z
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_9

    :catch_1
    move-exception v0

    move/from16 v38, v11

    move/from16 v37, v14

    move-object/from16 v39, v21

    move/from16 v21, v9

    goto/16 :goto_c

    :cond_a
    move v15, v3

    :goto_9
    if-eqz v15, :cond_b

    const v15, 0x7fffffff

    if-eq v10, v15, :cond_c

    move v15, v10

    move/from16 v38, v11

    move/from16 v37, v14

    move-object/from16 v39, v21

    :goto_a
    move/from16 v14, p4

    move/from16 v21, v9

    move-object/from16 v9, p0

    goto :goto_b

    :cond_b
    const v15, 0x7fffffff

    :cond_c
    move/from16 v38, v11

    move/from16 v37, v14

    move-object/from16 v39, v21

    const/4 v15, 0x0

    goto :goto_a

    :goto_b
    :try_start_2
    invoke-interface {v9, v3, v15, v10, v14}, Lt/b0;->c(ZIII)J

    move-result-wide v10
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_2

    invoke-interface {v0, v10, v11}, Ls0/G;->c(J)Ls0/Q;

    move-result-object v0

    invoke-interface {v9, v0}, Lt/b0;->i(Ls0/Q;)I

    move-result v3

    invoke-interface {v9, v0}, Lt/b0;->d(Ls0/Q;)I

    move-result v10

    sub-int v11, v12, p9

    aput v3, v16, v11

    add-int/2addr v13, v3

    invoke-static {v6, v10}, Ljava/lang/Math;->max(II)I

    move-result v3

    aput-object v0, p8, v12

    move v6, v3

    move/from16 v10, v25

    move/from16 v3, v26

    move/from16 v15, v27

    move-object/from16 v11, v28

    move-wide/from16 v25, v32

    move-wide/from16 v27, v34

    move-object/from16 v33, p5

    move-object/from16 v32, v19

    move-object/from16 v19, v17

    move/from16 v17, v38

    move-object/from16 v40, v29

    move-object/from16 v29, v22

    move-wide/from16 v21, v30

    move-object/from16 v30, v39

    move-object/from16 v31, v40

    goto/16 :goto_d

    :catch_2
    move-exception v0

    :goto_c
    new-instance v3, Ljava/lang/IllegalArgumentException;

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v9, "This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax "

    invoke-direct {v6, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-wide/from16 v1, v30

    invoke-virtual {v6, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-object/from16 v11, v28

    invoke-virtual {v6, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v15, v27

    invoke-virtual {v6, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-object/from16 v1, p5

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v26

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-object/from16 v1, v19

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-wide/from16 v1, v32

    invoke-virtual {v6, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-object/from16 v1, v29

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-wide/from16 v1, v34

    invoke-virtual {v6, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-object/from16 v1, v39

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v25

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-object/from16 v1, v22

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v38

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, "weight "

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v37

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-object/from16 v1, v17

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v11, v21

    invoke-virtual {v6, v11}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, "crossAxisDesiredSize nullremainderUnit "

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v36

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "childMainAxisSize "

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v3, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    move-result-object v0

    throw v0

    :cond_d
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "All weights <= 0 should have placeables"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_e
    move v15, v14

    move-object/from16 v30, v21

    move-object/from16 v31, v29

    move-wide/from16 v27, v34

    const/16 v18, 0x0

    move/from16 v14, p4

    move-object/from16 v29, v22

    move-wide/from16 v21, v9

    move/from16 v10, v25

    move-object/from16 v9, p0

    move-wide/from16 v40, v32

    move-object/from16 v33, p5

    move-object/from16 v32, v19

    move-object/from16 v19, v17

    move/from16 v17, v11

    move-object v11, v3

    move/from16 v3, v26

    move-wide/from16 v25, v40

    :goto_d
    add-int/lit8 v12, v12, 0x1

    move-object/from16 v0, p7

    move v14, v15

    move-wide/from16 v34, v27

    move-object/from16 p5, v33

    move/from16 v15, p10

    move-wide/from16 v40, v25

    move/from16 v26, v3

    move/from16 v25, v10

    move-object v3, v11

    move/from16 v11, v17

    move-object/from16 v17, v19

    move-wide/from16 v9, v21

    move-object/from16 v22, v29

    move-object/from16 v21, v30

    move-object/from16 v29, v31

    move-object/from16 v19, v32

    move-wide/from16 v32, v40

    goto/16 :goto_8

    :cond_f
    move-object/from16 v9, p0

    move/from16 v3, v26

    move-wide/from16 v25, v32

    int-to-long v0, v13

    add-long v0, v0, v25

    long-to-int v0, v0

    sub-int v1, v2, v3

    const/4 v2, 0x0

    invoke-static {v0, v2, v1}, LE1/b;->C(III)I

    move-result v1

    move v15, v3

    move v5, v6

    :goto_e
    add-int/2addr v1, v15

    if-gez v1, :cond_10

    move v1, v2

    :cond_10
    invoke-static {v1, v7}, Ljava/lang/Math;->max(II)I

    move-result v0

    move/from16 v1, p2

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v1

    invoke-static {v5, v1}, Ljava/lang/Math;->max(II)I

    move-result v6

    move/from16 v1, v20

    new-array v4, v1, [I

    move v3, v2

    :goto_f
    if-ge v3, v1, :cond_11

    aput v2, v4, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_f

    :cond_11
    move-object/from16 v3, p6

    move-object/from16 v5, v16

    invoke-interface {v9, v0, v3, v5, v4}, Lt/b0;->g(ILs0/J;[I[I)V

    move-object/from16 v1, p0

    move-object/from16 v2, p8

    move v5, v0

    move-object/from16 v7, p11

    move/from16 v8, p12

    move/from16 v9, p9

    move/from16 v10, p10

    invoke-interface/range {v1 .. v10}, Lt/b0;->h([Ls0/Q;Ls0/J;[III[IIII)Ls0/I;

    move-result-object v0

    return-object v0
.end method

.method public static final j(J)J
    .locals 3

    invoke-static {p0, p1}, LP0/a;->j(J)I

    move-result v0

    invoke-static {p0, p1}, LP0/a;->h(J)I

    move-result v1

    invoke-static {p0, p1}, LP0/a;->i(J)I

    move-result v2

    invoke-static {p0, p1}, LP0/a;->g(J)I

    move-result p0

    invoke-static {v0, v1, v2, p0}, Lp3/l;->d(IIII)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final k(LX0/c;)Lt/U;
    .locals 4

    new-instance v0, Lt/U;

    iget v1, p0, LX0/c;->a:I

    iget v2, p0, LX0/c;->d:I

    iget v3, p0, LX0/c;->b:I

    iget p0, p0, LX0/c;->c:I

    invoke-direct {v0, v1, v3, p0, v2}, Lt/U;-><init>(IIII)V

    return-object v0
.end method


# virtual methods
.method public abstract c(ILP0/k;)I
.end method
