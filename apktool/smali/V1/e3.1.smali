.class public final synthetic LV1/e3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Z

.field public final synthetic f:[F

.field public final synthetic g:Z

.field public final synthetic h:J

.field public final synthetic i:J

.field public final synthetic j:Lo/E;


# direct methods
.method public synthetic constructor <init>(IZ[FZJJLo/E;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LV1/e3;->d:I

    iput-boolean p2, p0, LV1/e3;->e:Z

    iput-object p3, p0, LV1/e3;->f:[F

    iput-boolean p4, p0, LV1/e3;->g:Z

    iput-wide p5, p0, LV1/e3;->h:J

    iput-wide p7, p0, LV1/e3;->i:J

    iput-object p9, p0, LV1/e3;->j:Lo/E;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    move-object/from16 v0, p0

    move-object/from16 v12, p1

    check-cast v12, Le0/d;

    const-string v1, "$this$Canvas"

    invoke-static {v1, v12}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget v1, v0, LV1/e3;->d:I

    const/16 v2, 0x8

    if-ge v1, v2, :cond_0

    move v13, v2

    goto :goto_0

    :cond_0
    move v13, v1

    :goto_0
    invoke-interface {v12}, Le0/d;->b()J

    move-result-wide v1

    invoke-static {v1, v2}, Lb0/f;->e(J)F

    move-result v1

    int-to-float v14, v13

    div-float v15, v1, v14

    const v1, 0x3f051eb8    # 0.52f

    mul-float/2addr v1, v15

    const/4 v2, 0x2

    int-to-float v2, v2

    invoke-interface {v12, v2}, LP0/b;->E(F)F

    move-result v2

    const/high16 v16, 0x3f000000    # 0.5f

    mul-float v2, v2, v16

    invoke-static {v1, v2}, LE1/b;->y(FF)F

    move-result v11

    invoke-interface {v12}, Le0/d;->b()J

    move-result-wide v1

    invoke-static {v1, v2}, Lb0/f;->b(J)F

    move-result v1

    const/high16 v17, 0x40000000    # 2.0f

    div-float v18, v1, v17

    invoke-interface {v12}, Le0/d;->b()J

    move-result-wide v1

    invoke-static {v1, v2}, Lb0/f;->b(J)F

    move-result v1

    const v2, 0x3f75c28f    # 0.96f

    mul-float v19, v1, v2

    const/4 v10, 0x0

    move v8, v10

    :goto_1
    if-ge v8, v13, :cond_7

    iget-boolean v1, v0, LV1/e3;->e:Z

    iget-boolean v2, v0, LV1/e3;->g:Z

    const/high16 v3, 0x3f800000    # 1.0f

    if-eqz v1, :cond_2

    iget-object v1, v0, LV1/e3;->f:[F

    array-length v4, v1

    if-nez v4, :cond_1

    goto :goto_2

    :cond_1
    array-length v4, v1

    mul-int/2addr v4, v8

    div-int/2addr v4, v13

    array-length v5, v1

    add-int/lit8 v5, v5, -0x1

    invoke-static {v4, v10, v5}, LE1/b;->C(III)I

    move-result v4

    aget v1, v1, v4

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    const v4, 0x3faccccd    # 1.35f

    mul-float/2addr v1, v4

    const v4, 0x3d75c28f    # 0.06f

    invoke-static {v1, v4, v3}, LE1/b;->B(FFF)F

    move-result v1

    goto :goto_3

    :cond_2
    :goto_2
    if-eqz v2, :cond_3

    iget-object v1, v0, LV1/e3;->j:Lo/E;

    iget-object v4, v1, Lo/E;->f:LJ/j0;

    invoke-virtual {v4}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    int-to-float v5, v8

    const v6, 0x3ed1eb85    # 0.41f

    mul-float/2addr v6, v5

    add-float/2addr v6, v4

    float-to-double v6, v6

    invoke-static {v6, v7}, Ljava/lang/Math;->sin(D)D

    move-result-wide v6

    double-to-float v4, v6

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v4

    iget-object v1, v1, Lo/E;->f:LJ/j0;

    invoke-virtual {v1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    const v6, 0x3f11eb85    # 0.57f

    mul-float/2addr v1, v6

    const v6, 0x3e428f5c    # 0.19f

    mul-float/2addr v5, v6

    add-float/2addr v5, v1

    float-to-double v5, v5

    invoke-static {v5, v6}, Ljava/lang/Math;->sin(D)D

    move-result-wide v5

    double-to-float v1, v5

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    const v5, 0x3ee66666    # 0.45f

    mul-float/2addr v1, v5

    const v5, 0x3f0ccccd    # 0.55f

    add-float/2addr v1, v5

    const v5, 0x3f3d70a4    # 0.74f

    mul-float/2addr v4, v5

    mul-float/2addr v4, v1

    const v1, 0x3e23d70a    # 0.16f

    add-float/2addr v4, v1

    const v1, 0x3da3d70a    # 0.08f

    const v5, 0x3f733333    # 0.95f

    invoke-static {v4, v1, v5}, LE1/b;->B(FFF)F

    move-result v1

    goto :goto_3

    :cond_3
    int-to-float v1, v8

    const v4, 0x3f59999a    # 0.85f

    mul-float/2addr v1, v4

    float-to-double v4, v1

    invoke-static {v4, v5}, Ljava/lang/Math;->sin(D)D

    move-result-wide v4

    double-to-float v1, v4

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    const v4, 0x3d8f5c29    # 0.07f

    mul-float/2addr v1, v4

    const v4, 0x3dcccccd    # 0.1f

    add-float/2addr v1, v4

    :goto_3
    mul-float v1, v1, v19

    const/4 v4, 0x3

    int-to-float v4, v4

    invoke-interface {v12, v4}, LP0/b;->E(F)F

    move-result v4

    invoke-static {v1, v4}, LE1/b;->y(FF)F

    move-result v1

    int-to-float v4, v8

    mul-float v5, v4, v15

    sub-float v6, v15, v11

    div-float v6, v6, v17

    add-float/2addr v6, v5

    sub-float v5, v14, v3

    invoke-static {v5, v3}, LE1/b;->y(FF)F

    move-result v5

    div-float/2addr v4, v5

    sget-object v5, Ld0/d;->t:Ld0/l;

    move/from16 p1, v11

    iget-wide v10, v0, LV1/e3;->h:J

    invoke-static {v10, v11, v5}, Lc0/u;->b(JLd0/c;)J

    move-result-wide v9

    move v11, v4

    iget-wide v3, v0, LV1/e3;->i:J

    invoke-static {v3, v4, v5}, Lc0/u;->b(JLd0/c;)J

    move-result-wide v20

    invoke-static {v9, v10}, Lc0/u;->e(J)F

    move-result v7

    invoke-static {v9, v10}, Lc0/u;->i(J)F

    move-result v0

    move/from16 v22, v8

    invoke-static {v9, v10}, Lc0/u;->h(J)F

    move-result v8

    invoke-static {v9, v10}, Lc0/u;->f(J)F

    move-result v9

    invoke-static/range {v20 .. v21}, Lc0/u;->e(J)F

    move-result v10

    move/from16 v23, v13

    invoke-static/range {v20 .. v21}, Lc0/u;->i(J)F

    move-result v13

    move/from16 v24, v14

    invoke-static/range {v20 .. v21}, Lc0/u;->h(J)F

    move-result v14

    move/from16 v25, v15

    invoke-static/range {v20 .. v21}, Lc0/u;->f(J)F

    move-result v15

    const/16 v20, 0x0

    cmpg-float v21, v11, v20

    if-gez v21, :cond_4

    :goto_4
    const/high16 v11, 0x3f800000    # 1.0f

    goto :goto_5

    :cond_4
    move/from16 v20, v11

    goto :goto_4

    :goto_5
    cmpl-float v21, v20, v11

    if-lez v21, :cond_5

    goto :goto_6

    :cond_5
    move/from16 v11, v20

    :goto_6
    invoke-static {v0, v13, v11}, Lp3/d;->L(FFF)F

    move-result v0

    invoke-static {v8, v14, v11}, Lp3/d;->L(FFF)F

    move-result v8

    invoke-static {v9, v15, v11}, Lp3/d;->L(FFF)F

    move-result v9

    invoke-static {v7, v10, v11}, Lp3/d;->L(FFF)F

    move-result v7

    invoke-static {v0, v8, v9, v7, v5}, Lc0/p;->j(FFFFLd0/c;)J

    move-result-wide v7

    invoke-static {v3, v4}, Lc0/u;->g(J)Ld0/c;

    move-result-object v0

    invoke-static {v7, v8, v0}, Lc0/u;->b(JLd0/c;)J

    move-result-wide v3

    if-eqz v2, :cond_6

    const v0, 0x3f666666    # 0.9f

    goto :goto_7

    :cond_6
    move/from16 v0, v16

    :goto_7
    invoke-static {v0, v3, v4}, Lc0/u;->c(FJ)J

    move-result-wide v2

    div-float v0, v1, v17

    sub-float v0, v18, v0

    invoke-static {v6, v0}, La/a;->P(FF)J

    move-result-wide v4

    move/from16 v0, p1

    invoke-static {v0, v1}, Lp3/d;->m(FF)J

    move-result-wide v6

    div-float v11, v0, v17

    invoke-static {v11, v11}, Lp3/l;->f(FF)J

    move-result-wide v8

    const/16 v11, 0xf0

    const/4 v10, 0x0

    move-object v1, v12

    move/from16 v13, v22

    const/4 v14, 0x0

    invoke-static/range {v1 .. v11}, Le0/d;->Q(Le0/d;JJJJLe0/g;I)V

    add-int/lit8 v8, v13, 0x1

    move v11, v0

    move v10, v14

    move/from16 v13, v23

    move/from16 v14, v24

    move/from16 v15, v25

    move-object/from16 v0, p0

    goto/16 :goto_1

    :cond_7
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0
.end method
