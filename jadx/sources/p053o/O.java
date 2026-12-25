package p053o;

import D2.c;
import D2.e;
import E2.l;
import J.V;
import Q2.C0175t;
import Q2.InterfaceC0178w;
import Q2.X;
import Y2.a;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import p064q2.y;
import p079u2.d;
import p079u2.g;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class O extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f9200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f9201e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public P f9202f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9203g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f9204h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f9205i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ P f9206j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ i f9207k;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: D2.c */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public O(int i4, P p4, c cVar, d dVar) {
        super(2, dVar);
        this.f9205i = i4;
        this.f9206j = p4;
        this.f9207k = (i) cVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [D2.c, w2.i] */
    @Override // w2.a
    public final d create(Object obj, d dVar) {
        O o4 = new O(this.f9205i, this.f9206j, this.f9207k, dVar);
        o4.f9204h = obj;
        return o4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((O) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [D2.c] */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        P p4;
        ?? r4;
        N n4;
        a aVar;
        a aVar2;
        N n5;
        P p5;
        Throwable th;
        AtomicReference atomicReference;
        a aVar3;
        AtomicReference atomicReference2;
        p083v2.a aVar4 = p083v2.a.f12117d;
        ?? r5 = this.f9203g;
        try {
            try {
                if (r5 == 0) {
                    p064q2.a.e(obj);
                    g gVarF = ((InterfaceC0178w) this.f9204h).n().f(C0175t.f2992e);
                    l.b(gVarF);
                    N n6 = new N(this.f9205i, (X) gVarF);
                    loop2: while (true) {
                        p4 = this.f9206j;
                        AtomicReference atomicReference3 = p4.f9208a;
                        N n7 = (N) atomicReference3.get();
                        if (n7 != null) {
                            int i4 = n6.f9198a;
                            int i5 = n7.f9198a;
                            if (i4 == 0 || i5 == 0) {
                                throw null;
                            }
                            if (i4 - i5 < 0) {
                                throw new CancellationException("Current mutation had a higher priority");
                            }
                        }
                        do {
                            if (atomicReference3.compareAndSet(n7, n6)) {
                                if (n7 != null) {
                                    n7.f9199b.b(new V("Mutation interrupted", 3));
                                }
                                this.f9204h = n6;
                                Y2.c cVar = p4.f9209b;
                                this.f9200d = cVar;
                                i iVar = this.f9207k;
                                this.f9201e = iVar;
                                this.f9202f = p4;
                                this.f9203g = 1;
                                if (cVar.c(null, this) != aVar4) {
                                    r4 = iVar;
                                    n4 = n6;
                                    aVar = cVar;
                                    break loop2;
                                }
                                return aVar4;
                            }
                        } while (atomicReference3.get() == n7);
                    }
                } else {
                    if (r5 != 1) {
                        if (r5 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p5 = (P) this.f9201e;
                        a aVar5 = this.f9200d;
                        n5 = (N) this.f9204h;
                        try {
                            p064q2.a.e(obj);
                            aVar3 = aVar5;
                            atomicReference2 = p5.f9208a;
                            while (!atomicReference2.compareAndSet(n5, null) && atomicReference2.get() == n5) {
                            }
                            ((Y2.c) aVar3).e(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = p5.f9208a;
                            while (!atomicReference.compareAndSet(n5, null) && atomicReference.get() == n5) {
                            }
                            throw th;
                        }
                    }
                    P p6 = this.f9202f;
                    c cVar2 = (c) this.f9201e;
                    a aVar6 = this.f9200d;
                    n4 = (N) this.f9204h;
                    p064q2.a.e(obj);
                    p4 = p6;
                    r4 = cVar2;
                    aVar = aVar6;
                }
                this.f9204h = n4;
                this.f9200d = aVar2;
                this.f9201e = p4;
                this.f9202f = null;
                this.f9203g = 2;
                Object objInvoke = r4.invoke(this);
                if (objInvoke == aVar4) {
                    return aVar4;
                }
                p5 = p4;
                obj = objInvoke;
                n5 = n4;
                aVar3 = aVar2;
                atomicReference2 = p5.f9208a;
                while (!atomicReference2.compareAndSet(n5, null)) {
                }
                ((Y2.c) aVar3).e(null);
                return obj;
            } catch (Throwable th3) {
                n5 = n4;
                p5 = p4;
                th = th3;
                atomicReference = p5.f9208a;
                while (!atomicReference.compareAndSet(n5, null)) {
                }
                throw th;
            }
            aVar2 = aVar;
        } catch (Throwable th4) {
            ((Y2.c) r5).e(null);
            throw th4;
        }
    }
}
