.class public final Lr/k;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/v;
.implements Lu0/l;


# instance fields
.field public q:Lr/T;

.field public final r:Lr/w0;

.field public s:Z

.field public t:Lr/d;

.field public final u:Lo0/h;

.field public v:Ls0/r;

.field public w:Lb0/d;

.field public x:Z

.field public y:J

.field public z:Z


# direct methods
.method public constructor <init>(Lr/T;Lr/w0;ZLr/d;)V
    .locals 0

    invoke-direct {p0}, LV/p;-><init>()V

    iput-object p1, p0, Lr/k;->q:Lr/T;

    iput-object p2, p0, Lr/k;->r:Lr/w0;

    iput-boolean p3, p0, Lr/k;->s:Z

    iput-object p4, p0, Lr/k;->t:Lr/d;

    new-instance p1, Lo0/h;

    const/4 p2, 0x1

    invoke-direct {p1, p2}, Lo0/h;-><init>(I)V

    iput-object p1, p0, Lr/k;->u:Lo0/h;

    const-wide/16 p1, 0x0

    iput-wide p1, p0, Lr/k;->y:J

    return-void
.end method

.method public static final I0(Lr/k;Lr/d;)F
    .locals 12

    iget-wide v0, p0, Lr/k;->y:J

    const-wide/16 v2, 0x0

    invoke-static {v0, v1, v2, v3}, LP0/j;->a(JJ)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    goto/16 :goto_4

    :cond_0
    iget-object v0, p0, Lr/k;->u:Lo0/h;

    iget-object v0, v0, Lo0/h;->a:LL/d;

    iget v2, v0, LL/d;->f:I

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-lez v2, :cond_6

    sub-int/2addr v2, v3

    iget-object v0, v0, LL/d;->d:[Ljava/lang/Object;

    move-object v5, v4

    :cond_1
    aget-object v6, v0, v2

    check-cast v6, Lr/h;

    iget-object v6, v6, Lr/h;->a:Lw/e;

    invoke-virtual {v6}, Lw/e;->a()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lb0/d;

    if-eqz v6, :cond_5

    invoke-virtual {v6}, Lb0/d;->c()F

    move-result v7

    invoke-virtual {v6}, Lb0/d;->b()F

    move-result v8

    invoke-static {v7, v8}, Lp3/d;->m(FF)J

    move-result-wide v7

    iget-wide v9, p0, Lr/k;->y:J

    invoke-static {v9, v10}, Lp3/d;->R(J)J

    move-result-wide v9

    iget-object v11, p0, Lr/k;->q:Lr/T;

    invoke-virtual {v11}, Ljava/lang/Enum;->ordinal()I

    move-result v11

    if-eqz v11, :cond_3

    if-ne v11, v3, :cond_2

    invoke-static {v7, v8}, Lb0/f;->e(J)F

    move-result v7

    invoke-static {v9, v10}, Lb0/f;->e(J)F

    move-result v8

    invoke-static {v7, v8}, Ljava/lang/Float;->compare(FF)I

    move-result v7

    goto :goto_0

    :cond_2
    new-instance p0, LB1/c;

    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    throw p0

    :cond_3
    invoke-static {v7, v8}, Lb0/f;->b(J)F

    move-result v7

    invoke-static {v9, v10}, Lb0/f;->b(J)F

    move-result v8

    invoke-static {v7, v8}, Ljava/lang/Float;->compare(FF)I

    move-result v7

    :goto_0
    if-gtz v7, :cond_4

    move-object v5, v6

    goto :goto_1

    :cond_4
    if-nez v5, :cond_7

    move-object v5, v6

    goto :goto_2

    :cond_5
    :goto_1
    add-int/lit8 v2, v2, -0x1

    if-gez v2, :cond_1

    goto :goto_2

    :cond_6
    move-object v5, v4

    :cond_7
    :goto_2
    if-nez v5, :cond_a

    iget-boolean v0, p0, Lr/k;->x:Z

    if-eqz v0, :cond_8

    invoke-virtual {p0}, Lr/k;->J0()Lb0/d;

    move-result-object v4

    :cond_8
    if-nez v4, :cond_9

    goto :goto_4

    :cond_9
    move-object v5, v4

    :cond_a
    iget-wide v0, p0, Lr/k;->y:J

    invoke-static {v0, v1}, Lp3/d;->R(J)J

    move-result-wide v0

    iget-object p0, p0, Lr/k;->q:Lr/T;

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    if-eqz p0, :cond_c

    if-ne p0, v3, :cond_b

    iget p0, v5, Lb0/d;->c:F

    iget v2, v5, Lb0/d;->a:F

    sub-float/2addr p0, v2

    invoke-static {v0, v1}, Lb0/f;->e(J)F

    move-result v0

    invoke-interface {p1, v2, p0, v0}, Lr/d;->a(FFF)F

    move-result p0

    :goto_3
    move v1, p0

    goto :goto_4

    :cond_b
    new-instance p0, LB1/c;

    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    throw p0

    :cond_c
    iget p0, v5, Lb0/d;->d:F

    iget v2, v5, Lb0/d;->b:F

    sub-float/2addr p0, v2

    invoke-static {v0, v1}, Lb0/f;->b(J)F

    move-result v0

    invoke-interface {p1, v2, p0, v0}, Lr/d;->a(FFF)F

    move-result p0

    goto :goto_3

    :goto_4
    return v1
.end method


# virtual methods
.method public final J0()Lb0/d;
    .locals 4

    iget-boolean v0, p0, LV/p;->p:Z

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    invoke-static {p0}, Lu0/f;->u(Lu0/m;)Lu0/Z;

    move-result-object v0

    iget-object v2, p0, Lr/k;->v:Ls0/r;

    if-eqz v2, :cond_3

    invoke-interface {v2}, Ls0/r;->U()Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_0

    :cond_1
    move-object v2, v1

    :goto_0
    if-nez v2, :cond_2

    goto :goto_1

    :cond_2
    const/4 v1, 0x0

    invoke-virtual {v0, v2, v1}, Lu0/Z;->u(Ls0/r;Z)Lb0/d;

    move-result-object v0

    return-object v0

    :cond_3
    :goto_1
    return-object v1
.end method

.method public final K0(Lb0/d;J)Z
    .locals 1

    invoke-virtual {p0, p1, p2, p3}, Lr/k;->M0(Lb0/d;J)J

    move-result-wide p1

    invoke-static {p1, p2}, Lb0/c;->d(J)F

    move-result p3

    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    move-result p3

    const/high16 v0, 0x3f000000    # 0.5f

    cmpg-float p3, p3, v0

    if-gtz p3, :cond_0

    invoke-static {p1, p2}, Lb0/c;->e(J)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result p1

    cmpg-float p1, p1, v0

    if-gtz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public final L0()V
    .locals 6

    iget-object v0, p0, Lr/k;->t:Lr/d;

    if-nez v0, :cond_0

    sget-object v0, Lr/g;->a:LJ/z;

    invoke-static {p0, v0}, Lu0/f;->i(Lu0/l;LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr/d;

    :cond_0
    iget-boolean v1, p0, Lr/k;->z:Z

    if-nez v1, :cond_1

    new-instance v1, Lr/Y0;

    invoke-interface {v0}, Lr/d;->b()Lo/l;

    move-result-object v2

    invoke-direct {v1, v2}, Lr/Y0;-><init>(Lo/l;)V

    invoke-virtual {p0}, LV/p;->w0()LQ2/w;

    move-result-object v2

    sget-object v3, LQ2/x;->g:LQ2/x;

    new-instance v4, Lr/j;

    const/4 v5, 0x0

    invoke-direct {v4, p0, v1, v0, v5}, Lr/j;-><init>(Lr/k;Lr/Y0;Lr/d;Lu2/d;)V

    const/4 v0, 0x1

    invoke-static {v2, v5, v3, v4, v0}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    return-void

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "launchAnimation called when previous animation was running"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final M0(Lb0/d;J)J
    .locals 3

    invoke-static {p2, p3}, Lp3/d;->R(J)J

    move-result-wide p2

    iget-object v0, p0, Lr/k;->q:Lr/T;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    const/4 v2, 0x1

    if-ne v0, v2, :cond_1

    iget-object v0, p0, Lr/k;->t:Lr/d;

    if-nez v0, :cond_0

    sget-object v0, Lr/g;->a:LJ/z;

    invoke-static {p0, v0}, Lu0/f;->i(Lu0/l;LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr/d;

    :cond_0
    iget v2, p1, Lb0/d;->c:F

    iget p1, p1, Lb0/d;->a:F

    sub-float/2addr v2, p1

    invoke-static {p2, p3}, Lb0/f;->e(J)F

    move-result p2

    invoke-interface {v0, p1, v2, p2}, Lr/d;->a(FFF)F

    move-result p1

    invoke-static {p1, v1}, La/a;->P(FF)J

    move-result-wide p1

    goto :goto_0

    :cond_1
    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1

    :cond_2
    iget-object v0, p0, Lr/k;->t:Lr/d;

    if-nez v0, :cond_3

    sget-object v0, Lr/g;->a:LJ/z;

    invoke-static {p0, v0}, Lu0/f;->i(Lu0/l;LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr/d;

    :cond_3
    iget v2, p1, Lb0/d;->d:F

    iget p1, p1, Lb0/d;->b:F

    sub-float/2addr v2, p1

    invoke-static {p2, p3}, Lb0/f;->b(J)F

    move-result p2

    invoke-interface {v0, p1, v2, p2}, Lr/d;->a(FFF)F

    move-result p1

    invoke-static {v1, p1}, La/a;->P(FF)J

    move-result-wide p1

    :goto_0
    return-wide p1
.end method

.method public final v(J)V
    .locals 8

    iget-wide v0, p0, Lr/k;->y:J

    iput-wide p1, p0, Lr/k;->y:J

    iget-object v2, p0, Lr/k;->q:Lr/T;

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_1

    if-ne v2, v3, :cond_0

    const/16 v2, 0x20

    shr-long v4, p1, v2

    long-to-int v4, v4

    shr-long v5, v0, v2

    long-to-int v2, v5

    invoke-static {v4, v2}, LE2/l;->f(II)I

    move-result v2

    goto :goto_0

    :cond_0
    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1

    :cond_1
    const-wide v4, 0xffffffffL

    and-long v6, p1, v4

    long-to-int v2, v6

    and-long/2addr v4, v0

    long-to-int v4, v4

    invoke-static {v2, v4}, LE2/l;->f(II)I

    move-result v2

    :goto_0
    if-ltz v2, :cond_2

    return-void

    :cond_2
    invoke-virtual {p0}, Lr/k;->J0()Lb0/d;

    move-result-object v2

    if-eqz v2, :cond_5

    iget-object v4, p0, Lr/k;->w:Lb0/d;

    if-nez v4, :cond_3

    move-object v4, v2

    :cond_3
    iget-boolean v5, p0, Lr/k;->z:Z

    if-nez v5, :cond_4

    iget-boolean v5, p0, Lr/k;->x:Z

    if-nez v5, :cond_4

    invoke-virtual {p0, v4, v0, v1}, Lr/k;->K0(Lb0/d;J)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {p0, v2, p1, p2}, Lr/k;->K0(Lb0/d;J)Z

    move-result p1

    if-nez p1, :cond_4

    iput-boolean v3, p0, Lr/k;->x:Z

    invoke-virtual {p0}, Lr/k;->L0()V

    :cond_4
    iput-object v2, p0, Lr/k;->w:Lb0/d;

    :cond_5
    return-void
.end method

.method public final x0()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
