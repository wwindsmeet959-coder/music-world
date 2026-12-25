package F;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import p009c0.C0518u;

/* JADX INFO: loaded from: classes.dex */
public final class H extends RippleDrawable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0518u f903e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f904f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f905g;

    public H(boolean z3) {
        super(ColorStateList.valueOf(-16777216), null, z3 ? new ColorDrawable(-1) : null);
        this.f902d = z3;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public final Rect getDirtyBounds() {
        if (!this.f902d) {
            this.f905g = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        this.f905g = false;
        return dirtyBounds;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isProjected() {
        return this.f905g;
    }
}
