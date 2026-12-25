package v3;

import E2.m;
import E2.w;
import java.io.IOException;
import p064q2.y;
import u3.D;

/* JADX INFO: loaded from: classes.dex */
public final class i extends m implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f12160e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ D f12161f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w f12162g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w f12163h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ w f12164i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(w wVar, D d4, w wVar2, w wVar3) {
        super(2);
        this.f12162g = wVar;
        this.f12161f = d4;
        this.f12163h = wVar2;
        this.f12164i = wVar3;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) throws IOException {
        switch (this.f12160e) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                long jLongValue = ((Number) obj2).longValue();
                if (iIntValue == 1) {
                    w wVar = this.f12162g;
                    if (wVar.f881d != null) {
                        throw new IOException("bad zip: NTFS extra attribute tag 0x0001 repeated");
                    }
                    if (jLongValue != 24) {
                        throw new IOException("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                    }
                    D d4 = this.f12161f;
                    wVar.f881d = Long.valueOf(d4.n());
                    this.f12163h.f881d = Long.valueOf(d4.n());
                    this.f12164i.f881d = Long.valueOf(d4.n());
                }
                return y.f10150a;
            default:
                int iIntValue2 = ((Number) obj).intValue();
                long jLongValue2 = ((Number) obj2).longValue();
                if (iIntValue2 == 21589) {
                    if (jLongValue2 < 1) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    D d5 = this.f12161f;
                    byte bF = d5.f();
                    boolean z3 = (bF & 1) == 1;
                    boolean z4 = (bF & 2) == 2;
                    boolean z5 = (bF & 4) == 4;
                    long j4 = z3 ? 5L : 1L;
                    if (z4) {
                        j4 += 4;
                    }
                    if (z5) {
                        j4 += 4;
                    }
                    if (jLongValue2 < j4) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    if (z3) {
                        this.f12162g.f881d = Integer.valueOf(d5.k());
                    }
                    if (z4) {
                        this.f12163h.f881d = Integer.valueOf(d5.k());
                    }
                    if (z5) {
                        this.f12164i.f881d = Integer.valueOf(d5.k());
                    }
                }
                return y.f10150a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(D d4, w wVar, w wVar2, w wVar3) {
        super(2);
        this.f12161f = d4;
        this.f12162g = wVar;
        this.f12163h = wVar2;
        this.f12164i = wVar3;
    }
}
