.class public final LH1/e;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LH1/n;

.field public final b:LP1/m;

.field public final c:LY2/i;

.field public final d:LH1/j;


# direct methods
.method public constructor <init>(LH1/n;LP1/m;LY2/i;LH1/j;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LH1/e;->a:LH1/n;

    iput-object p2, p0, LH1/e;->b:LP1/m;

    iput-object p3, p0, LH1/e;->c:LY2/i;

    iput-object p4, p0, LH1/e;->d:LH1/j;

    return-void
.end method


# virtual methods
.method public final a(Lw2/c;)Ljava/lang/Object;
    .locals 8

    instance-of v0, p1, LH1/d;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LH1/d;

    iget v1, v0, LH1/d;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LH1/d;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LH1/d;

    invoke-direct {v0, p0, p1}, LH1/d;-><init>(LH1/e;Lw2/c;)V

    :goto_0
    iget-object p1, v0, LH1/d;->f:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, LH1/d;->h:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v0, v0, LH1/d;->d:Ljava/lang/Object;

    check-cast v0, LY2/e;

    :try_start_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_5

    :catchall_0
    move-exception p1

    goto/16 :goto_7

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v2, v0, LH1/d;->e:LY2/i;

    iget-object v4, v0, LH1/d;->d:Ljava/lang/Object;

    check-cast v4, LH1/e;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object p1, v2

    goto :goto_4

    :cond_3
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iput-object p0, v0, LH1/d;->d:Ljava/lang/Object;

    iget-object p1, p0, LH1/e;->c:LY2/i;

    iput-object p1, v0, LH1/d;->e:LY2/i;

    iput v4, v0, LH1/d;->h:I

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_4
    sget-object v2, LY2/h;->g:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    invoke-virtual {v2, p1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->getAndDecrement(Ljava/lang/Object;)I

    move-result v2

    iget v4, p1, LY2/h;->a:I

    if-gt v2, v4, :cond_4

    sget-object v5, Lq2/y;->a:Lq2/y;

    if-lez v2, :cond_5

    goto :goto_3

    :cond_5
    invoke-static {v0}, Ld1/S;->m(Lu2/d;)Lu2/d;

    move-result-object v2

    invoke-static {v2}, LQ2/y;->k(Lu2/d;)LQ2/h;

    move-result-object v2

    :try_start_1
    invoke-virtual {p1, v2}, LY2/h;->a(LQ2/u0;)Z

    move-result v6

    if-nez v6, :cond_8

    :cond_6
    sget-object v6, LY2/h;->g:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    invoke-virtual {v6, p1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->getAndDecrement(Ljava/lang/Object;)I

    move-result v6

    if-gt v6, v4, :cond_6

    if-lez v6, :cond_7

    iget-object v4, p1, LY2/h;->b:LQ2/g;

    invoke-virtual {v2, v5, v4}, LQ2/h;->e(Ljava/lang/Object;LD2/f;)V

    goto :goto_1

    :cond_7
    invoke-virtual {p1, v2}, LY2/h;->a(LQ2/u0;)Z

    move-result v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz v6, :cond_6

    goto :goto_1

    :catchall_1
    move-exception p1

    goto :goto_8

    :cond_8
    :goto_1
    invoke-virtual {v2}, LQ2/h;->q()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_9

    goto :goto_2

    :cond_9
    move-object v2, v5

    :goto_2
    if-ne v2, v1, :cond_a

    move-object v5, v2

    :cond_a
    :goto_3
    if-ne v5, v1, :cond_b

    return-object v1

    :cond_b
    move-object v4, p0

    :goto_4
    :try_start_2
    new-instance v2, LG1/j;

    const/4 v5, 0x1

    invoke-direct {v2, v5, v4}, LG1/j;-><init>(ILjava/lang/Object;)V

    iput-object p1, v0, LH1/d;->d:Ljava/lang/Object;

    const/4 v4, 0x0

    iput-object v4, v0, LH1/d;->e:LY2/i;

    iput v3, v0, LH1/d;->h:I

    sget-object v3, Lu2/j;->d:Lu2/j;

    new-instance v5, LQ2/U;

    invoke-direct {v5, v2, v4}, LQ2/U;-><init>(LG1/j;Lu2/d;)V

    invoke-static {v3, v5, v0}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    if-ne v0, v1, :cond_c

    return-object v1

    :cond_c
    move-object v7, v0

    move-object v0, p1

    move-object p1, v7

    :goto_5
    :try_start_3
    check-cast p1, LH1/g;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    check-cast v0, LY2/h;

    invoke-virtual {v0}, LY2/h;->b()V

    return-object p1

    :goto_6
    move-object v7, v0

    move-object v0, p1

    move-object p1, v7

    goto :goto_7

    :catchall_2
    move-exception v0

    goto :goto_6

    :goto_7
    check-cast v0, LY2/h;

    invoke-virtual {v0}, LY2/h;->b()V

    throw p1

    :goto_8
    invoke-virtual {v2}, LQ2/h;->z()V

    throw p1
.end method
