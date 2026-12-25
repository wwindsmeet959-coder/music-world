.class public final LB/i;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/w;
.implements Lu0/o;
.implements Lu0/m0;


# instance fields
.field public A:LA/G;

.field public B:LD2/c;

.field public C:Ljava/util/Map;

.field public D:LB/d;

.field public E:LB/g;

.field public F:LB/f;

.field public q:LD0/g;

.field public r:LD0/J;

.field public s:LI0/k;

.field public t:LD2/c;

.field public u:I

.field public v:Z

.field public w:I

.field public x:I

.field public y:Ljava/util/List;

.field public z:LD2/c;


# virtual methods
.method public final B(LB0/i;)V
    .locals 7

    const/4 v0, 0x2

    iget-object v1, p0, LB/i;->E:LB/g;

    if-nez v1, :cond_0

    new-instance v1, LB/g;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LB/g;-><init>(LB/i;I)V

    iput-object v1, p0, LB/i;->E:LB/g;

    :cond_0
    iget-object v2, p0, LB/i;->q:LD0/g;

    sget-object v3, LB0/s;->a:[LL2/e;

    sget-object v3, LB0/q;->t:LB0/t;

    invoke-static {v2}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    invoke-virtual {p1, v3, v2}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    iget-object v2, p0, LB/i;->F:LB/f;

    if-eqz v2, :cond_1

    iget-object v3, v2, LB/f;->b:LD0/g;

    sget-object v4, LB0/q;->u:LB0/t;

    sget-object v5, LB0/s;->a:[LL2/e;

    const/16 v6, 0xe

    aget-object v6, v5, v6

    invoke-virtual {v4, p1, v3}, LB0/t;->a(LB0/i;Ljava/lang/Object;)V

    iget-boolean v2, v2, LB/f;->c:Z

    sget-object v3, LB0/q;->v:LB0/t;

    const/16 v4, 0xf

    aget-object v4, v5, v4

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v3, p1, v2}, LB0/t;->a(LB0/i;Ljava/lang/Object;)V

    :cond_1
    new-instance v2, LB/g;

    const/4 v3, 0x1

    invoke-direct {v2, p0, v3}, LB/g;-><init>(LB/i;I)V

    sget-object v3, LB0/h;->j:LB0/t;

    new-instance v4, LB0/a;

    const/4 v5, 0x0

    invoke-direct {v4, v5, v2}, LB0/a;-><init>(Ljava/lang/String;Lq2/e;)V

    invoke-virtual {p1, v3, v4}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    new-instance v2, LB/g;

    invoke-direct {v2, p0, v0}, LB/g;-><init>(LB/i;I)V

    sget-object v3, LB0/h;->k:LB0/t;

    new-instance v4, LB0/a;

    invoke-direct {v4, v5, v2}, LB0/a;-><init>(Ljava/lang/String;Lq2/e;)V

    invoke-virtual {p1, v3, v4}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    new-instance v2, LA/z;

    invoke-direct {v2, v0, p0}, LA/z;-><init>(ILjava/lang/Object;)V

    sget-object v0, LB0/h;->l:LB0/t;

    new-instance v3, LB0/a;

    invoke-direct {v3, v5, v2}, LB0/a;-><init>(Ljava/lang/String;Lq2/e;)V

    invoke-virtual {p1, v0, v3}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    invoke-static {p1, v1}, LB0/s;->c(LB0/i;LD2/c;)V

    return-void
.end method

.method public final H(Lu0/N;Ls0/G;I)I
    .locals 0

    invoke-virtual {p0, p1}, LB/i;->J0(LP0/b;)LB/d;

    move-result-object p2

    invoke-interface {p1}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object p1

    invoke-virtual {p2, p3, p1}, LB/d;->a(ILP0/k;)I

    move-result p1

    return p1
.end method

.method public final I0()LB/d;
    .locals 10

    iget-object v0, p0, LB/i;->D:LB/d;

    if-nez v0, :cond_0

    new-instance v0, LB/d;

    iget-object v2, p0, LB/i;->q:LD0/g;

    iget-object v3, p0, LB/i;->r:LD0/J;

    iget-object v4, p0, LB/i;->s:LI0/k;

    iget v5, p0, LB/i;->u:I

    iget-boolean v6, p0, LB/i;->v:Z

    iget v7, p0, LB/i;->w:I

    iget v8, p0, LB/i;->x:I

    iget-object v9, p0, LB/i;->y:Ljava/util/List;

    move-object v1, v0

    invoke-direct/range {v1 .. v9}, LB/d;-><init>(LD0/g;LD0/J;LI0/k;IZIILjava/util/List;)V

    iput-object v0, p0, LB/i;->D:LB/d;

    :cond_0
    iget-object v0, p0, LB/i;->D:LB/d;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    return-object v0
.end method

.method public final J0(LP0/b;)LB/d;
    .locals 2

    iget-object v0, p0, LB/i;->F:LB/f;

    if-eqz v0, :cond_0

    iget-boolean v1, v0, LB/f;->c:Z

    if-eqz v1, :cond_0

    iget-object v0, v0, LB/f;->d:LB/d;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, LB/d;->c(LP0/b;)V

    return-object v0

    :cond_0
    invoke-virtual {p0}, LB/i;->I0()LB/d;

    move-result-object v0

    invoke-virtual {v0, p1}, LB/d;->c(LP0/b;)V

    return-object v0
.end method

.method public final V(Lu0/N;Ls0/G;I)I
    .locals 0

    invoke-virtual {p0, p1}, LB/i;->J0(LP0/b;)LB/d;

    move-result-object p2

    invoke-interface {p1}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object p1

    invoke-virtual {p2, p3, p1}, LB/d;->a(ILP0/k;)I

    move-result p1

    return p1
.end method

.method public final d(Lu0/F;)V
    .locals 13

    iget-boolean v0, p0, LV/p;->p:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p1, Lu0/F;->d:Le0/b;

    iget-object v0, v0, Le0/b;->e:LI0/h;

    invoke-virtual {v0}, LI0/h;->j()Lc0/r;

    move-result-object v0

    invoke-virtual {p0, p1}, LB/i;->J0(LP0/b;)LB/d;

    move-result-object v1

    iget-object v1, v1, LB/d;->n:LD0/G;

    if-eqz v1, :cond_14

    iget-wide v2, v1, LD0/G;->c:J

    const/16 v4, 0x20

    shr-long v5, v2, v4

    long-to-int v5, v5

    int-to-float v5, v5

    iget-object v1, v1, LD0/G;->b:LD0/n;

    iget v6, v1, LD0/n;->d:F

    cmpg-float v5, v5, v6

    const/4 v8, 0x1

    const/4 v9, 0x0

    const-wide v6, 0xffffffffL

    if-gez v5, :cond_1

    goto :goto_0

    :cond_1
    iget-boolean v5, v1, LD0/n;->c:Z

    if-nez v5, :cond_3

    and-long v10, v2, v6

    long-to-int v5, v10

    int-to-float v5, v5

    iget v10, v1, LD0/n;->e:F

    cmpg-float v5, v5, v10

    if-gez v5, :cond_2

    goto :goto_0

    :cond_2
    move v5, v9

    goto :goto_1

    :cond_3
    :goto_0
    move v5, v8

    :goto_1
    if-eqz v5, :cond_4

    iget v5, p0, LB/i;->u:I

    const/4 v10, 0x3

    invoke-static {v5, v10}, LG2/a;->r(II)Z

    move-result v5

    if-nez v5, :cond_4

    move v10, v8

    goto :goto_2

    :cond_4
    move v10, v9

    :goto_2
    if-eqz v10, :cond_5

    shr-long v4, v2, v4

    long-to-int v4, v4

    int-to-float v4, v4

    and-long/2addr v2, v6

    long-to-int v2, v2

    int-to-float v2, v2

    const-wide/16 v5, 0x0

    invoke-static {v4, v2}, Lp3/d;->m(FF)J

    move-result-wide v2

    invoke-static {v5, v6, v2, v3}, Landroid/support/v4/media/session/b;->k(JJ)Lb0/d;

    move-result-object v2

    invoke-interface {v0}, Lc0/r;->n()V

    invoke-static {v0, v2}, Lc0/r;->c(Lc0/r;Lb0/d;)V

    :cond_5
    :try_start_0
    iget-object v2, p0, LB/i;->r:LD0/J;

    iget-object v2, v2, LD0/J;->a:LD0/B;

    iget-object v3, v2, LD0/B;->m:LO0/h;

    if-nez v3, :cond_6

    sget-object v3, LO0/h;->b:LO0/h;

    :cond_6
    move-object v6, v3

    iget-object v3, v2, LD0/B;->n:Lc0/O;

    if-nez v3, :cond_7

    sget-object v3, Lc0/O;->d:Lc0/O;

    :cond_7
    move-object v5, v3

    iget-object v3, v2, LD0/B;->o:Le0/c;

    if-nez v3, :cond_8

    sget-object v3, Le0/f;->b:Le0/f;

    :cond_8
    move-object v7, v3

    goto :goto_3

    :catchall_0
    move-exception p1

    goto/16 :goto_a

    :goto_3
    iget-object v2, v2, LD0/B;->a:LO0/l;

    invoke-interface {v2}, LO0/l;->c()Lc0/p;

    move-result-object v3

    if-eqz v3, :cond_9

    iget-object v2, p0, LB/i;->r:LD0/J;

    iget-object v2, v2, LD0/J;->a:LD0/B;

    iget-object v2, v2, LD0/B;->a:LO0/l;

    invoke-interface {v2}, LO0/l;->a()F

    move-result v4

    move-object v2, v0

    invoke-static/range {v1 .. v7}, LD0/n;->h(LD0/n;Lc0/r;Lc0/p;FLc0/O;LO0/h;Le0/c;)V

    goto :goto_7

    :cond_9
    iget-object v2, p0, LB/i;->A:LA/G;

    if-eqz v2, :cond_a

    invoke-virtual {v2}, LA/G;->p()J

    move-result-wide v2

    goto :goto_4

    :cond_a
    sget-wide v2, Lc0/u;->h:J

    :goto_4
    const-wide/16 v11, 0x10

    cmp-long v4, v2, v11

    if-eqz v4, :cond_b

    :goto_5
    move-wide v3, v2

    goto :goto_6

    :cond_b
    iget-object v2, p0, LB/i;->r:LD0/J;

    invoke-virtual {v2}, LD0/J;->c()J

    move-result-wide v2

    cmp-long v2, v2, v11

    if-eqz v2, :cond_c

    iget-object v2, p0, LB/i;->r:LD0/J;

    invoke-virtual {v2}, LD0/J;->c()J

    move-result-wide v2

    goto :goto_5

    :cond_c
    sget-wide v2, Lc0/u;->b:J

    goto :goto_5

    :goto_6
    move-object v2, v0

    invoke-static/range {v1 .. v7}, LD0/n;->g(LD0/n;Lc0/r;JLc0/O;LO0/h;Le0/c;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_7
    if-eqz v10, :cond_d

    invoke-interface {v0}, Lc0/r;->l()V

    :cond_d
    iget-object v0, p0, LB/i;->F:LB/f;

    if-eqz v0, :cond_e

    iget-boolean v0, v0, LB/f;->c:Z

    if-ne v0, v8, :cond_e

    move v0, v9

    goto :goto_8

    :cond_e
    iget-object v0, p0, LB/i;->q:LD0/g;

    invoke-static {v0}, Lp3/l;->Q(LD0/g;)Z

    move-result v0

    :goto_8
    if-nez v0, :cond_11

    iget-object v0, p0, LB/i;->y:Ljava/util/List;

    if-eqz v0, :cond_10

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_f

    goto :goto_9

    :cond_f
    move v8, v9

    :cond_10
    :goto_9
    if-nez v8, :cond_12

    :cond_11
    invoke-virtual {p1}, Lu0/F;->c()V

    :cond_12
    return-void

    :goto_a
    if-eqz v10, :cond_13

    invoke-interface {v0}, Lc0/r;->l()V

    :cond_13
    throw p1

    :cond_14
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "You must call layoutWithConstraints first"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final e(Ls0/J;Ls0/G;J)Ls0/I;
    .locals 7

    invoke-virtual {p0, p1}, LB/i;->J0(LP0/b;)LB/d;

    move-result-object v0

    invoke-interface {p1}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v1

    iget v2, v0, LB/d;->g:I

    const/4 v3, 0x1

    if-le v2, v3, :cond_0

    iget-object v2, v0, LB/d;->i:LB/b;

    iget-object v4, v0, LB/d;->b:LD0/J;

    iget-object v5, v0, LB/d;->k:LP0/b;

    invoke-static {v5}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v6, v0, LB/d;->c:LI0/k;

    invoke-static {v2, v1, v4, v5, v6}, Lp3/d;->y(LB/b;LP0/k;LD0/J;LP0/b;LI0/k;)LB/b;

    move-result-object v2

    iput-object v2, v0, LB/d;->i:LB/b;

    iget v4, v0, LB/d;->g:I

    invoke-virtual {v2, v4, p3, p4}, LB/b;->a(IJ)J

    move-result-wide p3

    :cond_0
    iget-object v2, v0, LB/d;->n:LD0/G;

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    iget-object v4, v2, LD0/G;->b:LD0/n;

    iget-object v5, v4, LD0/n;->a:LD0/p;

    invoke-virtual {v5}, LD0/p;->b()Z

    move-result v5

    if-eqz v5, :cond_2

    goto :goto_1

    :cond_2
    iget-object v2, v2, LD0/G;->a:LD0/F;

    iget-object v5, v2, LD0/F;->h:LP0/k;

    if-eq v1, v5, :cond_3

    goto :goto_1

    :cond_3
    iget-wide v5, v2, LD0/F;->j:J

    invoke-static {p3, p4, v5, v6}, LP0/a;->b(JJ)Z

    move-result v2

    if-eqz v2, :cond_4

    goto :goto_0

    :cond_4
    invoke-static {p3, p4}, LP0/a;->h(J)I

    move-result v2

    invoke-static {v5, v6}, LP0/a;->h(J)I

    move-result v5

    if-eq v2, v5, :cond_5

    goto :goto_1

    :cond_5
    invoke-static {p3, p4}, LP0/a;->g(J)I

    move-result v2

    int-to-float v2, v2

    iget v5, v4, LD0/n;->e:F

    cmpg-float v2, v2, v5

    if-ltz v2, :cond_8

    iget-boolean v2, v4, LD0/n;->c:Z

    if-eqz v2, :cond_6

    goto :goto_1

    :cond_6
    :goto_0
    iget-object v2, v0, LB/d;->n:LD0/G;

    invoke-static {v2}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v2, v2, LD0/G;->a:LD0/F;

    iget-wide v4, v2, LD0/F;->j:J

    invoke-static {p3, p4, v4, v5}, LP0/a;->b(JJ)Z

    move-result v2

    if-eqz v2, :cond_7

    const/4 v3, 0x0

    goto :goto_2

    :cond_7
    iget-object v2, v0, LB/d;->n:LD0/G;

    invoke-static {v2}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v2, v2, LD0/G;->b:LD0/n;

    invoke-virtual {v0, v1, p3, p4, v2}, LB/d;->e(LP0/k;JLD0/n;)LD0/G;

    move-result-object p3

    iput-object p3, v0, LB/d;->n:LD0/G;

    goto :goto_2

    :cond_8
    :goto_1
    invoke-virtual {v0, p3, p4, v1}, LB/d;->b(JLP0/k;)LD0/n;

    move-result-object v2

    invoke-virtual {v0, v1, p3, p4, v2}, LB/d;->e(LP0/k;JLD0/n;)LD0/G;

    move-result-object p3

    iput-object p3, v0, LB/d;->n:LD0/G;

    :goto_2
    iget-object p3, v0, LB/d;->n:LD0/G;

    if-eqz p3, :cond_10

    iget-object p4, p3, LD0/G;->b:LD0/n;

    iget-object p4, p4, LD0/n;->a:LD0/p;

    invoke-virtual {p4}, LD0/p;->b()Z

    if-eqz v3, :cond_b

    const/4 p4, 0x2

    invoke-static {p0, p4}, Lu0/f;->t(Lu0/m;I)Lu0/Z;

    move-result-object v0

    invoke-virtual {v0}, Lu0/Z;->b1()V

    iget-object v0, p0, LB/i;->t:LD2/c;

    if-eqz v0, :cond_9

    invoke-interface {v0, p3}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_9
    iget-object v0, p0, LB/i;->C:Ljava/util/Map;

    if-nez v0, :cond_a

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0, p4}, Ljava/util/LinkedHashMap;-><init>(I)V

    :cond_a
    sget-object p4, Ls0/c;->a:Ls0/n;

    iget v1, p3, LD0/G;->d:F

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, p4, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p4, Ls0/c;->b:Ls0/n;

    iget v1, p3, LD0/G;->e:F

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, p4, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-object v0, p0, LB/i;->C:Ljava/util/Map;

    :cond_b
    iget-object p4, p0, LB/i;->z:LD2/c;

    if-eqz p4, :cond_c

    iget-object v0, p3, LD0/G;->f:Ljava/util/ArrayList;

    invoke-interface {p4, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_c
    const/16 p4, 0x20

    iget-wide v0, p3, LD0/G;->c:J

    shr-long p3, v0, p4

    long-to-int p3, p3

    const-wide v2, 0xffffffffL

    and-long/2addr v0, v2

    long-to-int p4, v0

    const v0, 0x3fffe

    invoke-static {p3, v0}, Ljava/lang/Math;->min(II)I

    move-result v1

    const v2, 0x7fffffff

    if-ne p3, v2, :cond_d

    move v0, v2

    goto :goto_3

    :cond_d
    invoke-static {p3, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    :goto_3
    if-ne v0, v2, :cond_e

    move v3, v1

    goto :goto_4

    :cond_e
    move v3, v0

    :goto_4
    invoke-static {v3}, Lp3/l;->o(I)I

    move-result v3

    if-ne p4, v2, :cond_f

    goto :goto_5

    :cond_f
    invoke-static {v3, p4}, Ljava/lang/Math;->min(II)I

    move-result v2

    :goto_5
    invoke-static {v3, p4}, Ljava/lang/Math;->min(II)I

    move-result v3

    invoke-static {v1, v0, v3, v2}, Lp3/l;->d(IIII)J

    move-result-wide v0

    invoke-interface {p2, v0, v1}, Ls0/G;->c(J)Ls0/Q;

    move-result-object p2

    iget-object v0, p0, LB/i;->C:Ljava/util/Map;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    new-instance v1, LB/h;

    const/4 v2, 0x0

    invoke-direct {v1, p2, v2}, LB/h;-><init>(Ls0/Q;I)V

    invoke-interface {p1, p3, p4, v0, v1}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object p1

    return-object p1

    :cond_10
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "You must call layoutWithConstraints first"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final k0(Lu0/N;Ls0/G;I)I
    .locals 0

    invoke-virtual {p0, p1}, LB/i;->J0(LP0/b;)LB/d;

    move-result-object p2

    invoke-interface {p1}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object p1

    invoke-virtual {p2, p1}, LB/d;->d(LP0/k;)LD0/p;

    move-result-object p1

    invoke-virtual {p1}, LD0/p;->c()F

    move-result p1

    invoke-static {p1}, Ly/X;->n(F)I

    move-result p1

    return p1
.end method

.method public final u(Lu0/N;Ls0/G;I)I
    .locals 0

    invoke-virtual {p0, p1}, LB/i;->J0(LP0/b;)LB/d;

    move-result-object p2

    invoke-interface {p1}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object p1

    invoke-virtual {p2, p1}, LB/d;->d(LP0/k;)LD0/p;

    move-result-object p1

    invoke-virtual {p1}, LD0/p;->a()F

    move-result p1

    invoke-static {p1}, Ly/X;->n(F)I

    move-result p1

    return p1
.end method
