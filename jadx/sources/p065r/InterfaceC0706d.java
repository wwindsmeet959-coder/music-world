package p065r;

import p053o.InterfaceC0651l;

/* JADX INFO: renamed from: r.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0706d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0704c f10372a = C0704c.f10365a;

    default float a(float f4, float f5, float f6) {
        f10372a.getClass();
        float f7 = f5 + f4;
        if ((f4 >= 0.0f && f7 <= f6) || (f4 < 0.0f && f7 > f6)) {
            return 0.0f;
        }
        float f8 = f7 - f6;
        return Math.abs(f4) < Math.abs(f8) ? f4 : f8;
    }

    default InterfaceC0651l b() {
        f10372a.getClass();
        return C0704c.f10366b;
    }
}
