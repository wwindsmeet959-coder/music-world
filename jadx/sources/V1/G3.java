package V1;

import J.C0127p;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.ar.music.app.data.Settings;
import com.ar.music.app.data.UserProfile;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class G3 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3877e;

    public /* synthetic */ G3(int i4, Object obj) {
        this.f3876d = i4;
        this.f3877e = obj;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        String str;
        switch (this.f3876d) {
            case 0:
                C0127p c0127p = (C0127p) obj2;
                int iIntValue = ((Number) obj3).intValue();
                E2.l.e("$this$FlowRow", (p072t.P) obj);
                if ((iIntValue & 17) == 16 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    c0127p.V(-2071378322);
                    UserProfile userProfile = (UserProfile) this.f3877e;
                    Iterator<T> it = userProfile.getGenres().iterator();
                    while (it.hasNext()) {
                        C0.c((String) it.next(), null, false, true, c0127p, 3072, 6);
                    }
                    c0127p.q(false);
                    Iterator<T> it2 = userProfile.getFavoriteArtists().iterator();
                    while (it2.hasNext()) {
                        C0.c((String) it2.next(), null, true, false, c0127p, RendererCapabilities.DECODER_SUPPORT_MASK, 10);
                    }
                }
                break;
            case 1:
                C0127p c0127p2 = (C0127p) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                E2.l.e("$this$FlowRow", (p072t.P) obj);
                if ((iIntValue2 & 17) == 16 && c0127p2.C()) {
                    c0127p2.Q();
                } else {
                    Iterator<T> it3 = ((UserProfile) this.f3877e).getGenres().iterator();
                    while (it3.hasNext()) {
                        C0.c((String) it3.next(), null, false, true, c0127p2, 3072, 6);
                    }
                }
                break;
            case 2:
                C0127p c0127p3 = (C0127p) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                E2.l.e("$this$FlowRow", (p072t.P) obj);
                if ((iIntValue3 & 17) == 16 && c0127p3.C()) {
                    c0127p3.Q();
                } else {
                    Iterator<T> it4 = ((UserProfile) this.f3877e).getFavoriteArtists().iterator();
                    while (it4.hasNext()) {
                        C0.c((String) it4.next(), null, true, false, c0127p3, RendererCapabilities.DECODER_SUPPORT_MASK, 10);
                    }
                }
                break;
            default:
                C0127p c0127p4 = (C0127p) obj2;
                int iIntValue4 = ((Number) obj3).intValue();
                E2.l.e("$this$FlowRow", (p072t.P) obj);
                if ((iIntValue4 & 17) == 16 && c0127p4.C()) {
                    c0127p4.Q();
                } else {
                    Settings settings = (Settings) this.f3877e;
                    float playbackSpeed = settings.getPlaybackSpeed();
                    if (Math.abs(playbackSpeed - 1.0f) < 0.01f) {
                        str = "1× speed";
                    } else {
                        str = playbackSpeed + "× speed";
                    }
                    C0.c(str, null, false, false, c0127p4, 0, 14);
                    c0127p4.V(599220934);
                    if (settings.getCrossfade() > 0) {
                        C0.c(B.j.j("Crossfade ", CmcdData.Factory.STREAMING_FORMAT_SS, settings.getCrossfade()), null, false, false, c0127p4, 0, 14);
                    }
                    c0127p4.q(false);
                    c0127p4.V(599223623);
                    if (settings.getGapless()) {
                        C0.c("Gapless", null, false, false, c0127p4, 6, 14);
                    }
                    c0127p4.q(false);
                    if (settings.getEqualizerEnabled()) {
                        C0.c("EQ on", null, false, true, c0127p4, 3078, 6);
                    }
                }
                break;
        }
        return p064q2.y.f10150a;
    }
}
