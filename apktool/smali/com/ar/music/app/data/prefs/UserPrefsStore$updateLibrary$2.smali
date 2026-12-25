.class final Lcom/ar/music/app/data/prefs/UserPrefsStore$updateLibrary$2;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/prefs/UserPrefsStore;->updateLibrary(LD2/c;Lu2/d;)Ljava/lang/Object;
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
    c = "com.ar.music.app.data.prefs.UserPrefsStore$updateLibrary$2"
    f = "UserPrefsStore.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field final synthetic $transform:LD2/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LD2/c;"
        }
    .end annotation
.end field

.field synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/ar/music/app/data/prefs/UserPrefsStore;


# direct methods
.method public constructor <init>(LD2/c;Lcom/ar/music/app/data/prefs/UserPrefsStore;Lu2/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LD2/c;",
            "Lcom/ar/music/app/data/prefs/UserPrefsStore;",
            "Lu2/d;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateLibrary$2;->$transform:LD2/c;

    iput-object p2, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateLibrary$2;->this$0:Lcom/ar/music/app/data/prefs/UserPrefsStore;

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

    new-instance v0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateLibrary$2;

    iget-object v1, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateLibrary$2;->$transform:LD2/c;

    iget-object v2, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateLibrary$2;->this$0:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    invoke-direct {v0, v1, v2, p2}, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateLibrary$2;-><init>(LD2/c;Lcom/ar/music/app/data/prefs/UserPrefsStore;Lu2/d;)V

    iput-object p1, v0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateLibrary$2;->L$0:Ljava/lang/Object;

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ll1/b;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateLibrary$2;->invoke(Ll1/b;Lu2/d;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateLibrary$2;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateLibrary$2;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateLibrary$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    iget v0, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateLibrary$2;->label:I

    if-nez v0, :cond_4

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateLibrary$2;->L$0:Ljava/lang/Object;

    check-cast p1, Ll1/b;

    iget-object v0, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateLibrary$2;->$transform:LD2/c;

    iget-object v1, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateLibrary$2;->this$0:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    invoke-static {v1}, Lcom/ar/music/app/data/prefs/UserPrefsStore;->access$getLibraryKey$p(Lcom/ar/music/app/data/prefs/UserPrefsStore;)Ll1/e;

    move-result-object v2

    invoke-virtual {p1, v2}, Ll1/b;->c(Ll1/e;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    const/4 v3, 0x0

    if-eqz v2, :cond_2

    invoke-static {v2}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_0

    goto :goto_1

    :cond_0
    :try_start_0
    invoke-static {v1}, Lcom/ar/music/app/data/prefs/UserPrefsStore;->access$getJson$p(Lcom/ar/music/app/data/prefs/UserPrefsStore;)Le3/c;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, Lcom/ar/music/app/data/LibrarySnapshot;->Companion:Lcom/ar/music/app/data/LibrarySnapshot$Companion;

    invoke-virtual {v4}, Lcom/ar/music/app/data/LibrarySnapshot$Companion;->serializer()Lkotlinx/serialization/KSerializer;

    move-result-object v4

    invoke-virtual {v1, v2, v4}, Le3/c;->a(Ljava/lang/String;Lkotlinx/serialization/KSerializer;)Ljava/lang/Object;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    invoke-static {v1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v1

    :goto_0
    instance-of v2, v1, Lq2/k;

    if-eqz v2, :cond_1

    goto :goto_1

    :cond_1
    move-object v3, v1

    :cond_2
    :goto_1
    check-cast v3, Lcom/ar/music/app/data/LibrarySnapshot;

    if-nez v3, :cond_3

    new-instance v3, Lcom/ar/music/app/data/LibrarySnapshot;

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v10, 0x1f

    const/4 v11, 0x0

    move-object v4, v3

    invoke-direct/range {v4 .. v11}, Lcom/ar/music/app/data/LibrarySnapshot;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILE2/g;)V

    :cond_3
    invoke-interface {v0, v3}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ar/music/app/data/LibrarySnapshot;

    iget-object v1, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateLibrary$2;->this$0:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    invoke-static {v1}, Lcom/ar/music/app/data/prefs/UserPrefsStore;->access$getLibraryKey$p(Lcom/ar/music/app/data/prefs/UserPrefsStore;)Ll1/e;

    move-result-object v1

    iget-object v2, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateLibrary$2;->this$0:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    invoke-static {v2}, Lcom/ar/music/app/data/prefs/UserPrefsStore;->access$getJson$p(Lcom/ar/music/app/data/prefs/UserPrefsStore;)Le3/c;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, Lcom/ar/music/app/data/LibrarySnapshot;->Companion:Lcom/ar/music/app/data/LibrarySnapshot$Companion;

    invoke-virtual {v3}, Lcom/ar/music/app/data/LibrarySnapshot$Companion;->serializer()Lkotlinx/serialization/KSerializer;

    move-result-object v3

    invoke-virtual {v2, v3, v0}, Le3/c;->b(Lkotlinx/serialization/KSerializer;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v1, v0}, Ll1/b;->d(Ll1/e;Ljava/lang/Object;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
