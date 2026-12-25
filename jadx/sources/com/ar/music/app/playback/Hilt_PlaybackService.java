package com.ar.music.app.playback;

import androidx.media3.session.MediaSessionService;
import p044l2.g;
import p052n2.b;
import p052n2.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class Hilt_PlaybackService extends MediaSessionService implements b {
    private volatile g componentManager;
    private final Object componentManagerLock = new Object();
    private boolean injected = false;

    public g createComponentManager() {
        return new g(this);
    }

    @Override // p052n2.b
    public final Object generatedComponent() {
        return m2componentManager().generatedComponent();
    }

    public void inject() {
        if (this.injected) {
            return;
        }
        this.injected = true;
        ((PlaybackService_GeneratedInjector) generatedComponent()).injectPlaybackService((PlaybackService) d.a(this));
    }

    @Override // androidx.media3.session.MediaSessionService, android.app.Service
    public void onCreate() {
        inject();
        super.onCreate();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: componentManager()Ln2/b; */
    /* JADX INFO: renamed from: componentManager, reason: merged with bridge method [inline-methods] */
    public final g m2componentManager() {
        if (this.componentManager == null) {
            synchronized (this.componentManagerLock) {
                try {
                    if (this.componentManager == null) {
                        this.componentManager = createComponentManager();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.componentManager;
    }
}
