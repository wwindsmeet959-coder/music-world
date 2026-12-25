.class public final synthetic LV1/g0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LW1/a;

.field public final synthetic f:F

.field public final synthetic g:F


# direct methods
.method public synthetic constructor <init>(LW1/a;FFI)V
    .locals 0

    iput p4, p0, LV1/g0;->d:I

    iput-object p1, p0, LV1/g0;->e:LW1/a;

    iput p2, p0, LV1/g0;->f:F

    iput p3, p0, LV1/g0;->g:F

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    move-object/from16 v0, p0

    iget v1, v0, LV1/g0;->d:I

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, Le0/d;

    const-string v2, "$this$Canvas"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v2, 0x5

    int-to-float v2, v2

    invoke-interface {v1, v2}, LP0/b;->E(F)F

    move-result v13

    invoke-interface {v1}, Le0/d;->b()J

    move-result-wide v2

    invoke-static {v2, v3}, Lb0/f;->b(J)F

    move-result v2

    const/high16 v3, 0x40000000    # 2.0f

    div-float v14, v2, v3

    iget-object v15, v0, LV1/g0;->e:LW1/a;

    iget-wide v4, v15, LW1/a;->g:J

    const v2, 0x3f0ccccd    # 0.55f

    invoke-static {v2, v4, v5}, Lc0/u;->c(FJ)J

    move-result-wide v4

    div-float v12, v13, v3

    sub-float v11, v14, v12

    const/4 v9, 0x0

    invoke-static {v9, v11}, La/a;->P(FF)J

    move-result-wide v6

    invoke-interface {v1}, Le0/d;->b()J

    move-result-wide v2

    invoke-static {v2, v3}, Lb0/f;->e(J)F

    move-result v2

    invoke-static {v2, v13}, Lp3/d;->m(FF)J

    move-result-wide v16

    invoke-static {v12, v12}, Lp3/l;->f(FF)J

    move-result-wide v18

    const/16 v20, 0xf0

    const/16 v21, 0x0

    move-object v2, v1

    move-wide v3, v4

    move-wide v5, v6

    move-wide/from16 v7, v16

    move-wide/from16 v9, v18

    move/from16 p1, v14

    move v14, v11

    move-object/from16 v11, v21

    move/from16 v22, v12

    move/from16 v12, v20

    invoke-static/range {v2 .. v12}, Le0/d;->Q(Le0/d;JJJJLe0/g;I)V

    iget v2, v0, LV1/g0;->f:F

    const/4 v12, 0x0

    cmpl-float v3, v2, v12

    if-lez v3, :cond_0

    iget-wide v3, v15, LW1/a;->d:J

    const v5, 0x3ee66666    # 0.45f

    invoke-static {v5, v3, v4}, Lc0/u;->c(FJ)J

    move-result-wide v3

    invoke-static {v12, v14}, La/a;->P(FF)J

    move-result-wide v5

    invoke-interface {v1}, Le0/d;->b()J

    move-result-wide v7

    invoke-static {v7, v8}, Lb0/f;->e(J)F

    move-result v7

    mul-float/2addr v7, v2

    invoke-static {v7, v13}, Lp3/d;->m(FF)J

    move-result-wide v7

    move/from16 v11, v22

    invoke-static {v11, v11}, Lp3/l;->f(FF)J

    move-result-wide v9

    const/16 v16, 0xf0

    const/16 v17, 0x0

    move-object v2, v1

    move/from16 v23, v11

    move-object/from16 v11, v17

    move/from16 v17, v13

    move v13, v12

    move/from16 v12, v16

    invoke-static/range {v2 .. v12}, Le0/d;->Q(Le0/d;JJJJLe0/g;I)V

    goto :goto_0

    :cond_0
    move/from16 v17, v13

    move/from16 v23, v22

    move v13, v12

    :goto_0
    iget v12, v0, LV1/g0;->g:F

    cmpl-float v2, v12, v13

    if-lez v2, :cond_1

    new-instance v2, Lc0/u;

    iget-wide v3, v15, LW1/a;->h:J

    invoke-direct {v2, v3, v4}, Lc0/u;-><init>(J)V

    new-instance v3, Lc0/u;

    iget-wide v4, v15, LW1/a;->i:J

    invoke-direct {v3, v4, v5}, Lc0/u;-><init>(J)V

    filled-new-array {v2, v3}, [Lc0/u;

    move-result-object v2

    invoke-static {v2}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    invoke-static {v2}, LI0/E;->m(Ljava/util/List;)Lc0/C;

    move-result-object v3

    invoke-static {v13, v14}, La/a;->P(FF)J

    move-result-wide v4

    invoke-interface {v1}, Le0/d;->b()J

    move-result-wide v6

    invoke-static {v6, v7}, Lb0/f;->e(J)F

    move-result v2

    mul-float/2addr v2, v12

    move/from16 v6, v17

    invoke-static {v2, v6}, LE1/b;->y(FF)F

    move-result v2

    invoke-static {v2, v6}, Lp3/d;->m(FF)J

    move-result-wide v6

    move/from16 v13, v23

    invoke-static {v13, v13}, Lp3/l;->f(FF)J

    move-result-wide v8

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/16 v13, 0xf0

    move-object v2, v1

    move v14, v12

    move v12, v13

    invoke-static/range {v2 .. v12}, Le0/d;->T(Le0/d;Lc0/p;JJJFLe0/c;I)V

    goto :goto_1

    :cond_1
    move v14, v12

    :goto_1
    invoke-interface {v1}, Le0/d;->b()J

    move-result-wide v2

    invoke-static {v2, v3}, Lb0/f;->e(J)F

    move-result v2

    mul-float/2addr v2, v14

    const/16 v3, 0x8

    int-to-float v3, v3

    invoke-interface {v1, v3}, LP0/b;->E(F)F

    move-result v4

    invoke-interface {v1}, Le0/d;->b()J

    move-result-wide v5

    invoke-static {v5, v6}, Lb0/f;->e(J)F

    move-result v5

    invoke-interface {v1, v3}, LP0/b;->E(F)F

    move-result v6

    sub-float/2addr v5, v6

    invoke-static {v2, v4, v5}, LE1/b;->B(FFF)F

    move-result v11

    sget-wide v4, Lc0/u;->b:J

    const v2, 0x3e3851ec    # 0.18f

    invoke-static {v2, v4, v5}, Lc0/u;->c(FJ)J

    move-result-wide v4

    invoke-interface {v1, v3}, LP0/b;->E(F)F

    move-result v6

    const-wide/high16 v2, 0x3ff8000000000000L    # 1.5

    double-to-float v2, v2

    invoke-interface {v1, v2}, LP0/b;->E(F)F

    move-result v2

    add-float v2, v2, p1

    invoke-static {v11, v2}, La/a;->P(FF)J

    move-result-wide v7

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/16 v12, 0x78

    move-object v2, v1

    move-wide v3, v4

    move v5, v6

    move-wide v6, v7

    move v8, v9

    move-object v9, v10

    move v10, v12

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    sget-wide v3, Lc0/u;->d:J

    const/4 v2, 0x7

    int-to-float v2, v2

    invoke-interface {v1, v2}, LP0/b;->E(F)F

    move-result v5

    move/from16 v12, p1

    invoke-static {v11, v12}, La/a;->P(FF)J

    move-result-wide v6

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v10, 0x78

    move-object v2, v1

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    const/4 v2, 0x3

    int-to-float v2, v2

    invoke-interface {v1, v2}, LP0/b;->E(F)F

    move-result v5

    invoke-static {v11, v12}, La/a;->P(FF)J

    move-result-wide v6

    const/4 v8, 0x0

    const/4 v9, 0x0

    iget-wide v3, v15, LW1/a;->h:J

    const/16 v10, 0x78

    move-object v2, v1

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, Le0/d;

    const-string v2, "$this$Canvas"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v2, 0x6

    int-to-float v2, v2

    invoke-interface {v1, v2}, LP0/b;->E(F)F

    move-result v13

    invoke-interface {v1}, Le0/d;->b()J

    move-result-wide v2

    invoke-static {v2, v3}, Lb0/f;->b(J)F

    move-result v2

    const/high16 v14, 0x40000000    # 2.0f

    div-float v15, v2, v14

    iget-object v12, v0, LV1/g0;->e:LW1/a;

    iget-boolean v2, v12, LW1/a;->a:Z

    if-eqz v2, :cond_2

    sget-wide v2, Lc0/u;->d:J

    const v4, 0x3e0f5c29    # 0.14f

    :goto_2
    invoke-static {v4, v2, v3}, Lc0/u;->c(FJ)J

    move-result-wide v2

    move-wide v3, v2

    goto :goto_3

    :cond_2
    sget-wide v2, Lc0/u;->b:J

    const v4, 0x3dcccccd    # 0.1f

    goto :goto_2

    :goto_3
    div-float v11, v13, v14

    sub-float v9, v15, v11

    const/4 v10, 0x0

    invoke-static {v10, v9}, La/a;->P(FF)J

    move-result-wide v5

    invoke-interface {v1}, Le0/d;->b()J

    move-result-wide v7

    invoke-static {v7, v8}, Lb0/f;->e(J)F

    move-result v2

    invoke-static {v2, v13}, Lp3/d;->m(FF)J

    move-result-wide v7

    invoke-static {v11, v11}, Lp3/l;->f(FF)J

    move-result-wide v16

    const/16 v18, 0xf0

    const/16 v19, 0x0

    move-object v2, v1

    move/from16 v24, v9

    move/from16 v20, v10

    move-wide/from16 v9, v16

    move/from16 v25, v11

    move-object/from16 v11, v19

    move-object v14, v12

    move/from16 v12, v18

    invoke-static/range {v2 .. v12}, Le0/d;->Q(Le0/d;JJJJLe0/g;I)V

    invoke-interface {v1}, Le0/d;->b()J

    move-result-wide v2

    invoke-static {v2, v3}, Lb0/f;->e(J)F

    move-result v2

    iget v12, v0, LV1/g0;->f:F

    sub-float/2addr v2, v12

    iget v11, v0, LV1/g0;->g:F

    mul-float/2addr v2, v11

    cmpl-float v3, v2, v20

    iget-wide v8, v14, LW1/a;->h:J

    if-lez v3, :cond_3

    const/high16 v3, 0x3f400000    # 0.75f

    invoke-static {v3, v8, v9}, Lc0/u;->c(FJ)J

    move-result-wide v3

    new-instance v5, Lc0/u;

    invoke-direct {v5, v3, v4}, Lc0/u;-><init>(J)V

    new-instance v3, Lc0/u;

    invoke-direct {v3, v8, v9}, Lc0/u;-><init>(J)V

    filled-new-array {v5, v3}, [Lc0/u;

    move-result-object v3

    invoke-static {v3}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-static {v3}, LI0/E;->m(Ljava/util/List;)Lc0/C;

    move-result-object v3

    const/high16 v4, 0x40000000    # 2.0f

    div-float v5, v12, v4

    move/from16 v4, v24

    invoke-static {v5, v4}, La/a;->P(FF)J

    move-result-wide v4

    invoke-static {v2, v13}, LE1/b;->y(FF)F

    move-result v2

    invoke-static {v2, v13}, Lp3/d;->m(FF)J

    move-result-wide v6

    move/from16 v13, v25

    invoke-static {v13, v13}, Lp3/l;->f(FF)J

    move-result-wide v13

    const/4 v10, 0x0

    const/16 v16, 0x0

    const/16 v17, 0xf0

    move-object v2, v1

    move-wide/from16 v26, v8

    move-wide v8, v13

    move v13, v11

    move-object/from16 v11, v16

    move v14, v12

    move/from16 v12, v17

    invoke-static/range {v2 .. v12}, Le0/d;->T(Le0/d;Lc0/p;JJJFLe0/c;I)V

    :goto_4
    const/high16 v2, 0x40000000    # 2.0f

    goto :goto_5

    :cond_3
    move-wide/from16 v26, v8

    move v13, v11

    move v14, v12

    goto :goto_4

    :goto_5
    div-float v11, v14, v2

    invoke-interface {v1}, Le0/d;->b()J

    move-result-wide v2

    invoke-static {v2, v3}, Lb0/f;->e(J)F

    move-result v2

    sub-float/2addr v2, v14

    mul-float/2addr v2, v13

    add-float v12, v2, v11

    sget-wide v2, Lc0/u;->b:J

    const v4, 0x3e3851ec    # 0.18f

    invoke-static {v4, v2, v3}, Lc0/u;->c(FJ)J

    move-result-wide v3

    const/4 v2, 0x2

    int-to-float v2, v2

    invoke-interface {v1, v2}, LP0/b;->E(F)F

    move-result v5

    add-float/2addr v5, v11

    invoke-interface {v1, v2}, LP0/b;->E(F)F

    move-result v2

    add-float/2addr v2, v15

    invoke-static {v12, v2}, La/a;->P(FF)J

    move-result-wide v6

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v10, 0x78

    move-object v2, v1

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    sget-wide v3, Lc0/u;->d:J

    invoke-static {v12, v15}, La/a;->P(FF)J

    move-result-wide v6

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v10, 0x78

    move-object v2, v1

    move v5, v11

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    const v2, 0x3f0ccccd    # 0.55f

    move-wide/from16 v3, v26

    invoke-static {v2, v3, v4}, Lc0/u;->c(FJ)J

    move-result-wide v3

    const/high16 v2, 0x40c00000    # 6.0f

    div-float v5, v14, v2

    invoke-static {v12, v15}, La/a;->P(FF)J

    move-result-wide v6

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v10, 0x78

    move-object v2, v1

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
