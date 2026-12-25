.class public abstract Lu0/Z;
.super Lu0/N;
.source "SourceFile"

# interfaces
.implements Ls0/G;
.implements Ls0/r;
.implements Lu0/g0;


# static fields
.field public static final H:Lc0/M;

.field public static final I:Lu0/u;

.field public static final J:[F

.field public static final K:Lu0/d;

.field public static final L:Lu0/d;


# instance fields
.field public A:F

.field public B:Lb0/b;

.field public C:Lu0/u;

.field public final D:LD0/a;

.field public final E:Lp/K;

.field public F:Z

.field public G:Lu0/e0;

.field public final o:Lu0/D;

.field public p:Lu0/Z;

.field public q:Lu0/Z;

.field public r:Z

.field public s:Z

.field public t:LD2/c;

.field public u:LP0/b;

.field public v:LP0/k;

.field public w:F

.field public x:Ls0/I;

.field public y:Ljava/util/LinkedHashMap;

.field public z:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lc0/M;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/high16 v1, 0x3f800000    # 1.0f

    iput v1, v0, Lc0/M;->e:F

    iput v1, v0, Lc0/M;->f:F

    iput v1, v0, Lc0/M;->g:F

    sget-wide v1, Lc0/A;->a:J

    iput-wide v1, v0, Lc0/M;->k:J

    iput-wide v1, v0, Lc0/M;->l:J

    const/high16 v1, 0x41000000    # 8.0f

    iput v1, v0, Lc0/M;->p:F

    sget-wide v1, Lc0/U;->b:J

    iput-wide v1, v0, Lc0/M;->q:J

    sget-object v1, Lc0/p;->a:LI0/E;

    iput-object v1, v0, Lc0/M;->r:Lc0/P;

    const/4 v1, 0x0

    iput v1, v0, Lc0/M;->t:I

    const-wide v1, 0x7fc000007fc00000L    # 2.247117487993712E307

    iput-wide v1, v0, Lc0/M;->u:J

    invoke-static {}, LE1/b;->b()LP0/c;

    move-result-object v1

    iput-object v1, v0, Lc0/M;->v:LP0/b;

    sget-object v1, LP0/k;->d:LP0/k;

    iput-object v1, v0, Lc0/M;->w:LP0/k;

    sput-object v0, Lu0/Z;->H:Lc0/M;

    new-instance v0, Lu0/u;

    invoke-direct {v0}, Lu0/u;-><init>()V

    sput-object v0, Lu0/Z;->I:Lu0/u;

    invoke-static {}, Lc0/D;->a()[F

    move-result-object v0

    sput-object v0, Lu0/Z;->J:[F

    new-instance v0, Lu0/d;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lu0/d;-><init>(I)V

    sput-object v0, Lu0/Z;->K:Lu0/d;

    new-instance v0, Lu0/d;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Lu0/d;-><init>(I)V

    sput-object v0, Lu0/Z;->L:Lu0/d;

    return-void
.end method

.method public constructor <init>(Lu0/D;)V
    .locals 2

    invoke-direct {p0}, Lu0/N;-><init>()V

    iput-object p1, p0, Lu0/Z;->o:Lu0/D;

    iget-object v0, p1, Lu0/D;->t:LP0/b;

    iput-object v0, p0, Lu0/Z;->u:LP0/b;

    iget-object p1, p1, Lu0/D;->u:LP0/k;

    iput-object p1, p0, Lu0/Z;->v:LP0/k;

    const p1, 0x3f4ccccd    # 0.8f

    iput p1, p0, Lu0/Z;->w:F

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lu0/Z;->z:J

    new-instance p1, LD0/a;

    const/16 v0, 0xb

    invoke-direct {p1, v0, p0}, LD0/a;-><init>(ILjava/lang/Object;)V

    iput-object p1, p0, Lu0/Z;->D:LD0/a;

    new-instance p1, Lp/K;

    const/4 v0, 0x7

    invoke-direct {p1, v0, p0}, Lp/K;-><init>(ILjava/lang/Object;)V

    iput-object p1, p0, Lu0/Z;->E:Lp/K;

    return-void
.end method

.method public static m1(Ls0/r;)Lu0/Z;
    .locals 1

    instance-of v0, p0, Ls0/F;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, Ls0/F;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    iget-object v0, v0, Ls0/F;->d:Lu0/O;

    iget-object v0, v0, Lu0/O;->o:Lu0/Z;

    if-nez v0, :cond_2

    :cond_1
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator"

    invoke-static {v0, p0}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    move-object v0, p0

    check-cast v0, Lu0/Z;

    :cond_2
    return-object v0
.end method


# virtual methods
.method public final A0()Lu0/N;
    .locals 1

    iget-object v0, p0, Lu0/Z;->p:Lu0/Z;

    return-object v0
.end method

.method public final B0()Ls0/r;
    .locals 0

    return-object p0
.end method

.method public final C0()Z
    .locals 1

    iget-object v0, p0, Lu0/Z;->x:Ls0/I;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final D0()Lu0/D;
    .locals 1

    iget-object v0, p0, Lu0/Z;->o:Lu0/D;

    return-object v0
.end method

.method public final E0()Ls0/I;
    .locals 2

    iget-object v0, p0, Lu0/Z;->x:Ls0/I;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Asking for measurement result of unmeasured layout modifier"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final F()Z
    .locals 1

    iget-object v0, p0, Lu0/Z;->G:Lu0/e0;

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lu0/Z;->r:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lu0/Z;->o:Lu0/D;

    invoke-virtual {v0}, Lu0/D;->D()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final F0()Lu0/N;
    .locals 1

    iget-object v0, p0, Lu0/Z;->q:Lu0/Z;

    return-object v0
.end method

.method public final G0()J
    .locals 2

    iget-wide v0, p0, Lu0/Z;->z:J

    return-wide v0
.end method

.method public final I0()V
    .locals 4

    iget-wide v0, p0, Lu0/Z;->z:J

    iget v2, p0, Lu0/Z;->A:F

    iget-object v3, p0, Lu0/Z;->t:LD2/c;

    invoke-virtual {p0, v0, v1, v2, v3}, Ls0/Q;->q0(JFLD2/c;)V

    return-void
.end method

.method public final J0(Lu0/Z;Lb0/b;Z)V
    .locals 6

    if-ne p1, p0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lu0/Z;->q:Lu0/Z;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1, p2, p3}, Lu0/Z;->J0(Lu0/Z;Lb0/b;Z)V

    :cond_1
    iget-wide v0, p0, Lu0/Z;->z:J

    const/16 p1, 0x20

    shr-long v2, v0, p1

    long-to-int v2, v2

    iget v3, p2, Lb0/b;->a:F

    int-to-float v2, v2

    sub-float/2addr v3, v2

    iput v3, p2, Lb0/b;->a:F

    iget v3, p2, Lb0/b;->c:F

    sub-float/2addr v3, v2

    iput v3, p2, Lb0/b;->c:F

    const-wide v2, 0xffffffffL

    and-long/2addr v0, v2

    long-to-int v0, v0

    iget v1, p2, Lb0/b;->b:F

    int-to-float v0, v0

    sub-float/2addr v1, v0

    iput v1, p2, Lb0/b;->b:F

    iget v1, p2, Lb0/b;->d:F

    sub-float/2addr v1, v0

    iput v1, p2, Lb0/b;->d:F

    iget-object v0, p0, Lu0/Z;->G:Lu0/e0;

    if-eqz v0, :cond_2

    const/4 v1, 0x1

    invoke-interface {v0, p2, v1}, Lu0/e0;->k(Lb0/b;Z)V

    iget-boolean v0, p0, Lu0/Z;->s:Z

    if-eqz v0, :cond_2

    if-eqz p3, :cond_2

    iget-wide v0, p0, Ls0/Q;->f:J

    shr-long v4, v0, p1

    long-to-int p1, v4

    int-to-float p1, p1

    and-long/2addr v0, v2

    long-to-int p3, v0

    int-to-float p3, p3

    const/4 v0, 0x0

    invoke-virtual {p2, v0, v0, p1, p3}, Lb0/b;->a(FFFF)V

    :cond_2
    return-void
.end method

.method public final K0(Lu0/Z;J)J
    .locals 3

    if-ne p1, p0, :cond_0

    return-wide p2

    :cond_0
    iget-object v0, p0, Lu0/Z;->q:Lu0/Z;

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    invoke-static {p1, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0, p1, p2, p3}, Lu0/Z;->K0(Lu0/Z;J)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2, v1}, Lu0/Z;->S0(JZ)J

    move-result-wide p1

    return-wide p1

    :cond_2
    :goto_0
    invoke-virtual {p0, p2, p3, v1}, Lu0/Z;->S0(JZ)J

    move-result-wide p1

    return-wide p1
.end method

.method public final L0(J)J
    .locals 2

    invoke-static {p1, p2}, Lb0/f;->e(J)F

    move-result v0

    invoke-virtual {p0}, Ls0/Q;->n0()I

    move-result v1

    int-to-float v1, v1

    sub-float/2addr v0, v1

    invoke-static {p1, p2}, Lb0/f;->b(J)F

    move-result p1

    invoke-virtual {p0}, Ls0/Q;->m0()I

    move-result p2

    int-to-float p2, p2

    sub-float/2addr p1, p2

    const/high16 p2, 0x40000000    # 2.0f

    div-float/2addr v0, p2

    const/4 v1, 0x0

    invoke-static {v1, v0}, Ljava/lang/Math;->max(FF)F

    move-result v0

    div-float/2addr p1, p2

    invoke-static {v1, p1}, Ljava/lang/Math;->max(FF)F

    move-result p1

    invoke-static {v0, p1}, Lp3/d;->m(FF)J

    move-result-wide p1

    return-wide p1
.end method

.method public final M(J)J
    .locals 1

    invoke-virtual {p0}, Lu0/Z;->V0()LV/p;

    move-result-object v0

    iget-boolean v0, v0, LV/p;->p:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lu0/Z;->o:Lu0/D;

    invoke-static {v0}, Lu0/G;->a(Lu0/D;)Lu0/f0;

    move-result-object v0

    check-cast v0, Lv0/t;

    invoke-virtual {v0, p1, p2}, Lv0/t;->F(J)J

    move-result-wide p1

    invoke-static {p0}, Ls0/W;->g(Ls0/r;)Ls0/r;

    move-result-object v0

    invoke-virtual {p0, v0, p1, p2}, Lu0/Z;->d1(Ls0/r;J)J

    move-result-wide p1

    return-wide p1

    :cond_0
    const-string p1, "LayoutCoordinate operations are only valid when isAttached is true"

    invoke-static {p1}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final M0(JJ)F
    .locals 4

    invoke-virtual {p0}, Ls0/Q;->n0()I

    move-result v0

    int-to-float v0, v0

    invoke-static {p3, p4}, Lb0/f;->e(J)F

    move-result v1

    cmpl-float v0, v0, v1

    const/high16 v1, 0x7f800000    # Float.POSITIVE_INFINITY

    if-ltz v0, :cond_0

    invoke-virtual {p0}, Ls0/Q;->m0()I

    move-result v0

    int-to-float v0, v0

    invoke-static {p3, p4}, Lb0/f;->b(J)F

    move-result v2

    cmpl-float v0, v0, v2

    if-ltz v0, :cond_0

    return v1

    :cond_0
    invoke-virtual {p0, p3, p4}, Lu0/Z;->L0(J)J

    move-result-wide p3

    invoke-static {p3, p4}, Lb0/f;->e(J)F

    move-result v0

    invoke-static {p3, p4}, Lb0/f;->b(J)F

    move-result p3

    invoke-static {p1, p2}, Lb0/c;->d(J)F

    move-result p4

    const/4 v2, 0x0

    cmpg-float v3, p4, v2

    if-gez v3, :cond_1

    neg-float p4, p4

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Ls0/Q;->n0()I

    move-result v3

    int-to-float v3, v3

    sub-float/2addr p4, v3

    :goto_0
    invoke-static {v2, p4}, Ljava/lang/Math;->max(FF)F

    move-result p4

    invoke-static {p1, p2}, Lb0/c;->e(J)F

    move-result p1

    cmpg-float p2, p1, v2

    if-gez p2, :cond_2

    neg-float p1, p1

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, Ls0/Q;->m0()I

    move-result p2

    int-to-float p2, p2

    sub-float/2addr p1, p2

    :goto_1
    invoke-static {v2, p1}, Ljava/lang/Math;->max(FF)F

    move-result p1

    invoke-static {p4, p1}, La/a;->P(FF)J

    move-result-wide p1

    cmpl-float p4, v0, v2

    if-gtz p4, :cond_3

    cmpl-float p4, p3, v2

    if-lez p4, :cond_4

    :cond_3
    invoke-static {p1, p2}, Lb0/c;->d(J)F

    move-result p4

    cmpg-float p4, p4, v0

    if-gtz p4, :cond_4

    invoke-static {p1, p2}, Lb0/c;->e(J)F

    move-result p4

    cmpg-float p3, p4, p3

    if-gtz p3, :cond_4

    const/16 p3, 0x20

    shr-long p3, p1, p3

    long-to-int p3, p3

    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p3

    const-wide v0, 0xffffffffL

    and-long/2addr p1, v0

    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    mul-float/2addr p3, p3

    mul-float/2addr p1, p1

    add-float v1, p1, p3

    :cond_4
    return v1
.end method

.method public final N0(Lc0/r;Lf0/b;)V
    .locals 5

    iget-object v0, p0, Lu0/Z;->G:Lu0/e0;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1, p2}, Lu0/e0;->e(Lc0/r;Lf0/b;)V

    goto :goto_0

    :cond_0
    iget-wide v0, p0, Lu0/Z;->z:J

    const/16 v2, 0x20

    shr-long v2, v0, v2

    long-to-int v2, v2

    int-to-float v2, v2

    const-wide v3, 0xffffffffL

    and-long/2addr v0, v3

    long-to-int v0, v0

    int-to-float v0, v0

    invoke-interface {p1, v2, v0}, Lc0/r;->j(FF)V

    invoke-virtual {p0, p1, p2}, Lu0/Z;->P0(Lc0/r;Lf0/b;)V

    neg-float p2, v2

    neg-float v0, v0

    invoke-interface {p1, p2, v0}, Lc0/r;->j(FF)V

    :goto_0
    return-void
.end method

.method public final O0(Lc0/r;LT2/I;)V
    .locals 10

    iget-wide v0, p0, Ls0/Q;->f:J

    const/16 v2, 0x20

    shr-long v2, v0, v2

    long-to-int v2, v2

    int-to-float v2, v2

    const/high16 v3, 0x3f000000    # 0.5f

    sub-float v7, v2, v3

    const-wide v4, 0xffffffffL

    and-long/2addr v0, v4

    long-to-int v0, v0

    int-to-float v0, v0

    sub-float v8, v0, v3

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/high16 v5, 0x3f000000    # 0.5f

    const/high16 v6, 0x3f000000    # 0.5f

    move-object v4, p1

    move-object v9, p2

    invoke-interface/range {v4 .. v9}, Lc0/r;->k(FFFFLT2/I;)V

    return-void
.end method

.method public final P0(Lc0/r;Lf0/b;)V
    .locals 14

    move-object v7, p0

    const/4 v8, 0x4

    invoke-virtual {p0, v8}, Lu0/Z;->W0(I)LV/p;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-virtual/range {p0 .. p2}, Lu0/Z;->h1(Lc0/r;Lf0/b;)V

    goto/16 :goto_4

    :cond_0
    iget-object v1, v7, Lu0/Z;->o:Lu0/D;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, Lu0/G;->a(Lu0/D;)Lu0/f0;

    move-result-object v1

    check-cast v1, Lv0/t;

    invoke-virtual {v1}, Lv0/t;->getSharedDrawScope()Lu0/F;

    move-result-object v9

    iget-wide v1, v7, Ls0/Q;->f:J

    invoke-static {v1, v2}, Lp3/d;->R(J)J

    move-result-wide v10

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v12, 0x0

    move-object v13, v12

    :goto_0
    if-eqz v0, :cond_8

    instance-of v1, v0, Lu0/o;

    if-eqz v1, :cond_1

    move-object v5, v0

    check-cast v5, Lu0/o;

    move-object v0, v9

    move-object v1, p1

    move-wide v2, v10

    move-object v4, p0

    move-object/from16 v6, p2

    invoke-virtual/range {v0 .. v6}, Lu0/F;->d(Lc0/r;JLu0/Z;Lu0/o;Lf0/b;)V

    goto :goto_3

    :cond_1
    iget v1, v0, LV/p;->f:I

    and-int/2addr v1, v8

    if-eqz v1, :cond_7

    instance-of v1, v0, Lu0/n;

    if-eqz v1, :cond_7

    move-object v1, v0

    check-cast v1, Lu0/n;

    iget-object v1, v1, Lu0/n;->r:LV/p;

    const/4 v2, 0x0

    :goto_1
    const/4 v3, 0x1

    if-eqz v1, :cond_6

    iget v4, v1, LV/p;->f:I

    and-int/2addr v4, v8

    if-eqz v4, :cond_5

    add-int/lit8 v2, v2, 0x1

    if-ne v2, v3, :cond_2

    move-object v0, v1

    goto :goto_2

    :cond_2
    if-nez v13, :cond_3

    new-instance v13, LL/d;

    const/16 v3, 0x10

    new-array v3, v3, [LV/p;

    invoke-direct {v13, v3}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_3
    if-eqz v0, :cond_4

    invoke-virtual {v13, v0}, LL/d;->c(Ljava/lang/Object;)V

    move-object v0, v12

    :cond_4
    invoke-virtual {v13, v1}, LL/d;->c(Ljava/lang/Object;)V

    :cond_5
    :goto_2
    iget-object v1, v1, LV/p;->i:LV/p;

    goto :goto_1

    :cond_6
    if-ne v2, v3, :cond_7

    goto :goto_0

    :cond_7
    :goto_3
    invoke-static {v13}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object v0

    goto :goto_0

    :cond_8
    :goto_4
    return-void
.end method

.method public abstract Q0()V
.end method

.method public final R0(Lu0/Z;)Lu0/Z;
    .locals 5

    iget-object v0, p1, Lu0/Z;->o:Lu0/D;

    iget-object v1, p0, Lu0/Z;->o:Lu0/D;

    if-ne v0, v1, :cond_3

    invoke-virtual {p1}, Lu0/Z;->V0()LV/p;

    move-result-object v0

    invoke-virtual {p0}, Lu0/Z;->V0()LV/p;

    move-result-object v1

    iget-object v1, v1, LV/p;->d:LV/p;

    iget-boolean v2, v1, LV/p;->p:Z

    if-eqz v2, :cond_2

    iget-object v1, v1, LV/p;->h:LV/p;

    :goto_0
    if-eqz v1, :cond_1

    iget v2, v1, LV/p;->f:I

    and-int/lit8 v2, v2, 0x2

    if-eqz v2, :cond_0

    if-ne v1, v0, :cond_0

    return-object p1

    :cond_0
    iget-object v1, v1, LV/p;->h:LV/p;

    goto :goto_0

    :cond_1
    return-object p0

    :cond_2
    const-string p1, "visitLocalAncestors called on an unattached node"

    invoke-static {p1}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1

    :cond_3
    :goto_1
    iget v2, v0, Lu0/D;->m:I

    iget v3, v1, Lu0/D;->m:I

    if-le v2, v3, :cond_4

    invoke-virtual {v0}, Lu0/D;->s()Lu0/D;

    move-result-object v0

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    move-object v2, v1

    :goto_2
    iget v3, v2, Lu0/D;->m:I

    iget v4, v0, Lu0/D;->m:I

    if-le v3, v4, :cond_5

    invoke-virtual {v2}, Lu0/D;->s()Lu0/D;

    move-result-object v2

    invoke-static {v2}, LE2/l;->b(Ljava/lang/Object;)V

    goto :goto_2

    :cond_5
    :goto_3
    if-eq v0, v2, :cond_7

    invoke-virtual {v0}, Lu0/D;->s()Lu0/D;

    move-result-object v0

    invoke-virtual {v2}, Lu0/D;->s()Lu0/D;

    move-result-object v2

    if-eqz v0, :cond_6

    if-eqz v2, :cond_6

    goto :goto_3

    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "layouts are not part of the same hierarchy"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    if-ne v2, v1, :cond_8

    move-object p1, p0

    goto :goto_4

    :cond_8
    iget-object v1, p1, Lu0/Z;->o:Lu0/D;

    if-ne v0, v1, :cond_9

    goto :goto_4

    :cond_9
    iget-object p1, v0, Lu0/D;->y:LJ/t;

    iget-object p1, p1, LJ/t;->c:Ljava/lang/Object;

    check-cast p1, Lu0/t;

    :goto_4
    return-object p1
.end method

.method public final S0(JZ)J
    .locals 4

    if-nez p3, :cond_0

    iget-boolean p3, p0, Lu0/N;->i:Z

    if-eqz p3, :cond_0

    goto :goto_0

    :cond_0
    iget-wide v0, p0, Lu0/Z;->z:J

    invoke-static {p1, p2}, Lb0/c;->d(J)F

    move-result p3

    const/16 v2, 0x20

    shr-long v2, v0, v2

    long-to-int v2, v2

    int-to-float v2, v2

    sub-float/2addr p3, v2

    invoke-static {p1, p2}, Lb0/c;->e(J)F

    move-result p1

    const-wide v2, 0xffffffffL

    and-long/2addr v0, v2

    long-to-int p2, v0

    int-to-float p2, p2

    sub-float/2addr p1, p2

    invoke-static {p3, p1}, La/a;->P(FF)J

    move-result-wide p1

    :goto_0
    iget-object p3, p0, Lu0/Z;->G:Lu0/e0;

    if-eqz p3, :cond_1

    const/4 v0, 0x1

    invoke-interface {p3, p1, p2, v0}, Lu0/e0;->b(JZ)J

    move-result-wide p1

    :cond_1
    return-wide p1
.end method

.method public abstract T0()Lu0/O;
.end method

.method public final U()Z
    .locals 1

    invoke-virtual {p0}, Lu0/Z;->V0()LV/p;

    move-result-object v0

    iget-boolean v0, v0, LV/p;->p:Z

    return v0
.end method

.method public final U0()J
    .locals 3

    iget-object v0, p0, Lu0/Z;->u:LP0/b;

    iget-object v1, p0, Lu0/Z;->o:Lu0/D;

    iget-object v1, v1, Lu0/D;->v:Lv0/N0;

    invoke-interface {v1}, Lv0/N0;->g()J

    move-result-wide v1

    invoke-interface {v0, v1, v2}, LP0/b;->Z(J)J

    move-result-wide v0

    return-wide v0
.end method

.method public final V([F)V
    .locals 4

    iget-object v0, p0, Lu0/Z;->o:Lu0/D;

    invoke-static {v0}, Lu0/G;->a(Lu0/D;)Lu0/f0;

    move-result-object v0

    invoke-static {p0}, Ls0/W;->g(Ls0/r;)Ls0/r;

    move-result-object v1

    invoke-static {v1}, Lu0/Z;->m1(Ls0/r;)Lu0/Z;

    move-result-object v1

    invoke-virtual {p0, v1, p1}, Lu0/Z;->p1(Lu0/Z;[F)V

    check-cast v0, Lv0/t;

    invoke-virtual {v0}, Lv0/t;->C()V

    iget-object v1, v0, Lv0/t;->O:[F

    invoke-static {p1, v1}, Lc0/D;->g([F[F)V

    iget-wide v1, v0, Lv0/t;->S:J

    invoke-static {v1, v2}, Lb0/c;->d(J)F

    move-result v1

    iget-wide v2, v0, Lv0/t;->S:J

    invoke-static {v2, v3}, Lb0/c;->e(J)F

    move-result v2

    iget-object v0, v0, Lv0/t;->N:[F

    invoke-static {v0}, Lc0/D;->d([F)V

    invoke-static {v0, v1, v2}, Lc0/D;->i([FFF)V

    invoke-static {p1, v0}, Lv0/K;->s([F[F)V

    return-void
.end method

.method public abstract V0()LV/p;
.end method

.method public final W0(I)LV/p;
    .locals 3

    invoke-static {p1}, Lu0/a0;->h(I)Z

    move-result v0

    invoke-virtual {p0}, Lu0/Z;->V0()LV/p;

    move-result-object v1

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, v1, LV/p;->h:LV/p;

    if-nez v1, :cond_1

    goto :goto_2

    :cond_1
    :goto_0
    invoke-virtual {p0, v0}, Lu0/Z;->X0(Z)LV/p;

    move-result-object v0

    :goto_1
    if-eqz v0, :cond_3

    iget v2, v0, LV/p;->g:I

    and-int/2addr v2, p1

    if-eqz v2, :cond_3

    iget v2, v0, LV/p;->f:I

    and-int/2addr v2, p1

    if-eqz v2, :cond_2

    return-object v0

    :cond_2
    if-eq v0, v1, :cond_3

    iget-object v0, v0, LV/p;->i:LV/p;

    goto :goto_1

    :cond_3
    :goto_2
    const/4 p1, 0x0

    return-object p1
.end method

.method public final X0(Z)LV/p;
    .locals 2

    iget-object v0, p0, Lu0/Z;->o:Lu0/D;

    iget-object v0, v0, Lu0/D;->y:LJ/t;

    iget-object v1, v0, LJ/t;->d:Ljava/lang/Object;

    check-cast v1, Lu0/Z;

    if-ne v1, p0, :cond_0

    iget-object p1, v0, LJ/t;->f:Ljava/lang/Object;

    check-cast p1, LV/p;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    if-eqz p1, :cond_2

    iget-object p1, p0, Lu0/Z;->q:Lu0/Z;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lu0/Z;->V0()LV/p;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object p1, p1, LV/p;->i:LV/p;

    goto :goto_0

    :cond_1
    move-object p1, v0

    goto :goto_0

    :cond_2
    iget-object p1, p0, Lu0/Z;->q:Lu0/Z;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lu0/Z;->V0()LV/p;

    move-result-object p1

    :goto_0
    return-object p1
.end method

.method public final Y()J
    .locals 2

    iget-wide v0, p0, Ls0/Q;->f:J

    return-wide v0
.end method

.method public final Y0(LV/p;Lu0/d;JLu0/r;ZZ)V
    .locals 12

    move-object v9, p1

    move-object/from16 v10, p5

    if-nez v9, :cond_0

    move-object v0, p0

    move-object v1, p2

    move-wide v2, p3

    move-object/from16 v4, p5

    move/from16 v5, p6

    move/from16 v6, p7

    invoke-virtual/range {v0 .. v6}, Lu0/Z;->a1(Lu0/d;JLu0/r;ZZ)V

    goto/16 :goto_5

    :cond_0
    new-instance v11, Lu0/X;

    move-object v0, v11

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-wide v4, p3

    move-object/from16 v6, p5

    move/from16 v7, p6

    move/from16 v8, p7

    invoke-direct/range {v0 .. v8}, Lu0/X;-><init>(Lu0/Z;LV/p;Lu0/d;JLu0/r;ZZ)V

    const/high16 v0, -0x40800000    # -1.0f

    move/from16 v1, p7

    invoke-virtual {v10, p1, v0, v1, v11}, Lu0/r;->g(LV/p;FZLD2/a;)V

    iget-object v0, v9, LV/p;->k:Lu0/Z;

    if-eqz v0, :cond_c

    const/16 v1, 0x10

    invoke-static {v1}, Lu0/a0;->h(I)Z

    move-result v2

    invoke-virtual {v0, v2}, Lu0/Z;->X0(Z)LV/p;

    move-result-object v0

    const/4 v2, 0x0

    if-nez v0, :cond_1

    goto/16 :goto_4

    :cond_1
    iget-boolean v3, v0, LV/p;->p:Z

    if-eqz v3, :cond_b

    iget-object v0, v0, LV/p;->d:LV/p;

    iget-boolean v3, v0, LV/p;->p:Z

    const/4 v4, 0x0

    if-eqz v3, :cond_a

    iget v3, v0, LV/p;->g:I

    and-int/2addr v3, v1

    if-eqz v3, :cond_b

    :goto_0
    if-eqz v0, :cond_b

    iget v3, v0, LV/p;->f:I

    and-int/2addr v3, v1

    if-eqz v3, :cond_9

    move-object v3, v0

    move-object v5, v4

    :goto_1
    if-eqz v3, :cond_9

    instance-of v6, v3, Lu0/k0;

    if-eqz v6, :cond_2

    check-cast v3, Lu0/k0;

    invoke-interface {v3}, Lu0/k0;->X()Z

    move-result v3

    if-eqz v3, :cond_8

    goto :goto_5

    :cond_2
    iget v6, v3, LV/p;->f:I

    and-int/2addr v6, v1

    if-eqz v6, :cond_8

    instance-of v6, v3, Lu0/n;

    if-eqz v6, :cond_8

    move-object v6, v3

    check-cast v6, Lu0/n;

    iget-object v6, v6, Lu0/n;->r:LV/p;

    move v7, v2

    :goto_2
    const/4 v8, 0x1

    if-eqz v6, :cond_7

    iget v9, v6, LV/p;->f:I

    and-int/2addr v9, v1

    if-eqz v9, :cond_6

    add-int/lit8 v7, v7, 0x1

    if-ne v7, v8, :cond_3

    move-object v3, v6

    goto :goto_3

    :cond_3
    if-nez v5, :cond_4

    new-instance v5, LL/d;

    new-array v8, v1, [LV/p;

    invoke-direct {v5, v8}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_4
    if-eqz v3, :cond_5

    invoke-virtual {v5, v3}, LL/d;->c(Ljava/lang/Object;)V

    move-object v3, v4

    :cond_5
    invoke-virtual {v5, v6}, LL/d;->c(Ljava/lang/Object;)V

    :cond_6
    :goto_3
    iget-object v6, v6, LV/p;->i:LV/p;

    goto :goto_2

    :cond_7
    if-ne v7, v8, :cond_8

    goto :goto_1

    :cond_8
    invoke-static {v5}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object v3

    goto :goto_1

    :cond_9
    iget-object v0, v0, LV/p;->i:LV/p;

    goto :goto_0

    :cond_a
    const-string v0, "visitLocalDescendants called on an unattached node"

    invoke-static {v0}, Ld1/r;->r(Ljava/lang/String;)V

    throw v4

    :cond_b
    :goto_4
    iput-boolean v2, v10, Lu0/r;->h:Z

    :cond_c
    :goto_5
    return-void
.end method

.method public final Z0(Lu0/d;JLu0/r;ZZ)V
    .locals 17

    move-object/from16 v11, p0

    move-wide/from16 v4, p2

    move-object/from16 v12, p4

    move/from16 v13, p6

    invoke-virtual/range {p1 .. p1}, Lu0/d;->a()I

    move-result v0

    invoke-virtual {v11, v0}, Lu0/Z;->W0(I)LV/p;

    move-result-object v14

    invoke-static/range {p2 .. p3}, La/a;->s0(J)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, v11, Lu0/Z;->G:Lu0/e0;

    if-eqz v0, :cond_4

    iget-boolean v1, v11, Lu0/Z;->s:Z

    if-eqz v1, :cond_4

    invoke-interface {v0, v4, v5}, Lu0/e0;->l(J)Z

    move-result v0

    if-eqz v0, :cond_1

    goto/16 :goto_2

    :cond_1
    :goto_0
    if-eqz p5, :cond_a

    invoke-virtual/range {p0 .. p0}, Lu0/Z;->U0()J

    move-result-wide v0

    invoke-virtual {v11, v4, v5, v0, v1}, Lu0/Z;->M0(JJ)F

    move-result v13

    invoke-static {v13}, Ljava/lang/Float;->isInfinite(F)Z

    move-result v0

    if-nez v0, :cond_a

    invoke-static {v13}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_a

    iget v0, v12, Lu0/r;->f:I

    invoke-static/range {p4 .. p4}, Lr2/m;->t(Ljava/util/List;)I

    move-result v1

    if-ne v0, v1, :cond_2

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    invoke-static {v13, v0}, Lu0/f;->a(FZ)J

    move-result-wide v0

    invoke-virtual/range {p4 .. p4}, Lu0/r;->a()J

    move-result-wide v2

    invoke-static {v2, v3, v0, v1}, Lu0/f;->h(JJ)I

    move-result v0

    if-lez v0, :cond_a

    :goto_1
    const/4 v15, 0x0

    if-nez v14, :cond_3

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-wide/from16 v2, p2

    move-object/from16 v4, p4

    move/from16 v5, p5

    move v6, v15

    invoke-virtual/range {v0 .. v6}, Lu0/Z;->a1(Lu0/d;JLu0/r;ZZ)V

    goto/16 :goto_6

    :cond_3
    new-instance v10, Lu0/Y;

    const/16 v16, 0x0

    move-object v0, v10

    move-object/from16 v1, p0

    move-object v2, v14

    move-object/from16 v3, p1

    move-wide/from16 v4, p2

    move-object/from16 v6, p4

    move/from16 v7, p5

    move v8, v15

    move v9, v13

    move-object v11, v10

    move/from16 v10, v16

    invoke-direct/range {v0 .. v10}, Lu0/Y;-><init>(Lu0/Z;LV/p;Lu0/d;JLu0/r;ZZFI)V

    invoke-virtual {v12, v14, v13, v15, v11}, Lu0/r;->g(LV/p;FZLD2/a;)V

    goto/16 :goto_6

    :cond_4
    :goto_2
    if-nez v14, :cond_5

    invoke-virtual/range {p0 .. p6}, Lu0/Z;->a1(Lu0/d;JLu0/r;ZZ)V

    goto/16 :goto_6

    :cond_5
    invoke-static/range {p2 .. p3}, Lb0/c;->d(J)F

    move-result v0

    invoke-static/range {p2 .. p3}, Lb0/c;->e(J)F

    move-result v1

    const/4 v2, 0x0

    cmpl-float v3, v0, v2

    if-ltz v3, :cond_6

    cmpl-float v2, v1, v2

    if-ltz v2, :cond_6

    invoke-virtual/range {p0 .. p0}, Ls0/Q;->n0()I

    move-result v2

    int-to-float v2, v2

    cmpg-float v0, v0, v2

    if-gez v0, :cond_6

    invoke-virtual/range {p0 .. p0}, Ls0/Q;->m0()I

    move-result v0

    int-to-float v0, v0

    cmpg-float v0, v1, v0

    if-gez v0, :cond_6

    move-object/from16 v0, p0

    move-object v1, v14

    move-object/from16 v2, p1

    move-wide/from16 v3, p2

    move-object/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p6

    invoke-virtual/range {v0 .. v7}, Lu0/Z;->Y0(LV/p;Lu0/d;JLu0/r;ZZ)V

    goto/16 :goto_6

    :cond_6
    if-nez p5, :cond_7

    const/high16 v0, 0x7f800000    # Float.POSITIVE_INFINITY

    move-object/from16 v11, p0

    :goto_3
    move v15, v0

    goto :goto_4

    :cond_7
    invoke-virtual/range {p0 .. p0}, Lu0/Z;->U0()J

    move-result-wide v0

    move-object/from16 v11, p0

    invoke-virtual {v11, v4, v5, v0, v1}, Lu0/Z;->M0(JJ)F

    move-result v0

    goto :goto_3

    :goto_4
    invoke-static {v15}, Ljava/lang/Float;->isInfinite(F)Z

    move-result v0

    if-nez v0, :cond_9

    invoke-static {v15}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_9

    iget v0, v12, Lu0/r;->f:I

    invoke-static/range {p4 .. p4}, Lr2/m;->t(Ljava/util/List;)I

    move-result v1

    if-ne v0, v1, :cond_8

    goto :goto_5

    :cond_8
    invoke-static {v15, v13}, Lu0/f;->a(FZ)J

    move-result-wide v0

    invoke-virtual/range {p4 .. p4}, Lu0/r;->a()J

    move-result-wide v2

    invoke-static {v2, v3, v0, v1}, Lu0/f;->h(JJ)I

    move-result v0

    if-lez v0, :cond_9

    :goto_5
    new-instance v10, Lu0/Y;

    const/16 v16, 0x0

    move-object v0, v10

    move-object/from16 v1, p0

    move-object v2, v14

    move-object/from16 v3, p1

    move-wide/from16 v4, p2

    move-object/from16 v6, p4

    move/from16 v7, p5

    move/from16 v8, p6

    move v9, v15

    move-object v11, v10

    move/from16 v10, v16

    invoke-direct/range {v0 .. v10}, Lu0/Y;-><init>(Lu0/Z;LV/p;Lu0/d;JLu0/r;ZZFI)V

    invoke-virtual {v12, v14, v15, v13, v11}, Lu0/r;->g(LV/p;FZLD2/a;)V

    goto :goto_6

    :cond_9
    move-object/from16 v0, p0

    move-object v1, v14

    move-object/from16 v2, p1

    move-wide/from16 v3, p2

    move-object/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p6

    move v8, v15

    invoke-virtual/range {v0 .. v8}, Lu0/Z;->l1(LV/p;Lu0/d;JLu0/r;ZZF)V

    :cond_a
    :goto_6
    return-void
.end method

.method public final a()F
    .locals 1

    iget-object v0, p0, Lu0/Z;->o:Lu0/D;

    iget-object v0, v0, Lu0/D;->t:LP0/b;

    invoke-interface {v0}, LP0/b;->a()F

    move-result v0

    return v0
.end method

.method public final a0(J)J
    .locals 2

    invoke-virtual {p0}, Lu0/Z;->V0()LV/p;

    move-result-object v0

    iget-boolean v0, v0, LV/p;->p:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lu0/Z;->e1()V

    move-object v0, p0

    :goto_0
    if-eqz v0, :cond_0

    const/4 v1, 0x1

    invoke-virtual {v0, p1, p2, v1}, Lu0/Z;->n1(JZ)J

    move-result-wide p1

    iget-object v0, v0, Lu0/Z;->q:Lu0/Z;

    goto :goto_0

    :cond_0
    return-wide p1

    :cond_1
    const-string p1, "LayoutCoordinate operations are only valid when isAttached is true"

    invoke-static {p1}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public a1(Lu0/d;JLu0/r;ZZ)V
    .locals 7

    iget-object v0, p0, Lu0/Z;->p:Lu0/Z;

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    invoke-virtual {v0, p2, p3, v1}, Lu0/Z;->S0(JZ)J

    move-result-wide v2

    move-object v1, p1

    move-object v4, p4

    move v5, p5

    move v6, p6

    invoke-virtual/range {v0 .. v6}, Lu0/Z;->Z0(Lu0/d;JLu0/r;ZZ)V

    :cond_0
    return-void
.end method

.method public final b1()V
    .locals 1

    iget-object v0, p0, Lu0/Z;->G:Lu0/e0;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lu0/e0;->invalidate()V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lu0/Z;->q:Lu0/Z;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lu0/Z;->b1()V

    :cond_1
    :goto_0
    return-void
.end method

.method public final c1()Z
    .locals 2

    iget-object v0, p0, Lu0/Z;->G:Lu0/e0;

    if-eqz v0, :cond_0

    iget v0, p0, Lu0/Z;->w:F

    const/4 v1, 0x0

    cmpg-float v0, v0, v1

    if-gtz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    iget-object v0, p0, Lu0/Z;->q:Lu0/Z;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lu0/Z;->c1()Z

    move-result v0

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public final d1(Ls0/r;J)J
    .locals 2

    instance-of v0, p1, Ls0/F;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Ls0/F;

    iget-object v0, v0, Ls0/F;->d:Lu0/O;

    iget-object v0, v0, Lu0/O;->o:Lu0/Z;

    invoke-virtual {v0}, Lu0/Z;->e1()V

    const-wide v0, -0x7fffffff80000000L    # -1.0609978955E-314

    xor-long/2addr p2, v0

    check-cast p1, Ls0/F;

    invoke-virtual {p1, p0, p2, p3}, Ls0/F;->b(Ls0/r;J)J

    move-result-wide p1

    xor-long/2addr p1, v0

    return-wide p1

    :cond_0
    invoke-static {p1}, Lu0/Z;->m1(Ls0/r;)Lu0/Z;

    move-result-object p1

    invoke-virtual {p1}, Lu0/Z;->e1()V

    invoke-virtual {p0, p1}, Lu0/Z;->R0(Lu0/Z;)Lu0/Z;

    move-result-object v0

    :goto_0
    if-eq p1, v0, :cond_1

    const/4 v1, 0x1

    invoke-virtual {p1, p2, p3, v1}, Lu0/Z;->n1(JZ)J

    move-result-wide p2

    iget-object p1, p1, Lu0/Z;->q:Lu0/Z;

    invoke-static {p1}, LE2/l;->b(Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    invoke-virtual {p0, v0, p2, p3}, Lu0/Z;->K0(Lu0/Z;J)J

    move-result-wide p1

    return-wide p1
.end method

.method public final e(J)J
    .locals 3

    invoke-virtual {p0}, Lu0/Z;->V0()LV/p;

    move-result-object v0

    iget-boolean v0, v0, LV/p;->p:Z

    if-eqz v0, :cond_0

    invoke-static {p0}, Ls0/W;->g(Ls0/r;)Ls0/r;

    move-result-object v0

    iget-object v1, p0, Lu0/Z;->o:Lu0/D;

    invoke-static {v1}, Lu0/G;->a(Lu0/D;)Lu0/f0;

    move-result-object v1

    check-cast v1, Lv0/t;

    invoke-virtual {v1}, Lv0/t;->C()V

    iget-object v1, v1, Lv0/t;->P:[F

    invoke-static {p1, p2, v1}, Lc0/D;->b(J[F)J

    move-result-wide p1

    const-wide/16 v1, 0x0

    invoke-interface {v0, v1, v2}, Ls0/r;->a0(J)J

    move-result-wide v1

    invoke-static {p1, p2, v1, v2}, Lb0/c;->g(JJ)J

    move-result-wide p1

    invoke-virtual {p0, v0, p1, p2}, Lu0/Z;->d1(Ls0/r;J)J

    move-result-wide p1

    return-wide p1

    :cond_0
    const-string p1, "LayoutCoordinate operations are only valid when isAttached is true"

    invoke-static {p1}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final e1()V
    .locals 5

    iget-object v0, p0, Lu0/Z;->o:Lu0/D;

    iget-object v0, v0, Lu0/D;->z:Lu0/K;

    iget-object v1, v0, Lu0/K;->a:Lu0/D;

    iget-object v1, v1, Lu0/D;->z:Lu0/K;

    iget v1, v1, Lu0/K;->c:I

    const/4 v2, 0x3

    const/4 v3, 0x4

    const/4 v4, 0x1

    if-eq v1, v2, :cond_0

    if-ne v1, v3, :cond_2

    :cond_0
    iget-object v2, v0, Lu0/K;->r:Lu0/J;

    iget-boolean v2, v2, Lu0/J;->y:Z

    if-eqz v2, :cond_1

    invoke-virtual {v0, v4}, Lu0/K;->e(Z)V

    goto :goto_0

    :cond_1
    invoke-virtual {v0, v4}, Lu0/K;->d(Z)V

    :cond_2
    :goto_0
    if-ne v1, v3, :cond_4

    iget-object v1, v0, Lu0/K;->s:Lu0/I;

    if-eqz v1, :cond_3

    iget-boolean v1, v1, Lu0/I;->v:Z

    if-ne v1, v4, :cond_3

    invoke-virtual {v0, v4}, Lu0/K;->g(Z)V

    goto :goto_1

    :cond_3
    invoke-virtual {v0, v4}, Lu0/K;->f(Z)V

    :cond_4
    :goto_1
    return-void
.end method

.method public final f1()V
    .locals 13

    const/16 v0, 0x80

    invoke-static {v0}, Lu0/a0;->h(I)Z

    move-result v1

    invoke-virtual {p0, v1}, Lu0/Z;->X0(Z)LV/p;

    move-result-object v1

    if-eqz v1, :cond_c

    iget-object v1, v1, LV/p;->d:LV/p;

    iget v1, v1, LV/p;->g:I

    and-int/2addr v1, v0

    if-eqz v1, :cond_c

    invoke-static {}, LT/u;->c()LT/i;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v1}, LT/i;->f()LD2/c;

    move-result-object v3

    goto :goto_0

    :cond_0
    move-object v3, v2

    :goto_0
    invoke-static {v1}, LT/u;->d(LT/i;)LT/i;

    move-result-object v4

    :try_start_0
    invoke-static {v0}, Lu0/a0;->h(I)Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-virtual {p0}, Lu0/Z;->V0()LV/p;

    move-result-object v6

    goto :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_8

    :cond_1
    invoke-virtual {p0}, Lu0/Z;->V0()LV/p;

    move-result-object v6

    iget-object v6, v6, LV/p;->h:LV/p;

    if-nez v6, :cond_2

    goto/16 :goto_7

    :cond_2
    :goto_1
    invoke-virtual {p0, v5}, Lu0/Z;->X0(Z)LV/p;

    move-result-object v5

    :goto_2
    if-eqz v5, :cond_b

    iget v7, v5, LV/p;->g:I

    and-int/2addr v7, v0

    if-eqz v7, :cond_b

    iget v7, v5, LV/p;->f:I

    and-int/2addr v7, v0

    if-eqz v7, :cond_a

    move-object v8, v2

    move-object v7, v5

    :goto_3
    if-eqz v7, :cond_a

    instance-of v9, v7, Lu0/v;

    if-eqz v9, :cond_3

    check-cast v7, Lu0/v;

    iget-wide v9, p0, Ls0/Q;->f:J

    invoke-interface {v7, v9, v10}, Lu0/v;->v(J)V

    goto :goto_6

    :cond_3
    iget v9, v7, LV/p;->f:I

    and-int/2addr v9, v0

    if-eqz v9, :cond_9

    instance-of v9, v7, Lu0/n;

    if-eqz v9, :cond_9

    move-object v9, v7

    check-cast v9, Lu0/n;

    iget-object v9, v9, Lu0/n;->r:LV/p;

    const/4 v10, 0x0

    :goto_4
    const/4 v11, 0x1

    if-eqz v9, :cond_8

    iget v12, v9, LV/p;->f:I

    and-int/2addr v12, v0

    if-eqz v12, :cond_7

    add-int/lit8 v10, v10, 0x1

    if-ne v10, v11, :cond_4

    move-object v7, v9

    goto :goto_5

    :cond_4
    if-nez v8, :cond_5

    new-instance v8, LL/d;

    const/16 v11, 0x10

    new-array v11, v11, [LV/p;

    invoke-direct {v8, v11}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_5
    if-eqz v7, :cond_6

    invoke-virtual {v8, v7}, LL/d;->c(Ljava/lang/Object;)V

    move-object v7, v2

    :cond_6
    invoke-virtual {v8, v9}, LL/d;->c(Ljava/lang/Object;)V

    :cond_7
    :goto_5
    iget-object v9, v9, LV/p;->i:LV/p;

    goto :goto_4

    :cond_8
    if-ne v10, v11, :cond_9

    goto :goto_3

    :cond_9
    :goto_6
    invoke-static {v8}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object v7

    goto :goto_3

    :cond_a
    if-eq v5, v6, :cond_b

    iget-object v5, v5, LV/p;->i:LV/p;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :cond_b
    :goto_7
    invoke-static {v1, v4, v3}, LT/u;->f(LT/i;LT/i;LD2/c;)V

    goto :goto_9

    :goto_8
    invoke-static {v1, v4, v3}, LT/u;->f(LT/i;LT/i;LD2/c;)V

    throw v0

    :cond_c
    :goto_9
    return-void
.end method

.method public final g1()V
    .locals 10

    const/16 v0, 0x80

    invoke-static {v0}, Lu0/a0;->h(I)Z

    move-result v1

    invoke-virtual {p0}, Lu0/Z;->V0()LV/p;

    move-result-object v2

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v2, v2, LV/p;->h:LV/p;

    if-nez v2, :cond_1

    goto/16 :goto_6

    :cond_1
    :goto_0
    invoke-virtual {p0, v1}, Lu0/Z;->X0(Z)LV/p;

    move-result-object v1

    :goto_1
    if-eqz v1, :cond_a

    iget v3, v1, LV/p;->g:I

    and-int/2addr v3, v0

    if-eqz v3, :cond_a

    iget v3, v1, LV/p;->f:I

    and-int/2addr v3, v0

    if-eqz v3, :cond_9

    const/4 v3, 0x0

    move-object v4, v1

    move-object v5, v3

    :goto_2
    if-eqz v4, :cond_9

    instance-of v6, v4, Lu0/v;

    if-eqz v6, :cond_2

    check-cast v4, Lu0/v;

    invoke-interface {v4, p0}, Lu0/v;->K(Ls0/r;)V

    goto :goto_5

    :cond_2
    iget v6, v4, LV/p;->f:I

    and-int/2addr v6, v0

    if-eqz v6, :cond_8

    instance-of v6, v4, Lu0/n;

    if-eqz v6, :cond_8

    move-object v6, v4

    check-cast v6, Lu0/n;

    iget-object v6, v6, Lu0/n;->r:LV/p;

    const/4 v7, 0x0

    :goto_3
    const/4 v8, 0x1

    if-eqz v6, :cond_7

    iget v9, v6, LV/p;->f:I

    and-int/2addr v9, v0

    if-eqz v9, :cond_6

    add-int/lit8 v7, v7, 0x1

    if-ne v7, v8, :cond_3

    move-object v4, v6

    goto :goto_4

    :cond_3
    if-nez v5, :cond_4

    new-instance v5, LL/d;

    const/16 v8, 0x10

    new-array v8, v8, [LV/p;

    invoke-direct {v5, v8}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_4
    if-eqz v4, :cond_5

    invoke-virtual {v5, v4}, LL/d;->c(Ljava/lang/Object;)V

    move-object v4, v3

    :cond_5
    invoke-virtual {v5, v6}, LL/d;->c(Ljava/lang/Object;)V

    :cond_6
    :goto_4
    iget-object v6, v6, LV/p;->i:LV/p;

    goto :goto_3

    :cond_7
    if-ne v7, v8, :cond_8

    goto :goto_2

    :cond_8
    :goto_5
    invoke-static {v5}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object v4

    goto :goto_2

    :cond_9
    if-eq v1, v2, :cond_a

    iget-object v1, v1, LV/p;->i:LV/p;

    goto :goto_1

    :cond_a
    :goto_6
    return-void
.end method

.method public final getLayoutDirection()LP0/k;
    .locals 1

    iget-object v0, p0, Lu0/Z;->o:Lu0/D;

    iget-object v0, v0, Lu0/D;->u:LP0/k;

    return-object v0
.end method

.method public final h(Ls0/r;J)J
    .locals 0

    invoke-virtual {p0, p1, p2, p3}, Lu0/Z;->d1(Ls0/r;J)J

    move-result-wide p1

    return-wide p1
.end method

.method public abstract h1(Lc0/r;Lf0/b;)V
.end method

.method public final i(J)J
    .locals 1

    invoke-virtual {p0, p1, p2}, Lu0/Z;->a0(J)J

    move-result-wide p1

    iget-object v0, p0, Lu0/Z;->o:Lu0/D;

    invoke-static {v0}, Lu0/G;->a(Lu0/D;)Lu0/f0;

    move-result-object v0

    check-cast v0, Lv0/t;

    invoke-virtual {v0}, Lv0/t;->C()V

    iget-object v0, v0, Lv0/t;->O:[F

    invoke-static {p1, p2, v0}, Lc0/D;->b(J[F)J

    move-result-wide p1

    return-wide p1
.end method

.method public final i1(JFLD2/c;)V
    .locals 2

    const/4 v0, 0x0

    invoke-virtual {p0, p4, v0}, Lu0/Z;->q1(LD2/c;Z)V

    iget-wide v0, p0, Lu0/Z;->z:J

    invoke-static {v0, v1, p1, p2}, LP0/h;->a(JJ)Z

    move-result p4

    if-nez p4, :cond_2

    iput-wide p1, p0, Lu0/Z;->z:J

    iget-object p4, p0, Lu0/Z;->o:Lu0/D;

    iget-object v0, p4, Lu0/D;->z:Lu0/K;

    iget-object v0, v0, Lu0/K;->r:Lu0/J;

    invoke-virtual {v0}, Lu0/J;->A0()V

    iget-object v0, p0, Lu0/Z;->G:Lu0/e0;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1, p2}, Lu0/e0;->h(J)V

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lu0/Z;->q:Lu0/Z;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lu0/Z;->b1()V

    :cond_1
    :goto_0
    invoke-static {p0}, Lu0/N;->H0(Lu0/Z;)V

    iget-object p1, p4, Lu0/D;->l:Lv0/t;

    if-eqz p1, :cond_2

    invoke-virtual {p1, p4}, Lv0/t;->y(Lu0/D;)V

    :cond_2
    iput p3, p0, Lu0/Z;->A:F

    iget-boolean p1, p0, Lu0/N;->k:Z

    if-nez p1, :cond_3

    invoke-virtual {p0}, Lu0/Z;->E0()Ls0/I;

    move-result-object p1

    new-instance p2, Lu0/j0;

    invoke-direct {p2, p1, p0}, Lu0/j0;-><init>(Ls0/I;Lu0/N;)V

    invoke-virtual {p0, p2}, Lu0/N;->y0(Lu0/j0;)V

    :cond_3
    return-void
.end method

.method public final j()Ljava/lang/Object;
    .locals 10

    iget-object v0, p0, Lu0/Z;->o:Lu0/D;

    iget-object v1, v0, Lu0/D;->y:LJ/t;

    const/16 v2, 0x40

    invoke-virtual {v1, v2}, LJ/t;->f(I)Z

    move-result v1

    const/4 v3, 0x0

    if-eqz v1, :cond_9

    invoke-virtual {p0}, Lu0/Z;->V0()LV/p;

    iget-object v0, v0, Lu0/D;->y:LJ/t;

    iget-object v0, v0, LJ/t;->e:Ljava/lang/Object;

    check-cast v0, Lu0/n0;

    move-object v1, v3

    :goto_0
    if-eqz v0, :cond_8

    iget v4, v0, LV/p;->f:I

    and-int/2addr v4, v2

    if-eqz v4, :cond_7

    move-object v4, v0

    move-object v5, v3

    :goto_1
    if-eqz v4, :cond_7

    instance-of v6, v4, Lu0/i0;

    if-eqz v6, :cond_0

    check-cast v4, Lu0/i0;

    invoke-interface {v4, v1}, Lu0/i0;->m0(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    goto :goto_4

    :cond_0
    iget v6, v4, LV/p;->f:I

    and-int/2addr v6, v2

    if-eqz v6, :cond_6

    instance-of v6, v4, Lu0/n;

    if-eqz v6, :cond_6

    move-object v6, v4

    check-cast v6, Lu0/n;

    iget-object v6, v6, Lu0/n;->r:LV/p;

    const/4 v7, 0x0

    :goto_2
    const/4 v8, 0x1

    if-eqz v6, :cond_5

    iget v9, v6, LV/p;->f:I

    and-int/2addr v9, v2

    if-eqz v9, :cond_4

    add-int/lit8 v7, v7, 0x1

    if-ne v7, v8, :cond_1

    move-object v4, v6

    goto :goto_3

    :cond_1
    if-nez v5, :cond_2

    new-instance v5, LL/d;

    const/16 v8, 0x10

    new-array v8, v8, [LV/p;

    invoke-direct {v5, v8}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_2
    if-eqz v4, :cond_3

    invoke-virtual {v5, v4}, LL/d;->c(Ljava/lang/Object;)V

    move-object v4, v3

    :cond_3
    invoke-virtual {v5, v6}, LL/d;->c(Ljava/lang/Object;)V

    :cond_4
    :goto_3
    iget-object v6, v6, LV/p;->i:LV/p;

    goto :goto_2

    :cond_5
    if-ne v7, v8, :cond_6

    goto :goto_1

    :cond_6
    :goto_4
    invoke-static {v5}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object v4

    goto :goto_1

    :cond_7
    iget-object v0, v0, LV/p;->h:LV/p;

    goto :goto_0

    :cond_8
    return-object v1

    :cond_9
    return-object v3
.end method

.method public final j1(Lb0/b;ZZ)V
    .locals 10

    iget-object v0, p0, Lu0/Z;->G:Lu0/e0;

    const-wide v1, 0xffffffffL

    const/16 v3, 0x20

    if-eqz v0, :cond_3

    iget-boolean v4, p0, Lu0/Z;->s:Z

    if-eqz v4, :cond_2

    if-eqz p3, :cond_0

    invoke-virtual {p0}, Lu0/Z;->U0()J

    move-result-wide p2

    invoke-static {p2, p3}, Lb0/f;->e(J)F

    move-result v4

    const/high16 v5, 0x40000000    # 2.0f

    div-float/2addr v4, v5

    invoke-static {p2, p3}, Lb0/f;->b(J)F

    move-result p2

    div-float/2addr p2, v5

    neg-float p3, v4

    neg-float v5, p2

    iget-wide v6, p0, Ls0/Q;->f:J

    shr-long v8, v6, v3

    long-to-int v8, v8

    int-to-float v8, v8

    add-float/2addr v8, v4

    and-long/2addr v6, v1

    long-to-int v4, v6

    int-to-float v4, v4

    add-float/2addr v4, p2

    invoke-virtual {p1, p3, v5, v8, v4}, Lb0/b;->a(FFFF)V

    goto :goto_0

    :cond_0
    if-eqz p2, :cond_1

    iget-wide p2, p0, Ls0/Q;->f:J

    shr-long v4, p2, v3

    long-to-int v4, v4

    int-to-float v4, v4

    and-long/2addr p2, v1

    long-to-int p2, p2

    int-to-float p2, p2

    const/4 p3, 0x0

    invoke-virtual {p1, p3, p3, v4, p2}, Lb0/b;->a(FFFF)V

    :cond_1
    :goto_0
    invoke-virtual {p1}, Lb0/b;->b()Z

    move-result p2

    if-eqz p2, :cond_2

    return-void

    :cond_2
    const/4 p2, 0x0

    invoke-interface {v0, p1, p2}, Lu0/e0;->k(Lb0/b;Z)V

    :cond_3
    iget-wide p2, p0, Lu0/Z;->z:J

    shr-long v3, p2, v3

    long-to-int v0, v3

    iget v3, p1, Lb0/b;->a:F

    int-to-float v0, v0

    add-float/2addr v3, v0

    iput v3, p1, Lb0/b;->a:F

    iget v3, p1, Lb0/b;->c:F

    add-float/2addr v3, v0

    iput v3, p1, Lb0/b;->c:F

    and-long/2addr p2, v1

    long-to-int p2, p2

    iget p3, p1, Lb0/b;->b:F

    int-to-float p2, p2

    add-float/2addr p3, p2

    iput p3, p1, Lb0/b;->b:F

    iget p3, p1, Lb0/b;->d:F

    add-float/2addr p3, p2

    iput p3, p1, Lb0/b;->d:F

    return-void
.end method

.method public final k()Ls0/r;
    .locals 1

    invoke-virtual {p0}, Lu0/Z;->V0()LV/p;

    move-result-object v0

    iget-boolean v0, v0, LV/p;->p:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lu0/Z;->e1()V

    iget-object v0, p0, Lu0/Z;->o:Lu0/D;

    iget-object v0, v0, Lu0/D;->y:LJ/t;

    iget-object v0, v0, LJ/t;->d:Ljava/lang/Object;

    check-cast v0, Lu0/Z;

    iget-object v0, v0, Lu0/Z;->q:Lu0/Z;

    return-object v0

    :cond_0
    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    invoke-static {v0}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final k0(Ls0/r;[F)V
    .locals 1

    invoke-static {p1}, Lu0/Z;->m1(Ls0/r;)Lu0/Z;

    move-result-object p1

    invoke-virtual {p1}, Lu0/Z;->e1()V

    invoke-virtual {p0, p1}, Lu0/Z;->R0(Lu0/Z;)Lu0/Z;

    move-result-object v0

    invoke-static {p2}, Lc0/D;->d([F)V

    invoke-virtual {p1, v0, p2}, Lu0/Z;->p1(Lu0/Z;[F)V

    invoke-virtual {p0, v0, p2}, Lu0/Z;->o1(Lu0/Z;[F)V

    return-void
.end method

.method public final k1(Ls0/I;)V
    .locals 12

    iget-object v0, p0, Lu0/Z;->x:Ls0/I;

    if-eq p1, v0, :cond_13

    iput-object p1, p0, Lu0/Z;->x:Ls0/I;

    iget-object v1, p0, Lu0/Z;->o:Lu0/D;

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ls0/I;->k()I

    move-result v2

    invoke-interface {v0}, Ls0/I;->k()I

    move-result v3

    if-ne v2, v3, :cond_0

    invoke-interface {p1}, Ls0/I;->d()I

    move-result v2

    invoke-interface {v0}, Ls0/I;->d()I

    move-result v0

    if-eq v2, v0, :cond_f

    :cond_0
    invoke-interface {p1}, Ls0/I;->k()I

    move-result v0

    invoke-interface {p1}, Ls0/I;->d()I

    move-result v2

    iget-object v3, p0, Lu0/Z;->G:Lu0/e0;

    if-eqz v3, :cond_1

    invoke-static {v0, v2}, Lp3/d;->f(II)J

    move-result-wide v4

    invoke-interface {v3, v4, v5}, Lu0/e0;->c(J)V

    goto :goto_0

    :cond_1
    invoke-virtual {v1}, Lu0/D;->E()Z

    move-result v3

    if-eqz v3, :cond_2

    iget-object v3, p0, Lu0/Z;->q:Lu0/Z;

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Lu0/Z;->b1()V

    :cond_2
    :goto_0
    invoke-static {v0, v2}, Lp3/d;->f(II)J

    move-result-wide v2

    invoke-virtual {p0, v2, v3}, Ls0/Q;->t0(J)V

    iget-object v0, p0, Lu0/Z;->t:LD2/c;

    const/4 v2, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {p0, v2}, Lu0/Z;->r1(Z)V

    :cond_3
    const/4 v0, 0x4

    invoke-static {v0}, Lu0/a0;->h(I)Z

    move-result v3

    invoke-virtual {p0}, Lu0/Z;->V0()LV/p;

    move-result-object v4

    if-eqz v3, :cond_4

    goto :goto_1

    :cond_4
    iget-object v4, v4, LV/p;->h:LV/p;

    if-nez v4, :cond_5

    goto/16 :goto_7

    :cond_5
    :goto_1
    invoke-virtual {p0, v3}, Lu0/Z;->X0(Z)LV/p;

    move-result-object v3

    :goto_2
    if-eqz v3, :cond_e

    iget v5, v3, LV/p;->g:I

    and-int/2addr v5, v0

    if-eqz v5, :cond_e

    iget v5, v3, LV/p;->f:I

    and-int/2addr v5, v0

    if-eqz v5, :cond_d

    const/4 v5, 0x0

    move-object v6, v3

    move-object v7, v5

    :goto_3
    if-eqz v6, :cond_d

    instance-of v8, v6, Lu0/o;

    if-eqz v8, :cond_6

    check-cast v6, Lu0/o;

    invoke-interface {v6}, Lu0/o;->n0()V

    goto :goto_6

    :cond_6
    iget v8, v6, LV/p;->f:I

    and-int/2addr v8, v0

    if-eqz v8, :cond_c

    instance-of v8, v6, Lu0/n;

    if-eqz v8, :cond_c

    move-object v8, v6

    check-cast v8, Lu0/n;

    iget-object v8, v8, Lu0/n;->r:LV/p;

    move v9, v2

    :goto_4
    const/4 v10, 0x1

    if-eqz v8, :cond_b

    iget v11, v8, LV/p;->f:I

    and-int/2addr v11, v0

    if-eqz v11, :cond_a

    add-int/lit8 v9, v9, 0x1

    if-ne v9, v10, :cond_7

    move-object v6, v8

    goto :goto_5

    :cond_7
    if-nez v7, :cond_8

    new-instance v7, LL/d;

    const/16 v10, 0x10

    new-array v10, v10, [LV/p;

    invoke-direct {v7, v10}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_8
    if-eqz v6, :cond_9

    invoke-virtual {v7, v6}, LL/d;->c(Ljava/lang/Object;)V

    move-object v6, v5

    :cond_9
    invoke-virtual {v7, v8}, LL/d;->c(Ljava/lang/Object;)V

    :cond_a
    :goto_5
    iget-object v8, v8, LV/p;->i:LV/p;

    goto :goto_4

    :cond_b
    if-ne v9, v10, :cond_c

    goto :goto_3

    :cond_c
    :goto_6
    invoke-static {v7}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object v6

    goto :goto_3

    :cond_d
    if-eq v3, v4, :cond_e

    iget-object v3, v3, LV/p;->i:LV/p;

    goto :goto_2

    :cond_e
    :goto_7
    iget-object v0, v1, Lu0/D;->l:Lv0/t;

    if-eqz v0, :cond_f

    invoke-virtual {v0, v1}, Lv0/t;->y(Lu0/D;)V

    :cond_f
    iget-object v0, p0, Lu0/Z;->y:Ljava/util/LinkedHashMap;

    if-eqz v0, :cond_10

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_11

    :cond_10
    invoke-interface {p1}, Ls0/I;->l()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_13

    :cond_11
    invoke-interface {p1}, Ls0/I;->l()Ljava/util/Map;

    move-result-object v0

    iget-object v2, p0, Lu0/Z;->y:Ljava/util/LinkedHashMap;

    invoke-static {v0, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_13

    iget-object v0, v1, Lu0/D;->z:Lu0/K;

    iget-object v0, v0, Lu0/K;->r:Lu0/J;

    iget-object v0, v0, Lu0/J;->v:Lu0/E;

    invoke-virtual {v0}, Lu0/E;->f()V

    iget-object v0, p0, Lu0/Z;->y:Ljava/util/LinkedHashMap;

    if-nez v0, :cond_12

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lu0/Z;->y:Ljava/util/LinkedHashMap;

    :cond_12
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    invoke-interface {p1}, Ls0/I;->l()Ljava/util/Map;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    :cond_13
    return-void
.end method

.method public final l1(LV/p;Lu0/d;JLu0/r;ZZF)V
    .locals 16

    move-object/from16 v11, p1

    move-object/from16 v12, p5

    move/from16 v13, p7

    move/from16 v14, p8

    if-nez v11, :cond_0

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-wide/from16 v2, p3

    move-object/from16 v4, p5

    move/from16 v5, p6

    move/from16 v6, p7

    invoke-virtual/range {v0 .. v6}, Lu0/Z;->a1(Lu0/d;JLu0/r;ZZ)V

    goto/16 :goto_4

    :cond_0
    move-object/from16 v3, p2

    iget v0, v3, Lu0/d;->d:I

    packed-switch v0, :pswitch_data_0

    const/4 v0, 0x0

    goto :goto_3

    :pswitch_0
    const/4 v0, 0x0

    move-object v2, v0

    move-object v1, v11

    :goto_0
    const/4 v4, 0x0

    if-eqz v1, :cond_8

    instance-of v5, v1, Lu0/k0;

    const/4 v6, 0x1

    if-eqz v5, :cond_1

    check-cast v1, Lu0/k0;

    invoke-interface {v1}, Lu0/k0;->q0()Z

    move-result v1

    if-eqz v1, :cond_7

    move v0, v6

    goto :goto_3

    :cond_1
    iget v5, v1, LV/p;->f:I

    const/16 v7, 0x10

    and-int/2addr v5, v7

    if-eqz v5, :cond_7

    instance-of v5, v1, Lu0/n;

    if-eqz v5, :cond_7

    move-object v5, v1

    check-cast v5, Lu0/n;

    iget-object v5, v5, Lu0/n;->r:LV/p;

    :goto_1
    if-eqz v5, :cond_6

    iget v8, v5, LV/p;->f:I

    and-int/2addr v8, v7

    if-eqz v8, :cond_5

    add-int/lit8 v4, v4, 0x1

    if-ne v4, v6, :cond_2

    move-object v1, v5

    goto :goto_2

    :cond_2
    if-nez v2, :cond_3

    new-instance v2, LL/d;

    new-array v8, v7, [LV/p;

    invoke-direct {v2, v8}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_3
    if-eqz v1, :cond_4

    invoke-virtual {v2, v1}, LL/d;->c(Ljava/lang/Object;)V

    move-object v1, v0

    :cond_4
    invoke-virtual {v2, v5}, LL/d;->c(Ljava/lang/Object;)V

    :cond_5
    :goto_2
    iget-object v5, v5, LV/p;->i:LV/p;

    goto :goto_1

    :cond_6
    if-ne v4, v6, :cond_7

    goto :goto_0

    :cond_7
    invoke-static {v2}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object v1

    goto :goto_0

    :cond_8
    move v0, v4

    :goto_3
    if-eqz v0, :cond_b

    new-instance v15, Lu0/Y;

    const/4 v10, 0x1

    move-object v0, v15

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-wide/from16 v4, p3

    move-object/from16 v6, p5

    move/from16 v7, p6

    move/from16 v8, p7

    move/from16 v9, p8

    invoke-direct/range {v0 .. v10}, Lu0/Y;-><init>(Lu0/Z;LV/p;Lu0/d;JLu0/r;ZZFI)V

    iget v0, v12, Lu0/r;->f:I

    invoke-static/range {p5 .. p5}, Lr2/m;->t(Ljava/util/List;)I

    move-result v1

    if-ne v0, v1, :cond_9

    invoke-virtual {v12, v11, v14, v13, v15}, Lu0/r;->g(LV/p;FZLD2/a;)V

    iget v0, v12, Lu0/r;->f:I

    add-int/lit8 v0, v0, 0x1

    invoke-static/range {p5 .. p5}, Lr2/m;->t(Ljava/util/List;)I

    move-result v1

    if-ne v0, v1, :cond_c

    invoke-virtual/range {p5 .. p5}, Lu0/r;->h()V

    goto :goto_4

    :cond_9
    invoke-virtual/range {p5 .. p5}, Lu0/r;->a()J

    move-result-wide v0

    iget v2, v12, Lu0/r;->f:I

    invoke-static/range {p5 .. p5}, Lr2/m;->t(Ljava/util/List;)I

    move-result v3

    iput v3, v12, Lu0/r;->f:I

    invoke-virtual {v12, v11, v14, v13, v15}, Lu0/r;->g(LV/p;FZLD2/a;)V

    iget v3, v12, Lu0/r;->f:I

    add-int/lit8 v3, v3, 0x1

    invoke-static/range {p5 .. p5}, Lr2/m;->t(Ljava/util/List;)I

    move-result v4

    if-ge v3, v4, :cond_a

    invoke-virtual/range {p5 .. p5}, Lu0/r;->a()J

    move-result-wide v3

    invoke-static {v0, v1, v3, v4}, Lu0/f;->h(JJ)I

    move-result v0

    if-lez v0, :cond_a

    iget v0, v12, Lu0/r;->f:I

    add-int/lit8 v0, v0, 0x1

    add-int/lit8 v1, v2, 0x1

    iget-object v3, v12, Lu0/r;->d:[Ljava/lang/Object;

    iget v4, v12, Lu0/r;->g:I

    invoke-static {v1, v0, v4, v3, v3}, Lr2/k;->y(III[Ljava/lang/Object;[Ljava/lang/Object;)V

    iget-object v3, v12, Lu0/r;->e:[J

    iget v4, v12, Lu0/r;->g:I

    sub-int/2addr v4, v0

    invoke-static {v3, v0, v3, v1, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget v0, v12, Lu0/r;->g:I

    add-int/2addr v0, v2

    iget v1, v12, Lu0/r;->f:I

    sub-int/2addr v0, v1

    add-int/lit8 v0, v0, -0x1

    iput v0, v12, Lu0/r;->f:I

    :cond_a
    invoke-virtual/range {p5 .. p5}, Lu0/r;->h()V

    iput v2, v12, Lu0/r;->f:I

    goto :goto_4

    :cond_b
    invoke-virtual/range {p2 .. p2}, Lu0/d;->a()I

    move-result v0

    invoke-static {v11, v0}, Lu0/f;->e(Lu0/m;I)LV/p;

    move-result-object v1

    move-object/from16 v0, p0

    move-object/from16 v2, p2

    move-wide/from16 v3, p3

    move-object/from16 v5, p5

    move/from16 v6, p6

    move/from16 v7, p7

    move/from16 v8, p8

    invoke-virtual/range {v0 .. v8}, Lu0/Z;->l1(LV/p;Lu0/d;JLu0/r;ZZF)V

    :cond_c
    :goto_4
    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public final n1(JZ)J
    .locals 4

    iget-object v0, p0, Lu0/Z;->G:Lu0/e0;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    invoke-interface {v0, p1, p2, v1}, Lu0/e0;->b(JZ)J

    move-result-wide p1

    :cond_0
    if-nez p3, :cond_1

    iget-boolean p3, p0, Lu0/N;->i:Z

    if-eqz p3, :cond_1

    goto :goto_0

    :cond_1
    iget-wide v0, p0, Lu0/Z;->z:J

    invoke-static {p1, p2}, Lb0/c;->d(J)F

    move-result p3

    const/16 v2, 0x20

    shr-long v2, v0, v2

    long-to-int v2, v2

    int-to-float v2, v2

    add-float/2addr p3, v2

    invoke-static {p1, p2}, Lb0/c;->e(J)F

    move-result p1

    const-wide v2, 0xffffffffL

    and-long/2addr v0, v2

    long-to-int p2, v0

    int-to-float p2, p2

    add-float/2addr p1, p2

    invoke-static {p3, p1}, La/a;->P(FF)J

    move-result-wide p1

    :goto_0
    return-wide p1
.end method

.method public final o1(Lu0/Z;[F)V
    .locals 5

    invoke-static {p1, p0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lu0/Z;->q:Lu0/Z;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v0, p1, p2}, Lu0/Z;->o1(Lu0/Z;[F)V

    iget-wide v0, p0, Lu0/Z;->z:J

    const-wide/16 v2, 0x0

    invoke-static {v0, v1, v2, v3}, LP0/h;->a(JJ)Z

    move-result p1

    if-nez p1, :cond_0

    sget-object p1, Lu0/Z;->J:[F

    invoke-static {p1}, Lc0/D;->d([F)V

    iget-wide v0, p0, Lu0/Z;->z:J

    const/16 v2, 0x20

    shr-long v2, v0, v2

    long-to-int v2, v2

    int-to-float v2, v2

    neg-float v2, v2

    const-wide v3, 0xffffffffL

    and-long/2addr v0, v3

    long-to-int v0, v0

    int-to-float v0, v0

    neg-float v0, v0

    invoke-static {p1, v2, v0}, Lc0/D;->i([FFF)V

    invoke-static {p2, p1}, Lc0/D;->g([F[F)V

    :cond_0
    iget-object p1, p0, Lu0/Z;->G:Lu0/e0;

    if-eqz p1, :cond_1

    invoke-interface {p1, p2}, Lu0/e0;->f([F)V

    :cond_1
    return-void
.end method

.method public final p()F
    .locals 1

    iget-object v0, p0, Lu0/Z;->o:Lu0/D;

    iget-object v0, v0, Lu0/D;->t:LP0/b;

    invoke-interface {v0}, LP0/b;->p()F

    move-result v0

    return v0
.end method

.method public final p1(Lu0/Z;[F)V
    .locals 7

    move-object v0, p0

    :goto_0
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    iget-object v1, v0, Lu0/Z;->G:Lu0/e0;

    if-eqz v1, :cond_0

    invoke-interface {v1, p2}, Lu0/e0;->d([F)V

    :cond_0
    iget-wide v1, v0, Lu0/Z;->z:J

    const-wide/16 v3, 0x0

    invoke-static {v1, v2, v3, v4}, LP0/h;->a(JJ)Z

    move-result v3

    if-nez v3, :cond_1

    sget-object v3, Lu0/Z;->J:[F

    invoke-static {v3}, Lc0/D;->d([F)V

    const/16 v4, 0x20

    shr-long v4, v1, v4

    long-to-int v4, v4

    int-to-float v4, v4

    const-wide v5, 0xffffffffL

    and-long/2addr v1, v5

    long-to-int v1, v1

    int-to-float v1, v1

    invoke-static {v3, v4, v1}, Lc0/D;->i([FFF)V

    invoke-static {p2, v3}, Lc0/D;->g([F[F)V

    :cond_1
    iget-object v0, v0, Lu0/Z;->q:Lu0/Z;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    return-void
.end method

.method public final q1(LD2/c;Z)V
    .locals 12

    const/4 v0, 0x0

    const/4 v1, 0x1

    iget-object v2, p0, Lu0/Z;->o:Lu0/D;

    if-nez p2, :cond_1

    iget-object p2, p0, Lu0/Z;->t:LD2/c;

    if-ne p2, p1, :cond_1

    iget-object p2, p0, Lu0/Z;->u:LP0/b;

    iget-object v3, v2, Lu0/D;->t:LP0/b;

    invoke-static {p2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    iget-object p2, p0, Lu0/Z;->v:LP0/k;

    iget-object v3, v2, Lu0/D;->u:LP0/k;

    if-eq p2, v3, :cond_0

    goto :goto_0

    :cond_0
    move p2, v0

    goto :goto_1

    :cond_1
    :goto_0
    move p2, v1

    :goto_1
    iget-object v3, v2, Lu0/D;->t:LP0/b;

    iput-object v3, p0, Lu0/Z;->u:LP0/b;

    iget-object v3, v2, Lu0/D;->u:LP0/k;

    iput-object v3, p0, Lu0/Z;->v:LP0/k;

    invoke-virtual {v2}, Lu0/D;->D()Z

    move-result v3

    const/4 v4, 0x0

    iget-object v11, p0, Lu0/Z;->E:Lp/K;

    if-eqz v3, :cond_d

    if-eqz p1, :cond_d

    iput-object p1, p0, Lu0/Z;->t:LD2/c;

    iget-object p1, p0, Lu0/Z;->G:Lu0/e0;

    if-nez p1, :cond_c

    invoke-static {v2}, Lu0/G;->a(Lu0/D;)Lu0/f0;

    move-result-object p1

    move-object v8, p1

    check-cast v8, Lv0/t;

    iget-object v9, p0, Lu0/Z;->D:LD0/a;

    :cond_2
    iget-object p1, v8, Lv0/t;->r0:LA/A;

    iget-object p2, p1, LA/A;->f:Ljava/lang/Object;

    check-cast p2, Ljava/lang/ref/ReferenceQueue;

    invoke-virtual {p2}, Ljava/lang/ref/ReferenceQueue;->poll()Ljava/lang/ref/Reference;

    move-result-object p2

    iget-object p1, p1, LA/A;->e:Ljava/lang/Object;

    check-cast p1, LL/d;

    if-eqz p2, :cond_3

    invoke-virtual {p1, p2}, LL/d;->n(Ljava/lang/Object;)Z

    :cond_3
    if-nez p2, :cond_2

    :cond_4
    invoke-virtual {p1}, LL/d;->m()Z

    move-result p2

    if-eqz p2, :cond_5

    iget p2, p1, LL/d;->f:I

    add-int/lit8 p2, p2, -0x1

    invoke-virtual {p1, p2}, LL/d;->o(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/ref/Reference;

    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p2

    if-eqz p2, :cond_4

    goto :goto_2

    :cond_5
    const/4 p2, 0x0

    :goto_2
    check-cast p2, Lu0/e0;

    if-eqz p2, :cond_6

    invoke-interface {p2, v9, v11}, Lu0/e0;->j(LD0/a;Lp/K;)V

    goto/16 :goto_4

    :cond_6
    invoke-virtual {v8}, Landroid/view/View;->isHardwareAccelerated()Z

    move-result p1

    if-eqz p1, :cond_7

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p2, 0x1c

    if-eq p1, p2, :cond_7

    new-instance p2, Lv0/o0;

    invoke-virtual {v8}, Lv0/t;->getGraphicsContext()Lc0/z;

    move-result-object p1

    invoke-interface {p1}, Lc0/z;->b()Lf0/b;

    move-result-object v6

    invoke-virtual {v8}, Lv0/t;->getGraphicsContext()Lc0/z;

    move-result-object v7

    move-object v5, p2

    move-object v10, v11

    invoke-direct/range {v5 .. v10}, Lv0/o0;-><init>(Lf0/b;Lc0/z;Lv0/t;LD0/a;Lp/K;)V

    goto :goto_4

    :cond_7
    invoke-virtual {v8}, Landroid/view/View;->isHardwareAccelerated()Z

    move-result p1

    if-eqz p1, :cond_8

    iget-boolean p1, v8, Lv0/t;->T:Z

    if-eqz p1, :cond_8

    :try_start_0
    new-instance p2, Lv0/C0;

    invoke-direct {p2, v8, v9, v11}, Lv0/C0;-><init>(Lv0/t;LD0/a;Lp/K;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_4

    :catchall_0
    const/4 p1, 0x0

    iput-boolean p1, v8, Lv0/t;->T:Z

    :cond_8
    iget-object p1, v8, Lv0/t;->G:Lv0/l0;

    if-nez p1, :cond_b

    sget-boolean p1, Lv0/P0;->v:Z

    if-nez p1, :cond_9

    new-instance p1, Landroid/view/View;

    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-direct {p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    invoke-static {p1}, Lv0/K;->w(Landroid/view/View;)V

    :cond_9
    sget-boolean p1, Lv0/P0;->w:Z

    if-eqz p1, :cond_a

    new-instance p1, Lv0/l0;

    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-direct {p1, p2}, Lv0/l0;-><init>(Landroid/content/Context;)V

    goto :goto_3

    :cond_a
    new-instance p1, Lv0/Q0;

    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-direct {p1, p2}, Lv0/l0;-><init>(Landroid/content/Context;)V

    :goto_3
    iput-object p1, v8, Lv0/t;->G:Lv0/l0;

    const/4 p2, -0x1

    invoke-virtual {v8, p1, p2}, Lv0/t;->addView(Landroid/view/View;I)V

    :cond_b
    new-instance p2, Lv0/P0;

    iget-object p1, v8, Lv0/t;->G:Lv0/l0;

    invoke-static {p1}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-direct {p2, v8, p1, v9, v11}, Lv0/P0;-><init>(Lv0/t;Lv0/l0;LD0/a;Lp/K;)V

    :goto_4
    iget-wide v3, p0, Ls0/Q;->f:J

    invoke-interface {p2, v3, v4}, Lu0/e0;->c(J)V

    iget-wide v3, p0, Lu0/Z;->z:J

    invoke-interface {p2, v3, v4}, Lu0/e0;->h(J)V

    iput-object p2, p0, Lu0/Z;->G:Lu0/e0;

    invoke-virtual {p0, v1}, Lu0/Z;->r1(Z)V

    iput-boolean v1, v2, Lu0/D;->C:Z

    invoke-virtual {v11}, Lp/K;->a()Ljava/lang/Object;

    goto :goto_5

    :cond_c
    if-eqz p2, :cond_f

    invoke-virtual {p0, v1}, Lu0/Z;->r1(Z)V

    goto :goto_5

    :cond_d
    iput-object v4, p0, Lu0/Z;->t:LD2/c;

    iget-object p1, p0, Lu0/Z;->G:Lu0/e0;

    if-eqz p1, :cond_e

    invoke-interface {p1}, Lu0/e0;->g()V

    iput-boolean v1, v2, Lu0/D;->C:Z

    invoke-virtual {v11}, Lp/K;->a()Ljava/lang/Object;

    invoke-virtual {p0}, Lu0/Z;->V0()LV/p;

    move-result-object p1

    iget-boolean p1, p1, LV/p;->p:Z

    if-eqz p1, :cond_e

    iget-object p1, v2, Lu0/D;->l:Lv0/t;

    if-eqz p1, :cond_e

    invoke-virtual {p1, v2}, Lv0/t;->y(Lu0/D;)V

    :cond_e
    iput-object v4, p0, Lu0/Z;->G:Lu0/e0;

    iput-boolean v0, p0, Lu0/Z;->F:Z

    :cond_f
    :goto_5
    return-void
.end method

.method public final r1(Z)V
    .locals 8

    iget-object v0, p0, Lu0/Z;->G:Lu0/e0;

    const/4 v1, 0x0

    if-eqz v0, :cond_6

    iget-object v2, p0, Lu0/Z;->t:LD2/c;

    if-eqz v2, :cond_5

    sget-object v3, Lu0/Z;->H:Lc0/M;

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-virtual {v3, v4}, Lc0/M;->j(F)V

    invoke-virtual {v3, v4}, Lc0/M;->k(F)V

    invoke-virtual {v3, v4}, Lc0/M;->c(F)V

    const/4 v4, 0x0

    invoke-virtual {v3, v4}, Lc0/M;->B(F)V

    invoke-virtual {v3, v4}, Lc0/M;->F(F)V

    invoke-virtual {v3, v4}, Lc0/M;->l(F)V

    sget-wide v5, Lc0/A;->a:J

    invoke-virtual {v3, v5, v6}, Lc0/M;->d(J)V

    invoke-virtual {v3, v5, v6}, Lc0/M;->v(J)V

    iget v5, v3, Lc0/M;->m:F

    cmpg-float v5, v5, v4

    if-nez v5, :cond_0

    goto :goto_0

    :cond_0
    iget v5, v3, Lc0/M;->d:I

    or-int/lit16 v5, v5, 0x100

    iput v5, v3, Lc0/M;->d:I

    iput v4, v3, Lc0/M;->m:F

    :goto_0
    iget v5, v3, Lc0/M;->n:F

    cmpg-float v5, v5, v4

    if-nez v5, :cond_1

    goto :goto_1

    :cond_1
    iget v5, v3, Lc0/M;->d:I

    or-int/lit16 v5, v5, 0x200

    iput v5, v3, Lc0/M;->d:I

    iput v4, v3, Lc0/M;->n:F

    :goto_1
    invoke-virtual {v3, v4}, Lc0/M;->i(F)V

    iget v4, v3, Lc0/M;->p:F

    const/high16 v5, 0x41000000    # 8.0f

    cmpg-float v4, v4, v5

    if-nez v4, :cond_2

    goto :goto_2

    :cond_2
    iget v4, v3, Lc0/M;->d:I

    or-int/lit16 v4, v4, 0x800

    iput v4, v3, Lc0/M;->d:I

    iput v5, v3, Lc0/M;->p:F

    :goto_2
    sget-wide v4, Lc0/U;->b:J

    invoke-virtual {v3, v4, v5}, Lc0/M;->z(J)V

    sget-object v4, Lc0/p;->a:LI0/E;

    invoke-virtual {v3, v4}, Lc0/M;->u(Lc0/P;)V

    const/4 v4, 0x0

    invoke-virtual {v3, v4}, Lc0/M;->e(Z)V

    invoke-virtual {v3, v1}, Lc0/M;->h(Lc0/K;)V

    iget v5, v3, Lc0/M;->t:I

    invoke-static {v5, v4}, Lc0/p;->p(II)Z

    move-result v5

    if-nez v5, :cond_3

    iget v5, v3, Lc0/M;->d:I

    const v6, 0x8000

    or-int/2addr v5, v6

    iput v5, v3, Lc0/M;->d:I

    iput v4, v3, Lc0/M;->t:I

    :cond_3
    const-wide v5, 0x7fc000007fc00000L    # 2.247117487993712E307

    iput-wide v5, v3, Lc0/M;->u:J

    iput-object v1, v3, Lc0/M;->y:Lc0/H;

    iput v4, v3, Lc0/M;->d:I

    iget-object v1, p0, Lu0/Z;->o:Lu0/D;

    iget-object v4, v1, Lu0/D;->t:LP0/b;

    iput-object v4, v3, Lc0/M;->v:LP0/b;

    iget-object v4, v1, Lu0/D;->u:LP0/k;

    iput-object v4, v3, Lc0/M;->w:LP0/k;

    iget-wide v4, p0, Ls0/Q;->f:J

    invoke-static {v4, v5}, Lp3/d;->R(J)J

    move-result-wide v4

    iput-wide v4, v3, Lc0/M;->u:J

    invoke-static {v1}, Lu0/G;->a(Lu0/D;)Lu0/f0;

    move-result-object v4

    check-cast v4, Lv0/t;

    invoke-virtual {v4}, Lv0/t;->getSnapshotObserver()Lu0/h0;

    move-result-object v4

    sget-object v5, Lu0/e;->i:Lu0/e;

    new-instance v6, Lp/K;

    const/16 v7, 0x8

    invoke-direct {v6, v7, v2}, Lp/K;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v4, p0, v5, v6}, Lu0/h0;->a(Lu0/g0;LD2/c;LD2/a;)V

    iget-object v2, p0, Lu0/Z;->C:Lu0/u;

    if-nez v2, :cond_4

    new-instance v2, Lu0/u;

    invoke-direct {v2}, Lu0/u;-><init>()V

    iput-object v2, p0, Lu0/Z;->C:Lu0/u;

    :cond_4
    iget v4, v3, Lc0/M;->e:F

    iput v4, v2, Lu0/u;->a:F

    iget v4, v3, Lc0/M;->f:F

    iput v4, v2, Lu0/u;->b:F

    iget v4, v3, Lc0/M;->h:F

    iput v4, v2, Lu0/u;->c:F

    iget v4, v3, Lc0/M;->i:F

    iput v4, v2, Lu0/u;->d:F

    iget v4, v3, Lc0/M;->m:F

    iput v4, v2, Lu0/u;->e:F

    iget v4, v3, Lc0/M;->n:F

    iput v4, v2, Lu0/u;->f:F

    iget v4, v3, Lc0/M;->o:F

    iput v4, v2, Lu0/u;->g:F

    iget v4, v3, Lc0/M;->p:F

    iput v4, v2, Lu0/u;->h:F

    iget-wide v4, v3, Lc0/M;->q:J

    iput-wide v4, v2, Lu0/u;->i:J

    invoke-interface {v0, v3}, Lu0/e0;->a(Lc0/M;)V

    iget-boolean v0, v3, Lc0/M;->s:Z

    iput-boolean v0, p0, Lu0/Z;->s:Z

    iget v0, v3, Lc0/M;->g:F

    iput v0, p0, Lu0/Z;->w:F

    if-eqz p1, :cond_7

    iget-object p1, v1, Lu0/D;->l:Lv0/t;

    if-eqz p1, :cond_7

    invoke-virtual {p1, v1}, Lv0/t;->y(Lu0/D;)V

    goto :goto_3

    :cond_5
    const-string p1, "updateLayerParameters requires a non-null layerBlock"

    invoke-static {p1}, Ld1/r;->s(Ljava/lang/String;)V

    throw v1

    :cond_6
    iget-object p1, p0, Lu0/Z;->t:LD2/c;

    if-nez p1, :cond_8

    :cond_7
    :goto_3
    return-void

    :cond_8
    const-string p1, "null layer with a non-null layerBlock"

    invoke-static {p1}, Ld1/r;->r(Ljava/lang/String;)V

    throw v1
.end method

.method public final u(Ls0/r;Z)Lb0/d;
    .locals 7

    invoke-virtual {p0}, Lu0/Z;->V0()LV/p;

    move-result-object v0

    iget-boolean v0, v0, LV/p;->p:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    invoke-interface {p1}, Ls0/r;->U()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-static {p1}, Lu0/Z;->m1(Ls0/r;)Lu0/Z;

    move-result-object v0

    invoke-virtual {v0}, Lu0/Z;->e1()V

    invoke-virtual {p0, v0}, Lu0/Z;->R0(Lu0/Z;)Lu0/Z;

    move-result-object v1

    iget-object v2, p0, Lu0/Z;->B:Lb0/b;

    const/4 v3, 0x0

    if-nez v2, :cond_0

    new-instance v2, Lb0/b;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput v3, v2, Lb0/b;->a:F

    iput v3, v2, Lb0/b;->b:F

    iput v3, v2, Lb0/b;->c:F

    iput v3, v2, Lb0/b;->d:F

    iput-object v2, p0, Lu0/Z;->B:Lb0/b;

    :cond_0
    iput v3, v2, Lb0/b;->a:F

    iput v3, v2, Lb0/b;->b:F

    invoke-interface {p1}, Ls0/r;->Y()J

    move-result-wide v3

    const/16 v5, 0x20

    shr-long/2addr v3, v5

    long-to-int v3, v3

    int-to-float v3, v3

    iput v3, v2, Lb0/b;->c:F

    invoke-interface {p1}, Ls0/r;->Y()J

    move-result-wide v3

    const-wide v5, 0xffffffffL

    and-long/2addr v3, v5

    long-to-int p1, v3

    int-to-float p1, p1

    iput p1, v2, Lb0/b;->d:F

    :goto_0
    if-eq v0, v1, :cond_2

    const/4 p1, 0x0

    invoke-virtual {v0, v2, p2, p1}, Lu0/Z;->j1(Lb0/b;ZZ)V

    invoke-virtual {v2}, Lb0/b;->b()Z

    move-result p1

    if-eqz p1, :cond_1

    sget-object p1, Lb0/d;->e:Lb0/d;

    return-object p1

    :cond_1
    iget-object v0, v0, Lu0/Z;->q:Lu0/Z;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-virtual {p0, v1, v2, p2}, Lu0/Z;->J0(Lu0/Z;Lb0/b;Z)V

    new-instance p1, Lb0/d;

    iget p2, v2, Lb0/b;->a:F

    iget v0, v2, Lb0/b;->b:F

    iget v1, v2, Lb0/b;->c:F

    iget v2, v2, Lb0/b;->d:F

    invoke-direct {p1, p2, v0, v1, v2}, Lb0/d;-><init>(FFFF)V

    return-object p1

    :cond_3
    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "LayoutCoordinates "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " is not attached!"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ld1/r;->r(Ljava/lang/String;)V

    throw v1

    :cond_4
    const-string p1, "LayoutCoordinate operations are only valid when isAttached is true"

    invoke-static {p1}, Ld1/r;->r(Ljava/lang/String;)V

    throw v1
.end method
