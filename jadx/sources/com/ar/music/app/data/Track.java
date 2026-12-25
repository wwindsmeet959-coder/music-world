package com.ar.music.app.data;

import B.j;
import E2.g;
import E2.l;
import N2.o;
import androidx.media3.extractor.text.ttml.TtmlNode;
import c3.b;
import d3.C0568c;
import d3.M;
import d3.W;
import d3.a0;
import f3.r;
import java.util.List;
import java.util.Locale;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p046m0.a;
import p053o.AbstractC0649j;
import p067r2.t;

/* JADX INFO: loaded from: classes.dex */
public final class Track {
    private final String albumTitle;
    private final String artStyle;
    private final String artistLine;
    private final List<String> artists;
    private final String artworkUrl;
    private final int durationSec;
    private final boolean explicit;
    private final String id;
    private final boolean isDemo;
    private final String mood;
    private final String paletteKey;
    private final String plays;
    private final String providerId;
    private final String title;
    private final String videoId;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final KSerializer[] $childSerializers = {null, null, null, new C0568c(a0.f7609a), null, null, null, null, null, null, null, null, null, null, null};

    public static final class Companion {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private Companion() {
        }

        public final KSerializer serializer() {
            return Track$$serializer.INSTANCE;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:2) call: com.ar.music.app.data.Track.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ Companion(g gVar) {
            this();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ Track(int i4, String str, String str2, String str3, List list, String str4, String str5, int i5, String str6, String str7, boolean z3, String str8, String str9, String str10, String str11, boolean z4, W w3) {
        if (5 != (i4 & 5)) {
            M.e(i4, 5, Track$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = str;
        if ((i4 & 2) == 0) {
            this.videoId = null;
        } else {
            this.videoId = str2;
        }
        this.title = str3;
        this.artists = (i4 & 8) == 0 ? t.f10570d : list;
        this.artistLine = (i4 & 16) == 0 ? "" : str4;
        this.albumTitle = (i4 & 32) == 0 ? "Single" : str5;
        if ((i4 & 64) == 0) {
            this.durationSec = 0;
        } else {
            this.durationSec = i5;
        }
        if ((i4 & 128) == 0) {
            this.artworkUrl = null;
        } else {
            this.artworkUrl = str6;
        }
        if ((i4 & 256) == 0) {
            this.plays = null;
        } else {
            this.plays = str7;
        }
        if ((i4 & 512) == 0) {
            this.explicit = false;
        } else {
            this.explicit = z3;
        }
        this.mood = (i4 & 1024) == 0 ? "normal" : str8;
        this.providerId = (i4 & 2048) == 0 ? "aether" : str9;
        this.paletteKey = (i4 & 4096) == 0 ? ModelsKt.FALLBACK_PALETTE_KEY : str10;
        this.artStyle = (i4 & 8192) == 0 ? "orbit" : str11;
        if ((i4 & 16384) == 0) {
            this.isDemo = false;
        } else {
            this.isDemo = z4;
        }
    }

    public static final /* synthetic */ void write$Self$app_release(Track track, b bVar, SerialDescriptor serialDescriptor) {
        KSerializer[] kSerializerArr = $childSerializers;
        r rVar = (r) bVar;
        rVar.y(serialDescriptor, 0, track.id);
        if (rVar.o(serialDescriptor) || track.videoId != null) {
            rVar.q(serialDescriptor, 1, a0.f7609a, track.videoId);
        }
        rVar.y(serialDescriptor, 2, track.title);
        if (rVar.o(serialDescriptor) || !l.a(track.artists, t.f10570d)) {
            rVar.x(serialDescriptor, 3, kSerializerArr[3], track.artists);
        }
        if (rVar.o(serialDescriptor) || !l.a(track.artistLine, "")) {
            rVar.y(serialDescriptor, 4, track.artistLine);
        }
        if (rVar.o(serialDescriptor) || !l.a(track.albumTitle, "Single")) {
            rVar.y(serialDescriptor, 5, track.albumTitle);
        }
        if (rVar.o(serialDescriptor) || track.durationSec != 0) {
            rVar.w(6, track.durationSec, serialDescriptor);
        }
        if (rVar.o(serialDescriptor) || track.artworkUrl != null) {
            rVar.q(serialDescriptor, 7, a0.f7609a, track.artworkUrl);
        }
        if (rVar.o(serialDescriptor) || track.plays != null) {
            rVar.q(serialDescriptor, 8, a0.f7609a, track.plays);
        }
        if (rVar.o(serialDescriptor) || track.explicit) {
            rVar.s(serialDescriptor, 9, track.explicit);
        }
        if (rVar.o(serialDescriptor) || !l.a(track.mood, "normal")) {
            rVar.y(serialDescriptor, 10, track.mood);
        }
        if (rVar.o(serialDescriptor) || !l.a(track.providerId, "aether")) {
            rVar.y(serialDescriptor, 11, track.providerId);
        }
        if (rVar.o(serialDescriptor) || !l.a(track.paletteKey, ModelsKt.FALLBACK_PALETTE_KEY)) {
            rVar.y(serialDescriptor, 12, track.paletteKey);
        }
        if (rVar.o(serialDescriptor) || !l.a(track.artStyle, "orbit")) {
            rVar.y(serialDescriptor, 13, track.artStyle);
        }
        if (rVar.o(serialDescriptor) || track.isDemo) {
            rVar.s(serialDescriptor, 14, track.isDemo);
        }
    }

    public final String component1() {
        return this.id;
    }

    public final boolean component10() {
        return this.explicit;
    }

    public final String component11() {
        return this.mood;
    }

    public final String component12() {
        return this.providerId;
    }

    public final String component13() {
        return this.paletteKey;
    }

    public final String component14() {
        return this.artStyle;
    }

    public final boolean component15() {
        return this.isDemo;
    }

    public final String component2() {
        return this.videoId;
    }

    public final String component3() {
        return this.title;
    }

    public final List<String> component4() {
        return this.artists;
    }

    public final String component5() {
        return this.artistLine;
    }

    public final String component6() {
        return this.albumTitle;
    }

    public final int component7() {
        return this.durationSec;
    }

    public final String component8() {
        return this.artworkUrl;
    }

    public final String component9() {
        return this.plays;
    }

    public final Track copy(String str, String str2, String str3, List<String> list, String str4, String str5, int i4, String str6, String str7, boolean z3, String str8, String str9, String str10, String str11, boolean z4) {
        l.e(TtmlNode.ATTR_ID, str);
        l.e("title", str3);
        l.e("artists", list);
        l.e("artistLine", str4);
        l.e("albumTitle", str5);
        l.e("mood", str8);
        l.e("providerId", str9);
        l.e("paletteKey", str10);
        l.e("artStyle", str11);
        return new Track(str, str2, str3, list, str4, str5, i4, str6, str7, z3, str8, str9, str10, str11, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Track)) {
            return false;
        }
        Track track = (Track) obj;
        return l.a(this.id, track.id) && l.a(this.videoId, track.videoId) && l.a(this.title, track.title) && l.a(this.artists, track.artists) && l.a(this.artistLine, track.artistLine) && l.a(this.albumTitle, track.albumTitle) && this.durationSec == track.durationSec && l.a(this.artworkUrl, track.artworkUrl) && l.a(this.plays, track.plays) && this.explicit == track.explicit && l.a(this.mood, track.mood) && l.a(this.providerId, track.providerId) && l.a(this.paletteKey, track.paletteKey) && l.a(this.artStyle, track.artStyle) && this.isDemo == track.isDemo;
    }

    public final String getAlbumId() {
        String str = this.albumTitle;
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        l.d("toLowerCase(...)", lowerCase);
        String lowerCase2 = this.artistLine.toLowerCase(locale);
        l.d("toLowerCase(...)", lowerCase2);
        return j.y("ytm-album-", ModelsKt.hash36(lowerCase + "|" + lowerCase2));
    }

    public final String getAlbumTitle() {
        return this.albumTitle;
    }

    public final String getArtStyle() {
        return this.artStyle;
    }

    public final String getArtistId() {
        String lowerCase = getPrimaryArtist().toLowerCase(Locale.ROOT);
        l.d("toLowerCase(...)", lowerCase);
        return j.y("ytm-artist-", ModelsKt.hash36(lowerCase));
    }

    public final String getArtistLine() {
        return this.artistLine;
    }

    public final String getArtistLineDisplay() {
        String str = this.artistLine;
        if (!o.G0(str)) {
            return str;
        }
        String strM = p067r2.l.M(this.artists, ", ", null, null, null, 62);
        return o.G0(strM) ? "Unknown artist" : strM;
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

    public final String getId() {
        return this.id;
    }

    public final String getMood() {
        return this.mood;
    }

    public final String getMoodLabel() {
        return ModelsKt.moodLabel(this.mood);
    }

    public final Palette getPalette() {
        return ModelsKt.paletteFor(this.paletteKey);
    }

    public final String getPaletteKey() {
        return this.paletteKey;
    }

    public final String getPlays() {
        return this.plays;
    }

    public final String getPrimaryArtist() {
        String str = (String) p067r2.l.I(this.artists);
        return str == null ? "Unknown artist" : str;
    }

    public final String getProviderId() {
        return this.providerId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.videoId;
        int iA = AbstractC0649j.a(this.durationSec, j.b(j.b(j.c(this.artists, j.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.title), 31), 31, this.artistLine), 31, this.albumTitle), 31);
        String str2 = this.artworkUrl;
        int iHashCode2 = (iA + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.plays;
        return Boolean.hashCode(this.isDemo) + j.b(j.b(j.b(j.b(a.b((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.explicit), 31, this.mood), 31, this.providerId), 31, this.paletteKey), 31, this.artStyle);
    }

    public final boolean isDemo() {
        return this.isDemo;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.videoId;
        String str3 = this.title;
        List<String> list = this.artists;
        String str4 = this.artistLine;
        String str5 = this.albumTitle;
        int i4 = this.durationSec;
        String str6 = this.artworkUrl;
        String str7 = this.plays;
        boolean z3 = this.explicit;
        String str8 = this.mood;
        String str9 = this.providerId;
        String str10 = this.paletteKey;
        String str11 = this.artStyle;
        boolean z4 = this.isDemo;
        StringBuilder sbQ = j.q("Track(id=", str, ", videoId=", str2, ", title=");
        sbQ.append(str3);
        sbQ.append(", artists=");
        sbQ.append(list);
        sbQ.append(", artistLine=");
        a.l(sbQ, str4, ", albumTitle=", str5, ", durationSec=");
        j.x(sbQ, i4, ", artworkUrl=", str6, ", plays=");
        sbQ.append(str7);
        sbQ.append(", explicit=");
        sbQ.append(z3);
        sbQ.append(", mood=");
        a.l(sbQ, str8, ", providerId=", str9, ", paletteKey=");
        a.l(sbQ, str10, ", artStyle=", str11, ", isDemo=");
        sbQ.append(z4);
        sbQ.append(")");
        return sbQ.toString();
    }

    public Track(String str, String str2, String str3, List<String> list, String str4, String str5, int i4, String str6, String str7, boolean z3, String str8, String str9, String str10, String str11, boolean z4) {
        l.e(TtmlNode.ATTR_ID, str);
        l.e("title", str3);
        l.e("artists", list);
        l.e("artistLine", str4);
        l.e("albumTitle", str5);
        l.e("mood", str8);
        l.e("providerId", str9);
        l.e("paletteKey", str10);
        l.e("artStyle", str11);
        this.id = str;
        this.videoId = str2;
        this.title = str3;
        this.artists = list;
        this.artistLine = str4;
        this.albumTitle = str5;
        this.durationSec = i4;
        this.artworkUrl = str6;
        this.plays = str7;
        this.explicit = z3;
        this.mood = str8;
        this.providerId = str9;
        this.paletteKey = str10;
        this.artStyle = str11;
        this.isDemo = z4;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0083: CONSTRUCTOR 
      (r20v0 java.lang.String)
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0002: ARITH (r35v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r21v0 java.lang.String))
      (r22v0 java.lang.String)
      (wrap java.util.List:?: TERNARY null = ((wrap int:0x000b: ARITH (r35v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0011: SGET  A[WRAPPED] (LINE:32) r2.t.d r2.t) : (r23v0 java.util.List))
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0015: ARITH (r35v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? ("") : (r24v0 java.lang.String))
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x001f: ARITH (r35v0 int) & (32 int) A[WRAPPED]) != (0 int)) ? ("Single") : (r25v0 java.lang.String))
      (wrap int:?: TERNARY null = ((wrap int:0x0029: ARITH (r35v0 int) & (64 int) A[WRAPPED]) != (0 int)) ? (0 int) : (r26v0 int))
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0032: ARITH (r35v0 int) & (128 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r27v0 java.lang.String))
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x003a: ARITH (r35v0 int) & (256 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r28v0 java.lang.String))
      (wrap boolean:?: TERNARY null = ((wrap int:0x0042: ARITH (r35v0 int) & (512 int) A[WRAPPED]) != (0 int)) ? false : (r29v0 boolean))
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x004a: ARITH (r35v0 int) & (1024 int) A[WRAPPED]) != (0 int)) ? ("normal") : (r30v0 java.lang.String))
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0054: ARITH (r35v0 int) & (2048 int) A[WRAPPED]) != (0 int)) ? ("aether") : (r31v0 java.lang.String))
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x005e: ARITH (r35v0 int) & (4096 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0064: SGET  A[WRAPPED] (LINE:37) com.ar.music.app.data.ModelsKt.FALLBACK_PALETTE_KEY java.lang.String) : (r32v0 java.lang.String))
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0069: ARITH (r35v0 int) & (8192 int) A[WRAPPED]) != (0 int)) ? ("orbit") : (r33v0 java.lang.String))
      (wrap boolean:?: TERNARY null = ((wrap int:0x0074: ARITH (r35v0 int) & (16384 int) A[WRAPPED]) != (0 int)) ? false : (r34v0 boolean))
     A[MD:(java.lang.String, java.lang.String, java.lang.String, java.util.List<java.lang.String>, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):void (m)] (LINE:39) call: com.ar.music.app.data.Track.<init>(java.lang.String, java.lang.String, java.lang.String, java.util.List, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):void type: THIS */
    public /* synthetic */ Track(String str, String str2, String str3, List list, String str4, String str5, int i4, String str6, String str7, boolean z3, String str8, String str9, String str10, String str11, boolean z4, int i5, g gVar) {
        this(str, (i5 & 2) != 0 ? null : str2, str3, (i5 & 8) != 0 ? t.f10570d : list, (i5 & 16) != 0 ? "" : str4, (i5 & 32) != 0 ? "Single" : str5, (i5 & 64) != 0 ? 0 : i4, (i5 & 128) != 0 ? null : str6, (i5 & 256) != 0 ? null : str7, (i5 & 512) != 0 ? false : z3, (i5 & 1024) != 0 ? "normal" : str8, (i5 & 2048) != 0 ? "aether" : str9, (i5 & 4096) != 0 ? ModelsKt.FALLBACK_PALETTE_KEY : str10, (i5 & 8192) != 0 ? "orbit" : str11, (i5 & 16384) != 0 ? false : z4);
    }
}
