package androidx.datastore.preferences.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class C extends E {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Class f5997c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    public static List d(int i4, long j4, Object obj) {
        List list;
        List list2 = (List) r0.f6130c.i(j4, obj);
        if (list2.isEmpty()) {
            List a3 = list2 instanceof B ? new A(i4) : new ArrayList(i4);
            r0.s(j4, obj, a3);
            return a3;
        }
        if (f5997c.isAssignableFrom(list2.getClass())) {
            ArrayList arrayList = new ArrayList(list2.size() + i4);
            arrayList.addAll(list2);
            r0.s(j4, obj, arrayList);
            list = arrayList;
        } else {
            if (!(list2 instanceof m0)) {
                return list2;
            }
            A a4 = new A(list2.size() + i4);
            a4.addAll((m0) list2);
            r0.s(j4, obj, a4);
            list = a4;
        }
        return list;
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public final void a(long j4, Object obj) {
        Object objUnmodifiableList;
        List list = (List) r0.f6130c.i(j4, obj);
        if (list instanceof B) {
            objUnmodifiableList = ((B) list).d();
        } else {
            if (f5997c.isAssignableFrom(list.getClass())) {
                return;
            } else {
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
        }
        r0.s(j4, obj, objUnmodifiableList);
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public final void b(long j4, Object obj, Object obj2) {
        List list = (List) r0.f6130c.i(j4, obj2);
        List listD = d(list.size(), j4, obj);
        int size = listD.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listD.addAll(list);
        }
        if (size > 0) {
            list = listD;
        }
        r0.s(j4, obj, list);
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public final List c(long j4, Object obj) {
        return d(10, j4, obj);
    }
}
