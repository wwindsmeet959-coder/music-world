package androidx.lifecycle;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class A implements InterfaceC0425t {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final A f6159l = new A();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6161e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Handler f6164h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6162f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6163g = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0427v f6165i = new C0427v(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final F.t f6166j = new F.t(3, this);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final A.G f6167k = new A.G(20, this);

    @Override // androidx.lifecycle.InterfaceC0425t
    public final N a() {
        return this.f6165i;
    }

    public final void b() {
        int i4 = this.f6161e + 1;
        this.f6161e = i4;
        if (i4 == 1) {
            if (this.f6162f) {
                this.f6165i.l(EnumC0420n.ON_RESUME);
                this.f6162f = false;
            } else {
                Handler handler = this.f6164h;
                E2.l.b(handler);
                handler.removeCallbacks(this.f6166j);
            }
        }
    }
}
