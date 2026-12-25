package v3;

import E2.l;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import p057p.K;
import p064q2.n;
import p067r2.r;
import u3.H;
import u3.J;
import u3.o;
import u3.u;
import u3.v;
import u3.z;

/* JADX INFO: loaded from: classes.dex */
public final class f extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final z f12139e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ClassLoader f12140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f12141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f12142d;

    static {
        String str = z.f11529e;
        f12139e = p078u1.c.h("/", false);
    }

    public f(ClassLoader classLoader) {
        v vVar = o.f11508a;
        l.e("systemFileSystem", vVar);
        this.f12140b = classLoader;
        this.f12141c = vVar;
        this.f12142d = p064q2.a.d(new K(12, this));
    }

    @Override // u3.o
    public final void b(z zVar) throws IOException {
        throw new IOException(this + " is read-only");
    }

    @Override // u3.o
    public final void c(z zVar) throws IOException {
        l.e("path", zVar);
        throw new IOException(this + " is read-only");
    }

    @Override // u3.o
    public final List f(z zVar) throws FileNotFoundException {
        l.e("dir", zVar);
        z zVar2 = f12139e;
        zVar2.getClass();
        String strP = c.b(zVar2, zVar, true).d(zVar2).f11530d.p();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z3 = false;
        for (p064q2.i iVar : (List) this.f12142d.getValue()) {
            o oVar = (o) iVar.f10128d;
            z zVar3 = (z) iVar.f10129e;
            try {
                List listF = oVar.f(zVar3.e(strP));
                ArrayList<z> arrayList = new ArrayList();
                for (Object obj : listF) {
                    if (p078u1.c.c((z) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(p067r2.n.y(arrayList, 10));
                for (z zVar4 : arrayList) {
                    l.e("<this>", zVar4);
                    String strReplace = N2.o.O0(zVar4.f11530d.p(), zVar3.f11530d.p()).replace('\\', '/');
                    l.d("replace(...)", strReplace);
                    arrayList2.add(zVar2.e(strReplace));
                }
                r.B(arrayList2, linkedHashSet);
                z3 = true;
            } catch (IOException unused) {
            }
        }
        if (z3) {
            return p067r2.l.Y(linkedHashSet);
        }
        throw new FileNotFoundException("file not found: " + zVar);
    }

    @Override // u3.o
    public final u3.n h(z zVar) {
        l.e("path", zVar);
        if (!p078u1.c.c(zVar)) {
            return null;
        }
        z zVar2 = f12139e;
        zVar2.getClass();
        String strP = c.b(zVar2, zVar, true).d(zVar2).f11530d.p();
        for (p064q2.i iVar : (List) this.f12142d.getValue()) {
            u3.n nVarH = ((o) iVar.f10128d).h(((z) iVar.f10129e).e(strP));
            if (nVarH != null) {
                return nVarH;
            }
        }
        return null;
    }

    @Override // u3.o
    public final u i(z zVar) throws FileNotFoundException {
        if (!p078u1.c.c(zVar)) {
            throw new FileNotFoundException("file not found: " + zVar);
        }
        z zVar2 = f12139e;
        zVar2.getClass();
        String strP = c.b(zVar2, zVar, true).d(zVar2).f11530d.p();
        for (p064q2.i iVar : (List) this.f12142d.getValue()) {
            try {
                return ((o) iVar.f10128d).i(((z) iVar.f10129e).e(strP));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + zVar);
    }

    @Override // u3.o
    public final H j(z zVar) throws IOException {
        l.e("file", zVar);
        throw new IOException(this + " is read-only");
    }

    @Override // u3.o
    public final J k(z zVar) throws IOException {
        l.e("file", zVar);
        if (!p078u1.c.c(zVar)) {
            throw new FileNotFoundException("file not found: " + zVar);
        }
        z zVar2 = f12139e;
        zVar2.getClass();
        URL resource = this.f12140b.getResource(c.b(zVar2, zVar, false).d(zVar2).f11530d.p());
        if (resource == null) {
            throw new FileNotFoundException("file not found: " + zVar);
        }
        URLConnection uRLConnectionOpenConnection = resource.openConnection();
        if (uRLConnectionOpenConnection instanceof JarURLConnection) {
            ((JarURLConnection) uRLConnectionOpenConnection).setUseCaches(false);
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        l.d("getInputStream(...)", inputStream);
        return p013d1.r.o(inputStream);
    }
}
