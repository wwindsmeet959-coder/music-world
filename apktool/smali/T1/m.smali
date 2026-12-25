.class public final LT1/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo2/c;


# instance fields
.field public final a:LT1/l;


# direct methods
.method public constructor <init>(LT1/l;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LT1/m;->a:LT1/l;

    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 13

    new-instance v12, LV1/S2;

    iget-object v0, p0, LT1/m;->a:LT1/l;

    iget-object v1, v0, LT1/l;->a:Lm2/a;

    invoke-static {v1}, Lm2/b;->a(Lm2/a;)Landroid/content/Context;

    move-result-object v1

    iget-object v2, v0, LT1/l;->g:Lo2/c;

    invoke-interface {v2}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ar/music/app/data/remote/ArApi;

    iget-object v3, v0, LT1/l;->j:Lo2/c;

    invoke-interface {v3}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ar/music/app/data/prefs/UserPrefsStore;

    iget-object v4, v0, LT1/l;->k:Lo2/c;

    invoke-interface {v4}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ar/music/app/data/db/ArDatabase;

    invoke-static {v4}, Lcom/ar/music/app/data/db/AppModule_ProvideTrackDaoFactory;->provideTrackDao(Lcom/ar/music/app/data/db/ArDatabase;)Lcom/ar/music/app/data/db/TrackDao;

    move-result-object v4

    iget-object v5, v0, LT1/l;->k:Lo2/c;

    invoke-interface {v5}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ar/music/app/data/db/ArDatabase;

    invoke-static {v5}, Lcom/ar/music/app/data/db/AppModule_ProvidePlaylistDaoFactory;->providePlaylistDao(Lcom/ar/music/app/data/db/ArDatabase;)Lcom/ar/music/app/data/db/PlaylistDao;

    move-result-object v5

    invoke-static {v0}, LT1/l;->a(LT1/l;)Lcom/ar/music/app/data/db/DownloadDao;

    move-result-object v6

    iget-object v7, v0, LT1/l;->l:Lo2/c;

    invoke-interface {v7}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/ar/music/app/playback/OfflineDownloadManager;

    iget-object v8, v0, LT1/l;->m:Lo2/c;

    invoke-interface {v8}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/ar/music/app/playback/AudioEffectsManager;

    iget-object v9, v0, LT1/l;->i:Lo2/c;

    invoke-interface {v9}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Le3/c;

    iget-object v10, v0, LT1/l;->n:Lo2/c;

    invoke-interface {v10}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/ar/music/app/data/ProfileRepository;

    iget-object v0, v0, LT1/l;->o:Lo2/c;

    invoke-interface {v0}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v11, v0

    check-cast v11, LU1/l;

    move-object v0, v12

    invoke-direct/range {v0 .. v11}, LV1/S2;-><init>(Landroid/content/Context;Lcom/ar/music/app/data/remote/ArApi;Lcom/ar/music/app/data/prefs/UserPrefsStore;Lcom/ar/music/app/data/db/TrackDao;Lcom/ar/music/app/data/db/PlaylistDao;Lcom/ar/music/app/data/db/DownloadDao;Lcom/ar/music/app/playback/OfflineDownloadManager;Lcom/ar/music/app/playback/AudioEffectsManager;Le3/c;Lcom/ar/music/app/data/ProfileRepository;LU1/l;)V

    return-object v12
.end method
