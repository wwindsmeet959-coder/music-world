package androidx.lifecycle;

import android.view.View;
import com.ar.music.app.R;

/* JADX INFO: loaded from: classes.dex */
public final class Z extends E2.m implements D2.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Z f6230f = new Z(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Z f6231g = new Z(1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Z f6232h = new Z(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Z f6233i = new Z(1, 3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f6234e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Z(int i4, int i5) {
        super(i4);
        this.f6234e = i5;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f6234e) {
            case 0:
                View view = (View) obj;
                E2.l.e("currentView", view);
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            case 1:
                View view2 = (View) obj;
                E2.l.e("viewParent", view2);
                Object tag = view2.getTag(R.id.view_tree_lifecycle_owner);
                if (tag instanceof InterfaceC0425t) {
                    return (InterfaceC0425t) tag;
                }
                return null;
            case 2:
                View view3 = (View) obj;
                E2.l.e("view", view3);
                Object parent2 = view3.getParent();
                if (parent2 instanceof View) {
                    return (View) parent2;
                }
                return null;
            default:
                View view4 = (View) obj;
                E2.l.e("view", view4);
                Object tag2 = view4.getTag(R.id.view_tree_view_model_store_owner);
                if (tag2 instanceof Y) {
                    return (Y) tag2;
                }
                return null;
        }
    }
}
