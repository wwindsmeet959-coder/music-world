.class public final synthetic LV1/o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LV1/S2;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LV1/S2;Ljava/lang/Object;Lcom/ar/music/app/data/Track;LD2/a;I)V
    .locals 0

    .line 1
    iput p5, p0, LV1/o0;->d:I

    iput-object p1, p0, LV1/o0;->e:LV1/S2;

    iput-object p2, p0, LV1/o0;->g:Ljava/lang/Object;

    iput-object p3, p0, LV1/o0;->f:Ljava/lang/Object;

    iput-object p4, p0, LV1/o0;->h:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LV1/S2;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p5, p0, LV1/o0;->d:I

    iput-object p1, p0, LV1/o0;->e:LV1/S2;

    iput-object p2, p0, LV1/o0;->f:Ljava/lang/Object;

    iput-object p3, p0, LV1/o0;->g:Ljava/lang/Object;

    iput-object p4, p0, LV1/o0;->h:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ar/music/app/data/MoodDef;LV1/S2;La0/h;LJ/c0;)V
    .locals 1

    .line 3
    const/4 v0, 0x5

    iput v0, p0, LV1/o0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/o0;->f:Ljava/lang/Object;

    iput-object p2, p0, LV1/o0;->e:LV1/S2;

    iput-object p3, p0, LV1/o0;->g:Ljava/lang/Object;

    iput-object p4, p0, LV1/o0;->h:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;LV1/S2;Lcom/ar/music/app/data/UserProfile;LJ/c0;)V
    .locals 1

    .line 4
    const/4 v0, 0x3

    iput v0, p0, LV1/o0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/o0;->h:Ljava/lang/Object;

    iput-object p2, p0, LV1/o0;->e:LV1/S2;

    iput-object p3, p0, LV1/o0;->f:Ljava/lang/Object;

    iput-object p4, p0, LV1/o0;->g:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 59

    move-object/from16 v0, p0

    iget v1, v0, LV1/o0;->d:I

    packed-switch v1, :pswitch_data_0

    invoke-static {}, Lcom/ar/music/app/data/MoodsKt;->getMOOD_SEARCH_QUERIES()Ljava/util/Map;

    move-result-object v1

    iget-object v2, v0, LV1/o0;->f:Ljava/lang/Object;

    check-cast v2, Lcom/ar/music/app/data/MoodDef;

    invoke-virtual {v2}, Lcom/ar/music/app/data/MoodDef;->getId()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-nez v1, :cond_0

    invoke-virtual {v2}, Lcom/ar/music/app/data/MoodDef;->getLabel()Ljava/lang/String;

    move-result-object v1

    const-string v2, " songs"

    invoke-static {v1, v2}, LB/j;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :cond_0
    iget-object v2, v0, LV1/o0;->e:LV1/S2;

    iget-object v3, v0, LV1/o0;->g:Ljava/lang/Object;

    check-cast v3, La0/h;

    iget-object v4, v0, LV1/o0;->h:Ljava/lang/Object;

    check-cast v4, LJ/c0;

    invoke-static {v2, v3, v4, v1}, LV1/V3;->c(LV1/S2;La0/h;LJ/c0;Ljava/lang/String;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_0
    iget-object v1, v0, LV1/o0;->g:Ljava/lang/Object;

    check-cast v1, LJ/c0;

    const-string v2, ""

    invoke-interface {v1, v2}, LJ/c0;->setValue(Ljava/lang/Object;)V

    const-string v1, "all"

    iget-object v3, v0, LV1/o0;->h:Ljava/lang/Object;

    check-cast v3, LJ/c0;

    invoke-interface {v3, v1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    iget-object v1, v0, LV1/o0;->e:LV1/S2;

    invoke-virtual {v1, v2}, LV1/S2;->R(Ljava/lang/String;)V

    iget-object v1, v0, LV1/o0;->f:Ljava/lang/Object;

    check-cast v1, La0/h;

    check-cast v1, Landroidx/compose/ui/focus/b;

    const/16 v2, 0x8

    const/4 v3, 0x0

    const/4 v4, 0x1

    invoke-virtual {v1, v3, v2, v4}, Landroidx/compose/ui/focus/b;->a(ZIZ)Z

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_1
    iget-object v1, v0, LV1/o0;->g:Ljava/lang/Object;

    check-cast v1, LJ/c0;

    const/4 v2, 0x0

    invoke-interface {v1, v2}, LJ/c0;->setValue(Ljava/lang/Object;)V

    iget-object v1, v0, LV1/o0;->h:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    const-string v3, "delete"

    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    iget-object v3, v0, LV1/o0;->f:Ljava/lang/Object;

    check-cast v3, Lcom/ar/music/app/data/UserProfile;

    const/4 v4, 0x3

    iget-object v5, v0, LV1/o0;->e:LV1/S2;

    const-string v6, "id"

    if-eqz v1, :cond_1

    invoke-virtual {v3}, Lcom/ar/music/app/data/UserProfile;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v6, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v5}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v3

    new-instance v6, LV1/w2;

    invoke-direct {v6, v5, v1, v2}, LV1/w2;-><init>(LV1/S2;Ljava/lang/String;Lu2/d;)V

    invoke-static {v3, v2, v2, v6, v4}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    goto :goto_0

    :cond_1
    invoke-virtual {v3}, Lcom/ar/music/app/data/UserProfile;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v6, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v5}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v3

    new-instance v6, LV1/G2;

    invoke-direct {v6, v5, v1, v2}, LV1/G2;-><init>(LV1/S2;Ljava/lang/String;Lu2/d;)V

    invoke-static {v3, v2, v2, v6, v4}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    :goto_0
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_2
    iget-object v1, v0, LV1/o0;->g:Ljava/lang/Object;

    check-cast v1, LV1/i4;

    iget-object v1, v1, LV1/i4;->c:Ljava/lang/String;

    iget-object v2, v0, LV1/o0;->f:Ljava/lang/Object;

    check-cast v2, Lcom/ar/music/app/data/Track;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v2

    iget-object v3, v0, LV1/o0;->e:LV1/S2;

    invoke-virtual {v3, v1, v2}, LV1/S2;->N(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "Removed from playlist"

    const-string v2, "default"

    invoke-virtual {v3, v1, v2}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, v0, LV1/o0;->h:Ljava/lang/Object;

    check-cast v1, LD2/a;

    invoke-interface {v1}, LD2/a;->a()Ljava/lang/Object;

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_3
    iget-object v1, v0, LV1/o0;->g:Ljava/lang/Object;

    check-cast v1, Lcom/ar/music/app/data/UserPlaylist;

    invoke-virtual {v1}, Lcom/ar/music/app/data/UserPlaylist;->getId()Ljava/lang/String;

    move-result-object v1

    iget-object v2, v0, LV1/o0;->f:Ljava/lang/Object;

    check-cast v2, Lcom/ar/music/app/data/Track;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v2

    iget-object v3, v0, LV1/o0;->e:LV1/S2;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v4, "playlistId"

    invoke-static {v4, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v4, "trackId"

    invoke-static {v4, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v4, v3, LV1/S2;->m:LT2/Q;

    invoke-virtual {v4}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LV1/j4;

    iget-object v5, v5, LV1/j4;->f:Ljava/util/List;

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    const/4 v7, 0x0

    if-eqz v6, :cond_3

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v8, v6

    check-cast v8, Lcom/ar/music/app/data/UserPlaylist;

    invoke-virtual {v8}, Lcom/ar/music/app/data/UserPlaylist;->getId()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2

    goto :goto_1

    :cond_3
    move-object v6, v7

    :goto_1
    move-object v8, v6

    check-cast v8, Lcom/ar/music/app/data/UserPlaylist;

    if-nez v8, :cond_4

    goto/16 :goto_3

    :cond_4
    invoke-virtual {v8}, Lcom/ar/music/app/data/UserPlaylist;->getTrackIds()Ljava/util/List;

    move-result-object v5

    invoke-interface {v5, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const-string v1, "Already in this playlist"

    const-string v2, "default"

    invoke-virtual {v3, v1, v2}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_3

    :cond_5
    invoke-virtual {v8}, Lcom/ar/music/app/data/UserPlaylist;->getTrackIds()Ljava/util/List;

    move-result-object v5

    invoke-static {v5, v2}, Lr2/l;->R(Ljava/util/List;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v12

    const/16 v17, 0x77

    const/16 v18, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    invoke-static/range {v8 .. v18}, Lcom/ar/music/app/data/UserPlaylist;->copy$default(Lcom/ar/music/app/data/UserPlaylist;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;JILjava/lang/Object;)Lcom/ar/music/app/data/UserPlaylist;

    move-result-object v2

    :cond_6
    invoke-virtual {v4}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v5

    move-object v8, v5

    check-cast v8, LV1/j4;

    iget-object v6, v8, LV1/j4;->f:Ljava/util/List;

    new-instance v13, Ljava/util/ArrayList;

    const/16 v9, 0xa

    invoke-static {v6, v9}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v9

    invoke-direct {v13, v9}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_8

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lcom/ar/music/app/data/UserPlaylist;

    invoke-virtual {v9}, Lcom/ar/music/app/data/UserPlaylist;->getId()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_7

    move-object v9, v2

    :cond_7
    invoke-virtual {v13, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_8
    const/16 v55, 0x0

    const v58, 0xffff

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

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

    const/16 v57, -0x21

    invoke-static/range {v8 .. v58}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v6

    invoke-virtual {v4, v5, v6}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-static {v3}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v1

    new-instance v4, LV1/r2;

    invoke-direct {v4, v3, v2, v7}, LV1/r2;-><init>(LV1/S2;Lcom/ar/music/app/data/UserPlaylist;Lu2/d;)V

    const/4 v5, 0x3

    invoke-static {v1, v7, v7, v4, v5}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    invoke-virtual {v2}, Lcom/ar/music/app/data/UserPlaylist;->getName()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "Added to "

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "success"

    invoke-virtual {v3, v1, v2}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    :goto_3
    iget-object v1, v0, LV1/o0;->h:Ljava/lang/Object;

    check-cast v1, LD2/a;

    invoke-interface {v1}, LD2/a;->a()Ljava/lang/Object;

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_4
    iget-object v1, v0, LV1/o0;->f:Ljava/lang/Object;

    check-cast v1, Lcom/ar/music/app/data/Track;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v1

    iget-object v2, v0, LV1/o0;->e:LV1/S2;

    iget-object v3, v0, LV1/o0;->g:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Integer;

    iget-object v4, v0, LV1/o0;->h:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v2, v1, v3, v4}, LV1/S2;->E(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
