package J;

import android.os.Looper;

/* JADX INFO: renamed from: J.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0097a extends E2.m implements D2.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0097a f1983f = new C0097a(0, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0097a f1984g = new C0097a(0, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1985e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0097a(int i4, int i5) {
        super(i4);
        this.f1985e = i5;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f1985e) {
            case 0:
                return Looper.getMainLooper() != null ? D.f1838d : D0.f1840d;
            default:
                C0103d.z("Unexpected call to default provider");
                throw null;
        }
    }
}
