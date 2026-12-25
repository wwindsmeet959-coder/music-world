.class final Lcom/ar/music/app/data/remote/ArApi$recommendations$2;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/remote/ArApi;->recommendations(Ljava/util/List;Ljava/util/List;Ljava/util/List;ILu2/d;)Ljava/lang/Object;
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
    c = "com.ar.music.app.data.remote.ArApi$recommendations$2"
    f = "ArApi.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field final synthetic $artists:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $exclude:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $limit:I

.field final synthetic $moods:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field label:I

.field final synthetic this$0:Lcom/ar/music/app/data/remote/ArApi;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/remote/ArApi;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILu2/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ar/music/app/data/remote/ArApi;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;I",
            "Lu2/d;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ar/music/app/data/remote/ArApi$recommendations$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    iput-object p2, p0, Lcom/ar/music/app/data/remote/ArApi$recommendations$2;->$moods:Ljava/util/List;

    iput-object p3, p0, Lcom/ar/music/app/data/remote/ArApi$recommendations$2;->$artists:Ljava/util/List;

    iput-object p4, p0, Lcom/ar/music/app/data/remote/ArApi$recommendations$2;->$exclude:Ljava/util/List;

    iput p5, p0, Lcom/ar/music/app/data/remote/ArApi$recommendations$2;->$limit:I

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lu2/d;",
            ")",
            "Lu2/d;"
        }
    .end annotation

    new-instance p1, Lcom/ar/music/app/data/remote/ArApi$recommendations$2;

    iget-object v1, p0, Lcom/ar/music/app/data/remote/ArApi$recommendations$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    iget-object v2, p0, Lcom/ar/music/app/data/remote/ArApi$recommendations$2;->$moods:Ljava/util/List;

    iget-object v3, p0, Lcom/ar/music/app/data/remote/ArApi$recommendations$2;->$artists:Ljava/util/List;

    iget-object v4, p0, Lcom/ar/music/app/data/remote/ArApi$recommendations$2;->$exclude:Ljava/util/List;

    iget v5, p0, Lcom/ar/music/app/data/remote/ArApi$recommendations$2;->$limit:I

    move-object v0, p1

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, Lcom/ar/music/app/data/remote/ArApi$recommendations$2;-><init>(Lcom/ar/music/app/data/remote/ArApi;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILu2/d;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/remote/ArApi$recommendations$2;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lcom/ar/music/app/data/remote/ArApi$recommendations$2;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lcom/ar/music/app/data/remote/ArApi$recommendations$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/remote/ArApi$recommendations$2;->invoke(LQ2/w;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, Lcom/ar/music/app/data/remote/ArApi$recommendations$2;->label:I

    if-nez v0, :cond_3

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    :try_start_0
    iget-object p1, p0, Lcom/ar/music/app/data/remote/ArApi$recommendations$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    invoke-static {p1}, Lcom/ar/music/app/data/remote/ArApi;->access$getMusic$p(Lcom/ar/music/app/data/remote/ArApi;)Lcom/ar/music/app/data/remote/YtMusicClient;

    move-result-object p1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ArApi$recommendations$2;->$moods:Ljava/util/List;

    iget-object v1, p0, Lcom/ar/music/app/data/remote/ArApi$recommendations$2;->$artists:Ljava/util/List;

    iget-object v2, p0, Lcom/ar/music/app/data/remote/ArApi$recommendations$2;->$exclude:Ljava/util/List;

    iget v3, p0, Lcom/ar/music/app/data/remote/ArApi$recommendations$2;->$limit:I

    invoke-virtual {p1, v0, v1, v2, v3}, Lcom/ar/music/app/data/remote/YtMusicClient;->getRecommendations(Ljava/util/List;Ljava/util/List;Ljava/util/List;I)Ljava/util/List;

    move-result-object p1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ArApi$recommendations$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {p1, v2}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ar/music/app/data/remote/RawTrack;

    const/4 v3, 0x0

    invoke-static {v0, v2, v3}, Lcom/ar/music/app/data/remote/ArApi;->access$toTrack(Lcom/ar/music/app/data/remote/ArApi;Lcom/ar/music/app/data/remote/RawTrack;Ljava/lang/String;)Lcom/ar/music/app/data/Track;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lcom/ar/music/app/data/Track;

    invoke-virtual {v3}, Lcom/ar/music/app/data/Track;->getVideoId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lcom/ar/music/app/data/remote/MusicException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :cond_2
    return-object v0

    :goto_2
    iget-object v0, p0, Lcom/ar/music/app/data/remote/ArApi$recommendations$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    const-string v1, "Could not load recommendations right now."

    invoke-static {v0, p1, v1}, Lcom/ar/music/app/data/remote/ArApi;->access$mapMusicError(Lcom/ar/music/app/data/remote/ArApi;Lcom/ar/music/app/data/remote/MusicException;Ljava/lang/String;)Lcom/ar/music/app/data/remote/ArApiException;

    move-result-object p1

    throw p1

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
