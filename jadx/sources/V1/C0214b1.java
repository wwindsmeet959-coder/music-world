package V1;

import J.C0127p;
import com.ar.music.app.data.Track;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: V1.b1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0214b1 implements D2.g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f4470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j4 f4471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S2 f4472f;

    public C0214b1(List list, j4 j4Var, S2 s3) {
        this.f4470d = list;
        this.f4471e = j4Var;
        this.f4472f = s3;
    }

    @Override // D2.g
    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj2).intValue();
        C0127p c0127p = (C0127p) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        E2.l.e("$this$items", (p076u.c) obj);
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= c0127p.e(iIntValue) ? 32 : 16;
        }
        if ((iIntValue2 & 145) == 144 && c0127p.C()) {
            c0127p.Q();
        } else {
            List list = this.f4470d;
            Track track = (Track) list.get(iIntValue);
            ArrayList arrayList = new ArrayList(p067r2.n.y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Track) it.next()).getId());
            }
            p3.d.o(track, arrayList, this.f4471e, this.f4472f, null, Integer.valueOf(iIntValue + 1), iIntValue == 0 ? "TOP" : null, true, C0.w(c0127p) ? 168 : 196, c0127p, Track.$stable | 12587520);
        }
        return p064q2.y.f10150a;
    }
}
