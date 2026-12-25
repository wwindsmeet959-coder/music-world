package com.ar.music.app.data.db;

import C.C0028l;
import E2.l;
import T.x;
import android.content.Context;
import android.database.Cursor;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.room.i;
import androidx.room.r;
import androidx.room.v;
import androidx.room.w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import p016e1.f;
import p085w1.e;
import p092y1.a;
import p092y1.b;
import p096z1.g;

/* JADX INFO: loaded from: classes.dex */
public final class ArDatabase_Impl extends ArDatabase {
    private volatile DownloadDao _downloadDao;
    private volatile PlaylistDao _playlistDao;
    private volatile ProfileDao _profileDao;
    private volatile TrackDao _trackDao;

    @Override // androidx.room.v
    public void clearAllTables() {
        super.assertNotMainThread();
        a aVarB = ((g) super.getOpenHelper()).b();
        try {
            super.beginTransaction();
            aVarB.g("DELETE FROM `tracks`");
            aVarB.g("DELETE FROM `user_playlists`");
            aVarB.g("DELETE FROM `downloads`");
            aVarB.g("DELETE FROM `profiles`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            aVarB.N("PRAGMA wal_checkpoint(FULL)").close();
            if (!aVarB.y()) {
                aVarB.g("VACUUM");
            }
        }
    }

    @Override // androidx.room.v
    public r createInvalidationTracker() {
        return new r(this, new HashMap(0), new HashMap(0), "tracks", "user_playlists", "downloads", "profiles");
    }

    @Override // androidx.room.v
    public b createOpenHelper(i iVar) {
        C0028l c0028l = new C0028l(iVar, new w(2) { // from class: com.ar.music.app.data.db.ArDatabase_Impl.1
            @Override // androidx.room.w
            public void createAllTables(a aVar) {
                aVar.g("CREATE TABLE IF NOT EXISTS `tracks` (`id` TEXT NOT NULL, `videoId` TEXT, `title` TEXT NOT NULL, `artistsJson` TEXT NOT NULL, `artistLine` TEXT NOT NULL, `albumTitle` TEXT NOT NULL, `durationSec` INTEGER NOT NULL, `artworkUrl` TEXT, `plays` TEXT, `explicit` INTEGER NOT NULL, `mood` TEXT NOT NULL, `providerId` TEXT NOT NULL, `paletteKey` TEXT NOT NULL, `artStyle` TEXT NOT NULL, `isDemo` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                aVar.g("CREATE TABLE IF NOT EXISTS `user_playlists` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `description` TEXT NOT NULL, `trackIdsJson` TEXT NOT NULL, `paletteKey` TEXT NOT NULL, `artStyle` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                aVar.g("CREATE TABLE IF NOT EXISTS `downloads` (`trackId` TEXT NOT NULL, `videoId` TEXT NOT NULL, `title` TEXT NOT NULL, `artist` TEXT NOT NULL, `filePath` TEXT NOT NULL, `mimeType` TEXT, `quality` TEXT, `sizeBytes` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, PRIMARY KEY(`trackId`))");
                aVar.g("CREATE TABLE IF NOT EXISTS `profiles` (`id` TEXT NOT NULL, `username` TEXT NOT NULL, `displayName` TEXT NOT NULL, `bio` TEXT NOT NULL, `location` TEXT NOT NULL, `avatarFile` TEXT, `themeKey` TEXT NOT NULL, `genresJson` TEXT NOT NULL, `artistsJson` TEXT NOT NULL, `isPrivate` INTEGER NOT NULL, `showListeningHistory` INTEGER NOT NULL, `showRecentlyPlayed` INTEGER NOT NULL, `showProfilePicture` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                aVar.g("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                aVar.g("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '66c6fe135a212413b7c2aa3b0425baa8')");
            }

            @Override // androidx.room.w
            public void dropAllTables(a aVar) {
                aVar.g("DROP TABLE IF EXISTS `tracks`");
                aVar.g("DROP TABLE IF EXISTS `user_playlists`");
                aVar.g("DROP TABLE IF EXISTS `downloads`");
                aVar.g("DROP TABLE IF EXISTS `profiles`");
                List list = ((v) ArDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    if (it.hasNext()) {
                        it.next().getClass();
                        throw new ClassCastException();
                    }
                }
            }

            @Override // androidx.room.w
            public void onCreate(a aVar) {
                List list = ((v) ArDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    if (it.hasNext()) {
                        it.next().getClass();
                        throw new ClassCastException();
                    }
                }
            }

            @Override // androidx.room.w
            public void onOpen(a aVar) {
                ((v) ArDatabase_Impl.this).mDatabase = aVar;
                ArDatabase_Impl.this.internalInitInvalidationTracker(aVar);
                List list = ((v) ArDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    if (it.hasNext()) {
                        it.next().getClass();
                        throw new ClassCastException();
                    }
                }
            }

            @Override // androidx.room.w
            public void onPostMigrate(a aVar) {
            }

            @Override // androidx.room.w
            public void onPreMigrate(a aVar) {
                l.e("db", aVar);
                p071s2.b bVar = new p071s2.b(10);
                Cursor cursorN = aVar.N("SELECT name FROM sqlite_master WHERE type = 'trigger'");
                while (cursorN.moveToNext()) {
                    try {
                        bVar.add(cursorN.getString(0));
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            android.support.v4.media.session.b.C(cursorN, th);
                            throw th2;
                        }
                    }
                }
                android.support.v4.media.session.b.C(cursorN, null);
                ListIterator listIterator = f.f(bVar).listIterator(0);
                while (true) {
                    x xVar = (x) listIterator;
                    if (!xVar.hasNext()) {
                        return;
                    }
                    String str = (String) xVar.next();
                    l.d("triggerName", str);
                    if (N2.v.s0(str, false, "room_fts_content_sync_")) {
                        aVar.g("DROP TRIGGER IF EXISTS ".concat(str));
                    }
                }
            }

            @Override // androidx.room.w
            public androidx.room.x onValidateSchema(a aVar) {
                HashMap map = new HashMap(15);
                map.put(TtmlNode.ATTR_ID, new p085w1.a(1, TtmlNode.ATTR_ID, "TEXT", null, true, 1));
                map.put("videoId", new p085w1.a(0, "videoId", "TEXT", null, false, 1));
                map.put("title", new p085w1.a(0, "title", "TEXT", null, true, 1));
                map.put("artistsJson", new p085w1.a(0, "artistsJson", "TEXT", null, true, 1));
                map.put("artistLine", new p085w1.a(0, "artistLine", "TEXT", null, true, 1));
                map.put("albumTitle", new p085w1.a(0, "albumTitle", "TEXT", null, true, 1));
                map.put("durationSec", new p085w1.a(0, "durationSec", "INTEGER", null, true, 1));
                map.put("artworkUrl", new p085w1.a(0, "artworkUrl", "TEXT", null, false, 1));
                map.put("plays", new p085w1.a(0, "plays", "TEXT", null, false, 1));
                map.put("explicit", new p085w1.a(0, "explicit", "INTEGER", null, true, 1));
                map.put("mood", new p085w1.a(0, "mood", "TEXT", null, true, 1));
                map.put("providerId", new p085w1.a(0, "providerId", "TEXT", null, true, 1));
                map.put("paletteKey", new p085w1.a(0, "paletteKey", "TEXT", null, true, 1));
                map.put("artStyle", new p085w1.a(0, "artStyle", "TEXT", null, true, 1));
                map.put("isDemo", new p085w1.a(0, "isDemo", "INTEGER", null, true, 1));
                e eVar = new e("tracks", map, new HashSet(0), new HashSet(0));
                e eVarA = e.a(aVar, "tracks");
                if (!eVar.equals(eVarA)) {
                    return new androidx.room.x("tracks(com.ar.music.app.data.db.TrackEntity).\n Expected:\n" + eVar + "\n Found:\n" + eVarA, false);
                }
                HashMap map2 = new HashMap(7);
                map2.put(TtmlNode.ATTR_ID, new p085w1.a(1, TtmlNode.ATTR_ID, "TEXT", null, true, 1));
                map2.put("name", new p085w1.a(0, "name", "TEXT", null, true, 1));
                map2.put("description", new p085w1.a(0, "description", "TEXT", null, true, 1));
                map2.put("trackIdsJson", new p085w1.a(0, "trackIdsJson", "TEXT", null, true, 1));
                map2.put("paletteKey", new p085w1.a(0, "paletteKey", "TEXT", null, true, 1));
                map2.put("artStyle", new p085w1.a(0, "artStyle", "TEXT", null, true, 1));
                map2.put("createdAt", new p085w1.a(0, "createdAt", "INTEGER", null, true, 1));
                e eVar2 = new e("user_playlists", map2, new HashSet(0), new HashSet(0));
                e eVarA2 = e.a(aVar, "user_playlists");
                if (!eVar2.equals(eVarA2)) {
                    return new androidx.room.x("user_playlists(com.ar.music.app.data.db.PlaylistEntity).\n Expected:\n" + eVar2 + "\n Found:\n" + eVarA2, false);
                }
                HashMap map3 = new HashMap(9);
                map3.put("trackId", new p085w1.a(1, "trackId", "TEXT", null, true, 1));
                map3.put("videoId", new p085w1.a(0, "videoId", "TEXT", null, true, 1));
                map3.put("title", new p085w1.a(0, "title", "TEXT", null, true, 1));
                map3.put("artist", new p085w1.a(0, "artist", "TEXT", null, true, 1));
                map3.put("filePath", new p085w1.a(0, "filePath", "TEXT", null, true, 1));
                map3.put("mimeType", new p085w1.a(0, "mimeType", "TEXT", null, false, 1));
                map3.put("quality", new p085w1.a(0, "quality", "TEXT", null, false, 1));
                map3.put("sizeBytes", new p085w1.a(0, "sizeBytes", "INTEGER", null, true, 1));
                map3.put("createdAt", new p085w1.a(0, "createdAt", "INTEGER", null, true, 1));
                e eVar3 = new e("downloads", map3, new HashSet(0), new HashSet(0));
                e eVarA3 = e.a(aVar, "downloads");
                if (!eVar3.equals(eVarA3)) {
                    return new androidx.room.x("downloads(com.ar.music.app.data.db.DownloadEntity).\n Expected:\n" + eVar3 + "\n Found:\n" + eVarA3, false);
                }
                HashMap map4 = new HashMap(15);
                map4.put(TtmlNode.ATTR_ID, new p085w1.a(1, TtmlNode.ATTR_ID, "TEXT", null, true, 1));
                map4.put("username", new p085w1.a(0, "username", "TEXT", null, true, 1));
                map4.put("displayName", new p085w1.a(0, "displayName", "TEXT", null, true, 1));
                map4.put("bio", new p085w1.a(0, "bio", "TEXT", null, true, 1));
                map4.put("location", new p085w1.a(0, "location", "TEXT", null, true, 1));
                map4.put("avatarFile", new p085w1.a(0, "avatarFile", "TEXT", null, false, 1));
                map4.put("themeKey", new p085w1.a(0, "themeKey", "TEXT", null, true, 1));
                map4.put("genresJson", new p085w1.a(0, "genresJson", "TEXT", null, true, 1));
                map4.put("artistsJson", new p085w1.a(0, "artistsJson", "TEXT", null, true, 1));
                map4.put("isPrivate", new p085w1.a(0, "isPrivate", "INTEGER", null, true, 1));
                map4.put("showListeningHistory", new p085w1.a(0, "showListeningHistory", "INTEGER", null, true, 1));
                map4.put("showRecentlyPlayed", new p085w1.a(0, "showRecentlyPlayed", "INTEGER", null, true, 1));
                map4.put("showProfilePicture", new p085w1.a(0, "showProfilePicture", "INTEGER", null, true, 1));
                map4.put("createdAt", new p085w1.a(0, "createdAt", "INTEGER", null, true, 1));
                map4.put("updatedAt", new p085w1.a(0, "updatedAt", "INTEGER", null, true, 1));
                e eVar4 = new e("profiles", map4, new HashSet(0), new HashSet(0));
                e eVarA4 = e.a(aVar, "profiles");
                if (eVar4.equals(eVarA4)) {
                    return new androidx.room.x(null, true);
                }
                return new androidx.room.x("profiles(com.ar.music.app.data.db.ProfileEntity).\n Expected:\n" + eVar4 + "\n Found:\n" + eVarA4, false);
            }
        });
        Context context = iVar.f7006a;
        l.e("context", context);
        return new g(context, ArDatabase.NAME, c0028l);
    }

    @Override // com.ar.music.app.data.db.ArDatabase
    public DownloadDao downloadDao() {
        DownloadDao downloadDao;
        if (this._downloadDao != null) {
            return this._downloadDao;
        }
        synchronized (this) {
            try {
                if (this._downloadDao == null) {
                    this._downloadDao = new DownloadDao_Impl(this);
                }
                downloadDao = this._downloadDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return downloadDao;
    }

    @Override // androidx.room.v
    public List<p082v1.a> getAutoMigrations(Map<Class<Object>, Object> map) {
        return new ArrayList();
    }

    @Override // androidx.room.v
    public Set<Class<Object>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.v
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(TrackDao.class, TrackDao_Impl.getRequiredConverters());
        map.put(PlaylistDao.class, PlaylistDao_Impl.getRequiredConverters());
        map.put(DownloadDao.class, DownloadDao_Impl.getRequiredConverters());
        map.put(ProfileDao.class, ProfileDao_Impl.getRequiredConverters());
        return map;
    }

    @Override // com.ar.music.app.data.db.ArDatabase
    public PlaylistDao playlistDao() {
        PlaylistDao playlistDao;
        if (this._playlistDao != null) {
            return this._playlistDao;
        }
        synchronized (this) {
            try {
                if (this._playlistDao == null) {
                    this._playlistDao = new PlaylistDao_Impl(this);
                }
                playlistDao = this._playlistDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return playlistDao;
    }

    @Override // com.ar.music.app.data.db.ArDatabase
    public ProfileDao profileDao() {
        ProfileDao profileDao;
        if (this._profileDao != null) {
            return this._profileDao;
        }
        synchronized (this) {
            try {
                if (this._profileDao == null) {
                    this._profileDao = new ProfileDao_Impl(this);
                }
                profileDao = this._profileDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return profileDao;
    }

    @Override // com.ar.music.app.data.db.ArDatabase
    public TrackDao trackDao() {
        TrackDao trackDao;
        if (this._trackDao != null) {
            return this._trackDao;
        }
        synchronized (this) {
            try {
                if (this._trackDao == null) {
                    this._trackDao = new TrackDao_Impl(this);
                }
                trackDao = this._trackDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return trackDao;
    }
}
