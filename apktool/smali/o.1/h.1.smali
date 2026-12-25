.class public abstract Lo/h;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lo/S;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/4 v0, 0x7

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static {v1, v1, v2, v0}, Lo/e;->l(FFLjava/lang/Object;I)Lo/S;

    move-result-object v0

    sput-object v0, Lo/h;->a:Lo/S;

    sget-object v0, Lo/t0;->a:Ljava/lang/Object;

    const/high16 v0, 0x3f000000    # 0.5f

    invoke-static {v0, v0}, Lp3/d;->m(FF)J

    invoke-static {v0, v0}, La/a;->P(FF)J

    return-void
.end method

.method public static final a(FLo/z;Ljava/lang/String;LJ/p;)LJ/X0;
    .locals 12

    sget-object v0, Lo/h;->a:Lo/S;

    const v1, 0x3c23d70a    # 0.01f

    const/4 v2, 0x0

    if-ne p1, v0, :cond_2

    const p1, 0x431745d7

    invoke-virtual {p3, p1}, LJ/p;->V(I)V

    invoke-virtual {p3, v1}, LJ/p;->d(F)Z

    move-result p1

    invoke-virtual {p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez p1, :cond_0

    sget-object p1, LJ/l;->a:LJ/W;

    if-ne v0, p1, :cond_1

    :cond_0
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    const/4 v0, 0x0

    const/4 v3, 0x3

    invoke-static {v0, v0, p1, v3}, Lo/e;->l(FFLjava/lang/Object;I)Lo/S;

    move-result-object v0

    invoke-virtual {p3, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1
    move-object p1, v0

    check-cast p1, Lo/S;

    invoke-virtual {p3, v2}, LJ/p;->q(Z)V

    :goto_0
    move-object v5, p1

    goto :goto_1

    :cond_2
    const v0, 0x4318f33d

    invoke-virtual {p3, v0}, LJ/p;->V(I)V

    invoke-virtual {p3, v2}, LJ/p;->q(Z)V

    goto :goto_0

    :goto_1
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    sget-object v4, Lo/o0;->a:Lo/n0;

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    const/16 v10, 0x6000

    const/4 v11, 0x0

    const/4 v8, 0x0

    move-object v7, p2

    move-object v9, p3

    invoke-static/range {v3 .. v11}, Lo/h;->b(Ljava/lang/Object;Lo/n0;Lo/l;Ljava/lang/Float;Ljava/lang/String;LD2/c;LJ/p;II)LJ/X0;

    move-result-object p0

    return-object p0
.end method

.method public static final b(Ljava/lang/Object;Lo/n0;Lo/l;Ljava/lang/Float;Ljava/lang/String;LD2/c;LJ/p;II)LJ/X0;
    .locals 12

    move-object v0, p0

    move-object v1, p2

    move-object/from16 v2, p6

    sget-object v3, LJ/l;->a:LJ/W;

    and-int/lit8 v4, p8, 0x8

    const/4 v5, 0x0

    if-eqz v4, :cond_0

    move-object v4, v5

    goto :goto_0

    :cond_0
    move-object v4, p3

    :goto_0
    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v3, :cond_1

    sget-object v6, LJ/W;->i:LJ/W;

    invoke-static {v5, v6}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v6

    invoke-virtual {v2, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1
    check-cast v6, LJ/c0;

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v3, :cond_2

    new-instance v7, Lo/d;

    move-object v8, p1

    invoke-direct {v7, p0, p1, v4}, Lo/d;-><init>(Ljava/lang/Object;Lo/n0;Ljava/lang/Object;)V

    invoke-virtual {v2, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_2
    check-cast v7, Lo/d;

    invoke-static/range {p5 .. p6}, LJ/d;->R(Ljava/lang/Object;LJ/p;)LJ/c0;

    move-result-object v8

    if-eqz v4, :cond_3

    instance-of v9, v1, Lo/S;

    if-eqz v9, :cond_3

    move-object v9, v1

    check-cast v9, Lo/S;

    iget-object v10, v9, Lo/S;->c:Ljava/lang/Object;

    invoke-static {v10, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_3

    new-instance v1, Lo/S;

    iget v10, v9, Lo/S;->a:F

    iget v9, v9, Lo/S;->b:F

    invoke-direct {v1, v10, v9, v4}, Lo/S;-><init>(FFLjava/lang/Object;)V

    :cond_3
    invoke-static {v1, v2}, LJ/d;->R(Ljava/lang/Object;LJ/p;)LJ/c0;

    move-result-object v1

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    const/4 v9, 0x6

    if-ne v4, v3, :cond_4

    const/4 v4, -0x1

    invoke-static {v4, v9, v5}, LS2/l;->a(IILS2/a;)LS2/e;

    move-result-object v4

    invoke-virtual {v2, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_4
    check-cast v4, LS2/i;

    invoke-virtual {v2, v4}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    and-int/lit8 v10, p7, 0xe

    xor-int/2addr v10, v9

    const/4 v11, 0x4

    if-le v10, v11, :cond_5

    invoke-virtual {v2, p0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_6

    :cond_5
    and-int/lit8 v9, p7, 0x6

    if-ne v9, v11, :cond_7

    :cond_6
    const/4 v9, 0x1

    goto :goto_1

    :cond_7
    const/4 v9, 0x0

    :goto_1
    or-int/2addr v5, v9

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    if-nez v5, :cond_8

    if-ne v9, v3, :cond_9

    :cond_8
    new-instance v9, LC/c0;

    const/4 v5, 0x5

    invoke-direct {v9, v4, p0, v5}, LC/c0;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v2, v9}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_9
    check-cast v9, LD2/a;

    invoke-static {v9, v2}, LJ/d;->j(LD2/a;LJ/p;)V

    invoke-virtual {v2, v4}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v2, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v0, v5

    invoke-virtual {v2, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v0, v5

    invoke-virtual {v2, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v0, v5

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v0, :cond_a

    if-ne v5, v3, :cond_b

    :cond_a
    new-instance v5, Lo/g;

    const/4 v0, 0x0

    move-object p0, v5

    move-object p1, v4

    move-object p2, v7

    move-object p3, v1

    move-object/from16 p4, v8

    move-object/from16 p5, v0

    invoke-direct/range {p0 .. p5}, Lo/g;-><init>(LS2/i;Lo/d;LJ/c0;LJ/c0;Lu2/d;)V

    invoke-virtual {v2, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_b
    check-cast v5, LD2/e;

    invoke-static {v5, v2, v4}, LJ/d;->g(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-interface {v6}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJ/X0;

    if-nez v0, :cond_c

    iget-object v0, v7, Lo/d;->c:Lo/m;

    :cond_c
    return-object v0
.end method
