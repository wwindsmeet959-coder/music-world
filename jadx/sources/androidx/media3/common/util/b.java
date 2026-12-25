package androidx.media3.common.util;

import E2.l;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import com.ar.music.app.playback.LaunchSound;
import java.io.Serializable;
import java.util.concurrent.CopyOnWriteArraySet;
import p008c.k;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f6335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6336f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6337g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ b(int i4, int i5, Object obj, Object obj2) {
        this.f6334d = i5;
        this.f6336f = obj;
        this.f6335e = i4;
        this.f6337g = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.common.util.ListenerSet.a(java.util.concurrent.CopyOnWriteArraySet, int, androidx.media3.common.util.ListenerSet$Event):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.ar.music.app.playback.LaunchSound.b(android.content.Context, int, short[]):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6334d) {
            case 0:
                ListenerSet.lambda$queueEvent$0((CopyOnWriteArraySet) this.f6336f, this.f6335e, (ListenerSet.Event) this.f6337g);
                break;
            case 1:
                ((DrmSessionEventListener.EventDispatcher) this.f6336f).lambda$drmSessionAcquired$0((DrmSessionEventListener) this.f6337g, this.f6335e);
                break;
            case 2:
                k kVar = (k) this.f6336f;
                l.e("this$0", kVar);
                IntentSender.SendIntentException sendIntentException = (IntentSender.SendIntentException) this.f6337g;
                l.e("$e", sendIntentException);
                kVar.a(this.f6335e, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", sendIntentException));
                break;
            case 3:
                LaunchSound.play$lambda$11((Context) this.f6336f, this.f6335e, (short[]) this.f6337g);
                break;
            default:
                ((p078u1.a) this.f6336f).f11388b.b(this.f6335e, (Serializable) this.f6337g);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ b(DrmSessionEventListener.EventDispatcher eventDispatcher, DrmSessionEventListener drmSessionEventListener, int i4) {
        this.f6334d = 1;
        this.f6336f = eventDispatcher;
        this.f6337g = drmSessionEventListener;
        this.f6335e = i4;
    }
}
