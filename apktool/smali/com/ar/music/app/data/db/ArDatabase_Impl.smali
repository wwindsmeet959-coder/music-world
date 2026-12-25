.class public final Lcom/ar/music/app/data/db/ArDatabase_Impl;
.super Lcom/ar/music/app/data/db/ArDatabase;
.source "SourceFile"


# instance fields
.field private volatile _downloadDao:Lcom/ar/music/app/data/db/DownloadDao;

.field private volatile _playlistDao:Lcom/ar/music/app/data/db/PlaylistDao;

.field private volatile _profileDao:Lcom/ar/music/app/data/db/ProfileDao;

.field private volatile _trackDao:Lcom/ar/music/app/data/db/TrackDao;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/ar/music/app/data/db/ArDatabase;-><init>()V

    return-void
.end method

.method public static synthetic access$000(Lcom/ar/music/app/data/db/ArDatabase_Impl;)Ljava/util/List;
    .locals 0

    iget-object p0, p0, Landroidx/room/v;->mCallbacks:Ljava/util/List;

    return-object p0
.end method

.method public static synthetic access$100(Lcom/ar/music/app/data/db/ArDatabase_Impl;)Ljava/util/List;
    .locals 0

    iget-object p0, p0, Landroidx/room/v;->mCallbacks:Ljava/util/List;

    return-object p0
.end method

.method public static synthetic access$202(Lcom/ar/music/app/data/db/ArDatabase_Impl;Ly1/a;)Ly1/a;
    .locals 0

    iput-object p1, p0, Landroidx/room/v;->mDatabase:Ly1/a;

    return-object p1
.end method

.method public static synthetic access$300(Lcom/ar/music/app/data/db/ArDatabase_Impl;Ly1/a;)V
    .locals 0

    invoke-virtual {p0, p1}, Landroidx/room/v;->internalInitInvalidationTracker(Ly1/a;)V

    return-void
.end method

.method public static synthetic access$400(Lcom/ar/music/app/data/db/ArDatabase_Impl;)Ljava/util/List;
    .locals 0

    iget-object p0, p0, Landroidx/room/v;->mCallbacks:Ljava/util/List;

    return-object p0
.end method


# virtual methods
.method public clearAllTables()V
    .locals 4

    const-string v0, "VACUUM"

    const-string v1, "PRAGMA wal_checkpoint(FULL)"

    invoke-super {p0}, Landroidx/room/v;->assertNotMainThread()V

    invoke-super {p0}, Landroidx/room/v;->getOpenHelper()Ly1/b;

    move-result-object v2

    check-cast v2, Lz1/g;

    invoke-virtual {v2}, Lz1/g;->b()Ly1/a;

    move-result-object v2

    :try_start_0
    invoke-super {p0}, Landroidx/room/v;->beginTransaction()V

    const-string v3, "DELETE FROM `tracks`"

    invoke-interface {v2, v3}, Ly1/a;->g(Ljava/lang/String;)V

    const-string v3, "DELETE FROM `user_playlists`"

    invoke-interface {v2, v3}, Ly1/a;->g(Ljava/lang/String;)V

    const-string v3, "DELETE FROM `downloads`"

    invoke-interface {v2, v3}, Ly1/a;->g(Ljava/lang/String;)V

    const-string v3, "DELETE FROM `profiles`"

    invoke-interface {v2, v3}, Ly1/a;->g(Ljava/lang/String;)V

    invoke-super {p0}, Landroidx/room/v;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-super {p0}, Landroidx/room/v;->endTransaction()V

    invoke-interface {v2, v1}, Ly1/a;->N(Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v1

    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    invoke-interface {v2}, Ly1/a;->y()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-interface {v2, v0}, Ly1/a;->g(Ljava/lang/String;)V

    :cond_0
    return-void

    :catchall_0
    move-exception v3

    invoke-super {p0}, Landroidx/room/v;->endTransaction()V

    invoke-interface {v2, v1}, Ly1/a;->N(Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v1

    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    invoke-interface {v2}, Ly1/a;->y()Z

    move-result v1

    if-nez v1, :cond_1

    invoke-interface {v2, v0}, Ly1/a;->g(Ljava/lang/String;)V

    :cond_1
    throw v3
.end method

.method public createInvalidationTracker()Landroidx/room/r;
    .locals 7

    new-instance v0, Ljava/util/HashMap;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2, v1}, Ljava/util/HashMap;-><init>(I)V

    new-instance v1, Landroidx/room/r;

    const-string v3, "tracks"

    const-string v4, "user_playlists"

    const-string v5, "downloads"

    const-string v6, "profiles"

    filled-new-array {v3, v4, v5, v6}, [Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, p0, v0, v2, v3}, Landroidx/room/r;-><init>(Lcom/ar/music/app/data/db/ArDatabase_Impl;Ljava/util/HashMap;Ljava/util/HashMap;[Ljava/lang/String;)V

    return-object v1
.end method

.method public createOpenHelper(Landroidx/room/i;)Ly1/b;
    .locals 3

    new-instance v0, LC/l;

    new-instance v1, Lcom/ar/music/app/data/db/ArDatabase_Impl$1;

    const/4 v2, 0x2

    invoke-direct {v1, p0, v2}, Lcom/ar/music/app/data/db/ArDatabase_Impl$1;-><init>(Lcom/ar/music/app/data/db/ArDatabase_Impl;I)V

    invoke-direct {v0, p1, v1}, LC/l;-><init>(Landroidx/room/i;Landroidx/room/w;)V

    iget-object p1, p1, Landroidx/room/i;->a:Landroid/content/Context;

    const-string v1, "context"

    invoke-static {v1, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v1, Lz1/g;

    const-string v2, "ar-music-native.db"

    invoke-direct {v1, p1, v2, v0}, Lz1/g;-><init>(Landroid/content/Context;Ljava/lang/String;LC/l;)V

    return-object v1
.end method

.method public downloadDao()Lcom/ar/music/app/data/db/DownloadDao;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/ArDatabase_Impl;->_downloadDao:Lcom/ar/music/app/data/db/DownloadDao;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/ar/music/app/data/db/ArDatabase_Impl;->_downloadDao:Lcom/ar/music/app/data/db/DownloadDao;

    return-object v0

    :cond_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lcom/ar/music/app/data/db/ArDatabase_Impl;->_downloadDao:Lcom/ar/music/app/data/db/DownloadDao;

    if-nez v0, :cond_1

    new-instance v0, Lcom/ar/music/app/data/db/DownloadDao_Impl;

    invoke-direct {v0, p0}, Lcom/ar/music/app/data/db/DownloadDao_Impl;-><init>(Landroidx/room/v;)V

    iput-object v0, p0, Lcom/ar/music/app/data/db/ArDatabase_Impl;->_downloadDao:Lcom/ar/music/app/data/db/DownloadDao;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/ar/music/app/data/db/ArDatabase_Impl;->_downloadDao:Lcom/ar/music/app/data/db/DownloadDao;

    monitor-exit p0

    return-object v0

    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public getAutoMigrations(Ljava/util/Map;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/util/List<",
            "Lv1/a;",
            ">;"
        }
    .end annotation

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    return-object p1
.end method

.method public getRequiredAutoMigrationSpecs()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/Class<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    return-object v0
.end method

.method public getRequiredTypeConverters()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "*>;>;>;"
        }
    .end annotation

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    const-class v1, Lcom/ar/music/app/data/db/TrackDao;

    invoke-static {}, Lcom/ar/music/app/data/db/TrackDao_Impl;->getRequiredConverters()Ljava/util/List;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-class v1, Lcom/ar/music/app/data/db/PlaylistDao;

    invoke-static {}, Lcom/ar/music/app/data/db/PlaylistDao_Impl;->getRequiredConverters()Ljava/util/List;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-class v1, Lcom/ar/music/app/data/db/DownloadDao;

    invoke-static {}, Lcom/ar/music/app/data/db/DownloadDao_Impl;->getRequiredConverters()Ljava/util/List;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-class v1, Lcom/ar/music/app/data/db/ProfileDao;

    invoke-static {}, Lcom/ar/music/app/data/db/ProfileDao_Impl;->getRequiredConverters()Ljava/util/List;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public playlistDao()Lcom/ar/music/app/data/db/PlaylistDao;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/ArDatabase_Impl;->_playlistDao:Lcom/ar/music/app/data/db/PlaylistDao;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/ar/music/app/data/db/ArDatabase_Impl;->_playlistDao:Lcom/ar/music/app/data/db/PlaylistDao;

    return-object v0

    :cond_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lcom/ar/music/app/data/db/ArDatabase_Impl;->_playlistDao:Lcom/ar/music/app/data/db/PlaylistDao;

    if-nez v0, :cond_1

    new-instance v0, Lcom/ar/music/app/data/db/PlaylistDao_Impl;

    invoke-direct {v0, p0}, Lcom/ar/music/app/data/db/PlaylistDao_Impl;-><init>(Landroidx/room/v;)V

    iput-object v0, p0, Lcom/ar/music/app/data/db/ArDatabase_Impl;->_playlistDao:Lcom/ar/music/app/data/db/PlaylistDao;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/ar/music/app/data/db/ArDatabase_Impl;->_playlistDao:Lcom/ar/music/app/data/db/PlaylistDao;

    monitor-exit p0

    return-object v0

    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public profileDao()Lcom/ar/music/app/data/db/ProfileDao;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/ArDatabase_Impl;->_profileDao:Lcom/ar/music/app/data/db/ProfileDao;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/ar/music/app/data/db/ArDatabase_Impl;->_profileDao:Lcom/ar/music/app/data/db/ProfileDao;

    return-object v0

    :cond_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lcom/ar/music/app/data/db/ArDatabase_Impl;->_profileDao:Lcom/ar/music/app/data/db/ProfileDao;

    if-nez v0, :cond_1

    new-instance v0, Lcom/ar/music/app/data/db/ProfileDao_Impl;

    invoke-direct {v0, p0}, Lcom/ar/music/app/data/db/ProfileDao_Impl;-><init>(Landroidx/room/v;)V

    iput-object v0, p0, Lcom/ar/music/app/data/db/ArDatabase_Impl;->_profileDao:Lcom/ar/music/app/data/db/ProfileDao;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/ar/music/app/data/db/ArDatabase_Impl;->_profileDao:Lcom/ar/music/app/data/db/ProfileDao;

    monitor-exit p0

    return-object v0

    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public trackDao()Lcom/ar/music/app/data/db/TrackDao;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/db/ArDatabase_Impl;->_trackDao:Lcom/ar/music/app/data/db/TrackDao;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/ar/music/app/data/db/ArDatabase_Impl;->_trackDao:Lcom/ar/music/app/data/db/TrackDao;

    return-object v0

    :cond_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lcom/ar/music/app/data/db/ArDatabase_Impl;->_trackDao:Lcom/ar/music/app/data/db/TrackDao;

    if-nez v0, :cond_1

    new-instance v0, Lcom/ar/music/app/data/db/TrackDao_Impl;

    invoke-direct {v0, p0}, Lcom/ar/music/app/data/db/TrackDao_Impl;-><init>(Landroidx/room/v;)V

    iput-object v0, p0, Lcom/ar/music/app/data/db/ArDatabase_Impl;->_trackDao:Lcom/ar/music/app/data/db/TrackDao;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/ar/music/app/data/db/ArDatabase_Impl;->_trackDao:Lcom/ar/music/app/data/db/TrackDao;

    monitor-exit p0

    return-object v0

    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method
