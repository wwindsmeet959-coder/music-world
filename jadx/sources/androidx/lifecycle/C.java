package androidx.lifecycle;

import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;

/* JADX INFO: loaded from: classes.dex */
public final class C extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Y2.a f6171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p063q1.b f6172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6173f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Y2.c f6174g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p063q1.b f6175h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(Y2.c cVar, p063q1.b bVar, p079u2.d dVar) {
        super(2, dVar);
        this.f6174g = cVar;
        this.f6175h = bVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new C(this.f6174g, this.f6175h, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:9:0x0013 */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p063q1.b bVar;
        Y2.a aVar;
        Y2.a aVar2;
        Throwable th;
        Y2.a aVar3;
        p083v2.a aVar4 = p083v2.a.f12117d;
        int i4 = this.f6173f;
        try {
            if (i4 == 0) {
                p064q2.a.e(obj);
                Y2.c cVar = this.f6174g;
                this.f6171d = cVar;
                bVar = this.f6175h;
                this.f6172e = bVar;
                this.f6173f = 1;
                Object objC = cVar.c(null, this);
                aVar = cVar;
                if (objC == aVar4) {
                    return aVar4;
                }
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar2 = this.f6171d;
                    try {
                        p064q2.a.e(obj);
                        aVar3 = aVar2;
                        ((Y2.c) aVar3).e(null);
                        return p064q2.y.f10150a;
                    } catch (Throwable th2) {
                        th = th2;
                        ((Y2.c) aVar2).e(null);
                        throw th;
                    }
                }
                bVar = this.f6172e;
                Y2.a aVar5 = this.f6171d;
                p064q2.a.e(obj);
                aVar = aVar5;
            }
            B b4 = new B(bVar, null);
            this.f6171d = aVar;
            this.f6172e = null;
            this.f6173f = 2;
            if (AbstractC0180y.e(b4, this) == aVar4) {
                return aVar4;
            }
            aVar3 = aVar;
            ((Y2.c) aVar3).e(null);
            return p064q2.y.f10150a;
        } catch (Throwable th3) {
            aVar2 = aVar;
            th = th3;
            ((Y2.c) aVar2).e(null);
            throw th;
        }
    }
}
