.class public final synthetic LV1/B;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LV1/S2;

.field public final synthetic f:LJ/c0;


# direct methods
.method public synthetic constructor <init>(LV1/S2;LJ/c0;I)V
    .locals 0

    iput p3, p0, LV1/B;->d:I

    iput-object p1, p0, LV1/B;->e:LV1/S2;

    iput-object p2, p0, LV1/B;->f:LJ/c0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 56

    move-object/from16 v0, p0

    iget v1, v0, LV1/B;->d:I

    packed-switch v1, :pswitch_data_0

    iget-object v1, v0, LV1/B;->f:LJ/c0;

    const-string v2, ""

    invoke-interface {v1, v2}, LJ/c0;->setValue(Ljava/lang/Object;)V

    iget-object v1, v0, LV1/B;->e:LV1/S2;

    invoke-virtual {v1, v2}, LV1/S2;->R(Ljava/lang/String;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_0
    iget-object v1, v0, LV1/B;->e:LV1/S2;

    iget-object v2, v1, LV1/S2;->u:Landroidx/media3/session/MediaController;

    const/4 v3, 0x0

    if-nez v2, :cond_0

    goto/16 :goto_2

    :cond_0
    invoke-virtual {v2}, Landroidx/media3/session/MediaController;->getCurrentMediaItemIndex()I

    move-result v4

    if-gez v4, :cond_1

    goto/16 :goto_2

    :cond_1
    invoke-virtual {v2}, Landroidx/media3/session/MediaController;->getMediaItemCount()I

    move-result v5

    const/4 v6, 0x1

    sub-int/2addr v5, v6

    :goto_0
    if-lez v5, :cond_3

    invoke-virtual {v2}, Landroidx/media3/session/MediaController;->getMediaItemCount()I

    move-result v7

    if-le v7, v6, :cond_3

    add-int/lit8 v7, v4, 0x1

    invoke-virtual {v2}, Landroidx/media3/session/MediaController;->getMediaItemCount()I

    move-result v8

    if-ge v7, v8, :cond_2

    goto :goto_1

    :cond_2
    move v7, v3

    :goto_1
    invoke-virtual {v2, v7}, Landroidx/media3/session/MediaController;->removeMediaItem(I)V

    add-int/lit8 v5, v5, -0x1

    goto :goto_0

    :cond_3
    invoke-virtual {v1}, LV1/S2;->c0()V

    :cond_4
    iget-object v2, v1, LV1/S2;->m:LT2/Q;

    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, LV1/j4;

    iget-object v6, v5, LV1/j4;->E:Ljava/lang/String;

    invoke-static {v6}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v39

    const/16 v52, 0x0

    const v55, 0xfff9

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

    invoke-static/range {v5 .. v55}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v5

    invoke-virtual {v2, v4, v5}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-virtual {v1}, LV1/S2;->G()V

    const-string v2, "Queue cleared"

    const-string v4, "default"

    invoke-virtual {v1, v2, v4}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    :goto_2
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iget-object v4, v0, LV1/B;->f:LJ/c0;

    invoke-interface {v4, v2}, LJ/c0;->setValue(Ljava/lang/Object;)V

    invoke-virtual {v1, v3}, LV1/S2;->X(Z)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_1
    iget-object v1, v0, LV1/B;->e:LV1/S2;

    iget-object v2, v0, LV1/B;->f:LJ/c0;

    invoke-static {v2, v1}, Landroid/support/v4/media/session/b;->r(LJ/c0;LV1/S2;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_2
    iget-object v1, v0, LV1/B;->f:LJ/c0;

    invoke-static {v1}, La/a;->J(LJ/c0;)Z

    move-result v2

    if-eqz v2, :cond_5

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {v1, v2}, LJ/c0;->setValue(Ljava/lang/Object;)V

    goto :goto_3

    :cond_5
    iget-object v1, v0, LV1/B;->e:LV1/S2;

    invoke-virtual {v1}, LV1/S2;->l()V

    :goto_3
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_3
    iget-object v1, v0, LV1/B;->f:LJ/c0;

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV1/j4;

    iget-object v2, v2, LV1/j4;->n:LV1/F0;

    iget-object v3, v0, LV1/B;->e:LV1/S2;

    if-eqz v2, :cond_6

    invoke-virtual {v3}, LV1/S2;->k()V

    goto :goto_4

    :cond_6
    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LV1/j4;

    iget-object v1, v1, LV1/j4;->l:LV1/T2;

    sget-object v2, LV1/T2;->e:LV1/T2;

    if-eq v1, v2, :cond_7

    invoke-virtual {v3, v2}, LV1/S2;->w(LV1/T2;)V

    :cond_7
    :goto_4
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
