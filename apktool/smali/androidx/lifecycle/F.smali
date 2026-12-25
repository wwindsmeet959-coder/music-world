.class public final Landroidx/lifecycle/F;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Landroidx/lifecycle/N;

.field public final synthetic g:Landroidx/lifecycle/o;

.field public final synthetic h:Lq1/b;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/N;Landroidx/lifecycle/o;Lq1/b;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Landroidx/lifecycle/F;->f:Landroidx/lifecycle/N;

    iput-object p2, p0, Landroidx/lifecycle/F;->g:Landroidx/lifecycle/o;

    iput-object p3, p0, Landroidx/lifecycle/F;->h:Lq1/b;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 4

    new-instance v0, Landroidx/lifecycle/F;

    iget-object v1, p0, Landroidx/lifecycle/F;->h:Lq1/b;

    iget-object v2, p0, Landroidx/lifecycle/F;->f:Landroidx/lifecycle/N;

    iget-object v3, p0, Landroidx/lifecycle/F;->g:Landroidx/lifecycle/o;

    invoke-direct {v0, v2, v3, v1, p2}, Landroidx/lifecycle/F;-><init>(Landroidx/lifecycle/N;Landroidx/lifecycle/o;Lq1/b;Lu2/d;)V

    iput-object p1, v0, Landroidx/lifecycle/F;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Landroidx/lifecycle/F;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Landroidx/lifecycle/F;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Landroidx/lifecycle/F;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Landroidx/lifecycle/F;->d:I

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

    iget-object p1, p0, Landroidx/lifecycle/F;->e:Ljava/lang/Object;

    move-object v6, p1

    check-cast v6, LQ2/w;

    sget-object p1, LQ2/F;->a:LX2/e;

    sget-object p1, LV2/n;->a:LR2/d;

    iget-object p1, p1, LR2/d;->i:LR2/d;

    new-instance v1, Landroidx/lifecycle/E;

    iget-object v7, p0, Landroidx/lifecycle/F;->h:Lq1/b;

    iget-object v4, p0, Landroidx/lifecycle/F;->f:Landroidx/lifecycle/N;

    iget-object v5, p0, Landroidx/lifecycle/F;->g:Landroidx/lifecycle/o;

    const/4 v8, 0x0

    move-object v3, v1

    invoke-direct/range {v3 .. v8}, Landroidx/lifecycle/E;-><init>(Landroidx/lifecycle/N;Landroidx/lifecycle/o;LQ2/w;Lq1/b;Lu2/d;)V

    iput v2, p0, Landroidx/lifecycle/F;->d:I

    invoke-static {p1, v1, p0}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
