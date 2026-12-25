.class public final Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$1$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT2/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$1;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LT2/g;"
    }
.end annotation


# instance fields
.field final synthetic $this_unsafeFlow:LT2/g;

.field final synthetic this$0:Lcom/ar/music/app/data/prefs/UserPrefsStore;


# direct methods
.method public constructor <init>(LT2/g;Lcom/ar/music/app/data/prefs/UserPrefsStore;)V
    .locals 0

    iput-object p1, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$1$2;->$this_unsafeFlow:LT2/g;

    iput-object p2, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$1$2;->this$0:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;
    .locals 34

    move-object/from16 v1, p0

    move-object/from16 v0, p2

    instance-of v2, v0, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$1$2$1;

    if-eqz v2, :cond_0

    move-object v2, v0

    check-cast v2, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$1$2$1;

    iget v3, v2, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$1$2$1;->label:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$1$2$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v2, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$1$2$1;

    invoke-direct {v2, v1, v0}, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$1$2$1;-><init>(Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$1$2;Lu2/d;)V

    :goto_0
    iget-object v0, v2, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$1$2$1;->result:Ljava/lang/Object;

    sget-object v3, Lv2/a;->d:Lv2/a;

    iget v4, v2, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$1$2$1;->label:I

    const/4 v5, 0x1

    if-eqz v4, :cond_2

    if-ne v4, v5, :cond_1

    invoke-static {v0}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v0}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object v4, v1, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$1$2;->$this_unsafeFlow:LT2/g;

    move-object/from16 v0, p1

    check-cast v0, Ll1/b;

    iget-object v6, v1, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$1$2;->this$0:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    invoke-static {v6}, Lcom/ar/music/app/data/prefs/UserPrefsStore;->access$getSettingsKey$p(Lcom/ar/music/app/data/prefs/UserPrefsStore;)Ll1/e;

    move-result-object v7

    invoke-virtual {v0, v7}, Ll1/b;->c(Ll1/e;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const/4 v7, 0x0

    if-eqz v0, :cond_5

    invoke-static {v0}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v8

    if-eqz v8, :cond_3

    goto :goto_2

    :cond_3
    :try_start_0
    invoke-static {v6}, Lcom/ar/music/app/data/prefs/UserPrefsStore;->access$getJson$p(Lcom/ar/music/app/data/prefs/UserPrefsStore;)Le3/c;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, Lcom/ar/music/app/data/Settings;->Companion:Lcom/ar/music/app/data/Settings$Companion;

    invoke-virtual {v8}, Lcom/ar/music/app/data/Settings$Companion;->serializer()Lkotlinx/serialization/KSerializer;

    move-result-object v8

    invoke-virtual {v6, v0, v8}, Le3/c;->a(Ljava/lang/String;Lkotlinx/serialization/KSerializer;)Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    :goto_1
    instance-of v6, v0, Lq2/k;

    if-eqz v6, :cond_4

    goto :goto_2

    :cond_4
    move-object v7, v0

    :cond_5
    :goto_2
    check-cast v7, Lcom/ar/music/app/data/Settings;

    if-nez v7, :cond_6

    new-instance v7, Lcom/ar/music/app/data/Settings;

    move-object v8, v7

    const/16 v30, 0x0

    const/16 v31, 0x0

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

    const/16 v28, 0x0

    const/16 v29, 0x0

    const v32, 0x7fffff

    const/16 v33, 0x0

    invoke-direct/range {v8 .. v33}, Lcom/ar/music/app/data/Settings;-><init>(Ljava/lang/String;Ljava/lang/String;FFFFFFFZLjava/lang/String;Ljava/lang/String;ZIZFZLjava/util/List;FZZZFILE2/g;)V

    :cond_6
    iput v5, v2, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$1$2$1;->label:I

    invoke-interface {v4, v7, v2}, LT2/g;->emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_7

    return-object v3

    :cond_7
    :goto_3
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0
.end method
