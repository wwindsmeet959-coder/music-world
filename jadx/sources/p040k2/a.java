package p040k2;

import I0.C0091h;
import T1.g;
import Z1.E0;
import androidx.lifecycle.V;
import java.util.Map;
import p008c.l;
import p036j2.d;
import p052n2.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: k2.a$a, reason: collision with other inner class name */
    public interface InterfaceC0000a {
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<Class<?>, Boolean> f8659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f8660b;

        public b(Map<Class<?>, Boolean> map, d dVar) {
            this.f8659a = map;
            this.f8660b = dVar;
        }

        private V b(V v4) {
            return new c(this.f8659a, (V) c.a(v4), this.f8660b);
        }

        public V a(l lVar, V v4) {
            return b(v4);
        }
    }

    public static V a(l lVar, V v4) {
        g gVar = (g) ((InterfaceC0000a) p021f2.a.a(lVar, InterfaceC0000a.class));
        gVar.getClass();
        return p040k2.b.a(new p056o2.b(E0.h(1, new Object[]{"V1.S2", Boolean.TRUE}, null)), new C0091h(gVar.f3369a, gVar.f3370b, 9)).a(lVar, v4);
    }
}
