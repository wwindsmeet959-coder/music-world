.class public abstract Lo/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lo/n;

.field public static final b:Lo/o;

.field public static final c:Lo/p;

.field public static final d:Lo/q;

.field public static final e:Lo/n;

.field public static final f:Lo/o;

.field public static final g:Lo/p;

.field public static final h:Lo/q;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lo/n;

    const/high16 v1, 0x7f800000    # Float.POSITIVE_INFINITY

    invoke-direct {v0, v1}, Lo/n;-><init>(F)V

    sput-object v0, Lo/e;->a:Lo/n;

    new-instance v0, Lo/o;

    invoke-direct {v0, v1, v1}, Lo/o;-><init>(FF)V

    sput-object v0, Lo/e;->b:Lo/o;

    new-instance v0, Lo/p;

    invoke-direct {v0, v1, v1, v1}, Lo/p;-><init>(FFF)V

    sput-object v0, Lo/e;->c:Lo/p;

    new-instance v0, Lo/q;

    invoke-direct {v0, v1, v1, v1, v1}, Lo/q;-><init>(FFFF)V

    sput-object v0, Lo/e;->d:Lo/q;

    new-instance v0, Lo/n;

    const/high16 v1, -0x800000    # Float.NEGATIVE_INFINITY

    invoke-direct {v0, v1}, Lo/n;-><init>(F)V

    sput-object v0, Lo/e;->e:Lo/n;

    new-instance v0, Lo/o;

    invoke-direct {v0, v1, v1}, Lo/o;-><init>(FF)V

    sput-object v0, Lo/e;->f:Lo/o;

    new-instance v0, Lo/p;

    invoke-direct {v0, v1, v1, v1}, Lo/p;-><init>(FFF)V

    sput-object v0, Lo/e;->g:Lo/p;

    new-instance v0, Lo/q;

    invoke-direct {v0, v1, v1, v1, v1}, Lo/q;-><init>(FFFF)V

    sput-object v0, Lo/e;->h:Lo/q;

    return-void
.end method

.method public static a(F)Lo/d;
    .locals 4

    new-instance v0, Lo/d;

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    sget-object v1, Lo/o0;->a:Lo/n0;

    const v2, 0x3c23d70a    # 0.01f

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    const/16 v3, 0x8

    invoke-direct {v0, p0, v1, v2, v3}, Lo/d;-><init>(Ljava/lang/Object;Lo/n0;Ljava/lang/Object;I)V

    return-object v0
.end method

.method public static b(FI)Lo/m;
    .locals 10

    and-int/lit8 p1, p1, 0x2

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    move p0, v0

    :cond_0
    new-instance p1, Lo/m;

    sget-object v2, Lo/o0;->a:Lo/n0;

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    new-instance v4, Lo/n;

    invoke-direct {v4, p0}, Lo/n;-><init>(F)V

    const-wide/high16 v5, -0x8000000000000000L

    const-wide/high16 v7, -0x8000000000000000L

    const/4 v9, 0x0

    move-object v1, p1

    invoke-direct/range {v1 .. v9}, Lo/m;-><init>(Lo/n0;Ljava/lang/Object;Lo/r;JJZ)V

    return-object p1
.end method

.method public static final c(Lo/m;Lo/i;JLD2/c;Lu2/d;)Ljava/lang/Object;
    .locals 25

    move-object/from16 v9, p0

    move-object/from16 v0, p1

    move-object/from16 v1, p5

    instance-of v2, v1, Lo/V;

    if-eqz v2, :cond_0

    move-object v2, v1

    check-cast v2, Lo/V;

    iget v3, v2, Lo/V;->i:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Lo/V;->i:I

    :goto_0
    move-object v10, v2

    goto :goto_1

    :cond_0
    new-instance v2, Lo/V;

    invoke-direct {v2, v1}, Lw2/c;-><init>(Lu2/d;)V

    goto :goto_0

    :goto_1
    iget-object v1, v10, Lo/V;->h:Ljava/lang/Object;

    sget-object v11, Lv2/a;->d:Lv2/a;

    iget v2, v10, Lo/V;->i:I

    sget-object v12, Lv0/p0;->d:Lv0/p0;

    const/4 v13, 0x2

    const/4 v14, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v14, :cond_2

    if-ne v2, v13, :cond_1

    iget-object v2, v10, Lo/V;->g:LE2/w;

    iget-object v0, v10, Lo/V;->f:LD2/c;

    iget-object v3, v10, Lo/V;->e:Lo/i;

    iget-object v4, v10, Lo/V;->d:Lo/m;

    :try_start_0
    invoke-static {v1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    move-object v8, v0

    move-object v0, v3

    move v3, v13

    goto/16 :goto_4

    :catch_0
    move-exception v0

    move-object v9, v4

    goto/16 :goto_7

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v2, v10, Lo/V;->g:LE2/w;

    iget-object v0, v10, Lo/V;->f:LD2/c;

    iget-object v3, v10, Lo/V;->e:Lo/i;

    iget-object v4, v10, Lo/V;->d:Lo/m;

    :try_start_1
    invoke-static {v1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    move-object v8, v0

    move-object v0, v3

    goto/16 :goto_4

    :cond_3
    invoke-static {v1}, Lq2/a;->e(Ljava/lang/Object;)V

    const-wide/16 v1, 0x0

    invoke-interface {v0, v1, v2}, Lo/i;->b(J)Ljava/lang/Object;

    move-result-object v16

    invoke-interface {v0, v1, v2}, Lo/i;->f(J)Lo/r;

    move-result-object v18

    new-instance v15, LE2/w;

    invoke-direct {v15}, Ljava/lang/Object;-><init>()V

    const-wide/high16 v1, -0x8000000000000000L

    cmp-long v1, p2, v1

    if-nez v1, :cond_7

    :try_start_2
    invoke-interface {v10}, Lu2/d;->getContext()Lu2/i;

    move-result-object v1

    invoke-static {v1}, Lo/e;->i(Lu2/i;)F

    move-result v7

    new-instance v8, Lo/W;

    move-object v1, v8

    move-object v2, v15

    move-object/from16 v3, v16

    move-object/from16 v4, p1

    move-object/from16 v5, v18

    move-object/from16 v6, p0

    move-object v13, v8

    move-object/from16 v8, p4

    invoke-direct/range {v1 .. v8}, Lo/W;-><init>(LE2/w;Ljava/lang/Object;Lo/i;Lo/r;Lo/m;FLD2/c;)V

    iput-object v9, v10, Lo/V;->d:Lo/m;

    iput-object v0, v10, Lo/V;->e:Lo/i;

    move-object/from16 v8, p4

    iput-object v8, v10, Lo/V;->f:LD2/c;

    iput-object v15, v10, Lo/V;->g:LE2/w;

    iput v14, v10, Lo/V;->i:I

    invoke-interface/range {p1 .. p1}, Lo/i;->a()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {v10}, Lu2/d;->getContext()Lu2/i;

    move-result-object v1

    invoke-interface {v1, v12}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v1

    if-nez v1, :cond_4

    invoke-interface {v10}, Lu2/d;->getContext()Lu2/i;

    move-result-object v1

    invoke-static {v1}, LJ/d;->I(Lu2/i;)LJ/X;

    move-result-object v1

    invoke-interface {v1, v13, v10}, LJ/X;->c(LD2/c;Lu2/d;)Ljava/lang/Object;

    move-result-object v1

    goto :goto_2

    :cond_4
    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0

    :cond_5
    new-instance v1, LJ/Y;

    const/4 v2, 0x2

    invoke-direct {v1, v2, v13}, LJ/Y;-><init>(ILD2/c;)V

    invoke-interface {v10}, Lu2/d;->getContext()Lu2/i;

    move-result-object v2

    invoke-static {v2}, LJ/d;->I(Lu2/i;)LJ/X;

    move-result-object v2

    invoke-interface {v2, v1, v10}, LJ/X;->c(LD2/c;Lu2/d;)Ljava/lang/Object;

    move-result-object v1
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1

    :goto_2
    if-ne v1, v11, :cond_6

    return-object v11

    :cond_6
    move-object v4, v9

    move-object v2, v15

    goto :goto_4

    :goto_3
    move-object v2, v15

    goto/16 :goto_7

    :catch_1
    move-exception v0

    goto :goto_3

    :cond_7
    move-object/from16 v8, p4

    :try_start_3
    new-instance v13, Lo/k;

    invoke-interface/range {p1 .. p1}, Lo/i;->d()Lo/n0;

    move-result-object v17

    invoke-interface/range {p1 .. p1}, Lo/i;->e()Ljava/lang/Object;

    move-result-object v21

    new-instance v1, LC/G;

    const/4 v2, 0x2

    invoke-direct {v1, v2, v9}, LC/G;-><init>(ILo/m;)V
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_3

    move-object v14, v15

    move-object v15, v13

    move-wide/from16 v19, p2

    move-wide/from16 v22, p2

    move-object/from16 v24, v1

    :try_start_4
    invoke-direct/range {v15 .. v24}, Lo/k;-><init>(Ljava/lang/Object;Lo/n0;Lo/r;JLjava/lang/Object;JLD2/a;)V

    invoke-interface {v10}, Lu2/d;->getContext()Lu2/i;

    move-result-object v1

    invoke-static {v1}, Lo/e;->i(Lu2/i;)F

    move-result v4

    move-object v1, v13

    move-wide/from16 v2, p2

    move-object/from16 v5, p1

    move-object/from16 v6, p0

    move-object/from16 v7, p4

    invoke-static/range {v1 .. v7}, Lo/e;->h(Lo/k;JFLo/i;Lo/m;LD2/c;)V

    iput-object v13, v14, LE2/w;->d:Ljava/lang/Object;
    :try_end_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_2

    move-object v4, v9

    move-object v2, v14

    :cond_8
    :goto_4
    :try_start_5
    iget-object v1, v2, LE2/w;->d:Ljava/lang/Object;

    invoke-static {v1}, LE2/l;->b(Ljava/lang/Object;)V

    check-cast v1, Lo/k;

    iget-object v1, v1, Lo/k;->i:LJ/j0;

    invoke-virtual {v1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_b

    invoke-interface {v10}, Lu2/d;->getContext()Lu2/i;

    move-result-object v1

    invoke-static {v1}, Lo/e;->i(Lu2/i;)F

    move-result v17

    new-instance v1, Lo/X;

    move-object v15, v1

    move-object/from16 v16, v2

    move-object/from16 v18, v0

    move-object/from16 v19, v4

    move-object/from16 v20, v8

    invoke-direct/range {v15 .. v20}, Lo/X;-><init>(LE2/w;FLo/i;Lo/m;LD2/c;)V

    iput-object v4, v10, Lo/V;->d:Lo/m;

    iput-object v0, v10, Lo/V;->e:Lo/i;

    iput-object v8, v10, Lo/V;->f:LD2/c;

    iput-object v2, v10, Lo/V;->g:LE2/w;

    const/4 v3, 0x2

    iput v3, v10, Lo/V;->i:I

    invoke-interface {v0}, Lo/i;->a()Z

    move-result v5

    if-eqz v5, :cond_a

    invoke-interface {v10}, Lu2/d;->getContext()Lu2/i;

    move-result-object v5

    invoke-interface {v5, v12}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v5

    if-nez v5, :cond_9

    invoke-interface {v10}, Lu2/d;->getContext()Lu2/i;

    move-result-object v5

    invoke-static {v5}, LJ/d;->I(Lu2/i;)LJ/X;

    move-result-object v5

    invoke-interface {v5, v1, v10}, LJ/X;->c(LD2/c;Lu2/d;)Ljava/lang/Object;

    move-result-object v1

    goto :goto_5

    :cond_9
    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0

    :cond_a
    new-instance v5, LJ/Y;

    const/4 v6, 0x2

    invoke-direct {v5, v6, v1}, LJ/Y;-><init>(ILD2/c;)V

    invoke-interface {v10}, Lu2/d;->getContext()Lu2/i;

    move-result-object v1

    invoke-static {v1}, LJ/d;->I(Lu2/i;)LJ/X;

    move-result-object v1

    invoke-interface {v1, v5, v10}, LJ/X;->c(LD2/c;Lu2/d;)Ljava/lang/Object;

    move-result-object v1
    :try_end_5
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5 .. :try_end_5} :catch_0

    :goto_5
    if-ne v1, v11, :cond_8

    return-object v11

    :cond_b
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :catch_2
    move-exception v0

    :goto_6
    move-object v2, v14

    goto :goto_7

    :catch_3
    move-exception v0

    move-object v14, v15

    goto :goto_6

    :goto_7
    iget-object v1, v2, LE2/w;->d:Ljava/lang/Object;

    check-cast v1, Lo/k;

    if-nez v1, :cond_c

    goto :goto_8

    :cond_c
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iget-object v1, v1, Lo/k;->i:LJ/j0;

    invoke-virtual {v1, v3}, LJ/j0;->setValue(Ljava/lang/Object;)V

    :goto_8
    iget-object v1, v2, LE2/w;->d:Ljava/lang/Object;

    check-cast v1, Lo/k;

    if-eqz v1, :cond_d

    iget-wide v1, v1, Lo/k;->g:J

    iget-wide v3, v9, Lo/m;->g:J

    cmp-long v1, v1, v3

    if-nez v1, :cond_d

    const/4 v1, 0x0

    iput-boolean v1, v9, Lo/m;->i:Z

    :cond_d
    throw v0
.end method

.method public static final d(Lo/H;FFLo/D;Ljava/lang/String;LJ/p;I)Lo/E;
    .locals 6

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    sget-object p4, Lo/o0;->a:Lo/n0;

    and-int/lit16 p4, p6, 0x3fe

    shl-int/lit8 p6, p6, 0x3

    const v0, 0x8000

    or-int/2addr p4, v0

    const/high16 v0, 0x70000

    and-int/2addr p6, v0

    or-int/2addr p4, p6

    invoke-virtual {p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object p6

    sget-object v0, LJ/l;->a:LJ/W;

    if-ne p6, v0, :cond_0

    new-instance p6, Lo/E;

    invoke-direct {p6, p0, p1, p2, p3}, Lo/E;-><init>(Lo/H;Ljava/lang/Float;Ljava/lang/Float;Lo/D;)V

    invoke-virtual {p5, p6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_0
    check-cast p6, Lo/E;

    and-int/lit8 v1, p4, 0x70

    xor-int/lit8 v1, v1, 0x30

    const/16 v2, 0x20

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-le v1, v2, :cond_1

    invoke-virtual {p5, p1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    :cond_1
    and-int/lit8 v1, p4, 0x30

    if-ne v1, v2, :cond_3

    :cond_2
    move v1, v3

    goto :goto_0

    :cond_3
    move v1, v4

    :goto_0
    and-int/lit16 v2, p4, 0x380

    xor-int/lit16 v2, v2, 0x180

    const/16 v5, 0x100

    if-le v2, v5, :cond_4

    invoke-virtual {p5, p2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_6

    :cond_4
    and-int/lit16 p4, p4, 0x180

    if-ne p4, v5, :cond_5

    goto :goto_1

    :cond_5
    move v3, v4

    :cond_6
    :goto_1
    or-int p4, v1, v3

    invoke-virtual {p5, p3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr p4, v1

    invoke-virtual {p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez p4, :cond_7

    if-ne v1, v0, :cond_8

    :cond_7
    new-instance v1, Lo/I;

    invoke-direct {v1, p1, p6, p2, p3}, Lo/I;-><init>(Ljava/lang/Float;Lo/E;Ljava/lang/Float;Lo/D;)V

    invoke-virtual {p5, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_8
    check-cast v1, LD2/a;

    invoke-static {v1, p5}, LJ/d;->j(LD2/a;LJ/p;)V

    invoke-virtual {p5, p0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result p1

    invoke-virtual {p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object p2

    if-nez p1, :cond_9

    if-ne p2, v0, :cond_a

    :cond_9
    new-instance p2, LA/w;

    const/16 p1, 0x11

    invoke-direct {p2, p0, p6, p1}, LA/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p5, p2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_a
    check-cast p2, LD2/c;

    invoke-static {p6, p2, p5}, LJ/d;->c(Ljava/lang/Object;LD2/c;LJ/p;)V

    return-object p6
.end method

.method public static e(Lo/m;Ljava/lang/Float;Lo/S;ZLD2/c;Lw2/i;I)Ljava/lang/Object;
    .locals 8

    and-int/lit8 v0, p6, 0x2

    if-eqz v0, :cond_0

    const/4 p2, 0x0

    const/4 v0, 0x0

    const/4 v1, 0x7

    invoke-static {p2, p2, v0, v1}, Lo/e;->l(FFLjava/lang/Object;I)Lo/S;

    move-result-object p2

    :cond_0
    move-object v1, p2

    and-int/lit8 p2, p6, 0x8

    if-eqz p2, :cond_1

    sget-object p4, Lo/Y;->f:Lo/Y;

    :cond_1
    move-object v6, p4

    iget-object p2, p0, Lo/m;->e:LJ/j0;

    invoke-virtual {p2}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v3

    iget-object v5, p0, Lo/m;->f:Lo/r;

    new-instance p2, Lo/Z;

    iget-object v2, p0, Lo/m;->d:Lo/n0;

    move-object v0, p2

    move-object v4, p1

    invoke-direct/range {v0 .. v5}, Lo/Z;-><init>(Lo/l;Lo/n0;Ljava/lang/Object;Ljava/lang/Object;Lo/r;)V

    if-eqz p3, :cond_2

    iget-wide p3, p0, Lo/m;->g:J

    :goto_0
    move-wide v4, p3

    goto :goto_1

    :cond_2
    const-wide/high16 p3, -0x8000000000000000L

    goto :goto_0

    :goto_1
    move-object v2, p0

    move-object v3, p2

    move-object v7, p5

    invoke-static/range {v2 .. v7}, Lo/e;->c(Lo/m;Lo/i;JLD2/c;Lu2/d;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, Lv2/a;->d:Lv2/a;

    if-ne p0, p1, :cond_3

    goto :goto_2

    :cond_3
    sget-object p0, Lq2/y;->a:Lq2/y;

    :goto_2
    return-object p0
.end method

.method public static final f(Lo/r;)Lo/r;
    .locals 4

    invoke-virtual {p0}, Lo/r;->c()Lo/r;

    move-result-object v0

    invoke-virtual {v0}, Lo/r;->b()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    invoke-virtual {p0, v2}, Lo/r;->a(I)F

    move-result v3

    invoke-virtual {v0, v3, v2}, Lo/r;->e(FI)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public static g(Lo/m;F)Lo/m;
    .locals 11

    iget-object v0, p0, Lo/m;->f:Lo/r;

    check-cast v0, Lo/n;

    iget v0, v0, Lo/n;->a:F

    iget-wide v5, p0, Lo/m;->g:J

    iget-wide v7, p0, Lo/m;->h:J

    iget-boolean v9, p0, Lo/m;->i:Z

    new-instance v10, Lo/m;

    iget-object v2, p0, Lo/m;->d:Lo/n0;

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    new-instance v4, Lo/n;

    invoke-direct {v4, v0}, Lo/n;-><init>(F)V

    move-object v1, v10

    invoke-direct/range {v1 .. v9}, Lo/m;-><init>(Lo/n0;Ljava/lang/Object;Lo/r;JJZ)V

    return-object v10
.end method

.method public static final h(Lo/k;JFLo/i;Lo/m;LD2/c;)V
    .locals 2

    const/4 v0, 0x0

    cmpg-float v0, p3, v0

    if-nez v0, :cond_0

    invoke-interface {p4}, Lo/i;->c()J

    move-result-wide v0

    goto :goto_0

    :cond_0
    iget-wide v0, p0, Lo/k;->c:J

    sub-long v0, p1, v0

    long-to-float v0, v0

    div-float/2addr v0, p3

    float-to-long v0, v0

    :goto_0
    iput-wide p1, p0, Lo/k;->g:J

    invoke-interface {p4, v0, v1}, Lo/i;->b(J)Ljava/lang/Object;

    move-result-object p1

    iget-object p2, p0, Lo/k;->e:LJ/j0;

    invoke-virtual {p2, p1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    invoke-interface {p4, v0, v1}, Lo/i;->f(J)Lo/r;

    move-result-object p1

    iput-object p1, p0, Lo/k;->f:Lo/r;

    invoke-interface {p4, v0, v1}, Lo/i;->g(J)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-wide p1, p0, Lo/k;->g:J

    iput-wide p1, p0, Lo/k;->h:J

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iget-object p2, p0, Lo/k;->i:LJ/j0;

    invoke-virtual {p2, p1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    :cond_1
    invoke-static {p0, p5}, Lo/e;->n(Lo/k;Lo/m;)V

    invoke-interface {p6, p0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public static final i(Lu2/i;)F
    .locals 1

    sget-object v0, LV/b;->s:LV/b;

    invoke-interface {p0, v0}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object p0

    check-cast p0, LV/r;

    if-eqz p0, :cond_0

    invoke-interface {p0}, LV/r;->I()F

    move-result p0

    goto :goto_0

    :cond_0
    const/high16 p0, 0x3f800000    # 1.0f

    :goto_0
    const/4 v0, 0x0

    cmpl-float v0, p0, v0

    if-ltz v0, :cond_1

    return p0

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "negative scale factor"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static j(Lo/m0;I)Lo/D;
    .locals 3

    const/4 v0, 0x0

    int-to-long v0, v0

    new-instance v2, Lo/D;

    invoke-direct {v2, p0, p1, v0, v1}, Lo/D;-><init>(Lo/m0;IJ)V

    return-object v2
.end method

.method public static final k(Ljava/lang/String;LJ/p;)Lo/H;
    .locals 1

    invoke-virtual {p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object p0

    sget-object v0, LJ/l;->a:LJ/W;

    if-ne p0, v0, :cond_0

    new-instance p0, Lo/H;

    invoke-direct {p0}, Lo/H;-><init>()V

    invoke-virtual {p1, p0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_0
    check-cast p0, Lo/H;

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lo/H;->a(LJ/p;I)V

    return-object p0
.end method

.method public static l(FFLjava/lang/Object;I)Lo/S;
    .locals 1

    and-int/lit8 v0, p3, 0x1

    if-eqz v0, :cond_0

    const/high16 p0, 0x3f800000    # 1.0f

    :cond_0
    and-int/lit8 v0, p3, 0x2

    if-eqz v0, :cond_1

    const p1, 0x44bb8000    # 1500.0f

    :cond_1
    and-int/lit8 p3, p3, 0x4

    if-eqz p3, :cond_2

    const/4 p2, 0x0

    :cond_2
    new-instance p3, Lo/S;

    invoke-direct {p3, p0, p1, p2}, Lo/S;-><init>(FFLjava/lang/Object;)V

    return-object p3
.end method

.method public static m(IILo/x;I)Lo/m0;
    .locals 1

    and-int/lit8 v0, p3, 0x2

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    :cond_0
    and-int/lit8 p3, p3, 0x4

    if-eqz p3, :cond_1

    sget-object p2, Lo/y;->a:Lo/u;

    :cond_1
    new-instance p3, Lo/m0;

    invoke-direct {p3, p0, p1, p2}, Lo/m0;-><init>(IILo/x;)V

    return-object p3
.end method

.method public static final n(Lo/k;Lo/m;)V
    .locals 5

    iget-object v0, p0, Lo/k;->e:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p1, Lo/m;->e:LJ/j0;

    invoke-virtual {v1, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iget-object v0, p1, Lo/m;->f:Lo/r;

    iget-object v1, p0, Lo/k;->f:Lo/r;

    invoke-virtual {v0}, Lo/r;->b()I

    move-result v2

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_0

    invoke-virtual {v1, v3}, Lo/r;->a(I)F

    move-result v4

    invoke-virtual {v0, v4, v3}, Lo/r;->e(FI)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    iget-wide v0, p0, Lo/k;->h:J

    iput-wide v0, p1, Lo/m;->h:J

    iget-wide v0, p0, Lo/k;->g:J

    iput-wide v0, p1, Lo/m;->g:J

    iget-object p0, p0, Lo/k;->i:LJ/j0;

    invoke-virtual {p0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    iput-boolean p0, p1, Lo/m;->i:Z

    return-void
.end method
