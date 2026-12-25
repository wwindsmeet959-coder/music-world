package p028h1;

import A.A;
import D2.e;
import E2.s;
import G1.p;
import Q2.AbstractC0180y;
import T2.C0190d;
import T2.InterfaceC0193g;
import T2.T;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: h1.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0614y extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0593c f8161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f8163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ P f8164g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0614y(P p4, d dVar) {
        super(2, dVar);
        this.f8164g = p4;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C0614y c0614y = new C0614y(this.f8164g, dVar);
        c0614y.f8163f = obj;
        return c0614y;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0614y) create((InterfaceC0193g) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009b  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00bf  */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC0193g interfaceC0193g;
        a0 a0Var;
        A a3;
        C0612w c0612w;
        Object objCollect;
        a aVar = a.f12117d;
        int i4 = this.f8162e;
        y yVar = y.f10150a;
        P p4 = this.f8164g;
        if (i4 != 0) {
            if (i4 == 1) {
                InterfaceC0193g interfaceC0193g2 = (InterfaceC0193g) this.f8163f;
                p064q2.a.e(obj);
                interfaceC0193g = interfaceC0193g2;
            } else if (i4 == 2) {
                a0Var = this.f8161d;
                interfaceC0193g = (InterfaceC0193g) this.f8163f;
                p064q2.a.e(obj);
                a3 = new A(p4.f8053g.f1362e, new C0611v(2, null), 12);
                c0612w = new C0612w(a0Var, null);
                this.f8163f = null;
                this.f8161d = null;
                this.f8162e = 3;
                if (!(interfaceC0193g instanceof T)) {
                    throw ((T) interfaceC0193g).f3454d;
                }
                objCollect = a3.collect(new C0190d(new s(), new p(interfaceC0193g, 2), c0612w), this);
                if (objCollect != aVar) {
                    objCollect = yVar;
                }
                if (objCollect != aVar) {
                    objCollect = yVar;
                }
                if (objCollect != aVar) {
                    objCollect = yVar;
                }
                if (objCollect == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p064q2.a.e(obj);
            }
            return yVar;
        }
        p064q2.a.e(obj);
        InterfaceC0193g interfaceC0193g3 = (InterfaceC0193g) this.f8163f;
        this.f8163f = interfaceC0193g3;
        this.f8162e = 1;
        Object objY = AbstractC0180y.y(p4.f8049c.n(), new G(p4, null), this);
        if (objY == aVar) {
            return aVar;
        }
        interfaceC0193g = interfaceC0193g3;
        obj = objY;
        a0Var = (a0) obj;
        if (a0Var instanceof C0593c) {
            Object obj2 = ((C0593c) a0Var).f8088b;
            this.f8163f = interfaceC0193g;
            this.f8161d = (C0593c) a0Var;
            this.f8162e = 2;
            if (interfaceC0193g.emit(obj2, this) == aVar) {
                return aVar;
            }
        } else {
            if (a0Var instanceof c0) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
            }
            if (a0Var instanceof T) {
                throw ((T) a0Var).f8063b;
            }
            if (a0Var instanceof Q) {
                return yVar;
            }
        }
        a3 = new A(p4.f8053g.f1362e, new C0611v(2, null), 12);
        c0612w = new C0612w(a0Var, null);
        this.f8163f = null;
        this.f8161d = null;
        this.f8162e = 3;
        if (!(interfaceC0193g instanceof T)) {
            throw ((T) interfaceC0193g).f3454d;
        }
        objCollect = a3.collect(new C0190d(new s(), new p(interfaceC0193g, 2), c0612w), this);
        if (objCollect != aVar) {
            objCollect = yVar;
        }
        if (objCollect != aVar) {
            objCollect = yVar;
        }
        if (objCollect != aVar) {
            objCollect = yVar;
        }
        if (objCollect == aVar) {
            return aVar;
        }
        return yVar;
    }
}
