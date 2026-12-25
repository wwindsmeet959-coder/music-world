.class public final LS0/f;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LS0/t;


# direct methods
.method public constructor <init>(LS0/t;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LS0/f;->f:LS0/t;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, LS0/f;

    iget-object v1, p0, LS0/f;->f:LS0/t;

    invoke-direct {v0, v1, p2}, LS0/f;-><init>(LS0/t;Lu2/d;)V

    iput-object p1, v0, LS0/f;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LS0/f;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LS0/f;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LS0/f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LS0/f;->d:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v1, p0, LS0/f;->e:Ljava/lang/Object;

    check-cast v1, LQ2/w;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, LS0/f;->e:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    move-object v1, p1

    :cond_2
    :goto_0
    invoke-static {v1}, LQ2/y;->n(LQ2/w;)Z

    move-result p1

    if-eqz p1, :cond_6

    sget-object p1, LS0/e;->f:LS0/e;

    iput-object v1, p0, LS0/f;->e:Ljava/lang/Object;

    iput v2, p0, LS0/f;->d:I

    invoke-interface {p0}, Lu2/d;->getContext()Lu2/i;

    move-result-object v3

    sget-object v4, Lv0/p0;->d:Lv0/p0;

    invoke-interface {v3, v4}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v3

    if-nez v3, :cond_5

    invoke-interface {p0}, Lu2/d;->getContext()Lu2/i;

    move-result-object v3

    invoke-static {v3}, LJ/d;->I(Lu2/i;)LJ/X;

    move-result-object v3

    invoke-interface {v3, p1, p0}, LJ/X;->c(LD2/c;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_1
    iget-object p1, p0, LS0/f;->f:LS0/t;

    iget-object v3, p1, LS0/t;->D:[I

    const/4 v4, 0x0

    aget v5, v3, v4

    aget v6, v3, v2

    iget-object v7, p1, LS0/t;->o:Landroid/view/View;

    invoke-virtual {v7, v3}, Landroid/view/View;->getLocationOnScreen([I)V

    aget v4, v3, v4

    if-ne v5, v4, :cond_4

    aget v3, v3, v2

    if-eq v6, v3, :cond_2

    :cond_4
    invoke-virtual {p1}, LS0/t;->j()V

    goto :goto_0

    :cond_5
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_6
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
