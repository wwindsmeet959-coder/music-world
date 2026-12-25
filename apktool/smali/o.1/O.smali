.class public final Lo/O;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:LY2/a;

.field public e:Ljava/lang/Object;

.field public f:Lo/P;

.field public g:I

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:I

.field public final synthetic j:Lo/P;

.field public final synthetic k:Lw2/i;


# direct methods
.method public constructor <init>(ILo/P;LD2/c;Lu2/d;)V
    .locals 0

    iput p1, p0, Lo/O;->i:I

    iput-object p2, p0, Lo/O;->j:Lo/P;

    check-cast p3, Lw2/i;

    iput-object p3, p0, Lo/O;->k:Lw2/i;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 4

    new-instance v0, Lo/O;

    iget-object v1, p0, Lo/O;->k:Lw2/i;

    iget v2, p0, Lo/O;->i:I

    iget-object v3, p0, Lo/O;->j:Lo/P;

    invoke-direct {v0, v2, v3, v1, p2}, Lo/O;-><init>(ILo/P;LD2/c;Lu2/d;)V

    iput-object p1, v0, Lo/O;->h:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lo/O;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lo/O;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lo/O;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lo/O;->g:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, Lo/O;->e:Ljava/lang/Object;

    check-cast v0, Lo/P;

    iget-object v1, p0, Lo/O;->d:LY2/a;

    iget-object v2, p0, Lo/O;->h:Ljava/lang/Object;

    check-cast v2, Lo/N;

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
    iget-object v1, p0, Lo/O;->f:Lo/P;

    iget-object v3, p0, Lo/O;->e:Ljava/lang/Object;

    check-cast v3, LD2/c;

    iget-object v5, p0, Lo/O;->d:LY2/a;

    iget-object v6, p0, Lo/O;->h:Ljava/lang/Object;

    check-cast v6, Lo/N;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object p1, v1

    :goto_0
    move-object v1, v5

    goto :goto_3

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lo/O;->h:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    new-instance v1, Lo/N;

    invoke-interface {p1}, LQ2/w;->n()Lu2/i;

    move-result-object p1

    sget-object v5, LQ2/t;->e:LQ2/t;

    invoke-interface {p1, v5}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object p1

    invoke-static {p1}, LE2/l;->b(Ljava/lang/Object;)V

    check-cast p1, LQ2/X;

    iget v5, p0, Lo/O;->i:I

    invoke-direct {v1, v5, p1}, Lo/N;-><init>(ILQ2/X;)V

    :goto_1
    iget-object p1, p0, Lo/O;->j:Lo/P;

    iget-object v5, p1, Lo/P;->a:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lo/N;

    if-eqz v6, :cond_5

    iget v7, v1, Lo/N;->a:I

    iget v8, v6, Lo/N;->a:I

    if-eqz v7, :cond_4

    if-eqz v8, :cond_4

    sub-int/2addr v7, v8

    if-ltz v7, :cond_3

    goto :goto_2

    :cond_3
    new-instance p1, Ljava/util/concurrent/CancellationException;

    const-string v0, "Current mutation had a higher priority"

    invoke-direct {p1, v0}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    const/4 p1, 0x0

    throw p1

    :cond_5
    :goto_2
    invoke-virtual {v5, v6, v1}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_c

    if-eqz v6, :cond_6

    new-instance v5, LJ/V;

    const-string v7, "Mutation interrupted"

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8}, LJ/V;-><init>(Ljava/lang/String;I)V

    iget-object v6, v6, Lo/N;->b:LQ2/X;

    invoke-interface {v6, v5}, LQ2/X;->b(Ljava/util/concurrent/CancellationException;)V

    :cond_6
    iput-object v1, p0, Lo/O;->h:Ljava/lang/Object;

    iget-object v5, p1, Lo/P;->b:LY2/c;

    iput-object v5, p0, Lo/O;->d:LY2/a;

    iget-object v6, p0, Lo/O;->k:Lw2/i;

    iput-object v6, p0, Lo/O;->e:Ljava/lang/Object;

    iput-object p1, p0, Lo/O;->f:Lo/P;

    iput v3, p0, Lo/O;->g:I

    invoke-virtual {v5, v4, p0}, LY2/c;->c(Ljava/lang/Object;Lw2/c;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v0, :cond_7

    return-object v0

    :cond_7
    move-object v3, v6

    move-object v6, v1

    goto :goto_0

    :goto_3
    :try_start_1
    iput-object v6, p0, Lo/O;->h:Ljava/lang/Object;

    iput-object v1, p0, Lo/O;->d:LY2/a;

    iput-object p1, p0, Lo/O;->e:Ljava/lang/Object;

    iput-object v4, p0, Lo/O;->f:Lo/P;

    iput v2, p0, Lo/O;->g:I

    invoke-interface {v3, p0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne v2, v0, :cond_8

    return-object v0

    :cond_8
    move-object v0, p1

    move-object p1, v2

    move-object v2, v6

    :goto_4
    :try_start_2
    iget-object v0, v0, Lo/P;->a:Ljava/util/concurrent/atomic/AtomicReference;

    :cond_9
    invoke-virtual {v0, v2, v4}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_a

    goto :goto_5

    :cond_a
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    if-eq v3, v2, :cond_9

    :goto_5
    check-cast v1, LY2/c;

    invoke-virtual {v1, v4}, LY2/c;->e(Ljava/lang/Object;)V

    return-object p1

    :catchall_1
    move-exception v0

    move-object v2, v6

    move-object v9, v0

    move-object v0, p1

    move-object p1, v9

    :goto_6
    :try_start_3
    iget-object v0, v0, Lo/P;->a:Ljava/util/concurrent/atomic/AtomicReference;

    :goto_7
    invoke-virtual {v0, v2, v4}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_b

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v2, :cond_b

    goto :goto_7

    :cond_b
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :catchall_2
    move-exception p1

    check-cast v1, LY2/c;

    invoke-virtual {v1, v4}, LY2/c;->e(Ljava/lang/Object;)V

    throw p1

    :cond_c
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v7

    if-eq v7, v6, :cond_5

    goto/16 :goto_1
.end method
