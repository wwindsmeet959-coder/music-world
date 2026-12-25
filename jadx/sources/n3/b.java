package n3;

import E2.l;
import java.io.IOException;
import l3.j;
import l3.m;
import u3.C0834h;
import u3.D;
import u3.J;
import u3.L;
import u3.r;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements J {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f9139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f9141f;

    public b(m mVar) {
        this.f9141f = mVar;
        this.f9139d = new r(((D) mVar.f8922d).f11447d.a());
    }

    @Override // u3.J
    public final L a() {
        return this.f9139d;
    }

    public final void b() {
        m mVar = this.f9141f;
        int i4 = mVar.f8919a;
        if (i4 == 6) {
            return;
        }
        if (i4 != 5) {
            throw new IllegalStateException("state: " + mVar.f8919a);
        }
        r rVar = this.f9139d;
        L l4 = rVar.f11511e;
        rVar.f11511e = L.f11463d;
        l4.a();
        l4.b();
        mVar.f8919a = 6;
    }

    @Override // u3.J
    public long m(C0834h c0834h, long j4) throws IOException {
        m mVar = this.f9141f;
        l.e("sink", c0834h);
        try {
            return ((D) mVar.f8922d).m(c0834h, j4);
        } catch (IOException e4) {
            ((j) mVar.f8921c).k();
            b();
            throw e4;
        }
    }
}
