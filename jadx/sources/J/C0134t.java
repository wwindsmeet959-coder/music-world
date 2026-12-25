package J;

import android.os.Trace;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p077u0.AbstractC0807f;
import p077u0.C0804c;
import p077u0.C0820t;
import p077u0.C0825y;
import p077u0.InterfaceC0823w;

/* JADX INFO: renamed from: J.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0134t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f2109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f2110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f2111g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f2112h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f2113i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0134t(p077u0.D d4) {
        this.f2105a = 1;
        this.f2106b = d4;
        C0820t c0820t = new C0820t(d4);
        this.f2107c = c0820t;
        this.f2108d = c0820t;
        p077u0.n0 n0Var = c0820t.f11372M;
        this.f2109e = n0Var;
        this.f2110f = n0Var;
    }

    public static final void a(C0134t c0134t, V.p pVar, p077u0.Z z3) {
        c0134t.getClass();
        for (V.p pVar2 = pVar.f3693h; pVar2 != null; pVar2 = pVar2.f3693h) {
            if (pVar2 == p077u0.W.f11263a) {
                p077u0.D dS = ((p077u0.D) c0134t.f2106b).s();
                z3.f11292q = dS != null ? (C0820t) dS.f11148y.f2107c : null;
                c0134t.f2108d = z3;
                return;
            } else {
                if ((pVar2.f3691f & 2) != 0) {
                    return;
                }
                pVar2.H0(z3);
            }
        }
    }

    public static V.p b(V.o oVar, V.p pVar) {
        V.p pVarF;
        if (oVar instanceof p077u0.S) {
            pVarF = ((p077u0.S) oVar).f();
            pVarF.f3691f = p077u0.a0.g(pVarF);
        } else {
            C0804c c0804c = new C0804c();
            c0804c.f3691f = p077u0.a0.e(oVar);
            c0804c.f11305q = oVar;
            c0804c.f11307s = new HashSet();
            pVarF = c0804c;
        }
        if (pVarF.f3701p) {
            p013d1.r.r("A ModifierNodeElement cannot return an already attached node from create() ");
            throw null;
        }
        pVarF.f3697l = true;
        V.p pVar2 = pVar.f3694i;
        if (pVar2 != null) {
            pVar2.f3693h = pVarF;
            pVarF.f3694i = pVar2;
        }
        pVar.f3694i = pVarF;
        pVarF.f3693h = pVar;
        return pVarF;
    }

    public static V.p c(V.p pVar) {
        boolean z3 = pVar.f3701p;
        if (z3) {
            p041l.x xVar = p077u0.a0.f11302a;
            if (!z3) {
                p013d1.r.r("autoInvalidateRemovedNode called on unattached node");
                throw null;
            }
            p077u0.a0.b(pVar, -1, 2);
            pVar.F0();
            pVar.z0();
        }
        V.p pVar2 = pVar.f3694i;
        V.p pVar3 = pVar.f3693h;
        if (pVar2 != null) {
            pVar2.f3693h = pVar3;
            pVar.f3694i = null;
        }
        if (pVar3 != null) {
            pVar3.f3694i = pVar2;
            pVar.f3693h = null;
        }
        E2.l.b(pVar3);
        return pVar3;
    }

    public static void l(V.o oVar, V.o oVar2, V.p pVar) {
        if ((oVar instanceof p077u0.S) && (oVar2 instanceof p077u0.S)) {
            p077u0.V v4 = p077u0.W.f11263a;
            E2.l.c("null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe", pVar);
            ((p077u0.S) oVar2).g(pVar);
            if (pVar.f3701p) {
                p077u0.a0.d(pVar);
                return;
            } else {
                pVar.f3698m = true;
                return;
            }
        }
        if (!(pVar instanceof C0804c)) {
            throw new IllegalStateException("Unknown Modifier.Node type");
        }
        C0804c c0804c = (C0804c) pVar;
        if (c0804c.f3701p) {
            c0804c.J0();
        }
        c0804c.f11305q = oVar2;
        c0804c.f3691f = p077u0.a0.e(oVar2);
        if (c0804c.f3701p) {
            c0804c.I0(false);
        }
        if (pVar.f3701p) {
            p077u0.a0.d(pVar);
        } else {
            pVar.f3698m = true;
        }
    }

    public void d() {
        p041l.C c4 = (p041l.C) this.f2106b;
        if (c4.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = c4.iterator();
            while (((M2.k) ((M2.h) it).f2543e).hasNext()) {
                A0 a3 = (A0) ((M2.k) ((M2.h) it).f2543e).next();
                ((M2.h) it).remove();
                a3.c();
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:6:0x0022 */
    public void e() {
        g(Integer.MIN_VALUE);
        ArrayList arrayList = (ArrayList) this.f2108d;
        boolean zIsEmpty = arrayList.isEmpty();
        p041l.C c4 = (p041l.C) this.f2106b;
        if (!zIsEmpty) {
            Trace.beginSection("Compose:onForgotten");
            try {
                p041l.D d4 = (p041l.D) this.f2111g;
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (-1 >= size) {
                        break;
                    }
                    Object obj = arrayList.get(size);
                    if (obj instanceof A0) {
                        c4.remove(obj);
                        ((A0) obj).d();
                    }
                    if (obj instanceof InterfaceC0115j) {
                        if (d4 == null || !d4.c(obj)) {
                            ((InterfaceC0115j) obj).c();
                        } else {
                            ((InterfaceC0115j) obj).b();
                        }
                    }
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        ArrayList arrayList2 = (ArrayList) this.f2107c;
        if (arrayList2.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:onRemembered");
        try {
            int size2 = arrayList2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                A0 a3 = (A0) arrayList2.get(i4);
                c4.remove(a3);
                a3.a();
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public boolean f(int i4) {
        return (i4 & ((V.p) this.f2110f).f3692g) != 0;
    }

    public void g(int i4) {
        ArrayList arrayList = (ArrayList) this.f2110f;
        if (arrayList.isEmpty()) {
            return;
        }
        int i5 = 0;
        ArrayList arrayListV = null;
        int i6 = 0;
        p041l.r rVar = null;
        p041l.r rVar2 = null;
        while (true) {
            p041l.r rVar3 = (p041l.r) this.f2113i;
            if (i6 >= rVar3.f8777b) {
                break;
            }
            if (i4 <= rVar3.c(i6)) {
                Object objRemove = arrayList.remove(i6);
                int iD = rVar3.d(i6);
                int iD2 = ((p041l.r) this.f2112h).d(i6);
                if (arrayListV == null) {
                    arrayListV = p067r2.m.v(objRemove);
                    rVar2 = new p041l.r();
                    rVar2.a(iD);
                    rVar = new p041l.r();
                    rVar.a(iD2);
                } else {
                    E2.l.c("null cannot be cast to non-null type androidx.collection.MutableIntList", rVar);
                    E2.l.c("null cannot be cast to non-null type androidx.collection.MutableIntList", rVar2);
                    arrayListV.add(objRemove);
                    rVar2.a(iD);
                    rVar.a(iD2);
                }
            } else {
                i6++;
            }
        }
        if (arrayListV != null) {
            E2.l.c("null cannot be cast to non-null type androidx.collection.MutableIntList", rVar);
            E2.l.c("null cannot be cast to non-null type androidx.collection.MutableIntList", rVar2);
            int size = arrayListV.size() - 1;
            while (i5 < size) {
                int i7 = i5 + 1;
                int size2 = arrayListV.size();
                for (int i8 = i7; i8 < size2; i8++) {
                    int iC = rVar2.c(i5);
                    int iC2 = rVar2.c(i8);
                    if (iC < iC2 || (iC2 == iC && rVar.c(i5) < rVar.c(i8))) {
                        Object obj = arrayListV.get(i5);
                        arrayListV.set(i5, arrayListV.get(i8));
                        arrayListV.set(i8, obj);
                        int iC3 = rVar.c(i5);
                        rVar.e(i5, rVar.c(i8));
                        rVar.e(i8, iC3);
                        int iC4 = rVar2.c(i5);
                        rVar2.e(i5, rVar2.c(i8));
                        rVar2.e(i8, iC4);
                    }
                }
                i5 = i7;
            }
            ((ArrayList) this.f2108d).addAll(arrayListV);
        }
    }

    public void h(int i4, int i5, int i6, Object obj) {
        g(i4);
        if (i6 < 0 || i6 >= i4) {
            ((ArrayList) this.f2108d).add(obj);
            return;
        }
        ((ArrayList) this.f2110f).add(obj);
        ((p041l.r) this.f2112h).a(i5);
        ((p041l.r) this.f2113i).a(i6);
    }

    public void i() {
        for (V.p pVar = (V.p) this.f2110f; pVar != null; pVar = pVar.f3694i) {
            pVar.E0();
            if (pVar.f3697l) {
                p077u0.a0.a(pVar);
            }
            if (pVar.f3698m) {
                p077u0.a0.d(pVar);
            }
            pVar.f3697l = false;
            pVar.f3698m = false;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v13 ??, still in use, count: 1, list:
          (r11v13 ?? I:java.lang.Object) from 0x0020: IPUT (r11v13 ?? I:java.lang.Object), (r29v0 'this' ?? I:J.t A[IMMUTABLE_TYPE, THIS]) J.t.i java.lang.Object
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public void j(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v13 ??, still in use, count: 1, list:
          (r11v13 ?? I:java.lang.Object) from 0x0020: IPUT (r11v13 ?? I:java.lang.Object), (r29v0 'this' ?? I:J.t A[IMMUTABLE_TYPE, THIS]) J.t.i java.lang.Object
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r30v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    public void k() {
        p077u0.D d4;
        C0825y c0825y;
        p077u0.e0 e0Var;
        V.p pVar = ((p077u0.n0) this.f2109e).f3693h;
        p077u0.Z z3 = (C0820t) this.f2107c;
        while (true) {
            d4 = (p077u0.D) this.f2106b;
            if (pVar == null) {
                break;
            }
            InterfaceC0823w interfaceC0823wG = AbstractC0807f.g(pVar);
            if (interfaceC0823wG != null) {
                p077u0.Z z4 = pVar.f3696k;
                if (z4 != null) {
                    c0825y = (C0825y) z4;
                    InterfaceC0823w interfaceC0823w = c0825y.f11385M;
                    c0825y.s1(interfaceC0823wG);
                    if (interfaceC0823w != pVar && (e0Var = c0825y.f11289G) != null) {
                        e0Var.invalidate();
                    }
                } else {
                    c0825y = new C0825y(d4, interfaceC0823wG);
                    pVar.H0(c0825y);
                }
                z3.f11292q = c0825y;
                c0825y.f11291p = z3;
                z3 = c0825y;
            } else {
                pVar.H0(z3);
            }
            pVar = pVar.f3693h;
        }
        p077u0.D dS = d4.s();
        z3.f11292q = dS != null ? (C0820t) dS.f11148y.f2107c : null;
        this.f2108d = z3;
    }

    public String toString() {
        switch (this.f2105a) {
            case 1:
                StringBuilder sb = new StringBuilder("[");
                V.p pVar = (V.p) this.f2110f;
                p077u0.n0 n0Var = (p077u0.n0) this.f2109e;
                if (pVar == n0Var) {
                    sb.append("]");
                } else {
                    while (pVar != null && pVar != n0Var) {
                        sb.append(String.valueOf(pVar));
                        if (pVar.f3694i == n0Var) {
                            sb.append("]");
                        } else {
                            sb.append(",");
                            pVar = pVar.f3694i;
                        }
                    }
                }
                String string = sb.toString();
                E2.l.d("StringBuilder().apply(builderAction).toString()", string);
                return string;
            default:
                return super.toString();
        }
    }

    public C0134t(p041l.C c4) {
        this.f2105a = 0;
        this.f2106b = c4;
        this.f2107c = new ArrayList();
        this.f2108d = new ArrayList();
        this.f2109e = new ArrayList();
        this.f2110f = new ArrayList();
        this.f2112h = new p041l.r();
        this.f2113i = new p041l.r();
    }
}
