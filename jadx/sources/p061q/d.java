package p061q;

import A.J;
import D2.e;
import p018f.b;
import p054o0.C;
import p064q2.y;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class d extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f10070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f10071f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(n nVar, p079u2.d dVar) {
        super(2, dVar);
        this.f10071f = nVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        d dVar2 = new d(this.f10071f, dVar);
        dVar2.f10070e = obj;
        return dVar2;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((d) create((C) obj, (p079u2.d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f10069d;
        y yVar = y.f10150a;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C c4 = (C) this.f10070e;
            J j4 = new J(24, this.f10071f);
            this.f10069d = 1;
            Object objD = b.d(c4, new e(j4, null), this);
            if (objD != aVar) {
                objD = yVar;
            }
            if (objD == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return yVar;
    }
}
