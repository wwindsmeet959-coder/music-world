.class public Lc/n;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public a(Landroid/view/Window;)V
    .locals 0

    return-void
.end method

.method public b(Lc/C;Lc/C;Landroid/view/Window;Landroid/view/View;ZZ)V
    .locals 1

    const-string v0, "statusBarStyle"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "navigationBarStyle"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "window"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "view"

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p3}, Ld1/r;->m(Landroid/view/Window;)V

    if-eqz p5, :cond_0

    iget p1, p1, Lc/C;->b:I

    goto :goto_0

    :cond_0
    iget p1, p1, Lc/C;->a:I

    :goto_0
    invoke-virtual {p3, p1}, Landroid/view/Window;->setStatusBarColor(I)V

    if-eqz p6, :cond_1

    iget p1, p2, Lc/C;->b:I

    goto :goto_1

    :cond_1
    iget p1, p2, Lc/C;->a:I

    :goto_1
    invoke-virtual {p3, p1}, Landroid/view/Window;->setNavigationBarColor(I)V

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p2, 0x1e

    if-lt p1, p2, :cond_2

    new-instance p1, Ld1/h;

    const/16 v0, 0x17

    invoke-direct {p1, v0, p4}, LA/G;-><init>(ILjava/lang/Object;)V

    iput-object p4, p1, Ld1/h;->f:Landroid/view/View;

    :cond_2
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p4, 0x23

    if-lt p1, p4, :cond_3

    new-instance p1, Ld1/Q;

    invoke-direct {p1, p3}, Ld1/P;-><init>(Landroid/view/Window;)V

    goto :goto_2

    :cond_3
    if-lt p1, p2, :cond_4

    new-instance p1, Ld1/P;

    invoke-direct {p1, p3}, Ld1/P;-><init>(Landroid/view/Window;)V

    goto :goto_2

    :cond_4
    new-instance p1, Ld1/O;

    invoke-direct {p1, p3}, Ld1/O;-><init>(Landroid/view/Window;)V

    :goto_2
    xor-int/lit8 p2, p5, 0x1

    invoke-virtual {p1, p2}, Ld1/S;->r(Z)V

    xor-int/lit8 p2, p6, 0x1

    invoke-virtual {p1, p2}, Ld1/S;->q(Z)V

    return-void
.end method
