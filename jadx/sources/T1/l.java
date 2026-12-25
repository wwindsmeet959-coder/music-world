package T1;

import com.ar.music.app.data.db.AppModule_ProvideDownloadDaoFactory;
import com.ar.music.app.data.db.ArDatabase;
import com.ar.music.app.data.db.DownloadDao;

/* JADX INFO: loaded from: classes.dex */
public final class l extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p048m2.a f3377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f3378b = this;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p056o2.c f3379c = p056o2.a.a(new k(this, 1));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p056o2.c f3380d = p056o2.a.a(new k(this, 2));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p056o2.c f3381e = p056o2.a.a(new k(this, 3));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p056o2.c f3382f = p056o2.a.a(new k(this, 4));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p056o2.c f3383g = p056o2.a.a(new k(this, 0));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p056o2.c f3384h = p056o2.a.a(new k(this, 6));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p056o2.c f3385i = p056o2.a.a(new k(this, 7));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p056o2.c f3386j = p056o2.a.a(new k(this, 5));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p056o2.c f3387k = p056o2.a.a(new k(this, 8));

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p056o2.c f3388l = p056o2.a.a(new k(this, 9));

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p056o2.c f3389m = p056o2.a.a(new k(this, 10));

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p056o2.c f3390n = p056o2.a.a(new k(this, 11));

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p056o2.c f3391o = p056o2.a.a(new k(this, 12));

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p056o2.c f3392p = p056o2.a.a(new k(this, 13));

    public l(p048m2.a aVar) {
        this.f3377a = aVar;
    }

    public static DownloadDao a(l lVar) {
        return AppModule_ProvideDownloadDaoFactory.provideDownloadDao((ArDatabase) lVar.f3387k.get());
    }
}
