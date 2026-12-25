package p044l2;

import A.G;
import T1.l;
import com.ar.music.app.ArMusicApp;
import p048m2.a;
import p052n2.b;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b<Object> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Object f8847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f8848e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e f8849f;

    public d(e eVar) {
        this.f8849f = eVar;
    }

    @Override // p052n2.b
    public Object generatedComponent() {
        if (this.f8847d == null) {
            synchronized (this.f8848e) {
                try {
                    if (this.f8847d == null) {
                        this.f8847d = new l(new a((ArMusicApp) ((G) this.f8849f).f30e));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f8847d;
    }
}
