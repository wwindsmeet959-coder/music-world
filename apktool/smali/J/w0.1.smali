.class public final LJ/w0;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:LT/h;

.field public e:I

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LJ/z0;

.field public final synthetic h:LJ/y0;

.field public final synthetic i:LJ/X;


# direct methods
.method public constructor <init>(LJ/z0;LJ/y0;LJ/X;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LJ/w0;->g:LJ/z0;

    iput-object p2, p0, LJ/w0;->h:LJ/y0;

    iput-object p3, p0, LJ/w0;->i:LJ/X;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 4

    new-instance v0, LJ/w0;

    iget-object v1, p0, LJ/w0;->h:LJ/y0;

    iget-object v2, p0, LJ/w0;->i:LJ/X;

    iget-object v3, p0, LJ/w0;->g:LJ/z0;

    invoke-direct {v0, v3, v1, v2, p2}, LJ/w0;-><init>(LJ/z0;LJ/y0;LJ/X;Lu2/d;)V

    iput-object p1, v0, LJ/w0;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LJ/w0;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LJ/w0;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LJ/w0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    const/4 v0, 0x1

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, p0, LJ/w0;->e:I

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    if-ne v2, v0, :cond_0

    iget-object v0, p0, LJ/w0;->d:LT/h;

    iget-object v1, p0, LJ/w0;->f:Ljava/lang/Object;

    check-cast v1, LQ2/X;

    :try_start_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_3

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

    iget-object p1, p0, LJ/w0;->f:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    invoke-interface {p1}, LQ2/w;->n()Lu2/i;

    move-result-object p1

    invoke-static {p1}, LQ2/y;->j(Lu2/i;)LQ2/X;

    move-result-object p1

    iget-object v2, p0, LJ/w0;->g:LJ/z0;

    iget-object v4, v2, LJ/z0;->b:Ljava/lang/Object;

    monitor-enter v4

    :try_start_1
    iget-object v5, v2, LJ/z0;->d:Ljava/lang/Throwable;

    if-nez v5, :cond_c

    iget-object v5, v2, LJ/z0;->r:LT2/Q;

    invoke-virtual {v5}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LJ/t0;

    sget-object v6, LJ/t0;->e:LJ/t0;

    invoke-virtual {v5, v6}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v5

    if-lez v5, :cond_b

    iget-object v5, v2, LJ/z0;->c:LQ2/X;

    if-nez v5, :cond_a

    iput-object p1, v2, LJ/z0;->c:LQ2/X;

    invoke-virtual {v2}, LJ/z0;->t()LQ2/f;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_6

    monitor-exit v4

    new-instance v2, LD0/a;

    iget-object v4, p0, LJ/w0;->g:LJ/z0;

    invoke-direct {v2, v0, v4}, LD0/a;-><init>(ILjava/lang/Object;)V

    sget-object v4, LT/p;->a:LI0/h;

    sget-object v4, LT/o;->g:LT/o;

    invoke-static {v4}, LT/p;->f(LD2/c;)Ljava/lang/Object;

    sget-object v4, LT/p;->b:Ljava/lang/Object;

    monitor-enter v4

    :try_start_2
    sget-object v5, LT/p;->g:Ljava/lang/Object;

    check-cast v5, Ljava/util/List;

    invoke-static {v5, v2}, Lr2/l;->R(Ljava/util/List;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v5

    sput-object v5, LT/p;->g:Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    monitor-exit v4

    new-instance v4, LT/h;

    invoke-direct {v4, v2}, LT/h;-><init>(LD2/e;)V

    sget-object v2, LJ/z0;->v:LT2/Q;

    iget-object v2, p0, LJ/w0;->g:LJ/z0;

    iget-object v2, v2, LJ/z0;->u:LJ/W;

    :cond_2
    sget-object v5, LJ/z0;->v:LT2/Q;

    invoke-virtual {v5}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LM/b;

    move-object v7, v6

    check-cast v7, LP/b;

    iget-object v8, v7, LP/b;->f:LO/c;

    invoke-virtual {v8, v2}, LO/c;->containsKey(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {v7}, Lr2/a;->isEmpty()Z

    move-result v9

    sget-object v10, LQ/b;->a:LQ/b;

    if-eqz v9, :cond_4

    new-instance v7, LP/a;

    invoke-direct {v7, v10, v10}, LP/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v8, v2, v7}, LO/c;->a(Ljava/lang/Object;LP/a;)LO/c;

    move-result-object v7

    new-instance v8, LP/b;

    invoke-direct {v8, v2, v2, v7}, LP/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;LO/c;)V

    move-object v7, v8

    goto :goto_0

    :cond_4
    iget-object v9, v7, LP/b;->e:Ljava/lang/Object;

    invoke-virtual {v8, v9}, LO/c;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    invoke-static {v11}, LE2/l;->b(Ljava/lang/Object;)V

    check-cast v11, LP/a;

    new-instance v12, LP/a;

    iget-object v11, v11, LP/a;->a:Ljava/lang/Object;

    invoke-direct {v12, v11, v2}, LP/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v8, v9, v12}, LO/c;->a(Ljava/lang/Object;LP/a;)LO/c;

    move-result-object v8

    new-instance v11, LP/a;

    invoke-direct {v11, v9, v10}, LP/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v8, v2, v11}, LO/c;->a(Ljava/lang/Object;LP/a;)LO/c;

    move-result-object v8

    new-instance v9, LP/b;

    iget-object v7, v7, LP/b;->d:Ljava/lang/Object;

    invoke-direct {v9, v7, v2, v8}, LP/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;LO/c;)V

    move-object v7, v9

    :goto_0
    if-eq v6, v7, :cond_5

    invoke-virtual {v5, v6, v7}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    :cond_5
    :try_start_3
    iget-object v2, p0, LJ/w0;->g:LJ/z0;

    iget-object v5, v2, LJ/z0;->b:Ljava/lang/Object;

    monitor-enter v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    invoke-virtual {v2}, LJ/z0;->w()Ljava/util/List;

    move-result-object v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    :try_start_5
    monitor-exit v5

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v5

    const/4 v6, 0x0

    :goto_1
    if-ge v6, v5, :cond_6

    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LJ/u;

    invoke-virtual {v7}, LJ/u;->q()V

    add-int/2addr v6, v0

    goto :goto_1

    :goto_2
    move-object v1, p1

    move-object p1, v0

    move-object v0, v4

    goto :goto_6

    :catchall_1
    move-exception v0

    goto :goto_2

    :cond_6
    new-instance v2, LJ/v0;

    iget-object v5, p0, LJ/w0;->h:LJ/y0;

    iget-object v6, p0, LJ/w0;->i:LJ/X;

    invoke-direct {v2, v5, v6, v3}, LJ/v0;-><init>(LJ/y0;LJ/X;Lu2/d;)V

    iput-object p1, p0, LJ/w0;->f:Ljava/lang/Object;

    iput-object v4, p0, LJ/w0;->d:LT/h;

    iput v0, p0, LJ/w0;->e:I

    invoke-static {v2, p0}, LQ2/y;->e(LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    if-ne v0, v1, :cond_7

    return-object v1

    :cond_7
    move-object v1, p1

    move-object v0, v4

    :goto_3
    invoke-virtual {v0}, LT/h;->a()V

    iget-object p1, p0, LJ/w0;->g:LJ/z0;

    iget-object v0, p1, LJ/z0;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_6
    iget-object v2, p1, LJ/z0;->c:LQ2/X;

    if-ne v2, v1, :cond_8

    iput-object v3, p1, LJ/z0;->c:LQ2/X;

    goto :goto_4

    :catchall_2
    move-exception p1

    goto :goto_5

    :cond_8
    :goto_4
    invoke-virtual {p1}, LJ/z0;->t()LQ2/f;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    monitor-exit v0

    sget-object p1, LJ/z0;->v:LT2/Q;

    iget-object p1, p0, LJ/w0;->g:LJ/z0;

    iget-object p1, p1, LJ/z0;->u:LJ/W;

    invoke-static {p1}, LJ/W;->b(LJ/W;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :goto_5
    monitor-exit v0

    throw p1

    :catchall_3
    move-exception v0

    :try_start_7
    monitor-exit v5

    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    :goto_6
    invoke-virtual {v0}, LT/h;->a()V

    iget-object v0, p0, LJ/w0;->g:LJ/z0;

    iget-object v2, v0, LJ/z0;->b:Ljava/lang/Object;

    monitor-enter v2

    :try_start_8
    iget-object v4, v0, LJ/z0;->c:LQ2/X;

    if-ne v4, v1, :cond_9

    iput-object v3, v0, LJ/z0;->c:LQ2/X;

    goto :goto_7

    :catchall_4
    move-exception p1

    goto :goto_8

    :cond_9
    :goto_7
    invoke-virtual {v0}, LJ/z0;->t()LQ2/f;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    monitor-exit v2

    sget-object v0, LJ/z0;->v:LT2/Q;

    iget-object v0, p0, LJ/w0;->g:LJ/z0;

    iget-object v0, v0, LJ/z0;->u:LJ/W;

    invoke-static {v0}, LJ/W;->b(LJ/W;)V

    throw p1

    :goto_8
    monitor-exit v2

    throw p1

    :catchall_5
    move-exception p1

    monitor-exit v4

    throw p1

    :catchall_6
    move-exception p1

    goto :goto_9

    :cond_a
    :try_start_9
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Recomposer already running"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_b
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Recomposer shut down"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_c
    throw v5
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    :goto_9
    monitor-exit v4

    throw p1
.end method
