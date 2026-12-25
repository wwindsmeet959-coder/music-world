package com.ar.music.app.data.remote;

import B.j;
import E2.l;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class CollectionPage {
    public static final int $stable = 8;
    private final String browseId;
    private final HeaderInfo header;
    private final List<Shelf> shelves;
    private final List<RawTrack> tracks;

    public CollectionPage(String str, HeaderInfo headerInfo, List<Shelf> list, List<RawTrack> list2) {
        l.e("browseId", str);
        l.e("shelves", list);
        l.e("tracks", list2);
        this.browseId = str;
        this.header = headerInfo;
        this.shelves = list;
        this.tracks = list2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.ar.music.app.data.remote.CollectionPage */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CollectionPage copy$default(CollectionPage collectionPage, String str, HeaderInfo headerInfo, List list, List list2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = collectionPage.browseId;
        }
        if ((i4 & 2) != 0) {
            headerInfo = collectionPage.header;
        }
        if ((i4 & 4) != 0) {
            list = collectionPage.shelves;
        }
        if ((i4 & 8) != 0) {
            list2 = collectionPage.tracks;
        }
        return collectionPage.copy(str, headerInfo, list, list2);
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
        return this.tracks;
    }

    public final CollectionPage copy(String str, HeaderInfo headerInfo, List<Shelf> list, List<RawTrack> list2) {
        l.e("browseId", str);
        l.e("shelves", list);
        l.e("tracks", list2);
        return new CollectionPage(str, headerInfo, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectionPage)) {
            return false;
        }
        CollectionPage collectionPage = (CollectionPage) obj;
        return l.a(this.browseId, collectionPage.browseId) && l.a(this.header, collectionPage.header) && l.a(this.shelves, collectionPage.shelves) && l.a(this.tracks, collectionPage.tracks);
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

    public final List<RawTrack> getTracks() {
        return this.tracks;
    }

    public int hashCode() {
        int iHashCode = this.browseId.hashCode() * 31;
        HeaderInfo headerInfo = this.header;
        return this.tracks.hashCode() + j.c(this.shelves, (iHashCode + (headerInfo == null ? 0 : headerInfo.hashCode())) * 31, 31);
    }

    public String toString() {
        return "CollectionPage(browseId=" + this.browseId + ", header=" + this.header + ", shelves=" + this.shelves + ", tracks=" + this.tracks + ")";
    }
}
