package p053o;

import D2.c;
import E1.b;
import E2.l;
import k3.d;
import p028h1.C0603m;
import p049n.A;
import p049n.AbstractC0636b;
import p049n.y;
import p049n.z;

/* JADX INFO: renamed from: o.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0660v implements InterfaceC0648i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0603m f9418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n0 f9419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f9420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f9421d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f9422e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f9423f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f9424g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f9425h;

    public C0660v(C0661w c0661w, n0 n0Var, Object obj, r rVar) {
        C0603m c0603m = new C0603m(c0661w.f9426a);
        this.f9418a = c0603m;
        this.f9419b = n0Var;
        this.f9420c = obj;
        r rVar2 = (r) n0Var.f9383a.invoke(obj);
        this.f9421d = rVar2;
        this.f9422e = AbstractC0644e.f(rVar);
        if (((r) c0603m.f8136g) == null) {
            c0603m.f8136g = rVar2.c();
        }
        r rVar3 = (r) c0603m.f8136g;
        String str = "targetVector";
        if (rVar3 == null) {
            l.i("targetVector");
            throw null;
        }
        int iB = rVar3.b();
        int i4 = 0;
        while (i4 < iB) {
            r rVar4 = (r) c0603m.f8136g;
            if (rVar4 == null) {
                l.i(str);
                throw null;
            }
            float fA = rVar2.a(i4);
            float fA2 = rVar.a(i4);
            z zVar = (z) ((d) c0603m.f8133d).f8683e;
            double dB = zVar.b(fA2);
            double d4 = A.f9020a;
            float f4 = zVar.f9111a * zVar.f9112b;
            rVar4.e((Math.signum(fA2) * ((float) (Math.exp((d4 / (d4 - 1.0d)) * dB) * ((double) f4)))) + fA, i4);
            i4++;
            rVar2 = rVar2;
            str = str;
        }
        String str2 = str;
        r rVar5 = (r) c0603m.f8136g;
        if (rVar5 == null) {
            l.i(str2);
            throw null;
        }
        this.f9424g = n0Var.f9384b.invoke(rVar5);
        C0603m c0603m2 = this.f9418a;
        r rVar6 = this.f9421d;
        if (((r) c0603m2.f8135f) == null) {
            c0603m2.f8135f = rVar6.c();
        }
        r rVar7 = (r) c0603m2.f8135f;
        if (rVar7 == null) {
            l.i("velocityVector");
            throw null;
        }
        int iB2 = rVar7.b();
        long jMax = 0;
        for (int i5 = 0; i5 < iB2; i5++) {
            rVar6.getClass();
            jMax = Math.max(jMax, ((long) (Math.exp(((z) ((d) c0603m2.f8133d).f8683e).b(rVar.a(i5)) / (((double) A.f9020a) - 1.0d)) * 1000.0d)) * 1000000);
        }
        this.f9425h = jMax;
        r rVarF = AbstractC0644e.f(this.f9418a.i(jMax, this.f9421d, rVar));
        this.f9423f = rVarF;
        int iB3 = rVarF.b();
        for (int i6 = 0; i6 < iB3; i6++) {
            r rVar8 = this.f9423f;
            float fA3 = rVar8.a(i6);
            this.f9418a.getClass();
            this.f9418a.getClass();
            rVar8.e(b.B(fA3, -0.0f, 0.0f), i6);
        }
    }

    @Override // p053o.InterfaceC0648i
    public final boolean a() {
        return false;
    }

    @Override // p053o.InterfaceC0648i
    public final Object b(long j4) {
        if (g(j4)) {
            return this.f9424g;
        }
        c cVar = this.f9419b.f9384b;
        C0603m c0603m = this.f9418a;
        r rVar = (r) c0603m.f8134e;
        r rVar2 = this.f9421d;
        if (rVar == null) {
            c0603m.f8134e = rVar2.c();
        }
        r rVar3 = (r) c0603m.f8134e;
        String str = "valueVector";
        if (rVar3 == null) {
            l.i("valueVector");
            throw null;
        }
        int iB = rVar3.b();
        int i4 = 0;
        while (i4 < iB) {
            r rVar4 = (r) c0603m.f8134e;
            if (rVar4 == null) {
                l.i(str);
                throw null;
            }
            float fA = rVar2.a(i4);
            long j5 = j4 / 1000000;
            y yVarA = ((z) ((d) c0603m.f8133d).f8683e).a(this.f9422e.a(i4));
            String str2 = str;
            long j6 = yVarA.f9110c;
            rVar4.e((Math.signum(yVarA.f9108a) * yVarA.f9109b * AbstractC0636b.a(j6 > 0 ? j5 / j6 : 1.0f).f9029a) + fA, i4);
            i4++;
            str = str2;
        }
        String str3 = str;
        r rVar5 = (r) c0603m.f8134e;
        if (rVar5 != null) {
            return cVar.invoke(rVar5);
        }
        l.i(str3);
        throw null;
    }

    @Override // p053o.InterfaceC0648i
    public final long c() {
        return this.f9425h;
    }

    @Override // p053o.InterfaceC0648i
    public final n0 d() {
        return this.f9419b;
    }

    @Override // p053o.InterfaceC0648i
    public final Object e() {
        return this.f9424g;
    }

    @Override // p053o.InterfaceC0648i
    public final r f(long j4) {
        if (g(j4)) {
            return this.f9423f;
        }
        return this.f9418a.i(j4, this.f9421d, this.f9422e);
    }
}
