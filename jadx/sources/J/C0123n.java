package J;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: J.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0123n extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashSet f2038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f2039e = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0116j0 f2040f = C0103d.N(R.d.f3025g, W.f1973g);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0127p f2041g;

    public C0123n(C0127p c0127p, int i4, boolean z3, boolean z4, C0142x c0142x) {
        this.f2041g = c0127p;
        this.f2035a = i4;
        this.f2036b = z3;
        this.f2037c = z4;
    }

    @Override // J.r
    public final void a(C0136u c0136u, R.a aVar) {
        this.f2041g.f2061b.a(c0136u, aVar);
    }

    @Override // J.r
    public final void b() {
        this.f2041g.f2085z--;
    }

    @Override // J.r
    public final boolean c() {
        return this.f2041g.f2061b.c();
    }

    @Override // J.r
    public final boolean d() {
        return this.f2036b;
    }

    @Override // J.r
    public final boolean e() {
        return this.f2037c;
    }

    @Override // J.r
    public final InterfaceC0124n0 f() {
        return (InterfaceC0124n0) this.f2040f.getValue();
    }

    @Override // J.r
    public final int g() {
        return this.f2035a;
    }

    @Override // J.r
    public final p079u2.i h() {
        return this.f2041g.f2061b.h();
    }

    @Override // J.r
    public final void i(C0136u c0136u) {
        C0127p c0127p = this.f2041g;
        c0127p.f2061b.i(c0127p.f2066g);
        c0127p.f2061b.i(c0136u);
    }

    @Override // J.r
    public final void j(Set set) {
        HashSet hashSet = this.f2038d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.f2038d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // J.r
    public final void k(C0127p c0127p) {
        this.f2039e.add(c0127p);
    }

    @Override // J.r
    public final void l(C0136u c0136u) {
        this.f2041g.f2061b.l(c0136u);
    }

    @Override // J.r
    public final void m() {
        this.f2041g.f2085z++;
    }

    @Override // J.r
    public final void n(C0127p c0127p) {
        HashSet<Set> hashSet = this.f2038d;
        if (hashSet != null) {
            for (Set set : hashSet) {
                E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl", c0127p);
                set.remove(c0127p.f2062c);
            }
        }
        LinkedHashSet linkedHashSet = this.f2039e;
        E2.A.a(linkedHashSet);
        linkedHashSet.remove(c0127p);
    }

    @Override // J.r
    public final void o(C0136u c0136u) {
        this.f2041g.f2061b.o(c0136u);
    }

    public final void p() {
        LinkedHashSet<C0127p> linkedHashSet = this.f2039e;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        HashSet hashSet = this.f2038d;
        if (hashSet != null) {
            for (C0127p c0127p : linkedHashSet) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((Set) it.next()).remove(c0127p.f2062c);
                }
            }
        }
        linkedHashSet.clear();
    }
}
