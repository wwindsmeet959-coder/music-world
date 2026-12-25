package p061q;

import A.w;
import C.C0017a;
import D0.J;
import D2.f;
import E2.l;
import G.p;
import G.u;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import J.InterfaceC0124n0;
import R.a;
import S0.k;
import S0.x;
import V.b;
import V.h;
import V.n;
import V.q;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.common.C;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import d.c;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p013d1.AbstractC0551d;
import p049n.C0638d;
import p069s0.H;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p072t.AbstractC0796u;
import p072t.C0782f;
import p072t.C0798w;
import p072t.C0799x;
import p072t.d0;
import p072t.e0;
import p072t.g0;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;
import p086x.e;
import p090y.X;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f10101a = new x(true, 14);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f10102b;

    static {
        long j4 = C0518u.f7295d;
        long j5 = C0518u.f7293b;
        f10102b = new b(j4, j5, j5, C0518u.c(0.38f, j5), C0518u.c(0.38f, j5));
    }

    public static final void a(b bVar, q qVar, a aVar, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-921259293);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(bVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(qVar) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.i(aVar) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            q qVarR = AbstractC0551d.r(androidx.compose.foundation.layout.a.p(androidx.compose.foundation.layout.a.w(androidx.compose.foundation.a.b(p000a.a.z0(qVar, j.f10087d, e.a(j.f10088e), 28), bVar.f10061a, AbstractC0514p.f7286a)), 0.0f, j.f10092i, 1), AbstractC0551d.o(c0127p));
            int i6 = (i5 << 3) & 7168;
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, b.f3673p, c0127p, 0);
            int i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVarR);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, c0798wA);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p, i7, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            aVar.b(C0799x.f10938a, c0127p, Integer.valueOf(((i6 >> 6) & 112) | 6));
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0017a(bVar, qVar, aVar, i4, 3);
        }
    }

    public static final void b(String str, boolean z3, b bVar, q qVar, f fVar, D2.a aVar, C0127p c0127p, int i4) {
        int i5;
        boolean z4;
        c0127p.X(791018367);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(str) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.h(z3) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.g(bVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0127p.g(qVar) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= c0127p.i(fVar) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i5 |= c0127p.i(aVar) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i6 = i5;
        if ((74899 & i6) == 74898 && c0127p.C()) {
            c0127p.Q();
        } else {
            h hVar = j.f10089f;
            g0 g0Var = AbstractC0785i.f10859a;
            float f4 = j.f10091h;
            C0782f c0782fH = AbstractC0785i.h(f4);
            boolean z5 = ((i6 & 112) == 32) | ((458752 & i6) == 131072);
            Object objL = c0127p.L();
            if (z5 || objL == C0119l.f2024a) {
                objL = new c(aVar, z3);
                c0127p.f0(objL);
            }
            q qVarH = androidx.compose.foundation.layout.a.h(androidx.compose.foundation.a.f(qVar, z3, str, null, (D2.a) objL, 4), 1.0f);
            float f5 = j.f10084a;
            float f6 = j.f10085b;
            float f7 = j.f10086c;
            q qVarP = androidx.compose.foundation.layout.a.p(androidx.compose.foundation.layout.a.v(qVarH, f5, f7, f6, f7), f4, 0.0f, 2);
            e0 e0VarB = d0.b(c0782fH, hVar, c0127p, 54);
            int i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVarP);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0809h c0809h = C0811j.f11351f;
            C0103d.V(c0809h, c0127p, e0VarB);
            C0809h c0809h2 = C0811j.f11350e;
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N);
            C0809h c0809h3 = C0811j.f11352g;
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p, i7, c0809h3);
            }
            C0809h c0809h4 = C0811j.f11349d;
            C0103d.V(c0809h4, c0127p, qVarD);
            if (fVar == null) {
                c0127p.V(554568909);
                z4 = false;
            } else {
                c0127p.V(554568910);
                n nVar = n.f3688a;
                float f8 = j.f10093j;
                q qVarS = androidx.compose.foundation.layout.a.s(nVar, f8, 0.0f, f8, f8, 2);
                H hE = AbstractC0790n.e(b.f3661d, false);
                int i8 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                q qVarD2 = V.a.d(c0127p, qVarS);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h, c0127p, hE);
                C0103d.V(c0809h2, c0127p, interfaceC0124n0N2);
                if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i8))) {
                    p046m0.a.h(i8, c0127p, i8, c0809h3);
                }
                C0103d.V(c0809h4, c0127p, qVarD2);
                z4 = false;
                fVar.b(new C0518u(z3 ? bVar.f10063c : bVar.f10065e), c0127p, 0);
                c0127p.q(true);
            }
            c0127p.q(z4);
            J j4 = new J(z3 ? bVar.f10062b : bVar.f10064d, j.f10094k, j.f10095l, null, null, j.f10097n, j.f10090g, j.f10096m, 16613240);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            X.b(str, new LayoutWeightElement(E1.b.z(1.0f, Float.MAX_VALUE), true), j4, null, 0, false, 1, 0, null, c0127p, (i6 & 14) | 1572864, 440);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new p049n.h(str, z3, bVar, qVar, fVar, aVar, i4);
        }
    }

    public static final void c(g gVar, D2.a aVar, q qVar, w wVar, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(712057293);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(gVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(aVar) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.g(qVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0127p.i(wVar) ? 2048 : 1024;
        }
        if ((i5 & 1171) == 1170 && c0127p.C()) {
            c0127p.Q();
        } else {
            Context context = (Context) c0127p.l(AndroidCompositionLocals_androidKt.f5871b);
            boolean zG = c0127p.g((Configuration) c0127p.l(AndroidCompositionLocals_androidKt.f5870a)) | c0127p.g(context);
            Object objL = c0127p.L();
            if (zG || objL == C0119l.f2024a) {
                b bVar = f10102b;
                long jC = bVar.f10061a;
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Widget.PopupMenu, new int[]{R.attr.colorBackground});
                int iF = AbstractC0514p.F(jC);
                int color = typedArrayObtainStyledAttributes.getColor(0, iF);
                typedArrayObtainStyledAttributes.recycle();
                if (color != iF) {
                    jC = AbstractC0514p.c(color);
                }
                long j4 = jC;
                TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(R.style.TextAppearance.Widget.PopupMenu.Large, new int[]{R.attr.textColorPrimary});
                ColorStateList colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(0);
                typedArrayObtainStyledAttributes2.recycle();
                long jC2 = bVar.f10062b;
                int iF2 = AbstractC0514p.F(jC2);
                Integer numValueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{R.attr.state_enabled}, iF2)) : null;
                if (numValueOf != null && numValueOf.intValue() != iF2) {
                    jC2 = AbstractC0514p.c(numValueOf.intValue());
                }
                long j5 = jC2;
                long jC3 = bVar.f10064d;
                int iF3 = AbstractC0514p.F(jC3);
                Integer numValueOf2 = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{-16842910}, iF3)) : null;
                if (numValueOf2 != null && numValueOf2.intValue() != iF3) {
                    jC3 = AbstractC0514p.c(numValueOf2.intValue());
                }
                long j6 = jC3;
                objL = new b(j4, j5, j5, j6, j6);
                c0127p.f0(objL);
            }
            d(gVar, aVar, qVar, (b) objL, wVar, c0127p, (i5 & AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED) | ((i5 << 3) & 57344));
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new p(gVar, aVar, qVar, wVar, i4, 1);
        }
    }

    public static final void d(g gVar, D2.a aVar, q qVar, b bVar, w wVar, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(1447189339);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(gVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(aVar) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.g(qVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0127p.g(bVar) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= c0127p.i(wVar) ? 16384 : 8192;
        }
        if ((i5 & 9363) == 9362 && c0127p.C()) {
            c0127p.Q();
        } else {
            k.a(gVar, aVar, f10101a, R.f.b(795909757, new u(bVar, qVar, wVar), c0127p), c0127p, (i5 & 14) | 3456 | (i5 & 112), 0);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0638d(gVar, aVar, qVar, bVar, wVar, i4);
        }
    }
}
