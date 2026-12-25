package androidx.media3.exoplayer.drm;

import androidx.media3.common.util.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Consumer, DrmSessionManager.DrmSessionReference {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6494d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.media3.exoplayer.drm.DefaultDrmSession.doLicense(boolean):void, androidx.media3.exoplayer.drm.DefaultDrmSession.onKeyResponse(java.lang.Object, java.lang.Object):void, androidx.media3.exoplayer.drm.DefaultDrmSession.openInternal():boolean, androidx.media3.exoplayer.drm.DrmSessionManager.DrmSessionReference.<clinit>():void] */
    public /* synthetic */ a(int i4) {
        this.f6494d = i4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.drm.DefaultDrmSession.b(androidx.media3.exoplayer.drm.DrmSessionEventListener$EventDispatcher):void */
    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        DrmSessionEventListener.EventDispatcher eventDispatcher = (DrmSessionEventListener.EventDispatcher) obj;
        switch (this.f6494d) {
            case 0:
                eventDispatcher.drmSessionAcquired(3);
                break;
            case 1:
                eventDispatcher.drmKeysRemoved();
                break;
            case 2:
                eventDispatcher.drmKeysLoaded();
                break;
            default:
                eventDispatcher.drmKeysRestored();
                break;
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.drm.DrmSessionManager.DrmSessionReference.a():void */
    @Override // androidx.media3.exoplayer.drm.DrmSessionManager.DrmSessionReference
    public void release() {
        DrmSessionManager.DrmSessionReference.lambda$static$0();
    }
}
