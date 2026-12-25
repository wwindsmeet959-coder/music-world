package p081v0;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewParent;
import p009c0.AbstractC0514p;

/* JADX INFO: renamed from: v0.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0863b0 implements InterfaceC0861a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f11866a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f11867b = new int[2];

    @Override // p081v0.InterfaceC0861a0
    public void a(View view, float[] fArr) {
        Matrix matrix = this.f11866a;
        matrix.reset();
        view.transformMatrixToGlobal(matrix);
        ViewParent parent = view.getParent();
        while (parent instanceof View) {
            view = parent;
            parent = view.getParent();
        }
        int[] iArr = this.f11867b;
        view.getLocationOnScreen(iArr);
        int i4 = iArr[0];
        int i5 = iArr[1];
        view.getLocationInWindow(iArr);
        matrix.postTranslate(iArr[0] - i4, iArr[1] - i5);
        AbstractC0514p.z(matrix, fArr);
    }
}
