package com.ar.music.app.data.remote;

import E2.g;
import E2.l;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class ArApiException extends IOException {
    public static final int $stable = 0;
    private final String code;
    private final Integer status;

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000b: CONSTRUCTOR 
      (r2v0 java.lang.String)
      (wrap java.lang.Integer:?: TERNARY null = ((wrap int:0x0000: ARITH (r5v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null java.lang.Integer) : (r3v0 java.lang.Integer))
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0006: ARITH (r5v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r4v0 java.lang.String))
     A[MD:(java.lang.String, java.lang.Integer, java.lang.String):void (m)] (LINE:1) call: com.ar.music.app.data.remote.ArApiException.<init>(java.lang.String, java.lang.Integer, java.lang.String):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ ArApiException(String str, Integer num, String str2, int i4, g gVar) {
        this(str, (i4 & 2) != 0 ? null : num, (i4 & 4) != 0 ? null : str2);
    }

    public final String getCode() {
        return this.code;
    }

    public final Integer getStatus() {
        return this.status;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArApiException(String str, Integer num, String str2) {
        super(str);
        l.e("message", str);
        this.status = num;
        this.code = str2;
    }
}
