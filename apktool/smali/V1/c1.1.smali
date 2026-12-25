.class public final synthetic LV1/c1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LV1/S2;


# direct methods
.method public synthetic constructor <init>(LV1/S2;I)V
    .locals 0

    iput p2, p0, LV1/c1;->d:I

    iput-object p1, p0, LV1/c1;->e:LV1/S2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 57

    move-object/from16 v0, p0

    iget v1, v0, LV1/c1;->d:I

    packed-switch v1, :pswitch_data_0

    iget-object v1, v0, LV1/c1;->e:LV1/S2;

    invoke-virtual {v1}, LV1/S2;->L()V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_0
    iget-object v1, v0, LV1/c1;->e:LV1/S2;

    iget-object v2, v1, LV1/S2;->u:Landroidx/media3/session/MediaController;

    if-nez v2, :cond_0

    goto/16 :goto_2

    :cond_0
    invoke-virtual {v2}, Landroidx/media3/session/MediaController;->getShuffleModeEnabled()Z

    move-result v3

    xor-int/lit8 v15, v3, 0x1

    invoke-virtual {v2, v15}, Landroidx/media3/session/MediaController;->setShuffleModeEnabled(Z)V

    :goto_0
    iget-object v2, v1, LV1/S2;->m:LT2/Q;

    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v14

    move-object v4, v14

    check-cast v4, LV1/j4;

    const/16 v51, 0x0

    const v54, 0xfff7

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

    move-object/from16 v55, v14

    move-object/from16 v14, v16

    move/from16 v56, v15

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

    const-wide/16 v36, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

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

    const/16 v53, -0x1

    move/from16 v40, v56

    invoke-static/range {v4 .. v54}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v4

    move-object/from16 v5, v55

    invoke-virtual {v2, v5, v4}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-virtual {v1}, LV1/S2;->G()V

    if-nez v3, :cond_1

    const-string v2, "Shuffle on"

    goto :goto_1

    :cond_1
    const-string v2, "Shuffle off"

    :goto_1
    const-string v3, "default"

    invoke-virtual {v1, v2, v3}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    :goto_2
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :cond_2
    move/from16 v15, v56

    goto/16 :goto_0

    :pswitch_1
    iget-object v1, v0, LV1/c1;->e:LV1/S2;

    invoke-virtual {v1}, LV1/S2;->B()V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_2
    iget-object v1, v0, LV1/c1;->e:LV1/S2;

    invoke-virtual {v1}, LV1/S2;->m()V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_3
    iget-object v1, v0, LV1/c1;->e:LV1/S2;

    invoke-virtual {v1}, LV1/S2;->C()V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_4
    const/4 v1, 0x0

    iget-object v2, v0, LV1/c1;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->X(Z)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_5
    const/4 v1, 0x0

    iget-object v2, v0, LV1/c1;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->X(Z)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_6
    iget-object v1, v0, LV1/c1;->e:LV1/S2;

    iget-object v1, v1, LV1/S2;->m:LT2/Q;

    :cond_3
    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LV1/j4;

    const/16 v51, 0x0

    const v52, -0x8000001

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

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_7
    const/4 v1, 0x0

    iget-object v2, v0, LV1/c1;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->W(Z)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_8
    const/4 v1, 0x0

    iget-object v2, v0, LV1/c1;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->W(Z)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_9
    iget-object v1, v0, LV1/c1;->e:LV1/S2;

    iget-object v1, v1, LV1/S2;->m:LT2/Q;

    :cond_4
    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LV1/j4;

    const/16 v50, 0x0

    const v53, 0xffff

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

    const v52, -0x800001

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_a
    const/4 v1, 0x0

    iget-object v2, v0, LV1/c1;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->W(Z)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_b
    const/4 v1, 0x0

    iget-object v2, v0, LV1/c1;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->W(Z)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_c
    iget-object v1, v0, LV1/c1;->e:LV1/S2;

    iget-object v2, v1, LV1/S2;->m:LT2/Q;

    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV1/j4;

    iget-object v3, v2, LV1/j4;->e:Ljava/util/Map;

    iget-object v2, v2, LV1/j4;->E:Ljava/lang/String;

    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ar/music/app/data/Track;

    if-nez v2, :cond_5

    goto :goto_3

    :cond_5
    iget-object v3, v1, LV1/S2;->O:Ljava/util/LinkedHashMap;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v3, v4}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v1, v2}, LV1/S2;->s(Lcom/ar/music/app/data/Track;)V

    :goto_3
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_d
    iget-object v1, v0, LV1/c1;->e:LV1/S2;

    invoke-virtual {v1}, LV1/S2;->Q()V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_e
    iget-object v1, v0, LV1/c1;->e:LV1/S2;

    invoke-virtual {v1}, LV1/S2;->Q()V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_f
    iget-object v1, v0, LV1/c1;->e:LV1/S2;

    invoke-virtual {v1}, LV1/S2;->l()V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_10
    iget-object v1, v0, LV1/c1;->e:LV1/S2;

    iget-object v2, v1, LV1/S2;->m:LT2/Q;

    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV1/j4;

    iget-object v3, v2, LV1/j4;->e:Ljava/util/Map;

    iget-object v2, v2, LV1/j4;->E:Ljava/lang/String;

    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ar/music/app/data/Track;

    if-nez v2, :cond_6

    goto :goto_4

    :cond_6
    iget-object v3, v1, LV1/S2;->O:Ljava/util/LinkedHashMap;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v3, v4}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v1, v2}, LV1/S2;->s(Lcom/ar/music/app/data/Track;)V

    :goto_4
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_11
    iget-object v1, v0, LV1/c1;->e:LV1/S2;

    invoke-virtual {v1}, LV1/S2;->B()V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_12
    const/4 v1, 0x1

    iget-object v2, v0, LV1/c1;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->W(Z)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_13
    const/4 v1, 0x1

    iget-object v2, v0, LV1/c1;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->W(Z)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_14
    sget-object v1, LV1/T2;->f:LV1/T2;

    iget-object v2, v0, LV1/c1;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->w(LV1/T2;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_15
    sget-object v1, LV1/T2;->f:LV1/T2;

    iget-object v2, v0, LV1/c1;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->w(LV1/T2;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_16
    const/4 v1, 0x1

    iget-object v2, v0, LV1/c1;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->T(Z)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_17
    sget-object v1, LV1/T2;->f:LV1/T2;

    iget-object v2, v0, LV1/c1;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->w(LV1/T2;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_18
    const/4 v1, 0x1

    iget-object v2, v0, LV1/c1;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->W(Z)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_19
    const/4 v1, 0x1

    iget-object v2, v0, LV1/c1;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->W(Z)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_1a
    sget-object v1, LV1/T2;->f:LV1/T2;

    iget-object v2, v0, LV1/c1;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->w(LV1/T2;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_1b
    const-string v1, ""

    iget-object v2, v0, LV1/c1;->e:LV1/S2;

    iput-object v1, v2, LV1/S2;->I:Ljava/lang/String;

    invoke-virtual {v2}, LV1/S2;->v()V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_1c
    sget-object v1, LV1/T2;->f:LV1/T2;

    iget-object v2, v0, LV1/c1;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->w(LV1/T2;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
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
