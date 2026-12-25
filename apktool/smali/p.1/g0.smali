.class public final Lp/g0;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:Lp/h0;


# direct methods
.method public constructor <init>(Lp/h0;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lp/g0;->e:Lp/h0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 1

    new-instance p1, Lp/g0;

    iget-object v0, p0, Lp/g0;->e:Lp/h0;

    invoke-direct {p1, v0, p2}, Lp/g0;-><init>(Lp/h0;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lp/g0;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lp/g0;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lp/g0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, Lv2/a;->d:Lv2/a;

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lp/g0;->d:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    iget-object v4, p0, Lp/g0;->e:Lp/h0;

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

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

    :cond_3
    :goto_0
    iget-object p1, v4, Lp/h0;->H:LS2/e;

    if-eqz p1, :cond_4

    iput v3, p0, Lp/g0;->d:I

    invoke-virtual {p1, p0}, LS2/e;->a(Lw2/i;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_1
    iget-object p1, v4, Lp/h0;->C:Lp/r0;

    if-eqz p1, :cond_3

    sget-object p1, Lp/r;->h:Lp/r;

    iput v2, p0, Lp/g0;->d:I

    invoke-interface {p0}, Lu2/d;->getContext()Lu2/i;

    move-result-object v1

    invoke-static {v1}, LJ/d;->I(Lu2/i;)LJ/X;

    move-result-object v1

    new-instance v5, LJ/Y;

    const/4 v6, 0x0

    invoke-direct {v5, v6, p1}, LJ/Y;-><init>(ILD2/c;)V

    invoke-interface {v1, v5, p0}, LJ/X;->c(LD2/c;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    return-object v0

    :cond_5
    :goto_2
    iget-object p1, v4, Lp/h0;->C:Lp/r0;

    if-eqz p1, :cond_3

    check-cast p1, Lp/t0;

    invoke-virtual {p1}, Lp/t0;->d()V

    goto :goto_0
.end method
