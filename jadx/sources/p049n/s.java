package p049n;

import D2.c;
import E2.l;
import E2.m;
import P0.h;
import P0.j;

/* JADX INFO: loaded from: classes.dex */
public final class s extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f9085f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f9086g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(u uVar, long j4, int i4) {
        super(1);
        this.f9084e = i4;
        this.f9085f = uVar;
        this.f9086g = j4;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [D2.c, E2.m] */
    /* JADX WARN: Type inference failed for: r1v7, types: [D2.c, E2.m] */
    @Override // D2.c
    public final Object invoke(Object obj) {
        int iOrdinal;
        switch (this.f9084e) {
            case 0:
                this.f9085f.getClass();
                int iOrdinal2 = ((l) obj).ordinal();
                long j4 = this.f9086g;
                if (iOrdinal2 == 0 || iOrdinal2 == 1 || iOrdinal2 == 2) {
                    return new j(j4);
                }
                throw new B1.c();
            case 1:
                l lVar = (l) obj;
                u uVar = this.f9085f;
                if (uVar.f9100z == null || uVar.I0() == null || l.a(uVar.f9100z, uVar.I0()) || (iOrdinal = lVar.ordinal()) == 0 || iOrdinal == 1 || iOrdinal == 2) {
                    return new h(0L);
                }
                throw new B1.c();
            default:
                l lVar2 = (l) obj;
                u uVar2 = this.f9085f;
                C c4 = uVar2.f9095u.f9102a.f9026b;
                long j5 = this.f9086g;
                long j6 = 0;
                long j7 = c4 != null ? ((h) c4.f9022a.invoke(new j(j5))).f2764a : 0L;
                C c5 = uVar2.f9096v.f9105a.f9026b;
                long j8 = c5 != null ? ((h) c5.f9022a.invoke(new j(j5))).f2764a : 0L;
                int iOrdinal3 = lVar2.ordinal();
                if (iOrdinal3 == 0) {
                    j6 = j7;
                } else if (iOrdinal3 != 1) {
                    if (iOrdinal3 != 2) {
                        throw new B1.c();
                    }
                    j6 = j8;
                }
                return new h(j6);
        }
    }
}
