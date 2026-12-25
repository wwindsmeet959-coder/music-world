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
public final class ImportedPlaylist {
    private final String artStyle;
    private final long createdAt;
    private final String description;
    private final String name;
    private final List<String> trackIds;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final KSerializer[] $childSerializers = {null, null, new C0568c(a0.f7609a), null, null};

    public static final class Companion {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private Companion() {
        }

        public final KSerializer serializer() {
            return ImportedPlaylist$$serializer.INSTANCE;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:2) call: com.ar.music.app.data.ImportedPlaylist.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ Companion(g gVar) {
            this();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ ImportedPlaylist(int i4, String str, String str2, List list, String str3, long j4, W w3) {
        if (1 != (i4 & 1)) {
            M.e(i4, 1, ImportedPlaylist$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.name = str;
        if ((i4 & 2) == 0) {
            this.description = null;
        } else {
            this.description = str2;
        }
        if ((i4 & 4) == 0) {
            this.trackIds = null;
        } else {
            this.trackIds = list;
        }
        if ((i4 & 8) == 0) {
            this.artStyle = null;
        } else {
            this.artStyle = str3;
        }
        if ((i4 & 16) == 0) {
            this.createdAt = 0L;
        } else {
            this.createdAt = j4;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: com.ar.music.app.data.ImportedPlaylist */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImportedPlaylist copy$default(ImportedPlaylist importedPlaylist, String str, String str2, List list, String str3, long j4, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = importedPlaylist.name;
        }
        if ((i4 & 2) != 0) {
            str2 = importedPlaylist.description;
        }
        String str4 = str2;
        if ((i4 & 4) != 0) {
            list = importedPlaylist.trackIds;
        }
        List list2 = list;
        if ((i4 & 8) != 0) {
            str3 = importedPlaylist.artStyle;
        }
        String str5 = str3;
        if ((i4 & 16) != 0) {
            j4 = importedPlaylist.createdAt;
        }
        return importedPlaylist.copy(str, str4, list2, str5, j4);
    }

    public static final void write$Self$app_release(ImportedPlaylist importedPlaylist, b bVar, SerialDescriptor serialDescriptor) {
        KSerializer[] kSerializerArr = $childSerializers;
        r rVar = (r) bVar;
        rVar.y(serialDescriptor, 0, importedPlaylist.name);
        if (rVar.o(serialDescriptor) || importedPlaylist.description != null) {
            rVar.q(serialDescriptor, 1, a0.f7609a, importedPlaylist.description);
        }
        if (rVar.o(serialDescriptor) || importedPlaylist.trackIds != null) {
            rVar.q(serialDescriptor, 2, kSerializerArr[2], importedPlaylist.trackIds);
        }
        if (rVar.o(serialDescriptor) || importedPlaylist.artStyle != null) {
            rVar.q(serialDescriptor, 3, a0.f7609a, importedPlaylist.artStyle);
        }
        if (!rVar.o(serialDescriptor) && importedPlaylist.createdAt == 0) {
            return;
        }
        long j4 = importedPlaylist.createdAt;
        rVar.t(serialDescriptor, 4);
        rVar.m(j4);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.description;
    }

    public final List<String> component3() {
        return this.trackIds;
    }

    public final String component4() {
        return this.artStyle;
    }

    public final long component5() {
        return this.createdAt;
    }

    public final ImportedPlaylist copy(String str, String str2, List<String> list, String str3, long j4) {
        l.e("name", str);
        return new ImportedPlaylist(str, str2, list, str3, j4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImportedPlaylist)) {
            return false;
        }
        ImportedPlaylist importedPlaylist = (ImportedPlaylist) obj;
        return l.a(this.name, importedPlaylist.name) && l.a(this.description, importedPlaylist.description) && l.a(this.trackIds, importedPlaylist.trackIds) && l.a(this.artStyle, importedPlaylist.artStyle) && this.createdAt == importedPlaylist.createdAt;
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

    public final String getName() {
        return this.name;
    }

    public final List<String> getTrackIds() {
        return this.trackIds;
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        String str = this.description;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.trackIds;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.artStyle;
        return Long.hashCode(this.createdAt) + ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.name;
        String str2 = this.description;
        List<String> list = this.trackIds;
        String str3 = this.artStyle;
        long j4 = this.createdAt;
        StringBuilder sbQ = j.q("ImportedPlaylist(name=", str, ", description=", str2, ", trackIds=");
        sbQ.append(list);
        sbQ.append(", artStyle=");
        sbQ.append(str3);
        sbQ.append(", createdAt=");
        return j.h(j4, ")", sbQ);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ImportedPlaylist(String str, String str2, List<String> list, String str3, long j4) {
        l.e("name", str);
        this.name = str;
        this.description = str2;
        this.trackIds = list;
        this.artStyle = str3;
        this.createdAt = j4;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0023: CONSTRUCTOR 
      (r6v0 java.lang.String)
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0000: ARITH (r12v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r7v0 java.lang.String))
      (wrap java.util.List:?: TERNARY null = ((wrap int:0x0008: ARITH (r12v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null java.util.List) : (r8v0 java.util.List))
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x000f: ARITH (r12v0 int) & (8 int) A[WRAPPED]) == (0 int)) ? (r9v0 java.lang.String) : (null java.lang.String))
      (wrap long:?: TERNARY null = ((wrap int:0x0015: ARITH (r12v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (0 long) : (r10v0 long))
     A[MD:(java.lang.String, java.lang.String, java.util.List<java.lang.String>, java.lang.String, long):void (m)] (LINE:8) call: com.ar.music.app.data.ImportedPlaylist.<init>(java.lang.String, java.lang.String, java.util.List, java.lang.String, long):void type: THIS */
    public /* synthetic */ ImportedPlaylist(String str, String str2, List list, String str3, long j4, int i4, g gVar) {
        this(str, (i4 & 2) != 0 ? null : str2, (i4 & 4) != 0 ? null : list, (i4 & 8) == 0 ? str3 : null, (i4 & 16) != 0 ? 0L : j4);
    }
}
