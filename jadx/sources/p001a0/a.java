package p001a0;

import D2.c;
import E2.l;
import V.p;

/* JADX INFO: loaded from: classes.dex */
public final class a extends p implements c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public c f5552q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public s f5553r;

    @Override // p001a0.c
    public final void Y(s sVar) {
        if (l.a(this.f5553r, sVar)) {
            return;
        }
        this.f5553r = sVar;
        this.f5552q.invoke(sVar);
    }
}
