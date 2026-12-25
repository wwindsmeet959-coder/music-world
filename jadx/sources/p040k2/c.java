package p040k2;

import I0.C0091h;
import T1.l;
import T1.m;
import T1.n;
import Z1.E0;
import androidx.lifecycle.K;
import androidx.lifecycle.N;
import androidx.lifecycle.T;
import androidx.lifecycle.V;
import java.io.Closeable;
import java.util.Map;
import p013d1.L;
import p036j2.d;

/* JADX INFO: loaded from: classes.dex */
public final class c implements V {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p066r1.b f8661d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, Boolean> f8662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final V f8663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final V f8664c;

    public class a implements p066r1.b {
    }

    public class b implements V {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f8665a;

        public b(d dVar) {
            this.f8665a = dVar;
        }

        private <T extends T> T d(p029h2.d dVar, Class<T> cls, p066r1.c cVar) {
            p060p2.a aVar = (p060p2.a) new p056o2.b(E0.h(1, new Object[]{"V1.S2", ((n) ((InterfaceC0001c) p021f2.a.a(dVar, InterfaceC0001c.class))).f3394a}, null)).get(cls);
            D2.c cVar2 = (D2.c) cVar.a(c.f8661d);
            ((InterfaceC0001c) p021f2.a.a(dVar, InterfaceC0001c.class)).getClass();
            Object obj = E0.f5402j.get(cls);
            if (obj == null) {
                if (cVar2 != null) {
                    throw new IllegalStateException("Found creation callback but class " + cls.getName() + " does not have an assisted factory specified in @HiltViewModel.");
                }
                if (aVar != null) {
                    return (T) aVar.get();
                }
                throw new IllegalStateException("Expected the @HiltViewModel-annotated class " + cls.getName() + " to be available in the multi-binding of @HiltViewModelMap but none was found.");
            }
            if (aVar != null) {
                throw new AssertionError("Found the @HiltViewModel-annotated class " + cls.getName() + " in both the multi-bindings of @HiltViewModelMap and @HiltViewModelAssistedMap.");
            }
            if (cVar2 != null) {
                return (T) cVar2.invoke(obj);
            }
            throw new IllegalStateException("Found @HiltViewModel-annotated class " + cls.getName() + " using @AssistedInject but no creation callback was provided in CreationExtras.");
        }

        @Override // androidx.lifecycle.V
        public <T extends T> T c(Class<T> cls, p066r1.c cVar) {
            final e eVar = new e();
            d dVar = this.f8665a;
            K kD = N.d(cVar);
            C0091h c0091h = (C0091h) dVar;
            c0091h.getClass();
            c0091h.f1745f = kD;
            c0091h.f1746g = eVar;
            L.e((K) c0091h.f1745f, K.class);
            L.e((p025g2.c) c0091h.f1746g, p025g2.c.class);
            n nVar = new n();
            nVar.f3394a = new m((l) c0091h.f1744e);
            T t4 = (T) d(nVar, cls, cVar);
            t4.a(new Closeable() { // from class: k2.d
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    eVar.a();
                }
            });
            return t4;
        }
    }

    /* JADX INFO: renamed from: k2.c$c, reason: collision with other inner class name */
    public interface InterfaceC0001c {
    }

    public c(Map<Class<?>, Boolean> map, V v4, d dVar) {
        this.f8662a = map;
        this.f8663b = v4;
        this.f8664c = new b(dVar);
    }

    @Override // androidx.lifecycle.V
    public <T extends T> T a(Class<T> cls) {
        return this.f8662a.containsKey(cls) ? (T) this.f8664c.a(cls) : (T) this.f8663b.a(cls);
    }

    @Override // androidx.lifecycle.V
    public <T extends T> T c(Class<T> cls, p066r1.c cVar) {
        return this.f8662a.containsKey(cls) ? (T) this.f8664c.c(cls, cVar) : (T) this.f8663b.c(cls, cVar);
    }
}
