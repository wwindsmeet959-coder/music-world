.class Lcom/ar/music/app/data/db/ProfileDao_Impl$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/db/ProfileDao_Impl;->observeAll()LT2/f;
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
        "Lcom/ar/music/app/data/db/ProfileEntity;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/ar/music/app/data/db/ProfileDao_Impl;

.field final synthetic val$_statement:Landroidx/room/y;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/db/ProfileDao_Impl;Landroidx/room/y;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ar/music/app/data/db/ProfileDao_Impl$6;->this$0:Lcom/ar/music/app/data/db/ProfileDao_Impl;

    iput-object p2, p0, Lcom/ar/music/app/data/db/ProfileDao_Impl$6;->val$_statement:Landroidx/room/y;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ar/music/app/data/db/ProfileDao_Impl$6;->call()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public call()Ljava/util/List;
    .locals 38
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/db/ProfileEntity;",
            ">;"
        }
    .end annotation

    move-object/from16 v1, p0

    .line 2
    iget-object v0, v1, Lcom/ar/music/app/data/db/ProfileDao_Impl$6;->this$0:Lcom/ar/music/app/data/db/ProfileDao_Impl;

    invoke-static {v0}, Lcom/ar/music/app/data/db/ProfileDao_Impl;->a(Lcom/ar/music/app/data/db/ProfileDao_Impl;)Landroidx/room/v;

    move-result-object v0

    iget-object v2, v1, Lcom/ar/music/app/data/db/ProfileDao_Impl$6;->val$_statement:Landroidx/room/y;

    invoke-static {v0, v2}, Ld1/d;->n(Landroidx/room/v;Ly1/d;)Landroid/database/Cursor;

    move-result-object v2

    .line 3
    :try_start_0
    const-string v0, "id"

    invoke-static {v2, v0}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v0

    .line 4
    const-string v3, "username"

    invoke-static {v2, v3}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3

    .line 5
    const-string v4, "displayName"

    invoke-static {v2, v4}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    .line 6
    const-string v5, "bio"

    invoke-static {v2, v5}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    .line 7
    const-string v6, "location"

    invoke-static {v2, v6}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v6

    .line 8
    const-string v7, "avatarFile"

    invoke-static {v2, v7}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v7

    .line 9
    const-string v8, "themeKey"

    invoke-static {v2, v8}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v8

    .line 10
    const-string v9, "genresJson"

    invoke-static {v2, v9}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v9

    .line 11
    const-string v10, "artistsJson"

    invoke-static {v2, v10}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v10

    .line 12
    const-string v11, "isPrivate"

    invoke-static {v2, v11}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v11

    .line 13
    const-string v12, "showListeningHistory"

    invoke-static {v2, v12}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v12

    .line 14
    const-string v13, "showRecentlyPlayed"

    invoke-static {v2, v13}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v13

    .line 15
    const-string v14, "showProfilePicture"

    invoke-static {v2, v14}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v14

    .line 16
    const-string v15, "createdAt"

    invoke-static {v2, v15}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v15

    .line 17
    const-string v1, "updatedAt"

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
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v20

    .line 22
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v21

    .line 23
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v22

    .line 24
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v23

    .line 25
    invoke-interface {v2, v7}, Landroid/database/Cursor;->isNull(I)Z

    move-result v15

    if-eqz v15, :cond_0

    const/4 v15, 0x0

    :goto_1
    move-object/from16 v24, v15

    goto :goto_2

    .line 26
    :cond_0
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v15

    goto :goto_1

    .line 27
    :goto_2
    invoke-interface {v2, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v25

    .line 28
    invoke-interface {v2, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v26

    .line 29
    invoke-interface {v2, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v27

    .line 30
    invoke-interface {v2, v11}, Landroid/database/Cursor;->getInt(I)I

    move-result v15

    const/16 v18, 0x0

    const/16 v28, 0x1

    if-eqz v15, :cond_1

    move/from16 v15, v28

    goto :goto_3

    :cond_1
    move/from16 v15, v18

    .line 31
    :goto_3
    invoke-interface {v2, v12}, Landroid/database/Cursor;->getInt(I)I

    move-result v29

    if-eqz v29, :cond_2

    move/from16 v29, v28

    goto :goto_4

    :cond_2
    move/from16 v29, v18

    .line 32
    :goto_4
    invoke-interface {v2, v13}, Landroid/database/Cursor;->getInt(I)I

    move-result v30

    if-eqz v30, :cond_3

    move/from16 v30, v28

    goto :goto_5

    :cond_3
    move/from16 v30, v18

    .line 33
    :goto_5
    invoke-interface {v2, v14}, Landroid/database/Cursor;->getInt(I)I

    move-result v31

    if-eqz v31, :cond_4

    move/from16 v31, v28

    :goto_6
    move/from16 v37, v17

    move/from16 v17, v0

    move/from16 v0, v37

    goto :goto_7

    :cond_4
    move/from16 v31, v18

    goto :goto_6

    .line 34
    :goto_7
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v32

    move/from16 v36, v0

    move/from16 v0, v16

    .line 35
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v34

    move/from16 v16, v0

    .line 36
    new-instance v0, Lcom/ar/music/app/data/db/ProfileEntity;

    move-object/from16 v18, v0

    move/from16 v28, v15

    invoke-direct/range {v18 .. v35}, Lcom/ar/music/app/data/db/ProfileEntity;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZJJ)V

    .line 37
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move/from16 v0, v17

    move/from16 v17, v36

    goto/16 :goto_0

    :catchall_0
    move-exception v0

    goto :goto_8

    .line 38
    :cond_5
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    return-object v1

    :goto_8
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 39
    throw v0
.end method

.method public finalize()V
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/ProfileDao_Impl$6;->val$_statement:Landroidx/room/y;

    invoke-virtual {v0}, Landroidx/room/y;->c()V

    return-void
.end method
