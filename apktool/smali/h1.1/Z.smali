.class public final Lh1/Z;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LY2/c;

.field public final b:LA/G;

.field public final c:LA/G;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, LY2/d;->a()LY2/c;

    move-result-object p1

    iput-object p1, p0, Lh1/Z;->a:LY2/c;

    new-instance p1, LA/G;

    const/16 v0, 0x1b

    invoke-direct {p1, v0}, LA/G;-><init>(I)V

    iput-object p1, p0, Lh1/Z;->b:LA/G;

    new-instance p1, Lh1/Y;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p1, v0, v1}, Lw2/i;-><init>(ILu2/d;)V

    new-instance v0, LA/G;

    invoke-direct {v0, p1}, LA/G;-><init>(LD2/e;)V

    iput-object v0, p0, Lh1/Z;->c:LA/G;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Integer;
    .locals 2

    iget-object v0, p0, Lh1/Z;->b:LA/G;

    iget-object v0, v0, LA/G;->e:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    new-instance v1, Ljava/lang/Integer;

    invoke-direct {v1, v0}, Ljava/lang/Integer;-><init>(I)V

    return-object v1
.end method

.method public final b(LD2/c;Lw2/c;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p2, Lh1/W;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lh1/W;

    iget v1, v0, Lh1/W;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lh1/W;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, Lh1/W;

    invoke-direct {v0, p0, p2}, Lh1/W;-><init>(Lh1/Z;Lw2/c;)V

    :goto_0
    iget-object p2, v0, Lh1/W;->f:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lh1/W;->h:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lh1/W;->d:Ljava/lang/Object;

    check-cast p1, LY2/a;

    :try_start_0
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p2

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lh1/W;->e:LY2/c;

    iget-object v2, v0, Lh1/W;->d:Ljava/lang/Object;

    check-cast v2, LD2/c;

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object p2, p1

    move-object p1, v2

    goto :goto_1

    :cond_3
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    iput-object p1, v0, Lh1/W;->d:Ljava/lang/Object;

    iget-object p2, p0, Lh1/Z;->a:LY2/c;

    iput-object p2, v0, Lh1/W;->e:LY2/c;

    iput v4, v0, Lh1/W;->h:I

    invoke-virtual {p2, v5, v0}, LY2/c;->c(Ljava/lang/Object;Lw2/c;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_4

    return-object v1

    :cond_4
    :goto_1
    :try_start_1
    iput-object p2, v0, Lh1/W;->d:Ljava/lang/Object;

    iput-object v5, v0, Lh1/W;->e:LY2/c;

    iput v3, v0, Lh1/W;->h:I

    invoke-interface {p1, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne p1, v1, :cond_5

    return-object v1

    :cond_5
    move-object v6, p2

    move-object p2, p1

    move-object p1, v6

    :goto_2
    check-cast p1, LY2/c;

    invoke-virtual {p1, v5}, LY2/c;->e(Ljava/lang/Object;)V

    return-object p2

    :catchall_1
    move-exception p1

    move-object v6, p2

    move-object p2, p1

    move-object p1, v6

    :goto_3
    check-cast p1, LY2/c;

    invoke-virtual {p1, v5}, LY2/c;->e(Ljava/lang/Object;)V

    throw p2
.end method

.method public final c(LD2/e;Lw2/c;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p2, Lh1/X;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lh1/X;

    iget v1, v0, Lh1/X;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lh1/X;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, Lh1/X;

    invoke-direct {v0, p0, p2}, Lh1/X;-><init>(Lh1/Z;Lw2/c;)V

    :goto_0
    iget-object p2, v0, Lh1/X;->f:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lh1/X;->h:I

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-boolean p1, v0, Lh1/X;->e:Z

    iget-object v0, v0, Lh1/X;->d:LY2/c;

    :try_start_0
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p2

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p2, p0, Lh1/Z;->a:LY2/c;

    invoke-virtual {p2, v4}, LY2/c;->d(Ljava/lang/Object;)Z

    move-result v2

    :try_start_1
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    iput-object p2, v0, Lh1/X;->d:LY2/c;

    iput-boolean v2, v0, Lh1/X;->e:Z

    iput v3, v0, Lh1/X;->h:I

    invoke-interface {p1, v5, v0}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p2

    move-object p2, p1

    move p1, v2

    :goto_1
    if-eqz p1, :cond_4

    invoke-virtual {v0, v4}, LY2/c;->e(Ljava/lang/Object;)V

    :cond_4
    return-object p2

    :catchall_1
    move-exception p1

    move-object v0, p2

    move-object p2, p1

    move p1, v2

    :goto_2
    if-eqz p1, :cond_5

    invoke-virtual {v0, v4}, LY2/c;->e(Ljava/lang/Object;)V

    :cond_5
    throw p2
.end method
