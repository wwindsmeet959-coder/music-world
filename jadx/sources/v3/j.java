package v3;

import E2.m;
import E2.s;
import E2.v;
import E2.w;
import java.io.IOException;
import p064q2.y;
import u3.D;

/* JADX INFO: loaded from: classes.dex */
public final class j extends m implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f12165e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f12166f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v f12167g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ D f12168h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ v f12169i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ v f12170j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ w f12171k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ w f12172l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ w f12173m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(s sVar, long j4, v vVar, D d4, v vVar2, v vVar3, w wVar, w wVar2, w wVar3) {
        super(2);
        this.f12165e = sVar;
        this.f12166f = j4;
        this.f12167g = vVar;
        this.f12168h = d4;
        this.f12169i = vVar2;
        this.f12170j = vVar3;
        this.f12171k = wVar;
        this.f12172l = wVar2;
        this.f12173m = wVar3;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) throws IOException {
        int iIntValue = ((Number) obj).intValue();
        long jLongValue = ((Number) obj2).longValue();
        D d4 = this.f12168h;
        if (iIntValue == 1) {
            s sVar = this.f12165e;
            if (sVar.f877d) {
                throw new IOException("bad zip: zip64 extra repeated");
            }
            sVar.f877d = true;
            if (jLongValue < this.f12166f) {
                throw new IOException("bad zip: zip64 extra too short");
            }
            v vVar = this.f12167g;
            long jN = vVar.f880d;
            if (jN == 4294967295L) {
                jN = d4.n();
            }
            vVar.f880d = jN;
            v vVar2 = this.f12169i;
            vVar2.f880d = vVar2.f880d == 4294967295L ? d4.n() : 0L;
            v vVar3 = this.f12170j;
            vVar3.f880d = vVar3.f880d == 4294967295L ? d4.n() : 0L;
        } else if (iIntValue == 10) {
            if (jLongValue < 4) {
                throw new IOException("bad zip: NTFS extra too short");
            }
            d4.G(4L);
            b.e(d4, (int) (jLongValue - 4), new i(this.f12171k, d4, this.f12172l, this.f12173m));
        }
        return y.f10150a;
    }
}
