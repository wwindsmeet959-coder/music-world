package p084w;

import D2.e;
import Q2.InterfaceC0178w;
import p064q2.y;
import p077u0.AbstractC0807f;
import p077u0.Z;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class g extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f12191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h3.e f12192f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, h3.e eVar, d dVar) {
        super(2, dVar);
        this.f12191e = iVar;
        this.f12192f = eVar;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new g(this.f12191e, this.f12192f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a jVar;
        a aVar = a.f12117d;
        int i4 = this.f12190d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            i iVar = this.f12191e;
            if (iVar.f3701p) {
                if (iVar.f3689d.f3701p) {
                    jVar = (a) AbstractC0807f.j(iVar, i.f12198s);
                    if (jVar == null) {
                        jVar = new j(iVar);
                    }
                } else {
                    jVar = null;
                }
                if (jVar != null) {
                    Z zU = AbstractC0807f.u(iVar);
                    this.f12190d = 1;
                    if (jVar.p0(zU, this.f12192f, this) == aVar) {
                        return aVar;
                    }
                }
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
