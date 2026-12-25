package p090y;

import C.InterfaceC0030n;
import D2.e;
import E2.m;
import J.C0103d;
import J.C0127p;
import V.q;
import p064q2.y;

/* JADX INFO: renamed from: y.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0913b extends m implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0030n f12390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f12391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f12392g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f12393h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0913b(InterfaceC0030n interfaceC0030n, q qVar, long j4, int i4) {
        super(2);
        this.f12390e = interfaceC0030n;
        this.f12391f = qVar;
        this.f12392g = j4;
        this.f12393h = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iZ = C0103d.Z(this.f12393h | 1);
        long j4 = this.f12392g;
        AbstractC0921f.a(this.f12390e, this.f12391f, j4, (C0127p) obj, iZ);
        return y.f10150a;
    }
}
