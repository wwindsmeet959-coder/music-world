.class public final synthetic LV1/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LV1/S2;

.field public final synthetic f:Lcom/ar/music/app/data/UserPlaylist;


# direct methods
.method public synthetic constructor <init>(LV1/S2;Lcom/ar/music/app/data/UserPlaylist;I)V
    .locals 0

    iput p3, p0, LV1/r;->d:I

    iput-object p1, p0, LV1/r;->e:LV1/S2;

    iput-object p2, p0, LV1/r;->f:Lcom/ar/music/app/data/UserPlaylist;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 56

    move-object/from16 v0, p0

    iget v1, v0, LV1/r;->d:I

    packed-switch v1, :pswitch_data_0

    iget-object v1, v0, LV1/r;->f:Lcom/ar/music/app/data/UserPlaylist;

    invoke-virtual {v1}, Lcom/ar/music/app/data/UserPlaylist;->getId()Ljava/lang/String;

    move-result-object v1

    iget-object v2, v0, LV1/r;->e:LV1/S2;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v3, "playlistId"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_0
    iget-object v3, v2, LV1/S2;->m:LT2/Q;

    invoke-virtual {v3}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, LV1/j4;

    iget-object v6, v5, LV1/j4;->f:Ljava/util/List;

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_1
    :goto_0
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_2

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, Lcom/ar/music/app/data/UserPlaylist;

    invoke-virtual {v8}, Lcom/ar/music/app/data/UserPlaylist;->getId()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_1

    invoke-virtual {v10, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    const/4 v15, 0x0

    iget-object v6, v5, LV1/j4;->n:LV1/F0;

    if-eqz v6, :cond_3

    iget-object v7, v6, LV1/F0;->a:Ljava/lang/String;

    goto :goto_1

    :cond_3
    move-object v7, v15

    :goto_1
    const-string v8, "userPlaylist"

    invoke-static {v7, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_4

    iget-object v7, v6, LV1/F0;->b:Ljava/lang/String;

    invoke-static {v7, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_4

    move-object/from16 v18, v15

    goto :goto_2

    :cond_4
    move-object/from16 v18, v6

    :goto_2
    const/16 v52, 0x0

    const v55, 0xffff

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v16, 0x0

    move-object/from16 v15, v16

    const/16 v17, 0x0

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

    const/16 v53, 0x0

    const/16 v54, -0x2021

    invoke-static/range {v5 .. v55}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v5

    invoke-virtual {v3, v4, v5}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-static {v2}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v3

    new-instance v4, LV1/v2;

    const/4 v5, 0x0

    invoke-direct {v4, v2, v1, v5}, LV1/v2;-><init>(LV1/S2;Ljava/lang/String;Lu2/d;)V

    const/4 v1, 0x3

    invoke-static {v3, v5, v5, v4, v1}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    const-string v1, "Playlist deleted"

    const-string v3, "default"

    invoke-virtual {v2, v1, v3}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v2}, LV1/S2;->k()V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_0
    const-string v1, "userPlaylist"

    iget-object v2, v0, LV1/r;->f:Lcom/ar/music/app/data/UserPlaylist;

    invoke-virtual {v2}, Lcom/ar/music/app/data/UserPlaylist;->getId()Ljava/lang/String;

    move-result-object v2

    iget-object v3, v0, LV1/r;->e:LV1/S2;

    invoke-virtual {v3, v1, v2}, LV1/S2;->z(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_1
    const-string v1, "userPlaylist"

    iget-object v2, v0, LV1/r;->f:Lcom/ar/music/app/data/UserPlaylist;

    invoke-virtual {v2}, Lcom/ar/music/app/data/UserPlaylist;->getId()Ljava/lang/String;

    move-result-object v2

    iget-object v3, v0, LV1/r;->e:LV1/S2;

    invoke-virtual {v3, v1, v2}, LV1/S2;->z(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
