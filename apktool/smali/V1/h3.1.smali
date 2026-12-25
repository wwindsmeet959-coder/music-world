.class public final synthetic LV1/h3;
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

    iput p2, p0, LV1/h3;->d:I

    iput-object p1, p0, LV1/h3;->e:LV1/S2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 58

    move-object/from16 v0, p0

    iget v1, v0, LV1/h3;->d:I

    packed-switch v1, :pswitch_data_0

    const/4 v1, 0x0

    iget-object v2, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->Y(Z)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_0
    const/4 v1, 0x0

    iget-object v2, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->Y(Z)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_1
    const/4 v1, 0x0

    iget-object v2, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->Y(Z)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_2
    const/4 v1, 0x1

    iget-object v2, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->T(Z)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_3
    iget-object v1, v0, LV1/h3;->e:LV1/S2;

    iget-object v2, v1, LV1/S2;->m:LT2/Q;

    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV1/j4;

    iget-object v2, v2, LV1/j4;->S:LV1/W3;

    iget-object v2, v2, LV1/W3;->a:Ljava/lang/String;

    invoke-virtual {v1, v2}, LV1/S2;->R(Ljava/lang/String;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_4
    new-instance v1, LG1/c;

    const/16 v2, 0xa

    invoke-direct {v1, v2}, LG1/c;-><init>(I)V

    iget-object v2, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->k0(LD2/c;)V

    const-string v1, "Recent searches cleared"

    const-string v3, "default"

    invoke-virtual {v2, v1, v3}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_5
    new-instance v1, LG1/c;

    const/16 v2, 0xa

    invoke-direct {v1, v2}, LG1/c;-><init>(I)V

    iget-object v2, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->k0(LD2/c;)V

    const-string v1, "Recent searches cleared"

    const-string v3, "default"

    invoke-virtual {v2, v1, v3}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_6
    const/4 v1, 0x1

    iget-object v2, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->Y(Z)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_7
    sget-object v1, LV1/T2;->f:LV1/T2;

    iget-object v2, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->w(LV1/T2;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_8
    sget-object v1, LV1/C1;->d:LV1/C1;

    iget-object v2, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->A(LV1/C1;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_9
    const/4 v1, 0x1

    iget-object v2, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->U(Z)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_a
    const/4 v1, 0x1

    iget-object v2, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->T(Z)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_b
    sget-object v1, LV1/C1;->d:LV1/C1;

    iget-object v2, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->A(LV1/C1;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_c
    sget-object v1, LV1/C1;->e:LV1/C1;

    iget-object v2, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->A(LV1/C1;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_d
    sget-object v1, LV1/C1;->d:LV1/C1;

    iget-object v2, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->A(LV1/C1;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_e
    const/4 v1, 0x0

    iget-object v2, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->D(Ljava/lang/String;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_f
    const/4 v1, 0x0

    iget-object v2, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->D(Ljava/lang/String;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_10
    const/4 v1, 0x1

    iget-object v2, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->Y(Z)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_11
    const/4 v1, 0x1

    iget-object v2, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->T(Z)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_12
    iget-object v1, v0, LV1/h3;->e:LV1/S2;

    iget-object v2, v1, LV1/S2;->m:LT2/Q;

    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV1/j4;

    iget-boolean v3, v2, LV1/j4;->L:Z

    if-eqz v3, :cond_3

    iget-boolean v3, v2, LV1/j4;->N:Z

    if-eqz v3, :cond_0

    goto :goto_1

    :cond_0
    iget-object v2, v2, LV1/j4;->M:Ljava/lang/String;

    invoke-static {v2}, Lcom/ar/music/app/data/MoodsKt;->isMoodId(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :goto_0
    if-nez v2, :cond_2

    const-string v2, "normal"

    :cond_2
    iget v3, v1, LV1/S2;->D:I

    invoke-virtual {v1, v3, v2}, LV1/S2;->r(ILjava/lang/String;)V

    :cond_3
    :goto_1
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_13
    const/4 v1, 0x0

    iget-object v2, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->X(Z)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_14
    const/4 v1, 0x1

    iget-object v2, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->X(Z)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_15
    new-instance v1, LG1/c;

    const/16 v2, 0xd

    invoke-direct {v1, v2}, LG1/c;-><init>(I)V

    iget-object v2, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->n0(LD2/c;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_16
    iget-object v1, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v1}, LV1/S2;->Q()V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_17
    iget-object v1, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v1}, LV1/S2;->x()V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_18
    iget-object v1, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v1}, LV1/S2;->f0()V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_19
    iget-object v1, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v1}, LV1/S2;->m()V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_1a
    iget-object v1, v0, LV1/h3;->e:LV1/S2;

    iget-object v2, v1, LV1/S2;->u:Landroidx/media3/session/MediaController;

    if-nez v2, :cond_4

    goto/16 :goto_3

    :cond_4
    const-string v3, "off"

    const-string v4, "all"

    const-string v5, "one"

    filled-new-array {v3, v4, v5}, [Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    iget-object v6, v1, LV1/S2;->m:LT2/Q;

    invoke-virtual {v6}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LV1/j4;

    iget-object v7, v7, LV1/j4;->K:Ljava/lang/String;

    invoke-interface {v3, v7}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result v7

    if-gez v7, :cond_5

    const/4 v7, 0x0

    :cond_5
    add-int/lit8 v7, v7, 0x1

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v8

    rem-int/2addr v7, v8

    invoke-interface {v3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-static {v3}, LV1/S2;->P(Ljava/lang/String;)I

    move-result v7

    invoke-virtual {v2, v7}, Landroidx/media3/session/MediaController;->setRepeatMode(I)V

    :cond_6
    invoke-virtual {v6}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v7, v2

    check-cast v7, LV1/j4;

    const/16 v54, 0x0

    const v57, 0xffef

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

    const/16 v56, -0x1

    move-object/from16 v44, v3

    invoke-static/range {v7 .. v57}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v7

    invoke-virtual {v6, v2, v7}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-virtual {v1}, LV1/S2;->G()V

    invoke-static {v3, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_7

    const-string v2, "Repeat queue"

    goto :goto_2

    :cond_7
    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_8

    const-string v2, "Repeat one"

    goto :goto_2

    :cond_8
    const-string v2, "Repeat off"

    :goto_2
    const-string v3, "default"

    invoke-virtual {v1, v2, v3}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    :goto_3
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_1b
    iget-object v1, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v1}, LV1/S2;->x()V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_1c
    iget-object v1, v0, LV1/h3;->e:LV1/S2;

    invoke-virtual {v1}, LV1/S2;->f0()V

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
