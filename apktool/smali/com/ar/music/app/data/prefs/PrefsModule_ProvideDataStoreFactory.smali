.class public final Lcom/ar/music/app/data/prefs/PrefsModule_ProvideDataStoreFactory;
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
.field private final contextProvider:Lp2/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp2/a;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lp2/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp2/a;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/data/prefs/PrefsModule_ProvideDataStoreFactory;->contextProvider:Lp2/a;

    return-void
.end method

.method public static create(Lp2/a;)Lcom/ar/music/app/data/prefs/PrefsModule_ProvideDataStoreFactory;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp2/a;",
            ")",
            "Lcom/ar/music/app/data/prefs/PrefsModule_ProvideDataStoreFactory;"
        }
    .end annotation

    new-instance v0, Lcom/ar/music/app/data/prefs/PrefsModule_ProvideDataStoreFactory;

    invoke-direct {v0, p0}, Lcom/ar/music/app/data/prefs/PrefsModule_ProvideDataStoreFactory;-><init>(Lp2/a;)V

    return-object v0
.end method

.method public static provideDataStore(Landroid/content/Context;)Lh1/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Lh1/h;"
        }
    .end annotation

    sget-object v0, Lcom/ar/music/app/data/prefs/PrefsModule;->INSTANCE:Lcom/ar/music/app/data/prefs/PrefsModule;

    invoke-virtual {v0, p0}, Lcom/ar/music/app/data/prefs/PrefsModule;->provideDataStore(Landroid/content/Context;)Lh1/h;

    move-result-object p0

    invoke-static {p0}, Ld1/L;->f(Ljava/lang/Object;)V

    return-object p0
.end method


# virtual methods
.method public get()Lh1/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lh1/h;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/ar/music/app/data/prefs/PrefsModule_ProvideDataStoreFactory;->contextProvider:Lp2/a;

    invoke-interface {v0}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-static {v0}, Lcom/ar/music/app/data/prefs/PrefsModule_ProvideDataStoreFactory;->provideDataStore(Landroid/content/Context;)Lh1/h;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ar/music/app/data/prefs/PrefsModule_ProvideDataStoreFactory;->get()Lh1/h;

    move-result-object v0

    return-object v0
.end method
