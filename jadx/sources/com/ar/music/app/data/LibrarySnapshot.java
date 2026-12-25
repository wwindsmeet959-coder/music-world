package com.ar.music.app.data;

import B.j;
import E2.g;
import E2.l;
import c3.b;
import d3.C0568c;
import d3.W;
import d3.a0;
import f3.r;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p067r2.t;

/* JADX INFO: loaded from: classes.dex */
public final class LibrarySnapshot {
    private static final KSerializer[] $childSerializers;
    private final List<String> followedArtistIds;
    private final List<String> likedTrackIds;
    private final List<String> recentSearches;
    private final List<String> recentlyPlayedIds;
    private final List<String> savedAlbumIds;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private Companion() {
        }

        public final KSerializer serializer() {
            return LibrarySnapshot$$serializer.INSTANCE;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:2) call: com.ar.music.app.data.LibrarySnapshot.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ Companion(g gVar) {
            this();
        }
    }

    static {
        a0 a0Var = a0.f7609a;
        $childSerializers = new KSerializer[]{new C0568c(a0Var), new C0568c(a0Var), new C0568c(a0Var), new C0568c(a0Var), new C0568c(a0Var)};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public LibrarySnapshot() {
        this((List) null, (List) null, (List) null, (List) null, (List) null, 31, (g) null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.ar.music.app.data.LibrarySnapshot */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LibrarySnapshot copy$default(LibrarySnapshot librarySnapshot, List list, List list2, List list3, List list4, List list5, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            list = librarySnapshot.likedTrackIds;
        }
        if ((i4 & 2) != 0) {
            list2 = librarySnapshot.savedAlbumIds;
        }
        List list6 = list2;
        if ((i4 & 4) != 0) {
            list3 = librarySnapshot.followedArtistIds;
        }
        List list7 = list3;
        if ((i4 & 8) != 0) {
            list4 = librarySnapshot.recentlyPlayedIds;
        }
        List list8 = list4;
        if ((i4 & 16) != 0) {
            list5 = librarySnapshot.recentSearches;
        }
        return librarySnapshot.copy(list, list6, list7, list8, list5);
    }

    public static final /* synthetic */ void write$Self$app_release(LibrarySnapshot librarySnapshot, b bVar, SerialDescriptor serialDescriptor) {
        KSerializer[] kSerializerArr = $childSerializers;
        boolean zO = bVar.o(serialDescriptor);
        t tVar = t.f10570d;
        if (zO || !l.a(librarySnapshot.likedTrackIds, tVar)) {
            ((r) bVar).x(serialDescriptor, 0, kSerializerArr[0], librarySnapshot.likedTrackIds);
        }
        if (bVar.o(serialDescriptor) || !l.a(librarySnapshot.savedAlbumIds, tVar)) {
            ((r) bVar).x(serialDescriptor, 1, kSerializerArr[1], librarySnapshot.savedAlbumIds);
        }
        if (bVar.o(serialDescriptor) || !l.a(librarySnapshot.followedArtistIds, tVar)) {
            ((r) bVar).x(serialDescriptor, 2, kSerializerArr[2], librarySnapshot.followedArtistIds);
        }
        if (bVar.o(serialDescriptor) || !l.a(librarySnapshot.recentlyPlayedIds, tVar)) {
            ((r) bVar).x(serialDescriptor, 3, kSerializerArr[3], librarySnapshot.recentlyPlayedIds);
        }
        if (!bVar.o(serialDescriptor) && l.a(librarySnapshot.recentSearches, tVar)) {
            return;
        }
        ((r) bVar).x(serialDescriptor, 4, kSerializerArr[4], librarySnapshot.recentSearches);
    }

    public final List<String> component1() {
        return this.likedTrackIds;
    }

    public final List<String> component2() {
        return this.savedAlbumIds;
    }

    public final List<String> component3() {
        return this.followedArtistIds;
    }

    public final List<String> component4() {
        return this.recentlyPlayedIds;
    }

    public final List<String> component5() {
        return this.recentSearches;
    }

    public final LibrarySnapshot copy(List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5) {
        l.e("likedTrackIds", list);
        l.e("savedAlbumIds", list2);
        l.e("followedArtistIds", list3);
        l.e("recentlyPlayedIds", list4);
        l.e("recentSearches", list5);
        return new LibrarySnapshot(list, list2, list3, list4, list5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LibrarySnapshot)) {
            return false;
        }
        LibrarySnapshot librarySnapshot = (LibrarySnapshot) obj;
        return l.a(this.likedTrackIds, librarySnapshot.likedTrackIds) && l.a(this.savedAlbumIds, librarySnapshot.savedAlbumIds) && l.a(this.followedArtistIds, librarySnapshot.followedArtistIds) && l.a(this.recentlyPlayedIds, librarySnapshot.recentlyPlayedIds) && l.a(this.recentSearches, librarySnapshot.recentSearches);
    }

    public final List<String> getFollowedArtistIds() {
        return this.followedArtistIds;
    }

    public final List<String> getLikedTrackIds() {
        return this.likedTrackIds;
    }

    public final List<String> getRecentSearches() {
        return this.recentSearches;
    }

    public final List<String> getRecentlyPlayedIds() {
        return this.recentlyPlayedIds;
    }

    public final List<String> getSavedAlbumIds() {
        return this.savedAlbumIds;
    }

    public int hashCode() {
        return this.recentSearches.hashCode() + j.c(this.recentlyPlayedIds, j.c(this.followedArtistIds, j.c(this.savedAlbumIds, this.likedTrackIds.hashCode() * 31, 31), 31), 31);
    }

    public String toString() {
        return "LibrarySnapshot(likedTrackIds=" + this.likedTrackIds + ", savedAlbumIds=" + this.savedAlbumIds + ", followedArtistIds=" + this.followedArtistIds + ", recentlyPlayedIds=" + this.recentlyPlayedIds + ", recentSearches=" + this.recentSearches + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ LibrarySnapshot(int i4, List list, List list2, List list3, List list4, List list5, W w3) {
        int i5 = i4 & 1;
        t tVar = t.f10570d;
        if (i5 == 0) {
            this.likedTrackIds = tVar;
        } else {
            this.likedTrackIds = list;
        }
        if ((i4 & 2) == 0) {
            this.savedAlbumIds = tVar;
        } else {
            this.savedAlbumIds = list2;
        }
        if ((i4 & 4) == 0) {
            this.followedArtistIds = tVar;
        } else {
            this.followedArtistIds = list3;
        }
        if ((i4 & 8) == 0) {
            this.recentlyPlayedIds = tVar;
        } else {
            this.recentlyPlayedIds = list4;
        }
        if ((i4 & 16) == 0) {
            this.recentSearches = tVar;
        } else {
            this.recentSearches = list5;
        }
    }

    public LibrarySnapshot(List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5) {
        l.e("likedTrackIds", list);
        l.e("savedAlbumIds", list2);
        l.e("followedArtistIds", list3);
        l.e("recentlyPlayedIds", list4);
        l.e("recentSearches", list5);
        this.likedTrackIds = list;
        this.savedAlbumIds = list2;
        this.followedArtistIds = list3;
        this.recentlyPlayedIds = list4;
        this.recentSearches = list5;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LibrarySnapshot(List list, List list2, List list3, List list4, List list5, int i4, g gVar) {
        int i5 = i4 & 1;
        t tVar = t.f10570d;
        this(i5 != 0 ? tVar : list, (i4 & 2) != 0 ? tVar : list2, (i4 & 4) != 0 ? tVar : list3, (i4 & 8) != 0 ? tVar : list4, (i4 & 16) != 0 ? tVar : list5);
    }
}
