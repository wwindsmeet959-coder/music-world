package J1;

import android.webkit.MimeTypeMap;
import java.io.File;
import u3.o;
import u3.z;

/* JADX INFO: loaded from: classes.dex */
public final class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f2305a;

    public h(File file) {
        this.f2305a = file;
    }

    @Override // J1.g
    public final Object a(p079u2.d dVar) {
        String str = z.f11529e;
        File file = this.f2305a;
        H1.m mVar = new H1.m(p078u1.c.i(file), o.f11508a, null, null);
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String name = file.getName();
        E2.l.d("getName(...)", name);
        return new m(mVar, singleton.getMimeTypeFromExtension(N2.o.X0(name, '.', "")), H1.f.f1466f);
    }
}
