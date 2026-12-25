package com.ar.music.app.data;

import B.j;
import E2.g;
import E2.l;
import c3.b;
import d3.C0568c;
import d3.M;
import d3.W;
import d3.a0;
import f3.r;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes.dex */
public final class ExportLibraryLists {
    private static final KSerializer[] $childSerializers;
    private final List<String> downloadedTrackIds;
    private final List<String> followedArtistIds;
    private final List<String> likedTrackIds;
    private final List<String> recentSearches;
    private final List<String> recentlyPlayedIds;
    private final List<String> savedAlbumIds;
    private final List<UserPlaylist> userPlaylists;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private Companion() {
        }

        public final KSerializer serializer() {
            return ExportLibraryLists$$serializer.INSTANCE;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:2) call: com.ar.music.app.data.ExportLibraryLists.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ Companion(g gVar) {
            this();
        }
    }

    static {
        a0 a0Var = a0.f7609a;
        $childSerializers = new KSerializer[]{new C0568c(a0Var), new C0568c(a0Var), new C0568c(a0Var), new C0568c(a0Var), new C0568c(UserPlaylist$$serializer.INSTANCE), new C0568c(a0Var), new C0568c(a0Var)};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ ExportLibraryLists(int i4, List list, List list2, List list3, List list4, List list5, List list6, List list7, W w3) {
        if (127 != (i4 & 127)) {
            M.e(i4, 127, ExportLibraryLists$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.likedTrackIds = list;
        this.savedAlbumIds = list2;
        this.followedArtistIds = list3;
        this.downloadedTrackIds = list4;
        this.userPlaylists = list5;
        this.recentlyPlayedIds = list6;
        this.recentSearches = list7;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: com.ar.music.app.data.ExportLibraryLists */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExportLibraryLists copy$default(ExportLibraryLists exportLibraryLists, List list, List list2, List list3, List list4, List list5, List list6, List list7, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            list = exportLibraryLists.likedTrackIds;
        }
        if ((i4 & 2) != 0) {
            list2 = exportLibraryLists.savedAlbumIds;
        }
        List list8 = list2;
        if ((i4 & 4) != 0) {
            list3 = exportLibraryLists.followedArtistIds;
        }
        List list9 = list3;
        if ((i4 & 8) != 0) {
            list4 = exportLibraryLists.downloadedTrackIds;
        }
        List list10 = list4;
        if ((i4 & 16) != 0) {
            list5 = exportLibraryLists.userPlaylists;
        }
        List list11 = list5;
        if ((i4 & 32) != 0) {
            list6 = exportLibraryLists.recentlyPlayedIds;
        }
        List list12 = list6;
        if ((i4 & 64) != 0) {
            list7 = exportLibraryLists.recentSearches;
        }
        return exportLibraryLists.copy(list, list8, list9, list10, list11, list12, list7);
    }

    public static final /* synthetic */ void write$Self$app_release(ExportLibraryLists exportLibraryLists, b bVar, SerialDescriptor serialDescriptor) {
        KSerializer[] kSerializerArr = $childSerializers;
        r rVar = (r) bVar;
        rVar.x(serialDescriptor, 0, kSerializerArr[0], exportLibraryLists.likedTrackIds);
        rVar.x(serialDescriptor, 1, kSerializerArr[1], exportLibraryLists.savedAlbumIds);
        rVar.x(serialDescriptor, 2, kSerializerArr[2], exportLibraryLists.followedArtistIds);
        rVar.x(serialDescriptor, 3, kSerializerArr[3], exportLibraryLists.downloadedTrackIds);
        rVar.x(serialDescriptor, 4, kSerializerArr[4], exportLibraryLists.userPlaylists);
        rVar.x(serialDescriptor, 5, kSerializerArr[5], exportLibraryLists.recentlyPlayedIds);
        rVar.x(serialDescriptor, 6, kSerializerArr[6], exportLibraryLists.recentSearches);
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
        return this.downloadedTrackIds;
    }

    public final List<UserPlaylist> component5() {
        return this.userPlaylists;
    }

    public final List<String> component6() {
        return this.recentlyPlayedIds;
    }

    public final List<String> component7() {
        return this.recentSearches;
    }

    public final ExportLibraryLists copy(List<String> list, List<String> list2, List<String> list3, List<String> list4, List<UserPlaylist> list5, List<String> list6, List<String> list7) {
        l.e("likedTrackIds", list);
        l.e("savedAlbumIds", list2);
        l.e("followedArtistIds", list3);
        l.e("downloadedTrackIds", list4);
        l.e("userPlaylists", list5);
        l.e("recentlyPlayedIds", list6);
        l.e("recentSearches", list7);
        return new ExportLibraryLists(list, list2, list3, list4, list5, list6, list7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExportLibraryLists)) {
            return false;
        }
        ExportLibraryLists exportLibraryLists = (ExportLibraryLists) obj;
        return l.a(this.likedTrackIds, exportLibraryLists.likedTrackIds) && l.a(this.savedAlbumIds, exportLibraryLists.savedAlbumIds) && l.a(this.followedArtistIds, exportLibraryLists.followedArtistIds) && l.a(this.downloadedTrackIds, exportLibraryLists.downloadedTrackIds) && l.a(this.userPlaylists, exportLibraryLists.userPlaylists) && l.a(this.recentlyPlayedIds, exportLibraryLists.recentlyPlayedIds) && l.a(this.recentSearches, exportLibraryLists.recentSearches);
    }

    public final List<String> getDownloadedTrackIds() {
        return this.downloadedTrackIds;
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

    public final List<UserPlaylist> getUserPlaylists() {
        return this.userPlaylists;
    }

    public int hashCode() {
        return this.recentSearches.hashCode() + j.c(this.recentlyPlayedIds, j.c(this.userPlaylists, j.c(this.downloadedTrackIds, j.c(this.followedArtistIds, j.c(this.savedAlbumIds, this.likedTrackIds.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public String toString() {
        return "ExportLibraryLists(likedTrackIds=" + this.likedTrackIds + ", savedAlbumIds=" + this.savedAlbumIds + ", followedArtistIds=" + this.followedArtistIds + ", downloadedTrackIds=" + this.downloadedTrackIds + ", userPlaylists=" + this.userPlaylists + ", recentlyPlayedIds=" + this.recentlyPlayedIds + ", recentSearches=" + this.recentSearches + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ExportLibraryLists(List<String> list, List<String> list2, List<String> list3, List<String> list4, List<UserPlaylist> list5, List<String> list6, List<String> list7) {
        l.e("likedTrackIds", list);
        l.e("savedAlbumIds", list2);
        l.e("followedArtistIds", list3);
        l.e("downloadedTrackIds", list4);
        l.e("userPlaylists", list5);
        l.e("recentlyPlayedIds", list6);
        l.e("recentSearches", list7);
        this.likedTrackIds = list;
        this.savedAlbumIds = list2;
        this.followedArtistIds = list3;
        this.downloadedTrackIds = list4;
        this.userPlaylists = list5;
        this.recentlyPlayedIds = list6;
        this.recentSearches = list7;
    }
}
