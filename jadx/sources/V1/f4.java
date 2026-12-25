package V1;

import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0124n0;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.session.MediaUtils;
import com.ar.music.app.data.Settings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p072t.AbstractC0785i;
import p072t.AbstractC0796u;
import p072t.C0782f;
import p072t.C0798w;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: loaded from: classes.dex */
public final class f4 implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Settings f4592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4593e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ W1.b f4594f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ W1.a f4595g;

    public f4(S2 s3, W1.a aVar, W1.b bVar, Settings settings) {
        this.f4592d = settings;
        this.f4593e = s3;
        this.f4594f = bVar;
        this.f4595g = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x015a  */
    /* JADX WARN: Code duplicated, block: B:46:0x015e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0179  */
    /* JADX WARN: Code duplicated, block: B:56:0x022c  */
    /* JADX WARN: Code duplicated, block: B:59:0x024a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0251  */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x0251, please report this as an issue */
    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        int i4;
        int i5;
        final int i6;
        int i7;
        final S2 s3;
        C0127p c0127p;
        boolean zI;
        Object objL;
        String strJ;
        C0127p c0127p2 = (C0127p) obj;
        if ((((Number) obj2).intValue() & 3) != 2 || !c0127p2.C()) {
            Settings settings = this.f4592d;
            S2 s4 = this.f4593e;
            g4.e("Enable equalizer", "Boost or cut five bands by up to ±12 dB.", R.f.b(2121997181, new b4(settings, s4, 12), c0127p2), c0127p2, 438);
            V.n nVar = V.n.f3688a;
            V.q qVarP = p3.l.p(nVar, settings.getEqualizerEnabled() ? 1.0f : 0.45f);
            C0782f c0782fH = AbstractC0785i.h(2);
            V.g gVar = V.b.f3673p;
            C0798w c0798wA = AbstractC0796u.a(c0782fH, gVar, c0127p2, 6);
            int i8 = c0127p2.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p2.n();
            V.q qVarD = V.a.d(c0127p2, qVarP);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p2.Z();
            if (c0127p2.f2058O) {
                c0127p2.m(c0810i);
            } else {
                c0127p2.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p2, c0798wA);
            C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i8))) {
                p046m0.a.h(i8, c0127p2, i8, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p2, qVarD);
            c0127p2.V(261610228);
            Iterator it = g4.f4620c.iterator();
            int i9 = 0;
            while (true) {
                boolean zHasNext = it.hasNext();
                J.W w3 = C0119l.f2024a;
                if (!zHasNext) {
                    C0127p c0127p3 = c0127p2;
                    S2 s5 = s4;
                    c0127p3.q(false);
                    c0127p3.q(true);
                    V.q qVarR = androidx.compose.foundation.layout.a.r(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 0.0f, 4, 0.0f, 0.0f, 13);
                    p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.h(8), V.b.f3670m, c0127p3, 6);
                    int i10 = c0127p3.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N2 = c0127p3.n();
                    V.q qVarD2 = V.a.d(c0127p3, qVarR);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i2 = C0811j.f11347b;
                    c0127p3.Z();
                    if (c0127p3.f2058O) {
                        c0127p3.m(c0810i2);
                    } else {
                        c0127p3.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p3, e0VarB);
                    C0103d.V(C0811j.f11350e, c0127p3, interfaceC0124n0N2);
                    C0809h c0809h2 = C0811j.f11352g;
                    if (c0127p3.f2058O || !E2.l.a(c0127p3.L(), Integer.valueOf(i10))) {
                        p046m0.a.h(i10, c0127p3, i10, c0809h2);
                    }
                    C0103d.V(C0811j.f11349d, c0127p3, qVarD2);
                    c0127p3.V(261653441);
                    boolean zI2 = c0127p3.i(s5);
                    Object objL2 = c0127p3.L();
                    if (zI2 || objL2 == w3) {
                        objL2 = new a4(s5, 5);
                        c0127p3.f0(objL2);
                    }
                    c0127p3.q(false);
                    g4.c("Flat", (D2.a) objL2, c0127p3, 54);
                    c0127p3.V(261656449);
                    boolean zI3 = c0127p3.i(s5);
                    Object objL3 = c0127p3.L();
                    if (zI3 || objL3 == w3) {
                        objL3 = new a4(s5, 6);
                        c0127p3.f0(objL3);
                    }
                    c0127p3.q(false);
                    g4.c("Warm", (D2.a) objL3, c0127p3, 54);
                    c0127p3.V(261659523);
                    boolean zI4 = c0127p3.i(s5);
                    Object objL4 = c0127p3.L();
                    if (zI4 || objL4 == w3) {
                        objL4 = new a4(s5, 7);
                        c0127p3.f0(objL4);
                    }
                    c0127p3.q(false);
                    g4.c("Bright", (D2.a) objL4, c0127p3, 54);
                    c0127p3.V(261662785);
                    boolean zI5 = c0127p3.i(s5);
                    Object objL5 = c0127p3.L();
                    if (zI5 || objL5 == w3) {
                        objL5 = new a4(s5, 8);
                        c0127p3.f0(objL5);
                    }
                    c0127p3.q(false);
                    g4.c("Bass boost", (D2.a) objL5, c0127p3, 54);
                    c0127p3.q(true);
                    break;
                }
                Object next = it.next();
                int i11 = i9 + 1;
                if (i9 < 0) {
                    p067r2.m.x();
                    throw null;
                }
                String str = (String) next;
                List<Float> equalizer = settings.getEqualizer();
                float fFloatValue = ((i9 < 0 || i9 >= equalizer.size()) ? Float.valueOf(0.0f) : equalizer.get(i9)).floatValue();
                int iRound = Math.round(12 * fFloatValue);
                p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p2, 48);
                int i12 = c0127p2.f2059P;
                InterfaceC0124n0 interfaceC0124n0N3 = c0127p2.n();
                V.q qVarD3 = V.a.d(c0127p2, nVar);
                InterfaceC0812k.f11355c.getClass();
                C0810i c0810i3 = C0811j.f11347b;
                c0127p2.Z();
                if (c0127p2.f2058O) {
                    c0127p2.m(c0810i3);
                } else {
                    c0127p2.i0();
                }
                C0809h c0809h3 = C0811j.f11351f;
                C0103d.V(c0809h3, c0127p2, e0VarB2);
                C0809h c0809h4 = C0811j.f11350e;
                C0103d.V(c0809h4, c0127p2, interfaceC0124n0N3);
                C0809h c0809h5 = C0811j.f11352g;
                if (c0127p2.f2058O) {
                    i4 = iRound;
                } else {
                    i4 = iRound;
                    if (!E2.l.a(c0127p2.L(), Integer.valueOf(i12))) {
                    }
                    C0809h c0809h6 = C0811j.f11349d;
                    C0103d.V(c0809h6, c0127p2, qVarD3);
                    V.q qVarX = androidx.compose.foundation.layout.a.x(nVar, 56);
                    C0798w c0798wA2 = AbstractC0796u.a(AbstractC0785i.f10861c, gVar, c0127p2, 0);
                    i5 = c0127p2.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N4 = c0127p2.n();
                    V.q qVarD4 = V.a.d(c0127p2, qVarX);
                    c0127p2.Z();
                    i6 = i9;
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i3);
                    } else {
                        c0127p2.i0();
                    }
                    C0103d.V(c0809h3, c0127p2, c0798wA2);
                    C0103d.V(c0809h4, c0127p2, interfaceC0124n0N4);
                    if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i5))) {
                        p046m0.a.h(i5, c0127p2, i5, c0809h5);
                    }
                    C0103d.V(c0809h6, c0127p2, qVarD4);
                    W1.b bVar = this.f4594f;
                    D0.J jB = D0.J.b(bVar.f5198e, 0L, p3.l.L(9.5d), null, null, null, p3.l.L(0.4d), 0L, null, null, 16777085);
                    W1.a aVar = this.f4595g;
                    i7 = i4;
                    V.g gVar2 = gVar;
                    V.n nVar2 = nVar;
                    Settings settings2 = settings;
                    s3 = s4;
                    c0127p = c0127p2;
                    G.M.b(str, null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB, c0127p, 0, 0, 65530);
                    c0127p.q(true);
                    K2.a aVar2 = new K2.a(-1.0f, 1.0f);
                    boolean equalizerEnabled = settings2.getEqualizerEnabled();
                    V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
                    c0127p.V(199244943);
                    zI = c0127p.i(s3) | c0127p.e(i6);
                    objL = c0127p.L();
                    if (zI || objL == w3) {
                        objL = new D2.c() { // from class: V1.e4
                            @Override // D2.c
                            public final Object invoke(Object obj3) {
                                final float fFloatValue2 = ((Float) obj3).floatValue();
                                S2 s6 = s3;
                                s6.getClass();
                                final int i13 = i6;
                                s6.n0(new D2.c() { // from class: V1.c2
                                    @Override // D2.c
                                    public final Object invoke(Object obj4) {
                                        Settings settings3 = (Settings) obj4;
                                        E2.l.e(CmcdData.Factory.STREAMING_FORMAT_SS, settings3);
                                        ArrayList arrayListZ = p067r2.l.Z(settings3.getEqualizer());
                                        int i14 = i13;
                                        if (i14 >= 0 && i14 < 5) {
                                            arrayListZ.set(i14, Float.valueOf(E1.b.B(fFloatValue2, -1.0f, 1.0f)));
                                        }
                                        return settings3.copy((7864319 & 1) != 0 ? settings3.theme : null, (7864319 & 2) != 0 ? settings3.quality : null, (7864319 & 4) != 0 ? settings3.glassIntensity : 0.0f, (7864319 & 8) != 0 ? settings3.frostIntensity : 0.0f, (7864319 & 16) != 0 ? settings3.refractionIntensity : 0.0f, (7864319 & 32) != 0 ? settings3.reflectionIntensity : 0.0f, (7864319 & 64) != 0 ? settings3.thicknessIntensity : 0.0f, (7864319 & 128) != 0 ? settings3.animationSpeed : 0.0f, (7864319 & 256) != 0 ? settings3.physicsSensitivity : 0.0f, (7864319 & 512) != 0 ? settings3.reducedMotion : false, (7864319 & 1024) != 0 ? settings3.artworkTransition : null, (7864319 & 2048) != 0 ? settings3.lyricStyle : null, (7864319 & 4096) != 0 ? settings3.visualizer : false, (7864319 & 8192) != 0 ? settings3.crossfade : 0, (7864319 & 16384) != 0 ? settings3.gapless : false, (7864319 & 32768) != 0 ? settings3.playbackSpeed : 0.0f, (7864319 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? settings3.equalizerEnabled : false, (7864319 & 131072) != 0 ? settings3.equalizer : arrayListZ, (7864319 & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0 ? settings3.volume : 0.0f, (7864319 & 524288) != 0 ? settings3.muted : false, (7864319 & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? settings3.launchAnimation : false, (7864319 & 2097152) != 0 ? settings3.launchSound : false, (7864319 & 4194304) != 0 ? settings3.launchDuration : 0.0f);
                                    }
                                });
                                return p064q2.y.f10150a;
                            }
                        };
                        c0127p.f0(objL);
                    }
                    c0127p.q(false);
                    C0.m(fFloatValue, (D2.c) objL, qVarG, aVar2, equalizerEnabled, 0.0f, c0127p, 0, 32);
                    if (i7 > 0) {
                        strJ = B.j.j("+", " dB", i7);
                    } else {
                        strJ = i7 + " dB";
                    }
                    G.M.b(strJ, androidx.compose.foundation.layout.a.x(nVar2, 50), aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5198e, 0L, p3.l.L(9.5d), null, null, null, p3.l.L(0.2d), 0L, null, null, 16777085), c0127p, 48, 0, 65528);
                    c0127p.q(true);
                    c0127p2 = c0127p;
                    i9 = i11;
                    gVar = gVar2;
                    settings = settings2;
                    nVar = nVar2;
                    s4 = s3;
                }
                p046m0.a.h(i12, c0127p2, i12, c0809h5);
                C0809h c0809h7 = C0811j.f11349d;
                C0103d.V(c0809h7, c0127p2, qVarD3);
                V.q qVarX2 = androidx.compose.foundation.layout.a.x(nVar, 56);
                C0798w c0798wA3 = AbstractC0796u.a(AbstractC0785i.f10861c, gVar, c0127p2, 0);
                i5 = c0127p2.f2059P;
                InterfaceC0124n0 interfaceC0124n0N5 = c0127p2.n();
                V.q qVarD5 = V.a.d(c0127p2, qVarX2);
                c0127p2.Z();
                i6 = i9;
                if (c0127p2.f2058O) {
                    c0127p2.m(c0810i3);
                } else {
                    c0127p2.i0();
                }
                C0103d.V(c0809h3, c0127p2, c0798wA3);
                C0103d.V(c0809h4, c0127p2, interfaceC0124n0N5);
                if (c0127p2.f2058O) {
                    p046m0.a.h(i5, c0127p2, i5, c0809h5);
                } else {
                    p046m0.a.h(i5, c0127p2, i5, c0809h5);
                }
                C0103d.V(c0809h7, c0127p2, qVarD5);
                W1.b bVar2 = this.f4594f;
                D0.J jB2 = D0.J.b(bVar2.f5198e, 0L, p3.l.L(9.5d), null, null, null, p3.l.L(0.4d), 0L, null, null, 16777085);
                W1.a aVar3 = this.f4595g;
                i7 = i4;
                V.g gVar3 = gVar;
                V.n nVar3 = nVar;
                Settings settings3 = settings;
                s3 = s4;
                c0127p = c0127p2;
                G.M.b(str, null, aVar3.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB2, c0127p, 0, 0, 65530);
                c0127p.q(true);
                K2.a aVar4 = new K2.a(-1.0f, 1.0f);
                boolean equalizerEnabled2 = settings3.getEqualizerEnabled();
                V.q qVarG2 = p072t.g0.f10851b.g(1.0f, true);
                c0127p.V(199244943);
                zI = c0127p.i(s3) | c0127p.e(i6);
                objL = c0127p.L();
                if (zI) {
                    objL = new D2.c() { // from class: V1.e4
                        @Override // D2.c
                        public final Object invoke(Object obj3) {
                            final float fFloatValue2 = ((Float) obj3).floatValue();
                            S2 s6 = s3;
                            s6.getClass();
                            final int i13 = i6;
                            s6.n0(new D2.c() { // from class: V1.c2
                                @Override // D2.c
                                public final Object invoke(Object obj4) {
                                    Settings settings4 = (Settings) obj4;
                                    E2.l.e(CmcdData.Factory.STREAMING_FORMAT_SS, settings4);
                                    ArrayList arrayListZ = p067r2.l.Z(settings4.getEqualizer());
                                    int i14 = i13;
                                    if (i14 >= 0 && i14 < 5) {
                                        arrayListZ.set(i14, Float.valueOf(E1.b.B(fFloatValue2, -1.0f, 1.0f)));
                                    }
                                    return settings4.copy((7864319 & 1) != 0 ? settings4.theme : null, (7864319 & 2) != 0 ? settings4.quality : null, (7864319 & 4) != 0 ? settings4.glassIntensity : 0.0f, (7864319 & 8) != 0 ? settings4.frostIntensity : 0.0f, (7864319 & 16) != 0 ? settings4.refractionIntensity : 0.0f, (7864319 & 32) != 0 ? settings4.reflectionIntensity : 0.0f, (7864319 & 64) != 0 ? settings4.thicknessIntensity : 0.0f, (7864319 & 128) != 0 ? settings4.animationSpeed : 0.0f, (7864319 & 256) != 0 ? settings4.physicsSensitivity : 0.0f, (7864319 & 512) != 0 ? settings4.reducedMotion : false, (7864319 & 1024) != 0 ? settings4.artworkTransition : null, (7864319 & 2048) != 0 ? settings4.lyricStyle : null, (7864319 & 4096) != 0 ? settings4.visualizer : false, (7864319 & 8192) != 0 ? settings4.crossfade : 0, (7864319 & 16384) != 0 ? settings4.gapless : false, (7864319 & 32768) != 0 ? settings4.playbackSpeed : 0.0f, (7864319 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? settings4.equalizerEnabled : false, (7864319 & 131072) != 0 ? settings4.equalizer : arrayListZ, (7864319 & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0 ? settings4.volume : 0.0f, (7864319 & 524288) != 0 ? settings4.muted : false, (7864319 & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? settings4.launchAnimation : false, (7864319 & 2097152) != 0 ? settings4.launchSound : false, (7864319 & 4194304) != 0 ? settings4.launchDuration : 0.0f);
                                }
                            });
                            return p064q2.y.f10150a;
                        }
                    };
                    c0127p.f0(objL);
                } else {
                    objL = new D2.c() { // from class: V1.e4
                        @Override // D2.c
                        public final Object invoke(Object obj3) {
                            final float fFloatValue2 = ((Float) obj3).floatValue();
                            S2 s6 = s3;
                            s6.getClass();
                            final int i13 = i6;
                            s6.n0(new D2.c() { // from class: V1.c2
                                @Override // D2.c
                                public final Object invoke(Object obj4) {
                                    Settings settings4 = (Settings) obj4;
                                    E2.l.e(CmcdData.Factory.STREAMING_FORMAT_SS, settings4);
                                    ArrayList arrayListZ = p067r2.l.Z(settings4.getEqualizer());
                                    int i14 = i13;
                                    if (i14 >= 0 && i14 < 5) {
                                        arrayListZ.set(i14, Float.valueOf(E1.b.B(fFloatValue2, -1.0f, 1.0f)));
                                    }
                                    return settings4.copy((7864319 & 1) != 0 ? settings4.theme : null, (7864319 & 2) != 0 ? settings4.quality : null, (7864319 & 4) != 0 ? settings4.glassIntensity : 0.0f, (7864319 & 8) != 0 ? settings4.frostIntensity : 0.0f, (7864319 & 16) != 0 ? settings4.refractionIntensity : 0.0f, (7864319 & 32) != 0 ? settings4.reflectionIntensity : 0.0f, (7864319 & 64) != 0 ? settings4.thicknessIntensity : 0.0f, (7864319 & 128) != 0 ? settings4.animationSpeed : 0.0f, (7864319 & 256) != 0 ? settings4.physicsSensitivity : 0.0f, (7864319 & 512) != 0 ? settings4.reducedMotion : false, (7864319 & 1024) != 0 ? settings4.artworkTransition : null, (7864319 & 2048) != 0 ? settings4.lyricStyle : null, (7864319 & 4096) != 0 ? settings4.visualizer : false, (7864319 & 8192) != 0 ? settings4.crossfade : 0, (7864319 & 16384) != 0 ? settings4.gapless : false, (7864319 & 32768) != 0 ? settings4.playbackSpeed : 0.0f, (7864319 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? settings4.equalizerEnabled : false, (7864319 & 131072) != 0 ? settings4.equalizer : arrayListZ, (7864319 & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0 ? settings4.volume : 0.0f, (7864319 & 524288) != 0 ? settings4.muted : false, (7864319 & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? settings4.launchAnimation : false, (7864319 & 2097152) != 0 ? settings4.launchSound : false, (7864319 & 4194304) != 0 ? settings4.launchDuration : 0.0f);
                                }
                            });
                            return p064q2.y.f10150a;
                        }
                    };
                    c0127p.f0(objL);
                }
                c0127p.q(false);
                C0.m(fFloatValue, (D2.c) objL, qVarG2, aVar4, equalizerEnabled2, 0.0f, c0127p, 0, 32);
                if (i7 > 0) {
                    strJ = B.j.j("+", " dB", i7);
                } else {
                    strJ = i7 + " dB";
                }
                G.M.b(strJ, androidx.compose.foundation.layout.a.x(nVar3, 50), aVar3.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar2.f5198e, 0L, p3.l.L(9.5d), null, null, null, p3.l.L(0.2d), 0L, null, null, 16777085), c0127p, 48, 0, 65528);
                c0127p.q(true);
                c0127p2 = c0127p;
                i9 = i11;
                gVar = gVar3;
                settings = settings3;
                nVar = nVar3;
                s4 = s3;
            }
        } else {
            c0127p2.Q();
        }
        return p064q2.y.f10150a;
    }
}
