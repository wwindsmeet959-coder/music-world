.class public abstract Lt/n;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/HashMap;

.field public static final b:Ljava/util/HashMap;

.field public static final c:Lt/m;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/4 v0, 0x1

    invoke-static {v0}, Lt/n;->c(Z)Ljava/util/HashMap;

    move-result-object v0

    sput-object v0, Lt/n;->a:Ljava/util/HashMap;

    const/4 v0, 0x0

    invoke-static {v0}, Lt/n;->c(Z)Ljava/util/HashMap;

    move-result-object v0

    sput-object v0, Lt/n;->b:Ljava/util/HashMap;

    sget-object v0, Lt/m;->b:Lt/m;

    sput-object v0, Lt/n;->c:Lt/m;

    return-void
.end method

.method public static final a(LV/q;LJ/p;I)V
    .locals 5

    const v0, -0xc96ce69

    invoke-virtual {p1, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p2, 0x6

    const/4 v1, 0x2

    if-nez v0, :cond_1

    invoke-virtual {p1, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    or-int/2addr v0, p2

    goto :goto_1

    :cond_1
    move v0, p2

    :goto_1
    and-int/lit8 v0, v0, 0x3

    if-ne v0, v1, :cond_3

    invoke-virtual {p1}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {p1}, LJ/p;->Q()V

    goto :goto_4

    :cond_3
    :goto_2
    iget v0, p1, LJ/p;->P:I

    invoke-static {p1, p0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual {p1}, LJ/p;->n()LJ/n0;

    move-result-object v2

    sget-object v3, Lu0/k;->c:Lu0/j;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, Lu0/j;->b:Lu0/i;

    invoke-virtual {p1}, LJ/p;->Z()V

    iget-boolean v4, p1, LJ/p;->O:Z

    if-eqz v4, :cond_4

    invoke-virtual {p1, v3}, LJ/p;->m(LD2/a;)V

    goto :goto_3

    :cond_4
    invoke-virtual {p1}, LJ/p;->i0()V

    :goto_3
    sget-object v3, Lu0/j;->f:Lu0/h;

    sget-object v4, Lt/n;->c:Lt/m;

    invoke-static {v3, p1, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->e:Lu0/h;

    invoke-static {v3, p1, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->d:Lu0/h;

    invoke-static {v2, p1, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->g:Lu0/h;

    iget-boolean v2, p1, LJ/p;->O:Z

    if-nez v2, :cond_5

    invoke-virtual {p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_6

    :cond_5
    invoke-static {v0, p1, v0, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_6
    const/4 v0, 0x1

    invoke-virtual {p1, v0}, LJ/p;->q(Z)V

    :goto_4
    invoke-virtual {p1}, LJ/p;->u()LJ/s0;

    move-result-object p1

    if-eqz p1, :cond_7

    new-instance v0, LS0/q;

    const/4 v1, 0x2

    invoke-direct {v0, p0, p2, v1}, LS0/q;-><init>(Ljava/lang/Object;II)V

    iput-object v0, p1, LJ/s0;->d:LD2/e;

    :cond_7
    return-void
.end method

.method public static final b(Ls0/P;Ls0/Q;Ls0/G;LP0/k;IILV/d;)V
    .locals 6

    invoke-interface {p2}, Ls0/G;->j()Ljava/lang/Object;

    move-result-object p2

    instance-of v0, p2, Lt/k;

    if-eqz v0, :cond_0

    check-cast p2, Lt/k;

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    if-eqz p2, :cond_2

    iget-object p2, p2, Lt/k;->q:LV/i;

    if-nez p2, :cond_1

    goto :goto_1

    :cond_1
    move-object v0, p2

    goto :goto_2

    :cond_2
    :goto_1
    move-object v0, p6

    :goto_2
    iget p2, p1, Ls0/Q;->d:I

    iget p6, p1, Ls0/Q;->e:I

    invoke-static {p2, p6}, Lp3/d;->f(II)J

    move-result-wide v1

    invoke-static {p4, p5}, Lp3/d;->f(II)J

    move-result-wide v3

    move-object v5, p3

    invoke-interface/range {v0 .. v5}, LV/d;->a(JJLP0/k;)J

    move-result-wide p2

    invoke-static {p0, p1, p2, p3}, Ls0/P;->e(Ls0/P;Ls0/Q;J)V

    return-void
.end method

.method public static final c(Z)Ljava/util/HashMap;
    .locals 2

    new-instance v0, Ljava/util/HashMap;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    sget-object v1, LV/b;->d:LV/i;

    invoke-static {v0, p0, v1}, Lt/n;->d(Ljava/util/HashMap;ZLV/i;)V

    sget-object v1, LV/b;->e:LV/i;

    invoke-static {v0, p0, v1}, Lt/n;->d(Ljava/util/HashMap;ZLV/i;)V

    sget-object v1, LV/b;->f:LV/i;

    invoke-static {v0, p0, v1}, Lt/n;->d(Ljava/util/HashMap;ZLV/i;)V

    sget-object v1, LV/b;->g:LV/i;

    invoke-static {v0, p0, v1}, Lt/n;->d(Ljava/util/HashMap;ZLV/i;)V

    sget-object v1, LV/b;->h:LV/i;

    invoke-static {v0, p0, v1}, Lt/n;->d(Ljava/util/HashMap;ZLV/i;)V

    sget-object v1, LV/b;->i:LV/i;

    invoke-static {v0, p0, v1}, Lt/n;->d(Ljava/util/HashMap;ZLV/i;)V

    sget-object v1, LV/b;->j:LV/i;

    invoke-static {v0, p0, v1}, Lt/n;->d(Ljava/util/HashMap;ZLV/i;)V

    sget-object v1, LV/b;->k:LV/i;

    invoke-static {v0, p0, v1}, Lt/n;->d(Ljava/util/HashMap;ZLV/i;)V

    sget-object v1, LV/b;->l:LV/i;

    invoke-static {v0, p0, v1}, Lt/n;->d(Ljava/util/HashMap;ZLV/i;)V

    return-object v0
.end method

.method public static final d(Ljava/util/HashMap;ZLV/i;)V
    .locals 1

    new-instance v0, Lt/q;

    invoke-direct {v0, p2, p1}, Lt/q;-><init>(LV/d;Z)V

    invoke-virtual {p0, p2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public static final e(LV/d;Z)Ls0/H;
    .locals 1

    if-eqz p1, :cond_0

    sget-object v0, Lt/n;->a:Ljava/util/HashMap;

    goto :goto_0

    :cond_0
    sget-object v0, Lt/n;->b:Ljava/util/HashMap;

    :goto_0
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls0/H;

    if-nez v0, :cond_1

    new-instance v0, Lt/q;

    invoke-direct {v0, p0, p1}, Lt/q;-><init>(LV/d;Z)V

    :cond_1
    return-object v0
.end method
