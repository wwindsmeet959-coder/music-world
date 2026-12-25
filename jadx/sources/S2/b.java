package S2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f3189f;

    public /* synthetic */ b(Object obj, Object obj2, int i4) {
        this.f3187d = i4;
        this.f3188e = obj;
        this.f3189f = obj2;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        switch (this.f3187d) {
            case 0:
                V2.a.a((D2.c) this.f3188e, this.f3189f, (p079u2.i) obj3);
                break;
            default:
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Y2.c.f5331h;
                Y2.b bVar = (Y2.b) this.f3189f;
                Object obj4 = bVar.f5329e;
                Y2.c cVar = (Y2.c) this.f3188e;
                atomicReferenceFieldUpdater.set(cVar, obj4);
                cVar.e(bVar.f5329e);
                break;
        }
        return y.f10150a;
    }
}
