package G1;

import com.ar.music.app.data.LibrarySnapshot;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C implements D2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f1314e;

    public /* synthetic */ C(String str, int i4) {
        this.f1313d = i4;
        this.f1314e = str;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f1313d) {
            case 0:
                B0.i iVar = (B0.i) obj;
                B0.s.d(iVar, this.f1314e);
                B0.s.e(iVar, 5);
                return p064q2.y.f10150a;
            case 1:
                LibrarySnapshot librarySnapshot = (LibrarySnapshot) obj;
                E2.l.e("lib", librarySnapshot);
                String str = this.f1314e;
                List listL = p016e1.f.l(str);
                List<String> recentSearches = librarySnapshot.getRecentSearches();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : recentSearches) {
                    if (!N2.v.m0((String) obj2, str)) {
                        arrayList.add(obj2);
                    }
                }
                return LibrarySnapshot.copy$default(librarySnapshot, null, null, null, null, p067r2.l.U(p067r2.l.Q(listL, arrayList), 8), 15, null);
            default:
                LibrarySnapshot librarySnapshot2 = (LibrarySnapshot) obj;
                E2.l.e("lib", librarySnapshot2);
                String str2 = this.f1314e;
                List listL2 = p016e1.f.l(str2);
                List<String> recentlyPlayedIds = librarySnapshot2.getRecentlyPlayedIds();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : recentlyPlayedIds) {
                    if (!E2.l.a((String) obj3, str2)) {
                        arrayList2.add(obj3);
                    }
                }
                return LibrarySnapshot.copy$default(librarySnapshot2, null, null, null, p067r2.l.U(p067r2.l.Q(listL2, arrayList2), 24), null, 23, null);
        }
    }
}
