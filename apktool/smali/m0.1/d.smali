.class public abstract Lm0/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:Li0/f;

.field public static b:Li0/f;

.field public static c:Li0/f;

.field public static d:Li0/f;

.field public static e:Li0/f;

.field public static f:Li0/f;

.field public static g:Li0/f;

.field public static h:Li0/f;


# direct methods
.method public static final A(Le0/d;JJJJ)V
    .locals 2

    invoke-static {}, Lc0/p;->h()Lc0/i;

    move-result-object v0

    invoke-static {p1, p2}, Lb0/c;->d(J)F

    move-result v1

    invoke-static {p1, p2}, Lb0/c;->e(J)F

    move-result p1

    invoke-virtual {v0, v1, p1}, Lc0/i;->g(FF)V

    invoke-static {p3, p4}, Lb0/c;->d(J)F

    move-result p1

    invoke-static {p3, p4}, Lb0/c;->e(J)F

    move-result p2

    invoke-virtual {v0, p1, p2}, Lc0/i;->f(FF)V

    invoke-static {p5, p6}, Lb0/c;->d(J)F

    move-result p1

    invoke-static {p5, p6}, Lb0/c;->e(J)F

    move-result p2

    invoke-virtual {v0, p1, p2}, Lc0/i;->f(FF)V

    invoke-virtual {v0}, Lc0/i;->c()V

    const/16 p5, 0x3c

    const/4 p4, 0x0

    move-object p1, v0

    move-wide p2, p7

    invoke-static/range {p0 .. p5}, Le0/d;->n(Le0/d;Lc0/i;JLe0/g;I)V

    return-void
.end method

.method public static final B(Le0/d;LV1/I;LV1/N;LV1/N;LV1/M;FF)V
    .locals 34

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    iget-wide v4, v0, LV1/I;->b:J

    new-instance v6, Lc0/u;

    invoke-direct {v6, v4, v5}, Lc0/u;-><init>(J)V

    new-instance v4, Lc0/u;

    iget-wide v7, v0, LV1/I;->c:J

    invoke-direct {v4, v7, v8}, Lc0/u;-><init>(J)V

    filled-new-array {v6, v4}, [Lc0/u;

    move-result-object v4

    invoke-static {v4}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v6

    invoke-static/range {p5 .. p6}, La/a;->P(FF)J

    move-result-wide v10

    new-instance v13, Lc0/C;

    const-wide/16 v8, 0x0

    const/4 v12, 0x0

    const/4 v7, 0x0

    move-object v5, v13

    invoke-direct/range {v5 .. v12}, Lc0/C;-><init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V

    invoke-static/range {p5 .. p6}, Lp3/d;->m(FF)J

    move-result-wide v16

    const/16 v18, 0x0

    const/16 v19, 0x0

    const-wide/16 v14, 0x0

    const/16 v20, 0x7a

    move-object/from16 v12, p0

    invoke-static/range {v12 .. v20}, Le0/d;->b0(Le0/d;Lc0/p;JJFLe0/c;I)V

    const v4, 0x3f051eb8    # 0.52f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v1, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v6

    const v4, 0x3eb851ec    # 0.36f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v2, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v7

    const v4, 0x3ef5c28f    # 0.48f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v3, v4}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v8

    const v11, 0x3f733333    # 0.95f

    iget-wide v9, v0, LV1/I;->e:J

    move-object/from16 v5, p0

    invoke-static/range {v5 .. v11}, Lm0/d;->e0(Le0/d;FFFJF)V

    const v4, 0x3e28f5c3    # 0.165f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v3, v4}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v8

    const v4, 0x3f0f5c29    # 0.56f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v1, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    const v14, 0x3ebd70a4    # 0.37f

    invoke-static {v14}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v2, v6}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v6

    invoke-static {v5, v6}, La/a;->P(FF)J

    move-result-wide v9

    const/4 v11, 0x0

    const/4 v12, 0x0

    iget-wide v6, v0, LV1/I;->d:J

    const/16 v13, 0x78

    move-object/from16 v5, p0

    invoke-static/range {v5 .. v13}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    iget-wide v5, v0, LV1/I;->f:J

    const v7, 0x3f59999a    # 0.85f

    invoke-static {v7, v5, v6}, Lc0/u;->c(FJ)J

    move-result-wide v16

    const v8, 0x3d3851ec    # 0.045f

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-virtual {v3, v8}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v18

    const v8, 0x3f19999a    # 0.6f

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-virtual {v1, v8}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    const v9, 0x3ea8f5c3    # 0.33f

    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    invoke-virtual {v2, v9}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->floatValue()F

    move-result v9

    invoke-static {v8, v9}, La/a;->P(FF)J

    move-result-wide v19

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x78

    move-object/from16 v15, p0

    invoke-static/range {v15 .. v23}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    const v8, 0x3f70a3d7    # 0.94f

    iget-wide v9, v0, LV1/I;->a:J

    invoke-static {v8, v9, v10}, Lc0/u;->c(FJ)J

    move-result-wide v16

    const v0, 0x3eab851f    # 0.335f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v1, v0}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    const v8, 0x3e99999a    # 0.3f

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-virtual {v2, v8}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    invoke-static {v0, v8}, La/a;->P(FF)J

    move-result-wide v18

    const/high16 v0, 0x3e800000    # 0.25f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-virtual {v3, v8}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    const v11, 0x3f1eb852    # 0.62f

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-virtual {v3, v11}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    move-result v11

    invoke-static {v8, v11}, Lp3/d;->m(FF)J

    move-result-wide v20

    const v8, 0x3cf5c28f    # 0.03f

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-virtual {v3, v11}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    move-result v11

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-virtual {v3, v8}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    invoke-static {v11, v8}, Lp3/l;->f(FF)J

    move-result-wide v22

    const/16 v25, 0xf0

    const/16 v24, 0x0

    move-object/from16 v15, p0

    invoke-static/range {v15 .. v25}, Le0/d;->Q(Le0/d;JJJJLe0/g;I)V

    const v8, 0x3eb33333    # 0.35f

    invoke-static {v8, v5, v6}, Lc0/u;->c(FJ)J

    move-result-wide v16

    const/high16 v11, 0x3ec00000    # 0.375f

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v12

    invoke-virtual {v1, v12}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Number;

    invoke-virtual {v12}, Ljava/lang/Number;->floatValue()F

    move-result v12

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-virtual {v2, v8}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    invoke-static {v12, v8}, La/a;->P(FF)J

    move-result-wide v18

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-virtual {v1, v8}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    const v11, 0x3f5c28f6    # 0.86f

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-virtual {v2, v11}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    move-result v11

    invoke-static {v8, v11}, La/a;->P(FF)J

    move-result-wide v20

    const v8, 0x3ba3d70a    # 0.005f

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-virtual {v3, v11}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    move-result v22

    const/16 v24, 0x1f0

    const/16 v23, 0x0

    move-object/from16 v15, p0

    invoke-static/range {v15 .. v24}, Le0/d;->s(Le0/d;JJJFII)V

    const/high16 v11, 0x3f000000    # 0.5f

    invoke-static {v11, v5, v6}, Lc0/u;->c(FJ)J

    move-result-wide v16

    const v5, 0x3e19999a    # 0.15f

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v1, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    const v6, 0x3f6b851f    # 0.92f

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-virtual {v2, v11}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    move-result v11

    invoke-static {v5, v11}, La/a;->P(FF)J

    move-result-wide v18

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v1, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v2, v6}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v6

    invoke-static {v5, v6}, La/a;->P(FF)J

    move-result-wide v20

    const v5, 0x3b83126f    # 0.004f

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v3, v5}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v22

    const/16 v24, 0x1f0

    const/16 v23, 0x0

    move-object/from16 v15, p0

    invoke-static/range {v15 .. v24}, Le0/d;->s(Le0/d;JJJFII)V

    invoke-static {v0, v9, v10}, Lc0/u;->c(FJ)J

    move-result-wide v26

    const v0, 0x3eae147b    # 0.34f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v3, v0}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v28

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v1, v0}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    invoke-static {v14}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v2, v1}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    invoke-static {v0, v1}, La/a;->P(FF)J

    move-result-wide v29

    new-instance v32, Le0/g;

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v3, v0}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/16 v4, 0x1e

    move-object/from16 p1, v32

    move/from16 p2, v1

    move/from16 p3, v2

    move/from16 p4, v0

    move/from16 p5, v3

    move/from16 p6, v4

    invoke-direct/range {p1 .. p6}, Le0/g;-><init>(IIFFI)V

    const/16 v33, 0x68

    const/16 v31, 0x0

    move-object/from16 v25, p0

    invoke-static/range {v25 .. v33}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    return-void
.end method

.method public static final C(Le0/d;LV1/I;LV1/N;LV1/N;LV1/M;FF)V
    .locals 37

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    move/from16 v4, p5

    move/from16 v5, p6

    iget-wide v7, v0, LV1/I;->c:J

    iget-wide v14, v0, LV1/I;->f:J

    invoke-static/range {p5 .. p6}, Lp3/d;->m(FF)J

    move-result-wide v11

    const/16 v13, 0x7a

    const-wide/16 v9, 0x0

    move-object/from16 v6, p0

    invoke-static/range {v6 .. v13}, Le0/d;->N(Le0/d;JJJI)V

    invoke-static {}, Lc0/p;->h()Lc0/i;

    move-result-object v6

    const/4 v7, 0x0

    invoke-virtual {v6, v7, v7}, Lc0/i;->g(FF)V

    invoke-virtual {v6, v4, v7}, Lc0/i;->f(FF)V

    const v8, 0x3ed58106    # 0.417f

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    invoke-virtual {v2, v9}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->floatValue()F

    move-result v9

    invoke-virtual {v6, v4, v9}, Lc0/i;->f(FF)V

    const v9, 0x3f4ccccd    # 0.8f

    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v10

    invoke-virtual {v1, v10}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Number;

    invoke-virtual {v10}, Ljava/lang/Number;->floatValue()F

    move-result v17

    const v10, 0x3eb33333    # 0.35f

    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v10

    invoke-virtual {v2, v10}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Number;

    invoke-virtual {v10}, Ljava/lang/Number;->floatValue()F

    move-result v18

    const v10, 0x3f378d50    # 0.717f

    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-virtual {v1, v11}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    move-result v19

    const v11, 0x3f0872b0    # 0.533f

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-virtual {v2, v11}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    move-result v20

    const v11, 0x3f045a1d    # 0.517f

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v12

    invoke-virtual {v1, v12}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Number;

    invoke-virtual {v12}, Ljava/lang/Number;->floatValue()F

    move-result v21

    const v12, 0x3ee66666    # 0.45f

    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v12

    invoke-virtual {v2, v12}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Number;

    invoke-virtual {v12}, Ljava/lang/Number;->floatValue()F

    move-result v22

    move-object/from16 v16, v6

    invoke-virtual/range {v16 .. v22}, Lc0/i;->d(FFFFFF)V

    const v12, 0x3eaa7efa    # 0.333f

    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v12

    invoke-virtual {v1, v12}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Number;

    invoke-virtual {v12}, Ljava/lang/Number;->floatValue()F

    move-result v17

    const/high16 v12, 0x3ec00000    # 0.375f

    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v12

    invoke-virtual {v2, v12}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Number;

    invoke-virtual {v12}, Ljava/lang/Number;->floatValue()F

    move-result v18

    const v12, 0x3e3b645a    # 0.183f

    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v12

    invoke-virtual {v1, v12}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Number;

    invoke-virtual {v12}, Ljava/lang/Number;->floatValue()F

    move-result v19

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-virtual {v2, v11}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    move-result v20

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-virtual {v2, v8}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v22

    const/16 v21, 0x0

    invoke-virtual/range {v16 .. v22}, Lc0/i;->d(FFFFFF)V

    invoke-virtual {v6}, Lc0/i;->c()V

    iget-wide v11, v0, LV1/I;->f:J

    const/16 v20, 0x0

    const/16 v21, 0x3c

    move-object/from16 v16, p0

    move-object/from16 v17, v6

    move-wide/from16 v18, v11

    invoke-static/range {v16 .. v21}, Le0/d;->n(Le0/d;Lc0/i;JLe0/g;I)V

    invoke-static {}, Lc0/p;->h()Lc0/i;

    move-result-object v6

    invoke-virtual {v6, v7, v5}, Lc0/i;->g(FF)V

    invoke-virtual {v6, v4, v5}, Lc0/i;->f(FF)V

    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v2, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-virtual {v6, v4, v5}, Lc0/i;->f(FF)V

    const v4, 0x3f553f7d    # 0.833f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v1, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v23

    const v4, 0x3f4872b0    # 0.783f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v2, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v24

    const v5, 0x3f2ed917    # 0.683f

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v1, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v25

    const v5, 0x3f19999a    # 0.6f

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-virtual {v2, v7}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v26

    const v7, 0x3ef74bc7    # 0.483f

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-virtual {v1, v7}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v27

    const v7, 0x3f333333    # 0.7f

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-virtual {v2, v8}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v28

    move-object/from16 v22, v6

    invoke-virtual/range {v22 .. v28}, Lc0/i;->d(FFFFFF)V

    const v8, 0x3ea24dd3    # 0.317f

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-virtual {v1, v11}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    move-result v23

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v2, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v24

    const v4, 0x3e19999a    # 0.15f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-virtual {v1, v11}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    move-result v25

    const v11, 0x3f2ac083    # 0.667f

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-virtual {v2, v11}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    move-result v26

    const/high16 v11, 0x3f400000    # 0.75f

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-virtual {v2, v11}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    move-result v28

    const/16 v27, 0x0

    invoke-virtual/range {v22 .. v28}, Lc0/i;->d(FFFFFF)V

    invoke-virtual {v6}, Lc0/i;->c()V

    iget-wide v11, v0, LV1/I;->d:J

    const v13, 0x3f6b851f    # 0.92f

    invoke-static {v13, v11, v12}, Lc0/u;->c(FJ)J

    move-result-wide v24

    const/16 v27, 0x3c

    const/16 v26, 0x0

    move-object/from16 v22, p0

    move-object/from16 v23, v6

    invoke-static/range {v22 .. v27}, Le0/d;->n(Le0/d;Lc0/i;JLe0/g;I)V

    const v6, 0x3e1cac08    # 0.153f

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-virtual {v3, v11}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    move-result v19

    const v11, 0x3f2e147b    # 0.68f

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v12

    invoke-virtual {v1, v12}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Number;

    invoke-virtual {v12}, Ljava/lang/Number;->floatValue()F

    move-result v12

    const v13, 0x3ec624dd    # 0.387f

    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v10

    invoke-virtual {v2, v10}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Number;

    invoke-virtual {v10}, Ljava/lang/Number;->floatValue()F

    move-result v10

    invoke-static {v12, v10}, La/a;->P(FF)J

    move-result-wide v20

    const/16 v22, 0x0

    const/16 v23, 0x0

    iget-wide v9, v0, LV1/I;->b:J

    const/16 v24, 0x78

    move-object/from16 v16, p0

    move-wide/from16 v17, v9

    invoke-static/range {v16 .. v24}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    iget-wide v9, v0, LV1/I;->a:J

    invoke-static {v5, v9, v10}, Lc0/u;->c(FJ)J

    move-result-wide v17

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v3, v0}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v19

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v1, v0}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v2, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-static {v0, v5}, La/a;->P(FF)J

    move-result-wide v20

    new-instance v23, Le0/g;

    const v0, 0x3b83126f    # 0.004f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v3, v0}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v29

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x1e

    move-object/from16 v26, v23

    invoke-direct/range {v26 .. v31}, Le0/g;-><init>(IIFFI)V

    const/16 v24, 0x68

    const/16 v22, 0x0

    move-object/from16 v16, p0

    invoke-static/range {v16 .. v24}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    const v0, 0x3f153f7d    # 0.583f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v1, v0}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    const v5, 0x3ec41893    # 0.383f

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v2, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-static {v0, v5}, La/a;->P(FF)J

    move-result-wide v5

    invoke-interface/range {p0 .. p0}, Le0/d;->I()LI0/h;

    move-result-object v11

    invoke-virtual {v11}, LI0/h;->o()J

    move-result-wide v12

    invoke-virtual {v11}, LI0/h;->j()Lc0/r;

    move-result-object v0

    invoke-interface {v0}, Lc0/r;->n()V

    :try_start_0
    iget-object v0, v11, LI0/h;->e:Ljava/lang/Object;

    check-cast v0, LA/G;

    const/high16 v8, 0x41000000    # 8.0f

    invoke-virtual {v0, v8, v5, v6}, LA/G;->w(FJ)V

    const v0, 0x3f733333    # 0.95f

    invoke-static {v0, v14, v15}, Lc0/u;->c(FJ)J

    move-result-wide v27

    const v0, 0x3edfbe77    # 0.437f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v1, v0}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    const v5, 0x3e92f1aa    # 0.287f

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v2, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-static {v0, v5}, La/a;->P(FF)J

    move-result-wide v29

    const v0, 0x3e99999a    # 0.3f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v3, v0}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    const v5, 0x3e5e353f    # 0.217f

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v3, v5}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-static {v0, v5}, Lp3/d;->m(FF)J

    move-result-wide v31

    const v0, 0x3c75c28f    # 0.015f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v3, v5}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v3, v0}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    invoke-static {v5, v0}, Lp3/l;->f(FF)J

    move-result-wide v33

    const/16 v36, 0xf0

    const/16 v35, 0x0

    move-object/from16 v26, p0

    invoke-static/range {v26 .. v36}, Le0/d;->Q(Le0/d;JJJJLe0/g;I)V

    const/4 v0, 0x0

    :goto_0
    const/4 v5, 0x4

    const v6, 0x3ba3d70a    # 0.005f

    if-ge v0, v5, :cond_0

    const v5, 0x3ecccccd    # 0.4f

    invoke-static {v5, v9, v10}, Lc0/u;->c(FJ)J

    move-result-wide v27

    const v5, 0x3ef0a3d7    # 0.47f

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v1, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    int-to-float v8, v0

    const v16, 0x3d23d70a    # 0.04f

    mul-float v16, v16, v8

    const v17, 0x3ea8f5c3    # 0.33f

    add-float v16, v16, v17

    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v2, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    invoke-static {v5, v4}, La/a;->P(FF)J

    move-result-wide v29

    const v4, 0x3ca3d70a    # 0.02f

    mul-float/2addr v8, v4

    sub-float v4, v7, v8

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v1, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v2, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-static {v4, v5}, La/a;->P(FF)J

    move-result-wide v31

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v3, v4}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v33

    const/16 v35, 0x1e0

    const/16 v34, 0x1

    move-object/from16 v26, p0

    invoke-static/range {v26 .. v35}, Le0/d;->s(Le0/d;JJJFII)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    add-int/lit8 v0, v0, 0x1

    const v4, 0x3e19999a    # 0.15f

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_1

    :cond_0
    invoke-virtual {v11}, LI0/h;->j()Lc0/r;

    move-result-object v0

    invoke-interface {v0}, Lc0/r;->l()V

    invoke-virtual {v11, v12, v13}, LI0/h;->z(J)V

    invoke-static {}, Lc0/p;->h()Lc0/i;

    move-result-object v0

    const v4, 0x3e19999a    # 0.15f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v1, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    const v5, 0x3f4e978d    # 0.807f

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v2, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-virtual {v0, v4, v5}, Lc0/i;->g(FF)V

    const v4, 0x3ea24dd3    # 0.317f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v1, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v19

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v2, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v20

    const/high16 v4, 0x3f000000    # 0.5f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v1, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v21

    const v4, 0x3f5df3b6    # 0.867f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v2, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v22

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v1, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v23

    const v4, 0x3f428f5c    # 0.76f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v2, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v24

    move-object/from16 v18, v0

    invoke-virtual/range {v18 .. v24}, Lc0/i;->d(FFFFFF)V

    const v4, 0x3f4ccccd    # 0.8f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v1, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v19

    const v4, 0x3f353f7d    # 0.708f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v2, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v20

    const v4, 0x3f666666    # 0.9f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v1, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v21

    const v5, 0x3f378d50    # 0.717f

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v2, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v22

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v1, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v23

    const v1, 0x3f3e353f    # 0.743f

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v2, v1}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v24

    invoke-virtual/range {v18 .. v24}, Lc0/i;->d(FFFFFF)V

    invoke-static {v4, v14, v15}, Lc0/u;->c(FJ)J

    move-result-wide v20

    new-instance v22, Le0/g;

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v3, v1}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0x1e

    move-object/from16 p1, v22

    move/from16 p2, v2

    move/from16 p3, v3

    move/from16 p4, v1

    move/from16 p5, v4

    move/from16 p6, v5

    invoke-direct/range {p1 .. p6}, Le0/g;-><init>(IIFFI)V

    const/16 v23, 0x34

    move-object/from16 v18, p0

    move-object/from16 v19, v0

    invoke-static/range {v18 .. v23}, Le0/d;->n(Le0/d;Lc0/i;JLe0/g;I)V

    return-void

    :goto_1
    invoke-static {v11, v12, v13}, Lm0/a;->j(LI0/h;J)V

    throw v0
.end method

.method public static final D(Le0/d;LV1/I;LV1/N;LV1/N;LV1/M;FF)V
    .locals 33

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    iget-wide v5, v0, LV1/I;->c:J

    invoke-static/range {p5 .. p6}, Lp3/d;->m(FF)J

    move-result-wide v9

    const/16 v11, 0x7a

    const-wide/16 v7, 0x0

    move-object/from16 v4, p0

    invoke-static/range {v4 .. v11}, Le0/d;->N(Le0/d;JJJI)V

    const v4, 0x3ed70a3d    # 0.42f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v1, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    const v5, 0x3eeb851f    # 0.46f

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v2, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    new-instance v6, Lq2/o;

    const v7, 0x3ee147ae    # 0.44f

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    new-instance v8, Lc0/u;

    iget-wide v13, v0, LV1/I;->d:J

    invoke-direct {v8, v13, v14}, Lc0/u;-><init>(J)V

    const/high16 v9, 0x3f400000    # 0.75f

    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    invoke-direct {v6, v7, v8, v9}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v7, Lq2/o;

    const v8, 0x3eb851ec    # 0.36f

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    new-instance v9, Lc0/u;

    iget-wide v10, v0, LV1/I;->e:J

    invoke-direct {v9, v10, v11}, Lc0/u;-><init>(J)V

    const v15, 0x3f0ccccd    # 0.55f

    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v10

    invoke-direct {v7, v8, v9, v10}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v8, Lq2/o;

    const v9, 0x3e947ae1    # 0.29f

    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    new-instance v10, Lc0/u;

    iget-wide v11, v0, LV1/I;->f:J

    invoke-direct {v10, v11, v12}, Lc0/u;-><init>(J)V

    const v16, 0x3f6b851f    # 0.92f

    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v15

    invoke-direct {v8, v9, v10, v15}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v9, Lq2/o;

    const v15, 0x3e6147ae    # 0.22f

    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v10

    new-instance v15, Lc0/u;

    iget-wide v1, v0, LV1/I;->b:J

    invoke-direct {v15, v1, v2}, Lc0/u;-><init>(J)V

    const v1, 0x3f733333    # 0.95f

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-direct {v9, v10, v15, v2}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v10, Lq2/o;

    const v2, 0x3e19999a    # 0.15f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    new-instance v15, Lc0/u;

    invoke-direct {v15, v13, v14}, Lc0/u;-><init>(J)V

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-direct {v10, v2, v15, v1}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lq2/o;

    const v2, 0x3dae147b    # 0.085f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    new-instance v15, Lc0/u;

    move-wide/from16 v17, v13

    iget-wide v13, v0, LV1/I;->a:J

    invoke-direct {v15, v13, v14}, Lc0/u;-><init>(J)V

    const v0, 0x3f666666    # 0.9f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-direct {v1, v2, v15, v0}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, Lq2/o;

    const v2, 0x3d0f5c29    # 0.035f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    new-instance v15, Lc0/u;

    invoke-direct {v15, v11, v12}, Lc0/u;-><init>(J)V

    const/high16 v19, 0x3f800000    # 1.0f

    move-wide/from16 v20, v11

    invoke-static/range {v19 .. v19}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-direct {v0, v2, v15, v11}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    move-wide/from16 v22, v13

    move-wide/from16 v13, v20

    move-object v11, v1

    move-object v12, v0

    filled-new-array/range {v6 .. v12}, [Lq2/o;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lq2/o;

    iget-object v2, v1, Lq2/o;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    iget-object v6, v1, Lq2/o;->e:Ljava/lang/Object;

    check-cast v6, Lc0/u;

    iget-wide v6, v6, Lc0/u;->a:J

    iget-object v1, v1, Lq2/o;->f:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    invoke-static {v1, v6, v7}, Lc0/u;->c(FJ)J

    move-result-wide v25

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v3, v1}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v27

    invoke-static {v4, v5}, La/a;->P(FF)J

    move-result-wide v28

    new-instance v31, Le0/g;

    const v1, 0x3c656042    # 0.014f

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v3, v1}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v9

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v10, 0x0

    const/16 v11, 0x1e

    move-object/from16 v6, v31

    invoke-direct/range {v6 .. v11}, Le0/g;-><init>(IIFFI)V

    const/16 v32, 0x68

    const/16 v30, 0x0

    move-object/from16 v24, p0

    invoke-static/range {v24 .. v32}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    goto :goto_0

    :cond_0
    move-wide/from16 v1, v17

    const v6, 0x3f0ccccd    # 0.55f

    invoke-static {v6, v1, v2}, Lc0/u;->c(FJ)J

    move-result-wide v25

    const v0, 0x3e4ccccd    # 0.2f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v3, v0}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v27

    const v0, 0x3f4ccccd    # 0.8f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    move-object/from16 v1, p2

    invoke-virtual {v1, v0}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    const v2, 0x3f428f5c    # 0.76f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    move-object/from16 v4, p3

    invoke-virtual {v4, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-static {v0, v2}, La/a;->P(FF)J

    move-result-wide v28

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x78

    move-object/from16 v24, p0

    invoke-static/range {v24 .. v32}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    const/high16 v0, 0x3f000000    # 0.5f

    invoke-static {v0, v13, v14}, Lc0/u;->c(FJ)J

    move-result-wide v25

    const v0, 0x3da3d70a    # 0.08f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v3, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v27

    const v2, 0x3f51eb85    # 0.82f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v1, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    const v5, 0x3e6147ae    # 0.22f

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v4, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-static {v2, v5}, La/a;->P(FF)J

    move-result-wide v28

    new-instance v31, Le0/g;

    const v2, 0x3c03126f    # 0.008f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v3, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v8

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/16 v10, 0x1e

    move-object/from16 v5, v31

    invoke-direct/range {v5 .. v10}, Le0/g;-><init>(IIFFI)V

    const/16 v32, 0x68

    const/16 v30, 0x0

    move-object/from16 v24, p0

    invoke-static/range {v24 .. v32}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    const v2, 0x3eb33333    # 0.35f

    move-wide/from16 v5, v22

    invoke-static {v2, v5, v6}, Lc0/u;->c(FJ)J

    move-result-wide v18

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v1, v0}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    const v2, 0x3f5eb852    # 0.87f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v4, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-static {v0, v5}, La/a;->P(FF)J

    move-result-wide v20

    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v1, v0}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v4, v1}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    invoke-static {v0, v1}, La/a;->P(FF)J

    move-result-wide v22

    const v0, 0x3b83126f    # 0.004f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v3, v0}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v24

    const/16 v26, 0x1f0

    const/16 v25, 0x0

    move-object/from16 v17, p0

    invoke-static/range {v17 .. v26}, Le0/d;->s(Le0/d;JJJFII)V

    return-void
.end method

.method public static final E(Le0/d;LV1/I;LV1/N;LV1/N;LV1/M;FF)V
    .locals 23

    move-object/from16 v0, p1

    move-object/from16 v11, p2

    move-object/from16 v12, p3

    move-object/from16 v13, p4

    iget-wide v2, v0, LV1/I;->f:J

    invoke-static/range {p5 .. p6}, Lp3/d;->m(FF)J

    move-result-wide v6

    const/16 v8, 0x7a

    const-wide/16 v4, 0x0

    move-object/from16 v1, p0

    invoke-static/range {v1 .. v8}, Le0/d;->N(Le0/d;JJJI)V

    const v1, 0x3e4fdf3b    # 0.203f

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v13, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v17

    const v2, 0x3f36872b    # 0.713f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v11, v3}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    const v4, 0x3e90e560    # 0.283f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v12, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-static {v3, v5}, La/a;->P(FF)J

    move-result-wide v18

    const/16 v20, 0x0

    const/16 v21, 0x0

    iget-wide v5, v0, LV1/I;->e:J

    const/16 v22, 0x78

    move-object/from16 v14, p0

    move-wide v15, v5

    invoke-static/range {v14 .. v22}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    iget-wide v5, v0, LV1/I;->b:J

    const v3, 0x3e4ccccd    # 0.2f

    invoke-static {v3, v5, v6}, Lc0/u;->c(FJ)J

    move-result-wide v15

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v13, v1}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v17

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v11, v1}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v12, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-static {v1, v2}, La/a;->P(FF)J

    move-result-wide v18

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x78

    move-object/from16 v14, p0

    invoke-static/range {v14 .. v22}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    const/high16 v10, 0x3f800000    # 1.0f

    const v6, 0x3ee4dd2f    # 0.447f

    const v7, 0x3db851ec    # 0.09f

    iget-wide v8, v0, LV1/I;->b:J

    move-object/from16 v1, p0

    move-object/from16 v2, p3

    move-object/from16 v3, p2

    move/from16 v4, p5

    move/from16 v5, p6

    invoke-static/range {v1 .. v10}, Lm0/d;->F(Le0/d;LV1/N;LV1/N;FFFFJF)V

    const v7, 0x3dcccccd    # 0.1f

    iget-wide v8, v0, LV1/I;->c:J

    const v6, 0x3f11eb85    # 0.57f

    const v10, 0x3f51eb85    # 0.82f

    move-object/from16 v1, p0

    move-object/from16 v2, p3

    move-object/from16 v3, p2

    move/from16 v4, p5

    move/from16 v5, p6

    invoke-static/range {v1 .. v10}, Lm0/d;->F(Le0/d;LV1/N;LV1/N;FFFFJF)V

    const/high16 v10, 0x3f800000    # 1.0f

    const v6, 0x3f30a3d7    # 0.69f

    const v7, 0x3dcccccd    # 0.1f

    iget-wide v8, v0, LV1/I;->d:J

    move-object/from16 v1, p0

    move-object/from16 v2, p3

    move-object/from16 v3, p2

    move/from16 v4, p5

    move/from16 v5, p6

    invoke-static/range {v1 .. v10}, Lm0/d;->F(Le0/d;LV1/N;LV1/N;FFFFJF)V

    const/high16 v10, 0x3f800000    # 1.0f

    const v6, 0x3f52b021    # 0.823f

    const v7, 0x3dae147b    # 0.085f

    iget-wide v8, v0, LV1/I;->a:J

    move-object/from16 v1, p0

    move-object/from16 v2, p3

    move-object/from16 v3, p2

    move/from16 v4, p5

    move/from16 v5, p6

    invoke-static/range {v1 .. v10}, Lm0/d;->F(Le0/d;LV1/N;LV1/N;FFFFJF)V

    const/4 v1, 0x0

    :goto_0
    const/4 v2, 0x6

    if-ge v1, v2, :cond_1

    int-to-float v2, v1

    const v3, 0x3d8f5c29    # 0.07f

    mul-float/2addr v3, v2

    const v4, 0x3ef74bc7    # 0.483f

    add-float/2addr v3, v4

    invoke-static {}, Lc0/p;->h()Lc0/i;

    move-result-object v14

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v12, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    const/4 v5, 0x0

    invoke-virtual {v14, v5, v4}, Lc0/i;->g(FF)V

    const v4, 0x3e6b851f    # 0.23f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v11, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v5

    const v4, 0x3db851ec    # 0.09f

    sub-float v6, v3, v4

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v12, v6}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v6

    const v7, 0x3edc28f6    # 0.43f

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-virtual {v11, v7}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    add-float/2addr v4, v3

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v12, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v8

    const v4, 0x3f2ac083    # 0.667f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v11, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v9

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v12, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v10

    move-object v4, v14

    invoke-virtual/range {v4 .. v10}, Lc0/i;->d(FFFFFF)V

    const v4, 0x3f553f7d    # 0.833f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v11, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v5

    const v15, 0x3d75c28f    # 0.06f

    sub-float v4, v3, v15

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v12, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v6

    const v4, 0x3f6b851f    # 0.92f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v11, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v7

    const v4, 0x3cf5c28f    # 0.03f

    sub-float v4, v3, v4

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v12, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v8

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v11, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v9

    const v4, 0x3d4ccccd    # 0.05f

    sub-float/2addr v3, v4

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v12, v3}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v10

    move-object v4, v14

    invoke-virtual/range {v4 .. v10}, Lc0/i;->d(FFFFFF)V

    const v3, 0x3f0ccccd    # 0.55f

    mul-float/2addr v2, v15

    sub-float/2addr v3, v2

    iget-wide v4, v0, LV1/I;->f:J

    invoke-static {v3, v4, v5}, Lc0/u;->c(FJ)J

    move-result-wide v6

    new-instance v8, Le0/g;

    if-nez v1, :cond_0

    const v2, 0x3b83126f    # 0.004f

    goto :goto_1

    :cond_0
    const v2, 0x3b03126f    # 0.002f

    :goto_1
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v13, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v18

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x1e

    move-object v15, v8

    invoke-direct/range {v15 .. v20}, Le0/g;-><init>(IIFFI)V

    const/16 v9, 0x34

    move-object/from16 v4, p0

    move-object v5, v14

    invoke-static/range {v4 .. v9}, Le0/d;->n(Le0/d;Lc0/i;JLe0/g;I)V

    add-int/lit8 v1, v1, 0x1

    goto/16 :goto_0

    :cond_1
    const v1, 0x3c656042    # 0.014f

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v13, v1}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v5

    const v1, 0x3e3f7cee    # 0.187f

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v11, v1}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    const v2, 0x3e53f7cf    # 0.207f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v12, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-static {v1, v2}, La/a;->P(FF)J

    move-result-wide v6

    const/4 v8, 0x0

    const/4 v9, 0x0

    iget-wide v3, v0, LV1/I;->d:J

    const/16 v10, 0x78

    move-object/from16 v2, p0

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    return-void
.end method

.method public static final F(Le0/d;LV1/N;LV1/N;FFFFJF)V
    .locals 12

    move-object v0, p1

    move-object v1, p2

    move/from16 v2, p4

    invoke-static {}, Lc0/p;->h()Lc0/i;

    move-result-object v10

    invoke-static/range {p5 .. p5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {p1, v3}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    const/4 v11, 0x0

    invoke-virtual {v10, v11, v3}, Lc0/i;->g(FF)V

    const v3, 0x3e6b851f    # 0.23f

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {p2, v3}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v4

    sub-float v3, p5, p6

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {p1, v3}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v5

    const v3, 0x3edc28f6    # 0.43f

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {p2, v3}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v6

    add-float v3, p5, p6

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {p1, v3}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v7

    const v3, 0x3f2ac083    # 0.667f

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {p2, v3}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v8

    invoke-static/range {p5 .. p5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {p1, v3}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v9

    move-object v3, v10

    invoke-virtual/range {v3 .. v9}, Lc0/i;->d(FFFFFF)V

    const v3, 0x3f553f7d    # 0.833f

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {p2, v3}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v4

    const v3, 0x3f266666    # 0.65f

    mul-float v3, v3, p6

    sub-float v3, p5, v3

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {p1, v3}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v5

    const v3, 0x3f6b851f    # 0.92f

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {p2, v3}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v6

    const v3, 0x3e4ccccd    # 0.2f

    mul-float v3, v3, p6

    sub-float v3, p5, v3

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {p1, v3}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v7

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {p2, v3}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v8

    const v1, 0x3ee66666    # 0.45f

    mul-float v1, v1, p6

    sub-float v1, p5, v1

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {p1, v1}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v9

    move-object v3, v10

    invoke-virtual/range {v3 .. v9}, Lc0/i;->d(FFFFFF)V

    move v0, p3

    invoke-virtual {v10, p3, v2}, Lc0/i;->f(FF)V

    invoke-virtual {v10, v11, v2}, Lc0/i;->f(FF)V

    invoke-virtual {v10}, Lc0/i;->c()V

    move-wide/from16 v0, p7

    move/from16 v2, p9

    invoke-static {v2, v0, v1}, Lc0/u;->c(FJ)J

    move-result-wide v0

    const/16 v2, 0x3c

    const/4 v3, 0x0

    move-object p1, v10

    move-wide p2, v0

    move-object/from16 p4, v3

    move/from16 p5, v2

    invoke-static/range {p0 .. p5}, Le0/d;->n(Le0/d;Lc0/i;JLe0/g;I)V

    return-void
.end method

.method public static G(Le0/d;FLV1/M;LV1/N;FFFJ)V
    .locals 14

    move-object/from16 v0, p2

    const/4 v1, 0x2

    int-to-float v1, v1

    div-float v1, p6, v1

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v0, v1}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    sub-float v1, p1, v1

    invoke-static/range {p4 .. p4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    move-object/from16 v3, p3

    invoke-virtual {v3, v2}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-static {v1, v2}, La/a;->P(FF)J

    move-result-wide v6

    invoke-static/range {p6 .. p6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v0, v1}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    invoke-static/range {p5 .. p5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v0, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-static {v1, v2}, Lp3/d;->m(FF)J

    move-result-wide v8

    const v1, 0x3d23d70a    # 0.04f

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-virtual {v0, v2}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v0, v1}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    invoke-static {v2, v0}, Lp3/l;->f(FF)J

    move-result-wide v10

    const/4 v12, 0x0

    const/16 v13, 0xf0

    move-object v3, p0

    move-wide/from16 v4, p7

    invoke-static/range {v3 .. v13}, Le0/d;->Q(Le0/d;JJJJLe0/g;I)V

    return-void
.end method

.method public static final H(Le0/d;LV1/I;LV1/N;LV1/N;LV1/M;FF)V
    .locals 40

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    move/from16 v4, p6

    iget-wide v6, v0, LV1/I;->a:J

    invoke-static/range {p5 .. p6}, Lp3/d;->m(FF)J

    move-result-wide v10

    const/16 v12, 0x7a

    const-wide/16 v8, 0x0

    move-object/from16 v5, p0

    invoke-static/range {v5 .. v12}, Le0/d;->N(Le0/d;JJJI)V

    iget-wide v5, v0, LV1/I;->d:J

    const v7, 0x3f0ccccd    # 0.55f

    invoke-static {v7, v5, v6}, Lc0/u;->c(FJ)J

    move-result-wide v9

    invoke-static/range {p5 .. p6}, Lp3/d;->m(FF)J

    move-result-wide v13

    const/16 v15, 0x7a

    const-wide/16 v11, 0x0

    move-object/from16 v8, p0

    invoke-static/range {v8 .. v15}, Le0/d;->N(Le0/d;JJJI)V

    const v8, 0x3e5c28f6    # 0.215f

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    invoke-virtual {v3, v9}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->floatValue()F

    move-result v13

    const v9, 0x3f333333    # 0.7f

    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v10

    invoke-virtual {v1, v10}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Number;

    invoke-virtual {v10}, Ljava/lang/Number;->floatValue()F

    move-result v10

    const v19, 0x3e9eb852    # 0.31f

    invoke-static/range {v19 .. v19}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-virtual {v2, v11}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    move-result v11

    invoke-static {v10, v11}, La/a;->P(FF)J

    move-result-wide v14

    const/16 v16, 0x0

    const/16 v17, 0x0

    iget-wide v11, v0, LV1/I;->e:J

    const/16 v18, 0x78

    move-object/from16 v10, p0

    invoke-static/range {v10 .. v18}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    iget-wide v10, v0, LV1/I;->f:J

    const v12, 0x3e99999a    # 0.3f

    invoke-static {v12, v10, v11}, Lc0/u;->c(FJ)J

    move-result-wide v21

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-virtual {v3, v8}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v23

    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-virtual {v1, v8}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    invoke-static/range {v19 .. v19}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v13

    invoke-virtual {v2, v13}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/Number;

    invoke-virtual {v13}, Ljava/lang/Number;->floatValue()F

    move-result v13

    invoke-static {v8, v13}, La/a;->P(FF)J

    move-result-wide v24

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x78

    move-object/from16 v20, p0

    invoke-static/range {v20 .. v28}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    new-instance v8, Lq2/o;

    const v13, 0x3d8f5c29    # 0.07f

    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v13

    const v14, 0x3dcccccd    # 0.1f

    invoke-static {v14}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v14

    const v15, 0x3e126e98    # 0.143f

    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v15

    invoke-direct {v8, v13, v14, v15}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v13, Lc0/u;

    iget-wide v14, v0, LV1/I;->b:J

    invoke-direct {v13, v14, v15}, Lc0/u;-><init>(J)V

    new-instance v9, Lq2/i;

    invoke-direct {v9, v8, v13}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v8, Lq2/o;

    const v13, 0x3e818937    # 0.253f

    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v13

    const v17, 0x3d072b02    # 0.033f

    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v12

    const v17, 0x3dc6a7f0    # 0.097f

    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-direct {v8, v13, v12, v7}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v7, Lc0/u;

    iget-wide v12, v0, LV1/I;->e:J

    invoke-direct {v7, v12, v13}, Lc0/u;-><init>(J)V

    new-instance v12, Lq2/i;

    invoke-direct {v12, v8, v7}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v7, Lq2/o;

    const v8, 0x3ed374bc    # 0.413f

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    const v13, 0x3e2b020c    # 0.167f

    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v13

    const v17, 0x3e3f7cee    # 0.187f

    move-wide/from16 v20, v10

    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v10

    invoke-direct {v7, v8, v13, v10}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v8, Lc0/u;

    invoke-direct {v8, v5, v6}, Lc0/u;-><init>(J)V

    new-instance v5, Lq2/i;

    invoke-direct {v5, v7, v8}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v6, Lq2/o;

    const v7, 0x3f4353f8    # 0.763f

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    const v8, 0x3d89374c    # 0.067f

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    const v10, 0x3def9db2    # 0.117f

    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v10

    invoke-direct {v6, v7, v8, v10}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v7, Lc0/u;

    invoke-direct {v7, v14, v15}, Lc0/u;-><init>(J)V

    new-instance v8, Lq2/i;

    invoke-direct {v8, v6, v7}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v9, v12, v5, v8}, [Lq2/i;

    move-result-object v5

    invoke-static {v5}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_0

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lq2/i;

    iget-object v7, v6, Lq2/i;->d:Ljava/lang/Object;

    check-cast v7, Lq2/o;

    iget-object v6, v6, Lq2/i;->e:Ljava/lang/Object;

    check-cast v6, Lc0/u;

    iget-wide v8, v6, Lc0/u;->a:J

    iget-object v6, v7, Lq2/o;->d:Ljava/lang/Object;

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v6

    iget-object v10, v7, Lq2/o;->e:Ljava/lang/Object;

    check-cast v10, Ljava/lang/Number;

    invoke-virtual {v10}, Ljava/lang/Number;->floatValue()F

    move-result v10

    iget-object v7, v7, Lq2/o;->f:Ljava/lang/Object;

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    const v11, 0x3f0ccccd    # 0.55f

    invoke-static {v11, v8, v9}, Lc0/u;->c(FJ)J

    move-result-wide v23

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v1, v6}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v6

    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-virtual {v2, v8}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    invoke-static {v6, v8}, La/a;->P(FF)J

    move-result-wide v25

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v3, v6}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v6

    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-virtual {v2, v7}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    sub-float v7, v4, v7

    invoke-static {v6, v7}, Lp3/d;->m(FF)J

    move-result-wide v27

    const v6, 0x3d75c28f    # 0.06f

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-virtual {v3, v7}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v3, v6}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v6

    invoke-static {v7, v6}, Lp3/l;->f(FF)J

    move-result-wide v29

    const/16 v32, 0xf0

    const/16 v31, 0x0

    move-object/from16 v22, p0

    invoke-static/range {v22 .. v32}, Le0/d;->Q(Le0/d;JJJJLe0/g;I)V

    goto/16 :goto_0

    :cond_0
    invoke-static {}, Lc0/p;->h()Lc0/i;

    move-result-object v5

    const v6, 0x3f4872b0    # 0.783f

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-virtual {v2, v7}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    const/4 v8, 0x0

    invoke-virtual {v5, v8, v7}, Lc0/i;->g(FF)V

    const v7, 0x3e99999a    # 0.3f

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    invoke-virtual {v1, v9}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v34

    const v7, 0x3f220c4a    # 0.633f

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    invoke-virtual {v2, v9}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->floatValue()F

    move-result v35

    const v9, 0x3f2147ae    # 0.63f

    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v10

    invoke-virtual {v1, v10}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Number;

    invoke-virtual {v10}, Ljava/lang/Number;->floatValue()F

    move-result v36

    const v10, 0x3f5df3b6    # 0.867f

    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-virtual {v2, v11}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    move-result v37

    const/high16 v11, 0x3f800000    # 1.0f

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v12

    invoke-virtual {v1, v12}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Number;

    invoke-virtual {v12}, Ljava/lang/Number;->floatValue()F

    move-result v38

    const v12, 0x3f19999a    # 0.6f

    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v13

    invoke-virtual {v2, v13}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/Number;

    invoke-virtual {v13}, Ljava/lang/Number;->floatValue()F

    move-result v39

    move-object/from16 v33, v5

    invoke-virtual/range {v33 .. v39}, Lc0/i;->d(FFFFFF)V

    move/from16 v13, p5

    invoke-virtual {v5, v13, v4}, Lc0/i;->f(FF)V

    invoke-virtual {v5, v8, v4}, Lc0/i;->f(FF)V

    invoke-virtual {v5}, Lc0/i;->c()V

    iget-wide v12, v0, LV1/I;->a:J

    const v0, 0x3f666666    # 0.9f

    invoke-static {v0, v12, v13}, Lc0/u;->c(FJ)J

    move-result-wide v35

    const/16 v38, 0x3c

    const/16 v37, 0x0

    move-object/from16 v33, p0

    move-object/from16 v34, v5

    invoke-static/range {v33 .. v38}, Le0/d;->n(Le0/d;Lc0/i;JLe0/g;I)V

    invoke-static {}, Lc0/p;->h()Lc0/i;

    move-result-object v0

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v2, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-virtual {v0, v8, v5}, Lc0/i;->g(FF)V

    const v5, 0x3e99999a    # 0.3f

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v1, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v23

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v2, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v24

    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v1, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v25

    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v2, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v26

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v1, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v27

    const v4, 0x3f19999a    # 0.6f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v2, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v28

    move-object/from16 v22, v0

    invoke-virtual/range {v22 .. v28}, Lc0/i;->d(FFFFFF)V

    const v4, 0x3f333333    # 0.7f

    invoke-static {v4, v14, v15}, Lc0/u;->c(FJ)J

    move-result-wide v24

    new-instance v26, Le0/g;

    const v4, 0x3b449ba6    # 0.003f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v3, v5}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v8

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/16 v10, 0x1e

    move-object/from16 v5, v26

    invoke-direct/range {v5 .. v10}, Le0/g;-><init>(IIFFI)V

    const/16 v27, 0x34

    move-object/from16 v22, p0

    move-object/from16 v23, v0

    invoke-static/range {v22 .. v27}, Le0/d;->n(Le0/d;Lc0/i;JLe0/g;I)V

    move-wide/from16 v5, v20

    const v0, 0x3f333333    # 0.7f

    invoke-static {v0, v5, v6}, Lc0/u;->c(FJ)J

    move-result-wide v8

    const v0, 0x3d178d50    # 0.037f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v3, v0}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v10

    const v0, 0x3f63d70a    # 0.89f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v1, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v2, v0}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    invoke-static {v1, v0}, La/a;->P(FF)J

    move-result-wide v11

    new-instance v14, Le0/g;

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v3, v0}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/16 v4, 0x1e

    move-object/from16 p1, v14

    move/from16 p2, v1

    move/from16 p3, v2

    move/from16 p4, v0

    move/from16 p5, v3

    move/from16 p6, v4

    invoke-direct/range {p1 .. p6}, Le0/g;-><init>(IIFFI)V

    const/16 v15, 0x68

    const/4 v13, 0x0

    move-object/from16 v7, p0

    invoke-static/range {v7 .. v15}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    return-void
.end method

.method public static final I(II)Z
    .locals 0

    if-ne p0, p1, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static J(Ljava/util/List;Ljava/lang/String;LI0/H;I)Ljava/lang/String;
    .locals 5

    and-int/lit8 p2, p3, 0x1

    if-eqz p2, :cond_0

    const-string p1, ", "

    :cond_0
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, ""

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v1, v0, :cond_5

    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    const/4 v4, 0x1

    add-int/2addr v2, v4

    if-le v2, v4, :cond_1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    :cond_1
    if-nez v3, :cond_2

    goto :goto_1

    :cond_2
    instance-of v4, v3, Ljava/lang/CharSequence;

    :goto_1
    if-eqz v4, :cond_3

    check-cast v3, Ljava/lang/CharSequence;

    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    goto :goto_2

    :cond_3
    instance-of v4, v3, Ljava/lang/Character;

    if-eqz v4, :cond_4

    check-cast v3, Ljava/lang/Character;

    invoke-virtual {v3}, Ljava/lang/Character;->charValue()C

    move-result v3

    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/Appendable;

    goto :goto_2

    :cond_4
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    :goto_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_5
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final K(FIJZ)J
    .locals 1

    const v0, 0x7fffffff

    if-nez p4, :cond_0

    const/4 p4, 0x2

    invoke-static {p1, p4}, LG2/a;->r(II)Z

    move-result p1

    if-eqz p1, :cond_1

    :cond_0
    invoke-static {p2, p3}, LP0/a;->d(J)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-static {p2, p3}, LP0/a;->h(J)I

    move-result p1

    goto :goto_0

    :cond_1
    move p1, v0

    :goto_0
    invoke-static {p2, p3}, LP0/a;->j(J)I

    move-result p4

    if-ne p4, p1, :cond_2

    goto :goto_1

    :cond_2
    invoke-static {p0}, Ly/X;->n(F)I

    move-result p0

    invoke-static {p2, p3}, LP0/a;->j(J)I

    move-result p4

    invoke-static {p0, p4, p1}, LE1/b;->C(III)I

    move-result p1

    :goto_1
    invoke-static {p2, p3}, LP0/a;->g(J)I

    move-result p0

    const/4 p2, 0x0

    const p3, 0x3fffe

    invoke-static {p2, p3}, Ljava/lang/Math;->min(II)I

    move-result p4

    if-ne p1, v0, :cond_3

    move p1, v0

    goto :goto_2

    :cond_3
    invoke-static {p1, p3}, Ljava/lang/Math;->min(II)I

    move-result p1

    :goto_2
    if-ne p1, v0, :cond_4

    move p3, p4

    goto :goto_3

    :cond_4
    move p3, p1

    :goto_3
    invoke-static {p3}, Lp3/l;->o(I)I

    move-result p3

    if-ne p0, v0, :cond_5

    goto :goto_4

    :cond_5
    invoke-static {p3, p0}, Ljava/lang/Math;->min(II)I

    move-result v0

    :goto_4
    invoke-static {p3, p2}, Ljava/lang/Math;->min(II)I

    move-result p0

    invoke-static {p4, p1, p0, v0}, Lp3/l;->d(IIII)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final L(LZ2/b;Lc3/a;Ljava/lang/String;)V
    .locals 1

    const-string v0, "<this>"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p1}, Lc3/a;->c()LI0/E;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p0, "baseClass"

    invoke-static {p0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 p0, 0x1

    const/4 v0, 0x0

    invoke-static {p0, v0}, LE2/A;->e(ILjava/lang/Object;)Z

    invoke-static {p2, p1}, Ld3/M;->f(Ljava/lang/String;LL2/b;)V

    throw v0
.end method

.method public static final M()Li0/f;
    .locals 13

    sget-object v0, Lm0/d;->a:Li0/f;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Li0/e;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-string v2, "Rounded.Close"

    const/high16 v3, 0x41c00000    # 24.0f

    const/high16 v4, 0x41c00000    # 24.0f

    const/high16 v5, 0x41c00000    # 24.0f

    const/high16 v6, 0x41c00000    # 24.0f

    const-wide/16 v7, 0x0

    const/16 v11, 0x60

    move-object v1, v0

    invoke-direct/range {v1 .. v11}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v1, Li0/G;->a:I

    new-instance v1, Lc0/S;

    sget-wide v2, Lc0/u;->b:J

    invoke-direct {v1, v2, v3}, Lc0/S;-><init>(J)V

    const v2, 0x41926666    # 18.3f

    const v3, 0x40b6b852    # 5.71f

    invoke-static {v2, v3}, LB/j;->d(FF)LE2/z;

    move-result-object v2

    const v7, -0x407d70a4    # -1.02f

    const v8, -0x413851ec    # -0.39f

    const v5, -0x413851ec    # -0.39f

    const v6, -0x413851ec    # -0.39f

    const v9, -0x404b851f    # -1.41f

    const/4 v10, 0x0

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const/high16 v3, 0x41400000    # 12.0f

    const v11, 0x412970a4    # 10.59f

    invoke-virtual {v2, v3, v11}, LE2/z;->k(FF)V

    const v4, 0x40e3851f    # 7.11f

    const v12, 0x40b66666    # 5.7f

    invoke-virtual {v2, v4, v12}, LE2/z;->k(FF)V

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, -0x413851ec    # -0.39f

    const v8, 0x3f828f5c    # 1.02f

    const v6, 0x3ec7ae14    # 0.39f

    const/4 v9, 0x0

    const v10, 0x3fb47ae1    # 1.41f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v2, v11, v3}, LE2/z;->k(FF)V

    const v4, 0x41871eb8    # 16.89f

    invoke-virtual {v2, v12, v4}, LE2/z;->k(FF)V

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, 0x3f828f5c    # 1.02f

    const v8, 0x3ec7ae14    # 0.39f

    const v5, 0x3ec7ae14    # 0.39f

    const v9, 0x3fb47ae1    # 1.41f

    const/4 v10, 0x0

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v11, 0x41568f5c    # 13.41f

    invoke-virtual {v2, v3, v11}, LE2/z;->k(FF)V

    const v12, 0x409c7ae1    # 4.89f

    invoke-virtual {v2, v12, v12}, LE2/z;->l(FF)V

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, 0x3ec7ae14    # 0.39f

    const v8, -0x407d70a4    # -1.02f

    const v6, -0x413851ec    # -0.39f

    const/4 v9, 0x0

    const v10, -0x404b851f    # -1.41f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v2, v11, v3}, LE2/z;->k(FF)V

    const v3, -0x3f63851f    # -4.89f

    invoke-virtual {v2, v12, v3}, LE2/z;->l(FF)V

    const v7, 0x3ec28f5c    # 0.38f

    const v5, 0x3ec28f5c    # 0.38f

    const v6, -0x413d70a4    # -0.38f

    const v10, -0x404ccccd    # -1.4f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v2}, LE2/z;->f()V

    iget-object v2, v2, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v0, v2, v1}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v0}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, Lm0/d;->a:Li0/f;

    return-object v0
.end method

.method public static final N(Landroid/text/Layout;ILandroid/graphics/Paint;)F
    .locals 4

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getLineLeft(I)F

    move-result v0

    sget-object v1, LE0/B;->a:LE0/z;

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getEllipsisCount(I)I

    move-result v1

    const/4 v2, 0x0

    if-lez v1, :cond_2

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getParagraphDirection(I)I

    move-result v1

    const/4 v3, 0x1

    if-ne v1, v3, :cond_2

    cmpg-float v1, v0, v2

    if-gez v1, :cond_2

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getLineStart(I)I

    move-result v1

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getEllipsisStart(I)I

    move-result v2

    add-int/2addr v2, v1

    invoke-virtual {p0, v2}, Landroid/text/Layout;->getPrimaryHorizontal(I)F

    move-result v1

    sub-float/2addr v1, v0

    const-string v2, "\u2026"

    invoke-virtual {p2, v2}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result p2

    add-float/2addr p2, v1

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getParagraphAlignment(I)Landroid/text/Layout$Alignment;

    move-result-object p1

    if-nez p1, :cond_0

    const/4 p1, -0x1

    goto :goto_0

    :cond_0
    sget-object v1, LG0/d;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v1, p1

    :goto_0
    if-ne p1, v3, :cond_1

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result p1

    invoke-virtual {p0}, Landroid/text/Layout;->getWidth()I

    move-result p0

    int-to-float p0, p0

    sub-float/2addr p0, p2

    const/high16 p2, 0x40000000    # 2.0f

    div-float/2addr p0, p2

    :goto_1
    add-float/2addr p0, p1

    goto :goto_2

    :cond_1
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result p1

    invoke-virtual {p0}, Landroid/text/Layout;->getWidth()I

    move-result p0

    int-to-float p0, p0

    sub-float/2addr p0, p2

    goto :goto_1

    :goto_2
    return p0

    :cond_2
    return v2
.end method

.method public static final O(Landroid/text/Layout;ILandroid/graphics/Paint;)F
    .locals 3

    sget-object v0, LE0/B;->a:LE0/z;

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getEllipsisCount(I)I

    move-result v0

    if-lez v0, :cond_2

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getParagraphDirection(I)I

    move-result v0

    const/4 v1, -0x1

    if-ne v0, v1, :cond_2

    invoke-virtual {p0}, Landroid/text/Layout;->getWidth()I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getLineRight(I)F

    move-result v2

    cmpg-float v0, v0, v2

    if-gez v0, :cond_2

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getLineStart(I)I

    move-result v0

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getEllipsisStart(I)I

    move-result v2

    add-int/2addr v2, v0

    invoke-virtual {p0, v2}, Landroid/text/Layout;->getPrimaryHorizontal(I)F

    move-result v0

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getLineRight(I)F

    move-result v2

    sub-float/2addr v2, v0

    const-string v0, "\u2026"

    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result p2

    add-float/2addr p2, v2

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getParagraphAlignment(I)Landroid/text/Layout$Alignment;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    sget-object v1, LG0/d;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v1, v1, v0

    :goto_0
    const/4 v0, 0x1

    if-ne v1, v0, :cond_1

    invoke-virtual {p0}, Landroid/text/Layout;->getWidth()I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getLineRight(I)F

    move-result p1

    sub-float/2addr v0, p1

    invoke-virtual {p0}, Landroid/text/Layout;->getWidth()I

    move-result p0

    int-to-float p0, p0

    sub-float/2addr p0, p2

    const/high16 p1, 0x40000000    # 2.0f

    div-float/2addr p0, p1

    :goto_1
    sub-float/2addr v0, p0

    goto :goto_2

    :cond_1
    invoke-virtual {p0}, Landroid/text/Layout;->getWidth()I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p0, p1}, Landroid/text/Layout;->getLineRight(I)F

    move-result p1

    sub-float/2addr v0, p1

    invoke-virtual {p0}, Landroid/text/Layout;->getWidth()I

    move-result p0

    int-to-float p0, p0

    sub-float/2addr p0, p2

    goto :goto_1

    :goto_2
    return v0

    :cond_2
    const/4 p0, 0x0

    return p0
.end method

.method public static final P(Landroid/view/KeyEvent;)J
    .locals 2

    invoke-virtual {p0}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result p0

    invoke-static {p0}, Ld1/d;->a(I)J

    move-result-wide v0

    return-wide v0
.end method

.method public static Q()LI0/y;
    .locals 1

    sget-object v0, LI0/y;->i:LI0/y;

    return-object v0
.end method

.method public static final R()Li0/f;
    .locals 15

    const v0, 0x4189d70a    # 17.23f

    const/4 v1, 0x0

    sget-object v2, Lm0/d;->d:Li0/f;

    if-eqz v2, :cond_0

    return-object v2

    :cond_0
    new-instance v2, Li0/e;

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-string v4, "Rounded.MenuBook"

    const/high16 v5, 0x41c00000    # 24.0f

    const/high16 v6, 0x41c00000    # 24.0f

    const/high16 v7, 0x41c00000    # 24.0f

    const/high16 v8, 0x41c00000    # 24.0f

    const-wide/16 v9, 0x0

    const/16 v13, 0x60

    move-object v3, v2

    invoke-direct/range {v3 .. v13}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v3, Li0/G;->a:I

    new-instance v3, Lc0/S;

    sget-wide v4, Lc0/u;->b:J

    invoke-direct {v3, v4, v5}, Lc0/S;-><init>(J)V

    const/high16 v6, 0x418c0000    # 17.5f

    const/high16 v7, 0x40900000    # 4.5f

    invoke-static {v6, v7}, LB/j;->d(FF)LE2/z;

    move-result-object v6

    const v11, -0x3f7e6666    # -4.05f

    const v12, 0x3ecccccd    # 0.4f

    const/high16 v13, -0x3f500000    # -5.5f

    const/high16 v14, 0x3fc00000    # 1.5f

    const v9, -0x40066666    # -1.95f

    const/4 v10, 0x0

    move-object v8, v6

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v11, -0x3f9ccccd    # -3.55f

    const/high16 v12, -0x40400000    # -1.5f

    const/high16 v14, -0x40400000    # -1.5f

    const v9, -0x40466666    # -1.45f

    const v10, -0x40733333    # -1.1f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v11, -0x3fc0a3d7    # -2.99f

    const v12, 0x3e6147ae    # 0.22f

    const v13, -0x3f770a3d    # -4.28f

    const v14, 0x3f4a3d71    # 0.79f

    const/4 v10, 0x0

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const/high16 v11, 0x3f800000    # 1.0f

    const v12, 0x40ca8f5c    # 6.33f

    const/high16 v13, 0x3f800000    # 1.0f

    const v14, 0x40e47ae1    # 7.14f

    const v9, 0x3fbeb852    # 1.49f

    const v10, 0x40b3d70a    # 5.62f

    invoke-virtual/range {v8 .. v14}, LE2/z;->g(FFFFFF)V

    const v7, 0x41347ae1    # 11.28f

    invoke-virtual {v6, v1, v7}, LE2/z;->l(FF)V

    const v11, 0x3f9c28f6    # 1.22f

    const v12, 0x4010a3d7    # 2.26f

    const v13, 0x401eb852    # 2.48f

    const v14, 0x3ff851ec    # 1.94f

    const/4 v9, 0x0

    const v10, 0x3fa66666    # 1.3f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const/high16 v11, 0x40b00000    # 5.5f

    const/high16 v12, 0x41a00000    # 20.0f

    const/high16 v13, 0x40d00000    # 6.5f

    const/high16 v14, 0x41a00000    # 20.0f

    const v9, 0x408eb852    # 4.46f

    const v10, 0x41a0e148    # 20.11f

    invoke-virtual/range {v8 .. v14}, LE2/z;->g(FFFFFF)V

    const v11, 0x404e147b    # 3.22f

    const v12, 0x3e851eb8    # 0.26f

    const v13, 0x4091eb85    # 4.56f

    const v14, 0x3f6b851f    # 0.92f

    const v9, 0x3fc7ae14    # 1.56f

    const/4 v10, 0x0

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v11, 0x3fa3d70a    # 1.28f

    const v12, 0x3e99999a    # 0.3f

    const v13, 0x3fef5c29    # 1.87f

    const/4 v14, 0x0

    const v9, 0x3f19999a    # 0.6f

    const v10, 0x3e99999a    # 0.3f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const/high16 v11, 0x40400000    # 3.0f

    const v12, -0x40947ae1    # -0.92f

    const v13, 0x4091eb85    # 4.56f

    const v14, -0x40947ae1    # -0.92f

    const v9, 0x3fab851f    # 1.34f

    const v10, -0x40d47ae1    # -0.67f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v11, 0x40028f5c    # 2.04f

    const v12, 0x3de147ae    # 0.11f

    const v13, 0x404147ae    # 3.02f

    const v14, 0x3eb851ec    # 0.36f

    const/high16 v9, 0x3f800000    # 1.0f

    const/4 v10, 0x0

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v11, 0x401eb852    # 2.48f

    const v12, -0x40deb852    # -0.63f

    const v13, 0x401eb852    # 2.48f

    const v14, -0x4007ae14    # -1.94f

    const v9, 0x3fa147ae    # 1.26f

    const v10, 0x3ea8f5c3    # 0.33f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v7, -0x3ecb851f    # -11.28f

    invoke-virtual {v6, v1, v7}, LE2/z;->l(FF)V

    const v11, -0x41051eb8    # -0.49f

    const v12, -0x403d70a4    # -1.52f

    const v13, -0x4063d70a    # -1.22f

    const v14, -0x40133333    # -1.85f

    const/4 v9, 0x0

    const v10, -0x40b0a3d7    # -0.81f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v11, 0x4197999a    # 18.95f

    const/high16 v12, 0x40900000    # 4.5f

    const/high16 v13, 0x418c0000    # 17.5f

    const/high16 v14, 0x40900000    # 4.5f

    const v9, 0x41a3eb85    # 20.49f

    const v10, 0x40970a3d    # 4.72f

    invoke-virtual/range {v8 .. v14}, LE2/z;->g(FFFFFF)V

    invoke-virtual {v6}, LE2/z;->f()V

    const/high16 v1, 0x41a80000    # 21.0f

    invoke-virtual {v6, v1, v0}, LE2/z;->m(FF)V

    const v11, -0x40eb851f    # -0.58f

    const v12, 0x3f8b851f    # 1.09f

    const v13, -0x40666666    # -1.2f

    const v14, 0x3f7ae148    # 0.98f

    const/4 v9, 0x0

    const v10, 0x3f2147ae    # 0.63f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v11, -0x403c28f6    # -1.53f

    const v12, -0x41b33333    # -0.2f

    const v13, -0x3feccccd    # -2.3f

    const v14, -0x41b33333    # -0.2f

    const/high16 v9, -0x40c00000    # -0.75f

    const v10, -0x41f0a3d7    # -0.14f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v11, -0x3f7b3333    # -4.15f

    const v12, 0x3f266666    # 0.65f

    const/high16 v13, -0x3f500000    # -5.5f

    const/high16 v14, 0x3fc00000    # 1.5f

    const v9, -0x40266666    # -1.7f

    const/4 v10, 0x0

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const/high16 v1, 0x41000000    # 8.0f

    invoke-virtual {v6, v1}, LE2/z;->q(F)V

    const v11, 0x40733333    # 3.8f

    const/high16 v12, -0x40400000    # -1.5f

    const/high16 v13, 0x40b00000    # 5.5f

    const/high16 v14, -0x40400000    # -1.5f

    const v9, 0x3faccccd    # 1.35f

    const v10, -0x40a66666    # -0.85f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v11, 0x3fea3d71    # 1.83f

    const v12, 0x3db851ec    # 0.09f

    const v13, 0x402ccccd    # 2.7f

    const v14, 0x3e8f5c29    # 0.28f

    const v9, 0x3f6b851f    # 0.92f

    const/4 v10, 0x0

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v11, 0x3f4ccccd    # 0.8f

    const v12, 0x3f028f5c    # 0.51f

    const v13, 0x3f4ccccd    # 0.8f

    const v14, 0x3f7ae148    # 0.98f

    const v9, 0x3eeb851f    # 0.46f

    const v10, 0x3dcccccd    # 0.1f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v6, v0}, LE2/z;->q(F)V

    invoke-virtual {v6}, LE2/z;->f()V

    iget-object v0, v6, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v2, v0, v3}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    new-instance v0, Lc0/S;

    invoke-direct {v0, v4, v5}, Lc0/S;-><init>(J)V

    const v1, 0x415fae14    # 13.98f

    const v3, 0x413028f6    # 11.01f

    invoke-static {v1, v3}, LB/j;->d(FF)LE2/z;

    move-result-object v3

    const v9, -0x40e3d70a    # -0.61f

    const v10, -0x41b33333    # -0.2f

    const v7, -0x415c28f6    # -0.32f

    const/4 v8, 0x0

    const v11, -0x40ca3d71    # -0.71f

    const v12, -0x40fae148    # -0.52f

    move-object v6, v3

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const v9, 0x3db851ec    # 0.09f

    const v10, -0x40ae147b    # -0.82f

    const v7, -0x41fae148    # -0.13f

    const v8, -0x413851ec    # -0.39f

    const v11, 0x3ef5c28f    # 0.48f

    const v12, -0x408f5c29    # -0.94f

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const v9, 0x4061eb85    # 3.53f

    const v10, -0x40d70a3d    # -0.66f

    const v7, 0x3fc51eb8    # 1.54f

    const/high16 v8, -0x41000000    # -0.5f

    const v11, 0x40ab851f    # 5.36f

    const v12, -0x4119999a    # -0.45f

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const v9, 0x3f35c28f    # 0.71f

    const v10, 0x3ed70a3d    # 0.42f

    const v7, 0x3ed1eb85    # 0.41f

    const v8, 0x3d4ccccd    # 0.05f

    const v11, 0x3f28f5c3    # 0.66f

    const v12, 0x3f547ae1    # 0.83f

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const v9, -0x4128f5c3    # -0.42f

    const v10, 0x3f35c28f    # 0.71f

    const v7, -0x42b33333    # -0.05f

    const v8, 0x3ed1eb85    # 0.41f

    const v11, -0x40ab851f    # -0.83f

    const v12, 0x3f28f5c3    # 0.66f

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const v9, -0x3fa70a3d    # -3.39f

    const v10, -0x42dc28f6    # -0.04f

    const v7, -0x4030a3d7    # -1.62f

    const v8, -0x41bd70a4    # -0.19f

    const v11, -0x3f68a3d7    # -4.73f

    const v12, 0x3ec7ae14    # 0.39f

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const v9, 0x4160cccd    # 14.05f

    const v10, 0x413028f6    # 11.01f

    const v7, 0x4162147b    # 14.13f

    const v8, 0x412fd70a    # 10.99f

    const v11, 0x415fae14    # 13.98f

    const v12, 0x413028f6    # 11.01f

    invoke-virtual/range {v6 .. v12}, LE2/z;->g(FFFFFF)V

    invoke-virtual {v3}, LE2/z;->f()V

    iget-object v3, v3, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v2, v3, v0}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    new-instance v0, Lc0/S;

    invoke-direct {v0, v4, v5}, Lc0/S;-><init>(J)V

    const v3, 0x415ab852    # 13.67f

    invoke-static {v1, v3}, LB/j;->d(FF)LE2/z;

    move-result-object v3

    const v9, -0x40e3d70a    # -0.61f

    const v10, -0x41b33333    # -0.2f

    const v7, -0x415c28f6    # -0.32f

    const/4 v8, 0x0

    const v11, -0x40ca3d71    # -0.71f

    const v12, -0x40fae148    # -0.52f

    move-object v6, v3

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const v9, 0x3db851ec    # 0.09f

    const v10, -0x40ae147b    # -0.82f

    const v7, -0x41fae148    # -0.13f

    const v8, -0x413851ec    # -0.39f

    const v11, 0x3ef5c28f    # 0.48f

    const v12, -0x408f5c29    # -0.94f

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const v9, 0x4061eb85    # 3.53f

    const v10, -0x40d70a3d    # -0.66f

    const v7, 0x3fc3d70a    # 1.53f

    const/high16 v8, -0x41000000    # -0.5f

    const v11, 0x40ab851f    # 5.36f

    const v12, -0x4119999a    # -0.45f

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const v9, 0x3f35c28f    # 0.71f

    const v10, 0x3ed70a3d    # 0.42f

    const v7, 0x3ed1eb85    # 0.41f

    const v8, 0x3d4ccccd    # 0.05f

    const v11, 0x3f28f5c3    # 0.66f

    const v12, 0x3f547ae1    # 0.83f

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const v9, -0x4128f5c3    # -0.42f

    const v10, 0x3f35c28f    # 0.71f

    const v7, -0x42b33333    # -0.05f

    const v8, 0x3ed1eb85    # 0.41f

    const v11, -0x40ab851f    # -0.83f

    const v12, 0x3f28f5c3    # 0.66f

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const v9, -0x3fa70a3d    # -3.39f

    const v10, -0x42dc28f6    # -0.04f

    const v7, -0x4030a3d7    # -1.62f

    const v8, -0x41bd70a4    # -0.19f

    const v11, -0x3f68a3d7    # -4.73f

    const v12, 0x3ec7ae14    # 0.39f

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const v9, 0x4160cccd    # 14.05f

    const v10, 0x415ab852    # 13.67f

    const v7, 0x4162147b    # 14.13f

    const v8, 0x415a8f5c    # 13.66f

    const v11, 0x415fae14    # 13.98f

    const v12, 0x415ab852    # 13.67f

    invoke-virtual/range {v6 .. v12}, LE2/z;->g(FFFFFF)V

    invoke-virtual {v3}, LE2/z;->f()V

    iget-object v3, v3, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v2, v3, v0}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    new-instance v0, Lc0/S;

    invoke-direct {v0, v4, v5}, Lc0/S;-><init>(J)V

    const v3, 0x4182a3d7    # 16.33f

    invoke-static {v1, v3}, LB/j;->d(FF)LE2/z;

    move-result-object v1

    const v7, -0x40e3d70a    # -0.61f

    const v8, -0x41b33333    # -0.2f

    const v5, -0x415c28f6    # -0.32f

    const/4 v6, 0x0

    const v9, -0x40ca3d71    # -0.71f

    const v10, -0x40fae148    # -0.52f

    move-object v4, v1

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, 0x3db851ec    # 0.09f

    const v8, -0x40ae147b    # -0.82f

    const v5, -0x41fae148    # -0.13f

    const v6, -0x413851ec    # -0.39f

    const v9, 0x3ef5c28f    # 0.48f

    const v10, -0x408f5c29    # -0.94f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, 0x4061eb85    # 3.53f

    const v8, -0x40d70a3d    # -0.66f

    const v5, 0x3fc3d70a    # 1.53f

    const/high16 v6, -0x41000000    # -0.5f

    const v9, 0x40ab851f    # 5.36f

    const v10, -0x4119999a    # -0.45f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, 0x3f35c28f    # 0.71f

    const v8, 0x3ed70a3d    # 0.42f

    const v5, 0x3ed1eb85    # 0.41f

    const v6, 0x3d4ccccd    # 0.05f

    const v9, 0x3f28f5c3    # 0.66f

    const v10, 0x3f547ae1    # 0.83f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, -0x4128f5c3    # -0.42f

    const v8, 0x3f333333    # 0.7f

    const v5, -0x42b33333    # -0.05f

    const v6, 0x3ed1eb85    # 0.41f

    const v9, -0x40ab851f    # -0.83f

    const v10, 0x3f28f5c3    # 0.66f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, -0x3fa70a3d    # -3.39f

    const v8, -0x42dc28f6    # -0.04f

    const v5, -0x4030a3d7    # -1.62f

    const v6, -0x41bd70a4    # -0.19f

    const v9, -0x3f68a3d7    # -4.73f

    const v10, 0x3ec7ae14    # 0.39f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, 0x4160cccd    # 14.05f

    const v8, 0x4182a3d7    # 16.33f

    const v5, 0x4162147b    # 14.13f

    const v6, 0x41828f5c    # 16.32f

    const v9, 0x415fae14    # 13.98f

    const v10, 0x4182a3d7    # 16.33f

    invoke-virtual/range {v4 .. v10}, LE2/z;->g(FFFFFF)V

    invoke-virtual {v1}, LE2/z;->f()V

    iget-object v1, v1, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v2, v1, v0}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v2}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, Lm0/d;->d:Li0/f;

    return-object v0
.end method

.method public static final S()Li0/f;
    .locals 19

    const/high16 v0, 0x41300000    # 11.0f

    const/high16 v1, 0x41000000    # 8.0f

    const/high16 v2, 0x40a00000    # 5.0f

    const v3, 0x40d570a4    # 6.67f

    const/high16 v4, 0x41800000    # 16.0f

    const/high16 v5, 0x41380000    # 11.5f

    const/high16 v6, 0x40f00000    # 7.5f

    sget-object v7, Lm0/d;->e:Li0/f;

    if-eqz v7, :cond_0

    return-object v7

    :cond_0
    new-instance v7, Li0/e;

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-string v9, "Rounded.Palette"

    const/high16 v10, 0x41c00000    # 24.0f

    const/high16 v11, 0x41c00000    # 24.0f

    const/high16 v12, 0x41c00000    # 24.0f

    const/high16 v13, 0x41c00000    # 24.0f

    const-wide/16 v14, 0x0

    const/16 v18, 0x60

    move-object v8, v7

    invoke-direct/range {v8 .. v18}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v8, Li0/G;->a:I

    new-instance v8, Lc0/S;

    sget-wide v9, Lc0/u;->b:J

    invoke-direct {v8, v9, v10}, Lc0/S;-><init>(J)V

    const/high16 v9, 0x41400000    # 12.0f

    const/high16 v10, 0x40000000    # 2.0f

    invoke-static {v9, v10}, LB/j;->d(FF)LE2/z;

    move-result-object v9

    const/high16 v14, 0x40000000    # 2.0f

    const v15, 0x40cfae14    # 6.49f

    const/high16 v16, 0x40000000    # 2.0f

    const/high16 v17, 0x41400000    # 12.0f

    const v12, 0x40cfae14    # 6.49f

    const/high16 v13, 0x40000000    # 2.0f

    move-object v11, v9

    invoke-virtual/range {v11 .. v17}, LE2/z;->g(FFFFFF)V

    const v10, 0x408fae14    # 4.49f

    const/high16 v11, 0x41200000    # 10.0f

    invoke-virtual {v9, v10, v11, v11, v11}, LE2/z;->o(FFFF)V

    const/high16 v14, 0x40200000    # 2.5f

    const v15, -0x4070a3d7    # -1.12f

    const/high16 v16, 0x40200000    # 2.5f

    const/high16 v17, -0x3fe00000    # -2.5f

    const v12, 0x3fb0a3d7    # 1.38f

    const/4 v13, 0x0

    move-object v11, v9

    invoke-virtual/range {v11 .. v17}, LE2/z;->h(FFFFFF)V

    const v14, -0x41947ae1    # -0.23f

    const v15, -0x40666666    # -1.2f

    const v16, -0x40dc28f6    # -0.64f

    const v17, -0x402a3d71    # -1.67f

    const/4 v12, 0x0

    const v13, -0x40e3d70a    # -0.61f

    invoke-virtual/range {v11 .. v17}, LE2/z;->h(FFFFFF)V

    const v14, -0x41fae148    # -0.13f

    const v15, -0x41a8f5c3    # -0.21f

    const v16, -0x41fae148    # -0.13f

    const v17, -0x41570a3d    # -0.33f

    const v12, -0x425c28f6    # -0.08f

    const v13, -0x42333333    # -0.1f

    invoke-virtual/range {v11 .. v17}, LE2/z;->h(FFFFFF)V

    const v14, 0x3e6147ae    # 0.22f

    const/high16 v15, -0x41000000    # -0.5f

    const/high16 v16, 0x3f000000    # 0.5f

    const/high16 v17, -0x41000000    # -0.5f

    const/4 v12, 0x0

    const v13, -0x4170a3d7    # -0.28f

    invoke-virtual/range {v11 .. v17}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v9, v4}, LE2/z;->i(F)V

    const/high16 v14, 0x40c00000    # 6.0f

    const v15, -0x3fd3d70a    # -2.69f

    const/high16 v16, 0x40c00000    # 6.0f

    const/high16 v17, -0x3f400000    # -6.0f

    const v12, 0x4053d70a    # 3.31f

    const/4 v13, 0x0

    invoke-virtual/range {v11 .. v17}, LE2/z;->h(FFFFFF)V

    const v14, 0x418c147b    # 17.51f

    const/high16 v15, 0x40000000    # 2.0f

    const/high16 v16, 0x41400000    # 12.0f

    const/high16 v17, 0x40000000    # 2.0f

    const/high16 v12, 0x41b00000    # 22.0f

    const v13, 0x40c147ae    # 6.04f

    invoke-virtual/range {v11 .. v17}, LE2/z;->g(FFFFFF)V

    invoke-virtual {v9}, LE2/z;->f()V

    const/high16 v10, 0x418c0000    # 17.5f

    const/high16 v11, 0x41500000    # 13.0f

    invoke-virtual {v9, v10, v11}, LE2/z;->m(FF)V

    const/high16 v14, -0x40400000    # -1.5f

    const v15, -0x40d47ae1    # -0.67f

    const/high16 v16, -0x40400000    # -1.5f

    const/high16 v17, -0x40400000    # -1.5f

    const v12, -0x40ab851f    # -0.83f

    const/4 v13, 0x0

    move-object v11, v9

    invoke-virtual/range {v11 .. v17}, LE2/z;->h(FFFFFF)V

    const v14, 0x3f2b851f    # 0.67f

    const/high16 v15, -0x40400000    # -1.5f

    const/high16 v16, 0x3fc00000    # 1.5f

    const/4 v12, 0x0

    const v13, -0x40ab851f    # -0.83f

    invoke-virtual/range {v11 .. v17}, LE2/z;->h(FFFFFF)V

    const v10, 0x3f2b851f    # 0.67f

    const/high16 v11, 0x3fc00000    # 1.5f

    invoke-virtual {v9, v11, v10, v11, v11}, LE2/z;->o(FFFF)V

    const v14, 0x4192a3d7    # 18.33f

    const/high16 v15, 0x41500000    # 13.0f

    const/high16 v16, 0x418c0000    # 17.5f

    const/high16 v17, 0x41500000    # 13.0f

    const/high16 v12, 0x41980000    # 19.0f

    const v13, 0x414547ae    # 12.33f

    move-object v11, v9

    invoke-virtual/range {v11 .. v17}, LE2/z;->g(FFFFFF)V

    invoke-virtual {v9}, LE2/z;->f()V

    const/high16 v10, 0x41680000    # 14.5f

    const/high16 v11, 0x41100000    # 9.0f

    invoke-virtual {v9, v10, v11}, LE2/z;->m(FF)V

    const/high16 v14, 0x41500000    # 13.0f

    const v15, 0x410547ae    # 8.33f

    const/high16 v16, 0x41500000    # 13.0f

    const/high16 v17, 0x40f00000    # 7.5f

    const v12, 0x415ab852    # 13.67f

    const/high16 v13, 0x41100000    # 9.0f

    move-object v11, v9

    invoke-virtual/range {v11 .. v17}, LE2/z;->g(FFFFFF)V

    const v14, 0x415ab852    # 13.67f

    const/high16 v15, 0x40c00000    # 6.0f

    const/high16 v16, 0x41680000    # 14.5f

    const/high16 v17, 0x40c00000    # 6.0f

    const/high16 v12, 0x41500000    # 13.0f

    const v13, 0x40d570a4    # 6.67f

    invoke-virtual/range {v11 .. v17}, LE2/z;->g(FFFFFF)V

    invoke-virtual {v9, v4, v3, v4, v6}, LE2/z;->n(FFFF)V

    const v14, 0x417547ae    # 15.33f

    const/high16 v15, 0x41100000    # 9.0f

    const/high16 v17, 0x41100000    # 9.0f

    const/high16 v12, 0x41800000    # 16.0f

    const v13, 0x410547ae    # 8.33f

    invoke-virtual/range {v11 .. v17}, LE2/z;->g(FFFFFF)V

    invoke-virtual {v9}, LE2/z;->f()V

    invoke-virtual {v9, v2, v5}, LE2/z;->m(FF)V

    const v14, 0x40b570a4    # 5.67f

    const/high16 v15, 0x41200000    # 10.0f

    const/high16 v16, 0x40d00000    # 6.5f

    const/high16 v17, 0x41200000    # 10.0f

    const/high16 v12, 0x40a00000    # 5.0f

    const v13, 0x412ab852    # 10.67f

    invoke-virtual/range {v11 .. v17}, LE2/z;->g(FFFFFF)V

    const v4, 0x412ab852    # 10.67f

    invoke-virtual {v9, v1, v4, v1, v5}, LE2/z;->n(FFFF)V

    const v14, 0x40ea8f5c    # 7.33f

    const/high16 v15, 0x41500000    # 13.0f

    const/high16 v17, 0x41500000    # 13.0f

    const/high16 v12, 0x41000000    # 8.0f

    const v13, 0x414547ae    # 12.33f

    invoke-virtual/range {v11 .. v17}, LE2/z;->g(FFFFFF)V

    const v4, 0x414547ae    # 12.33f

    invoke-virtual {v9, v2, v4, v2, v5}, LE2/z;->n(FFFF)V

    invoke-virtual {v9}, LE2/z;->f()V

    invoke-virtual {v9, v0, v6}, LE2/z;->m(FF)V

    const v14, 0x412547ae    # 10.33f

    const/high16 v15, 0x41100000    # 9.0f

    const/high16 v16, 0x41180000    # 9.5f

    const/high16 v17, 0x41100000    # 9.0f

    const/high16 v12, 0x41300000    # 11.0f

    const v13, 0x410547ae    # 8.33f

    invoke-virtual/range {v11 .. v17}, LE2/z;->g(FFFFFF)V

    const v2, 0x410547ae    # 8.33f

    invoke-virtual {v9, v1, v2, v1, v6}, LE2/z;->n(FFFF)V

    const v14, 0x410ab852    # 8.67f

    const/high16 v15, 0x40c00000    # 6.0f

    const/high16 v17, 0x40c00000    # 6.0f

    const/high16 v12, 0x41000000    # 8.0f

    const v13, 0x40d570a4    # 6.67f

    invoke-virtual/range {v11 .. v17}, LE2/z;->g(FFFFFF)V

    invoke-virtual {v9, v0, v3, v0, v6}, LE2/z;->n(FFFF)V

    invoke-virtual {v9}, LE2/z;->f()V

    iget-object v0, v9, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v7, v0, v8}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v7}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, Lm0/d;->e:Li0/f;

    return-object v0
.end method

.method public static final T()Li0/f;
    .locals 21

    const/high16 v0, 0x41980000    # 19.0f

    const v1, 0x3ee66666    # 0.45f

    const/high16 v2, 0x3f800000    # 1.0f

    const/high16 v3, 0x41600000    # 14.0f

    const v4, -0x4119999a    # -0.45f

    const/high16 v5, -0x40800000    # -1.0f

    const/high16 v6, 0x41200000    # 10.0f

    const/high16 v7, 0x40800000    # 4.0f

    const/high16 v8, 0x40c00000    # 6.0f

    sget-object v9, Lm0/d;->f:Li0/f;

    if-eqz v9, :cond_0

    return-object v9

    :cond_0
    new-instance v9, Li0/e;

    const/16 v18, 0x0

    const/16 v19, 0x0

    const-string v11, "Rounded.QueueMusic"

    const/high16 v12, 0x41c00000    # 24.0f

    const/high16 v13, 0x41c00000    # 24.0f

    const/high16 v14, 0x41c00000    # 24.0f

    const/high16 v15, 0x41c00000    # 24.0f

    const-wide/16 v16, 0x0

    const/16 v20, 0x60

    move-object v10, v9

    invoke-direct/range {v10 .. v20}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v10, Li0/G;->a:I

    new-instance v10, Lc0/S;

    sget-wide v11, Lc0/u;->b:J

    invoke-direct {v10, v11, v12}, Lc0/S;-><init>(J)V

    new-instance v11, LE2/z;

    const/4 v12, 0x3

    const/4 v13, 0x0

    invoke-direct {v11, v12, v13}, LE2/z;-><init>(IZ)V

    invoke-virtual {v11, v3, v8}, LE2/z;->m(FF)V

    invoke-virtual {v11, v7, v8}, LE2/z;->k(FF)V

    const/high16 v16, -0x40800000    # -1.0f

    const v17, 0x3ee66666    # 0.45f

    const/high16 v18, -0x40800000    # -1.0f

    const/high16 v19, 0x3f800000    # 1.0f

    const v14, -0x40f33333    # -0.55f

    const/4 v15, 0x0

    move-object v13, v11

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v11, v1, v2, v2, v2}, LE2/z;->o(FFFF)V

    invoke-virtual {v11, v6}, LE2/z;->j(F)V

    const/high16 v16, 0x3f800000    # 1.0f

    const v17, -0x4119999a    # -0.45f

    const/high16 v18, 0x3f800000    # 1.0f

    const/high16 v19, -0x40800000    # -1.0f

    const v14, 0x3f0ccccd    # 0.55f

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v11, v4, v5, v5, v5}, LE2/z;->o(FFFF)V

    invoke-virtual {v11}, LE2/z;->f()V

    invoke-virtual {v11, v3, v6}, LE2/z;->m(FF)V

    invoke-virtual {v11, v7, v6}, LE2/z;->k(FF)V

    const/high16 v16, -0x40800000    # -1.0f

    const v17, 0x3ee66666    # 0.45f

    const/high16 v18, -0x40800000    # -1.0f

    const/high16 v19, 0x3f800000    # 1.0f

    const v14, -0x40f33333    # -0.55f

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v11, v1, v2, v2, v2}, LE2/z;->o(FFFF)V

    invoke-virtual {v11, v6}, LE2/z;->j(F)V

    const/high16 v16, 0x3f800000    # 1.0f

    const v17, -0x4119999a    # -0.45f

    const/high16 v18, 0x3f800000    # 1.0f

    const/high16 v19, -0x40800000    # -1.0f

    const v14, 0x3f0ccccd    # 0.55f

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v11, v4, v5, v5, v5}, LE2/z;->o(FFFF)V

    invoke-virtual {v11}, LE2/z;->f()V

    const/high16 v6, 0x41800000    # 16.0f

    invoke-virtual {v11, v7, v6}, LE2/z;->m(FF)V

    invoke-virtual {v11, v8}, LE2/z;->j(F)V

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v11, v4, v5, v5, v5}, LE2/z;->o(FFFF)V

    invoke-virtual {v11, v7, v3}, LE2/z;->k(FF)V

    const/high16 v16, -0x40800000    # -1.0f

    const v17, 0x3ee66666    # 0.45f

    const/high16 v18, -0x40800000    # -1.0f

    const/high16 v19, 0x3f800000    # 1.0f

    const v14, -0x40f33333    # -0.55f

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v11, v1, v2, v2, v2}, LE2/z;->o(FFFF)V

    invoke-virtual {v11}, LE2/z;->f()V

    invoke-virtual {v11, v0, v8}, LE2/z;->m(FF)V

    const/high16 v16, -0x40000000    # -2.0f

    const v17, 0x3f666666    # 0.9f

    const/high16 v18, -0x40000000    # -2.0f

    const/high16 v19, 0x40000000    # 2.0f

    const v14, -0x40733333    # -1.1f

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    const v1, 0x40c5c28f    # 6.18f

    invoke-virtual {v11, v1}, LE2/z;->r(F)V

    const v16, -0x40d9999a    # -0.65f

    const v17, -0x41c7ae14    # -0.18f

    const/high16 v18, -0x40800000    # -1.0f

    const v19, -0x41c7ae14    # -0.18f

    const v14, -0x416147ae    # -0.31f

    const v15, -0x421eb852    # -0.11f

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    const v16, -0x3fae147b    # -3.28f

    const v17, 0x3fd1eb85    # 1.64f

    const v18, -0x3fc33333    # -2.95f

    const v19, 0x40628f5c    # 3.54f

    const v14, -0x40147ae1    # -1.84f

    const/4 v15, 0x0

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    const v16, 0x3f99999a    # 1.2f

    const v17, 0x400ccccd    # 2.2f

    const v18, 0x401a3d71    # 2.41f

    const v19, 0x401a3d71    # 2.41f

    const v14, 0x3e570a3d    # 0.21f

    const v15, 0x3f9ae148    # 1.21f

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    const v16, 0x40628f5c    # 3.54f

    const v17, -0x4071eb85    # -1.11f

    const v18, 0x40628f5c    # 3.54f

    const v19, -0x3fc33333    # -2.95f

    const v14, 0x3ff33333    # 1.9f

    const v15, 0x3ea8f5c3    # 0.33f

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    const/high16 v1, 0x41000000    # 8.0f

    invoke-virtual {v11, v0, v1}, LE2/z;->k(FF)V

    const/high16 v0, 0x40000000    # 2.0f

    invoke-virtual {v11, v0}, LE2/z;->j(F)V

    const/high16 v16, 0x3f800000    # 1.0f

    const v17, -0x4119999a    # -0.45f

    const/high16 v18, 0x3f800000    # 1.0f

    const/high16 v19, -0x40800000    # -1.0f

    const v14, 0x3f0ccccd    # 0.55f

    const/4 v15, 0x0

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v11, v4, v5, v5, v5}, LE2/z;->o(FFFF)V

    const/high16 v0, -0x40000000    # -2.0f

    invoke-virtual {v11, v0}, LE2/z;->j(F)V

    invoke-virtual {v11}, LE2/z;->f()V

    iget-object v0, v11, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v9, v0, v10}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v9}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, Lm0/d;->f:Li0/f;

    return-object v0
.end method

.method public static U()LI0/y;
    .locals 1

    sget-object v0, LI0/y;->j:LI0/y;

    return-object v0
.end method

.method public static final V()Li0/f;
    .locals 26

    const v4, 0x3e947ae1    # 0.29f

    const v5, 0x4009999a    # 2.15f

    const v6, 0x3fef5c29    # 1.87f

    const v7, -0x4011eb85    # -1.86f

    const v8, 0x3fb47ae1    # 1.41f

    const v9, -0x3fec28f6    # -2.31f

    const v10, 0x3f68f5c3    # 0.91f

    const v11, -0x3fb147ae    # -3.23f

    const v12, -0x404b851f    # -1.41f

    const v13, 0x3fee147b    # 1.86f

    sget-object v14, Lm0/d;->g:Li0/f;

    if-eqz v14, :cond_0

    return-object v14

    :cond_0
    new-instance v14, Li0/e;

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-string v16, "Rounded.Settings"

    const/high16 v17, 0x41c00000    # 24.0f

    const/high16 v18, 0x41c00000    # 24.0f

    const/high16 v19, 0x41c00000    # 24.0f

    const/high16 v20, 0x41c00000    # 24.0f

    const-wide/16 v21, 0x0

    const/16 v25, 0x60

    move-object v15, v14

    invoke-direct/range {v15 .. v25}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v15, Li0/G;->a:I

    new-instance v15, Lc0/S;

    sget-wide v0, Lc0/u;->b:J

    invoke-direct {v15, v0, v1}, Lc0/S;-><init>(J)V

    const/high16 v0, 0x419c0000    # 19.5f

    const/high16 v1, 0x41400000    # 12.0f

    invoke-static {v0, v1}, LB/j;->d(FF)LE2/z;

    move-result-object v0

    const v21, -0x43dc28f6    # -0.01f

    const v22, -0x4119999a    # -0.45f

    const v23, -0x430a3d71    # -0.03f

    const v24, -0x40d1eb85    # -0.68f

    const/16 v19, 0x0

    const v20, -0x41947ae1    # -0.23f

    move-object/from16 v18, v0

    invoke-virtual/range {v18 .. v24}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v13, v12}, LE2/z;->l(FF)V

    const v21, 0x3f028f5c    # 0.51f

    const v22, -0x40a3d70a    # -0.86f

    const v23, 0x3e851eb8    # 0.26f

    const v24, -0x4059999a    # -1.3f

    const v19, 0x3ecccccd    # 0.4f

    const v20, -0x41666666    # -0.3f

    invoke-virtual/range {v18 .. v24}, LE2/z;->h(FFFFFF)V

    const v1, -0x4010a3d7    # -1.87f

    invoke-virtual {v0, v1, v11}, LE2/z;->l(FF)V

    const v21, -0x40b5c28f    # -0.79f

    const v22, -0x40e147ae    # -0.62f

    const/high16 v23, -0x40600000    # -1.25f

    const v24, -0x4128f5c3    # -0.42f

    const/high16 v19, -0x41800000    # -0.25f

    const v20, -0x411eb852    # -0.44f

    invoke-virtual/range {v18 .. v24}, LE2/z;->h(FFFFFF)V

    const v1, -0x3ff66666    # -2.15f

    invoke-virtual {v0, v1, v10}, LE2/z;->l(FF)V

    const v21, -0x40bd70a4    # -0.76f

    const v22, -0x41051eb8    # -0.49f

    const v23, -0x406a3d71    # -1.17f

    const v24, -0x40d1eb85    # -0.68f

    const v19, -0x41428f5c    # -0.37f

    const v20, -0x417ae148    # -0.26f

    invoke-virtual/range {v18 .. v24}, LE2/z;->h(FFFFFF)V

    const v1, -0x416b851f    # -0.29f

    invoke-virtual {v0, v1, v9}, LE2/z;->l(FF)V

    const v21, 0x4165eb85    # 14.37f

    const/high16 v22, 0x40000000    # 2.0f

    const v23, 0x415deb85    # 13.87f

    const/high16 v24, 0x40000000    # 2.0f

    const v19, 0x416ccccd    # 14.8f

    const v20, 0x401851ec    # 2.38f

    invoke-virtual/range {v18 .. v24}, LE2/z;->g(FFFFFF)V

    const v1, -0x3f9147ae    # -3.73f

    invoke-virtual {v0, v1}, LE2/z;->j(F)V

    const v21, 0x41133333    # 9.2f

    const v22, 0x401851ec    # 2.38f

    const v23, 0x41123d71    # 9.14f

    const v24, 0x403851ec    # 2.88f

    const v19, 0x411a147b    # 9.63f

    const/high16 v20, 0x40000000    # 2.0f

    invoke-virtual/range {v18 .. v24}, LE2/z;->g(FFFFFF)V

    const v1, 0x410d999a    # 8.85f

    const v2, 0x40a6147b    # 5.19f

    invoke-virtual {v0, v1, v2}, LE2/z;->k(FF)V

    const v21, -0x40b33333    # -0.8f

    const v22, 0x3ed70a3d    # 0.42f

    const v23, -0x406a3d71    # -1.17f

    const v24, 0x3f2e147b    # 0.68f

    const v19, -0x412e147b    # -0.41f

    const v20, 0x3e428f5c    # 0.19f

    invoke-virtual/range {v18 .. v24}, LE2/z;->h(FFFFFF)V

    const v1, 0x40b0f5c3    # 5.53f

    const v2, 0x409eb852    # 4.96f

    invoke-virtual {v0, v1, v2}, LE2/z;->k(FF)V

    const/high16 v21, -0x40800000    # -1.0f

    const v22, -0x435c28f6    # -0.02f

    const/high16 v23, -0x40600000    # -1.25f

    const v24, 0x3ed70a3d    # 0.42f

    const v19, -0x41147ae1    # -0.46f

    const v20, -0x41b33333    # -0.2f

    invoke-virtual/range {v18 .. v24}, LE2/z;->h(FFFFFF)V

    const v1, 0x401a3d71    # 2.41f

    const v2, 0x4109eb85    # 8.62f

    invoke-virtual {v0, v1, v2}, LE2/z;->k(FF)V

    const v21, -0x41f0a3d7    # -0.14f

    const v22, 0x3f7d70a4    # 0.99f

    const v23, 0x3e851eb8    # 0.26f

    const v24, 0x3fa66666    # 1.3f

    const/high16 v19, -0x41800000    # -0.25f

    const v20, 0x3ee147ae    # 0.44f

    invoke-virtual/range {v18 .. v24}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v13, v8}, LE2/z;->l(FF)V

    const/high16 v21, 0x40900000    # 4.5f

    const v22, 0x413c51ec    # 11.77f

    const/high16 v23, 0x40900000    # 4.5f

    const/high16 v24, 0x41400000    # 12.0f

    const v19, 0x409051ec    # 4.51f

    const v20, 0x4138cccd    # 11.55f

    invoke-virtual/range {v18 .. v24}, LE2/z;->g(FFFFFF)V

    const v1, 0x3c23d70a    # 0.01f

    const v2, 0x3ee66666    # 0.45f

    const v13, 0x3cf5c28f    # 0.03f

    const v3, 0x3f2e147b    # 0.68f

    invoke-virtual {v0, v1, v2, v13, v3}, LE2/z;->o(FFFF)V

    invoke-virtual {v0, v7, v8}, LE2/z;->l(FF)V

    const v21, -0x40fd70a4    # -0.51f

    const v22, 0x3f5c28f6    # 0.86f

    const v23, -0x417ae148    # -0.26f

    const v24, 0x3fa66666    # 1.3f

    const v19, -0x41333333    # -0.4f

    const v20, 0x3e99999a    # 0.3f

    invoke-virtual/range {v18 .. v24}, LE2/z;->h(FFFFFF)V

    const v1, 0x404eb852    # 3.23f

    invoke-virtual {v0, v6, v1}, LE2/z;->l(FF)V

    const v21, 0x3f4a3d71    # 0.79f

    const v22, 0x3f1eb852    # 0.62f

    const/high16 v23, 0x3fa00000    # 1.25f

    const v24, 0x3ed70a3d    # 0.42f

    const/high16 v19, 0x3e800000    # 0.25f

    const v20, 0x3ee147ae    # 0.44f

    invoke-virtual/range {v18 .. v24}, LE2/z;->h(FFFFFF)V

    const v1, -0x40970a3d    # -0.91f

    invoke-virtual {v0, v5, v1}, LE2/z;->l(FF)V

    const v21, 0x3f428f5c    # 0.76f

    const v22, 0x3efae148    # 0.49f

    const v23, 0x3f95c28f    # 1.17f

    const v24, 0x3f2e147b    # 0.68f

    const v19, 0x3ebd70a4    # 0.37f

    const v20, 0x3e851eb8    # 0.26f

    invoke-virtual/range {v18 .. v24}, LE2/z;->h(FFFFFF)V

    const v1, 0x4013d70a    # 2.31f

    invoke-virtual {v0, v4, v1}, LE2/z;->l(FF)V

    const v21, 0x411a147b    # 9.63f

    const/high16 v22, 0x41b00000    # 22.0f

    const v23, 0x4122147b    # 10.13f

    const/high16 v24, 0x41b00000    # 22.0f

    const v19, 0x41133333    # 9.2f

    const v20, 0x41acf5c3    # 21.62f

    invoke-virtual/range {v18 .. v24}, LE2/z;->g(FFFFFF)V

    const v1, 0x406eb852    # 3.73f

    invoke-virtual {v0, v1}, LE2/z;->j(F)V

    const v21, 0x3f6e147b    # 0.93f

    const v22, -0x413d70a4    # -0.38f

    const v23, 0x3f7d70a4    # 0.99f

    const v24, -0x409eb852    # -0.88f

    const/high16 v19, 0x3f000000    # 0.5f

    const/16 v20, 0x0

    invoke-virtual/range {v18 .. v24}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v4, v9}, LE2/z;->l(FF)V

    const v21, 0x3f4ccccd    # 0.8f

    const v22, -0x4128f5c3    # -0.42f

    const v23, 0x3f95c28f    # 1.17f

    const v24, -0x40d1eb85    # -0.68f

    const v19, 0x3ed1eb85    # 0.41f

    const v20, -0x41bd70a4    # -0.19f

    invoke-virtual/range {v18 .. v24}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v5, v10}, LE2/z;->l(FF)V

    const/high16 v21, 0x3f800000    # 1.0f

    const v22, 0x3ca3d70a    # 0.02f

    const/high16 v23, 0x3fa00000    # 1.25f

    const v24, -0x4128f5c3    # -0.42f

    const v19, 0x3eeb851f    # 0.46f

    const v20, 0x3e4ccccd    # 0.2f

    invoke-virtual/range {v18 .. v24}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v6, v11}, LE2/z;->l(FF)V

    const v21, 0x3e0f5c29    # 0.14f

    const v22, -0x40828f5c    # -0.99f

    const v23, -0x417ae148    # -0.26f

    const v24, -0x4059999a    # -1.3f

    const/high16 v19, 0x3e800000    # 0.25f

    const v20, -0x411eb852    # -0.44f

    invoke-virtual/range {v18 .. v24}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v7, v12}, LE2/z;->l(FF)V

    const/high16 v21, 0x419c0000    # 19.5f

    const v22, 0x4143ae14    # 12.23f

    const/high16 v23, 0x419c0000    # 19.5f

    const/high16 v24, 0x41400000    # 12.0f

    const v19, 0x419beb85    # 19.49f

    const v20, 0x41473333    # 12.45f

    invoke-virtual/range {v18 .. v24}, LE2/z;->g(FFFFFF)V

    invoke-virtual {v0}, LE2/z;->f()V

    const/high16 v1, 0x41780000    # 15.5f

    const v2, 0x4140a3d7    # 12.04f

    invoke-virtual {v0, v2, v1}, LE2/z;->m(FF)V

    const/high16 v21, -0x3fa00000    # -3.5f

    const v22, -0x40370a3d    # -1.57f

    const/high16 v23, -0x3fa00000    # -3.5f

    const/high16 v24, -0x3fa00000    # -3.5f

    const v19, -0x4008f5c3    # -1.93f

    const/16 v20, 0x0

    invoke-virtual/range {v18 .. v24}, LE2/z;->h(FFFFFF)V

    const/high16 v1, -0x3fa00000    # -3.5f

    const/high16 v2, 0x40600000    # 3.5f

    const v3, 0x3fc8f5c3    # 1.57f

    invoke-virtual {v0, v3, v1, v2, v1}, LE2/z;->o(FFFF)V

    invoke-virtual {v0, v2, v3, v2, v2}, LE2/z;->o(FFFF)V

    const v1, 0x415f851f    # 13.97f

    const/high16 v2, 0x41780000    # 15.5f

    const v3, 0x4140a3d7    # 12.04f

    invoke-virtual {v0, v1, v2, v3, v2}, LE2/z;->n(FFFF)V

    invoke-virtual {v0}, LE2/z;->f()V

    iget-object v0, v0, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v14, v0, v15}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v14}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, Lm0/d;->g:Li0/f;

    return-object v0
.end method

.method public static final W()Li0/f;
    .locals 23

    const/high16 v0, 0x41500000    # 13.0f

    const/high16 v1, 0x40e00000    # 7.0f

    const/high16 v2, 0x41100000    # 9.0f

    const/high16 v3, 0x41880000    # 17.0f

    const/high16 v4, 0x40a00000    # 5.0f

    const v5, 0x3ee66666    # 0.45f

    const v6, -0x4119999a    # -0.45f

    const/high16 v7, 0x40400000    # 3.0f

    const/high16 v8, 0x40800000    # 4.0f

    const/high16 v9, 0x3f800000    # 1.0f

    const/high16 v10, -0x40800000    # -1.0f

    sget-object v11, Lm0/d;->h:Li0/f;

    if-eqz v11, :cond_0

    return-object v11

    :cond_0
    new-instance v11, Li0/e;

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-string v13, "Rounded.Tune"

    const/high16 v14, 0x41c00000    # 24.0f

    const/high16 v15, 0x41c00000    # 24.0f

    const/high16 v16, 0x41c00000    # 24.0f

    const/high16 v17, 0x41c00000    # 24.0f

    const-wide/16 v18, 0x0

    const/16 v22, 0x60

    move-object v12, v11

    invoke-direct/range {v12 .. v22}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v12, Li0/G;->a:I

    new-instance v12, Lc0/S;

    sget-wide v13, Lc0/u;->b:J

    invoke-direct {v12, v13, v14}, Lc0/S;-><init>(J)V

    const/high16 v13, 0x41900000    # 18.0f

    invoke-static {v7, v13}, LB/j;->d(FF)LE2/z;

    move-result-object v13

    const v17, 0x3ee66666    # 0.45f

    const/high16 v18, 0x3f800000    # 1.0f

    const/high16 v19, 0x3f800000    # 1.0f

    const/high16 v20, 0x3f800000    # 1.0f

    const/4 v15, 0x0

    const v16, 0x3f0ccccd    # 0.55f

    move-object v14, v13

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v13, v4}, LE2/z;->j(F)V

    const/high16 v14, -0x40000000    # -2.0f

    invoke-virtual {v13, v14}, LE2/z;->r(F)V

    invoke-virtual {v13, v8, v3}, LE2/z;->k(FF)V

    const/high16 v17, -0x40800000    # -1.0f

    const v18, 0x3ee66666    # 0.45f

    const/high16 v19, -0x40800000    # -1.0f

    const v15, -0x40f33333    # -0.55f

    const/16 v16, 0x0

    move-object v14, v13

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v13}, LE2/z;->f()V

    const/high16 v14, 0x40c00000    # 6.0f

    invoke-virtual {v13, v7, v14}, LE2/z;->m(FF)V

    const v17, 0x3ee66666    # 0.45f

    const/high16 v18, 0x3f800000    # 1.0f

    const/high16 v19, 0x3f800000    # 1.0f

    const/4 v15, 0x0

    const v16, 0x3f0ccccd    # 0.55f

    move-object v14, v13

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v13, v2}, LE2/z;->j(F)V

    invoke-virtual {v13, v0, v4}, LE2/z;->k(FF)V

    invoke-virtual {v13, v8, v4}, LE2/z;->k(FF)V

    const/high16 v17, -0x40800000    # -1.0f

    const v18, 0x3ee66666    # 0.45f

    const/high16 v19, -0x40800000    # -1.0f

    const v15, -0x40f33333    # -0.55f

    const/16 v16, 0x0

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v13}, LE2/z;->f()V

    const/high16 v4, 0x41a00000    # 20.0f

    invoke-virtual {v13, v0, v4}, LE2/z;->m(FF)V

    invoke-virtual {v13, v10}, LE2/z;->r(F)V

    invoke-virtual {v13, v1}, LE2/z;->j(F)V

    const/high16 v17, 0x3f800000    # 1.0f

    const v18, -0x4119999a    # -0.45f

    const/high16 v19, 0x3f800000    # 1.0f

    const/high16 v20, -0x40800000    # -1.0f

    const v15, 0x3f0ccccd    # 0.55f

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v13, v6, v10, v10, v10}, LE2/z;->o(FFFF)V

    const/high16 v0, -0x3f200000    # -7.0f

    invoke-virtual {v13, v0}, LE2/z;->j(F)V

    invoke-virtual {v13, v10}, LE2/z;->r(F)V

    const v17, -0x4119999a    # -0.45f

    const/high16 v18, -0x40800000    # -1.0f

    const/high16 v19, -0x40800000    # -1.0f

    const/4 v15, 0x0

    const v16, -0x40f33333    # -0.55f

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v13, v10, v5, v10, v9}, LE2/z;->o(FFFF)V

    invoke-virtual {v13, v8}, LE2/z;->r(F)V

    const v17, 0x3ee66666    # 0.45f

    const/high16 v18, 0x3f800000    # 1.0f

    const/high16 v19, 0x3f800000    # 1.0f

    const/high16 v20, 0x3f800000    # 1.0f

    const v16, 0x3f0ccccd    # 0.55f

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v13, v9, v6, v9, v10}, LE2/z;->o(FFFF)V

    invoke-virtual {v13}, LE2/z;->f()V

    const/high16 v0, 0x41200000    # 10.0f

    invoke-virtual {v13, v1, v0}, LE2/z;->m(FF)V

    invoke-virtual {v13, v9}, LE2/z;->r(F)V

    const/high16 v0, 0x41300000    # 11.0f

    invoke-virtual {v13, v8, v0}, LE2/z;->k(FF)V

    const/high16 v17, -0x40800000    # -1.0f

    const v18, 0x3ee66666    # 0.45f

    const/high16 v19, -0x40800000    # -1.0f

    const v15, -0x40f33333    # -0.55f

    const/16 v16, 0x0

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v13, v5, v9, v9, v9}, LE2/z;->o(FFFF)V

    invoke-virtual {v13, v7}, LE2/z;->j(F)V

    invoke-virtual {v13, v9}, LE2/z;->r(F)V

    const v17, 0x3ee66666    # 0.45f

    const/high16 v18, 0x3f800000    # 1.0f

    const/high16 v19, 0x3f800000    # 1.0f

    const/4 v15, 0x0

    const v16, 0x3f0ccccd    # 0.55f

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v13, v9, v6, v9, v10}, LE2/z;->o(FFFF)V

    const/high16 v0, -0x3f800000    # -4.0f

    invoke-virtual {v13, v0}, LE2/z;->r(F)V

    const v17, -0x4119999a    # -0.45f

    const/high16 v18, -0x40800000    # -1.0f

    const/high16 v19, -0x40800000    # -1.0f

    const/high16 v20, -0x40800000    # -1.0f

    const v16, -0x40f33333    # -0.55f

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v13, v10, v5, v10, v9}, LE2/z;->o(FFFF)V

    invoke-virtual {v13}, LE2/z;->f()V

    const/high16 v0, 0x41a80000    # 21.0f

    const/high16 v4, 0x41400000    # 12.0f

    invoke-virtual {v13, v0, v4}, LE2/z;->m(FF)V

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    const/high16 v0, -0x3ef00000    # -9.0f

    invoke-virtual {v13, v0}, LE2/z;->j(F)V

    const/high16 v0, 0x40000000    # 2.0f

    invoke-virtual {v13, v0}, LE2/z;->r(F)V

    invoke-virtual {v13, v2}, LE2/z;->j(F)V

    const/high16 v17, 0x3f800000    # 1.0f

    const v18, -0x4119999a    # -0.45f

    const/high16 v19, 0x3f800000    # 1.0f

    const v15, 0x3f0ccccd    # 0.55f

    const/16 v16, 0x0

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v13}, LE2/z;->f()V

    const/high16 v0, 0x41800000    # 16.0f

    invoke-virtual {v13, v0, v2}, LE2/z;->m(FF)V

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v13, v3, v1}, LE2/z;->k(FF)V

    invoke-virtual {v13, v7}, LE2/z;->j(F)V

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v13, v6, v10, v10, v10}, LE2/z;->o(FFFF)V

    const/high16 v0, -0x3fc00000    # -3.0f

    invoke-virtual {v13, v0}, LE2/z;->j(F)V

    invoke-virtual {v13, v3, v8}, LE2/z;->k(FF)V

    const v17, -0x4119999a    # -0.45f

    const/high16 v18, -0x40800000    # -1.0f

    const/high16 v19, -0x40800000    # -1.0f

    const/4 v15, 0x0

    const v16, -0x40f33333    # -0.55f

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v13, v10, v5, v10, v9}, LE2/z;->o(FFFF)V

    invoke-virtual {v13, v8}, LE2/z;->r(F)V

    const v17, 0x3ee66666    # 0.45f

    const/high16 v18, 0x3f800000    # 1.0f

    const/high16 v19, 0x3f800000    # 1.0f

    const/high16 v20, 0x3f800000    # 1.0f

    const v16, 0x3f0ccccd    # 0.55f

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v13}, LE2/z;->f()V

    iget-object v0, v13, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v11, v0, v12}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v11}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, Lm0/d;->h:Li0/f;

    return-object v0
.end method

.method public static final X(Landroid/view/KeyEvent;)I
    .locals 1

    invoke-virtual {p0}, Landroid/view/KeyEvent;->getAction()I

    move-result p0

    if-eqz p0, :cond_0

    const/4 v0, 0x1

    if-eq p0, v0, :cond_1

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :cond_1
    :goto_0
    return v0
.end method

.method public static final Y(II)I
    .locals 0

    shr-int/2addr p0, p1

    and-int/lit8 p0, p0, 0x1f

    return p0
.end method

.method public static final Z(Lb0/e;)Z
    .locals 6

    iget-wide v0, p0, Lb0/e;->e:J

    invoke-static {v0, v1}, Lb0/a;->b(J)F

    move-result v0

    iget-wide v1, p0, Lb0/e;->e:J

    invoke-static {v1, v2}, Lb0/a;->c(J)F

    move-result v3

    cmpg-float v0, v0, v3

    if-nez v0, :cond_0

    invoke-static {v1, v2}, Lb0/a;->b(J)F

    move-result v0

    iget-wide v3, p0, Lb0/e;->f:J

    invoke-static {v3, v4}, Lb0/a;->b(J)F

    move-result v5

    cmpg-float v0, v0, v5

    if-nez v0, :cond_0

    invoke-static {v1, v2}, Lb0/a;->b(J)F

    move-result v0

    invoke-static {v3, v4}, Lb0/a;->c(J)F

    move-result v3

    cmpg-float v0, v0, v3

    if-nez v0, :cond_0

    invoke-static {v1, v2}, Lb0/a;->b(J)F

    move-result v0

    iget-wide v3, p0, Lb0/e;->g:J

    invoke-static {v3, v4}, Lb0/a;->b(J)F

    move-result v5

    cmpg-float v0, v0, v5

    if-nez v0, :cond_0

    invoke-static {v1, v2}, Lb0/a;->b(J)F

    move-result v0

    invoke-static {v3, v4}, Lb0/a;->c(J)F

    move-result v3

    cmpg-float v0, v0, v3

    if-nez v0, :cond_0

    invoke-static {v1, v2}, Lb0/a;->b(J)F

    move-result v0

    iget-wide v3, p0, Lb0/e;->h:J

    invoke-static {v3, v4}, Lb0/a;->b(J)F

    move-result p0

    cmpg-float p0, v0, p0

    if-nez p0, :cond_0

    invoke-static {v1, v2}, Lb0/a;->b(J)F

    move-result p0

    invoke-static {v3, v4}, Lb0/a;->c(J)F

    move-result v0

    cmpg-float p0, p0, v0

    if-nez p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static final a(Ljava/lang/String;Lcom/ar/music/app/data/Palette;LV/q;Ljava/lang/String;FLjava/lang/String;LJ/p;I)V
    .locals 16

    move-object/from16 v6, p0

    move-object/from16 v7, p1

    move-object/from16 v8, p2

    move-object/from16 v9, p3

    move-object/from16 v10, p5

    move-object/from16 v11, p6

    move/from16 v12, p7

    const-string v0, "artStyle"

    invoke-static {v0, v6}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "palette"

    invoke-static {v0, v7}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, -0x12224685

    invoke-virtual {v11, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v12, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v11, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v12

    goto :goto_1

    :cond_1
    move v0, v12

    :goto_1
    and-int/lit8 v1, v12, 0x30

    if-nez v1, :cond_3

    invoke-virtual {v11, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, v12, 0x180

    if-nez v1, :cond_5

    invoke-virtual {v11, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, v12, 0xc00

    if-nez v1, :cond_7

    invoke-virtual {v11, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    const/16 v1, 0x800

    goto :goto_4

    :cond_6
    const/16 v1, 0x400

    :goto_4
    or-int/2addr v0, v1

    :cond_7
    and-int/lit16 v1, v12, 0x6000

    move/from16 v13, p4

    if-nez v1, :cond_9

    invoke-virtual {v11, v13}, LJ/p;->d(F)Z

    move-result v1

    if-eqz v1, :cond_8

    const/16 v1, 0x4000

    goto :goto_5

    :cond_8
    const/16 v1, 0x2000

    :goto_5
    or-int/2addr v0, v1

    :cond_9
    const/high16 v1, 0x30000

    and-int/2addr v1, v12

    if-nez v1, :cond_b

    invoke-virtual {v11, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_a

    const/high16 v1, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v1, 0x10000

    :goto_6
    or-int/2addr v0, v1

    :cond_b
    const v1, 0x12493

    and-int/2addr v1, v0

    const v2, 0x12492

    if-ne v1, v2, :cond_d

    invoke-virtual/range {p6 .. p6}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_c

    goto :goto_7

    :cond_c
    invoke-virtual/range {p6 .. p6}, LJ/p;->Q()V

    goto/16 :goto_a

    :cond_d
    :goto_7
    invoke-static/range {p4 .. p4}, Lx/e;->a(F)Lx/d;

    move-result-object v1

    invoke-static {v8, v1}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v1

    sget-object v2, LV/b;->d:LV/i;

    const/4 v14, 0x0

    invoke-static {v2, v14}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v2

    iget v3, v11, LJ/p;->P:I

    invoke-virtual/range {p6 .. p6}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v11, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    sget-object v5, Lu0/k;->c:Lu0/j;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p6 .. p6}, LJ/p;->Z()V

    iget-boolean v15, v11, LJ/p;->O:Z

    if-eqz v15, :cond_e

    invoke-virtual {v11, v5}, LJ/p;->m(LD2/a;)V

    goto :goto_8

    :cond_e
    invoke-virtual/range {p6 .. p6}, LJ/p;->i0()V

    :goto_8
    sget-object v5, Lu0/j;->f:Lu0/h;

    invoke-static {v5, v11, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v11, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->g:Lu0/h;

    iget-boolean v4, v11, LJ/p;->O:Z

    if-nez v4, :cond_f

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v4, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_10

    :cond_f
    invoke-static {v3, v11, v3, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_10
    sget-object v2, Lu0/j;->d:Lu0/h;

    invoke-static {v2, v11, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    and-int/lit8 v1, v0, 0xe

    or-int/lit16 v1, v1, 0x180

    and-int/lit8 v0, v0, 0x70

    or-int v5, v1, v0

    const/4 v3, 0x0

    sget-object v15, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object v2, v15

    move-object/from16 v4, p6

    invoke-static/range {v0 .. v5}, Lm0/d;->e(Ljava/lang/String;Lcom/ar/music/app/data/Palette;LV/q;Ljava/lang/String;LJ/p;I)V

    const v0, -0x250f25be

    invoke-virtual {v11, v0}, LJ/p;->V(I)V

    if-eqz v9, :cond_14

    invoke-static/range {p3 .. p3}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_11

    goto :goto_9

    :cond_11
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:LJ/Y0;

    invoke-virtual {v11, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    new-instance v1, LP1/h;

    invoke-direct {v1, v0}, LP1/h;-><init>(Landroid/content/Context;)V

    iput-object v9, v1, LP1/h;->c:Ljava/lang/Object;

    const/16 v0, 0x300

    invoke-virtual {v1, v0}, LP1/h;->b(I)V

    sget-object v0, LR1/b;->a:LR1/b;

    iput-object v0, v1, LP1/h;->i:LR1/b;

    new-instance v0, LN1/b;

    invoke-direct {v0, v9}, LN1/b;-><init>(Ljava/lang/String;)V

    iput-object v0, v1, LP1/h;->e:LN1/b;

    iput-object v9, v1, LP1/h;->f:Ljava/lang/String;

    invoke-virtual {v1}, LP1/h;->a()LP1/i;

    move-result-object v0

    if-eqz v10, :cond_12

    const-string v1, " cover artwork"

    invoke-virtual {v10, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_13

    :cond_12
    const-string v1, "Cover artwork"

    :cond_13
    const v2, 0x180180

    invoke-static {v0, v1, v15, v11, v2}, LG1/t;->b(LP1/i;Ljava/lang/String;LV/q;LJ/p;I)V

    :cond_14
    :goto_9
    invoke-virtual {v11, v14}, LJ/p;->q(Z)V

    const/4 v0, 0x1

    invoke-virtual {v11, v0}, LJ/p;->q(Z)V

    :goto_a
    invoke-virtual/range {p6 .. p6}, LJ/p;->u()LJ/s0;

    move-result-object v11

    if-eqz v11, :cond_15

    new-instance v14, LV1/K;

    move-object v0, v14

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move/from16 v5, p4

    move-object/from16 v6, p5

    move/from16 v7, p7

    invoke-direct/range {v0 .. v7}, LV1/K;-><init>(Ljava/lang/String;Lcom/ar/music/app/data/Palette;LV/q;Ljava/lang/String;FLjava/lang/String;I)V

    iput-object v14, v11, LJ/s0;->d:LD2/e;

    :cond_15
    return-void
.end method

.method public static varargs a0(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
    .locals 9

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    array-length v2, p1

    if-ge v1, v2, :cond_1

    aget-object v2, p1, v1

    if-nez v2, :cond_0

    const-string v2, "null"

    goto :goto_1

    :cond_0
    :try_start_0
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v5, 0x40

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {v2}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v4, "com.google.common.base.Strings"

    invoke-static {v4}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    move-result-object v4

    sget-object v5, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "Exception during lenientFormat for "

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v5, v6, v3}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "<"

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " threw "

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ">"

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    :goto_1
    aput-object v2, p1, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v2

    array-length v3, p1

    mul-int/lit8 v3, v3, 0x10

    add-int/2addr v3, v2

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    move v2, v0

    :goto_2
    array-length v3, p1

    if-ge v0, v3, :cond_3

    const-string v3, "%s"

    invoke-virtual {p0, v3, v2}, Ljava/lang/String;->indexOf(Ljava/lang/String;I)I

    move-result v3

    const/4 v4, -0x1

    if-ne v3, v4, :cond_2

    goto :goto_3

    :cond_2
    invoke-virtual {v1, p0, v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    add-int/lit8 v2, v0, 0x1

    aget-object v0, p1, v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    add-int/lit8 v0, v3, 0x2

    move v8, v2

    move v2, v0

    move v0, v8

    goto :goto_2

    :cond_3
    :goto_3
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v3

    invoke-virtual {v1, p0, v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    array-length p0, p1

    if-ge v0, p0, :cond_5

    const-string p0, " ["

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 p0, v0, 0x1

    aget-object v0, p1, v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    :goto_4
    array-length v0, p1

    if-ge p0, v0, :cond_4

    const-string v0, ", "

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v0, p0, 0x1

    aget-object p0, p1, p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move p0, v0

    goto :goto_4

    :cond_4
    const/16 p0, 0x5d

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_5
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final b(Lcom/ar/music/app/data/Track;LV1/j4;LV1/S2;LV/q;LJ/p;I)V
    .locals 27

    move-object/from16 v7, p0

    move-object/from16 v8, p1

    move-object/from16 v9, p2

    move-object/from16 v10, p3

    move-object/from16 v15, p4

    move/from16 v14, p5

    const v0, -0x32c6f8b7    # -1.940164E8f

    invoke-virtual {v15, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v14, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v15, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v14

    goto :goto_1

    :cond_1
    move v0, v14

    :goto_1
    and-int/lit8 v1, v14, 0x30

    if-nez v1, :cond_3

    invoke-virtual {v15, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, v14, 0x180

    if-nez v1, :cond_5

    invoke-virtual {v15, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, v14, 0xc00

    if-nez v1, :cond_7

    invoke-virtual {v15, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    const/16 v1, 0x800

    goto :goto_4

    :cond_6
    const/16 v1, 0x400

    :goto_4
    or-int/2addr v0, v1

    :cond_7
    and-int/lit16 v1, v0, 0x493

    const/16 v3, 0x492

    if-ne v1, v3, :cond_9

    invoke-virtual/range {p4 .. p4}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_8

    goto :goto_5

    :cond_8
    invoke-virtual/range {p4 .. p4}, LJ/p;->Q()V

    move-object v9, v8

    move-object v1, v15

    goto/16 :goto_b

    :cond_9
    :goto_5
    sget-object v1, LW1/c;->c:LJ/Y0;

    invoke-virtual {v15, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LW1/a;

    sget-object v1, LW1/c;->d:LJ/Y0;

    invoke-virtual {v15, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LW1/b;

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getPalette()Lcom/ar/music/app/data/Palette;

    move-result-object v1

    invoke-static/range {p4 .. p4}, LV1/C0;->w(LJ/p;)Z

    move-result v3

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v4

    const v5, 0x3d9b3567

    invoke-virtual {v15, v5}, LJ/p;->V(I)V

    invoke-virtual {v15, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual/range {p4 .. p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    sget-object v6, LJ/l;->a:LJ/W;

    sget-object v11, LJ/W;->i:LJ/W;

    const/4 v12, 0x0

    if-nez v4, :cond_a

    if-ne v5, v6, :cond_b

    :cond_a
    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-static {v4, v11}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v5

    invoke-virtual {v15, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_b
    check-cast v5, LJ/c0;

    const/4 v4, 0x0

    invoke-virtual {v15, v4}, LJ/p;->q(Z)V

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v13

    const v2, 0x3d9b3cc7

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    invoke-virtual {v15, v13}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual/range {p4 .. p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v13

    if-nez v2, :cond_c

    if-ne v13, v6, :cond_d

    :cond_c
    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-static {v2, v11}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v13

    invoke-virtual {v15, v13}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_d
    check-cast v13, LJ/c0;

    invoke-virtual {v15, v4}, LJ/p;->q(Z)V

    sget-object v11, LV/b;->q:LV/g;

    sget-object v2, Lt/i;->c:Lt/c;

    const/16 v12, 0x30

    invoke-static {v2, v11, v15, v12}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v12, v15, LJ/p;->P:I

    invoke-virtual/range {p4 .. p4}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v15, v10}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v14

    sget-object v19, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v19 .. v19}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v10, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p4 .. p4}, LJ/p;->Z()V

    move-object/from16 v19, v11

    iget-boolean v11, v15, LJ/p;->O:Z

    if-eqz v11, :cond_e

    invoke-virtual {v15, v10}, LJ/p;->m(LD2/a;)V

    goto :goto_6

    :cond_e
    invoke-virtual/range {p4 .. p4}, LJ/p;->i0()V

    :goto_6
    sget-object v11, Lu0/j;->f:Lu0/h;

    invoke-static {v11, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    move/from16 v20, v0

    iget-boolean v0, v15, LJ/p;->O:Z

    if-nez v0, :cond_f

    invoke-virtual/range {p4 .. p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v0, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_10

    :cond_f
    invoke-static {v12, v15, v12, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_10
    sget-object v0, Lu0/j;->d:Lu0/h;

    invoke-static {v0, v15, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v8, LV/n;->a:LV/n;

    const/high16 v12, 0x3f800000    # 1.0f

    invoke-static {v8, v12}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v14

    invoke-static {v14}, Landroidx/compose/foundation/layout/a;->d(LV/q;)LV/q;

    move-result-object v14

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v12

    const v7, -0x75f03afd

    invoke-virtual {v15, v7}, LJ/p;->V(I)V

    invoke-virtual {v15, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    invoke-virtual {v15, v13}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v21

    or-int v7, v7, v21

    invoke-virtual {v15, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v21

    or-int v7, v7, v21

    move-object/from16 v21, v8

    invoke-virtual/range {p4 .. p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v7, :cond_11

    if-ne v8, v6, :cond_12

    :cond_11
    new-instance v8, LV1/m3;

    const/4 v7, 0x0

    invoke-direct {v8, v5, v13, v9, v7}, LV1/m3;-><init>(LJ/c0;LJ/c0;LV1/S2;Lu2/d;)V

    invoke-virtual {v15, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_12
    check-cast v8, LD2/e;

    const/4 v7, 0x0

    invoke-virtual {v15, v7}, LJ/p;->q(Z)V

    invoke-static {v14, v12, v8}, Lo0/w;->a(LV/q;Ljava/lang/Object;LD2/e;)LV/q;

    move-result-object v8

    sget-object v12, LV/b;->h:LV/i;

    invoke-static {v12, v7}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v12

    iget v7, v15, LJ/p;->P:I

    invoke-virtual/range {p4 .. p4}, LJ/p;->n()LJ/n0;

    move-result-object v14

    invoke-static {v15, v8}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v8

    invoke-virtual/range {p4 .. p4}, LJ/p;->Z()V

    iget-boolean v9, v15, LJ/p;->O:Z

    if-eqz v9, :cond_13

    invoke-virtual {v15, v10}, LJ/p;->m(LD2/a;)V

    goto :goto_7

    :cond_13
    invoke-virtual/range {p4 .. p4}, LJ/p;->i0()V

    :goto_7
    invoke-static {v11, v15, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v15, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v9, v15, LJ/p;->O:Z

    if-nez v9, :cond_14

    invoke-virtual/range {p4 .. p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v9, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_15

    :cond_14
    invoke-static {v7, v15, v7, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_15
    invoke-static {v0, v15, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v7, -0x746de045

    invoke-virtual {v15, v7}, LJ/p;->V(I)V

    invoke-virtual {v15, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    invoke-virtual/range {p4 .. p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v7, :cond_16

    if-ne v8, v6, :cond_17

    :cond_16
    new-instance v8, LV1/I1;

    const/4 v7, 0x1

    invoke-direct {v8, v1, v7}, LV1/I1;-><init>(Lcom/ar/music/app/data/Palette;I)V

    invoke-virtual {v15, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_17
    check-cast v8, LD2/c;

    const/4 v1, 0x0

    invoke-virtual {v15, v1}, LJ/p;->q(Z)V

    sget-object v7, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    const/4 v9, 0x6

    invoke-static {v7, v8, v15, v9}, Le1/f;->a(LV/q;LD2/c;LJ/p;I)V

    const v1, -0x746d9ad7

    invoke-virtual {v15, v1}, LJ/p;->V(I)V

    if-eqz v3, :cond_18

    const/16 v1, 0x10c

    int-to-float v1, v1

    :goto_8
    const/4 v3, 0x0

    goto :goto_9

    :cond_18
    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:LJ/z;

    invoke-virtual {v15, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/res/Configuration;

    iget v1, v1, Landroid/content/res/Configuration;->screenHeightDp:I

    int-to-float v1, v1

    const v3, 0x3ee147ae    # 0.44f

    mul-float/2addr v1, v3

    goto :goto_8

    :goto_9
    invoke-virtual {v15, v3}, LJ/p;->q(Z)V

    move-object/from16 v8, v21

    invoke-static {v8, v1}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v1

    const v3, -0x746d82af

    invoke-virtual {v15, v3}, LJ/p;->V(I)V

    invoke-virtual {v15, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v15, v13}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v12

    or-int/2addr v3, v12

    invoke-virtual/range {p4 .. p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v3, :cond_19

    if-ne v12, v6, :cond_1a

    :cond_19
    new-instance v12, LV1/a3;

    const/4 v3, 0x0

    invoke-direct {v12, v5, v13, v3}, LV1/a3;-><init>(LJ/c0;LJ/c0;I)V

    invoke-virtual {v15, v12}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1a
    check-cast v12, LD2/c;

    const/4 v3, 0x0

    invoke-virtual {v15, v3}, LJ/p;->q(Z)V

    invoke-static {v1, v12}, Landroidx/compose/ui/graphics/a;->a(LV/q;LD2/c;)LV/q;

    move-result-object v1

    const/16 v3, 0x1a

    int-to-float v3, v3

    const/16 v5, 0x20

    int-to-float v5, v5

    invoke-static {v5}, Lx/e;->a(F)Lx/d;

    move-result-object v12

    const/16 v13, 0x18

    invoke-static {v1, v3, v12, v13}, La/a;->z0(LV/q;FLx/d;I)LV/q;

    move-result-object v1

    invoke-static {v5}, Lx/e;->a(F)Lx/d;

    move-result-object v3

    invoke-static {v1, v3}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v21

    const v1, -0x746d5886

    invoke-virtual {v15, v1}, LJ/p;->V(I)V

    move-object/from16 v14, p2

    invoke-virtual {v15, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    move-object/from16 v13, p0

    invoke-virtual {v15, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v1, v3

    invoke-virtual/range {p4 .. p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_1b

    if-ne v3, v6, :cond_1c

    :cond_1b
    new-instance v3, LV1/P;

    const/16 v1, 0x8

    invoke-direct {v3, v14, v13, v1}, LV1/P;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;I)V

    invoke-virtual {v15, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1c
    move-object/from16 v25, v3

    check-cast v25, LD2/a;

    const/4 v1, 0x0

    invoke-virtual {v15, v1}, LJ/p;->q(Z)V

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v22, 0x0

    const/16 v26, 0x7

    invoke-static/range {v21 .. v26}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v1

    sget-object v3, LV/b;->d:LV/i;

    const/4 v6, 0x0

    invoke-static {v3, v6}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v3

    iget v6, v15, LJ/p;->P:I

    invoke-virtual/range {p4 .. p4}, LJ/p;->n()LJ/n0;

    move-result-object v12

    invoke-static {v15, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual/range {p4 .. p4}, LJ/p;->Z()V

    iget-boolean v9, v15, LJ/p;->O:Z

    if-eqz v9, :cond_1d

    invoke-virtual {v15, v10}, LJ/p;->m(LD2/a;)V

    goto :goto_a

    :cond_1d
    invoke-virtual/range {p4 .. p4}, LJ/p;->i0()V

    :goto_a
    invoke-static {v11, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v15, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v15, LJ/p;->O:Z

    if-nez v2, :cond_1e

    invoke-virtual/range {p4 .. p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1f

    :cond_1e
    invoke-static {v6, v15, v6, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1f
    invoke-static {v0, v15, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v9, p1

    iget-object v0, v9, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Settings;->getArtworkTransition()Ljava/lang/String;

    move-result-object v1

    iget-object v0, v9, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Settings;->getReducedMotion()Z

    move-result v2

    and-int/lit8 v0, v20, 0xe

    or-int/lit16 v6, v0, 0x6c00

    move-object/from16 v0, p0

    move-object v3, v7

    move v4, v5

    move-object/from16 v5, p4

    invoke-static/range {v0 .. v6}, Lm0/d;->g(Lcom/ar/music/app/data/Track;Ljava/lang/String;ZLV/q;FLJ/p;I)V

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    sget-wide v1, Lc0/u;->d:J

    const v3, 0x3e6147ae    # 0.22f

    invoke-static {v3, v1, v2}, Lc0/u;->c(FJ)J

    move-result-wide v3

    new-instance v5, Lc0/u;

    invoke-direct {v5, v3, v4}, Lc0/u;-><init>(J)V

    new-instance v3, Lq2/i;

    invoke-direct {v3, v0, v5}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/high16 v0, 0x3e800000    # 0.25f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    sget-wide v4, Lc0/u;->g:J

    new-instance v6, Lc0/u;

    invoke-direct {v6, v4, v5}, Lc0/u;-><init>(J)V

    new-instance v10, Lq2/i;

    invoke-direct {v10, v0, v6}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/high16 v0, 0x3f400000    # 0.75f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    new-instance v6, Lc0/u;

    invoke-direct {v6, v4, v5}, Lc0/u;-><init>(J)V

    new-instance v4, Lq2/i;

    invoke-direct {v4, v0, v6}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    const v0, 0x3dcccccd    # 0.1f

    invoke-static {v0, v1, v2}, Lc0/u;->c(FJ)J

    move-result-wide v0

    new-instance v2, Lc0/u;

    invoke-direct {v2, v0, v1}, Lc0/u;-><init>(J)V

    new-instance v0, Lq2/i;

    invoke-direct {v0, v5, v2}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v3, v10, v4, v0}, [Lq2/i;

    move-result-object v21

    const-wide/16 v22, 0x0

    const-wide/16 v24, 0x0

    const/16 v26, 0xe

    invoke-static/range {v21 .. v26}, LI0/E;->p([Lq2/i;JJI)Lc0/C;

    move-result-object v0

    invoke-static {v7, v0}, Landroidx/compose/foundation/a;->a(LV/q;Lc0/N;)LV/q;

    move-result-object v0

    const/4 v1, 0x6

    invoke-static {v0, v15, v1}, Lt/n;->a(LV/q;LJ/p;I)V

    const/4 v0, 0x1

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    const/16 v1, 0x8

    int-to-float v1, v1

    invoke-static {v8, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v15, v1}, Lt/b;->b(LJ/p;LV/q;)V

    const/4 v1, 0x7

    int-to-float v1, v1

    new-instance v12, Lt/f;

    new-instance v2, LD0/a;

    const/16 v3, 0x9

    move-object/from16 v4, v19

    invoke-direct {v2, v3, v4}, LD0/a;-><init>(ILjava/lang/Object;)V

    invoke-direct {v12, v1, v2}, Lt/f;-><init>(FLD2/e;)V

    const/4 v1, 0x6

    int-to-float v1, v1

    invoke-static {v1}, Lt/i;->h(F)Lt/f;

    move-result-object v1

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v8, v2}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v11

    new-instance v2, LV1/n3;

    const/4 v3, 0x0

    invoke-direct {v2, v13, v9, v3}, LV1/n3;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    const v3, -0x3d9b7cf2

    invoke-static {v3, v2, v15}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v17

    const/4 v2, 0x0

    const/16 v16, 0x0

    const/4 v3, 0x0

    const v19, 0x1801b6

    const/16 v20, 0x38

    move-object v13, v1

    move v14, v3

    move-object v1, v15

    move v15, v2

    move-object/from16 v18, p4

    invoke-static/range {v11 .. v20}, Lt/I;->a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    :goto_b
    invoke-virtual/range {p4 .. p4}, LJ/p;->u()LJ/s0;

    move-result-object v7

    if-eqz v7, :cond_20

    new-instance v8, LV1/L;

    const/4 v6, 0x3

    move-object v0, v8

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move/from16 v5, p5

    invoke-direct/range {v0 .. v6}, LV1/L;-><init>(Lcom/ar/music/app/data/Track;LV1/j4;LV1/S2;Ljava/lang/Object;II)V

    iput-object v8, v7, LJ/s0;->d:LD2/e;

    :cond_20
    return-void
.end method

.method public static b0(Ljava/util/concurrent/ExecutorService;)Lcom/google/common/util/concurrent/B;
    .locals 1

    instance-of v0, p0, Lcom/google/common/util/concurrent/B;

    if-eqz v0, :cond_0

    check-cast p0, Lcom/google/common/util/concurrent/B;

    goto :goto_1

    :cond_0
    instance-of v0, p0, Ljava/util/concurrent/ScheduledExecutorService;

    if-eqz v0, :cond_1

    new-instance v0, Lcom/google/common/util/concurrent/F;

    check-cast p0, Ljava/util/concurrent/ScheduledExecutorService;

    invoke-direct {v0, p0}, Lcom/google/common/util/concurrent/F;-><init>(Ljava/util/concurrent/ScheduledExecutorService;)V

    :goto_0
    move-object p0, v0

    goto :goto_1

    :cond_1
    new-instance v0, Lcom/google/common/util/concurrent/C;

    invoke-direct {v0, p0}, Lcom/google/common/util/concurrent/C;-><init>(Ljava/util/concurrent/ExecutorService;)V

    goto :goto_0

    :goto_1
    return-object p0
.end method

.method public static final c(LJ/c0;)F
    .locals 0

    invoke-interface {p0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    move-result p0

    return p0
.end method

.method public static c0(Landroid/content/Context;Landroid/net/Uri;)Ljava/nio/MappedByteBuffer;
    .locals 8

    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p0

    const/4 v0, 0x0

    :try_start_0
    const-string v1, "r"

    invoke-virtual {p0, p1, v1, v0}, Landroid/content/ContentResolver;->openFileDescriptor(Landroid/net/Uri;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor;

    move-result-object p0

    if-nez p0, :cond_1

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_0
    return-object v0

    :cond_1
    :try_start_1
    new-instance p1, Ljava/io/FileInputStream;

    invoke-virtual {p0}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    move-result-object v1

    invoke-direct {p1, v1}, Ljava/io/FileInputStream;-><init>(Ljava/io/FileDescriptor;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-virtual {p1}, Ljava/io/FileInputStream;->getChannel()Ljava/nio/channels/FileChannel;

    move-result-object v2

    invoke-virtual {v2}, Ljava/nio/channels/FileChannel;->size()J

    move-result-wide v6

    sget-object v3, Ljava/nio/channels/FileChannel$MapMode;->READ_ONLY:Ljava/nio/channels/FileChannel$MapMode;

    const-wide/16 v4, 0x0

    invoke-virtual/range {v2 .. v7}, Ljava/nio/channels/FileChannel;->map(Ljava/nio/channels/FileChannel$MapMode;JJ)Ljava/nio/MappedByteBuffer;

    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :try_start_3
    invoke-virtual {p1}, Ljava/io/FileInputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    invoke-virtual {p0}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    return-object v1

    :catchall_0
    move-exception p1

    goto :goto_1

    :catchall_1
    move-exception v1

    :try_start_5
    invoke-virtual {p1}, Ljava/io/FileInputStream;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    goto :goto_0

    :catchall_2
    move-exception p1

    :try_start_6
    invoke-virtual {v1, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_0
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :goto_1
    :try_start_7
    invoke-virtual {p0}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    goto :goto_2

    :catchall_3
    move-exception p0

    :try_start_8
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw p1
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_0

    :catch_0
    return-object v0
.end method

.method public static final d(LJ/c0;)F
    .locals 0

    invoke-interface {p0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    move-result p0

    return p0
.end method

.method public static final d0(Lb0/d;)LP0/i;
    .locals 4

    new-instance v0, LP0/i;

    iget v1, p0, Lb0/d;->a:F

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    iget v2, p0, Lb0/d;->b:F

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    iget v3, p0, Lb0/d;->c:F

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    iget p0, p0, Lb0/d;->d:F

    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    move-result p0

    invoke-direct {v0, v1, v2, v3, p0}, LP0/i;-><init>(IIII)V

    return-object v0
.end method

.method public static final e(Ljava/lang/String;Lcom/ar/music/app/data/Palette;LV/q;Ljava/lang/String;LJ/p;I)V
    .locals 7

    const-string v0, "style"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "palette"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, -0x1d5612a4

    invoke-virtual {p4, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p5, 0x6

    const/4 v1, 0x4

    if-nez v0, :cond_1

    invoke-virtual {p4, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p5

    goto :goto_1

    :cond_1
    move v0, p5

    :goto_1
    and-int/lit8 v2, p5, 0x30

    if-nez v2, :cond_3

    invoke-virtual {p4, p1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x20

    goto :goto_2

    :cond_2
    const/16 v2, 0x10

    :goto_2
    or-int/2addr v0, v2

    :cond_3
    and-int/lit16 v2, p5, 0x180

    if-nez v2, :cond_5

    invoke-virtual {p4, p2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    const/16 v2, 0x100

    goto :goto_3

    :cond_4
    const/16 v2, 0x80

    :goto_3
    or-int/2addr v0, v2

    :cond_5
    and-int/lit16 v2, v0, 0x93

    const/16 v3, 0x92

    if-ne v2, v3, :cond_7

    invoke-virtual {p4}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_6

    goto :goto_5

    :cond_6
    invoke-virtual {p4}, LJ/p;->Q()V

    :goto_4
    move-object v4, p3

    goto :goto_8

    :cond_7
    :goto_5
    invoke-virtual {p1}, Lcom/ar/music/app/data/Palette;->getKey()Ljava/lang/String;

    move-result-object p3

    const v2, 0xc41571a

    invoke-virtual {p4, v2}, LJ/p;->V(I)V

    invoke-virtual {p4, p3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result p3

    and-int/lit8 v2, v0, 0xe

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-ne v2, v1, :cond_8

    move v5, v4

    goto :goto_6

    :cond_8
    move v5, v3

    :goto_6
    or-int/2addr p3, v5

    invoke-virtual {p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    sget-object v6, LJ/l;->a:LJ/W;

    if-nez p3, :cond_9

    if-ne v5, v6, :cond_a

    :cond_9
    new-instance v5, LV1/I;

    invoke-direct {v5, p1}, LV1/I;-><init>(Lcom/ar/music/app/data/Palette;)V

    invoke-virtual {p4, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_a
    check-cast v5, LV1/I;

    invoke-virtual {p4, v3}, LJ/p;->q(Z)V

    const p3, 0xc416433

    invoke-virtual {p4, p3}, LJ/p;->V(I)V

    if-ne v2, v1, :cond_b

    goto :goto_7

    :cond_b
    move v4, v3

    :goto_7
    invoke-virtual {p4, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result p3

    or-int/2addr p3, v4

    invoke-virtual {p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez p3, :cond_c

    if-ne v1, v6, :cond_d

    :cond_c
    new-instance v1, LR2/c;

    const/4 p3, 0x2

    invoke-direct {v1, p0, v5, p3}, LR2/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p4, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_d
    check-cast v1, LD2/c;

    invoke-virtual {p4, v3}, LJ/p;->q(Z)V

    shr-int/lit8 p3, v0, 0x6

    and-int/lit8 p3, p3, 0xe

    invoke-static {p2, v1, p4, p3}, Le1/f;->a(LV/q;LD2/c;LJ/p;I)V

    const-string p3, ""

    goto :goto_4

    :goto_8
    invoke-virtual {p4}, LJ/p;->u()LJ/s0;

    move-result-object p3

    if-eqz p3, :cond_e

    new-instance p4, LV1/L;

    move-object v0, p4

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v5, p5

    invoke-direct/range {v0 .. v5}, LV1/L;-><init>(Ljava/lang/String;Lcom/ar/music/app/data/Palette;LV/q;Ljava/lang/String;I)V

    iput-object p4, p3, LJ/s0;->d:LD2/e;

    :cond_e
    return-void
.end method

.method public static final e0(Le0/d;FFFJF)V
    .locals 8

    invoke-static {p6, p4, p5}, Lc0/u;->c(FJ)J

    move-result-wide v0

    new-instance p6, Lc0/u;

    invoke-direct {p6, v0, v1}, Lc0/u;-><init>(J)V

    const/4 v0, 0x0

    invoke-static {v0, p4, p5}, Lc0/u;->c(FJ)J

    move-result-wide p4

    new-instance v0, Lc0/u;

    invoke-direct {v0, p4, p5}, Lc0/u;-><init>(J)V

    filled-new-array {p6, v0}, [Lc0/u;

    move-result-object p4

    invoke-static {p4}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p4

    invoke-static {p1, p2}, La/a;->P(FF)J

    move-result-wide p5

    const/16 v0, 0x8

    invoke-static {p4, p5, p6, p3, v0}, LI0/E;->q(Ljava/util/List;JFI)Lc0/J;

    move-result-object v2

    invoke-static {p1, p2}, La/a;->P(FF)J

    move-result-wide v4

    const/16 v7, 0x78

    const/4 v6, 0x0

    move-object v1, p0

    move v3, p3

    invoke-static/range {v1 .. v7}, Le0/d;->C(Le0/d;Lc0/N;FJFI)V

    return-void
.end method

.method public static final f(LV1/j4;LV1/S2;LV/q;LJ/p;I)V
    .locals 22

    move-object/from16 v8, p0

    move-object/from16 v9, p1

    move-object/from16 v10, p2

    move-object/from16 v15, p3

    move/from16 v14, p4

    const-string v0, "state"

    invoke-static {v0, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "vm"

    invoke-static {v0, v9}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, -0xc5027c8

    invoke-virtual {v15, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v14, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v15, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v14

    goto :goto_1

    :cond_1
    move v0, v14

    :goto_1
    and-int/lit8 v1, v14, 0x30

    if-nez v1, :cond_3

    invoke-virtual {v15, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, v14, 0x180

    if-nez v1, :cond_5

    invoke-virtual {v15, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v0, v0, 0x93

    const/16 v1, 0x92

    if-ne v0, v1, :cond_7

    invoke-virtual/range {p3 .. p3}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual/range {p3 .. p3}, LJ/p;->Q()V

    goto/16 :goto_7

    :cond_7
    :goto_4
    iget-object v0, v8, LV1/j4;->e:Ljava/util/Map;

    iget-object v1, v8, LV1/j4;->E:Ljava/lang/String;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Lcom/ar/music/app/data/Track;

    if-nez v2, :cond_9

    invoke-virtual/range {p3 .. p3}, LJ/p;->u()LJ/s0;

    move-result-object v6

    if-eqz v6, :cond_8

    new-instance v7, LV1/y;

    const/4 v5, 0x1

    move-object v0, v7

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p4

    invoke-direct/range {v0 .. v5}, LV1/y;-><init>(LV1/j4;LV1/S2;LV/q;II)V

    iput-object v7, v6, LJ/s0;->d:LD2/e;

    :cond_8
    return-void

    :cond_9
    sget-object v0, LW1/c;->c:LJ/Y0;

    invoke-virtual {v15, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, LW1/a;

    sget-object v0, LW1/c;->d:LJ/Y0;

    invoke-virtual {v15, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, LW1/b;

    iget-object v0, v8, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    invoke-virtual {v0}, Lcom/ar/music/app/data/LibrarySnapshot;->getLikedTrackIds()Ljava/util/List;

    move-result-object v0

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v3

    iget-object v0, v9, LV1/S2;->p:LT2/A;

    invoke-static {v0, v15}, LJ/d;->x(LT2/O;LJ/p;)LJ/c0;

    move-result-object v0

    iget-wide v4, v8, LV1/j4;->G:D

    const-wide/16 v11, 0x0

    cmpl-double v7, v4, v11

    if-lez v7, :cond_a

    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/X2;

    iget-wide v11, v0, LV1/X2;->a:D

    div-double v16, v11, v4

    const-wide/16 v18, 0x0

    const-wide/high16 v20, 0x3ff0000000000000L    # 1.0

    invoke-static/range {v16 .. v21}, LE1/b;->A(DDD)D

    move-result-wide v4

    double-to-float v0, v4

    :goto_5
    move v7, v0

    goto :goto_6

    :cond_a
    const/4 v0, 0x0

    goto :goto_5

    :goto_6
    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v10, v0}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v16

    const v0, -0x1119eb41

    invoke-virtual {v15, v0}, LJ/p;->V(I)V

    invoke-virtual {v15, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_b

    sget-object v0, LJ/l;->a:LJ/W;

    if-ne v4, v0, :cond_c

    :cond_b
    new-instance v4, LV1/c1;

    const/16 v0, 0x19

    invoke-direct {v4, v9, v0}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v15, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_c
    move-object/from16 v20, v4

    check-cast v20, LD2/a;

    const/4 v0, 0x0

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v17, 0x0

    const/16 v21, 0x7

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v11

    const/16 v4, 0x18

    int-to-float v12, v4

    int-to-float v0, v0

    new-instance v13, Lt/Z;

    invoke-direct {v13, v0, v0, v0, v0}, Lt/Z;-><init>(FFFF)V

    const/16 v0, 0xe

    int-to-float v5, v0

    new-instance v4, LV1/o3;

    move-object v0, v4

    move-object v8, v4

    move-object/from16 v4, p1

    move/from16 v16, v5

    move-object/from16 v5, p0

    invoke-direct/range {v0 .. v7}, LV1/o3;-><init>(LW1/a;Lcom/ar/music/app/data/Track;ZLV1/S2;LV1/j4;LW1/b;F)V

    const v0, 0x7e038887

    invoke-static {v0, v8, v15}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v0

    const/16 v19, 0x10

    const/4 v1, 0x0

    const v18, 0x30db0

    move/from16 v14, v16

    move v15, v1

    move-object/from16 v16, v0

    move-object/from16 v17, p3

    invoke-static/range {v11 .. v19}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    :goto_7
    invoke-virtual/range {p3 .. p3}, LJ/p;->u()LJ/s0;

    move-result-object v6

    if-eqz v6, :cond_d

    new-instance v7, LV1/y;

    const/4 v5, 0x2

    move-object v0, v7

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p4

    invoke-direct/range {v0 .. v5}, LV1/y;-><init>(LV1/j4;LV1/S2;LV/q;II)V

    iput-object v7, v6, LJ/s0;->d:LD2/e;

    :cond_d
    return-void
.end method

.method public static final g(Lcom/ar/music/app/data/Track;Ljava/lang/String;ZLV/q;FLJ/p;I)V
    .locals 33

    move-object/from16 v7, p0

    move-object/from16 v8, p1

    move-object/from16 v9, p3

    move/from16 v10, p4

    move-object/from16 v11, p5

    move/from16 v12, p6

    const-string v0, "transition"

    invoke-static {v0, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, 0x61ff7c62

    invoke-virtual {v11, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v12, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v11, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v12

    goto :goto_1

    :cond_1
    move v0, v12

    :goto_1
    and-int/lit8 v1, v12, 0x30

    if-nez v1, :cond_3

    invoke-virtual {v11, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, v12, 0x180

    const/16 v2, 0x100

    move/from16 v13, p2

    if-nez v1, :cond_5

    invoke-virtual {v11, v13}, LJ/p;->h(Z)Z

    move-result v1

    if-eqz v1, :cond_4

    move v1, v2

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, v12, 0xc00

    if-nez v1, :cond_7

    invoke-virtual {v11, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    const/16 v1, 0x800

    goto :goto_4

    :cond_6
    const/16 v1, 0x400

    :goto_4
    or-int/2addr v0, v1

    :cond_7
    and-int/lit16 v1, v12, 0x6000

    if-nez v1, :cond_9

    invoke-virtual {v11, v10}, LJ/p;->d(F)Z

    move-result v1

    if-eqz v1, :cond_8

    const/16 v1, 0x4000

    goto :goto_5

    :cond_8
    const/16 v1, 0x2000

    :goto_5
    or-int/2addr v0, v1

    :cond_9
    move v14, v0

    and-int/lit16 v0, v14, 0x2493

    const/16 v1, 0x2492

    if-ne v0, v1, :cond_b

    invoke-virtual/range {p5 .. p5}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_a

    goto :goto_6

    :cond_a
    invoke-virtual/range {p5 .. p5}, LJ/p;->Q()V

    move-object v5, v7

    move v7, v10

    goto/16 :goto_21

    :cond_b
    :goto_6
    const v0, -0x4cf87c11

    invoke-virtual {v11, v0}, LJ/p;->V(I)V

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    sget-object v15, LJ/l;->a:LJ/W;

    sget-object v1, LJ/W;->i:LJ/W;

    if-ne v0, v15, :cond_c

    const/4 v0, 0x0

    invoke-static {v0, v1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    invoke-virtual {v11, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_c
    move-object/from16 v16, v0

    check-cast v16, LJ/c0;

    const/4 v6, 0x0

    const v0, -0x4cf874d8

    invoke-static {v11, v6, v0}, LB/j;->f(LJ/p;ZI)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v15, :cond_d

    invoke-static {v7, v1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    invoke-virtual {v11, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_d
    move-object v1, v0

    check-cast v1, LJ/c0;

    const v0, -0x4cf86e1f

    invoke-static {v11, v6, v0}, LB/j;->f(LJ/p;ZI)Ljava/lang/Object;

    move-result-object v0

    const/high16 v5, 0x3f800000    # 1.0f

    if-ne v0, v15, :cond_e

    invoke-static {v5}, Lo/e;->a(F)Lo/d;

    move-result-object v0

    invoke-virtual {v11, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_e
    move-object v4, v0

    check-cast v4, Lo/d;

    invoke-virtual {v11, v6}, LJ/p;->q(Z)V

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v3

    const v0, -0x4cf86520

    invoke-virtual {v11, v0}, LJ/p;->V(I)V

    invoke-virtual {v11, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    and-int/lit16 v5, v14, 0x380

    const/4 v6, 0x1

    if-ne v5, v2, :cond_f

    move v2, v6

    goto :goto_7

    :cond_f
    const/4 v2, 0x0

    :goto_7
    or-int/2addr v0, v2

    invoke-virtual {v11, v4}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_11

    if-ne v2, v15, :cond_10

    goto :goto_8

    :cond_10
    move-object/from16 v18, v3

    move-object/from16 v19, v4

    const/4 v13, 0x0

    goto :goto_9

    :cond_11
    :goto_8
    new-instance v5, LV1/p3;

    const/16 v17, 0x0

    move-object v0, v5

    move-object/from16 v2, p0

    move-object/from16 v18, v3

    move-object/from16 v3, v16

    move-object/from16 v19, v4

    move/from16 v4, p2

    move-object v12, v5

    move-object/from16 v5, v19

    const/4 v13, 0x0

    move-object/from16 v6, v17

    invoke-direct/range {v0 .. v6}, LV1/p3;-><init>(LJ/c0;Lcom/ar/music/app/data/Track;LJ/c0;ZLo/d;Lu2/d;)V

    invoke-virtual {v11, v12}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v2, v12

    :goto_9
    check-cast v2, LD2/e;

    invoke-virtual {v11, v13}, LJ/p;->q(Z)V

    move-object/from16 v0, v18

    invoke-static {v2, v11, v0}, LJ/d;->g(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-virtual/range {v19 .. v19}, Lo/d;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v12

    invoke-interface/range {v16 .. v16}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Lcom/ar/music/app/data/Track;

    if-eqz v6, :cond_12

    const/high16 v0, 0x3f800000    # 1.0f

    cmpg-float v1, v12, v0

    if-gez v1, :cond_12

    const/4 v0, 0x1

    goto :goto_a

    :cond_12
    move v0, v13

    :goto_a
    invoke-static/range {p4 .. p4}, Lx/e;->a(F)Lx/d;

    move-result-object v1

    invoke-static {v9, v1}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v1

    sget-object v5, LV/b;->d:LV/i;

    invoke-static {v5, v13}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v2

    iget v3, v11, LJ/p;->P:I

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v11, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v13, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    move-object/from16 v16, v5

    iget-boolean v5, v11, LJ/p;->O:Z

    if-eqz v5, :cond_13

    invoke-virtual {v11, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_b

    :cond_13
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    :goto_b
    sget-object v5, Lu0/j;->f:Lu0/h;

    invoke-static {v5, v11, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v11, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    move-object/from16 v17, v2

    iget-boolean v2, v11, LJ/p;->O:Z

    if-nez v2, :cond_14

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v18, v5

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v2, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_15

    goto :goto_c

    :cond_14
    move-object/from16 v18, v5

    :goto_c
    invoke-static {v3, v11, v3, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_15
    sget-object v5, Lu0/j;->d:Lu0/h;

    invoke-static {v5, v11, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v1, -0x26ccc8a1

    invoke-virtual {v11, v1}, LJ/p;->V(I)V

    const-string v3, "disappear"

    const-string v2, "paper-crush"

    sget-object v1, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    const-string v9, "scatter"

    const v7, -0xa97d05d

    if-eqz v0, :cond_2b

    if-eqz v6, :cond_2b

    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->hashCode()I

    move-result v0

    if-eq v0, v7, :cond_1f

    const v7, 0x6ea27b3a

    if-eq v0, v7, :cond_18

    const v7, 0x71e9c6be

    if-eq v0, v7, :cond_16

    :goto_d
    move-object v0, v5

    move-object/from16 v26, v9

    move v7, v10

    move-object/from16 v10, v16

    move-object v9, v1

    move-object v1, v3

    move-object v3, v4

    move-object/from16 v4, v18

    move/from16 v32, v14

    move-object v14, v2

    move-object/from16 v2, v17

    move/from16 v17, v32

    goto/16 :goto_14

    :cond_16
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_17

    goto :goto_d

    :cond_17
    const v0, -0x26ccc282

    invoke-virtual {v11, v0}, LJ/p;->V(I)V

    mul-float v0, v12, v12

    const/high16 v7, 0x3f800000    # 1.0f

    sub-float v0, v7, v0

    move-object/from16 v23, v1

    const/4 v1, 0x0

    invoke-static {v0, v1, v7}, LE1/b;->B(FFF)F

    move-result v24

    shr-int/lit8 v0, v14, 0x3

    and-int/lit16 v0, v0, 0x1c00

    or-int/lit16 v7, v0, 0x6000

    sget-object v25, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    move-object v0, v6

    move-object/from16 v26, v9

    move-object/from16 v9, v23

    move v1, v12

    move-object/from16 v10, v17

    move/from16 v17, v14

    move-object v14, v2

    move/from16 v2, v24

    move-object/from16 v27, v3

    move/from16 v3, p4

    move-object/from16 v28, v4

    move-object/from16 v4, v25

    move-object/from16 v30, v5

    move-object/from16 v23, v10

    move-object/from16 v10, v16

    move-object/from16 v29, v18

    move-object/from16 v5, p5

    move-object/from16 v31, v6

    move v6, v7

    invoke-static/range {v0 .. v6}, Lm0/d;->q(Lcom/ar/music/app/data/Track;FFFLV/q;LJ/p;I)V

    const/4 v0, 0x0

    invoke-virtual {v11, v0}, LJ/p;->q(Z)V

    move/from16 v7, p4

    move-object/from16 v18, v10

    move-object/from16 v16, v14

    move-object/from16 v2, v23

    move-object/from16 v3, v28

    move-object/from16 v4, v29

    move-object/from16 v0, v30

    move-object/from16 v6, v31

    :goto_e
    const/4 v1, 0x0

    const/4 v5, 0x1

    goto/16 :goto_17

    :cond_18
    move-object/from16 v27, v3

    move-object/from16 v28, v4

    move-object/from16 v30, v5

    move-object/from16 v31, v6

    move-object/from16 v26, v9

    move-object/from16 v10, v16

    move-object/from16 v23, v17

    move-object/from16 v29, v18

    move-object v9, v1

    move/from16 v17, v14

    move-object v14, v2

    invoke-virtual {v8, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_19

    move/from16 v7, p4

    move-object/from16 v2, v23

    move-object/from16 v1, v27

    move-object/from16 v3, v28

    move-object/from16 v4, v29

    move-object/from16 v0, v30

    move-object/from16 v6, v31

    goto/16 :goto_14

    :cond_19
    const v0, -0x26ccadbe

    invoke-virtual {v11, v0}, LJ/p;->V(I)V

    const v0, -0x26cca68f

    invoke-virtual {v11, v0}, LJ/p;->V(I)V

    invoke-virtual {v11, v12}, LJ/p;->d(F)Z

    move-result v0

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_1a

    if-ne v1, v15, :cond_1b

    :cond_1a
    new-instance v1, LV1/G1;

    const/4 v0, 0x4

    invoke-direct {v1, v12, v0}, LV1/G1;-><init>(FI)V

    invoke-virtual {v11, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1b
    check-cast v1, LD2/c;

    const/4 v0, 0x0

    invoke-virtual {v11, v0}, LJ/p;->q(Z)V

    invoke-static {v9, v1}, Landroidx/compose/ui/graphics/a;->a(LV/q;LD2/c;)LV/q;

    move-result-object v1

    invoke-static {v10, v0}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v2

    iget v0, v11, LJ/p;->P:I

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v3

    invoke-static {v11, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    iget-boolean v4, v11, LJ/p;->O:Z

    if-eqz v4, :cond_1c

    invoke-virtual {v11, v13}, LJ/p;->m(LD2/a;)V

    :goto_f
    move-object/from16 v4, v29

    goto :goto_10

    :cond_1c
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    goto :goto_f

    :goto_10
    invoke-static {v4, v11, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v2, v23

    invoke-static {v2, v11, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v11, LJ/p;->O:Z

    if-nez v3, :cond_1d

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1e

    :cond_1d
    move-object/from16 v3, v28

    goto :goto_12

    :cond_1e
    move-object/from16 v3, v28

    :goto_11
    move-object/from16 v0, v30

    goto :goto_13

    :goto_12
    invoke-static {v0, v11, v0, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_11

    :goto_13
    invoke-static {v0, v11, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    shr-int/lit8 v1, v17, 0x6

    and-int/lit16 v1, v1, 0x380

    or-int/lit8 v1, v1, 0x30

    move/from16 v7, p4

    move-object/from16 v6, v31

    invoke-static {v6, v9, v7, v11, v1}, Lm0/d;->r(Lcom/ar/music/app/data/Track;LV/q;FLJ/p;I)V

    const/4 v5, 0x1

    invoke-virtual {v11, v5}, LJ/p;->q(Z)V

    const/4 v1, 0x0

    invoke-virtual {v11, v1}, LJ/p;->q(Z)V

    move-object/from16 v18, v10

    move-object/from16 v16, v14

    const/4 v1, 0x0

    goto/16 :goto_17

    :cond_1f
    move-object v0, v5

    move-object/from16 v26, v9

    move v7, v10

    move-object/from16 v10, v16

    const/4 v5, 0x1

    move-object v9, v1

    move-object v1, v3

    move-object v3, v4

    move-object/from16 v4, v18

    move/from16 v32, v14

    move-object v14, v2

    move-object/from16 v2, v17

    move/from16 v17, v32

    invoke-virtual {v8, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v16

    if-nez v16, :cond_25

    :goto_14
    const v5, -0x26cc4328

    invoke-virtual {v11, v5}, LJ/p;->V(I)V

    const v5, -0x26cc3bf9

    invoke-virtual {v11, v5}, LJ/p;->V(I)V

    invoke-virtual {v11, v12}, LJ/p;->d(F)Z

    move-result v5

    move-object/from16 v27, v1

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v5, :cond_20

    if-ne v1, v15, :cond_21

    :cond_20
    new-instance v1, LV1/G1;

    const/4 v5, 0x6

    invoke-direct {v1, v12, v5}, LV1/G1;-><init>(FI)V

    invoke-virtual {v11, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_21
    check-cast v1, LD2/c;

    const/4 v5, 0x0

    invoke-virtual {v11, v5}, LJ/p;->q(Z)V

    invoke-static {v9, v1}, Landroidx/compose/ui/graphics/a;->a(LV/q;LD2/c;)LV/q;

    move-result-object v1

    move-object/from16 v16, v14

    invoke-static {v10, v5}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v14

    iget v5, v11, LJ/p;->P:I

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v8

    invoke-static {v11, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    move-object/from16 v18, v10

    iget-boolean v10, v11, LJ/p;->O:Z

    if-eqz v10, :cond_22

    invoke-virtual {v11, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_15

    :cond_22
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    :goto_15
    invoke-static {v4, v11, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v11, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v8, v11, LJ/p;->O:Z

    if-nez v8, :cond_23

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v8, v10}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_24

    :cond_23
    invoke-static {v5, v11, v5, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_24
    invoke-static {v0, v11, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    shr-int/lit8 v1, v17, 0x6

    and-int/lit16 v1, v1, 0x380

    or-int/lit8 v1, v1, 0x30

    invoke-static {v6, v9, v7, v11, v1}, Lm0/d;->r(Lcom/ar/music/app/data/Track;LV/q;FLJ/p;I)V

    const/4 v1, 0x1

    invoke-virtual {v11, v1}, LJ/p;->q(Z)V

    const/4 v1, 0x0

    invoke-virtual {v11, v1}, LJ/p;->q(Z)V

    goto/16 :goto_e

    :cond_25
    move-object/from16 v27, v1

    move-object/from16 v18, v10

    move-object/from16 v16, v14

    const v1, -0x26cc6eb9

    invoke-virtual {v11, v1}, LJ/p;->V(I)V

    const v1, -0x26cc678a

    invoke-virtual {v11, v1}, LJ/p;->V(I)V

    invoke-virtual {v11, v12}, LJ/p;->d(F)Z

    move-result v1

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v1, :cond_26

    if-ne v5, v15, :cond_27

    :cond_26
    new-instance v5, LV1/G1;

    const/4 v1, 0x5

    invoke-direct {v5, v12, v1}, LV1/G1;-><init>(FI)V

    invoke-virtual {v11, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_27
    check-cast v5, LD2/c;

    const/4 v1, 0x0

    invoke-virtual {v11, v1}, LJ/p;->q(Z)V

    invoke-static {v9, v5}, Landroidx/compose/ui/graphics/a;->a(LV/q;LD2/c;)LV/q;

    move-result-object v5

    move-object/from16 v8, v18

    invoke-static {v8, v1}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v10

    iget v1, v11, LJ/p;->P:I

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v14

    invoke-static {v11, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    move-object/from16 v18, v8

    iget-boolean v8, v11, LJ/p;->O:Z

    if-eqz v8, :cond_28

    invoke-virtual {v11, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_16

    :cond_28
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    :goto_16
    invoke-static {v4, v11, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v11, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v8, v11, LJ/p;->O:Z

    if-nez v8, :cond_29

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v8, v10}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_2a

    :cond_29
    invoke-static {v1, v11, v1, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_2a
    invoke-static {v0, v11, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    shr-int/lit8 v1, v17, 0x6

    and-int/lit16 v1, v1, 0x380

    or-int/lit8 v1, v1, 0x30

    invoke-static {v6, v9, v7, v11, v1}, Lm0/d;->r(Lcom/ar/music/app/data/Track;LV/q;FLJ/p;I)V

    const/4 v5, 0x1

    invoke-virtual {v11, v5}, LJ/p;->q(Z)V

    const/4 v1, 0x0

    invoke-virtual {v11, v1}, LJ/p;->q(Z)V

    goto :goto_17

    :cond_2b
    move-object/from16 v27, v3

    move-object v3, v4

    move-object v0, v5

    move-object/from16 v26, v9

    move v7, v10

    move-object/from16 v4, v18

    const/4 v5, 0x1

    move-object v9, v1

    move-object/from16 v18, v16

    const/4 v1, 0x0

    move-object/from16 v16, v2

    move-object/from16 v2, v17

    move/from16 v17, v14

    :goto_17
    invoke-virtual {v11, v1}, LJ/p;->q(Z)V

    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->hashCode()I

    move-result v1

    const v8, -0xa97d05d

    if-eq v1, v8, :cond_36

    const v8, 0x6ea27b3a

    if-eq v1, v8, :cond_2f

    const v8, 0x71e9c6be

    if-eq v1, v8, :cond_2c

    move-object/from16 v5, p0

    move-object/from16 v8, p1

    :goto_18
    move-object v1, v6

    :goto_19
    move-object/from16 v10, v18

    goto/16 :goto_1c

    :cond_2c
    move-object/from16 v8, p1

    move-object/from16 v1, v26

    invoke-virtual {v8, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2d

    move-object/from16 v5, p0

    goto :goto_18

    :cond_2d
    const v0, -0x26cc0b6e

    invoke-virtual {v11, v0}, LJ/p;->V(I)V

    const/high16 v0, 0x3f800000    # 1.0f

    sub-float v1, v0, v12

    if-eqz v6, :cond_2e

    const/4 v2, 0x0

    invoke-static {v12, v2, v0}, LE1/b;->B(FFF)F

    move-result v3

    move v2, v3

    goto :goto_1a

    :cond_2e
    const/high16 v2, 0x3f800000    # 1.0f

    :goto_1a
    and-int/lit8 v0, v17, 0xe

    or-int/lit16 v0, v0, 0x6000

    shr-int/lit8 v3, v17, 0x3

    and-int/lit16 v3, v3, 0x1c00

    or-int v10, v0, v3

    sget-object v4, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    move-object/from16 v0, p0

    move/from16 v3, p4

    move v14, v5

    move-object/from16 v5, p5

    move-object v13, v6

    move v6, v10

    invoke-static/range {v0 .. v6}, Lm0/d;->q(Lcom/ar/music/app/data/Track;FFFLV/q;LJ/p;I)V

    const/4 v0, 0x0

    invoke-virtual {v11, v0}, LJ/p;->q(Z)V

    move-object/from16 v5, p0

    move-object v1, v13

    goto/16 :goto_1f

    :cond_2f
    move-object/from16 v8, p1

    move v14, v5

    move-object v1, v6

    move-object/from16 v5, v16

    invoke-virtual {v8, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_30

    move-object/from16 v5, p0

    goto :goto_19

    :cond_30
    const v5, -0x26cbe92e

    invoke-virtual {v11, v5}, LJ/p;->V(I)V

    const v5, -0x26cbe278

    invoke-virtual {v11, v5}, LJ/p;->V(I)V

    invoke-virtual {v11, v12}, LJ/p;->d(F)Z

    move-result v5

    invoke-virtual {v11, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v5, v6

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_31

    if-ne v6, v15, :cond_32

    :cond_31
    new-instance v6, LV1/c3;

    invoke-direct {v6, v12, v1}, LV1/c3;-><init>(FLcom/ar/music/app/data/Track;)V

    invoke-virtual {v11, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_32
    check-cast v6, LD2/c;

    const/4 v5, 0x0

    invoke-virtual {v11, v5}, LJ/p;->q(Z)V

    invoke-static {v9, v6}, Landroidx/compose/ui/graphics/a;->a(LV/q;LD2/c;)LV/q;

    move-result-object v6

    move-object/from16 v10, v18

    invoke-static {v10, v5}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v10

    iget v5, v11, LJ/p;->P:I

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v15

    invoke-static {v11, v6}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    iget-boolean v14, v11, LJ/p;->O:Z

    if-eqz v14, :cond_33

    invoke-virtual {v11, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_1b

    :cond_33
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    :goto_1b
    invoke-static {v4, v11, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v11, v15}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v11, LJ/p;->O:Z

    if-nez v2, :cond_34

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v2, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_35

    :cond_34
    invoke-static {v5, v11, v5, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_35
    invoke-static {v0, v11, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    and-int/lit8 v0, v17, 0xe

    or-int/lit8 v0, v0, 0x30

    shr-int/lit8 v2, v17, 0x6

    and-int/lit16 v2, v2, 0x380

    or-int/2addr v0, v2

    move-object/from16 v5, p0

    invoke-static {v5, v9, v7, v11, v0}, Lm0/d;->r(Lcom/ar/music/app/data/Track;LV/q;FLJ/p;I)V

    const/4 v0, 0x1

    invoke-virtual {v11, v0}, LJ/p;->q(Z)V

    const/4 v0, 0x0

    invoke-virtual {v11, v0}, LJ/p;->q(Z)V

    goto/16 :goto_1f

    :cond_36
    move-object/from16 v5, p0

    move-object/from16 v8, p1

    move-object v1, v6

    move-object/from16 v10, v18

    move-object/from16 v6, v27

    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_3c

    :goto_1c
    const v6, -0x26cb80b3

    invoke-virtual {v11, v6}, LJ/p;->V(I)V

    const v6, 0x3f0ccccd    # 0.55f

    mul-float/2addr v6, v12

    const v14, 0x3ee66666    # 0.45f

    add-float/2addr v6, v14

    mul-float/2addr v6, v7

    invoke-static {v6}, Lx/e;->a(F)Lx/d;

    move-result-object v6

    invoke-static {v9, v6}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v6

    const v14, -0x26cb6a5e

    invoke-virtual {v11, v14}, LJ/p;->V(I)V

    invoke-virtual {v11, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v14

    invoke-virtual {v11, v12}, LJ/p;->d(F)Z

    move-result v16

    or-int v14, v14, v16

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v14, :cond_37

    if-ne v8, v15, :cond_38

    :cond_37
    new-instance v8, LV1/c3;

    const/4 v14, 0x2

    invoke-direct {v8, v1, v12, v14}, LV1/c3;-><init>(Lcom/ar/music/app/data/Track;FI)V

    invoke-virtual {v11, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_38
    check-cast v8, LD2/c;

    const/4 v14, 0x0

    invoke-virtual {v11, v14}, LJ/p;->q(Z)V

    invoke-static {v6, v8}, Landroidx/compose/ui/graphics/a;->a(LV/q;LD2/c;)LV/q;

    move-result-object v6

    invoke-static {v10, v14}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v8

    iget v10, v11, LJ/p;->P:I

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v14

    invoke-static {v11, v6}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    iget-boolean v15, v11, LJ/p;->O:Z

    if-eqz v15, :cond_39

    invoke-virtual {v11, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_1d

    :cond_39
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    :goto_1d
    invoke-static {v4, v11, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v11, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v11, LJ/p;->O:Z

    if-nez v2, :cond_3a

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v2, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3b

    :cond_3a
    invoke-static {v10, v11, v10, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_3b
    invoke-static {v0, v11, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    and-int/lit8 v0, v17, 0xe

    or-int/lit8 v0, v0, 0x30

    shr-int/lit8 v2, v17, 0x6

    and-int/lit16 v2, v2, 0x380

    or-int/2addr v0, v2

    invoke-static {v5, v9, v7, v11, v0}, Lm0/d;->r(Lcom/ar/music/app/data/Track;LV/q;FLJ/p;I)V

    const/4 v0, 0x1

    invoke-virtual {v11, v0}, LJ/p;->q(Z)V

    const/4 v0, 0x0

    invoke-virtual {v11, v0}, LJ/p;->q(Z)V

    goto/16 :goto_1f

    :cond_3c
    const v6, -0x26cbac97

    invoke-virtual {v11, v6}, LJ/p;->V(I)V

    const v6, -0x26cba5e1

    invoke-virtual {v11, v6}, LJ/p;->V(I)V

    invoke-virtual {v11, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {v11, v12}, LJ/p;->d(F)Z

    move-result v8

    or-int/2addr v6, v8

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v6, :cond_3d

    if-ne v8, v15, :cond_3e

    :cond_3d
    new-instance v8, LV1/c3;

    const/4 v6, 0x1

    invoke-direct {v8, v1, v12, v6}, LV1/c3;-><init>(Lcom/ar/music/app/data/Track;FI)V

    invoke-virtual {v11, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3e
    check-cast v8, LD2/c;

    const/4 v6, 0x0

    invoke-virtual {v11, v6}, LJ/p;->q(Z)V

    invoke-static {v9, v8}, Landroidx/compose/ui/graphics/a;->a(LV/q;LD2/c;)LV/q;

    move-result-object v8

    invoke-static {v10, v6}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v10

    iget v6, v11, LJ/p;->P:I

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v14

    invoke-static {v11, v8}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v8

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    iget-boolean v15, v11, LJ/p;->O:Z

    if-eqz v15, :cond_3f

    invoke-virtual {v11, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_1e

    :cond_3f
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    :goto_1e
    invoke-static {v4, v11, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v11, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v11, LJ/p;->O:Z

    if-nez v2, :cond_40

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v2, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_41

    :cond_40
    invoke-static {v6, v11, v6, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_41
    invoke-static {v0, v11, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    and-int/lit8 v0, v17, 0xe

    or-int/lit8 v0, v0, 0x30

    shr-int/lit8 v2, v17, 0x6

    and-int/lit16 v2, v2, 0x380

    or-int/2addr v0, v2

    invoke-static {v5, v9, v7, v11, v0}, Lm0/d;->r(Lcom/ar/music/app/data/Track;LV/q;FLJ/p;I)V

    const/4 v0, 0x1

    invoke-virtual {v11, v0}, LJ/p;->q(Z)V

    const/4 v0, 0x0

    invoke-virtual {v11, v0}, LJ/p;->q(Z)V

    :goto_1f
    const v0, -0x26cb36f2

    invoke-virtual {v11, v0}, LJ/p;->V(I)V

    if-eqz v1, :cond_42

    const/high16 v0, 0x3f800000    # 1.0f

    cmpg-float v0, v12, v0

    if-gez v0, :cond_42

    sget-wide v0, Lc0/u;->g:J

    new-instance v2, Lc0/u;

    invoke-direct {v2, v0, v1}, Lc0/u;-><init>(J)V

    sget-wide v3, Lc0/u;->d:J

    float-to-double v13, v12

    const-wide v15, 0x400921fb54442d18L    # Math.PI

    mul-double/2addr v13, v15

    invoke-static {v13, v14}, Ljava/lang/Math;->sin(D)D

    move-result-wide v13

    double-to-float v6, v13

    const v8, 0x3e8f5c29    # 0.28f

    mul-float/2addr v6, v8

    invoke-static {v6, v3, v4}, Lc0/u;->c(FJ)J

    move-result-wide v3

    new-instance v6, Lc0/u;

    invoke-direct {v6, v3, v4}, Lc0/u;-><init>(J)V

    new-instance v3, Lc0/u;

    invoke-direct {v3, v0, v1}, Lc0/u;-><init>(J)V

    filled-new-array {v2, v6, v3}, [Lc0/u;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v21

    const/high16 v0, 0x44af0000    # 1400.0f

    mul-float/2addr v12, v0

    const/high16 v0, -0x3cb80000    # -200.0f

    add-float/2addr v0, v12

    const/4 v1, 0x0

    invoke-static {v0, v1}, La/a;->P(FF)J

    move-result-wide v23

    const/high16 v0, 0x43480000    # 200.0f

    add-float/2addr v12, v0

    const/high16 v0, 0x44610000    # 900.0f

    invoke-static {v12, v0}, La/a;->P(FF)J

    move-result-wide v25

    new-instance v0, Lc0/C;

    const/16 v22, 0x0

    const/16 v27, 0x0

    move-object/from16 v20, v0

    invoke-direct/range {v20 .. v27}, Lc0/C;-><init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V

    invoke-static {v9, v0}, Landroidx/compose/foundation/a;->a(LV/q;Lc0/N;)LV/q;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v11, v1}, Lt/n;->a(LV/q;LJ/p;I)V

    goto :goto_20

    :cond_42
    const/4 v1, 0x0

    :goto_20
    invoke-virtual {v11, v1}, LJ/p;->q(Z)V

    const/4 v0, 0x1

    invoke-virtual {v11, v0}, LJ/p;->q(Z)V

    :goto_21
    invoke-virtual/range {p5 .. p5}, LJ/p;->u()LJ/s0;

    move-result-object v8

    if-eqz v8, :cond_43

    new-instance v9, LV1/d3;

    move-object v0, v9

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v3, p2

    move-object/from16 v4, p3

    move/from16 v5, p4

    move/from16 v6, p6

    invoke-direct/range {v0 .. v6}, LV1/d3;-><init>(Lcom/ar/music/app/data/Track;Ljava/lang/String;ZLV/q;FI)V

    iput-object v9, v8, LJ/s0;->d:LD2/e;

    :cond_43
    return-void
.end method

.method public static final h(Lcom/ar/music/app/data/Track;LV1/j4;LV1/S2;LJ/p;I)V
    .locals 21

    move-object/from16 v11, p1

    move-object/from16 v12, p3

    move/from16 v13, p4

    const v0, 0x3603e60f

    invoke-virtual {v12, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v13, 0x6

    move-object/from16 v14, p0

    if-nez v0, :cond_1

    invoke-virtual {v12, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v13

    goto :goto_1

    :cond_1
    move v0, v13

    :goto_1
    and-int/lit8 v1, v13, 0x30

    const/16 v2, 0x10

    if-nez v1, :cond_3

    invoke-virtual {v12, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    move v1, v2

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, v13, 0x180

    move-object/from16 v15, p2

    if-nez v1, :cond_5

    invoke-virtual {v12, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v0, v0, 0x93

    const/16 v1, 0x92

    if-ne v0, v1, :cond_7

    invoke-virtual/range {p3 .. p3}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual/range {p3 .. p3}, LJ/p;->Q()V

    goto/16 :goto_9

    :cond_7
    :goto_4
    sget-object v0, LW1/c;->c:LJ/Y0;

    invoke-virtual {v12, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, LW1/a;

    sget-object v0, LW1/c;->d:LJ/Y0;

    invoke-virtual {v12, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v5, v0

    check-cast v5, LW1/b;

    iget-object v7, v11, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    iget-object v0, v11, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    invoke-virtual {v0}, Lcom/ar/music/app/data/LibrarySnapshot;->getLikedTrackIds()Ljava/util/List;

    move-result-object v0

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v6

    const/4 v0, 0x0

    iget-object v1, v11, LV1/j4;->g:Ljava/util/List;

    if-eqz v1, :cond_9

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_9

    :cond_8
    :goto_5
    move v8, v0

    goto :goto_6

    :cond_9
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_8

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ar/music/app/data/DownloadRecord;

    invoke-virtual {v4}, Lcom/ar/music/app/data/DownloadRecord;->getTrackId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v8

    invoke-static {v4, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_a

    const/4 v0, 0x1

    goto :goto_5

    :goto_6
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    iget-object v1, v11, LV1/j4;->j:Ljava/util/Set;

    invoke-interface {v1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    iget-object v1, v11, LV1/j4;->k:Ljava/util/Map;

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Float;

    if-eqz v0, :cond_b

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    goto :goto_7

    :cond_b
    const/4 v0, 0x0

    :goto_7
    const/16 v1, 0x64

    int-to-float v1, v1

    mul-float/2addr v0, v1

    float-to-int v10, v0

    sget-object v0, LV/n;->a:LV/n;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v16

    const/16 v0, 0x22

    int-to-float v4, v0

    invoke-static/range {p3 .. p3}, LV1/C0;->w(LJ/p;)Z

    move-result v0

    if-eqz v0, :cond_c

    int-to-float v0, v2

    goto :goto_8

    :cond_c
    const/16 v0, 0x16

    int-to-float v0, v0

    :goto_8
    new-instance v1, Lt/Z;

    invoke-direct {v1, v0, v0, v0, v0}, Lt/Z;-><init>(FFFF)V

    int-to-float v2, v2

    new-instance v0, LV1/q3;

    move-object/from16 v17, v0

    move-object/from16 v18, v1

    move-object/from16 v1, p1

    move/from16 v19, v2

    move-object v2, v3

    move-object/from16 v3, p2

    move/from16 v20, v4

    move-object/from16 v4, p0

    invoke-direct/range {v0 .. v10}, LV1/q3;-><init>(LV1/j4;LW1/a;LV1/S2;Lcom/ar/music/app/data/Track;LW1/b;ZLcom/ar/music/app/data/Settings;ZZI)V

    const v0, 0x422bb020

    move-object/from16 v1, v17

    invoke-static {v0, v1, v12}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v5

    const/16 v8, 0x10

    const/4 v4, 0x0

    const v7, 0x30c36

    move-object/from16 v0, v16

    move/from16 v1, v20

    move-object/from16 v2, v18

    move/from16 v3, v19

    move-object/from16 v6, p3

    invoke-static/range {v0 .. v8}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    :goto_9
    invoke-virtual/range {p3 .. p3}, LJ/p;->u()LJ/s0;

    move-result-object v6

    if-eqz v6, :cond_d

    new-instance v7, LV1/V0;

    const/4 v5, 0x1

    move-object v0, v7

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p4

    invoke-direct/range {v0 .. v5}, LV1/V0;-><init>(Lcom/ar/music/app/data/Track;LV1/j4;LV1/S2;II)V

    iput-object v7, v6, LJ/s0;->d:LD2/e;

    :cond_d
    return-void
.end method

.method public static final i(Lcom/ar/music/app/data/Track;LV1/j4;LV1/S2;LJ/p;I)V
    .locals 56

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v0, p3

    move/from16 v1, p4

    const v4, -0x1e84fb4e

    invoke-virtual {v0, v4}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v4, v1, 0x30

    if-nez v4, :cond_1

    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    const/16 v4, 0x20

    goto :goto_0

    :cond_0
    const/16 v4, 0x10

    :goto_0
    or-int/2addr v4, v1

    goto :goto_1

    :cond_1
    move v4, v1

    :goto_1
    and-int/lit16 v5, v1, 0x180

    if-nez v5, :cond_3

    invoke-virtual {v0, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x100

    goto :goto_2

    :cond_2
    const/16 v5, 0x80

    :goto_2
    or-int/2addr v4, v5

    :cond_3
    and-int/lit16 v4, v4, 0x91

    const/16 v5, 0x90

    if-ne v4, v5, :cond_5

    invoke-virtual/range {p3 .. p3}, LJ/p;->C()Z

    move-result v4

    if-nez v4, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual/range {p3 .. p3}, LJ/p;->Q()V

    goto/16 :goto_f

    :cond_5
    :goto_3
    sget-object v4, LW1/c;->c:LJ/Y0;

    invoke-virtual {v0, v4}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v4

    move-object v15, v4

    check-cast v15, LW1/a;

    sget-object v4, LW1/c;->d:LJ/Y0;

    invoke-virtual {v0, v4}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v4

    move-object v14, v4

    check-cast v14, LW1/b;

    sget-object v13, LV/n;->a:LV/n;

    const/high16 v12, 0x3f800000    # 1.0f

    invoke-static {v13, v12}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v4

    sget-object v11, LV/b;->n:LV/h;

    sget-object v5, Lt/i;->a:Lt/g0;

    const/16 v6, 0x30

    invoke-static {v5, v11, v0, v6}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v5

    iget v6, v0, LJ/p;->P:I

    invoke-virtual/range {p3 .. p3}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v0, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    sget-object v8, Lu0/k;->c:Lu0/j;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v10, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    iget-boolean v8, v0, LJ/p;->O:Z

    if-eqz v8, :cond_6

    invoke-virtual {v0, v10}, LJ/p;->m(LD2/a;)V

    goto :goto_4

    :cond_6
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_4
    sget-object v9, Lu0/j;->f:Lu0/h;

    invoke-static {v9, v0, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v8, Lu0/j;->e:Lu0/h;

    invoke-static {v8, v0, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v7, Lu0/j;->g:Lu0/h;

    iget-boolean v5, v0, LJ/p;->O:Z

    if-nez v5, :cond_7

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v5, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_8

    :cond_7
    invoke-static {v6, v0, v6, v7}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_8
    sget-object v12, Lu0/j;->d:Lu0/h;

    invoke-static {v12, v0, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lp3/l;->F()Li0/f;

    move-result-object v4

    const/16 v5, 0x2a

    int-to-float v6, v5

    const/16 v5, 0x18

    int-to-float v5, v5

    const v1, 0x1eba3435

    invoke-virtual {v0, v1}, LJ/p;->V(I)V

    invoke-virtual {v0, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    move/from16 v17, v5

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    move-object/from16 v18, v15

    sget-object v15, LJ/l;->a:LJ/W;

    if-nez v1, :cond_9

    if-ne v5, v15, :cond_a

    :cond_9
    new-instance v5, LV1/c1;

    const/16 v1, 0x1a

    invoke-direct {v5, v3, v1}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v0, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_a
    check-cast v5, LD2/a;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-string v22, "Minimize player"

    const/16 v23, 0x0

    const/16 v24, 0x0

    const v25, 0xd80c00

    const/16 v26, 0x334

    move/from16 v29, v6

    move-object/from16 v6, v21

    move-object/from16 v30, v7

    move-object/from16 v7, v22

    move-object/from16 v31, v8

    move/from16 v8, v23

    move-object/from16 v32, v9

    move/from16 v9, v24

    move-object/from16 v33, v10

    move/from16 v10, v29

    move-object/from16 v34, v11

    move/from16 v11, v17

    move-object/from16 v35, v12

    const/high16 v17, 0x3f800000    # 1.0f

    move-object/from16 v12, v19

    move-object v1, v13

    move/from16 v13, v20

    move-object/from16 v36, v14

    move-object/from16 v14, p3

    move-object/from16 v38, v15

    move-object/from16 v37, v18

    move/from16 v15, v25

    move/from16 v16, v26

    invoke-static/range {v4 .. v16}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    const/16 v4, 0xc

    int-to-float v4, v4

    invoke-static {v1, v4}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v4

    invoke-static {v0, v4}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static/range {v17 .. v17}, Lt/f0;->c(F)LV/q;

    move-result-object v4

    sget-object v5, Lt/i;->c:Lt/c;

    sget-object v6, LV/b;->p:LV/g;

    const/4 v7, 0x0

    invoke-static {v5, v6, v0, v7}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v5

    iget v6, v0, LJ/p;->P:I

    invoke-virtual/range {p3 .. p3}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v0, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    iget-boolean v8, v0, LJ/p;->O:Z

    if-eqz v8, :cond_b

    move-object/from16 v10, v33

    invoke-virtual {v0, v10}, LJ/p;->m(LD2/a;)V

    :goto_5
    move-object/from16 v11, v32

    goto :goto_6

    :cond_b
    move-object/from16 v10, v33

    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    goto :goto_5

    :goto_6
    invoke-static {v11, v0, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v12, v31

    invoke-static {v12, v0, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v5, v0, LJ/p;->O:Z

    if-nez v5, :cond_c

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v5, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_d

    :cond_c
    move-object/from16 v13, v30

    goto :goto_8

    :cond_d
    move-object/from16 v13, v30

    :goto_7
    move-object/from16 v14, v35

    goto :goto_9

    :goto_8
    invoke-static {v6, v0, v6, v13}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_7

    :goto_9
    invoke-static {v14, v0, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v5, 0x0

    const/4 v6, 0x0

    const-string v4, "Now playing"

    const/4 v8, 0x6

    const/4 v9, 0x6

    move-object/from16 v7, p3

    invoke-static/range {v4 .. v9}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/4 v4, 0x2

    int-to-float v9, v4

    invoke-static {v1, v9}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v4

    invoke-static {v0, v4}, Lt/b;->b(LJ/p;LV/q;)V

    const/4 v4, 0x6

    int-to-float v4, v4

    invoke-static {v4}, Lt/i;->h(F)Lt/f;

    move-result-object v4

    const/16 v5, 0x36

    move-object/from16 v6, v34

    invoke-static {v4, v6, v0, v5}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v4

    iget v5, v0, LJ/p;->P:I

    invoke-virtual/range {p3 .. p3}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v0, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v7

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    iget-boolean v8, v0, LJ/p;->O:Z

    if-eqz v8, :cond_e

    invoke-virtual {v0, v10}, LJ/p;->m(LD2/a;)V

    goto :goto_a

    :cond_e
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_a
    invoke-static {v11, v0, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v12, v0, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v4, v0, LJ/p;->O:Z

    if-nez v4, :cond_f

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v4, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_10

    :cond_f
    invoke-static {v5, v0, v5, v13}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_10
    invoke-static {v14, v0, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v4, v2, LV1/j4;->F:Z

    if-eqz v4, :cond_11

    const v4, -0x5873476d

    invoke-virtual {v0, v4}, LJ/p;->V(I)V

    const/16 v4, 0xb

    int-to-float v10, v4

    const-wide/16 v6, 0x0

    const/4 v8, 0x4

    const/4 v4, 0x1

    const/4 v5, 0x0

    const v12, 0x36c06

    const/4 v13, 0x6

    move-object/from16 v11, p3

    invoke-static/range {v4 .. v13}, LV1/C0;->g(ZLV/q;JIFFLJ/p;II)V

    const/4 v4, 0x0

    invoke-virtual {v0, v4}, LJ/p;->q(Z)V

    move-object/from16 v4, v36

    move-object/from16 v15, v37

    goto :goto_b

    :cond_11
    const v4, -0x58717d54

    invoke-virtual {v0, v4}, LJ/p;->V(I)V

    invoke-static {}, Lp3/d;->G()Li0/f;

    move-result-object v4

    move-object/from16 v15, v37

    iget-wide v7, v15, LW1/a;->d:J

    const/16 v5, 0xd

    int-to-float v5, v5

    invoke-static {v1, v5}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v6

    const/16 v10, 0x1b0

    const/4 v5, 0x0

    move-object/from16 v9, p3

    invoke-static/range {v4 .. v10}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    const/4 v4, 0x0

    invoke-virtual {v0, v4}, LJ/p;->q(Z)V

    move-object/from16 v4, v36

    :goto_b
    iget-object v4, v4, LW1/b;->e:LD0/J;

    const-wide/high16 v5, 0x4025000000000000L    # 10.5

    invoke-static {v5, v6}, Lp3/l;->L(D)J

    move-result-wide v42

    const-wide/high16 v5, 0x3fe0000000000000L    # 0.5

    invoke-static {v5, v6}, Lp3/l;->L(D)J

    move-result-wide v47

    const/16 v51, 0x0

    const/16 v52, 0x0

    const-wide/16 v40, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const-wide/16 v49, 0x0

    const v53, 0xffff7d

    move-object/from16 v39, v4

    invoke-static/range {v39 .. v53}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v24

    iget-wide v6, v15, LW1/a;->c:J

    const/16 v23, 0x0

    const/16 v26, 0x6

    const-string v4, "AR Stream"

    const/4 v5, 0x0

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const/16 v16, 0x0

    move-object/from16 v54, v15

    move-object/from16 v15, v16

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x1

    const/16 v22, 0x0

    const/16 v27, 0xc00

    const v28, 0xdffa

    move-object/from16 v25, p3

    invoke-static/range {v4 .. v28}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v15, 0x1

    invoke-virtual {v0, v15}, LJ/p;->q(Z)V

    invoke-virtual {v0, v15}, LJ/p;->q(Z)V

    invoke-static {}, Lp3/d;->D()Li0/f;

    move-result-object v4

    const/16 v5, 0x13

    int-to-float v11, v5

    const v5, 0x1eba9cd4

    invoke-virtual {v0, v5}, LJ/p;->V(I)V

    invoke-virtual {v0, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v14, v38

    if-nez v5, :cond_12

    if-ne v6, v14, :cond_13

    :cond_12
    new-instance v6, LV1/c1;

    const/16 v5, 0x1b

    invoke-direct {v6, v3, v5}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v0, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_13
    move-object v5, v6

    check-cast v5, LD2/a;

    const/4 v6, 0x0

    invoke-virtual {v0, v6}, LJ/p;->q(Z)V

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v6, 0x0

    const-string v7, "Open full-screen lyrics"

    const/4 v8, 0x0

    const/4 v9, 0x0

    const v16, 0xd80c00

    const/16 v17, 0x334

    move/from16 v10, v29

    move-object/from16 v55, v14

    move-object/from16 v14, p3

    move/from16 v15, v16

    move/from16 v16, v17

    invoke-static/range {v4 .. v16}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    const/16 v4, 0x8

    int-to-float v4, v4

    invoke-static {v1, v4}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v0, v1}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static {}, Lm0/d;->T()Li0/f;

    move-result-object v4

    const/16 v1, 0x14

    int-to-float v11, v1

    iget-boolean v8, v2, LV1/j4;->p:Z

    move-object/from16 v1, v54

    if-eqz v8, :cond_14

    iget-wide v5, v1, LW1/a;->h:J

    goto :goto_c

    :cond_14
    iget-wide v5, v1, LW1/a;->b:J

    :goto_c
    if-eqz v8, :cond_15

    const-string v1, "Hide queue"

    :goto_d
    move-object v7, v1

    goto :goto_e

    :cond_15
    const-string v1, "Show queue"

    goto :goto_d

    :goto_e
    const v1, 0x1ebab9a6

    invoke-virtual {v0, v1}, LJ/p;->V(I)V

    invoke-virtual {v0, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v9

    or-int/2addr v1, v9

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    if-nez v1, :cond_16

    move-object/from16 v1, v55

    if-ne v9, v1, :cond_17

    :cond_16
    new-instance v9, LV1/Y0;

    const/4 v1, 0x5

    invoke-direct {v9, v3, v2, v1}, LV1/Y0;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v9}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_17
    move-object v1, v9

    check-cast v1, LD2/a;

    const/4 v9, 0x0

    invoke-virtual {v0, v9}, LJ/p;->q(Z)V

    new-instance v12, Lc0/u;

    invoke-direct {v12, v5, v6}, Lc0/u;-><init>(J)V

    const/4 v9, 0x0

    const/4 v13, 0x0

    const/4 v6, 0x0

    const/high16 v15, 0xd80000

    const/16 v16, 0x224

    move-object v5, v1

    move/from16 v10, v29

    move-object/from16 v14, p3

    invoke-static/range {v4 .. v16}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    :goto_f
    invoke-virtual/range {p3 .. p3}, LJ/p;->u()LJ/s0;

    move-result-object v6

    if-eqz v6, :cond_18

    new-instance v7, LV1/V0;

    const/4 v5, 0x2

    move-object v0, v7

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p4

    invoke-direct/range {v0 .. v5}, LV1/V0;-><init>(Lcom/ar/music/app/data/Track;LV1/j4;LV1/S2;II)V

    iput-object v7, v6, LJ/s0;->d:LD2/e;

    :cond_18
    return-void
.end method

.method public static final j(LV1/j4;LV1/S2;LJ/p;I)V
    .locals 43

    move-object/from16 v8, p0

    move-object/from16 v9, p1

    move-object/from16 v7, p2

    move/from16 v14, p3

    const/16 v15, 0x12

    const/16 v12, 0x13

    const/16 v0, 0x30

    const/16 v13, 0xe

    const/4 v10, 0x3

    const-string v2, "state"

    invoke-static {v2, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v2, "vm"

    invoke-static {v2, v9}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v2, -0xb5a07d4

    invoke-virtual {v7, v2}, LJ/p;->X(I)LJ/p;

    const/4 v2, 0x6

    and-int/lit8 v3, v14, 0x6

    if-nez v3, :cond_1

    invoke-virtual {v7, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    :goto_0
    or-int/2addr v3, v14

    goto :goto_1

    :cond_1
    move v3, v14

    :goto_1
    and-int/lit8 v4, v14, 0x30

    if-nez v4, :cond_3

    invoke-virtual {v7, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v4, 0x20

    goto :goto_2

    :cond_2
    const/16 v4, 0x10

    :goto_2
    or-int/2addr v3, v4

    :cond_3
    move/from16 v35, v3

    and-int/lit8 v3, v35, 0x13

    if-ne v3, v15, :cond_5

    invoke-virtual/range {p2 .. p2}, LJ/p;->C()Z

    move-result v3

    if-nez v3, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    move-object v1, v9

    move v2, v14

    goto/16 :goto_14

    :cond_5
    :goto_3
    iget-object v3, v8, LV1/j4;->e:Ljava/util/Map;

    iget-object v4, v8, LV1/j4;->E:Ljava/lang/String;

    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object v11, v3

    check-cast v11, Lcom/ar/music/app/data/Track;

    sget-object v3, LW1/c;->c:LJ/Y0;

    invoke-virtual {v7, v3}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v3

    move-object v6, v3

    check-cast v6, LW1/a;

    sget-object v3, LW1/c;->d:LJ/Y0;

    invoke-virtual {v7, v3}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v3

    move-object v5, v3

    check-cast v5, LW1/b;

    sget-object v3, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:LJ/z;

    invoke-virtual {v7, v3}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/content/res/Configuration;

    iget v3, v3, Landroid/content/res/Configuration;->screenWidthDp:I

    const/16 v4, 0x3d4

    const/4 v0, 0x0

    const/4 v2, 0x1

    if-lt v3, v4, :cond_6

    move v3, v2

    goto :goto_4

    :cond_6
    move v3, v0

    :goto_4
    const v4, -0x7c3ae51

    invoke-virtual {v7, v4}, LJ/p;->V(I)V

    invoke-virtual {v7, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    sget-object v1, LJ/l;->a:LJ/W;

    if-nez v4, :cond_7

    if-ne v12, v1, :cond_8

    :cond_7
    new-instance v12, LV1/h3;

    invoke-direct {v12, v9, v10}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v7, v12}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_8
    check-cast v12, LD2/a;

    invoke-virtual {v7, v0}, LJ/p;->q(Z)V

    invoke-static {v0, v12, v7, v0, v2}, Lp3/l;->c(ZLD2/a;LJ/p;II)V

    const v4, -0x7c3aaca

    invoke-virtual {v7, v4}, LJ/p;->V(I)V

    if-nez v11, :cond_c

    sget-object v2, Lq2/y;->a:Lq2/y;

    const v3, -0x7c3a4d1

    invoke-virtual {v7, v3}, LJ/p;->V(I)V

    invoke-virtual {v7, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_9

    if-ne v4, v1, :cond_a

    :cond_9
    new-instance v4, LV1/r3;

    const/4 v1, 0x0

    invoke-direct {v4, v9, v1}, LV1/r3;-><init>(LV1/S2;Lu2/d;)V

    invoke-virtual {v7, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_a
    check-cast v4, LD2/e;

    invoke-virtual {v7, v0}, LJ/p;->q(Z)V

    invoke-static {v4, v7, v2}, LJ/d;->g(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-virtual {v7, v0}, LJ/p;->q(Z)V

    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v0

    if-eqz v0, :cond_b

    new-instance v1, LV1/g;

    invoke-direct {v1, v8, v9, v14, v15}, LV1/g;-><init>(LV1/j4;LV1/S2;II)V

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_b
    return-void

    :cond_c
    invoke-virtual {v7, v0}, LJ/p;->q(Z)V

    invoke-virtual {v11}, Lcom/ar/music/app/data/Track;->getPalette()Lcom/ar/music/app/data/Palette;

    move-result-object v12

    sget-object v4, LV/n;->a:LV/n;

    move/from16 v21, v3

    iget-wide v2, v6, LW1/a;->m:J

    new-instance v15, Lc0/u;

    invoke-direct {v15, v2, v3}, Lc0/u;-><init>(J)V

    new-instance v2, Lc0/u;

    move-object/from16 v24, v11

    iget-wide v10, v6, LW1/a;->n:J

    invoke-direct {v2, v10, v11}, Lc0/u;-><init>(J)V

    filled-new-array {v15, v2}, [Lc0/u;

    move-result-object v2

    invoke-static {v2}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    const/4 v3, 0x0

    invoke-static {v2, v3, v13}, LI0/E;->r(Ljava/util/List;FI)Lc0/C;

    move-result-object v2

    sget-object v15, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    invoke-static {v15, v2}, Landroidx/compose/foundation/a;->a(LV/q;Lc0/N;)LV/q;

    move-result-object v2

    sget-object v3, LV/b;->d:LV/i;

    invoke-static {v3, v0}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v3

    iget v10, v7, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v11

    invoke-static {v7, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    sget-object v25, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v25 .. v25}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v13, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v0, v7, LJ/p;->O:Z

    if-eqz v0, :cond_d

    invoke-virtual {v7, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_5

    :cond_d
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_5
    sget-object v0, Lu0/j;->f:Lu0/h;

    invoke-static {v0, v7, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->e:Lu0/h;

    invoke-static {v3, v7, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v11, Lu0/j;->g:Lu0/h;

    move-object/from16 v27, v5

    iget-boolean v5, v7, LJ/p;->O:Z

    if-nez v5, :cond_e

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    move-object/from16 v28, v6

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v5, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_f

    goto :goto_6

    :cond_e
    move-object/from16 v28, v6

    :goto_6
    invoke-static {v10, v7, v10, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_f
    sget-object v10, Lu0/j;->d:Lu0/h;

    invoke-static {v10, v7, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v2, 0x2981a161

    invoke-virtual {v7, v2}, LJ/p;->V(I)V

    invoke-virtual {v7, v12}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v2, :cond_10

    if-ne v5, v1, :cond_11

    :cond_10
    new-instance v5, LV1/I1;

    const/4 v1, 0x2

    invoke-direct {v5, v12, v1}, LV1/I1;-><init>(Lcom/ar/music/app/data/Palette;I)V

    invoke-virtual {v7, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_11
    check-cast v5, LD2/c;

    const/4 v1, 0x0

    invoke-virtual {v7, v1}, LJ/p;->q(Z)V

    const/4 v1, 0x6

    invoke-static {v15, v5, v7, v1}, Le1/f;->a(LV/q;LD2/c;LJ/p;I)V

    sget-object v1, Lt/m0;->u:Ljava/util/WeakHashMap;

    invoke-static/range {p2 .. p2}, Lt/g0;->f(LJ/p;)Lt/m0;

    move-result-object v1

    sget-object v2, Lt/o0;->a:Lt0/g;

    new-instance v2, LC/f0;

    iget-object v1, v1, Lt/m0;->g:Lt/a;

    const/4 v5, 0x3

    invoke-direct {v2, v5, v1}, LC/f0;-><init>(ILjava/lang/Object;)V

    invoke-static {v15, v2}, LV/a;->b(LV/q;LD2/f;)LV/q;

    move-result-object v1

    const/16 v6, 0xc

    if-eqz v21, :cond_12

    const/16 v2, 0x1a

    int-to-float v2, v2

    :goto_7
    const/4 v5, 0x6

    goto :goto_8

    :cond_12
    int-to-float v2, v6

    goto :goto_7

    :goto_8
    int-to-float v14, v5

    invoke-static {v1, v2, v14}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v1

    sget-object v5, Lt/i;->c:Lt/c;

    sget-object v2, LV/b;->p:LV/g;

    move/from16 v29, v14

    const/4 v6, 0x0

    invoke-static {v5, v2, v7, v6}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v14

    iget v6, v7, LJ/p;->P:I

    move-object/from16 v30, v2

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v2

    invoke-static {v7, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    move-object/from16 v31, v12

    iget-boolean v12, v7, LJ/p;->O:Z

    if-eqz v12, :cond_13

    invoke-virtual {v7, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_9

    :cond_13
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_9
    invoke-static {v0, v7, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v3, v7, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v7, LJ/p;->O:Z

    if-nez v2, :cond_14

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v2, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_15

    :cond_14
    invoke-static {v6, v7, v6, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_15
    invoke-static {v10, v7, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v1, 0x3

    shl-int/lit8 v2, v35, 0x3

    and-int/lit8 v1, v2, 0x70

    and-int/lit16 v6, v2, 0x380

    and-int/lit16 v12, v2, 0x3f0

    move-object/from16 v14, v24

    invoke-static {v14, v8, v9, v7, v12}, Lm0/d;->i(Lcom/ar/music/app/data/Track;LV1/j4;LV1/S2;LJ/p;I)V

    if-eqz v21, :cond_16

    move/from16 v24, v6

    const/16 v2, 0xe

    int-to-float v6, v2

    goto :goto_a

    :cond_16
    move/from16 v24, v6

    move/from16 v6, v29

    :goto_a
    invoke-static {v4, v6}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v7, v2}, Lt/b;->b(LJ/p;LV/q;)V

    sget-object v2, LV/b;->q:LV/g;

    iget-object v6, v8, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    if-eqz v21, :cond_25

    const v1, 0x71a1a150

    invoke-virtual {v7, v1}, LJ/p;->V(I)V

    const/16 v1, 0x16

    int-to-float v1, v1

    invoke-static {v1}, Lt/i;->h(F)Lt/f;

    move-result-object v1

    sget-object v8, LV/b;->m:LV/h;

    const/4 v9, 0x6

    invoke-static {v1, v8, v7, v9}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v1

    iget v8, v7, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v9

    move-object/from16 v17, v6

    invoke-static {v7, v15}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    move-object/from16 v33, v15

    iget-boolean v15, v7, LJ/p;->O:Z

    if-eqz v15, :cond_17

    invoke-virtual {v7, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_b

    :cond_17
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_b
    invoke-static {v0, v7, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v3, v7, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v7, LJ/p;->O:Z

    if-nez v1, :cond_18

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v1, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    :cond_18
    invoke-static {v8, v7, v8, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_19
    invoke-static {v10, v7, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v8, 0x3f866666    # 1.05f

    invoke-static {v8}, Lt/f0;->c(F)LV/q;

    move-result-object v1

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-static {v1, v6}, Landroidx/compose/foundation/layout/a;->f(LV/q;F)LV/q;

    move-result-object v1

    invoke-static/range {p2 .. p2}, Ld1/d;->o(LJ/p;)Lp/C0;

    move-result-object v6

    invoke-static {v1, v6}, Ld1/d;->r(LV/q;Lp/C0;)LV/q;

    move-result-object v1

    const/16 v6, 0x30

    invoke-static {v5, v2, v7, v6}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v6, v7, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v9

    invoke-static {v7, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v15, v7, LJ/p;->O:Z

    if-eqz v15, :cond_1a

    invoke-virtual {v7, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_c

    :cond_1a
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_c
    invoke-static {v0, v7, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v3, v7, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v7, LJ/p;->O:Z

    if-nez v2, :cond_1b

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v2, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1c

    :cond_1b
    invoke-static {v6, v7, v6, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1c
    invoke-static {v10, v7, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v4, v1}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    float-to-double v8, v1

    const-wide/16 v36, 0x0

    cmpl-double v6, v8, v36

    if-lez v6, :cond_24

    new-instance v6, Landroidx/compose/foundation/layout/LayoutWeightElement;

    const v8, 0x7f7fffff    # Float.MAX_VALUE

    invoke-static {v1, v8}, LE1/b;->z(FF)F

    move-result v8

    const/4 v1, 0x0

    invoke-direct {v6, v8, v1}, Landroidx/compose/foundation/layout/LayoutWeightElement;-><init>(FZ)V

    invoke-interface {v2, v6}, LV/q;->c(LV/q;)LV/q;

    move-result-object v6

    move-object v9, v0

    move v8, v1

    move-object v0, v14

    move-object/from16 v1, p0

    move-object/from16 v38, v30

    const/4 v15, 0x1

    move-object/from16 v2, p1

    move-object/from16 v39, v3

    move-object v3, v6

    move-object v6, v4

    move-object/from16 v4, p2

    move-object/from16 v41, v5

    move-object/from16 v40, v27

    move v5, v12

    invoke-static/range {v0 .. v5}, Lm0/d;->b(Lcom/ar/music/app/data/Track;LV1/j4;LV1/S2;LV/q;LJ/p;I)V

    const v0, -0x586eebc1

    invoke-virtual {v7, v0}, LJ/p;->V(I)V

    invoke-virtual/range {v17 .. v17}, Lcom/ar/music/app/data/Settings;->getVisualizer()Z

    move-result v0

    if-eqz v0, :cond_1d

    const/16 v0, 0xa

    int-to-float v0, v0

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-static {v6, v0, v7, v6, v5}, LB/j;->e(LV/n;FLJ/p;LV/n;F)LV/q;

    move-result-object v0

    const/16 v1, 0x36

    int-to-float v1, v1

    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    const/16 v0, 0xe

    and-int/lit8 v1, v35, 0xe

    or-int/lit16 v0, v1, 0x6c00

    and-int/lit8 v1, v35, 0x70

    or-int v17, v0, v1

    const/16 v4, 0x38

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, v31

    move/from16 v19, v5

    move-object/from16 v5, p2

    move-object v15, v6

    move-object/from16 v42, v28

    move/from16 v6, v17

    invoke-static/range {v0 .. v6}, Lm0/d;->t(LV1/j4;LV1/S2;Lcom/ar/music/app/data/Palette;LV/q;ILJ/p;I)V

    goto :goto_d

    :cond_1d
    move-object v15, v6

    move-object/from16 v42, v28

    :goto_d
    invoke-virtual {v7, v8}, LJ/p;->q(Z)V

    const/16 v0, 0x8

    int-to-float v6, v0

    invoke-static {v15, v6}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v7, v0}, Lt/b;->b(LJ/p;LV/q;)V

    const/4 v0, 0x1

    invoke-virtual {v7, v0}, LJ/p;->q(Z)V

    const v0, 0x3f866666    # 1.05f

    invoke-static {v0}, Lt/f0;->c(F)LV/q;

    move-result-object v0

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-static {v0, v5}, Landroidx/compose/foundation/layout/a;->f(LV/q;F)LV/q;

    move-result-object v0

    invoke-static/range {p2 .. p2}, Ld1/d;->o(LJ/p;)Lp/C0;

    move-result-object v1

    invoke-static {v0, v1}, Ld1/d;->r(LV/q;Lp/C0;)LV/q;

    move-result-object v0

    move-object/from16 v1, v38

    move-object/from16 v3, v41

    invoke-static {v3, v1, v7, v8}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v4, v7, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v8

    invoke-static {v7, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v5, v7, LJ/p;->O:Z

    if-eqz v5, :cond_1e

    invoke-virtual {v7, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_e

    :cond_1e
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_e
    invoke-static {v9, v7, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v5, v39

    invoke-static {v5, v7, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v7, LJ/p;->O:Z

    if-nez v2, :cond_1f

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v2, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_20

    :cond_1f
    invoke-static {v4, v7, v4, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_20
    invoke-static {v10, v7, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v8, p0

    move-object/from16 v4, p1

    invoke-static {v14, v8, v4, v7, v12}, Lm0/d;->h(Lcom/ar/music/app/data/Track;LV1/j4;LV1/S2;LJ/p;I)V

    const/16 v12, 0xe

    int-to-float v0, v12

    invoke-static {v15, v0}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v7, v0}, Lt/b;->b(LJ/p;LV/q;)V

    const/4 v14, 0x1

    invoke-virtual {v7, v14}, LJ/p;->q(Z)V

    const/16 v0, 0x128

    int-to-float v0, v0

    invoke-static {v15, v0}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v0

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v0, v2}, Landroidx/compose/foundation/layout/a;->f(LV/q;F)LV/q;

    move-result-object v0

    const/4 v2, 0x0

    invoke-static {v3, v1, v7, v2}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v1

    iget v2, v7, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v3

    invoke-static {v7, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v12, v7, LJ/p;->O:Z

    if-eqz v12, :cond_21

    invoke-virtual {v7, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_f

    :cond_21
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_f
    invoke-static {v9, v7, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v5, v7, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v7, LJ/p;->O:Z

    if-nez v1, :cond_22

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_23

    :cond_22
    invoke-static {v2, v7, v2, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_23
    invoke-static {v10, v7, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v1, 0x0

    const/4 v2, 0x0

    const-string v0, "Up next"

    const/4 v5, 0x6

    const/4 v9, 0x6

    move-object/from16 v3, p2

    move-object v12, v4

    move v4, v5

    move v5, v9

    invoke-static/range {v0 .. v5}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/4 v0, 0x3

    int-to-float v0, v0

    invoke-static {v15, v0}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v7, v0}, Lt/b;->b(LJ/p;LV/q;)V

    move-object/from16 v4, v40

    iget-object v0, v4, LW1/b;->h:LD0/J;

    const/16 v29, 0x0

    const/16 v32, 0x6

    const-string v10, "Up next"

    const/4 v11, 0x0

    move-object/from16 v1, v42

    iget-wide v1, v1, LW1/a;->b:J

    move-object v9, v12

    const/16 v3, 0xe

    const/16 v5, 0x13

    move-wide v12, v1

    const-wide/16 v1, 0x0

    move/from16 v4, p3

    move-object v3, v15

    move-object/from16 v38, v33

    move-wide v14, v1

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const-wide/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v33, 0x0

    const v34, 0xfffa

    move-object/from16 v30, v0

    move-object/from16 v31, p2

    invoke-static/range {v10 .. v34}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-static {v3, v6}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v7, v0}, Lt/b;->b(LJ/p;LV/q;)V

    const/16 v0, 0xe

    and-int/lit8 v0, v35, 0xe

    or-int/lit16 v0, v0, 0xd80

    and-int/lit8 v1, v35, 0x70

    or-int v6, v0, v1

    const/4 v3, 0x1

    const/4 v10, 0x0

    const/16 v11, 0x10

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, v38

    move v15, v4

    move v4, v10

    move v10, v5

    move-object/from16 v5, p2

    move-object v12, v7

    move v7, v11

    invoke-static/range {v0 .. v7}, Lm0/d;->m(LV1/j4;LV1/S2;LV/q;ZILJ/p;II)V

    const/4 v7, 0x1

    invoke-virtual {v12, v7}, LJ/p;->q(Z)V

    invoke-virtual {v12, v7}, LJ/p;->q(Z)V

    const/4 v0, 0x0

    invoke-virtual {v12, v0}, LJ/p;->q(Z)V

    move v0, v7

    move-object v1, v9

    move-object v7, v12

    move v2, v15

    goto/16 :goto_13

    :cond_24
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "invalid weight 1.0; must be greater than zero"

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_25
    move-object/from16 v8, p0

    move-object v9, v0

    move-object/from16 v17, v6

    move-object v0, v7

    move-object/from16 v38, v15

    move-object/from16 v18, v28

    move/from16 v15, p3

    move-object v7, v5

    move-object v5, v3

    move-object v3, v4

    move-object/from16 v4, v27

    const v6, 0x71b87036

    invoke-virtual {v0, v6}, LJ/p;->V(I)V

    invoke-static/range {p2 .. p2}, Ld1/d;->o(LJ/p;)Lp/C0;

    move-result-object v6

    move-object/from16 v40, v4

    move-object/from16 v4, v38

    invoke-static {v4, v6}, Ld1/d;->r(LV/q;Lp/C0;)LV/q;

    move-result-object v4

    const/16 v6, 0x30

    invoke-static {v7, v2, v0, v6}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v6, v0, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v0, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v15, v0, LJ/p;->O:Z

    if-eqz v15, :cond_26

    invoke-virtual {v0, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_10

    :cond_26
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_10
    invoke-static {v9, v0, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v5, v0, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v0, LJ/p;->O:Z

    if-nez v2, :cond_27

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v2, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_28

    :cond_27
    invoke-static {v6, v0, v6, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_28
    invoke-static {v10, v0, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-static {v3, v5}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v4

    or-int/lit16 v1, v1, 0xc00

    or-int v6, v1, v24

    move-object v7, v0

    move-object v0, v14

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object v9, v3

    move-object v3, v4

    move-object/from16 v10, v40

    move-object/from16 v4, p2

    move v11, v5

    move v5, v6

    invoke-static/range {v0 .. v5}, Lm0/d;->b(Lcom/ar/music/app/data/Track;LV1/j4;LV1/S2;LV/q;LJ/p;I)V

    const/16 v0, 0xa

    int-to-float v13, v0

    invoke-static {v9, v13}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v7, v0}, Lt/b;->b(LJ/p;LV/q;)V

    const v0, -0x6db8d40c

    invoke-virtual {v7, v0}, LJ/p;->V(I)V

    invoke-virtual/range {v17 .. v17}, Lcom/ar/music/app/data/Settings;->getVisualizer()Z

    move-result v0

    if-eqz v0, :cond_29

    invoke-static {v9, v11}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v0

    const/16 v1, 0x2c

    int-to-float v1, v1

    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    const/16 v15, 0xe

    and-int/lit8 v0, v35, 0xe

    or-int/lit16 v0, v0, 0x6c00

    and-int/lit8 v1, v35, 0x70

    or-int v6, v0, v1

    const/16 v4, 0x2c

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, v31

    move-object/from16 v5, p2

    move-object/from16 v15, p1

    const/16 v11, 0xc

    invoke-static/range {v0 .. v6}, Lm0/d;->t(LV1/j4;LV1/S2;Lcom/ar/music/app/data/Palette;LV/q;ILJ/p;I)V

    invoke-static {v9, v13}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v7, v0}, Lt/b;->b(LJ/p;LV/q;)V

    :goto_11
    const/4 v0, 0x0

    goto :goto_12

    :cond_29
    move-object/from16 v15, p1

    const/16 v11, 0xc

    goto :goto_11

    :goto_12
    invoke-virtual {v7, v0}, LJ/p;->q(Z)V

    invoke-static {v14, v8, v15, v7, v12}, Lm0/d;->h(Lcom/ar/music/app/data/Track;LV1/j4;LV1/S2;LJ/p;I)V

    int-to-float v0, v11

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v9, v0, v7, v9, v1}, LB/j;->e(LV/n;FLJ/p;LV/n;F)LV/q;

    move-result-object v6

    const/16 v0, 0x1c

    int-to-float v11, v0

    const/16 v0, 0xe

    int-to-float v0, v0

    new-instance v12, Lt/Z;

    invoke-direct {v12, v0, v0, v0, v0}, Lt/Z;-><init>(FFFF)V

    new-instance v13, LV1/s3;

    const/4 v5, 0x0

    move-object v0, v13

    move-object/from16 v1, p0

    move-object v2, v10

    move-object/from16 v3, v18

    move-object/from16 v4, p1

    invoke-direct/range {v0 .. v5}, LV1/s3;-><init>(LV1/j4;LW1/b;LW1/a;LV1/S2;I)V

    const v0, -0x6cdde95b

    invoke-static {v0, v13, v7}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v0

    const/16 v18, 0x10

    const/4 v14, 0x0

    const v17, 0x30db6

    move-object v10, v6

    move/from16 v13, v29

    move/from16 v2, p3

    move-object v1, v15

    const/16 v3, 0x12

    move-object v15, v0

    move-object/from16 v16, p2

    invoke-static/range {v10 .. v18}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    int-to-float v0, v3

    invoke-static {v9, v0}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v7, v0}, Lt/b;->b(LJ/p;LV/q;)V

    const/4 v0, 0x1

    invoke-virtual {v7, v0}, LJ/p;->q(Z)V

    const/4 v3, 0x0

    invoke-virtual {v7, v3}, LJ/p;->q(Z)V

    :goto_13
    invoke-virtual {v7, v0}, LJ/p;->q(Z)V

    const v0, 0x29849544

    invoke-virtual {v7, v0}, LJ/p;->V(I)V

    iget-boolean v0, v8, LV1/j4;->p:Z

    if-eqz v0, :cond_2a

    and-int/lit8 v0, v35, 0x7e

    invoke-static {v8, v1, v7, v0}, Lm0/d;->n(LV1/j4;LV1/S2;LJ/p;I)V

    :cond_2a
    const/4 v0, 0x0

    invoke-virtual {v7, v0}, LJ/p;->q(Z)V

    const/4 v0, 0x1

    invoke-virtual {v7, v0}, LJ/p;->q(Z)V

    :goto_14
    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v0

    if-eqz v0, :cond_2b

    new-instance v3, LV1/g;

    const/16 v4, 0x13

    invoke-direct {v3, v8, v1, v2, v4}, LV1/g;-><init>(LV1/j4;LV1/S2;II)V

    iput-object v3, v0, LJ/s0;->d:LD2/e;

    :cond_2b
    return-void
.end method

.method public static final k(LV1/j4;LV1/S2;LV/q;LJ/p;I)V
    .locals 49

    move-object/from16 v1, p0

    move-object/from16 v9, p1

    move-object/from16 v10, p2

    move-object/from16 v0, p3

    move/from16 v13, p4

    const-string v2, "state"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v2, "vm"

    invoke-static {v2, v9}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v2, -0x512c3422

    invoke-virtual {v0, v2}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v2, v13, 0x6

    if-nez v2, :cond_1

    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v13

    goto :goto_1

    :cond_1
    move v2, v13

    :goto_1
    and-int/lit8 v3, v13, 0x30

    if-nez v3, :cond_3

    invoke-virtual {v0, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/16 v3, 0x20

    goto :goto_2

    :cond_2
    const/16 v3, 0x10

    :goto_2
    or-int/2addr v2, v3

    :cond_3
    and-int/lit16 v3, v13, 0x180

    if-nez v3, :cond_5

    invoke-virtual {v0, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    const/16 v3, 0x100

    goto :goto_3

    :cond_4
    const/16 v3, 0x80

    :goto_3
    or-int/2addr v2, v3

    :cond_5
    and-int/lit16 v2, v2, 0x93

    const/16 v3, 0x92

    if-ne v2, v3, :cond_7

    invoke-virtual/range {p3 .. p3}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual/range {p3 .. p3}, LJ/p;->Q()V

    goto/16 :goto_14

    :cond_7
    :goto_4
    sget-object v2, LW1/c;->c:LJ/Y0;

    invoke-virtual {v0, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    move-object v14, v2

    check-cast v14, LW1/a;

    sget-object v2, LW1/c;->d:LJ/Y0;

    invoke-virtual {v0, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    move-object v15, v2

    check-cast v15, LW1/b;

    const v2, 0x55238c47

    invoke-virtual {v0, v2}, LJ/p;->V(I)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    sget-object v12, LJ/l;->a:LJ/W;

    const/4 v8, 0x1

    if-ne v2, v12, :cond_8

    invoke-static {v8}, LJ/d;->M(I)LJ/g0;

    move-result-object v2

    invoke-virtual {v0, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_8
    move-object v7, v2

    check-cast v7, LJ/g0;

    const/4 v6, 0x0

    const v2, 0x5523938f

    invoke-static {v0, v6, v2}, LB/j;->f(LJ/p;ZI)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v12, :cond_9

    sget-object v2, LJ/W;->i:LJ/W;

    const/4 v3, 0x0

    invoke-static {v3, v2}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v2

    invoke-virtual {v0, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_9
    move-object/from16 v16, v2

    check-cast v16, LJ/c0;

    invoke-virtual {v0, v6}, LJ/p;->q(Z)V

    iget-object v2, v9, LV1/S2;->p:LT2/A;

    invoke-static {v2, v0}, LJ/d;->x(LT2/O;LJ/p;)LJ/c0;

    move-result-object v2

    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LV1/X2;

    iget-wide v3, v3, LV1/X2;->a:D

    invoke-interface/range {v16 .. v16}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Float;

    const-wide/16 v36, 0x0

    iget-wide v8, v1, LV1/j4;->G:D

    if-eqz v5, :cond_a

    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    move-result v5

    move v11, v5

    move-object/from16 v25, v12

    goto :goto_5

    :cond_a
    cmpl-double v5, v8, v36

    if-lez v5, :cond_b

    div-double v19, v3, v8

    const-wide/16 v21, 0x0

    const-wide/high16 v23, 0x3ff0000000000000L    # 1.0

    move-object/from16 v25, v12

    invoke-static/range {v19 .. v24}, LE1/b;->A(DDD)D

    move-result-wide v11

    double-to-float v5, v11

    move v11, v5

    goto :goto_5

    :cond_b
    move-object/from16 v25, v12

    const/4 v11, 0x0

    :goto_5
    cmpl-double v38, v8, v36

    if-lez v38, :cond_c

    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV1/X2;

    move-object v12, v7

    iget-wide v6, v2, LV1/X2;->b:D

    div-double v27, v6, v8

    const-wide/16 v29, 0x0

    const-wide/high16 v31, 0x3ff0000000000000L    # 1.0

    invoke-static/range {v27 .. v32}, LE1/b;->A(DDD)D

    move-result-wide v5

    double-to-float v2, v5

    move v7, v2

    goto :goto_6

    :cond_c
    move-object v12, v7

    const/4 v7, 0x0

    :goto_6
    sget-object v2, Lt/i;->c:Lt/c;

    sget-object v5, LV/b;->p:LV/g;

    const/4 v6, 0x0

    invoke-static {v2, v5, v0, v6}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v5, v0, LJ/p;->P:I

    invoke-virtual/range {p3 .. p3}, LJ/p;->n()LJ/n0;

    move-result-object v6

    move-wide/from16 v20, v3

    invoke-static {v0, v10}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    sget-object v4, Lu0/k;->c:Lu0/j;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    move/from16 v22, v7

    iget-boolean v7, v0, LJ/p;->O:Z

    if-eqz v7, :cond_d

    invoke-virtual {v0, v4}, LJ/p;->m(LD2/a;)V

    goto :goto_7

    :cond_d
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_7
    sget-object v7, Lu0/j;->f:Lu0/h;

    invoke-static {v7, v0, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v0, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->g:Lu0/h;

    move-object/from16 v23, v2

    iget-boolean v2, v0, LJ/p;->O:Z

    if-nez v2, :cond_e

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v24, v4

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v2, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_f

    goto :goto_8

    :cond_e
    move-object/from16 v24, v4

    :goto_8
    invoke-static {v5, v0, v5, v6}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_f
    sget-object v5, Lu0/j;->d:Lu0/h;

    invoke-static {v5, v0, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, LV/n;->a:LV/n;

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-static {v3, v4}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    const/16 v4, 0x1e

    int-to-float v4, v4

    invoke-static {v2, v4}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    const v4, -0x16a9c574

    invoke-virtual {v0, v4}, LJ/p;->V(I)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v28, v7

    move-object/from16 v7, v25

    if-ne v4, v7, :cond_10

    new-instance v4, LI1/b;

    move-object/from16 v25, v3

    const/4 v3, 0x7

    invoke-direct {v4, v3, v12}, LI1/b;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v0, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    goto :goto_9

    :cond_10
    move-object/from16 v25, v3

    :goto_9
    check-cast v4, LD2/c;

    const/4 v3, 0x0

    invoke-virtual {v0, v3}, LJ/p;->q(Z)V

    invoke-static {v2, v4}, Landroidx/compose/ui/layout/a;->c(LV/q;LD2/c;)LV/q;

    move-result-object v4

    const v2, -0x16a9b9a1

    invoke-virtual {v0, v2}, LJ/p;->V(I)V

    invoke-virtual {v0, v8, v9}, LJ/p;->c(D)Z

    move-result v2

    move-wide/from16 v39, v8

    move-object/from16 v9, p1

    invoke-virtual {v0, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v2, v8

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v2, :cond_12

    if-ne v8, v7, :cond_11

    goto :goto_a

    :cond_11
    move v10, v3

    move-object/from16 v44, v4

    move-object/from16 v45, v5

    move-object/from16 v46, v6

    move/from16 v47, v22

    move-object/from16 v41, v23

    move-object/from16 v42, v24

    move-object/from16 v43, v25

    move-object/from16 v48, v28

    move-object/from16 v22, v12

    move-object v12, v7

    goto :goto_b

    :cond_12
    :goto_a
    new-instance v8, LV1/u3;

    const/16 v19, 0x0

    move-object/from16 v41, v23

    move-object v2, v8

    move/from16 v23, v3

    move-object/from16 v44, v4

    move-object/from16 v42, v24

    move-object/from16 v43, v25

    move-wide/from16 v3, v39

    move-object/from16 v45, v5

    move-object/from16 v5, p1

    move-object/from16 v46, v6

    move/from16 v10, v23

    move-object v6, v12

    move/from16 v47, v22

    move-object/from16 v48, v28

    move-object/from16 v22, v12

    move-object v12, v7

    move-object/from16 v7, v19

    invoke-direct/range {v2 .. v7}, LV1/u3;-><init>(DLV1/S2;LJ/g0;Lu2/d;)V

    invoke-virtual {v0, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_b
    check-cast v8, LD2/e;

    invoke-virtual {v0, v10}, LJ/p;->q(Z)V

    iget-object v7, v1, LV1/j4;->E:Ljava/lang/String;

    move-object/from16 v2, v44

    invoke-static {v2, v7, v8}, Lo0/w;->a(LV/q;Ljava/lang/Object;LD2/e;)LV/q;

    move-result-object v8

    const v2, -0x16a9a1f0

    invoke-virtual {v0, v2}, LJ/p;->V(I)V

    move-wide/from16 v5, v39

    invoke-virtual {v0, v5, v6}, LJ/p;->c(D)Z

    move-result v2

    invoke-virtual {v0, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_14

    if-ne v3, v12, :cond_13

    goto :goto_c

    :cond_13
    move-wide/from16 v39, v5

    move-object v1, v7

    move-object v9, v8

    goto :goto_d

    :cond_14
    :goto_c
    new-instance v4, LV1/w3;

    const/16 v19, 0x0

    move-object v2, v4

    move-object/from16 v3, v22

    move-object v10, v4

    move-object/from16 v4, v16

    move-wide/from16 v39, v5

    move-object v1, v7

    move-object/from16 v7, p1

    move-object v9, v8

    move-object/from16 v8, v19

    invoke-direct/range {v2 .. v8}, LV1/w3;-><init>(LJ/g0;LJ/c0;DLV1/S2;Lu2/d;)V

    invoke-virtual {v0, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v3, v10

    :goto_d
    check-cast v3, LD2/e;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, LJ/p;->q(Z)V

    invoke-static {v9, v1, v3}, Lo0/w;->a(LV/q;Ljava/lang/Object;LD2/e;)LV/q;

    move-result-object v1

    sget-object v3, LV/b;->d:LV/i;

    invoke-static {v3, v2}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v3

    iget v2, v0, LJ/p;->P:I

    invoke-virtual/range {p3 .. p3}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v0, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    iget-boolean v5, v0, LJ/p;->O:Z

    if-eqz v5, :cond_15

    move-object/from16 v5, v42

    invoke-virtual {v0, v5}, LJ/p;->m(LD2/a;)V

    :goto_e
    move-object/from16 v6, v48

    goto :goto_f

    :cond_15
    move-object/from16 v5, v42

    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    goto :goto_e

    :goto_f
    invoke-static {v6, v0, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v3, v41

    invoke-static {v3, v0, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v4, v0, LJ/p;->O:Z

    if-nez v4, :cond_16

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v4, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_17

    :cond_16
    move-object/from16 v4, v46

    goto :goto_10

    :cond_17
    move-object/from16 v2, v45

    move-object/from16 v4, v46

    goto :goto_11

    :goto_10
    invoke-static {v2, v0, v2, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    move-object/from16 v2, v45

    :goto_11
    invoke-static {v2, v0, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v1, 0x614883e6

    invoke-virtual {v0, v1}, LJ/p;->V(I)V

    invoke-virtual {v0, v14}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    move/from16 v7, v47

    invoke-virtual {v0, v7}, LJ/p;->d(F)Z

    move-result v8

    or-int/2addr v1, v8

    invoke-virtual {v0, v11}, LJ/p;->d(F)Z

    move-result v8

    or-int/2addr v1, v8

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v1, :cond_18

    if-ne v8, v12, :cond_19

    :cond_18
    new-instance v8, LV1/g0;

    const/4 v1, 0x1

    invoke-direct {v8, v14, v7, v11, v1}, LV1/g0;-><init>(LW1/a;FFI)V

    invoke-virtual {v0, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_19
    check-cast v8, LD2/c;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    sget-object v1, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    const/4 v7, 0x6

    invoke-static {v1, v8, v0, v7}, Le1/f;->a(LV/q;LD2/c;LJ/p;I)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    move-object/from16 v1, v43

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-static {v1, v8}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v1

    const/4 v8, 0x2

    int-to-float v9, v8

    const/4 v10, 0x0

    invoke-static {v1, v9, v10, v8}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v1

    sget-object v8, Lt/i;->f:Lt/d;

    sget-object v9, LV/b;->m:LV/h;

    invoke-static {v8, v9, v0, v7}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v7

    iget v8, v0, LJ/p;->P:I

    invoke-virtual/range {p3 .. p3}, LJ/p;->n()LJ/n0;

    move-result-object v9

    invoke-static {v0, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    iget-boolean v10, v0, LJ/p;->O:Z

    if-eqz v10, :cond_1a

    invoke-virtual {v0, v5}, LJ/p;->m(LD2/a;)V

    goto :goto_12

    :cond_1a
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_12
    invoke-static {v6, v0, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v3, v0, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v0, LJ/p;->O:Z

    if-nez v3, :cond_1b

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1c

    :cond_1b
    invoke-static {v8, v0, v8, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1c
    invoke-static {v2, v0, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-interface/range {v16 .. v16}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Float;

    if-eqz v1, :cond_1d

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    float-to-double v1, v1

    mul-double v3, v1, v39

    goto :goto_13

    :cond_1d
    move-wide/from16 v3, v20

    :goto_13
    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    invoke-static {v1}, Lcom/ar/music/app/data/ModelsKt;->formatDuration(Ljava/lang/Number;)Ljava/lang/String;

    move-result-object v11

    iget-object v1, v15, LW1/b;->e:LD0/J;

    const/16 v2, 0xa

    invoke-static {v2}, Lp3/l;->M(I)J

    move-result-wide v19

    const-wide v3, 0x3fd3333333333333L    # 0.3

    invoke-static {v3, v4}, Lp3/l;->L(D)J

    move-result-wide v24

    const/16 v28, 0x0

    const/16 v29, 0x0

    const-wide/16 v17, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v26, 0x0

    const v30, 0xffff7d

    move-object/from16 v16, v1

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v31

    iget-wide v5, v14, LW1/a;->c:J

    const/16 v30, 0x0

    const/16 v33, 0x0

    const/4 v12, 0x0

    const-wide/16 v7, 0x0

    move-object v1, v15

    move-wide v15, v7

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const-wide/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v34, 0x0

    const v35, 0xfffa

    move-object v7, v14

    move-wide v13, v5

    move-object/from16 v32, p3

    invoke-static/range {v11 .. v35}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    if-lez v38, :cond_1e

    move-wide/from16 v36, v39

    :cond_1e
    invoke-static/range {v36 .. v37}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v5

    invoke-static {v5}, Lcom/ar/music/app/data/ModelsKt;->formatDuration(Ljava/lang/Number;)Ljava/lang/String;

    move-result-object v11

    invoke-static {v2}, Lp3/l;->M(I)J

    move-result-wide v15

    invoke-static {v3, v4}, Lp3/l;->L(D)J

    move-result-wide v20

    const/16 v24, 0x0

    const/16 v25, 0x0

    iget-object v12, v1, LW1/b;->e:LD0/J;

    const-wide/16 v13, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const-wide/16 v22, 0x0

    const v26, 0xffff7d

    invoke-static/range {v12 .. v26}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v31

    const/16 v30, 0x0

    const/16 v33, 0x0

    const/4 v12, 0x0

    iget-wide v13, v7, LW1/a;->d:J

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const-wide/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v34, 0x0

    const v35, 0xfffa

    move-object/from16 v32, p3

    invoke-static/range {v11 .. v35}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    :goto_14
    invoke-virtual/range {p3 .. p3}, LJ/p;->u()LJ/s0;

    move-result-object v6

    if-eqz v6, :cond_1f

    new-instance v7, LV1/y;

    const/4 v5, 0x3

    move-object v0, v7

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p4

    invoke-direct/range {v0 .. v5}, LV1/y;-><init>(LV1/j4;LV1/S2;LV/q;II)V

    iput-object v7, v6, LJ/s0;->d:LD2/e;

    :cond_1f
    return-void
.end method

.method public static final l(ZZ[FLcom/ar/music/app/data/Palette;LV/q;ILJ/p;I)V
    .locals 22

    move-object/from16 v10, p2

    move-object/from16 v11, p3

    move-object/from16 v12, p4

    move-object/from16 v13, p6

    move/from16 v14, p7

    const-string v0, "waveform"

    invoke-static {v0, v10}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "palette"

    invoke-static {v0, v11}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, -0xcd67136

    invoke-virtual {v13, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v14, 0x6

    const/4 v1, 0x2

    move/from16 v15, p0

    if-nez v0, :cond_1

    invoke-virtual {v13, v15}, LJ/p;->h(Z)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    or-int/2addr v0, v14

    goto :goto_1

    :cond_1
    move v0, v14

    :goto_1
    and-int/lit8 v2, v14, 0x30

    const/16 v8, 0x20

    move/from16 v9, p1

    if-nez v2, :cond_3

    invoke-virtual {v13, v9}, LJ/p;->h(Z)Z

    move-result v2

    if-eqz v2, :cond_2

    move v2, v8

    goto :goto_2

    :cond_2
    const/16 v2, 0x10

    :goto_2
    or-int/2addr v0, v2

    :cond_3
    and-int/lit16 v2, v14, 0x180

    if-nez v2, :cond_5

    invoke-virtual {v13, v10}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    const/16 v2, 0x100

    goto :goto_3

    :cond_4
    const/16 v2, 0x80

    :goto_3
    or-int/2addr v0, v2

    :cond_5
    and-int/lit16 v2, v14, 0xc00

    if-nez v2, :cond_7

    invoke-virtual {v13, v11}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    const/16 v2, 0x800

    goto :goto_4

    :cond_6
    const/16 v2, 0x400

    :goto_4
    or-int/2addr v0, v2

    :cond_7
    and-int/lit16 v2, v14, 0x6000

    if-nez v2, :cond_9

    invoke-virtual {v13, v12}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_8

    const/16 v2, 0x4000

    goto :goto_5

    :cond_8
    const/16 v2, 0x2000

    :goto_5
    or-int/2addr v0, v2

    :cond_9
    const/high16 v2, 0x30000

    and-int/2addr v2, v14

    const/high16 v6, 0x20000

    move/from16 v5, p5

    if-nez v2, :cond_b

    invoke-virtual {v13, v5}, LJ/p;->e(I)Z

    move-result v2

    if-eqz v2, :cond_a

    move v2, v6

    goto :goto_6

    :cond_a
    const/high16 v2, 0x10000

    :goto_6
    or-int/2addr v0, v2

    :cond_b
    move/from16 v16, v0

    const v0, 0x12493

    and-int v0, v16, v0

    const v2, 0x12492

    if-ne v0, v2, :cond_d

    invoke-virtual/range {p6 .. p6}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_c

    goto :goto_7

    :cond_c
    invoke-virtual/range {p6 .. p6}, LJ/p;->Q()V

    goto/16 :goto_b

    :cond_d
    :goto_7
    const-string v0, "visualizer"

    invoke-static {v0, v13}, Lo/e;->k(Ljava/lang/String;LJ/p;)Lo/H;

    move-result-object v0

    sget-object v2, Lo/y;->c:Landroidx/media3/extractor/metadata/id3/a;

    const/16 v3, 0xa28

    const/4 v4, 0x0

    invoke-static {v3, v4, v2, v1}, Lo/e;->m(IILo/x;I)Lo/m0;

    move-result-object v1

    const/4 v3, 0x1

    invoke-static {v1, v3}, Lo/e;->j(Lo/m0;I)Lo/D;

    move-result-object v17

    const v2, 0x40c90fdb

    const-string v18, "phase"

    const/4 v1, 0x0

    const/16 v19, 0x7038

    move/from16 v20, v3

    move-object/from16 v3, v17

    move-object/from16 v4, v18

    move-object/from16 v5, p6

    move v7, v6

    move/from16 v6, v19

    invoke-static/range {v0 .. v6}, Lo/e;->d(Lo/H;FFLo/D;Ljava/lang/String;LJ/p;I)Lo/E;

    move-result-object v5

    invoke-virtual/range {p3 .. p3}, Lcom/ar/music/app/data/Palette;->getGlow()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/ar/music/app/data/ModelsKt;->asColor(Ljava/lang/String;)J

    move-result-wide v3

    invoke-virtual/range {p3 .. p3}, Lcom/ar/music/app/data/Palette;->getAccent()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/ar/music/app/data/ModelsKt;->asColor(Ljava/lang/String;)J

    move-result-wide v1

    const v0, -0x2e8aad3e

    invoke-virtual {v13, v0}, LJ/p;->V(I)V

    const/high16 v0, 0x70000

    and-int v0, v16, v0

    if-ne v0, v7, :cond_e

    move/from16 v0, v20

    goto :goto_8

    :cond_e
    const/4 v0, 0x0

    :goto_8
    and-int/lit8 v6, v16, 0x70

    if-ne v6, v8, :cond_f

    move/from16 v6, v20

    goto :goto_9

    :cond_f
    const/4 v6, 0x0

    :goto_9
    or-int/2addr v0, v6

    invoke-virtual {v13, v10}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v0, v6

    and-int/lit8 v6, v16, 0xe

    const/4 v7, 0x4

    if-ne v6, v7, :cond_10

    goto :goto_a

    :cond_10
    const/16 v20, 0x0

    :goto_a
    or-int v0, v0, v20

    invoke-virtual {v13, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v0, v6

    invoke-virtual {v13, v3, v4}, LJ/p;->f(J)Z

    move-result v6

    or-int/2addr v0, v6

    invoke-virtual {v13, v1, v2}, LJ/p;->f(J)Z

    move-result v6

    or-int/2addr v0, v6

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v0, :cond_11

    sget-object v0, LJ/l;->a:LJ/W;

    if-ne v6, v0, :cond_12

    :cond_11
    new-instance v7, LV1/e3;

    move-object v0, v7

    move-wide/from16 v17, v1

    move/from16 v1, p5

    move/from16 v2, p1

    move-wide/from16 v19, v3

    move-object/from16 v3, p2

    move/from16 v4, p0

    move-object/from16 v21, v5

    move-wide/from16 v5, v19

    move-object v10, v7

    move-wide/from16 v7, v17

    move-object/from16 v9, v21

    invoke-direct/range {v0 .. v9}, LV1/e3;-><init>(IZ[FZJJLo/E;)V

    invoke-virtual {v13, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v6, v10

    :cond_12
    check-cast v6, LD2/c;

    const/4 v0, 0x0

    invoke-virtual {v13, v0}, LJ/p;->q(Z)V

    shr-int/lit8 v0, v16, 0xc

    and-int/lit8 v0, v0, 0xe

    invoke-static {v12, v6, v13, v0}, Le1/f;->a(LV/q;LD2/c;LJ/p;I)V

    :goto_b
    invoke-virtual/range {p6 .. p6}, LJ/p;->u()LJ/s0;

    move-result-object v8

    if-eqz v8, :cond_13

    new-instance v9, LV1/f3;

    move-object v0, v9

    move/from16 v1, p0

    move/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p7

    invoke-direct/range {v0 .. v7}, LV1/f3;-><init>(ZZ[FLcom/ar/music/app/data/Palette;LV/q;II)V

    iput-object v9, v8, LJ/s0;->d:LD2/e;

    :cond_13
    return-void
.end method

.method public static final m(LV1/j4;LV1/S2;LV/q;ZILJ/p;II)V
    .locals 84

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v0, p5

    move/from16 v15, p6

    const/16 v14, 0x8

    const/16 v13, 0x180

    const/16 v12, 0x30

    const/4 v11, 0x6

    const/4 v9, 0x0

    const/4 v8, 0x2

    const-string v4, "state"

    invoke-static {v4, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v4, "vm"

    invoke-static {v4, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v4, -0x2ba7eb4c

    invoke-virtual {v0, v4}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v4, v15, 0x6

    const/4 v6, 0x4

    if-nez v4, :cond_1

    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    move v4, v6

    goto :goto_0

    :cond_0
    move v4, v8

    :goto_0
    or-int/2addr v4, v15

    goto :goto_1

    :cond_1
    move v4, v15

    :goto_1
    and-int/lit8 v5, v15, 0x30

    const/16 v7, 0x10

    if-nez v5, :cond_3

    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x20

    goto :goto_2

    :cond_2
    move v5, v7

    :goto_2
    or-int/2addr v4, v5

    :cond_3
    and-int/lit16 v5, v15, 0x180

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
    and-int/lit8 v5, p7, 0x8

    if-eqz v5, :cond_7

    or-int/lit16 v4, v4, 0xc00

    :cond_6
    move/from16 v10, p3

    goto :goto_5

    :cond_7
    and-int/lit16 v10, v15, 0xc00

    if-nez v10, :cond_6

    move/from16 v10, p3

    invoke-virtual {v0, v10}, LJ/p;->h(Z)Z

    move-result v17

    if-eqz v17, :cond_8

    const/16 v17, 0x800

    goto :goto_4

    :cond_8
    const/16 v17, 0x400

    :goto_4
    or-int v4, v4, v17

    :goto_5
    or-int/lit16 v4, v4, 0x6000

    and-int/lit16 v4, v4, 0x2493

    const/16 v13, 0x2492

    if-ne v4, v13, :cond_a

    invoke-virtual/range {p5 .. p5}, LJ/p;->C()Z

    move-result v4

    if-nez v4, :cond_9

    goto :goto_6

    :cond_9
    invoke-virtual/range {p5 .. p5}, LJ/p;->Q()V

    move/from16 v5, p4

    move v4, v10

    goto/16 :goto_25

    :cond_a
    :goto_6
    if-eqz v5, :cond_b

    move/from16 v29, v9

    goto :goto_7

    :cond_b
    move/from16 v29, v10

    :goto_7
    sget-object v4, LW1/c;->c:LJ/Y0;

    invoke-virtual {v0, v4}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v4

    move-object v13, v4

    check-cast v13, LW1/a;

    sget-object v4, LW1/c;->d:LJ/Y0;

    invoke-virtual {v0, v4}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v4

    move-object v10, v4

    check-cast v10, LW1/b;

    iget-object v4, v1, LV1/j4;->H:Ljava/util/List;

    const v5, 0x7fffffff

    invoke-static {v4, v5}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v30

    invoke-static/range {p5 .. p5}, Ld1/d;->o(LJ/p;)Lp/C0;

    move-result-object v4

    invoke-static {v3, v4}, Ld1/d;->r(LV/q;Lp/C0;)LV/q;

    move-result-object v4

    sget-object v5, Lt/i;->c:Lt/c;

    sget-object v15, LV/b;->p:LV/g;

    invoke-static {v5, v15, v0, v9}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v5

    iget v9, v0, LJ/p;->P:I

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v12

    invoke-static {v0, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    sget-object v20, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v20 .. v20}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v11, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    iget-boolean v14, v0, LJ/p;->O:Z

    if-eqz v14, :cond_c

    invoke-virtual {v0, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_8

    :cond_c
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    :goto_8
    sget-object v11, Lu0/j;->f:Lu0/h;

    invoke-static {v11, v0, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->e:Lu0/h;

    invoke-static {v5, v0, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->g:Lu0/h;

    iget-boolean v11, v0, LJ/p;->O:Z

    if-nez v11, :cond_d

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v11, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_e

    :cond_d
    invoke-static {v9, v0, v9, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_e
    sget-object v5, Lu0/j;->d:Lu0/h;

    invoke-static {v5, v0, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v4, -0x4651c257

    invoke-virtual {v0, v4}, LJ/p;->V(I)V

    const v4, -0x6d9f9844

    invoke-virtual {v0, v4}, LJ/p;->V(I)V

    invoke-interface/range {v30 .. v30}, Ljava/util/List;->isEmpty()Z

    move-result v4

    sget-object v14, LV/n;->a:LV/n;

    const/high16 v12, 0x3f800000    # 1.0f

    const/16 v11, 0x16

    if-eqz v4, :cond_f

    invoke-static {v14, v12}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v22

    int-to-float v9, v6

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v23, 0x0

    const/16 v27, 0xd

    move/from16 v24, v9

    invoke-static/range {v22 .. v27}, Landroidx/compose/foundation/layout/a;->r(LV/q;FFFFI)LV/q;

    move-result-object v4

    int-to-float v5, v11

    int-to-float v6, v7

    new-instance v7, Lt/Z;

    invoke-direct {v7, v6, v6, v6, v6}, Lt/Z;-><init>(FFFF)V

    new-instance v6, LV1/i;

    invoke-direct {v6, v10, v13, v8}, LV1/i;-><init>(LW1/b;LW1/a;I)V

    const v8, -0x187b642a

    invoke-static {v8, v6, v0}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v10

    const/16 v12, 0x10

    const/4 v8, 0x0

    const v11, 0x30db6

    const v31, 0x7fffffff

    move-object v6, v7

    move v7, v9

    const/4 v13, 0x0

    move-object v9, v10

    const/4 v14, 0x1

    move-object/from16 v10, p5

    invoke-static/range {v4 .. v12}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    invoke-virtual {v0, v13}, LJ/p;->q(Z)V

    invoke-virtual {v0, v13}, LJ/p;->q(Z)V

    move v4, v14

    goto/16 :goto_24

    :cond_f
    const/4 v5, 0x1

    const/4 v9, 0x0

    const v31, 0x7fffffff

    invoke-virtual {v0, v9}, LJ/p;->q(Z)V

    const v4, -0x6d9f6197

    invoke-virtual {v0, v4}, LJ/p;->V(I)V

    invoke-interface/range {v30 .. v30}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v32

    move v4, v9

    :goto_9
    invoke-interface/range {v32 .. v32}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_2f

    invoke-interface/range {v32 .. v32}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    add-int/lit8 v33, v4, 0x1

    if-ltz v4, :cond_2e

    move-object/from16 v6, v16

    check-cast v6, Ljava/lang/String;

    iget-object v11, v1, LV1/j4;->e:Ljava/util/Map;

    invoke-interface {v11, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lcom/ar/music/app/data/Track;

    if-nez v11, :cond_10

    move v4, v5

    move/from16 v44, v7

    move/from16 v17, v8

    move-object v1, v10

    move/from16 v39, v12

    move-object v3, v13

    move-object/from16 v37, v14

    move-object/from16 v34, v15

    const/16 v35, 0x16

    const/16 v36, 0x6

    const/16 v43, 0x4

    const/16 v45, 0x180

    const/16 v48, 0x8

    const/16 v49, 0x30

    goto/16 :goto_23

    :cond_10
    iget v9, v1, LV1/j4;->I:I

    if-eq v4, v9, :cond_12

    iget-object v9, v1, LV1/j4;->E:Ljava/lang/String;

    invoke-static {v6, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_11

    goto :goto_a

    :cond_11
    const/16 v34, 0x0

    goto :goto_b

    :cond_12
    :goto_a
    move/from16 v34, v5

    :goto_b
    if-eqz v34, :cond_13

    iget-boolean v6, v1, LV1/j4;->F:Z

    if-eqz v6, :cond_13

    move v6, v5

    goto :goto_c

    :cond_13
    const/4 v6, 0x0

    :goto_c
    invoke-static {v14, v12}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v9

    int-to-float v12, v8

    move-object/from16 v22, v15

    const/4 v15, 0x0

    invoke-static {v9, v15, v12, v5}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v9

    int-to-float v5, v7

    invoke-static {v5}, Lx/e;->a(F)Lx/d;

    move-result-object v5

    invoke-static {v9, v5}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v5

    if-eqz v34, :cond_15

    iget-wide v7, v13, LW1/a;->j:J

    iget-boolean v9, v13, LW1/a;->a:Z

    if-eqz v9, :cond_14

    const v9, 0x3e99999a    # 0.3f

    goto :goto_d

    :cond_14
    const v9, 0x3f0ccccd    # 0.55f

    :goto_d
    invoke-static {v9, v7, v8}, Lc0/u;->c(FJ)J

    move-result-wide v7

    goto :goto_e

    :cond_15
    sget-wide v7, Lc0/u;->g:J

    :goto_e
    sget-object v9, Lc0/p;->a:LI0/E;

    invoke-static {v5, v7, v8, v9}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v35

    const v5, 0x5e580170

    invoke-virtual {v0, v5}, LJ/p;->V(I)V

    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v0, v4}, LJ/p;->e(I)Z

    move-result v7

    or-int/2addr v5, v7

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    sget-object v9, LJ/l;->a:LJ/W;

    if-nez v5, :cond_17

    if-ne v7, v9, :cond_16

    goto :goto_f

    :cond_16
    const/4 v5, 0x0

    goto :goto_10

    :cond_17
    :goto_f
    new-instance v7, LV1/j3;

    const/4 v5, 0x0

    invoke-direct {v7, v2, v4, v5}, LV1/j3;-><init>(LV1/S2;II)V

    invoke-virtual {v0, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_10
    move-object/from16 v39, v7

    check-cast v39, LD2/a;

    invoke-virtual {v0, v5}, LJ/p;->q(Z)V

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v36, 0x0

    const/16 v40, 0x7

    invoke-static/range {v35 .. v40}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v5

    const/16 v8, 0x8

    int-to-float v7, v8

    const/4 v15, 0x6

    int-to-float v8, v15

    invoke-static {v5, v7, v8, v12, v8}, Landroidx/compose/foundation/layout/a;->q(LV/q;FFFF)LV/q;

    move-result-object v5

    sget-object v7, LV/b;->n:LV/h;

    sget-object v8, Lt/i;->a:Lt/g0;

    const/16 v15, 0x30

    invoke-static {v8, v7, v0, v15}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v7

    iget v8, v0, LJ/p;->P:I

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v15

    invoke-static {v0, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    sget-object v27, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v27 .. v27}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v27, v13

    sget-object v13, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    iget-boolean v1, v0, LJ/p;->O:Z

    if-eqz v1, :cond_18

    invoke-virtual {v0, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_11

    :cond_18
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    :goto_11
    sget-object v1, Lu0/j;->f:Lu0/h;

    invoke-static {v1, v0, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v7, Lu0/j;->e:Lu0/h;

    invoke-static {v7, v0, v15}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v15, Lu0/j;->g:Lu0/h;

    iget-boolean v3, v0, LJ/p;->O:Z

    if-nez v3, :cond_19

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    move/from16 v28, v4

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v3, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1a

    goto :goto_12

    :cond_19
    move/from16 v28, v4

    :goto_12
    invoke-static {v8, v0, v8, v15}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1a
    sget-object v3, Lu0/j;->d:Lu0/h;

    invoke-static {v3, v0, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v8, 0x16

    int-to-float v4, v8

    invoke-static {v14, v4}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v4

    sget-object v5, LV/b;->h:LV/i;

    const/4 v8, 0x0

    invoke-static {v5, v8}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v5

    iget v8, v0, LJ/p;->P:I

    move-object/from16 v35, v9

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v9

    invoke-static {v0, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    move-object/from16 v36, v10

    iget-boolean v10, v0, LJ/p;->O:Z

    if-eqz v10, :cond_1b

    invoke-virtual {v0, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_13

    :cond_1b
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    :goto_13
    invoke-static {v1, v0, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v7, v0, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v5, v0, LJ/p;->O:Z

    if-nez v5, :cond_1c

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v5, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1d

    :cond_1c
    invoke-static {v8, v0, v8, v15}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1d
    invoke-static {v3, v0, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const-wide/high16 v37, 0x4023000000000000L    # 9.5

    if-eqz v34, :cond_1e

    const v4, -0x4fe467d0

    invoke-virtual {v0, v4}, LJ/p;->V(I)V

    const/16 v4, 0xc

    int-to-float v10, v4

    const-wide/16 v8, 0x0

    const/16 v39, 0x3

    const/4 v5, 0x0

    const v40, 0x36c00

    const/16 v41, 0x6

    move/from16 v42, v28

    move v4, v6

    const/4 v6, 0x1

    move-object/from16 v45, v7

    const/16 v44, 0x10

    move-wide v6, v8

    const/4 v9, 0x2

    const/16 v16, 0x16

    const/16 v18, 0x0

    const/16 v20, 0x8

    move/from16 v8, v39

    move-object/from16 p3, v15

    move-object/from16 v46, v35

    move v15, v9

    move/from16 v83, v18

    move-object/from16 v18, v14

    move/from16 v14, v83

    move v9, v12

    move-object/from16 v12, v36

    move-object/from16 v47, v11

    move/from16 v35, v16

    const/16 v36, 0x6

    move-object/from16 v11, p5

    move-object/from16 v48, v12

    const/high16 v39, 0x3f800000    # 1.0f

    const/16 v49, 0x30

    move/from16 v12, v40

    move-object/from16 v51, v13

    move-object/from16 v50, v27

    move/from16 v13, v41

    invoke-static/range {v4 .. v13}, LV1/C0;->g(ZLV/q;JIFFLJ/p;II)V

    invoke-virtual {v0, v14}, LJ/p;->q(Z)V

    move-object/from16 v70, p3

    move v6, v14

    move-object/from16 v68, v18

    move-object/from16 v69, v22

    move-object/from16 v72, v48

    move-object/from16 v71, v50

    const/4 v7, 0x1

    move/from16 v48, v20

    goto/16 :goto_14

    :cond_1e
    move-object/from16 v45, v7

    move-object/from16 v47, v11

    move-object/from16 v51, v13

    move-object/from16 v18, v14

    move-object/from16 p3, v15

    move-object/from16 v50, v27

    move/from16 v42, v28

    move-object/from16 v46, v35

    move-object/from16 v48, v36

    const/4 v14, 0x0

    const/4 v15, 0x2

    const/16 v20, 0x8

    const/16 v35, 0x16

    const/16 v36, 0x6

    const/high16 v39, 0x3f800000    # 1.0f

    const/16 v44, 0x10

    const/16 v49, 0x30

    const v4, -0x4fe26f37

    invoke-virtual {v0, v4}, LJ/p;->V(I)V

    invoke-static/range {v33 .. v33}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v4

    invoke-static {v15, v4}, LN2/o;->L0(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v6, v48

    iget-object v5, v6, LW1/b;->e:LD0/J;

    invoke-static/range {v37 .. v38}, Lp3/l;->L(D)J

    move-result-wide v56

    const-wide v7, 0x3fd999999999999aL    # 0.4

    invoke-static {v7, v8}, Lp3/l;->L(D)J

    move-result-wide v61

    const/16 v65, 0x0

    const/16 v66, 0x0

    const-wide/16 v54, 0x0

    const/16 v58, 0x0

    const/16 v59, 0x0

    const/16 v60, 0x0

    const-wide/16 v63, 0x0

    const v67, 0xffff7d

    move-object/from16 v53, v5

    invoke-static/range {v53 .. v67}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v24

    move-object/from16 v7, v50

    iget-wide v12, v7, LW1/a;->d:J

    const/16 v23, 0x0

    const/16 v26, 0x0

    const/4 v5, 0x0

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/16 v16, 0x0

    move-wide/from16 v40, v12

    move-object/from16 v12, v16

    const-wide/16 v16, 0x0

    move-object/from16 v68, v18

    move/from16 v48, v20

    move-wide/from16 v13, v16

    const/16 v16, 0x0

    move-object/from16 v70, p3

    move-object/from16 v69, v22

    move-object/from16 v15, v16

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v27, 0x0

    const v28, 0xfffa

    move-object/from16 v72, v6

    move-object/from16 v71, v7

    move-wide/from16 v6, v40

    move-object/from16 v25, p5

    invoke-static/range {v4 .. v28}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v6, 0x0

    invoke-virtual {v0, v6}, LJ/p;->q(Z)V

    const/4 v7, 0x1

    :goto_14
    invoke-virtual {v0, v7}, LJ/p;->q(Z)V

    const/4 v4, 0x4

    int-to-float v15, v4

    move-object/from16 v13, v68

    invoke-static {v13, v15}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v5

    invoke-static {v0, v5}, Lt/b;->b(LJ/p;LV/q;)V

    if-eqz v29, :cond_1f

    const/16 v5, 0x26

    :goto_15
    int-to-float v5, v5

    goto :goto_16

    :cond_1f
    const/16 v5, 0x2c

    goto :goto_15

    :goto_16
    invoke-static {v13, v5}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v5

    const/16 v8, 0xb

    int-to-float v8, v8

    move-object/from16 v14, v47

    const/16 v12, 0x180

    invoke-static {v14, v5, v8, v0, v12}, Lm0/d;->r(Lcom/ar/music/app/data/Track;LV/q;FLJ/p;I)V

    const/16 v5, 0xa

    int-to-float v5, v5

    invoke-static {v13, v5}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v5

    invoke-static {v0, v5}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static/range {v39 .. v39}, Lt/f0;->c(F)LV/q;

    move-result-object v5

    sget-object v8, Lt/i;->c:Lt/c;

    move-object/from16 v11, v69

    invoke-static {v8, v11, v0, v6}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v8

    iget v9, v0, LJ/p;->P:I

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v10

    invoke-static {v0, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    iget-boolean v4, v0, LJ/p;->O:Z

    if-eqz v4, :cond_20

    move-object/from16 v4, v51

    invoke-virtual {v0, v4}, LJ/p;->m(LD2/a;)V

    goto :goto_17

    :cond_20
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    :goto_17
    invoke-static {v1, v0, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v1, v45

    invoke-static {v1, v0, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v0, LJ/p;->O:Z

    if-nez v1, :cond_21

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v1, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_22

    :cond_21
    move-object/from16 v1, v70

    invoke-static {v9, v0, v9, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_22
    invoke-static {v3, v0, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-virtual {v14}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v4

    move-object/from16 v1, v72

    iget-object v3, v1, LW1/b;->k:LD0/J;

    sget-object v55, LI0/y;->j:LI0/y;

    const/16 v62, 0x0

    const/16 v63, 0x0

    const-wide/16 v51, 0x0

    const-wide/16 v53, 0x0

    const/16 v56, 0x0

    const/16 v57, 0x0

    const-wide/16 v58, 0x0

    const-wide/16 v60, 0x0

    const v64, 0xfffffb

    move-object/from16 v50, v3

    invoke-static/range {v50 .. v64}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v24

    if-eqz v34, :cond_23

    move-object/from16 v3, v71

    iget-wide v8, v3, LW1/a;->h:J

    :goto_18
    move-wide/from16 v40, v8

    goto :goto_19

    :cond_23
    move-object/from16 v3, v71

    iget-wide v8, v3, LW1/a;->b:J

    goto :goto_18

    :goto_19
    const/16 v23, 0x0

    const/16 v26, 0x0

    const/4 v5, 0x0

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    const/16 v16, 0x0

    move-object/from16 v34, v11

    move-object/from16 v11, v16

    move/from16 v45, v12

    move-object/from16 v12, v16

    const-wide/16 v16, 0x0

    move-object/from16 v73, v13

    move-object/from16 v47, v14

    move-wide/from16 v13, v16

    const/16 v16, 0x0

    move/from16 v74, v15

    move-object/from16 v15, v16

    const-wide/16 v17, 0x0

    const/16 v19, 0x2

    const/16 v20, 0x0

    const/16 v21, 0x1

    const/16 v22, 0x0

    const/16 v27, 0xc30

    const v28, 0xd7fa

    const/16 v43, 0x4

    move-wide/from16 v6, v40

    move-object/from16 v25, p5

    invoke-static/range {v4 .. v28}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual/range {v47 .. v47}, Lcom/ar/music/app/data/Track;->getArtistLineDisplay()Ljava/lang/String;

    move-result-object v4

    const-wide/high16 v5, 0x4027000000000000L    # 11.5

    invoke-static {v5, v6}, Lp3/l;->L(D)J

    move-result-wide v10

    const/16 v19, 0x0

    const/16 v20, 0x0

    iget-object v7, v1, LW1/b;->k:LD0/J;

    const-wide/16 v8, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const-wide/16 v17, 0x0

    const v21, 0xfffffd

    invoke-static/range {v7 .. v21}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v24

    iget-wide v6, v3, LW1/a;->c:J

    const/16 v23, 0x0

    const/16 v26, 0x0

    const/4 v5, 0x0

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const-wide/16 v17, 0x0

    const/16 v19, 0x2

    const/16 v20, 0x0

    const/16 v21, 0x1

    const/16 v22, 0x0

    const/16 v27, 0xc30

    const v28, 0xd7fa

    move-object/from16 v25, p5

    invoke-static/range {v4 .. v28}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v4, 0x1

    invoke-virtual {v0, v4}, LJ/p;->q(Z)V

    const v5, 0x364633e

    invoke-virtual {v0, v5}, LJ/p;->V(I)V

    if-nez v29, :cond_24

    invoke-virtual/range {v47 .. v47}, Lcom/ar/music/app/data/Track;->getDurationSec()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v5}, Lcom/ar/music/app/data/ModelsKt;->formatDuration(Ljava/lang/Number;)Ljava/lang/String;

    move-result-object v24

    invoke-static/range {v37 .. v38}, Lp3/l;->L(D)J

    move-result-wide v8

    const/16 v17, 0x0

    const/16 v18, 0x0

    iget-object v5, v1, LW1/b;->e:LD0/J;

    const-wide/16 v6, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const-wide/16 v15, 0x0

    const v19, 0xfffffd

    invoke-static/range {v5 .. v19}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v25

    move-object/from16 v15, v73

    move/from16 v6, v74

    const/4 v5, 0x0

    const/4 v13, 0x2

    invoke-static {v15, v6, v5, v13}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v5

    const/16 v23, 0x0

    const/16 v26, 0x30

    iget-wide v6, v3, LW1/a;->d:J

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v16, 0x0

    move-wide/from16 v13, v16

    const/16 v16, 0x0

    move-object/from16 v37, v15

    move-object/from16 v15, v16

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v27, 0x0

    const v28, 0xfff8

    move-object/from16 v4, v24

    move-object/from16 v24, v25

    move-object/from16 v25, p5

    invoke-static/range {v4 .. v28}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    :goto_1a
    const/4 v15, 0x0

    goto :goto_1b

    :cond_24
    move-object/from16 v37, v73

    goto :goto_1a

    :goto_1b
    invoke-virtual {v0, v15}, LJ/p;->q(Z)V

    sget-object v4, LE1/b;->d:Li0/f;

    if-eqz v4, :cond_25

    goto/16 :goto_1c

    :cond_25
    new-instance v4, Li0/e;

    const-wide/16 v22, 0x0

    const/16 v26, 0x60

    const-string v17, "Rounded.KeyboardArrowUp"

    const/high16 v18, 0x41c00000    # 24.0f

    const/high16 v19, 0x41c00000    # 24.0f

    const/high16 v20, 0x41c00000    # 24.0f

    const/high16 v21, 0x41c00000    # 24.0f

    const/16 v24, 0x0

    const/16 v25, 0x0

    move-object/from16 v16, v4

    invoke-direct/range {v16 .. v26}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v5, Li0/G;->a:I

    new-instance v5, Lc0/S;

    sget-wide v6, Lc0/u;->b:J

    invoke-direct {v5, v6, v7}, Lc0/S;-><init>(J)V

    new-instance v6, LE2/z;

    const/4 v7, 0x3

    invoke-direct {v6, v7, v15}, LE2/z;-><init>(IZ)V

    const v7, 0x4101eb85    # 8.12f

    const v8, 0x416b5c29    # 14.71f

    invoke-virtual {v6, v7, v8}, LE2/z;->m(FF)V

    const/high16 v7, 0x41400000    # 12.0f

    const v8, 0x412d47ae    # 10.83f

    invoke-virtual {v6, v7, v8}, LE2/z;->k(FF)V

    const v7, 0x407851ec    # 3.88f

    invoke-virtual {v6, v7, v7}, LE2/z;->l(FF)V

    const v13, 0x3fb47ae1    # 1.41f

    const/4 v14, 0x0

    const v9, 0x3ec7ae14    # 0.39f

    const v10, 0x3ec7ae14    # 0.39f

    const v11, 0x3f828f5c    # 1.02f

    const v12, 0x3ec7ae14    # 0.39f

    move-object v8, v6

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const/4 v13, 0x0

    const v14, -0x404b851f    # -1.41f

    const v10, -0x413851ec    # -0.39f

    const v11, 0x3ec7ae14    # 0.39f

    const v12, -0x407d70a4    # -1.02f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v7, 0x414b3333    # 12.7f

    const v8, 0x410b5c29    # 8.71f

    invoke-virtual {v6, v7, v8}, LE2/z;->k(FF)V

    const v13, -0x404b851f    # -1.41f

    const/4 v14, 0x0

    const v9, -0x413851ec    # -0.39f

    const v11, -0x407d70a4    # -1.02f

    const v12, -0x413851ec    # -0.39f

    move-object v8, v6

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v7, 0x40d66666    # 6.7f

    const v8, 0x4154cccd    # 13.3f

    invoke-virtual {v6, v7, v8}, LE2/z;->k(FF)V

    const/4 v13, 0x0

    const v14, 0x3fb47ae1    # 1.41f

    const v10, 0x3ec7ae14    # 0.39f

    const v11, -0x413851ec    # -0.39f

    const v12, 0x3f828f5c    # 1.02f

    move-object v8, v6

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v13, 0x3fb5c28f    # 1.42f

    const/4 v14, 0x0

    const v9, 0x3ec7ae14    # 0.39f

    const v10, 0x3ec28f5c    # 0.38f

    const v11, 0x3f83d70a    # 1.03f

    const v12, 0x3ec7ae14    # 0.39f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v6}, LE2/z;->f()V

    iget-object v6, v6, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v4, v6, v5}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v4}, Li0/e;->b()Li0/f;

    move-result-object v4

    sput-object v4, LE1/b;->d:Li0/f;

    :goto_1c
    const/16 v5, 0x1a

    int-to-float v14, v5

    const/16 v5, 0x11

    int-to-float v13, v5

    move/from16 v12, v42

    if-lez v12, :cond_26

    const/4 v9, 0x1

    goto :goto_1d

    :cond_26
    move v9, v15

    :goto_1d
    const v5, 0x3648a95

    invoke-virtual {v0, v5}, LJ/p;->V(I)V

    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v0, v12}, LJ/p;->e(I)Z

    move-result v6

    or-int/2addr v5, v6

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v11, v46

    if-nez v5, :cond_28

    if-ne v6, v11, :cond_27

    goto :goto_1e

    :cond_27
    const/4 v10, 0x1

    goto :goto_1f

    :cond_28
    :goto_1e
    new-instance v6, LV1/j3;

    const/4 v10, 0x1

    invoke-direct {v6, v2, v12, v10}, LV1/j3;-><init>(LV1/S2;II)V

    invoke-virtual {v0, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_1f
    move-object v5, v6

    check-cast v5, LD2/a;

    invoke-virtual {v0, v15}, LJ/p;->q(Z)V

    new-instance v8, Lc0/u;

    iget-wide v6, v3, LW1/a;->d:J

    invoke-direct {v8, v6, v7}, Lc0/u;-><init>(J)V

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const-string v19, "Move up"

    const v20, 0x30d80c00

    const/16 v21, 0x14

    move-wide/from16 v75, v6

    move-object/from16 v6, v18

    move-object/from16 v7, v19

    move-object/from16 v18, v8

    move/from16 v8, v16

    move v10, v14

    move-object/from16 v77, v11

    move v11, v13

    move/from16 v78, v12

    move-object/from16 v12, v18

    move/from16 v18, v13

    move/from16 v13, v17

    move/from16 v17, v14

    move-object/from16 v14, p5

    move/from16 v15, v20

    move/from16 v16, v21

    invoke-static/range {v4 .. v16}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    invoke-static {}, Lp3/l;->F()Li0/f;

    move-result-object v4

    invoke-static/range {v30 .. v30}, Lr2/m;->t(Ljava/util/List;)I

    move-result v5

    move/from16 v15, v78

    if-ge v15, v5, :cond_29

    const/4 v9, 0x1

    goto :goto_20

    :cond_29
    const/4 v9, 0x0

    :goto_20
    const v5, 0x364be15

    invoke-virtual {v0, v5}, LJ/p;->V(I)V

    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v0, v15}, LJ/p;->e(I)Z

    move-result v6

    or-int/2addr v5, v6

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v14, v77

    if-nez v5, :cond_2b

    if-ne v6, v14, :cond_2a

    goto :goto_21

    :cond_2a
    const/4 v13, 0x2

    goto :goto_22

    :cond_2b
    :goto_21
    new-instance v6, LV1/j3;

    const/4 v13, 0x2

    invoke-direct {v6, v2, v15, v13}, LV1/j3;-><init>(LV1/S2;II)V

    invoke-virtual {v0, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_22
    move-object v5, v6

    check-cast v5, LD2/a;

    const/4 v12, 0x0

    invoke-virtual {v0, v12}, LJ/p;->q(Z)V

    new-instance v11, Lc0/u;

    move-wide/from16 v7, v75

    invoke-direct {v11, v7, v8}, Lc0/u;-><init>(J)V

    const/4 v10, 0x0

    const/16 v16, 0x0

    const/4 v6, 0x0

    const-string v19, "Move down"

    const v20, 0x30d80c00

    const/16 v21, 0x14

    move-wide/from16 v79, v7

    move-object/from16 v7, v19

    move v8, v10

    move/from16 v10, v17

    move-object/from16 v17, v11

    move/from16 v11, v18

    move-object/from16 v12, v17

    move/from16 v17, v13

    move/from16 v13, v16

    move-object/from16 v81, v14

    move-object/from16 v14, p5

    move/from16 v82, v15

    move/from16 v15, v20

    move/from16 v16, v21

    invoke-static/range {v4 .. v16}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    invoke-static {}, LE1/b;->N()Li0/f;

    move-result-object v4

    const/16 v5, 0x1e

    int-to-float v10, v5

    const/16 v5, 0x12

    int-to-float v11, v5

    invoke-virtual/range {v47 .. v47}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "More options for "

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    const v5, 0x364f2a6

    invoke-virtual {v0, v5}, LJ/p;->V(I)V

    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    move-object/from16 v6, v47

    invoke-virtual {v0, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v5, v8

    move/from16 v9, v82

    invoke-virtual {v0, v9}, LJ/p;->e(I)Z

    move-result v8

    or-int/2addr v5, v8

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v5, :cond_2c

    move-object/from16 v5, v81

    if-ne v8, v5, :cond_2d

    :cond_2c
    new-instance v8, LV1/Y2;

    invoke-direct {v8, v2, v6, v9}, LV1/Y2;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;I)V

    invoke-virtual {v0, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_2d
    move-object v5, v8

    check-cast v5, LD2/a;

    const/4 v15, 0x0

    invoke-virtual {v0, v15}, LJ/p;->q(Z)V

    new-instance v12, Lc0/u;

    move-wide/from16 v8, v79

    invoke-direct {v12, v8, v9}, Lc0/u;-><init>(J)V

    const/4 v9, 0x0

    const/4 v13, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/high16 v16, 0x30d80000

    const/16 v18, 0x34

    move-object/from16 v14, p5

    move/from16 v15, v16

    move/from16 v16, v18

    invoke-static/range {v4 .. v16}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    const/4 v4, 0x1

    invoke-virtual {v0, v4}, LJ/p;->q(Z)V

    :goto_23
    move-object v10, v1

    move-object v13, v3

    move v5, v4

    move/from16 v8, v17

    move/from16 v4, v33

    move-object/from16 v15, v34

    move/from16 v11, v35

    move-object/from16 v14, v37

    move/from16 v12, v39

    move/from16 v6, v43

    move/from16 v7, v44

    const/4 v9, 0x0

    move-object/from16 v1, p0

    move-object/from16 v3, p2

    goto/16 :goto_9

    :cond_2e
    invoke-static {}, Lr2/m;->x()V

    const/4 v0, 0x0

    throw v0

    :cond_2f
    move v4, v5

    move v1, v9

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    :goto_24
    invoke-virtual {v0, v4}, LJ/p;->q(Z)V

    move/from16 v4, v29

    move/from16 v5, v31

    :goto_25
    invoke-virtual/range {p5 .. p5}, LJ/p;->u()LJ/s0;

    move-result-object v8

    if-eqz v8, :cond_30

    new-instance v9, LV1/Z2;

    move-object v0, v9

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v6, p6

    move/from16 v7, p7

    invoke-direct/range {v0 .. v7}, LV1/Z2;-><init>(LV1/j4;LV1/S2;LV/q;ZIII)V

    iput-object v9, v8, LJ/s0;->d:LD2/e;

    :cond_30
    return-void
.end method

.method public static final n(LV1/j4;LV1/S2;LJ/p;I)V
    .locals 24

    move-object/from16 v7, p0

    move-object/from16 v8, p1

    move-object/from16 v15, p2

    move/from16 v14, p3

    const-string v0, "state"

    invoke-static {v0, v7}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "vm"

    invoke-static {v0, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, -0x18f0d32f

    invoke-virtual {v15, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v14, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v15, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v14

    goto :goto_1

    :cond_1
    move v0, v14

    :goto_1
    and-int/lit8 v1, v14, 0x30

    if-nez v1, :cond_3

    invoke-virtual {v15, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit8 v0, v0, 0x13

    const/16 v1, 0x12

    if-ne v0, v1, :cond_5

    invoke-virtual/range {p2 .. p2}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    move v3, v14

    move-object v0, v15

    goto/16 :goto_5

    :cond_5
    :goto_3
    sget-object v0, LW1/c;->c:LJ/Y0;

    invoke-virtual {v15, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, LW1/a;

    sget-object v0, LW1/c;->d:LJ/Y0;

    invoke-virtual {v15, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, LW1/b;

    const v0, -0x35109f5a    # -7843923.0f

    invoke-virtual {v15, v0}, LJ/p;->V(I)V

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, LJ/l;->a:LJ/W;

    sget-object v3, LJ/W;->i:LJ/W;

    if-ne v0, v1, :cond_6

    const-string v0, "queue"

    invoke-static {v0, v3}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    invoke-virtual {v15, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_6
    move-object v5, v0

    check-cast v5, LJ/c0;

    const/4 v0, 0x0

    const v6, -0x351097bc    # -7844898.0f

    invoke-static {v15, v0, v6}, LB/j;->f(LJ/p;ZI)Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v1, :cond_7

    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v6, v3}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v6

    invoke-virtual {v15, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_7
    check-cast v6, LJ/c0;

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    const v3, -0x35109164    # -7845710.0f

    invoke-virtual {v15, v3}, LJ/p;->V(I)V

    invoke-virtual {v15, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    if-nez v3, :cond_8

    if-ne v9, v1, :cond_9

    :cond_8
    new-instance v9, LV1/c1;

    const/16 v3, 0x17

    invoke-direct {v9, v8, v3}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v15, v9}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_9
    check-cast v9, LD2/a;

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    const/4 v13, 0x1

    invoke-static {v0, v9, v15, v0, v13}, Lp3/l;->c(ZLD2/a;LJ/p;II)V

    sget-object v3, LV/n;->a:LV/n;

    iget-wide v9, v2, LW1/a;->u:J

    sget-object v11, Lc0/p;->a:LI0/E;

    sget-object v12, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    invoke-static {v12, v9, v10, v11}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v16

    const v9, -0x35107db7    # -7848228.5f

    invoke-virtual {v15, v9}, LJ/p;->V(I)V

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    if-ne v9, v1, :cond_a

    new-instance v9, Ls/i;

    invoke-direct {v9}, Ls/i;-><init>()V

    invoke-virtual {v15, v9}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_a
    move-object/from16 v17, v9

    check-cast v17, Ls/i;

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    const v9, -0x35107644

    invoke-virtual {v15, v9}, LJ/p;->V(I)V

    invoke-virtual {v15, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v9, :cond_b

    if-ne v10, v1, :cond_c

    :cond_b
    new-instance v10, LV1/c1;

    const/16 v9, 0x18

    invoke-direct {v10, v8, v9}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v15, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_c
    move-object/from16 v20, v10

    check-cast v20, LD2/a;

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x1c

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/a;->e(LV/q;Ls/i;Lp/Z;ZLD2/a;I)LV/q;

    move-result-object v9

    sget-object v10, LV/b;->k:LV/i;

    invoke-static {v10, v0}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v10

    iget v11, v15, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v12

    invoke-static {v15, v9}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v9

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v13, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v0, v15, LJ/p;->O:Z

    if-eqz v0, :cond_d

    invoke-virtual {v15, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_4

    :cond_d
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_4
    sget-object v0, Lu0/j;->f:Lu0/h;

    invoke-static {v0, v15, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lu0/j;->e:Lu0/h;

    invoke-static {v0, v15, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lu0/j;->g:Lu0/h;

    iget-boolean v10, v15, LJ/p;->O:Z

    if-nez v10, :cond_e

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v10, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_f

    :cond_e
    invoke-static {v11, v15, v11, v0}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_f
    sget-object v0, Lu0/j;->d:Lu0/h;

    invoke-static {v0, v15, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v3, v0}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v0

    const/16 v3, 0x2a8

    int-to-float v3, v3

    invoke-static {v0, v3}, Landroidx/compose/foundation/layout/a;->y(LV/q;F)LV/q;

    move-result-object v0

    const v3, 0x3f51eb85    # 0.82f

    invoke-static {v0, v3}, Landroidx/compose/foundation/layout/a;->f(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v0}, Lt/b;->h(LV/q;)LV/q;

    move-result-object v18

    const v0, -0x488fdff8

    invoke-virtual {v15, v0}, LJ/p;->V(I)V

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_10

    new-instance v0, Ls/i;

    invoke-direct {v0}, Ls/i;-><init>()V

    invoke-virtual {v15, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_10
    move-object/from16 v19, v0

    check-cast v19, Ls/i;

    const v0, -0x488fd89c

    const/4 v3, 0x0

    invoke-static {v15, v3, v0}, LB/j;->f(LJ/p;ZI)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_11

    new-instance v0, LF1/e;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, LF1/e;-><init>(I)V

    invoke-virtual {v15, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_11
    move-object/from16 v22, v0

    check-cast v22, LD2/a;

    const/4 v0, 0x0

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v23, 0x1c

    invoke-static/range {v18 .. v23}, Landroidx/compose/foundation/a;->e(LV/q;Ls/i;Lp/Z;ZLD2/a;I)LV/q;

    move-result-object v9

    const/16 v0, 0x22

    int-to-float v10, v0

    const/4 v0, 0x0

    int-to-float v0, v0

    new-instance v11, Lt/Z;

    invoke-direct {v11, v0, v0, v0, v0}, Lt/Z;-><init>(FFFF)V

    const/16 v0, 0x16

    int-to-float v12, v0

    new-instance v13, LV1/y3;

    move-object v0, v13

    move-object/from16 v1, p0

    move-object/from16 v3, p1

    invoke-direct/range {v0 .. v6}, LV1/y3;-><init>(LV1/j4;LW1/a;LV1/S2;LW1/b;LJ/c0;LJ/c0;)V

    const v0, -0x1b722798

    invoke-static {v0, v13, v15}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v0

    const/16 v17, 0x10

    const/4 v13, 0x0

    const v1, 0x30db0

    const/4 v2, 0x1

    move v3, v14

    move-object v14, v0

    move-object v0, v15

    move-object/from16 v15, p2

    move/from16 v16, v1

    invoke-static/range {v9 .. v17}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    invoke-virtual {v0, v2}, LJ/p;->q(Z)V

    :goto_5
    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v0

    if-eqz v0, :cond_12

    new-instance v1, LV1/g;

    const/16 v2, 0x11

    invoke-direct {v1, v7, v8, v3, v2}, LV1/g;-><init>(LV1/j4;LV1/S2;II)V

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_12
    return-void
.end method

.method public static final o(LV/q;LR/a;LJ/p;I)V
    .locals 7

    const v0, -0x7d7b3e30

    invoke-virtual {p2, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p3, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p2, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p3

    goto :goto_1

    :cond_1
    move v0, p3

    :goto_1
    and-int/lit8 v1, p3, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p2, p1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit8 v1, v0, 0x13

    const/16 v2, 0x12

    if-ne v1, v2, :cond_5

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {p2}, LJ/p;->Q()V

    goto :goto_5

    :cond_5
    :goto_3
    sget-object v1, LC/P;->a:LC/P;

    shr-int/lit8 v2, v0, 0x3

    and-int/lit8 v2, v2, 0xe

    or-int/lit16 v2, v2, 0x180

    shl-int/lit8 v0, v0, 0x3

    and-int/lit8 v0, v0, 0x70

    or-int/2addr v0, v2

    iget v2, p2, LJ/p;->P:I

    invoke-virtual {p2}, LJ/p;->n()LJ/n0;

    move-result-object v3

    invoke-static {p2, p0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    sget-object v5, Lu0/k;->c:Lu0/j;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, Lu0/j;->b:Lu0/i;

    shl-int/lit8 v0, v0, 0x6

    and-int/lit16 v0, v0, 0x380

    or-int/lit8 v0, v0, 0x6

    invoke-virtual {p2}, LJ/p;->Z()V

    iget-boolean v6, p2, LJ/p;->O:Z

    if-eqz v6, :cond_6

    invoke-virtual {p2, v5}, LJ/p;->m(LD2/a;)V

    goto :goto_4

    :cond_6
    invoke-virtual {p2}, LJ/p;->i0()V

    :goto_4
    sget-object v5, Lu0/j;->f:Lu0/h;

    invoke-static {v5, p2, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->e:Lu0/h;

    invoke-static {v1, p2, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->g:Lu0/h;

    iget-boolean v3, p2, LJ/p;->O:Z

    if-nez v3, :cond_7

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_8

    :cond_7
    invoke-static {v2, p2, v2, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_8
    sget-object v1, Lu0/j;->d:Lu0/h;

    invoke-static {v1, p2, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    shr-int/lit8 v0, v0, 0x6

    and-int/lit8 v0, v0, 0xe

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {p1, p2, v0}, LR/a;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v0, 0x1

    invoke-virtual {p2, v0}, LJ/p;->q(Z)V

    :goto_5
    invoke-virtual {p2}, LJ/p;->u()LJ/s0;

    move-result-object p2

    if-eqz p2, :cond_9

    new-instance v0, LC/Q;

    const/4 v1, 0x0

    invoke-direct {v0, p3, v1, p0, p1}, LC/Q;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    iput-object v0, p2, LJ/s0;->d:LD2/e;

    :cond_9
    return-void
.end method

.method public static final p(II)J
    .locals 4

    const/16 v0, 0x5d

    const-string v1, ", end: "

    if-ltz p0, :cond_1

    if-ltz p1, :cond_0

    int-to-long v0, p0

    const/16 p0, 0x20

    shl-long/2addr v0, p0

    int-to-long p0, p1

    const-wide v2, 0xffffffffL

    and-long/2addr p0, v2

    or-long/2addr p0, v0

    sget v0, LD0/I;->c:I

    return-wide p0

    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "end cannot be negative. [start: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "start cannot be negative. [start: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static final q(Lcom/ar/music/app/data/Track;FFFLV/q;LJ/p;I)V
    .locals 9

    const v0, 0x23b2427

    invoke-virtual {p5, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p6, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p5, p0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p6

    goto :goto_1

    :cond_1
    move v0, p6

    :goto_1
    and-int/lit8 v1, p6, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p5, p1}, LJ/p;->d(F)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, p6, 0x180

    if-nez v1, :cond_5

    invoke-virtual {p5, p2}, LJ/p;->d(F)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, p6, 0xc00

    if-nez v1, :cond_7

    invoke-virtual {p5, p3}, LJ/p;->d(F)Z

    move-result v1

    if-eqz v1, :cond_6

    const/16 v1, 0x800

    goto :goto_4

    :cond_6
    const/16 v1, 0x400

    :goto_4
    or-int/2addr v0, v1

    :cond_7
    and-int/lit16 v1, p6, 0x6000

    if-nez v1, :cond_9

    invoke-virtual {p5, p4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_8

    const/16 v1, 0x4000

    goto :goto_5

    :cond_8
    const/16 v1, 0x2000

    :goto_5
    or-int/2addr v0, v1

    :cond_9
    and-int/lit16 v1, v0, 0x2493

    const/16 v2, 0x2492

    if-ne v1, v2, :cond_b

    invoke-virtual {p5}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_a

    goto :goto_6

    :cond_a
    invoke-virtual {p5}, LJ/p;->Q()V

    goto :goto_7

    :cond_b
    :goto_6
    new-instance v1, LV1/A3;

    invoke-direct {v1, p1, p2, p3, p0}, LV1/A3;-><init>(FFFLcom/ar/music/app/data/Track;)V

    const v2, 0x62d3bd7d

    invoke-static {v2, v1, p5}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v6

    shr-int/lit8 v0, v0, 0xc

    and-int/lit8 v0, v0, 0xe

    or-int/lit16 v8, v0, 0xc00

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v3, p4

    move-object v7, p5

    invoke-static/range {v3 .. v8}, Lt/b;->a(LV/q;LV/d;ZLR/a;LJ/p;I)V

    :goto_7
    invoke-virtual {p5}, LJ/p;->u()LJ/s0;

    move-result-object p5

    if-eqz p5, :cond_c

    new-instance v7, LV1/g3;

    move-object v0, v7

    move-object v1, p0

    move v2, p1

    move v3, p2

    move v4, p3

    move-object v5, p4

    move v6, p6

    invoke-direct/range {v0 .. v6}, LV1/g3;-><init>(Lcom/ar/music/app/data/Track;FFFLV/q;I)V

    iput-object v7, p5, LJ/s0;->d:LD2/e;

    :cond_c
    return-void
.end method

.method public static final r(Lcom/ar/music/app/data/Track;LV/q;FLJ/p;I)V
    .locals 10

    const-string v0, "track"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, -0x1b000513

    invoke-virtual {p3, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p4, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p3, p0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p4

    goto :goto_1

    :cond_1
    move v0, p4

    :goto_1
    and-int/lit8 v1, p4, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p3, p1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, p4, 0x180

    if-nez v1, :cond_5

    invoke-virtual {p3, p2}, LJ/p;->d(F)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, v0, 0x93

    const/16 v2, 0x92

    if-ne v1, v2, :cond_7

    invoke-virtual {p3}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual {p3}, LJ/p;->Q()V

    goto :goto_5

    :cond_7
    :goto_4
    invoke-virtual {p0}, Lcom/ar/music/app/data/Track;->getArtStyle()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0}, Lcom/ar/music/app/data/Track;->getPalette()Lcom/ar/music/app/data/Palette;

    move-result-object v3

    invoke-virtual {p0}, Lcom/ar/music/app/data/Track;->getArtworkUrl()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v7

    shl-int/lit8 v1, v0, 0x3

    and-int/lit16 v1, v1, 0x380

    const v4, 0xe000

    shl-int/lit8 v0, v0, 0x6

    and-int/2addr v0, v4

    or-int v9, v1, v0

    move-object v4, p1

    move v6, p2

    move-object v8, p3

    invoke-static/range {v2 .. v9}, Lm0/d;->a(Ljava/lang/String;Lcom/ar/music/app/data/Palette;LV/q;Ljava/lang/String;FLjava/lang/String;LJ/p;I)V

    :goto_5
    invoke-virtual {p3}, LJ/p;->u()LJ/s0;

    move-result-object p3

    if-eqz p3, :cond_8

    new-instance v0, LV1/J;

    invoke-direct {v0, p0, p1, p2, p4}, LV1/J;-><init>(Lcom/ar/music/app/data/Track;LV/q;FI)V

    iput-object v0, p3, LJ/s0;->d:LD2/e;

    :cond_8
    return-void
.end method

.method public static final s(LV1/j4;LV1/S2;LV/q;ZLJ/p;I)V
    .locals 52

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p3

    move-object/from16 v0, p4

    move/from16 v15, p5

    const/4 v12, 0x1

    const/4 v11, 0x2

    const-string v5, "state"

    invoke-static {v5, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v5, "vm"

    invoke-static {v5, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v5, -0x1a77f78b

    invoke-virtual {v0, v5}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v5, v15, 0x6

    if-nez v5, :cond_1

    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    const/4 v5, 0x4

    goto :goto_0

    :cond_0
    move v5, v11

    :goto_0
    or-int/2addr v5, v15

    goto :goto_1

    :cond_1
    move v5, v15

    :goto_1
    and-int/lit8 v6, v15, 0x30

    if-nez v6, :cond_3

    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2

    const/16 v6, 0x20

    goto :goto_2

    :cond_2
    const/16 v6, 0x10

    :goto_2
    or-int/2addr v5, v6

    :cond_3
    and-int/lit16 v6, v15, 0x180

    if-nez v6, :cond_5

    invoke-virtual {v0, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    const/16 v6, 0x100

    goto :goto_3

    :cond_4
    const/16 v6, 0x80

    :goto_3
    or-int/2addr v5, v6

    :cond_5
    and-int/lit16 v6, v15, 0xc00

    if-nez v6, :cond_7

    invoke-virtual {v0, v4}, LJ/p;->h(Z)Z

    move-result v6

    if-eqz v6, :cond_6

    const/16 v6, 0x800

    goto :goto_4

    :cond_6
    const/16 v6, 0x400

    :goto_4
    or-int/2addr v5, v6

    :cond_7
    and-int/lit16 v5, v5, 0x493

    const/16 v6, 0x492

    if-ne v5, v6, :cond_9

    invoke-virtual/range {p4 .. p4}, LJ/p;->C()Z

    move-result v5

    if-nez v5, :cond_8

    goto :goto_5

    :cond_8
    invoke-virtual/range {p4 .. p4}, LJ/p;->Q()V

    goto/16 :goto_1e

    :cond_9
    :goto_5
    sget-object v5, LW1/c;->c:LJ/Y0;

    invoke-virtual {v0, v5}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v5

    move-object v9, v5

    check-cast v9, LW1/a;

    if-eqz v4, :cond_a

    const/16 v5, 0x38

    :goto_6
    int-to-float v5, v5

    move v8, v5

    goto :goto_7

    :cond_a
    const/16 v5, 0x40

    goto :goto_6

    :goto_7
    int-to-float v5, v11

    const/4 v6, 0x0

    invoke-static {v3, v6, v5, v12}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v5

    sget-object v6, LV/b;->n:LV/h;

    sget-object v7, Lt/i;->e:Lt/d;

    const/16 v11, 0x36

    invoke-static {v7, v6, v0, v11}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v6

    iget v7, v0, LJ/p;->P:I

    invoke-virtual/range {p4 .. p4}, LJ/p;->n()LJ/n0;

    move-result-object v11

    invoke-static {v0, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    sget-object v17, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v10, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p4 .. p4}, LJ/p;->Z()V

    iget-boolean v12, v0, LJ/p;->O:Z

    if-eqz v12, :cond_b

    invoke-virtual {v0, v10}, LJ/p;->m(LD2/a;)V

    goto :goto_8

    :cond_b
    invoke-virtual/range {p4 .. p4}, LJ/p;->i0()V

    :goto_8
    sget-object v12, Lu0/j;->f:Lu0/h;

    invoke-static {v12, v0, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->e:Lu0/h;

    invoke-static {v6, v0, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v11, Lu0/j;->g:Lu0/h;

    iget-boolean v13, v0, LJ/p;->O:Z

    if-nez v13, :cond_c

    invoke-virtual/range {p4 .. p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v13

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v13, v14}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_d

    :cond_c
    invoke-static {v7, v0, v7, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_d
    sget-object v14, Lu0/j;->d:Lu0/h;

    invoke-static {v14, v0, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lp3/d;->H()Li0/f;

    move-result-object v5

    const/16 v7, 0x28

    int-to-float v13, v7

    const/16 v7, 0x13

    int-to-float v7, v7

    move-object/from16 v21, v10

    iget-boolean v10, v1, LV1/j4;->J:Z

    if-eqz v10, :cond_e

    iget-wide v3, v9, LW1/a;->h:J

    goto :goto_9

    :cond_e
    iget-wide v3, v9, LW1/a;->c:J

    :goto_9
    if-eqz v10, :cond_f

    const-string v22, "Shuffle on"

    :goto_a
    move-object/from16 v23, v6

    goto :goto_b

    :cond_f
    const-string v22, "Shuffle off"

    goto :goto_a

    :goto_b
    const v6, -0x778e8526

    invoke-virtual {v0, v6}, LJ/p;->V(I)V

    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    move/from16 v24, v7

    invoke-virtual/range {p4 .. p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    move/from16 v25, v10

    sget-object v10, LJ/l;->a:LJ/W;

    if-nez v6, :cond_10

    if-ne v7, v10, :cond_11

    :cond_10
    new-instance v7, LV1/c1;

    const/16 v6, 0x1c

    invoke-direct {v7, v2, v6}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v0, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_11
    move-object v6, v7

    check-cast v6, LD2/a;

    const/4 v7, 0x0

    invoke-virtual {v0, v7}, LJ/p;->q(Z)V

    move-object/from16 v17, v10

    new-instance v10, Lc0/u;

    invoke-direct {v10, v3, v4}, Lc0/u;-><init>(J)V

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v26, 0x0

    const/high16 v27, 0xd80000

    const/16 v28, 0x34

    move-object/from16 v29, v23

    move/from16 v23, v24

    move/from16 v24, v7

    move-object/from16 v7, v26

    move/from16 v30, v8

    move-object/from16 v8, v22

    move-object/from16 v31, v9

    move v9, v3

    move-object/from16 v32, v17

    move-object/from16 v3, v21

    move/from16 v17, v25

    move-object/from16 v21, v10

    move v10, v4

    move-object v4, v11

    move v11, v13

    move-object/from16 v33, v12

    move/from16 v12, v23

    move/from16 v18, v13

    move-object/from16 v13, v21

    move-object/from16 v35, v14

    move/from16 v14, v17

    move-object/from16 v15, p4

    move/from16 v16, v27

    move/from16 v17, v28

    invoke-static/range {v5 .. v17}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    sget-object v5, LE1/b;->h:Li0/f;

    const v15, -0x4119999a    # -0.45f

    const/high16 v14, 0x41200000    # 10.0f

    const/high16 v13, 0x40c00000    # 6.0f

    const/high16 v12, -0x40800000    # -1.0f

    const/high16 v11, 0x40e00000    # 7.0f

    if-eqz v5, :cond_12

    goto/16 :goto_c

    :cond_12
    new-instance v5, Li0/e;

    const-wide/16 v43, 0x0

    const/16 v47, 0x60

    const-string v38, "Rounded.SkipPrevious"

    const/high16 v39, 0x41c00000    # 24.0f

    const/high16 v40, 0x41c00000    # 24.0f

    const/high16 v41, 0x41c00000    # 24.0f

    const/high16 v42, 0x41c00000    # 24.0f

    const/16 v45, 0x0

    const/16 v46, 0x0

    move-object/from16 v37, v5

    invoke-direct/range {v37 .. v47}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v6, Li0/G;->a:I

    new-instance v6, Lc0/S;

    sget-wide v7, Lc0/u;->b:J

    invoke-direct {v6, v7, v8}, Lc0/S;-><init>(J)V

    invoke-static {v11, v13}, LB/j;->d(FF)LE2/z;

    move-result-object v7

    const/high16 v24, 0x3f800000    # 1.0f

    const/high16 v25, 0x3f800000    # 1.0f

    const v20, 0x3f0ccccd    # 0.55f

    const/16 v21, 0x0

    const/high16 v22, 0x3f800000    # 1.0f

    const v23, 0x3ee66666    # 0.45f

    move-object/from16 v19, v7

    invoke-virtual/range {v19 .. v25}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v7, v14}, LE2/z;->r(F)V

    const/high16 v24, -0x40800000    # -1.0f

    const/16 v20, 0x0

    const v21, 0x3f0ccccd    # 0.55f

    const v22, -0x4119999a    # -0.45f

    const/high16 v23, 0x3f800000    # 1.0f

    invoke-virtual/range {v19 .. v25}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v7, v12, v15, v12, v12}, LE2/z;->o(FFFF)V

    invoke-virtual {v7, v13, v11}, LE2/z;->k(FF)V

    const/high16 v24, 0x3f800000    # 1.0f

    const/high16 v25, -0x40800000    # -1.0f

    const v21, -0x40f33333    # -0.55f

    const v22, 0x3ee66666    # 0.45f

    const/high16 v23, -0x40800000    # -1.0f

    invoke-virtual/range {v19 .. v25}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v7}, LE2/z;->f()V

    const v8, 0x412a8f5c    # 10.66f

    const v9, 0x414d1eb8    # 12.82f

    invoke-virtual {v7, v8, v9}, LE2/z;->m(FF)V

    const v8, 0x40b8a3d7    # 5.77f

    const v9, 0x40823d71    # 4.07f

    invoke-virtual {v7, v8, v9}, LE2/z;->l(FF)V

    const v24, 0x3fca3d71    # 1.58f

    const v25, -0x40ae147b    # -0.82f

    const v20, 0x3f28f5c3    # 0.66f

    const v21, 0x3ef0a3d7    # 0.47f

    const v22, 0x3fca3d71    # 1.58f

    const v23, -0x43dc28f6    # -0.01f

    invoke-virtual/range {v19 .. v25}, LE2/z;->h(FFFFFF)V

    const v8, 0x4190147b    # 18.01f

    const v10, 0x40fdc28f    # 7.93f

    invoke-virtual {v7, v8, v10}, LE2/z;->k(FF)V

    const v24, -0x4035c28f    # -1.58f

    const/16 v20, 0x0

    const v21, -0x40b0a3d7    # -0.81f

    const v22, -0x40970a3d    # -0.91f

    const v23, -0x405c28f6    # -1.28f

    invoke-virtual/range {v19 .. v25}, LE2/z;->h(FFFFFF)V

    const v8, -0x3f475c29    # -5.77f

    invoke-virtual {v7, v8, v9}, LE2/z;->l(FF)V

    const/16 v24, 0x0

    const v25, 0x3fd1eb85    # 1.64f

    const v20, -0x40ee147b    # -0.57f

    const v21, 0x3ecccccd    # 0.4f

    const v22, -0x40ee147b    # -0.57f

    const v23, 0x3f9eb852    # 1.24f

    invoke-virtual/range {v19 .. v25}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v7}, LE2/z;->f()V

    iget-object v7, v7, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v5, v7, v6}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v5}, Li0/e;->b()Li0/f;

    move-result-object v5

    sput-object v5, LE1/b;->h:Li0/f;

    :goto_c
    const/16 v6, 0x2e

    int-to-float v10, v6

    const/16 v6, 0x1b

    int-to-float v9, v6

    move-object/from16 v8, v31

    iget-wide v6, v8, LW1/a;->b:J

    const v11, -0x778e580b

    invoke-virtual {v0, v11}, LJ/p;->V(I)V

    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v11

    invoke-virtual/range {p4 .. p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v11, :cond_13

    move-object/from16 v11, v32

    if-ne v12, v11, :cond_14

    goto :goto_d

    :cond_13
    move-object/from16 v11, v32

    :goto_d
    new-instance v12, LV1/c1;

    const/16 v13, 0x1d

    invoke-direct {v12, v2, v13}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v0, v12}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_14
    check-cast v12, LD2/a;

    const/4 v13, 0x0

    invoke-virtual {v0, v13}, LJ/p;->q(Z)V

    new-instance v13, Lc0/u;

    invoke-direct {v13, v6, v7}, Lc0/u;-><init>(J)V

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/4 v7, 0x0

    const-string v22, "Previous track"

    const/16 v23, 0x0

    const v24, 0x30d80c00

    const/16 v25, 0x34

    move-object v6, v12

    move-object v12, v8

    move-object/from16 v8, v22

    move/from16 v22, v9

    move/from16 v9, v23

    move/from16 v23, v10

    move/from16 v10, v20

    move-object/from16 v48, v11

    move/from16 v11, v23

    move-object/from16 v49, v12

    move/from16 v12, v22

    move/from16 v14, v21

    move-object/from16 v15, p4

    move/from16 v16, v24

    move/from16 v17, v25

    invoke-static/range {v5 .. v17}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    sget-object v5, LV/n;->a:LV/n;

    move/from16 v6, v30

    invoke-static {v5, v6}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v7

    const/16 v8, 0xc

    int-to-float v8, v8

    sget-object v9, Lx/e;->a:Lx/d;

    const/16 v10, 0x18

    invoke-static {v7, v8, v9, v10}, La/a;->z0(LV/q;FLx/d;I)LV/q;

    move-result-object v7

    invoke-static {v7, v9}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v7

    new-instance v8, Lc0/u;

    move-object/from16 v15, v49

    iget-wide v13, v15, LW1/a;->h:J

    invoke-direct {v8, v13, v14}, Lc0/u;-><init>(J)V

    new-instance v10, Lc0/u;

    iget-wide v11, v15, LW1/a;->i:J

    invoke-direct {v10, v11, v12}, Lc0/u;-><init>(J)V

    filled-new-array {v8, v10}, [Lc0/u;

    move-result-object v8

    invoke-static {v8}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v38

    new-instance v8, Lc0/C;

    const-wide/16 v40, 0x0

    const/16 v44, 0x0

    const/16 v39, 0x0

    const-wide v42, 0x7f8000007f800000L    # 1.404448428688076E306

    move-object/from16 v37, v8

    invoke-direct/range {v37 .. v44}, Lc0/C;-><init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V

    invoke-static {v7, v8}, Landroidx/compose/foundation/a;->a(LV/q;Lc0/N;)LV/q;

    move-result-object v7

    const/4 v12, 0x1

    int-to-float v8, v12

    sget-wide v10, Lc0/u;->d:J

    const/high16 v12, 0x3e800000    # 0.25f

    move-wide/from16 v16, v13

    invoke-static {v12, v10, v11}, Lc0/u;->c(FJ)J

    move-result-wide v12

    invoke-static {v7, v8, v12, v13, v9}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v37

    const v7, -0x778e1409

    invoke-virtual {v0, v7}, LJ/p;->V(I)V

    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    invoke-virtual/range {p4 .. p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    move-object/from16 v14, v48

    if-nez v7, :cond_16

    if-ne v8, v14, :cond_15

    goto :goto_e

    :cond_15
    const/4 v13, 0x0

    goto :goto_f

    :cond_16
    :goto_e
    new-instance v8, LV1/h3;

    const/4 v13, 0x0

    invoke-direct {v8, v2, v13}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v0, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_f
    move-object/from16 v41, v8

    check-cast v41, LD2/a;

    invoke-virtual {v0, v13}, LJ/p;->q(Z)V

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v38, 0x0

    const/16 v42, 0x7

    invoke-static/range {v37 .. v42}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v7

    sget-object v8, LV/b;->h:LV/i;

    invoke-static {v8, v13}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v8

    iget v9, v0, LJ/p;->P:I

    invoke-virtual/range {p4 .. p4}, LJ/p;->n()LJ/n0;

    move-result-object v12

    invoke-static {v0, v7}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v7

    invoke-virtual/range {p4 .. p4}, LJ/p;->Z()V

    iget-boolean v13, v0, LJ/p;->O:Z

    if-eqz v13, :cond_17

    invoke-virtual {v0, v3}, LJ/p;->m(LD2/a;)V

    :goto_10
    move-object/from16 v3, v33

    goto :goto_11

    :cond_17
    invoke-virtual/range {p4 .. p4}, LJ/p;->i0()V

    goto :goto_10

    :goto_11
    invoke-static {v3, v0, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v3, v29

    invoke-static {v3, v0, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v0, LJ/p;->O:Z

    if-nez v3, :cond_19

    invoke-virtual/range {p4 .. p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v3, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_18

    goto :goto_13

    :cond_18
    :goto_12
    move-object/from16 v3, v35

    goto :goto_14

    :cond_19
    :goto_13
    invoke-static {v9, v0, v9, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_12

    :goto_14
    invoke-static {v3, v0, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v1, LV1/j4;->F:Z

    if-eqz v3, :cond_1a

    invoke-static {}, Lp3/d;->F()Li0/f;

    move-result-object v4

    goto :goto_15

    :cond_1a
    invoke-static {}, La/a;->n0()Li0/f;

    move-result-object v4

    :goto_15
    if-eqz v3, :cond_1b

    const-string v3, "Pause"

    goto :goto_16

    :cond_1b
    const-string v3, "Play"

    :goto_16
    const/high16 v7, 0x3f000000    # 0.5f

    mul-float v8, v6, v7

    invoke-static {v5, v8}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v7

    const/16 v12, 0xc00

    move-object v5, v4

    move-object v6, v3

    move-wide v8, v10

    move-object/from16 v10, p4

    move v11, v12

    invoke-static/range {v5 .. v11}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    const/4 v3, 0x1

    invoke-virtual {v0, v3}, LJ/p;->q(Z)V

    invoke-static {}, Lp3/l;->K()Li0/f;

    move-result-object v5

    const v3, -0x778dd8af

    invoke-virtual {v0, v3}, LJ/p;->V(I)V

    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual/range {p4 .. p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_1d

    if-ne v4, v14, :cond_1c

    goto :goto_17

    :cond_1c
    const/4 v3, 0x1

    goto :goto_18

    :cond_1d
    :goto_17
    new-instance v4, LV1/h3;

    const/4 v3, 0x1

    invoke-direct {v4, v2, v3}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v0, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_18
    move-object v6, v4

    check-cast v6, LD2/a;

    const/4 v4, 0x0

    invoke-virtual {v0, v4}, LJ/p;->q(Z)V

    new-instance v13, Lc0/u;

    iget-wide v7, v15, LW1/a;->b:J

    invoke-direct {v13, v7, v8}, Lc0/u;-><init>(J)V

    const/4 v10, 0x0

    const/16 v19, 0x0

    const/4 v7, 0x0

    const-string v8, "Next track"

    const/4 v9, 0x0

    const v20, 0x30d80c00

    const/16 v21, 0x34

    move/from16 v11, v23

    move/from16 v12, v22

    move-wide/from16 v22, v16

    move-object/from16 v50, v14

    move/from16 v14, v19

    move-object/from16 v51, v15

    move-object/from16 v15, p4

    move/from16 v16, v20

    move/from16 v17, v21

    invoke-static/range {v5 .. v17}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    iget-object v5, v1, LV1/j4;->K:Ljava/lang/String;

    const-string v6, "one"

    invoke-static {v5, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    const v15, 0x3fe51eb8    # 1.79f

    const/high16 v3, 0x3f800000    # 1.0f

    const/high16 v8, 0x40a00000    # 5.0f

    const/high16 v9, 0x41880000    # 17.0f

    const v10, 0x40328f5c    # 2.79f

    const v11, -0x3fcd70a4    # -2.79f

    if-eqz v7, :cond_1f

    sget-object v7, La/a;->j:Li0/f;

    if-eqz v7, :cond_1e

    goto/16 :goto_19

    :cond_1e
    new-instance v7, Li0/e;

    const-wide/16 v43, 0x0

    const/16 v47, 0x60

    const-string v38, "Rounded.RepeatOne"

    const/high16 v39, 0x41c00000    # 24.0f

    const/high16 v40, 0x41c00000    # 24.0f

    const/high16 v41, 0x41c00000    # 24.0f

    const/high16 v42, 0x41c00000    # 24.0f

    const/16 v45, 0x0

    const/16 v46, 0x0

    move-object/from16 v37, v7

    invoke-direct/range {v37 .. v47}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v21, Li0/G;->a:I

    new-instance v12, Lc0/S;

    sget-wide v13, Lc0/u;->b:J

    invoke-direct {v12, v13, v14}, Lc0/S;-><init>(J)V

    new-instance v13, LE2/z;

    const/4 v14, 0x3

    invoke-direct {v13, v14, v4}, LE2/z;-><init>(IZ)V

    const/high16 v14, 0x40e00000    # 7.0f

    invoke-virtual {v13, v14, v14}, LE2/z;->m(FF)V

    const/high16 v4, 0x41200000    # 10.0f

    invoke-virtual {v13, v4}, LE2/z;->j(F)V

    invoke-virtual {v13, v15}, LE2/z;->r(F)V

    const/16 v27, 0x0

    const v28, 0x3ee66666    # 0.45f

    const v29, 0x3f0a3d71    # 0.54f

    const v30, 0x3f2b851f    # 0.67f

    const v31, 0x3f59999a    # 0.85f

    const v32, 0x3eb33333    # 0.35f

    move-object/from16 v26, v13

    invoke-virtual/range {v26 .. v32}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v13, v10, v11}, LE2/z;->l(FF)V

    const v27, 0x3e4ccccd    # 0.2f

    const v28, -0x41b33333    # -0.2f

    const v29, 0x3e4ccccd    # 0.2f

    const v30, -0x40fd70a4    # -0.51f

    const/16 v31, 0x0

    const v32, -0x40ca3d71    # -0.71f

    invoke-virtual/range {v26 .. v32}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v13, v11, v11}, LE2/z;->l(FF)V

    const v27, -0x416147ae    # -0.31f

    const v28, -0x416147ae    # -0.31f

    const v29, -0x40a66666    # -0.85f

    const v30, -0x4247ae14    # -0.09f

    const v31, -0x40a66666    # -0.85f

    const v32, 0x3eb851ec    # 0.36f

    invoke-virtual/range {v26 .. v32}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v13, v9, v8}, LE2/z;->k(FF)V

    const/high16 v4, 0x40c00000    # 6.0f

    invoke-virtual {v13, v4, v8}, LE2/z;->k(FF)V

    const v27, -0x40f33333    # -0.55f

    const/16 v28, 0x0

    const/high16 v29, -0x40800000    # -1.0f

    const v30, 0x3ee66666    # 0.45f

    const/high16 v31, -0x40800000    # -1.0f

    const/high16 v32, 0x3f800000    # 1.0f

    invoke-virtual/range {v26 .. v32}, LE2/z;->h(FFFFFF)V

    const/high16 v4, 0x40800000    # 4.0f

    invoke-virtual {v13, v4}, LE2/z;->r(F)V

    const/16 v27, 0x0

    const v28, 0x3f0ccccd    # 0.55f

    const v29, 0x3ee66666    # 0.45f

    const/high16 v30, 0x3f800000    # 1.0f

    const/high16 v31, 0x3f800000    # 1.0f

    invoke-virtual/range {v26 .. v32}, LE2/z;->h(FFFFFF)V

    const v4, -0x4119999a    # -0.45f

    const/high16 v8, -0x40800000    # -1.0f

    invoke-virtual {v13, v3, v4, v3, v8}, LE2/z;->o(FFFF)V

    invoke-virtual {v13, v14, v14}, LE2/z;->k(FF)V

    invoke-virtual {v13}, LE2/z;->f()V

    invoke-virtual {v13, v9, v9}, LE2/z;->m(FF)V

    invoke-virtual {v13, v14, v9}, LE2/z;->k(FF)V

    const v4, -0x401ae148    # -1.79f

    invoke-virtual {v13, v4}, LE2/z;->r(F)V

    const v28, -0x4119999a    # -0.45f

    const v29, -0x40f5c28f    # -0.54f

    const v30, -0x40d47ae1    # -0.67f

    const v31, -0x40a66666    # -0.85f

    const v32, -0x414ccccd    # -0.35f

    invoke-virtual/range {v26 .. v32}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v13, v11, v10}, LE2/z;->l(FF)V

    const v27, -0x41b33333    # -0.2f

    const v28, 0x3e4ccccd    # 0.2f

    const v29, -0x41b33333    # -0.2f

    const v30, 0x3f028f5c    # 0.51f

    const/16 v31, 0x0

    const v32, 0x3f35c28f    # 0.71f

    invoke-virtual/range {v26 .. v32}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v13, v10, v10}, LE2/z;->l(FF)V

    const v27, 0x3e9eb852    # 0.31f

    const v28, 0x3e9eb852    # 0.31f

    const v29, 0x3f59999a    # 0.85f

    const v30, 0x3db851ec    # 0.09f

    const v31, 0x3f59999a    # 0.85f

    const v32, -0x4147ae14    # -0.36f

    invoke-virtual/range {v26 .. v32}, LE2/z;->h(FFFFFF)V

    const/high16 v4, 0x41980000    # 19.0f

    invoke-virtual {v13, v14, v4}, LE2/z;->k(FF)V

    const/high16 v4, 0x41300000    # 11.0f

    invoke-virtual {v13, v4}, LE2/z;->j(F)V

    const v27, 0x3f0ccccd    # 0.55f

    const/16 v28, 0x0

    const/high16 v29, 0x3f800000    # 1.0f

    const v30, -0x4119999a    # -0.45f

    const/high16 v31, 0x3f800000    # 1.0f

    const/high16 v32, -0x40800000    # -1.0f

    invoke-virtual/range {v26 .. v32}, LE2/z;->h(FFFFFF)V

    const/high16 v4, -0x3f800000    # -4.0f

    invoke-virtual {v13, v4}, LE2/z;->r(F)V

    const/16 v27, 0x0

    const v28, -0x40f33333    # -0.55f

    const v29, -0x4119999a    # -0.45f

    const/high16 v30, -0x40800000    # -1.0f

    const/high16 v31, -0x40800000    # -1.0f

    invoke-virtual/range {v26 .. v32}, LE2/z;->h(FFFFFF)V

    const v4, 0x3ee66666    # 0.45f

    invoke-virtual {v13, v8, v4, v8, v3}, LE2/z;->o(FFFF)V

    const/high16 v3, 0x40400000    # 3.0f

    invoke-virtual {v13, v3}, LE2/z;->r(F)V

    invoke-virtual {v13}, LE2/z;->f()V

    const/high16 v3, 0x41640000    # 14.25f

    const/high16 v4, 0x41500000    # 13.0f

    invoke-virtual {v13, v4, v3}, LE2/z;->m(FF)V

    const v3, 0x411cf5c3    # 9.81f

    invoke-virtual {v13, v4, v3}, LE2/z;->k(FF)V

    const v28, -0x4119999a    # -0.45f

    const v29, -0x4147ae14    # -0.36f

    const v30, -0x40b0a3d7    # -0.81f

    const v31, -0x40b0a3d7    # -0.81f

    const v32, -0x40b0a3d7    # -0.81f

    invoke-virtual/range {v26 .. v32}, LE2/z;->h(FFFFFF)V

    const v27, -0x41fae148    # -0.13f

    const/16 v28, 0x0

    const/high16 v29, -0x41800000    # -0.25f

    const v30, 0x3cf5c28f    # 0.03f

    const v31, -0x4147ae14    # -0.36f

    const v32, 0x3db851ec    # 0.09f

    invoke-virtual/range {v26 .. v32}, LE2/z;->h(FFFFFF)V

    const v3, -0x404147ae    # -1.49f

    const v4, 0x3f3d70a4    # 0.74f

    invoke-virtual {v13, v3, v4}, LE2/z;->l(FF)V

    const v27, -0x41a8f5c3    # -0.21f

    const v28, 0x3dcccccd    # 0.1f

    const v29, -0x4151eb85    # -0.34f

    const v30, 0x3ea3d70a    # 0.32f

    const v31, -0x4151eb85    # -0.34f

    const v32, 0x3f0ccccd    # 0.55f

    invoke-virtual/range {v26 .. v32}, LE2/z;->h(FFFFFF)V

    const/16 v27, 0x0

    const v28, 0x3eae147b    # 0.34f

    const v29, 0x3e8f5c29    # 0.28f

    const v30, 0x3f1eb852    # 0.62f

    const v31, 0x3f1eb852    # 0.62f

    const v32, 0x3f1eb852    # 0.62f

    invoke-virtual/range {v26 .. v32}, LE2/z;->h(FFFFFF)V

    const v3, 0x3f6147ae    # 0.88f

    invoke-virtual {v13, v3}, LE2/z;->j(F)V

    const/high16 v3, 0x40500000    # 3.25f

    invoke-virtual {v13, v3}, LE2/z;->r(F)V

    const v28, 0x3ed1eb85    # 0.41f

    const v29, 0x3eae147b    # 0.34f

    const/high16 v30, 0x3f400000    # 0.75f

    const/high16 v31, 0x3f400000    # 0.75f

    const/high16 v32, 0x3f400000    # 0.75f

    invoke-virtual/range {v26 .. v32}, LE2/z;->h(FFFFFF)V

    const/high16 v3, 0x3f400000    # 0.75f

    const v4, -0x4151eb85    # -0.34f

    const/high16 v8, -0x40c00000    # -0.75f

    invoke-virtual {v13, v3, v4, v3, v8}, LE2/z;->o(FFFF)V

    invoke-virtual {v13}, LE2/z;->f()V

    iget-object v3, v13, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v7, v3, v12}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v7}, Li0/e;->b()Li0/f;

    move-result-object v7

    sput-object v7, La/a;->j:Li0/f;

    :goto_19
    move-object/from16 v27, v7

    goto/16 :goto_1a

    :cond_1f
    const/high16 v3, 0x40e00000    # 7.0f

    const/high16 v4, 0x41200000    # 10.0f

    const v7, -0x4119999a    # -0.45f

    const/high16 v12, 0x40c00000    # 6.0f

    const/high16 v13, -0x40800000    # -1.0f

    const/4 v14, 0x3

    sget-object v27, LG2/a;->h:Li0/f;

    if-eqz v27, :cond_20

    goto/16 :goto_1a

    :cond_20
    new-instance v7, Li0/e;

    const-wide/16 v40, 0x0

    const/16 v44, 0x60

    const-string v35, "Rounded.Repeat"

    const/high16 v36, 0x41c00000    # 24.0f

    const/high16 v37, 0x41c00000    # 24.0f

    const/high16 v38, 0x41c00000    # 24.0f

    const/high16 v39, 0x41c00000    # 24.0f

    const/16 v42, 0x0

    const/16 v43, 0x0

    move-object/from16 v34, v7

    invoke-direct/range {v34 .. v44}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v27, Li0/G;->a:I

    new-instance v13, Lc0/S;

    sget-wide v8, Lc0/u;->b:J

    invoke-direct {v13, v8, v9}, Lc0/S;-><init>(J)V

    new-instance v8, LE2/z;

    const/4 v9, 0x0

    invoke-direct {v8, v14, v9}, LE2/z;-><init>(IZ)V

    invoke-virtual {v8, v3, v3}, LE2/z;->m(FF)V

    invoke-virtual {v8, v4}, LE2/z;->j(F)V

    invoke-virtual {v8, v15}, LE2/z;->r(F)V

    const v39, 0x3f59999a    # 0.85f

    const v40, 0x3eb33333    # 0.35f

    const/16 v35, 0x0

    const v36, 0x3ee66666    # 0.45f

    const v37, 0x3f0a3d71    # 0.54f

    const v38, 0x3f2b851f    # 0.67f

    move-object/from16 v34, v8

    invoke-virtual/range {v34 .. v40}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v8, v10, v11}, LE2/z;->l(FF)V

    const/16 v39, 0x0

    const v40, -0x40ca3d71    # -0.71f

    const v35, 0x3e4ccccd    # 0.2f

    const v36, -0x41b33333    # -0.2f

    const v37, 0x3e4ccccd    # 0.2f

    const v38, -0x40fd70a4    # -0.51f

    invoke-virtual/range {v34 .. v40}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v8, v11, v11}, LE2/z;->l(FF)V

    const v39, -0x40a66666    # -0.85f

    const v40, 0x3eb851ec    # 0.36f

    const v35, -0x416147ae    # -0.31f

    const v36, -0x416147ae    # -0.31f

    const v37, -0x40a66666    # -0.85f

    const v38, -0x4247ae14    # -0.09f

    invoke-virtual/range {v34 .. v40}, LE2/z;->h(FFFFFF)V

    const/high16 v4, 0x40a00000    # 5.0f

    const/high16 v9, 0x41880000    # 17.0f

    invoke-virtual {v8, v9, v4}, LE2/z;->k(FF)V

    invoke-virtual {v8, v12, v4}, LE2/z;->k(FF)V

    const/high16 v39, -0x40800000    # -1.0f

    const/high16 v40, 0x3f800000    # 1.0f

    const v35, -0x40f33333    # -0.55f

    const/16 v36, 0x0

    const/high16 v37, -0x40800000    # -1.0f

    const v38, 0x3ee66666    # 0.45f

    invoke-virtual/range {v34 .. v40}, LE2/z;->h(FFFFFF)V

    const/high16 v4, 0x40800000    # 4.0f

    invoke-virtual {v8, v4}, LE2/z;->r(F)V

    const/high16 v39, 0x3f800000    # 1.0f

    const/16 v35, 0x0

    const v36, 0x3f0ccccd    # 0.55f

    const v37, 0x3ee66666    # 0.45f

    const/high16 v38, 0x3f800000    # 1.0f

    invoke-virtual/range {v34 .. v40}, LE2/z;->h(FFFFFF)V

    const v4, -0x4119999a    # -0.45f

    const/high16 v9, -0x40800000    # -1.0f

    const/high16 v12, 0x3f800000    # 1.0f

    invoke-virtual {v8, v12, v4, v12, v9}, LE2/z;->o(FFFF)V

    invoke-virtual {v8, v3, v3}, LE2/z;->k(FF)V

    invoke-virtual {v8}, LE2/z;->f()V

    const/high16 v4, 0x41880000    # 17.0f

    invoke-virtual {v8, v4, v4}, LE2/z;->m(FF)V

    invoke-virtual {v8, v3, v4}, LE2/z;->k(FF)V

    const v4, -0x401ae148    # -1.79f

    invoke-virtual {v8, v4}, LE2/z;->r(F)V

    const v39, -0x40a66666    # -0.85f

    const v40, -0x414ccccd    # -0.35f

    const v36, -0x4119999a    # -0.45f

    const v37, -0x40f5c28f    # -0.54f

    const v38, -0x40d47ae1    # -0.67f

    invoke-virtual/range {v34 .. v40}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v8, v11, v10}, LE2/z;->l(FF)V

    const/16 v39, 0x0

    const v40, 0x3f35c28f    # 0.71f

    const v35, -0x41b33333    # -0.2f

    const v36, 0x3e4ccccd    # 0.2f

    const v37, -0x41b33333    # -0.2f

    const v38, 0x3f028f5c    # 0.51f

    invoke-virtual/range {v34 .. v40}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v8, v10, v10}, LE2/z;->l(FF)V

    const v39, 0x3f59999a    # 0.85f

    const v40, -0x4147ae14    # -0.36f

    const v35, 0x3e9eb852    # 0.31f

    const v36, 0x3e9eb852    # 0.31f

    const v37, 0x3f59999a    # 0.85f

    const v38, 0x3db851ec    # 0.09f

    invoke-virtual/range {v34 .. v40}, LE2/z;->h(FFFFFF)V

    const/high16 v4, 0x41980000    # 19.0f

    invoke-virtual {v8, v3, v4}, LE2/z;->k(FF)V

    const/high16 v3, 0x41300000    # 11.0f

    invoke-virtual {v8, v3}, LE2/z;->j(F)V

    const/high16 v39, 0x3f800000    # 1.0f

    const/high16 v40, -0x40800000    # -1.0f

    const v35, 0x3f0ccccd    # 0.55f

    const/16 v36, 0x0

    const/high16 v37, 0x3f800000    # 1.0f

    const v38, -0x4119999a    # -0.45f

    invoke-virtual/range {v34 .. v40}, LE2/z;->h(FFFFFF)V

    const/high16 v3, -0x3f800000    # -4.0f

    invoke-virtual {v8, v3}, LE2/z;->r(F)V

    const/high16 v39, -0x40800000    # -1.0f

    const/16 v35, 0x0

    const v36, -0x40f33333    # -0.55f

    const v37, -0x4119999a    # -0.45f

    const/high16 v38, -0x40800000    # -1.0f

    invoke-virtual/range {v34 .. v40}, LE2/z;->h(FFFFFF)V

    const/high16 v3, -0x40800000    # -1.0f

    const v4, 0x3ee66666    # 0.45f

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-virtual {v8, v3, v4, v3, v9}, LE2/z;->o(FFFF)V

    const/high16 v3, 0x40400000    # 3.0f

    invoke-virtual {v8, v3}, LE2/z;->r(F)V

    invoke-virtual {v8}, LE2/z;->f()V

    iget-object v3, v8, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v7, v3, v13}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v7}, Li0/e;->b()Li0/f;

    move-result-object v27

    sput-object v27, LG2/a;->h:Li0/f;

    :goto_1a
    const/16 v3, 0x14

    int-to-float v12, v3

    const-string v3, "off"

    invoke-static {v5, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    const/4 v7, 0x1

    xor-int/lit8 v14, v4, 0x1

    invoke-static {v5, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_21

    move-wide/from16 v3, v22

    goto :goto_1b

    :cond_21
    move-object/from16 v3, v51

    iget-wide v3, v3, LW1/a;->c:J

    :goto_1b
    const-string v7, "all"

    invoke-static {v5, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_22

    const-string v5, "Repeat all"

    :goto_1c
    move-object v8, v5

    goto :goto_1d

    :cond_22
    invoke-static {v5, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_23

    const-string v5, "Repeat one"

    goto :goto_1c

    :cond_23
    const-string v5, "Repeat off"

    goto :goto_1c

    :goto_1d
    const v5, -0x778daee8

    invoke-virtual {v0, v5}, LJ/p;->V(I)V

    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual/range {p4 .. p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_24

    move-object/from16 v5, v50

    if-ne v6, v5, :cond_25

    :cond_24
    new-instance v6, LV1/h3;

    const/4 v5, 0x2

    invoke-direct {v6, v2, v5}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v0, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_25
    check-cast v6, LD2/a;

    const/4 v5, 0x0

    invoke-virtual {v0, v5}, LJ/p;->q(Z)V

    new-instance v13, Lc0/u;

    invoke-direct {v13, v3, v4}, Lc0/u;-><init>(J)V

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v7, 0x0

    const/high16 v16, 0xd80000

    const/16 v17, 0x34

    move-object/from16 v5, v27

    move/from16 v11, v18

    move-object/from16 v15, p4

    invoke-static/range {v5 .. v17}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    const/4 v3, 0x1

    invoke-virtual {v0, v3}, LJ/p;->q(Z)V

    :goto_1e
    invoke-virtual/range {p4 .. p4}, LJ/p;->u()LJ/s0;

    move-result-object v6

    if-eqz v6, :cond_26

    new-instance v7, LV1/i3;

    move-object v0, v7

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p3

    move/from16 v5, p5

    invoke-direct/range {v0 .. v5}, LV1/i3;-><init>(LV1/j4;LV1/S2;LV/q;ZI)V

    iput-object v7, v6, LJ/s0;->d:LD2/e;

    :cond_26
    return-void
.end method

.method public static final t(LV1/j4;LV1/S2;Lcom/ar/music/app/data/Palette;LV/q;ILJ/p;I)V
    .locals 15

    move-object v1, p0

    move-object/from16 v2, p1

    move-object/from16 v11, p2

    move-object/from16 v0, p5

    move/from16 v12, p6

    const-string v3, "state"

    invoke-static {v3, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v3, "vm"

    invoke-static {v3, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v3, "palette"

    invoke-static {v3, v11}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v3, -0x397165f5

    invoke-virtual {v0, v3}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v3, v12, 0x6

    if-nez v3, :cond_1

    invoke-virtual {v0, p0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    :goto_0
    or-int/2addr v3, v12

    goto :goto_1

    :cond_1
    move v3, v12

    :goto_1
    and-int/lit8 v4, v12, 0x30

    if-nez v4, :cond_3

    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v4, 0x20

    goto :goto_2

    :cond_2
    const/16 v4, 0x10

    :goto_2
    or-int/2addr v3, v4

    :cond_3
    and-int/lit16 v4, v12, 0x180

    if-nez v4, :cond_5

    invoke-virtual {v0, v11}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    const/16 v4, 0x100

    goto :goto_3

    :cond_4
    const/16 v4, 0x80

    :goto_3
    or-int/2addr v3, v4

    :cond_5
    and-int/lit16 v4, v12, 0xc00

    move-object/from16 v13, p3

    if-nez v4, :cond_7

    invoke-virtual {v0, v13}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_6

    const/16 v4, 0x800

    goto :goto_4

    :cond_6
    const/16 v4, 0x400

    :goto_4
    or-int/2addr v3, v4

    :cond_7
    and-int/lit16 v4, v12, 0x6000

    move/from16 v14, p4

    if-nez v4, :cond_9

    invoke-virtual {v0, v14}, LJ/p;->e(I)Z

    move-result v4

    if-eqz v4, :cond_8

    const/16 v4, 0x4000

    goto :goto_5

    :cond_8
    const/16 v4, 0x2000

    :goto_5
    or-int/2addr v3, v4

    :cond_9
    and-int/lit16 v4, v3, 0x2493

    const/16 v5, 0x2492

    if-ne v4, v5, :cond_b

    invoke-virtual/range {p5 .. p5}, LJ/p;->C()Z

    move-result v4

    if-nez v4, :cond_a

    goto :goto_6

    :cond_a
    invoke-virtual/range {p5 .. p5}, LJ/p;->Q()V

    goto :goto_7

    :cond_b
    :goto_6
    iget-object v4, v2, LV1/S2;->s:LT2/O;

    invoke-static {v4, v0}, LJ/d;->x(LT2/O;LJ/p;)LJ/c0;

    move-result-object v4

    iget-object v5, v2, LV1/S2;->t:LT2/O;

    invoke-static {v5, v0}, LJ/d;->x(LT2/O;LJ/p;)LJ/c0;

    move-result-object v5

    invoke-interface {v5}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    invoke-interface {v4}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v4

    move-object v6, v4

    check-cast v6, [F

    shl-int/lit8 v3, v3, 0x3

    const v4, 0x7fc00

    and-int v10, v3, v4

    iget-boolean v3, v1, LV1/j4;->F:Z

    move v4, v5

    move-object v5, v6

    move-object/from16 v6, p2

    move-object/from16 v7, p3

    move/from16 v8, p4

    move-object/from16 v9, p5

    invoke-static/range {v3 .. v10}, Lm0/d;->l(ZZ[FLcom/ar/music/app/data/Palette;LV/q;ILJ/p;I)V

    :goto_7
    invoke-virtual/range {p5 .. p5}, LJ/p;->u()LJ/s0;

    move-result-object v7

    if-eqz v7, :cond_c

    new-instance v8, LV1/b3;

    move-object v0, v8

    move-object v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move/from16 v5, p4

    move/from16 v6, p6

    invoke-direct/range {v0 .. v6}, LV1/b3;-><init>(LV1/j4;LV1/S2;Lcom/ar/music/app/data/Palette;LV/q;II)V

    iput-object v8, v7, LJ/s0;->d:LD2/e;

    :cond_c
    return-void
.end method

.method public static final u(Landroidx/lifecycle/N;Lw2/c;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p1, LS1/b;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LS1/b;

    iget v1, v0, LS1/b;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LS1/b;->g:I

    goto :goto_0

    :cond_0
    new-instance v0, LS1/b;

    invoke-direct {v0, p1}, Lw2/c;-><init>(Lu2/d;)V

    :goto_0
    iget-object p1, v0, LS1/b;->f:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, LS1/b;->g:I

    sget-object v3, Lq2/y;->a:Lq2/y;

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p0, v0, LS1/b;->e:LE2/w;

    iget-object v0, v0, LS1/b;->d:Landroidx/lifecycle/N;

    :try_start_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    invoke-virtual {p0}, Landroidx/lifecycle/N;->f()Landroidx/lifecycle/o;

    move-result-object p1

    sget-object v2, Landroidx/lifecycle/o;->g:Landroidx/lifecycle/o;

    invoke-virtual {p1, v2}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result p1

    if-ltz p1, :cond_3

    return-object v3

    :cond_3
    new-instance p1, LE2/w;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    :try_start_1
    iput-object p0, v0, LS1/b;->d:Landroidx/lifecycle/N;

    iput-object p1, v0, LS1/b;->e:LE2/w;

    iput v4, v0, LS1/b;->g:I

    new-instance v2, LQ2/h;

    invoke-static {v0}, Ld1/S;->m(Lu2/d;)Lu2/d;

    move-result-object v0

    invoke-direct {v2, v4, v0}, LQ2/h;-><init>(ILu2/d;)V

    invoke-virtual {v2}, LQ2/h;->r()V

    new-instance v0, LS1/c;

    invoke-direct {v0, v2}, LS1/c;-><init>(LQ2/h;)V

    iput-object v0, p1, LE2/w;->d:Ljava/lang/Object;

    invoke-virtual {p0, v0}, Landroidx/lifecycle/N;->a(Landroidx/lifecycle/s;)V

    invoke-virtual {v2}, LQ2/h;->q()Ljava/lang/Object;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne v0, v1, :cond_4

    return-object v1

    :cond_4
    move-object v0, p0

    move-object p0, p1

    :goto_1
    iget-object p0, p0, LE2/w;->d:Ljava/lang/Object;

    check-cast p0, Landroidx/lifecycle/s;

    if-eqz p0, :cond_5

    invoke-virtual {v0, p0}, Landroidx/lifecycle/N;->i(Landroidx/lifecycle/s;)V

    :cond_5
    return-object v3

    :catchall_1
    move-exception v0

    move-object v5, v0

    move-object v0, p0

    move-object p0, p1

    move-object p1, v5

    :goto_2
    iget-object p0, p0, LE2/w;->d:Ljava/lang/Object;

    check-cast p0, Landroidx/lifecycle/s;

    if-eqz p0, :cond_6

    invoke-virtual {v0, p0}, Landroidx/lifecycle/N;->i(Landroidx/lifecycle/s;)V

    :cond_6
    throw p1
.end method

.method public static final v(Ljava/lang/String;Lp3/d;[Lkotlinx/serialization/descriptors/SerialDescriptor;LD2/c;)Lb3/f;
    .locals 7

    const-string v0, "serialName"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "builder"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p0}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Lb3/h;->j:Lb3/h;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v6, Lb3/a;

    invoke-direct {v6, p0}, Lb3/a;-><init>(Ljava/lang/String;)V

    invoke-interface {p3, v6}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance p3, Lb3/f;

    iget-object v0, v6, Lb3/a;->b:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v4

    invoke-static {p2}, Lr2/k;->K([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    move-object v1, p3

    move-object v2, p0

    move-object v3, p1

    invoke-direct/range {v1 .. v6}, Lb3/f;-><init>(Ljava/lang/String;Lp3/d;ILjava/util/List;Lb3/a;)V

    return-object p3

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "For StructureKind.CLASS please use \'buildClassSerialDescriptor\' instead"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Blank serial names are prohibited"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final w(IJ)J
    .locals 5

    sget v0, LD0/I;->c:I

    const/16 v0, 0x20

    shr-long v0, p1, v0

    long-to-int v0, v0

    const/4 v1, 0x0

    invoke-static {v0, v1, p0}, LE1/b;->C(III)I

    move-result v2

    const-wide v3, 0xffffffffL

    and-long/2addr v3, p1

    long-to-int v3, v3

    invoke-static {v3, v1, p0}, LE1/b;->C(III)I

    move-result p0

    if-ne v2, v0, :cond_1

    if-eq p0, v3, :cond_0

    goto :goto_0

    :cond_0
    return-wide p1

    :cond_1
    :goto_0
    invoke-static {v2, p0}, Lm0/d;->p(II)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final x(DLO2/c;LO2/c;)D
    .locals 6

    const-string v0, "targetUnit"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p3, p3, LO2/c;->d:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v0, 0x1

    iget-object p2, p2, LO2/c;->d:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {p3, v0, v1, p2}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    move-result-wide v2

    const-wide/16 v4, 0x0

    cmp-long v4, v2, v4

    if-lez v4, :cond_0

    long-to-double p2, v2

    mul-double/2addr p0, p2

    return-wide p0

    :cond_0
    invoke-virtual {p2, v0, v1, p3}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    move-result-wide p2

    long-to-double p2, p2

    div-double/2addr p0, p2

    return-wide p0
.end method

.method public static final y(Le0/d;LV1/I;LV1/N;LV1/N;LV1/M;FF)V
    .locals 29

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    iget-wide v5, v0, LV1/I;->f:J

    invoke-static/range {p5 .. p6}, Lp3/d;->m(FF)J

    move-result-wide v9

    const/16 v11, 0x7a

    const-wide/16 v7, 0x0

    move-object/from16 v4, p0

    invoke-static/range {v4 .. v11}, Le0/d;->N(Le0/d;JJJI)V

    new-instance v4, Lc0/u;

    iget-wide v5, v0, LV1/I;->b:J

    invoke-direct {v4, v5, v6}, Lc0/u;-><init>(J)V

    new-instance v5, Lc0/u;

    iget-wide v6, v0, LV1/I;->e:J

    invoke-direct {v5, v6, v7}, Lc0/u;-><init>(J)V

    new-instance v6, Lc0/u;

    iget-wide v7, v0, LV1/I;->c:J

    invoke-direct {v6, v7, v8}, Lc0/u;-><init>(J)V

    new-instance v7, Lc0/u;

    iget-wide v8, v0, LV1/I;->d:J

    invoke-direct {v7, v8, v9}, Lc0/u;-><init>(J)V

    new-instance v8, Lc0/u;

    iget-wide v9, v0, LV1/I;->a:J

    invoke-direct {v8, v9, v10}, Lc0/u;-><init>(J)V

    filled-new-array {v4, v5, v6, v7, v8}, [Lc0/u;

    move-result-object v4

    invoke-static {v4}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    const/4 v5, 0x0

    move v6, v5

    :goto_0
    const/4 v7, 0x7

    const v8, 0x3e0f5c29    # 0.14f

    if-ge v6, v7, :cond_0

    int-to-float v7, v6

    const/high16 v11, 0x40c00000    # 6.0f

    div-float/2addr v7, v11

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v11

    rem-int v11, v6, v11

    invoke-interface {v4, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lc0/u;

    iget-wide v11, v11, Lc0/u;->a:J

    const v13, 0x3f59999a    # 0.85f

    invoke-static {v13, v11, v12}, Lc0/u;->c(FJ)J

    move-result-wide v15

    const v11, 0x3e4ccccd    # 0.2f

    mul-float/2addr v11, v7

    add-float/2addr v11, v8

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-virtual {v1, v8}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    const v11, 0x3e2e147b    # 0.17f

    mul-float/2addr v11, v7

    const v12, 0x3df5c28f    # 0.12f

    add-float/2addr v11, v12

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-virtual {v2, v11}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    move-result v11

    invoke-static {v8, v11}, La/a;->P(FF)J

    move-result-wide v17

    const v8, 0x3e99999a    # 0.3f

    mul-float/2addr v8, v7

    const v11, 0x3f1eb852    # 0.62f

    sub-float v8, v11, v8

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-virtual {v3, v8}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    const v13, 0x3eae147b    # 0.34f

    mul-float/2addr v7, v13

    sub-float/2addr v11, v7

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-virtual {v3, v7}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    invoke-static {v8, v7}, Lp3/d;->m(FF)J

    move-result-wide v19

    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-virtual {v3, v7}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-virtual {v3, v8}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    invoke-static {v7, v8}, Lp3/l;->f(FF)J

    move-result-wide v21

    new-instance v7, Le0/g;

    const v8, 0x3ce56042    # 0.028f

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-virtual {v3, v8}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v26

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x1e

    move-object/from16 v23, v7

    invoke-direct/range {v23 .. v28}, Le0/g;-><init>(IIFFI)V

    const/16 v24, 0xe0

    move-object/from16 v14, p0

    invoke-static/range {v14 .. v24}, Le0/d;->Q(Le0/d;JJJJLe0/g;I)V

    add-int/lit8 v6, v6, 0x1

    goto/16 :goto_0

    :cond_0
    const v4, 0x3dd70a3d    # 0.105f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v3, v4}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v14

    const v4, 0x3f051eb8    # 0.52f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v1, v6}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v6

    const v7, 0x3ee8f5c3    # 0.455f

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-virtual {v2, v11}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    move-result v11

    invoke-static {v6, v11}, La/a;->P(FF)J

    move-result-wide v15

    const/16 v17, 0x0

    const/16 v18, 0x0

    iget-wide v12, v0, LV1/I;->f:J

    const/16 v19, 0x78

    move-object/from16 v11, p0

    invoke-static/range {v11 .. v19}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    const v6, 0x3d7df3b6    # 0.062f

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v3, v6}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v14

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v1, v6}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v6

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v11

    invoke-virtual {v2, v11}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    move-result v11

    invoke-static {v6, v11}, La/a;->P(FF)J

    move-result-wide v15

    const/16 v17, 0x0

    const/16 v18, 0x0

    iget-wide v12, v0, LV1/I;->d:J

    const/16 v19, 0x78

    move-object/from16 v11, p0

    invoke-static/range {v11 .. v19}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    const v6, 0x3cb43958    # 0.022f

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v3, v6}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v14

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v1, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v2, v6}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v6

    invoke-static {v4, v6}, La/a;->P(FF)J

    move-result-wide v15

    const/16 v17, 0x0

    const/16 v18, 0x0

    iget-wide v12, v0, LV1/I;->a:J

    const/16 v19, 0x78

    move-object/from16 v11, p0

    invoke-static/range {v11 .. v19}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    :goto_1
    const/4 v0, 0x5

    if-ge v5, v0, :cond_1

    const v0, 0x3ee66666    # 0.45f

    invoke-static {v0, v9, v10}, Lc0/u;->c(FJ)J

    move-result-wide v12

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v1, v0}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    int-to-float v4, v5

    const v6, 0x3ccccccd    # 0.025f

    mul-float/2addr v6, v4

    const v7, 0x3f51eb85    # 0.82f

    add-float/2addr v6, v7

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-virtual {v2, v7}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    invoke-static {v0, v7}, La/a;->P(FF)J

    move-result-wide v14

    const v0, 0x3de147ae    # 0.11f

    mul-float/2addr v4, v0

    const v0, 0x3f5c28f6    # 0.86f

    sub-float/2addr v0, v4

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v1, v0}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v2, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    invoke-static {v0, v4}, La/a;->P(FF)J

    move-result-wide v16

    const v0, 0x3bc49ba6    # 0.006f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v3, v0}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v18

    const/16 v20, 0x1e0

    const/16 v19, 0x1

    move-object/from16 v11, p0

    invoke-static/range {v11 .. v20}, Le0/d;->s(Le0/d;JJJFII)V

    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    :cond_1
    return-void
.end method

.method public static final z(Le0/d;LV1/I;LV1/N;LV1/N;LV1/M;FF)V
    .locals 41

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    move/from16 v4, p5

    move/from16 v5, p6

    iget-wide v7, v0, LV1/I;->c:J

    invoke-static/range {p5 .. p6}, Lp3/d;->m(FF)J

    move-result-wide v11

    const/16 v13, 0x7a

    const-wide/16 v9, 0x0

    move-object/from16 v6, p0

    invoke-static/range {v6 .. v13}, Le0/d;->N(Le0/d;JJJI)V

    const/4 v6, 0x0

    invoke-static {v6, v6}, La/a;->P(FF)J

    move-result-wide v8

    invoke-static {v4, v6}, La/a;->P(FF)J

    move-result-wide v10

    const v16, 0x3ec28f5c    # 0.38f

    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-virtual {v1, v7}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    const v17, 0x3f1eb852    # 0.62f

    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v12

    invoke-virtual {v2, v12}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Number;

    invoke-virtual {v12}, Ljava/lang/Number;->floatValue()F

    move-result v12

    invoke-static {v7, v12}, La/a;->P(FF)J

    move-result-wide v12

    iget-wide v14, v0, LV1/I;->f:J

    move-object/from16 v7, p0

    invoke-static/range {v7 .. v15}, Lm0/d;->A(Le0/d;JJJJ)V

    invoke-static {v4, v6}, La/a;->P(FF)J

    move-result-wide v19

    invoke-static/range {p5 .. p6}, La/a;->P(FF)J

    move-result-wide v21

    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-virtual {v1, v7}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-virtual {v2, v8}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    invoke-static {v7, v8}, La/a;->P(FF)J

    move-result-wide v23

    iget-wide v7, v0, LV1/I;->d:J

    move-object/from16 v18, p0

    move-wide/from16 v25, v7

    invoke-static/range {v18 .. v26}, Lm0/d;->A(Le0/d;JJJJ)V

    invoke-static/range {p5 .. p6}, La/a;->P(FF)J

    move-result-wide v26

    invoke-static {v6, v5}, La/a;->P(FF)J

    move-result-wide v28

    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-virtual {v1, v7}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-virtual {v2, v8}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    invoke-static {v7, v8}, La/a;->P(FF)J

    move-result-wide v30

    iget-wide v7, v0, LV1/I;->b:J

    move-object/from16 v25, p0

    move-wide/from16 v32, v7

    invoke-static/range {v25 .. v33}, Lm0/d;->A(Le0/d;JJJJ)V

    invoke-static {v6, v5}, La/a;->P(FF)J

    move-result-wide v33

    invoke-static {v6, v6}, La/a;->P(FF)J

    move-result-wide v35

    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-virtual {v1, v7}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-virtual {v2, v8}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    invoke-static {v7, v8}, La/a;->P(FF)J

    move-result-wide v37

    iget-wide v7, v0, LV1/I;->e:J

    move-object/from16 v32, p0

    move-wide/from16 v39, v7

    invoke-static/range {v32 .. v40}, Lm0/d;->A(Le0/d;JJJJ)V

    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-virtual {v1, v7}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-virtual {v2, v8}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    invoke-static {v7, v8}, La/a;->P(FF)J

    move-result-wide v19

    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-virtual {v1, v7}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    invoke-virtual {v2, v8}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    invoke-static {v7, v8}, La/a;->P(FF)J

    move-result-wide v21

    invoke-static {v4, v6}, La/a;->P(FF)J

    move-result-wide v23

    iget-wide v7, v0, LV1/I;->f:J

    const v9, 0x3ee66666    # 0.45f

    invoke-static {v9, v7, v8}, Lc0/u;->c(FJ)J

    move-result-wide v25

    move-object/from16 v18, p0

    invoke-static/range {v18 .. v26}, Lm0/d;->A(Le0/d;JJJJ)V

    invoke-static {}, Lc0/p;->h()Lc0/i;

    move-result-object v8

    invoke-virtual {v8, v6, v6}, Lc0/i;->g(FF)V

    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-virtual {v1, v7}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    invoke-virtual {v2, v9}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->floatValue()F

    move-result v9

    invoke-virtual {v8, v7, v9}, Lc0/i;->f(FF)V

    invoke-virtual {v8, v4, v6}, Lc0/i;->f(FF)V

    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-virtual {v1, v7}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    invoke-virtual {v2, v9}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->floatValue()F

    move-result v9

    invoke-virtual {v8, v7, v9}, Lc0/i;->g(FF)V

    invoke-virtual {v8, v6, v5}, Lc0/i;->f(FF)V

    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-virtual {v1, v6}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v6

    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-virtual {v2, v7}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    invoke-virtual {v8, v6, v7}, Lc0/i;->g(FF)V

    invoke-virtual {v8, v4, v5}, Lc0/i;->f(FF)V

    iget-wide v4, v0, LV1/I;->a:J

    const v6, 0x3eb33333    # 0.35f

    invoke-static {v6, v4, v5}, Lc0/u;->c(FJ)J

    move-result-wide v9

    new-instance v11, Le0/g;

    const v4, 0x3b83126f    # 0.004f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v3, v4}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v21

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x1e

    move-object/from16 v18, v11

    invoke-direct/range {v18 .. v23}, Le0/g;-><init>(IIFFI)V

    const/16 v12, 0x34

    move-object/from16 v7, p0

    invoke-static/range {v7 .. v12}, Le0/d;->n(Le0/d;Lc0/i;JLe0/g;I)V

    const v4, 0x3d6147ae    # 0.055f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v3, v4}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v8

    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v1, v4}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-virtual {v2, v5}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    invoke-static {v4, v5}, La/a;->P(FF)J

    move-result-wide v9

    const/4 v11, 0x0

    const/4 v12, 0x0

    iget-wide v6, v0, LV1/I;->f:J

    const/16 v13, 0x78

    move-object/from16 v5, p0

    invoke-static/range {v5 .. v13}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    const v4, 0x3ca3d70a    # 0.02f

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v3, v4}, LV1/M;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v7

    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v1, v3}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v2, v3}, LV1/N;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-static {v1, v2}, La/a;->P(FF)J

    move-result-wide v8

    const/4 v10, 0x0

    const/4 v11, 0x0

    iget-wide v5, v0, LV1/I;->a:J

    const/16 v12, 0x78

    move-object/from16 v4, p0

    invoke-static/range {v4 .. v12}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    return-void
.end method
