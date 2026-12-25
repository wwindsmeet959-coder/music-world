package com.ar.music.app.data;

import B.j;
import E2.g;
import E2.l;
import androidx.media3.common.C;
import androidx.media3.extractor.text.ttml.TtmlNode;
import c3.b;
import d3.C0568c;
import d3.C0586v;
import d3.W;
import f3.r;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p046m0.a;
import p053o.AbstractC0649j;
import p067r2.m;

/* JADX INFO: loaded from: classes.dex */
public final class Settings {
    public static final int EQ_BANDS = 5;
    private static final List<Float> EQ_BASS;
    private static final List<Float> EQ_BRIGHT;
    private static final List<Float> EQ_FLAT;
    private static final List<Float> EQ_WARM;
    private final float animationSpeed;
    private final String artworkTransition;
    private final int crossfade;
    private final List<Float> equalizer;
    private final boolean equalizerEnabled;
    private final float frostIntensity;
    private final boolean gapless;
    private final float glassIntensity;
    private final boolean launchAnimation;
    private final float launchDuration;
    private final boolean launchSound;
    private final String lyricStyle;
    private final boolean muted;
    private final float physicsSensitivity;
    private final float playbackSpeed;
    private final String quality;
    private final boolean reducedMotion;
    private final float reflectionIntensity;
    private final float refractionIntensity;
    private final String theme;
    private final float thicknessIntensity;
    private final boolean visualizer;
    private final float volume;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final KSerializer[] $childSerializers = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new C0568c(C0586v.f7667a), null, null, null, null, null};
    private static final List<Float> SPEEDS = m.u(Float.valueOf(0.75f), Float.valueOf(1.0f), Float.valueOf(1.25f), Float.valueOf(1.5f), Float.valueOf(2.0f));

    public static final class Companion {
        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.ar.music.app.data.Settings.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final List<Float> getEQ_BASS() {
            return Settings.EQ_BASS;
        }

        public final List<Float> getEQ_BRIGHT() {
            return Settings.EQ_BRIGHT;
        }

        public final List<Float> getEQ_FLAT() {
            return Settings.EQ_FLAT;
        }

        public final List<Float> getEQ_WARM() {
            return Settings.EQ_WARM;
        }

        public final List<Float> getSPEEDS() {
            return Settings.SPEEDS;
        }

        public final KSerializer serializer() {
            return Settings$$serializer.INSTANCE;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private Companion() {
        }
    }

    static {
        Float fValueOf = Float.valueOf(0.0f);
        EQ_FLAT = m.u(fValueOf, fValueOf, fValueOf, fValueOf, fValueOf);
        Float fValueOf2 = Float.valueOf(0.35f);
        Float fValueOf3 = Float.valueOf(0.15f);
        Float fValueOf4 = Float.valueOf(0.1f);
        Float fValueOf5 = Float.valueOf(0.25f);
        EQ_WARM = m.u(fValueOf2, fValueOf3, fValueOf, fValueOf4, fValueOf5);
        Float fValueOf6 = Float.valueOf(0.05f);
        Float fValueOf7 = Float.valueOf(0.2f);
        Float fValueOf8 = Float.valueOf(0.4f);
        EQ_BRIGHT = m.u(fValueOf5, fValueOf6, fValueOf, fValueOf7, fValueOf8);
        EQ_BASS = m.u(fValueOf8, fValueOf7, Float.valueOf(-0.05f), fValueOf4, fValueOf7);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Settings() {
        this((String) null, (String) null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, (String) null, (String) null, false, 0, false, 0.0f, false, (List) null, 0.0f, false, false, false, 0.0f, 8388607, (g) null);
    }

    public static final /* synthetic */ void write$Self$app_release(Settings settings, b bVar, SerialDescriptor serialDescriptor) {
        KSerializer[] kSerializerArr = $childSerializers;
        if (bVar.o(serialDescriptor) || !l.a(settings.theme, "light")) {
            ((r) bVar).y(serialDescriptor, 0, settings.theme);
        }
        if (bVar.o(serialDescriptor) || !l.a(settings.quality, TtmlNode.TEXT_EMPHASIS_AUTO)) {
            ((r) bVar).y(serialDescriptor, 1, settings.quality);
        }
        if (bVar.o(serialDescriptor) || Float.compare(settings.glassIntensity, 0.62f) != 0) {
            ((r) bVar).u(serialDescriptor, 2, settings.glassIntensity);
        }
        if (bVar.o(serialDescriptor) || Float.compare(settings.frostIntensity, 0.38f) != 0) {
            ((r) bVar).u(serialDescriptor, 3, settings.frostIntensity);
        }
        if (bVar.o(serialDescriptor) || Float.compare(settings.refractionIntensity, 0.6f) != 0) {
            ((r) bVar).u(serialDescriptor, 4, settings.refractionIntensity);
        }
        if (bVar.o(serialDescriptor) || Float.compare(settings.reflectionIntensity, 0.62f) != 0) {
            ((r) bVar).u(serialDescriptor, 5, settings.reflectionIntensity);
        }
        if (bVar.o(serialDescriptor) || Float.compare(settings.thicknessIntensity, 0.58f) != 0) {
            ((r) bVar).u(serialDescriptor, 6, settings.thicknessIntensity);
        }
        if (bVar.o(serialDescriptor) || Float.compare(settings.animationSpeed, 1.0f) != 0) {
            ((r) bVar).u(serialDescriptor, 7, settings.animationSpeed);
        }
        if (bVar.o(serialDescriptor) || Float.compare(settings.physicsSensitivity, 0.7f) != 0) {
            ((r) bVar).u(serialDescriptor, 8, settings.physicsSensitivity);
        }
        if (bVar.o(serialDescriptor) || settings.reducedMotion) {
            ((r) bVar).s(serialDescriptor, 9, settings.reducedMotion);
        }
        if (bVar.o(serialDescriptor) || !l.a(settings.artworkTransition, "liquid-morph")) {
            ((r) bVar).y(serialDescriptor, 10, settings.artworkTransition);
        }
        if (bVar.o(serialDescriptor) || !l.a(settings.lyricStyle, "karaoke")) {
            ((r) bVar).y(serialDescriptor, 11, settings.lyricStyle);
        }
        if (bVar.o(serialDescriptor) || !settings.visualizer) {
            ((r) bVar).s(serialDescriptor, 12, settings.visualizer);
        }
        if (bVar.o(serialDescriptor) || settings.crossfade != 0) {
            ((r) bVar).w(13, settings.crossfade, serialDescriptor);
        }
        if (bVar.o(serialDescriptor) || !settings.gapless) {
            ((r) bVar).s(serialDescriptor, 14, settings.gapless);
        }
        if (bVar.o(serialDescriptor) || Float.compare(settings.playbackSpeed, 1.0f) != 0) {
            ((r) bVar).u(serialDescriptor, 15, settings.playbackSpeed);
        }
        if (bVar.o(serialDescriptor) || settings.equalizerEnabled) {
            ((r) bVar).s(serialDescriptor, 16, settings.equalizerEnabled);
        }
        if (bVar.o(serialDescriptor) || !l.a(settings.equalizer, m.u(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f)))) {
            ((r) bVar).x(serialDescriptor, 17, kSerializerArr[17], settings.equalizer);
        }
        if (bVar.o(serialDescriptor) || Float.compare(settings.volume, 0.78f) != 0) {
            ((r) bVar).u(serialDescriptor, 18, settings.volume);
        }
        if (bVar.o(serialDescriptor) || settings.muted) {
            ((r) bVar).s(serialDescriptor, 19, settings.muted);
        }
        if (bVar.o(serialDescriptor) || !settings.launchAnimation) {
            ((r) bVar).s(serialDescriptor, 20, settings.launchAnimation);
        }
        if (bVar.o(serialDescriptor) || !settings.launchSound) {
            ((r) bVar).s(serialDescriptor, 21, settings.launchSound);
        }
        if (!bVar.o(serialDescriptor) && Float.compare(settings.launchDuration, 2.8f) == 0) {
            return;
        }
        ((r) bVar).u(serialDescriptor, 22, settings.launchDuration);
    }

    public final String component1() {
        return this.theme;
    }

    public final boolean component10() {
        return this.reducedMotion;
    }

    public final String component11() {
        return this.artworkTransition;
    }

    public final String component12() {
        return this.lyricStyle;
    }

    public final boolean component13() {
        return this.visualizer;
    }

    public final int component14() {
        return this.crossfade;
    }

    public final boolean component15() {
        return this.gapless;
    }

    public final float component16() {
        return this.playbackSpeed;
    }

    public final boolean component17() {
        return this.equalizerEnabled;
    }

    public final List<Float> component18() {
        return this.equalizer;
    }

    public final float component19() {
        return this.volume;
    }

    public final String component2() {
        return this.quality;
    }

    public final boolean component20() {
        return this.muted;
    }

    public final boolean component21() {
        return this.launchAnimation;
    }

    public final boolean component22() {
        return this.launchSound;
    }

    public final float component23() {
        return this.launchDuration;
    }

    public final float component3() {
        return this.glassIntensity;
    }

    public final float component4() {
        return this.frostIntensity;
    }

    public final float component5() {
        return this.refractionIntensity;
    }

    public final float component6() {
        return this.reflectionIntensity;
    }

    public final float component7() {
        return this.thicknessIntensity;
    }

    public final float component8() {
        return this.animationSpeed;
    }

    public final float component9() {
        return this.physicsSensitivity;
    }

    public final Settings copy(String str, String str2, float f4, float f5, float f6, float f7, float f8, float f9, float f10, boolean z3, String str3, String str4, boolean z4, int i4, boolean z5, float f11, boolean z6, List<Float> list, float f12, boolean z7, boolean z8, boolean z9, float f13) {
        l.e("theme", str);
        l.e("quality", str2);
        l.e("artworkTransition", str3);
        l.e("lyricStyle", str4);
        l.e("equalizer", list);
        return new Settings(str, str2, f4, f5, f6, f7, f8, f9, f10, z3, str3, str4, z4, i4, z5, f11, z6, list, f12, z7, z8, z9, f13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Settings)) {
            return false;
        }
        Settings settings = (Settings) obj;
        return l.a(this.theme, settings.theme) && l.a(this.quality, settings.quality) && Float.compare(this.glassIntensity, settings.glassIntensity) == 0 && Float.compare(this.frostIntensity, settings.frostIntensity) == 0 && Float.compare(this.refractionIntensity, settings.refractionIntensity) == 0 && Float.compare(this.reflectionIntensity, settings.reflectionIntensity) == 0 && Float.compare(this.thicknessIntensity, settings.thicknessIntensity) == 0 && Float.compare(this.animationSpeed, settings.animationSpeed) == 0 && Float.compare(this.physicsSensitivity, settings.physicsSensitivity) == 0 && this.reducedMotion == settings.reducedMotion && l.a(this.artworkTransition, settings.artworkTransition) && l.a(this.lyricStyle, settings.lyricStyle) && this.visualizer == settings.visualizer && this.crossfade == settings.crossfade && this.gapless == settings.gapless && Float.compare(this.playbackSpeed, settings.playbackSpeed) == 0 && this.equalizerEnabled == settings.equalizerEnabled && l.a(this.equalizer, settings.equalizer) && Float.compare(this.volume, settings.volume) == 0 && this.muted == settings.muted && this.launchAnimation == settings.launchAnimation && this.launchSound == settings.launchSound && Float.compare(this.launchDuration, settings.launchDuration) == 0;
    }

    public final float getAnimationSpeed() {
        return this.animationSpeed;
    }

    public final String getArtworkTransition() {
        return this.artworkTransition;
    }

    public final int getCrossfade() {
        return this.crossfade;
    }

    public final List<Float> getEqualizer() {
        return this.equalizer;
    }

    public final boolean getEqualizerEnabled() {
        return this.equalizerEnabled;
    }

    public final float getFrostIntensity() {
        return this.frostIntensity;
    }

    public final boolean getGapless() {
        return this.gapless;
    }

    public final float getGlassIntensity() {
        return this.glassIntensity;
    }

    public final boolean getLaunchAnimation() {
        return this.launchAnimation;
    }

    public final float getLaunchDuration() {
        return this.launchDuration;
    }

    public final boolean getLaunchSound() {
        return this.launchSound;
    }

    public final String getLyricStyle() {
        return this.lyricStyle;
    }

    public final boolean getMuted() {
        return this.muted;
    }

    public final float getPhysicsSensitivity() {
        return this.physicsSensitivity;
    }

    public final float getPlaybackSpeed() {
        return this.playbackSpeed;
    }

    public final String getQuality() {
        return this.quality;
    }

    public final boolean getReducedMotion() {
        return this.reducedMotion;
    }

    public final float getReflectionIntensity() {
        return this.reflectionIntensity;
    }

    public final float getRefractionIntensity() {
        return this.refractionIntensity;
    }

    public final String getTheme() {
        return this.theme;
    }

    public final float getThicknessIntensity() {
        return this.thicknessIntensity;
    }

    public final boolean getVisualizer() {
        return this.visualizer;
    }

    public final float getVolume() {
        return this.volume;
    }

    public int hashCode() {
        return Float.hashCode(this.launchDuration) + a.b(a.b(a.b(a.a(this.volume, j.c(this.equalizer, a.b(a.a(this.playbackSpeed, a.b(AbstractC0649j.a(this.crossfade, a.b(j.b(j.b(a.b(a.a(this.physicsSensitivity, a.a(this.animationSpeed, a.a(this.thicknessIntensity, a.a(this.reflectionIntensity, a.a(this.refractionIntensity, a.a(this.frostIntensity, a.a(this.glassIntensity, j.b(this.theme.hashCode() * 31, 31, this.quality), 31), 31), 31), 31), 31), 31), 31), 31, this.reducedMotion), 31, this.artworkTransition), 31, this.lyricStyle), 31, this.visualizer), 31), 31, this.gapless), 31), 31, this.equalizerEnabled), 31), 31), 31, this.muted), 31, this.launchAnimation), 31, this.launchSound);
    }

    public String toString() {
        String str = this.theme;
        String str2 = this.quality;
        float f4 = this.glassIntensity;
        float f5 = this.frostIntensity;
        float f6 = this.refractionIntensity;
        float f7 = this.reflectionIntensity;
        float f8 = this.thicknessIntensity;
        float f9 = this.animationSpeed;
        float f10 = this.physicsSensitivity;
        boolean z3 = this.reducedMotion;
        String str3 = this.artworkTransition;
        String str4 = this.lyricStyle;
        boolean z4 = this.visualizer;
        int i4 = this.crossfade;
        boolean z5 = this.gapless;
        float f11 = this.playbackSpeed;
        boolean z6 = this.equalizerEnabled;
        List<Float> list = this.equalizer;
        float f12 = this.volume;
        boolean z7 = this.muted;
        boolean z8 = this.launchAnimation;
        boolean z9 = this.launchSound;
        float f13 = this.launchDuration;
        StringBuilder sbQ = j.q("Settings(theme=", str, ", quality=", str2, ", glassIntensity=");
        sbQ.append(f4);
        sbQ.append(", frostIntensity=");
        sbQ.append(f5);
        sbQ.append(", refractionIntensity=");
        sbQ.append(f6);
        sbQ.append(", reflectionIntensity=");
        sbQ.append(f7);
        sbQ.append(", thicknessIntensity=");
        sbQ.append(f8);
        sbQ.append(", animationSpeed=");
        sbQ.append(f9);
        sbQ.append(", physicsSensitivity=");
        sbQ.append(f10);
        sbQ.append(", reducedMotion=");
        sbQ.append(z3);
        sbQ.append(", artworkTransition=");
        a.l(sbQ, str3, ", lyricStyle=", str4, ", visualizer=");
        sbQ.append(z4);
        sbQ.append(", crossfade=");
        sbQ.append(i4);
        sbQ.append(", gapless=");
        sbQ.append(z5);
        sbQ.append(", playbackSpeed=");
        sbQ.append(f11);
        sbQ.append(", equalizerEnabled=");
        sbQ.append(z6);
        sbQ.append(", equalizer=");
        sbQ.append(list);
        sbQ.append(", volume=");
        sbQ.append(f12);
        sbQ.append(", muted=");
        sbQ.append(z7);
        sbQ.append(", launchAnimation=");
        sbQ.append(z8);
        sbQ.append(", launchSound=");
        sbQ.append(z9);
        sbQ.append(", launchDuration=");
        sbQ.append(f13);
        sbQ.append(")");
        return sbQ.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ Settings(int i4, String str, String str2, float f4, float f5, float f6, float f7, float f8, float f9, float f10, boolean z3, String str3, String str4, boolean z4, int i5, boolean z5, float f11, boolean z6, List list, float f12, boolean z7, boolean z8, boolean z9, float f13, W w3) {
        this.theme = (i4 & 1) == 0 ? "light" : str;
        this.quality = (i4 & 2) == 0 ? TtmlNode.TEXT_EMPHASIS_AUTO : str2;
        if ((i4 & 4) == 0) {
            this.glassIntensity = 0.62f;
        } else {
            this.glassIntensity = f4;
        }
        this.frostIntensity = (i4 & 8) == 0 ? 0.38f : f5;
        this.refractionIntensity = (i4 & 16) == 0 ? 0.6f : f6;
        if ((i4 & 32) == 0) {
            this.reflectionIntensity = 0.62f;
        } else {
            this.reflectionIntensity = f7;
        }
        this.thicknessIntensity = (i4 & 64) == 0 ? 0.58f : f8;
        if ((i4 & 128) == 0) {
            this.animationSpeed = 1.0f;
        } else {
            this.animationSpeed = f9;
        }
        this.physicsSensitivity = (i4 & 256) == 0 ? 0.7f : f10;
        if ((i4 & 512) == 0) {
            this.reducedMotion = false;
        } else {
            this.reducedMotion = z3;
        }
        this.artworkTransition = (i4 & 1024) == 0 ? "liquid-morph" : str3;
        this.lyricStyle = (i4 & 2048) == 0 ? "karaoke" : str4;
        if ((i4 & 4096) == 0) {
            this.visualizer = true;
        } else {
            this.visualizer = z4;
        }
        if ((i4 & 8192) == 0) {
            this.crossfade = 0;
        } else {
            this.crossfade = i5;
        }
        if ((i4 & 16384) == 0) {
            this.gapless = true;
        } else {
            this.gapless = z5;
        }
        if ((32768 & i4) == 0) {
            this.playbackSpeed = 1.0f;
        } else {
            this.playbackSpeed = f11;
        }
        if ((65536 & i4) == 0) {
            this.equalizerEnabled = false;
        } else {
            this.equalizerEnabled = z6;
        }
        this.equalizer = (131072 & i4) == 0 ? m.u(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f)) : list;
        this.volume = (262144 & i4) == 0 ? 0.78f : f12;
        if ((524288 & i4) == 0) {
            this.muted = false;
        } else {
            this.muted = z7;
        }
        if ((1048576 & i4) == 0) {
            this.launchAnimation = true;
        } else {
            this.launchAnimation = z8;
        }
        if ((2097152 & i4) == 0) {
            this.launchSound = true;
        } else {
            this.launchSound = z9;
        }
        this.launchDuration = (i4 & 4194304) == 0 ? 2.8f : f13;
    }

    public Settings(String str, String str2, float f4, float f5, float f6, float f7, float f8, float f9, float f10, boolean z3, String str3, String str4, boolean z4, int i4, boolean z5, float f11, boolean z6, List<Float> list, float f12, boolean z7, boolean z8, boolean z9, float f13) {
        l.e("theme", str);
        l.e("quality", str2);
        l.e("artworkTransition", str3);
        l.e("lyricStyle", str4);
        l.e("equalizer", list);
        this.theme = str;
        this.quality = str2;
        this.glassIntensity = f4;
        this.frostIntensity = f5;
        this.refractionIntensity = f6;
        this.reflectionIntensity = f7;
        this.thicknessIntensity = f8;
        this.animationSpeed = f9;
        this.physicsSensitivity = f10;
        this.reducedMotion = z3;
        this.artworkTransition = str3;
        this.lyricStyle = str4;
        this.visualizer = z4;
        this.crossfade = i4;
        this.gapless = z5;
        this.playbackSpeed = f11;
        this.equalizerEnabled = z6;
        this.equalizer = list;
        this.volume = f12;
        this.muted = z7;
        this.launchAnimation = z8;
        this.launchSound = z9;
        this.launchDuration = f13;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0140: CONSTRUCTOR 
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0002: ARITH (r48v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? ("light") : (r25v0 java.lang.String))
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x000b: ARITH (r48v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x000f: SGET  A[WRAPPED] (LINE:38) androidx.media3.extractor.text.ttml.TtmlNode.TEXT_EMPHASIS_AUTO java.lang.String) : (r26v0 java.lang.String))
      (wrap float:?: TERNARY null = ((wrap int:0x0014: ARITH (r48v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (0.62f float) : (r27v0 float))
      (wrap float:?: TERNARY null = ((wrap int:0x001f: ARITH (r48v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (0.38f float) : (r28v0 float))
      (wrap float:?: TERNARY null = ((wrap int:0x0029: ARITH (r48v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (0.6f float) : (r29v0 float))
      (wrap float:?: TERNARY null = ((wrap int:0x0033: ARITH (r48v0 int) & (32 int) A[WRAPPED]) == (0 int)) ? (r30v0 float) : (0.62f float))
      (wrap float:?: TERNARY null = ((wrap int:0x003a: ARITH (r48v0 int) & (64 int) A[WRAPPED]) != (0 int)) ? (0.58f float) : (r31v0 float))
      (wrap float:?: TERNARY null = ((wrap int:0x0044: ARITH (r48v0 int) & (128 int) A[WRAPPED]) != (0 int)) ? (1.0f float) : (r32v0 float))
      (wrap float:?: TERNARY null = ((wrap int:0x004d: ARITH (r48v0 int) & (256 int) A[WRAPPED]) != (0 int)) ? (0.7f float) : (r33v0 float))
      (wrap boolean:?: TERNARY null = ((wrap int:0x0057: ARITH (r48v0 int) & (512 int) A[WRAPPED]) != (0 int)) ? false : (r34v0 boolean))
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x005f: ARITH (r48v0 int) & (1024 int) A[WRAPPED]) != (0 int)) ? ("liquid-morph") : (r35v0 java.lang.String))
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0068: ARITH (r48v0 int) & (2048 int) A[WRAPPED]) != (0 int)) ? ("karaoke") : (r36v0 java.lang.String))
      (wrap boolean:?: TERNARY null = ((wrap int:0x0071: ARITH (r48v0 int) & (4096 int) A[WRAPPED]) != (0 int)) ? true : (r37v0 boolean))
      (wrap int:?: TERNARY null = ((wrap int:0x007c: ARITH (r48v0 int) & (8192 int) A[WRAPPED]) != (0 int)) ? (0 int) : (r38v0 int))
      (wrap boolean:?: TERNARY null = ((wrap int:0x0084: ARITH (r48v0 int) & (16384 int) A[WRAPPED]) != (0 int)) ? true : (r39v0 boolean))
      (wrap float:?: TERNARY null = ((wrap int:0x0090: ARITH (r48v0 int) & (32768 int) A[WRAPPED]) != (0 int)) ? (1.0f float) : (r40v0 float))
      (wrap boolean:?: TERNARY null = ((wrap int:0x009b: ARITH (r48v0 int) & (wrap ??:SGET  A[WRAPPED] androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE int) A[WRAPPED]) != (0 int)) ? false : (r41v0 boolean))
      (wrap java.util.List:?: TERNARY null = ((wrap int:0x00a6: ARITH (r48v0 int) & (131072 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x00ce: INVOKE 
      (wrap java.lang.Float[]:0x00ca: FILLED_NEW_ARRAY 
      (wrap java.lang.Float:0x00ae: INVOKE (0.0f float) STATIC call: java.lang.Float.valueOf(float):java.lang.Float A[MD:(float):java.lang.Float (c), WRAPPED] (LINE:41))
      (wrap java.lang.Float:0x00b4: INVOKE (0.0f float) STATIC call: java.lang.Float.valueOf(float):java.lang.Float A[MD:(float):java.lang.Float (c), WRAPPED])
      (wrap java.lang.Float:0x00ba: INVOKE (0.0f float) STATIC call: java.lang.Float.valueOf(float):java.lang.Float A[MD:(float):java.lang.Float (c), WRAPPED])
      (wrap java.lang.Float:0x00c0: INVOKE (0.0f float) STATIC call: java.lang.Float.valueOf(float):java.lang.Float A[MD:(float):java.lang.Float (c), WRAPPED])
      (wrap java.lang.Float:0x00c6: INVOKE (0.0f float) STATIC call: java.lang.Float.valueOf(float):java.lang.Float A[MD:(float):java.lang.Float (c), WRAPPED])
     A[WRAPPED] (LINE:41) elemType: java.lang.Float)
     STATIC call: r2.m.u(java.lang.Object[]):java.util.List A[MD:(java.lang.Object[]):java.util.List VARARG (m), VARARG_CALL, WRAPPED] (LINE:41)) : (r42v0 java.util.List))
      (wrap float:?: TERNARY null = ((wrap int:0x00e1: ARITH (262144 int) & (r48v0 int) A[WRAPPED]) != (0 int)) ? (0.78f float) : (r43v0 float))
      (wrap boolean:?: TERNARY null = ((wrap int:0x00ec: ARITH (524288 int) & (r48v0 int) A[WRAPPED]) != (0 int)) ? false : (r44v0 boolean))
      (wrap boolean:?: TERNARY null = ((wrap int:0x00f5: ARITH (1048576 int) & (r48v0 int) A[WRAPPED]) != (0 int)) ? true : (r45v0 boolean))
      (wrap boolean:?: TERNARY null = ((wrap int:0x00ff: ARITH (2097152 int) & (r48v0 int) A[WRAPPED]) == (0 int)) ? (r46v0 boolean) : true)
      (wrap float:?: TERNARY null = ((wrap int:0x0107: ARITH (r48v0 int) & (4194304 int) A[WRAPPED]) != (0 int)) ? (2.8f float) : (r47v0 float))
     A[MD:(java.lang.String, java.lang.String, float, float, float, float, float, float, float, boolean, java.lang.String, java.lang.String, boolean, int, boolean, float, boolean, java.util.List<java.lang.Float>, float, boolean, boolean, boolean, float):void (m)] (LINE:42) call: com.ar.music.app.data.Settings.<init>(java.lang.String, java.lang.String, float, float, float, float, float, float, float, boolean, java.lang.String, java.lang.String, boolean, int, boolean, float, boolean, java.util.List, float, boolean, boolean, boolean, float):void type: THIS */
    public /* synthetic */ Settings(String str, String str2, float f4, float f5, float f6, float f7, float f8, float f9, float f10, boolean z3, String str3, String str4, boolean z4, int i4, boolean z5, float f11, boolean z6, List list, float f12, boolean z7, boolean z8, boolean z9, float f13, int i5, g gVar) {
        this((i5 & 1) != 0 ? "light" : str, (i5 & 2) != 0 ? TtmlNode.TEXT_EMPHASIS_AUTO : str2, (i5 & 4) != 0 ? 0.62f : f4, (i5 & 8) != 0 ? 0.38f : f5, (i5 & 16) != 0 ? 0.6f : f6, (i5 & 32) == 0 ? f7 : 0.62f, (i5 & 64) != 0 ? 0.58f : f8, (i5 & 128) != 0 ? 1.0f : f9, (i5 & 256) != 0 ? 0.7f : f10, (i5 & 512) != 0 ? false : z3, (i5 & 1024) != 0 ? "liquid-morph" : str3, (i5 & 2048) != 0 ? "karaoke" : str4, (i5 & 4096) != 0 ? true : z4, (i5 & 8192) != 0 ? 0 : i4, (i5 & 16384) != 0 ? true : z5, (i5 & 32768) != 0 ? 1.0f : f11, (i5 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? false : z6, (i5 & 131072) != 0 ? m.u(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f)) : list, (262144 & i5) != 0 ? 0.78f : f12, (524288 & i5) != 0 ? false : z7, (1048576 & i5) != 0 ? true : z8, (2097152 & i5) == 0 ? z9 : true, (i5 & 4194304) != 0 ? 2.8f : f13);
    }
}
