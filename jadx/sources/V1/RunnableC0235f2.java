package V1;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.LongSparseArray;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.NetworkTypeObserver;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView;
import androidx.media3.session.MediaController;
import androidx.profileinstaller.ProfileInstallerInitializer;
import com.ar.music.app.MainActivity;
import java.util.Random;

/* JADX INFO: renamed from: V1.f2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0235f2 implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f4582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f4583f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ RunnableC0235f2(Object obj, com.google.common.util.concurrent.A a3, int i4) {
        this.f4581d = i4;
        this.f4583f = obj;
        this.f4582e = a3;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView.b(androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView, android.graphics.SurfaceTexture):void */
    @Override // java.lang.Runnable
    public final void run() {
        Object value;
        Object value2;
        Object obj = this.f4583f;
        Object obj2 = this.f4582e;
        switch (this.f4581d) {
            case 0:
                S2 s3 = (S2) obj;
                try {
                    MediaController mediaController = (MediaController) ((com.google.common.util.concurrent.A) obj2).get();
                    s3.f4235u = mediaController;
                    s3.f4236v = true;
                    mediaController.addListener(s3.f4215P);
                    T2.Q q4 = s3.f4227m;
                    do {
                        value2 = q4.getValue();
                    } while (!q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, true, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -268435457, 65535)));
                    s3.i(((j4) q4.getValue()).f4697b);
                    s3.u();
                    return;
                } catch (Exception unused) {
                    T2.Q q5 = s3.f4227m;
                    do {
                        value = q5.getValue();
                    } while (!q5.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -268435457, 65535)));
                    return;
                }
            case 1:
                X.a.a((X.c) obj2, (LongSparseArray) obj);
                return;
            case 2:
                ((SimpleBasePlayer) obj).lambda$updateStateForPendingOperation$62((com.google.common.util.concurrent.A) obj2);
                return;
            case 3:
                ((NetworkTypeObserver) obj2).lambda$register$0((NetworkTypeObserver.Listener) obj);
                return;
            case 4:
                Util.lambda$transformFutureAsync$1((com.google.common.util.concurrent.G) obj, (com.google.common.util.concurrent.A) obj2);
                return;
            case 5:
                ((AudioRendererEventListener.EventDispatcher) obj2).lambda$decoderReleased$5((String) obj);
                return;
            case 6:
                ((AudioSink.Listener) obj2).onAudioTrackReleased((AudioSink.AudioTrackConfig) obj);
                return;
            case 7:
                ((SphericalGLSurfaceView) obj2).lambda$onSurfaceTextureAvailable$1((SurfaceTexture) obj);
                return;
            case 8:
                Runnable runnable = (Runnable) obj2;
                E2.l.e("$command", runnable);
                androidx.room.C c4 = (androidx.room.C) obj;
                E2.l.e("this$0", c4);
                try {
                    runnable.run();
                    return;
                } finally {
                    c4.a();
                }
            case 9:
                MainActivity mainActivity = (MainActivity) obj2;
                int i4 = p008c.l.f7145v;
                mainActivity.f7146d.a(new p008c.f((p008c.z) obj, mainActivity));
                return;
            default:
                ((ProfileInstallerInitializer) obj2).getClass();
                (Build.VERSION.SDK_INT >= 28 ? p078u1.h.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new p078u1.f((Context) obj, 0), new Random().nextInt(Math.max(1000, 1)) + DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS);
                return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ RunnableC0235f2(Object obj, Object obj2, int i4) {
        this.f4581d = i4;
        this.f4582e = obj;
        this.f4583f = obj2;
    }
}
