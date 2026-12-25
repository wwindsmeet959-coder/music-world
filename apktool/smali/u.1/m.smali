.class public final Lu/m;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:Lu/w;

.field public final synthetic f:Z

.field public final synthetic g:Lt/Z;

.field public final synthetic h:Z

.field public final synthetic i:LL2/c;

.field public final synthetic j:Lt/g;

.field public final synthetic k:Lt/e;

.field public final synthetic l:Z

.field public final synthetic m:I

.field public final synthetic n:LV2/c;

.field public final synthetic o:LV/c;

.field public final synthetic p:LV/h;


# direct methods
.method public constructor <init>(Lu/w;ZLt/Z;ZLL2/c;Lt/g;Lt/e;ZILV2/c;Lc0/z;LV/c;LV/h;)V
    .locals 0

    iput-object p1, p0, Lu/m;->e:Lu/w;

    iput-boolean p2, p0, Lu/m;->f:Z

    iput-object p3, p0, Lu/m;->g:Lt/Z;

    iput-boolean p4, p0, Lu/m;->h:Z

    iput-object p5, p0, Lu/m;->i:LL2/c;

    iput-object p6, p0, Lu/m;->j:Lt/g;

    iput-object p7, p0, Lu/m;->k:Lt/e;

    iput-boolean p8, p0, Lu/m;->l:Z

    iput p9, p0, Lu/m;->m:I

    iput-object p10, p0, Lu/m;->n:LV2/c;

    iput-object p12, p0, Lu/m;->o:LV/c;

    iput-object p13, p0, Lu/m;->p:LV/h;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 55

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    check-cast v0, Lv/y;

    move-object/from16 v2, p2

    check-cast v2, LP0/a;

    iget-wide v14, v2, LP0/a;->a:J

    iget-object v13, v1, Lu/m;->e:Lu/w;

    iget-object v2, v13, Lu/w;->s:LJ/c0;

    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    iget-boolean v2, v13, Lu/w;->b:Z

    if-nez v2, :cond_1

    iget-object v2, v0, Lv/y;->e:Ls0/a0;

    invoke-interface {v2}, Ls0/o;->w()Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    const/16 v23, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/16 v23, 0x1

    :goto_1
    sget-object v26, Lr/T;->e:Lr/T;

    sget-object v27, Lr/T;->d:Lr/T;

    iget-boolean v10, v1, Lu/m;->f:Z

    if-eqz v10, :cond_2

    move-object/from16 v2, v27

    goto :goto_2

    :cond_2
    move-object/from16 v2, v26

    :goto_2
    invoke-static {v14, v15, v2}, Lr2/x;->g(JLr/T;)V

    sget-object v9, LP0/k;->d:LP0/k;

    iget-object v2, v1, Lu/m;->g:Lt/Z;

    if-eqz v10, :cond_3

    iget-object v3, v0, Lv/y;->e:Ls0/a0;

    invoke-interface {v3}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v3

    invoke-virtual {v2, v3}, Lt/Z;->a(LP0/k;)F

    move-result v3

    iget-object v4, v0, Lv/y;->e:Ls0/a0;

    invoke-interface {v4, v3}, LP0/b;->S(F)I

    move-result v3

    goto :goto_4

    :cond_3
    iget-object v3, v0, Lv/y;->e:Ls0/a0;

    invoke-interface {v3}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v3

    if-ne v3, v9, :cond_4

    invoke-virtual {v2, v3}, Lt/Z;->a(LP0/k;)F

    move-result v3

    goto :goto_3

    :cond_4
    invoke-virtual {v2, v3}, Lt/Z;->b(LP0/k;)F

    move-result v3

    :goto_3
    iget-object v4, v0, Lv/y;->e:Ls0/a0;

    invoke-interface {v4, v3}, LP0/b;->S(F)I

    move-result v3

    :goto_4
    if-eqz v10, :cond_5

    iget-object v4, v0, Lv/y;->e:Ls0/a0;

    invoke-interface {v4}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v4

    invoke-virtual {v2, v4}, Lt/Z;->b(LP0/k;)F

    move-result v4

    iget-object v5, v0, Lv/y;->e:Ls0/a0;

    invoke-interface {v5, v4}, LP0/b;->S(F)I

    move-result v4

    goto :goto_6

    :cond_5
    iget-object v4, v0, Lv/y;->e:Ls0/a0;

    invoke-interface {v4}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v4

    if-ne v4, v9, :cond_6

    invoke-virtual {v2, v4}, Lt/Z;->b(LP0/k;)F

    move-result v4

    goto :goto_5

    :cond_6
    invoke-virtual {v2, v4}, Lt/Z;->a(LP0/k;)F

    move-result v4

    :goto_5
    iget-object v5, v0, Lv/y;->e:Ls0/a0;

    invoke-interface {v5, v4}, LP0/b;->S(F)I

    move-result v4

    :goto_6
    iget v5, v2, Lt/Z;->b:F

    iget-object v6, v0, Lv/y;->e:Ls0/a0;

    invoke-interface {v6, v5}, LP0/b;->S(F)I

    move-result v5

    iget-object v8, v0, Lv/y;->e:Ls0/a0;

    iget v2, v2, Lt/Z;->d:F

    invoke-interface {v8, v2}, LP0/b;->S(F)I

    move-result v2

    add-int v7, v5, v2

    add-int v6, v3, v4

    if-eqz v10, :cond_7

    move/from16 v16, v7

    :goto_7
    move-object/from16 v17, v13

    goto :goto_8

    :cond_7
    move/from16 v16, v6

    goto :goto_7

    :goto_8
    iget-boolean v13, v1, Lu/m;->h:Z

    if-eqz v10, :cond_8

    if-nez v13, :cond_8

    move v4, v5

    goto :goto_9

    :cond_8
    if-eqz v10, :cond_9

    if-eqz v13, :cond_9

    move v4, v2

    goto :goto_9

    :cond_9
    if-nez v10, :cond_a

    if-nez v13, :cond_a

    move v4, v3

    :cond_a
    :goto_9
    sub-int v28, v16, v4

    neg-int v2, v6

    neg-int v11, v7

    invoke-static {v2, v14, v15, v11}, Lp3/l;->V(IJI)J

    move-result-wide v11

    iget-object v2, v1, Lu/m;->i:LL2/c;

    invoke-interface {v2}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lu/i;

    move/from16 v16, v4

    iget-object v4, v2, Lu/i;->c:Lu/c;

    move-object/from16 v18, v9

    invoke-static {v11, v12}, LP0/a;->h(J)I

    move-result v9

    move-object/from16 v29, v0

    invoke-static {v11, v12}, LP0/a;->g(J)I

    move-result v0

    move-wide/from16 v19, v11

    iget-object v11, v4, Lu/c;->a:LJ/g0;

    invoke-virtual {v11, v9}, LJ/g0;->i(I)V

    iget-object v4, v4, Lu/c;->b:LJ/g0;

    invoke-virtual {v4, v0}, LJ/g0;->i(I)V

    iget-object v0, v1, Lu/m;->k:Lt/e;

    const-string v12, "null verticalArrangement when isVertical == true"

    iget-object v11, v1, Lu/m;->j:Lt/g;

    if-eqz v10, :cond_c

    if-eqz v11, :cond_b

    invoke-interface {v11}, Lt/g;->a()F

    move-result v4

    goto :goto_a

    :cond_b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v12}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_c
    if-eqz v0, :cond_89

    invoke-interface {v0}, Lt/e;->a()F

    move-result v4

    :goto_a
    invoke-interface {v8, v4}, LP0/b;->S(F)I

    move-result v30

    invoke-virtual {v2}, Lu/i;->c()I

    move-result v9

    if-eqz v10, :cond_d

    invoke-static {v14, v15}, LP0/a;->g(J)I

    move-result v4

    sub-int/2addr v4, v7

    goto :goto_b

    :cond_d
    invoke-static {v14, v15}, LP0/a;->h(J)I

    move-result v4

    sub-int/2addr v4, v6

    :goto_b
    if-eqz v13, :cond_11

    if-lez v4, :cond_e

    goto :goto_d

    :cond_e
    if-eqz v10, :cond_f

    goto :goto_c

    :cond_f
    add-int/2addr v3, v4

    :goto_c
    if-eqz v10, :cond_10

    add-int/2addr v5, v4

    :cond_10
    invoke-static {v3, v5}, Landroid/support/v4/media/session/b;->d(II)J

    move-result-wide v21

    goto :goto_e

    :cond_11
    :goto_d
    invoke-static {v3, v5}, Landroid/support/v4/media/session/b;->d(II)J

    move-result-wide v21

    :goto_e
    new-instance v5, Lu/l;

    iget-boolean v3, v1, Lu/m;->h:Z

    move-object/from16 v24, v0

    iget-object v0, v1, Lu/m;->e:Lu/w;

    move/from16 v25, v6

    iget-boolean v6, v1, Lu/m;->f:Z

    move/from16 v31, v10

    iget-object v10, v1, Lu/m;->o:LV/c;

    move-object/from16 v32, v11

    iget-object v11, v1, Lu/m;->p:LV/h;

    move-object/from16 v33, v2

    move-object v2, v5

    move/from16 v35, v4

    move/from16 v34, v16

    move/from16 v16, v3

    move-wide/from16 v3, v19

    move-object/from16 v36, v5

    move v5, v6

    move-object/from16 v6, v33

    move/from16 v37, v7

    move-object/from16 v7, v29

    move-object/from16 v38, v8

    move v8, v9

    move/from16 v39, v9

    move/from16 v9, v30

    move-wide/from16 v40, v19

    move-object/from16 v42, v32

    const/4 v1, 0x1

    move-object/from16 v43, v12

    const/4 v1, 0x0

    move/from16 v12, v16

    move/from16 v19, v13

    move-object/from16 v1, v17

    move/from16 v13, v34

    move-wide/from16 v44, v14

    move/from16 v14, v28

    move-wide/from16 v15, v21

    move-object/from16 v17, v0

    invoke-direct/range {v2 .. v17}, Lu/l;-><init>(JZLu/i;Lv/y;IILV/c;LV/h;ZIIJLu/w;)V

    invoke-static {}, LT/u;->c()LT/i;

    move-result-object v2

    if-eqz v2, :cond_12

    invoke-virtual {v2}, LT/i;->f()LD2/c;

    move-result-object v3

    goto :goto_f

    :cond_12
    const/4 v3, 0x0

    :goto_f
    invoke-static {v2}, LT/u;->d(LT/i;)LT/i;

    move-result-object v4

    :try_start_0
    iget-object v5, v1, Lu/w;->d:LF/F;

    iget-object v6, v5, LF/F;->b:Ljava/lang/Object;

    check-cast v6, LJ/g0;

    invoke-virtual {v6}, LJ/g0;->f()I

    move-result v6

    iget-object v7, v5, LF/F;->d:Ljava/lang/Object;

    move-object/from16 v8, v33

    invoke-static {v6, v7, v8}, Lf/b;->g(ILjava/lang/Object;Lu/i;)I

    move-result v9

    if-eq v6, v9, :cond_13

    iget-object v7, v5, LF/F;->b:Ljava/lang/Object;

    check-cast v7, LJ/g0;

    invoke-virtual {v7, v9}, LJ/g0;->i(I)V

    iget-object v7, v5, LF/F;->e:Ljava/lang/Object;

    check-cast v7, Lv/z;

    iget v10, v7, Lv/z;->e:I

    if-eq v6, v10, :cond_13

    iput v6, v7, Lv/z;->e:I

    div-int/lit8 v6, v6, 0x1e

    mul-int/lit8 v6, v6, 0x1e

    add-int/lit8 v10, v6, -0x64

    const/4 v11, 0x0

    invoke-static {v10, v11}, Ljava/lang/Math;->max(II)I

    move-result v10

    add-int/lit16 v6, v6, 0x82

    invoke-static {v10, v6}, LE1/b;->h0(II)LK2/d;

    move-result-object v6

    iget-object v7, v7, Lv/z;->d:LJ/j0;

    invoke-virtual {v7, v6}, LJ/j0;->setValue(Ljava/lang/Object;)V

    goto :goto_10

    :catchall_0
    move-exception v0

    goto/16 :goto_5b

    :cond_13
    :goto_10
    iget-object v5, v5, LF/F;->c:Ljava/lang/Object;

    check-cast v5, LJ/g0;

    invoke-virtual {v5}, LJ/g0;->f()I

    move-result v12
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v2, v4, v3}, LT/u;->f(LT/i;LT/i;LD2/c;)V

    iget-object v2, v1, Lu/w;->o:Lo0/h;

    iget-object v3, v2, Lo0/h;->a:LL/d;

    invoke-virtual {v3}, LL/d;->m()Z

    move-result v3

    sget-object v14, Lr2/t;->d:Lr2/t;

    iget-object v4, v1, Lu/w;->r:Lv/B;

    if-nez v3, :cond_14

    iget-object v3, v4, Lv/B;->d:LT/t;

    invoke-virtual {v3}, LT/t;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_14

    move-object v10, v14

    const/4 v6, 0x1

    goto/16 :goto_15

    :cond_14
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iget-object v2, v2, Lo0/h;->a:LL/d;

    invoke-virtual {v2}, LL/d;->m()Z

    move-result v5

    if-eqz v5, :cond_1e

    new-instance v5, LK2/d;

    invoke-virtual {v2}, LL/d;->l()Z

    move-result v6

    const-string v7, "MutableVector is empty."

    if-nez v6, :cond_1d

    iget-object v6, v2, LL/d;->d:[Ljava/lang/Object;

    const/4 v10, 0x0

    aget-object v11, v6, v10

    check-cast v11, Lv/m;

    iget v10, v11, Lv/m;->a:I

    iget v11, v2, LL/d;->f:I

    if-lez v11, :cond_17

    const/4 v13, 0x0

    :cond_15
    aget-object v15, v6, v13

    check-cast v15, Lv/m;

    iget v15, v15, Lv/m;->a:I

    if-ge v15, v10, :cond_16

    move v10, v15

    :cond_16
    add-int/lit8 v13, v13, 0x1

    if-lt v13, v11, :cond_15

    :cond_17
    if-ltz v10, :cond_1c

    invoke-virtual {v2}, LL/d;->l()Z

    move-result v6

    if-nez v6, :cond_1b

    iget-object v6, v2, LL/d;->d:[Ljava/lang/Object;

    const/4 v7, 0x0

    aget-object v11, v6, v7

    check-cast v11, Lv/m;

    iget v7, v11, Lv/m;->b:I

    iget v2, v2, LL/d;->f:I

    if-lez v2, :cond_1a

    const/4 v11, 0x0

    :cond_18
    aget-object v13, v6, v11

    check-cast v13, Lv/m;

    iget v13, v13, Lv/m;->b:I

    if-le v13, v7, :cond_19

    move v7, v13

    :cond_19
    add-int/lit8 v11, v11, 0x1

    if-lt v11, v2, :cond_18

    :cond_1a
    invoke-virtual {v8}, Lu/i;->c()I

    move-result v2

    const/4 v6, 0x1

    sub-int/2addr v2, v6

    invoke-static {v7, v2}, Ljava/lang/Math;->min(II)I

    move-result v2

    invoke-direct {v5, v10, v2, v6}, LK2/b;-><init>(III)V

    goto :goto_11

    :cond_1b
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0, v7}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "negative minIndex"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1d
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0, v7}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1e
    const/4 v6, 0x1

    sget-object v5, LK2/d;->g:LK2/d;

    :goto_11
    iget-object v2, v4, Lv/B;->d:LT/t;

    invoke-virtual {v2}, LT/t;->size()I

    move-result v2

    const/4 v7, 0x0

    :goto_12
    if-ge v7, v2, :cond_21

    invoke-virtual {v4, v7}, Lv/B;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lv/A;

    iget-object v11, v10, Lv/A;->a:Ljava/lang/Object;

    iget-object v10, v10, Lv/A;->c:LJ/g0;

    invoke-virtual {v10}, LJ/g0;->f()I

    move-result v10

    invoke-static {v10, v11, v8}, Lf/b;->g(ILjava/lang/Object;Lu/i;)I

    move-result v10

    iget v11, v5, LK2/b;->d:I

    iget v13, v5, LK2/b;->e:I

    if-gt v10, v13, :cond_1f

    if-gt v11, v10, :cond_1f

    goto :goto_13

    :cond_1f
    if-ltz v10, :cond_20

    invoke-virtual {v8}, Lu/i;->c()I

    move-result v11

    if-ge v10, v11, :cond_20

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_20
    :goto_13
    add-int/lit8 v7, v7, 0x1

    goto :goto_12

    :cond_21
    iget v2, v5, LK2/b;->d:I

    iget v4, v5, LK2/b;->e:I

    if-gt v2, v4, :cond_22

    :goto_14
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eq v2, v4, :cond_22

    add-int/lit8 v2, v2, 0x1

    goto :goto_14

    :cond_22
    move-object v10, v3

    :goto_15
    invoke-interface/range {v38 .. v38}, Ls0/o;->w()Z

    move-result v2

    if-nez v2, :cond_24

    if-nez v23, :cond_23

    goto :goto_17

    :cond_23
    iget-object v2, v1, Lu/w;->w:Lo/m;

    iget-object v2, v2, Lo/m;->e:LJ/j0;

    invoke-virtual {v2}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    :goto_16
    move-object/from16 v15, p0

    move v11, v2

    move v13, v6

    goto :goto_18

    :cond_24
    :goto_17
    iget v2, v1, Lu/w;->h:F

    goto :goto_16

    :goto_18
    iget-boolean v2, v15, Lu/m;->l:Z

    if-eqz v2, :cond_25

    iget-object v2, v8, Lu/i;->b:Lu/g;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_25
    invoke-interface/range {v38 .. v38}, Ls0/o;->w()Z

    move-result v8

    iget-object v7, v1, Lu/w;->c:Lu/o;

    new-instance v6, Lu/k;

    move-object v2, v6

    move-object/from16 v3, v29

    move-wide/from16 v4, v44

    move-object v0, v6

    move/from16 v6, v25

    move-object/from16 v46, v7

    move/from16 v7, v37

    invoke-direct/range {v2 .. v7}, Lu/k;-><init>(Lv/y;JII)V

    move/from16 v2, v34

    if-ltz v2, :cond_88

    if-ltz v28, :cond_87

    move-object/from16 v7, v36

    iget-object v3, v7, Lu/l;->a:Lu/i;

    iget-object v6, v15, Lu/m;->n:LV2/c;

    iget-object v13, v1, Lu/w;->n:Landroidx/compose/foundation/lazy/layout/a;

    iget-object v3, v3, Lu/i;->d:LC/l;

    move/from16 v4, v39

    if-gtz v4, :cond_28

    invoke-static/range {v40 .. v41}, LP0/a;->j(J)I

    move-result v4

    invoke-static/range {v40 .. v41}, LP0/a;->i(J)I

    move-result v5

    new-instance v19, Ljava/util/ArrayList;

    invoke-direct/range {v19 .. v19}, Ljava/util/ArrayList;-><init>()V

    const/16 v24, 0x0

    const/16 v25, 0x0

    move-object/from16 v16, v13

    move/from16 v17, v4

    move/from16 v18, v5

    move-object/from16 v20, v3

    move-object/from16 v21, v7

    move/from16 v22, v8

    invoke-virtual/range {v16 .. v25}, Landroidx/compose/foundation/lazy/layout/a;->b(IILjava/util/ArrayList;LC/l;Lu/l;ZZII)V

    if-nez v8, :cond_26

    invoke-virtual {v13}, Landroidx/compose/foundation/lazy/layout/a;->a()J

    const-wide/16 v8, 0x0

    invoke-static {v8, v9, v8, v9}, LP0/j;->a(JJ)Z

    move-result v3

    if-nez v3, :cond_26

    long-to-int v3, v8

    move-wide/from16 v4, v40

    invoke-static {v3, v4, v5}, Lp3/l;->A(IJ)I

    move-result v3

    long-to-int v8, v8

    invoke-static {v8, v4, v5}, Lp3/l;->z(IJ)I

    move-result v5

    move v4, v3

    :cond_26
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    sget-object v5, Lu/n;->f:Lu/n;

    invoke-virtual {v0, v3, v4, v5}, Lu/k;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls0/I;

    neg-int v11, v2

    move/from16 v5, v35

    add-int v16, v5, v28

    if-eqz v31, :cond_27

    move-object/from16 v18, v27

    goto :goto_19

    :cond_27
    move-object/from16 v18, v26

    :goto_19
    new-instance v21, Lu/o;

    move-object/from16 v2, v21

    const/4 v9, 0x0

    iget-wide v12, v7, Lu/l;->c:J

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    move-object/from16 v33, v6

    move v6, v7

    const/4 v8, 0x0

    const/16 v17, 0x0

    move-object v7, v0

    move-object/from16 v10, v33

    move v0, v11

    move-object/from16 v11, v29

    move v15, v0

    move/from16 v19, v28

    move/from16 v20, v30

    invoke-direct/range {v2 .. v20}, Lu/o;-><init>(Lu/p;IZFLs0/I;FZLV2/c;LP0/b;JLjava/util/List;IIILr/T;II)V

    move-object v0, v1

    :goto_1a
    move-object/from16 v1, v21

    goto/16 :goto_5a

    :cond_28
    move-object/from16 v33, v6

    move-object v6, v14

    move/from16 v5, v35

    move-wide/from16 v14, v40

    const-wide/16 v16, 0x0

    if-lt v9, v4, :cond_29

    add-int/lit8 v9, v4, -0x1

    const/4 v12, 0x0

    :cond_29
    invoke-static {v11}, Ljava/lang/Math;->round(F)I

    move-result v20

    sub-int v12, v12, v20

    if-nez v9, :cond_2a

    if-gez v12, :cond_2a

    add-int v20, v20, v12

    move/from16 v21, v9

    const/4 v12, 0x0

    goto :goto_1b

    :cond_2a
    move/from16 v21, v9

    :goto_1b
    new-instance v9, Lr2/j;

    invoke-direct {v9}, Lr2/j;-><init>()V

    move-object/from16 v34, v0

    neg-int v0, v2

    move-object/from16 v25, v3

    if-gez v30, :cond_2b

    move/from16 v22, v30

    goto :goto_1c

    :cond_2b
    const/16 v22, 0x0

    :goto_1c
    add-int v3, v0, v22

    add-int/2addr v12, v3

    move/from16 v36, v0

    move-object/from16 v35, v1

    move-object/from16 v22, v6

    const/4 v6, 0x0

    :goto_1d
    iget-wide v0, v7, Lu/l;->c:J

    if-gez v12, :cond_2c

    if-lez v21, :cond_2c

    move-object/from16 v37, v13

    add-int/lit8 v13, v21, -0x1

    invoke-virtual {v7, v13, v0, v1}, Lu/l;->a(IJ)Lu/p;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v9, v1, v0}, Lr2/j;->add(ILjava/lang/Object;)V

    iget v1, v0, Lu/p;->p:I

    invoke-static {v6, v1}, Ljava/lang/Math;->max(II)I

    move-result v6

    iget v0, v0, Lu/p;->o:I

    add-int/2addr v12, v0

    move/from16 v21, v13

    move-object/from16 v13, v37

    goto :goto_1d

    :cond_2c
    move-object/from16 v37, v13

    if-ge v12, v3, :cond_2d

    add-int v20, v20, v12

    move v12, v3

    :cond_2d
    move/from16 v13, v20

    sub-int/2addr v12, v3

    add-int v39, v5, v28

    move/from16 v20, v6

    move-wide/from16 v40, v14

    if-gez v39, :cond_2e

    const/4 v6, 0x0

    goto :goto_1e

    :cond_2e
    move/from16 v6, v39

    :goto_1e
    neg-int v14, v12

    move/from16 v44, v12

    move v12, v14

    move/from16 v45, v21

    const/4 v14, 0x0

    const/16 v47, 0x0

    :goto_1f
    iget v15, v9, Lr2/j;->f:I

    if-ge v14, v15, :cond_30

    if-lt v12, v6, :cond_2f

    invoke-virtual {v9, v14}, Lr2/j;->g(I)Ljava/lang/Object;

    const/16 v47, 0x1

    goto :goto_1f

    :cond_2f
    add-int/lit8 v45, v45, 0x1

    invoke-virtual {v9, v14}, Lr2/j;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lu/p;

    iget v15, v15, Lu/p;->o:I

    add-int/2addr v12, v15

    add-int/lit8 v14, v14, 0x1

    goto :goto_1f

    :cond_30
    move v14, v12

    move/from16 v12, v20

    move/from16 v15, v45

    :goto_20
    if-ge v15, v4, :cond_32

    if-lt v14, v6, :cond_31

    if-lez v14, :cond_31

    invoke-virtual {v9}, Lr2/j;->isEmpty()Z

    move-result v20

    if-eqz v20, :cond_32

    :cond_31
    move/from16 v20, v6

    goto :goto_21

    :cond_32
    move-object/from16 v45, v10

    goto :goto_23

    :goto_21
    invoke-virtual {v7, v15, v0, v1}, Lu/l;->a(IJ)Lu/p;

    move-result-object v6

    move-object/from16 v45, v10

    iget v10, v6, Lu/p;->o:I

    add-int/2addr v14, v10

    if-gt v14, v3, :cond_33

    move/from16 v48, v3

    add-int/lit8 v3, v4, -0x1

    if-eq v15, v3, :cond_34

    add-int/lit8 v3, v15, 0x1

    sub-int v44, v44, v10

    move/from16 v21, v3

    const/16 v47, 0x1

    goto :goto_22

    :cond_33
    move/from16 v48, v3

    :cond_34
    iget v3, v6, Lu/p;->p:I

    invoke-static {v12, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    invoke-virtual {v9, v6}, Lr2/j;->addLast(Ljava/lang/Object;)V

    move v12, v3

    :goto_22
    add-int/lit8 v15, v15, 0x1

    move/from16 v6, v20

    move-object/from16 v10, v45

    move/from16 v3, v48

    goto :goto_20

    :goto_23
    if-ge v14, v5, :cond_36

    sub-int v3, v5, v14

    sub-int v44, v44, v3

    add-int/2addr v14, v3

    move v6, v12

    move/from16 v12, v44

    :goto_24
    if-ge v12, v2, :cond_35

    if-lez v21, :cond_35

    add-int/lit8 v10, v21, -0x1

    move/from16 v48, v15

    invoke-virtual {v7, v10, v0, v1}, Lu/l;->a(IJ)Lu/p;

    move-result-object v15

    move/from16 v20, v10

    const/4 v10, 0x0

    invoke-virtual {v9, v10, v15}, Lr2/j;->add(ILjava/lang/Object;)V

    iget v10, v15, Lu/p;->p:I

    invoke-static {v6, v10}, Ljava/lang/Math;->max(II)I

    move-result v6

    iget v10, v15, Lu/p;->o:I

    add-int/2addr v12, v10

    move/from16 v21, v20

    move/from16 v15, v48

    goto :goto_24

    :cond_35
    move/from16 v48, v15

    add-int/2addr v3, v13

    if-gez v12, :cond_37

    add-int/2addr v3, v12

    add-int/2addr v14, v12

    const/4 v12, 0x0

    goto :goto_25

    :cond_36
    move/from16 v48, v15

    move v6, v12

    move v3, v13

    move/from16 v12, v44

    :cond_37
    :goto_25
    invoke-static {v11}, Ljava/lang/Math;->round(F)I

    move-result v10

    invoke-static {v10}, Ljava/lang/Integer;->signum(I)I

    move-result v10

    invoke-static {v3}, Ljava/lang/Integer;->signum(I)I

    move-result v15

    if-ne v10, v15, :cond_38

    invoke-static {v11}, Ljava/lang/Math;->round(F)I

    move-result v10

    invoke-static {v10}, Ljava/lang/Math;->abs(I)I

    move-result v10

    invoke-static {v3}, Ljava/lang/Math;->abs(I)I

    move-result v15

    if-lt v10, v15, :cond_38

    int-to-float v10, v3

    goto :goto_26

    :cond_38
    move v10, v11

    :goto_26
    sub-float/2addr v11, v10

    const/4 v15, 0x0

    if-eqz v8, :cond_39

    if-le v3, v13, :cond_39

    cmpg-float v20, v11, v15

    if-gtz v20, :cond_39

    sub-int/2addr v3, v13

    int-to-float v3, v3

    add-float/2addr v3, v11

    move v11, v3

    goto :goto_27

    :cond_39
    move v11, v15

    :goto_27
    if-ltz v12, :cond_86

    neg-int v3, v12

    invoke-virtual {v9}, Lr2/j;->first()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lu/p;

    if-gtz v2, :cond_3b

    if-gez v30, :cond_3a

    goto :goto_28

    :cond_3a
    move/from16 v44, v12

    move-object v15, v13

    move-object/from16 v12, p0

    goto :goto_2a

    :cond_3b
    :goto_28
    iget v2, v9, Lr2/j;->f:I

    move-object/from16 v20, v13

    move v13, v12

    const/4 v12, 0x0

    :goto_29
    if-ge v12, v2, :cond_3c

    invoke-virtual {v9, v12}, Lr2/j;->get(I)Ljava/lang/Object;

    move-result-object v44

    move-object/from16 v15, v44

    check-cast v15, Lu/p;

    iget v15, v15, Lu/p;->o:I

    if-eqz v13, :cond_3c

    if-gt v15, v13, :cond_3c

    move/from16 v44, v2

    invoke-static {v9}, Lr2/m;->t(Ljava/util/List;)I

    move-result v2

    if-eq v12, v2, :cond_3c

    sub-int/2addr v13, v15

    add-int/lit8 v12, v12, 0x1

    invoke-virtual {v9, v12}, Lr2/j;->get(I)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v20, v2

    check-cast v20, Lu/p;

    move/from16 v2, v44

    const/4 v15, 0x0

    goto :goto_29

    :cond_3c
    move-object/from16 v12, p0

    move/from16 v44, v13

    move-object/from16 v15, v20

    :goto_2a
    iget v2, v12, Lu/m;->m:I

    sub-int v13, v21, v2

    move/from16 v20, v6

    const/4 v6, 0x0

    invoke-static {v6, v13}, Ljava/lang/Math;->max(II)I

    move-result v13

    const/4 v6, 0x1

    add-int/lit8 v12, v21, -0x1

    if-gt v13, v12, :cond_3e

    const/4 v6, 0x0

    :goto_2b
    if-nez v6, :cond_3d

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    :cond_3d
    move/from16 v49, v11

    invoke-virtual {v7, v12, v0, v1}, Lu/l;->a(IJ)Lu/p;

    move-result-object v11

    invoke-interface {v6, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    if-eq v12, v13, :cond_3f

    add-int/lit8 v12, v12, -0x1

    move/from16 v11, v49

    goto :goto_2b

    :cond_3e
    move/from16 v49, v11

    const/4 v6, 0x0

    :cond_3f
    invoke-interface/range {v45 .. v45}, Ljava/util/List;->size()I

    move-result v11

    const/4 v12, -0x1

    add-int/2addr v11, v12

    if-ltz v11, :cond_43

    :goto_2c
    add-int/lit8 v21, v11, -0x1

    move-object/from16 v12, v45

    invoke-interface {v12, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->intValue()I

    move-result v11

    if-ge v11, v13, :cond_41

    if-nez v6, :cond_40

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    :cond_40
    invoke-virtual {v7, v11, v0, v1}, Lu/l;->a(IJ)Lu/p;

    move-result-object v11

    invoke-interface {v6, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_41
    if-gez v21, :cond_42

    goto :goto_2d

    :cond_42
    move-object/from16 v45, v12

    move/from16 v11, v21

    const/4 v12, -0x1

    goto :goto_2c

    :cond_43
    move-object/from16 v12, v45

    :goto_2d
    if-nez v6, :cond_44

    move-object/from16 v6, v22

    :cond_44
    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v11

    move/from16 v13, v20

    move/from16 v20, v3

    const/4 v3, 0x0

    :goto_2e
    if-ge v3, v11, :cond_45

    invoke-interface {v6, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v21

    move/from16 v45, v11

    move-object/from16 v11, v21

    check-cast v11, Lu/p;

    iget v11, v11, Lu/p;->p:I

    invoke-static {v13, v11}, Ljava/lang/Math;->max(II)I

    move-result v13

    add-int/lit8 v3, v3, 0x1

    move/from16 v11, v45

    goto :goto_2e

    :cond_45
    invoke-static {v9}, Lr2/l;->N(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lu/p;

    iget v3, v3, Lu/p;->a:I

    add-int/2addr v3, v2

    add-int/lit8 v2, v4, -0x1

    invoke-static {v3, v2}, Ljava/lang/Math;->min(II)I

    move-result v3

    invoke-static {v9}, Lr2/l;->N(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lu/p;

    iget v11, v11, Lu/p;->a:I

    const/16 v21, 0x1

    add-int/lit8 v11, v11, 0x1

    if-gt v11, v3, :cond_47

    const/16 v21, 0x0

    :goto_2f
    if-nez v21, :cond_46

    new-instance v21, Ljava/util/ArrayList;

    invoke-direct/range {v21 .. v21}, Ljava/util/ArrayList;-><init>()V

    :cond_46
    move/from16 v45, v13

    move/from16 v51, v14

    move-object/from16 v13, v21

    invoke-virtual {v7, v11, v0, v1}, Lu/l;->a(IJ)Lu/p;

    move-result-object v14

    invoke-interface {v13, v14}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    if-eq v11, v3, :cond_48

    add-int/lit8 v11, v11, 0x1

    move-object/from16 v21, v13

    move/from16 v13, v45

    move/from16 v14, v51

    goto :goto_2f

    :cond_47
    move/from16 v45, v13

    move/from16 v51, v14

    const/4 v13, 0x0

    :cond_48
    if-eqz v8, :cond_5c

    move-object/from16 v11, v46

    if-eqz v11, :cond_5c

    iget-object v14, v11, Lu/o;->j:Ljava/lang/Object;

    invoke-interface {v14}, Ljava/util/Collection;->isEmpty()Z

    move-result v21

    if-nez v21, :cond_5c

    invoke-interface {v14}, Ljava/util/List;->size()I

    move-result v21

    const/16 v32, 0x1

    add-int/lit8 v21, v21, -0x1

    move/from16 v50, v8

    move-object/from16 v46, v13

    move/from16 v13, v21

    :goto_30
    const/4 v8, -0x1

    if-ge v8, v13, :cond_4b

    invoke-interface {v14, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v21

    move-object/from16 v8, v21

    check-cast v8, Lu/p;

    iget v8, v8, Lu/p;->a:I

    if-le v8, v3, :cond_4a

    if-eqz v13, :cond_49

    add-int/lit8 v8, v13, -0x1

    invoke-interface {v14, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lu/p;

    iget v8, v8, Lu/p;->a:I

    if-gt v8, v3, :cond_4a

    :cond_49
    invoke-interface {v14, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lu/p;

    goto :goto_31

    :cond_4a
    add-int/lit8 v13, v13, -0x1

    goto :goto_30

    :cond_4b
    const/4 v8, 0x0

    :goto_31
    invoke-static {v14}, Lr2/l;->N(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lu/p;

    if-eqz v8, :cond_51

    iget v14, v13, Lu/p;->a:I

    invoke-static {v14, v2}, Ljava/lang/Math;->min(II)I

    move-result v2

    iget v8, v8, Lu/p;->a:I

    if-gt v8, v2, :cond_51

    move-object/from16 v14, v46

    :goto_32
    move/from16 v21, v5

    if-eqz v14, :cond_4e

    invoke-interface {v14}, Ljava/util/List;->size()I

    move-result v5

    move-object/from16 v52, v6

    const/4 v6, 0x0

    :goto_33
    if-ge v6, v5, :cond_4d

    invoke-interface {v14, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v46

    move/from16 v53, v5

    move-object/from16 v5, v46

    check-cast v5, Lu/p;

    iget v5, v5, Lu/p;->a:I

    if-ne v5, v8, :cond_4c

    goto :goto_34

    :cond_4c
    add-int/lit8 v6, v6, 0x1

    move/from16 v5, v53

    goto :goto_33

    :cond_4d
    const/16 v46, 0x0

    :goto_34
    check-cast v46, Lu/p;

    goto :goto_35

    :cond_4e
    move-object/from16 v52, v6

    const/16 v46, 0x0

    :goto_35
    if-nez v46, :cond_50

    if-nez v14, :cond_4f

    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    :cond_4f
    invoke-virtual {v7, v8, v0, v1}, Lu/l;->a(IJ)Lu/p;

    move-result-object v5

    invoke-interface {v14, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_50
    if-eq v8, v2, :cond_52

    add-int/lit8 v8, v8, 0x1

    move/from16 v5, v21

    move-object/from16 v6, v52

    goto :goto_32

    :cond_51
    move/from16 v21, v5

    move-object/from16 v52, v6

    move-object/from16 v14, v46

    :cond_52
    iget v2, v13, Lu/p;->m:I

    iget v5, v11, Lu/o;->l:I

    sub-int/2addr v5, v2

    iget v2, v13, Lu/p;->n:I

    sub-int/2addr v5, v2

    int-to-float v2, v5

    sub-float/2addr v2, v10

    const/4 v5, 0x0

    cmpl-float v5, v2, v5

    if-lez v5, :cond_5b

    iget v5, v13, Lu/p;->a:I

    const/4 v6, 0x1

    add-int/2addr v5, v6

    move-object v13, v14

    const/4 v6, 0x0

    :goto_36
    if-ge v5, v4, :cond_5d

    int-to-float v8, v6

    cmpg-float v8, v8, v2

    if-gez v8, :cond_5d

    if-gt v5, v3, :cond_55

    invoke-virtual {v9}, Lr2/j;->a()I

    move-result v8

    const/4 v11, 0x0

    :goto_37
    if-ge v11, v8, :cond_54

    invoke-virtual {v9, v11}, Lr2/j;->get(I)Ljava/lang/Object;

    move-result-object v14

    move/from16 v46, v2

    move-object v2, v14

    check-cast v2, Lu/p;

    iget v2, v2, Lu/p;->a:I

    if-ne v2, v5, :cond_53

    goto :goto_38

    :cond_53
    add-int/lit8 v11, v11, 0x1

    move/from16 v2, v46

    goto :goto_37

    :cond_54
    move/from16 v46, v2

    const/4 v14, 0x0

    :goto_38
    check-cast v14, Lu/p;

    goto :goto_3b

    :cond_55
    move/from16 v46, v2

    if-eqz v13, :cond_58

    invoke-interface {v13}, Ljava/util/List;->size()I

    move-result v2

    const/4 v8, 0x0

    :goto_39
    if-ge v8, v2, :cond_57

    invoke-interface {v13, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    move-object v14, v11

    check-cast v14, Lu/p;

    iget v14, v14, Lu/p;->a:I

    if-ne v14, v5, :cond_56

    goto :goto_3a

    :cond_56
    add-int/lit8 v8, v8, 0x1

    goto :goto_39

    :cond_57
    const/4 v11, 0x0

    :goto_3a
    move-object v14, v11

    check-cast v14, Lu/p;

    goto :goto_3b

    :cond_58
    const/4 v14, 0x0

    :goto_3b
    if-eqz v14, :cond_59

    add-int/lit8 v5, v5, 0x1

    iget v2, v14, Lu/p;->o:I

    :goto_3c
    add-int/2addr v6, v2

    move/from16 v2, v46

    goto :goto_36

    :cond_59
    if-nez v13, :cond_5a

    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    :cond_5a
    invoke-virtual {v7, v5, v0, v1}, Lu/l;->a(IJ)Lu/p;

    move-result-object v2

    invoke-interface {v13, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v5, v5, 0x1

    invoke-static {v13}, Lr2/l;->N(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lu/p;

    iget v2, v2, Lu/p;->o:I

    goto :goto_3c

    :cond_5b
    move-object v13, v14

    goto :goto_3d

    :cond_5c
    move/from16 v21, v5

    move-object/from16 v52, v6

    move/from16 v50, v8

    move-object/from16 v46, v13

    move-object/from16 v13, v46

    :cond_5d
    :goto_3d
    if-eqz v13, :cond_5e

    invoke-static {v13}, Lr2/l;->N(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lu/p;

    iget v2, v2, Lu/p;->a:I

    if-le v2, v3, :cond_5e

    invoke-static {v13}, Lr2/l;->N(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lu/p;

    iget v3, v2, Lu/p;->a:I

    :cond_5e
    invoke-interface {v12}, Ljava/util/List;->size()I

    move-result v2

    const/4 v5, 0x0

    :goto_3e
    if-ge v5, v2, :cond_61

    invoke-interface {v12, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    move-result v6

    if-le v6, v3, :cond_60

    if-nez v13, :cond_5f

    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    :cond_5f
    invoke-virtual {v7, v6, v0, v1}, Lu/l;->a(IJ)Lu/p;

    move-result-object v6

    invoke-interface {v13, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_60
    add-int/lit8 v5, v5, 0x1

    goto :goto_3e

    :cond_61
    if-nez v13, :cond_62

    move-object/from16 v14, v22

    goto :goto_3f

    :cond_62
    move-object v14, v13

    :goto_3f
    invoke-interface {v14}, Ljava/util/List;->size()I

    move-result v0

    move/from16 v13, v45

    const/4 v12, 0x0

    :goto_40
    if-ge v12, v0, :cond_63

    invoke-interface {v14, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lu/p;

    iget v1, v1, Lu/p;->p:I

    invoke-static {v13, v1}, Ljava/lang/Math;->max(II)I

    move-result v13

    add-int/lit8 v12, v12, 0x1

    goto :goto_40

    :cond_63
    invoke-virtual {v9}, Lr2/j;->first()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v15, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_64

    invoke-interface/range {v52 .. v52}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_64

    invoke-interface {v14}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_64

    const/4 v12, 0x1

    goto :goto_41

    :cond_64
    const/4 v12, 0x0

    :goto_41
    if-eqz v31, :cond_65

    move v2, v13

    move-wide/from16 v0, v40

    goto :goto_42

    :cond_65
    move-wide/from16 v0, v40

    move/from16 v2, v51

    :goto_42
    invoke-static {v2, v0, v1}, Lp3/l;->A(IJ)I

    move-result v8

    if-eqz v31, :cond_66

    move/from16 v13, v51

    :cond_66
    invoke-static {v13, v0, v1}, Lp3/l;->z(IJ)I

    move-result v11

    if-eqz v31, :cond_67

    move v13, v11

    :goto_43
    move/from16 v5, v21

    goto :goto_44

    :cond_67
    move v13, v8

    goto :goto_43

    :goto_44
    invoke-static {v13, v5}, Ljava/lang/Math;->min(II)I

    move-result v2

    move/from16 v6, v51

    if-ge v6, v2, :cond_68

    const/4 v2, 0x1

    goto :goto_45

    :cond_68
    const/4 v2, 0x0

    :goto_45
    if-eqz v2, :cond_6a

    if-nez v20, :cond_69

    goto :goto_46

    :cond_69
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "non-zero itemsScrollOffset"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_6a
    :goto_46
    new-instance v3, Ljava/util/ArrayList;

    invoke-virtual {v9}, Lr2/j;->a()I

    move-result v21

    invoke-interface/range {v52 .. v52}, Ljava/util/List;->size()I

    move-result v22

    add-int v22, v22, v21

    invoke-interface {v14}, Ljava/util/List;->size()I

    move-result v21

    move/from16 v40, v4

    add-int v4, v21, v22

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    if-eqz v2, :cond_77

    invoke-interface/range {v52 .. v52}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_76

    invoke-interface {v14}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_76

    invoke-virtual {v9}, Lr2/j;->a()I

    move-result v14

    new-array v4, v14, [I

    const/4 v2, 0x0

    :goto_47
    if-ge v2, v14, :cond_6c

    if-nez v19, :cond_6b

    move-object/from16 v21, v3

    move v3, v2

    goto :goto_48

    :cond_6b
    sub-int v20, v14, v2

    const/16 v21, 0x1

    add-int/lit8 v20, v20, -0x1

    move-object/from16 v21, v3

    move/from16 v3, v20

    :goto_48
    invoke-virtual {v9, v3}, Lr2/j;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lu/p;

    iget v3, v3, Lu/p;->n:I

    aput v3, v4, v2

    add-int/lit8 v2, v2, 0x1

    move-object/from16 v3, v21

    goto :goto_47

    :cond_6c
    move-object/from16 v21, v3

    new-array v3, v14, [I

    const/4 v2, 0x0

    :goto_49
    if-ge v2, v14, :cond_6d

    const/16 v20, 0x0

    aput v20, v3, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_49

    :cond_6d
    if-eqz v31, :cond_6f

    move-object/from16 v2, v42

    if-eqz v2, :cond_6e

    move/from16 v41, v10

    move-object/from16 v10, v29

    invoke-interface {v2, v13, v10, v4, v3}, Lt/g;->c(ILs0/J;[I[I)V

    move-wide/from16 v45, v0

    move-object/from16 v20, v3

    move/from16 v54, v5

    move/from16 v51, v6

    move-object/from16 v42, v10

    move-object/from16 v29, v15

    move-wide/from16 v0, v16

    move-object/from16 v15, v21

    move-object/from16 v21, v25

    move/from16 v10, v40

    move-object/from16 v40, v7

    goto :goto_4a

    :cond_6e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    move-object/from16 v1, v43

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_6f
    move/from16 v41, v10

    move-object/from16 v10, v29

    if-eqz v24, :cond_75

    move-object/from16 v2, v24

    move-object/from16 v20, v3

    move-object/from16 v29, v15

    move-object/from16 v15, v21

    move-object/from16 v21, v25

    move-object v3, v10

    move-wide/from16 v45, v0

    move-object/from16 v42, v10

    move-wide/from16 v0, v16

    move/from16 v10, v40

    move-object/from16 v16, v4

    move v4, v13

    move/from16 v54, v5

    move-object/from16 v5, v16

    move/from16 v51, v6

    move-object/from16 v6, v18

    move-object/from16 v40, v7

    move-object/from16 v7, v20

    invoke-interface/range {v2 .. v7}, Lt/e;->b(Ls0/J;I[ILP0/k;[I)V

    :goto_4a
    if-nez v19, :cond_70

    new-instance v2, LK2/d;

    add-int/lit8 v3, v14, -0x1

    const/4 v4, 0x0

    const/4 v5, 0x1

    invoke-direct {v2, v4, v3, v5}, LK2/b;-><init>(III)V

    goto :goto_4b

    :cond_70
    const/4 v4, 0x0

    const/4 v5, 0x1

    new-instance v2, LK2/d;

    add-int/lit8 v3, v14, -0x1

    invoke-direct {v2, v4, v3, v5}, LK2/b;-><init>(III)V

    iget v3, v2, LK2/b;->f:I

    neg-int v3, v3

    new-instance v5, LK2/b;

    iget v2, v2, LK2/b;->e:I

    invoke-direct {v5, v2, v4, v3}, LK2/b;-><init>(III)V

    move-object v2, v5

    :goto_4b
    iget v3, v2, LK2/b;->d:I

    iget v4, v2, LK2/b;->e:I

    iget v2, v2, LK2/b;->f:I

    if-lez v2, :cond_71

    if-le v3, v4, :cond_72

    :cond_71
    if-gez v2, :cond_7a

    if-gt v4, v3, :cond_7a

    :cond_72
    :goto_4c
    aget v5, v20, v3

    if-nez v19, :cond_73

    move v6, v3

    const/4 v7, 0x1

    goto :goto_4d

    :cond_73
    sub-int v6, v14, v3

    const/4 v7, 0x1

    sub-int/2addr v6, v7

    :goto_4d
    invoke-virtual {v9, v6}, Lr2/j;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lu/p;

    if-eqz v19, :cond_74

    sub-int v5, v13, v5

    iget v7, v6, Lu/p;->n:I

    sub-int/2addr v5, v7

    :cond_74
    invoke-virtual {v6, v5, v8, v11}, Lu/p;->c(III)V

    invoke-virtual {v15, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eq v3, v4, :cond_7a

    add-int/2addr v3, v2

    goto :goto_4c

    :cond_75
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "null horizontalArrangement when isVertical == false"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_76
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "no extra items"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_77
    move-wide/from16 v45, v0

    move/from16 v54, v5

    move/from16 v51, v6

    move/from16 v41, v10

    move-wide/from16 v0, v16

    move-object/from16 v21, v25

    move-object/from16 v42, v29

    move/from16 v10, v40

    move-object/from16 v40, v7

    move-object/from16 v29, v15

    move-object v15, v3

    invoke-interface/range {v52 .. v52}, Ljava/util/List;->size()I

    move-result v2

    move/from16 v4, v20

    const/4 v3, 0x0

    :goto_4e
    if-ge v3, v2, :cond_78

    move-object/from16 v6, v52

    invoke-interface {v6, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lu/p;

    iget v7, v5, Lu/p;->o:I

    sub-int/2addr v4, v7

    invoke-virtual {v5, v4, v8, v11}, Lu/p;->c(III)V

    invoke-virtual {v15, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    move-object/from16 v52, v6

    goto :goto_4e

    :cond_78
    invoke-virtual {v9}, Lr2/j;->a()I

    move-result v2

    move/from16 v3, v20

    const/4 v4, 0x0

    :goto_4f
    if-ge v4, v2, :cond_79

    invoke-virtual {v9, v4}, Lr2/j;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lu/p;

    invoke-virtual {v5, v3, v8, v11}, Lu/p;->c(III)V

    invoke-virtual {v15, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget v5, v5, Lu/p;->o:I

    add-int/2addr v3, v5

    add-int/lit8 v4, v4, 0x1

    goto :goto_4f

    :cond_79
    invoke-interface {v14}, Ljava/util/List;->size()I

    move-result v2

    const/4 v4, 0x0

    :goto_50
    if-ge v4, v2, :cond_7a

    invoke-interface {v14, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lu/p;

    invoke-virtual {v5, v3, v8, v11}, Lu/p;->c(III)V

    invoke-virtual {v15, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget v5, v5, Lu/p;->o:I

    add-int/2addr v3, v5

    add-int/lit8 v4, v4, 0x1

    goto :goto_50

    :cond_7a
    move-object/from16 v16, v37

    move/from16 v17, v8

    move/from16 v18, v11

    move-object/from16 v19, v15

    move-object/from16 v20, v21

    move-object/from16 v21, v40

    move/from16 v22, v50

    move/from16 v24, v44

    move/from16 v25, v51

    invoke-virtual/range {v16 .. v25}, Landroidx/compose/foundation/lazy/layout/a;->b(IILjava/util/ArrayList;LC/l;Lu/l;ZZII)V

    if-nez v50, :cond_7d

    invoke-virtual/range {v37 .. v37}, Landroidx/compose/foundation/lazy/layout/a;->a()J

    invoke-static {v0, v1, v0, v1}, LP0/j;->a(JJ)Z

    move-result v2

    if-nez v2, :cond_7d

    if-eqz v31, :cond_7b

    move v2, v11

    goto :goto_51

    :cond_7b
    move v2, v8

    :goto_51
    long-to-int v3, v0

    invoke-static {v8, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    move-wide/from16 v4, v45

    invoke-static {v3, v4, v5}, Lp3/l;->A(IJ)I

    move-result v8

    long-to-int v0, v0

    invoke-static {v11, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    invoke-static {v0, v4, v5}, Lp3/l;->z(IJ)I

    move-result v11

    if-eqz v31, :cond_7c

    move v0, v11

    goto :goto_52

    :cond_7c
    move v0, v8

    :goto_52
    if-eq v0, v2, :cond_7d

    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_53
    if-ge v2, v1, :cond_7d

    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lu/p;

    iput v0, v3, Lu/p;->q:I

    add-int/lit8 v2, v2, 0x1

    goto :goto_53

    :cond_7d
    move/from16 v0, v48

    if-lt v0, v10, :cond_7f

    move/from16 v14, v51

    move/from16 v4, v54

    if-le v14, v4, :cond_7e

    goto :goto_54

    :cond_7e
    const/4 v5, 0x0

    goto :goto_55

    :cond_7f
    :goto_54
    const/4 v5, 0x1

    :goto_55
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    new-instance v2, LS/h;

    move-object/from16 v14, v35

    iget-object v3, v14, Lu/w;->v:LJ/c0;

    move/from16 v6, v50

    const/4 v4, 0x0

    invoke-direct {v2, v15, v4, v6, v3}, LS/h;-><init>(Ljava/util/ArrayList;Lu/p;ZLJ/c0;)V

    move-object/from16 v3, v34

    invoke-virtual {v3, v0, v1, v2}, Lu/k;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, Ls0/I;

    if-eqz v12, :cond_80

    goto :goto_58

    :cond_80
    new-instance v0, Ljava/util/ArrayList;

    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v12, 0x0

    :goto_56
    if-ge v12, v1, :cond_84

    invoke-virtual {v15, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lu/p;

    iget v4, v3, Lu/p;->a:I

    invoke-virtual {v9}, Lr2/j;->first()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lu/p;

    iget v6, v6, Lu/p;->a:I

    if-lt v4, v6, :cond_83

    invoke-virtual {v9}, Lr2/j;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_82

    iget-object v4, v9, Lr2/j;->e:[Ljava/lang/Object;

    iget v6, v9, Lr2/j;->d:I

    invoke-static {v9}, Lr2/m;->t(Ljava/util/List;)I

    move-result v8

    add-int/2addr v8, v6

    invoke-virtual {v9, v8}, Lr2/j;->m(I)I

    move-result v6

    aget-object v4, v4, v6

    check-cast v4, Lu/p;

    iget v4, v4, Lu/p;->a:I

    iget v3, v3, Lu/p;->a:I

    if-le v3, v4, :cond_81

    goto :goto_57

    :cond_81
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_57

    :cond_82
    new-instance v0, Ljava/util/NoSuchElementException;

    const-string v1, "ArrayDeque is empty."

    invoke-direct {v0, v1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_83
    :goto_57
    add-int/lit8 v12, v12, 0x1

    goto :goto_56

    :cond_84
    move-object v15, v0

    :goto_58
    if-eqz v31, :cond_85

    move-object/from16 v18, v27

    goto :goto_59

    :cond_85
    move-object/from16 v18, v26

    :goto_59
    new-instance v21, Lu/o;

    move-object/from16 v2, v21

    move-object/from16 v0, v40

    iget-wide v12, v0, Lu/l;->c:J

    move-object/from16 v3, v29

    move/from16 v4, v44

    move/from16 v6, v41

    move/from16 v8, v49

    move/from16 v9, v47

    move v1, v10

    move-object/from16 v0, v42

    move-object/from16 v10, v33

    move-object v11, v0

    move-object v0, v14

    move-object v14, v15

    move/from16 v15, v36

    move/from16 v16, v39

    move/from16 v17, v1

    move/from16 v19, v28

    move/from16 v20, v30

    invoke-direct/range {v2 .. v20}, Lu/o;-><init>(Lu/p;IZFLs0/I;FZLV2/c;LP0/b;JLjava/util/List;IIILr/T;II)V

    goto/16 :goto_1a

    :goto_5a
    invoke-interface/range {v38 .. v38}, Ls0/o;->w()Z

    move-result v2

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v2, v3}, Lu/w;->f(Lu/o;ZZ)V

    return-object v1

    :cond_86
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "negative currentFirstItemScrollOffset"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_87
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "invalid afterContentPadding"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_88
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "invalid beforeContentPadding"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :goto_5b
    invoke-static {v2, v4, v3}, LT/u;->f(LT/i;LT/i;LD2/c;)V

    throw v0

    :cond_89
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "null horizontalAlignment when isVertical == false"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
