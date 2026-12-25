package w2;

import E2.l;
import E2.x;
import E2.y;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends c implements E2.i {
    private final int arity;

    public i(int i4, p079u2.d dVar) {
        super(dVar);
        this.arity = i4;
    }

    @Override // E2.i
    public int getArity() {
        return this.arity;
    }

    @Override // w2.a
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        x.f882a.getClass();
        String strA = y.a(this);
        l.d("renderLambdaToString(...)", strA);
        return strA;
    }
}
