.class public final Ld1/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnApplyWindowInsetsListener;


# instance fields
.field public final a:Lt/S;

.field public b:Ld1/N;


# direct methods
.method public constructor <init>(Landroid/view/View;Lt/S;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Ld1/u;->a:Lt/S;

    sget p2, Ld1/p;->a:I

    invoke-static {p1}, Ld1/l;->a(Landroid/view/View;)Ld1/N;

    move-result-object p1

    if-eqz p1, :cond_2

    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1e

    if-lt p2, v0, :cond_0

    new-instance p2, Ld1/D;

    invoke-direct {p2, p1}, Ld1/D;-><init>(Ld1/N;)V

    goto :goto_0

    :cond_0
    const/16 v0, 0x1d

    if-lt p2, v0, :cond_1

    new-instance p2, Ld1/C;

    invoke-direct {p2, p1}, Ld1/C;-><init>(Ld1/N;)V

    goto :goto_0

    :cond_1
    new-instance p2, Ld1/B;

    invoke-direct {p2, p1}, Ld1/B;-><init>(Ld1/N;)V

    :goto_0
    invoke-virtual {p2}, Ld1/E;->b()Ld1/N;

    move-result-object p1

    goto :goto_1

    :cond_2
    const/4 p1, 0x0

    :goto_1
    iput-object p1, p0, Ld1/u;->b:Ld1/N;

    return-void
.end method


# virtual methods
.method public final onApplyWindowInsets(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v7, p1

    move-object/from16 v8, p2

    const/16 v1, 0x8

    const/4 v2, 0x1

    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->isLaidOut()Z

    move-result v3

    if-nez v3, :cond_0

    invoke-static/range {p1 .. p2}, Ld1/N;->b(Landroid/view/View;Landroid/view/WindowInsets;)Ld1/N;

    move-result-object v1

    iput-object v1, v0, Ld1/u;->b:Ld1/N;

    invoke-static/range {p1 .. p2}, Ld1/v;->h(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    move-result-object v1

    return-object v1

    :cond_0
    invoke-static/range {p1 .. p2}, Ld1/N;->b(Landroid/view/View;Landroid/view/WindowInsets;)Ld1/N;

    move-result-object v9

    iget-object v3, v0, Ld1/u;->b:Ld1/N;

    if-nez v3, :cond_1

    sget v3, Ld1/p;->a:I

    invoke-static/range {p1 .. p1}, Ld1/l;->a(Landroid/view/View;)Ld1/N;

    move-result-object v3

    iput-object v3, v0, Ld1/u;->b:Ld1/N;

    :cond_1
    iget-object v3, v0, Ld1/u;->b:Ld1/N;

    if-nez v3, :cond_2

    iput-object v9, v0, Ld1/u;->b:Ld1/N;

    invoke-static/range {p1 .. p2}, Ld1/v;->h(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    move-result-object v1

    return-object v1

    :cond_2
    invoke-static/range {p1 .. p1}, Ld1/v;->i(Landroid/view/View;)Lt/S;

    move-result-object v3

    if-eqz v3, :cond_3

    iget-object v3, v3, Lt/S;->d:Landroid/view/WindowInsets;

    invoke-static {v3, v8}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-static/range {p1 .. p2}, Ld1/v;->h(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    move-result-object v1

    return-object v1

    :cond_3
    iget-object v3, v0, Ld1/u;->b:Ld1/N;

    move v6, v2

    const/4 v5, 0x0

    :goto_0
    iget-object v10, v9, Ld1/N;->a:Ld1/K;

    const/16 v11, 0x100

    if-gt v6, v11, :cond_5

    invoke-virtual {v10, v6}, Ld1/K;->f(I)LX0/c;

    move-result-object v10

    iget-object v11, v3, Ld1/N;->a:Ld1/K;

    invoke-virtual {v11, v6}, Ld1/K;->f(I)LX0/c;

    move-result-object v11

    invoke-virtual {v10, v11}, LX0/c;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_4

    or-int/2addr v5, v6

    :cond_4
    shl-int/2addr v6, v2

    goto :goto_0

    :cond_5
    if-nez v5, :cond_6

    invoke-static/range {p1 .. p2}, Ld1/v;->h(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    move-result-object v1

    return-object v1

    :cond_6
    iget-object v6, v0, Ld1/u;->b:Ld1/N;

    and-int/lit8 v2, v5, 0x8

    if-eqz v2, :cond_8

    invoke-virtual {v10, v1}, Ld1/K;->f(I)LX0/c;

    move-result-object v2

    iget v2, v2, LX0/c;->d:I

    iget-object v3, v6, Ld1/N;->a:Ld1/K;

    invoke-virtual {v3, v1}, Ld1/K;->f(I)LX0/c;

    move-result-object v1

    iget v1, v1, LX0/c;->d:I

    if-le v2, v1, :cond_7

    sget-object v1, Ld1/v;->d:Landroid/view/animation/PathInterpolator;

    goto :goto_1

    :cond_7
    sget-object v1, Ld1/v;->e:Lp1/a;

    goto :goto_1

    :cond_8
    sget-object v1, Ld1/v;->f:Landroid/view/animation/DecelerateInterpolator;

    :goto_1
    new-instance v11, Ld1/A;

    const-wide/16 v2, 0xa0

    invoke-direct {v11, v5, v1, v2, v3}, Ld1/A;-><init>(ILandroid/view/animation/Interpolator;J)V

    iget-object v1, v11, Ld1/A;->a:Ld1/z;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Ld1/z;->c(F)V

    const/4 v1, 0x2

    new-array v1, v1, [F

    fill-array-data v1, :array_0

    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v1

    iget-object v2, v11, Ld1/A;->a:Ld1/z;

    invoke-virtual {v2}, Ld1/z;->a()J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    move-result-object v12

    invoke-virtual {v10, v5}, Ld1/K;->f(I)LX0/c;

    move-result-object v1

    iget-object v2, v6, Ld1/N;->a:Ld1/K;

    invoke-virtual {v2, v5}, Ld1/K;->f(I)LX0/c;

    move-result-object v2

    iget v3, v1, LX0/c;->a:I

    iget v10, v2, LX0/c;->a:I

    invoke-static {v3, v10}, Ljava/lang/Math;->min(II)I

    move-result v3

    iget v10, v1, LX0/c;->b:I

    iget v13, v2, LX0/c;->b:I

    invoke-static {v10, v13}, Ljava/lang/Math;->min(II)I

    move-result v14

    iget v15, v1, LX0/c;->c:I

    iget v4, v2, LX0/c;->c:I

    invoke-static {v15, v4}, Ljava/lang/Math;->min(II)I

    move-result v0

    move-object/from16 v16, v12

    iget v12, v1, LX0/c;->d:I

    move/from16 v17, v5

    iget v5, v2, LX0/c;->d:I

    move-object/from16 v18, v6

    invoke-static {v12, v5}, Ljava/lang/Math;->min(II)I

    move-result v6

    invoke-static {v3, v14, v0, v6}, LX0/c;->b(IIII)LX0/c;

    move-result-object v0

    iget v1, v1, LX0/c;->a:I

    iget v2, v2, LX0/c;->a:I

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v1

    invoke-static {v10, v13}, Ljava/lang/Math;->max(II)I

    move-result v2

    invoke-static {v15, v4}, Ljava/lang/Math;->max(II)I

    move-result v3

    invoke-static {v12, v5}, Ljava/lang/Math;->max(II)I

    move-result v4

    invoke-static {v1, v2, v3, v4}, LX0/c;->b(IIII)LX0/c;

    move-result-object v1

    new-instance v10, LA/A;

    const/16 v2, 0xf

    invoke-direct {v10, v0, v1, v2}, LA/A;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    const/4 v0, 0x0

    invoke-static {v7, v8, v0}, Ld1/v;->e(Landroid/view/View;Landroid/view/WindowInsets;Z)V

    new-instance v0, Ld1/s;

    move-object v1, v0

    move-object v2, v11

    move-object v3, v9

    move-object/from16 v4, v18

    move/from16 v5, v17

    move-object/from16 v6, p1

    invoke-direct/range {v1 .. v6}, Ld1/s;-><init>(Ld1/A;Ld1/N;Ld1/N;ILandroid/view/View;)V

    move-object/from16 v1, v16

    invoke-virtual {v1, v0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    new-instance v0, Ld1/t;

    invoke-direct {v0, v7, v11}, Ld1/t;-><init>(Landroid/view/View;Ld1/A;)V

    invoke-virtual {v1, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    new-instance v0, Lcom/google/common/util/concurrent/u;

    invoke-direct {v0, v7, v11, v10, v1}, Lcom/google/common/util/concurrent/u;-><init>(Landroid/view/View;Ld1/A;LA/A;Landroid/animation/ValueAnimator;)V

    new-instance v1, Ld1/f;

    invoke-direct {v1, v7, v0}, Ld1/f;-><init>(Landroid/view/View;Lcom/google/common/util/concurrent/u;)V

    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    invoke-virtual {v7, v1}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    move-object/from16 v0, p0

    iput-object v9, v0, Ld1/u;->b:Ld1/N;

    invoke-static/range {p1 .. p2}, Ld1/v;->h(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    move-result-object v1

    return-object v1

    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method
