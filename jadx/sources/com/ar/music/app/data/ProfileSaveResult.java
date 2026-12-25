package com.ar.music.app.data;

import B.j;
import E2.g;
import E2.l;

/* JADX INFO: loaded from: classes.dex */
public final class ProfileSaveResult {
    public static final int $stable = 8;
    private final String error;
    private final boolean ok;
    private final UserProfile profile;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ProfileSaveResult(boolean z3, UserProfile userProfile, String str) {
        this.ok = z3;
        this.profile = userProfile;
        this.error = str;
    }

    public static /* synthetic */ ProfileSaveResult copy$default(ProfileSaveResult profileSaveResult, boolean z3, UserProfile userProfile, String str, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            z3 = profileSaveResult.ok;
        }
        if ((i4 & 2) != 0) {
            userProfile = profileSaveResult.profile;
        }
        if ((i4 & 4) != 0) {
            str = profileSaveResult.error;
        }
        return profileSaveResult.copy(z3, userProfile, str);
    }

    public final boolean component1() {
        return this.ok;
    }

    public final UserProfile component2() {
        return this.profile;
    }

    public final String component3() {
        return this.error;
    }

    public final ProfileSaveResult copy(boolean z3, UserProfile userProfile, String str) {
        return new ProfileSaveResult(z3, userProfile, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileSaveResult)) {
            return false;
        }
        ProfileSaveResult profileSaveResult = (ProfileSaveResult) obj;
        return this.ok == profileSaveResult.ok && l.a(this.profile, profileSaveResult.profile) && l.a(this.error, profileSaveResult.error);
    }

    public final String getError() {
        return this.error;
    }

    public final boolean getOk() {
        return this.ok;
    }

    public final UserProfile getProfile() {
        return this.profile;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.ok) * 31;
        UserProfile userProfile = this.profile;
        int iHashCode2 = (iHashCode + (userProfile == null ? 0 : userProfile.hashCode())) * 31;
        String str = this.error;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        boolean z3 = this.ok;
        UserProfile userProfile = this.profile;
        String str = this.error;
        StringBuilder sb = new StringBuilder("ProfileSaveResult(ok=");
        sb.append(z3);
        sb.append(", profile=");
        sb.append(userProfile);
        sb.append(", error=");
        return j.n(sb, str, ")");
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000b: CONSTRUCTOR 
      (r2v0 boolean)
      (wrap com.ar.music.app.data.UserProfile:?: TERNARY null = ((wrap int:0x0000: ARITH (r5v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null com.ar.music.app.data.UserProfile) : (r3v0 com.ar.music.app.data.UserProfile))
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0006: ARITH (r5v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r4v0 java.lang.String))
     A[MD:(boolean, com.ar.music.app.data.UserProfile, java.lang.String):void (m)] (LINE:5) call: com.ar.music.app.data.ProfileSaveResult.<init>(boolean, com.ar.music.app.data.UserProfile, java.lang.String):void type: THIS */
    public /* synthetic */ ProfileSaveResult(boolean z3, UserProfile userProfile, String str, int i4, g gVar) {
        this(z3, (i4 & 2) != 0 ? null : userProfile, (i4 & 4) != 0 ? null : str);
    }
}
