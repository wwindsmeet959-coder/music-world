package com.ar.music.app.data.db;

import B.j;
import E2.l;
import androidx.media3.extractor.text.ttml.TtmlNode;
import p046m0.a;
import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public final class TrackEntity {
    public static final int $stable = 0;
    private final String albumTitle;
    private final String artStyle;
    private final String artistLine;
    private final String artistsJson;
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

    public TrackEntity(String str, String str2, String str3, String str4, String str5, String str6, int i4, String str7, String str8, boolean z3, String str9, String str10, String str11, String str12, boolean z4) {
        l.e(TtmlNode.ATTR_ID, str);
        l.e("title", str3);
        l.e("artistsJson", str4);
        l.e("artistLine", str5);
        l.e("albumTitle", str6);
        l.e("mood", str9);
        l.e("providerId", str10);
        l.e("paletteKey", str11);
        l.e("artStyle", str12);
        this.id = str;
        this.videoId = str2;
        this.title = str3;
        this.artistsJson = str4;
        this.artistLine = str5;
        this.albumTitle = str6;
        this.durationSec = i4;
        this.artworkUrl = str7;
        this.plays = str8;
        this.explicit = z3;
        this.mood = str9;
        this.providerId = str10;
        this.paletteKey = str11;
        this.artStyle = str12;
        this.isDemo = z4;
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

    public final String component4() {
        return this.artistsJson;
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

    public final TrackEntity copy(String str, String str2, String str3, String str4, String str5, String str6, int i4, String str7, String str8, boolean z3, String str9, String str10, String str11, String str12, boolean z4) {
        l.e(TtmlNode.ATTR_ID, str);
        l.e("title", str3);
        l.e("artistsJson", str4);
        l.e("artistLine", str5);
        l.e("albumTitle", str6);
        l.e("mood", str9);
        l.e("providerId", str10);
        l.e("paletteKey", str11);
        l.e("artStyle", str12);
        return new TrackEntity(str, str2, str3, str4, str5, str6, i4, str7, str8, z3, str9, str10, str11, str12, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrackEntity)) {
            return false;
        }
        TrackEntity trackEntity = (TrackEntity) obj;
        return l.a(this.id, trackEntity.id) && l.a(this.videoId, trackEntity.videoId) && l.a(this.title, trackEntity.title) && l.a(this.artistsJson, trackEntity.artistsJson) && l.a(this.artistLine, trackEntity.artistLine) && l.a(this.albumTitle, trackEntity.albumTitle) && this.durationSec == trackEntity.durationSec && l.a(this.artworkUrl, trackEntity.artworkUrl) && l.a(this.plays, trackEntity.plays) && this.explicit == trackEntity.explicit && l.a(this.mood, trackEntity.mood) && l.a(this.providerId, trackEntity.providerId) && l.a(this.paletteKey, trackEntity.paletteKey) && l.a(this.artStyle, trackEntity.artStyle) && this.isDemo == trackEntity.isDemo;
    }

    public final String getAlbumTitle() {
        return this.albumTitle;
    }

    public final String getArtStyle() {
        return this.artStyle;
    }

    public final String getArtistLine() {
        return this.artistLine;
    }

    public final String getArtistsJson() {
        return this.artistsJson;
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

    public final String getPaletteKey() {
        return this.paletteKey;
    }

    public final String getPlays() {
        return this.plays;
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
        int iA = AbstractC0649j.a(this.durationSec, j.b(j.b(j.b(j.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.title), 31, this.artistsJson), 31, this.artistLine), 31, this.albumTitle), 31);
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
        String str4 = this.artistsJson;
        String str5 = this.artistLine;
        String str6 = this.albumTitle;
        int i4 = this.durationSec;
        String str7 = this.artworkUrl;
        String str8 = this.plays;
        boolean z3 = this.explicit;
        String str9 = this.mood;
        String str10 = this.providerId;
        String str11 = this.paletteKey;
        String str12 = this.artStyle;
        boolean z4 = this.isDemo;
        StringBuilder sbQ = j.q("TrackEntity(id=", str, ", videoId=", str2, ", title=");
        a.l(sbQ, str3, ", artistsJson=", str4, ", artistLine=");
        a.l(sbQ, str5, ", albumTitle=", str6, ", durationSec=");
        j.x(sbQ, i4, ", artworkUrl=", str7, ", plays=");
        sbQ.append(str8);
        sbQ.append(", explicit=");
        sbQ.append(z3);
        sbQ.append(", mood=");
        a.l(sbQ, str9, ", providerId=", str10, ", paletteKey=");
        a.l(sbQ, str11, ", artStyle=", str12, ", isDemo=");
        sbQ.append(z4);
        sbQ.append(")");
        return sbQ.toString();
    }
}
