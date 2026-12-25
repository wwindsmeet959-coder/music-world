package p028h1;

import D2.e;
import E2.u;
import G1.q;
import java.util.concurrent.atomic.AtomicInteger;
import p035j1.k;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class O extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u f8040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f8042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u f8043g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ P f8044h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f8045i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f8046j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(u uVar, P p4, Object obj, boolean z3, d dVar) {
        super(2, dVar);
        this.f8043g = uVar;
        this.f8044h = p4;
        this.f8045i = obj;
        this.f8046j = z3;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        O o4 = new O(this.f8043g, this.f8044h, this.f8045i, this.f8046j, dVar);
        o4.f8042f = obj;
        return o4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((O) create((k) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0069  */
    /* JADX WARN: Code duplicated, block: B:21:0x006f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0074  */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        u uVar;
        k kVar;
        int iHashCode;
        a aVar = a.f12117d;
        int i4 = this.f8041e;
        u uVar2 = this.f8043g;
        Object obj2 = this.f8045i;
        P p4 = this.f8044h;
        if (i4 != 0) {
            if (i4 == 1) {
                uVar = this.f8040d;
                kVar = (k) this.f8042f;
                p064q2.a.e(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p064q2.a.e(obj);
            }
            if (this.f8046j) {
                q qVar = p4.f8053g;
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                qVar.b(new C0593c(obj2, iHashCode, uVar2.f879d));
            }
            return y.f10150a;
        }
        p064q2.a.e(obj);
        k kVar2 = (k) this.f8042f;
        Z zF = p4.f();
        this.f8042f = kVar2;
        this.f8040d = uVar2;
        this.f8041e = 1;
        Integer num = new Integer(((AtomicInteger) zF.f8083b.f30e).incrementAndGet());
        if (num == aVar) {
            return aVar;
        }
        uVar = uVar2;
        kVar = kVar2;
        obj = num;
        uVar.f879d = ((Number) obj).intValue();
        this.f8042f = null;
        this.f8040d = null;
        this.f8041e = 2;
        if (kVar.b(obj2, this) == aVar) {
            return aVar;
        }
        if (this.f8046j) {
            q qVar2 = p4.f8053g;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            qVar2.b(new C0593c(obj2, iHashCode, uVar2.f879d));
        }
        return y.f10150a;
    }
}
