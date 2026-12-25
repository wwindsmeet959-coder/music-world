.class public final Lcom/ar/music/app/playback/AudioEffectsManager_Factory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo2/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ar/music/app/playback/AudioEffectsManager_Factory$InstanceHolder;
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

.method public static create()Lcom/ar/music/app/playback/AudioEffectsManager_Factory;
    .locals 1

    invoke-static {}, Lcom/ar/music/app/playback/AudioEffectsManager_Factory$InstanceHolder;->a()Lcom/ar/music/app/playback/AudioEffectsManager_Factory;

    move-result-object v0

    return-object v0
.end method

.method public static newInstance()Lcom/ar/music/app/playback/AudioEffectsManager;
    .locals 1

    new-instance v0, Lcom/ar/music/app/playback/AudioEffectsManager;

    invoke-direct {v0}, Lcom/ar/music/app/playback/AudioEffectsManager;-><init>()V

    return-object v0
.end method


# virtual methods
.method public get()Lcom/ar/music/app/playback/AudioEffectsManager;
    .locals 1

    .line 2
    invoke-static {}, Lcom/ar/music/app/playback/AudioEffectsManager_Factory;->newInstance()Lcom/ar/music/app/playback/AudioEffectsManager;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ar/music/app/playback/AudioEffectsManager_Factory;->get()Lcom/ar/music/app/playback/AudioEffectsManager;

    move-result-object v0

    return-object v0
.end method
