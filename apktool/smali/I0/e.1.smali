.class public final LI0/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ/X0;


# instance fields
.field public final d:Ljava/util/List;

.field public final e:LI0/J;

.field public final f:LD2/c;

.field public final g:LJ/j0;

.field public h:Z


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/lang/Object;LI0/J;LI0/h;LD2/c;LI0/b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI0/e;->d:Ljava/util/List;

    iput-object p3, p0, LI0/e;->e:LI0/J;

    iput-object p5, p0, LI0/e;->f:LD2/c;

    sget-object p1, LJ/W;->i:LJ/W;

    invoke-static {p2, p1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, LI0/e;->g:LJ/j0;

    const/4 p1, 0x1

    iput-boolean p1, p0, LI0/e;->h:Z

    return-void
.end method


# virtual methods
.method public final a(Lw2/c;)Ljava/lang/Object;
    .locals 11

    instance-of v0, p1, LI0/d;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LI0/d;

    iget v1, v0, LI0/d;->k:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LI0/d;->k:I

    goto :goto_0

    :cond_0
    new-instance v0, LI0/d;

    invoke-direct {v0, p0, p1}, LI0/d;-><init>(LI0/e;Lw2/c;)V

    :goto_0
    iget-object p1, v0, LI0/d;->i:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, LI0/d;->k:I

    sget-object v3, Lq2/y;->a:Lq2/y;

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v2, :cond_5

    const/4 v6, 0x2

    if-eq v2, v4, :cond_2

    if-ne v2, v6, :cond_1

    iget v1, v0, LI0/d;->h:I

    iget v2, v0, LI0/d;->g:I

    iget-object v6, v0, LI0/d;->e:Ljava/util/List;

    iget-object v7, v0, LI0/d;->d:LI0/e;

    :try_start_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_3

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget v2, v0, LI0/d;->h:I

    iget v7, v0, LI0/d;->g:I

    iget-object v8, v0, LI0/d;->f:LI0/a;

    iget-object v9, v0, LI0/d;->e:Ljava/util/List;

    iget-object v10, v0, LI0/d;->d:LI0/e;

    :try_start_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    if-eqz p1, :cond_3

    iget-object v1, v10, LI0/e;->e:LI0/J;

    iget v2, v1, LI0/J;->d:I

    iget-object v4, v1, LI0/J;->b:LI0/y;

    iget v1, v1, LI0/J;->c:I

    invoke-static {v2, p1, v8, v4, v1}, Landroid/support/v4/media/session/b;->Y(ILjava/lang/Object;LI0/a;LI0/y;I)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    iget-object v1, v10, LI0/e;->g:LJ/j0;

    :try_start_2
    invoke-virtual {v1, p1}, LJ/j0;->setValue(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    invoke-interface {v0}, Lu2/d;->getContext()Lu2/i;

    move-result-object p1

    invoke-static {p1}, LQ2/y;->o(Lu2/i;)Z

    move-result p1

    iput-boolean v5, v10, LI0/e;->h:Z

    new-instance v0, LI0/L;

    invoke-virtual {v1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-direct {v0, v1, p1}, LI0/L;-><init>(Ljava/lang/Object;Z)V

    iget-object p1, v10, LI0/e;->f:LD2/c;

    invoke-interface {p1, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v3

    :goto_1
    move-object v7, v10

    goto :goto_4

    :catchall_1
    move-exception p1

    goto :goto_1

    :cond_3
    :try_start_3
    iput-object v10, v0, LI0/d;->d:LI0/e;

    iput-object v9, v0, LI0/d;->e:Ljava/util/List;

    const/4 p1, 0x0

    iput-object p1, v0, LI0/d;->f:LI0/a;

    iput v7, v0, LI0/d;->g:I

    iput v2, v0, LI0/d;->h:I

    iput v6, v0, LI0/d;->k:I

    invoke-static {v0}, LQ2/y;->z(LI0/d;)Ljava/lang/Object;

    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    if-ne p1, v1, :cond_4

    return-object v1

    :cond_4
    move v1, v2

    move v2, v7

    move-object v6, v9

    move-object v7, v10

    goto :goto_3

    :cond_5
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    :try_start_4
    iget-object p1, p0, LI0/e;->d:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    move-object v7, p0

    move-object v6, p1

    move v2, v5

    :goto_2
    if-ge v2, v1, :cond_6

    :try_start_5
    invoke-interface {v6, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LI0/a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :goto_3
    add-int/2addr v2, v4

    goto :goto_2

    :cond_6
    invoke-interface {v0}, Lu2/d;->getContext()Lu2/i;

    move-result-object p1

    invoke-static {p1}, LQ2/y;->o(Lu2/i;)Z

    move-result p1

    iput-boolean v5, v7, LI0/e;->h:Z

    new-instance v0, LI0/L;

    iget-object v1, v7, LI0/e;->g:LJ/j0;

    invoke-virtual {v1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-direct {v0, v1, p1}, LI0/L;-><init>(Ljava/lang/Object;Z)V

    iget-object p1, v7, LI0/e;->f:LD2/c;

    invoke-interface {p1, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v3

    :catchall_2
    move-exception p1

    move-object v7, p0

    :goto_4
    invoke-interface {v0}, Lu2/d;->getContext()Lu2/i;

    move-result-object v0

    invoke-static {v0}, LQ2/y;->o(Lu2/i;)Z

    move-result v0

    iput-boolean v5, v7, LI0/e;->h:Z

    new-instance v1, LI0/L;

    iget-object v2, v7, LI0/e;->g:LJ/j0;

    invoke-virtual {v2}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v2

    invoke-direct {v1, v2, v0}, LI0/L;-><init>(Ljava/lang/Object;Z)V

    iget-object v0, v7, LI0/e;->f:LD2/c;

    invoke-interface {v0, v1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    throw p1
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LI0/e;->g:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
