package S0;

import java.util.ArrayList;
import java.util.List;
import p069s0.G;
import p069s0.H;
import p069s0.I;
import p069s0.J;
import p080v.M;
import p090y.H0;
import p090y.X;

/* JADX INFO: loaded from: classes.dex */
public final class h implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f3106c;

    public /* synthetic */ h(Object obj, Object obj2, int i4) {
        this.f3104a = i4;
        this.f3105b = obj;
        this.f3106c = obj2;
    }

    @Override // p069s0.H
    public final I e(J j4, List list, long j5) {
        switch (this.f3104a) {
            case 0:
                ((t) this.f3105b).setParentLayoutDirection((P0.k) this.f3106c);
                return j4.R(0, 0, p067r2.u.f10571d, e.f3094g);
            default:
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i4 = 0; i4 < size; i4++) {
                    Object obj = list.get(i4);
                    if (!(((G) obj).j() instanceof H0)) {
                        arrayList.add(obj);
                    }
                }
                List list2 = (List) ((D2.a) this.f3106c).a();
                ArrayList arrayList2 = null;
                if (list2 != null) {
                    ArrayList arrayList3 = new ArrayList(list2.size());
                    int size2 = list2.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        p005b0.d dVar = (p005b0.d) list2.get(i5);
                        p064q2.i iVar = dVar != null ? new p064q2.i(((G) arrayList.get(i5)).c(p3.l.e((int) Math.floor(dVar.c()), (int) Math.floor(dVar.b()), 5)), new P0.h(android.support.v4.media.session.b.d(Math.round(dVar.f7062a), Math.round(dVar.f7063b)))) : null;
                        if (iVar != null) {
                            arrayList3.add(iVar);
                        }
                    }
                    arrayList2 = arrayList3;
                }
                ArrayList arrayList4 = new ArrayList(list.size());
                int size3 = list.size();
                for (int i6 = 0; i6 < size3; i6++) {
                    Object obj2 = list.get(i6);
                    if (((G) obj2).j() instanceof H0) {
                        arrayList4.add(obj2);
                    }
                }
                return j4.R(P0.a.h(j5), P0.a.g(j5), p067r2.u.f10571d, new M(arrayList2, X.l(arrayList4, (D2.a) this.f3105b), 12));
        }
    }
}
