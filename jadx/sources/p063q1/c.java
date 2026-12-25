package p063q1;

import D2.e;
import J.C0126o0;
import Q2.AbstractC0180y;
import T2.A;
import androidx.lifecycle.EnumC0421o;
import androidx.lifecycle.F;
import androidx.lifecycle.N;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class c extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f10112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ N f10113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ EnumC0421o f10114g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p079u2.i f10115h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ A f10116i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(N n4, EnumC0421o enumC0421o, p079u2.i iVar, A a3, d dVar) {
        super(2, dVar);
        this.f10113f = n4;
        this.f10114g = enumC0421o;
        this.f10115h = iVar;
        this.f10116i = a3;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        c cVar = new c(this.f10113f, this.f10114g, this.f10115h, this.f10116i, dVar);
        cVar.f10112e = obj;
        return cVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((c) create((C0126o0) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        Object objE;
        a aVar = a.f12117d;
        int i4 = this.f10111d;
        y yVar = y.f10150a;
        if (i4 == 0) {
            p064q2.a.e(obj);
            b bVar = new b(this.f10115h, this.f10116i, (C0126o0) this.f10112e, null);
            this.f10111d = 1;
            EnumC0421o enumC0421o = EnumC0421o.f6248e;
            EnumC0421o enumC0421o2 = this.f10114g;
            if (enumC0421o2 == enumC0421o) {
                throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
            }
            N n4 = this.f10113f;
            if (n4.f() == EnumC0421o.f6247d || (objE = AbstractC0180y.e(new F(n4, enumC0421o2, bVar, null), this)) != aVar) {
                objE = yVar;
            }
            if (objE == aVar) {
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
