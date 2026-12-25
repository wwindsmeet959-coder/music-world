.class public final LA0/d;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:LA0/h;

.field public final synthetic f:Landroid/view/ScrollCaptureSession;

.field public final synthetic g:Landroid/graphics/Rect;

.field public final synthetic h:Ljava/util/function/Consumer;


# direct methods
.method public constructor <init>(LA0/h;Landroid/view/ScrollCaptureSession;Landroid/graphics/Rect;Ljava/util/function/Consumer;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LA0/d;->e:LA0/h;

    iput-object p2, p0, LA0/d;->f:Landroid/view/ScrollCaptureSession;

    iput-object p3, p0, LA0/d;->g:Landroid/graphics/Rect;

    iput-object p4, p0, LA0/d;->h:Ljava/util/function/Consumer;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 6

    new-instance p1, LA0/d;

    iget-object v2, p0, LA0/d;->f:Landroid/view/ScrollCaptureSession;

    iget-object v3, p0, LA0/d;->g:Landroid/graphics/Rect;

    iget-object v4, p0, LA0/d;->h:Ljava/util/function/Consumer;

    iget-object v1, p0, LA0/d;->e:LA0/h;

    move-object v0, p1

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LA0/d;-><init>(LA0/h;Landroid/view/ScrollCaptureSession;Landroid/graphics/Rect;Ljava/util/function/Consumer;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LA0/d;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LA0/d;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LA0/d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LA0/d;->d:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, LA0/d;->f:Landroid/view/ScrollCaptureSession;

    new-instance v1, LP0/i;

    iget-object v3, p0, LA0/d;->g:Landroid/graphics/Rect;

    iget v4, v3, Landroid/graphics/Rect;->left:I

    iget v5, v3, Landroid/graphics/Rect;->top:I

    iget v6, v3, Landroid/graphics/Rect;->right:I

    iget v3, v3, Landroid/graphics/Rect;->bottom:I

    invoke-direct {v1, v4, v5, v6, v3}, LP0/i;-><init>(IIII)V

    iput v2, p0, LA0/d;->d:I

    iget-object v2, p0, LA0/d;->e:LA0/h;

    invoke-static {v2, p1, v1, p0}, LA0/h;->a(LA0/h;Landroid/view/ScrollCaptureSession;LP0/i;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    check-cast p1, LP0/i;

    invoke-static {p1}, Lc0/p;->B(LP0/i;)Landroid/graphics/Rect;

    move-result-object p1

    iget-object v0, p0, LA0/d;->h:Ljava/util/function/Consumer;

    invoke-interface {v0, p1}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
