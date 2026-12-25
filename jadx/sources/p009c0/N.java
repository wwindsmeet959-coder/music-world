package p009c0;

import E2.l;
import T2.I;
import android.graphics.Paint;
import android.graphics.Shader;
import p005b0.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class N extends AbstractC0514p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Shader f7233e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f7234f = 9205357640488583168L;

    public abstract Shader M(long j4);

    @Override // p009c0.AbstractC0514p
    public final void l(float f4, long j4, I i4) {
        Shader shaderM = this.f7233e;
        if (shaderM == null || !f.a(this.f7234f, j4)) {
            if (f.f(j4)) {
                shaderM = null;
                this.f7233e = null;
                this.f7234f = 9205357640488583168L;
            } else {
                shaderM = M(j4);
                this.f7233e = shaderM;
                this.f7234f = j4;
            }
        }
        long jC = AbstractC0514p.c(((Paint) i4.f3430b).getColor());
        long j5 = C0518u.f7293b;
        if (!C0518u.d(jC, j5)) {
            i4.e(j5);
        }
        if (!l.a((Shader) i4.f3431c, shaderM)) {
            i4.h(shaderM);
        }
        if (((Paint) i4.f3430b).getAlpha() / 255.0f == f4) {
            return;
        }
        i4.c(f4);
    }
}
