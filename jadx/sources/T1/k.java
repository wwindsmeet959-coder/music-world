package T1;

import com.ar.music.app.data.ProfileRepository;
import com.ar.music.app.data.db.AppModule_ProvideDatabaseFactory;
import com.ar.music.app.data.db.AppModule_ProvideProfileDaoFactory;
import com.ar.music.app.data.db.ArDatabase;
import com.ar.music.app.data.prefs.PrefsModule_ProvideDataStoreFactory;
import com.ar.music.app.data.prefs.PrefsModule_ProvideJsonFactory;
import com.ar.music.app.data.prefs.UserPrefsStore;
import com.ar.music.app.data.remote.ArApi;
import com.ar.music.app.data.remote.LrcLibClient;
import com.ar.music.app.data.remote.StreamResolver;
import com.ar.music.app.data.remote.YtMusicClient;
import com.ar.music.app.di.NetworkModule_ProvideOkHttpClientFactory;
import com.ar.music.app.playback.ArStreamDataSourceFactory;
import com.ar.music.app.playback.AudioEffectsManager;
import com.ar.music.app.playback.OfflineDownloadManager;
import h3.s;
import p028h1.InterfaceC0598h;

/* JADX INFO: loaded from: classes.dex */
public final class k implements p056o2.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f3375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3376b;

    public k(l lVar, int i4) {
        this.f3375a = lVar;
        this.f3376b = i4;
    }

    @Override // p060p2.a
    public final Object get() {
        l lVar = this.f3375a;
        int i4 = this.f3376b;
        switch (i4) {
            case 0:
                return new ArApi((s) lVar.f3379c.get(), (YtMusicClient) lVar.f3380d.get(), (StreamResolver) lVar.f3381e.get(), (LrcLibClient) lVar.f3382f.get());
            case 1:
                return NetworkModule_ProvideOkHttpClientFactory.provideOkHttpClient();
            case 2:
                return new YtMusicClient((s) lVar.f3379c.get());
            case 3:
                return new StreamResolver((s) lVar.f3379c.get());
            case 4:
                return new LrcLibClient((s) lVar.f3379c.get());
            case 5:
                return new UserPrefsStore((InterfaceC0598h) lVar.f3384h.get(), (e3.c) lVar.f3385i.get());
            case 6:
                return PrefsModule_ProvideDataStoreFactory.provideDataStore(p048m2.b.a(lVar.f3377a));
            case 7:
                return PrefsModule_ProvideJsonFactory.provideJson();
            case 8:
                return AppModule_ProvideDatabaseFactory.provideDatabase(p048m2.b.a(lVar.f3377a));
            case 9:
                return new OfflineDownloadManager(p048m2.b.a(lVar.f3377a), (ArApi) lVar.f3383g.get(), l.a(lVar));
            case 10:
                return new AudioEffectsManager();
            case 11:
                return new ProfileRepository(p048m2.b.a(lVar.f3377a), AppModule_ProvideProfileDaoFactory.provideProfileDao((ArDatabase) lVar.f3387k.get()));
            case 12:
                return new U1.l(p048m2.b.a(lVar.f3377a));
            case 13:
                return new ArStreamDataSourceFactory((StreamResolver) lVar.f3381e.get(), (s) lVar.f3379c.get());
            default:
                throw new AssertionError(i4);
        }
    }
}
