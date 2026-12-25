package C;

import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import p009c0.AbstractC0514p;
import p009c0.C0505g;
import p009c0.C0510l;
import p009c0.C0511m;

/* JADX INFO: renamed from: C.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0025i extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ D2.a f500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f501g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0025i(long j4, D2.a aVar, boolean z3) {
        super(1);
        this.f499e = j4;
        this.f500f = aVar;
        this.f501g = z3;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        Z.d dVar = (Z.d) obj;
        C0505g c0505gU = p3.d.u(dVar, p005b0.f.e(dVar.f5356d.b()) / 2.0f);
        int i4 = Build.VERSION.SDK_INT;
        long j4 = this.f499e;
        return dVar.c(new C0024h(this.f500f, this.f501g, c0505gU, new C0510l(j4, 5, i4 >= 29 ? C0511m.f7281a.a(j4, 5) : new PorterDuffColorFilter(AbstractC0514p.F(j4), AbstractC0514p.I(5)))));
    }
}
