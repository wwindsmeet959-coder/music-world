package h3;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8225a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String[] f8226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f8227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8228d;

    public final j a() {
        return new j(this.f8225a, this.f8228d, this.f8226b, this.f8227c);
    }

    public final void b(h... hVarArr) {
        E2.l.e("cipherSuites", hVarArr);
        if (!this.f8225a) {
            throw new IllegalArgumentException("no cipher suites for cleartext connections");
        }
        ArrayList arrayList = new ArrayList(hVarArr.length);
        for (h hVar : hVarArr) {
            arrayList.add(hVar.f8224a);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        c((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final void c(String... strArr) {
        E2.l.e("cipherSuites", strArr);
        if (!this.f8225a) {
            throw new IllegalArgumentException("no cipher suites for cleartext connections");
        }
        if (strArr.length == 0) {
            throw new IllegalArgumentException("At least one cipher suite is required");
        }
        this.f8226b = (String[]) strArr.clone();
    }

    public final void d(z... zVarArr) {
        if (!this.f8225a) {
            throw new IllegalArgumentException("no TLS versions for cleartext connections");
        }
        ArrayList arrayList = new ArrayList(zVarArr.length);
        for (z zVar : zVarArr) {
            arrayList.add(zVar.f8376d);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        e((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final void e(String... strArr) {
        E2.l.e("tlsVersions", strArr);
        if (!this.f8225a) {
            throw new IllegalArgumentException("no TLS versions for cleartext connections");
        }
        if (strArr.length == 0) {
            throw new IllegalArgumentException("At least one TLS version is required");
        }
        this.f8227c = (String[]) strArr.clone();
    }
}
