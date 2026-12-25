package T1;

import V1.S2;
import com.ar.music.app.data.ProfileRepository;
import com.ar.music.app.data.db.AppModule_ProvidePlaylistDaoFactory;
import com.ar.music.app.data.db.AppModule_ProvideTrackDaoFactory;
import com.ar.music.app.data.db.ArDatabase;
import com.ar.music.app.data.prefs.UserPrefsStore;
import com.ar.music.app.data.remote.ArApi;
import com.ar.music.app.playback.AudioEffectsManager;
import com.ar.music.app.playback.OfflineDownloadManager;

/* JADX INFO: loaded from: classes.dex */
public final class m implements p056o2.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f3393a;

    public m(l lVar) {
        this.f3393a = lVar;
    }

    @Override // p060p2.a
    public final Object get() {
        l lVar = this.f3393a;
        return new S2(p048m2.b.a(lVar.f3377a), (ArApi) lVar.f3383g.get(), (UserPrefsStore) lVar.f3386j.get(), AppModule_ProvideTrackDaoFactory.provideTrackDao((ArDatabase) lVar.f3387k.get()), AppModule_ProvidePlaylistDaoFactory.providePlaylistDao((ArDatabase) lVar.f3387k.get()), l.a(lVar), (OfflineDownloadManager) lVar.f3388l.get(), (AudioEffectsManager) lVar.f3389m.get(), (e3.c) lVar.f3385i.get(), (ProfileRepository) lVar.f3390n.get(), (U1.l) lVar.f3391o.get());
    }
}
