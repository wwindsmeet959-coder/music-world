.class public final LT2/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT2/f;


# instance fields
.field public final synthetic d:LA/A;

.field public final synthetic e:Lh1/p;


# direct methods
.method public constructor <init>(LA/A;Lh1/p;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LT2/k;->d:LA/A;

    iput-object p2, p0, LT2/k;->e:Lh1/p;

    return-void
.end method


# virtual methods
.method public final collect(LT2/g;Lu2/d;)Ljava/lang/Object;
    .locals 9

    instance-of v0, p2, LT2/j;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LT2/j;

    iget v1, v0, LT2/j;->e:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LT2/j;->e:I

    goto :goto_0

    :cond_0
    new-instance v0, LT2/j;

    invoke-direct {v0, p0, p2}, LT2/j;-><init>(LT2/k;Lu2/d;)V

    :goto_0
    iget-object p2, v0, LT2/j;->d:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, LT2/j;->e:I

    sget-object v3, Lq2/y;->a:Lq2/y;

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-eqz v2, :cond_4

    if-eq v2, v6, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p1, v0, LT2/j;->g:Ljava/lang/Object;

    check-cast p1, LU2/t;

    :try_start_0
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p2

    goto :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, LT2/j;->g:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Throwable;

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_6

    :cond_3
    iget-object p1, v0, LT2/j;->h:LT2/g;

    iget-object v2, v0, LT2/j;->g:Ljava/lang/Object;

    check-cast v2, LT2/k;

    :try_start_1
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception p1

    goto :goto_5

    :cond_4
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    :try_start_2
    iget-object p2, p0, LT2/k;->d:LA/A;

    iput-object p0, v0, LT2/j;->g:Ljava/lang/Object;

    iput-object p1, v0, LT2/j;->h:LT2/g;

    iput v6, v0, LT2/j;->e:I

    invoke-virtual {p2, p1, v0}, LA/A;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    move-result-object p2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    if-ne p2, v1, :cond_5

    return-object v1

    :cond_5
    move-object v2, p0

    :goto_1
    new-instance p2, LU2/t;

    invoke-interface {v0}, Lu2/d;->getContext()Lu2/i;

    move-result-object v5

    invoke-direct {p2, p1, v5}, LU2/t;-><init>(LT2/g;Lu2/i;)V

    :try_start_3
    iget-object p1, v2, LT2/k;->e:Lh1/p;

    iput-object p2, v0, LT2/j;->g:Ljava/lang/Object;

    iput-object v7, v0, LT2/j;->h:LT2/g;

    iput v4, v0, LT2/j;->e:I

    invoke-virtual {p1, p2, v7, v0}, Lh1/p;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    if-ne v3, v1, :cond_6

    return-object v1

    :cond_6
    move-object p1, p2

    :goto_2
    invoke-virtual {p1}, Lw2/c;->releaseIntercepted()V

    return-object v3

    :goto_3
    move-object v8, p2

    move-object p2, p1

    move-object p1, v8

    goto :goto_4

    :catchall_2
    move-exception p1

    goto :goto_3

    :goto_4
    invoke-virtual {p1}, Lw2/c;->releaseIntercepted()V

    throw p2

    :catchall_3
    move-exception p1

    move-object v2, p0

    :goto_5
    new-instance p2, LT2/T;

    invoke-direct {p2, p1}, LT2/T;-><init>(Ljava/lang/Throwable;)V

    iget-object v2, v2, LT2/k;->e:Lh1/p;

    iput-object p1, v0, LT2/j;->g:Ljava/lang/Object;

    iput-object v7, v0, LT2/j;->h:LT2/g;

    iput v5, v0, LT2/j;->e:I

    invoke-static {p2, v2, p1, v0}, LT2/F;->c(LT2/T;Lh1/p;Ljava/lang/Throwable;Lw2/c;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_7

    return-object v1

    :cond_7
    :goto_6
    throw p1
.end method
