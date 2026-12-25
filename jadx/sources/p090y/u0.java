package p090y;

import D2.e;
import J.InterfaceC0102c0;
import Q2.InterfaceC0178w;
import p064q2.y;
import p068s.h;
import p068s.j;
import p068s.k;
import p068s.l;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class u0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InterfaceC0102c0 f12605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f12607f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f12608g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p068s.i f12609h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(InterfaceC0102c0 interfaceC0102c0, boolean z3, p068s.i iVar, d dVar) {
        super(2, dVar);
        this.f12607f = interfaceC0102c0;
        this.f12608g = z3;
        this.f12609h = iVar;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new u0(this.f12607f, this.f12608g, this.f12609h, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((u0) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        InterfaceC0102c0 interfaceC0102c0;
        InterfaceC0102c0 interfaceC0102c1;
        a aVar = a.f12117d;
        int i4 = this.f12606e;
        if (i4 == 0) {
            p064q2.a.e(obj);
            interfaceC0102c0 = this.f12607f;
            k kVar = (k) interfaceC0102c0.getValue();
            if (kVar != null) {
                h lVar = this.f12608g ? new l(kVar) : new j(kVar);
                p068s.i iVar = this.f12609h;
                if (iVar != null) {
                    this.f12605d = interfaceC0102c0;
                    this.f12606e = 1;
                    if (iVar.a(lVar, this) == aVar) {
                        return aVar;
                    }
                    interfaceC0102c1 = interfaceC0102c0;
                }
                interfaceC0102c0.setValue(null);
            }
            return y.f10150a;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC0102c1 = this.f12605d;
        p064q2.a.e(obj);
        interfaceC0102c0 = interfaceC0102c1;
        interfaceC0102c0.setValue(null);
        return y.f10150a;
    }
}
