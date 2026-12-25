.class final Lcom/ar/music/app/data/remote/ArApi$suggest$2;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/remote/ArApi;->suggest(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;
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
    c = "com.ar.music.app.data.remote.ArApi$suggest$2"
    f = "ArApi.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field final synthetic $q:Ljava/lang/String;

.field private synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/ar/music/app/data/remote/ArApi;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/remote/ArApi;Ljava/lang/String;Lu2/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ar/music/app/data/remote/ArApi;",
            "Ljava/lang/String;",
            "Lu2/d;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ar/music/app/data/remote/ArApi$suggest$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    iput-object p2, p0, Lcom/ar/music/app/data/remote/ArApi$suggest$2;->$q:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lu2/d;",
            ")",
            "Lu2/d;"
        }
    .end annotation

    new-instance v0, Lcom/ar/music/app/data/remote/ArApi$suggest$2;

    iget-object v1, p0, Lcom/ar/music/app/data/remote/ArApi$suggest$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    iget-object v2, p0, Lcom/ar/music/app/data/remote/ArApi$suggest$2;->$q:Ljava/lang/String;

    invoke-direct {v0, v1, v2, p2}, Lcom/ar/music/app/data/remote/ArApi$suggest$2;-><init>(Lcom/ar/music/app/data/remote/ArApi;Ljava/lang/String;Lu2/d;)V

    iput-object p1, v0, Lcom/ar/music/app/data/remote/ArApi$suggest$2;->L$0:Ljava/lang/Object;

    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/remote/ArApi$suggest$2;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lcom/ar/music/app/data/remote/ArApi$suggest$2;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lcom/ar/music/app/data/remote/ArApi$suggest$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/remote/ArApi$suggest$2;->invoke(LQ2/w;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lcom/ar/music/app/data/remote/ArApi$suggest$2;->label:I

    if-nez v0, :cond_1

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/ar/music/app/data/remote/ArApi$suggest$2;->L$0:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    iget-object p1, p0, Lcom/ar/music/app/data/remote/ArApi$suggest$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ArApi$suggest$2;->$q:Ljava/lang/String;

    :try_start_0
    invoke-static {p1}, Lcom/ar/music/app/data/remote/ArApi;->access$getMusic$p(Lcom/ar/music/app/data/remote/ArApi;)Lcom/ar/music/app/data/remote/YtMusicClient;

    move-result-object p1

    invoke-virtual {p1, v0}, Lcom/ar/music/app/data/remote/YtMusicClient;->searchSuggestions(Ljava/lang/String;)Ljava/util/List;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object p1

    :goto_0
    sget-object v0, Lr2/t;->d:Lr2/t;

    instance-of v1, p1, Lq2/k;

    if-eqz v1, :cond_0

    move-object p1, v0

    :cond_0
    return-object p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
