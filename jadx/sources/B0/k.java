package B0;

import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class k extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f289f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(String str, int i4) {
        super(1);
        this.f288e = i4;
        this.f289f = str;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f288e) {
            case 0:
                s.d((i) obj, this.f289f);
                return y.f10150a;
            case 1:
                i iVar = (i) obj;
                s.d(iVar, this.f289f);
                s.e(iVar, 5);
                return y.f10150a;
            case 2:
                K2.d dVar = (K2.d) obj;
                E2.l.e("it", dVar);
                return N2.o.U0(this.f289f, dVar);
            default:
                i iVar2 = (i) obj;
                s.d(iVar2, this.f289f);
                s.e(iVar2, 5);
                return y.f10150a;
        }
    }
}
