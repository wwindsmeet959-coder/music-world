.class public final synthetic LV1/a4;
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

    iput p2, p0, LV1/a4;->d:I

    iput-object p1, p0, LV1/a4;->e:LV1/S2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 54

    move-object/from16 v0, p0

    iget v1, v0, LV1/a4;->d:I

    packed-switch v1, :pswitch_data_0

    const/4 v1, 0x1

    iget-object v2, v0, LV1/a4;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->U(Z)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_0
    const/4 v1, 0x1

    iget-object v2, v0, LV1/a4;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->T(Z)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_1
    sget-object v1, Lcom/ar/music/app/data/Settings;->Companion:Lcom/ar/music/app/data/Settings$Companion;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings$Companion;->getEQ_BASS()Ljava/util/List;

    move-result-object v1

    iget-object v2, v0, LV1/a4;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->i0(Ljava/util/List;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_2
    sget-object v1, Lcom/ar/music/app/data/Settings;->Companion:Lcom/ar/music/app/data/Settings$Companion;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings$Companion;->getEQ_BRIGHT()Ljava/util/List;

    move-result-object v1

    iget-object v2, v0, LV1/a4;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->i0(Ljava/util/List;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_3
    sget-object v1, Lcom/ar/music/app/data/Settings;->Companion:Lcom/ar/music/app/data/Settings$Companion;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings$Companion;->getEQ_WARM()Ljava/util/List;

    move-result-object v1

    iget-object v2, v0, LV1/a4;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->i0(Ljava/util/List;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_4
    sget-object v1, Lcom/ar/music/app/data/Settings;->Companion:Lcom/ar/music/app/data/Settings$Companion;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings$Companion;->getEQ_FLAT()Ljava/util/List;

    move-result-object v1

    iget-object v2, v0, LV1/a4;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->i0(Ljava/util/List;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_5
    new-instance v1, LG1/c;

    const/16 v2, 0xd

    invoke-direct {v1, v2}, LG1/c;-><init>(I)V

    iget-object v2, v0, LV1/a4;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->n0(LD2/c;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_6
    new-instance v1, LG1/c;

    const/16 v2, 0x8

    invoke-direct {v1, v2}, LG1/c;-><init>(I)V

    iget-object v2, v0, LV1/a4;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->n0(LD2/c;)V

    const-string v1, "Glass controls reset to defaults"

    const-string v3, "default"

    invoke-virtual {v2, v1, v3}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_7
    iget-object v1, v0, LV1/a4;->e:LV1/S2;

    iget-object v1, v1, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV1/j4;

    iget-boolean v2, v2, LV1/j4;->z:Z

    if-eqz v2, :cond_1

    :cond_0
    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LV1/j4;

    iget v4, v3, LV1/j4;->A:I

    add-int/lit8 v29, v4, 0x1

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

    const v52, -0x4000001

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_1
    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LV1/j4;

    iget v4, v3, LV1/j4;->A:I

    add-int/lit8 v29, v4, 0x1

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

    const/16 v28, 0x1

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

    const v52, -0x6000001

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    :goto_0
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_8
    const/4 v1, 0x0

    iget-object v2, v0, LV1/a4;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->Y(Z)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_9
    new-instance v1, LG1/c;

    const/16 v2, 0x9

    invoke-direct {v1, v2}, LG1/c;-><init>(I)V

    iget-object v2, v0, LV1/a4;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->n0(LD2/c;)V

    const-string v1, "All settings restored to defaults"

    const-string v3, "default"

    invoke-virtual {v2, v1, v3}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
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
