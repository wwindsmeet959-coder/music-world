package com.ar.music.app.data;

import android.content.Context;
import com.ar.music.app.data.db.ProfileDao;
import p056o2.c;
import p060p2.a;

/* JADX INFO: loaded from: classes.dex */
public final class ProfileRepository_Factory implements c {
    private final a contextProvider;
    private final a daoProvider;

    public ProfileRepository_Factory(a aVar, a aVar2) {
        this.contextProvider = aVar;
        this.daoProvider = aVar2;
    }

    public static ProfileRepository_Factory create(a aVar, a aVar2) {
        return new ProfileRepository_Factory(aVar, aVar2);
    }

    public static ProfileRepository newInstance(Context context, ProfileDao profileDao) {
        return new ProfileRepository(context, profileDao);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: get()Ljava/lang/Object; */
    @Override // p060p2.a
    public ProfileRepository get() {
        return newInstance((Context) this.contextProvider.get(), (ProfileDao) this.daoProvider.get());
    }
}
