package androidx.media;

import E1.c;
import android.media.AudioAttributes;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(c cVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f6269a = (AudioAttributes) cVar.g(audioAttributesImplApi21.f6269a, 1);
        audioAttributesImplApi21.f6270b = cVar.f(audioAttributesImplApi21.f6270b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, c cVar) {
        cVar.getClass();
        cVar.k(audioAttributesImplApi21.f6269a, 1);
        cVar.j(audioAttributesImplApi21.f6270b, 2);
    }
}
