package C;

import I0.AbstractC0095l;
import I0.C0091h;
import I0.C0096m;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.C0144y;
import J.InterfaceC0102c0;
import J.X0;
import Q2.AbstractC0180y;
import android.graphics.Typeface;
import android.text.Spannable;
import androidx.media3.common.util.Log;
import p053o.C0643d;
import p053o.C0652m;
import p057p.C0675c0;
import p057p.InterfaceC0671a0;
import p065r.C0727n0;
import p065r.C0737t;
import p090y.w0;

/* JADX INFO: loaded from: classes.dex */
public final class H extends E2.m implements D2.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f376g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(D2.c cVar, p068s.i iVar) {
        super(3);
        this.f374e = 5;
        this.f376g = cVar;
        this.f375f = iVar;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        Typeface typeface;
        switch (this.f374e) {
            case 0:
                C0127p c0127p = (C0127p) obj2;
                ((Number) obj3).intValue();
                c0127p.V(759876635);
                Object objL = c0127p.L();
                J.W w3 = C0119l.f2024a;
                if (objL == w3) {
                    objL = C0103d.F((D2.a) this.f375f);
                    c0127p.f0(objL);
                }
                X0 x3 = (X0) objL;
                Object objL2 = c0127p.L();
                if (objL2 == w3) {
                    objL2 = new C0643d(new p005b0.c(((p005b0.c) x3.getValue()).f7060a), L.f388b, new p005b0.c(L.f389c), 8);
                    c0127p.f0(objL2);
                }
                C0643d c0643d = (C0643d) objL2;
                p064q2.y yVar = p064q2.y.f10150a;
                boolean zI = c0127p.i(c0643d);
                Object objL3 = c0127p.L();
                if (zI || objL3 == w3) {
                    objL3 = new K(x3, c0643d, null);
                    c0127p.f0(objL3);
                }
                C0103d.g((D2.e) objL3, c0127p, yVar);
                C0652m c0652m = c0643d.f9298c;
                boolean zG = c0127p.g(c0652m);
                Object objL4 = c0127p.L();
                if (zG || objL4 == w3) {
                    objL4 = new G(0, c0652m);
                    c0127p.f0(objL4);
                }
                V.q qVar = (V.q) ((D2.c) this.f376g).invoke((D2.a) objL4);
                c0127p.q(false);
                return qVar;
            case 1:
                D0.B b4 = (D0.B) obj;
                int iIntValue = ((Number) obj2).intValue();
                int iIntValue2 = ((Number) obj3).intValue();
                AbstractC0095l abstractC0095l = b4.f588f;
                I0.y yVar2 = b4.f585c;
                if (yVar2 == null) {
                    yVar2 = I0.y.f1772h;
                }
                I0.s sVar = b4.f586d;
                int i4 = sVar != null ? sVar.f1763a : 0;
                I0.t tVar = b4.f587e;
                int i5 = tVar != null ? tVar.f1764a : 1;
                L0.d dVar = (L0.d) ((L0.c) this.f376g).f2492f;
                I0.M mB = ((C0096m) dVar.f2497h).b(abstractC0095l, yVar2, i4, i5);
                if (mB instanceof I0.L) {
                    Object obj4 = ((I0.L) mB).f1717d;
                    E2.l.c("null cannot be cast to non-null type android.graphics.Typeface", obj4);
                    typeface = (Typeface) obj4;
                } else {
                    C0091h c0091h = new C0091h(mB, dVar.f2502m);
                    dVar.f2502m = c0091h;
                    Object obj5 = c0091h.f1746g;
                    E2.l.c("null cannot be cast to non-null type android.graphics.Typeface", obj5);
                    typeface = (Typeface) obj5;
                }
                ((Spannable) this.f375f).setSpan(new G0.b(1, typeface), iIntValue, iIntValue2, 33);
                return p064q2.y.f10150a;
            case 2:
                C0127p c0127p2 = (C0127p) obj2;
                ((Number) obj3).intValue();
                c0127p2.V(-353972293);
                InterfaceC0671a0 interfaceC0671a0A = ((p057p.Z) this.f375f).a((p068s.i) this.f376g, c0127p2);
                boolean zG2 = c0127p2.g(interfaceC0671a0A);
                Object objL5 = c0127p2.L();
                if (zG2 || objL5 == C0119l.f2024a) {
                    objL5 = new C0675c0(interfaceC0671a0A);
                    c0127p2.f0(objL5);
                }
                C0675c0 c0675c0 = (C0675c0) objL5;
                c0127p2.q(false);
                return c0675c0;
            case 3:
                C0127p c0127p3 = (C0127p) obj2;
                if ((((Number) obj3).intValue() & 17) == 16 && c0127p3.C()) {
                    c0127p3.Q();
                } else {
                    Object objL6 = c0127p3.L();
                    if (objL6 == C0119l.f2024a) {
                        objL6 = new p061q.i();
                        c0127p3.f0(objL6);
                    }
                    p061q.i iVar = (p061q.i) objL6;
                    iVar.f10083a.clear();
                    ((A.w) this.f375f).invoke(iVar);
                    iVar.a((p061q.b) this.f376g, c0127p3, 0);
                }
                return p064q2.y.f10150a;
            case 4:
                p054o0.s sVar2 = (p054o0.s) obj;
                p054o0.s sVar3 = (p054o0.s) obj2;
                long j4 = ((p005b0.c) obj3).f7060a;
                C0727n0 c0727n0 = (C0727n0) this.f375f;
                if (((Boolean) c0727n0.f10458t.invoke(sVar2)).booleanValue()) {
                    if (!c0727n0.f10463y) {
                        if (c0727n0.f10461w == null) {
                            c0727n0.f10461w = S2.l.a(Log.LOG_LEVEL_OFF, 6, null);
                        }
                        c0727n0.f10463y = true;
                        AbstractC0180y.q(c0727n0.w0(), null, null, new p065r.N(c0727n0, null), 3);
                    }
                    p013d1.L.b((p058p0.c) this.f376g, sVar2);
                    long jG = p005b0.c.g(sVar3.f9490c, j4);
                    S2.e eVar = c0727n0.f10461w;
                    if (eVar != null) {
                        eVar.l(new C0737t(jG));
                    }
                }
                return p064q2.y.f10150a;
            default:
                C0127p c0127p4 = (C0127p) obj2;
                ((Number) obj3).intValue();
                c0127p4.V(-102778667);
                Object objL7 = c0127p4.L();
                J.W w4 = C0119l.f2024a;
                if (objL7 == w4) {
                    C0144y c0144y = new C0144y(C0103d.B(c0127p4));
                    c0127p4.f0(c0144y);
                    objL7 = c0144y;
                }
                V2.c cVar = ((C0144y) objL7).f2163d;
                Object objL8 = c0127p4.L();
                if (objL8 == w4) {
                    objL8 = C0103d.N(null, J.W.f1975i);
                    c0127p4.f0(objL8);
                }
                InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) objL8;
                InterfaceC0102c0 interfaceC0102c0R = C0103d.R((D2.c) this.f376g, c0127p4);
                p068s.i iVar2 = (p068s.i) this.f375f;
                boolean zG3 = c0127p4.g(iVar2);
                Object objL9 = c0127p4.L();
                if (zG3 || objL9 == w4) {
                    objL9 = new p080v.M(interfaceC0102c0, iVar2, 11);
                    c0127p4.f0(objL9);
                }
                C0103d.c(iVar2, (D2.c) objL9, c0127p4);
                V.n nVar = V.n.f3688a;
                boolean zI2 = c0127p4.i(cVar) | c0127p4.g(iVar2) | c0127p4.g(interfaceC0102c0R);
                Object objL10 = c0127p4.L();
                if (zI2 || objL10 == w4) {
                    w0 w0Var = new w0(cVar, interfaceC0102c0, (p068s.i) this.f375f, interfaceC0102c0R, null);
                    c0127p4.f0(w0Var);
                    objL10 = w0Var;
                }
                V.q qVarA = p054o0.w.a(nVar, iVar2, (D2.e) objL10);
                c0127p4.q(false);
                return qVarA;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ H(Object obj, Object obj2, int i4) {
        super(3);
        this.f374e = i4;
        this.f375f = obj;
        this.f376g = obj2;
    }
}
