package V1;

import G1.C0082c;
import Q2.AbstractC0180y;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.util.Log;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.media3.session.MediaController;
import androidx.media3.session.MediaUtils;
import androidx.media3.session.SessionToken;
import com.ar.music.app.data.DownloadRecord;
import com.ar.music.app.data.ExportLibraryLists;
import com.ar.music.app.data.ExportProfile;
import com.ar.music.app.data.ExportQueue;
import com.ar.music.app.data.LibraryExport;
import com.ar.music.app.data.LibrarySnapshot;
import com.ar.music.app.data.LyricsDoc;
import com.ar.music.app.data.MoodsKt;
import com.ar.music.app.data.PlaybackSnapshot;
import com.ar.music.app.data.ProfileRepository;
import com.ar.music.app.data.Settings;
import com.ar.music.app.data.Track;
import com.ar.music.app.data.UserPlaylist;
import com.ar.music.app.data.db.DownloadDao;
import com.ar.music.app.data.db.PlaylistDao;
import com.ar.music.app.data.db.TrackDao;
import com.ar.music.app.data.prefs.UserPrefsStore;
import com.ar.music.app.data.remote.ArApi;
import com.ar.music.app.playback.AudioEffectsManager;
import com.ar.music.app.playback.OfflineDownloadManager;
import com.ar.music.app.playback.PlaybackService;
import java.io.File;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class S2 extends androidx.lifecycle.T {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f4202A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final ArrayList f4203B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f4204C;
    public int D;
    public Q2.B E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f4205F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public Q2.B f4206G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Q2.B f4207H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public String f4208I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public Q2.B f4209J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f4210K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Q2.B f4211L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Q2.B f4212M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public long f4213N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final LinkedHashMap f4214O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final C0304t2 f4215P;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f4216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArApi f4217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final UserPrefsStore f4218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TrackDao f4219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PlaylistDao f4220f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DownloadDao f4221g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final OfflineDownloadManager f4222h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AudioEffectsManager f4223i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e3.c f4224j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ProfileRepository f4225k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final U1.l f4226l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final T2.Q f4227m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final T2.A f4228n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final T2.Q f4229o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final T2.A f4230p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final T2.Q f4231q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final T2.A f4232r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final T2.O f4233s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final T2.O f4234t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public MediaController f4235u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f4236v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f4237w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f4238x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f4239y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public PlaybackSnapshot f4240z;

    public S2(Context context, ArApi arApi, UserPrefsStore userPrefsStore, TrackDao trackDao, PlaylistDao playlistDao, DownloadDao downloadDao, OfflineDownloadManager offlineDownloadManager, AudioEffectsManager audioEffectsManager, e3.c cVar, ProfileRepository profileRepository, U1.l lVar) {
        E2.l.e("appContext", context);
        E2.l.e("api", arApi);
        E2.l.e("prefs", userPrefsStore);
        E2.l.e("trackDao", trackDao);
        E2.l.e("playlistDao", playlistDao);
        E2.l.e("downloadDao", downloadDao);
        E2.l.e("offline", offlineDownloadManager);
        E2.l.e("effects", audioEffectsManager);
        E2.l.e("json", cVar);
        E2.l.e("profileRepo", profileRepository);
        E2.l.e("governor", lVar);
        this.f4216b = context;
        this.f4217c = arApi;
        this.f4218d = userPrefsStore;
        this.f4219e = trackDao;
        this.f4220f = playlistDao;
        this.f4221g = downloadDao;
        this.f4222h = offlineDownloadManager;
        this.f4223i = audioEffectsManager;
        this.f4224j = cVar;
        this.f4225k = profileRepository;
        this.f4226l = lVar;
        Settings settings = new Settings((String) null, (String) null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, (String) null, (String) null, false, 0, false, 0.0f, false, (List) null, 0.0f, false, false, false, 0.0f, 8388607, (E2.g) null);
        LibrarySnapshot librarySnapshot = new LibrarySnapshot((List) null, (List) null, (List) null, (List) null, (List) null, 31, (E2.g) null);
        p067r2.u uVar = p067r2.u.f10571d;
        p067r2.t tVar = p067r2.t.f10570d;
        T2.Q qB = T2.F.b(new j4(true, settings, false, librarySnapshot, uVar, tVar, tVar, tVar, null, p067r2.v.f10572d, uVar, T2.HOME, C1.f3757d, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, "", false, 0.0d, tVar, 0, false, "off", false, "normal", false, null, null, new R0("idle", tVar, tVar, "", null), new Q3(), new W3(null, null, 15), new C0210a2("", false, null, null), false, new U1.n()));
        this.f4227m = qB;
        this.f4228n = new T2.A(qB);
        T2.Q qB2 = T2.F.b(new X2());
        this.f4229o = qB2;
        this.f4230p = new T2.A(qB2);
        T2.Q qB3 = T2.F.b(new U1.c(0L, 0L, 0L, 0.0f, 0.0f, 0.0f, 60.0f, 0.0f, U1.b.METRICS));
        this.f4231q = qB3;
        this.f4232r = new T2.A(qB3);
        this.f4233s = audioEffectsManager.getWaveform();
        this.f4234t = audioEffectsManager.getActive();
        this.f4240z = new PlaybackSnapshot((List) null, 0, (String) null, false, (String) null, false, (String) null, 127, (E2.g) null);
        this.f4203B = new ArrayList();
        this.f4208I = "";
        this.f4214O = new LinkedHashMap();
        AbstractC0180y.q(androidx.lifecycle.N.h(this), null, null, new C0250i2(this, null), 3);
        AbstractC0180y.q(androidx.lifecycle.N.h(this), null, null, new C0255j2(this, null), 3);
        AbstractC0180y.q(androidx.lifecycle.N.h(this), null, null, new C0260k2(this, null), 3);
        AbstractC0180y.q(androidx.lifecycle.N.h(this), null, null, new C0265l2(this, null), 3);
        AbstractC0180y.q(androidx.lifecycle.N.h(this), null, null, new C0270m2(this, null), 3);
        AbstractC0180y.q(androidx.lifecycle.N.h(this), null, null, new C0275n2(this, null), 3);
        AbstractC0180y.q(androidx.lifecycle.N.h(this), null, null, new C0280o2(this, null), 3);
        AbstractC0180y.q(androidx.lifecycle.N.h(this), null, null, new C0285p2(this, null), 3);
        AbstractC0180y.q(androidx.lifecycle.N.h(this), null, null, new C0290q2(this, null), 3);
        com.google.common.util.concurrent.A aBuildAsync = new MediaController.Builder(context, new SessionToken(context, new ComponentName(context, (Class<?>) PlaybackService.class))).buildAsync();
        E2.l.d("buildAsync(...)", aBuildAsync);
        aBuildAsync.addListener(new RunnableC0235f2(aBuildAsync, this, 0), Build.VERSION.SDK_INT >= 28 ? V0.a.d(context) : new Z0.c(new Handler(context.getMainLooper())));
        M();
        AbstractC0180y.q(androidx.lifecycle.N.h(this), null, null, new C0299s2(this, null), 3);
        AbstractC0180y.q(androidx.lifecycle.N.h(this), null, null, new M2(this, null), 3);
        this.f4215P = new C0304t2(this);
    }

    public static /* synthetic */ void F(S2 s3, String str, Integer num, int i4) {
        if ((i4 & 2) != 0) {
            num = null;
        }
        s3.E(str, num, null);
    }

    public static int P(String str) {
        if (E2.l.a(str, TtmlNode.COMBINE_ALL)) {
            return 2;
        }
        return E2.l.a(str, "one") ? 1 : 0;
    }

    public static final void f(S2 s3, List list) {
        T2.Q q4;
        Object value;
        j4 j4Var;
        LinkedHashMap linkedHashMapT;
        s3.getClass();
        if (list.isEmpty()) {
            return;
        }
        do {
            q4 = s3.f4227m;
            value = q4.getValue();
            j4Var = (j4) value;
            linkedHashMapT = p067r2.x.t(j4Var.f4700e);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Track track = (Track) it.next();
                linkedHashMapT.put(track.getId(), track);
            }
        } while (!q4.h(value, j4.a(j4Var, null, false, null, linkedHashMapT, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -17, 65535)));
        p070s1.a aVarH = androidx.lifecycle.N.h(s3);
        X2.e eVar = Q2.F.f2914a;
        AbstractC0180y.q(aVarH, X2.d.f5281f, null, new D2(s3, list, null), 2);
    }

    public static final Object g(S2 s3, List list, w2.i iVar) throws Throwable {
        T2.Q q4;
        Object value;
        j4 j4Var;
        LinkedHashMap linkedHashMapT;
        s3.getClass();
        boolean zIsEmpty = list.isEmpty();
        p064q2.y yVar = p064q2.y.f10150a;
        if (zIsEmpty) {
            return yVar;
        }
        do {
            q4 = s3.f4227m;
            value = q4.getValue();
            j4Var = (j4) value;
            linkedHashMapT = p067r2.x.t(j4Var.f4700e);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Track track = (Track) it.next();
                linkedHashMapT.put(track.getId(), track);
            }
        } while (!q4.h(value, j4.a(j4Var, null, false, null, linkedHashMapT, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -17, 65535)));
        X2.e eVar = Q2.F.f2914a;
        Object objY = AbstractC0180y.y(X2.d.f5281f, new E2(s3, list, null), iVar);
        return objY == p083v2.a.f12117d ? objY : yVar;
    }

    public static void g0(S2 s3, String str) {
        s3.getClass();
        E2.l.e("trackId", str);
        T2.Q q4 = s3.f4227m;
        if (!E2.l.a(((j4) q4.getValue()).E, str) || ((j4) q4.getValue()).f4681H.isEmpty()) {
            s3.I(str, null);
        } else {
            s3.f0();
        }
    }

    public static final void h(S2 s3) {
        Object value;
        j4 j4Var;
        MediaController mediaController = s3.f4235u;
        if (mediaController == null) {
            return;
        }
        T2.Q q4 = s3.f4227m;
        j4 j4Var2 = (j4) q4.getValue();
        if (mediaController.getMediaItemCount() == 0) {
            return;
        }
        long currentPosition = mediaController.getCurrentPosition();
        if (currentPosition < 0) {
            currentPosition = 0;
        }
        double d4 = currentPosition / 1000.0d;
        long duration = mediaController.getDuration();
        Double dValueOf = (duration == androidx.media3.common.C.TIME_UNSET || duration <= 0) ? null : Double.valueOf(duration / 1000.0d);
        double dDoubleValue = dValueOf != null ? dValueOf.doubleValue() : j4Var2.f4680G;
        long bufferedPosition = mediaController.getBufferedPosition();
        double d5 = (bufferedPosition >= 0 ? bufferedPosition : 0L) / 1000.0d;
        int currentMediaItemIndex = mediaController.getCurrentMediaItemIndex();
        if (currentMediaItemIndex < 0) {
            currentMediaItemIndex = 0;
        }
        if (j4Var2.f4678C) {
            boolean zIsInfinite = Double.isInfinite(d4);
            T2.Q q5 = s3.f4229o;
            if (zIsInfinite || Double.isNaN(d4)) {
                d4 = ((X2) q5.getValue()).f4372a;
            }
            if (Double.isInfinite(d5) || Double.isNaN(d5)) {
                d5 = ((X2) q5.getValue()).f4373b;
            }
            X2 x3 = new X2(d4, d5);
            q5.getClass();
            q5.i(null, x3);
            if ((dDoubleValue <= 0.0d || Math.abs(dDoubleValue - j4Var2.f4680G) <= 0.05d) && currentMediaItemIndex == j4Var2.f4682I) {
                return;
            }
            do {
                value = q4.getValue();
                j4Var = (j4) value;
            } while (!q4.h(value, j4.a(j4Var, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, dDoubleValue > 0.0d ? dDoubleValue : j4Var.f4680G, null, currentMediaItemIndex, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65530)));
        }
    }

    public static void j0(S2 s3, Float f4, Float f5, Float f6, Float f7, Float f8, Float f9, Float f10, int i4) {
        Float f11 = (i4 & 1) != 0 ? null : f4;
        Float f12 = (i4 & 2) != 0 ? null : f5;
        Float f13 = (i4 & 4) != 0 ? null : f6;
        Float f14 = (i4 & 8) != 0 ? null : f7;
        Float f15 = (i4 & 16) != 0 ? null : f8;
        Float f16 = (i4 & 32) != 0 ? null : f9;
        final Float f17 = (i4 & 64) != 0 ? null : f10;
        s3.getClass();
        final Float f18 = f11;
        final Float f19 = f12;
        final Float f20 = f13;
        final Float f21 = f14;
        final Float f22 = f15;
        final Float f23 = f16;
        s3.n0(new D2.c() { // from class: V1.e2
            @Override // D2.c
            public final Object invoke(Object obj) {
                Settings settings = (Settings) obj;
                E2.l.e(CmcdData.Factory.STREAMING_FORMAT_SS, settings);
                Float f24 = f18;
                float fB = E1.b.B(f24 != null ? f24.floatValue() : settings.getGlassIntensity(), 0.0f, 1.0f);
                Float f25 = f19;
                float fB2 = E1.b.B(f25 != null ? f25.floatValue() : settings.getFrostIntensity(), 0.0f, 1.0f);
                Float f26 = f20;
                float fB3 = E1.b.B(f26 != null ? f26.floatValue() : settings.getRefractionIntensity(), 0.0f, 1.0f);
                Float f27 = f21;
                float fB4 = E1.b.B(f27 != null ? f27.floatValue() : settings.getReflectionIntensity(), 0.0f, 1.0f);
                Float f28 = f22;
                float fB5 = E1.b.B(f28 != null ? f28.floatValue() : settings.getThicknessIntensity(), 0.0f, 1.0f);
                Float f29 = f23;
                float fB6 = E1.b.B(f29 != null ? f29.floatValue() : settings.getAnimationSpeed(), 0.5f, 2.0f);
                Float f30 = f17;
                return settings.copy((7864319 & 1) != 0 ? settings.theme : null, (7864319 & 2) != 0 ? settings.quality : null, (7864319 & 4) != 0 ? settings.glassIntensity : fB, (7864319 & 8) != 0 ? settings.frostIntensity : fB2, (7864319 & 16) != 0 ? settings.refractionIntensity : fB3, (7864319 & 32) != 0 ? settings.reflectionIntensity : fB4, (7864319 & 64) != 0 ? settings.thicknessIntensity : fB5, (7864319 & 128) != 0 ? settings.animationSpeed : fB6, (7864319 & 256) != 0 ? settings.physicsSensitivity : E1.b.B(f30 != null ? f30.floatValue() : settings.getPhysicsSensitivity(), 0.0f, 1.0f), (7864319 & 512) != 0 ? settings.reducedMotion : false, (7864319 & 1024) != 0 ? settings.artworkTransition : null, (7864319 & 2048) != 0 ? settings.lyricStyle : null, (7864319 & 4096) != 0 ? settings.visualizer : false, (7864319 & 8192) != 0 ? settings.crossfade : 0, (7864319 & 16384) != 0 ? settings.gapless : false, (7864319 & 32768) != 0 ? settings.playbackSpeed : 0.0f, (7864319 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? settings.equalizerEnabled : false, (7864319 & 131072) != 0 ? settings.equalizer : null, (7864319 & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0 ? settings.volume : 0.0f, (7864319 & 524288) != 0 ? settings.muted : false, (7864319 & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? settings.launchAnimation : false, (7864319 & 2097152) != 0 ? settings.launchSound : false, (7864319 & 4194304) != 0 ? settings.launchDuration : 0.0f);
            }
        });
    }

    public final void A(C1 c4) {
        T2.Q q4;
        Object value;
        do {
            q4 = this.f4227m;
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, T2.LIBRARY, c4, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -8402945, 65535)));
    }

    public final void B() {
        Object value;
        T2.Q q4 = this.f4227m;
        j4 j4Var = (j4) q4.getValue();
        Track track = (Track) j4Var.f4700e.get(j4Var.E);
        do {
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, true, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -8486913, 65535)));
        if (track != null) {
            s(track);
        }
    }

    public final void C() {
        T2.Q q4;
        Object value;
        do {
            q4 = this.f4227m;
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, true, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -8437761, 65535)));
    }

    public final void D(String str) {
        T2.Q q4;
        Object value;
        do {
            q4 = this.f4227m;
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, true, str, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -3145729, 65535)));
    }

    public final void E(String str, Integer num, String str2) {
        T2.Q q4;
        Object value;
        E2.l.e("trackId", str);
        do {
            q4 = this.f4227m;
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, new i4(str, num, str2), false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -8388609, 65535)));
    }

    public final void G() {
        j4 j4Var = (j4) this.f4227m.getValue();
        PlaybackSnapshot playbackSnapshot = new PlaybackSnapshot(j4Var.f4681H, j4Var.f4682I, j4Var.E, j4Var.f4683J, j4Var.f4684K, j4Var.f4685L, j4Var.f4686M);
        this.f4240z = playbackSnapshot;
        AbstractC0180y.q(androidx.lifecycle.N.h(this), null, null, new B2(this, playbackSnapshot, null), 3);
    }

    public final void H(int i4) {
        MediaController mediaController = this.f4235u;
        if (mediaController == null) {
            return;
        }
        j4 j4Var = (j4) this.f4227m.getValue();
        if (i4 < 0 || i4 >= j4Var.f4681H.size()) {
            return;
        }
        if (i4 == j4Var.f4682I) {
            if (j4Var.f4679F) {
                return;
            }
            f0();
            return;
        }
        mediaController.seekTo(i4, 0L);
        mediaController.setPlayWhenReady(true);
        try {
            mediaController.play();
        } catch (Throwable th) {
            p064q2.a.b(th);
        }
        b0();
        if (j4Var.f4685L) {
            t(i4);
        }
    }

    public final void I(String str, String str2) {
        Object value;
        E2.l.e("trackId", str);
        T2.Q q4 = this.f4227m;
        Track track = (Track) ((j4) q4.getValue()).f4700e.get(str);
        if (track == null) {
            return;
        }
        String strResolveTrackMood = (str2 == null || !MoodsKt.isMoodId(str2)) ? MoodsKt.resolveTrackMood(track) : str2;
        int i4 = this.D + 1;
        this.D = i4;
        Q2.B b4 = this.E;
        if (b4 != null) {
            b4.b(null);
        }
        this.f4205F = false;
        do {
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, true, null, null, null, null, null, null, false, null, -1, 65151)));
        a0(p016e1.f.l(str), 0, true, strResolveTrackMood);
        r(i4, strResolveTrackMood);
    }

    public final void J(List list) {
        T2.Q q4;
        Object value;
        E2.l.e("trackIds", list);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            q4 = this.f4227m;
            if (!zHasNext) {
                break;
            }
            Object next = it.next();
            if (((j4) q4.getValue()).f4700e.containsKey((String) next)) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        List listA0 = p067r2.l.a0(arrayList);
        Collections.shuffle(listA0);
        K((String) p067r2.l.H(listA0), listA0);
        MediaController mediaController = this.f4235u;
        if (mediaController != null) {
            mediaController.setShuffleModeEnabled(true);
        }
        do {
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, true, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65527)));
        G();
        Z("Shuffling this collection", "success");
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0023  */
    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    /* JADX WARN: Code duplicated, block: B:17:0x002f  */
    public final void K(String str, List list) {
        E2.l.e("trackId", str);
        j4 j4Var = (j4) this.f4227m.getValue();
        if (j4Var.f4700e.containsKey(str)) {
            if (list == null) {
                list = j4Var.f4681H;
                if (list.isEmpty()) {
                    list = null;
                }
                if (list == null) {
                    list = p016e1.f.l(str);
                }
            } else {
                if (list.isEmpty()) {
                    list = null;
                }
                if (list == null) {
                    list = j4Var.f4681H;
                    if (list.isEmpty()) {
                        list = null;
                    }
                    if (list == null) {
                        list = p016e1.f.l(str);
                    }
                }
            }
            ArrayList arrayListZ = p067r2.l.Z(list);
            if (!arrayListZ.contains(str)) {
                arrayListZ.add(0, str);
            }
            int iIndexOf = arrayListZ.indexOf(str);
            this.D++;
            Q2.B b4 = this.E;
            if (b4 != null) {
                b4.b(null);
            }
            this.f4205F = false;
            a0(arrayListZ, iIndexOf, false, "normal");
        }
    }

    public final void L() {
        MediaController mediaController = this.f4235u;
        if (mediaController == null) {
            return;
        }
        j4 j4Var = (j4) this.f4227m.getValue();
        if (mediaController.getCurrentPosition() > 4000) {
            mediaController.seekTo(0L);
            T2.Q q4 = this.f4229o;
            X2 x2A = X2.a((X2) q4.getValue(), 0.0d);
            q4.getClass();
            q4.i(null, x2A);
            return;
        }
        ArrayList arrayList = this.f4203B;
        String str = (String) p067r2.l.I(arrayList);
        if (str != null && j4Var.f4681H.contains(str) && !str.equals(j4Var.E)) {
            arrayList.remove(0);
            this.f4204C = true;
            mediaController.seekTo(j4Var.f4681H.indexOf(str), 0L);
            mediaController.setPlayWhenReady(true);
            try {
                mediaController.play();
            } catch (Throwable th) {
                p064q2.a.b(th);
            }
            b0();
            return;
        }
        this.f4204C = true;
        if (j4Var.f4681H.size() <= 1) {
            mediaController.seekTo(0L);
            return;
        }
        int i4 = j4Var.f4682I - 1;
        List list = j4Var.f4681H;
        mediaController.seekTo((list.size() + i4) % list.size(), 0L);
        mediaController.setPlayWhenReady(true);
        try {
            mediaController.play();
        } catch (Throwable th2) {
            p064q2.a.b(th2);
        }
        b0();
    }

    public final void M() {
        T2.Q q4;
        Object value;
        j4 j4Var;
        List list;
        List list2;
        String str;
        Q2.B b4 = this.f4206G;
        if (b4 == null || !b4.isActive()) {
            do {
                q4 = this.f4227m;
                value = q4.getValue();
                j4Var = (j4) value;
                R0 r0 = j4Var.f4690Q;
                list = r0.f4154b;
                E2.l.e("latestIds", list);
                list2 = r0.f4155c;
                E2.l.e("trendingIds", list2);
                str = r0.f4156d;
                E2.l.e("trendingLabel", str);
            } while (!q4.h(value, j4.a(j4Var, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, new R0("loading", list, list2, str, null), null, null, null, false, null, -1, 64511)));
            this.f4206G = AbstractC0180y.q(androidx.lifecycle.N.h(this), null, null, new C2(this, null), 3);
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ar.music.app.data.UserPlaylist.copy$default(com.ar.music.app.data.UserPlaylist, java.lang.String, java.lang.String, java.lang.String, java.util.List, java.lang.String, java.lang.String, long, int, java.lang.Object):com.ar.music.app.data.UserPlaylist */
    public final void N(String str, String str2) {
        Object next;
        Object value;
        j4 j4Var;
        ArrayList arrayList;
        E2.l.e("playlistId", str);
        E2.l.e("trackId", str2);
        T2.Q q4 = this.f4227m;
        Iterator it = ((j4) q4.getValue()).f4701f.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!E2.l.a(((UserPlaylist) next).getId(), str));
        UserPlaylist userPlaylist = (UserPlaylist) next;
        if (userPlaylist == null) {
            return;
        }
        List<String> trackIds = userPlaylist.getTrackIds();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : trackIds) {
            if (!E2.l.a((String) obj, str2)) {
                arrayList2.add(obj);
            }
        }
        UserPlaylist userPlaylistCopy = userPlaylist.copy((119 & 1) != 0 ? userPlaylist.id : null, (119 & 2) != 0 ? userPlaylist.name : null, (119 & 4) != 0 ? userPlaylist.description : null, (119 & 8) != 0 ? userPlaylist.trackIds : arrayList2, (119 & 16) != 0 ? userPlaylist.paletteKey : null, (119 & 32) != 0 ? userPlaylist.artStyle : null, (119 & 64) != 0 ? userPlaylist.createdAt : 0L);
        do {
            value = q4.getValue();
            j4Var = (j4) value;
            List<UserPlaylist> list = j4Var.f4701f;
            arrayList = new ArrayList(p067r2.n.y(list, 10));
            for (UserPlaylist userPlaylist2 : list) {
                if (E2.l.a(userPlaylist2.getId(), str)) {
                    userPlaylist2 = userPlaylistCopy;
                }
                arrayList.add(userPlaylist2);
            }
        } while (!q4.h(value, j4.a(j4Var, null, false, null, null, arrayList, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -33, 65535)));
        AbstractC0180y.q(androidx.lifecycle.N.h(this), null, null, new F2(this, userPlaylistCopy, null), 3);
    }

    public final void O(int i4, int i5) {
        Object value;
        j4 j4Var;
        int iIndexOf;
        MediaController mediaController = this.f4235u;
        if (mediaController == null) {
            return;
        }
        T2.Q q4 = this.f4227m;
        j4 j4Var2 = (j4) q4.getValue();
        int size = j4Var2.f4681H.size();
        if (i4 == i5 || i4 < 0 || i4 >= size || i5 < 0 || i5 >= size) {
            return;
        }
        mediaController.moveMediaItem(i4, i5);
        ArrayList arrayListZ = p067r2.l.Z(j4Var2.f4681H);
        arrayListZ.add(i5, (String) arrayListZ.remove(i4));
        do {
            value = q4.getValue();
            j4Var = (j4) value;
            iIndexOf = arrayListZ.indexOf(j4Var.E);
            if (iIndexOf < 0) {
                iIndexOf = 0;
            }
        } while (!q4.h(value, j4.a(j4Var, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayListZ, iIndexOf, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65529)));
        G();
    }

    public final void Q() {
        Object value;
        MediaController mediaController = this.f4235u;
        if (mediaController == null) {
            return;
        }
        T2.Q q4 = this.f4227m;
        if (N2.o.G0(((j4) q4.getValue()).E)) {
            return;
        }
        do {
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, true, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, Log.LOG_LEVEL_OFF, 65023)));
        T2.Q q5 = this.f4229o;
        X2 x2A = X2.a((X2) q5.getValue(), 0.0d);
        q5.getClass();
        q5.i(null, x2A);
        mediaController.seekTo(0L);
        mediaController.prepare();
        mediaController.setPlayWhenReady(true);
        try {
            mediaController.play();
        } catch (Throwable th) {
            p064q2.a.b(th);
        }
        b0();
    }

    public final void R(String str) {
        Object value;
        Object value2;
        E2.l.e("query", str);
        String string = N2.o.b1(str).toString();
        int i4 = this.f4210K + 1;
        this.f4210K = i4;
        Q2.B b4 = this.f4209J;
        if (b4 != null) {
            b4.b(null);
        }
        int length = string.length();
        T2.Q q4 = this.f4227m;
        if (length < 2) {
            do {
                value2 = q4.getValue();
            } while (!q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, new W3(str, "idle", 12), null, false, null, -1, 61439)));
        } else {
            do {
                value = q4.getValue();
            } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, new W3(str, "loading", 12), null, false, null, -1, 61439)));
            this.f4209J = AbstractC0180y.q(androidx.lifecycle.N.h(this), null, null, new I2(this, string, i4, str, null), 3);
        }
    }

    public final void S(double d4) {
        MediaController mediaController = this.f4235u;
        if (mediaController == null) {
            return;
        }
        if (d4 < 0.0d) {
            d4 = 0.0d;
        }
        mediaController.seekTo((long) (((double) 1000) * d4));
        T2.Q q4 = this.f4229o;
        X2 x2A = X2.a((X2) q4.getValue(), d4);
        q4.getClass();
        q4.i(null, x2A);
    }

    public final void T(boolean z3) {
        T2.Q q4;
        Object value;
        do {
            q4 = this.f4227m;
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, z3, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -262145, 65535)));
    }

    public final void U(boolean z3) {
        T2.Q q4;
        Object value;
        do {
            q4 = this.f4227m;
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, z3, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -524289, 65535)));
    }

    public final void V(C1 c4) {
        T2.Q q4;
        Object value;
        E2.l.e("tab", c4);
        do {
            q4 = this.f4227m;
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, c4, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -8392705, 65535)));
    }

    public final void W(boolean z3) {
        T2.Q q4;
        Object value;
        do {
            q4 = this.f4227m;
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, z3, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -12582913, 65535)));
    }

    public final void X(boolean z3) {
        T2.Q q4;
        Object value;
        do {
            q4 = this.f4227m;
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, z3, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -8421377, 65535)));
    }

    public final void Y(boolean z3) {
        T2.Q q4;
        Object value;
        do {
            q4 = this.f4227m;
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, z3, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -8519681, 65535)));
    }

    public final void Z(String str, String str2) {
        T2.Q q4;
        Object value;
        E2.l.e("message", str);
        E2.l.e("tone", str2);
        long j4 = this.f4213N + 1;
        this.f4213N = j4;
        do {
            q4 = this.f4227m;
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, new h4(j4, str, str2), false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -134217729, 65535)));
        Q2.B b4 = this.f4212M;
        if (b4 != null) {
            b4.b(null);
        }
        this.f4212M = AbstractC0180y.q(androidx.lifecycle.N.h(this), null, null, new K2(this, j4, null), 3);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a0(List list, int i4, boolean z3, String str) {
        ArrayList arrayList;
        String str2;
        int i5;
        j4 j4Var;
        MediaController mediaController = this.f4235u;
        if (mediaController == null) {
            Z("Player is still starting. Try again in a moment.", "warning");
            return;
        }
        T2.Q q4 = this.f4227m;
        j4 j4Var2 = (j4) q4.getValue();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (j4Var2.f4700e.containsKey((String) obj)) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        boolean z4 = false;
        int iC = E1.b.C(i4, 0, p067r2.m.t(arrayList2));
        String str3 = (String) arrayList2.get(iC);
        ArrayList arrayList3 = new ArrayList(p067r2.n.y(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(j((Track) p067r2.x.l((String) it.next(), j4Var2.f4700e)));
        }
        Track track = (Track) j4Var2.f4700e.get(str3);
        double durationSec = track != null ? track.getDurationSec() : 0;
        while (true) {
            Object value = q4.getValue();
            j4 j4Var3 = (j4) value;
            double d4 = durationSec;
            arrayList = arrayList3;
            str2 = str3;
            i5 = iC;
            boolean z5 = z4;
            ArrayList arrayList4 = arrayList2;
            j4Var = j4Var2;
            if (q4.h(value, j4.a(j4Var3, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, str2, true, d4, arrayList4, i5, false, null, z3, str, z3 ? j4Var3.f4687N : z4, null, null, null, null, null, null, false, null, 1073741823, 64536))) {
                break;
            }
            str3 = str2;
            iC = i5;
            durationSec = d4;
            arrayList3 = arrayList;
            z4 = z5;
            arrayList2 = arrayList4;
            j4Var2 = j4Var;
        }
        X2 x3 = new X2();
        T2.Q q5 = this.f4229o;
        q5.getClass();
        q5.i(null, x3);
        if (!N2.o.G0(str2)) {
            k0(new G1.C(str2, 2));
        }
        mediaController.setMediaItems(arrayList, i5, 0L);
        mediaController.prepare();
        mediaController.setPlayWhenReady(true);
        b0();
        try {
            mediaController.play();
        } catch (Throwable th) {
            p064q2.a.b(th);
        }
        i(j4Var.f4697b);
        G();
    }

    public final void b0() {
        Context context = this.f4216b;
        try {
            context.startForegroundService(new Intent(context, (Class<?>) PlaybackService.class));
        } catch (Throwable th) {
            p064q2.a.b(th);
        }
    }

    public final void c0() {
        ArrayList arrayList;
        Object obj;
        T2.Q q4;
        MediaController mediaController = this.f4235u;
        if (mediaController == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(mediaController.getMediaItemCount());
        int mediaItemCount = mediaController.getMediaItemCount();
        for (int i4 = 0; i4 < mediaItemCount; i4++) {
            arrayList2.add(mediaController.getMediaItemAt(i4).mediaId);
        }
        int currentMediaItemIndex = mediaController.getCurrentMediaItemIndex();
        if (currentMediaItemIndex < 0) {
            currentMediaItemIndex = 0;
        }
        while (true) {
            T2.Q q5 = this.f4227m;
            Object value = q5.getValue();
            j4 j4VarA = (j4) value;
            if (E2.l.a(j4VarA.f4681H, arrayList2) && j4VarA.f4682I == currentMediaItemIndex) {
                arrayList = arrayList2;
                obj = value;
                q4 = q5;
            } else {
                arrayList = arrayList2;
                j4VarA = j4.a(j4VarA, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, arrayList, currentMediaItemIndex, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65529);
                obj = value;
                q4 = q5;
            }
            if (q4.h(obj, j4VarA)) {
                return;
            } else {
                arrayList2 = arrayList;
            }
        }
    }

    public final void d0(String str) {
        Object next;
        Object value;
        j4 j4Var;
        LinkedHashSet linkedHashSet;
        Map map;
        E2.l.e("trackId", str);
        T2.Q q4 = this.f4227m;
        j4 j4Var2 = (j4) q4.getValue();
        Track track = (Track) j4Var2.f4700e.get(str);
        if (track == null || j4Var2.f4705j.contains(str)) {
            return;
        }
        Iterator it = j4Var2.f4702g.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!E2.l.a(((DownloadRecord) next).getTrackId(), str));
        if (((DownloadRecord) next) != null) {
            p070s1.a aVarH = androidx.lifecycle.N.h(this);
            X2.e eVar = Q2.F.f2914a;
            AbstractC0180y.q(aVarH, X2.d.f5281f, null, new O2(this, str, null), 2);
            return;
        }
        String videoId = track.getVideoId();
        if (videoId == null || N2.o.G0(videoId)) {
            Z("This track cannot be downloaded.", "warning");
            return;
        }
        do {
            value = q4.getValue();
            j4Var = (j4) value;
            Set set = j4Var.f4705j;
            E2.l.e("<this>", set);
            linkedHashSet = new LinkedHashSet(p067r2.x.n(set.size() + 1));
            linkedHashSet.addAll(set);
            linkedHashSet.add(str);
            Float fValueOf = Float.valueOf(0.0f);
            Map map2 = j4Var.f4706k;
            E2.l.e("<this>", map2);
            if (map2.isEmpty()) {
                Map mapSingletonMap = Collections.singletonMap(str, fValueOf);
                E2.l.d("singletonMap(...)", mapSingletonMap);
                map = mapSingletonMap;
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
                linkedHashMap.put(str, fValueOf);
                map = linkedHashMap;
            }
        } while (!q4.h(value, j4.a(j4Var, null, false, null, null, null, null, null, null, linkedHashSet, map, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1537, 65535)));
        AbstractC0180y.q(androidx.lifecycle.N.h(this), null, null, new P2(this, track, str, null), 3);
    }

    @Override // androidx.lifecycle.T
    public final void e() {
        MediaController mediaController = this.f4235u;
        if (mediaController != null) {
            mediaController.removeListener(this.f4215P);
        }
        try {
            MediaController mediaController2 = this.f4235u;
            if (mediaController2 != null) {
                mediaController2.release();
            }
        } catch (Throwable th) {
            p064q2.a.b(th);
        }
        this.f4235u = null;
    }

    public final void e0(String str) {
        E2.l.e("trackId", str);
        boolean zContains = ((j4) this.f4227m.getValue()).f4699d.getLikedTrackIds().contains(str);
        k0(new C0215b2(zContains, str, 0));
        Z(zContains ? "Removed from Liked Songs" : "Added to Liked Songs", "success");
    }

    public final void f0() {
        Object value;
        MediaController mediaController = this.f4235u;
        if (mediaController == null) {
            return;
        }
        T2.Q q4 = this.f4227m;
        j4 j4Var = (j4) q4.getValue();
        if (N2.o.G0(j4Var.E)) {
            return;
        }
        if (mediaController.isPlaying()) {
            mediaController.pause();
            return;
        }
        int playbackState = mediaController.getPlaybackState();
        if (playbackState == 1) {
            mediaController.prepare();
            mediaController.setPlayWhenReady(true);
            try {
                mediaController.play();
            } catch (Throwable th) {
                p064q2.a.b(th);
            }
            b0();
        } else if (playbackState != 4) {
            mediaController.setPlayWhenReady(true);
            try {
                mediaController.play();
            } catch (Throwable th2) {
                p064q2.a.b(th2);
            }
            b0();
        } else if (j4Var.f4685L) {
            this.f4205F = true;
            if (!j4Var.f4687N) {
                r(this.D, j4Var.f4686M);
            }
        } else {
            int currentMediaItemIndex = mediaController.getCurrentMediaItemIndex();
            if (currentMediaItemIndex < 0) {
                currentMediaItemIndex = 0;
            }
            mediaController.seekTo(currentMediaItemIndex, 0L);
            mediaController.setPlayWhenReady(true);
            try {
                mediaController.play();
            } catch (Throwable th3) {
                p064q2.a.b(th3);
            }
            b0();
        }
        do {
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65023)));
    }

    public final void h0(String str, List list) {
        E2.l.e("trackId", str);
        if (E2.l.a(((j4) this.f4227m.getValue()).E, str)) {
            f0();
        } else {
            K(str, list);
        }
    }

    public final void i(Settings settings) {
        MediaController mediaController = this.f4235u;
        if (mediaController != null) {
            try {
                float fB = 0.0f;
                if (!settings.getMuted()) {
                    fB = E1.b.B(settings.getVolume(), 0.0f, 1.0f);
                }
                mediaController.setVolume(fB);
            } catch (Throwable th) {
                p064q2.a.b(th);
            }
            try {
                mediaController.setPlaybackSpeed(settings.getPlaybackSpeed());
            } catch (Throwable th2) {
                p064q2.a.b(th2);
            }
        }
        boolean equalizerEnabled = settings.getEqualizerEnabled();
        List<Float> equalizer = settings.getEqualizer();
        AudioEffectsManager audioEffectsManager = this.f4223i;
        audioEffectsManager.applyEqualizer(equalizerEnabled, equalizer);
        boolean z3 = ((j4) this.f4227m.getValue()).f4694U;
        audioEffectsManager.setVisualizerPermission(z3);
        audioEffectsManager.setVisualizerWanted(settings.getVisualizer() && z3);
    }

    public final void i0(List list) {
        E2.l.e("preset", list);
        ArrayList arrayList = new ArrayList(5);
        int i4 = 0;
        while (i4 < 5) {
            arrayList.add(Float.valueOf(E1.b.B(((Number) ((i4 < 0 || i4 >= list.size()) ? Float.valueOf(0.0f) : list.get(i4))).floatValue(), -1.0f, 1.0f)));
            i4++;
        }
        n0(new C0240g2(1, arrayList));
        Z("Equalizer preset applied", "default");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0070, please report this as an issue */
    public final MediaItem j(Track track) {
        Object next;
        Uri uri;
        Iterator it = ((j4) this.f4227m.getValue()).f4702g.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            DownloadRecord downloadRecord = (DownloadRecord) next;
            if (E2.l.a(downloadRecord.getTrackId(), track.getId()) && new File(downloadRecord.getFilePath()).exists()) {
                break;
            }
        }
        DownloadRecord downloadRecord2 = (DownloadRecord) next;
        Uri uriFromFile = downloadRecord2 != null ? Uri.fromFile(new File(downloadRecord2.getFilePath())) : Uri.parse(this.f4217c.audioUrl(track));
        String artworkUrl = track.getArtworkUrl();
        if (artworkUrl == null) {
            uri = Uri.parse("android.resource://" + this.f4216b.getPackageName() + "/2131099649");
        } else {
            String str = N2.v.s0(artworkUrl, false, "http") ? artworkUrl : null;
            if (str == null || (uri = Uri.parse(str)) == null) {
                uri = Uri.parse("android.resource://" + this.f4216b.getPackageName() + "/2131099649");
            }
        }
        Bundle bundle = new Bundle();
        bundle.putString("trackId", track.getId());
        bundle.putString("mood", MoodsKt.resolveTrackMood(track));
        bundle.putBoolean("offline", downloadRecord2 != null);
        MediaItem mediaItemBuild = new MediaItem.Builder().setMediaId(track.getId()).setUri(uriFromFile).setMediaMetadata(new MediaMetadata.Builder().setTitle(track.getTitle()).setArtist(track.getArtistLineDisplay()).setAlbumTitle(track.getAlbumTitle()).setArtworkUri(uri).setExtras(bundle).build()).build();
        E2.l.d("build(...)", mediaItemBuild);
        return mediaItemBuild;
    }

    public final void k() {
        T2.Q q4;
        Object value;
        do {
            q4 = this.f4227m;
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -8193, 65535)));
    }

    public final void k0(D2.c cVar) {
        Object value;
        T2.Q q4 = this.f4227m;
        LibrarySnapshot librarySnapshot = (LibrarySnapshot) cVar.invoke(((j4) q4.getValue()).f4699d);
        do {
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, librarySnapshot, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -9, 65535)));
        AbstractC0180y.q(androidx.lifecycle.N.h(this), null, null, new Q2(this, librarySnapshot, null), 3);
        v();
    }

    public final void l() {
        T2.Q q4;
        Object value;
        do {
            q4 = this.f4227m;
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -65537, 65535)));
    }

    public final void l0(String str, boolean z3) {
        T2.Q q4;
        Object value;
        j4 j4VarA;
        n0(new C0215b2(str, z3));
        if (str.equals("reducedMotion") && z3) {
            do {
                q4 = this.f4227m;
                value = q4.getValue();
                j4VarA = (j4) value;
                if (j4VarA.f4720y && !j4VarA.f4721z) {
                    j4VarA = j4.a(j4VarA, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -16777217, 65535);
                }
            } while (!q4.h(value, j4VarA));
        }
    }

    public final void m() {
        T2.Q q4;
        Object value;
        do {
            q4 = this.f4227m;
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -114689, 65535)));
    }

    public final void m0(String str, String str2) {
        E2.l.e("value", str2);
        n0(new R2.c(str, str2, 4));
    }

    public final void n() {
        T2.Q q4;
        Object value;
        do {
            q4 = this.f4227m;
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -3145729, 65535)));
    }

    public final void n0(D2.c cVar) {
        S2 s3 = this;
        T2.Q q4 = s3.f4227m;
        Settings settings = (Settings) cVar.invoke(((j4) q4.getValue()).f4697b);
        while (true) {
            Object value = q4.getValue();
            if (q4.h(value, j4.a((j4) value, settings, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, U1.m.a(settings.getQuality(), (U1.a) s3.f4226l.f3584e.getValue()), -3, 32767))) {
                i(settings);
                AbstractC0180y.q(androidx.lifecycle.N.h(this), null, null, new R2(this, settings, null), 3);
                return;
            }
            s3 = this;
        }
    }

    public final void o() {
        T2.Q q4;
        Object value;
        do {
            q4 = this.f4227m;
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -50331649, 65535)));
    }

    public final void p(Track track) {
        C0210a2 c0210a2 = ((j4) this.f4227m.getValue()).f4693T;
        if (!E2.l.a(c0210a2.f4453a, track.getId()) || (!c0210a2.f4454b && c0210a2.f4455c == null && c0210a2.f4456d == null)) {
            s(track);
        }
    }

    public final String q() {
        j4 j4Var = (j4) this.f4227m.getValue();
        String string = Instant.now().toString();
        E2.l.d("toString(...)", string);
        Settings settings = j4Var.f4697b;
        LibrarySnapshot librarySnapshot = j4Var.f4699d;
        List<String> likedTrackIds = librarySnapshot.getLikedTrackIds();
        List<String> savedAlbumIds = librarySnapshot.getSavedAlbumIds();
        List<String> followedArtistIds = librarySnapshot.getFollowedArtistIds();
        List list = j4Var.f4702g;
        ArrayList arrayList = new ArrayList(p067r2.n.y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((DownloadRecord) it.next()).getTrackId());
        }
        String str = null;
        ExportProfile exportProfile = null;
        LibraryExport libraryExport = new LibraryExport(string, str, exportProfile, settings, new ExportLibraryLists(likedTrackIds, savedAlbumIds, followedArtistIds, arrayList, j4Var.f4701f, librarySnapshot.getRecentlyPlayedIds(), librarySnapshot.getRecentSearches()), new ExportQueue(j4Var.f4681H, j4Var.f4682I, j4Var.f4683J, j4Var.f4684K), 6, (E2.g) null);
        e3.c cVar = this.f4224j;
        cVar.getClass();
        return cVar.b(LibraryExport.Companion.serializer(), libraryExport);
    }

    public final void r(int i4, String str) {
        Q2.B b4 = this.E;
        if (b4 != null) {
            b4.b(null);
        }
        this.E = AbstractC0180y.q(androidx.lifecycle.N.h(this), null, null, new C0329y2(i4, this, str, null), 3);
    }

    public final void s(Track track) {
        Object value;
        Object value2;
        LyricsDoc lyricsDoc = (LyricsDoc) this.f4214O.get(track.getId());
        T2.Q q4 = this.f4227m;
        if (lyricsDoc != null) {
            do {
                value2 = q4.getValue();
            } while (!q4.h(value2, j4.a((j4) value2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, new C0210a2(track.getId(), false, lyricsDoc, null), false, null, -1, 57343)));
            return;
        }
        Q2.B b4 = this.f4211L;
        if (b4 != null) {
            b4.b(null);
        }
        do {
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, new C0210a2(track.getId(), true, null, null), false, null, -1, 57343)));
        this.f4211L = AbstractC0180y.q(androidx.lifecycle.N.h(this), null, null, new C0334z2(this, track, null), 3);
    }

    public final void t(int i4) {
        j4 j4Var = (j4) this.f4227m.getValue();
        if (!j4Var.f4685L || j4Var.f4687N || (j4Var.f4681H.size() - 1) - i4 > 3) {
            return;
        }
        Q2.B b4 = this.E;
        if (b4 == null || !b4.isActive()) {
            String strResolveTrackMood = MoodsKt.resolveTrackMood((Track) j4Var.f4700e.get(j4Var.E));
            int i5 = this.D;
            if (E2.l.a(strResolveTrackMood, "normal")) {
                String str = j4Var.f4686M;
                if (!E2.l.a(str, "normal")) {
                    strResolveTrackMood = str;
                }
            }
            r(i5, strResolveTrackMood);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void u() {
        MediaController mediaController;
        int i4;
        ArrayList arrayList;
        if (!this.f4237w && this.f4236v && this.f4238x && this.f4239y && (mediaController = this.f4235u) != null) {
            this.f4237w = true;
            T2.Q q4 = this.f4227m;
            j4 j4Var = (j4) q4.getValue();
            PlaybackSnapshot playbackSnapshot = this.f4240z;
            List<String> queue = playbackSnapshot.getQueue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : queue) {
                if (j4Var.f4700e.containsKey((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            String currentTrackId = playbackSnapshot.getCurrentTrackId();
            if (!arrayList2.contains(currentTrackId)) {
                currentTrackId = null;
            }
            if (currentTrackId == null) {
                currentTrackId = (String) p067r2.l.H(arrayList2);
            }
            int iIndexOf = arrayList2.indexOf(currentTrackId);
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Track track = (Track) j4Var.f4700e.get((String) it.next());
                MediaItem mediaItemJ = track != null ? j(track) : null;
                if (mediaItemJ != null) {
                    arrayList3.add(mediaItemJ);
                }
            }
            if (arrayList3.isEmpty()) {
                return;
            }
            int i5 = 0;
            int iC = E1.b.C(iIndexOf, 0, p067r2.m.t(arrayList3));
            String repeat = p067r2.A.p("off", TtmlNode.COMBINE_ALL, "one").contains(playbackSnapshot.getRepeat()) ? playbackSnapshot.getRepeat() : "off";
            String radioMood = MoodsKt.isMoodId(playbackSnapshot.getRadioMood()) ? playbackSnapshot.getRadioMood() : "normal";
            Track track2 = (Track) j4Var.f4700e.get(currentTrackId);
            while (true) {
                Object value = q4.getValue();
                i4 = iC;
                arrayList = arrayList3;
                ArrayList arrayList4 = arrayList2;
                if (q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, true, null, currentTrackId, false, track2 != null ? track2.getDurationSec() : i5, arrayList4, i4, playbackSnapshot.getShuffle(), repeat, playbackSnapshot.getRadioActive(), radioMood, false, null, null, null, null, null, null, false, null, 805306367, 65408))) {
                    break;
                }
                iC = i4;
                arrayList3 = arrayList;
                arrayList2 = arrayList4;
                i5 = 0;
            }
            X2 x3 = new X2();
            T2.Q q5 = this.f4229o;
            q5.getClass();
            q5.i(null, x3);
            mediaController.setMediaItems(arrayList, i4, 0L);
            mediaController.prepare();
            mediaController.setPlayWhenReady(false);
            mediaController.setShuffleModeEnabled(playbackSnapshot.getShuffle());
            mediaController.setRepeatMode(P(repeat));
            i(j4Var.f4697b);
            if (playbackSnapshot.getRadioActive()) {
                j4Var.f4700e.isEmpty();
            }
        }
    }

    public final void v() {
        Object value;
        T2.Q q4 = this.f4227m;
        j4 j4Var = (j4) q4.getValue();
        List<String> recentlyPlayedIds = j4Var.f4699d.getRecentlyPlayedIds();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = recentlyPlayedIds.iterator();
        while (it.hasNext()) {
            Track track = (Track) j4Var.f4700e.get((String) it.next());
            if (track != null) {
                arrayList.add(track);
            }
        }
        List<Track> listU = p067r2.l.U(arrayList, 12);
        if (listU.size() < 2) {
            if (!E2.l.a(j4Var.f4691R.f4150a, "idle")) {
                do {
                    value = q4.getValue();
                } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, new Q3(), null, null, false, null, -1, 63487)));
            }
            this.f4208I = "";
            Q2.B b4 = this.f4207H;
            if (b4 != null) {
                b4.b(null);
                return;
            }
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Track track2 : listU) {
            String strResolveTrackMood = MoodsKt.resolveTrackMood(track2);
            Integer num = (Integer) linkedHashMap.get(strResolveTrackMood);
            linkedHashMap.put(strResolveTrackMood, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
            String primaryArtist = track2.getPrimaryArtist();
            if (!N2.o.G0(primaryArtist) && !primaryArtist.equals("Unknown artist")) {
                Integer num2 = (Integer) linkedHashMap2.get(primaryArtist);
                linkedHashMap2.put(primaryArtist, Integer.valueOf((num2 != null ? num2.intValue() : 0) + 1));
            }
        }
        Set setEntrySet = linkedHashMap.entrySet();
        E2.l.d("<get-entries>(...)", setEntrySet);
        List listU2 = p067r2.l.U(p067r2.l.T(setEntrySet, new C0249i1(new C0244h1(4), 1)), 2);
        ArrayList arrayList2 = new ArrayList(p067r2.n.y(listU2, 10));
        Iterator it2 = listU2.iterator();
        while (it2.hasNext()) {
            arrayList2.add((String) ((Map.Entry) it2.next()).getKey());
        }
        Set setEntrySet2 = linkedHashMap2.entrySet();
        E2.l.d("<get-entries>(...)", setEntrySet2);
        List listU3 = p067r2.l.U(p067r2.l.T(setEntrySet2, new C0249i1(new C0244h1(5), 2)), 2);
        ArrayList arrayList3 = new ArrayList(p067r2.n.y(listU3, 10));
        Iterator it3 = listU3.iterator();
        while (it3.hasNext()) {
            arrayList3.add((String) ((Map.Entry) it3.next()).getKey());
        }
        String str = p067r2.l.M(listU, ",", null, null, new C0082c(14), 30) + "|" + p067r2.l.M(arrayList2, ",", null, null, null, 62) + "|" + p067r2.l.M(arrayList3, "|", null, null, null, 62);
        if (E2.l.a(str, this.f4208I)) {
            return;
        }
        this.f4208I = str;
        ArrayList arrayList4 = new ArrayList(p067r2.n.y(listU, 10));
        Iterator it4 = listU.iterator();
        while (it4.hasNext()) {
            arrayList4.add(((Track) it4.next()).getId());
        }
        Q2.B b5 = this.f4207H;
        if (b5 != null) {
            b5.b(null);
        }
        this.f4207H = AbstractC0180y.q(androidx.lifecycle.N.h(this), null, null, new A2(this, arrayList2, arrayList3, arrayList4, str, null), 3);
    }

    public final void w(T2 t4) {
        T2.Q q4;
        Object value;
        E2.l.e("nav", t4);
        do {
            q4 = this.f4227m;
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, t4, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -8398849, 65535)));
    }

    public final void x() {
        int size;
        MediaController mediaController = this.f4235u;
        if (mediaController == null) {
            return;
        }
        j4 j4Var = (j4) this.f4227m.getValue();
        List list = j4Var.f4681H;
        if (list.isEmpty()) {
            return;
        }
        boolean z3 = j4Var.f4683J;
        int i4 = j4Var.f4682I;
        if (!z3 || list.size() <= 1) {
            size = (i4 + 1) % list.size();
        } else {
            K2.d dVar = new K2.d(0, list.size() - 1, 1);
            ArrayList arrayList = new ArrayList();
            Iterator it = dVar.iterator();
            while (true) {
                K2.c cVar = (K2.c) it;
                if (!cVar.f2467f) {
                    break;
                }
                Object next = cVar.next();
                if (((Number) next).intValue() != i4) {
                    arrayList.add(next);
                }
            }
            I2.d dVar2 = I2.e.f1829d;
            int size2 = arrayList.size();
            dVar2.getClass();
            size = ((Number) arrayList.get(I2.e.f1830e.c().nextInt(size2))).intValue();
        }
        if (size == i4) {
            mediaController.seekTo(0L);
            mediaController.setPlayWhenReady(true);
            try {
                mediaController.play();
            } catch (Throwable th) {
                p064q2.a.b(th);
            }
            b0();
            return;
        }
        mediaController.seekTo(size, 0L);
        mediaController.setPlayWhenReady(true);
        try {
            mediaController.play();
        } catch (Throwable th2) {
            p064q2.a.b(th2);
        }
        b0();
    }

    public final void y(boolean z3) {
        T2.Q q4;
        Object value;
        do {
            q4 = this.f4227m;
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, z3, null, -1, 49151)));
        i(((j4) q4.getValue()).f4697b);
    }

    public final void z(String str, String str2) {
        T2.Q q4;
        Object value;
        E2.l.e(TtmlNode.ATTR_ID, str2);
        do {
            q4 = this.f4227m;
            value = q4.getValue();
        } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, new F0(str, str2), false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -8511489, 65535)));
    }
}
