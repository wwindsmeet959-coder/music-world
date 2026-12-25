package f3;

import kotlinx.serialization.descriptors.SerialDescriptor;
import p081v0.C0897t;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j extends E2.j implements D2.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f7916l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(int i4, Object obj, Class cls, String str, String str2, int i5, int i6) {
        super(i4, i5, cls, obj, str, str2);
        this.f7916l = i6;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f7916l) {
            case 0:
                SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
                int iIntValue = ((Number) obj2).intValue();
                E2.l.e("p0", serialDescriptor);
                k kVar = (k) this.f862e;
                kVar.getClass();
                boolean z3 = !serialDescriptor.l(iIntValue) && serialDescriptor.k(iIntValue).i();
                kVar.f7918b = z3;
                return Boolean.valueOf(z3);
            default:
                return Boolean.valueOf(C0897t.e((C0897t) this.f862e, (p001a0.b) obj, (p005b0.d) obj2));
        }
    }
}
