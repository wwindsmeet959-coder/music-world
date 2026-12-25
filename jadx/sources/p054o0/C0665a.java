package p054o0;

import B.j;
import E2.l;

/* JADX INFO: renamed from: o0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0665a implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9447b;

    public C0665a(int i4) {
        this.f9447b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C0665a.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        l.c("null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIconType", obj);
        return this.f9447b == ((C0665a) obj).f9447b;
    }

    public final int hashCode() {
        return this.f9447b;
    }

    public final String toString() {
        return j.l(new StringBuilder("AndroidPointerIcon(type="), this.f9447b, ')');
    }
}
