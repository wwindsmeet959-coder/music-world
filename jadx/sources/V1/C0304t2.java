package V1;

import G1.C0082c;
import Q2.AbstractC0157a;
import Q2.AbstractC0180y;
import Q2.EnumC0179x;
import android.content.Context;
import android.net.Uri;
import androidx.media3.common.MediaItem;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Log;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.media3.session.MediaController;
import com.ar.music.app.data.Track;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: V1.t2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0304t2 implements Player.Listener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S2 f4925d;

    public C0304t2(S2 s3) {
        this.f4925d = s3;
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onIsPlayingChanged(boolean z3) {
        Object value;
        T2.Q q4 = this.f4925d.f4227m;
        do {
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, z3, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, Log.LOG_LEVEL_OFF, 65535)));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onMediaItemTransition(MediaItem mediaItem, int i4) {
        String str;
        Object value;
        Track track;
        int i5;
        T2.Q q4;
        int i6;
        String string;
        S2 s3 = this.f4925d;
        MediaController mediaController = s3.f4235u;
        if (mediaController == null || mediaItem == null || (str = mediaItem.mediaId) == null) {
            return;
        }
        T2.Q q5 = s3.f4227m;
        j4 j4Var = (j4) q5.getValue();
        int currentMediaItemIndex = mediaController.getCurrentMediaItemIndex();
        int i7 = currentMediaItemIndex < 0 ? 0 : currentMediaItemIndex;
        ArrayList arrayList = new ArrayList(mediaController.getMediaItemCount());
        int mediaItemCount = mediaController.getMediaItemCount();
        for (int i8 = 0; i8 < mediaItemCount; i8++) {
            arrayList.add(mediaController.getMediaItemAt(i8).mediaId);
        }
        Track track2 = (Track) ((j4) q5.getValue()).f4700e.get(str);
        long duration = mediaController.getDuration();
        Double dValueOf = (duration == androidx.media3.common.C.TIME_UNSET || duration <= 0) ? null : Double.valueOf(duration / 1000.0d);
        double dDoubleValue = dValueOf != null ? dValueOf.doubleValue() : track2 != null ? track2.getDurationSec() : 0;
        boolean zEquals = str.equals(j4Var.E);
        boolean z3 = s3.f4204C;
        s3.f4204C = false;
        if (zEquals) {
            int i9 = i7;
            do {
                value = q5.getValue();
            } while (!q5.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, i9, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65529)));
            return;
        }
        if (!z3) {
            String str2 = j4Var.E;
            if (!N2.o.G0(str2)) {
                ArrayList arrayList2 = s3.f4203B;
                arrayList2.remove(str2);
                arrayList2.add(0, str2);
                while (arrayList2.size() > 30) {
                    arrayList2.remove(arrayList2.size() - 1);
                }
            }
        }
        while (true) {
            Object value2 = q5.getValue();
            track = track2;
            ArrayList arrayList3 = arrayList;
            i5 = i7;
            q4 = q5;
            if (q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, str, false, dDoubleValue, arrayList3, i5, false, null, false, null, false, null, null, null, null, null, null, false, null, -1073741825, 65016))) {
                break;
            }
            i7 = i5;
            q5 = q4;
            track2 = track;
            arrayList = arrayList3;
        }
        X2 x3 = new X2();
        T2.Q q6 = s3.f4229o;
        q6.getClass();
        q6.i(null, x3);
        if (!N2.o.G0(str)) {
            s3.k0(new G1.C(str, 2));
        }
        s3.G();
        s3.t(i5);
        Context context = s3.f4216b;
        F1.l lVarA = F1.a.a(context);
        int currentMediaItemIndex2 = mediaController.getCurrentMediaItemIndex();
        if (currentMediaItemIndex2 < 0) {
            currentMediaItemIndex2 = 0;
        }
        for (int i10 = 1; i10 < 4 && (i6 = currentMediaItemIndex2 + i10) < mediaController.getMediaItemCount(); i10++) {
            Uri uri = mediaController.getMediaItemAt(i6).mediaMetadata.artworkUri;
            if (uri != null && (string = uri.toString()) != null) {
                if (N2.v.s0(string, false, "http")) {
                    try {
                        P1.h hVar = new P1.h(context);
                        hVar.f2813c = string;
                        hVar.b(768);
                        hVar.f2815e = new N1.b(string);
                        hVar.f2816f = string;
                        F1.g gVar = new F1.g(lVarA, hVar.a(), null);
                        p079u2.j jVar = p079u2.j.f11434d;
                        EnumC0179x enumC0179x = EnumC0179x.f2996d;
                        try {
                            AbstractC0157a b4 = new Q2.B(AbstractC0180y.r(lVarA.f1042e, jVar), true, 0);
                            b4.e0(enumC0179x, b4, gVar);
                        } catch (Throwable th) {
                            th = th;
                            p064q2.a.b(th);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            }
        }
        if ((((j4) q4.getValue()).f4712q || ((j4) q4.getValue()).f4710o) && track != null) {
            s3.s(track);
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlaybackStateChanged(int i4) {
        Object value;
        Object value2;
        Q2.B b4;
        S2 s3 = this.f4925d;
        if (i4 == 4) {
            T2.Q q4 = s3.f4227m;
            j4 j4Var = (j4) q4.getValue();
            if (j4Var.f4685L) {
                s3.f4205F = true;
                do {
                    value2 = q4.getValue();
                } while (!q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, Log.LOG_LEVEL_OFF, 65535)));
                if (!j4Var.f4687N && ((b4 = s3.E) == null || !b4.isActive())) {
                    s3.r(s3.D, j4Var.f4686M);
                }
                s3.G();
            } else {
                do {
                    value = q4.getValue();
                } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, Log.LOG_LEVEL_OFF, 65535)));
                T2.Q q5 = s3.f4229o;
                q5.i(null, X2.a((X2) q5.getValue(), ((j4) q4.getValue()).f4680G));
            }
        }
        if (i4 == 3) {
            S2.h(s3);
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlayerError(PlaybackException playbackException) {
        Integer numValueOf;
        Object next;
        String str;
        String strK;
        T2.Q q4;
        Object value;
        String str2;
        E2.l.e("error", playbackException);
        S2 s3 = this.f4925d;
        s3.getClass();
        Iterator it = M2.l.h0(M2.l.g0(M2.l.f0(playbackException, new C0082c(11)), new C0082c(12))).iterator();
        do {
            numValueOf = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            str2 = (String) next;
            if (N2.v.s0(str2, false, "Unable to resolve stream")) {
                break;
            }
        } while (!N2.v.s0(str2, false, "Stream source answered"));
        String str3 = (String) next;
        if (str3 == null) {
            Throwable cause = playbackException.getCause();
            HttpDataSource.InvalidResponseCodeException invalidResponseCodeException = cause instanceof HttpDataSource.InvalidResponseCodeException ? (HttpDataSource.InvalidResponseCodeException) cause : null;
            if (invalidResponseCodeException != null) {
                numValueOf = Integer.valueOf(invalidResponseCodeException.responseCode);
            } else {
                Throwable cause2 = playbackException.getCause();
                Throwable cause3 = cause2 != null ? cause2.getCause() : null;
                HttpDataSource.InvalidResponseCodeException invalidResponseCodeException2 = cause3 instanceof HttpDataSource.InvalidResponseCodeException ? (HttpDataSource.InvalidResponseCodeException) cause3 : null;
                if (invalidResponseCodeException2 != null) {
                    numValueOf = Integer.valueOf(invalidResponseCodeException2.responseCode);
                }
            }
            int i4 = playbackException.errorCode;
            if (i4 != 2004) {
                if (i4 != 4001 && i4 != 4003) {
                    if (i4 != 3003 && i4 != 3004) {
                        switch (i4) {
                            case 2000:
                            case PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED /* 2001 */:
                            case PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT /* 2002 */:
                                strK = "Could not reach the stream source. Check your connection, then tap Retry.";
                                break;
                            default:
                                strK = "We could not play this track. Tap Retry to try again.";
                                break;
                        }
                    } else {
                        strK = "This audio format could not be decoded on this device.";
                    }
                } else {
                    strK = "The audio decoder could not play this stream.";
                }
            } else if (numValueOf != null && numValueOf.intValue() == 422) {
                strK = "This song was refused by the stream source right now. Tap Retry or choose another track.";
            } else if (numValueOf != null && numValueOf.intValue() == 404) {
                strK = "This song is no longer available from the stream source. Tap Retry or choose another track.";
            } else if (numValueOf != null && numValueOf.intValue() == 429) {
                strK = "The stream source is rate-limiting requests. Wait a moment, then tap Retry.";
            } else {
                if (numValueOf != null) {
                    str = " (HTTP " + numValueOf + ")";
                } else {
                    str = "";
                }
                strK = B.j.k("The stream source could not deliver this song", str, ". Tap Retry to try again.");
            }
        } else if (N2.o.v0(str3, "not_playable", false)) {
            strK = "This song can't be streamed on this device right now. Tap Retry or choose another track.";
        } else if (N2.o.v0(str3, "not_found", false)) {
            strK = "This song is no longer available. Tap Retry or choose another track.";
        } else if (N2.o.v0(str3, "rate_limited", false)) {
            strK = "The music service is rate-limiting requests right now. Wait a moment, then tap Retry.";
        } else if (N2.o.v0(str3, "offline", false) || N2.o.v0(str3, "network", false)) {
            strK = "Could not reach the music service. Check your connection, then tap Retry.";
        } else {
            strK = N2.v.s0(str3, false, "Stream source answered") ? "The stream source refused this song right now. Tap Retry or choose another track." : "Could not resolve this song right now. Tap Retry or choose another track.";
        }
        do {
            q4 = s3.f4227m;
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, strK, null, null, null, null, false, null, Log.LOG_LEVEL_OFF, 65023)));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i4) {
        E2.l.e("oldPosition", positionInfo);
        E2.l.e("newPosition", positionInfo2);
        S2.h(this.f4925d);
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onRepeatModeChanged(int i4) {
        Object value;
        j4 j4Var;
        String str;
        T2.Q q4 = this.f4925d.f4227m;
        do {
            value = q4.getValue();
            j4Var = (j4) value;
            if (i4 != 1) {
                str = i4 != 2 ? "off" : TtmlNode.COMBINE_ALL;
            } else {
                str = "one";
            }
        } while (!q4.h(value, j4.a(j4Var, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, str, false, null, false, null, null, null, null, null, null, false, null, -1, 65519)));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onShuffleModeEnabledChanged(boolean z3) {
        Object value;
        T2.Q q4 = this.f4925d.f4227m;
        do {
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, z3, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65527)));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onTimelineChanged(Timeline timeline, int i4) {
        E2.l.e("timeline", timeline);
        this.f4925d.c0();
    }
}
