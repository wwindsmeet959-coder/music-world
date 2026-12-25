package R1;

import G1.s;
import P1.e;
import P1.j;
import P1.p;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f3031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f3032b;

    public c(s sVar, j jVar) {
        this.f3031a = sVar;
        this.f3032b = jVar;
    }

    @Override // R1.d
    public final void a() {
        j jVar = this.f3032b;
        boolean z3 = jVar instanceof p;
        s sVar = this.f3031a;
        if (z3) {
            Drawable drawable = ((p) jVar).f2877a;
            sVar.getClass();
        } else {
            if (!(jVar instanceof e)) {
                throw new B1.c();
            }
            Drawable drawable2 = ((e) jVar).f2806a;
            sVar.getClass();
        }
    }
}
