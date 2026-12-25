package com.ar.music.app.data.db;

import T2.InterfaceC0192f;
import java.util.List;
import p079u2.d;

/* JADX INFO: loaded from: classes.dex */
public interface TrackDao {
    Object byIds(List<String> list, d dVar);

    Object count(d dVar);

    InterfaceC0192f observeAll();

    Object prune(List<String> list, d dVar);

    Object upsert(TrackEntity trackEntity, d dVar);

    Object upsertAll(List<TrackEntity> list, d dVar);
}
