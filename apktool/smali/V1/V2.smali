.class public final synthetic LV1/V2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LV1/S2;

.field public final synthetic f:Lcom/ar/music/app/data/Track;

.field public final synthetic g:LD2/a;


# direct methods
.method public synthetic constructor <init>(LV1/S2;Lcom/ar/music/app/data/Track;LD2/a;I)V
    .locals 0

    iput p4, p0, LV1/V2;->d:I

    iput-object p1, p0, LV1/V2;->e:LV1/S2;

    iput-object p2, p0, LV1/V2;->f:Lcom/ar/music/app/data/Track;

    iput-object p3, p0, LV1/V2;->g:LD2/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 60

    move-object/from16 v0, p0

    iget v1, v0, LV1/V2;->d:I

    packed-switch v1, :pswitch_data_0

    iget-object v1, v0, LV1/V2;->f:Lcom/ar/music/app/data/Track;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v1

    iget-object v2, v0, LV1/V2;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->e0(Ljava/lang/String;)V

    iget-object v1, v0, LV1/V2;->g:LD2/a;

    invoke-interface {v1}, LD2/a;->a()Ljava/lang/Object;

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_0
    iget-object v1, v0, LV1/V2;->f:Lcom/ar/music/app/data/Track;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v1

    iget-object v2, v0, LV1/V2;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->d0(Ljava/lang/String;)V

    iget-object v1, v0, LV1/V2;->g:LD2/a;

    invoke-interface {v1}, LD2/a;->a()Ljava/lang/Object;

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_1
    iget-object v1, v0, LV1/V2;->f:Lcom/ar/music/app/data/Track;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v1

    iget-object v2, v0, LV1/V2;->e:LV1/S2;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v3, "trackId"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v3, v2, LV1/S2;->m:LT2/Q;

    invoke-virtual {v3}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LV1/j4;

    iget-object v4, v4, LV1/j4;->e:Ljava/util/Map;

    invoke-interface {v4, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ar/music/app/data/Track;

    if-nez v4, :cond_0

    goto/16 :goto_1

    :cond_0
    invoke-virtual {v3}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LV1/j4;

    iget-object v6, v5, LV1/j4;->H:Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v6

    const-string v7, "success"

    const-string v8, "Added to queue"

    if-nez v6, :cond_4

    iget-object v5, v5, LV1/j4;->E:Ljava/lang/String;

    invoke-static {v5}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v5

    if-nez v5, :cond_4

    iget-object v5, v2, LV1/S2;->u:Landroidx/media3/session/MediaController;

    if-eqz v5, :cond_1

    invoke-virtual {v5}, Landroidx/media3/session/MediaController;->getMediaItemCount()I

    move-result v5

    if-nez v5, :cond_1

    goto/16 :goto_0

    :cond_1
    iget-object v5, v2, LV1/S2;->u:Landroidx/media3/session/MediaController;

    if-nez v5, :cond_2

    goto/16 :goto_1

    :cond_2
    invoke-virtual {v2, v4}, LV1/S2;->j(Lcom/ar/music/app/data/Track;)Landroidx/media3/common/MediaItem;

    move-result-object v4

    invoke-static {v4}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    invoke-virtual {v5, v4}, Landroidx/media3/session/MediaController;->addMediaItems(Ljava/util/List;)V

    :cond_3
    invoke-virtual {v3}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v4

    move-object v9, v4

    check-cast v9, LV1/j4;

    iget-object v5, v9, LV1/j4;->H:Ljava/util/List;

    invoke-static {v5, v1}, Lr2/l;->R(Ljava/util/List;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v43

    const/16 v56, 0x0

    const v59, 0xfffd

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

    const/16 v57, 0x0

    const/16 v58, -0x1

    invoke-static/range {v9 .. v59}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v5

    invoke-virtual {v3, v4, v5}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-virtual {v2}, LV1/S2;->G()V

    invoke-virtual {v2, v8, v7}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_4
    :goto_0
    invoke-static {v1}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-virtual {v2, v1, v3}, LV1/S2;->K(Ljava/lang/String;Ljava/util/List;)V

    invoke-virtual {v2, v8, v7}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    :goto_1
    iget-object v1, v0, LV1/V2;->g:LD2/a;

    invoke-interface {v1}, LD2/a;->a()Ljava/lang/Object;

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_2
    iget-object v1, v0, LV1/V2;->f:Lcom/ar/music/app/data/Track;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v1

    iget-object v2, v0, LV1/V2;->e:LV1/S2;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v3, "trackId"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v3, v2, LV1/S2;->u:Landroidx/media3/session/MediaController;

    if-nez v3, :cond_5

    goto/16 :goto_5

    :cond_5
    iget-object v4, v2, LV1/S2;->m:LT2/Q;

    invoke-virtual {v4}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LV1/j4;

    iget-object v6, v5, LV1/j4;->e:Ljava/util/Map;

    invoke-interface {v6, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/ar/music/app/data/Track;

    if-nez v6, :cond_6

    goto/16 :goto_5

    :cond_6
    iget-object v7, v5, LV1/j4;->H:Ljava/util/List;

    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    move-result v8

    if-nez v8, :cond_c

    iget-object v5, v5, LV1/j4;->E:Ljava/lang/String;

    invoke-static {v5}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v8

    if-eqz v8, :cond_7

    goto/16 :goto_4

    :cond_7
    invoke-virtual {v1, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_8

    const-string v1, "Already playing now"

    const-string v3, "default"

    invoke-virtual {v2, v1, v3}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_5

    :cond_8
    invoke-static {v7}, Lr2/l;->Z(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v15

    invoke-virtual {v15, v1}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    move-result v7

    if-ltz v7, :cond_9

    invoke-virtual {v15, v7}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    invoke-virtual {v3, v7}, Landroidx/media3/session/MediaController;->removeMediaItem(I)V

    :cond_9
    invoke-virtual {v15, v5}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    move-result v5

    if-ltz v5, :cond_a

    add-int/lit8 v5, v5, 0x1

    goto :goto_2

    :cond_a
    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    move-result v5

    :goto_2
    invoke-virtual {v15, v5, v1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    invoke-virtual {v2, v6}, LV1/S2;->j(Lcom/ar/music/app/data/Track;)Landroidx/media3/common/MediaItem;

    move-result-object v1

    invoke-static {v1}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v3, v5, v1}, Landroidx/media3/session/MediaController;->addMediaItems(ILjava/util/List;)V

    invoke-virtual {v2}, LV1/S2;->c0()V

    :goto_3
    invoke-virtual {v4}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v1

    move-object v5, v1

    check-cast v5, LV1/j4;

    const/16 v52, 0x0

    const v55, 0xfffd

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v3, 0x0

    move-object/from16 v56, v15

    move-object v15, v3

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

    const/16 v53, 0x0

    const/16 v54, -0x1

    move-object/from16 v39, v56

    invoke-static/range {v5 .. v55}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    invoke-virtual {v4, v1, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_b

    invoke-virtual {v2}, LV1/S2;->G()V

    const-string v1, "Playing next"

    const-string v3, "success"

    invoke-virtual {v2, v1, v3}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_5

    :cond_b
    move-object/from16 v15, v56

    goto :goto_3

    :cond_c
    :goto_4
    invoke-static {v1}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-virtual {v2, v1, v3}, LV1/S2;->K(Ljava/lang/String;Ljava/util/List;)V

    :goto_5
    iget-object v1, v0, LV1/V2;->g:LD2/a;

    invoke-interface {v1}, LD2/a;->a()Ljava/lang/Object;

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
