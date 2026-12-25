package com.ar.music.app.data;

import B.j;
import E2.g;
import E2.l;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.List;
import p046m0.a;
import p067r2.t;

/* JADX INFO: loaded from: classes.dex */
public final class UserProfile {
    public static final int $stable = 8;
    private final String avatarFile;
    private final String bio;
    private final long createdAt;
    private final String displayName;
    private final List<String> favoriteArtists;
    private final List<String> genres;
    private final String id;
    private final boolean isPrivate;
    private final String location;
    private final boolean showListeningHistory;
    private final boolean showProfilePicture;
    private final boolean showRecentlyPlayed;
    private final String themeKey;
    private final long updatedAt;
    private final String username;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public UserProfile(String str, String str2, String str3, String str4, String str5, String str6, String str7, List<String> list, List<String> list2, boolean z3, boolean z4, boolean z5, boolean z6, long j4, long j5) {
        l.e(TtmlNode.ATTR_ID, str);
        l.e("username", str2);
        l.e("displayName", str3);
        l.e("bio", str4);
        l.e("location", str5);
        l.e("themeKey", str7);
        l.e("genres", list);
        l.e("favoriteArtists", list2);
        this.id = str;
        this.username = str2;
        this.displayName = str3;
        this.bio = str4;
        this.location = str5;
        this.avatarFile = str6;
        this.themeKey = str7;
        this.genres = list;
        this.favoriteArtists = list2;
        this.isPrivate = z3;
        this.showListeningHistory = z4;
        this.showRecentlyPlayed = z5;
        this.showProfilePicture = z6;
        this.createdAt = j4;
        this.updatedAt = j5;
    }

    public final String component1() {
        return this.id;
    }

    public final boolean component10() {
        return this.isPrivate;
    }

    public final boolean component11() {
        return this.showListeningHistory;
    }

    public final boolean component12() {
        return this.showRecentlyPlayed;
    }

    public final boolean component13() {
        return this.showProfilePicture;
    }

    public final long component14() {
        return this.createdAt;
    }

    public final long component15() {
        return this.updatedAt;
    }

    public final String component2() {
        return this.username;
    }

    public final String component3() {
        return this.displayName;
    }

    public final String component4() {
        return this.bio;
    }

    public final String component5() {
        return this.location;
    }

    public final String component6() {
        return this.avatarFile;
    }

    public final String component7() {
        return this.themeKey;
    }

    public final List<String> component8() {
        return this.genres;
    }

    public final List<String> component9() {
        return this.favoriteArtists;
    }

    public final UserProfile copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, List<String> list, List<String> list2, boolean z3, boolean z4, boolean z5, boolean z6, long j4, long j5) {
        l.e(TtmlNode.ATTR_ID, str);
        l.e("username", str2);
        l.e("displayName", str3);
        l.e("bio", str4);
        l.e("location", str5);
        l.e("themeKey", str7);
        l.e("genres", list);
        l.e("favoriteArtists", list2);
        return new UserProfile(str, str2, str3, str4, str5, str6, str7, list, list2, z3, z4, z5, z6, j4, j5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserProfile)) {
            return false;
        }
        UserProfile userProfile = (UserProfile) obj;
        return l.a(this.id, userProfile.id) && l.a(this.username, userProfile.username) && l.a(this.displayName, userProfile.displayName) && l.a(this.bio, userProfile.bio) && l.a(this.location, userProfile.location) && l.a(this.avatarFile, userProfile.avatarFile) && l.a(this.themeKey, userProfile.themeKey) && l.a(this.genres, userProfile.genres) && l.a(this.favoriteArtists, userProfile.favoriteArtists) && this.isPrivate == userProfile.isPrivate && this.showListeningHistory == userProfile.showListeningHistory && this.showRecentlyPlayed == userProfile.showRecentlyPlayed && this.showProfilePicture == userProfile.showProfilePicture && this.createdAt == userProfile.createdAt && this.updatedAt == userProfile.updatedAt;
    }

    public final String getAvatarFile() {
        return this.avatarFile;
    }

    public final String getBio() {
        return this.bio;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final List<String> getFavoriteArtists() {
        return this.favoriteArtists;
    }

    public final List<String> getGenres() {
        return this.genres;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLocation() {
        return this.location;
    }

    public final boolean getShowListeningHistory() {
        return this.showListeningHistory;
    }

    public final boolean getShowProfilePicture() {
        return this.showProfilePicture;
    }

    public final boolean getShowRecentlyPlayed() {
        return this.showRecentlyPlayed;
    }

    public final String getThemeKey() {
        return this.themeKey;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        int iB = j.b(j.b(j.b(j.b(this.id.hashCode() * 31, 31, this.username), 31, this.displayName), 31, this.bio), 31, this.location);
        String str = this.avatarFile;
        return Long.hashCode(this.updatedAt) + a.c(a.b(a.b(a.b(a.b(j.c(this.favoriteArtists, j.c(this.genres, j.b((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.themeKey), 31), 31), 31, this.isPrivate), 31, this.showListeningHistory), 31, this.showRecentlyPlayed), 31, this.showProfilePicture), this.createdAt, 31);
    }

    public final boolean isPrivate() {
        return this.isPrivate;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.username;
        String str3 = this.displayName;
        String str4 = this.bio;
        String str5 = this.location;
        String str6 = this.avatarFile;
        String str7 = this.themeKey;
        List<String> list = this.genres;
        List<String> list2 = this.favoriteArtists;
        boolean z3 = this.isPrivate;
        boolean z4 = this.showListeningHistory;
        boolean z5 = this.showRecentlyPlayed;
        boolean z6 = this.showProfilePicture;
        long j4 = this.createdAt;
        long j5 = this.updatedAt;
        StringBuilder sbQ = j.q("UserProfile(id=", str, ", username=", str2, ", displayName=");
        a.l(sbQ, str3, ", bio=", str4, ", location=");
        a.l(sbQ, str5, ", avatarFile=", str6, ", themeKey=");
        sbQ.append(str7);
        sbQ.append(", genres=");
        sbQ.append(list);
        sbQ.append(", favoriteArtists=");
        sbQ.append(list2);
        sbQ.append(", isPrivate=");
        sbQ.append(z3);
        sbQ.append(", showListeningHistory=");
        sbQ.append(z4);
        sbQ.append(", showRecentlyPlayed=");
        sbQ.append(z5);
        sbQ.append(", showProfilePicture=");
        sbQ.append(z6);
        sbQ.append(", createdAt=");
        sbQ.append(j4);
        sbQ.append(", updatedAt=");
        sbQ.append(j5);
        sbQ.append(")");
        return sbQ.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ UserProfile(String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, List list2, boolean z3, boolean z4, boolean z5, boolean z6, long j4, long j5, int i4, g gVar) {
        String str8 = (i4 & 8) != 0 ? "" : str4;
        String str9 = (i4 & 16) != 0 ? "" : str5;
        String str10 = (i4 & 32) != 0 ? null : str6;
        String str11 = (i4 & 64) != 0 ? "ember" : str7;
        int i5 = i4 & 128;
        t tVar = t.f10570d;
        this(str, str2, str3, str8, str9, str10, str11, i5 != 0 ? tVar : list, (i4 & 256) != 0 ? tVar : list2, (i4 & 512) != 0 ? false : z3, (i4 & 1024) != 0 ? true : z4, (i4 & 2048) != 0 ? true : z5, (i4 & 4096) != 0 ? true : z6, (i4 & 8192) != 0 ? 0L : j4, (i4 & 16384) != 0 ? 0L : j5);
    }
}
