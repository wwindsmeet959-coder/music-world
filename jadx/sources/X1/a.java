package X1;

import E2.l;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import p005b0.f;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Drawable.Callback {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f5248d;

    public a(b bVar) {
        this.f5248d = bVar;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        l.e("d", drawable);
        b bVar = this.f5248d;
        bVar.f5250i.setValue(Integer.valueOf(((Number) bVar.f5250i.getValue()).intValue() + 1));
        Object obj = d.f5254a;
        Drawable drawable2 = bVar.f5249h;
        bVar.f5251j.setValue(new f((drawable2.getIntrinsicWidth() < 0 || drawable2.getIntrinsicHeight() < 0) ? 9205357640488583168L : p3.d.m(drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight())));
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, q2.f] */
    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j4) {
        l.e("d", drawable);
        l.e("what", runnable);
        ((Handler) d.f5254a.getValue()).postAtTime(runnable, j4);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, q2.f] */
    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        l.e("d", drawable);
        l.e("what", runnable);
        ((Handler) d.f5254a.getValue()).removeCallbacks(runnable);
    }
}
