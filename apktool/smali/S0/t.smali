.class public final LS0/t;
.super Lv0/a;
.source "SourceFile"


# instance fields
.field public A:Ljava/lang/Object;

.field public final B:LJ/j0;

.field public C:Z

.field public final D:[I

.field public l:LD2/a;

.field public m:LS0/x;

.field public n:Ljava/lang/String;

.field public final o:Landroid/view/View;

.field public final p:LS0/v;

.field public final q:Landroid/view/WindowManager;

.field public final r:Landroid/view/WindowManager$LayoutParams;

.field public s:LS0/w;

.field public t:LP0/k;

.field public final u:LJ/j0;

.field public final v:LJ/j0;

.field public w:LP0/i;

.field public final x:LJ/G;

.field public final y:Landroid/graphics/Rect;

.field public final z:LT/w;


# direct methods
.method public constructor <init>(LD2/a;LS0/x;Ljava/lang/String;Landroid/view/View;LP0/b;LS0/w;Ljava/util/UUID;)V
    .locals 4

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    if-lt v0, v1, :cond_0

    new-instance v0, LS0/u;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    goto :goto_0

    :cond_0
    new-instance v0, LS0/v;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    :goto_0
    invoke-virtual {p4}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-direct {p0, v1, v2, v3}, Lv0/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    iput-object p1, p0, LS0/t;->l:LD2/a;

    iput-object p2, p0, LS0/t;->m:LS0/x;

    iput-object p3, p0, LS0/t;->n:Ljava/lang/String;

    iput-object p4, p0, LS0/t;->o:Landroid/view/View;

    iput-object v0, p0, LS0/t;->p:LS0/v;

    invoke-virtual {p4}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    const-string p2, "window"

    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    const-string p2, "null cannot be cast to non-null type android.view.WindowManager"

    invoke-static {p2, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p1, Landroid/view/WindowManager;

    iput-object p1, p0, LS0/t;->q:Landroid/view/WindowManager;

    new-instance p1, Landroid/view/WindowManager$LayoutParams;

    invoke-direct {p1}, Landroid/view/WindowManager$LayoutParams;-><init>()V

    const p2, 0x800033

    iput p2, p1, Landroid/view/WindowManager$LayoutParams;->gravity:I

    iget-object p2, p0, LS0/t;->m:LS0/x;

    invoke-static {p4}, LS0/k;->b(Landroid/view/View;)Z

    move-result p3

    iget-boolean v0, p2, LS0/x;->b:Z

    iget p2, p2, LS0/x;->a:I

    if-eqz v0, :cond_1

    if-eqz p3, :cond_1

    or-int/lit16 p2, p2, 0x2000

    goto :goto_1

    :cond_1
    if-eqz v0, :cond_2

    if-nez p3, :cond_2

    and-int/lit16 p2, p2, -0x2001

    :cond_2
    :goto_1
    iput p2, p1, Landroid/view/WindowManager$LayoutParams;->flags:I

    const/16 p2, 0x3ea

    iput p2, p1, Landroid/view/WindowManager$LayoutParams;->type:I

    invoke-virtual {p4}, Landroid/view/View;->getApplicationWindowToken()Landroid/os/IBinder;

    move-result-object p2

    iput-object p2, p1, Landroid/view/WindowManager$LayoutParams;->token:Landroid/os/IBinder;

    const/4 p2, -0x2

    iput p2, p1, Landroid/view/WindowManager$LayoutParams;->width:I

    iput p2, p1, Landroid/view/WindowManager$LayoutParams;->height:I

    const/4 p2, -0x3

    iput p2, p1, Landroid/view/WindowManager$LayoutParams;->format:I

    invoke-virtual {p4}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const p3, 0x7f0b000d

    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/view/WindowManager$LayoutParams;->setTitle(Ljava/lang/CharSequence;)V

    iput-object p1, p0, LS0/t;->r:Landroid/view/WindowManager$LayoutParams;

    iput-object p6, p0, LS0/t;->s:LS0/w;

    sget-object p1, LP0/k;->d:LP0/k;

    iput-object p1, p0, LS0/t;->t:LP0/k;

    sget-object p1, LJ/W;->i:LJ/W;

    invoke-static {v2, p1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p2

    iput-object p2, p0, LS0/t;->u:LJ/j0;

    invoke-static {v2, p1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p2

    iput-object p2, p0, LS0/t;->v:LJ/j0;

    new-instance p2, LA/z;

    const/16 p3, 0xf

    invoke-direct {p2, p3, p0}, LA/z;-><init>(ILjava/lang/Object;)V

    invoke-static {p2}, LJ/d;->F(LD2/a;)LJ/G;

    move-result-object p2

    iput-object p2, p0, LS0/t;->x:LJ/G;

    const/16 p2, 0x8

    int-to-float p2, p2

    new-instance p3, Landroid/graphics/Rect;

    invoke-direct {p3}, Landroid/graphics/Rect;-><init>()V

    iput-object p3, p0, LS0/t;->y:Landroid/graphics/Rect;

    new-instance p3, LT/w;

    new-instance p6, LS0/g;

    const/4 v0, 0x2

    invoke-direct {p6, p0, v0}, LS0/g;-><init>(LS0/t;I)V

    invoke-direct {p3, p6}, LT/w;-><init>(LD2/c;)V

    iput-object p3, p0, LS0/t;->z:LT/w;

    const p3, 0x1020002

    invoke-virtual {p0, p3}, Landroid/view/View;->setId(I)V

    invoke-static {p4}, Landroidx/lifecycle/N;->e(Landroid/view/View;)Landroidx/lifecycle/t;

    move-result-object p3

    const p6, 0x7f07005d

    invoke-virtual {p0, p6, p3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    sget-object p3, Landroidx/lifecycle/Z;->h:Landroidx/lifecycle/Z;

    invoke-static {p4, p3}, LM2/l;->f0(Ljava/lang/Object;LD2/c;)LM2/j;

    move-result-object p3

    sget-object p6, Landroidx/lifecycle/Z;->i:Landroidx/lifecycle/Z;

    invoke-static {p3, p6}, LM2/l;->g0(LM2/j;LD2/c;)LM2/g;

    move-result-object p3

    invoke-static {p3}, LM2/l;->e0(LM2/g;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Landroidx/lifecycle/Y;

    const p6, 0x7f070060

    invoke-virtual {p0, p6, p3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    invoke-static {p4}, Le1/f;->j(Landroid/view/View;)Lx1/f;

    move-result-object p3

    const p4, 0x7f07005f

    invoke-virtual {p0, p4, p3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    new-instance p3, Ljava/lang/StringBuilder;

    const-string p4, "Popup:"

    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    const p4, 0x7f07002d

    invoke-virtual {p0, p4, p3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    invoke-interface {p5, p2}, LP0/b;->E(F)F

    move-result p2

    invoke-virtual {p0, p2}, Landroid/view/View;->setElevation(F)V

    new-instance p2, LS0/p;

    const/4 p3, 0x0

    invoke-direct {p2, p3}, LS0/p;-><init>(I)V

    invoke-virtual {p0, p2}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    sget-object p2, LS0/o;->a:LR/a;

    invoke-static {p2, p1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, LS0/t;->B:LJ/j0;

    const/4 p1, 0x2

    new-array p1, p1, [I

    iput-object p1, p0, LS0/t;->D:[I

    return-void
.end method

.method public static final synthetic g(LS0/t;)Ls0/r;
    .locals 0

    invoke-direct {p0}, LS0/t;->getParentLayoutCoordinates()Ls0/r;

    move-result-object p0

    return-object p0
.end method

.method private final getContent()LD2/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LD2/e;"
        }
    .end annotation

    iget-object v0, p0, LS0/t;->B:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LD2/e;

    return-object v0
.end method

.method private final getDisplayHeight()I
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v1

    iget v1, v1, Landroid/content/res/Configuration;->screenHeightDp:I

    int-to-float v1, v1

    mul-float/2addr v1, v0

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v0

    return v0
.end method

.method private final getDisplayWidth()I
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v1

    iget v1, v1, Landroid/content/res/Configuration;->screenWidthDp:I

    int-to-float v1, v1

    mul-float/2addr v1, v0

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v0

    return v0
.end method

.method public static synthetic getParams$ui_release$annotations()V
    .locals 0

    return-void
.end method

.method private final getParentLayoutCoordinates()Ls0/r;
    .locals 1

    iget-object v0, p0, LS0/t;->v:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls0/r;

    return-object v0
.end method

.method private final setContent(LD2/e;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LD2/e;",
            ")V"
        }
    .end annotation

    iget-object v0, p0, LS0/t;->B:LJ/j0;

    invoke-virtual {v0, p1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method private final setParentLayoutCoordinates(Ls0/r;)V
    .locals 1

    iget-object v0, p0, LS0/t;->v:LJ/j0;

    invoke-virtual {v0, p1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final a(LJ/p;I)V
    .locals 2

    const v0, -0x331e2520

    invoke-virtual {p1, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p2, 0x6

    const/4 v1, 0x2

    if-nez v0, :cond_1

    invoke-virtual {p1, p0}, LJ/p;->i(Ljava/lang/Object;)Z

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

    goto :goto_3

    :cond_3
    :goto_2
    invoke-direct {p0}, LS0/t;->getContent()LD2/e;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, p1, v1}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_3
    invoke-virtual {p1}, LJ/p;->u()LJ/s0;

    move-result-object p1

    if-eqz p1, :cond_4

    new-instance v0, LS0/q;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p2, v1}, LS0/q;-><init>(Ljava/lang/Object;II)V

    iput-object v0, p1, LJ/s0;->d:LD2/e;

    :cond_4
    return-void
.end method

.method public final d(ZIIII)V
    .locals 0

    invoke-super/range {p0 .. p5}, Lv0/a;->d(ZIIII)V

    iget-object p1, p0, LS0/t;->m:LS0/x;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p1

    if-nez p1, :cond_0

    return-void

    :cond_0
    iget-object p2, p0, LS0/t;->r:Landroid/view/WindowManager$LayoutParams;

    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    move-result p3

    iput p3, p2, Landroid/view/WindowManager$LayoutParams;->width:I

    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    move-result p1

    iput p1, p2, Landroid/view/WindowManager$LayoutParams;->height:I

    iget-object p1, p0, LS0/t;->p:LS0/v;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p0, LS0/t;->q:Landroid/view/WindowManager;

    invoke-interface {p1, p0, p2}, Landroid/view/ViewManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method public final dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 2

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v0

    const/4 v1, 0x4

    if-ne v0, v1, :cond_4

    iget-object v0, p0, LS0/t;->m:LS0/x;

    iget-boolean v0, v0, LS0/x;->c:Z

    if-eqz v0, :cond_4

    invoke-virtual {p0}, Landroid/view/View;->getKeyDispatcherState()Landroid/view/KeyEvent$DispatcherState;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, Landroid/view/View;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    move-result p1

    return p1

    :cond_0
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_2

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getRepeatCount()I

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p0}, Landroid/view/View;->getKeyDispatcherState()Landroid/view/KeyEvent$DispatcherState;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1, p0}, Landroid/view/KeyEvent$DispatcherState;->startTracking(Landroid/view/KeyEvent;Ljava/lang/Object;)V

    :cond_1
    return v1

    :cond_2
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    move-result v0

    if-ne v0, v1, :cond_4

    invoke-virtual {p0}, Landroid/view/View;->getKeyDispatcherState()Landroid/view/KeyEvent$DispatcherState;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {v0, p1}, Landroid/view/KeyEvent$DispatcherState;->isTracking(Landroid/view/KeyEvent;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {p1}, Landroid/view/KeyEvent;->isCanceled()Z

    move-result v0

    if-nez v0, :cond_4

    iget-object p1, p0, LS0/t;->l:LD2/a;

    if-eqz p1, :cond_3

    invoke-interface {p1}, LD2/a;->a()Ljava/lang/Object;

    :cond_3
    return v1

    :cond_4
    invoke-super {p0, p1}, Landroid/view/View;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    move-result p1

    return p1
.end method

.method public final e(II)V
    .locals 1

    iget-object p1, p0, LS0/t;->m:LS0/x;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-direct {p0}, LS0/t;->getDisplayWidth()I

    move-result p1

    const/high16 p2, -0x80000000

    invoke-static {p1, p2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p1

    invoke-direct {p0}, LS0/t;->getDisplayHeight()I

    move-result v0

    invoke-static {v0, p2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p2

    invoke-super {p0, p1, p2}, Lv0/a;->e(II)V

    return-void
.end method

.method public final getCanCalculatePosition()Z
    .locals 1

    iget-object v0, p0, LS0/t;->x:LJ/G;

    invoke-virtual {v0}, LJ/G;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final getParams$ui_release()Landroid/view/WindowManager$LayoutParams;
    .locals 1

    iget-object v0, p0, LS0/t;->r:Landroid/view/WindowManager$LayoutParams;

    return-object v0
.end method

.method public final getParentLayoutDirection()LP0/k;
    .locals 1

    iget-object v0, p0, LS0/t;->t:LP0/k;

    return-object v0
.end method

.method public final getPopupContentSize-bOM6tXw()LP0/j;
    .locals 1

    iget-object v0, p0, LS0/t;->u:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LP0/j;

    return-object v0
.end method

.method public final getPositionProvider()LS0/w;
    .locals 1

    iget-object v0, p0, LS0/t;->s:LS0/w;

    return-object v0
.end method

.method public getShouldCreateCompositionOnAttachedToWindow()Z
    .locals 1

    iget-boolean v0, p0, LS0/t;->C:Z

    return v0
.end method

.method public getSubCompositionView()Lv0/a;
    .locals 0

    return-object p0
.end method

.method public final getTestTag()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LS0/t;->n:Ljava/lang/String;

    return-object v0
.end method

.method public bridge synthetic getViewRoot()Landroid/view/View;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final h(LJ/n;LR/a;)V
    .locals 0

    invoke-virtual {p0, p1}, Lv0/a;->setParentCompositionContext(LJ/r;)V

    invoke-direct {p0, p2}, LS0/t;->setContent(LD2/e;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, LS0/t;->C:Z

    return-void
.end method

.method public final i(LD2/a;LS0/x;Ljava/lang/String;LP0/k;)V
    .locals 1

    iput-object p1, p0, LS0/t;->l:LD2/a;

    iput-object p3, p0, LS0/t;->n:Ljava/lang/String;

    iget-object p1, p0, LS0/t;->m:LS0/x;

    invoke-static {p1, p2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p0, LS0/t;->r:Landroid/view/WindowManager$LayoutParams;

    iput-object p2, p0, LS0/t;->m:LS0/x;

    iget-object p3, p0, LS0/t;->o:Landroid/view/View;

    invoke-static {p3}, LS0/k;->b(Landroid/view/View;)Z

    move-result p3

    iget-boolean v0, p2, LS0/x;->b:Z

    iget p2, p2, LS0/x;->a:I

    if-eqz v0, :cond_1

    if-eqz p3, :cond_1

    or-int/lit16 p2, p2, 0x2000

    goto :goto_0

    :cond_1
    if-eqz v0, :cond_2

    if-nez p3, :cond_2

    and-int/lit16 p2, p2, -0x2001

    :cond_2
    :goto_0
    iput p2, p1, Landroid/view/WindowManager$LayoutParams;->flags:I

    iget-object p2, p0, LS0/t;->p:LS0/v;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p2, p0, LS0/t;->q:Landroid/view/WindowManager;

    invoke-interface {p2, p0, p1}, Landroid/view/ViewManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    :goto_1
    invoke-virtual {p4}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    if-eqz p1, :cond_4

    const/4 p2, 0x1

    if-ne p1, p2, :cond_3

    goto :goto_2

    :cond_3
    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1

    :cond_4
    const/4 p2, 0x0

    :goto_2
    invoke-super {p0, p2}, Landroid/view/View;->setLayoutDirection(I)V

    return-void
.end method

.method public final j()V
    .locals 9

    invoke-direct {p0}, LS0/t;->getParentLayoutCoordinates()Ls0/r;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-interface {v0}, Ls0/r;->U()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-interface {v0}, Ls0/r;->Y()J

    move-result-wide v1

    const-wide/16 v3, 0x0

    invoke-interface {v0, v3, v4}, Ls0/r;->i(J)J

    move-result-wide v3

    invoke-static {v3, v4}, Lb0/c;->d(J)F

    move-result v0

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    invoke-static {v3, v4}, Lb0/c;->e(J)F

    move-result v3

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    invoke-static {v0, v3}, Landroid/support/v4/media/session/b;->d(II)J

    move-result-wide v3

    new-instance v0, LP0/i;

    const/16 v5, 0x20

    shr-long v6, v3, v5

    long-to-int v6, v6

    const-wide v7, 0xffffffffL

    and-long/2addr v3, v7

    long-to-int v3, v3

    shr-long v4, v1, v5

    long-to-int v4, v4

    add-int/2addr v4, v6

    and-long/2addr v1, v7

    long-to-int v1, v1

    add-int/2addr v1, v3

    invoke-direct {v0, v6, v3, v4, v1}, LP0/i;-><init>(IIII)V

    iget-object v1, p0, LS0/t;->w:LP0/i;

    invoke-virtual {v0, v1}, LP0/i;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    iput-object v0, p0, LS0/t;->w:LP0/i;

    invoke-virtual {p0}, LS0/t;->l()V

    :cond_2
    :goto_1
    return-void
.end method

.method public final k(Ls0/r;)V
    .locals 0

    invoke-direct {p0, p1}, LS0/t;->setParentLayoutCoordinates(Ls0/r;)V

    invoke-virtual {p0}, LS0/t;->j()V

    return-void
.end method

.method public final l()V
    .locals 14

    iget-object v3, p0, LS0/t;->w:LP0/i;

    if-nez v3, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, LS0/t;->getPopupContentSize-bOM6tXw()LP0/j;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-object v8, p0, LS0/t;->p:LS0/v;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, p0, LS0/t;->o:Landroid/view/View;

    iget-object v2, p0, LS0/t;->y:Landroid/graphics/Rect;

    invoke-virtual {v1, v2}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    iget v1, v2, Landroid/graphics/Rect;->left:I

    iget v4, v2, Landroid/graphics/Rect;->top:I

    iget v5, v2, Landroid/graphics/Rect;->right:I

    iget v2, v2, Landroid/graphics/Rect;->bottom:I

    sub-int/2addr v5, v1

    sub-int/2addr v2, v4

    invoke-static {v5, v2}, Lp3/d;->f(II)J

    move-result-wide v9

    new-instance v11, LE2/v;

    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    const-wide/16 v1, 0x0

    iput-wide v1, v11, LE2/v;->d:J

    sget-object v12, LS0/e;->j:LS0/e;

    new-instance v13, LS0/s;

    iget-wide v6, v0, LP0/j;->a:J

    move-object v0, v13

    move-object v1, v11

    move-object v2, p0

    move-wide v4, v9

    invoke-direct/range {v0 .. v7}, LS0/s;-><init>(LE2/v;LS0/t;LP0/i;JJ)V

    iget-object v0, p0, LS0/t;->z:LT/w;

    invoke-virtual {v0, p0, v12, v13}, LT/w;->c(Ljava/lang/Object;LD2/c;LD2/a;)V

    iget-object v0, p0, LS0/t;->r:Landroid/view/WindowManager$LayoutParams;

    iget-wide v1, v11, LE2/v;->d:J

    const/16 v3, 0x20

    shr-long v4, v1, v3

    long-to-int v4, v4

    iput v4, v0, Landroid/view/WindowManager$LayoutParams;->x:I

    const-wide v4, 0xffffffffL

    and-long/2addr v1, v4

    long-to-int v1, v1

    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->y:I

    iget-object v1, p0, LS0/t;->m:LS0/x;

    iget-boolean v1, v1, LS0/x;->e:Z

    if-eqz v1, :cond_1

    shr-long v1, v9, v3

    long-to-int v1, v1

    and-long v2, v9, v4

    long-to-int v2, v2

    invoke-virtual {v8, p0, v1, v2}, LS0/v;->a(LS0/t;II)V

    :cond_1
    iget-object v1, p0, LS0/t;->q:Landroid/view/WindowManager;

    invoke-interface {v1, p0, v0}, Landroid/view/ViewManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    :cond_2
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 2

    invoke-super {p0}, Lv0/a;->onAttachedToWindow()V

    iget-object v0, p0, LS0/t;->z:LT/w;

    invoke-virtual {v0}, LT/w;->d()V

    iget-object v0, p0, LS0/t;->m:LS0/x;

    iget-boolean v0, v0, LS0/x;->c:Z

    if-eqz v0, :cond_2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x21

    if-ge v0, v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LS0/t;->A:Ljava/lang/Object;

    if-nez v0, :cond_1

    iget-object v0, p0, LS0/t;->l:LD2/a;

    invoke-static {v0}, LS0/m;->a(LD2/a;)Landroid/window/OnBackInvokedCallback;

    move-result-object v0

    iput-object v0, p0, LS0/t;->A:Ljava/lang/Object;

    :cond_1
    iget-object v0, p0, LS0/t;->A:Ljava/lang/Object;

    invoke-static {p0, v0}, LS0/m;->b(Landroid/view/View;Ljava/lang/Object;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    iget-object v0, p0, LS0/t;->z:LT/w;

    iget-object v1, v0, LT/w;->g:LT/h;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, LT/h;->a()V

    :cond_0
    invoke-virtual {v0}, LT/w;->b()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x21

    if-lt v0, v1, :cond_1

    iget-object v0, p0, LS0/t;->A:Ljava/lang/Object;

    invoke-static {p0, v0}, LS0/m;->c(Landroid/view/View;Ljava/lang/Object;)V

    :cond_1
    const/4 v0, 0x0

    iput-object v0, p0, LS0/t;->A:Ljava/lang/Object;

    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 4

    iget-object v0, p0, LS0/t;->m:LS0/x;

    iget-boolean v0, v0, LS0/x;->d:Z

    if-nez v0, :cond_0

    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1

    :cond_0
    const/4 v0, 0x1

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v1

    if-nez v1, :cond_3

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v1

    const/4 v2, 0x0

    cmpg-float v1, v1, v2

    if-ltz v1, :cond_1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v3

    int-to-float v3, v3

    cmpl-float v1, v1, v3

    if-gez v1, :cond_1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v1

    cmpg-float v1, v1, v2

    if-ltz v1, :cond_1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v2

    int-to-float v2, v2

    cmpl-float v1, v1, v2

    if-ltz v1, :cond_3

    :cond_1
    iget-object p1, p0, LS0/t;->l:LD2/a;

    if-eqz p1, :cond_2

    invoke-interface {p1}, LD2/a;->a()Ljava/lang/Object;

    :cond_2
    return v0

    :cond_3
    if-eqz p1, :cond_5

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v1

    const/4 v2, 0x4

    if-ne v1, v2, :cond_5

    iget-object p1, p0, LS0/t;->l:LD2/a;

    if-eqz p1, :cond_4

    invoke-interface {p1}, LD2/a;->a()Ljava/lang/Object;

    :cond_4
    return v0

    :cond_5
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public setLayoutDirection(I)V
    .locals 0

    return-void
.end method

.method public final setParentLayoutDirection(LP0/k;)V
    .locals 0

    iput-object p1, p0, LS0/t;->t:LP0/k;

    return-void
.end method

.method public final setPopupContentSize-fhxjrPA(LP0/j;)V
    .locals 1

    iget-object v0, p0, LS0/t;->u:LJ/j0;

    invoke-virtual {v0, p1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final setPositionProvider(LS0/w;)V
    .locals 0

    iput-object p1, p0, LS0/t;->s:LS0/w;

    return-void
.end method

.method public final setTestTag(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, LS0/t;->n:Ljava/lang/String;

    return-void
.end method
