package androidx.room;

import Q2.AbstractC0180y;
import T2.InterfaceC0193g;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class e extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f6999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f7000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String[] f7001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Callable f7002h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(v vVar, String[] strArr, Callable callable, p079u2.d dVar) {
        super(2, dVar);
        this.f7000f = vVar;
        this.f7001g = strArr;
        this.f7002h = callable;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        e eVar = new e(this.f7000f, this.f7001g, this.f7002h, dVar);
        eVar.f6999e = obj;
        return eVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create((InterfaceC0193g) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f6998d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            InterfaceC0193g interfaceC0193g = (InterfaceC0193g) this.f6999e;
            Callable callable = this.f7002h;
            d dVar = new d(this.f7000f, interfaceC0193g, this.f7001g, callable, null);
            this.f6998d = 1;
            if (AbstractC0180y.e(dVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return p064q2.y.f10150a;
    }
}
