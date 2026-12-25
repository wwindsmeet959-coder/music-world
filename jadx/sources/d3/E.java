package d3;

import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes.dex */
public abstract class E implements SerialDescriptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SerialDescriptor f7569a;

    public E(SerialDescriptor serialDescriptor) {
        this.f7569a = serialDescriptor;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int a(String str) {
        E2.l.e("name", str);
        Integer numT0 = N2.v.t0(str);
        if (numT0 != null) {
            return numT0.intValue();
        }
        throw new IllegalArgumentException(str.concat(" is not a valid list index"));
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final p3.d c() {
        return b3.h.f7112k;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List d() {
        return p067r2.t.f10570d;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int e() {
        return 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e4 = (E) obj;
        return E2.l.a(this.f7569a, e4.f7569a) && E2.l.a(b(), e4.b());
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String f(int i4) {
        return String.valueOf(i4);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean g() {
        return false;
    }

    public final int hashCode() {
        return b().hashCode() + (this.f7569a.hashCode() * 31);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean i() {
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List j(int i4) {
        if (i4 >= 0) {
            return p067r2.t.f10570d;
        }
        StringBuilder sbP = B.j.p("Illegal index ", ", ", i4);
        sbP.append(b());
        sbP.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbP.toString().toString());
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor k(int i4) {
        if (i4 >= 0) {
            return this.f7569a;
        }
        StringBuilder sbP = B.j.p("Illegal index ", ", ", i4);
        sbP.append(b());
        sbP.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbP.toString().toString());
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean l(int i4) {
        if (i4 >= 0) {
            return false;
        }
        StringBuilder sbP = B.j.p("Illegal index ", ", ", i4);
        sbP.append(b());
        sbP.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbP.toString().toString());
    }

    public final String toString() {
        return b() + '(' + this.f7569a + ')';
    }
}
