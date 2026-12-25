package F;

import android.content.Context;
import android.view.ViewGroup;
import com.ar.music.app.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class r extends ViewGroup {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f968f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final A.A f969g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f970h;

    public r(Context context) {
        super(context);
        this.f966d = 5;
        ArrayList arrayList = new ArrayList();
        this.f967e = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f968f = arrayList2;
        this.f969g = new A.A(1);
        setClipChildren(false);
        u uVar = new u(context);
        addView(uVar);
        arrayList.add(uVar);
        arrayList2.add(uVar);
        this.f970h = 1;
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    public final u a(s sVar) {
        A.A a3 = this.f969g;
        u uVar = (u) ((LinkedHashMap) a3.f1e).get(sVar);
        if (uVar != null) {
            return uVar;
        }
        ArrayList arrayList = this.f968f;
        E2.l.e("<this>", arrayList);
        u uVar2 = (u) (arrayList.isEmpty() ? null : arrayList.remove(0));
        LinkedHashMap linkedHashMap = (LinkedHashMap) a3.f1e;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) a3.f2f;
        if (uVar2 == null) {
            int i4 = this.f970h;
            ArrayList arrayList2 = this.f967e;
            if (i4 > p067r2.m.t(arrayList2)) {
                uVar2 = new u(getContext());
                addView(uVar2);
                arrayList2.add(uVar2);
            } else {
                uVar2 = (u) arrayList2.get(this.f970h);
                s sVar2 = (s) linkedHashMap2.get(uVar2);
                if (sVar2 != null) {
                    sVar2.i0();
                    u uVar3 = (u) linkedHashMap.get(sVar2);
                    if (uVar3 != null) {
                    }
                    linkedHashMap.remove(sVar2);
                    uVar2.c();
                }
            }
            int i5 = this.f970h;
            if (i5 < this.f966d - 1) {
                this.f970h = i5 + 1;
            } else {
                this.f970h = 0;
            }
        }
        linkedHashMap.put(sVar, uVar2);
        linkedHashMap2.put(uVar2, sVar);
        return uVar2;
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
