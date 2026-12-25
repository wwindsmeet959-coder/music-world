.class Lcom/ar/music/app/data/db/ProfileDao_Impl$8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/db/ProfileDao_Impl;->findByUsername(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Lcom/ar/music/app/data/db/ProfileEntity;",
        ">;"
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

    iput-object p1, p0, Lcom/ar/music/app/data/db/ProfileDao_Impl$8;->this$0:Lcom/ar/music/app/data/db/ProfileDao_Impl;

    iput-object p2, p0, Lcom/ar/music/app/data/db/ProfileDao_Impl$8;->val$_statement:Landroidx/room/y;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public call()Lcom/ar/music/app/data/db/ProfileEntity;
    .locals 36

    move-object/from16 v1, p0

    .line 2
    iget-object v0, v1, Lcom/ar/music/app/data/db/ProfileDao_Impl$8;->this$0:Lcom/ar/music/app/data/db/ProfileDao_Impl;

    invoke-static {v0}, Lcom/ar/music/app/data/db/ProfileDao_Impl;->a(Lcom/ar/music/app/data/db/ProfileDao_Impl;)Landroidx/room/v;

    move-result-object v0

    iget-object v2, v1, Lcom/ar/music/app/data/db/ProfileDao_Impl$8;->val$_statement:Landroidx/room/y;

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
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 17
    :try_start_1
    const-string v1, "updatedAt"

    invoke-static {v2, v1}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v1

    .line 18
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v16

    const/16 v17, 0x0

    if-eqz v16, :cond_5

    .line 19
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v19

    .line 20
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v20

    .line 21
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v21

    .line 22
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v22

    .line 23
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v23

    .line 24
    invoke-interface {v2, v7}, Landroid/database/Cursor;->isNull(I)Z

    move-result v0

    if-eqz v0, :cond_0

    :goto_0
    move-object/from16 v24, v17

    goto :goto_1

    .line 25
    :cond_0
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v17

    goto :goto_0

    .line 26
    :goto_1
    invoke-interface {v2, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v25

    .line 27
    invoke-interface {v2, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v26

    .line 28
    invoke-interface {v2, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v27

    .line 29
    invoke-interface {v2, v11}, Landroid/database/Cursor;->getInt(I)I

    move-result v0

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v0, :cond_1

    move/from16 v28, v4

    goto :goto_2

    :cond_1
    move/from16 v28, v3

    .line 30
    :goto_2
    invoke-interface {v2, v12}, Landroid/database/Cursor;->getInt(I)I

    move-result v0

    if-eqz v0, :cond_2

    move/from16 v29, v4

    goto :goto_3

    :cond_2
    move/from16 v29, v3

    .line 31
    :goto_3
    invoke-interface {v2, v13}, Landroid/database/Cursor;->getInt(I)I

    move-result v0

    if-eqz v0, :cond_3

    move/from16 v30, v4

    goto :goto_4

    :cond_3
    move/from16 v30, v3

    .line 32
    :goto_4
    invoke-interface {v2, v14}, Landroid/database/Cursor;->getInt(I)I

    move-result v0

    if-eqz v0, :cond_4

    move/from16 v31, v4

    goto :goto_5

    :cond_4
    move/from16 v31, v3

    .line 33
    :goto_5
    invoke-interface {v2, v15}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v32

    .line 34
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v34

    .line 35
    new-instance v17, Lcom/ar/music/app/data/db/ProfileEntity;

    move-object/from16 v18, v17

    invoke-direct/range {v18 .. v35}, Lcom/ar/music/app/data/db/ProfileEntity;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZJJ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_6

    :catchall_0
    move-exception v0

    move-object/from16 v1, p0

    goto :goto_7

    .line 36
    :cond_5
    :goto_6
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    move-object/from16 v1, p0

    .line 37
    iget-object v0, v1, Lcom/ar/music/app/data/db/ProfileDao_Impl$8;->val$_statement:Landroidx/room/y;

    invoke-virtual {v0}, Landroidx/room/y;->c()V

    return-object v17

    :catchall_1
    move-exception v0

    .line 38
    :goto_7
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 39
    iget-object v2, v1, Lcom/ar/music/app/data/db/ProfileDao_Impl$8;->val$_statement:Landroidx/room/y;

    invoke-virtual {v2}, Landroidx/room/y;->c()V

    .line 40
    throw v0
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ar/music/app/data/db/ProfileDao_Impl$8;->call()Lcom/ar/music/app/data/db/ProfileEntity;

    move-result-object v0

    return-object v0
.end method
