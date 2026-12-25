package J1;

import android.net.Uri;
import p064q2.n;

/* JADX INFO: loaded from: classes.dex */
public final class i implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f2306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f2307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2308c;

    public i(n nVar, n nVar2, boolean z3) {
        this.f2306a = nVar;
        this.f2307b = nVar2;
        this.f2308c = z3;
    }

    @Override // J1.f
    public final g a(Object obj, P1.m mVar) {
        Uri uri = (Uri) obj;
        if (E2.l.a(uri.getScheme(), "http") || E2.l.a(uri.getScheme(), "https")) {
            return new l(uri.toString(), mVar, this.f2306a, this.f2307b, this.f2308c);
        }
        return null;
    }
}
