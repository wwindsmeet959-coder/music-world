package com.ar.music.app.data;

import E2.g;
import E2.l;
import c3.b;
import d3.C0568c;
import d3.W;
import d3.a0;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes.dex */
public final class ImportedLibrary {
    private static final KSerializer[] $childSerializers;
    private final List<String> followedArtistIds;
    private final List<String> likedTrackIds;
    private final List<String> recentSearches;
    private final List<String> recentlyPlayedIds;
    private final List<String> savedAlbumIds;
    private final List<ImportedPlaylist> userPlaylists;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private Companion() {
        }

        public final KSerializer serializer() {
            return ImportedLibrary$$serializer.INSTANCE;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:2) call: com.ar.music.app.data.ImportedLibrary.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ Companion(g gVar) {
            this();
        }
    }

    static {
        a0 a0Var = a0.f7609a;
        $childSerializers = new KSerializer[]{new C0568c(a0Var), new C0568c(a0Var), new C0568c(a0Var), new C0568c(a0Var), new C0568c(a0Var), new C0568c(ImportedPlaylist$$serializer.INSTANCE)};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ImportedLibrary() {
        this((List) null, (List) null, (List) null, (List) null, (List) null, (List) null, 63, (g) null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: com.ar.music.app.data.ImportedLibrary */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImportedLibrary copy$default(ImportedLibrary importedLibrary, List list, List list2, List list3, List list4, List list5, List list6, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            list = importedLibrary.likedTrackIds;
        }
        if ((i4 & 2) != 0) {
            list2 = importedLibrary.savedAlbumIds;
        }
        List list7 = list2;
        if ((i4 & 4) != 0) {
            list3 = importedLibrary.followedArtistIds;
        }
        List list8 = list3;
        if ((i4 & 8) != 0) {
            list4 = importedLibrary.recentlyPlayedIds;
        }
        List list9 = list4;
        if ((i4 & 16) != 0) {
            list5 = importedLibrary.recentSearches;
        }
        List list10 = list5;
        if ((i4 & 32) != 0) {
            list6 = importedLibrary.userPlaylists;
        }
        return importedLibrary.copy(list, list7, list8, list9, list10, list6);
    }

    public static final /* synthetic */ void write$Self$app_release(ImportedLibrary importedLibrary, b bVar, SerialDescriptor serialDescriptor) {
        KSerializer[] kSerializerArr = $childSerializers;
        if (bVar.o(serialDescriptor) || importedLibrary.likedTrackIds != null) {
            bVar.q(serialDescriptor, 0, kSerializerArr[0], importedLibrary.likedTrackIds);
        }
        if (bVar.o(serialDescriptor) || importedLibrary.savedAlbumIds != null) {
            bVar.q(serialDescriptor, 1, kSerializerArr[1], importedLibrary.savedAlbumIds);
        }
        if (bVar.o(serialDescriptor) || importedLibrary.followedArtistIds != null) {
            bVar.q(serialDescriptor, 2, kSerializerArr[2], importedLibrary.followedArtistIds);
        }
        if (bVar.o(serialDescriptor) || importedLibrary.recentlyPlayedIds != null) {
            bVar.q(serialDescriptor, 3, kSerializerArr[3], importedLibrary.recentlyPlayedIds);
        }
        if (bVar.o(serialDescriptor) || importedLibrary.recentSearches != null) {
            bVar.q(serialDescriptor, 4, kSerializerArr[4], importedLibrary.recentSearches);
        }
        if (!bVar.o(serialDescriptor) && importedLibrary.userPlaylists == null) {
            return;
        }
        bVar.q(serialDescriptor, 5, kSerializerArr[5], importedLibrary.userPlaylists);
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

    public final List<ImportedPlaylist> component6() {
        return this.userPlaylists;
    }

    public final ImportedLibrary copy(List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, List<ImportedPlaylist> list6) {
        return new ImportedLibrary(list, list2, list3, list4, list5, list6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImportedLibrary)) {
            return false;
        }
        ImportedLibrary importedLibrary = (ImportedLibrary) obj;
        return l.a(this.likedTrackIds, importedLibrary.likedTrackIds) && l.a(this.savedAlbumIds, importedLibrary.savedAlbumIds) && l.a(this.followedArtistIds, importedLibrary.followedArtistIds) && l.a(this.recentlyPlayedIds, importedLibrary.recentlyPlayedIds) && l.a(this.recentSearches, importedLibrary.recentSearches) && l.a(this.userPlaylists, importedLibrary.userPlaylists);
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

    public final List<ImportedPlaylist> getUserPlaylists() {
        return this.userPlaylists;
    }

    public int hashCode() {
        List<String> list = this.likedTrackIds;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.savedAlbumIds;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.followedArtistIds;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.recentlyPlayedIds;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<String> list5 = this.recentSearches;
        int iHashCode5 = (iHashCode4 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<ImportedPlaylist> list6 = this.userPlaylists;
        return iHashCode5 + (list6 != null ? list6.hashCode() : 0);
    }

    public String toString() {
        return "ImportedLibrary(likedTrackIds=" + this.likedTrackIds + ", savedAlbumIds=" + this.savedAlbumIds + ", followedArtistIds=" + this.followedArtistIds + ", recentlyPlayedIds=" + this.recentlyPlayedIds + ", recentSearches=" + this.recentSearches + ", userPlaylists=" + this.userPlaylists + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ ImportedLibrary(int i4, List list, List list2, List list3, List list4, List list5, List list6, W w3) {
        if ((i4 & 1) == 0) {
            this.likedTrackIds = null;
        } else {
            this.likedTrackIds = list;
        }
        if ((i4 & 2) == 0) {
            this.savedAlbumIds = null;
        } else {
            this.savedAlbumIds = list2;
        }
        if ((i4 & 4) == 0) {
            this.followedArtistIds = null;
        } else {
            this.followedArtistIds = list3;
        }
        if ((i4 & 8) == 0) {
            this.recentlyPlayedIds = null;
        } else {
            this.recentlyPlayedIds = list4;
        }
        if ((i4 & 16) == 0) {
            this.recentSearches = null;
        } else {
            this.recentSearches = list5;
        }
        if ((i4 & 32) == 0) {
            this.userPlaylists = null;
        } else {
            this.userPlaylists = list6;
        }
    }

    public ImportedLibrary(List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, List<ImportedPlaylist> list6) {
        this.likedTrackIds = list;
        this.savedAlbumIds = list2;
        this.followedArtistIds = list3;
        this.recentlyPlayedIds = list4;
        this.recentSearches = list5;
        this.userPlaylists = list6;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0031: CONSTRUCTOR 
      (wrap java.util.List:?: TERNARY null = ((wrap int:0x0000: ARITH (r12v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (null java.util.List) : (r6v0 java.util.List))
      (wrap java.util.List:?: TERNARY null = ((wrap int:0x0008: ARITH (r12v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null java.util.List) : (r7v0 java.util.List))
      (wrap java.util.List:?: TERNARY null = ((wrap int:0x000f: ARITH (r12v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null java.util.List) : (r8v0 java.util.List))
      (wrap java.util.List:?: TERNARY null = ((wrap int:0x0016: ARITH (r12v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (null java.util.List) : (r9v0 java.util.List))
      (wrap java.util.List:?: TERNARY null = ((wrap int:0x001d: ARITH (r12v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (null java.util.List) : (r10v0 java.util.List))
      (wrap java.util.List:?: TERNARY null = ((wrap int:0x0024: ARITH (r12v0 int) & (32 int) A[WRAPPED]) != (0 int)) ? (null java.util.List) : (r11v0 java.util.List))
     A[MD:(java.util.List<java.lang.String>, java.util.List<java.lang.String>, java.util.List<java.lang.String>, java.util.List<java.lang.String>, java.util.List<java.lang.String>, java.util.List<com.ar.music.app.data.ImportedPlaylist>):void (m)] (LINE:10) call: com.ar.music.app.data.ImportedLibrary.<init>(java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List):void type: THIS */
    public /* synthetic */ ImportedLibrary(List list, List list2, List list3, List list4, List list5, List list6, int i4, g gVar) {
        this((i4 & 1) != 0 ? null : list, (i4 & 2) != 0 ? null : list2, (i4 & 4) != 0 ? null : list3, (i4 & 8) != 0 ? null : list4, (i4 & 16) != 0 ? null : list5, (i4 & 32) != 0 ? null : list6);
    }
}
