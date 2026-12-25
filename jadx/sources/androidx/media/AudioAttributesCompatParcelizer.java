package androidx.media;

import E1.c;
import E1.e;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(c cVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        e eVarH = audioAttributesCompat.f6268a;
        if (cVar.e(1)) {
            eVarH = cVar.h();
        }
        audioAttributesCompat.f6268a = (AudioAttributesImpl) eVarH;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, c cVar) {
        cVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.f6268a;
        cVar.i(1);
        cVar.l(audioAttributesImpl);
    }
}
