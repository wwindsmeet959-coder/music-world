package I1;

import Q2.F;
import android.os.StatFs;
import java.io.File;
import u3.o;
import u3.v;
import u3.z;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z f1778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f1779b = o.f11508a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f1780c = 0.02d;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f1781d = 10485760;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f1782e = 262144000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f1783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final X2.d f1784g;

    public a() {
        X2.e eVar = F.f2914a;
        this.f1784g = X2.d.f5281f;
    }

    public final k a() {
        long jD;
        z zVar = this.f1778a;
        if (zVar == null) {
            throw new IllegalStateException("directory == null");
        }
        if (this.f1780c > 0.0d) {
            try {
                File fileF = zVar.f();
                fileF.mkdir();
                StatFs statFs = new StatFs(fileF.getAbsolutePath());
                jD = E1.b.D((long) (this.f1780c * statFs.getBlockCountLong() * statFs.getBlockSizeLong()), this.f1781d, this.f1782e);
            } catch (Exception unused) {
                jD = this.f1781d;
            }
        } else {
            jD = this.f1783f;
        }
        return new k(jD, this.f1784g, this.f1779b, zVar);
    }
}
