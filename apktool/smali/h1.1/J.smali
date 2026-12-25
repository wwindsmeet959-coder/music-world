.class public final Lh1/J;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:Lh1/P;


# direct methods
.method public constructor <init>(Lh1/P;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lh1/J;->e:Lh1/P;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 1

    new-instance p1, Lh1/J;

    iget-object v0, p0, Lh1/J;->e:Lh1/P;

    invoke-direct {p1, v0, p2}, Lh1/J;-><init>(Lh1/P;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LT2/g;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lh1/J;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lh1/J;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lh1/J;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lh1/J;->d:I

    sget-object v2, Lq2/y;->a:Lq2/y;

    const/4 v3, 0x1

    iget-object v4, p0, Lh1/J;->e:Lh1/P;

    const/4 v5, 0x2

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v5, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, v4, Lh1/P;->h:Lh1/m;

    iput v3, p0, Lh1/J;->d:I

    iget-object p1, p1, Lh1/m;->e:Ljava/lang/Object;

    check-cast p1, LQ2/n;

    invoke-virtual {p1, p0}, LQ2/f0;->q(Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    goto :goto_0

    :cond_3
    move-object p1, v2

    :goto_0
    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_1
    invoke-virtual {v4}, Lh1/P;->f()Lh1/Z;

    move-result-object p1

    iget-object p1, p1, Lh1/Z;->c:LA/G;

    const/4 v1, -0x1

    invoke-static {p1, v1}, LT2/F;->e(LT2/f;I)LT2/f;

    move-result-object p1

    new-instance v1, LA/c;

    const/4 v3, 0x3

    invoke-direct {v1, v3, v4}, LA/c;-><init>(ILjava/lang/Object;)V

    iput v5, p0, Lh1/J;->d:I

    invoke-interface {p1, v1, p0}, LT2/f;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    return-object v0

    :cond_5
    :goto_2
    return-object v2
.end method
