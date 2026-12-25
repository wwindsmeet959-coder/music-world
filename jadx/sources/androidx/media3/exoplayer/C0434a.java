package androidx.media3.exoplayer;

import android.content.Context;
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter;

/* JADX INFO: renamed from: androidx.media3.exoplayer.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0434a implements Y1.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f6377e;

    public /* synthetic */ C0434a(Context context, int i4) {
        this.f6376d = i4;
        this.f6377e = context;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.AudioFocusManager.a(android.content.Context):android.media.AudioManager */
    @Override // Y1.j
    public final Object get() {
        switch (this.f6376d) {
            case 0:
                return AudioFocusManager.lambda$new$0(this.f6377e);
            case 1:
                return ExoPlayer.Builder.lambda$new$0(this.f6377e);
            case 2:
                return ExoPlayer.Builder.lambda$new$1(this.f6377e);
            case 3:
                return ExoPlayer.Builder.lambda$new$3(this.f6377e);
            case 4:
                return ExoPlayer.Builder.lambda$new$14(this.f6377e);
            case 5:
                return DefaultBandwidthMeter.getSingletonInstance(this.f6377e);
            default:
                return ExoPlayer.Builder.lambda$new$4(this.f6377e);
        }
    }
}
