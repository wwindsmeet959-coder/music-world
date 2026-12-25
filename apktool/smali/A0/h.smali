.class public final LA0/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ScrollCaptureCallback;


# instance fields
.field public final a:LB0/n;

.field public final b:LP0/i;

.field public final c:LA0/m;

.field public final d:LV2/c;

.field public final e:LA0/k;


# direct methods
.method public constructor <init>(LB0/n;LP0/i;LV2/c;LA0/m;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LA0/h;->a:LB0/n;

    iput-object p2, p0, LA0/h;->b:LP0/i;

    iput-object p4, p0, LA0/h;->c:LA0/m;

    sget-object p1, LA0/i;->d:LA0/i;

    new-instance p4, LV2/c;

    iget-object p3, p3, LV2/c;->d:Lu2/i;

    invoke-interface {p3, p1}, Lu2/i;->z(Lu2/i;)Lu2/i;

    move-result-object p1

    invoke-direct {p4, p1}, LV2/c;-><init>(Lu2/i;)V

    iput-object p4, p0, LA0/h;->d:LV2/c;

    new-instance p1, LA0/k;

    invoke-virtual {p2}, LP0/i;->a()I

    move-result p2

    new-instance p3, LA0/g;

    const/4 p4, 0x0

    invoke-direct {p3, p0, p4}, LA0/g;-><init>(LA0/h;Lu2/d;)V

    invoke-direct {p1, p2, p3}, LA0/k;-><init>(ILA0/g;)V

    iput-object p1, p0, LA0/h;->e:LA0/k;

    return-void
.end method

.method public static final a(LA0/h;Landroid/view/ScrollCaptureSession;LP0/i;Lw2/c;)Ljava/lang/Object;
    .locals 11

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, p3, LA0/e;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LA0/e;

    iget v1, v0, LA0/e;->k:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LA0/e;->k:I

    goto :goto_0

    :cond_0
    new-instance v0, LA0/e;

    invoke-direct {v0, p0, p3}, LA0/e;-><init>(LA0/h;Lw2/c;)V

    :goto_0
    iget-object p3, v0, LA0/e;->i:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, LA0/e;->k:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget p0, v0, LA0/e;->h:I

    iget p1, v0, LA0/e;->g:I

    iget-object p2, v0, LA0/e;->f:LP0/i;

    iget-object v1, v0, LA0/e;->e:Ljava/lang/Object;

    invoke-static {v1}, LA0/a;->e(Ljava/lang/Object;)Landroid/view/ScrollCaptureSession;

    move-result-object v1

    iget-object v0, v0, LA0/e;->d:LA0/h;

    invoke-static {p3}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_5

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget p0, v0, LA0/e;->h:I

    iget p1, v0, LA0/e;->g:I

    iget-object p2, v0, LA0/e;->f:LP0/i;

    iget-object v2, v0, LA0/e;->e:Ljava/lang/Object;

    invoke-static {v2}, LA0/a;->e(Ljava/lang/Object;)Landroid/view/ScrollCaptureSession;

    move-result-object v2

    iget-object v4, v0, LA0/e;->d:LA0/h;

    invoke-static {p3}, Lq2/a;->e(Ljava/lang/Object;)V

    move v5, p0

    move p3, p1

    move-object p1, v2

    move-object p0, v4

    goto :goto_4

    :cond_3
    invoke-static {p3}, Lq2/a;->e(Ljava/lang/Object;)V

    iget p3, p2, LP0/i;->b:I

    iget-object v2, p0, LA0/h;->e:LA0/k;

    iput-object p0, v0, LA0/e;->d:LA0/h;

    iput-object p1, v0, LA0/e;->e:Ljava/lang/Object;

    iput-object p2, v0, LA0/e;->f:LP0/i;

    iput p3, v0, LA0/e;->g:I

    iget v5, p2, LP0/i;->d:I

    iput v5, v0, LA0/e;->h:I

    iput v4, v0, LA0/e;->k:I

    if-gt p3, v5, :cond_d

    sub-int v4, v5, p3

    iget v6, v2, LA0/k;->a:I

    if-gt v4, v6, :cond_c

    int-to-float v4, p3

    iget v7, v2, LA0/k;->b:F

    cmpl-float v8, v4, v7

    sget-object v9, Lq2/y;->a:Lq2/y;

    if-ltz v8, :cond_4

    int-to-float v8, v5

    int-to-float v10, v6

    add-float/2addr v10, v7

    cmpg-float v8, v8, v10

    if-gtz v8, :cond_4

    goto :goto_3

    :cond_4
    cmpg-float v4, v4, v7

    if-gez v4, :cond_5

    move v4, p3

    goto :goto_1

    :cond_5
    sub-int v4, v5, v6

    :goto_1
    int-to-float v4, v4

    sub-float/2addr v4, v7

    invoke-virtual {v2, v4, v0}, LA0/k;->b(FLw2/c;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_6

    goto :goto_2

    :cond_6
    move-object v2, v9

    :goto_2
    if-ne v2, v1, :cond_7

    move-object v9, v2

    :cond_7
    :goto_3
    if-ne v9, v1, :cond_8

    goto/16 :goto_6

    :cond_8
    :goto_4
    sget-object v2, LA0/f;->f:LA0/f;

    iput-object p0, v0, LA0/e;->d:LA0/h;

    iput-object p1, v0, LA0/e;->e:Ljava/lang/Object;

    iput-object p2, v0, LA0/e;->f:LP0/i;

    iput p3, v0, LA0/e;->g:I

    iput v5, v0, LA0/e;->h:I

    iput v3, v0, LA0/e;->k:I

    invoke-interface {v0}, Lu2/d;->getContext()Lu2/i;

    move-result-object v3

    invoke-static {v3}, LJ/d;->I(Lu2/i;)LJ/X;

    move-result-object v3

    invoke-interface {v3, v2, v0}, LJ/X;->c(LD2/c;Lu2/d;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_9

    goto :goto_6

    :cond_9
    move-object v0, p0

    move-object v1, p1

    move p1, p3

    move p0, v5

    :goto_5
    iget-object p3, v0, LA0/h;->e:LA0/k;

    iget v2, p3, LA0/k;->b:F

    invoke-static {v2}, LG2/a;->H(F)I

    move-result v2

    sub-int/2addr p1, v2

    iget p3, p3, LA0/k;->a:I

    const/4 v2, 0x0

    invoke-static {p1, v2, p3}, LE1/b;->C(III)I

    move-result p1

    iget-object p3, v0, LA0/h;->e:LA0/k;

    iget v3, p3, LA0/k;->b:F

    invoke-static {v3}, LG2/a;->H(F)I

    move-result v3

    sub-int/2addr p0, v3

    iget p3, p3, LA0/k;->a:I

    invoke-static {p0, v2, p3}, LE1/b;->C(III)I

    move-result p0

    iget p3, p2, LP0/i;->a:I

    if-ne p1, p0, :cond_a

    sget-object v1, LP0/i;->e:LP0/i;

    goto :goto_6

    :cond_a
    iget-object v2, v0, LA0/h;->a:LB0/n;

    invoke-virtual {v2}, LB0/n;->c()Lu0/Z;

    move-result-object v2

    if-eqz v2, :cond_b

    invoke-static {v1}, LA0/a;->g(Landroid/view/ScrollCaptureSession;)Landroid/view/Surface;

    move-result-object v3

    invoke-virtual {v3}, Landroid/view/Surface;->lockHardwareCanvas()Landroid/graphics/Canvas;

    move-result-object v3

    :try_start_0
    invoke-static {}, Lb1/a;->b()Landroid/graphics/BlendMode;

    move-result-object v4

    invoke-static {v3, v4}, LA0/b;->k(Landroid/graphics/Canvas;Landroid/graphics/BlendMode;)V

    sget-object v4, Lc0/d;->a:Landroid/graphics/Canvas;

    new-instance v4, Lc0/c;

    invoke-direct {v4}, Lc0/c;-><init>()V

    iput-object v3, v4, Lc0/c;->a:Landroid/graphics/Canvas;

    int-to-float v5, p3

    neg-float v5, v5

    int-to-float v6, p1

    neg-float v6, v6

    invoke-virtual {v4, v5, v6}, Lc0/c;->j(FF)V

    const/4 v5, 0x0

    invoke-virtual {v2, v4, v5}, Lu0/Z;->N0(Lc0/r;Lf0/b;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v1}, LA0/a;->g(Landroid/view/ScrollCaptureSession;)Landroid/view/Surface;

    move-result-object v1

    invoke-virtual {v1, v3}, Landroid/view/Surface;->unlockCanvasAndPost(Landroid/graphics/Canvas;)V

    iget-object v0, v0, LA0/h;->e:LA0/k;

    iget v0, v0, LA0/k;->b:F

    invoke-static {v0}, LG2/a;->H(F)I

    move-result v0

    new-instance v1, LP0/i;

    add-int/2addr p1, v0

    add-int/2addr p0, v0

    iget p2, p2, LP0/i;->c:I

    invoke-direct {v1, p3, p1, p2, p0}, LP0/i;-><init>(IIII)V

    :goto_6
    return-object v1

    :catchall_0
    move-exception p0

    invoke-static {v1}, LA0/a;->g(Landroid/view/ScrollCaptureSession;)Landroid/view/Surface;

    move-result-object p1

    invoke-virtual {p1, v3}, Landroid/view/Surface;->unlockCanvasAndPost(Landroid/graphics/Canvas;)V

    throw p0

    :cond_b
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Could not find coordinator for semantics node."

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_c
    const-string p0, "Expected range ("

    const-string p1, ") to be \u2264 viewportSize="

    invoke-static {v4, v6, p0, p1}, Lm0/a;->d(IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_d
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p0, Ljava/lang/StringBuilder;

    const-string p1, "Expected min="

    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " \u2264 max="

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public final onScrollCaptureEnd(Ljava/lang/Runnable;)V
    .locals 4

    iget-object v0, p0, LA0/h;->d:LV2/c;

    sget-object v1, LQ2/i0;->e:LQ2/i0;

    new-instance v2, LA0/c;

    const/4 v3, 0x0

    invoke-direct {v2, p0, p1, v3}, LA0/c;-><init>(LA0/h;Ljava/lang/Runnable;Lu2/d;)V

    const/4 p1, 0x2

    invoke-static {v0, v1, v3, v2, p1}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    return-void
.end method

.method public final onScrollCaptureImageRequest(Landroid/view/ScrollCaptureSession;Landroid/os/CancellationSignal;Landroid/graphics/Rect;Ljava/util/function/Consumer;)V
    .locals 8

    iget-object v0, p0, LA0/h;->d:LV2/c;

    new-instance v7, LA0/d;

    const/4 v6, 0x0

    move-object v1, v7

    move-object v2, p0

    move-object v3, p1

    move-object v4, p3

    move-object v5, p4

    invoke-direct/range {v1 .. v6}, LA0/d;-><init>(LA0/h;Landroid/view/ScrollCaptureSession;Landroid/graphics/Rect;Ljava/util/function/Consumer;Lu2/d;)V

    const/4 p1, 0x3

    const/4 p3, 0x0

    invoke-static {v0, p3, p3, v7, p1}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    move-result-object p1

    new-instance p3, LA/J;

    const/4 p4, 0x1

    invoke-direct {p3, p4, p2}, LA/J;-><init>(ILjava/lang/Object;)V

    invoke-virtual {p1, p3}, LQ2/f0;->i(LD2/c;)LQ2/G;

    new-instance p3, LA/u;

    invoke-direct {p3, p4, p1}, LA/u;-><init>(ILjava/lang/Object;)V

    invoke-virtual {p2, p3}, Landroid/os/CancellationSignal;->setOnCancelListener(Landroid/os/CancellationSignal$OnCancelListener;)V

    return-void
.end method

.method public final onScrollCaptureSearch(Landroid/os/CancellationSignal;Ljava/util/function/Consumer;)V
    .locals 0

    iget-object p1, p0, LA0/h;->b:LP0/i;

    invoke-static {p1}, Lc0/p;->B(LP0/i;)Landroid/graphics/Rect;

    move-result-object p1

    invoke-interface {p2, p1}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    return-void
.end method

.method public final onScrollCaptureStart(Landroid/view/ScrollCaptureSession;Landroid/os/CancellationSignal;Ljava/lang/Runnable;)V
    .locals 0

    iget-object p1, p0, LA0/h;->e:LA0/k;

    const/4 p2, 0x0

    iput p2, p1, LA0/k;->b:F

    iget-object p1, p0, LA0/h;->c:LA0/m;

    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iget-object p1, p1, LA0/m;->a:LJ/j0;

    invoke-virtual {p1, p2}, LJ/j0;->setValue(Ljava/lang/Object;)V

    invoke-interface {p3}, Ljava/lang/Runnable;->run()V

    return-void
.end method
