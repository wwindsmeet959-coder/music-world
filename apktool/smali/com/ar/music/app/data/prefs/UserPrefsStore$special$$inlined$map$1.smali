.class public final Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT2/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/prefs/UserPrefsStore;-><init>(Lh1/h;Le3/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LT2/f;"
    }
.end annotation


# instance fields
.field final synthetic $this_unsafeTransform$inlined:LT2/f;

.field final synthetic this$0:Lcom/ar/music/app/data/prefs/UserPrefsStore;


# direct methods
.method public constructor <init>(LT2/f;Lcom/ar/music/app/data/prefs/UserPrefsStore;)V
    .locals 0

    iput-object p1, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$1;->$this_unsafeTransform$inlined:LT2/f;

    iput-object p2, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$1;->this$0:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public collect(LT2/g;Lu2/d;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$1;->$this_unsafeTransform$inlined:LT2/f;

    new-instance v1, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$1$2;

    iget-object v2, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$1;->this$0:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    invoke-direct {v1, p1, v2}, Lcom/ar/music/app/data/prefs/UserPrefsStore$special$$inlined$map$1$2;-><init>(LT2/g;Lcom/ar/music/app/data/prefs/UserPrefsStore;)V

    invoke-interface {v0, v1, p2}, LT2/f;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
