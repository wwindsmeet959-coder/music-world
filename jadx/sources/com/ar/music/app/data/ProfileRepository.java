package com.ar.music.app.data;

import E2.l;
import E2.w;
import N2.o;
import N2.v;
import Q2.AbstractC0180y;
import Q2.F;
import Q2.InterfaceC0178w;
import T2.InterfaceC0192f;
import T2.InterfaceC0193g;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.support.v4.media.session.b;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.exoplayer.DefaultRenderersFactory;
import com.ar.music.app.data.db.DbKt;
import com.ar.music.app.data.db.ProfileDao;
import com.ar.music.app.data.db.ProfileEntity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import p064q2.k;
import p064q2.y;
import p067r2.n;
import p067r2.t;
import p079u2.d;
import p083v2.a;
import w2.c;
import w2.e;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class ProfileRepository {
    public static final int $stable = 8;
    private final Context context;
    private final ProfileDao dao;
    private final InterfaceC0192f profiles;

    /* JADX INFO: renamed from: com.ar.music.app.data.ProfileRepository$delete$2, reason: invalid class name */
    @e(c = "com.ar.music.app.data.ProfileRepository$delete$2", f = "ProfileRepository.kt", l = {157, 159}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements D2.e {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, d dVar) {
            super(2, dVar);
            this.$id = str;
        }

        @Override // w2.a
        public final d create(Object obj, d dVar) {
            return ProfileRepository.this.new AnonymousClass2(this.$id, dVar);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // D2.e
        public final Object invoke(InterfaceC0178w interfaceC0178w, d dVar) {
            return ((AnonymousClass2) create(interfaceC0178w, dVar)).invokeSuspend(y.f10150a);
        }

        @Override // w2.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f12117d;
            int i4 = this.label;
            if (i4 != 0) {
                if (i4 == 1) {
                    p064q2.a.e(obj);
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p064q2.a.e(obj);
                }
                return y.f10150a;
            }
            p064q2.a.e(obj);
            ProfileDao profileDao = ProfileRepository.this.dao;
            String str = this.$id;
            this.label = 1;
            obj = profileDao.findById(str, this);
            if (obj == aVar) {
                return aVar;
            }
            ProfileEntity profileEntity = (ProfileEntity) obj;
            UserProfile model = profileEntity != null ? DbKt.toModel(profileEntity) : null;
            ProfileRepository.this.deleteAvatarFile(model != null ? model.getAvatarFile() : null);
            ProfileDao profileDao2 = ProfileRepository.this.dao;
            String str2 = this.$id;
            this.label = 2;
            if (profileDao2.delete(str2, this) == aVar) {
                return aVar;
            }
            return y.f10150a;
        }
    }

    /* JADX INFO: renamed from: com.ar.music.app.data.ProfileRepository$find$1, reason: invalid class name */
    @e(c = "com.ar.music.app.data.ProfileRepository", f = "ProfileRepository.kt", l = {37}, m = "find")
    public static final class AnonymousClass1 extends c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(d dVar) {
            super(dVar);
        }

        @Override // w2.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProfileRepository.this.find(null, this);
        }
    }

    /* JADX INFO: renamed from: com.ar.music.app.data.ProfileRepository$findByUsername$1, reason: invalid class name and case insensitive filesystem */
    @e(c = "com.ar.music.app.data.ProfileRepository", f = "ProfileRepository.kt", l = {NalUnitUtil.H265_NAL_UNIT_TYPE_PREFIX_SEI}, m = "findByUsername")
    public static final class C05201 extends c {
        int label;
        /* synthetic */ Object result;

        public C05201(d dVar) {
            super(dVar);
        }

        @Override // w2.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProfileRepository.this.findByUsername(null, this);
        }
    }

    /* JADX INFO: renamed from: com.ar.music.app.data.ProfileRepository$reset$2, reason: invalid class name and case insensitive filesystem */
    @e(c = "com.ar.music.app.data.ProfileRepository$reset$2", f = "ProfileRepository.kt", l = {163, 178}, m = "invokeSuspend")
    public static final class C05212 extends i implements D2.e {
        final /* synthetic */ String $id;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05212(String str, d dVar) {
            super(2, dVar);
            this.$id = str;
        }

        @Override // w2.a
        public final d create(Object obj, d dVar) {
            return ProfileRepository.this.new C05212(this.$id, dVar);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // D2.e
        public final Object invoke(InterfaceC0178w interfaceC0178w, d dVar) {
            return ((C05212) create(interfaceC0178w, dVar)).invokeSuspend(y.f10150a);
        }

        @Override // w2.a
        public final Object invokeSuspend(Object obj) {
            Object objFindById;
            UserProfile model;
            a aVar = a.f12117d;
            int i4 = this.label;
            if (i4 == 0) {
                p064q2.a.e(obj);
                ProfileDao profileDao = ProfileRepository.this.dao;
                String str = this.$id;
                this.label = 1;
                objFindById = profileDao.findById(str, this);
                if (objFindById == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    UserProfile userProfile = (UserProfile) this.L$0;
                    p064q2.a.e(obj);
                    return userProfile;
                }
                p064q2.a.e(obj);
                objFindById = obj;
            }
            ProfileEntity profileEntity = (ProfileEntity) objFindById;
            if (profileEntity == null || (model = DbKt.toModel(profileEntity)) == null) {
                return null;
            }
            ProfileRepository.this.deleteAvatarFile(model.getAvatarFile());
            t tVar = t.f10570d;
            UserProfile userProfileCopy = model.copy((8199 & 1) != 0 ? model.id : null, (8199 & 2) != 0 ? model.username : null, (8199 & 4) != 0 ? model.displayName : null, (8199 & 8) != 0 ? model.bio : "", (8199 & 16) != 0 ? model.location : "", (8199 & 32) != 0 ? model.avatarFile : null, (8199 & 64) != 0 ? model.themeKey : "ember", (8199 & 128) != 0 ? model.genres : tVar, (8199 & 256) != 0 ? model.favoriteArtists : tVar, (8199 & 512) != 0 ? model.isPrivate : false, (8199 & 1024) != 0 ? model.showListeningHistory : true, (8199 & 2048) != 0 ? model.showRecentlyPlayed : true, (8199 & 4096) != 0 ? model.showProfilePicture : true, (8199 & 8192) != 0 ? model.createdAt : 0L, (8199 & 16384) != 0 ? model.updatedAt : System.currentTimeMillis());
            ProfileDao profileDao2 = ProfileRepository.this.dao;
            ProfileEntity entity = DbKt.toEntity(userProfileCopy);
            this.L$0 = userProfileCopy;
            this.label = 2;
            return profileDao2.upsert(entity, this) == aVar ? aVar : userProfileCopy;
        }
    }

    /* JADX INFO: renamed from: com.ar.music.app.data.ProfileRepository$save$2, reason: invalid class name and case insensitive filesystem */
    @e(c = "com.ar.music.app.data.ProfileRepository$save$2", f = "ProfileRepository.kt", l = {96, 101, 147}, m = "invokeSuspend")
    public static final class C05222 extends i implements D2.e {
        final /* synthetic */ ProfileDraft $draft;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ ProfileRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05222(ProfileDraft profileDraft, ProfileRepository profileRepository, d dVar) {
            super(2, dVar);
            this.$draft = profileDraft;
            this.this$0 = profileRepository;
        }

        @Override // w2.a
        public final d create(Object obj, d dVar) {
            C05222 c05222 = new C05222(this.$draft, this.this$0, dVar);
            c05222.L$0 = obj;
            return c05222;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // D2.e
        public final Object invoke(InterfaceC0178w interfaceC0178w, d dVar) {
            return ((C05222) create(interfaceC0178w, dVar)).invokeSuspend(y.f10150a);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0273  */
        /* JADX WARN: Code duplicated, block: B:102:0x0284  */
        /* JADX WARN: Code duplicated, block: B:107:0x02ae A[LOOP:2: B:105:0x02a8->B:107:0x02ae, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:111:0x02d5  */
        /* JADX WARN: Code duplicated, block: B:117:0x02fa  */
        /* JADX WARN: Code duplicated, block: B:119:0x0316  */
        /* JADX WARN: Code duplicated, block: B:124:0x0336  */
        /* JADX WARN: Code duplicated, block: B:130:0x0351  */
        /* JADX WARN: Code duplicated, block: B:134:0x035a  */
        /* JADX WARN: Code duplicated, block: B:137:0x038c  */
        /* JADX WARN: Code duplicated, block: B:138:0x0391  */
        /* JADX WARN: Code duplicated, block: B:142:0x03c8 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:143:0x03c9  */
        /* JADX WARN: Code duplicated, block: B:151:0x03e5  */
        /* JADX WARN: Code duplicated, block: B:153:0x03eb  */
        /* JADX WARN: Code duplicated, block: B:158:0x0407  */
        /* JADX WARN: Code duplicated, block: B:159:0x0409  */
        /* JADX WARN: Code duplicated, block: B:173:0x0287 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:175:0x02e2 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:178:0x02cf A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:182:0x0319 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:183:0x034c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:41:0x0120  */
        /* JADX WARN: Code duplicated, block: B:42:0x0125  */
        /* JADX WARN: Code duplicated, block: B:50:0x0156 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:51:0x0157  */
        /* JADX WARN: Code duplicated, block: B:54:0x015e  */
        /* JADX WARN: Code duplicated, block: B:56:0x0164  */
        /* JADX WARN: Code duplicated, block: B:57:0x0169  */
        /* JADX WARN: Code duplicated, block: B:60:0x0170  */
        /* JADX WARN: Code duplicated, block: B:62:0x017a  */
        /* JADX WARN: Code duplicated, block: B:67:0x01a8  */
        /* JADX WARN: Code duplicated, block: B:71:0x01b1  */
        /* JADX WARN: Code duplicated, block: B:73:0x01ba  */
        /* JADX WARN: Code duplicated, block: B:74:0x01c0  */
        /* JADX WARN: Code duplicated, block: B:77:0x01d0  */
        /* JADX WARN: Code duplicated, block: B:84:0x0219  */
        /* JADX WARN: Code duplicated, block: B:88:0x0223  */
        /* JADX WARN: Code duplicated, block: B:90:0x022c  */
        /* JADX WARN: Code duplicated, block: B:92:0x0234  */
        /* JADX WARN: Code duplicated, block: B:96:0x0252 A[LOOP:0: B:94:0x024c->B:96:0x0252, LOOP_END] */
        /* JADX WARN: Instruction removed from duplicated block: B:77:0x01d0, please report this as an issue */
        @Override // w2.a
        public final Object invokeSuspend(Object obj) {
            ProfileEntity profileEntity;
            String str;
            String str2;
            InterfaceC0178w interfaceC0178w;
            String str3;
            Object objFindById;
            UserProfile model;
            Object objFindByUsername;
            String str4;
            String str5;
            String str6;
            ProfileEntity profileEntity2;
            long jCurrentTimeMillis;
            String strNewId;
            String str7;
            String avatarFile;
            w wVar;
            ArrayList arrayList;
            Iterator<T> it;
            ArrayList arrayList2;
            ArrayList arrayList3;
            Iterator<T> it2;
            ArrayList arrayList4;
            HashSet hashSet;
            ArrayList arrayList5;
            Iterator it3;
            long j4;
            ProfileDraft profileDraft;
            Iterator<T> it4;
            Object next;
            ProfileTheme profileTheme;
            String key;
            UserProfile userProfile;
            long createdAt;
            w wVar2;
            UserProfile userProfile2;
            ProfileDao profileDao;
            ProfileEntity entity;
            Object next2;
            String lowerCase;
            String pendingAvatarFile;
            Object objB;
            Object obj2;
            String id;
            String id2;
            String displayName;
            Object objB2;
            String str8;
            UserProfile userProfile3;
            ProfileDraft profileDraft2;
            ProfileRepository profileRepository;
            a aVar = a.f12117d;
            int i4 = this.label;
            if (i4 == 0) {
                p064q2.a.e(obj);
                InterfaceC0178w interfaceC0178w2 = (InterfaceC0178w) this.L$0;
                String strNormalizeUsername = ProfileKt.normalizeUsername(this.$draft.getUsername());
                String strValidateDisplayName = ProfileKt.validateDisplayName(this.$draft.getDisplayName());
                if (strValidateDisplayName != null) {
                    return new ProfileSaveResult(false, null, strValidateDisplayName, 2, null);
                }
                String strValidateUsername = ProfileKt.validateUsername(strNormalizeUsername);
                if (strValidateUsername != null) {
                    return new ProfileSaveResult(false, null, strValidateUsername, 2, null);
                }
                String string = o.b1(this.$draft.getBio()).toString();
                if (string.length() > 160) {
                    return new ProfileSaveResult(false, null, "Bio can be at most 160 characters.", 2, null);
                }
                String string2 = o.b1(this.$draft.getLocation()).toString();
                if (string2.length() > 40) {
                    return new ProfileSaveResult(false, null, "Location can be at most 40 characters.", 2, null);
                }
                String id3 = this.$draft.getId();
                if (id3 != null) {
                    ProfileDao profileDao2 = this.this$0.dao;
                    this.L$0 = interfaceC0178w2;
                    this.L$1 = strNormalizeUsername;
                    this.L$2 = string;
                    this.L$3 = string2;
                    this.label = 1;
                    objFindById = profileDao2.findById(id3, this);
                    if (objFindById == aVar) {
                        return aVar;
                    }
                    str = string;
                    str2 = string2;
                    interfaceC0178w = interfaceC0178w2;
                    str3 = strNormalizeUsername;
                } else {
                    profileEntity = null;
                    str = string;
                    str2 = string2;
                    interfaceC0178w = interfaceC0178w2;
                    str3 = strNormalizeUsername;
                }
                if (profileEntity != null) {
                    model = DbKt.toModel(profileEntity);
                } else {
                    model = null;
                }
                if (this.$draft.getId() == null && model == null) {
                    return new ProfileSaveResult(false, null, "That profile no longer exists.", 2, null);
                }
                ProfileDao profileDao3 = this.this$0.dao;
                this.L$0 = interfaceC0178w;
                this.L$1 = str3;
                this.L$2 = str;
                this.L$3 = str2;
                this.L$4 = model;
                this.label = 2;
                objFindByUsername = profileDao3.findByUsername(str3, this);
                if (objFindByUsername == aVar) {
                    return aVar;
                }
                str4 = str2;
                str5 = str;
                str6 = str3;
                profileEntity2 = (ProfileEntity) objFindByUsername;
                if (profileEntity2 != null) {
                    id = profileEntity2.getId();
                    if (model != null) {
                        id2 = model.getId();
                    } else {
                        id2 = null;
                    }
                    if (!l.a(id, id2)) {
                        displayName = profileEntity2.getDisplayName();
                        if (o.G0(displayName)) {
                            displayName = "another profile";
                        }
                        return new ProfileSaveResult(false, null, "“@" + str6 + "” is already used by " + ((Object) displayName) + " on this device.", 2, null);
                    }
                }
                jCurrentTimeMillis = System.currentTimeMillis();
                if (model != null) {
                    strNewId = this.this$0.newId();
                } else {
                    strNewId = this.this$0.newId();
                }
                str7 = strNewId;
                if (model != null) {
                    avatarFile = model.getAvatarFile();
                } else {
                    avatarFile = null;
                }
                wVar = new w();
                wVar.f881d = avatarFile;
                if (this.$draft.getPendingAvatarFile() != null) {
                    pendingAvatarFile = "avatar-" + str7 + "-" + jCurrentTimeMillis + ".jpg";
                    ProfileRepository profileRepository2 = this.this$0;
                    objB = Boolean.valueOf(new File(profileRepository2.getPicturesDir(), this.$draft.getPendingAvatarFile()).renameTo(new File(profileRepository2.getPicturesDir(), pendingAvatarFile)));
                    obj2 = Boolean.FALSE;
                    if (objB instanceof k) {
                        objB = obj2;
                    }
                    if (!((Boolean) objB).booleanValue()) {
                        pendingAvatarFile = this.$draft.getPendingAvatarFile();
                    }
                    wVar.f881d = pendingAvatarFile;
                } else if (this.$draft.getRemoveAvatar()) {
                    wVar.f881d = null;
                }
                List<String> genres = this.$draft.getGenres();
                arrayList = new ArrayList(n.y(genres, 10));
                it = genres.iterator();
                while (it.hasNext()) {
                    arrayList.add(o.b1((String) it.next()).toString());
                }
                arrayList2 = new ArrayList();
                for (Object obj3 : arrayList) {
                    if (ProfileKt.getPROFILE_GENRES().contains((String) obj3)) {
                        arrayList2.add(obj3);
                    }
                }
                List listU = p067r2.l.U(p067r2.l.E(arrayList2), 6);
                List<String> favoriteArtists = this.$draft.getFavoriteArtists();
                arrayList3 = new ArrayList(n.y(favoriteArtists, 10));
                it2 = favoriteArtists.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(o.a1(30, o.b1((String) it2.next()).toString()));
                }
                arrayList4 = new ArrayList();
                for (Object obj4 : arrayList3) {
                    if (((String) obj4).length() > 0) {
                        arrayList4.add(obj4);
                    }
                }
                hashSet = new HashSet();
                arrayList5 = new ArrayList();
                it3 = arrayList4.iterator();
                while (it3.hasNext()) {
                    next2 = it3.next();
                    Iterator it5 = it3;
                    long j5 = jCurrentTimeMillis;
                    lowerCase = ((String) next2).toLowerCase(Locale.ROOT);
                    l.d("toLowerCase(...)", lowerCase);
                    if (hashSet.add(lowerCase)) {
                        arrayList5.add(next2);
                    }
                    it3 = it5;
                    jCurrentTimeMillis = j5;
                }
                j4 = jCurrentTimeMillis;
                List listU2 = p067r2.l.U(arrayList5, 8);
                List<ProfileTheme> profile_themes = ProfileKt.getPROFILE_THEMES();
                profileDraft = this.$draft;
                it4 = profile_themes.iterator();
                do {
                    if (!it4.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                } while (!l.a(((ProfileTheme) next).getKey(), profileDraft.getThemeKey()));
                profileTheme = (ProfileTheme) next;
                if (profileTheme != null) {
                    key = "ember";
                } else {
                    key = "ember";
                }
                String str9 = key;
                String string3 = o.b1(this.$draft.getDisplayName()).toString();
                String str10 = (String) wVar.f881d;
                boolean zIsPrivate = this.$draft.isPrivate();
                boolean showListeningHistory = this.$draft.getShowListeningHistory();
                boolean showRecentlyPlayed = this.$draft.getShowRecentlyPlayed();
                boolean showProfilePicture = this.$draft.getShowProfilePicture();
                if (model != null) {
                    createdAt = model.getCreatedAt();
                } else {
                    createdAt = j4;
                }
                userProfile = new UserProfile(str7, str6, string3, str5, str4, str10, str9, listU, listU2, zIsPrivate, showListeningHistory, showRecentlyPlayed, showProfilePicture, createdAt, j4);
                profileDao = this.this$0.dao;
                entity = DbKt.toEntity(userProfile);
                this.L$0 = avatarFile;
                this.L$1 = wVar;
                this.L$2 = userProfile;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 3;
                if (profileDao.upsert(entity, this) == aVar) {
                    return aVar;
                }
                wVar2 = wVar;
                userProfile2 = userProfile;
                objB2 = y.f10150a;
                str8 = avatarFile;
                userProfile3 = userProfile2;
                profileDraft2 = this.$draft;
                profileRepository = this.this$0;
                if (p064q2.l.a(objB2) != null) {
                    if (profileDraft2.getPendingAvatarFile() != null) {
                        profileRepository.deleteAvatarFile((String) wVar2.f881d);
                    }
                    return new ProfileSaveResult(false, null, "Could not save this profile. Try again.", 2, null);
                }
                if (str8 != null) {
                    this.this$0.deleteAvatarFile(str8);
                }
                return new ProfileSaveResult(true, userProfile3, null, 4, null);
            }
            if (i4 == 1) {
                str2 = (String) this.L$3;
                String str11 = (String) this.L$2;
                String str12 = (String) this.L$1;
                InterfaceC0178w interfaceC0178w3 = (InterfaceC0178w) this.L$0;
                p064q2.a.e(obj);
                interfaceC0178w = interfaceC0178w3;
                str3 = str12;
                str = str11;
                objFindById = obj;
            } else {
                if (i4 != 2) {
                    if (i4 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    userProfile2 = (UserProfile) this.L$2;
                    wVar2 = (w) this.L$1;
                    avatarFile = (String) this.L$0;
                    try {
                        p064q2.a.e(obj);
                        objB2 = y.f10150a;
                    } catch (Throwable th) {
                        th = th;
                        objB2 = p064q2.a.b(th);
                    }
                    str8 = avatarFile;
                    userProfile3 = userProfile2;
                    profileDraft2 = this.$draft;
                    profileRepository = this.this$0;
                    if (p064q2.l.a(objB2) != null) {
                        if (profileDraft2.getPendingAvatarFile() != null && !l.a(wVar2.f881d, str8)) {
                            profileRepository.deleteAvatarFile((String) wVar2.f881d);
                        }
                        return new ProfileSaveResult(false, null, "Could not save this profile. Try again.", 2, null);
                    }
                    if (str8 != null && !str8.equals(wVar2.f881d)) {
                        this.this$0.deleteAvatarFile(str8);
                    }
                    return new ProfileSaveResult(true, userProfile3, null, 4, null);
                }
                UserProfile userProfile4 = (UserProfile) this.L$4;
                String str13 = (String) this.L$3;
                String str14 = (String) this.L$2;
                String str15 = (String) this.L$1;
                p064q2.a.e(obj);
                str4 = str13;
                str5 = str14;
                str6 = str15;
                objFindByUsername = obj;
                model = userProfile4;
                profileEntity2 = (ProfileEntity) objFindByUsername;
                if (profileEntity2 != null) {
                    id = profileEntity2.getId();
                    if (model != null) {
                        id2 = model.getId();
                    } else {
                        id2 = null;
                    }
                    if (!l.a(id, id2)) {
                        displayName = profileEntity2.getDisplayName();
                        if (o.G0(displayName)) {
                            displayName = "another profile";
                        }
                        return new ProfileSaveResult(false, null, "“@" + str6 + "” is already used by " + ((Object) displayName) + " on this device.", 2, null);
                    }
                }
                jCurrentTimeMillis = System.currentTimeMillis();
                if (model != null || (strNewId = model.getId()) == null) {
                    strNewId = this.this$0.newId();
                }
                str7 = strNewId;
                if (model != null) {
                    avatarFile = model.getAvatarFile();
                } else {
                    avatarFile = null;
                }
                wVar = new w();
                wVar.f881d = avatarFile;
                if (this.$draft.getPendingAvatarFile() != null) {
                    pendingAvatarFile = "avatar-" + str7 + "-" + jCurrentTimeMillis + ".jpg";
                    ProfileRepository profileRepository3 = this.this$0;
                    try {
                        objB = Boolean.valueOf(new File(profileRepository3.getPicturesDir(), this.$draft.getPendingAvatarFile()).renameTo(new File(profileRepository3.getPicturesDir(), pendingAvatarFile)));
                    } catch (Throwable th2) {
                        objB = p064q2.a.b(th2);
                    }
                    obj2 = Boolean.FALSE;
                    if (objB instanceof k) {
                        objB = obj2;
                    }
                    if (!((Boolean) objB).booleanValue()) {
                        pendingAvatarFile = this.$draft.getPendingAvatarFile();
                    }
                    wVar.f881d = pendingAvatarFile;
                } else if (this.$draft.getRemoveAvatar()) {
                    wVar.f881d = null;
                }
                List<String> genres2 = this.$draft.getGenres();
                arrayList = new ArrayList(n.y(genres2, 10));
                it = genres2.iterator();
                while (it.hasNext()) {
                    arrayList.add(o.b1((String) it.next()).toString());
                }
                arrayList2 = new ArrayList();
                while (r3.hasNext()) {
                    if (ProfileKt.getPROFILE_GENRES().contains((String) obj3)) {
                        arrayList2.add(obj3);
                    }
                }
                List listU3 = p067r2.l.U(p067r2.l.E(arrayList2), 6);
                List<String> favoriteArtists2 = this.$draft.getFavoriteArtists();
                arrayList3 = new ArrayList(n.y(favoriteArtists2, 10));
                it2 = favoriteArtists2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(o.a1(30, o.b1((String) it2.next()).toString()));
                }
                arrayList4 = new ArrayList();
                while (r6.hasNext()) {
                    if (((String) obj4).length() > 0) {
                        arrayList4.add(obj4);
                    }
                }
                hashSet = new HashSet();
                arrayList5 = new ArrayList();
                it3 = arrayList4.iterator();
                while (it3.hasNext()) {
                    next2 = it3.next();
                    Iterator it6 = it3;
                    long j6 = jCurrentTimeMillis;
                    lowerCase = ((String) next2).toLowerCase(Locale.ROOT);
                    l.d("toLowerCase(...)", lowerCase);
                    if (hashSet.add(lowerCase)) {
                        arrayList5.add(next2);
                    }
                    it3 = it6;
                    jCurrentTimeMillis = j6;
                }
                j4 = jCurrentTimeMillis;
                List listU4 = p067r2.l.U(arrayList5, 8);
                List<ProfileTheme> profile_themes2 = ProfileKt.getPROFILE_THEMES();
                profileDraft = this.$draft;
                it4 = profile_themes2.iterator();
                do {
                    if (!it4.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                } while (!l.a(((ProfileTheme) next).getKey(), profileDraft.getThemeKey()));
                profileTheme = (ProfileTheme) next;
                if (profileTheme != null || (key = profileTheme.getKey()) == null) {
                    key = "ember";
                }
                String str16 = key;
                String string4 = o.b1(this.$draft.getDisplayName()).toString();
                String str17 = (String) wVar.f881d;
                boolean zIsPrivate2 = this.$draft.isPrivate();
                boolean showListeningHistory2 = this.$draft.getShowListeningHistory();
                boolean showRecentlyPlayed2 = this.$draft.getShowRecentlyPlayed();
                boolean showProfilePicture2 = this.$draft.getShowProfilePicture();
                if (model != null) {
                    createdAt = model.getCreatedAt();
                } else {
                    createdAt = j4;
                }
                userProfile = new UserProfile(str7, str6, string4, str5, str4, str17, str16, listU3, listU4, zIsPrivate2, showListeningHistory2, showRecentlyPlayed2, showProfilePicture2, createdAt, j4);
                try {
                    profileDao = this.this$0.dao;
                    entity = DbKt.toEntity(userProfile);
                    this.L$0 = avatarFile;
                    this.L$1 = wVar;
                    this.L$2 = userProfile;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 3;
                    if (profileDao.upsert(entity, this) == aVar) {
                        return aVar;
                    }
                    wVar2 = wVar;
                    userProfile2 = userProfile;
                    objB2 = y.f10150a;
                    str8 = avatarFile;
                    userProfile3 = userProfile2;
                    profileDraft2 = this.$draft;
                    profileRepository = this.this$0;
                    if (p064q2.l.a(objB2) != null) {
                        if (profileDraft2.getPendingAvatarFile() != null) {
                            profileRepository.deleteAvatarFile((String) wVar2.f881d);
                        }
                        return new ProfileSaveResult(false, null, "Could not save this profile. Try again.", 2, null);
                    }
                    if (str8 != null) {
                        this.this$0.deleteAvatarFile(str8);
                    }
                    return new ProfileSaveResult(true, userProfile3, null, 4, null);
                } catch (Throwable th3) {
                    th = th3;
                    wVar2 = wVar;
                    userProfile2 = userProfile;
                    objB2 = p064q2.a.b(th);
                }
            }
            profileEntity = (ProfileEntity) objFindById;
            if (profileEntity != null) {
                model = DbKt.toModel(profileEntity);
            } else {
                model = null;
            }
            if (this.$draft.getId() == null) {
            }
            ProfileDao profileDao4 = this.this$0.dao;
            this.L$0 = interfaceC0178w;
            this.L$1 = str3;
            this.L$2 = str;
            this.L$3 = str2;
            this.L$4 = model;
            this.label = 2;
            objFindByUsername = profileDao4.findByUsername(str3, this);
            if (objFindByUsername == aVar) {
                return aVar;
            }
            str4 = str2;
            str5 = str;
            str6 = str3;
            profileEntity2 = (ProfileEntity) objFindByUsername;
            if (profileEntity2 != null) {
                id = profileEntity2.getId();
                if (model != null) {
                    id2 = model.getId();
                } else {
                    id2 = null;
                }
                if (!l.a(id, id2)) {
                    displayName = profileEntity2.getDisplayName();
                    if (o.G0(displayName)) {
                        displayName = "another profile";
                    }
                    return new ProfileSaveResult(false, null, "“@" + str6 + "” is already used by " + ((Object) displayName) + " on this device.", 2, null);
                }
            }
            jCurrentTimeMillis = System.currentTimeMillis();
            if (model != null) {
                strNewId = this.this$0.newId();
            } else {
                strNewId = this.this$0.newId();
            }
            str7 = strNewId;
            if (model != null) {
                avatarFile = model.getAvatarFile();
            } else {
                avatarFile = null;
            }
            wVar = new w();
            wVar.f881d = avatarFile;
            if (this.$draft.getPendingAvatarFile() != null) {
                pendingAvatarFile = "avatar-" + str7 + "-" + jCurrentTimeMillis + ".jpg";
                ProfileRepository profileRepository4 = this.this$0;
                objB = Boolean.valueOf(new File(profileRepository4.getPicturesDir(), this.$draft.getPendingAvatarFile()).renameTo(new File(profileRepository4.getPicturesDir(), pendingAvatarFile)));
                obj2 = Boolean.FALSE;
                if (objB instanceof k) {
                    objB = obj2;
                }
                if (!((Boolean) objB).booleanValue()) {
                    pendingAvatarFile = this.$draft.getPendingAvatarFile();
                }
                wVar.f881d = pendingAvatarFile;
            } else if (this.$draft.getRemoveAvatar()) {
                wVar.f881d = null;
            }
            List<String> genres3 = this.$draft.getGenres();
            arrayList = new ArrayList(n.y(genres3, 10));
            it = genres3.iterator();
            while (it.hasNext()) {
                arrayList.add(o.b1((String) it.next()).toString());
            }
            arrayList2 = new ArrayList();
            while (r3.hasNext()) {
                if (ProfileKt.getPROFILE_GENRES().contains((String) obj3)) {
                    arrayList2.add(obj3);
                }
            }
            List listU5 = p067r2.l.U(p067r2.l.E(arrayList2), 6);
            List<String> favoriteArtists3 = this.$draft.getFavoriteArtists();
            arrayList3 = new ArrayList(n.y(favoriteArtists3, 10));
            it2 = favoriteArtists3.iterator();
            while (it2.hasNext()) {
                arrayList3.add(o.a1(30, o.b1((String) it2.next()).toString()));
            }
            arrayList4 = new ArrayList();
            while (r6.hasNext()) {
                if (((String) obj4).length() > 0) {
                    arrayList4.add(obj4);
                }
            }
            hashSet = new HashSet();
            arrayList5 = new ArrayList();
            it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                next2 = it3.next();
                Iterator it7 = it3;
                long j7 = jCurrentTimeMillis;
                lowerCase = ((String) next2).toLowerCase(Locale.ROOT);
                l.d("toLowerCase(...)", lowerCase);
                if (hashSet.add(lowerCase)) {
                    arrayList5.add(next2);
                }
                it3 = it7;
                jCurrentTimeMillis = j7;
            }
            j4 = jCurrentTimeMillis;
            List listU6 = p067r2.l.U(arrayList5, 8);
            List<ProfileTheme> profile_themes3 = ProfileKt.getPROFILE_THEMES();
            profileDraft = this.$draft;
            it4 = profile_themes3.iterator();
            do {
                if (!it4.hasNext()) {
                    next = null;
                    break;
                }
                next = it4.next();
            } while (!l.a(((ProfileTheme) next).getKey(), profileDraft.getThemeKey()));
            profileTheme = (ProfileTheme) next;
            if (profileTheme != null) {
                key = "ember";
            } else {
                key = "ember";
            }
            String str18 = key;
            String string5 = o.b1(this.$draft.getDisplayName()).toString();
            String str19 = (String) wVar.f881d;
            boolean zIsPrivate3 = this.$draft.isPrivate();
            boolean showListeningHistory3 = this.$draft.getShowListeningHistory();
            boolean showRecentlyPlayed3 = this.$draft.getShowRecentlyPlayed();
            boolean showProfilePicture3 = this.$draft.getShowProfilePicture();
            if (model != null) {
                createdAt = model.getCreatedAt();
            } else {
                createdAt = j4;
            }
            userProfile = new UserProfile(str7, str6, string5, str5, str4, str19, str18, listU5, listU6, zIsPrivate3, showListeningHistory3, showRecentlyPlayed3, showProfilePicture3, createdAt, j4);
            profileDao = this.this$0.dao;
            entity = DbKt.toEntity(userProfile);
            this.L$0 = avatarFile;
            this.L$1 = wVar;
            this.L$2 = userProfile;
            this.L$3 = null;
            this.L$4 = null;
            this.label = 3;
            if (profileDao.upsert(entity, this) == aVar) {
                return aVar;
            }
            wVar2 = wVar;
            userProfile2 = userProfile;
            objB2 = y.f10150a;
            str8 = avatarFile;
            userProfile3 = userProfile2;
            profileDraft2 = this.$draft;
            profileRepository = this.this$0;
            if (p064q2.l.a(objB2) != null) {
                if (profileDraft2.getPendingAvatarFile() != null) {
                    profileRepository.deleteAvatarFile((String) wVar2.f881d);
                }
                return new ProfileSaveResult(false, null, "Could not save this profile. Try again.", 2, null);
            }
            if (str8 != null) {
                this.this$0.deleteAvatarFile(str8);
            }
            return new ProfileSaveResult(true, userProfile3, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.ar.music.app.data.ProfileRepository$stageAvatar$2, reason: invalid class name and case insensitive filesystem */
    @e(c = "com.ar.music.app.data.ProfileRepository$stageAvatar$2", f = "ProfileRepository.kt", l = {}, m = "invokeSuspend")
    public static final class C05232 extends i implements D2.e {
        final /* synthetic */ Uri $uri;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05232(Uri uri, d dVar) {
            super(2, dVar);
            this.$uri = uri;
        }

        @Override // w2.a
        public final d create(Object obj, d dVar) {
            C05232 c05232 = ProfileRepository.this.new C05232(this.$uri, dVar);
            c05232.L$0 = obj;
            return c05232;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // D2.e
        public final Object invoke(InterfaceC0178w interfaceC0178w, d dVar) {
            return ((C05232) create(interfaceC0178w, dVar)).invokeSuspend(y.f10150a);
        }

        /* JADX WARN: Code duplicated, block: B:60:0x010f  */
        @Override // w2.a
        public final Object invokeSuspend(Object obj) {
            Object objB;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
            ProfileRepository profileRepository = ProfileRepository.this;
            Uri uri = this.$uri;
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                InputStream inputStreamOpenInputStream = profileRepository.context.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream != null) {
                    try {
                        BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                        b.C(inputStreamOpenInputStream, null);
                        if (options.outWidth > 0 || options.outHeight <= 0) {
                            objB = null;
                        } else {
                            int i4 = 1;
                            while (Math.max(options.outWidth, options.outHeight) / i4 > 1024) {
                                i4 *= 2;
                            }
                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                            options2.inSampleSize = i4;
                            options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            InputStream inputStreamOpenInputStream2 = profileRepository.context.getContentResolver().openInputStream(uri);
                            if (inputStreamOpenInputStream2 != null) {
                                try {
                                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options2);
                                    b.C(inputStreamOpenInputStream2, null);
                                    if (bitmapDecodeStream == null) {
                                        objB = null;
                                    } else {
                                        int iMin = Math.min(bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
                                        Bitmap bitmapCreateBitmap = bitmapDecodeStream.getWidth() != bitmapDecodeStream.getHeight() ? Bitmap.createBitmap(bitmapDecodeStream, (bitmapDecodeStream.getWidth() - iMin) / 2, (bitmapDecodeStream.getHeight() - iMin) / 2, iMin, iMin) : bitmapDecodeStream;
                                        l.b(bitmapCreateBitmap);
                                        Bitmap bitmapCreateScaledBitmap = iMin > 512 ? Bitmap.createScaledBitmap(bitmapCreateBitmap, 512, 512, true) : bitmapCreateBitmap;
                                        l.b(bitmapCreateScaledBitmap);
                                        String string = UUID.randomUUID().toString();
                                        l.d("toString(...)", string);
                                        String str = "staging-" + o.a1(8, string) + ".jpg";
                                        FileOutputStream fileOutputStream = new FileOutputStream(new File(profileRepository.getPicturesDir(), str));
                                        try {
                                            bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 86, fileOutputStream);
                                            b.C(fileOutputStream, null);
                                            if (bitmapCreateScaledBitmap != bitmapDecodeStream) {
                                                bitmapCreateScaledBitmap.recycle();
                                            }
                                            if (bitmapCreateBitmap != bitmapDecodeStream && bitmapCreateBitmap != bitmapCreateScaledBitmap) {
                                                bitmapCreateBitmap.recycle();
                                            }
                                            bitmapDecodeStream.recycle();
                                            objB = str;
                                        } catch (Throwable th) {
                                            try {
                                                throw th;
                                            } catch (Throwable th2) {
                                                b.C(fileOutputStream, th);
                                                throw th2;
                                            }
                                        }
                                    }
                                } catch (Throwable th3) {
                                    try {
                                        throw th3;
                                    } catch (Throwable th4) {
                                        b.C(inputStreamOpenInputStream2, th3);
                                        throw th4;
                                    }
                                }
                            } else {
                                objB = null;
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            b.C(inputStreamOpenInputStream, th5);
                            throw th6;
                        }
                    }
                } else if (options.outWidth > 0) {
                    objB = null;
                } else {
                    objB = null;
                }
            } catch (Throwable th7) {
                objB = p064q2.a.b(th7);
            }
            if (objB instanceof k) {
                return null;
            }
            return objB;
        }
    }

    public ProfileRepository(Context context, ProfileDao profileDao) {
        l.e("context", context);
        l.e("dao", profileDao);
        this.context = context;
        this.dao = profileDao;
        final InterfaceC0192f interfaceC0192fObserveAll = profileDao.observeAll();
        this.profiles = new InterfaceC0192f() { // from class: com.ar.music.app.data.ProfileRepository$special$$inlined$map$1

            /* JADX INFO: renamed from: com.ar.music.app.data.ProfileRepository$special$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements InterfaceC0193g {
                final /* synthetic */ InterfaceC0193g $this_unsafeFlow;

                /* JADX INFO: renamed from: com.ar.music.app.data.ProfileRepository$special$$inlined$map$1$2$1, reason: invalid class name */
                @e(c = "com.ar.music.app.data.ProfileRepository$special$$inlined$map$1$2", f = "ProfileRepository.kt", l = {DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY}, m = "emit")
                public static final class AnonymousClass1 extends c {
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

                public AnonymousClass2(InterfaceC0193g interfaceC0193g) {
                    this.$this_unsafeFlow = interfaceC0193g;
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
                    a aVar = a.f12117d;
                    int i5 = anonymousClass1.label;
                    if (i5 == 0) {
                        p064q2.a.e(obj2);
                        InterfaceC0193g interfaceC0193g = this.$this_unsafeFlow;
                        List list = (List) obj;
                        ArrayList arrayList = new ArrayList(n.y(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(DbKt.toModel((ProfileEntity) it.next()));
                        }
                        anonymousClass1.label = 1;
                        if (interfaceC0193g.emit(arrayList, anonymousClass1) == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i5 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p064q2.a.e(obj2);
                    }
                    return y.f10150a;
                }
            }

            @Override // T2.InterfaceC0192f
            public Object collect(InterfaceC0193g interfaceC0193g, d dVar) {
                Object objCollect = interfaceC0192fObserveAll.collect(new AnonymousClass2(interfaceC0193g), dVar);
                return objCollect == a.f12117d ? objCollect : y.f10150a;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getPicturesDir() {
        File file = new File(this.context.getFilesDir(), "profile_pics");
        file.mkdirs();
        return file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String newId() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        p3.d.q(36);
        String string = Long.toString(jCurrentTimeMillis, 36);
        l.d("toString(...)", string);
        I2.e.f1829d.getClass();
        int iB = I2.e.f1830e.b();
        p3.d.q(36);
        String string2 = Integer.toString(iB, 36);
        l.d("toString(...)", string2);
        return "pf-" + string + "-" + string2;
    }

    public final File avatarFile(String str) {
        if (str == null || o.G0(str)) {
            return null;
        }
        File file = new File(getPicturesDir(), str);
        if (file.exists()) {
            return file;
        }
        return null;
    }

    public final Object delete(String str, d dVar) throws Throwable {
        X2.e eVar = F.f2914a;
        Object objY = AbstractC0180y.y(X2.d.f5281f, new AnonymousClass2(str, null), dVar);
        return objY == a.f12117d ? objY : y.f10150a;
    }

    public final void deleteAvatarFile(String str) {
        if (str == null || o.G0(str)) {
            return;
        }
        try {
            new File(getPicturesDir(), str).delete();
        } catch (Throwable th) {
            p064q2.a.b(th);
        }
    }

    public final void discardStaged(String str) {
        if (str == null || !v.s0(str, false, "staging-")) {
            return;
        }
        try {
            new File(getPicturesDir(), str).delete();
        } catch (Throwable th) {
            p064q2.a.b(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object find(String str, d dVar) {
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
        Object objFindById = anonymousClass1.result;
        a aVar = a.f12117d;
        int i5 = anonymousClass1.label;
        if (i5 == 0) {
            p064q2.a.e(objFindById);
            ProfileDao profileDao = this.dao;
            anonymousClass1.label = 1;
            objFindById = profileDao.findById(str, anonymousClass1);
            if (objFindById == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(objFindById);
        }
        ProfileEntity profileEntity = (ProfileEntity) objFindById;
        if (profileEntity != null) {
            return DbKt.toModel(profileEntity);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object findByUsername(String str, d dVar) {
        C05201 c05201;
        if (dVar instanceof C05201) {
            c05201 = (C05201) dVar;
            int i4 = c05201.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c05201.label = i4 - Integer.MIN_VALUE;
            } else {
                c05201 = new C05201(dVar);
            }
        } else {
            c05201 = new C05201(dVar);
        }
        Object objFindByUsername = c05201.result;
        a aVar = a.f12117d;
        int i5 = c05201.label;
        if (i5 == 0) {
            p064q2.a.e(objFindByUsername);
            ProfileDao profileDao = this.dao;
            String strNormalizeUsername = ProfileKt.normalizeUsername(str);
            c05201.label = 1;
            objFindByUsername = profileDao.findByUsername(strNormalizeUsername, c05201);
            if (objFindByUsername == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(objFindByUsername);
        }
        ProfileEntity profileEntity = (ProfileEntity) objFindByUsername;
        if (profileEntity != null) {
            return DbKt.toModel(profileEntity);
        }
        return null;
    }

    public final InterfaceC0192f getProfiles() {
        return this.profiles;
    }

    public final Object reset(String str, d dVar) {
        X2.e eVar = F.f2914a;
        return AbstractC0180y.y(X2.d.f5281f, new C05212(str, null), dVar);
    }

    public final Object save(ProfileDraft profileDraft, d dVar) {
        X2.e eVar = F.f2914a;
        return AbstractC0180y.y(X2.d.f5281f, new C05222(profileDraft, this, null), dVar);
    }

    public final Object stageAvatar(Uri uri, d dVar) {
        X2.e eVar = F.f2914a;
        return AbstractC0180y.y(X2.d.f5281f, new C05232(uri, null), dVar);
    }
}
