.class public final LA/J;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LA/J;->e:I

    iput-object p2, p0, LA/J;->f:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method

.method public constructor <init>(LG/u;)V
    .locals 1

    const/16 v0, 0x13

    iput v0, p0, LA/J;->e:I

    sget-object v0, Lo/o0;->a:Lo/n0;

    .line 2
    iput-object p1, p0, LA/J;->f:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 40

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    const/high16 v2, 0x3f800000    # 1.0f

    const/4 v4, 0x0

    const/4 v5, 0x0

    iget v7, v1, LA/J;->e:I

    packed-switch v7, :pswitch_data_0

    check-cast v0, Ljava/util/Map$Entry;

    const-string v2, "it"

    invoke-static {v2, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v2, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v2, Lr2/e;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    const-string v5, "(this Map)"

    if-ne v4, v2, :cond_0

    move-object v4, v5

    goto :goto_0

    :cond_0
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    :goto_0
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v4, 0x3d

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v2, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    :goto_1
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v2, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v2, Lr2/a;

    if-ne v0, v2, :cond_2

    const-string v0, "(this Collection)"

    goto :goto_2

    :cond_2
    invoke-static/range {p1 .. p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    :goto_2
    return-object v0

    :pswitch_1
    check-cast v0, Lb0/c;

    iget-wide v2, v0, Lb0/c;->a:J

    iget-object v0, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v0, Lr/w0;

    iget-object v4, v0, Lr/w0;->h:Lr/X;

    iget v5, v0, Lr/w0;->g:I

    invoke-static {v0, v4, v2, v3, v5}, Lr/w0;->a(Lr/w0;Lr/X;JI)J

    move-result-wide v2

    new-instance v0, Lb0/c;

    invoke-direct {v0, v2, v3}, Lb0/c;-><init>(J)V

    return-object v0

    :pswitch_2
    check-cast v0, Ls0/r;

    iget-object v2, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v2, Lr/n0;

    iget-object v2, v2, Lr/n0;->H:Lr/k;

    iput-object v0, v2, Lr/k;->v:Ls0/r;

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_3
    check-cast v0, Lo0/s;

    invoke-static {v0, v5}, Lo0/q;->i(Lo0/s;Z)J

    move-result-wide v2

    invoke-static {v2, v3}, Lb0/c;->d(J)F

    move-result v2

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    iget-object v3, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v3, LD2/e;

    invoke-interface {v3, v0, v2}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, Lo0/s;->a()V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_4
    check-cast v0, Lb0/c;

    iget-wide v2, v0, Lb0/c;->a:J

    new-instance v0, Lq/l;

    invoke-direct {v0, v2, v3}, Lq/l;-><init>(J)V

    iget-object v2, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v2, Lq/n;

    iget-object v2, v2, Lq/n;->a:LJ/j0;

    invoke-virtual {v2, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_5
    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    iget-object v2, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v2, Lp/C0;

    iget-object v3, v2, Lp/C0;->a:LJ/g0;

    invoke-virtual {v3}, LJ/g0;->f()I

    move-result v3

    int-to-float v3, v3

    add-float/2addr v3, v0

    iget v7, v2, Lp/C0;->e:F

    add-float/2addr v3, v7

    iget-object v7, v2, Lp/C0;->d:LJ/g0;

    invoke-virtual {v7}, LJ/g0;->f()I

    move-result v7

    int-to-float v7, v7

    invoke-static {v3, v4, v7}, LE1/b;->B(FFF)F

    move-result v4

    cmpg-float v3, v3, v4

    if-nez v3, :cond_3

    const/4 v5, 0x1

    :cond_3
    iget-object v3, v2, Lp/C0;->a:LJ/g0;

    invoke-virtual {v3}, LJ/g0;->f()I

    move-result v6

    int-to-float v6, v6

    sub-float/2addr v4, v6

    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    move-result v6

    invoke-virtual {v3}, LJ/g0;->f()I

    move-result v7

    add-int/2addr v7, v6

    invoke-virtual {v3, v7}, LJ/g0;->i(I)V

    int-to-float v3, v6

    sub-float v3, v4, v3

    iput v3, v2, Lp/C0;->e:F

    if-nez v5, :cond_4

    move v0, v4

    :cond_4
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    return-object v0

    :pswitch_6
    check-cast v0, Lb0/c;

    iget-wide v2, v0, Lb0/c;->a:J

    iget-object v0, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v0, Lp/w;

    iget-boolean v2, v0, Lp/j;->w:Z

    if-eqz v2, :cond_5

    iget-object v0, v0, Lp/j;->x:LD2/a;

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    :cond_5
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_7
    check-cast v0, LZ/d;

    iget-object v7, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v7, Lp/t;

    iget v8, v7, Lp/t;->t:F

    invoke-virtual {v0}, LZ/d;->a()F

    move-result v9

    mul-float/2addr v9, v8

    cmpl-float v8, v9, v4

    if-ltz v8, :cond_21

    iget-object v8, v0, LZ/d;->d:LZ/b;

    invoke-interface {v8}, LZ/b;->b()J

    move-result-wide v8

    invoke-static {v8, v9}, Lb0/f;->d(J)F

    move-result v8

    cmpl-float v8, v8, v4

    if-lez v8, :cond_21

    iget v8, v7, Lp/t;->t:F

    invoke-static {v8, v4}, LP0/e;->a(FF)Z

    move-result v4

    if-eqz v4, :cond_6

    goto :goto_3

    :cond_6
    iget v2, v7, Lp/t;->t:F

    invoke-virtual {v0}, LZ/d;->a()F

    move-result v4

    mul-float/2addr v4, v2

    float-to-double v8, v4

    invoke-static {v8, v9}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v8

    double-to-float v2, v8

    :goto_3
    iget-object v4, v0, LZ/d;->d:LZ/b;

    invoke-interface {v4}, LZ/b;->b()J

    move-result-wide v8

    invoke-static {v8, v9}, Lb0/f;->d(J)F

    move-result v4

    const/4 v8, 0x2

    int-to-float v8, v8

    div-float/2addr v4, v8

    float-to-double v9, v4

    invoke-static {v9, v10}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v9

    double-to-float v4, v9

    invoke-static {v2, v4}, Ljava/lang/Math;->min(FF)F

    move-result v2

    div-float v4, v2, v8

    invoke-static {v4, v4}, La/a;->P(FF)J

    move-result-wide v16

    iget-object v9, v0, LZ/d;->d:LZ/b;

    invoke-interface {v9}, LZ/b;->b()J

    move-result-wide v9

    invoke-static {v9, v10}, Lb0/f;->e(J)F

    move-result v9

    sub-float/2addr v9, v2

    iget-object v10, v0, LZ/d;->d:LZ/b;

    invoke-interface {v10}, LZ/b;->b()J

    move-result-wide v10

    invoke-static {v10, v11}, Lb0/f;->b(J)F

    move-result v10

    sub-float/2addr v10, v2

    invoke-static {v9, v10}, Lp3/d;->m(FF)J

    move-result-wide v18

    mul-float v12, v2, v8

    iget-object v8, v0, LZ/d;->d:LZ/b;

    invoke-interface {v8}, LZ/b;->b()J

    move-result-wide v8

    invoke-static {v8, v9}, Lb0/f;->d(J)F

    move-result v8

    cmpl-float v8, v12, v8

    if-lez v8, :cond_7

    const/4 v8, 0x1

    goto :goto_4

    :cond_7
    move v8, v5

    :goto_4
    iget-object v9, v7, Lp/t;->v:Lx/d;

    iget-object v10, v0, LZ/d;->d:LZ/b;

    invoke-interface {v10}, LZ/b;->b()J

    move-result-wide v10

    iget-object v13, v0, LZ/d;->d:LZ/b;

    invoke-interface {v13}, LZ/b;->getLayoutDirection()LP0/k;

    move-result-object v13

    invoke-virtual {v9, v10, v11, v13, v0}, Lx/d;->c(JLP0/k;LP0/b;)Lc0/H;

    move-result-object v9

    instance-of v10, v9, Lc0/E;

    if-eqz v10, :cond_17

    iget-object v2, v7, Lp/t;->u:Lc0/p;

    check-cast v9, Lc0/E;

    if-eqz v8, :cond_8

    new-instance v3, LA/w;

    const/16 v4, 0x16

    invoke-direct {v3, v9, v2, v4}, LA/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v3}, LZ/d;->c(LD2/c;)LA/G;

    move-result-object v0

    goto/16 :goto_f

    :cond_8
    instance-of v4, v2, Lc0/S;

    if-eqz v4, :cond_a

    move-object v4, v2

    check-cast v4, Lc0/S;

    iget-wide v10, v4, Lc0/S;->e:J

    new-instance v4, Lc0/l;

    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v13, 0x1d

    const/4 v14, 0x5

    if-lt v8, v13, :cond_9

    sget-object v8, Lc0/m;->a:Lc0/m;

    invoke-virtual {v8, v10, v11, v14}, Lc0/m;->a(JI)Landroid/graphics/BlendModeColorFilter;

    move-result-object v8

    goto :goto_5

    :cond_9
    new-instance v8, Landroid/graphics/PorterDuffColorFilter;

    invoke-static {v10, v11}, Lc0/p;->F(J)I

    move-result v13

    invoke-static {v14}, Lc0/p;->I(I)Landroid/graphics/PorterDuff$Mode;

    move-result-object v15

    invoke-direct {v8, v13, v15}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    :goto_5
    invoke-direct {v4, v10, v11, v14, v8}, Lc0/l;-><init>(JILandroid/graphics/ColorFilter;)V

    const/4 v8, 0x1

    goto :goto_6

    :cond_a
    move v8, v5

    const/4 v4, 0x0

    :goto_6
    iget-object v10, v9, Lc0/E;->a:Lc0/i;

    invoke-virtual {v10}, Lc0/i;->e()Lb0/d;

    move-result-object v15

    iget-object v11, v7, Lp/t;->s:Lp/q;

    if-nez v11, :cond_b

    new-instance v11, Lp/q;

    invoke-direct {v11}, Lp/q;-><init>()V

    iput-object v11, v7, Lp/t;->s:Lp/q;

    :cond_b
    iget-object v11, v7, Lp/t;->s:Lp/q;

    invoke-static {v11}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v13, v11, Lp/q;->d:Lc0/I;

    if-nez v13, :cond_c

    invoke-static {}, Lc0/p;->h()Lc0/i;

    move-result-object v13

    iput-object v13, v11, Lp/q;->d:Lc0/I;

    :cond_c
    move-object v14, v13

    move-object v11, v14

    check-cast v11, Lc0/i;

    invoke-virtual {v11}, Lc0/i;->i()V

    invoke-static {v14, v15}, Lc0/I;->a(Lc0/I;Lb0/d;)V

    invoke-virtual {v11, v11, v10, v5}, Lc0/i;->h(Lc0/I;Lc0/I;I)Z

    new-instance v13, LE2/w;

    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v15}, Lb0/d;->c()F

    move-result v10

    float-to-double v10, v10

    invoke-static {v10, v11}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v10

    double-to-float v10, v10

    float-to-int v10, v10

    invoke-virtual {v15}, Lb0/d;->b()F

    move-result v11

    move-object/from16 p1, v4

    float-to-double v3, v11

    invoke-static {v3, v4}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v3

    double-to-float v3, v3

    float-to-int v3, v3

    invoke-static {v10, v3}, Lp3/d;->f(II)J

    move-result-wide v18

    iget-object v3, v7, Lp/t;->s:Lp/q;

    invoke-static {v3}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v4, v3, Lp/q;->a:Lc0/g;

    iget-object v7, v3, Lp/q;->b:Lc0/r;

    if-eqz v4, :cond_d

    invoke-virtual {v4}, Lc0/g;->a()I

    move-result v10

    new-instance v11, Lc0/B;

    invoke-direct {v11, v10}, Lc0/B;-><init>(I)V

    goto :goto_7

    :cond_d
    const/4 v11, 0x0

    :goto_7
    if-nez v11, :cond_e

    move v10, v5

    goto :goto_8

    :cond_e
    iget v10, v11, Lc0/B;->a:I

    invoke-static {v10, v5}, Lc0/B;->a(II)Z

    move-result v10

    :goto_8
    if-nez v10, :cond_12

    if-eqz v4, :cond_f

    invoke-virtual {v4}, Lc0/g;->a()I

    move-result v10

    new-instance v11, Lc0/B;

    invoke-direct {v11, v10}, Lc0/B;-><init>(I)V

    goto :goto_9

    :cond_f
    const/4 v11, 0x0

    :goto_9
    if-nez v11, :cond_10

    :goto_a
    move v10, v5

    goto :goto_b

    :cond_10
    iget v10, v11, Lc0/B;->a:I

    if-eq v8, v10, :cond_11

    goto :goto_a

    :cond_11
    const/4 v10, 0x1

    :goto_b
    if-eqz v10, :cond_13

    :cond_12
    const/4 v5, 0x1

    :cond_13
    if-eqz v4, :cond_14

    if-eqz v7, :cond_14

    iget-object v10, v0, LZ/d;->d:LZ/b;

    invoke-interface {v10}, LZ/b;->b()J

    move-result-wide v10

    invoke-static {v10, v11}, Lb0/f;->e(J)F

    move-result v10

    iget-object v11, v4, Lc0/g;->a:Landroid/graphics/Bitmap;

    invoke-virtual {v11}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v6

    int-to-float v6, v6

    cmpl-float v6, v10, v6

    if-gtz v6, :cond_14

    iget-object v6, v0, LZ/d;->d:LZ/b;

    invoke-interface {v6}, LZ/b;->b()J

    move-result-wide v16

    invoke-static/range {v16 .. v17}, Lb0/f;->b(J)F

    move-result v6

    invoke-virtual {v11}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v10

    int-to-float v10, v10

    cmpl-float v6, v6, v10

    if-gtz v6, :cond_14

    if-nez v5, :cond_15

    :cond_14
    const/16 v4, 0x20

    shr-long v4, v18, v4

    long-to-int v4, v4

    const-wide v5, 0xffffffffL

    and-long v5, v18, v5

    long-to-int v5, v5

    invoke-static {v4, v5, v8}, Lc0/p;->f(III)Lc0/g;

    move-result-object v4

    iput-object v4, v3, Lp/q;->a:Lc0/g;

    invoke-static {v4}, Lc0/p;->a(Lc0/g;)Lc0/c;

    move-result-object v7

    iput-object v7, v3, Lp/q;->b:Lc0/r;

    :cond_15
    iget-object v5, v3, Lp/q;->c:Le0/b;

    if-nez v5, :cond_16

    new-instance v5, Le0/b;

    invoke-direct {v5}, Le0/b;-><init>()V

    iput-object v5, v3, Lp/q;->c:Le0/b;

    :cond_16
    invoke-static/range {v18 .. v19}, Lp3/d;->R(J)J

    move-result-wide v10

    iget-object v3, v0, LZ/d;->d:LZ/b;

    invoke-interface {v3}, LZ/b;->getLayoutDirection()LP0/k;

    move-result-object v3

    iget-object v6, v5, Le0/b;->d:Le0/a;

    iget-object v8, v6, Le0/a;->a:LP0/b;

    move-object/from16 v16, v14

    iget-object v14, v6, Le0/a;->b:LP0/k;

    move-object/from16 v17, v14

    iget-object v14, v6, Le0/a;->c:Lc0/r;

    move-object/from16 v21, v13

    move-object/from16 v20, v14

    iget-wide v13, v6, Le0/a;->d:J

    iput-object v0, v6, Le0/a;->a:LP0/b;

    iput-object v3, v6, Le0/a;->b:LP0/k;

    iput-object v7, v6, Le0/a;->c:Lc0/r;

    iput-wide v10, v6, Le0/a;->d:J

    invoke-interface {v7}, Lc0/r;->n()V

    sget-wide v28, Lc0/u;->b:J

    const-wide/16 v30, 0x0

    const/16 v34, 0x3a

    move-object/from16 v27, v5

    move-wide/from16 v32, v10

    invoke-static/range {v27 .. v34}, Le0/d;->N(Le0/d;JJJI)V

    iget v3, v15, Lb0/d;->a:F

    neg-float v3, v3

    iget v10, v15, Lb0/d;->b:F

    neg-float v11, v10

    iget-object v10, v5, Le0/b;->e:LI0/h;

    move-wide/from16 v22, v13

    iget-object v13, v10, LI0/h;->e:Ljava/lang/Object;

    check-cast v13, LA/G;

    invoke-virtual {v13, v3, v11}, LA/G;->B(FF)V

    :try_start_0
    iget-object v14, v9, Lc0/E;->a:Lc0/i;

    new-instance v24, Le0/g;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    const/4 v13, 0x0

    const/16 v25, 0x0

    const/16 v27, 0x1e

    const/16 v28, 0x0

    move-object/from16 v9, v24

    move-object/from16 v29, v10

    move v10, v13

    move v13, v11

    move/from16 v11, v25

    move/from16 v38, v13

    move-object/from16 v35, v21

    move-wide/from16 v36, v22

    move/from16 v13, v28

    move-object/from16 v21, v14

    move-object/from16 v1, v20

    move-object/from16 v39, v17

    move-object/from16 v17, v15

    move-object/from16 v15, v39

    move/from16 v14, v27

    :try_start_1
    invoke-direct/range {v9 .. v14}, Le0/g;-><init>(IIFFI)V

    const/16 v25, 0x34

    const/16 v23, 0x0

    move-object/from16 v20, v5

    move-object/from16 v22, v2

    invoke-static/range {v20 .. v25}, Le0/d;->d0(Le0/d;Lc0/I;Lc0/p;FLe0/g;I)V

    invoke-interface {v5}, Le0/d;->b()J

    move-result-wide v9

    invoke-static {v9, v10}, Lb0/f;->e(J)F

    move-result v9

    const/4 v10, 0x1

    int-to-float v10, v10

    add-float/2addr v9, v10

    invoke-interface {v5}, Le0/d;->b()J

    move-result-wide v11

    invoke-static {v11, v12}, Lb0/f;->e(J)F

    move-result v11

    div-float/2addr v9, v11

    invoke-interface {v5}, Le0/d;->b()J

    move-result-wide v11

    invoke-static {v11, v12}, Lb0/f;->b(J)F

    move-result v11

    add-float/2addr v11, v10

    invoke-interface {v5}, Le0/d;->b()J

    move-result-wide v12

    invoke-static {v12, v13}, Lb0/f;->b(J)F

    move-result v10

    div-float/2addr v11, v10

    invoke-interface {v5}, Le0/d;->W()J

    move-result-wide v12

    move-object v10, v15

    invoke-virtual/range {v29 .. v29}, LI0/h;->o()J

    move-result-wide v14

    invoke-virtual/range {v29 .. v29}, LI0/h;->j()Lc0/r;

    move-result-object v20

    invoke-interface/range {v20 .. v20}, Lc0/r;->n()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    move-object/from16 v27, v0

    move-object/from16 v26, v4

    move-object/from16 v4, v29

    :try_start_2
    iget-object v0, v4, LI0/h;->e:Ljava/lang/Object;

    check-cast v0, LA/G;

    invoke-virtual {v0, v9, v11, v12, v13}, LA/G;->x(FFJ)V

    const/16 v25, 0x1c

    const/16 v23, 0x0

    const/16 v24, 0x0

    move-object/from16 v20, v5

    move-object/from16 v21, v16

    move-object/from16 v22, v2

    invoke-static/range {v20 .. v25}, Le0/d;->d0(Le0/d;Lc0/I;Lc0/p;FLe0/g;I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :try_start_3
    invoke-virtual {v4}, LI0/h;->j()Lc0/r;

    move-result-object v0

    invoke-interface {v0}, Lc0/r;->l()V

    invoke-virtual {v4, v14, v15}, LI0/h;->z(J)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    iget-object v0, v4, LI0/h;->e:Ljava/lang/Object;

    check-cast v0, LA/G;

    neg-float v2, v3

    move/from16 v5, v38

    neg-float v3, v5

    invoke-virtual {v0, v2, v3}, LA/G;->B(FF)V

    invoke-interface {v7}, Lc0/r;->l()V

    iput-object v8, v6, Le0/a;->a:LP0/b;

    iput-object v10, v6, Le0/a;->b:LP0/k;

    iput-object v1, v6, Le0/a;->c:Lc0/r;

    move-wide/from16 v0, v36

    iput-wide v0, v6, Le0/a;->d:J

    move-object/from16 v4, v26

    iget-object v0, v4, Lc0/g;->a:Landroid/graphics/Bitmap;

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->prepareToDraw()V

    move-object/from16 v0, v35

    iput-object v4, v0, LE2/w;->d:Ljava/lang/Object;

    new-instance v1, LD0/m;

    move-object/from16 v2, v17

    move-object v15, v1

    move-object/from16 v16, v2

    move-object/from16 v17, v0

    move-object/from16 v20, p1

    invoke-direct/range {v15 .. v20}, LD0/m;-><init>(Lb0/d;LE2/w;JLc0/l;)V

    move-object/from16 v0, v27

    invoke-virtual {v0, v1}, LZ/d;->c(LD2/c;)LA/G;

    move-result-object v0

    goto/16 :goto_f

    :catchall_0
    move-exception v0

    :goto_c
    move/from16 v5, v38

    goto :goto_d

    :catchall_1
    move-exception v0

    move/from16 v5, v38

    :try_start_4
    invoke-virtual {v4}, LI0/h;->j()Lc0/r;

    move-result-object v1

    invoke-interface {v1}, Lc0/r;->l()V

    invoke-virtual {v4, v14, v15}, LI0/h;->z(J)V

    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :catchall_2
    move-exception v0

    goto :goto_d

    :catchall_3
    move-exception v0

    move-object/from16 v4, v29

    goto :goto_c

    :catchall_4
    move-exception v0

    move-object v4, v10

    move v5, v11

    :goto_d
    iget-object v1, v4, LI0/h;->e:Ljava/lang/Object;

    check-cast v1, LA/G;

    neg-float v2, v3

    neg-float v3, v5

    invoke-virtual {v1, v2, v3}, LA/G;->B(FF)V

    throw v0

    :cond_17
    instance-of v1, v9, Lc0/G;

    if-eqz v1, :cond_1c

    iget-object v1, v7, Lp/t;->u:Lc0/p;

    check-cast v9, Lc0/G;

    iget-object v3, v9, Lc0/G;->a:Lb0/e;

    invoke-static {v3}, Lm0/d;->Z(Lb0/e;)Z

    move-result v6

    if-eqz v6, :cond_18

    new-instance v20, Le0/g;

    const/4 v10, 0x0

    const/16 v14, 0x1e

    const/4 v13, 0x0

    const/4 v11, 0x0

    move-object/from16 v9, v20

    move v12, v2

    invoke-direct/range {v9 .. v14}, Le0/g;-><init>(IIFFI)V

    new-instance v5, Lp/s;

    iget-wide v12, v3, Lb0/e;->e:J

    move-object v9, v5

    move v10, v8

    move-object v11, v1

    move v14, v4

    move v15, v2

    invoke-direct/range {v9 .. v20}, Lp/s;-><init>(ZLc0/p;JFFJJLe0/g;)V

    invoke-virtual {v0, v5}, LZ/d;->c(LD2/c;)LA/G;

    move-result-object v0

    goto/16 :goto_f

    :cond_18
    iget-object v4, v7, Lp/t;->s:Lp/q;

    if-nez v4, :cond_19

    new-instance v4, Lp/q;

    invoke-direct {v4}, Lp/q;-><init>()V

    iput-object v4, v7, Lp/t;->s:Lp/q;

    :cond_19
    iget-object v4, v7, Lp/t;->s:Lp/q;

    invoke-static {v4}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v6, v4, Lp/q;->d:Lc0/I;

    if-nez v6, :cond_1a

    invoke-static {}, Lc0/p;->h()Lc0/i;

    move-result-object v6

    iput-object v6, v4, Lp/q;->d:Lc0/I;

    :cond_1a
    check-cast v6, Lc0/i;

    invoke-virtual {v6}, Lc0/i;->i()V

    invoke-static {v6, v3}, Lc0/I;->b(Lc0/I;Lb0/e;)V

    if-nez v8, :cond_1b

    invoke-static {}, Lc0/p;->h()Lc0/i;

    move-result-object v4

    invoke-virtual {v3}, Lb0/e;->b()F

    move-result v7

    sub-float v12, v7, v2

    invoke-virtual {v3}, Lb0/e;->a()F

    move-result v7

    sub-float v13, v7, v2

    iget-wide v7, v3, Lb0/e;->e:J

    invoke-static {v2, v7, v8}, Ld1/S;->s(FJ)J

    move-result-wide v14

    iget-wide v7, v3, Lb0/e;->f:J

    invoke-static {v2, v7, v8}, Ld1/S;->s(FJ)J

    move-result-wide v16

    iget-wide v7, v3, Lb0/e;->h:J

    invoke-static {v2, v7, v8}, Ld1/S;->s(FJ)J

    move-result-wide v20

    iget-wide v7, v3, Lb0/e;->g:J

    invoke-static {v2, v7, v8}, Ld1/S;->s(FJ)J

    move-result-wide v18

    new-instance v3, Lb0/e;

    move-object v9, v3

    move v10, v2

    move v11, v2

    invoke-direct/range {v9 .. v21}, Lb0/e;-><init>(FFFFJJJJ)V

    invoke-static {v4, v3}, Lc0/I;->b(Lc0/I;Lb0/e;)V

    invoke-virtual {v6, v6, v4, v5}, Lc0/i;->h(Lc0/I;Lc0/I;I)Z

    :cond_1b
    new-instance v2, LA/w;

    const/16 v3, 0x17

    invoke-direct {v2, v6, v1, v3}, LA/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v2}, LZ/d;->c(LD2/c;)LA/G;

    move-result-object v0

    goto :goto_f

    :cond_1c
    instance-of v1, v9, Lc0/F;

    if-eqz v1, :cond_20

    iget-object v1, v7, Lp/t;->u:Lc0/p;

    if-eqz v8, :cond_1d

    const-wide/16 v16, 0x0

    :cond_1d
    move-wide/from16 v24, v16

    if-eqz v8, :cond_1e

    iget-object v3, v0, LZ/d;->d:LZ/b;

    invoke-interface {v3}, LZ/b;->b()J

    move-result-wide v18

    :cond_1e
    move-wide/from16 v26, v18

    if-eqz v8, :cond_1f

    sget-object v2, Le0/f;->b:Le0/f;

    move-object/from16 v22, v2

    goto :goto_e

    :cond_1f
    new-instance v3, Le0/g;

    const/4 v10, 0x0

    const/16 v14, 0x1e

    const/4 v13, 0x0

    const/4 v11, 0x0

    move-object v9, v3

    move v12, v2

    invoke-direct/range {v9 .. v14}, Le0/g;-><init>(IIFFI)V

    move-object/from16 v22, v3

    :goto_e
    new-instance v2, Ln/r;

    const/16 v23, 0x1

    move-object/from16 v20, v2

    move-object/from16 v21, v1

    invoke-direct/range {v20 .. v27}, Ln/r;-><init>(Ljava/lang/Object;Ljava/lang/Object;IJJ)V

    invoke-virtual {v0, v2}, LZ/d;->c(LD2/c;)LA/G;

    move-result-object v0

    goto :goto_f

    :cond_20
    new-instance v0, LB1/c;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0

    :cond_21
    sget-object v1, Lp/r;->f:Lp/r;

    invoke-virtual {v0, v1}, LZ/d;->c(LD2/c;)LA/G;

    move-result-object v0

    :goto_f
    return-object v0

    :pswitch_8
    check-cast v0, Ljava/lang/Throwable;

    move-object/from16 v1, p0

    iget-object v2, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v2, Lo0/A;

    iget-object v3, v2, Lo0/A;->f:LQ2/h;

    if-eqz v3, :cond_22

    invoke-virtual {v3, v0}, LQ2/h;->h(Ljava/lang/Throwable;)Z

    :cond_22
    const/4 v0, 0x0

    iput-object v0, v2, Lo0/A;->f:LQ2/h;

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_9
    check-cast v0, Lo/k;

    iget-object v2, v0, Lo/k;->e:LJ/j0;

    invoke-virtual {v2}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v2

    sget-object v3, Lo/o0;->a:Lo/n0;

    sget-object v3, Lo/Y;->m:Lo/Y;

    iget-object v0, v0, Lo/k;->f:Lo/r;

    invoke-virtual {v3, v0}, Lo/Y;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iget-object v3, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v3, LG/u;

    invoke-virtual {v3, v2, v0}, LG/u;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_a
    check-cast v0, Lo/q;

    iget v3, v0, Lo/q;->b:F

    cmpg-float v5, v3, v4

    if-gez v5, :cond_23

    move v3, v4

    :cond_23
    cmpl-float v5, v3, v2

    if-lez v5, :cond_24

    move v3, v2

    :cond_24
    iget v5, v0, Lo/q;->c:F

    const/high16 v6, -0x41000000    # -0.5f

    cmpg-float v7, v5, v6

    if-gez v7, :cond_25

    move v5, v6

    :cond_25
    const/high16 v7, 0x3f000000    # 0.5f

    cmpl-float v8, v5, v7

    if-lez v8, :cond_26

    move v5, v7

    :cond_26
    iget v8, v0, Lo/q;->d:F

    cmpg-float v9, v8, v6

    if-gez v9, :cond_27

    goto :goto_10

    :cond_27
    move v6, v8

    :goto_10
    cmpl-float v8, v6, v7

    if-lez v8, :cond_28

    goto :goto_11

    :cond_28
    move v7, v6

    :goto_11
    iget v0, v0, Lo/q;->a:F

    cmpg-float v6, v0, v4

    if-gez v6, :cond_29

    goto :goto_12

    :cond_29
    move v4, v0

    :goto_12
    cmpl-float v0, v4, v2

    if-lez v0, :cond_2a

    goto :goto_13

    :cond_2a
    move v2, v4

    :goto_13
    sget-object v0, Ld0/d;->t:Ld0/l;

    invoke-static {v3, v5, v7, v2, v0}, Lc0/p;->b(FFFFLd0/c;)J

    move-result-wide v2

    iget-object v0, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v0, Ld0/c;

    invoke-static {v2, v3, v0}, Lc0/u;->b(JLd0/c;)J

    move-result-wide v2

    new-instance v0, Lc0/u;

    invoke-direct {v0, v2, v3}, Lc0/u;-><init>(J)V

    return-object v0

    :pswitch_b
    iget-object v2, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v2, Ll/y;

    if-ne v0, v2, :cond_2b

    const-string v0, "(this)"

    goto :goto_14

    :cond_2b
    invoke-static/range {p1 .. p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    :goto_14
    return-object v0

    :pswitch_c
    check-cast v0, Li0/C;

    iget-object v2, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v2, Li0/c;

    invoke-virtual {v2, v0}, Li0/c;->g(Li0/C;)V

    iget-object v2, v2, Li0/c;->i:LE2/m;

    if-eqz v2, :cond_2c

    invoke-interface {v2, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2c
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_d
    check-cast v0, Ljava/lang/Throwable;

    iget-object v2, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v2, Lh1/P;

    if-eqz v0, :cond_2d

    iget-object v3, v2, Lh1/P;->g:LG1/q;

    new-instance v4, Lh1/Q;

    invoke-direct {v4, v0}, Lh1/Q;-><init>(Ljava/lang/Throwable;)V

    invoke-virtual {v3, v4}, LG1/q;->b(Lh1/a0;)V

    :cond_2d
    iget-object v0, v2, Lh1/P;->i:Lq2/n;

    iget-object v0, v0, Lq2/n;->e:Ljava/lang/Object;

    sget-object v3, Lq2/v;->a:Lq2/v;

    if-eq v0, v3, :cond_2e

    iget-object v0, v2, Lh1/P;->i:Lq2/n;

    invoke-virtual {v0}, Lq2/n;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj1/i;

    invoke-virtual {v0}, Lj1/i;->close()V

    :cond_2e
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_e
    check-cast v0, Le0/d;

    iget-object v2, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v2, Lf0/b;

    iget-object v3, v2, Lf0/b;->l:Lc0/i;

    iget-boolean v4, v2, Lf0/b;->n:Z

    if-eqz v4, :cond_2f

    iget-boolean v4, v2, Lf0/b;->v:Z

    if-eqz v4, :cond_2f

    if-eqz v3, :cond_2f

    iget-object v2, v2, Lf0/b;->d:LE2/m;

    invoke-interface {v0}, Le0/d;->I()LI0/h;

    move-result-object v4

    invoke-virtual {v4}, LI0/h;->o()J

    move-result-wide v5

    invoke-virtual {v4}, LI0/h;->j()Lc0/r;

    move-result-object v7

    invoke-interface {v7}, Lc0/r;->n()V

    :try_start_5
    iget-object v7, v4, LI0/h;->e:Ljava/lang/Object;

    check-cast v7, LA/G;

    iget-object v7, v7, LA/G;->e:Ljava/lang/Object;

    check-cast v7, LI0/h;

    invoke-virtual {v7}, LI0/h;->j()Lc0/r;

    move-result-object v7

    const/4 v8, 0x1

    invoke-interface {v7, v3, v8}, Lc0/r;->m(Lc0/I;I)V

    invoke-interface {v2, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    invoke-static {v4, v5, v6}, Lm0/a;->j(LI0/h;J)V

    goto :goto_15

    :catchall_5
    move-exception v0

    invoke-static {v4, v5, v6}, Lm0/a;->j(LI0/h;J)V

    throw v0

    :cond_2f
    iget-object v2, v2, Lf0/b;->d:LE2/m;

    invoke-interface {v2, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_15
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_f
    check-cast v0, Lc0/M;

    iget-object v2, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v2, Lc0/Q;

    iget v3, v2, Lc0/Q;->q:F

    invoke-virtual {v0, v3}, Lc0/M;->j(F)V

    iget v3, v2, Lc0/Q;->r:F

    invoke-virtual {v0, v3}, Lc0/M;->k(F)V

    iget v3, v2, Lc0/Q;->s:F

    invoke-virtual {v0, v3}, Lc0/M;->c(F)V

    iget v3, v2, Lc0/Q;->t:F

    invoke-virtual {v0, v3}, Lc0/M;->B(F)V

    iget v3, v2, Lc0/Q;->u:F

    invoke-virtual {v0, v3}, Lc0/M;->F(F)V

    iget v3, v2, Lc0/Q;->v:F

    invoke-virtual {v0, v3}, Lc0/M;->l(F)V

    iget v3, v2, Lc0/Q;->w:F

    iget v4, v0, Lc0/M;->m:F

    cmpg-float v4, v4, v3

    if-nez v4, :cond_30

    goto :goto_16

    :cond_30
    iget v4, v0, Lc0/M;->d:I

    or-int/lit16 v4, v4, 0x100

    iput v4, v0, Lc0/M;->d:I

    iput v3, v0, Lc0/M;->m:F

    :goto_16
    iget v3, v2, Lc0/Q;->x:F

    iget v4, v0, Lc0/M;->n:F

    cmpg-float v4, v4, v3

    if-nez v4, :cond_31

    goto :goto_17

    :cond_31
    iget v4, v0, Lc0/M;->d:I

    or-int/lit16 v4, v4, 0x200

    iput v4, v0, Lc0/M;->d:I

    iput v3, v0, Lc0/M;->n:F

    :goto_17
    iget v3, v2, Lc0/Q;->y:F

    invoke-virtual {v0, v3}, Lc0/M;->i(F)V

    iget v3, v2, Lc0/Q;->z:F

    iget v4, v0, Lc0/M;->p:F

    cmpg-float v4, v4, v3

    if-nez v4, :cond_32

    goto :goto_18

    :cond_32
    iget v4, v0, Lc0/M;->d:I

    or-int/lit16 v4, v4, 0x800

    iput v4, v0, Lc0/M;->d:I

    iput v3, v0, Lc0/M;->p:F

    :goto_18
    iget-wide v3, v2, Lc0/Q;->A:J

    invoke-virtual {v0, v3, v4}, Lc0/M;->z(J)V

    iget-object v3, v2, Lc0/Q;->B:Lc0/P;

    invoke-virtual {v0, v3}, Lc0/M;->u(Lc0/P;)V

    iget-boolean v3, v2, Lc0/Q;->C:Z

    invoke-virtual {v0, v3}, Lc0/M;->e(Z)V

    iget-object v3, v2, Lc0/Q;->D:Lc0/K;

    invoke-virtual {v0, v3}, Lc0/M;->h(Lc0/K;)V

    iget-wide v3, v2, Lc0/Q;->E:J

    invoke-virtual {v0, v3, v4}, Lc0/M;->d(J)V

    iget-wide v3, v2, Lc0/Q;->F:J

    invoke-virtual {v0, v3, v4}, Lc0/M;->v(J)V

    iget v2, v2, Lc0/Q;->G:I

    iget v3, v0, Lc0/M;->t:I

    invoke-static {v3, v2}, Lc0/p;->p(II)Z

    move-result v3

    if-nez v3, :cond_33

    iget v3, v0, Lc0/M;->d:I

    const v4, 0x8000

    or-int/2addr v3, v4

    iput v3, v0, Lc0/M;->d:I

    iput v2, v0, Lc0/M;->t:I

    :cond_33
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_10
    check-cast v0, Lc0/M;

    iget-object v2, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v2, Landroidx/compose/ui/draw/ShadowGraphicsLayerElement;

    iget v3, v2, Landroidx/compose/ui/draw/ShadowGraphicsLayerElement;->a:F

    invoke-virtual {v0}, Lc0/M;->a()F

    move-result v4

    mul-float/2addr v4, v3

    invoke-virtual {v0, v4}, Lc0/M;->l(F)V

    iget-object v3, v2, Landroidx/compose/ui/draw/ShadowGraphicsLayerElement;->b:Lc0/P;

    invoke-virtual {v0, v3}, Lc0/M;->u(Lc0/P;)V

    iget-boolean v3, v2, Landroidx/compose/ui/draw/ShadowGraphicsLayerElement;->c:Z

    invoke-virtual {v0, v3}, Lc0/M;->e(Z)V

    iget-wide v3, v2, Landroidx/compose/ui/draw/ShadowGraphicsLayerElement;->d:J

    invoke-virtual {v0, v3, v4}, Lc0/M;->d(J)V

    iget-wide v2, v2, Landroidx/compose/ui/draw/ShadowGraphicsLayerElement;->e:J

    invoke-virtual {v0, v2, v3}, Lc0/M;->v(J)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_11
    check-cast v0, Lu0/F;

    iget-object v2, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v2, LV1/C3;

    invoke-virtual {v2, v0}, LV1/C3;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, Lu0/F;->c()V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_12
    iget-object v2, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v2, LT/w;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v3, v2, LT/w;->f:LL/d;

    monitor-enter v3

    :try_start_6
    iget-object v2, v2, LT/w;->h:LT/v;

    invoke-static {v2}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v4, v2, LT/v;->b:Ljava/lang/Object;

    invoke-static {v4}, LE2/l;->b(Ljava/lang/Object;)V

    iget v5, v2, LT/v;->d:I

    iget-object v6, v2, LT/v;->c:Ll/x;

    if-nez v6, :cond_34

    new-instance v6, Ll/x;

    invoke-direct {v6}, Ll/x;-><init>()V

    iput-object v6, v2, LT/v;->c:Ll/x;

    iget-object v7, v2, LT/v;->f:Ll/A;

    invoke-virtual {v7, v4, v6}, Ll/A;->i(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_34
    invoke-virtual {v2, v0, v5, v4, v6}, LT/v;->c(Ljava/lang/Object;ILjava/lang/Object;Ll/x;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    monitor-exit v3

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :catchall_6
    move-exception v0

    monitor-exit v3

    throw v0

    :pswitch_13
    iget-object v2, v1, LA/J;->f:Ljava/lang/Object;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    :goto_19
    if-ge v5, v3, :cond_35

    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LD2/c;

    invoke-interface {v4, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v4, 0x1

    add-int/2addr v5, v4

    goto :goto_19

    :cond_35
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_14
    iget-object v2, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v2, LS/i;

    iget-object v2, v2, LS/i;->c:LS/k;

    if-eqz v2, :cond_36

    invoke-interface {v2, v0}, LS/k;->a(Ljava/lang/Object;)Z

    move-result v6

    goto :goto_1a

    :cond_36
    const/4 v6, 0x1

    :goto_1a
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_15
    iget-object v2, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v2, LJ/u;

    invoke-virtual {v2, v0}, LJ/u;->w(Ljava/lang/Object;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_16
    check-cast v0, Ljava/lang/Throwable;

    const-string v2, "Recomposer effect job completed"

    new-instance v3, Ljava/util/concurrent/CancellationException;

    invoke-direct {v3, v2}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    iget-object v2, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v2, LJ/z0;

    iget-object v4, v2, LJ/z0;->b:Ljava/lang/Object;

    monitor-enter v4

    :try_start_7
    iget-object v5, v2, LJ/z0;->c:LQ2/X;

    if-eqz v5, :cond_37

    iget-object v6, v2, LJ/z0;->r:LT2/Q;

    sget-object v7, LJ/t0;->e:LJ/t0;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v8, 0x0

    invoke-virtual {v6, v8, v7}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    sget-object v6, LJ/z0;->v:LT2/Q;

    invoke-interface {v5, v3}, LQ2/X;->b(Ljava/util/concurrent/CancellationException;)V

    iput-object v8, v2, LJ/z0;->o:LQ2/h;

    new-instance v3, LA/w;

    const/4 v6, 0x7

    invoke-direct {v3, v2, v0, v6}, LA/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-interface {v5, v3}, LQ2/X;->i(LD2/c;)LQ2/G;

    goto :goto_1b

    :catchall_7
    move-exception v0

    goto :goto_1c

    :cond_37
    iput-object v3, v2, LJ/z0;->d:Ljava/lang/Throwable;

    iget-object v0, v2, LJ/z0;->r:LT2/Q;

    sget-object v2, LJ/t0;->d:LJ/t0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v3, 0x0

    invoke-virtual {v0, v3, v2}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_7

    :goto_1b
    monitor-exit v4

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :goto_1c
    monitor-exit v4

    throw v0

    :pswitch_17
    check-cast v0, Ljava/lang/Throwable;

    sget-object v0, LJ/D;->e:Landroid/view/Choreographer;

    iget-object v2, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v2, LJ/C;

    invoke-virtual {v0, v2}, Landroid/view/Choreographer;->removeFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_18
    check-cast v0, LI0/J;

    iget-object v4, v0, LI0/J;->b:LI0/y;

    new-instance v8, LI0/J;

    iget v6, v0, LI0/J;->d:I

    iget-object v7, v0, LI0/J;->e:Ljava/lang/Object;

    const/4 v3, 0x0

    iget v5, v0, LI0/J;->c:I

    move-object v2, v8

    invoke-direct/range {v2 .. v7}, LI0/J;-><init>(LI0/l;LI0/y;IILjava/lang/Object;)V

    iget-object v0, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v0, LI0/m;

    invoke-virtual {v0, v8}, LI0/m;->a(LI0/J;)LI0/M;

    move-result-object v0

    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_19
    check-cast v0, Ljava/util/List;

    iget-object v2, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v2, Lv/G;

    invoke-virtual {v2}, Lv/G;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Float;

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const/4 v0, 0x1

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_1a
    check-cast v0, LB0/i;

    iget-object v2, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v2, LB0/f;

    iget v2, v2, LB0/f;->a:I

    invoke-static {v0, v2}, LB0/s;->e(LB0/i;I)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_1b
    check-cast v0, Ljava/lang/Throwable;

    if-eqz v0, :cond_38

    iget-object v0, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v0, Landroid/os/CancellationSignal;

    invoke-virtual {v0}, Landroid/os/CancellationSignal;->cancel()V

    :cond_38
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_1c
    check-cast v0, LJ0/i;

    iget-object v2, v1, LA/J;->f:Ljava/lang/Object;

    check-cast v2, LA/K;

    invoke-virtual {v2, v0}, LA/K;->a(LJ0/i;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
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
.end method
