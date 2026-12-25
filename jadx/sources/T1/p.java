package T1;

import J.C0127p;
import V1.S2;
import com.ar.music.app.MainActivity;
import com.ar.music.app.data.Album;
import com.ar.music.app.data.Artist;
import com.ar.music.app.data.UserPlaylist;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class p implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3396d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3397e;

    public /* synthetic */ p(int i4, Object obj) {
        this.f3396d = i4;
        this.f3397e = obj;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        y yVar = y.f10150a;
        Object obj3 = this.f3397e;
        switch (this.f3396d) {
            case 0:
                C0127p c0127p = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    int i4 = MainActivity.f7324B;
                    android.support.v4.media.session.b.a((S2) ((MainActivity) obj3).f7325A.getValue(), c0127p, 0);
                }
                break;
            case 1:
                C0127p c0127p2 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p2.C()) {
                    c0127p2.Q();
                } else {
                    Album album = (Album) obj3;
                    p3.l.g(album.getArtStyle(), album.getPaletteKey(), album.getArtworkUrl(), album.getTitle(), false, "Album", null, c0127p2, 221184);
                }
                break;
            case 2:
                C0127p c0127p3 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p3.C()) {
                    c0127p3.Q();
                } else {
                    Artist artist = (Artist) obj3;
                    p3.l.g(artist.getArtStyle(), artist.getPaletteKey(), artist.getArtworkUrl(), artist.getName(), true, "Artist", null, c0127p3, 221184);
                }
                break;
            default:
                C0127p c0127p4 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p4.C()) {
                    c0127p4.Q();
                } else {
                    UserPlaylist userPlaylist = (UserPlaylist) obj3;
                    p3.l.g(userPlaylist.getArtStyle(), userPlaylist.getPaletteKey(), null, userPlaylist.getName(), false, "Your playlist", null, c0127p4, 221568);
                }
                break;
        }
        return yVar;
    }
}
