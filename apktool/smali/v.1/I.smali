.class public final Lv/I;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:Lv/J;

.field public final synthetic f:I


# direct methods
.method public constructor <init>(Lv/J;ILu2/d;)V
    .locals 0

    iput-object p1, p0, Lv/I;->e:Lv/J;

    iput p2, p0, Lv/I;->f:I

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance p1, Lv/I;

    iget-object v0, p0, Lv/I;->e:Lv/J;

    iget v1, p0, Lv/I;->f:I

    invoke-direct {p1, v0, v1, p2}, Lv/I;-><init>(Lv/J;ILu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lv/I;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lv/I;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lv/I;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lv/I;->d:I

    sget-object v2, Lq2/y;->a:Lq2/y;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lv/I;->e:Lv/J;

    iget-object p1, p1, Lv/J;->r:Lu/d;

    iput v3, p0, Lv/I;->d:I

    iget-object p1, p1, Lu/d;->a:Lu/w;

    sget-object v1, Lu/w;->x:LA/A;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lu/t;

    const/4 v3, 0x0

    const/4 v4, 0x0

    iget v5, p0, Lv/I;->f:I

    invoke-direct {v1, p1, v5, v4, v3}, Lu/t;-><init>(Lu/w;IILu2/d;)V

    sget-object v3, Lp/j0;->d:Lp/j0;

    invoke-virtual {p1, v3, v1, p0}, Lu/w;->b(Lp/j0;LD2/e;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    goto :goto_0

    :cond_2
    move-object p1, v2

    :goto_0
    if-ne p1, v0, :cond_3

    goto :goto_1

    :cond_3
    move-object p1, v2

    :goto_1
    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_2
    return-object v2
.end method
