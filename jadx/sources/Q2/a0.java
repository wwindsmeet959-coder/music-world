package Q2;

import J.C0131r0;
import J0.C0148a;
import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import androidx.media3.common.util.Log;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.flac.FlacConstants;
import androidx.media3.extractor.ts.TsExtractor;
import p009c0.AbstractC0514p;
import p081v0.C0897t;
import p090y.D0;
import p090y.I0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a0 extends E2.j implements D2.c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f2941l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a0(int i4, Object obj, Class cls, String str, String str2, int i5, int i6) {
        super(i4, i5, cls, obj, str, str2);
        this.f2941l = i6;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0075  */
    @Override // D2.c
    public final Object invoke(Object obj) {
        C0148a c0148a;
        int i4;
        Integer numValueOf;
        switch (this.f2941l) {
            case 0:
                ((b0) this.f862e).k((Throwable) obj);
                return p064q2.y.f10150a;
            case 1:
                D2.a aVar = (D2.a) obj;
                L.d dVar = ((C0897t) this.f862e).f12068s0;
                if (!dVar.i(aVar)) {
                    dVar.c(aVar);
                }
                return p064q2.y.f10150a;
            case 2:
                int i5 = ((p001a0.b) obj).f5554a;
                C0897t c0897t = (C0897t) this.f862e;
                c0897t.getClass();
                boolean zE = false;
                if (!p001a0.b.a(i5, 7) && !p001a0.b.a(i5, 8)) {
                    Integer numJ = p001a0.d.J(i5);
                    if (numJ == null) {
                        throw new IllegalStateException("Invalid focus direction");
                    }
                    int iIntValue = numJ.intValue();
                    p005b0.d dVarX = c0897t.x();
                    Rect rectC = dVarX != null ? AbstractC0514p.C(dVarX) : null;
                    FocusFinder focusFinder = FocusFinder.getInstance();
                    View viewFindNextFocus = rectC == null ? focusFinder.findNextFocus(c0897t, c0897t.findFocus(), iIntValue) : focusFinder.findNextFocusFromRect(c0897t, rectC, iIntValue);
                    if (viewFindNextFocus != null) {
                        zE = p001a0.d.E(viewFindNextFocus, Integer.valueOf(iIntValue), rectC);
                    }
                }
                return Boolean.valueOf(zE);
            default:
                KeyEvent keyEvent = ((p046m0.c) obj).f8943a;
                p090y.r0 r0Var = (p090y.r0) this.f862e;
                r0Var.getClass();
                boolean z3 = true;
                if (keyEvent.getAction() != 0 || Character.isISOControl(keyEvent.getUnicodeChar())) {
                    c0148a = null;
                } else {
                    p090y.N n4 = r0Var.f12579i;
                    n4.getClass();
                    int unicodeChar = keyEvent.getUnicodeChar();
                    if ((Integer.MIN_VALUE & unicodeChar) != 0) {
                        n4.f12349a = Integer.valueOf(unicodeChar & Log.LOG_LEVEL_OFF);
                        numValueOf = null;
                    } else {
                        Integer num = n4.f12349a;
                        if (num != null) {
                            n4.f12349a = null;
                            int deadChar = KeyCharacterMap.getDeadChar(num.intValue(), unicodeChar);
                            numValueOf = Integer.valueOf(deadChar);
                            if (deadChar == 0) {
                                numValueOf = null;
                            }
                            if (numValueOf == null) {
                                numValueOf = Integer.valueOf(unicodeChar);
                            }
                        } else {
                            numValueOf = Integer.valueOf(unicodeChar);
                        }
                    }
                    if (numValueOf != null) {
                        c0148a = new C0148a(new StringBuilder().appendCodePoint(numValueOf.intValue()).toString(), 1);
                    } else {
                        c0148a = null;
                    }
                }
                C.g0 g0Var = r0Var.f12576f;
                boolean z4 = r0Var.f12574d;
                boolean z5 = false;
                if (c0148a != null) {
                    if (z4) {
                        r0Var.a(p016e1.f.l(c0148a));
                        g0Var.f492a = null;
                    } else {
                        z3 = false;
                    }
                    z5 = z3;
                } else if (p018f.b.f(p046m0.d.X(keyEvent), 2) && (i4 = r0Var.f12580j.i(keyEvent)) != 0) {
                    boolean z6 = true;
                    switch (i4) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case TsExtractor.TS_STREAM_TYPE_H265 /* 36 */:
                        case 37:
                        case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                        case NalUnitUtil.H265_NAL_UNIT_TYPE_PREFIX_SEI /* 39 */:
                        case 40:
                        case 41:
                        case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                        case 43:
                            z6 = false;
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 44:
                        case TsExtractor.TS_STREAM_TYPE_MHAS /* 45 */:
                        case 46:
                        case 47:
                        case 48:
                            if (!z6 || z4) {
                                E2.s sVar = new E2.s();
                                sVar.f877d = true;
                                C0131r0 c0131r0 = new C0131r0(i4, r0Var, sVar);
                                D0 d0D = r0Var.f12571a.d();
                                J0.w wVar = r0Var.f12573c;
                                C.T t4 = new C.T(wVar, r0Var.f12577g, d0D, g0Var);
                                c0131r0.invoke(t4);
                                if (!D0.I.a(t4.f411f, wVar.f2272b) || !E2.l.a(t4.f412g, wVar.f2271a)) {
                                    r0Var.f12581k.invoke(J0.w.a(wVar, t4.f412g, t4.f411f, 4));
                                }
                                I0 i1 = r0Var.f12578h;
                                if (i1 != null) {
                                    i1.f12328f = true;
                                }
                                z5 = sVar.f877d;
                            }
                            break;
                        default:
                            throw null;
                    }
                }
                return Boolean.valueOf(z5);
        }
    }
}
