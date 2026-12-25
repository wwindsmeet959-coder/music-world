package com.ar.music.app.data.remote;

import B.j;
import E2.l;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class BrowseCard {
    public static final int $stable = 8;
    private final String artistLine;
    private final List<String> artists;
    private final String artworkUrl;
    private final String browseId;
    private final boolean explicit;
    private final String kind;
    private final String label;
    private final String title;
    private final Integer year;

    public BrowseCard(String str, String str2, String str3, String str4, String str5, List<String> list, Integer num, String str6, boolean z3) {
        l.e("kind", str);
        l.e("browseId", str2);
        l.e("title", str3);
        l.e("label", str4);
        l.e("artistLine", str5);
        l.e("artists", list);
        this.kind = str;
        this.browseId = str2;
        this.title = str3;
        this.label = str4;
        this.artistLine = str5;
        this.artists = list;
        this.year = num;
        this.artworkUrl = str6;
        this.explicit = z3;
    }

    public final String component1() {
        return this.kind;
    }

    public final String component2() {
        return this.browseId;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.label;
    }

    public final String component5() {
        return this.artistLine;
    }

    public final List<String> component6() {
        return this.artists;
    }

    public final Integer component7() {
        return this.year;
    }

    public final String component8() {
        return this.artworkUrl;
    }

    public final boolean component9() {
        return this.explicit;
    }

    public final BrowseCard copy(String str, String str2, String str3, String str4, String str5, List<String> list, Integer num, String str6, boolean z3) {
        l.e("kind", str);
        l.e("browseId", str2);
        l.e("title", str3);
        l.e("label", str4);
        l.e("artistLine", str5);
        l.e("artists", list);
        return new BrowseCard(str, str2, str3, str4, str5, list, num, str6, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BrowseCard)) {
            return false;
        }
        BrowseCard browseCard = (BrowseCard) obj;
        return l.a(this.kind, browseCard.kind) && l.a(this.browseId, browseCard.browseId) && l.a(this.title, browseCard.title) && l.a(this.label, browseCard.label) && l.a(this.artistLine, browseCard.artistLine) && l.a(this.artists, browseCard.artists) && l.a(this.year, browseCard.year) && l.a(this.artworkUrl, browseCard.artworkUrl) && this.explicit == browseCard.explicit;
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

    public final String getBrowseId() {
        return this.browseId;
    }

    public final boolean getExplicit() {
        return this.explicit;
    }

    public final String getKind() {
        return this.kind;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getYear() {
        return this.year;
    }

    public int hashCode() {
        int iC = j.c(this.artists, j.b(j.b(j.b(j.b(this.kind.hashCode() * 31, 31, this.browseId), 31, this.title), 31, this.label), 31, this.artistLine), 31);
        Integer num = this.year;
        int iHashCode = (iC + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.artworkUrl;
        return Boolean.hashCode(this.explicit) + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.kind;
        String str2 = this.browseId;
        String str3 = this.title;
        String str4 = this.label;
        String str5 = this.artistLine;
        List<String> list = this.artists;
        Integer num = this.year;
        String str6 = this.artworkUrl;
        boolean z3 = this.explicit;
        StringBuilder sbQ = j.q("BrowseCard(kind=", str, ", browseId=", str2, ", title=");
        p046m0.a.l(sbQ, str3, ", label=", str4, ", artistLine=");
        sbQ.append(str5);
        sbQ.append(", artists=");
        sbQ.append(list);
        sbQ.append(", year=");
        sbQ.append(num);
        sbQ.append(", artworkUrl=");
        sbQ.append(str6);
        sbQ.append(", explicit=");
        sbQ.append(z3);
        sbQ.append(")");
        return sbQ.toString();
    }
}
