package E2;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import p031i0.C0625j;
import p053o.B;
import p053o.InterfaceC0657s;

/* JADX INFO: loaded from: classes.dex */
public final class z implements InterfaceC0657s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f883d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public z(int i4) {
        this.f883d = new ArrayList(i4);
    }

    public void a(String str, String str2) {
        l.e("name", str);
        l.e("value", str2);
        ArrayList arrayList = this.f883d;
        arrayList.add(str);
        arrayList.add(N2.o.b1(str2).toString());
    }

    public void b(Object obj) {
        if (obj == null) {
            return;
        }
        boolean z3 = obj instanceof Object[];
        ArrayList arrayList = this.f883d;
        if (z3) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(arrayList, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            arrayList.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        } else {
            if (!(obj instanceof Iterator)) {
                throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
            }
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        }
    }

    public void c(String str, String str2) {
        l.e("name", str);
        l.e("value", str2);
        if (str.length() <= 0) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = str.length();
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = str.charAt(i4);
            if ('!' > cCharAt || cCharAt >= 127) {
                throw new IllegalArgumentException(i3.b.i("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i4), str).toString());
            }
        }
        a(str, str2);
    }

    public void d(float f4, float f5, float f6, float f7, boolean z3) {
        this.f883d.add(new p031i0.r(f4, f5, 0.0f, false, z3, f6, f7));
    }

    public h3.m e() {
        return new h3.m((String[]) this.f883d.toArray(new String[0]));
    }

    public void f() {
        this.f883d.add(C0625j.f8520c);
    }

    public void g(float f4, float f5, float f6, float f7, float f8, float f9) {
        this.f883d.add(new p031i0.k(f4, f5, f6, f7, f8, f9));
    }

    @Override // p053o.InterfaceC0657s
    public p053o.A get(int i4) {
        return (B) this.f883d.get(i4);
    }

    public void h(float f4, float f5, float f6, float f7, float f8, float f9) {
        this.f883d.add(new p031i0.s(f4, f5, f6, f7, f8, f9));
    }

    public void i(float f4) {
        this.f883d.add(new p031i0.l(f4));
    }

    public void j(float f4) {
        this.f883d.add(new p031i0.t(f4));
    }

    public void k(float f4, float f5) {
        this.f883d.add(new p031i0.m(f4, f5));
    }

    public void l(float f4, float f5) {
        this.f883d.add(new p031i0.u(f4, f5));
    }

    public void m(float f4, float f5) {
        this.f883d.add(new p031i0.n(f4, f5));
    }

    public void n(float f4, float f5, float f6, float f7) {
        this.f883d.add(new p031i0.p(f4, f5, f6, f7));
    }

    public void o(float f4, float f5, float f6, float f7) {
        this.f883d.add(new p031i0.x(f4, f5, f6, f7));
    }

    public void p(String str) {
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.f883d;
            if (i4 >= arrayList.size()) {
                return;
            }
            if (str.equalsIgnoreCase((String) arrayList.get(i4))) {
                arrayList.remove(i4);
                arrayList.remove(i4);
                i4 -= 2;
            }
            i4 += 2;
        }
    }

    public void q(float f4) {
        this.f883d.add(new p031i0.A(f4));
    }

    public void r(float f4) {
        this.f883d.add(new p031i0.z(f4));
    }

    public z(int i4, boolean z3) {
        switch (i4) {
            case 2:
                this.f883d = new ArrayList(20);
                break;
            case 3:
                this.f883d = new ArrayList(32);
                break;
            default:
                this.f883d = new ArrayList();
                break;
        }
    }

    public z(float f4, float f5, p053o.r rVar) {
        K2.d dVarH0 = E1.b.h0(0, rVar.b());
        ArrayList arrayList = new ArrayList(p067r2.n.y(dVarH0, 10));
        Iterator it = dVarH0.iterator();
        while (((K2.c) it).f2467f) {
            arrayList.add(new B(f4, f5, rVar.a(((K2.c) it).a())));
        }
        this.f883d = arrayList;
    }
}
