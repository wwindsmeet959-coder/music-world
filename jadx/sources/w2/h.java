package w2;

import E2.l;
import E2.x;
import E2.y;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends g implements E2.i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12229d;

    public h(int i4, p079u2.d dVar) {
        super(dVar);
        this.f12229d = i4;
    }

    @Override // E2.i
    public final int getArity() {
        return this.f12229d;
    }

    @Override // w2.a
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        x.f882a.getClass();
        String strA = y.a(this);
        l.d("renderLambdaToString(...)", strA);
        return strA;
    }
}
