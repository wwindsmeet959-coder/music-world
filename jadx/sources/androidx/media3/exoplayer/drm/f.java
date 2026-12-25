package androidx.media3.exoplayer.drm;

import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.session.MediaSession;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class f {
    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0008: CONSTRUCTOR (1280 int), (720 int), (60 int) A[MD:(int, int, int):void (c)] call: android.media.MediaCodecInfo.VideoCapabilities.PerformancePoint.<init>(int, int, int):void type: CONSTRUCTOR */
    public static /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint e() {
        return new MediaCodecInfo.VideoCapabilities.PerformancePoint(1280, 720, 60);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR (r1v0 int), (r2v0 int), (r3v0 int) A[MD:(int, int, int):void (c)] call: android.media.MediaCodecInfo.VideoCapabilities.PerformancePoint.<init>(int, int, int):void type: CONSTRUCTOR */
    public static /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint f(int i4, int i5, int i6) {
        return new MediaCodecInfo.VideoCapabilities.PerformancePoint(i4, i5, i6);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CHECK_CAST (android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint) (r0v0 java.lang.Object) */
    public static /* bridge */ /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint g(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR (r1v0 android.content.Context), (r2v0 java.lang.String), (r3v0 android.os.Bundle) A[MD:(android.content.Context, java.lang.String, android.os.Bundle):void (c)] call: android.media.session.MediaSession.<init>(android.content.Context, java.lang.String, android.os.Bundle):void type: CONSTRUCTOR */
    public static /* synthetic */ MediaSession h(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str, bundle);
    }

    public static /* synthetic */ void l() {
    }
}
