.class public final LJ/l0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ/X;


# instance fields
.field public final synthetic d:I

.field public final e:Ljava/lang/Object;

.field public final f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LJ/X;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LJ/l0;->d:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, LJ/l0;->e:Ljava/lang/Object;

    .line 6
    new-instance p1, LI1/c;

    invoke-direct {p1}, LI1/c;-><init>()V

    iput-object p1, p0, LJ/l0;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/view/Choreographer;Lv0/V;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LJ/l0;->d:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LJ/l0;->e:Ljava/lang/Object;

    .line 3
    iput-object p2, p0, LJ/l0;->f:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Object;LD2/e;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LJ/l0;->d:I

    packed-switch v0, :pswitch_data_0

    invoke-interface {p2, p1, p0}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_0
    invoke-interface {p2, p1, p0}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final c(LD2/c;Lu2/d;)Ljava/lang/Object;
    .locals 6

    iget v0, p0, LJ/l0;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LJ/l0;->f:Ljava/lang/Object;

    check-cast v0, Lv0/V;

    if-nez v0, :cond_1

    invoke-interface {p2}, Lu2/d;->getContext()Lu2/i;

    move-result-object v0

    sget-object v1, Lu2/e;->d:Lu2/e;

    invoke-interface {v0, v1}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v0

    instance-of v1, v0, Lv0/V;

    if-eqz v1, :cond_0

    check-cast v0, Lv0/V;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :cond_1
    :goto_0
    new-instance v1, LQ2/h;

    invoke-static {p2}, Ld1/S;->m(Lu2/d;)Lu2/d;

    move-result-object p2

    const/4 v2, 0x1

    invoke-direct {v1, v2, p2}, LQ2/h;-><init>(ILu2/d;)V

    invoke-virtual {v1}, LQ2/h;->r()V

    new-instance p2, LJ/C;

    invoke-direct {p2, v1, p0, p1}, LJ/C;-><init>(LQ2/h;LJ/l0;LD2/c;)V

    if-eqz v0, :cond_3

    iget-object p1, v0, Lv0/V;->f:Landroid/view/Choreographer;

    iget-object v3, p0, LJ/l0;->e:Ljava/lang/Object;

    check-cast v3, Landroid/view/Choreographer;

    invoke-static {p1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, v0, Lv0/V;->h:Ljava/lang/Object;

    monitor-enter p1

    :try_start_0
    iget-object v3, v0, Lv0/V;->j:Ljava/util/ArrayList;

    invoke-virtual {v3, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-boolean v3, v0, Lv0/V;->m:Z

    if-nez v3, :cond_2

    iput-boolean v2, v0, Lv0/V;->m:Z

    iget-object v2, v0, Lv0/V;->f:Landroid/view/Choreographer;

    iget-object v3, v0, Lv0/V;->n:Lv0/U;

    invoke-virtual {v2, v3}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p2

    goto :goto_2

    :cond_2
    :goto_1
    monitor-exit p1

    new-instance p1, Lv/M;

    const/4 v2, 0x5

    invoke-direct {p1, v0, p2, v2}, Lv/M;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v1, p1}, LQ2/h;->t(LD2/c;)V

    goto :goto_3

    :goto_2
    monitor-exit p1

    throw p2

    :cond_3
    iget-object p1, p0, LJ/l0;->e:Ljava/lang/Object;

    check-cast p1, Landroid/view/Choreographer;

    invoke-virtual {p1, p2}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    new-instance p1, Lv/M;

    const/4 v0, 0x6

    invoke-direct {p1, p0, p2, v0}, Lv/M;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v1, p1}, LQ2/h;->t(LD2/c;)V

    :goto_3
    invoke-virtual {v1}, LQ2/h;->q()Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_0
    instance-of v0, p2, LJ/k0;

    if-eqz v0, :cond_4

    move-object v0, p2

    check-cast v0, LJ/k0;

    iget v1, v0, LJ/k0;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_4

    sub-int/2addr v1, v2

    iput v1, v0, LJ/k0;->h:I

    goto :goto_4

    :cond_4
    new-instance v0, LJ/k0;

    invoke-direct {v0, p0, p2}, LJ/k0;-><init>(LJ/l0;Lu2/d;)V

    :goto_4
    iget-object p2, v0, LJ/k0;->f:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, LJ/k0;->h:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_7

    if-eq v2, v4, :cond_6

    if-ne v2, v3, :cond_5

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_7

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    iget-object p1, v0, LJ/k0;->e:LD2/c;

    iget-object v2, v0, LJ/k0;->d:LJ/l0;

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_6

    :cond_7
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p2, p0, LJ/l0;->f:Ljava/lang/Object;

    check-cast p2, LI1/c;

    iput-object p0, v0, LJ/k0;->d:LJ/l0;

    iput-object p1, v0, LJ/k0;->e:LD2/c;

    iput v4, v0, LJ/k0;->h:I

    iget-object v2, p2, LI1/c;->b:Ljava/lang/Object;

    monitor-enter v2

    :try_start_1
    iget-boolean v5, p2, LI1/c;->a:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    monitor-exit v2

    if-eqz v5, :cond_8

    sget-object p2, Lq2/y;->a:Lq2/y;

    goto :goto_5

    :cond_8
    new-instance v2, LQ2/h;

    invoke-static {v0}, Ld1/S;->m(Lu2/d;)Lu2/d;

    move-result-object v5

    invoke-direct {v2, v4, v5}, LQ2/h;-><init>(ILu2/d;)V

    invoke-virtual {v2}, LQ2/h;->r()V

    iget-object v4, p2, LI1/c;->b:Ljava/lang/Object;

    monitor-enter v4

    :try_start_2
    iget-object v5, p2, LI1/c;->c:Ljava/lang/Object;

    check-cast v5, Ljava/util/ArrayList;

    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    monitor-exit v4

    new-instance v4, LA/w;

    const/4 v5, 0x6

    invoke-direct {v4, p2, v2, v5}, LA/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v2, v4}, LQ2/h;->t(LD2/c;)V

    invoke-virtual {v2}, LQ2/h;->q()Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_9

    goto :goto_5

    :cond_9
    sget-object p2, Lq2/y;->a:Lq2/y;

    :goto_5
    if-ne p2, v1, :cond_a

    goto :goto_8

    :cond_a
    move-object v2, p0

    :goto_6
    iget-object p2, v2, LJ/l0;->e:Ljava/lang/Object;

    check-cast p2, LJ/X;

    const/4 v2, 0x0

    iput-object v2, v0, LJ/k0;->d:LJ/l0;

    iput-object v2, v0, LJ/k0;->e:LD2/c;

    iput v3, v0, LJ/k0;->h:I

    invoke-interface {p2, p1, v0}, LJ/X;->c(LD2/c;Lu2/d;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_b

    goto :goto_8

    :cond_b
    :goto_7
    move-object v1, p2

    :goto_8
    return-object v1

    :catchall_1
    move-exception p1

    monitor-exit v4

    throw p1

    :catchall_2
    move-exception p1

    monitor-exit v2

    throw p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final f(Lu2/h;)Lu2/g;
    .locals 1

    iget v0, p0, LJ/l0;->d:I

    packed-switch v0, :pswitch_data_0

    invoke-static {p0, p1}, Lf/b;->i(Lu2/g;Lu2/h;)Lu2/g;

    move-result-object p1

    return-object p1

    :pswitch_0
    invoke-static {p0, p1}, Lf/b;->i(Lu2/g;Lu2/h;)Lu2/g;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final k(Lu2/h;)Lu2/i;
    .locals 1

    iget v0, p0, LJ/l0;->d:I

    packed-switch v0, :pswitch_data_0

    invoke-static {p0, p1}, Lf/b;->k(Lu2/g;Lu2/h;)Lu2/i;

    move-result-object p1

    return-object p1

    :pswitch_0
    invoke-static {p0, p1}, Lf/b;->k(Lu2/g;Lu2/h;)Lu2/i;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final z(Lu2/i;)Lu2/i;
    .locals 1

    iget v0, p0, LJ/l0;->d:I

    packed-switch v0, :pswitch_data_0

    invoke-static {p0, p1}, Lf/b;->n(Lu2/g;Lu2/i;)Lu2/i;

    move-result-object p1

    return-object p1

    :pswitch_0
    invoke-static {p0, p1}, Lf/b;->n(Lu2/g;Lu2/i;)Lu2/i;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
