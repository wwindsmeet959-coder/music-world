.class public final Lu0/t;
.super Lu0/Z;
.source "SourceFile"


# static fields
.field public static final O:LT2/I;


# instance fields
.field public final M:Lu0/n0;

.field public N:Lu0/s;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    invoke-static {}, Lc0/p;->g()LT2/I;

    move-result-object v0

    sget v1, Lc0/u;->i:I

    sget-wide v1, Lc0/u;->e:J

    invoke-virtual {v0, v1, v2}, LT2/I;->e(J)V

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-virtual {v0, v1}, LT2/I;->k(F)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LT2/I;->l(I)V

    sput-object v0, Lu0/t;->O:LT2/I;

    return-void
.end method

.method public constructor <init>(Lu0/D;)V
    .locals 2

    invoke-direct {p0, p1}, Lu0/Z;-><init>(Lu0/D;)V

    new-instance v0, Lu0/n0;

    invoke-direct {v0}, LV/p;-><init>()V

    const/4 v1, 0x0

    iput v1, v0, LV/p;->g:I

    iput-object v0, p0, Lu0/t;->M:Lu0/n0;

    iput-object p0, v0, LV/p;->k:Lu0/Z;

    iget-object p1, p1, Lu0/D;->f:Lu0/D;

    if-eqz p1, :cond_0

    new-instance p1, Lu0/s;

    invoke-direct {p1, p0}, Lu0/O;-><init>(Lu0/Z;)V

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-object p1, p0, Lu0/t;->N:Lu0/s;

    return-void
.end method


# virtual methods
.method public final Q0()V
    .locals 1

    iget-object v0, p0, Lu0/t;->N:Lu0/s;

    if-nez v0, :cond_0

    new-instance v0, Lu0/s;

    invoke-direct {v0, p0}, Lu0/O;-><init>(Lu0/Z;)V

    iput-object v0, p0, Lu0/t;->N:Lu0/s;

    :cond_0
    return-void
.end method

.method public final T0()Lu0/O;
    .locals 1

    iget-object v0, p0, Lu0/t;->N:Lu0/s;

    return-object v0
.end method

.method public final V0()LV/p;
    .locals 1

    iget-object v0, p0, Lu0/t;->M:Lu0/n0;

    return-object v0
.end method

.method public final a1(Lu0/d;JLu0/r;ZZ)V
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-wide/from16 v8, p2

    move-object/from16 v7, p4

    const/4 v2, 0x0

    const/4 v6, 0x1

    iget-object v3, v0, Lu0/Z;->o:Lu0/D;

    iget v4, v1, Lu0/d;->d:I

    packed-switch v4, :pswitch_data_0

    invoke-virtual {v3}, Lu0/D;->o()LB0/i;

    move-result-object v4

    if-eqz v4, :cond_0

    iget-boolean v4, v4, LB0/i;->f:Z

    if-ne v4, v6, :cond_0

    move v4, v6

    goto :goto_0

    :cond_0
    move v4, v2

    :goto_0
    xor-int/2addr v4, v6

    goto :goto_1

    :pswitch_0
    move v4, v6

    :goto_1
    if-eqz v4, :cond_4

    invoke-static/range {p2 .. p3}, La/a;->s0(J)Z

    move-result v4

    if-nez v4, :cond_1

    goto :goto_2

    :cond_1
    iget-object v4, v0, Lu0/Z;->G:Lu0/e0;

    if-eqz v4, :cond_3

    iget-boolean v5, v0, Lu0/Z;->s:Z

    if-eqz v5, :cond_3

    invoke-interface {v4, v8, v9}, Lu0/e0;->l(J)Z

    move-result v4

    if-eqz v4, :cond_2

    goto :goto_4

    :cond_2
    :goto_2
    if-eqz p5, :cond_4

    invoke-virtual/range {p0 .. p0}, Lu0/Z;->U0()J

    move-result-wide v4

    invoke-virtual {v0, v8, v9, v4, v5}, Lu0/Z;->M0(JJ)F

    move-result v4

    invoke-static {v4}, Ljava/lang/Float;->isInfinite(F)Z

    move-result v5

    if-nez v5, :cond_4

    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    move-result v4

    if-nez v4, :cond_4

    move/from16 v17, v2

    :goto_3
    move v2, v6

    goto :goto_5

    :cond_3
    :goto_4
    move/from16 v17, p6

    goto :goto_3

    :cond_4
    move/from16 v17, p6

    :goto_5
    if-eqz v2, :cond_a

    iget v5, v7, Lu0/r;->f:I

    invoke-virtual {v3}, Lu0/D;->u()LL/d;

    move-result-object v2

    iget v3, v2, LL/d;->f:I

    if-lez v3, :cond_8

    sub-int/2addr v3, v6

    iget-object v4, v2, LL/d;->d:[Ljava/lang/Object;

    move/from16 v18, v3

    :goto_6
    aget-object v2, v4, v18

    check-cast v2, Lu0/D;

    invoke-virtual {v2}, Lu0/D;->E()Z

    move-result v3

    if-eqz v3, :cond_5

    iget v3, v1, Lu0/d;->d:I

    packed-switch v3, :pswitch_data_1

    iget-object v2, v2, Lu0/D;->y:LJ/t;

    iget-object v3, v2, LJ/t;->d:Ljava/lang/Object;

    check-cast v3, Lu0/Z;

    invoke-virtual {v3, v8, v9, v6}, Lu0/Z;->S0(JZ)J

    move-result-wide v12

    iget-object v2, v2, LJ/t;->d:Ljava/lang/Object;

    move-object v10, v2

    check-cast v10, Lu0/Z;

    sget-object v11, Lu0/Z;->L:Lu0/d;

    const/4 v15, 0x1

    move-object/from16 v14, p4

    move/from16 v16, v17

    invoke-virtual/range {v10 .. v16}, Lu0/Z;->Z0(Lu0/d;JLu0/r;ZZ)V

    move-object v10, v4

    move v11, v5

    move v12, v6

    move-object v13, v7

    goto :goto_7

    :pswitch_1
    move-object v10, v4

    move-wide/from16 v3, p2

    move v11, v5

    move-object/from16 v5, p4

    move v12, v6

    move/from16 v6, p5

    move-object v13, v7

    move/from16 v7, v17

    invoke-virtual/range {v2 .. v7}, Lu0/D;->w(JLu0/r;ZZ)V

    :goto_7
    invoke-virtual/range {p4 .. p4}, Lu0/r;->a()J

    move-result-wide v2

    const/16 v4, 0x20

    shr-long v4, v2, v4

    long-to-int v4, v4

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    const/4 v5, 0x0

    cmpg-float v4, v4, v5

    if-gez v4, :cond_6

    const-wide v4, 0xffffffffL

    and-long/2addr v2, v4

    long-to-int v2, v2

    if-eqz v2, :cond_6

    iget-boolean v2, v13, Lu0/r;->h:Z

    if-eqz v2, :cond_9

    iget v2, v13, Lu0/r;->g:I

    sub-int/2addr v2, v12

    iput v2, v13, Lu0/r;->f:I

    goto :goto_8

    :cond_5
    move-object v10, v4

    move v11, v5

    move v12, v6

    move-object v13, v7

    :cond_6
    :goto_8
    add-int/lit8 v18, v18, -0x1

    if-gez v18, :cond_7

    goto :goto_9

    :cond_7
    move-object v4, v10

    move v5, v11

    move v6, v12

    move-object v7, v13

    goto :goto_6

    :cond_8
    move v11, v5

    move-object v13, v7

    :cond_9
    :goto_9
    iput v11, v13, Lu0/r;->f:I

    :cond_a
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_1
    .end packed-switch
.end method

.method public final c(J)Ls0/Q;
    .locals 6

    invoke-virtual {p0, p1, p2}, Ls0/Q;->w0(J)V

    iget-object v0, p0, Lu0/Z;->o:Lu0/D;

    invoke-virtual {v0}, Lu0/D;->v()LL/d;

    move-result-object v1

    iget v2, v1, LL/d;->f:I

    if-lez v2, :cond_1

    iget-object v1, v1, LL/d;->d:[Ljava/lang/Object;

    const/4 v3, 0x0

    :cond_0
    aget-object v4, v1, v3

    check-cast v4, Lu0/D;

    iget-object v4, v4, Lu0/D;->z:Lu0/K;

    iget-object v4, v4, Lu0/K;->r:Lu0/J;

    const/4 v5, 0x3

    iput v5, v4, Lu0/J;->n:I

    add-int/lit8 v3, v3, 0x1

    if-lt v3, v2, :cond_0

    :cond_1
    iget-object v1, v0, Lu0/D;->r:Ls0/H;

    invoke-virtual {v0}, Lu0/D;->m()Ljava/util/List;

    move-result-object v0

    invoke-interface {v1, p0, v0, p1, p2}, Ls0/H;->e(Ls0/J;Ljava/util/List;J)Ls0/I;

    move-result-object p1

    invoke-virtual {p0, p1}, Lu0/Z;->k1(Ls0/I;)V

    invoke-virtual {p0}, Lu0/Z;->f1()V

    return-object p0
.end method

.method public final d(I)I
    .locals 3

    iget-object v0, p0, Lu0/Z;->o:Lu0/D;

    invoke-virtual {v0}, Lu0/D;->r()LA/A;

    move-result-object v0

    invoke-virtual {v0}, LA/A;->y()Ls0/H;

    move-result-object v1

    iget-object v0, v0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, Lu0/D;

    iget-object v2, v0, Lu0/D;->y:LJ/t;

    iget-object v2, v2, LJ/t;->d:Ljava/lang/Object;

    check-cast v2, Lu0/Z;

    invoke-virtual {v0}, Lu0/D;->m()Ljava/util/List;

    move-result-object v0

    invoke-interface {v1, v2, v0, p1}, Ls0/H;->j(Ls0/o;Ljava/util/List;I)I

    move-result p1

    return p1
.end method

.method public final f0(I)I
    .locals 3

    iget-object v0, p0, Lu0/Z;->o:Lu0/D;

    invoke-virtual {v0}, Lu0/D;->r()LA/A;

    move-result-object v0

    invoke-virtual {v0}, LA/A;->y()Ls0/H;

    move-result-object v1

    iget-object v0, v0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, Lu0/D;

    iget-object v2, v0, Lu0/D;->y:LJ/t;

    iget-object v2, v2, LJ/t;->d:Ljava/lang/Object;

    check-cast v2, Lu0/Z;

    invoke-virtual {v0}, Lu0/D;->m()Ljava/util/List;

    move-result-object v0

    invoke-interface {v1, v2, v0, p1}, Ls0/H;->b(Ls0/o;Ljava/util/List;I)I

    move-result p1

    return p1
.end method

.method public final h1(Lc0/r;Lf0/b;)V
    .locals 6

    iget-object v0, p0, Lu0/Z;->o:Lu0/D;

    invoke-static {v0}, Lu0/G;->a(Lu0/D;)Lu0/f0;

    move-result-object v1

    invoke-virtual {v0}, Lu0/D;->u()LL/d;

    move-result-object v0

    iget v2, v0, LL/d;->f:I

    if-lez v2, :cond_2

    iget-object v0, v0, LL/d;->d:[Ljava/lang/Object;

    const/4 v3, 0x0

    :cond_0
    aget-object v4, v0, v3

    check-cast v4, Lu0/D;

    invoke-virtual {v4}, Lu0/D;->E()Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-virtual {v4, p1, p2}, Lu0/D;->j(Lc0/r;Lf0/b;)V

    :cond_1
    add-int/lit8 v3, v3, 0x1

    if-lt v3, v2, :cond_0

    :cond_2
    check-cast v1, Lv0/t;

    invoke-virtual {v1}, Lv0/t;->getShowLayoutBounds()Z

    move-result p2

    if-eqz p2, :cond_3

    sget-object p2, Lu0/t;->O:LT2/I;

    invoke-virtual {p0, p1, p2}, Lu0/Z;->O0(Lc0/r;LT2/I;)V

    :cond_3
    return-void
.end method

.method public final i0(I)I
    .locals 3

    iget-object v0, p0, Lu0/Z;->o:Lu0/D;

    invoke-virtual {v0}, Lu0/D;->r()LA/A;

    move-result-object v0

    invoke-virtual {v0}, LA/A;->y()Ls0/H;

    move-result-object v1

    iget-object v0, v0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, Lu0/D;

    iget-object v2, v0, Lu0/D;->y:LJ/t;

    iget-object v2, v2, LJ/t;->d:Ljava/lang/Object;

    check-cast v2, Lu0/Z;

    invoke-virtual {v0}, Lu0/D;->m()Ljava/util/List;

    move-result-object v0

    invoke-interface {v1, v2, v0, p1}, Ls0/H;->f(Ls0/o;Ljava/util/List;I)I

    move-result p1

    return p1
.end method

.method public final j0(I)I
    .locals 3

    iget-object v0, p0, Lu0/Z;->o:Lu0/D;

    invoke-virtual {v0}, Lu0/D;->r()LA/A;

    move-result-object v0

    invoke-virtual {v0}, LA/A;->y()Ls0/H;

    move-result-object v1

    iget-object v0, v0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, Lu0/D;

    iget-object v2, v0, Lu0/D;->y:LJ/t;

    iget-object v2, v2, LJ/t;->d:Ljava/lang/Object;

    check-cast v2, Lu0/Z;

    invoke-virtual {v0}, Lu0/D;->m()Ljava/util/List;

    move-result-object v0

    invoke-interface {v1, v2, v0, p1}, Ls0/H;->a(Ls0/o;Ljava/util/List;I)I

    move-result p1

    return p1
.end method

.method public final q0(JFLD2/c;)V
    .locals 0

    invoke-virtual {p0, p1, p2, p3, p4}, Lu0/Z;->i1(JFLD2/c;)V

    iget-boolean p1, p0, Lu0/N;->j:Z

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lu0/Z;->g1()V

    iget-object p1, p0, Lu0/Z;->o:Lu0/D;

    iget-object p1, p1, Lu0/D;->z:Lu0/K;

    iget-object p1, p1, Lu0/K;->r:Lu0/J;

    invoke-virtual {p1}, Lu0/J;->C0()V

    :goto_0
    return-void
.end method

.method public final x0(Ls0/n;)I
    .locals 5

    iget-object v0, p0, Lu0/t;->N:Lu0/s;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lu0/s;->x0(Ls0/n;)I

    move-result p1

    goto :goto_1

    :cond_0
    iget-object v0, p0, Lu0/Z;->o:Lu0/D;

    iget-object v0, v0, Lu0/D;->z:Lu0/K;

    iget-object v0, v0, Lu0/K;->r:Lu0/J;

    iget-object v1, v0, Lu0/J;->H:Lu0/K;

    iget v2, v1, Lu0/K;->c:I

    const/4 v3, 0x1

    iget-object v4, v0, Lu0/J;->v:Lu0/E;

    if-ne v2, v3, :cond_1

    iput-boolean v3, v4, Lu0/E;->d:Z

    iget-boolean v2, v4, Lu0/E;->b:Z

    if-eqz v2, :cond_2

    iput-boolean v3, v1, Lu0/K;->e:Z

    iput-boolean v3, v1, Lu0/K;->f:Z

    goto :goto_0

    :cond_1
    iput-boolean v3, v4, Lu0/E;->e:Z

    :cond_2
    :goto_0
    invoke-virtual {v0}, Lu0/J;->v()Lu0/t;

    move-result-object v1

    iput-boolean v3, v1, Lu0/N;->k:Z

    invoke-virtual {v0}, Lu0/J;->H()V

    invoke-virtual {v0}, Lu0/J;->v()Lu0/t;

    move-result-object v0

    const/4 v1, 0x0

    iput-boolean v1, v0, Lu0/N;->k:Z

    iget-object v0, v4, Lu0/E;->g:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    goto :goto_1

    :cond_3
    const/high16 p1, -0x80000000

    :goto_1
    return p1
.end method
