package androidx.media3.common.text;

import C.r;
import Z1.V;
import Z1.W;
import Z1.Y;
import Z1.z0;
import android.os.Bundle;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class CueGroup {

    @UnstableApi
    public static final CueGroup EMPTY_TIME_ZERO;
    private static final String FIELD_CUES;
    private static final String FIELD_PRESENTATION_TIME_US;
    public final Y cues;

    @UnstableApi
    public final long presentationTimeUs;

    static {
        W w3 = Y.f5444e;
        EMPTY_TIME_ZERO = new CueGroup(z0.f5540h, 0L);
        FIELD_CUES = Util.intToStringMaxRadix(0);
        FIELD_PRESENTATION_TIME_US = Util.intToStringMaxRadix(1);
    }

    @UnstableApi
    public CueGroup(List<Cue> list, long j4) {
        this.cues = Y.o(list);
        this.presentationTimeUs = j4;
    }

    private static Y filterOutBitmapCues(List<Cue> list) {
        V vN = Y.n();
        for (int i4 = 0; i4 < list.size(); i4++) {
            if (list.get(i4).bitmap == null) {
                vN.a(list.get(i4));
            }
        }
        return vN.h();
    }

    @UnstableApi
    public static CueGroup fromBundle(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(FIELD_CUES);
        return new CueGroup(parcelableArrayList == null ? z0.f5540h : BundleCollectionUtil.fromBundleList(new r(23), parcelableArrayList), bundle.getLong(FIELD_PRESENTATION_TIME_US));
    }

    @UnstableApi
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(FIELD_CUES, BundleCollectionUtil.toBundleArrayList(filterOutBitmapCues(this.cues), new r(24)));
        bundle.putLong(FIELD_PRESENTATION_TIME_US, this.presentationTimeUs);
        return bundle;
    }
}
