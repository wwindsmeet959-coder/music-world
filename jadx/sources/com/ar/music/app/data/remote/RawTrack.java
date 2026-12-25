package com.ar.music.app.data.remote;

import B.j;
import E2.g;
import E2.l;
import java.util.List;
import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public final class RawTrack {
    public static final int $stable = 8;
    private final String albumTitle;
    private final String artistLine;
    private final List<String> artists;
    private final String artworkUrl;
    private final int durationSec;
    private final boolean explicit;
    private final String mood;
    private final String plays;
    private final String title;
    private final String videoId;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public RawTrack(String str, String str2, List<String> list, String str3, String str4, int i4, String str5, String str6, boolean z3, String str7) {
        l.e("videoId", str);
        l.e("title", str2);
        l.e("artists", list);
        l.e("artistLine", str3);
        l.e("albumTitle", str4);
        this.videoId = str;
        this.title = str2;
        this.artists = list;
        this.artistLine = str3;
        this.albumTitle = str4;
        this.durationSec = i4;
        this.artworkUrl = str5;
        this.plays = str6;
        this.explicit = z3;
        this.mood = str7;
    }

    public final String component1() {
        return this.videoId;
    }

    public final String component10() {
        return this.mood;
    }

    public final String component2() {
        return this.title;
    }

    public final List<String> component3() {
        return this.artists;
    }

    public final String component4() {
        return this.artistLine;
    }

    public final String component5() {
        return this.albumTitle;
    }

    public final int component6() {
        return this.durationSec;
    }

    public final String component7() {
        return this.artworkUrl;
    }

    public final String component8() {
        return this.plays;
    }

    public final boolean component9() {
        return this.explicit;
    }

    public final RawTrack copy(String str, String str2, List<String> list, String str3, String str4, int i4, String str5, String str6, boolean z3, String str7) {
        l.e("videoId", str);
        l.e("title", str2);
        l.e("artists", list);
        l.e("artistLine", str3);
        l.e("albumTitle", str4);
        return new RawTrack(str, str2, list, str3, str4, i4, str5, str6, z3, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RawTrack)) {
            return false;
        }
        RawTrack rawTrack = (RawTrack) obj;
        return l.a(this.videoId, rawTrack.videoId) && l.a(this.title, rawTrack.title) && l.a(this.artists, rawTrack.artists) && l.a(this.artistLine, rawTrack.artistLine) && l.a(this.albumTitle, rawTrack.albumTitle) && this.durationSec == rawTrack.durationSec && l.a(this.artworkUrl, rawTrack.artworkUrl) && l.a(this.plays, rawTrack.plays) && this.explicit == rawTrack.explicit && l.a(this.mood, rawTrack.mood);
    }

    public final String getAlbumTitle() {
        return this.albumTitle;
    }

    public final String getArtistLine() {
        return this.artistLine;
    }

    public final List<String> getArtists() {
        return this.artists;
    }

    public final String getArtworkUrl() {
        return this.artworkUrl;
    }

    public final int getDurationSec() {
        return this.durationSec;
    }

    public final boolean getExplicit() {
        return this.explicit;
    }

    public final String getMood() {
        return this.mood;
    }

    public final String getPlays() {
        return this.plays;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public int hashCode() {
        int iA = AbstractC0649j.a(this.durationSec, j.b(j.b(j.c(this.artists, j.b(this.videoId.hashCode() * 31, 31, this.title), 31), 31, this.artistLine), 31, this.albumTitle), 31);
        String str = this.artworkUrl;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.plays;
        int iB = p046m0.a.b((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.explicit);
        String str3 = this.mood;
        return iB + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.videoId;
        String str2 = this.title;
        List<String> list = this.artists;
        String str3 = this.artistLine;
        String str4 = this.albumTitle;
        int i4 = this.durationSec;
        String str5 = this.artworkUrl;
        String str6 = this.plays;
        boolean z3 = this.explicit;
        String str7 = this.mood;
        StringBuilder sbQ = j.q("RawTrack(videoId=", str, ", title=", str2, ", artists=");
        sbQ.append(list);
        sbQ.append(", artistLine=");
        sbQ.append(str3);
        sbQ.append(", albumTitle=");
        sbQ.append(str4);
        sbQ.append(", durationSec=");
        sbQ.append(i4);
        sbQ.append(", artworkUrl=");
        p046m0.a.l(sbQ, str5, ", plays=", str6, ", explicit=");
        sbQ.append(z3);
        sbQ.append(", mood=");
        sbQ.append(str7);
        sbQ.append(")");
        return sbQ.toString();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x001b: CONSTRUCTOR 
      (r13v0 java.lang.String)
      (r14v0 java.lang.String)
      (r15v0 java.util.List)
      (r16v0 java.lang.String)
      (r17v0 java.lang.String)
      (r18v0 int)
      (r19v0 java.lang.String)
      (r20v0 java.lang.String)
      (r21v0 boolean)
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0002: ARITH (r23v0 int) & (512 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r22v0 java.lang.String))
     A[MD:(java.lang.String, java.lang.String, java.util.List<java.lang.String>, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, boolean, java.lang.String):void (m)] (LINE:12) call: com.ar.music.app.data.remote.RawTrack.<init>(java.lang.String, java.lang.String, java.util.List, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, boolean, java.lang.String):void type: THIS */
    public /* synthetic */ RawTrack(String str, String str2, List list, String str3, String str4, int i4, String str5, String str6, boolean z3, String str7, int i5, g gVar) {
        this(str, str2, list, str3, str4, i4, str5, str6, z3, (i5 & 512) != 0 ? null : str7);
    }
}
