package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class I extends Fragment {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f6195e = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public A.G f6196d;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final H Companion = new H();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            E2.l.e("activity", activity);
            activity.registerActivityLifecycleCallbacks(new a());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            E2.l.e("activity", activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            E2.l.e("activity", activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            E2.l.e("activity", activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            E2.l.e("activity", activity);
            int i4 = I.f6195e;
            G.a(activity, EnumC0420n.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            E2.l.e("activity", activity);
            int i4 = I.f6195e;
            G.a(activity, EnumC0420n.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            E2.l.e("activity", activity);
            int i4 = I.f6195e;
            G.a(activity, EnumC0420n.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            E2.l.e("activity", activity);
            int i4 = I.f6195e;
            G.a(activity, EnumC0420n.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            E2.l.e("activity", activity);
            int i4 = I.f6195e;
            G.a(activity, EnumC0420n.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            E2.l.e("activity", activity);
            int i4 = I.f6195e;
            G.a(activity, EnumC0420n.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            E2.l.e("activity", activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            E2.l.e("activity", activity);
            E2.l.e("bundle", bundle);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            E2.l.e("activity", activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            E2.l.e("activity", activity);
        }
    }

    public final void a(EnumC0420n enumC0420n) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            E2.l.d("activity", activity);
            G.a(activity, enumC0420n);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(EnumC0420n.ON_CREATE);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        a(EnumC0420n.ON_DESTROY);
        this.f6196d = null;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        a(EnumC0420n.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        A.G g4 = this.f6196d;
        if (g4 != null) {
            ((A) g4.f30e).b();
        }
        a(EnumC0420n.ON_RESUME);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        A.G g4 = this.f6196d;
        if (g4 != null) {
            A a3 = (A) g4.f30e;
            int i4 = a3.f6160d + 1;
            a3.f6160d = i4;
            if (i4 == 1 && a3.f6163g) {
                a3.f6165i.l(EnumC0420n.ON_START);
                a3.f6163g = false;
            }
        }
        a(EnumC0420n.ON_START);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        a(EnumC0420n.ON_STOP);
    }
}
