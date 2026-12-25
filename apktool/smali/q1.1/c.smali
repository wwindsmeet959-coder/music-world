.class public final Lq1/c;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Landroidx/lifecycle/N;

.field public final synthetic g:Landroidx/lifecycle/o;

.field public final synthetic h:Lu2/i;

.field public final synthetic i:LT2/A;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/N;Landroidx/lifecycle/o;Lu2/i;LT2/A;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lq1/c;->f:Landroidx/lifecycle/N;

    iput-object p2, p0, Lq1/c;->g:Landroidx/lifecycle/o;

    iput-object p3, p0, Lq1/c;->h:Lu2/i;

    iput-object p4, p0, Lq1/c;->i:LT2/A;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 7

    new-instance v6, Lq1/c;

    iget-object v1, p0, Lq1/c;->f:Landroidx/lifecycle/N;

    iget-object v2, p0, Lq1/c;->g:Landroidx/lifecycle/o;

    iget-object v3, p0, Lq1/c;->h:Lu2/i;

    iget-object v4, p0, Lq1/c;->i:LT2/A;

    move-object v0, v6

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lq1/c;-><init>(Landroidx/lifecycle/N;Landroidx/lifecycle/o;Lu2/i;LT2/A;Lu2/d;)V

    iput-object p1, v6, Lq1/c;->e:Ljava/lang/Object;

    return-object v6
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LJ/o0;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lq1/c;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lq1/c;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lq1/c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lq1/c;->d:I

    sget-object v2, Lq2/y;->a:Lq2/y;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lq1/c;->e:Ljava/lang/Object;

    check-cast p1, LJ/o0;

    new-instance v1, Lq1/b;

    iget-object v4, p0, Lq1/c;->h:Lu2/i;

    iget-object v5, p0, Lq1/c;->i:LT2/A;

    const/4 v6, 0x0

    invoke-direct {v1, v4, v5, p1, v6}, Lq1/b;-><init>(Lu2/i;LT2/A;LJ/o0;Lu2/d;)V

    iput v3, p0, Lq1/c;->d:I

    sget-object p1, Landroidx/lifecycle/o;->e:Landroidx/lifecycle/o;

    iget-object v3, p0, Lq1/c;->g:Landroidx/lifecycle/o;

    if-eq v3, p1, :cond_5

    iget-object p1, p0, Lq1/c;->f:Landroidx/lifecycle/N;

    invoke-virtual {p1}, Landroidx/lifecycle/N;->f()Landroidx/lifecycle/o;

    move-result-object v4

    sget-object v5, Landroidx/lifecycle/o;->d:Landroidx/lifecycle/o;

    if-ne v4, v5, :cond_3

    :cond_2
    move-object p1, v2

    goto :goto_0

    :cond_3
    new-instance v4, Landroidx/lifecycle/F;

    invoke-direct {v4, p1, v3, v1, v6}, Landroidx/lifecycle/F;-><init>(Landroidx/lifecycle/N;Landroidx/lifecycle/o;Lq1/b;Lu2/d;)V

    invoke-static {v4, p0}, LQ2/y;->e(LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    :goto_0
    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_1
    return-object v2

    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
