.class public final Landroidx/room/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    iput p1, p0, Landroidx/room/q;->d:I

    iput-object p2, p0, Landroidx/room/q;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ls2/g;
    .locals 5

    iget-object v0, p0, Landroidx/room/q;->e:Ljava/lang/Object;

    check-cast v0, Landroidx/room/r;

    new-instance v1, Ls2/g;

    invoke-direct {v1}, Ls2/g;-><init>()V

    iget-object v0, v0, Landroidx/room/r;->a:Lcom/ar/music/app/data/db/ArDatabase_Impl;

    new-instance v2, LA/A;

    const-string v3, "SELECT * FROM room_table_modification_log WHERE invalidated = 1;"

    invoke-direct {v2, v3}, LA/A;-><init>(Ljava/lang/String;)V

    const/4 v3, 0x0

    const/4 v4, 0x2

    invoke-static {v0, v2, v3, v4, v3}, Landroidx/room/v;->query$default(Landroidx/room/v;Ly1/d;Landroid/os/CancellationSignal;ILjava/lang/Object;)Landroid/database/Cursor;

    move-result-object v0

    :goto_0
    :try_start_0
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x0

    invoke-interface {v0, v2}, Landroid/database/Cursor;->getInt(I)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v1, v2}, Ls2/g;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_2

    :cond_0
    invoke-static {v0, v3}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    invoke-static {v1}, Lf/b;->e(Ls2/g;)Ls2/g;

    move-result-object v0

    iget-object v1, v0, Ls2/g;->d:Ls2/e;

    invoke-virtual {v1}, Ls2/e;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_3

    iget-object v1, p0, Landroidx/room/q;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/room/r;

    iget-object v1, v1, Landroidx/room/r;->h:Ly1/e;

    const-string v2, "Required value was null."

    if-eqz v1, :cond_2

    iget-object v1, p0, Landroidx/room/q;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/room/r;

    iget-object v1, v1, Landroidx/room/r;->h:Ly1/e;

    if-eqz v1, :cond_1

    invoke-interface {v1}, Ly1/e;->o()I

    goto :goto_1

    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    :goto_1
    return-object v0

    :goto_2
    :try_start_1
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception v2

    invoke-static {v0, v1}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v2
.end method

.method public final run()V
    .locals 8

    iget v0, p0, Landroidx/room/q;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/room/q;->e:Ljava/lang/Object;

    check-cast v0, Lv0/t;

    invoke-virtual {v0, p0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    iget-object v2, v0, Lv0/t;->p0:Landroid/view/MotionEvent;

    if-eqz v2, :cond_3

    const/4 v0, 0x0

    invoke-virtual {v2, v0}, Landroid/view/MotionEvent;->getToolType(I)I

    move-result v1

    const/4 v3, 0x3

    const/4 v4, 0x1

    if-ne v1, v3, :cond_0

    move v0, v4

    :cond_0
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v1

    if-eqz v0, :cond_1

    const/16 v0, 0xa

    if-eq v1, v0, :cond_3

    if-eq v1, v4, :cond_3

    goto :goto_0

    :cond_1
    if-eq v1, v4, :cond_3

    :goto_0
    const/4 v0, 0x7

    if-eq v1, v0, :cond_2

    const/16 v3, 0x9

    if-eq v1, v3, :cond_2

    const/4 v0, 0x2

    :cond_2
    move v3, v0

    iget-object v0, p0, Landroidx/room/q;->e:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lv0/t;

    iget-wide v4, v1, Lv0/t;->q0:J

    const/4 v6, 0x0

    invoke-virtual/range {v1 .. v6}, Lv0/t;->H(Landroid/view/MotionEvent;IJZ)V

    :cond_3
    return-void

    :cond_4
    :goto_1
    :pswitch_0
    iget-object v0, p0, Landroidx/room/q;->e:Ljava/lang/Object;

    check-cast v0, Lk3/e;

    monitor-enter v0

    :try_start_0
    invoke-virtual {v0}, Lk3/e;->c()Lk3/a;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    monitor-exit v0

    if-nez v1, :cond_5

    return-void

    :cond_5
    iget-object v0, v1, Lk3/a;->c:Lk3/c;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v2, p0, Landroidx/room/q;->e:Ljava/lang/Object;

    check-cast v2, Lk3/e;

    sget-object v3, Lk3/e;->i:Ljava/util/logging/Logger;

    sget-object v4, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    invoke-virtual {v3, v4}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    move-result v3

    if-eqz v3, :cond_6

    iget-object v4, v0, Lk3/c;->a:Lk3/e;

    iget-object v4, v4, Lk3/e;->a:Lk3/d;

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v4

    const-string v6, "starting"

    invoke-static {v1, v0, v6}, Le1/f;->e(Lk3/a;Lk3/c;Ljava/lang/String;)V

    goto :goto_2

    :cond_6
    const-wide/16 v4, -0x1

    :goto_2
    :try_start_1
    invoke-static {v2, v1}, Lk3/e;->a(Lk3/e;Lk3/a;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v3, :cond_4

    iget-object v2, v0, Lk3/c;->a:Lk3/e;

    iget-object v2, v2, Lk3/e;->a:Lk3/d;

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v2

    sub-long/2addr v2, v4

    invoke-static {v2, v3}, Le1/f;->i(J)Ljava/lang/String;

    move-result-object v2

    const-string v3, "finished run in "

    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v0, v2}, Le1/f;->e(Lk3/a;Lk3/c;Ljava/lang/String;)V

    goto :goto_1

    :catchall_0
    move-exception v6

    :try_start_2
    iget-object v2, v2, Lk3/e;->a:Lk3/d;

    iget-object v2, v2, Lk3/d;->e:Ljava/lang/Object;

    check-cast v2, Ljava/util/concurrent/ThreadPoolExecutor;

    invoke-virtual {v2, p0}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    throw v6
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :catchall_1
    move-exception v2

    if-eqz v3, :cond_7

    iget-object v3, v0, Lk3/c;->a:Lk3/e;

    iget-object v3, v3, Lk3/e;->a:Lk3/d;

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v6

    sub-long/2addr v6, v4

    invoke-static {v6, v7}, Le1/f;->i(J)Ljava/lang/String;

    move-result-object v3

    const-string v4, "failed a run in "

    invoke-virtual {v4, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v1, v0, v3}, Le1/f;->e(Lk3/a;Lk3/c;Ljava/lang/String;)V

    :cond_7
    throw v2

    :catchall_2
    move-exception v1

    monitor-exit v0

    throw v1

    :pswitch_1
    iget-object v0, p0, Landroidx/room/q;->e:Ljava/lang/Object;

    check-cast v0, Landroidx/room/r;

    iget-object v0, v0, Landroidx/room/r;->a:Lcom/ar/music/app/data/db/ArDatabase_Impl;

    invoke-virtual {v0}, Landroidx/room/v;->getCloseLock$room_runtime_release()Ljava/util/concurrent/locks/Lock;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    :try_start_3
    iget-object v1, p0, Landroidx/room/q;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/room/r;

    invoke-virtual {v1}, Landroidx/room/r;->a()Z

    move-result v1
    :try_end_3
    .catch Ljava/lang/IllegalStateException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    if-nez v1, :cond_8

    :goto_3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    iget-object v0, p0, Landroidx/room/q;->e:Ljava/lang/Object;

    check-cast v0, Landroidx/room/r;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto/16 :goto_a

    :cond_8
    :try_start_4
    iget-object v1, p0, Landroidx/room/q;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/room/r;

    iget-object v1, v1, Landroidx/room/r;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v1

    if-nez v1, :cond_9

    goto :goto_3

    :cond_9
    iget-object v1, p0, Landroidx/room/q;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/room/r;

    iget-object v1, v1, Landroidx/room/r;->a:Lcom/ar/music/app/data/db/ArDatabase_Impl;

    invoke-virtual {v1}, Landroidx/room/v;->inTransaction()Z

    move-result v1

    if-eqz v1, :cond_a

    goto :goto_3

    :cond_a
    iget-object v1, p0, Landroidx/room/q;->e:Ljava/lang/Object;

    check-cast v1, Landroidx/room/r;

    iget-object v1, v1, Landroidx/room/r;->a:Lcom/ar/music/app/data/db/ArDatabase_Impl;

    invoke-virtual {v1}, Landroidx/room/v;->getOpenHelper()Ly1/b;

    move-result-object v1

    check-cast v1, Lz1/g;

    invoke-virtual {v1}, Lz1/g;->b()Ly1/a;

    move-result-object v1

    invoke-interface {v1}, Ly1/a;->H()V
    :try_end_4
    .catch Ljava/lang/IllegalStateException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    :try_start_5
    invoke-virtual {p0}, Landroidx/room/q;->a()Ls2/g;

    move-result-object v2

    invoke-interface {v1}, Ly1/a;->F()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    :try_start_6
    invoke-interface {v1}, Ly1/a;->d()V
    :try_end_6
    .catch Ljava/lang/IllegalStateException; {:try_start_6 .. :try_end_6} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    :goto_4
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    iget-object v0, p0, Landroidx/room/q;->e:Ljava/lang/Object;

    check-cast v0, Landroidx/room/r;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_7

    :catchall_3
    move-exception v1

    goto :goto_b

    :catch_0
    move-exception v1

    goto :goto_5

    :catch_1
    move-exception v1

    goto :goto_6

    :catchall_4
    move-exception v2

    :try_start_7
    invoke-interface {v1}, Ly1/a;->d()V

    throw v2
    :try_end_7
    .catch Ljava/lang/IllegalStateException; {:try_start_7 .. :try_end_7} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    :goto_5
    :try_start_8
    const-string v2, "ROOM"

    const-string v3, "Cannot run invalidation tracker. Is the db closed?"

    invoke-static {v2, v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    sget-object v2, Lr2/v;->d:Lr2/v;

    goto :goto_4

    :goto_6
    const-string v2, "ROOM"

    const-string v3, "Cannot run invalidation tracker. Is the db closed?"

    invoke-static {v2, v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    sget-object v2, Lr2/v;->d:Lr2/v;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    goto :goto_4

    :goto_7
    move-object v0, v2

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_c

    iget-object v0, p0, Landroidx/room/q;->e:Ljava/lang/Object;

    check-cast v0, Landroidx/room/r;

    iget-object v1, v0, Landroidx/room/r;->j:Lk/f;

    monitor-enter v1

    :try_start_9
    iget-object v0, v0, Landroidx/room/r;->j:Lk/f;

    invoke-virtual {v0}, Lk/f;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_8
    move-object v3, v0

    check-cast v3, Lk/b;

    invoke-virtual {v3}, Lk/b;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_b

    invoke-virtual {v3}, Lk/b;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/room/p;

    invoke-virtual {v3, v2}, Landroidx/room/p;->a(Ljava/util/Set;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    goto :goto_8

    :catchall_5
    move-exception v0

    goto :goto_9

    :cond_b
    monitor-exit v1

    goto :goto_a

    :goto_9
    monitor-exit v1

    throw v0

    :cond_c
    :goto_a
    return-void

    :goto_b
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    iget-object v0, p0, Landroidx/room/q;->e:Ljava/lang/Object;

    check-cast v0, Landroidx/room/r;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    throw v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
