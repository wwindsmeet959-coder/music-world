package com.ar.music.app.data.prefs;

import android.content.Context;
import p013d1.L;
import p028h1.InterfaceC0598h;
import p056o2.c;
import p060p2.a;

/* JADX INFO: loaded from: classes.dex */
public final class PrefsModule_ProvideDataStoreFactory implements c {
    private final a contextProvider;

    public PrefsModule_ProvideDataStoreFactory(a aVar) {
        this.contextProvider = aVar;
    }

    public static PrefsModule_ProvideDataStoreFactory create(a aVar) {
        return new PrefsModule_ProvideDataStoreFactory(aVar);
    }

    public static InterfaceC0598h provideDataStore(Context context) {
        InterfaceC0598h interfaceC0598hProvideDataStore = PrefsModule.INSTANCE.provideDataStore(context);
        L.f(interfaceC0598hProvideDataStore);
        return interfaceC0598hProvideDataStore;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: get()Ljava/lang/Object; */
    @Override // p060p2.a
    public InterfaceC0598h get() {
        return provideDataStore((Context) this.contextProvider.get());
    }
}
