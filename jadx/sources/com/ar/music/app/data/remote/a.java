package com.ar.music.app.data.remote;

import D2.c;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f7333d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.ar.music.app.data.remote.YtMusicClient.headerInfo(org.json.JSONObject):com.ar.music.app.data.remote.HeaderInfo, com.ar.music.app.data.remote.YtMusicClient.parseBrowseCard(org.json.JSONObject):com.ar.music.app.data.remote.BrowseCard, com.ar.music.app.data.remote.YtMusicClient.parseBrowseSong(org.json.JSONObject):com.ar.music.app.data.remote.RawTrack, com.ar.music.app.data.remote.YtMusicClient.runsText(java.util.List<? extends org.json.JSONObject>):java.lang.String] */
    public /* synthetic */ a(int i4) {
        this.f7333d = i4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ar.music.app.data.remote.YtMusicClient.g(org.json.JSONObject):java.lang.CharSequence */
    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f7333d) {
            case 0:
                return YtMusicClient.parseBrowseCard$lambda$41((YtMusicClient.ArtistRef) obj);
            case 1:
                return YtMusicClient.headerInfo$lambda$56((YtMusicClient.ArtistRef) obj);
            case 2:
                return YtMusicClient.parseBrowseSong$lambda$34((YtMusicClient.ArtistRef) obj);
            default:
                return YtMusicClient.runsText$lambda$8((JSONObject) obj);
        }
    }
}
