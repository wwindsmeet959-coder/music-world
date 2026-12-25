.class public final LT2/p;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public d:I

.field public synthetic e:LT2/g;

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lw2/i;


# direct methods
.method public constructor <init>(LD2/e;Lu2/d;)V
    .locals 0

    check-cast p1, Lw2/i;

    iput-object p1, p0, LT2/p;->g:Lw2/i;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, LT2/g;

    check-cast p3, Lu2/d;

    new-instance v0, LT2/p;

    iget-object v1, p0, LT2/p;->g:Lw2/i;

    invoke-direct {v0, v1, p3}, LT2/p;-><init>(LD2/e;Lu2/d;)V

    iput-object p1, v0, LT2/p;->e:LT2/g;

    iput-object p2, v0, LT2/p;->f:Ljava/lang/Object;

    sget-object p1, Lq2/y;->a:Lq2/y;

    invoke-virtual {v0, p1}, LT2/p;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LT2/p;->d:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, LT2/p;->e:LT2/g;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object v1, p0, LT2/p;->e:LT2/g;

    iget-object p1, p0, LT2/p;->f:Ljava/lang/Object;

    iput-object v1, p0, LT2/p;->e:LT2/g;

    iput v3, p0, LT2/p;->d:I

    iget-object v3, p0, LT2/p;->g:Lw2/i;

    invoke-interface {v3, p1, p0}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    const/4 v3, 0x0

    iput-object v3, p0, LT2/p;->e:LT2/g;

    iput v2, p0, LT2/p;->d:I

    invoke-interface {v1, p1, p0}, LT2/g;->emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
