.class Lcom/ar/music/app/data/db/ArDatabase_Impl$1;
.super Landroidx/room/w;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/db/ArDatabase_Impl;->createOpenHelper(Landroidx/room/i;)Ly1/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/ar/music/app/data/db/ArDatabase_Impl;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/db/ArDatabase_Impl;I)V
    .locals 0

    iput-object p1, p0, Lcom/ar/music/app/data/db/ArDatabase_Impl$1;->this$0:Lcom/ar/music/app/data/db/ArDatabase_Impl;

    invoke-direct {p0, p2}, Landroidx/room/w;-><init>(I)V

    return-void
.end method


# virtual methods
.method public createAllTables(Ly1/a;)V
    .locals 1

    const-string v0, "CREATE TABLE IF NOT EXISTS `tracks` (`id` TEXT NOT NULL, `videoId` TEXT, `title` TEXT NOT NULL, `artistsJson` TEXT NOT NULL, `artistLine` TEXT NOT NULL, `albumTitle` TEXT NOT NULL, `durationSec` INTEGER NOT NULL, `artworkUrl` TEXT, `plays` TEXT, `explicit` INTEGER NOT NULL, `mood` TEXT NOT NULL, `providerId` TEXT NOT NULL, `paletteKey` TEXT NOT NULL, `artStyle` TEXT NOT NULL, `isDemo` INTEGER NOT NULL, PRIMARY KEY(`id`))"

    invoke-interface {p1, v0}, Ly1/a;->g(Ljava/lang/String;)V

    const-string v0, "CREATE TABLE IF NOT EXISTS `user_playlists` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `description` TEXT NOT NULL, `trackIdsJson` TEXT NOT NULL, `paletteKey` TEXT NOT NULL, `artStyle` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, PRIMARY KEY(`id`))"

    invoke-interface {p1, v0}, Ly1/a;->g(Ljava/lang/String;)V

    const-string v0, "CREATE TABLE IF NOT EXISTS `downloads` (`trackId` TEXT NOT NULL, `videoId` TEXT NOT NULL, `title` TEXT NOT NULL, `artist` TEXT NOT NULL, `filePath` TEXT NOT NULL, `mimeType` TEXT, `quality` TEXT, `sizeBytes` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, PRIMARY KEY(`trackId`))"

    invoke-interface {p1, v0}, Ly1/a;->g(Ljava/lang/String;)V

    const-string v0, "CREATE TABLE IF NOT EXISTS `profiles` (`id` TEXT NOT NULL, `username` TEXT NOT NULL, `displayName` TEXT NOT NULL, `bio` TEXT NOT NULL, `location` TEXT NOT NULL, `avatarFile` TEXT, `themeKey` TEXT NOT NULL, `genresJson` TEXT NOT NULL, `artistsJson` TEXT NOT NULL, `isPrivate` INTEGER NOT NULL, `showListeningHistory` INTEGER NOT NULL, `showRecentlyPlayed` INTEGER NOT NULL, `showProfilePicture` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))"

    invoke-interface {p1, v0}, Ly1/a;->g(Ljava/lang/String;)V

    const-string v0, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"

    invoke-interface {p1, v0}, Ly1/a;->g(Ljava/lang/String;)V

    const-string v0, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'66c6fe135a212413b7c2aa3b0425baa8\')"

    invoke-interface {p1, v0}, Ly1/a;->g(Ljava/lang/String;)V

    return-void
.end method

.method public dropAllTables(Ly1/a;)V
    .locals 1

    const-string v0, "DROP TABLE IF EXISTS `tracks`"

    invoke-interface {p1, v0}, Ly1/a;->g(Ljava/lang/String;)V

    const-string v0, "DROP TABLE IF EXISTS `user_playlists`"

    invoke-interface {p1, v0}, Ly1/a;->g(Ljava/lang/String;)V

    const-string v0, "DROP TABLE IF EXISTS `downloads`"

    invoke-interface {p1, v0}, Ly1/a;->g(Ljava/lang/String;)V

    const-string v0, "DROP TABLE IF EXISTS `profiles`"

    invoke-interface {p1, v0}, Ly1/a;->g(Ljava/lang/String;)V

    iget-object p1, p0, Lcom/ar/music/app/data/db/ArDatabase_Impl$1;->this$0:Lcom/ar/music/app/data/db/ArDatabase_Impl;

    invoke-static {p1}, Lcom/ar/music/app/data/db/ArDatabase_Impl;->access$000(Lcom/ar/music/app/data/db/ArDatabase_Impl;)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_1
    :goto_0
    return-void
.end method

.method public onCreate(Ly1/a;)V
    .locals 1

    iget-object p1, p0, Lcom/ar/music/app/data/db/ArDatabase_Impl$1;->this$0:Lcom/ar/music/app/data/db/ArDatabase_Impl;

    invoke-static {p1}, Lcom/ar/music/app/data/db/ArDatabase_Impl;->access$100(Lcom/ar/music/app/data/db/ArDatabase_Impl;)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_1
    :goto_0
    return-void
.end method

.method public onOpen(Ly1/a;)V
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/ArDatabase_Impl$1;->this$0:Lcom/ar/music/app/data/db/ArDatabase_Impl;

    invoke-static {v0, p1}, Lcom/ar/music/app/data/db/ArDatabase_Impl;->access$202(Lcom/ar/music/app/data/db/ArDatabase_Impl;Ly1/a;)Ly1/a;

    iget-object v0, p0, Lcom/ar/music/app/data/db/ArDatabase_Impl$1;->this$0:Lcom/ar/music/app/data/db/ArDatabase_Impl;

    invoke-static {v0, p1}, Lcom/ar/music/app/data/db/ArDatabase_Impl;->access$300(Lcom/ar/music/app/data/db/ArDatabase_Impl;Ly1/a;)V

    iget-object p1, p0, Lcom/ar/music/app/data/db/ArDatabase_Impl$1;->this$0:Lcom/ar/music/app/data/db/ArDatabase_Impl;

    invoke-static {p1}, Lcom/ar/music/app/data/db/ArDatabase_Impl;->access$400(Lcom/ar/music/app/data/db/ArDatabase_Impl;)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_1
    :goto_0
    return-void
.end method

.method public onPostMigrate(Ly1/a;)V
    .locals 0

    return-void
.end method

.method public onPreMigrate(Ly1/a;)V
    .locals 4

    const-string v0, "db"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Ls2/b;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, Ls2/b;-><init>(I)V

    const-string v1, "SELECT name FROM sqlite_master WHERE type = \'trigger\'"

    invoke-interface {p1, v1}, Ly1/a;->N(Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v1

    :goto_0
    :try_start_0
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    invoke-interface {v1, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ls2/b;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    const/4 v2, 0x0

    invoke-static {v1, v2}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    invoke-static {v0}, Le1/f;->f(Ls2/b;)Ls2/b;

    move-result-object v0

    invoke-virtual {v0, v3}, Ls2/b;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v0

    :cond_1
    :goto_1
    move-object v1, v0

    check-cast v1, LT/x;

    invoke-virtual {v1}, LT/x;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-virtual {v1}, LT/x;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    const-string v2, "triggerName"

    invoke-static {v2, v1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v2, "room_fts_content_sync_"

    invoke-static {v1, v3, v2}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1

    const-string v2, "DROP TRIGGER IF EXISTS "

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v1}, Ly1/a;->g(Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    return-void

    :goto_2
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception v0

    invoke-static {v1, p1}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public onValidateSchema(Ly1/a;)Landroidx/room/x;
    .locals 27

    move-object/from16 v0, p1

    new-instance v1, Ljava/util/HashMap;

    const/16 v2, 0xf

    invoke-direct {v1, v2}, Ljava/util/HashMap;-><init>(I)V

    new-instance v10, Lw1/a;

    const/4 v8, 0x1

    const/4 v4, 0x1

    const-string v5, "id"

    const-string v6, "TEXT"

    const/4 v7, 0x0

    const/4 v9, 0x1

    move-object v3, v10

    invoke-direct/range {v3 .. v9}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v3, "id"

    invoke-virtual {v1, v3, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const/16 v16, 0x0

    const/4 v12, 0x0

    const-string v13, "videoId"

    const-string v14, "TEXT"

    const/4 v15, 0x0

    const/16 v17, 0x1

    move-object v11, v4

    invoke-direct/range {v11 .. v17}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v5, "videoId"

    invoke-virtual {v1, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const/4 v11, 0x1

    const/4 v7, 0x0

    const-string v8, "title"

    const-string v9, "TEXT"

    const/4 v10, 0x0

    const/4 v12, 0x1

    move-object v6, v4

    invoke-direct/range {v6 .. v12}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v6, "title"

    invoke-virtual {v1, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const/4 v8, 0x0

    const-string v9, "artistsJson"

    const-string v10, "TEXT"

    const/4 v11, 0x0

    const/4 v13, 0x1

    move-object v7, v4

    invoke-direct/range {v7 .. v13}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v7, "artistsJson"

    invoke-virtual {v1, v7, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const/4 v9, 0x0

    const-string v10, "artistLine"

    const-string v11, "TEXT"

    const/4 v12, 0x0

    const/4 v14, 0x1

    move-object v8, v4

    invoke-direct/range {v8 .. v14}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v8, "artistLine"

    invoke-virtual {v1, v8, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const/4 v10, 0x0

    const-string v11, "albumTitle"

    const-string v12, "TEXT"

    const/4 v13, 0x0

    const/4 v15, 0x1

    move-object v9, v4

    invoke-direct/range {v9 .. v15}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v8, "albumTitle"

    invoke-virtual {v1, v8, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const-string v11, "durationSec"

    const-string v12, "INTEGER"

    move-object v9, v4

    invoke-direct/range {v9 .. v15}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v8, "durationSec"

    invoke-virtual {v1, v8, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const/4 v14, 0x0

    const-string v11, "artworkUrl"

    const-string v12, "TEXT"

    move-object v9, v4

    invoke-direct/range {v9 .. v15}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v8, "artworkUrl"

    invoke-virtual {v1, v8, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const-string v11, "plays"

    const-string v12, "TEXT"

    move-object v9, v4

    invoke-direct/range {v9 .. v15}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v8, "plays"

    invoke-virtual {v1, v8, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const/4 v14, 0x1

    const-string v11, "explicit"

    const-string v12, "INTEGER"

    move-object v9, v4

    invoke-direct/range {v9 .. v15}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v8, "explicit"

    invoke-virtual {v1, v8, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const-string v11, "mood"

    const-string v12, "TEXT"

    move-object v9, v4

    invoke-direct/range {v9 .. v15}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v8, "mood"

    invoke-virtual {v1, v8, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const-string v11, "providerId"

    const-string v12, "TEXT"

    move-object v9, v4

    invoke-direct/range {v9 .. v15}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v8, "providerId"

    invoke-virtual {v1, v8, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const-string v11, "paletteKey"

    const-string v12, "TEXT"

    move-object v9, v4

    invoke-direct/range {v9 .. v15}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v8, "paletteKey"

    invoke-virtual {v1, v8, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const-string v11, "artStyle"

    const-string v12, "TEXT"

    move-object v9, v4

    invoke-direct/range {v9 .. v15}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v9, "artStyle"

    invoke-virtual {v1, v9, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const/4 v11, 0x0

    const-string v12, "isDemo"

    const-string v13, "INTEGER"

    const/4 v14, 0x0

    const/16 v16, 0x1

    move-object v10, v4

    invoke-direct/range {v10 .. v16}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v10, "isDemo"

    invoke-virtual {v1, v10, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Ljava/util/HashSet;

    const/4 v10, 0x0

    invoke-direct {v4, v10}, Ljava/util/HashSet;-><init>(I)V

    new-instance v11, Ljava/util/HashSet;

    invoke-direct {v11, v10}, Ljava/util/HashSet;-><init>(I)V

    new-instance v12, Lw1/e;

    const-string v13, "tracks"

    invoke-direct {v12, v13, v1, v4, v11}, Lw1/e;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/AbstractSet;Ljava/util/AbstractSet;)V

    invoke-static {v0, v13}, Lw1/e;->a(Ly1/a;Ljava/lang/String;)Lw1/e;

    move-result-object v1

    invoke-virtual {v12, v1}, Lw1/e;->equals(Ljava/lang/Object;)Z

    move-result v4

    const-string v11, "\n Found:\n"

    if-nez v4, :cond_0

    new-instance v0, Landroidx/room/x;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "tracks(com.ar.music.app.data.db.TrackEntity).\n Expected:\n"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, v10}, Landroidx/room/x;-><init>(Ljava/lang/String;Z)V

    return-object v0

    :cond_0
    new-instance v1, Ljava/util/HashMap;

    const/4 v4, 0x7

    invoke-direct {v1, v4}, Ljava/util/HashMap;-><init>(I)V

    new-instance v4, Lw1/a;

    const/16 v17, 0x1

    const/4 v13, 0x1

    const-string v14, "id"

    const-string v15, "TEXT"

    const/16 v16, 0x0

    const/16 v18, 0x1

    move-object v12, v4

    invoke-direct/range {v12 .. v18}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const/16 v24, 0x1

    const/16 v20, 0x0

    const-string v21, "name"

    const-string v22, "TEXT"

    const/16 v23, 0x0

    const/16 v25, 0x1

    move-object/from16 v19, v4

    invoke-direct/range {v19 .. v25}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v12, "name"

    invoke-virtual {v1, v12, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const/4 v14, 0x0

    const-string v15, "description"

    const-string v16, "TEXT"

    const/16 v17, 0x0

    const/16 v19, 0x1

    move-object v13, v4

    invoke-direct/range {v13 .. v19}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v12, "description"

    invoke-virtual {v1, v12, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const-string v15, "trackIdsJson"

    const-string v16, "TEXT"

    move-object v13, v4

    invoke-direct/range {v13 .. v19}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v12, "trackIdsJson"

    invoke-virtual {v1, v12, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const-string v15, "paletteKey"

    const-string v16, "TEXT"

    move-object v13, v4

    invoke-direct/range {v13 .. v19}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    invoke-virtual {v1, v8, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const/16 v21, 0x0

    const-string v22, "artStyle"

    const-string v23, "TEXT"

    const/16 v24, 0x0

    const/16 v26, 0x1

    move-object/from16 v20, v4

    invoke-direct/range {v20 .. v26}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    invoke-virtual {v1, v9, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const/16 v17, 0x1

    const/4 v13, 0x0

    const-string v14, "createdAt"

    const-string v15, "INTEGER"

    const/16 v16, 0x0

    move-object v12, v4

    invoke-direct/range {v12 .. v18}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v8, "createdAt"

    invoke-virtual {v1, v8, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Ljava/util/HashSet;

    invoke-direct {v4, v10}, Ljava/util/HashSet;-><init>(I)V

    new-instance v9, Ljava/util/HashSet;

    invoke-direct {v9, v10}, Ljava/util/HashSet;-><init>(I)V

    new-instance v12, Lw1/e;

    const-string v13, "user_playlists"

    invoke-direct {v12, v13, v1, v4, v9}, Lw1/e;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/AbstractSet;Ljava/util/AbstractSet;)V

    invoke-static {v0, v13}, Lw1/e;->a(Ly1/a;Ljava/lang/String;)Lw1/e;

    move-result-object v1

    invoke-virtual {v12, v1}, Lw1/e;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1

    new-instance v0, Landroidx/room/x;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "user_playlists(com.ar.music.app.data.db.PlaylistEntity).\n Expected:\n"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, v10}, Landroidx/room/x;-><init>(Ljava/lang/String;Z)V

    return-object v0

    :cond_1
    new-instance v1, Ljava/util/HashMap;

    const/16 v4, 0x9

    invoke-direct {v1, v4}, Ljava/util/HashMap;-><init>(I)V

    new-instance v4, Lw1/a;

    const/16 v17, 0x1

    const/4 v13, 0x1

    const-string v14, "trackId"

    const-string v15, "TEXT"

    const/16 v16, 0x0

    const/16 v18, 0x1

    move-object v12, v4

    invoke-direct/range {v12 .. v18}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v9, "trackId"

    invoke-virtual {v1, v9, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const/4 v13, 0x0

    const-string v14, "videoId"

    const-string v15, "TEXT"

    move-object v12, v4

    invoke-direct/range {v12 .. v18}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    invoke-virtual {v1, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const/16 v24, 0x1

    const/16 v20, 0x0

    const-string v21, "title"

    const-string v22, "TEXT"

    const/16 v23, 0x0

    const/16 v25, 0x1

    move-object/from16 v19, v4

    invoke-direct/range {v19 .. v25}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    invoke-virtual {v1, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const-string v14, "artist"

    const-string v15, "TEXT"

    move-object v12, v4

    invoke-direct/range {v12 .. v18}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v5, "artist"

    invoke-virtual {v1, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const-string v14, "filePath"

    const-string v15, "TEXT"

    move-object v12, v4

    invoke-direct/range {v12 .. v18}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v5, "filePath"

    invoke-virtual {v1, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const/16 v17, 0x0

    const-string v14, "mimeType"

    const-string v15, "TEXT"

    move-object v12, v4

    invoke-direct/range {v12 .. v18}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v5, "mimeType"

    invoke-virtual {v1, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const-string v14, "quality"

    const-string v15, "TEXT"

    move-object v12, v4

    invoke-direct/range {v12 .. v18}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v5, "quality"

    invoke-virtual {v1, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const/16 v17, 0x1

    const-string v14, "sizeBytes"

    const-string v15, "INTEGER"

    move-object v12, v4

    invoke-direct/range {v12 .. v18}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v5, "sizeBytes"

    invoke-virtual {v1, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Lw1/a;

    const-string v14, "createdAt"

    const-string v15, "INTEGER"

    move-object v12, v4

    invoke-direct/range {v12 .. v18}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    invoke-virtual {v1, v8, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, Ljava/util/HashSet;

    invoke-direct {v4, v10}, Ljava/util/HashSet;-><init>(I)V

    new-instance v5, Ljava/util/HashSet;

    invoke-direct {v5, v10}, Ljava/util/HashSet;-><init>(I)V

    new-instance v6, Lw1/e;

    const-string v9, "downloads"

    invoke-direct {v6, v9, v1, v4, v5}, Lw1/e;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/AbstractSet;Ljava/util/AbstractSet;)V

    invoke-static {v0, v9}, Lw1/e;->a(Ly1/a;Ljava/lang/String;)Lw1/e;

    move-result-object v1

    invoke-virtual {v6, v1}, Lw1/e;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2

    new-instance v0, Landroidx/room/x;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "downloads(com.ar.music.app.data.db.DownloadEntity).\n Expected:\n"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, v10}, Landroidx/room/x;-><init>(Ljava/lang/String;Z)V

    return-object v0

    :cond_2
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1, v2}, Ljava/util/HashMap;-><init>(I)V

    new-instance v2, Lw1/a;

    const-string v14, "id"

    const-string v15, "TEXT"

    const/16 v16, 0x0

    const/16 v18, 0x1

    const/16 v17, 0x1

    const/4 v13, 0x1

    move-object v12, v2

    invoke-direct/range {v12 .. v18}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lw1/a;

    const-string v21, "username"

    const-string v22, "TEXT"

    const/16 v23, 0x0

    const/16 v25, 0x1

    const/16 v24, 0x1

    const/16 v20, 0x0

    move-object/from16 v19, v2

    invoke-direct/range {v19 .. v25}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v3, "username"

    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lw1/a;

    const-string v14, "displayName"

    const-string v15, "TEXT"

    const/4 v13, 0x0

    move-object v12, v2

    invoke-direct/range {v12 .. v18}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v3, "displayName"

    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lw1/a;

    const-string v14, "bio"

    const-string v15, "TEXT"

    move-object v12, v2

    invoke-direct/range {v12 .. v18}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v3, "bio"

    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lw1/a;

    const-string v14, "location"

    const-string v15, "TEXT"

    move-object v12, v2

    invoke-direct/range {v12 .. v18}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v3, "location"

    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lw1/a;

    const-string v14, "avatarFile"

    const-string v15, "TEXT"

    const/16 v17, 0x0

    move-object v12, v2

    invoke-direct/range {v12 .. v18}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v3, "avatarFile"

    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lw1/a;

    const-string v14, "themeKey"

    const-string v15, "TEXT"

    const/16 v17, 0x1

    move-object v12, v2

    invoke-direct/range {v12 .. v18}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v3, "themeKey"

    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lw1/a;

    const-string v14, "genresJson"

    const-string v15, "TEXT"

    move-object v12, v2

    invoke-direct/range {v12 .. v18}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v3, "genresJson"

    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lw1/a;

    const-string v14, "artistsJson"

    const-string v15, "TEXT"

    move-object v12, v2

    invoke-direct/range {v12 .. v18}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    invoke-virtual {v1, v7, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lw1/a;

    const-string v21, "isPrivate"

    const-string v22, "INTEGER"

    move-object/from16 v19, v2

    invoke-direct/range {v19 .. v25}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v3, "isPrivate"

    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lw1/a;

    const-string v14, "showListeningHistory"

    const-string v15, "INTEGER"

    move-object v12, v2

    invoke-direct/range {v12 .. v18}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v3, "showListeningHistory"

    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lw1/a;

    const-string v14, "showRecentlyPlayed"

    const-string v15, "INTEGER"

    move-object v12, v2

    invoke-direct/range {v12 .. v18}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v3, "showRecentlyPlayed"

    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lw1/a;

    const-string v14, "showProfilePicture"

    const-string v15, "INTEGER"

    move-object v12, v2

    invoke-direct/range {v12 .. v18}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v3, "showProfilePicture"

    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lw1/a;

    const-string v14, "createdAt"

    const-string v15, "INTEGER"

    move-object v12, v2

    invoke-direct/range {v12 .. v18}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    invoke-virtual {v1, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lw1/a;

    const-string v21, "updatedAt"

    const-string v22, "INTEGER"

    move-object/from16 v19, v2

    invoke-direct/range {v19 .. v25}, Lw1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    const-string v3, "updatedAt"

    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Ljava/util/HashSet;

    invoke-direct {v2, v10}, Ljava/util/HashSet;-><init>(I)V

    new-instance v3, Ljava/util/HashSet;

    invoke-direct {v3, v10}, Ljava/util/HashSet;-><init>(I)V

    new-instance v4, Lw1/e;

    const-string v5, "profiles"

    invoke-direct {v4, v5, v1, v2, v3}, Lw1/e;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/AbstractSet;Ljava/util/AbstractSet;)V

    invoke-static {v0, v5}, Lw1/e;->a(Ly1/a;Ljava/lang/String;)Lw1/e;

    move-result-object v0

    invoke-virtual {v4, v0}, Lw1/e;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    new-instance v1, Landroidx/room/x;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "profiles(com.ar.music.app.data.db.ProfileEntity).\n Expected:\n"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0, v10}, Landroidx/room/x;-><init>(Ljava/lang/String;Z)V

    return-object v1

    :cond_3
    new-instance v0, Landroidx/room/x;

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1}, Landroidx/room/x;-><init>(Ljava/lang/String;Z)V

    return-object v0
.end method
