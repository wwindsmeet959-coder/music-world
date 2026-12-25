.class final Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$2;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/prefs/UserPrefsStore;->updateSettings(LD2/c;Lu2/d;)Ljava/lang/Object;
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
    c = "com.ar.music.app.data.prefs.UserPrefsStore$updateSettings$2"
    f = "UserPrefsStore.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field final synthetic $next:LE2/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LE2/w;"
        }
    .end annotation
.end field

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
.method public constructor <init>(LD2/c;Lcom/ar/music/app/data/prefs/UserPrefsStore;LE2/w;Lu2/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LD2/c;",
            "Lcom/ar/music/app/data/prefs/UserPrefsStore;",
            "LE2/w;",
            "Lu2/d;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$2;->$transform:LD2/c;

    iput-object p2, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$2;->this$0:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    iput-object p3, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$2;->$next:LE2/w;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lu2/d;",
            ")",
            "Lu2/d;"
        }
    .end annotation

    new-instance v0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$2;

    iget-object v1, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$2;->$transform:LD2/c;

    iget-object v2, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$2;->this$0:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    iget-object v3, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$2;->$next:LE2/w;

    invoke-direct {v0, v1, v2, v3, p2}, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$2;-><init>(LD2/c;Lcom/ar/music/app/data/prefs/UserPrefsStore;LE2/w;Lu2/d;)V

    iput-object p1, v0, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$2;->L$0:Ljava/lang/Object;

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ll1/b;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$2;->invoke(Ll1/b;Lu2/d;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$2;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$2;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 32

    move-object/from16 v1, p0

    iget v0, v1, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$2;->label:I

    if-nez v0, :cond_4

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object v0, v1, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$2;->L$0:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Ll1/b;

    iget-object v3, v1, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$2;->$transform:LD2/c;

    iget-object v0, v1, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$2;->this$0:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    invoke-static {v0}, Lcom/ar/music/app/data/prefs/UserPrefsStore;->access$getSettingsKey$p(Lcom/ar/music/app/data/prefs/UserPrefsStore;)Ll1/e;

    move-result-object v4

    invoke-virtual {v2, v4}, Ll1/b;->c(Ll1/e;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    const/4 v5, 0x0

    if-eqz v4, :cond_2

    invoke-static {v4}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v6

    if-eqz v6, :cond_0

    goto :goto_1

    :cond_0
    :try_start_0
    invoke-static {v0}, Lcom/ar/music/app/data/prefs/UserPrefsStore;->access$getJson$p(Lcom/ar/music/app/data/prefs/UserPrefsStore;)Le3/c;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, Lcom/ar/music/app/data/Settings;->Companion:Lcom/ar/music/app/data/Settings$Companion;

    invoke-virtual {v6}, Lcom/ar/music/app/data/Settings$Companion;->serializer()Lkotlinx/serialization/KSerializer;

    move-result-object v6

    invoke-virtual {v0, v4, v6}, Le3/c;->a(Ljava/lang/String;Lkotlinx/serialization/KSerializer;)Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    :goto_0
    instance-of v4, v0, Lq2/k;

    if-eqz v4, :cond_1

    goto :goto_1

    :cond_1
    move-object v5, v0

    :cond_2
    :goto_1
    check-cast v5, Lcom/ar/music/app/data/Settings;

    if-nez v5, :cond_3

    new-instance v5, Lcom/ar/music/app/data/Settings;

    move-object v6, v5

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const v30, 0x7fffff

    const/16 v31, 0x0

    invoke-direct/range {v6 .. v31}, Lcom/ar/music/app/data/Settings;-><init>(Ljava/lang/String;Ljava/lang/String;FFFFFFFZLjava/lang/String;Ljava/lang/String;ZIZFZLjava/util/List;FZZZFILE2/g;)V

    :cond_3
    invoke-interface {v3, v5}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ar/music/app/data/Settings;

    iget-object v3, v1, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$2;->$next:LE2/w;

    iput-object v0, v3, LE2/w;->d:Ljava/lang/Object;

    iget-object v3, v1, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$2;->this$0:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    invoke-static {v3}, Lcom/ar/music/app/data/prefs/UserPrefsStore;->access$getSettingsKey$p(Lcom/ar/music/app/data/prefs/UserPrefsStore;)Ll1/e;

    move-result-object v3

    iget-object v4, v1, Lcom/ar/music/app/data/prefs/UserPrefsStore$updateSettings$2;->this$0:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    invoke-static {v4}, Lcom/ar/music/app/data/prefs/UserPrefsStore;->access$getJson$p(Lcom/ar/music/app/data/prefs/UserPrefsStore;)Le3/c;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, Lcom/ar/music/app/data/Settings;->Companion:Lcom/ar/music/app/data/Settings$Companion;

    invoke-virtual {v5}, Lcom/ar/music/app/data/Settings$Companion;->serializer()Lkotlinx/serialization/KSerializer;

    move-result-object v5

    invoke-virtual {v4, v5, v0}, Le3/c;->b(Lkotlinx/serialization/KSerializer;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v3, v0}, Ll1/b;->d(Ll1/e;Ljava/lang/Object;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
