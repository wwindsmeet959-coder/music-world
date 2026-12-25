package R;

import E2.l;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3018a;

    public b(int i4) {
        this.f3018a = i4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRef(element = ");
        sb.append(this.f3018a);
        sb.append(")@");
        int iHashCode = hashCode();
        p3.d.q(16);
        String string = Integer.toString(iHashCode, 16);
        l.d("toString(this, checkRadix(radix))", string);
        sb.append(string);
        return sb.toString();
    }
}
