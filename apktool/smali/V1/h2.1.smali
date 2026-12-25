.class public final LV1/h2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT2/g;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LV1/S2;


# direct methods
.method public synthetic constructor <init>(LV1/S2;I)V
    .locals 0

    iput p2, p0, LV1/h2;->d:I

    iput-object p1, p0, LV1/h2;->e:LV1/S2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;
    .locals 70

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    iget v2, v0, LV1/h2;->d:I

    packed-switch v2, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, Lcom/ar/music/app/data/PlaybackSnapshot;

    iget-object v2, v0, LV1/h2;->e:LV1/S2;

    iput-object v1, v2, LV1/S2;->z:Lcom/ar/music/app/data/PlaybackSnapshot;

    const/4 v1, 0x1

    iput-boolean v1, v2, LV1/S2;->y:Z

    invoke-virtual {v2}, LV1/S2;->u()V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, Lcom/ar/music/app/data/LibrarySnapshot;

    iget-object v5, v0, LV1/h2;->e:LV1/S2;

    iget-object v15, v5, LV1/S2;->m:LT2/Q;

    :goto_0
    invoke-virtual {v15}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v14

    move-object v2, v14

    check-cast v2, LV1/j4;

    const/16 v49, 0x0

    const v52, 0xffff

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/16 v16, 0x0

    move-object/from16 v53, v14

    move-object/from16 v14, v16

    move-object/from16 v54, v15

    move-object/from16 v15, v16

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

    const-wide/16 v34, 0x0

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

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v50, 0x0

    const/16 v51, -0x9

    move-object/from16 v55, v5

    move-object v5, v1

    invoke-static/range {v2 .. v52}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v2

    move-object/from16 v4, v53

    move-object/from16 v3, v54

    invoke-virtual {v3, v4, v2}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual/range {v55 .. v55}, LV1/S2;->v()V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :cond_0
    move-object v15, v3

    move-object/from16 v5, v55

    goto :goto_0

    :pswitch_1
    move-object/from16 v2, p1

    check-cast v2, LU1/a;

    iget-object v1, v0, LV1/h2;->e:LV1/S2;

    iget-object v3, v1, LV1/S2;->m:LT2/Q;

    :cond_1
    invoke-virtual {v3}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v1

    move-object v4, v1

    check-cast v4, LV1/j4;

    iget-object v5, v4, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v5}, Lcom/ar/music/app/data/Settings;->getQuality()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v2}, LU1/m;->a(Ljava/lang/String;LU1/a;)LU1/n;

    move-result-object v52

    const/16 v50, 0x0

    const/16 v54, 0x7fff

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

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

    const-wide/16 v36, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v51, 0x0

    const/16 v53, -0x1

    invoke-static/range {v4 .. v54}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v4

    invoke-virtual {v3, v1, v4}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_2
    move-object/from16 v2, p1

    check-cast v2, Ljava/lang/String;

    iget-object v3, v0, LV1/h2;->e:LV1/S2;

    iget-object v4, v3, LV1/S2;->m:LT2/Q;

    const/4 v5, 0x0

    move-object v6, v5

    :cond_2
    invoke-virtual {v4}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, LV1/j4;

    iget-object v9, v8, LV1/j4;->h:Ljava/util/List;

    invoke-interface {v9}, Ljava/util/List;->isEmpty()Z

    move-result v10

    if-eqz v10, :cond_3

    if-nez v2, :cond_6

    iget-object v9, v8, LV1/j4;->i:Ljava/lang/String;

    :goto_1
    move-object v15, v9

    goto :goto_3

    :cond_3
    if-eqz v2, :cond_7

    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    move-result v10

    if-eqz v10, :cond_4

    goto :goto_2

    :cond_4
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :cond_5
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_7

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lcom/ar/music/app/data/UserProfile;

    invoke-virtual {v11}, Lcom/ar/music/app/data/UserProfile;->getId()Ljava/lang/String;

    move-result-object v11

    invoke-static {v11, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_5

    :cond_6
    move-object v15, v2

    goto :goto_3

    :cond_7
    :goto_2
    invoke-static {v9}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lcom/ar/music/app/data/UserProfile;

    if-eqz v9, :cond_8

    invoke-virtual {v9}, Lcom/ar/music/app/data/UserProfile;->getId()Ljava/lang/String;

    move-result-object v9

    goto :goto_1

    :cond_8
    move-object v15, v5

    :goto_3
    invoke-static {v15, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_9

    if-eqz v15, :cond_9

    move-object v6, v15

    :cond_9
    const/16 v55, 0x0

    const v58, 0xffff

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v16, 0x0

    move-object/from16 v59, v15

    move-object/from16 v15, v16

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

    const-wide/16 v40, 0x0

    const/16 v42, 0x0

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

    const/16 v56, 0x0

    const/16 v57, -0x101

    move-object/from16 v16, v59

    invoke-static/range {v8 .. v58}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v8

    invoke-virtual {v4, v7, v8}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_2

    if-eqz v6, :cond_a

    iget-object v2, v3, LV1/S2;->d:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    invoke-virtual {v2, v6, v1}, Lcom/ar/music/app/data/prefs/UserPrefsStore;->saveActiveProfileId(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;

    move-result-object v1

    sget-object v2, Lv2/a;->d:Lv2/a;

    if-ne v1, v2, :cond_a

    goto :goto_4

    :cond_a
    sget-object v1, Lq2/y;->a:Lq2/y;

    :goto_4
    return-object v1

    :pswitch_3
    move-object/from16 v53, p1

    check-cast v53, Ljava/util/List;

    iget-object v10, v0, LV1/h2;->e:LV1/S2;

    iget-object v9, v10, LV1/S2;->m:LT2/Q;

    const/16 v54, 0x0

    move-object/from16 v2, v54

    :goto_5
    invoke-virtual {v9}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v15

    move-object v14, v15

    check-cast v14, LV1/j4;

    iget-object v3, v14, LV1/j4;->i:Ljava/lang/String;

    if-eqz v3, :cond_d

    if-eqz v53, :cond_b

    invoke-interface/range {v53 .. v53}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_b

    goto :goto_6

    :cond_b
    invoke-interface/range {v53 .. v53}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_c
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_d

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ar/music/app/data/UserProfile;

    invoke-virtual {v5}, Lcom/ar/music/app/data/UserProfile;->getId()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_c

    move-object v13, v3

    goto :goto_7

    :cond_d
    :goto_6
    invoke-static/range {v53 .. v53}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ar/music/app/data/UserProfile;

    if-eqz v4, :cond_e

    invoke-virtual {v4}, Lcom/ar/music/app/data/UserProfile;->getId()Ljava/lang/String;

    move-result-object v4

    move-object v13, v4

    goto :goto_7

    :cond_e
    move-object/from16 v13, v54

    :goto_7
    invoke-static {v13, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_f

    move-object v2, v13

    :cond_f
    const/16 v49, 0x0

    const v52, 0xffff

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/16 v16, 0x0

    move-object/from16 v55, v13

    move-object/from16 v13, v16

    move-object/from16 v56, v14

    move-object/from16 v14, v16

    move-object/from16 v60, v15

    move-object/from16 v15, v16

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

    const-wide/16 v34, 0x0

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

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v50, 0x0

    const/16 v51, -0x181

    move-object/from16 v61, v2

    move-object/from16 v2, v56

    move-object/from16 v62, v9

    move-object/from16 v9, v53

    move-object v0, v10

    move-object/from16 v10, v55

    invoke-static/range {v2 .. v52}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v2

    move-object/from16 v4, v60

    move-object/from16 v3, v62

    invoke-virtual {v3, v4, v2}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    move-object/from16 v13, v61

    if-eqz v2, :cond_11

    if-eqz v13, :cond_10

    iget-object v0, v0, LV1/S2;->d:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    invoke-virtual {v0, v13, v1}, Lcom/ar/music/app/data/prefs/UserPrefsStore;->saveActiveProfileId(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lv2/a;->d:Lv2/a;

    if-ne v0, v1, :cond_10

    goto :goto_8

    :cond_10
    sget-object v0, Lq2/y;->a:Lq2/y;

    :goto_8
    return-object v0

    :cond_11
    move-object v10, v0

    move-object v9, v3

    move-object v2, v13

    move-object/from16 v0, p0

    goto/16 :goto_5

    :pswitch_4
    move-object/from16 v0, p1

    check-cast v0, Lcom/ar/music/app/data/Settings;

    move-object/from16 v2, p0

    iget-object v1, v2, LV1/h2;->e:LV1/S2;

    iget-object v3, v1, LV1/S2;->m:LT2/Q;

    invoke-virtual {v3}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LV1/j4;

    iget-boolean v3, v3, LV1/j4;->c:Z

    iget-object v15, v1, LV1/S2;->l:LU1/l;

    iget-object v14, v1, LV1/S2;->m:LT2/Q;

    if-nez v3, :cond_15

    iget-boolean v3, v1, LV1/S2;->A:Z

    const/16 v52, 0x1

    if-nez v3, :cond_12

    invoke-virtual {v0}, Lcom/ar/music/app/data/Settings;->getLaunchAnimation()Z

    move-result v3

    if-eqz v3, :cond_12

    move/from16 v53, v52

    goto :goto_9

    :cond_12
    const/4 v3, 0x0

    move/from16 v53, v3

    :goto_9
    invoke-virtual {v14}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v13

    move-object v12, v13

    check-cast v12, LV1/j4;

    if-eqz v53, :cond_13

    iget v3, v12, LV1/j4;->A:I

    add-int/lit8 v3, v3, 0x1

    :goto_a
    move/from16 v27, v3

    goto :goto_b

    :cond_13
    iget v3, v12, LV1/j4;->A:I

    goto :goto_a

    :goto_b
    invoke-virtual {v0}, Lcom/ar/music/app/data/Settings;->getQuality()Ljava/lang/String;

    move-result-object v3

    iget-object v4, v15, LU1/l;->e:LT2/Q;

    invoke-virtual {v4}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LU1/a;

    invoke-static {v3, v4}, LU1/m;->a(Ljava/lang/String;LU1/a;)LU1/n;

    move-result-object v49

    const/16 v47, 0x0

    const/16 v51, 0x7fff

    const/4 v3, 0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/16 v16, 0x0

    move-object/from16 v25, v12

    move-object/from16 v12, v16

    move-object/from16 v63, v13

    move-object/from16 v13, v16

    move-object/from16 v64, v14

    move-object/from16 v14, v16

    const/16 v16, 0x0

    move-object/from16 v65, v15

    move/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v26, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const-wide/16 v33, 0x0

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

    const/16 v48, 0x0

    const v50, -0x5000008

    move-object/from16 v66, v1

    move-object/from16 v1, v25

    move-object v2, v0

    move/from16 v25, v53

    invoke-static/range {v1 .. v51}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v1

    move-object/from16 v3, v63

    move-object/from16 v2, v64

    invoke-virtual {v2, v3, v1}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_14

    :goto_c
    move-object/from16 v1, v66

    goto/16 :goto_e

    :cond_14
    move-object v14, v2

    move-object/from16 v15, v65

    move-object/from16 v1, v66

    move-object/from16 v2, p0

    goto/16 :goto_9

    :cond_15
    move-object/from16 v66, v1

    move-object v2, v14

    move-object/from16 v65, v15

    :goto_d
    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v52, v1

    check-cast v52, LV1/j4;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Settings;->getQuality()Ljava/lang/String;

    move-result-object v3

    move-object/from16 v15, v65

    iget-object v4, v15, LU1/l;->e:LT2/Q;

    invoke-virtual {v4}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LU1/a;

    invoke-static {v3, v4}, LU1/m;->a(Ljava/lang/String;LU1/a;)LU1/n;

    move-result-object v49

    const/16 v47, 0x0

    const/16 v51, 0x7fff

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v16, 0x0

    move-object/from16 v53, v15

    move/from16 v15, v16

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

    const-wide/16 v33, 0x0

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

    const/16 v48, 0x0

    const/16 v50, -0x3

    move-object/from16 v67, v1

    move-object/from16 v1, v52

    move-object/from16 v68, v2

    move-object v2, v0

    invoke-static/range {v1 .. v51}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v1

    move-object/from16 v3, v67

    move-object/from16 v2, v68

    invoke-virtual {v2, v3, v1}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_16

    goto/16 :goto_c

    :goto_e
    invoke-virtual {v1, v0}, LV1/S2;->i(Lcom/ar/music/app/data/Settings;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :cond_16
    move-object/from16 v65, v53

    goto/16 :goto_d

    :pswitch_5
    move-object/from16 v0, p1

    check-cast v0, Ljava/util/List;

    move-object/from16 v1, p0

    iget-object v2, v1, LV1/h2;->e:LV1/S2;

    iget-object v2, v2, LV1/S2;->m:LT2/Q;

    :cond_17
    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, LV1/j4;

    new-instance v10, Ljava/util/ArrayList;

    const/16 v5, 0xa

    invoke-static {v0, v5}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v10, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_f
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_18

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/ar/music/app/data/db/DownloadEntity;

    invoke-static {v6}, Lcom/ar/music/app/data/db/DbKt;->toModel(Lcom/ar/music/app/data/db/DownloadEntity;)Lcom/ar/music/app/data/DownloadRecord;

    move-result-object v6

    invoke-virtual {v10, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_f

    :cond_18
    const/16 v51, 0x0

    const v54, 0xffff

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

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

    const-wide/16 v36, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v52, 0x0

    const/16 v53, -0x41

    invoke-static/range {v4 .. v54}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_17

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_6
    move-object v1, v0

    move-object/from16 v0, p1

    check-cast v0, Ljava/util/List;

    iget-object v2, v1, LV1/h2;->e:LV1/S2;

    iget-object v2, v2, LV1/S2;->m:LT2/Q;

    :cond_19
    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, LV1/j4;

    new-instance v9, Ljava/util/ArrayList;

    const/16 v5, 0xa

    invoke-static {v0, v5}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v9, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_10
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_1a

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/ar/music/app/data/db/PlaylistEntity;

    invoke-static {v6}, Lcom/ar/music/app/data/db/DbKt;->toModel(Lcom/ar/music/app/data/db/PlaylistEntity;)Lcom/ar/music/app/data/UserPlaylist;

    move-result-object v6

    invoke-virtual {v9, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_10

    :cond_1a
    const/16 v51, 0x0

    const v54, 0xffff

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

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

    const-wide/16 v36, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v52, 0x0

    const/16 v53, -0x21

    invoke-static/range {v4 .. v54}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_19

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_7
    move-object v1, v0

    move-object/from16 v0, p1

    check-cast v0, Ljava/util/List;

    const/16 v2, 0xa

    invoke-static {v0, v2}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-static {v2}, Lr2/x;->n(I)I

    move-result v2

    const/16 v3, 0x10

    if-ge v2, v3, :cond_1b

    move v2, v3

    :cond_1b
    new-instance v7, Ljava/util/LinkedHashMap;

    invoke-direct {v7, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_11
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1c

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ar/music/app/data/db/TrackEntity;

    invoke-virtual {v2}, Lcom/ar/music/app/data/db/TrackEntity;->getId()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2}, Lcom/ar/music/app/data/db/DbKt;->toTrack(Lcom/ar/music/app/data/db/TrackEntity;)Lcom/ar/music/app/data/Track;

    move-result-object v2

    invoke-interface {v7, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_11

    :cond_1c
    iget-object v0, v1, LV1/h2;->e:LV1/S2;

    iget-object v2, v0, LV1/S2;->m:LT2/Q;

    :goto_12
    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v15

    move-object v3, v15

    check-cast v3, LV1/j4;

    const/16 v50, 0x0

    const v53, 0xffff

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v16, 0x0

    move-object/from16 v69, v15

    move-object/from16 v15, v16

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

    const-wide/16 v35, 0x0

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

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v51, 0x0

    const/16 v52, -0x11

    move-object/from16 v54, v7

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    move-object/from16 v4, v69

    invoke-virtual {v2, v4, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1e

    iget-boolean v2, v0, LV1/S2;->x:Z

    if-nez v2, :cond_1d

    const/4 v2, 0x1

    iput-boolean v2, v0, LV1/S2;->x:Z

    invoke-virtual {v0}, LV1/S2;->u()V

    :cond_1d
    invoke-virtual {v0}, LV1/S2;->v()V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :cond_1e
    move-object/from16 v7, v54

    goto/16 :goto_12

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
