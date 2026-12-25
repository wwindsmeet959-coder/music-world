package K;

import J.C0103d;
import J.C0127p;
import J.O;
import java.util.ArrayList;

/* JADX INFO: renamed from: K.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0154b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0127p f2341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0153a f2342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2343c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2346f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2347g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2352l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final O f2344d = new O();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2345e = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final E2.z f2348h = new E2.z(1, false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2349i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2350j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2351k = -1;

    public C0154b(C0127p c0127p, C0153a c0153a) {
        this.f2341a = c0127p;
        this.f2342b = c0153a;
    }

    public final void a() {
        c();
        E2.z zVar = this.f2348h;
        if (zVar.f883d.isEmpty()) {
            this.f2347g++;
        } else {
            ArrayList arrayList = zVar.f883d;
            arrayList.remove(arrayList.size() - 1);
        }
    }

    public final void b() {
        C0154b c0154b = this;
        int i4 = c0154b.f2347g;
        int i5 = 0;
        if (i4 > 0) {
            C0153a c0153a = c0154b.f2342b;
            c0153a.getClass();
            A a3 = A.f2328c;
            D d4 = c0153a.f2340p;
            d4.j0(a3);
            p3.d.P(d4, 0, i4);
            int i6 = d4.f2338v;
            int i7 = a3.f2330a;
            int iC0 = D.c0(d4, i7);
            int i8 = a3.f2331b;
            if (i6 != iC0 || d4.f2339w != D.c0(d4, i8)) {
                StringBuilder sb = new StringBuilder();
                int i9 = 0;
                while (i9 < i7) {
                    int i10 = i7;
                    if (((1 << i9) & d4.f2338v) != 0) {
                        if (i5 > 0) {
                            sb.append(", ");
                        }
                        sb.append(a3.b(i9));
                        i5++;
                    }
                    i9++;
                    i7 = i10;
                }
                String string = sb.toString();
                StringBuilder sbO = B.j.o(string, "StringBuilder().apply(builderAction).toString()");
                int i11 = 0;
                int i12 = 0;
                while (i12 < i8) {
                    int i13 = i8;
                    if (((1 << i12) & d4.f2339w) != 0) {
                        if (i5 > 0) {
                            sbO.append(", ");
                        }
                        sbO.append(a3.c(i12));
                        i11++;
                    }
                    i12++;
                    i8 = i13;
                }
                String string2 = sbO.toString();
                E2.l.d("StringBuilder().apply(builderAction).toString()", string2);
                StringBuilder sb2 = new StringBuilder("Error while pushing ");
                sb2.append(a3);
                sb2.append(". Not all arguments were provided. Missing ");
                B.j.x(sb2, i5, " int arguments (", string, ") and ");
                B.j.z(sb2, i11, " object arguments (", string2, ").");
                throw null;
            }
            c0154b.f2347g = 0;
        } else {
            c0154b = this;
        }
        E2.z zVar = c0154b.f2348h;
        if (zVar.f883d.isEmpty()) {
            return;
        }
        C0153a c0153a2 = c0154b.f2342b;
        ArrayList arrayList = zVar.f883d;
        int size = arrayList.size();
        Object[] objArr = new Object[size];
        for (int i14 = 0; i14 < size; i14++) {
            objArr[i14] = arrayList.get(i14);
        }
        c0153a2.getClass();
        if (size != 0) {
            g gVar = g.f2358c;
            D d5 = c0153a2.f2340p;
            d5.j0(gVar);
            p3.d.Q(d5, 0, objArr);
            int i15 = d5.f2338v;
            int i16 = gVar.f2330a;
            int iC1 = D.c0(d5, i16);
            int i17 = gVar.f2331b;
            if (i15 != iC1 || d5.f2339w != D.c0(d5, i17)) {
                StringBuilder sb3 = new StringBuilder();
                int i18 = 0;
                for (int i19 = 0; i19 < i16; i19++) {
                    if (((1 << i19) & d5.f2338v) != 0) {
                        if (i18 > 0) {
                            sb3.append(", ");
                        }
                        sb3.append(gVar.b(i19));
                        i18++;
                    }
                }
                String string3 = sb3.toString();
                StringBuilder sbO2 = B.j.o(string3, "StringBuilder().apply(builderAction).toString()");
                int i20 = 0;
                int i21 = 0;
                while (i20 < i17) {
                    int i22 = i17;
                    if (((1 << i20) & d5.f2339w) != 0) {
                        if (i18 > 0) {
                            sbO2.append(", ");
                        }
                        sbO2.append(gVar.c(i20));
                        i21++;
                    }
                    i20++;
                    i17 = i22;
                }
                String string4 = sbO2.toString();
                E2.l.d("StringBuilder().apply(builderAction).toString()", string4);
                StringBuilder sb4 = new StringBuilder("Error while pushing ");
                sb4.append(gVar);
                sb4.append(". Not all arguments were provided. Missing ");
                B.j.x(sb4, i18, " int arguments (", string3, ") and ");
                B.j.z(sb4, i21, " object arguments (", string4, ").");
                throw null;
            }
        }
        arrayList.clear();
    }

    public final void c() {
        int i4 = this.f2352l;
        if (i4 > 0) {
            int i5 = this.f2349i;
            if (i5 >= 0) {
                b();
                C0153a c0153a = this.f2342b;
                c0153a.getClass();
                t tVar = t.f2375c;
                D d4 = c0153a.f2340p;
                d4.j0(tVar);
                p3.d.P(d4, 0, i5);
                p3.d.P(d4, 1, i4);
                int i6 = d4.f2338v;
                int i7 = tVar.f2330a;
                int iC0 = D.c0(d4, i7);
                int i8 = tVar.f2331b;
                if (i6 != iC0 || d4.f2339w != D.c0(d4, i8)) {
                    StringBuilder sb = new StringBuilder();
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < i7) {
                        int i11 = i7;
                        if (((1 << i9) & d4.f2338v) != 0) {
                            if (i10 > 0) {
                                sb.append(", ");
                            }
                            sb.append(tVar.b(i9));
                            i10++;
                        }
                        i9++;
                        i7 = i11;
                    }
                    String string = sb.toString();
                    StringBuilder sbO = B.j.o(string, "StringBuilder().apply(builderAction).toString()");
                    int i12 = 0;
                    int i13 = 0;
                    while (i13 < i8) {
                        int i14 = i8;
                        if (((1 << i13) & d4.f2339w) != 0) {
                            if (i10 > 0) {
                                sbO.append(", ");
                            }
                            sbO.append(tVar.c(i13));
                            i12++;
                        }
                        i13++;
                        i8 = i14;
                    }
                    String string2 = sbO.toString();
                    E2.l.d("StringBuilder().apply(builderAction).toString()", string2);
                    StringBuilder sb2 = new StringBuilder("Error while pushing ");
                    sb2.append(tVar);
                    sb2.append(". Not all arguments were provided. Missing ");
                    B.j.x(sb2, i10, " int arguments (", string, ") and ");
                    B.j.z(sb2, i12, " object arguments (", string2, ").");
                    throw null;
                }
                this.f2349i = -1;
            } else {
                int i15 = this.f2351k;
                int i16 = this.f2350j;
                b();
                C0153a c0153a2 = this.f2342b;
                c0153a2.getClass();
                q qVar = q.f2372c;
                D d5 = c0153a2.f2340p;
                d5.j0(qVar);
                p3.d.P(d5, 1, i15);
                p3.d.P(d5, 0, i16);
                p3.d.P(d5, 2, i4);
                int i17 = d5.f2338v;
                int i18 = qVar.f2330a;
                int iC1 = D.c0(d5, i18);
                int i19 = qVar.f2331b;
                if (i17 != iC1 || d5.f2339w != D.c0(d5, i19)) {
                    int i20 = 0;
                    StringBuilder sb3 = new StringBuilder();
                    for (int i21 = 0; i21 < i18; i21++) {
                        if (((1 << i21) & d5.f2338v) != 0) {
                            if (i20 > 0) {
                                sb3.append(", ");
                            }
                            sb3.append(qVar.b(i21));
                            i20++;
                        }
                    }
                    String string3 = sb3.toString();
                    StringBuilder sbO2 = B.j.o(string3, "StringBuilder().apply(builderAction).toString()");
                    int i22 = 0;
                    int i23 = 0;
                    while (i22 < i19) {
                        int i24 = i19;
                        if (((1 << i22) & d5.f2339w) != 0) {
                            if (i20 > 0) {
                                sbO2.append(", ");
                            }
                            sbO2.append(qVar.c(i22));
                            i23++;
                        }
                        i22++;
                        i19 = i24;
                    }
                    String string4 = sbO2.toString();
                    E2.l.d("StringBuilder().apply(builderAction).toString()", string4);
                    StringBuilder sb4 = new StringBuilder("Error while pushing ");
                    sb4.append(qVar);
                    sb4.append(". Not all arguments were provided. Missing ");
                    B.j.x(sb4, i20, " int arguments (", string3, ") and ");
                    B.j.z(sb4, i23, " object arguments (", string4, ").");
                    throw null;
                }
                this.f2350j = -1;
                this.f2351k = -1;
            }
            this.f2352l = 0;
        }
    }

    public final void d(boolean z3) {
        C0127p c0127p = this.f2341a;
        int i4 = z3 ? c0127p.f2049F.f1855i : c0127p.f2049F.f1853g;
        int i5 = i4 - this.f2346f;
        if (!(i5 >= 0)) {
            C0103d.y("Tried to seek backward");
            throw null;
        }
        if (i5 > 0) {
            C0153a c0153a = this.f2342b;
            c0153a.getClass();
            C0156d c0156d = C0156d.f2355c;
            D d4 = c0153a.f2340p;
            d4.j0(c0156d);
            p3.d.P(d4, 0, i5);
            int i6 = d4.f2338v;
            int i7 = c0156d.f2330a;
            int iC0 = D.c0(d4, i7);
            int i8 = c0156d.f2331b;
            if (i6 == iC0 && d4.f2339w == D.c0(d4, i8)) {
                this.f2346f = i4;
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i9 = 0;
            for (int i10 = 0; i10 < i7; i10++) {
                if (((1 << i10) & d4.f2338v) != 0) {
                    if (i9 > 0) {
                        sb.append(", ");
                    }
                    sb.append(c0156d.b(i10));
                    i9++;
                }
            }
            String string = sb.toString();
            StringBuilder sbO = B.j.o(string, "StringBuilder().apply(builderAction).toString()");
            int i11 = 0;
            for (int i12 = 0; i12 < i8; i12++) {
                if (((1 << i12) & d4.f2339w) != 0) {
                    if (i9 > 0) {
                        sbO.append(", ");
                    }
                    sbO.append(c0156d.c(i12));
                    i11++;
                }
            }
            String string2 = sbO.toString();
            E2.l.d("StringBuilder().apply(builderAction).toString()", string2);
            StringBuilder sb2 = new StringBuilder("Error while pushing ");
            sb2.append(c0156d);
            sb2.append(". Not all arguments were provided. Missing ");
            B.j.x(sb2, i9, " int arguments (", string, ") and ");
            B.j.z(sb2, i11, " object arguments (", string2, ").");
            throw null;
        }
    }

    public final void e(int i4, int i5) {
        if (i5 > 0) {
            if (!(i4 >= 0)) {
                C0103d.y("Invalid remove index " + i4);
                throw null;
            }
            if (this.f2349i == i4) {
                this.f2352l += i5;
                return;
            }
            c();
            this.f2349i = i4;
            this.f2352l = i5;
        }
    }
}
