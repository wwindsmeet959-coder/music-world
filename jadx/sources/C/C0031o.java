package C;

import androidx.datastore.preferences.protobuf.AbstractC0391j;
import androidx.datastore.preferences.protobuf.AbstractC0401u;
import androidx.datastore.preferences.protobuf.AbstractC0403w;
import androidx.datastore.preferences.protobuf.C0388g;
import androidx.datastore.preferences.protobuf.C0394m;
import androidx.datastore.preferences.protobuf.C0404x;
import androidx.datastore.preferences.protobuf.C0405y;
import androidx.datastore.preferences.protobuf.z0;
import androidx.media3.common.util.Log;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: renamed from: C.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0031o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f517e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [F0.f.g(int, int, java.lang.String):void] */
    public /* synthetic */ C0031o() {
        this.f513a = 1;
    }

    public void A(int i4) throws C0404x {
        if ((this.f514b & 7) != i4) {
            throw C0405y.b();
        }
    }

    public boolean B() {
        int i4;
        AbstractC0391j abstractC0391j = (AbstractC0391j) this.f517e;
        if (abstractC0391j.c() || (i4 = this.f514b) == this.f515c) {
            return false;
        }
        return abstractC0391j.x(i4);
    }

    public C0032p a(int i4) {
        return new C0032p(p000a.a.o0((D0.G) this.f517e, i4), i4, 1L);
    }

    public int b() {
        return this.f516d - this.f515c;
    }

    public int c() {
        int i4 = this.f516d;
        if (i4 != 0) {
            this.f514b = i4;
            this.f516d = 0;
        } else {
            this.f514b = ((AbstractC0391j) this.f517e).u();
        }
        int i5 = this.f514b;
        return (i5 == 0 || i5 == this.f515c) ? Log.LOG_LEVEL_OFF : i5 >>> 3;
    }

    public int d(int i4) {
        return ((K.D) this.f517e).f2334r[this.f515c + i4];
    }

    public Object e(int i4) {
        return ((K.D) this.f517e).f2336t[this.f516d + i4];
    }

    public void f(Object obj, androidx.datastore.preferences.protobuf.Y y3, C0394m c0394m) {
        int i4 = this.f515c;
        this.f515c = ((this.f514b >>> 3) << 3) | 4;
        try {
            y3.g(obj, this, c0394m);
            if (this.f514b != this.f515c) {
                throw new C0405y("Failed to parse the message.");
            }
            this.f515c = i4;
        } catch (Throwable th) {
            this.f515c = i4;
            throw th;
        }
    }

    public void g(Object obj, androidx.datastore.preferences.protobuf.Y y3, C0394m c0394m) throws C0405y {
        AbstractC0391j abstractC0391j = (AbstractC0391j) this.f517e;
        int iV = abstractC0391j.v();
        if (abstractC0391j.f6099a >= 100) {
            throw new C0405y("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iE = abstractC0391j.e(iV);
        abstractC0391j.f6099a++;
        y3.g(obj, this, c0394m);
        abstractC0391j.a(0);
        abstractC0391j.f6099a--;
        abstractC0391j.d(iE);
    }

    public void h(List list) throws C0405y {
        int iU;
        int i4 = this.f514b & 7;
        AbstractC0391j abstractC0391j = (AbstractC0391j) this.f517e;
        if (i4 == 0) {
            do {
                list.add(Boolean.valueOf(abstractC0391j.f()));
                if (abstractC0391j.c()) {
                    return;
                } else {
                    iU = abstractC0391j.u();
                }
            } while (iU == this.f514b);
            this.f516d = iU;
            return;
        }
        if (i4 != 2) {
            throw C0405y.b();
        }
        int iB = abstractC0391j.b() + abstractC0391j.v();
        do {
            list.add(Boolean.valueOf(abstractC0391j.f()));
        } while (abstractC0391j.b() < iB);
        z(iB);
    }

    public C0388g i() throws C0404x {
        A(2);
        return ((AbstractC0391j) this.f517e).g();
    }

    public void j(List list) throws C0404x {
        int iU;
        if ((this.f514b & 7) != 2) {
            throw C0405y.b();
        }
        do {
            list.add(i());
            AbstractC0391j abstractC0391j = (AbstractC0391j) this.f517e;
            if (abstractC0391j.c()) {
                return;
            } else {
                iU = abstractC0391j.u();
            }
        } while (iU == this.f514b);
        this.f516d = iU;
    }

    public void k(List list) throws C0405y {
        int iU;
        int i4 = this.f514b & 7;
        AbstractC0391j abstractC0391j = (AbstractC0391j) this.f517e;
        if (i4 == 1) {
            do {
                list.add(Double.valueOf(abstractC0391j.h()));
                if (abstractC0391j.c()) {
                    return;
                } else {
                    iU = abstractC0391j.u();
                }
            } while (iU == this.f514b);
            this.f516d = iU;
            return;
        }
        if (i4 != 2) {
            throw C0405y.b();
        }
        int iV = abstractC0391j.v();
        if ((iV & 7) != 0) {
            throw new C0405y("Failed to parse the message.");
        }
        int iB = abstractC0391j.b() + iV;
        do {
            list.add(Double.valueOf(abstractC0391j.h()));
        } while (abstractC0391j.b() < iB);
    }

    public void l(List list) throws C0405y {
        int iU;
        int i4 = this.f514b & 7;
        AbstractC0391j abstractC0391j = (AbstractC0391j) this.f517e;
        if (i4 == 0) {
            do {
                list.add(Integer.valueOf(abstractC0391j.i()));
                if (abstractC0391j.c()) {
                    return;
                } else {
                    iU = abstractC0391j.u();
                }
            } while (iU == this.f514b);
            this.f516d = iU;
            return;
        }
        if (i4 != 2) {
            throw C0405y.b();
        }
        int iB = abstractC0391j.b() + abstractC0391j.v();
        do {
            list.add(Integer.valueOf(abstractC0391j.i()));
        } while (abstractC0391j.b() < iB);
        z(iB);
    }

    public Object m(z0 z0Var, Class cls, C0394m c0394m) throws C0405y {
        int iOrdinal = z0Var.ordinal();
        AbstractC0391j abstractC0391j = (AbstractC0391j) this.f517e;
        switch (iOrdinal) {
            case 0:
                A(1);
                return Double.valueOf(abstractC0391j.h());
            case 1:
                A(5);
                return Float.valueOf(abstractC0391j.l());
            case 2:
                A(0);
                return Long.valueOf(abstractC0391j.n());
            case 3:
                A(0);
                return Long.valueOf(abstractC0391j.w());
            case 4:
                A(0);
                return Integer.valueOf(abstractC0391j.m());
            case 5:
                A(1);
                return Long.valueOf(abstractC0391j.k());
            case 6:
                A(5);
                return Integer.valueOf(abstractC0391j.j());
            case 7:
                A(0);
                return Boolean.valueOf(abstractC0391j.f());
            case 8:
                A(2);
                return abstractC0391j.t();
            case 9:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                A(2);
                androidx.datastore.preferences.protobuf.Y yA = androidx.datastore.preferences.protobuf.V.f6033c.a(cls);
                AbstractC0401u abstractC0401uI = yA.i();
                g(abstractC0401uI, yA, c0394m);
                yA.d(abstractC0401uI);
                return abstractC0401uI;
            case 11:
                return i();
            case 12:
                A(0);
                return Integer.valueOf(abstractC0391j.v());
            case 13:
                A(0);
                return Integer.valueOf(abstractC0391j.i());
            case 14:
                A(5);
                return Integer.valueOf(abstractC0391j.o());
            case 15:
                A(1);
                return Long.valueOf(abstractC0391j.p());
            case 16:
                A(0);
                return Integer.valueOf(abstractC0391j.q());
            case 17:
                A(0);
                return Long.valueOf(abstractC0391j.r());
        }
    }

    public void n(List list) throws C0405y {
        int iU;
        int i4 = this.f514b & 7;
        AbstractC0391j abstractC0391j = (AbstractC0391j) this.f517e;
        if (i4 == 2) {
            int iV = abstractC0391j.v();
            if ((iV & 3) != 0) {
                throw new C0405y("Failed to parse the message.");
            }
            int iB = abstractC0391j.b() + iV;
            do {
                list.add(Integer.valueOf(abstractC0391j.j()));
            } while (abstractC0391j.b() < iB);
            return;
        }
        if (i4 != 5) {
            throw C0405y.b();
        }
        do {
            list.add(Integer.valueOf(abstractC0391j.j()));
            if (abstractC0391j.c()) {
                return;
            } else {
                iU = abstractC0391j.u();
            }
        } while (iU == this.f514b);
        this.f516d = iU;
    }

    public void o(List list) throws C0405y {
        int iU;
        int i4 = this.f514b & 7;
        AbstractC0391j abstractC0391j = (AbstractC0391j) this.f517e;
        if (i4 == 1) {
            do {
                list.add(Long.valueOf(abstractC0391j.k()));
                if (abstractC0391j.c()) {
                    return;
                } else {
                    iU = abstractC0391j.u();
                }
            } while (iU == this.f514b);
            this.f516d = iU;
            return;
        }
        if (i4 != 2) {
            throw C0405y.b();
        }
        int iV = abstractC0391j.v();
        if ((iV & 7) != 0) {
            throw new C0405y("Failed to parse the message.");
        }
        int iB = abstractC0391j.b() + iV;
        do {
            list.add(Long.valueOf(abstractC0391j.k()));
        } while (abstractC0391j.b() < iB);
    }

    public void p(List list) throws C0405y {
        int iU;
        int i4 = this.f514b & 7;
        AbstractC0391j abstractC0391j = (AbstractC0391j) this.f517e;
        if (i4 == 2) {
            int iV = abstractC0391j.v();
            if ((iV & 3) != 0) {
                throw new C0405y("Failed to parse the message.");
            }
            int iB = abstractC0391j.b() + iV;
            do {
                list.add(Float.valueOf(abstractC0391j.l()));
            } while (abstractC0391j.b() < iB);
            return;
        }
        if (i4 != 5) {
            throw C0405y.b();
        }
        do {
            list.add(Float.valueOf(abstractC0391j.l()));
            if (abstractC0391j.c()) {
                return;
            } else {
                iU = abstractC0391j.u();
            }
        } while (iU == this.f514b);
        this.f516d = iU;
    }

    public void q(List list) throws C0405y {
        int iU;
        int i4 = this.f514b & 7;
        AbstractC0391j abstractC0391j = (AbstractC0391j) this.f517e;
        if (i4 == 0) {
            do {
                list.add(Integer.valueOf(abstractC0391j.m()));
                if (abstractC0391j.c()) {
                    return;
                } else {
                    iU = abstractC0391j.u();
                }
            } while (iU == this.f514b);
            this.f516d = iU;
            return;
        }
        if (i4 != 2) {
            throw C0405y.b();
        }
        int iB = abstractC0391j.b() + abstractC0391j.v();
        do {
            list.add(Integer.valueOf(abstractC0391j.m()));
        } while (abstractC0391j.b() < iB);
        z(iB);
    }

    public void r(List list) throws C0405y {
        int iU;
        int i4 = this.f514b & 7;
        AbstractC0391j abstractC0391j = (AbstractC0391j) this.f517e;
        if (i4 == 0) {
            do {
                list.add(Long.valueOf(abstractC0391j.n()));
                if (abstractC0391j.c()) {
                    return;
                } else {
                    iU = abstractC0391j.u();
                }
            } while (iU == this.f514b);
            this.f516d = iU;
            return;
        }
        if (i4 != 2) {
            throw C0405y.b();
        }
        int iB = abstractC0391j.b() + abstractC0391j.v();
        do {
            list.add(Long.valueOf(abstractC0391j.n()));
        } while (abstractC0391j.b() < iB);
        z(iB);
    }

    public void s(List list) throws C0405y {
        int iU;
        int i4 = this.f514b & 7;
        AbstractC0391j abstractC0391j = (AbstractC0391j) this.f517e;
        if (i4 == 2) {
            int iV = abstractC0391j.v();
            if ((iV & 3) != 0) {
                throw new C0405y("Failed to parse the message.");
            }
            int iB = abstractC0391j.b() + iV;
            do {
                list.add(Integer.valueOf(abstractC0391j.o()));
            } while (abstractC0391j.b() < iB);
            return;
        }
        if (i4 != 5) {
            throw C0405y.b();
        }
        do {
            list.add(Integer.valueOf(abstractC0391j.o()));
            if (abstractC0391j.c()) {
                return;
            } else {
                iU = abstractC0391j.u();
            }
        } while (iU == this.f514b);
        this.f516d = iU;
    }

    public void t(List list) throws C0405y {
        int iU;
        int i4 = this.f514b & 7;
        AbstractC0391j abstractC0391j = (AbstractC0391j) this.f517e;
        if (i4 == 1) {
            do {
                list.add(Long.valueOf(abstractC0391j.p()));
                if (abstractC0391j.c()) {
                    return;
                } else {
                    iU = abstractC0391j.u();
                }
            } while (iU == this.f514b);
            this.f516d = iU;
            return;
        }
        if (i4 != 2) {
            throw C0405y.b();
        }
        int iV = abstractC0391j.v();
        if ((iV & 7) != 0) {
            throw new C0405y("Failed to parse the message.");
        }
        int iB = abstractC0391j.b() + iV;
        do {
            list.add(Long.valueOf(abstractC0391j.p()));
        } while (abstractC0391j.b() < iB);
    }

    public String toString() {
        switch (this.f513a) {
            case 0:
                StringBuilder sb = new StringBuilder("SelectionInfo(id=1, range=(");
                int i4 = this.f514b;
                sb.append(i4);
                sb.append('-');
                D0.G g4 = (D0.G) this.f517e;
                sb.append(p000a.a.o0(g4, i4));
                sb.append(',');
                int i5 = this.f515c;
                sb.append(i5);
                sb.append('-');
                sb.append(p000a.a.o0(g4, i5));
                sb.append("), prevOffset=");
                return B.j.l(sb, this.f516d, ')');
            case 1:
                return "";
            default:
                return super.toString();
        }
    }

    public void u(List list) throws C0405y {
        int iU;
        int i4 = this.f514b & 7;
        AbstractC0391j abstractC0391j = (AbstractC0391j) this.f517e;
        if (i4 == 0) {
            do {
                list.add(Integer.valueOf(abstractC0391j.q()));
                if (abstractC0391j.c()) {
                    return;
                } else {
                    iU = abstractC0391j.u();
                }
            } while (iU == this.f514b);
            this.f516d = iU;
            return;
        }
        if (i4 != 2) {
            throw C0405y.b();
        }
        int iB = abstractC0391j.b() + abstractC0391j.v();
        do {
            list.add(Integer.valueOf(abstractC0391j.q()));
        } while (abstractC0391j.b() < iB);
        z(iB);
    }

    public void v(List list) throws C0405y {
        int iU;
        int i4 = this.f514b & 7;
        AbstractC0391j abstractC0391j = (AbstractC0391j) this.f517e;
        if (i4 == 0) {
            do {
                list.add(Long.valueOf(abstractC0391j.r()));
                if (abstractC0391j.c()) {
                    return;
                } else {
                    iU = abstractC0391j.u();
                }
            } while (iU == this.f514b);
            this.f516d = iU;
            return;
        }
        if (i4 != 2) {
            throw C0405y.b();
        }
        int iB = abstractC0391j.b() + abstractC0391j.v();
        do {
            list.add(Long.valueOf(abstractC0391j.r()));
        } while (abstractC0391j.b() < iB);
        z(iB);
    }

    public void w(List list, boolean z3) throws C0404x {
        String strS;
        int iU;
        int iU2;
        if ((this.f514b & 7) != 2) {
            throw C0405y.b();
        }
        boolean z4 = list instanceof androidx.datastore.preferences.protobuf.B;
        AbstractC0391j abstractC0391j = (AbstractC0391j) this.f517e;
        if (z4 && !z3) {
            androidx.datastore.preferences.protobuf.B b4 = (androidx.datastore.preferences.protobuf.B) list;
            do {
                b4.c(i());
                if (abstractC0391j.c()) {
                    return;
                } else {
                    iU2 = abstractC0391j.u();
                }
            } while (iU2 == this.f514b);
            this.f516d = iU2;
            return;
        }
        do {
            if (z3) {
                A(2);
                strS = abstractC0391j.t();
            } else {
                A(2);
                strS = abstractC0391j.s();
            }
            list.add(strS);
            if (abstractC0391j.c()) {
                return;
            } else {
                iU = abstractC0391j.u();
            }
        } while (iU == this.f514b);
        this.f516d = iU;
    }

    public void x(List list) throws C0405y {
        int iU;
        int i4 = this.f514b & 7;
        AbstractC0391j abstractC0391j = (AbstractC0391j) this.f517e;
        if (i4 == 0) {
            do {
                list.add(Integer.valueOf(abstractC0391j.v()));
                if (abstractC0391j.c()) {
                    return;
                } else {
                    iU = abstractC0391j.u();
                }
            } while (iU == this.f514b);
            this.f516d = iU;
            return;
        }
        if (i4 != 2) {
            throw C0405y.b();
        }
        int iB = abstractC0391j.b() + abstractC0391j.v();
        do {
            list.add(Integer.valueOf(abstractC0391j.v()));
        } while (abstractC0391j.b() < iB);
        z(iB);
    }

    public void y(List list) throws C0405y {
        int iU;
        int i4 = this.f514b & 7;
        AbstractC0391j abstractC0391j = (AbstractC0391j) this.f517e;
        if (i4 == 0) {
            do {
                list.add(Long.valueOf(abstractC0391j.w()));
                if (abstractC0391j.c()) {
                    return;
                } else {
                    iU = abstractC0391j.u();
                }
            } while (iU == this.f514b);
            this.f516d = iU;
            return;
        }
        if (i4 != 2) {
            throw C0405y.b();
        }
        int iB = abstractC0391j.b() + abstractC0391j.v();
        do {
            list.add(Long.valueOf(abstractC0391j.w()));
        } while (abstractC0391j.b() < iB);
        z(iB);
    }

    public void z(int i4) throws C0405y {
        if (((AbstractC0391j) this.f517e).b() != i4) {
            throw C0405y.e();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C0031o(AbstractC0391j abstractC0391j) {
        this.f513a = 3;
        this.f516d = 0;
        Charset charset = AbstractC0403w.f6139a;
        this.f517e = abstractC0391j;
        abstractC0391j.f6100b = this;
    }

    public C0031o(K.D d4) {
        this.f513a = 2;
        this.f517e = d4;
    }

    public C0031o(int i4, int i5, int i6, D0.G g4) {
        this.f513a = 0;
        this.f514b = i4;
        this.f515c = i5;
        this.f516d = i6;
        this.f517e = g4;
    }
}
