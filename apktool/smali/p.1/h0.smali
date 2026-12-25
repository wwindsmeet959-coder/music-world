.class public final Lp/h0;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/p;
.implements Lu0/o;
.implements Lu0/m0;
.implements Lu0/b0;


# instance fields
.field public A:Landroid/view/View;

.field public B:LP0/b;

.field public C:Lp/r0;

.field public final D:LJ/j0;

.field public E:LJ/G;

.field public F:J

.field public G:LP0/j;

.field public H:LS2/e;

.field public q:LC/d0;

.field public r:LD2/c;

.field public s:LD2/c;

.field public t:F

.field public u:Z

.field public v:J

.field public w:F

.field public x:F

.field public y:Z

.field public z:Lp/s0;


# direct methods
.method public constructor <init>(LC/d0;LD2/c;LD2/c;FZJFFZLp/s0;)V
    .locals 0

    invoke-direct {p0}, LV/p;-><init>()V

    iput-object p1, p0, Lp/h0;->q:LC/d0;

    iput-object p2, p0, Lp/h0;->r:LD2/c;

    iput-object p3, p0, Lp/h0;->s:LD2/c;

    iput p4, p0, Lp/h0;->t:F

    iput-boolean p5, p0, Lp/h0;->u:Z

    iput-wide p6, p0, Lp/h0;->v:J

    iput p8, p0, Lp/h0;->w:F

    iput p9, p0, Lp/h0;->x:F

    iput-boolean p10, p0, Lp/h0;->y:Z

    iput-object p11, p0, Lp/h0;->z:Lp/s0;

    sget-object p1, LJ/W;->f:LJ/W;

    const/4 p2, 0x0

    invoke-static {p2, p1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, Lp/h0;->D:LJ/j0;

    const-wide p1, 0x7fc000007fc00000L    # 2.247117487993712E307

    iput-wide p1, p0, Lp/h0;->F:J

    return-void
.end method


# virtual methods
.method public final A0()V
    .locals 4

    invoke-virtual {p0}, Lp/h0;->M()V

    const/4 v0, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x7

    invoke-static {v0, v2, v1}, LS2/l;->a(IILS2/a;)LS2/e;

    move-result-object v0

    iput-object v0, p0, Lp/h0;->H:LS2/e;

    invoke-virtual {p0}, LV/p;->w0()LQ2/w;

    move-result-object v0

    new-instance v2, Lp/g0;

    invoke-direct {v2, p0, v1}, Lp/g0;-><init>(Lp/h0;Lu2/d;)V

    const/4 v3, 0x3

    invoke-static {v0, v1, v1, v2, v3}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    return-void
.end method

.method public final B(LB0/i;)V
    .locals 3

    sget-object v0, Lp/i0;->a:LB0/t;

    new-instance v1, Lp/f0;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, Lp/f0;-><init>(Lp/h0;I)V

    invoke-virtual {p1, v0, v1}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    return-void
.end method

.method public final B0()V
    .locals 1

    iget-object v0, p0, Lp/h0;->C:Lp/r0;

    if-eqz v0, :cond_0

    check-cast v0, Lp/t0;

    invoke-virtual {v0}, Lp/t0;->b()V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lp/h0;->C:Lp/r0;

    return-void
.end method

.method public final I0()J
    .locals 2

    iget-object v0, p0, Lp/h0;->E:LJ/G;

    if-nez v0, :cond_0

    new-instance v0, Lp/f0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lp/f0;-><init>(Lp/h0;I)V

    invoke-static {v0}, LJ/d;->F(LD2/a;)LJ/G;

    move-result-object v0

    iput-object v0, p0, Lp/h0;->E:LJ/G;

    :cond_0
    iget-object v0, p0, Lp/h0;->E:LJ/G;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LJ/G;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb0/c;

    iget-wide v0, v0, Lb0/c;->a:J

    goto :goto_0

    :cond_1
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    :goto_0
    return-wide v0
.end method

.method public final J0()V
    .locals 11

    iget-object v0, p0, Lp/h0;->C:Lp/r0;

    if-eqz v0, :cond_0

    check-cast v0, Lp/t0;

    invoke-virtual {v0}, Lp/t0;->b()V

    :cond_0
    iget-object v0, p0, Lp/h0;->A:Landroid/view/View;

    if-nez v0, :cond_1

    invoke-static {p0}, Lu0/f;->x(Lu0/m;)Landroid/view/View;

    move-result-object v0

    :cond_1
    move-object v2, v0

    iput-object v2, p0, Lp/h0;->A:Landroid/view/View;

    iget-object v0, p0, Lp/h0;->B:LP0/b;

    if-nez v0, :cond_2

    invoke-static {p0}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object v0

    iget-object v0, v0, Lu0/D;->t:LP0/b;

    :cond_2
    move-object v9, v0

    iput-object v9, p0, Lp/h0;->B:LP0/b;

    iget-object v1, p0, Lp/h0;->z:Lp/s0;

    iget-boolean v3, p0, Lp/h0;->u:Z

    iget-wide v4, p0, Lp/h0;->v:J

    iget v6, p0, Lp/h0;->w:F

    iget v7, p0, Lp/h0;->x:F

    iget-boolean v8, p0, Lp/h0;->y:Z

    iget v10, p0, Lp/h0;->t:F

    invoke-interface/range {v1 .. v10}, Lp/s0;->b(Landroid/view/View;ZJFFZLP0/b;F)Lp/r0;

    move-result-object v0

    iput-object v0, p0, Lp/h0;->C:Lp/r0;

    invoke-virtual {p0}, Lp/h0;->L0()V

    return-void
.end method

.method public final K0()V
    .locals 12

    iget-object v0, p0, Lp/h0;->B:LP0/b;

    if-nez v0, :cond_0

    invoke-static {p0}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object v0

    iget-object v0, v0, Lu0/D;->t:LP0/b;

    iput-object v0, p0, Lp/h0;->B:LP0/b;

    :cond_0
    iget-object v1, p0, Lp/h0;->q:LC/d0;

    invoke-virtual {v1, v0}, LC/d0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb0/c;

    iget-wide v1, v1, Lb0/c;->a:J

    invoke-static {v1, v2}, La/a;->t0(J)Z

    move-result v3

    const-wide v4, 0x7fc000007fc00000L    # 2.247117487993712E307

    if-eqz v3, :cond_5

    invoke-virtual {p0}, Lp/h0;->I0()J

    move-result-wide v6

    invoke-static {v6, v7}, La/a;->t0(J)Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-virtual {p0}, Lp/h0;->I0()J

    move-result-wide v6

    invoke-static {v6, v7, v1, v2}, Lb0/c;->h(JJ)J

    move-result-wide v1

    iput-wide v1, p0, Lp/h0;->F:J

    iget-object v1, p0, Lp/h0;->r:LD2/c;

    if-eqz v1, :cond_2

    invoke-interface {v1, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb0/c;

    iget-wide v0, v0, Lb0/c;->a:J

    new-instance v2, Lb0/c;

    invoke-direct {v2, v0, v1}, Lb0/c;-><init>(J)V

    invoke-static {v0, v1}, La/a;->t0(J)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :goto_0
    if-eqz v2, :cond_2

    invoke-virtual {p0}, Lp/h0;->I0()J

    move-result-wide v0

    iget-wide v2, v2, Lb0/c;->a:J

    invoke-static {v0, v1, v2, v3}, Lb0/c;->h(JJ)J

    move-result-wide v4

    :cond_2
    move-wide v9, v4

    iget-object v0, p0, Lp/h0;->C:Lp/r0;

    if-nez v0, :cond_3

    invoke-virtual {p0}, Lp/h0;->J0()V

    :cond_3
    iget-object v6, p0, Lp/h0;->C:Lp/r0;

    if-eqz v6, :cond_4

    iget-wide v7, p0, Lp/h0;->F:J

    iget v11, p0, Lp/h0;->t:F

    invoke-interface/range {v6 .. v11}, Lp/r0;->a(JJF)V

    :cond_4
    invoke-virtual {p0}, Lp/h0;->L0()V

    return-void

    :cond_5
    iput-wide v4, p0, Lp/h0;->F:J

    iget-object v0, p0, Lp/h0;->C:Lp/r0;

    if-eqz v0, :cond_6

    check-cast v0, Lp/t0;

    invoke-virtual {v0}, Lp/t0;->b()V

    :cond_6
    return-void
.end method

.method public final L0()V
    .locals 6

    iget-object v0, p0, Lp/h0;->C:Lp/r0;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, Lp/h0;->B:LP0/b;

    if-nez v1, :cond_1

    return-void

    :cond_1
    check-cast v0, Lp/t0;

    invoke-virtual {v0}, Lp/t0;->c()J

    move-result-wide v2

    iget-object v4, p0, Lp/h0;->G:LP0/j;

    if-nez v4, :cond_2

    goto :goto_0

    :cond_2
    iget-wide v4, v4, LP0/j;->a:J

    cmp-long v2, v2, v4

    if-eqz v2, :cond_4

    :goto_0
    iget-object v2, p0, Lp/h0;->s:LD2/c;

    if-eqz v2, :cond_3

    invoke-virtual {v0}, Lp/t0;->c()J

    move-result-wide v3

    invoke-static {v3, v4}, Lp3/d;->R(J)J

    move-result-wide v3

    invoke-interface {v1, v3, v4}, LP0/b;->D(J)J

    move-result-wide v3

    new-instance v1, LP0/g;

    invoke-direct {v1, v3, v4}, LP0/g;-><init>(J)V

    invoke-interface {v2, v1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    invoke-virtual {v0}, Lp/t0;->c()J

    move-result-wide v0

    new-instance v2, LP0/j;

    invoke-direct {v2, v0, v1}, LP0/j;-><init>(J)V

    iput-object v2, p0, Lp/h0;->G:LP0/j;

    :cond_4
    return-void
.end method

.method public final M()V
    .locals 2

    new-instance v0, Lp/f0;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, Lp/f0;-><init>(Lp/h0;I)V

    invoke-static {p0, v0}, Lu0/f;->s(LV/p;LD2/a;)V

    return-void
.end method

.method public final d(Lu0/F;)V
    .locals 1

    invoke-virtual {p1}, Lu0/F;->c()V

    iget-object p1, p0, Lp/h0;->H:LS2/e;

    if-eqz p1, :cond_0

    sget-object v0, Lq2/y;->a:Lq2/y;

    invoke-interface {p1, v0}, LS2/t;->l(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method public final h(Lu0/Z;)V
    .locals 1

    iget-object v0, p0, Lp/h0;->D:LJ/j0;

    invoke-virtual {v0, p1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    return-void
.end method
