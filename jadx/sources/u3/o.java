package u3;

import java.io.FileNotFoundException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f11508a;

    static {
        v vVar;
        try {
            Class.forName("java.nio.file.Files");
            vVar = new w();
        } catch (ClassNotFoundException unused) {
            vVar = new v();
        }
        f11508a = vVar;
        String str = z.f11529e;
        String property = System.getProperty("java.io.tmpdir");
        E2.l.d("getProperty(...)", property);
        p078u1.c.h(property, false);
        ClassLoader classLoader = v3.f.class.getClassLoader();
        E2.l.d("getClassLoader(...)", classLoader);
        new v3.f(classLoader);
    }

    public final void a(z zVar) {
        p067r2.j<z> jVar = new p067r2.j();
        while (zVar != null && !e(zVar)) {
            jVar.addFirst(zVar);
            zVar = zVar.c();
        }
        for (z zVar2 : jVar) {
            E2.l.e("dir", zVar2);
            b(zVar2);
        }
    }

    public abstract void b(z zVar);

    public abstract void c(z zVar);

    public final void d(z zVar) {
        E2.l.e("path", zVar);
        c(zVar);
    }

    public final boolean e(z zVar) {
        E2.l.e("path", zVar);
        return h(zVar) != null;
    }

    public abstract List f(z zVar);

    public final n g(z zVar) throws FileNotFoundException {
        E2.l.e("path", zVar);
        n nVarH = h(zVar);
        if (nVarH != null) {
            return nVarH;
        }
        throw new FileNotFoundException("no such file: " + zVar);
    }

    public abstract n h(z zVar);

    public abstract u i(z zVar);

    public abstract H j(z zVar);

    public abstract J k(z zVar);
}
