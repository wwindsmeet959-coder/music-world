package p081v0;

import D2.e;
import E2.m;
import android.graphics.Matrix;
import p009c0.AbstractC0514p;
import p009c0.D;

/* JADX INFO: renamed from: v0.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0896s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f12003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Matrix f12004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Matrix f12005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f12006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f12007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12008f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12009g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12010h = true;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: D2.e */
    /* JADX WARN: Multi-variable type inference failed */
    public C0896s0(e eVar) {
        this.f12003a = (m) eVar;
    }

    public final float[] a(Object obj) {
        float[] fArrA = this.f12007e;
        if (fArrA == null) {
            fArrA = D.a();
            this.f12007e = fArrA;
        }
        if (this.f12009g) {
            this.f12010h = K.m(b(obj), fArrA);
            this.f12009g = false;
        }
        if (this.f12010h) {
            return fArrA;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [D2.e, E2.m] */
    public final float[] b(Object obj) {
        float[] fArrA = this.f12006d;
        if (fArrA == null) {
            fArrA = D.a();
            this.f12006d = fArrA;
        }
        if (!this.f12008f) {
            return fArrA;
        }
        Matrix matrix = this.f12004b;
        if (matrix == null) {
            matrix = new Matrix();
            this.f12004b = matrix;
        }
        this.f12003a.invoke(obj, matrix);
        Matrix matrix2 = this.f12005c;
        if (matrix2 == null || !matrix.equals(matrix2)) {
            AbstractC0514p.z(matrix, fArrA);
            this.f12004b = matrix2;
            this.f12005c = matrix;
        }
        this.f12008f = false;
        return fArrA;
    }

    public final void c() {
        this.f12008f = true;
        this.f12009g = true;
    }
}
