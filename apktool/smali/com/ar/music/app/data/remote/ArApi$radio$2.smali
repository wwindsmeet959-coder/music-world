.class final Lcom/ar/music/app/data/remote/ArApi$radio$2;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/remote/ArApi;->radio(Ljava/lang/String;ILjava/util/List;Lu2/d;)Ljava/lang/Object;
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
    c = "com.ar.music.app.data.remote.ArApi$radio$2"
    f = "ArApi.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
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

.field final synthetic $mood:Ljava/lang/String;

.field label:I

.field final synthetic this$0:Lcom/ar/music/app/data/remote/ArApi;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/remote/ArApi;Ljava/lang/String;ILjava/util/List;Lu2/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ar/music/app/data/remote/ArApi;",
            "Ljava/lang/String;",
            "I",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lu2/d;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ar/music/app/data/remote/ArApi$radio$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    iput-object p2, p0, Lcom/ar/music/app/data/remote/ArApi$radio$2;->$mood:Ljava/lang/String;

    iput p3, p0, Lcom/ar/music/app/data/remote/ArApi$radio$2;->$limit:I

    iput-object p4, p0, Lcom/ar/music/app/data/remote/ArApi$radio$2;->$exclude:Ljava/util/List;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lu2/d;",
            ")",
            "Lu2/d;"
        }
    .end annotation

    new-instance p1, Lcom/ar/music/app/data/remote/ArApi$radio$2;

    iget-object v1, p0, Lcom/ar/music/app/data/remote/ArApi$radio$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    iget-object v2, p0, Lcom/ar/music/app/data/remote/ArApi$radio$2;->$mood:Ljava/lang/String;

    iget v3, p0, Lcom/ar/music/app/data/remote/ArApi$radio$2;->$limit:I

    iget-object v4, p0, Lcom/ar/music/app/data/remote/ArApi$radio$2;->$exclude:Ljava/util/List;

    move-object v0, p1

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lcom/ar/music/app/data/remote/ArApi$radio$2;-><init>(Lcom/ar/music/app/data/remote/ArApi;Ljava/lang/String;ILjava/util/List;Lu2/d;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/remote/ArApi$radio$2;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lcom/ar/music/app/data/remote/ArApi$radio$2;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lcom/ar/music/app/data/remote/ArApi$radio$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/remote/ArApi$radio$2;->invoke(LQ2/w;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, Lcom/ar/music/app/data/remote/ArApi$radio$2;->label:I

    if-nez v0, :cond_4

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    :try_start_0
    iget-object p1, p0, Lcom/ar/music/app/data/remote/ArApi$radio$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    invoke-static {p1}, Lcom/ar/music/app/data/remote/ArApi;->access$getMusic$p(Lcom/ar/music/app/data/remote/ArApi;)Lcom/ar/music/app/data/remote/YtMusicClient;

    move-result-object p1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ArApi$radio$2;->$mood:Ljava/lang/String;

    invoke-static {v0}, Lcom/ar/music/app/data/MoodsKt;->isMoodId(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ArApi$radio$2;->$mood:Ljava/lang/String;

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_3

    :cond_0
    const-string v0, "normal"

    :goto_0
    iget v1, p0, Lcom/ar/music/app/data/remote/ArApi$radio$2;->$limit:I

    iget-object v2, p0, Lcom/ar/music/app/data/remote/ArApi$radio$2;->$exclude:Ljava/util/List;

    invoke-static {v2}, Lr2/l;->b0(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v2

    invoke-virtual {p1, v0, v1, v2}, Lcom/ar/music/app/data/remote/YtMusicClient;->getRadioTracks(Ljava/lang/String;ILjava/util/Set;)Lcom/ar/music/app/data/remote/RadioResult;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/RadioResult;->getTracks()Ljava/util/List;

    move-result-object p1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ArApi$radio$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    iget-object v1, p0, Lcom/ar/music/app/data/remote/ArApi$radio$2;->$mood:Ljava/lang/String;

    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {p1, v3}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ar/music/app/data/remote/RawTrack;

    invoke-static {v0, v3, v1}, Lcom/ar/music/app/data/remote/ArApi;->access$toTrack(Lcom/ar/music/app/data/remote/ArApi;Lcom/ar/music/app/data/remote/RawTrack;Ljava/lang/String;)Lcom/ar/music/app/data/Track;

    move-result-object v3

    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_2
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lcom/ar/music/app/data/Track;

    invoke-virtual {v3}, Lcom/ar/music/app/data/Track;->getVideoId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lcom/ar/music/app/data/remote/MusicException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :cond_3
    return-object v0

    :goto_3
    iget-object v0, p0, Lcom/ar/music/app/data/remote/ArApi$radio$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    const-string v1, "Could not load fresh music right now. Try again shortly."

    invoke-static {v0, p1, v1}, Lcom/ar/music/app/data/remote/ArApi;->access$mapMusicError(Lcom/ar/music/app/data/remote/ArApi;Lcom/ar/music/app/data/remote/MusicException;Ljava/lang/String;)Lcom/ar/music/app/data/remote/ArApiException;

    move-result-object p1

    throw p1

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
