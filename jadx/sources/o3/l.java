package o3;

import java.io.IOException;
import u3.C0834h;

/* JADX INFO: loaded from: classes.dex */
public final class l extends k3.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f9634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f9635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0834h f9636g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f9637h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String str, o oVar, int i4, C0834h c0834h, int i5, boolean z3) {
        super(str, true);
        this.f9634e = oVar;
        this.f9635f = i4;
        this.f9636g = c0834h;
        this.f9637h = i5;
    }

    @Override // k3.a
    public final long a() {
        try {
            z zVar = this.f9634e.f9657n;
            C0834h c0834h = this.f9636g;
            int i4 = this.f9637h;
            zVar.getClass();
            c0834h.S(i4);
            this.f9634e.f9669z.n(this.f9635f, 9);
            synchronized (this.f9634e) {
                this.f9634e.f9646B.remove(Integer.valueOf(this.f9635f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
