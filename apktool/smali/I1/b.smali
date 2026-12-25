.class public final synthetic LI1/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    iput p1, p0, LI1/b;->d:I

    iput-object p2, p0, LI1/b;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 45

    move-object/from16 v1, p0

    const v4, 0x3f666666    # 0.9f

    const v5, 0x3f0ccccd    # 0.55f

    const v6, 0x3ee66666    # 0.45f

    const/high16 v7, 0x3f800000    # 1.0f

    const/high16 v8, 0x3f000000    # 0.5f

    const/high16 v9, 0x3e800000    # 0.25f

    const v10, 0x3f19999a    # 0.6f

    const v11, 0x409ccccd    # 4.9f

    const-string v12, "$this$Canvas"

    const-string v13, ": "

    const/4 v15, 0x0

    const/4 v0, 0x1

    sget-object v16, Lq2/y;->a:Lq2/y;

    iget-object v2, v1, LI1/b;->e:Ljava/lang/Object;

    iget v3, v1, LI1/b;->d:I

    packed-switch v3, :pswitch_data_0

    move-object/from16 v0, p1

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    check-cast v2, Ld3/O;

    iget-object v4, v2, Ld3/O;->e:[Ljava/lang/String;

    aget-object v4, v4, v0

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ld3/O;->k(I)Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object v0

    invoke-interface {v0}, Lkotlinx/serialization/descriptors/SerialDescriptor;->b()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    move-object/from16 v0, p1

    check-cast v0, Lb3/a;

    const-string v3, "$this$buildSerialDescriptor"

    invoke-static {v3, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v2, Ld3/L;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object v16

    :pswitch_1
    move-object/from16 v0, p1

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    check-cast v2, Lb3/f;

    iget-object v4, v2, Lb3/f;->e:[Ljava/lang/String;

    aget-object v4, v4, v0

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v2, Lb3/f;->f:[Lkotlinx/serialization/descriptors/SerialDescriptor;

    aget-object v0, v2, v0

    invoke-interface {v0}, Lkotlinx/serialization/descriptors/SerialDescriptor;->b()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_2
    move-object/from16 v0, p1

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    check-cast v2, LD2/c;

    invoke-interface {v2, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v16

    :pswitch_3
    move-object/from16 v3, p1

    check-cast v3, LP0/j;

    iget-wide v3, v3, LP0/j;->a:J

    const/16 v5, 0x20

    shr-long/2addr v3, v5

    long-to-int v3, v3

    if-ge v3, v0, :cond_0

    goto :goto_0

    :cond_0
    move v0, v3

    :goto_0
    check-cast v2, LJ/g0;

    invoke-virtual {v2, v0}, LJ/g0;->i(I)V

    return-object v16

    :pswitch_4
    move-object/from16 v3, p1

    check-cast v3, Lcom/ar/music/app/data/LibrarySnapshot;

    const-string v0, "lib"

    invoke-static {v0, v3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v3}, Lcom/ar/music/app/data/LibrarySnapshot;->getLikedTrackIds()Ljava/util/List;

    move-result-object v0

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, Ljava/lang/String;

    move-object v7, v2

    check-cast v7, Ljava/util/Set;

    invoke-interface {v7, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    const/16 v9, 0x1e

    const/4 v10, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-static/range {v3 .. v10}, Lcom/ar/music/app/data/LibrarySnapshot;->copy$default(Lcom/ar/music/app/data/LibrarySnapshot;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/ar/music/app/data/LibrarySnapshot;

    move-result-object v0

    return-object v0

    :pswitch_5
    move-object/from16 v0, p1

    check-cast v0, Le0/d;

    invoke-static {v12, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v2, LJ/f0;

    invoke-virtual {v2}, LJ/f0;->f()F

    move-result v2

    sub-float/2addr v2, v11

    cmpg-float v3, v2, v15

    if-gez v3, :cond_3

    goto/16 :goto_2

    :cond_3
    const v3, 0x3fcccccd    # 1.6f

    rem-float v4, v2, v3

    div-float/2addr v4, v3

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v5

    invoke-static {v5, v6}, Lb0/f;->e(J)F

    move-result v3

    neg-float v5, v3

    mul-float/2addr v5, v10

    mul-float/2addr v4, v3

    const v6, 0x400ccccd    # 2.2f

    mul-float/2addr v4, v6

    add-float/2addr v4, v5

    div-float/2addr v2, v9

    invoke-static {v2}, LG2/a;->K(F)F

    move-result v9

    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    sget-wide v5, Lc0/u;->g:J

    new-instance v10, Lc0/u;

    invoke-direct {v10, v5, v6}, Lc0/u;-><init>(J)V

    new-instance v11, Lq2/i;

    invoke-direct {v11, v2, v10}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    sget-wide v12, Lc0/u;->d:J

    const v8, 0x3e75c28f    # 0.24f

    invoke-static {v8, v12, v13}, Lc0/u;->c(FJ)J

    move-result-wide v12

    new-instance v8, Lc0/u;

    invoke-direct {v8, v12, v13}, Lc0/u;-><init>(J)V

    new-instance v10, Lq2/i;

    invoke-direct {v10, v2, v8}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    new-instance v7, Lc0/u;

    invoke-direct {v7, v5, v6}, Lc0/u;-><init>(J)V

    new-instance v5, Lq2/i;

    invoke-direct {v5, v2, v7}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v11, v10, v5}, [Lq2/i;

    move-result-object v17

    const v2, 0x3eb33333    # 0.35f

    mul-float/2addr v3, v2

    sub-float v2, v4, v3

    invoke-static {v2, v15}, La/a;->P(FF)J

    move-result-wide v18

    add-float/2addr v4, v3

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v2

    invoke-static {v2, v3}, Lb0/f;->b(J)F

    move-result v2

    invoke-static {v4, v2}, La/a;->P(FF)J

    move-result-wide v20

    const/16 v22, 0x8

    invoke-static/range {v17 .. v22}, LI0/E;->p([Lq2/i;JJI)Lc0/C;

    move-result-object v3

    const-wide/16 v6, 0x0

    const/4 v10, 0x0

    const-wide/16 v4, 0x0

    const/16 v11, 0x76

    move-object v2, v0

    move v8, v9

    move-object v9, v10

    move v10, v11

    invoke-static/range {v2 .. v10}, Le0/d;->b0(Le0/d;Lc0/p;JJFLe0/c;I)V

    :goto_2
    return-object v16

    :pswitch_6
    move-object/from16 v3, p1

    check-cast v3, Le0/d;

    invoke-static {v12, v3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v2, LD2/a;

    invoke-interface {v2}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    const v10, 0x3fd9999a    # 1.7f

    sub-float v10, v2, v10

    div-float v12, v10, v6

    invoke-static {v12}, LG2/a;->K(F)F

    move-result v12

    const/high16 v13, 0x40800000    # 4.0f

    sub-float v19, v2, v13

    div-float v19, v19, v8

    invoke-static/range {v19 .. v19}, LG2/a;->K(F)F

    move-result v19

    sub-float v19, v7, v19

    mul-float v12, v12, v19

    cmpl-float v19, v12, v15

    const/high16 v30, 0x3fc00000    # 1.5f

    const v31, 0x3e19999a    # 0.15f

    const/16 v32, 0x0

    if-lez v19, :cond_6

    const/16 v9, 0x118

    int-to-float v9, v9

    invoke-interface {v3, v9}, LP0/b;->E(F)F

    move-result v9

    new-instance v28, Le0/g;

    const-wide/high16 v13, 0x3ff8000000000000L    # 1.5

    double-to-float v13, v13

    invoke-interface {v3, v13}, LP0/b;->E(F)F

    move-result v22

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x1e

    move-object/from16 v19, v28

    invoke-direct/range {v19 .. v24}, Le0/g;-><init>(IIFFI)V

    const-wide v13, 0xffd2d7deL

    invoke-static {v13, v14}, Lc0/p;->d(J)J

    move-result-wide v13

    move/from16 v11, v32

    :goto_3
    const/4 v8, 0x3

    if-ge v11, v8, :cond_6

    int-to-float v8, v11

    mul-float/2addr v8, v6

    sub-float v8, v10, v8

    cmpg-float v19, v8, v15

    if-ltz v19, :cond_5

    rem-float v8, v8, v30

    div-float v8, v8, v30

    const/4 v6, 0x5

    int-to-float v6, v6

    invoke-interface {v3, v6}, LP0/b;->E(F)F

    move-result v6

    mul-float v19, v9, v8

    add-float v22, v19, v6

    cmpg-float v6, v8, v31

    if-gez v6, :cond_4

    div-float v8, v8, v31

    goto :goto_4

    :cond_4
    sub-float v8, v8, v31

    const v6, 0x3f59999a    # 0.85f

    div-float/2addr v8, v6

    sub-float v6, v7, v8

    invoke-static {v6, v15, v7}, LE1/b;->B(FFF)F

    move-result v8

    :goto_4
    invoke-interface {v3}, Le0/d;->W()J

    move-result-wide v23

    mul-float/2addr v8, v5

    mul-float v25, v8, v12

    const/16 v27, 0x60

    move-object/from16 v19, v3

    move-wide/from16 v20, v13

    move-object/from16 v26, v28

    invoke-static/range {v19 .. v27}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    :cond_5
    add-int/2addr v11, v0

    const v6, 0x3ee66666    # 0.45f

    goto :goto_3

    :cond_6
    const v6, 0x402ccccd    # 2.7f

    sub-float v6, v2, v6

    cmpl-float v8, v6, v15

    if-lez v8, :cond_c

    const v8, 0x40b66666    # 5.7f

    cmpg-float v8, v2, v8

    if-gez v8, :cond_c

    div-float v8, v6, v4

    invoke-static {v8}, LG2/a;->K(F)F

    move-result v8

    const v9, 0x3e99999a    # 0.3f

    div-float/2addr v6, v9

    invoke-static {v6}, LG2/a;->K(F)F

    move-result v6

    const v10, 0x40a66666    # 5.2f

    sub-float v10, v2, v10

    const/high16 v11, 0x3f000000    # 0.5f

    div-float/2addr v10, v11

    invoke-static {v10}, LG2/a;->K(F)F

    move-result v10

    sub-float v10, v7, v10

    mul-float/2addr v10, v6

    const v6, 0x409ccccd    # 4.9f

    sub-float v6, v2, v6

    const v11, 0x3ee66666    # 0.45f

    div-float/2addr v6, v11

    invoke-static {v6}, LG2/a;->K(F)F

    move-result v6

    const v11, 0x408ccccd    # 4.4f

    div-float v11, v2, v11

    const v12, 0x40c90fdb

    mul-float/2addr v11, v12

    float-to-double v11, v11

    invoke-static {v11, v12}, Ljava/lang/Math;->sin(D)D

    move-result-wide v11

    double-to-float v11, v11

    const/high16 v12, 0x41600000    # 14.0f

    mul-float/2addr v11, v12

    const/4 v12, 0x4

    new-array v13, v12, [F

    fill-array-data v13, :array_0

    const/high16 v14, 0x41800000    # 16.0f

    new-array v9, v12, [F

    fill-array-data v9, :array_1

    const/16 v12, 0x1c

    int-to-float v12, v12

    invoke-interface {v3, v12}, LP0/b;->E(F)F

    move-result v15

    invoke-interface {v3, v12}, LP0/b;->E(F)F

    move-result v12

    invoke-static {v15, v12}, Lp3/l;->f(FF)J

    move-result-wide v33

    sget-wide v4, Lc0/u;->d:J

    const v12, 0x3e23d70a    # 0.16f

    invoke-static {v12, v4, v5}, Lc0/u;->c(FJ)J

    move-result-wide v0

    new-instance v12, Lc0/u;

    invoke-direct {v12, v0, v1}, Lc0/u;-><init>(J)V

    const v0, 0x3d23d70a    # 0.04f

    invoke-static {v0, v4, v5}, Lc0/u;->c(FJ)J

    move-result-wide v0

    new-instance v4, Lc0/u;

    invoke-direct {v4, v0, v1}, Lc0/u;-><init>(J)V

    filled-new-array {v12, v4}, [Lc0/u;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v20

    const/high16 v0, 0x43c80000    # 400.0f

    invoke-static {v0, v0}, La/a;->P(FF)J

    move-result-wide v24

    new-instance v0, Lc0/C;

    const-wide/16 v22, 0x0

    const/16 v26, 0x0

    const/16 v21, 0x0

    move-object/from16 v19, v0

    invoke-direct/range {v19 .. v26}, Lc0/C;-><init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V

    move/from16 v1, v32

    const/4 v4, 0x4

    :goto_5
    if-ge v1, v4, :cond_b

    rem-int/lit8 v5, v1, 0x2

    if-nez v5, :cond_7

    const/4 v5, 0x1

    goto :goto_6

    :cond_7
    move/from16 v5, v32

    :goto_6
    aget v12, v13, v1

    if-eqz v5, :cond_8

    const/high16 v19, 0x40400000    # 3.0f

    div-float v19, v11, v19

    const/high16 v35, 0x40800000    # 4.0f

    goto :goto_7

    :cond_8
    neg-float v4, v11

    const/high16 v35, 0x40800000    # 4.0f

    div-float v19, v4, v35

    :goto_7
    add-float v12, v12, v19

    invoke-interface {v3, v12}, LP0/b;->E(F)F

    move-result v4

    int-to-float v12, v1

    sub-float v12, v12, v30

    mul-float/2addr v12, v14

    sub-float v19, v8, v7

    const/high16 v20, 0x41e00000    # 28.0f

    mul-float v19, v19, v20

    add-float v19, v19, v12

    if-eqz v5, :cond_9

    const/high16 v12, -0x41800000    # -0.25f

    goto :goto_8

    :cond_9
    const v12, 0x3e99999a    # 0.3f

    :goto_8
    mul-float/2addr v12, v11

    add-float v12, v12, v19

    invoke-interface {v3, v12}, LP0/b;->E(F)F

    move-result v12

    if-eqz v5, :cond_a

    const/high16 v5, 0x42b80000    # 92.0f

    goto :goto_9

    :cond_a
    const/high16 v5, 0x42980000    # 76.0f

    :goto_9
    invoke-interface {v3, v5}, LP0/b;->E(F)F

    move-result v5

    aget v19, v9, v1

    const/high16 v20, 0x3e800000    # 0.25f

    mul-float v21, v11, v20

    add-float v14, v21, v19

    mul-float v19, v8, v10

    mul-float v20, v6, v31

    sub-float v20, v7, v20

    mul-float v36, v20, v19

    invoke-interface {v3}, Le0/d;->W()J

    move-result-wide v19

    invoke-static/range {v19 .. v20}, Lb0/c;->d(J)F

    move-result v19

    add-float v4, v19, v4

    invoke-interface {v3}, Le0/d;->W()J

    move-result-wide v19

    invoke-static/range {v19 .. v20}, Lb0/c;->e(J)F

    move-result v19

    add-float v12, v19, v12

    move/from16 v37, v8

    invoke-static {v4, v12}, La/a;->P(FF)J

    move-result-wide v7

    invoke-interface {v3}, Le0/d;->I()LI0/h;

    move-result-object v15

    move-object/from16 v39, v9

    move/from16 v38, v10

    invoke-virtual {v15}, LI0/h;->o()J

    move-result-wide v9

    invoke-virtual {v15}, LI0/h;->j()Lc0/r;

    move-result-object v19

    invoke-interface/range {v19 .. v19}, Lc0/r;->n()V

    move/from16 v40, v6

    :try_start_0
    iget-object v6, v15, LI0/h;->e:Ljava/lang/Object;

    check-cast v6, LA/G;

    invoke-virtual {v6, v14, v7, v8}, LA/G;->w(FJ)V

    const/high16 v6, 0x40000000    # 2.0f

    div-float v6, v5, v6

    sub-float/2addr v4, v6

    sub-float/2addr v12, v6

    invoke-interface {v3}, Le0/d;->I()LI0/h;

    move-result-object v6

    iget-object v6, v6, LI0/h;->e:Ljava/lang/Object;

    check-cast v6, LA/G;

    invoke-virtual {v6, v4, v12}, LA/G;->B(FF)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-static {v5, v5}, Lp3/d;->m(FF)J

    move-result-wide v6

    const/16 v28, 0x0

    const/16 v29, 0xe2

    const-wide/16 v21, 0x0

    move-object/from16 v19, v3

    move-object/from16 v20, v0

    move-wide/from16 v23, v6

    move-wide/from16 v25, v33

    move/from16 v27, v36

    invoke-static/range {v19 .. v29}, Le0/d;->T(Le0/d;Lc0/p;JJJFLe0/c;I)V

    move-object v8, v13

    sget-wide v13, Lc0/u;->g:J

    move-object/from16 v41, v0

    new-instance v0, Lc0/u;

    invoke-direct {v0, v13, v14}, Lc0/u;-><init>(J)V

    move/from16 v43, v1

    move/from16 v42, v2

    sget-wide v1, Lc0/u;->d:J

    move-object/from16 v44, v8

    const v8, 0x3dcccccd    # 0.1f

    invoke-static {v8, v1, v2}, Lc0/u;->c(FJ)J

    move-result-wide v1

    new-instance v8, Lc0/u;

    invoke-direct {v8, v1, v2}, Lc0/u;-><init>(J)V

    new-instance v1, Lc0/u;

    invoke-direct {v1, v13, v14}, Lc0/u;-><init>(J)V

    filled-new-array {v0, v8, v1}, [Lc0/u;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v20

    invoke-static {v5, v5}, La/a;->P(FF)J

    move-result-wide v24

    new-instance v0, Lc0/C;

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v26, 0x0

    move-object/from16 v19, v0

    invoke-direct/range {v19 .. v26}, Lc0/C;-><init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V

    const/16 v28, 0x0

    const/16 v29, 0xe2

    const-wide/16 v21, 0x0

    move-object/from16 v19, v3

    move-object/from16 v20, v0

    move-wide/from16 v23, v6

    move-wide/from16 v25, v33

    move/from16 v27, v36

    invoke-static/range {v19 .. v29}, Le0/d;->T(Le0/d;Lc0/p;JJJFLe0/c;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-interface {v3}, Le0/d;->I()LI0/h;

    move-result-object v0

    iget-object v0, v0, LI0/h;->e:Ljava/lang/Object;

    check-cast v0, LA/G;

    neg-float v1, v4

    neg-float v2, v12

    invoke-virtual {v0, v1, v2}, LA/G;->B(FF)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-virtual {v15}, LI0/h;->j()Lc0/r;

    move-result-object v0

    invoke-interface {v0}, Lc0/r;->l()V

    invoke-virtual {v15, v9, v10}, LI0/h;->z(J)V

    const/4 v0, 0x1

    add-int/lit8 v1, v43, 0x1

    move/from16 v8, v37

    move/from16 v10, v38

    move-object/from16 v9, v39

    move/from16 v6, v40

    move-object/from16 v0, v41

    move/from16 v2, v42

    move-object/from16 v13, v44

    const/4 v4, 0x4

    const/high16 v7, 0x3f800000    # 1.0f

    const/high16 v14, 0x41800000    # 16.0f

    goto/16 :goto_5

    :catchall_0
    move-exception v0

    goto :goto_a

    :catchall_1
    move-exception v0

    :try_start_3
    invoke-interface {v3}, Le0/d;->I()LI0/h;

    move-result-object v1

    iget-object v1, v1, LI0/h;->e:Ljava/lang/Object;

    check-cast v1, LA/G;

    neg-float v2, v4

    neg-float v3, v12

    invoke-virtual {v1, v2, v3}, LA/G;->B(FF)V

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_a
    invoke-static {v15, v9, v10}, Lm0/a;->j(LI0/h;J)V

    throw v0

    :cond_b
    move/from16 v42, v2

    const v0, 0x3f666666    # 0.9f

    goto :goto_b

    :cond_c
    move/from16 v42, v2

    move v0, v4

    :goto_b
    sub-float v2, v42, v0

    const v0, 0x3ee66666    # 0.45f

    div-float v0, v2, v0

    invoke-static {v0}, LG2/a;->K(F)F

    move-result v0

    const v1, 0x3f866666    # 1.05f

    sub-float v1, v42, v1

    const v4, 0x3f0ccccd    # 0.55f

    div-float/2addr v1, v4

    invoke-static {v1}, LG2/a;->K(F)F

    move-result v1

    const/high16 v4, 0x3f800000    # 1.0f

    sub-float v7, v4, v1

    mul-float v22, v7, v0

    const/4 v0, 0x0

    cmpl-float v1, v22, v0

    if-lez v1, :cond_d

    const v1, 0x3f333333    # 0.7f

    invoke-static {v2, v0, v1}, LE1/b;->B(FFF)F

    move-result v0

    const/16 v2, 0x15

    int-to-float v2, v2

    invoke-interface {v3, v2}, LP0/b;->E(F)F

    move-result v2

    div-float/2addr v0, v1

    float-to-double v0, v0

    const-wide v4, 0x400921fb54442d18L    # Math.PI

    mul-double/2addr v0, v4

    invoke-static {v0, v1}, Ljava/lang/Math;->sin(D)D

    move-result-wide v0

    double-to-float v0, v0

    const v1, 0x3d75c28f    # 0.06f

    mul-float/2addr v0, v1

    const v1, 0x3f70a3d7    # 0.94f

    add-float/2addr v0, v1

    mul-float/2addr v0, v2

    sget-wide v1, Lc0/u;->d:J

    const v4, 0x3f733333    # 0.95f

    invoke-static {v4, v1, v2}, Lc0/u;->c(FJ)J

    move-result-wide v4

    new-instance v6, Lc0/u;

    invoke-direct {v6, v4, v5}, Lc0/u;-><init>(J)V

    const/high16 v4, 0x3e800000    # 0.25f

    invoke-static {v4, v1, v2}, Lc0/u;->c(FJ)J

    move-result-wide v1

    new-instance v4, Lc0/u;

    invoke-direct {v4, v1, v2}, Lc0/u;-><init>(J)V

    sget-wide v1, Lc0/u;->g:J

    new-instance v5, Lc0/u;

    invoke-direct {v5, v1, v2}, Lc0/u;-><init>(J)V

    filled-new-array {v6, v4, v5}, [Lc0/u;

    move-result-object v1

    invoke-static {v1}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v3}, Le0/d;->W()J

    move-result-wide v4

    const/16 v2, 0x8

    invoke-static {v1, v4, v5, v0, v2}, LI0/E;->q(Ljava/util/List;JFI)Lc0/J;

    move-result-object v18

    invoke-interface {v3}, Le0/d;->W()J

    move-result-wide v20

    const/16 v23, 0x70

    move-object/from16 v17, v3

    move/from16 v19, v0

    invoke-static/range {v17 .. v23}, Le0/d;->C(Le0/d;Lc0/N;FJFI)V

    :cond_d
    return-object v16

    :pswitch_7
    move-object/from16 v0, p1

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    check-cast v2, Ljava/util/List;

    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ar/music/app/data/Track;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_8
    move-object/from16 v0, p1

    check-cast v0, Lc0/M;

    const-string v1, "$this$graphicsLayer"

    invoke-static {v1, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v2, Lo/E;

    iget-object v1, v2, Lo/E;->f:LJ/j0;

    invoke-virtual {v1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    invoke-virtual {v0, v1}, Lc0/M;->c(F)V

    return-object v16

    :pswitch_9
    move v0, v6

    const v4, 0x3f733333    # 0.95f

    move-object/from16 v1, p1

    check-cast v1, LZ/d;

    const-string v3, "$this$drawWithCache"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v2, LW1/a;

    iget-wide v5, v2, LW1/a;->m:J

    new-instance v3, Lc0/u;

    invoke-direct {v3, v5, v6}, Lc0/u;-><init>(J)V

    new-instance v5, Lc0/u;

    iget-wide v6, v2, LW1/a;->n:J

    invoke-direct {v5, v6, v7}, Lc0/u;-><init>(J)V

    filled-new-array {v3, v5}, [Lc0/u;

    move-result-object v3

    invoke-static {v3}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    const/16 v5, 0xe

    const/4 v6, 0x0

    invoke-static {v3, v6, v5}, LI0/E;->r(Ljava/util/List;FI)Lc0/C;

    move-result-object v20

    new-instance v3, Lc0/u;

    iget-wide v5, v2, LW1/a;->o:J

    invoke-direct {v3, v5, v6}, Lc0/u;-><init>(J)V

    sget-wide v5, Lc0/u;->g:J

    new-instance v7, Lc0/u;

    invoke-direct {v7, v5, v6}, Lc0/u;-><init>(J)V

    filled-new-array {v3, v7}, [Lc0/u;

    move-result-object v3

    invoke-static {v3}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    iget-object v7, v1, LZ/d;->d:LZ/b;

    invoke-interface {v7}, LZ/b;->b()J

    move-result-wide v7

    invoke-static {v7, v8}, Lb0/f;->e(J)F

    move-result v7

    const v8, 0x3f666666    # 0.9f

    mul-float/2addr v7, v8

    iget-object v8, v1, LZ/d;->d:LZ/b;

    invoke-interface {v8}, LZ/b;->b()J

    move-result-wide v8

    invoke-static {v8, v9}, Lb0/f;->b(J)F

    move-result v8

    const v9, 0x3da3d70a    # 0.08f

    mul-float/2addr v8, v9

    invoke-static {v7, v8}, La/a;->P(FF)J

    move-result-wide v7

    iget-object v11, v1, LZ/d;->d:LZ/b;

    invoke-interface {v11}, LZ/b;->b()J

    move-result-wide v11

    invoke-static {v11, v12}, Lb0/f;->c(J)F

    move-result v11

    const v12, 0x3f1eb852    # 0.62f

    mul-float/2addr v11, v12

    const/16 v12, 0x8

    invoke-static {v3, v7, v8, v11, v12}, LI0/E;->q(Ljava/util/List;JFI)Lc0/J;

    move-result-object v21

    new-instance v3, Lc0/u;

    iget-wide v7, v2, LW1/a;->p:J

    invoke-direct {v3, v7, v8}, Lc0/u;-><init>(J)V

    new-instance v7, Lc0/u;

    invoke-direct {v7, v5, v6}, Lc0/u;-><init>(J)V

    filled-new-array {v3, v7}, [Lc0/u;

    move-result-object v3

    invoke-static {v3}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    iget-object v7, v1, LZ/d;->d:LZ/b;

    invoke-interface {v7}, LZ/b;->b()J

    move-result-wide v7

    invoke-static {v7, v8}, Lb0/f;->e(J)F

    move-result v7

    const v8, 0x3f47ae14    # 0.78f

    mul-float/2addr v7, v8

    iget-object v8, v1, LZ/d;->d:LZ/b;

    invoke-interface {v8}, LZ/b;->b()J

    move-result-wide v11

    invoke-static {v11, v12}, Lb0/f;->b(J)F

    move-result v8

    const v11, 0x3f6b851f    # 0.92f

    mul-float/2addr v8, v11

    invoke-static {v7, v8}, La/a;->P(FF)J

    move-result-wide v7

    iget-object v11, v1, LZ/d;->d:LZ/b;

    invoke-interface {v11}, LZ/b;->b()J

    move-result-wide v11

    invoke-static {v11, v12}, Lb0/f;->c(J)F

    move-result v11

    mul-float/2addr v11, v10

    const/16 v10, 0x8

    invoke-static {v3, v7, v8, v11, v10}, LI0/E;->q(Ljava/util/List;JFI)Lc0/J;

    move-result-object v22

    iget-boolean v2, v2, LW1/a;->a:Z

    if-eqz v2, :cond_e

    const-wide v7, 0xff404248L

    invoke-static {v7, v8}, Lc0/p;->d(J)J

    move-result-wide v7

    goto :goto_c

    :cond_e
    sget-wide v7, Lc0/u;->d:J

    :goto_c
    if-eqz v2, :cond_f

    move v2, v0

    goto :goto_d

    :cond_f
    move v2, v4

    :goto_d
    invoke-static {v2, v7, v8}, Lc0/u;->c(FJ)J

    move-result-wide v2

    new-instance v0, Lc0/u;

    invoke-direct {v0, v2, v3}, Lc0/u;-><init>(J)V

    new-instance v2, Lc0/u;

    invoke-direct {v2, v5, v6}, Lc0/u;-><init>(J)V

    filled-new-array {v0, v2}, [Lc0/u;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    iget-object v2, v1, LZ/d;->d:LZ/b;

    invoke-interface {v2}, LZ/b;->b()J

    move-result-wide v2

    invoke-static {v2, v3}, Lb0/f;->e(J)F

    move-result v2

    mul-float/2addr v2, v9

    iget-object v3, v1, LZ/d;->d:LZ/b;

    invoke-interface {v3}, LZ/b;->b()J

    move-result-wide v3

    invoke-static {v3, v4}, Lb0/f;->b(J)F

    move-result v3

    const v4, 0x3d75c28f    # 0.06f

    mul-float/2addr v3, v4

    invoke-static {v2, v3}, La/a;->P(FF)J

    move-result-wide v2

    iget-object v4, v1, LZ/d;->d:LZ/b;

    invoke-interface {v4}, LZ/b;->b()J

    move-result-wide v4

    invoke-static {v4, v5}, Lb0/f;->c(J)F

    move-result v4

    const v5, 0x3f0ccccd    # 0.55f

    mul-float/2addr v4, v5

    const/16 v5, 0x8

    invoke-static {v0, v2, v3, v4, v5}, LI0/E;->q(Ljava/util/List;JFI)Lc0/J;

    move-result-object v23

    new-instance v0, LV1/C3;

    const/16 v24, 0x3

    move-object/from16 v19, v0

    invoke-direct/range {v19 .. v24}, LV1/C3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    new-instance v2, LA/J;

    const/16 v3, 0xb

    invoke-direct {v2, v3, v0}, LA/J;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v1, v2}, LZ/d;->c(LD2/c;)LA/G;

    move-result-object v0

    return-object v0

    :pswitch_a
    move-object/from16 v0, p1

    check-cast v0, Ljava/io/IOException;

    check-cast v2, LI1/h;

    const/4 v0, 0x1

    iput-boolean v0, v2, LI1/h;->n:Z

    return-object v16

    nop

    :pswitch_data_0
    .packed-switch 0x0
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

    :array_0
    .array-data 4
        -0x3d140000    # -118.0f
        -0x3de80000    # -38.0f
        0x42280000    # 42.0f
        0x42e00000    # 112.0f
    .end array-data

    :array_1
    .array-data 4
        -0x3ea00000    # -14.0f
        0x41100000    # 9.0f
        -0x3f400000    # -6.0f
        0x41800000    # 16.0f
    .end array-data
.end method
