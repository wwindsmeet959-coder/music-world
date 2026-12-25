package V1;

import java.util.Comparator;
import java.util.Map;

/* JADX INFO: renamed from: V1.i1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0249i1 implements Comparator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Comparator f4647e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0249i1(Comparator comparator) {
        this.f4646d = 3;
        this.f4647e = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f4646d) {
            case 0:
                int iCompare = ((C0244h1) this.f4647e).compare(obj, obj2);
                return iCompare != 0 ? iCompare : p013d1.L.h((Comparable) ((Map.Entry) obj).getKey(), (Comparable) ((Map.Entry) obj2).getKey());
            case 1:
                int iCompare2 = ((C0244h1) this.f4647e).compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : p013d1.L.h((Comparable) ((Map.Entry) obj).getKey(), (Comparable) ((Map.Entry) obj2).getKey());
            case 2:
                int iCompare3 = ((C0244h1) this.f4647e).compare(obj, obj2);
                return iCompare3 != 0 ? iCompare3 : p013d1.L.h((Comparable) ((Map.Entry) obj).getKey(), (Comparable) ((Map.Entry) obj2).getKey());
            case 3:
                int iCompare4 = this.f4647e.compare(obj, obj2);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                return p077u0.D.f11119L.compare(((B0.n) obj).f294c, ((B0.n) obj2).f294c);
            default:
                int iCompare5 = ((C0249i1) this.f4647e).compare(obj, obj2);
                return iCompare5 != 0 ? iCompare5 : p013d1.L.h(Integer.valueOf(((B0.n) obj).f298g), Integer.valueOf(((B0.n) obj2).f298g));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0249i1(Comparator comparator, int i4) {
        this.f4646d = i4;
        this.f4647e = comparator;
    }
}
