.class public final Lu0/J;
.super Ls0/Q;
.source "SourceFile"

# interfaces
.implements Ls0/G;
.implements Lu0/a;
.implements Lu0/T;


# instance fields
.field public A:F

.field public B:Z

.field public C:LD2/c;

.field public D:J

.field public E:F

.field public final F:LC/c0;

.field public G:Z

.field public final synthetic H:Lu0/K;

.field public i:Z

.field public j:I

.field public k:I

.field public l:Z

.field public m:Z

.field public n:I

.field public o:J

.field public p:LD2/c;

.field public q:F

.field public r:Z

.field public s:Ljava/lang/Object;

.field public t:Z

.field public u:Z

.field public final v:Lu0/E;

.field public final w:LL/d;

.field public x:Z

.field public y:Z

.field public final z:Lp/K;


# direct methods
.method public constructor <init>(Lu0/K;)V
    .locals 5

    iput-object p1, p0, Lu0/J;->H:Lu0/K;

    invoke-direct {p0}, Ls0/Q;-><init>()V

    const v0, 0x7fffffff

    iput v0, p0, Lu0/J;->j:I

    iput v0, p0, Lu0/J;->k:I

    const/4 v0, 0x3

    iput v0, p0, Lu0/J;->n:I

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lu0/J;->o:J

    const/4 v2, 0x1

    iput-boolean v2, p0, Lu0/J;->r:Z

    new-instance v3, Lu0/E;

    const/4 v4, 0x0

    invoke-direct {v3, p0, v4}, Lu0/E;-><init>(Lu0/a;I)V

    iput-object v3, p0, Lu0/J;->v:Lu0/E;

    new-instance v3, LL/d;

    const/16 v4, 0x10

    new-array v4, v4, [Lu0/J;

    invoke-direct {v3, v4}, LL/d;-><init>([Ljava/lang/Object;)V

    iput-object v3, p0, Lu0/J;->w:LL/d;

    iput-boolean v2, p0, Lu0/J;->x:Z

    new-instance v2, Lp/K;

    const/4 v3, 0x5

    invoke-direct {v2, v3, p0}, Lp/K;-><init>(ILjava/lang/Object;)V

    iput-object v2, p0, Lu0/J;->z:Lp/K;

    iput-wide v0, p0, Lu0/J;->D:J

    new-instance v0, LC/c0;

    const/16 v1, 0x8

    invoke-direct {v0, p1, p0, v1}, LC/c0;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    iput-object v0, p0, Lu0/J;->F:LC/c0;

    return-void
.end method


# virtual methods
.method public final A0()V
    .locals 7

    iget-object v0, p0, Lu0/J;->H:Lu0/K;

    iget v1, v0, Lu0/K;->n:I

    if-lez v1, :cond_3

    iget-object v0, v0, Lu0/K;->a:Lu0/D;

    invoke-virtual {v0}, Lu0/D;->v()LL/d;

    move-result-object v0

    iget v1, v0, LL/d;->f:I

    if-lez v1, :cond_3

    iget-object v0, v0, LL/d;->d:[Ljava/lang/Object;

    const/4 v2, 0x0

    move v3, v2

    :cond_0
    aget-object v4, v0, v3

    check-cast v4, Lu0/D;

    iget-object v5, v4, Lu0/D;->z:Lu0/K;

    iget-boolean v6, v5, Lu0/K;->l:Z

    if-nez v6, :cond_1

    iget-boolean v6, v5, Lu0/K;->m:Z

    if-eqz v6, :cond_2

    :cond_1
    iget-boolean v6, v5, Lu0/K;->e:Z

    if-nez v6, :cond_2

    invoke-virtual {v4, v2}, Lu0/D;->Q(Z)V

    :cond_2
    iget-object v4, v5, Lu0/K;->r:Lu0/J;

    invoke-virtual {v4}, Lu0/J;->A0()V

    add-int/lit8 v3, v3, 0x1

    if-lt v3, v1, :cond_0

    :cond_3
    return-void
.end method

.method public final B()Lu0/a;
    .locals 1

    iget-object v0, p0, Lu0/J;->H:Lu0/K;

    iget-object v0, v0, Lu0/K;->a:Lu0/D;

    invoke-virtual {v0}, Lu0/D;->s()Lu0/D;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, v0, Lu0/D;->z:Lu0/K;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lu0/K;->r:Lu0/J;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public final B0()V
    .locals 4

    iget-object v0, p0, Lu0/J;->H:Lu0/K;

    iget-object v1, v0, Lu0/K;->a:Lu0/D;

    const/4 v2, 0x7

    const/4 v3, 0x0

    invoke-static {v1, v3, v2}, Lu0/D;->R(Lu0/D;ZI)V

    iget-object v0, v0, Lu0/K;->a:Lu0/D;

    invoke-virtual {v0}, Lu0/D;->s()Lu0/D;

    move-result-object v1

    if-eqz v1, :cond_2

    iget v2, v0, Lu0/D;->H:I

    const/4 v3, 0x3

    if-ne v2, v3, :cond_2

    iget-object v2, v1, Lu0/D;->z:Lu0/K;

    iget v2, v2, Lu0/K;->c:I

    invoke-static {v2}, Lo/j;->b(I)I

    move-result v2

    if-eqz v2, :cond_0

    const/4 v3, 0x2

    if-eq v2, v3, :cond_1

    iget v3, v1, Lu0/D;->H:I

    goto :goto_0

    :cond_0
    const/4 v3, 0x1

    :cond_1
    :goto_0
    iput v3, v0, Lu0/D;->H:I

    :cond_2
    return-void
.end method

.method public final C0()V
    .locals 6

    const/4 v0, 0x1

    iput-boolean v0, p0, Lu0/J;->B:Z

    iget-object v1, p0, Lu0/J;->H:Lu0/K;

    iget-object v2, v1, Lu0/K;->a:Lu0/D;

    invoke-virtual {v2}, Lu0/D;->s()Lu0/D;

    move-result-object v2

    invoke-virtual {p0}, Lu0/J;->v()Lu0/t;

    move-result-object v3

    iget v3, v3, Lu0/Z;->A:F

    iget-object v1, v1, Lu0/K;->a:Lu0/D;

    iget-object v1, v1, Lu0/D;->y:LJ/t;

    iget-object v4, v1, LJ/t;->d:Ljava/lang/Object;

    check-cast v4, Lu0/Z;

    :goto_0
    iget-object v5, v1, LJ/t;->c:Ljava/lang/Object;

    check-cast v5, Lu0/t;

    if-eq v4, v5, :cond_0

    const-string v5, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator"

    invoke-static {v5, v4}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v4, Lu0/y;

    iget v5, v4, Lu0/Z;->A:F

    add-float/2addr v3, v5

    iget-object v4, v4, Lu0/Z;->p:Lu0/Z;

    goto :goto_0

    :cond_0
    iget v1, p0, Lu0/J;->A:F

    cmpg-float v1, v3, v1

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    iput v3, p0, Lu0/J;->A:F

    if-eqz v2, :cond_2

    invoke-virtual {v2}, Lu0/D;->K()V

    :cond_2
    if-eqz v2, :cond_3

    invoke-virtual {v2}, Lu0/D;->y()V

    :cond_3
    :goto_1
    iget-boolean v1, p0, Lu0/J;->t:Z

    const/4 v3, 0x0

    if-nez v1, :cond_5

    if-eqz v2, :cond_4

    invoke-virtual {v2}, Lu0/D;->y()V

    :cond_4
    invoke-virtual {p0}, Lu0/J;->y0()V

    iget-boolean v1, p0, Lu0/J;->i:Z

    if-eqz v1, :cond_5

    if-eqz v2, :cond_5

    invoke-virtual {v2, v3}, Lu0/D;->Q(Z)V

    :cond_5
    if-eqz v2, :cond_7

    iget-boolean v1, p0, Lu0/J;->i:Z

    if-nez v1, :cond_8

    iget-object v1, v2, Lu0/D;->z:Lu0/K;

    iget v2, v1, Lu0/K;->c:I

    const/4 v3, 0x3

    if-ne v2, v3, :cond_8

    iget v2, p0, Lu0/J;->k:I

    const v3, 0x7fffffff

    if-ne v2, v3, :cond_6

    iget v2, v1, Lu0/K;->k:I

    iput v2, p0, Lu0/J;->k:I

    add-int/2addr v2, v0

    iput v2, v1, Lu0/K;->k:I

    goto :goto_2

    :cond_6
    const-string v0, "Place was called on a node which was placed already"

    invoke-static {v0}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0

    :cond_7
    iput v3, p0, Lu0/J;->k:I

    :cond_8
    :goto_2
    invoke-virtual {p0}, Lu0/J;->H()V

    return-void
.end method

.method public final D0(JFLD2/c;)V
    .locals 4

    iget-object v0, p0, Lu0/J;->H:Lu0/K;

    iget-object v1, v0, Lu0/K;->a:Lu0/D;

    iget-boolean v2, v1, Lu0/D;->G:Z

    if-nez v2, :cond_1

    const/4 v2, 0x3

    iput v2, v0, Lu0/K;->c:I

    iput-wide p1, p0, Lu0/J;->o:J

    iput p3, p0, Lu0/J;->q:F

    iput-object p4, p0, Lu0/J;->p:LD2/c;

    const/4 v2, 0x1

    iput-boolean v2, p0, Lu0/J;->m:Z

    const/4 v2, 0x0

    iput-boolean v2, p0, Lu0/J;->B:Z

    invoke-static {v1}, Lu0/G;->a(Lu0/D;)Lu0/f0;

    move-result-object v1

    iget-boolean v3, v0, Lu0/K;->e:Z

    if-nez v3, :cond_0

    iget-boolean v3, p0, Lu0/J;->t:Z

    if-eqz v3, :cond_0

    invoke-virtual {v0}, Lu0/K;->a()Lu0/Z;

    move-result-object v1

    iget-wide v2, v1, Ls0/Q;->h:J

    invoke-static {p1, p2, v2, v3}, LP0/h;->c(JJ)J

    move-result-wide p1

    invoke-virtual {v1, p1, p2, p3, p4}, Lu0/Z;->i1(JFLD2/c;)V

    invoke-virtual {p0}, Lu0/J;->C0()V

    goto :goto_0

    :cond_0
    iget-object v3, p0, Lu0/J;->v:Lu0/E;

    iput-boolean v2, v3, Lu0/E;->e:Z

    invoke-virtual {v0, v2}, Lu0/K;->d(Z)V

    iput-object p4, p0, Lu0/J;->C:LD2/c;

    iput-wide p1, p0, Lu0/J;->D:J

    iput p3, p0, Lu0/J;->E:F

    check-cast v1, Lv0/t;

    invoke-virtual {v1}, Lv0/t;->getSnapshotObserver()Lu0/h0;

    move-result-object p1

    iget-object p2, p1, Lu0/h0;->f:Lu0/e;

    iget-object p3, v0, Lu0/K;->a:Lu0/D;

    iget-object p4, p0, Lu0/J;->F:LC/c0;

    invoke-virtual {p1, p3, p2, p4}, Lu0/h0;->a(Lu0/g0;LD2/c;LD2/a;)V

    :goto_0
    const/4 p1, 0x5

    iput p1, v0, Lu0/K;->c:I

    return-void

    :cond_1
    const-string p1, "place is called on a deactivated node"

    invoke-static {p1}, Ld1/r;->q(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final E0(J)Z
    .locals 9

    iget-object v0, p0, Lu0/J;->H:Lu0/K;

    iget-object v1, v0, Lu0/K;->a:Lu0/D;

    iget-boolean v2, v1, Lu0/D;->G:Z

    const/4 v3, 0x0

    if-nez v2, :cond_a

    invoke-static {v1}, Lu0/G;->a(Lu0/D;)Lu0/f0;

    move-result-object v1

    iget-object v2, v0, Lu0/K;->a:Lu0/D;

    invoke-virtual {v2}, Lu0/D;->s()Lu0/D;

    move-result-object v4

    iget-boolean v5, v2, Lu0/D;->x:Z

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-nez v5, :cond_1

    if-eqz v4, :cond_0

    iget-boolean v4, v4, Lu0/D;->x:Z

    if-eqz v4, :cond_0

    goto :goto_0

    :cond_0
    move v4, v7

    goto :goto_1

    :cond_1
    :goto_0
    move v4, v6

    :goto_1
    iput-boolean v4, v2, Lu0/D;->x:Z

    iget-object v4, v2, Lu0/D;->z:Lu0/K;

    iget-boolean v4, v4, Lu0/K;->d:Z

    if-nez v4, :cond_3

    iget-wide v4, p0, Ls0/Q;->g:J

    invoke-static {v4, v5, p1, p2}, LP0/a;->b(JJ)Z

    move-result v4

    if-nez v4, :cond_2

    goto :goto_2

    :cond_2
    check-cast v1, Lv0/t;

    invoke-virtual {v1, v2, v7}, Lv0/t;->l(Lu0/D;Z)V

    invoke-virtual {v2}, Lu0/D;->T()V

    return v7

    :cond_3
    :goto_2
    iget-object v1, p0, Lu0/J;->v:Lu0/E;

    iput-boolean v7, v1, Lu0/E;->d:Z

    invoke-virtual {v2}, Lu0/D;->v()LL/d;

    move-result-object v1

    iget v4, v1, LL/d;->f:I

    if-lez v4, :cond_5

    iget-object v1, v1, LL/d;->d:[Ljava/lang/Object;

    move v5, v7

    :cond_4
    aget-object v8, v1, v5

    check-cast v8, Lu0/D;

    iget-object v8, v8, Lu0/D;->z:Lu0/K;

    iget-object v8, v8, Lu0/K;->r:Lu0/J;

    iget-object v8, v8, Lu0/J;->v:Lu0/E;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    add-int/lit8 v5, v5, 0x1

    if-lt v5, v4, :cond_4

    :cond_5
    iput-boolean v6, p0, Lu0/J;->l:Z

    invoke-virtual {v0}, Lu0/K;->a()Lu0/Z;

    move-result-object v1

    iget-wide v4, v1, Ls0/Q;->f:J

    invoke-virtual {p0, p1, p2}, Ls0/Q;->w0(J)V

    iget v1, v0, Lu0/K;->c:I

    const/4 v8, 0x5

    if-ne v1, v8, :cond_9

    iput v6, v0, Lu0/K;->c:I

    iput-boolean v7, v0, Lu0/K;->d:Z

    iput-wide p1, v0, Lu0/K;->t:J

    invoke-static {v2}, Lu0/G;->a(Lu0/D;)Lu0/f0;

    move-result-object p1

    check-cast p1, Lv0/t;

    invoke-virtual {p1}, Lv0/t;->getSnapshotObserver()Lu0/h0;

    move-result-object p1

    iget-object p2, p1, Lu0/h0;->c:Lu0/e;

    iget-object v1, v0, Lu0/K;->u:Lp/K;

    invoke-virtual {p1, v2, p2, v1}, Lu0/h0;->a(Lu0/g0;LD2/c;LD2/a;)V

    iget p1, v0, Lu0/K;->c:I

    if-ne p1, v6, :cond_6

    iput-boolean v6, v0, Lu0/K;->e:Z

    iput-boolean v6, v0, Lu0/K;->f:Z

    iput v8, v0, Lu0/K;->c:I

    :cond_6
    invoke-virtual {v0}, Lu0/K;->a()Lu0/Z;

    move-result-object p1

    iget-wide p1, p1, Ls0/Q;->f:J

    invoke-static {p1, p2, v4, v5}, LP0/j;->a(JJ)Z

    move-result p1

    if-eqz p1, :cond_8

    invoke-virtual {v0}, Lu0/K;->a()Lu0/Z;

    move-result-object p1

    iget p1, p1, Ls0/Q;->d:I

    iget p2, p0, Ls0/Q;->d:I

    if-ne p1, p2, :cond_8

    invoke-virtual {v0}, Lu0/K;->a()Lu0/Z;

    move-result-object p1

    iget p1, p1, Ls0/Q;->e:I

    iget p2, p0, Ls0/Q;->e:I

    if-eq p1, p2, :cond_7

    goto :goto_3

    :cond_7
    move v6, v7

    :cond_8
    :goto_3
    invoke-virtual {v0}, Lu0/K;->a()Lu0/Z;

    move-result-object p1

    iget p1, p1, Ls0/Q;->d:I

    invoke-virtual {v0}, Lu0/K;->a()Lu0/Z;

    move-result-object p2

    iget p2, p2, Ls0/Q;->e:I

    invoke-static {p1, p2}, Lp3/d;->f(II)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2}, Ls0/Q;->t0(J)V

    return v6

    :cond_9
    const-string p1, "layout state is not idle before measure starts"

    invoke-static {p1}, Ld1/r;->r(Ljava/lang/String;)V

    throw v3

    :cond_a
    const-string p1, "measure is called on a deactivated node"

    invoke-static {p1}, Ld1/r;->q(Ljava/lang/String;)V

    throw v3
.end method

.method public final H()V
    .locals 13

    const/4 v0, 0x1

    iput-boolean v0, p0, Lu0/J;->y:Z

    iget-object v1, p0, Lu0/J;->v:Lu0/E;

    invoke-virtual {v1}, Lu0/E;->h()V

    iget-object v2, p0, Lu0/J;->H:Lu0/K;

    iget-boolean v3, v2, Lu0/K;->e:Z

    const/4 v4, 0x3

    const/4 v5, 0x0

    iget-object v6, v2, Lu0/K;->a:Lu0/D;

    if-eqz v3, :cond_5

    invoke-virtual {v6}, Lu0/D;->v()LL/d;

    move-result-object v3

    iget v7, v3, LL/d;->f:I

    if-lez v7, :cond_5

    iget-object v3, v3, LL/d;->d:[Ljava/lang/Object;

    move v8, v5

    :cond_0
    aget-object v9, v3, v8

    check-cast v9, Lu0/D;

    iget-object v10, v9, Lu0/D;->z:Lu0/K;

    iget-boolean v11, v10, Lu0/K;->d:Z

    if-eqz v11, :cond_4

    iget-object v10, v10, Lu0/K;->r:Lu0/J;

    iget v11, v10, Lu0/J;->n:I

    if-ne v11, v0, :cond_4

    iget-boolean v11, v10, Lu0/J;->l:Z

    if-eqz v11, :cond_1

    iget-wide v10, v10, Ls0/Q;->g:J

    new-instance v12, LP0/a;

    invoke-direct {v12, v10, v11}, LP0/a;-><init>(J)V

    goto :goto_0

    :cond_1
    const/4 v12, 0x0

    :goto_0
    if-eqz v12, :cond_3

    iget v10, v9, Lu0/D;->H:I

    if-ne v10, v4, :cond_2

    invoke-virtual {v9}, Lu0/D;->f()V

    :cond_2
    iget-object v9, v9, Lu0/D;->z:Lu0/K;

    iget-object v9, v9, Lu0/K;->r:Lu0/J;

    iget-wide v10, v12, LP0/a;->a:J

    invoke-virtual {v9, v10, v11}, Lu0/J;->E0(J)Z

    move-result v9

    goto :goto_1

    :cond_3
    move v9, v5

    :goto_1
    if-eqz v9, :cond_4

    const/4 v9, 0x7

    invoke-static {v6, v5, v9}, Lu0/D;->R(Lu0/D;ZI)V

    :cond_4
    add-int/lit8 v8, v8, 0x1

    if-lt v8, v7, :cond_0

    :cond_5
    iget-boolean v0, v2, Lu0/K;->f:Z

    if-nez v0, :cond_6

    invoke-virtual {p0}, Lu0/J;->v()Lu0/t;

    move-result-object v0

    iget-boolean v0, v0, Lu0/N;->k:Z

    if-nez v0, :cond_8

    iget-boolean v0, v2, Lu0/K;->e:Z

    if-eqz v0, :cond_8

    :cond_6
    iput-boolean v5, v2, Lu0/K;->e:Z

    iget v0, v2, Lu0/K;->c:I

    iput v4, v2, Lu0/K;->c:I

    invoke-virtual {v2, v5}, Lu0/K;->e(Z)V

    invoke-static {v6}, Lu0/G;->a(Lu0/D;)Lu0/f0;

    move-result-object v3

    check-cast v3, Lv0/t;

    invoke-virtual {v3}, Lv0/t;->getSnapshotObserver()Lu0/h0;

    move-result-object v3

    iget-object v4, v3, Lu0/h0;->e:Lu0/e;

    iget-object v7, p0, Lu0/J;->z:Lp/K;

    invoke-virtual {v3, v6, v4, v7}, Lu0/h0;->a(Lu0/g0;LD2/c;LD2/a;)V

    iput v0, v2, Lu0/K;->c:I

    invoke-virtual {p0}, Lu0/J;->v()Lu0/t;

    move-result-object v0

    iget-boolean v0, v0, Lu0/N;->k:Z

    if-eqz v0, :cond_7

    iget-boolean v0, v2, Lu0/K;->l:Z

    if-eqz v0, :cond_7

    invoke-virtual {p0}, Lu0/J;->requestLayout()V

    :cond_7
    iput-boolean v5, v2, Lu0/K;->f:Z

    :cond_8
    iget-boolean v0, v1, Lu0/E;->b:Z

    if-eqz v0, :cond_9

    invoke-virtual {v1}, Lu0/E;->e()Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-virtual {v1}, Lu0/E;->g()V

    :cond_9
    iput-boolean v5, p0, Lu0/J;->y:Z

    return-void
.end method

.method public final K()Z
    .locals 1

    iget-boolean v0, p0, Lu0/J;->t:Z

    return v0
.end method

.method public final X(Z)V
    .locals 2

    iget-object v0, p0, Lu0/J;->H:Lu0/K;

    invoke-virtual {v0}, Lu0/K;->a()Lu0/Z;

    move-result-object v1

    iget-boolean v1, v1, Lu0/N;->i:Z

    if-eq p1, v1, :cond_0

    invoke-virtual {v0}, Lu0/K;->a()Lu0/Z;

    move-result-object p1

    iput-boolean v1, p1, Lu0/N;->i:Z

    const/4 p1, 0x1

    iput-boolean p1, p0, Lu0/J;->G:Z

    :cond_0
    return-void
.end method

.method public final c(J)Ls0/Q;
    .locals 4

    iget-object v0, p0, Lu0/J;->H:Lu0/K;

    iget-object v1, v0, Lu0/K;->a:Lu0/D;

    iget v2, v1, Lu0/D;->H:I

    const/4 v3, 0x3

    if-ne v2, v3, :cond_0

    invoke-virtual {v1}, Lu0/D;->f()V

    :cond_0
    iget-object v1, v0, Lu0/K;->a:Lu0/D;

    invoke-static {v1}, Lu0/f;->r(Lu0/D;)Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v0, v0, Lu0/K;->s:Lu0/I;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    iput v3, v0, Lu0/I;->l:I

    invoke-virtual {v0, p1, p2}, Lu0/I;->c(J)Ls0/Q;

    :cond_1
    invoke-virtual {v1}, Lu0/D;->s()Lu0/D;

    move-result-object v0

    if-eqz v0, :cond_6

    iget v2, p0, Lu0/J;->n:I

    if-eq v2, v3, :cond_3

    iget-boolean v1, v1, Lu0/D;->x:Z

    if-eqz v1, :cond_2

    goto :goto_0

    :cond_2
    const-string p1, "measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()"

    invoke-static {p1}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1

    :cond_3
    :goto_0
    iget-object v0, v0, Lu0/D;->z:Lu0/K;

    iget v1, v0, Lu0/K;->c:I

    invoke-static {v1}, Lo/j;->b(I)I

    move-result v1

    if-eqz v1, :cond_5

    const/4 v2, 0x2

    if-ne v1, v2, :cond_4

    goto :goto_1

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    iget p2, v0, Lu0/K;->c:I

    invoke-static {p2}, Lm0/a;->m(I)Ljava/lang/String;

    move-result-object p2

    const-string v0, "Measurable could be only measured from the parent\'s measure or layout block. Parents state is "

    invoke-virtual {v0, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    const/4 v2, 0x1

    :goto_1
    iput v2, p0, Lu0/J;->n:I

    goto :goto_2

    :cond_6
    iput v3, p0, Lu0/J;->n:I

    :goto_2
    invoke-virtual {p0, p1, p2}, Lu0/J;->E0(J)Z

    return-object p0
.end method

.method public final d(I)I
    .locals 1

    invoke-virtual {p0}, Lu0/J;->B0()V

    iget-object v0, p0, Lu0/J;->H:Lu0/K;

    invoke-virtual {v0}, Lu0/K;->a()Lu0/Z;

    move-result-object v0

    invoke-interface {v0, p1}, Ls0/G;->d(I)I

    move-result p1

    return p1
.end method

.method public final f0(I)I
    .locals 1

    invoke-virtual {p0}, Lu0/J;->B0()V

    iget-object v0, p0, Lu0/J;->H:Lu0/K;

    invoke-virtual {v0}, Lu0/K;->a()Lu0/Z;

    move-result-object v0

    invoke-interface {v0, p1}, Ls0/G;->f0(I)I

    move-result p1

    return p1
.end method

.method public final g0()V
    .locals 3

    iget-object v0, p0, Lu0/J;->H:Lu0/K;

    iget-object v0, v0, Lu0/K;->a:Lu0/D;

    const/4 v1, 0x7

    const/4 v2, 0x0

    invoke-static {v0, v2, v1}, Lu0/D;->R(Lu0/D;ZI)V

    return-void
.end method

.method public final i0(I)I
    .locals 1

    invoke-virtual {p0}, Lu0/J;->B0()V

    iget-object v0, p0, Lu0/J;->H:Lu0/K;

    invoke-virtual {v0}, Lu0/K;->a()Lu0/Z;

    move-result-object v0

    invoke-interface {v0, p1}, Ls0/G;->i0(I)I

    move-result p1

    return p1
.end method

.method public final j()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lu0/J;->s:Ljava/lang/Object;

    return-object v0
.end method

.method public final j0(I)I
    .locals 1

    invoke-virtual {p0}, Lu0/J;->B0()V

    iget-object v0, p0, Lu0/J;->H:Lu0/K;

    invoke-virtual {v0}, Lu0/K;->a()Lu0/Z;

    move-result-object v0

    invoke-interface {v0, p1}, Ls0/G;->j0(I)I

    move-result p1

    return p1
.end method

.method public final l()Lu0/E;
    .locals 1

    iget-object v0, p0, Lu0/J;->v:Lu0/E;

    return-object v0
.end method

.method public final m0()I
    .locals 1

    iget-object v0, p0, Lu0/J;->H:Lu0/K;

    invoke-virtual {v0}, Lu0/K;->a()Lu0/Z;

    move-result-object v0

    invoke-virtual {v0}, Ls0/Q;->m0()I

    move-result v0

    return v0
.end method

.method public final n0()I
    .locals 1

    iget-object v0, p0, Lu0/J;->H:Lu0/K;

    invoke-virtual {v0}, Lu0/K;->a()Lu0/Z;

    move-result-object v0

    invoke-virtual {v0}, Ls0/Q;->n0()I

    move-result v0

    return v0
.end method

.method public final q0(JFLD2/c;)V
    .locals 7

    const/4 v0, 0x1

    iput-boolean v0, p0, Lu0/J;->u:Z

    iget-wide v1, p0, Lu0/J;->o:J

    invoke-static {p1, p2, v1, v2}, LP0/h;->a(JJ)Z

    move-result v1

    const/4 v2, 0x0

    iget-object v3, p0, Lu0/J;->H:Lu0/K;

    if-eqz v1, :cond_0

    iget-boolean v1, p0, Lu0/J;->G:Z

    if-eqz v1, :cond_3

    :cond_0
    iget-boolean v1, v3, Lu0/K;->m:Z

    if-nez v1, :cond_1

    iget-boolean v1, v3, Lu0/K;->l:Z

    if-nez v1, :cond_1

    iget-boolean v1, p0, Lu0/J;->G:Z

    if-eqz v1, :cond_2

    :cond_1
    iput-boolean v0, v3, Lu0/K;->e:Z

    iput-boolean v2, p0, Lu0/J;->G:Z

    :cond_2
    invoke-virtual {p0}, Lu0/J;->A0()V

    :cond_3
    iget-object v0, v3, Lu0/K;->a:Lu0/D;

    invoke-static {v0}, Lu0/f;->r(Lu0/D;)Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-virtual {v3}, Lu0/K;->a()Lu0/Z;

    move-result-object v0

    iget-object v0, v0, Lu0/Z;->q:Lu0/Z;

    iget-object v1, v3, Lu0/K;->a:Lu0/D;

    if-eqz v0, :cond_4

    iget-object v0, v0, Lu0/N;->l:Ls0/E;

    if-nez v0, :cond_5

    :cond_4
    invoke-static {v1}, Lu0/G;->a(Lu0/D;)Lu0/f0;

    move-result-object v0

    check-cast v0, Lv0/t;

    invoke-virtual {v0}, Lv0/t;->getPlacementScope()Ls0/P;

    move-result-object v0

    :cond_5
    iget-object v4, v3, Lu0/K;->s:Lu0/I;

    invoke-static {v4}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v1}, Lu0/D;->s()Lu0/D;

    move-result-object v1

    if-eqz v1, :cond_6

    iget-object v1, v1, Lu0/D;->z:Lu0/K;

    iput v2, v1, Lu0/K;->j:I

    :cond_6
    const v1, 0x7fffffff

    iput v1, v4, Lu0/I;->k:I

    const/16 v1, 0x20

    shr-long v1, p1, v1

    long-to-int v1, v1

    const-wide v5, 0xffffffffL

    and-long/2addr v5, p1

    long-to-int v2, v5

    invoke-static {v0, v4, v1, v2}, Ls0/P;->d(Ls0/P;Ls0/Q;II)V

    :cond_7
    iget-object v0, v3, Lu0/K;->s:Lu0/I;

    if-eqz v0, :cond_9

    iget-boolean v0, v0, Lu0/I;->m:Z

    if-eqz v0, :cond_8

    goto :goto_0

    :cond_8
    const-string p1, "Error: Placement happened before lookahead."

    invoke-static {p1}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1

    :cond_9
    :goto_0
    invoke-virtual {p0, p1, p2, p3, p4}, Lu0/J;->D0(JFLD2/c;)V

    return-void
.end method

.method public final requestLayout()V
    .locals 2

    iget-object v0, p0, Lu0/J;->H:Lu0/K;

    iget-object v0, v0, Lu0/K;->a:Lu0/D;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lu0/D;->Q(Z)V

    return-void
.end method

.method public final v()Lu0/t;
    .locals 1

    iget-object v0, p0, Lu0/J;->H:Lu0/K;

    iget-object v0, v0, Lu0/K;->a:Lu0/D;

    iget-object v0, v0, Lu0/D;->y:LJ/t;

    iget-object v0, v0, LJ/t;->c:Ljava/lang/Object;

    check-cast v0, Lu0/t;

    return-object v0
.end method

.method public final x0()Ljava/util/List;
    .locals 9

    iget-object v0, p0, Lu0/J;->H:Lu0/K;

    iget-object v1, v0, Lu0/K;->a:Lu0/D;

    invoke-virtual {v1}, Lu0/D;->Y()V

    iget-boolean v1, p0, Lu0/J;->x:Z

    iget-object v2, p0, Lu0/J;->w:LL/d;

    if-nez v1, :cond_0

    invoke-virtual {v2}, LL/d;->g()Ljava/util/List;

    move-result-object v0

    return-object v0

    :cond_0
    iget-object v0, v0, Lu0/K;->a:Lu0/D;

    invoke-virtual {v0}, Lu0/D;->v()LL/d;

    move-result-object v1

    iget v3, v1, LL/d;->f:I

    const/4 v4, 0x0

    if-lez v3, :cond_3

    iget-object v1, v1, LL/d;->d:[Ljava/lang/Object;

    move v5, v4

    :cond_1
    aget-object v6, v1, v5

    check-cast v6, Lu0/D;

    iget v7, v2, LL/d;->f:I

    if-gt v7, v5, :cond_2

    iget-object v6, v6, Lu0/D;->z:Lu0/K;

    iget-object v6, v6, Lu0/K;->r:Lu0/J;

    invoke-virtual {v2, v6}, LL/d;->c(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    iget-object v6, v6, Lu0/D;->z:Lu0/K;

    iget-object v6, v6, Lu0/K;->r:Lu0/J;

    iget-object v7, v2, LL/d;->d:[Ljava/lang/Object;

    aget-object v8, v7, v5

    aput-object v6, v7, v5

    :goto_0
    add-int/lit8 v5, v5, 0x1

    if-lt v5, v3, :cond_1

    :cond_3
    invoke-virtual {v0}, Lu0/D;->n()Ljava/util/List;

    move-result-object v0

    check-cast v0, LL/a;

    iget-object v0, v0, LL/a;->d:LL/d;

    iget v0, v0, LL/d;->f:I

    iget v1, v2, LL/d;->f:I

    invoke-virtual {v2, v0, v1}, LL/d;->p(II)V

    iput-boolean v4, p0, Lu0/J;->x:Z

    invoke-virtual {v2}, LL/d;->g()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final y0()V
    .locals 6

    iget-boolean v0, p0, Lu0/J;->t:Z

    const/4 v1, 0x1

    iput-boolean v1, p0, Lu0/J;->t:Z

    iget-object v2, p0, Lu0/J;->H:Lu0/K;

    iget-object v2, v2, Lu0/K;->a:Lu0/D;

    if-nez v0, :cond_1

    iget-object v0, v2, Lu0/D;->z:Lu0/K;

    iget-boolean v3, v0, Lu0/K;->d:Z

    const/4 v4, 0x6

    if-eqz v3, :cond_0

    invoke-static {v2, v1, v4}, Lu0/D;->R(Lu0/D;ZI)V

    goto :goto_0

    :cond_0
    iget-boolean v0, v0, Lu0/K;->g:Z

    if-eqz v0, :cond_1

    invoke-static {v2, v1, v4}, Lu0/D;->P(Lu0/D;ZI)V

    :cond_1
    :goto_0
    iget-object v0, v2, Lu0/D;->y:LJ/t;

    iget-object v1, v0, LJ/t;->d:Ljava/lang/Object;

    check-cast v1, Lu0/Z;

    iget-object v0, v0, LJ/t;->c:Ljava/lang/Object;

    check-cast v0, Lu0/t;

    iget-object v0, v0, Lu0/Z;->p:Lu0/Z;

    :goto_1
    invoke-static {v1, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    if-eqz v1, :cond_3

    iget-boolean v3, v1, Lu0/Z;->F:Z

    if-eqz v3, :cond_2

    invoke-virtual {v1}, Lu0/Z;->b1()V

    :cond_2
    iget-object v1, v1, Lu0/Z;->p:Lu0/Z;

    goto :goto_1

    :cond_3
    invoke-virtual {v2}, Lu0/D;->v()LL/d;

    move-result-object v0

    iget v1, v0, LL/d;->f:I

    if-lez v1, :cond_6

    iget-object v0, v0, LL/d;->d:[Ljava/lang/Object;

    const/4 v2, 0x0

    :cond_4
    aget-object v3, v0, v2

    check-cast v3, Lu0/D;

    invoke-virtual {v3}, Lu0/D;->t()I

    move-result v4

    const v5, 0x7fffffff

    if-eq v4, v5, :cond_5

    iget-object v4, v3, Lu0/D;->z:Lu0/K;

    iget-object v4, v4, Lu0/K;->r:Lu0/J;

    invoke-virtual {v4}, Lu0/J;->y0()V

    invoke-static {v3}, Lu0/D;->S(Lu0/D;)V

    :cond_5
    add-int/lit8 v2, v2, 0x1

    if-lt v2, v1, :cond_4

    :cond_6
    return-void
.end method

.method public final z(Ls0/A;)V
    .locals 4

    iget-object v0, p0, Lu0/J;->H:Lu0/K;

    iget-object v0, v0, Lu0/K;->a:Lu0/D;

    invoke-virtual {v0}, Lu0/D;->v()LL/d;

    move-result-object v0

    iget v1, v0, LL/d;->f:I

    if-lez v1, :cond_1

    iget-object v0, v0, LL/d;->d:[Ljava/lang/Object;

    const/4 v2, 0x0

    :cond_0
    aget-object v3, v0, v2

    check-cast v3, Lu0/D;

    iget-object v3, v3, Lu0/D;->z:Lu0/K;

    iget-object v3, v3, Lu0/K;->r:Lu0/J;

    invoke-virtual {p1, v3}, Ls0/A;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v2, v2, 0x1

    if-lt v2, v1, :cond_0

    :cond_1
    return-void
.end method

.method public final z0()V
    .locals 5

    iget-boolean v0, p0, Lu0/J;->t:Z

    if-eqz v0, :cond_3

    const/4 v0, 0x0

    iput-boolean v0, p0, Lu0/J;->t:Z

    iget-object v1, p0, Lu0/J;->H:Lu0/K;

    iget-object v2, v1, Lu0/K;->a:Lu0/D;

    iget-object v2, v2, Lu0/D;->y:LJ/t;

    iget-object v3, v2, LJ/t;->d:Ljava/lang/Object;

    check-cast v3, Lu0/Z;

    iget-object v2, v2, LJ/t;->c:Ljava/lang/Object;

    check-cast v2, Lu0/t;

    iget-object v2, v2, Lu0/Z;->p:Lu0/Z;

    :goto_0
    invoke-static {v3, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1

    if-eqz v3, :cond_1

    iget-object v4, v3, Lu0/Z;->G:Lu0/e0;

    if-eqz v4, :cond_0

    const/4 v4, 0x0

    invoke-virtual {v3, v4, v0}, Lu0/Z;->q1(LD2/c;Z)V

    iget-object v4, v3, Lu0/Z;->o:Lu0/D;

    invoke-virtual {v4, v0}, Lu0/D;->Q(Z)V

    :cond_0
    iget-object v3, v3, Lu0/Z;->p:Lu0/Z;

    goto :goto_0

    :cond_1
    iget-object v1, v1, Lu0/K;->a:Lu0/D;

    invoke-virtual {v1}, Lu0/D;->v()LL/d;

    move-result-object v1

    iget v2, v1, LL/d;->f:I

    if-lez v2, :cond_3

    iget-object v1, v1, LL/d;->d:[Ljava/lang/Object;

    :cond_2
    aget-object v3, v1, v0

    check-cast v3, Lu0/D;

    iget-object v3, v3, Lu0/D;->z:Lu0/K;

    iget-object v3, v3, Lu0/K;->r:Lu0/J;

    invoke-virtual {v3}, Lu0/J;->z0()V

    add-int/lit8 v0, v0, 0x1

    if-lt v0, v2, :cond_2

    :cond_3
    return-void
.end method
