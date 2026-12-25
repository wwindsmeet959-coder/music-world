package G;

import J.C0103d;
import J.C0127p;
import J.InterfaceC0124n0;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import java.util.concurrent.atomic.AtomicInteger;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p009c0.P;
import p072t.AbstractC0790n;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;
import p081v0.AbstractC0871f0;

/* JADX INFO: loaded from: classes.dex */
public final class I extends E2.m implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ V.q f1068e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ P f1069f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f1070g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f1071h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f1072i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ R.a f1073j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(V.q qVar, P p4, long j4, float f4, float f5, R.a aVar) {
        super(2);
        this.f1068e = qVar;
        this.f1069f = p4;
        this.f1070g = j4;
        this.f1071h = f4;
        this.f1072i = f5;
        this.f1073j = aVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        float f4;
        float f5;
        float f6;
        C0127p c0127p = (C0127p) obj;
        int iIntValue = ((Number) obj2).intValue() & 3;
        p064q2.y yVar = p064q2.y.f10150a;
        if (iIntValue == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            C0070f c0070f = (C0070f) c0127p.l(AbstractC0072h.f1214a);
            boolean zBooleanValue = ((Boolean) c0127p.l(AbstractC0072h.f1215b)).booleanValue();
            long j4 = c0070f.f1192p;
            long j5 = this.f1070g;
            if (C0518u.d(j5, j4) && zBooleanValue) {
                float f7 = this.f1071h;
                boolean zA = P0.e.a(f7, 0);
                j5 = c0070f.f1192p;
                if (!zA) {
                    long jB = C0518u.b(C0518u.c(((((float) Math.log(f7 + 1)) * 4.5f) + 2.0f) / 100.0f, c0070f.f1196t), C0518u.g(j5));
                    float fE = C0518u.e(j5);
                    float fE2 = C0518u.e(jB);
                    float f8 = 1.0f - fE2;
                    float f9 = (fE * f8) + fE2;
                    float fI = C0518u.i(jB);
                    float fI2 = C0518u.i(j5);
                    if (f9 == 0.0f) {
                        f4 = 0.0f;
                    } else {
                        f4 = (((fI2 * fE) * f8) + (fI * fE2)) / f9;
                    }
                    float fH = C0518u.h(jB);
                    float fH2 = C0518u.h(j5);
                    if (f9 == 0.0f) {
                        f5 = 0.0f;
                    } else {
                        f5 = (((fH2 * fE) * f8) + (fH * fE2)) / f9;
                    }
                    float f10 = C0518u.f(jB);
                    float f11 = C0518u.f(j5);
                    if (f9 == 0.0f) {
                        f6 = 0.0f;
                    } else {
                        f6 = (((f11 * fE) * f8) + (f10 * fE2)) / f9;
                    }
                    j5 = AbstractC0514p.j(f4, f5, f6, f9, C0518u.g(j5));
                }
            }
            float fE3 = ((P0.b) c0127p.l(AbstractC0871f0.f11906f)).E(this.f1072i);
            V.n nVar = V.n.f3688a;
            P p4 = this.f1069f;
            V.q qVarN = G2.a.n(androidx.compose.foundation.a.b(this.f1068e.c(fE3 > 0.0f ? androidx.compose.ui.graphics.a.b(nVar, 0.0f, fE3, p4, false, 124895) : nVar).c(nVar), j5, p4), p4);
            G g4 = G.f1065f;
            AtomicInteger atomicInteger = B0.j.f287a;
            V.q qVarA = p054o0.w.a(qVarN.c(new AppendedSemanticsElement(g4, false)), yVar, new H(2, null));
            p069s0.H hE = AbstractC0790n.e(V.b.f3661d, true);
            int i4 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            V.q qVarD = V.a.d(c0127p, qVarA);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, hE);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i4))) {
                p046m0.a.h(i4, c0127p, i4, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            this.f1073j.invoke(c0127p, 0);
            c0127p.q(true);
        }
        return yVar;
    }
}
