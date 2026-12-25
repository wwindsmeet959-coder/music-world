.class final Lcom/ar/music/app/data/remote/ArApi$health$2;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/remote/ArApi;->health(Lu2/d;)Ljava/lang/Object;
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
    c = "com.ar.music.app.data.remote.ArApi$health$2"
    f = "ArApi.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field label:I

.field final synthetic this$0:Lcom/ar/music/app/data/remote/ArApi;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/remote/ArApi;Lu2/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ar/music/app/data/remote/ArApi;",
            "Lu2/d;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ar/music/app/data/remote/ArApi$health$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lu2/d;",
            ")",
            "Lu2/d;"
        }
    .end annotation

    new-instance p1, Lcom/ar/music/app/data/remote/ArApi$health$2;

    iget-object v0, p0, Lcom/ar/music/app/data/remote/ArApi$health$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    invoke-direct {p1, v0, p2}, Lcom/ar/music/app/data/remote/ArApi$health$2;-><init>(Lcom/ar/music/app/data/remote/ArApi;Lu2/d;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/remote/ArApi$health$2;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lcom/ar/music/app/data/remote/ArApi$health$2;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lcom/ar/music/app/data/remote/ArApi$health$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/remote/ArApi$health$2;->invoke(LQ2/w;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, Lcom/ar/music/app/data/remote/ArApi$health$2;->label:I

    if-nez v0, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/ar/music/app/data/remote/ArApi$health$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    invoke-static {p1}, Lcom/ar/music/app/data/remote/ArApi;->access$getMusic$p(Lcom/ar/music/app/data/remote/ArApi;)Lcom/ar/music/app/data/remote/YtMusicClient;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/YtMusicClient;->ping()Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
