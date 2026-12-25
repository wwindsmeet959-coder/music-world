.class Lcom/ar/music/app/data/db/PlaylistDao_Impl$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/db/PlaylistDao_Impl;->observeAll()LT2/f;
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
        "Lcom/ar/music/app/data/db/PlaylistEntity;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/ar/music/app/data/db/PlaylistDao_Impl;

.field final synthetic val$_statement:Landroidx/room/y;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/db/PlaylistDao_Impl;Landroidx/room/y;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ar/music/app/data/db/PlaylistDao_Impl$6;->this$0:Lcom/ar/music/app/data/db/PlaylistDao_Impl;

    iput-object p2, p0, Lcom/ar/music/app/data/db/PlaylistDao_Impl$6;->val$_statement:Landroidx/room/y;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ar/music/app/data/db/PlaylistDao_Impl$6;->call()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public call()Ljava/util/List;
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/db/PlaylistEntity;",
            ">;"
        }
    .end annotation

    move-object/from16 v1, p0

    .line 2
    iget-object v0, v1, Lcom/ar/music/app/data/db/PlaylistDao_Impl$6;->this$0:Lcom/ar/music/app/data/db/PlaylistDao_Impl;

    invoke-static {v0}, Lcom/ar/music/app/data/db/PlaylistDao_Impl;->a(Lcom/ar/music/app/data/db/PlaylistDao_Impl;)Landroidx/room/v;

    move-result-object v0

    iget-object v2, v1, Lcom/ar/music/app/data/db/PlaylistDao_Impl$6;->val$_statement:Landroidx/room/y;

    invoke-static {v0, v2}, Ld1/d;->n(Landroidx/room/v;Ly1/d;)Landroid/database/Cursor;

    move-result-object v2

    .line 3
    :try_start_0
    const-string v0, "id"

    invoke-static {v2, v0}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v0

    .line 4
    const-string v3, "name"

    invoke-static {v2, v3}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v3

    .line 5
    const-string v4, "description"

    invoke-static {v2, v4}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v4

    .line 6
    const-string v5, "trackIdsJson"

    invoke-static {v2, v5}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    .line 7
    const-string v6, "paletteKey"

    invoke-static {v2, v6}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v6

    .line 8
    const-string v7, "artStyle"

    invoke-static {v2, v7}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v7

    .line 9
    const-string v8, "createdAt"

    invoke-static {v2, v8}, Lf/b;->j(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v8

    .line 10
    new-instance v9, Ljava/util/ArrayList;

    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    move-result v10

    invoke-direct {v9, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 11
    :goto_0
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    move-result v10

    if-eqz v10, :cond_0

    .line 12
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v12

    .line 13
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v13

    .line 14
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v14

    .line 15
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v15

    .line 16
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v16

    .line 17
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v17

    .line 18
    invoke-interface {v2, v8}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v18

    .line 19
    new-instance v10, Lcom/ar/music/app/data/db/PlaylistEntity;

    move-object v11, v10

    invoke-direct/range {v11 .. v19}, Lcom/ar/music/app/data/db/PlaylistEntity;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 20
    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    .line 21
    :cond_0
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    return-object v9

    :goto_1
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 22
    throw v0
.end method

.method public finalize()V
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/PlaylistDao_Impl$6;->val$_statement:Landroidx/room/y;

    invoke-virtual {v0}, Landroidx/room/y;->c()V

    return-void
.end method
