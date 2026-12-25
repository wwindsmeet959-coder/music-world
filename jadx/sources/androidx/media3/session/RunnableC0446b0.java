package androidx.media3.session;

import androidx.media3.session.legacy.MediaSessionManager;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: androidx.media3.session.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0446b0 implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6823d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f6824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6826g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f6827h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f6828i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ RunnableC0446b0(MediaControllerImplLegacy mediaControllerImplLegacy, AtomicInteger atomicInteger, List list, ArrayList arrayList, int i4) {
        this.f6825f = mediaControllerImplLegacy;
        this.f6826g = atomicInteger;
        this.f6827h = list;
        this.f6828i = arrayList;
        this.f6824e = i4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.session.MediaSessionLegacyStub.w(androidx.media3.session.MediaSessionLegacyStub, androidx.media3.session.SessionCommand, int, androidx.media3.session.legacy.MediaSessionManager$RemoteUserInfo, androidx.media3.session.MediaSessionLegacyStub$SessionTask):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6823d) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f6828i;
                ((MediaControllerImplLegacy) this.f6825f).lambda$addQueueItems$4((AtomicInteger) this.f6826g, (List) this.f6827h, arrayList, this.f6824e);
                break;
            default:
                ((MediaSessionLegacyStub) this.f6825f).lambda$dispatchSessionTaskWithSessionCommandInternal$22((SessionCommand) this.f6826g, this.f6824e, (MediaSessionManager.RemoteUserInfo) this.f6827h, (MediaSessionLegacyStub.SessionTask) this.f6828i);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ RunnableC0446b0(MediaSessionLegacyStub mediaSessionLegacyStub, SessionCommand sessionCommand, int i4, MediaSessionManager.RemoteUserInfo remoteUserInfo, MediaSessionLegacyStub.SessionTask sessionTask) {
        this.f6825f = mediaSessionLegacyStub;
        this.f6826g = sessionCommand;
        this.f6824e = i4;
        this.f6827h = remoteUserInfo;
        this.f6828i = sessionTask;
    }
}
