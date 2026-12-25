package com.ar.music.app.data;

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
import p046m0.a;
import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public final class ExportQueue {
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
            return ExportQueue$$serializer.INSTANCE;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:2) call: com.ar.music.app.data.ExportQueue.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ Companion(g gVar) {
            this();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ ExportQueue(int i4, List list, int i5, boolean z3, String str, W w3) {
        if (15 != (i4 & 15)) {
            M.e(i4, 15, ExportQueue$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.trackIds = list;
        this.index = i5;
        this.shuffle = z3;
        this.repeat = str;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.ar.music.app.data.ExportQueue */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExportQueue copy$default(ExportQueue exportQueue, List list, int i4, boolean z3, String str, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            list = exportQueue.trackIds;
        }
        if ((i5 & 2) != 0) {
            i4 = exportQueue.index;
        }
        if ((i5 & 4) != 0) {
            z3 = exportQueue.shuffle;
        }
        if ((i5 & 8) != 0) {
            str = exportQueue.repeat;
        }
        return exportQueue.copy(list, i4, z3, str);
    }

    public static final /* synthetic */ void write$Self$app_release(ExportQueue exportQueue, b bVar, SerialDescriptor serialDescriptor) {
        r rVar = (r) bVar;
        rVar.x(serialDescriptor, 0, $childSerializers[0], exportQueue.trackIds);
        rVar.w(1, exportQueue.index, serialDescriptor);
        rVar.s(serialDescriptor, 2, exportQueue.shuffle);
        rVar.y(serialDescriptor, 3, exportQueue.repeat);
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

    public final ExportQueue copy(List<String> list, int i4, boolean z3, String str) {
        l.e("trackIds", list);
        l.e("repeat", str);
        return new ExportQueue(list, i4, z3, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExportQueue)) {
            return false;
        }
        ExportQueue exportQueue = (ExportQueue) obj;
        return l.a(this.trackIds, exportQueue.trackIds) && this.index == exportQueue.index && this.shuffle == exportQueue.shuffle && l.a(this.repeat, exportQueue.repeat);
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
        return this.repeat.hashCode() + a.b(AbstractC0649j.a(this.index, this.trackIds.hashCode() * 31, 31), 31, this.shuffle);
    }

    public String toString() {
        return "ExportQueue(trackIds=" + this.trackIds + ", index=" + this.index + ", shuffle=" + this.shuffle + ", repeat=" + this.repeat + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ExportQueue(List<String> list, int i4, boolean z3, String str) {
        l.e("trackIds", list);
        l.e("repeat", str);
        this.trackIds = list;
        this.index = i4;
        this.shuffle = z3;
        this.repeat = str;
    }
}
