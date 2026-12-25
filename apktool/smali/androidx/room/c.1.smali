.class public final Landroidx/room/c;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:LS2/c;

.field public e:I

.field public final synthetic f:Landroidx/room/v;

.field public final synthetic g:LA/A;

.field public final synthetic h:LS2/e;

.field public final synthetic i:Ljava/util/concurrent/Callable;

.field public final synthetic j:LS2/e;


# direct methods
.method public constructor <init>(Landroidx/room/v;LA/A;LS2/e;Ljava/util/concurrent/Callable;LS2/e;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Landroidx/room/c;->f:Landroidx/room/v;

    iput-object p2, p0, Landroidx/room/c;->g:LA/A;

    iput-object p3, p0, Landroidx/room/c;->h:LS2/e;

    iput-object p4, p0, Landroidx/room/c;->i:Ljava/util/concurrent/Callable;

    iput-object p5, p0, Landroidx/room/c;->j:LS2/e;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 7

    new-instance p1, Landroidx/room/c;

    iget-object v4, p0, Landroidx/room/c;->i:Ljava/util/concurrent/Callable;

    iget-object v5, p0, Landroidx/room/c;->j:LS2/e;

    iget-object v2, p0, Landroidx/room/c;->g:LA/A;

    iget-object v3, p0, Landroidx/room/c;->h:LS2/e;

    iget-object v1, p0, Landroidx/room/c;->f:Landroidx/room/v;

    move-object v0, p1

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, Landroidx/room/c;-><init>(Landroidx/room/v;LA/A;LS2/e;Ljava/util/concurrent/Callable;LS2/e;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Landroidx/room/c;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Landroidx/room/c;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Landroidx/room/c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v1, p0

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v2, v1, Landroidx/room/c;->e:I

    iget-object v3, v1, Landroidx/room/c;->g:LA/A;

    iget-object v4, v1, Landroidx/room/c;->f:Landroidx/room/v;

    const/4 v5, 0x1

    const/4 v6, 0x2

    if-eqz v2, :cond_2

    if-eq v2, v5, :cond_1

    if-ne v2, v6, :cond_0

    iget-object v2, v1, Landroidx/room/c;->d:LS2/c;

    :try_start_0
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move v8, v6

    move-object v6, v2

    goto/16 :goto_9

    :catchall_0
    move-exception v0

    goto/16 :goto_b

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    iget-object v2, v1, Landroidx/room/c;->d:LS2/c;

    :try_start_1
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move-object v6, v2

    move-object/from16 v2, p1

    goto/16 :goto_a

    :cond_2
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    invoke-virtual {v4}, Landroidx/room/v;->getInvalidationTracker()Landroidx/room/r;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v7, v3, LA/A;->e:Ljava/lang/Object;

    check-cast v7, [Ljava/lang/String;

    new-instance v8, Ls2/g;

    invoke-direct {v8}, Ls2/g;-><init>()V

    array-length v9, v7

    const/4 v10, 0x0

    move v11, v10

    :goto_0
    if-ge v11, v9, :cond_4

    aget-object v12, v7, v11

    sget-object v13, Ljava/util/Locale;->US:Ljava/util/Locale;

    const-string v14, "US"

    invoke-static {v14, v13}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v12, v13}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v14

    const-string v15, "this as java.lang.String).toLowerCase(locale)"

    invoke-static {v15, v14}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v6, v2, Landroidx/room/r;->c:Ljava/util/HashMap;

    invoke-virtual {v6, v14}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_3

    invoke-virtual {v12, v13}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v12

    invoke-static {v15, v12}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v6, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    invoke-static {v6}, LE2/l;->b(Ljava/lang/Object;)V

    check-cast v6, Ljava/util/Collection;

    invoke-virtual {v8, v6}, Ls2/g;->addAll(Ljava/util/Collection;)Z

    goto :goto_1

    :cond_3
    invoke-virtual {v8, v12}, Ls2/g;->add(Ljava/lang/Object;)Z

    :goto_1
    add-int/lit8 v11, v11, 0x1

    const/4 v6, 0x2

    goto :goto_0

    :cond_4
    invoke-static {v8}, Lf/b;->e(Ls2/g;)Ls2/g;

    move-result-object v6

    new-array v7, v10, [Ljava/lang/String;

    invoke-virtual {v6, v7}, Ljava/util/AbstractCollection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v6

    check-cast v6, [Ljava/lang/String;

    new-instance v7, Ljava/util/ArrayList;

    array-length v8, v6

    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    array-length v8, v6

    move v9, v10

    :goto_2
    if-ge v9, v8, :cond_6

    aget-object v11, v6, v9

    iget-object v12, v2, Landroidx/room/r;->d:Ljava/util/LinkedHashMap;

    sget-object v13, Ljava/util/Locale;->US:Ljava/util/Locale;

    const-string v14, "US"

    invoke-static {v14, v13}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v11, v13}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v13

    const-string v14, "this as java.lang.String).toLowerCase(locale)"

    invoke-static {v14, v13}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v12, v13}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Integer;

    if-eqz v12, :cond_5

    invoke-virtual {v7, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v9, v9, 0x1

    goto :goto_2

    :cond_5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v2, "There is no table with name "

    invoke-virtual {v2, v11}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_6
    invoke-static {v7}, Lr2/l;->X(Ljava/util/ArrayList;)[I

    move-result-object v7

    new-instance v8, Landroidx/room/p;

    invoke-direct {v8, v3, v7, v6}, Landroidx/room/p;-><init>(LA/A;[I[Ljava/lang/String;)V

    iget-object v6, v2, Landroidx/room/r;->j:Lk/f;

    monitor-enter v6

    :try_start_2
    iget-object v9, v2, Landroidx/room/r;->j:Lk/f;

    invoke-virtual {v9, v3}, Lk/f;->a(Ljava/lang/Object;)Lk/c;

    move-result-object v11

    if-eqz v11, :cond_7

    iget-object v8, v11, Lk/c;->e:Ljava/lang/Object;

    goto :goto_4

    :cond_7
    new-instance v11, Lk/c;

    invoke-direct {v11, v3, v8}, Lk/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    iget v8, v9, Lk/f;->g:I

    add-int/2addr v8, v5

    iput v8, v9, Lk/f;->g:I

    iget-object v8, v9, Lk/f;->e:Lk/c;

    if-nez v8, :cond_8

    iput-object v11, v9, Lk/f;->d:Lk/c;

    iput-object v11, v9, Lk/f;->e:Lk/c;

    goto :goto_3

    :cond_8
    iput-object v11, v8, Lk/c;->f:Lk/c;

    iput-object v8, v11, Lk/c;->g:Lk/c;

    iput-object v11, v9, Lk/f;->e:Lk/c;

    :goto_3
    const/4 v8, 0x0

    :goto_4
    check-cast v8, Landroidx/room/p;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    monitor-exit v6

    if-nez v8, :cond_c

    iget-object v6, v2, Landroidx/room/r;->i:LI1/c;

    array-length v8, v7

    invoke-static {v7, v8}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v7

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v8, "tableIds"

    invoke-static {v8, v7}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    monitor-enter v6

    :try_start_3
    array-length v8, v7

    move v9, v10

    :goto_5
    if-ge v10, v8, :cond_a

    aget v11, v7, v10

    iget-object v12, v6, LI1/c;->b:Ljava/lang/Object;

    check-cast v12, [J

    aget-wide v13, v12, v11

    const-wide/16 v16, 0x1

    add-long v16, v13, v16

    aput-wide v16, v12, v11

    const-wide/16 v11, 0x0

    cmp-long v11, v13, v11

    if-nez v11, :cond_9

    iput-boolean v5, v6, LI1/c;->a:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    move v9, v5

    goto :goto_6

    :catchall_1
    move-exception v0

    goto :goto_7

    :cond_9
    :goto_6
    add-int/lit8 v10, v10, 0x1

    goto :goto_5

    :cond_a
    monitor-exit v6

    if-eqz v9, :cond_c

    iget-object v6, v2, Landroidx/room/r;->a:Lcom/ar/music/app/data/db/ArDatabase_Impl;

    invoke-virtual {v6}, Landroidx/room/v;->isOpenInternal()Z

    move-result v7

    if-nez v7, :cond_b

    goto :goto_8

    :cond_b
    invoke-virtual {v6}, Landroidx/room/v;->getOpenHelper()Ly1/b;

    move-result-object v6

    check-cast v6, Lz1/g;

    invoke-virtual {v6}, Lz1/g;->b()Ly1/a;

    move-result-object v6

    invoke-virtual {v2, v6}, Landroidx/room/r;->d(Ly1/a;)V

    goto :goto_8

    :goto_7
    monitor-exit v6

    throw v0

    :cond_c
    :goto_8
    :try_start_4
    iget-object v2, v1, Landroidx/room/c;->h:LS2/e;

    new-instance v6, LS2/c;

    invoke-direct {v6, v2}, LS2/c;-><init>(LS2/e;)V

    :cond_d
    :goto_9
    iput-object v6, v1, Landroidx/room/c;->d:LS2/c;

    iput v5, v1, Landroidx/room/c;->e:I

    invoke-virtual {v6, v1}, LS2/c;->b(Lw2/c;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v0, :cond_e

    return-object v0

    :cond_e
    :goto_a
    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_f

    invoke-virtual {v6}, LS2/c;->c()Ljava/lang/Object;

    iget-object v2, v1, Landroidx/room/c;->i:Ljava/util/concurrent/Callable;

    invoke-interface {v2}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    move-result-object v2

    iget-object v7, v1, Landroidx/room/c;->j:LS2/e;

    iput-object v6, v1, Landroidx/room/c;->d:LS2/c;

    const/4 v8, 0x2

    iput v8, v1, Landroidx/room/c;->e:I

    invoke-interface {v7, v2, v1}, LS2/t;->m(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    if-ne v2, v0, :cond_d

    return-object v0

    :cond_f
    invoke-virtual {v4}, Landroidx/room/v;->getInvalidationTracker()Landroidx/room/r;

    move-result-object v0

    invoke-virtual {v0, v3}, Landroidx/room/r;->b(LA/A;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :goto_b
    invoke-virtual {v4}, Landroidx/room/v;->getInvalidationTracker()Landroidx/room/r;

    move-result-object v2

    invoke-virtual {v2, v3}, Landroidx/room/r;->b(LA/A;)V

    throw v0

    :catchall_2
    move-exception v0

    monitor-exit v6

    throw v0
.end method
