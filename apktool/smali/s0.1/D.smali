.class public final Ls0/D;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ/j;


# instance fields
.field public final d:Lu0/D;

.field public e:LJ/r;

.field public f:Ls0/c0;

.field public g:I

.field public h:I

.field public final i:Ljava/util/HashMap;

.field public final j:Ljava/util/HashMap;

.field public final k:Ls0/x;

.field public final l:Ls0/v;

.field public final m:Ljava/util/HashMap;

.field public final n:Ls0/b0;

.field public final o:Ljava/util/LinkedHashMap;

.field public final p:LL/d;

.field public q:I

.field public r:I

.field public final s:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lu0/D;Ls0/c0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ls0/D;->d:Lu0/D;

    iput-object p2, p0, Ls0/D;->f:Ls0/c0;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Ls0/D;->i:Ljava/util/HashMap;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Ls0/D;->j:Ljava/util/HashMap;

    new-instance p1, Ls0/x;

    invoke-direct {p1, p0}, Ls0/x;-><init>(Ls0/D;)V

    iput-object p1, p0, Ls0/D;->k:Ls0/x;

    new-instance p1, Ls0/v;

    invoke-direct {p1, p0}, Ls0/v;-><init>(Ls0/D;)V

    iput-object p1, p0, Ls0/D;->l:Ls0/v;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Ls0/D;->m:Ljava/util/HashMap;

    new-instance p1, Ls0/b0;

    invoke-direct {p1}, Ls0/b0;-><init>()V

    iput-object p1, p0, Ls0/D;->n:Ls0/b0;

    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, Ls0/D;->o:Ljava/util/LinkedHashMap;

    new-instance p1, LL/d;

    const/16 p2, 0x10

    new-array p2, p2, [Ljava/lang/Object;

    invoke-direct {p1, p2}, LL/d;-><init>([Ljava/lang/Object;)V

    iput-object p1, p0, Ls0/D;->p:LL/d;

    const-string p1, "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve \'match parent\' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement."

    iput-object p1, p0, Ls0/D;->s:Ljava/lang/String;

    return-void
.end method

.method public static i(LJ/u;Lu0/D;ZLJ/r;LR/a;)LJ/u;
    .locals 1

    if-eqz p0, :cond_0

    iget-boolean v0, p0, LJ/u;->u:Z

    if-eqz v0, :cond_1

    :cond_0
    sget-object p0, Lv0/l1;->a:Landroid/view/ViewGroup$LayoutParams;

    new-instance p0, LI0/h;

    invoke-direct {p0, p1}, LI0/h;-><init>(Lu0/D;)V

    new-instance p1, LJ/u;

    invoke-direct {p1, p3, p0}, LJ/u;-><init>(LJ/r;LI0/h;)V

    move-object p0, p1

    :cond_1
    if-nez p2, :cond_2

    invoke-virtual {p0, p4}, LJ/u;->j(LR/a;)V

    goto :goto_0

    :cond_2
    iget-object p1, p0, LJ/u;->t:LJ/p;

    const/16 p2, 0x64

    iput p2, p1, LJ/p;->y:I

    const/4 p3, 0x1

    iput-boolean p3, p1, LJ/p;->x:Z

    invoke-virtual {p0, p4}, LJ/u;->j(LR/a;)V

    iget-boolean p3, p1, LJ/p;->E:Z

    if-nez p3, :cond_3

    iget p3, p1, LJ/p;->y:I

    if-ne p3, p2, :cond_3

    const/4 p2, -0x1

    iput p2, p1, LJ/p;->y:I

    const/4 p2, 0x0

    iput-boolean p2, p1, LJ/p;->x:Z

    :goto_0
    return-object p0

    :cond_3
    const-string p0, "Cannot disable reuse from root if it was caused by other groups"

    invoke-static {p0}, LJ/d;->X(Ljava/lang/String;)V

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public final a()V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Ls0/D;->f(Z)V

    return-void
.end method

.method public final b()V
    .locals 4

    const/4 v0, 0x1

    iget-object v1, p0, Ls0/D;->d:Lu0/D;

    iput-boolean v0, v1, Lu0/D;->n:Z

    iget-object v0, p0, Ls0/D;->i:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ls0/u;

    iget-object v3, v3, Ls0/u;->c:LJ/u;

    if-eqz v3, :cond_0

    invoke-virtual {v3}, LJ/u;->l()V

    goto :goto_0

    :cond_1
    invoke-virtual {v1}, Lu0/D;->L()V

    const/4 v2, 0x0

    iput-boolean v2, v1, Lu0/D;->n:Z

    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    iget-object v0, p0, Ls0/D;->j:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    iput v2, p0, Ls0/D;->r:I

    iput v2, p0, Ls0/D;->q:I

    iget-object v0, p0, Ls0/D;->m:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    invoke-virtual {p0}, Ls0/D;->e()V

    return-void
.end method

.method public final c()V
    .locals 1

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Ls0/D;->f(Z)V

    return-void
.end method

.method public final d(I)V
    .locals 12

    const/4 v0, 0x0

    iput v0, p0, Ls0/D;->q:I

    iget-object v1, p0, Ls0/D;->d:Lu0/D;

    invoke-virtual {v1}, Lu0/D;->p()Ljava/util/List;

    move-result-object v1

    check-cast v1, LL/a;

    iget-object v1, v1, LL/a;->d:LL/d;

    iget v1, v1, LL/d;->f:I

    iget v2, p0, Ls0/D;->r:I

    sub-int/2addr v1, v2

    const/4 v2, 0x1

    sub-int/2addr v1, v2

    if-gt p1, v1, :cond_7

    iget-object v3, p0, Ls0/D;->n:Ls0/b0;

    invoke-virtual {v3}, Ls0/b0;->clear()V

    if-gt p1, v1, :cond_0

    move v3, p1

    :goto_0
    iget-object v4, p0, Ls0/D;->d:Lu0/D;

    invoke-virtual {v4}, Lu0/D;->p()Ljava/util/List;

    move-result-object v4

    check-cast v4, LL/a;

    invoke-virtual {v4, v3}, LL/a;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lu0/D;

    iget-object v5, p0, Ls0/D;->i:Ljava/util/HashMap;

    invoke-virtual {v5, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4}, LE2/l;->b(Ljava/lang/Object;)V

    check-cast v4, Ls0/u;

    iget-object v4, v4, Ls0/u;->a:Ljava/lang/Object;

    iget-object v5, p0, Ls0/D;->n:Ls0/b0;

    iget-object v5, v5, Ls0/b0;->d:Ljava/util/Set;

    invoke-interface {v5, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    if-eq v3, v1, :cond_0

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    iget-object v3, p0, Ls0/D;->f:Ls0/c0;

    iget-object v4, p0, Ls0/D;->n:Ls0/b0;

    invoke-interface {v3, v4}, Ls0/c0;->l(Ls0/b0;)V

    invoke-static {}, LT/u;->c()LT/i;

    move-result-object v3

    if-eqz v3, :cond_1

    invoke-virtual {v3}, LT/i;->f()LD2/c;

    move-result-object v4

    goto :goto_1

    :cond_1
    const/4 v4, 0x0

    :goto_1
    invoke-static {v3}, LT/u;->d(LT/i;)LT/i;

    move-result-object v5

    move v6, v0

    :goto_2
    if-lt v1, p1, :cond_6

    :try_start_0
    iget-object v7, p0, Ls0/D;->d:Lu0/D;

    invoke-virtual {v7}, Lu0/D;->p()Ljava/util/List;

    move-result-object v7

    check-cast v7, LL/a;

    invoke-virtual {v7, v1}, LL/a;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lu0/D;

    iget-object v8, p0, Ls0/D;->i:Ljava/util/HashMap;

    invoke-virtual {v8, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    invoke-static {v8}, LE2/l;->b(Ljava/lang/Object;)V

    check-cast v8, Ls0/u;

    iget-object v9, v8, Ls0/u;->a:Ljava/lang/Object;

    iget-object v10, p0, Ls0/D;->n:Ls0/b0;

    iget-object v10, v10, Ls0/b0;->d:Ljava/util/Set;

    invoke-interface {v10, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_3

    iget v10, p0, Ls0/D;->q:I

    add-int/2addr v10, v2

    iput v10, p0, Ls0/D;->q:I

    iget-object v10, v8, Ls0/u;->f:LJ/j0;

    invoke-virtual {v10}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Boolean;

    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    if-eqz v10, :cond_5

    iget-object v6, v7, Lu0/D;->z:Lu0/K;

    iget-object v7, v6, Lu0/K;->r:Lu0/J;

    const/4 v10, 0x3

    iput v10, v7, Lu0/J;->n:I

    iget-object v6, v6, Lu0/K;->s:Lu0/I;

    if-eqz v6, :cond_2

    iput v10, v6, Lu0/I;->l:I

    :cond_2
    iget-object v6, v8, Ls0/u;->f:LJ/j0;

    sget-object v7, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v6, v7}, LJ/j0;->setValue(Ljava/lang/Object;)V

    move v6, v2

    goto :goto_3

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_3
    iget-object v10, p0, Ls0/D;->d:Lu0/D;

    iput-boolean v2, v10, Lu0/D;->n:Z

    iget-object v11, p0, Ls0/D;->i:Ljava/util/HashMap;

    invoke-virtual {v11, v7}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v7, v8, Ls0/u;->c:LJ/u;

    if-eqz v7, :cond_4

    invoke-virtual {v7}, LJ/u;->l()V

    :cond_4
    iget-object v7, p0, Ls0/D;->d:Lu0/D;

    invoke-virtual {v7, v1, v2}, Lu0/D;->M(II)V

    iput-boolean v0, v10, Lu0/D;->n:Z

    :cond_5
    :goto_3
    iget-object v7, p0, Ls0/D;->j:Ljava/util/HashMap;

    invoke-virtual {v7, v9}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    add-int/lit8 v1, v1, -0x1

    goto :goto_2

    :goto_4
    invoke-static {v3, v5, v4}, LT/u;->f(LT/i;LT/i;LD2/c;)V

    throw p1

    :cond_6
    invoke-static {v3, v5, v4}, LT/u;->f(LT/i;LT/i;LD2/c;)V

    goto :goto_5

    :cond_7
    move v6, v0

    :goto_5
    if-eqz v6, :cond_9

    sget-object p1, LT/p;->b:Ljava/lang/Object;

    monitor-enter p1

    :try_start_1
    sget-object v1, LT/p;->i:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LT/c;

    iget-object v1, v1, LT/d;->h:Ll/D;

    if-eqz v1, :cond_8

    invoke-virtual {v1}, Ll/D;->h()Z

    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne v1, v2, :cond_8

    move v0, v2

    goto :goto_6

    :catchall_1
    move-exception v0

    goto :goto_7

    :cond_8
    :goto_6
    monitor-exit p1

    if-eqz v0, :cond_9

    invoke-static {}, LT/p;->a()V

    goto :goto_8

    :goto_7
    monitor-exit p1

    throw v0

    :cond_9
    :goto_8
    invoke-virtual {p0}, Ls0/D;->e()V

    return-void
.end method

.method public final e()V
    .locals 4

    iget-object v0, p0, Ls0/D;->d:Lu0/D;

    invoke-virtual {v0}, Lu0/D;->p()Ljava/util/List;

    move-result-object v0

    check-cast v0, LL/a;

    iget-object v0, v0, LL/a;->d:LL/d;

    iget v0, v0, LL/d;->f:I

    iget-object v1, p0, Ls0/D;->i:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->size()I

    move-result v2

    if-ne v2, v0, :cond_2

    iget v1, p0, Ls0/D;->q:I

    sub-int v1, v0, v1

    iget v2, p0, Ls0/D;->r:I

    sub-int/2addr v1, v2

    if-ltz v1, :cond_1

    iget-object v0, p0, Ls0/D;->m:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->size()I

    move-result v1

    iget v2, p0, Ls0/D;->r:I

    if-ne v1, v2, :cond_0

    return-void

    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Incorrect state. Precomposed children "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v2, p0, Ls0/D;->r:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ". Map size "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/util/HashMap;->size()I

    move-result v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    const-string v1, "Incorrect state. Total children "

    const-string v2, ". Reusable children "

    invoke-static {v1, v2, v0}, LB/j;->p(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v1, p0, Ls0/D;->q:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ". Precomposed children "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Ls0/D;->r:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Inconsistency between the count of nodes tracked by the state ("

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/util/HashMap;->size()I

    move-result v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ") and the children count on the SubcomposeLayout ("

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "). Are you trying to use the state of the disposed SubcomposeLayout?"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public final f(Z)V
    .locals 10

    const/4 v0, 0x0

    iput v0, p0, Ls0/D;->r:I

    iget-object v1, p0, Ls0/D;->m:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->clear()V

    iget-object v1, p0, Ls0/D;->d:Lu0/D;

    invoke-virtual {v1}, Lu0/D;->p()Ljava/util/List;

    move-result-object v2

    check-cast v2, LL/a;

    iget-object v2, v2, LL/a;->d:LL/d;

    iget v2, v2, LL/d;->f:I

    iget v3, p0, Ls0/D;->q:I

    if-eq v3, v2, :cond_6

    iput v2, p0, Ls0/D;->q:I

    invoke-static {}, LT/u;->c()LT/i;

    move-result-object v3

    if-eqz v3, :cond_0

    invoke-virtual {v3}, LT/i;->f()LD2/c;

    move-result-object v4

    goto :goto_0

    :cond_0
    const/4 v4, 0x0

    :goto_0
    invoke-static {v3}, LT/u;->d(LT/i;)LT/i;

    move-result-object v5

    :goto_1
    if-ge v0, v2, :cond_5

    :try_start_0
    invoke-virtual {v1}, Lu0/D;->p()Ljava/util/List;

    move-result-object v6

    check-cast v6, LL/a;

    invoke-virtual {v6, v0}, LL/a;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lu0/D;

    iget-object v7, p0, Ls0/D;->i:Ljava/util/HashMap;

    invoke-virtual {v7, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ls0/u;

    if-eqz v7, :cond_4

    iget-object v8, v7, Ls0/u;->f:LJ/j0;

    invoke-virtual {v8}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    if-eqz v8, :cond_4

    iget-object v6, v6, Lu0/D;->z:Lu0/K;

    iget-object v8, v6, Lu0/K;->r:Lu0/J;

    const/4 v9, 0x3

    iput v9, v8, Lu0/J;->n:I

    iget-object v6, v6, Lu0/K;->s:Lu0/I;

    if-eqz v6, :cond_1

    iput v9, v6, Lu0/I;->l:I

    :cond_1
    if-eqz p1, :cond_3

    iget-object v6, v7, Ls0/u;->c:LJ/u;

    if-eqz v6, :cond_2

    invoke-virtual {v6}, LJ/u;->k()V

    :cond_2
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sget-object v8, LJ/W;->i:LJ/W;

    invoke-static {v6, v8}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v6

    iput-object v6, v7, Ls0/u;->f:LJ/j0;

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_3
    iget-object v6, v7, Ls0/u;->f:LJ/j0;

    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v6, v8}, LJ/j0;->setValue(Ljava/lang/Object;)V

    :goto_2
    sget-object v6, Ls0/W;->a:Ls0/L;

    iput-object v6, v7, Ls0/u;->a:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_4
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :goto_3
    invoke-static {v3, v5, v4}, LT/u;->f(LT/i;LT/i;LD2/c;)V

    throw p1

    :cond_5
    invoke-static {v3, v5, v4}, LT/u;->f(LT/i;LT/i;LD2/c;)V

    iget-object p1, p0, Ls0/D;->j:Ljava/util/HashMap;

    invoke-virtual {p1}, Ljava/util/HashMap;->clear()V

    :cond_6
    invoke-virtual {p0}, Ls0/D;->e()V

    return-void
.end method

.method public final g(Ljava/lang/Object;LD2/e;)Ls0/X;
    .locals 7

    iget-object v0, p0, Ls0/D;->d:Lu0/D;

    invoke-virtual {v0}, Lu0/D;->D()Z

    move-result v1

    if-nez v1, :cond_0

    new-instance p1, Ls0/B;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    return-object p1

    :cond_0
    invoke-virtual {p0}, Ls0/D;->e()V

    iget-object v1, p0, Ls0/D;->j:Ljava/util/HashMap;

    invoke-virtual {v1, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    iget-object v1, p0, Ls0/D;->o:Ljava/util/LinkedHashMap;

    invoke-interface {v1, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Ls0/D;->m:Ljava/util/HashMap;

    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_2

    invoke-virtual {p0, p1}, Ls0/D;->j(Ljava/lang/Object;)Lu0/D;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_1

    invoke-virtual {v0}, Lu0/D;->p()Ljava/util/List;

    move-result-object v5

    check-cast v5, LL/a;

    iget-object v5, v5, LL/a;->d:LL/d;

    invoke-virtual {v5, v2}, LL/d;->k(Ljava/lang/Object;)I

    move-result v5

    invoke-virtual {v0}, Lu0/D;->p()Ljava/util/List;

    move-result-object v6

    check-cast v6, LL/a;

    iget-object v6, v6, LL/a;->d:LL/d;

    iget v6, v6, LL/d;->f:I

    iput-boolean v4, v0, Lu0/D;->n:Z

    invoke-virtual {v0, v5, v6, v4}, Lu0/D;->I(III)V

    iput-boolean v3, v0, Lu0/D;->n:Z

    iget v0, p0, Ls0/D;->r:I

    add-int/2addr v0, v4

    iput v0, p0, Ls0/D;->r:I

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Lu0/D;->p()Ljava/util/List;

    move-result-object v2

    check-cast v2, LL/a;

    iget-object v2, v2, LL/a;->d:LL/d;

    iget v2, v2, LL/d;->f:I

    new-instance v5, Lu0/D;

    const/4 v6, 0x2

    invoke-direct {v5, v4, v6, v3}, Lu0/D;-><init>(ZII)V

    iput-boolean v4, v0, Lu0/D;->n:Z

    invoke-virtual {v0, v2, v5}, Lu0/D;->x(ILu0/D;)V

    iput-boolean v3, v0, Lu0/D;->n:Z

    iget v0, p0, Ls0/D;->r:I

    add-int/2addr v0, v4

    iput v0, p0, Ls0/D;->r:I

    move-object v2, v5

    :goto_0
    invoke-virtual {v1, p1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    check-cast v2, Lu0/D;

    invoke-virtual {p0, v2, p1, p2}, Ls0/D;->h(Lu0/D;Ljava/lang/Object;LD2/e;)V

    :cond_3
    new-instance p2, Ls0/C;

    invoke-direct {p2, p0, p1}, Ls0/C;-><init>(Ls0/D;Ljava/lang/Object;)V

    return-object p2
.end method

.method public final h(Lu0/D;Ljava/lang/Object;LD2/e;)V
    .locals 11

    iget-object v0, p0, Ls0/D;->i:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    new-instance v1, Ls0/u;

    sget-object v3, Ls0/h;->a:LR/a;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object p2, v1, Ls0/u;->a:Ljava/lang/Object;

    iput-object v3, v1, Ls0/u;->b:LD2/e;

    iput-object v2, v1, Ls0/u;->c:LJ/u;

    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    sget-object v3, LJ/W;->i:LJ/W;

    invoke-static {p2, v3}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p2

    iput-object p2, v1, Ls0/u;->f:LJ/j0;

    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    check-cast v1, Ls0/u;

    iget-object p2, v1, Ls0/u;->c:LJ/u;

    const/4 v0, 0x0

    const/4 v3, 0x1

    if-eqz p2, :cond_2

    iget-object v4, p2, LJ/u;->g:Ljava/lang/Object;

    monitor-enter v4

    :try_start_0
    iget-object p2, p2, LJ/u;->q:LA/G;

    iget-object p2, p2, LA/G;->e:Ljava/lang/Object;

    check-cast p2, Ll/A;

    iget p2, p2, Ll/A;->e:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-lez p2, :cond_1

    move p2, v3

    goto :goto_0

    :cond_1
    move p2, v0

    :goto_0
    monitor-exit v4

    goto :goto_1

    :catchall_0
    move-exception p1

    monitor-exit v4

    throw p1

    :cond_2
    move p2, v3

    :goto_1
    iget-object v4, v1, Ls0/u;->b:LD2/e;

    if-ne v4, p3, :cond_3

    if-nez p2, :cond_3

    iget-boolean p2, v1, Ls0/u;->d:Z

    if-eqz p2, :cond_5

    :cond_3
    iput-object p3, v1, Ls0/u;->b:LD2/e;

    invoke-static {}, LT/u;->c()LT/i;

    move-result-object p2

    if-eqz p2, :cond_4

    invoke-virtual {p2}, LT/i;->f()LD2/c;

    move-result-object v2

    :cond_4
    invoke-static {p2}, LT/u;->d(LT/i;)LT/i;

    move-result-object p3

    :try_start_1
    iget-object v4, p0, Ls0/D;->d:Lu0/D;

    iput-boolean v3, v4, Lu0/D;->n:Z

    iget-object v5, v1, Ls0/u;->b:LD2/e;

    iget-object v6, v1, Ls0/u;->c:LJ/u;

    iget-object v7, p0, Ls0/D;->e:LJ/r;

    if-eqz v7, :cond_6

    iget-boolean v8, v1, Ls0/u;->e:Z

    new-instance v9, LG/o;

    const/4 v10, 0x3

    invoke-direct {v9, v1, v5, v10}, LG/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    new-instance v5, LR/a;

    const v10, -0x68551fe9

    invoke-direct {v5, v10, v3, v9}, LR/a;-><init>(IZLq2/e;)V

    invoke-static {v6, p1, v8, v7, v5}, Ls0/D;->i(LJ/u;Lu0/D;ZLJ/r;LR/a;)LJ/u;

    move-result-object p1

    iput-object p1, v1, Ls0/u;->c:LJ/u;

    iput-boolean v0, v1, Ls0/u;->e:Z

    iput-boolean v0, v4, Lu0/D;->n:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    invoke-static {p2, p3, v2}, LT/u;->f(LT/i;LT/i;LD2/c;)V

    iput-boolean v0, v1, Ls0/u;->d:Z

    :cond_5
    return-void

    :catchall_1
    move-exception p1

    goto :goto_2

    :cond_6
    :try_start_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "parent composition reference not set"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :goto_2
    invoke-static {p2, p3, v2}, LT/u;->f(LT/i;LT/i;LD2/c;)V

    throw p1
.end method

.method public final j(Ljava/lang/Object;)Lu0/D;
    .locals 11

    iget v0, p0, Ls0/D;->q:I

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    iget-object v0, p0, Ls0/D;->d:Lu0/D;

    invoke-virtual {v0}, Lu0/D;->p()Ljava/util/List;

    move-result-object v2

    check-cast v2, LL/a;

    iget-object v2, v2, LL/a;->d:LL/d;

    iget v2, v2, LL/d;->f:I

    iget v3, p0, Ls0/D;->r:I

    sub-int/2addr v2, v3

    iget v3, p0, Ls0/D;->q:I

    sub-int v3, v2, v3

    const/4 v4, 0x1

    sub-int/2addr v2, v4

    move v5, v2

    :goto_0
    iget-object v6, p0, Ls0/D;->i:Ljava/util/HashMap;

    const/4 v7, -0x1

    if-lt v5, v3, :cond_2

    invoke-virtual {v0}, Lu0/D;->p()Ljava/util/List;

    move-result-object v8

    check-cast v8, LL/a;

    invoke-virtual {v8, v5}, LL/a;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lu0/D;

    invoke-virtual {v6, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    invoke-static {v8}, LE2/l;->b(Ljava/lang/Object;)V

    check-cast v8, Ls0/u;

    iget-object v8, v8, Ls0/u;->a:Ljava/lang/Object;

    invoke-virtual {v8, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_1

    move v8, v5

    goto :goto_1

    :cond_1
    add-int/lit8 v5, v5, -0x1

    goto :goto_0

    :cond_2
    move v8, v7

    :goto_1
    if-ne v8, v7, :cond_6

    :goto_2
    if-lt v2, v3, :cond_5

    invoke-virtual {v0}, Lu0/D;->p()Ljava/util/List;

    move-result-object v5

    check-cast v5, LL/a;

    invoke-virtual {v5, v2}, LL/a;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lu0/D;

    invoke-virtual {v6, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-static {v5}, LE2/l;->b(Ljava/lang/Object;)V

    check-cast v5, Ls0/u;

    iget-object v9, v5, Ls0/u;->a:Ljava/lang/Object;

    sget-object v10, Ls0/W;->a:Ls0/L;

    if-eq v9, v10, :cond_4

    iget-object v10, p0, Ls0/D;->f:Ls0/c0;

    invoke-interface {v10, p1, v9}, Ls0/c0;->m(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_3

    goto :goto_3

    :cond_3
    add-int/lit8 v2, v2, -0x1

    goto :goto_2

    :cond_4
    :goto_3
    iput-object p1, v5, Ls0/u;->a:Ljava/lang/Object;

    move v5, v2

    move v8, v5

    goto :goto_4

    :cond_5
    move v5, v2

    :cond_6
    :goto_4
    if-ne v8, v7, :cond_7

    goto :goto_5

    :cond_7
    if-eq v5, v3, :cond_8

    iput-boolean v4, v0, Lu0/D;->n:Z

    invoke-virtual {v0, v5, v3, v4}, Lu0/D;->I(III)V

    const/4 p1, 0x0

    iput-boolean p1, v0, Lu0/D;->n:Z

    :cond_8
    iget p1, p0, Ls0/D;->q:I

    add-int/2addr p1, v7

    iput p1, p0, Ls0/D;->q:I

    invoke-virtual {v0}, Lu0/D;->p()Ljava/util/List;

    move-result-object p1

    check-cast p1, LL/a;

    invoke-virtual {p1, v3}, LL/a;->get(I)Ljava/lang/Object;

    move-result-object p1

    move-object v1, p1

    check-cast v1, Lu0/D;

    invoke-virtual {v6, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, LE2/l;->b(Ljava/lang/Object;)V

    check-cast p1, Ls0/u;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    sget-object v2, LJ/W;->i:LJ/W;

    invoke-static {v0, v2}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    iput-object v0, p1, Ls0/u;->f:LJ/j0;

    iput-boolean v4, p1, Ls0/u;->e:Z

    iput-boolean v4, p1, Ls0/u;->d:Z

    :goto_5
    return-object v1
.end method
