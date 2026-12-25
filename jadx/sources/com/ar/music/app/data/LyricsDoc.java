package com.ar.music.app.data;

import B.j;
import E2.g;
import E2.l;
import java.util.List;
import p046m0.a;
import p067r2.t;

/* JADX INFO: loaded from: classes.dex */
public final class LyricsDoc {
    public static final int $stable = 8;
    private final String attributionName;
    private final String attributionUrl;
    private final boolean hasWordSync;
    private final boolean instrumental;
    private final List<LyricCue> lines;
    private final String message;
    private final List<String> plain;
    private final String provider;
    private final String source;
    private final String status;
    private final String trackId;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public LyricsDoc(String str, String str2, String str3, String str4, String str5, String str6, List<LyricCue> list, List<String> list2, boolean z3, boolean z4, String str7) {
        l.e("trackId", str);
        l.e("status", str2);
        l.e("source", str3);
        l.e("provider", str4);
        l.e("lines", list);
        l.e("plain", list2);
        this.trackId = str;
        this.status = str2;
        this.source = str3;
        this.provider = str4;
        this.attributionName = str5;
        this.attributionUrl = str6;
        this.lines = list;
        this.plain = list2;
        this.hasWordSync = z3;
        this.instrumental = z4;
        this.message = str7;
    }

    public final String component1() {
        return this.trackId;
    }

    public final boolean component10() {
        return this.instrumental;
    }

    public final String component11() {
        return this.message;
    }

    public final String component2() {
        return this.status;
    }

    public final String component3() {
        return this.source;
    }

    public final String component4() {
        return this.provider;
    }

    public final String component5() {
        return this.attributionName;
    }

    public final String component6() {
        return this.attributionUrl;
    }

    public final List<LyricCue> component7() {
        return this.lines;
    }

    public final List<String> component8() {
        return this.plain;
    }

    public final boolean component9() {
        return this.hasWordSync;
    }

    public final LyricsDoc copy(String str, String str2, String str3, String str4, String str5, String str6, List<LyricCue> list, List<String> list2, boolean z3, boolean z4, String str7) {
        l.e("trackId", str);
        l.e("status", str2);
        l.e("source", str3);
        l.e("provider", str4);
        l.e("lines", list);
        l.e("plain", list2);
        return new LyricsDoc(str, str2, str3, str4, str5, str6, list, list2, z3, z4, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LyricsDoc)) {
            return false;
        }
        LyricsDoc lyricsDoc = (LyricsDoc) obj;
        return l.a(this.trackId, lyricsDoc.trackId) && l.a(this.status, lyricsDoc.status) && l.a(this.source, lyricsDoc.source) && l.a(this.provider, lyricsDoc.provider) && l.a(this.attributionName, lyricsDoc.attributionName) && l.a(this.attributionUrl, lyricsDoc.attributionUrl) && l.a(this.lines, lyricsDoc.lines) && l.a(this.plain, lyricsDoc.plain) && this.hasWordSync == lyricsDoc.hasWordSync && this.instrumental == lyricsDoc.instrumental && l.a(this.message, lyricsDoc.message);
    }

    public final String getAttributionName() {
        return this.attributionName;
    }

    public final String getAttributionUrl() {
        return this.attributionUrl;
    }

    public final boolean getHasWordSync() {
        return this.hasWordSync;
    }

    public final boolean getInstrumental() {
        return this.instrumental;
    }

    public final List<LyricCue> getLines() {
        return this.lines;
    }

    public final String getMessage() {
        return this.message;
    }

    public final List<String> getPlain() {
        return this.plain;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTrackId() {
        return this.trackId;
    }

    public int hashCode() {
        int iB = j.b(j.b(j.b(this.trackId.hashCode() * 31, 31, this.status), 31, this.source), 31, this.provider);
        String str = this.attributionName;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.attributionUrl;
        int iB2 = a.b(a.b(j.c(this.plain, j.c(this.lines, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31), 31, this.hasWordSync), 31, this.instrumental);
        String str3 = this.message;
        return iB2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.trackId;
        String str2 = this.status;
        String str3 = this.source;
        String str4 = this.provider;
        String str5 = this.attributionName;
        String str6 = this.attributionUrl;
        List<LyricCue> list = this.lines;
        List<String> list2 = this.plain;
        boolean z3 = this.hasWordSync;
        boolean z4 = this.instrumental;
        String str7 = this.message;
        StringBuilder sbQ = j.q("LyricsDoc(trackId=", str, ", status=", str2, ", source=");
        a.l(sbQ, str3, ", provider=", str4, ", attributionName=");
        a.l(sbQ, str5, ", attributionUrl=", str6, ", lines=");
        sbQ.append(list);
        sbQ.append(", plain=");
        sbQ.append(list2);
        sbQ.append(", hasWordSync=");
        sbQ.append(z3);
        sbQ.append(", instrumental=");
        sbQ.append(z4);
        sbQ.append(", message=");
        return j.n(sbQ, str7, ")");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LyricsDoc(String str, String str2, String str3, String str4, String str5, String str6, List list, List list2, boolean z3, boolean z4, String str7, int i4, g gVar) {
        String str8 = (i4 & 8) != 0 ? "LRCLIB" : str4;
        String str9 = (i4 & 16) != 0 ? null : str5;
        String str10 = (i4 & 32) != 0 ? null : str6;
        int i5 = i4 & 64;
        t tVar = t.f10570d;
        this(str, str2, str3, str8, str9, str10, i5 != 0 ? tVar : list, (i4 & 128) != 0 ? tVar : list2, (i4 & 256) != 0 ? false : z3, (i4 & 512) != 0 ? false : z4, (i4 & 1024) != 0 ? null : str7);
    }
}
