.class public final Lh1/K;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lh1/P;

.field public final synthetic g:Lw2/i;


# direct methods
.method public constructor <init>(Lh1/P;LD2/e;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lh1/K;->f:Lh1/P;

    check-cast p2, Lw2/i;

    iput-object p2, p0, Lh1/K;->g:Lw2/i;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance v0, Lh1/K;

    iget-object v1, p0, Lh1/K;->g:Lw2/i;

    iget-object v2, p0, Lh1/K;->f:Lh1/P;

    invoke-direct {v0, v2, v1, p2}, Lh1/K;-><init>(Lh1/P;LD2/e;Lu2/d;)V

    iput-object p1, v0, Lh1/K;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lh1/K;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lh1/K;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lh1/K;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lh1/K;->d:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lh1/K;->e:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    new-instance v1, LQ2/n;

    invoke-direct {v1, v2}, LQ2/f0;-><init>(Z)V

    const/4 v3, 0x0

    invoke-virtual {v1, v3}, LQ2/f0;->N(LQ2/X;)V

    iget-object v4, p0, Lh1/K;->f:Lh1/P;

    iget-object v5, v4, Lh1/P;->g:LG1/q;

    invoke-virtual {v5}, LG1/q;->a()Lh1/a0;

    move-result-object v5

    new-instance v6, Lh1/S;

    iget-object v7, p0, Lh1/K;->g:Lw2/i;

    invoke-interface {p1}, LQ2/w;->n()Lu2/i;

    move-result-object p1

    invoke-direct {v6, v7, v1, v5, p1}, Lh1/S;-><init>(LD2/e;LQ2/n;Lh1/a0;Lu2/i;)V

    iget-object p1, v4, Lh1/P;->k:Lh1/m;

    iget-object v4, p1, Lh1/m;->f:Ljava/lang/Object;

    check-cast v4, LS2/e;

    invoke-interface {v4, v6}, LS2/t;->l(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, LS2/j;

    if-eqz v5, :cond_5

    instance-of p1, v4, LS2/j;

    if-eqz p1, :cond_2

    check-cast v4, LS2/j;

    goto :goto_0

    :cond_2
    move-object v4, v3

    :goto_0
    if-eqz v4, :cond_3

    iget-object v3, v4, LS2/j;->a:Ljava/lang/Throwable;

    :cond_3
    if-nez v3, :cond_4

    new-instance v3, LS2/o;

    const-string p1, "Channel was closed normally"

    invoke-direct {v3, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    :cond_4
    throw v3

    :cond_5
    instance-of v4, v4, LS2/k;

    if-nez v4, :cond_8

    iget-object v4, p1, Lh1/m;->g:Ljava/lang/Object;

    check-cast v4, LA/G;

    iget-object v4, v4, LA/G;->e:Ljava/lang/Object;

    check-cast v4, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    move-result v4

    if-nez v4, :cond_6

    new-instance v4, Lh1/V;

    invoke-direct {v4, p1, v3}, Lh1/V;-><init>(Lh1/m;Lu2/d;)V

    iget-object p1, p1, Lh1/m;->d:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    const/4 v5, 0x3

    invoke-static {p1, v3, v3, v4, v5}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    :cond_6
    iput v2, p0, Lh1/K;->d:I

    invoke-virtual {v1, p0}, LQ2/f0;->q(Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_7

    return-object v0

    :cond_7
    :goto_1
    return-object p1

    :cond_8
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Check failed."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
