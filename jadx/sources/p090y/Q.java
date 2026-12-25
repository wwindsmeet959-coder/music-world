package p090y;

import D0.B;
import D0.J;
import D2.f;
import E2.m;
import I0.AbstractC0095l;
import I0.C0096m;
import I0.InterfaceC0094k;
import I0.s;
import I0.t;
import I0.y;
import J.C0119l;
import J.C0127p;
import J.W;
import J.X0;
import P0.b;
import P0.k;
import V.n;
import V.q;
import androidx.compose.foundation.layout.a;
import p081v0.AbstractC0871f0;
import p3.d;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends m implements f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f12358e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f12359f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ J f12360g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(int i4, int i5, J j4) {
        super(3);
        this.f12358e = i4;
        this.f12359f = i5;
        this.f12360g = j4;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        C0127p c0127p = (C0127p) obj2;
        ((Number) obj3).intValue();
        c0127p.V(408240218);
        int i4 = this.f12358e;
        int i5 = this.f12359f;
        X.w(i4, i5);
        if (i4 == 1 && i5 == Integer.MAX_VALUE) {
            n nVar = n.f3688a;
            c0127p.q(false);
            return nVar;
        }
        b bVar = (b) c0127p.l(AbstractC0871f0.f11906f);
        InterfaceC0094k interfaceC0094k = (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i);
        k kVar = (k) c0127p.l(AbstractC0871f0.f11912l);
        J j4 = this.f12360g;
        boolean zG = c0127p.g(j4) | c0127p.g(kVar);
        Object objL = c0127p.L();
        W w3 = C0119l.f2024a;
        if (zG || objL == w3) {
            objL = d.O(j4, kVar);
            c0127p.f0(objL);
        }
        J j5 = (J) objL;
        boolean zG2 = c0127p.g(interfaceC0094k) | c0127p.g(j5);
        Object objL2 = c0127p.L();
        if (zG2 || objL2 == w3) {
            B b4 = j5.f629a;
            AbstractC0095l abstractC0095l = b4.f588f;
            y yVar = b4.f585c;
            if (yVar == null) {
                yVar = y.f1772h;
            }
            s sVar = b4.f586d;
            int i6 = sVar != null ? sVar.f1763a : 0;
            t tVar = b4.f587e;
            objL2 = ((C0096m) interfaceC0094k).b(abstractC0095l, yVar, i6, tVar != null ? tVar.f1764a : 1);
            c0127p.f0(objL2);
        }
        X0 x3 = (X0) objL2;
        boolean zG3 = c0127p.g(x3.getValue()) | c0127p.g(bVar) | c0127p.g(interfaceC0094k) | c0127p.g(j4) | c0127p.g(kVar);
        Object objL3 = c0127p.L();
        if (zG3 || objL3 == w3) {
            objL3 = Integer.valueOf((int) (q0.a(j5, bVar, interfaceC0094k, q0.f12569a, 1) & 4294967295L));
            c0127p.f0(objL3);
        }
        int iIntValue = ((Number) objL3).intValue();
        boolean zG4 = c0127p.g(x3.getValue()) | c0127p.g(kVar) | c0127p.g(j4) | c0127p.g(bVar) | c0127p.g(interfaceC0094k);
        Object objL4 = c0127p.L();
        if (zG4 || objL4 == w3) {
            StringBuilder sb = new StringBuilder();
            String str = q0.f12569a;
            sb.append(str);
            sb.append('\n');
            sb.append(str);
            objL4 = Integer.valueOf((int) (q0.a(j5, bVar, interfaceC0094k, sb.toString(), 2) & 4294967295L));
            c0127p.f0(objL4);
        }
        int iIntValue2 = ((Number) objL4).intValue() - iIntValue;
        Integer numValueOf = i4 == 1 ? null : Integer.valueOf(((i4 - 1) * iIntValue2) + iIntValue);
        Integer numValueOf2 = i5 != Integer.MAX_VALUE ? Integer.valueOf(((i5 - 1) * iIntValue2) + iIntValue) : null;
        q qVarK = a.k(numValueOf != null ? bVar.r0(numValueOf.intValue()) : Float.NaN, numValueOf2 != null ? bVar.r0(numValueOf2.intValue()) : Float.NaN);
        c0127p.q(false);
        return qVarK;
    }
}
