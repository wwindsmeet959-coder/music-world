package S;

import I0.C0091h;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class a extends E2.m implements D2.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f3041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f3042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f3043g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f3044h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f3045i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object[] f3046j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, n nVar, k kVar, String str, Object obj, Object[] objArr) {
        super(0);
        this.f3041e = bVar;
        this.f3042f = nVar;
        this.f3043g = kVar;
        this.f3044h = str;
        this.f3045i = obj;
        this.f3046j = objArr;
    }

    @Override // D2.a
    public final Object a() {
        boolean z3;
        b bVar = this.f3041e;
        k kVar = bVar.f3048e;
        k kVar2 = this.f3043g;
        boolean z4 = true;
        if (kVar != kVar2) {
            bVar.f3048e = kVar2;
            z3 = true;
        } else {
            z3 = false;
        }
        String str = bVar.f3049f;
        String str2 = this.f3044h;
        if (E2.l.a(str, str2)) {
            z4 = z3;
        } else {
            bVar.f3049f = str2;
        }
        bVar.f3047d = this.f3042f;
        bVar.f3050g = this.f3045i;
        bVar.f3051h = this.f3046j;
        C0091h c0091h = bVar.f3052i;
        if (c0091h != null && z4) {
            c0091h.A();
            bVar.f3052i = null;
            bVar.b();
        }
        return y.f10150a;
    }
}
