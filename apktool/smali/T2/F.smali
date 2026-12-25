.class public abstract LT2/F;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LV2/u;

.field public static final b:LV2/u;

.field public static final c:LV2/u;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, LV2/u;

    const-string v1, "NO_VALUE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LT2/F;->a:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "NONE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LT2/F;->b:LV2/u;

    new-instance v0, LV2/u;

    const-string v1, "PENDING"

    invoke-direct {v0, v1, v2}, LV2/u;-><init>(Ljava/lang/String;I)V

    sput-object v0, LT2/F;->c:LV2/u;

    return-void
.end method

.method public static final a(IILS2/a;)LT2/E;
    .locals 1

    if-ltz p0, :cond_4

    if-ltz p1, :cond_3

    if-gtz p0, :cond_1

    if-gtz p1, :cond_1

    sget-object v0, LS2/a;->d:LS2/a;

    if-ne p2, v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    const-string p1, "replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy "

    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    add-int/2addr p1, p0

    if-gez p1, :cond_2

    const p1, 0x7fffffff

    :cond_2
    new-instance v0, LT2/E;

    invoke-direct {v0, p0, p1, p2}, LT2/E;-><init>(IILS2/a;)V

    return-object v0

    :cond_3
    const-string p0, "extraBufferCapacity cannot be negative, but was "

    invoke-static {p1, p0}, LB/j;->g(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    const-string p1, "replay cannot be negative, but was "

    invoke-static {p0, p1}, LB/j;->g(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static final b(Ljava/lang/Object;)LT2/Q;
    .locals 1

    new-instance v0, LT2/Q;

    if-nez p0, :cond_0

    sget-object p0, LU2/c;->b:LV2/u;

    :cond_0
    invoke-direct {v0, p0}, LT2/Q;-><init>(Ljava/lang/Object;)V

    return-object v0
.end method

.method public static final c(LT2/T;Lh1/p;Ljava/lang/Throwable;Lw2/c;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p3, LT2/i;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LT2/i;

    iget v1, v0, LT2/i;->f:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LT2/i;->f:I

    goto :goto_0

    :cond_0
    new-instance v0, LT2/i;

    invoke-direct {v0, p3}, Lw2/c;-><init>(Lu2/d;)V

    :goto_0
    iget-object p3, v0, LT2/i;->e:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, LT2/i;->f:I

    sget-object v3, Lq2/y;->a:Lq2/y;

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p2, v0, LT2/i;->d:Ljava/lang/Throwable;

    :try_start_0
    invoke-static {p3}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p0

    goto :goto_3

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p3}, Lq2/a;->e(Ljava/lang/Object;)V

    :try_start_1
    iput-object p2, v0, LT2/i;->d:Ljava/lang/Throwable;

    iput v4, v0, LT2/i;->f:I

    invoke-virtual {p1, p0, p2, v0}, Lh1/p;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne v3, v1, :cond_3

    goto :goto_2

    :cond_3
    :goto_1
    move-object v1, v3

    :goto_2
    return-object v1

    :goto_3
    if-eqz p2, :cond_4

    if-eq p2, p0, :cond_4

    invoke-static {p0, p2}, Lq2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :cond_4
    throw p0
.end method

.method public static final d([Ljava/lang/Object;JLjava/lang/Object;)V
    .locals 0

    long-to-int p1, p1

    array-length p2, p0

    add-int/lit8 p2, p2, -0x1

    and-int/2addr p1, p2

    aput-object p3, p0, p1

    return-void
.end method

.method public static e(LT2/f;I)LT2/f;
    .locals 3

    sget-object v0, LS2/a;->d:LS2/a;

    const/4 v1, -0x1

    if-gez p1, :cond_1

    const/4 v2, -0x2

    if-eq p1, v2, :cond_1

    if-ne p1, v1, :cond_0

    goto :goto_0

    :cond_0
    const-string p0, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was "

    invoke-static {p1, p0}, LB/j;->g(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    if-ne p1, v1, :cond_2

    sget-object v0, LS2/a;->e:LS2/a;

    const/4 p1, 0x0

    :cond_2
    instance-of v1, p0, LU2/q;

    sget-object v2, Lu2/j;->d:Lu2/j;

    if-eqz v1, :cond_3

    check-cast p0, LU2/q;

    invoke-interface {p0, v2, p1, v0}, LU2/q;->e(Lu2/i;ILS2/a;)LT2/f;

    move-result-object p0

    goto :goto_1

    :cond_3
    new-instance v1, LU2/j;

    invoke-direct {v1, p1, v0, p0, v2}, LU2/i;-><init>(ILS2/a;LT2/f;Lu2/i;)V

    move-object p0, v1

    :goto_1
    return-object p0
.end method

.method public static final f(LA/G;I)LT2/I;
    .locals 3

    sget-object v0, LS2/i;->b:LS2/h;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget v0, LS2/h;->b:I

    if-ge p1, v0, :cond_0

    goto :goto_0

    :cond_0
    move v0, p1

    :goto_0
    sub-int/2addr v0, p1

    sget-object p1, LS2/a;->d:LS2/a;

    new-instance v1, LT2/I;

    sget-object v2, Lu2/j;->d:Lu2/j;

    invoke-direct {v1, v0, p1, p0, v2}, LT2/I;-><init>(ILS2/a;LT2/f;Lu2/i;)V

    return-object v1
.end method

.method public static final g(LT2/f;)LT2/f;
    .locals 1

    instance-of v0, p0, LT2/O;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    instance-of v0, p0, LT2/e;

    if-eqz v0, :cond_1

    move-object v0, p0

    check-cast v0, LT2/e;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_0

    :cond_1
    new-instance v0, LT2/e;

    invoke-direct {v0, p0}, LT2/e;-><init>(LT2/f;)V

    move-object p0, v0

    :goto_0
    return-object p0
.end method

.method public static final h(LT2/g;LS2/i;ZLw2/c;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p3, LT2/h;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LT2/h;

    iget v1, v0, LT2/h;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LT2/h;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LT2/h;

    invoke-direct {v0, p3}, Lw2/c;-><init>(Lu2/d;)V

    :goto_0
    iget-object p3, v0, LT2/h;->h:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, LT2/h;->i:I

    const/4 v3, 0x0

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v2, :cond_4

    if-eq v2, v5, :cond_3

    if-ne v2, v4, :cond_2

    iget-boolean p2, v0, LT2/h;->g:Z

    iget-object p0, v0, LT2/h;->f:LS2/c;

    iget-object p1, v0, LT2/h;->e:LS2/s;

    iget-object v2, v0, LT2/h;->d:LT2/g;

    :try_start_0
    invoke-static {p3}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    move-object p3, p0

    move-object p0, v2

    goto :goto_1

    :catchall_0
    move-exception p0

    goto :goto_3

    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_3
    iget-boolean p2, v0, LT2/h;->g:Z

    iget-object p0, v0, LT2/h;->f:LS2/c;

    iget-object p1, v0, LT2/h;->e:LS2/s;

    iget-object v2, v0, LT2/h;->d:LT2/g;

    :try_start_1
    invoke-static {p3}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_2

    :cond_4
    invoke-static {p3}, Lq2/a;->e(Ljava/lang/Object;)V

    instance-of p3, p0, LT2/T;

    if-nez p3, :cond_b

    :try_start_2
    invoke-interface {p1}, LS2/s;->iterator()LS2/c;

    move-result-object p3

    :goto_1
    iput-object p0, v0, LT2/h;->d:LT2/g;

    iput-object p1, v0, LT2/h;->e:LS2/s;

    iput-object p3, v0, LT2/h;->f:LS2/c;

    iput-boolean p2, v0, LT2/h;->g:Z

    iput v5, v0, LT2/h;->i:I

    invoke-virtual {p3, v0}, LS2/c;->b(Lw2/c;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_5

    return-object v1

    :cond_5
    move-object v6, v2

    move-object v2, p0

    move-object p0, p3

    move-object p3, v6

    :goto_2
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    if-eqz p3, :cond_6

    invoke-virtual {p0}, LS2/c;->c()Ljava/lang/Object;

    move-result-object p3

    iput-object v2, v0, LT2/h;->d:LT2/g;

    iput-object p1, v0, LT2/h;->e:LS2/s;

    iput-object p0, v0, LT2/h;->f:LS2/c;

    iput-boolean p2, v0, LT2/h;->g:Z

    iput v4, v0, LT2/h;->i:I

    invoke-interface {v2, p3, v0}, LT2/g;->emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object p3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-ne p3, v1, :cond_1

    return-object v1

    :cond_6
    if-eqz p2, :cond_7

    invoke-interface {p1, v3}, LS2/s;->b(Ljava/util/concurrent/CancellationException;)V

    :cond_7
    sget-object p0, Lq2/y;->a:Lq2/y;

    return-object p0

    :goto_3
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception p3

    if-eqz p2, :cond_a

    instance-of p2, p0, Ljava/util/concurrent/CancellationException;

    if-eqz p2, :cond_8

    move-object v3, p0

    check-cast v3, Ljava/util/concurrent/CancellationException;

    :cond_8
    if-nez v3, :cond_9

    new-instance v3, Ljava/util/concurrent/CancellationException;

    const-string p2, "Channel was consumed, consumer had failed"

    invoke-direct {v3, p2}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    :cond_9
    invoke-interface {p1, v3}, LS2/s;->b(Ljava/util/concurrent/CancellationException;)V

    :cond_a
    throw p3

    :cond_b
    check-cast p0, LT2/T;

    iget-object p0, p0, LT2/T;->d:Ljava/lang/Throwable;

    throw p0
.end method

.method public static final i(LT2/f;LD2/e;Lw2/c;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p2, LT2/t;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LT2/t;

    iget v1, v0, LT2/t;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LT2/t;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LT2/t;

    invoke-direct {v0, p2}, Lw2/c;-><init>(Lu2/d;)V

    :goto_0
    iget-object p2, v0, LT2/t;->g:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, LT2/t;->h:I

    sget-object v3, LU2/c;->b:LV2/u;

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p0, v0, LT2/t;->f:LC/J;

    iget-object p1, v0, LT2/t;->e:LE2/w;

    iget-object v0, v0, LT2/t;->d:LD2/e;

    :try_start_0
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catch LU2/a; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p2

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    new-instance p2, LE2/w;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    iput-object v3, p2, LE2/w;->d:Ljava/lang/Object;

    new-instance v2, LC/J;

    invoke-direct {v2, p1, p2}, LC/J;-><init>(LD2/e;LE2/w;)V

    :try_start_1
    iput-object p1, v0, LT2/t;->d:LD2/e;

    iput-object p2, v0, LT2/t;->e:LE2/w;

    iput-object v2, v0, LT2/t;->f:LC/J;

    iput v4, v0, LT2/t;->h:I

    invoke-interface {p0, v2, v0}, LT2/f;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    move-result-object p0
    :try_end_1
    .catch LU2/a; {:try_start_1 .. :try_end_1} :catch_1

    if-ne p0, v1, :cond_3

    goto :goto_3

    :cond_3
    move-object v0, p1

    move-object p1, p2

    goto :goto_2

    :catch_1
    move-exception p0

    move-object v0, p1

    move-object p1, p2

    move-object p2, p0

    move-object p0, v2

    :goto_1
    iget-object v1, p2, LU2/a;->d:LT2/g;

    if-ne v1, p0, :cond_5

    :goto_2
    iget-object v1, p1, LE2/w;->d:Ljava/lang/Object;

    if-eq v1, v3, :cond_4

    :goto_3
    return-object v1

    :cond_4
    new-instance p0, Ljava/util/NoSuchElementException;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "Expected at least one element matching the predicate "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_5
    throw p2
.end method

.method public static final j(LT2/f;Lw2/c;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p1, LT2/s;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LT2/s;

    iget v1, v0, LT2/s;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LT2/s;->g:I

    goto :goto_0

    :cond_0
    new-instance v0, LT2/s;

    invoke-direct {v0, p1}, Lw2/c;-><init>(Lu2/d;)V

    :goto_0
    iget-object p1, v0, LT2/s;->f:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, LT2/s;->g:I

    sget-object v3, LU2/c;->b:LV2/u;

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p0, v0, LT2/s;->e:LA/c;

    iget-object v0, v0, LT2/s;->d:LE2/w;

    :try_start_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catch LU2/a; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    new-instance p1, LE2/w;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object v3, p1, LE2/w;->d:Ljava/lang/Object;

    new-instance v2, LA/c;

    const/4 v5, 0x1

    invoke-direct {v2, v5, p1}, LA/c;-><init>(ILjava/lang/Object;)V

    :try_start_1
    iput-object p1, v0, LT2/s;->d:LE2/w;

    iput-object v2, v0, LT2/s;->e:LA/c;

    iput v4, v0, LT2/s;->g:I

    invoke-interface {p0, v2, v0}, LT2/f;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    move-result-object p0
    :try_end_1
    .catch LU2/a; {:try_start_1 .. :try_end_1} :catch_1

    if-ne p0, v1, :cond_3

    goto :goto_3

    :cond_3
    move-object v0, p1

    goto :goto_2

    :catch_1
    move-exception p0

    move-object v0, p1

    move-object p1, p0

    move-object p0, v2

    :goto_1
    iget-object v1, p1, LU2/a;->d:LT2/g;

    if-ne v1, p0, :cond_5

    :goto_2
    iget-object v1, v0, LE2/w;->d:Ljava/lang/Object;

    if-eq v1, v3, :cond_4

    :goto_3
    return-object v1

    :cond_4
    new-instance p0, Ljava/util/NoSuchElementException;

    const-string p1, "Expected at least one element"

    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_5
    throw p1
.end method

.method public static final k(LT2/B;Lu2/i;ILS2/a;)LT2/f;
    .locals 1

    if-eqz p2, :cond_0

    const/4 v0, -0x3

    if-ne p2, v0, :cond_1

    :cond_0
    sget-object v0, LS2/a;->d:LS2/a;

    if-ne p3, v0, :cond_1

    return-object p0

    :cond_1
    new-instance v0, LU2/j;

    invoke-direct {v0, p2, p3, p0, p1}, LU2/i;-><init>(ILS2/a;LT2/f;Lu2/i;)V

    return-object v0
.end method
