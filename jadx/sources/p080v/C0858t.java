package p080v;

import C.C0028l;
import java.util.Comparator;
import p013d1.L;
import p076u.p;

/* JADX INFO: renamed from: v.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0858t implements Comparator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0028l f11653e;

    public /* synthetic */ C0858t(C0028l c0028l, int i4) {
        this.f11652d = i4;
        this.f11653e = c0028l;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f11652d) {
            case 0:
                Object obj3 = ((p) obj).f11063j;
                C0028l c0028l = this.f11653e;
                return L.h(Integer.valueOf(c0028l.b(obj3)), Integer.valueOf(c0028l.b(((p) obj2).f11063j)));
            default:
                Object obj4 = ((p) obj2).f11063j;
                C0028l c0028l2 = this.f11653e;
                return L.h(Integer.valueOf(c0028l2.b(obj4)), Integer.valueOf(c0028l2.b(((p) obj).f11063j)));
        }
    }
}
