package V1;

import J.C0127p;
import com.ar.music.app.data.Album;
import com.ar.music.app.data.Artist;
import com.ar.music.app.data.Track;
import com.ar.music.app.data.UserPlaylist;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class K0 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f3981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j4 f3982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ S2 f3983g;

    public /* synthetic */ K0(List list, j4 j4Var, S2 s3, int i4) {
        this.f3980d = i4;
        this.f3981e = list;
        this.f3982f = j4Var;
        this.f3983g = s3;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        switch (this.f3980d) {
            case 0:
                C0127p c0127p = (C0127p) obj2;
                int iIntValue = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue & 17) == 16 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    List list = this.f3981e;
                    E1.b.l(list, this.f3982f, this.f3983g, list, false, false, null, null, c0127p, 221760);
                }
                break;
            case 1:
                C0127p c0127p2 = (C0127p) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue2 & 17) == 16 && c0127p2.C()) {
                    c0127p2.Q();
                } else {
                    boolean z3 = !C0.w(c0127p2);
                    List list2 = this.f3981e;
                    E1.b.l(list2, this.f3982f, this.f3983g, list2, false, z3, null, null, c0127p2, 25152);
                }
                break;
            case 2:
                C0127p c0127p3 = (C0127p) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                E2.l.e("$this$FlowRow", (p072t.P) obj);
                if ((iIntValue3 & 17) == 16 && c0127p3.C()) {
                    c0127p3.Q();
                } else {
                    Iterator it = this.f3981e.iterator();
                    while (it.hasNext()) {
                        p3.d.b((Artist) it.next(), this.f3982f, this.f3983g, null, C0.w(c0127p3) ? 150 : 176, c0127p3, Artist.$stable | 4656);
                    }
                }
                break;
            case 3:
                C0127p c0127p4 = (C0127p) obj2;
                int iIntValue4 = ((Number) obj3).intValue();
                E2.l.e("$this$FlowRow", (p072t.P) obj);
                if ((iIntValue4 & 17) == 16 && c0127p4.C()) {
                    c0127p4.Q();
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : this.f3981e) {
                        if (!this.f3982f.f4699d.getFollowedArtistIds().contains(((Artist) obj4).getId())) {
                            arrayList.add(obj4);
                        }
                    }
                    Iterator it2 = p067r2.l.U(arrayList, 12).iterator();
                    while (it2.hasNext()) {
                        p3.d.b((Artist) it2.next(), this.f3982f, this.f3983g, null, C0.w(c0127p4) ? 150 : 176, c0127p4, Artist.$stable | 4656);
                    }
                }
                break;
            case 4:
                C0127p c0127p5 = (C0127p) obj2;
                int iIntValue5 = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue5 & 17) == 16 && c0127p5.C()) {
                    c0127p5.Q();
                } else {
                    List list3 = this.f3981e;
                    ArrayList arrayList2 = new ArrayList(p067r2.n.y(list3, 10));
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList2.add(((Track) it3.next()).getId());
                    }
                    ArrayList arrayList3 = new ArrayList(p067r2.n.y(list3, 10));
                    Iterator it4 = list3.iterator();
                    while (it4.hasNext()) {
                        arrayList3.add(((Track) it4.next()).getId());
                    }
                    E1.b.l(arrayList2, this.f3982f, this.f3983g, arrayList3, false, !C0.w(c0127p5), null, null, c0127p5, 25152);
                }
                break;
            case 5:
                C0127p c0127p6 = (C0127p) obj2;
                int iIntValue6 = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue6 & 17) == 16 && c0127p6.C()) {
                    c0127p6.Q();
                } else {
                    List list4 = this.f3981e;
                    ArrayList arrayList4 = new ArrayList(p067r2.n.y(list4, 10));
                    Iterator it5 = list4.iterator();
                    while (it5.hasNext()) {
                        arrayList4.add(((Track) it5.next()).getId());
                    }
                    ArrayList arrayList5 = new ArrayList(p067r2.n.y(list4, 10));
                    Iterator it6 = list4.iterator();
                    while (it6.hasNext()) {
                        arrayList5.add(((Track) it6.next()).getId());
                    }
                    E1.b.l(arrayList4, this.f3982f, this.f3983g, arrayList5, true, !C0.w(c0127p6), null, null, c0127p6, 25152);
                }
                break;
            case 6:
                C0127p c0127p7 = (C0127p) obj2;
                int iIntValue7 = ((Number) obj3).intValue();
                E2.l.e("$this$FlowRow", (p072t.P) obj);
                if ((iIntValue7 & 17) == 16 && c0127p7.C()) {
                    c0127p7.Q();
                } else {
                    Iterator it7 = this.f3981e.iterator();
                    while (it7.hasNext()) {
                        p3.d.b((Artist) it7.next(), this.f3982f, this.f3983g, null, C0.w(c0127p7) ? 150 : 180, c0127p7, Artist.$stable | 4656);
                    }
                }
                break;
            case 7:
                C0127p c0127p8 = (C0127p) obj2;
                int iIntValue8 = ((Number) obj3).intValue();
                E2.l.e("$this$FlowRow", (p072t.P) obj);
                if ((iIntValue8 & 17) == 16 && c0127p8.C()) {
                    c0127p8.Q();
                } else {
                    Iterator it8 = this.f3981e.iterator();
                    while (it8.hasNext()) {
                        p3.d.a((Album) it8.next(), this.f3982f, this.f3983g, null, C0.w(c0127p8) ? 164 : 196, c0127p8, Album.$stable | 576);
                    }
                }
                break;
            default:
                C0127p c0127p9 = (C0127p) obj2;
                int iIntValue9 = ((Number) obj3).intValue();
                E2.l.e("$this$FlowRow", (p072t.P) obj);
                if ((iIntValue9 & 17) == 16 && c0127p9.C()) {
                    c0127p9.Q();
                } else {
                    Iterator it9 = this.f3981e.iterator();
                    while (it9.hasNext()) {
                        p3.d.i((UserPlaylist) it9.next(), this.f3982f, this.f3983g, null, C0.w(c0127p9) ? 164 : 196, c0127p9, UserPlaylist.$stable | 576);
                    }
                }
                break;
        }
        return p064q2.y.f10150a;
    }
}
