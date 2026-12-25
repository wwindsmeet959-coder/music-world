package androidx.datastore.preferences.protobuf;

import C.C0031o;

/* JADX INFO: loaded from: classes.dex */
public final class P implements Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0401u f6028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0 f6029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0395n f6030c;

    public P(j0 j0Var, C0395n c0395n, AbstractC0401u abstractC0401u) {
        this.f6029b = j0Var;
        c0395n.getClass();
        this.f6030c = c0395n;
        this.f6028a = abstractC0401u;
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final void a(Object obj, Object obj2) {
        Z.B(this.f6029b, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final void b(Object obj, G g4) {
        this.f6030c.getClass();
        p046m0.a.k(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final int c(AbstractC0401u abstractC0401u) {
        this.f6029b.getClass();
        return abstractC0401u.unknownFields.hashCode();
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final void d(Object obj) {
        this.f6029b.getClass();
        j0.b(obj);
        this.f6030c.getClass();
        p046m0.a.k(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final boolean e(AbstractC0401u abstractC0401u, Object obj) {
        this.f6029b.getClass();
        return abstractC0401u.unknownFields.equals(((AbstractC0401u) obj).unknownFields);
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final boolean f(Object obj) {
        this.f6030c.getClass();
        p046m0.a.k(obj);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final void g(Object obj, C0031o c0031o, C0394m c0394m) {
        this.f6029b.getClass();
        j0.a(obj);
        this.f6030c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final int h(AbstractC0401u abstractC0401u) {
        this.f6029b.getClass();
        i0 i0Var = abstractC0401u.unknownFields;
        int i4 = i0Var.f6097d;
        if (i4 != -1) {
            return i4;
        }
        int iM = 0;
        for (int i5 = 0; i5 < i0Var.f6094a; i5++) {
            int i6 = i0Var.f6095b[i5] >>> 3;
            iM += C0392k.m(3, (C0388g) i0Var.f6096c[i5]) + C0392k.E(2, i6) + (C0392k.D(1) * 2);
        }
        i0Var.f6097d = iM;
        return iM;
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final AbstractC0401u i() {
        AbstractC0401u abstractC0401u = this.f6028a;
        return abstractC0401u != null ? abstractC0401u.k() : ((AbstractC0399s) abstractC0401u.e(5)).b();
    }
}
