package E0;

import Z1.Y;
import android.media.MediaParser;
import android.media.MediaRoute2Info;
import android.media.RouteDiscoveryPreference;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class h {
    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CHECK_CAST (android.media.MediaParser$SeekPoint) (r0v0 java.lang.Object) */
    public static /* bridge */ /* synthetic */ MediaParser.SeekPoint d(Object obj) {
        return (MediaParser.SeekPoint) obj;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CHECK_CAST (android.media.MediaRoute2Info) (r0v0 java.lang.Object) */
    public static /* bridge */ /* synthetic */ MediaRoute2Info f(Object obj) {
        return (MediaRoute2Info) obj;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0003: CONSTRUCTOR (r2v0 Z1.Y), false A[MD:(java.util.List<java.lang.String>, boolean):void (c)] call: android.media.RouteDiscoveryPreference.Builder.<init>(java.util.List, boolean):void type: CONSTRUCTOR */
    public static /* synthetic */ RouteDiscoveryPreference.Builder i(Y y3) {
        return new RouteDiscoveryPreference.Builder(y3, false);
    }

    public static /* synthetic */ void o() {
    }
}
