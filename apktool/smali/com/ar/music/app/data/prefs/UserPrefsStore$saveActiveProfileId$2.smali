.class final Lcom/ar/music/app/data/prefs/UserPrefsStore$saveActiveProfileId$2;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/prefs/UserPrefsStore;->saveActiveProfileId(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;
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
    c = "com.ar.music.app.data.prefs.UserPrefsStore$saveActiveProfileId$2"
    f = "UserPrefsStore.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field final synthetic $id:Ljava/lang/String;

.field synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/ar/music/app/data/prefs/UserPrefsStore;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/ar/music/app/data/prefs/UserPrefsStore;Lu2/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/ar/music/app/data/prefs/UserPrefsStore;",
            "Lu2/d;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$saveActiveProfileId$2;->$id:Ljava/lang/String;

    iput-object p2, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$saveActiveProfileId$2;->this$0:Lcom/ar/music/app/data/prefs/UserPrefsStore;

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

    new-instance v0, Lcom/ar/music/app/data/prefs/UserPrefsStore$saveActiveProfileId$2;

    iget-object v1, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$saveActiveProfileId$2;->$id:Ljava/lang/String;

    iget-object v2, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$saveActiveProfileId$2;->this$0:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    invoke-direct {v0, v1, v2, p2}, Lcom/ar/music/app/data/prefs/UserPrefsStore$saveActiveProfileId$2;-><init>(Ljava/lang/String;Lcom/ar/music/app/data/prefs/UserPrefsStore;Lu2/d;)V

    iput-object p1, v0, Lcom/ar/music/app/data/prefs/UserPrefsStore$saveActiveProfileId$2;->L$0:Ljava/lang/Object;

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ll1/b;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/prefs/UserPrefsStore$saveActiveProfileId$2;->invoke(Ll1/b;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(Ll1/b;Lu2/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ll1/b;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/prefs/UserPrefsStore$saveActiveProfileId$2;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lcom/ar/music/app/data/prefs/UserPrefsStore$saveActiveProfileId$2;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lcom/ar/music/app/data/prefs/UserPrefsStore$saveActiveProfileId$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$saveActiveProfileId$2;->label:I

    if-nez v0, :cond_2

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$saveActiveProfileId$2;->L$0:Ljava/lang/Object;

    check-cast p1, Ll1/b;

    iget-object v0, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$saveActiveProfileId$2;->$id:Ljava/lang/String;

    if-eqz v0, :cond_1

    invoke-static {v0}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$saveActiveProfileId$2;->this$0:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    invoke-static {v0}, Lcom/ar/music/app/data/prefs/UserPrefsStore;->access$getActiveProfileKey$p(Lcom/ar/music/app/data/prefs/UserPrefsStore;)Ll1/e;

    move-result-object v0

    iget-object v1, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$saveActiveProfileId$2;->$id:Ljava/lang/String;

    invoke-virtual {p1, v0, v1}, Ll1/b;->d(Ll1/e;Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$saveActiveProfileId$2;->this$0:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    invoke-static {v0}, Lcom/ar/music/app/data/prefs/UserPrefsStore;->access$getActiveProfileKey$p(Lcom/ar/music/app/data/prefs/UserPrefsStore;)Ll1/e;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "key"

    invoke-static {v1, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p1}, Ll1/b;->b()V

    iget-object p1, p1, Ll1/b;->a:Ljava/util/Map;

    invoke-interface {p1, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
