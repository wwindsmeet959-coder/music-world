package V1;

import G.AbstractC0069e;
import G.AbstractC0078n;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import J.InterfaceC0102c0;
import J.InterfaceC0124n0;
import androidx.media3.exoplayer.RendererCapabilities;
import com.ar.music.app.data.Album;
import com.ar.music.app.data.Artist;
import com.ar.music.app.data.DownloadRecord;
import com.ar.music.app.data.LibrarySnapshot;
import com.ar.music.app.data.ModelsKt;
import com.ar.music.app.data.Track;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p013d1.AbstractC0551d;
import p031i0.C0620e;
import p031i0.C0621f;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p072t.AbstractC0796u;
import p072t.C0798w;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;
import p090y.AbstractC0931k;

/* JADX INFO: loaded from: classes.dex */
public abstract class B1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f3741a = p067r2.m.u(new p064q2.o(C1.f3757d, "Liked Songs", p3.l.E()), new p064q2.o(C1.f3758e, "Playlists", G2.a.z()), new p064q2.o(C1.f3759f, "Albums", E1.b.H()), new p064q2.o(C1.f3760g, "Artists", p3.d.D()), new p064q2.o(C1.f3761h, "Downloads", G2.a.y()));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f3742b = p067r2.m.u(new p064q2.i("recent", "Recently liked"), new p064q2.i("title", "Title"), new p064q2.i("artist", "Artist"), new p064q2.i("duration", "Duration"));

    public static final void a(int i4, C0127p c0127p, S2 s3, j4 j4Var, List list) {
        int i5;
        c0127p.X(1029400698);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(list) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= (i4 & 64) == 0 ? c0127p.g(j4Var) : c0127p.i(j4Var) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= (i4 & 512) == 0 ? c0127p.g(s3) : c0127p.i(s3) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            float f4 = 12;
            p072t.I.a(null, AbstractC0785i.h(f4), AbstractC0785i.h(f4), 0, 0, null, R.f.b(971621663, new C0303t1(list, j4Var, s3, C0.w(c0127p) ? 164 : 196, 0), c0127p), c0127p, 1573296, 57);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0298s1(list, j4Var, s3, i4, 1);
        }
    }

    public static final void b(int i4, C0127p c0127p, S2 s3, j4 j4Var, List list) {
        int i5;
        c0127p.X(-876919722);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0127p.g(j4Var) : c0127p.i(j4Var) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= (i4 & 64) == 0 ? c0127p.g(s3) : c0127p.i(s3) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.i(list) ? 256 : 128;
        }
        int i6 = i5;
        if ((i6 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            Map map = j4Var.f4700e;
            c0127p.V(1377572381);
            boolean zG = c0127p.g(map);
            Object objL = c0127p.L();
            J.W w3 = C0119l.f2024a;
            if (zG || objL == w3) {
                objL = ModelsKt.albumsFromTracks(j4Var.f4700e.values());
                c0127p.f0(objL);
            }
            List list2 = (List) objL;
            c0127p.q(false);
            String str = list.size() + " saved " + (list.size() == 1 ? "album" : "albums");
            c0127p.V(1377580091);
            int i7 = i6 & 112;
            boolean z3 = i7 == 32 || ((i6 & 64) != 0 && c0127p.i(s3));
            Object objL2 = c0127p.L();
            if (z3 || objL2 == w3) {
                objL2 = new C0219c1(s3, 7);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            C0.r(str, "Albums you keep", null, "Browse new releases", (D2.a) objL2, c0127p, 3120, 4);
            if (list.isEmpty()) {
                c0127p.V(-244617721);
                c0127p.V(1377589211);
                boolean z4 = i7 == 32 || ((i6 & 64) != 0 && c0127p.i(s3));
                Object objL3 = c0127p.L();
                if (z4 || objL3 == w3) {
                    objL3 = new C0219c1(s3, 8);
                    c0127p.f0(objL3);
                }
                c0127p.q(false);
                C0.f("No saved albums yet", "Open any album and tap Save to keep it in your library for a quick return.", null, "Find an album", (D2.a) objL3, E1.b.H(), c0127p, 3126, 4);
                if (!list2.isEmpty()) {
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(V.n.f3688a, 24));
                    C0.r("From your recent listening", "Albums in your catalogue", null, null, null, c0127p, 54, 28);
                    int i8 = i6 << 3;
                    a((i8 & 896) | (i8 & 112) | 576, c0127p, s3, j4Var, p067r2.l.U(list2, 8));
                }
                c0127p.q(false);
            } else {
                c0127p.V(-244089574);
                int i9 = i6 << 3;
                a(((i6 >> 6) & 14) | 64 | (i9 & 112) | 512 | (i9 & 896), c0127p, s3, j4Var, list);
                c0127p.q(false);
            }
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0298s1(j4Var, s3, list, i4, 3);
        }
    }

    public static final void c(int i4, C0127p c0127p, S2 s3, j4 j4Var, List list) {
        int i5;
        c0127p.X(1860486730);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0127p.g(j4Var) : c0127p.i(j4Var) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= (i4 & 64) == 0 ? c0127p.g(s3) : c0127p.i(s3) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.i(list) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            Map map = j4Var.f4700e;
            c0127p.V(-2147288610);
            boolean zG = c0127p.g(map);
            Object objL = c0127p.L();
            if (zG || objL == C0119l.f2024a) {
                objL = ModelsKt.artistsFromTracks(j4Var.f4700e.values());
                c0127p.f0(objL);
            }
            List list2 = (List) objL;
            c0127p.q(false);
            C0.r(list.size() + " following", "Artists you follow", null, null, null, c0127p, 48, 28);
            boolean zIsEmpty = list.isEmpty();
            V.n nVar = V.n.f3688a;
            if (zIsEmpty) {
                c0127p.V(-2141250135);
                C0.l(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 26, null, 0.0f, 0.0f, E0.f3802a, c0127p, 196662, 28);
                c0127p.q(false);
            } else {
                c0127p.V(-2140409260);
                float f4 = 10;
                p072t.I.a(null, AbstractC0785i.h(f4), AbstractC0785i.h(f4), 0, 0, null, R.f.b(1264619041, new K0(list, j4Var, s3, 2), c0127p), c0127p, 1573296, 57);
                c0127p.q(false);
            }
            if (!list2.isEmpty()) {
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 24));
                C0.r("More to discover", "Artists in the catalog", null, null, null, c0127p, 54, 28);
                float f5 = 10;
                p072t.I.a(null, AbstractC0785i.h(f5), AbstractC0785i.h(f5), 0, 0, null, R.f.b(-1660459085, new K0(list2, j4Var, s3, 3), c0127p), c0127p, 1573296, 57);
            }
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0298s1(j4Var, s3, list, i4, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0257  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    public static final void d(j4 j4Var, S2 s3, C0127p c0127p, int i4) {
        int i5;
        C0133s0 c0133s0U;
        C0127p c0127p2 = c0127p;
        int i6 = i4;
        c0127p2.X(-1630562787);
        int i7 = (i6 & 6) == 0 ? ((i6 & 8) == 0 ? c0127p2.g(j4Var) : c0127p2.i(j4Var) ? 4 : 2) | i6 : i6;
        int i8 = 32;
        if ((i6 & 48) == 0) {
            i7 |= (i6 & 64) == 0 ? c0127p2.g(s3) : c0127p2.i(s3) ? 32 : 16;
        }
        int i9 = i7;
        if ((i9 & 19) != 18 || !c0127p.C()) {
            W1.a aVar = (W1.a) c0127p2.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p2.l(W1.c.f5209d);
            List<DownloadRecord> list = j4Var.f4702g;
            Iterator it = list.iterator();
            long sizeBytes = 0;
            while (it.hasNext()) {
                sizeBytes += ((DownloadRecord) it.next()).getSizeBytes();
            }
            V.n nVar = V.n.f3688a;
            float f4 = 20;
            C0.l(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 28, new p072t.Z(f4, f4, f4, f4), 0.0f, 0.0f, R.f.b(1346965678, new C0308u1(aVar, list, sizeBytes, bVar), c0127p2), c0127p, 197046, 24);
            AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, 14));
            boolean zIsEmpty = list.isEmpty();
            J.W w3 = C0119l.f2024a;
            boolean z3 = true;
            if (zIsEmpty) {
                c0127p2.V(-1733136132);
                c0127p2.V(-887184292);
                if ((i9 & 112) != 32 && ((i9 & 64) == 0 || !c0127p2.i(s3))) {
                    z3 = false;
                }
                Object objL = c0127p.L();
                if (z3 || objL == w3) {
                    objL = new C0219c1(s3, 5);
                    c0127p2.f0(objL);
                }
                c0127p2.q(false);
                C0.f("No downloads yet", "Open the menu on any song and choose Download high quality to keep it offline.", null, "Find music to download", (D2.a) objL, G2.a.y(), c0127p, 3126, 4);
                c0127p2.q(false);
            } else {
                boolean z4 = false;
                c0127p2.V(-1732748601);
                C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.h(10), V.b.f3673p, c0127p2, 6);
                int i10 = c0127p2.f2059P;
                InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                V.q qVarD = V.a.d(c0127p2, nVar);
                InterfaceC0812k.f11355c.getClass();
                C0810i c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p2.f2058O) {
                    c0127p2.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p2, c0798wA);
                C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N);
                C0809h c0809h = C0811j.f11352g;
                if (c0127p2.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i10))) {
                    p046m0.a.h(i10, c0127p2, i10, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p2, qVarD);
                c0127p2.V(163989678);
                for (DownloadRecord downloadRecord : list) {
                    Track track = (Track) j4Var.f4700e.get(downloadRecord.getTrackId());
                    V.q qVarH = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                    c0127p2.V(-1446293305);
                    boolean zI = c0127p2.i(track) | (((i9 & 112) == i8 || ((i9 & 64) != 0 && c0127p2.i(s3))) ? z3 : z4) | c0127p2.g(downloadRecord);
                    Object objL2 = c0127p.L();
                    if (zI || objL2 == w3) {
                        objL2 = new P0(track, s3, downloadRecord);
                        c0127p2.f0(objL2);
                    }
                    c0127p2.q(z4);
                    float f5 = 12;
                    C0127p c0127p3 = c0127p2;
                    C0.l(androidx.compose.foundation.a.f(qVarH, false, null, null, (D2.a) objL2, 7), 22, new p072t.Z(f5, f5, f5, f5), 5, 0.0f, R.f.b(1598569534, new O0(track, aVar, s3, downloadRecord, bVar), c0127p3), c0127p, 200112, 16);
                    z3 = z3;
                    w3 = w3;
                    nVar = nVar;
                    i8 = i8;
                    z4 = false;
                    c0127p2 = c0127p3;
                    i6 = i6;
                }
                C0127p c0127p4 = c0127p2;
                i5 = i6;
                c0127p4.q(z4);
                c0127p4.q(z3);
                c0127p4.q(z4);
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new C0237g(j4Var, s3, i5, 6);
            }
        }
        c0127p.Q();
        i5 = i6;
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0237g(j4Var, s3, i5, 6);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v37, resolved type: boolean */
    /* JADX WARN: Code duplicated, block: B:100:0x0309  */
    /* JADX WARN: Code duplicated, block: B:101:0x030e  */
    /* JADX WARN: Code duplicated, block: B:110:0x032d  */
    /* JADX WARN: Code duplicated, block: B:114:0x033b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0388  */
    /* JADX WARN: Code duplicated, block: B:118:0x038c  */
    /* JADX WARN: Code duplicated, block: B:123:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:126:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:128:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:130:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:131:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:134:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:136:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:139:0x0409  */
    /* JADX WARN: Code duplicated, block: B:141:0x040d  */
    /* JADX WARN: Code duplicated, block: B:143:0x0413  */
    /* JADX WARN: Code duplicated, block: B:144:0x0416  */
    /* JADX WARN: Code duplicated, block: B:149:0x046c  */
    /* JADX WARN: Code duplicated, block: B:152:0x0496  */
    /* JADX WARN: Code duplicated, block: B:154:0x049c  */
    /* JADX WARN: Code duplicated, block: B:157:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:158:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:162:0x0519 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:163:0x051b  */
    /* JADX WARN: Code duplicated, block: B:165:0x051e  */
    /* JADX WARN: Code duplicated, block: B:167:0x0521  */
    /* JADX WARN: Code duplicated, block: B:169:0x0524  */
    /* JADX WARN: Code duplicated, block: B:170:0x0538  */
    /* JADX WARN: Code duplicated, block: B:172:0x0547  */
    /* JADX WARN: Code duplicated, block: B:173:0x055d  */
    /* JADX WARN: Code duplicated, block: B:174:0x0573  */
    /* JADX WARN: Code duplicated, block: B:175:0x0587  */
    /* JADX WARN: Code duplicated, block: B:184:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:187:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:189:0x05be  */
    /* JADX WARN: Code duplicated, block: B:195:0x04f7 A[EDGE_INSN: B:195:0x04f7->B:160:0x04f7 BREAK  A[LOOP:0: B:84:0x02bd->B:159:0x04b5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0281  */
    /* JADX WARN: Code duplicated, block: B:75:0x0287  */
    /* JADX WARN: Code duplicated, block: B:80:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:86:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:88:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:89:0x02df  */
    /* JADX WARN: Code duplicated, block: B:92:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:93:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:95:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:97:0x02fa  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void e(j4 j4Var, S2 s3, p072t.Z z3, C0127p c0127p, int i4) {
        D2.a aVar;
        D2.a aVar2;
        List list;
        W1.b bVar;
        List list2;
        V.n nVar;
        Map map;
        W1.a aVar3;
        int i5;
        int i6;
        Iterator it;
        boolean zHasNext;
        C1 c4;
        boolean z4;
        Object obj;
        List list3;
        List list4;
        int iOrdinal;
        boolean z5;
        Object objL;
        Object obj2;
        Object obj3;
        int i7;
        long j4;
        float f4;
        long jC;
        long j5;
        boolean z6;
        boolean zG;
        Object obj4;
        int i8;
        D2.a aVar4;
        C0809h c0809h;
        long jD;
        I0.y yVar;
        long jD2;
        W1.a aVar5;
        Integer num;
        String string;
        W1.a aVar6;
        long jC2;
        long jD3;
        float f5;
        E2.l.e("state", j4Var);
        E2.l.e("vm", s3);
        c0127p.X(-629993963);
        int i9 = (i4 & 6) == 0 ? ((i4 & 8) == 0 ? c0127p.g(j4Var) : c0127p.i(j4Var) ? 4 : 2) | i4 : i4;
        if ((i4 & 48) == 0) {
            i9 |= (i4 & 64) == 0 ? c0127p.g(s3) : c0127p.i(s3) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i9 |= c0127p.g(z3) ? 256 : 128;
        }
        int i10 = i9;
        if ((i10 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar7 = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar2 = (W1.b) c0127p.l(W1.c.f5209d);
            LibrarySnapshot librarySnapshot = j4Var.f4699d;
            List<String> likedTrackIds = librarySnapshot.getLikedTrackIds();
            Object savedAlbumIds = librarySnapshot.getSavedAlbumIds();
            c0127p.V(93001218);
            boolean zG2 = c0127p.g(savedAlbumIds);
            Map map2 = j4Var.f4700e;
            boolean zG3 = zG2 | c0127p.g(map2);
            Object objL2 = c0127p.L();
            Object obj5 = C0119l.f2024a;
            Object obj6 = objL2;
            if (zG3 || objL2 == obj5) {
                List<Album> listAlbumsFromTracks = ModelsKt.albumsFromTracks(map2.values());
                ArrayList arrayList = new ArrayList();
                for (Object obj7 : listAlbumsFromTracks) {
                    if (librarySnapshot.getSavedAlbumIds().contains(((Album) obj7).getId())) {
                        arrayList.add(obj7);
                    }
                }
                c0127p.f0(arrayList);
                obj6 = arrayList;
            }
            List list5 = (List) obj6;
            c0127p.q(false);
            Object followedArtistIds = librarySnapshot.getFollowedArtistIds();
            c0127p.V(93007467);
            boolean zG4 = c0127p.g(followedArtistIds) | c0127p.g(map2);
            Object objL3 = c0127p.L();
            Object obj8 = objL3;
            if (zG4 || objL3 == obj5) {
                List<Artist> listArtistsFromTracks = ModelsKt.artistsFromTracks(map2.values());
                ArrayList arrayList2 = new ArrayList();
                for (Object obj9 : listArtistsFromTracks) {
                    if (librarySnapshot.getFollowedArtistIds().contains(((Artist) obj9).getId())) {
                        arrayList2.add(obj9);
                    }
                }
                c0127p.f0(arrayList2);
                obj8 = arrayList2;
            }
            List list6 = (List) obj8;
            c0127p.q(false);
            Map mapO = p067r2.x.o(new p064q2.i(C1.f3757d, Integer.valueOf(likedTrackIds.size())), new p064q2.i(C1.f3758e, Integer.valueOf(j4Var.f4701f.size())), new p064q2.i(C1.f3759f, Integer.valueOf(list5.size())), new p064q2.i(C1.f3760g, Integer.valueOf(list6.size())), new p064q2.i(C1.f3761h, Integer.valueOf(j4Var.f4702g.size())));
            V.n nVar2 = V.n.f3688a;
            V.q qVarO = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.layout.a.m(AbstractC0551d.r(androidx.compose.foundation.layout.a.f5764c, AbstractC0551d.o(c0127p)), z3), C0.w(c0127p) ? 16 : 32, 22);
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
            int i11 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            V.q qVarD = V.a.d(c0127p, qVarO);
            InterfaceC0812k.f11355c.getClass();
            D2.a aVar8 = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(aVar8);
            } else {
                c0127p.i0();
            }
            C0809h c0809h2 = C0811j.f11351f;
            C0103d.V(c0809h2, c0127p, c0798wA);
            C0809h c0809h3 = C0811j.f11350e;
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N);
            C0809h c0809h4 = C0811j.f11352g;
            if (c0127p.f2058O) {
                aVar = aVar8;
            } else {
                aVar = aVar8;
                if (!E2.l.a(c0127p.L(), Integer.valueOf(i11))) {
                }
                C0809h c0809h5 = C0811j.f11349d;
                C0103d.V(c0809h5, c0127p, qVarD);
                aVar2 = aVar;
                list = list5;
                bVar = bVar2;
                list2 = list6;
                nVar = nVar2;
                map = mapO;
                aVar3 = aVar7;
                C0.q("Everything you keep", "Your ", "library.", androidx.compose.foundation.layout.a.h(nVar2, 1.0f), R.f.b(-2076962206, new C0318w1(s3, 0), c0127p), c0127p, 28086, 0);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 18));
                i5 = 1;
                V.q qVarP = androidx.compose.foundation.layout.a.p(AbstractC0551d.l(nVar, AbstractC0551d.o(c0127p)), 0.0f, 2, 1);
                p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.h(8), V.b.f3670m, c0127p, 6);
                i6 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                V.q qVarD2 = V.a.d(c0127p, qVarP);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(aVar2);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h2, c0127p, e0VarB);
                C0103d.V(c0809h3, c0127p, interfaceC0124n0N2);
                if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i6))) {
                    p046m0.a.h(i6, c0127p, i6, c0809h4);
                }
                C0103d.V(c0809h5, c0127p, qVarD2);
                c0127p.V(-583150830);
                it = f3741a.iterator();
                while (true) {
                    zHasNext = it.hasNext();
                    c4 = j4Var.f4708m;
                    if (zHasNext) {
                        break;
                    }
                    p064q2.o oVar = (p064q2.o) it.next();
                    obj3 = (C1) oVar.f10138d;
                    String str = (String) oVar.f10139e;
                    C0621f c0621f = (C0621f) oVar.f10140f;
                    if (c4 == obj3) {
                        i7 = i5;
                    } else {
                        i7 = 0;
                    }
                    p086x.d dVar = p086x.e.f12236a;
                    V.q qVarN = G2.a.n(nVar, dVar);
                    if (i7 != 0) {
                        jC = aVar3.f5173b;
                    } else {
                        if (aVar3.f5172a) {
                            j4 = C0518u.f7295d;
                            f4 = 0.06f;
                        } else {
                            j4 = C0518u.f7295d;
                            f4 = 0.58f;
                        }
                        jC = C0518u.c(f4, j4);
                    }
                    V.q qVarB = androidx.compose.foundation.a.b(qVarN, jC, AbstractC0514p.f7286a);
                    float f6 = i5;
                    if (i7 != 0) {
                        j5 = C0518u.f7298g;
                    } else {
                        j5 = aVar3.f5177f;
                    }
                    V.q qVarD3 = p013d1.S.d(qVarB, f6, j5, dVar);
                    c0127p.V(315086665);
                    if ((i10 & 112) != 32 || ((i10 & 64) != 0 && c0127p.i(s3))) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    zG = z6 | c0127p.g(obj3);
                    Object objL4 = c0127p.L();
                    obj4 = objL4;
                    if (zG || objL4 == obj5) {
                        Object y3 = new Y0(s3, obj3, 2);
                        c0127p.f0(y3);
                        obj4 = y3;
                    }
                    c0127p.q(false);
                    V.q qVarO2 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(qVarD3, false, null, null, (D2.a) obj4, 7), 14, 9);
                    p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.h(7), V.b.f3671n, c0127p, 54);
                    i8 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                    V.q qVarD4 = V.a.d(c0127p, qVarO2);
                    InterfaceC0812k.f11355c.getClass();
                    aVar4 = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(aVar4);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, e0VarB2);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N3);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i8))) {
                        p046m0.a.h(i8, c0127p, i8, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD4);
                    if (i7 != 0) {
                        jD = aVar3.f5174c;
                    } else if (aVar3.f5172a) {
                        jD = AbstractC0514p.d(4279505942L);
                    } else {
                        jD = C0518u.f7295d;
                    }
                    AbstractC0078n.a(c0621f, null, androidx.compose.foundation.layout.a.t(nVar, 15), jD, c0127p, 432);
                    D0.J j6 = bVar.f5205l;
                    long jL = p3.l.L(12.5d);
                    if (i7 != 0) {
                        yVar = I0.y.f1774j;
                    } else {
                        yVar = I0.y.f1773i;
                    }
                    D0.J jB = D0.J.b(j6, 0L, jL, yVar, null, null, 0L, 0L, null, null, 16777209);
                    if (i7 != 0) {
                        jD2 = aVar3.f5174c;
                    } else if (aVar3.f5172a) {
                        jD2 = AbstractC0514p.d(4279505942L);
                    } else {
                        jD2 = C0518u.f7295d;
                    }
                    aVar5 = aVar3;
                    Map map3 = map;
                    W1.b bVar3 = bVar;
                    V.n nVar3 = nVar;
                    List list7 = list;
                    List list8 = list2;
                    Object obj10 = obj5;
                    G.M.b(str, null, jD2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB, c0127p, 0, 0, 65530);
                    num = (Integer) map3.get(obj3);
                    if (num != null || (string = num.toString()) == null) {
                        string = "";
                    }
                    D0.J jB2 = D0.J.b(bVar3.f5198e, 0L, p3.l.L(9.5d), null, null, null, p3.l.L(0.2d), 0L, null, null, 16777085);
                    if (i7 != 0) {
                        aVar6 = aVar5;
                        if (aVar6.f5172a) {
                            jD3 = AbstractC0514p.d(4279505942L);
                            f5 = 0.6f;
                        } else {
                            jD3 = C0518u.f7295d;
                            f5 = 0.65f;
                        }
                        jC2 = C0518u.c(f5, jD3);
                    } else {
                        aVar6 = aVar5;
                        jC2 = aVar6.f5175d;
                    }
                    G.M.b(string, null, jC2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB2, c0127p, 0, 0, 65530);
                    c0127p.q(true);
                    i5 = 1;
                    aVar3 = aVar6;
                    bVar = bVar3;
                    map = map3;
                    list = list7;
                    list2 = list8;
                    nVar = nVar3;
                    obj5 = obj10;
                }
                z4 = i5;
                V.n nVar4 = nVar;
                obj = obj5;
                list3 = list;
                list4 = list2;
                c0127p.q(false);
                c0127p.q(z4);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar4, 20));
                iOrdinal = c4.ordinal();
                if (iOrdinal != 0) {
                    c0127p.V(-169397883);
                    g(j4Var, s3, c0127p, (i10 & 14) | 72 | (i10 & 112));
                    c0127p.q(false);
                } else if (iOrdinal != z4) {
                    c0127p.V(-169396087);
                    i(j4Var, s3, c0127p, (i10 & 14) | 72 | (i10 & 112));
                    c0127p.q(false);
                } else if (iOrdinal != 2) {
                    c0127p.V(-169394258);
                    b((i10 & 14) | 72 | (i10 & 112), c0127p, s3, j4Var, list3);
                    c0127p.q(false);
                } else if (iOrdinal != 3) {
                    c0127p.V(-169392239);
                    c((i10 & 14) | 72 | (i10 & 112), c0127p, s3, j4Var, list4);
                    c0127p.q(false);
                } else {
                    if (iOrdinal == 4) {
                        c0127p.V(-169399423);
                        c0127p.q(false);
                        throw new B1.c();
                    }
                    c0127p.V(-169390071);
                    d(j4Var, s3, c0127p, (i10 & 14) | 72 | (i10 & 112));
                    c0127p.q(false);
                }
                c0127p.V(-169387797);
                if ((i10 & 112) != 32 || ((i10 & 64) != 0 && c0127p.i(s3))) {
                    z5 = z4 ? 1 : 0;
                } else {
                    z5 = false;
                }
                objL = c0127p.L();
                if (z5) {
                    Object c0219c1 = new C0219c1(s3, 6);
                    c0127p.f0(c0219c1);
                    obj2 = c0219c1;
                } else {
                    obj2 = objL;
                    if (objL == obj) {
                        Object c0219c2 = new C0219c1(s3, 6);
                        c0127p.f0(c0219c2);
                        obj2 = c0219c2;
                    }
                }
                c0127p.q(false);
                C0.d((D2.a) obj2, null, c0127p, 0);
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar4, 32));
                c0127p.q(z4);
            }
            p046m0.a.h(i11, c0127p, i11, c0809h4);
            C0809h c0809h6 = C0811j.f11349d;
            C0103d.V(c0809h6, c0127p, qVarD);
            aVar2 = aVar;
            list = list5;
            bVar = bVar2;
            list2 = list6;
            nVar = nVar2;
            map = mapO;
            aVar3 = aVar7;
            C0.q("Everything you keep", "Your ", "library.", androidx.compose.foundation.layout.a.h(nVar2, 1.0f), R.f.b(-2076962206, new C0318w1(s3, 0), c0127p), c0127p, 28086, 0);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 18));
            i5 = 1;
            V.q qVarP2 = androidx.compose.foundation.layout.a.p(AbstractC0551d.l(nVar, AbstractC0551d.o(c0127p)), 0.0f, 2, 1);
            p072t.e0 e0VarB3 = p072t.d0.b(AbstractC0785i.h(8), V.b.f3670m, c0127p, 6);
            i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
            V.q qVarD5 = V.a.d(c0127p, qVarP2);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(aVar2);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h2, c0127p, e0VarB3);
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N4);
            if (c0127p.f2058O) {
                p046m0.a.h(i6, c0127p, i6, c0809h4);
            } else {
                p046m0.a.h(i6, c0127p, i6, c0809h4);
            }
            C0103d.V(c0809h6, c0127p, qVarD5);
            c0127p.V(-583150830);
            it = f3741a.iterator();
            while (true) {
                zHasNext = it.hasNext();
                c4 = j4Var.f4708m;
                if (zHasNext) {
                    break;
                    break;
                }
                p064q2.o oVar2 = (p064q2.o) it.next();
                obj3 = (C1) oVar2.f10138d;
                String str2 = (String) oVar2.f10139e;
                C0621f c0621f2 = (C0621f) oVar2.f10140f;
                if (c4 == obj3) {
                    i7 = i5;
                } else {
                    i7 = 0;
                }
                p086x.d dVar2 = p086x.e.f12236a;
                V.q qVarN2 = G2.a.n(nVar, dVar2);
                if (i7 != 0) {
                    jC = aVar3.f5173b;
                } else {
                    if (aVar3.f5172a) {
                        j4 = C0518u.f7295d;
                        f4 = 0.06f;
                    } else {
                        j4 = C0518u.f7295d;
                        f4 = 0.58f;
                    }
                    jC = C0518u.c(f4, j4);
                }
                V.q qVarB2 = androidx.compose.foundation.a.b(qVarN2, jC, AbstractC0514p.f7286a);
                float f7 = i5;
                if (i7 != 0) {
                    j5 = C0518u.f7298g;
                } else {
                    j5 = aVar3.f5177f;
                }
                V.q qVarD6 = p013d1.S.d(qVarB2, f7, j5, dVar2);
                c0127p.V(315086665);
                if ((i10 & 112) != 32) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                zG = z6 | c0127p.g(obj3);
                Object objL5 = c0127p.L();
                obj4 = objL5;
                if (zG) {
                    Object y4 = new Y0(s3, obj3, 2);
                    c0127p.f0(y4);
                    obj4 = y4;
                } else {
                    Object y5 = new Y0(s3, obj3, 2);
                    c0127p.f0(y5);
                    obj4 = y5;
                }
                c0127p.q(false);
                V.q qVarO3 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(qVarD6, false, null, null, (D2.a) obj4, 7), 14, 9);
                p072t.e0 e0VarB4 = p072t.d0.b(AbstractC0785i.h(7), V.b.f3671n, c0127p, 54);
                i8 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
                V.q qVarD7 = V.a.d(c0127p, qVarO3);
                InterfaceC0812k.f11355c.getClass();
                aVar4 = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(aVar4);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, e0VarB4);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N5);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i8, c0127p, i8, c0809h);
                } else {
                    p046m0.a.h(i8, c0127p, i8, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD7);
                if (i7 != 0) {
                    jD = aVar3.f5174c;
                } else if (aVar3.f5172a) {
                    jD = AbstractC0514p.d(4279505942L);
                } else {
                    jD = C0518u.f7295d;
                }
                AbstractC0078n.a(c0621f2, null, androidx.compose.foundation.layout.a.t(nVar, 15), jD, c0127p, 432);
                D0.J j7 = bVar.f5205l;
                long jL2 = p3.l.L(12.5d);
                if (i7 != 0) {
                    yVar = I0.y.f1774j;
                } else {
                    yVar = I0.y.f1773i;
                }
                D0.J jB3 = D0.J.b(j7, 0L, jL2, yVar, null, null, 0L, 0L, null, null, 16777209);
                if (i7 != 0) {
                    jD2 = aVar3.f5174c;
                } else if (aVar3.f5172a) {
                    jD2 = AbstractC0514p.d(4279505942L);
                } else {
                    jD2 = C0518u.f7295d;
                }
                aVar5 = aVar3;
                Map map4 = map;
                W1.b bVar4 = bVar;
                V.n nVar5 = nVar;
                List list9 = list;
                List list10 = list2;
                Object obj11 = obj5;
                G.M.b(str2, null, jD2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB3, c0127p, 0, 0, 65530);
                num = (Integer) map4.get(obj3);
                if (num != null) {
                    string = "";
                } else {
                    string = "";
                }
                D0.J jB4 = D0.J.b(bVar4.f5198e, 0L, p3.l.L(9.5d), null, null, null, p3.l.L(0.2d), 0L, null, null, 16777085);
                if (i7 != 0) {
                    aVar6 = aVar5;
                    if (aVar6.f5172a) {
                        jD3 = AbstractC0514p.d(4279505942L);
                        f5 = 0.6f;
                    } else {
                        jD3 = C0518u.f7295d;
                        f5 = 0.65f;
                    }
                    jC2 = C0518u.c(f5, jD3);
                } else {
                    aVar6 = aVar5;
                    jC2 = aVar6.f5175d;
                }
                G.M.b(string, null, jC2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB4, c0127p, 0, 0, 65530);
                c0127p.q(true);
                i5 = 1;
                aVar3 = aVar6;
                bVar = bVar4;
                map = map4;
                list = list9;
                list2 = list10;
                nVar = nVar5;
                obj5 = obj11;
            }
            z4 = i5;
            V.n nVar6 = nVar;
            obj = obj5;
            list3 = list;
            list4 = list2;
            c0127p.q(false);
            c0127p.q(z4);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar6, 20));
            iOrdinal = c4.ordinal();
            if (iOrdinal != 0) {
                c0127p.V(-169397883);
                g(j4Var, s3, c0127p, (i10 & 14) | 72 | (i10 & 112));
                c0127p.q(false);
            } else if (iOrdinal != z4) {
                c0127p.V(-169396087);
                i(j4Var, s3, c0127p, (i10 & 14) | 72 | (i10 & 112));
                c0127p.q(false);
            } else if (iOrdinal != 2) {
                c0127p.V(-169394258);
                b((i10 & 14) | 72 | (i10 & 112), c0127p, s3, j4Var, list3);
                c0127p.q(false);
            } else if (iOrdinal != 3) {
                c0127p.V(-169392239);
                c((i10 & 14) | 72 | (i10 & 112), c0127p, s3, j4Var, list4);
                c0127p.q(false);
            } else {
                if (iOrdinal == 4) {
                    c0127p.V(-169399423);
                    c0127p.q(false);
                    throw new B1.c();
                }
                c0127p.V(-169390071);
                d(j4Var, s3, c0127p, (i10 & 14) | 72 | (i10 & 112));
                c0127p.q(false);
            }
            c0127p.V(-169387797);
            if ((i10 & 112) != 32) {
                z5 = z4 ? 1 : 0;
            } else {
                z5 = z4 ? 1 : 0;
            }
            objL = c0127p.L();
            if (z5) {
                obj2 = objL;
                if (objL == obj) {
                    Object c0219c3 = new C0219c1(s3, 6);
                    c0127p.f0(c0219c3);
                    obj2 = c0219c3;
                }
            } else {
                Object c0219c4 = new C0219c1(s3, 6);
                c0127p.f0(c0219c4);
                obj2 = c0219c4;
            }
            c0127p.q(false);
            C0.d((D2.a) obj2, null, c0127p, 0);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar6, 32));
            c0127p.q(z4);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0296s(j4Var, s3, z3, i4, 4);
        }
    }

    public static final void f(Track track, j4 j4Var, S2 s3, List list, C0127p c0127p, int i4) {
        int i5;
        int i6;
        boolean z3;
        c0127p.X(-671189881);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0127p.g(track) : c0127p.i(track) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= (i4 & 64) == 0 ? c0127p.g(j4Var) : c0127p.i(j4Var) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= (i4 & 512) == 0 ? c0127p.g(s3) : c0127p.i(s3) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0127p.i(list) ? 2048 : 1024;
        }
        if ((i5 & 1171) == 1170 && c0127p.C()) {
            c0127p.Q();
        } else {
            boolean z4 = E2.l.a(j4Var.E, track.getId()) && j4Var.f4679F;
            String title = track.getTitle();
            String artistLineDisplay = track.getArtistLineDisplay();
            String artStyle = track.getArtStyle();
            String paletteKey = track.getPaletteKey();
            String artworkUrl = track.getArtworkUrl();
            String upperCase = track.getMoodLabel().toUpperCase(Locale.ROOT);
            E2.l.d("toUpperCase(...)", upperCase);
            String str = track.getAlbumTitle() + " · " + ModelsKt.formatDuration(Integer.valueOf(track.getDurationSec()));
            float f4 = C0.w(c0127p) ? 164 : 190;
            c0127p.V(2121925714);
            int i7 = i5 & 896;
            int i8 = i5 & 14;
            boolean zI = (i8 == 4 || ((i5 & 8) != 0 && c0127p.i(track))) | (i7 == 256 || ((i5 & 512) != 0 && c0127p.i(s3))) | c0127p.i(list);
            Object objL = c0127p.L();
            J.W w3 = C0119l.f2024a;
            if (zI || objL == w3) {
                objL = new C0293r1(s3, track, list, 1);
                c0127p.f0(objL);
            }
            D2.a aVar = (D2.a) objL;
            c0127p.q(false);
            c0127p.V(2121927442);
            if (i7 == 256 || ((i5 & 512) != 0 && c0127p.i(s3))) {
                i6 = 4;
                z3 = true;
            } else {
                i6 = 4;
                z3 = false;
            }
            boolean zI2 = z3 | (i8 == i6 || ((i5 & 8) != 0 && c0127p.i(track))) | c0127p.i(list);
            Object objL2 = c0127p.L();
            if (zI2 || objL2 == w3) {
                objL2 = new C0293r1(s3, track, list, 2);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            p3.d.g(title, artistLineDisplay, artStyle, paletteKey, null, artworkUrl, upperCase, str, f4, aVar, (D2.a) objL2, z4, false, c0127p, 0, 0, 4112);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new L(track, j4Var, s3, list, i4, 2);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:339:0x01a3 */
    /* JADX DEBUG: Type inference failed for r0v42. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r14v3. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Code duplicated, block: B:252:0x09b5  */
    /* JADX WARN: Code duplicated, block: B:269:0x0aff  */
    /* JADX WARN: Code duplicated, block: B:274:0x0b1d  */
    /* JADX WARN: Code duplicated, block: B:276:0x0b6a  */
    /* JADX WARN: Code duplicated, block: B:277:0x0b6e  */
    /* JADX WARN: Code duplicated, block: B:282:0x0b8f  */
    /* JADX WARN: Code duplicated, block: B:286:0x0bab  */
    /* JADX WARN: Code duplicated, block: B:288:0x0bda  */
    /* JADX WARN: Code duplicated, block: B:289:0x0bde  */
    /* JADX WARN: Code duplicated, block: B:294:0x0bff  */
    /* JADX WARN: Code duplicated, block: B:298:0x0c17  */
    /* JADX WARN: Code duplicated, block: B:306:0x0c3a  */
    /* JADX WARN: Code duplicated, block: B:312:0x0c50  */
    /* JADX WARN: Code duplicated, block: B:316:0x0cb7  */
    /* JADX WARN: Code duplicated, block: B:317:0x0cc1  */
    /* JADX WARN: Code duplicated, block: B:320:0x0cda  */
    /* JADX WARN: Code duplicated, block: B:329:0x0b0d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:331:0x0af9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x020b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r69v0, types: [J.p] */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r9v27, types: [J.p] */
    /* JADX WARN: Type inference failed for: r9v28, types: [J.p] */
    /* JADX WARN: Type inference failed for: r9v29, types: [J.p] */
    /* JADX WARN: Type inference failed for: r9v43 */
    /* JADX WARN: Type inference failed for: r9v54 */
    /* JADX WARN: Type inference failed for: r9v55 */
    public static final void g(j4 j4Var, S2 s3, C0127p c0127p, int i4) {
        List<String> list;
        ?? arrayList;
        W1.a aVar;
        J.W w3;
        char c4;
        ?? T3;
        ?? T4;
        ?? r4;
        long j4;
        float f4;
        J.W w4;
        W1.b bVar;
        long j5;
        float f5;
        InterfaceC0102c0 interfaceC0102c0;
        int i5;
        W1.b bVar2;
        int i6;
        C0621f c0621fL0;
        InterfaceC0102c0 interfaceC0102c1;
        V.n nVar;
        int i7;
        ?? r9;
        ArrayList arrayList2;
        Iterator it;
        List listU;
        W1.b bVar3;
        V.n nVar2;
        W1.a aVar2;
        float f6;
        int i8;
        C0810i c0810i;
        C0809h c0809h;
        float f7;
        int i9;
        C0810i c0810i2;
        C0809h c0809h2;
        boolean z3;
        boolean zI;
        Object objL;
        boolean z4;
        Track track;
        boolean z5;
        Object objL2;
        Object next;
        String str;
        char c5;
        S2 s4 = s3;
        c0127p.X(-2024716577);
        int i10 = (i4 & 6) == 0 ? ((i4 & 8) == 0 ? c0127p.g(j4Var) : c0127p.i(j4Var) ? 4 : 2) | i4 : i4;
        if ((i4 & 48) == 0) {
            i10 |= (i4 & 64) == 0 ? c0127p.g(s4) : c0127p.i(s4) ? 32 : 16;
        }
        int i11 = i10;
        if ((i11 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
            j4Var = j4Var;
        } else {
            W1.a aVar3 = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar4 = (W1.b) c0127p.l(W1.c.f5209d);
            List<String> likedTrackIds = j4Var.f4699d.getLikedTrackIds();
            c0127p.V(-760082487);
            boolean zG = c0127p.g(likedTrackIds);
            Map map = j4Var.f4700e;
            boolean zG2 = zG | c0127p.g(map);
            Object objL3 = c0127p.L();
            J.W w5 = C0119l.f2024a;
            Object obj = objL3;
            if (zG2 || objL3 == w5) {
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = likedTrackIds.iterator();
                while (it2.hasNext()) {
                    Track track2 = (Track) map.get((String) it2.next());
                    if (track2 != null) {
                        arrayList3.add(track2);
                    }
                }
                c0127p.f0(arrayList3);
                obj = arrayList3;
            }
            List list2 = (List) obj;
            Object objF = B.j.f(c0127p, false, -760079461);
            J.W w6 = J.W.f1975i;
            if (objF == w5) {
                objF = C0103d.N("", w6);
                c0127p.f0(objF);
            }
            InterfaceC0102c0 interfaceC0102c2 = (InterfaceC0102c0) objF;
            Object objF2 = B.j.f(c0127p, false, -760077919);
            if (objF2 == w5) {
                objF2 = C0103d.N("recent", w6);
                c0127p.f0(objF2);
            }
            InterfaceC0102c0 interfaceC0102c3 = (InterfaceC0102c0) objF2;
            Object objF3 = B.j.f(c0127p, false, -760076194);
            if (objF3 == w5) {
                objF3 = C0103d.N(Boolean.FALSE, w6);
                c0127p.f0(objF3);
            }
            InterfaceC0102c0 interfaceC0102c4 = (InterfaceC0102c0) objF3;
            Object objF4 = B.j.f(c0127p, false, -760074434);
            if (objF4 == w5) {
                objF4 = C0103d.N(Boolean.FALSE, w6);
                c0127p.f0(objF4);
            }
            InterfaceC0102c0 interfaceC0102c5 = (InterfaceC0102c0) objF4;
            c0127p.q(false);
            c0127p.V(-760072673);
            boolean zG3 = c0127p.g(list2);
            Object objL4 = c0127p.L();
            if (zG3 || objL4 == w5) {
                Iterator it3 = list2.iterator();
                long durationSec = 0;
                while (it3.hasNext()) {
                    durationSec += (long) ((Track) it3.next()).getDurationSec();
                    likedTrackIds = likedTrackIds;
                }
                list = likedTrackIds;
                objL4 = Long.valueOf(durationSec);
                c0127p.f0(objL4);
            } else {
                list = likedTrackIds;
            }
            long jLongValue = ((Number) objL4).longValue();
            c0127p.q(false);
            String str2 = (String) interfaceC0102c3.getValue();
            String str3 = (String) interfaceC0102c2.getValue();
            Map map2 = map;
            c0127p.V(-760069458);
            boolean zG4 = c0127p.g(list2) | c0127p.g(str2) | c0127p.g(str3);
            Object objL5 = c0127p.L();
            if (zG4 || objL5 == w5) {
                String string = N2.o.b1((String) interfaceC0102c2.getValue()).toString();
                if (string.length() == 0) {
                    arrayList = list2;
                } else {
                    arrayList = new ArrayList();
                    for (Object obj2 : list2) {
                        Track track3 = (Track) obj2;
                        W1.a aVar4 = aVar3;
                        J.W w7 = w5;
                        if (N2.o.v0(track3.getTitle(), string, true) || N2.o.v0(track3.getArtistLineDisplay(), string, true) || N2.o.v0(track3.getAlbumTitle(), string, true)) {
                            arrayList.add(obj2);
                        }
                        aVar3 = aVar4;
                        w5 = w7;
                    }
                }
                aVar = aVar3;
                w3 = w5;
                String str4 = (String) interfaceC0102c3.getValue();
                int iHashCode = str4.hashCode();
                if (iHashCode == -1992012396) {
                    T4 = arrayList;
                    if (str4.equals("duration")) {
                        c4 = 3;
                        T3 = p067r2.l.T(arrayList, new C0244h1(3));
                    }
                    c0127p.f0(T3);
                    r4 = T3;
                } else if (iHashCode != -1409097913) {
                    if (iHashCode == 110371416 && str4.equals("title")) {
                        T4 = p067r2.l.T(arrayList, new C0244h1(1));
                    } else {
                        T4 = arrayList;
                    }
                } else if (str4.equals("artist")) {
                    T4 = p067r2.l.T(arrayList, new C0244h1(2));
                } else {
                    T4 = arrayList;
                }
                c4 = 3;
                T3 = T4;
                c0127p.f0(T3);
                r4 = T3;
            } else {
                aVar = aVar3;
                w3 = w5;
                c4 = 3;
                r4 = objL5;
            }
            List list3 = (List) r4;
            c0127p.q(false);
            V.n nVar3 = V.n.f3688a;
            V.q qVarH = androidx.compose.foundation.layout.a.h(nVar3, 1.0f);
            float f8 = 32;
            float f9 = C0.w(c0127p) ? 18 : 24;
            W1.a aVar5 = aVar;
            J.W w8 = w3;
            List<String> list4 = list;
            C0.l(qVarH, f8, new p072t.Z(f9, f9, f9, f9), 0.0f, 0.0f, R.f.b(1200140784, new C0323x1(bVar4, aVar5, list2, jLongValue, list4, s3), c0127p), c0127p, 196662, 24);
            float f10 = 14;
            V.q qVarE = B.j.e(nVar3, f10, c0127p, nVar3, 1.0f);
            V.h hVar = V.b.f3671n;
            float f11 = 8;
            p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.h(f11), hVar, c0127p, 54);
            int i12 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            V.q qVarD = V.a.d(c0127p, qVarE);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i3 = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i3);
            } else {
                c0127p.i0();
            }
            C0809h c0809h3 = C0811j.f11351f;
            C0103d.V(c0809h3, c0127p, e0VarB);
            C0809h c0809h4 = C0811j.f11350e;
            C0103d.V(c0809h4, c0127p, interfaceC0124n0N);
            C0809h c0809h5 = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i12))) {
                p046m0.a.h(i12, c0127p, i12, c0809h5);
            }
            C0809h c0809h6 = C0811j.f11349d;
            C0103d.V(c0809h6, c0127p, qVarD);
            V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
            p086x.d dVar = p086x.e.f12236a;
            V.q qVarN = G2.a.n(qVarG, dVar);
            float f12 = 0.06f;
            if (aVar5.f5172a) {
                j4 = C0518u.f7295d;
            } else {
                j4 = C0518u.f7295d;
                f12 = 0.6f;
            }
            long jC = C0518u.c(f12, j4);
            I0.E e4 = AbstractC0514p.f7286a;
            V.q qVarB = androidx.compose.foundation.a.b(qVarN, jC, e4);
            float f13 = 1;
            long j6 = aVar5.f5177f;
            V.q qVarD2 = p013d1.S.d(qVarB, f13, j6, dVar);
            float f14 = 12;
            float f15 = 9;
            V.q qVarO = androidx.compose.foundation.layout.a.o(qVarD2, f14, f15);
            p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.f10859a, hVar, c0127p, 48);
            int i13 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
            V.q qVarD3 = V.a.d(c0127p, qVarO);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i3);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h3, c0127p, e0VarB2);
            C0103d.V(c0809h4, c0127p, interfaceC0124n0N2);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i13))) {
                p046m0.a.h(i13, c0127p, i13, c0809h5);
            }
            C0103d.V(c0809h6, c0127p, qVarD3);
            float f16 = 16;
            W1.a aVar6 = aVar5;
            AbstractC0078n.a(android.support.v4.media.session.b.Q(), null, androidx.compose.foundation.layout.a.t(nVar3, f16), aVar5.f5175d, c0127p, 432);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar3, f11));
            V.q qVarG2 = p072t.g0.f10851b.g(1.0f, true);
            V.i iVar = V.b.f3661d;
            p069s0.H hE = AbstractC0790n.e(iVar, false);
            int i14 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
            V.q qVarD4 = V.a.d(c0127p, qVarG2);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i3);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h3, c0127p, hE);
            C0103d.V(c0809h4, c0127p, interfaceC0124n0N3);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i14))) {
                p046m0.a.h(i14, c0127p, i14, c0809h5);
            }
            C0103d.V(c0809h6, c0127p, qVarD4);
            c0127p.V(948871595);
            if (((String) interfaceC0102c2.getValue()).length() == 0) {
                G.M.b("Filter liked songs", null, aVar6.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar4.f5204k, c0127p, 6, 0, 65530);
            }
            c0127p.q(false);
            String str5 = (String) interfaceC0102c2.getValue();
            D0.J j7 = new D0.J(aVar6.f5173b, p3.l.M(13), null, null, bVar4.f5195b, 0L, 0, 0L, 16777180);
            p009c0.S s5 = new p009c0.S(aVar6.f5179h);
            V.q qVarH2 = androidx.compose.foundation.layout.a.h(nVar3, 1.0f);
            c0127p.V(948877521);
            Object objL6 = c0127p.L();
            if (objL6 == w8) {
                objL6 = new C0262l(interfaceC0102c2, 2);
                c0127p.f0(objL6);
            }
            c0127p.q(false);
            AbstractC0931k.a(str5, (D2.c) objL6, qVarH2, false, false, j7, null, null, true, 0, 0, null, null, null, s5, null, c0127p, 100663728, 0, 48856);
            c0127p.q(true);
            c0127p.V(-493980122);
            if (((String) interfaceC0102c2.getValue()).length() > 0) {
                C0621f c0621fM = p046m0.d.M();
                V.q qVarT = androidx.compose.foundation.layout.a.t(nVar3, f16);
                c0127p.V(-493975735);
                Object objL7 = c0127p.L();
                if (objL7 == w8) {
                    c5 = 5;
                    objL7 = new C0267m(interfaceC0102c2, 5);
                    c0127p.f0(objL7);
                } else {
                    c5 = 5;
                }
                c0127p.q(false);
                w4 = w8;
                f4 = 1.0f;
                bVar = bVar4;
                AbstractC0078n.a(c0621fM, "Clear filter", androidx.compose.foundation.a.f(qVarT, false, null, null, (D2.a) objL7, 7), aVar6.f5175d, c0127p, 48);
            } else {
                f4 = 1.0f;
                w4 = w8;
                bVar = bVar4;
            }
            c0127p.q(false);
            c0127p.q(true);
            p069s0.H hE2 = AbstractC0790n.e(iVar, false);
            int i15 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
            V.q qVarD5 = V.a.d(c0127p, nVar3);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i3);
            } else {
                c0127p.i0();
            }
            C0103d.V(r13, c0127p, hE2);
            C0103d.V(c0809h4, c0127p, interfaceC0124n0N4);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i15))) {
                p046m0.a.h(i15, c0127p, i15, c0809h5);
            }
            C0103d.V(c0809h6, c0127p, qVarD5);
            V.q qVarN2 = G2.a.n(nVar3, dVar);
            if (aVar6.f5172a) {
                j5 = C0518u.f7295d;
                f5 = 0.06f;
            } else {
                j5 = C0518u.f7295d;
                f5 = 0.6f;
            }
            V.q qVarD6 = p013d1.S.d(androidx.compose.foundation.a.b(qVarN2, C0518u.c(f5, j5), e4), f13, j6, dVar);
            c0127p.V(-493964947);
            Object objL8 = c0127p.L();
            J.W w9 = w4;
            if (objL8 == w9) {
                interfaceC0102c0 = interfaceC0102c5;
                i5 = 6;
                objL8 = new C0267m(interfaceC0102c0, 6);
                c0127p.f0(objL8);
            } else {
                interfaceC0102c0 = interfaceC0102c5;
                i5 = 6;
            }
            c0127p.q(false);
            V.q qVarO2 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(qVarD6, false, null, null, (D2.a) objL8, 7), f14, f15);
            p072t.e0 e0VarB3 = p072t.d0.b(AbstractC0785i.h(i5), hVar, c0127p, 54);
            int i16 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
            V.q qVarD7 = V.a.d(c0127p, qVarO2);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i3);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h3, c0127p, e0VarB3);
            C0103d.V(c0809h4, c0127p, interfaceC0124n0N5);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i16))) {
                p046m0.a.h(i16, c0127p, i16, c0809h5);
            }
            C0103d.V(c0809h6, c0127p, qVarD7);
            InterfaceC0102c0 interfaceC0102c6 = interfaceC0102c0;
            AbstractC0078n.a(p000a.a.l0(), null, androidx.compose.foundation.layout.a.t(nVar3, 15), aVar6.f5174c, c0127p, 432);
            c0127p.V(948914204);
            if (C0.w(c0127p)) {
                bVar2 = bVar;
            } else {
                Iterator it4 = f3742b.iterator();
                do {
                    if (!it4.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                } while (!E2.l.a(((p064q2.i) next).f10128d, (String) interfaceC0102c3.getValue()));
                p064q2.i iVar2 = (p064q2.i) next;
                if (iVar2 == null || (str = (String) iVar2.f10129e) == null) {
                    str = "Sort";
                }
                bVar2 = bVar;
                G.M.b(str, null, aVar6.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, bVar2.f5204k, c0127p, 0, 3072, 57338);
            }
            c0127p.q(false);
            c0127p.q(true);
            boolean zBooleanValue = ((Boolean) interfaceC0102c6.getValue()).booleanValue();
            c0127p.V(-493947122);
            Object objL9 = c0127p.L();
            if (objL9 == w9) {
                objL9 = new C0267m(interfaceC0102c6, 7);
                c0127p.f0(objL9);
            }
            c0127p.q(false);
            AbstractC0069e.a(zBooleanValue, (D2.a) objL9, null, 0L, null, null, null, 0L, 0.0f, 0.0f, R.f.b(-275759378, new C0333z1(bVar2, aVar6, interfaceC0102c3, interfaceC0102c6, 0), c0127p), c0127p, 48, 48);
            c0127p.q(true);
            if (((Boolean) interfaceC0102c4.getValue()).booleanValue()) {
                c0621fL0 = p000a.a.l0();
                i6 = 3;
            } else {
                C0621f c0621fB = G2.a.f1409d;
                if (c0621fB != null) {
                    i6 = 3;
                } else {
                    C0620e c0620e = new C0620e("Rounded.GridView", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i17 = p031i0.G.f8411a;
                    long j8 = C0518u.f7293b;
                    p009c0.S s6 = new p009c0.S(j8);
                    i6 = 3;
                    E2.z zVar = new E2.z(3, false);
                    zVar.m(5.0f, 11.0f);
                    zVar.j(4.0f);
                    zVar.h(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                    zVar.q(5.0f);
                    zVar.h(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                    zVar.i(5.0f);
                    zVar.g(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
                    zVar.r(4.0f);
                    zVar.g(3.0f, 10.1f, 3.9f, 11.0f, 5.0f, 11.0f);
                    zVar.f();
                    C0620e.a(c0620e, zVar.f883d, s6);
                    p009c0.S s7 = new p009c0.S(j8);
                    E2.z zVar2 = new E2.z(3, false);
                    zVar2.m(5.0f, 21.0f);
                    zVar2.j(4.0f);
                    zVar2.h(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                    zVar2.r(-4.0f);
                    zVar2.h(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                    zVar2.i(5.0f);
                    zVar2.h(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                    zVar2.r(4.0f);
                    zVar2.g(3.0f, 20.1f, 3.9f, 21.0f, 5.0f, 21.0f);
                    zVar2.f();
                    C0620e.a(c0620e, zVar2.f883d, s7);
                    p009c0.S s8 = new p009c0.S(j8);
                    E2.z zVar3 = new E2.z(3, false);
                    zVar3.m(13.0f, 5.0f);
                    zVar3.r(4.0f);
                    zVar3.h(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                    zVar3.j(4.0f);
                    zVar3.h(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                    zVar3.q(5.0f);
                    zVar3.h(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                    zVar3.j(-4.0f);
                    zVar3.g(13.9f, 3.0f, 13.0f, 3.9f, 13.0f, 5.0f);
                    zVar3.f();
                    C0620e.a(c0620e, zVar3.f883d, s8);
                    p009c0.S s9 = new p009c0.S(j8);
                    E2.z zVar4 = new E2.z(3, false);
                    zVar4.m(15.0f, 21.0f);
                    zVar4.j(4.0f);
                    zVar4.h(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                    zVar4.r(-4.0f);
                    zVar4.h(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                    zVar4.j(-4.0f);
                    zVar4.h(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                    zVar4.r(4.0f);
                    zVar4.g(13.0f, 20.1f, 13.9f, 21.0f, 15.0f, 21.0f);
                    zVar4.f();
                    C0620e.a(c0620e, zVar4.f883d, s9);
                    c0621fB = c0620e.b();
                    G2.a.f1409d = c0621fB;
                }
                c0621fL0 = c0621fB;
            }
            float f17 = 38;
            float f18 = 17;
            String str6 = ((Boolean) interfaceC0102c4.getValue()).booleanValue() ? "List view" : "Grid view";
            c0127p.V(-41057973);
            Object objL10 = c0127p.L();
            if (objL10 == w9) {
                interfaceC0102c1 = interfaceC0102c4;
                objL10 = new C0267m(interfaceC0102c1, i6);
                c0127p.f0(objL10);
            } else {
                interfaceC0102c1 = interfaceC0102c4;
            }
            c0127p.q(false);
            C0.k(c0621fL0, (D2.a) objL10, null, str6, false, false, f17, f18, null, false, c0127p, 14155824, 820);
            c0127p.q(true);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar3, f10));
            if (list4.isEmpty()) {
                c0127p.V(-759895959);
                c0127p.V(-759889286);
                if ((i11 & 112) != 32) {
                    nVar = nVar3;
                    s4 = s3;
                    z5 = (i11 & 64) != 0 && c0127p.i(s4);
                    objL2 = c0127p.L();
                    if (z5 || objL2 == w9) {
                        objL2 = new C0219c1(s4, 2);
                        c0127p.f0(objL2);
                    }
                    c0127p.q(false);
                    C0.f("Songs you like live here", "Tap the heart on any track and it will appear in this list.", null, "Find something to love", (D2.a) objL2, p3.l.E(), c0127p, 3126, 4);
                    c0127p.q(false);
                    i7 = 4;
                } else {
                    nVar = nVar3;
                    s4 = s3;
                }
                objL2 = c0127p.L();
                if (z5) {
                    objL2 = new C0219c1(s4, 2);
                    c0127p.f0(objL2);
                } else {
                    objL2 = new C0219c1(s4, 2);
                    c0127p.f0(objL2);
                }
                c0127p.q(false);
                C0.f("Songs you like live here", "Tap the heart on any track and it will appear in this list.", null, "Find something to love", (D2.a) objL2, p3.l.E(), c0127p, 3126, 4);
                c0127p.q(false);
                i7 = 4;
            } else {
                nVar = nVar3;
                s4 = s3;
                if (list3.isEmpty()) {
                    c0127p.V(-759885417);
                    c0127p.V(-759878773);
                    Object objL11 = c0127p.L();
                    if (objL11 == w9) {
                        i7 = 4;
                        objL11 = new C0267m(interfaceC0102c2, 4);
                        c0127p.f0(objL11);
                    } else {
                        i7 = 4;
                    }
                    c0127p.q(false);
                    C0.f("No liked songs match that filter", "Try a different word, or clear the filter to see everything.", null, "Clear filter", (D2.a) objL11, android.support.v4.media.session.b.Q(), c0127p, 27702, 4);
                    c0127p.q(false);
                } else {
                    i7 = 4;
                    if (((Boolean) interfaceC0102c1.getValue()).booleanValue()) {
                        c0127p.V(-2081314155);
                        float f19 = 10;
                        w9 = w9;
                        aVar6 = aVar6;
                        map2 = map2;
                        bVar2 = bVar2;
                        ?? r10 = c0127p;
                        p072t.I.a(null, AbstractC0785i.h(f19), AbstractC0785i.h(f19), 0, 0, null, R.f.b(981693508, new C0282p(list3, j4Var, s3, list4, 4), r10), c0127p, 1573296, 57);
                        r10.q(false);
                        j4Var = j4Var;
                        r9 = r10;
                    } else {
                        aVar6 = aVar6;
                        bVar2 = bVar2;
                        w9 = w9;
                        map2 = map2;
                        ?? r11 = c0127p;
                        r11.V(-759866565);
                        float f20 = 10;
                        j4Var = j4Var;
                        C0.l(androidx.compose.foundation.layout.a.h(nVar, f4), 28, new p072t.Z(f20, f20, f20, f20), 0.0f, 0.0f, R.f.b(-1439778255, new K0(list3, j4Var, s4, i7), r11), c0127p, 197046, 24);
                        r11.q(false);
                        r9 = r11;
                    }
                }
                List<String> recentlyPlayedIds = j4Var.f4699d.getRecentlyPlayedIds();
                arrayList2 = new ArrayList();
                it = recentlyPlayedIds.iterator();
                while (it.hasNext()) {
                    track = (Track) map2.get((String) it.next());
                    if (track != null) {
                        arrayList2.add(track);
                    }
                }
                listU = p067r2.l.U(arrayList2, 8);
                if (!listU.isEmpty()) {
                    AbstractC0778b.b(r9, androidx.compose.foundation.layout.a.j(nVar, 26));
                    bVar3 = bVar2;
                    nVar2 = nVar;
                    aVar2 = aVar6;
                    J.W w10 = w9;
                    C0.r("Recently played", "Back in rotation", null, null, null, c0127p, 54, 28);
                    f6 = 10;
                    C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.h(f6), V.b.f3673p, c0127p, 6);
                    i8 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N6 = c0127p.n();
                    V.q qVarD8 = V.a.d(c0127p, nVar2);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, c0798wA);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N6);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i8))) {
                        p046m0.a.h(i8, c0127p, i8, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD8);
                    c0127p.V(-41000922);
                    for (List<Track> list5 : p067r2.l.C(2, listU)) {
                        f7 = 1.0f;
                        V.q qVarH3 = androidx.compose.foundation.layout.a.h(nVar2, 1.0f);
                        p072t.e0 e0VarB4 = p072t.d0.b(AbstractC0785i.h(f6), V.b.f3670m, c0127p, 6);
                        i9 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N7 = c0127p.n();
                        V.q qVarD9 = V.a.d(c0127p, qVarH3);
                        InterfaceC0812k.f11355c.getClass();
                        c0810i2 = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i2);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(C0811j.f11351f, c0127p, e0VarB4);
                        C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N7);
                        c0809h2 = C0811j.f11352g;
                        if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i9))) {
                            p046m0.a.h(i9, c0127p, i9, c0809h2);
                        }
                        C0103d.V(C0811j.f11349d, c0127p, qVarD9);
                        c0127p.V(948997826);
                        for (Track track4 : list5) {
                            V.q qVarG3 = p072t.g0.f10851b.g(f7, true);
                            c0127p.V(1673887050);
                            if ((i11 & 112) != 32 || ((i11 & 64) != 0 && c0127p.i(s4))) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            zI = z3 | c0127p.i(track4) | c0127p.i(listU);
                            objL = c0127p.L();
                            if (!zI || objL == w10) {
                                z4 = false;
                                objL = new C0293r1(s4, track4, listU, 0);
                                c0127p.f0(objL);
                            } else {
                                z4 = false;
                            }
                            c0127p.q(z4);
                            C0.l(androidx.compose.foundation.a.f(qVarG3, false, null, null, (D2.a) objL, 7), 22, new p072t.Z(f6, f6, f6, f6), 5, 0.0f, R.f.b(-2018939004, new A1(track4, bVar3, aVar2), c0127p), c0127p, 200112, 16);
                            listU = listU;
                            f7 = 1.0f;
                        }
                        List list6 = listU;
                        W1.b bVar5 = bVar3;
                        W1.a aVar7 = aVar2;
                        c0127p.q(false);
                        c0127p.V(949032557);
                        if (list5.size() == 1) {
                            AbstractC0778b.b(c0127p, p072t.g0.f10851b.g(1.0f, true));
                        }
                        c0127p.q(false);
                        c0127p.q(true);
                        bVar3 = bVar5;
                        aVar2 = aVar7;
                        listU = list6;
                    }
                    c0127p.q(false);
                    c0127p.q(true);
                }
            }
            r9 = c0127p;
            List<String> recentlyPlayedIds2 = j4Var.f4699d.getRecentlyPlayedIds();
            arrayList2 = new ArrayList();
            it = recentlyPlayedIds2.iterator();
            while (it.hasNext()) {
                track = (Track) map2.get((String) it.next());
                if (track != null) {
                    arrayList2.add(track);
                }
            }
            listU = p067r2.l.U(arrayList2, 8);
            if (!listU.isEmpty()) {
                AbstractC0778b.b(r9, androidx.compose.foundation.layout.a.j(nVar, 26));
                bVar3 = bVar2;
                nVar2 = nVar;
                aVar2 = aVar6;
                J.W w11 = w9;
                C0.r("Recently played", "Back in rotation", null, null, null, c0127p, 54, 28);
                f6 = 10;
                C0798w c0798wA2 = AbstractC0796u.a(AbstractC0785i.h(f6), V.b.f3673p, c0127p, 6);
                i8 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N8 = c0127p.n();
                V.q qVarD10 = V.a.d(c0127p, nVar2);
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, c0798wA2);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N8);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i8, c0127p, i8, c0809h);
                } else {
                    p046m0.a.h(i8, c0127p, i8, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD10);
                c0127p.V(-41000922);
                while (r1.hasNext()) {
                    f7 = 1.0f;
                    V.q qVarH4 = androidx.compose.foundation.layout.a.h(nVar2, 1.0f);
                    p072t.e0 e0VarB5 = p072t.d0.b(AbstractC0785i.h(f6), V.b.f3670m, c0127p, 6);
                    i9 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N9 = c0127p.n();
                    V.q qVarD11 = V.a.d(c0127p, qVarH4);
                    InterfaceC0812k.f11355c.getClass();
                    c0810i2 = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i2);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, e0VarB5);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N9);
                    c0809h2 = C0811j.f11352g;
                    if (c0127p.f2058O) {
                        p046m0.a.h(i9, c0127p, i9, c0809h2);
                    } else {
                        p046m0.a.h(i9, c0127p, i9, c0809h2);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD11);
                    c0127p.V(948997826);
                    while (r9.hasNext()) {
                        V.q qVarG4 = p072t.g0.f10851b.g(f7, true);
                        c0127p.V(1673887050);
                        if ((i11 & 112) != 32) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        zI = z3 | c0127p.i(track4) | c0127p.i(listU);
                        objL = c0127p.L();
                        if (zI) {
                            z4 = false;
                            objL = new C0293r1(s4, track4, listU, 0);
                            c0127p.f0(objL);
                        } else {
                            z4 = false;
                            objL = new C0293r1(s4, track4, listU, 0);
                            c0127p.f0(objL);
                        }
                        c0127p.q(z4);
                        C0.l(androidx.compose.foundation.a.f(qVarG4, false, null, null, (D2.a) objL, 7), 22, new p072t.Z(f6, f6, f6, f6), 5, 0.0f, R.f.b(-2018939004, new A1(track4, bVar3, aVar2), c0127p), c0127p, 200112, 16);
                        listU = listU;
                        f7 = 1.0f;
                    }
                    List list7 = listU;
                    W1.b bVar6 = bVar3;
                    W1.a aVar8 = aVar2;
                    c0127p.q(false);
                    c0127p.V(949032557);
                    if (list5.size() == 1) {
                        AbstractC0778b.b(c0127p, p072t.g0.f10851b.g(1.0f, true));
                    }
                    c0127p.q(false);
                    c0127p.q(true);
                    bVar3 = bVar6;
                    aVar2 = aVar8;
                    listU = list7;
                }
                c0127p.q(false);
                c0127p.q(true);
            }
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0237g(j4Var, s4, i4, 4);
        }
    }

    public static final void h(int i4, C0127p c0127p, S2 s3, j4 j4Var, List list) {
        int i5;
        c0127p.X(-899492679);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(list) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= (i4 & 64) == 0 ? c0127p.g(j4Var) : c0127p.i(j4Var) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= (i4 & 512) == 0 ? c0127p.g(s3) : c0127p.i(s3) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            float f4 = 12;
            p072t.I.a(null, AbstractC0785i.h(f4), AbstractC0785i.h(f4), 0, 0, null, R.f.b(87161332, new C0303t1(list, j4Var, s3, C0.w(c0127p) ? 164 : 196, 1), c0127p), c0127p, 1573296, 57);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0298s1(list, j4Var, s3, i4, 2);
        }
    }

    public static final void i(j4 j4Var, S2 s3, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-534637293);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0127p.g(j4Var) : c0127p.i(j4Var) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= (i4 & 64) == 0 ? c0127p.g(s3) : c0127p.i(s3) ? 32 : 16;
        }
        int i6 = i5;
        if ((i6 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            List list = j4Var.f4701f;
            String str = list.size() + " personal " + (list.size() == 1 ? "playlist" : "playlists");
            c0127p.V(1965417161);
            int i7 = i6 & 112;
            boolean z3 = i7 == 32 || ((i6 & 64) != 0 && c0127p.i(s3));
            Object objL = c0127p.L();
            J.W w3 = C0119l.f2024a;
            if (z3 || objL == w3) {
                objL = new C0219c1(s3, 3);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            C0.r(str, "Made by you", null, "New playlist", (D2.a) objL, c0127p, 3120, 4);
            if (list.isEmpty()) {
                c0127p.V(798463691);
                c0127p.V(1965427881);
                boolean z4 = i7 == 32 || ((i6 & 64) != 0 && c0127p.i(s3));
                Object objL2 = c0127p.L();
                if (z4 || objL2 == w3) {
                    objL2 = new C0219c1(s3, 4);
                    c0127p.f0(objL2);
                }
                c0127p.q(false);
                C0.f("Build your first playlist", "Collect songs you love into a personal playlist. Name it, add tracks from any menu, and it stays on this device.", null, "New playlist", (D2.a) objL2, android.support.v4.media.session.b.P(), c0127p, 3126, 4);
                c0127p.q(false);
            } else {
                c0127p.V(798823880);
                int i8 = i6 << 3;
                h((i8 & 896) | (i8 & 112) | 576, c0127p, s3, j4Var, list);
                c0127p.q(false);
            }
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0237g(j4Var, s3, i4, 5);
        }
    }
}
