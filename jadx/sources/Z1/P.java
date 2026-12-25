package Z1;

import androidx.media3.common.TrackGroup;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class P extends C0339b0 {
    @Override // Z1.C0339b0
    public final AbstractC0341c0 b() {
        throw new UnsupportedOperationException("Not supported for bimaps");
    }

    @Override // Z1.C0339b0
    public final C0339b0 d(Object obj, Object obj2) {
        super.d(obj, obj2);
        return this;
    }

    @Override // Z1.C0339b0
    public final C0339b0 e(Set set) {
        super.e(set);
        return this;
    }

    /* JADX DEBUG: Method merged with bridge method: c()LZ1/c0; */
    @Override // Z1.C0339b0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final y0 c() {
        return this.f5452b == 0 ? y0.f5528l : new y0(this.f5451a, this.f5452b);
    }

    public final void g(TrackGroup trackGroup, String str) {
        super.d(trackGroup, str);
    }
}
