package p088x1;

import D2.c;
import E2.l;
import E2.m;
import android.view.View;
import com.ar.music.app.R;

/* JADX INFO: loaded from: classes.dex */
public final class g extends m implements c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f12247f = new g(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g f12248g = new g(1, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f12249e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(int i4, int i5) {
        super(i4);
        this.f12249e = i5;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f12249e) {
            case 0:
                View view = (View) obj;
                l.e("view", view);
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            default:
                View view2 = (View) obj;
                l.e("view", view2);
                Object tag = view2.getTag(R.id.view_tree_saved_state_registry_owner);
                if (tag instanceof f) {
                    return (f) tag;
                }
                return null;
        }
    }
}
