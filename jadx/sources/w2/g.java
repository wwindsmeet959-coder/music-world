package w2;

import p079u2.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends a {
    public g(p079u2.d dVar) {
        super(dVar);
        if (dVar != null && dVar.getContext() != j.f11434d) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // p079u2.d
    public final p079u2.i getContext() {
        return j.f11434d;
    }
}
