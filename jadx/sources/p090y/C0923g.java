package p090y;

import C.O;
import P0.a;
import java.util.ArrayList;
import java.util.List;
import p067r2.u;
import p069s0.G;
import p069s0.H;
import p069s0.I;
import p069s0.J;

/* JADX INFO: renamed from: y.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0923g implements H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0923g f12437b = new C0923g(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0923g f12438c = new C0923g(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12439a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [y.g.<clinit>():void] */
    public /* synthetic */ C0923g(int i4) {
        this.f12439a = i4;
    }

    @Override // p069s0.H
    public final I e(J j4, List list, long j5) {
        switch (this.f12439a) {
            case 0:
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i4 = 0; i4 < size; i4++) {
                    arrayList.add(((G) list.get(i4)).c(j5));
                }
                return j4.R(a.h(j5), a.g(j5), u.f10571d, new O(4, arrayList));
            default:
                return j4.R(a.h(j5), a.g(j5), u.f10571d, C0927i.f12448h);
        }
    }
}
