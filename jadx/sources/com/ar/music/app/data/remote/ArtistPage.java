package com.ar.music.app.data.remote;

import B.j;
import E2.l;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ArtistPage {
    public static final int $stable = 8;
    private final List<BrowseCard> albums;
    private final String browseId;
    private final HeaderInfo header;
    private final List<Shelf> shelves;
    private final List<RawTrack> topSongs;

    public ArtistPage(String str, HeaderInfo headerInfo, List<Shelf> list, List<RawTrack> list2, List<BrowseCard> list3) {
        l.e("browseId", str);
        l.e("shelves", list);
        l.e("topSongs", list2);
        l.e("albums", list3);
        this.browseId = str;
        this.header = headerInfo;
        this.shelves = list;
        this.topSongs = list2;
        this.albums = list3;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.ar.music.app.data.remote.ArtistPage */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ArtistPage copy$default(ArtistPage artistPage, String str, HeaderInfo headerInfo, List list, List list2, List list3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = artistPage.browseId;
        }
        if ((i4 & 2) != 0) {
            headerInfo = artistPage.header;
        }
        HeaderInfo headerInfo2 = headerInfo;
        if ((i4 & 4) != 0) {
            list = artistPage.shelves;
        }
        List list4 = list;
        if ((i4 & 8) != 0) {
            list2 = artistPage.topSongs;
        }
        List list5 = list2;
        if ((i4 & 16) != 0) {
            list3 = artistPage.albums;
        }
        return artistPage.copy(str, headerInfo2, list4, list5, list3);
    }

    public final String component1() {
        return this.browseId;
    }

    public final HeaderInfo component2() {
        return this.header;
    }

    public final List<Shelf> component3() {
        return this.shelves;
    }

    public final List<RawTrack> component4() {
        return this.topSongs;
    }

    public final List<BrowseCard> component5() {
        return this.albums;
    }

    public final ArtistPage copy(String str, HeaderInfo headerInfo, List<Shelf> list, List<RawTrack> list2, List<BrowseCard> list3) {
        l.e("browseId", str);
        l.e("shelves", list);
        l.e("topSongs", list2);
        l.e("albums", list3);
        return new ArtistPage(str, headerInfo, list, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ArtistPage)) {
            return false;
        }
        ArtistPage artistPage = (ArtistPage) obj;
        return l.a(this.browseId, artistPage.browseId) && l.a(this.header, artistPage.header) && l.a(this.shelves, artistPage.shelves) && l.a(this.topSongs, artistPage.topSongs) && l.a(this.albums, artistPage.albums);
    }

    public final List<BrowseCard> getAlbums() {
        return this.albums;
    }

    public final String getBrowseId() {
        return this.browseId;
    }

    public final HeaderInfo getHeader() {
        return this.header;
    }

    public final List<Shelf> getShelves() {
        return this.shelves;
    }

    public final List<RawTrack> getTopSongs() {
        return this.topSongs;
    }

    public int hashCode() {
        int iHashCode = this.browseId.hashCode() * 31;
        HeaderInfo headerInfo = this.header;
        return this.albums.hashCode() + j.c(this.topSongs, j.c(this.shelves, (iHashCode + (headerInfo == null ? 0 : headerInfo.hashCode())) * 31, 31), 31);
    }

    public String toString() {
        return "ArtistPage(browseId=" + this.browseId + ", header=" + this.header + ", shelves=" + this.shelves + ", topSongs=" + this.topSongs + ", albums=" + this.albums + ")";
    }
}
