package androidx.media;

import E1.c;
import android.media.AudioAttributes;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(c cVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.f6269a = (AudioAttributes) cVar.g(audioAttributesImplApi26.f6269a, 1);
        audioAttributesImplApi26.f6270b = cVar.f(audioAttributesImplApi26.f6270b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, c cVar) {
        cVar.getClass();
        cVar.k(audioAttributesImplApi26.f6269a, 1);
        cVar.j(audioAttributesImplApi26.f6270b, 2);
    }
}
