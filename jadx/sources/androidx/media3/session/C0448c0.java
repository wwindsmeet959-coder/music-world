package androidx.media3.session;

import androidx.media3.common.AudioAttributes;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Consumer;

/* JADX INFO: renamed from: androidx.media3.session.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0448c0 implements Consumer, MediaSessionStub.SessionTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6834d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f6835e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6836f;

    public /* synthetic */ C0448c0(int i4, Object obj, boolean z3) {
        this.f6834d = i4;
        this.f6836f = obj;
        this.f6835e = z3;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        switch (this.f6834d) {
            case 0:
                ((MediaControllerImplLegacy.ControllerCompatCallback) this.f6836f).lambda$onCaptioningEnabledChanged$3(this.f6835e, (MediaController.Listener) obj);
                break;
            default:
                ((PlayerWrapper) obj).setAudioAttributes((AudioAttributes) this.f6836f, this.f6835e);
                break;
        }
    }

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        switch (this.f6834d) {
            case 1:
                return MediaSessionStub.lambda$setMediaItemWithResetPosition$30((MediaItem) this.f6836f, this.f6835e, mediaSessionImpl, controllerInfo, i4);
            default:
                return MediaSessionStub.lambda$setMediaItemsWithResetPosition$31((Z1.Y) this.f6836f, this.f6835e, mediaSessionImpl, controllerInfo, i4);
        }
    }
}
