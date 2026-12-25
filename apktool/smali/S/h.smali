.class public final LS/h;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public constructor <init>(La0/t;Landroidx/compose/ui/focus/b;LD2/c;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LS/h;->e:I

    .line 1
    iput-object p1, p0, LS/h;->f:Ljava/lang/Object;

    iput-object p2, p0, LS/h;->g:Ljava/lang/Object;

    check-cast p3, LE2/m;

    iput-object p3, p0, LS/h;->h:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, LS/h;->e:I

    iput-object p1, p0, LS/h;->f:Ljava/lang/Object;

    iput-object p2, p0, LS/h;->g:Ljava/lang/Object;

    iput-object p3, p0, LS/h;->h:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Ljava/util/ArrayList;Lu/p;ZLJ/c0;)V
    .locals 0

    const/16 p3, 0x9

    iput p3, p0, LS/h;->e:I

    .line 3
    iput-object p1, p0, LS/h;->f:Ljava/lang/Object;

    iput-object p2, p0, LS/h;->g:Ljava/lang/Object;

    iput-object p4, p0, LS/h;->h:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    iget v0, p0, LS/h;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ly/k0;

    iget-object v0, p0, LS/h;->g:Ljava/lang/Object;

    check-cast v0, LD0/e;

    iget-object v1, v0, LD0/e;->a:Ljava/lang/Object;

    move-object v2, v1

    check-cast v2, LD0/l;

    invoke-virtual {v2}, LD0/l;->a()LD0/H;

    move-result-object v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    iget-object v2, v2, LD0/H;->a:LD0/B;

    goto :goto_0

    :cond_0
    move-object v2, v3

    :goto_0
    iget-object v4, p0, LS/h;->h:Ljava/lang/Object;

    check-cast v4, Ly/c0;

    iget-object v4, v4, Ly/c0;->a:LJ/g0;

    invoke-virtual {v4}, LJ/g0;->f()I

    move-result v5

    const/4 v6, 0x1

    and-int/2addr v5, v6

    if-eqz v5, :cond_1

    goto :goto_1

    :cond_1
    const/4 v6, 0x0

    :goto_1
    if-eqz v6, :cond_2

    move-object v5, v1

    check-cast v5, LD0/l;

    invoke-virtual {v5}, LD0/l;->a()LD0/H;

    move-result-object v5

    if-eqz v5, :cond_2

    iget-object v5, v5, LD0/H;->b:LD0/B;

    goto :goto_2

    :cond_2
    move-object v5, v3

    :goto_2
    iget-object v6, p0, LS/h;->f:Ljava/lang/Object;

    check-cast v6, Ly/G0;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz v2, :cond_3

    invoke-virtual {v2, v5}, LD0/B;->c(LD0/B;)LD0/B;

    move-result-object v5

    :cond_3
    invoke-virtual {v4}, LJ/g0;->f()I

    move-result v2

    and-int/lit8 v2, v2, 0x2

    if-eqz v2, :cond_4

    move-object v2, v1

    check-cast v2, LD0/l;

    invoke-virtual {v2}, LD0/l;->a()LD0/H;

    move-result-object v2

    if-eqz v2, :cond_4

    iget-object v2, v2, LD0/H;->c:LD0/B;

    goto :goto_3

    :cond_4
    move-object v2, v3

    :goto_3
    if-eqz v5, :cond_5

    invoke-virtual {v5, v2}, LD0/B;->c(LD0/B;)LD0/B;

    move-result-object v2

    :cond_5
    invoke-virtual {v4}, LJ/g0;->f()I

    move-result v4

    and-int/lit8 v4, v4, 0x4

    if-eqz v4, :cond_6

    check-cast v1, LD0/l;

    invoke-virtual {v1}, LD0/l;->a()LD0/H;

    move-result-object v1

    if-eqz v1, :cond_6

    iget-object v3, v1, LD0/H;->d:LD0/B;

    :cond_6
    if-eqz v2, :cond_7

    invoke-virtual {v2, v3}, LD0/B;->c(LD0/B;)LD0/B;

    move-result-object v3

    :cond_7
    if-eqz v3, :cond_8

    iget-object p1, p1, Ly/k0;->a:LD0/d;

    iget v1, v0, LD0/e;->c:I

    iget v0, v0, LD0/e;->b:I

    invoke-virtual {p1, v3, v0, v1}, LD0/d;->a(LD0/B;II)V

    :cond_8
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, Ljava/util/List;

    iget-object v0, p0, LS/h;->h:Ljava/lang/Object;

    check-cast v0, LE2/w;

    iget-object v0, v0, LE2/w;->d:Ljava/lang/Object;

    check-cast v0, LJ0/C;

    iget-object v1, p0, LS/h;->f:Ljava/lang/Object;

    check-cast v1, LA/A;

    invoke-virtual {v1, p1}, LA/A;->s(Ljava/util/List;)LJ0/w;

    move-result-object p1

    if-eqz v0, :cond_9

    const/4 v1, 0x0

    invoke-virtual {v0, v1, p1}, LJ0/C;->a(LJ0/w;LJ0/w;)V

    :cond_9
    iget-object v0, p0, LS/h;->g:Ljava/lang/Object;

    check-cast v0, Ly/A;

    invoke-virtual {v0, p1}, Ly/A;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    check-cast p1, Le0/d;

    iget-object v0, p0, LS/h;->f:Ljava/lang/Object;

    check-cast v0, Ly/b0;

    invoke-virtual {v0}, Ly/b0;->d()Ly/D0;

    move-result-object v1

    if-eqz v1, :cond_1b

    invoke-interface {p1}, Le0/d;->I()LI0/h;

    move-result-object p1

    invoke-virtual {p1}, LI0/h;->j()Lc0/r;

    move-result-object p1

    iget-object v2, v0, Ly/b0;->x:LJ/j0;

    invoke-virtual {v2}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LD0/I;

    iget-wide v2, v2, LD0/I;->a:J

    iget-object v4, v0, Ly/b0;->y:LJ/j0;

    invoke-virtual {v4}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LD0/I;

    iget-wide v4, v4, LD0/I;->a:J

    iget-wide v6, v0, Ly/b0;->w:J

    invoke-static {v2, v3}, LD0/I;->b(J)Z

    move-result v8

    iget-object v9, p0, LS/h;->h:Ljava/lang/Object;

    check-cast v9, Ly/J0;

    iget-object v1, v1, Ly/D0;->a:LD0/G;

    iget-object v10, v1, LD0/G;->a:LD0/F;

    iget-object v0, v0, Ly/b0;->v:LT2/I;

    if-nez v8, :cond_a

    invoke-virtual {v0, v6, v7}, LT2/I;->e(J)V

    invoke-static {v2, v3}, LD0/I;->e(J)I

    move-result v4

    invoke-virtual {v9, v4}, Ly/J0;->a(I)I

    invoke-static {v2, v3}, LD0/I;->d(J)I

    move-result v2

    invoke-virtual {v9, v2}, Ly/J0;->a(I)I

    if-eq v4, v2, :cond_e

    invoke-virtual {v1, v4, v2}, LD0/G;->j(II)Lc0/i;

    move-result-object v2

    invoke-interface {p1, v2, v0}, Lc0/r;->s(Lc0/I;LT2/I;)V

    goto :goto_5

    :cond_a
    invoke-static {v4, v5}, LD0/I;->b(J)Z

    move-result v2

    if-nez v2, :cond_d

    iget-object v2, v10, LD0/F;->b:LD0/J;

    invoke-virtual {v2}, LD0/J;->c()J

    move-result-wide v2

    new-instance v6, Lc0/u;

    invoke-direct {v6, v2, v3}, Lc0/u;-><init>(J)V

    const-wide/16 v7, 0x10

    cmp-long v2, v2, v7

    if-nez v2, :cond_b

    const/4 v6, 0x0

    :cond_b
    if-eqz v6, :cond_c

    iget-wide v2, v6, Lc0/u;->a:J

    goto :goto_4

    :cond_c
    sget-wide v2, Lc0/u;->b:J

    :goto_4
    invoke-static {v2, v3}, Lc0/u;->e(J)F

    move-result v6

    const v7, 0x3e4ccccd    # 0.2f

    mul-float/2addr v6, v7

    invoke-static {v6, v2, v3}, Lc0/u;->c(FJ)J

    move-result-wide v2

    invoke-virtual {v0, v2, v3}, LT2/I;->e(J)V

    invoke-static {v4, v5}, LD0/I;->e(J)I

    move-result v2

    invoke-virtual {v9, v2}, Ly/J0;->a(I)I

    invoke-static {v4, v5}, LD0/I;->d(J)I

    move-result v3

    invoke-virtual {v9, v3}, Ly/J0;->a(I)I

    if-eq v2, v3, :cond_e

    invoke-virtual {v1, v2, v3}, LD0/G;->j(II)Lc0/i;

    move-result-object v2

    invoke-interface {p1, v2, v0}, Lc0/r;->s(Lc0/I;LT2/I;)V

    goto :goto_5

    :cond_d
    iget-object v2, p0, LS/h;->g:Ljava/lang/Object;

    check-cast v2, LJ0/w;

    iget-wide v2, v2, LJ0/w;->b:J

    invoke-static {v2, v3}, LD0/I;->b(J)Z

    move-result v4

    if-nez v4, :cond_e

    invoke-virtual {v0, v6, v7}, LT2/I;->e(J)V

    invoke-static {v2, v3}, LD0/I;->e(J)I

    move-result v4

    invoke-virtual {v9, v4}, Ly/J0;->a(I)I

    invoke-static {v2, v3}, LD0/I;->d(J)I

    move-result v2

    invoke-virtual {v9, v2}, Ly/J0;->a(I)I

    if-eq v4, v2, :cond_e

    invoke-virtual {v1, v4, v2}, LD0/G;->j(II)Lc0/i;

    move-result-object v2

    invoke-interface {p1, v2, v0}, Lc0/r;->s(Lc0/I;LT2/I;)V

    :cond_e
    :goto_5
    iget-wide v2, v1, LD0/G;->c:J

    const/16 v0, 0x20

    shr-long v4, v2, v0

    long-to-int v4, v4

    int-to-float v4, v4

    iget-object v1, v1, LD0/G;->b:LD0/n;

    iget v5, v1, LD0/n;->d:F

    cmpg-float v4, v4, v5

    const/4 v5, 0x1

    const/4 v6, 0x0

    const-wide v7, 0xffffffffL

    if-gez v4, :cond_f

    goto :goto_6

    :cond_f
    iget-boolean v4, v1, LD0/n;->c:Z

    if-nez v4, :cond_11

    and-long v11, v2, v7

    long-to-int v4, v11

    int-to-float v4, v4

    iget v9, v1, LD0/n;->e:F

    cmpg-float v4, v4, v9

    if-gez v4, :cond_10

    goto :goto_6

    :cond_10
    move v4, v6

    goto :goto_7

    :cond_11
    :goto_6
    move v4, v5

    :goto_7
    if-eqz v4, :cond_12

    iget v4, v10, LD0/F;->f:I

    const/4 v9, 0x3

    invoke-static {v4, v9}, LG2/a;->r(II)Z

    move-result v4

    if-nez v4, :cond_12

    move v9, v5

    goto :goto_8

    :cond_12
    move v9, v6

    :goto_8
    if-eqz v9, :cond_13

    shr-long v4, v2, v0

    long-to-int v0, v4

    int-to-float v0, v0

    and-long/2addr v2, v7

    long-to-int v2, v2

    int-to-float v2, v2

    const-wide/16 v3, 0x0

    invoke-static {v0, v2}, Lp3/d;->m(FF)J

    move-result-wide v5

    invoke-static {v3, v4, v5, v6}, Landroid/support/v4/media/session/b;->k(JJ)Lb0/d;

    move-result-object v0

    invoke-interface {p1}, Lc0/r;->n()V

    invoke-static {p1, v0}, Lc0/r;->c(Lc0/r;Lb0/d;)V

    :cond_13
    iget-object v0, v10, LD0/F;->b:LD0/J;

    iget-object v0, v0, LD0/J;->a:LD0/B;

    iget-object v2, v0, LD0/B;->m:LO0/h;

    iget-object v3, v0, LD0/B;->a:LO0/l;

    if-nez v2, :cond_14

    sget-object v2, LO0/h;->b:LO0/h;

    :cond_14
    move-object v7, v2

    iget-object v2, v0, LD0/B;->n:Lc0/O;

    if-nez v2, :cond_15

    sget-object v2, Lc0/O;->d:Lc0/O;

    :cond_15
    move-object v6, v2

    iget-object v0, v0, LD0/B;->o:Le0/c;

    if-nez v0, :cond_16

    sget-object v0, Le0/f;->b:Le0/f;

    :cond_16
    move-object v8, v0

    :try_start_0
    invoke-interface {v3}, LO0/l;->c()Lc0/p;

    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sget-object v0, LO0/j;->a:LO0/j;

    if-eqz v4, :cond_18

    if-eq v3, v0, :cond_17

    :try_start_1
    invoke-interface {v3}, LO0/l;->a()F

    move-result v0

    :goto_9
    move v5, v0

    goto :goto_a

    :catchall_0
    move-exception v0

    goto :goto_e

    :cond_17
    const/high16 v0, 0x3f800000    # 1.0f

    goto :goto_9

    :goto_a
    move-object v2, v1

    move-object v3, p1

    invoke-static/range {v2 .. v8}, LD0/n;->h(LD0/n;Lc0/r;Lc0/p;FLc0/O;LO0/h;Le0/c;)V

    goto :goto_d

    :cond_18
    if-eq v3, v0, :cond_19

    invoke-interface {v3}, LO0/l;->b()J

    move-result-wide v2

    :goto_b
    move-wide v4, v2

    goto :goto_c

    :cond_19
    sget-wide v2, Lc0/u;->b:J

    goto :goto_b

    :goto_c
    move-object v2, v1

    move-object v3, p1

    invoke-static/range {v2 .. v8}, LD0/n;->g(LD0/n;Lc0/r;JLc0/O;LO0/h;Le0/c;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_d
    if-eqz v9, :cond_1b

    invoke-interface {p1}, Lc0/r;->l()V

    goto :goto_f

    :goto_e
    if-eqz v9, :cond_1a

    invoke-interface {p1}, Lc0/r;->l()V

    :cond_1a
    throw v0

    :cond_1b
    :goto_f
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    check-cast p1, LJ0/w;

    iget-object v0, p0, LS/h;->g:Ljava/lang/Object;

    check-cast v0, LJ/c0;

    invoke-interface {v0, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    iget-object v0, p0, LS/h;->h:Ljava/lang/Object;

    check-cast v0, LJ/c0;

    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v2, p1, LJ0/w;->a:LD0/g;

    iget-object v2, v2, LD0/g;->a:Ljava/lang/String;

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    iget-object p1, p1, LJ0/w;->a:LD0/g;

    iget-object v2, p1, LD0/g;->a:Ljava/lang/String;

    invoke-interface {v0, v2}, LJ/c0;->setValue(Ljava/lang/Object;)V

    if-nez v1, :cond_1c

    iget-object v0, p0, LS/h;->f:Ljava/lang/Object;

    check-cast v0, LD2/c;

    iget-object p1, p1, LD0/g;->a:Ljava/lang/String;

    invoke-interface {v0, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1c
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_3
    check-cast p1, Ls0/P;

    iget-object v0, p0, LS/h;->f:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_10
    iget-object v3, p0, LS/h;->g:Ljava/lang/Object;

    check-cast v3, Lu/p;

    if-ge v2, v1, :cond_1e

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lu/p;

    if-eq v4, v3, :cond_1d

    invoke-virtual {v4, p1}, Lu/p;->b(Ls0/P;)V

    :cond_1d
    add-int/lit8 v2, v2, 0x1

    goto :goto_10

    :cond_1e
    if-eqz v3, :cond_1f

    invoke-virtual {v3, p1}, Lu/p;->b(Ls0/P;)V

    :cond_1f
    iget-object p1, p0, LS/h;->h:Ljava/lang/Object;

    check-cast p1, LJ/c0;

    invoke-interface {p1}, LJ/X0;->getValue()Ljava/lang/Object;

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_4
    check-cast p1, Ls0/P;

    iget-object v0, p0, LS/h;->h:Ljava/lang/Object;

    check-cast v0, Lt/a0;

    iget-object v1, v0, Lt/a0;->q:Lt/Z;

    iget-object v2, p0, LS/h;->g:Ljava/lang/Object;

    check-cast v2, Ls0/J;

    invoke-interface {v2}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v3

    invoke-virtual {v1, v3}, Lt/Z;->a(LP0/k;)F

    move-result v1

    invoke-interface {v2, v1}, LP0/b;->S(F)I

    move-result v1

    iget-object v0, v0, Lt/a0;->q:Lt/Z;

    iget v0, v0, Lt/Z;->b:F

    invoke-interface {v2, v0}, LP0/b;->S(F)I

    move-result v0

    iget-object v2, p0, LS/h;->f:Ljava/lang/Object;

    check-cast v2, Ls0/Q;

    invoke-static {p1, v2, v1, v0}, Ls0/P;->d(Ls0/P;Ls0/Q;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_5
    check-cast p1, Ls0/P;

    iget-object v0, p0, LS/h;->f:Ljava/lang/Object;

    check-cast v0, Lt/Y;

    iget-boolean v1, v0, Lt/Y;->u:Z

    iget-object v2, p0, LS/h;->h:Ljava/lang/Object;

    check-cast v2, Ls0/J;

    iget-object v3, p0, LS/h;->g:Ljava/lang/Object;

    check-cast v3, Ls0/Q;

    if-eqz v1, :cond_20

    iget v1, v0, Lt/Y;->q:F

    invoke-interface {v2, v1}, LP0/b;->S(F)I

    move-result v1

    iget v0, v0, Lt/Y;->r:F

    invoke-interface {v2, v0}, LP0/b;->S(F)I

    move-result v0

    invoke-static {p1, v3, v1, v0}, Ls0/P;->f(Ls0/P;Ls0/Q;II)V

    goto :goto_11

    :cond_20
    iget v1, v0, Lt/Y;->q:F

    invoke-interface {v2, v1}, LP0/b;->S(F)I

    move-result v1

    iget v0, v0, Lt/Y;->r:F

    invoke-interface {v2, v0}, LP0/b;->S(F)I

    move-result v0

    invoke-static {p1, v3, v1, v0}, Ls0/P;->d(Ls0/P;Ls0/Q;II)V

    :goto_11
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_6
    check-cast p1, Ls0/P;

    iget-object v0, p0, LS/h;->f:Ljava/lang/Object;

    check-cast v0, Lt/X;

    iget-boolean v1, v0, Lt/X;->s:Z

    iget-object v2, p0, LS/h;->h:Ljava/lang/Object;

    check-cast v2, Ls0/J;

    iget-object v3, p0, LS/h;->g:Ljava/lang/Object;

    check-cast v3, Ls0/Q;

    if-eqz v1, :cond_21

    iget v1, v0, Lt/X;->q:F

    invoke-interface {v2, v1}, LP0/b;->S(F)I

    move-result v1

    iget v0, v0, Lt/X;->r:F

    invoke-interface {v2, v0}, LP0/b;->S(F)I

    move-result v0

    invoke-static {p1, v3, v1, v0}, Ls0/P;->f(Ls0/P;Ls0/Q;II)V

    goto :goto_12

    :cond_21
    iget v1, v0, Lt/X;->q:F

    invoke-interface {v2, v1}, LP0/b;->S(F)I

    move-result v1

    iget v0, v0, Lt/X;->r:F

    invoke-interface {v2, v0}, LP0/b;->S(F)I

    move-result v0

    invoke-static {p1, v3, v1, v0}, Ls0/P;->d(Ls0/P;Ls0/Q;II)V

    :goto_12
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_7
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    iget-object v0, p0, LS/h;->f:Ljava/lang/Object;

    check-cast v0, Lr/k;

    iget-boolean v1, v0, Lr/k;->s:Z

    if-eqz v1, :cond_22

    const/high16 v1, 0x3f800000    # 1.0f

    goto :goto_13

    :cond_22
    const/high16 v1, -0x40800000    # -1.0f

    :goto_13
    mul-float v2, v1, p1

    iget-object v0, v0, Lr/k;->r:Lr/w0;

    invoke-virtual {v0, v2}, Lr/w0;->g(F)J

    move-result-wide v2

    invoke-virtual {v0, v2, v3}, Lr/w0;->d(J)J

    move-result-wide v2

    iget-object v4, p0, LS/h;->h:Ljava/lang/Object;

    check-cast v4, Lr/t0;

    iget-object v4, v4, Lr/t0;->a:Lr/w0;

    iget-object v5, v4, Lr/w0;->h:Lr/X;

    const/4 v6, 0x1

    invoke-static {v4, v5, v2, v3, v6}, Lr/w0;->a(Lr/w0;Lr/X;JI)J

    move-result-wide v2

    invoke-virtual {v0, v2, v3}, Lr/w0;->d(J)J

    move-result-wide v2

    invoke-virtual {v0, v2, v3}, Lr/w0;->f(J)F

    move-result v0

    mul-float/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v1

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result v2

    cmpg-float v1, v1, v2

    if-gez v1, :cond_23

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Scroll animation cancelled because scroll was not consumed ("

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v0, " < "

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const/16 p1, 0x29

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LS/h;->g:Ljava/lang/Object;

    check-cast v0, LQ2/X;

    new-instance v1, Ljava/util/concurrent/CancellationException;

    invoke-direct {v1, p1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    const/4 p1, 0x0

    invoke-virtual {v1, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    invoke-interface {v0, v1}, LQ2/X;->b(Ljava/util/concurrent/CancellationException;)V

    :cond_23
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_8
    check-cast p1, Lc0/M;

    const/high16 v0, 0x3f800000    # 1.0f

    iget-object v1, p0, LS/h;->f:Ljava/lang/Object;

    check-cast v1, Lo/a0;

    if-eqz v1, :cond_24

    invoke-virtual {v1}, Lo/a0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    goto :goto_14

    :cond_24
    move v1, v0

    :goto_14
    invoke-virtual {p1, v1}, Lc0/M;->c(F)V

    iget-object v1, p0, LS/h;->g:Ljava/lang/Object;

    check-cast v1, Lo/a0;

    if-eqz v1, :cond_25

    invoke-virtual {v1}, Lo/a0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    goto :goto_15

    :cond_25
    move v2, v0

    :goto_15
    invoke-virtual {p1, v2}, Lc0/M;->j(F)V

    if-eqz v1, :cond_26

    invoke-virtual {v1}, Lo/a0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    :cond_26
    invoke-virtual {p1, v0}, Lc0/M;->k(F)V

    iget-object v0, p0, LS/h;->h:Ljava/lang/Object;

    check-cast v0, Lo/a0;

    if-eqz v0, :cond_27

    invoke-virtual {v0}, Lo/a0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc0/U;

    iget-wide v0, v0, Lc0/U;->a:J

    goto :goto_16

    :cond_27
    sget-wide v0, Lc0/U;->b:J

    :goto_16
    invoke-virtual {p1, v0, v1}, Lc0/M;->z(J)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_9
    check-cast p1, LJ/J;

    iget-object p1, p0, LS/h;->f:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, Lc/z;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p1, "owner"

    iget-object v0, p0, LS/h;->g:Ljava/lang/Object;

    check-cast v0, Landroidx/lifecycle/t;

    invoke-static {p1, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string p1, "onBackPressedCallback"

    iget-object v1, p0, LS/h;->h:Ljava/lang/Object;

    move-object v8, v1

    check-cast v8, Ld/e;

    invoke-static {p1, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v0}, Landroidx/lifecycle/t;->a()Landroidx/lifecycle/N;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/lifecycle/N;->f()Landroidx/lifecycle/o;

    move-result-object v0

    sget-object v1, Landroidx/lifecycle/o;->d:Landroidx/lifecycle/o;

    if-ne v0, v1, :cond_28

    goto :goto_17

    :cond_28
    new-instance v0, Lc/x;

    invoke-direct {v0, v2, p1, v8}, Lc/x;-><init>(Lc/z;Landroidx/lifecycle/N;Ld/e;)V

    iget-object p1, v8, Ld/e;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1, v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lc/z;->d()V

    new-instance p1, La0/e;

    const-class v3, Lc/z;

    const-string v4, "updateEnabledCallbacks"

    const/4 v1, 0x0

    const-string v5, "updateEnabledCallbacks()V"

    const/4 v6, 0x0

    const/4 v7, 0x2

    move-object v0, p1

    invoke-direct/range {v0 .. v7}, La0/e;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    iput-object p1, v8, Ld/e;->c:LE2/j;

    :goto_17
    new-instance p1, LS0/b;

    const/4 v0, 0x3

    invoke-direct {p1, v0, v8}, LS0/b;-><init>(ILjava/lang/Object;)V

    return-object p1

    :pswitch_a
    check-cast p1, La0/t;

    iget-object v0, p0, LS/h;->f:Ljava/lang/Object;

    check-cast v0, La0/t;

    invoke-static {p1, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_29

    const/4 p1, 0x0

    goto :goto_18

    :cond_29
    iget-object v0, p0, LS/h;->g:Ljava/lang/Object;

    check-cast v0, Landroidx/compose/ui/focus/b;

    iget-object v0, v0, Landroidx/compose/ui/focus/b;->f:La0/t;

    invoke-static {p1, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2a

    iget-object v0, p0, LS/h;->h:Ljava/lang/Object;

    check-cast v0, LE2/m;

    invoke-interface {v0, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    :goto_18
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :cond_2a
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Focus search landed at the root."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_b
    check-cast p1, Lu0/p0;

    move-object v0, p1

    check-cast v0, LY/e;

    iget-object v1, p0, LS/h;->g:Ljava/lang/Object;

    check-cast v1, LY/e;

    invoke-static {v1}, Lu0/f;->w(Lu0/m;)Lu0/f0;

    move-result-object v1

    check-cast v1, Lv0/t;

    invoke-virtual {v1}, Lv0/t;->getDragAndDropManager()LY/a;

    move-result-object v1

    check-cast v1, Lv0/k0;

    iget-object v1, v1, Lv0/k0;->b:Ll/f;

    invoke-virtual {v1, v0}, Ll/f;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2b

    iget-object v1, p0, LS/h;->h:Ljava/lang/Object;

    check-cast v1, LA/G;

    iget-object v1, v1, LA/G;->e:Ljava/lang/Object;

    check-cast v1, Landroid/view/DragEvent;

    invoke-virtual {v1}, Landroid/view/DragEvent;->getX()F

    move-result v2

    invoke-virtual {v1}, Landroid/view/DragEvent;->getY()F

    move-result v1

    invoke-static {v2, v1}, La/a;->P(FF)J

    move-result-wide v1

    invoke-static {v0, v1, v2}, Lp3/d;->p(LY/e;J)Z

    move-result v0

    if-eqz v0, :cond_2b

    iget-object v0, p0, LS/h;->f:Ljava/lang/Object;

    check-cast v0, LE2/w;

    iput-object p1, v0, LE2/w;->d:Ljava/lang/Object;

    sget-object p1, Lu0/o0;->f:Lu0/o0;

    goto :goto_19

    :cond_2b
    sget-object p1, Lu0/o0;->d:Lu0/o0;

    :goto_19
    return-object p1

    :pswitch_c
    check-cast p1, LJ/J;

    iget-object p1, p0, LS/h;->f:Ljava/lang/Object;

    check-cast p1, LS/i;

    iget-object v0, p1, LS/i;->b:Ljava/util/LinkedHashMap;

    iget-object v1, p0, LS/h;->g:Ljava/lang/Object;

    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2c

    iget-object v0, p1, LS/i;->a:Ljava/util/Map;

    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p1, LS/i;->b:Ljava/util/LinkedHashMap;

    iget-object v2, p0, LS/h;->h:Ljava/lang/Object;

    check-cast v2, LS/f;

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, LS/g;

    const/4 v3, 0x0

    invoke-direct {v0, v2, p1, v1, v3}, LS/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    return-object v0

    :cond_2c
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Key "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " was used multiple times "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
