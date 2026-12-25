package p057p;

import D2.e;
import E2.l;
import J.V;
import Q2.C0175t;
import Q2.InterfaceC0178w;
import Q2.X;
import Y2.a;
import Y2.c;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import p064q2.y;
import p065r.C0726n;
import p065r.C0730p;
import p079u2.d;
import p079u2.g;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f9905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f9906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0730p f9907f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public m0 f9908g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9909h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f9910i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ j0 f9911j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ m0 f9912k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0726n f9913l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0730p f9914m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(j0 j0Var, m0 m0Var, C0726n c0726n, C0730p c0730p, d dVar) {
        super(2, dVar);
        this.f9911j = j0Var;
        this.f9912k = m0Var;
        this.f9913l = c0726n;
        this.f9914m = c0730p;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        l0 l0Var = new l0(this.f9911j, this.f9912k, this.f9913l, this.f9914m, dVar);
        l0Var.f9910i = obj;
        return l0Var;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((l0) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        m0 m0Var;
        C0730p c0730p;
        k0 k0Var;
        a aVar;
        e eVar;
        k0 k0Var2;
        m0 m0Var2;
        Throwable th;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        p083v2.a aVar2 = p083v2.a.f12117d;
        ?? r4 = this.f9909h;
        try {
            try {
                if (r4 == 0) {
                    p064q2.a.e(obj);
                    g gVarF = ((InterfaceC0178w) this.f9910i).n().f(C0175t.f2992e);
                    l.b(gVarF);
                    k0 k0Var3 = new k0(this.f9911j, (X) gVarF);
                    loop2: while (true) {
                        m0Var = this.f9912k;
                        AtomicReference atomicReference3 = m0Var.f9918a;
                        k0 k0Var4 = (k0) atomicReference3.get();
                        if (k0Var4 != null && k0Var3.f9900a.compareTo(k0Var4.f9900a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        do {
                            if (atomicReference3.compareAndSet(k0Var4, k0Var3)) {
                                if (k0Var4 != null) {
                                    k0Var4.f9901b.b(new V("Mutation interrupted", 5));
                                }
                                this.f9910i = k0Var3;
                                c cVar = m0Var.f9919b;
                                this.f9905d = cVar;
                                C0726n c0726n = this.f9913l;
                                this.f9906e = c0726n;
                                C0730p c0730p2 = this.f9914m;
                                this.f9907f = c0730p2;
                                this.f9908g = m0Var;
                                this.f9909h = 1;
                                if (cVar.c(null, this) != aVar2) {
                                    c0730p = c0730p2;
                                    k0Var = k0Var3;
                                    aVar = cVar;
                                    eVar = c0726n;
                                    break loop2;
                                }
                                return aVar2;
                            }
                        } while (atomicReference3.get() == k0Var4);
                    }
                } else {
                    if (r4 != 1) {
                        if (r4 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        m0Var2 = (m0) this.f9906e;
                        aVar = this.f9905d;
                        k0Var2 = (k0) this.f9910i;
                        try {
                            p064q2.a.e(obj);
                            atomicReference2 = m0Var2.f9918a;
                            while (!atomicReference2.compareAndSet(k0Var2, null) && atomicReference2.get() == k0Var2) {
                            }
                            ((c) aVar).e(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = m0Var2.f9918a;
                            while (!atomicReference.compareAndSet(k0Var2, null)) {
                            }
                            throw th;
                        }
                    }
                    m0 m0Var3 = this.f9908g;
                    c0730p = this.f9907f;
                    eVar = (e) this.f9906e;
                    a aVar3 = this.f9905d;
                    k0Var = (k0) this.f9910i;
                    p064q2.a.e(obj);
                    m0Var = m0Var3;
                    aVar = aVar3;
                }
                this.f9910i = k0Var;
                this.f9905d = aVar;
                this.f9906e = m0Var;
                this.f9907f = null;
                this.f9908g = null;
                this.f9909h = 2;
                Object objInvoke = eVar.invoke(c0730p, this);
                if (objInvoke == aVar2) {
                    return aVar2;
                }
                m0Var2 = m0Var;
                obj = objInvoke;
                k0Var2 = k0Var;
                atomicReference2 = m0Var2.f9918a;
                while (!atomicReference2.compareAndSet(k0Var2, null)) {
                }
                ((c) aVar).e(null);
                return obj;
            } catch (Throwable th3) {
                k0Var2 = k0Var;
                m0Var2 = m0Var;
                th = th3;
                atomicReference = m0Var2.f9918a;
                while (!atomicReference.compareAndSet(k0Var2, null) && atomicReference.get() == k0Var2) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            ((c) r4).e(null);
            throw th4;
        }
    }
}
