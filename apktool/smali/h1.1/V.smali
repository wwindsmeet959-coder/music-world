.class public final Lh1/V;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:Lh1/M;

.field public e:I

.field public final synthetic f:Lh1/m;


# direct methods
.method public constructor <init>(Lh1/m;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lh1/V;->f:Lh1/m;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 1

    new-instance p1, Lh1/V;

    iget-object v0, p0, Lh1/V;->f:Lh1/m;

    invoke-direct {p1, v0, p2}, Lh1/V;-><init>(Lh1/m;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lh1/V;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lh1/V;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lh1/V;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lh1/V;->e:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    iget-object v4, p0, Lh1/V;->f:Lh1/m;

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Lh1/V;->d:Lh1/M;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, v4, Lh1/m;->g:Ljava/lang/Object;

    check-cast p1, LA/G;

    iget-object p1, p1, LA/G;->e:Ljava/lang/Object;

    check-cast p1, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result p1

    if-lez p1, :cond_6

    :cond_3
    iget-object p1, v4, Lh1/m;->d:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    invoke-interface {p1}, LQ2/w;->n()Lu2/i;

    move-result-object p1

    invoke-static {p1}, LQ2/y;->g(Lu2/i;)V

    iget-object p1, v4, Lh1/m;->e:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lh1/M;

    iput-object v1, p0, Lh1/V;->d:Lh1/M;

    iput v3, p0, Lh1/V;->e:I

    iget-object p1, v4, Lh1/m;->f:Ljava/lang/Object;

    check-cast p1, LS2/e;

    invoke-virtual {p1, p0}, LS2/e;->a(Lw2/i;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_0
    const/4 v5, 0x0

    iput-object v5, p0, Lh1/V;->d:Lh1/M;

    iput v2, p0, Lh1/V;->e:I

    invoke-interface {v1, p1, p0}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    return-object v0

    :cond_5
    :goto_1
    iget-object p1, v4, Lh1/m;->g:Ljava/lang/Object;

    check-cast p1, LA/G;

    iget-object p1, p1, LA/G;->e:Ljava/lang/Object;

    check-cast p1, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    move-result p1

    if-nez p1, :cond_3

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Check failed."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
