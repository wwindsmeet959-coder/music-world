package p065r;

import p053o.AbstractC0644e;
import p053o.C0659u;
import p053o.InterfaceC0651l;
import p053o.m0;

/* JADX INFO: renamed from: r.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0710f implements InterfaceC0706d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m0 f10386b = AbstractC0644e.m(125, 0, new C0659u(0.25f, 0.1f, 0.25f), 2);

    @Override // p065r.InterfaceC0706d
    public final float a(float f4, float f5, float f6) {
        float fAbs = Math.abs((f5 + f4) - f4);
        float f7 = (0.3f * f6) - (0.0f * fAbs);
        float f8 = f6 - f7;
        if ((fAbs <= f6) && f8 < fAbs) {
            f7 = f6 - fAbs;
        }
        return f4 - f7;
    }

    @Override // p065r.InterfaceC0706d
    public final InterfaceC0651l b() {
        return this.f10386b;
    }
}
