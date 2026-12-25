package p080v;

import B.j;
import D2.c;
import E2.m;
import Q2.AbstractC0180y;
import p076u.i;

/* JADX INFO: loaded from: classes.dex */
public final class H extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ J f11548f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ H(J j4, int i4) {
        super(1);
        this.f11547e = i4;
        this.f11548f = j4;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f11547e) {
            case 0:
                i iVar = (i) this.f11548f.f11552q.a();
                int iC = iVar.c();
                int i4 = 0;
                while (i4 < iC) {
                    if (iVar.d(i4).equals(obj)) {
                        return Integer.valueOf(i4);
                    }
                    i4++;
                }
                i4 = -1;
                return Integer.valueOf(i4);
            default:
                int iIntValue = ((Number) obj).intValue();
                J j4 = this.f11548f;
                i iVar2 = (i) j4.f11552q.a();
                if (iIntValue >= 0 && iIntValue < iVar2.c()) {
                    AbstractC0180y.q(j4.w0(), null, null, new I(j4, iIntValue, null), 3);
                    return Boolean.TRUE;
                }
                StringBuilder sbP = j.p("Can't scroll to index ", ", it is out of bounds [0, ", iIntValue);
                sbP.append(iVar2.c());
                sbP.append(')');
                throw new IllegalArgumentException(sbP.toString().toString());
        }
    }
}
