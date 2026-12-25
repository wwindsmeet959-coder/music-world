.class public final synthetic LR2/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    iput p3, p0, LR2/c;->d:I

    iput-object p1, p0, LR2/c;->e:Ljava/lang/Object;

    iput-object p2, p0, LR2/c;->f:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 87

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    check-cast v0, Le0/d;

    const-string v2, "$this$Canvas"

    invoke-static {v2, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v2

    invoke-static {v2, v3}, Lb0/f;->e(J)F

    move-result v2

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v3

    invoke-static {v3, v4}, Lb0/f;->b(J)F

    move-result v3

    invoke-static {v2, v3}, Ljava/lang/Math;->min(FF)F

    move-result v13

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v2

    invoke-static {v2, v3}, Lb0/f;->e(J)F

    move-result v12

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v2

    invoke-static {v2, v3}, Lb0/f;->b(J)F

    move-result v14

    sub-float v2, v12, v13

    const/high16 v3, 0x40000000    # 2.0f

    div-float v15, v2, v3

    sub-float v2, v14, v13

    div-float v10, v2, v3

    iget-object v2, v1, LR2/c;->e:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v3

    const v4, 0x3eeb851f    # 0.46f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    const v16, 0x3f570a3d    # 0.84f

    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    const v4, 0x3e0f5c29    # 0.14f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    const v4, 0x3d99999a    # 0.075f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    const v4, 0x3d8f5c29    # 0.07f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    const v6, 0x3f6b851f    # 0.92f

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    const v17, 0x3b83126f    # 0.004f

    move-object/from16 p1, v11

    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    move-object/from16 v18, v11

    const v11, 0x3f1eb852    # 0.62f

    move-object/from16 v19, v9

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    const v20, 0x3e99999a    # 0.3f

    invoke-static/range {v20 .. v20}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    const/high16 v20, 0x3f800000    # 1.0f

    move-object/from16 v22, v9

    invoke-static/range {v20 .. v20}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    const v20, 0x3f51eb85    # 0.82f

    move-object/from16 v23, v9

    invoke-static/range {v20 .. v20}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    const/high16 v20, 0x3e800000    # 0.25f

    move-object/from16 v24, v9

    invoke-static/range {v20 .. v20}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    const v20, 0x3dcccccd    # 0.1f

    move-object/from16 v25, v9

    invoke-static/range {v20 .. v20}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    move-object/from16 v26, v9

    const v9, 0x3f4ccccd    # 0.8f

    move-object/from16 v27, v8

    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    const/high16 v28, 0x3f000000    # 0.5f

    invoke-static/range {v28 .. v28}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    move-object/from16 v30, v9

    move-object/from16 v32, v5

    move-object/from16 v33, v8

    const/16 v34, 0x0

    iget-object v5, v1, LR2/c;->f:Ljava/lang/Object;

    check-cast v5, LV1/I;

    const v36, 0x3c03126f    # 0.008f

    const v37, 0x3bc49ba6    # 0.006f

    sparse-switch v3, :sswitch_data_0

    :goto_0
    move-object/from16 v16, v0

    move-object v0, v5

    move v1, v12

    move v8, v14

    move v12, v15

    goto/16 :goto_b

    :sswitch_0
    const-string v3, "horizon"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance v7, LV1/N;

    const/16 v2, 0x13

    invoke-direct {v7, v15, v13, v2}, LV1/N;-><init>(FFI)V

    new-instance v15, LV1/N;

    const/16 v2, 0x14

    invoke-direct {v15, v10, v13, v2}, LV1/N;-><init>(FFI)V

    iget-wide v2, v5, LV1/I;->a:J

    new-instance v10, Lc0/u;

    invoke-direct {v10, v2, v3}, Lc0/u;-><init>(J)V

    new-instance v2, Lc0/u;

    iget-wide v8, v5, LV1/I;->c:J

    invoke-direct {v2, v8, v9}, Lc0/u;-><init>(J)V

    new-instance v3, Lc0/u;

    move-object/from16 p1, v7

    iget-wide v6, v5, LV1/I;->d:J

    invoke-direct {v3, v6, v7}, Lc0/u;-><init>(J)V

    filled-new-array {v10, v2, v3}, [Lc0/u;

    move-result-object v2

    invoke-static {v2}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    const/16 v7, 0x8

    invoke-static {v2, v14, v7}, LI0/E;->r(Ljava/util/List;FI)Lc0/C;

    move-result-object v3

    invoke-static {v12, v14}, Lp3/d;->m(FF)J

    move-result-wide v6

    const/4 v10, 0x0

    const/16 v16, 0x7a

    const-wide/16 v18, 0x0

    const/16 v21, 0x0

    move-object v2, v0

    move-object/from16 v38, v4

    move-object/from16 v39, v5

    move-wide/from16 v4, v18

    move-object/from16 v40, p1

    move-wide/from16 v42, v8

    move-object/from16 v9, v33

    move/from16 v8, v21

    move-object/from16 v48, v9

    move-object/from16 v44, v22

    move-object/from16 v45, v23

    move-object/from16 v46, v24

    move-object/from16 v47, v25

    move-object/from16 v49, v30

    const v31, 0x3f0ccccd    # 0.55f

    move-object v9, v10

    move/from16 v10, v16

    invoke-static/range {v2 .. v10}, Le0/d;->b0(Le0/d;Lc0/p;JJFLe0/c;I)V

    const v2, 0x3e428f5c    # 0.19f

    mul-float v5, v2, v13

    move-object/from16 v9, v40

    move-object/from16 v10, v49

    invoke-virtual {v9, v10}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-static/range {v31 .. v31}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v15, v3}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    invoke-static {v2, v3}, La/a;->P(FF)J

    move-result-wide v6

    const/16 v16, 0x0

    const/16 v18, 0x78

    move-object/from16 v8, v39

    iget-wide v3, v8, LV1/I;->e:J

    const/16 v19, 0x0

    move-object v2, v0

    move-object/from16 v50, v8

    move/from16 v8, v19

    move-object/from16 v51, v9

    move-object/from16 v9, v16

    move-object v1, v10

    move/from16 v10, v18

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    const v2, 0x3e147ae1    # 0.145f

    mul-float v5, v2, v13

    move-object/from16 v10, v51

    invoke-virtual {v10, v1}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-static/range {v31 .. v31}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v15, v3}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    invoke-static {v2, v3}, La/a;->P(FF)J

    move-result-wide v6

    const/4 v9, 0x0

    const/16 v16, 0x78

    move-object/from16 v8, v50

    iget-wide v3, v8, LV1/I;->d:J

    const/16 v18, 0x0

    move-object v2, v0

    move-object/from16 v52, v8

    move/from16 v8, v18

    move-object/from16 v22, v11

    move-object v11, v10

    move/from16 v10, v16

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    move-object/from16 v10, v52

    iget-wide v8, v10, LV1/I;->f:J

    const v7, 0x3f6b851f    # 0.92f

    invoke-static {v7, v8, v9}, Lc0/u;->c(FJ)J

    move-result-wide v3

    mul-float v5, v20, v13

    invoke-virtual {v11, v1}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    invoke-static/range {v31 .. v31}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v15, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-static {v1, v2}, La/a;->P(FF)J

    move-result-wide v6

    const/4 v1, 0x0

    const/16 v16, 0x78

    const/16 v18, 0x0

    move-object v2, v0

    move-wide/from16 v53, v8

    move/from16 v8, v18

    move-object v9, v1

    move-object v1, v10

    move/from16 v10, v16

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    move/from16 v10, v34

    :goto_1
    const/4 v2, 0x5

    if-ge v10, v2, :cond_1

    int-to-float v2, v10

    const v3, 0x3d6147ae    # 0.055f

    mul-float/2addr v3, v2

    const v9, 0x3f19999a    # 0.6f

    add-float/2addr v3, v9

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v15, v3}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    move-wide/from16 v5, v42

    const v7, 0x3f59999a    # 0.85f

    invoke-static {v7, v5, v6}, Lc0/u;->c(FJ)J

    move-result-wide v18

    const/4 v8, 0x0

    invoke-static {v8, v3}, La/a;->P(FF)J

    move-result-wide v20

    mul-float v2, v2, v37

    const v3, 0x3c83126f    # 0.016f

    add-float/2addr v2, v3

    mul-float/2addr v2, v13

    invoke-static {v12, v2}, Lp3/d;->m(FF)J

    move-result-wide v23

    const/16 v16, 0x78

    move-object v2, v0

    move-wide/from16 v3, v18

    move-wide/from16 v55, v5

    move-wide/from16 v5, v20

    move/from16 v20, v13

    move v13, v8

    move-wide/from16 v7, v23

    move/from16 v9, v16

    invoke-static/range {v2 .. v9}, Le0/d;->N(Le0/d;JJJI)V

    add-int/lit8 v10, v10, 0x1

    move/from16 v13, v20

    move-wide/from16 v42, v55

    goto :goto_1

    :cond_1
    move/from16 v20, v13

    move-wide/from16 v55, v42

    const/4 v13, 0x0

    invoke-static {}, Lc0/p;->h()Lc0/i;

    move-result-object v9

    const v2, 0x3f3d70a4    # 0.74f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v15, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-virtual {v9, v13, v2}, Lc0/i;->g(FF)V

    move-object/from16 v8, v47

    invoke-virtual {v11, v8}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v3

    const v2, 0x3f28f5c3    # 0.66f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v15, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v4

    invoke-static/range {v31 .. v31}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v11, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v5

    move-object/from16 v6, v46

    invoke-virtual {v15, v6}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v6

    move-object/from16 v10, v45

    invoke-virtual {v11, v10}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v7

    const v2, 0x3f333333    # 0.7f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v15, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v8

    move-object v2, v9

    invoke-virtual/range {v2 .. v8}, Lc0/i;->d(FFFFFF)V

    invoke-virtual {v9, v12, v14}, Lc0/i;->f(FF)V

    invoke-virtual {v9, v13, v14}, Lc0/i;->f(FF)V

    invoke-virtual {v9}, Lc0/i;->c()V

    move-wide/from16 v3, v55

    const v2, 0x3f59999a    # 0.85f

    invoke-static {v2, v3, v4}, Lc0/u;->c(FJ)J

    move-result-wide v4

    const/4 v6, 0x0

    const/16 v7, 0x3c

    move-object v2, v0

    move-object v3, v9

    invoke-static/range {v2 .. v7}, Le0/d;->n(Le0/d;Lc0/i;JLe0/g;I)V

    invoke-static {}, Lc0/p;->h()Lc0/i;

    move-result-object v3

    const v2, 0x3f547ae1    # 0.83f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v15, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-virtual {v3, v13, v2}, Lc0/i;->g(FF)V

    move-object/from16 v9, v22

    invoke-virtual {v11, v9}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v24

    const v16, 0x3f428f5c    # 0.76f

    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v15, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v25

    move-object/from16 v5, v44

    invoke-virtual {v11, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v26

    const v2, 0x3f666666    # 0.9f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v15, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v27

    invoke-virtual {v11, v10}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v28

    move-object/from16 v9, v48

    invoke-virtual {v15, v9}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v29

    move-object/from16 v23, v3

    invoke-virtual/range {v23 .. v29}, Lc0/i;->d(FFFFFF)V

    invoke-virtual {v3, v12, v14}, Lc0/i;->f(FF)V

    invoke-virtual {v3, v13, v14}, Lc0/i;->f(FF)V

    invoke-virtual {v3}, Lc0/i;->c()V

    const/4 v6, 0x0

    const/16 v7, 0x3c

    iget-wide v4, v1, LV1/I;->a:J

    move-object v2, v0

    invoke-static/range {v2 .. v7}, Le0/d;->n(Le0/d;Lc0/i;JLe0/g;I)V

    move-wide/from16 v9, v53

    const v13, 0x3f19999a    # 0.6f

    invoke-static {v13, v9, v10}, Lc0/u;->c(FJ)J

    move-result-wide v3

    const v1, 0x3da3d70a    # 0.08f

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v11, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v15, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-static {v2, v5}, La/a;->P(FF)J

    move-result-wide v5

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v11, v1}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    const v12, 0x3df5c28f    # 0.12f

    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v15, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-static {v1, v2}, La/a;->P(FF)J

    move-result-wide v7

    mul-float v1, v17, v20

    const/4 v14, 0x0

    const/16 v18, 0x1f0

    move-object v2, v0

    move-wide/from16 v57, v9

    move v9, v1

    move v10, v14

    move-object v1, v11

    move/from16 v11, v18

    invoke-static/range {v2 .. v11}, Le0/d;->s(Le0/d;JJJFII)V

    move-wide/from16 v2, v57

    invoke-static {v13, v2, v3}, Lc0/u;->c(FJ)J

    move-result-wide v3

    move-object/from16 v11, v38

    invoke-virtual {v1, v11}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v15, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-static {v2, v5}, La/a;->P(FF)J

    move-result-wide v5

    invoke-virtual {v1, v11}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v15, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-static {v1, v2}, La/a;->P(FF)J

    move-result-wide v7

    mul-float v9, v17, v20

    const/4 v10, 0x0

    const/16 v11, 0x1f0

    move-object v2, v0

    invoke-static/range {v2 .. v11}, Le0/d;->s(Le0/d;JJJFII)V

    goto/16 :goto_c

    :sswitch_1
    move-object v1, v5

    move/from16 v20, v13

    move-object/from16 v9, v33

    const v13, 0x3f19999a    # 0.6f

    const v31, 0x3f0ccccd    # 0.55f

    const-string v3, "totem"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    move-object/from16 v16, v0

    move-object v0, v1

    move v1, v12

    move v8, v14

    move v12, v15

    move/from16 v13, v20

    goto/16 :goto_b

    :cond_2
    new-instance v11, LV1/N;

    const/16 v2, 0xe

    move/from16 v8, v20

    invoke-direct {v11, v10, v8, v2}, LV1/N;-><init>(FFI)V

    new-instance v10, LV1/M;

    const/4 v2, 0x7

    invoke-direct {v10, v8, v2}, LV1/M;-><init>(FI)V

    iget-wide v3, v1, LV1/I;->c:J

    invoke-static {v12, v14}, Lp3/d;->m(FF)J

    move-result-wide v19

    const-wide/16 v5, 0x0

    const/16 v12, 0x7a

    move-object v2, v0

    move-object/from16 v14, v32

    const v35, 0x3eb33333    # 0.35f

    move-object/from16 v59, v7

    move v13, v8

    move-object/from16 v60, v27

    move-wide/from16 v7, v19

    move-object/from16 v62, v9

    move-object/from16 v61, v26

    move v9, v12

    invoke-static/range {v2 .. v9}, Le0/d;->N(Le0/d;JJJI)V

    mul-float v28, v28, v13

    add-float v12, v28, v15

    const v7, 0x3e051eb8    # 0.13f

    const v8, 0x3e6147ae    # 0.22f

    const v6, 0x3dcccccd    # 0.1f

    iget-wide v4, v1, LV1/I;->e:J

    move-object v2, v0

    move v3, v12

    move-wide/from16 v19, v4

    move-object v4, v10

    move-object v5, v11

    move-object/from16 p1, v10

    move-wide/from16 v9, v19

    invoke-static/range {v2 .. v10}, Lm0/d;->G(Le0/d;FLV1/M;LV1/N;FFFJ)V

    const v7, 0x3e428f5c    # 0.19f

    const v8, 0x3eb851ec    # 0.36f

    const v6, 0x3e7ae148    # 0.245f

    iget-wide v9, v1, LV1/I;->d:J

    move-object v2, v0

    move v3, v12

    move-object/from16 v4, p1

    move-object v5, v11

    invoke-static/range {v2 .. v10}, Lm0/d;->G(Le0/d;FLV1/M;LV1/N;FFFJ)V

    const v17, 0x3d1374bc    # 0.036f

    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    move-object/from16 v10, p1

    invoke-virtual {v10, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-virtual {v10, v14}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    sub-float v2, v12, v2

    const v19, 0x3eab851f    # 0.335f

    invoke-static/range {v19 .. v19}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v11, v3}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    invoke-static {v2, v3}, La/a;->P(FF)J

    move-result-wide v6

    const/4 v9, 0x0

    const/16 v20, 0x78

    iget-wide v3, v1, LV1/I;->f:J

    const/4 v8, 0x0

    move-object v2, v0

    move/from16 v22, v15

    move-object v15, v10

    move/from16 v10, v20

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v15, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-virtual {v15, v14}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    add-float/2addr v2, v12

    invoke-static/range {v19 .. v19}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v11, v3}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    invoke-static {v2, v3}, La/a;->P(FF)J

    move-result-wide v6

    const/4 v9, 0x0

    const/16 v10, 0x78

    iget-wide v3, v1, LV1/I;->f:J

    const/4 v8, 0x0

    move-object v2, v0

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    move-object/from16 v9, v60

    invoke-virtual {v15, v9}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    sub-float v2, v12, v2

    invoke-static/range {v35 .. v35}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v11, v3}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    invoke-static {v2, v3}, La/a;->P(FF)J

    move-result-wide v5

    const v2, 0x3e19999a    # 0.15f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v15, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    move-object/from16 v3, v61

    invoke-virtual {v15, v3}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    invoke-static {v2, v3}, Lp3/d;->m(FF)J

    move-result-wide v7

    new-instance v10, Le0/g;

    const v14, 0x3c449ba6    # 0.012f

    invoke-static {v14}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v15, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v26

    const/16 v24, 0x0

    const/16 v28, 0x1e

    const/16 v27, 0x0

    const/16 v25, 0x0

    move-object/from16 v23, v10

    invoke-direct/range {v23 .. v28}, Le0/g;-><init>(IIFFI)V

    iget-wide v3, v1, LV1/I;->a:J

    const/16 v17, 0x3

    const/high16 v9, 0x3f800000    # 1.0f

    const/16 v19, 0x0

    move-object v2, v0

    move-object/from16 p1, v11

    move-object/from16 v63, v18

    move-object/from16 v11, v19

    move/from16 v18, v12

    move/from16 v12, v17

    invoke-interface/range {v2 .. v12}, Le0/d;->P(JJJFLe0/c;Lc0/l;I)V

    const v7, 0x3e2e147b    # 0.17f

    const v8, 0x3eeb851f    # 0.46f

    const v6, 0x3ee8f5c3    # 0.455f

    iget-wide v9, v1, LV1/I;->f:J

    move-object v2, v0

    move/from16 v3, v18

    move-object v4, v15

    move-object/from16 v5, p1

    invoke-static/range {v2 .. v10}, Lm0/d;->G(Le0/d;FLV1/M;LV1/N;FFFJ)V

    iget-wide v2, v1, LV1/I;->a:J

    const v4, 0x3f19999a    # 0.6f

    invoke-static {v4, v2, v3}, Lc0/u;->c(FJ)J

    move-result-wide v3

    move-object/from16 v2, v59

    invoke-virtual {v15, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    move/from16 v12, v18

    sub-float v5, v12, v5

    const v6, 0x3f0a3d71    # 0.54f

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    move-object/from16 v11, p1

    invoke-virtual {v11, v7}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    invoke-static {v5, v7}, La/a;->P(FF)J

    move-result-wide v7

    invoke-virtual {v15, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    add-float/2addr v2, v12

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v11, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-static {v2, v5}, La/a;->P(FF)J

    move-result-wide v9

    invoke-static {v14}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v15, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v17

    const/16 v18, 0x1

    const/16 v19, 0x1e0

    move-object v2, v0

    move-wide v5, v7

    move-wide v7, v9

    move/from16 v9, v17

    move/from16 v10, v18

    move/from16 v11, v19

    invoke-static/range {v2 .. v11}, Le0/d;->s(Le0/d;JJJFII)V

    const v7, 0x3e3851ec    # 0.18f

    const v8, 0x3e99999a    # 0.3f

    const v6, 0x3f251eb8    # 0.645f

    iget-wide v9, v1, LV1/I;->b:J

    move-object v2, v0

    move v3, v12

    move-object v4, v15

    move-object/from16 v5, p1

    invoke-static/range {v2 .. v10}, Lm0/d;->G(Le0/d;FLV1/M;LV1/N;FFFJ)V

    const v2, 0x3d23d70a    # 0.04f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v15, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v5

    const v11, 0x3f3c28f6    # 0.735f

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    move-object/from16 v10, p1

    invoke-virtual {v10, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-static {v12, v2}, La/a;->P(FF)J

    move-result-wide v6

    const/4 v9, 0x0

    const/16 v17, 0x78

    iget-wide v3, v1, LV1/I;->a:J

    const/4 v8, 0x0

    move-object v2, v0

    move-object v14, v10

    move/from16 v10, v17

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    const v2, 0x3ecccccd    # 0.4f

    iget-wide v9, v1, LV1/I;->f:J

    invoke-static {v2, v9, v10}, Lc0/u;->c(FJ)J

    move-result-wide v3

    const v17, 0x3ca3d70a    # 0.02f

    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v15, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v14, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-static {v12, v2}, La/a;->P(FF)J

    move-result-wide v6

    const/4 v11, 0x0

    const/16 v18, 0x78

    const/4 v8, 0x0

    move-object v2, v0

    move-wide/from16 v64, v9

    move-object v9, v11

    move/from16 v10, v18

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    const v7, 0x3d8f5c29    # 0.07f

    const v8, 0x3f0f5c29    # 0.56f

    const v6, 0x3f5851ec    # 0.845f

    iget-wide v9, v1, LV1/I;->d:J

    move-object v2, v0

    move v3, v12

    move-object v4, v15

    move-object v5, v14

    invoke-static/range {v2 .. v10}, Lm0/d;->G(Le0/d;FLV1/M;LV1/N;FFFJ)V

    move/from16 v1, v31

    move-wide/from16 v11, v64

    invoke-static {v1, v11, v12}, Lc0/u;->c(FJ)J

    move-result-wide v3

    const v1, 0x3c449ba6    # 0.012f

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v15, v1}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v5

    const v1, 0x3e23d70a    # 0.16f

    mul-float/2addr v1, v13

    add-float v1, v1, v22

    const v2, 0x3e3851ec    # 0.18f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v14, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-static {v1, v2}, La/a;->P(FF)J

    move-result-wide v6

    const/4 v9, 0x0

    const/16 v10, 0x78

    const/4 v8, 0x0

    move-object v2, v0

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    const v1, 0x3ecccccd    # 0.4f

    invoke-static {v1, v11, v12}, Lc0/u;->c(FJ)J

    move-result-wide v3

    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v15, v1}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v5

    mul-float v16, v16, v13

    add-float v1, v16, v22

    move-object/from16 v2, v62

    invoke-virtual {v14, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-static {v1, v2}, La/a;->P(FF)J

    move-result-wide v6

    new-instance v1, Le0/g;

    move-object/from16 v2, v63

    invoke-virtual {v15, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v11

    const/4 v9, 0x0

    const/16 v13, 0x1e

    const/4 v12, 0x0

    const/4 v10, 0x0

    move-object v8, v1

    invoke-direct/range {v8 .. v13}, Le0/g;-><init>(IIFFI)V

    const/4 v8, 0x0

    const/16 v10, 0x68

    move-object v2, v0

    move-object v9, v1

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    goto/16 :goto_c

    :sswitch_2
    move-object/from16 v38, v4

    move-object v9, v11

    move-object/from16 v4, v23

    move-object/from16 v6, v24

    move-object/from16 v8, v25

    move-object/from16 v1, v30

    move-object/from16 v3, v32

    move-object/from16 v66, v33

    const v35, 0x3eb33333    # 0.35f

    const v41, 0x3f19999a    # 0.6f

    move-object v11, v5

    move-object/from16 v5, v22

    move/from16 v22, v15

    move-object v15, v7

    const-string v7, "solar"

    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3

    move-object/from16 v16, v0

    move-object v0, v11

    move v1, v12

    move v8, v14

    move/from16 v12, v22

    goto/16 :goto_b

    :cond_3
    new-instance v7, LV1/N;

    const/16 v2, 0x9

    move-object/from16 v16, v9

    move/from16 v9, v22

    invoke-direct {v7, v9, v13, v2}, LV1/N;-><init>(FFI)V

    new-instance v9, LV1/N;

    const/16 v2, 0xa

    invoke-direct {v9, v10, v13, v2}, LV1/N;-><init>(FFI)V

    new-instance v10, LV1/M;

    const/4 v2, 0x5

    invoke-direct {v10, v13, v2}, LV1/M;-><init>(FI)V

    move-object/from16 v32, v3

    move-object/from16 v45, v4

    iget-wide v3, v11, LV1/I;->a:J

    invoke-static {v12, v14}, Lp3/d;->m(FF)J

    move-result-wide v17

    const-wide/16 v20, 0x0

    const/16 v13, 0x7a

    move-object v2, v0

    move-object/from16 v67, v32

    move-object/from16 v68, v45

    move-object/from16 v69, v5

    move-object/from16 v70, v6

    move-wide/from16 v5, v20

    move-object/from16 v72, v7

    move-object/from16 v71, v8

    move-wide/from16 v7, v17

    move/from16 v17, v12

    move/from16 v18, v14

    move-object/from16 v12, v19

    move-object v14, v9

    move v9, v13

    invoke-static/range {v2 .. v9}, Le0/d;->N(Le0/d;JJJI)V

    move-object/from16 v13, v72

    invoke-virtual {v13, v1}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v3

    move-object/from16 v9, p1

    invoke-virtual {v14, v9}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v4

    move-object/from16 v2, v69

    invoke-virtual {v10, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v5

    const v8, 0x3f0ccccd    # 0.55f

    iget-wide v6, v11, LV1/I;->d:J

    move-object v2, v0

    invoke-static/range {v2 .. v8}, Lm0/d;->e0(Le0/d;FFFJF)V

    invoke-virtual {v13, v1}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    invoke-virtual {v14, v9}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v9

    move/from16 v7, v34

    :goto_2
    const/16 v2, 0x18

    iget-wide v5, v11, LV1/I;->f:J

    if-ge v7, v2, :cond_6

    int-to-float v2, v7

    const/high16 v3, 0x41700000    # 15.0f

    mul-float/2addr v2, v3

    invoke-static {v1, v9}, La/a;->P(FF)J

    move-result-wide v3

    invoke-interface {v0}, Le0/d;->I()LI0/h;

    move-result-object v8

    move-object/from16 v19, v12

    move-object/from16 v72, v13

    invoke-virtual {v8}, LI0/h;->o()J

    move-result-wide v12

    invoke-virtual {v8}, LI0/h;->j()Lc0/r;

    move-result-object v20

    invoke-interface/range {v20 .. v20}, Lc0/r;->n()V

    move-object/from16 v20, v14

    :try_start_0
    iget-object v14, v8, LI0/h;->e:Ljava/lang/Object;

    check-cast v14, LA/G;

    invoke-virtual {v14, v2, v3, v4}, LA/G;->w(FJ)V

    rem-int/lit8 v2, v7, 0x3

    if-nez v2, :cond_4

    iget-wide v2, v11, LV1/I;->e:J

    const v14, 0x3f59999a    # 0.85f

    invoke-static {v14, v2, v3}, Lc0/u;->c(FJ)J

    move-result-wide v2

    move-wide v4, v2

    move/from16 v3, v35

    goto :goto_3

    :catchall_0
    move-exception v0

    move-object v2, v8

    goto/16 :goto_5

    :cond_4
    move/from16 v3, v35

    const v14, 0x3f59999a    # 0.85f

    invoke-static {v3, v5, v6}, Lc0/u;->c(FJ)J

    move-result-wide v4

    :goto_3
    const v2, 0x3e947ae1    # 0.29f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v10, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    sub-float v2, v9, v2

    invoke-static {v1, v2}, La/a;->P(FF)J

    move-result-wide v21

    rem-int/lit8 v2, v7, 0x3

    if-nez v2, :cond_5

    const v2, 0x3efae148    # 0.49f

    goto :goto_4

    :cond_5
    const v2, 0x3ed1eb85    # 0.41f

    :goto_4
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v10, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    sub-float v2, v9, v2

    invoke-static {v1, v2}, La/a;->P(FF)J

    move-result-wide v23

    invoke-static/range {v37 .. v37}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v10, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v25
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/16 v26, 0x1

    const/16 v27, 0x1e0

    move-object v2, v0

    move v6, v3

    move-wide v3, v4

    move v14, v6

    move-wide/from16 v5, v21

    move/from16 v34, v7

    move-object/from16 p1, v8

    move-wide/from16 v7, v23

    move v14, v9

    move/from16 v9, v25

    move-object/from16 v59, v15

    move-object v15, v10

    move/from16 v10, v26

    move-object/from16 v74, v16

    move-object/from16 v73, v38

    move-object/from16 v16, v0

    move-object v0, v11

    move/from16 v11, v27

    :try_start_1
    invoke-static/range {v2 .. v11}, Le0/d;->s(Le0/d;JJJFII)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    invoke-virtual/range {p1 .. p1}, LI0/h;->j()Lc0/r;

    move-result-object v2

    invoke-interface {v2}, Lc0/r;->l()V

    move-object/from16 v2, p1

    invoke-virtual {v2, v12, v13}, LI0/h;->z(J)V

    add-int/lit8 v7, v34, 0x1

    move-object v11, v0

    move v9, v14

    move-object v10, v15

    move-object/from16 v0, v16

    move-object/from16 v12, v19

    move-object/from16 v14, v20

    move-object/from16 v15, v59

    move-object/from16 v13, v72

    move-object/from16 v38, v73

    move-object/from16 v16, v74

    const v35, 0x3eb33333    # 0.35f

    goto/16 :goto_2

    :catchall_1
    move-exception v0

    move-object/from16 v2, p1

    :goto_5
    invoke-static {v2, v12, v13}, Lm0/a;->j(LI0/h;J)V

    throw v0

    :cond_6
    move-object/from16 v19, v12

    move-object/from16 v72, v13

    move-object/from16 v20, v14

    move-object/from16 v59, v15

    move-object/from16 v74, v16

    move-object/from16 v73, v38

    move-object/from16 v2, v71

    move-object/from16 v16, v0

    move v14, v9

    move-object v15, v10

    move-object v0, v11

    invoke-virtual {v15, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v7

    invoke-static {v1, v14}, La/a;->P(FF)J

    move-result-wide v8

    const/4 v10, 0x0

    const/16 v11, 0x78

    iget-wide v3, v0, LV1/I;->e:J

    const/4 v12, 0x0

    move-object/from16 v2, v16

    move-wide/from16 v75, v5

    move v5, v7

    move-wide v6, v8

    move v8, v12

    move-object v9, v10

    move v10, v11

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    const v2, 0x3e570a3d    # 0.21f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v15, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-static {v1, v14}, La/a;->P(FF)J

    move-result-wide v6

    const/4 v9, 0x0

    const/16 v10, 0x78

    iget-wide v3, v0, LV1/I;->d:J

    const/4 v8, 0x0

    move-object/from16 v2, v16

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    move-object/from16 v2, v59

    invoke-virtual {v15, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-static {v1, v14}, La/a;->P(FF)J

    move-result-wide v6

    const/4 v9, 0x0

    const/16 v10, 0x78

    iget-wide v3, v0, LV1/I;->f:J

    const/4 v8, 0x0

    move-object/from16 v2, v16

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    move-object/from16 v2, v67

    invoke-virtual {v15, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-static {v1, v14}, La/a;->P(FF)J

    move-result-wide v6

    const/4 v9, 0x0

    const/16 v10, 0x78

    iget-wide v3, v0, LV1/I;->e:J

    const/4 v8, 0x0

    move-object/from16 v2, v16

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    invoke-static {}, Lc0/p;->h()Lc0/i;

    move-result-object v3

    const v1, 0x3f5c28f6    # 0.86f

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    move-object/from16 v11, v20

    invoke-virtual {v11, v1}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    const/4 v2, 0x0

    invoke-virtual {v3, v2, v1}, Lc0/i;->g(FF)V

    move-object/from16 v12, v72

    move-object/from16 v1, v74

    invoke-virtual {v12, v1}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v22

    move-object/from16 v1, v66

    invoke-virtual {v11, v1}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v23

    invoke-static/range {v41 .. v41}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v12, v1}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v24

    move-object/from16 v1, v73

    invoke-virtual {v11, v1}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v25

    move-object/from16 v1, v68

    invoke-virtual {v12, v1}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v26

    move-object/from16 v1, v19

    invoke-virtual {v11, v1}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v27

    move-object/from16 v21, v3

    invoke-virtual/range {v21 .. v27}, Lc0/i;->d(FFFFFF)V

    move/from16 v1, v17

    move/from16 v8, v18

    invoke-virtual {v3, v1, v8}, Lc0/i;->f(FF)V

    invoke-virtual {v3, v2, v8}, Lc0/i;->f(FF)V

    invoke-virtual {v3}, Lc0/i;->c()V

    iget-wide v0, v0, LV1/I;->a:J

    const v2, 0x3f6b851f    # 0.92f

    invoke-static {v2, v0, v1}, Lc0/u;->c(FJ)J

    move-result-wide v4

    const/4 v6, 0x0

    const/16 v7, 0x3c

    move-object/from16 v2, v16

    invoke-static/range {v2 .. v7}, Le0/d;->n(Le0/d;Lc0/i;JLe0/g;I)V

    move-wide/from16 v13, v75

    const v0, 0x3f4ccccd    # 0.8f

    invoke-static {v0, v13, v14}, Lc0/u;->c(FJ)J

    move-result-wide v3

    invoke-static/range {v36 .. v36}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v15, v0}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v5

    const v0, 0x3e4ccccd    # 0.2f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v12, v1}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v11, v0}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    invoke-static {v1, v0}, La/a;->P(FF)J

    move-result-wide v6

    const/4 v9, 0x0

    const/16 v10, 0x78

    const/4 v8, 0x0

    move-object/from16 v2, v16

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    move/from16 v5, v41

    invoke-static {v5, v13, v14}, Lc0/u;->c(FJ)J

    move-result-wide v3

    const v0, 0x3ba3d70a    # 0.005f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v15, v0}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v5

    move-object/from16 v0, v70

    invoke-virtual {v12, v0}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    const v1, 0x3e8a3d71    # 0.27f

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v11, v1}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    invoke-static {v0, v1}, La/a;->P(FF)J

    move-result-wide v6

    const/4 v9, 0x0

    const/16 v10, 0x78

    const/4 v8, 0x0

    move-object/from16 v2, v16

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    goto/16 :goto_c

    :sswitch_3
    move-object/from16 v16, v0

    move-object v0, v5

    move v1, v12

    move v8, v14

    move v9, v15

    const-string v3, "paper"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_8

    :cond_7
    :goto_6
    move v12, v9

    goto/16 :goto_b

    :cond_8
    new-instance v4, LV1/N;

    const/4 v2, 0x7

    invoke-direct {v4, v9, v13, v2}, LV1/N;-><init>(FFI)V

    new-instance v5, LV1/N;

    const/16 v2, 0x8

    invoke-direct {v5, v10, v13, v2}, LV1/N;-><init>(FFI)V

    new-instance v6, LV1/M;

    const/4 v2, 0x4

    invoke-direct {v6, v13, v2}, LV1/M;-><init>(FI)V

    move-object/from16 v2, v16

    move-object v3, v0

    move v7, v1

    invoke-static/range {v2 .. v8}, Lm0/d;->C(Le0/d;LV1/I;LV1/N;LV1/N;LV1/M;FF)V

    goto/16 :goto_c

    :sswitch_4
    move-object/from16 v16, v0

    move-object v0, v5

    move v1, v12

    move v8, v14

    move v9, v15

    const-string v3, "orbit"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_7

    new-instance v11, LV1/N;

    const/4 v2, 0x5

    invoke-direct {v11, v9, v13, v2}, LV1/N;-><init>(FFI)V

    new-instance v12, LV1/N;

    const/16 v2, 0xd

    invoke-direct {v12, v10, v13, v2}, LV1/N;-><init>(FFI)V

    new-instance v14, LV1/M;

    const/16 v2, 0x9

    invoke-direct {v14, v13, v2}, LV1/M;-><init>(FI)V

    iget-wide v2, v0, LV1/I;->b:J

    invoke-static {v1, v8}, Lp3/d;->m(FF)J

    move-result-wide v6

    new-instance v1, Lc0/u;

    invoke-direct {v1, v2, v3}, Lc0/u;-><init>(J)V

    new-instance v4, Lc0/u;

    iget-wide v8, v0, LV1/I;->c:J

    invoke-direct {v4, v8, v9}, Lc0/u;-><init>(J)V

    new-instance v5, Lc0/u;

    invoke-direct {v5, v2, v3}, Lc0/u;-><init>(J)V

    filled-new-array {v1, v4, v5}, [Lc0/u;

    move-result-object v1

    invoke-static {v1}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v18

    invoke-static {v6, v7}, Lb0/f;->e(J)F

    move-result v1

    invoke-static {v6, v7}, Lb0/f;->b(J)F

    move-result v2

    invoke-static {v1, v2}, La/a;->P(FF)J

    move-result-wide v22

    new-instance v3, Lc0/C;

    const/16 v24, 0x0

    const/16 v19, 0x0

    const-wide/16 v20, 0x0

    move-object/from16 v17, v3

    invoke-direct/range {v17 .. v24}, Lc0/C;-><init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V

    const/4 v9, 0x0

    const/16 v10, 0x7a

    const-wide/16 v4, 0x0

    const/4 v8, 0x0

    move-object/from16 v2, v16

    invoke-static/range {v2 .. v10}, Le0/d;->b0(Le0/d;Lc0/p;JJFLe0/c;I)V

    const v1, 0x3f47ae14    # 0.78f

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v11, v1}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v3

    const v1, 0x3e3851ec    # 0.18f

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v12, v1}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v4

    const v1, 0x3ed70a3d    # 0.42f

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v14, v1}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v5

    const v8, 0x3f666666    # 0.9f

    iget-wide v6, v0, LV1/I;->e:J

    move-object/from16 v2, v16

    invoke-static/range {v2 .. v8}, Lm0/d;->e0(Le0/d;FFFJF)V

    iget-wide v9, v0, LV1/I;->a:J

    const v1, 0x3e8f5c29    # 0.28f

    invoke-static {v1, v9, v10}, Lc0/u;->c(FJ)J

    move-result-wide v3

    const v2, 0x3eb4bc6a    # 0.353f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v14, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v5

    const/high16 v13, 0x3f000000    # 0.5f

    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v11, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    const v15, 0x3f07ae14    # 0.53f

    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v12, v6}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v6

    invoke-static {v2, v6}, La/a;->P(FF)J

    move-result-wide v6

    new-instance v23, Le0/g;

    const v24, 0x3bc49ba6    # 0.006f

    invoke-static/range {v24 .. v24}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v14, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v20

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x1e

    move-object/from16 v17, v23

    invoke-direct/range {v17 .. v22}, Le0/g;-><init>(IIFFI)V

    const/16 v17, 0x68

    const/4 v8, 0x0

    move-object/from16 v2, v16

    move-wide/from16 v77, v9

    move-object/from16 v9, v23

    move/from16 v10, v17

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    iget-wide v2, v0, LV1/I;->f:J

    const v4, 0x3f6b851f    # 0.92f

    invoke-static {v4, v2, v3}, Lc0/u;->c(FJ)J

    move-result-wide v3

    const v2, 0x3e8dd2f2    # 0.277f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v14, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v11, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v12, v6}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v6

    invoke-static {v2, v6}, La/a;->P(FF)J

    move-result-wide v6

    new-instance v9, Le0/g;

    const v2, 0x3d4ccccd    # 0.05f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v14, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v20

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x1e

    move-object/from16 v17, v9

    invoke-direct/range {v17 .. v22}, Le0/g;-><init>(IIFFI)V

    const/16 v10, 0x68

    const/4 v8, 0x0

    move-object/from16 v2, v16

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    const v2, 0x3e45a1cb    # 0.193f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v14, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v5

    const v13, 0x3f0d9168    # 0.553f

    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v11, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    const v15, 0x3efae148    # 0.49f

    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v12, v3}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    invoke-static {v2, v3}, La/a;->P(FF)J

    move-result-wide v6

    const/4 v8, 0x0

    const/4 v9, 0x0

    iget-wide v3, v0, LV1/I;->d:J

    const/16 v10, 0x78

    move-object/from16 v2, v16

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v11, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v3

    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v12, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v4

    const v2, 0x3e75c28f    # 0.24f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v14, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v5

    const v8, 0x3ed70a3d    # 0.42f

    iget-wide v6, v0, LV1/I;->e:J

    move-object/from16 v2, v16

    invoke-static/range {v2 .. v8}, Lm0/d;->e0(Le0/d;FFFJF)V

    const v2, 0x3d810625    # 0.063f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v14, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v5

    const v2, 0x3f1c28f6    # 0.61f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v11, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    const v3, 0x3edfbe77    # 0.437f

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v12, v3}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    invoke-static {v2, v3}, La/a;->P(FF)J

    move-result-wide v6

    const/4 v8, 0x0

    const/4 v9, 0x0

    iget-wide v3, v0, LV1/I;->f:J

    const/16 v10, 0x78

    move-object/from16 v2, v16

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    invoke-static {}, Lc0/p;->h()Lc0/i;

    move-result-object v3

    const v2, 0x3cf5c28f    # 0.03f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v11, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    const v4, 0x3f553f7d    # 0.833f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v12, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    invoke-virtual {v3, v2, v4}, Lc0/i;->g(FF)V

    const/high16 v2, 0x3e800000    # 0.25f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v11, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v18

    const v2, 0x3f378d50    # 0.717f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v12, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v19

    const v2, 0x3f3851ec    # 0.72f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v11, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v20

    const v2, 0x3f6ed917    # 0.933f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v12, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v21

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v11, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v22

    const v2, 0x3f3ae148    # 0.73f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v12, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v23

    move-object/from16 v17, v3

    invoke-virtual/range {v17 .. v23}, Lc0/i;->d(FFFFFF)V

    const v2, 0x3f0ccccd    # 0.55f

    move-wide/from16 v9, v77

    invoke-static {v2, v9, v10}, Lc0/u;->c(FJ)J

    move-result-wide v4

    new-instance v6, Le0/g;

    invoke-static/range {v24 .. v24}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v14, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v20

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x1e

    move-object/from16 v17, v6

    invoke-direct/range {v17 .. v22}, Le0/g;-><init>(IIFFI)V

    const/16 v7, 0x34

    move-object/from16 v2, v16

    invoke-static/range {v2 .. v7}, Le0/d;->n(Le0/d;Lc0/i;JLe0/g;I)V

    invoke-static {}, Lc0/p;->h()Lc0/i;

    move-result-object v3

    const/4 v2, 0x0

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v11, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    const v4, 0x3f6147ae    # 0.88f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v12, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    invoke-virtual {v3, v2, v4}, Lc0/i;->g(FF)V

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v11, v1}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v18

    const v1, 0x3f4353f8    # 0.763f

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v12, v1}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v19

    const v1, 0x3f333333    # 0.7f

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v11, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v20

    const v2, 0x3f79999a    # 0.975f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v12, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v21

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v11, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v22

    const v2, 0x3f4978d5    # 0.787f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v12, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v23

    move-object/from16 v17, v3

    invoke-virtual/range {v17 .. v23}, Lc0/i;->d(FFFFFF)V

    const v2, 0x3eb33333    # 0.35f

    invoke-static {v2, v9, v10}, Lc0/u;->c(FJ)J

    move-result-wide v4

    new-instance v6, Le0/g;

    const v2, 0x3b449ba6    # 0.003f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v14, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v20

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x1e

    move-object/from16 v17, v6

    invoke-direct/range {v17 .. v22}, Le0/g;-><init>(IIFFI)V

    const/16 v7, 0x34

    move-object/from16 v2, v16

    invoke-static/range {v2 .. v7}, Le0/d;->n(Le0/d;Lc0/i;JLe0/g;I)V

    const v2, 0x3ca3d70a    # 0.02f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v14, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v5

    const v2, 0x3e0f5c29    # 0.14f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v11, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    const v3, 0x3e3f7cee    # 0.187f

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v12, v3}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    invoke-static {v2, v3}, La/a;->P(FF)J

    move-result-wide v6

    const/4 v8, 0x0

    const/4 v13, 0x0

    iget-wide v3, v0, LV1/I;->a:J

    const/16 v0, 0x78

    move-object/from16 v2, v16

    move-wide/from16 v79, v9

    move-object v9, v13

    move v10, v0

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    const v0, 0x3f547ae1    # 0.83f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v11, v0}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    const v2, 0x3f51eb85    # 0.82f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v12, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v12

    const v2, 0x3d23d70a    # 0.04f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v14, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v13

    move-wide/from16 v10, v79

    invoke-static {v1, v10, v11}, Lc0/u;->c(FJ)J

    move-result-wide v3

    sub-float v2, v0, v13

    invoke-static {v2, v12}, La/a;->P(FF)J

    move-result-wide v5

    add-float v2, v0, v13

    invoke-static {v2, v12}, La/a;->P(FF)J

    move-result-wide v7

    const v15, 0x3ba3d70a    # 0.005f

    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v14, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v9

    const/16 v17, 0x1e0

    const/16 v18, 0x1

    move-object/from16 v2, v16

    move-wide/from16 v81, v10

    move/from16 v10, v18

    move/from16 v11, v17

    invoke-static/range {v2 .. v11}, Le0/d;->s(Le0/d;JJJFII)V

    move-wide/from16 v2, v81

    invoke-static {v1, v2, v3}, Lc0/u;->c(FJ)J

    move-result-wide v3

    sub-float v1, v12, v13

    invoke-static {v0, v1}, La/a;->P(FF)J

    move-result-wide v5

    add-float/2addr v12, v13

    invoke-static {v0, v12}, La/a;->P(FF)J

    move-result-wide v7

    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v14, v0}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v9

    const/16 v11, 0x1e0

    const/4 v10, 0x1

    move-object/from16 v2, v16

    invoke-static/range {v2 .. v11}, Le0/d;->s(Le0/d;JJJFII)V

    goto/16 :goto_c

    :sswitch_5
    move-object/from16 v11, p1

    move-object/from16 v16, v0

    move-object v0, v5

    move v1, v12

    move v8, v14

    move v9, v15

    move-object/from16 v12, v27

    const v5, 0x3f19999a    # 0.6f

    const/16 v7, 0x8

    const-string v3, "bloom"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_9

    goto/16 :goto_6

    :cond_9
    new-instance v14, LV1/M;

    const/4 v2, 0x0

    invoke-direct {v14, v13, v2}, LV1/M;-><init>(FI)V

    iget-wide v3, v0, LV1/I;->a:J

    invoke-static {v1, v8}, Lp3/d;->m(FF)J

    move-result-wide v17

    const-wide/16 v19, 0x0

    const/16 v1, 0x7a

    move-object/from16 v2, v16

    move v15, v5

    move-wide/from16 v5, v19

    move/from16 v19, v7

    move-wide/from16 v7, v17

    move-object/from16 p1, v11

    move-object/from16 v83, v12

    move/from16 v11, v19

    move v12, v9

    move v9, v1

    invoke-static/range {v2 .. v9}, Le0/d;->N(Le0/d;JJJI)V

    mul-float v1, v28, v13

    add-float v3, v1, v12

    mul-float v1, v28, v13

    add-float v4, v1, v10

    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v14, v1}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v5

    const v8, 0x3f59999a    # 0.85f

    iget-wide v6, v0, LV1/I;->c:J

    move-object/from16 v2, v16

    invoke-static/range {v2 .. v8}, Lm0/d;->e0(Le0/d;FFFJF)V

    mul-float v1, v28, v13

    add-float/2addr v1, v12

    mul-float v28, v28, v13

    add-float v13, v28, v10

    move/from16 v15, v34

    :goto_7
    if-ge v15, v11, :cond_b

    int-to-float v2, v15

    const/high16 v3, 0x42340000    # 45.0f

    mul-float/2addr v2, v3

    invoke-static {v1, v13}, La/a;->P(FF)J

    move-result-wide v3

    invoke-interface/range {v16 .. v16}, Le0/d;->I()LI0/h;

    move-result-object v12

    invoke-virtual {v12}, LI0/h;->o()J

    move-result-wide v9

    invoke-virtual {v12}, LI0/h;->j()Lc0/r;

    move-result-object v5

    invoke-interface {v5}, Lc0/r;->n()V

    :try_start_2
    iget-object v5, v12, LI0/h;->e:Ljava/lang/Object;

    check-cast v5, LA/G;

    invoke-virtual {v5, v2, v3, v4}, LA/G;->w(FJ)V

    rem-int/lit8 v2, v15, 0x2

    if-nez v2, :cond_a

    iget-wide v2, v0, LV1/I;->d:J

    const v4, 0x3f5c28f6    # 0.86f

    invoke-static {v4, v2, v3}, Lc0/u;->c(FJ)J

    move-result-wide v2

    move-wide v3, v2

    const v7, 0x3f1eb852    # 0.62f

    goto :goto_8

    :catchall_2
    move-exception v0

    move-wide v3, v9

    move-object v2, v12

    goto/16 :goto_9

    :cond_a
    iget-wide v2, v0, LV1/I;->e:J

    const v7, 0x3f1eb852    # 0.62f

    invoke-static {v7, v2, v3}, Lc0/u;->c(FJ)J

    move-result-wide v2

    move-wide v3, v2

    :goto_8
    const v2, 0x3dae147b    # 0.085f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v14, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    sub-float v2, v1, v2

    const v5, 0x3ebd70a4    # 0.37f

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v14, v5}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    sub-float v5, v13, v5

    invoke-static {v2, v5}, La/a;->P(FF)J

    move-result-wide v5

    const v2, 0x3e2e147b    # 0.17f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v14, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    const v8, 0x3ea8f5c3    # 0.33f

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-virtual {v14, v8}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    invoke-static {v2, v8}, Lp3/d;->m(FF)J

    move-result-wide v17

    sget-object v19, Le0/f;->b:Le0/f;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    const/16 v20, 0x0

    const/high16 v21, 0x3f800000    # 1.0f

    const/16 v22, 0x3

    move-object/from16 v2, v16

    move/from16 v23, v7

    move-wide/from16 v7, v17

    move-wide/from16 v84, v9

    move/from16 v9, v21

    move-object/from16 v10, v19

    move-object/from16 v86, p1

    move/from16 v18, v11

    move/from16 v17, v23

    move-object/from16 v11, v20

    move-object/from16 p1, v12

    move/from16 v12, v22

    :try_start_3
    invoke-interface/range {v2 .. v12}, Le0/d;->g(JJJFLe0/c;Lc0/l;I)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    invoke-virtual/range {p1 .. p1}, LI0/h;->j()Lc0/r;

    move-result-object v2

    invoke-interface {v2}, Lc0/r;->l()V

    move-object/from16 v2, p1

    move-wide/from16 v3, v84

    invoke-virtual {v2, v3, v4}, LI0/h;->z(J)V

    add-int/lit8 v15, v15, 0x1

    move/from16 v11, v18

    move-object/from16 p1, v86

    goto/16 :goto_7

    :catchall_3
    move-exception v0

    move-object/from16 v2, p1

    move-wide/from16 v3, v84

    :goto_9
    invoke-static {v2, v3, v4}, Lm0/a;->j(LI0/h;J)V

    throw v0

    :cond_b
    move-object/from16 v86, p1

    move-object/from16 v2, v83

    invoke-virtual {v14, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-static {v1, v13}, La/a;->P(FF)J

    move-result-wide v6

    const/4 v9, 0x0

    const/16 v10, 0x78

    iget-wide v3, v0, LV1/I;->f:J

    const/4 v8, 0x0

    move-object/from16 v2, v16

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    const v2, 0x3d03126f    # 0.032f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v14, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-static {v1, v13}, La/a;->P(FF)J

    move-result-wide v6

    const/4 v9, 0x0

    const/16 v10, 0x78

    iget-wide v3, v0, LV1/I;->a:J

    const/4 v8, 0x0

    move-object/from16 v2, v16

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    move/from16 v11, v34

    :goto_a
    const/16 v2, 0xc

    if-ge v11, v2, :cond_11

    int-to-double v2, v11

    const-wide v4, 0x3fe0c152382d7365L    # 0.5235987755982988

    mul-double/2addr v2, v4

    iget-wide v4, v0, LV1/I;->f:J

    const v12, 0x3eb33333    # 0.35f

    invoke-static {v12, v4, v5}, Lc0/u;->c(FJ)J

    move-result-wide v4

    invoke-static/range {v36 .. v36}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v14, v6}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v6

    move-object/from16 v15, v86

    invoke-virtual {v14, v15}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    invoke-static {v2, v3}, Ljava/lang/Math;->cos(D)D

    move-result-wide v8

    double-to-float v8, v8

    mul-float/2addr v7, v8

    add-float/2addr v7, v1

    invoke-virtual {v14, v15}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    invoke-static {v2, v3}, Ljava/lang/Math;->sin(D)D

    move-result-wide v2

    double-to-float v2, v2

    mul-float/2addr v8, v2

    add-float/2addr v8, v13

    invoke-static {v7, v8}, La/a;->P(FF)J

    move-result-wide v7

    const/4 v9, 0x0

    const/16 v10, 0x78

    const/16 v17, 0x0

    move-object/from16 v2, v16

    move-wide v3, v4

    move v5, v6

    move-wide v6, v7

    move/from16 v8, v17

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    add-int/lit8 v11, v11, 0x1

    goto :goto_a

    :sswitch_6
    move-object/from16 v16, v0

    move-object v0, v5

    move v1, v12

    move v8, v14

    move v12, v15

    const-string v3, "veil"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_c

    goto/16 :goto_b

    :cond_c
    new-instance v4, LV1/N;

    const/4 v2, 0x0

    invoke-direct {v4, v12, v13, v2}, LV1/N;-><init>(FFI)V

    new-instance v5, LV1/N;

    const/4 v2, 0x1

    invoke-direct {v5, v10, v13, v2}, LV1/N;-><init>(FFI)V

    new-instance v6, LV1/M;

    invoke-direct {v6, v13, v2}, LV1/M;-><init>(FI)V

    move-object/from16 v2, v16

    move-object v3, v0

    move v7, v1

    invoke-static/range {v2 .. v8}, Lm0/d;->H(Le0/d;LV1/I;LV1/N;LV1/N;LV1/M;FF)V

    goto/16 :goto_c

    :sswitch_7
    move-object/from16 v16, v0

    move-object v0, v5

    move v1, v12

    move v8, v14

    move v12, v15

    const-string v3, "tide"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_d

    goto/16 :goto_b

    :cond_d
    new-instance v4, LV1/N;

    const/4 v2, 0x2

    invoke-direct {v4, v12, v13, v2}, LV1/N;-><init>(FFI)V

    new-instance v5, LV1/N;

    const/4 v2, 0x3

    invoke-direct {v5, v10, v13, v2}, LV1/N;-><init>(FFI)V

    new-instance v6, LV1/M;

    const/4 v2, 0x2

    invoke-direct {v6, v13, v2}, LV1/M;-><init>(FI)V

    move-object/from16 v2, v16

    move-object v3, v0

    move v7, v1

    invoke-static/range {v2 .. v8}, Lm0/d;->E(Le0/d;LV1/I;LV1/N;LV1/N;LV1/M;FF)V

    goto/16 :goto_c

    :sswitch_8
    move-object/from16 v16, v0

    move-object v0, v5

    move v1, v12

    move v8, v14

    move v12, v15

    const-string v3, "fold"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_e

    goto :goto_b

    :cond_e
    new-instance v4, LV1/N;

    const/4 v2, 0x4

    invoke-direct {v4, v12, v13, v2}, LV1/N;-><init>(FFI)V

    new-instance v5, LV1/N;

    const/4 v2, 0x6

    invoke-direct {v5, v10, v13, v2}, LV1/N;-><init>(FFI)V

    new-instance v6, LV1/M;

    const/4 v2, 0x3

    invoke-direct {v6, v13, v2}, LV1/M;-><init>(FI)V

    move-object/from16 v2, v16

    move-object v3, v0

    move v7, v1

    invoke-static/range {v2 .. v8}, Lm0/d;->z(Le0/d;LV1/I;LV1/N;LV1/N;LV1/M;FF)V

    goto/16 :goto_c

    :sswitch_9
    move-object/from16 v16, v0

    move-object v0, v5

    move v1, v12

    move v8, v14

    move v12, v15

    const-string v3, "monolith"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_f

    goto :goto_b

    :cond_f
    new-instance v4, LV1/N;

    const/16 v2, 0xb

    invoke-direct {v4, v12, v13, v2}, LV1/N;-><init>(FFI)V

    new-instance v5, LV1/N;

    const/16 v2, 0xc

    invoke-direct {v5, v10, v13, v2}, LV1/N;-><init>(FFI)V

    new-instance v6, LV1/M;

    const/4 v2, 0x6

    invoke-direct {v6, v13, v2}, LV1/M;-><init>(FI)V

    move-object/from16 v2, v16

    move-object v3, v0

    move v7, v1

    invoke-static/range {v2 .. v8}, Lm0/d;->B(Le0/d;LV1/I;LV1/N;LV1/N;LV1/M;FF)V

    goto :goto_c

    :sswitch_a
    move-object/from16 v16, v0

    move-object v0, v5

    move v1, v12

    move v8, v14

    move v12, v15

    const-string v3, "ripple"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_10

    :goto_b
    new-instance v4, LV1/N;

    const/16 v2, 0xf

    invoke-direct {v4, v12, v13, v2}, LV1/N;-><init>(FFI)V

    new-instance v5, LV1/N;

    const/16 v2, 0x10

    invoke-direct {v5, v10, v13, v2}, LV1/N;-><init>(FFI)V

    new-instance v6, LV1/M;

    const/16 v2, 0x8

    invoke-direct {v6, v13, v2}, LV1/M;-><init>(FI)V

    move-object/from16 v2, v16

    move-object v3, v0

    move v7, v1

    invoke-static/range {v2 .. v8}, Lm0/d;->y(Le0/d;LV1/I;LV1/N;LV1/N;LV1/M;FF)V

    goto :goto_c

    :cond_10
    new-instance v4, LV1/N;

    const/16 v2, 0x11

    invoke-direct {v4, v12, v13, v2}, LV1/N;-><init>(FFI)V

    new-instance v5, LV1/N;

    const/16 v2, 0x12

    invoke-direct {v5, v10, v13, v2}, LV1/N;-><init>(FFI)V

    new-instance v6, LV1/M;

    const/16 v2, 0xa

    invoke-direct {v6, v13, v2}, LV1/M;-><init>(FI)V

    move-object/from16 v2, v16

    move-object v3, v0

    move v7, v1

    invoke-static/range {v2 .. v8}, Lm0/d;->D(Le0/d;LV1/I;LV1/N;LV1/N;LV1/M;FF)V

    :cond_11
    :goto_c
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    nop

    :sswitch_data_0
    .sparse-switch
        -0x377b49d0 -> :sswitch_a
        -0x13483dec -> :sswitch_9
        0x300c01 -> :sswitch_8
        0x3651b6 -> :sswitch_7
        0x372c12 -> :sswitch_6
        0x597c603 -> :sswitch_5
        0x651804a -> :sswitch_4
        0x658118c -> :sswitch_3
        0x688a5c1 -> :sswitch_2
        0x696dbc1 -> :sswitch_1
        0x416a099b -> :sswitch_0
    .end sparse-switch
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 55

    move-object/from16 v1, p0

    iget v0, v1, LR2/c;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, v1, LR2/c;->f:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashMap;

    move-object/from16 v2, p1

    check-cast v2, Lorg/json/JSONObject;

    iget-object v3, v1, LR2/c;->e:Ljava/lang/Object;

    check-cast v3, Lcom/ar/music/app/data/remote/YtMusicClient;

    invoke-static {v3, v0, v2}, Lcom/ar/music/app/data/remote/YtMusicClient;->c(Lcom/ar/music/app/data/remote/YtMusicClient;Ljava/util/LinkedHashMap;Lorg/json/JSONObject;)Lq2/y;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, v1, LR2/c;->f:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    move-object/from16 v2, p1

    check-cast v2, Lorg/json/JSONObject;

    iget-object v3, v1, LR2/c;->e:Ljava/lang/Object;

    check-cast v3, Lcom/ar/music/app/data/remote/YtMusicClient;

    invoke-static {v3, v0, v2}, Lcom/ar/music/app/data/remote/YtMusicClient;->j(Lcom/ar/music/app/data/remote/YtMusicClient;Ljava/util/ArrayList;Lorg/json/JSONObject;)Lq2/y;

    move-result-object v0

    return-object v0

    :pswitch_1
    move-object/from16 v0, p1

    check-cast v0, Lorg/json/JSONObject;

    iget-object v2, v1, LR2/c;->e:Ljava/lang/Object;

    check-cast v2, LE2/w;

    iget-object v3, v1, LR2/c;->f:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    invoke-static {v2, v3, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;->d(LE2/w;Ljava/lang/String;Lorg/json/JSONObject;)Lq2/y;

    move-result-object v0

    return-object v0

    :pswitch_2
    move-object/from16 v0, p1

    check-cast v0, Ljava/lang/Throwable;

    iget-object v0, v1, LR2/c;->f:Ljava/lang/Object;

    check-cast v0, LY2/b;

    iget-object v0, v0, LY2/b;->e:Ljava/lang/Object;

    iget-object v2, v1, LR2/c;->e:Ljava/lang/Object;

    check-cast v2, LY2/c;

    invoke-virtual {v2, v0}, LY2/c;->e(Ljava/lang/Object;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_3
    move-object/from16 v0, p1

    check-cast v0, Le0/d;

    const-string v2, "$this$Canvas"

    invoke-static {v2, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v2

    invoke-static {v2, v3}, Lb0/f;->e(J)F

    move-result v9

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v2

    invoke-static {v2, v3}, Lb0/f;->b(J)F

    move-result v10

    iget-object v2, v1, LR2/c;->e:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v3

    iget-object v4, v1, LR2/c;->f:Ljava/lang/Object;

    move-object v13, v4

    check-cast v13, Ljava/util/List;

    const v11, 0x3f333333    # 0.7f

    const/4 v14, 0x2

    const/4 v12, 0x1

    const v4, -0xa97d05d

    const/high16 v15, 0x3f000000    # 0.5f

    const v16, 0x3ee66666    # 0.45f

    const v17, 0x3ed70a3d    # 0.42f

    const v18, 0x3e4ccccd    # 0.2f

    const/4 v8, 0x3

    const/4 v7, 0x4

    const/4 v5, 0x0

    if-eq v3, v4, :cond_8

    const v4, 0x6ea27b3a

    if-eq v3, v4, :cond_5

    const v4, 0x71e9c6be

    if-eq v3, v4, :cond_0

    :goto_0
    move/from16 v19, v15

    move v15, v5

    goto/16 :goto_6

    :cond_0
    const-string v3, "scatter"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    goto :goto_0

    :cond_1
    int-to-float v2, v8

    invoke-interface {v0, v2}, LP0/b;->E(F)F

    move-result v15

    sub-float/2addr v9, v15

    const/high16 v16, 0x40000000    # 2.0f

    div-float v12, v9, v16

    sub-float/2addr v10, v15

    div-float v11, v10, v16

    move v9, v5

    :goto_1
    if-ge v9, v14, :cond_a

    move v10, v5

    :goto_2
    if-ge v10, v14, :cond_4

    mul-int/lit8 v2, v9, 0x2

    add-int/2addr v2, v10

    invoke-interface {v13}, Ljava/util/List;->size()I

    move-result v3

    rem-int/2addr v2, v3

    invoke-interface {v13, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc0/u;

    iget-wide v3, v2, Lc0/u;->a:J

    int-to-float v2, v10

    add-float v6, v12, v15

    mul-float/2addr v6, v2

    const/high16 v2, -0x40000000    # -2.0f

    if-nez v10, :cond_2

    move v8, v2

    goto :goto_3

    :cond_2
    move/from16 v8, v16

    :goto_3
    add-float/2addr v6, v8

    int-to-float v8, v9

    add-float v17, v11, v15

    mul-float v17, v17, v8

    if-nez v9, :cond_3

    goto :goto_4

    :cond_3
    move/from16 v2, v16

    :goto_4
    add-float v2, v17, v2

    invoke-static {v6, v2}, La/a;->P(FF)J

    move-result-wide v17

    invoke-static {v12, v11}, Lp3/d;->m(FF)J

    move-result-wide v19

    int-to-float v2, v7

    invoke-interface {v0, v2}, LP0/b;->E(F)F

    move-result v2

    invoke-static {v2, v2}, Lp3/l;->f(FF)J

    move-result-wide v21

    const/16 v23, 0xf0

    const/16 v24, 0x0

    move-object v2, v0

    move v8, v5

    move-wide/from16 v5, v17

    move/from16 p1, v15

    move v15, v8

    move-wide/from16 v7, v19

    move/from16 v17, v9

    move/from16 v18, v10

    move-wide/from16 v9, v21

    move/from16 v19, v11

    move-object/from16 v11, v24

    move/from16 v20, v12

    move/from16 v12, v23

    invoke-static/range {v2 .. v12}, Le0/d;->Q(Le0/d;JJJJLe0/g;I)V

    add-int/lit8 v10, v18, 0x1

    move v5, v15

    move/from16 v9, v17

    move/from16 v11, v19

    move/from16 v12, v20

    const/4 v7, 0x4

    move/from16 v15, p1

    goto :goto_2

    :cond_4
    move/from16 v17, v9

    move/from16 v19, v11

    move/from16 v20, v12

    move/from16 p1, v15

    move v15, v5

    add-int/lit8 v9, v17, 0x1

    const/4 v7, 0x4

    move/from16 v15, p1

    goto :goto_1

    :cond_5
    move/from16 v19, v15

    move v15, v5

    const-string v3, "paper-crush"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_6

    goto/16 :goto_6

    :cond_6
    const v2, 0x3e19999a    # 0.15f

    mul-float/2addr v2, v9

    mul-float v3, v10, v18

    invoke-static {v2, v3}, La/a;->P(FF)J

    move-result-wide v2

    new-instance v4, Lb0/c;

    invoke-direct {v4, v2, v3}, Lb0/c;-><init>(J)V

    const/high16 v2, 0x3f400000    # 0.75f

    mul-float/2addr v2, v9

    const v3, 0x3dcccccd    # 0.1f

    mul-float v5, v10, v3

    invoke-static {v2, v5}, La/a;->P(FF)J

    move-result-wide v5

    new-instance v2, Lb0/c;

    invoke-direct {v2, v5, v6}, Lb0/c;-><init>(J)V

    const v5, 0x3f666666    # 0.9f

    mul-float v6, v9, v5

    mul-float/2addr v11, v10

    invoke-static {v6, v11}, La/a;->P(FF)J

    move-result-wide v6

    new-instance v11, Lb0/c;

    invoke-direct {v11, v6, v7}, Lb0/c;-><init>(J)V

    const v6, 0x3ecccccd    # 0.4f

    mul-float/2addr v6, v9

    mul-float/2addr v5, v10

    invoke-static {v6, v5}, La/a;->P(FF)J

    move-result-wide v5

    new-instance v7, Lb0/c;

    invoke-direct {v7, v5, v6}, Lb0/c;-><init>(J)V

    mul-float/2addr v9, v3

    const v3, 0x3f19999a    # 0.6f

    mul-float/2addr v10, v3

    invoke-static {v9, v10}, La/a;->P(FF)J

    move-result-wide v5

    new-instance v3, Lb0/c;

    invoke-direct {v3, v5, v6}, Lb0/c;-><init>(J)V

    filled-new-array {v4, v2, v11, v7, v3}, [Lb0/c;

    move-result-object v2

    invoke-static {v2}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v11

    invoke-static {}, Lc0/p;->h()Lc0/i;

    move-result-object v3

    invoke-interface {v11, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lb0/c;

    iget-wide v4, v2, Lb0/c;->a:J

    invoke-static {v4, v5}, Lb0/c;->d(J)F

    move-result v2

    invoke-interface {v11, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lb0/c;

    iget-wide v4, v4, Lb0/c;->a:J

    invoke-static {v4, v5}, Lb0/c;->e(J)F

    move-result v4

    invoke-virtual {v3, v2, v4}, Lc0/i;->g(FF)V

    invoke-static {v11}, Lr2/l;->F(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_7

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lb0/c;

    iget-wide v4, v4, Lb0/c;->a:J

    invoke-static {v4, v5}, Lb0/c;->d(J)F

    move-result v6

    invoke-static {v4, v5}, Lb0/c;->e(J)F

    move-result v4

    invoke-virtual {v3, v6, v4}, Lc0/i;->f(FF)V

    goto :goto_5

    :cond_7
    invoke-virtual {v3}, Lc0/i;->c()V

    invoke-interface {v13, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc0/u;

    iget-wide v4, v2, Lc0/u;->a:J

    const/16 v7, 0x3c

    const/4 v6, 0x0

    move-object v2, v0

    invoke-static/range {v2 .. v7}, Le0/d;->n(Le0/d;Lc0/i;JLe0/g;I)V

    invoke-interface {v13, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc0/u;

    iget-wide v3, v2, Lc0/u;->a:J

    invoke-interface {v11, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lb0/c;

    iget-wide v5, v2, Lb0/c;->a:J

    invoke-interface {v11, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lb0/c;

    iget-wide v9, v2, Lb0/c;->a:J

    int-to-float v15, v12

    invoke-interface {v0, v15}, LP0/b;->E(F)F

    move-result v16

    const/16 v17, 0x1f0

    const/16 v18, 0x0

    move-object v2, v0

    move-wide v7, v9

    move/from16 v9, v16

    move/from16 v10, v18

    move-object/from16 v27, v11

    move/from16 v11, v17

    invoke-static/range {v2 .. v11}, Le0/d;->s(Le0/d;JJJFII)V

    invoke-interface {v13, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc0/u;

    iget-wide v3, v2, Lc0/u;->a:J

    move-object/from16 v11, v27

    invoke-interface {v11, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lb0/c;

    iget-wide v5, v2, Lb0/c;->a:J

    const/4 v7, 0x3

    invoke-interface {v11, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lb0/c;

    iget-wide v7, v2, Lb0/c;->a:J

    invoke-interface {v0, v15}, LP0/b;->E(F)F

    move-result v9

    const/16 v12, 0x1f0

    const/4 v10, 0x0

    move-object v2, v0

    move-object/from16 v28, v11

    move v11, v12

    invoke-static/range {v2 .. v11}, Le0/d;->s(Le0/d;JJJFII)V

    invoke-interface {v13, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc0/u;

    iget-wide v3, v2, Lc0/u;->a:J

    move-object/from16 v2, v28

    invoke-interface {v2, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lb0/c;

    iget-wide v5, v5, Lb0/c;->a:J

    const/4 v7, 0x4

    invoke-interface {v2, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lb0/c;

    iget-wide v7, v2, Lb0/c;->a:J

    invoke-interface {v0, v15}, LP0/b;->E(F)F

    move-result v9

    const/16 v11, 0x1f0

    const/4 v10, 0x0

    move-object v2, v0

    invoke-static/range {v2 .. v11}, Le0/d;->s(Le0/d;JJJFII)V

    goto/16 :goto_8

    :cond_8
    move v7, v8

    move/from16 v19, v15

    move v15, v5

    const-string v3, "disappear"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_9

    :goto_6
    move v5, v15

    const/4 v11, 0x4

    :goto_7
    if-ge v5, v11, :cond_a

    new-array v2, v14, [Lc0/u;

    invoke-interface {v13}, Ljava/util/List;->size()I

    move-result v3

    rem-int v3, v5, v3

    invoke-interface {v13, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    aput-object v3, v2, v15

    add-int/lit8 v18, v5, 0x1

    invoke-interface {v13}, Ljava/util/List;->size()I

    move-result v3

    rem-int v3, v18, v3

    invoke-interface {v13, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    aput-object v3, v2, v12

    invoke-static {v2}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v21

    new-instance v3, Lc0/C;

    const-wide/16 v23, 0x0

    const/16 v27, 0x0

    const/16 v22, 0x0

    const-wide v25, 0x7f8000007f800000L    # 1.404448428688076E306

    move-object/from16 v20, v3

    invoke-direct/range {v20 .. v27}, Lc0/C;-><init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V

    int-to-float v2, v5

    const v4, 0x3d8f5c29    # 0.07f

    mul-float/2addr v4, v2

    sub-float v4, v17, v4

    mul-float/2addr v4, v9

    const v5, 0x3d23d70a    # 0.04f

    mul-float/2addr v2, v5

    add-float v2, v2, v16

    mul-float/2addr v2, v9

    mul-float v5, v10, v19

    invoke-static {v2, v5}, La/a;->P(FF)J

    move-result-wide v5

    const/16 v8, 0x78

    const/4 v7, 0x0

    move-object v2, v0

    invoke-static/range {v2 .. v8}, Le0/d;->C(Le0/d;Lc0/N;FJFI)V

    move/from16 v5, v18

    goto :goto_7

    :cond_9
    new-array v2, v7, [Lc0/u;

    invoke-interface {v13, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    aput-object v3, v2, v15

    invoke-interface {v13, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    aput-object v3, v2, v12

    sget-wide v3, Lc0/u;->g:J

    new-instance v5, Lc0/u;

    invoke-direct {v5, v3, v4}, Lc0/u;-><init>(J)V

    aput-object v5, v2, v14

    invoke-static {v2}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    const-wide/16 v3, 0x0

    const/4 v5, 0x0

    const/16 v6, 0xe

    invoke-static {v2, v3, v4, v5, v6}, LI0/E;->q(Ljava/util/List;JFI)Lc0/J;

    move-result-object v3

    mul-float v4, v9, v11

    mul-float v2, v9, v16

    mul-float v15, v10, v19

    invoke-static {v2, v15}, La/a;->P(FF)J

    move-result-wide v5

    const/16 v8, 0x78

    const/4 v7, 0x0

    move-object v2, v0

    invoke-static/range {v2 .. v8}, Le0/d;->C(Le0/d;Lc0/N;FJFI)V

    invoke-interface {v13, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc0/u;

    iget-wide v2, v2, Lc0/u;->a:J

    invoke-static {v11, v2, v3}, Lc0/u;->c(FJ)J

    move-result-wide v3

    mul-float v5, v9, v18

    const v2, 0x3f3851ec    # 0.72f

    mul-float/2addr v9, v2

    mul-float v10, v10, v17

    invoke-static {v9, v10}, La/a;->P(FF)J

    move-result-wide v6

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v10, 0x78

    move-object v2, v0

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    :cond_a
    :goto_8
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_4
    move-object/from16 v0, p1

    check-cast v0, Lb0/c;

    iget-wide v2, v0, Lb0/c;->a:J

    invoke-static {v2, v3}, Lb0/c;->d(J)F

    move-result v0

    iget-object v2, v1, LR2/c;->e:Ljava/lang/Object;

    check-cast v2, LJ/g0;

    invoke-virtual {v2}, LJ/g0;->f()I

    move-result v2

    int-to-float v2, v2

    div-float/2addr v0, v2

    const/4 v2, 0x0

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v0, v2, v3}, LE1/b;->B(FFF)F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    iget-object v2, v1, LR2/c;->f:Ljava/lang/Object;

    check-cast v2, LJ/c0;

    invoke-interface {v2, v0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_5
    move-object/from16 v0, p1

    check-cast v0, Ly/Y;

    const-string v2, "$this$KeyboardActions"

    invoke-static {v2, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, v1, LR2/c;->e:Ljava/lang/Object;

    check-cast v0, LV1/S2;

    iget-object v2, v1, LR2/c;->f:Ljava/lang/Object;

    check-cast v2, LJ/c0;

    invoke-static {v2, v0}, Landroid/support/v4/media/session/b;->r(LJ/c0;LV1/S2;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_6
    move-object/from16 v0, p1

    check-cast v0, Ljava/lang/Float;

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    iget-object v2, v1, LR2/c;->e:Ljava/lang/Object;

    check-cast v2, LV1/S2;

    iget-object v2, v2, LV1/S2;->m:LT2/Q;

    :cond_b
    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, LV1/j4;

    iget-object v5, v4, LV1/j4;->k:Ljava/util/Map;

    const/4 v6, 0x0

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v0, v6, v7}, LE1/b;->B(FFF)F

    move-result v6

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    const-string v7, "<this>"

    invoke-static {v7, v5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v5}, Ljava/util/Map;->isEmpty()Z

    move-result v7

    iget-object v8, v1, LR2/c;->f:Ljava/lang/Object;

    check-cast v8, Ljava/lang/String;

    if-eqz v7, :cond_c

    invoke-static {v8, v6}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v5

    const-string v6, "singletonMap(...)"

    invoke-static {v6, v5}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    move-object v14, v5

    goto :goto_9

    :cond_c
    new-instance v7, Ljava/util/LinkedHashMap;

    invoke-direct {v7, v5}, Ljava/util/LinkedHashMap;-><init>(Ljava/util/Map;)V

    invoke-virtual {v7, v8, v6}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v14, v7

    :goto_9
    const/16 v52, 0x0

    const/16 v53, -0x401

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const-wide/16 v36, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const v54, 0xffff

    invoke-static/range {v4 .. v54}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_b

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_7
    move-object/from16 v2, p1

    check-cast v2, Lcom/ar/music/app/data/Settings;

    const-string v0, "s"

    invoke-static {v0, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, v1, LR2/c;->e:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v3

    iget-object v4, v1, LR2/c;->f:Ljava/lang/Object;

    move-object/from16 v28, v4

    check-cast v28, Ljava/lang/String;

    sparse-switch v3, :sswitch_data_0

    goto/16 :goto_a

    :sswitch_0
    const-string v3, "quality"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_d

    goto/16 :goto_a

    :cond_d
    const v26, 0x7ffffd

    const/16 v27, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    move-object/from16 v4, v28

    invoke-static/range {v2 .. v27}, Lcom/ar/music/app/data/Settings;->copy$default(Lcom/ar/music/app/data/Settings;Ljava/lang/String;Ljava/lang/String;FFFFFFFZLjava/lang/String;Ljava/lang/String;ZIZFZLjava/util/List;FZZZFILjava/lang/Object;)Lcom/ar/music/app/data/Settings;

    move-result-object v2

    goto/16 :goto_a

    :sswitch_1
    const-string v3, "theme"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_e

    goto/16 :goto_a

    :cond_e
    const v26, 0x7ffffe

    const/16 v27, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    move-object/from16 v3, v28

    invoke-static/range {v2 .. v27}, Lcom/ar/music/app/data/Settings;->copy$default(Lcom/ar/music/app/data/Settings;Ljava/lang/String;Ljava/lang/String;FFFFFFFZLjava/lang/String;Ljava/lang/String;ZIZFZLjava/util/List;FZZZFILjava/lang/Object;)Lcom/ar/music/app/data/Settings;

    move-result-object v2

    goto :goto_a

    :sswitch_2
    const-string v3, "artworkTransition"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_f

    goto :goto_a

    :cond_f
    const v26, 0x7ffbff

    const/16 v27, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    move-object/from16 v13, v28

    invoke-static/range {v2 .. v27}, Lcom/ar/music/app/data/Settings;->copy$default(Lcom/ar/music/app/data/Settings;Ljava/lang/String;Ljava/lang/String;FFFFFFFZLjava/lang/String;Ljava/lang/String;ZIZFZLjava/util/List;FZZZFILjava/lang/Object;)Lcom/ar/music/app/data/Settings;

    move-result-object v2

    goto :goto_a

    :sswitch_3
    const-string v3, "lyricStyle"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_10

    goto :goto_a

    :cond_10
    const v26, 0x7ff7ff

    const/16 v27, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    move-object/from16 v14, v28

    invoke-static/range {v2 .. v27}, Lcom/ar/music/app/data/Settings;->copy$default(Lcom/ar/music/app/data/Settings;Ljava/lang/String;Ljava/lang/String;FFFFFFFZLjava/lang/String;Ljava/lang/String;ZIZFZLjava/util/List;FZZZFILjava/lang/Object;)Lcom/ar/music/app/data/Settings;

    move-result-object v2

    :goto_a
    return-object v2

    :pswitch_8
    move-object/from16 v0, p1

    check-cast v0, Lc0/M;

    const-string v2, "$this$graphicsLayer"

    invoke-static {v2, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v2, v1, LR2/c;->e:Ljava/lang/Object;

    check-cast v2, LJ/X0;

    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    invoke-virtual {v0, v3}, Lc0/M;->j(F)V

    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-virtual {v0, v2}, Lc0/M;->k(F)V

    const/4 v2, 0x0

    const/high16 v3, 0x3f000000    # 0.5f

    invoke-static {v2, v3}, Lc0/p;->i(FF)J

    move-result-wide v2

    invoke-virtual {v0, v2, v3}, Lc0/M;->z(J)V

    iget-object v2, v1, LR2/c;->f:Ljava/lang/Object;

    check-cast v2, LJ/X0;

    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-virtual {v0, v2}, Lc0/M;->c(F)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_9
    invoke-direct/range {p0 .. p1}, LR2/c;->d(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_a
    move-object/from16 v0, p1

    check-cast v0, LJ/J;

    const-string v2, "$this$DisposableEffect"

    invoke-static {v2, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, v1, LR2/c;->e:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Landroid/app/Activity;

    if-nez v2, :cond_11

    new-instance v0, LV1/G;

    const/4 v2, 0x0

    invoke-direct {v0, v2}, LV1/G;-><init>(I)V

    goto/16 :goto_10

    :cond_11
    new-instance v3, LU1/g;

    invoke-direct {v3, v2}, LU1/g;-><init>(Landroid/app/Activity;)V

    new-instance v0, LV1/A;

    iget-object v4, v1, LR2/c;->f:Ljava/lang/Object;

    check-cast v4, LV1/S2;

    const/4 v5, 0x1

    invoke-direct {v0, v4, v5}, LV1/A;-><init>(LV1/S2;I)V

    iput-object v0, v3, LU1/g;->o:LV1/A;

    iget-boolean v0, v3, LU1/g;->k:Z

    if-eqz v0, :cond_12

    goto :goto_f

    :cond_12
    const/4 v0, 0x1

    iput-boolean v0, v3, LU1/g;->k:Z

    const/high16 v4, 0x42700000    # 60.0f

    :try_start_0
    invoke-static {v2}, LE0/h;->k(Landroid/app/Activity;)Landroid/view/Display;

    move-result-object v0

    if-eqz v0, :cond_13

    invoke-virtual {v0}, Landroid/view/Display;->getRefreshRate()F

    move-result v0

    goto :goto_b

    :catchall_0
    move-exception v0

    goto :goto_c

    :cond_13
    move v0, v4

    :goto_b
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_d

    :goto_c
    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    :goto_d
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    instance-of v5, v0, Lq2/k;

    if-eqz v5, :cond_14

    move-object v0, v4

    :cond_14
    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    iput v0, v3, LU1/g;->j:F

    :try_start_1
    invoke-virtual {v2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    iget-object v4, v3, LU1/g;->p:LU1/d;

    iget-object v5, v3, LU1/g;->b:Landroid/os/Handler;

    invoke-virtual {v0, v4, v5}, Landroid/view/Window;->addOnFrameMetricsAvailableListener(Landroid/view/Window$OnFrameMetricsAvailableListener;Landroid/os/Handler;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_e

    :catchall_1
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_e
    new-instance v0, LU1/e;

    invoke-direct {v0, v3}, LU1/e;-><init>(LU1/g;)V

    iput-object v0, v3, LU1/g;->n:LU1/e;

    :try_start_2
    invoke-virtual {v2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v2

    invoke-virtual {v2, v0}, Landroid/view/ViewTreeObserver;->addOnDrawListener(Landroid/view/ViewTreeObserver$OnDrawListener;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_f

    :catchall_2
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_f
    new-instance v0, LS0/b;

    const/4 v2, 0x1

    invoke-direct {v0, v2, v3}, LS0/b;-><init>(ILjava/lang/Object;)V

    :goto_10
    return-object v0

    :pswitch_b
    move-object/from16 v0, p1

    check-cast v0, Ljava/lang/Throwable;

    iget-object v0, v1, LR2/c;->e:Ljava/lang/Object;

    check-cast v0, LR2/d;

    iget-object v0, v0, LR2/d;->f:Landroid/os/Handler;

    iget-object v2, v1, LR2/c;->f:Ljava/lang/Object;

    check-cast v2, Lcom/google/common/util/concurrent/u;

    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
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

    :sswitch_data_0
    .sparse-switch
        -0x3a3f936e -> :sswitch_3
        -0x2399bf97 -> :sswitch_2
        0x69375c9 -> :sswitch_1
        0x26d0c0ff -> :sswitch_0
    .end sparse-switch
.end method
