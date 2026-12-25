package G;

import J.C0127p;
import J.C0146z;
import J.InterfaceC0102c0;
import p009c0.AbstractC0514p;
import p009c0.U;

/* JADX INFO: renamed from: G.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0067c extends E2.m implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f1155f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0067c(InterfaceC0102c0 interfaceC0102c0, int i4) {
        super(2);
        this.f1154e = i4;
        this.f1155f = interfaceC0102c0;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0041  */
    /* JADX WARN: Code duplicated, block: B:24:0x0069  */
    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        float fMin;
        p064q2.y yVar = p064q2.y.f10150a;
        InterfaceC0102c0 interfaceC0102c0 = this.f1155f;
        switch (this.f1154e) {
            case 0:
                P0.i iVar = (P0.i) obj;
                P0.i iVar2 = (P0.i) obj2;
                float f4 = y.f1276a;
                int i4 = iVar2.f2766a;
                float fMin2 = 1.0f;
                if (i4 < iVar.f2768c) {
                    int i5 = iVar2.f2768c;
                    int i6 = iVar.f2766a;
                    if (i5 <= i6) {
                        fMin = 1.0f;
                    } else if (i5 - i4 == 0) {
                        fMin = 0.0f;
                    } else {
                        fMin = (((Math.min(iVar.f2768c, i5) + Math.max(i6, i4)) / 2) - i4) / (i5 - iVar2.f2766a);
                    }
                } else {
                    fMin = 0.0f;
                }
                int i7 = iVar2.f2767b;
                int i8 = iVar.f2769d;
                if (i7 < i8) {
                    int i9 = iVar2.f2769d;
                    int i10 = iVar.f2767b;
                    if (i9 > i10) {
                        if (iVar2.a() == 0) {
                            fMin2 = 0.0f;
                        } else {
                            fMin2 = (((Math.min(i8, i9) + Math.max(i10, i7)) / 2) - i7) / iVar2.a();
                        }
                    }
                } else {
                    fMin2 = 0.0f;
                }
                interfaceC0102c0.setValue(new U(AbstractC0514p.i(fMin, fMin2)));
                break;
            default:
                C0127p c0127p = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    C0146z c0146z = S0.k.f3114a;
                    ((D2.e) interfaceC0102c0.getValue()).invoke(c0127p, 0);
                }
                break;
        }
        return yVar;
    }
}
