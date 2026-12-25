package p076u;

import D2.c;
import D2.f;
import E2.m;
import p067r2.u;
import p080v.y;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public final class k extends m implements f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f11003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f11004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f11005g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f11006h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(y yVar, long j4, int i4, int i5) {
        super(3);
        this.f11003e = yVar;
        this.f11004f = j4;
        this.f11005g = i4;
        this.f11006h = i5;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        int i4 = iIntValue + this.f11005g;
        long j4 = this.f11004f;
        int iA = l.A(i4, j4);
        int iZ = l.z(iIntValue2 + this.f11006h, j4);
        u uVar = u.f10571d;
        return this.f11003e.f11669e.R(iA, iZ, uVar, (c) obj3);
    }
}
