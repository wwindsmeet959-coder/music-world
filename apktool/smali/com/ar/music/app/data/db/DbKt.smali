.class public final Lcom/ar/music/app/data/db/DbKt;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final artistsSerializer:Lkotlinx/serialization/KSerializer;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/serialization/KSerializer;"
        }
    .end annotation
.end field

.field private static final profileListSerializer:Lkotlinx/serialization/KSerializer;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/serialization/KSerializer;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, Ld3/a0;->a:Ld3/a0;

    new-instance v1, Ld3/c;

    invoke-direct {v1, v0}, Ld3/c;-><init>(Lkotlinx/serialization/KSerializer;)V

    sput-object v1, Lcom/ar/music/app/data/db/DbKt;->artistsSerializer:Lkotlinx/serialization/KSerializer;

    new-instance v1, Ld3/c;

    invoke-direct {v1, v0}, Ld3/c;-><init>(Lkotlinx/serialization/KSerializer;)V

    sput-object v1, Lcom/ar/music/app/data/db/DbKt;->profileListSerializer:Lkotlinx/serialization/KSerializer;

    return-void
.end method

.method public static final toEntity(Lcom/ar/music/app/data/UserPlaylist;)Lcom/ar/music/app/data/db/PlaylistEntity;
    .locals 10

    const-string v0, "<this>"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 18
    new-instance v0, Lcom/ar/music/app/data/db/PlaylistEntity;

    .line 19
    invoke-virtual {p0}, Lcom/ar/music/app/data/UserPlaylist;->getId()Ljava/lang/String;

    move-result-object v2

    .line 20
    invoke-virtual {p0}, Lcom/ar/music/app/data/UserPlaylist;->getName()Ljava/lang/String;

    move-result-object v3

    .line 21
    invoke-virtual {p0}, Lcom/ar/music/app/data/UserPlaylist;->getDescription()Ljava/lang/String;

    move-result-object v4

    .line 22
    sget-object v1, Le3/c;->d:Le3/b;

    sget-object v5, Lcom/ar/music/app/data/db/DbKt;->artistsSerializer:Lkotlinx/serialization/KSerializer;

    invoke-virtual {p0}, Lcom/ar/music/app/data/UserPlaylist;->getTrackIds()Ljava/util/List;

    move-result-object v6

    invoke-virtual {v1, v5, v6}, Le3/c;->b(Lkotlinx/serialization/KSerializer;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    .line 23
    invoke-virtual {p0}, Lcom/ar/music/app/data/UserPlaylist;->getPaletteKey()Ljava/lang/String;

    move-result-object v6

    .line 24
    invoke-virtual {p0}, Lcom/ar/music/app/data/UserPlaylist;->getArtStyle()Ljava/lang/String;

    move-result-object v7

    .line 25
    invoke-virtual {p0}, Lcom/ar/music/app/data/UserPlaylist;->getCreatedAt()J

    move-result-wide v8

    move-object v1, v0

    .line 26
    invoke-direct/range {v1 .. v9}, Lcom/ar/music/app/data/db/PlaylistEntity;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    return-object v0
.end method

.method public static final toEntity(Lcom/ar/music/app/data/UserProfile;)Lcom/ar/music/app/data/db/ProfileEntity;
    .locals 20

    const-string v0, "<this>"

    move-object/from16 v1, p0

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 27
    new-instance v0, Lcom/ar/music/app/data/db/ProfileEntity;

    move-object v2, v0

    .line 28
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserProfile;->getId()Ljava/lang/String;

    move-result-object v3

    .line 29
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserProfile;->getUsername()Ljava/lang/String;

    move-result-object v4

    .line 30
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserProfile;->getDisplayName()Ljava/lang/String;

    move-result-object v5

    .line 31
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserProfile;->getBio()Ljava/lang/String;

    move-result-object v6

    .line 32
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserProfile;->getLocation()Ljava/lang/String;

    move-result-object v7

    .line 33
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserProfile;->getAvatarFile()Ljava/lang/String;

    move-result-object v8

    .line 34
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserProfile;->getThemeKey()Ljava/lang/String;

    move-result-object v9

    .line 35
    sget-object v11, Le3/c;->d:Le3/b;

    sget-object v12, Lcom/ar/music/app/data/db/DbKt;->profileListSerializer:Lkotlinx/serialization/KSerializer;

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserProfile;->getGenres()Ljava/util/List;

    move-result-object v10

    invoke-virtual {v11, v12, v10}, Le3/c;->b(Lkotlinx/serialization/KSerializer;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v10

    .line 36
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserProfile;->getFavoriteArtists()Ljava/util/List;

    move-result-object v13

    invoke-virtual {v11, v12, v13}, Le3/c;->b(Lkotlinx/serialization/KSerializer;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v11

    .line 37
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserProfile;->isPrivate()Z

    move-result v12

    .line 38
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserProfile;->getShowListeningHistory()Z

    move-result v13

    .line 39
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserProfile;->getShowRecentlyPlayed()Z

    move-result v14

    .line 40
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserProfile;->getShowProfilePicture()Z

    move-result v15

    .line 41
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserProfile;->getCreatedAt()J

    move-result-wide v16

    .line 42
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserProfile;->getUpdatedAt()J

    move-result-wide v18

    .line 43
    invoke-direct/range {v2 .. v19}, Lcom/ar/music/app/data/db/ProfileEntity;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZJJ)V

    return-object v0
.end method

.method public static final toEntity(Lcom/ar/music/app/data/Track;)Lcom/ar/music/app/data/db/TrackEntity;
    .locals 17

    const-string v0, "<this>"

    move-object/from16 v1, p0

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1
    new-instance v0, Lcom/ar/music/app/data/db/TrackEntity;

    .line 2
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v2

    .line 3
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getVideoId()Ljava/lang/String;

    move-result-object v3

    .line 4
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v4

    .line 5
    sget-object v5, Le3/c;->d:Le3/b;

    sget-object v6, Lcom/ar/music/app/data/db/DbKt;->artistsSerializer:Lkotlinx/serialization/KSerializer;

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getArtists()Ljava/util/List;

    move-result-object v7

    invoke-virtual {v5, v6, v7}, Le3/c;->b(Lkotlinx/serialization/KSerializer;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    .line 6
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getArtistLine()Ljava/lang/String;

    move-result-object v6

    .line 7
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getAlbumTitle()Ljava/lang/String;

    move-result-object v7

    .line 8
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getDurationSec()I

    move-result v8

    .line 9
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getArtworkUrl()Ljava/lang/String;

    move-result-object v9

    .line 10
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getPlays()Ljava/lang/String;

    move-result-object v10

    .line 11
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getExplicit()Z

    move-result v11

    .line 12
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getMood()Ljava/lang/String;

    move-result-object v12

    .line 13
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getProviderId()Ljava/lang/String;

    move-result-object v13

    .line 14
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getPaletteKey()Ljava/lang/String;

    move-result-object v14

    .line 15
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getArtStyle()Ljava/lang/String;

    move-result-object v15

    .line 16
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->isDemo()Z

    move-result v16

    move-object v1, v0

    .line 17
    invoke-direct/range {v1 .. v16}, Lcom/ar/music/app/data/db/TrackEntity;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    return-object v0
.end method

.method public static final toModel(Lcom/ar/music/app/data/db/DownloadEntity;)Lcom/ar/music/app/data/DownloadRecord;
    .locals 13

    const-string v0, "<this>"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 11
    new-instance v0, Lcom/ar/music/app/data/DownloadRecord;

    .line 12
    invoke-virtual {p0}, Lcom/ar/music/app/data/db/DownloadEntity;->getTrackId()Ljava/lang/String;

    move-result-object v2

    .line 13
    invoke-virtual {p0}, Lcom/ar/music/app/data/db/DownloadEntity;->getVideoId()Ljava/lang/String;

    move-result-object v3

    .line 14
    invoke-virtual {p0}, Lcom/ar/music/app/data/db/DownloadEntity;->getTitle()Ljava/lang/String;

    move-result-object v4

    .line 15
    invoke-virtual {p0}, Lcom/ar/music/app/data/db/DownloadEntity;->getArtist()Ljava/lang/String;

    move-result-object v5

    .line 16
    invoke-virtual {p0}, Lcom/ar/music/app/data/db/DownloadEntity;->getFilePath()Ljava/lang/String;

    move-result-object v6

    .line 17
    invoke-virtual {p0}, Lcom/ar/music/app/data/db/DownloadEntity;->getMimeType()Ljava/lang/String;

    move-result-object v7

    .line 18
    invoke-virtual {p0}, Lcom/ar/music/app/data/db/DownloadEntity;->getQuality()Ljava/lang/String;

    move-result-object v8

    .line 19
    invoke-virtual {p0}, Lcom/ar/music/app/data/db/DownloadEntity;->getSizeBytes()J

    move-result-wide v9

    .line 20
    invoke-virtual {p0}, Lcom/ar/music/app/data/db/DownloadEntity;->getCreatedAt()J

    move-result-wide v11

    move-object v1, v0

    .line 21
    invoke-direct/range {v1 .. v12}, Lcom/ar/music/app/data/DownloadRecord;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJ)V

    return-object v0
.end method

.method public static final toModel(Lcom/ar/music/app/data/db/PlaylistEntity;)Lcom/ar/music/app/data/UserPlaylist;
    .locals 10

    const-string v0, "<this>"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1
    invoke-virtual {p0}, Lcom/ar/music/app/data/db/PlaylistEntity;->getId()Ljava/lang/String;

    move-result-object v2

    .line 2
    invoke-virtual {p0}, Lcom/ar/music/app/data/db/PlaylistEntity;->getName()Ljava/lang/String;

    move-result-object v3

    .line 3
    invoke-virtual {p0}, Lcom/ar/music/app/data/db/PlaylistEntity;->getDescription()Ljava/lang/String;

    move-result-object v4

    .line 4
    :try_start_0
    sget-object v0, Le3/c;->d:Le3/b;

    sget-object v1, Lcom/ar/music/app/data/db/DbKt;->artistsSerializer:Lkotlinx/serialization/KSerializer;

    invoke-virtual {p0}, Lcom/ar/music/app/data/db/PlaylistEntity;->getTrackIdsJson()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5, v1}, Le3/c;->a(Ljava/lang/String;Lkotlinx/serialization/KSerializer;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    :goto_0
    sget-object v1, Lr2/t;->d:Lr2/t;

    .line 5
    instance-of v5, v0, Lq2/k;

    if-eqz v5, :cond_0

    move-object v0, v1

    .line 6
    :cond_0
    move-object v5, v0

    check-cast v5, Ljava/util/List;

    .line 7
    invoke-virtual {p0}, Lcom/ar/music/app/data/db/PlaylistEntity;->getPaletteKey()Ljava/lang/String;

    move-result-object v6

    .line 8
    invoke-virtual {p0}, Lcom/ar/music/app/data/db/PlaylistEntity;->getArtStyle()Ljava/lang/String;

    move-result-object v7

    .line 9
    invoke-virtual {p0}, Lcom/ar/music/app/data/db/PlaylistEntity;->getCreatedAt()J

    move-result-wide v8

    .line 10
    new-instance p0, Lcom/ar/music/app/data/UserPlaylist;

    move-object v1, p0

    invoke-direct/range {v1 .. v9}, Lcom/ar/music/app/data/UserPlaylist;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;J)V

    return-object p0
.end method

.method public static final toModel(Lcom/ar/music/app/data/db/ProfileEntity;)Lcom/ar/music/app/data/UserProfile;
    .locals 20

    const-string v0, "<this>"

    move-object/from16 v1, p0

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 22
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/ProfileEntity;->getId()Ljava/lang/String;

    move-result-object v3

    .line 23
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/ProfileEntity;->getUsername()Ljava/lang/String;

    move-result-object v4

    .line 24
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/ProfileEntity;->getDisplayName()Ljava/lang/String;

    move-result-object v5

    .line 25
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/ProfileEntity;->getBio()Ljava/lang/String;

    move-result-object v6

    .line 26
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/ProfileEntity;->getLocation()Ljava/lang/String;

    move-result-object v7

    .line 27
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/ProfileEntity;->getAvatarFile()Ljava/lang/String;

    move-result-object v8

    .line 28
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/ProfileEntity;->getThemeKey()Ljava/lang/String;

    move-result-object v9

    .line 29
    :try_start_0
    sget-object v0, Le3/c;->d:Le3/b;

    sget-object v2, Lcom/ar/music/app/data/db/DbKt;->profileListSerializer:Lkotlinx/serialization/KSerializer;

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/ProfileEntity;->getGenresJson()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v0, v10, v2}, Le3/c;->a(Ljava/lang/String;Lkotlinx/serialization/KSerializer;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    :goto_0
    sget-object v2, Lr2/t;->d:Lr2/t;

    .line 30
    instance-of v10, v0, Lq2/k;

    if-eqz v10, :cond_0

    move-object v0, v2

    .line 31
    :cond_0
    move-object v10, v0

    check-cast v10, Ljava/util/List;

    .line 32
    :try_start_1
    sget-object v0, Le3/c;->d:Le3/b;

    sget-object v11, Lcom/ar/music/app/data/db/DbKt;->profileListSerializer:Lkotlinx/serialization/KSerializer;

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/ProfileEntity;->getArtistsJson()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v0, v12, v11}, Le3/c;->a(Ljava/lang/String;Lkotlinx/serialization/KSerializer;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    .line 33
    :goto_1
    instance-of v11, v0, Lq2/k;

    if-eqz v11, :cond_1

    goto :goto_2

    :cond_1
    move-object v2, v0

    .line 34
    :goto_2
    move-object v11, v2

    check-cast v11, Ljava/util/List;

    .line 35
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/ProfileEntity;->isPrivate()Z

    move-result v12

    .line 36
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/ProfileEntity;->getShowListeningHistory()Z

    move-result v13

    .line 37
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/ProfileEntity;->getShowRecentlyPlayed()Z

    move-result v14

    .line 38
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/ProfileEntity;->getShowProfilePicture()Z

    move-result v15

    .line 39
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/ProfileEntity;->getCreatedAt()J

    move-result-wide v16

    .line 40
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/ProfileEntity;->getUpdatedAt()J

    move-result-wide v18

    .line 41
    new-instance v0, Lcom/ar/music/app/data/UserProfile;

    move-object v2, v0

    invoke-direct/range {v2 .. v19}, Lcom/ar/music/app/data/UserProfile;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZZZJJ)V

    return-object v0
.end method

.method public static final toTrack(Lcom/ar/music/app/data/db/TrackEntity;)Lcom/ar/music/app/data/Track;
    .locals 17

    const-string v0, "<this>"

    move-object/from16 v1, p0

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    :try_start_0
    sget-object v0, Le3/c;->d:Le3/b;

    sget-object v2, Lcom/ar/music/app/data/db/DbKt;->artistsSerializer:Lkotlinx/serialization/KSerializer;

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/TrackEntity;->getArtistsJson()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3, v2}, Le3/c;->a(Ljava/lang/String;Lkotlinx/serialization/KSerializer;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    :goto_0
    sget-object v2, Lr2/t;->d:Lr2/t;

    instance-of v3, v0, Lq2/k;

    if-eqz v3, :cond_0

    move-object v0, v2

    :cond_0
    move-object v5, v0

    check-cast v5, Ljava/util/List;

    new-instance v0, Lcom/ar/music/app/data/Track;

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/TrackEntity;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/TrackEntity;->getVideoId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/TrackEntity;->getTitle()Ljava/lang/String;

    move-result-object v4

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/TrackEntity;->getArtistLine()Ljava/lang/String;

    move-result-object v6

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/TrackEntity;->getAlbumTitle()Ljava/lang/String;

    move-result-object v7

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/TrackEntity;->getDurationSec()I

    move-result v8

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/TrackEntity;->getArtworkUrl()Ljava/lang/String;

    move-result-object v9

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/TrackEntity;->getPlays()Ljava/lang/String;

    move-result-object v10

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/TrackEntity;->getExplicit()Z

    move-result v11

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/TrackEntity;->getMood()Ljava/lang/String;

    move-result-object v12

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/TrackEntity;->getProviderId()Ljava/lang/String;

    move-result-object v13

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/TrackEntity;->getPaletteKey()Ljava/lang/String;

    move-result-object v14

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/TrackEntity;->getArtStyle()Ljava/lang/String;

    move-result-object v15

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/db/TrackEntity;->isDemo()Z

    move-result v16

    move-object v1, v0

    invoke-direct/range {v1 .. v16}, Lcom/ar/music/app/data/Track;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    return-object v0
.end method
