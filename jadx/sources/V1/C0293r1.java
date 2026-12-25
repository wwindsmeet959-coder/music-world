package V1;

import com.ar.music.app.data.Track;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: V1.r1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0293r1 implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Track f4886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f4887g;

    public /* synthetic */ C0293r1(S2 s3, Track track, List list, int i4) {
        this.f4884d = i4;
        this.f4885e = s3;
        this.f4886f = track;
        this.f4887g = list;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f4884d) {
            case 0:
                String id = this.f4886f.getId();
                List list = this.f4887g;
                ArrayList arrayList = new ArrayList(p067r2.n.y(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Track) it.next()).getId());
                }
                this.f4885e.h0(id, arrayList);
                break;
            case 1:
                this.f4885e.h0(this.f4886f.getId(), this.f4887g);
                break;
            case 2:
                this.f4885e.h0(this.f4886f.getId(), this.f4887g);
                break;
            default:
                String id2 = this.f4886f.getId();
                List list2 = this.f4887g;
                ArrayList arrayList2 = new ArrayList(p067r2.n.y(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Track) it2.next()).getId());
                }
                this.f4885e.h0(id2, arrayList2);
                break;
        }
        return p064q2.y.f10150a;
    }
}
