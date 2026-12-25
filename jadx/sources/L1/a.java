package L1;

import P1.m;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2523a;

    public a(boolean z3) {
        this.f2523a = z3;
    }

    @Override // L1.b
    public final String a(Object obj, m mVar) {
        File file = (File) obj;
        if (!this.f2523a) {
            return file.getPath();
        }
        return file.getPath() + ':' + file.lastModified();
    }
}
