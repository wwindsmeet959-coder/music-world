package I1;

import A.G;
import E2.l;
import I0.C0091h;
import I0.E;
import J.C0108f0;
import J.C0110g0;
import V1.C3;
import com.ar.music.app.data.LibrarySnapshot;
import com.ar.music.app.data.Track;
import d3.L;
import d3.O;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import p009c0.AbstractC0514p;
import p009c0.C;
import p009c0.C0518u;
import p009c0.J;
import p009c0.M;
import p064q2.y;
import p067r2.m;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements D2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1786e;

    public /* synthetic */ b(int i4, Object obj) {
        this.f1785d = i4;
        this.f1786e = obj;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        float f4;
        float f5;
        float f6 = 0.45f;
        float f7 = 1.0f;
        y yVar = y.f10150a;
        Object obj2 = this.f1786e;
        switch (this.f1785d) {
            case 0:
                ((h) obj2).f1816n = true;
                return yVar;
            case 1:
                Z.d dVar = (Z.d) obj;
                l.e("$this$drawWithCache", dVar);
                W1.a aVar = (W1.a) obj2;
                C cR = E.r(m.u(new C0518u(aVar.f5184m), new C0518u(aVar.f5185n)), 0.0f, 14);
                C0518u c0518u = new C0518u(aVar.f5186o);
                long j4 = C0518u.f7298g;
                J jQ = E.q(m.u(c0518u, new C0518u(j4)), p000a.a.P(p005b0.f.e(dVar.f5356d.b()) * 0.9f, p005b0.f.b(dVar.f5356d.b()) * 0.08f), p005b0.f.c(dVar.f5356d.b()) * 0.62f, 8);
                J jQ2 = E.q(m.u(new C0518u(aVar.f5187p), new C0518u(j4)), p000a.a.P(p005b0.f.e(dVar.f5356d.b()) * 0.78f, p005b0.f.b(dVar.f5356d.b()) * 0.92f), p005b0.f.c(dVar.f5356d.b()) * 0.6f, 8);
                boolean z3 = aVar.f5172a;
                return dVar.c(new A.J(11, new C3(cR, jQ, jQ2, E.q(m.u(new C0518u(C0518u.c(z3 ? 0.45f : 0.95f, z3 ? AbstractC0514p.d(4282401352L) : C0518u.f7295d)), new C0518u(j4)), p000a.a.P(p005b0.f.e(dVar.f5356d.b()) * 0.08f, p005b0.f.b(dVar.f5356d.b()) * 0.06f), p005b0.f.c(dVar.f5356d.b()) * 0.55f, 8), 3)));
            case 2:
                M m4 = (M) obj;
                l.e("$this$graphicsLayer", m4);
                m4.c(((Number) ((p053o.E) obj2).f9167f.getValue()).floatValue());
                return yVar;
            case 3:
                return ((Track) ((List) obj2).get(((Integer) obj).intValue())).getId();
            case 4:
                p015e0.d dVar2 = (p015e0.d) obj;
                l.e("$this$Canvas", dVar2);
                float fFloatValue = ((Number) ((D2.a) obj2).a()).floatValue();
                float f8 = fFloatValue - 1.7f;
                float fK = G2.a.K(f8 / 0.45f) * (1.0f - G2.a.K((fFloatValue - 4.0f) / 0.5f));
                if (fK > 0.0f) {
                    float fE = dVar2.E(280);
                    p015e0.g gVar = new p015e0.g(0, 0, dVar2.E((float) 1.5d), 0.0f, 30);
                    long jD = AbstractC0514p.d(4292007902L);
                    int i4 = 0;
                    while (i4 < 3) {
                        float f9 = f8 - (i4 * f6);
                        if (f9 >= 0.0f) {
                            float f10 = (f9 % 1.5f) / 1.5f;
                            dVar2.h0(jD, (fE * f10) + dVar2.E(5), (120 & 4) != 0 ? dVar2.W() : dVar2.W(), (120 & 8) != 0 ? 1.0f : (f10 < 0.15f ? f10 / 0.15f : E1.b.B(1.0f - ((f10 - 0.15f) / 0.85f), 0.0f, 1.0f)) * 0.55f * fK, (120 & 16) != 0 ? p015e0.f.f7684b : gVar, null, 3);
                        }
                        i4++;
                        f6 = 0.45f;
                    }
                }
                float f11 = fFloatValue - 2.7f;
                if (f11 <= 0.0f || fFloatValue >= 5.7f) {
                    f4 = fFloatValue;
                    f5 = 0.9f;
                } else {
                    float fK2 = G2.a.K(f11 / 0.9f);
                    float fK3 = (1.0f - G2.a.K((fFloatValue - 5.2f) / 0.5f)) * G2.a.K(f11 / 0.3f);
                    float fK4 = G2.a.K((fFloatValue - 4.9f) / 0.45f);
                    float fSin = ((float) Math.sin((fFloatValue / 4.4f) * 6.2831855f)) * 14.0f;
                    float[] fArr = {-118.0f, -38.0f, 42.0f, 112.0f};
                    float f12 = 16.0f;
                    float[] fArr2 = {-14.0f, 9.0f, -6.0f, 16.0f};
                    float f13 = 28;
                    long jF = p3.l.f(dVar2.E(f13), dVar2.E(f13));
                    long j5 = C0518u.f7295d;
                    C c4 = new C(m.u(new C0518u(C0518u.c(0.16f, j5)), new C0518u(C0518u.c(0.04f, j5))), null, 0L, p000a.a.P(400.0f, 400.0f), 0);
                    int i5 = 0;
                    int i6 = 4;
                    while (i5 < i6) {
                        boolean z4 = i5 % 2 == 0;
                        float fE2 = dVar2.E(fArr[i5] + (z4 ? fSin / 3.0f : (-fSin) / 4.0f));
                        float fE3 = dVar2.E(((z4 ? -0.25f : 0.3f) * fSin) + ((fK2 - f7) * 28.0f) + ((i5 - 1.5f) * f12));
                        float fE4 = dVar2.E(z4 ? 92.0f : 76.0f);
                        float f14 = (fSin * 0.25f) + fArr2[i5];
                        float f15 = (f7 - (fK4 * 0.15f)) * fK2 * fK3;
                        float fD = p005b0.c.d(dVar2.W()) + fE2;
                        float fE5 = p005b0.c.e(dVar2.W()) + fE3;
                        float f16 = fK2;
                        long jP = p000a.a.P(fD, fE5);
                        C0091h c0091hI = dVar2.I();
                        float[] fArr3 = fArr2;
                        float f17 = fK3;
                        long jO = c0091hI.o();
                        c0091hI.j().n();
                        float f18 = fK4;
                        try {
                            ((G) c0091hI.f1744e).w(f14, jP);
                            float f19 = fE4 / 2.0f;
                            float f20 = fD - f19;
                            float f21 = fE5 - f19;
                            ((G) dVar2.I().f1744e).B(f20, f21);
                            try {
                                long jM = p3.d.m(fE4, fE4);
                                p015e0.d.T(dVar2, c4, 0L, jM, jF, f15, null, 226);
                                float[] fArr4 = fArr;
                                long j6 = C0518u.f7298g;
                                C c5 = c4;
                                int i7 = i5;
                                float f22 = fFloatValue;
                                p015e0.d.T(dVar2, new C(m.u(new C0518u(j6), new C0518u(C0518u.c(0.1f, C0518u.f7295d)), new C0518u(j6)), null, 0L, p000a.a.P(fE4, fE4), 0), 0L, jM, jF, f15, null, 226);
                                ((G) dVar2.I().f1744e).B(-f20, -f21);
                                c0091hI.j().l();
                                c0091hI.z(jO);
                                i5 = i7 + 1;
                                fK2 = f16;
                                fK3 = f17;
                                fArr2 = fArr3;
                                fK4 = f18;
                                c4 = c5;
                                fFloatValue = f22;
                                fArr = fArr4;
                                i6 = 4;
                                f7 = 1.0f;
                                f12 = 16.0f;
                            } catch (Throwable th) {
                                ((G) dVar2.I().f1744e).B(-f20, -f21);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            p046m0.a.j(c0091hI, jO);
                            throw th2;
                        }
                    }
                    f4 = fFloatValue;
                    f5 = 0.9f;
                }
                float f23 = f4 - f5;
                float fK5 = (1.0f - G2.a.K((f4 - 1.05f) / 0.55f)) * G2.a.K(f23 / 0.45f);
                if (fK5 > 0.0f) {
                    float fSin2 = ((((float) Math.sin(((double) (E1.b.B(f23, 0.0f, 0.7f) / 0.7f)) * 3.141592653589793d)) * 0.06f) + 0.94f) * dVar2.E(21);
                    long j7 = C0518u.f7295d;
                    p015e0.d.C(dVar2, E.q(m.u(new C0518u(C0518u.c(0.95f, j7)), new C0518u(C0518u.c(0.25f, j7)), new C0518u(C0518u.f7298g)), dVar2.W(), fSin2, 8), fSin2, dVar2.W(), fK5, 112);
                }
                return yVar;
            case 5:
                p015e0.d dVar3 = (p015e0.d) obj;
                l.e("$this$Canvas", dVar3);
                float f24 = ((C0108f0) obj2).f() - 4.9f;
                if (f24 >= 0.0f) {
                    float fE6 = p005b0.f.e(dVar3.b());
                    float f25 = (((f24 % 1.6f) / 1.6f) * fE6 * 2.2f) + ((-fE6) * 0.6f);
                    float fK6 = G2.a.K(f24 / 0.25f);
                    Float fValueOf = Float.valueOf(0.0f);
                    long j8 = C0518u.f7298g;
                    float f26 = fE6 * 0.35f;
                    p015e0.d.b0(dVar3, E.p(new p064q2.i[]{new p064q2.i(fValueOf, new C0518u(j8)), new p064q2.i(Float.valueOf(0.5f), new C0518u(C0518u.c(0.24f, C0518u.f7295d))), new p064q2.i(Float.valueOf(1.0f), new C0518u(j8))}, p000a.a.P(f25 - f26, 0.0f), p000a.a.P(f25 + f26, p005b0.f.b(dVar3.b())), 8), 0L, 0L, fK6, null, 118);
                }
                return yVar;
            case 6:
                LibrarySnapshot librarySnapshot = (LibrarySnapshot) obj;
                l.e("lib", librarySnapshot);
                List<String> likedTrackIds = librarySnapshot.getLikedTrackIds();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : likedTrackIds) {
                    if (!((Set) obj2).contains((String) obj3)) {
                        arrayList.add(obj3);
                    }
                }
                return LibrarySnapshot.copy$default(librarySnapshot, arrayList, null, null, null, null, 30, null);
            case 7:
                int i8 = (int) (((P0.j) obj).f2770a >> 32);
                ((C0110g0) obj2).i(i8 >= 1 ? i8 : 1);
                return yVar;
            case 8:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((D2.c) obj2).invoke(bool);
                return yVar;
            case 9:
                int iIntValue = ((Integer) obj).intValue();
                StringBuilder sb = new StringBuilder();
                b3.f fVar = (b3.f) obj2;
                sb.append(fVar.f7102e[iIntValue]);
                sb.append(": ");
                sb.append(fVar.f7103f[iIntValue].b());
                return sb.toString();
            case 10:
                l.e("$this$buildSerialDescriptor", (b3.a) obj);
                ((L) obj2).getClass();
                return yVar;
            default:
                int iIntValue2 = ((Integer) obj).intValue();
                StringBuilder sb2 = new StringBuilder();
                O o4 = (O) obj2;
                sb2.append(o4.f7589e[iIntValue2]);
                sb2.append(": ");
                sb2.append(o4.k(iIntValue2).b());
                return sb2.toString();
        }
    }
}
