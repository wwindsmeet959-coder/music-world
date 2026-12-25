package p069s0;

import java.util.ArrayList;
import java.util.List;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public interface H {
    default int a(InterfaceC0766o interfaceC0766o, List list, int i4) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            arrayList.add(new C0762k((G) list.get(i5), 1, 2, 0));
        }
        return e(new C0768q(interfaceC0766o, interfaceC0766o.getLayoutDirection()), arrayList, l.e(i4, 0, 13)).d();
    }

    default int b(InterfaceC0766o interfaceC0766o, List list, int i4) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            int i6 = 1;
            arrayList.add(new C0762k((G) list.get(i5), i6, i6, 0));
        }
        return e(new C0768q(interfaceC0766o, interfaceC0766o.getLayoutDirection()), arrayList, l.e(0, i4, 7)).k();
    }

    I e(J j4, List list, long j5);

    default int f(InterfaceC0766o interfaceC0766o, List list, int i4) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            arrayList.add(new C0762k((G) list.get(i5), 2, 1, 0));
        }
        return e(new C0768q(interfaceC0766o, interfaceC0766o.getLayoutDirection()), arrayList, l.e(0, i4, 7)).k();
    }

    default int j(InterfaceC0766o interfaceC0766o, List list, int i4) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            int i6 = 2;
            arrayList.add(new C0762k((G) list.get(i5), i6, i6, 0));
        }
        return e(new C0768q(interfaceC0766o, interfaceC0766o.getLayoutDirection()), arrayList, l.e(i4, 0, 13)).d();
    }
}
