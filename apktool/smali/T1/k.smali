.class public final LT1/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo2/c;


# instance fields
.field public final a:LT1/l;

.field public final b:I


# direct methods
.method public constructor <init>(LT1/l;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LT1/k;->a:LT1/l;

    iput p2, p0, LT1/k;->b:I

    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, LT1/k;->a:LT1/l;

    iget v1, p0, LT1/k;->b:I

    packed-switch v1, :pswitch_data_0

    new-instance v0, Ljava/lang/AssertionError;

    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(I)V

    throw v0

    :pswitch_0
    new-instance v1, Lcom/ar/music/app/playback/ArStreamDataSourceFactory;

    iget-object v2, v0, LT1/l;->e:Lo2/c;

    invoke-interface {v2}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ar/music/app/data/remote/StreamResolver;

    iget-object v0, v0, LT1/l;->c:Lo2/c;

    invoke-interface {v0}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh3/s;

    invoke-direct {v1, v2, v0}, Lcom/ar/music/app/playback/ArStreamDataSourceFactory;-><init>(Lcom/ar/music/app/data/remote/StreamResolver;Lh3/s;)V

    return-object v1

    :pswitch_1
    new-instance v1, LU1/l;

    iget-object v0, v0, LT1/l;->a:Lm2/a;

    invoke-static {v0}, Lm2/b;->a(Lm2/a;)Landroid/content/Context;

    move-result-object v0

    invoke-direct {v1, v0}, LU1/l;-><init>(Landroid/content/Context;)V

    return-object v1

    :pswitch_2
    new-instance v1, Lcom/ar/music/app/data/ProfileRepository;

    iget-object v2, v0, LT1/l;->a:Lm2/a;

    invoke-static {v2}, Lm2/b;->a(Lm2/a;)Landroid/content/Context;

    move-result-object v2

    iget-object v0, v0, LT1/l;->k:Lo2/c;

    invoke-interface {v0}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ar/music/app/data/db/ArDatabase;

    invoke-static {v0}, Lcom/ar/music/app/data/db/AppModule_ProvideProfileDaoFactory;->provideProfileDao(Lcom/ar/music/app/data/db/ArDatabase;)Lcom/ar/music/app/data/db/ProfileDao;

    move-result-object v0

    invoke-direct {v1, v2, v0}, Lcom/ar/music/app/data/ProfileRepository;-><init>(Landroid/content/Context;Lcom/ar/music/app/data/db/ProfileDao;)V

    return-object v1

    :pswitch_3
    new-instance v0, Lcom/ar/music/app/playback/AudioEffectsManager;

    invoke-direct {v0}, Lcom/ar/music/app/playback/AudioEffectsManager;-><init>()V

    return-object v0

    :pswitch_4
    new-instance v1, Lcom/ar/music/app/playback/OfflineDownloadManager;

    iget-object v2, v0, LT1/l;->a:Lm2/a;

    invoke-static {v2}, Lm2/b;->a(Lm2/a;)Landroid/content/Context;

    move-result-object v2

    iget-object v3, v0, LT1/l;->g:Lo2/c;

    invoke-interface {v3}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ar/music/app/data/remote/ArApi;

    invoke-static {v0}, LT1/l;->a(LT1/l;)Lcom/ar/music/app/data/db/DownloadDao;

    move-result-object v0

    invoke-direct {v1, v2, v3, v0}, Lcom/ar/music/app/playback/OfflineDownloadManager;-><init>(Landroid/content/Context;Lcom/ar/music/app/data/remote/ArApi;Lcom/ar/music/app/data/db/DownloadDao;)V

    return-object v1

    :pswitch_5
    iget-object v0, v0, LT1/l;->a:Lm2/a;

    invoke-static {v0}, Lm2/b;->a(Lm2/a;)Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/ar/music/app/data/db/AppModule_ProvideDatabaseFactory;->provideDatabase(Landroid/content/Context;)Lcom/ar/music/app/data/db/ArDatabase;

    move-result-object v0

    return-object v0

    :pswitch_6
    invoke-static {}, Lcom/ar/music/app/data/prefs/PrefsModule_ProvideJsonFactory;->provideJson()Le3/c;

    move-result-object v0

    return-object v0

    :pswitch_7
    iget-object v0, v0, LT1/l;->a:Lm2/a;

    invoke-static {v0}, Lm2/b;->a(Lm2/a;)Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/ar/music/app/data/prefs/PrefsModule_ProvideDataStoreFactory;->provideDataStore(Landroid/content/Context;)Lh1/h;

    move-result-object v0

    return-object v0

    :pswitch_8
    new-instance v1, Lcom/ar/music/app/data/prefs/UserPrefsStore;

    iget-object v2, v0, LT1/l;->h:Lo2/c;

    invoke-interface {v2}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lh1/h;

    iget-object v0, v0, LT1/l;->i:Lo2/c;

    invoke-interface {v0}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Le3/c;

    invoke-direct {v1, v2, v0}, Lcom/ar/music/app/data/prefs/UserPrefsStore;-><init>(Lh1/h;Le3/c;)V

    return-object v1

    :pswitch_9
    new-instance v1, Lcom/ar/music/app/data/remote/LrcLibClient;

    iget-object v0, v0, LT1/l;->c:Lo2/c;

    invoke-interface {v0}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh3/s;

    invoke-direct {v1, v0}, Lcom/ar/music/app/data/remote/LrcLibClient;-><init>(Lh3/s;)V

    return-object v1

    :pswitch_a
    new-instance v1, Lcom/ar/music/app/data/remote/StreamResolver;

    iget-object v0, v0, LT1/l;->c:Lo2/c;

    invoke-interface {v0}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh3/s;

    invoke-direct {v1, v0}, Lcom/ar/music/app/data/remote/StreamResolver;-><init>(Lh3/s;)V

    return-object v1

    :pswitch_b
    new-instance v1, Lcom/ar/music/app/data/remote/YtMusicClient;

    iget-object v0, v0, LT1/l;->c:Lo2/c;

    invoke-interface {v0}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh3/s;

    invoke-direct {v1, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;-><init>(Lh3/s;)V

    return-object v1

    :pswitch_c
    invoke-static {}, Lcom/ar/music/app/di/NetworkModule_ProvideOkHttpClientFactory;->provideOkHttpClient()Lh3/s;

    move-result-object v0

    return-object v0

    :pswitch_d
    new-instance v1, Lcom/ar/music/app/data/remote/ArApi;

    iget-object v2, v0, LT1/l;->c:Lo2/c;

    invoke-interface {v2}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lh3/s;

    iget-object v3, v0, LT1/l;->d:Lo2/c;

    invoke-interface {v3}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ar/music/app/data/remote/YtMusicClient;

    iget-object v4, v0, LT1/l;->e:Lo2/c;

    invoke-interface {v4}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ar/music/app/data/remote/StreamResolver;

    iget-object v0, v0, LT1/l;->f:Lo2/c;

    invoke-interface {v0}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ar/music/app/data/remote/LrcLibClient;

    invoke-direct {v1, v2, v3, v4, v0}, Lcom/ar/music/app/data/remote/ArApi;-><init>(Lh3/s;Lcom/ar/music/app/data/remote/YtMusicClient;Lcom/ar/music/app/data/remote/StreamResolver;Lcom/ar/music/app/data/remote/LrcLibClient;)V

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
