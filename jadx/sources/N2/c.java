package N2;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements M2.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f2622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final E2.m f2625d;

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: D2.e */
    /* JADX WARN: Multi-variable type inference failed */
    public c(CharSequence charSequence, int i4, int i5, D2.e eVar) {
        E2.l.e("input", charSequence);
        this.f2622a = charSequence;
        this.f2623b = i4;
        this.f2624c = i5;
        this.f2625d = (E2.m) eVar;
    }

    @Override // M2.j
    public final Iterator iterator() {
        return new b(this);
    }
}
