package com.ar.music.app.data.remote;

import B.j;
import E2.g;
import E2.l;

/* JADX INFO: loaded from: classes.dex */
public final class StreamFailure {
    public static final int $stable = 0;
    private final String reason;
    private final Long retryAfterMs;
    private final Integer status;
    private final String type;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public StreamFailure(String str, String str2, Long l4, Integer num) {
        l.e("type", str);
        this.type = str;
        this.reason = str2;
        this.retryAfterMs = l4;
        this.status = num;
    }

    public static /* synthetic */ StreamFailure copy$default(StreamFailure streamFailure, String str, String str2, Long l4, Integer num, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = streamFailure.type;
        }
        if ((i4 & 2) != 0) {
            str2 = streamFailure.reason;
        }
        if ((i4 & 4) != 0) {
            l4 = streamFailure.retryAfterMs;
        }
        if ((i4 & 8) != 0) {
            num = streamFailure.status;
        }
        return streamFailure.copy(str, str2, l4, num);
    }

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.reason;
    }

    public final Long component3() {
        return this.retryAfterMs;
    }

    public final Integer component4() {
        return this.status;
    }

    public final StreamFailure copy(String str, String str2, Long l4, Integer num) {
        l.e("type", str);
        return new StreamFailure(str, str2, l4, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreamFailure)) {
            return false;
        }
        StreamFailure streamFailure = (StreamFailure) obj;
        return l.a(this.type, streamFailure.type) && l.a(this.reason, streamFailure.reason) && l.a(this.retryAfterMs, streamFailure.retryAfterMs) && l.a(this.status, streamFailure.status);
    }

    public final String getReason() {
        return this.reason;
    }

    public final Long getRetryAfterMs() {
        return this.retryAfterMs;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.reason;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l4 = this.retryAfterMs;
        int iHashCode3 = (iHashCode2 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Integer num = this.status;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        String str = this.type;
        String str2 = this.reason;
        Long l4 = this.retryAfterMs;
        Integer num = this.status;
        StringBuilder sbQ = j.q("StreamFailure(type=", str, ", reason=", str2, ", retryAfterMs=");
        sbQ.append(l4);
        sbQ.append(", status=");
        sbQ.append(num);
        sbQ.append(")");
        return sbQ.toString();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0010: CONSTRUCTOR 
      (r2v0 java.lang.String)
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0000: ARITH (r6v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r3v0 java.lang.String))
      (wrap java.lang.Long:?: TERNARY null = ((wrap int:0x0006: ARITH (r6v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null java.lang.Long) : (r4v0 java.lang.Long))
      (wrap java.lang.Integer:?: TERNARY null = ((wrap int:0x000b: ARITH (r6v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (null java.lang.Integer) : (r5v0 java.lang.Integer))
     A[MD:(java.lang.String, java.lang.String, java.lang.Long, java.lang.Integer):void (m)] (LINE:6) call: com.ar.music.app.data.remote.StreamFailure.<init>(java.lang.String, java.lang.String, java.lang.Long, java.lang.Integer):void type: THIS */
    public /* synthetic */ StreamFailure(String str, String str2, Long l4, Integer num, int i4, g gVar) {
        this(str, (i4 & 2) != 0 ? null : str2, (i4 & 4) != 0 ? null : l4, (i4 & 8) != 0 ? null : num);
    }
}
