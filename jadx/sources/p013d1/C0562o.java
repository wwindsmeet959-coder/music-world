package p013d1;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.ar.music.app.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: d1.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0562o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ArrayList f7535d = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakHashMap f7536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SparseArray f7537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WeakReference f7538c;

    public final View a(View view) {
        int size;
        WeakHashMap weakHashMap = this.f7536a;
        if (weakHashMap != null && weakHashMap.containsKey(view)) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View viewA = a(viewGroup.getChildAt(childCount));
                    if (viewA != null) {
                        return viewA;
                    }
                }
            }
            ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
            if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                arrayList.get(size).getClass();
                throw new ClassCastException();
            }
        }
        return null;
    }
}
