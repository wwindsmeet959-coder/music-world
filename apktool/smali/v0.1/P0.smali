.class public final Lv0/P0;
.super Landroid/view/View;
.source "SourceFile"

# interfaces
.implements Lu0/e0;


# static fields
.field public static final s:LS0/p;

.field public static t:Ljava/lang/reflect/Method;

.field public static u:Ljava/lang/reflect/Field;

.field public static v:Z

.field public static w:Z


# instance fields
.field public final d:Lv0/t;

.field public final e:Lv0/l0;

.field public f:LD0/a;

.field public g:Lp/K;

.field public final h:Lv0/v0;

.field public i:Z

.field public j:Landroid/graphics/Rect;

.field public k:Z

.field public l:Z

.field public final m:Lc0/s;

.field public final n:Lv0/s0;

.field public o:J

.field public p:Z

.field public final q:J

.field public r:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LS0/p;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LS0/p;-><init>(I)V

    sput-object v0, Lv0/P0;->s:LS0/p;

    return-void
.end method

.method public constructor <init>(Lv0/t;Lv0/l0;LD0/a;Lp/K;)V
    .locals 1

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p0, v0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, Lv0/P0;->d:Lv0/t;

    iput-object p2, p0, Lv0/P0;->e:Lv0/l0;

    iput-object p3, p0, Lv0/P0;->f:LD0/a;

    iput-object p4, p0, Lv0/P0;->g:Lp/K;

    new-instance p1, Lv0/v0;

    invoke-direct {p1}, Lv0/v0;-><init>()V

    iput-object p1, p0, Lv0/P0;->h:Lv0/v0;

    new-instance p1, Lc0/s;

    invoke-direct {p1}, Lc0/s;-><init>()V

    iput-object p1, p0, Lv0/P0;->m:Lc0/s;

    new-instance p1, Lv0/s0;

    sget-object p3, Lv0/C;->i:Lv0/C;

    invoke-direct {p1, p3}, Lv0/s0;-><init>(LD2/e;)V

    iput-object p1, p0, Lv0/P0;->n:Lv0/s0;

    sget-wide p3, Lc0/U;->b:J

    iput-wide p3, p0, Lv0/P0;->o:J

    const/4 p1, 0x1

    iput-boolean p1, p0, Lv0/P0;->p:Z

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroid/view/View;->setWillNotDraw(Z)V

    invoke-virtual {p2, p0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    invoke-static {}, Landroid/view/View;->generateViewId()I

    move-result p1

    int-to-long p1, p1

    iput-wide p1, p0, Lv0/P0;->q:J

    return-void
.end method

.method private final getManualClipPath()Lc0/I;
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->getClipToOutline()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lv0/P0;->h:Lv0/v0;

    iget-boolean v1, v0, Lv0/v0;->g:Z

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lv0/v0;->d()V

    iget-object v0, v0, Lv0/v0;->e:Lc0/I;

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x0

    :goto_1
    return-object v0
.end method

.method private final setInvalidated(Z)V
    .locals 1

    iget-boolean v0, p0, Lv0/P0;->k:Z

    if-eq p1, v0, :cond_0

    iput-boolean p1, p0, Lv0/P0;->k:Z

    iget-object v0, p0, Lv0/P0;->d:Lv0/t;

    invoke-virtual {v0, p0, p1}, Lv0/t;->v(Lu0/e0;Z)V

    :cond_0
    return-void
.end method


# virtual methods
.method public final a(Lc0/M;)V
    .locals 14

    iget v0, p1, Lc0/M;->d:I

    iget v1, p0, Lv0/P0;->r:I

    or-int/2addr v0, v1

    and-int/lit16 v1, v0, 0x1000

    if-eqz v1, :cond_0

    iget-wide v1, p1, Lc0/M;->q:J

    iput-wide v1, p0, Lv0/P0;->o:J

    invoke-static {v1, v2}, Lc0/U;->a(J)F

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v2

    int-to-float v2, v2

    mul-float/2addr v1, v2

    invoke-virtual {p0, v1}, Landroid/view/View;->setPivotX(F)V

    iget-wide v1, p0, Lv0/P0;->o:J

    invoke-static {v1, v2}, Lc0/U;->b(J)F

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v2

    int-to-float v2, v2

    mul-float/2addr v1, v2

    invoke-virtual {p0, v1}, Landroid/view/View;->setPivotY(F)V

    :cond_0
    and-int/lit8 v1, v0, 0x1

    if-eqz v1, :cond_1

    iget v1, p1, Lc0/M;->e:F

    invoke-virtual {p0, v1}, Landroid/view/View;->setScaleX(F)V

    :cond_1
    and-int/lit8 v1, v0, 0x2

    if-eqz v1, :cond_2

    iget v1, p1, Lc0/M;->f:F

    invoke-virtual {p0, v1}, Landroid/view/View;->setScaleY(F)V

    :cond_2
    and-int/lit8 v1, v0, 0x4

    if-eqz v1, :cond_3

    iget v1, p1, Lc0/M;->g:F

    invoke-virtual {p0, v1}, Landroid/view/View;->setAlpha(F)V

    :cond_3
    and-int/lit8 v1, v0, 0x8

    if-eqz v1, :cond_4

    iget v1, p1, Lc0/M;->h:F

    invoke-virtual {p0, v1}, Landroid/view/View;->setTranslationX(F)V

    :cond_4
    and-int/lit8 v1, v0, 0x10

    if-eqz v1, :cond_5

    iget v1, p1, Lc0/M;->i:F

    invoke-virtual {p0, v1}, Landroid/view/View;->setTranslationY(F)V

    :cond_5
    and-int/lit8 v1, v0, 0x20

    if-eqz v1, :cond_6

    iget v1, p1, Lc0/M;->j:F

    invoke-virtual {p0, v1}, Landroid/view/View;->setElevation(F)V

    :cond_6
    and-int/lit16 v1, v0, 0x400

    if-eqz v1, :cond_7

    iget v1, p1, Lc0/M;->o:F

    invoke-virtual {p0, v1}, Landroid/view/View;->setRotation(F)V

    :cond_7
    and-int/lit16 v1, v0, 0x100

    if-eqz v1, :cond_8

    iget v1, p1, Lc0/M;->m:F

    invoke-virtual {p0, v1}, Landroid/view/View;->setRotationX(F)V

    :cond_8
    and-int/lit16 v1, v0, 0x200

    if-eqz v1, :cond_9

    iget v1, p1, Lc0/M;->n:F

    invoke-virtual {p0, v1}, Landroid/view/View;->setRotationY(F)V

    :cond_9
    and-int/lit16 v1, v0, 0x800

    if-eqz v1, :cond_a

    iget v1, p1, Lc0/M;->p:F

    invoke-virtual {p0, v1}, Lv0/P0;->setCameraDistancePx(F)V

    :cond_a
    invoke-direct {p0}, Lv0/P0;->getManualClipPath()Lc0/I;

    move-result-object v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_b

    move v1, v2

    goto :goto_0

    :cond_b
    move v1, v3

    :goto_0
    iget-boolean v4, p1, Lc0/M;->s:Z

    sget-object v5, Lc0/p;->a:LI0/E;

    if-eqz v4, :cond_c

    iget-object v6, p1, Lc0/M;->r:Lc0/P;

    if-eq v6, v5, :cond_c

    move v10, v2

    goto :goto_1

    :cond_c
    move v10, v3

    :goto_1
    and-int/lit16 v6, v0, 0x6000

    if-eqz v6, :cond_e

    if-eqz v4, :cond_d

    iget-object v4, p1, Lc0/M;->r:Lc0/P;

    if-ne v4, v5, :cond_d

    move v4, v2

    goto :goto_2

    :cond_d
    move v4, v3

    :goto_2
    iput-boolean v4, p0, Lv0/P0;->i:Z

    invoke-virtual {p0}, Lv0/P0;->m()V

    invoke-virtual {p0, v10}, Landroid/view/View;->setClipToOutline(Z)V

    :cond_e
    iget-object v8, p1, Lc0/M;->y:Lc0/H;

    iget v9, p1, Lc0/M;->g:F

    iget v11, p1, Lc0/M;->j:F

    iget-wide v12, p1, Lc0/M;->u:J

    iget-object v7, p0, Lv0/P0;->h:Lv0/v0;

    invoke-virtual/range {v7 .. v13}, Lv0/v0;->c(Lc0/H;FZFJ)Z

    move-result v4

    iget-object v5, p0, Lv0/P0;->h:Lv0/v0;

    iget-boolean v6, v5, Lv0/v0;->f:Z

    const/4 v7, 0x0

    if-eqz v6, :cond_10

    invoke-virtual {v5}, Lv0/v0;->b()Landroid/graphics/Outline;

    move-result-object v5

    if-eqz v5, :cond_f

    sget-object v5, Lv0/P0;->s:LS0/p;

    goto :goto_3

    :cond_f
    move-object v5, v7

    :goto_3
    invoke-virtual {p0, v5}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    :cond_10
    invoke-direct {p0}, Lv0/P0;->getManualClipPath()Lc0/I;

    move-result-object v5

    if-eqz v5, :cond_11

    move v5, v2

    goto :goto_4

    :cond_11
    move v5, v3

    :goto_4
    if-ne v1, v5, :cond_12

    if-eqz v5, :cond_13

    if-eqz v4, :cond_13

    :cond_12
    invoke-virtual {p0}, Lv0/P0;->invalidate()V

    :cond_13
    iget-boolean v1, p0, Lv0/P0;->l:Z

    if-nez v1, :cond_14

    invoke-virtual {p0}, Landroid/view/View;->getElevation()F

    move-result v1

    const/4 v4, 0x0

    cmpl-float v1, v1, v4

    if-lez v1, :cond_14

    iget-object v1, p0, Lv0/P0;->g:Lp/K;

    if-eqz v1, :cond_14

    invoke-virtual {v1}, Lp/K;->a()Ljava/lang/Object;

    :cond_14
    and-int/lit16 v1, v0, 0x1f1b

    if-eqz v1, :cond_15

    iget-object v1, p0, Lv0/P0;->n:Lv0/s0;

    invoke-virtual {v1}, Lv0/s0;->c()V

    :cond_15
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1c

    if-lt v1, v4, :cond_17

    and-int/lit8 v4, v0, 0x40

    sget-object v5, Lv0/R0;->a:Lv0/R0;

    if-eqz v4, :cond_16

    iget-wide v8, p1, Lc0/M;->k:J

    invoke-static {v8, v9}, Lc0/p;->F(J)I

    move-result v4

    invoke-virtual {v5, p0, v4}, Lv0/R0;->a(Landroid/view/View;I)V

    :cond_16
    and-int/lit16 v4, v0, 0x80

    if-eqz v4, :cond_17

    iget-wide v8, p1, Lc0/M;->l:J

    invoke-static {v8, v9}, Lc0/p;->F(J)I

    move-result v4

    invoke-virtual {v5, p0, v4}, Lv0/R0;->b(Landroid/view/View;I)V

    :cond_17
    const/16 v4, 0x1f

    if-lt v1, v4, :cond_18

    const/high16 v1, 0x20000

    and-int/2addr v1, v0

    if-eqz v1, :cond_18

    sget-object v1, Lv0/S0;->a:Lv0/S0;

    iget-object v4, p1, Lc0/M;->x:Lc0/K;

    invoke-virtual {v1, p0, v4}, Lv0/S0;->a(Landroid/view/View;Lc0/K;)V

    :cond_18
    const v1, 0x8000

    and-int/2addr v0, v1

    if-eqz v0, :cond_1b

    iget v0, p1, Lc0/M;->t:I

    invoke-static {v0, v2}, Lc0/p;->p(II)Z

    move-result v1

    const/4 v4, 0x2

    if-eqz v1, :cond_19

    invoke-virtual {p0, v4, v7}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    goto :goto_5

    :cond_19
    invoke-static {v0, v4}, Lc0/p;->p(II)Z

    move-result v0

    if-eqz v0, :cond_1a

    invoke-virtual {p0, v3, v7}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    move v2, v3

    goto :goto_5

    :cond_1a
    invoke-virtual {p0, v3, v7}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    :goto_5
    iput-boolean v2, p0, Lv0/P0;->p:Z

    :cond_1b
    iget p1, p1, Lc0/M;->d:I

    iput p1, p0, Lv0/P0;->r:I

    return-void
.end method

.method public final b(JZ)J
    .locals 1

    iget-object v0, p0, Lv0/P0;->n:Lv0/s0;

    if-eqz p3, :cond_1

    invoke-virtual {v0, p0}, Lv0/s0;->a(Ljava/lang/Object;)[F

    move-result-object p3

    if-eqz p3, :cond_0

    invoke-static {p1, p2, p3}, Lc0/D;->b(J[F)J

    move-result-wide p1

    goto :goto_0

    :cond_0
    const-wide p1, 0x7f8000007f800000L    # 1.404448428688076E306

    goto :goto_0

    :cond_1
    invoke-virtual {v0, p0}, Lv0/s0;->b(Ljava/lang/Object;)[F

    move-result-object p3

    invoke-static {p1, p2, p3}, Lc0/D;->b(J[F)J

    move-result-wide p1

    :goto_0
    return-wide p1
.end method

.method public final c(J)V
    .locals 3

    const/16 v0, 0x20

    shr-long v0, p1, v0

    long-to-int v0, v0

    const-wide v1, 0xffffffffL

    and-long/2addr p1, v1

    long-to-int p1, p1

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result p2

    if-ne v0, p2, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result p2

    if-eq p1, p2, :cond_2

    :cond_0
    iget-wide v1, p0, Lv0/P0;->o:J

    invoke-static {v1, v2}, Lc0/U;->a(J)F

    move-result p2

    int-to-float v1, v0

    mul-float/2addr p2, v1

    invoke-virtual {p0, p2}, Landroid/view/View;->setPivotX(F)V

    iget-wide v1, p0, Lv0/P0;->o:J

    invoke-static {v1, v2}, Lc0/U;->b(J)F

    move-result p2

    int-to-float v1, p1

    mul-float/2addr p2, v1

    invoke-virtual {p0, p2}, Landroid/view/View;->setPivotY(F)V

    iget-object p2, p0, Lv0/P0;->h:Lv0/v0;

    invoke-virtual {p2}, Lv0/v0;->b()Landroid/graphics/Outline;

    move-result-object p2

    if-eqz p2, :cond_1

    sget-object p2, Lv0/P0;->s:LS0/p;

    goto :goto_0

    :cond_1
    const/4 p2, 0x0

    :goto_0
    invoke-virtual {p0, p2}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    invoke-virtual {p0}, Landroid/view/View;->getLeft()I

    move-result p2

    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getLeft()I

    move-result v2

    add-int/2addr v2, v0

    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    move-result v0

    add-int/2addr v0, p1

    invoke-virtual {p0, p2, v1, v2, v0}, Landroid/view/View;->layout(IIII)V

    invoke-virtual {p0}, Lv0/P0;->m()V

    iget-object p1, p0, Lv0/P0;->n:Lv0/s0;

    invoke-virtual {p1}, Lv0/s0;->c()V

    :cond_2
    return-void
.end method

.method public final d([F)V
    .locals 1

    iget-object v0, p0, Lv0/P0;->n:Lv0/s0;

    invoke-virtual {v0, p0}, Lv0/s0;->b(Ljava/lang/Object;)[F

    move-result-object v0

    invoke-static {p1, v0}, Lc0/D;->g([F[F)V

    return-void
.end method

.method public final dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 6

    iget-object v0, p0, Lv0/P0;->m:Lc0/s;

    iget-object v1, v0, Lc0/s;->a:Lc0/c;

    iget-object v2, v1, Lc0/c;->a:Landroid/graphics/Canvas;

    iput-object p1, v1, Lc0/c;->a:Landroid/graphics/Canvas;

    invoke-direct {p0}, Lv0/P0;->getManualClipPath()Lc0/I;

    move-result-object v3

    const/4 v4, 0x0

    if-nez v3, :cond_1

    invoke-virtual {p1}, Landroid/graphics/Canvas;->isHardwareAccelerated()Z

    move-result p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    move p1, v4

    goto :goto_1

    :cond_1
    :goto_0
    invoke-virtual {v1}, Lc0/c;->n()V

    iget-object p1, p0, Lv0/P0;->h:Lv0/v0;

    invoke-virtual {p1, v1}, Lv0/v0;->a(Lc0/r;)V

    const/4 p1, 0x1

    :goto_1
    iget-object v3, p0, Lv0/P0;->f:LD0/a;

    if-eqz v3, :cond_2

    const/4 v5, 0x0

    invoke-virtual {v3, v1, v5}, LD0/a;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    if-eqz p1, :cond_3

    invoke-virtual {v1}, Lc0/c;->l()V

    :cond_3
    iget-object p1, v0, Lc0/s;->a:Lc0/c;

    iput-object v2, p1, Lc0/c;->a:Landroid/graphics/Canvas;

    invoke-direct {p0, v4}, Lv0/P0;->setInvalidated(Z)V

    return-void
.end method

.method public final e(Lc0/r;Lf0/b;)V
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->getElevation()F

    move-result p2

    const/4 v0, 0x0

    cmpl-float p2, p2, v0

    if-lez p2, :cond_0

    const/4 p2, 0x1

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    iput-boolean p2, p0, Lv0/P0;->l:Z

    if-eqz p2, :cond_1

    invoke-interface {p1}, Lc0/r;->u()V

    :cond_1
    iget-object p2, p0, Lv0/P0;->e:Lv0/l0;

    invoke-virtual {p0}, Landroid/view/View;->getDrawingTime()J

    move-result-wide v0

    invoke-virtual {p2, p1, p0, v0, v1}, Lv0/l0;->a(Lc0/r;Lv0/P0;J)V

    iget-boolean p2, p0, Lv0/P0;->l:Z

    if-eqz p2, :cond_2

    invoke-interface {p1}, Lc0/r;->p()V

    :cond_2
    return-void
.end method

.method public final f([F)V
    .locals 1

    iget-object v0, p0, Lv0/P0;->n:Lv0/s0;

    invoke-virtual {v0, p0}, Lv0/s0;->a(Ljava/lang/Object;)[F

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {p1, v0}, Lc0/D;->g([F[F)V

    :cond_0
    return-void
.end method

.method public final forceLayout()V
    .locals 0

    return-void
.end method

.method public final g()V
    .locals 2

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lv0/P0;->setInvalidated(Z)V

    iget-object v0, p0, Lv0/P0;->d:Lv0/t;

    const/4 v1, 0x1

    iput-boolean v1, v0, Lv0/t;->B:Z

    const/4 v1, 0x0

    iput-object v1, p0, Lv0/P0;->f:LD0/a;

    iput-object v1, p0, Lv0/P0;->g:Lp/K;

    invoke-virtual {v0, p0}, Lv0/t;->D(Lu0/e0;)V

    iget-object v0, p0, Lv0/P0;->e:Lv0/l0;

    invoke-virtual {v0, p0}, Landroid/view/ViewGroup;->removeViewInLayout(Landroid/view/View;)V

    return-void
.end method

.method public final getCameraDistancePx()F
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->getCameraDistance()F

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v1, v1, Landroid/util/DisplayMetrics;->densityDpi:I

    int-to-float v1, v1

    div-float/2addr v0, v1

    return v0
.end method

.method public final getContainer()Lv0/l0;
    .locals 1

    iget-object v0, p0, Lv0/P0;->e:Lv0/l0;

    return-object v0
.end method

.method public getLayerId()J
    .locals 2

    iget-wide v0, p0, Lv0/P0;->q:J

    return-wide v0
.end method

.method public final getOwnerView()Lv0/t;
    .locals 1

    iget-object v0, p0, Lv0/P0;->d:Lv0/t;

    return-object v0
.end method

.method public getOwnerViewId()J
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    if-lt v0, v1, :cond_0

    iget-object v0, p0, Lv0/P0;->d:Lv0/t;

    invoke-static {v0}, Lv0/O0;->a(Landroid/view/View;)J

    move-result-wide v0

    goto :goto_0

    :cond_0
    const-wide/16 v0, -0x1

    :goto_0
    return-wide v0
.end method

.method public final h(J)V
    .locals 3

    const/16 v0, 0x20

    shr-long v0, p1, v0

    long-to-int v0, v0

    invoke-virtual {p0}, Landroid/view/View;->getLeft()I

    move-result v1

    iget-object v2, p0, Lv0/P0;->n:Lv0/s0;

    if-eq v0, v1, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getLeft()I

    move-result v1

    sub-int/2addr v0, v1

    invoke-virtual {p0, v0}, Landroid/view/View;->offsetLeftAndRight(I)V

    invoke-virtual {v2}, Lv0/s0;->c()V

    :cond_0
    const-wide v0, 0xffffffffL

    and-long/2addr p1, v0

    long-to-int p1, p1

    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    move-result p2

    if-eq p1, p2, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    move-result p2

    sub-int/2addr p1, p2

    invoke-virtual {p0, p1}, Landroid/view/View;->offsetTopAndBottom(I)V

    invoke-virtual {v2}, Lv0/s0;->c()V

    :cond_1
    return-void
.end method

.method public final hasOverlappingRendering()Z
    .locals 1

    iget-boolean v0, p0, Lv0/P0;->p:Z

    return v0
.end method

.method public final i()V
    .locals 1

    iget-boolean v0, p0, Lv0/P0;->k:Z

    if-eqz v0, :cond_0

    sget-boolean v0, Lv0/P0;->w:Z

    if-nez v0, :cond_0

    invoke-static {p0}, Lv0/K;->w(Landroid/view/View;)V

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lv0/P0;->setInvalidated(Z)V

    :cond_0
    return-void
.end method

.method public final invalidate()V
    .locals 1

    iget-boolean v0, p0, Lv0/P0;->k:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    invoke-direct {p0, v0}, Lv0/P0;->setInvalidated(Z)V

    invoke-super {p0}, Landroid/view/View;->invalidate()V

    iget-object v0, p0, Lv0/P0;->d:Lv0/t;

    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public final j(LD0/a;Lp/K;)V
    .locals 2

    iget-object v0, p0, Lv0/P0;->e:Lv0/l0;

    invoke-virtual {v0, p0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lv0/P0;->i:Z

    iput-boolean v0, p0, Lv0/P0;->l:Z

    sget-wide v0, Lc0/U;->b:J

    iput-wide v0, p0, Lv0/P0;->o:J

    iput-object p1, p0, Lv0/P0;->f:LD0/a;

    iput-object p2, p0, Lv0/P0;->g:Lp/K;

    return-void
.end method

.method public final k(Lb0/b;Z)V
    .locals 1

    iget-object v0, p0, Lv0/P0;->n:Lv0/s0;

    if-eqz p2, :cond_1

    invoke-virtual {v0, p0}, Lv0/s0;->a(Ljava/lang/Object;)[F

    move-result-object p2

    if-eqz p2, :cond_0

    invoke-static {p2, p1}, Lc0/D;->c([FLb0/b;)V

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    iput p2, p1, Lb0/b;->a:F

    iput p2, p1, Lb0/b;->b:F

    iput p2, p1, Lb0/b;->c:F

    iput p2, p1, Lb0/b;->d:F

    goto :goto_0

    :cond_1
    invoke-virtual {v0, p0}, Lv0/s0;->b(Ljava/lang/Object;)[F

    move-result-object p2

    invoke-static {p2, p1}, Lc0/D;->c([FLb0/b;)V

    :goto_0
    return-void
.end method

.method public final l(J)Z
    .locals 4

    invoke-static {p1, p2}, Lb0/c;->d(J)F

    move-result v0

    invoke-static {p1, p2}, Lb0/c;->e(J)F

    move-result v1

    iget-boolean v2, p0, Lv0/P0;->i:Z

    const/4 v3, 0x1

    if-eqz v2, :cond_1

    const/4 p1, 0x0

    cmpg-float p2, p1, v0

    if-gtz p2, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result p2

    int-to-float p2, p2

    cmpg-float p2, v0, p2

    if-gez p2, :cond_0

    cmpg-float p1, p1, v1

    if-gtz p1, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result p1

    int-to-float p1, p1

    cmpg-float p1, v1, p1

    if-gez p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    return v3

    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getClipToOutline()Z

    move-result v0

    if-eqz v0, :cond_4

    iget-object v0, p0, Lv0/P0;->h:Lv0/v0;

    iget-boolean v1, v0, Lv0/v0;->m:Z

    if-nez v1, :cond_2

    goto :goto_1

    :cond_2
    iget-object v0, v0, Lv0/v0;->c:Lc0/H;

    if-nez v0, :cond_3

    goto :goto_1

    :cond_3
    invoke-static {p1, p2}, Lb0/c;->d(J)F

    move-result v1

    invoke-static {p1, p2}, Lb0/c;->e(J)F

    move-result p1

    const/4 p2, 0x0

    invoke-static {v0, v1, p1, p2, p2}, Lv0/K;->o(Lc0/H;FFLc0/I;Lc0/I;)Z

    move-result v3

    :cond_4
    :goto_1
    return v3
.end method

.method public final m()V
    .locals 4

    iget-boolean v0, p0, Lv0/P0;->i:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lv0/P0;->j:Landroid/graphics/Rect;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    new-instance v0, Landroid/graphics/Rect;

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v2

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v3

    invoke-direct {v0, v1, v1, v2, v3}, Landroid/graphics/Rect;-><init>(IIII)V

    iput-object v0, p0, Lv0/P0;->j:Landroid/graphics/Rect;

    goto :goto_0

    :cond_0
    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v2

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v3

    invoke-virtual {v0, v1, v1, v2, v3}, Landroid/graphics/Rect;->set(IIII)V

    :goto_0
    iget-object v0, p0, Lv0/P0;->j:Landroid/graphics/Rect;

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    invoke-virtual {p0, v0}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    return-void
.end method

.method public final setCameraDistancePx(F)V
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->densityDpi:I

    int-to-float v0, v0

    mul-float/2addr p1, v0

    invoke-virtual {p0, p1}, Landroid/view/View;->setCameraDistance(F)V

    return-void
.end method
