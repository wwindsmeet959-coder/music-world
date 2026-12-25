package com.ar.music.app.data;

import B.j;
import E2.g;
import E2.l;
import androidx.media3.extractor.text.ttml.TtmlNode;
import c3.b;
import d3.C0568c;
import d3.M;
import d3.W;
import d3.a0;
import f3.r;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p046m0.a;
import p067r2.t;

/* JADX INFO: loaded from: classes.dex */
public final class UserPlaylist {
    private final String artStyle;
    private final long createdAt;
    private final String description;
    private final String id;
    private final String name;
    private final String paletteKey;
    private final List<String> trackIds;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final KSerializer[] $childSerializers = {null, null, null, new C0568c(a0.f7609a), null, null, null};

    public static final class Companion {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private Companion() {
        }

        public final KSerializer serializer() {
            return UserPlaylist$$serializer.INSTANCE;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:2) call: com.ar.music.app.data.UserPlaylist.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ Companion(g gVar) {
            this();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ UserPlaylist(int i4, String str, String str2, String str3, List list, String str4, String str5, long j4, W w3) {
        if (3 != (i4 & 3)) {
            M.e(i4, 3, UserPlaylist$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = str;
        this.name = str2;
        if ((i4 & 4) == 0) {
            this.description = "Personal playlist";
        } else {
            this.description = str3;
        }
        if ((i4 & 8) == 0) {
            this.trackIds = t.f10570d;
        } else {
            this.trackIds = list;
        }
        if ((i4 & 16) == 0) {
            this.paletteKey = "coral";
        } else {
            this.paletteKey = str4;
        }
        if ((i4 & 32) == 0) {
            this.artStyle = "ripple";
        } else {
            this.artStyle = str5;
        }
        if ((i4 & 64) == 0) {
            this.createdAt = 0L;
        } else {
            this.createdAt = j4;
        }
    }

    public static final void write$Self$app_release(UserPlaylist userPlaylist, b bVar, SerialDescriptor serialDescriptor) {
        KSerializer[] kSerializerArr = $childSerializers;
        r rVar = (r) bVar;
        rVar.y(serialDescriptor, 0, userPlaylist.id);
        rVar.y(serialDescriptor, 1, userPlaylist.name);
        if (rVar.o(serialDescriptor) || !l.a(userPlaylist.description, "Personal playlist")) {
            rVar.y(serialDescriptor, 2, userPlaylist.description);
        }
        if (rVar.o(serialDescriptor) || !l.a(userPlaylist.trackIds, t.f10570d)) {
            rVar.x(serialDescriptor, 3, kSerializerArr[3], userPlaylist.trackIds);
        }
        if (rVar.o(serialDescriptor) || !l.a(userPlaylist.paletteKey, "coral")) {
            rVar.y(serialDescriptor, 4, userPlaylist.paletteKey);
        }
        if (rVar.o(serialDescriptor) || !l.a(userPlaylist.artStyle, "ripple")) {
            rVar.y(serialDescriptor, 5, userPlaylist.artStyle);
        }
        if (!rVar.o(serialDescriptor) && userPlaylist.createdAt == 0) {
            return;
        }
        long j4 = userPlaylist.createdAt;
        rVar.t(serialDescriptor, 6);
        rVar.m(j4);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.description;
    }

    public final List<String> component4() {
        return this.trackIds;
    }

    public final String component5() {
        return this.paletteKey;
    }

    public final String component6() {
        return this.artStyle;
    }

    public final long component7() {
        return this.createdAt;
    }

    public final UserPlaylist copy(String str, String str2, String str3, List<String> list, String str4, String str5, long j4) {
        l.e(TtmlNode.ATTR_ID, str);
        l.e("name", str2);
        l.e("description", str3);
        l.e("trackIds", list);
        l.e("paletteKey", str4);
        l.e("artStyle", str5);
        return new UserPlaylist(str, str2, str3, list, str4, str5, j4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserPlaylist)) {
            return false;
        }
        UserPlaylist userPlaylist = (UserPlaylist) obj;
        return l.a(this.id, userPlaylist.id) && l.a(this.name, userPlaylist.name) && l.a(this.description, userPlaylist.description) && l.a(this.trackIds, userPlaylist.trackIds) && l.a(this.paletteKey, userPlaylist.paletteKey) && l.a(this.artStyle, userPlaylist.artStyle) && this.createdAt == userPlaylist.createdAt;
    }

    public final String getArtStyle() {
        return this.artStyle;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPaletteKey() {
        return this.paletteKey;
    }

    public final List<String> getTrackIds() {
        return this.trackIds;
    }

    public int hashCode() {
        return Long.hashCode(this.createdAt) + j.b(j.b(j.c(this.trackIds, j.b(j.b(this.id.hashCode() * 31, 31, this.name), 31, this.description), 31), 31, this.paletteKey), 31, this.artStyle);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.name;
        String str3 = this.description;
        List<String> list = this.trackIds;
        String str4 = this.paletteKey;
        String str5 = this.artStyle;
        long j4 = this.createdAt;
        StringBuilder sbQ = j.q("UserPlaylist(id=", str, ", name=", str2, ", description=");
        sbQ.append(str3);
        sbQ.append(", trackIds=");
        sbQ.append(list);
        sbQ.append(", paletteKey=");
        a.l(sbQ, str4, ", artStyle=", str5, ", createdAt=");
        return j.h(j4, ")", sbQ);
    }

    public UserPlaylist(String str, String str2, String str3, List<String> list, String str4, String str5, long j4) {
        l.e(TtmlNode.ATTR_ID, str);
        l.e("name", str2);
        l.e("description", str3);
        l.e("trackIds", list);
        l.e("paletteKey", str4);
        l.e("artStyle", str5);
        this.id = str;
        this.name = str2;
        this.description = str3;
        this.trackIds = list;
        this.paletteKey = str4;
        this.artStyle = str5;
        this.createdAt = j4;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0032: CONSTRUCTOR 
      (r11v0 java.lang.String)
      (r12v0 java.lang.String)
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0000: ARITH (r19v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? ("Personal playlist") : (r13v0 java.lang.String))
      (wrap java.util.List:?: TERNARY null = ((wrap int:0x0009: ARITH (r19v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x000f: SGET  A[WRAPPED] (LINE:19) r2.t.d r2.t) : (r14v0 java.util.List))
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0012: ARITH (r19v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? ("coral") : (r15v0 java.lang.String))
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x001b: ARITH (r19v0 int) & (32 int) A[WRAPPED]) != (0 int)) ? ("ripple") : (r16v0 java.lang.String))
      (wrap long:?: TERNARY null = ((wrap int:0x0025: ARITH (r19v0 int) & (64 int) A[WRAPPED]) != (0 int)) ? (0 long) : (r17v0 long))
     A[MD:(java.lang.String, java.lang.String, java.lang.String, java.util.List<java.lang.String>, java.lang.String, java.lang.String, long):void (m)] (LINE:22) call: com.ar.music.app.data.UserPlaylist.<init>(java.lang.String, java.lang.String, java.lang.String, java.util.List, java.lang.String, java.lang.String, long):void type: THIS */
    public /* synthetic */ UserPlaylist(String str, String str2, String str3, List list, String str4, String str5, long j4, int i4, g gVar) {
        this(str, str2, (i4 & 4) != 0 ? "Personal playlist" : str3, (i4 & 8) != 0 ? t.f10570d : list, (i4 & 16) != 0 ? "coral" : str4, (i4 & 32) != 0 ? "ripple" : str5, (i4 & 64) != 0 ? 0L : j4);
    }
}
