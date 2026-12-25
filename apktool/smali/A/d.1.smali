.class public final LA/d;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:LA/h;

.field public final synthetic f:LA/A;


# direct methods
.method public constructor <init>(LA/h;LA/A;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LA/d;->e:LA/h;

    iput-object p2, p0, LA/d;->f:LA/A;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance p1, LA/d;

    iget-object v0, p0, LA/d;->f:LA/A;

    iget-object v1, p0, LA/d;->e:LA/h;

    invoke-direct {p1, v1, v0, p2}, LA/d;-><init>(LA/h;LA/A;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LA/d;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LA/d;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LA/d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LA/d;->d:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-eq v1, v2, :cond_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    sget-object p1, LA/b;->f:LA/b;

    iput v3, p0, LA/d;->d:I

    invoke-interface {p0}, Lu2/d;->getContext()Lu2/i;

    move-result-object v1

    invoke-static {v1}, LJ/d;->I(Lu2/i;)LJ/X;

    move-result-object v1

    new-instance v3, LJ/Y;

    const/4 v4, 0x0

    invoke-direct {v3, v4, p1}, LJ/Y;-><init>(ILD2/c;)V

    invoke-interface {v1, v3, p0}, LJ/X;->c(LD2/c;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    iget-object p1, p0, LA/d;->e:LA/h;

    invoke-virtual {p1}, LA/h;->i()LT2/x;

    move-result-object p1

    if-eqz p1, :cond_4

    new-instance v1, LA/c;

    iget-object v3, p0, LA/d;->f:LA/A;

    const/4 v4, 0x0

    invoke-direct {v1, v4, v3}, LA/c;-><init>(ILjava/lang/Object;)V

    iput v2, p0, LA/d;->d:I

    check-cast p1, LT2/E;

    invoke-static {p1, v1, p0}, LT2/E;->k(LT2/E;LT2/g;Lu2/d;)V

    return-object v0

    :cond_4
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
