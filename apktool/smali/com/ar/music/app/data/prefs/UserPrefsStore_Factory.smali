.class public final Lcom/ar/music/app/data/prefs/UserPrefsStore_Factory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo2/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lo2/c;"
    }
.end annotation


# instance fields
.field private final dataStoreProvider:Lp2/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp2/a;"
        }
    .end annotation
.end field

.field private final jsonProvider:Lp2/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp2/a;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lp2/a;Lp2/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp2/a;",
            "Lp2/a;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore_Factory;->dataStoreProvider:Lp2/a;

    iput-object p2, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore_Factory;->jsonProvider:Lp2/a;

    return-void
.end method

.method public static create(Lp2/a;Lp2/a;)Lcom/ar/music/app/data/prefs/UserPrefsStore_Factory;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp2/a;",
            "Lp2/a;",
            ")",
            "Lcom/ar/music/app/data/prefs/UserPrefsStore_Factory;"
        }
    .end annotation

    new-instance v0, Lcom/ar/music/app/data/prefs/UserPrefsStore_Factory;

    invoke-direct {v0, p0, p1}, Lcom/ar/music/app/data/prefs/UserPrefsStore_Factory;-><init>(Lp2/a;Lp2/a;)V

    return-object v0
.end method

.method public static newInstance(Lh1/h;Le3/c;)Lcom/ar/music/app/data/prefs/UserPrefsStore;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh1/h;",
            "Le3/c;",
            ")",
            "Lcom/ar/music/app/data/prefs/UserPrefsStore;"
        }
    .end annotation

    new-instance v0, Lcom/ar/music/app/data/prefs/UserPrefsStore;

    invoke-direct {v0, p0, p1}, Lcom/ar/music/app/data/prefs/UserPrefsStore;-><init>(Lh1/h;Le3/c;)V

    return-object v0
.end method


# virtual methods
.method public get()Lcom/ar/music/app/data/prefs/UserPrefsStore;
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore_Factory;->dataStoreProvider:Lp2/a;

    invoke-interface {v0}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh1/h;

    iget-object v1, p0, Lcom/ar/music/app/data/prefs/UserPrefsStore_Factory;->jsonProvider:Lp2/a;

    invoke-interface {v1}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Le3/c;

    invoke-static {v0, v1}, Lcom/ar/music/app/data/prefs/UserPrefsStore_Factory;->newInstance(Lh1/h;Le3/c;)Lcom/ar/music/app/data/prefs/UserPrefsStore;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ar/music/app/data/prefs/UserPrefsStore_Factory;->get()Lcom/ar/music/app/data/prefs/UserPrefsStore;

    move-result-object v0

    return-object v0
.end method
