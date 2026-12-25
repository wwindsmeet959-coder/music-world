package p035j1;

import D2.a;
import E2.m;
import I0.E;
import p064q2.y;
import u3.z;
import v3.c;

/* JADX INFO: loaded from: classes.dex */
public final class e extends m implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8604e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f8605f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(f fVar, int i4) {
        super(0);
        this.f8604e = i4;
        this.f8605f = fVar;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f8604e) {
            case 0:
                f fVar = this.f8605f;
                z zVar = (z) fVar.f8610c.a();
                if (c.a(zVar) != -1) {
                    return p078u1.c.h(zVar.f11530d.p(), true);
                }
                throw new IllegalStateException(("OkioStorage requires absolute paths, but did not get an absolute path from producePath = " + fVar.f8610c + ", instead got " + zVar).toString());
            default:
                E e4 = f.f8607f;
                f fVar2 = this.f8605f;
                synchronized (e4) {
                    f.f8606e.remove(((z) fVar2.f8611d.getValue()).f11530d.p());
                }
                return y.f10150a;
        }
    }
}
