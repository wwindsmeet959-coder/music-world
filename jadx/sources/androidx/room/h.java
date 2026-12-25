package androidx.room;

import Q2.AbstractC0174s;
import Q2.AbstractC0180y;
import Q2.C0164h;
import Q2.O;
import Q2.P;
import android.os.CancellationSignal;
import java.util.Map;
import java.util.concurrent.Callable;
import p013d1.S;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static final Object a(v vVar, CancellationSignal cancellationSignal, Callable callable, p079u2.d dVar) {
        if (vVar.isOpenInternal() && vVar.inTransaction()) {
            return callable.call();
        }
        if (dVar.getContext().f(B.f6977d) != null) {
            throw new ClassCastException();
        }
        AbstractC0174s abstractC0174sC = c(vVar);
        C0164h c0164h = new C0164h(1, S.m(dVar));
        c0164h.r();
        c0164h.t(new A.w(cancellationSignal, AbstractC0180y.q(P.f2929d, abstractC0174sC, null, new g(callable, c0164h, null), 2), 13));
        return c0164h.q();
    }

    public static final Object b(v vVar, Callable callable, p079u2.d dVar) {
        if (vVar.isOpenInternal() && vVar.inTransaction()) {
            return callable.call();
        }
        if (dVar.getContext().f(B.f6977d) != null) {
            throw new ClassCastException();
        }
        Map<String, Object> backingFieldMap = vVar.getBackingFieldMap();
        Object o4 = backingFieldMap.get("TransactionDispatcher");
        if (o4 == null) {
            o4 = new O(vVar.getTransactionExecutor());
            backingFieldMap.put("TransactionDispatcher", o4);
        }
        return AbstractC0180y.y((AbstractC0174s) o4, new f(callable, null), dVar);
    }

    public static final AbstractC0174s c(v vVar) {
        Map<String, Object> backingFieldMap = vVar.getBackingFieldMap();
        Object o4 = backingFieldMap.get("QueryDispatcher");
        if (o4 == null) {
            o4 = new O(vVar.getQueryExecutor());
            backingFieldMap.put("QueryDispatcher", o4);
        }
        return (AbstractC0174s) o4;
    }

    public static String d(String str, String str2) {
        E2.l.e("tableName", str);
        E2.l.e("triggerType", str2);
        return "`room_table_modification_trigger_" + str + '_' + str2 + '`';
    }
}
