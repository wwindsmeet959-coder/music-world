.class public final Lf3/n;
.super Lw2/h;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public e:I

.field public synthetic f:Lq2/b;

.field public final synthetic g:Lf3/p;


# direct methods
.method public constructor <init>(Lf3/p;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lf3/n;->g:Lf3/p;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p2}, Lw2/h;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lq2/b;

    check-cast p2, Lq2/y;

    check-cast p3, Lu2/d;

    new-instance p2, Lf3/n;

    iget-object v0, p0, Lf3/n;->g:Lf3/p;

    invoke-direct {p2, v0, p3}, Lf3/n;-><init>(Lf3/p;Lu2/d;)V

    iput-object p1, p2, Lf3/n;->f:Lq2/b;

    sget-object p1, Lq2/y;->a:Lq2/y;

    invoke-virtual {p2, p1}, Lf3/n;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lf3/n;->e:I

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

    iget-object p1, p0, Lf3/n;->f:Lq2/b;

    iget-object v1, p0, Lf3/n;->g:Lf3/p;

    iget-object v3, v1, Lf3/p;->d:Ljava/lang/Object;

    check-cast v3, Lf3/t;

    invoke-virtual {v3}, Lf3/t;->r()B

    move-result v3

    if-ne v3, v2, :cond_2

    invoke-virtual {v1, v2}, Lf3/p;->e(Z)Lkotlinx/serialization/json/d;

    move-result-object p1

    goto :goto_1

    :cond_2
    const/4 v4, 0x0

    if-nez v3, :cond_3

    invoke-virtual {v1, v4}, Lf3/p;->e(Z)Lkotlinx/serialization/json/d;

    move-result-object p1

    goto :goto_1

    :cond_3
    const/4 v5, 0x6

    if-ne v3, v5, :cond_5

    iput v2, p0, Lf3/n;->e:I

    invoke-static {v1, p1, p0}, Lf3/p;->a(Lf3/p;Lq2/b;Lw2/a;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_0
    check-cast p1, Lkotlinx/serialization/json/b;

    goto :goto_1

    :cond_5
    const/16 p1, 0x8

    if-ne v3, p1, :cond_6

    invoke-virtual {v1}, Lf3/p;->d()Lkotlinx/serialization/json/a;

    move-result-object p1

    :goto_1
    return-object p1

    :cond_6
    iget-object p1, v1, Lf3/p;->d:Ljava/lang/Object;

    check-cast p1, Lf3/t;

    const-string v0, "Can\'t begin reading element, unexpected token"

    const/4 v1, 0x0

    invoke-static {p1, v0, v4, v1, v5}, Lf3/t;->n(Lf3/t;Ljava/lang/String;ILjava/lang/String;I)V

    throw v1
.end method
