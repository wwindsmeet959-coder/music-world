package com.ar.music.app.data;

import B.j;
import E2.g;
import E2.l;
import c3.b;
import d3.M;
import d3.W;
import f3.r;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes.dex */
public final class LibraryExport {
    private final String app;
    private final String exportedAt;
    private final ExportLibraryLists library;
    private final ExportProfile profile;
    private final ExportQueue queue;
    private final Settings settings;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private Companion() {
        }

        public final KSerializer serializer() {
            return LibraryExport$$serializer.INSTANCE;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:2) call: com.ar.music.app.data.LibraryExport.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ Companion(g gVar) {
            this();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ LibraryExport(int i4, String str, String str2, ExportProfile exportProfile, Settings settings, ExportLibraryLists exportLibraryLists, ExportQueue exportQueue, W w3) {
        if (57 != (i4 & 57)) {
            M.e(i4, 57, LibraryExport$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.exportedAt = str;
        if ((i4 & 2) == 0) {
            this.app = "AR MUSIC";
        } else {
            this.app = str2;
        }
        if ((i4 & 4) == 0) {
            this.profile = new ExportProfile((String) null, (String) null, 3, (g) null);
        } else {
            this.profile = exportProfile;
        }
        this.settings = settings;
        this.library = exportLibraryLists;
        this.queue = exportQueue;
    }

    public static /* synthetic */ LibraryExport copy$default(LibraryExport libraryExport, String str, String str2, ExportProfile exportProfile, Settings settings, ExportLibraryLists exportLibraryLists, ExportQueue exportQueue, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = libraryExport.exportedAt;
        }
        if ((i4 & 2) != 0) {
            str2 = libraryExport.app;
        }
        String str3 = str2;
        if ((i4 & 4) != 0) {
            exportProfile = libraryExport.profile;
        }
        ExportProfile exportProfile2 = exportProfile;
        if ((i4 & 8) != 0) {
            settings = libraryExport.settings;
        }
        Settings settings2 = settings;
        if ((i4 & 16) != 0) {
            exportLibraryLists = libraryExport.library;
        }
        ExportLibraryLists exportLibraryLists2 = exportLibraryLists;
        if ((i4 & 32) != 0) {
            exportQueue = libraryExport.queue;
        }
        return libraryExport.copy(str, str3, exportProfile2, settings2, exportLibraryLists2, exportQueue);
    }

    public static final /* synthetic */ void write$Self$app_release(LibraryExport libraryExport, b bVar, SerialDescriptor serialDescriptor) {
        r rVar = (r) bVar;
        rVar.y(serialDescriptor, 0, libraryExport.exportedAt);
        if (rVar.o(serialDescriptor) || !l.a(libraryExport.app, "AR MUSIC")) {
            rVar.y(serialDescriptor, 1, libraryExport.app);
        }
        if (rVar.o(serialDescriptor) || !l.a(libraryExport.profile, new ExportProfile((String) null, (String) null, 3, (g) null))) {
            rVar.x(serialDescriptor, 2, ExportProfile$$serializer.INSTANCE, libraryExport.profile);
        }
        rVar.x(serialDescriptor, 3, Settings$$serializer.INSTANCE, libraryExport.settings);
        rVar.x(serialDescriptor, 4, ExportLibraryLists$$serializer.INSTANCE, libraryExport.library);
        rVar.x(serialDescriptor, 5, ExportQueue$$serializer.INSTANCE, libraryExport.queue);
    }

    public final String component1() {
        return this.exportedAt;
    }

    public final String component2() {
        return this.app;
    }

    public final ExportProfile component3() {
        return this.profile;
    }

    public final Settings component4() {
        return this.settings;
    }

    public final ExportLibraryLists component5() {
        return this.library;
    }

    public final ExportQueue component6() {
        return this.queue;
    }

    public final LibraryExport copy(String str, String str2, ExportProfile exportProfile, Settings settings, ExportLibraryLists exportLibraryLists, ExportQueue exportQueue) {
        l.e("exportedAt", str);
        l.e("app", str2);
        l.e("profile", exportProfile);
        l.e("settings", settings);
        l.e("library", exportLibraryLists);
        l.e("queue", exportQueue);
        return new LibraryExport(str, str2, exportProfile, settings, exportLibraryLists, exportQueue);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LibraryExport)) {
            return false;
        }
        LibraryExport libraryExport = (LibraryExport) obj;
        return l.a(this.exportedAt, libraryExport.exportedAt) && l.a(this.app, libraryExport.app) && l.a(this.profile, libraryExport.profile) && l.a(this.settings, libraryExport.settings) && l.a(this.library, libraryExport.library) && l.a(this.queue, libraryExport.queue);
    }

    public final String getApp() {
        return this.app;
    }

    public final String getExportedAt() {
        return this.exportedAt;
    }

    public final ExportLibraryLists getLibrary() {
        return this.library;
    }

    public final ExportProfile getProfile() {
        return this.profile;
    }

    public final ExportQueue getQueue() {
        return this.queue;
    }

    public final Settings getSettings() {
        return this.settings;
    }

    public int hashCode() {
        return this.queue.hashCode() + ((this.library.hashCode() + ((this.settings.hashCode() + ((this.profile.hashCode() + j.b(this.exportedAt.hashCode() * 31, 31, this.app)) * 31)) * 31)) * 31);
    }

    public String toString() {
        String str = this.exportedAt;
        String str2 = this.app;
        ExportProfile exportProfile = this.profile;
        Settings settings = this.settings;
        ExportLibraryLists exportLibraryLists = this.library;
        ExportQueue exportQueue = this.queue;
        StringBuilder sbQ = j.q("LibraryExport(exportedAt=", str, ", app=", str2, ", profile=");
        sbQ.append(exportProfile);
        sbQ.append(", settings=");
        sbQ.append(settings);
        sbQ.append(", library=");
        sbQ.append(exportLibraryLists);
        sbQ.append(", queue=");
        sbQ.append(exportQueue);
        sbQ.append(")");
        return sbQ.toString();
    }

    public LibraryExport(String str, String str2, ExportProfile exportProfile, Settings settings, ExportLibraryLists exportLibraryLists, ExportQueue exportQueue) {
        l.e("exportedAt", str);
        l.e("app", str2);
        l.e("profile", exportProfile);
        l.e("settings", settings);
        l.e("library", exportLibraryLists);
        l.e("queue", exportQueue);
        this.exportedAt = str;
        this.app = str2;
        this.profile = exportProfile;
        this.settings = settings;
        this.library = exportLibraryLists;
        this.queue = exportQueue;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0018: CONSTRUCTOR 
      (r8v0 java.lang.String)
      (wrap java.lang.String:0x0006: TERNARY null = ((wrap int:0x0000: ARITH (r14v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? ("AR MUSIC") : (r9v0 java.lang.String))
      (wrap com.ar.music.app.data.ExportProfile:?: TERNARY null = ((wrap int:0x0007: ARITH (r14v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (wrap com.ar.music.app.data.ExportProfile:0x000f: CONSTRUCTOR 
      (wrap java.lang.String:?: CAST (java.lang.String) (null java.lang.String))
      (wrap java.lang.String:?: CAST (java.lang.String) (null java.lang.String))
      (3 int)
      (wrap E2.g:?: CAST (E2.g) (null E2.g))
     A[MD:(java.lang.String, java.lang.String, int, E2.g):void (m), WRAPPED] (LINE:14) call: com.ar.music.app.data.ExportProfile.<init>(java.lang.String, java.lang.String, int, E2.g):void type: CONSTRUCTOR) : (r10v0 com.ar.music.app.data.ExportProfile))
      (r11v0 com.ar.music.app.data.Settings)
      (r12v0 com.ar.music.app.data.ExportLibraryLists)
      (r13v0 com.ar.music.app.data.ExportQueue)
     A[MD:(java.lang.String, java.lang.String, com.ar.music.app.data.ExportProfile, com.ar.music.app.data.Settings, com.ar.music.app.data.ExportLibraryLists, com.ar.music.app.data.ExportQueue):void (m)] (LINE:15) call: com.ar.music.app.data.LibraryExport.<init>(java.lang.String, java.lang.String, com.ar.music.app.data.ExportProfile, com.ar.music.app.data.Settings, com.ar.music.app.data.ExportLibraryLists, com.ar.music.app.data.ExportQueue):void type: THIS */
    public /* synthetic */ LibraryExport(String str, String str2, ExportProfile exportProfile, Settings settings, ExportLibraryLists exportLibraryLists, ExportQueue exportQueue, int i4, g gVar) {
        this(str, (i4 & 2) != 0 ? "AR MUSIC" : str2, (i4 & 4) != 0 ? new ExportProfile((String) null, (String) null, 3, (g) null) : exportProfile, settings, exportLibraryLists, exportQueue);
    }
}
