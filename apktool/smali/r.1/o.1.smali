.class public final Lr/o;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:Lr/q;

.field public final synthetic f:Lp/j0;

.field public final synthetic g:LD2/e;


# direct methods
.method public constructor <init>(Lr/q;Lp/j0;LD2/e;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lr/o;->e:Lr/q;

    iput-object p2, p0, Lr/o;->f:Lp/j0;

    iput-object p3, p0, Lr/o;->g:LD2/e;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance p1, Lr/o;

    iget-object v0, p0, Lr/o;->f:Lp/j0;

    iget-object v1, p0, Lr/o;->g:LD2/e;

    iget-object v2, p0, Lr/o;->e:Lr/q;

    invoke-direct {p1, v2, v0, v1, p2}, Lr/o;-><init>(Lr/q;Lp/j0;LD2/e;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lr/o;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lr/o;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr/o;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lr/o;->d:I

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

    iget-object p1, p0, Lr/o;->e:Lr/q;

    iget-object v5, p1, Lr/q;->c:Lp/m0;

    iget-object v7, p1, Lr/q;->b:Lr/p;

    new-instance v6, Lr/n;

    iget-object v1, p0, Lr/o;->g:LD2/e;

    const/4 v3, 0x0

    invoke-direct {v6, p1, v1, v3}, Lr/n;-><init>(Lr/q;LD2/e;Lu2/d;)V

    iput v2, p0, Lr/o;->d:I

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Lp/l0;

    const/4 v8, 0x0

    iget-object v4, p0, Lr/o;->f:Lp/j0;

    move-object v3, p1

    invoke-direct/range {v3 .. v8}, Lp/l0;-><init>(Lp/j0;Lp/m0;Lr/n;Lr/p;Lu2/d;)V

    invoke-static {p1, p0}, LQ2/y;->e(LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
