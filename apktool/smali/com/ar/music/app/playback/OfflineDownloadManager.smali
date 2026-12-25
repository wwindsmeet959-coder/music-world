.class public final Lcom/ar/music/app/playback/OfflineDownloadManager;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final api:Lcom/ar/music/app/data/remote/ArApi;

.field private final context:Landroid/content/Context;

.field private final downloadDao:Lcom/ar/music/app/data/db/DownloadDao;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/ar/music/app/data/remote/ArApi;Lcom/ar/music/app/data/db/DownloadDao;)V
    .locals 1

    const-string v0, "context"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "api"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "downloadDao"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/playback/OfflineDownloadManager;->context:Landroid/content/Context;

    iput-object p2, p0, Lcom/ar/music/app/playback/OfflineDownloadManager;->api:Lcom/ar/music/app/data/remote/ArApi;

    iput-object p3, p0, Lcom/ar/music/app/playback/OfflineDownloadManager;->downloadDao:Lcom/ar/music/app/data/db/DownloadDao;

    return-void
.end method

.method public static final synthetic access$extensionFor(Lcom/ar/music/app/playback/OfflineDownloadManager;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    invoke-direct {p0, p1}, Lcom/ar/music/app/playback/OfflineDownloadManager;->extensionFor(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getApi$p(Lcom/ar/music/app/playback/OfflineDownloadManager;)Lcom/ar/music/app/data/remote/ArApi;
    .locals 0

    iget-object p0, p0, Lcom/ar/music/app/playback/OfflineDownloadManager;->api:Lcom/ar/music/app/data/remote/ArApi;

    return-object p0
.end method

.method public static final synthetic access$getDir(Lcom/ar/music/app/playback/OfflineDownloadManager;)Ljava/io/File;
    .locals 0

    invoke-direct {p0}, Lcom/ar/music/app/playback/OfflineDownloadManager;->getDir()Ljava/io/File;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getDownloadDao$p(Lcom/ar/music/app/playback/OfflineDownloadManager;)Lcom/ar/music/app/data/db/DownloadDao;
    .locals 0

    iget-object p0, p0, Lcom/ar/music/app/playback/OfflineDownloadManager;->downloadDao:Lcom/ar/music/app/data/db/DownloadDao;

    return-object p0
.end method

.method public static final synthetic access$publishToDeviceDownloads(Lcom/ar/music/app/playback/OfflineDownloadManager;Ljava/io/File;Lcom/ar/music/app/data/Track;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/ar/music/app/playback/OfflineDownloadManager;->publishToDeviceDownloads(Ljava/io/File;Lcom/ar/music/app/data/Track;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private final extensionFor(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    if-nez p1, :cond_0

    const-string p1, ""

    :cond_0
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p1, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "toLowerCase(...)"

    invoke-static {v0, p1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "webm"

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_1

    :cond_1
    const-string v2, "mp4"

    invoke-static {p1, v2, v1}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    const-string v3, "m4a"

    if-nez v2, :cond_4

    invoke-static {p1, v3, v1}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_4

    const-string v2, "aac"

    invoke-static {p1, v2, v1}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_2

    goto :goto_0

    :cond_2
    const-string v2, "mpeg"

    invoke-static {p1, v2, v1}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    const-string v3, "mp3"

    if-nez v2, :cond_4

    invoke-static {p1, v3, v1}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-eqz v2, :cond_3

    goto :goto_0

    :cond_3
    const-string v2, "ogg"

    invoke-static {p1, v2, v1}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-eqz p1, :cond_5

    move-object v0, v2

    goto :goto_1

    :cond_4
    :goto_0
    move-object v0, v3

    :cond_5
    :goto_1
    return-object v0
.end method

.method private final getDir()Ljava/io/File;
    .locals 3

    new-instance v0, Ljava/io/File;

    iget-object v1, p0, Lcom/ar/music/app/playback/OfflineDownloadManager;->context:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v1

    const-string v2, "downloads"

    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    return-object v0
.end method

.method private final publishToDeviceDownloads(Ljava/io/File;Lcom/ar/music/app/data/Track;Ljava/lang/String;Ljava/lang/String;)V
    .locals 5

    const-string v0, "is_pending"

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1d

    if-ge v1, v2, :cond_0

    return-void

    :cond_0
    :try_start_0
    iget-object v1, p0, Lcom/ar/music/app/playback/OfflineDownloadManager;->context:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v1

    invoke-virtual {p2}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p2}, Lcom/ar/music/app/data/Track;->getArtistLineDisplay()Ljava/lang/String;

    move-result-object p2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " - "

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v2, "[/\\\\:*?\"<>|\\u0000-\\u001f]"

    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v2

    const-string v3, "compile(...)"

    invoke-static {v3, v2}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v3, " "

    const-string v4, "input"

    invoke-static {v4, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v2, p2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p2

    invoke-virtual {p2, v3}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string v2, "replaceAll(...)"

    invoke-static {v2, p2}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p2}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    const/16 v2, 0x64

    invoke-static {v2, p2}, LN2/o;->a1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_1

    const-string p2, "AR Music song"

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_3

    :cond_1
    :goto_0
    new-instance v2, Landroid/content/ContentValues;

    invoke-direct {v2}, Landroid/content/ContentValues;-><init>()V

    const-string v3, "_display_name"

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "."

    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v2, v3, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    const-string p2, "mime_type"

    if-nez p3, :cond_2

    const-string p3, "audio/mpeg"

    :cond_2
    invoke-virtual {v2, p2, p3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    const-string p2, "relative_path"

    sget-object p3, Landroid/os/Environment;->DIRECTORY_DOWNLOADS:Ljava/lang/String;

    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, "/AR MUSIC"

    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {v2, p2, p3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p2, 0x1

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-virtual {v2, v0, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    invoke-static {}, Lc0/a;->g()Landroid/net/Uri;

    move-result-object p2

    invoke-virtual {v1, p2, v2}, Landroid/content/ContentResolver;->insert(Landroid/net/Uri;Landroid/content/ContentValues;)Landroid/net/Uri;

    move-result-object p2

    if-nez p2, :cond_3

    return-void

    :cond_3
    invoke-virtual {v1, p2}, Landroid/content/ContentResolver;->openOutputStream(Landroid/net/Uri;)Ljava/io/OutputStream;

    move-result-object p3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 p4, 0x0

    if-eqz p3, :cond_4

    :try_start_1
    new-instance v2, Ljava/io/FileInputStream;

    invoke-direct {v2, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    const/16 p1, 0x2000

    :try_start_2
    invoke-static {v2, p3, p1}, La/a;->c0(Ljava/io/FileInputStream;Ljava/io/OutputStream;I)J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :try_start_3
    invoke-static {v2, p4}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    invoke-static {p3, p4}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    goto :goto_2

    :catchall_1
    move-exception p1

    goto :goto_1

    :catchall_2
    move-exception p1

    :try_start_5
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    :catchall_3
    move-exception p2

    :try_start_6
    invoke-static {v2, p1}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw p2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :goto_1
    :try_start_7
    throw p1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    :catchall_4
    move-exception p2

    :try_start_8
    invoke-static {p3, p1}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw p2

    :cond_4
    :goto_2
    new-instance p1, Landroid/content/ContentValues;

    invoke-direct {p1}, Landroid/content/ContentValues;-><init>()V

    const/4 p3, 0x0

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    invoke-virtual {p1, v0, p3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    invoke-virtual {v1, p2, p1, p4, p4}, Landroid/content/ContentResolver;->update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    goto :goto_4

    :goto_3
    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_4
    return-void
.end method


# virtual methods
.method public final delete(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;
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

    sget-object v0, LQ2/F;->a:LX2/e;

    sget-object v0, LX2/d;->f:LX2/d;

    new-instance v1, Lcom/ar/music/app/playback/OfflineDownloadManager$delete$2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, v2}, Lcom/ar/music/app/playback/OfflineDownloadManager$delete$2;-><init>(Lcom/ar/music/app/playback/OfflineDownloadManager;Ljava/lang/String;Lu2/d;)V

    invoke-static {v0, v1, p2}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final download(Lcom/ar/music/app/data/Track;LD2/c;Lu2/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ar/music/app/data/Track;",
            "LD2/c;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    sget-object v0, LQ2/F;->a:LX2/e;

    sget-object v0, LX2/d;->f:LX2/d;

    new-instance v1, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;

    const/4 v2, 0x0

    invoke-direct {v1, p1, p0, p2, v2}, Lcom/ar/music/app/playback/OfflineDownloadManager$download$2;-><init>(Lcom/ar/music/app/data/Track;Lcom/ar/music/app/playback/OfflineDownloadManager;LD2/c;Lu2/d;)V

    invoke-static {v0, v1, p3}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
