package C;

import J.C0103d;
import J.C0127p;
import java.util.Arrays;
import p081v0.AbstractC0871f0;
import p090y.G0;

/* JADX INFO: renamed from: C.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0017a extends E2.m implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p064q2.e f448f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f449g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f450h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f451i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0017a(R.a aVar, Object obj, Object obj2, int i4) {
        super(2);
        this.f447e = 1;
        this.f448f = aVar;
        this.f450h = obj;
        this.f451i = obj2;
        this.f449g = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f447e) {
            case 0:
                ((Number) obj2).intValue();
                int iZ = C0103d.Z(this.f449g | 1);
                V.d dVar = (V.d) this.f451i;
                R.a aVar = (R.a) this.f448f;
                p3.d.e((InterfaceC0030n) this.f450h, dVar, aVar, (C0127p) obj, iZ);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iZ2 = C0103d.Z(this.f449g) | 1;
                Object obj3 = this.f450h;
                Object obj4 = this.f451i;
                ((R.a) this.f448f).e(obj3, obj4, (C0127p) obj, iZ2);
                break;
            case 2:
                ((Number) obj2).intValue();
                int iZ3 = C0103d.Z(this.f449g | 1);
                Object obj5 = this.f451i;
                R.a aVar2 = (R.a) this.f448f;
                ((S.i) this.f450h).e(obj5, aVar2, (C0127p) obj, iZ3);
                break;
            case 3:
                ((Number) obj2).intValue();
                int iZ4 = C0103d.Z(this.f449g | 1);
                R.a aVar3 = (R.a) this.f448f;
                p061q.o.a((p061q.b) this.f450h, (V.q) this.f451i, aVar3, (C0127p) obj, iZ4);
                break;
            case 4:
                ((Number) obj2).intValue();
                int iZ5 = C0103d.Z(this.f449g | 1);
                D2.e eVar = (D2.e) this.f448f;
                p069s0.W.c((p069s0.Z) this.f450h, (V.q) this.f451i, eVar, (C0127p) obj, iZ5);
                break;
            case 5:
                ((Number) obj2).intValue();
                int iZ6 = C0103d.Z(this.f449g | 1);
                Object obj6 = this.f451i;
                R.a aVar4 = (R.a) this.f448f;
                ((p080v.N) this.f450h).e(obj6, aVar4, (C0127p) obj, iZ6);
                break;
            case 6:
                ((Number) obj2).intValue();
                int iZ7 = C0103d.Z(this.f449g | 1);
                AbstractC0871f0.a((p077u0.f0) this.f450h, (p081v0.W) this.f451i, (R.a) this.f448f, (C0127p) obj, iZ7);
                break;
            case 7:
                ((Number) obj2).intValue();
                int iZ8 = C0103d.Z(this.f449g | 1);
                X x3 = (X) this.f451i;
                R.a aVar5 = (R.a) this.f448f;
                p090y.X.e((V.q) this.f450h, x3, aVar5, (C0127p) obj, iZ8);
                break;
            default:
                ((Number) obj2).intValue();
                Object[] objArr = (Object[]) this.f451i;
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                int iZ9 = C0103d.Z(this.f449g | 1);
                ((G0) this.f450h).b(objArrCopyOf, (D2.c) this.f448f, (C0127p) obj, iZ9);
                break;
        }
        return p064q2.y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0017a(Object obj, Object obj2, p064q2.e eVar, int i4, int i5) {
        super(2);
        this.f447e = i5;
        this.f450h = obj;
        this.f451i = obj2;
        this.f448f = eVar;
        this.f449g = i4;
    }
}
