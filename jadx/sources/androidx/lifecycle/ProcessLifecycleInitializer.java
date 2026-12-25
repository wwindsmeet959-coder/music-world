package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements B1.b {
    @Override // B1.b
    public final List a() {
        return p067r2.t.f10570d;
    }

    @Override // B1.b
    public final Object b(Context context) {
        E2.l.e("context", context);
        B1.a aVarC = B1.a.c(context);
        E2.l.d("getInstance(context)", aVarC);
        if (!aVarC.f351b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if (!AbstractC0423q.f6253a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            E2.l.c("null cannot be cast to non-null type android.app.Application", applicationContext);
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new C0422p());
        }
        A a3 = A.f6159l;
        a3.getClass();
        a3.f6164h = new Handler();
        a3.f6165i.l(EnumC0420n.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        E2.l.c("null cannot be cast to non-null type android.app.Application", applicationContext2);
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new C0431z(a3));
        return a3;
    }
}
