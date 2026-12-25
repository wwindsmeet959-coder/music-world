package p028h1;

import D2.e;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class E extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f8006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ boolean f8008f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ P f8009g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f8010h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(P p4, int i4, d dVar) {
        super(2, dVar);
        this.f8009g = p4;
        this.f8010h = i4;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        E e4 = new E(this.f8009g, this.f8010h, dVar);
        e4.f8008f = ((Boolean) obj).booleanValue();
        return e4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((E) create(bool, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        boolean z3;
        Object obj2;
        int iIntValue;
        int iHashCode;
        a aVar = a.f12117d;
        int i4 = this.f8007e;
        P p4 = this.f8009g;
        if (i4 != 0) {
            if (i4 == 1) {
                z3 = this.f8008f;
                p064q2.a.e(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f8006d;
                p064q2.a.e(obj);
            }
            iIntValue = ((Number) obj).intValue();
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            return new C0593c(obj2, iHashCode, iIntValue);
        }
        p064q2.a.e(obj);
        z3 = this.f8008f;
        this.f8008f = z3;
        this.f8007e = 1;
        obj = p4.h(this);
        if (obj == aVar) {
            return aVar;
        }
        if (z3) {
            Z zF = p4.f();
            this.f8006d = obj;
            this.f8007e = 2;
            Integer numA = zF.a();
            if (numA == aVar) {
                return aVar;
            }
            obj2 = obj;
            obj = numA;
            iIntValue = ((Number) obj).intValue();
        } else {
            obj2 = obj;
            iIntValue = this.f8010h;
        }
        if (obj2 != null) {
            iHashCode = obj2.hashCode();
        } else {
            iHashCode = 0;
        }
        return new C0593c(obj2, iHashCode, iIntValue);
    }
}
