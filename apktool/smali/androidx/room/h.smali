.class public abstract Landroidx/room/h;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Landroidx/room/v;Landroid/os/CancellationSignal;Ljava/util/concurrent/Callable;Lu2/d;)Ljava/lang/Object;
    .locals 3

    invoke-virtual {p0}, Landroidx/room/v;->isOpenInternal()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroidx/room/v;->inTransaction()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p2}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    move-result-object p0

    goto :goto_0

    :cond_0
    invoke-interface {p3}, Lu2/d;->getContext()Lu2/i;

    move-result-object v0

    sget-object v1, Landroidx/room/B;->d:LI0/E;

    invoke-interface {v0, v1}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v0

    if-nez v0, :cond_1

    invoke-static {p0}, Landroidx/room/h;->c(Landroidx/room/v;)LQ2/s;

    move-result-object p0

    new-instance v0, LQ2/h;

    invoke-static {p3}, Ld1/S;->m(Lu2/d;)Lu2/d;

    move-result-object p3

    const/4 v1, 0x1

    invoke-direct {v0, v1, p3}, LQ2/h;-><init>(ILu2/d;)V

    invoke-virtual {v0}, LQ2/h;->r()V

    sget-object p3, LQ2/P;->d:LQ2/P;

    new-instance v1, Landroidx/room/g;

    const/4 v2, 0x0

    invoke-direct {v1, p2, v0, v2}, Landroidx/room/g;-><init>(Ljava/util/concurrent/Callable;LQ2/h;Lu2/d;)V

    const/4 p2, 0x2

    invoke-static {p3, p0, v2, v1, p2}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    move-result-object p0

    new-instance p2, LA/w;

    const/16 p3, 0xd

    invoke-direct {p2, p1, p0, p3}, LA/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, p2}, LQ2/h;->t(LD2/c;)V

    invoke-virtual {v0}, LQ2/h;->q()Ljava/lang/Object;

    move-result-object p0

    :goto_0
    return-object p0

    :cond_1
    new-instance p0, Ljava/lang/ClassCastException;

    invoke-direct {p0}, Ljava/lang/ClassCastException;-><init>()V

    throw p0
.end method

.method public static final b(Landroidx/room/v;Ljava/util/concurrent/Callable;Lu2/d;)Ljava/lang/Object;
    .locals 3

    invoke-virtual {p0}, Landroidx/room/v;->isOpenInternal()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroidx/room/v;->inTransaction()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    move-result-object p0

    goto :goto_0

    :cond_0
    invoke-interface {p2}, Lu2/d;->getContext()Lu2/i;

    move-result-object v0

    sget-object v1, Landroidx/room/B;->d:LI0/E;

    invoke-interface {v0, v1}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v0

    if-nez v0, :cond_2

    invoke-virtual {p0}, Landroidx/room/v;->getBackingFieldMap()Ljava/util/Map;

    move-result-object v0

    const-string v1, "TransactionDispatcher"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_1

    invoke-virtual {p0}, Landroidx/room/v;->getTransactionExecutor()Ljava/util/concurrent/Executor;

    move-result-object p0

    new-instance v2, LQ2/O;

    invoke-direct {v2, p0}, LQ2/O;-><init>(Ljava/util/concurrent/Executor;)V

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    check-cast v2, LQ2/s;

    new-instance p0, Landroidx/room/f;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Landroidx/room/f;-><init>(Ljava/util/concurrent/Callable;Lu2/d;)V

    invoke-static {v2, p0, p2}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p0

    :goto_0
    return-object p0

    :cond_2
    new-instance p0, Ljava/lang/ClassCastException;

    invoke-direct {p0}, Ljava/lang/ClassCastException;-><init>()V

    throw p0
.end method

.method public static final c(Landroidx/room/v;)LQ2/s;
    .locals 3

    invoke-virtual {p0}, Landroidx/room/v;->getBackingFieldMap()Ljava/util/Map;

    move-result-object v0

    const-string v1, "QueryDispatcher"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_0

    invoke-virtual {p0}, Landroidx/room/v;->getQueryExecutor()Ljava/util/concurrent/Executor;

    move-result-object p0

    new-instance v2, LQ2/O;

    invoke-direct {v2, p0}, LQ2/O;-><init>(Ljava/util/concurrent/Executor;)V

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    check-cast v2, LQ2/s;

    return-object v2
.end method

.method public static d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    const-string v0, "tableName"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "triggerType"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "`room_table_modification_trigger_"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p0, 0x5f

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p0, 0x60

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
