package com.ar.music.app.playback;

import E1.b;
import T2.F;
import T2.O;
import T2.Q;
import T2.y;
import android.media.audiofx.Equalizer;
import android.media.audiofx.Visualizer;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.util.Log;
import java.util.List;
import p064q2.l;
import p067r2.m;

/* JADX INFO: loaded from: classes.dex */
public final class AudioEffectsManager {
    public static final int $stable = 8;
    private final y _active;
    private final y _waveform;
    private final O active;
    private List<Float> eqBands;
    private boolean eqEnabled;
    private Equalizer equalizer;
    private int sessionId;
    private final int[] uiFrequenciesMilliHz;
    private Visualizer visualizer;
    private boolean visualizerPermitted;
    private boolean visualizerWanted;
    private final O waveform;

    public AudioEffectsManager() {
        Float fValueOf = Float.valueOf(0.0f);
        this.eqBands = m.u(fValueOf, fValueOf, fValueOf, fValueOf, fValueOf);
        Q qB = F.b(new float[64]);
        this._waveform = qB;
        this.waveform = qB;
        Q qB2 = F.b(Boolean.FALSE);
        this._active = qB2;
        this.active = qB2;
        this.uiFrequenciesMilliHz = new int[]{60000, 240000, PlaybackException.CUSTOM_ERROR_CODE_BASE, 3500000, 9000000};
    }

    private final void refreshVisualizer() {
        Object objB;
        if (!this.visualizerWanted || !this.visualizerPermitted || this.sessionId == 0) {
            Visualizer visualizer = this.visualizer;
            if (visualizer != null) {
                try {
                    visualizer.setEnabled(false);
                } catch (Throwable th) {
                    p064q2.a.b(th);
                }
                try {
                    visualizer.release();
                } catch (Throwable th2) {
                    p064q2.a.b(th2);
                }
            }
            this.visualizer = null;
            y yVar = this._active;
            Boolean bool = Boolean.FALSE;
            Q q4 = (Q) yVar;
            q4.getClass();
            q4.i(null, bool);
            return;
        }
        if (this.visualizer != null) {
            y yVar2 = this._active;
            Boolean bool2 = Boolean.TRUE;
            Q q5 = (Q) yVar2;
            q5.getClass();
            q5.i(null, bool2);
            return;
        }
        try {
            int i4 = Visualizer.getCaptureSizeRange()[0];
            if (i4 < 128) {
                i4 = 128;
            }
            Visualizer visualizer2 = new Visualizer(this.sessionId);
            visualizer2.setCaptureSize(i4);
            visualizer2.setDataCaptureListener(new Visualizer.OnDataCaptureListener() { // from class: com.ar.music.app.playback.AudioEffectsManager$refreshVisualizer$2$1
                @Override // android.media.audiofx.Visualizer.OnDataCaptureListener
                public void onFftDataCapture(Visualizer visualizer3, byte[] bArr, int i5) {
                }

                @Override // android.media.audiofx.Visualizer.OnDataCaptureListener
                public void onWaveFormDataCapture(Visualizer visualizer3, byte[] bArr, int i5) {
                    if (bArr == null) {
                        return;
                    }
                    float[] fArr = new float[64];
                    for (int i6 = 0; i6 < 64; i6++) {
                        fArr[i6] = b.B(((bArr[b.C((bArr.length * i6) / 64, 0, bArr.length - 1)] & 255) - 128) / 128.0f, -1.0f, 1.0f);
                    }
                    Q q6 = (Q) this.$this_runCatching._waveform;
                    q6.getClass();
                    q6.i(null, fArr);
                }
            }, Visualizer.getMaxCaptureRate() / 2, true, false);
            visualizer2.setEnabled(true);
            this.visualizer = visualizer2;
            y yVar3 = this._active;
            Boolean bool3 = Boolean.TRUE;
            Q q6 = (Q) yVar3;
            q6.getClass();
            q6.i(null, bool3);
            objB = p064q2.y.f10150a;
        } catch (Throwable th3) {
            objB = p064q2.a.b(th3);
        }
        if (l.a(objB) != null) {
            this.visualizer = null;
            y yVar4 = this._active;
            Boolean bool4 = Boolean.FALSE;
            Q q7 = (Q) yVar4;
            q7.getClass();
            q7.i(null, bool4);
        }
    }

    private final void releaseEffects() {
        Equalizer equalizer = this.equalizer;
        if (equalizer != null) {
            try {
                equalizer.setEnabled(false);
            } catch (Throwable th) {
                p064q2.a.b(th);
            }
            try {
                equalizer.release();
            } catch (Throwable th2) {
                p064q2.a.b(th2);
            }
        }
        this.equalizer = null;
        Visualizer visualizer = this.visualizer;
        if (visualizer != null) {
            try {
                visualizer.setEnabled(false);
            } catch (Throwable th3) {
                p064q2.a.b(th3);
            }
            try {
                visualizer.release();
            } catch (Throwable th4) {
                p064q2.a.b(th4);
            }
        }
        this.visualizer = null;
        y yVar = this._active;
        Boolean bool = Boolean.FALSE;
        Q q4 = (Q) yVar;
        q4.getClass();
        q4.i(null, bool);
    }

    public final void applyEqualizer(boolean z3, List<Float> list) {
        E2.l.e("bands", list);
        this.eqEnabled = z3;
        List<Float> listU = p067r2.l.U(list, 5);
        if (listU.size() != 5) {
            listU = m.u(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f));
        }
        this.eqBands = listU;
        Equalizer equalizer = this.equalizer;
        if (equalizer != null) {
            try {
                equalizer.setEnabled(false);
            } catch (Throwable th) {
                p064q2.a.b(th);
            }
            try {
                equalizer.release();
            } catch (Throwable th2) {
                p064q2.a.b(th2);
            }
        }
        this.equalizer = null;
        if (!z3 || this.sessionId == 0) {
            return;
        }
        try {
            Equalizer equalizer2 = new Equalizer(0, this.sessionId);
            short[] bandLevelRange = equalizer2.getBandLevelRange();
            short s3 = bandLevelRange[0];
            short s4 = bandLevelRange[1];
            int numberOfBands = equalizer2.getNumberOfBands();
            if (numberOfBands > 0) {
                int[] iArr = new int[numberOfBands];
                for (int i4 = 0; i4 < numberOfBands; i4++) {
                    iArr[i4] = Integer.MIN_VALUE;
                }
                for (int i5 = 0; i5 < 5; i5++) {
                    int i6 = Log.LOG_LEVEL_OFF;
                    int i7 = 0;
                    for (int i8 = 0; i8 < numberOfBands; i8++) {
                        int iAbs = Math.abs(equalizer2.getCenterFreq((short) i8) - this.uiFrequenciesMilliHz[i5]);
                        if (iAbs < i6) {
                            i7 = i8;
                            i6 = iAbs;
                        }
                    }
                    iArr[i7] = b.C((int) (b.B(this.eqBands.get(i5).floatValue(), -1.0f, 1.0f) * 1200.0f), s3, s4);
                }
                for (int i9 = 0; i9 < numberOfBands; i9++) {
                    int iC = iArr[i9];
                    if (iC == Integer.MIN_VALUE) {
                        iC = b.C(0, s3, s4);
                    }
                    try {
                        equalizer2.setBandLevel((short) i9, (short) iC);
                    } catch (Throwable th3) {
                        p064q2.a.b(th3);
                    }
                }
            }
            equalizer2.setEnabled(true);
            this.equalizer = equalizer2;
        } catch (Throwable th4) {
            p064q2.a.b(th4);
        }
    }

    public final void attachSession(int i4) {
        if (i4 != this.sessionId || i4 == 0) {
            releaseEffects();
            this.sessionId = i4;
            if (i4 != 0) {
                applyEqualizer(this.eqEnabled, this.eqBands);
                refreshVisualizer();
            }
        }
    }

    public final void detachSession() {
        releaseEffects();
        this.sessionId = 0;
        y yVar = this._active;
        Boolean bool = Boolean.FALSE;
        Q q4 = (Q) yVar;
        q4.getClass();
        q4.i(null, bool);
    }

    public final O getActive() {
        return this.active;
    }

    public final O getWaveform() {
        return this.waveform;
    }

    public final void setVisualizerPermission(boolean z3) {
        this.visualizerPermitted = z3;
        refreshVisualizer();
    }

    public final void setVisualizerWanted(boolean z3) {
        this.visualizerWanted = z3;
        refreshVisualizer();
    }
}
