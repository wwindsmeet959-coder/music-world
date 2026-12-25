package p044l2;

import A.A;
import T1.j;
import T1.l;
import android.app.Application;
import android.app.Service;
import p013d1.L;
import p052n2.b;
import p052n2.c;

/* JADX INFO: loaded from: classes.dex */
public final class g implements b<Object> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Service f8853d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f8854e;

    public interface a {
    }

    public g(Service service) {
        this.f8853d = service;
    }

    private Object a() {
        Application application = this.f8853d.getApplication();
        c.b(application instanceof b, "Hilt service must be attached to an @HiltAndroidApp Application. Found: %s", application.getClass());
        A a3 = new A(((l) ((a) p021f2.a.a(application, a.class))).f3378b, 9);
        Service service = this.f8853d;
        service.getClass();
        a3.f2f = service;
        L.e((Service) a3.f2f, Service.class);
        return new j((l) a3.f1e);
    }

    @Override // p052n2.b
    public Object generatedComponent() {
        if (this.f8854e == null) {
            this.f8854e = a();
        }
        return this.f8854e;
    }
}
