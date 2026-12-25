.class final Lcom/ar/music/app/data/remote/ArApi$lyrics$2;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/remote/ArApi;->lyrics(Lcom/ar/music/app/data/Track;Lu2/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lw2/i;",
        "LD2/e;"
    }
.end annotation

.annotation runtime Lw2/e;
    c = "com.ar.music.app.data.remote.ArApi$lyrics$2"
    f = "ArApi.kt"
    l = {
        0x92
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field final synthetic $track:Lcom/ar/music/app/data/Track;

.field label:I

.field final synthetic this$0:Lcom/ar/music/app/data/remote/ArApi;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/remote/ArApi;Lcom/ar/music/app/data/Track;Lu2/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ar/music/app/data/remote/ArApi;",
            "Lcom/ar/music/app/data/Track;",
            "Lu2/d;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ar/music/app/data/remote/ArApi$lyrics$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    iput-object p2, p0, Lcom/ar/music/app/data/remote/ArApi$lyrics$2;->$track:Lcom/ar/music/app/data/Track;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lu2/d;",
            ")",
            "Lu2/d;"
        }
    .end annotation

    new-instance p1, Lcom/ar/music/app/data/remote/ArApi$lyrics$2;

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ArApi$lyrics$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    iget-object v1, p0, Lcom/ar/music/app/data/remote/ArApi$lyrics$2;->$track:Lcom/ar/music/app/data/Track;

    invoke-direct {p1, v0, v1, p2}, Lcom/ar/music/app/data/remote/ArApi$lyrics$2;-><init>(Lcom/ar/music/app/data/remote/ArApi;Lcom/ar/music/app/data/Track;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(LQ2/w;Lu2/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQ2/w;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/remote/ArApi$lyrics$2;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lcom/ar/music/app/data/remote/ArApi$lyrics$2;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lcom/ar/music/app/data/remote/ArApi$lyrics$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/remote/ArApi$lyrics$2;->invoke(LQ2/w;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lcom/ar/music/app/data/remote/ArApi$lyrics$2;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    :try_start_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/ar/music/app/data/remote/LyricsProblem; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    :try_start_1
    iget-object p1, p0, Lcom/ar/music/app/data/remote/ArApi$lyrics$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    invoke-static {p1}, Lcom/ar/music/app/data/remote/ArApi;->access$getLrc$p(Lcom/ar/music/app/data/remote/ArApi;)Lcom/ar/music/app/data/remote/LrcLibClient;

    move-result-object v3

    iget-object p1, p0, Lcom/ar/music/app/data/remote/ArApi$lyrics$2;->$track:Lcom/ar/music/app/data/Track;

    invoke-virtual {p1}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v4

    iget-object p1, p0, Lcom/ar/music/app/data/remote/ArApi$lyrics$2;->$track:Lcom/ar/music/app/data/Track;

    invoke-virtual {p1}, Lcom/ar/music/app/data/Track;->getArtistLineDisplay()Ljava/lang/String;

    move-result-object v5

    iget-object p1, p0, Lcom/ar/music/app/data/remote/ArApi$lyrics$2;->$track:Lcom/ar/music/app/data/Track;

    invoke-virtual {p1}, Lcom/ar/music/app/data/Track;->getAlbumTitle()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_2

    const-string v1, "Single"

    invoke-static {p1, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    :goto_0
    if-nez p1, :cond_3

    const-string p1, ""

    :cond_3
    move-object v6, p1

    iget-object p1, p0, Lcom/ar/music/app/data/remote/ArApi$lyrics$2;->$track:Lcom/ar/music/app/data/Track;

    invoke-virtual {p1}, Lcom/ar/music/app/data/Track;->getDurationSec()I

    move-result v7

    iput v2, p0, Lcom/ar/music/app/data/remote/ArApi$lyrics$2;->label:I

    move-object v8, p0

    invoke-virtual/range {v3 .. v8}, Lcom/ar/music/app/data/remote/LrcLibClient;->lookupLyrics(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_1
    check-cast p1, Lorg/json/JSONObject;
    :try_end_1
    .catch Lcom/ar/music/app/data/remote/LyricsProblem; {:try_start_1 .. :try_end_1} :catch_0

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ArApi$lyrics$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    iget-object v1, p0, Lcom/ar/music/app/data/remote/ArApi$lyrics$2;->$track:Lcom/ar/music/app/data/Track;

    invoke-static {v0, v1, p1}, Lcom/ar/music/app/data/remote/ArApi;->access$parseLyrics(Lcom/ar/music/app/data/remote/ArApi;Lcom/ar/music/app/data/Track;Lorg/json/JSONObject;)Lcom/ar/music/app/data/LyricsDoc;

    move-result-object p1

    return-object p1

    :goto_2
    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/LyricsProblem;->getKind()Ljava/lang/String;

    move-result-object p1

    const-string v0, "rate_limited"

    invoke-static {p1, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    const-string p1, "LRCLIB asked us to slow down. Try again shortly."

    :goto_3
    move-object v11, p1

    goto :goto_4

    :cond_5
    const-string v0, "offline"

    invoke-static {p1, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_6

    const-string p1, "Could not reach LRCLIB. Check your connection and try again."

    goto :goto_3

    :cond_6
    const-string p1, "The lyrics service did not answer properly. Try again shortly."

    goto :goto_3

    :goto_4
    new-instance p1, Lcom/ar/music/app/data/LyricsDoc;

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ArApi$lyrics$2;->$track:Lcom/ar/music/app/data/Track;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v1

    const/16 v12, 0x3f8

    const/4 v13, 0x0

    const-string v2, "error"

    const-string v3, "none"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object v0, p1

    invoke-direct/range {v0 .. v13}, Lcom/ar/music/app/data/LyricsDoc;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZLjava/lang/String;ILE2/g;)V

    return-object p1
.end method
