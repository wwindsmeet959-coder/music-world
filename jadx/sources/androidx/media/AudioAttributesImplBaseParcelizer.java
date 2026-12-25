package androidx.media;

import E1.c;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(c cVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f6271a = cVar.f(audioAttributesImplBase.f6271a, 1);
        audioAttributesImplBase.f6272b = cVar.f(audioAttributesImplBase.f6272b, 2);
        audioAttributesImplBase.f6273c = cVar.f(audioAttributesImplBase.f6273c, 3);
        audioAttributesImplBase.f6274d = cVar.f(audioAttributesImplBase.f6274d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, c cVar) {
        cVar.getClass();
        cVar.j(audioAttributesImplBase.f6271a, 1);
        cVar.j(audioAttributesImplBase.f6272b, 2);
        cVar.j(audioAttributesImplBase.f6273c, 3);
        cVar.j(audioAttributesImplBase.f6274d, 4);
    }
}
