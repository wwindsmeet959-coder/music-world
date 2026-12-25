package V;

/* JADX INFO: loaded from: classes.dex */
public interface q {
    Object a(Object obj, D2.e eVar);

    boolean b(D2.c cVar);

    default q c(q qVar) {
        return qVar == n.f3688a ? this : new k(this, qVar);
    }
}
