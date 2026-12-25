package V1;

import J.InterfaceC0102c0;
import Q2.InterfaceC0178w;

/* JADX INFO: loaded from: classes.dex */
public final class F extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f3825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f3826e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f3827f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d.i f3828g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(InterfaceC0102c0 interfaceC0102c0, InterfaceC0102c0 interfaceC0102c1, d.i iVar, p079u2.d dVar) {
        super(2, dVar);
        this.f3826e = interfaceC0102c0;
        this.f3827f = interfaceC0102c1;
        this.f3828g = iVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        F f4 = new F(this.f3826e, this.f3827f, this.f3828g, dVar);
        f4.f3825d = obj;
        return f4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        F f4 = (F) create((InterfaceC0178w) obj, (p079u2.d) obj2);
        p064q2.y yVar = p064q2.y.f10150a;
        f4.invokeSuspend(yVar);
        return yVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p064q2.a.e(obj);
        InterfaceC0102c0 interfaceC0102c0 = this.f3826e;
        boolean z3 = ((j4) interfaceC0102c0.getValue()).f4698c;
        p064q2.y yVar = p064q2.y.f10150a;
        if (z3 && ((j4) interfaceC0102c0.getValue()).f4697b.getVisualizer() && !((j4) interfaceC0102c0.getValue()).f4694U) {
            InterfaceC0102c0 interfaceC0102c1 = this.f3827f;
            if (!((Boolean) interfaceC0102c1.getValue()).booleanValue()) {
                interfaceC0102c1.setValue(Boolean.TRUE);
                try {
                    this.f3828g.o("android.permission.RECORD_AUDIO");
                } catch (Throwable th) {
                    p064q2.a.b(th);
                }
            }
        }
        return yVar;
    }
}
