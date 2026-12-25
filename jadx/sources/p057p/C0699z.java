package p057p;

import D2.a;
import D2.c;
import E2.m;
import p064q2.y;

/* JADX INFO: renamed from: p.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0699z extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9985e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ A f9986f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0699z(A a3, int i4) {
        super(1);
        this.f9985e = i4;
        this.f9986f = a3;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f9985e) {
            case 0:
                long j4 = ((p005b0.c) obj).f7060a;
                a aVar = this.f9986f.f9732M;
                if (aVar != null) {
                    aVar.a();
                }
                break;
            case 1:
                long j5 = ((p005b0.c) obj).f7060a;
                a aVar2 = this.f9986f.f9731L;
                if (aVar2 != null) {
                    aVar2.a();
                }
                break;
            default:
                long j6 = ((p005b0.c) obj).f7060a;
                A a3 = this.f9986f;
                if (a3.f9888w) {
                    a3.f9889x.a();
                }
                break;
        }
        return y.f10150a;
    }
}
