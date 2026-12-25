package Y2;

import V2.s;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public final class k extends s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f5348e;

    public k(long j4, k kVar, int i4) {
        super(j4, kVar, i4);
        this.f5348e = new AtomicReferenceArray(j.f5347f);
    }

    @Override // V2.s
    public final int f() {
        return j.f5347f;
    }

    @Override // V2.s
    public final void g(int i4, p079u2.i iVar) {
        this.f5348e.set(i4, j.f5346e);
        h();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f5131c + ", hashCode=" + hashCode() + ']';
    }
}
