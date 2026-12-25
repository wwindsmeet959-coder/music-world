.class public final LG1/k;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LG1/r;


# direct methods
.method public constructor <init>(LG1/r;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LG1/k;->f:LG1/r;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, LG1/k;

    iget-object v1, p0, LG1/k;->f:LG1/r;

    invoke-direct {v0, v1, p2}, LG1/k;-><init>(LG1/r;Lu2/d;)V

    iput-object p1, v0, LG1/k;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LP1/i;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LG1/k;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LG1/k;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LG1/k;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LG1/k;->d:I

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    iget-object v0, p0, LG1/k;->e:Ljava/lang/Object;

    check-cast v0, LG1/r;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, LG1/k;->e:Ljava/lang/Object;

    check-cast p1, LP1/i;

    iget-object v1, p0, LG1/k;->f:LG1/r;

    iget-object v4, v1, LG1/r;->v:LJ/j0;

    invoke-virtual {v4}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LF1/l;

    invoke-static {p1}, LP1/i;->a(LP1/i;)LP1/h;

    move-result-object v5

    new-instance v6, LG1/n;

    invoke-direct {v6, v1}, LG1/n;-><init>(LG1/r;)V

    iput-object v6, v5, LP1/h;->d:LG1/n;

    iput-object v2, v5, LP1/h;->q:Landroidx/lifecycle/N;

    iput-object v2, v5, LP1/h;->r:LQ1/h;

    iput-object v2, v5, LP1/h;->s:LQ1/f;

    iget-object p1, p1, LP1/i;->A:LP1/d;

    iget-object v6, p1, LP1/d;->a:LQ1/h;

    if-nez v6, :cond_2

    new-instance v6, LG1/n;

    invoke-direct {v6, v1}, LG1/n;-><init>(LG1/r;)V

    iput-object v6, v5, LP1/h;->o:LQ1/h;

    iput-object v2, v5, LP1/h;->q:Landroidx/lifecycle/N;

    iput-object v2, v5, LP1/h;->r:LQ1/h;

    iput-object v2, v5, LP1/h;->s:LQ1/f;

    :cond_2
    iget-object v6, p1, LP1/d;->b:LQ1/f;

    if-nez v6, :cond_5

    iget-object v6, v1, LG1/r;->q:Ls0/j;

    sget-object v7, LG1/D;->b:LQ1/e;

    sget-object v7, Ls0/i;->b:Ls0/L;

    invoke-static {v6, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_4

    sget-object v7, Ls0/i;->c:Ls0/L;

    invoke-static {v6, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3

    goto :goto_0

    :cond_3
    sget-object v6, LQ1/f;->d:LQ1/f;

    goto :goto_1

    :cond_4
    :goto_0
    sget-object v6, LQ1/f;->e:LQ1/f;

    :goto_1
    iput-object v6, v5, LP1/h;->p:LQ1/f;

    :cond_5
    sget-object v6, LQ1/d;->d:LQ1/d;

    iget-object p1, p1, LP1/d;->d:LQ1/d;

    if-eq p1, v6, :cond_6

    sget-object p1, LQ1/d;->e:LQ1/d;

    iput-object p1, v5, LP1/h;->g:LQ1/d;

    :cond_6
    invoke-virtual {v5}, LP1/h;->a()LP1/i;

    move-result-object p1

    iput-object v1, p0, LG1/k;->e:Ljava/lang/Object;

    iput v3, p0, LG1/k;->d:I

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, LQ2/F;->a:LX2/e;

    sget-object v3, LV2/n;->a:LR2/d;

    iget-object v3, v3, LR2/d;->i:LR2/d;

    new-instance v5, LF1/h;

    invoke-direct {v5, v4, p1, v2}, LF1/h;-><init>(LF1/l;LP1/i;Lu2/d;)V

    invoke-static {v3, v5, p0}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_7

    return-object v0

    :cond_7
    move-object v0, v1

    :goto_2
    check-cast p1, LP1/j;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v1, p1, LP1/p;

    if-eqz v1, :cond_8

    new-instance v1, LG1/h;

    check-cast p1, LP1/p;

    iget-object v2, p1, LP1/p;->a:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0, v2}, LG1/r;->j(Landroid/graphics/drawable/Drawable;)Lh0/b;

    move-result-object v0

    invoke-direct {v1, v0, p1}, LG1/h;-><init>(Lh0/b;LP1/p;)V

    goto :goto_3

    :cond_8
    instance-of v1, p1, LP1/e;

    if-eqz v1, :cond_a

    new-instance v1, LG1/f;

    check-cast p1, LP1/e;

    iget-object v3, p1, LP1/e;->a:Landroid/graphics/drawable/Drawable;

    if-eqz v3, :cond_9

    invoke-virtual {v0, v3}, LG1/r;->j(Landroid/graphics/drawable/Drawable;)Lh0/b;

    move-result-object v2

    :cond_9
    invoke-direct {v1, v2, p1}, LG1/f;-><init>(Lh0/b;LP1/e;)V

    :goto_3
    return-object v1

    :cond_a
    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1
.end method
