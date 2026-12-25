.class public final LV/t;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LE2/m;

.field public final synthetic g:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic h:Lw2/i;


# direct methods
.method public constructor <init>(LD2/c;Ljava/util/concurrent/atomic/AtomicReference;LD2/e;Lu2/d;)V
    .locals 0

    check-cast p1, LE2/m;

    iput-object p1, p0, LV/t;->f:LE2/m;

    iput-object p2, p0, LV/t;->g:Ljava/util/concurrent/atomic/AtomicReference;

    check-cast p3, Lw2/i;

    iput-object p3, p0, LV/t;->h:Lw2/i;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 4

    new-instance v0, LV/t;

    iget-object v1, p0, LV/t;->g:Ljava/util/concurrent/atomic/AtomicReference;

    iget-object v2, p0, LV/t;->h:Lw2/i;

    iget-object v3, p0, LV/t;->f:LE2/m;

    invoke-direct {v0, v3, v1, v2, p2}, LV/t;-><init>(LD2/c;Ljava/util/concurrent/atomic/AtomicReference;LD2/e;Lu2/d;)V

    iput-object p1, v0, LV/t;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV/t;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV/t;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV/t;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LV/t;->d:I

    iget-object v2, p0, LV/t;->g:Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v3, 0x0

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v5, :cond_1

    if-ne v1, v4, :cond_0

    iget-object v0, p0, LV/t;->e:Ljava/lang/Object;

    check-cast v0, LV/s;

    :try_start_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, LV/t;->e:Ljava/lang/Object;

    check-cast v1, LV/s;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, LV/t;->e:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    new-instance v1, LV/s;

    invoke-interface {p1}, LQ2/w;->n()Lu2/i;

    move-result-object v6

    invoke-static {v6}, LQ2/y;->j(Lu2/i;)LQ2/X;

    move-result-object v6

    iget-object v7, p0, LV/t;->f:LE2/m;

    invoke-interface {v7, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-direct {v1, v6, p1}, LV/s;-><init>(LQ2/X;Ljava/lang/Object;)V

    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LV/s;

    if-eqz p1, :cond_3

    iget-object p1, p1, LV/s;->a:LQ2/X;

    iput-object v1, p0, LV/t;->e:Ljava/lang/Object;

    iput v5, p0, LV/t;->d:I

    invoke-static {p1, p0}, LQ2/y;->d(LQ2/X;Lw2/i;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    :try_start_1
    iget-object p1, p0, LV/t;->h:Lw2/i;

    iget-object v5, v1, LV/s;->b:Ljava/lang/Object;

    iput-object v1, p0, LV/t;->e:Ljava/lang/Object;

    iput v4, p0, LV/t;->d:I

    invoke-interface {p1, v5, p0}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    move-object v0, v1

    :cond_5
    :goto_1
    invoke-virtual {v2, v0, v3}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    goto :goto_2

    :cond_6
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    if-eq v1, v0, :cond_5

    :goto_2
    return-object p1

    :catchall_1
    move-exception p1

    move-object v0, v1

    :goto_3
    invoke-virtual {v2, v0, v3}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_7

    goto :goto_3

    :cond_7
    throw p1
.end method
