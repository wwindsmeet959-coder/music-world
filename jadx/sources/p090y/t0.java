package p090y;

import D2.e;
import J.InterfaceC0102c0;
import Q2.InterfaceC0178w;
import p064q2.y;
import p068s.j;
import p068s.k;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class t0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f12600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f12602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f12603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p068s.i f12604h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(InterfaceC0102c0 interfaceC0102c0, long j4, p068s.i iVar, d dVar) {
        super(2, dVar);
        this.f12602f = interfaceC0102c0;
        this.f12603g = j4;
        this.f12604h = iVar;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new t0(this.f12602f, this.f12603g, this.f12604h, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((t0) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    /* JADX WARN: Code duplicated, block: B:23:0x005d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        InterfaceC0102c0 interfaceC0102c0;
        k kVar;
        k kVar2;
        a aVar = a.f12117d;
        int i4 = this.f12601e;
        p068s.i iVar = this.f12604h;
        InterfaceC0102c0 interfaceC0102c1 = this.f12602f;
        if (i4 != 0) {
            if (i4 == 1) {
                interfaceC0102c0 = (InterfaceC0102c0) this.f12600d;
                p064q2.a.e(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kVar2 = (k) this.f12600d;
                p064q2.a.e(obj);
            }
            kVar = kVar2;
            interfaceC0102c1.setValue(kVar);
            return y.f10150a;
        }
        p064q2.a.e(obj);
        k kVar3 = (k) interfaceC0102c1.getValue();
        if (kVar3 != null) {
            j jVar = new j(kVar3);
            if (iVar != null) {
                this.f12600d = interfaceC0102c1;
                this.f12601e = 1;
                if (iVar.a(jVar, this) == aVar) {
                    return aVar;
                }
            }
            interfaceC0102c0 = interfaceC0102c1;
        } else {
            kVar = new k(this.f12603g);
            if (iVar != null) {
                this.f12600d = kVar;
                this.f12601e = 2;
                if (iVar.a(kVar, this) == aVar) {
                    return aVar;
                }
                kVar2 = kVar;
                kVar = kVar2;
            }
        }
        interfaceC0102c1.setValue(kVar);
        return y.f10150a;
        interfaceC0102c0.setValue(null);
        kVar = new k(this.f12603g);
        if (iVar != null) {
            this.f12600d = kVar;
            this.f12601e = 2;
            if (iVar.a(kVar, this) == aVar) {
                return aVar;
            }
            kVar2 = kVar;
            kVar = kVar2;
        }
        interfaceC0102c1.setValue(kVar);
        return y.f10150a;
    }
}
