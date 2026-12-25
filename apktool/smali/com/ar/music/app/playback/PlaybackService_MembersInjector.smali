.class public final Lcom/ar/music/app/playback/PlaybackService_MembersInjector;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le2/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Le2/a;"
    }
.end annotation


# instance fields
.field private final effectsProvider:Lp2/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp2/a;"
        }
    .end annotation
.end field

.field private final streamDataSourceFactoryProvider:Lp2/a;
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

    iput-object p1, p0, Lcom/ar/music/app/playback/PlaybackService_MembersInjector;->effectsProvider:Lp2/a;

    iput-object p2, p0, Lcom/ar/music/app/playback/PlaybackService_MembersInjector;->streamDataSourceFactoryProvider:Lp2/a;

    return-void
.end method

.method public static create(Lp2/a;Lp2/a;)Le2/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp2/a;",
            "Lp2/a;",
            ")",
            "Le2/a;"
        }
    .end annotation

    new-instance v0, Lcom/ar/music/app/playback/PlaybackService_MembersInjector;

    invoke-direct {v0, p0, p1}, Lcom/ar/music/app/playback/PlaybackService_MembersInjector;-><init>(Lp2/a;Lp2/a;)V

    return-object v0
.end method

.method public static injectEffects(Lcom/ar/music/app/playback/PlaybackService;Lcom/ar/music/app/playback/AudioEffectsManager;)V
    .locals 0

    iput-object p1, p0, Lcom/ar/music/app/playback/PlaybackService;->effects:Lcom/ar/music/app/playback/AudioEffectsManager;

    return-void
.end method

.method public static injectStreamDataSourceFactory(Lcom/ar/music/app/playback/PlaybackService;Lcom/ar/music/app/playback/ArStreamDataSourceFactory;)V
    .locals 0

    iput-object p1, p0, Lcom/ar/music/app/playback/PlaybackService;->streamDataSourceFactory:Lcom/ar/music/app/playback/ArStreamDataSourceFactory;

    return-void
.end method


# virtual methods
.method public injectMembers(Lcom/ar/music/app/playback/PlaybackService;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ar/music/app/playback/PlaybackService_MembersInjector;->effectsProvider:Lp2/a;

    invoke-interface {v0}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ar/music/app/playback/AudioEffectsManager;

    invoke-static {p1, v0}, Lcom/ar/music/app/playback/PlaybackService_MembersInjector;->injectEffects(Lcom/ar/music/app/playback/PlaybackService;Lcom/ar/music/app/playback/AudioEffectsManager;)V

    .line 3
    iget-object v0, p0, Lcom/ar/music/app/playback/PlaybackService_MembersInjector;->streamDataSourceFactoryProvider:Lp2/a;

    invoke-interface {v0}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ar/music/app/playback/ArStreamDataSourceFactory;

    invoke-static {p1, v0}, Lcom/ar/music/app/playback/PlaybackService_MembersInjector;->injectStreamDataSourceFactory(Lcom/ar/music/app/playback/PlaybackService;Lcom/ar/music/app/playback/ArStreamDataSourceFactory;)V

    return-void
.end method

.method public bridge synthetic injectMembers(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/ar/music/app/playback/PlaybackService;

    invoke-virtual {p0, p1}, Lcom/ar/music/app/playback/PlaybackService_MembersInjector;->injectMembers(Lcom/ar/music/app/playback/PlaybackService;)V

    return-void
.end method
