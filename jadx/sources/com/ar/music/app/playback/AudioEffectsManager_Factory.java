package com.ar.music.app.playback;

import p056o2.c;

/* JADX INFO: loaded from: classes.dex */
public final class AudioEffectsManager_Factory implements c {

    public static final class InstanceHolder {
        private static final AudioEffectsManager_Factory INSTANCE = new AudioEffectsManager_Factory();

        private InstanceHolder() {
        }
    }

    public static AudioEffectsManager_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AudioEffectsManager newInstance() {
        return new AudioEffectsManager();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: get()Ljava/lang/Object; */
    @Override // p060p2.a
    public AudioEffectsManager get() {
        return newInstance();
    }
}
