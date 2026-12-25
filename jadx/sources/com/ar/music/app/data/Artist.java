package com.ar.music.app.data;

import B.j;
import E2.l;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Artist {
    public static final int $stable = 8;
    private final String artStyle;
    private final String artworkUrl;
    private final String id;
    private final String name;
    private final String paletteKey;
    private final List<String> trackIds;

    public Artist(String str, String str2, List<String> list, String str3, String str4, String str5) {
        l.e(TtmlNode.ATTR_ID, str);
        l.e("name", str2);
        l.e("trackIds", list);
        l.e("paletteKey", str4);
        l.e("artStyle", str5);
        this.id = str;
        this.name = str2;
        this.trackIds = list;
        this.artworkUrl = str3;
        this.paletteKey = str4;
        this.artStyle = str5;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: com.ar.music.app.data.Artist */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Artist copy$default(Artist artist, String str, String str2, List list, String str3, String str4, String str5, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = artist.id;
        }
        if ((i4 & 2) != 0) {
            str2 = artist.name;
        }
        String str6 = str2;
        if ((i4 & 4) != 0) {
            list = artist.trackIds;
        }
        List list2 = list;
        if ((i4 & 8) != 0) {
            str3 = artist.artworkUrl;
        }
        String str7 = str3;
        if ((i4 & 16) != 0) {
            str4 = artist.paletteKey;
        }
        String str8 = str4;
        if ((i4 & 32) != 0) {
            str5 = artist.artStyle;
        }
        return artist.copy(str, str6, list2, str7, str8, str5);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final List<String> component3() {
        return this.trackIds;
    }

    public final String component4() {
        return this.artworkUrl;
    }

    public final String component5() {
        return this.paletteKey;
    }

    public final String component6() {
        return this.artStyle;
    }

    public final Artist copy(String str, String str2, List<String> list, String str3, String str4, String str5) {
        l.e(TtmlNode.ATTR_ID, str);
        l.e("name", str2);
        l.e("trackIds", list);
        l.e("paletteKey", str4);
        l.e("artStyle", str5);
        return new Artist(str, str2, list, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Artist)) {
            return false;
        }
        Artist artist = (Artist) obj;
        return l.a(this.id, artist.id) && l.a(this.name, artist.name) && l.a(this.trackIds, artist.trackIds) && l.a(this.artworkUrl, artist.artworkUrl) && l.a(this.paletteKey, artist.paletteKey) && l.a(this.artStyle, artist.artStyle);
    }

    public final String getArtStyle() {
        return this.artStyle;
    }

    public final String getArtworkUrl() {
        return this.artworkUrl;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPaletteKey() {
        return this.paletteKey;
    }

    public final List<String> getTrackIds() {
        return this.trackIds;
    }

    public int hashCode() {
        int iC = j.c(this.trackIds, j.b(this.id.hashCode() * 31, 31, this.name), 31);
        String str = this.artworkUrl;
        return this.artStyle.hashCode() + j.b((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.paletteKey);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.name;
        List<String> list = this.trackIds;
        String str3 = this.artworkUrl;
        String str4 = this.paletteKey;
        String str5 = this.artStyle;
        StringBuilder sbQ = j.q("Artist(id=", str, ", name=", str2, ", trackIds=");
        sbQ.append(list);
        sbQ.append(", artworkUrl=");
        sbQ.append(str3);
        sbQ.append(", paletteKey=");
        sbQ.append(str4);
        sbQ.append(", artStyle=");
        sbQ.append(str5);
        sbQ.append(")");
        return sbQ.toString();
    }
}
