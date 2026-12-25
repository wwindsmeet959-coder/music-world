.class public final Lh1/B;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public d:Ljava/lang/Throwable;

.field public e:I

.field public final synthetic f:Lh1/P;


# direct methods
.method public constructor <init>(Lh1/P;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lh1/B;->f:Lh1/P;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, Lh1/B;

    iget-object v1, p0, Lh1/B;->f:Lh1/P;

    invoke-direct {v0, v1, p1}, Lh1/B;-><init>(Lh1/P;Lu2/d;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lu2/d;

    invoke-virtual {p0, p1}, Lh1/B;->create(Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lh1/B;

    sget-object v0, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, v0}, Lh1/B;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lh1/B;->e:I

    iget-object v2, p0, Lh1/B;->f:Lh1/P;

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v3, :cond_0

    iget-object v0, p0, Lh1/B;->d:Ljava/lang/Throwable;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_2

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

    goto :goto_1

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    :try_start_1
    iput v4, p0, Lh1/B;->e:I

    invoke-static {v2, v4, p0}, Lh1/P;->e(Lh1/P;ZLw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    check-cast p1, Lh1/a0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_3

    :goto_1
    invoke-virtual {v2}, Lh1/P;->f()Lh1/Z;

    move-result-object v1

    iput-object p1, p0, Lh1/B;->d:Ljava/lang/Throwable;

    iput v3, p0, Lh1/B;->e:I

    invoke-virtual {v1}, Lh1/Z;->a()Ljava/lang/Integer;

    move-result-object v1

    if-ne v1, v0, :cond_4

    return-object v0

    :cond_4
    move-object v0, p1

    move-object p1, v1

    :goto_2
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    new-instance v1, Lh1/T;

    invoke-direct {v1, v0, p1}, Lh1/T;-><init>(Ljava/lang/Throwable;I)V

    move-object p1, v1

    :goto_3
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    new-instance v1, Lq2/i;

    invoke-direct {v1, p1, v0}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v1
.end method
