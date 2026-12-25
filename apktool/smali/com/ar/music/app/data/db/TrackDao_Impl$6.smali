.class Lcom/ar/music/app/data/db/TrackDao_Impl$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/db/TrackDao_Impl;->byIds(Ljava/util/List;Lu2/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Ljava/util/List<",
        "Lcom/ar/music/app/data/db/TrackEntity;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/ar/music/app/data/db/TrackDao_Impl;

.field final synthetic val$_statement:Landroidx/room/y;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/db/TrackDao_Impl;Landroidx/room/y;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ar/music/app/data/db/TrackDao_Impl$6;->this$0:Lcom/ar/music/app/data/db/TrackDao_Impl;

    iput-object p2, p0, Lcom/ar/music/app/data/db/TrackDao_Impl$6;->val$_statement:Landroidx/room/y;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ar/music/app/data/db/TrackDao_Impl$6;->call()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public call()Ljava/util/List;
    .locals 35
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/db/TrackEntity;",
            ">;"
        }
    .end annotation

    move-object/from16 v1, p0

    .line 2
    iget-object v0, v1, Lcom/ar/music/app/data/db/TrackDao_Impl$6;->this$0:Lcom/ar/music/app/data/db/TrackDao_Impl;

    invoke-static {v0}, Lcom/ar/music/app/data/db/TrackDao_Impl;->a(Lcom/ar/music/app/data/db/TrackDao_Impl;)Landroidx/room/v;

    move-result-object v0

    iget-object v2, v1, Lcom/ar/music/app/data/db/TrackDao_Impl$6;->val$_statement:Landroidx/room/y;

    invoke-static {v0, v2}, Ld1/d;->n(Landroidx/room/v;Ly1/d;)Landroid/database/Cursor;

    move-result-object v2

    .line 3
    :try_start_0
    const-string v0, "id"

    invoke-static {v2, v0}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v0

    .line 4
    const-string v3, "videoId"

    invoke-static {v2, v3}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3

    .line 5
    const-string v4, "title"

    invoke-static {v2, v4}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    .line 6
    const-string v5, "artistsJson"

    invoke-static {v2, v5}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    .line 7
    const-string v6, "artistLine"

    invoke-static {v2, v6}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v6

    .line 8
    const-string v7, "albumTitle"

    invoke-static {v2, v7}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v7

    .line 9
    const-string v8, "durationSec"

    invoke-static {v2, v8}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v8

    .line 10
    const-string v9, "artworkUrl"

    invoke-static {v2, v9}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v9

    .line 11
    const-string v10, "plays"

    invoke-static {v2, v10}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v10

    .line 12
    const-string v11, "explicit"

    invoke-static {v2, v11}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v11

    .line 13
    const-string v12, "mood"

    invoke-static {v2, v12}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v12

    .line 14
    const-string v13, "providerId"

    invoke-static {v2, v13}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v13

    .line 15
    const-string v14, "paletteKey"

    invoke-static {v2, v14}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v14

    .line 16
    const-string v15, "artStyle"

    invoke-static {v2, v15}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v15
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 17
    :try_start_1
    const-string v1, "isDemo"

    invoke-static {v2, v1}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v1

    move/from16 v16, v1

    .line 18
    new-instance v1, Ljava/util/ArrayList;

    move/from16 v17, v15

    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    move-result v15

    invoke-direct {v1, v15}, Ljava/util/ArrayList;-><init>(I)V

    .line 19
    :goto_0
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    move-result v15

    if-eqz v15, :cond_5

    .line 20
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v19

    .line 21
    invoke-interface {v2, v3}, Landroid/database/Cursor;->isNull(I)Z

    move-result v15

    const/16 v18, 0x0

    if-eqz v15, :cond_0

    move-object/from16 v20, v18

    goto :goto_1

    .line 22
    :cond_0
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v15

    move-object/from16 v20, v15

    .line 23
    :goto_1
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v21

    .line 24
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v22

    .line 25
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v23

    .line 26
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v24

    .line 27
    invoke-interface {v2, v8}, Landroid/database/Cursor;->getInt(I)I

    move-result v25

    .line 28
    invoke-interface {v2, v9}, Landroid/database/Cursor;->isNull(I)Z

    move-result v15

    if-eqz v15, :cond_1

    move-object/from16 v26, v18

    goto :goto_2

    .line 29
    :cond_1
    invoke-interface {v2, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v15

    move-object/from16 v26, v15

    .line 30
    :goto_2
    invoke-interface {v2, v10}, Landroid/database/Cursor;->isNull(I)Z

    move-result v15

    if-eqz v15, :cond_2

    move-object/from16 v27, v18

    goto :goto_3

    .line 31
    :cond_2
    invoke-interface {v2, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v15

    move-object/from16 v27, v15

    .line 32
    :goto_3
    invoke-interface {v2, v11}, Landroid/database/Cursor;->getInt(I)I

    move-result v15

    const/16 v18, 0x0

    const/16 v28, 0x1

    if-eqz v15, :cond_3

    move/from16 v15, v28

    goto :goto_4

    :cond_3
    move/from16 v15, v18

    .line 33
    :goto_4
    invoke-interface {v2, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v29

    .line 34
    invoke-interface {v2, v13}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v30

    .line 35
    invoke-interface {v2, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v31

    move/from16 v34, v0

    move/from16 v0, v17

    .line 36
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v32

    move/from16 v17, v0

    move/from16 v0, v16

    .line 37
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getInt(I)I

    move-result v16

    if-eqz v16, :cond_4

    move/from16 v16, v0

    move/from16 v33, v28

    goto :goto_5

    :cond_4
    move/from16 v16, v0

    move/from16 v33, v18

    .line 38
    :goto_5
    new-instance v0, Lcom/ar/music/app/data/db/TrackEntity;

    move-object/from16 v18, v0

    move/from16 v28, v15

    invoke-direct/range {v18 .. v33}, Lcom/ar/music/app/data/db/TrackEntity;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 39
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move/from16 v0, v34

    goto/16 :goto_0

    :catchall_0
    move-exception v0

    move-object/from16 v3, p0

    goto :goto_6

    .line 40
    :cond_5
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    move-object/from16 v3, p0

    .line 41
    iget-object v0, v3, Lcom/ar/music/app/data/db/TrackDao_Impl$6;->val$_statement:Landroidx/room/y;

    invoke-virtual {v0}, Landroidx/room/y;->c()V

    return-object v1

    :catchall_1
    move-exception v0

    move-object v3, v1

    .line 42
    :goto_6
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 43
    iget-object v1, v3, Lcom/ar/music/app/data/db/TrackDao_Impl$6;->val$_statement:Landroidx/room/y;

    invoke-virtual {v1}, Landroidx/room/y;->c()V

    .line 44
    throw v0
.end method
