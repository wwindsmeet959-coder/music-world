package androidx.media3.session;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class V implements Handler.Callback {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6797e;

    public /* synthetic */ V(int i4, Object obj) {
        this.f6796d = i4;
        this.f6797e = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.session.MediaControllerImplBase.FlushCommandQueueHandler.a(androidx.media3.session.MediaControllerImplBase$FlushCommandQueueHandler, android.os.Message):boolean */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.session.MediaControllerImplLegacy.ControllerCompatCallback.b(androidx.media3.session.MediaControllerImplLegacy$ControllerCompatCallback, android.os.Message):boolean */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f6796d) {
            case 0:
                return ((MediaControllerImplBase.FlushCommandQueueHandler) this.f6797e).handleMessage(message);
            default:
                return ((MediaControllerImplLegacy.ControllerCompatCallback) this.f6797e).lambda$new$0(message);
        }
    }
}
