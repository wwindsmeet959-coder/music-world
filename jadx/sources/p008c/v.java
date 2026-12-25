package p008c;

import D2.a;
import D2.c;
import E2.l;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: loaded from: classes.dex */
public final class v implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f7175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f7176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f7177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f7178d;

    public v(c cVar, c cVar2, a aVar, a aVar2) {
        this.f7175a = cVar;
        this.f7176b = cVar2;
        this.f7177c = aVar;
        this.f7178d = aVar2;
    }

    public final void onBackCancelled() {
        this.f7178d.a();
    }

    public final void onBackInvoked() {
        this.f7177c.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        l.e("backEvent", backEvent);
        this.f7176b.invoke(new C0497b(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        l.e("backEvent", backEvent);
        this.f7175a.invoke(new C0497b(backEvent));
    }
}
