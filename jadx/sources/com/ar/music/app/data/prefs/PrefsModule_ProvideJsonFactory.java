package com.ar.music.app.data.prefs;

import p013d1.L;
import p056o2.c;

/* JADX INFO: loaded from: classes.dex */
public final class PrefsModule_ProvideJsonFactory implements c {

    public static final class InstanceHolder {
        private static final PrefsModule_ProvideJsonFactory INSTANCE = new PrefsModule_ProvideJsonFactory();

        private InstanceHolder() {
        }
    }

    public static PrefsModule_ProvideJsonFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static e3.c provideJson() {
        e3.c cVarProvideJson = PrefsModule.INSTANCE.provideJson();
        L.f(cVarProvideJson);
        return cVarProvideJson;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: get()Ljava/lang/Object; */
    @Override // p060p2.a
    public e3.c get() {
        return provideJson();
    }
}
