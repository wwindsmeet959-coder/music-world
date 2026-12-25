.class public final Lcom/ar/music/app/data/prefs/PrefsModule_ProvideJsonFactory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo2/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ar/music/app/data/prefs/PrefsModule_ProvideJsonFactory$InstanceHolder;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lo2/c;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static create()Lcom/ar/music/app/data/prefs/PrefsModule_ProvideJsonFactory;
    .locals 1

    invoke-static {}, Lcom/ar/music/app/data/prefs/PrefsModule_ProvideJsonFactory$InstanceHolder;->a()Lcom/ar/music/app/data/prefs/PrefsModule_ProvideJsonFactory;

    move-result-object v0

    return-object v0
.end method

.method public static provideJson()Le3/c;
    .locals 1

    sget-object v0, Lcom/ar/music/app/data/prefs/PrefsModule;->INSTANCE:Lcom/ar/music/app/data/prefs/PrefsModule;

    invoke-virtual {v0}, Lcom/ar/music/app/data/prefs/PrefsModule;->provideJson()Le3/c;

    move-result-object v0

    invoke-static {v0}, Ld1/L;->f(Ljava/lang/Object;)V

    return-object v0
.end method


# virtual methods
.method public get()Le3/c;
    .locals 1

    .line 2
    invoke-static {}, Lcom/ar/music/app/data/prefs/PrefsModule_ProvideJsonFactory;->provideJson()Le3/c;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ar/music/app/data/prefs/PrefsModule_ProvideJsonFactory;->get()Le3/c;

    move-result-object v0

    return-object v0
.end method
