.class public final LG1/m;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:LG1/r;


# direct methods
.method public constructor <init>(LG1/r;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LG1/m;->e:LG1/r;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 1

    new-instance p1, LG1/m;

    iget-object v0, p0, LG1/m;->e:LG1/r;

    invoke-direct {p1, v0, p2}, LG1/m;-><init>(LG1/r;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LG1/m;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LG1/m;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LG1/m;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LG1/m;->d:I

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

    new-instance p1, LG1/j;

    iget-object v1, p0, LG1/m;->e:LG1/r;

    const/4 v3, 0x0

    invoke-direct {p1, v3, v1}, LG1/j;-><init>(ILjava/lang/Object;)V

    invoke-static {p1}, LJ/d;->W(LD2/a;)LA/G;

    move-result-object v6

    new-instance p1, LG1/k;

    const/4 v3, 0x0

    invoke-direct {p1, v1, v3}, LG1/k;-><init>(LG1/r;Lu2/d;)V

    sget v4, LT2/q;->a:I

    new-instance v5, LT2/p;

    invoke-direct {v5, p1, v3}, LT2/p;-><init>(LD2/e;Lu2/d;)V

    new-instance p1, LU2/o;

    sget-object v7, Lu2/j;->d:Lu2/j;

    sget-object v9, LS2/a;->d:LS2/a;

    const/4 v8, -0x2

    move-object v4, p1

    invoke-direct/range {v4 .. v9}, LU2/o;-><init>(LD2/f;LT2/f;Lu2/i;ILS2/a;)V

    new-instance v3, LG1/l;

    invoke-direct {v3, v1}, LG1/l;-><init>(LG1/r;)V

    iput v2, p0, LG1/m;->d:I

    invoke-virtual {p1, v3, p0}, LU2/i;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
