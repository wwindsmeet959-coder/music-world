package com.ar.music.app.data.remote;

import B.j;
import E2.l;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class HeaderInfo {
    public static final int $stable = 8;
    private final String artistLine;
    private final List<String> artists;
    private final String artworkUrl;
    private final String subtitle;
    private final String title;
    private final Integer year;

    public HeaderInfo(String str, String str2, String str3, List<String> list, Integer num, String str4) {
        l.e("title", str);
        l.e("subtitle", str2);
        l.e("artistLine", str3);
        l.e("artists", list);
        this.title = str;
        this.subtitle = str2;
        this.artistLine = str3;
        this.artists = list;
        this.year = num;
        this.artworkUrl = str4;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: com.ar.music.app.data.remote.HeaderInfo */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HeaderInfo copy$default(HeaderInfo headerInfo, String str, String str2, String str3, List list, Integer num, String str4, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = headerInfo.title;
        }
        if ((i4 & 2) != 0) {
            str2 = headerInfo.subtitle;
        }
        String str5 = str2;
        if ((i4 & 4) != 0) {
            str3 = headerInfo.artistLine;
        }
        String str6 = str3;
        if ((i4 & 8) != 0) {
            list = headerInfo.artists;
        }
        List list2 = list;
        if ((i4 & 16) != 0) {
            num = headerInfo.year;
        }
        Integer num2 = num;
        if ((i4 & 32) != 0) {
            str4 = headerInfo.artworkUrl;
        }
        return headerInfo.copy(str, str5, str6, list2, num2, str4);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.subtitle;
    }

    public final String component3() {
        return this.artistLine;
    }

    public final List<String> component4() {
        return this.artists;
    }

    public final Integer component5() {
        return this.year;
    }

    public final String component6() {
        return this.artworkUrl;
    }

    public final HeaderInfo copy(String str, String str2, String str3, List<String> list, Integer num, String str4) {
        l.e("title", str);
        l.e("subtitle", str2);
        l.e("artistLine", str3);
        l.e("artists", list);
        return new HeaderInfo(str, str2, str3, list, num, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeaderInfo)) {
            return false;
        }
        HeaderInfo headerInfo = (HeaderInfo) obj;
        return l.a(this.title, headerInfo.title) && l.a(this.subtitle, headerInfo.subtitle) && l.a(this.artistLine, headerInfo.artistLine) && l.a(this.artists, headerInfo.artists) && l.a(this.year, headerInfo.year) && l.a(this.artworkUrl, headerInfo.artworkUrl);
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

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getYear() {
        return this.year;
    }

    public int hashCode() {
        int iC = j.c(this.artists, j.b(j.b(this.title.hashCode() * 31, 31, this.subtitle), 31, this.artistLine), 31);
        Integer num = this.year;
        int iHashCode = (iC + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.artworkUrl;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.artistLine;
        List<String> list = this.artists;
        Integer num = this.year;
        String str4 = this.artworkUrl;
        StringBuilder sbQ = j.q("HeaderInfo(title=", str, ", subtitle=", str2, ", artistLine=");
        sbQ.append(str3);
        sbQ.append(", artists=");
        sbQ.append(list);
        sbQ.append(", year=");
        sbQ.append(num);
        sbQ.append(", artworkUrl=");
        sbQ.append(str4);
        sbQ.append(")");
        return sbQ.toString();
    }
}
