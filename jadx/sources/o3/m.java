package o3;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m extends k3.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9638e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f9639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f9640g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str, o oVar, int i4, List list) {
        super(str, true);
        this.f9639f = oVar;
        this.f9640g = i4;
    }

    @Override // k3.a
    public final long a() {
        switch (this.f9638e) {
            case 0:
                this.f9639f.f9657n.getClass();
                try {
                    this.f9639f.f9669z.n(this.f9640g, 9);
                    synchronized (this.f9639f) {
                        this.f9639f.f9646B.remove(Integer.valueOf(this.f9640g));
                    }
                    return -1L;
                } catch (IOException unused) {
                    return -1L;
                }
            default:
                this.f9639f.f9657n.getClass();
                try {
                    this.f9639f.f9669z.n(this.f9640g, 9);
                    synchronized (this.f9639f) {
                        this.f9639f.f9646B.remove(Integer.valueOf(this.f9640g));
                    }
                    return -1L;
                } catch (IOException unused2) {
                    return -1L;
                }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str, o oVar, int i4, List list, boolean z3) {
        super(str, true);
        this.f9639f = oVar;
        this.f9640g = i4;
    }
}
