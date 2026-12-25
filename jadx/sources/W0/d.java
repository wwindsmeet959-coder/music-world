package W0;

import android.graphics.Matrix;
import android.view.View;
import java.util.ArrayList;
import p009c0.AbstractC0514p;
import p009c0.D;
import p081v0.InterfaceC0861a0;
import p081v0.K;

/* JADX INFO: loaded from: classes.dex */
public final class d implements InterfaceC0861a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f5158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f5159b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public d(ArrayList arrayList, ArrayList arrayList2) {
        int size = arrayList.size();
        this.f5159b = new int[size];
        this.f5158a = new float[size];
        for (int i4 = 0; i4 < size; i4++) {
            this.f5159b[i4] = ((Integer) arrayList.get(i4)).intValue();
            this.f5158a[i4] = ((Float) arrayList2.get(i4)).floatValue();
        }
    }

    @Override // p081v0.InterfaceC0861a0
    public void a(View view, float[] fArr) {
        D.d(fArr);
        b(view, fArr);
    }

    public void b(View view, float[] fArr) {
        Object parent = view.getParent();
        boolean z3 = parent instanceof View;
        float[] fArr2 = this.f5158a;
        if (z3) {
            b((View) parent, fArr);
            float f4 = -view.getScrollX();
            float f5 = -view.getScrollY();
            D.d(fArr2);
            D.h(fArr2, f4, f5, 0.0f);
            K.s(fArr, fArr2);
            float left = view.getLeft();
            float top = view.getTop();
            D.d(fArr2);
            D.h(fArr2, left, top, 0.0f);
            K.s(fArr, fArr2);
        } else {
            int[] iArr = this.f5159b;
            view.getLocationInWindow(iArr);
            float f6 = -view.getScrollX();
            float f7 = -view.getScrollY();
            D.d(fArr2);
            D.h(fArr2, f6, f7, 0.0f);
            K.s(fArr, fArr2);
            float f8 = iArr[0];
            float f9 = iArr[1];
            D.d(fArr2);
            D.h(fArr2, f8, f9, 0.0f);
            K.s(fArr, fArr2);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        AbstractC0514p.z(matrix, fArr2);
        K.s(fArr, fArr2);
    }

    public d(int i4, int i5) {
        this.f5159b = new int[]{i4, i5};
        this.f5158a = new float[]{0.0f, 1.0f};
    }

    public d(int i4, int i5, int i6) {
        this.f5159b = new int[]{i4, i5, i6};
        this.f5158a = new float[]{0.0f, 0.5f, 1.0f};
    }

    public d(float[] fArr) {
        this.f5158a = fArr;
        this.f5159b = new int[2];
    }
}
