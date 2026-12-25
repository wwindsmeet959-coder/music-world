package p054o0;

import androidx.compose.ui.input.pointer.PointerHoverIconModifierElement;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import p005b0.c;
import p005b0.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0665a f9484a = new C0665a(1000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0665a f9485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final StackTraceElement[] f9486c;

    static {
        new C0665a(AnalyticsListener.EVENT_AUDIO_ENABLED);
        new C0665a(AnalyticsListener.EVENT_AUDIO_DECODER_INITIALIZED);
        f9485b = new C0665a(1002);
        f9486c = new StackTraceElement[0];
    }

    public static final boolean a(s sVar) {
        return !sVar.f9495h && sVar.f9491d;
    }

    public static final boolean b(s sVar) {
        return (sVar.b() || !sVar.f9495h || sVar.f9491d) ? false : true;
    }

    public static final boolean c(s sVar) {
        return sVar.f9495h && !sVar.f9491d;
    }

    public static final boolean d(int i4, int i5) {
        return i4 == i5;
    }

    public static final boolean e(int i4, int i5) {
        return i4 == i5;
    }

    public static final boolean f(s sVar, long j4) {
        long j5 = sVar.f9490c;
        float fD = c.d(j5);
        float fE = c.e(j5);
        return fD < 0.0f || fD > ((float) ((int) (j4 >> 32))) || fE < 0.0f || fE > ((float) ((int) (j4 & 4294967295L)));
    }

    public static final boolean g(s sVar, long j4, long j5) {
        if (!e(sVar.f9496i, 1)) {
            return f(sVar, j4);
        }
        long j6 = sVar.f9490c;
        float fD = c.d(j6);
        float fE = c.e(j6);
        return fD < (-f.e(j5)) || fD > f.e(j5) + ((float) ((int) (j4 >> 32))) || fE < (-f.b(j5)) || fE > f.b(j5) + ((float) ((int) (j4 & 4294967295L)));
    }

    public static V.q h(V.q qVar, C0665a c0665a) {
        return qVar.c(new PointerHoverIconModifierElement(c0665a, false));
    }

    public static final long i(s sVar, boolean z3) {
        long jG = c.g(sVar.f9490c, sVar.f9494g);
        if (z3 || !sVar.b()) {
            return jG;
        }
        return 0L;
    }
}
