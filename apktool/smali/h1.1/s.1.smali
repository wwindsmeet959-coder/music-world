.class public final Lh1/s;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lh1/P;


# direct methods
.method public constructor <init>(Lh1/P;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lh1/s;->f:Lh1/P;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, Lh1/s;

    iget-object v1, p0, Lh1/s;->f:Lh1/P;

    invoke-direct {v0, v1, p2}, Lh1/s;-><init>(Lh1/P;Lu2/d;)V

    iput-object p1, v0, Lh1/s;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LS2/r;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lh1/s;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lh1/s;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lh1/s;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lh1/s;->d:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lh1/s;->e:Ljava/lang/Object;

    check-cast p1, LS2/r;

    sget-object v1, LQ2/x;->e:LQ2/x;

    new-instance v3, Lh1/r;

    iget-object v4, p0, Lh1/s;->f:Lh1/P;

    const/4 v5, 0x0

    invoke-direct {v3, v4, v5}, Lh1/r;-><init>(Lh1/P;Lu2/d;)V

    invoke-static {p1, v5, v1, v3, v2}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    move-result-object v1

    iget-object v3, v4, Lh1/P;->e:LA/G;

    new-instance v4, Lh1/o;

    invoke-direct {v4, v1, v5}, Lh1/o;-><init>(LQ2/B;Lu2/d;)V

    new-instance v6, LA/A;

    const/16 v7, 0xa

    invoke-direct {v6, v4, v3, v7}, LA/A;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    new-instance v3, Lh1/p;

    invoke-direct {v3, v1, v5}, Lh1/p;-><init>(LQ2/B;Lu2/d;)V

    new-instance v1, LT2/k;

    invoke-direct {v1, v6, v3}, LT2/k;-><init>(LA/A;Lh1/p;)V

    new-instance v3, LA/c;

    const/4 v4, 0x2

    invoke-direct {v3, v4, p1}, LA/c;-><init>(ILjava/lang/Object;)V

    iput v2, p0, Lh1/s;->d:I

    invoke-virtual {v1, v3, p0}, LT2/k;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
