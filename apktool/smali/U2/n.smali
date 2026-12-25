.class public final LU2/n;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LU2/o;

.field public final synthetic g:LT2/g;


# direct methods
.method public constructor <init>(LU2/o;LT2/g;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LU2/n;->f:LU2/o;

    iput-object p2, p0, LU2/n;->g:LT2/g;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance v0, LU2/n;

    iget-object v1, p0, LU2/n;->f:LU2/o;

    iget-object v2, p0, LU2/n;->g:LT2/g;

    invoke-direct {v0, v1, v2, p2}, LU2/n;-><init>(LU2/o;LT2/g;Lu2/d;)V

    iput-object p1, v0, LU2/n;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LU2/n;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LU2/n;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LU2/n;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LU2/n;->d:I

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

    iget-object p1, p0, LU2/n;->e:Ljava/lang/Object;

    move-object v5, p1

    check-cast v5, LQ2/w;

    new-instance v4, LE2/w;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    iget-object v6, p0, LU2/n;->f:LU2/o;

    iget-object p1, v6, LU2/i;->g:LT2/f;

    new-instance v1, LU2/m;

    iget-object v7, p0, LU2/n;->g:LT2/g;

    const/4 v8, 0x0

    move-object v3, v1

    invoke-direct/range {v3 .. v8}, LU2/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput v2, p0, LU2/n;->d:I

    invoke-interface {p1, v1, p0}, LT2/f;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
