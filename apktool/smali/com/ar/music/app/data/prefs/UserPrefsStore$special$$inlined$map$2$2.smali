.class public final Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$2$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT2/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$2;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;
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

    iput-object p1, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$2$2;->$this_unsafeFlow:LT2/g;

    iput-object p2, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$2$2;->this$0:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;
    .locals 13

    instance-of v0, p2, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$2$2$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$2$2$1;

    iget v1, v0, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$2$2$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$2$2$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$2$2$1;

    invoke-direct {v0, p0, p2}, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$2$2$1;-><init>(Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$2$2;Lu2/d;)V

    :goto_0
    iget-object p2, v0, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$2$2$1;->result:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$2$2$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p2, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$2$2;->$this_unsafeFlow:LT2/g;

    check-cast p1, Ll1/b;

    iget-object v2, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$2$2;->this$0:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    invoke-static {v2}, Lcom/ar/music/app/data/prefs/UserPrefsStore;->access$getLibraryKey$p(Lcom/ar/music/app/data/prefs/UserPrefsStore;)Ll1/e;

    move-result-object v4

    invoke-virtual {p1, v4}, Ll1/b;->c(Ll1/e;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    const/4 v4, 0x0

    if-eqz p1, :cond_5

    invoke-static {p1}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_3

    goto :goto_2

    :cond_3
    :try_start_0
    invoke-static {v2}, Lcom/ar/music/app/data/prefs/UserPrefsStore;->access$getJson$p(Lcom/ar/music/app/data/prefs/UserPrefsStore;)Le3/c;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, Lcom/ar/music/app/data/LibrarySnapshot;->Companion:Lcom/ar/music/app/data/LibrarySnapshot$Companion;

    invoke-virtual {v5}, Lcom/ar/music/app/data/LibrarySnapshot$Companion;->serializer()Lkotlinx/serialization/KSerializer;

    move-result-object v5

    invoke-virtual {v2, p1, v5}, Le3/c;->a(Ljava/lang/String;Lkotlinx/serialization/KSerializer;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object p1

    :goto_1
    instance-of v2, p1, Lq2/k;

    if-eqz v2, :cond_4

    goto :goto_2

    :cond_4
    move-object v4, p1

    :cond_5
    :goto_2
    check-cast v4, Lcom/ar/music/app/data/LibrarySnapshot;

    if-nez v4, :cond_6

    new-instance v4, Lcom/ar/music/app/data/LibrarySnapshot;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/16 v11, 0x1f

    const/4 v12, 0x0

    move-object v5, v4

    invoke-direct/range {v5 .. v12}, Lcom/ar/music/app/data/LibrarySnapshot;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILE2/g;)V

    :cond_6
    iput v3, v0, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$2$2$1;->label:I

    invoke-interface {p2, v4, v0}, LT2/g;->emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_7

    return-object v1

    :cond_7
    :goto_3
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
