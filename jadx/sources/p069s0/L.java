package p069s0;

import p005b0.f;

/* JADX INFO: loaded from: classes.dex */
public final class L implements c0, InterfaceC0761j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final L f10617e = new L(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f10618d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [s0.L.<clinit>():void, s0.W.<clinit>():void] */
    public /* synthetic */ L(int i4) {
        this.f10618d = i4;
    }

    @Override // p069s0.InterfaceC0761j
    public long a(long j4, long j5) {
        switch (this.f10618d) {
            case 1:
                float fMax = Math.max(f.e(j5) / f.e(j4), f.b(j5) / f.b(j4));
                return W.a(fMax, fMax);
            case 2:
                float fMin = Math.min(f.e(j5) / f.e(j4), f.b(j5) / f.b(j4));
                return W.a(fMin, fMin);
            default:
                if (f.e(j4) <= f.e(j5) && f.b(j4) <= f.b(j5)) {
                    return W.a(1.0f, 1.0f);
                }
                float fMin2 = Math.min(f.e(j5) / f.e(j4), f.b(j5) / f.b(j4));
                return W.a(fMin2, fMin2);
        }
    }

    @Override // p069s0.c0
    public void l(b0 b0Var) {
        b0Var.clear();
    }

    @Override // p069s0.c0
    public boolean m(Object obj, Object obj2) {
        return false;
    }

    public String toString() {
        switch (this.f10618d) {
            case 4:
                return "ReusedSlotId";
            default:
                return super.toString();
        }
    }
}
