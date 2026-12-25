.class public final LV1/H2;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:Lcom/ar/music/app/data/ProfileSaveResult;

.field public e:Lcom/ar/music/app/data/UserProfile;

.field public f:I

.field public final synthetic g:LV1/S2;

.field public final synthetic h:Lcom/ar/music/app/data/ProfileDraft;

.field public final synthetic i:LV1/C3;


# direct methods
.method public constructor <init>(LV1/S2;Lcom/ar/music/app/data/ProfileDraft;LV1/C3;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LV1/H2;->g:LV1/S2;

    iput-object p2, p0, LV1/H2;->h:Lcom/ar/music/app/data/ProfileDraft;

    iput-object p3, p0, LV1/H2;->i:LV1/C3;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance p1, LV1/H2;

    iget-object v0, p0, LV1/H2;->h:Lcom/ar/music/app/data/ProfileDraft;

    iget-object v1, p0, LV1/H2;->i:LV1/C3;

    iget-object v2, p0, LV1/H2;->g:LV1/S2;

    invoke-direct {p1, v2, v0, v1, p2}, LV1/H2;-><init>(LV1/S2;Lcom/ar/music/app/data/ProfileDraft;LV1/C3;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV1/H2;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV1/H2;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV1/H2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 60

    move-object/from16 v0, p0

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, LV1/H2;->f:I

    iget-object v3, v0, LV1/H2;->h:Lcom/ar/music/app/data/ProfileDraft;

    const/4 v4, 0x2

    const/4 v5, 0x1

    iget-object v6, v0, LV1/H2;->g:LV1/S2;

    if-eqz v2, :cond_2

    if-eq v2, v5, :cond_1

    if-ne v2, v4, :cond_0

    iget-object v1, v0, LV1/H2;->e:Lcom/ar/music/app/data/UserProfile;

    iget-object v2, v0, LV1/H2;->d:Lcom/ar/music/app/data/ProfileSaveResult;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object/from16 v2, p1

    goto :goto_0

    :cond_2
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object v2, v6, LV1/S2;->k:Lcom/ar/music/app/data/ProfileRepository;

    iput v5, v0, LV1/H2;->f:I

    invoke-virtual {v2, v3, v0}, Lcom/ar/music/app/data/ProfileRepository;->save(Lcom/ar/music/app/data/ProfileDraft;Lu2/d;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_3

    return-object v1

    :cond_3
    :goto_0
    check-cast v2, Lcom/ar/music/app/data/ProfileSaveResult;

    invoke-virtual {v2}, Lcom/ar/music/app/data/ProfileSaveResult;->getOk()Z

    move-result v5

    if-eqz v5, :cond_c

    invoke-virtual {v2}, Lcom/ar/music/app/data/ProfileSaveResult;->getProfile()Lcom/ar/music/app/data/UserProfile;

    move-result-object v5

    if-eqz v5, :cond_c

    invoke-virtual {v2}, Lcom/ar/music/app/data/ProfileSaveResult;->getProfile()Lcom/ar/music/app/data/UserProfile;

    move-result-object v5

    iget-object v7, v6, LV1/S2;->m:LT2/Q;

    :cond_4
    invoke-virtual {v7}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v8

    move-object v9, v8

    check-cast v9, LV1/j4;

    iget-object v10, v9, LV1/j4;->h:Ljava/util/List;

    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :cond_5
    :goto_1
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_6

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    move-object v13, v12

    check-cast v13, Lcom/ar/music/app/data/UserProfile;

    invoke-virtual {v13}, Lcom/ar/music/app/data/UserProfile;->getId()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v5}, Lcom/ar/music/app/data/UserProfile;->getId()Ljava/lang/String;

    move-result-object v14

    invoke-static {v13, v14}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_5

    invoke-virtual {v11, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_6
    invoke-static {v11, v5}, Lr2/l;->R(Ljava/util/List;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v10

    new-instance v11, LV1/h1;

    const/4 v12, 0x6

    invoke-direct {v11, v12}, LV1/h1;-><init>(I)V

    invoke-static {v10, v11}, Lr2/l;->T(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v16

    invoke-virtual {v3}, Lcom/ar/music/app/data/ProfileDraft;->getId()Ljava/lang/String;

    move-result-object v10

    if-nez v10, :cond_8

    :goto_2
    invoke-virtual {v5}, Lcom/ar/music/app/data/UserProfile;->getId()Ljava/lang/String;

    move-result-object v10

    :cond_7
    move-object/from16 v17, v10

    goto :goto_3

    :cond_8
    iget-object v10, v9, LV1/j4;->i:Ljava/lang/String;

    if-nez v10, :cond_7

    goto :goto_2

    :goto_3
    const/16 v57, 0x0

    const/16 v58, -0x181

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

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

    const/16 v55, 0x0

    const/16 v56, 0x0

    const v59, 0xffff

    invoke-static/range {v9 .. v59}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v9

    invoke-virtual {v7, v8, v9}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_4

    invoke-virtual {v3}, Lcom/ar/music/app/data/ProfileDraft;->getId()Ljava/lang/String;

    move-result-object v7

    if-nez v7, :cond_a

    invoke-virtual {v5}, Lcom/ar/music/app/data/UserProfile;->getId()Ljava/lang/String;

    move-result-object v7

    iput-object v2, v0, LV1/H2;->d:Lcom/ar/music/app/data/ProfileSaveResult;

    iput-object v5, v0, LV1/H2;->e:Lcom/ar/music/app/data/UserProfile;

    iput v4, v0, LV1/H2;->f:I

    iget-object v4, v6, LV1/S2;->d:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    invoke-virtual {v4, v7, v0}, Lcom/ar/music/app/data/prefs/UserPrefsStore;->saveActiveProfileId(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v1, :cond_9

    return-object v1

    :cond_9
    move-object v1, v5

    :goto_4
    move-object v5, v1

    :cond_a
    invoke-virtual {v3}, Lcom/ar/music/app/data/ProfileDraft;->getId()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_b

    invoke-virtual {v5}, Lcom/ar/music/app/data/UserProfile;->getUsername()Ljava/lang/String;

    move-result-object v1

    const-string v3, "Profile created \u00b7 @"

    invoke-static {v3, v1}, LB/j;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_5

    :cond_b
    const-string v1, "Profile saved"

    :goto_5
    const-string v3, "success"

    invoke-virtual {v6, v1, v3}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    :cond_c
    iget-object v1, v0, LV1/H2;->i:LV1/C3;

    invoke-virtual {v1, v2}, LV1/C3;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
