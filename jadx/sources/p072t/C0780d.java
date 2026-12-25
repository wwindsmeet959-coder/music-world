package p072t;

import P0.k;
import p069s0.J;

/* JADX INFO: renamed from: t.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0780d implements InterfaceC0781e, InterfaceC0783g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f10844b;

    public C0780d(int i4) {
        this.f10843a = i4;
        switch (i4) {
            case 1:
                this.f10844b = 0;
                break;
            case 2:
                this.f10844b = 0;
                break;
            case 3:
                this.f10844b = 0;
                break;
            default:
                this.f10844b = 0;
                break;
        }
    }

    @Override // p072t.InterfaceC0781e, p072t.InterfaceC0783g
    public final float a() {
        switch (this.f10843a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.f10844b;
    }

    @Override // p072t.InterfaceC0781e
    public final void b(J j4, int i4, int[] iArr, k kVar, int[] iArr2) {
        switch (this.f10843a) {
            case 0:
                if (kVar != k.f2771d) {
                    AbstractC0785i.b(i4, iArr, iArr2, true);
                } else {
                    AbstractC0785i.b(i4, iArr, iArr2, false);
                }
                break;
            case 1:
                if (kVar != k.f2771d) {
                    AbstractC0785i.e(i4, iArr, iArr2, true);
                } else {
                    AbstractC0785i.e(i4, iArr, iArr2, false);
                }
                break;
            case 2:
                if (kVar != k.f2771d) {
                    AbstractC0785i.f(i4, iArr, iArr2, true);
                } else {
                    AbstractC0785i.f(i4, iArr, iArr2, false);
                }
                break;
            default:
                if (kVar != k.f2771d) {
                    AbstractC0785i.g(i4, iArr, iArr2, true);
                } else {
                    AbstractC0785i.g(i4, iArr, iArr2, false);
                }
                break;
        }
    }

    @Override // p072t.InterfaceC0783g
    public final void c(int i4, J j4, int[] iArr, int[] iArr2) {
        switch (this.f10843a) {
            case 0:
                AbstractC0785i.b(i4, iArr, iArr2, false);
                break;
            case 1:
                AbstractC0785i.e(i4, iArr, iArr2, false);
                break;
            case 2:
                AbstractC0785i.f(i4, iArr, iArr2, false);
                break;
            default:
                AbstractC0785i.g(i4, iArr, iArr2, false);
                break;
        }
    }

    public final String toString() {
        switch (this.f10843a) {
            case 0:
                return "Arrangement#Center";
            case 1:
                return "Arrangement#SpaceAround";
            case 2:
                return "Arrangement#SpaceBetween";
            default:
                return "Arrangement#SpaceEvenly";
        }
    }
}
