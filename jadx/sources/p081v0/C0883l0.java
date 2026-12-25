package p081v0;

import E2.l;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import com.ar.music.app.R;
import p009c0.AbstractC0502d;
import p009c0.r;

/* JADX INFO: renamed from: v0.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0883l0 extends ViewGroup {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11951d;

    public C0883l0(Context context) {
        super(context);
        setClipChildren(false);
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    public final void a(r rVar, P0 p4, long j4) {
        super.drawChild(AbstractC0502d.a(rVar), p4, j4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int childCount = super.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            l.c("null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer", childAt);
            if (((P0) childAt).f11808k) {
                this.f11951d = true;
                try {
                    super.dispatchDraw(canvas);
                    return;
                } finally {
                    this.f11951d = false;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
        if (this.f11951d) {
            return super.getChildCount();
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }
}
