package p081v0;

import B0.n;
import java.util.Comparator;
import p005b0.d;
import p064q2.i;

/* JADX INFO: renamed from: v0.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0909z implements Comparator {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0909z f12106e = new C0909z(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0909z f12107f = new C0909z(1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0909z f12108g = new C0909z(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f12109d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [v0.z.<clinit>():void] */
    public /* synthetic */ C0909z(int i4) {
        this.f12109d = i4;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f12109d) {
            case 0:
                d dVarF = ((n) obj).f();
                d dVarF2 = ((n) obj2).f();
                int iCompare = Float.compare(dVarF.f7062a, dVarF2.f7062a);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompare2 = Float.compare(dVarF.f7063b, dVarF2.f7063b);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompare3 = Float.compare(dVarF.f7065d, dVarF2.f7065d);
                return iCompare3 != 0 ? iCompare3 : Float.compare(dVarF.f7064c, dVarF2.f7064c);
            case 1:
                d dVarF3 = ((n) obj).f();
                d dVarF4 = ((n) obj2).f();
                int iCompare4 = Float.compare(dVarF4.f7064c, dVarF3.f7064c);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                int iCompare5 = Float.compare(dVarF3.f7063b, dVarF4.f7063b);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                int iCompare6 = Float.compare(dVarF3.f7065d, dVarF4.f7065d);
                return iCompare6 != 0 ? iCompare6 : Float.compare(dVarF4.f7062a, dVarF3.f7062a);
            default:
                i iVar = (i) obj;
                i iVar2 = (i) obj2;
                int iCompare7 = Float.compare(((d) iVar.f10128d).f7063b, ((d) iVar2.f10128d).f7063b);
                return iCompare7 != 0 ? iCompare7 : Float.compare(((d) iVar.f10128d).f7065d, ((d) iVar2.f10128d).f7065d);
        }
    }
}
