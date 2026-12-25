package p072t;

import D2.f;
import E2.m;

/* JADX INFO: loaded from: classes.dex */
public final class G extends m implements f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10756e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int[] f10757f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G(int[] iArr, int i4) {
        super(3);
        this.f10756e = i4;
        this.f10757f = iArr;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        switch (this.f10756e) {
            case 0:
                int iIntValue = ((Number) obj2).intValue();
                ((Number) obj3).intValue();
                return Integer.valueOf(this.f10757f[iIntValue]);
            default:
                int iIntValue2 = ((Number) obj2).intValue();
                ((Number) obj3).intValue();
                return Integer.valueOf(this.f10757f[iIntValue2]);
        }
    }
}
