.class public final LC/y;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LA/G;

.field public final synthetic g:Ly/m0;


# direct methods
.method public constructor <init>(LA/G;Ly/m0;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LC/y;->f:LA/G;

    iput-object p2, p0, LC/y;->g:Ly/m0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance v0, LC/y;

    iget-object v1, p0, LC/y;->f:LA/G;

    iget-object v2, p0, LC/y;->g:Ly/m0;

    invoke-direct {v0, v1, v2, p2}, LC/y;-><init>(LA/G;Ly/m0;Lu2/d;)V

    iput-object p1, v0, LC/y;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lo0/C;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LC/y;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LC/y;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LC/y;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LC/y;->d:I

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

    iget-object p1, p0, LC/y;->e:Ljava/lang/Object;

    check-cast p1, Lo0/C;

    new-instance v1, LC/l;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object v3

    iget-object v3, v3, Lu0/D;->v:Lv0/N0;

    invoke-direct {v1, v3}, LC/l;-><init>(Lv0/N0;)V

    new-instance v3, LC/x;

    const/4 v4, 0x0

    iget-object v5, p0, LC/y;->f:LA/G;

    iget-object v6, p0, LC/y;->g:Ly/m0;

    invoke-direct {v3, v5, v1, v6, v4}, LC/x;-><init>(LA/G;LC/l;Ly/m0;Lu2/d;)V

    iput v2, p0, LC/y;->d:I

    invoke-static {p1, v3, p0}, Lf/b;->d(Lo0/C;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
