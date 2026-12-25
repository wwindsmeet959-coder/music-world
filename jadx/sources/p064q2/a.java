package p064q2;

import B1.c;
import E2.l;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p083v2.a f10119a = p083v2.a.f12117d;

    public static void a(Throwable th, Throwable th2) {
        l.e("<this>", th);
        l.e("exception", th2);
        if (th != th2) {
            Integer num = p097z2.a.f12744a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = p093y2.a.f12703a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static final k b(Throwable th) {
        l.e("exception", th);
        return new k(th);
    }

    public static f c(g gVar, D2.a aVar) {
        int iOrdinal = gVar.ordinal();
        if (iOrdinal == 0) {
            return new n(aVar);
        }
        v vVar = v.f10147a;
        if (iOrdinal == 1) {
            m mVar = new m();
            mVar.f10133d = aVar;
            mVar.f10134e = vVar;
            return mVar;
        }
        if (iOrdinal != 2) {
            throw new c();
        }
        z zVar = new z();
        zVar.f10151d = aVar;
        zVar.f10152e = vVar;
        return zVar;
    }

    public static n d(D2.a aVar) {
        l.e("initializer", aVar);
        return new n(aVar);
    }

    public static final void e(Object obj) {
        if (obj instanceof k) {
            throw ((k) obj).f10130d;
        }
    }

    public static final i f(Object obj, Object obj2) {
        return new i(obj, obj2);
    }

    public static final double g(long j4) {
        return ((j4 >>> 11) * ((double) 2048)) + (j4 & 2047);
    }
}
