package com.ar.music.app.data.db;

import T2.InterfaceC0192f;
import p079u2.d;

/* JADX INFO: loaded from: classes.dex */
public interface ProfileDao {
    Object delete(String str, d dVar);

    Object findById(String str, d dVar);

    Object findByUsername(String str, d dVar);

    InterfaceC0192f observeAll();

    Object upsert(ProfileEntity profileEntity, d dVar);
}
