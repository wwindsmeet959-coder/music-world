package T;

import J.C0103d;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f3317a = new Object();

    public static final void a(int i4, int i5) {
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException("index (" + i4 + ") is out of bound of [0, " + i5 + ')');
        }
    }

    public static final int b(int[] iArr, int i4) {
        int length = iArr.length - 1;
        int i5 = 0;
        while (i5 <= length) {
            int i6 = (i5 + length) >>> 1;
            int i7 = iArr[i6];
            if (i4 > i7) {
                i5 = i6 + 1;
            } else {
                if (i4 >= i7) {
                    return i6;
                }
                length = i6 - 1;
            }
        }
        return -(i5 + 1);
    }

    public static i c() {
        return (i) p.f3299a.i();
    }

    public static i d(i iVar) {
        if (iVar instanceof D) {
            D d4 = (D) iVar;
            if (d4.f3247t == C0103d.C()) {
                d4.f3245r = null;
                return iVar;
            }
        }
        if (iVar instanceof E) {
            E e4 = (E) iVar;
            if (e4.f3251h == C0103d.C()) {
                e4.f3250g = null;
                return iVar;
            }
        }
        i iVarH = p.h(iVar, null, false);
        iVarH.j();
        return iVarH;
    }

    public static Object e(D2.a aVar, D2.c cVar) {
        i d4;
        if (cVar == null) {
            return aVar.a();
        }
        i iVar = (i) p.f3299a.i();
        if (iVar instanceof D) {
            D d5 = (D) iVar;
            if (d5.f3247t == C0103d.C()) {
                D2.c cVar2 = d5.f3245r;
                D2.c cVar3 = d5.f3246s;
                try {
                    ((D) iVar).f3245r = p.l(cVar, cVar2, true);
                    ((D) iVar).f3246s = p.b(null, cVar3);
                    return aVar.a();
                } finally {
                    d5.f3245r = cVar2;
                    d5.f3246s = cVar3;
                }
            }
        }
        if (iVar == null || (iVar instanceof C0185d)) {
            d4 = new D(iVar instanceof C0185d ? (C0185d) iVar : null, cVar, null, true, false);
        } else {
            if (cVar == null) {
                return aVar.a();
            }
            d4 = iVar.t(cVar);
        }
        try {
            i iVarJ = d4.j();
            try {
                Object objA = aVar.a();
                i.p(iVarJ);
                d4.c();
                return objA;
            } catch (Throwable th) {
                i.p(iVarJ);
                throw th;
            }
        } catch (Throwable th2) {
            d4.c();
            throw th2;
        }
    }

    public static void f(i iVar, i iVar2, D2.c cVar) {
        if (iVar != iVar2) {
            iVar2.getClass();
            i.p(iVar);
            iVar2.c();
        } else if (iVar instanceof D) {
            ((D) iVar).f3245r = cVar;
        } else if (iVar instanceof E) {
            ((E) iVar).f3250g = cVar;
        } else {
            throw new IllegalStateException(("Non-transparent snapshot was reused: " + iVar).toString());
        }
    }

    public static final void g() {
        throw new UnsupportedOperationException();
    }
}
