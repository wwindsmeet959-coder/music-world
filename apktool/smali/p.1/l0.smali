.class public final Lp/l0;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:LY2/a;

.field public e:Ljava/lang/Object;

.field public f:Lr/p;

.field public g:Lp/m0;

.field public h:I

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:Lp/j0;

.field public final synthetic k:Lp/m0;

.field public final synthetic l:Lr/n;

.field public final synthetic m:Lr/p;


# direct methods
.method public constructor <init>(Lp/j0;Lp/m0;Lr/n;Lr/p;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lp/l0;->j:Lp/j0;

    iput-object p2, p0, Lp/l0;->k:Lp/m0;

    iput-object p3, p0, Lp/l0;->l:Lr/n;

    iput-object p4, p0, Lp/l0;->m:Lr/p;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 7

    new-instance v6, Lp/l0;

    iget-object v3, p0, Lp/l0;->l:Lr/n;

    iget-object v4, p0, Lp/l0;->m:Lr/p;

    iget-object v1, p0, Lp/l0;->j:Lp/j0;

    iget-object v2, p0, Lp/l0;->k:Lp/m0;

    move-object v0, v6

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lp/l0;-><init>(Lp/j0;Lp/m0;Lr/n;Lr/p;Lu2/d;)V

    iput-object p1, v6, Lp/l0;->i:Ljava/lang/Object;

    return-object v6
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lp/l0;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lp/l0;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lp/l0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lp/l0;->h:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, Lp/l0;->e:Ljava/lang/Object;

    check-cast v0, Lp/m0;

    iget-object v1, p0, Lp/l0;->d:LY2/a;

    iget-object v2, p0, Lp/l0;->i:Ljava/lang/Object;

    check-cast v2, Lp/k0;

    :try_start_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_3

    :catchall_0
    move-exception p1

    goto/16 :goto_5

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Lp/l0;->g:Lp/m0;

    iget-object v3, p0, Lp/l0;->f:Lr/p;

    iget-object v5, p0, Lp/l0;->e:Ljava/lang/Object;

    check-cast v5, LD2/e;

    iget-object v6, p0, Lp/l0;->d:LY2/a;

    iget-object v7, p0, Lp/l0;->i:Ljava/lang/Object;

    check-cast v7, Lp/k0;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object p1, v1

    move-object v1, v6

    goto/16 :goto_2

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lp/l0;->i:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    new-instance v1, Lp/k0;

    invoke-interface {p1}, LQ2/w;->n()Lu2/i;

    move-result-object p1

    sget-object v5, LQ2/t;->e:LQ2/t;

    invoke-interface {p1, v5}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object p1

    invoke-static {p1}, LE2/l;->b(Ljava/lang/Object;)V

    check-cast p1, LQ2/X;

    iget-object v5, p0, Lp/l0;->j:Lp/j0;

    invoke-direct {v1, v5, p1}, Lp/k0;-><init>(Lp/j0;LQ2/X;)V

    :goto_0
    iget-object p1, p0, Lp/l0;->k:Lp/m0;

    iget-object v5, p1, Lp/m0;->a:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp/k0;

    if-eqz v6, :cond_4

    iget-object v7, v1, Lp/k0;->a:Lp/j0;

    iget-object v8, v6, Lp/k0;->a:Lp/j0;

    invoke-virtual {v7, v8}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v7

    if-ltz v7, :cond_3

    goto :goto_1

    :cond_3
    new-instance p1, Ljava/util/concurrent/CancellationException;

    const-string v0, "Current mutation had a higher priority"

    invoke-direct {p1, v0}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    :goto_1
    invoke-virtual {v5, v6, v1}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_b

    if-eqz v6, :cond_5

    new-instance v5, LJ/V;

    const-string v7, "Mutation interrupted"

    const/4 v8, 0x5

    invoke-direct {v5, v7, v8}, LJ/V;-><init>(Ljava/lang/String;I)V

    iget-object v6, v6, Lp/k0;->b:LQ2/X;

    invoke-interface {v6, v5}, LQ2/X;->b(Ljava/util/concurrent/CancellationException;)V

    :cond_5
    iput-object v1, p0, Lp/l0;->i:Ljava/lang/Object;

    iget-object v5, p1, Lp/m0;->b:LY2/c;

    iput-object v5, p0, Lp/l0;->d:LY2/a;

    iget-object v6, p0, Lp/l0;->l:Lr/n;

    iput-object v6, p0, Lp/l0;->e:Ljava/lang/Object;

    iget-object v7, p0, Lp/l0;->m:Lr/p;

    iput-object v7, p0, Lp/l0;->f:Lr/p;

    iput-object p1, p0, Lp/l0;->g:Lp/m0;

    iput v3, p0, Lp/l0;->h:I

    invoke-virtual {v5, v4, p0}, LY2/c;->c(Ljava/lang/Object;Lw2/c;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v0, :cond_6

    return-object v0

    :cond_6
    move-object v3, v7

    move-object v7, v1

    move-object v1, v5

    move-object v5, v6

    :goto_2
    :try_start_1
    iput-object v7, p0, Lp/l0;->i:Ljava/lang/Object;

    iput-object v1, p0, Lp/l0;->d:LY2/a;

    iput-object p1, p0, Lp/l0;->e:Ljava/lang/Object;

    iput-object v4, p0, Lp/l0;->f:Lr/p;

    iput-object v4, p0, Lp/l0;->g:Lp/m0;

    iput v2, p0, Lp/l0;->h:I

    invoke-interface {v5, v3, p0}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne v2, v0, :cond_7

    return-object v0

    :cond_7
    move-object v0, p1

    move-object p1, v2

    move-object v2, v7

    :goto_3
    :try_start_2
    iget-object v0, v0, Lp/m0;->a:Ljava/util/concurrent/atomic/AtomicReference;

    :cond_8
    invoke-virtual {v0, v2, v4}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_9

    goto :goto_4

    :cond_9
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    if-eq v3, v2, :cond_8

    :goto_4
    check-cast v1, LY2/c;

    invoke-virtual {v1, v4}, LY2/c;->e(Ljava/lang/Object;)V

    return-object p1

    :catchall_1
    move-exception v0

    move-object v2, v7

    move-object v9, v0

    move-object v0, p1

    move-object p1, v9

    :goto_5
    :try_start_3
    iget-object v0, v0, Lp/m0;->a:Ljava/util/concurrent/atomic/AtomicReference;

    :goto_6
    invoke-virtual {v0, v2, v4}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_a

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v2, :cond_a

    goto :goto_6

    :cond_a
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :catchall_2
    move-exception p1

    check-cast v1, LY2/c;

    invoke-virtual {v1, v4}, LY2/c;->e(Ljava/lang/Object;)V

    throw p1

    :cond_b
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v7

    if-eq v7, v6, :cond_4

    goto/16 :goto_0
.end method
