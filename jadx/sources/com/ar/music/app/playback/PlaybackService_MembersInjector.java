package com.ar.music.app.playback;

/* JADX INFO: loaded from: classes.dex */
public final class PlaybackService_MembersInjector implements p017e2.a {
    private final p060p2.a effectsProvider;
    private final p060p2.a streamDataSourceFactoryProvider;

    public PlaybackService_MembersInjector(p060p2.a aVar, p060p2.a aVar2) {
        this.effectsProvider = aVar;
        this.streamDataSourceFactoryProvider = aVar2;
    }

    public static p017e2.a create(p060p2.a aVar, p060p2.a aVar2) {
        return new PlaybackService_MembersInjector(aVar, aVar2);
    }

    public static void injectEffects(PlaybackService playbackService, AudioEffectsManager audioEffectsManager) {
        playbackService.effects = audioEffectsManager;
    }

    public static void injectStreamDataSourceFactory(PlaybackService playbackService, ArStreamDataSourceFactory arStreamDataSourceFactory) {
        playbackService.streamDataSourceFactory = arStreamDataSourceFactory;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: injectMembers(Ljava/lang/Object;)V */
    public void injectMembers(PlaybackService playbackService) {
        injectEffects(playbackService, (AudioEffectsManager) this.effectsProvider.get());
        injectStreamDataSourceFactory(playbackService, (ArStreamDataSourceFactory) this.streamDataSourceFactoryProvider.get());
    }
}
