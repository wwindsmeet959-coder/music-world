.class public final LV1/I2;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:Ljava/util/List;

.field public e:I

.field public final synthetic f:LV1/S2;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:I

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(LV1/S2;Ljava/lang/String;ILjava/lang/String;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LV1/I2;->f:LV1/S2;

    iput-object p2, p0, LV1/I2;->g:Ljava/lang/String;

    iput p3, p0, LV1/I2;->h:I

    iput-object p4, p0, LV1/I2;->i:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 6

    new-instance p1, LV1/I2;

    iget v3, p0, LV1/I2;->h:I

    iget-object v4, p0, LV1/I2;->i:Ljava/lang/String;

    iget-object v1, p0, LV1/I2;->f:LV1/S2;

    iget-object v2, p0, LV1/I2;->g:Ljava/lang/String;

    move-object v0, p1

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LV1/I2;-><init>(LV1/S2;Ljava/lang/String;ILjava/lang/String;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV1/I2;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV1/I2;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV1/I2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 60

    move-object/from16 v1, p0

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v2, v1, LV1/I2;->e:I

    sget-object v3, Lq2/y;->a:Lq2/y;

    iget-object v4, v1, LV1/I2;->i:Ljava/lang/String;

    const/4 v5, 0x2

    const/4 v6, 0x1

    iget v7, v1, LV1/I2;->h:I

    iget-object v8, v1, LV1/I2;->f:LV1/S2;

    if-eqz v2, :cond_2

    if-eq v2, v6, :cond_1

    if-ne v2, v5, :cond_0

    iget-object v0, v1, LV1/I2;->d:Ljava/util/List;

    :try_start_0
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    goto/16 :goto_3

    :catch_1
    move-exception v0

    goto/16 :goto_5

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :try_start_1
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    move-object/from16 v2, p1

    goto :goto_0

    :cond_2
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    :try_start_2
    iget-object v2, v8, LV1/S2;->c:Lcom/ar/music/app/data/remote/ArApi;

    iget-object v9, v1, LV1/I2;->g:Ljava/lang/String;

    iput v6, v1, LV1/I2;->e:I

    const/16 v6, 0x18

    invoke-virtual {v2, v9, v6, v1}, Lcom/ar/music/app/data/remote/ArApi;->search(Ljava/lang/String;ILu2/d;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    check-cast v2, Ljava/util/List;

    iget v6, v8, LV1/S2;->K:I

    if-eq v7, v6, :cond_4

    return-object v3

    :cond_4
    iput-object v2, v1, LV1/I2;->d:Ljava/util/List;

    iput v5, v1, LV1/I2;->e:I

    invoke-static {v8, v2, v1}, LV1/S2;->g(LV1/S2;Ljava/util/List;Lw2/i;)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v0, :cond_5

    return-object v0

    :cond_5
    move-object v0, v2

    :goto_1
    iget v2, v8, LV1/S2;->K:I

    if-eq v7, v2, :cond_6

    return-object v3

    :cond_6
    iget-object v2, v8, LV1/S2;->m:LT2/Q;

    :cond_7
    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v5

    move-object v9, v5

    check-cast v9, LV1/j4;

    const-string v6, "ready"

    new-instance v10, Ljava/util/ArrayList;

    const/16 v11, 0xa

    invoke-static {v0, v11}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v11

    invoke-direct {v10, v11}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :goto_2
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_8

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lcom/ar/music/app/data/Track;

    invoke-virtual {v12}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v10, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_8
    invoke-static {v10}, Lr2/l;->E(Ljava/util/List;)Ljava/util/List;

    move-result-object v10

    new-instance v11, LV1/W3;

    const/4 v12, 0x0

    invoke-direct {v11, v4, v6, v12, v10}, LV1/W3;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    const v59, 0xefff

    const/4 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v30, 0x0

    const/16 v32, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const-wide/16 v41, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v46, 0x0

    const/16 v48, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    const/4 v6, 0x0

    move-object/from16 v54, v11

    move v11, v6

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v31, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v37, 0x0

    const/16 v40, 0x0

    const/16 v45, 0x0

    const/16 v47, 0x0

    const/16 v49, 0x0

    const/16 v55, 0x0

    const/16 v56, 0x0

    const/16 v57, 0x0

    const/16 v58, -0x1

    invoke-static/range {v9 .. v59}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v6

    invoke-virtual {v2, v5, v6}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    if-eqz v5, :cond_7

    goto/16 :goto_4

    :goto_3
    iget v2, v8, LV1/S2;->K:I

    if-eq v7, v2, :cond_9

    return-object v3

    :cond_9
    iget-object v2, v8, LV1/S2;->m:LT2/Q;

    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v5

    move-object v9, v5

    check-cast v9, LV1/j4;

    new-instance v6, LV1/W3;

    sget-object v7, Lr2/t;->d:Lr2/t;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v10

    if-nez v10, :cond_a

    const-string v10, "AR Stream could not be reached right now."

    :cond_a
    const-string v11, "error"

    invoke-direct {v6, v4, v11, v10, v7}, LV1/W3;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    const/16 v57, 0x0

    const/16 v58, -0x1

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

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

    const-wide/16 v41, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    const/16 v55, 0x0

    const/16 v56, 0x0

    const v59, 0xefff

    move-object/from16 v54, v6

    invoke-static/range {v9 .. v59}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v6

    invoke-virtual {v2, v5, v6}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_9

    :goto_4
    return-object v3

    :goto_5
    throw v0
.end method
