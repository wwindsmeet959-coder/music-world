package p072t;

import p069s0.J;

/* JADX INFO: renamed from: t.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0779c implements InterfaceC0783g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10839a;

    @Override // p072t.InterfaceC0783g
    public final void c(int i4, J j4, int[] iArr, int[] iArr2) {
        switch (this.f10839a) {
            case 0:
                AbstractC0785i.d(i4, iArr, iArr2, false);
                break;
            default:
                AbstractC0785i.c(iArr, iArr2, false);
                break;
        }
    }

    public final String toString() {
        switch (this.f10839a) {
            case 0:
                return "Arrangement#Bottom";
            default:
                return "Arrangement#Top";
        }
    }
}
