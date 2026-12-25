package V1;

import com.ar.music.app.data.LyricsDoc;

/* JADX INFO: renamed from: V1.a2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0210a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LyricsDoc f4455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4456d;

    public C0210a2(String str, boolean z3, LyricsDoc lyricsDoc, String str2) {
        E2.l.e("trackId", str);
        this.f4453a = str;
        this.f4454b = z3;
        this.f4455c = lyricsDoc;
        this.f4456d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0210a2)) {
            return false;
        }
        C0210a2 c0210a2 = (C0210a2) obj;
        return E2.l.a(this.f4453a, c0210a2.f4453a) && this.f4454b == c0210a2.f4454b && E2.l.a(this.f4455c, c0210a2.f4455c) && E2.l.a(this.f4456d, c0210a2.f4456d);
    }

    public final int hashCode() {
        int iB = p046m0.a.b(this.f4453a.hashCode() * 31, 31, this.f4454b);
        LyricsDoc lyricsDoc = this.f4455c;
        int iHashCode = (iB + (lyricsDoc == null ? 0 : lyricsDoc.hashCode())) * 31;
        String str = this.f4456d;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LyricsUiState(trackId=");
        sb.append(this.f4453a);
        sb.append(", loading=");
        sb.append(this.f4454b);
        sb.append(", doc=");
        sb.append(this.f4455c);
        sb.append(", error=");
        return B.j.n(sb, this.f4456d, ")");
    }
}
