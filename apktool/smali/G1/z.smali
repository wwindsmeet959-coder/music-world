.class public final LG1/z;
.super Lh0/b;
.source "SourceFile"


# instance fields
.field public h:Lh0/b;

.field public final i:Lh0/b;

.field public final j:Ls0/j;

.field public final k:I

.field public final l:Z

.field public final m:Z

.field public final n:LJ/g0;

.field public o:J

.field public p:Z

.field public final q:LJ/f0;

.field public final r:LJ/j0;


# direct methods
.method public constructor <init>(Lh0/b;Lh0/b;Ls0/j;IZZ)V
    .locals 0

    invoke-direct {p0}, Lh0/b;-><init>()V

    iput-object p1, p0, LG1/z;->h:Lh0/b;

    iput-object p2, p0, LG1/z;->i:Lh0/b;

    iput-object p3, p0, LG1/z;->j:Ls0/j;

    iput p4, p0, LG1/z;->k:I

    iput-boolean p5, p0, LG1/z;->l:Z

    iput-boolean p6, p0, LG1/z;->m:Z

    const/4 p1, 0x0

    invoke-static {p1}, LJ/d;->M(I)LJ/g0;

    move-result-object p1

    iput-object p1, p0, LG1/z;->n:LJ/g0;

    const-wide/16 p1, -0x1

    iput-wide p1, p0, LG1/z;->o:J

    const/high16 p1, 0x3f800000    # 1.0f

    invoke-static {p1}, LJ/d;->L(F)LJ/f0;

    move-result-object p1

    iput-object p1, p0, LG1/z;->q:LJ/f0;

    sget-object p1, LJ/W;->i:LJ/W;

    const/4 p2, 0x0

    invoke-static {p2, p1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, LG1/z;->r:LJ/j0;

    return-void
.end method


# virtual methods
.method public final b(F)V
    .locals 1

    iget-object v0, p0, LG1/z;->q:LJ/f0;

    invoke-virtual {v0, p1}, LJ/f0;->i(F)V

    return-void
.end method

.method public final e(Lc0/l;)V
    .locals 1

    iget-object v0, p0, LG1/z;->r:LJ/j0;

    invoke-virtual {v0, p1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final h()J
    .locals 10

    iget-object v0, p0, LG1/z;->h:Lh0/b;

    const-wide/16 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lh0/b;->h()J

    move-result-wide v3

    goto :goto_0

    :cond_0
    move-wide v3, v1

    :goto_0
    iget-object v0, p0, LG1/z;->i:Lh0/b;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lh0/b;->h()J

    move-result-wide v1

    :cond_1
    const-wide v5, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long v0, v3, v5

    const/4 v7, 0x0

    const/4 v8, 0x1

    if-eqz v0, :cond_2

    move v0, v8

    goto :goto_1

    :cond_2
    move v0, v7

    :goto_1
    cmp-long v9, v1, v5

    if-eqz v9, :cond_3

    move v7, v8

    :cond_3
    if-eqz v0, :cond_4

    if-eqz v7, :cond_4

    invoke-static {v3, v4}, Lb0/f;->e(J)F

    move-result v0

    invoke-static {v1, v2}, Lb0/f;->e(J)F

    move-result v5

    invoke-static {v0, v5}, Ljava/lang/Math;->max(FF)F

    move-result v0

    invoke-static {v3, v4}, Lb0/f;->b(J)F

    move-result v3

    invoke-static {v1, v2}, Lb0/f;->b(J)F

    move-result v1

    invoke-static {v3, v1}, Ljava/lang/Math;->max(FF)F

    move-result v1

    invoke-static {v0, v1}, Lp3/d;->m(FF)J

    move-result-wide v3

    goto :goto_2

    :cond_4
    iget-boolean v8, p0, LG1/z;->m:Z

    if-eqz v8, :cond_6

    if-eqz v0, :cond_5

    goto :goto_2

    :cond_5
    if-eqz v7, :cond_6

    move-wide v3, v1

    goto :goto_2

    :cond_6
    move-wide v3, v5

    :goto_2
    return-wide v3
.end method

.method public final i(Lu0/F;)V
    .locals 9

    iget-boolean v0, p0, LG1/z;->p:Z

    iget-object v1, p0, LG1/z;->q:LJ/f0;

    iget-object v2, p0, LG1/z;->i:Lh0/b;

    if-eqz v0, :cond_0

    invoke-virtual {v1}, LJ/f0;->f()F

    move-result v0

    invoke-virtual {p0, p1, v2, v0}, LG1/z;->j(Lu0/F;Lh0/b;F)V

    return-void

    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v3

    iget-wide v5, p0, LG1/z;->o:J

    const-wide/16 v7, -0x1

    cmp-long v0, v5, v7

    if-nez v0, :cond_1

    iput-wide v3, p0, LG1/z;->o:J

    :cond_1
    iget-wide v5, p0, LG1/z;->o:J

    sub-long/2addr v3, v5

    long-to-float v0, v3

    iget v3, p0, LG1/z;->k:I

    int-to-float v3, v3

    div-float/2addr v0, v3

    const/4 v3, 0x0

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-static {v0, v3, v4}, LE1/b;->B(FFF)F

    move-result v3

    invoke-virtual {v1}, LJ/f0;->f()F

    move-result v5

    mul-float/2addr v5, v3

    iget-boolean v3, p0, LG1/z;->l:Z

    if-eqz v3, :cond_2

    invoke-virtual {v1}, LJ/f0;->f()F

    move-result v1

    sub-float/2addr v1, v5

    goto :goto_0

    :cond_2
    invoke-virtual {v1}, LJ/f0;->f()F

    move-result v1

    :goto_0
    cmpl-float v0, v0, v4

    const/4 v3, 0x1

    if-ltz v0, :cond_3

    move v0, v3

    goto :goto_1

    :cond_3
    const/4 v0, 0x0

    :goto_1
    iput-boolean v0, p0, LG1/z;->p:Z

    iget-object v0, p0, LG1/z;->h:Lh0/b;

    invoke-virtual {p0, p1, v0, v1}, LG1/z;->j(Lu0/F;Lh0/b;F)V

    invoke-virtual {p0, p1, v2, v5}, LG1/z;->j(Lu0/F;Lh0/b;F)V

    iget-boolean p1, p0, LG1/z;->p:Z

    if-eqz p1, :cond_4

    const/4 p1, 0x0

    iput-object p1, p0, LG1/z;->h:Lh0/b;

    goto :goto_2

    :cond_4
    iget-object p1, p0, LG1/z;->n:LJ/g0;

    invoke-virtual {p1}, LJ/g0;->f()I

    move-result v0

    add-int/2addr v0, v3

    invoke-virtual {p1, v0}, LJ/g0;->i(I)V

    :goto_2
    return-void
.end method

.method public final j(Lu0/F;Lh0/b;F)V
    .locals 11

    if-eqz p2, :cond_7

    const/4 v0, 0x0

    cmpg-float v0, p3, v0

    if-gtz v0, :cond_0

    goto/16 :goto_4

    :cond_0
    iget-object v6, p1, Lu0/F;->d:Le0/b;

    invoke-interface {v6}, Le0/d;->b()J

    move-result-wide v2

    invoke-virtual {p2}, Lh0/b;->h()J

    move-result-wide v4

    const-wide v7, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long v0, v4, v7

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {v4, v5}, Lb0/f;->f(J)Z

    move-result v0

    if-eqz v0, :cond_2

    :goto_0
    move-wide v4, v2

    goto :goto_2

    :cond_2
    cmp-long v0, v2, v7

    if-nez v0, :cond_3

    goto :goto_1

    :cond_3
    invoke-static {v2, v3}, Lb0/f;->f(J)Z

    move-result v0

    if-eqz v0, :cond_4

    :goto_1
    goto :goto_0

    :cond_4
    iget-object v0, p0, LG1/z;->j:Ls0/j;

    invoke-interface {v0, v4, v5, v2, v3}, Ls0/j;->a(JJ)J

    move-result-wide v9

    invoke-static {v4, v5, v9, v10}, Ls0/W;->i(JJ)J

    move-result-wide v4

    :goto_2
    cmp-long v0, v2, v7

    iget-object v7, p0, LG1/z;->r:LJ/j0;

    if-nez v0, :cond_5

    goto :goto_3

    :cond_5
    invoke-static {v2, v3}, Lb0/f;->f(J)Z

    move-result v0

    if-eqz v0, :cond_6

    :goto_3
    invoke-virtual {v7}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Lc0/l;

    move-object v0, p2

    move-object v1, p1

    move-wide v2, v4

    move v4, p3

    move-object v5, v6

    invoke-virtual/range {v0 .. v5}, Lh0/b;->g(Lu0/F;JFLc0/l;)V

    goto :goto_4

    :cond_6
    invoke-static {v2, v3}, Lb0/f;->e(J)F

    move-result v0

    invoke-static {v4, v5}, Lb0/f;->e(J)F

    move-result v8

    sub-float/2addr v0, v8

    const/4 v8, 0x2

    int-to-float v8, v8

    div-float v9, v0, v8

    invoke-static {v2, v3}, Lb0/f;->b(J)F

    move-result v0

    invoke-static {v4, v5}, Lb0/f;->b(J)F

    move-result v2

    sub-float/2addr v0, v2

    div-float v8, v0, v8

    iget-object v0, v6, Le0/b;->e:LI0/h;

    iget-object v0, v0, LI0/h;->e:Ljava/lang/Object;

    check-cast v0, LA/G;

    invoke-virtual {v0, v9, v8, v9, v8}, LA/G;->n(FFFF)V

    invoke-virtual {v7}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, Lc0/l;

    move-object v0, p2

    move-object v1, p1

    move-wide v2, v4

    move v4, p3

    move-object v5, v7

    invoke-virtual/range {v0 .. v5}, Lh0/b;->g(Lu0/F;JFLc0/l;)V

    iget-object v0, v6, Le0/b;->e:LI0/h;

    iget-object v0, v0, LI0/h;->e:Ljava/lang/Object;

    check-cast v0, LA/G;

    neg-float v1, v9

    neg-float v2, v8

    invoke-virtual {v0, v1, v2, v1, v2}, LA/G;->n(FFFF)V

    :cond_7
    :goto_4
    return-void
.end method
