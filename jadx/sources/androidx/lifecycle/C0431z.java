package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: renamed from: androidx.lifecycle.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0431z extends AbstractC0414h {
    final /* synthetic */ A this$0;

    /* JADX INFO: renamed from: androidx.lifecycle.z$a */
    public static final class a extends AbstractC0414h {
        final /* synthetic */ A this$0;

        public a(A a3) {
            this.this$0 = a3;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            E2.l.e("activity", activity);
            this.this$0.b();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            E2.l.e("activity", activity);
            A a3 = this.this$0;
            int i4 = a3.f6160d + 1;
            a3.f6160d = i4;
            if (i4 == 1 && a3.f6163g) {
                a3.f6165i.l(EnumC0420n.ON_START);
                a3.f6163g = false;
            }
        }
    }

    public C0431z(A a3) {
        this.this$0 = a3;
    }

    @Override // androidx.lifecycle.AbstractC0414h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        E2.l.e("activity", activity);
        if (Build.VERSION.SDK_INT < 29) {
            int i4 = I.f6195e;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            E2.l.c("null cannot be cast to non-null type androidx.lifecycle.ReportFragment", fragmentFindFragmentByTag);
            ((I) fragmentFindFragmentByTag).f6196d = this.this$0.f6167k;
        }
    }

    @Override // androidx.lifecycle.AbstractC0414h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        E2.l.e("activity", activity);
        A a3 = this.this$0;
        int i4 = a3.f6161e - 1;
        a3.f6161e = i4;
        if (i4 == 0) {
            Handler handler = a3.f6164h;
            E2.l.b(handler);
            handler.postDelayed(a3.f6166j, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        E2.l.e("activity", activity);
        AbstractC0430y.a(activity, new a(this.this$0));
    }

    @Override // androidx.lifecycle.AbstractC0414h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        E2.l.e("activity", activity);
        A a3 = this.this$0;
        int i4 = a3.f6160d - 1;
        a3.f6160d = i4;
        if (i4 == 0 && a3.f6162f) {
            a3.f6165i.l(EnumC0420n.ON_STOP);
            a3.f6163g = true;
        }
    }
}
