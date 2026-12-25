package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0399s implements Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC0401u f6135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AbstractC0401u f6136e;

    public AbstractC0399s(AbstractC0401u abstractC0401u) {
        this.f6135d = abstractC0401u;
        if (abstractC0401u.i()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f6136e = abstractC0401u.k();
    }

    public final AbstractC0401u a() {
        AbstractC0401u abstractC0401uB = b();
        abstractC0401uB.getClass();
        if (AbstractC0401u.h(abstractC0401uB, true)) {
            return abstractC0401uB;
        }
        throw new h0();
    }

    public final AbstractC0401u b() {
        if (!this.f6136e.i()) {
            return this.f6136e;
        }
        AbstractC0401u abstractC0401u = this.f6136e;
        abstractC0401u.getClass();
        V v4 = V.f6033c;
        v4.getClass();
        v4.a(abstractC0401u.getClass()).d(abstractC0401u);
        abstractC0401u.j();
        return this.f6136e;
    }

    public final void c() {
        if (this.f6136e.i()) {
            return;
        }
        AbstractC0401u abstractC0401uK = this.f6135d.k();
        AbstractC0401u abstractC0401u = this.f6136e;
        V v4 = V.f6033c;
        v4.getClass();
        v4.a(abstractC0401uK.getClass()).a(abstractC0401uK, abstractC0401u);
        this.f6136e = abstractC0401uK;
    }

    public final Object clone() {
        AbstractC0399s abstractC0399s = (AbstractC0399s) this.f6135d.e(5);
        abstractC0399s.f6136e = b();
        return abstractC0399s;
    }
}
