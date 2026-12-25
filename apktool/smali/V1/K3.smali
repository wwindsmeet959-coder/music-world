.class public final synthetic LV1/K3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LV1/S2;

.field public final synthetic f:Lcom/ar/music/app/data/UserProfile;


# direct methods
.method public synthetic constructor <init>(LV1/S2;Lcom/ar/music/app/data/UserProfile;I)V
    .locals 0

    iput p3, p0, LV1/K3;->d:I

    iput-object p1, p0, LV1/K3;->e:LV1/S2;

    iput-object p2, p0, LV1/K3;->f:Lcom/ar/music/app/data/UserProfile;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 57

    move-object/from16 v0, p0

    iget v1, v0, LV1/K3;->d:I

    packed-switch v1, :pswitch_data_0

    iget-object v1, v0, LV1/K3;->f:Lcom/ar/music/app/data/UserProfile;

    invoke-virtual {v1}, Lcom/ar/music/app/data/UserProfile;->getId()Ljava/lang/String;

    move-result-object v1

    iget-object v2, v0, LV1/K3;->e:LV1/S2;

    invoke-virtual {v2, v1}, LV1/S2;->D(Ljava/lang/String;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_0
    iget-object v1, v0, LV1/K3;->f:Lcom/ar/music/app/data/UserProfile;

    invoke-virtual {v1}, Lcom/ar/music/app/data/UserProfile;->getId()Ljava/lang/String;

    move-result-object v1

    iget-object v10, v0, LV1/K3;->e:LV1/S2;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "id"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v15, v10, LV1/S2;->m:LT2/Q;

    invoke-virtual {v15}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV1/j4;

    iget-object v2, v2, LV1/j4;->h:Ljava/util/List;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/4 v14, 0x0

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Lcom/ar/music/app/data/UserProfile;

    invoke-virtual {v4}, Lcom/ar/music/app/data/UserProfile;->getId()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    goto :goto_0

    :cond_1
    move-object v3, v14

    :goto_0
    move-object/from16 v53, v3

    check-cast v53, Lcom/ar/music/app/data/UserProfile;

    if-nez v53, :cond_2

    goto/16 :goto_2

    :cond_2
    :goto_1
    invoke-virtual {v15}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v13

    move-object v2, v13

    check-cast v2, LV1/j4;

    const/16 v49, 0x0

    const v52, 0xffff

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/16 v16, 0x0

    move-object/from16 v54, v13

    move-object/from16 v13, v16

    move-object/from16 v14, v16

    move-object/from16 v55, v15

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

    const/16 v51, -0x101

    move-object/from16 v56, v10

    move-object v10, v1

    invoke-static/range {v2 .. v52}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v2

    move-object/from16 v4, v54

    move-object/from16 v3, v55

    invoke-virtual {v3, v4, v2}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-static/range {v56 .. v56}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v2

    new-instance v3, LV1/J2;

    move-object/from16 v4, v56

    const/4 v5, 0x0

    invoke-direct {v3, v4, v1, v5}, LV1/J2;-><init>(LV1/S2;Ljava/lang/String;Lu2/d;)V

    const/4 v1, 0x3

    invoke-static {v2, v5, v5, v3, v1}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    invoke-virtual/range {v53 .. v53}, Lcom/ar/music/app/data/UserProfile;->getUsername()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Switched to @"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "success"

    invoke-virtual {v4, v1, v2}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    :goto_2
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :cond_3
    move-object v15, v3

    move-object/from16 v10, v56

    const/4 v14, 0x0

    goto/16 :goto_1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
