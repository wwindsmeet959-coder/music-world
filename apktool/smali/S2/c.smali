.class public final LS2/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQ2/u0;


# instance fields
.field public d:Ljava/lang/Object;

.field public e:LQ2/h;

.field public final synthetic f:LS2/e;


# direct methods
.method public constructor <init>(LS2/e;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LS2/c;->f:LS2/e;

    sget-object p1, LS2/g;->p:LV2/u;

    iput-object p1, p0, LS2/c;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(LV2/s;I)V
    .locals 1

    iget-object v0, p0, LS2/c;->e:LQ2/h;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1, p2}, LQ2/h;->a(LV2/s;I)V

    :cond_0
    return-void
.end method

.method public final b(Lw2/c;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v7, p0

    const/4 v0, 0x0

    iget-object v1, v7, LS2/c;->d:Ljava/lang/Object;

    sget-object v2, LS2/g;->p:LV2/u;

    const/4 v8, 0x1

    if-eq v1, v2, :cond_0

    sget-object v2, LS2/g;->l:LV2/u;

    if-eq v1, v2, :cond_0

    :goto_0
    move v0, v8

    goto/16 :goto_9

    :cond_0
    sget-object v1, LS2/e;->k:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    iget-object v15, v7, LS2/c;->f:LS2/e;

    invoke-virtual {v1, v15}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LS2/m;

    :goto_1
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, LS2/e;->f:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    invoke-virtual {v2, v15}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->get(Ljava/lang/Object;)J

    move-result-wide v2

    invoke-virtual {v15, v2, v3, v8}, LS2/e;->v(JZ)Z

    move-result v2

    if-eqz v2, :cond_2

    sget-object v1, LS2/g;->l:LV2/u;

    iput-object v1, v7, LS2/c;->d:Ljava/lang/Object;

    invoke-virtual {v15}, LS2/e;->q()Ljava/lang/Throwable;

    move-result-object v1

    if-nez v1, :cond_1

    goto/16 :goto_9

    :cond_1
    sget v0, LV2/t;->a:I

    throw v1

    :cond_2
    sget-object v2, LS2/e;->g:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    invoke-virtual {v2, v15}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->getAndIncrement(Ljava/lang/Object;)J

    move-result-wide v16

    sget v2, LS2/g;->b:I

    int-to-long v2, v2

    div-long v4, v16, v2

    rem-long v2, v16, v2

    long-to-int v6, v2

    iget-wide v2, v1, LV2/s;->c:J

    cmp-long v2, v2, v4

    if-eqz v2, :cond_4

    invoke-virtual {v15, v4, v5, v1}, LS2/e;->p(JLS2/m;)LS2/m;

    move-result-object v2

    if-nez v2, :cond_3

    goto :goto_1

    :cond_3
    move-object v4, v2

    goto :goto_2

    :cond_4
    move-object v4, v1

    :goto_2
    const/4 v14, 0x0

    move-object v9, v15

    move-object v10, v4

    move v11, v6

    move-wide/from16 v12, v16

    invoke-virtual/range {v9 .. v14}, LS2/e;->D(LS2/m;IJLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    sget-object v9, LS2/g;->m:LV2/u;

    if-eq v1, v9, :cond_14

    sget-object v10, LS2/g;->o:LV2/u;

    if-ne v1, v10, :cond_6

    invoke-virtual {v15}, LS2/e;->t()J

    move-result-wide v1

    cmp-long v1, v16, v1

    if-gez v1, :cond_5

    invoke-virtual {v4}, LV2/b;->a()V

    :cond_5
    move-object v1, v4

    goto :goto_1

    :cond_6
    sget-object v2, LS2/g;->n:LV2/u;

    if-ne v1, v2, :cond_13

    iget-object v11, v7, LS2/c;->f:LS2/e;

    invoke-static/range {p1 .. p1}, Ld1/S;->m(Lu2/d;)Lu2/d;

    move-result-object v1

    invoke-static {v1}, LQ2/y;->k(Lu2/d;)LQ2/h;

    move-result-object v12

    :try_start_0
    iput-object v12, v7, LS2/c;->e:LQ2/h;

    move-object v1, v11

    move-object v2, v4

    move v3, v6

    move-object v13, v4

    move-wide/from16 v4, v16

    move v14, v6

    move-object/from16 v6, p0

    invoke-virtual/range {v1 .. v6}, LS2/e;->D(LS2/m;IJLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v9, :cond_7

    invoke-virtual {v7, v13, v14}, LS2/c;->a(LV2/s;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_7

    :cond_7
    const/4 v9, 0x0

    iget-object v14, v11, LS2/e;->e:LD2/c;

    if-ne v1, v10, :cond_12

    :try_start_1
    invoke-virtual {v11}, LS2/e;->t()J

    move-result-wide v1

    cmp-long v1, v16, v1

    if-gez v1, :cond_8

    invoke-virtual {v13}, LV2/b;->a()V

    goto :goto_3

    :catchall_0
    move-exception v0

    goto/16 :goto_8

    :cond_8
    :goto_3
    sget-object v1, LS2/e;->k:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v1, v11}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LS2/m;

    :goto_4
    sget-object v2, LS2/e;->f:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    invoke-virtual {v2, v11}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->get(Ljava/lang/Object;)J

    move-result-wide v2

    invoke-virtual {v11, v2, v3, v8}, LS2/e;->v(JZ)Z

    move-result v2

    if-eqz v2, :cond_a

    iget-object v0, v7, LS2/c;->e:LQ2/h;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    iput-object v9, v7, LS2/c;->e:LQ2/h;

    sget-object v1, LS2/g;->l:LV2/u;

    iput-object v1, v7, LS2/c;->d:Ljava/lang/Object;

    invoke-virtual {v15}, LS2/e;->q()Ljava/lang/Throwable;

    move-result-object v1

    if-nez v1, :cond_9

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, LQ2/h;->resumeWith(Ljava/lang/Object;)V

    goto/16 :goto_7

    :cond_9
    invoke-static {v1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v1

    invoke-virtual {v0, v1}, LQ2/h;->resumeWith(Ljava/lang/Object;)V

    goto/16 :goto_7

    :cond_a
    sget-object v2, LS2/e;->g:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    invoke-virtual {v2, v11}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->getAndIncrement(Ljava/lang/Object;)J

    move-result-wide v16

    sget v2, LS2/g;->b:I

    int-to-long v2, v2

    div-long v4, v16, v2

    rem-long v2, v16, v2

    long-to-int v10, v2

    iget-wide v2, v1, LV2/s;->c:J

    cmp-long v2, v2, v4

    if-eqz v2, :cond_c

    invoke-virtual {v11, v4, v5, v1}, LS2/e;->p(JLS2/m;)LS2/m;

    move-result-object v2

    if-nez v2, :cond_b

    goto :goto_4

    :cond_b
    move-object v13, v2

    goto :goto_5

    :cond_c
    move-object v13, v1

    :goto_5
    move-object v1, v11

    move-object v2, v13

    move v3, v10

    move-wide/from16 v4, v16

    move-object/from16 v6, p0

    invoke-virtual/range {v1 .. v6}, LS2/e;->D(LS2/m;IJLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    sget-object v2, LS2/g;->m:LV2/u;

    if-ne v1, v2, :cond_d

    invoke-virtual {v7, v13, v10}, LS2/c;->a(LV2/s;I)V

    goto :goto_7

    :cond_d
    sget-object v2, LS2/g;->o:LV2/u;

    if-ne v1, v2, :cond_f

    invoke-virtual {v11}, LS2/e;->t()J

    move-result-wide v1

    cmp-long v1, v16, v1

    if-gez v1, :cond_e

    invoke-virtual {v13}, LV2/b;->a()V

    :cond_e
    move-object v1, v13

    goto :goto_4

    :cond_f
    sget-object v2, LS2/g;->n:LV2/u;

    if-eq v1, v2, :cond_11

    invoke-virtual {v13}, LV2/b;->a()V

    iput-object v1, v7, LS2/c;->d:Ljava/lang/Object;

    iput-object v9, v7, LS2/c;->e:LQ2/h;

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    if-eqz v14, :cond_10

    new-instance v9, LS2/b;

    invoke-direct {v9, v14, v1, v0}, LS2/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    :cond_10
    :goto_6
    invoke-virtual {v12, v2, v9}, LQ2/h;->e(Ljava/lang/Object;LD2/f;)V

    goto :goto_7

    :cond_11
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "unexpected"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_12
    invoke-virtual {v13}, LV2/b;->a()V

    iput-object v1, v7, LS2/c;->d:Ljava/lang/Object;

    iput-object v9, v7, LS2/c;->e:LQ2/h;

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    if-eqz v14, :cond_10

    new-instance v9, LS2/b;

    invoke-direct {v9, v14, v1, v0}, LS2/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_6

    :goto_7
    invoke-virtual {v12}, LQ2/h;->q()Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :goto_8
    invoke-virtual {v12}, LQ2/h;->z()V

    throw v0

    :cond_13
    move-object v13, v4

    invoke-virtual {v13}, LV2/b;->a()V

    iput-object v1, v7, LS2/c;->d:Ljava/lang/Object;

    goto/16 :goto_0

    :goto_9
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :cond_14
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "unreachable"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final c()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, LS2/c;->d:Ljava/lang/Object;

    sget-object v1, LS2/g;->p:LV2/u;

    if-eq v0, v1, :cond_1

    iput-object v1, p0, LS2/c;->d:Ljava/lang/Object;

    sget-object v1, LS2/g;->l:LV2/u;

    if-eq v0, v1, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, LS2/c;->f:LS2/e;

    invoke-virtual {v0}, LS2/e;->r()Ljava/lang/Throwable;

    move-result-object v0

    sget v1, LV2/t;->a:I

    throw v0

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "`hasNext()` has not been invoked"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
