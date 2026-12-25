package Q2;

import G1.C0082c;

/* JADX INFO: renamed from: Q2.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0174s extends p079u2.a implements p079u2.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r f2989e = new r(p079u2.e.f11433d, new C0082c(2));

    public AbstractC0174s() {
        super(p079u2.e.f11433d);
    }

    public abstract void R(p079u2.i iVar, Runnable runnable);

    public void S(p079u2.i iVar, Runnable runnable) {
        R(iVar, runnable);
    }

    public boolean T(p079u2.i iVar) {
        return !(this instanceof r0);
    }

    public AbstractC0174s U(int i4, String str) {
        V2.a.c(i4);
        return new V2.g(this, i4, str);
    }

    @Override // p079u2.a, p079u2.i
    public final p079u2.g f(p079u2.h hVar) {
        p079u2.g gVar;
        E2.l.e("key", hVar);
        if (!(hVar instanceof r)) {
            if (p079u2.e.f11433d == hVar) {
                return this;
            }
            return null;
        }
        r rVar = (r) hVar;
        p079u2.h hVar2 = this.f11427d;
        if ((hVar2 == rVar || rVar.f2987e == hVar2) && (gVar = (p079u2.g) rVar.f2986d.invoke(this)) != null) {
            return gVar;
        }
        return null;
    }

    @Override // p079u2.a, p079u2.i
    public final p079u2.i k(p079u2.h hVar) {
        E2.l.e("key", hVar);
        boolean z3 = hVar instanceof r;
        p079u2.j jVar = p079u2.j.f11434d;
        if (z3) {
            r rVar = (r) hVar;
            p079u2.h hVar2 = this.f11427d;
            if ((hVar2 == rVar || rVar.f2987e == hVar2) && ((p079u2.g) rVar.f2986d.invoke(this)) != null) {
                return jVar;
            }
        } else if (p079u2.e.f11433d == hVar) {
            return jVar;
        }
        return this;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0180y.i(this);
    }
}
