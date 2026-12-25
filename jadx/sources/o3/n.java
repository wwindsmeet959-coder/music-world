package o3;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class n extends k3.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f9641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f9642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f9643g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String str, o oVar, int i4, long j4) {
        super(str, true);
        this.f9641e = oVar;
        this.f9642f = i4;
        this.f9643g = j4;
    }

    @Override // k3.a
    public final long a() {
        o oVar = this.f9641e;
        try {
            oVar.f9669z.u(this.f9642f, this.f9643g);
            return -1L;
        } catch (IOException e4) {
            oVar.b(2, 2, e4);
            return -1L;
        }
    }
}
