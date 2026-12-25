package V1;

import J.C0127p;
import androidx.media3.exoplayer.RendererCapabilities;
import com.ar.music.app.data.ModelsKt;
import com.ar.music.app.data.MoodsKt;
import com.ar.music.app.data.Track;
import com.ar.music.app.data.UserProfile;

/* JADX INFO: renamed from: V1.n3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0276n3 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f4801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f4802f;

    public /* synthetic */ C0276n3(Object obj, Object obj2, int i4) {
        this.f4800d = i4;
        this.f4801e = obj;
        this.f4802f = obj2;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        switch (this.f4800d) {
            case 0:
                C0127p c0127p = (C0127p) obj2;
                int iIntValue = ((Number) obj3).intValue();
                E2.l.e("$this$FlowRow", (p072t.P) obj);
                if ((iIntValue & 17) == 16 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    C0.c("AR Stream", null, true, false, c0127p, 390, 10);
                    C0.c("High quality", null, false, false, c0127p, 6, 14);
                    Track track = (Track) this.f4801e;
                    C0.c(ModelsKt.moodLabel(MoodsKt.resolveTrackMood(track)), null, false, false, c0127p, 0, 14);
                    c0127p.V(-1953280197);
                    if (!N2.o.G0(track.getPrimaryArtist())) {
                        C0.c(track.getPrimaryArtist(), null, false, false, c0127p, 0, 14);
                    }
                    c0127p.q(false);
                    if (((j4) this.f4802f).f4699d.getLikedTrackIds().contains(track.getId())) {
                        C0.c("Liked", null, false, true, c0127p, 3078, 6);
                    }
                }
                break;
            default:
                C0127p c0127p2 = (C0127p) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                E2.l.e("$this$FlowRow", (p072t.P) obj);
                if ((iIntValue2 & 17) == 16 && c0127p2.C()) {
                    c0127p2.Q();
                } else {
                    c0127p2.V(123549564);
                    UserProfile userProfile = (UserProfile) this.f4801e;
                    if (userProfile.isPrivate()) {
                        C0.c("Private · local only", null, true, false, c0127p2, 390, 10);
                    }
                    c0127p2.q(false);
                    c0127p2.V(123552728);
                    if (!N2.o.G0(userProfile.getLocation()) && !userProfile.isPrivate()) {
                        C0.c(userProfile.getLocation(), null, true, false, c0127p2, RendererCapabilities.DECODER_SUPPORT_MASK, 10);
                    }
                    c0127p2.q(false);
                    c0127p2.V(123556733);
                    String str = (String) this.f4802f;
                    if (str != null) {
                        C0.c("Joined ".concat(str), null, true, false, c0127p2, RendererCapabilities.DECODER_SUPPORT_MASK, 10);
                    }
                    c0127p2.q(false);
                    c0127p2.V(123559904);
                    if (!userProfile.getShowProfilePicture()) {
                        C0.c("Picture hidden", null, true, false, c0127p2, 390, 10);
                    }
                    c0127p2.q(false);
                    c0127p2.V(123563168);
                    if (!userProfile.getShowListeningHistory()) {
                        C0.c("Stats hidden", null, true, false, c0127p2, 390, 10);
                    }
                    c0127p2.q(false);
                    if (!userProfile.getShowRecentlyPlayed()) {
                        C0.c("Recent hidden", null, true, false, c0127p2, 390, 10);
                    }
                }
                break;
        }
        return p064q2.y.f10150a;
    }
}
