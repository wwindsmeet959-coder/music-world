package androidx.compose.ui.platform;

import E2.l;
import V.p;
import p077u0.S;
import p081v0.J0;

/* JADX INFO: loaded from: classes.dex */
final class TestTagElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5877a;

    public TestTagElement(String str) {
        this.f5877a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TestTagElement)) {
            return false;
        }
        return l.a(this.f5877a, ((TestTagElement) obj).f5877a);
    }

    @Override // p077u0.S
    public final p f() {
        J0 j4 = new J0();
        j4.f11755q = this.f5877a;
        return j4;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        ((J0) pVar).f11755q = this.f5877a;
    }

    public final int hashCode() {
        return this.f5877a.hashCode();
    }
}
