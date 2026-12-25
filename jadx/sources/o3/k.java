package o3;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class k extends k3.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f9631f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f9632g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f9633h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(String str, o oVar, int i4, int i5, int i6) {
        super(str, true);
        this.f9630e = i6;
        this.f9631f = oVar;
        this.f9632g = i4;
        this.f9633h = i5;
    }

    @Override // k3.a
    public final long a() {
        switch (this.f9630e) {
            case 0:
                int i4 = this.f9632g;
                int i5 = this.f9633h;
                o oVar = this.f9631f;
                oVar.getClass();
                try {
                    oVar.f9669z.k(i4, i5, true);
                    return -1L;
                } catch (IOException e4) {
                    oVar.b(2, 2, e4);
                    return -1L;
                }
            case 1:
                z zVar = this.f9631f.f9657n;
                int i6 = this.f9633h;
                zVar.getClass();
                B.j.s(i6, "errorCode");
                synchronized (this.f9631f) {
                    this.f9631f.f9646B.remove(Integer.valueOf(this.f9632g));
                }
                return -1L;
            default:
                o oVar2 = this.f9631f;
                try {
                    int i7 = this.f9632g;
                    int i8 = this.f9633h;
                    oVar2.getClass();
                    B.j.s(i8, "statusCode");
                    oVar2.f9669z.n(i7, i8);
                    return -1L;
                } catch (IOException e5) {
                    oVar2.b(2, 2, e5);
                    return -1L;
                }
        }
    }
}
