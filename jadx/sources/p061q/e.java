package p061q;

import A.J;
import p016e1.f;
import p054o0.A;
import p054o0.j;
import p054o0.s;
import p064q2.y;
import p065r.V0;
import p079u2.d;
import p083v2.a;
import w2.h;

/* JADX INFO: loaded from: classes.dex */
public final class e extends h implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f10073f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ J f10074g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(J j4, d dVar) {
        super(2, dVar);
        this.f10074g = j4;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        e eVar = new e(this.f10074g, dVar);
        eVar.f10073f = obj;
        return eVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create((A) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005c  */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        A a3;
        s sVar;
        a aVar = a.f12117d;
        int i4 = this.f10072e;
        if (i4 != 0) {
            if (i4 == 1) {
                a3 = (A) this.f10073f;
                p064q2.a.e(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p064q2.a.e(obj);
            }
            sVar = (s) obj;
            if (sVar != null) {
                sVar.a();
            }
            return y.f10150a;
        }
        p064q2.a.e(obj);
        a3 = (A) this.f10073f;
        this.f10073f = a3;
        this.f10072e = 1;
        obj = f.d(a3, this);
        if (obj == aVar) {
            return aVar;
        }
        s sVar2 = (s) obj;
        sVar2.a();
        J j4 = this.f10074g;
        ((n) j4.f46f).f10100a.setValue(new l(sVar2.f9490c));
        this.f10073f = null;
        this.f10072e = 2;
        obj = V0.e(a3, j.f9474e, this);
        if (obj == aVar) {
            return aVar;
        }
        sVar = (s) obj;
        if (sVar != null) {
            sVar.a();
        }
        return y.f10150a;
    }
}
