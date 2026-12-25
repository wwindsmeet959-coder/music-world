.class public abstract Lv0/l1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Landroid/view/ViewGroup$LayoutParams;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Landroid/view/ViewGroup$LayoutParams;

    const/4 v1, -0x2

    invoke-direct {v0, v1, v1}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    sput-object v0, Lv0/l1;->a:Landroid/view/ViewGroup$LayoutParams;

    return-void
.end method

.method public static final a(Lv0/a;LJ/r;LR/a;)Lv0/j1;
    .locals 6

    sget-object v0, Lv0/n0;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_0

    const/4 v0, 0x6

    invoke-static {v2, v0, v3}, LS2/l;->a(IILS2/a;)LS2/e;

    move-result-object v0

    sget-object v2, Lv0/V;->p:Lq2/n;

    invoke-virtual {v2}, Lq2/n;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lu2/i;

    invoke-static {v2}, LQ2/y;->a(Lu2/i;)LV2/c;

    move-result-object v2

    new-instance v4, Lv0/m0;

    invoke-direct {v4, v0, v3}, Lv0/m0;-><init>(LS2/e;Lu2/d;)V

    const/4 v5, 0x3

    invoke-static {v2, v3, v3, v4, v5}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    new-instance v2, Ls0/A;

    const/4 v4, 0x6

    invoke-direct {v2, v4, v0}, Ls0/A;-><init>(ILjava/lang/Object;)V

    sget-object v0, LT/p;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget-object v4, LT/p;->h:Ljava/lang/Object;

    check-cast v4, Ljava/util/List;

    invoke-static {v4, v2}, Lr2/l;->R(Ljava/util/List;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v2

    sput-object v2, LT/p;->h:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    invoke-static {}, LT/p;->a()V

    goto :goto_0

    :catchall_0
    move-exception p0

    monitor-exit v0

    throw p0

    :cond_0
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    if-lez v0, :cond_2

    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    instance-of v1, v0, Lv0/t;

    if-eqz v1, :cond_1

    check-cast v0, Lv0/t;

    goto :goto_2

    :cond_1
    :goto_1
    move-object v0, v3

    goto :goto_2

    :cond_2
    invoke-virtual {p0}, Landroid/view/ViewGroup;->removeAllViews()V

    goto :goto_1

    :goto_2
    if-nez v0, :cond_3

    new-instance v0, Lv0/t;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {p1}, LJ/r;->h()Lu2/i;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Lv0/t;-><init>(Landroid/content/Context;Lu2/i;)V

    invoke-virtual {v0}, Lv0/t;->getView()Landroid/view/View;

    move-result-object v1

    sget-object v2, Lv0/l1;->a:Landroid/view/ViewGroup$LayoutParams;

    invoke-virtual {p0, v1, v2}, Lv0/a;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    :cond_3
    new-instance p0, LI0/h;

    invoke-virtual {v0}, Lv0/t;->getRoot()Lu0/D;

    move-result-object v1

    invoke-direct {p0, v1}, LI0/h;-><init>(Lu0/D;)V

    new-instance v1, LJ/u;

    invoke-direct {v1, p1, p0}, LJ/u;-><init>(LJ/r;LI0/h;)V

    invoke-virtual {v0}, Lv0/t;->getView()Landroid/view/View;

    move-result-object p0

    const v2, 0x7f070062

    invoke-virtual {p0, v2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object p0

    instance-of v4, p0, Lv0/j1;

    if-eqz v4, :cond_4

    move-object v3, p0

    check-cast v3, Lv0/j1;

    :cond_4
    if-nez v3, :cond_5

    new-instance v3, Lv0/j1;

    invoke-direct {v3, v0, v1}, Lv0/j1;-><init>(Lv0/t;LJ/u;)V

    invoke-virtual {v0}, Lv0/t;->getView()Landroid/view/View;

    move-result-object p0

    invoke-virtual {p0, v2, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    :cond_5
    invoke-virtual {v3, p2}, Lv0/j1;->d(LR/a;)V

    invoke-virtual {v0}, Lv0/t;->getCoroutineContext()Lu2/i;

    move-result-object p0

    invoke-virtual {p1}, LJ/r;->h()Lu2/i;

    move-result-object p2

    invoke-static {p0, p2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_6

    invoke-virtual {p1}, LJ/r;->h()Lu2/i;

    move-result-object p0

    invoke-virtual {v0, p0}, Lv0/t;->setCoroutineContext(Lu2/i;)V

    :cond_6
    return-object v3
.end method
