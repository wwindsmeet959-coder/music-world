package com.ar.music.app.data;

import E2.g;
import E2.l;
import c3.b;
import d3.W;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes.dex */
public final class ImportedPayload {
    private final ImportedLibrary library;
    private final ImportedQueue queue;
    private final Settings settings;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private Companion() {
        }

        public final KSerializer serializer() {
            return ImportedPayload$$serializer.INSTANCE;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:2) call: com.ar.music.app.data.ImportedPayload.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ Companion(g gVar) {
            this();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ImportedPayload() {
        this((Settings) null, (ImportedLibrary) null, (ImportedQueue) null, 7, (g) null);
    }

    public static /* synthetic */ ImportedPayload copy$default(ImportedPayload importedPayload, Settings settings, ImportedLibrary importedLibrary, ImportedQueue importedQueue, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            settings = importedPayload.settings;
        }
        if ((i4 & 2) != 0) {
            importedLibrary = importedPayload.library;
        }
        if ((i4 & 4) != 0) {
            importedQueue = importedPayload.queue;
        }
        return importedPayload.copy(settings, importedLibrary, importedQueue);
    }

    public static final /* synthetic */ void write$Self$app_release(ImportedPayload importedPayload, b bVar, SerialDescriptor serialDescriptor) {
        if (bVar.o(serialDescriptor) || importedPayload.settings != null) {
            bVar.q(serialDescriptor, 0, Settings$$serializer.INSTANCE, importedPayload.settings);
        }
        if (bVar.o(serialDescriptor) || importedPayload.library != null) {
            bVar.q(serialDescriptor, 1, ImportedLibrary$$serializer.INSTANCE, importedPayload.library);
        }
        if (!bVar.o(serialDescriptor) && importedPayload.queue == null) {
            return;
        }
        bVar.q(serialDescriptor, 2, ImportedQueue$$serializer.INSTANCE, importedPayload.queue);
    }

    public final Settings component1() {
        return this.settings;
    }

    public final ImportedLibrary component2() {
        return this.library;
    }

    public final ImportedQueue component3() {
        return this.queue;
    }

    public final ImportedPayload copy(Settings settings, ImportedLibrary importedLibrary, ImportedQueue importedQueue) {
        return new ImportedPayload(settings, importedLibrary, importedQueue);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImportedPayload)) {
            return false;
        }
        ImportedPayload importedPayload = (ImportedPayload) obj;
        return l.a(this.settings, importedPayload.settings) && l.a(this.library, importedPayload.library) && l.a(this.queue, importedPayload.queue);
    }

    public final ImportedLibrary getLibrary() {
        return this.library;
    }

    public final ImportedQueue getQueue() {
        return this.queue;
    }

    public final Settings getSettings() {
        return this.settings;
    }

    public int hashCode() {
        Settings settings = this.settings;
        int iHashCode = (settings == null ? 0 : settings.hashCode()) * 31;
        ImportedLibrary importedLibrary = this.library;
        int iHashCode2 = (iHashCode + (importedLibrary == null ? 0 : importedLibrary.hashCode())) * 31;
        ImportedQueue importedQueue = this.queue;
        return iHashCode2 + (importedQueue != null ? importedQueue.hashCode() : 0);
    }

    public String toString() {
        return "ImportedPayload(settings=" + this.settings + ", library=" + this.library + ", queue=" + this.queue + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ ImportedPayload(int i4, Settings settings, ImportedLibrary importedLibrary, ImportedQueue importedQueue, W w3) {
        if ((i4 & 1) == 0) {
            this.settings = null;
        } else {
            this.settings = settings;
        }
        if ((i4 & 2) == 0) {
            this.library = null;
        } else {
            this.library = importedLibrary;
        }
        if ((i4 & 4) == 0) {
            this.queue = null;
        } else {
            this.queue = importedQueue;
        }
    }

    public ImportedPayload(Settings settings, ImportedLibrary importedLibrary, ImportedQueue importedQueue) {
        this.settings = settings;
        this.library = importedLibrary;
        this.queue = importedQueue;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0010: CONSTRUCTOR 
      (wrap com.ar.music.app.data.Settings:?: TERNARY null = ((wrap int:0x0000: ARITH (r5v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (null com.ar.music.app.data.Settings) : (r2v0 com.ar.music.app.data.Settings))
      (wrap com.ar.music.app.data.ImportedLibrary:?: TERNARY null = ((wrap int:0x0006: ARITH (r5v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null com.ar.music.app.data.ImportedLibrary) : (r3v0 com.ar.music.app.data.ImportedLibrary))
      (wrap com.ar.music.app.data.ImportedQueue:?: TERNARY null = ((wrap int:0x000b: ARITH (r5v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null com.ar.music.app.data.ImportedQueue) : (r4v0 com.ar.music.app.data.ImportedQueue))
     A[MD:(com.ar.music.app.data.Settings, com.ar.music.app.data.ImportedLibrary, com.ar.music.app.data.ImportedQueue):void (m)] (LINE:7) call: com.ar.music.app.data.ImportedPayload.<init>(com.ar.music.app.data.Settings, com.ar.music.app.data.ImportedLibrary, com.ar.music.app.data.ImportedQueue):void type: THIS */
    public /* synthetic */ ImportedPayload(Settings settings, ImportedLibrary importedLibrary, ImportedQueue importedQueue, int i4, g gVar) {
        this((i4 & 1) != 0 ? null : settings, (i4 & 2) != 0 ? null : importedLibrary, (i4 & 4) != 0 ? null : importedQueue);
    }
}
