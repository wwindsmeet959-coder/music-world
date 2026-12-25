.class public final Lv/M;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    iput p3, p0, Lv/M;->e:I

    iput-object p1, p0, Lv/M;->f:Ljava/lang/Object;

    iput-object p2, p0, Lv/M;->g:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget v0, p0, Lv/M;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ls0/P;

    const/4 v0, 0x0

    iget-object v1, p0, Lv/M;->f:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    if-eqz v1, :cond_0

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    move v3, v0

    :goto_0
    if-ge v3, v2, :cond_0

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lq2/i;

    iget-object v5, v4, Lq2/i;->d:Ljava/lang/Object;

    check-cast v5, Ls0/Q;

    iget-object v4, v4, Lq2/i;->e:Ljava/lang/Object;

    check-cast v4, LP0/h;

    iget-wide v6, v4, LP0/h;->a:J

    invoke-static {p1, v5, v6, v7}, Ls0/P;->e(Ls0/P;Ls0/Q;J)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lv/M;->g:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    if-eqz v1, :cond_2

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    :goto_1
    if-ge v0, v2, :cond_2

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lq2/i;

    iget-object v4, v3, Lq2/i;->d:Ljava/lang/Object;

    check-cast v4, Ls0/Q;

    iget-object v3, v3, Lq2/i;->e:Ljava/lang/Object;

    check-cast v3, LD2/a;

    if-eqz v3, :cond_1

    invoke-interface {v3}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LP0/h;

    iget-wide v5, v3, LP0/h;->a:J

    goto :goto_2

    :cond_1
    const-wide/16 v5, 0x0

    :goto_2
    invoke-static {p1, v4, v5, v6}, Ls0/P;->e(Ls0/P;Ls0/Q;J)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_2
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, LJ/J;

    new-instance p1, Lo/J;

    iget-object v0, p0, Lv/M;->f:Ljava/lang/Object;

    check-cast v0, LJ/c0;

    iget-object v1, p0, Lv/M;->g:Ljava/lang/Object;

    check-cast v1, Ls/i;

    const/16 v2, 0x8

    invoke-direct {p1, v0, v1, v2}, Lo/J;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    return-object p1

    :pswitch_1
    check-cast p1, Lm0/c;

    iget-object p1, p1, Lm0/c;->a:Landroid/view/KeyEvent;

    invoke-virtual {p1}, Landroid/view/InputEvent;->getDevice()Landroid/view/InputDevice;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_3

    goto/16 :goto_3

    :cond_3
    const/16 v2, 0x201

    invoke-virtual {v0, v2}, Landroid/view/InputDevice;->supportsSource(I)Z

    move-result v2

    if-nez v2, :cond_4

    goto/16 :goto_3

    :cond_4
    invoke-virtual {v0}, Landroid/view/InputDevice;->isVirtual()Z

    move-result v0

    if-eqz v0, :cond_5

    goto/16 :goto_3

    :cond_5
    invoke-static {p1}, Lm0/d;->X(Landroid/view/KeyEvent;)I

    move-result v0

    const/4 v2, 0x2

    invoke-static {v0, v2}, Lf/b;->f(II)Z

    move-result v0

    if-nez v0, :cond_6

    goto :goto_3

    :cond_6
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getSource()I

    move-result v0

    const/16 v2, 0x101

    if-ne v0, v2, :cond_7

    goto :goto_3

    :cond_7
    const/16 v0, 0x13

    invoke-static {p1, v0}, Ly/X;->k(Landroid/view/KeyEvent;I)Z

    move-result v0

    iget-object v2, p0, Lv/M;->f:Ljava/lang/Object;

    check-cast v2, La0/h;

    if-eqz v0, :cond_8

    const/4 p1, 0x5

    check-cast v2, Landroidx/compose/ui/focus/b;

    invoke-virtual {v2, p1}, Landroidx/compose/ui/focus/b;->d(I)Z

    move-result v1

    goto :goto_3

    :cond_8
    const/16 v0, 0x14

    invoke-static {p1, v0}, Ly/X;->k(Landroid/view/KeyEvent;I)Z

    move-result v0

    if-eqz v0, :cond_9

    const/4 p1, 0x6

    check-cast v2, Landroidx/compose/ui/focus/b;

    invoke-virtual {v2, p1}, Landroidx/compose/ui/focus/b;->d(I)Z

    move-result v1

    goto :goto_3

    :cond_9
    const/16 v0, 0x15

    invoke-static {p1, v0}, Ly/X;->k(Landroid/view/KeyEvent;I)Z

    move-result v0

    if-eqz v0, :cond_a

    const/4 p1, 0x3

    check-cast v2, Landroidx/compose/ui/focus/b;

    invoke-virtual {v2, p1}, Landroidx/compose/ui/focus/b;->d(I)Z

    move-result v1

    goto :goto_3

    :cond_a
    const/16 v0, 0x16

    invoke-static {p1, v0}, Ly/X;->k(Landroid/view/KeyEvent;I)Z

    move-result v0

    if-eqz v0, :cond_b

    const/4 p1, 0x4

    check-cast v2, Landroidx/compose/ui/focus/b;

    invoke-virtual {v2, p1}, Landroidx/compose/ui/focus/b;->d(I)Z

    move-result v1

    goto :goto_3

    :cond_b
    const/16 v0, 0x17

    invoke-static {p1, v0}, Ly/X;->k(Landroid/view/KeyEvent;I)Z

    move-result p1

    if-eqz p1, :cond_d

    iget-object p1, p0, Lv/M;->g:Ljava/lang/Object;

    check-cast p1, Ly/b0;

    iget-object p1, p1, Ly/b0;->c:Lv0/I0;

    if-eqz p1, :cond_c

    check-cast p1, Lv0/g0;

    invoke-virtual {p1}, Lv0/g0;->b()V

    :cond_c
    const/4 v1, 0x1

    :cond_d
    :goto_3
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_2
    check-cast p1, Ls0/P;

    iget-object v0, p0, Lv/M;->g:Ljava/lang/Object;

    check-cast v0, Ly/d0;

    iget-object v0, v0, Ly/d0;->a:LD2/a;

    iget-object v1, p0, Lv/M;->f:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    invoke-static {v1, v0}, Ly/X;->l(Ljava/util/List;LD2/a;)Ljava/util/ArrayList;

    move-result-object v0

    if-eqz v0, :cond_f

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_4
    if-ge v2, v1, :cond_f

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lq2/i;

    iget-object v4, v3, Lq2/i;->d:Ljava/lang/Object;

    check-cast v4, Ls0/Q;

    iget-object v3, v3, Lq2/i;->e:Ljava/lang/Object;

    check-cast v3, LD2/a;

    if-eqz v3, :cond_e

    invoke-interface {v3}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LP0/h;

    iget-wide v5, v3, LP0/h;->a:J

    goto :goto_5

    :cond_e
    const-wide/16 v5, 0x0

    :goto_5
    invoke-static {p1, v4, v5, v6}, Ls0/P;->e(Ls0/P;Ls0/Q;J)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_4

    :cond_f
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_3
    check-cast p1, Lm0/c;

    iget-object p1, p1, Lm0/c;->a:Landroid/view/KeyEvent;

    iget-object v0, p0, Lv/M;->f:Ljava/lang/Object;

    check-cast v0, Ly/b0;

    invoke-virtual {v0}, Ly/b0;->a()Ly/P;

    move-result-object v0

    sget-object v1, Ly/P;->e:Ly/P;

    if-ne v0, v1, :cond_10

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v0

    const/4 v1, 0x4

    if-ne v0, v1, :cond_10

    invoke-static {p1}, Lm0/d;->X(Landroid/view/KeyEvent;)I

    move-result p1

    const/4 v0, 0x1

    invoke-static {p1, v0}, Lf/b;->f(II)Z

    move-result p1

    if-eqz p1, :cond_10

    iget-object p1, p0, Lv/M;->g:Ljava/lang/Object;

    check-cast p1, LC/X;

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, LC/X;->e(Lb0/c;)V

    goto :goto_6

    :cond_10
    const/4 v0, 0x0

    :goto_6
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_4
    check-cast p1, Lv0/l;

    iget-object v0, p0, Lv/M;->f:Ljava/lang/Object;

    check-cast v0, Lv0/j1;

    iget-boolean v1, v0, Lv0/j1;->f:Z

    if-nez v1, :cond_12

    iget-object p1, p1, Lv0/l;->a:Landroidx/lifecycle/t;

    invoke-interface {p1}, Landroidx/lifecycle/t;->a()Landroidx/lifecycle/N;

    move-result-object p1

    iget-object v1, p0, Lv/M;->g:Ljava/lang/Object;

    check-cast v1, LR/a;

    iput-object v1, v0, Lv0/j1;->h:LR/a;

    iget-object v2, v0, Lv0/j1;->g:Landroidx/lifecycle/N;

    if-nez v2, :cond_11

    iput-object p1, v0, Lv0/j1;->g:Landroidx/lifecycle/N;

    invoke-virtual {p1, v0}, Landroidx/lifecycle/N;->a(Landroidx/lifecycle/s;)V

    goto :goto_7

    :cond_11
    invoke-virtual {p1}, Landroidx/lifecycle/N;->f()Landroidx/lifecycle/o;

    move-result-object p1

    sget-object v2, Landroidx/lifecycle/o;->f:Landroidx/lifecycle/o;

    invoke-virtual {p1, v2}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result p1

    if-ltz p1, :cond_12

    new-instance p1, Lv0/i1;

    const/4 v2, 0x1

    invoke-direct {p1, v0, v1, v2}, Lv0/i1;-><init>(Lv0/j1;LR/a;I)V

    new-instance v1, LR/a;

    const v2, -0x773f589e

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3, p1}, LR/a;-><init>(IZLq2/e;)V

    iget-object p1, v0, Lv0/j1;->e:LJ/u;

    invoke-virtual {p1, v1}, LJ/u;->j(LR/a;)V

    :cond_12
    :goto_7
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_5
    check-cast p1, Ljava/lang/Throwable;

    iget-object p1, p0, Lv/M;->f:Ljava/lang/Object;

    check-cast p1, LJ/l0;

    iget-object p1, p1, LJ/l0;->e:Ljava/lang/Object;

    check-cast p1, Landroid/view/Choreographer;

    iget-object v0, p0, Lv/M;->g:Ljava/lang/Object;

    check-cast v0, LJ/C;

    invoke-virtual {p1, v0}, Landroid/view/Choreographer;->removeFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_6
    check-cast p1, Ljava/lang/Throwable;

    iget-object p1, p0, Lv/M;->f:Ljava/lang/Object;

    check-cast p1, Lv0/V;

    iget-object v0, p0, Lv/M;->g:Ljava/lang/Object;

    check-cast v0, LJ/C;

    iget-object v1, p1, Lv0/V;->h:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object p1, p1, Lv0/V;->j:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v1

    throw p1

    :pswitch_7
    check-cast p1, Ljava/lang/Throwable;

    iget-object p1, p0, Lv/M;->f:Ljava/lang/Object;

    check-cast p1, Lv0/q0;

    iget-object v0, p1, Lv0/q0;->c:Ljava/lang/Object;

    monitor-enter v0

    const/4 v1, 0x1

    :try_start_1
    iput-boolean v1, p1, Lv0/q0;->e:Z

    iget-object v1, p1, Lv0/q0;->d:LL/d;

    iget v2, v1, LL/d;->f:I

    if-lez v2, :cond_15

    iget-object v1, v1, LL/d;->d:[Ljava/lang/Object;

    const/4 v3, 0x0

    :cond_13
    aget-object v4, v1, v3

    check-cast v4, Ljava/lang/ref/WeakReference;

    invoke-virtual {v4}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LJ0/p;

    if-eqz v4, :cond_14

    iget-object v5, v4, LJ0/p;->b:LA/K;

    if-eqz v5, :cond_14

    invoke-virtual {v4, v5}, LJ0/p;->a(LA/K;)V

    const/4 v5, 0x0

    iput-object v5, v4, LJ0/p;->b:LA/K;

    :cond_14
    add-int/lit8 v3, v3, 0x1

    if-lt v3, v2, :cond_13

    goto :goto_8

    :catchall_1
    move-exception p1

    goto :goto_9

    :cond_15
    :goto_8
    iget-object p1, p1, Lv0/q0;->d:LL/d;

    invoke-virtual {p1}, LL/d;->h()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit v0

    iget-object p1, p0, Lv/M;->g:Ljava/lang/Object;

    check-cast p1, Lv0/Q;

    iget-object p1, p1, Lv0/Q;->e:LJ0/x;

    iget-object p1, p1, LJ0/x;->a:LJ0/r;

    invoke-interface {p1}, LJ0/r;->h()V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :goto_9
    monitor-exit v0

    throw p1

    :pswitch_8
    check-cast p1, LQ2/w;

    new-instance p1, Lv0/q0;

    new-instance v0, Lp/K;

    iget-object v1, p0, Lv/M;->g:Ljava/lang/Object;

    check-cast v1, Lv0/Q;

    const/16 v2, 0xa

    invoke-direct {v0, v2, v1}, Lp/K;-><init>(ILjava/lang/Object;)V

    iget-object v1, p0, Lv/M;->f:Ljava/lang/Object;

    check-cast v1, LA/H;

    invoke-direct {p1, v1, v0}, Lv0/q0;-><init>(LA/H;Lp/K;)V

    return-object p1

    :pswitch_9
    check-cast p1, LJ/J;

    iget-object p1, p0, Lv/M;->f:Ljava/lang/Object;

    check-cast p1, Landroid/content/Context;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    iget-object v1, p0, Lv/M;->g:Ljava/lang/Object;

    check-cast v1, Lv0/N;

    invoke-virtual {v0, v1}, Landroid/content/Context;->registerComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    new-instance v0, Lo/J;

    const/4 v2, 0x7

    invoke-direct {v0, p1, v1, v2}, Lo/J;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    return-object v0

    :pswitch_a
    check-cast p1, LJ/J;

    iget-object p1, p0, Lv/M;->f:Ljava/lang/Object;

    check-cast p1, Landroid/content/Context;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    iget-object v1, p0, Lv/M;->g:Ljava/lang/Object;

    check-cast v1, Lv0/M;

    invoke-virtual {v0, v1}, Landroid/content/Context;->registerComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    new-instance v0, Lo/J;

    const/4 v2, 0x6

    invoke-direct {v0, p1, v1, v2}, Lo/J;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    return-object v0

    :pswitch_b
    check-cast p1, LJ/J;

    iget-object p1, p0, Lv/M;->f:Ljava/lang/Object;

    check-cast p1, Lv/N;

    iget-object v0, p1, Lv/N;->c:Ljava/util/LinkedHashSet;

    iget-object v1, p0, Lv/M;->g:Ljava/lang/Object;

    invoke-interface {v0, v1}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    new-instance v0, Lo/J;

    const/4 v2, 0x5

    invoke-direct {v0, p1, v1, v2}, Lo/J;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
