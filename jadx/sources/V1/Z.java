package V1;

import J.InterfaceC0102c0;
import com.ar.music.app.data.Track;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f4402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f4403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f4404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f4405h;

    public /* synthetic */ Z(boolean z3, Object obj, Object obj2, Object obj3, int i4) {
        this.f4401d = i4;
        this.f4402e = z3;
        this.f4403f = obj;
        this.f4404g = obj2;
        this.f4405h = obj3;
    }

    @Override // D2.a
    public final Object a() {
        Object objO;
        switch (this.f4401d) {
            case 0:
                boolean z3 = this.f4402e;
                S2 s3 = (S2) this.f4403f;
                Track track = (Track) this.f4404g;
                if (z3) {
                    S2.g0(s3, track.getId());
                } else {
                    s3.h0(track.getId(), (ArrayList) this.f4405h);
                }
                break;
            default:
                InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) this.f4404g;
                boolean z4 = this.f4402e;
                String str = (String) this.f4403f;
                if (z4) {
                    objO = p067r2.A.o((Set) interfaceC0102c0.getValue(), str);
                } else {
                    int size = ((Set) interfaceC0102c0.getValue()).size();
                    InterfaceC0102c0 interfaceC0102c1 = (InterfaceC0102c0) this.f4405h;
                    if (size >= 6) {
                        interfaceC0102c1.setValue("Choose up to 6 favourite genres.");
                        objO = (Set) interfaceC0102c0.getValue();
                    } else {
                        interfaceC0102c1.setValue(null);
                        Set set = (Set) interfaceC0102c0.getValue();
                        E2.l.e("<this>", set);
                        LinkedHashSet linkedHashSet = new LinkedHashSet(p067r2.x.n(set.size() + 1));
                        linkedHashSet.addAll(set);
                        linkedHashSet.add(str);
                        objO = linkedHashSet;
                    }
                }
                interfaceC0102c0.setValue(objO);
                break;
        }
        return p064q2.y.f10150a;
    }
}
