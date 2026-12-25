package com.ar.music.app.data.db;

import A.G;
import T2.InterfaceC0192f;
import android.database.Cursor;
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
public final class PlaylistDao_Impl implements PlaylistDao {
    private final v __db;
    private final A __preparedStmtOfDelete;
    private final l __upsertionAdapterOfPlaylistEntity;

    public PlaylistDao_Impl(v vVar) {
        this.__db = vVar;
        this.__preparedStmtOfDelete = new A(vVar) { // from class: com.ar.music.app.data.db.PlaylistDao_Impl.1
            @Override // androidx.room.A
            public String createQuery() {
                return "DELETE FROM user_playlists WHERE id = ?";
            }
        };
        this.__upsertionAdapterOfPlaylistEntity = new l(new k(vVar) { // from class: com.ar.music.app.data.db.PlaylistDao_Impl.2
            @Override // androidx.room.A
            public String createQuery() {
                return "INSERT INTO `user_playlists` (`id`,`name`,`description`,`trackIdsJson`,`paletteKey`,`artStyle`,`createdAt`) VALUES (?,?,?,?,?,?,?)";
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: bind(Ly1/e;Ljava/lang/Object;)V */
            @Override // androidx.room.k
            public void bind(e eVar, PlaylistEntity playlistEntity) {
                eVar.h(1, playlistEntity.getId());
                eVar.h(2, playlistEntity.getName());
                eVar.h(3, playlistEntity.getDescription());
                eVar.h(4, playlistEntity.getTrackIdsJson());
                eVar.h(5, playlistEntity.getPaletteKey());
                eVar.h(6, playlistEntity.getArtStyle());
                eVar.E(7, playlistEntity.getCreatedAt());
            }
        }, new j(vVar) { // from class: com.ar.music.app.data.db.PlaylistDao_Impl.3
            @Override // androidx.room.A
            public String createQuery() {
                return "UPDATE `user_playlists` SET `id` = ?,`name` = ?,`description` = ?,`trackIdsJson` = ?,`paletteKey` = ?,`artStyle` = ?,`createdAt` = ? WHERE `id` = ?";
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: bind(Ly1/e;Ljava/lang/Object;)V */
            @Override // androidx.room.j
            public void bind(e eVar, PlaylistEntity playlistEntity) {
                eVar.h(1, playlistEntity.getId());
                eVar.h(2, playlistEntity.getName());
                eVar.h(3, playlistEntity.getDescription());
                eVar.h(4, playlistEntity.getTrackIdsJson());
                eVar.h(5, playlistEntity.getPaletteKey());
                eVar.h(6, playlistEntity.getArtStyle());
                eVar.E(7, playlistEntity.getCreatedAt());
                eVar.h(8, playlistEntity.getId());
            }
        });
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.ar.music.app.data.db.PlaylistDao
    public Object delete(final String str, d dVar) {
        return h.b(this.__db, new Callable<y>() { // from class: com.ar.music.app.data.db.PlaylistDao_Impl.4
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: call()Ljava/lang/Object; */
            @Override // java.util.concurrent.Callable
            public y call() {
                e eVarAcquire = PlaylistDao_Impl.this.__preparedStmtOfDelete.acquire();
                eVarAcquire.h(1, str);
                try {
                    PlaylistDao_Impl.this.__db.beginTransaction();
                    try {
                        eVarAcquire.o();
                        PlaylistDao_Impl.this.__db.setTransactionSuccessful();
                        y yVar = y.f10150a;
                        PlaylistDao_Impl.this.__db.endTransaction();
                        PlaylistDao_Impl.this.__preparedStmtOfDelete.release(eVarAcquire);
                        return yVar;
                    } catch (Throwable th) {
                        PlaylistDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    PlaylistDao_Impl.this.__preparedStmtOfDelete.release(eVarAcquire);
                    throw th2;
                }
            }
        }, dVar);
    }

    @Override // com.ar.music.app.data.db.PlaylistDao
    public InterfaceC0192f observeAll() {
        final androidx.room.y yVarB = androidx.room.y.b(0, "SELECT * FROM user_playlists ORDER BY createdAt DESC");
        return new G(new androidx.room.e(this.__db, new String[]{"user_playlists"}, new Callable<List<PlaylistEntity>>() { // from class: com.ar.music.app.data.db.PlaylistDao_Impl.6
            public void finalize() {
                yVarB.c();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: call()Ljava/lang/Object; */
            @Override // java.util.concurrent.Callable
            public List<PlaylistEntity> call() {
                Cursor cursorN = AbstractC0551d.n(PlaylistDao_Impl.this.__db, yVarB);
                try {
                    int iJ = b.j(cursorN, TtmlNode.ATTR_ID);
                    int iJ2 = b.j(cursorN, "name");
                    int iJ3 = b.j(cursorN, "description");
                    int iJ4 = b.j(cursorN, "trackIdsJson");
                    int iJ5 = b.j(cursorN, "paletteKey");
                    int iJ6 = b.j(cursorN, "artStyle");
                    int iJ7 = b.j(cursorN, "createdAt");
                    ArrayList arrayList = new ArrayList(cursorN.getCount());
                    while (cursorN.moveToNext()) {
                        arrayList.add(new PlaylistEntity(cursorN.getString(iJ), cursorN.getString(iJ2), cursorN.getString(iJ3), cursorN.getString(iJ4), cursorN.getString(iJ5), cursorN.getString(iJ6), cursorN.getLong(iJ7)));
                    }
                    cursorN.close();
                    return arrayList;
                } catch (Throwable th) {
                    cursorN.close();
                    throw th;
                }
            }
        }, null));
    }

    @Override // com.ar.music.app.data.db.PlaylistDao
    public Object upsert(final PlaylistEntity playlistEntity, d dVar) {
        return h.b(this.__db, new Callable<y>() { // from class: com.ar.music.app.data.db.PlaylistDao_Impl.5
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: call()Ljava/lang/Object; */
            @Override // java.util.concurrent.Callable
            public y call() {
                PlaylistDao_Impl.this.__db.beginTransaction();
                try {
                    PlaylistDao_Impl.this.__upsertionAdapterOfPlaylistEntity.b(playlistEntity);
                    PlaylistDao_Impl.this.__db.setTransactionSuccessful();
                    return y.f10150a;
                } finally {
                    PlaylistDao_Impl.this.__db.endTransaction();
                }
            }
        }, dVar);
    }
}
