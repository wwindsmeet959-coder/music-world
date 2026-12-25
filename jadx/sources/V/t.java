package V;

import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import Q2.X;
import java.util.concurrent.atomic.AtomicReference;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class t extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f3705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ E2.m f3706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f3707g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w2.i f3708h;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: D2.c */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: D2.e */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public t(D2.c cVar, AtomicReference atomicReference, D2.e eVar, p079u2.d dVar) {
        super(2, dVar);
        this.f3706f = (E2.m) cVar;
        this.f3707g = atomicReference;
        this.f3708h = (w2.i) eVar;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [D2.e, w2.i] */
    /* JADX WARN: Type inference failed for: r3v0, types: [D2.c, E2.m] */
    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        t tVar = new t(this.f3706f, this.f3707g, this.f3708h, dVar);
        tVar.f3705e = obj;
        return tVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((t) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [D2.c, E2.m] */
    /* JADX WARN: Type inference failed for: r9v9, types: [D2.e, w2.i] */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        s sVar;
        s sVar2;
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f3704d;
        AtomicReference atomicReference = this.f3707g;
        try {
            if (i4 == 0) {
                p064q2.a.e(obj);
                InterfaceC0178w interfaceC0178w = (InterfaceC0178w) this.f3705e;
                sVar = new s(AbstractC0180y.j(interfaceC0178w.n()), this.f3706f.invoke(interfaceC0178w));
                s sVar3 = (s) atomicReference.getAndSet(sVar);
                if (sVar3 != null) {
                    X x3 = sVar3.f3702a;
                    this.f3705e = sVar;
                    this.f3704d = 1;
                    if (AbstractC0180y.d(x3, this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sVar2 = (s) this.f3705e;
                    try {
                        p064q2.a.e(obj);
                        while (!atomicReference.compareAndSet(sVar2, null) && atomicReference.get() == sVar2) {
                        }
                        return obj;
                    } catch (Throwable th) {
                        th = th;
                        while (!atomicReference.compareAndSet(sVar2, null)) {
                        }
                        throw th;
                    }
                }
                sVar = (s) this.f3705e;
                p064q2.a.e(obj);
            }
            ?? r9 = this.f3708h;
            Object obj2 = sVar.f3703b;
            this.f3705e = sVar;
            this.f3704d = 2;
            obj = r9.invoke(obj2, this);
            if (obj == aVar) {
                return aVar;
            }
            sVar2 = sVar;
            while (!atomicReference.compareAndSet(sVar2, null)) {
            }
            return obj;
        } catch (Throwable th2) {
            th = th2;
            sVar2 = sVar;
            while (!atomicReference.compareAndSet(sVar2, null) && atomicReference.get() == sVar2) {
            }
            throw th;
        }
    }
}
