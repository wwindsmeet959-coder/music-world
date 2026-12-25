package p077u0;

import E2.l;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements Comparator {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d0 f11310e = new d0(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11311d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.A.<init>(int):void, u0.d0.<clinit>():void] */
    public /* synthetic */ d0(int i4) {
        this.f11311d = i4;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f11311d) {
            case 0:
                D d4 = (D) obj;
                D d5 = (D) obj2;
                int iF = l.f(d5.f11136m, d4.f11136m);
                return iF != 0 ? iF : l.f(d4.hashCode(), d5.hashCode());
            default:
                D d6 = (D) obj;
                D d7 = (D) obj2;
                int iF2 = l.f(d6.f11136m, d7.f11136m);
                return iF2 != 0 ? iF2 : l.f(d6.hashCode(), d7.hashCode());
        }
    }
}
