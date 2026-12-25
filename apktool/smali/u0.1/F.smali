.class public final Lu0/F;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le0/d;


# instance fields
.field public final d:Le0/b;

.field public e:Lu0/o;


# direct methods
.method public constructor <init>()V
    .locals 1

    new-instance v0, Le0/b;

    invoke-direct {v0}, Le0/b;-><init>()V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lu0/F;->d:Le0/b;

    return-void
.end method


# virtual methods
.method public final A(F)J
    .locals 2

    iget-object v0, p0, Lu0/F;->d:Le0/b;

    invoke-interface {v0, p1}, LP0/b;->A(F)J

    move-result-wide v0

    return-wide v0
.end method

.method public final D(J)J
    .locals 1

    iget-object v0, p0, Lu0/F;->d:Le0/b;

    invoke-interface {v0, p1, p2}, LP0/b;->D(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final E(F)F
    .locals 1

    iget-object v0, p0, Lu0/F;->d:Le0/b;

    invoke-virtual {v0}, Le0/b;->a()F

    move-result v0

    mul-float/2addr v0, p1

    return v0
.end method

.method public final G(Lc0/i;JFLe0/c;Lc0/l;I)V
    .locals 8

    iget-object v0, p0, Lu0/F;->d:Le0/b;

    move-object v1, p1

    move-wide v2, p2

    move v4, p4

    move-object v5, p5

    move-object v6, p6

    move v7, p7

    invoke-virtual/range {v0 .. v7}, Le0/b;->G(Lc0/i;JFLe0/c;Lc0/l;I)V

    return-void
.end method

.method public final I()LI0/h;
    .locals 1

    iget-object v0, p0, Lu0/F;->d:Le0/b;

    iget-object v0, v0, Le0/b;->e:LI0/h;

    return-object v0
.end method

.method public final L(J)F
    .locals 1

    iget-object v0, p0, Lu0/F;->d:Le0/b;

    invoke-interface {v0, p1, p2}, LP0/b;->L(J)F

    move-result p1

    return p1
.end method

.method public final O(JJJJLe0/c;FLc0/l;I)V
    .locals 14

    move-object v0, p0

    iget-object v1, v0, Lu0/F;->d:Le0/b;

    move-wide v2, p1

    move-wide/from16 v4, p3

    move-wide/from16 v6, p5

    move-wide/from16 v8, p7

    move-object/from16 v10, p9

    move/from16 v11, p10

    move-object/from16 v12, p11

    move/from16 v13, p12

    invoke-virtual/range {v1 .. v13}, Le0/b;->O(JJJJLe0/c;FLc0/l;I)V

    return-void
.end method

.method public final P(JJJFLe0/c;Lc0/l;I)V
    .locals 12

    move-object v0, p0

    iget-object v1, v0, Lu0/F;->d:Le0/b;

    move-wide v2, p1

    move-wide v4, p3

    move-wide/from16 v6, p5

    move/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move/from16 v11, p10

    invoke-virtual/range {v1 .. v11}, Le0/b;->P(JJJFLe0/c;Lc0/l;I)V

    return-void
.end method

.method public final S(F)I
    .locals 1

    iget-object v0, p0, Lu0/F;->d:Le0/b;

    invoke-interface {v0, p1}, LP0/b;->S(F)I

    move-result p1

    return p1
.end method

.method public final W()J
    .locals 2

    iget-object v0, p0, Lu0/F;->d:Le0/b;

    invoke-interface {v0}, Le0/d;->W()J

    move-result-wide v0

    return-wide v0
.end method

.method public final Z(J)J
    .locals 1

    iget-object v0, p0, Lu0/F;->d:Le0/b;

    invoke-interface {v0, p1, p2}, LP0/b;->Z(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final a()F
    .locals 1

    iget-object v0, p0, Lu0/F;->d:Le0/b;

    invoke-virtual {v0}, Le0/b;->a()F

    move-result v0

    return v0
.end method

.method public final b()J
    .locals 2

    iget-object v0, p0, Lu0/F;->d:Le0/b;

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v0

    return-wide v0
.end method

.method public final c()V
    .locals 12

    iget-object v0, p0, Lu0/F;->d:Le0/b;

    iget-object v1, v0, Le0/b;->e:LI0/h;

    invoke-virtual {v1}, LI0/h;->j()Lc0/r;

    move-result-object v1

    iget-object v2, p0, Lu0/F;->e:Lu0/o;

    invoke-static {v2}, LE2/l;->b(Ljava/lang/Object;)V

    move-object v3, v2

    check-cast v3, LV/p;

    iget-object v4, v3, LV/p;->d:LV/p;

    iget-object v4, v4, LV/p;->i:LV/p;

    const/4 v9, 0x4

    const/4 v10, 0x0

    if-nez v4, :cond_1

    :cond_0
    :goto_0
    move-object v4, v10

    goto :goto_2

    :cond_1
    iget v5, v4, LV/p;->g:I

    and-int/2addr v5, v9

    if-nez v5, :cond_2

    goto :goto_0

    :cond_2
    :goto_1
    if-eqz v4, :cond_0

    iget v5, v4, LV/p;->f:I

    and-int/lit8 v6, v5, 0x2

    if-eqz v6, :cond_3

    goto :goto_0

    :cond_3
    and-int/lit8 v5, v5, 0x4

    if-eqz v5, :cond_4

    goto :goto_2

    :cond_4
    iget-object v4, v4, LV/p;->i:LV/p;

    goto :goto_1

    :goto_2
    if-eqz v4, :cond_c

    move-object v11, v10

    :goto_3
    if-eqz v4, :cond_e

    instance-of v2, v4, Lu0/o;

    if-eqz v2, :cond_5

    move-object v7, v4

    check-cast v7, Lu0/o;

    iget-object v2, v0, Le0/b;->e:LI0/h;

    iget-object v2, v2, LI0/h;->f:Ljava/lang/Object;

    move-object v8, v2

    check-cast v8, Lf0/b;

    invoke-static {v7, v9}, Lu0/f;->t(Lu0/m;I)Lu0/Z;

    move-result-object v6

    iget-wide v2, v6, Ls0/Q;->f:J

    invoke-static {v2, v3}, Lp3/d;->R(J)J

    move-result-wide v4

    iget-object v2, v6, Lu0/Z;->o:Lu0/D;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Lu0/G;->a(Lu0/D;)Lu0/f0;

    move-result-object v2

    check-cast v2, Lv0/t;

    invoke-virtual {v2}, Lv0/t;->getSharedDrawScope()Lu0/F;

    move-result-object v2

    move-object v3, v1

    invoke-virtual/range {v2 .. v8}, Lu0/F;->d(Lc0/r;JLu0/Z;Lu0/o;Lf0/b;)V

    goto :goto_6

    :cond_5
    iget v2, v4, LV/p;->f:I

    and-int/2addr v2, v9

    if-eqz v2, :cond_b

    instance-of v2, v4, Lu0/n;

    if-eqz v2, :cond_b

    move-object v2, v4

    check-cast v2, Lu0/n;

    iget-object v2, v2, Lu0/n;->r:LV/p;

    const/4 v3, 0x0

    :goto_4
    const/4 v5, 0x1

    if-eqz v2, :cond_a

    iget v6, v2, LV/p;->f:I

    and-int/2addr v6, v9

    if-eqz v6, :cond_9

    add-int/lit8 v3, v3, 0x1

    if-ne v3, v5, :cond_6

    move-object v4, v2

    goto :goto_5

    :cond_6
    if-nez v11, :cond_7

    new-instance v11, LL/d;

    const/16 v5, 0x10

    new-array v5, v5, [LV/p;

    invoke-direct {v11, v5}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_7
    if-eqz v4, :cond_8

    invoke-virtual {v11, v4}, LL/d;->c(Ljava/lang/Object;)V

    move-object v4, v10

    :cond_8
    invoke-virtual {v11, v2}, LL/d;->c(Ljava/lang/Object;)V

    :cond_9
    :goto_5
    iget-object v2, v2, LV/p;->i:LV/p;

    goto :goto_4

    :cond_a
    if-ne v3, v5, :cond_b

    goto :goto_3

    :cond_b
    :goto_6
    invoke-static {v11}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object v4

    goto :goto_3

    :cond_c
    invoke-static {v2, v9}, Lu0/f;->t(Lu0/m;I)Lu0/Z;

    move-result-object v2

    invoke-virtual {v2}, Lu0/Z;->V0()LV/p;

    move-result-object v4

    iget-object v3, v3, LV/p;->d:LV/p;

    if-ne v4, v3, :cond_d

    iget-object v2, v2, Lu0/Z;->p:Lu0/Z;

    invoke-static {v2}, LE2/l;->b(Ljava/lang/Object;)V

    :cond_d
    iget-object v0, v0, Le0/b;->e:LI0/h;

    iget-object v0, v0, LI0/h;->f:Ljava/lang/Object;

    check-cast v0, Lf0/b;

    invoke-virtual {v2, v1, v0}, Lu0/Z;->h1(Lc0/r;Lf0/b;)V

    :cond_e
    return-void
.end method

.method public final c0(J)F
    .locals 1

    iget-object v0, p0, Lu0/F;->d:Le0/b;

    invoke-interface {v0, p1, p2}, LP0/b;->c0(J)F

    move-result p1

    return p1
.end method

.method public final d(Lc0/r;JLu0/Z;Lu0/o;Lf0/b;)V
    .locals 9

    iget-object v0, p0, Lu0/F;->e:Lu0/o;

    iput-object p5, p0, Lu0/F;->e:Lu0/o;

    iget-object v1, p4, Lu0/Z;->o:Lu0/D;

    iget-object v1, v1, Lu0/D;->u:LP0/k;

    iget-object v2, p0, Lu0/F;->d:Le0/b;

    iget-object v3, v2, Le0/b;->e:LI0/h;

    invoke-virtual {v3}, LI0/h;->l()LP0/b;

    move-result-object v3

    iget-object v2, v2, Le0/b;->e:LI0/h;

    invoke-virtual {v2}, LI0/h;->n()LP0/k;

    move-result-object v4

    invoke-virtual {v2}, LI0/h;->j()Lc0/r;

    move-result-object v5

    invoke-virtual {v2}, LI0/h;->o()J

    move-result-wide v6

    iget-object v8, v2, LI0/h;->f:Ljava/lang/Object;

    check-cast v8, Lf0/b;

    invoke-virtual {v2, p4}, LI0/h;->w(LP0/b;)V

    invoke-virtual {v2, v1}, LI0/h;->y(LP0/k;)V

    invoke-virtual {v2, p1}, LI0/h;->v(Lc0/r;)V

    invoke-virtual {v2, p2, p3}, LI0/h;->z(J)V

    iput-object p6, v2, LI0/h;->f:Ljava/lang/Object;

    invoke-interface {p1}, Lc0/r;->n()V

    :try_start_0
    invoke-interface {p5, p0}, Lu0/o;->d(Lu0/F;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-interface {p1}, Lc0/r;->l()V

    invoke-virtual {v2, v3}, LI0/h;->w(LP0/b;)V

    invoke-virtual {v2, v4}, LI0/h;->y(LP0/k;)V

    invoke-virtual {v2, v5}, LI0/h;->v(Lc0/r;)V

    invoke-virtual {v2, v6, v7}, LI0/h;->z(J)V

    iput-object v8, v2, LI0/h;->f:Ljava/lang/Object;

    iput-object v0, p0, Lu0/F;->e:Lu0/o;

    return-void

    :catchall_0
    move-exception p2

    invoke-interface {p1}, Lc0/r;->l()V

    invoke-virtual {v2, v3}, LI0/h;->w(LP0/b;)V

    invoke-virtual {v2, v4}, LI0/h;->y(LP0/k;)V

    invoke-virtual {v2, v5}, LI0/h;->v(Lc0/r;)V

    invoke-virtual {v2, v6, v7}, LI0/h;->z(J)V

    iput-object v8, v2, LI0/h;->f:Ljava/lang/Object;

    throw p2
.end method

.method public final e0(Lc0/p;JJFLe0/c;Lc0/l;I)V
    .locals 11

    move-object v0, p0

    iget-object v1, v0, Lu0/F;->d:Le0/b;

    move-object v2, p1

    move-wide v3, p2

    move-wide v5, p4

    move/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move/from16 v10, p9

    invoke-virtual/range {v1 .. v10}, Le0/b;->e0(Lc0/p;JJFLe0/c;Lc0/l;I)V

    return-void
.end method

.method public final f(Lc0/g;JJJJFLe0/c;Lc0/l;II)V
    .locals 16

    move-object/from16 v0, p0

    iget-object v1, v0, Lu0/F;->d:Le0/b;

    move-object/from16 v2, p1

    move-wide/from16 v3, p2

    move-wide/from16 v5, p4

    move-wide/from16 v7, p6

    move-wide/from16 v9, p8

    move/from16 v11, p10

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move/from16 v14, p13

    move/from16 v15, p14

    invoke-virtual/range {v1 .. v15}, Le0/b;->f(Lc0/g;JJJJFLe0/c;Lc0/l;II)V

    return-void
.end method

.method public final g(JJJFLe0/c;Lc0/l;I)V
    .locals 12

    move-object v0, p0

    iget-object v1, v0, Lu0/F;->d:Le0/b;

    move-wide v2, p1

    move-wide v4, p3

    move-wide/from16 v6, p5

    move/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move/from16 v11, p10

    invoke-virtual/range {v1 .. v11}, Le0/b;->g(JJJFLe0/c;Lc0/l;I)V

    return-void
.end method

.method public final getLayoutDirection()LP0/k;
    .locals 1

    iget-object v0, p0, Lu0/F;->d:Le0/b;

    iget-object v0, v0, Le0/b;->d:Le0/a;

    iget-object v0, v0, Le0/a;->b:LP0/k;

    return-object v0
.end method

.method public final h0(JFJFLe0/c;Lc0/l;I)V
    .locals 11

    move-object v0, p0

    iget-object v1, v0, Lu0/F;->d:Le0/b;

    move-wide v2, p1

    move v4, p3

    move-wide v5, p4

    move/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move/from16 v10, p9

    invoke-virtual/range {v1 .. v10}, Le0/b;->h0(JFJFLe0/c;Lc0/l;I)V

    return-void
.end method

.method public final l0(F)J
    .locals 2

    iget-object v0, p0, Lu0/F;->d:Le0/b;

    invoke-interface {v0, p1}, LP0/b;->l0(F)J

    move-result-wide v0

    return-wide v0
.end method

.method public final o0(JJJFLe0/c;Lc0/l;I)V
    .locals 12

    move-object v0, p0

    iget-object v1, v0, Lu0/F;->d:Le0/b;

    move-wide v2, p1

    move-wide v4, p3

    move-wide/from16 v6, p5

    move/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move/from16 v11, p10

    invoke-virtual/range {v1 .. v11}, Le0/b;->o0(JJJFLe0/c;Lc0/l;I)V

    return-void
.end method

.method public final p()F
    .locals 1

    iget-object v0, p0, Lu0/F;->d:Le0/b;

    invoke-virtual {v0}, Le0/b;->p()F

    move-result v0

    return v0
.end method

.method public final r(JJJFIFLc0/l;I)V
    .locals 13

    move-object v0, p0

    iget-object v1, v0, Lu0/F;->d:Le0/b;

    move-wide v2, p1

    move-wide/from16 v4, p3

    move-wide/from16 v6, p5

    move/from16 v8, p7

    move/from16 v9, p8

    move/from16 v10, p9

    move-object/from16 v11, p10

    move/from16 v12, p11

    invoke-virtual/range {v1 .. v12}, Le0/b;->r(JJJFIFLc0/l;I)V

    return-void
.end method

.method public final r0(I)F
    .locals 1

    iget-object v0, p0, Lu0/F;->d:Le0/b;

    invoke-interface {v0, p1}, LP0/b;->r0(I)F

    move-result p1

    return p1
.end method

.method public final s0(F)F
    .locals 1

    iget-object v0, p0, Lu0/F;->d:Le0/b;

    invoke-virtual {v0}, Le0/b;->a()F

    move-result v0

    div-float/2addr p1, v0

    return p1
.end method

.method public final t(Lc0/p;JJJFLe0/c;Lc0/l;I)V
    .locals 13

    move-object v0, p0

    iget-object v1, v0, Lu0/F;->d:Le0/b;

    move-object v2, p1

    move-wide v3, p2

    move-wide/from16 v5, p4

    move-wide/from16 v7, p6

    move/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v11, p10

    move/from16 v12, p11

    invoke-virtual/range {v1 .. v12}, Le0/b;->t(Lc0/p;JJJFLe0/c;Lc0/l;I)V

    return-void
.end method

.method public final v0(Lc0/N;FJFLe0/c;Lc0/l;I)V
    .locals 10

    move-object v0, p0

    iget-object v1, v0, Lu0/F;->d:Le0/b;

    move-object v2, p1

    move v3, p2

    move-wide v4, p3

    move v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move/from16 v9, p8

    invoke-virtual/range {v1 .. v9}, Le0/b;->v0(Lc0/N;FJFLe0/c;Lc0/l;I)V

    return-void
.end method

.method public final y(Lc0/I;Lc0/p;FLe0/c;Lc0/l;I)V
    .locals 7

    iget-object v0, p0, Lu0/F;->d:Le0/b;

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move-object v4, p4

    move-object v5, p5

    move v6, p6

    invoke-virtual/range {v0 .. v6}, Le0/b;->y(Lc0/I;Lc0/p;FLe0/c;Lc0/l;I)V

    return-void
.end method
