package com.ar.music.app.data.db;

import A.G;
import T2.InterfaceC0192f;
import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.room.A;
import androidx.room.h;
import androidx.room.j;
import androidx.room.k;
import androidx.room.l;
import androidx.room.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import p013d1.AbstractC0551d;
import p018f.b;
import p064q2.y;
import p079u2.d;
import p092y1.e;

/* JADX INFO: loaded from: classes.dex */
public final class ProfileDao_Impl implements ProfileDao {
    private final v __db;
    private final A __preparedStmtOfDelete;
    private final l __upsertionAdapterOfProfileEntity;

    public ProfileDao_Impl(v vVar) {
        this.__db = vVar;
        this.__preparedStmtOfDelete = new A(vVar) { // from class: com.ar.music.app.data.db.ProfileDao_Impl.1
            @Override // androidx.room.A
            public String createQuery() {
                return "DELETE FROM profiles WHERE id = ?";
            }
        };
        this.__upsertionAdapterOfProfileEntity = new l(new k(vVar) { // from class: com.ar.music.app.data.db.ProfileDao_Impl.2
            @Override // androidx.room.A
            public String createQuery() {
                return "INSERT INTO `profiles` (`id`,`username`,`displayName`,`bio`,`location`,`avatarFile`,`themeKey`,`genresJson`,`artistsJson`,`isPrivate`,`showListeningHistory`,`showRecentlyPlayed`,`showProfilePicture`,`createdAt`,`updatedAt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: bind(Ly1/e;Ljava/lang/Object;)V */
            @Override // androidx.room.k
            public void bind(e eVar, ProfileEntity profileEntity) {
                eVar.h(1, profileEntity.getId());
                eVar.h(2, profileEntity.getUsername());
                eVar.h(3, profileEntity.getDisplayName());
                eVar.h(4, profileEntity.getBio());
                eVar.h(5, profileEntity.getLocation());
                if (profileEntity.getAvatarFile() == null) {
                    eVar.s(6);
                } else {
                    eVar.h(6, profileEntity.getAvatarFile());
                }
                eVar.h(7, profileEntity.getThemeKey());
                eVar.h(8, profileEntity.getGenresJson());
                eVar.h(9, profileEntity.getArtistsJson());
                eVar.E(10, profileEntity.isPrivate() ? 1L : 0L);
                eVar.E(11, profileEntity.getShowListeningHistory() ? 1L : 0L);
                eVar.E(12, profileEntity.getShowRecentlyPlayed() ? 1L : 0L);
                eVar.E(13, profileEntity.getShowProfilePicture() ? 1L : 0L);
                eVar.E(14, profileEntity.getCreatedAt());
                eVar.E(15, profileEntity.getUpdatedAt());
            }
        }, new j(vVar) { // from class: com.ar.music.app.data.db.ProfileDao_Impl.3
            @Override // androidx.room.A
            public String createQuery() {
                return "UPDATE `profiles` SET `id` = ?,`username` = ?,`displayName` = ?,`bio` = ?,`location` = ?,`avatarFile` = ?,`themeKey` = ?,`genresJson` = ?,`artistsJson` = ?,`isPrivate` = ?,`showListeningHistory` = ?,`showRecentlyPlayed` = ?,`showProfilePicture` = ?,`createdAt` = ?,`updatedAt` = ? WHERE `id` = ?";
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: bind(Ly1/e;Ljava/lang/Object;)V */
            @Override // androidx.room.j
            public void bind(e eVar, ProfileEntity profileEntity) {
                eVar.h(1, profileEntity.getId());
                eVar.h(2, profileEntity.getUsername());
                eVar.h(3, profileEntity.getDisplayName());
                eVar.h(4, profileEntity.getBio());
                eVar.h(5, profileEntity.getLocation());
                if (profileEntity.getAvatarFile() == null) {
                    eVar.s(6);
                } else {
                    eVar.h(6, profileEntity.getAvatarFile());
                }
                eVar.h(7, profileEntity.getThemeKey());
                eVar.h(8, profileEntity.getGenresJson());
                eVar.h(9, profileEntity.getArtistsJson());
                eVar.E(10, profileEntity.isPrivate() ? 1L : 0L);
                eVar.E(11, profileEntity.getShowListeningHistory() ? 1L : 0L);
                eVar.E(12, profileEntity.getShowRecentlyPlayed() ? 1L : 0L);
                eVar.E(13, profileEntity.getShowProfilePicture() ? 1L : 0L);
                eVar.E(14, profileEntity.getCreatedAt());
                eVar.E(15, profileEntity.getUpdatedAt());
                eVar.h(16, profileEntity.getId());
            }
        });
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.ar.music.app.data.db.ProfileDao
    public Object delete(final String str, d dVar) {
        return h.b(this.__db, new Callable<y>() { // from class: com.ar.music.app.data.db.ProfileDao_Impl.4
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: call()Ljava/lang/Object; */
            @Override // java.util.concurrent.Callable
            public y call() {
                e eVarAcquire = ProfileDao_Impl.this.__preparedStmtOfDelete.acquire();
                eVarAcquire.h(1, str);
                try {
                    ProfileDao_Impl.this.__db.beginTransaction();
                    try {
                        eVarAcquire.o();
                        ProfileDao_Impl.this.__db.setTransactionSuccessful();
                        y yVar = y.f10150a;
                        ProfileDao_Impl.this.__db.endTransaction();
                        ProfileDao_Impl.this.__preparedStmtOfDelete.release(eVarAcquire);
                        return yVar;
                    } catch (Throwable th) {
                        ProfileDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ProfileDao_Impl.this.__preparedStmtOfDelete.release(eVarAcquire);
                    throw th2;
                }
            }
        }, dVar);
    }

    @Override // com.ar.music.app.data.db.ProfileDao
    public Object findById(String str, d dVar) {
        final androidx.room.y yVarB = androidx.room.y.b(1, "SELECT * FROM profiles WHERE id = ?");
        yVarB.h(1, str);
        return h.a(this.__db, new CancellationSignal(), new Callable<ProfileEntity>() { // from class: com.ar.music.app.data.db.ProfileDao_Impl.7
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: call()Ljava/lang/Object; */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public ProfileEntity call() throws Throwable {
                AnonymousClass7 anonymousClass7 = this;
                Cursor cursorN = AbstractC0551d.n(ProfileDao_Impl.this.__db, yVarB);
                try {
                    int iJ = b.j(cursorN, TtmlNode.ATTR_ID);
                    int iJ2 = b.j(cursorN, "username");
                    int iJ3 = b.j(cursorN, "displayName");
                    int iJ4 = b.j(cursorN, "bio");
                    int iJ5 = b.j(cursorN, "location");
                    int iJ6 = b.j(cursorN, "avatarFile");
                    int iJ7 = b.j(cursorN, "themeKey");
                    int iJ8 = b.j(cursorN, "genresJson");
                    int iJ9 = b.j(cursorN, "artistsJson");
                    int iJ10 = b.j(cursorN, "isPrivate");
                    int iJ11 = b.j(cursorN, "showListeningHistory");
                    int iJ12 = b.j(cursorN, "showRecentlyPlayed");
                    int iJ13 = b.j(cursorN, "showProfilePicture");
                    int iJ14 = b.j(cursorN, "createdAt");
                    try {
                        int iJ15 = b.j(cursorN, "updatedAt");
                        ProfileEntity profileEntity = null;
                        if (cursorN.moveToFirst()) {
                            profileEntity = new ProfileEntity(cursorN.getString(iJ), cursorN.getString(iJ2), cursorN.getString(iJ3), cursorN.getString(iJ4), cursorN.getString(iJ5), cursorN.isNull(iJ6) ? null : cursorN.getString(iJ6), cursorN.getString(iJ7), cursorN.getString(iJ8), cursorN.getString(iJ9), cursorN.getInt(iJ10) != 0, cursorN.getInt(iJ11) != 0, cursorN.getInt(iJ12) != 0, cursorN.getInt(iJ13) != 0, cursorN.getLong(iJ14), cursorN.getLong(iJ15));
                        }
                        cursorN.close();
                        yVarB.c();
                        return profileEntity;
                    } catch (Throwable th) {
                        th = th;
                        anonymousClass7 = this;
                        cursorN.close();
                        yVarB.c();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }, dVar);
    }

    @Override // com.ar.music.app.data.db.ProfileDao
    public Object findByUsername(String str, d dVar) {
        final androidx.room.y yVarB = androidx.room.y.b(1, "SELECT * FROM profiles WHERE username = ? LIMIT 1");
        yVarB.h(1, str);
        return h.a(this.__db, new CancellationSignal(), new Callable<ProfileEntity>() { // from class: com.ar.music.app.data.db.ProfileDao_Impl.8
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: call()Ljava/lang/Object; */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public ProfileEntity call() throws Throwable {
                AnonymousClass8 anonymousClass8 = this;
                Cursor cursorN = AbstractC0551d.n(ProfileDao_Impl.this.__db, yVarB);
                try {
                    int iJ = b.j(cursorN, TtmlNode.ATTR_ID);
                    int iJ2 = b.j(cursorN, "username");
                    int iJ3 = b.j(cursorN, "displayName");
                    int iJ4 = b.j(cursorN, "bio");
                    int iJ5 = b.j(cursorN, "location");
                    int iJ6 = b.j(cursorN, "avatarFile");
                    int iJ7 = b.j(cursorN, "themeKey");
                    int iJ8 = b.j(cursorN, "genresJson");
                    int iJ9 = b.j(cursorN, "artistsJson");
                    int iJ10 = b.j(cursorN, "isPrivate");
                    int iJ11 = b.j(cursorN, "showListeningHistory");
                    int iJ12 = b.j(cursorN, "showRecentlyPlayed");
                    int iJ13 = b.j(cursorN, "showProfilePicture");
                    int iJ14 = b.j(cursorN, "createdAt");
                    try {
                        int iJ15 = b.j(cursorN, "updatedAt");
                        ProfileEntity profileEntity = null;
                        if (cursorN.moveToFirst()) {
                            profileEntity = new ProfileEntity(cursorN.getString(iJ), cursorN.getString(iJ2), cursorN.getString(iJ3), cursorN.getString(iJ4), cursorN.getString(iJ5), cursorN.isNull(iJ6) ? null : cursorN.getString(iJ6), cursorN.getString(iJ7), cursorN.getString(iJ8), cursorN.getString(iJ9), cursorN.getInt(iJ10) != 0, cursorN.getInt(iJ11) != 0, cursorN.getInt(iJ12) != 0, cursorN.getInt(iJ13) != 0, cursorN.getLong(iJ14), cursorN.getLong(iJ15));
                        }
                        cursorN.close();
                        yVarB.c();
                        return profileEntity;
                    } catch (Throwable th) {
                        th = th;
                        anonymousClass8 = this;
                        cursorN.close();
                        yVarB.c();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }, dVar);
    }

    @Override // com.ar.music.app.data.db.ProfileDao
    public InterfaceC0192f observeAll() {
        final androidx.room.y yVarB = androidx.room.y.b(0, "SELECT * FROM profiles ORDER BY createdAt ASC");
        return new G(new androidx.room.e(this.__db, new String[]{"profiles"}, new Callable<List<ProfileEntity>>() { // from class: com.ar.music.app.data.db.ProfileDao_Impl.6
            public void finalize() {
                yVarB.c();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: call()Ljava/lang/Object; */
            @Override // java.util.concurrent.Callable
            public List<ProfileEntity> call() {
                Cursor cursorN = AbstractC0551d.n(ProfileDao_Impl.this.__db, yVarB);
                try {
                    int iJ = b.j(cursorN, TtmlNode.ATTR_ID);
                    int iJ2 = b.j(cursorN, "username");
                    int iJ3 = b.j(cursorN, "displayName");
                    int iJ4 = b.j(cursorN, "bio");
                    int iJ5 = b.j(cursorN, "location");
                    int iJ6 = b.j(cursorN, "avatarFile");
                    int iJ7 = b.j(cursorN, "themeKey");
                    int iJ8 = b.j(cursorN, "genresJson");
                    int iJ9 = b.j(cursorN, "artistsJson");
                    int iJ10 = b.j(cursorN, "isPrivate");
                    int iJ11 = b.j(cursorN, "showListeningHistory");
                    int iJ12 = b.j(cursorN, "showRecentlyPlayed");
                    int iJ13 = b.j(cursorN, "showProfilePicture");
                    int iJ14 = b.j(cursorN, "createdAt");
                    int iJ15 = b.j(cursorN, "updatedAt");
                    int i4 = iJ14;
                    ArrayList arrayList = new ArrayList(cursorN.getCount());
                    while (cursorN.moveToNext()) {
                        String string = cursorN.getString(iJ);
                        int i5 = i4;
                        int i6 = iJ;
                        int i7 = iJ15;
                        iJ15 = i7;
                        arrayList.add(new ProfileEntity(string, cursorN.getString(iJ2), cursorN.getString(iJ3), cursorN.getString(iJ4), cursorN.getString(iJ5), cursorN.isNull(iJ6) ? null : cursorN.getString(iJ6), cursorN.getString(iJ7), cursorN.getString(iJ8), cursorN.getString(iJ9), cursorN.getInt(iJ10) != 0, cursorN.getInt(iJ11) != 0, cursorN.getInt(iJ12) != 0, cursorN.getInt(iJ13) != 0, cursorN.getLong(i5), cursorN.getLong(i7)));
                        iJ = i6;
                        i4 = i5;
                    }
                    return arrayList;
                } finally {
                    cursorN.close();
                }
            }
        }, null));
    }

    @Override // com.ar.music.app.data.db.ProfileDao
    public Object upsert(final ProfileEntity profileEntity, d dVar) {
        return h.b(this.__db, new Callable<y>() { // from class: com.ar.music.app.data.db.ProfileDao_Impl.5
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: call()Ljava/lang/Object; */
            @Override // java.util.concurrent.Callable
            public y call() {
                ProfileDao_Impl.this.__db.beginTransaction();
                try {
                    ProfileDao_Impl.this.__upsertionAdapterOfProfileEntity.b(profileEntity);
                    ProfileDao_Impl.this.__db.setTransactionSuccessful();
                    return y.f10150a;
                } finally {
                    ProfileDao_Impl.this.__db.endTransaction();
                }
            }
        }, dVar);
    }
}
