package com.ar.music.app.data.db;

import A.G;
import T2.InterfaceC0192f;
import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.A;
import androidx.room.h;
import androidx.room.j;
import androidx.room.k;
import androidx.room.l;
import androidx.room.v;
import androidx.room.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import p013d1.AbstractC0551d;
import p018f.b;
import p079u2.d;
import p092y1.e;

/* JADX INFO: loaded from: classes.dex */
public final class DownloadDao_Impl implements DownloadDao {
    private final v __db;
    private final A __preparedStmtOfDelete;
    private final l __upsertionAdapterOfDownloadEntity;

    public DownloadDao_Impl(v vVar) {
        this.__db = vVar;
        this.__preparedStmtOfDelete = new A(vVar) { // from class: com.ar.music.app.data.db.DownloadDao_Impl.1
            @Override // androidx.room.A
            public String createQuery() {
                return "DELETE FROM downloads WHERE trackId = ?";
            }
        };
        this.__upsertionAdapterOfDownloadEntity = new l(new k(vVar) { // from class: com.ar.music.app.data.db.DownloadDao_Impl.2
            @Override // androidx.room.A
            public String createQuery() {
                return "INSERT INTO `downloads` (`trackId`,`videoId`,`title`,`artist`,`filePath`,`mimeType`,`quality`,`sizeBytes`,`createdAt`) VALUES (?,?,?,?,?,?,?,?,?)";
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: bind(Ly1/e;Ljava/lang/Object;)V */
            @Override // androidx.room.k
            public void bind(e eVar, DownloadEntity downloadEntity) {
                eVar.h(1, downloadEntity.getTrackId());
                eVar.h(2, downloadEntity.getVideoId());
                eVar.h(3, downloadEntity.getTitle());
                eVar.h(4, downloadEntity.getArtist());
                eVar.h(5, downloadEntity.getFilePath());
                if (downloadEntity.getMimeType() == null) {
                    eVar.s(6);
                } else {
                    eVar.h(6, downloadEntity.getMimeType());
                }
                if (downloadEntity.getQuality() == null) {
                    eVar.s(7);
                } else {
                    eVar.h(7, downloadEntity.getQuality());
                }
                eVar.E(8, downloadEntity.getSizeBytes());
                eVar.E(9, downloadEntity.getCreatedAt());
            }
        }, new j(vVar) { // from class: com.ar.music.app.data.db.DownloadDao_Impl.3
            @Override // androidx.room.A
            public String createQuery() {
                return "UPDATE `downloads` SET `trackId` = ?,`videoId` = ?,`title` = ?,`artist` = ?,`filePath` = ?,`mimeType` = ?,`quality` = ?,`sizeBytes` = ?,`createdAt` = ? WHERE `trackId` = ?";
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: bind(Ly1/e;Ljava/lang/Object;)V */
            @Override // androidx.room.j
            public void bind(e eVar, DownloadEntity downloadEntity) {
                eVar.h(1, downloadEntity.getTrackId());
                eVar.h(2, downloadEntity.getVideoId());
                eVar.h(3, downloadEntity.getTitle());
                eVar.h(4, downloadEntity.getArtist());
                eVar.h(5, downloadEntity.getFilePath());
                if (downloadEntity.getMimeType() == null) {
                    eVar.s(6);
                } else {
                    eVar.h(6, downloadEntity.getMimeType());
                }
                if (downloadEntity.getQuality() == null) {
                    eVar.s(7);
                } else {
                    eVar.h(7, downloadEntity.getQuality());
                }
                eVar.E(8, downloadEntity.getSizeBytes());
                eVar.E(9, downloadEntity.getCreatedAt());
                eVar.h(10, downloadEntity.getTrackId());
            }
        });
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.ar.music.app.data.db.DownloadDao
    public Object byTrackId(String str, d dVar) {
        final y yVarB = y.b(1, "SELECT * FROM downloads WHERE trackId = ?");
        yVarB.h(1, str);
        return h.a(this.__db, new CancellationSignal(), new Callable<DownloadEntity>() { // from class: com.ar.music.app.data.db.DownloadDao_Impl.7
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: call()Ljava/lang/Object; */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public DownloadEntity call() {
                Cursor cursorN = AbstractC0551d.n(DownloadDao_Impl.this.__db, yVarB);
                try {
                    int iJ = b.j(cursorN, "trackId");
                    int iJ2 = b.j(cursorN, "videoId");
                    int iJ3 = b.j(cursorN, "title");
                    int iJ4 = b.j(cursorN, "artist");
                    int iJ5 = b.j(cursorN, "filePath");
                    int iJ6 = b.j(cursorN, "mimeType");
                    int iJ7 = b.j(cursorN, "quality");
                    int iJ8 = b.j(cursorN, "sizeBytes");
                    int iJ9 = b.j(cursorN, "createdAt");
                    DownloadEntity downloadEntity = null;
                    if (cursorN.moveToFirst()) {
                        downloadEntity = new DownloadEntity(cursorN.getString(iJ), cursorN.getString(iJ2), cursorN.getString(iJ3), cursorN.getString(iJ4), cursorN.getString(iJ5), cursorN.isNull(iJ6) ? null : cursorN.getString(iJ6), cursorN.isNull(iJ7) ? null : cursorN.getString(iJ7), cursorN.getLong(iJ8), cursorN.getLong(iJ9));
                    }
                    return downloadEntity;
                } finally {
                    cursorN.close();
                    yVarB.c();
                }
            }
        }, dVar);
    }

    @Override // com.ar.music.app.data.db.DownloadDao
    public Object delete(final String str, d dVar) {
        return h.b(this.__db, new Callable<p064q2.y>() { // from class: com.ar.music.app.data.db.DownloadDao_Impl.4
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: call()Ljava/lang/Object; */
            @Override // java.util.concurrent.Callable
            public p064q2.y call() {
                e eVarAcquire = DownloadDao_Impl.this.__preparedStmtOfDelete.acquire();
                eVarAcquire.h(1, str);
                try {
                    DownloadDao_Impl.this.__db.beginTransaction();
                    try {
                        eVarAcquire.o();
                        DownloadDao_Impl.this.__db.setTransactionSuccessful();
                        p064q2.y yVar = p064q2.y.f10150a;
                        DownloadDao_Impl.this.__db.endTransaction();
                        DownloadDao_Impl.this.__preparedStmtOfDelete.release(eVarAcquire);
                        return yVar;
                    } catch (Throwable th) {
                        DownloadDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    DownloadDao_Impl.this.__preparedStmtOfDelete.release(eVarAcquire);
                    throw th2;
                }
            }
        }, dVar);
    }

    @Override // com.ar.music.app.data.db.DownloadDao
    public InterfaceC0192f observeAll() {
        final y yVarB = y.b(0, "SELECT * FROM downloads ORDER BY createdAt DESC");
        return new G(new androidx.room.e(this.__db, new String[]{"downloads"}, new Callable<List<DownloadEntity>>() { // from class: com.ar.music.app.data.db.DownloadDao_Impl.6
            public void finalize() {
                yVarB.c();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: call()Ljava/lang/Object; */
            @Override // java.util.concurrent.Callable
            public List<DownloadEntity> call() {
                Cursor cursorN = AbstractC0551d.n(DownloadDao_Impl.this.__db, yVarB);
                try {
                    int iJ = b.j(cursorN, "trackId");
                    int iJ2 = b.j(cursorN, "videoId");
                    int iJ3 = b.j(cursorN, "title");
                    int iJ4 = b.j(cursorN, "artist");
                    int iJ5 = b.j(cursorN, "filePath");
                    int iJ6 = b.j(cursorN, "mimeType");
                    int iJ7 = b.j(cursorN, "quality");
                    int iJ8 = b.j(cursorN, "sizeBytes");
                    int iJ9 = b.j(cursorN, "createdAt");
                    ArrayList arrayList = new ArrayList(cursorN.getCount());
                    while (cursorN.moveToNext()) {
                        arrayList.add(new DownloadEntity(cursorN.getString(iJ), cursorN.getString(iJ2), cursorN.getString(iJ3), cursorN.getString(iJ4), cursorN.getString(iJ5), cursorN.isNull(iJ6) ? null : cursorN.getString(iJ6), cursorN.isNull(iJ7) ? null : cursorN.getString(iJ7), cursorN.getLong(iJ8), cursorN.getLong(iJ9)));
                    }
                    return arrayList;
                } finally {
                    cursorN.close();
                }
            }
        }, null));
    }

    @Override // com.ar.music.app.data.db.DownloadDao
    public Object upsert(final DownloadEntity downloadEntity, d dVar) {
        return h.b(this.__db, new Callable<p064q2.y>() { // from class: com.ar.music.app.data.db.DownloadDao_Impl.5
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: call()Ljava/lang/Object; */
            @Override // java.util.concurrent.Callable
            public p064q2.y call() {
                DownloadDao_Impl.this.__db.beginTransaction();
                try {
                    DownloadDao_Impl.this.__upsertionAdapterOfDownloadEntity.b(downloadEntity);
                    DownloadDao_Impl.this.__db.setTransactionSuccessful();
                    return p064q2.y.f10150a;
                } finally {
                    DownloadDao_Impl.this.__db.endTransaction();
                }
            }
        }, dVar);
    }
}
