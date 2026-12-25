.class public Lc/p;
.super Lc/o;
.source "SourceFile"


# virtual methods
.method public b(Lc/C;Lc/C;Landroid/view/Window;Landroid/view/View;ZZ)V
    .locals 1

    const-string v0, "statusBarStyle"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string p1, "navigationBarStyle"

    invoke-static {p1, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string p1, "window"

    invoke-static {p1, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string p1, "view"

    invoke-static {p1, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p3}, Ld1/r;->m(Landroid/view/Window;)V

    const/4 p1, 0x0

    invoke-virtual {p3, p1}, Landroid/view/Window;->setStatusBarColor(I)V

    invoke-virtual {p3, p1}, Landroid/view/Window;->setNavigationBarColor(I)V

    invoke-static {p3}, Lb1/a;->e(Landroid/view/Window;)V

    invoke-static {p3}, Lb1/a;->g(Landroid/view/Window;)V

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p2, 0x1e

    if-lt p1, p2, :cond_0

    new-instance p1, Ld1/h;

    const/16 v0, 0x17

    invoke-direct {p1, v0, p4}, LA/G;-><init>(ILjava/lang/Object;)V

    iput-object p4, p1, Ld1/h;->f:Landroid/view/View;

    :cond_0
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p4, 0x23

    if-lt p1, p4, :cond_1

    new-instance p1, Ld1/Q;

    invoke-direct {p1, p3}, Ld1/P;-><init>(Landroid/view/Window;)V

    goto :goto_0

    :cond_1
    if-lt p1, p2, :cond_2

    new-instance p1, Ld1/P;

    invoke-direct {p1, p3}, Ld1/P;-><init>(Landroid/view/Window;)V

    goto :goto_0

    :cond_2
    new-instance p1, Ld1/O;

    invoke-direct {p1, p3}, Ld1/O;-><init>(Landroid/view/Window;)V

    :goto_0
    xor-int/lit8 p2, p5, 0x1

    invoke-virtual {p1, p2}, Ld1/S;->r(Z)V

    xor-int/lit8 p2, p6, 0x1

    invoke-virtual {p1, p2}, Ld1/S;->q(Z)V

    return-void
.end method
