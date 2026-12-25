package V;

/* JADX INFO: loaded from: classes.dex */
public interface o extends q {
    @Override // V.q
    default Object a(Object obj, D2.e eVar) {
        return eVar.invoke(obj, this);
    }

    @Override // V.q
    default boolean b(D2.c cVar) {
        return ((Boolean) cVar.invoke(this)).booleanValue();
    }
}
