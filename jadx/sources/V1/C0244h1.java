package V1;

import com.ar.music.app.data.Track;
import com.ar.music.app.data.UserProfile;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: V1.h1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0244h1 implements Comparator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4632d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [E1.b.Y(java.util.List):java.lang.String, E1.b.j(V1.j4, V1.S2, t.Z, J.p, int):void, V1.S2.v():void] */
    public /* synthetic */ C0244h1(int i4) {
        this.f4632d = i4;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f4632d) {
            case 0:
                return p013d1.L.h((Comparable) ((Map.Entry) obj2).getValue(), (Comparable) ((Map.Entry) obj).getValue());
            case 1:
                String title = ((Track) obj).getTitle();
                Locale locale = Locale.ROOT;
                String lowerCase = title.toLowerCase(locale);
                E2.l.d("toLowerCase(...)", lowerCase);
                String lowerCase2 = ((Track) obj2).getTitle().toLowerCase(locale);
                E2.l.d("toLowerCase(...)", lowerCase2);
                return p013d1.L.h(lowerCase, lowerCase2);
            case 2:
                String artistLineDisplay = ((Track) obj).getArtistLineDisplay();
                Locale locale2 = Locale.ROOT;
                String lowerCase3 = artistLineDisplay.toLowerCase(locale2);
                E2.l.d("toLowerCase(...)", lowerCase3);
                String lowerCase4 = ((Track) obj2).getArtistLineDisplay().toLowerCase(locale2);
                E2.l.d("toLowerCase(...)", lowerCase4);
                return p013d1.L.h(lowerCase3, lowerCase4);
            case 3:
                return p013d1.L.h(Integer.valueOf(((Track) obj2).getDurationSec()), Integer.valueOf(((Track) obj).getDurationSec()));
            case 4:
                return p013d1.L.h((Comparable) ((Map.Entry) obj2).getValue(), (Comparable) ((Map.Entry) obj).getValue());
            case 5:
                return p013d1.L.h((Comparable) ((Map.Entry) obj2).getValue(), (Comparable) ((Map.Entry) obj).getValue());
            case 6:
                return p013d1.L.h(Long.valueOf(((UserProfile) obj).getCreatedAt()), Long.valueOf(((UserProfile) obj2).getCreatedAt()));
            case 7:
                return p013d1.L.h((Long) ((p064q2.o) obj2).f10140f, (Long) ((p064q2.o) obj).f10140f);
            default:
                return p013d1.L.h((Integer) ((Map.Entry) obj2).getValue(), (Integer) ((Map.Entry) obj).getValue());
        }
    }
}
