package p080v;

import A.H;
import A.K;
import C.X;
import D2.c;
import E2.m;
import J.C;
import J.C0120l0;
import J.InterfaceC0102c0;
import J0.p;
import L.d;
import P0.h;
import R.a;
import android.content.Context;
import android.view.Choreographer;
import android.view.InputDevice;
import android.view.KeyEvent;
import androidx.lifecycle.EnumC0421o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import p018f.b;
import p053o.J;
import p064q2.i;
import p064q2.y;
import p081v0.C0873g0;
import p081v0.C0882l;
import p081v0.C0893q0;
import p081v0.I0;
import p081v0.N;
import p081v0.Q;
import p081v0.V;
import p081v0.i1;
import p081v0.j1;
import p090y.C0914b0;
import p090y.C0918d0;
import p090y.P;

/* JADX INFO: loaded from: classes.dex */
public final class M extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f11564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f11565g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ M(Object obj, Object obj2, int i4) {
        super(1);
        this.f11563e = i4;
        this.f11564f = obj;
        this.f11565g = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0168  */
    @Override // D2.c
    public final Object invoke(Object obj) {
        K k4;
        boolean z3;
        switch (this.f11563e) {
            case 0:
                N n4 = (N) this.f11564f;
                LinkedHashSet linkedHashSet = n4.f11568c;
                Object obj2 = this.f11565g;
                linkedHashSet.remove(obj2);
                return new J(n4, obj2, 5);
            case 1:
                Context context = (Context) this.f11564f;
                Context applicationContext = context.getApplicationContext();
                p081v0.M m4 = (p081v0.M) this.f11565g;
                applicationContext.registerComponentCallbacks(m4);
                return new J(context, m4, 6);
            case 2:
                Context context2 = (Context) this.f11564f;
                Context applicationContext2 = context2.getApplicationContext();
                N n5 = (N) this.f11565g;
                applicationContext2.registerComponentCallbacks(n5);
                return new J(context2, n5, 7);
            case 3:
                return new C0893q0((H) this.f11564f, new p057p.K(10, (Q) this.f11565g));
            case 4:
                C0893q0 c0893q0 = (C0893q0) this.f11564f;
                synchronized (c0893q0.f11994c) {
                    try {
                        c0893q0.f11996e = true;
                        d dVar = c0893q0.f11995d;
                        int i4 = dVar.f2478f;
                        if (i4 > 0) {
                            Object[] objArr = dVar.f2476d;
                            int i5 = 0;
                            do {
                                p pVar = (p) ((WeakReference) objArr[i5]).get();
                                if (pVar != null && (k4 = pVar.f2256b) != null) {
                                    pVar.a(k4);
                                    pVar.f2256b = null;
                                }
                                i5++;
                            } while (i5 < i4);
                        }
                        c0893q0.f11995d.h();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ((Q) this.f11565g).f11817e.f2274a.h();
                return y.f10150a;
            case 5:
                V v4 = (V) this.f11564f;
                C c4 = (C) this.f11565g;
                synchronized (v4.f11833h) {
                    v4.f11835j.remove(c4);
                }
                return y.f10150a;
            case 6:
                ((Choreographer) ((C0120l0) this.f11564f).f2026e).removeFrameCallback((C) this.f11565g);
                return y.f10150a;
            case 7:
                C0882l c0882l = (C0882l) obj;
                j1 j1Var = (j1) this.f11564f;
                if (!j1Var.f11941f) {
                    androidx.lifecycle.N nA = c0882l.f11949a.a();
                    a aVar = (a) this.f11565g;
                    j1Var.f11943h = aVar;
                    if (j1Var.f11942g == null) {
                        j1Var.f11942g = nA;
                        nA.a(j1Var);
                    } else if (nA.f().compareTo(EnumC0421o.f6249f) >= 0) {
                        j1Var.f11940e.j(new a(-2000640158, true, new i1(j1Var, aVar, 1)));
                    }
                }
                return y.f10150a;
            case 8:
                KeyEvent keyEvent = ((p046m0.c) obj).f8943a;
                if (((C0914b0) this.f11564f).a() == P.f12355e && keyEvent.getKeyCode() == 4) {
                    z3 = true;
                    if (b.f(p046m0.d.X(keyEvent), 1)) {
                        ((X) this.f11565g).e(null);
                    } else {
                        z3 = false;
                    }
                } else {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            case 9:
                p069s0.P p4 = (p069s0.P) obj;
                ArrayList arrayListL = p090y.X.l((List) this.f11564f, ((C0918d0) this.f11565g).f12425a);
                if (arrayListL != null) {
                    int size = arrayListL.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        i iVar = (i) arrayListL.get(i6);
                        p069s0.Q q4 = (p069s0.Q) iVar.f10128d;
                        D2.a aVar2 = (D2.a) iVar.f10129e;
                        p069s0.P.e(p4, q4, aVar2 != null ? ((h) aVar2.a()).f2764a : 0L);
                    }
                }
                return y.f10150a;
            case 10:
                KeyEvent keyEvent2 = ((p046m0.c) obj).f8943a;
                InputDevice device = keyEvent2.getDevice();
                boolean zD = false;
                if (device != null && device.supportsSource(513) && !device.isVirtual() && b.f(p046m0.d.X(keyEvent2), 2) && keyEvent2.getSource() != 257) {
                    boolean zK = p090y.X.k(keyEvent2, 19);
                    p001a0.h hVar = (p001a0.h) this.f11564f;
                    if (zK) {
                        zD = ((androidx.compose.ui.focus.b) hVar).d(5);
                    } else if (p090y.X.k(keyEvent2, 20)) {
                        zD = ((androidx.compose.ui.focus.b) hVar).d(6);
                    } else if (p090y.X.k(keyEvent2, 21)) {
                        zD = ((androidx.compose.ui.focus.b) hVar).d(3);
                    } else if (p090y.X.k(keyEvent2, 22)) {
                        zD = ((androidx.compose.ui.focus.b) hVar).d(4);
                    } else if (p090y.X.k(keyEvent2, 23)) {
                        I0 i1 = ((C0914b0) this.f11565g).f12396c;
                        if (i1 != null) {
                            ((C0873g0) i1).b();
                        }
                        zD = true;
                    }
                }
                return Boolean.valueOf(zD);
            case 11:
                return new J((InterfaceC0102c0) this.f11564f, (p068s.i) this.f11565g, 8);
            default:
                p069s0.P p5 = (p069s0.P) obj;
                ArrayList arrayList = (ArrayList) this.f11564f;
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        i iVar2 = (i) arrayList.get(i7);
                        p069s0.P.e(p5, (p069s0.Q) iVar2.f10128d, ((h) iVar2.f10129e).f2764a);
                    }
                }
                ArrayList arrayList2 = (ArrayList) this.f11565g;
                if (arrayList2 != null) {
                    int size3 = arrayList2.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        i iVar3 = (i) arrayList2.get(i8);
                        p069s0.Q q5 = (p069s0.Q) iVar3.f10128d;
                        D2.a aVar3 = (D2.a) iVar3.f10129e;
                        p069s0.P.e(p5, q5, aVar3 != null ? ((h) aVar3.a()).f2764a : 0L);
                    }
                }
                return y.f10150a;
        }
    }
}
