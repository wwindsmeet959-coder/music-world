package p065r;

import A.J;
import D0.C0042a;
import D2.a;
import D2.c;
import D2.e;
import E2.t;
import p054o0.A;
import p054o0.j;
import p054o0.s;
import p064q2.y;
import p079u2.d;
import w2.h;

/* JADX INFO: loaded from: classes.dex */
public final class C extends h implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public t f10198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f10200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f10201h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e f10202i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ a f10203j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ a f10204k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(c cVar, e eVar, a aVar, a aVar2, d dVar) {
        super(2, dVar);
        this.f10201h = cVar;
        this.f10202i = eVar;
        this.f10203j = aVar;
        this.f10204k = aVar2;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        C c4 = new C(this.f10201h, this.f10202i, this.f10203j, this.f10204k, dVar);
        c4.f10200g = obj;
        return c4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C) create((A) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Code duplicated, block: B:24:0x0097 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a6  */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        A a3;
        A a4;
        t tVar;
        s sVar;
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f10199f;
        if (i4 != 0) {
            if (i4 == 1) {
                a3 = (A) this.f10200g;
                p064q2.a.e(obj);
            } else {
                if (i4 == 2) {
                    tVar = this.f10198e;
                    a4 = (A) this.f10200g;
                    p064q2.a.e(obj);
                    sVar = (s) obj;
                    if (sVar != null) {
                        this.f10201h.invoke(new p005b0.c(sVar.f9490c));
                        Float f4 = new Float(tVar.f878d);
                        e eVar = this.f10202i;
                        eVar.invoke(sVar, f4);
                        J j4 = new J(25, eVar);
                        this.f10200g = null;
                        this.f10198e = null;
                        this.f10199f = 3;
                        obj = F.e(a4, sVar.f9488a, j4, this);
                        if (obj == aVar) {
                            return aVar;
                        }
                    }
                    return y.f10150a;
                }
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p064q2.a.e(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                this.f10203j.a();
            } else {
                this.f10204k.a();
            }
            return y.f10150a;
        }
        p064q2.a.e(obj);
        A a5 = (A) this.f10200g;
        this.f10200g = a5;
        this.f10199f = 1;
        Object objB = V0.b(a5, (3 & 1) != 0, j.f9474e, this);
        if (objB == aVar) {
            return aVar;
        }
        a3 = a5;
        obj = objB;
        s sVar2 = (s) obj;
        t tVar2 = new t();
        long j5 = sVar2.f9488a;
        C0042a c0042a = new C0042a(6, tVar2);
        this.f10200g = a3;
        this.f10198e = tVar2;
        this.f10199f = 2;
        obj = F.b(a3, j5, sVar2.f9496i, c0042a, this);
        if (obj == aVar) {
            return aVar;
        }
        a4 = a3;
        tVar = tVar2;
        sVar = (s) obj;
        if (sVar != null) {
            this.f10201h.invoke(new p005b0.c(sVar.f9490c));
            Float f5 = new Float(tVar.f878d);
            e eVar2 = this.f10202i;
            eVar2.invoke(sVar, f5);
            J j6 = new J(25, eVar2);
            this.f10200g = null;
            this.f10198e = null;
            this.f10199f = 3;
            obj = F.e(a4, sVar.f9488a, j6, this);
            if (obj == aVar) {
                return aVar;
            }
            if (((Boolean) obj).booleanValue()) {
                this.f10203j.a();
            } else {
                this.f10204k.a();
            }
        }
        return y.f10150a;
    }
}
