package com.ar.music.app.data;

import B.j;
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
import p067r2.t;

/* JADX INFO: loaded from: classes.dex */
public final class PlaybackSnapshot {
    private final String currentTrackId;
    private final List<String> queue;
    private final int queueIndex;
    private final boolean radioActive;
    private final String radioMood;
    private final String repeat;
    private final boolean shuffle;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final KSerializer[] $childSerializers = {new C0568c(a0.f7609a), null, null, null, null, null, null};

    public static final class Companion {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private Companion() {
        }

        public final KSerializer serializer() {
            return PlaybackSnapshot$$serializer.INSTANCE;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:2) call: com.ar.music.app.data.PlaybackSnapshot.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ Companion(g gVar) {
            this();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PlaybackSnapshot() {
        this((List) null, 0, (String) null, false, (String) null, false, (String) null, 127, (g) null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: com.ar.music.app.data.PlaybackSnapshot */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlaybackSnapshot copy$default(PlaybackSnapshot playbackSnapshot, List list, int i4, String str, boolean z3, String str2, boolean z4, String str3, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            list = playbackSnapshot.queue;
        }
        if ((i5 & 2) != 0) {
            i4 = playbackSnapshot.queueIndex;
        }
        int i6 = i4;
        if ((i5 & 4) != 0) {
            str = playbackSnapshot.currentTrackId;
        }
        String str4 = str;
        if ((i5 & 8) != 0) {
            z3 = playbackSnapshot.shuffle;
        }
        boolean z5 = z3;
        if ((i5 & 16) != 0) {
            str2 = playbackSnapshot.repeat;
        }
        String str5 = str2;
        if ((i5 & 32) != 0) {
            z4 = playbackSnapshot.radioActive;
        }
        boolean z6 = z4;
        if ((i5 & 64) != 0) {
            str3 = playbackSnapshot.radioMood;
        }
        return playbackSnapshot.copy(list, i6, str4, z5, str5, z6, str3);
    }

    public static final /* synthetic */ void write$Self$app_release(PlaybackSnapshot playbackSnapshot, b bVar, SerialDescriptor serialDescriptor) {
        KSerializer[] kSerializerArr = $childSerializers;
        if (bVar.o(serialDescriptor) || !l.a(playbackSnapshot.queue, t.f10570d)) {
            ((r) bVar).x(serialDescriptor, 0, kSerializerArr[0], playbackSnapshot.queue);
        }
        if (bVar.o(serialDescriptor) || playbackSnapshot.queueIndex != 0) {
            ((r) bVar).w(1, playbackSnapshot.queueIndex, serialDescriptor);
        }
        if (bVar.o(serialDescriptor) || !l.a(playbackSnapshot.currentTrackId, "")) {
            ((r) bVar).y(serialDescriptor, 2, playbackSnapshot.currentTrackId);
        }
        if (bVar.o(serialDescriptor) || playbackSnapshot.shuffle) {
            ((r) bVar).s(serialDescriptor, 3, playbackSnapshot.shuffle);
        }
        if (bVar.o(serialDescriptor) || !l.a(playbackSnapshot.repeat, "off")) {
            ((r) bVar).y(serialDescriptor, 4, playbackSnapshot.repeat);
        }
        if (bVar.o(serialDescriptor) || playbackSnapshot.radioActive) {
            ((r) bVar).s(serialDescriptor, 5, playbackSnapshot.radioActive);
        }
        if (!bVar.o(serialDescriptor) && l.a(playbackSnapshot.radioMood, "normal")) {
            return;
        }
        ((r) bVar).y(serialDescriptor, 6, playbackSnapshot.radioMood);
    }

    public final List<String> component1() {
        return this.queue;
    }

    public final int component2() {
        return this.queueIndex;
    }

    public final String component3() {
        return this.currentTrackId;
    }

    public final boolean component4() {
        return this.shuffle;
    }

    public final String component5() {
        return this.repeat;
    }

    public final boolean component6() {
        return this.radioActive;
    }

    public final String component7() {
        return this.radioMood;
    }

    public final PlaybackSnapshot copy(List<String> list, int i4, String str, boolean z3, String str2, boolean z4, String str3) {
        l.e("queue", list);
        l.e("currentTrackId", str);
        l.e("repeat", str2);
        l.e("radioMood", str3);
        return new PlaybackSnapshot(list, i4, str, z3, str2, z4, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlaybackSnapshot)) {
            return false;
        }
        PlaybackSnapshot playbackSnapshot = (PlaybackSnapshot) obj;
        return l.a(this.queue, playbackSnapshot.queue) && this.queueIndex == playbackSnapshot.queueIndex && l.a(this.currentTrackId, playbackSnapshot.currentTrackId) && this.shuffle == playbackSnapshot.shuffle && l.a(this.repeat, playbackSnapshot.repeat) && this.radioActive == playbackSnapshot.radioActive && l.a(this.radioMood, playbackSnapshot.radioMood);
    }

    public final String getCurrentTrackId() {
        return this.currentTrackId;
    }

    public final List<String> getQueue() {
        return this.queue;
    }

    public final int getQueueIndex() {
        return this.queueIndex;
    }

    public final boolean getRadioActive() {
        return this.radioActive;
    }

    public final String getRadioMood() {
        return this.radioMood;
    }

    public final String getRepeat() {
        return this.repeat;
    }

    public final boolean getShuffle() {
        return this.shuffle;
    }

    public int hashCode() {
        return this.radioMood.hashCode() + a.b(j.b(a.b(j.b(AbstractC0649j.a(this.queueIndex, this.queue.hashCode() * 31, 31), 31, this.currentTrackId), 31, this.shuffle), 31, this.repeat), 31, this.radioActive);
    }

    public String toString() {
        List<String> list = this.queue;
        int i4 = this.queueIndex;
        String str = this.currentTrackId;
        boolean z3 = this.shuffle;
        String str2 = this.repeat;
        boolean z4 = this.radioActive;
        String str3 = this.radioMood;
        StringBuilder sb = new StringBuilder("PlaybackSnapshot(queue=");
        sb.append(list);
        sb.append(", queueIndex=");
        sb.append(i4);
        sb.append(", currentTrackId=");
        sb.append(str);
        sb.append(", shuffle=");
        sb.append(z3);
        sb.append(", repeat=");
        sb.append(str2);
        sb.append(", radioActive=");
        sb.append(z4);
        sb.append(", radioMood=");
        return j.n(sb, str3, ")");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ PlaybackSnapshot(int i4, List list, int i5, String str, boolean z3, String str2, boolean z4, String str3, W w3) {
        this.queue = (i4 & 1) == 0 ? t.f10570d : list;
        if ((i4 & 2) == 0) {
            this.queueIndex = 0;
        } else {
            this.queueIndex = i5;
        }
        if ((i4 & 4) == 0) {
            this.currentTrackId = "";
        } else {
            this.currentTrackId = str;
        }
        if ((i4 & 8) == 0) {
            this.shuffle = false;
        } else {
            this.shuffle = z3;
        }
        if ((i4 & 16) == 0) {
            this.repeat = "off";
        } else {
            this.repeat = str2;
        }
        if ((i4 & 32) == 0) {
            this.radioActive = false;
        } else {
            this.radioActive = z4;
        }
        if ((i4 & 64) == 0) {
            this.radioMood = "normal";
        } else {
            this.radioMood = str3;
        }
    }

    public PlaybackSnapshot(List<String> list, int i4, String str, boolean z3, String str2, boolean z4, String str3) {
        l.e("queue", list);
        l.e("currentTrackId", str);
        l.e("repeat", str2);
        l.e("radioMood", str3);
        this.queue = list;
        this.queueIndex = i4;
        this.currentTrackId = str;
        this.shuffle = z3;
        this.repeat = str2;
        this.radioActive = z4;
        this.radioMood = str3;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0038: CONSTRUCTOR 
      (wrap java.util.List:?: TERNARY null = ((wrap int:0x0000: ARITH (r13v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (wrap java.util.List:0x0004: SGET  A[WRAPPED] (LINE:19) r2.t.d r2.t) : (r6v0 java.util.List))
      (wrap int:?: TERNARY null = ((wrap int:0x0006: ARITH (r13v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (0 int) : (r7v0 int))
      (wrap java.lang.String:0x0014: TERNARY null = ((wrap int:0x000e: ARITH (r13v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? ("") : (r8v0 java.lang.String))
      (wrap boolean:?: TERNARY null = ((wrap int:0x0015: ARITH (r13v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? false : (r9v0 boolean))
      (wrap java.lang.String:0x0022: TERNARY null = ((wrap int:0x001c: ARITH (r13v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? ("off") : (r10v0 java.lang.String))
      (wrap boolean:?: TERNARY null = ((wrap int:0x0023: ARITH (r13v0 int) & (32 int) A[WRAPPED]) == (0 int)) ? (r11v0 boolean) : false)
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0029: ARITH (r13v0 int) & (64 int) A[WRAPPED]) != (0 int)) ? ("normal") : (r12v0 java.lang.String))
     A[MD:(java.util.List<java.lang.String>, int, java.lang.String, boolean, java.lang.String, boolean, java.lang.String):void (m)] (LINE:23) call: com.ar.music.app.data.PlaybackSnapshot.<init>(java.util.List, int, java.lang.String, boolean, java.lang.String, boolean, java.lang.String):void type: THIS */
    public /* synthetic */ PlaybackSnapshot(List list, int i4, String str, boolean z3, String str2, boolean z4, String str3, int i5, g gVar) {
        this((i5 & 1) != 0 ? t.f10570d : list, (i5 & 2) != 0 ? 0 : i4, (i5 & 4) != 0 ? "" : str, (i5 & 8) != 0 ? false : z3, (i5 & 16) != 0 ? "off" : str2, (i5 & 32) == 0 ? z4 : false, (i5 & 64) != 0 ? "normal" : str3);
    }
}
