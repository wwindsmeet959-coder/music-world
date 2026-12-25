.class public final LU2/k;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:LU2/o;

.field public final synthetic f:LT2/g;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LU2/o;LT2/g;Ljava/lang/Object;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LU2/k;->e:LU2/o;

    iput-object p2, p0, LU2/k;->f:LT2/g;

    iput-object p3, p0, LU2/k;->g:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance p1, LU2/k;

    iget-object v0, p0, LU2/k;->f:LT2/g;

    iget-object v1, p0, LU2/k;->g:Ljava/lang/Object;

    iget-object v2, p0, LU2/k;->e:LU2/o;

    invoke-direct {p1, v2, v0, v1, p2}, LU2/k;-><init>(LU2/o;LT2/g;Ljava/lang/Object;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LU2/k;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LU2/k;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LU2/k;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LU2/k;->d:I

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

    iget-object p1, p0, LU2/k;->e:LU2/o;

    iget-object p1, p1, LU2/o;->h:Lw2/i;

    iput v2, p0, LU2/k;->d:I

    iget-object v1, p0, LU2/k;->f:LT2/g;

    iget-object v2, p0, LU2/k;->g:Ljava/lang/Object;

    invoke-interface {p1, v1, v2, p0}, LD2/f;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
