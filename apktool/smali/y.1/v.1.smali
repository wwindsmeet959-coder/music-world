.class public final Ly/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls0/H;


# instance fields
.field public final synthetic a:Ly/b0;

.field public final synthetic b:LD2/c;

.field public final synthetic c:LJ0/w;

.field public final synthetic d:Ly/J0;

.field public final synthetic e:LP0/b;

.field public final synthetic f:I


# direct methods
.method public constructor <init>(Ly/b0;LD2/c;LJ0/w;Ly/J0;LP0/b;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ly/v;->a:Ly/b0;

    iput-object p2, p0, Ly/v;->b:LD2/c;

    iput-object p3, p0, Ly/v;->c:LJ0/w;

    iput-object p4, p0, Ly/v;->d:Ly/J0;

    iput-object p5, p0, Ly/v;->e:LP0/b;

    iput p6, p0, Ly/v;->f:I

    return-void
.end method


# virtual methods
.method public final e(Ls0/J;Ljava/util/List;J)Ls0/I;
    .locals 32

    move-object/from16 v1, p0

    move-wide/from16 v14, p3

    iget-object v0, v1, Ly/v;->a:Ly/b0;

    invoke-static {}, LT/u;->c()LT/i;

    move-result-object v2

    const/16 v16, 0x0

    if-eqz v2, :cond_0

    invoke-virtual {v2}, LT/i;->f()LD2/c;

    move-result-object v3

    goto :goto_0

    :cond_0
    move-object/from16 v3, v16

    :goto_0
    invoke-static {v2}, LT/u;->d(LT/i;)LT/i;

    move-result-object v4

    :try_start_0
    invoke-virtual {v0}, Ly/b0;->d()Ly/D0;

    move-result-object v12
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v2, v4, v3}, LT/u;->f(LT/i;LT/i;LD2/c;)V

    if-eqz v12, :cond_1

    iget-object v2, v12, Ly/D0;->a:LD0/G;

    move-object v13, v2

    goto :goto_1

    :cond_1
    move-object/from16 v13, v16

    :goto_1
    iget-object v2, v0, Ly/b0;->a:Ly/l0;

    invoke-interface/range {p1 .. p1}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v10

    iget v3, v2, Ly/l0;->f:I

    iget-boolean v5, v2, Ly/l0;->e:Z

    iget v6, v2, Ly/l0;->c:I

    if-eqz v13, :cond_7

    iget-object v8, v13, LD0/G;->b:LD0/n;

    iget-object v7, v8, LD0/n;->a:LD0/p;

    invoke-virtual {v7}, LD0/p;->b()Z

    move-result v7

    if-eqz v7, :cond_2

    goto/16 :goto_4

    :cond_2
    iget-object v7, v13, LD0/G;->a:LD0/F;

    iget-object v9, v7, LD0/F;->a:LD0/g;

    iget-object v11, v2, Ly/l0;->a:LD0/g;

    invoke-static {v9, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_7

    iget-object v9, v7, LD0/F;->b:LD0/J;

    iget-object v11, v2, Ly/l0;->b:LD0/J;

    invoke-virtual {v9, v11}, LD0/J;->d(LD0/J;)Z

    move-result v9

    if-eqz v9, :cond_7

    iget-object v9, v7, LD0/F;->c:Ljava/util/List;

    iget-object v11, v2, Ly/l0;->i:Ljava/util/List;

    invoke-static {v9, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_7

    iget v9, v7, LD0/F;->d:I

    if-ne v9, v6, :cond_7

    iget-boolean v9, v7, LD0/F;->e:Z

    if-ne v9, v5, :cond_7

    iget v9, v7, LD0/F;->f:I

    invoke-static {v9, v3}, LG2/a;->r(II)Z

    move-result v9

    if-eqz v9, :cond_7

    iget-object v9, v7, LD0/F;->g:LP0/b;

    iget-object v11, v2, Ly/l0;->g:LP0/b;

    invoke-static {v9, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_7

    iget-object v9, v7, LD0/F;->h:LP0/k;

    if-ne v9, v10, :cond_7

    iget-object v9, v7, LD0/F;->i:LI0/k;

    iget-object v11, v2, Ly/l0;->h:LI0/k;

    invoke-static {v9, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_3

    goto/16 :goto_4

    :cond_3
    invoke-static/range {p3 .. p4}, LP0/a;->j(J)I

    move-result v9

    move/from16 v18, v5

    iget-wide v4, v7, LD0/F;->j:J

    invoke-static {v4, v5}, LP0/a;->j(J)I

    move-result v11

    if-eq v9, v11, :cond_4

    goto/16 :goto_3

    :cond_4
    if-nez v18, :cond_5

    const/4 v9, 0x2

    invoke-static {v3, v9}, LG2/a;->r(II)Z

    move-result v19

    if-nez v19, :cond_5

    goto :goto_2

    :cond_5
    invoke-static/range {p3 .. p4}, LP0/a;->h(J)I

    move-result v9

    invoke-static {v4, v5}, LP0/a;->h(J)I

    move-result v11

    if-ne v9, v11, :cond_6

    invoke-static/range {p3 .. p4}, LP0/a;->g(J)I

    move-result v9

    invoke-static {v4, v5}, LP0/a;->g(J)I

    move-result v4

    if-ne v9, v4, :cond_6

    :goto_2
    new-instance v11, LD0/F;

    iget v9, v7, LD0/F;->f:I

    iget-object v10, v7, LD0/F;->g:LP0/b;

    iget-object v3, v7, LD0/F;->a:LD0/g;

    iget-object v4, v2, Ly/l0;->b:LD0/J;

    iget-object v5, v7, LD0/F;->c:Ljava/util/List;

    iget v6, v7, LD0/F;->d:I

    iget-boolean v2, v7, LD0/F;->e:Z

    move-object/from16 v20, v12

    iget-object v12, v7, LD0/F;->h:LP0/k;

    iget-object v7, v7, LD0/F;->i:LI0/k;

    move/from16 v18, v2

    move-object v2, v11

    move-object/from16 v19, v7

    move/from16 v7, v18

    move-object v1, v8

    move v8, v9

    move-object/from16 v21, v0

    const/4 v0, 0x0

    move-object v9, v10

    move-object v10, v12

    move-object v0, v11

    const/4 v12, 0x1

    move-object/from16 v11, v19

    move-object/from16 v23, v13

    move-object/from16 v22, v20

    move-wide/from16 v12, p3

    invoke-direct/range {v2 .. v13}, LD0/F;-><init>(LD0/g;LD0/J;Ljava/util/List;IZILP0/b;LP0/k;LI0/k;J)V

    iget v2, v1, LD0/n;->d:F

    invoke-static {v2}, Ly/X;->n(F)I

    move-result v2

    iget v3, v1, LD0/n;->e:F

    invoke-static {v3}, Ly/X;->n(F)I

    move-result v3

    invoke-static {v2, v3}, Lp3/d;->f(II)J

    move-result-wide v2

    invoke-static {v14, v15, v2, v3}, Lp3/l;->x(JJ)J

    move-result-wide v2

    new-instance v4, LD0/G;

    invoke-direct {v4, v0, v1, v2, v3}, LD0/G;-><init>(LD0/F;LD0/n;J)V

    goto/16 :goto_d

    :cond_6
    :goto_3
    move-object/from16 v21, v0

    goto :goto_5

    :cond_7
    :goto_4
    move-object/from16 v21, v0

    move/from16 v18, v5

    :goto_5
    move-object/from16 v22, v12

    move-object/from16 v23, v13

    invoke-virtual {v2, v10}, Ly/l0;->a(LP0/k;)V

    invoke-static/range {p3 .. p4}, LP0/a;->j(J)I

    move-result v0

    const v1, 0x7fffffff

    if-nez v18, :cond_8

    const/4 v4, 0x2

    invoke-static {v3, v4}, LG2/a;->r(II)Z

    move-result v5

    if-eqz v5, :cond_9

    :cond_8
    invoke-static/range {p3 .. p4}, LP0/a;->d(J)Z

    move-result v4

    if-eqz v4, :cond_9

    invoke-static/range {p3 .. p4}, LP0/a;->h(J)I

    move-result v4

    goto :goto_6

    :cond_9
    move v4, v1

    :goto_6
    if-nez v18, :cond_a

    const/4 v5, 0x2

    invoke-static {v3, v5}, LG2/a;->r(II)Z

    move-result v7

    if-eqz v7, :cond_a

    const/16 v28, 0x1

    goto :goto_7

    :cond_a
    move/from16 v28, v6

    :goto_7
    const-string v5, "layoutIntrinsics must be called first"

    if-ne v0, v4, :cond_b

    goto :goto_8

    :cond_b
    iget-object v6, v2, Ly/l0;->j:LD0/p;

    if-eqz v6, :cond_13

    invoke-virtual {v6}, LD0/p;->c()F

    move-result v6

    invoke-static {v6}, Ly/X;->n(F)I

    move-result v6

    invoke-static {v6, v0, v4}, LE1/b;->C(III)I

    move-result v4

    :goto_8
    new-instance v0, LD0/n;

    iget-object v6, v2, Ly/l0;->j:LD0/p;

    if-eqz v6, :cond_12

    invoke-static/range {p3 .. p4}, LP0/a;->g(J)I

    move-result v5

    const v7, 0x3fffe

    const/4 v8, 0x0

    invoke-static {v8, v7}, Ljava/lang/Math;->min(II)I

    move-result v9

    if-ne v4, v1, :cond_c

    move v4, v1

    goto :goto_9

    :cond_c
    invoke-static {v4, v7}, Ljava/lang/Math;->min(II)I

    move-result v4

    :goto_9
    if-ne v4, v1, :cond_d

    move v7, v9

    goto :goto_a

    :cond_d
    move v7, v4

    :goto_a
    invoke-static {v7}, Lp3/l;->o(I)I

    move-result v7

    if-ne v5, v1, :cond_e

    :goto_b
    const/4 v5, 0x0

    goto :goto_c

    :cond_e
    invoke-static {v7, v5}, Ljava/lang/Math;->min(II)I

    move-result v1

    goto :goto_b

    :goto_c
    invoke-static {v7, v5}, Ljava/lang/Math;->min(II)I

    move-result v7

    invoke-static {v9, v4, v7, v1}, Lp3/l;->d(IIII)J

    move-result-wide v26

    const/4 v1, 0x2

    invoke-static {v3, v1}, LG2/a;->r(II)Z

    move-result v29

    move-object/from16 v24, v0

    move-object/from16 v25, v6

    invoke-direct/range {v24 .. v29}, LD0/n;-><init>(LD0/p;JIZ)V

    iget v1, v0, LD0/n;->d:F

    invoke-static {v1}, Ly/X;->n(F)I

    move-result v1

    iget v3, v0, LD0/n;->e:F

    invoke-static {v3}, Ly/X;->n(F)I

    move-result v3

    invoke-static {v1, v3}, Lp3/d;->f(II)J

    move-result-wide v3

    invoke-static {v14, v15, v3, v4}, Lp3/l;->x(JJ)J

    move-result-wide v12

    new-instance v1, LD0/G;

    new-instance v11, LD0/F;

    iget v8, v2, Ly/l0;->f:I

    iget-object v9, v2, Ly/l0;->g:LP0/b;

    iget-object v3, v2, Ly/l0;->a:LD0/g;

    iget-object v4, v2, Ly/l0;->b:LD0/J;

    iget-object v5, v2, Ly/l0;->i:Ljava/util/List;

    iget v6, v2, Ly/l0;->c:I

    iget-boolean v7, v2, Ly/l0;->e:Z

    iget-object v2, v2, Ly/l0;->h:LI0/k;

    move-object/from16 v17, v2

    move-object v2, v11

    move-object v14, v11

    move-object/from16 v11, v17

    move-wide/from16 v30, v12

    move-wide/from16 v12, p3

    invoke-direct/range {v2 .. v13}, LD0/F;-><init>(LD0/g;LD0/J;Ljava/util/List;IZILP0/b;LP0/k;LI0/k;J)V

    move-wide/from16 v2, v30

    invoke-direct {v1, v14, v0, v2, v3}, LD0/G;-><init>(LD0/F;LD0/n;J)V

    move-object v4, v1

    :goto_d
    const/16 v0, 0x20

    iget-wide v1, v4, LD0/G;->c:J

    shr-long v5, v1, v0

    long-to-int v0, v5

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const-wide v5, 0xffffffffL

    and-long/2addr v1, v5

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    move-object/from16 v2, v23

    invoke-static {v2, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_10

    new-instance v2, Ly/D0;

    move-object/from16 v3, v22

    if-eqz v3, :cond_f

    iget-object v3, v3, Ly/D0;->c:Ls0/r;

    goto :goto_e

    :cond_f
    move-object/from16 v3, v16

    :goto_e
    invoke-direct {v2, v4, v3}, Ly/D0;-><init>(LD0/G;Ls0/r;)V

    move-object/from16 v3, v21

    iget-object v5, v3, Ly/b0;->i:LJ/j0;

    invoke-virtual {v5, v2}, LJ/j0;->setValue(Ljava/lang/Object;)V

    const/4 v2, 0x0

    iput-boolean v2, v3, Ly/b0;->p:Z

    move-object/from16 v6, p0

    iget-object v2, v6, Ly/v;->b:LD2/c;

    invoke-interface {v2, v4}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, v6, Ly/v;->c:LJ0/w;

    iget-object v5, v6, Ly/v;->d:Ly/J0;

    invoke-static {v3, v2, v5}, Ly/X;->t(Ly/b0;LJ0/w;Ly/J0;)V

    goto :goto_f

    :cond_10
    move-object/from16 v6, p0

    move-object/from16 v3, v21

    :goto_f
    iget v2, v6, Ly/v;->f:I

    const/4 v5, 0x1

    if-ne v2, v5, :cond_11

    iget-object v2, v4, LD0/G;->b:LD0/n;

    const/4 v5, 0x0

    invoke-virtual {v2, v5}, LD0/n;->b(I)F

    move-result v2

    invoke-static {v2}, Ly/X;->n(F)I

    move-result v9

    goto :goto_10

    :cond_11
    const/4 v5, 0x0

    move v9, v5

    :goto_10
    iget-object v2, v6, Ly/v;->e:LP0/b;

    invoke-interface {v2, v9}, LP0/b;->r0(I)F

    move-result v2

    new-instance v5, LP0/e;

    invoke-direct {v5, v2}, LP0/e;-><init>(F)V

    iget-object v2, v3, Ly/b0;->g:LJ/j0;

    invoke-virtual {v2, v5}, LJ/j0;->setValue(Ljava/lang/Object;)V

    sget-object v2, Ls0/c;->a:Ls0/n;

    iget v3, v4, LD0/G;->d:F

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    new-instance v5, Lq2/i;

    invoke-direct {v5, v2, v3}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v2, Ls0/c;->b:Ls0/n;

    iget v3, v4, LD0/G;->e:F

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    new-instance v4, Lq2/i;

    invoke-direct {v4, v2, v3}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v5, v4}, [Lq2/i;

    move-result-object v2

    invoke-static {v2}, Lr2/x;->o([Lq2/i;)Ljava/util/Map;

    move-result-object v2

    sget-object v3, Ly/i;->g:Ly/i;

    move-object/from16 v4, p1

    invoke-interface {v4, v0, v1, v2, v3}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object v0

    return-object v0

    :cond_12
    move-object/from16 v6, p0

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_13
    move-object/from16 v6, p0

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :catchall_0
    move-exception v0

    move-object v6, v1

    move-object v1, v0

    invoke-static {v2, v4, v3}, LT/u;->f(LT/i;LT/i;LD2/c;)V

    throw v1
.end method

.method public final f(Ls0/o;Ljava/util/List;I)I
    .locals 0

    iget-object p2, p0, Ly/v;->a:Ly/b0;

    iget-object p3, p2, Ly/b0;->a:Ly/l0;

    invoke-interface {p1}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object p1

    invoke-virtual {p3, p1}, Ly/l0;->a(LP0/k;)V

    iget-object p1, p2, Ly/b0;->a:Ly/l0;

    iget-object p1, p1, Ly/l0;->j:LD0/p;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, LD0/p;->c()F

    move-result p1

    invoke-static {p1}, Ly/X;->n(F)I

    move-result p1

    return p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "layoutIntrinsics must be called first"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
