.class public final LT1/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ar/music/app/playback/PlaybackService_GeneratedInjector;
.implements Lh2/c;
.implements Ln2/a;


# instance fields
.field public final a:LT1/l;


# direct methods
.method public constructor <init>(LT1/l;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LT1/j;->a:LT1/l;

    return-void
.end method


# virtual methods
.method public final injectPlaybackService(Lcom/ar/music/app/playback/PlaybackService;)V
    .locals 2

    iget-object v0, p0, LT1/j;->a:LT1/l;

    iget-object v1, v0, LT1/l;->m:Lo2/c;

    invoke-interface {v1}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ar/music/app/playback/AudioEffectsManager;

    invoke-static {p1, v1}, Lcom/ar/music/app/playback/PlaybackService_MembersInjector;->injectEffects(Lcom/ar/music/app/playback/PlaybackService;Lcom/ar/music/app/playback/AudioEffectsManager;)V

    iget-object v0, v0, LT1/l;->p:Lo2/c;

    invoke-interface {v0}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ar/music/app/playback/ArStreamDataSourceFactory;

    invoke-static {p1, v0}, Lcom/ar/music/app/playback/PlaybackService_MembersInjector;->injectStreamDataSourceFactory(Lcom/ar/music/app/playback/PlaybackService;Lcom/ar/music/app/playback/ArStreamDataSourceFactory;)V

    return-void
.end method
