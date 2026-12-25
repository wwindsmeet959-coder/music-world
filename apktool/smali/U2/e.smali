.class public final LU2/e;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LT2/g;

.field public final synthetic g:LU2/g;


# direct methods
.method public constructor <init>(LT2/g;LU2/g;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LU2/e;->f:LT2/g;

    iput-object p2, p0, LU2/e;->g:LU2/g;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance v0, LU2/e;

    iget-object v1, p0, LU2/e;->f:LT2/g;

    iget-object v2, p0, LU2/e;->g:LU2/g;

    invoke-direct {v0, v1, v2, p2}, LU2/e;-><init>(LT2/g;LU2/g;Lu2/d;)V

    iput-object p1, v0, LU2/e;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LU2/e;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LU2/e;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LU2/e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LU2/e;->d:I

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

    iget-object p1, p0, LU2/e;->e:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    iget-object v1, p0, LU2/e;->g:LU2/g;

    iget v4, v1, LU2/g;->e:I

    const/4 v5, -0x3

    if-ne v4, v5, :cond_2

    const/4 v4, -0x2

    :cond_2
    sget-object v5, LQ2/x;->f:LQ2/x;

    new-instance v6, LU2/f;

    const/4 v7, 0x0

    invoke-direct {v6, v1, v7}, LU2/f;-><init>(LU2/g;Lu2/d;)V

    const/4 v7, 0x4

    iget-object v8, v1, LU2/g;->f:LS2/a;

    invoke-static {v4, v7, v8}, LS2/l;->a(IILS2/a;)LS2/e;

    move-result-object v4

    iget-object v1, v1, LU2/g;->d:Lu2/i;

    invoke-static {p1, v1}, LQ2/y;->r(LQ2/w;Lu2/i;)Lu2/i;

    move-result-object p1

    new-instance v1, LS2/q;

    invoke-direct {v1, p1, v4}, LS2/q;-><init>(Lu2/i;LS2/e;)V

    invoke-virtual {v1, v5, v1, v6}, LQ2/a;->e0(LQ2/x;LQ2/a;LD2/e;)V

    iput v3, p0, LU2/e;->d:I

    iget-object p1, p0, LU2/e;->f:LT2/g;

    invoke-static {p1, v1, v3, p0}, LT2/F;->h(LT2/g;LS2/i;ZLw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    goto :goto_0

    :cond_3
    move-object p1, v2

    :goto_0
    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_1
    return-object v2
.end method
