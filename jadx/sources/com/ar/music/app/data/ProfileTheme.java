package com.ar.music.app.data;

import B.j;
import E2.l;
import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class ProfileTheme {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private final long f7330c1;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    private final long f7331c2;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    private final long f7332c3;
    private final String key;
    private final String label;

    public ProfileTheme(String str, String str2, long j4, long j5, long j6) {
        l.e("key", str);
        l.e("label", str2);
        this.key = str;
        this.label = str2;
        this.f7330c1 = j4;
        this.f7331c2 = j5;
        this.f7332c3 = j6;
    }

    public final String component1() {
        return this.key;
    }

    public final String component2() {
        return this.label;
    }

    public final long component3() {
        return this.f7330c1;
    }

    public final long component4() {
        return this.f7331c2;
    }

    public final long component5() {
        return this.f7332c3;
    }

    public final ProfileTheme copy(String str, String str2, long j4, long j5, long j6) {
        l.e("key", str);
        l.e("label", str2);
        return new ProfileTheme(str, str2, j4, j5, j6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileTheme)) {
            return false;
        }
        ProfileTheme profileTheme = (ProfileTheme) obj;
        return l.a(this.key, profileTheme.key) && l.a(this.label, profileTheme.label) && this.f7330c1 == profileTheme.f7330c1 && this.f7331c2 == profileTheme.f7331c2 && this.f7332c3 == profileTheme.f7332c3;
    }

    public final long getC1() {
        return this.f7330c1;
    }

    public final long getC2() {
        return this.f7331c2;
    }

    public final long getC3() {
        return this.f7332c3;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getLabel() {
        return this.label;
    }

    public int hashCode() {
        return Long.hashCode(this.f7332c3) + a.c(a.c(j.b(this.key.hashCode() * 31, 31, this.label), this.f7330c1, 31), this.f7331c2, 31);
    }

    public String toString() {
        String str = this.key;
        String str2 = this.label;
        long j4 = this.f7330c1;
        long j5 = this.f7331c2;
        long j6 = this.f7332c3;
        StringBuilder sbQ = j.q("ProfileTheme(key=", str, ", label=", str2, ", c1=");
        sbQ.append(j4);
        sbQ.append(", c2=");
        sbQ.append(j5);
        sbQ.append(", c3=");
        return j.h(j6, ")", sbQ);
    }
}
