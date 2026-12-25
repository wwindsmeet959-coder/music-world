.class public final LV1/C2;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LV1/S2;


# direct methods
.method public constructor <init>(LV1/S2;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LV1/C2;->f:LV1/S2;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, LV1/C2;

    iget-object v1, p0, LV1/C2;->f:LV1/S2;

    invoke-direct {v0, v1, p2}, LV1/C2;-><init>(LV1/S2;Lu2/d;)V

    iput-object p1, v0, LV1/C2;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV1/C2;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV1/C2;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV1/C2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 66

    move-object/from16 v1, p0

    sget-object v2, Lv2/a;->d:Lv2/a;

    iget v0, v1, LV1/C2;->d:I

    const/16 v3, 0xc

    const/4 v4, 0x2

    const/4 v5, 0x1

    iget-object v6, v1, LV1/C2;->f:LV1/S2;

    if-eqz v0, :cond_2

    if-eq v0, v5, :cond_1

    if-ne v0, v4, :cond_0

    iget-object v2, v1, LV1/C2;->e:Ljava/lang/Object;

    :try_start_0
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object/from16 v0, p1

    goto :goto_4

    :catchall_0
    move-exception v0

    goto :goto_5

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    iget-object v0, v1, LV1/C2;->e:Ljava/lang/Object;

    check-cast v0, LQ2/w;

    :try_start_1
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move-object/from16 v0, p1

    goto :goto_0

    :catchall_1
    move-exception v0

    goto :goto_2

    :cond_2
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object v0, v1, LV1/C2;->e:Ljava/lang/Object;

    check-cast v0, LQ2/w;

    :try_start_2
    iget-object v7, v6, LV1/S2;->c:Lcom/ar/music/app/data/remote/ArApi;

    iput-object v0, v1, LV1/C2;->e:Ljava/lang/Object;

    iput v5, v1, LV1/C2;->d:I

    invoke-virtual {v7, v3, v1}, Lcom/ar/music/app/data/remote/ArApi;->latest(ILu2/d;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v2, :cond_3

    return-object v2

    :cond_3
    :goto_0
    check-cast v0, Ljava/util/List;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :goto_1
    move-object v7, v0

    goto :goto_3

    :goto_2
    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    goto :goto_1

    :goto_3
    :try_start_3
    iget-object v0, v6, LV1/S2;->c:Lcom/ar/music/app/data/remote/ArApi;

    iput-object v7, v1, LV1/C2;->e:Ljava/lang/Object;

    iput v4, v1, LV1/C2;->d:I

    invoke-virtual {v0, v3, v1}, Lcom/ar/music/app/data/remote/ArApi;->trending(ILu2/d;)Ljava/lang/Object;

    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    if-ne v0, v2, :cond_4

    return-object v2

    :cond_4
    move-object v2, v7

    :goto_4
    :try_start_4
    check-cast v0, Lq2/i;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    goto :goto_6

    :catchall_2
    move-exception v0

    move-object v2, v7

    :goto_5
    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    :goto_6
    instance-of v3, v2, Lq2/k;

    const/4 v4, 0x0

    if-eqz v3, :cond_5

    move-object v3, v4

    goto :goto_7

    :cond_5
    move-object v3, v2

    :goto_7
    check-cast v3, Ljava/util/List;

    sget-object v7, Lr2/t;->d:Lr2/t;

    if-nez v3, :cond_6

    move-object v3, v7

    :cond_6
    instance-of v8, v0, Lq2/k;

    if-eqz v8, :cond_7

    move-object v8, v4

    goto :goto_8

    :cond_7
    move-object v8, v0

    :goto_8
    check-cast v8, Lq2/i;

    if-eqz v8, :cond_8

    iget-object v9, v8, Lq2/i;->d:Ljava/lang/Object;

    check-cast v9, Ljava/util/List;

    if-eqz v9, :cond_8

    move-object v7, v9

    :cond_8
    invoke-static {v3, v7}, Lr2/l;->Q(Ljava/util/Collection;Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object v7

    new-instance v9, Ljava/util/HashSet;

    invoke-direct {v9}, Ljava/util/HashSet;-><init>()V

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_9
    :goto_9
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_a

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    move-object v12, v11

    check-cast v12, Lcom/ar/music/app/data/Track;

    invoke-virtual {v12}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v9, v12}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_9

    invoke-virtual {v10, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_9

    :cond_a
    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_b

    invoke-static {v6, v10}, LV1/S2;->f(LV1/S2;Ljava/util/List;)V

    :cond_b
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_e

    if-eqz v8, :cond_c

    iget-object v7, v8, Lq2/i;->d:Ljava/lang/Object;

    check-cast v7, Ljava/util/List;

    goto :goto_a

    :cond_c
    move-object v7, v4

    :goto_a
    if-eqz v7, :cond_d

    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_e

    :cond_d
    const/4 v5, 0x0

    :cond_e
    invoke-static {v2}, Lq2/l;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v2

    if-eqz v2, :cond_f

    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_11

    :cond_f
    invoke-static {v0}, Lq2/l;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_10

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    move-object v2, v0

    goto :goto_b

    :cond_10
    move-object v2, v4

    :goto_b
    if-nez v2, :cond_11

    const-string v2, "Could not load fresh music right now."

    :cond_11
    if-eqz v5, :cond_12

    const-string v0, "ready"

    :goto_c
    move-object v10, v0

    goto :goto_d

    :cond_12
    const-string v0, "error"

    goto :goto_c

    :goto_d
    new-instance v0, Ljava/util/ArrayList;

    const/16 v7, 0xa

    invoke-static {v3, v7}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v9

    invoke-direct {v0, v9}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_e
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_13

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lcom/ar/music/app/data/Track;

    invoke-virtual {v9}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_e

    :cond_13
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_14

    iget-object v0, v6, LV1/S2;->m:LT2/Q;

    invoke-virtual {v0}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-object v0, v0, LV1/j4;->Q:LV1/R0;

    iget-object v0, v0, LV1/R0;->b:Ljava/util/List;

    :cond_14
    move-object v11, v0

    if-eqz v8, :cond_16

    iget-object v0, v8, Lq2/i;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_16

    new-instance v3, Ljava/util/ArrayList;

    invoke-static {v0, v7}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v3, v7}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_f
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_15

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/ar/music/app/data/Track;

    invoke-virtual {v7}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_f

    :cond_15
    move-object v12, v3

    goto :goto_10

    :cond_16
    iget-object v0, v6, LV1/S2;->m:LT2/Q;

    invoke-virtual {v0}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-object v0, v0, LV1/j4;->Q:LV1/R0;

    iget-object v0, v0, LV1/R0;->c:Ljava/util/List;

    move-object v12, v0

    :goto_10
    if-eqz v8, :cond_18

    iget-object v0, v8, Lq2/i;->e:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_17

    goto :goto_12

    :cond_17
    :goto_11
    move-object v13, v0

    goto :goto_13

    :cond_18
    :goto_12
    iget-object v0, v6, LV1/S2;->m:LT2/Q;

    invoke-virtual {v0}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-object v0, v0, LV1/j4;->Q:LV1/R0;

    iget-object v0, v0, LV1/R0;->d:Ljava/lang/String;

    goto :goto_11

    :goto_13
    if-eqz v5, :cond_19

    move-object v14, v4

    goto :goto_14

    :cond_19
    move-object v14, v2

    :goto_14
    new-instance v0, LV1/R0;

    move-object v9, v0

    invoke-direct/range {v9 .. v14}, LV1/R0;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V

    iget-object v2, v6, LV1/S2;->m:LT2/Q;

    :cond_1a
    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v3

    move-object v15, v3

    check-cast v15, LV1/j4;

    const/16 v63, 0x0

    const/16 v64, -0x1

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const-wide/16 v47, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const/16 v55, 0x0

    const/16 v56, 0x0

    const/16 v57, 0x0

    const/16 v59, 0x0

    const/16 v60, 0x0

    const/16 v61, 0x0

    const/16 v62, 0x0

    const v65, 0xfbff

    move-object/from16 v58, v0

    invoke-static/range {v15 .. v65}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1a

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0
.end method
