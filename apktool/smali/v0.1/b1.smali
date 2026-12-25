.class public final Lv0/b1;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LE2/w;

.field public final synthetic g:LJ/z0;

.field public final synthetic h:Landroidx/lifecycle/t;

.field public final synthetic i:Lv0/c1;

.field public final synthetic j:Landroid/view/View;


# direct methods
.method public constructor <init>(LE2/w;LJ/z0;Landroidx/lifecycle/t;Lv0/c1;Landroid/view/View;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lv0/b1;->f:LE2/w;

    iput-object p2, p0, Lv0/b1;->g:LJ/z0;

    iput-object p3, p0, Lv0/b1;->h:Landroidx/lifecycle/t;

    iput-object p4, p0, Lv0/b1;->i:Lv0/c1;

    iput-object p5, p0, Lv0/b1;->j:Landroid/view/View;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 8

    new-instance v7, Lv0/b1;

    iget-object v4, p0, Lv0/b1;->i:Lv0/c1;

    iget-object v5, p0, Lv0/b1;->j:Landroid/view/View;

    iget-object v1, p0, Lv0/b1;->f:LE2/w;

    iget-object v2, p0, Lv0/b1;->g:LJ/z0;

    iget-object v3, p0, Lv0/b1;->h:Landroidx/lifecycle/t;

    move-object v0, v7

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, Lv0/b1;-><init>(LE2/w;LJ/z0;Landroidx/lifecycle/t;Lv0/c1;Landroid/view/View;Lu2/d;)V

    iput-object p1, v7, Lv0/b1;->e:Ljava/lang/Object;

    return-object v7
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lv0/b1;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lv0/b1;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lv0/b1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lv0/b1;->d:I

    iget-object v2, p0, Lv0/b1;->h:Landroidx/lifecycle/t;

    sget-object v3, Lq2/y;->a:Lq2/y;

    const/4 v4, 0x0

    iget-object v5, p0, Lv0/b1;->i:Lv0/c1;

    const/4 v6, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v6, :cond_0

    iget-object v0, p0, Lv0/b1;->e:Ljava/lang/Object;

    check-cast v0, LQ2/X;

    :try_start_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_4

    :catchall_0
    move-exception p1

    goto/16 :goto_6

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lv0/b1;->e:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    :try_start_1
    iget-object v1, p0, Lv0/b1;->f:LE2/w;

    iget-object v1, v1, LE2/w;->d:Ljava/lang/Object;

    check-cast v1, Lv0/t0;

    if-eqz v1, :cond_2

    iget-object v7, p0, Lv0/b1;->j:Landroid/view/View;

    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v7

    invoke-virtual {v7}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v7

    invoke-static {v7}, Lv0/f1;->a(Landroid/content/Context;)LT2/O;

    move-result-object v7

    invoke-interface {v7}, LT2/O;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    iget-object v9, v1, Lv0/t0;->d:LJ/f0;

    invoke-virtual {v9, v8}, LJ/f0;->i(F)V

    new-instance v8, Lv0/a1;

    invoke-direct {v8, v7, v1, v4}, Lv0/a1;-><init>(LT2/O;Lv0/t0;Lu2/d;)V

    const/4 v1, 0x3

    invoke-static {p1, v4, v4, v8, v1}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :goto_0
    move-object v0, v4

    goto :goto_6

    :catchall_1
    move-exception p1

    goto :goto_0

    :cond_2
    move-object p1, v4

    :goto_1
    :try_start_2
    iget-object v1, p0, Lv0/b1;->g:LJ/z0;

    iput-object p1, p0, Lv0/b1;->e:Ljava/lang/Object;

    iput v6, p0, Lv0/b1;->d:I

    new-instance v6, LJ/y0;

    invoke-direct {v6, v1, v4}, LJ/y0;-><init>(LJ/z0;Lu2/d;)V

    invoke-interface {p0}, Lu2/d;->getContext()Lu2/i;

    move-result-object v7

    invoke-static {v7}, LJ/d;->I(Lu2/i;)LJ/X;

    move-result-object v7

    new-instance v8, LJ/w0;

    invoke-direct {v8, v1, v6, v7, v4}, LJ/w0;-><init>(LJ/z0;LJ/y0;LJ/X;Lu2/d;)V

    iget-object v1, v1, LJ/z0;->a:LJ/g;

    invoke-static {v1, v8, p0}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    if-ne v1, v0, :cond_3

    goto :goto_2

    :cond_3
    move-object v1, v3

    :goto_2
    if-ne v1, v0, :cond_4

    goto :goto_3

    :cond_4
    move-object v1, v3

    :goto_3
    if-ne v1, v0, :cond_5

    return-object v0

    :cond_5
    move-object v0, p1

    :goto_4
    if-eqz v0, :cond_6

    invoke-interface {v0, v4}, LQ2/X;->b(Ljava/util/concurrent/CancellationException;)V

    :cond_6
    invoke-interface {v2}, Landroidx/lifecycle/t;->a()Landroidx/lifecycle/N;

    move-result-object p1

    invoke-virtual {p1, v5}, Landroidx/lifecycle/N;->i(Landroidx/lifecycle/s;)V

    return-object v3

    :goto_5
    move-object v10, v0

    move-object v0, p1

    move-object p1, v10

    goto :goto_6

    :catchall_2
    move-exception v0

    goto :goto_5

    :goto_6
    if-eqz v0, :cond_7

    invoke-interface {v0, v4}, LQ2/X;->b(Ljava/util/concurrent/CancellationException;)V

    :cond_7
    invoke-interface {v2}, Landroidx/lifecycle/t;->a()Landroidx/lifecycle/N;

    move-result-object v0

    invoke-virtual {v0, v5}, Landroidx/lifecycle/N;->i(Landroidx/lifecycle/s;)V

    throw p1
.end method
