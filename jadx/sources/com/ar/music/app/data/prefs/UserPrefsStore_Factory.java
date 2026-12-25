package com.ar.music.app.data.prefs;

import p028h1.InterfaceC0598h;
import p056o2.c;
import p060p2.a;

/* JADX INFO: loaded from: classes.dex */
public final class UserPrefsStore_Factory implements c {
    private final a dataStoreProvider;
    private final a jsonProvider;

    public UserPrefsStore_Factory(a aVar, a aVar2) {
        this.dataStoreProvider = aVar;
        this.jsonProvider = aVar2;
    }

    public static UserPrefsStore_Factory create(a aVar, a aVar2) {
        return new UserPrefsStore_Factory(aVar, aVar2);
    }

    public static UserPrefsStore newInstance(InterfaceC0598h interfaceC0598h, e3.c cVar) {
        return new UserPrefsStore(interfaceC0598h, cVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: get()Ljava/lang/Object; */
    @Override // p060p2.a
    public UserPrefsStore get() {
        return newInstance((InterfaceC0598h) this.dataStoreProvider.get(), (e3.c) this.jsonProvider.get());
    }
}
