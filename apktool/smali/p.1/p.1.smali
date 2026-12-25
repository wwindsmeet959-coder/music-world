.class public final Lp/p;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/o;
.implements Lu0/b0;


# instance fields
.field public q:J

.field public r:Lc0/p;

.field public s:F

.field public t:Lc0/P;

.field public u:J

.field public v:LP0/k;

.field public w:Lc0/H;

.field public x:Lc0/P;


# virtual methods
.method public final M()V
    .locals 2

    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    iput-wide v0, p0, Lp/p;->u:J

    const/4 v0, 0x0

    iput-object v0, p0, Lp/p;->v:LP0/k;

    iput-object v0, p0, Lp/p;->w:Lc0/H;

    iput-object v0, p0, Lp/p;->x:Lc0/P;

    invoke-static {p0}, Lu0/f;->n(Lu0/o;)V

    return-void
.end method

.method public final d(Lu0/F;)V
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v14, p1

    iget-object v1, v0, Lp/p;->t:Lc0/P;

    sget-object v2, Lc0/p;->a:LI0/E;

    if-ne v1, v2, :cond_1

    iget-wide v1, v0, Lp/p;->q:J

    sget-wide v3, Lc0/u;->h:J

    invoke-static {v1, v2, v3, v4}, Lc0/u;->d(JJ)Z

    move-result v1

    if-nez v1, :cond_0

    iget-wide v2, v0, Lp/p;->q:J

    const-wide/16 v6, 0x0

    const/16 v8, 0x7e

    const-wide/16 v4, 0x0

    move-object/from16 v1, p1

    invoke-static/range {v1 .. v8}, Le0/d;->N(Le0/d;JJJI)V

    :cond_0
    iget-object v2, v0, Lp/p;->r:Lc0/p;

    if-eqz v2, :cond_c

    iget v7, v0, Lp/p;->s:F

    const/4 v8, 0x0

    const/16 v9, 0x76

    const-wide/16 v3, 0x0

    const-wide/16 v5, 0x0

    move-object/from16 v1, p1

    invoke-static/range {v1 .. v9}, Le0/d;->b0(Le0/d;Lc0/p;JJFLe0/c;I)V

    goto/16 :goto_4

    :cond_1
    new-instance v1, LE2/w;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iget-object v2, v14, Lu0/F;->d:Le0/b;

    invoke-interface {v2}, Le0/d;->b()J

    move-result-wide v3

    iget-wide v5, v0, Lp/p;->u:J

    invoke-static {v3, v4, v5, v6}, Lb0/f;->a(JJ)Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-virtual/range {p1 .. p1}, Lu0/F;->getLayoutDirection()LP0/k;

    move-result-object v3

    iget-object v4, v0, Lp/p;->v:LP0/k;

    if-ne v3, v4, :cond_2

    iget-object v3, v0, Lp/p;->x:Lc0/P;

    iget-object v4, v0, Lp/p;->t:Lc0/P;

    invoke-static {v3, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    iget-object v3, v0, Lp/p;->w:Lc0/H;

    invoke-static {v3}, LE2/l;->b(Ljava/lang/Object;)V

    iput-object v3, v1, LE2/w;->d:Ljava/lang/Object;

    goto :goto_0

    :cond_2
    new-instance v3, Lh3/e;

    const/4 v4, 0x2

    invoke-direct {v3, v1, v0, v14, v4}, Lh3/e;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {v0, v3}, Lu0/f;->s(LV/p;LD2/a;)V

    :goto_0
    iget-object v3, v1, LE2/w;->d:Ljava/lang/Object;

    check-cast v3, Lc0/H;

    iput-object v3, v0, Lp/p;->w:Lc0/H;

    invoke-interface {v2}, Le0/d;->b()J

    move-result-wide v2

    iput-wide v2, v0, Lp/p;->u:J

    invoke-virtual/range {p1 .. p1}, Lu0/F;->getLayoutDirection()LP0/k;

    move-result-object v2

    iput-object v2, v0, Lp/p;->v:LP0/k;

    iget-object v2, v0, Lp/p;->t:Lc0/P;

    iput-object v2, v0, Lp/p;->x:Lc0/P;

    iget-object v1, v1, LE2/w;->d:Ljava/lang/Object;

    invoke-static {v1}, LE2/l;->b(Ljava/lang/Object;)V

    move-object v15, v1

    check-cast v15, Lc0/H;

    iget-wide v1, v0, Lp/p;->q:J

    sget-wide v3, Lc0/u;->h:J

    invoke-static {v1, v2, v3, v4}, Lc0/u;->d(JJ)Z

    move-result v1

    sget-object v16, Le0/f;->b:Le0/f;

    if-nez v1, :cond_7

    iget-wide v3, v0, Lp/p;->q:J

    instance-of v1, v15, Lc0/F;

    const/4 v12, 0x0

    const/high16 v11, 0x3f800000    # 1.0f

    const/4 v13, 0x3

    if-eqz v1, :cond_3

    move-object v1, v15

    check-cast v1, Lc0/F;

    iget-object v1, v1, Lc0/F;->a:Lb0/d;

    iget v2, v1, Lb0/d;->b:F

    iget v5, v1, Lb0/d;->a:F

    invoke-static {v5, v2}, La/a;->P(FF)J

    move-result-wide v5

    invoke-virtual {v1}, Lb0/d;->c()F

    move-result v2

    invoke-virtual {v1}, Lb0/d;->b()F

    move-result v1

    invoke-static {v2, v1}, Lp3/d;->m(FF)J

    move-result-wide v7

    move-object/from16 v1, p1

    move-wide v2, v3

    move-wide v4, v5

    move-wide v6, v7

    move v8, v11

    move-object/from16 v9, v16

    move-object v10, v12

    move v11, v13

    invoke-virtual/range {v1 .. v11}, Lu0/F;->o0(JJJFLe0/c;Lc0/l;I)V

    goto :goto_2

    :cond_3
    instance-of v1, v15, Lc0/G;

    if-eqz v1, :cond_5

    move-object v1, v15

    check-cast v1, Lc0/G;

    iget-object v2, v1, Lc0/G;->b:Lc0/i;

    if-eqz v2, :cond_4

    :goto_1
    move-object/from16 v1, p1

    move v5, v11

    move-object/from16 v6, v16

    move-object v7, v12

    move v8, v13

    invoke-virtual/range {v1 .. v8}, Lu0/F;->G(Lc0/i;JFLe0/c;Lc0/l;I)V

    goto :goto_2

    :cond_4
    iget-object v1, v1, Lc0/G;->a:Lb0/e;

    iget-wide v5, v1, Lb0/e;->h:J

    invoke-static {v5, v6}, Lb0/a;->b(J)F

    move-result v2

    iget v5, v1, Lb0/e;->b:F

    iget v6, v1, Lb0/e;->a:F

    invoke-static {v6, v5}, La/a;->P(FF)J

    move-result-wide v5

    invoke-virtual {v1}, Lb0/e;->b()F

    move-result v7

    invoke-virtual {v1}, Lb0/e;->a()F

    move-result v1

    invoke-static {v7, v1}, Lp3/d;->m(FF)J

    move-result-wide v7

    invoke-static {v2, v2}, Lp3/l;->f(FF)J

    move-result-wide v9

    move-object/from16 v1, p1

    move-wide v2, v3

    move-wide v4, v5

    move-wide v6, v7

    move-wide v8, v9

    move-object/from16 v10, v16

    invoke-virtual/range {v1 .. v13}, Lu0/F;->O(JJJJLe0/c;FLc0/l;I)V

    goto :goto_2

    :cond_5
    instance-of v1, v15, Lc0/E;

    if-eqz v1, :cond_6

    move-object v1, v15

    check-cast v1, Lc0/E;

    iget-object v2, v1, Lc0/E;->a:Lc0/i;

    goto :goto_1

    :cond_6
    new-instance v1, LB1/c;

    invoke-direct {v1}, Ljava/lang/RuntimeException;-><init>()V

    throw v1

    :cond_7
    :goto_2
    iget-object v3, v0, Lp/p;->r:Lc0/p;

    if-eqz v3, :cond_c

    iget v9, v0, Lp/p;->s:F

    instance-of v1, v15, Lc0/F;

    const/4 v11, 0x0

    const/4 v12, 0x3

    if-eqz v1, :cond_8

    check-cast v15, Lc0/F;

    iget-object v1, v15, Lc0/F;->a:Lb0/d;

    iget v2, v1, Lb0/d;->b:F

    iget v4, v1, Lb0/d;->a:F

    invoke-static {v4, v2}, La/a;->P(FF)J

    move-result-wide v4

    invoke-virtual {v1}, Lb0/d;->c()F

    move-result v2

    invoke-virtual {v1}, Lb0/d;->b()F

    move-result v1

    invoke-static {v2, v1}, Lp3/d;->m(FF)J

    move-result-wide v6

    move-object/from16 v1, p1

    move-object v2, v3

    move-wide v3, v4

    move-wide v5, v6

    move v7, v9

    move-object/from16 v8, v16

    move-object v9, v11

    move v10, v12

    invoke-virtual/range {v1 .. v10}, Lu0/F;->e0(Lc0/p;JJFLe0/c;Lc0/l;I)V

    goto :goto_4

    :cond_8
    instance-of v1, v15, Lc0/G;

    if-eqz v1, :cond_a

    check-cast v15, Lc0/G;

    iget-object v2, v15, Lc0/G;->b:Lc0/i;

    if-eqz v2, :cond_9

    :goto_3
    move-object/from16 v1, p1

    move v4, v9

    move-object/from16 v5, v16

    move-object v6, v11

    move v7, v12

    invoke-virtual/range {v1 .. v7}, Lu0/F;->y(Lc0/I;Lc0/p;FLe0/c;Lc0/l;I)V

    goto :goto_4

    :cond_9
    iget-object v1, v15, Lc0/G;->a:Lb0/e;

    iget-wide v4, v1, Lb0/e;->h:J

    invoke-static {v4, v5}, Lb0/a;->b(J)F

    move-result v2

    iget v4, v1, Lb0/e;->b:F

    iget v5, v1, Lb0/e;->a:F

    invoke-static {v5, v4}, La/a;->P(FF)J

    move-result-wide v4

    invoke-virtual {v1}, Lb0/e;->b()F

    move-result v6

    invoke-virtual {v1}, Lb0/e;->a()F

    move-result v1

    invoke-static {v6, v1}, Lp3/d;->m(FF)J

    move-result-wide v6

    invoke-static {v2, v2}, Lp3/l;->f(FF)J

    move-result-wide v17

    move-object/from16 v1, p1

    move-object v2, v3

    move-wide v3, v4

    move-wide v5, v6

    move-wide/from16 v7, v17

    move-object/from16 v10, v16

    invoke-virtual/range {v1 .. v12}, Lu0/F;->t(Lc0/p;JJJFLe0/c;Lc0/l;I)V

    goto :goto_4

    :cond_a
    instance-of v1, v15, Lc0/E;

    if-eqz v1, :cond_b

    check-cast v15, Lc0/E;

    iget-object v2, v15, Lc0/E;->a:Lc0/i;

    goto :goto_3

    :cond_b
    new-instance v1, LB1/c;

    invoke-direct {v1}, Ljava/lang/RuntimeException;-><init>()V

    throw v1

    :cond_c
    :goto_4
    invoke-virtual/range {p1 .. p1}, Lu0/F;->c()V

    return-void
.end method
