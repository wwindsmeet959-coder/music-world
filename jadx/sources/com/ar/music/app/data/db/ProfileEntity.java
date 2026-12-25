package com.ar.music.app.data.db;

import B.j;
import E2.l;
import androidx.media3.extractor.text.ttml.TtmlNode;
import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class ProfileEntity {
    public static final int $stable = 0;
    private final String artistsJson;
    private final String avatarFile;
    private final String bio;
    private final long createdAt;
    private final String displayName;
    private final String genresJson;
    private final String id;
    private final boolean isPrivate;
    private final String location;
    private final boolean showListeningHistory;
    private final boolean showProfilePicture;
    private final boolean showRecentlyPlayed;
    private final String themeKey;
    private final long updatedAt;
    private final String username;

    public ProfileEntity(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z3, boolean z4, boolean z5, boolean z6, long j4, long j5) {
        l.e(TtmlNode.ATTR_ID, str);
        l.e("username", str2);
        l.e("displayName", str3);
        l.e("bio", str4);
        l.e("location", str5);
        l.e("themeKey", str7);
        l.e("genresJson", str8);
        l.e("artistsJson", str9);
        this.id = str;
        this.username = str2;
        this.displayName = str3;
        this.bio = str4;
        this.location = str5;
        this.avatarFile = str6;
        this.themeKey = str7;
        this.genresJson = str8;
        this.artistsJson = str9;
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

    public final String component8() {
        return this.genresJson;
    }

    public final String component9() {
        return this.artistsJson;
    }

    public final ProfileEntity copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z3, boolean z4, boolean z5, boolean z6, long j4, long j5) {
        l.e(TtmlNode.ATTR_ID, str);
        l.e("username", str2);
        l.e("displayName", str3);
        l.e("bio", str4);
        l.e("location", str5);
        l.e("themeKey", str7);
        l.e("genresJson", str8);
        l.e("artistsJson", str9);
        return new ProfileEntity(str, str2, str3, str4, str5, str6, str7, str8, str9, z3, z4, z5, z6, j4, j5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileEntity)) {
            return false;
        }
        ProfileEntity profileEntity = (ProfileEntity) obj;
        return l.a(this.id, profileEntity.id) && l.a(this.username, profileEntity.username) && l.a(this.displayName, profileEntity.displayName) && l.a(this.bio, profileEntity.bio) && l.a(this.location, profileEntity.location) && l.a(this.avatarFile, profileEntity.avatarFile) && l.a(this.themeKey, profileEntity.themeKey) && l.a(this.genresJson, profileEntity.genresJson) && l.a(this.artistsJson, profileEntity.artistsJson) && this.isPrivate == profileEntity.isPrivate && this.showListeningHistory == profileEntity.showListeningHistory && this.showRecentlyPlayed == profileEntity.showRecentlyPlayed && this.showProfilePicture == profileEntity.showProfilePicture && this.createdAt == profileEntity.createdAt && this.updatedAt == profileEntity.updatedAt;
    }

    public final String getArtistsJson() {
        return this.artistsJson;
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

    public final String getGenresJson() {
        return this.genresJson;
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
        return Long.hashCode(this.updatedAt) + a.c(a.b(a.b(a.b(a.b(j.b(j.b(j.b((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.themeKey), 31, this.genresJson), 31, this.artistsJson), 31, this.isPrivate), 31, this.showListeningHistory), 31, this.showRecentlyPlayed), 31, this.showProfilePicture), this.createdAt, 31);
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
        String str8 = this.genresJson;
        String str9 = this.artistsJson;
        boolean z3 = this.isPrivate;
        boolean z4 = this.showListeningHistory;
        boolean z5 = this.showRecentlyPlayed;
        boolean z6 = this.showProfilePicture;
        long j4 = this.createdAt;
        long j5 = this.updatedAt;
        StringBuilder sbQ = j.q("ProfileEntity(id=", str, ", username=", str2, ", displayName=");
        a.l(sbQ, str3, ", bio=", str4, ", location=");
        a.l(sbQ, str5, ", avatarFile=", str6, ", themeKey=");
        a.l(sbQ, str7, ", genresJson=", str8, ", artistsJson=");
        sbQ.append(str9);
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
}
