package androidx.media3.exoplayer.audio;

import E2.s;
import android.media.AudioTrack;
import android.os.Handler;
import com.ar.music.app.data.remote.StreamResolver;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6486g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f6487h;

    public /* synthetic */ h(Object obj, Object obj2, Object obj3, Object obj4, int i4) {
        this.f6483d = i4;
        this.f6484e = obj;
        this.f6485f = obj2;
        this.f6486g = obj3;
        this.f6487h = obj4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.audio.DefaultAudioSink.c(android.media.AudioTrack, androidx.media3.exoplayer.audio.AudioSink$Listener, android.os.Handler, androidx.media3.exoplayer.audio.AudioSink$AudioTrackConfig):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.ar.music.app.data.remote.StreamResolver.a(E2.s, com.ar.music.app.data.remote.StreamResolver, java.lang.String, java.lang.String):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6483d) {
            case 0:
                DefaultAudioSink.lambda$releaseAudioTrackAsync$1((AudioTrack) this.f6484e, (AudioSink.Listener) this.f6485f, (Handler) this.f6486g, (AudioSink.AudioTrackConfig) this.f6487h);
                break;
            default:
                StreamResolver.serves$lambda$37((s) this.f6484e, (StreamResolver) this.f6485f, (String) this.f6486g, (String) this.f6487h);
                break;
        }
    }
}
