package G1;

import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import J.InterfaceC0124n0;
import android.content.Context;
import android.os.Trace;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import coil.compose.ContentPainterElement;
import p009c0.C0505g;
import p009c0.C0510l;
import p031i0.C0621f;
import p069s0.C0760i;
import p069s0.InterfaceC0761j;
import p069s0.L;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;
import p081v0.AbstractC0894r0;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f1379a = new s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final A f1380b = new A();

    public static final void a(final u uVar, final String str, final V.q qVar, final D2.c cVar, final D2.c cVar2, final V.d dVar, final InterfaceC0761j interfaceC0761j, final float f4, final C0510l c0510l, final int i4, final boolean z3, C0127p c0127p, final int i5, final int i6) {
        int i7;
        int i8;
        Q1.h hVar;
        c0127p.X(-421592773);
        if ((i5 & 14) == 0) {
            i7 = (c0127p.g(uVar) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        if ((i5 & 112) == 0) {
            i7 |= c0127p.g(str) ? 32 : 16;
        }
        if ((i5 & 896) == 0) {
            i7 |= c0127p.g(qVar) ? 256 : 128;
        }
        if ((i5 & 7168) == 0) {
            i7 |= c0127p.i(cVar) ? 2048 : 1024;
        }
        if ((i5 & 57344) == 0) {
            i7 |= c0127p.i(cVar2) ? 16384 : 8192;
        }
        if ((i5 & 458752) == 0) {
            i7 |= c0127p.g(dVar) ? 131072 : androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i5 & 3670016) == 0) {
            i7 |= c0127p.g(interfaceC0761j) ? ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((i5 & 29360128) == 0) {
            i7 |= c0127p.d(f4) ? 8388608 : 4194304;
        }
        if ((i5 & 234881024) == 0) {
            i7 |= c0127p.g(c0510l) ? androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON : 33554432;
        }
        if ((i5 & 1879048192) == 0) {
            i7 |= c0127p.e(i4) ? androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE : 268435456;
        }
        if ((i6 & 14) == 0) {
            i8 = i6 | (c0127p.h(z3) ? 4 : 2);
        } else {
            i8 = i6;
        }
        if ((i7 & 1533916891) == 306783378 && (i8 & 11) == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            P1.i iVar = uVar.f1381a;
            Q1.e eVar = D.f1316b;
            c0127p.W(1677680258);
            Object obj = C0119l.f2024a;
            if (iVar.f2830A.f2802a != null) {
                c0127p.q(false);
            } else {
                c0127p.W(408306591);
                if (E2.l.a(interfaceC0761j, C0760i.f10659d)) {
                    hVar = D.f1316b;
                } else {
                    c0127p.W(408309406);
                    Object objL = c0127p.L();
                    if (objL == obj) {
                        objL = new x();
                        c0127p.f0(objL);
                    }
                    hVar = (x) objL;
                    c0127p.q(false);
                }
                c0127p.q(false);
                c0127p.W(-227230258);
                c0127p.W(408312509);
                boolean zG = c0127p.g(iVar) | c0127p.g(hVar);
                Object objL2 = c0127p.L();
                if (zG || objL2 == obj) {
                    P1.h hVarA = P1.i.a(iVar);
                    hVarA.f2825o = hVar;
                    hVarA.f2827q = null;
                    hVarA.f2828r = null;
                    hVarA.f2829s = null;
                    objL2 = hVarA.a();
                    c0127p.f0(objL2);
                }
                iVar = (P1.i) objL2;
                c0127p.q(false);
                c0127p.q(false);
                c0127p.q(false);
            }
            int i9 = i7 >> 6;
            int i10 = 57344 & i9;
            c0127p.W(1645646697);
            c0127p.W(952940650);
            Trace.beginSection("rememberAsyncImagePainter");
            try {
                P1.i iVarA = D.a(iVar, c0127p);
                e(iVarA);
                c0127p.W(1094691773);
                Object objL3 = c0127p.L();
                F1.l lVar = uVar.f1383c;
                if (objL3 == obj) {
                    objL3 = new r(iVarA, lVar);
                    c0127p.f0(objL3);
                }
                r rVar = (r) objL3;
                c0127p.q(false);
                rVar.f1371o = cVar;
                rVar.f1372p = cVar2;
                rVar.f1373q = interfaceC0761j;
                rVar.f1374r = i4;
                rVar.f1375s = ((Boolean) c0127p.l(AbstractC0894r0.f11999a)).booleanValue();
                rVar.f1378v.setValue(lVar);
                rVar.f1377u.setValue(iVarA);
                rVar.a();
                c0127p.q(false);
                Trace.endSection();
                c0127p.q(false);
                Q1.h hVar2 = iVar.f2855x;
                c(hVar2 instanceof x ? qVar.c((V.q) hVar2) : qVar, rVar, str, dVar, interfaceC0761j, f4, c0510l, z3, c0127p, ((i7 << 3) & 896) | (i9 & 7168) | i10 | (458752 & i9) | (i9 & 3670016) | ((i8 << 21) & 29360128));
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: G1.a
                @Override // D2.e
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    int iZ = C0103d.Z(i5 | 1);
                    int iZ2 = C0103d.Z(i6);
                    t.a(uVar, str, qVar, cVar, cVar2, dVar, interfaceC0761j, f4, c0510l, i4, z3, (C0127p) obj2, iZ, iZ2);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    public static final void b(P1.i iVar, String str, V.q qVar, C0127p c0127p, int i4) {
        L l4 = C0760i.f10656a;
        c0127p.W(1451072229);
        C0082c c0082c = r.f1363w;
        V.i iVar2 = V.b.f3665h;
        A a3 = f1380b;
        F1.l lVarA = (F1.l) c0127p.l(B.f1312a);
        if (lVarA == null) {
            lVarA = F1.a.a((Context) c0127p.l(AndroidCompositionLocals_androidKt.f5871b));
        }
        c0127p.W(2032051394);
        a(new u(iVar, a3, lVarA), str, qVar, c0082c, null, iVar2, l4, 1.0f, null, 1, true, c0127p, (((((i4 << 3) & 7168) | 12583432) >> 3) & 896) | 1572864, 0);
        c0127p.q(false);
        c0127p.q(false);
    }

    public static final void c(final V.q qVar, final r rVar, final String str, final V.d dVar, final InterfaceC0761j interfaceC0761j, final float f4, final C0510l c0510l, final boolean z3, C0127p c0127p, final int i4) {
        int i5;
        int i6 = 0;
        c0127p.X(777774312);
        if ((i4 & 14) == 0) {
            i5 = (c0127p.g(qVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 112) == 0) {
            i5 |= c0127p.g(rVar) ? 32 : 16;
        }
        if ((i4 & 896) == 0) {
            i5 |= c0127p.g(str) ? 256 : 128;
        }
        if ((i4 & 7168) == 0) {
            i5 |= c0127p.g(dVar) ? 2048 : 1024;
        }
        if ((57344 & i4) == 0) {
            i5 |= c0127p.g(interfaceC0761j) ? 16384 : 8192;
        }
        if ((458752 & i4) == 0) {
            i5 |= c0127p.d(f4) ? 131072 : androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((3670016 & i4) == 0) {
            i5 |= c0127p.g(c0510l) ? ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((29360128 & i4) == 0) {
            i5 |= c0127p.h(z3) ? 8388608 : 4194304;
        }
        if ((i5 & 23967451) == 4793490 && c0127p.C()) {
            c0127p.Q();
        } else {
            Q1.e eVar = D.f1316b;
            V.q qVarA = str != null ? B0.j.a(qVar, new C(str, i6)) : qVar;
            if (z3) {
                qVarA = G2.a.o(qVarA);
            }
            V.q qVarC = qVarA.c(new ContentPainterElement(rVar, dVar, interfaceC0761j, f4, c0510l));
            C0083d c0083d = C0083d.f1340a;
            c0127p.W(544976794);
            int i7 = c0127p.f2059P;
            V.q qVarD = V.a.d(c0127p, qVarC);
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.W(1405779621);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(new A.z(7, c0810i));
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, c0083d);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p, i7, c0809h);
            }
            c0127p.q(true);
            c0127p.q(false);
            c0127p.q(false);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: G1.b
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    t.c(qVar, rVar, str, dVar, interfaceC0761j, f4, c0510l, z3, (C0127p) obj, C0103d.Z(i4 | 1));
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    public static void d(String str) {
        throw new IllegalArgumentException("Unsupported type: " + str + ". " + B.j.k("If you wish to display this ", str, ", use androidx.compose.foundation.Image."));
    }

    public static final void e(P1.i iVar) {
        Object obj = iVar.f2833b;
        if (obj instanceof P1.h) {
            throw new IllegalArgumentException("Unsupported type: ImageRequest.Builder. Did you forget to call ImageRequest.Builder.build()?");
        }
        if (obj instanceof C0505g) {
            d("ImageBitmap");
            throw null;
        }
        if (obj instanceof C0621f) {
            d("ImageVector");
            throw null;
        }
        if (obj instanceof p027h0.b) {
            d("Painter");
            throw null;
        }
        if (iVar.f2834c != null) {
            throw new IllegalArgumentException("request.target must be null.");
        }
    }
}
