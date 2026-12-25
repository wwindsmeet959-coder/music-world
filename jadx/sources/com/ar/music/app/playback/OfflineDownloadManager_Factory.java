package com.ar.music.app.playback;

import android.content.Context;
import com.ar.music.app.data.db.DownloadDao;
import com.ar.music.app.data.remote.ArApi;
import p056o2.c;

/* JADX INFO: loaded from: classes.dex */
public final class OfflineDownloadManager_Factory implements c {
    private final p060p2.a apiProvider;
    private final p060p2.a contextProvider;
    private final p060p2.a downloadDaoProvider;

    public OfflineDownloadManager_Factory(p060p2.a aVar, p060p2.a aVar2, p060p2.a aVar3) {
        this.contextProvider = aVar;
        this.apiProvider = aVar2;
        this.downloadDaoProvider = aVar3;
    }

    public static OfflineDownloadManager_Factory create(p060p2.a aVar, p060p2.a aVar2, p060p2.a aVar3) {
        return new OfflineDownloadManager_Factory(aVar, aVar2, aVar3);
    }

    public static OfflineDownloadManager newInstance(Context context, ArApi arApi, DownloadDao downloadDao) {
        return new OfflineDownloadManager(context, arApi, downloadDao);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: get()Ljava/lang/Object; */
    @Override // p060p2.a
    public OfflineDownloadManager get() {
        return newInstance((Context) this.contextProvider.get(), (ArApi) this.apiProvider.get(), (DownloadDao) this.downloadDaoProvider.get());
    }
}
