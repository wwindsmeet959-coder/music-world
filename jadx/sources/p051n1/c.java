package p051n1;

import I0.E;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;
import p071s2.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f9136g;

    public c() {
        if (E.f1707e == null) {
            E.f1707e = new E(26);
        }
    }

    public int a(int i4) {
        if (i4 < this.f9135f) {
            return ((ByteBuffer) this.f9136g).getShort(this.f9134e + i4);
        }
        return 0;
    }

    public void b() {
        if (((e) this.f9136g).f10723k != this.f9135f) {
            throw new ConcurrentModificationException();
        }
    }

    public void c() {
        while (true) {
            int i4 = this.f9133d;
            e eVar = (e) this.f9136g;
            if (i4 >= eVar.f10721i || eVar.f10718f[i4] >= 0) {
                return;
            } else {
                this.f9133d = i4 + 1;
            }
        }
    }

    public boolean hasNext() {
        return this.f9133d < ((e) this.f9136g).f10721i;
    }

    public void remove() {
        b();
        if (this.f9134e == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.");
        }
        e eVar = (e) this.f9136g;
        eVar.c();
        eVar.l(this.f9134e);
        this.f9134e = -1;
        this.f9135f = eVar.f10723k;
    }
}
