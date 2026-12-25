.class public final LV1/x2;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:LV1/S2;

.field public e:Ljava/lang/Object;

.field public f:Lcom/ar/music/app/data/PlaybackSnapshot;

.field public g:I

.field public h:I

.field public final synthetic i:Lcom/ar/music/app/data/ImportedPayload;

.field public final synthetic j:LV1/S2;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/ImportedPayload;LV1/S2;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LV1/x2;->i:Lcom/ar/music/app/data/ImportedPayload;

    iput-object p2, p0, LV1/x2;->j:LV1/S2;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance p1, LV1/x2;

    iget-object v0, p0, LV1/x2;->i:Lcom/ar/music/app/data/ImportedPayload;

    iget-object v1, p0, LV1/x2;->j:LV1/S2;

    invoke-direct {p1, v0, v1, p2}, LV1/x2;-><init>(Lcom/ar/music/app/data/ImportedPayload;LV1/S2;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV1/x2;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV1/x2;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV1/x2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 117

    move-object/from16 v0, p0

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, LV1/x2;->h:I

    iget-object v3, v0, LV1/x2;->i:Lcom/ar/music/app/data/ImportedPayload;

    const/4 v5, 0x0

    const/4 v6, 0x1

    const/4 v9, 0x4

    const/4 v10, 0x3

    const/16 v11, 0xa

    const/4 v12, 0x2

    iget-object v13, v0, LV1/x2;->j:LV1/S2;

    if-eqz v2, :cond_4

    if-eq v2, v6, :cond_3

    if-eq v2, v12, :cond_2

    if-eq v2, v10, :cond_1

    if-ne v2, v9, :cond_0

    iget v1, v0, LV1/x2;->g:I

    iget-object v2, v0, LV1/x2;->f:Lcom/ar/music/app/data/PlaybackSnapshot;

    iget-object v3, v0, LV1/x2;->e:Ljava/lang/Object;

    check-cast v3, Ljava/util/List;

    iget-object v9, v0, LV1/x2;->d:LV1/S2;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_15

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    iget-object v2, v0, LV1/x2;->e:Ljava/lang/Object;

    check-cast v2, Ljava/util/Iterator;

    iget-object v12, v0, LV1/x2;->d:LV1/S2;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move v7, v10

    goto/16 :goto_11

    :cond_2
    iget-object v2, v0, LV1/x2;->e:Ljava/lang/Object;

    check-cast v2, Lcom/ar/music/app/data/ImportedLibrary;

    iget-object v12, v0, LV1/x2;->d:LV1/S2;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_3
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_1

    :cond_4
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    invoke-virtual {v3}, Lcom/ar/music/app/data/ImportedPayload;->getSettings()Lcom/ar/music/app/data/Settings;

    move-result-object v2

    if-eqz v2, :cond_6

    iget-object v15, v13, LV1/S2;->m:LT2/Q;

    :goto_0
    invoke-virtual {v15}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v14

    move-object/from16 v16, v14

    check-cast v16, LV1/j4;

    move-object v9, v14

    move-object/from16 v14, v16

    const/16 v62, 0x0

    const/16 v63, -0x3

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

    const-wide/16 v46, 0x0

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

    const/16 v58, 0x0

    const/16 v59, 0x0

    const/16 v60, 0x0

    const/16 v61, 0x0

    const v64, 0xffff

    move-object v10, v15

    move-object v15, v2

    invoke-static/range {v14 .. v64}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v14

    invoke-virtual {v10, v9, v14}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_5

    invoke-virtual {v13, v2}, LV1/S2;->i(Lcom/ar/music/app/data/Settings;)V

    iput v6, v0, LV1/x2;->h:I

    iget-object v9, v13, LV1/S2;->d:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    invoke-virtual {v9, v2, v0}, Lcom/ar/music/app/data/prefs/UserPrefsStore;->saveSettings(Lcom/ar/music/app/data/Settings;Lu2/d;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_6

    return-object v1

    :cond_5
    move-object v15, v10

    const/4 v9, 0x4

    const/4 v10, 0x3

    goto/16 :goto_0

    :cond_6
    :goto_1
    invoke-virtual {v3}, Lcom/ar/music/app/data/ImportedPayload;->getLibrary()Lcom/ar/music/app/data/ImportedLibrary;

    move-result-object v2

    if-eqz v2, :cond_20

    iget-object v9, v13, LV1/S2;->m:LT2/Q;

    invoke-virtual {v9}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LV1/j4;

    iget-object v9, v9, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    new-instance v10, Lcom/ar/music/app/data/LibrarySnapshot;

    invoke-virtual {v2}, Lcom/ar/music/app/data/ImportedLibrary;->getLikedTrackIds()Ljava/util/List;

    move-result-object v14

    if-nez v14, :cond_7

    invoke-virtual {v9}, Lcom/ar/music/app/data/LibrarySnapshot;->getLikedTrackIds()Ljava/util/List;

    move-result-object v14

    :cond_7
    move-object v15, v14

    invoke-virtual {v2}, Lcom/ar/music/app/data/ImportedLibrary;->getSavedAlbumIds()Ljava/util/List;

    move-result-object v14

    if-nez v14, :cond_8

    invoke-virtual {v9}, Lcom/ar/music/app/data/LibrarySnapshot;->getSavedAlbumIds()Ljava/util/List;

    move-result-object v14

    :cond_8
    move-object/from16 v16, v14

    invoke-virtual {v2}, Lcom/ar/music/app/data/ImportedLibrary;->getFollowedArtistIds()Ljava/util/List;

    move-result-object v14

    if-nez v14, :cond_9

    invoke-virtual {v9}, Lcom/ar/music/app/data/LibrarySnapshot;->getFollowedArtistIds()Ljava/util/List;

    move-result-object v14

    :cond_9
    move-object/from16 v17, v14

    invoke-virtual {v2}, Lcom/ar/music/app/data/ImportedLibrary;->getRecentlyPlayedIds()Ljava/util/List;

    move-result-object v14

    if-nez v14, :cond_a

    invoke-virtual {v9}, Lcom/ar/music/app/data/LibrarySnapshot;->getRecentlyPlayedIds()Ljava/util/List;

    move-result-object v14

    :cond_a
    move-object/from16 v18, v14

    invoke-virtual {v2}, Lcom/ar/music/app/data/ImportedLibrary;->getRecentSearches()Ljava/util/List;

    move-result-object v14

    if-nez v14, :cond_b

    invoke-virtual {v9}, Lcom/ar/music/app/data/LibrarySnapshot;->getRecentSearches()Ljava/util/List;

    move-result-object v9

    move-object/from16 v19, v9

    goto :goto_2

    :cond_b
    move-object/from16 v19, v14

    :goto_2
    move-object v14, v10

    invoke-direct/range {v14 .. v19}, Lcom/ar/music/app/data/LibrarySnapshot;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    :goto_3
    iget-object v9, v13, LV1/S2;->m:LT2/Q;

    invoke-virtual {v9}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v15

    move-object v14, v15

    check-cast v14, LV1/j4;

    const/16 v62, 0x0

    const/16 v63, -0x9

    const/16 v16, 0x0

    move-object v6, v15

    move-object/from16 v15, v16

    const/16 v16, 0x0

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

    const-wide/16 v46, 0x0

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

    const/16 v58, 0x0

    const/16 v59, 0x0

    const/16 v60, 0x0

    const/16 v61, 0x0

    const v64, 0xffff

    move-object/from16 v17, v10

    invoke-static/range {v14 .. v64}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v14

    invoke-virtual {v9, v6, v14}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1f

    iput-object v13, v0, LV1/x2;->d:LV1/S2;

    iput-object v2, v0, LV1/x2;->e:Ljava/lang/Object;

    iput v12, v0, LV1/x2;->h:I

    iget-object v6, v13, LV1/S2;->d:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    invoke-virtual {v6, v10, v0}, Lcom/ar/music/app/data/prefs/UserPrefsStore;->saveLibrary(Lcom/ar/music/app/data/LibrarySnapshot;Lu2/d;)Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v1, :cond_c

    return-object v1

    :cond_c
    move-object v12, v13

    :goto_4
    invoke-virtual {v2}, Lcom/ar/music/app/data/ImportedLibrary;->getUserPlaylists()Ljava/util/List;

    move-result-object v2

    if-eqz v2, :cond_20

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_d

    goto :goto_5

    :cond_d
    const/4 v2, 0x0

    :goto_5
    if-eqz v2, :cond_20

    iget-object v6, v12, LV1/S2;->m:LT2/Q;

    invoke-virtual {v6}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LV1/j4;

    iget-object v6, v6, LV1/j4;->f:Ljava/util/List;

    new-instance v9, Ljava/util/ArrayList;

    invoke-static {v6, v11}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v10

    invoke-direct {v9, v10}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_6
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_e

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/ar/music/app/data/UserPlaylist;

    invoke-virtual {v10}, Lcom/ar/music/app/data/UserPlaylist;->getId()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_e
    invoke-static {v9}, Lr2/l;->b0(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v6

    iget-object v9, v12, LV1/S2;->m:LT2/Q;

    invoke-virtual {v9}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LV1/j4;

    iget-object v10, v10, LV1/j4;->f:Ljava/util/List;

    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v10

    new-instance v14, Ljava/util/ArrayList;

    invoke-static {v2, v11}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v15

    invoke-direct {v14, v15}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    move v15, v5

    :goto_7
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_1a

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    add-int/lit8 v17, v15, 0x1

    if-ltz v15, :cond_19

    check-cast v16, Lcom/ar/music/app/data/ImportedPlaylist;

    move-object/from16 v19, v12

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v11

    const/16 v4, 0x24

    invoke-static {v4}, Lp3/d;->q(I)V

    invoke-static {v11, v12, v4}, Ljava/lang/Long;->toString(JI)Ljava/lang/String;

    move-result-object v4

    const-string v11, "toString(...)"

    invoke-static {v11, v4}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v11, Ljava/lang/StringBuilder;

    const-string v12, "up-import-"

    invoke-direct {v11, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "-"

    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v22

    invoke-virtual/range {v16 .. v16}, Lcom/ar/music/app/data/ImportedPlaylist;->getName()Ljava/lang/String;

    move-result-object v4

    const/16 v11, 0x2a

    invoke-static {v11, v4}, LN2/o;->a1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v23

    invoke-virtual/range {v16 .. v16}, Lcom/ar/music/app/data/ImportedPlaylist;->getDescription()Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_f

    const-string v4, "Personal playlist"

    :cond_f
    move-object/from16 v24, v4

    invoke-virtual/range {v16 .. v16}, Lcom/ar/music/app/data/ImportedPlaylist;->getTrackIds()Ljava/util/List;

    move-result-object v4

    if-nez v4, :cond_10

    sget-object v4, Lr2/t;->d:Lr2/t;

    :cond_10
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_11
    :goto_8
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_13

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    move-object v7, v12

    check-cast v7, Ljava/lang/String;

    const-string v8, "ytm-"

    invoke-static {v7, v5, v8}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v8

    if-nez v8, :cond_12

    invoke-static {v7}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v7

    if-nez v7, :cond_11

    :cond_12
    invoke-virtual {v11, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_8

    :cond_13
    invoke-static {}, Lcom/ar/music/app/data/ModelsKt;->getPALETTES()Ljava/util/List;

    move-result-object v4

    add-int/2addr v15, v10

    invoke-static {}, Lcom/ar/music/app/data/ModelsKt;->getPALETTES()Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v7

    rem-int/2addr v15, v7

    invoke-interface {v4, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ar/music/app/data/Palette;

    invoke-virtual {v4}, Lcom/ar/music/app/data/Palette;->getKey()Ljava/lang/String;

    move-result-object v26

    invoke-virtual/range {v16 .. v16}, Lcom/ar/music/app/data/ImportedPlaylist;->getArtStyle()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_16

    invoke-static {}, Lcom/ar/music/app/data/ModelsKt;->getART_STYLES()Ljava/util/List;

    move-result-object v7

    invoke-interface {v7, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_14

    goto :goto_9

    :cond_14
    const/4 v4, 0x0

    :goto_9
    if-nez v4, :cond_15

    goto :goto_b

    :cond_15
    :goto_a
    move-object/from16 v27, v4

    goto :goto_c

    :cond_16
    :goto_b
    const-string v4, "ripple"

    goto :goto_a

    :goto_c
    invoke-virtual/range {v16 .. v16}, Lcom/ar/music/app/data/ImportedPlaylist;->getCreatedAt()J

    move-result-wide v7

    new-instance v4, Ljava/lang/Long;

    invoke-direct {v4, v7, v8}, Ljava/lang/Long;-><init>(J)V

    invoke-virtual {v4}, Ljava/lang/Number;->longValue()J

    move-result-wide v7

    const-wide/16 v15, 0x0

    cmp-long v7, v7, v15

    if-lez v7, :cond_17

    goto :goto_d

    :cond_17
    const/4 v4, 0x0

    :goto_d
    if-eqz v4, :cond_18

    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    move-result-wide v7

    :goto_e
    move-wide/from16 v28, v7

    goto :goto_f

    :cond_18
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    goto :goto_e

    :goto_f
    new-instance v4, Lcom/ar/music/app/data/UserPlaylist;

    move-object/from16 v21, v4

    move-object/from16 v25, v11

    invoke-direct/range {v21 .. v29}, Lcom/ar/music/app/data/UserPlaylist;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;J)V

    invoke-virtual {v14, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move/from16 v15, v17

    move-object/from16 v12, v19

    const/16 v11, 0xa

    goto/16 :goto_7

    :cond_19
    invoke-static {}, Lr2/m;->x()V

    const/4 v1, 0x0

    throw v1

    :cond_1a
    move-object/from16 v19, v12

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v14}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_1b
    :goto_10
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1c

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, Lcom/ar/music/app/data/UserPlaylist;

    invoke-virtual {v8}, Lcom/ar/music/app/data/UserPlaylist;->getName()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v10

    if-nez v10, :cond_1b

    invoke-virtual {v8}, Lcom/ar/music/app/data/UserPlaylist;->getId()Ljava/lang/String;

    move-result-object v8

    invoke-interface {v6, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_1b

    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_10

    :cond_1c
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_20

    :cond_1d
    invoke-virtual {v9}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v4

    move-object v6, v4

    check-cast v6, LV1/j4;

    iget-object v7, v6, LV1/j4;->f:Ljava/util/List;

    invoke-static {v2, v7}, Lr2/l;->Q(Ljava/util/Collection;Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object v70

    const/16 v113, 0x0

    const/16 v114, -0x21

    const/16 v66, 0x0

    const/16 v67, 0x0

    const/16 v68, 0x0

    const/16 v69, 0x0

    const/16 v71, 0x0

    const/16 v72, 0x0

    const/16 v73, 0x0

    const/16 v74, 0x0

    const/16 v75, 0x0

    const/16 v76, 0x0

    const/16 v77, 0x0

    const/16 v78, 0x0

    const/16 v79, 0x0

    const/16 v80, 0x0

    const/16 v81, 0x0

    const/16 v82, 0x0

    const/16 v83, 0x0

    const/16 v84, 0x0

    const/16 v85, 0x0

    const/16 v86, 0x0

    const/16 v87, 0x0

    const/16 v88, 0x0

    const/16 v89, 0x0

    const/16 v90, 0x0

    const/16 v91, 0x0

    const/16 v92, 0x0

    const/16 v93, 0x0

    const/16 v94, 0x0

    const/16 v95, 0x0

    const/16 v96, 0x0

    const-wide/16 v97, 0x0

    const/16 v99, 0x0

    const/16 v100, 0x0

    const/16 v101, 0x0

    const/16 v102, 0x0

    const/16 v103, 0x0

    const/16 v104, 0x0

    const/16 v105, 0x0

    const/16 v106, 0x0

    const/16 v107, 0x0

    const/16 v108, 0x0

    const/16 v109, 0x0

    const/16 v110, 0x0

    const/16 v111, 0x0

    const/16 v112, 0x0

    const v115, 0xffff

    move-object/from16 v65, v6

    invoke-static/range {v65 .. v115}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v6

    invoke-virtual {v9, v4, v6}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1d

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    move-object/from16 v12, v19

    :cond_1e
    :goto_11
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_20

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ar/music/app/data/UserPlaylist;

    iget-object v6, v12, LV1/S2;->f:Lcom/ar/music/app/data/db/PlaylistDao;

    invoke-static {v4}, Lcom/ar/music/app/data/db/DbKt;->toEntity(Lcom/ar/music/app/data/UserPlaylist;)Lcom/ar/music/app/data/db/PlaylistEntity;

    move-result-object v4

    iput-object v12, v0, LV1/x2;->d:LV1/S2;

    iput-object v2, v0, LV1/x2;->e:Ljava/lang/Object;

    const/4 v7, 0x3

    iput v7, v0, LV1/x2;->h:I

    invoke-interface {v6, v4, v0}, Lcom/ar/music/app/data/db/PlaylistDao;->upsert(Lcom/ar/music/app/data/db/PlaylistEntity;Lu2/d;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v1, :cond_1e

    return-object v1

    :cond_1f
    const/4 v6, 0x1

    goto/16 :goto_3

    :cond_20
    invoke-virtual {v3}, Lcom/ar/music/app/data/ImportedPayload;->getQueue()Lcom/ar/music/app/data/ImportedQueue;

    move-result-object v2

    if-eqz v2, :cond_2a

    invoke-virtual {v2}, Lcom/ar/music/app/data/ImportedQueue;->getTrackIds()Ljava/util/List;

    move-result-object v2

    if-eqz v2, :cond_2a

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_21

    goto :goto_12

    :cond_21
    const/4 v2, 0x0

    :goto_12
    if-eqz v2, :cond_2a

    invoke-virtual {v3}, Lcom/ar/music/app/data/ImportedPayload;->getQueue()Lcom/ar/music/app/data/ImportedQueue;

    move-result-object v4

    invoke-virtual {v4}, Lcom/ar/music/app/data/ImportedQueue;->getIndex()I

    move-result v4

    invoke-static {v2}, Lr2/m;->t(Ljava/util/List;)I

    move-result v6

    invoke-static {v4, v5, v6}, LE1/b;->C(III)I

    move-result v4

    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v24, v6

    check-cast v24, Ljava/lang/String;

    invoke-virtual {v3}, Lcom/ar/music/app/data/ImportedPayload;->getQueue()Lcom/ar/music/app/data/ImportedQueue;

    move-result-object v6

    invoke-virtual {v6}, Lcom/ar/music/app/data/ImportedQueue;->getShuffle()Z

    move-result v25

    invoke-virtual {v3}, Lcom/ar/music/app/data/ImportedPayload;->getQueue()Lcom/ar/music/app/data/ImportedQueue;

    move-result-object v3

    invoke-virtual {v3}, Lcom/ar/music/app/data/ImportedQueue;->getRepeat()Ljava/lang/String;

    move-result-object v3

    const-string v6, "off"

    const-string v7, "all"

    const-string v8, "one"

    filled-new-array {v6, v7, v8}, [Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lr2/A;->p([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v7

    invoke-interface {v7, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_22

    goto :goto_13

    :cond_22
    const/4 v3, 0x0

    :goto_13
    if-nez v3, :cond_23

    move-object/from16 v26, v6

    goto :goto_14

    :cond_23
    move-object/from16 v26, v3

    :goto_14
    new-instance v3, Lcom/ar/music/app/data/PlaybackSnapshot;

    const/16 v27, 0x0

    const-string v28, "normal"

    move-object/from16 v21, v3

    move-object/from16 v22, v2

    move/from16 v23, v4

    invoke-direct/range {v21 .. v28}, Lcom/ar/music/app/data/PlaybackSnapshot;-><init>(Ljava/util/List;ILjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;)V

    iget-object v6, v13, LV1/S2;->d:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    iput-object v13, v0, LV1/x2;->d:LV1/S2;

    iput-object v2, v0, LV1/x2;->e:Ljava/lang/Object;

    iput-object v3, v0, LV1/x2;->f:Lcom/ar/music/app/data/PlaybackSnapshot;

    iput v4, v0, LV1/x2;->g:I

    const/4 v7, 0x4

    iput v7, v0, LV1/x2;->h:I

    invoke-virtual {v6, v3, v0}, Lcom/ar/music/app/data/prefs/UserPrefsStore;->savePlayback(Lcom/ar/music/app/data/PlaybackSnapshot;Lu2/d;)Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v1, :cond_24

    return-object v1

    :cond_24
    move v1, v4

    move-object v9, v13

    move-object/from16 v116, v3

    move-object v3, v2

    move-object/from16 v2, v116

    :goto_15
    if-eqz v3, :cond_26

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_26

    :cond_25
    const/4 v6, 0x1

    goto :goto_16

    :cond_26
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_27
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_25

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    iget-object v7, v9, LV1/S2;->m:LT2/Q;

    invoke-virtual {v7}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LV1/j4;

    iget-object v7, v7, LV1/j4;->e:Ljava/util/Map;

    invoke-interface {v7, v6}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_27

    move v6, v5

    :goto_16
    iget-object v4, v9, LV1/S2;->u:Landroidx/media3/session/MediaController;

    if-eqz v6, :cond_2a

    if-eqz v4, :cond_2a

    new-instance v6, Ljava/util/ArrayList;

    const/16 v7, 0xa

    invoke-static {v3, v7}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_17
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    iget-object v10, v9, LV1/S2;->m:LT2/Q;

    if-eqz v8, :cond_28

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-virtual {v10}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LV1/j4;

    iget-object v10, v10, LV1/j4;->e:Ljava/util/Map;

    invoke-static {v8, v10}, Lr2/x;->l(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/ar/music/app/data/Track;

    invoke-virtual {v9, v8}, LV1/S2;->j(Lcom/ar/music/app/data/Track;)Landroidx/media3/common/MediaItem;

    move-result-object v8

    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_17

    :cond_28
    invoke-virtual {v10}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v7

    move-object/from16 v65, v7

    check-cast v65, LV1/j4;

    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    move-object/from16 v95, v8

    check-cast v95, Ljava/lang/String;

    invoke-virtual {v2}, Lcom/ar/music/app/data/PlaybackSnapshot;->getShuffle()Z

    move-result v101

    invoke-virtual {v2}, Lcom/ar/music/app/data/PlaybackSnapshot;->getRepeat()Ljava/lang/String;

    move-result-object v102

    invoke-virtual {v10}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LV1/j4;

    iget-object v8, v8, LV1/j4;->e:Ljava/util/Map;

    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    invoke-interface {v8, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/ar/music/app/data/Track;

    if-eqz v8, :cond_29

    invoke-virtual {v8}, Lcom/ar/music/app/data/Track;->getDurationSec()I

    move-result v8

    goto :goto_18

    :cond_29
    move v8, v5

    :goto_18
    int-to-double v11, v8

    const/16 v113, 0x0

    const v114, 0x3fffffff    # 1.9999999f

    const/16 v66, 0x0

    const/16 v67, 0x0

    const/16 v68, 0x0

    const/16 v69, 0x0

    const/16 v70, 0x0

    const/16 v71, 0x0

    const/16 v72, 0x0

    const/16 v73, 0x0

    const/16 v74, 0x0

    const/16 v75, 0x0

    const/16 v76, 0x0

    const/16 v77, 0x0

    const/16 v78, 0x0

    const/16 v79, 0x0

    const/16 v80, 0x0

    const/16 v81, 0x0

    const/16 v82, 0x0

    const/16 v83, 0x0

    const/16 v84, 0x0

    const/16 v85, 0x0

    const/16 v86, 0x0

    const/16 v87, 0x0

    const/16 v88, 0x0

    const/16 v89, 0x0

    const/16 v90, 0x0

    const/16 v91, 0x0

    const/16 v92, 0x0

    const/16 v93, 0x0

    const/16 v94, 0x0

    const/16 v96, 0x0

    const/16 v103, 0x0

    const-string v104, "normal"

    const/16 v105, 0x0

    const/16 v106, 0x0

    const/16 v107, 0x0

    const/16 v108, 0x0

    const/16 v109, 0x0

    const/16 v110, 0x0

    const/16 v111, 0x0

    const/16 v112, 0x0

    const v115, 0xff80

    move-wide/from16 v97, v11

    move-object/from16 v99, v3

    move/from16 v100, v1

    invoke-static/range {v65 .. v115}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v8

    invoke-virtual {v10, v7, v8}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_28

    new-instance v3, LV1/X2;

    invoke-direct {v3}, LV1/X2;-><init>()V

    iget-object v7, v9, LV1/S2;->o:LT2/Q;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v8, 0x0

    invoke-virtual {v7, v8, v3}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    const-wide/16 v11, 0x0

    invoke-virtual {v4, v6, v1, v11, v12}, Landroidx/media3/session/MediaController;->setMediaItems(Ljava/util/List;IJ)V

    invoke-virtual {v4}, Landroidx/media3/session/MediaController;->prepare()V

    invoke-virtual {v4, v5}, Landroidx/media3/session/MediaController;->setPlayWhenReady(Z)V

    invoke-virtual {v2}, Lcom/ar/music/app/data/PlaybackSnapshot;->getShuffle()Z

    move-result v1

    invoke-virtual {v4, v1}, Landroidx/media3/session/MediaController;->setShuffleModeEnabled(Z)V

    invoke-virtual {v2}, Lcom/ar/music/app/data/PlaybackSnapshot;->getRepeat()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LV1/S2;->P(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {v4, v1}, Landroidx/media3/session/MediaController;->setRepeatMode(I)V

    :cond_2a
    const-string v1, "Library imported from export"

    const-string v2, "success"

    invoke-virtual {v13, v1, v2}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
