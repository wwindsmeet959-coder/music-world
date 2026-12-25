package p090y;

import B0.i;
import D0.C0048g;
import D0.I;
import D2.c;
import E2.l;
import E2.m;
import J.C0133s0;
import J.C0136u;
import J0.C;
import J0.C0148a;
import J0.f;
import J0.w;
import androidx.compose.ui.focus.b;
import java.util.List;
import p001a0.h;
import p046m0.d;
import p064q2.y;
import p069s0.r;
import p081v0.C0873g0;
import p081v0.I0;

/* JADX INFO: loaded from: classes.dex */
public final class A extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f12251e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0914b0 f12252f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A(C0914b0 c0914b0, int i4) {
        super(1);
        this.f12251e = i4;
        this.f12252f = c0914b0;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        c cVar;
        y yVar;
        I0 i1;
        boolean z3 = false;
        y yVar2 = null;
        y yVar3 = y.f10150a;
        C0914b0 c0914b0 = this.f12252f;
        switch (this.f12251e) {
            case 0:
                r rVar = (r) obj;
                D0 d0D = c0914b0.d();
                if (d0D != null) {
                    d0D.f12290c = rVar;
                }
                return yVar3;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                c0914b0.f12410q.setValue(bool);
                return yVar3;
            case 2:
                List list = (List) obj;
                if (c0914b0.d() != null) {
                    D0 d0D2 = c0914b0.d();
                    l.b(d0D2);
                    list.add(d0D2.f12288a);
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            case 3:
                C0048g c0048g = (C0048g) obj;
                C c4 = c0914b0.f12398e;
                A a3 = c0914b0.f12413t;
                if (c4 != null) {
                    w wVarS = c0914b0.f12397d.s(p067r2.m.u(new f(), new C0148a(c0048g, 1)));
                    c4.a(null, wVarS);
                    a3.invoke(wVarS);
                    yVar2 = yVar3;
                }
                if (yVar2 == null) {
                    String str = c0048g.f655a;
                    int length = str.length();
                    a3.invoke(new w(str, 4, d.p(length, length)));
                }
                return Boolean.TRUE;
            case 4:
                int i4 = ((J0.l) obj).f2245a;
                Y y3 = c0914b0.f12411r;
                y3.getClass();
                if (J0.l.a(i4, 7)) {
                    cVar = y3.a().f12375a;
                } else if (J0.l.a(i4, 2)) {
                    cVar = y3.a().f12376b;
                } else if (J0.l.a(i4, 6)) {
                    cVar = y3.a().f12377c;
                } else if (J0.l.a(i4, 5)) {
                    cVar = y3.a().f12378d;
                } else if (J0.l.a(i4, 3)) {
                    cVar = y3.a().f12379e;
                } else if (J0.l.a(i4, 4)) {
                    cVar = y3.a().f12380f;
                } else {
                    if (!(J0.l.a(i4, 1) ? true : J0.l.a(i4, 0))) {
                        throw new IllegalStateException("invalid ImeAction");
                    }
                    cVar = null;
                }
                if (cVar != null) {
                    cVar.invoke(y3);
                    yVar = yVar3;
                } else {
                    yVar = null;
                }
                if (yVar == null) {
                    if (J0.l.a(i4, 6)) {
                        h hVar = y3.f12373c;
                        if (hVar == null) {
                            l.i("focusManager");
                            throw null;
                        }
                        ((b) hVar).d(1);
                    } else if (J0.l.a(i4, 5)) {
                        h hVar2 = y3.f12373c;
                        if (hVar2 == null) {
                            l.i("focusManager");
                            throw null;
                        }
                        ((b) hVar2).d(2);
                    } else if (J0.l.a(i4, 7) && (i1 = y3.f12371a) != null) {
                        ((C0873g0) i1).a();
                    }
                }
                return yVar3;
            default:
                w wVar = (w) obj;
                String str2 = wVar.f2271a.f655a;
                C0048g c0048g2 = c0914b0.f12403j;
                if (!l.a(str2, c0048g2 != null ? c0048g2.f655a : null)) {
                    c0914b0.f12404k.setValue(P.f12354d);
                }
                long j4 = I.f625b;
                c0914b0.f(j4);
                c0914b0.e(j4);
                c0914b0.f12412s.invoke(wVar);
                C0133s0 c0133s0 = c0914b0.f12395b;
                C0136u c0136u = c0133s0.f2099b;
                if (c0136u != null) {
                    c0136u.p(c0133s0, null);
                }
                return yVar3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(C0914b0 c0914b0, i iVar) {
        super(1);
        this.f12251e = 3;
        this.f12252f = c0914b0;
    }
}
