package p044l2;

import I0.C0091h;
import T1.g;
import T1.i;
import android.app.Activity;
import android.app.Application;
import p008c.l;
import p013d1.L;
import p052n2.b;

/* JADX INFO: loaded from: classes.dex */
public class a implements b<Object> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Object f8835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f8836e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final Activity f8837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b<p029h2.b> f8838g;

    /* JADX INFO: renamed from: l2.a$a, reason: collision with other inner class name */
    public interface InterfaceC0002a {
    }

    public a(Activity activity) {
        this.f8837f = activity;
        this.f8838g = new b((l) activity);
    }

    public Object a() {
        String str;
        if (this.f8837f.getApplication() instanceof b) {
            i iVar = (i) ((InterfaceC0002a) p021f2.a.a(this.f8838g, InterfaceC0002a.class));
            C0091h c0091h = new C0091h(iVar.f3371a, iVar.f3372b, 8);
            Activity activity = this.f8837f;
            activity.getClass();
            c0091h.f1746g = activity;
            L.e((Activity) c0091h.f1746g, Activity.class);
            return new g((T1.l) c0091h.f1744e, (i) c0091h.f1745f);
        }
        StringBuilder sb = new StringBuilder("Hilt Activity must be attached to an @HiltAndroidApp Application. ");
        if (Application.class.equals(this.f8837f.getApplication().getClass())) {
            str = "Did you forget to specify your Application's class name in your manifest's <application />'s android:name attribute?";
        } else {
            str = "Found: " + this.f8837f.getApplication().getClass();
        }
        sb.append(str);
        throw new IllegalStateException(sb.toString());
    }

    public final f b() {
        return ((b) this.f8838g).c();
    }

    @Override // p052n2.b
    public Object generatedComponent() {
        if (this.f8835d == null) {
            synchronized (this.f8836e) {
                try {
                    if (this.f8835d == null) {
                        this.f8835d = a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f8835d;
    }
}
