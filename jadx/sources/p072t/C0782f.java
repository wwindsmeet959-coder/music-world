package p072t;

import D2.e;
import E2.m;
import P0.k;
import p046m0.a;
import p069s0.J;

/* JADX INFO: renamed from: t.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0782f implements InterfaceC0781e, InterfaceC0783g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f10848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f10849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f10850c;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: D2.e */
    /* JADX WARN: Multi-variable type inference failed */
    public C0782f(float f4, e eVar) {
        this.f10848a = f4;
        this.f10849b = (m) eVar;
        this.f10850c = f4;
    }

    @Override // p072t.InterfaceC0781e, p072t.InterfaceC0783g
    public final float a() {
        return this.f10850c;
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [D2.e, E2.m] */
    @Override // p072t.InterfaceC0781e
    public final void b(J j4, int i4, int[] iArr, k kVar, int[] iArr2) {
        int i5;
        int i6;
        if (iArr.length == 0) {
            return;
        }
        int iS = j4.S(this.f10848a);
        boolean z3 = kVar == k.f2772e;
        g0 g0Var = AbstractC0785i.f10859a;
        if (z3) {
            int length = iArr.length - 1;
            i5 = 0;
            i6 = 0;
            while (-1 < length) {
                int i7 = iArr[length];
                int iMin = Math.min(i5, i4 - i7);
                iArr2[length] = iMin;
                int iMin2 = Math.min(iS, (i4 - iMin) - i7);
                int i8 = iArr2[length] + i7 + iMin2;
                length--;
                i6 = iMin2;
                i5 = i8;
            }
        } else {
            int length2 = iArr.length;
            int i9 = 0;
            i5 = 0;
            i6 = 0;
            int i10 = 0;
            while (i9 < length2) {
                int i11 = iArr[i9];
                int iMin3 = Math.min(i5, i4 - i11);
                iArr2[i10] = iMin3;
                int iMin4 = Math.min(iS, (i4 - iMin3) - i11);
                int i12 = iArr2[i10] + i11 + iMin4;
                i9++;
                i10++;
                i6 = iMin4;
                i5 = i12;
            }
        }
        int i13 = i5 - i6;
        ?? r11 = this.f10849b;
        if (i13 < i4) {
            int iIntValue = ((Number) r11.invoke(Integer.valueOf(i4 - i13), kVar)).intValue();
            int length3 = iArr2.length;
            for (int i14 = 0; i14 < length3; i14++) {
                iArr2[i14] = iArr2[i14] + iIntValue;
            }
        }
    }

    @Override // p072t.InterfaceC0783g
    public final void c(int i4, J j4, int[] iArr, int[] iArr2) {
        b(j4, i4, iArr, k.f2771d, iArr2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0782f)) {
            return false;
        }
        C0782f c0782f = (C0782f) obj;
        return P0.e.a(this.f10848a, c0782f.f10848a) && this.f10849b.equals(c0782f.f10849b);
    }

    public final int hashCode() {
        return this.f10849b.hashCode() + a.b(Float.hashCode(this.f10848a) * 31, 31, true);
    }

    public final String toString() {
        return "Arrangement#spacedAligned(" + ((Object) P0.e.b(this.f10848a)) + ", " + this.f10849b + ')';
    }
}
