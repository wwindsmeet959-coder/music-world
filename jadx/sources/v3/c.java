package v3;

import E2.l;
import java.io.EOFException;
import java.util.ArrayList;
import p067r2.m;
import u3.C0834h;
import u3.C0837k;
import u3.z;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0837k f12129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0837k f12130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0837k f12131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0837k f12132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0837k f12133e;

    static {
        C0837k c0837k = C0837k.f11490g;
        f12129a = p078u1.c.g("/");
        f12130b = p078u1.c.g("\\");
        f12131c = p078u1.c.g("/\\");
        f12132d = p078u1.c.g(".");
        f12133e = p078u1.c.g("..");
    }

    public static final int a(z zVar) {
        if (zVar.f11530d.c() == 0) {
            return -1;
        }
        C0837k c0837k = zVar.f11530d;
        if (c0837k.h(0) != 47) {
            if (c0837k.h(0) != 92) {
                if (c0837k.c() <= 2 || c0837k.h(1) != 58 || c0837k.h(2) != 92) {
                    return -1;
                }
                char cH = (char) c0837k.h(0);
                return (('a' > cH || cH >= '{') && ('A' > cH || cH >= '[')) ? -1 : 3;
            }
            if (c0837k.c() > 2 && c0837k.h(1) == 92) {
                C0837k c0837k2 = f12130b;
                l.e("other", c0837k2);
                int iE = c0837k.e(2, c0837k2.f11491d);
                return iE == -1 ? c0837k.c() : iE;
            }
        }
        return 1;
    }

    public static final z b(z zVar, z zVar2, boolean z3) {
        l.e("<this>", zVar);
        l.e("child", zVar2);
        if (a(zVar2) != -1 || zVar2.h() != null) {
            return zVar2;
        }
        C0837k c0837kC = c(zVar);
        if (c0837kC == null && (c0837kC = c(zVar2)) == null) {
            c0837kC = f(z.f11529e);
        }
        C0834h c0834h = new C0834h();
        c0834h.V(zVar.f11530d);
        if (c0834h.f11489e > 0) {
            c0834h.V(c0837kC);
        }
        c0834h.V(zVar2.f11530d);
        return d(c0834h, z3);
    }

    public static final C0837k c(z zVar) {
        C0837k c0837k = zVar.f11530d;
        C0837k c0837k2 = f12129a;
        if (C0837k.f(c0837k, c0837k2) != -1) {
            return c0837k2;
        }
        C0837k c0837k3 = f12130b;
        if (C0837k.f(zVar.f11530d, c0837k3) != -1) {
            return c0837k3;
        }
        return null;
    }

    public static final z d(C0834h c0834h, boolean z3) throws EOFException {
        C0837k c0837k;
        C0837k c0837k2;
        char cI;
        C0837k c0837k3;
        C0837k c0837kA;
        C0834h c0834h2 = new C0834h();
        C0837k c0837kE = null;
        int i4 = 0;
        while (true) {
            if (!c0834h.k(f12129a)) {
                c0837k = f12130b;
                if (!c0834h.k(c0837k)) {
                    break;
                }
            }
            byte bU = c0834h.u();
            if (c0837kE == null) {
                c0837kE = e(bU);
            }
            i4++;
        }
        boolean z4 = i4 >= 2 && l.a(c0837kE, c0837k);
        C0837k c0837k4 = f12131c;
        if (z4) {
            l.b(c0837kE);
            c0834h2.V(c0837kE);
            c0834h2.V(c0837kE);
        } else if (i4 > 0) {
            l.b(c0837kE);
            c0834h2.V(c0837kE);
        } else {
            long j4 = c0834h.j(c0837k4);
            if (c0837kE == null) {
                c0837kE = j4 == -1 ? f(z.f11529e) : e(c0834h.i(j4));
            }
            if (l.a(c0837kE, c0837k)) {
                c0837k2 = c0837kE;
                if (c0834h.f11489e >= 2 && c0834h.i(1L) == 58 && (('a' <= (cI = (char) c0834h.i(0L)) && cI < '{') || ('A' <= cI && cI < '['))) {
                    if (j4 == 2) {
                        c0834h2.O(c0834h, 3L);
                    } else {
                        c0834h2.O(c0834h, 2L);
                    }
                }
            } else {
                c0837k2 = c0837kE;
            }
            c0837kE = c0837k2;
        }
        boolean z5 = c0834h2.f11489e > 0;
        ArrayList arrayList = new ArrayList();
        while (true) {
            boolean zF = c0834h.f();
            c0837k3 = f12132d;
            if (zF) {
                break;
            }
            long j5 = c0834h.j(c0837k4);
            if (j5 == -1) {
                c0837kA = c0834h.A(c0834h.f11489e);
            } else {
                c0837kA = c0834h.A(j5);
                c0834h.u();
            }
            C0837k c0837k5 = f12133e;
            if (l.a(c0837kA, c0837k5)) {
                if (!z5 || !arrayList.isEmpty()) {
                    if (!z3 || (!z5 && (arrayList.isEmpty() || l.a(p067r2.l.N(arrayList), c0837k5)))) {
                        arrayList.add(c0837kA);
                    } else if ((!z4 || arrayList.size() != 1) && !arrayList.isEmpty()) {
                        arrayList.remove(m.t(arrayList));
                    }
                }
            } else if (!l.a(c0837kA, c0837k3) && !l.a(c0837kA, C0837k.f11490g)) {
                arrayList.add(c0837kA);
            }
        }
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (i5 > 0) {
                c0834h2.V(c0837kE);
            }
            c0834h2.V((C0837k) arrayList.get(i5));
        }
        if (c0834h2.f11489e == 0) {
            c0834h2.V(c0837k3);
        }
        return new z(c0834h2.A(c0834h2.f11489e));
    }

    public static final C0837k e(byte b4) {
        if (b4 == 47) {
            return f12129a;
        }
        if (b4 == 92) {
            return f12130b;
        }
        throw new IllegalArgumentException(B.j.g(b4, "not a directory separator: "));
    }

    public static final C0837k f(String str) {
        if (l.a(str, "/")) {
            return f12129a;
        }
        if (l.a(str, "\\")) {
            return f12130b;
        }
        throw new IllegalArgumentException(B.j.y("not a directory separator: ", str));
    }
}
