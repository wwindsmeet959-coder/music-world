package p061q;

import P0.i;
import P0.k;
import S0.w;
import android.support.v4.media.session.b;
import p067r2.x;

/* JADX INFO: loaded from: classes.dex */
public final class g implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10076a;

    public g(long j4) {
        this.f10076a = j4;
    }

    @Override // S0.w
    public final long a(i iVar, long j4, k kVar, long j5) {
        int i4 = iVar.f2766a;
        long j6 = this.f10076a;
        return b.d(x.d(kVar == k.f2771d, i4 + ((int) (j6 >> 32)), (int) (j5 >> 32), (int) (j4 >> 32)), x.d(true, iVar.f2767b + ((int) (j6 & 4294967295L)), (int) (j5 & 4294967295L), (int) (j4 & 4294967295L)));
    }
}
