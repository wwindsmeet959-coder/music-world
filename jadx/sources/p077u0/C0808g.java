package p077u0;

import p001a0.k;
import p013d1.r;

/* JADX INFO: renamed from: u0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0808g implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0808g f11327a = new C0808g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f11328b;

    @Override // p001a0.k
    public final boolean a() {
        Boolean bool = f11328b;
        if (bool != null) {
            return bool.booleanValue();
        }
        r.s("canFocus is read before it is written");
        throw null;
    }

    @Override // p001a0.k
    public final void b(boolean z3) {
        f11328b = Boolean.valueOf(z3);
    }
}
