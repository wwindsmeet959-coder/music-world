package V1;

import T2.InterfaceC0193g;
import com.ar.music.app.data.LibrarySnapshot;
import com.ar.music.app.data.PlaybackSnapshot;
import com.ar.music.app.data.Settings;
import com.ar.music.app.data.UserProfile;
import com.ar.music.app.data.db.DbKt;
import com.ar.music.app.data.db.DownloadEntity;
import com.ar.music.app.data.db.PlaylistEntity;
import com.ar.music.app.data.db.TrackEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: renamed from: V1.h2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0245h2 implements InterfaceC0193g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4634e;

    public /* synthetic */ C0245h2(S2 s3, int i4) {
        this.f4633d = i4;
        this.f4634e = s3;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0236  */
    /* JADX WARN: Code duplicated, block: B:65:0x023c  */
    @Override // T2.InterfaceC0193g
    public final Object emit(Object obj, p079u2.d dVar) {
        Object value;
        j4 j4Var;
        ArrayList arrayList;
        Object value2;
        j4 j4Var2;
        ArrayList arrayList2;
        S2 s3;
        UserProfile userProfile;
        String id;
        Object objSaveActiveProfileId;
        Object value3;
        j4 j4Var3;
        String str;
        String id2;
        Object objSaveActiveProfileId2;
        Object value4;
        j4 j4Var4;
        switch (this.f4633d) {
            case 0:
                List<TrackEntity> list = (List) obj;
                int iN = p067r2.x.n(p067r2.n.y(list, 10));
                if (iN < 16) {
                    iN = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iN);
                for (TrackEntity trackEntity : list) {
                    linkedHashMap.put(trackEntity.getId(), DbKt.toTrack(trackEntity));
                }
                S2 s4 = this.f4634e;
                T2.Q q4 = s4.f4227m;
                while (true) {
                    Object value5 = q4.getValue();
                    LinkedHashMap linkedHashMap2 = linkedHashMap;
                    if (q4.h(value5, j4.a((j4) value5, null, false, null, linkedHashMap, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -17, 65535))) {
                        if (!s4.f4238x) {
                            s4.f4238x = true;
                            s4.u();
                        }
                        s4.v();
                        return p064q2.y.f10150a;
                    }
                    linkedHashMap = linkedHashMap2;
                }
                break;
            case 1:
                List list2 = (List) obj;
                T2.Q q5 = this.f4634e.f4227m;
                do {
                    value = q5.getValue();
                    j4Var = (j4) value;
                    arrayList = new ArrayList(p067r2.n.y(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(DbKt.toModel((PlaylistEntity) it.next()));
                    }
                } while (!q5.h(value, j4.a(j4Var, null, false, null, null, arrayList, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -33, 65535)));
                return p064q2.y.f10150a;
            case 2:
                List list3 = (List) obj;
                T2.Q q6 = this.f4634e.f4227m;
                do {
                    value2 = q6.getValue();
                    j4Var2 = (j4) value2;
                    arrayList2 = new ArrayList(p067r2.n.y(list3, 10));
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(DbKt.toModel((DownloadEntity) it2.next()));
                    }
                } while (!q6.h(value2, j4.a(j4Var2, null, false, null, null, null, arrayList2, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -65, 65535)));
                return p064q2.y.f10150a;
            case 3:
                Settings settings = (Settings) obj;
                S2 s5 = this.f4634e;
                boolean z3 = ((j4) s5.f4227m.getValue()).f4698c;
                U1.l lVar = s5.f4226l;
                T2.Q q7 = s5.f4227m;
                if (z3) {
                    s3 = s5;
                    T2.Q q8 = q7;
                    U1.l lVar2 = lVar;
                    while (true) {
                        Object value6 = q8.getValue();
                        U1.l lVar3 = lVar2;
                        q8 = q8;
                        if (!q8.h(value6, j4.a((j4) value6, settings, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, U1.m.a(settings.getQuality(), (U1.a) lVar3.f3584e.getValue()), -3, 32767))) {
                            lVar2 = lVar3;
                        }
                    }
                } else {
                    boolean z4 = !s5.f4202A && settings.getLaunchAnimation();
                    while (true) {
                        Object value7 = q7.getValue();
                        j4 j4Var5 = (j4) value7;
                        T2.Q q9 = q7;
                        U1.l lVar4 = lVar;
                        s3 = s5;
                        if (!q9.h(value7, j4.a(j4Var5, settings, true, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, z4, false, z4 ? j4Var5.f4676A + 1 : j4Var5.f4676A, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, U1.m.a(settings.getQuality(), (U1.a) lVar.f3584e.getValue()), -83886088, 32767))) {
                            q7 = q9;
                            lVar = lVar4;
                            s5 = s3;
                        }
                    }
                }
                s3.i(settings);
                return p064q2.y.f10150a;
            case 4:
                List list4 = (List) obj;
                S2 s6 = this.f4634e;
                T2.Q q10 = s6.f4227m;
                String str2 = null;
                while (true) {
                    Object value8 = q10.getValue();
                    j4 j4Var6 = (j4) value8;
                    String str3 = j4Var6.f4704i;
                    if (str3 == null || (list4 != null && list4.isEmpty())) {
                        userProfile = (UserProfile) p067r2.l.I(list4);
                        if (userProfile != null) {
                            id = userProfile.getId();
                        } else {
                            id = null;
                        }
                    } else {
                        Iterator it3 = list4.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                userProfile = (UserProfile) p067r2.l.I(list4);
                                if (userProfile != null) {
                                    id = userProfile.getId();
                                } else {
                                    id = null;
                                }
                            } else if (E2.l.a(((UserProfile) it3.next()).getId(), str3)) {
                                id = str3;
                            }
                        }
                    }
                    if (!E2.l.a(id, str3)) {
                        str2 = id;
                    }
                    String str4 = str2;
                    T2.Q q11 = q10;
                    S2 s7 = s6;
                    if (q11.h(value8, j4.a(j4Var6, null, false, null, null, null, null, list4, id, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -385, 65535))) {
                        return (str4 == null || (objSaveActiveProfileId = s7.f4218d.saveActiveProfileId(str4, dVar)) != p083v2.a.f12117d) ? p064q2.y.f10150a : objSaveActiveProfileId;
                    }
                    s6 = s7;
                    q10 = q11;
                    str2 = str4;
                }
                break;
            case 5:
                String str5 = (String) obj;
                S2 s8 = this.f4634e;
                T2.Q q12 = s8.f4227m;
                String str6 = null;
                do {
                    value3 = q12.getValue();
                    j4Var3 = (j4) value3;
                    List list5 = j4Var3.f4703h;
                    if (!list5.isEmpty()) {
                        if (str5 != null && !list5.isEmpty()) {
                            Iterator it4 = list5.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    if (E2.l.a(((UserProfile) it4.next()).getId(), str5)) {
                                        str = str5;
                                    }
                                }
                            }
                        }
                        UserProfile userProfile2 = (UserProfile) p067r2.l.I(list5);
                        if (userProfile2 != null) {
                            id2 = userProfile2.getId();
                            str = id2;
                        } else {
                            str = null;
                        }
                    } else if (str5 == null) {
                        id2 = j4Var3.f4704i;
                        str = id2;
                    } else {
                        str = str5;
                    }
                    if (!E2.l.a(str, str5) && str != null) {
                        str6 = str;
                    }
                } while (!q12.h(value3, j4.a(j4Var3, null, false, null, null, null, null, null, str, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -257, 65535)));
                return (str6 == null || (objSaveActiveProfileId2 = s8.f4218d.saveActiveProfileId(str6, dVar)) != p083v2.a.f12117d) ? p064q2.y.f10150a : objSaveActiveProfileId2;
            case 6:
                U1.a aVar = (U1.a) obj;
                T2.Q q13 = this.f4634e.f4227m;
                do {
                    value4 = q13.getValue();
                    j4Var4 = (j4) value4;
                } while (!q13.h(value4, j4.a(j4Var4, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, U1.m.a(j4Var4.f4697b.getQuality(), aVar), -1, 32767)));
                return p064q2.y.f10150a;
            case 7:
                LibrarySnapshot librarySnapshot = (LibrarySnapshot) obj;
                S2 s9 = this.f4634e;
                T2.Q q14 = s9.f4227m;
                while (true) {
                    Object value9 = q14.getValue();
                    T2.Q q15 = q14;
                    S2 s10 = s9;
                    if (q15.h(value9, j4.a((j4) value9, null, false, librarySnapshot, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -9, 65535))) {
                        s10.v();
                        return p064q2.y.f10150a;
                    }
                    q14 = q15;
                    s9 = s10;
                }
                break;
            default:
                S2 s11 = this.f4634e;
                s11.f4240z = (PlaybackSnapshot) obj;
                s11.f4239y = true;
                s11.u();
                return p064q2.y.f10150a;
        }
    }
}
