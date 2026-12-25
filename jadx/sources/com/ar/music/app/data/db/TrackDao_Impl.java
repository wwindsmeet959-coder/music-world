package com.ar.music.app.data.db;

import A.G;
import T2.InterfaceC0192f;
import android.database.Cursor;
import android.database.sqlite.SQLiteConstraintException;
import android.os.CancellationSignal;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.room.h;
import androidx.room.j;
import androidx.room.k;
import androidx.room.l;
import androidx.room.v;
import androidx.room.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import p013d1.AbstractC0551d;
import p013d1.r;
import p018f.b;
import p079u2.d;
import p092y1.e;

/* JADX INFO: loaded from: classes.dex */
public final class TrackDao_Impl implements TrackDao {
    private final v __db;
    private final l __upsertionAdapterOfTrackEntity;

    public TrackDao_Impl(v vVar) {
        this.__db = vVar;
        this.__upsertionAdapterOfTrackEntity = new l(new k(vVar) { // from class: com.ar.music.app.data.db.TrackDao_Impl.1
            @Override // androidx.room.A
            public String createQuery() {
                return "INSERT INTO `tracks` (`id`,`videoId`,`title`,`artistsJson`,`artistLine`,`albumTitle`,`durationSec`,`artworkUrl`,`plays`,`explicit`,`mood`,`providerId`,`paletteKey`,`artStyle`,`isDemo`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: bind(Ly1/e;Ljava/lang/Object;)V */
            @Override // androidx.room.k
            public void bind(e eVar, TrackEntity trackEntity) {
                eVar.h(1, trackEntity.getId());
                if (trackEntity.getVideoId() == null) {
                    eVar.s(2);
                } else {
                    eVar.h(2, trackEntity.getVideoId());
                }
                eVar.h(3, trackEntity.getTitle());
                eVar.h(4, trackEntity.getArtistsJson());
                eVar.h(5, trackEntity.getArtistLine());
                eVar.h(6, trackEntity.getAlbumTitle());
                eVar.E(7, trackEntity.getDurationSec());
                if (trackEntity.getArtworkUrl() == null) {
                    eVar.s(8);
                } else {
                    eVar.h(8, trackEntity.getArtworkUrl());
                }
                if (trackEntity.getPlays() == null) {
                    eVar.s(9);
                } else {
                    eVar.h(9, trackEntity.getPlays());
                }
                eVar.E(10, trackEntity.getExplicit() ? 1L : 0L);
                eVar.h(11, trackEntity.getMood());
                eVar.h(12, trackEntity.getProviderId());
                eVar.h(13, trackEntity.getPaletteKey());
                eVar.h(14, trackEntity.getArtStyle());
                eVar.E(15, trackEntity.isDemo() ? 1L : 0L);
            }
        }, new j(vVar) { // from class: com.ar.music.app.data.db.TrackDao_Impl.2
            @Override // androidx.room.A
            public String createQuery() {
                return "UPDATE `tracks` SET `id` = ?,`videoId` = ?,`title` = ?,`artistsJson` = ?,`artistLine` = ?,`albumTitle` = ?,`durationSec` = ?,`artworkUrl` = ?,`plays` = ?,`explicit` = ?,`mood` = ?,`providerId` = ?,`paletteKey` = ?,`artStyle` = ?,`isDemo` = ? WHERE `id` = ?";
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: bind(Ly1/e;Ljava/lang/Object;)V */
            @Override // androidx.room.j
            public void bind(e eVar, TrackEntity trackEntity) {
                eVar.h(1, trackEntity.getId());
                if (trackEntity.getVideoId() == null) {
                    eVar.s(2);
                } else {
                    eVar.h(2, trackEntity.getVideoId());
                }
                eVar.h(3, trackEntity.getTitle());
                eVar.h(4, trackEntity.getArtistsJson());
                eVar.h(5, trackEntity.getArtistLine());
                eVar.h(6, trackEntity.getAlbumTitle());
                eVar.E(7, trackEntity.getDurationSec());
                if (trackEntity.getArtworkUrl() == null) {
                    eVar.s(8);
                } else {
                    eVar.h(8, trackEntity.getArtworkUrl());
                }
                if (trackEntity.getPlays() == null) {
                    eVar.s(9);
                } else {
                    eVar.h(9, trackEntity.getPlays());
                }
                eVar.E(10, trackEntity.getExplicit() ? 1L : 0L);
                eVar.h(11, trackEntity.getMood());
                eVar.h(12, trackEntity.getProviderId());
                eVar.h(13, trackEntity.getPaletteKey());
                eVar.h(14, trackEntity.getArtStyle());
                eVar.E(15, trackEntity.isDemo() ? 1L : 0L);
                eVar.h(16, trackEntity.getId());
            }
        });
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.ar.music.app.data.db.TrackDao
    public Object byIds(List<String> list, d dVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM tracks WHERE id IN (");
        int size = list.size();
        r.b(size, sb);
        sb.append(")");
        final y yVarB = y.b(size, sb.toString());
        Iterator<String> it = list.iterator();
        int i4 = 1;
        while (it.hasNext()) {
            yVarB.h(i4, it.next());
            i4++;
        }
        return h.a(this.__db, new CancellationSignal(), new Callable<List<TrackEntity>>() { // from class: com.ar.music.app.data.db.TrackDao_Impl.6
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: call()Ljava/lang/Object; */
            @Override // java.util.concurrent.Callable
            public List<TrackEntity> call() throws Throwable {
                AnonymousClass6 anonymousClass6;
                Cursor cursorN = AbstractC0551d.n(TrackDao_Impl.this.__db, yVarB);
                try {
                    int iJ = b.j(cursorN, TtmlNode.ATTR_ID);
                    int iJ2 = b.j(cursorN, "videoId");
                    int iJ3 = b.j(cursorN, "title");
                    int iJ4 = b.j(cursorN, "artistsJson");
                    int iJ5 = b.j(cursorN, "artistLine");
                    int iJ6 = b.j(cursorN, "albumTitle");
                    int iJ7 = b.j(cursorN, "durationSec");
                    int iJ8 = b.j(cursorN, "artworkUrl");
                    int iJ9 = b.j(cursorN, "plays");
                    int iJ10 = b.j(cursorN, "explicit");
                    int iJ11 = b.j(cursorN, "mood");
                    int iJ12 = b.j(cursorN, "providerId");
                    int iJ13 = b.j(cursorN, "paletteKey");
                    int iJ14 = b.j(cursorN, "artStyle");
                    try {
                        int iJ15 = b.j(cursorN, "isDemo");
                        int i5 = iJ14;
                        ArrayList arrayList = new ArrayList(cursorN.getCount());
                        while (cursorN.moveToNext()) {
                            String string = cursorN.getString(iJ);
                            String string2 = cursorN.isNull(iJ2) ? null : cursorN.getString(iJ2);
                            String string3 = cursorN.getString(iJ3);
                            String string4 = cursorN.getString(iJ4);
                            String string5 = cursorN.getString(iJ5);
                            String string6 = cursorN.getString(iJ6);
                            int i6 = cursorN.getInt(iJ7);
                            String string7 = cursorN.isNull(iJ8) ? null : cursorN.getString(iJ8);
                            String string8 = cursorN.isNull(iJ9) ? null : cursorN.getString(iJ9);
                            boolean z3 = cursorN.getInt(iJ10) != 0;
                            String string9 = cursorN.getString(iJ11);
                            String string10 = cursorN.getString(iJ12);
                            String string11 = cursorN.getString(iJ13);
                            int i7 = iJ;
                            int i8 = i5;
                            String string12 = cursorN.getString(i8);
                            i5 = i8;
                            iJ15 = iJ15;
                            arrayList.add(new TrackEntity(string, string2, string3, string4, string5, string6, i6, string7, string8, z3, string9, string10, string11, string12, cursorN.getInt(iJ15) != 0));
                            iJ = i7;
                        }
                        cursorN.close();
                        yVarB.c();
                        return arrayList;
                    } catch (Throwable th) {
                        th = th;
                        anonymousClass6 = this;
                        cursorN.close();
                        yVarB.c();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    anonymousClass6 = this;
                }
            }
        }, dVar);
    }

    @Override // com.ar.music.app.data.db.TrackDao
    public Object count(d dVar) {
        final y yVarB = y.b(0, "SELECT COUNT(*) FROM tracks");
        return h.a(this.__db, new CancellationSignal(), new Callable<Integer>() { // from class: com.ar.music.app.data.db.TrackDao_Impl.7
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: call()Ljava/lang/Object; */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() {
                Cursor cursorN = AbstractC0551d.n(TrackDao_Impl.this.__db, yVarB);
                try {
                    return cursorN.moveToFirst() ? Integer.valueOf(cursorN.getInt(0)) : 0;
                } finally {
                    cursorN.close();
                    yVarB.c();
                }
            }
        }, dVar);
    }

    @Override // com.ar.music.app.data.db.TrackDao
    public InterfaceC0192f observeAll() {
        final y yVarB = y.b(0, "SELECT * FROM tracks");
        return new G(new androidx.room.e(this.__db, new String[]{"tracks"}, new Callable<List<TrackEntity>>() { // from class: com.ar.music.app.data.db.TrackDao_Impl.5
            public void finalize() {
                yVarB.c();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: call()Ljava/lang/Object; */
            @Override // java.util.concurrent.Callable
            public List<TrackEntity> call() {
                Cursor cursorN = AbstractC0551d.n(TrackDao_Impl.this.__db, yVarB);
                try {
                    int iJ = b.j(cursorN, TtmlNode.ATTR_ID);
                    int iJ2 = b.j(cursorN, "videoId");
                    int iJ3 = b.j(cursorN, "title");
                    int iJ4 = b.j(cursorN, "artistsJson");
                    int iJ5 = b.j(cursorN, "artistLine");
                    int iJ6 = b.j(cursorN, "albumTitle");
                    int iJ7 = b.j(cursorN, "durationSec");
                    int iJ8 = b.j(cursorN, "artworkUrl");
                    int iJ9 = b.j(cursorN, "plays");
                    int iJ10 = b.j(cursorN, "explicit");
                    int iJ11 = b.j(cursorN, "mood");
                    int iJ12 = b.j(cursorN, "providerId");
                    int iJ13 = b.j(cursorN, "paletteKey");
                    int iJ14 = b.j(cursorN, "artStyle");
                    int iJ15 = b.j(cursorN, "isDemo");
                    int i4 = iJ14;
                    ArrayList arrayList = new ArrayList(cursorN.getCount());
                    while (cursorN.moveToNext()) {
                        String string = cursorN.getString(iJ);
                        String string2 = cursorN.isNull(iJ2) ? null : cursorN.getString(iJ2);
                        String string3 = cursorN.getString(iJ3);
                        String string4 = cursorN.getString(iJ4);
                        String string5 = cursorN.getString(iJ5);
                        String string6 = cursorN.getString(iJ6);
                        int i5 = cursorN.getInt(iJ7);
                        String string7 = cursorN.isNull(iJ8) ? null : cursorN.getString(iJ8);
                        String string8 = cursorN.isNull(iJ9) ? null : cursorN.getString(iJ9);
                        boolean z3 = cursorN.getInt(iJ10) != 0;
                        String string9 = cursorN.getString(iJ11);
                        String string10 = cursorN.getString(iJ12);
                        String string11 = cursorN.getString(iJ13);
                        int i6 = iJ;
                        int i7 = i4;
                        String string12 = cursorN.getString(i7);
                        i4 = i7;
                        iJ15 = iJ15;
                        arrayList.add(new TrackEntity(string, string2, string3, string4, string5, string6, i5, string7, string8, z3, string9, string10, string11, string12, cursorN.getInt(iJ15) != 0));
                        iJ = i6;
                    }
                    return arrayList;
                } finally {
                    cursorN.close();
                }
            }
        }, null));
    }

    @Override // com.ar.music.app.data.db.TrackDao
    public Object prune(final List<String> list, d dVar) {
        return h.b(this.__db, new Callable<p064q2.y>() { // from class: com.ar.music.app.data.db.TrackDao_Impl.8
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Method merged with bridge method: call()Ljava/lang/Object; */
            @Override // java.util.concurrent.Callable
            public p064q2.y call() {
                StringBuilder sb = new StringBuilder();
                sb.append("DELETE FROM tracks WHERE id NOT IN (");
                r.b(list.size(), sb);
                sb.append(") AND id NOT IN (SELECT trackId FROM downloads)");
                e eVarCompileStatement = TrackDao_Impl.this.__db.compileStatement(sb.toString());
                Iterator it = list.iterator();
                int i4 = 1;
                while (it.hasNext()) {
                    eVarCompileStatement.h(i4, (String) it.next());
                    i4++;
                }
                TrackDao_Impl.this.__db.beginTransaction();
                try {
                    eVarCompileStatement.o();
                    TrackDao_Impl.this.__db.setTransactionSuccessful();
                    return p064q2.y.f10150a;
                } finally {
                    TrackDao_Impl.this.__db.endTransaction();
                }
            }
        }, dVar);
    }

    @Override // com.ar.music.app.data.db.TrackDao
    public Object upsert(final TrackEntity trackEntity, d dVar) {
        return h.b(this.__db, new Callable<p064q2.y>() { // from class: com.ar.music.app.data.db.TrackDao_Impl.3
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: call()Ljava/lang/Object; */
            @Override // java.util.concurrent.Callable
            public p064q2.y call() {
                TrackDao_Impl.this.__db.beginTransaction();
                try {
                    TrackDao_Impl.this.__upsertionAdapterOfTrackEntity.b(trackEntity);
                    TrackDao_Impl.this.__db.setTransactionSuccessful();
                    return p064q2.y.f10150a;
                } finally {
                    TrackDao_Impl.this.__db.endTransaction();
                }
            }
        }, dVar);
    }

    @Override // com.ar.music.app.data.db.TrackDao
    public Object upsertAll(final List<TrackEntity> list, d dVar) {
        return h.b(this.__db, new Callable<p064q2.y>() { // from class: com.ar.music.app.data.db.TrackDao_Impl.4
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: call()Ljava/lang/Object; */
            @Override // java.util.concurrent.Callable
            public p064q2.y call() {
                TrackDao_Impl.this.__db.beginTransaction();
                try {
                    l lVar = TrackDao_Impl.this.__upsertionAdapterOfTrackEntity;
                    List list2 = list;
                    lVar.getClass();
                    E2.l.e("entities", list2);
                    for (Object obj : list2) {
                        try {
                            lVar.f7012a.insert(obj);
                        } catch (SQLiteConstraintException e4) {
                            l.a(e4);
                            lVar.f7013b.handle(obj);
                        }
                    }
                    TrackDao_Impl.this.__db.setTransactionSuccessful();
                    p064q2.y yVar = p064q2.y.f10150a;
                    TrackDao_Impl.this.__db.endTransaction();
                    return yVar;
                } catch (Throwable th) {
                    TrackDao_Impl.this.__db.endTransaction();
                    throw th;
                }
            }
        }, dVar);
    }
}
