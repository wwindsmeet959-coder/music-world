package com.ar.music.app.data.db;

import T2.InterfaceC0192f;
import p079u2.d;

/* JADX INFO: loaded from: classes.dex */
public interface PlaylistDao {
    Object delete(String str, d dVar);

    InterfaceC0192f observeAll();

    Object upsert(PlaylistEntity playlistEntity, d dVar);
}
