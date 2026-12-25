package com.ar.music.app.playback;

import E1.b;
import E2.l;
import I2.e;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import p064q2.k;

/* JADX INFO: loaded from: classes.dex */
public final class LaunchSound {
    private static final int SAMPLE_RATE = 44100;
    private static volatile AudioTrack activeTrack;
    private static volatile int generation;
    private static volatile short[] pcm;
    public static final LaunchSound INSTANCE = new LaunchSound();
    public static final int $stable = 8;

    private LaunchSound() {
    }

    public static /* synthetic */ void play$default(LaunchSound launchSound, Context context, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            context = null;
        }
        launchSound.play(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:164:0x01bc A[Catch: all -> 0x01bf, TRY_LEAVE, TryCatch #20 {, blocks: (B:162:0x01b8, B:164:0x01bc), top: B:217:0x01b8 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x01c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:180:0x019d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x01b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    public static final void play$lambda$11(Context context, int i4, short[] sArr) {
        AudioTrack audioTrackBuild;
        Object objB;
        AudioManager audioManager = context != null ? (AudioManager) context.getSystemService(AudioManager.class) : null;
        int i5 = 0;
        AudioFocusRequest audioFocusRequestBuild = context != null ? new AudioFocusRequest.Builder(3).setAudioAttributes(new AudioAttributes.Builder().setUsage(13).setContentType(4).build()).setWillPauseWhenDucked(false).setOnAudioFocusChangeListener(new a()).build() : null;
        try {
            try {
                if (i4 != generation) {
                    return;
                }
                boolean z3 = true;
                int i6 = (audioManager == null || audioFocusRequestBuild == null || audioManager.requestAudioFocus(audioFocusRequestBuild) == 1) ? 1 : 0;
                if (i6 != 0) {
                    try {
                        if (i4 == generation) {
                            if (audioManager != null) {
                                try {
                                    objB = Integer.valueOf(audioManager.getRingerMode());
                                } catch (Throwable th) {
                                    objB = p064q2.a.b(th);
                                }
                            } else {
                                objB = null;
                            }
                            if (objB instanceof k) {
                                objB = null;
                            }
                            Integer num = (Integer) objB;
                            if (num == null || num.intValue() != 0) {
                                if (num != null && num.intValue() == 1) {
                                }
                                audioTrackBuild = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(13).setContentType(4).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(SAMPLE_RATE).setChannelMask(4).build()).setBufferSizeInBytes(Math.max(AudioTrack.getMinBufferSize(SAMPLE_RATE, 4, 2), sArr.length * 2)).setTransferMode(1).build();
                                l.d("build(...)", audioTrackBuild);
                                try {
                                    synchronized (INSTANCE) {
                                        if (i4 == generation) {
                                            activeTrack = audioTrackBuild;
                                        } else {
                                            z3 = false;
                                        }
                                    }
                                    if (!z3) {
                                        try {
                                            audioTrackBuild.stop();
                                        } catch (Throwable th2) {
                                            p064q2.a.b(th2);
                                        }
                                        try {
                                            audioTrackBuild.flush();
                                        } catch (Throwable th3) {
                                            p064q2.a.b(th3);
                                        }
                                        try {
                                            audioTrackBuild.release();
                                        } catch (Throwable th4) {
                                            p064q2.a.b(th4);
                                        }
                                        synchronized (INSTANCE) {
                                            if (activeTrack == audioTrackBuild) {
                                                activeTrack = null;
                                            }
                                        }
                                        if (i6 == 0 || audioManager == null || audioFocusRequestBuild == null) {
                                            return;
                                        }
                                        try {
                                            audioManager.abandonAudioFocusRequest(audioFocusRequestBuild);
                                            return;
                                        } catch (Throwable th5) {
                                            p064q2.a.b(th5);
                                            return;
                                        }
                                    }
                                    audioTrackBuild.write(sArr, 0, sArr.length);
                                    if (i4 == generation) {
                                        audioTrackBuild.play();
                                    }
                                    while (i5 < 1050 && i4 == generation) {
                                        Thread.sleep(25L);
                                        i5 += 25;
                                    }
                                    try {
                                        audioTrackBuild.stop();
                                    } catch (Throwable th6) {
                                        p064q2.a.b(th6);
                                    }
                                    try {
                                        audioTrackBuild.flush();
                                    } catch (Throwable th7) {
                                        p064q2.a.b(th7);
                                    }
                                    try {
                                        audioTrackBuild.release();
                                    } catch (Throwable th8) {
                                        p064q2.a.b(th8);
                                    }
                                    synchronized (INSTANCE) {
                                        if (activeTrack == audioTrackBuild) {
                                            activeTrack = null;
                                        }
                                    }
                                    if (i6 == 0 || audioManager == null || audioFocusRequestBuild == null) {
                                        return;
                                    }
                                    audioManager.abandonAudioFocusRequest(audioFocusRequestBuild);
                                } catch (Throwable unused) {
                                    i5 = i6;
                                    if (audioTrackBuild != null) {
                                        try {
                                            audioTrackBuild.stop();
                                        } catch (Throwable th9) {
                                            p064q2.a.b(th9);
                                        }
                                        try {
                                            audioTrackBuild.flush();
                                        } catch (Throwable th10) {
                                            p064q2.a.b(th10);
                                        }
                                        try {
                                            audioTrackBuild.release();
                                        } catch (Throwable th11) {
                                            p064q2.a.b(th11);
                                        }
                                        synchronized (INSTANCE) {
                                            if (activeTrack == audioTrackBuild) {
                                                activeTrack = null;
                                            }
                                        }
                                    }
                                    if (i5 != 0) {
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                            }
                            if (i6 == 0 || audioManager == null || audioFocusRequestBuild == null) {
                                return;
                            }
                            try {
                                audioManager.abandonAudioFocusRequest(audioFocusRequestBuild);
                                return;
                            } catch (Throwable th12) {
                                p064q2.a.b(th12);
                                return;
                            }
                        }
                    } catch (Throwable unused2) {
                        audioTrackBuild = null;
                        i5 = i6;
                        if (audioTrackBuild != null) {
                            audioTrackBuild.stop();
                            audioTrackBuild.flush();
                            audioTrackBuild.release();
                            synchronized (INSTANCE) {
                                if (activeTrack == audioTrackBuild) {
                                    activeTrack = null;
                                }
                            }
                        }
                        if (i5 != 0) {
                            return;
                        } else {
                            return;
                        }
                    }
                }
                if (i6 == 0 || audioManager == null || audioFocusRequestBuild == null) {
                    return;
                }
                try {
                    audioManager.abandonAudioFocusRequest(audioFocusRequestBuild);
                    return;
                } catch (Throwable th13) {
                    p064q2.a.b(th13);
                    return;
                }
            } catch (Throwable th14) {
                p064q2.a.b(th14);
                return;
            }
        } catch (Throwable unused3) {
            audioTrackBuild = null;
        }
        if (audioTrackBuild != null) {
            audioTrackBuild.stop();
            audioTrackBuild.flush();
            audioTrackBuild.release();
            synchronized (INSTANCE) {
                if (activeTrack == audioTrackBuild) {
                    activeTrack = null;
                }
            }
        }
        if (i5 != 0 || audioManager == null || audioFocusRequestBuild == null) {
            return;
        }
        audioManager.abandonAudioFocusRequest(audioFocusRequestBuild);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void play$lambda$11$lambda$3$lambda$2(int i4) {
    }

    private final short[] synthesize() {
        double d4 = SAMPLE_RATE;
        int i4 = (int) (0.9d * d4);
        short[] sArr = new short[i4];
        double[] dArr = {523.25d, 783.99d};
        double[] dArr2 = new double[3969];
        for (int i5 = 0; i5 < 3969; i5++) {
            e.f1829d.getClass();
            dArr2[i5] = (e.f1830e.c().nextDouble() * ((double) 2)) - ((double) 1);
        }
        for (int i6 = 0; i6 < i4; i6++) {
            double d5 = ((double) i6) / d4;
            double dPow = 0.0d;
            for (int i7 = 0; i7 < 2; i7++) {
                double d6 = dArr[i7];
                double d7 = d5 / 0.08d;
                if (d7 > 1.0d) {
                    d7 = 1.0d;
                }
                double d8 = ((d7 * 0.15d) + 1.0d) * d6;
                dPow = (Math.sin(((d6 * d5) + (d5 < 0.08d ? (d8 - d6) * 0.5d * d5 : ((d5 - 0.08d) * (d8 - d6)) + (0.15d * d6 * 0.5d * 0.08d))) * 6.283185307179586d) * Math.exp((-d5) / 0.22d) * 0.55d * 0.38d) + dPow;
            }
            if (d5 < 0.09d) {
                int iC = b.C((int) (d5 * d4), 0, 3968);
                dPow = (Math.pow(1.0d - (((double) iC) / ((double) 3969)), 2) * 0.12d * (dArr2[iC] - (iC > 0 ? dArr2[iC - 1] : 0.0d))) + dPow;
            }
            sArr[i6] = (short) (b.A(dPow, -1.0d, 1.0d) * ((double) 32767) * 0.8d);
        }
        return sArr;
    }

    public final void play(Context context) {
        int i4;
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        synchronized (this) {
            generation++;
            i4 = generation;
        }
        short[] sArrSynthesize = pcm;
        if (sArrSynthesize == null) {
            sArrSynthesize = synthesize();
            pcm = sArrSynthesize;
        }
        new Thread(new androidx.media3.common.util.b(i4, 3, applicationContext, sArrSynthesize)).start();
    }

    public final void stop() {
        AudioTrack audioTrack;
        synchronized (this) {
            generation++;
            audioTrack = activeTrack;
            activeTrack = null;
        }
        if (audioTrack != null) {
            try {
                audioTrack.pause();
            } catch (Throwable th) {
                p064q2.a.b(th);
            }
            try {
                audioTrack.flush();
            } catch (Throwable th2) {
                p064q2.a.b(th2);
            }
            try {
                audioTrack.release();
            } catch (Throwable th3) {
                p064q2.a.b(th3);
            }
        }
    }
}
