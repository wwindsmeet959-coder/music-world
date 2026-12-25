package p090y;

import C.X;
import D2.e;
import Q2.AbstractC0180y;
import p054o0.C;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class M extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f12346e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f12347f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ X f12348g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(m0 m0Var, X x3, d dVar) {
        super(2, dVar);
        this.f12347f = m0Var;
        this.f12348g = x3;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        M m4 = new M(this.f12347f, this.f12348g, dVar);
        m4.f12346e = obj;
        return m4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((M) create((C) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f12345d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            L l4 = new L((C) this.f12346e, this.f12347f, this.f12348g, null);
            this.f12345d = 1;
            if (AbstractC0180y.e(l4, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return y.f10150a;
    }
}
