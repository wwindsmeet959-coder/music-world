.class public final LF/d;
.super LF/y;
.source "SourceFile"


# instance fields
.field public final A:Ll/A;


# direct methods
.method public constructor <init>(Ls/i;ZFLA/G;LG/k;)V
    .locals 0

    invoke-direct/range {p0 .. p5}, LF/y;-><init>(Ls/i;ZFLA/G;LG/k;)V

    new-instance p1, Ll/A;

    invoke-direct {p1}, Ll/A;-><init>()V

    iput-object p1, p0, LF/d;->A:Ll/A;

    return-void
.end method


# virtual methods
.method public final B0()V
    .locals 1

    iget-object v0, p0, LF/d;->A:Ll/A;

    invoke-virtual {v0}, Ll/A;->a()V

    return-void
.end method

.method public final I0(Ls/k;JF)V
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v0, LF/d;->A:Ll/A;

    iget-object v3, v2, Ll/A;->b:[Ljava/lang/Object;

    iget-object v4, v2, Ll/A;->c:[Ljava/lang/Object;

    iget-object v5, v2, Ll/A;->a:[J

    array-length v6, v5

    add-int/lit8 v6, v6, -0x2

    if-ltz v6, :cond_3

    const/4 v8, 0x0

    :goto_0
    aget-wide v9, v5, v8

    not-long v11, v9

    const/4 v13, 0x7

    shl-long/2addr v11, v13

    and-long/2addr v11, v9

    const-wide v13, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long/2addr v11, v13

    cmp-long v11, v11, v13

    if-eqz v11, :cond_2

    sub-int v11, v8, v6

    not-int v11, v11

    ushr-int/lit8 v11, v11, 0x1f

    const/16 v12, 0x8

    rsub-int/lit8 v11, v11, 0x8

    const/4 v13, 0x0

    :goto_1
    if-ge v13, v11, :cond_1

    const-wide/16 v14, 0xff

    and-long/2addr v14, v9

    const-wide/16 v16, 0x80

    cmp-long v14, v14, v16

    if-gez v14, :cond_0

    shl-int/lit8 v14, v8, 0x3

    add-int/2addr v14, v13

    aget-object v15, v3, v14

    aget-object v14, v4, v14

    check-cast v14, LF/p;

    check-cast v15, Ls/k;

    sget-object v15, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iget-object v7, v14, LF/p;->k:LJ/j0;

    invoke-virtual {v7, v15}, LJ/j0;->setValue(Ljava/lang/Object;)V

    sget-object v7, Lq2/y;->a:Lq2/y;

    iget-object v14, v14, LF/p;->i:LQ2/n;

    invoke-virtual {v14, v7}, LQ2/f0;->Q(Ljava/lang/Object;)Z

    :cond_0
    shr-long/2addr v9, v12

    add-int/lit8 v13, v13, 0x1

    goto :goto_1

    :cond_1
    if-ne v11, v12, :cond_3

    :cond_2
    if-eq v8, v6, :cond_3

    add-int/lit8 v8, v8, 0x1

    goto :goto_0

    :cond_3
    const/4 v3, 0x0

    iget-boolean v4, v0, LF/y;->r:Z

    if-eqz v4, :cond_4

    iget-wide v5, v1, Ls/k;->a:J

    new-instance v7, Lb0/c;

    invoke-direct {v7, v5, v6}, Lb0/c;-><init>(J)V

    goto :goto_2

    :cond_4
    move-object v7, v3

    :goto_2
    new-instance v5, LF/p;

    move/from16 v6, p4

    invoke-direct {v5, v7, v6, v4}, LF/p;-><init>(Lb0/c;FZ)V

    invoke-virtual {v2, v1, v5}, Ll/A;->i(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual/range {p0 .. p0}, LV/p;->w0()LQ2/w;

    move-result-object v2

    new-instance v4, LF/c;

    invoke-direct {v4, v5, v0, v1, v3}, LF/c;-><init>(LF/p;LF/d;Ls/k;Lu2/d;)V

    const/4 v1, 0x3

    invoke-static {v2, v3, v3, v4, v1}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    invoke-static/range {p0 .. p0}, Lu0/f;->n(Lu0/o;)V

    return-void
.end method

.method public final J0(Lu0/F;)V
    .locals 37

    move-object/from16 v1, p0

    iget-object v0, v1, LF/y;->u:LG/k;

    invoke-virtual {v0}, LG/k;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LF/h;

    const/4 v2, 0x0

    iget v0, v0, LF/h;->d:F

    cmpg-float v2, v0, v2

    if-nez v2, :cond_0

    goto/16 :goto_7

    :cond_0
    iget-object v2, v1, LF/d;->A:Ll/A;

    iget-object v3, v2, Ll/A;->b:[Ljava/lang/Object;

    iget-object v4, v2, Ll/A;->c:[Ljava/lang/Object;

    iget-object v2, v2, Ll/A;->a:[J

    array-length v5, v2

    add-int/lit8 v5, v5, -0x2

    if-ltz v5, :cond_9

    const/4 v7, 0x0

    :goto_0
    aget-wide v8, v2, v7

    not-long v10, v8

    const/4 v12, 0x7

    shl-long/2addr v10, v12

    and-long/2addr v10, v8

    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long/2addr v10, v12

    cmp-long v10, v10, v12

    if-eqz v10, :cond_8

    sub-int v10, v7, v5

    not-int v10, v10

    ushr-int/lit8 v10, v10, 0x1f

    const/16 v11, 0x8

    rsub-int/lit8 v10, v10, 0x8

    const/4 v12, 0x0

    :goto_1
    if-ge v12, v10, :cond_7

    const-wide/16 v13, 0xff

    and-long/2addr v13, v8

    const-wide/16 v15, 0x80

    cmp-long v13, v13, v15

    if-gez v13, :cond_6

    shl-int/lit8 v13, v7, 0x3

    add-int/2addr v13, v12

    aget-object v14, v3, v13

    aget-object v13, v4, v13

    check-cast v13, LF/p;

    check-cast v14, Ls/k;

    iget-object v14, v1, LF/y;->t:LA/G;

    invoke-virtual {v14}, LA/G;->p()J

    move-result-wide v14

    invoke-static {v0, v14, v15}, Lc0/u;->c(FJ)J

    move-result-wide v14

    iget-object v6, v13, LF/p;->d:Ljava/lang/Float;

    move-object/from16 v11, p1

    move/from16 v26, v0

    iget-object v0, v11, Lu0/F;->d:Le0/b;

    if-nez v6, :cond_1

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v17

    sget v6, LF/q;->a:F

    invoke-static/range {v17 .. v18}, Lb0/f;->e(J)F

    move-result v6

    invoke-static/range {v17 .. v18}, Lb0/f;->b(J)F

    move-result v1

    invoke-static {v6, v1}, Ljava/lang/Math;->max(FF)F

    move-result v1

    const v6, 0x3e99999a    # 0.3f

    mul-float/2addr v1, v6

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    iput-object v1, v13, LF/p;->d:Ljava/lang/Float;

    :cond_1
    iget-object v1, v13, LF/p;->a:Lb0/c;

    move-object v6, v2

    if-nez v1, :cond_2

    invoke-interface {v0}, Le0/d;->W()J

    move-result-wide v1

    move-object/from16 v27, v3

    new-instance v3, Lb0/c;

    invoke-direct {v3, v1, v2}, Lb0/c;-><init>(J)V

    iput-object v3, v13, LF/p;->a:Lb0/c;

    goto :goto_2

    :cond_2
    move-object/from16 v27, v3

    :goto_2
    iget-object v1, v13, LF/p;->e:Lb0/c;

    if-nez v1, :cond_3

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v1

    invoke-static {v1, v2}, Lb0/f;->e(J)F

    move-result v1

    const/high16 v2, 0x40000000    # 2.0f

    div-float/2addr v1, v2

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v17

    invoke-static/range {v17 .. v18}, Lb0/f;->b(J)F

    move-result v3

    div-float/2addr v3, v2

    invoke-static {v1, v3}, La/a;->P(FF)J

    move-result-wide v1

    new-instance v3, Lb0/c;

    invoke-direct {v3, v1, v2}, Lb0/c;-><init>(J)V

    iput-object v3, v13, LF/p;->e:Lb0/c;

    :cond_3
    iget-object v1, v13, LF/p;->k:LJ/j0;

    invoke-virtual {v1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_4

    iget-object v1, v13, LF/p;->j:LJ/j0;

    invoke-virtual {v1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_4

    const/high16 v1, 0x3f800000    # 1.0f

    goto :goto_3

    :cond_4
    iget-object v1, v13, LF/p;->f:Lo/d;

    invoke-virtual {v1}, Lo/d;->d()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    :goto_3
    iget-object v2, v13, LF/p;->d:Ljava/lang/Float;

    invoke-static {v2}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    iget-object v3, v13, LF/p;->g:Lo/d;

    invoke-virtual {v3}, Lo/d;->d()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    move-object/from16 v28, v4

    iget v4, v13, LF/p;->b:F

    invoke-static {v2, v4, v3}, Lp3/d;->L(FFF)F

    move-result v20

    iget-object v2, v13, LF/p;->a:Lb0/c;

    invoke-static {v2}, LE2/l;->b(Ljava/lang/Object;)V

    iget-wide v2, v2, Lb0/c;->a:J

    invoke-static {v2, v3}, Lb0/c;->d(J)F

    move-result v2

    iget-object v3, v13, LF/p;->e:Lb0/c;

    invoke-static {v3}, LE2/l;->b(Ljava/lang/Object;)V

    iget-wide v3, v3, Lb0/c;->a:J

    invoke-static {v3, v4}, Lb0/c;->d(J)F

    move-result v3

    iget-object v4, v13, LF/p;->h:Lo/d;

    invoke-virtual {v4}, Lo/d;->d()Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Ljava/lang/Number;

    move-object/from16 v29, v6

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Number;->floatValue()F

    move-result v6

    invoke-static {v2, v3, v6}, Lp3/d;->L(FFF)F

    move-result v2

    iget-object v3, v13, LF/p;->a:Lb0/c;

    invoke-static {v3}, LE2/l;->b(Ljava/lang/Object;)V

    move/from16 v30, v5

    iget-wide v5, v3, Lb0/c;->a:J

    invoke-static {v5, v6}, Lb0/c;->e(J)F

    move-result v3

    iget-object v5, v13, LF/p;->e:Lb0/c;

    invoke-static {v5}, LE2/l;->b(Ljava/lang/Object;)V

    iget-wide v5, v5, Lb0/c;->a:J

    invoke-static {v5, v6}, Lb0/c;->e(J)F

    move-result v5

    invoke-virtual {v4}, Lo/d;->d()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    invoke-static {v3, v5, v4}, Lp3/d;->L(FFF)F

    move-result v3

    invoke-static {v2, v3}, La/a;->P(FF)J

    move-result-wide v21

    invoke-static {v14, v15}, Lc0/u;->e(J)F

    move-result v2

    mul-float/2addr v2, v1

    invoke-static {v2, v14, v15}, Lc0/u;->c(FJ)J

    move-result-wide v18

    iget-boolean v1, v13, LF/p;->c:Z

    if-eqz v1, :cond_5

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v1

    invoke-static {v1, v2}, Lb0/f;->e(J)F

    move-result v34

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v1

    invoke-static {v1, v2}, Lb0/f;->b(J)F

    move-result v35

    iget-object v1, v0, Le0/b;->e:LI0/h;

    invoke-virtual {v1}, LI0/h;->o()J

    move-result-wide v2

    invoke-virtual {v1}, LI0/h;->j()Lc0/r;

    move-result-object v0

    invoke-interface {v0}, Lc0/r;->n()V

    :try_start_0
    iget-object v0, v1, LI0/h;->e:Ljava/lang/Object;

    check-cast v0, LA/G;

    iget-object v0, v0, LA/G;->e:Ljava/lang/Object;

    check-cast v0, LI0/h;

    invoke-virtual {v0}, LI0/h;->j()Lc0/r;

    move-result-object v31

    const/16 v33, 0x0

    const/16 v36, 0x1

    const/16 v32, 0x0

    invoke-interface/range {v31 .. v36}, Lc0/r;->i(FFFFI)V

    const/16 v25, 0x78

    const/16 v23, 0x0

    const/16 v24, 0x0

    move-object/from16 v17, p1

    invoke-static/range {v17 .. v25}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v1, v2, v3}, Lm0/a;->j(LI0/h;J)V

    goto :goto_4

    :catchall_0
    move-exception v0

    invoke-static {v1, v2, v3}, Lm0/a;->j(LI0/h;J)V

    throw v0

    :cond_5
    const/16 v24, 0x0

    const/16 v25, 0x78

    const/16 v23, 0x0

    move-object/from16 v17, p1

    invoke-static/range {v17 .. v25}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    :goto_4
    const/16 v0, 0x8

    goto :goto_5

    :cond_6
    move-object/from16 v11, p1

    move/from16 v26, v0

    move-object/from16 v29, v2

    move-object/from16 v27, v3

    move-object/from16 v28, v4

    move/from16 v30, v5

    goto :goto_4

    :goto_5
    shr-long/2addr v8, v0

    add-int/lit8 v12, v12, 0x1

    move-object/from16 v1, p0

    move v11, v0

    move/from16 v0, v26

    move-object/from16 v3, v27

    move-object/from16 v4, v28

    move-object/from16 v2, v29

    move/from16 v5, v30

    goto/16 :goto_1

    :cond_7
    move/from16 v26, v0

    move-object/from16 v29, v2

    move-object/from16 v27, v3

    move-object/from16 v28, v4

    move/from16 v30, v5

    move v0, v11

    move-object/from16 v11, p1

    if-ne v10, v0, :cond_9

    move/from16 v5, v30

    goto :goto_6

    :cond_8
    move-object/from16 v11, p1

    move/from16 v26, v0

    move-object/from16 v29, v2

    move-object/from16 v27, v3

    move-object/from16 v28, v4

    :goto_6
    if-eq v7, v5, :cond_9

    add-int/lit8 v7, v7, 0x1

    move-object/from16 v1, p0

    move/from16 v0, v26

    move-object/from16 v3, v27

    move-object/from16 v4, v28

    move-object/from16 v2, v29

    goto/16 :goto_0

    :cond_9
    :goto_7
    return-void
.end method

.method public final L0(Ls/k;)V
    .locals 2

    iget-object v0, p0, LF/d;->A:Ll/A;

    invoke-virtual {v0, p1}, Ll/A;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LF/p;

    if-eqz p1, :cond_0

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iget-object v1, p1, LF/p;->k:LJ/j0;

    invoke-virtual {v1, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    iget-object p1, p1, LF/p;->i:LQ2/n;

    invoke-virtual {p1, v0}, LQ2/f0;->Q(Ljava/lang/Object;)Z

    :cond_0
    return-void
.end method
