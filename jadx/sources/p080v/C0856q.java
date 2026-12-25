package p080v;

import E2.l;
import V.p;
import androidx.compose.foundation.lazy.layout.a;
import java.util.ArrayList;
import p077u0.F;
import p077u0.InterfaceC0816o;

/* JADX INFO: renamed from: v.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0856q extends p implements InterfaceC0816o {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public a f11649q;

    @Override // V.p
    public final void A0() {
        this.f11649q.getClass();
    }

    @Override // V.p
    public final void B0() {
        this.f11649q.c();
    }

    @Override // p077u0.InterfaceC0816o
    public final void d(F f4) {
        ArrayList arrayList = this.f11649q.f5780h;
        if (arrayList.size() <= 0) {
            f4.c();
        } else {
            p046m0.a.k(arrayList.get(0));
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0856q) && l.a(this.f11649q, ((C0856q) obj).f11649q);
    }

    public final int hashCode() {
        return this.f11649q.hashCode();
    }

    public final String toString() {
        return "DisplayingDisappearingItemsNode(animator=" + this.f11649q + ')';
    }
}
