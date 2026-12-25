package V1;

import G.AbstractC0078n;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0102c0;
import J.InterfaceC0124n0;
import androidx.media3.session.MediaController;
import com.ar.music.app.data.DownloadRecord;
import com.ar.music.app.data.ModelsKt;
import com.ar.music.app.data.MoodsKt;
import com.ar.music.app.data.Track;
import com.ar.music.app.data.UserPlaylist;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p013d1.AbstractC0551d;
import p031i0.C0621f;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p072t.AbstractC0796u;
import p072t.C0779c;
import p072t.C0798w;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: loaded from: classes.dex */
public final class W2 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j4 f4345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Track f4346e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ D2.a f4347f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ W1.b f4348g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ W1.a f4349h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f4350i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ S2 f4351j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ i4 f4352k;

    public W2(j4 j4Var, Track track, D2.a aVar, W1.b bVar, W1.a aVar2, InterfaceC0102c0 interfaceC0102c0, S2 s3, i4 i4Var) {
        this.f4345d = j4Var;
        this.f4346e = track;
        this.f4347f = aVar;
        this.f4348g = bVar;
        this.f4349h = aVar2;
        this.f4350i = interfaceC0102c0;
        this.f4351j = s3;
        this.f4352k = i4Var;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x048d  */
    /* JADX WARN: Code duplicated, block: B:103:0x049a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x049c  */
    /* JADX WARN: Code duplicated, block: B:105:0x049f  */
    /* JADX WARN: Code duplicated, block: B:108:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:109:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:112:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:115:0x04da  */
    /* JADX WARN: Code duplicated, block: B:116:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:120:0x0508  */
    /* JADX WARN: Code duplicated, block: B:121:0x050d  */
    /* JADX WARN: Code duplicated, block: B:123:0x0513  */
    /* JADX WARN: Code duplicated, block: B:124:0x0516  */
    /* JADX WARN: Code duplicated, block: B:126:0x051a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0523  */
    /* JADX WARN: Code duplicated, block: B:130:0x0545 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:131:0x0547  */
    /* JADX WARN: Code duplicated, block: B:134:0x0584 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:135:0x0586  */
    /* JADX WARN: Code duplicated, block: B:138:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:140:0x05d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:141:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:145:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:147:0x0621 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:148:0x0623  */
    /* JADX WARN: Code duplicated, block: B:152:0x0687  */
    /* JADX WARN: Code duplicated, block: B:154:0x068f  */
    /* JADX WARN: Code duplicated, block: B:157:0x069f  */
    /* JADX WARN: Code duplicated, block: B:159:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:164:0x06da  */
    /* JADX WARN: Code duplicated, block: B:207:0x09d3  */
    /* JADX WARN: Code duplicated, block: B:208:0x09d7  */
    /* JADX WARN: Code duplicated, block: B:213:0x09f2  */
    /* JADX WARN: Code duplicated, block: B:216:0x0a36  */
    /* JADX WARN: Code duplicated, block: B:217:0x0a3a  */
    /* JADX WARN: Code duplicated, block: B:222:0x0a55  */
    /* JADX WARN: Code duplicated, block: B:225:0x0ae4  */
    /* JADX WARN: Code duplicated, block: B:226:0x0ae7  */
    /* JADX WARN: Code duplicated, block: B:86:0x03db  */
    /* JADX WARN: Code duplicated, block: B:89:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:90:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:94:0x0451 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:95:0x0453  */
    /* JADX WARN: Code duplicated, block: B:98:0x0482  */
    /* JADX WARN: Code duplicated, block: B:99:0x0487  */
    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        String str;
        W1.a aVar;
        W1.b bVar;
        C0127p c0127p;
        C0127p c0127p2;
        D2.a aVar2;
        int i4;
        int i5;
        String str2;
        boolean z3;
        float f4;
        boolean zI;
        Object objL;
        J.W w3;
        J.W w4;
        J.W w5;
        boolean zI2;
        Object objL2;
        C0621f c0621fY;
        String strJ;
        W1.a aVar3;
        C0518u c0518u;
        boolean zI3;
        Object objL3;
        J.W w6;
        J.W w7;
        W1.a aVar4;
        C0621f c0621fE;
        String str3;
        C0518u c0518u2;
        boolean zI4;
        Object objL4;
        boolean zG;
        Object objL5;
        i4 i4Var;
        int i6;
        String albumTitle;
        boolean zI5;
        Object objL6;
        boolean zI6;
        Object objL7;
        C0127p c0127p3 = (C0127p) obj2;
        int iIntValue = ((Number) obj3).intValue();
        E2.l.e("$this$GlassPanel", (p072t.r) obj);
        if ((iIntValue & 17) == 16 && c0127p3.C()) {
            c0127p3.Q();
        } else {
            V.n nVar = V.n.f3688a;
            V.q qVarH = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
            C0779c c0779c = AbstractC0785i.f10861c;
            V.g gVar = V.b.f3673p;
            C0798w c0798wA = AbstractC0796u.a(c0779c, gVar, c0127p3, 0);
            int i7 = c0127p3.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p3.n();
            V.q qVarD = V.a.d(c0127p3, qVarH);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p3.Z();
            if (c0127p3.f2058O) {
                c0127p3.m(c0810i);
            } else {
                c0127p3.i0();
            }
            C0809h c0809h = C0811j.f11351f;
            C0103d.V(c0809h, c0127p3, c0798wA);
            C0809h c0809h2 = C0811j.f11350e;
            C0103d.V(c0809h2, c0127p3, interfaceC0124n0N);
            C0809h c0809h3 = C0811j.f11352g;
            if (c0127p3.f2058O || !E2.l.a(c0127p3.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p3, i7, c0809h3);
            }
            C0809h c0809h4 = C0811j.f11349d;
            C0103d.V(c0809h4, c0127p3, qVarD);
            float f5 = 12;
            float f6 = 10;
            V.q qVarQ = androidx.compose.foundation.layout.a.q(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 20, 18, f5, f6);
            p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.f10859a, V.b.f3670m, c0127p3, 48);
            int i8 = c0127p3.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p3.n();
            V.q qVarD2 = V.a.d(c0127p3, qVarQ);
            c0127p3.Z();
            if (c0127p3.f2058O) {
                c0127p3.m(c0810i);
            } else {
                c0127p3.i0();
            }
            C0103d.V(c0809h, c0127p3, e0VarB);
            C0103d.V(c0809h2, c0127p3, interfaceC0124n0N2);
            if (c0127p3.f2058O || !E2.l.a(c0127p3.L(), Integer.valueOf(i8))) {
                p046m0.a.h(i8, c0127p3, i8, c0809h3);
            }
            C0103d.V(c0809h4, c0127p3, qVarD2);
            V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
            C0798w c0798wA2 = AbstractC0796u.a(c0779c, gVar, c0127p3, 0);
            int i9 = c0127p3.f2059P;
            InterfaceC0124n0 interfaceC0124n0N3 = c0127p3.n();
            V.q qVarD3 = V.a.d(c0127p3, qVarG);
            c0127p3.Z();
            if (c0127p3.f2058O) {
                c0127p3.m(c0810i);
            } else {
                c0127p3.i0();
            }
            C0103d.V(c0809h, c0127p3, c0798wA2);
            C0103d.V(c0809h2, c0127p3, interfaceC0124n0N3);
            if (c0127p3.f2058O || !E2.l.a(c0127p3.L(), Integer.valueOf(i9))) {
                p046m0.a.h(i9, c0127p3, i9, c0809h3);
            }
            C0103d.V(c0809h4, c0127p3, qVarD3);
            InterfaceC0102c0 interfaceC0102c0 = this.f4350i;
            C0.i(E2.l.a((String) interfaceC0102c0.getValue(), "root") ? "Track options" : "Add to playlist", null, null, c0127p3, 0, 6);
            float f7 = 4;
            AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.j(nVar, f7));
            boolean zA = E2.l.a((String) interfaceC0102c0.getValue(), "root");
            final Track track = this.f4346e;
            String title = zA ? track.getTitle() : "Choose a playlist";
            W1.b bVar2 = this.f4348g;
            D0.J jB = D0.J.b(bVar2.f5201h, 0L, p3.l.M(24), null, null, null, 0L, 0L, null, null, 16777213);
            W1.a aVar5 = this.f4349h;
            G.M.b(title, null, aVar5.f5173b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, jB, c0127p3, 0, 3120, 55290);
            AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.j(nVar, 3));
            if (E2.l.a((String) interfaceC0102c0.getValue(), "root")) {
                String artistLineDisplay = track.getArtistLineDisplay();
                String albumTitle2 = track.getAlbumTitle();
                if (N2.o.G0(albumTitle2)) {
                    albumTitle2 = "Single";
                }
                str = artistLineDisplay + " · " + ((Object) albumTitle2);
            } else {
                str = "Plays in your personal collection";
            }
            G.M.b(str, null, aVar5.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, bVar2.f5204k, c0127p3, 0, 3120, 55290);
            c0127p3.q(true);
            C0621f c0621fM = p046m0.d.M();
            float f8 = 34;
            float f9 = 17;
            c0127p3.V(793884609);
            D2.a aVar6 = this.f4347f;
            boolean zG2 = c0127p3.g(aVar6);
            Object objL8 = c0127p3.L();
            J.W w8 = C0119l.f2024a;
            if (zG2 || objL8 == w8) {
                objL8 = new C0207a(aVar6, 3);
                c0127p3.f0(objL8);
            }
            c0127p3.q(false);
            final D2.a aVar7 = aVar6;
            C0.k(c0621fM, (D2.a) objL8, null, "Close menu", false, false, f8, f9, null, false, c0127p3, 14158848, 820);
            c0127p3.q(true);
            float f10 = 16;
            C0.e(6, 0, c0127p3, androidx.compose.foundation.layout.a.p(nVar, f10, 0.0f, 2));
            boolean zA2 = E2.l.a((String) interfaceC0102c0.getValue(), "root");
            V.h hVar = V.b.f3671n;
            j4 j4Var = this.f4345d;
            final S2 s3 = this.f4351j;
            if (zA2) {
                c0127p3.V(-1640552783);
                boolean zContains = j4Var.f4699d.getLikedTrackIds().contains(track.getId());
                List list = j4Var.f4702g;
                if (list != null && list.isEmpty()) {
                    z3 = false;
                    break;
                }
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z3 = false;
                        break;
                    }
                    if (E2.l.a(((DownloadRecord) it.next()).getTrackId(), track.getId())) {
                        z3 = true;
                        break;
                    }
                }
                boolean zContains2 = j4Var.f4705j.contains(track.getId());
                Float f11 = (Float) j4Var.f4706k.get(track.getId());
                int iFloatValue = (int) ((f11 != null ? f11.floatValue() : 0.0f) * 100);
                float f12 = 8;
                V.q qVarO = androidx.compose.foundation.layout.a.o(AbstractC0551d.r(androidx.compose.foundation.layout.a.h(nVar, 1.0f), AbstractC0551d.o(c0127p3)), f6, f12);
                C0798w c0798wA3 = AbstractC0796u.a(AbstractC0785i.f10861c, gVar, c0127p3, 0);
                int i10 = c0127p3.f2059P;
                InterfaceC0124n0 interfaceC0124n0N4 = c0127p3.n();
                V.q qVarD4 = V.a.d(c0127p3, qVarO);
                InterfaceC0812k.f11355c.getClass();
                C0810i c0810i2 = C0811j.f11347b;
                c0127p3.Z();
                if (c0127p3.f2058O) {
                    c0127p3.m(c0810i2);
                } else {
                    c0127p3.i0();
                }
                C0809h c0809h5 = C0811j.f11351f;
                C0103d.V(c0809h5, c0127p3, c0798wA3);
                C0809h c0809h6 = C0811j.f11350e;
                C0103d.V(c0809h6, c0127p3, interfaceC0124n0N4);
                C0809h c0809h7 = C0811j.f11352g;
                if (c0127p3.f2058O) {
                    f4 = f6;
                } else {
                    f4 = f6;
                    if (!E2.l.a(c0127p3.L(), Integer.valueOf(i10))) {
                    }
                    C0809h c0809h8 = C0811j.f11349d;
                    C0103d.V(c0809h8, c0127p3, qVarD4);
                    C0621f c0621fK = p3.l.K();
                    c0127p3.V(793907768);
                    zI = c0127p3.i(s3) | c0127p3.i(track) | c0127p3.g(aVar7);
                    objL = c0127p3.L();
                    if (zI) {
                        w3 = w8;
                    } else {
                        w3 = w8;
                        if (objL == w3) {
                            w4 = w3;
                        }
                        c0127p3.q(false);
                        float f13 = f4;
                        w5 = w4;
                        android.support.v4.media.session.b.f(c0621fK, "Play next", null, false, null, (D2.a) objL, c0127p3, 48, 28);
                        C0621f c0621fT = p046m0.d.T();
                        c0127p3.V(793911258);
                        zI2 = c0127p3.i(s3) | c0127p3.i(track) | c0127p3.g(aVar7);
                        objL2 = c0127p3.L();
                        if (zI2 || objL2 == w5) {
                            final int i11 = 1;
                            objL2 = new D2.a() { // from class: V1.V2
                                /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                                 */
                                @Override // D2.a
                                public final Object a() {
                                    MediaController mediaController;
                                    Object value;
                                    j4 j4Var2;
                                    switch (i11) {
                                        case 0:
                                            String id = track.getId();
                                            S2 s4 = s3;
                                            s4.getClass();
                                            E2.l.e("trackId", id);
                                            MediaController mediaController2 = s4.f4235u;
                                            if (mediaController2 != null) {
                                                T2.Q q4 = s4.f4227m;
                                                j4 j4Var3 = (j4) q4.getValue();
                                                Track track2 = (Track) j4Var3.f4700e.get(id);
                                                if (track2 != null) {
                                                    List list2 = j4Var3.f4681H;
                                                    if (list2.isEmpty()) {
                                                        s4.K(id, p016e1.f.l(id));
                                                    } else {
                                                        String str4 = j4Var3.E;
                                                        if (N2.o.G0(str4)) {
                                                            s4.K(id, p016e1.f.l(id));
                                                        } else if (id.equals(str4)) {
                                                            s4.Z("Already playing now", "default");
                                                        } else {
                                                            ArrayList arrayListZ = p067r2.l.Z(list2);
                                                            int iIndexOf = arrayListZ.indexOf(id);
                                                            if (iIndexOf >= 0) {
                                                                arrayListZ.remove(iIndexOf);
                                                                mediaController2.removeMediaItem(iIndexOf);
                                                            }
                                                            int iIndexOf2 = arrayListZ.indexOf(str4);
                                                            int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                            arrayListZ.add(size, id);
                                                            mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                            s4.c0();
                                                            while (true) {
                                                                Object value2 = q4.getValue();
                                                                ArrayList arrayList = arrayListZ;
                                                                if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                                    s4.G();
                                                                    s4.Z("Playing next", "success");
                                                                } else {
                                                                    arrayListZ = arrayList;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            aVar7.a();
                                            break;
                                        case 1:
                                            String id2 = track.getId();
                                            S2 s5 = s3;
                                            s5.getClass();
                                            E2.l.e("trackId", id2);
                                            T2.Q q5 = s5.f4227m;
                                            Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                            if (track3 != null) {
                                                j4 j4Var4 = (j4) q5.getValue();
                                                if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                                    s5.K(id2, p016e1.f.l(id2));
                                                    s5.Z("Added to queue", "success");
                                                } else {
                                                    MediaController mediaController3 = s5.f4235u;
                                                    if (mediaController3 != null) {
                                                        mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                                        do {
                                                            value = q5.getValue();
                                                            j4Var2 = (j4) value;
                                                        } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                                        s5.G();
                                                        s5.Z("Added to queue", "success");
                                                    }
                                                }
                                            }
                                            aVar7.a();
                                            break;
                                        case 2:
                                            s3.d0(track.getId());
                                            aVar7.a();
                                            break;
                                        default:
                                            s3.e0(track.getId());
                                            aVar7.a();
                                            break;
                                    }
                                    return p064q2.y.f10150a;
                                }
                            };
                            c0127p3.f0(objL2);
                        }
                        c0127p3.q(false);
                        android.support.v4.media.session.b.f(c0621fT, "Add to queue", null, false, null, (D2.a) objL2, c0127p3, 48, 28);
                        if (z3) {
                            c0621fY = E1.b.J();
                        } else {
                            c0621fY = G2.a.y();
                        }
                        if (zContains2) {
                            strJ = B.j.j("Downloading… ", "%", iFloatValue);
                        } else if (z3) {
                            strJ = "Remove download";
                        } else {
                            strJ = "Download high quality";
                        }
                        boolean z4 = !zContains2;
                        if (z3) {
                            aVar3 = aVar5;
                            c0518u = new C0518u(aVar3.f5182k);
                        } else {
                            aVar3 = aVar5;
                            c0518u = null;
                        }
                        c0127p3.V(793930270);
                        zI3 = c0127p3.i(s3) | c0127p3.i(track) | c0127p3.g(aVar7);
                        objL3 = c0127p3.L();
                        if (zI3) {
                            w6 = w5;
                        } else {
                            w6 = w5;
                            if (objL3 == w6) {
                                w7 = w6;
                            }
                            c0127p3.q(false);
                            J.W w9 = w7;
                            aVar4 = aVar3;
                            android.support.v4.media.session.b.f(c0621fY, strJ, null, z4, c0518u, (D2.a) objL3, c0127p3, 0, 4);
                            if (zContains) {
                                c0621fE = p3.d.B();
                            } else {
                                c0621fE = p3.l.E();
                            }
                            if (zContains) {
                                str3 = "Remove from Liked Songs";
                            } else {
                                str3 = "Add to Liked Songs";
                            }
                            if (zContains) {
                                c0518u2 = new C0518u(aVar4.f5179h);
                            } else {
                                c0518u2 = null;
                            }
                            c0127p3.V(793942106);
                            zI4 = c0127p3.i(s3) | c0127p3.i(track) | c0127p3.g(aVar7);
                            objL4 = c0127p3.L();
                            if (zI4 || objL4 == w9) {
                                final int i12 = 3;
                                objL4 = new D2.a() { // from class: V1.V2
                                    /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                                     */
                                    @Override // D2.a
                                    public final Object a() {
                                        MediaController mediaController;
                                        Object value;
                                        j4 j4Var2;
                                        switch (i12) {
                                            case 0:
                                                String id = track.getId();
                                                S2 s4 = s3;
                                                s4.getClass();
                                                E2.l.e("trackId", id);
                                                MediaController mediaController2 = s4.f4235u;
                                                if (mediaController2 != null) {
                                                    T2.Q q4 = s4.f4227m;
                                                    j4 j4Var3 = (j4) q4.getValue();
                                                    Track track2 = (Track) j4Var3.f4700e.get(id);
                                                    if (track2 != null) {
                                                        List list2 = j4Var3.f4681H;
                                                        if (list2.isEmpty()) {
                                                            s4.K(id, p016e1.f.l(id));
                                                        } else {
                                                            String str4 = j4Var3.E;
                                                            if (N2.o.G0(str4)) {
                                                                s4.K(id, p016e1.f.l(id));
                                                            } else if (id.equals(str4)) {
                                                                s4.Z("Already playing now", "default");
                                                            } else {
                                                                ArrayList arrayListZ = p067r2.l.Z(list2);
                                                                int iIndexOf = arrayListZ.indexOf(id);
                                                                if (iIndexOf >= 0) {
                                                                    arrayListZ.remove(iIndexOf);
                                                                    mediaController2.removeMediaItem(iIndexOf);
                                                                }
                                                                int iIndexOf2 = arrayListZ.indexOf(str4);
                                                                int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                                arrayListZ.add(size, id);
                                                                mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                                s4.c0();
                                                                while (true) {
                                                                    Object value2 = q4.getValue();
                                                                    ArrayList arrayList = arrayListZ;
                                                                    if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                                        s4.G();
                                                                        s4.Z("Playing next", "success");
                                                                    } else {
                                                                        arrayListZ = arrayList;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                aVar7.a();
                                                break;
                                            case 1:
                                                String id2 = track.getId();
                                                S2 s5 = s3;
                                                s5.getClass();
                                                E2.l.e("trackId", id2);
                                                T2.Q q5 = s5.f4227m;
                                                Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                                if (track3 != null) {
                                                    j4 j4Var4 = (j4) q5.getValue();
                                                    if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                                        s5.K(id2, p016e1.f.l(id2));
                                                        s5.Z("Added to queue", "success");
                                                    } else {
                                                        MediaController mediaController3 = s5.f4235u;
                                                        if (mediaController3 != null) {
                                                            mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                                            do {
                                                                value = q5.getValue();
                                                                j4Var2 = (j4) value;
                                                            } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                                            s5.G();
                                                            s5.Z("Added to queue", "success");
                                                        }
                                                    }
                                                }
                                                aVar7.a();
                                                break;
                                            case 2:
                                                s3.d0(track.getId());
                                                aVar7.a();
                                                break;
                                            default:
                                                s3.e0(track.getId());
                                                aVar7.a();
                                                break;
                                        }
                                        return p064q2.y.f10150a;
                                    }
                                };
                                c0127p3.f0(objL4);
                            }
                            c0127p3.q(false);
                            android.support.v4.media.session.b.f(c0621fE, str3, null, false, c0518u2, (D2.a) objL4, c0127p3, 0, 12);
                            C0621f c0621fP = android.support.v4.media.session.b.P();
                            C0621f c0621fD = p3.l.D();
                            c0127p3.V(793946732);
                            zG = c0127p3.g(interfaceC0102c0);
                            objL5 = c0127p3.L();
                            if (zG || objL5 == w9) {
                                objL5 = new C0267m(interfaceC0102c0, 10);
                                c0127p3.f0(objL5);
                            }
                            c0127p3.q(false);
                            android.support.v4.media.session.b.f(c0621fP, "Add to playlist", c0621fD, false, null, (D2.a) objL5, c0127p3, 48, 24);
                            c0127p3.V(793948569);
                            i4Var = this.f4352k;
                            if (i4Var.f4656b != null) {
                                C0621f c0621fR = E1.b.R();
                                c0127p3.V(793952356);
                                zI6 = c0127p3.i(s3) | c0127p3.g(i4Var) | c0127p3.g(aVar7);
                                objL7 = c0127p3.L();
                                if (zI6 || objL7 == w9) {
                                    objL7 = new P0(s3, i4Var, aVar7, 3);
                                    c0127p3.f0(objL7);
                                }
                                c0127p3.q(false);
                                android.support.v4.media.session.b.f(c0621fR, "Remove from queue", null, false, null, (D2.a) objL7, c0127p3, 48, 28);
                            }
                            c0127p3.q(false);
                            c0127p3.V(793960753);
                            if (i4Var.f4657c != null) {
                                C0621f c0621fR2 = E1.b.R();
                                c0127p3.V(793964788);
                                zI5 = c0127p3.i(s3) | c0127p3.g(i4Var) | c0127p3.i(track) | c0127p3.g(aVar7);
                                objL6 = c0127p3.L();
                                if (zI5 || objL6 == w9) {
                                    objL6 = new C0278o0(s3, (Object) i4Var, track, aVar7, 2);
                                    c0127p3.f0(objL6);
                                }
                                c0127p3.q(false);
                                android.support.v4.media.session.b.f(c0621fR2, "Remove from this playlist", null, false, null, (D2.a) objL6, c0127p3, 48, 28);
                            }
                            c0127p3.q(false);
                            C0.e(6, 0, c0127p3, androidx.compose.foundation.layout.a.o(nVar, f13, f12));
                            V.q qVarO2 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.layout.a.h(nVar, 1.0f), f5, 6);
                            p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.h(f12), hVar, c0127p3, 54);
                            i6 = c0127p3.f2059P;
                            InterfaceC0124n0 interfaceC0124n0N5 = c0127p3.n();
                            V.q qVarD5 = V.a.d(c0127p3, qVarO2);
                            c0127p3.Z();
                            if (c0127p3.f2058O) {
                                c0127p3.m(c0810i2);
                            } else {
                                c0127p3.i0();
                            }
                            C0103d.V(c0809h5, c0127p3, e0VarB2);
                            C0103d.V(c0809h6, c0127p3, interfaceC0124n0N5);
                            if (c0127p3.f2058O || !E2.l.a(c0127p3.L(), Integer.valueOf(i6))) {
                                p046m0.a.h(i6, c0127p3, i6, c0809h7);
                            }
                            C0103d.V(c0809h8, c0127p3, qVarD5);
                            AbstractC0078n.a(G2.a.z(), null, androidx.compose.foundation.layout.a.t(nVar, 14), aVar4.f5175d, c0127p3, 432);
                            albumTitle = track.getAlbumTitle();
                            if (N2.o.G0(albumTitle)) {
                                albumTitle = "Single";
                            }
                            G.M.b(((Object) albumTitle) + " · " + ModelsKt.moodLabel(MoodsKt.resolveTrackMood(track)) + " · AR Stream", null, aVar4.f5175d, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, D0.J.b(bVar2.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p3, 0, 3120, 55290);
                            c0127p3.q(true);
                            AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.j(nVar, f7));
                            c0127p3.q(true);
                            c0127p3.q(false);
                            c0127p2 = c0127p3;
                        }
                        w7 = w6;
                        final int i13 = 2;
                        objL3 = new D2.a() { // from class: V1.V2
                            /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                            /* JADX WARN: Type inference fix 'apply assigned field type' failed
                            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                             */
                            @Override // D2.a
                            public final Object a() {
                                MediaController mediaController;
                                Object value;
                                j4 j4Var2;
                                switch (i13) {
                                    case 0:
                                        String id = track.getId();
                                        S2 s4 = s3;
                                        s4.getClass();
                                        E2.l.e("trackId", id);
                                        MediaController mediaController2 = s4.f4235u;
                                        if (mediaController2 != null) {
                                            T2.Q q4 = s4.f4227m;
                                            j4 j4Var3 = (j4) q4.getValue();
                                            Track track2 = (Track) j4Var3.f4700e.get(id);
                                            if (track2 != null) {
                                                List list2 = j4Var3.f4681H;
                                                if (list2.isEmpty()) {
                                                    s4.K(id, p016e1.f.l(id));
                                                } else {
                                                    String str4 = j4Var3.E;
                                                    if (N2.o.G0(str4)) {
                                                        s4.K(id, p016e1.f.l(id));
                                                    } else if (id.equals(str4)) {
                                                        s4.Z("Already playing now", "default");
                                                    } else {
                                                        ArrayList arrayListZ = p067r2.l.Z(list2);
                                                        int iIndexOf = arrayListZ.indexOf(id);
                                                        if (iIndexOf >= 0) {
                                                            arrayListZ.remove(iIndexOf);
                                                            mediaController2.removeMediaItem(iIndexOf);
                                                        }
                                                        int iIndexOf2 = arrayListZ.indexOf(str4);
                                                        int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                        arrayListZ.add(size, id);
                                                        mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                        s4.c0();
                                                        while (true) {
                                                            Object value2 = q4.getValue();
                                                            ArrayList arrayList = arrayListZ;
                                                            if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                                s4.G();
                                                                s4.Z("Playing next", "success");
                                                            } else {
                                                                arrayListZ = arrayList;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        aVar7.a();
                                        break;
                                    case 1:
                                        String id2 = track.getId();
                                        S2 s5 = s3;
                                        s5.getClass();
                                        E2.l.e("trackId", id2);
                                        T2.Q q5 = s5.f4227m;
                                        Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                        if (track3 != null) {
                                            j4 j4Var4 = (j4) q5.getValue();
                                            if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                                s5.K(id2, p016e1.f.l(id2));
                                                s5.Z("Added to queue", "success");
                                            } else {
                                                MediaController mediaController3 = s5.f4235u;
                                                if (mediaController3 != null) {
                                                    mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                                    do {
                                                        value = q5.getValue();
                                                        j4Var2 = (j4) value;
                                                    } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                                    s5.G();
                                                    s5.Z("Added to queue", "success");
                                                }
                                            }
                                        }
                                        aVar7.a();
                                        break;
                                    case 2:
                                        s3.d0(track.getId());
                                        aVar7.a();
                                        break;
                                    default:
                                        s3.e0(track.getId());
                                        aVar7.a();
                                        break;
                                }
                                return p064q2.y.f10150a;
                            }
                        };
                        c0127p3.f0(objL3);
                        c0127p3.q(false);
                        J.W w10 = w7;
                        aVar4 = aVar3;
                        android.support.v4.media.session.b.f(c0621fY, strJ, null, z4, c0518u, (D2.a) objL3, c0127p3, 0, 4);
                        if (zContains) {
                            c0621fE = p3.d.B();
                        } else {
                            c0621fE = p3.l.E();
                        }
                        if (zContains) {
                            str3 = "Remove from Liked Songs";
                        } else {
                            str3 = "Add to Liked Songs";
                        }
                        if (zContains) {
                            c0518u2 = new C0518u(aVar4.f5179h);
                        } else {
                            c0518u2 = null;
                        }
                        c0127p3.V(793942106);
                        zI4 = c0127p3.i(s3) | c0127p3.i(track) | c0127p3.g(aVar7);
                        objL4 = c0127p3.L();
                        if (zI4) {
                            final int i14 = 3;
                            objL4 = new D2.a() { // from class: V1.V2
                                /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                                 */
                                @Override // D2.a
                                public final Object a() {
                                    MediaController mediaController;
                                    Object value;
                                    j4 j4Var2;
                                    switch (i14) {
                                        case 0:
                                            String id = track.getId();
                                            S2 s4 = s3;
                                            s4.getClass();
                                            E2.l.e("trackId", id);
                                            MediaController mediaController2 = s4.f4235u;
                                            if (mediaController2 != null) {
                                                T2.Q q4 = s4.f4227m;
                                                j4 j4Var3 = (j4) q4.getValue();
                                                Track track2 = (Track) j4Var3.f4700e.get(id);
                                                if (track2 != null) {
                                                    List list2 = j4Var3.f4681H;
                                                    if (list2.isEmpty()) {
                                                        s4.K(id, p016e1.f.l(id));
                                                    } else {
                                                        String str4 = j4Var3.E;
                                                        if (N2.o.G0(str4)) {
                                                            s4.K(id, p016e1.f.l(id));
                                                        } else if (id.equals(str4)) {
                                                            s4.Z("Already playing now", "default");
                                                        } else {
                                                            ArrayList arrayListZ = p067r2.l.Z(list2);
                                                            int iIndexOf = arrayListZ.indexOf(id);
                                                            if (iIndexOf >= 0) {
                                                                arrayListZ.remove(iIndexOf);
                                                                mediaController2.removeMediaItem(iIndexOf);
                                                            }
                                                            int iIndexOf2 = arrayListZ.indexOf(str4);
                                                            int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                            arrayListZ.add(size, id);
                                                            mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                            s4.c0();
                                                            while (true) {
                                                                Object value2 = q4.getValue();
                                                                ArrayList arrayList = arrayListZ;
                                                                if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                                    s4.G();
                                                                    s4.Z("Playing next", "success");
                                                                } else {
                                                                    arrayListZ = arrayList;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            aVar7.a();
                                            break;
                                        case 1:
                                            String id2 = track.getId();
                                            S2 s5 = s3;
                                            s5.getClass();
                                            E2.l.e("trackId", id2);
                                            T2.Q q5 = s5.f4227m;
                                            Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                            if (track3 != null) {
                                                j4 j4Var4 = (j4) q5.getValue();
                                                if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                                    s5.K(id2, p016e1.f.l(id2));
                                                    s5.Z("Added to queue", "success");
                                                } else {
                                                    MediaController mediaController3 = s5.f4235u;
                                                    if (mediaController3 != null) {
                                                        mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                                        do {
                                                            value = q5.getValue();
                                                            j4Var2 = (j4) value;
                                                        } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                                        s5.G();
                                                        s5.Z("Added to queue", "success");
                                                    }
                                                }
                                            }
                                            aVar7.a();
                                            break;
                                        case 2:
                                            s3.d0(track.getId());
                                            aVar7.a();
                                            break;
                                        default:
                                            s3.e0(track.getId());
                                            aVar7.a();
                                            break;
                                    }
                                    return p064q2.y.f10150a;
                                }
                            };
                            c0127p3.f0(objL4);
                        } else {
                            final int i15 = 3;
                            objL4 = new D2.a() { // from class: V1.V2
                                /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                                 */
                                @Override // D2.a
                                public final Object a() {
                                    MediaController mediaController;
                                    Object value;
                                    j4 j4Var2;
                                    switch (i15) {
                                        case 0:
                                            String id = track.getId();
                                            S2 s4 = s3;
                                            s4.getClass();
                                            E2.l.e("trackId", id);
                                            MediaController mediaController2 = s4.f4235u;
                                            if (mediaController2 != null) {
                                                T2.Q q4 = s4.f4227m;
                                                j4 j4Var3 = (j4) q4.getValue();
                                                Track track2 = (Track) j4Var3.f4700e.get(id);
                                                if (track2 != null) {
                                                    List list2 = j4Var3.f4681H;
                                                    if (list2.isEmpty()) {
                                                        s4.K(id, p016e1.f.l(id));
                                                    } else {
                                                        String str4 = j4Var3.E;
                                                        if (N2.o.G0(str4)) {
                                                            s4.K(id, p016e1.f.l(id));
                                                        } else if (id.equals(str4)) {
                                                            s4.Z("Already playing now", "default");
                                                        } else {
                                                            ArrayList arrayListZ = p067r2.l.Z(list2);
                                                            int iIndexOf = arrayListZ.indexOf(id);
                                                            if (iIndexOf >= 0) {
                                                                arrayListZ.remove(iIndexOf);
                                                                mediaController2.removeMediaItem(iIndexOf);
                                                            }
                                                            int iIndexOf2 = arrayListZ.indexOf(str4);
                                                            int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                            arrayListZ.add(size, id);
                                                            mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                            s4.c0();
                                                            while (true) {
                                                                Object value2 = q4.getValue();
                                                                ArrayList arrayList = arrayListZ;
                                                                if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                                    s4.G();
                                                                    s4.Z("Playing next", "success");
                                                                } else {
                                                                    arrayListZ = arrayList;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            aVar7.a();
                                            break;
                                        case 1:
                                            String id2 = track.getId();
                                            S2 s5 = s3;
                                            s5.getClass();
                                            E2.l.e("trackId", id2);
                                            T2.Q q5 = s5.f4227m;
                                            Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                            if (track3 != null) {
                                                j4 j4Var4 = (j4) q5.getValue();
                                                if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                                    s5.K(id2, p016e1.f.l(id2));
                                                    s5.Z("Added to queue", "success");
                                                } else {
                                                    MediaController mediaController3 = s5.f4235u;
                                                    if (mediaController3 != null) {
                                                        mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                                        do {
                                                            value = q5.getValue();
                                                            j4Var2 = (j4) value;
                                                        } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                                        s5.G();
                                                        s5.Z("Added to queue", "success");
                                                    }
                                                }
                                            }
                                            aVar7.a();
                                            break;
                                        case 2:
                                            s3.d0(track.getId());
                                            aVar7.a();
                                            break;
                                        default:
                                            s3.e0(track.getId());
                                            aVar7.a();
                                            break;
                                    }
                                    return p064q2.y.f10150a;
                                }
                            };
                            c0127p3.f0(objL4);
                        }
                        c0127p3.q(false);
                        android.support.v4.media.session.b.f(c0621fE, str3, null, false, c0518u2, (D2.a) objL4, c0127p3, 0, 12);
                        C0621f c0621fP2 = android.support.v4.media.session.b.P();
                        C0621f c0621fD2 = p3.l.D();
                        c0127p3.V(793946732);
                        zG = c0127p3.g(interfaceC0102c0);
                        objL5 = c0127p3.L();
                        if (zG) {
                            objL5 = new C0267m(interfaceC0102c0, 10);
                            c0127p3.f0(objL5);
                        } else {
                            objL5 = new C0267m(interfaceC0102c0, 10);
                            c0127p3.f0(objL5);
                        }
                        c0127p3.q(false);
                        android.support.v4.media.session.b.f(c0621fP2, "Add to playlist", c0621fD2, false, null, (D2.a) objL5, c0127p3, 48, 24);
                        c0127p3.V(793948569);
                        i4Var = this.f4352k;
                        if (i4Var.f4656b != null) {
                            C0621f c0621fR3 = E1.b.R();
                            c0127p3.V(793952356);
                            zI6 = c0127p3.i(s3) | c0127p3.g(i4Var) | c0127p3.g(aVar7);
                            objL7 = c0127p3.L();
                            if (zI6) {
                                objL7 = new P0(s3, i4Var, aVar7, 3);
                                c0127p3.f0(objL7);
                            } else {
                                objL7 = new P0(s3, i4Var, aVar7, 3);
                                c0127p3.f0(objL7);
                            }
                            c0127p3.q(false);
                            android.support.v4.media.session.b.f(c0621fR3, "Remove from queue", null, false, null, (D2.a) objL7, c0127p3, 48, 28);
                        }
                        c0127p3.q(false);
                        c0127p3.V(793960753);
                        if (i4Var.f4657c != null) {
                            C0621f c0621fR4 = E1.b.R();
                            c0127p3.V(793964788);
                            zI5 = c0127p3.i(s3) | c0127p3.g(i4Var) | c0127p3.i(track) | c0127p3.g(aVar7);
                            objL6 = c0127p3.L();
                            if (zI5) {
                                objL6 = new C0278o0(s3, (Object) i4Var, track, aVar7, 2);
                                c0127p3.f0(objL6);
                            } else {
                                objL6 = new C0278o0(s3, (Object) i4Var, track, aVar7, 2);
                                c0127p3.f0(objL6);
                            }
                            c0127p3.q(false);
                            android.support.v4.media.session.b.f(c0621fR4, "Remove from this playlist", null, false, null, (D2.a) objL6, c0127p3, 48, 28);
                        }
                        c0127p3.q(false);
                        C0.e(6, 0, c0127p3, androidx.compose.foundation.layout.a.o(nVar, f13, f12));
                        V.q qVarO3 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.layout.a.h(nVar, 1.0f), f5, 6);
                        p072t.e0 e0VarB3 = p072t.d0.b(AbstractC0785i.h(f12), hVar, c0127p3, 54);
                        i6 = c0127p3.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N6 = c0127p3.n();
                        V.q qVarD6 = V.a.d(c0127p3, qVarO3);
                        c0127p3.Z();
                        if (c0127p3.f2058O) {
                            c0127p3.m(c0810i2);
                        } else {
                            c0127p3.i0();
                        }
                        C0103d.V(c0809h5, c0127p3, e0VarB3);
                        C0103d.V(c0809h6, c0127p3, interfaceC0124n0N6);
                        if (c0127p3.f2058O) {
                            p046m0.a.h(i6, c0127p3, i6, c0809h7);
                        } else {
                            p046m0.a.h(i6, c0127p3, i6, c0809h7);
                        }
                        C0103d.V(c0809h8, c0127p3, qVarD6);
                        AbstractC0078n.a(G2.a.z(), null, androidx.compose.foundation.layout.a.t(nVar, 14), aVar4.f5175d, c0127p3, 432);
                        albumTitle = track.getAlbumTitle();
                        if (N2.o.G0(albumTitle)) {
                            albumTitle = "Single";
                        }
                        G.M.b(((Object) albumTitle) + " · " + ModelsKt.moodLabel(MoodsKt.resolveTrackMood(track)) + " · AR Stream", null, aVar4.f5175d, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, D0.J.b(bVar2.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p3, 0, 3120, 55290);
                        c0127p3.q(true);
                        AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.j(nVar, f7));
                        c0127p3.q(true);
                        c0127p3.q(false);
                        c0127p2 = c0127p3;
                    }
                    w4 = w3;
                    final int i16 = 0;
                    objL = new D2.a() { // from class: V1.V2
                        /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        @Override // D2.a
                        public final Object a() {
                            MediaController mediaController;
                            Object value;
                            j4 j4Var2;
                            switch (i16) {
                                case 0:
                                    String id = track.getId();
                                    S2 s4 = s3;
                                    s4.getClass();
                                    E2.l.e("trackId", id);
                                    MediaController mediaController2 = s4.f4235u;
                                    if (mediaController2 != null) {
                                        T2.Q q4 = s4.f4227m;
                                        j4 j4Var3 = (j4) q4.getValue();
                                        Track track2 = (Track) j4Var3.f4700e.get(id);
                                        if (track2 != null) {
                                            List list2 = j4Var3.f4681H;
                                            if (list2.isEmpty()) {
                                                s4.K(id, p016e1.f.l(id));
                                            } else {
                                                String str4 = j4Var3.E;
                                                if (N2.o.G0(str4)) {
                                                    s4.K(id, p016e1.f.l(id));
                                                } else if (id.equals(str4)) {
                                                    s4.Z("Already playing now", "default");
                                                } else {
                                                    ArrayList arrayListZ = p067r2.l.Z(list2);
                                                    int iIndexOf = arrayListZ.indexOf(id);
                                                    if (iIndexOf >= 0) {
                                                        arrayListZ.remove(iIndexOf);
                                                        mediaController2.removeMediaItem(iIndexOf);
                                                    }
                                                    int iIndexOf2 = arrayListZ.indexOf(str4);
                                                    int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                    arrayListZ.add(size, id);
                                                    mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                    s4.c0();
                                                    while (true) {
                                                        Object value2 = q4.getValue();
                                                        ArrayList arrayList = arrayListZ;
                                                        if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                            s4.G();
                                                            s4.Z("Playing next", "success");
                                                        } else {
                                                            arrayListZ = arrayList;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    aVar7.a();
                                    break;
                                case 1:
                                    String id2 = track.getId();
                                    S2 s5 = s3;
                                    s5.getClass();
                                    E2.l.e("trackId", id2);
                                    T2.Q q5 = s5.f4227m;
                                    Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                    if (track3 != null) {
                                        j4 j4Var4 = (j4) q5.getValue();
                                        if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                            s5.K(id2, p016e1.f.l(id2));
                                            s5.Z("Added to queue", "success");
                                        } else {
                                            MediaController mediaController3 = s5.f4235u;
                                            if (mediaController3 != null) {
                                                mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                                do {
                                                    value = q5.getValue();
                                                    j4Var2 = (j4) value;
                                                } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                                s5.G();
                                                s5.Z("Added to queue", "success");
                                            }
                                        }
                                    }
                                    aVar7.a();
                                    break;
                                case 2:
                                    s3.d0(track.getId());
                                    aVar7.a();
                                    break;
                                default:
                                    s3.e0(track.getId());
                                    aVar7.a();
                                    break;
                            }
                            return p064q2.y.f10150a;
                        }
                    };
                    c0127p3.f0(objL);
                    c0127p3.q(false);
                    float f14 = f4;
                    w5 = w4;
                    android.support.v4.media.session.b.f(c0621fK, "Play next", null, false, null, (D2.a) objL, c0127p3, 48, 28);
                    C0621f c0621fT2 = p046m0.d.T();
                    c0127p3.V(793911258);
                    zI2 = c0127p3.i(s3) | c0127p3.i(track) | c0127p3.g(aVar7);
                    objL2 = c0127p3.L();
                    if (zI2) {
                        final int i17 = 1;
                        objL2 = new D2.a() { // from class: V1.V2
                            /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                            /* JADX WARN: Type inference fix 'apply assigned field type' failed
                            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                             */
                            @Override // D2.a
                            public final Object a() {
                                MediaController mediaController;
                                Object value;
                                j4 j4Var2;
                                switch (i17) {
                                    case 0:
                                        String id = track.getId();
                                        S2 s4 = s3;
                                        s4.getClass();
                                        E2.l.e("trackId", id);
                                        MediaController mediaController2 = s4.f4235u;
                                        if (mediaController2 != null) {
                                            T2.Q q4 = s4.f4227m;
                                            j4 j4Var3 = (j4) q4.getValue();
                                            Track track2 = (Track) j4Var3.f4700e.get(id);
                                            if (track2 != null) {
                                                List list2 = j4Var3.f4681H;
                                                if (list2.isEmpty()) {
                                                    s4.K(id, p016e1.f.l(id));
                                                } else {
                                                    String str4 = j4Var3.E;
                                                    if (N2.o.G0(str4)) {
                                                        s4.K(id, p016e1.f.l(id));
                                                    } else if (id.equals(str4)) {
                                                        s4.Z("Already playing now", "default");
                                                    } else {
                                                        ArrayList arrayListZ = p067r2.l.Z(list2);
                                                        int iIndexOf = arrayListZ.indexOf(id);
                                                        if (iIndexOf >= 0) {
                                                            arrayListZ.remove(iIndexOf);
                                                            mediaController2.removeMediaItem(iIndexOf);
                                                        }
                                                        int iIndexOf2 = arrayListZ.indexOf(str4);
                                                        int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                        arrayListZ.add(size, id);
                                                        mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                        s4.c0();
                                                        while (true) {
                                                            Object value2 = q4.getValue();
                                                            ArrayList arrayList = arrayListZ;
                                                            if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                                s4.G();
                                                                s4.Z("Playing next", "success");
                                                            } else {
                                                                arrayListZ = arrayList;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        aVar7.a();
                                        break;
                                    case 1:
                                        String id2 = track.getId();
                                        S2 s5 = s3;
                                        s5.getClass();
                                        E2.l.e("trackId", id2);
                                        T2.Q q5 = s5.f4227m;
                                        Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                        if (track3 != null) {
                                            j4 j4Var4 = (j4) q5.getValue();
                                            if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                                s5.K(id2, p016e1.f.l(id2));
                                                s5.Z("Added to queue", "success");
                                            } else {
                                                MediaController mediaController3 = s5.f4235u;
                                                if (mediaController3 != null) {
                                                    mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                                    do {
                                                        value = q5.getValue();
                                                        j4Var2 = (j4) value;
                                                    } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                                    s5.G();
                                                    s5.Z("Added to queue", "success");
                                                }
                                            }
                                        }
                                        aVar7.a();
                                        break;
                                    case 2:
                                        s3.d0(track.getId());
                                        aVar7.a();
                                        break;
                                    default:
                                        s3.e0(track.getId());
                                        aVar7.a();
                                        break;
                                }
                                return p064q2.y.f10150a;
                            }
                        };
                        c0127p3.f0(objL2);
                    } else {
                        final int i18 = 1;
                        objL2 = new D2.a() { // from class: V1.V2
                            /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                            /* JADX WARN: Type inference fix 'apply assigned field type' failed
                            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                             */
                            @Override // D2.a
                            public final Object a() {
                                MediaController mediaController;
                                Object value;
                                j4 j4Var2;
                                switch (i18) {
                                    case 0:
                                        String id = track.getId();
                                        S2 s4 = s3;
                                        s4.getClass();
                                        E2.l.e("trackId", id);
                                        MediaController mediaController2 = s4.f4235u;
                                        if (mediaController2 != null) {
                                            T2.Q q4 = s4.f4227m;
                                            j4 j4Var3 = (j4) q4.getValue();
                                            Track track2 = (Track) j4Var3.f4700e.get(id);
                                            if (track2 != null) {
                                                List list2 = j4Var3.f4681H;
                                                if (list2.isEmpty()) {
                                                    s4.K(id, p016e1.f.l(id));
                                                } else {
                                                    String str4 = j4Var3.E;
                                                    if (N2.o.G0(str4)) {
                                                        s4.K(id, p016e1.f.l(id));
                                                    } else if (id.equals(str4)) {
                                                        s4.Z("Already playing now", "default");
                                                    } else {
                                                        ArrayList arrayListZ = p067r2.l.Z(list2);
                                                        int iIndexOf = arrayListZ.indexOf(id);
                                                        if (iIndexOf >= 0) {
                                                            arrayListZ.remove(iIndexOf);
                                                            mediaController2.removeMediaItem(iIndexOf);
                                                        }
                                                        int iIndexOf2 = arrayListZ.indexOf(str4);
                                                        int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                        arrayListZ.add(size, id);
                                                        mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                        s4.c0();
                                                        while (true) {
                                                            Object value2 = q4.getValue();
                                                            ArrayList arrayList = arrayListZ;
                                                            if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                                s4.G();
                                                                s4.Z("Playing next", "success");
                                                            } else {
                                                                arrayListZ = arrayList;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        aVar7.a();
                                        break;
                                    case 1:
                                        String id2 = track.getId();
                                        S2 s5 = s3;
                                        s5.getClass();
                                        E2.l.e("trackId", id2);
                                        T2.Q q5 = s5.f4227m;
                                        Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                        if (track3 != null) {
                                            j4 j4Var4 = (j4) q5.getValue();
                                            if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                                s5.K(id2, p016e1.f.l(id2));
                                                s5.Z("Added to queue", "success");
                                            } else {
                                                MediaController mediaController3 = s5.f4235u;
                                                if (mediaController3 != null) {
                                                    mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                                    do {
                                                        value = q5.getValue();
                                                        j4Var2 = (j4) value;
                                                    } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                                    s5.G();
                                                    s5.Z("Added to queue", "success");
                                                }
                                            }
                                        }
                                        aVar7.a();
                                        break;
                                    case 2:
                                        s3.d0(track.getId());
                                        aVar7.a();
                                        break;
                                    default:
                                        s3.e0(track.getId());
                                        aVar7.a();
                                        break;
                                }
                                return p064q2.y.f10150a;
                            }
                        };
                        c0127p3.f0(objL2);
                    }
                    c0127p3.q(false);
                    android.support.v4.media.session.b.f(c0621fT2, "Add to queue", null, false, null, (D2.a) objL2, c0127p3, 48, 28);
                    if (z3) {
                        c0621fY = E1.b.J();
                    } else {
                        c0621fY = G2.a.y();
                    }
                    if (zContains2) {
                        strJ = B.j.j("Downloading… ", "%", iFloatValue);
                    } else if (z3) {
                        strJ = "Remove download";
                    } else {
                        strJ = "Download high quality";
                    }
                    boolean z5 = !zContains2;
                    if (z3) {
                        aVar3 = aVar5;
                        c0518u = new C0518u(aVar3.f5182k);
                    } else {
                        aVar3 = aVar5;
                        c0518u = null;
                    }
                    c0127p3.V(793930270);
                    zI3 = c0127p3.i(s3) | c0127p3.i(track) | c0127p3.g(aVar7);
                    objL3 = c0127p3.L();
                    if (zI3) {
                        w6 = w5;
                        if (objL3 == w6) {
                            w7 = w6;
                        }
                        c0127p3.q(false);
                        J.W w11 = w7;
                        aVar4 = aVar3;
                        android.support.v4.media.session.b.f(c0621fY, strJ, null, z5, c0518u, (D2.a) objL3, c0127p3, 0, 4);
                        if (zContains) {
                            c0621fE = p3.d.B();
                        } else {
                            c0621fE = p3.l.E();
                        }
                        if (zContains) {
                            str3 = "Remove from Liked Songs";
                        } else {
                            str3 = "Add to Liked Songs";
                        }
                        if (zContains) {
                            c0518u2 = new C0518u(aVar4.f5179h);
                        } else {
                            c0518u2 = null;
                        }
                        c0127p3.V(793942106);
                        zI4 = c0127p3.i(s3) | c0127p3.i(track) | c0127p3.g(aVar7);
                        objL4 = c0127p3.L();
                        if (zI4) {
                            final int i19 = 3;
                            objL4 = new D2.a() { // from class: V1.V2
                                /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                                 */
                                @Override // D2.a
                                public final Object a() {
                                    MediaController mediaController;
                                    Object value;
                                    j4 j4Var2;
                                    switch (i19) {
                                        case 0:
                                            String id = track.getId();
                                            S2 s4 = s3;
                                            s4.getClass();
                                            E2.l.e("trackId", id);
                                            MediaController mediaController2 = s4.f4235u;
                                            if (mediaController2 != null) {
                                                T2.Q q4 = s4.f4227m;
                                                j4 j4Var3 = (j4) q4.getValue();
                                                Track track2 = (Track) j4Var3.f4700e.get(id);
                                                if (track2 != null) {
                                                    List list2 = j4Var3.f4681H;
                                                    if (list2.isEmpty()) {
                                                        s4.K(id, p016e1.f.l(id));
                                                    } else {
                                                        String str4 = j4Var3.E;
                                                        if (N2.o.G0(str4)) {
                                                            s4.K(id, p016e1.f.l(id));
                                                        } else if (id.equals(str4)) {
                                                            s4.Z("Already playing now", "default");
                                                        } else {
                                                            ArrayList arrayListZ = p067r2.l.Z(list2);
                                                            int iIndexOf = arrayListZ.indexOf(id);
                                                            if (iIndexOf >= 0) {
                                                                arrayListZ.remove(iIndexOf);
                                                                mediaController2.removeMediaItem(iIndexOf);
                                                            }
                                                            int iIndexOf2 = arrayListZ.indexOf(str4);
                                                            int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                            arrayListZ.add(size, id);
                                                            mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                            s4.c0();
                                                            while (true) {
                                                                Object value2 = q4.getValue();
                                                                ArrayList arrayList = arrayListZ;
                                                                if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                                    s4.G();
                                                                    s4.Z("Playing next", "success");
                                                                } else {
                                                                    arrayListZ = arrayList;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            aVar7.a();
                                            break;
                                        case 1:
                                            String id2 = track.getId();
                                            S2 s5 = s3;
                                            s5.getClass();
                                            E2.l.e("trackId", id2);
                                            T2.Q q5 = s5.f4227m;
                                            Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                            if (track3 != null) {
                                                j4 j4Var4 = (j4) q5.getValue();
                                                if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                                    s5.K(id2, p016e1.f.l(id2));
                                                    s5.Z("Added to queue", "success");
                                                } else {
                                                    MediaController mediaController3 = s5.f4235u;
                                                    if (mediaController3 != null) {
                                                        mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                                        do {
                                                            value = q5.getValue();
                                                            j4Var2 = (j4) value;
                                                        } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                                        s5.G();
                                                        s5.Z("Added to queue", "success");
                                                    }
                                                }
                                            }
                                            aVar7.a();
                                            break;
                                        case 2:
                                            s3.d0(track.getId());
                                            aVar7.a();
                                            break;
                                        default:
                                            s3.e0(track.getId());
                                            aVar7.a();
                                            break;
                                    }
                                    return p064q2.y.f10150a;
                                }
                            };
                            c0127p3.f0(objL4);
                        } else {
                            final int i110 = 3;
                            objL4 = new D2.a() { // from class: V1.V2
                                /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                                 */
                                @Override // D2.a
                                public final Object a() {
                                    MediaController mediaController;
                                    Object value;
                                    j4 j4Var2;
                                    switch (i110) {
                                        case 0:
                                            String id = track.getId();
                                            S2 s4 = s3;
                                            s4.getClass();
                                            E2.l.e("trackId", id);
                                            MediaController mediaController2 = s4.f4235u;
                                            if (mediaController2 != null) {
                                                T2.Q q4 = s4.f4227m;
                                                j4 j4Var3 = (j4) q4.getValue();
                                                Track track2 = (Track) j4Var3.f4700e.get(id);
                                                if (track2 != null) {
                                                    List list2 = j4Var3.f4681H;
                                                    if (list2.isEmpty()) {
                                                        s4.K(id, p016e1.f.l(id));
                                                    } else {
                                                        String str4 = j4Var3.E;
                                                        if (N2.o.G0(str4)) {
                                                            s4.K(id, p016e1.f.l(id));
                                                        } else if (id.equals(str4)) {
                                                            s4.Z("Already playing now", "default");
                                                        } else {
                                                            ArrayList arrayListZ = p067r2.l.Z(list2);
                                                            int iIndexOf = arrayListZ.indexOf(id);
                                                            if (iIndexOf >= 0) {
                                                                arrayListZ.remove(iIndexOf);
                                                                mediaController2.removeMediaItem(iIndexOf);
                                                            }
                                                            int iIndexOf2 = arrayListZ.indexOf(str4);
                                                            int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                            arrayListZ.add(size, id);
                                                            mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                            s4.c0();
                                                            while (true) {
                                                                Object value2 = q4.getValue();
                                                                ArrayList arrayList = arrayListZ;
                                                                if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                                    s4.G();
                                                                    s4.Z("Playing next", "success");
                                                                } else {
                                                                    arrayListZ = arrayList;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            aVar7.a();
                                            break;
                                        case 1:
                                            String id2 = track.getId();
                                            S2 s5 = s3;
                                            s5.getClass();
                                            E2.l.e("trackId", id2);
                                            T2.Q q5 = s5.f4227m;
                                            Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                            if (track3 != null) {
                                                j4 j4Var4 = (j4) q5.getValue();
                                                if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                                    s5.K(id2, p016e1.f.l(id2));
                                                    s5.Z("Added to queue", "success");
                                                } else {
                                                    MediaController mediaController3 = s5.f4235u;
                                                    if (mediaController3 != null) {
                                                        mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                                        do {
                                                            value = q5.getValue();
                                                            j4Var2 = (j4) value;
                                                        } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                                        s5.G();
                                                        s5.Z("Added to queue", "success");
                                                    }
                                                }
                                            }
                                            aVar7.a();
                                            break;
                                        case 2:
                                            s3.d0(track.getId());
                                            aVar7.a();
                                            break;
                                        default:
                                            s3.e0(track.getId());
                                            aVar7.a();
                                            break;
                                    }
                                    return p064q2.y.f10150a;
                                }
                            };
                            c0127p3.f0(objL4);
                        }
                        c0127p3.q(false);
                        android.support.v4.media.session.b.f(c0621fE, str3, null, false, c0518u2, (D2.a) objL4, c0127p3, 0, 12);
                        C0621f c0621fP3 = android.support.v4.media.session.b.P();
                        C0621f c0621fD3 = p3.l.D();
                        c0127p3.V(793946732);
                        zG = c0127p3.g(interfaceC0102c0);
                        objL5 = c0127p3.L();
                        if (zG) {
                            objL5 = new C0267m(interfaceC0102c0, 10);
                            c0127p3.f0(objL5);
                        } else {
                            objL5 = new C0267m(interfaceC0102c0, 10);
                            c0127p3.f0(objL5);
                        }
                        c0127p3.q(false);
                        android.support.v4.media.session.b.f(c0621fP3, "Add to playlist", c0621fD3, false, null, (D2.a) objL5, c0127p3, 48, 24);
                        c0127p3.V(793948569);
                        i4Var = this.f4352k;
                        if (i4Var.f4656b != null) {
                            C0621f c0621fR5 = E1.b.R();
                            c0127p3.V(793952356);
                            zI6 = c0127p3.i(s3) | c0127p3.g(i4Var) | c0127p3.g(aVar7);
                            objL7 = c0127p3.L();
                            if (zI6) {
                                objL7 = new P0(s3, i4Var, aVar7, 3);
                                c0127p3.f0(objL7);
                            } else {
                                objL7 = new P0(s3, i4Var, aVar7, 3);
                                c0127p3.f0(objL7);
                            }
                            c0127p3.q(false);
                            android.support.v4.media.session.b.f(c0621fR5, "Remove from queue", null, false, null, (D2.a) objL7, c0127p3, 48, 28);
                        }
                        c0127p3.q(false);
                        c0127p3.V(793960753);
                        if (i4Var.f4657c != null) {
                            C0621f c0621fR6 = E1.b.R();
                            c0127p3.V(793964788);
                            zI5 = c0127p3.i(s3) | c0127p3.g(i4Var) | c0127p3.i(track) | c0127p3.g(aVar7);
                            objL6 = c0127p3.L();
                            if (zI5) {
                                objL6 = new C0278o0(s3, (Object) i4Var, track, aVar7, 2);
                                c0127p3.f0(objL6);
                            } else {
                                objL6 = new C0278o0(s3, (Object) i4Var, track, aVar7, 2);
                                c0127p3.f0(objL6);
                            }
                            c0127p3.q(false);
                            android.support.v4.media.session.b.f(c0621fR6, "Remove from this playlist", null, false, null, (D2.a) objL6, c0127p3, 48, 28);
                        }
                        c0127p3.q(false);
                        C0.e(6, 0, c0127p3, androidx.compose.foundation.layout.a.o(nVar, f14, f12));
                        V.q qVarO4 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.layout.a.h(nVar, 1.0f), f5, 6);
                        p072t.e0 e0VarB4 = p072t.d0.b(AbstractC0785i.h(f12), hVar, c0127p3, 54);
                        i6 = c0127p3.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N7 = c0127p3.n();
                        V.q qVarD7 = V.a.d(c0127p3, qVarO4);
                        c0127p3.Z();
                        if (c0127p3.f2058O) {
                            c0127p3.m(c0810i2);
                        } else {
                            c0127p3.i0();
                        }
                        C0103d.V(c0809h5, c0127p3, e0VarB4);
                        C0103d.V(c0809h6, c0127p3, interfaceC0124n0N7);
                        if (c0127p3.f2058O) {
                            p046m0.a.h(i6, c0127p3, i6, c0809h7);
                        } else {
                            p046m0.a.h(i6, c0127p3, i6, c0809h7);
                        }
                        C0103d.V(c0809h8, c0127p3, qVarD7);
                        AbstractC0078n.a(G2.a.z(), null, androidx.compose.foundation.layout.a.t(nVar, 14), aVar4.f5175d, c0127p3, 432);
                        albumTitle = track.getAlbumTitle();
                        if (N2.o.G0(albumTitle)) {
                            albumTitle = "Single";
                        }
                        G.M.b(((Object) albumTitle) + " · " + ModelsKt.moodLabel(MoodsKt.resolveTrackMood(track)) + " · AR Stream", null, aVar4.f5175d, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, D0.J.b(bVar2.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p3, 0, 3120, 55290);
                        c0127p3.q(true);
                        AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.j(nVar, f7));
                        c0127p3.q(true);
                        c0127p3.q(false);
                        c0127p2 = c0127p3;
                    } else {
                        w6 = w5;
                    }
                    w7 = w6;
                    final int i111 = 2;
                    objL3 = new D2.a() { // from class: V1.V2
                        /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        @Override // D2.a
                        public final Object a() {
                            MediaController mediaController;
                            Object value;
                            j4 j4Var2;
                            switch (i111) {
                                case 0:
                                    String id = track.getId();
                                    S2 s4 = s3;
                                    s4.getClass();
                                    E2.l.e("trackId", id);
                                    MediaController mediaController2 = s4.f4235u;
                                    if (mediaController2 != null) {
                                        T2.Q q4 = s4.f4227m;
                                        j4 j4Var3 = (j4) q4.getValue();
                                        Track track2 = (Track) j4Var3.f4700e.get(id);
                                        if (track2 != null) {
                                            List list2 = j4Var3.f4681H;
                                            if (list2.isEmpty()) {
                                                s4.K(id, p016e1.f.l(id));
                                            } else {
                                                String str4 = j4Var3.E;
                                                if (N2.o.G0(str4)) {
                                                    s4.K(id, p016e1.f.l(id));
                                                } else if (id.equals(str4)) {
                                                    s4.Z("Already playing now", "default");
                                                } else {
                                                    ArrayList arrayListZ = p067r2.l.Z(list2);
                                                    int iIndexOf = arrayListZ.indexOf(id);
                                                    if (iIndexOf >= 0) {
                                                        arrayListZ.remove(iIndexOf);
                                                        mediaController2.removeMediaItem(iIndexOf);
                                                    }
                                                    int iIndexOf2 = arrayListZ.indexOf(str4);
                                                    int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                    arrayListZ.add(size, id);
                                                    mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                    s4.c0();
                                                    while (true) {
                                                        Object value2 = q4.getValue();
                                                        ArrayList arrayList = arrayListZ;
                                                        if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                            s4.G();
                                                            s4.Z("Playing next", "success");
                                                        } else {
                                                            arrayListZ = arrayList;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    aVar7.a();
                                    break;
                                case 1:
                                    String id2 = track.getId();
                                    S2 s5 = s3;
                                    s5.getClass();
                                    E2.l.e("trackId", id2);
                                    T2.Q q5 = s5.f4227m;
                                    Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                    if (track3 != null) {
                                        j4 j4Var4 = (j4) q5.getValue();
                                        if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                            s5.K(id2, p016e1.f.l(id2));
                                            s5.Z("Added to queue", "success");
                                        } else {
                                            MediaController mediaController3 = s5.f4235u;
                                            if (mediaController3 != null) {
                                                mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                                do {
                                                    value = q5.getValue();
                                                    j4Var2 = (j4) value;
                                                } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                                s5.G();
                                                s5.Z("Added to queue", "success");
                                            }
                                        }
                                    }
                                    aVar7.a();
                                    break;
                                case 2:
                                    s3.d0(track.getId());
                                    aVar7.a();
                                    break;
                                default:
                                    s3.e0(track.getId());
                                    aVar7.a();
                                    break;
                            }
                            return p064q2.y.f10150a;
                        }
                    };
                    c0127p3.f0(objL3);
                    c0127p3.q(false);
                    J.W w12 = w7;
                    aVar4 = aVar3;
                    android.support.v4.media.session.b.f(c0621fY, strJ, null, z5, c0518u, (D2.a) objL3, c0127p3, 0, 4);
                    if (zContains) {
                        c0621fE = p3.d.B();
                    } else {
                        c0621fE = p3.l.E();
                    }
                    if (zContains) {
                        str3 = "Remove from Liked Songs";
                    } else {
                        str3 = "Add to Liked Songs";
                    }
                    if (zContains) {
                        c0518u2 = new C0518u(aVar4.f5179h);
                    } else {
                        c0518u2 = null;
                    }
                    c0127p3.V(793942106);
                    zI4 = c0127p3.i(s3) | c0127p3.i(track) | c0127p3.g(aVar7);
                    objL4 = c0127p3.L();
                    if (zI4) {
                        final int i112 = 3;
                        objL4 = new D2.a() { // from class: V1.V2
                            /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                            /* JADX WARN: Type inference fix 'apply assigned field type' failed
                            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                             */
                            @Override // D2.a
                            public final Object a() {
                                MediaController mediaController;
                                Object value;
                                j4 j4Var2;
                                switch (i112) {
                                    case 0:
                                        String id = track.getId();
                                        S2 s4 = s3;
                                        s4.getClass();
                                        E2.l.e("trackId", id);
                                        MediaController mediaController2 = s4.f4235u;
                                        if (mediaController2 != null) {
                                            T2.Q q4 = s4.f4227m;
                                            j4 j4Var3 = (j4) q4.getValue();
                                            Track track2 = (Track) j4Var3.f4700e.get(id);
                                            if (track2 != null) {
                                                List list2 = j4Var3.f4681H;
                                                if (list2.isEmpty()) {
                                                    s4.K(id, p016e1.f.l(id));
                                                } else {
                                                    String str4 = j4Var3.E;
                                                    if (N2.o.G0(str4)) {
                                                        s4.K(id, p016e1.f.l(id));
                                                    } else if (id.equals(str4)) {
                                                        s4.Z("Already playing now", "default");
                                                    } else {
                                                        ArrayList arrayListZ = p067r2.l.Z(list2);
                                                        int iIndexOf = arrayListZ.indexOf(id);
                                                        if (iIndexOf >= 0) {
                                                            arrayListZ.remove(iIndexOf);
                                                            mediaController2.removeMediaItem(iIndexOf);
                                                        }
                                                        int iIndexOf2 = arrayListZ.indexOf(str4);
                                                        int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                        arrayListZ.add(size, id);
                                                        mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                        s4.c0();
                                                        while (true) {
                                                            Object value2 = q4.getValue();
                                                            ArrayList arrayList = arrayListZ;
                                                            if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                                s4.G();
                                                                s4.Z("Playing next", "success");
                                                            } else {
                                                                arrayListZ = arrayList;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        aVar7.a();
                                        break;
                                    case 1:
                                        String id2 = track.getId();
                                        S2 s5 = s3;
                                        s5.getClass();
                                        E2.l.e("trackId", id2);
                                        T2.Q q5 = s5.f4227m;
                                        Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                        if (track3 != null) {
                                            j4 j4Var4 = (j4) q5.getValue();
                                            if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                                s5.K(id2, p016e1.f.l(id2));
                                                s5.Z("Added to queue", "success");
                                            } else {
                                                MediaController mediaController3 = s5.f4235u;
                                                if (mediaController3 != null) {
                                                    mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                                    do {
                                                        value = q5.getValue();
                                                        j4Var2 = (j4) value;
                                                    } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                                    s5.G();
                                                    s5.Z("Added to queue", "success");
                                                }
                                            }
                                        }
                                        aVar7.a();
                                        break;
                                    case 2:
                                        s3.d0(track.getId());
                                        aVar7.a();
                                        break;
                                    default:
                                        s3.e0(track.getId());
                                        aVar7.a();
                                        break;
                                }
                                return p064q2.y.f10150a;
                            }
                        };
                        c0127p3.f0(objL4);
                    } else {
                        final int i113 = 3;
                        objL4 = new D2.a() { // from class: V1.V2
                            /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                            /* JADX WARN: Type inference fix 'apply assigned field type' failed
                            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                             */
                            @Override // D2.a
                            public final Object a() {
                                MediaController mediaController;
                                Object value;
                                j4 j4Var2;
                                switch (i113) {
                                    case 0:
                                        String id = track.getId();
                                        S2 s4 = s3;
                                        s4.getClass();
                                        E2.l.e("trackId", id);
                                        MediaController mediaController2 = s4.f4235u;
                                        if (mediaController2 != null) {
                                            T2.Q q4 = s4.f4227m;
                                            j4 j4Var3 = (j4) q4.getValue();
                                            Track track2 = (Track) j4Var3.f4700e.get(id);
                                            if (track2 != null) {
                                                List list2 = j4Var3.f4681H;
                                                if (list2.isEmpty()) {
                                                    s4.K(id, p016e1.f.l(id));
                                                } else {
                                                    String str4 = j4Var3.E;
                                                    if (N2.o.G0(str4)) {
                                                        s4.K(id, p016e1.f.l(id));
                                                    } else if (id.equals(str4)) {
                                                        s4.Z("Already playing now", "default");
                                                    } else {
                                                        ArrayList arrayListZ = p067r2.l.Z(list2);
                                                        int iIndexOf = arrayListZ.indexOf(id);
                                                        if (iIndexOf >= 0) {
                                                            arrayListZ.remove(iIndexOf);
                                                            mediaController2.removeMediaItem(iIndexOf);
                                                        }
                                                        int iIndexOf2 = arrayListZ.indexOf(str4);
                                                        int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                        arrayListZ.add(size, id);
                                                        mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                        s4.c0();
                                                        while (true) {
                                                            Object value2 = q4.getValue();
                                                            ArrayList arrayList = arrayListZ;
                                                            if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                                s4.G();
                                                                s4.Z("Playing next", "success");
                                                            } else {
                                                                arrayListZ = arrayList;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        aVar7.a();
                                        break;
                                    case 1:
                                        String id2 = track.getId();
                                        S2 s5 = s3;
                                        s5.getClass();
                                        E2.l.e("trackId", id2);
                                        T2.Q q5 = s5.f4227m;
                                        Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                        if (track3 != null) {
                                            j4 j4Var4 = (j4) q5.getValue();
                                            if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                                s5.K(id2, p016e1.f.l(id2));
                                                s5.Z("Added to queue", "success");
                                            } else {
                                                MediaController mediaController3 = s5.f4235u;
                                                if (mediaController3 != null) {
                                                    mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                                    do {
                                                        value = q5.getValue();
                                                        j4Var2 = (j4) value;
                                                    } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                                    s5.G();
                                                    s5.Z("Added to queue", "success");
                                                }
                                            }
                                        }
                                        aVar7.a();
                                        break;
                                    case 2:
                                        s3.d0(track.getId());
                                        aVar7.a();
                                        break;
                                    default:
                                        s3.e0(track.getId());
                                        aVar7.a();
                                        break;
                                }
                                return p064q2.y.f10150a;
                            }
                        };
                        c0127p3.f0(objL4);
                    }
                    c0127p3.q(false);
                    android.support.v4.media.session.b.f(c0621fE, str3, null, false, c0518u2, (D2.a) objL4, c0127p3, 0, 12);
                    C0621f c0621fP4 = android.support.v4.media.session.b.P();
                    C0621f c0621fD4 = p3.l.D();
                    c0127p3.V(793946732);
                    zG = c0127p3.g(interfaceC0102c0);
                    objL5 = c0127p3.L();
                    if (zG) {
                        objL5 = new C0267m(interfaceC0102c0, 10);
                        c0127p3.f0(objL5);
                    } else {
                        objL5 = new C0267m(interfaceC0102c0, 10);
                        c0127p3.f0(objL5);
                    }
                    c0127p3.q(false);
                    android.support.v4.media.session.b.f(c0621fP4, "Add to playlist", c0621fD4, false, null, (D2.a) objL5, c0127p3, 48, 24);
                    c0127p3.V(793948569);
                    i4Var = this.f4352k;
                    if (i4Var.f4656b != null) {
                        C0621f c0621fR7 = E1.b.R();
                        c0127p3.V(793952356);
                        zI6 = c0127p3.i(s3) | c0127p3.g(i4Var) | c0127p3.g(aVar7);
                        objL7 = c0127p3.L();
                        if (zI6) {
                            objL7 = new P0(s3, i4Var, aVar7, 3);
                            c0127p3.f0(objL7);
                        } else {
                            objL7 = new P0(s3, i4Var, aVar7, 3);
                            c0127p3.f0(objL7);
                        }
                        c0127p3.q(false);
                        android.support.v4.media.session.b.f(c0621fR7, "Remove from queue", null, false, null, (D2.a) objL7, c0127p3, 48, 28);
                    }
                    c0127p3.q(false);
                    c0127p3.V(793960753);
                    if (i4Var.f4657c != null) {
                        C0621f c0621fR8 = E1.b.R();
                        c0127p3.V(793964788);
                        zI5 = c0127p3.i(s3) | c0127p3.g(i4Var) | c0127p3.i(track) | c0127p3.g(aVar7);
                        objL6 = c0127p3.L();
                        if (zI5) {
                            objL6 = new C0278o0(s3, (Object) i4Var, track, aVar7, 2);
                            c0127p3.f0(objL6);
                        } else {
                            objL6 = new C0278o0(s3, (Object) i4Var, track, aVar7, 2);
                            c0127p3.f0(objL6);
                        }
                        c0127p3.q(false);
                        android.support.v4.media.session.b.f(c0621fR8, "Remove from this playlist", null, false, null, (D2.a) objL6, c0127p3, 48, 28);
                    }
                    c0127p3.q(false);
                    C0.e(6, 0, c0127p3, androidx.compose.foundation.layout.a.o(nVar, f14, f12));
                    V.q qVarO5 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.layout.a.h(nVar, 1.0f), f5, 6);
                    p072t.e0 e0VarB5 = p072t.d0.b(AbstractC0785i.h(f12), hVar, c0127p3, 54);
                    i6 = c0127p3.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N8 = c0127p3.n();
                    V.q qVarD8 = V.a.d(c0127p3, qVarO5);
                    c0127p3.Z();
                    if (c0127p3.f2058O) {
                        c0127p3.m(c0810i2);
                    } else {
                        c0127p3.i0();
                    }
                    C0103d.V(c0809h5, c0127p3, e0VarB5);
                    C0103d.V(c0809h6, c0127p3, interfaceC0124n0N8);
                    if (c0127p3.f2058O) {
                        p046m0.a.h(i6, c0127p3, i6, c0809h7);
                    } else {
                        p046m0.a.h(i6, c0127p3, i6, c0809h7);
                    }
                    C0103d.V(c0809h8, c0127p3, qVarD8);
                    AbstractC0078n.a(G2.a.z(), null, androidx.compose.foundation.layout.a.t(nVar, 14), aVar4.f5175d, c0127p3, 432);
                    albumTitle = track.getAlbumTitle();
                    if (N2.o.G0(albumTitle)) {
                        albumTitle = "Single";
                    }
                    G.M.b(((Object) albumTitle) + " · " + ModelsKt.moodLabel(MoodsKt.resolveTrackMood(track)) + " · AR Stream", null, aVar4.f5175d, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, D0.J.b(bVar2.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p3, 0, 3120, 55290);
                    c0127p3.q(true);
                    AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.j(nVar, f7));
                    c0127p3.q(true);
                    c0127p3.q(false);
                    c0127p2 = c0127p3;
                }
                p046m0.a.h(i10, c0127p3, i10, c0809h7);
                C0809h c0809h9 = C0811j.f11349d;
                C0103d.V(c0809h9, c0127p3, qVarD4);
                C0621f c0621fK2 = p3.l.K();
                c0127p3.V(793907768);
                zI = c0127p3.i(s3) | c0127p3.i(track) | c0127p3.g(aVar7);
                objL = c0127p3.L();
                if (zI) {
                    w3 = w8;
                    if (objL == w3) {
                        w4 = w3;
                    }
                    c0127p3.q(false);
                    float f15 = f4;
                    w5 = w4;
                    android.support.v4.media.session.b.f(c0621fK2, "Play next", null, false, null, (D2.a) objL, c0127p3, 48, 28);
                    C0621f c0621fT3 = p046m0.d.T();
                    c0127p3.V(793911258);
                    zI2 = c0127p3.i(s3) | c0127p3.i(track) | c0127p3.g(aVar7);
                    objL2 = c0127p3.L();
                    if (zI2) {
                        final int i114 = 1;
                        objL2 = new D2.a() { // from class: V1.V2
                            /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                            /* JADX WARN: Type inference fix 'apply assigned field type' failed
                            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                             */
                            @Override // D2.a
                            public final Object a() {
                                MediaController mediaController;
                                Object value;
                                j4 j4Var2;
                                switch (i114) {
                                    case 0:
                                        String id = track.getId();
                                        S2 s4 = s3;
                                        s4.getClass();
                                        E2.l.e("trackId", id);
                                        MediaController mediaController2 = s4.f4235u;
                                        if (mediaController2 != null) {
                                            T2.Q q4 = s4.f4227m;
                                            j4 j4Var3 = (j4) q4.getValue();
                                            Track track2 = (Track) j4Var3.f4700e.get(id);
                                            if (track2 != null) {
                                                List list2 = j4Var3.f4681H;
                                                if (list2.isEmpty()) {
                                                    s4.K(id, p016e1.f.l(id));
                                                } else {
                                                    String str4 = j4Var3.E;
                                                    if (N2.o.G0(str4)) {
                                                        s4.K(id, p016e1.f.l(id));
                                                    } else if (id.equals(str4)) {
                                                        s4.Z("Already playing now", "default");
                                                    } else {
                                                        ArrayList arrayListZ = p067r2.l.Z(list2);
                                                        int iIndexOf = arrayListZ.indexOf(id);
                                                        if (iIndexOf >= 0) {
                                                            arrayListZ.remove(iIndexOf);
                                                            mediaController2.removeMediaItem(iIndexOf);
                                                        }
                                                        int iIndexOf2 = arrayListZ.indexOf(str4);
                                                        int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                        arrayListZ.add(size, id);
                                                        mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                        s4.c0();
                                                        while (true) {
                                                            Object value2 = q4.getValue();
                                                            ArrayList arrayList = arrayListZ;
                                                            if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                                s4.G();
                                                                s4.Z("Playing next", "success");
                                                            } else {
                                                                arrayListZ = arrayList;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        aVar7.a();
                                        break;
                                    case 1:
                                        String id2 = track.getId();
                                        S2 s5 = s3;
                                        s5.getClass();
                                        E2.l.e("trackId", id2);
                                        T2.Q q5 = s5.f4227m;
                                        Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                        if (track3 != null) {
                                            j4 j4Var4 = (j4) q5.getValue();
                                            if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                                s5.K(id2, p016e1.f.l(id2));
                                                s5.Z("Added to queue", "success");
                                            } else {
                                                MediaController mediaController3 = s5.f4235u;
                                                if (mediaController3 != null) {
                                                    mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                                    do {
                                                        value = q5.getValue();
                                                        j4Var2 = (j4) value;
                                                    } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                                    s5.G();
                                                    s5.Z("Added to queue", "success");
                                                }
                                            }
                                        }
                                        aVar7.a();
                                        break;
                                    case 2:
                                        s3.d0(track.getId());
                                        aVar7.a();
                                        break;
                                    default:
                                        s3.e0(track.getId());
                                        aVar7.a();
                                        break;
                                }
                                return p064q2.y.f10150a;
                            }
                        };
                        c0127p3.f0(objL2);
                    } else {
                        final int i115 = 1;
                        objL2 = new D2.a() { // from class: V1.V2
                            /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                            /* JADX WARN: Type inference fix 'apply assigned field type' failed
                            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                             */
                            @Override // D2.a
                            public final Object a() {
                                MediaController mediaController;
                                Object value;
                                j4 j4Var2;
                                switch (i115) {
                                    case 0:
                                        String id = track.getId();
                                        S2 s4 = s3;
                                        s4.getClass();
                                        E2.l.e("trackId", id);
                                        MediaController mediaController2 = s4.f4235u;
                                        if (mediaController2 != null) {
                                            T2.Q q4 = s4.f4227m;
                                            j4 j4Var3 = (j4) q4.getValue();
                                            Track track2 = (Track) j4Var3.f4700e.get(id);
                                            if (track2 != null) {
                                                List list2 = j4Var3.f4681H;
                                                if (list2.isEmpty()) {
                                                    s4.K(id, p016e1.f.l(id));
                                                } else {
                                                    String str4 = j4Var3.E;
                                                    if (N2.o.G0(str4)) {
                                                        s4.K(id, p016e1.f.l(id));
                                                    } else if (id.equals(str4)) {
                                                        s4.Z("Already playing now", "default");
                                                    } else {
                                                        ArrayList arrayListZ = p067r2.l.Z(list2);
                                                        int iIndexOf = arrayListZ.indexOf(id);
                                                        if (iIndexOf >= 0) {
                                                            arrayListZ.remove(iIndexOf);
                                                            mediaController2.removeMediaItem(iIndexOf);
                                                        }
                                                        int iIndexOf2 = arrayListZ.indexOf(str4);
                                                        int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                        arrayListZ.add(size, id);
                                                        mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                        s4.c0();
                                                        while (true) {
                                                            Object value2 = q4.getValue();
                                                            ArrayList arrayList = arrayListZ;
                                                            if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                                s4.G();
                                                                s4.Z("Playing next", "success");
                                                            } else {
                                                                arrayListZ = arrayList;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        aVar7.a();
                                        break;
                                    case 1:
                                        String id2 = track.getId();
                                        S2 s5 = s3;
                                        s5.getClass();
                                        E2.l.e("trackId", id2);
                                        T2.Q q5 = s5.f4227m;
                                        Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                        if (track3 != null) {
                                            j4 j4Var4 = (j4) q5.getValue();
                                            if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                                s5.K(id2, p016e1.f.l(id2));
                                                s5.Z("Added to queue", "success");
                                            } else {
                                                MediaController mediaController3 = s5.f4235u;
                                                if (mediaController3 != null) {
                                                    mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                                    do {
                                                        value = q5.getValue();
                                                        j4Var2 = (j4) value;
                                                    } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                                    s5.G();
                                                    s5.Z("Added to queue", "success");
                                                }
                                            }
                                        }
                                        aVar7.a();
                                        break;
                                    case 2:
                                        s3.d0(track.getId());
                                        aVar7.a();
                                        break;
                                    default:
                                        s3.e0(track.getId());
                                        aVar7.a();
                                        break;
                                }
                                return p064q2.y.f10150a;
                            }
                        };
                        c0127p3.f0(objL2);
                    }
                    c0127p3.q(false);
                    android.support.v4.media.session.b.f(c0621fT3, "Add to queue", null, false, null, (D2.a) objL2, c0127p3, 48, 28);
                    if (z3) {
                        c0621fY = E1.b.J();
                    } else {
                        c0621fY = G2.a.y();
                    }
                    if (zContains2) {
                        strJ = B.j.j("Downloading… ", "%", iFloatValue);
                    } else if (z3) {
                        strJ = "Remove download";
                    } else {
                        strJ = "Download high quality";
                    }
                    boolean z6 = !zContains2;
                    if (z3) {
                        aVar3 = aVar5;
                        c0518u = new C0518u(aVar3.f5182k);
                    } else {
                        aVar3 = aVar5;
                        c0518u = null;
                    }
                    c0127p3.V(793930270);
                    zI3 = c0127p3.i(s3) | c0127p3.i(track) | c0127p3.g(aVar7);
                    objL3 = c0127p3.L();
                    if (zI3) {
                        w6 = w5;
                        if (objL3 == w6) {
                            w7 = w6;
                        }
                        c0127p3.q(false);
                        J.W w13 = w7;
                        aVar4 = aVar3;
                        android.support.v4.media.session.b.f(c0621fY, strJ, null, z6, c0518u, (D2.a) objL3, c0127p3, 0, 4);
                        if (zContains) {
                            c0621fE = p3.d.B();
                        } else {
                            c0621fE = p3.l.E();
                        }
                        if (zContains) {
                            str3 = "Remove from Liked Songs";
                        } else {
                            str3 = "Add to Liked Songs";
                        }
                        if (zContains) {
                            c0518u2 = new C0518u(aVar4.f5179h);
                        } else {
                            c0518u2 = null;
                        }
                        c0127p3.V(793942106);
                        zI4 = c0127p3.i(s3) | c0127p3.i(track) | c0127p3.g(aVar7);
                        objL4 = c0127p3.L();
                        if (zI4) {
                            final int i116 = 3;
                            objL4 = new D2.a() { // from class: V1.V2
                                /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                                 */
                                @Override // D2.a
                                public final Object a() {
                                    MediaController mediaController;
                                    Object value;
                                    j4 j4Var2;
                                    switch (i116) {
                                        case 0:
                                            String id = track.getId();
                                            S2 s4 = s3;
                                            s4.getClass();
                                            E2.l.e("trackId", id);
                                            MediaController mediaController2 = s4.f4235u;
                                            if (mediaController2 != null) {
                                                T2.Q q4 = s4.f4227m;
                                                j4 j4Var3 = (j4) q4.getValue();
                                                Track track2 = (Track) j4Var3.f4700e.get(id);
                                                if (track2 != null) {
                                                    List list2 = j4Var3.f4681H;
                                                    if (list2.isEmpty()) {
                                                        s4.K(id, p016e1.f.l(id));
                                                    } else {
                                                        String str4 = j4Var3.E;
                                                        if (N2.o.G0(str4)) {
                                                            s4.K(id, p016e1.f.l(id));
                                                        } else if (id.equals(str4)) {
                                                            s4.Z("Already playing now", "default");
                                                        } else {
                                                            ArrayList arrayListZ = p067r2.l.Z(list2);
                                                            int iIndexOf = arrayListZ.indexOf(id);
                                                            if (iIndexOf >= 0) {
                                                                arrayListZ.remove(iIndexOf);
                                                                mediaController2.removeMediaItem(iIndexOf);
                                                            }
                                                            int iIndexOf2 = arrayListZ.indexOf(str4);
                                                            int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                            arrayListZ.add(size, id);
                                                            mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                            s4.c0();
                                                            while (true) {
                                                                Object value2 = q4.getValue();
                                                                ArrayList arrayList = arrayListZ;
                                                                if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                                    s4.G();
                                                                    s4.Z("Playing next", "success");
                                                                } else {
                                                                    arrayListZ = arrayList;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            aVar7.a();
                                            break;
                                        case 1:
                                            String id2 = track.getId();
                                            S2 s5 = s3;
                                            s5.getClass();
                                            E2.l.e("trackId", id2);
                                            T2.Q q5 = s5.f4227m;
                                            Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                            if (track3 != null) {
                                                j4 j4Var4 = (j4) q5.getValue();
                                                if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                                    s5.K(id2, p016e1.f.l(id2));
                                                    s5.Z("Added to queue", "success");
                                                } else {
                                                    MediaController mediaController3 = s5.f4235u;
                                                    if (mediaController3 != null) {
                                                        mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                                        do {
                                                            value = q5.getValue();
                                                            j4Var2 = (j4) value;
                                                        } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                                        s5.G();
                                                        s5.Z("Added to queue", "success");
                                                    }
                                                }
                                            }
                                            aVar7.a();
                                            break;
                                        case 2:
                                            s3.d0(track.getId());
                                            aVar7.a();
                                            break;
                                        default:
                                            s3.e0(track.getId());
                                            aVar7.a();
                                            break;
                                    }
                                    return p064q2.y.f10150a;
                                }
                            };
                            c0127p3.f0(objL4);
                        } else {
                            final int i117 = 3;
                            objL4 = new D2.a() { // from class: V1.V2
                                /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                                 */
                                @Override // D2.a
                                public final Object a() {
                                    MediaController mediaController;
                                    Object value;
                                    j4 j4Var2;
                                    switch (i117) {
                                        case 0:
                                            String id = track.getId();
                                            S2 s4 = s3;
                                            s4.getClass();
                                            E2.l.e("trackId", id);
                                            MediaController mediaController2 = s4.f4235u;
                                            if (mediaController2 != null) {
                                                T2.Q q4 = s4.f4227m;
                                                j4 j4Var3 = (j4) q4.getValue();
                                                Track track2 = (Track) j4Var3.f4700e.get(id);
                                                if (track2 != null) {
                                                    List list2 = j4Var3.f4681H;
                                                    if (list2.isEmpty()) {
                                                        s4.K(id, p016e1.f.l(id));
                                                    } else {
                                                        String str4 = j4Var3.E;
                                                        if (N2.o.G0(str4)) {
                                                            s4.K(id, p016e1.f.l(id));
                                                        } else if (id.equals(str4)) {
                                                            s4.Z("Already playing now", "default");
                                                        } else {
                                                            ArrayList arrayListZ = p067r2.l.Z(list2);
                                                            int iIndexOf = arrayListZ.indexOf(id);
                                                            if (iIndexOf >= 0) {
                                                                arrayListZ.remove(iIndexOf);
                                                                mediaController2.removeMediaItem(iIndexOf);
                                                            }
                                                            int iIndexOf2 = arrayListZ.indexOf(str4);
                                                            int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                            arrayListZ.add(size, id);
                                                            mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                            s4.c0();
                                                            while (true) {
                                                                Object value2 = q4.getValue();
                                                                ArrayList arrayList = arrayListZ;
                                                                if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                                    s4.G();
                                                                    s4.Z("Playing next", "success");
                                                                } else {
                                                                    arrayListZ = arrayList;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            aVar7.a();
                                            break;
                                        case 1:
                                            String id2 = track.getId();
                                            S2 s5 = s3;
                                            s5.getClass();
                                            E2.l.e("trackId", id2);
                                            T2.Q q5 = s5.f4227m;
                                            Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                            if (track3 != null) {
                                                j4 j4Var4 = (j4) q5.getValue();
                                                if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                                    s5.K(id2, p016e1.f.l(id2));
                                                    s5.Z("Added to queue", "success");
                                                } else {
                                                    MediaController mediaController3 = s5.f4235u;
                                                    if (mediaController3 != null) {
                                                        mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                                        do {
                                                            value = q5.getValue();
                                                            j4Var2 = (j4) value;
                                                        } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                                        s5.G();
                                                        s5.Z("Added to queue", "success");
                                                    }
                                                }
                                            }
                                            aVar7.a();
                                            break;
                                        case 2:
                                            s3.d0(track.getId());
                                            aVar7.a();
                                            break;
                                        default:
                                            s3.e0(track.getId());
                                            aVar7.a();
                                            break;
                                    }
                                    return p064q2.y.f10150a;
                                }
                            };
                            c0127p3.f0(objL4);
                        }
                        c0127p3.q(false);
                        android.support.v4.media.session.b.f(c0621fE, str3, null, false, c0518u2, (D2.a) objL4, c0127p3, 0, 12);
                        C0621f c0621fP5 = android.support.v4.media.session.b.P();
                        C0621f c0621fD5 = p3.l.D();
                        c0127p3.V(793946732);
                        zG = c0127p3.g(interfaceC0102c0);
                        objL5 = c0127p3.L();
                        if (zG) {
                            objL5 = new C0267m(interfaceC0102c0, 10);
                            c0127p3.f0(objL5);
                        } else {
                            objL5 = new C0267m(interfaceC0102c0, 10);
                            c0127p3.f0(objL5);
                        }
                        c0127p3.q(false);
                        android.support.v4.media.session.b.f(c0621fP5, "Add to playlist", c0621fD5, false, null, (D2.a) objL5, c0127p3, 48, 24);
                        c0127p3.V(793948569);
                        i4Var = this.f4352k;
                        if (i4Var.f4656b != null) {
                            C0621f c0621fR9 = E1.b.R();
                            c0127p3.V(793952356);
                            zI6 = c0127p3.i(s3) | c0127p3.g(i4Var) | c0127p3.g(aVar7);
                            objL7 = c0127p3.L();
                            if (zI6) {
                                objL7 = new P0(s3, i4Var, aVar7, 3);
                                c0127p3.f0(objL7);
                            } else {
                                objL7 = new P0(s3, i4Var, aVar7, 3);
                                c0127p3.f0(objL7);
                            }
                            c0127p3.q(false);
                            android.support.v4.media.session.b.f(c0621fR9, "Remove from queue", null, false, null, (D2.a) objL7, c0127p3, 48, 28);
                        }
                        c0127p3.q(false);
                        c0127p3.V(793960753);
                        if (i4Var.f4657c != null) {
                            C0621f c0621fR10 = E1.b.R();
                            c0127p3.V(793964788);
                            zI5 = c0127p3.i(s3) | c0127p3.g(i4Var) | c0127p3.i(track) | c0127p3.g(aVar7);
                            objL6 = c0127p3.L();
                            if (zI5) {
                                objL6 = new C0278o0(s3, (Object) i4Var, track, aVar7, 2);
                                c0127p3.f0(objL6);
                            } else {
                                objL6 = new C0278o0(s3, (Object) i4Var, track, aVar7, 2);
                                c0127p3.f0(objL6);
                            }
                            c0127p3.q(false);
                            android.support.v4.media.session.b.f(c0621fR10, "Remove from this playlist", null, false, null, (D2.a) objL6, c0127p3, 48, 28);
                        }
                        c0127p3.q(false);
                        C0.e(6, 0, c0127p3, androidx.compose.foundation.layout.a.o(nVar, f15, f12));
                        V.q qVarO6 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.layout.a.h(nVar, 1.0f), f5, 6);
                        p072t.e0 e0VarB6 = p072t.d0.b(AbstractC0785i.h(f12), hVar, c0127p3, 54);
                        i6 = c0127p3.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N9 = c0127p3.n();
                        V.q qVarD9 = V.a.d(c0127p3, qVarO6);
                        c0127p3.Z();
                        if (c0127p3.f2058O) {
                            c0127p3.m(c0810i2);
                        } else {
                            c0127p3.i0();
                        }
                        C0103d.V(c0809h5, c0127p3, e0VarB6);
                        C0103d.V(c0809h6, c0127p3, interfaceC0124n0N9);
                        if (c0127p3.f2058O) {
                            p046m0.a.h(i6, c0127p3, i6, c0809h7);
                        } else {
                            p046m0.a.h(i6, c0127p3, i6, c0809h7);
                        }
                        C0103d.V(c0809h9, c0127p3, qVarD9);
                        AbstractC0078n.a(G2.a.z(), null, androidx.compose.foundation.layout.a.t(nVar, 14), aVar4.f5175d, c0127p3, 432);
                        albumTitle = track.getAlbumTitle();
                        if (N2.o.G0(albumTitle)) {
                            albumTitle = "Single";
                        }
                        G.M.b(((Object) albumTitle) + " · " + ModelsKt.moodLabel(MoodsKt.resolveTrackMood(track)) + " · AR Stream", null, aVar4.f5175d, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, D0.J.b(bVar2.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p3, 0, 3120, 55290);
                        c0127p3.q(true);
                        AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.j(nVar, f7));
                        c0127p3.q(true);
                        c0127p3.q(false);
                        c0127p2 = c0127p3;
                    } else {
                        w6 = w5;
                    }
                    w7 = w6;
                    final int i118 = 2;
                    objL3 = new D2.a() { // from class: V1.V2
                        /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        @Override // D2.a
                        public final Object a() {
                            MediaController mediaController;
                            Object value;
                            j4 j4Var2;
                            switch (i118) {
                                case 0:
                                    String id = track.getId();
                                    S2 s4 = s3;
                                    s4.getClass();
                                    E2.l.e("trackId", id);
                                    MediaController mediaController2 = s4.f4235u;
                                    if (mediaController2 != null) {
                                        T2.Q q4 = s4.f4227m;
                                        j4 j4Var3 = (j4) q4.getValue();
                                        Track track2 = (Track) j4Var3.f4700e.get(id);
                                        if (track2 != null) {
                                            List list2 = j4Var3.f4681H;
                                            if (list2.isEmpty()) {
                                                s4.K(id, p016e1.f.l(id));
                                            } else {
                                                String str4 = j4Var3.E;
                                                if (N2.o.G0(str4)) {
                                                    s4.K(id, p016e1.f.l(id));
                                                } else if (id.equals(str4)) {
                                                    s4.Z("Already playing now", "default");
                                                } else {
                                                    ArrayList arrayListZ = p067r2.l.Z(list2);
                                                    int iIndexOf = arrayListZ.indexOf(id);
                                                    if (iIndexOf >= 0) {
                                                        arrayListZ.remove(iIndexOf);
                                                        mediaController2.removeMediaItem(iIndexOf);
                                                    }
                                                    int iIndexOf2 = arrayListZ.indexOf(str4);
                                                    int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                    arrayListZ.add(size, id);
                                                    mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                    s4.c0();
                                                    while (true) {
                                                        Object value2 = q4.getValue();
                                                        ArrayList arrayList = arrayListZ;
                                                        if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                            s4.G();
                                                            s4.Z("Playing next", "success");
                                                        } else {
                                                            arrayListZ = arrayList;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    aVar7.a();
                                    break;
                                case 1:
                                    String id2 = track.getId();
                                    S2 s5 = s3;
                                    s5.getClass();
                                    E2.l.e("trackId", id2);
                                    T2.Q q5 = s5.f4227m;
                                    Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                    if (track3 != null) {
                                        j4 j4Var4 = (j4) q5.getValue();
                                        if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                            s5.K(id2, p016e1.f.l(id2));
                                            s5.Z("Added to queue", "success");
                                        } else {
                                            MediaController mediaController3 = s5.f4235u;
                                            if (mediaController3 != null) {
                                                mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                                do {
                                                    value = q5.getValue();
                                                    j4Var2 = (j4) value;
                                                } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                                s5.G();
                                                s5.Z("Added to queue", "success");
                                            }
                                        }
                                    }
                                    aVar7.a();
                                    break;
                                case 2:
                                    s3.d0(track.getId());
                                    aVar7.a();
                                    break;
                                default:
                                    s3.e0(track.getId());
                                    aVar7.a();
                                    break;
                            }
                            return p064q2.y.f10150a;
                        }
                    };
                    c0127p3.f0(objL3);
                    c0127p3.q(false);
                    J.W w14 = w7;
                    aVar4 = aVar3;
                    android.support.v4.media.session.b.f(c0621fY, strJ, null, z6, c0518u, (D2.a) objL3, c0127p3, 0, 4);
                    if (zContains) {
                        c0621fE = p3.d.B();
                    } else {
                        c0621fE = p3.l.E();
                    }
                    if (zContains) {
                        str3 = "Remove from Liked Songs";
                    } else {
                        str3 = "Add to Liked Songs";
                    }
                    if (zContains) {
                        c0518u2 = new C0518u(aVar4.f5179h);
                    } else {
                        c0518u2 = null;
                    }
                    c0127p3.V(793942106);
                    zI4 = c0127p3.i(s3) | c0127p3.i(track) | c0127p3.g(aVar7);
                    objL4 = c0127p3.L();
                    if (zI4) {
                        final int i119 = 3;
                        objL4 = new D2.a() { // from class: V1.V2
                            /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                            /* JADX WARN: Type inference fix 'apply assigned field type' failed
                            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                             */
                            @Override // D2.a
                            public final Object a() {
                                MediaController mediaController;
                                Object value;
                                j4 j4Var2;
                                switch (i119) {
                                    case 0:
                                        String id = track.getId();
                                        S2 s4 = s3;
                                        s4.getClass();
                                        E2.l.e("trackId", id);
                                        MediaController mediaController2 = s4.f4235u;
                                        if (mediaController2 != null) {
                                            T2.Q q4 = s4.f4227m;
                                            j4 j4Var3 = (j4) q4.getValue();
                                            Track track2 = (Track) j4Var3.f4700e.get(id);
                                            if (track2 != null) {
                                                List list2 = j4Var3.f4681H;
                                                if (list2.isEmpty()) {
                                                    s4.K(id, p016e1.f.l(id));
                                                } else {
                                                    String str4 = j4Var3.E;
                                                    if (N2.o.G0(str4)) {
                                                        s4.K(id, p016e1.f.l(id));
                                                    } else if (id.equals(str4)) {
                                                        s4.Z("Already playing now", "default");
                                                    } else {
                                                        ArrayList arrayListZ = p067r2.l.Z(list2);
                                                        int iIndexOf = arrayListZ.indexOf(id);
                                                        if (iIndexOf >= 0) {
                                                            arrayListZ.remove(iIndexOf);
                                                            mediaController2.removeMediaItem(iIndexOf);
                                                        }
                                                        int iIndexOf2 = arrayListZ.indexOf(str4);
                                                        int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                        arrayListZ.add(size, id);
                                                        mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                        s4.c0();
                                                        while (true) {
                                                            Object value2 = q4.getValue();
                                                            ArrayList arrayList = arrayListZ;
                                                            if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                                s4.G();
                                                                s4.Z("Playing next", "success");
                                                            } else {
                                                                arrayListZ = arrayList;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        aVar7.a();
                                        break;
                                    case 1:
                                        String id2 = track.getId();
                                        S2 s5 = s3;
                                        s5.getClass();
                                        E2.l.e("trackId", id2);
                                        T2.Q q5 = s5.f4227m;
                                        Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                        if (track3 != null) {
                                            j4 j4Var4 = (j4) q5.getValue();
                                            if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                                s5.K(id2, p016e1.f.l(id2));
                                                s5.Z("Added to queue", "success");
                                            } else {
                                                MediaController mediaController3 = s5.f4235u;
                                                if (mediaController3 != null) {
                                                    mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                                    do {
                                                        value = q5.getValue();
                                                        j4Var2 = (j4) value;
                                                    } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                                    s5.G();
                                                    s5.Z("Added to queue", "success");
                                                }
                                            }
                                        }
                                        aVar7.a();
                                        break;
                                    case 2:
                                        s3.d0(track.getId());
                                        aVar7.a();
                                        break;
                                    default:
                                        s3.e0(track.getId());
                                        aVar7.a();
                                        break;
                                }
                                return p064q2.y.f10150a;
                            }
                        };
                        c0127p3.f0(objL4);
                    } else {
                        final int i1110 = 3;
                        objL4 = new D2.a() { // from class: V1.V2
                            /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                            /* JADX WARN: Type inference fix 'apply assigned field type' failed
                            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                             */
                            @Override // D2.a
                            public final Object a() {
                                MediaController mediaController;
                                Object value;
                                j4 j4Var2;
                                switch (i1110) {
                                    case 0:
                                        String id = track.getId();
                                        S2 s4 = s3;
                                        s4.getClass();
                                        E2.l.e("trackId", id);
                                        MediaController mediaController2 = s4.f4235u;
                                        if (mediaController2 != null) {
                                            T2.Q q4 = s4.f4227m;
                                            j4 j4Var3 = (j4) q4.getValue();
                                            Track track2 = (Track) j4Var3.f4700e.get(id);
                                            if (track2 != null) {
                                                List list2 = j4Var3.f4681H;
                                                if (list2.isEmpty()) {
                                                    s4.K(id, p016e1.f.l(id));
                                                } else {
                                                    String str4 = j4Var3.E;
                                                    if (N2.o.G0(str4)) {
                                                        s4.K(id, p016e1.f.l(id));
                                                    } else if (id.equals(str4)) {
                                                        s4.Z("Already playing now", "default");
                                                    } else {
                                                        ArrayList arrayListZ = p067r2.l.Z(list2);
                                                        int iIndexOf = arrayListZ.indexOf(id);
                                                        if (iIndexOf >= 0) {
                                                            arrayListZ.remove(iIndexOf);
                                                            mediaController2.removeMediaItem(iIndexOf);
                                                        }
                                                        int iIndexOf2 = arrayListZ.indexOf(str4);
                                                        int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                        arrayListZ.add(size, id);
                                                        mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                        s4.c0();
                                                        while (true) {
                                                            Object value2 = q4.getValue();
                                                            ArrayList arrayList = arrayListZ;
                                                            if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                                s4.G();
                                                                s4.Z("Playing next", "success");
                                                            } else {
                                                                arrayListZ = arrayList;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        aVar7.a();
                                        break;
                                    case 1:
                                        String id2 = track.getId();
                                        S2 s5 = s3;
                                        s5.getClass();
                                        E2.l.e("trackId", id2);
                                        T2.Q q5 = s5.f4227m;
                                        Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                        if (track3 != null) {
                                            j4 j4Var4 = (j4) q5.getValue();
                                            if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                                s5.K(id2, p016e1.f.l(id2));
                                                s5.Z("Added to queue", "success");
                                            } else {
                                                MediaController mediaController3 = s5.f4235u;
                                                if (mediaController3 != null) {
                                                    mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                                    do {
                                                        value = q5.getValue();
                                                        j4Var2 = (j4) value;
                                                    } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                                    s5.G();
                                                    s5.Z("Added to queue", "success");
                                                }
                                            }
                                        }
                                        aVar7.a();
                                        break;
                                    case 2:
                                        s3.d0(track.getId());
                                        aVar7.a();
                                        break;
                                    default:
                                        s3.e0(track.getId());
                                        aVar7.a();
                                        break;
                                }
                                return p064q2.y.f10150a;
                            }
                        };
                        c0127p3.f0(objL4);
                    }
                    c0127p3.q(false);
                    android.support.v4.media.session.b.f(c0621fE, str3, null, false, c0518u2, (D2.a) objL4, c0127p3, 0, 12);
                    C0621f c0621fP6 = android.support.v4.media.session.b.P();
                    C0621f c0621fD6 = p3.l.D();
                    c0127p3.V(793946732);
                    zG = c0127p3.g(interfaceC0102c0);
                    objL5 = c0127p3.L();
                    if (zG) {
                        objL5 = new C0267m(interfaceC0102c0, 10);
                        c0127p3.f0(objL5);
                    } else {
                        objL5 = new C0267m(interfaceC0102c0, 10);
                        c0127p3.f0(objL5);
                    }
                    c0127p3.q(false);
                    android.support.v4.media.session.b.f(c0621fP6, "Add to playlist", c0621fD6, false, null, (D2.a) objL5, c0127p3, 48, 24);
                    c0127p3.V(793948569);
                    i4Var = this.f4352k;
                    if (i4Var.f4656b != null) {
                        C0621f c0621fR11 = E1.b.R();
                        c0127p3.V(793952356);
                        zI6 = c0127p3.i(s3) | c0127p3.g(i4Var) | c0127p3.g(aVar7);
                        objL7 = c0127p3.L();
                        if (zI6) {
                            objL7 = new P0(s3, i4Var, aVar7, 3);
                            c0127p3.f0(objL7);
                        } else {
                            objL7 = new P0(s3, i4Var, aVar7, 3);
                            c0127p3.f0(objL7);
                        }
                        c0127p3.q(false);
                        android.support.v4.media.session.b.f(c0621fR11, "Remove from queue", null, false, null, (D2.a) objL7, c0127p3, 48, 28);
                    }
                    c0127p3.q(false);
                    c0127p3.V(793960753);
                    if (i4Var.f4657c != null) {
                        C0621f c0621fR12 = E1.b.R();
                        c0127p3.V(793964788);
                        zI5 = c0127p3.i(s3) | c0127p3.g(i4Var) | c0127p3.i(track) | c0127p3.g(aVar7);
                        objL6 = c0127p3.L();
                        if (zI5) {
                            objL6 = new C0278o0(s3, (Object) i4Var, track, aVar7, 2);
                            c0127p3.f0(objL6);
                        } else {
                            objL6 = new C0278o0(s3, (Object) i4Var, track, aVar7, 2);
                            c0127p3.f0(objL6);
                        }
                        c0127p3.q(false);
                        android.support.v4.media.session.b.f(c0621fR12, "Remove from this playlist", null, false, null, (D2.a) objL6, c0127p3, 48, 28);
                    }
                    c0127p3.q(false);
                    C0.e(6, 0, c0127p3, androidx.compose.foundation.layout.a.o(nVar, f15, f12));
                    V.q qVarO7 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.layout.a.h(nVar, 1.0f), f5, 6);
                    p072t.e0 e0VarB7 = p072t.d0.b(AbstractC0785i.h(f12), hVar, c0127p3, 54);
                    i6 = c0127p3.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N10 = c0127p3.n();
                    V.q qVarD10 = V.a.d(c0127p3, qVarO7);
                    c0127p3.Z();
                    if (c0127p3.f2058O) {
                        c0127p3.m(c0810i2);
                    } else {
                        c0127p3.i0();
                    }
                    C0103d.V(c0809h5, c0127p3, e0VarB7);
                    C0103d.V(c0809h6, c0127p3, interfaceC0124n0N10);
                    if (c0127p3.f2058O) {
                        p046m0.a.h(i6, c0127p3, i6, c0809h7);
                    } else {
                        p046m0.a.h(i6, c0127p3, i6, c0809h7);
                    }
                    C0103d.V(c0809h9, c0127p3, qVarD10);
                    AbstractC0078n.a(G2.a.z(), null, androidx.compose.foundation.layout.a.t(nVar, 14), aVar4.f5175d, c0127p3, 432);
                    albumTitle = track.getAlbumTitle();
                    if (N2.o.G0(albumTitle)) {
                        albumTitle = "Single";
                    }
                    G.M.b(((Object) albumTitle) + " · " + ModelsKt.moodLabel(MoodsKt.resolveTrackMood(track)) + " · AR Stream", null, aVar4.f5175d, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, D0.J.b(bVar2.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p3, 0, 3120, 55290);
                    c0127p3.q(true);
                    AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.j(nVar, f7));
                    c0127p3.q(true);
                    c0127p3.q(false);
                    c0127p2 = c0127p3;
                } else {
                    w3 = w8;
                }
                w4 = w3;
                final int i120 = 0;
                objL = new D2.a() { // from class: V1.V2
                    /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // D2.a
                    public final Object a() {
                        MediaController mediaController;
                        Object value;
                        j4 j4Var2;
                        switch (i120) {
                            case 0:
                                String id = track.getId();
                                S2 s4 = s3;
                                s4.getClass();
                                E2.l.e("trackId", id);
                                MediaController mediaController2 = s4.f4235u;
                                if (mediaController2 != null) {
                                    T2.Q q4 = s4.f4227m;
                                    j4 j4Var3 = (j4) q4.getValue();
                                    Track track2 = (Track) j4Var3.f4700e.get(id);
                                    if (track2 != null) {
                                        List list2 = j4Var3.f4681H;
                                        if (list2.isEmpty()) {
                                            s4.K(id, p016e1.f.l(id));
                                        } else {
                                            String str4 = j4Var3.E;
                                            if (N2.o.G0(str4)) {
                                                s4.K(id, p016e1.f.l(id));
                                            } else if (id.equals(str4)) {
                                                s4.Z("Already playing now", "default");
                                            } else {
                                                ArrayList arrayListZ = p067r2.l.Z(list2);
                                                int iIndexOf = arrayListZ.indexOf(id);
                                                if (iIndexOf >= 0) {
                                                    arrayListZ.remove(iIndexOf);
                                                    mediaController2.removeMediaItem(iIndexOf);
                                                }
                                                int iIndexOf2 = arrayListZ.indexOf(str4);
                                                int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                arrayListZ.add(size, id);
                                                mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                s4.c0();
                                                while (true) {
                                                    Object value2 = q4.getValue();
                                                    ArrayList arrayList = arrayListZ;
                                                    if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                        s4.G();
                                                        s4.Z("Playing next", "success");
                                                    } else {
                                                        arrayListZ = arrayList;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                aVar7.a();
                                break;
                            case 1:
                                String id2 = track.getId();
                                S2 s5 = s3;
                                s5.getClass();
                                E2.l.e("trackId", id2);
                                T2.Q q5 = s5.f4227m;
                                Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                if (track3 != null) {
                                    j4 j4Var4 = (j4) q5.getValue();
                                    if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                        s5.K(id2, p016e1.f.l(id2));
                                        s5.Z("Added to queue", "success");
                                    } else {
                                        MediaController mediaController3 = s5.f4235u;
                                        if (mediaController3 != null) {
                                            mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                            do {
                                                value = q5.getValue();
                                                j4Var2 = (j4) value;
                                            } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                            s5.G();
                                            s5.Z("Added to queue", "success");
                                        }
                                    }
                                }
                                aVar7.a();
                                break;
                            case 2:
                                s3.d0(track.getId());
                                aVar7.a();
                                break;
                            default:
                                s3.e0(track.getId());
                                aVar7.a();
                                break;
                        }
                        return p064q2.y.f10150a;
                    }
                };
                c0127p3.f0(objL);
                c0127p3.q(false);
                float f16 = f4;
                w5 = w4;
                android.support.v4.media.session.b.f(c0621fK2, "Play next", null, false, null, (D2.a) objL, c0127p3, 48, 28);
                C0621f c0621fT4 = p046m0.d.T();
                c0127p3.V(793911258);
                zI2 = c0127p3.i(s3) | c0127p3.i(track) | c0127p3.g(aVar7);
                objL2 = c0127p3.L();
                if (zI2) {
                    final int i1111 = 1;
                    objL2 = new D2.a() { // from class: V1.V2
                        /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        @Override // D2.a
                        public final Object a() {
                            MediaController mediaController;
                            Object value;
                            j4 j4Var2;
                            switch (i1111) {
                                case 0:
                                    String id = track.getId();
                                    S2 s4 = s3;
                                    s4.getClass();
                                    E2.l.e("trackId", id);
                                    MediaController mediaController2 = s4.f4235u;
                                    if (mediaController2 != null) {
                                        T2.Q q4 = s4.f4227m;
                                        j4 j4Var3 = (j4) q4.getValue();
                                        Track track2 = (Track) j4Var3.f4700e.get(id);
                                        if (track2 != null) {
                                            List list2 = j4Var3.f4681H;
                                            if (list2.isEmpty()) {
                                                s4.K(id, p016e1.f.l(id));
                                            } else {
                                                String str4 = j4Var3.E;
                                                if (N2.o.G0(str4)) {
                                                    s4.K(id, p016e1.f.l(id));
                                                } else if (id.equals(str4)) {
                                                    s4.Z("Already playing now", "default");
                                                } else {
                                                    ArrayList arrayListZ = p067r2.l.Z(list2);
                                                    int iIndexOf = arrayListZ.indexOf(id);
                                                    if (iIndexOf >= 0) {
                                                        arrayListZ.remove(iIndexOf);
                                                        mediaController2.removeMediaItem(iIndexOf);
                                                    }
                                                    int iIndexOf2 = arrayListZ.indexOf(str4);
                                                    int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                    arrayListZ.add(size, id);
                                                    mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                    s4.c0();
                                                    while (true) {
                                                        Object value2 = q4.getValue();
                                                        ArrayList arrayList = arrayListZ;
                                                        if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                            s4.G();
                                                            s4.Z("Playing next", "success");
                                                        } else {
                                                            arrayListZ = arrayList;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    aVar7.a();
                                    break;
                                case 1:
                                    String id2 = track.getId();
                                    S2 s5 = s3;
                                    s5.getClass();
                                    E2.l.e("trackId", id2);
                                    T2.Q q5 = s5.f4227m;
                                    Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                    if (track3 != null) {
                                        j4 j4Var4 = (j4) q5.getValue();
                                        if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                            s5.K(id2, p016e1.f.l(id2));
                                            s5.Z("Added to queue", "success");
                                        } else {
                                            MediaController mediaController3 = s5.f4235u;
                                            if (mediaController3 != null) {
                                                mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                                do {
                                                    value = q5.getValue();
                                                    j4Var2 = (j4) value;
                                                } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                                s5.G();
                                                s5.Z("Added to queue", "success");
                                            }
                                        }
                                    }
                                    aVar7.a();
                                    break;
                                case 2:
                                    s3.d0(track.getId());
                                    aVar7.a();
                                    break;
                                default:
                                    s3.e0(track.getId());
                                    aVar7.a();
                                    break;
                            }
                            return p064q2.y.f10150a;
                        }
                    };
                    c0127p3.f0(objL2);
                } else {
                    final int i1112 = 1;
                    objL2 = new D2.a() { // from class: V1.V2
                        /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        @Override // D2.a
                        public final Object a() {
                            MediaController mediaController;
                            Object value;
                            j4 j4Var2;
                            switch (i1112) {
                                case 0:
                                    String id = track.getId();
                                    S2 s4 = s3;
                                    s4.getClass();
                                    E2.l.e("trackId", id);
                                    MediaController mediaController2 = s4.f4235u;
                                    if (mediaController2 != null) {
                                        T2.Q q4 = s4.f4227m;
                                        j4 j4Var3 = (j4) q4.getValue();
                                        Track track2 = (Track) j4Var3.f4700e.get(id);
                                        if (track2 != null) {
                                            List list2 = j4Var3.f4681H;
                                            if (list2.isEmpty()) {
                                                s4.K(id, p016e1.f.l(id));
                                            } else {
                                                String str4 = j4Var3.E;
                                                if (N2.o.G0(str4)) {
                                                    s4.K(id, p016e1.f.l(id));
                                                } else if (id.equals(str4)) {
                                                    s4.Z("Already playing now", "default");
                                                } else {
                                                    ArrayList arrayListZ = p067r2.l.Z(list2);
                                                    int iIndexOf = arrayListZ.indexOf(id);
                                                    if (iIndexOf >= 0) {
                                                        arrayListZ.remove(iIndexOf);
                                                        mediaController2.removeMediaItem(iIndexOf);
                                                    }
                                                    int iIndexOf2 = arrayListZ.indexOf(str4);
                                                    int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                    arrayListZ.add(size, id);
                                                    mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                    s4.c0();
                                                    while (true) {
                                                        Object value2 = q4.getValue();
                                                        ArrayList arrayList = arrayListZ;
                                                        if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                            s4.G();
                                                            s4.Z("Playing next", "success");
                                                        } else {
                                                            arrayListZ = arrayList;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    aVar7.a();
                                    break;
                                case 1:
                                    String id2 = track.getId();
                                    S2 s5 = s3;
                                    s5.getClass();
                                    E2.l.e("trackId", id2);
                                    T2.Q q5 = s5.f4227m;
                                    Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                    if (track3 != null) {
                                        j4 j4Var4 = (j4) q5.getValue();
                                        if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                            s5.K(id2, p016e1.f.l(id2));
                                            s5.Z("Added to queue", "success");
                                        } else {
                                            MediaController mediaController3 = s5.f4235u;
                                            if (mediaController3 != null) {
                                                mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                                do {
                                                    value = q5.getValue();
                                                    j4Var2 = (j4) value;
                                                } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                                s5.G();
                                                s5.Z("Added to queue", "success");
                                            }
                                        }
                                    }
                                    aVar7.a();
                                    break;
                                case 2:
                                    s3.d0(track.getId());
                                    aVar7.a();
                                    break;
                                default:
                                    s3.e0(track.getId());
                                    aVar7.a();
                                    break;
                            }
                            return p064q2.y.f10150a;
                        }
                    };
                    c0127p3.f0(objL2);
                }
                c0127p3.q(false);
                android.support.v4.media.session.b.f(c0621fT4, "Add to queue", null, false, null, (D2.a) objL2, c0127p3, 48, 28);
                if (z3) {
                    c0621fY = E1.b.J();
                } else {
                    c0621fY = G2.a.y();
                }
                if (zContains2) {
                    strJ = B.j.j("Downloading… ", "%", iFloatValue);
                } else if (z3) {
                    strJ = "Remove download";
                } else {
                    strJ = "Download high quality";
                }
                boolean z7 = !zContains2;
                if (z3) {
                    aVar3 = aVar5;
                    c0518u = new C0518u(aVar3.f5182k);
                } else {
                    aVar3 = aVar5;
                    c0518u = null;
                }
                c0127p3.V(793930270);
                zI3 = c0127p3.i(s3) | c0127p3.i(track) | c0127p3.g(aVar7);
                objL3 = c0127p3.L();
                if (zI3) {
                    w6 = w5;
                    if (objL3 == w6) {
                        w7 = w6;
                    }
                    c0127p3.q(false);
                    J.W w15 = w7;
                    aVar4 = aVar3;
                    android.support.v4.media.session.b.f(c0621fY, strJ, null, z7, c0518u, (D2.a) objL3, c0127p3, 0, 4);
                    if (zContains) {
                        c0621fE = p3.d.B();
                    } else {
                        c0621fE = p3.l.E();
                    }
                    if (zContains) {
                        str3 = "Remove from Liked Songs";
                    } else {
                        str3 = "Add to Liked Songs";
                    }
                    if (zContains) {
                        c0518u2 = new C0518u(aVar4.f5179h);
                    } else {
                        c0518u2 = null;
                    }
                    c0127p3.V(793942106);
                    zI4 = c0127p3.i(s3) | c0127p3.i(track) | c0127p3.g(aVar7);
                    objL4 = c0127p3.L();
                    if (zI4) {
                        final int i1113 = 3;
                        objL4 = new D2.a() { // from class: V1.V2
                            /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                            /* JADX WARN: Type inference fix 'apply assigned field type' failed
                            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                             */
                            @Override // D2.a
                            public final Object a() {
                                MediaController mediaController;
                                Object value;
                                j4 j4Var2;
                                switch (i1113) {
                                    case 0:
                                        String id = track.getId();
                                        S2 s4 = s3;
                                        s4.getClass();
                                        E2.l.e("trackId", id);
                                        MediaController mediaController2 = s4.f4235u;
                                        if (mediaController2 != null) {
                                            T2.Q q4 = s4.f4227m;
                                            j4 j4Var3 = (j4) q4.getValue();
                                            Track track2 = (Track) j4Var3.f4700e.get(id);
                                            if (track2 != null) {
                                                List list2 = j4Var3.f4681H;
                                                if (list2.isEmpty()) {
                                                    s4.K(id, p016e1.f.l(id));
                                                } else {
                                                    String str4 = j4Var3.E;
                                                    if (N2.o.G0(str4)) {
                                                        s4.K(id, p016e1.f.l(id));
                                                    } else if (id.equals(str4)) {
                                                        s4.Z("Already playing now", "default");
                                                    } else {
                                                        ArrayList arrayListZ = p067r2.l.Z(list2);
                                                        int iIndexOf = arrayListZ.indexOf(id);
                                                        if (iIndexOf >= 0) {
                                                            arrayListZ.remove(iIndexOf);
                                                            mediaController2.removeMediaItem(iIndexOf);
                                                        }
                                                        int iIndexOf2 = arrayListZ.indexOf(str4);
                                                        int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                        arrayListZ.add(size, id);
                                                        mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                        s4.c0();
                                                        while (true) {
                                                            Object value2 = q4.getValue();
                                                            ArrayList arrayList = arrayListZ;
                                                            if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                                s4.G();
                                                                s4.Z("Playing next", "success");
                                                            } else {
                                                                arrayListZ = arrayList;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        aVar7.a();
                                        break;
                                    case 1:
                                        String id2 = track.getId();
                                        S2 s5 = s3;
                                        s5.getClass();
                                        E2.l.e("trackId", id2);
                                        T2.Q q5 = s5.f4227m;
                                        Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                        if (track3 != null) {
                                            j4 j4Var4 = (j4) q5.getValue();
                                            if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                                s5.K(id2, p016e1.f.l(id2));
                                                s5.Z("Added to queue", "success");
                                            } else {
                                                MediaController mediaController3 = s5.f4235u;
                                                if (mediaController3 != null) {
                                                    mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                                    do {
                                                        value = q5.getValue();
                                                        j4Var2 = (j4) value;
                                                    } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                                    s5.G();
                                                    s5.Z("Added to queue", "success");
                                                }
                                            }
                                        }
                                        aVar7.a();
                                        break;
                                    case 2:
                                        s3.d0(track.getId());
                                        aVar7.a();
                                        break;
                                    default:
                                        s3.e0(track.getId());
                                        aVar7.a();
                                        break;
                                }
                                return p064q2.y.f10150a;
                            }
                        };
                        c0127p3.f0(objL4);
                    } else {
                        final int i1114 = 3;
                        objL4 = new D2.a() { // from class: V1.V2
                            /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                            /* JADX WARN: Type inference fix 'apply assigned field type' failed
                            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                             */
                            @Override // D2.a
                            public final Object a() {
                                MediaController mediaController;
                                Object value;
                                j4 j4Var2;
                                switch (i1114) {
                                    case 0:
                                        String id = track.getId();
                                        S2 s4 = s3;
                                        s4.getClass();
                                        E2.l.e("trackId", id);
                                        MediaController mediaController2 = s4.f4235u;
                                        if (mediaController2 != null) {
                                            T2.Q q4 = s4.f4227m;
                                            j4 j4Var3 = (j4) q4.getValue();
                                            Track track2 = (Track) j4Var3.f4700e.get(id);
                                            if (track2 != null) {
                                                List list2 = j4Var3.f4681H;
                                                if (list2.isEmpty()) {
                                                    s4.K(id, p016e1.f.l(id));
                                                } else {
                                                    String str4 = j4Var3.E;
                                                    if (N2.o.G0(str4)) {
                                                        s4.K(id, p016e1.f.l(id));
                                                    } else if (id.equals(str4)) {
                                                        s4.Z("Already playing now", "default");
                                                    } else {
                                                        ArrayList arrayListZ = p067r2.l.Z(list2);
                                                        int iIndexOf = arrayListZ.indexOf(id);
                                                        if (iIndexOf >= 0) {
                                                            arrayListZ.remove(iIndexOf);
                                                            mediaController2.removeMediaItem(iIndexOf);
                                                        }
                                                        int iIndexOf2 = arrayListZ.indexOf(str4);
                                                        int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                        arrayListZ.add(size, id);
                                                        mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                        s4.c0();
                                                        while (true) {
                                                            Object value2 = q4.getValue();
                                                            ArrayList arrayList = arrayListZ;
                                                            if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                                s4.G();
                                                                s4.Z("Playing next", "success");
                                                            } else {
                                                                arrayListZ = arrayList;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        aVar7.a();
                                        break;
                                    case 1:
                                        String id2 = track.getId();
                                        S2 s5 = s3;
                                        s5.getClass();
                                        E2.l.e("trackId", id2);
                                        T2.Q q5 = s5.f4227m;
                                        Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                        if (track3 != null) {
                                            j4 j4Var4 = (j4) q5.getValue();
                                            if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                                s5.K(id2, p016e1.f.l(id2));
                                                s5.Z("Added to queue", "success");
                                            } else {
                                                MediaController mediaController3 = s5.f4235u;
                                                if (mediaController3 != null) {
                                                    mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                                    do {
                                                        value = q5.getValue();
                                                        j4Var2 = (j4) value;
                                                    } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                                    s5.G();
                                                    s5.Z("Added to queue", "success");
                                                }
                                            }
                                        }
                                        aVar7.a();
                                        break;
                                    case 2:
                                        s3.d0(track.getId());
                                        aVar7.a();
                                        break;
                                    default:
                                        s3.e0(track.getId());
                                        aVar7.a();
                                        break;
                                }
                                return p064q2.y.f10150a;
                            }
                        };
                        c0127p3.f0(objL4);
                    }
                    c0127p3.q(false);
                    android.support.v4.media.session.b.f(c0621fE, str3, null, false, c0518u2, (D2.a) objL4, c0127p3, 0, 12);
                    C0621f c0621fP7 = android.support.v4.media.session.b.P();
                    C0621f c0621fD7 = p3.l.D();
                    c0127p3.V(793946732);
                    zG = c0127p3.g(interfaceC0102c0);
                    objL5 = c0127p3.L();
                    if (zG) {
                        objL5 = new C0267m(interfaceC0102c0, 10);
                        c0127p3.f0(objL5);
                    } else {
                        objL5 = new C0267m(interfaceC0102c0, 10);
                        c0127p3.f0(objL5);
                    }
                    c0127p3.q(false);
                    android.support.v4.media.session.b.f(c0621fP7, "Add to playlist", c0621fD7, false, null, (D2.a) objL5, c0127p3, 48, 24);
                    c0127p3.V(793948569);
                    i4Var = this.f4352k;
                    if (i4Var.f4656b != null) {
                        C0621f c0621fR13 = E1.b.R();
                        c0127p3.V(793952356);
                        zI6 = c0127p3.i(s3) | c0127p3.g(i4Var) | c0127p3.g(aVar7);
                        objL7 = c0127p3.L();
                        if (zI6) {
                            objL7 = new P0(s3, i4Var, aVar7, 3);
                            c0127p3.f0(objL7);
                        } else {
                            objL7 = new P0(s3, i4Var, aVar7, 3);
                            c0127p3.f0(objL7);
                        }
                        c0127p3.q(false);
                        android.support.v4.media.session.b.f(c0621fR13, "Remove from queue", null, false, null, (D2.a) objL7, c0127p3, 48, 28);
                    }
                    c0127p3.q(false);
                    c0127p3.V(793960753);
                    if (i4Var.f4657c != null) {
                        C0621f c0621fR14 = E1.b.R();
                        c0127p3.V(793964788);
                        zI5 = c0127p3.i(s3) | c0127p3.g(i4Var) | c0127p3.i(track) | c0127p3.g(aVar7);
                        objL6 = c0127p3.L();
                        if (zI5) {
                            objL6 = new C0278o0(s3, (Object) i4Var, track, aVar7, 2);
                            c0127p3.f0(objL6);
                        } else {
                            objL6 = new C0278o0(s3, (Object) i4Var, track, aVar7, 2);
                            c0127p3.f0(objL6);
                        }
                        c0127p3.q(false);
                        android.support.v4.media.session.b.f(c0621fR14, "Remove from this playlist", null, false, null, (D2.a) objL6, c0127p3, 48, 28);
                    }
                    c0127p3.q(false);
                    C0.e(6, 0, c0127p3, androidx.compose.foundation.layout.a.o(nVar, f16, f12));
                    V.q qVarO8 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.layout.a.h(nVar, 1.0f), f5, 6);
                    p072t.e0 e0VarB8 = p072t.d0.b(AbstractC0785i.h(f12), hVar, c0127p3, 54);
                    i6 = c0127p3.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N11 = c0127p3.n();
                    V.q qVarD11 = V.a.d(c0127p3, qVarO8);
                    c0127p3.Z();
                    if (c0127p3.f2058O) {
                        c0127p3.m(c0810i2);
                    } else {
                        c0127p3.i0();
                    }
                    C0103d.V(c0809h5, c0127p3, e0VarB8);
                    C0103d.V(c0809h6, c0127p3, interfaceC0124n0N11);
                    if (c0127p3.f2058O) {
                        p046m0.a.h(i6, c0127p3, i6, c0809h7);
                    } else {
                        p046m0.a.h(i6, c0127p3, i6, c0809h7);
                    }
                    C0103d.V(c0809h9, c0127p3, qVarD11);
                    AbstractC0078n.a(G2.a.z(), null, androidx.compose.foundation.layout.a.t(nVar, 14), aVar4.f5175d, c0127p3, 432);
                    albumTitle = track.getAlbumTitle();
                    if (N2.o.G0(albumTitle)) {
                        albumTitle = "Single";
                    }
                    G.M.b(((Object) albumTitle) + " · " + ModelsKt.moodLabel(MoodsKt.resolveTrackMood(track)) + " · AR Stream", null, aVar4.f5175d, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, D0.J.b(bVar2.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p3, 0, 3120, 55290);
                    c0127p3.q(true);
                    AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.j(nVar, f7));
                    c0127p3.q(true);
                    c0127p3.q(false);
                    c0127p2 = c0127p3;
                } else {
                    w6 = w5;
                }
                w7 = w6;
                final int i1115 = 2;
                objL3 = new D2.a() { // from class: V1.V2
                    /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // D2.a
                    public final Object a() {
                        MediaController mediaController;
                        Object value;
                        j4 j4Var2;
                        switch (i1115) {
                            case 0:
                                String id = track.getId();
                                S2 s4 = s3;
                                s4.getClass();
                                E2.l.e("trackId", id);
                                MediaController mediaController2 = s4.f4235u;
                                if (mediaController2 != null) {
                                    T2.Q q4 = s4.f4227m;
                                    j4 j4Var3 = (j4) q4.getValue();
                                    Track track2 = (Track) j4Var3.f4700e.get(id);
                                    if (track2 != null) {
                                        List list2 = j4Var3.f4681H;
                                        if (list2.isEmpty()) {
                                            s4.K(id, p016e1.f.l(id));
                                        } else {
                                            String str4 = j4Var3.E;
                                            if (N2.o.G0(str4)) {
                                                s4.K(id, p016e1.f.l(id));
                                            } else if (id.equals(str4)) {
                                                s4.Z("Already playing now", "default");
                                            } else {
                                                ArrayList arrayListZ = p067r2.l.Z(list2);
                                                int iIndexOf = arrayListZ.indexOf(id);
                                                if (iIndexOf >= 0) {
                                                    arrayListZ.remove(iIndexOf);
                                                    mediaController2.removeMediaItem(iIndexOf);
                                                }
                                                int iIndexOf2 = arrayListZ.indexOf(str4);
                                                int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                arrayListZ.add(size, id);
                                                mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                s4.c0();
                                                while (true) {
                                                    Object value2 = q4.getValue();
                                                    ArrayList arrayList = arrayListZ;
                                                    if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                        s4.G();
                                                        s4.Z("Playing next", "success");
                                                    } else {
                                                        arrayListZ = arrayList;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                aVar7.a();
                                break;
                            case 1:
                                String id2 = track.getId();
                                S2 s5 = s3;
                                s5.getClass();
                                E2.l.e("trackId", id2);
                                T2.Q q5 = s5.f4227m;
                                Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                if (track3 != null) {
                                    j4 j4Var4 = (j4) q5.getValue();
                                    if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                        s5.K(id2, p016e1.f.l(id2));
                                        s5.Z("Added to queue", "success");
                                    } else {
                                        MediaController mediaController3 = s5.f4235u;
                                        if (mediaController3 != null) {
                                            mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                            do {
                                                value = q5.getValue();
                                                j4Var2 = (j4) value;
                                            } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                            s5.G();
                                            s5.Z("Added to queue", "success");
                                        }
                                    }
                                }
                                aVar7.a();
                                break;
                            case 2:
                                s3.d0(track.getId());
                                aVar7.a();
                                break;
                            default:
                                s3.e0(track.getId());
                                aVar7.a();
                                break;
                        }
                        return p064q2.y.f10150a;
                    }
                };
                c0127p3.f0(objL3);
                c0127p3.q(false);
                J.W w16 = w7;
                aVar4 = aVar3;
                android.support.v4.media.session.b.f(c0621fY, strJ, null, z7, c0518u, (D2.a) objL3, c0127p3, 0, 4);
                if (zContains) {
                    c0621fE = p3.d.B();
                } else {
                    c0621fE = p3.l.E();
                }
                if (zContains) {
                    str3 = "Remove from Liked Songs";
                } else {
                    str3 = "Add to Liked Songs";
                }
                if (zContains) {
                    c0518u2 = new C0518u(aVar4.f5179h);
                } else {
                    c0518u2 = null;
                }
                c0127p3.V(793942106);
                zI4 = c0127p3.i(s3) | c0127p3.i(track) | c0127p3.g(aVar7);
                objL4 = c0127p3.L();
                if (zI4) {
                    final int i1116 = 3;
                    objL4 = new D2.a() { // from class: V1.V2
                        /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        @Override // D2.a
                        public final Object a() {
                            MediaController mediaController;
                            Object value;
                            j4 j4Var2;
                            switch (i1116) {
                                case 0:
                                    String id = track.getId();
                                    S2 s4 = s3;
                                    s4.getClass();
                                    E2.l.e("trackId", id);
                                    MediaController mediaController2 = s4.f4235u;
                                    if (mediaController2 != null) {
                                        T2.Q q4 = s4.f4227m;
                                        j4 j4Var3 = (j4) q4.getValue();
                                        Track track2 = (Track) j4Var3.f4700e.get(id);
                                        if (track2 != null) {
                                            List list2 = j4Var3.f4681H;
                                            if (list2.isEmpty()) {
                                                s4.K(id, p016e1.f.l(id));
                                            } else {
                                                String str4 = j4Var3.E;
                                                if (N2.o.G0(str4)) {
                                                    s4.K(id, p016e1.f.l(id));
                                                } else if (id.equals(str4)) {
                                                    s4.Z("Already playing now", "default");
                                                } else {
                                                    ArrayList arrayListZ = p067r2.l.Z(list2);
                                                    int iIndexOf = arrayListZ.indexOf(id);
                                                    if (iIndexOf >= 0) {
                                                        arrayListZ.remove(iIndexOf);
                                                        mediaController2.removeMediaItem(iIndexOf);
                                                    }
                                                    int iIndexOf2 = arrayListZ.indexOf(str4);
                                                    int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                    arrayListZ.add(size, id);
                                                    mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                    s4.c0();
                                                    while (true) {
                                                        Object value2 = q4.getValue();
                                                        ArrayList arrayList = arrayListZ;
                                                        if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                            s4.G();
                                                            s4.Z("Playing next", "success");
                                                        } else {
                                                            arrayListZ = arrayList;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    aVar7.a();
                                    break;
                                case 1:
                                    String id2 = track.getId();
                                    S2 s5 = s3;
                                    s5.getClass();
                                    E2.l.e("trackId", id2);
                                    T2.Q q5 = s5.f4227m;
                                    Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                    if (track3 != null) {
                                        j4 j4Var4 = (j4) q5.getValue();
                                        if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                            s5.K(id2, p016e1.f.l(id2));
                                            s5.Z("Added to queue", "success");
                                        } else {
                                            MediaController mediaController3 = s5.f4235u;
                                            if (mediaController3 != null) {
                                                mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                                do {
                                                    value = q5.getValue();
                                                    j4Var2 = (j4) value;
                                                } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                                s5.G();
                                                s5.Z("Added to queue", "success");
                                            }
                                        }
                                    }
                                    aVar7.a();
                                    break;
                                case 2:
                                    s3.d0(track.getId());
                                    aVar7.a();
                                    break;
                                default:
                                    s3.e0(track.getId());
                                    aVar7.a();
                                    break;
                            }
                            return p064q2.y.f10150a;
                        }
                    };
                    c0127p3.f0(objL4);
                } else {
                    final int i1117 = 3;
                    objL4 = new D2.a() { // from class: V1.V2
                        /* JADX WARN: Code duplicated, block: B:56:0x0207  */
                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        @Override // D2.a
                        public final Object a() {
                            MediaController mediaController;
                            Object value;
                            j4 j4Var2;
                            switch (i1117) {
                                case 0:
                                    String id = track.getId();
                                    S2 s4 = s3;
                                    s4.getClass();
                                    E2.l.e("trackId", id);
                                    MediaController mediaController2 = s4.f4235u;
                                    if (mediaController2 != null) {
                                        T2.Q q4 = s4.f4227m;
                                        j4 j4Var3 = (j4) q4.getValue();
                                        Track track2 = (Track) j4Var3.f4700e.get(id);
                                        if (track2 != null) {
                                            List list2 = j4Var3.f4681H;
                                            if (list2.isEmpty()) {
                                                s4.K(id, p016e1.f.l(id));
                                            } else {
                                                String str4 = j4Var3.E;
                                                if (N2.o.G0(str4)) {
                                                    s4.K(id, p016e1.f.l(id));
                                                } else if (id.equals(str4)) {
                                                    s4.Z("Already playing now", "default");
                                                } else {
                                                    ArrayList arrayListZ = p067r2.l.Z(list2);
                                                    int iIndexOf = arrayListZ.indexOf(id);
                                                    if (iIndexOf >= 0) {
                                                        arrayListZ.remove(iIndexOf);
                                                        mediaController2.removeMediaItem(iIndexOf);
                                                    }
                                                    int iIndexOf2 = arrayListZ.indexOf(str4);
                                                    int size = iIndexOf2 >= 0 ? iIndexOf2 + 1 : arrayListZ.size();
                                                    arrayListZ.add(size, id);
                                                    mediaController2.addMediaItems(size, p016e1.f.l(s4.j(track2)));
                                                    s4.c0();
                                                    while (true) {
                                                        Object value2 = q4.getValue();
                                                        ArrayList arrayList = arrayListZ;
                                                        if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533))) {
                                                            s4.G();
                                                            s4.Z("Playing next", "success");
                                                        } else {
                                                            arrayListZ = arrayList;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    aVar7.a();
                                    break;
                                case 1:
                                    String id2 = track.getId();
                                    S2 s5 = s3;
                                    s5.getClass();
                                    E2.l.e("trackId", id2);
                                    T2.Q q5 = s5.f4227m;
                                    Track track3 = (Track) ((j4) q5.getValue()).f4700e.get(id2);
                                    if (track3 != null) {
                                        j4 j4Var4 = (j4) q5.getValue();
                                        if (j4Var4.f4681H.isEmpty() || N2.o.G0(j4Var4.E) || ((mediaController = s5.f4235u) != null && mediaController.getMediaItemCount() == 0)) {
                                            s5.K(id2, p016e1.f.l(id2));
                                            s5.Z("Added to queue", "success");
                                        } else {
                                            MediaController mediaController3 = s5.f4235u;
                                            if (mediaController3 != null) {
                                                mediaController3.addMediaItems(p016e1.f.l(s5.j(track3)));
                                                do {
                                                    value = q5.getValue();
                                                    j4Var2 = (j4) value;
                                                } while (!q5.h(value, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p067r2.l.R(j4Var2.f4681H, id2), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65533)));
                                                s5.G();
                                                s5.Z("Added to queue", "success");
                                            }
                                        }
                                    }
                                    aVar7.a();
                                    break;
                                case 2:
                                    s3.d0(track.getId());
                                    aVar7.a();
                                    break;
                                default:
                                    s3.e0(track.getId());
                                    aVar7.a();
                                    break;
                            }
                            return p064q2.y.f10150a;
                        }
                    };
                    c0127p3.f0(objL4);
                }
                c0127p3.q(false);
                android.support.v4.media.session.b.f(c0621fE, str3, null, false, c0518u2, (D2.a) objL4, c0127p3, 0, 12);
                C0621f c0621fP8 = android.support.v4.media.session.b.P();
                C0621f c0621fD8 = p3.l.D();
                c0127p3.V(793946732);
                zG = c0127p3.g(interfaceC0102c0);
                objL5 = c0127p3.L();
                if (zG) {
                    objL5 = new C0267m(interfaceC0102c0, 10);
                    c0127p3.f0(objL5);
                } else {
                    objL5 = new C0267m(interfaceC0102c0, 10);
                    c0127p3.f0(objL5);
                }
                c0127p3.q(false);
                android.support.v4.media.session.b.f(c0621fP8, "Add to playlist", c0621fD8, false, null, (D2.a) objL5, c0127p3, 48, 24);
                c0127p3.V(793948569);
                i4Var = this.f4352k;
                if (i4Var.f4656b != null) {
                    C0621f c0621fR15 = E1.b.R();
                    c0127p3.V(793952356);
                    zI6 = c0127p3.i(s3) | c0127p3.g(i4Var) | c0127p3.g(aVar7);
                    objL7 = c0127p3.L();
                    if (zI6) {
                        objL7 = new P0(s3, i4Var, aVar7, 3);
                        c0127p3.f0(objL7);
                    } else {
                        objL7 = new P0(s3, i4Var, aVar7, 3);
                        c0127p3.f0(objL7);
                    }
                    c0127p3.q(false);
                    android.support.v4.media.session.b.f(c0621fR15, "Remove from queue", null, false, null, (D2.a) objL7, c0127p3, 48, 28);
                }
                c0127p3.q(false);
                c0127p3.V(793960753);
                if (i4Var.f4657c != null) {
                    C0621f c0621fR16 = E1.b.R();
                    c0127p3.V(793964788);
                    zI5 = c0127p3.i(s3) | c0127p3.g(i4Var) | c0127p3.i(track) | c0127p3.g(aVar7);
                    objL6 = c0127p3.L();
                    if (zI5) {
                        objL6 = new C0278o0(s3, (Object) i4Var, track, aVar7, 2);
                        c0127p3.f0(objL6);
                    } else {
                        objL6 = new C0278o0(s3, (Object) i4Var, track, aVar7, 2);
                        c0127p3.f0(objL6);
                    }
                    c0127p3.q(false);
                    android.support.v4.media.session.b.f(c0621fR16, "Remove from this playlist", null, false, null, (D2.a) objL6, c0127p3, 48, 28);
                }
                c0127p3.q(false);
                C0.e(6, 0, c0127p3, androidx.compose.foundation.layout.a.o(nVar, f16, f12));
                V.q qVarO9 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.layout.a.h(nVar, 1.0f), f5, 6);
                p072t.e0 e0VarB9 = p072t.d0.b(AbstractC0785i.h(f12), hVar, c0127p3, 54);
                i6 = c0127p3.f2059P;
                InterfaceC0124n0 interfaceC0124n0N12 = c0127p3.n();
                V.q qVarD12 = V.a.d(c0127p3, qVarO9);
                c0127p3.Z();
                if (c0127p3.f2058O) {
                    c0127p3.m(c0810i2);
                } else {
                    c0127p3.i0();
                }
                C0103d.V(c0809h5, c0127p3, e0VarB9);
                C0103d.V(c0809h6, c0127p3, interfaceC0124n0N12);
                if (c0127p3.f2058O) {
                    p046m0.a.h(i6, c0127p3, i6, c0809h7);
                } else {
                    p046m0.a.h(i6, c0127p3, i6, c0809h7);
                }
                C0103d.V(c0809h9, c0127p3, qVarD12);
                AbstractC0078n.a(G2.a.z(), null, androidx.compose.foundation.layout.a.t(nVar, 14), aVar4.f5175d, c0127p3, 432);
                albumTitle = track.getAlbumTitle();
                if (N2.o.G0(albumTitle)) {
                    albumTitle = "Single";
                }
                G.M.b(((Object) albumTitle) + " · " + ModelsKt.moodLabel(MoodsKt.resolveTrackMood(track)) + " · AR Stream", null, aVar4.f5175d, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, D0.J.b(bVar2.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p3, 0, 3120, 55290);
                c0127p3.q(true);
                AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.j(nVar, f7));
                c0127p3.q(true);
                c0127p3.q(false);
                c0127p2 = c0127p3;
            } else {
                S2 s4 = s3;
                V.h hVar2 = hVar;
                float f17 = f10;
                Track track2 = track;
                c0127p3.V(-1636995161);
                float f18 = 8;
                V.q qVarO10 = androidx.compose.foundation.layout.a.o(AbstractC0551d.r(androidx.compose.foundation.layout.a.h(nVar, 1.0f), AbstractC0551d.o(c0127p3)), f6, f18);
                C0798w c0798wA4 = AbstractC0796u.a(c0779c, gVar, c0127p3, 0);
                int i20 = c0127p3.f2059P;
                InterfaceC0124n0 interfaceC0124n0N13 = c0127p3.n();
                V.q qVarD13 = V.a.d(c0127p3, qVarO10);
                c0127p3.Z();
                if (c0127p3.f2058O) {
                    c0127p3.m(c0810i);
                } else {
                    c0127p3.i0();
                }
                C0103d.V(c0809h, c0127p3, c0798wA4);
                C0103d.V(c0809h2, c0127p3, interfaceC0124n0N13);
                if (c0127p3.f2058O || !E2.l.a(c0127p3.L(), Integer.valueOf(i20))) {
                    p046m0.a.h(i20, c0127p3, i20, c0809h3);
                }
                C0103d.V(c0809h4, c0127p3, qVarD13);
                C0621f c0621fW = G2.a.w();
                c0127p3.V(794013703);
                boolean zG3 = c0127p3.g(interfaceC0102c0);
                Object objL9 = c0127p3.L();
                if (zG3 || objL9 == w8) {
                    objL9 = new C0267m(interfaceC0102c0, 11);
                    c0127p3.f0(objL9);
                }
                c0127p3.q(false);
                V.n nVar2 = nVar;
                float f19 = f5;
                float f20 = f18;
                J.W w17 = w8;
                float f21 = f6;
                V.g gVar2 = gVar;
                android.support.v4.media.session.b.f(c0621fW, "Back", null, false, null, (D2.a) objL9, c0127p3, 48, 28);
                c0127p3.V(794015443);
                if (j4Var.f4701f.isEmpty()) {
                    aVar = aVar5;
                    bVar = bVar2;
                    G.M.b("No personal playlists yet. Create one in Your Library.", androidx.compose.foundation.layout.a.o(nVar2, 14, f21), aVar5.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar2.f5204k, c0127p3, 54, 0, 65528);
                    c0127p = c0127p3;
                } else {
                    aVar = aVar5;
                    bVar = bVar2;
                    c0127p = c0127p3;
                }
                boolean z8 = false;
                c0127p.q(false);
                c0127p.V(794031254);
                Iterator it2 = j4Var.f4701f.iterator();
                while (it2.hasNext()) {
                    UserPlaylist userPlaylist = (UserPlaylist) it2.next();
                    long jAsColor = ModelsKt.asColor(ModelsKt.paletteFor(userPlaylist.getPaletteKey()).getAccent());
                    V.n nVar3 = nVar2;
                    V.q qVarN = G2.a.n(androidx.compose.foundation.layout.a.h(nVar3, 1.0f), p086x.e.a(14));
                    c0127p.V(1564077890);
                    S2 s5 = s4;
                    Track track3 = track2;
                    D2.a aVar8 = aVar7;
                    boolean zI7 = c0127p.i(s5) | c0127p.i(userPlaylist) | c0127p.i(track3) | c0127p.g(aVar8);
                    Object objL10 = c0127p.L();
                    J.W w18 = w17;
                    if (zI7 || objL10 == w18) {
                        objL10 = new C0278o0(s5, (Object) userPlaylist, track3, aVar8, 1);
                        c0127p.f0(objL10);
                    }
                    c0127p.q(z8);
                    float f22 = f19;
                    V.q qVarO11 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(qVarN, false, null, null, (D2.a) objL10, 7), f22, 11);
                    V.h hVar3 = hVar2;
                    p072t.e0 e0VarB10 = p072t.d0.b(AbstractC0785i.f10859a, hVar3, c0127p, 48);
                    int i21 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N14 = c0127p.n();
                    V.q qVarD14 = V.a.d(c0127p, qVarO11);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i3 = C0811j.f11347b;
                    c0127p.Z();
                    Iterator it3 = it2;
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i3);
                    } else {
                        c0127p.i0();
                    }
                    C0809h c0809h10 = C0811j.f11351f;
                    C0103d.V(c0809h10, c0127p, e0VarB10);
                    C0809h c0809h11 = C0811j.f11350e;
                    C0103d.V(c0809h11, c0127p, interfaceC0124n0N14);
                    C0809h c0809h12 = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        aVar2 = aVar8;
                    } else {
                        aVar2 = aVar8;
                        if (!E2.l.a(c0127p.L(), Integer.valueOf(i21))) {
                        }
                        C0809h c0809h13 = C0811j.f11349d;
                        C0103d.V(c0809h13, c0127p, qVarD14);
                        V.q qVarT = androidx.compose.foundation.layout.a.t(nVar3, 22);
                        p086x.d dVar = p086x.e.f12236a;
                        V.q qVarN2 = G2.a.n(qVarT, dVar);
                        long jC = C0518u.c(0.18f, jAsColor);
                        I0.E e4 = AbstractC0514p.f7286a;
                        V.q qVarB = androidx.compose.foundation.a.b(qVarN2, jC, e4);
                        p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
                        i4 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N15 = c0127p.n();
                        V.q qVarD15 = V.a.d(c0127p, qVarB);
                        c0127p.Z();
                        float f23 = f21;
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i3);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(c0809h10, c0127p, hE);
                        C0103d.V(c0809h11, c0127p, interfaceC0124n0N15);
                        if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i4))) {
                            p046m0.a.h(i4, c0127p, i4, c0809h12);
                        }
                        C0103d.V(c0809h13, c0127p, qVarD15);
                        float f24 = f20;
                        AbstractC0790n.a(androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.t(nVar3, f24), dVar), jAsColor, e4), c0127p, 0);
                        c0127p.q(true);
                        AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar3, f23));
                        V.q qVarG2 = p072t.g0.f10851b.g(1.0f, true);
                        V.g gVar3 = gVar2;
                        C0798w c0798wA5 = AbstractC0796u.a(AbstractC0785i.f10861c, gVar3, c0127p, 0);
                        i5 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N16 = c0127p.n();
                        V.q qVarD16 = V.a.d(c0127p, qVarG2);
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i3);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(c0809h10, c0127p, c0798wA5);
                        C0103d.V(c0809h11, c0127p, interfaceC0124n0N16);
                        if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i5))) {
                            p046m0.a.h(i5, c0127p, i5, c0809h12);
                        }
                        C0103d.V(c0809h13, c0127p, qVarD16);
                        W1.b bVar3 = bVar;
                        W1.a aVar9 = aVar;
                        D2.a aVar10 = aVar2;
                        C0127p c0127p4 = c0127p;
                        G.M.b(userPlaylist.getName(), null, aVar9.f5173b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, D0.J.b(bVar3.f5203j, 0L, 0L, I0.y.f1773i, null, null, 0L, 0L, null, null, 16777211), c0127p4, 0, 3120, 55290);
                        int size = userPlaylist.getTrackIds().size();
                        if (userPlaylist.getTrackIds().size() == 1) {
                            str2 = "track";
                        } else {
                            str2 = "tracks";
                        }
                        G.M.b(size + " " + str2, null, aVar9.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar3.f5204k, 0L, p3.l.M(11), null, null, null, 0L, 0L, null, null, 16777213), c0127p4, 0, 0, 65530);
                        c0127p4.q(true);
                        float f25 = f17;
                        AbstractC0078n.a(p3.l.D(), null, androidx.compose.foundation.layout.a.t(nVar3, f25), aVar9.f5175d, c0127p4, 432);
                        c0127p4.q(true);
                        bVar = bVar3;
                        f20 = f24;
                        f17 = f25;
                        c0127p = c0127p4;
                        nVar2 = nVar3;
                        aVar = aVar9;
                        f19 = f22;
                        track2 = track3;
                        gVar2 = gVar3;
                        hVar2 = hVar3;
                        aVar7 = aVar10;
                        f21 = f23;
                        w17 = w18;
                        s4 = s5;
                        z8 = false;
                        it2 = it3;
                    }
                    p046m0.a.h(i21, c0127p, i21, c0809h12);
                    C0809h c0809h14 = C0811j.f11349d;
                    C0103d.V(c0809h14, c0127p, qVarD14);
                    V.q qVarT2 = androidx.compose.foundation.layout.a.t(nVar3, 22);
                    p086x.d dVar2 = p086x.e.f12236a;
                    V.q qVarN3 = G2.a.n(qVarT2, dVar2);
                    long jC2 = C0518u.c(0.18f, jAsColor);
                    I0.E e5 = AbstractC0514p.f7286a;
                    V.q qVarB2 = androidx.compose.foundation.a.b(qVarN3, jC2, e5);
                    p069s0.H hE2 = AbstractC0790n.e(V.b.f3665h, false);
                    i4 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N17 = c0127p.n();
                    V.q qVarD17 = V.a.d(c0127p, qVarB2);
                    c0127p.Z();
                    float f26 = f21;
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i3);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h10, c0127p, hE2);
                    C0103d.V(c0809h11, c0127p, interfaceC0124n0N17);
                    if (c0127p.f2058O) {
                        p046m0.a.h(i4, c0127p, i4, c0809h12);
                    } else {
                        p046m0.a.h(i4, c0127p, i4, c0809h12);
                    }
                    C0103d.V(c0809h14, c0127p, qVarD17);
                    float f27 = f20;
                    AbstractC0790n.a(androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.t(nVar3, f27), dVar2), jAsColor, e5), c0127p, 0);
                    c0127p.q(true);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar3, f26));
                    V.q qVarG3 = p072t.g0.f10851b.g(1.0f, true);
                    V.g gVar4 = gVar2;
                    C0798w c0798wA6 = AbstractC0796u.a(AbstractC0785i.f10861c, gVar4, c0127p, 0);
                    i5 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N18 = c0127p.n();
                    V.q qVarD18 = V.a.d(c0127p, qVarG3);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i3);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h10, c0127p, c0798wA6);
                    C0103d.V(c0809h11, c0127p, interfaceC0124n0N18);
                    if (c0127p.f2058O) {
                        p046m0.a.h(i5, c0127p, i5, c0809h12);
                    } else {
                        p046m0.a.h(i5, c0127p, i5, c0809h12);
                    }
                    C0103d.V(c0809h14, c0127p, qVarD18);
                    W1.b bVar4 = bVar;
                    W1.a aVar11 = aVar;
                    D2.a aVar12 = aVar2;
                    C0127p c0127p5 = c0127p;
                    G.M.b(userPlaylist.getName(), null, aVar11.f5173b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, D0.J.b(bVar4.f5203j, 0L, 0L, I0.y.f1773i, null, null, 0L, 0L, null, null, 16777211), c0127p5, 0, 3120, 55290);
                    int size2 = userPlaylist.getTrackIds().size();
                    if (userPlaylist.getTrackIds().size() == 1) {
                        str2 = "track";
                    } else {
                        str2 = "tracks";
                    }
                    G.M.b(size2 + " " + str2, null, aVar11.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar4.f5204k, 0L, p3.l.M(11), null, null, null, 0L, 0L, null, null, 16777213), c0127p5, 0, 0, 65530);
                    c0127p5.q(true);
                    float f28 = f17;
                    AbstractC0078n.a(p3.l.D(), null, androidx.compose.foundation.layout.a.t(nVar3, f28), aVar11.f5175d, c0127p5, 432);
                    c0127p5.q(true);
                    bVar = bVar4;
                    f20 = f27;
                    f17 = f28;
                    c0127p = c0127p5;
                    nVar2 = nVar3;
                    aVar = aVar11;
                    f19 = f22;
                    track2 = track3;
                    gVar2 = gVar4;
                    hVar2 = hVar3;
                    aVar7 = aVar12;
                    f21 = f26;
                    w17 = w18;
                    s4 = s5;
                    z8 = false;
                    it2 = it3;
                }
                c0127p2 = c0127p;
                S2 s6 = s4;
                J.W w19 = w17;
                V.n nVar4 = nVar2;
                D2.a aVar13 = aVar7;
                c0127p2.t();
                C0.e(6, 0, c0127p2, androidx.compose.foundation.layout.a.o(nVar4, f21, 6));
                C0621f c0621fD9 = p3.l.D();
                c0127p2.V(794085103);
                boolean zG4 = c0127p2.g(aVar13) | c0127p2.i(s6);
                Object objL11 = c0127p2.L();
                if (zG4 || objL11 == w19) {
                    objL11 = new Y0(aVar13, s6);
                    c0127p2.f0(objL11);
                }
                c0127p2.t();
                android.support.v4.media.session.b.f(c0621fD9, "New playlist…", null, false, null, (D2.a) objL11, c0127p2, 48, 28);
                AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar4, f7));
                c0127p2.s();
                c0127p2.t();
            }
            c0127p2.s();
        }
        return p064q2.y.f10150a;
    }
}
