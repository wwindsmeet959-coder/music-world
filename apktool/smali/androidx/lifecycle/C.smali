.class public final Landroidx/lifecycle/C;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:LY2/a;

.field public e:Lq1/b;

.field public f:I

.field public final synthetic g:LY2/c;

.field public final synthetic h:Lq1/b;


# direct methods
.method public constructor <init>(LY2/c;Lq1/b;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Landroidx/lifecycle/C;->g:LY2/c;

    iput-object p2, p0, Landroidx/lifecycle/C;->h:Lq1/b;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance p1, Landroidx/lifecycle/C;

    iget-object v0, p0, Landroidx/lifecycle/C;->g:LY2/c;

    iget-object v1, p0, Landroidx/lifecycle/C;->h:Lq1/b;

    invoke-direct {p1, v0, v1, p2}, Landroidx/lifecycle/C;-><init>(LY2/c;Lq1/b;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Landroidx/lifecycle/C;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Landroidx/lifecycle/C;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Landroidx/lifecycle/C;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Landroidx/lifecycle/C;->f:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, Landroidx/lifecycle/C;->d:LY2/a;

    :try_start_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Landroidx/lifecycle/C;->e:Lq1/b;

    iget-object v3, p0, Landroidx/lifecycle/C;->d:LY2/a;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object p1, v3

    goto :goto_0

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Landroidx/lifecycle/C;->g:LY2/c;

    iput-object p1, p0, Landroidx/lifecycle/C;->d:LY2/a;

    iget-object v1, p0, Landroidx/lifecycle/C;->h:Lq1/b;

    iput-object v1, p0, Landroidx/lifecycle/C;->e:Lq1/b;

    iput v3, p0, Landroidx/lifecycle/C;->f:I

    invoke-virtual {p1, v4, p0}, LY2/c;->c(Ljava/lang/Object;Lw2/c;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    :try_start_1
    new-instance v3, Landroidx/lifecycle/B;

    invoke-direct {v3, v1, v4}, Landroidx/lifecycle/B;-><init>(LD2/e;Lu2/d;)V

    iput-object p1, p0, Landroidx/lifecycle/C;->d:LY2/a;

    iput-object v4, p0, Landroidx/lifecycle/C;->e:Lq1/b;

    iput v2, p0, Landroidx/lifecycle/C;->f:I

    invoke-static {v3, p0}, LQ2/y;->e(LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne v1, v0, :cond_4

    return-object v0

    :cond_4
    move-object v0, p1

    :goto_1
    check-cast v0, LY2/c;

    invoke-virtual {v0, v4}, LY2/c;->e(Ljava/lang/Object;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :catchall_1
    move-exception v0

    move-object v5, v0

    move-object v0, p1

    move-object p1, v5

    :goto_2
    check-cast v0, LY2/c;

    invoke-virtual {v0, v4}, LY2/c;->e(Ljava/lang/Object;)V

    throw p1
.end method
