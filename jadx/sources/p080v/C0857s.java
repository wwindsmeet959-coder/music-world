package p080v;

import java.util.Comparator;
import p013d1.L;
import p076u.p;

/* JADX INFO: renamed from: v.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0857s implements Comparator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f11651e;

    public /* synthetic */ C0857s(x xVar, int i4) {
        this.f11650d = i4;
        this.f11651e = xVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f11650d) {
            case 0:
                Object obj3 = ((p) obj).f11063j;
                x xVar = this.f11651e;
                return L.h(Integer.valueOf(xVar.b(obj3)), Integer.valueOf(xVar.b(((p) obj2).f11063j)));
            default:
                Object obj4 = ((p) obj2).f11063j;
                x xVar2 = this.f11651e;
                return L.h(Integer.valueOf(xVar2.b(obj4)), Integer.valueOf(xVar2.b(((p) obj).f11063j)));
        }
    }
}
