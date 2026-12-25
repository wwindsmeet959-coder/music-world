package androidx.compose.foundation.gestures;

import E2.t;
import V.q;
import p057p.j0;
import p057p.q0;
import p065r.C0701a0;
import p065r.C0703b0;
import p065r.C0705c0;
import p065r.C0707d0;
import p065r.C0724m;
import p065r.C0744w0;
import p065r.InterfaceC0706d;
import p065r.InterfaceC0729o0;
import p065r.T;
import p065r.Z;
import p068s.i;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0701a0 f5739a = new C0701a0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Z f5740b = new Z();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0703b0 f5741c = new C0703b0();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(C0744w0 c0744w0, long j4, c cVar) {
        C0705c0 c0705c0;
        t tVar;
        if (cVar instanceof C0705c0) {
            c0705c0 = (C0705c0) cVar;
            int i4 = c0705c0.f10371g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0705c0.f10371g = i4 - Integer.MIN_VALUE;
            } else {
                c0705c0 = new C0705c0(cVar);
            }
        } else {
            c0705c0 = new C0705c0(cVar);
        }
        Object obj = c0705c0.f10370f;
        p083v2.a aVar = p083v2.a.f12117d;
        int i5 = c0705c0.f10371g;
        if (i5 == 0) {
            p064q2.a.e(obj);
            tVar = new t();
            j0 j0Var = j0.f9892d;
            C0707d0 c0707d0 = new C0707d0(c0744w0, j4, tVar, null);
            c0705c0.f10368d = c0744w0;
            c0705c0.f10369e = tVar;
            c0705c0.f10371g = 1;
            if (c0744w0.e(j0Var, c0707d0, c0705c0) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            t tVar2 = c0705c0.f10369e;
            C0744w0 c0744w1 = c0705c0.f10368d;
            p064q2.a.e(obj);
            tVar = tVar2;
            c0744w0 = c0744w1;
        }
        return new p005b0.c(c0744w0.g(tVar.f878d));
    }

    public static final q b(q qVar, InterfaceC0729o0 interfaceC0729o0, T t4, q0 q0Var, boolean z3, boolean z4, C0724m c0724m, i iVar, InterfaceC0706d interfaceC0706d) {
        return qVar.c(new ScrollableElement(q0Var, interfaceC0706d, c0724m, t4, interfaceC0729o0, iVar, z3, z4));
    }
}
