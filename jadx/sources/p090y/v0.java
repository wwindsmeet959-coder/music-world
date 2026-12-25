package p090y;

import D2.f;
import J.InterfaceC0102c0;
import Q2.AbstractC0180y;
import V2.c;
import p064q2.y;
import p065r.W;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class v0 extends i implements f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ W f12617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ long f12618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f12619g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f12620h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p068s.i f12621i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(c cVar, InterfaceC0102c0 interfaceC0102c0, p068s.i iVar, d dVar) {
        super(3, dVar);
        this.f12619g = cVar;
        this.f12620h = interfaceC0102c0;
        this.f12621i = iVar;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        long j4 = ((p005b0.c) obj2).f7060a;
        v0 v0Var = new v0(this.f12619g, this.f12620h, this.f12621i, (d) obj3);
        v0Var.f12617e = (W) obj;
        v0Var.f12618f = j4;
        return v0Var.invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f12616d;
        c cVar = this.f12619g;
        if (i4 == 0) {
            p064q2.a.e(obj);
            W w3 = this.f12617e;
            AbstractC0180y.q(cVar, null, null, new t0(this.f12620h, this.f12618f, this.f12621i, null), 3);
            this.f12616d = 1;
            obj = w3.d(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        AbstractC0180y.q(cVar, null, null, new u0(this.f12620h, ((Boolean) obj).booleanValue(), this.f12621i, null), 3);
        return y.f10150a;
    }
}
