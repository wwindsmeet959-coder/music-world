package U2;

import T2.E;
import T2.O;

/* JADX INFO: loaded from: classes.dex */
public final class z extends E implements O {
    @Override // T2.O
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.f3415k;
            E2.l.b(objArr);
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.f3416l + ((long) ((int) ((o() + ((long) this.f3418n)) - this.f3416l)))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    public final void v(int i4) {
        synchronized (this) {
            Object[] objArr = this.f3415k;
            E2.l.b(objArr);
            j(Integer.valueOf(((Number) objArr[((int) ((this.f3416l + ((long) ((int) ((o() + ((long) this.f3418n)) - this.f3416l)))) - 1)) & (objArr.length - 1)]).intValue() + i4));
        }
    }
}
