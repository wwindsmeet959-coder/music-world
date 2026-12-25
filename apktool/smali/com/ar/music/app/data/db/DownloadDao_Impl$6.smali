.class Lcom/ar/music/app/data/db/DownloadDao_Impl$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/db/DownloadDao_Impl;->observeAll()LT2/f;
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
        "Lcom/ar/music/app/data/db/DownloadEntity;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/ar/music/app/data/db/DownloadDao_Impl;

.field final synthetic val$_statement:Landroidx/room/y;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/db/DownloadDao_Impl;Landroidx/room/y;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ar/music/app/data/db/DownloadDao_Impl$6;->this$0:Lcom/ar/music/app/data/db/DownloadDao_Impl;

    iput-object p2, p0, Lcom/ar/music/app/data/db/DownloadDao_Impl$6;->val$_statement:Landroidx/room/y;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ar/music/app/data/db/DownloadDao_Impl$6;->call()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public call()Ljava/util/List;
    .locals 25
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/db/DownloadEntity;",
            ">;"
        }
    .end annotation

    move-object/from16 v1, p0

    .line 2
    iget-object v0, v1, Lcom/ar/music/app/data/db/DownloadDao_Impl$6;->this$0:Lcom/ar/music/app/data/db/DownloadDao_Impl;

    invoke-static {v0}, Lcom/ar/music/app/data/db/DownloadDao_Impl;->a(Lcom/ar/music/app/data/db/DownloadDao_Impl;)Landroidx/room/v;

    move-result-object v0

    iget-object v2, v1, Lcom/ar/music/app/data/db/DownloadDao_Impl$6;->val$_statement:Landroidx/room/y;

    invoke-static {v0, v2}, Ld1/d;->n(Landroidx/room/v;Ly1/d;)Landroid/database/Cursor;

    move-result-object v2

    .line 3
    :try_start_0
    const-string v0, "trackId"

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
    const-string v5, "artist"

    invoke-static {v2, v5}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    .line 7
    const-string v6, "filePath"

    invoke-static {v2, v6}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v6

    .line 8
    const-string v7, "mimeType"

    invoke-static {v2, v7}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v7

    .line 9
    const-string v8, "quality"

    invoke-static {v2, v8}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v8

    .line 10
    const-string v9, "sizeBytes"

    invoke-static {v2, v9}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v9

    .line 11
    const-string v10, "createdAt"

    invoke-static {v2, v10}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v10

    .line 12
    new-instance v11, Ljava/util/ArrayList;

    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    move-result v12

    invoke-direct {v11, v12}, Ljava/util/ArrayList;-><init>(I)V

    .line 13
    :goto_0
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    move-result v12

    if-eqz v12, :cond_2

    .line 14
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v14

    .line 15
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v15

    .line 16
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v16

    .line 17
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v17

    .line 18
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v18

    .line 19
    invoke-interface {v2, v7}, Landroid/database/Cursor;->isNull(I)Z

    move-result v12

    const/4 v13, 0x0

    if-eqz v12, :cond_0

    move-object/from16 v19, v13

    goto :goto_1

    .line 20
    :cond_0
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v12

    move-object/from16 v19, v12

    .line 21
    :goto_1
    invoke-interface {v2, v8}, Landroid/database/Cursor;->isNull(I)Z

    move-result v12

    if-eqz v12, :cond_1

    move-object/from16 v20, v13

    goto :goto_2

    .line 22
    :cond_1
    invoke-interface {v2, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v12

    move-object/from16 v20, v12

    .line 23
    :goto_2
    invoke-interface {v2, v9}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v21

    .line 24
    invoke-interface {v2, v10}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v23

    .line 25
    new-instance v12, Lcom/ar/music/app/data/db/DownloadEntity;

    move-object v13, v12

    invoke-direct/range {v13 .. v24}, Lcom/ar/music/app/data/db/DownloadEntity;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJ)V

    .line 26
    invoke-virtual {v11, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_3

    .line 27
    :cond_2
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    return-object v11

    :goto_3
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 28
    throw v0
.end method

.method public finalize()V
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/DownloadDao_Impl$6;->val$_statement:Landroidx/room/y;

    invoke-virtual {v0}, Landroidx/room/y;->c()V

    return-void
.end method
