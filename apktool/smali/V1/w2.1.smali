.class public final LV1/w2;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:Lcom/ar/music/app/data/UserProfile;

.field public e:I

.field public final synthetic f:LV1/S2;

.field public final synthetic g:Ljava/lang/String;


# direct methods
.method public constructor <init>(LV1/S2;Ljava/lang/String;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LV1/w2;->f:LV1/S2;

    iput-object p2, p0, LV1/w2;->g:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance p1, LV1/w2;

    iget-object v0, p0, LV1/w2;->f:LV1/S2;

    iget-object v1, p0, LV1/w2;->g:Ljava/lang/String;

    invoke-direct {p1, v0, v1, p2}, LV1/w2;-><init>(LV1/S2;Ljava/lang/String;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV1/w2;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV1/w2;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV1/w2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 61

    move-object/from16 v0, p0

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, LV1/w2;->e:I

    sget-object v3, Lq2/y;->a:Lq2/y;

    iget-object v4, v0, LV1/w2;->g:Ljava/lang/String;

    const/4 v5, 0x1

    const/4 v6, 0x2

    const/4 v7, 0x0

    iget-object v8, v0, LV1/w2;->f:LV1/S2;

    if-eqz v2, :cond_2

    if-eq v2, v5, :cond_1

    if-ne v2, v6, :cond_0

    iget-object v1, v0, LV1/w2;->d:Lcom/ar/music/app/data/UserProfile;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    iget-object v2, v0, LV1/w2;->d:Lcom/ar/music/app/data/UserProfile;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object v2, v8, LV1/S2;->m:LT2/Q;

    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV1/j4;

    iget-object v2, v2, LV1/j4;->h:Ljava/util/List;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_4

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    move-object v10, v9

    check-cast v10, Lcom/ar/music/app/data/UserProfile;

    invoke-virtual {v10}, Lcom/ar/music/app/data/UserProfile;->getId()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_3

    goto :goto_0

    :cond_4
    move-object v9, v7

    :goto_0
    check-cast v9, Lcom/ar/music/app/data/UserProfile;

    if-nez v9, :cond_5

    return-object v3

    :cond_5
    iput-object v9, v0, LV1/w2;->d:Lcom/ar/music/app/data/UserProfile;

    iput v5, v0, LV1/w2;->e:I

    iget-object v2, v8, LV1/S2;->k:Lcom/ar/music/app/data/ProfileRepository;

    invoke-virtual {v2, v4, v0}, Lcom/ar/music/app/data/ProfileRepository;->delete(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_6

    return-object v1

    :cond_6
    move-object v2, v9

    :goto_1
    iget-object v5, v8, LV1/S2;->m:LT2/Q;

    :cond_7
    invoke-virtual {v5}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v9

    move-object v10, v9

    check-cast v10, LV1/j4;

    iget-object v11, v10, LV1/j4;->h:Ljava/util/List;

    new-instance v15, Ljava/util/ArrayList;

    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :cond_8
    :goto_2
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_9

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    move-object v13, v12

    check-cast v13, Lcom/ar/music/app/data/UserProfile;

    invoke-virtual {v13}, Lcom/ar/music/app/data/UserProfile;->getId()Ljava/lang/String;

    move-result-object v13

    invoke-static {v13, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_8

    invoke-virtual {v15, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_9
    iget-object v11, v10, LV1/j4;->i:Ljava/lang/String;

    invoke-static {v11, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_a

    invoke-static {v15}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lcom/ar/music/app/data/UserProfile;

    if-eqz v11, :cond_b

    invoke-virtual {v11}, Lcom/ar/music/app/data/UserProfile;->getId()Ljava/lang/String;

    move-result-object v11

    :cond_a
    move-object v14, v11

    goto :goto_3

    :cond_b
    move-object v14, v7

    :goto_3
    const/16 v58, 0x0

    const/16 v59, -0x181

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/16 v16, 0x0

    move-object/from16 p1, v14

    move-object/from16 v14, v16

    move-object/from16 v17, v15

    move-object/from16 v15, v16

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

    const-wide/16 v42, 0x0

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

    const v60, 0xffff

    move-object/from16 v18, p1

    invoke-static/range {v10 .. v60}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v10

    invoke-virtual {v5, v9, v10}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_7

    iput-object v2, v0, LV1/w2;->d:Lcom/ar/music/app/data/UserProfile;

    iput v6, v0, LV1/w2;->e:I

    iget-object v4, v8, LV1/S2;->d:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    move-object/from16 v11, p1

    invoke-virtual {v4, v11, v0}, Lcom/ar/music/app/data/prefs/UserPrefsStore;->saveActiveProfileId(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v1, :cond_c

    return-object v1

    :cond_c
    move-object v1, v2

    :goto_4
    invoke-virtual {v1}, Lcom/ar/music/app/data/UserProfile;->getUsername()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "Deleted @"

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " from this device"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "default"

    invoke-virtual {v8, v1, v2}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    return-object v3
.end method
