package V1;

import J.C0127p;
import com.ar.music.app.data.Album;
import com.ar.music.app.data.UserPlaylist;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: V1.t1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0303t1 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f4921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j4 f4922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ S2 f4923g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f4924h;

    public /* synthetic */ C0303t1(List list, j4 j4Var, S2 s3, float f4, int i4) {
        this.f4920d = i4;
        this.f4921e = list;
        this.f4922f = j4Var;
        this.f4923g = s3;
        this.f4924h = f4;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        switch (this.f4920d) {
            case 0:
                C0127p c0127p = (C0127p) obj2;
                int iIntValue = ((Number) obj3).intValue();
                E2.l.e("$this$FlowRow", (p072t.P) obj);
                if ((iIntValue & 17) == 16 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    Iterator it = this.f4921e.iterator();
                    while (it.hasNext()) {
                        p3.d.a((Album) it.next(), this.f4922f, this.f4923g, null, this.f4924h, c0127p, Album.$stable | 576);
                    }
                }
                break;
            default:
                C0127p c0127p2 = (C0127p) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                E2.l.e("$this$FlowRow", (p072t.P) obj);
                if ((iIntValue2 & 17) == 16 && c0127p2.C()) {
                    c0127p2.Q();
                } else {
                    Iterator it2 = this.f4921e.iterator();
                    while (it2.hasNext()) {
                        p3.d.i((UserPlaylist) it2.next(), this.f4922f, this.f4923g, null, this.f4924h, c0127p2, UserPlaylist.$stable | 576);
                    }
                }
                break;
        }
        return p064q2.y.f10150a;
    }
}
