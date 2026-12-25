package V1;

import Q2.InterfaceC0178w;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.media3.session.MediaController;
import com.ar.music.app.data.ImportedLibrary;
import com.ar.music.app.data.ImportedPayload;
import com.ar.music.app.data.ImportedPlaylist;
import com.ar.music.app.data.ImportedQueue;
import com.ar.music.app.data.LibrarySnapshot;
import com.ar.music.app.data.ModelsKt;
import com.ar.music.app.data.PlaybackSnapshot;
import com.ar.music.app.data.Settings;
import com.ar.music.app.data.Track;
import com.ar.music.app.data.UserPlaylist;
import com.ar.music.app.data.db.DbKt;
import com.ar.music.app.data.db.PlaylistDao;
import com.ar.music.app.data.db.PlaylistEntity;
import com.ar.music.app.data.prefs.UserPrefsStore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: V1.x2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0324x2 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public S2 f5029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f5030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PlaybackSnapshot f5031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5032g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5033h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ImportedPayload f5034i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ S2 f5035j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0324x2(ImportedPayload importedPayload, S2 s3, p079u2.d dVar) {
        super(2, dVar);
        this.f5034i = importedPayload;
        this.f5035j = s3;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new C0324x2(this.f5034i, this.f5035j, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0324x2) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x031a  */
    /* JADX WARN: Code duplicated, block: B:109:0x033f A[LOOP:8: B:109:0x033f->B:191:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:114:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:120:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:125:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:127:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:130:0x0435  */
    /* JADX WARN: Code duplicated, block: B:132:0x0438  */
    /* JADX WARN: Code duplicated, block: B:133:0x043b  */
    /* JADX WARN: Code duplicated, block: B:136:0x045f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:137:0x0460  */
    /* JADX WARN: Code duplicated, block: B:139:0x0469  */
    /* JADX WARN: Code duplicated, block: B:142:0x0471  */
    /* JADX WARN: Code duplicated, block: B:145:0x047b  */
    /* JADX WARN: Code duplicated, block: B:150:0x0496 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:154:0x04af A[LOOP:0: B:152:0x04a7->B:154:0x04af, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:157:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:158:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:164:0x04cb A[EDGE_INSN: B:164:0x04cb->B:155:0x04cb BREAK  A[LOOP:0: B:152:0x04a7->B:154:0x04af], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x046f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x0491 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:? A[LOOP:2: B:143:0x0475->B:169:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x03de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:? A[LOOP:3: B:112:0x03bf->B:173:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x0304 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:55:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:58:0x01ee A[LOOP:4: B:56:0x01e8->B:58:0x01ee, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x0222  */
    /* JADX WARN: Code duplicated, block: B:64:0x022a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0266  */
    /* JADX WARN: Code duplicated, block: B:69:0x0270  */
    /* JADX WARN: Code duplicated, block: B:73:0x0281  */
    /* JADX WARN: Code duplicated, block: B:80:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:83:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:87:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:91:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:93:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:95:0x02eb  */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x022a, please report this as an issue */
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
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        ImportedLibrary library;
        T2.Q q4;
        Object value;
        S2 s3;
        List<ImportedPlaylist> userPlaylists;
        ArrayList arrayList;
        Iterator it;
        T2.Q q5;
        int size;
        ArrayList arrayList2;
        int i4;
        S2 s4;
        ArrayList arrayList3;
        Object value2;
        j4 j4Var;
        Iterator it2;
        S2 s5;
        UserPlaylist userPlaylist;
        int i5;
        String description;
        List<String> trackIds;
        ArrayList arrayList4;
        String artStyle;
        Long l4;
        long jCurrentTimeMillis;
        String str;
        ImportedQueue queue;
        List<String> trackIds2;
        int iC;
        String repeat;
        String str2;
        PlaybackSnapshot playbackSnapshot;
        UserPrefsStore userPrefsStore;
        int i6;
        S2 s6;
        List<String> list;
        PlaybackSnapshot playbackSnapshot2;
        PlaylistDao playlistDao;
        PlaylistEntity entity;
        Iterator<T> it3;
        boolean z3;
        MediaController mediaController;
        ArrayList arrayList5;
        Iterator<T> it4;
        boolean zHasNext;
        T2.Q q6;
        Object value3;
        j4 j4Var2;
        String str3;
        boolean shuffle;
        String repeat2;
        Track track;
        int durationSec;
        p083v2.a aVar = p083v2.a.f12117d;
        int i7 = this.f5033h;
        ImportedPayload importedPayload = this.f5034i;
        S2 s7 = this.f5035j;
        if (i7 != 0) {
            if (i7 == 1) {
                p064q2.a.e(obj);
            } else {
                if (i7 == 2) {
                    library = (ImportedLibrary) this.f5030e;
                    s3 = this.f5029d;
                    p064q2.a.e(obj);
                    userPlaylists = library.getUserPlaylists();
                    if (userPlaylists != null) {
                        if (userPlaylists.isEmpty()) {
                            userPlaylists = null;
                        }
                        if (userPlaylists != null) {
                            List list2 = ((j4) s3.f4227m.getValue()).f4701f;
                            arrayList = new ArrayList(p067r2.n.y(list2, 10));
                            it = list2.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((UserPlaylist) it.next()).getId());
                            }
                            Set setB0 = p067r2.l.b0(arrayList);
                            q5 = s3.f4227m;
                            size = ((j4) q5.getValue()).f4701f.size();
                            arrayList2 = new ArrayList(p067r2.n.y(userPlaylists, 10));
                            i4 = 0;
                            for (Object obj2 : userPlaylists) {
                                i5 = i4 + 1;
                                if (i4 >= 0) {
                                    p067r2.m.x();
                                    throw null;
                                }
                                ImportedPlaylist importedPlaylist = (ImportedPlaylist) obj2;
                                S2 s8 = s3;
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                p3.d.q(36);
                                String string = Long.toString(jCurrentTimeMillis2, 36);
                                E2.l.d("toString(...)", string);
                                String str4 = "up-import-" + string + "-" + i4;
                                String strA1 = N2.o.a1(42, importedPlaylist.getName());
                                description = importedPlaylist.getDescription();
                                if (description == null) {
                                    description = "Personal playlist";
                                }
                                String str5 = description;
                                trackIds = importedPlaylist.getTrackIds();
                                if (trackIds == null) {
                                    trackIds = p067r2.t.f10570d;
                                }
                                arrayList4 = new ArrayList();
                                for (Object obj3 : trackIds) {
                                    str = (String) obj3;
                                    if (!N2.v.s0(str, false, "ytm-") || !N2.o.G0(str)) {
                                        arrayList4.add(obj3);
                                    }
                                }
                                String key = ModelsKt.getPALETTES().get((i4 + size) % ModelsKt.getPALETTES().size()).getKey();
                                artStyle = importedPlaylist.getArtStyle();
                                if (artStyle == null) {
                                    artStyle = "ripple";
                                } else {
                                    if (!ModelsKt.getART_STYLES().contains(artStyle)) {
                                        artStyle = null;
                                    }
                                    if (artStyle == null) {
                                        artStyle = "ripple";
                                    }
                                }
                                String str6 = artStyle;
                                l4 = new Long(importedPlaylist.getCreatedAt());
                                if (l4.longValue() <= 0) {
                                    l4 = null;
                                }
                                if (l4 != null) {
                                    jCurrentTimeMillis = l4.longValue();
                                } else {
                                    jCurrentTimeMillis = System.currentTimeMillis();
                                }
                                arrayList2.add(new UserPlaylist(str4, strA1, str5, arrayList4, key, str6, jCurrentTimeMillis));
                                i4 = i5;
                                s3 = s8;
                            }
                            s4 = s3;
                            arrayList3 = new ArrayList();
                            for (Object obj4 : arrayList2) {
                                userPlaylist = (UserPlaylist) obj4;
                                if (N2.o.G0(userPlaylist.getName()) && !setB0.contains(userPlaylist.getId())) {
                                    arrayList3.add(obj4);
                                }
                            }
                            if (!arrayList3.isEmpty()) {
                                do {
                                    value2 = q5.getValue();
                                    j4Var = (j4) value2;
                                } while (!q5.h(value2, j4.a(j4Var, null, false, null, null, p067r2.l.Q(arrayList3, j4Var.f4701f), null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -33, 65535)));
                                it2 = arrayList3.iterator();
                                s5 = s4;
                                while (it2.hasNext()) {
                                    UserPlaylist userPlaylist2 = (UserPlaylist) it2.next();
                                    playlistDao = s5.f4220f;
                                    entity = DbKt.toEntity(userPlaylist2);
                                    this.f5029d = s5;
                                    this.f5030e = it2;
                                    this.f5033h = 3;
                                    if (playlistDao.upsert(entity, this) == aVar) {
                                        return aVar;
                                    }
                                }
                            }
                            s7.Z("Library imported from export", "success");
                            return p064q2.y.f10150a;
                        }
                    }
                    queue = importedPayload.getQueue();
                    if (queue != null) {
                        if (trackIds2.isEmpty()) {
                            trackIds2 = null;
                        }
                        if (trackIds2 != null) {
                            iC = E1.b.C(importedPayload.getQueue().getIndex(), 0, p067r2.m.t(trackIds2));
                            String str7 = trackIds2.get(iC);
                            boolean shuffle2 = importedPayload.getQueue().getShuffle();
                            repeat = importedPayload.getQueue().getRepeat();
                            if (!p067r2.A.p("off", TtmlNode.COMBINE_ALL, "one").contains(repeat)) {
                                repeat = null;
                            }
                            if (repeat == null) {
                                str2 = "off";
                            } else {
                                str2 = repeat;
                            }
                            playbackSnapshot = new PlaybackSnapshot(trackIds2, iC, str7, shuffle2, str2, false, "normal");
                            userPrefsStore = s7.f4218d;
                            this.f5029d = s7;
                            this.f5030e = trackIds2;
                            this.f5031f = playbackSnapshot;
                            this.f5032g = iC;
                            this.f5033h = 4;
                            if (userPrefsStore.savePlayback(playbackSnapshot, this) == aVar) {
                                return aVar;
                            }
                            i6 = iC;
                            s6 = s7;
                            list = trackIds2;
                            playbackSnapshot2 = playbackSnapshot;
                        }
                    }
                    s7.Z("Library imported from export", "success");
                    return p064q2.y.f10150a;
                }
                if (i7 == 3) {
                    it2 = (Iterator) this.f5030e;
                    s5 = this.f5029d;
                    p064q2.a.e(obj);
                    while (it2.hasNext()) {
                        UserPlaylist userPlaylist3 = (UserPlaylist) it2.next();
                        playlistDao = s5.f4220f;
                        entity = DbKt.toEntity(userPlaylist3);
                        this.f5029d = s5;
                        this.f5030e = it2;
                        this.f5033h = 3;
                        if (playlistDao.upsert(entity, this) == aVar) {
                            return aVar;
                        }
                    }
                    queue = importedPayload.getQueue();
                    if (queue != null && (trackIds2 = queue.getTrackIds()) != null) {
                        if (trackIds2.isEmpty()) {
                            trackIds2 = null;
                        }
                        if (trackIds2 != null) {
                            iC = E1.b.C(importedPayload.getQueue().getIndex(), 0, p067r2.m.t(trackIds2));
                            String str8 = trackIds2.get(iC);
                            boolean shuffle3 = importedPayload.getQueue().getShuffle();
                            repeat = importedPayload.getQueue().getRepeat();
                            if (!p067r2.A.p("off", TtmlNode.COMBINE_ALL, "one").contains(repeat)) {
                                repeat = null;
                            }
                            if (repeat == null) {
                                str2 = "off";
                            } else {
                                str2 = repeat;
                            }
                            playbackSnapshot = new PlaybackSnapshot(trackIds2, iC, str8, shuffle3, str2, false, "normal");
                            userPrefsStore = s7.f4218d;
                            this.f5029d = s7;
                            this.f5030e = trackIds2;
                            this.f5031f = playbackSnapshot;
                            this.f5032g = iC;
                            this.f5033h = 4;
                            if (userPrefsStore.savePlayback(playbackSnapshot, this) == aVar) {
                                return aVar;
                            }
                            i6 = iC;
                            s6 = s7;
                            list = trackIds2;
                            playbackSnapshot2 = playbackSnapshot;
                        }
                    }
                    s7.Z("Library imported from export", "success");
                    return p064q2.y.f10150a;
                }
                if (i7 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i6 = this.f5032g;
                playbackSnapshot2 = this.f5031f;
                list = (List) this.f5030e;
                s6 = this.f5029d;
                p064q2.a.e(obj);
            }
            if (list != null || !list.isEmpty()) {
                it3 = list.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z3 = true;
                        break;
                    }
                    if (!((j4) s6.f4227m.getValue()).f4700e.containsKey((String) it3.next())) {
                        z3 = false;
                        break;
                    }
                }
            } else {
                z3 = true;
                break;
            }
            mediaController = s6.f4235u;
            if (z3 && mediaController != null) {
                arrayList5 = new ArrayList(p067r2.n.y(list, 10));
                it4 = list.iterator();
                while (true) {
                    zHasNext = it4.hasNext();
                    q6 = s6.f4227m;
                    if (!zHasNext) {
                        break;
                    }
                    arrayList5.add(s6.j((Track) p067r2.x.l((String) it4.next(), ((j4) q6.getValue()).f4700e)));
                }
                do {
                    value3 = q6.getValue();
                    j4Var2 = (j4) value3;
                    str3 = list.get(i6);
                    shuffle = playbackSnapshot2.getShuffle();
                    repeat2 = playbackSnapshot2.getRepeat();
                    track = (Track) ((j4) q6.getValue()).f4700e.get(list.get(i6));
                    if (track != null) {
                        durationSec = track.getDurationSec();
                    } else {
                        durationSec = 0;
                    }
                } while (!q6.h(value3, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, str3, false, durationSec, list, i6, shuffle, repeat2, false, "normal", false, null, null, null, null, null, null, false, null, 1073741823, 65408)));
                X2 x3 = new X2();
                T2.Q q7 = s6.f4229o;
                q7.getClass();
                q7.i(null, x3);
                mediaController.setMediaItems(arrayList5, i6, 0L);
                mediaController.prepare();
                mediaController.setPlayWhenReady(false);
                mediaController.setShuffleModeEnabled(playbackSnapshot2.getShuffle());
                mediaController.setRepeatMode(S2.P(playbackSnapshot2.getRepeat()));
            }
            s7.Z("Library imported from export", "success");
            return p064q2.y.f10150a;
        }
        p064q2.a.e(obj);
        Settings settings = importedPayload.getSettings();
        if (settings != null) {
            T2.Q q8 = s7.f4227m;
            while (true) {
                Object value4 = q8.getValue();
                T2.Q q9 = q8;
                if (q9.h(value4, j4.a((j4) value4, settings, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -3, 65535))) {
                    break;
                }
                q8 = q9;
            }
            s7.i(settings);
            this.f5033h = 1;
            if (s7.f4218d.saveSettings(settings, this) == aVar) {
                return aVar;
            }
        }
        library = importedPayload.getLibrary();
        if (library != null) {
            LibrarySnapshot librarySnapshot = ((j4) s7.f4227m.getValue()).f4699d;
            List<String> likedTrackIds = library.getLikedTrackIds();
            if (likedTrackIds == null) {
                likedTrackIds = librarySnapshot.getLikedTrackIds();
            }
            List<String> list3 = likedTrackIds;
            List<String> savedAlbumIds = library.getSavedAlbumIds();
            if (savedAlbumIds == null) {
                savedAlbumIds = librarySnapshot.getSavedAlbumIds();
            }
            List<String> list4 = savedAlbumIds;
            List<String> followedArtistIds = library.getFollowedArtistIds();
            if (followedArtistIds == null) {
                followedArtistIds = librarySnapshot.getFollowedArtistIds();
            }
            List<String> list5 = followedArtistIds;
            List<String> recentlyPlayedIds = library.getRecentlyPlayedIds();
            if (recentlyPlayedIds == null) {
                recentlyPlayedIds = librarySnapshot.getRecentlyPlayedIds();
            }
            List<String> list6 = recentlyPlayedIds;
            List<String> recentSearches = library.getRecentSearches();
            LibrarySnapshot librarySnapshot2 = new LibrarySnapshot(list3, list4, list5, list6, recentSearches == null ? librarySnapshot.getRecentSearches() : recentSearches);
            do {
                q4 = s7.f4227m;
                value = q4.getValue();
            } while (!q4.h(value, j4.a((j4) value, null, false, librarySnapshot2, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -9, 65535)));
            this.f5029d = s7;
            this.f5030e = library;
            this.f5033h = 2;
            if (s7.f4218d.saveLibrary(librarySnapshot2, this) == aVar) {
                return aVar;
            }
            s3 = s7;
            userPlaylists = library.getUserPlaylists();
            if (userPlaylists != null) {
                if (userPlaylists.isEmpty()) {
                    userPlaylists = null;
                }
                if (userPlaylists != null) {
                    List list7 = ((j4) s3.f4227m.getValue()).f4701f;
                    arrayList = new ArrayList(p067r2.n.y(list7, 10));
                    it = list7.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((UserPlaylist) it.next()).getId());
                    }
                    Set setB1 = p067r2.l.b0(arrayList);
                    q5 = s3.f4227m;
                    size = ((j4) q5.getValue()).f4701f.size();
                    arrayList2 = new ArrayList(p067r2.n.y(userPlaylists, 10));
                    i4 = 0;
                    while (r2.hasNext()) {
                        i5 = i4 + 1;
                        if (i4 >= 0) {
                            p067r2.m.x();
                            throw null;
                        }
                        ImportedPlaylist importedPlaylist2 = (ImportedPlaylist) obj2;
                        S2 s9 = s3;
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        p3.d.q(36);
                        String string2 = Long.toString(jCurrentTimeMillis3, 36);
                        E2.l.d("toString(...)", string2);
                        String str9 = "up-import-" + string2 + "-" + i4;
                        String strA2 = N2.o.a1(42, importedPlaylist2.getName());
                        description = importedPlaylist2.getDescription();
                        if (description == null) {
                            description = "Personal playlist";
                        }
                        String str10 = description;
                        trackIds = importedPlaylist2.getTrackIds();
                        if (trackIds == null) {
                            trackIds = p067r2.t.f10570d;
                        }
                        arrayList4 = new ArrayList();
                        while (r4.hasNext()) {
                            str = (String) obj3;
                            if (!N2.v.s0(str, false, "ytm-")) {
                            }
                            arrayList4.add(obj3);
                        }
                        String key2 = ModelsKt.getPALETTES().get((i4 + size) % ModelsKt.getPALETTES().size()).getKey();
                        artStyle = importedPlaylist2.getArtStyle();
                        if (artStyle == null) {
                            artStyle = "ripple";
                        } else {
                            if (!ModelsKt.getART_STYLES().contains(artStyle)) {
                                artStyle = null;
                            }
                            if (artStyle == null) {
                                artStyle = "ripple";
                            }
                        }
                        String str11 = artStyle;
                        l4 = new Long(importedPlaylist2.getCreatedAt());
                        if (l4.longValue() <= 0) {
                            l4 = null;
                        }
                        if (l4 != null) {
                            jCurrentTimeMillis = l4.longValue();
                        } else {
                            jCurrentTimeMillis = System.currentTimeMillis();
                        }
                        arrayList2.add(new UserPlaylist(str9, strA2, str10, arrayList4, key2, str11, jCurrentTimeMillis));
                        i4 = i5;
                        s3 = s9;
                    }
                    s4 = s3;
                    arrayList3 = new ArrayList();
                    while (r4.hasNext()) {
                        userPlaylist = (UserPlaylist) obj4;
                        if (N2.o.G0(userPlaylist.getName())) {
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        do {
                            value2 = q5.getValue();
                            j4Var = (j4) value2;
                        } while (!q5.h(value2, j4.a(j4Var, null, false, null, null, p067r2.l.Q(arrayList3, j4Var.f4701f), null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -33, 65535)));
                        it2 = arrayList3.iterator();
                        s5 = s4;
                        while (it2.hasNext()) {
                            UserPlaylist userPlaylist4 = (UserPlaylist) it2.next();
                            playlistDao = s5.f4220f;
                            entity = DbKt.toEntity(userPlaylist4);
                            this.f5029d = s5;
                            this.f5030e = it2;
                            this.f5033h = 3;
                            if (playlistDao.upsert(entity, this) == aVar) {
                                return aVar;
                            }
                        }
                    }
                }
            }
            queue = importedPayload.getQueue();
            if (queue != null) {
                if (trackIds2.isEmpty()) {
                    trackIds2 = null;
                }
                if (trackIds2 != null) {
                    iC = E1.b.C(importedPayload.getQueue().getIndex(), 0, p067r2.m.t(trackIds2));
                    String str12 = trackIds2.get(iC);
                    boolean shuffle4 = importedPayload.getQueue().getShuffle();
                    repeat = importedPayload.getQueue().getRepeat();
                    if (!p067r2.A.p("off", TtmlNode.COMBINE_ALL, "one").contains(repeat)) {
                        repeat = null;
                    }
                    if (repeat == null) {
                        str2 = "off";
                    } else {
                        str2 = repeat;
                    }
                    playbackSnapshot = new PlaybackSnapshot(trackIds2, iC, str12, shuffle4, str2, false, "normal");
                    userPrefsStore = s7.f4218d;
                    this.f5029d = s7;
                    this.f5030e = trackIds2;
                    this.f5031f = playbackSnapshot;
                    this.f5032g = iC;
                    this.f5033h = 4;
                    if (userPrefsStore.savePlayback(playbackSnapshot, this) == aVar) {
                        return aVar;
                    }
                    i6 = iC;
                    s6 = s7;
                    list = trackIds2;
                    playbackSnapshot2 = playbackSnapshot;
                    if (list != null) {
                        it3 = list.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                z3 = true;
                                break;
                            }
                            if (!((j4) s6.f4227m.getValue()).f4700e.containsKey((String) it3.next())) {
                                z3 = false;
                                break;
                            }
                        }
                    } else {
                        it3 = list.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                z3 = true;
                                break;
                            }
                            if (!((j4) s6.f4227m.getValue()).f4700e.containsKey((String) it3.next())) {
                                z3 = false;
                                break;
                            }
                        }
                    }
                    mediaController = s6.f4235u;
                    if (z3) {
                        arrayList5 = new ArrayList(p067r2.n.y(list, 10));
                        it4 = list.iterator();
                        while (true) {
                            zHasNext = it4.hasNext();
                            q6 = s6.f4227m;
                            if (!zHasNext) {
                                break;
                                break;
                            }
                            arrayList5.add(s6.j((Track) p067r2.x.l((String) it4.next(), ((j4) q6.getValue()).f4700e)));
                        }
                        do {
                            value3 = q6.getValue();
                            j4Var2 = (j4) value3;
                            str3 = list.get(i6);
                            shuffle = playbackSnapshot2.getShuffle();
                            repeat2 = playbackSnapshot2.getRepeat();
                            track = (Track) ((j4) q6.getValue()).f4700e.get(list.get(i6));
                            if (track != null) {
                                durationSec = track.getDurationSec();
                            } else {
                                durationSec = 0;
                            }
                        } while (!q6.h(value3, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, str3, false, durationSec, list, i6, shuffle, repeat2, false, "normal", false, null, null, null, null, null, null, false, null, 1073741823, 65408)));
                        X2 x4 = new X2();
                        T2.Q q10 = s6.f4229o;
                        q10.getClass();
                        q10.i(null, x4);
                        mediaController.setMediaItems(arrayList5, i6, 0L);
                        mediaController.prepare();
                        mediaController.setPlayWhenReady(false);
                        mediaController.setShuffleModeEnabled(playbackSnapshot2.getShuffle());
                        mediaController.setRepeatMode(S2.P(playbackSnapshot2.getRepeat()));
                    }
                }
            }
        } else {
            queue = importedPayload.getQueue();
            if (queue != null) {
                if (trackIds2.isEmpty()) {
                    trackIds2 = null;
                }
                if (trackIds2 != null) {
                    iC = E1.b.C(importedPayload.getQueue().getIndex(), 0, p067r2.m.t(trackIds2));
                    String str13 = trackIds2.get(iC);
                    boolean shuffle5 = importedPayload.getQueue().getShuffle();
                    repeat = importedPayload.getQueue().getRepeat();
                    if (!p067r2.A.p("off", TtmlNode.COMBINE_ALL, "one").contains(repeat)) {
                        repeat = null;
                    }
                    if (repeat == null) {
                        str2 = "off";
                    } else {
                        str2 = repeat;
                    }
                    playbackSnapshot = new PlaybackSnapshot(trackIds2, iC, str13, shuffle5, str2, false, "normal");
                    userPrefsStore = s7.f4218d;
                    this.f5029d = s7;
                    this.f5030e = trackIds2;
                    this.f5031f = playbackSnapshot;
                    this.f5032g = iC;
                    this.f5033h = 4;
                    if (userPrefsStore.savePlayback(playbackSnapshot, this) == aVar) {
                        return aVar;
                    }
                    i6 = iC;
                    s6 = s7;
                    list = trackIds2;
                    playbackSnapshot2 = playbackSnapshot;
                    if (list != null) {
                        it3 = list.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                z3 = true;
                                break;
                            }
                            if (!((j4) s6.f4227m.getValue()).f4700e.containsKey((String) it3.next())) {
                                z3 = false;
                                break;
                            }
                        }
                    } else {
                        it3 = list.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                z3 = true;
                                break;
                            }
                            if (!((j4) s6.f4227m.getValue()).f4700e.containsKey((String) it3.next())) {
                                z3 = false;
                                break;
                            }
                        }
                    }
                    mediaController = s6.f4235u;
                    if (z3) {
                        arrayList5 = new ArrayList(p067r2.n.y(list, 10));
                        it4 = list.iterator();
                        while (true) {
                            zHasNext = it4.hasNext();
                            q6 = s6.f4227m;
                            if (!zHasNext) {
                                break;
                                break;
                            }
                            arrayList5.add(s6.j((Track) p067r2.x.l((String) it4.next(), ((j4) q6.getValue()).f4700e)));
                        }
                        do {
                            value3 = q6.getValue();
                            j4Var2 = (j4) value3;
                            str3 = list.get(i6);
                            shuffle = playbackSnapshot2.getShuffle();
                            repeat2 = playbackSnapshot2.getRepeat();
                            track = (Track) ((j4) q6.getValue()).f4700e.get(list.get(i6));
                            if (track != null) {
                                durationSec = track.getDurationSec();
                            } else {
                                durationSec = 0;
                            }
                        } while (!q6.h(value3, j4.a(j4Var2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, str3, false, durationSec, list, i6, shuffle, repeat2, false, "normal", false, null, null, null, null, null, null, false, null, 1073741823, 65408)));
                        X2 x5 = new X2();
                        T2.Q q11 = s6.f4229o;
                        q11.getClass();
                        q11.i(null, x5);
                        mediaController.setMediaItems(arrayList5, i6, 0L);
                        mediaController.prepare();
                        mediaController.setPlayWhenReady(false);
                        mediaController.setShuffleModeEnabled(playbackSnapshot2.getShuffle());
                        mediaController.setRepeatMode(S2.P(playbackSnapshot2.getRepeat()));
                    }
                }
            }
        }
        s7.Z("Library imported from export", "success");
        return p064q2.y.f10150a;
    }
}
