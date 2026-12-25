.class public abstract LG/n;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LV/q;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, LV/n;->a:LV/n;

    sget v1, LI/d;->a:F

    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v0

    sput-object v0, LG/n;->a:LV/q;

    return-void
.end method

.method public static final a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V
    .locals 9

    const v0, -0x79033cc

    invoke-virtual {p5, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p6, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p5, p0}, LJ/p;->g(Ljava/lang/Object;)Z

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

    invoke-virtual {p5, p1}, LJ/p;->g(Ljava/lang/Object;)Z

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

    invoke-virtual {p5, p2}, LJ/p;->g(Ljava/lang/Object;)Z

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

    invoke-virtual {p5, p3, p4}, LJ/p;->f(J)Z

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

    const/16 v2, 0x492

    if-ne v1, v2, :cond_9

    invoke-virtual {p5}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_8

    goto :goto_5

    :cond_8
    invoke-virtual {p5}, LJ/p;->Q()V

    goto :goto_7

    :cond_9
    :goto_5
    invoke-virtual {p5}, LJ/p;->S()V

    and-int/lit8 v1, p6, 0x1

    if-eqz v1, :cond_b

    invoke-virtual {p5}, LJ/p;->A()Z

    move-result v1

    if-eqz v1, :cond_a

    goto :goto_6

    :cond_a
    invoke-virtual {p5}, LJ/p;->Q()V

    :cond_b
    :goto_6
    invoke-virtual {p5}, LJ/p;->r()V

    invoke-static {p0, p5}, Li0/b;->c(Li0/f;LJ/p;)Li0/I;

    move-result-object v2

    and-int/lit8 v1, v0, 0x70

    const/16 v3, 0x8

    or-int/2addr v1, v3

    and-int/lit16 v3, v0, 0x380

    or-int/2addr v1, v3

    and-int/lit16 v0, v0, 0x1c00

    or-int v8, v1, v0

    move-object v3, p1

    move-object v4, p2

    move-wide v5, p3

    move-object v7, p5

    invoke-static/range {v2 .. v8}, LG/n;->b(Li0/I;Ljava/lang/String;LV/q;JLJ/p;I)V

    :goto_7
    invoke-virtual {p5}, LJ/p;->u()LJ/s0;

    move-result-object p5

    if-eqz p5, :cond_c

    new-instance v8, LG/m;

    const/4 v7, 0x0

    move-object v0, v8

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-wide v4, p3

    move v6, p6

    invoke-direct/range {v0 .. v7}, LG/m;-><init>(Ljava/lang/Object;Ljava/lang/String;LV/q;JII)V

    iput-object v8, p5, LJ/s0;->d:LD2/e;

    :cond_c
    return-void
.end method

.method public static final b(Li0/I;Ljava/lang/String;LV/q;JLJ/p;I)V
    .locals 16

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-wide/from16 v4, p3

    move-object/from16 v0, p5

    move/from16 v6, p6

    const v1, -0x7faffaf9

    invoke-virtual {v0, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v6, 0x6

    if-nez v1, :cond_1

    move-object/from16 v1, p0

    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_0

    const/4 v7, 0x4

    goto :goto_0

    :cond_0
    const/4 v7, 0x2

    :goto_0
    or-int/2addr v7, v6

    goto :goto_1

    :cond_1
    move-object/from16 v1, p0

    move v7, v6

    :goto_1
    and-int/lit8 v8, v6, 0x30

    const/16 v9, 0x20

    if-nez v8, :cond_3

    invoke-virtual {v0, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2

    move v8, v9

    goto :goto_2

    :cond_2
    const/16 v8, 0x10

    :goto_2
    or-int/2addr v7, v8

    :cond_3
    and-int/lit16 v8, v6, 0x180

    if-nez v8, :cond_5

    invoke-virtual {v0, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_4

    const/16 v8, 0x100

    goto :goto_3

    :cond_4
    const/16 v8, 0x80

    :goto_3
    or-int/2addr v7, v8

    :cond_5
    and-int/lit16 v8, v6, 0xc00

    const/16 v10, 0x800

    if-nez v8, :cond_7

    invoke-virtual {v0, v4, v5}, LJ/p;->f(J)Z

    move-result v8

    if-eqz v8, :cond_6

    move v8, v10

    goto :goto_4

    :cond_6
    const/16 v8, 0x400

    :goto_4
    or-int/2addr v7, v8

    :cond_7
    and-int/lit16 v8, v7, 0x493

    const/16 v11, 0x492

    if-ne v8, v11, :cond_9

    invoke-virtual/range {p5 .. p5}, LJ/p;->C()Z

    move-result v8

    if-nez v8, :cond_8

    goto :goto_5

    :cond_8
    invoke-virtual/range {p5 .. p5}, LJ/p;->Q()V

    goto/16 :goto_e

    :cond_9
    :goto_5
    invoke-virtual/range {p5 .. p5}, LJ/p;->S()V

    and-int/lit8 v8, v6, 0x1

    if-eqz v8, :cond_b

    invoke-virtual/range {p5 .. p5}, LJ/p;->A()Z

    move-result v8

    if-eqz v8, :cond_a

    goto :goto_6

    :cond_a
    invoke-virtual/range {p5 .. p5}, LJ/p;->Q()V

    :cond_b
    :goto_6
    invoke-virtual/range {p5 .. p5}, LJ/p;->r()V

    and-int/lit16 v8, v7, 0x1c00

    xor-int/lit16 v8, v8, 0xc00

    const/4 v11, 0x1

    if-le v8, v10, :cond_c

    invoke-virtual {v0, v4, v5}, LJ/p;->f(J)Z

    move-result v8

    if-nez v8, :cond_d

    :cond_c
    and-int/lit16 v8, v7, 0xc00

    if-ne v8, v10, :cond_e

    :cond_d
    move v8, v11

    goto :goto_7

    :cond_e
    const/4 v8, 0x0

    :goto_7
    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    sget-object v12, LJ/l;->a:LJ/W;

    if-nez v8, :cond_f

    if-ne v10, v12, :cond_12

    :cond_f
    sget-wide v14, Lc0/u;->h:J

    invoke-static {v4, v5, v14, v15}, Lc0/u;->d(JJ)Z

    move-result v8

    if-eqz v8, :cond_10

    const/4 v8, 0x0

    :goto_8
    move-object v10, v8

    goto :goto_a

    :cond_10
    new-instance v8, Lc0/l;

    sget v10, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v13, 0x1d

    const/4 v14, 0x5

    if-lt v10, v13, :cond_11

    sget-object v10, Lc0/m;->a:Lc0/m;

    invoke-virtual {v10, v4, v5, v14}, Lc0/m;->a(JI)Landroid/graphics/BlendModeColorFilter;

    move-result-object v10

    goto :goto_9

    :cond_11
    new-instance v10, Landroid/graphics/PorterDuffColorFilter;

    invoke-static/range {p3 .. p4}, Lc0/p;->F(J)I

    move-result v13

    invoke-static {v14}, Lc0/p;->I(I)Landroid/graphics/PorterDuff$Mode;

    move-result-object v15

    invoke-direct {v10, v13, v15}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    :goto_9
    invoke-direct {v8, v4, v5, v14, v10}, Lc0/l;-><init>(JILandroid/graphics/ColorFilter;)V

    goto :goto_8

    :goto_a
    invoke-virtual {v0, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_12
    move-object v13, v10

    check-cast v13, Lc0/l;

    const v8, -0x7fd87200

    invoke-virtual {v0, v8}, LJ/p;->V(I)V

    sget-object v8, LV/n;->a:LV/n;

    if-eqz v2, :cond_16

    and-int/lit8 v7, v7, 0x70

    if-ne v7, v9, :cond_13

    goto :goto_b

    :cond_13
    const/4 v11, 0x0

    :goto_b
    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v11, :cond_14

    if-ne v7, v12, :cond_15

    :cond_14
    new-instance v7, LB0/k;

    const/4 v9, 0x1

    invoke-direct {v7, v2, v9}, LB0/k;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v0, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_15
    check-cast v7, LD2/c;

    invoke-static {v8, v7}, LB0/j;->a(LV/q;LD2/c;)LV/q;

    move-result-object v7

    move-object v14, v7

    :goto_c
    const/4 v7, 0x0

    goto :goto_d

    :cond_16
    move-object v14, v8

    goto :goto_c

    :goto_d
    invoke-virtual {v0, v7}, LJ/p;->q(Z)V

    invoke-virtual/range {p0 .. p0}, Li0/I;->h()J

    move-result-wide v9

    const-wide v11, 0x7fc000007fc00000L    # 2.247117487993712E307

    invoke-static {v9, v10, v11, v12}, Lb0/f;->a(JJ)Z

    move-result v7

    if-nez v7, :cond_17

    invoke-virtual/range {p0 .. p0}, Li0/I;->h()J

    move-result-wide v9

    invoke-static {v9, v10}, Lb0/f;->e(J)F

    move-result v7

    invoke-static {v7}, Ljava/lang/Float;->isInfinite(F)Z

    move-result v7

    if-eqz v7, :cond_18

    invoke-static {v9, v10}, Lb0/f;->b(J)F

    move-result v7

    invoke-static {v7}, Ljava/lang/Float;->isInfinite(F)Z

    move-result v7

    if-eqz v7, :cond_18

    :cond_17
    sget-object v8, LG/n;->a:LV/q;

    :cond_18
    invoke-interface {v3, v8}, LV/q;->c(LV/q;)LV/q;

    move-result-object v7

    sget-object v10, Ls0/i;->b:Ls0/L;

    const/4 v9, 0x0

    const/4 v11, 0x0

    const/16 v15, 0x16

    move-object/from16 v8, p0

    move-object v12, v13

    move v13, v15

    invoke-static/range {v7 .. v13}, Landroidx/compose/ui/draw/a;->d(LV/q;Lh0/b;LV/d;Ls0/j;FLc0/l;I)LV/q;

    move-result-object v7

    invoke-interface {v7, v14}, LV/q;->c(LV/q;)LV/q;

    move-result-object v7

    const/4 v8, 0x0

    invoke-static {v7, v0, v8}, Lt/n;->a(LV/q;LJ/p;I)V

    :goto_e
    invoke-virtual/range {p5 .. p5}, LJ/p;->u()LJ/s0;

    move-result-object v8

    if-eqz v8, :cond_19

    new-instance v9, LG/m;

    const/4 v7, 0x1

    move-object v0, v9

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-wide/from16 v4, p3

    move/from16 v6, p6

    invoke-direct/range {v0 .. v7}, LG/m;-><init>(Ljava/lang/Object;Ljava/lang/String;LV/q;JII)V

    iput-object v9, v8, LJ/s0;->d:LD2/e;

    :cond_19
    return-void
.end method
