package V1;

import J.C0112h0;
import J.InterfaceC0102c0;
import Q2.InterfaceC0178w;
import com.ar.music.app.data.Track;

/* JADX INFO: loaded from: classes.dex */
public final class U1 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f4291e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Track f4292f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f4293g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0112h0 f4294h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p076u.w f4295i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U1(Track track, InterfaceC0102c0 interfaceC0102c0, C0112h0 c0112h0, p076u.w wVar, p079u2.d dVar) {
        super(2, dVar);
        this.f4292f = track;
        this.f4293g = interfaceC0102c0;
        this.f4294h = c0112h0;
        this.f4295i = wVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        U1 u4 = new U1(this.f4292f, this.f4293g, this.f4294h, this.f4295i, dVar);
        u4.f4291e = obj;
        return u4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((U1) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f4290d;
        p064q2.y yVar = p064q2.y.f10150a;
        try {
            if (i4 == 0) {
                p064q2.a.e(obj);
                InterfaceC0102c0 interfaceC0102c0 = this.f4293g;
                String str = (String) interfaceC0102c0.getValue();
                Track track = this.f4292f;
                if (!E2.l.a(str, track.getId())) {
                    interfaceC0102c0.setValue(track.getId());
                    this.f4294h.i(0L);
                    p076u.w wVar = this.f4295i;
                    this.f4290d = 1;
                    A.A a3 = p076u.w.f11087x;
                    wVar.getClass();
                    Object objB = wVar.b(p057p.j0.f9892d, new p076u.t(wVar, 0, 0, null), this);
                    if (objB != aVar) {
                        objB = yVar;
                    }
                    if (objB == aVar) {
                        return aVar;
                    }
                }
                return yVar;
            }
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        } catch (Throwable th) {
            p064q2.a.b(th);
        }
        return yVar;
    }
}
