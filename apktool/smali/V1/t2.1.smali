.class public final LV1/t2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/common/Player$Listener;


# instance fields
.field public final synthetic d:LV1/S2;


# direct methods
.method public constructor <init>(LV1/S2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/t2;->d:LV1/S2;

    return-void
.end method


# virtual methods
.method public final onIsPlayingChanged(Z)V
    .locals 54

    move-object/from16 v0, p0

    iget-object v1, v0, LV1/t2;->d:LV1/S2;

    iget-object v1, v1, LV1/S2;->m:LT2/Q;

    :cond_0
    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LV1/j4;

    const/16 v51, 0x0

    const v52, 0x7fffffff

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

    const/16 v50, 0x0

    const v53, 0xffff

    move/from16 v34, p1

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    return-void
.end method

.method public final onMediaItemTransition(Landroidx/media3/common/MediaItem;I)V
    .locals 71

    move-object/from16 v0, p1

    move-object/from16 v1, p0

    iget-object v2, v1, LV1/t2;->d:LV1/S2;

    iget-object v3, v2, LV1/S2;->u:Landroidx/media3/session/MediaController;

    if-nez v3, :cond_0

    goto/16 :goto_d

    :cond_0
    if-eqz v0, :cond_12

    iget-object v0, v0, Landroidx/media3/common/MediaItem;->mediaId:Ljava/lang/String;

    if-nez v0, :cond_1

    goto/16 :goto_d

    :cond_1
    iget-object v15, v2, LV1/S2;->m:LT2/Q;

    invoke-virtual {v15}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LV1/j4;

    invoke-virtual {v3}, Landroidx/media3/session/MediaController;->getCurrentMediaItemIndex()I

    move-result v5

    const/4 v14, 0x0

    if-gez v5, :cond_2

    move v13, v14

    goto :goto_0

    :cond_2
    move v13, v5

    :goto_0
    new-instance v12, Ljava/util/ArrayList;

    invoke-virtual {v3}, Landroidx/media3/session/MediaController;->getMediaItemCount()I

    move-result v5

    invoke-direct {v12, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v3}, Landroidx/media3/session/MediaController;->getMediaItemCount()I

    move-result v5

    move v6, v14

    :goto_1
    if-ge v6, v5, :cond_3

    invoke-virtual {v3, v6}, Landroidx/media3/session/MediaController;->getMediaItemAt(I)Landroidx/media3/common/MediaItem;

    move-result-object v7

    iget-object v7, v7, Landroidx/media3/common/MediaItem;->mediaId:Ljava/lang/String;

    invoke-virtual {v12, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_3
    invoke-virtual {v15}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LV1/j4;

    iget-object v5, v5, LV1/j4;->e:Ljava/util/Map;

    invoke-interface {v5, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    move-object v11, v5

    check-cast v11, Lcom/ar/music/app/data/Track;

    invoke-virtual {v3}, Landroidx/media3/session/MediaController;->getDuration()J

    move-result-wide v5

    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v7, v5, v7

    const/4 v10, 0x0

    if-eqz v7, :cond_4

    const-wide/16 v7, 0x0

    cmp-long v7, v5, v7

    if-lez v7, :cond_4

    long-to-double v5, v5

    const-wide v7, 0x408f400000000000L    # 1000.0

    div-double/2addr v5, v7

    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v5

    goto :goto_2

    :cond_4
    move-object v5, v10

    :goto_2
    if-eqz v5, :cond_5

    invoke-virtual {v5}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v5

    :goto_3
    move-wide/from16 v55, v5

    goto :goto_5

    :cond_5
    if-eqz v11, :cond_6

    invoke-virtual {v11}, Lcom/ar/music/app/data/Track;->getDurationSec()I

    move-result v5

    goto :goto_4

    :cond_6
    move v5, v14

    :goto_4
    int-to-double v5, v5

    goto :goto_3

    :goto_5
    iget-object v5, v4, LV1/j4;->E:Ljava/lang/String;

    invoke-virtual {v0, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    iget-boolean v6, v2, LV1/S2;->C:Z

    iput-boolean v14, v2, LV1/S2;->C:Z

    if-nez v5, :cond_10

    const/4 v9, 0x1

    if-nez v6, :cond_7

    iget-object v4, v4, LV1/j4;->E:Ljava/lang/String;

    invoke-static {v4}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v5

    if-nez v5, :cond_7

    iget-object v5, v2, LV1/S2;->B:Ljava/util/ArrayList;

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    invoke-virtual {v5, v14, v4}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    :goto_6
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v4

    const/16 v6, 0x1e

    if-le v4, v6, :cond_7

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v4

    sub-int/2addr v4, v9

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    goto :goto_6

    :cond_7
    :goto_7
    invoke-virtual {v15}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v8

    move-object v4, v8

    check-cast v4, LV1/j4;

    const/16 v52, 0x0

    const v53, -0x40000001    # -1.9999999f

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v16, 0x0

    move-object/from16 v67, v8

    move-object/from16 v8, v16

    move-object/from16 v9, v16

    move-object/from16 v10, v16

    move-object/from16 v68, v11

    move-object/from16 v11, v16

    move-object/from16 v69, v12

    move-object/from16 v12, v16

    move/from16 p1, v13

    move-object/from16 v13, v16

    move-object/from16 v14, v16

    move-object/from16 v70, v15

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

    const/16 v35, 0x0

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

    const/16 v51, 0x0

    const v54, 0xfdf8

    move-object/from16 v34, v0

    move-wide/from16 v36, v55

    move-object/from16 v38, v69

    move/from16 v39, p1

    invoke-static/range {v4 .. v54}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v4

    move-object/from16 v6, v67

    move-object/from16 v5, v70

    invoke-virtual {v5, v6, v4}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_f

    new-instance v4, LV1/X2;

    invoke-direct {v4}, LV1/X2;-><init>()V

    iget-object v6, v2, LV1/S2;->o:LT2/Q;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v7, 0x0

    invoke-virtual {v6, v7, v4}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    invoke-static {v0}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_8

    goto :goto_8

    :cond_8
    new-instance v4, LG1/C;

    const/4 v6, 0x2

    invoke-direct {v4, v0, v6}, LG1/C;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v2, v4}, LV1/S2;->k0(LD2/c;)V

    :goto_8
    invoke-virtual {v2}, LV1/S2;->G()V

    move/from16 v14, p1

    invoke-virtual {v2, v14}, LV1/S2;->t(I)V

    iget-object v4, v2, LV1/S2;->b:Landroid/content/Context;

    invoke-static {v4}, LF1/a;->a(Landroid/content/Context;)LF1/l;

    move-result-object v6

    invoke-virtual {v3}, Landroidx/media3/session/MediaController;->getCurrentMediaItemIndex()I

    move-result v14

    if-gez v14, :cond_9

    const/4 v14, 0x0

    :cond_9
    const/4 v9, 0x1

    :goto_9
    const/4 v0, 0x4

    if-ge v9, v0, :cond_d

    add-int v0, v14, v9

    invoke-virtual {v3}, Landroidx/media3/session/MediaController;->getMediaItemCount()I

    move-result v8

    if-ge v0, v8, :cond_d

    invoke-virtual {v3, v0}, Landroidx/media3/session/MediaController;->getMediaItemAt(I)Landroidx/media3/common/MediaItem;

    move-result-object v0

    iget-object v0, v0, Landroidx/media3/common/MediaItem;->mediaMetadata:Landroidx/media3/common/MediaMetadata;

    iget-object v0, v0, Landroidx/media3/common/MediaMetadata;->artworkUri:Landroid/net/Uri;

    if-eqz v0, :cond_a

    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_b

    :cond_a
    const/4 v10, 0x0

    goto :goto_b

    :cond_b
    const-string v8, "http"

    const/4 v10, 0x0

    invoke-static {v0, v10, v8}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_c

    :try_start_0
    new-instance v8, LP1/h;

    invoke-direct {v8, v4}, LP1/h;-><init>(Landroid/content/Context;)V

    iput-object v0, v8, LP1/h;->c:Ljava/lang/Object;

    const/16 v11, 0x300

    invoke-virtual {v8, v11}, LP1/h;->b(I)V

    new-instance v11, LN1/b;

    invoke-direct {v11, v0}, LN1/b;-><init>(Ljava/lang/String;)V

    iput-object v11, v8, LP1/h;->e:LN1/b;

    iput-object v0, v8, LP1/h;->f:Ljava/lang/String;

    invoke-virtual {v8}, LP1/h;->a()LP1/i;

    move-result-object v0

    new-instance v8, LF1/g;

    invoke-direct {v8, v6, v0, v7}, LF1/g;-><init>(LF1/l;LP1/i;Lu2/d;)V

    sget-object v0, Lu2/j;->d:Lu2/j;

    sget-object v11, LQ2/x;->d:LQ2/x;

    iget-object v12, v6, LF1/l;->e:LV2/c;

    invoke-static {v12, v0}, LQ2/y;->r(LQ2/w;Lu2/i;)Lu2/i;

    move-result-object v0

    new-instance v12, LQ2/B;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    const/4 v13, 0x0

    const/4 v15, 0x1

    :try_start_1
    invoke-direct {v12, v0, v15, v13}, LQ2/B;-><init>(Lu2/i;ZI)V

    invoke-virtual {v12, v11, v12, v8}, LQ2/a;->e0(LQ2/x;LQ2/a;LD2/e;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_c

    :catchall_0
    move-exception v0

    goto :goto_a

    :catchall_1
    move-exception v0

    const/4 v15, 0x1

    :goto_a
    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    goto :goto_c

    :cond_c
    :goto_b
    const/4 v15, 0x1

    :goto_c
    add-int/lit8 v9, v9, 0x1

    goto :goto_9

    :cond_d
    invoke-virtual {v5}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-boolean v0, v0, LV1/j4;->q:Z

    if-nez v0, :cond_e

    invoke-virtual {v5}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-boolean v0, v0, LV1/j4;->o:Z

    if-eqz v0, :cond_12

    :cond_e
    move-object/from16 v4, v68

    if-eqz v4, :cond_12

    invoke-virtual {v2, v4}, LV1/S2;->s(Lcom/ar/music/app/data/Track;)V

    goto/16 :goto_d

    :cond_f
    move/from16 v13, p1

    move-object v15, v5

    move-object/from16 v11, v68

    move-object/from16 v12, v69

    const/4 v9, 0x1

    const/4 v10, 0x0

    const/4 v14, 0x0

    goto/16 :goto_7

    :cond_10
    move-object/from16 v69, v12

    move v14, v13

    move-object v5, v15

    :cond_11
    invoke-virtual {v5}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v16, v0

    check-cast v16, LV1/j4;

    const/16 v64, 0x0

    const/16 v65, -0x1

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

    const/16 v47, 0x0

    const-wide/16 v48, 0x0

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

    const/16 v62, 0x0

    const/16 v63, 0x0

    const v66, 0xfff9

    move-object/from16 v50, v69

    move/from16 v51, v14

    invoke-static/range {v16 .. v66}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v2

    invoke-virtual {v5, v0, v2}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_11

    :cond_12
    :goto_d
    return-void
.end method

.method public final onPlaybackStateChanged(I)V
    .locals 58

    move/from16 v0, p1

    const/4 v1, 0x4

    move-object/from16 v2, p0

    iget-object v3, v2, LV1/t2;->d:LV1/S2;

    if-ne v0, v1, :cond_4

    iget-object v1, v3, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LV1/j4;

    iget-boolean v5, v4, LV1/j4;->L:Z

    if-eqz v5, :cond_3

    const/4 v5, 0x1

    iput-boolean v5, v3, LV1/S2;->F:Z

    :cond_0
    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, LV1/j4;

    const/16 v55, 0x0

    const v56, 0x7fffffff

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

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const-wide/16 v39, 0x0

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

    const/16 v51, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const v57, 0xffff

    invoke-static/range {v7 .. v57}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v7

    invoke-virtual {v1, v6, v7}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    iget-boolean v1, v4, LV1/j4;->N:Z

    if-nez v1, :cond_2

    iget-object v1, v3, LV1/S2;->E:LQ2/B;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, LQ2/f0;->isActive()Z

    move-result v1

    if-ne v1, v5, :cond_1

    goto :goto_0

    :cond_1
    iget v1, v3, LV1/S2;->D:I

    iget-object v4, v4, LV1/j4;->M:Ljava/lang/String;

    invoke-virtual {v3, v1, v4}, LV1/S2;->r(ILjava/lang/String;)V

    :cond_2
    :goto_0
    invoke-virtual {v3}, LV1/S2;->G()V

    goto/16 :goto_1

    :cond_3
    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, LV1/j4;

    const/16 v53, 0x0

    const v54, 0x7fffffff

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

    const/16 v36, 0x0

    const-wide/16 v37, 0x0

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

    const/16 v51, 0x0

    const/16 v52, 0x0

    const v55, 0xffff

    invoke-static/range {v5 .. v55}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v5

    invoke-virtual {v1, v4, v5}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3

    iget-object v4, v3, LV1/S2;->o:LT2/Q;

    invoke-virtual {v4}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LV1/X2;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LV1/j4;

    iget-wide v6, v1, LV1/j4;->G:D

    invoke-static {v5, v6, v7}, LV1/X2;->a(LV1/X2;D)LV1/X2;

    move-result-object v1

    const/4 v5, 0x0

    invoke-virtual {v4, v5, v1}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    :cond_4
    :goto_1
    const/4 v1, 0x3

    if-ne v0, v1, :cond_5

    invoke-static {v3}, LV1/S2;->h(LV1/S2;)V

    :cond_5
    return-void
.end method

.method public final onPlayerError(Landroidx/media3/common/PlaybackException;)V
    .locals 56

    move-object/from16 v0, p1

    const-string v1, "error"

    invoke-static {v1, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    move-object/from16 v1, p0

    iget-object v2, v1, LV1/t2;->d:LV1/S2;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v3, LG1/c;

    const/16 v4, 0xb

    invoke-direct {v3, v4}, LG1/c;-><init>(I)V

    invoke-static {v0, v3}, LM2/l;->f0(Ljava/lang/Object;LD2/c;)LM2/j;

    move-result-object v3

    new-instance v4, LG1/c;

    const/16 v5, 0xc

    invoke-direct {v4, v5}, LG1/c;-><init>(I)V

    invoke-static {v3, v4}, LM2/l;->g0(LM2/j;LD2/c;)LM2/g;

    move-result-object v3

    invoke-static {v3}, LM2/l;->h0(LM2/j;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    const/4 v5, 0x0

    const-string v6, "Stream source answered"

    const/4 v7, 0x0

    if-eqz v4, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v8, v4

    check-cast v8, Ljava/lang/String;

    const-string v9, "Unable to resolve stream"

    invoke-static {v8, v5, v9}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v9

    if-nez v9, :cond_2

    invoke-static {v8, v5, v6}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_0

    goto :goto_0

    :cond_1
    move-object v4, v7

    :cond_2
    :goto_0
    check-cast v4, Ljava/lang/String;

    if-eqz v4, :cond_9

    const-string v0, "not_playable"

    invoke-static {v4, v0, v5}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_3

    const-string v0, "This song can\'t be streamed on this device right now. Tap Retry or choose another track."

    goto/16 :goto_a

    :cond_3
    const-string v0, "not_found"

    invoke-static {v4, v0, v5}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_4

    const-string v0, "This song is no longer available. Tap Retry or choose another track."

    goto/16 :goto_a

    :cond_4
    const-string v0, "rate_limited"

    invoke-static {v4, v0, v5}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_5

    const-string v0, "The music service is rate-limiting requests right now. Wait a moment, then tap Retry."

    goto/16 :goto_a

    :cond_5
    const-string v0, "offline"

    invoke-static {v4, v0, v5}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-nez v0, :cond_8

    const-string v0, "network"

    invoke-static {v4, v0, v5}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_6

    goto :goto_1

    :cond_6
    invoke-static {v4, v5, v6}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_7

    const-string v0, "The stream source refused this song right now. Tap Retry or choose another track."

    goto/16 :goto_a

    :cond_7
    const-string v0, "Could not resolve this song right now. Tap Retry or choose another track."

    goto/16 :goto_a

    :cond_8
    :goto_1
    const-string v0, "Could not reach the music service. Check your connection, then tap Retry."

    goto/16 :goto_a

    :cond_9
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v3

    instance-of v4, v3, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;

    if-eqz v4, :cond_a

    check-cast v3, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;

    goto :goto_2

    :cond_a
    move-object v3, v7

    :goto_2
    if-eqz v3, :cond_b

    iget v3, v3, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;->responseCode:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    goto :goto_5

    :cond_b
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v3

    if-eqz v3, :cond_c

    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v3

    goto :goto_3

    :cond_c
    move-object v3, v7

    :goto_3
    instance-of v4, v3, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;

    if-eqz v4, :cond_d

    check-cast v3, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;

    goto :goto_4

    :cond_d
    move-object v3, v7

    :goto_4
    if-eqz v3, :cond_e

    iget v3, v3, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;->responseCode:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    :cond_e
    :goto_5
    iget v0, v0, Landroidx/media3/common/PlaybackException;->errorCode:I

    const/16 v3, 0x7d4

    if-eq v0, v3, :cond_11

    const/16 v3, 0xfa1

    if-eq v0, v3, :cond_10

    const/16 v3, 0xfa3

    if-eq v0, v3, :cond_10

    const/16 v3, 0xbbb

    if-eq v0, v3, :cond_f

    const/16 v3, 0xbbc

    if-eq v0, v3, :cond_f

    packed-switch v0, :pswitch_data_0

    const-string v0, "We could not play this track. Tap Retry to try again."

    goto :goto_a

    :pswitch_0
    const-string v0, "Could not reach the stream source. Check your connection, then tap Retry."

    goto :goto_a

    :cond_f
    const-string v0, "This audio format could not be decoded on this device."

    goto :goto_a

    :cond_10
    const-string v0, "The audio decoder could not play this stream."

    goto :goto_a

    :cond_11
    if-nez v7, :cond_12

    goto :goto_6

    :cond_12
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v3, 0x1a6

    if-ne v0, v3, :cond_13

    const-string v0, "This song was refused by the stream source right now. Tap Retry or choose another track."

    goto :goto_a

    :cond_13
    :goto_6
    if-nez v7, :cond_14

    goto :goto_7

    :cond_14
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v3, 0x194

    if-ne v0, v3, :cond_15

    const-string v0, "This song is no longer available from the stream source. Tap Retry or choose another track."

    goto :goto_a

    :cond_15
    :goto_7
    if-nez v7, :cond_16

    goto :goto_8

    :cond_16
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v3, 0x1ad

    if-ne v0, v3, :cond_17

    const-string v0, "The stream source is rate-limiting requests. Wait a moment, then tap Retry."

    goto :goto_a

    :cond_17
    :goto_8
    if-eqz v7, :cond_18

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, " (HTTP "

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, ")"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_9

    :cond_18
    const-string v0, ""

    :goto_9
    const-string v3, "The stream source could not deliver this song"

    const-string v4, ". Tap Retry to try again."

    invoke-static {v3, v0, v4}, LB/j;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_19
    :goto_a
    iget-object v15, v2, LV1/S2;->m:LT2/Q;

    invoke-virtual {v15}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v14

    move-object v3, v14

    check-cast v3, LV1/j4;

    const/16 v51, 0x0

    const v52, 0x7fffffff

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

    const/16 v16, 0x0

    move-object/from16 v54, v14

    move-object/from16 v14, v16

    move-object/from16 v55, v15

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

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const v53, 0xfdff

    move-object/from16 v45, v0

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    move-object/from16 v5, v54

    move-object/from16 v4, v55

    invoke-virtual {v4, v5, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_19

    return-void

    :pswitch_data_0
    .packed-switch 0x7d0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final onPositionDiscontinuity(Landroidx/media3/common/Player$PositionInfo;Landroidx/media3/common/Player$PositionInfo;I)V
    .locals 0

    const-string p3, "oldPosition"

    invoke-static {p3, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string p1, "newPosition"

    invoke-static {p1, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p1, p0, LV1/t2;->d:LV1/S2;

    invoke-static {p1}, LV1/S2;->h(LV1/S2;)V

    return-void
.end method

.method public final onRepeatModeChanged(I)V
    .locals 55

    move/from16 v0, p1

    move-object/from16 v1, p0

    iget-object v2, v1, LV1/t2;->d:LV1/S2;

    iget-object v2, v2, LV1/S2;->m:LT2/Q;

    :cond_0
    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, LV1/j4;

    const/4 v5, 0x1

    if-eq v0, v5, :cond_2

    const/4 v5, 0x2

    if-eq v0, v5, :cond_1

    const-string v5, "off"

    :goto_0
    move-object/from16 v41, v5

    goto :goto_1

    :cond_1
    const-string v5, "all"

    goto :goto_0

    :cond_2
    const-string v5, "one"

    goto :goto_0

    :goto_1
    const/16 v52, 0x0

    const/16 v53, -0x1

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

    const v54, 0xffef

    invoke-static/range {v4 .. v54}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    return-void
.end method

.method public final onShuffleModeEnabledChanged(Z)V
    .locals 54

    move-object/from16 v0, p0

    iget-object v1, v0, LV1/t2;->d:LV1/S2;

    iget-object v1, v1, LV1/S2;->m:LT2/Q;

    :cond_0
    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LV1/j4;

    const/16 v51, 0x0

    const/16 v52, -0x1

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

    const-wide/16 v35, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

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

    const v53, 0xfff7

    move/from16 v39, p1

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    return-void
.end method

.method public final onTimelineChanged(Landroidx/media3/common/Timeline;I)V
    .locals 0

    const-string p2, "timeline"

    invoke-static {p2, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p1, p0, LV1/t2;->d:LV1/S2;

    invoke-virtual {p1}, LV1/S2;->c0()V

    return-void
.end method
