package V1;

import J.C0119l;
import J.C0127p;
import com.ar.music.app.data.Album;
import java.util.List;
import p031i0.C0621f;

/* JADX INFO: loaded from: classes.dex */
public final class J0 implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f3960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f3961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f3962f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f3963g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Album f3964h;

    public J0(List list, S2 s3, boolean z3, boolean z4, Album album) {
        this.f3960d = list;
        this.f3961e = s3;
        this.f3962f = z3;
        this.f3963g = z4;
        this.f3964h = album;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        C0127p c0127p = (C0127p) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            C0621f c0621fN0 = p000a.a.n0();
            List list = this.f3960d;
            boolean z3 = !list.isEmpty();
            c0127p.V(656780489);
            boolean zI = c0127p.i(list);
            S2 s3 = this.f3961e;
            boolean zI2 = zI | c0127p.i(s3);
            Object objL = c0127p.L();
            J.W w3 = C0119l.f2024a;
            if (zI2 || objL == w3) {
                objL = new U(list, s3, 3);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            C0.j("Play", (D2.a) objL, null, c0621fN0, null, true, false, z3, true, false, c0127p, 100859910, 596);
            C0621f c0621fH = p3.d.H();
            boolean z4 = !list.isEmpty();
            c0127p.V(656786661);
            boolean zI3 = c0127p.i(s3) | c0127p.i(list);
            Object objL2 = c0127p.L();
            if (zI3 || objL2 == w3) {
                objL2 = new U(s3, list, 4);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            C0.j("Shuffle", (D2.a) objL2, null, c0621fH, null, false, false, z4, true, false, c0127p, 100663302, 628);
            boolean z5 = this.f3962f;
            String str = z5 ? "Liked" : "Like all";
            C0621f c0621fE = z5 ? p3.l.E() : p3.d.B();
            boolean z6 = !list.isEmpty();
            c0127p.V(656793671);
            boolean zH = c0127p.h(z5) | c0127p.i(s3) | c0127p.i(list);
            Object objL3 = c0127p.L();
            if (zH || objL3 == w3) {
                objL3 = new U0(z5, s3, list, 4);
                c0127p.f0(objL3);
            }
            c0127p.q(false);
            C0.j(str, (D2.a) objL3, null, c0621fE, null, false, this.f3962f, z6, true, false, c0127p, 100663296, 564);
            String str2 = this.f3963g ? "Saved" : "Save album";
            C0621f c0621fP = android.support.v4.media.session.b.P();
            c0127p.V(656806347);
            boolean zI4 = c0127p.i(s3);
            Album album = this.f3964h;
            boolean zI5 = zI4 | c0127p.i(album);
            Object objL4 = c0127p.L();
            if (zI5 || objL4 == w3) {
                objL4 = new O(s3, album, 2);
                c0127p.f0(objL4);
            }
            c0127p.q(false);
            C0.j(str2, (D2.a) objL4, null, null, c0621fP, false, this.f3963g, false, true, false, c0127p, 100663296, 684);
        }
        return p064q2.y.f10150a;
    }
}
