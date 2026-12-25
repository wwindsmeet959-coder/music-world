package p044l2;

import A.A;
import E2.x;
import T1.i;
import T1.l;
import android.content.Context;
import androidx.lifecycle.InterfaceC0416j;
import androidx.lifecycle.T;
import androidx.lifecycle.V;
import androidx.lifecycle.X;
import androidx.lifecycle.Y;
import p013d1.L;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public final class b implements p052n2.b<p029h2.b> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Y f8839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f8840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile p029h2.b f8841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f8842g = new Object();

    public class a implements V {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f8843a;

        public a(Context context) {
            this.f8843a = context;
        }

        @Override // androidx.lifecycle.V
        public <T extends T> T c(Class<T> cls, p066r1.c cVar) {
            f fVar = new f(cVar);
            A a3 = new A(((l) ((InterfaceC0003b) p025g2.b.a(this.f8843a, InterfaceC0003b.class))).f3378b, 8);
            a3.f2f = fVar;
            L.e((f) a3.f2f, f.class);
            return new c(new i((l) a3.f1e), fVar);
        }
    }

    /* JADX INFO: renamed from: l2.b$b, reason: collision with other inner class name */
    public interface InterfaceC0003b {
    }

    public static final class c extends T {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p029h2.b f8845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final f f8846c;

        public c(p029h2.b bVar, f fVar) {
            this.f8845b = bVar;
            this.f8846c = fVar;
        }

        @Override // androidx.lifecycle.T
        public void e() {
            ((p040k2.e) ((p025g2.a) ((i) ((d) p021f2.a.a(this.f8845b, d.class))).f3373c.get())).a();
        }

        public p029h2.b f() {
            return this.f8845b;
        }

        public f g() {
            return this.f8846c;
        }
    }

    public interface d {
    }

    public static abstract class e {
        public static p025g2.a a() {
            return new p040k2.e();
        }
    }

    public b(p008c.l lVar) {
        this.f8839d = lVar;
        this.f8840e = lVar;
    }

    private p029h2.b a() {
        X xD = d(this.f8839d, this.f8840e);
        xD.getClass();
        return ((c) xD.a(x.a(c.class))).f();
    }

    private X d(Y y3, Context context) {
        a aVar = new a(context);
        E2.l.e("owner", y3);
        return new X(((p008c.l) y3).d(), aVar, y3 instanceof InterfaceC0416j ? ((p008c.l) ((InterfaceC0416j) y3)).c() : p066r1.a.f10549b);
    }

    /* JADX DEBUG: Method merged with bridge method: generatedComponent()Ljava/lang/Object; */
    @Override // p052n2.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p029h2.b generatedComponent() {
        if (this.f8841f == null) {
            synchronized (this.f8842g) {
                try {
                    if (this.f8841f == null) {
                        this.f8841f = a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f8841f;
    }

    public f c() {
        X xD = d(this.f8839d, this.f8840e);
        xD.getClass();
        return ((c) xD.a(x.a(c.class))).g();
    }
}
