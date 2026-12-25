package com.ar.music.app.data.remote;

import E2.g;
import E2.l;

/* JADX INFO: loaded from: classes.dex */
public final class MusicException extends Exception {
    public static final int $stable = 0;
    private final String kind;
    private final Long retryAfterMs;
    private final Integer status;

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000b: CONSTRUCTOR 
      (r2v0 java.lang.String)
      (r3v0 java.lang.String)
      (wrap java.lang.Integer:?: TERNARY null = ((wrap int:0x0000: ARITH (r6v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null java.lang.Integer) : (r4v0 java.lang.Integer))
      (wrap java.lang.Long:?: TERNARY null = ((wrap int:0x0006: ARITH (r6v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (null java.lang.Long) : (r5v0 java.lang.Long))
     A[MD:(java.lang.String, java.lang.String, java.lang.Integer, java.lang.Long):void (m)] (LINE:1) call: com.ar.music.app.data.remote.MusicException.<init>(java.lang.String, java.lang.String, java.lang.Integer, java.lang.Long):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ MusicException(String str, String str2, Integer num, Long l4, int i4, g gVar) {
        this(str, str2, (i4 & 4) != 0 ? null : num, (i4 & 8) != 0 ? null : l4);
    }

    public final String getKind() {
        return this.kind;
    }

    public final Long getRetryAfterMs() {
        return this.retryAfterMs;
    }

    public final Integer getStatus() {
        return this.status;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicException(String str, String str2, Integer num, Long l4) {
        super(str2);
        l.e("kind", str);
        l.e("message", str2);
        this.kind = str;
        this.status = num;
        this.retryAfterMs = l4;
    }
}
