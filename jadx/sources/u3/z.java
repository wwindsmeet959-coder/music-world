package u3;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class z implements Comparable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f11529e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0837k f11530d;

    static {
        String str = File.separator;
        E2.l.d("separator", str);
        f11529e = str;
    }

    public z(C0837k c0837k) {
        E2.l.e("bytes", c0837k);
        this.f11530d = c0837k;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        int iA = v3.c.a(this);
        C0837k c0837k = this.f11530d;
        if (iA == -1) {
            iA = 0;
        } else if (iA < c0837k.c() && c0837k.h(iA) == 92) {
            iA++;
        }
        int iC = c0837k.c();
        int i4 = iA;
        while (iA < iC) {
            if (c0837k.h(iA) == 47 || c0837k.h(iA) == 92) {
                arrayList.add(c0837k.m(i4, iA));
                i4 = iA + 1;
            }
            iA++;
        }
        if (i4 < c0837k.c()) {
            arrayList.add(c0837k.m(i4, c0837k.c()));
        }
        return arrayList;
    }

    public final String b() {
        C0837k c0837k = v3.c.f12129a;
        C0837k c0837k2 = v3.c.f12129a;
        C0837k c0837kN = this.f11530d;
        int iJ = C0837k.j(c0837kN, c0837k2);
        if (iJ == -1) {
            iJ = C0837k.j(c0837kN, v3.c.f12130b);
        }
        if (iJ != -1) {
            c0837kN = C0837k.n(c0837kN, iJ + 1, 0, 2);
        } else if (h() != null && c0837kN.c() == 2) {
            c0837kN = C0837k.f11490g;
        }
        return c0837kN.p();
    }

    public final z c() {
        C0837k c0837k = v3.c.f12132d;
        C0837k c0837k2 = this.f11530d;
        if (E2.l.a(c0837k2, c0837k)) {
            return null;
        }
        C0837k c0837k3 = v3.c.f12129a;
        if (E2.l.a(c0837k2, c0837k3)) {
            return null;
        }
        C0837k c0837k4 = v3.c.f12130b;
        if (E2.l.a(c0837k2, c0837k4)) {
            return null;
        }
        C0837k c0837k5 = v3.c.f12133e;
        c0837k2.getClass();
        E2.l.e("suffix", c0837k5);
        int iC = c0837k2.c();
        byte[] bArr = c0837k5.f11491d;
        if (c0837k2.k(iC - bArr.length, c0837k5, bArr.length) && (c0837k2.c() == 2 || c0837k2.k(c0837k2.c() - 3, c0837k3, 1) || c0837k2.k(c0837k2.c() - 3, c0837k4, 1))) {
            return null;
        }
        int iJ = C0837k.j(c0837k2, c0837k3);
        if (iJ == -1) {
            iJ = C0837k.j(c0837k2, c0837k4);
        }
        if (iJ == 2 && h() != null) {
            if (c0837k2.c() == 3) {
                return null;
            }
            return new z(C0837k.n(c0837k2, 0, 3, 1));
        }
        if (iJ == 1) {
            E2.l.e("prefix", c0837k4);
            if (c0837k2.k(0, c0837k4, c0837k4.c())) {
                return null;
            }
        }
        if (iJ != -1 || h() == null) {
            if (iJ == -1) {
                return new z(c0837k);
            }
            return iJ == 0 ? new z(C0837k.n(c0837k2, 0, 1, 1)) : new z(C0837k.n(c0837k2, 0, iJ, 1));
        }
        if (c0837k2.c() == 2) {
            return null;
        }
        return new z(C0837k.n(c0837k2, 0, 2, 1));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        z zVar = (z) obj;
        E2.l.e("other", zVar);
        return this.f11530d.compareTo(zVar.f11530d);
    }

    public final z d(z zVar) {
        E2.l.e("other", zVar);
        int iA = v3.c.a(this);
        C0837k c0837k = this.f11530d;
        z zVar2 = iA == -1 ? null : new z(c0837k.m(0, iA));
        int iA2 = v3.c.a(zVar);
        C0837k c0837k2 = zVar.f11530d;
        if (!E2.l.a(zVar2, iA2 != -1 ? new z(c0837k2.m(0, iA2)) : null)) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + zVar).toString());
        }
        ArrayList arrayListA = a();
        ArrayList arrayListA2 = zVar.a();
        int iMin = Math.min(arrayListA.size(), arrayListA2.size());
        int i4 = 0;
        while (i4 < iMin && E2.l.a(arrayListA.get(i4), arrayListA2.get(i4))) {
            i4++;
        }
        if (i4 == iMin && c0837k.c() == c0837k2.c()) {
            return p078u1.c.h(".", false);
        }
        if (arrayListA2.subList(i4, arrayListA2.size()).indexOf(v3.c.f12133e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + zVar).toString());
        }
        C0834h c0834h = new C0834h();
        C0837k c0837kC = v3.c.c(zVar);
        if (c0837kC == null && (c0837kC = v3.c.c(this)) == null) {
            c0837kC = v3.c.f(f11529e);
        }
        int size = arrayListA2.size();
        for (int i5 = i4; i5 < size; i5++) {
            c0834h.V(v3.c.f12133e);
            c0834h.V(c0837kC);
        }
        int size2 = arrayListA.size();
        while (i4 < size2) {
            c0834h.V((C0837k) arrayListA.get(i4));
            c0834h.V(c0837kC);
            i4++;
        }
        return v3.c.d(c0834h, false);
    }

    public final z e(String str) {
        E2.l.e("child", str);
        C0834h c0834h = new C0834h();
        c0834h.c0(str);
        return v3.c.b(this, v3.c.d(c0834h, false), false);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof z) && E2.l.a(((z) obj).f11530d, this.f11530d);
    }

    public final File f() {
        return new File(this.f11530d.p());
    }

    public final Path g() {
        Path path = Paths.get(this.f11530d.p(), new String[0]);
        E2.l.d("get(...)", path);
        return path;
    }

    public final Character h() {
        C0837k c0837k = v3.c.f12129a;
        C0837k c0837k2 = this.f11530d;
        if (C0837k.f(c0837k2, c0837k) != -1 || c0837k2.c() < 2 || c0837k2.h(1) != 58) {
            return null;
        }
        char cH = (char) c0837k2.h(0);
        if (('a' > cH || cH >= '{') && ('A' > cH || cH >= '[')) {
            return null;
        }
        return Character.valueOf(cH);
    }

    public final int hashCode() {
        return this.f11530d.hashCode();
    }

    public final String toString() {
        return this.f11530d.p();
    }
}
