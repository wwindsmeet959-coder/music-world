package T1;

import com.ar.music.app.playback.ArStreamDataSourceFactory;
import com.ar.music.app.playback.AudioEffectsManager;
import com.ar.music.app.playback.PlaybackService;
import com.ar.music.app.playback.PlaybackService_GeneratedInjector;
import com.ar.music.app.playback.PlaybackService_MembersInjector;

/* JADX INFO: loaded from: classes.dex */
public final class j implements PlaybackService_GeneratedInjector, p029h2.c, p052n2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f3374a;

    public j(l lVar) {
        this.f3374a = lVar;
    }

    @Override // com.ar.music.app.playback.PlaybackService_GeneratedInjector
    public final void injectPlaybackService(PlaybackService playbackService) {
        l lVar = this.f3374a;
        PlaybackService_MembersInjector.injectEffects(playbackService, (AudioEffectsManager) lVar.f3389m.get());
        PlaybackService_MembersInjector.injectStreamDataSourceFactory(playbackService, (ArStreamDataSourceFactory) lVar.f3392p.get());
    }
}
