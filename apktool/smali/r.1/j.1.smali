.class public final Lr/j;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lr/k;

.field public final synthetic g:Lr/Y0;

.field public final synthetic h:Lr/d;


# direct methods
.method public constructor <init>(Lr/k;Lr/Y0;Lr/d;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lr/j;->f:Lr/k;

    iput-object p2, p0, Lr/j;->g:Lr/Y0;

    iput-object p3, p0, Lr/j;->h:Lr/d;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 4

    new-instance v0, Lr/j;

    iget-object v1, p0, Lr/j;->g:Lr/Y0;

    iget-object v2, p0, Lr/j;->h:Lr/d;

    iget-object v3, p0, Lr/j;->f:Lr/k;

    invoke-direct {v0, v3, v1, v2, p2}, Lr/j;-><init>(Lr/k;Lr/Y0;Lr/d;Lu2/d;)V

    iput-object p1, v0, Lr/j;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lr/j;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lr/j;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr/j;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lr/j;->d:I

    iget-object v8, p0, Lr/j;->f:Lr/k;

    const/4 v9, 0x1

    const/4 v10, 0x0

    const/4 v11, 0x0

    if-eqz v1, :cond_1

    if-ne v1, v9, :cond_0

    :try_start_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :catch_0
    move-exception p1

    move-object v11, p1

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lr/j;->e:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    invoke-interface {p1}, LQ2/w;->n()Lu2/i;

    move-result-object p1

    invoke-static {p1}, LQ2/y;->j(Lu2/i;)LQ2/X;

    move-result-object v6

    :try_start_1
    iput-boolean v9, v8, Lr/k;->z:Z

    iget-object p1, v8, Lr/k;->r:Lr/w0;

    sget-object v1, Lp/j0;->d:Lp/j0;

    new-instance v12, Lr/i;

    iget-object v3, p0, Lr/j;->g:Lr/Y0;

    iget-object v5, p0, Lr/j;->h:Lr/d;

    const/4 v7, 0x0

    move-object v2, v12

    move-object v4, v8

    invoke-direct/range {v2 .. v7}, Lr/i;-><init>(Lr/Y0;Lr/k;Lr/d;LQ2/X;Lu2/d;)V

    iput v9, p0, Lr/j;->d:I

    invoke-virtual {p1, v1, v12, p0}, Lr/w0;->e(Lp/j0;LD2/e;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    iget-object p1, v8, Lr/k;->u:Lo0/h;

    invoke-virtual {p1}, Lo0/h;->e()V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iput-boolean v10, v8, Lr/k;->z:Z

    iget-object p1, v8, Lr/k;->u:Lo0/h;

    invoke-virtual {p1, v11}, Lo0/h;->b(Ljava/util/concurrent/CancellationException;)V

    iput-boolean v10, v8, Lr/k;->x:Z

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :goto_1
    :try_start_2
    throw v11
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_2
    iput-boolean v10, v8, Lr/k;->z:Z

    iget-object v0, v8, Lr/k;->u:Lo0/h;

    invoke-virtual {v0, v11}, Lo0/h;->b(Ljava/util/concurrent/CancellationException;)V

    iput-boolean v10, v8, Lr/k;->x:Z

    throw p1
.end method
