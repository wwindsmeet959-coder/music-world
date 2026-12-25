.class public final Lh1/y;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:Lh1/c;

.field public e:I

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lh1/P;


# direct methods
.method public constructor <init>(Lh1/P;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lh1/y;->g:Lh1/P;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, Lh1/y;

    iget-object v1, p0, Lh1/y;->g:Lh1/P;

    invoke-direct {v0, v1, p2}, Lh1/y;-><init>(Lh1/P;Lu2/d;)V

    iput-object p1, v0, Lh1/y;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LT2/g;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lh1/y;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lh1/y;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lh1/y;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lh1/y;->e:I

    sget-object v2, Lq2/y;->a:Lq2/y;

    iget-object v3, p0, Lh1/y;->g:Lh1/P;

    const/4 v4, 0x3

    const/4 v5, 0x1

    const/4 v6, 0x2

    const/4 v7, 0x0

    if-eqz v1, :cond_3

    if-eq v1, v5, :cond_2

    if-eq v1, v6, :cond_1

    if-ne v1, v4, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_5

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Lh1/y;->d:Lh1/c;

    iget-object v5, p0, Lh1/y;->f:Ljava/lang/Object;

    check-cast v5, LT2/g;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    iget-object v1, p0, Lh1/y;->f:Ljava/lang/Object;

    check-cast v1, LT2/g;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object v5, v1

    goto :goto_0

    :cond_3
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lh1/y;->f:Ljava/lang/Object;

    check-cast p1, LT2/g;

    iput-object p1, p0, Lh1/y;->f:Ljava/lang/Object;

    iput v5, p0, Lh1/y;->e:I

    iget-object v1, v3, Lh1/P;->c:LQ2/w;

    invoke-interface {v1}, LQ2/w;->n()Lu2/i;

    move-result-object v1

    new-instance v5, Lh1/G;

    invoke-direct {v5, v3, v7}, Lh1/G;-><init>(Lh1/P;Lu2/d;)V

    invoke-static {v1, v5, p0}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_4

    return-object v0

    :cond_4
    move-object v5, p1

    move-object p1, v1

    :goto_0
    move-object v1, p1

    check-cast v1, Lh1/a0;

    instance-of p1, v1, Lh1/c;

    if-eqz p1, :cond_5

    move-object p1, v1

    check-cast p1, Lh1/c;

    iget-object p1, p1, Lh1/c;->b:Ljava/lang/Object;

    iput-object v5, p0, Lh1/y;->f:Ljava/lang/Object;

    move-object v8, v1

    check-cast v8, Lh1/c;

    iput-object v8, p0, Lh1/y;->d:Lh1/c;

    iput v6, p0, Lh1/y;->e:I

    invoke-interface {v5, p1, p0}, LT2/g;->emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    return-object v0

    :cond_5
    instance-of p1, v1, Lh1/c0;

    if-nez p1, :cond_d

    instance-of p1, v1, Lh1/T;

    if-nez p1, :cond_c

    instance-of p1, v1, Lh1/Q;

    if-eqz p1, :cond_6

    return-object v2

    :cond_6
    :goto_1
    iget-object p1, v3, Lh1/P;->g:LG1/q;

    iget-object p1, p1, LG1/q;->e:LT2/Q;

    new-instance v3, Lh1/v;

    invoke-direct {v3, v6, v7}, Lw2/i;-><init>(ILu2/d;)V

    new-instance v6, LA/A;

    const/16 v8, 0xc

    invoke-direct {v6, p1, v3, v8}, LA/A;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    new-instance p1, Lh1/w;

    invoke-direct {p1, v1, v7}, Lh1/w;-><init>(Lh1/a0;Lu2/d;)V

    iput-object v7, p0, Lh1/y;->f:Ljava/lang/Object;

    iput-object v7, p0, Lh1/y;->d:Lh1/c;

    iput v4, p0, Lh1/y;->e:I

    instance-of v1, v5, LT2/T;

    if-nez v1, :cond_b

    new-instance v1, LG1/p;

    const/4 v3, 0x2

    invoke-direct {v1, v5, v3}, LG1/p;-><init>(LT2/g;I)V

    new-instance v3, LE2/s;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    new-instance v4, LT2/d;

    invoke-direct {v4, v3, v1, p1}, LT2/d;-><init>(LE2/s;LT2/g;LD2/e;)V

    invoke-virtual {v6, v4, p0}, LA/A;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_7

    goto :goto_2

    :cond_7
    move-object p1, v2

    :goto_2
    if-ne p1, v0, :cond_8

    goto :goto_3

    :cond_8
    move-object p1, v2

    :goto_3
    if-ne p1, v0, :cond_9

    goto :goto_4

    :cond_9
    move-object p1, v2

    :goto_4
    if-ne p1, v0, :cond_a

    return-object v0

    :cond_a
    :goto_5
    return-object v2

    :cond_b
    check-cast v5, LT2/T;

    iget-object p1, v5, LT2/T;->d:Ljava/lang/Throwable;

    throw p1

    :cond_c
    check-cast v1, Lh1/T;

    iget-object p1, v1, Lh1/T;->b:Ljava/lang/Throwable;

    throw p1

    :cond_d
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
