package p081v0;

import I0.InterfaceC0093j;
import java.lang.reflect.Method;
import p079u2.h;

/* JADX INFO: renamed from: v0.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0891p0 implements h, InterfaceC0093j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ C0891p0 f11989d = new C0891p0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final V0 f11990e = new V0();

    public static final boolean a() {
        Class cls = C0897t.f12011B0;
        try {
            if (C0897t.f12011B0 == null) {
                Class<?> cls2 = Class.forName("android.os.SystemProperties");
                C0897t.f12011B0 = cls2;
                C0897t.f12012C0 = cls2.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
            }
            Method method = C0897t.f12012C0;
            Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
            Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
