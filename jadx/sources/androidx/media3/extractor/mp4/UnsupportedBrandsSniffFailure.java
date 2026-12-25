package androidx.media3.extractor.mp4;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.SniffFailure;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class UnsupportedBrandsSniffFailure implements SniffFailure {
    public final p011c2.a compatibleBrands;
    public final int majorBrand;

    public UnsupportedBrandsSniffFailure(int i4, int[] iArr) {
        p011c2.a aVar;
        this.majorBrand = i4;
        if (iArr != null) {
            p011c2.a aVar2 = p011c2.a.f7309f;
            aVar = iArr.length == 0 ? p011c2.a.f7309f : new p011c2.a(Arrays.copyOf(iArr, iArr.length));
        } else {
            aVar = p011c2.a.f7309f;
        }
        this.compatibleBrands = aVar;
    }
}
