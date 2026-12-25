package p008c;

import D2.c;
import E2.l;
import E2.m;
import android.content.res.Resources;
import android.view.View;
import com.ar.music.app.R;

/* JADX INFO: loaded from: classes.dex */
public final class B extends m implements c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final B f7115f = new B(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final B f7116g = new B(1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final B f7117h = new B(1, 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f7118e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B(int i4, int i5) {
        super(i4);
        this.f7118e = i5;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f7118e) {
            case 0:
                Resources resources = (Resources) obj;
                l.e("resources", resources);
                return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
            case 1:
                View view = (View) obj;
                l.e("it", view);
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            default:
                View view2 = (View) obj;
                l.e("it", view2);
                Object tag = view2.getTag(R.id.view_tree_on_back_pressed_dispatcher_owner);
                if (tag instanceof A) {
                    return (A) tag;
                }
                return null;
        }
    }
}
