.class public final LA/p;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:LQ2/X;

.field public final synthetic f:LA/r;


# direct methods
.method public constructor <init>(LQ2/X;LA/r;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LA/p;->e:LQ2/X;

    iput-object p2, p0, LA/p;->f:LA/r;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance p1, LA/p;

    iget-object v0, p0, LA/p;->e:LQ2/X;

    iget-object v1, p0, LA/p;->f:LA/r;

    invoke-direct {p1, v0, v1, p2}, LA/p;-><init>(LQ2/X;LA/r;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LA/p;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LA/p;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LA/p;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, Lv2/a;->d:Lv2/a;

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LA/p;->d:I

    const/4 v2, 0x0

    const-wide/16 v3, 0x1f4

    const/4 v5, 0x3

    const/4 v6, 0x2

    const/4 v7, 0x1

    iget-object v8, p0, LA/p;->f:LA/r;

    if-eqz v1, :cond_3

    if-eq v1, v7, :cond_2

    if-eq v1, v6, :cond_1

    if-ne v1, v5, :cond_0

    :try_start_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :try_start_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_3
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, LA/p;->e:LQ2/X;

    if-eqz p1, :cond_4

    iput v7, p0, LA/p;->d:I

    invoke-static {p1, p0}, LQ2/y;->d(LQ2/X;Lw2/i;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_0
    :try_start_2
    iget-object p1, v8, LA/r;->b:LJ/f0;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-virtual {p1, v1}, LJ/f0;->i(F)V

    iput v6, p0, LA/p;->d:I

    invoke-static {v3, v4, p0}, LQ2/y;->f(JLw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    return-object v0

    :cond_5
    :goto_1
    iget-object p1, v8, LA/r;->b:LJ/f0;

    invoke-virtual {p1, v2}, LJ/f0;->i(F)V

    iput v5, p0, LA/p;->d:I

    invoke-static {v3, v4, p0}, LQ2/y;->f(JLw2/c;)Ljava/lang/Object;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-ne p1, v0, :cond_4

    return-object v0

    :goto_2
    iget-object v0, v8, LA/r;->b:LJ/f0;

    invoke-virtual {v0, v2}, LJ/f0;->i(F)V

    throw p1
.end method
