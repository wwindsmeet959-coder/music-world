package com.ar.music.app.data.remote;

import B.j;
import D0.p;
import D2.c;
import E2.g;
import E2.l;
import H1.n;
import N2.o;
import N2.v;
import Q2.AbstractC0180y;
import Q2.F;
import Q2.InterfaceC0178w;
import androidx.media3.common.C;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.ar.music.app.data.LyricCue;
import com.ar.music.app.data.LyricWordCue;
import com.ar.music.app.data.LyricsDoc;
import com.ar.music.app.data.ModelsKt;
import com.ar.music.app.data.MoodsKt;
import com.ar.music.app.data.Track;
import h3.s;
import h3.w;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p016e1.f;
import p064q2.k;
import p064q2.y;
import p067r2.m;
import p067r2.t;
import p079u2.d;
import w2.e;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class ArApi {
    public static final int $stable = 8;
    private final s client;
    private final LrcLibClient lrc;
    private final YtMusicClient music;
    private final StreamResolver resolver;

    /* JADX INFO: renamed from: com.ar.music.app.data.remote.ArApi$downloadToFile$2, reason: invalid class name */
    @e(c = "com.ar.music.app.data.remote.ArApi$downloadToFile$2", f = "ArApi.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements D2.e {
        final /* synthetic */ File $dest;
        final /* synthetic */ c $onProgress;
        final /* synthetic */ Track $track;
        int label;
        final /* synthetic */ ArApi this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Track track, File file, ArApi arApi, c cVar, d dVar) {
            super(2, dVar);
            this.$track = track;
            this.$dest = file;
            this.this$0 = arApi;
            this.$onProgress = cVar;
        }

        @Override // w2.a
        public final d create(Object obj, d dVar) {
            return new AnonymousClass2(this.$track, this.$dest, this.this$0, this.$onProgress, dVar);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // D2.e
        public final Object invoke(InterfaceC0178w interfaceC0178w, d dVar) {
            return ((AnonymousClass2) create(interfaceC0178w, dVar)).invokeSuspend(y.f10150a);
        }

        @Override // w2.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            String str;
            int i4;
            boolean z3;
            long jLongValue;
            FileOutputStream fileOutputStream;
            Throwable th;
            FileOutputStream fileOutputStream2;
            String str2 = "network";
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
            String videoId = this.$track.getVideoId();
            if (videoId == null) {
                videoId = o.O0(this.$track.getId(), "ytm-");
            }
            String string = o.b1(videoId).toString();
            File parentFile = this.$dest.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            File file = new File(this.$dest.getParentFile(), j.i(this.$dest.getName(), ".part"));
            StreamOutcome streamOutcomeResolve$default = StreamResolver.resolve$default(this.this$0.resolver, string, false, null, 6, null);
            if (!(streamOutcomeResolve$default instanceof StreamOutcome.Ok)) {
                if (streamOutcomeResolve$default instanceof StreamOutcome.Err) {
                    throw this.this$0.mapStreamError(((StreamOutcome.Err) streamOutcomeResolve$default).getError());
                }
                throw new B1.c();
            }
            ResolvedStream stream = ((StreamOutcome.Ok) streamOutcomeResolve$default).getStream();
            int i5 = 0;
            int i6 = 0;
            while (true) {
                try {
                    try {
                        p pVar = new p();
                        pVar.q(stream.getUrl());
                        pVar.n("User-Agent", stream.getUserAgent());
                        pVar.n("Accept-Encoding", "identity");
                        pVar.n("Accept", "*/*");
                        DownloadedAudio downloadedAudio = null;
                        pVar.p("GET", null);
                        try {
                            w wVarE = this.this$0.client.a(pVar.h()).e();
                            int i7 = wVarE.f8352g;
                            if ((i7 == 403 || i7 == 410 || i7 == 404) && i6 == 0) {
                                i4 = i6 + 1;
                                this.this$0.resolver.forgetStream(string);
                                StreamOutcome streamOutcomeResolve$default2 = StreamResolver.resolve$default(this.this$0.resolver, string, false, null, 6, null);
                                if (!(streamOutcomeResolve$default2 instanceof StreamOutcome.Ok)) {
                                    if (streamOutcomeResolve$default2 instanceof StreamOutcome.Err) {
                                        throw this.this$0.mapStreamError(((StreamOutcome.Err) streamOutcomeResolve$default2).getError());
                                    }
                                    throw new B1.c();
                                }
                                stream = ((StreamOutcome.Ok) streamOutcomeResolve$default2).getStream();
                                z3 = true;
                                str2 = str2;
                            } else {
                                try {
                                    if (!wVarE.c()) {
                                        throw new ArApiException("The download source answered " + i7 + ". Try again shortly.", new Integer(502), "upstream");
                                    }
                                    n nVar = wVarE.f8355j;
                                    if (nVar == null) {
                                        throw new ArApiException("The download returned an empty file.", null, null, 6, null);
                                    }
                                    Long l4 = new Long(nVar.b());
                                    if (l4.longValue() <= 0) {
                                        l4 = null;
                                    }
                                    if (l4 != null) {
                                        jLongValue = l4.longValue();
                                    } else {
                                        Long contentLength = stream.getContentLength();
                                        jLongValue = contentLength != null ? contentLength.longValue() : -1L;
                                    }
                                    InputStream inputStreamQ = nVar.i().Q();
                                    c cVar = this.$onProgress;
                                    try {
                                        FileOutputStream fileOutputStream3 = new FileOutputStream(file);
                                        try {
                                            byte[] bArr = new byte[C.DEFAULT_BUFFER_SEGMENT_SIZE];
                                            long j4 = 0;
                                            long j5 = 0;
                                            while (true) {
                                                int i8 = inputStreamQ.read(bArr);
                                                str2 = str2;
                                                if (i8 < 0) {
                                                    break;
                                                }
                                                try {
                                                    fileOutputStream3.write(bArr, i5, i8);
                                                    fileOutputStream2 = fileOutputStream3;
                                                    j4 += (long) i8;
                                                    try {
                                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                                        if (jCurrentTimeMillis - j5 > 180) {
                                                            cVar.invoke(new Float(jLongValue > 0 ? E1.b.B(j4 / jLongValue, 0.0f, 1.0f) : -1.0f));
                                                            j5 = jCurrentTimeMillis;
                                                            jLongValue = jLongValue;
                                                        }
                                                        fileOutputStream3 = fileOutputStream2;
                                                        i5 = 0;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        th = th;
                                                        fileOutputStream = fileOutputStream2;
                                                        try {
                                                            throw th;
                                                        } catch (Throwable th3) {
                                                            android.support.v4.media.session.b.C(fileOutputStream, th);
                                                            throw th3;
                                                        }
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    fileOutputStream2 = fileOutputStream3;
                                                }
                                            }
                                            try {
                                                android.support.v4.media.session.b.C(fileOutputStream3, null);
                                                try {
                                                    android.support.v4.media.session.b.C(inputStreamQ, null);
                                                    if (j4 <= 0) {
                                                        throw new ArApiException("The download returned an empty file.", null, null, 6, null);
                                                    }
                                                    if (this.$dest.exists()) {
                                                        this.$dest.delete();
                                                    }
                                                    if (!file.renameTo(this.$dest)) {
                                                        B2.c.f0(file, this.$dest);
                                                        file.delete();
                                                    }
                                                    this.$onProgress.invoke(new Float(1.0f));
                                                    downloadedAudio = new DownloadedAudio(this.$dest, stream.getMimeType(), this.this$0.qualityLabel(stream), this.$dest.length());
                                                    i4 = i6;
                                                    z3 = false;
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    wVarE.close();
                                                    throw th;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                Throwable th7 = th;
                                                try {
                                                    throw th7;
                                                } catch (Throwable th8) {
                                                    android.support.v4.media.session.b.C(inputStreamQ, th7);
                                                    throw th8;
                                                }
                                            }
                                        } catch (Throwable th9) {
                                            fileOutputStream = fileOutputStream3;
                                            th = th9;
                                        }
                                    } catch (Throwable th10) {
                                        th = th10;
                                    }
                                } catch (Throwable th11) {
                                    th = th11;
                                }
                            }
                            try {
                                wVarE.close();
                                if (!z3 && downloadedAudio != null) {
                                    return downloadedAudio;
                                }
                                i6 = i4;
                                str2 = str2;
                                i5 = 0;
                            } catch (IOException unused) {
                                str = str2;
                                file.delete();
                                throw new ArApiException("Could not download this track. Check your connection and try again.", new Integer(503), str);
                            }
                        } catch (IOException unused2) {
                            str2 = str2;
                            if (i6 != 0) {
                                str = str2;
                                try {
                                    throw new ArApiException("Could not download this track. Check your connection and try again.", new Integer(503), str);
                                } catch (IOException unused3) {
                                    file.delete();
                                    throw new ArApiException("Could not download this track. Check your connection and try again.", new Integer(503), str);
                                }
                            }
                            int i9 = i6 + 1;
                            this.this$0.resolver.forgetStream(string);
                            StreamOutcome streamOutcomeResolve$default3 = StreamResolver.resolve$default(this.this$0.resolver, string, false, null, 6, null);
                            if (!(streamOutcomeResolve$default3 instanceof StreamOutcome.Ok)) {
                                if (streamOutcomeResolve$default3 instanceof StreamOutcome.Err) {
                                    throw this.this$0.mapStreamError(((StreamOutcome.Err) streamOutcomeResolve$default3).getError());
                                }
                                throw new B1.c();
                            }
                            stream = ((StreamOutcome.Ok) streamOutcomeResolve$default3).getStream();
                            i6 = i9;
                        }
                    } catch (IOException unused4) {
                        str = str2;
                    }
                } catch (ArApiException e4) {
                    file.delete();
                    throw e4;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ar.music.app.data.remote.ArApi$health$2, reason: invalid class name and case insensitive filesystem */
    @e(c = "com.ar.music.app.data.remote.ArApi$health$2", f = "ArApi.kt", l = {}, m = "invokeSuspend")
    public static final class C05292 extends i implements D2.e {
        int label;

        public C05292(d dVar) {
            super(2, dVar);
        }

        @Override // w2.a
        public final d create(Object obj, d dVar) {
            return ArApi.this.new C05292(dVar);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // D2.e
        public final Object invoke(InterfaceC0178w interfaceC0178w, d dVar) {
            return ((C05292) create(interfaceC0178w, dVar)).invokeSuspend(y.f10150a);
        }

        @Override // w2.a
        public final Object invokeSuspend(Object obj) {
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
            return Boolean.valueOf(ArApi.this.music.ping());
        }
    }

    /* JADX INFO: renamed from: com.ar.music.app.data.remote.ArApi$latest$2, reason: invalid class name and case insensitive filesystem */
    @e(c = "com.ar.music.app.data.remote.ArApi$latest$2", f = "ArApi.kt", l = {}, m = "invokeSuspend")
    public static final class C05302 extends i implements D2.e {
        final /* synthetic */ int $limit;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05302(int i4, d dVar) {
            super(2, dVar);
            this.$limit = i4;
        }

        @Override // w2.a
        public final d create(Object obj, d dVar) {
            return ArApi.this.new C05302(this.$limit, dVar);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // D2.e
        public final Object invoke(InterfaceC0178w interfaceC0178w, d dVar) {
            return ((C05302) create(interfaceC0178w, dVar)).invokeSuspend(y.f10150a);
        }

        @Override // w2.a
        public final Object invokeSuspend(Object obj) throws ArApiException {
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
            try {
                List<RawTrack> tracks = ArApi.this.music.getLatestSongs(this.$limit).getTracks();
                ArApi arApi = ArApi.this;
                ArrayList arrayList = new ArrayList(p067r2.n.y(tracks, 10));
                Iterator<T> it = tracks.iterator();
                while (it.hasNext()) {
                    arrayList.add(arApi.toTrack((RawTrack) it.next(), null));
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (hashSet.add(((Track) obj2).getVideoId())) {
                        arrayList2.add(obj2);
                    }
                }
                return arrayList2;
            } catch (MusicException e4) {
                throw ArApi.this.mapMusicError(e4, "Could not load fresh music right now. Try again shortly.");
            }
        }
    }

    /* JADX INFO: renamed from: com.ar.music.app.data.remote.ArApi$lyrics$2, reason: invalid class name and case insensitive filesystem */
    @e(c = "com.ar.music.app.data.remote.ArApi$lyrics$2", f = "ArApi.kt", l = {146}, m = "invokeSuspend")
    public static final class C05312 extends i implements D2.e {
        final /* synthetic */ Track $track;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05312(Track track, d dVar) {
            super(2, dVar);
            this.$track = track;
        }

        @Override // w2.a
        public final d create(Object obj, d dVar) {
            return ArApi.this.new C05312(this.$track, dVar);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // D2.e
        public final Object invoke(InterfaceC0178w interfaceC0178w, d dVar) {
            return ((C05312) create(interfaceC0178w, dVar)).invokeSuspend(y.f10150a);
        }

        @Override // w2.a
        public final Object invokeSuspend(Object obj) {
            String str;
            p083v2.a aVar = p083v2.a.f12117d;
            int i4 = this.label;
            try {
                if (i4 == 0) {
                    p064q2.a.e(obj);
                    LrcLibClient lrcLibClient = ArApi.this.lrc;
                    String title = this.$track.getTitle();
                    String artistLineDisplay = this.$track.getArtistLineDisplay();
                    String albumTitle = this.$track.getAlbumTitle();
                    if (o.G0(albumTitle) || l.a(albumTitle, "Single")) {
                        albumTitle = null;
                    }
                    if (albumTitle == null) {
                        albumTitle = "";
                    }
                    int durationSec = this.$track.getDurationSec();
                    this.label = 1;
                    obj = lrcLibClient.lookupLyrics(title, artistLineDisplay, albumTitle, durationSec, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p064q2.a.e(obj);
                }
                return ArApi.this.parseLyrics(this.$track, (JSONObject) obj);
            } catch (LyricsProblem e4) {
                String kind = e4.getKind();
                if (l.a(kind, "rate_limited")) {
                    str = "LRCLIB asked us to slow down. Try again shortly.";
                } else {
                    str = l.a(kind, "offline") ? "Could not reach LRCLIB. Check your connection and try again." : "The lyrics service did not answer properly. Try again shortly.";
                }
                return new LyricsDoc(this.$track.getId(), "error", "none", null, null, null, null, null, false, false, str, AnalyticsListener.EVENT_VIDEO_DECODER_INITIALIZED, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.ar.music.app.data.remote.ArApi$radio$2, reason: invalid class name and case insensitive filesystem */
    @e(c = "com.ar.music.app.data.remote.ArApi$radio$2", f = "ArApi.kt", l = {}, m = "invokeSuspend")
    public static final class C05322 extends i implements D2.e {
        final /* synthetic */ List<String> $exclude;
        final /* synthetic */ int $limit;
        final /* synthetic */ String $mood;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05322(String str, int i4, List<String> list, d dVar) {
            super(2, dVar);
            this.$mood = str;
            this.$limit = i4;
            this.$exclude = list;
        }

        @Override // w2.a
        public final d create(Object obj, d dVar) {
            return ArApi.this.new C05322(this.$mood, this.$limit, this.$exclude, dVar);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // D2.e
        public final Object invoke(InterfaceC0178w interfaceC0178w, d dVar) {
            return ((C05322) create(interfaceC0178w, dVar)).invokeSuspend(y.f10150a);
        }

        @Override // w2.a
        public final Object invokeSuspend(Object obj) throws ArApiException {
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
            try {
                List<RawTrack> tracks = ArApi.this.music.getRadioTracks(MoodsKt.isMoodId(this.$mood) ? this.$mood : "normal", this.$limit, p067r2.l.b0(this.$exclude)).getTracks();
                ArApi arApi = ArApi.this;
                String str = this.$mood;
                ArrayList arrayList = new ArrayList(p067r2.n.y(tracks, 10));
                Iterator<T> it = tracks.iterator();
                while (it.hasNext()) {
                    arrayList.add(arApi.toTrack((RawTrack) it.next(), str));
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (hashSet.add(((Track) obj2).getVideoId())) {
                        arrayList2.add(obj2);
                    }
                }
                return arrayList2;
            } catch (MusicException e4) {
                throw ArApi.this.mapMusicError(e4, "Could not load fresh music right now. Try again shortly.");
            }
        }
    }

    /* JADX INFO: renamed from: com.ar.music.app.data.remote.ArApi$recommendations$2, reason: invalid class name and case insensitive filesystem */
    @e(c = "com.ar.music.app.data.remote.ArApi$recommendations$2", f = "ArApi.kt", l = {}, m = "invokeSuspend")
    public static final class C05332 extends i implements D2.e {
        final /* synthetic */ List<String> $artists;
        final /* synthetic */ List<String> $exclude;
        final /* synthetic */ int $limit;
        final /* synthetic */ List<String> $moods;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05332(List<String> list, List<String> list2, List<String> list3, int i4, d dVar) {
            super(2, dVar);
            this.$moods = list;
            this.$artists = list2;
            this.$exclude = list3;
            this.$limit = i4;
        }

        @Override // w2.a
        public final d create(Object obj, d dVar) {
            return ArApi.this.new C05332(this.$moods, this.$artists, this.$exclude, this.$limit, dVar);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // D2.e
        public final Object invoke(InterfaceC0178w interfaceC0178w, d dVar) {
            return ((C05332) create(interfaceC0178w, dVar)).invokeSuspend(y.f10150a);
        }

        @Override // w2.a
        public final Object invokeSuspend(Object obj) throws ArApiException {
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
            try {
                List<RawTrack> recommendations = ArApi.this.music.getRecommendations(this.$moods, this.$artists, this.$exclude, this.$limit);
                ArApi arApi = ArApi.this;
                ArrayList arrayList = new ArrayList(p067r2.n.y(recommendations, 10));
                Iterator<T> it = recommendations.iterator();
                while (it.hasNext()) {
                    arrayList.add(arApi.toTrack((RawTrack) it.next(), null));
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (hashSet.add(((Track) obj2).getVideoId())) {
                        arrayList2.add(obj2);
                    }
                }
                return arrayList2;
            } catch (MusicException e4) {
                throw ArApi.this.mapMusicError(e4, "Could not load recommendations right now.");
            }
        }
    }

    /* JADX INFO: renamed from: com.ar.music.app.data.remote.ArApi$search$2, reason: invalid class name and case insensitive filesystem */
    @e(c = "com.ar.music.app.data.remote.ArApi$search$2", f = "ArApi.kt", l = {}, m = "invokeSuspend")
    public static final class C05342 extends i implements D2.e {
        final /* synthetic */ int $limit;
        final /* synthetic */ String $q;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05342(String str, int i4, d dVar) {
            super(2, dVar);
            this.$q = str;
            this.$limit = i4;
        }

        @Override // w2.a
        public final d create(Object obj, d dVar) {
            return ArApi.this.new C05342(this.$q, this.$limit, dVar);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // D2.e
        public final Object invoke(InterfaceC0178w interfaceC0178w, d dVar) {
            return ((C05342) create(interfaceC0178w, dVar)).invokeSuspend(y.f10150a);
        }

        @Override // w2.a
        public final Object invokeSuspend(Object obj) throws JSONException, ArApiException {
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
            try {
                List<RawTrack> listSearchSongs = ArApi.this.music.searchSongs(this.$q, E1.b.C(this.$limit, 1, 40));
                ArApi arApi = ArApi.this;
                String str = this.$q;
                ArrayList arrayList = new ArrayList(p067r2.n.y(listSearchSongs, 10));
                Iterator<T> it = listSearchSongs.iterator();
                while (it.hasNext()) {
                    arrayList.add(arApi.toTrack((RawTrack) it.next(), MoodsKt.moodFromQuery(str)));
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (hashSet.add(((Track) obj2).getVideoId())) {
                        arrayList2.add(obj2);
                    }
                }
                return arrayList2;
            } catch (MusicException e4) {
                throw ArApi.this.mapMusicError(e4, "Search is unavailable right now. Try again shortly.");
            }
        }
    }

    /* JADX INFO: renamed from: com.ar.music.app.data.remote.ArApi$suggest$2, reason: invalid class name and case insensitive filesystem */
    @e(c = "com.ar.music.app.data.remote.ArApi$suggest$2", f = "ArApi.kt", l = {}, m = "invokeSuspend")
    public static final class C05352 extends i implements D2.e {
        final /* synthetic */ String $q;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05352(String str, d dVar) {
            super(2, dVar);
            this.$q = str;
        }

        @Override // w2.a
        public final d create(Object obj, d dVar) {
            C05352 c05352 = ArApi.this.new C05352(this.$q, dVar);
            c05352.L$0 = obj;
            return c05352;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // D2.e
        public final Object invoke(InterfaceC0178w interfaceC0178w, d dVar) {
            return ((C05352) create(interfaceC0178w, dVar)).invokeSuspend(y.f10150a);
        }

        @Override // w2.a
        public final Object invokeSuspend(Object obj) {
            Object objB;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
            try {
                objB = ArApi.this.music.searchSuggestions(this.$q);
            } catch (Throwable th) {
                objB = p064q2.a.b(th);
            }
            return objB instanceof k ? t.f10570d : objB;
        }
    }

    /* JADX INFO: renamed from: com.ar.music.app.data.remote.ArApi$trending$2, reason: invalid class name and case insensitive filesystem */
    @e(c = "com.ar.music.app.data.remote.ArApi$trending$2", f = "ArApi.kt", l = {}, m = "invokeSuspend")
    public static final class C05362 extends i implements D2.e {
        final /* synthetic */ int $limit;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05362(int i4, d dVar) {
            super(2, dVar);
            this.$limit = i4;
        }

        @Override // w2.a
        public final d create(Object obj, d dVar) {
            return ArApi.this.new C05362(this.$limit, dVar);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // D2.e
        public final Object invoke(InterfaceC0178w interfaceC0178w, d dVar) {
            return ((C05362) create(interfaceC0178w, dVar)).invokeSuspend(y.f10150a);
        }

        @Override // w2.a
        public final Object invokeSuspend(Object obj) throws ArApiException {
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
            try {
                TrendingResult trendingSongs = ArApi.this.music.getTrendingSongs(this.$limit);
                List<RawTrack> tracks = trendingSongs.getTracks();
                ArApi arApi = ArApi.this;
                ArrayList arrayList = new ArrayList(p067r2.n.y(tracks, 10));
                Iterator<T> it = tracks.iterator();
                while (it.hasNext()) {
                    arrayList.add(arApi.toTrack((RawTrack) it.next(), null));
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (hashSet.add(((Track) obj2).getVideoId())) {
                        arrayList2.add(obj2);
                    }
                }
                String chartTitle = trendingSongs.getChartTitle();
                if (o.G0(chartTitle)) {
                    chartTitle = "Popular right now";
                }
                return new p064q2.i(arrayList2, chartTitle);
            } catch (MusicException e4) {
                throw ArApi.this.mapMusicError(e4, "Could not load fresh music right now. Try again shortly.");
            }
        }
    }

    public ArApi(s sVar, YtMusicClient ytMusicClient, StreamResolver streamResolver, LrcLibClient lrcLibClient) {
        l.e("client", sVar);
        l.e("music", ytMusicClient);
        l.e("resolver", streamResolver);
        l.e("lrc", lrcLibClient);
        this.client = sVar;
        this.music = ytMusicClient;
        this.resolver = streamResolver;
        this.lrc = lrcLibClient;
    }

    private final List<LyricWordCue> estimateWords(int i4, int i5, String str) {
        List listL;
        Pattern patternCompile = Pattern.compile("\\s+");
        l.d("compile(...)", patternCompile);
        l.e("input", str);
        int i6 = 0;
        o.Q0(0);
        Matcher matcher = patternCompile.matcher(str);
        if (matcher.find()) {
            ArrayList arrayList = new ArrayList(10);
            int iEnd = 0;
            do {
                arrayList.add(str.subSequence(iEnd, matcher.start()).toString());
                iEnd = matcher.end();
            } while (matcher.find());
            arrayList.add(str.subSequence(iEnd, str.length()).toString());
            listL = arrayList;
        } else {
            listL = f.l(str.toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listL) {
            if (!o.G0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return t.f10570d;
        }
        Iterator it = arrayList2.iterator();
        int length = 0;
        while (it.hasNext()) {
            length += ((String) it.next()).length();
        }
        int i7 = 1;
        if (length < 1) {
            length = 1;
        }
        int iMax = Math.max(1, i5 - i4);
        double d4 = i4;
        ArrayList arrayList3 = new ArrayList(p067r2.n.y(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        double d5 = d4;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i8 = i6 + 1;
            if (i6 < 0) {
                m.x();
                throw null;
            }
            String str2 = (String) next;
            ArrayList arrayList4 = arrayList2;
            double dMax = ((double) Math.max(i7, str2.length())) / ((double) length);
            double d6 = iMax;
            double d7 = dMax * d6;
            int i9 = length;
            Iterator it3 = it2;
            int iRound = (int) Math.round(d5);
            double d8 = i6 == m.t(arrayList4) ? d6 + d4 : d5 + d7;
            d5 += d7;
            arrayList3.add(new LyricWordCue(iRound, Math.max(iRound + 60, (int) Math.round(d8)), str2));
            it2 = it3;
            arrayList2 = arrayList4;
            i6 = i8;
            length = i9;
            i7 = 1;
        }
        return arrayList3;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0188  */
    /* JADX WARN: Code duplicated, block: B:77:0x018b A[SYNTHETIC] */
    private final List<LyricCue> finalizeCues(JSONArray jSONArray, int i4) {
        String str;
        int iIntValue;
        int i5;
        ArrayList arrayList;
        int i6;
        String str2;
        List<LyricWordCue> listEstimateWords;
        ArrayList arrayList2;
        int i7;
        int iOptInt;
        LyricWordCue lyricWordCue;
        JSONArray jSONArray2 = jSONArray;
        int iMax = Math.max(1, i4) * 1000;
        int i8 = 0;
        K2.d dVarH0 = E1.b.h0(0, jSONArray.length());
        ArrayList arrayList3 = new ArrayList(p067r2.n.y(dVarH0, 10));
        Iterator it = dVarH0.iterator();
        while (true) {
            str = "startMs";
            if (!it.hasNext()) {
                break;
            }
            JSONObject jSONObjectOptJSONObject = jSONArray2.optJSONObject(((K2.c) it).a());
            arrayList3.add(Integer.valueOf(Math.max(0, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("startMs", 0) : 0)));
        }
        ArrayList arrayList4 = new ArrayList(jSONArray.length());
        int length = jSONArray.length();
        int i9 = 0;
        while (i9 < length) {
            JSONObject jSONObjectOptJSONObject2 = jSONArray2.optJSONObject(i9);
            if (jSONObjectOptJSONObject2 == null) {
                i5 = iMax;
                arrayList = arrayList3;
                i6 = length;
                str2 = str;
            } else {
                int iIntValue2 = ((Number) ((i9 < 0 || i9 >= arrayList3.size()) ? Integer.valueOf(i8) : arrayList3.get(i9))).intValue();
                int i10 = i9 + 1;
                Integer numValueOf = i10 < jSONArray.length() ? Integer.valueOf(Math.max(iIntValue2 + 200, ((Number) arrayList3.get(i10)).intValue())) : null;
                if (jSONObjectOptJSONObject2.has("endMs") && !jSONObjectOptJSONObject2.isNull("endMs")) {
                    iIntValue = jSONObjectOptJSONObject2.optInt("endMs", i8);
                } else if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = iMax > iIntValue2 + 800 ? iMax : iIntValue2 + 4200;
                }
                if (iIntValue <= iIntValue2) {
                    iIntValue = iIntValue2 + 2400;
                }
                String strOptString = jSONObjectOptJSONObject2.optString("text");
                l.d("optString(...)", strOptString);
                Pattern patternCompile = Pattern.compile("\\s+");
                l.d("compile(...)", patternCompile);
                String strReplaceAll = patternCompile.matcher(strOptString).replaceAll(" ");
                l.d("replaceAll(...)", strReplaceAll);
                String string = o.b1(strReplaceAll).toString();
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("words");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                    i5 = iMax;
                    arrayList = arrayList3;
                    i6 = length;
                    str2 = str;
                    listEstimateWords = estimateWords(iIntValue2, iIntValue, string);
                } else {
                    K2.d dVarH1 = E1.b.h0(0, jSONArrayOptJSONArray.length());
                    listEstimateWords = new ArrayList<>();
                    Iterator it2 = dVarH1.iterator();
                    while (it2.hasNext()) {
                        int iA = ((K2.c) it2).a();
                        int i11 = iMax;
                        JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(iA);
                        if (jSONObjectOptJSONObject3 == null) {
                            arrayList2 = arrayList3;
                            i7 = length;
                        } else {
                            arrayList2 = arrayList3;
                            i7 = length;
                            int iMax2 = Math.max(0, jSONObjectOptJSONObject3.optInt(str, 0));
                            JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray.optJSONObject(iA + 1);
                            if (!jSONObjectOptJSONObject3.has("endMs") || jSONObjectOptJSONObject3.isNull("endMs")) {
                                iOptInt = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optInt(str, 0) : Math.min(iIntValue, iMax2 + 420);
                            } else {
                                iOptInt = jSONObjectOptJSONObject3.optInt("endMs", 0);
                            }
                            String strOptString2 = jSONObjectOptJSONObject3.optString("text");
                            l.d("optString(...)", strOptString2);
                            String string2 = o.b1(strOptString2).toString();
                            if (string2.length() != 0) {
                                lyricWordCue = new LyricWordCue(iMax2, Math.max(iMax2 + 40, iOptInt), string2);
                            }
                            if (lyricWordCue != null) {
                                listEstimateWords.add(lyricWordCue);
                            }
                            length = i7;
                            iMax = i11;
                            arrayList3 = arrayList2;
                            str = str;
                        }
                        lyricWordCue = null;
                        if (lyricWordCue != null) {
                            listEstimateWords.add(lyricWordCue);
                        }
                        length = i7;
                        iMax = i11;
                        arrayList3 = arrayList2;
                        str = str;
                    }
                    i5 = iMax;
                    arrayList = arrayList3;
                    i6 = length;
                    str2 = str;
                }
                arrayList4.add(new LyricCue(iIntValue2, iIntValue, string, listEstimateWords));
            }
            i9++;
            jSONArray2 = jSONArray;
            length = i6;
            iMax = i5;
            arrayList3 = arrayList;
            str = str2;
            i8 = 0;
        }
        return arrayList4;
    }

    public static /* synthetic */ Object latest$default(ArApi arApi, int i4, d dVar, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i4 = 12;
        }
        return arApi.latest(i4, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ArApiException mapMusicError(MusicException musicException, String str) {
        String kind = musicException.getKind();
        switch (kind.hashCode()) {
            case -1625724613:
                if (kind.equals("rate_limited")) {
                    return new ArApiException("The music service is rate-limiting requests right now. Try again shortly.", 429, "rate_limited");
                }
                break;
            case -1548612125:
                if (kind.equals("offline")) {
                    return new ArApiException("Could not reach the music service. Check your connection and try again.", 503, "offline");
                }
                break;
            case 1615526678:
                if (kind.equals("not_found")) {
                    return new ArApiException("That page could not be found.", 404, "not_found");
                }
                break;
            case 1843485230:
                if (kind.equals("network")) {
                    return new ArApiException("Could not reach the music service. Check your connection and try again.", 503, "network");
                }
                break;
        }
        return new ArApiException(str, 502, "unavailable");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ArApiException mapStreamError(StreamFailure streamFailure) {
        String type = streamFailure.getType();
        switch (type.hashCode()) {
            case -1625724613:
                if (type.equals("rate_limited")) {
                    return new ArApiException("The music service is rate-limiting requests right now. Try again shortly.", 429, "rate_limited");
                }
                break;
            case -1548612125:
                if (type.equals("offline")) {
                    return new ArApiException("Cannot reach the music service. Check your connection and try again.", 503, "offline");
                }
                break;
            case -905826493:
                if (type.equals("server")) {
                    return new ArApiException("This track is temporarily unavailable.", 502, "unavailable");
                }
                break;
            case 70019706:
                if (type.equals("not_playable")) {
                    return new ArApiException("This song cannot be streamed right now.", 422, "not_playable");
                }
                break;
            case 1615526678:
                if (type.equals("not_found")) {
                    return new ArApiException("That song could not be found.", 404, "not_found");
                }
                break;
        }
        return new ArApiException("Could not reach the music service to resolve this song.", 503, "network");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LyricsDoc parseLyrics(Track track, JSONObject jSONObject) {
        boolean z3;
        String strOptString;
        String strOptString2;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("attribution");
        String str = (jSONObjectOptJSONObject == null || (strOptString2 = jSONObjectOptJSONObject.optString("name")) == null || o.G0(strOptString2)) ? null : strOptString2;
        String str2 = (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("url")) == null || o.G0(strOptString)) ? null : strOptString;
        if (!jSONObject.optBoolean("found", false)) {
            return new LyricsDoc(track.getId(), "not_found", "none", null, null, null, null, null, false, false, l.a(jSONObject.optString("reason"), TtmlNode.TAG_METADATA) ? "This track needs a title and artist before lyrics can be found." : null, AnalyticsListener.EVENT_VIDEO_DECODER_INITIALIZED, null);
        }
        if (jSONObject.optBoolean("instrumental", false)) {
            return new LyricsDoc(track.getId(), "instrumental", "lrclib", "LRCLIB", str, str2, null, null, false, true, null, 1472, null);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("lines");
        List arrayList = t.f10570d;
        List listFinalizeCues = (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) ? arrayList : finalizeCues(jSONArrayOptJSONArray, track.getDurationSec());
        if (!jSONObject.optBoolean("synced", false) || listFinalizeCues.isEmpty()) {
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("plain");
            if (jSONArrayOptJSONArray2 != null) {
                K2.d dVarH0 = E1.b.h0(0, jSONArrayOptJSONArray2.length());
                arrayList = new ArrayList();
                Iterator it = dVarH0.iterator();
                while (it.hasNext()) {
                    String strOptString3 = jSONArrayOptJSONArray2.optString(((K2.c) it).a());
                    l.b(strOptString3);
                    if (o.G0(strOptString3)) {
                        strOptString3 = null;
                    }
                    if (strOptString3 != null) {
                        arrayList.add(strOptString3);
                    }
                }
            }
            List list = arrayList;
            if (list.isEmpty()) {
                return new LyricsDoc(track.getId(), "not_found", "none", null, null, null, null, null, false, false, null, 2040, null);
            }
            return new LyricsDoc(track.getId(), "plain", "lrclib", "LRCLIB", str == null ? "LRCLIB" : str, str2 == null ? "https://lrclib.net" : str2, null, list, false, false, null, 1856, null);
        }
        if (jSONObject.optBoolean("hasWordSync", false) && (listFinalizeCues == null || !listFinalizeCues.isEmpty())) {
            Iterator it2 = listFinalizeCues.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z3 = false;
                    break;
                }
                LyricCue lyricCue = (LyricCue) it2.next();
                List<LyricWordCue> words = lyricCue.getWords();
                if (words == null || !words.isEmpty()) {
                    Iterator<T> it3 = words.iterator();
                    while (it3.hasNext()) {
                        if (((LyricWordCue) it3.next()).getStartMs() >= 0) {
                            if (lyricCue.getWords().size() <= 1) {
                                break;
                            }
                            z3 = true;
                            break;
                        }
                    }
                }
            }
        } else {
            z3 = false;
            break;
        }
        return new LyricsDoc(track.getId(), "synced", "lrclib", "LRCLIB", str == null ? "LRCLIB" : str, str2 == null ? "https://lrclib.net" : str2, listFinalizeCues, null, z3, false, null, 1664, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String qualityLabel(ResolvedStream resolvedStream) {
        String upperCase;
        String codec = resolvedStream.getCodec();
        if (codec == null) {
            codec = "";
        }
        Locale locale = Locale.ROOT;
        String lowerCase = codec.toLowerCase(locale);
        l.d("toLowerCase(...)", lowerCase);
        if (v.s0(lowerCase, false, "opus")) {
            upperCase = "Opus";
        } else if (v.s0(lowerCase, false, "aac")) {
            upperCase = "AAC";
        } else if (lowerCase.length() > 0) {
            upperCase = lowerCase.toUpperCase(locale);
            l.d("toUpperCase(...)", upperCase);
        } else {
            upperCase = "Audio";
        }
        Integer bitrateKbps = resolvedStream.getBitrateKbps();
        if (bitrateKbps == null) {
            return j.k("High quality (", upperCase, ")");
        }
        return "High quality (" + upperCase + " " + bitrateKbps + " kbps)";
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.ar.music.app.data.remote.ArApi */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object radio$default(ArApi arApi, String str, int i4, List list, d dVar, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i4 = 16;
        }
        if ((i5 & 4) != 0) {
            list = t.f10570d;
        }
        return arApi.radio(str, i4, list, dVar);
    }

    public static /* synthetic */ Object recommendations$default(ArApi arApi, List list, List list2, List list3, int i4, d dVar, int i5, Object obj) {
        if ((i5 & 8) != 0) {
            i4 = 14;
        }
        return arApi.recommendations(list, list2, list3, i4, dVar);
    }

    public static /* synthetic */ Object search$default(ArApi arApi, String str, int i4, d dVar, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i4 = 24;
        }
        return arApi.search(str, i4, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bf  */
    public final Track toTrack(RawTrack rawTrack, String str) {
        String string = o.b1(rawTrack.getVideoId()).toString();
        String string2 = o.b1(rawTrack.getTitle()).toString();
        List<String> artists = rawTrack.getArtists();
        ArrayList arrayList = new ArrayList(p067r2.n.y(artists, 10));
        Iterator<T> it = artists.iterator();
        while (it.hasNext()) {
            arrayList.add(o.b1((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        List listL = arrayList2;
        if (zIsEmpty) {
            listL = f.l("Unknown artist");
        }
        String string3 = o.b1(rawTrack.getArtistLine()).toString();
        if (o.G0(string3)) {
            string3 = p067r2.l.M(listL, ", ", null, null, null, 62);
        }
        String str2 = string3;
        String string4 = o.b1(rawTrack.getAlbumTitle()).toString();
        if (o.G0(string4)) {
            string4 = "Single";
        }
        String str3 = string4;
        String mood = rawTrack.getMood();
        if (mood != null) {
            if (!MoodsKt.isMoodId(mood)) {
                mood = null;
            }
            if (mood == null) {
                if (str == null) {
                    mood = null;
                } else {
                    mood = null;
                }
            }
        } else if (str == null && MoodsKt.isMoodId(str)) {
            mood = str;
        } else {
            mood = null;
        }
        if (mood == null) {
            mood = MoodsKt.detectMoodId(string2 + " " + str3 + " " + str2 + " " + p067r2.l.M(listL, " ", null, null, null, 62));
        }
        String str4 = mood;
        String strHash36 = ModelsKt.hash36(string);
        p3.d.q(36);
        int i4 = (int) (Long.parseLong(strHash36, 36) % ((long) ModelsKt.getPALETTES().size()));
        String strHash37 = ModelsKt.hash36(string + ":art");
        p3.d.q(36);
        int i5 = (int) (Long.parseLong(strHash37, 36) % ((long) ModelsKt.getART_STYLES().size()));
        String strY = j.y("ytm-", string);
        int iMax = Math.max(0, rawTrack.getDurationSec());
        String artworkUrl = rawTrack.getArtworkUrl();
        String str5 = (artworkUrl == null || o.G0(artworkUrl)) ? null : artworkUrl;
        String plays = rawTrack.getPlays();
        return new Track(strY, string, string2, listL, str2, str3, iMax, str5, (plays == null || o.G0(plays)) ? null : plays, rawTrack.getExplicit(), str4, "aether", ModelsKt.getPALETTES().get(i4).getKey(), ModelsKt.getART_STYLES().get(i5), false, 16384, (g) null);
    }

    public static /* synthetic */ Object trending$default(ArApi arApi, int i4, d dVar, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i4 = 12;
        }
        return arApi.trending(i4, dVar);
    }

    public final String audioUrl(Track track) {
        l.e("track", track);
        String videoId = track.getVideoId();
        if (videoId == null) {
            videoId = o.O0(track.getId(), "ytm-");
        }
        return j.y("armusic://stream/", o.b1(videoId).toString());
    }

    public final Object downloadToFile(Track track, File file, c cVar, d dVar) {
        X2.e eVar = F.f2914a;
        return AbstractC0180y.y(X2.d.f5281f, new AnonymousClass2(track, file, this, cVar, null), dVar);
    }

    public final Object health(d dVar) {
        X2.e eVar = F.f2914a;
        return AbstractC0180y.y(X2.d.f5281f, new C05292(null), dVar);
    }

    public final Object latest(int i4, d dVar) {
        X2.e eVar = F.f2914a;
        return AbstractC0180y.y(X2.d.f5281f, new C05302(i4, null), dVar);
    }

    public final Object lyrics(Track track, d dVar) {
        X2.e eVar = F.f2914a;
        return AbstractC0180y.y(X2.d.f5281f, new C05312(track, null), dVar);
    }

    public final Object radio(String str, int i4, List<String> list, d dVar) {
        ArrayList arrayList = new ArrayList(p067r2.n.y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(o.b1(o.O0((String) it.next(), "ytm-")).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        List listE = p067r2.l.E(p067r2.l.V(90, arrayList2));
        X2.e eVar = F.f2914a;
        return AbstractC0180y.y(X2.d.f5281f, new C05322(str, i4, listE, null), dVar);
    }

    public final Object recommendations(List<String> list, List<String> list2, List<String> list3, int i4, d dVar) {
        ArrayList arrayList = new ArrayList(p067r2.n.y(list3, 10));
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(o.b1(o.O0((String) it.next(), "ytm-")).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        List listE = p067r2.l.E(p067r2.l.V(60, arrayList2));
        X2.e eVar = F.f2914a;
        return AbstractC0180y.y(X2.d.f5281f, new C05332(list, list2, listE, i4, null), dVar);
    }

    public final Object search(String str, int i4, d dVar) {
        String string = o.b1(str).toString();
        if (string.length() == 0) {
            return t.f10570d;
        }
        X2.e eVar = F.f2914a;
        return AbstractC0180y.y(X2.d.f5281f, new C05342(string, i4, null), dVar);
    }

    public final Object suggest(String str, d dVar) {
        String string = o.b1(str).toString();
        if (string.length() < 2) {
            return t.f10570d;
        }
        X2.e eVar = F.f2914a;
        return AbstractC0180y.y(X2.d.f5281f, new C05352(string, null), dVar);
    }

    public final Object trending(int i4, d dVar) {
        X2.e eVar = F.f2914a;
        return AbstractC0180y.y(X2.d.f5281f, new C05362(i4, null), dVar);
    }
}
