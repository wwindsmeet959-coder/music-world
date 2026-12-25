package p049n;

import P0.b;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9112b;

    public z(float f4, b bVar) {
        this.f9111a = f4;
        float fA = bVar.a();
        float f5 = A.f9020a;
        this.f9112b = fA * 386.0878f * 160.0f * 0.84f;
    }

    public final y a(float f4) {
        double dB = b(f4);
        double d4 = A.f9020a;
        double d5 = d4 - 1.0d;
        return new y(f4, (float) (Math.exp((d4 / d5) * dB) * ((double) (this.f9111a * this.f9112b))), (long) (Math.exp(dB / d5) * 1000.0d));
    }

    public final double b(float f4) {
        float[] fArr = AbstractC0636b.f9031a;
        return Math.log(((double) (Math.abs(f4) * 0.35f)) / ((double) (this.f9111a * this.f9112b)));
    }
}
