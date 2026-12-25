package com.ar.music.app.data;

import E2.g;
import E2.l;
import c3.b;
import d3.C0568c;
import d3.W;
import d3.a0;
import f3.r;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p046m0.a;
import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public final class ImportedQueue {
    private final int index;
    private final String repeat;
    private final boolean shuffle;
    private final List<String> trackIds;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final KSerializer[] $childSerializers = {new C0568c(a0.f7609a), null, null, null};

    public static final class Companion {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private Companion() {
        }

        public final KSerializer serializer() {
            return ImportedQueue$$serializer.INSTANCE;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:2) call: com.ar.music.app.data.ImportedQueue.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ Companion(g gVar) {
            this();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ImportedQueue() {
        this((List) null, 0, false, (String) null, 15, (g) null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.ar.music.app.data.ImportedQueue */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImportedQueue copy$default(ImportedQueue importedQueue, List list, int i4, boolean z3, String str, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            list = importedQueue.trackIds;
        }
        if ((i5 & 2) != 0) {
            i4 = importedQueue.index;
        }
        if ((i5 & 4) != 0) {
            z3 = importedQueue.shuffle;
        }
        if ((i5 & 8) != 0) {
            str = importedQueue.repeat;
        }
        return importedQueue.copy(list, i4, z3, str);
    }

    public static final /* synthetic */ void write$Self$app_release(ImportedQueue importedQueue, b bVar, SerialDescriptor serialDescriptor) {
        KSerializer[] kSerializerArr = $childSerializers;
        if (bVar.o(serialDescriptor) || importedQueue.trackIds != null) {
            bVar.q(serialDescriptor, 0, kSerializerArr[0], importedQueue.trackIds);
        }
        if (bVar.o(serialDescriptor) || importedQueue.index != 0) {
            ((r) bVar).w(1, importedQueue.index, serialDescriptor);
        }
        if (bVar.o(serialDescriptor) || importedQueue.shuffle) {
            ((r) bVar).s(serialDescriptor, 2, importedQueue.shuffle);
        }
        if (!bVar.o(serialDescriptor) && l.a(importedQueue.repeat, "off")) {
            return;
        }
        ((r) bVar).y(serialDescriptor, 3, importedQueue.repeat);
    }

    public final List<String> component1() {
        return this.trackIds;
    }

    public final int component2() {
        return this.index;
    }

    public final boolean component3() {
        return this.shuffle;
    }

    public final String component4() {
        return this.repeat;
    }

    public final ImportedQueue copy(List<String> list, int i4, boolean z3, String str) {
        l.e("repeat", str);
        return new ImportedQueue(list, i4, z3, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImportedQueue)) {
            return false;
        }
        ImportedQueue importedQueue = (ImportedQueue) obj;
        return l.a(this.trackIds, importedQueue.trackIds) && this.index == importedQueue.index && this.shuffle == importedQueue.shuffle && l.a(this.repeat, importedQueue.repeat);
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getRepeat() {
        return this.repeat;
    }

    public final boolean getShuffle() {
        return this.shuffle;
    }

    public final List<String> getTrackIds() {
        return this.trackIds;
    }

    public int hashCode() {
        List<String> list = this.trackIds;
        return this.repeat.hashCode() + a.b(AbstractC0649j.a(this.index, (list == null ? 0 : list.hashCode()) * 31, 31), 31, this.shuffle);
    }

    public String toString() {
        return "ImportedQueue(trackIds=" + this.trackIds + ", index=" + this.index + ", shuffle=" + this.shuffle + ", repeat=" + this.repeat + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ ImportedQueue(int i4, List list, int i5, boolean z3, String str, W w3) {
        this.trackIds = (i4 & 1) == 0 ? null : list;
        if ((i4 & 2) == 0) {
            this.index = 0;
        } else {
            this.index = i5;
        }
        if ((i4 & 4) == 0) {
            this.shuffle = false;
        } else {
            this.shuffle = z3;
        }
        if ((i4 & 8) == 0) {
            this.repeat = "off";
        } else {
            this.repeat = str;
        }
    }

    public ImportedQueue(List<String> list, int i4, boolean z3, String str) {
        l.e("repeat", str);
        this.trackIds = list;
        this.index = i4;
        this.shuffle = z3;
        this.repeat = str;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0016: CONSTRUCTOR 
      (wrap java.util.List:?: TERNARY null = ((wrap int:0x0000: ARITH (r6v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (null java.util.List) : (r2v0 java.util.List))
      (wrap int:?: TERNARY null = ((wrap int:0x0005: ARITH (r6v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (0 int) : (r3v0 int))
      (wrap boolean:?: TERNARY null = ((wrap int:0x000b: ARITH (r6v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? false : (r4v0 boolean))
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0010: ARITH (r6v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? ("off") : (r5v0 java.lang.String))
     A[MD:(java.util.List<java.lang.String>, int, boolean, java.lang.String):void (m)] (LINE:11) call: com.ar.music.app.data.ImportedQueue.<init>(java.util.List, int, boolean, java.lang.String):void type: THIS */
    public /* synthetic */ ImportedQueue(List list, int i4, boolean z3, String str, int i5, g gVar) {
        this((i5 & 1) != 0 ? null : list, (i5 & 2) != 0 ? 0 : i4, (i5 & 4) != 0 ? false : z3, (i5 & 8) != 0 ? "off" : str);
    }
}
