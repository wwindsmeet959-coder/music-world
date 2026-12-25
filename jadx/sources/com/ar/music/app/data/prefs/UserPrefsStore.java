package com.ar.music.app.data.prefs;

import E2.g;
import E2.l;
import E2.w;
import I0.E;
import N2.o;
import T2.F;
import T2.InterfaceC0192f;
import T2.InterfaceC0193g;
import androidx.media3.exoplayer.DefaultRenderersFactory;
import com.ar.music.app.data.LibrarySnapshot;
import com.ar.music.app.data.PlaybackSnapshot;
import com.ar.music.app.data.Settings;
import e3.c;
import java.util.List;
import p028h1.InterfaceC0598h;
import p043l1.b;
import p043l1.e;
import p064q2.a;
import p064q2.k;
import p064q2.y;
import p067r2.x;
import p079u2.d;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class UserPrefsStore {
    public static final int $stable = 8;
    private final InterfaceC0192f activeProfileId;
    private final e activeProfileKey;
    private final InterfaceC0598h dataStore;
    private final c json;
    private final InterfaceC0192f library;
    private final e libraryKey;
    private final InterfaceC0192f playback;
    private final e playbackKey;
    private final InterfaceC0192f settings;
    private final e settingsKey;

    /* JADX INFO: renamed from: com.ar.music.app.data.prefs.UserPrefsStore$saveActiveProfileId$2, reason: invalid class name */
    @w2.e(c = "com.ar.music.app.data.prefs.UserPrefsStore$saveActiveProfileId$2", f = "UserPrefsStore.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements D2.e {
        final /* synthetic */ String $id;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ UserPrefsStore this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, UserPrefsStore userPrefsStore, d dVar) {
            super(2, dVar);
            this.$id = str;
            this.this$0 = userPrefsStore;
        }

        @Override // w2.a
        public final d create(Object obj, d dVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$id, this.this$0, dVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // w2.a
        public final Object invokeSuspend(Object obj) {
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a.e(obj);
            b bVar = (b) this.L$0;
            String str = this.$id;
            if (str == null || o.G0(str)) {
                e eVar = this.this$0.activeProfileKey;
                bVar.getClass();
                l.e("key", eVar);
                bVar.b();
                bVar.f8823a.remove(eVar);
            } else {
                bVar.d(this.this$0.activeProfileKey, this.$id);
            }
            return y.f10150a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // D2.e
        public final Object invoke(b bVar, d dVar) {
            return ((AnonymousClass2) create(bVar, dVar)).invokeSuspend(y.f10150a);
        }
    }

    /* JADX INFO: renamed from: com.ar.music.app.data.prefs.UserPrefsStore$saveLibrary$2, reason: invalid class name and case insensitive filesystem */
    @w2.e(c = "com.ar.music.app.data.prefs.UserPrefsStore$saveLibrary$2", f = "UserPrefsStore.kt", l = {}, m = "invokeSuspend")
    public static final class C05242 extends i implements D2.e {
        final /* synthetic */ LibrarySnapshot $value;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05242(LibrarySnapshot librarySnapshot, d dVar) {
            super(2, dVar);
            this.$value = librarySnapshot;
        }

        @Override // w2.a
        public final d create(Object obj, d dVar) {
            C05242 c05242 = UserPrefsStore.this.new C05242(this.$value, dVar);
            c05242.L$0 = obj;
            return c05242;
        }

        @Override // w2.a
        public final Object invokeSuspend(Object obj) {
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a.e(obj);
            b bVar = (b) this.L$0;
            e eVar = UserPrefsStore.this.libraryKey;
            c cVar = UserPrefsStore.this.json;
            LibrarySnapshot librarySnapshot = this.$value;
            cVar.getClass();
            bVar.d(eVar, cVar.b(LibrarySnapshot.Companion.serializer(), librarySnapshot));
            return y.f10150a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // D2.e
        public final Object invoke(b bVar, d dVar) {
            return ((C05242) create(bVar, dVar)).invokeSuspend(y.f10150a);
        }
    }

    /* JADX INFO: renamed from: com.ar.music.app.data.prefs.UserPrefsStore$savePlayback$2, reason: invalid class name and case insensitive filesystem */
    @w2.e(c = "com.ar.music.app.data.prefs.UserPrefsStore$savePlayback$2", f = "UserPrefsStore.kt", l = {}, m = "invokeSuspend")
    public static final class C05252 extends i implements D2.e {
        final /* synthetic */ PlaybackSnapshot $value;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05252(PlaybackSnapshot playbackSnapshot, d dVar) {
            super(2, dVar);
            this.$value = playbackSnapshot;
        }

        @Override // w2.a
        public final d create(Object obj, d dVar) {
            C05252 c05252 = UserPrefsStore.this.new C05252(this.$value, dVar);
            c05252.L$0 = obj;
            return c05252;
        }

        @Override // w2.a
        public final Object invokeSuspend(Object obj) {
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a.e(obj);
            b bVar = (b) this.L$0;
            e eVar = UserPrefsStore.this.playbackKey;
            c cVar = UserPrefsStore.this.json;
            PlaybackSnapshot playbackSnapshot = this.$value;
            cVar.getClass();
            bVar.d(eVar, cVar.b(PlaybackSnapshot.Companion.serializer(), playbackSnapshot));
            return y.f10150a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // D2.e
        public final Object invoke(b bVar, d dVar) {
            return ((C05252) create(bVar, dVar)).invokeSuspend(y.f10150a);
        }
    }

    /* JADX INFO: renamed from: com.ar.music.app.data.prefs.UserPrefsStore$saveSettings$2, reason: invalid class name and case insensitive filesystem */
    @w2.e(c = "com.ar.music.app.data.prefs.UserPrefsStore$saveSettings$2", f = "UserPrefsStore.kt", l = {}, m = "invokeSuspend")
    public static final class C05262 extends i implements D2.e {
        final /* synthetic */ Settings $value;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05262(Settings settings, d dVar) {
            super(2, dVar);
            this.$value = settings;
        }

        @Override // w2.a
        public final d create(Object obj, d dVar) {
            C05262 c05262 = UserPrefsStore.this.new C05262(this.$value, dVar);
            c05262.L$0 = obj;
            return c05262;
        }

        @Override // w2.a
        public final Object invokeSuspend(Object obj) {
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a.e(obj);
            b bVar = (b) this.L$0;
            e eVar = UserPrefsStore.this.settingsKey;
            c cVar = UserPrefsStore.this.json;
            Settings settings = this.$value;
            cVar.getClass();
            bVar.d(eVar, cVar.b(Settings.Companion.serializer(), settings));
            return y.f10150a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // D2.e
        public final Object invoke(b bVar, d dVar) {
            return ((C05262) create(bVar, dVar)).invokeSuspend(y.f10150a);
        }
    }

    /* JADX INFO: renamed from: com.ar.music.app.data.prefs.UserPrefsStore$updateLibrary$2, reason: invalid class name and case insensitive filesystem */
    @w2.e(c = "com.ar.music.app.data.prefs.UserPrefsStore$updateLibrary$2", f = "UserPrefsStore.kt", l = {}, m = "invokeSuspend")
    public static final class C05272 extends i implements D2.e {
        final /* synthetic */ D2.c $transform;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ UserPrefsStore this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05272(D2.c cVar, UserPrefsStore userPrefsStore, d dVar) {
            super(2, dVar);
            this.$transform = cVar;
            this.this$0 = userPrefsStore;
        }

        @Override // w2.a
        public final d create(Object obj, d dVar) {
            C05272 c05272 = new C05272(this.$transform, this.this$0, dVar);
            c05272.L$0 = obj;
            return c05272;
        }

        @Override // w2.a
        public final Object invokeSuspend(Object obj) {
            Object objB;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a.e(obj);
            b bVar = (b) this.L$0;
            D2.c cVar = this.$transform;
            UserPrefsStore userPrefsStore = this.this$0;
            String str = (String) bVar.c(userPrefsStore.libraryKey);
            Object obj2 = null;
            if (str != null && !o.G0(str)) {
                try {
                    c cVar2 = userPrefsStore.json;
                    cVar2.getClass();
                    objB = cVar2.a(str, LibrarySnapshot.Companion.serializer());
                } catch (Throwable th) {
                    objB = a.b(th);
                }
                if (!(objB instanceof k)) {
                    obj2 = objB;
                }
            }
            LibrarySnapshot librarySnapshot = (LibrarySnapshot) obj2;
            if (librarySnapshot == null) {
                librarySnapshot = new LibrarySnapshot((List) null, (List) null, (List) null, (List) null, (List) null, 31, (g) null);
            }
            LibrarySnapshot librarySnapshot2 = (LibrarySnapshot) cVar.invoke(librarySnapshot);
            e eVar = this.this$0.libraryKey;
            c cVar3 = this.this$0.json;
            cVar3.getClass();
            bVar.d(eVar, cVar3.b(LibrarySnapshot.Companion.serializer(), librarySnapshot2));
            return y.f10150a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // D2.e
        public final Object invoke(b bVar, d dVar) {
            return ((C05272) create(bVar, dVar)).invokeSuspend(y.f10150a);
        }
    }

    /* JADX INFO: renamed from: com.ar.music.app.data.prefs.UserPrefsStore$updateSettings$1, reason: invalid class name */
    @w2.e(c = "com.ar.music.app.data.prefs.UserPrefsStore", f = "UserPrefsStore.kt", l = {83}, m = "updateSettings")
    public static final class AnonymousClass1 extends w2.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(d dVar) {
            super(dVar);
        }

        @Override // w2.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserPrefsStore.this.updateSettings(null, this);
        }
    }

    /* JADX INFO: renamed from: com.ar.music.app.data.prefs.UserPrefsStore$updateSettings$2, reason: invalid class name and case insensitive filesystem */
    @w2.e(c = "com.ar.music.app.data.prefs.UserPrefsStore$updateSettings$2", f = "UserPrefsStore.kt", l = {}, m = "invokeSuspend")
    public static final class C05282 extends i implements D2.e {
        final /* synthetic */ w $next;
        final /* synthetic */ D2.c $transform;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ UserPrefsStore this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05282(D2.c cVar, UserPrefsStore userPrefsStore, w wVar, d dVar) {
            super(2, dVar);
            this.$transform = cVar;
            this.this$0 = userPrefsStore;
            this.$next = wVar;
        }

        @Override // w2.a
        public final d create(Object obj, d dVar) {
            C05282 c05282 = new C05282(this.$transform, this.this$0, this.$next, dVar);
            c05282.L$0 = obj;
            return c05282;
        }

        @Override // w2.a
        public final Object invokeSuspend(Object obj) {
            Object objB;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a.e(obj);
            b bVar = (b) this.L$0;
            D2.c cVar = this.$transform;
            UserPrefsStore userPrefsStore = this.this$0;
            String str = (String) bVar.c(userPrefsStore.settingsKey);
            Object obj2 = null;
            if (str != null && !o.G0(str)) {
                try {
                    c cVar2 = userPrefsStore.json;
                    cVar2.getClass();
                    objB = cVar2.a(str, Settings.Companion.serializer());
                } catch (Throwable th) {
                    objB = a.b(th);
                }
                if (!(objB instanceof k)) {
                    obj2 = objB;
                }
            }
            Settings settings = (Settings) obj2;
            if (settings == null) {
                settings = new Settings((String) null, (String) null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, (String) null, (String) null, false, 0, false, 0.0f, false, (List) null, 0.0f, false, false, false, 0.0f, 8388607, (g) null);
            }
            Settings settings2 = (Settings) cVar.invoke(settings);
            this.$next.f881d = settings2;
            e eVar = this.this$0.settingsKey;
            c cVar3 = this.this$0.json;
            cVar3.getClass();
            bVar.d(eVar, cVar3.b(Settings.Companion.serializer(), settings2));
            return y.f10150a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // D2.e
        public final Object invoke(b bVar, d dVar) {
            return ((C05282) create(bVar, dVar)).invokeSuspend(y.f10150a);
        }
    }

    public UserPrefsStore(InterfaceC0598h interfaceC0598h, c cVar) {
        l.e("dataStore", interfaceC0598h);
        l.e("json", cVar);
        this.dataStore = interfaceC0598h;
        this.json = cVar;
        this.settingsKey = new e("settings_json");
        this.libraryKey = new e("library_json");
        this.playbackKey = new e("playback_json");
        this.activeProfileKey = new e("active_profile_id");
        final InterfaceC0192f interfaceC0192fB = interfaceC0598h.b();
        this.settings = F.g(new InterfaceC0192f() { // from class: com.ar.music.app.data.prefs.UserPrefsStore$special$$inlined$map$1

            /* JADX INFO: renamed from: com.ar.music.app.data.prefs.UserPrefsStore$special$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements InterfaceC0193g {
                final /* synthetic */ InterfaceC0193g $this_unsafeFlow;
                final /* synthetic */ UserPrefsStore this$0;

                /* JADX INFO: renamed from: com.ar.music.app.data.prefs.UserPrefsStore$special$$inlined$map$1$2$1, reason: invalid class name */
                @w2.e(c = "com.ar.music.app.data.prefs.UserPrefsStore$special$$inlined$map$1$2", f = "UserPrefsStore.kt", l = {DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY}, m = "emit")
                public static final class AnonymousClass1 extends w2.c {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(d dVar) {
                        super(dVar);
                    }

                    @Override // w2.a
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(InterfaceC0193g interfaceC0193g, UserPrefsStore userPrefsStore) {
                    this.$this_unsafeFlow = interfaceC0193g;
                    this.this$0 = userPrefsStore;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0017  */
                @Override // T2.InterfaceC0193g
                public final Object emit(Object obj, d dVar) {
                    AnonymousClass1 anonymousClass1;
                    Object objB;
                    if (dVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) dVar;
                        int i4 = anonymousClass1.label;
                        if ((i4 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i4 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(dVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(dVar);
                    }
                    Object obj2 = anonymousClass1.result;
                    p083v2.a aVar = p083v2.a.f12117d;
                    int i5 = anonymousClass1.label;
                    if (i5 == 0) {
                        a.e(obj2);
                        InterfaceC0193g interfaceC0193g = this.$this_unsafeFlow;
                        UserPrefsStore userPrefsStore = this.this$0;
                        String str = (String) ((b) obj).c(userPrefsStore.settingsKey);
                        Object obj3 = null;
                        if (str != null && !o.G0(str)) {
                            try {
                                c cVar = userPrefsStore.json;
                                cVar.getClass();
                                objB = cVar.a(str, Settings.Companion.serializer());
                            } catch (Throwable th) {
                                objB = a.b(th);
                            }
                            if (!(objB instanceof k)) {
                                obj3 = objB;
                            }
                        }
                        Settings settings = (Settings) obj3;
                        if (settings == null) {
                            settings = new Settings((String) null, (String) null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, (String) null, (String) null, false, 0, false, 0.0f, false, (List) null, 0.0f, false, false, false, 0.0f, 8388607, (g) null);
                        }
                        anonymousClass1.label = 1;
                        if (interfaceC0193g.emit(settings, anonymousClass1) == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i5 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        a.e(obj2);
                    }
                    return y.f10150a;
                }
            }

            @Override // T2.InterfaceC0192f
            public Object collect(InterfaceC0193g interfaceC0193g, d dVar) {
                Object objCollect = interfaceC0192fB.collect(new AnonymousClass2(interfaceC0193g, this), dVar);
                return objCollect == p083v2.a.f12117d ? objCollect : y.f10150a;
            }
        });
        final InterfaceC0192f interfaceC0192fB2 = interfaceC0598h.b();
        this.library = F.g(new InterfaceC0192f() { // from class: com.ar.music.app.data.prefs.UserPrefsStore$special$$inlined$map$2

            /* JADX INFO: renamed from: com.ar.music.app.data.prefs.UserPrefsStore$special$$inlined$map$2$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements InterfaceC0193g {
                final /* synthetic */ InterfaceC0193g $this_unsafeFlow;
                final /* synthetic */ UserPrefsStore this$0;

                /* JADX INFO: renamed from: com.ar.music.app.data.prefs.UserPrefsStore$special$$inlined$map$2$2$1, reason: invalid class name */
                @w2.e(c = "com.ar.music.app.data.prefs.UserPrefsStore$special$$inlined$map$2$2", f = "UserPrefsStore.kt", l = {DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY}, m = "emit")
                public static final class AnonymousClass1 extends w2.c {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(d dVar) {
                        super(dVar);
                    }

                    @Override // w2.a
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(InterfaceC0193g interfaceC0193g, UserPrefsStore userPrefsStore) {
                    this.$this_unsafeFlow = interfaceC0193g;
                    this.this$0 = userPrefsStore;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // T2.InterfaceC0193g
                public final Object emit(Object obj, d dVar) {
                    AnonymousClass1 anonymousClass1;
                    Object objB;
                    if (dVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) dVar;
                        int i4 = anonymousClass1.label;
                        if ((i4 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i4 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(dVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(dVar);
                    }
                    Object obj2 = anonymousClass1.result;
                    p083v2.a aVar = p083v2.a.f12117d;
                    int i5 = anonymousClass1.label;
                    if (i5 == 0) {
                        a.e(obj2);
                        InterfaceC0193g interfaceC0193g = this.$this_unsafeFlow;
                        UserPrefsStore userPrefsStore = this.this$0;
                        String str = (String) ((b) obj).c(userPrefsStore.libraryKey);
                        Object obj3 = null;
                        if (str != null && !o.G0(str)) {
                            try {
                                c cVar = userPrefsStore.json;
                                cVar.getClass();
                                objB = cVar.a(str, LibrarySnapshot.Companion.serializer());
                            } catch (Throwable th) {
                                objB = a.b(th);
                            }
                            if (!(objB instanceof k)) {
                                obj3 = objB;
                            }
                        }
                        LibrarySnapshot librarySnapshot = (LibrarySnapshot) obj3;
                        if (librarySnapshot == null) {
                            librarySnapshot = new LibrarySnapshot((List) null, (List) null, (List) null, (List) null, (List) null, 31, (g) null);
                        }
                        anonymousClass1.label = 1;
                        if (interfaceC0193g.emit(librarySnapshot, anonymousClass1) == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i5 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        a.e(obj2);
                    }
                    return y.f10150a;
                }
            }

            @Override // T2.InterfaceC0192f
            public Object collect(InterfaceC0193g interfaceC0193g, d dVar) {
                Object objCollect = interfaceC0192fB2.collect(new AnonymousClass2(interfaceC0193g, this), dVar);
                return objCollect == p083v2.a.f12117d ? objCollect : y.f10150a;
            }
        });
        final InterfaceC0192f interfaceC0192fB3 = interfaceC0598h.b();
        this.playback = F.g(new InterfaceC0192f() { // from class: com.ar.music.app.data.prefs.UserPrefsStore$special$$inlined$map$3

            /* JADX INFO: renamed from: com.ar.music.app.data.prefs.UserPrefsStore$special$$inlined$map$3$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements InterfaceC0193g {
                final /* synthetic */ InterfaceC0193g $this_unsafeFlow;
                final /* synthetic */ UserPrefsStore this$0;

                /* JADX INFO: renamed from: com.ar.music.app.data.prefs.UserPrefsStore$special$$inlined$map$3$2$1, reason: invalid class name */
                @w2.e(c = "com.ar.music.app.data.prefs.UserPrefsStore$special$$inlined$map$3$2", f = "UserPrefsStore.kt", l = {DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY}, m = "emit")
                public static final class AnonymousClass1 extends w2.c {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(d dVar) {
                        super(dVar);
                    }

                    @Override // w2.a
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(InterfaceC0193g interfaceC0193g, UserPrefsStore userPrefsStore) {
                    this.$this_unsafeFlow = interfaceC0193g;
                    this.this$0 = userPrefsStore;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0017  */
                @Override // T2.InterfaceC0193g
                public final Object emit(Object obj, d dVar) {
                    AnonymousClass1 anonymousClass1;
                    Object objB;
                    if (dVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) dVar;
                        int i4 = anonymousClass1.label;
                        if ((i4 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i4 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(dVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(dVar);
                    }
                    Object obj2 = anonymousClass1.result;
                    p083v2.a aVar = p083v2.a.f12117d;
                    int i5 = anonymousClass1.label;
                    if (i5 == 0) {
                        a.e(obj2);
                        InterfaceC0193g interfaceC0193g = this.$this_unsafeFlow;
                        UserPrefsStore userPrefsStore = this.this$0;
                        String str = (String) ((b) obj).c(userPrefsStore.playbackKey);
                        Object obj3 = null;
                        if (str != null && !o.G0(str)) {
                            try {
                                c cVar = userPrefsStore.json;
                                cVar.getClass();
                                objB = cVar.a(str, PlaybackSnapshot.Companion.serializer());
                            } catch (Throwable th) {
                                objB = a.b(th);
                            }
                            if (!(objB instanceof k)) {
                                obj3 = objB;
                            }
                        }
                        PlaybackSnapshot playbackSnapshot = (PlaybackSnapshot) obj3;
                        if (playbackSnapshot == null) {
                            playbackSnapshot = new PlaybackSnapshot((List) null, 0, (String) null, false, (String) null, false, (String) null, 127, (g) null);
                        }
                        anonymousClass1.label = 1;
                        if (interfaceC0193g.emit(playbackSnapshot, anonymousClass1) == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i5 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        a.e(obj2);
                    }
                    return y.f10150a;
                }
            }

            @Override // T2.InterfaceC0192f
            public Object collect(InterfaceC0193g interfaceC0193g, d dVar) {
                Object objCollect = interfaceC0192fB3.collect(new AnonymousClass2(interfaceC0193g, this), dVar);
                return objCollect == p083v2.a.f12117d ? objCollect : y.f10150a;
            }
        });
        final InterfaceC0192f interfaceC0192fB4 = interfaceC0598h.b();
        this.activeProfileId = F.g(new InterfaceC0192f() { // from class: com.ar.music.app.data.prefs.UserPrefsStore$special$$inlined$map$4

            /* JADX INFO: renamed from: com.ar.music.app.data.prefs.UserPrefsStore$special$$inlined$map$4$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements InterfaceC0193g {
                final /* synthetic */ InterfaceC0193g $this_unsafeFlow;
                final /* synthetic */ UserPrefsStore this$0;

                /* JADX INFO: renamed from: com.ar.music.app.data.prefs.UserPrefsStore$special$$inlined$map$4$2$1, reason: invalid class name */
                @w2.e(c = "com.ar.music.app.data.prefs.UserPrefsStore$special$$inlined$map$4$2", f = "UserPrefsStore.kt", l = {DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY}, m = "emit")
                public static final class AnonymousClass1 extends w2.c {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(d dVar) {
                        super(dVar);
                    }

                    @Override // w2.a
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(InterfaceC0193g interfaceC0193g, UserPrefsStore userPrefsStore) {
                    this.$this_unsafeFlow = interfaceC0193g;
                    this.this$0 = userPrefsStore;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // T2.InterfaceC0193g
                public final Object emit(Object obj, d dVar) {
                    AnonymousClass1 anonymousClass1;
                    if (dVar instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) dVar;
                        int i4 = anonymousClass1.label;
                        if ((i4 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i4 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(dVar);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(dVar);
                    }
                    Object obj2 = anonymousClass1.result;
                    p083v2.a aVar = p083v2.a.f12117d;
                    int i5 = anonymousClass1.label;
                    if (i5 == 0) {
                        a.e(obj2);
                        InterfaceC0193g interfaceC0193g = this.$this_unsafeFlow;
                        Object objC = ((b) obj).c(this.this$0.activeProfileKey);
                        anonymousClass1.label = 1;
                        if (interfaceC0193g.emit(objC, anonymousClass1) == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i5 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        a.e(obj2);
                    }
                    return y.f10150a;
                }
            }

            @Override // T2.InterfaceC0192f
            public Object collect(InterfaceC0193g interfaceC0193g, d dVar) {
                Object objCollect = interfaceC0192fB4.collect(new AnonymousClass2(interfaceC0193g, this), dVar);
                return objCollect == p083v2.a.f12117d ? objCollect : y.f10150a;
            }
        });
    }

    private final <T> T decode(String str) {
        if (str != null && !o.G0(str)) {
            try {
                E e4 = this.json.f7711b;
                throw new UnsupportedOperationException("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
            } catch (Throwable th) {
                a.b(th);
            }
        }
        return null;
    }

    public final InterfaceC0192f getActiveProfileId() {
        return this.activeProfileId;
    }

    public final InterfaceC0192f getLibrary() {
        return this.library;
    }

    public final InterfaceC0192f getPlayback() {
        return this.playback;
    }

    public final InterfaceC0192f getSettings() {
        return this.settings;
    }

    public final Object saveActiveProfileId(String str, d dVar) {
        Object objH = x.h(this.dataStore, new AnonymousClass2(str, this, null), dVar);
        return objH == p083v2.a.f12117d ? objH : y.f10150a;
    }

    public final Object saveLibrary(LibrarySnapshot librarySnapshot, d dVar) {
        Object objH = x.h(this.dataStore, new C05242(librarySnapshot, null), dVar);
        return objH == p083v2.a.f12117d ? objH : y.f10150a;
    }

    public final Object savePlayback(PlaybackSnapshot playbackSnapshot, d dVar) {
        Object objH = x.h(this.dataStore, new C05252(playbackSnapshot, null), dVar);
        return objH == p083v2.a.f12117d ? objH : y.f10150a;
    }

    public final Object saveSettings(Settings settings, d dVar) {
        Object objH = x.h(this.dataStore, new C05262(settings, null), dVar);
        return objH == p083v2.a.f12117d ? objH : y.f10150a;
    }

    public final Object updateLibrary(D2.c cVar, d dVar) {
        Object objH = x.h(this.dataStore, new C05272(cVar, this, null), dVar);
        return objH == p083v2.a.f12117d ? objH : y.f10150a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object updateSettings(D2.c cVar, d dVar) {
        AnonymousClass1 anonymousClass1;
        w wVar;
        if (dVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) dVar;
            int i4 = anonymousClass1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i4 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(dVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(dVar);
        }
        Object obj = anonymousClass1.result;
        p083v2.a aVar = p083v2.a.f12117d;
        int i5 = anonymousClass1.label;
        if (i5 == 0) {
            a.e(obj);
            w wVar2 = new w();
            InterfaceC0598h interfaceC0598h = this.dataStore;
            C05282 c05282 = new C05282(cVar, this, wVar2, null);
            anonymousClass1.L$0 = wVar2;
            anonymousClass1.label = 1;
            if (x.h(interfaceC0598h, c05282, anonymousClass1) == aVar) {
                return aVar;
            }
            wVar = wVar2;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wVar = (w) anonymousClass1.L$0;
            a.e(obj);
        }
        return y.f10150a;
    }
}
