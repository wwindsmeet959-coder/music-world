.class public final Lcom/ar/music/app/playback/PlaybackService$onCreate$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/common/Player$Listener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/playback/PlaybackService;->onCreate()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/ar/music/app/playback/PlaybackService;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/playback/PlaybackService;)V
    .locals 0

    iput-object p1, p0, Lcom/ar/music/app/playback/PlaybackService$onCreate$1;->this$0:Lcom/ar/music/app/playback/PlaybackService;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onAudioSessionIdChanged(I)V
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/playback/PlaybackService$onCreate$1;->this$0:Lcom/ar/music/app/playback/PlaybackService;

    invoke-virtual {v0}, Lcom/ar/music/app/playback/PlaybackService;->getEffects()Lcom/ar/music/app/playback/AudioEffectsManager;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/ar/music/app/playback/AudioEffectsManager;->attachSession(I)V

    return-void
.end method
