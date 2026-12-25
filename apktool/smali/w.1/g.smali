.class public final Lw/g;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:Lw/i;

.field public final synthetic f:Lh3/e;


# direct methods
.method public constructor <init>(Lw/i;Lh3/e;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lw/g;->e:Lw/i;

    iput-object p2, p0, Lw/g;->f:Lh3/e;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance p1, Lw/g;

    iget-object v0, p0, Lw/g;->f:Lh3/e;

    iget-object v1, p0, Lw/g;->e:Lw/i;

    invoke-direct {p1, v1, v0, p2}, Lw/g;-><init>(Lw/i;Lh3/e;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lw/g;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lw/g;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lw/g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lw/g;->d:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lw/g;->e:Lw/i;

    iget-boolean v1, p1, LV/p;->p:Z

    if-eqz v1, :cond_4

    iget-object v1, p1, LV/p;->d:LV/p;

    iget-boolean v1, v1, LV/p;->p:Z

    if-nez v1, :cond_2

    const/4 v1, 0x0

    goto :goto_0

    :cond_2
    sget-object v1, Lw/i;->s:Lu1/c;

    invoke-static {p1, v1}, Lu0/f;->j(Lu0/m;Ljava/lang/Object;)Lu0/p0;

    move-result-object v1

    check-cast v1, Lw/a;

    if-nez v1, :cond_3

    new-instance v1, Lw/j;

    invoke-direct {v1, p1}, Lw/j;-><init>(Lu0/m;)V

    :cond_3
    :goto_0
    if-eqz v1, :cond_4

    invoke-static {p1}, Lu0/f;->u(Lu0/m;)Lu0/Z;

    move-result-object p1

    iput v2, p0, Lw/g;->d:I

    iget-object v2, p0, Lw/g;->f:Lh3/e;

    invoke-interface {v1, p1, v2, p0}, Lw/a;->p0(Lu0/Z;LD2/a;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
