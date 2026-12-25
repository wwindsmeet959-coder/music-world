package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: androidx.lifecycle.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0413g implements r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6243d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f6244e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f6245f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0413g(InterfaceC0411e interfaceC0411e, r rVar) {
        E2.l.e("defaultLifecycleObserver", interfaceC0411e);
        this.f6244e = interfaceC0411e;
        this.f6245f = rVar;
    }

    @Override // androidx.lifecycle.r
    public final void f(InterfaceC0425t interfaceC0425t, EnumC0420n enumC0420n) {
        switch (this.f6243d) {
            case 0:
                int i4 = AbstractC0412f.f6242a[enumC0420n.ordinal()];
                InterfaceC0411e interfaceC0411e = (InterfaceC0411e) this.f6244e;
                switch (i4) {
                    case 1:
                        interfaceC0411e.getClass();
                        break;
                    case 2:
                        interfaceC0411e.i(interfaceC0425t);
                        break;
                    case 3:
                        interfaceC0411e.b(interfaceC0425t);
                        break;
                    case 4:
                        interfaceC0411e.getClass();
                        break;
                    case 5:
                        interfaceC0411e.j(interfaceC0425t);
                        break;
                    case 6:
                        interfaceC0411e.c(interfaceC0425t);
                        break;
                    case 7:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                }
                r rVar = (r) this.f6245f;
                if (rVar != null) {
                    rVar.f(interfaceC0425t, enumC0420n);
                    return;
                }
                return;
            case 1:
                if (enumC0420n == EnumC0420n.ON_START) {
                    ((C0427v) this.f6244e).i(this);
                    ((p088x1.e) this.f6245f).d();
                    return;
                }
                return;
            default:
                HashMap map = ((C0408b) this.f6245f).f6235a;
                List list = (List) map.get(enumC0420n);
                InterfaceC0424s interfaceC0424s = (InterfaceC0424s) this.f6244e;
                C0408b.a(list, interfaceC0425t, enumC0420n, interfaceC0424s);
                C0408b.a((List) map.get(EnumC0420n.ON_ANY), interfaceC0425t, enumC0420n, interfaceC0424s);
                return;
        }
    }

    public C0413g(InterfaceC0424s interfaceC0424s) {
        this.f6244e = interfaceC0424s;
        C0410d c0410d = C0410d.f6239c;
        Class<?> cls = interfaceC0424s.getClass();
        C0408b c0408b = (C0408b) c0410d.f6240a.get(cls);
        this.f6245f = c0408b == null ? c0410d.a(cls, null) : c0408b;
    }

    public C0413g(C0427v c0427v, p088x1.e eVar) {
        this.f6244e = c0427v;
        this.f6245f = eVar;
    }
}
