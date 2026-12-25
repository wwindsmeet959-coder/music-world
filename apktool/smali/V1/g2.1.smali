.class public final synthetic LV1/g2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/util/ArrayList;


# direct methods
.method public synthetic constructor <init>(ILjava/util/ArrayList;)V
    .locals 0

    iput p1, p0, LV1/g2;->d:I

    iput-object p2, p0, LV1/g2;->e:Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    move-object/from16 v0, p0

    iget v1, v0, LV1/g2;->d:I

    packed-switch v1, :pswitch_data_0

    iget-object v1, v0, LV1/g2;->e:Ljava/util/ArrayList;

    move-object/from16 v2, p1

    check-cast v2, Lorg/json/JSONObject;

    invoke-static {v1, v2}, Lcom/ar/music/app/data/remote/YtMusicClient;->h(Ljava/util/ArrayList;Lorg/json/JSONObject;)Lq2/y;

    move-result-object v1

    return-object v1

    :pswitch_0
    iget-object v1, v0, LV1/g2;->e:Ljava/util/ArrayList;

    move-object/from16 v2, p1

    check-cast v2, Lorg/json/JSONObject;

    invoke-static {v1, v2}, Lcom/ar/music/app/data/remote/YtMusicClient;->a(Ljava/util/ArrayList;Lorg/json/JSONObject;)Lq2/y;

    move-result-object v1

    return-object v1

    :pswitch_1
    iget-object v1, v0, LV1/g2;->e:Ljava/util/ArrayList;

    move-object/from16 v2, p1

    check-cast v2, Lorg/json/JSONObject;

    invoke-static {v1, v2}, Lcom/ar/music/app/data/remote/YtMusicClient;->e(Ljava/util/ArrayList;Lorg/json/JSONObject;)Lq2/y;

    move-result-object v1

    return-object v1

    :pswitch_2
    move-object/from16 v2, p1

    check-cast v2, Lcom/ar/music/app/data/Settings;

    const-string v1, "s"

    invoke-static {v1, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v1, v0, LV1/g2;->e:Ljava/util/ArrayList;

    move-object/from16 v20, v1

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/4 v3, 0x0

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

    const/16 v19, 0x1

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const v26, 0x7cffff

    const/16 v27, 0x0

    invoke-static/range {v2 .. v27}, Lcom/ar/music/app/data/Settings;->copy$default(Lcom/ar/music/app/data/Settings;Ljava/lang/String;Ljava/lang/String;FFFFFFFZLjava/lang/String;Ljava/lang/String;ZIZFZLjava/util/List;FZZZFILjava/lang/Object;)Lcom/ar/music/app/data/Settings;

    move-result-object v1

    return-object v1

    :pswitch_3
    move-object/from16 v2, p1

    check-cast v2, Lcom/ar/music/app/data/LibrarySnapshot;

    const-string v1, "lib"

    invoke-static {v1, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v2}, Lcom/ar/music/app/data/LibrarySnapshot;->getLikedTrackIds()Ljava/util/List;

    move-result-object v1

    iget-object v3, v0, LV1/g2;->e:Ljava/util/ArrayList;

    invoke-static {v3, v1}, Lr2/l;->Q(Ljava/util/Collection;Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object v3

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v8, 0x1e

    const/4 v9, 0x0

    invoke-static/range {v2 .. v9}, Lcom/ar/music/app/data/LibrarySnapshot;->copy$default(Lcom/ar/music/app/data/LibrarySnapshot;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/ar/music/app/data/LibrarySnapshot;

    move-result-object v1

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
