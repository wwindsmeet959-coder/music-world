package p028h1;

import D2.c;
import D2.e;
import E2.l;
import Q2.AbstractC0180y;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class I extends i implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f8021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ P f8023f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p079u2.i f8024g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i f8025h;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: D2.e */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public I(P p4, p079u2.i iVar, e eVar, d dVar) {
        super(1, dVar);
        this.f8023f = p4;
        this.f8024g = iVar;
        this.f8025h = (i) eVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [D2.e, w2.i] */
    @Override // w2.a
    public final d create(d dVar) {
        return new I(this.f8023f, this.f8024g, this.f8025h, dVar);
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        return ((I) create((d) obj)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0065  */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0070  */
    /* JADX WARN: Code duplicated, block: B:32:0x0073  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v0, types: [D2.e, w2.i] */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        C0593c c0593c;
        Object obj2;
        int iHashCode;
        Object obj3;
        a aVar = a.f12117d;
        int i4 = this.f8022e;
        P p4 = this.f8023f;
        if (i4 != 0) {
            if (i4 == 1) {
                p064q2.a.e(obj);
            } else if (i4 == 2) {
                c0593c = (C0593c) this.f8021d;
                p064q2.a.e(obj);
                obj2 = c0593c.f8088b;
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                if (iHashCode == c0593c.f8089c) {
                    throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                }
                if (!l.a(c0593c.f8088b, obj)) {
                    return obj;
                }
                this.f8021d = obj;
                this.f8022e = 3;
                if (p4.i(obj, true, this) == aVar) {
                    return aVar;
                }
                obj3 = obj;
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj3 = this.f8021d;
                p064q2.a.e(obj);
            }
            return obj3;
        }
        p064q2.a.e(obj);
        this.f8022e = 1;
        obj = P.e(p4, true, this);
        if (obj == aVar) {
            return aVar;
        }
        c0593c = (C0593c) obj;
        H h4 = new H(this.f8025h, c0593c, null);
        this.f8021d = c0593c;
        this.f8022e = 2;
        obj = AbstractC0180y.y(this.f8024g, h4, this);
        if (obj == aVar) {
            return aVar;
        }
        obj2 = c0593c.f8088b;
        if (obj2 != null) {
            iHashCode = obj2.hashCode();
        } else {
            iHashCode = 0;
        }
        if (iHashCode == c0593c.f8089c) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
        }
        if (!l.a(c0593c.f8088b, obj)) {
            return obj;
        }
        this.f8021d = obj;
        this.f8022e = 3;
        if (p4.i(obj, true, this) == aVar) {
            return aVar;
        }
        obj3 = obj;
        return obj3;
    }
}
