package h3;

import java.util.regex.Pattern;
import u3.C0834h;
import u3.D;
import u3.InterfaceC0836j;

/* JADX INFO: loaded from: classes.dex */
public final class x extends H1.n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f8363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f8364e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f8365f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final InterfaceC0836j f8366g;

    public /* synthetic */ x(Object obj, long j4, InterfaceC0836j interfaceC0836j, int i4) {
        this.f8363d = i4;
        this.f8365f = obj;
        this.f8364e = j4;
        this.f8366g = interfaceC0836j;
    }

    @Override // H1.n
    public final long b() {
        switch (this.f8363d) {
            case 0:
                break;
        }
        return this.f8364e;
    }

    @Override // H1.n
    public final q c() {
        Object obj = this.f8365f;
        switch (this.f8363d) {
            case 0:
                return (q) obj;
            default:
                String str = (String) obj;
                if (str == null) {
                    return null;
                }
                Pattern pattern = q.f8271c;
                try {
                    return p067r2.x.i(str);
                } catch (IllegalArgumentException unused) {
                    return null;
                }
        }
    }

    @Override // H1.n
    public final InterfaceC0836j i() {
        switch (this.f8363d) {
            case 0:
                return (C0834h) this.f8366g;
            default:
                return (D) this.f8366g;
        }
    }
}
