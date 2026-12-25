.class public final LV1/P2;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:LV1/S2;

.field public final synthetic f:Lcom/ar/music/app/data/Track;

.field public final synthetic g:Ljava/lang/String;


# direct methods
.method public constructor <init>(LV1/S2;Lcom/ar/music/app/data/Track;Ljava/lang/String;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LV1/P2;->e:LV1/S2;

    iput-object p2, p0, LV1/P2;->f:Lcom/ar/music/app/data/Track;

    iput-object p3, p0, LV1/P2;->g:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance p1, LV1/P2;

    iget-object v0, p0, LV1/P2;->f:Lcom/ar/music/app/data/Track;

    iget-object v1, p0, LV1/P2;->g:Ljava/lang/String;

    iget-object v2, p0, LV1/P2;->e:LV1/S2;

    invoke-direct {p1, v2, v0, v1, p2}, LV1/P2;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;Ljava/lang/String;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV1/P2;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV1/P2;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV1/P2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 60

    move-object/from16 v1, p0

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v2, v1, LV1/P2;->d:I

    sget-object v3, Lr2/u;->d:Lr2/u;

    const-string v4, "<this>"

    const/4 v5, 0x1

    iget-object v6, v1, LV1/P2;->g:Ljava/lang/String;

    iget-object v7, v1, LV1/P2;->e:LV1/S2;

    if-eqz v2, :cond_1

    if-ne v2, v5, :cond_0

    :try_start_0
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    move-object/from16 v2, p1

    goto :goto_0

    :catch_0
    move-exception v0

    goto/16 :goto_3

    :catch_1
    move-exception v0

    goto/16 :goto_7

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    :try_start_1
    iget-object v2, v7, LV1/S2;->h:Lcom/ar/music/app/playback/OfflineDownloadManager;

    iget-object v8, v1, LV1/P2;->f:Lcom/ar/music/app/data/Track;

    new-instance v9, LR2/c;

    const/4 v10, 0x5

    invoke-direct {v9, v7, v6, v10}, LR2/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    iput v5, v1, LV1/P2;->d:I

    invoke-virtual {v2, v8, v9, v1}, Lcom/ar/music/app/playback/OfflineDownloadManager;->download(Lcom/ar/music/app/data/Track;LD2/c;Lu2/d;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    check-cast v2, Lcom/ar/music/app/data/DownloadRecord;

    iget-object v0, v7, LV1/S2;->m:LT2/Q;

    :cond_3
    invoke-virtual {v0}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v8

    move-object v9, v8

    check-cast v9, LV1/j4;

    iget-object v10, v9, LV1/j4;->j:Ljava/util/Set;

    invoke-static {v10, v6}, Lr2/A;->o(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    move-result-object v18

    iget-object v10, v9, LV1/j4;->k:Ljava/util/Map;

    invoke-static {v4, v10}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v10}, Lr2/x;->t(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v10

    invoke-interface {v10, v6}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v10}, Ljava/util/Map;->size()I

    move-result v11

    if-eqz v11, :cond_5

    if-eq v11, v5, :cond_4

    :goto_1
    move-object/from16 v19, v10

    goto :goto_2

    :cond_4
    invoke-static {v10}, Lr2/x;->u(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v10

    goto :goto_1

    :cond_5
    move-object/from16 v19, v3

    :goto_2
    const v59, 0xffff

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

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

    const/16 v54, 0x0

    const/16 v55, 0x0

    const/16 v56, 0x0

    const/16 v57, 0x0

    const/16 v58, -0x601

    invoke-static/range {v9 .. v59}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v9

    invoke-virtual {v0, v8, v9}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_3

    invoke-virtual {v2}, Lcom/ar/music/app/data/DownloadRecord;->getQuality()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_6

    const-string v0, "High quality"

    :cond_6
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "Downloaded \u00b7 "

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "success"

    invoke-virtual {v7, v0, v2}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto/16 :goto_6

    :goto_3
    iget-object v2, v7, LV1/S2;->m:LT2/Q;

    :cond_7
    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v8

    move-object v9, v8

    check-cast v9, LV1/j4;

    iget-object v10, v9, LV1/j4;->j:Ljava/util/Set;

    invoke-static {v10, v6}, Lr2/A;->o(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    move-result-object v18

    iget-object v10, v9, LV1/j4;->k:Ljava/util/Map;

    invoke-static {v4, v10}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v10}, Lr2/x;->t(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v10

    invoke-interface {v10, v6}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v10}, Ljava/util/Map;->size()I

    move-result v11

    if-eqz v11, :cond_9

    if-eq v11, v5, :cond_8

    :goto_4
    move-object/from16 v19, v10

    goto :goto_5

    :cond_8
    invoke-static {v10}, Lr2/x;->u(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v10

    goto :goto_4

    :cond_9
    move-object/from16 v19, v3

    :goto_5
    const/16 v57, 0x0

    const/16 v58, -0x601

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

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

    const/16 v54, 0x0

    const/16 v55, 0x0

    const/16 v56, 0x0

    const v59, 0xffff

    invoke-static/range {v9 .. v59}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v9

    invoke-virtual {v2, v8, v9}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_7

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_a

    const-string v0, "Download failed. Please try again."

    :cond_a
    const-string v2, "warning"

    invoke-virtual {v7, v0, v2}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    :goto_6
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :goto_7
    throw v0
.end method
