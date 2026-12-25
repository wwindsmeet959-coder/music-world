package com.ar.music.app.data;

import B.j;
import E2.g;
import E2.l;
import java.util.List;
import p046m0.a;
import p067r2.t;

/* JADX INFO: loaded from: classes.dex */
public final class ProfileDraft {
    public static final int $stable = 8;
    private final String bio;
    private final String displayName;
    private final String existingAvatarFile;
    private final List<String> favoriteArtists;
    private final List<String> genres;
    private final String id;
    private final boolean isPrivate;
    private final String location;
    private final String pendingAvatarFile;
    private final boolean removeAvatar;
    private final boolean showListeningHistory;
    private final boolean showProfilePicture;
    private final boolean showRecentlyPlayed;
    private final String themeKey;
    private final String username;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ProfileDraft() {
        this(null, null, null, null, null, null, null, false, null, null, null, false, false, false, false, 32767, null);
    }

    public final String component1() {
        return this.id;
    }

    public final List<String> component10() {
        return this.genres;
    }

    public final List<String> component11() {
        return this.favoriteArtists;
    }

    public final boolean component12() {
        return this.isPrivate;
    }

    public final boolean component13() {
        return this.showListeningHistory;
    }

    public final boolean component14() {
        return this.showRecentlyPlayed;
    }

    public final boolean component15() {
        return this.showProfilePicture;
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
        return this.existingAvatarFile;
    }

    public final String component7() {
        return this.pendingAvatarFile;
    }

    public final boolean component8() {
        return this.removeAvatar;
    }

    public final String component9() {
        return this.themeKey;
    }

    public final ProfileDraft copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z3, String str8, List<String> list, List<String> list2, boolean z4, boolean z5, boolean z6, boolean z7) {
        l.e("username", str2);
        l.e("displayName", str3);
        l.e("bio", str4);
        l.e("location", str5);
        l.e("themeKey", str8);
        l.e("genres", list);
        l.e("favoriteArtists", list2);
        return new ProfileDraft(str, str2, str3, str4, str5, str6, str7, z3, str8, list, list2, z4, z5, z6, z7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileDraft)) {
            return false;
        }
        ProfileDraft profileDraft = (ProfileDraft) obj;
        return l.a(this.id, profileDraft.id) && l.a(this.username, profileDraft.username) && l.a(this.displayName, profileDraft.displayName) && l.a(this.bio, profileDraft.bio) && l.a(this.location, profileDraft.location) && l.a(this.existingAvatarFile, profileDraft.existingAvatarFile) && l.a(this.pendingAvatarFile, profileDraft.pendingAvatarFile) && this.removeAvatar == profileDraft.removeAvatar && l.a(this.themeKey, profileDraft.themeKey) && l.a(this.genres, profileDraft.genres) && l.a(this.favoriteArtists, profileDraft.favoriteArtists) && this.isPrivate == profileDraft.isPrivate && this.showListeningHistory == profileDraft.showListeningHistory && this.showRecentlyPlayed == profileDraft.showRecentlyPlayed && this.showProfilePicture == profileDraft.showProfilePicture;
    }

    public final String getBio() {
        return this.bio;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getExistingAvatarFile() {
        return this.existingAvatarFile;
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

    public final String getPendingAvatarFile() {
        return this.pendingAvatarFile;
    }

    public final boolean getRemoveAvatar() {
        return this.removeAvatar;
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

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        String str = this.id;
        int iB = j.b(j.b(j.b(j.b((str == null ? 0 : str.hashCode()) * 31, 31, this.username), 31, this.displayName), 31, this.bio), 31, this.location);
        String str2 = this.existingAvatarFile;
        int iHashCode = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pendingAvatarFile;
        return Boolean.hashCode(this.showProfilePicture) + a.b(a.b(a.b(j.c(this.favoriteArtists, j.c(this.genres, j.b(a.b((iHashCode + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.removeAvatar), 31, this.themeKey), 31), 31), 31, this.isPrivate), 31, this.showListeningHistory), 31, this.showRecentlyPlayed);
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
        String str6 = this.existingAvatarFile;
        String str7 = this.pendingAvatarFile;
        boolean z3 = this.removeAvatar;
        String str8 = this.themeKey;
        List<String> list = this.genres;
        List<String> list2 = this.favoriteArtists;
        boolean z4 = this.isPrivate;
        boolean z5 = this.showListeningHistory;
        boolean z6 = this.showRecentlyPlayed;
        boolean z7 = this.showProfilePicture;
        StringBuilder sbQ = j.q("ProfileDraft(id=", str, ", username=", str2, ", displayName=");
        a.l(sbQ, str3, ", bio=", str4, ", location=");
        a.l(sbQ, str5, ", existingAvatarFile=", str6, ", pendingAvatarFile=");
        sbQ.append(str7);
        sbQ.append(", removeAvatar=");
        sbQ.append(z3);
        sbQ.append(", themeKey=");
        sbQ.append(str8);
        sbQ.append(", genres=");
        sbQ.append(list);
        sbQ.append(", favoriteArtists=");
        sbQ.append(list2);
        sbQ.append(", isPrivate=");
        sbQ.append(z4);
        sbQ.append(", showListeningHistory=");
        sbQ.append(z5);
        sbQ.append(", showRecentlyPlayed=");
        sbQ.append(z6);
        sbQ.append(", showProfilePicture=");
        sbQ.append(z7);
        sbQ.append(")");
        return sbQ.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ProfileDraft(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z3, String str8, List<String> list, List<String> list2, boolean z4, boolean z5, boolean z6, boolean z7) {
        l.e("username", str2);
        l.e("displayName", str3);
        l.e("bio", str4);
        l.e("location", str5);
        l.e("themeKey", str8);
        l.e("genres", list);
        l.e("favoriteArtists", list2);
        this.id = str;
        this.username = str2;
        this.displayName = str3;
        this.bio = str4;
        this.location = str5;
        this.existingAvatarFile = str6;
        this.pendingAvatarFile = str7;
        this.removeAvatar = z3;
        this.themeKey = str8;
        this.genres = list;
        this.favoriteArtists = list2;
        this.isPrivate = z4;
        this.showListeningHistory = z5;
        this.showRecentlyPlayed = z6;
        this.showProfilePicture = z7;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ProfileDraft(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z3, String str8, List list, List list2, boolean z4, boolean z5, boolean z6, boolean z7, int i4, g gVar) {
        String str9 = (i4 & 1) != 0 ? null : str;
        String str10 = (i4 & 2) != 0 ? "" : str2;
        String str11 = (i4 & 4) != 0 ? "" : str3;
        String str12 = (i4 & 8) != 0 ? "" : str4;
        String str13 = (i4 & 16) == 0 ? str5 : "";
        String str14 = (i4 & 32) != 0 ? null : str6;
        String str15 = (i4 & 64) == 0 ? str7 : null;
        boolean z8 = (i4 & 128) != 0 ? false : z3;
        String str16 = (i4 & 256) != 0 ? "ember" : str8;
        int i5 = i4 & 512;
        List list3 = t.f10570d;
        this(str9, str10, str11, str12, str13, str14, str15, z8, str16, i5 != 0 ? list3 : list, (i4 & 1024) == 0 ? list2 : list3, (i4 & 2048) == 0 ? z4 : false, (i4 & 4096) != 0 ? true : z5, (i4 & 8192) != 0 ? true : z6, (i4 & 16384) == 0 ? z7 : true);
    }
}
