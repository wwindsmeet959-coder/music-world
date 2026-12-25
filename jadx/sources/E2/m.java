package E2;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class m implements i, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f874d;

    public m(int i4) {
        this.f874d = i4;
    }

    @Override // E2.i
    public int getArity() {
        return this.f874d;
    }

    public String toString() {
        x.f882a.getClass();
        String strA = y.a(this);
        l.d("renderLambdaToString(...)", strA);
        return strA;
    }
}
