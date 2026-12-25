package com.ar.music.app.data;

import B.j;
import E2.l;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.List;
import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class Album {
    public static final int $stable = 8;
    private final String artStyle;
    private final String artistId;
    private final String artistName;
    private final String artworkUrl;
    private final String id;
    private final String paletteKey;
    private final String title;
    private final List<String> trackIds;

    public Album(String str, String str2, String str3, String str4, List<String> list, String str5, String str6, String str7) {
        l.e(TtmlNode.ATTR_ID, str);
        l.e("title", str2);
        l.e("artistId", str3);
        l.e("artistName", str4);
        l.e("trackIds", list);
        l.e("paletteKey", str5);
        l.e("artStyle", str6);
        this.id = str;
        this.title = str2;
        this.artistId = str3;
        this.artistName = str4;
        this.trackIds = list;
        this.paletteKey = str5;
        this.artStyle = str6;
        this.artworkUrl = str7;
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.artistId;
    }

    public final String component4() {
        return this.artistName;
    }

    public final List<String> component5() {
        return this.trackIds;
    }

    public final String component6() {
        return this.paletteKey;
    }

    public final String component7() {
        return this.artStyle;
    }

    public final String component8() {
        return this.artworkUrl;
    }

    public final Album copy(String str, String str2, String str3, String str4, List<String> list, String str5, String str6, String str7) {
        l.e(TtmlNode.ATTR_ID, str);
        l.e("title", str2);
        l.e("artistId", str3);
        l.e("artistName", str4);
        l.e("trackIds", list);
        l.e("paletteKey", str5);
        l.e("artStyle", str6);
        return new Album(str, str2, str3, str4, list, str5, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Album)) {
            return false;
        }
        Album album = (Album) obj;
        return l.a(this.id, album.id) && l.a(this.title, album.title) && l.a(this.artistId, album.artistId) && l.a(this.artistName, album.artistName) && l.a(this.trackIds, album.trackIds) && l.a(this.paletteKey, album.paletteKey) && l.a(this.artStyle, album.artStyle) && l.a(this.artworkUrl, album.artworkUrl);
    }

    public final String getArtStyle() {
        return this.artStyle;
    }

    public final String getArtistId() {
        return this.artistId;
    }

    public final String getArtistName() {
        return this.artistName;
    }

    public final String getArtworkUrl() {
        return this.artworkUrl;
    }

    public final String getId() {
        return this.id;
    }

    public final String getPaletteKey() {
        return this.paletteKey;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<String> getTrackIds() {
        return this.trackIds;
    }

    public int hashCode() {
        int iB = j.b(j.b(j.c(this.trackIds, j.b(j.b(j.b(this.id.hashCode() * 31, 31, this.title), 31, this.artistId), 31, this.artistName), 31), 31, this.paletteKey), 31, this.artStyle);
        String str = this.artworkUrl;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.id;
        String str2 = this.title;
        String str3 = this.artistId;
        String str4 = this.artistName;
        List<String> list = this.trackIds;
        String str5 = this.paletteKey;
        String str6 = this.artStyle;
        String str7 = this.artworkUrl;
        StringBuilder sbQ = j.q("Album(id=", str, ", title=", str2, ", artistId=");
        a.l(sbQ, str3, ", artistName=", str4, ", trackIds=");
        sbQ.append(list);
        sbQ.append(", paletteKey=");
        sbQ.append(str5);
        sbQ.append(", artStyle=");
        sbQ.append(str6);
        sbQ.append(", artworkUrl=");
        sbQ.append(str7);
        sbQ.append(")");
        return sbQ.toString();
    }
}
