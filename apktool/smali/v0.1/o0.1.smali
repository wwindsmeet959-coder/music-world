.class public final Lv0/o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu0/e0;


# instance fields
.field public d:Lf0/b;

.field public final e:Lc0/z;

.field public final f:Lv0/t;

.field public g:LD0/a;

.field public h:Lp/K;

.field public i:J

.field public j:Z

.field public final k:[F

.field public l:[F

.field public m:Z

.field public n:LP0/b;

.field public o:LP0/k;

.field public final p:Le0/b;

.field public q:I

.field public r:J

.field public s:Lc0/H;

.field public t:Lc0/i;

.field public u:LT2/I;

.field public v:Z

.field public final w:Ls0/A;


# direct methods
.method public constructor <init>(Lf0/b;Lc0/z;Lv0/t;LD0/a;Lp/K;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv0/o0;->d:Lf0/b;

    iput-object p2, p0, Lv0/o0;->e:Lc0/z;

    iput-object p3, p0, Lv0/o0;->f:Lv0/t;

    iput-object p4, p0, Lv0/o0;->g:LD0/a;

    iput-object p5, p0, Lv0/o0;->h:Lp/K;

    const p1, 0x7fffffff

    invoke-static {p1, p1}, Lp3/d;->f(II)J

    move-result-wide p1

    iput-wide p1, p0, Lv0/o0;->i:J

    invoke-static {}, Lc0/D;->a()[F

    move-result-object p1

    iput-object p1, p0, Lv0/o0;->k:[F

    invoke-static {}, LE1/b;->b()LP0/c;

    move-result-object p1

    iput-object p1, p0, Lv0/o0;->n:LP0/b;

    sget-object p1, LP0/k;->d:LP0/k;

    iput-object p1, p0, Lv0/o0;->o:LP0/k;

    new-instance p1, Le0/b;

    invoke-direct {p1}, Le0/b;-><init>()V

    iput-object p1, p0, Lv0/o0;->p:Le0/b;

    sget-wide p1, Lc0/U;->b:J

    iput-wide p1, p0, Lv0/o0;->r:J

    new-instance p1, Ls0/A;

    const/4 p2, 0x7

    invoke-direct {p1, p2, p0}, Ls0/A;-><init>(ILjava/lang/Object;)V

    iput-object p1, p0, Lv0/o0;->w:Ls0/A;

    return-void
.end method


# virtual methods
.method public final a(Lc0/M;)V
    .locals 13

    iget v0, p1, Lc0/M;->d:I

    iget v1, p0, Lv0/o0;->q:I

    or-int/2addr v0, v1

    iget-object v1, p1, Lc0/M;->w:LP0/k;

    iput-object v1, p0, Lv0/o0;->o:LP0/k;

    iget-object v1, p1, Lc0/M;->v:LP0/b;

    iput-object v1, p0, Lv0/o0;->n:LP0/b;

    and-int/lit16 v1, v0, 0x1000

    if-eqz v1, :cond_0

    iget-wide v2, p1, Lc0/M;->q:J

    iput-wide v2, p0, Lv0/o0;->r:J

    :cond_0
    and-int/lit8 v2, v0, 0x1

    if-eqz v2, :cond_2

    iget-object v2, p0, Lv0/o0;->d:Lf0/b;

    iget v3, p1, Lc0/M;->e:F

    iget-object v2, v2, Lf0/b;->a:Lf0/d;

    invoke-interface {v2}, Lf0/d;->p()F

    move-result v4

    cmpg-float v4, v4, v3

    if-nez v4, :cond_1

    goto :goto_0

    :cond_1
    invoke-interface {v2, v3}, Lf0/d;->g(F)V

    :cond_2
    :goto_0
    and-int/lit8 v2, v0, 0x2

    if-eqz v2, :cond_4

    iget-object v2, p0, Lv0/o0;->d:Lf0/b;

    iget v3, p1, Lc0/M;->f:F

    iget-object v2, v2, Lf0/b;->a:Lf0/d;

    invoke-interface {v2}, Lf0/d;->J()F

    move-result v4

    cmpg-float v4, v4, v3

    if-nez v4, :cond_3

    goto :goto_1

    :cond_3
    invoke-interface {v2, v3}, Lf0/d;->j(F)V

    :cond_4
    :goto_1
    and-int/lit8 v2, v0, 0x4

    if-eqz v2, :cond_6

    iget-object v2, p0, Lv0/o0;->d:Lf0/b;

    iget v3, p1, Lc0/M;->g:F

    iget-object v2, v2, Lf0/b;->a:Lf0/d;

    invoke-interface {v2}, Lf0/d;->a()F

    move-result v4

    cmpg-float v4, v4, v3

    if-nez v4, :cond_5

    goto :goto_2

    :cond_5
    invoke-interface {v2, v3}, Lf0/d;->c(F)V

    :cond_6
    :goto_2
    and-int/lit8 v2, v0, 0x8

    if-eqz v2, :cond_8

    iget-object v2, p0, Lv0/o0;->d:Lf0/b;

    iget v3, p1, Lc0/M;->h:F

    iget-object v2, v2, Lf0/b;->a:Lf0/d;

    invoke-interface {v2}, Lf0/d;->y()F

    move-result v4

    cmpg-float v4, v4, v3

    if-nez v4, :cond_7

    goto :goto_3

    :cond_7
    invoke-interface {v2, v3}, Lf0/d;->i(F)V

    :cond_8
    :goto_3
    and-int/lit8 v2, v0, 0x10

    if-eqz v2, :cond_a

    iget-object v2, p0, Lv0/o0;->d:Lf0/b;

    iget v3, p1, Lc0/M;->i:F

    iget-object v2, v2, Lf0/b;->a:Lf0/d;

    invoke-interface {v2}, Lf0/d;->r()F

    move-result v4

    cmpg-float v4, v4, v3

    if-nez v4, :cond_9

    goto :goto_4

    :cond_9
    invoke-interface {v2, v3}, Lf0/d;->f(F)V

    :cond_a
    :goto_4
    and-int/lit8 v2, v0, 0x20

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_c

    iget-object v2, p0, Lv0/o0;->d:Lf0/b;

    iget v5, p1, Lc0/M;->j:F

    iget-object v6, v2, Lf0/b;->a:Lf0/d;

    invoke-interface {v6}, Lf0/d;->I()F

    move-result v7

    cmpg-float v7, v7, v5

    if-nez v7, :cond_b

    goto :goto_5

    :cond_b
    invoke-interface {v6, v5}, Lf0/d;->q(F)V

    iput-boolean v4, v2, Lf0/b;->g:Z

    invoke-virtual {v2}, Lf0/b;->a()V

    :goto_5
    iget v2, p1, Lc0/M;->j:F

    cmpl-float v2, v2, v3

    if-lez v2, :cond_c

    iget-boolean v2, p0, Lv0/o0;->v:Z

    if-nez v2, :cond_c

    iget-object v2, p0, Lv0/o0;->h:Lp/K;

    if-eqz v2, :cond_c

    invoke-virtual {v2}, Lp/K;->a()Ljava/lang/Object;

    :cond_c
    and-int/lit8 v2, v0, 0x40

    if-eqz v2, :cond_d

    iget-object v2, p0, Lv0/o0;->d:Lf0/b;

    iget-wide v5, p1, Lc0/M;->k:J

    iget-object v2, v2, Lf0/b;->a:Lf0/d;

    invoke-interface {v2}, Lf0/d;->N()J

    move-result-wide v7

    invoke-static {v5, v6, v7, v8}, Lc0/u;->d(JJ)Z

    move-result v7

    if-nez v7, :cond_d

    invoke-interface {v2, v5, v6}, Lf0/d;->u(J)V

    :cond_d
    and-int/lit16 v2, v0, 0x80

    if-eqz v2, :cond_e

    iget-object v2, p0, Lv0/o0;->d:Lf0/b;

    iget-wide v5, p1, Lc0/M;->l:J

    iget-object v2, v2, Lf0/b;->a:Lf0/d;

    invoke-interface {v2}, Lf0/d;->t()J

    move-result-wide v7

    invoke-static {v5, v6, v7, v8}, Lc0/u;->d(JJ)Z

    move-result v7

    if-nez v7, :cond_e

    invoke-interface {v2, v5, v6}, Lf0/d;->E(J)V

    :cond_e
    and-int/lit16 v2, v0, 0x400

    if-eqz v2, :cond_10

    iget-object v2, p0, Lv0/o0;->d:Lf0/b;

    iget v5, p1, Lc0/M;->o:F

    iget-object v2, v2, Lf0/b;->a:Lf0/d;

    invoke-interface {v2}, Lf0/d;->K()F

    move-result v6

    cmpg-float v6, v6, v5

    if-nez v6, :cond_f

    goto :goto_6

    :cond_f
    invoke-interface {v2, v5}, Lf0/d;->e(F)V

    :cond_10
    :goto_6
    and-int/lit16 v2, v0, 0x100

    if-eqz v2, :cond_12

    iget-object v2, p0, Lv0/o0;->d:Lf0/b;

    iget v5, p1, Lc0/M;->m:F

    iget-object v2, v2, Lf0/b;->a:Lf0/d;

    invoke-interface {v2}, Lf0/d;->C()F

    move-result v6

    cmpg-float v6, v6, v5

    if-nez v6, :cond_11

    goto :goto_7

    :cond_11
    invoke-interface {v2, v5}, Lf0/d;->o(F)V

    :cond_12
    :goto_7
    and-int/lit16 v2, v0, 0x200

    if-eqz v2, :cond_14

    iget-object v2, p0, Lv0/o0;->d:Lf0/b;

    iget v5, p1, Lc0/M;->n:F

    iget-object v2, v2, Lf0/b;->a:Lf0/d;

    invoke-interface {v2}, Lf0/d;->H()F

    move-result v6

    cmpg-float v6, v6, v5

    if-nez v6, :cond_13

    goto :goto_8

    :cond_13
    invoke-interface {v2, v5}, Lf0/d;->b(F)V

    :cond_14
    :goto_8
    and-int/lit16 v2, v0, 0x800

    if-eqz v2, :cond_16

    iget-object v2, p0, Lv0/o0;->d:Lf0/b;

    iget v5, p1, Lc0/M;->p:F

    iget-object v2, v2, Lf0/b;->a:Lf0/d;

    invoke-interface {v2}, Lf0/d;->w()F

    move-result v6

    cmpg-float v6, v6, v5

    if-nez v6, :cond_15

    goto :goto_9

    :cond_15
    invoke-interface {v2, v5}, Lf0/d;->m(F)V

    :cond_16
    :goto_9
    const-wide v5, 0x7fc000007fc00000L    # 2.247117487993712E307

    if-eqz v1, :cond_18

    iget-wide v1, p0, Lv0/o0;->r:J

    sget-wide v7, Lc0/U;->b:J

    cmp-long v7, v1, v7

    if-nez v7, :cond_17

    iget-object v1, p0, Lv0/o0;->d:Lf0/b;

    iget-wide v7, v1, Lf0/b;->u:J

    invoke-static {v7, v8, v5, v6}, Lb0/c;->b(JJ)Z

    move-result v2

    if-nez v2, :cond_18

    iput-wide v5, v1, Lf0/b;->u:J

    iget-object v1, v1, Lf0/b;->a:Lf0/d;

    invoke-interface {v1, v5, v6}, Lf0/d;->M(J)V

    goto :goto_a

    :cond_17
    iget-object v7, p0, Lv0/o0;->d:Lf0/b;

    invoke-static {v1, v2}, Lc0/U;->a(J)F

    move-result v1

    iget-wide v8, p0, Lv0/o0;->i:J

    const/16 v2, 0x20

    shr-long/2addr v8, v2

    long-to-int v2, v8

    int-to-float v2, v2

    mul-float/2addr v1, v2

    iget-wide v8, p0, Lv0/o0;->r:J

    invoke-static {v8, v9}, Lc0/U;->b(J)F

    move-result v2

    iget-wide v8, p0, Lv0/o0;->i:J

    const-wide v10, 0xffffffffL

    and-long/2addr v8, v10

    long-to-int v8, v8

    int-to-float v8, v8

    mul-float/2addr v2, v8

    invoke-static {v1, v2}, La/a;->P(FF)J

    move-result-wide v1

    iget-wide v8, v7, Lf0/b;->u:J

    invoke-static {v8, v9, v1, v2}, Lb0/c;->b(JJ)Z

    move-result v8

    if-nez v8, :cond_18

    iput-wide v1, v7, Lf0/b;->u:J

    iget-object v7, v7, Lf0/b;->a:Lf0/d;

    invoke-interface {v7, v1, v2}, Lf0/d;->M(J)V

    :cond_18
    :goto_a
    and-int/lit16 v1, v0, 0x4000

    if-eqz v1, :cond_19

    iget-object v1, p0, Lv0/o0;->d:Lf0/b;

    iget-boolean v2, p1, Lc0/M;->s:Z

    iget-boolean v7, v1, Lf0/b;->v:Z

    if-eq v7, v2, :cond_19

    iput-boolean v2, v1, Lf0/b;->v:Z

    iput-boolean v4, v1, Lf0/b;->g:Z

    invoke-virtual {v1}, Lf0/b;->a()V

    :cond_19
    const/high16 v1, 0x20000

    and-int/2addr v1, v0

    if-eqz v1, :cond_1a

    iget-object v1, p0, Lv0/o0;->d:Lf0/b;

    iget-object v2, p1, Lc0/M;->x:Lc0/K;

    iget-object v1, v1, Lf0/b;->a:Lf0/d;

    invoke-interface {v1}, Lf0/d;->s()Lc0/K;

    move-result-object v7

    invoke-static {v7, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_1a

    invoke-interface {v1, v2}, Lf0/d;->l(Lc0/K;)V

    :cond_1a
    const v1, 0x8000

    and-int/2addr v1, v0

    const/4 v2, 0x0

    if-eqz v1, :cond_1e

    iget-object v1, p0, Lv0/o0;->d:Lf0/b;

    iget v7, p1, Lc0/M;->t:I

    invoke-static {v7, v2}, Lc0/p;->p(II)Z

    move-result v8

    if-eqz v8, :cond_1b

    move v8, v2

    goto :goto_b

    :cond_1b
    invoke-static {v7, v4}, Lc0/p;->p(II)Z

    move-result v8

    if-eqz v8, :cond_1c

    move v8, v4

    goto :goto_b

    :cond_1c
    const/4 v8, 0x2

    invoke-static {v7, v8}, Lc0/p;->p(II)Z

    move-result v7

    if-eqz v7, :cond_1d

    :goto_b
    iget-object v1, v1, Lf0/b;->a:Lf0/d;

    invoke-interface {v1}, Lf0/d;->B()I

    move-result v7

    invoke-static {v7, v8}, Ld1/d;->i(II)Z

    move-result v7

    if-nez v7, :cond_1e

    invoke-interface {v1, v8}, Lf0/d;->D(I)V

    goto :goto_c

    :cond_1d
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Not supported composition strategy"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1e
    :goto_c
    iget-object v1, p0, Lv0/o0;->s:Lc0/H;

    iget-object v7, p1, Lc0/M;->y:Lc0/H;

    invoke-static {v1, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_24

    iget-object v1, p1, Lc0/M;->y:Lc0/H;

    iput-object v1, p0, Lv0/o0;->s:Lc0/H;

    if-nez v1, :cond_1f

    goto/16 :goto_e

    :cond_1f
    iget-object v7, p0, Lv0/o0;->d:Lf0/b;

    instance-of v8, v1, Lc0/F;

    if-eqz v8, :cond_20

    move-object v2, v1

    check-cast v2, Lc0/F;

    iget-object v2, v2, Lc0/F;->a:Lb0/d;

    iget v3, v2, Lb0/d;->b:F

    iget v5, v2, Lb0/d;->a:F

    invoke-static {v5, v3}, La/a;->P(FF)J

    move-result-wide v8

    invoke-virtual {v2}, Lb0/d;->c()F

    move-result v3

    invoke-virtual {v2}, Lb0/d;->b()F

    move-result v2

    invoke-static {v3, v2}, Lp3/d;->m(FF)J

    move-result-wide v10

    const/4 v12, 0x0

    invoke-virtual/range {v7 .. v12}, Lf0/b;->f(JJF)V

    goto :goto_d

    :cond_20
    instance-of v8, v1, Lc0/E;

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    if-eqz v8, :cond_21

    move-object v8, v1

    check-cast v8, Lc0/E;

    iput-object v11, v7, Lf0/b;->k:Lc0/H;

    iput-wide v5, v7, Lf0/b;->i:J

    iput-wide v9, v7, Lf0/b;->h:J

    iput v3, v7, Lf0/b;->j:F

    iput-boolean v4, v7, Lf0/b;->g:Z

    iput-boolean v2, v7, Lf0/b;->n:Z

    iget-object v2, v8, Lc0/E;->a:Lc0/i;

    iput-object v2, v7, Lf0/b;->l:Lc0/i;

    invoke-virtual {v7}, Lf0/b;->a()V

    goto :goto_d

    :cond_21
    instance-of v8, v1, Lc0/G;

    if-eqz v8, :cond_23

    move-object v8, v1

    check-cast v8, Lc0/G;

    iget-object v12, v8, Lc0/G;->b:Lc0/i;

    if-eqz v12, :cond_22

    iput-object v11, v7, Lf0/b;->k:Lc0/H;

    iput-wide v5, v7, Lf0/b;->i:J

    iput-wide v9, v7, Lf0/b;->h:J

    iput v3, v7, Lf0/b;->j:F

    iput-boolean v4, v7, Lf0/b;->g:Z

    iput-boolean v2, v7, Lf0/b;->n:Z

    iput-object v12, v7, Lf0/b;->l:Lc0/i;

    invoke-virtual {v7}, Lf0/b;->a()V

    goto :goto_d

    :cond_22
    iget-object v2, v8, Lc0/G;->a:Lb0/e;

    iget v3, v2, Lb0/e;->b:F

    iget v5, v2, Lb0/e;->a:F

    invoke-static {v5, v3}, La/a;->P(FF)J

    move-result-wide v8

    invoke-virtual {v2}, Lb0/e;->b()F

    move-result v3

    invoke-virtual {v2}, Lb0/e;->a()F

    move-result v5

    invoke-static {v3, v5}, Lp3/d;->m(FF)J

    move-result-wide v10

    iget-wide v2, v2, Lb0/e;->h:J

    invoke-static {v2, v3}, Lb0/a;->b(J)F

    move-result v12

    invoke-virtual/range {v7 .. v12}, Lf0/b;->f(JJF)V

    :cond_23
    :goto_d
    instance-of v1, v1, Lc0/E;

    if-eqz v1, :cond_25

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x21

    if-ge v1, v2, :cond_25

    iget-object v1, p0, Lv0/o0;->h:Lp/K;

    if-eqz v1, :cond_25

    invoke-virtual {v1}, Lp/K;->a()Ljava/lang/Object;

    goto :goto_e

    :cond_24
    move v4, v2

    :cond_25
    :goto_e
    iget p1, p1, Lc0/M;->d:I

    iput p1, p0, Lv0/o0;->q:I

    if-nez v0, :cond_26

    if-eqz v4, :cond_27

    :cond_26
    sget-object p1, Lv0/k1;->a:Lv0/k1;

    iget-object v0, p0, Lv0/o0;->f:Lv0/t;

    invoke-virtual {p1, v0}, Lv0/k1;->a(Lv0/t;)V

    :cond_27
    return-void
.end method

.method public final b(JZ)J
    .locals 0

    if-eqz p3, :cond_1

    invoke-virtual {p0}, Lv0/o0;->m()[F

    move-result-object p3

    if-eqz p3, :cond_0

    invoke-static {p1, p2, p3}, Lc0/D;->b(J[F)J

    move-result-wide p1

    goto :goto_0

    :cond_0
    const-wide p1, 0x7f8000007f800000L    # 1.404448428688076E306

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Lv0/o0;->n()[F

    move-result-object p3

    invoke-static {p1, p2, p3}, Lc0/D;->b(J[F)J

    move-result-wide p1

    :goto_0
    return-wide p1
.end method

.method public final c(J)V
    .locals 2

    iget-wide v0, p0, Lv0/o0;->i:J

    invoke-static {p1, p2, v0, v1}, LP0/j;->a(JJ)Z

    move-result v0

    if-nez v0, :cond_0

    iput-wide p1, p0, Lv0/o0;->i:J

    iget-boolean p1, p0, Lv0/o0;->m:Z

    if-nez p1, :cond_0

    iget-boolean p1, p0, Lv0/o0;->j:Z

    if-nez p1, :cond_0

    iget-object p1, p0, Lv0/o0;->f:Lv0/t;

    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    iget-boolean p2, p0, Lv0/o0;->m:Z

    const/4 v0, 0x1

    if-eq v0, p2, :cond_0

    iput-boolean v0, p0, Lv0/o0;->m:Z

    invoke-virtual {p1, p0, v0}, Lv0/t;->v(Lu0/e0;Z)V

    :cond_0
    return-void
.end method

.method public final d([F)V
    .locals 1

    invoke-virtual {p0}, Lv0/o0;->n()[F

    move-result-object v0

    invoke-static {p1, v0}, Lc0/D;->g([F[F)V

    return-void
.end method

.method public final e(Lc0/r;Lf0/b;)V
    .locals 23

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const/high16 v2, 0x3f800000    # 1.0f

    const-wide v3, 0xffffffffL

    const/16 v5, 0x20

    const/4 v8, 0x0

    invoke-static/range {p1 .. p1}, Lc0/d;->a(Lc0/r;)Landroid/graphics/Canvas;

    move-result-object v9

    invoke-virtual {v9}, Landroid/graphics/Canvas;->isHardwareAccelerated()Z

    move-result v10

    if-eqz v10, :cond_16

    invoke-virtual/range {p0 .. p0}, Lv0/o0;->i()V

    iget-object v9, v0, Lv0/o0;->d:Lf0/b;

    iget-object v9, v9, Lf0/b;->a:Lf0/d;

    invoke-interface {v9}, Lf0/d;->I()F

    move-result v9

    cmpl-float v9, v9, v8

    if-lez v9, :cond_0

    const/4 v9, 0x1

    goto :goto_0

    :cond_0
    const/4 v9, 0x0

    :goto_0
    iput-boolean v9, v0, Lv0/o0;->v:Z

    iget-object v9, v0, Lv0/o0;->p:Le0/b;

    iget-object v10, v9, Le0/b;->e:LI0/h;

    invoke-virtual {v10, v1}, LI0/h;->v(Lc0/r;)V

    move-object/from16 v1, p2

    iput-object v1, v10, LI0/h;->f:Ljava/lang/Object;

    iget-object v1, v0, Lv0/o0;->d:Lf0/b;

    invoke-interface {v9}, Le0/d;->I()LI0/h;

    move-result-object v10

    invoke-virtual {v10}, LI0/h;->j()Lc0/r;

    move-result-object v10

    invoke-interface {v9}, Le0/d;->I()LI0/h;

    move-result-object v9

    iget-object v9, v9, LI0/h;->f:Ljava/lang/Object;

    check-cast v9, Lf0/b;

    iget-boolean v11, v1, Lf0/b;->r:Z

    if-eqz v11, :cond_1

    goto/16 :goto_e

    :cond_1
    invoke-virtual {v1}, Lf0/b;->a()V

    iget-object v11, v1, Lf0/b;->a:Lf0/d;

    invoke-interface {v11}, Lf0/d;->n()Z

    move-result v12

    if-nez v12, :cond_2

    :try_start_0
    invoke-virtual {v1}, Lf0/b;->e()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    :cond_2
    invoke-interface {v11}, Lf0/d;->I()F

    move-result v12

    cmpl-float v8, v12, v8

    if-lez v8, :cond_3

    const/4 v8, 0x1

    goto :goto_1

    :cond_3
    const/4 v8, 0x0

    :goto_1
    if-eqz v8, :cond_4

    invoke-interface {v10}, Lc0/r;->u()V

    :cond_4
    invoke-static {v10}, Lc0/d;->a(Lc0/r;)Landroid/graphics/Canvas;

    move-result-object v12

    invoke-virtual {v12}, Landroid/graphics/Canvas;->isHardwareAccelerated()Z

    move-result v13

    if-nez v13, :cond_8

    invoke-virtual {v12}, Landroid/graphics/Canvas;->save()I

    move/from16 p1, v8

    iget-wide v7, v1, Lf0/b;->s:J

    shr-long v14, v7, v5

    long-to-int v14, v14

    int-to-float v14, v14

    and-long/2addr v7, v3

    long-to-int v7, v7

    int-to-float v7, v7

    move v15, v7

    iget-wide v6, v1, Lf0/b;->t:J

    move-object/from16 v22, v9

    shr-long v8, v6, v5

    long-to-int v5, v8

    int-to-float v5, v5

    add-float v19, v14, v5

    and-long/2addr v3, v6

    long-to-int v3, v3

    int-to-float v3, v3

    add-float v20, v15, v3

    invoke-interface {v11}, Lf0/d;->a()F

    move-result v3

    invoke-interface {v11}, Lf0/d;->L()I

    move-result v4

    cmpg-float v2, v3, v2

    if-ltz v2, :cond_6

    const/4 v2, 0x3

    invoke-static {v4, v2}, Lc0/p;->o(II)Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-interface {v11}, Lf0/d;->B()I

    move-result v2

    const/4 v5, 0x1

    invoke-static {v2, v5}, Ld1/d;->i(II)Z

    move-result v2

    if-eqz v2, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {v12}, Landroid/graphics/Canvas;->save()I

    :goto_2
    move v2, v15

    goto :goto_4

    :cond_6
    :goto_3
    iget-object v2, v1, Lf0/b;->o:LT2/I;

    if-nez v2, :cond_7

    invoke-static {}, Lc0/p;->g()LT2/I;

    move-result-object v2

    iput-object v2, v1, Lf0/b;->o:LT2/I;

    :cond_7
    invoke-virtual {v2, v3}, LT2/I;->c(F)V

    invoke-virtual {v2, v4}, LT2/I;->d(I)V

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, LT2/I;->f(Lc0/l;)V

    iget-object v2, v2, LT2/I;->b:Ljava/lang/Object;

    move-object/from16 v21, v2

    check-cast v21, Landroid/graphics/Paint;

    move-object/from16 v16, v12

    move/from16 v17, v14

    move/from16 v18, v15

    invoke-virtual/range {v16 .. v21}, Landroid/graphics/Canvas;->saveLayer(FFFFLandroid/graphics/Paint;)I

    goto :goto_2

    :goto_4
    invoke-virtual {v12, v14, v2}, Landroid/graphics/Canvas;->translate(FF)V

    invoke-interface {v11}, Lf0/d;->G()Landroid/graphics/Matrix;

    move-result-object v2

    invoke-virtual {v12, v2}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    goto :goto_5

    :cond_8
    move/from16 p1, v8

    move-object/from16 v22, v9

    :goto_5
    if-nez v13, :cond_9

    iget-boolean v2, v1, Lf0/b;->v:Z

    if-eqz v2, :cond_9

    const/4 v2, 0x1

    goto :goto_6

    :cond_9
    const/4 v2, 0x0

    :goto_6
    if-eqz v2, :cond_d

    invoke-interface {v10}, Lc0/r;->n()V

    invoke-virtual {v1}, Lf0/b;->c()Lc0/H;

    move-result-object v3

    instance-of v4, v3, Lc0/F;

    if-eqz v4, :cond_a

    invoke-virtual {v3}, Lc0/H;->a()Lb0/d;

    move-result-object v3

    invoke-static {v10, v3}, Lc0/r;->c(Lc0/r;Lb0/d;)V

    goto :goto_8

    :cond_a
    instance-of v4, v3, Lc0/G;

    if-eqz v4, :cond_c

    iget-object v4, v1, Lf0/b;->m:Lc0/i;

    if-eqz v4, :cond_b

    iget-object v5, v4, Lc0/i;->a:Landroid/graphics/Path;

    invoke-virtual {v5}, Landroid/graphics/Path;->rewind()V

    goto :goto_7

    :cond_b
    invoke-static {}, Lc0/p;->h()Lc0/i;

    move-result-object v4

    iput-object v4, v1, Lf0/b;->m:Lc0/i;

    :goto_7
    check-cast v3, Lc0/G;

    iget-object v3, v3, Lc0/G;->a:Lb0/e;

    invoke-static {v4, v3}, Lc0/I;->b(Lc0/I;Lb0/e;)V

    const/4 v5, 0x1

    invoke-interface {v10, v4, v5}, Lc0/r;->m(Lc0/I;I)V

    goto :goto_8

    :cond_c
    const/4 v5, 0x1

    instance-of v4, v3, Lc0/E;

    if-eqz v4, :cond_d

    check-cast v3, Lc0/E;

    iget-object v3, v3, Lc0/E;->a:Lc0/i;

    invoke-interface {v10, v3, v5}, Lc0/r;->m(Lc0/I;I)V

    :cond_d
    :goto_8
    if-eqz v22, :cond_13

    move-object/from16 v9, v22

    iget-object v3, v9, Lf0/b;->q:LF/F;

    iget-boolean v4, v3, LF/F;->a:Z

    if-eqz v4, :cond_12

    iget-object v4, v3, LF/F;->d:Ljava/lang/Object;

    check-cast v4, Ll/D;

    if-eqz v4, :cond_e

    invoke-virtual {v4, v1}, Ll/D;->a(Ljava/lang/Object;)Z

    goto :goto_9

    :cond_e
    iget-object v4, v3, LF/F;->b:Ljava/lang/Object;

    check-cast v4, Lf0/b;

    if-eqz v4, :cond_f

    sget v4, Ll/H;->a:I

    new-instance v4, Ll/D;

    invoke-direct {v4}, Ll/D;-><init>()V

    iget-object v5, v3, LF/F;->b:Ljava/lang/Object;

    check-cast v5, Lf0/b;

    invoke-static {v5}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v4, v5}, Ll/D;->a(Ljava/lang/Object;)Z

    invoke-virtual {v4, v1}, Ll/D;->a(Ljava/lang/Object;)Z

    iput-object v4, v3, LF/F;->d:Ljava/lang/Object;

    const/4 v4, 0x0

    iput-object v4, v3, LF/F;->b:Ljava/lang/Object;

    goto :goto_9

    :cond_f
    iput-object v1, v3, LF/F;->b:Ljava/lang/Object;

    :goto_9
    iget-object v4, v3, LF/F;->e:Ljava/lang/Object;

    check-cast v4, Ll/D;

    if-eqz v4, :cond_10

    invoke-virtual {v4, v1}, Ll/D;->j(Ljava/lang/Object;)Z

    move-result v3

    const/4 v4, 0x1

    xor-int/lit8 v7, v3, 0x1

    goto :goto_a

    :cond_10
    const/4 v4, 0x1

    iget-object v5, v3, LF/F;->c:Ljava/lang/Object;

    check-cast v5, Lf0/b;

    if-eq v5, v1, :cond_11

    move v7, v4

    goto :goto_a

    :cond_11
    const/4 v5, 0x0

    iput-object v5, v3, LF/F;->c:Ljava/lang/Object;

    const/4 v7, 0x0

    :goto_a
    if-eqz v7, :cond_13

    iget v3, v1, Lf0/b;->p:I

    add-int/2addr v3, v4

    iput v3, v1, Lf0/b;->p:I

    goto :goto_b

    :cond_12
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Only add dependencies during a tracking"

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_13
    :goto_b
    invoke-interface {v11, v10}, Lf0/d;->F(Lc0/r;)V

    if-eqz v2, :cond_14

    invoke-interface {v10}, Lc0/r;->l()V

    :cond_14
    if-eqz p1, :cond_15

    invoke-interface {v10}, Lc0/r;->p()V

    :cond_15
    if-nez v13, :cond_1e

    invoke-virtual {v12}, Landroid/graphics/Canvas;->restore()V

    goto/16 :goto_e

    :cond_16
    iget-object v6, v0, Lv0/o0;->d:Lf0/b;

    iget-wide v10, v6, Lf0/b;->s:J

    shr-long v12, v10, v5

    long-to-int v7, v12

    int-to-float v7, v7

    and-long/2addr v10, v3

    long-to-int v10, v10

    int-to-float v15, v10

    iget-wide v10, v0, Lv0/o0;->i:J

    shr-long v12, v10, v5

    long-to-int v5, v12

    int-to-float v5, v5

    add-float v12, v7, v5

    and-long/2addr v3, v10

    long-to-int v3, v3

    int-to-float v3, v3

    add-float v13, v15, v3

    iget-object v3, v6, Lf0/b;->a:Lf0/d;

    invoke-interface {v3}, Lf0/d;->a()F

    move-result v3

    cmpg-float v2, v3, v2

    if-gez v2, :cond_18

    iget-object v2, v0, Lv0/o0;->u:LT2/I;

    if-nez v2, :cond_17

    invoke-static {}, Lc0/p;->g()LT2/I;

    move-result-object v2

    iput-object v2, v0, Lv0/o0;->u:LT2/I;

    :cond_17
    iget-object v3, v0, Lv0/o0;->d:Lf0/b;

    iget-object v3, v3, Lf0/b;->a:Lf0/d;

    invoke-interface {v3}, Lf0/d;->a()F

    move-result v3

    invoke-virtual {v2, v3}, LT2/I;->c(F)V

    iget-object v2, v2, LT2/I;->b:Ljava/lang/Object;

    move-object v14, v2

    check-cast v14, Landroid/graphics/Paint;

    move v10, v7

    move v11, v15

    invoke-virtual/range {v9 .. v14}, Landroid/graphics/Canvas;->saveLayer(FFFFLandroid/graphics/Paint;)I

    goto :goto_c

    :cond_18
    invoke-interface/range {p1 .. p1}, Lc0/r;->n()V

    :goto_c
    invoke-interface {v1, v7, v15}, Lc0/r;->j(FF)V

    invoke-virtual/range {p0 .. p0}, Lv0/o0;->n()[F

    move-result-object v2

    invoke-interface {v1, v2}, Lc0/r;->t([F)V

    iget-object v2, v0, Lv0/o0;->d:Lf0/b;

    iget-boolean v3, v2, Lf0/b;->v:Z

    if-eqz v3, :cond_1c

    if-eqz v3, :cond_1c

    invoke-virtual {v2}, Lf0/b;->c()Lc0/H;

    move-result-object v2

    instance-of v3, v2, Lc0/F;

    if-eqz v3, :cond_19

    check-cast v2, Lc0/F;

    iget-object v2, v2, Lc0/F;->a:Lb0/d;

    invoke-static {v1, v2}, Lc0/r;->c(Lc0/r;Lb0/d;)V

    goto :goto_d

    :cond_19
    instance-of v3, v2, Lc0/G;

    if-eqz v3, :cond_1b

    iget-object v3, v0, Lv0/o0;->t:Lc0/i;

    if-nez v3, :cond_1a

    invoke-static {}, Lc0/p;->h()Lc0/i;

    move-result-object v3

    iput-object v3, v0, Lv0/o0;->t:Lc0/i;

    :cond_1a
    invoke-virtual {v3}, Lc0/i;->i()V

    check-cast v2, Lc0/G;

    iget-object v2, v2, Lc0/G;->a:Lb0/e;

    invoke-static {v3, v2}, Lc0/I;->b(Lc0/I;Lb0/e;)V

    const/4 v4, 0x1

    invoke-interface {v1, v3, v4}, Lc0/r;->m(Lc0/I;I)V

    goto :goto_d

    :cond_1b
    const/4 v4, 0x1

    instance-of v3, v2, Lc0/E;

    if-eqz v3, :cond_1c

    check-cast v2, Lc0/E;

    iget-object v2, v2, Lc0/E;->a:Lc0/i;

    invoke-interface {v1, v2, v4}, Lc0/r;->m(Lc0/I;I)V

    :cond_1c
    :goto_d
    iget-object v2, v0, Lv0/o0;->g:LD0/a;

    if-eqz v2, :cond_1d

    const/4 v3, 0x0

    invoke-virtual {v2, v1, v3}, LD0/a;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1d
    invoke-interface/range {p1 .. p1}, Lc0/r;->l()V

    :cond_1e
    :goto_e
    return-void
.end method

.method public final f([F)V
    .locals 1

    invoke-virtual {p0}, Lv0/o0;->m()[F

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {p1, v0}, Lc0/D;->g([F[F)V

    :cond_0
    return-void
.end method

.method public final g()V
    .locals 3

    const/4 v0, 0x0

    iput-object v0, p0, Lv0/o0;->g:LD0/a;

    iput-object v0, p0, Lv0/o0;->h:Lp/K;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lv0/o0;->j:Z

    iget-boolean v0, p0, Lv0/o0;->m:Z

    iget-object v1, p0, Lv0/o0;->f:Lv0/t;

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, p0, Lv0/o0;->m:Z

    invoke-virtual {v1, p0, v0}, Lv0/t;->v(Lu0/e0;Z)V

    :cond_0
    iget-object v0, p0, Lv0/o0;->e:Lc0/z;

    if-eqz v0, :cond_1

    iget-object v2, p0, Lv0/o0;->d:Lf0/b;

    invoke-interface {v0, v2}, Lc0/z;->a(Lf0/b;)V

    invoke-virtual {v1, p0}, Lv0/t;->D(Lu0/e0;)V

    :cond_1
    return-void
.end method

.method public final h(J)V
    .locals 6

    iget-object v0, p0, Lv0/o0;->d:Lf0/b;

    iget-wide v1, v0, Lf0/b;->s:J

    invoke-static {v1, v2, p1, p2}, LP0/h;->a(JJ)Z

    move-result v1

    if-nez v1, :cond_0

    iput-wide p1, v0, Lf0/b;->s:J

    iget-wide v1, v0, Lf0/b;->t:J

    const/16 v3, 0x20

    shr-long v3, p1, v3

    long-to-int v3, v3

    const-wide v4, 0xffffffffL

    and-long/2addr p1, v4

    long-to-int p1, p1

    iget-object p2, v0, Lf0/b;->a:Lf0/d;

    invoke-interface {p2, v3, v1, v2, p1}, Lf0/d;->x(IJI)V

    :cond_0
    sget-object p1, Lv0/k1;->a:Lv0/k1;

    iget-object p2, p0, Lv0/o0;->f:Lv0/t;

    invoke-virtual {p1, p2}, Lv0/k1;->a(Lv0/t;)V

    return-void
.end method

.method public final i()V
    .locals 12

    iget-boolean v0, p0, Lv0/o0;->m:Z

    if-eqz v0, :cond_3

    iget-wide v0, p0, Lv0/o0;->r:J

    sget-wide v2, Lc0/U;->b:J

    cmp-long v0, v0, v2

    const-wide v1, 0xffffffffL

    const/16 v3, 0x20

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lv0/o0;->d:Lf0/b;

    iget-wide v4, v0, Lf0/b;->t:J

    iget-wide v6, p0, Lv0/o0;->i:J

    invoke-static {v4, v5, v6, v7}, LP0/j;->a(JJ)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lv0/o0;->d:Lf0/b;

    iget-wide v4, p0, Lv0/o0;->r:J

    invoke-static {v4, v5}, Lc0/U;->a(J)F

    move-result v4

    iget-wide v5, p0, Lv0/o0;->i:J

    shr-long/2addr v5, v3

    long-to-int v5, v5

    int-to-float v5, v5

    mul-float/2addr v4, v5

    iget-wide v5, p0, Lv0/o0;->r:J

    invoke-static {v5, v6}, Lc0/U;->b(J)F

    move-result v5

    iget-wide v6, p0, Lv0/o0;->i:J

    and-long/2addr v6, v1

    long-to-int v6, v6

    int-to-float v6, v6

    mul-float/2addr v5, v6

    invoke-static {v4, v5}, La/a;->P(FF)J

    move-result-wide v4

    iget-wide v6, v0, Lf0/b;->u:J

    invoke-static {v6, v7, v4, v5}, Lb0/c;->b(JJ)Z

    move-result v6

    if-nez v6, :cond_1

    iput-wide v4, v0, Lf0/b;->u:J

    iget-object v0, v0, Lf0/b;->a:Lf0/d;

    invoke-interface {v0, v4, v5}, Lf0/d;->M(J)V

    :cond_1
    :goto_0
    iget-object v0, p0, Lv0/o0;->d:Lf0/b;

    iget-object v4, p0, Lv0/o0;->n:LP0/b;

    iget-object v5, p0, Lv0/o0;->o:LP0/k;

    iget-wide v6, p0, Lv0/o0;->i:J

    iget-wide v8, v0, Lf0/b;->t:J

    invoke-static {v8, v9, v6, v7}, LP0/j;->a(JJ)Z

    move-result v8

    if-nez v8, :cond_2

    iput-wide v6, v0, Lf0/b;->t:J

    iget-wide v8, v0, Lf0/b;->s:J

    shr-long v10, v8, v3

    long-to-int v3, v10

    and-long/2addr v1, v8

    long-to-int v1, v1

    iget-object v2, v0, Lf0/b;->a:Lf0/d;

    invoke-interface {v2, v3, v6, v7, v1}, Lf0/d;->x(IJI)V

    iget-wide v1, v0, Lf0/b;->i:J

    const-wide v6, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long v1, v1, v6

    if-nez v1, :cond_2

    const/4 v1, 0x1

    iput-boolean v1, v0, Lf0/b;->g:Z

    invoke-virtual {v0}, Lf0/b;->a()V

    :cond_2
    iput-object v4, v0, Lf0/b;->b:LP0/b;

    iput-object v5, v0, Lf0/b;->c:LP0/k;

    iget-object v1, p0, Lv0/o0;->w:Ls0/A;

    iput-object v1, v0, Lf0/b;->d:LE2/m;

    invoke-virtual {v0}, Lf0/b;->e()V

    iget-boolean v0, p0, Lv0/o0;->m:Z

    if-eqz v0, :cond_3

    const/4 v0, 0x0

    iput-boolean v0, p0, Lv0/o0;->m:Z

    iget-object v1, p0, Lv0/o0;->f:Lv0/t;

    invoke-virtual {v1, p0, v0}, Lv0/t;->v(Lu0/e0;Z)V

    :cond_3
    return-void
.end method

.method public final invalidate()V
    .locals 3

    iget-boolean v0, p0, Lv0/o0;->m:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lv0/o0;->j:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lv0/o0;->f:Lv0/t;

    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    iget-boolean v1, p0, Lv0/o0;->m:Z

    const/4 v2, 0x1

    if-eq v2, v1, :cond_0

    iput-boolean v2, p0, Lv0/o0;->m:Z

    invoke-virtual {v0, p0, v2}, Lv0/t;->v(Lu0/e0;Z)V

    :cond_0
    return-void
.end method

.method public final j(LD0/a;Lp/K;)V
    .locals 2

    iget-object v0, p0, Lv0/o0;->e:Lc0/z;

    if-eqz v0, :cond_1

    iget-object v1, p0, Lv0/o0;->d:Lf0/b;

    iget-boolean v1, v1, Lf0/b;->r:Z

    if-eqz v1, :cond_0

    invoke-interface {v0}, Lc0/z;->b()Lf0/b;

    move-result-object v0

    iput-object v0, p0, Lv0/o0;->d:Lf0/b;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lv0/o0;->j:Z

    iput-object p1, p0, Lv0/o0;->g:LD0/a;

    iput-object p2, p0, Lv0/o0;->h:Lp/K;

    sget-wide p1, Lc0/U;->b:J

    iput-wide p1, p0, Lv0/o0;->r:J

    iput-boolean v0, p0, Lv0/o0;->v:Z

    const p1, 0x7fffffff

    invoke-static {p1, p1}, Lp3/d;->f(II)J

    move-result-wide p1

    iput-wide p1, p0, Lv0/o0;->i:J

    const/4 p1, 0x0

    iput-object p1, p0, Lv0/o0;->s:Lc0/H;

    iput v0, p0, Lv0/o0;->q:I

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "layer should have been released before reuse"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "currently reuse is only supported when we manage the layer lifecycle"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final k(Lb0/b;Z)V
    .locals 0

    if-eqz p2, :cond_1

    invoke-virtual {p0}, Lv0/o0;->m()[F

    move-result-object p2

    if-nez p2, :cond_0

    const/4 p2, 0x0

    iput p2, p1, Lb0/b;->a:F

    iput p2, p1, Lb0/b;->b:F

    iput p2, p1, Lb0/b;->c:F

    iput p2, p1, Lb0/b;->d:F

    goto :goto_0

    :cond_0
    invoke-static {p2, p1}, Lc0/D;->c([FLb0/b;)V

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Lv0/o0;->n()[F

    move-result-object p2

    invoke-static {p2, p1}, Lc0/D;->c([FLb0/b;)V

    :goto_0
    return-void
.end method

.method public final l(J)Z
    .locals 2

    invoke-static {p1, p2}, Lb0/c;->d(J)F

    move-result v0

    invoke-static {p1, p2}, Lb0/c;->e(J)F

    move-result p1

    iget-object p2, p0, Lv0/o0;->d:Lf0/b;

    iget-boolean v1, p2, Lf0/b;->v:Z

    if-eqz v1, :cond_0

    invoke-virtual {p2}, Lf0/b;->c()Lc0/H;

    move-result-object p2

    const/4 v1, 0x0

    invoke-static {p2, v0, p1, v1, v1}, Lv0/K;->o(Lc0/H;FFLc0/I;Lc0/I;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x1

    return p1
.end method

.method public final m()[F
    .locals 2

    invoke-virtual {p0}, Lv0/o0;->n()[F

    move-result-object v0

    iget-object v1, p0, Lv0/o0;->l:[F

    if-nez v1, :cond_0

    invoke-static {}, Lc0/D;->a()[F

    move-result-object v1

    iput-object v1, p0, Lv0/o0;->l:[F

    :cond_0
    invoke-static {v0, v1}, Lv0/K;->m([F[F)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    return-object v1
.end method

.method public final n()[F
    .locals 31

    move-object/from16 v0, p0

    iget-object v1, v0, Lv0/o0;->d:Lf0/b;

    iget-wide v2, v1, Lf0/b;->u:J

    invoke-static {v2, v3}, La/a;->u0(J)Z

    move-result v2

    if-eqz v2, :cond_0

    iget-wide v2, v0, Lv0/o0;->i:J

    invoke-static {v2, v3}, Lp3/d;->R(J)J

    move-result-wide v2

    invoke-static {v2, v3}, Lp3/d;->z(J)J

    move-result-wide v2

    goto :goto_0

    :cond_0
    iget-wide v2, v1, Lf0/b;->u:J

    :goto_0
    iget-object v4, v0, Lv0/o0;->k:[F

    invoke-static {v4}, Lc0/D;->d([F)V

    invoke-static {}, Lc0/D;->a()[F

    move-result-object v5

    invoke-static {v2, v3}, Lb0/c;->d(J)F

    move-result v6

    neg-float v6, v6

    invoke-static {v2, v3}, Lb0/c;->e(J)F

    move-result v7

    neg-float v7, v7

    const/4 v8, 0x0

    invoke-static {v5, v6, v7, v8}, Lc0/D;->h([FFFF)V

    invoke-static {v4, v5}, Lc0/D;->g([F[F)V

    invoke-static {}, Lc0/D;->a()[F

    move-result-object v5

    iget-object v1, v1, Lf0/b;->a:Lf0/d;

    invoke-interface {v1}, Lf0/d;->y()F

    move-result v6

    invoke-interface {v1}, Lf0/d;->r()F

    move-result v7

    invoke-static {v5, v6, v7, v8}, Lc0/D;->h([FFFF)V

    invoke-interface {v1}, Lf0/d;->C()F

    move-result v6

    float-to-double v6, v6

    const-wide v9, 0x400921fb54442d18L    # Math.PI

    mul-double/2addr v6, v9

    const-wide v11, 0x4066800000000000L    # 180.0

    div-double/2addr v6, v11

    invoke-static {v6, v7}, Ljava/lang/Math;->cos(D)D

    move-result-wide v13

    double-to-float v13, v13

    invoke-static {v6, v7}, Ljava/lang/Math;->sin(D)D

    move-result-wide v6

    double-to-float v6, v6

    const/4 v7, 0x1

    aget v14, v5, v7

    const/4 v15, 0x2

    aget v16, v5, v15

    mul-float v17, v14, v13

    mul-float v18, v16, v6

    sub-float v17, v17, v18

    mul-float/2addr v14, v6

    mul-float v16, v16, v13

    add-float v16, v16, v14

    const/4 v14, 0x5

    aget v18, v5, v14

    const/16 v19, 0x6

    aget v20, v5, v19

    mul-float v21, v18, v13

    mul-float v22, v20, v6

    sub-float v21, v21, v22

    mul-float v18, v18, v6

    mul-float v20, v20, v13

    add-float v20, v20, v18

    const/16 v18, 0x9

    aget v22, v5, v18

    const/16 v23, 0xa

    aget v24, v5, v23

    mul-float v25, v22, v13

    mul-float v26, v24, v6

    sub-float v25, v25, v26

    mul-float v22, v22, v6

    mul-float v24, v24, v13

    add-float v24, v24, v22

    const/16 v22, 0xd

    aget v26, v5, v22

    const/16 v27, 0xe

    aget v28, v5, v27

    mul-float v29, v26, v13

    mul-float v30, v28, v6

    sub-float v29, v29, v30

    mul-float v26, v26, v6

    mul-float v28, v28, v13

    add-float v28, v28, v26

    aput v17, v5, v7

    aput v16, v5, v15

    aput v21, v5, v14

    aput v20, v5, v19

    aput v25, v5, v18

    aput v24, v5, v23

    aput v29, v5, v22

    aput v28, v5, v27

    invoke-interface {v1}, Lf0/d;->H()F

    move-result v6

    float-to-double v6, v6

    mul-double/2addr v6, v9

    div-double/2addr v6, v11

    invoke-static {v6, v7}, Ljava/lang/Math;->cos(D)D

    move-result-wide v9

    double-to-float v9, v9

    invoke-static {v6, v7}, Ljava/lang/Math;->sin(D)D

    move-result-wide v6

    double-to-float v6, v6

    const/4 v7, 0x0

    aget v10, v5, v7

    aget v11, v5, v15

    mul-float v12, v10, v9

    mul-float v13, v11, v6

    add-float/2addr v13, v12

    neg-float v10, v10

    mul-float/2addr v10, v6

    mul-float/2addr v11, v9

    add-float/2addr v11, v10

    const/4 v10, 0x4

    aget v12, v5, v10

    aget v14, v5, v19

    mul-float v16, v12, v9

    mul-float v17, v14, v6

    add-float v17, v17, v16

    neg-float v12, v12

    mul-float/2addr v12, v6

    mul-float/2addr v14, v9

    add-float/2addr v14, v12

    const/16 v12, 0x8

    aget v8, v5, v12

    aget v18, v5, v23

    mul-float v20, v8, v9

    mul-float v21, v18, v6

    add-float v21, v21, v20

    neg-float v8, v8

    mul-float/2addr v8, v6

    mul-float v18, v18, v9

    add-float v18, v18, v8

    const/16 v8, 0xc

    aget v12, v5, v8

    aget v22, v5, v27

    mul-float v24, v12, v9

    mul-float v25, v22, v6

    add-float v25, v25, v24

    neg-float v12, v12

    mul-float/2addr v12, v6

    mul-float v22, v22, v9

    add-float v22, v22, v12

    aput v13, v5, v7

    aput v11, v5, v15

    aput v17, v5, v10

    aput v14, v5, v19

    const/16 v6, 0x8

    aput v21, v5, v6

    aput v18, v5, v23

    aput v25, v5, v8

    aput v22, v5, v27

    invoke-interface {v1}, Lf0/d;->K()F

    move-result v6

    invoke-static {v5, v6}, Lc0/D;->e([FF)V

    invoke-interface {v1}, Lf0/d;->p()F

    move-result v6

    invoke-interface {v1}, Lf0/d;->J()F

    move-result v1

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v5, v6, v1, v7}, Lc0/D;->f([FFFF)V

    invoke-static {v4, v5}, Lc0/D;->g([F[F)V

    invoke-static {}, Lc0/D;->a()[F

    move-result-object v1

    invoke-static {v2, v3}, Lb0/c;->d(J)F

    move-result v5

    invoke-static {v2, v3}, Lb0/c;->e(J)F

    move-result v2

    const/4 v3, 0x0

    invoke-static {v1, v5, v2, v3}, Lc0/D;->h([FFFF)V

    invoke-static {v4, v1}, Lc0/D;->g([F[F)V

    return-object v4
.end method
