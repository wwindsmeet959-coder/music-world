package p069s0;

import D2.c;
import E2.l;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: s0.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0775y implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I f10691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ D f10692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f10693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ I f10694e;

    public /* synthetic */ C0775y(I i4, D d4, int i5, I i6, int i7) {
        this.f10690a = i7;
        this.f10692c = d4;
        this.f10693d = i5;
        this.f10694e = i6;
        this.f10691b = i4;
    }

    @Override // p069s0.I
    public final int d() {
        switch (this.f10690a) {
            case 0:
                break;
        }
        return this.f10691b.d();
    }

    @Override // p069s0.I
    public final int k() {
        switch (this.f10690a) {
            case 0:
                break;
        }
        return this.f10691b.k();
    }

    @Override // p069s0.I
    public final Map l() {
        switch (this.f10690a) {
            case 0:
                break;
        }
        return this.f10691b.l();
    }

    @Override // p069s0.I
    public final void m() {
        switch (this.f10690a) {
            case 0:
                D d4 = this.f10692c;
                d4.f10601h = this.f10693d;
                this.f10694e.m();
                Set setEntrySet = d4.f10608o.entrySet();
                A a3 = new A(0, d4);
                l.e("<this>", setEntrySet);
                Iterator it = setEntrySet.iterator();
                while (it.hasNext()) {
                    if (((Boolean) a3.invoke(it.next())).booleanValue()) {
                        it.remove();
                    }
                }
                break;
            default:
                D d5 = this.f10692c;
                d5.f10600g = this.f10693d;
                this.f10694e.m();
                d5.d(d5.f10600g);
                break;
        }
    }

    @Override // p069s0.I
    public final c n() {
        switch (this.f10690a) {
            case 0:
                break;
        }
        return this.f10691b.n();
    }
}
