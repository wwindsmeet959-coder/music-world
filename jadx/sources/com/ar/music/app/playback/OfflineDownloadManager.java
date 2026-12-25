package com.ar.music.app.playback;

import B.j;
import D2.c;
import E2.l;
import N2.o;
import Q2.AbstractC0180y;
import Q2.F;
import Q2.InterfaceC0178w;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.support.v4.media.session.b;
import androidx.media3.common.MimeTypes;
import androidx.media3.container.MdtaMetadataEntry;
import com.ar.music.app.data.DownloadRecord;
import com.ar.music.app.data.Track;
import com.ar.music.app.data.db.DbKt;
import com.ar.music.app.data.db.DownloadDao;
import com.ar.music.app.data.db.DownloadEntity;
import com.ar.music.app.data.remote.ArApi;
import com.ar.music.app.data.remote.DownloadedAudio;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.util.Locale;
import java.util.regex.Pattern;
import p064q2.y;
import p079u2.d;
import w2.e;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class OfflineDownloadManager {
    public static final int $stable = 8;
    private final ArApi api;
    private final Context context;
    private final DownloadDao downloadDao;

    /* JADX INFO: renamed from: com.ar.music.app.playback.OfflineDownloadManager$delete$2, reason: invalid class name */
    @e(c = "com.ar.music.app.playback.OfflineDownloadManager$delete$2", f = "OfflineDownloadManager.kt", l = {74, MdtaMetadataEntry.TYPE_INDICATOR_UNSIGNED_INT64}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements D2.e {
        final /* synthetic */ String $trackId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, d dVar) {
            super(2, dVar);
            this.$trackId = str;
        }

        @Override // w2.a
        public final d create(Object obj, d dVar) {
            AnonymousClass2 anonymousClass2 = OfflineDownloadManager.this.new AnonymousClass2(this.$trackId, dVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // D2.e
        public final Object invoke(InterfaceC0178w interfaceC0178w, d dVar) {
            return ((AnonymousClass2) create(interfaceC0178w, dVar)).invokeSuspend(y.f10150a);
        }

        @Override // w2.a
        public final Object invokeSuspend(Object obj) {
            p083v2.a aVar = p083v2.a.f12117d;
            int i4 = this.label;
            if (i4 == 0) {
                p064q2.a.e(obj);
                InterfaceC0178w interfaceC0178w = (InterfaceC0178w) this.L$0;
                DownloadDao downloadDao = OfflineDownloadManager.this.downloadDao;
                String str = this.$trackId;
                this.L$0 = interfaceC0178w;
                this.label = 1;
                obj = downloadDao.byTrackId(str, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    DownloadRecord downloadRecord = (DownloadRecord) this.L$0;
                    p064q2.a.e(obj);
                    return downloadRecord;
                }
                p064q2.a.e(obj);
            }
            DownloadEntity downloadEntity = (DownloadEntity) obj;
            DownloadRecord model = downloadEntity != null ? DbKt.toModel(downloadEntity) : null;
            if (model != null) {
                try {
                    new File(model.getFilePath()).delete();
                } catch (Throwable th) {
                    p064q2.a.b(th);
                }
            }
            DownloadDao downloadDao2 = OfflineDownloadManager.this.downloadDao;
            String str2 = this.$trackId;
            this.L$0 = model;
            this.label = 2;
            return downloadDao2.delete(str2, this) == aVar ? aVar : model;
        }
    }

    /* JADX INFO: renamed from: com.ar.music.app.playback.OfflineDownloadManager$download$2, reason: invalid class name and case insensitive filesystem */
    @e(c = "com.ar.music.app.playback.OfflineDownloadManager$download$2", f = "OfflineDownloadManager.kt", l = {37, 57}, m = "invokeSuspend")
    public static final class C05382 extends i implements D2.e {
        final /* synthetic */ c $onProgress;
        final /* synthetic */ Track $track;
        Object L$0;
        int label;
        final /* synthetic */ OfflineDownloadManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05382(Track track, OfflineDownloadManager offlineDownloadManager, c cVar, d dVar) {
            super(2, dVar);
            this.$track = track;
            this.this$0 = offlineDownloadManager;
            this.$onProgress = cVar;
        }

        @Override // w2.a
        public final d create(Object obj, d dVar) {
            return new C05382(this.$track, this.this$0, this.$onProgress, dVar);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // D2.e
        public final Object invoke(InterfaceC0178w interfaceC0178w, d dVar) {
            return ((C05382) create(interfaceC0178w, dVar)).invokeSuspend(y.f10150a);
        }

        @Override // w2.a
        public final Object invokeSuspend(Object obj) {
            String string;
            Object objDownloadToFile;
            p083v2.a aVar = p083v2.a.f12117d;
            int i4 = this.label;
            if (i4 == 0) {
                p064q2.a.e(obj);
                String videoId = this.$track.getVideoId();
                if (videoId == null) {
                    videoId = o.O0(this.$track.getId(), "ytm-");
                }
                string = o.b1(videoId).toString();
                File file = new File(this.this$0.getDir(), j.i(string, ".download"));
                ArApi arApi = this.this$0.api;
                Track track = this.$track;
                c cVar = this.$onProgress;
                this.L$0 = string;
                this.label = 1;
                objDownloadToFile = arApi.downloadToFile(track, file, cVar, this);
                if (objDownloadToFile == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    DownloadRecord downloadRecord = (DownloadRecord) this.L$0;
                    p064q2.a.e(obj);
                    return downloadRecord;
                }
                string = (String) this.L$0;
                p064q2.a.e(obj);
                objDownloadToFile = obj;
            }
            String str = string;
            DownloadedAudio downloadedAudio = (DownloadedAudio) objDownloadToFile;
            String strExtensionFor = this.this$0.extensionFor(downloadedAudio.getMimeType());
            File file2 = new File(this.this$0.getDir(), str + "." + strExtensionFor);
            if (file2.exists()) {
                file2.delete();
            }
            if (!downloadedAudio.getFile().renameTo(file2)) {
                B2.c.f0(downloadedAudio.getFile(), file2);
                downloadedAudio.getFile().delete();
            }
            this.this$0.publishToDeviceDownloads(file2, this.$track, downloadedAudio.getMimeType(), strExtensionFor);
            String id = this.$track.getId();
            String title = this.$track.getTitle();
            String artistLineDisplay = this.$track.getArtistLineDisplay();
            String absolutePath = file2.getAbsolutePath();
            l.d("getAbsolutePath(...)", absolutePath);
            String mimeType = downloadedAudio.getMimeType();
            String quality = downloadedAudio.getQuality();
            if (quality == null) {
                quality = "High quality";
            }
            DownloadRecord downloadRecord2 = new DownloadRecord(id, str, title, artistLineDisplay, absolutePath, mimeType, quality, file2.length(), System.currentTimeMillis());
            DownloadDao downloadDao = this.this$0.downloadDao;
            DownloadEntity downloadEntity = new DownloadEntity(downloadRecord2.getTrackId(), downloadRecord2.getVideoId(), downloadRecord2.getTitle(), downloadRecord2.getArtist(), downloadRecord2.getFilePath(), downloadRecord2.getMimeType(), downloadRecord2.getQuality(), downloadRecord2.getSizeBytes(), downloadRecord2.getCreatedAt());
            this.L$0 = downloadRecord2;
            this.label = 2;
            return downloadDao.upsert(downloadEntity, this) == aVar ? aVar : downloadRecord2;
        }
    }

    public OfflineDownloadManager(Context context, ArApi arApi, DownloadDao downloadDao) {
        l.e("context", context);
        l.e("api", arApi);
        l.e("downloadDao", downloadDao);
        this.context = context;
        this.api = arApi;
        this.downloadDao = downloadDao;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String extensionFor(String str) {
        if (str == null) {
            str = "";
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        l.d("toLowerCase(...)", lowerCase);
        if (o.v0(lowerCase, "webm", false)) {
            return "webm";
        }
        String str2 = "m4a";
        if (!o.v0(lowerCase, "mp4", false) && !o.v0(lowerCase, "m4a", false) && !o.v0(lowerCase, "aac", false)) {
            str2 = "mp3";
            if (!o.v0(lowerCase, "mpeg", false) && !o.v0(lowerCase, "mp3", false)) {
                return o.v0(lowerCase, "ogg", false) ? "ogg" : "webm";
            }
        }
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getDir() {
        File file = new File(this.context.getFilesDir(), "downloads");
        file.mkdirs();
        return file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void publishToDeviceDownloads(File file, Track track, String str, String str2) {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        try {
            ContentResolver contentResolver = this.context.getContentResolver();
            String str3 = track.getTitle() + " - " + track.getArtistLineDisplay();
            Pattern patternCompile = Pattern.compile("[/\\\\:*?\"<>|\\u0000-\\u001f]");
            l.d("compile(...)", patternCompile);
            l.e("input", str3);
            String strReplaceAll = patternCompile.matcher(str3).replaceAll(" ");
            l.d("replaceAll(...)", strReplaceAll);
            String strA1 = o.a1(100, o.b1(strReplaceAll).toString());
            if (o.G0(strA1)) {
                strA1 = "AR Music song";
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", strA1 + "." + str2);
            if (str == null) {
                str = MimeTypes.AUDIO_MPEG;
            }
            contentValues.put("mime_type", str);
            contentValues.put("relative_path", Environment.DIRECTORY_DOWNLOADS + "/AR MUSIC");
            contentValues.put("is_pending", (Integer) 1);
            Uri uriInsert = contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
            if (uriInsert == null) {
                return;
            }
            OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
            if (outputStreamOpenOutputStream != null) {
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        p000a.a.c0(fileInputStream, outputStreamOpenOutputStream, 8192);
                        b.C(fileInputStream, null);
                        b.C(outputStreamOpenOutputStream, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            b.C(fileInputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        b.C(outputStreamOpenOutputStream, th3);
                        throw th4;
                    }
                }
            }
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("is_pending", (Integer) 0);
            contentResolver.update(uriInsert, contentValues2, null, null);
        } catch (Throwable th5) {
            p064q2.a.b(th5);
        }
    }

    public final Object delete(String str, d dVar) {
        X2.e eVar = F.f2914a;
        return AbstractC0180y.y(X2.d.f5281f, new AnonymousClass2(str, null), dVar);
    }

    public final Object download(Track track, c cVar, d dVar) {
        X2.e eVar = F.f2914a;
        return AbstractC0180y.y(X2.d.f5281f, new C05382(track, this, cVar, null), dVar);
    }
}
