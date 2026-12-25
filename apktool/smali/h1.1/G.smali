.class public final Lh1/G;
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

    iput-object p1, p0, Lh1/G;->e:Lh1/P;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 1

    new-instance p1, Lh1/G;

    iget-object v0, p0, Lh1/G;->e:Lh1/P;

    invoke-direct {p1, v0, p2}, Lh1/G;-><init>(Lh1/P;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lh1/G;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lh1/G;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lh1/G;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lh1/G;->d:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    iget-object v4, p0, Lh1/G;->e:Lh1/P;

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
    :try_start_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, v4, Lh1/P;->g:LG1/q;

    invoke-virtual {p1}, LG1/q;->a()Lh1/a0;

    move-result-object p1

    instance-of p1, p1, Lh1/Q;

    if-eqz p1, :cond_3

    iget-object p1, v4, Lh1/P;->g:LG1/q;

    invoke-virtual {p1}, LG1/q;->a()Lh1/a0;

    move-result-object p1

    goto :goto_2

    :cond_3
    :try_start_1
    iput v3, p0, Lh1/G;->d:I

    invoke-virtual {v4, p0}, Lh1/P;->g(Lw2/c;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_0
    iput v2, p0, Lh1/G;->d:I

    const/4 p1, 0x0

    invoke-static {v4, p1, p0}, Lh1/P;->d(Lh1/P;ZLu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    return-object v0

    :cond_5
    :goto_1
    check-cast p1, Lh1/a0;

    :goto_2
    return-object p1

    :goto_3
    new-instance v0, Lh1/T;

    const/4 v1, -0x1

    invoke-direct {v0, p1, v1}, Lh1/T;-><init>(Ljava/lang/Throwable;I)V

    return-object v0
.end method
