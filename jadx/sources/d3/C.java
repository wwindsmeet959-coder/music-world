package d3;

import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes.dex */
public final class C implements SerialDescriptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SerialDescriptor f7564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SerialDescriptor f7565c;

    public C(String str, SerialDescriptor serialDescriptor, SerialDescriptor serialDescriptor2) {
        this.f7563a = str;
        this.f7564b = serialDescriptor;
        this.f7565c = serialDescriptor2;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int a(String str) {
        E2.l.e("name", str);
        Integer numT0 = N2.v.t0(str);
        if (numT0 != null) {
            return numT0.intValue();
        }
        throw new IllegalArgumentException(str.concat(" is not a valid map index"));
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String b() {
        return this.f7563a;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final p3.d c() {
        return b3.h.f7113l;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List d() {
        return p067r2.t.f10570d;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int e() {
        return 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c4 = (C) obj;
        return E2.l.a(this.f7563a, c4.f7563a) && E2.l.a(this.f7564b, c4.f7564b) && E2.l.a(this.f7565c, c4.f7565c);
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
        return this.f7565c.hashCode() + ((this.f7564b.hashCode() + (this.f7563a.hashCode() * 31)) * 31);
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
        throw new IllegalArgumentException(B.j.n(B.j.p("Illegal index ", ", ", i4), this.f7563a, " expects only non-negative indices").toString());
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor k(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException(B.j.n(B.j.p("Illegal index ", ", ", i4), this.f7563a, " expects only non-negative indices").toString());
        }
        int i5 = i4 % 2;
        if (i5 == 0) {
            return this.f7564b;
        }
        if (i5 == 1) {
            return this.f7565c;
        }
        throw new IllegalStateException("Unreached");
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean l(int i4) {
        if (i4 >= 0) {
            return false;
        }
        throw new IllegalArgumentException(B.j.n(B.j.p("Illegal index ", ", ", i4), this.f7563a, " expects only non-negative indices").toString());
    }

    public final String toString() {
        return this.f7563a + '(' + this.f7564b + ", " + this.f7565c + ')';
    }
}
