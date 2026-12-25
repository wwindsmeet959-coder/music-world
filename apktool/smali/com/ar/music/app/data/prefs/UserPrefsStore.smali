.class public final Lcom/ar/music/app/data/prefs/UserPrefsStore;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final activeProfileId:LT2/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT2/f;"
        }
    .end annotation
.end field

.field private final activeProfileKey:Ll1/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ll1/e;"
        }
    .end annotation
.end field

.field private final dataStore:Lh1/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh1/h;"
        }
    .end annotation
.end field

.field private final json:Le3/c;

.field private final library:LT2/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT2/f;"
        }
    .end annotation
.end field

.field private final libraryKey:Ll1/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ll1/e;"
        }
    .end annotation
.end field

.field private final playback:LT2/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT2/f;"
        }
    .end annotation
.end field

.field private final playbackKey:Ll1/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ll1/e;"
        }
    .end annotation
.end field

.field private final settings:LT2/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT2/f;"
        }
    .end annotation
.end field

.field private final settingsKey:Ll1/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ll1/e;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lh1/h;Le3/c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh1/h;",
            "Le3/c;",
            ")V"
        }
    .end annotation

    const-string v0, "dataStore"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "json"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore;->dataStore:Lh1/h;

    iput-object p2, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore;->json:Le3/c;

    new-instance p2, Ll1/e;

    const-string v0, "settings_json"

    invoke-direct {p2, v0}, Ll1/e;-><init>(Ljava/lang/String;)V

    iput-object p2, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore;->settingsKey:Ll1/e;

    new-instance p2, Ll1/e;

    const-string v0, "library_json"

    invoke-direct {p2, v0}, Ll1/e;-><init>(Ljava/lang/String;)V

    iput-object p2, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore;->libraryKey:Ll1/e;

    new-instance p2, Ll1/e;

    const-string v0, "playback_json"

    invoke-direct {p2, v0}, Ll1/e;-><init>(Ljava/lang/String;)V

    iput-object p2, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore;->playbackKey:Ll1/e;

    new-instance p2, Ll1/e;

    const-string v0, "active_profile_id"

    invoke-direct {p2, v0}, Ll1/e;-><init>(Ljava/lang/String;)V

    iput-object p2, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore;->activeProfileKey:Ll1/e;

    invoke-interface {p1}, Lh1/h;->b()LT2/f;

    move-result-object p2

    new-instance v0, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$1;

    invoke-direct {v0, p2, p0}, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$1;-><init>(LT2/f;Lcom/ar/music/app/data/prefs/UserPrefsStore;)V

    invoke-static {v0}, LT2/F;->g(LT2/f;)LT2/f;

    move-result-object p2

    iput-object p2, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore;->settings:LT2/f;

    invoke-interface {p1}, Lh1/h;->b()LT2/f;

    move-result-object p2

    new-instance v0, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$2;

    invoke-direct {v0, p2, p0}, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$2;-><init>(LT2/f;Lcom/ar/music/app/data/prefs/UserPrefsStore;)V

    invoke-static {v0}, LT2/F;->g(LT2/f;)LT2/f;

    move-result-object p2

    iput-object p2, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore;->library:LT2/f;

    invoke-interface {p1}, Lh1/h;->b()LT2/f;

    move-result-object p2

    new-instance v0, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$3;

    invoke-direct {v0, p2, p0}, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$3;-><init>(LT2/f;Lcom/ar/music/app/data/prefs/UserPrefsStore;)V

    invoke-static {v0}, LT2/F;->g(LT2/f;)LT2/f;

    move-result-object p2

    iput-object p2, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore;->playback:LT2/f;

    invoke-interface {p1}, Lh1/h;->b()LT2/f;

    move-result-object p1

    new-instance p2, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$4;

    invoke-direct {p2, p1, p0}, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$4;-><init>(LT2/f;Lcom/ar/music/app/data/prefs/UserPrefsStore;)V

    invoke-static {p2}, LT2/F;->g(LT2/f;)LT2/f;

    move-result-object p1

    iput-object p1, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore;->activeProfileId:LT2/f;

    return-void
.end method

.method public static final synthetic access$getActiveProfileKey$p(Lcom/ar/music/app/data/prefs/UserPrefsStore;)Ll1/e;
    .locals 0

    iget-object p0, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore;->activeProfileKey:Ll1/e;

    return-object p0
.end method

.method public static final synthetic access$getJson$p(Lcom/ar/music/app/data/prefs/UserPrefsStore;)Le3/c;
    .locals 0

    iget-object p0, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore;->json:Le3/c;

    return-object p0
.end method

.method public static final synthetic access$getLibraryKey$p(Lcom/ar/music/app/data/prefs/UserPrefsStore;)Ll1/e;
    .locals 0

    iget-object p0, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore;->libraryKey:Ll1/e;

    return-object p0
.end method

.method public static final synthetic access$getPlaybackKey$p(Lcom/ar/music/app/data/prefs/UserPrefsStore;)Ll1/e;
    .locals 0

    iget-object p0, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore;->playbackKey:Ll1/e;

    return-object p0
.end method

.method public static final synthetic access$getSettingsKey$p(Lcom/ar/music/app/data/prefs/UserPrefsStore;)Ll1/e;
    .locals 0

    iget-object p0, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore;->settingsKey:Ll1/e;

    return-object p0
.end method

.method private final decode(Ljava/lang/String;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    invoke-static {p1}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    :try_start_0
    invoke-static {p0}, Lcom/ar/music/app/data/prefs/UserPrefsStore;->access$getJson$p(Lcom/ar/music/app/data/prefs/UserPrefsStore;)Le3/c;

    move-result-object p1

    iget-object p1, p1, Le3/c;->b:LI0/E;

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v1, "This function has a reified type parameter and thus can only be inlined at compilation time, not called directly."

    invoke-direct {p1, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    move-exception p1

    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :cond_1
    :goto_0
    return-object v0
.end method


# virtual methods
.method public final getActiveProfileId()LT2/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LT2/f;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore;->activeProfileId:LT2/f;

    return-object v0
.end method

.method public final getLibrary()LT2/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LT2/f;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore;->library:LT2/f;

    return-object v0
.end method

.method public final getPlayback()LT2/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LT2/f;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore;->playback:LT2/f;

    return-object v0
.end method

.method public final getSettings()LT2/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LT2/f;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore;->settings:LT2/f;

    return-object v0
.end method

.method public final saveActiveProfileId(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore;->dataStore:Lh1/h;

    new-instance v1, Lcom/ar/music/app/data/prefs/UserPrefsStore$saveActiveProfileId$2;

    const/4 v2, 0x0

    invoke-direct {v1, p1, p0, v2}, Lcom/ar/music/app/data/prefs/UserPrefsStore$saveActiveProfileId$2;-><init>(Ljava/lang/String;Lcom/ar/music/app/data/prefs/UserPrefsStore;Lu2/d;)V

    invoke-static {v0, v1, p2}, Lr2/x;->h(Lh1/h;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method

.method public final saveLibrary(Lcom/ar/music/app/data/LibrarySnapshot;Lu2/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ar/music/app/data/LibrarySnapshot;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore;->dataStore:Lh1/h;

    new-instance v1, Lcom/ar/music/app/data/prefs/UserPrefsStore$saveLibrary$2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, v2}, Lcom/ar/music/app/data/prefs/UserPrefsStore$saveLibrary$2;-><init>(Lcom/ar/music/app/data/prefs/UserPrefsStore;Lcom/ar/music/app/data/LibrarySnapshot;Lu2/d;)V

    invoke-static {v0, v1, p2}, Lr2/x;->h(Lh1/h;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method

.method public final savePlayback(Lcom/ar/music/app/data/PlaybackSnapshot;Lu2/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ar/music/app/data/PlaybackSnapshot;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore;->dataStore:Lh1/h;

    new-instance v1, Lcom/ar/music/app/data/prefs/UserPrefsStore$savePlayback$2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, v2}, Lcom/ar/music/app/data/prefs/UserPrefsStore$savePlayback$2;-><init>(Lcom/ar/music/app/data/prefs/UserPrefsStore;Lcom/ar/music/app/data/PlaybackSnapshot;Lu2/d;)V

    invoke-static {v0, v1, p2}, Lr2/x;->h(Lh1/h;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method

.method public final saveSettings(Lcom/ar/music/app/data/Settings;Lu2/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ar/music/app/data/Settings;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore;->dataStore:Lh1/h;

    new-instance v1, Lcom/ar/music/app/data/prefs/UserPrefsStore$saveSettings$2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, v2}, Lcom/ar/music/app/data/prefs/UserPrefsStore$saveSettings$2;-><init>(Lcom/ar/music/app/data/prefs/UserPrefsStore;Lcom/ar/music/app/data/Settings;Lu2/d;)V

    invoke-static {v0, v1, p2}, Lr2/x;->h(Lh1/h;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method

.method public final updateLibrary(LD2/c;Lu2/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LD2/c;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore;->dataStore:Lh1/h;

    new-instance v1, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateLibrary$2;

    const/4 v2, 0x0

    invoke-direct {v1, p1, p0, v2}, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateLibrary$2;-><init>(LD2/c;Lcom/ar/music/app/data/prefs/UserPrefsStore;Lu2/d;)V

    invoke-static {v0, v1, p2}, Lr2/x;->h(Lh1/h;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method

.method public final updateSettings(LD2/c;Lu2/d;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LD2/c;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$1;

    iget v1, v0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$1;

    invoke-direct {v0, p0, p2}, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$1;-><init>(Lcom/ar/music/app/data/prefs/UserPrefsStore;Lu2/d;)V

    :goto_0
    iget-object p2, v0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$1;->result:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$1;->L$0:Ljava/lang/Object;

    check-cast p1, LE2/w;

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    new-instance p2, LE2/w;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    iget-object v2, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore;->dataStore:Lh1/h;

    new-instance v4, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$2;

    const/4 v5, 0x0

    invoke-direct {v4, p1, p0, p2, v5}, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$2;-><init>(LD2/c;Lcom/ar/music/app/data/prefs/UserPrefsStore;LE2/w;Lu2/d;)V

    iput-object p2, v0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$1;->L$0:Ljava/lang/Object;

    iput v3, v0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$1;->label:I

    invoke-static {v2, v4, v0}, Lr2/x;->h(Lh1/h;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    move-object p1, p2

    :goto_1
    iget-object p1, p1, LE2/w;->d:Ljava/lang/Object;

    check-cast p1, Lcom/ar/music/app/data/Settings;

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
