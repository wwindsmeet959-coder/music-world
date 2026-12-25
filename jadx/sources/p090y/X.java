package p090y;

import A.A;
import A.C0011h;
import A.E;
import A.F;
import A.G;
import A.w;
import C.C0017a;
import C.C0040y;
import C.H;
import C.InterfaceC0030n;
import C.N;
import C.Q;
import C.U;
import C.c0;
import C.f0;
import C.h0;
import C.i0;
import C.r;
import D0.AbstractC0049h;
import D0.B;
import D0.C0045d;
import D0.C0046e;
import D0.C0048g;
import D0.I;
import D0.J;
import D2.c;
import D2.e;
import D2.f;
import F.v;
import I0.AbstractC0095l;
import I0.C0091h;
import I0.InterfaceC0094k;
import I0.s;
import I0.y;
import J.C0103d;
import J.C0116j0;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import J.C0144y;
import J.InterfaceC0102c0;
import J.InterfaceC0124n0;
import J.W;
import J0.D;
import J0.j;
import J0.m;
import J0.x;
import P0.b;
import T.u;
import V.q;
import android.text.Spanned;
import android.view.KeyEvent;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.TextStringSimpleElement;
import androidx.compose.ui.graphics.a;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import androidx.media3.common.C;
import androidx.media3.common.util.Log;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p001a0.h;
import p001a0.p;
import p005b0.d;
import p009c0.AbstractC0514p;
import p009c0.O;
import p013d1.S;
import p053o.C0640a;
import p053o.s0;
import p054o0.C0665a;
import p057p.K;
import p061q.n;
import p064q2.i;
import p065r.C0731p0;
import p065r.T;
import p067r2.t;
import p072t.AbstractC0790n;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;
import p080v.M;
import p081v0.AbstractC0871f0;
import p081v0.I0;
import p081v0.InterfaceC0865c0;
import p081v0.K0;
import p081v0.T0;
import p081v0.U0;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final U f12368a = new U(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0665a f12369b = new C0665a(AnalyticsListener.EVENT_AUDIO_DECODER_INITIALIZED);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final J0 f12370c = new J0(0, 0);

    /* JADX DEBUG: Multi-variable search result rejected for r17v0, resolved type: boolean */
    /* JADX WARN: Code duplicated, block: B:107:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:109:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:110:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:113:0x01eb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:114:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:117:0x0212 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:118:0x0214  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(C0048g c0048g, q qVar, J j4, c cVar, int i4, boolean z3, int i5, int i6, Map map, G g4, C0127p c0127p, int i7) {
        int i8;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        Object objL;
        InterfaceC0102c0 interfaceC0102c0;
        boolean zG;
        Object objL2;
        G g5;
        c0127p.X(-1064305212);
        if ((i7 & 6) == 0) {
            i8 = (c0127p.g(c0048g) ? 4 : 2) | i7;
        } else {
            i8 = i7;
        }
        if ((i7 & 48) == 0) {
            i8 |= c0127p.g(qVar) ? 32 : 16;
        }
        if ((i7 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i8 |= c0127p.g(j4) ? 256 : 128;
        }
        if ((i7 & 3072) == 0) {
            i8 |= c0127p.i(cVar) ? 2048 : 1024;
        }
        if ((i7 & 24576) == 0) {
            i8 |= c0127p.e(i4) ? 16384 : 8192;
        }
        if ((196608 & i7) == 0) {
            i8 |= c0127p.h(z3) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i7) == 0) {
            i8 |= c0127p.e(i5) ? ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i7) == 0) {
            i8 |= c0127p.e(i6) ? 8388608 : 4194304;
        }
        if ((100663296 & i7) == 0) {
            i8 |= c0127p.i(map) ? C.BUFFER_FLAG_NOT_DEPENDED_ON : 33554432;
        }
        int i9 = i8 | 805306368;
        if ((306783379 & i9) == 306783378 && c0127p.C()) {
            c0127p.Q();
            g5 = g4;
        } else {
            w(i6, i5);
            if (c0127p.l(N.f394a) != null) {
                throw new ClassCastException();
            }
            c0127p.V(-1584467526);
            int i10 = 0;
            c0127p.q(false);
            i iVar = AbstractC0925h.f12443a;
            int length = c0048g.f655a.length();
            List list = c0048g.f658d;
            if (list != null) {
                int size = list.size();
                while (true) {
                    if (i10 >= size) {
                        z4 = false;
                        z5 = true;
                        i10 = 0;
                        break;
                    }
                    List list2 = list;
                    C0046e c0046e = (C0046e) list.get(i10);
                    if ((c0046e.f651a instanceof String) && "androidx.compose.foundation.text.inlineContent".equals(c0046e.f654d)) {
                        z4 = false;
                        i10 = AbstractC0049h.c(0, length, c0046e.f652b, c0046e.f653c) ? 1 : 0;
                    }
                    i10++;
                    list = list2;
                }
                boolean zQ = l.Q(c0048g);
                if (i10 == 0 || zQ) {
                    z6 = z4;
                    z7 = z5;
                    c0127p.V(-1583391888);
                    if ((i9 & 14) == 4) {
                        z8 = z7;
                    } else {
                        z8 = z6;
                    }
                    objL = c0127p.L();
                    Object obj = C0119l.f2024a;
                    if (z8 || objL == obj) {
                        objL = C0103d.N(c0048g, W.f1975i);
                        c0127p.f0(objL);
                    }
                    interfaceC0102c0 = (InterfaceC0102c0) objL;
                    C0048g c0048g2 = (C0048g) interfaceC0102c0.getValue();
                    InterfaceC0094k interfaceC0094k = (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i);
                    zG = c0127p.g(interfaceC0102c0);
                    objL2 = c0127p.L();
                    if (zG || objL2 == obj) {
                        objL2 = new C0731p0(interfaceC0102c0, 2);
                        c0127p.f0(objL2);
                    }
                    int i11 = i9 << 6;
                    f(qVar, c0048g2, cVar, i10, map, j4, i4, z3, i5, i6, interfaceC0094k, null, (c) objL2, c0127p, ((i9 >> 3) & 910) | ((i9 >> 12) & 57344) | ((i9 << 9) & 458752) | (3670016 & i11) | (29360128 & i11) | (234881024 & i11) | (i11 & 1879048192), (i9 >> 21) & 896);
                    c0127p.q(z6);
                } else {
                    c0127p.V(-1584294453);
                    q qVarV = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), c0048g, j4, cVar, i4, z3, i5, i6, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                    C0923g c0923g = C0923g.f12438c;
                    int i12 = c0127p.f2059P;
                    q qVarD = V.a.d(c0127p, qVarV);
                    InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                    InterfaceC0812k.f11355c.getClass();
                    D2.a aVar = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(aVar);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, c0923g);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
                    C0103d.V(C0811j.f11349d, c0127p, qVarD);
                    C0809h c0809h = C0811j.f11352g;
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i12))) {
                        p046m0.a.h(i12, c0127p, i12, c0809h);
                    }
                    c0127p.q(true);
                    c0127p.q(false);
                }
                g5 = null;
            } else {
                z4 = false;
            }
            z5 = true;
            boolean zQ2 = l.Q(c0048g);
            if (i10 == 0) {
                z6 = z4;
                z7 = z5;
                c0127p.V(-1583391888);
                if ((i9 & 14) == 4) {
                    z8 = z7;
                } else {
                    z8 = z6;
                }
                objL = c0127p.L();
                Object obj2 = C0119l.f2024a;
                if (z8) {
                    objL = C0103d.N(c0048g, W.f1975i);
                    c0127p.f0(objL);
                } else {
                    objL = C0103d.N(c0048g, W.f1975i);
                    c0127p.f0(objL);
                }
                interfaceC0102c0 = (InterfaceC0102c0) objL;
                C0048g c0048g3 = (C0048g) interfaceC0102c0.getValue();
                InterfaceC0094k interfaceC0094k2 = (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i);
                zG = c0127p.g(interfaceC0102c0);
                objL2 = c0127p.L();
                if (zG) {
                    objL2 = new C0731p0(interfaceC0102c0, 2);
                    c0127p.f0(objL2);
                } else {
                    objL2 = new C0731p0(interfaceC0102c0, 2);
                    c0127p.f0(objL2);
                }
                int i13 = i9 << 6;
                f(qVar, c0048g3, cVar, i10, map, j4, i4, z3, i5, i6, interfaceC0094k2, null, (c) objL2, c0127p, ((i9 >> 3) & 910) | ((i9 >> 12) & 57344) | ((i9 << 9) & 458752) | (3670016 & i13) | (29360128 & i13) | (234881024 & i13) | (i13 & 1879048192), (i9 >> 21) & 896);
                c0127p.q(z6);
            } else {
                z6 = z4;
                z7 = z5;
                c0127p.V(-1583391888);
                if ((i9 & 14) == 4) {
                    z8 = z7;
                } else {
                    z8 = z6;
                }
                objL = c0127p.L();
                Object obj3 = C0119l.f2024a;
                if (z8) {
                    objL = C0103d.N(c0048g, W.f1975i);
                    c0127p.f0(objL);
                } else {
                    objL = C0103d.N(c0048g, W.f1975i);
                    c0127p.f0(objL);
                }
                interfaceC0102c0 = (InterfaceC0102c0) objL;
                C0048g c0048g4 = (C0048g) interfaceC0102c0.getValue();
                InterfaceC0094k interfaceC0094k3 = (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i);
                zG = c0127p.g(interfaceC0102c0);
                objL2 = c0127p.L();
                if (zG) {
                    objL2 = new C0731p0(interfaceC0102c0, 2);
                    c0127p.f0(objL2);
                } else {
                    objL2 = new C0731p0(interfaceC0102c0, 2);
                    c0127p.f0(objL2);
                }
                int i14 = i9 << 6;
                f(qVar, c0048g4, cVar, i10, map, j4, i4, z3, i5, i6, interfaceC0094k3, null, (c) objL2, c0127p, ((i9 >> 3) & 910) | ((i9 >> 12) & 57344) | ((i9 << 9) & 458752) | (3670016 & i14) | (29360128 & i14) | (234881024 & i14) | (i14 & 1879048192), (i9 >> 21) & 896);
                c0127p.q(z6);
            }
            g5 = null;
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0934m(c0048g, qVar, j4, cVar, i4, z3, i5, i6, map, g5, i7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015b  */
    /* JADX WARN: Code duplicated, block: B:103:0x01af  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:107:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:109:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:115:0x0203  */
    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x009a  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00be  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:84:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:94:0x0100  */
    /* JADX WARN: Code duplicated, block: B:97:0x010c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0118  */
    public static final void b(String str, q qVar, J j4, c cVar, int i4, boolean z3, int i5, int i6, G g4, C0127p c0127p, int i7, int i8) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z4;
        int i14;
        int i15;
        int i16;
        int i17;
        G g5;
        c cVar2;
        int i18;
        boolean z5;
        int i19;
        int i20;
        C0127p c0127p2;
        q qVarC;
        int i21;
        C0810i c0810i;
        C0809h c0809h;
        int i22;
        c cVar3;
        int i23;
        boolean z6;
        C0133s0 c0133s0U;
        int i24;
        c0127p.X(-1186827822);
        if ((i7 & 6) == 0) {
            i9 = (c0127p.g(str) ? 4 : 2) | i7;
        } else {
            i9 = i7;
        }
        if ((i7 & 48) == 0) {
            i9 |= c0127p.g(qVar) ? 32 : 16;
        }
        if ((i7 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i9 |= c0127p.g(j4) ? 256 : 128;
        }
        int i25 = i8 & 8;
        if (i25 == 0) {
            if ((i7 & 3072) == 0) {
                i9 |= c0127p.i(cVar) ? 2048 : 1024;
            }
            i10 = i8 & 16;
            if (i10 != 0) {
                if ((i7 & 24576) == 0) {
                    i11 = i4;
                    if (c0127p.e(i11)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i9 |= i12;
                }
                i13 = i8 & 32;
                if (i13 != 0) {
                    if ((196608 & i7) == 0) {
                        z4 = z3;
                        if (c0127p.h(z4)) {
                            i14 = 131072;
                        } else {
                            i14 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i9 |= i14;
                    }
                    if ((1572864 & i7) == 0) {
                        if (c0127p.e(i5)) {
                            i24 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i24 = 524288;
                        }
                        i9 |= i24;
                    }
                    i15 = i8 & 128;
                    if (i15 != 0) {
                        if ((12582912 & i7) == 0) {
                            i16 = i6;
                            if (c0127p.e(i16)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i9 |= i17;
                        }
                        if (((i9 | 100663296) & 38347923) == 38347922 || !c0127p.C()) {
                            g5 = null;
                            if (i25 != 0) {
                                cVar2 = null;
                            } else {
                                cVar2 = cVar;
                            }
                            if (i10 != 0) {
                                i18 = 1;
                            } else {
                                i18 = i11;
                            }
                            if (i13 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                i19 = 1;
                            } else {
                                i19 = i16;
                            }
                            w(i19, i5);
                            if (c0127p.l(N.f394a) != null) {
                                throw new ClassCastException();
                            }
                            c0127p.V(-1588686502);
                            c0127p.q(false);
                            if (cVar2 != null) {
                                c0127p.V(-1588564052);
                                qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                                c0127p.q(false);
                                i20 = i19;
                                c0127p2 = c0127p;
                            } else {
                                c0127p.V(-1587866335);
                                i20 = i19;
                                c0127p2 = c0127p;
                                qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                                c0127p2.q(false);
                            }
                            C0923g c0923g = C0923g.f12438c;
                            i21 = c0127p2.f2059P;
                            q qVarD = V.a.d(c0127p2, qVarC);
                            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                            InterfaceC0812k.f11355c.getClass();
                            c0810i = C0811j.f11347b;
                            c0127p.Z();
                            if (c0127p2.f2058O) {
                                c0127p2.m(c0810i);
                            } else {
                                c0127p.i0();
                            }
                            C0103d.V(C0811j.f11351f, c0127p2, c0923g);
                            C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N);
                            C0103d.V(C0811j.f11349d, c0127p2, qVarD);
                            c0809h = C0811j.f11352g;
                            if (c0127p2.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i21))) {
                                p046m0.a.h(i21, c0127p2, i21, c0809h);
                            }
                            c0127p2.q(true);
                            i22 = i20;
                            cVar3 = cVar2;
                            i23 = i18;
                            z6 = z5;
                        } else {
                            c0127p.Q();
                            cVar3 = cVar;
                            g5 = g4;
                            i23 = i11;
                            z6 = z4;
                            i22 = i16;
                        }
                        c0133s0U = c0127p.u();
                        if (c0133s0U != null) {
                            c0133s0U.f2101d = new C0933l(str, qVar, j4, cVar3, i23, z6, i5, i22, g5, i7, i8);
                        }
                    }
                    i9 |= 12582912;
                    i16 = i6;
                    if (((i9 | 100663296) & 38347923) == 38347922) {
                        g5 = null;
                        if (i25 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i10 != 0) {
                            i18 = 1;
                        } else {
                            i18 = i11;
                        }
                        if (i13 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            i19 = 1;
                        } else {
                            i19 = i16;
                        }
                        w(i19, i5);
                        if (c0127p.l(N.f394a) != null) {
                            throw new ClassCastException();
                        }
                        c0127p.V(-1588686502);
                        c0127p.q(false);
                        if (cVar2 != null) {
                            c0127p.V(-1588564052);
                            qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                            c0127p.q(false);
                            i20 = i19;
                            c0127p2 = c0127p;
                        } else {
                            c0127p.V(-1587866335);
                            i20 = i19;
                            c0127p2 = c0127p;
                            qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                            c0127p2.q(false);
                        }
                        C0923g c0923g2 = C0923g.f12438c;
                        i21 = c0127p2.f2059P;
                        q qVarD2 = V.a.d(c0127p2, qVarC);
                        InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p2.f2058O) {
                            c0127p2.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(C0811j.f11351f, c0127p2, c0923g2);
                        C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N2);
                        C0103d.V(C0811j.f11349d, c0127p2, qVarD2);
                        c0809h = C0811j.f11352g;
                        if (c0127p2.f2058O) {
                            p046m0.a.h(i21, c0127p2, i21, c0809h);
                        } else {
                            p046m0.a.h(i21, c0127p2, i21, c0809h);
                        }
                        c0127p2.q(true);
                        i22 = i20;
                        cVar3 = cVar2;
                        i23 = i18;
                        z6 = z5;
                    } else {
                        g5 = null;
                        if (i25 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i10 != 0) {
                            i18 = 1;
                        } else {
                            i18 = i11;
                        }
                        if (i13 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            i19 = 1;
                        } else {
                            i19 = i16;
                        }
                        w(i19, i5);
                        if (c0127p.l(N.f394a) != null) {
                            throw new ClassCastException();
                        }
                        c0127p.V(-1588686502);
                        c0127p.q(false);
                        if (cVar2 != null) {
                            c0127p.V(-1588564052);
                            qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                            c0127p.q(false);
                            i20 = i19;
                            c0127p2 = c0127p;
                        } else {
                            c0127p.V(-1587866335);
                            i20 = i19;
                            c0127p2 = c0127p;
                            qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                            c0127p2.q(false);
                        }
                        C0923g c0923g3 = C0923g.f12438c;
                        i21 = c0127p2.f2059P;
                        q qVarD3 = V.a.d(c0127p2, qVarC);
                        InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p2.f2058O) {
                            c0127p2.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(C0811j.f11351f, c0127p2, c0923g3);
                        C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N3);
                        C0103d.V(C0811j.f11349d, c0127p2, qVarD3);
                        c0809h = C0811j.f11352g;
                        if (c0127p2.f2058O) {
                            p046m0.a.h(i21, c0127p2, i21, c0809h);
                        } else {
                            p046m0.a.h(i21, c0127p2, i21, c0809h);
                        }
                        c0127p2.q(true);
                        i22 = i20;
                        cVar3 = cVar2;
                        i23 = i18;
                        z6 = z5;
                    }
                    c0133s0U = c0127p.u();
                    if (c0133s0U != null) {
                        c0133s0U.f2101d = new C0933l(str, qVar, j4, cVar3, i23, z6, i5, i22, g5, i7, i8);
                    }
                }
                i9 |= 196608;
                z4 = z3;
                if ((1572864 & i7) == 0) {
                    if (c0127p.e(i5)) {
                        i24 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i24 = 524288;
                    }
                    i9 |= i24;
                }
                i15 = i8 & 128;
                if (i15 != 0) {
                    if ((12582912 & i7) == 0) {
                        i16 = i6;
                        if (c0127p.e(i16)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i9 |= i17;
                    }
                    if (((i9 | 100663296) & 38347923) == 38347922) {
                        g5 = null;
                        if (i25 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i10 != 0) {
                            i18 = 1;
                        } else {
                            i18 = i11;
                        }
                        if (i13 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            i19 = 1;
                        } else {
                            i19 = i16;
                        }
                        w(i19, i5);
                        if (c0127p.l(N.f394a) != null) {
                            throw new ClassCastException();
                        }
                        c0127p.V(-1588686502);
                        c0127p.q(false);
                        if (cVar2 != null) {
                            c0127p.V(-1588564052);
                            qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                            c0127p.q(false);
                            i20 = i19;
                            c0127p2 = c0127p;
                        } else {
                            c0127p.V(-1587866335);
                            i20 = i19;
                            c0127p2 = c0127p;
                            qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                            c0127p2.q(false);
                        }
                        C0923g c0923g4 = C0923g.f12438c;
                        i21 = c0127p2.f2059P;
                        q qVarD4 = V.a.d(c0127p2, qVarC);
                        InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p2.f2058O) {
                            c0127p2.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(C0811j.f11351f, c0127p2, c0923g4);
                        C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N4);
                        C0103d.V(C0811j.f11349d, c0127p2, qVarD4);
                        c0809h = C0811j.f11352g;
                        if (c0127p2.f2058O) {
                            p046m0.a.h(i21, c0127p2, i21, c0809h);
                        } else {
                            p046m0.a.h(i21, c0127p2, i21, c0809h);
                        }
                        c0127p2.q(true);
                        i22 = i20;
                        cVar3 = cVar2;
                        i23 = i18;
                        z6 = z5;
                    } else {
                        g5 = null;
                        if (i25 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i10 != 0) {
                            i18 = 1;
                        } else {
                            i18 = i11;
                        }
                        if (i13 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            i19 = 1;
                        } else {
                            i19 = i16;
                        }
                        w(i19, i5);
                        if (c0127p.l(N.f394a) != null) {
                            throw new ClassCastException();
                        }
                        c0127p.V(-1588686502);
                        c0127p.q(false);
                        if (cVar2 != null) {
                            c0127p.V(-1588564052);
                            qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                            c0127p.q(false);
                            i20 = i19;
                            c0127p2 = c0127p;
                        } else {
                            c0127p.V(-1587866335);
                            i20 = i19;
                            c0127p2 = c0127p;
                            qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                            c0127p2.q(false);
                        }
                        C0923g c0923g5 = C0923g.f12438c;
                        i21 = c0127p2.f2059P;
                        q qVarD5 = V.a.d(c0127p2, qVarC);
                        InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p2.f2058O) {
                            c0127p2.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(C0811j.f11351f, c0127p2, c0923g5);
                        C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N5);
                        C0103d.V(C0811j.f11349d, c0127p2, qVarD5);
                        c0809h = C0811j.f11352g;
                        if (c0127p2.f2058O) {
                            p046m0.a.h(i21, c0127p2, i21, c0809h);
                        } else {
                            p046m0.a.h(i21, c0127p2, i21, c0809h);
                        }
                        c0127p2.q(true);
                        i22 = i20;
                        cVar3 = cVar2;
                        i23 = i18;
                        z6 = z5;
                    }
                    c0133s0U = c0127p.u();
                    if (c0133s0U != null) {
                        c0133s0U.f2101d = new C0933l(str, qVar, j4, cVar3, i23, z6, i5, i22, g5, i7, i8);
                    }
                }
                i9 |= 12582912;
                i16 = i6;
                if (((i9 | 100663296) & 38347923) == 38347922) {
                    g5 = null;
                    if (i25 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i10 != 0) {
                        i18 = 1;
                    } else {
                        i18 = i11;
                    }
                    if (i13 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        i19 = 1;
                    } else {
                        i19 = i16;
                    }
                    w(i19, i5);
                    if (c0127p.l(N.f394a) != null) {
                        throw new ClassCastException();
                    }
                    c0127p.V(-1588686502);
                    c0127p.q(false);
                    if (cVar2 != null) {
                        c0127p.V(-1588564052);
                        qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                        c0127p.q(false);
                        i20 = i19;
                        c0127p2 = c0127p;
                    } else {
                        c0127p.V(-1587866335);
                        i20 = i19;
                        c0127p2 = c0127p;
                        qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                        c0127p2.q(false);
                    }
                    C0923g c0923g6 = C0923g.f12438c;
                    i21 = c0127p2.f2059P;
                    q qVarD6 = V.a.d(c0127p2, qVarC);
                    InterfaceC0124n0 interfaceC0124n0N6 = c0127p.n();
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p2, c0923g6);
                    C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N6);
                    C0103d.V(C0811j.f11349d, c0127p2, qVarD6);
                    c0809h = C0811j.f11352g;
                    if (c0127p2.f2058O) {
                        p046m0.a.h(i21, c0127p2, i21, c0809h);
                    } else {
                        p046m0.a.h(i21, c0127p2, i21, c0809h);
                    }
                    c0127p2.q(true);
                    i22 = i20;
                    cVar3 = cVar2;
                    i23 = i18;
                    z6 = z5;
                } else {
                    g5 = null;
                    if (i25 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i10 != 0) {
                        i18 = 1;
                    } else {
                        i18 = i11;
                    }
                    if (i13 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        i19 = 1;
                    } else {
                        i19 = i16;
                    }
                    w(i19, i5);
                    if (c0127p.l(N.f394a) != null) {
                        throw new ClassCastException();
                    }
                    c0127p.V(-1588686502);
                    c0127p.q(false);
                    if (cVar2 != null) {
                        c0127p.V(-1588564052);
                        qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                        c0127p.q(false);
                        i20 = i19;
                        c0127p2 = c0127p;
                    } else {
                        c0127p.V(-1587866335);
                        i20 = i19;
                        c0127p2 = c0127p;
                        qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                        c0127p2.q(false);
                    }
                    C0923g c0923g7 = C0923g.f12438c;
                    i21 = c0127p2.f2059P;
                    q qVarD7 = V.a.d(c0127p2, qVarC);
                    InterfaceC0124n0 interfaceC0124n0N7 = c0127p.n();
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p2, c0923g7);
                    C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N7);
                    C0103d.V(C0811j.f11349d, c0127p2, qVarD7);
                    c0809h = C0811j.f11352g;
                    if (c0127p2.f2058O) {
                        p046m0.a.h(i21, c0127p2, i21, c0809h);
                    } else {
                        p046m0.a.h(i21, c0127p2, i21, c0809h);
                    }
                    c0127p2.q(true);
                    i22 = i20;
                    cVar3 = cVar2;
                    i23 = i18;
                    z6 = z5;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new C0933l(str, qVar, j4, cVar3, i23, z6, i5, i22, g5, i7, i8);
                }
            }
            i9 |= 24576;
            i11 = i4;
            i13 = i8 & 32;
            if (i13 != 0) {
                if ((196608 & i7) == 0) {
                    z4 = z3;
                    if (c0127p.h(z4)) {
                        i14 = 131072;
                    } else {
                        i14 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i9 |= i14;
                }
                if ((1572864 & i7) == 0) {
                    if (c0127p.e(i5)) {
                        i24 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i24 = 524288;
                    }
                    i9 |= i24;
                }
                i15 = i8 & 128;
                if (i15 != 0) {
                    if ((12582912 & i7) == 0) {
                        i16 = i6;
                        if (c0127p.e(i16)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i9 |= i17;
                    }
                    if (((i9 | 100663296) & 38347923) == 38347922) {
                        g5 = null;
                        if (i25 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i10 != 0) {
                            i18 = 1;
                        } else {
                            i18 = i11;
                        }
                        if (i13 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            i19 = 1;
                        } else {
                            i19 = i16;
                        }
                        w(i19, i5);
                        if (c0127p.l(N.f394a) != null) {
                            throw new ClassCastException();
                        }
                        c0127p.V(-1588686502);
                        c0127p.q(false);
                        if (cVar2 != null) {
                            c0127p.V(-1588564052);
                            qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                            c0127p.q(false);
                            i20 = i19;
                            c0127p2 = c0127p;
                        } else {
                            c0127p.V(-1587866335);
                            i20 = i19;
                            c0127p2 = c0127p;
                            qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                            c0127p2.q(false);
                        }
                        C0923g c0923g8 = C0923g.f12438c;
                        i21 = c0127p2.f2059P;
                        q qVarD8 = V.a.d(c0127p2, qVarC);
                        InterfaceC0124n0 interfaceC0124n0N8 = c0127p.n();
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p2.f2058O) {
                            c0127p2.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(C0811j.f11351f, c0127p2, c0923g8);
                        C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N8);
                        C0103d.V(C0811j.f11349d, c0127p2, qVarD8);
                        c0809h = C0811j.f11352g;
                        if (c0127p2.f2058O) {
                            p046m0.a.h(i21, c0127p2, i21, c0809h);
                        } else {
                            p046m0.a.h(i21, c0127p2, i21, c0809h);
                        }
                        c0127p2.q(true);
                        i22 = i20;
                        cVar3 = cVar2;
                        i23 = i18;
                        z6 = z5;
                    } else {
                        g5 = null;
                        if (i25 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i10 != 0) {
                            i18 = 1;
                        } else {
                            i18 = i11;
                        }
                        if (i13 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            i19 = 1;
                        } else {
                            i19 = i16;
                        }
                        w(i19, i5);
                        if (c0127p.l(N.f394a) != null) {
                            throw new ClassCastException();
                        }
                        c0127p.V(-1588686502);
                        c0127p.q(false);
                        if (cVar2 != null) {
                            c0127p.V(-1588564052);
                            qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                            c0127p.q(false);
                            i20 = i19;
                            c0127p2 = c0127p;
                        } else {
                            c0127p.V(-1587866335);
                            i20 = i19;
                            c0127p2 = c0127p;
                            qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                            c0127p2.q(false);
                        }
                        C0923g c0923g9 = C0923g.f12438c;
                        i21 = c0127p2.f2059P;
                        q qVarD9 = V.a.d(c0127p2, qVarC);
                        InterfaceC0124n0 interfaceC0124n0N9 = c0127p.n();
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p2.f2058O) {
                            c0127p2.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(C0811j.f11351f, c0127p2, c0923g9);
                        C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N9);
                        C0103d.V(C0811j.f11349d, c0127p2, qVarD9);
                        c0809h = C0811j.f11352g;
                        if (c0127p2.f2058O) {
                            p046m0.a.h(i21, c0127p2, i21, c0809h);
                        } else {
                            p046m0.a.h(i21, c0127p2, i21, c0809h);
                        }
                        c0127p2.q(true);
                        i22 = i20;
                        cVar3 = cVar2;
                        i23 = i18;
                        z6 = z5;
                    }
                    c0133s0U = c0127p.u();
                    if (c0133s0U != null) {
                        c0133s0U.f2101d = new C0933l(str, qVar, j4, cVar3, i23, z6, i5, i22, g5, i7, i8);
                    }
                }
                i9 |= 12582912;
                i16 = i6;
                if (((i9 | 100663296) & 38347923) == 38347922) {
                    g5 = null;
                    if (i25 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i10 != 0) {
                        i18 = 1;
                    } else {
                        i18 = i11;
                    }
                    if (i13 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        i19 = 1;
                    } else {
                        i19 = i16;
                    }
                    w(i19, i5);
                    if (c0127p.l(N.f394a) != null) {
                        throw new ClassCastException();
                    }
                    c0127p.V(-1588686502);
                    c0127p.q(false);
                    if (cVar2 != null) {
                        c0127p.V(-1588564052);
                        qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                        c0127p.q(false);
                        i20 = i19;
                        c0127p2 = c0127p;
                    } else {
                        c0127p.V(-1587866335);
                        i20 = i19;
                        c0127p2 = c0127p;
                        qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                        c0127p2.q(false);
                    }
                    C0923g c0923g10 = C0923g.f12438c;
                    i21 = c0127p2.f2059P;
                    q qVarD10 = V.a.d(c0127p2, qVarC);
                    InterfaceC0124n0 interfaceC0124n0N10 = c0127p.n();
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p2, c0923g10);
                    C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N10);
                    C0103d.V(C0811j.f11349d, c0127p2, qVarD10);
                    c0809h = C0811j.f11352g;
                    if (c0127p2.f2058O) {
                        p046m0.a.h(i21, c0127p2, i21, c0809h);
                    } else {
                        p046m0.a.h(i21, c0127p2, i21, c0809h);
                    }
                    c0127p2.q(true);
                    i22 = i20;
                    cVar3 = cVar2;
                    i23 = i18;
                    z6 = z5;
                } else {
                    g5 = null;
                    if (i25 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i10 != 0) {
                        i18 = 1;
                    } else {
                        i18 = i11;
                    }
                    if (i13 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        i19 = 1;
                    } else {
                        i19 = i16;
                    }
                    w(i19, i5);
                    if (c0127p.l(N.f394a) != null) {
                        throw new ClassCastException();
                    }
                    c0127p.V(-1588686502);
                    c0127p.q(false);
                    if (cVar2 != null) {
                        c0127p.V(-1588564052);
                        qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                        c0127p.q(false);
                        i20 = i19;
                        c0127p2 = c0127p;
                    } else {
                        c0127p.V(-1587866335);
                        i20 = i19;
                        c0127p2 = c0127p;
                        qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                        c0127p2.q(false);
                    }
                    C0923g c0923g11 = C0923g.f12438c;
                    i21 = c0127p2.f2059P;
                    q qVarD11 = V.a.d(c0127p2, qVarC);
                    InterfaceC0124n0 interfaceC0124n0N11 = c0127p.n();
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p2, c0923g11);
                    C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N11);
                    C0103d.V(C0811j.f11349d, c0127p2, qVarD11);
                    c0809h = C0811j.f11352g;
                    if (c0127p2.f2058O) {
                        p046m0.a.h(i21, c0127p2, i21, c0809h);
                    } else {
                        p046m0.a.h(i21, c0127p2, i21, c0809h);
                    }
                    c0127p2.q(true);
                    i22 = i20;
                    cVar3 = cVar2;
                    i23 = i18;
                    z6 = z5;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new C0933l(str, qVar, j4, cVar3, i23, z6, i5, i22, g5, i7, i8);
                }
            }
            i9 |= 196608;
            z4 = z3;
            if ((1572864 & i7) == 0) {
                if (c0127p.e(i5)) {
                    i24 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i24 = 524288;
                }
                i9 |= i24;
            }
            i15 = i8 & 128;
            if (i15 != 0) {
                if ((12582912 & i7) == 0) {
                    i16 = i6;
                    if (c0127p.e(i16)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i9 |= i17;
                }
                if (((i9 | 100663296) & 38347923) == 38347922) {
                    g5 = null;
                    if (i25 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i10 != 0) {
                        i18 = 1;
                    } else {
                        i18 = i11;
                    }
                    if (i13 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        i19 = 1;
                    } else {
                        i19 = i16;
                    }
                    w(i19, i5);
                    if (c0127p.l(N.f394a) != null) {
                        throw new ClassCastException();
                    }
                    c0127p.V(-1588686502);
                    c0127p.q(false);
                    if (cVar2 != null) {
                        c0127p.V(-1588564052);
                        qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                        c0127p.q(false);
                        i20 = i19;
                        c0127p2 = c0127p;
                    } else {
                        c0127p.V(-1587866335);
                        i20 = i19;
                        c0127p2 = c0127p;
                        qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                        c0127p2.q(false);
                    }
                    C0923g c0923g12 = C0923g.f12438c;
                    i21 = c0127p2.f2059P;
                    q qVarD12 = V.a.d(c0127p2, qVarC);
                    InterfaceC0124n0 interfaceC0124n0N12 = c0127p.n();
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p2, c0923g12);
                    C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N12);
                    C0103d.V(C0811j.f11349d, c0127p2, qVarD12);
                    c0809h = C0811j.f11352g;
                    if (c0127p2.f2058O) {
                        p046m0.a.h(i21, c0127p2, i21, c0809h);
                    } else {
                        p046m0.a.h(i21, c0127p2, i21, c0809h);
                    }
                    c0127p2.q(true);
                    i22 = i20;
                    cVar3 = cVar2;
                    i23 = i18;
                    z6 = z5;
                } else {
                    g5 = null;
                    if (i25 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i10 != 0) {
                        i18 = 1;
                    } else {
                        i18 = i11;
                    }
                    if (i13 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        i19 = 1;
                    } else {
                        i19 = i16;
                    }
                    w(i19, i5);
                    if (c0127p.l(N.f394a) != null) {
                        throw new ClassCastException();
                    }
                    c0127p.V(-1588686502);
                    c0127p.q(false);
                    if (cVar2 != null) {
                        c0127p.V(-1588564052);
                        qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                        c0127p.q(false);
                        i20 = i19;
                        c0127p2 = c0127p;
                    } else {
                        c0127p.V(-1587866335);
                        i20 = i19;
                        c0127p2 = c0127p;
                        qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                        c0127p2.q(false);
                    }
                    C0923g c0923g13 = C0923g.f12438c;
                    i21 = c0127p2.f2059P;
                    q qVarD13 = V.a.d(c0127p2, qVarC);
                    InterfaceC0124n0 interfaceC0124n0N13 = c0127p.n();
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p2, c0923g13);
                    C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N13);
                    C0103d.V(C0811j.f11349d, c0127p2, qVarD13);
                    c0809h = C0811j.f11352g;
                    if (c0127p2.f2058O) {
                        p046m0.a.h(i21, c0127p2, i21, c0809h);
                    } else {
                        p046m0.a.h(i21, c0127p2, i21, c0809h);
                    }
                    c0127p2.q(true);
                    i22 = i20;
                    cVar3 = cVar2;
                    i23 = i18;
                    z6 = z5;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new C0933l(str, qVar, j4, cVar3, i23, z6, i5, i22, g5, i7, i8);
                }
            }
            i9 |= 12582912;
            i16 = i6;
            if (((i9 | 100663296) & 38347923) == 38347922) {
                g5 = null;
                if (i25 != 0) {
                    cVar2 = null;
                } else {
                    cVar2 = cVar;
                }
                if (i10 != 0) {
                    i18 = 1;
                } else {
                    i18 = i11;
                }
                if (i13 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i15 != 0) {
                    i19 = 1;
                } else {
                    i19 = i16;
                }
                w(i19, i5);
                if (c0127p.l(N.f394a) != null) {
                    throw new ClassCastException();
                }
                c0127p.V(-1588686502);
                c0127p.q(false);
                if (cVar2 != null) {
                    c0127p.V(-1588564052);
                    qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                    c0127p.q(false);
                    i20 = i19;
                    c0127p2 = c0127p;
                } else {
                    c0127p.V(-1587866335);
                    i20 = i19;
                    c0127p2 = c0127p;
                    qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                    c0127p2.q(false);
                }
                C0923g c0923g14 = C0923g.f12438c;
                i21 = c0127p2.f2059P;
                q qVarD14 = V.a.d(c0127p2, qVarC);
                InterfaceC0124n0 interfaceC0124n0N14 = c0127p.n();
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p2.f2058O) {
                    c0127p2.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p2, c0923g14);
                C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N14);
                C0103d.V(C0811j.f11349d, c0127p2, qVarD14);
                c0809h = C0811j.f11352g;
                if (c0127p2.f2058O) {
                    p046m0.a.h(i21, c0127p2, i21, c0809h);
                } else {
                    p046m0.a.h(i21, c0127p2, i21, c0809h);
                }
                c0127p2.q(true);
                i22 = i20;
                cVar3 = cVar2;
                i23 = i18;
                z6 = z5;
            } else {
                g5 = null;
                if (i25 != 0) {
                    cVar2 = null;
                } else {
                    cVar2 = cVar;
                }
                if (i10 != 0) {
                    i18 = 1;
                } else {
                    i18 = i11;
                }
                if (i13 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i15 != 0) {
                    i19 = 1;
                } else {
                    i19 = i16;
                }
                w(i19, i5);
                if (c0127p.l(N.f394a) != null) {
                    throw new ClassCastException();
                }
                c0127p.V(-1588686502);
                c0127p.q(false);
                if (cVar2 != null) {
                    c0127p.V(-1588564052);
                    qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                    c0127p.q(false);
                    i20 = i19;
                    c0127p2 = c0127p;
                } else {
                    c0127p.V(-1587866335);
                    i20 = i19;
                    c0127p2 = c0127p;
                    qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                    c0127p2.q(false);
                }
                C0923g c0923g15 = C0923g.f12438c;
                i21 = c0127p2.f2059P;
                q qVarD15 = V.a.d(c0127p2, qVarC);
                InterfaceC0124n0 interfaceC0124n0N15 = c0127p.n();
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p2.f2058O) {
                    c0127p2.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p2, c0923g15);
                C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N15);
                C0103d.V(C0811j.f11349d, c0127p2, qVarD15);
                c0809h = C0811j.f11352g;
                if (c0127p2.f2058O) {
                    p046m0.a.h(i21, c0127p2, i21, c0809h);
                } else {
                    p046m0.a.h(i21, c0127p2, i21, c0809h);
                }
                c0127p2.q(true);
                i22 = i20;
                cVar3 = cVar2;
                i23 = i18;
                z6 = z5;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new C0933l(str, qVar, j4, cVar3, i23, z6, i5, i22, g5, i7, i8);
            }
        }
        i9 |= 3072;
        i10 = i8 & 16;
        if (i10 != 0) {
            if ((i7 & 24576) == 0) {
                i11 = i4;
                if (c0127p.e(i11)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i9 |= i12;
            }
            i13 = i8 & 32;
            if (i13 != 0) {
                if ((196608 & i7) == 0) {
                    z4 = z3;
                    if (c0127p.h(z4)) {
                        i14 = 131072;
                    } else {
                        i14 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i9 |= i14;
                }
                if ((1572864 & i7) == 0) {
                    if (c0127p.e(i5)) {
                        i24 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i24 = 524288;
                    }
                    i9 |= i24;
                }
                i15 = i8 & 128;
                if (i15 != 0) {
                    if ((12582912 & i7) == 0) {
                        i16 = i6;
                        if (c0127p.e(i16)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i9 |= i17;
                    }
                    if (((i9 | 100663296) & 38347923) == 38347922) {
                        g5 = null;
                        if (i25 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i10 != 0) {
                            i18 = 1;
                        } else {
                            i18 = i11;
                        }
                        if (i13 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            i19 = 1;
                        } else {
                            i19 = i16;
                        }
                        w(i19, i5);
                        if (c0127p.l(N.f394a) != null) {
                            throw new ClassCastException();
                        }
                        c0127p.V(-1588686502);
                        c0127p.q(false);
                        if (cVar2 != null) {
                            c0127p.V(-1588564052);
                            qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                            c0127p.q(false);
                            i20 = i19;
                            c0127p2 = c0127p;
                        } else {
                            c0127p.V(-1587866335);
                            i20 = i19;
                            c0127p2 = c0127p;
                            qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                            c0127p2.q(false);
                        }
                        C0923g c0923g16 = C0923g.f12438c;
                        i21 = c0127p2.f2059P;
                        q qVarD16 = V.a.d(c0127p2, qVarC);
                        InterfaceC0124n0 interfaceC0124n0N16 = c0127p.n();
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p2.f2058O) {
                            c0127p2.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(C0811j.f11351f, c0127p2, c0923g16);
                        C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N16);
                        C0103d.V(C0811j.f11349d, c0127p2, qVarD16);
                        c0809h = C0811j.f11352g;
                        if (c0127p2.f2058O) {
                            p046m0.a.h(i21, c0127p2, i21, c0809h);
                        } else {
                            p046m0.a.h(i21, c0127p2, i21, c0809h);
                        }
                        c0127p2.q(true);
                        i22 = i20;
                        cVar3 = cVar2;
                        i23 = i18;
                        z6 = z5;
                    } else {
                        g5 = null;
                        if (i25 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i10 != 0) {
                            i18 = 1;
                        } else {
                            i18 = i11;
                        }
                        if (i13 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            i19 = 1;
                        } else {
                            i19 = i16;
                        }
                        w(i19, i5);
                        if (c0127p.l(N.f394a) != null) {
                            throw new ClassCastException();
                        }
                        c0127p.V(-1588686502);
                        c0127p.q(false);
                        if (cVar2 != null) {
                            c0127p.V(-1588564052);
                            qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                            c0127p.q(false);
                            i20 = i19;
                            c0127p2 = c0127p;
                        } else {
                            c0127p.V(-1587866335);
                            i20 = i19;
                            c0127p2 = c0127p;
                            qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                            c0127p2.q(false);
                        }
                        C0923g c0923g17 = C0923g.f12438c;
                        i21 = c0127p2.f2059P;
                        q qVarD17 = V.a.d(c0127p2, qVarC);
                        InterfaceC0124n0 interfaceC0124n0N17 = c0127p.n();
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p2.f2058O) {
                            c0127p2.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(C0811j.f11351f, c0127p2, c0923g17);
                        C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N17);
                        C0103d.V(C0811j.f11349d, c0127p2, qVarD17);
                        c0809h = C0811j.f11352g;
                        if (c0127p2.f2058O) {
                            p046m0.a.h(i21, c0127p2, i21, c0809h);
                        } else {
                            p046m0.a.h(i21, c0127p2, i21, c0809h);
                        }
                        c0127p2.q(true);
                        i22 = i20;
                        cVar3 = cVar2;
                        i23 = i18;
                        z6 = z5;
                    }
                    c0133s0U = c0127p.u();
                    if (c0133s0U != null) {
                        c0133s0U.f2101d = new C0933l(str, qVar, j4, cVar3, i23, z6, i5, i22, g5, i7, i8);
                    }
                }
                i9 |= 12582912;
                i16 = i6;
                if (((i9 | 100663296) & 38347923) == 38347922) {
                    g5 = null;
                    if (i25 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i10 != 0) {
                        i18 = 1;
                    } else {
                        i18 = i11;
                    }
                    if (i13 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        i19 = 1;
                    } else {
                        i19 = i16;
                    }
                    w(i19, i5);
                    if (c0127p.l(N.f394a) != null) {
                        throw new ClassCastException();
                    }
                    c0127p.V(-1588686502);
                    c0127p.q(false);
                    if (cVar2 != null) {
                        c0127p.V(-1588564052);
                        qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                        c0127p.q(false);
                        i20 = i19;
                        c0127p2 = c0127p;
                    } else {
                        c0127p.V(-1587866335);
                        i20 = i19;
                        c0127p2 = c0127p;
                        qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                        c0127p2.q(false);
                    }
                    C0923g c0923g18 = C0923g.f12438c;
                    i21 = c0127p2.f2059P;
                    q qVarD18 = V.a.d(c0127p2, qVarC);
                    InterfaceC0124n0 interfaceC0124n0N18 = c0127p.n();
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p2, c0923g18);
                    C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N18);
                    C0103d.V(C0811j.f11349d, c0127p2, qVarD18);
                    c0809h = C0811j.f11352g;
                    if (c0127p2.f2058O) {
                        p046m0.a.h(i21, c0127p2, i21, c0809h);
                    } else {
                        p046m0.a.h(i21, c0127p2, i21, c0809h);
                    }
                    c0127p2.q(true);
                    i22 = i20;
                    cVar3 = cVar2;
                    i23 = i18;
                    z6 = z5;
                } else {
                    g5 = null;
                    if (i25 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i10 != 0) {
                        i18 = 1;
                    } else {
                        i18 = i11;
                    }
                    if (i13 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        i19 = 1;
                    } else {
                        i19 = i16;
                    }
                    w(i19, i5);
                    if (c0127p.l(N.f394a) != null) {
                        throw new ClassCastException();
                    }
                    c0127p.V(-1588686502);
                    c0127p.q(false);
                    if (cVar2 != null) {
                        c0127p.V(-1588564052);
                        qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                        c0127p.q(false);
                        i20 = i19;
                        c0127p2 = c0127p;
                    } else {
                        c0127p.V(-1587866335);
                        i20 = i19;
                        c0127p2 = c0127p;
                        qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                        c0127p2.q(false);
                    }
                    C0923g c0923g19 = C0923g.f12438c;
                    i21 = c0127p2.f2059P;
                    q qVarD19 = V.a.d(c0127p2, qVarC);
                    InterfaceC0124n0 interfaceC0124n0N19 = c0127p.n();
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p2, c0923g19);
                    C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N19);
                    C0103d.V(C0811j.f11349d, c0127p2, qVarD19);
                    c0809h = C0811j.f11352g;
                    if (c0127p2.f2058O) {
                        p046m0.a.h(i21, c0127p2, i21, c0809h);
                    } else {
                        p046m0.a.h(i21, c0127p2, i21, c0809h);
                    }
                    c0127p2.q(true);
                    i22 = i20;
                    cVar3 = cVar2;
                    i23 = i18;
                    z6 = z5;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new C0933l(str, qVar, j4, cVar3, i23, z6, i5, i22, g5, i7, i8);
                }
            }
            i9 |= 196608;
            z4 = z3;
            if ((1572864 & i7) == 0) {
                if (c0127p.e(i5)) {
                    i24 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i24 = 524288;
                }
                i9 |= i24;
            }
            i15 = i8 & 128;
            if (i15 != 0) {
                if ((12582912 & i7) == 0) {
                    i16 = i6;
                    if (c0127p.e(i16)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i9 |= i17;
                }
                if (((i9 | 100663296) & 38347923) == 38347922) {
                    g5 = null;
                    if (i25 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i10 != 0) {
                        i18 = 1;
                    } else {
                        i18 = i11;
                    }
                    if (i13 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        i19 = 1;
                    } else {
                        i19 = i16;
                    }
                    w(i19, i5);
                    if (c0127p.l(N.f394a) != null) {
                        throw new ClassCastException();
                    }
                    c0127p.V(-1588686502);
                    c0127p.q(false);
                    if (cVar2 != null) {
                        c0127p.V(-1588564052);
                        qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                        c0127p.q(false);
                        i20 = i19;
                        c0127p2 = c0127p;
                    } else {
                        c0127p.V(-1587866335);
                        i20 = i19;
                        c0127p2 = c0127p;
                        qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                        c0127p2.q(false);
                    }
                    C0923g c0923g110 = C0923g.f12438c;
                    i21 = c0127p2.f2059P;
                    q qVarD110 = V.a.d(c0127p2, qVarC);
                    InterfaceC0124n0 interfaceC0124n0N110 = c0127p.n();
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p2, c0923g110);
                    C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N110);
                    C0103d.V(C0811j.f11349d, c0127p2, qVarD110);
                    c0809h = C0811j.f11352g;
                    if (c0127p2.f2058O) {
                        p046m0.a.h(i21, c0127p2, i21, c0809h);
                    } else {
                        p046m0.a.h(i21, c0127p2, i21, c0809h);
                    }
                    c0127p2.q(true);
                    i22 = i20;
                    cVar3 = cVar2;
                    i23 = i18;
                    z6 = z5;
                } else {
                    g5 = null;
                    if (i25 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i10 != 0) {
                        i18 = 1;
                    } else {
                        i18 = i11;
                    }
                    if (i13 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        i19 = 1;
                    } else {
                        i19 = i16;
                    }
                    w(i19, i5);
                    if (c0127p.l(N.f394a) != null) {
                        throw new ClassCastException();
                    }
                    c0127p.V(-1588686502);
                    c0127p.q(false);
                    if (cVar2 != null) {
                        c0127p.V(-1588564052);
                        qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                        c0127p.q(false);
                        i20 = i19;
                        c0127p2 = c0127p;
                    } else {
                        c0127p.V(-1587866335);
                        i20 = i19;
                        c0127p2 = c0127p;
                        qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                        c0127p2.q(false);
                    }
                    C0923g c0923g111 = C0923g.f12438c;
                    i21 = c0127p2.f2059P;
                    q qVarD111 = V.a.d(c0127p2, qVarC);
                    InterfaceC0124n0 interfaceC0124n0N111 = c0127p.n();
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p2, c0923g111);
                    C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N111);
                    C0103d.V(C0811j.f11349d, c0127p2, qVarD111);
                    c0809h = C0811j.f11352g;
                    if (c0127p2.f2058O) {
                        p046m0.a.h(i21, c0127p2, i21, c0809h);
                    } else {
                        p046m0.a.h(i21, c0127p2, i21, c0809h);
                    }
                    c0127p2.q(true);
                    i22 = i20;
                    cVar3 = cVar2;
                    i23 = i18;
                    z6 = z5;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new C0933l(str, qVar, j4, cVar3, i23, z6, i5, i22, g5, i7, i8);
                }
            }
            i9 |= 12582912;
            i16 = i6;
            if (((i9 | 100663296) & 38347923) == 38347922) {
                g5 = null;
                if (i25 != 0) {
                    cVar2 = null;
                } else {
                    cVar2 = cVar;
                }
                if (i10 != 0) {
                    i18 = 1;
                } else {
                    i18 = i11;
                }
                if (i13 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i15 != 0) {
                    i19 = 1;
                } else {
                    i19 = i16;
                }
                w(i19, i5);
                if (c0127p.l(N.f394a) != null) {
                    throw new ClassCastException();
                }
                c0127p.V(-1588686502);
                c0127p.q(false);
                if (cVar2 != null) {
                    c0127p.V(-1588564052);
                    qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                    c0127p.q(false);
                    i20 = i19;
                    c0127p2 = c0127p;
                } else {
                    c0127p.V(-1587866335);
                    i20 = i19;
                    c0127p2 = c0127p;
                    qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                    c0127p2.q(false);
                }
                C0923g c0923g112 = C0923g.f12438c;
                i21 = c0127p2.f2059P;
                q qVarD112 = V.a.d(c0127p2, qVarC);
                InterfaceC0124n0 interfaceC0124n0N112 = c0127p.n();
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p2.f2058O) {
                    c0127p2.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p2, c0923g112);
                C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N112);
                C0103d.V(C0811j.f11349d, c0127p2, qVarD112);
                c0809h = C0811j.f11352g;
                if (c0127p2.f2058O) {
                    p046m0.a.h(i21, c0127p2, i21, c0809h);
                } else {
                    p046m0.a.h(i21, c0127p2, i21, c0809h);
                }
                c0127p2.q(true);
                i22 = i20;
                cVar3 = cVar2;
                i23 = i18;
                z6 = z5;
            } else {
                g5 = null;
                if (i25 != 0) {
                    cVar2 = null;
                } else {
                    cVar2 = cVar;
                }
                if (i10 != 0) {
                    i18 = 1;
                } else {
                    i18 = i11;
                }
                if (i13 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i15 != 0) {
                    i19 = 1;
                } else {
                    i19 = i16;
                }
                w(i19, i5);
                if (c0127p.l(N.f394a) != null) {
                    throw new ClassCastException();
                }
                c0127p.V(-1588686502);
                c0127p.q(false);
                if (cVar2 != null) {
                    c0127p.V(-1588564052);
                    qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                    c0127p.q(false);
                    i20 = i19;
                    c0127p2 = c0127p;
                } else {
                    c0127p.V(-1587866335);
                    i20 = i19;
                    c0127p2 = c0127p;
                    qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                    c0127p2.q(false);
                }
                C0923g c0923g113 = C0923g.f12438c;
                i21 = c0127p2.f2059P;
                q qVarD113 = V.a.d(c0127p2, qVarC);
                InterfaceC0124n0 interfaceC0124n0N113 = c0127p.n();
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p2.f2058O) {
                    c0127p2.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p2, c0923g113);
                C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N113);
                C0103d.V(C0811j.f11349d, c0127p2, qVarD113);
                c0809h = C0811j.f11352g;
                if (c0127p2.f2058O) {
                    p046m0.a.h(i21, c0127p2, i21, c0809h);
                } else {
                    p046m0.a.h(i21, c0127p2, i21, c0809h);
                }
                c0127p2.q(true);
                i22 = i20;
                cVar3 = cVar2;
                i23 = i18;
                z6 = z5;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new C0933l(str, qVar, j4, cVar3, i23, z6, i5, i22, g5, i7, i8);
            }
        }
        i9 |= 24576;
        i11 = i4;
        i13 = i8 & 32;
        if (i13 != 0) {
            if ((196608 & i7) == 0) {
                z4 = z3;
                if (c0127p.h(z4)) {
                    i14 = 131072;
                } else {
                    i14 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i9 |= i14;
            }
            if ((1572864 & i7) == 0) {
                if (c0127p.e(i5)) {
                    i24 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i24 = 524288;
                }
                i9 |= i24;
            }
            i15 = i8 & 128;
            if (i15 != 0) {
                if ((12582912 & i7) == 0) {
                    i16 = i6;
                    if (c0127p.e(i16)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i9 |= i17;
                }
                if (((i9 | 100663296) & 38347923) == 38347922) {
                    g5 = null;
                    if (i25 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i10 != 0) {
                        i18 = 1;
                    } else {
                        i18 = i11;
                    }
                    if (i13 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        i19 = 1;
                    } else {
                        i19 = i16;
                    }
                    w(i19, i5);
                    if (c0127p.l(N.f394a) != null) {
                        throw new ClassCastException();
                    }
                    c0127p.V(-1588686502);
                    c0127p.q(false);
                    if (cVar2 != null) {
                        c0127p.V(-1588564052);
                        qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                        c0127p.q(false);
                        i20 = i19;
                        c0127p2 = c0127p;
                    } else {
                        c0127p.V(-1587866335);
                        i20 = i19;
                        c0127p2 = c0127p;
                        qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                        c0127p2.q(false);
                    }
                    C0923g c0923g114 = C0923g.f12438c;
                    i21 = c0127p2.f2059P;
                    q qVarD114 = V.a.d(c0127p2, qVarC);
                    InterfaceC0124n0 interfaceC0124n0N114 = c0127p.n();
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p2, c0923g114);
                    C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N114);
                    C0103d.V(C0811j.f11349d, c0127p2, qVarD114);
                    c0809h = C0811j.f11352g;
                    if (c0127p2.f2058O) {
                        p046m0.a.h(i21, c0127p2, i21, c0809h);
                    } else {
                        p046m0.a.h(i21, c0127p2, i21, c0809h);
                    }
                    c0127p2.q(true);
                    i22 = i20;
                    cVar3 = cVar2;
                    i23 = i18;
                    z6 = z5;
                } else {
                    g5 = null;
                    if (i25 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i10 != 0) {
                        i18 = 1;
                    } else {
                        i18 = i11;
                    }
                    if (i13 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        i19 = 1;
                    } else {
                        i19 = i16;
                    }
                    w(i19, i5);
                    if (c0127p.l(N.f394a) != null) {
                        throw new ClassCastException();
                    }
                    c0127p.V(-1588686502);
                    c0127p.q(false);
                    if (cVar2 != null) {
                        c0127p.V(-1588564052);
                        qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                        c0127p.q(false);
                        i20 = i19;
                        c0127p2 = c0127p;
                    } else {
                        c0127p.V(-1587866335);
                        i20 = i19;
                        c0127p2 = c0127p;
                        qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                        c0127p2.q(false);
                    }
                    C0923g c0923g115 = C0923g.f12438c;
                    i21 = c0127p2.f2059P;
                    q qVarD115 = V.a.d(c0127p2, qVarC);
                    InterfaceC0124n0 interfaceC0124n0N115 = c0127p.n();
                    InterfaceC0812k.f11355c.getClass();
                    c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p2, c0923g115);
                    C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N115);
                    C0103d.V(C0811j.f11349d, c0127p2, qVarD115);
                    c0809h = C0811j.f11352g;
                    if (c0127p2.f2058O) {
                        p046m0.a.h(i21, c0127p2, i21, c0809h);
                    } else {
                        p046m0.a.h(i21, c0127p2, i21, c0809h);
                    }
                    c0127p2.q(true);
                    i22 = i20;
                    cVar3 = cVar2;
                    i23 = i18;
                    z6 = z5;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new C0933l(str, qVar, j4, cVar3, i23, z6, i5, i22, g5, i7, i8);
                }
            }
            i9 |= 12582912;
            i16 = i6;
            if (((i9 | 100663296) & 38347923) == 38347922) {
                g5 = null;
                if (i25 != 0) {
                    cVar2 = null;
                } else {
                    cVar2 = cVar;
                }
                if (i10 != 0) {
                    i18 = 1;
                } else {
                    i18 = i11;
                }
                if (i13 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i15 != 0) {
                    i19 = 1;
                } else {
                    i19 = i16;
                }
                w(i19, i5);
                if (c0127p.l(N.f394a) != null) {
                    throw new ClassCastException();
                }
                c0127p.V(-1588686502);
                c0127p.q(false);
                if (cVar2 != null) {
                    c0127p.V(-1588564052);
                    qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                    c0127p.q(false);
                    i20 = i19;
                    c0127p2 = c0127p;
                } else {
                    c0127p.V(-1587866335);
                    i20 = i19;
                    c0127p2 = c0127p;
                    qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                    c0127p2.q(false);
                }
                C0923g c0923g116 = C0923g.f12438c;
                i21 = c0127p2.f2059P;
                q qVarD116 = V.a.d(c0127p2, qVarC);
                InterfaceC0124n0 interfaceC0124n0N116 = c0127p.n();
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p2.f2058O) {
                    c0127p2.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p2, c0923g116);
                C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N116);
                C0103d.V(C0811j.f11349d, c0127p2, qVarD116);
                c0809h = C0811j.f11352g;
                if (c0127p2.f2058O) {
                    p046m0.a.h(i21, c0127p2, i21, c0809h);
                } else {
                    p046m0.a.h(i21, c0127p2, i21, c0809h);
                }
                c0127p2.q(true);
                i22 = i20;
                cVar3 = cVar2;
                i23 = i18;
                z6 = z5;
            } else {
                g5 = null;
                if (i25 != 0) {
                    cVar2 = null;
                } else {
                    cVar2 = cVar;
                }
                if (i10 != 0) {
                    i18 = 1;
                } else {
                    i18 = i11;
                }
                if (i13 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i15 != 0) {
                    i19 = 1;
                } else {
                    i19 = i16;
                }
                w(i19, i5);
                if (c0127p.l(N.f394a) != null) {
                    throw new ClassCastException();
                }
                c0127p.V(-1588686502);
                c0127p.q(false);
                if (cVar2 != null) {
                    c0127p.V(-1588564052);
                    qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                    c0127p.q(false);
                    i20 = i19;
                    c0127p2 = c0127p;
                } else {
                    c0127p.V(-1587866335);
                    i20 = i19;
                    c0127p2 = c0127p;
                    qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                    c0127p2.q(false);
                }
                C0923g c0923g117 = C0923g.f12438c;
                i21 = c0127p2.f2059P;
                q qVarD117 = V.a.d(c0127p2, qVarC);
                InterfaceC0124n0 interfaceC0124n0N117 = c0127p.n();
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p2.f2058O) {
                    c0127p2.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p2, c0923g117);
                C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N117);
                C0103d.V(C0811j.f11349d, c0127p2, qVarD117);
                c0809h = C0811j.f11352g;
                if (c0127p2.f2058O) {
                    p046m0.a.h(i21, c0127p2, i21, c0809h);
                } else {
                    p046m0.a.h(i21, c0127p2, i21, c0809h);
                }
                c0127p2.q(true);
                i22 = i20;
                cVar3 = cVar2;
                i23 = i18;
                z6 = z5;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new C0933l(str, qVar, j4, cVar3, i23, z6, i5, i22, g5, i7, i8);
            }
        }
        i9 |= 196608;
        z4 = z3;
        if ((1572864 & i7) == 0) {
            if (c0127p.e(i5)) {
                i24 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i24 = 524288;
            }
            i9 |= i24;
        }
        i15 = i8 & 128;
        if (i15 != 0) {
            if ((12582912 & i7) == 0) {
                i16 = i6;
                if (c0127p.e(i16)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i9 |= i17;
            }
            if (((i9 | 100663296) & 38347923) == 38347922) {
                g5 = null;
                if (i25 != 0) {
                    cVar2 = null;
                } else {
                    cVar2 = cVar;
                }
                if (i10 != 0) {
                    i18 = 1;
                } else {
                    i18 = i11;
                }
                if (i13 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i15 != 0) {
                    i19 = 1;
                } else {
                    i19 = i16;
                }
                w(i19, i5);
                if (c0127p.l(N.f394a) != null) {
                    throw new ClassCastException();
                }
                c0127p.V(-1588686502);
                c0127p.q(false);
                if (cVar2 != null) {
                    c0127p.V(-1588564052);
                    qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                    c0127p.q(false);
                    i20 = i19;
                    c0127p2 = c0127p;
                } else {
                    c0127p.V(-1587866335);
                    i20 = i19;
                    c0127p2 = c0127p;
                    qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                    c0127p2.q(false);
                }
                C0923g c0923g118 = C0923g.f12438c;
                i21 = c0127p2.f2059P;
                q qVarD118 = V.a.d(c0127p2, qVarC);
                InterfaceC0124n0 interfaceC0124n0N118 = c0127p.n();
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p2.f2058O) {
                    c0127p2.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p2, c0923g118);
                C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N118);
                C0103d.V(C0811j.f11349d, c0127p2, qVarD118);
                c0809h = C0811j.f11352g;
                if (c0127p2.f2058O) {
                    p046m0.a.h(i21, c0127p2, i21, c0809h);
                } else {
                    p046m0.a.h(i21, c0127p2, i21, c0809h);
                }
                c0127p2.q(true);
                i22 = i20;
                cVar3 = cVar2;
                i23 = i18;
                z6 = z5;
            } else {
                g5 = null;
                if (i25 != 0) {
                    cVar2 = null;
                } else {
                    cVar2 = cVar;
                }
                if (i10 != 0) {
                    i18 = 1;
                } else {
                    i18 = i11;
                }
                if (i13 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i15 != 0) {
                    i19 = 1;
                } else {
                    i19 = i16;
                }
                w(i19, i5);
                if (c0127p.l(N.f394a) != null) {
                    throw new ClassCastException();
                }
                c0127p.V(-1588686502);
                c0127p.q(false);
                if (cVar2 != null) {
                    c0127p.V(-1588564052);
                    qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                    c0127p.q(false);
                    i20 = i19;
                    c0127p2 = c0127p;
                } else {
                    c0127p.V(-1587866335);
                    i20 = i19;
                    c0127p2 = c0127p;
                    qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                    c0127p2.q(false);
                }
                C0923g c0923g119 = C0923g.f12438c;
                i21 = c0127p2.f2059P;
                q qVarD119 = V.a.d(c0127p2, qVarC);
                InterfaceC0124n0 interfaceC0124n0N119 = c0127p.n();
                InterfaceC0812k.f11355c.getClass();
                c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p2.f2058O) {
                    c0127p2.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p2, c0923g119);
                C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N119);
                C0103d.V(C0811j.f11349d, c0127p2, qVarD119);
                c0809h = C0811j.f11352g;
                if (c0127p2.f2058O) {
                    p046m0.a.h(i21, c0127p2, i21, c0809h);
                } else {
                    p046m0.a.h(i21, c0127p2, i21, c0809h);
                }
                c0127p2.q(true);
                i22 = i20;
                cVar3 = cVar2;
                i23 = i18;
                z6 = z5;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new C0933l(str, qVar, j4, cVar3, i23, z6, i5, i22, g5, i7, i8);
            }
        }
        i9 |= 12582912;
        i16 = i6;
        if (((i9 | 100663296) & 38347923) == 38347922) {
            g5 = null;
            if (i25 != 0) {
                cVar2 = null;
            } else {
                cVar2 = cVar;
            }
            if (i10 != 0) {
                i18 = 1;
            } else {
                i18 = i11;
            }
            if (i13 != 0) {
                z5 = true;
            } else {
                z5 = z4;
            }
            if (i15 != 0) {
                i19 = 1;
            } else {
                i19 = i16;
            }
            w(i19, i5);
            if (c0127p.l(N.f394a) != null) {
                throw new ClassCastException();
            }
            c0127p.V(-1588686502);
            c0127p.q(false);
            if (cVar2 != null) {
                c0127p.V(-1588564052);
                qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                c0127p.q(false);
                i20 = i19;
                c0127p2 = c0127p;
            } else {
                c0127p.V(-1587866335);
                i20 = i19;
                c0127p2 = c0127p;
                qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                c0127p2.q(false);
            }
            C0923g c0923g1110 = C0923g.f12438c;
            i21 = c0127p2.f2059P;
            q qVarD1110 = V.a.d(c0127p2, qVarC);
            InterfaceC0124n0 interfaceC0124n0N1110 = c0127p.n();
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p2.f2058O) {
                c0127p2.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p2, c0923g1110);
            C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N1110);
            C0103d.V(C0811j.f11349d, c0127p2, qVarD1110);
            c0809h = C0811j.f11352g;
            if (c0127p2.f2058O) {
                p046m0.a.h(i21, c0127p2, i21, c0809h);
            } else {
                p046m0.a.h(i21, c0127p2, i21, c0809h);
            }
            c0127p2.q(true);
            i22 = i20;
            cVar3 = cVar2;
            i23 = i18;
            z6 = z5;
        } else {
            g5 = null;
            if (i25 != 0) {
                cVar2 = null;
            } else {
                cVar2 = cVar;
            }
            if (i10 != 0) {
                i18 = 1;
            } else {
                i18 = i11;
            }
            if (i13 != 0) {
                z5 = true;
            } else {
                z5 = z4;
            }
            if (i15 != 0) {
                i19 = 1;
            } else {
                i19 = i16;
            }
            w(i19, i5);
            if (c0127p.l(N.f394a) != null) {
                throw new ClassCastException();
            }
            c0127p.V(-1588686502);
            c0127p.q(false);
            if (cVar2 != null) {
                c0127p.V(-1588564052);
                qVarC = v(a.b(qVar, 0.0f, 0.0f, null, false, 131071), new C0048g(str, null, 6), j4, cVar2, i18, z5, i5, i19, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), null, null, null, null);
                c0127p.q(false);
                i20 = i19;
                c0127p2 = c0127p;
            } else {
                c0127p.V(-1587866335);
                i20 = i19;
                c0127p2 = c0127p;
                qVarC = a.b(qVar, 0.0f, 0.0f, null, false, 131071).c(new TextStringSimpleElement(str, j4, (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i), i18, z5, i5, i20, null));
                c0127p2.q(false);
            }
            C0923g c0923g1111 = C0923g.f12438c;
            i21 = c0127p2.f2059P;
            q qVarD1111 = V.a.d(c0127p2, qVarC);
            InterfaceC0124n0 interfaceC0124n0N1111 = c0127p.n();
            InterfaceC0812k.f11355c.getClass();
            c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p2.f2058O) {
                c0127p2.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p2, c0923g1111);
            C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N1111);
            C0103d.V(C0811j.f11349d, c0127p2, qVarD1111);
            c0809h = C0811j.f11352g;
            if (c0127p2.f2058O) {
                p046m0.a.h(i21, c0127p2, i21, c0809h);
            } else {
                p046m0.a.h(i21, c0127p2, i21, c0809h);
            }
            c0127p2.q(true);
            i22 = i20;
            cVar3 = cVar2;
            i23 = i18;
            z6 = z5;
        }
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0933l(str, qVar, j4, cVar3, i23, z6, i5, i22, g5, i7, i8);
        }
    }

    public static final void c(C.X x3, R.a aVar, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-1985516685);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(x3) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(aVar) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            Object objL = c0127p.L();
            W w3 = C0119l.f2024a;
            if (objL == w3) {
                objL = new n();
                c0127p.f0(objL);
            }
            n nVar = (n) objL;
            Object objL2 = c0127p.L();
            if (objL2 == w3) {
                objL2 = new K(14, nVar);
                c0127p.f0(objL2);
            }
            S.b(nVar, (D2.a) objL2, new w(x3, nVar, 2), null, x3.h(), aVar, c0127p, ((i5 << 12) & 458752) | 54);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new Q(i4, 12, x3, aVar);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:436:0x0a2c */
    /* JADX WARN: Code duplicated, block: B:203:0x0415  */
    /* JADX WARN: Code duplicated, block: B:206:0x043e  */
    /* JADX WARN: Code duplicated, block: B:208:0x0448  */
    /* JADX WARN: Code duplicated, block: B:210:0x0454  */
    /* JADX WARN: Code duplicated, block: B:211:0x0466  */
    /* JADX WARN: Code duplicated, block: B:214:0x046b  */
    /* JADX WARN: Code duplicated, block: B:215:0x0474  */
    /* JADX WARN: Code duplicated, block: B:217:0x047c  */
    /* JADX WARN: Code duplicated, block: B:220:0x0490 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:224:0x0497  */
    /* JADX WARN: Code duplicated, block: B:227:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:230:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:233:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:235:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:238:0x04db  */
    /* JADX WARN: Code duplicated, block: B:241:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:244:0x0541  */
    /* JADX WARN: Code duplicated, block: B:247:0x0558  */
    /* JADX WARN: Code duplicated, block: B:250:0x0573  */
    /* JADX WARN: Code duplicated, block: B:251:0x0576  */
    /* JADX WARN: Code duplicated, block: B:254:0x0582  */
    /* JADX WARN: Code duplicated, block: B:255:0x0585  */
    /* JADX WARN: Code duplicated, block: B:258:0x0598  */
    /* JADX WARN: Code duplicated, block: B:259:0x059a  */
    /* JADX WARN: Code duplicated, block: B:262:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:266:0x05b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:269:0x05c2 A[PHI: r23
      0x05c2: PHI (r23v5 V.n) = (r23v6 V.n), (r23v8 V.n) binds: [B:268:0x05c0, B:265:0x05b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:270:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:273:0x05e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:276:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:279:0x0647 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:281:0x064b  */
    /* JADX WARN: Code duplicated, block: B:284:0x0677  */
    /* JADX WARN: Code duplicated, block: B:286:0x067d  */
    /* JADX WARN: Code duplicated, block: B:292:0x068b  */
    /* JADX WARN: Code duplicated, block: B:295:0x0690  */
    /* JADX WARN: Code duplicated, block: B:296:0x069b  */
    /* JADX WARN: Code duplicated, block: B:300:0x06cc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:301:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:304:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:305:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:308:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:309:0x0700  */
    /* JADX WARN: Code duplicated, block: B:312:0x0714 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:315:0x071f  */
    /* JADX WARN: Code duplicated, block: B:318:0x073e  */
    /* JADX WARN: Code duplicated, block: B:319:0x074a  */
    /* JADX WARN: Code duplicated, block: B:322:0x076e  */
    /* JADX WARN: Code duplicated, block: B:323:0x0770  */
    /* JADX WARN: Code duplicated, block: B:326:0x077f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:329:0x0785  */
    /* JADX WARN: Code duplicated, block: B:332:0x079f  */
    /* JADX WARN: Code duplicated, block: B:333:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:336:0x07b2  */
    /* JADX WARN: Code duplicated, block: B:337:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:340:0x07c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:343:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:346:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:347:0x07f8  */
    /* JADX WARN: Code duplicated, block: B:350:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:351:0x0800  */
    /* JADX WARN: Code duplicated, block: B:354:0x080e  */
    /* JADX WARN: Code duplicated, block: B:355:0x0810  */
    /* JADX WARN: Code duplicated, block: B:358:0x082b  */
    /* JADX WARN: Code duplicated, block: B:360:0x0831  */
    /* JADX WARN: Code duplicated, block: B:366:0x083f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:369:0x084c  */
    /* JADX WARN: Code duplicated, block: B:372:0x087c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:381:0x08ab  */
    /* JADX WARN: Code duplicated, block: B:384:0x08b0  */
    /* JADX WARN: Code duplicated, block: B:386:0x08c4  */
    /* JADX WARN: Code duplicated, block: B:389:0x08d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:390:0x08db  */
    /* JADX WARN: Code duplicated, block: B:393:0x08f7  */
    /* JADX WARN: Code duplicated, block: B:394:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:397:0x0903  */
    /* JADX WARN: Code duplicated, block: B:399:0x0909  */
    /* JADX WARN: Code duplicated, block: B:405:0x0917 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:408:0x091f  */
    /* JADX WARN: Code duplicated, block: B:411:0x0946  */
    /* JADX WARN: Code duplicated, block: B:412:0x0949  */
    /* JADX WARN: Code duplicated, block: B:415:0x0988  */
    /* JADX WARN: Code duplicated, block: B:417:0x098e  */
    /* JADX WARN: Code duplicated, block: B:423:0x09a4  */
    /* JADX WARN: Code duplicated, block: B:425:0x09a8  */
    /* JADX WARN: Code duplicated, block: B:428:0x0a0b  */
    /* JADX WARN: Code duplicated, block: B:435:0x0a2a  */
    /* JADX WARN: Code duplicated, block: B:437:0x0a2e  */
    /* JADX WARN: Code duplicated, block: B:439:0x0a34  */
    /* JADX WARN: Code duplicated, block: B:440:0x0a36  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v4, types: [V.q] */
    /* JADX WARN: Type inference failed for: r12v5 */
    public static final void d(J0.w wVar, c cVar, q qVar, J j4, r rVar, c cVar2, p068s.i iVar, AbstractC0514p abstractC0514p, boolean z3, int i4, int i5, m mVar, Z z4, boolean z5, boolean z6, f fVar, C0127p c0127p, int i6, int i7) {
        int i8;
        int i9;
        t tVar;
        C0127p c0127p2;
        C0048g c0048g;
        InterfaceC0094k interfaceC0094k;
        b bVar;
        C0048g c0048g2;
        J0.C c4;
        A a3;
        C0048g c0048g3;
        boolean zA;
        long j5;
        boolean z7;
        boolean z8;
        long j6;
        J0.w wVarA;
        J0.w wVar2;
        Object objL;
        I0 i1;
        long jCurrentTimeMillis;
        Object objL2;
        C.X x3;
        J0 j7;
        Object objL3;
        V2.c cVar3;
        Object objL4;
        p084w.c cVar4;
        V.n nVar;
        int i10;
        boolean z9;
        int i11;
        boolean z10;
        boolean z11;
        int i12;
        V.n nVar2;
        boolean z12;
        boolean zI;
        Object objL5;
        p084w.c cVar5;
        J0 j8;
        C.X x4;
        boolean z13;
        C.X x5;
        boolean zG;
        Object objL6;
        W w3;
        W w4;
        int i13;
        boolean zI2;
        Object objL7;
        q qVarA;
        boolean z14;
        boolean z15;
        J0 j9;
        boolean zI3;
        Object objL8;
        J0 j10;
        c cVar6;
        boolean z16;
        J0 j11;
        boolean zI4;
        Object objL9;
        J0.w wVar3;
        boolean z17;
        boolean z18;
        boolean zI5;
        Object objL10;
        J0 j12;
        boolean z19;
        boolean z20;
        boolean z21;
        J0 j13;
        int i14;
        boolean zI6;
        Object objL11;
        int i15;
        boolean z22;
        q qVarB;
        boolean zI7;
        Object objL12;
        boolean z23;
        boolean z24;
        Object objL13;
        boolean z25;
        boolean z26;
        boolean zI8;
        Object objL14;
        q qVarB2;
        Long l4;
        c0127p.X(-958708118);
        if ((i6 & 6) == 0) {
            i8 = (c0127p.g(wVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            i8 |= c0127p.i(cVar) ? 32 : 16;
        }
        if ((i6 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i8 |= c0127p.g(qVar) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i8 |= c0127p.g(j4) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i8 |= c0127p.g(rVar) ? 16384 : 8192;
        }
        int i16 = i6 & 196608;
        int i17 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
        if (i16 == 0) {
            i8 |= c0127p.i(cVar2) ? 131072 : 65536;
        }
        if ((i6 & 1572864) == 0) {
            i8 |= c0127p.g(iVar) ? ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((i6 & 12582912) == 0) {
            i8 |= c0127p.g(abstractC0514p) ? 8388608 : 4194304;
        }
        if ((i6 & 100663296) == 0) {
            i8 |= c0127p.h(z3) ? C.BUFFER_FLAG_NOT_DEPENDED_ON : 33554432;
        }
        if ((i6 & 805306368) == 0) {
            i8 |= c0127p.e(i4) ? C.BUFFER_FLAG_LAST_SAMPLE : 268435456;
        }
        if ((i7 & 6) == 0) {
            i9 = i7 | (c0127p.e(i5) ? 4 : 2);
        } else {
            i9 = i7;
        }
        if ((i7 & 48) == 0) {
            i9 |= c0127p.g(mVar) ? 32 : 16;
        }
        if ((i7 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i9 |= c0127p.g(z4) ? 256 : 128;
        }
        if ((i7 & 3072) == 0) {
            i9 |= c0127p.h(z5) ? 2048 : 1024;
        }
        if ((i7 & 24576) == 0) {
            i9 |= c0127p.h(z6) ? 16384 : 8192;
        }
        if ((i7 & 196608) == 0) {
            if (c0127p.i(fVar)) {
                i17 = 131072;
            }
            i9 |= i17;
        }
        int i18 = i9;
        if ((i8 & 306783379) == 306783378 && (74899 & i18) == 74898 && c0127p.C()) {
            c0127p.Q();
        } else {
            c0127p.S();
            if ((i6 & 1) != 0 && !c0127p.A()) {
                c0127p.Q();
            }
            c0127p.r();
            Object objL15 = c0127p.L();
            W w5 = C0119l.f2024a;
            if (objL15 == w5) {
                objL15 = new p();
                c0127p.f0(objL15);
            }
            p pVar = (p) objL15;
            Object objL16 = c0127p.L();
            if (objL16 == w5) {
                E e4 = F.f28a;
                objL16 = new C0011h();
                c0127p.f0(objL16);
            }
            C0011h c0011h = (C0011h) objL16;
            Object objL17 = c0127p.L();
            if (objL17 == w5) {
                objL17 = new x(c0011h);
                c0127p.f0(objL17);
            }
            x xVar = (x) objL17;
            b bVar2 = (b) c0127p.l(AbstractC0871f0.f11906f);
            InterfaceC0094k interfaceC0094k2 = (InterfaceC0094k) c0127p.l(AbstractC0871f0.f11909i);
            long j14 = ((h0) c0127p.l(i0.f502a)).f498b;
            h hVar = (h) c0127p.l(AbstractC0871f0.f11907g);
            T0 t4 = (T0) c0127p.l(AbstractC0871f0.f11918r);
            I0 i19 = (I0) c0127p.l(AbstractC0871f0.f11914n);
            T t5 = (i4 == 1 && !z3 && mVar.f2247a) ? T.f10319e : T.f10318d;
            Object[] objArr = {t5};
            A a4 = B0.f12260f;
            boolean zG2 = c0127p.g(t5);
            Object objL18 = c0127p.L();
            if (zG2 || objL18 == w5) {
                objL18 = new K(16, t5);
                c0127p.f0(objL18);
            }
            B0 b4 = (B0) l.Z(objArr, a4, (D2.a) objL18, c0127p, 0, 4);
            int i20 = i8 & 14;
            boolean z27 = (i20 == 4) | ((i8 & 57344) == 16384);
            Object objL19 = c0127p.L();
            I i21 = wVar.f2273c;
            C0048g c0048g4 = wVar.f2271a;
            if (z27 || objL19 == w5) {
                D dO = o(rVar, c0048g4);
                if (i21 != null) {
                    J0 j15 = dO.f2207b;
                    int i22 = I.f626c;
                    long j16 = i21.f627a;
                    int i23 = (int) (j16 >> 32);
                    j15.a(i23);
                    int i24 = (int) (j16 & 4294967295L);
                    j15.a(i24);
                    int iMin = Math.min(i23, i24);
                    int iMax = Math.max(i23, i24);
                    C0045d c0045d = new C0045d(dO.f2206a);
                    c0045d.a(new B(0L, 0L, (y) null, (s) null, (I0.t) null, (AbstractC0095l) null, (String) null, 0L, (O0.a) null, (O0.m) null, (K0.b) null, 0L, O0.h.f2697c, (O) null, 61439), iMin, iMax);
                    objL19 = new D(c0045d.c(), j15);
                } else {
                    objL19 = dO;
                }
                c0127p.f0(objL19);
            }
            D d4 = (D) objL19;
            C0048g c0048g5 = d4.f2206a;
            C0133s0 c0133s0Z = c0127p.z();
            if (c0133s0Z == null) {
                throw new IllegalStateException("no recompose scope found");
            }
            c0133s0Z.f2098a |= 1;
            boolean zG3 = c0127p.g(i19);
            Object objL20 = c0127p.L();
            t tVar2 = t.f10570d;
            if (zG3 || objL20 == w5) {
                tVar = tVar2;
                C0914b0 c0914b0 = new C0914b0(new l0(c0048g5, j4, Log.LOG_LEVEL_OFF, 1, z3, 1, bVar2, interfaceC0094k2, tVar), c0133s0Z, i19);
                c0127p2 = c0127p;
                c0127p2.f0(c0914b0);
                objL20 = c0914b0;
            } else {
                c0127p2 = c0127p;
                tVar = tVar2;
            }
            C0914b0 c0914b1 = (C0914b0) objL20;
            c0914b1.f12412s = cVar;
            c0914b1.f12416w = j14;
            Y y3 = c0914b1.f12411r;
            y3.f12372b = z4;
            y3.f12373c = hVar;
            c0914b1.f12403j = c0048g4;
            l0 l0Var = c0914b1.f12394a;
            if (E2.l.a(l0Var.f12519a, c0048g5) && E2.l.a(l0Var.f12520b, j4)) {
                if (l0Var.f12523e == z3 && G2.a.r(l0Var.f12524f, 1) && l0Var.f12521c == Integer.MAX_VALUE && l0Var.f12522d == 1) {
                    c0048g = c0048g4;
                    if (E2.l.a(l0Var.f12525g, bVar2)) {
                        bVar2 = bVar2;
                        t tVar3 = tVar;
                        if (E2.l.a(l0Var.f12527i, tVar3)) {
                            tVar = tVar3;
                            interfaceC0094k = interfaceC0094k2;
                            if (l0Var.f12526h != interfaceC0094k) {
                                bVar = bVar2;
                                c0048g2 = c0048g;
                                l0Var = new l0(c0048g5, j4, Log.LOG_LEVEL_OFF, 1, z3, 1, bVar, interfaceC0094k, tVar);
                            } else {
                                bVar = bVar2;
                                c0048g2 = c0048g;
                            }
                        } else {
                            tVar = tVar3;
                        }
                        if (c0914b1.f12394a != l0Var) {
                            c0914b1.f12409p = true;
                        }
                        c0914b1.f12394a = l0Var;
                        c4 = c0914b1.f12398e;
                        a3 = c0914b1.f12397d;
                        boolean zA2 = E2.l.a(i21, ((j) a3.f2f).c());
                        c0048g3 = c0048g2;
                        zA = E2.l.a(((J0.w) a3.f1e).f2271a, c0048g3);
                        j5 = wVar.f2272b;
                        if (zA) {
                            if (I.a(((J0.w) a3.f1e).f2272b, j5)) {
                                z7 = false;
                            } else {
                                ((j) a3.f2f).f(I.e(j5), I.d(j5));
                                z7 = false;
                                z8 = true;
                            }
                            if (i21 == null) {
                                j jVar = (j) a3.f2f;
                                jVar.f2243d = -1;
                                jVar.f2244e = -1;
                            } else {
                                j6 = i21.f627a;
                                if (!I.b(j6)) {
                                    ((j) a3.f2f).e(I.e(j6), I.d(j6));
                                }
                            }
                            if (z7 && (z8 || zA2)) {
                                wVarA = wVar;
                            } else {
                                j jVar2 = (j) a3.f2f;
                                jVar2.f2243d = -1;
                                jVar2.f2244e = -1;
                                wVarA = J0.w.a(wVar, null, 0L, 3);
                            }
                            wVar2 = (J0.w) a3.f1e;
                            a3.f1e = wVarA;
                            if (c4 != null) {
                                c4.a(wVar2, wVarA);
                            }
                            objL = c0127p.L();
                            if (objL == w5) {
                                objL = new I0();
                                c0127p2.f0(objL);
                            }
                            i1 = (I0) objL;
                            jCurrentTimeMillis = System.currentTimeMillis();
                            if (i1.f12328f) {
                                i1.f12327e = Long.valueOf(jCurrentTimeMillis);
                                i1.a(wVar);
                            } else {
                                l4 = i1.f12327e;
                                if (jCurrentTimeMillis > (l4 != null ? l4.longValue() : 0L) + ((long) DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS)) {
                                    i1.f12327e = Long.valueOf(jCurrentTimeMillis);
                                    i1.a(wVar);
                                }
                            }
                            objL2 = c0127p.L();
                            if (objL2 == w5) {
                                objL2 = new C.X(i1);
                                c0127p2.f0(objL2);
                            }
                            x3 = (C.X) objL2;
                            j7 = d4.f2207b;
                            x3.f422b = j7;
                            x3.f423c = c0914b1.f12413t;
                            x3.f424d = c0914b1;
                            x3.f425e.setValue(wVar);
                            x3.f426f = (InterfaceC0865c0) c0127p2.l(AbstractC0871f0.f11904d);
                            x3.f427g = (K0) c0127p2.l(AbstractC0871f0.f11915o);
                            x3.f428h = (p038k0.a) c0127p2.l(AbstractC0871f0.f11910j);
                            x3.f429i = pVar;
                            boolean z28 = !z6;
                            x3.f430j.setValue(Boolean.valueOf(z28));
                            x3.f431k.setValue(Boolean.valueOf(z5));
                            objL3 = c0127p.L();
                            if (objL3 == w5) {
                                C0144y c0144y = new C0144y(C0103d.B(c0127p));
                                c0127p2.f0(c0144y);
                                objL3 = c0144y;
                            }
                            cVar3 = ((C0144y) objL3).f2163d;
                            objL4 = c0127p.L();
                            if (objL4 == w5) {
                                objL4 = new p084w.c();
                                c0127p2.f0(objL4);
                            }
                            cVar4 = (p084w.c) objL4;
                            nVar = V.n.f3688a;
                            boolean zI9 = c0127p2.i(c0914b1);
                            i10 = i18 & 7168;
                            if (i10 == 2048) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean z29 = zI9 | z9;
                            i11 = i18 & 57344;
                            if (i11 == 16384) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            boolean zI10 = z29 | z10 | c0127p2.i(xVar);
                            if (i20 == 4) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            boolean z30 = zI10 | z11;
                            i12 = (i18 & 112) ^ 48;
                            if (i12 > 32 || !c0127p2.g(mVar)) {
                                nVar2 = nVar;
                                if ((i18 & 48) != 32) {
                                    z12 = false;
                                }
                                zI = z12 | z30 | c0127p2.i(j7) | c0127p2.i(cVar3) | c0127p2.i(cVar4) | c0127p2.i(x3);
                                objL5 = c0127p.L();
                                if (!zI || objL5 == w5) {
                                    cVar5 = cVar4;
                                    j8 = j7;
                                    x4 = x3;
                                    C c5 = new C(c0914b1, z5, z6, xVar, wVar, mVar, j8, x4, cVar3, cVar5);
                                    c0127p2.f0(c5);
                                    objL5 = c5;
                                } else {
                                    j8 = j7;
                                    x4 = x3;
                                    cVar5 = cVar4;
                                }
                                q qVarA2 = androidx.compose.foundation.c.a(androidx.compose.ui.focus.a.b(androidx.compose.ui.focus.a.a(nVar2, r3), (c) objL5), z5, iVar);
                                if (z5 || z6) {
                                    z13 = false;
                                } else {
                                    z13 = true;
                                }
                                InterfaceC0102c0 interfaceC0102c0R = C0103d.R(Boolean.valueOf(z13), c0127p2);
                                p064q2.y yVar = p064q2.y.f10150a;
                                x5 = x4;
                                zG = c0127p2.g(interfaceC0102c0R) | c0127p2.i(c0914b1) | c0127p2.i(xVar) | c0127p2.i(x5) | ((i12 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                                objL6 = c0127p.L();
                                if (zG) {
                                    w3 = r5;
                                } else {
                                    w3 = w5;
                                    if (objL6 != w3) {
                                        i13 = i12;
                                        w4 = w3;
                                    }
                                    C0103d.g((e) objL6, c0127p2, yVar);
                                    zI2 = c0127p2.i(c0914b1);
                                    objL7 = c0127p.L();
                                    if (zI2 || objL7 == w4) {
                                        objL7 = new A(c0914b1, 1);
                                        c0127p2.f0(objL7);
                                    }
                                    qVarA = p054o0.w.a(nVar2, 8675309, new C.C((c) objL7, null));
                                    boolean zI11 = c0127p2.i(c0914b1);
                                    if (i11 == 16384) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    boolean z31 = zI11 | z14;
                                    if (i10 == 2048) {
                                        z15 = true;
                                    } else {
                                        z15 = false;
                                    }
                                    j9 = j8;
                                    zI3 = z31 | z15 | c0127p2.i(j9) | c0127p2.i(x5);
                                    objL8 = c0127p.L();
                                    if (!zI3 || objL8 == w4) {
                                        j10 = j9;
                                        E e5 = new E(c0914b1, r3, z6, z5, x5, j10);
                                        c0127p2.f0(e5);
                                        objL8 = e5;
                                    } else {
                                        j10 = j9;
                                    }
                                    cVar6 = (c) objL8;
                                    if (z5) {
                                        qVarA = V.a.b(qVarA, new H(cVar6, iVar));
                                    }
                                    G g4 = x5.f441u;
                                    U u4 = x5.f440t;
                                    q qVarH = p054o0.q.h(qVarA.c(new SuspendPointerInputElement(g4, u4, new C0040y(g4, u4, null), 4)), f12369b);
                                    boolean zI12 = c0127p2.i(c0914b1);
                                    if (i20 == 4) {
                                        z16 = true;
                                    } else {
                                        z16 = false;
                                    }
                                    j11 = j10;
                                    zI4 = zI12 | z16 | c0127p2.i(j11);
                                    objL9 = c0127p.L();
                                    if (!zI4 || objL9 == w4) {
                                        wVar3 = wVar;
                                        objL9 = new S.h(c0914b1, wVar3, j11, 11);
                                        c0127p2.f0(objL9);
                                    } else {
                                        wVar3 = wVar;
                                    }
                                    q qVarA3 = androidx.compose.ui.draw.a.a(nVar2, (c) objL9);
                                    boolean zI13 = c0127p2.i(c0914b1);
                                    if (r5 == 2048) {
                                        z17 = true;
                                    } else {
                                        z17 = false;
                                    }
                                    boolean zG4 = zI13 | z17 | c0127p2.g(t4) | c0127p2.i(x5);
                                    if (i20 == 4) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                    zI5 = zG4 | z18 | c0127p2.i(j11);
                                    objL10 = c0127p.L();
                                    if (!zI5 || objL10 == w4) {
                                        j12 = j11;
                                        D d5 = new D(c0914b1, z5, t4, x5, wVar, j12);
                                        c0127p2.f0(d5);
                                        objL10 = d5;
                                    } else {
                                        j12 = j11;
                                    }
                                    q qVarB3 = androidx.compose.ui.layout.a.b(nVar2, (c) objL10);
                                    boolean zI14 = c0127p2.i(d4);
                                    if (r6 == 4) {
                                        z19 = true;
                                    } else {
                                        z19 = false;
                                    }
                                    boolean z32 = zI14 | z19;
                                    if (i10 == 2048) {
                                        z20 = true;
                                    } else {
                                        z20 = false;
                                    }
                                    boolean zH = z32 | z20 | c0127p2.h(false);
                                    if (i11 == 16384) {
                                        z21 = true;
                                    } else {
                                        z21 = false;
                                    }
                                    j13 = j12;
                                    i14 = i13;
                                    zI6 = zH | z21 | c0127p2.i(c0914b1) | c0127p2.i(j13) | c0127p2.i(x5) | ((i14 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                                    objL11 = c0127p.L();
                                    if (!zI6 || objL11 == w4) {
                                        i15 = i14;
                                        G g5 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                                        c0127p2.f0(g5);
                                        objL11 = g5;
                                    } else {
                                        i15 = i14;
                                    }
                                    AtomicInteger atomicInteger = B0.j.f287a;
                                    AppendedSemanticsElement appendedSemanticsElement = new AppendedSemanticsElement((c) objL11, true);
                                    if (!z5 && !z6 && ((U0) t4).a() && I.b(((I) r8.f12417x.getValue()).f627a) && I.b(((I) c0914b1.f12418y.getValue()).f627a)) {
                                        z22 = true;
                                    } else {
                                        z22 = false;
                                    }
                                    float f4 = p0.f12567a;
                                    if (z22) {
                                        qVarB = V.a.b(nVar2, new o0(abstractC0514p, r8, wVar, j13));
                                    } else {
                                        qVarB = nVar2;
                                    }
                                    zI7 = c0127p2.i(x5);
                                    objL12 = c0127p.L();
                                    W w6 = w4;
                                    if (zI7 || objL12 == w6) {
                                        objL12 = new C0940t(x5, 0);
                                        c0127p2.f0(objL12);
                                    }
                                    C0103d.c(x5, (c) objL12, c0127p2);
                                    boolean zI15 = c0127p2.i(r8) | c0127p2.i(xVar);
                                    if (i20 == 4) {
                                        z23 = true;
                                    } else {
                                        z23 = false;
                                    }
                                    int i25 = i15;
                                    z24 = zI15 | z23 | ((i25 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                                    objL13 = c0127p.L();
                                    if (z24 || objL13 == w6) {
                                        C0640a c0640a = new C0640a(r8, xVar, wVar, mVar, 4);
                                        c0127p2.f0(c0640a);
                                        objL13 = c0640a;
                                    }
                                    C0103d.c(mVar, (c) objL13, c0127p2);
                                    if (i4 == 1) {
                                        z25 = true;
                                    } else {
                                        z25 = false;
                                    }
                                    z26 = true;
                                    q qVarB4 = V.a.b(nVar2, new s0(r8, x5, wVar, z28, z25, j13, i1, r8.f12413t, mVar.f2251e));
                                    boolean zBooleanValue = ((Boolean) interfaceC0102c0R.getValue()).booleanValue();
                                    zI8 = c0127p2.i(r8) | ((i25 <= 32 && c0127p2.g(mVar)) || (i18 & 48) == 32) | c0127p2.i(c0011h);
                                    objL14 = c0127p.L();
                                    if (zI8 || objL14 == w6) {
                                        objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                                        c0127p2.f0(objL14);
                                    }
                                    q qVarB5 = androidx.compose.ui.layout.a.b(V.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.foundation.text.input.internal.a.a(qVar, c0011h, r8, x5).c(androidx.compose.foundation.text.handwriting.a.a((D2.a) objL14, zBooleanValue)).c(qVarA2), new M(hVar, r8, 10)), new M(r8, x5, 8)).c(qVarB4), new z0(b4, z5, iVar)).c(qVarH).c(appendedSemanticsElement), new A((C0914b0) r8, 0));
                                    if (z5 || !r8.b() || !((Boolean) r8.f12410q.getValue()).booleanValue() || !r3.a()) {
                                        z26 = false;
                                    }
                                    if (z26) {
                                        if (p057p.i0.a()) {
                                            qVarB2 = V.a.b(nVar2, new f0(0, x5));
                                        } else {
                                            qVarB2 = nVar2;
                                        }
                                        nVar2 = qVarB2;
                                    }
                                    e(qVarB5, x5, R.f.b(-374338080, new C0945y(fVar, r8, j4, i5, i4, b4, wVar, rVar, qVarB, qVarA3, qVarB3, nVar2, cVar5, x5, z26, z6, cVar2, j13, bVar), c0127p), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                                }
                                w4 = w3;
                                i13 = i12;
                                C0939s c0939s = new C0939s(c0914b1, interfaceC0102c0R, xVar, x5, mVar, null);
                                c0127p2.f0(c0939s);
                                objL6 = c0939s;
                                C0103d.g((e) objL6, c0127p2, yVar);
                                zI2 = c0127p2.i(c0914b1);
                                objL7 = c0127p.L();
                                if (zI2) {
                                    objL7 = new A(c0914b1, 1);
                                    c0127p2.f0(objL7);
                                } else {
                                    objL7 = new A(c0914b1, 1);
                                    c0127p2.f0(objL7);
                                }
                                qVarA = p054o0.w.a(nVar2, 8675309, new C.C((c) objL7, null));
                                boolean zI16 = c0127p2.i(c0914b1);
                                if (i11 == 16384) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                boolean z33 = zI16 | z14;
                                if (i10 == 2048) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                j9 = j8;
                                zI3 = z33 | z15 | c0127p2.i(j9) | c0127p2.i(x5);
                                objL8 = c0127p.L();
                                if (zI3) {
                                    j10 = j9;
                                    E e6 = new E(c0914b1, r3, z6, z5, x5, j10);
                                    c0127p2.f0(e6);
                                    objL8 = e6;
                                } else {
                                    j10 = j9;
                                    E e7 = new E(c0914b1, r3, z6, z5, x5, j10);
                                    c0127p2.f0(e7);
                                    objL8 = e7;
                                }
                                cVar6 = (c) objL8;
                                if (z5) {
                                    qVarA = V.a.b(qVarA, new H(cVar6, iVar));
                                }
                                G g6 = x5.f441u;
                                U u5 = x5.f440t;
                                q qVarH2 = p054o0.q.h(qVarA.c(new SuspendPointerInputElement(g6, u5, new C0040y(g6, u5, null), 4)), f12369b);
                                boolean zI17 = c0127p2.i(c0914b1);
                                if (i20 == 4) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                j11 = j10;
                                zI4 = zI17 | z16 | c0127p2.i(j11);
                                objL9 = c0127p.L();
                                if (zI4) {
                                    wVar3 = wVar;
                                    objL9 = new S.h(c0914b1, wVar3, j11, 11);
                                    c0127p2.f0(objL9);
                                } else {
                                    wVar3 = wVar;
                                    objL9 = new S.h(c0914b1, wVar3, j11, 11);
                                    c0127p2.f0(objL9);
                                }
                                q qVarA4 = androidx.compose.ui.draw.a.a(nVar2, (c) objL9);
                                boolean zI18 = c0127p2.i(c0914b1);
                                if (r5 == 2048) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                boolean zG5 = zI18 | z17 | c0127p2.g(t4) | c0127p2.i(x5);
                                if (i20 == 4) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                                zI5 = zG5 | z18 | c0127p2.i(j11);
                                objL10 = c0127p.L();
                                if (zI5) {
                                    j12 = j11;
                                    D d6 = new D(c0914b1, z5, t4, x5, wVar, j12);
                                    c0127p2.f0(d6);
                                    objL10 = d6;
                                } else {
                                    j12 = j11;
                                    D d7 = new D(c0914b1, z5, t4, x5, wVar, j12);
                                    c0127p2.f0(d7);
                                    objL10 = d7;
                                }
                                q qVarB6 = androidx.compose.ui.layout.a.b(nVar2, (c) objL10);
                                boolean zI19 = c0127p2.i(d4);
                                if (r6 == 4) {
                                    z19 = true;
                                } else {
                                    z19 = false;
                                }
                                boolean z34 = zI19 | z19;
                                if (i10 == 2048) {
                                    z20 = true;
                                } else {
                                    z20 = false;
                                }
                                boolean zH2 = z34 | z20 | c0127p2.h(false);
                                if (i11 == 16384) {
                                    z21 = true;
                                } else {
                                    z21 = false;
                                }
                                j13 = j12;
                                i14 = i13;
                                zI6 = zH2 | z21 | c0127p2.i(c0914b1) | c0127p2.i(j13) | c0127p2.i(x5) | ((i14 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                                objL11 = c0127p.L();
                                if (zI6) {
                                    i15 = i14;
                                    G g7 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                                    c0127p2.f0(g7);
                                    objL11 = g7;
                                } else {
                                    i15 = i14;
                                    G g8 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                                    c0127p2.f0(g8);
                                    objL11 = g8;
                                }
                                AtomicInteger atomicInteger2 = B0.j.f287a;
                                AppendedSemanticsElement appendedSemanticsElement2 = new AppendedSemanticsElement((c) objL11, true);
                                if (!z5) {
                                    z22 = false;
                                } else {
                                    z22 = false;
                                }
                                float f5 = p0.f12567a;
                                if (z22) {
                                    qVarB = V.a.b(nVar2, new o0(abstractC0514p, r8, wVar, j13));
                                } else {
                                    qVarB = nVar2;
                                }
                                zI7 = c0127p2.i(x5);
                                objL12 = c0127p.L();
                                W w7 = w4;
                                if (zI7) {
                                    objL12 = new C0940t(x5, 0);
                                    c0127p2.f0(objL12);
                                } else {
                                    objL12 = new C0940t(x5, 0);
                                    c0127p2.f0(objL12);
                                }
                                C0103d.c(x5, (c) objL12, c0127p2);
                                boolean zI110 = c0127p2.i(r8) | c0127p2.i(xVar);
                                if (i20 == 4) {
                                    z23 = true;
                                } else {
                                    z23 = false;
                                }
                                int i26 = i15;
                                z24 = zI110 | z23 | ((i26 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                                objL13 = c0127p.L();
                                if (z24) {
                                    C0640a c0640a2 = new C0640a(r8, xVar, wVar, mVar, 4);
                                    c0127p2.f0(c0640a2);
                                    objL13 = c0640a2;
                                } else {
                                    C0640a c0640a3 = new C0640a(r8, xVar, wVar, mVar, 4);
                                    c0127p2.f0(c0640a3);
                                    objL13 = c0640a3;
                                }
                                C0103d.c(mVar, (c) objL13, c0127p2);
                                if (i4 == 1) {
                                    z25 = true;
                                } else {
                                    z25 = false;
                                }
                                z26 = true;
                                q qVarB7 = V.a.b(nVar2, new s0(r8, x5, wVar, z28, z25, j13, i1, r8.f12413t, mVar.f2251e));
                                boolean zBooleanValue2 = ((Boolean) interfaceC0102c0R.getValue()).booleanValue();
                                zI8 = c0127p2.i(r8) | ((i26 <= 32 && c0127p2.g(mVar)) || (i18 & 48) == 32) | c0127p2.i(c0011h);
                                objL14 = c0127p.L();
                                if (zI8) {
                                    objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                                    c0127p2.f0(objL14);
                                } else {
                                    objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                                    c0127p2.f0(objL14);
                                }
                                q qVarB8 = androidx.compose.ui.layout.a.b(V.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.foundation.text.input.internal.a.a(qVar, c0011h, r8, x5).c(androidx.compose.foundation.text.handwriting.a.a((D2.a) objL14, zBooleanValue2)).c(qVarA2), new M(hVar, r8, 10)), new M(r8, x5, 8)).c(qVarB7), new z0(b4, z5, iVar)).c(qVarH2).c(appendedSemanticsElement2), new A((C0914b0) r8, 0));
                                if (z5) {
                                    z26 = false;
                                } else {
                                    z26 = false;
                                }
                                if (z26) {
                                    if (p057p.i0.a()) {
                                        qVarB2 = nVar2;
                                    } else {
                                        qVarB2 = V.a.b(nVar2, new f0(0, x5));
                                    }
                                    nVar2 = qVarB2;
                                }
                                e(qVarB8, x5, R.f.b(-374338080, new C0945y(fVar, r8, j4, i5, i4, b4, wVar, rVar, qVarB, qVarA4, qVarB6, nVar2, cVar5, x5, z26, z6, cVar2, j13, bVar), c0127p), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                            } else {
                                nVar2 = nVar;
                            }
                            z12 = true;
                            zI = z12 | z30 | c0127p2.i(j7) | c0127p2.i(cVar3) | c0127p2.i(cVar4) | c0127p2.i(x3);
                            objL5 = c0127p.L();
                            if (zI) {
                                cVar5 = cVar4;
                                j8 = j7;
                                x4 = x3;
                                C c6 = new C(c0914b1, z5, z6, xVar, wVar, mVar, j8, x4, cVar3, cVar5);
                                c0127p2.f0(c6);
                                objL5 = c6;
                            } else {
                                cVar5 = cVar4;
                                j8 = j7;
                                x4 = x3;
                                C c7 = new C(c0914b1, z5, z6, xVar, wVar, mVar, j8, x4, cVar3, cVar5);
                                c0127p2.f0(c7);
                                objL5 = c7;
                            }
                            q qVarA5 = androidx.compose.foundation.c.a(androidx.compose.ui.focus.a.b(androidx.compose.ui.focus.a.a(nVar2, r3), (c) objL5), z5, iVar);
                            if (z5) {
                                z13 = false;
                            } else {
                                z13 = false;
                            }
                            InterfaceC0102c0 interfaceC0102c0R2 = C0103d.R(Boolean.valueOf(z13), c0127p2);
                            p064q2.y yVar2 = p064q2.y.f10150a;
                            x5 = x4;
                            zG = c0127p2.g(interfaceC0102c0R2) | c0127p2.i(c0914b1) | c0127p2.i(xVar) | c0127p2.i(x5) | ((i12 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                            objL6 = c0127p.L();
                            if (zG) {
                                w3 = w5;
                                if (objL6 != w3) {
                                    i13 = i12;
                                    w4 = w3;
                                }
                                C0103d.g((e) objL6, c0127p2, yVar2);
                                zI2 = c0127p2.i(c0914b1);
                                objL7 = c0127p.L();
                                if (zI2) {
                                    objL7 = new A(c0914b1, 1);
                                    c0127p2.f0(objL7);
                                } else {
                                    objL7 = new A(c0914b1, 1);
                                    c0127p2.f0(objL7);
                                }
                                qVarA = p054o0.w.a(nVar2, 8675309, new C.C((c) objL7, null));
                                boolean zI111 = c0127p2.i(c0914b1);
                                if (i11 == 16384) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                boolean z35 = zI111 | z14;
                                if (i10 == 2048) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                j9 = j8;
                                zI3 = z35 | z15 | c0127p2.i(j9) | c0127p2.i(x5);
                                objL8 = c0127p.L();
                                if (zI3) {
                                    j10 = j9;
                                    E e8 = new E(c0914b1, r3, z6, z5, x5, j10);
                                    c0127p2.f0(e8);
                                    objL8 = e8;
                                } else {
                                    j10 = j9;
                                    E e9 = new E(c0914b1, r3, z6, z5, x5, j10);
                                    c0127p2.f0(e9);
                                    objL8 = e9;
                                }
                                cVar6 = (c) objL8;
                                if (z5) {
                                    qVarA = V.a.b(qVarA, new H(cVar6, iVar));
                                }
                                G g9 = x5.f441u;
                                U u6 = x5.f440t;
                                q qVarH3 = p054o0.q.h(qVarA.c(new SuspendPointerInputElement(g9, u6, new C0040y(g9, u6, null), 4)), f12369b);
                                boolean zI112 = c0127p2.i(c0914b1);
                                if (i20 == 4) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                j11 = j10;
                                zI4 = zI112 | z16 | c0127p2.i(j11);
                                objL9 = c0127p.L();
                                if (zI4) {
                                    wVar3 = wVar;
                                    objL9 = new S.h(c0914b1, wVar3, j11, 11);
                                    c0127p2.f0(objL9);
                                } else {
                                    wVar3 = wVar;
                                    objL9 = new S.h(c0914b1, wVar3, j11, 11);
                                    c0127p2.f0(objL9);
                                }
                                q qVarA6 = androidx.compose.ui.draw.a.a(nVar2, (c) objL9);
                                boolean zI113 = c0127p2.i(c0914b1);
                                if (r5 == 2048) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                boolean zG6 = zI113 | z17 | c0127p2.g(t4) | c0127p2.i(x5);
                                if (i20 == 4) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                                zI5 = zG6 | z18 | c0127p2.i(j11);
                                objL10 = c0127p.L();
                                if (zI5) {
                                    j12 = j11;
                                    D d8 = new D(c0914b1, z5, t4, x5, wVar, j12);
                                    c0127p2.f0(d8);
                                    objL10 = d8;
                                } else {
                                    j12 = j11;
                                    D d9 = new D(c0914b1, z5, t4, x5, wVar, j12);
                                    c0127p2.f0(d9);
                                    objL10 = d9;
                                }
                                q qVarB9 = androidx.compose.ui.layout.a.b(nVar2, (c) objL10);
                                boolean zI114 = c0127p2.i(d4);
                                if (r6 == 4) {
                                    z19 = true;
                                } else {
                                    z19 = false;
                                }
                                boolean z36 = zI114 | z19;
                                if (i10 == 2048) {
                                    z20 = true;
                                } else {
                                    z20 = false;
                                }
                                boolean zH3 = z36 | z20 | c0127p2.h(false);
                                if (i11 == 16384) {
                                    z21 = true;
                                } else {
                                    z21 = false;
                                }
                                j13 = j12;
                                i14 = i13;
                                zI6 = zH3 | z21 | c0127p2.i(c0914b1) | c0127p2.i(j13) | c0127p2.i(x5) | ((i14 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                                objL11 = c0127p.L();
                                if (zI6) {
                                    i15 = i14;
                                    G g10 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                                    c0127p2.f0(g10);
                                    objL11 = g10;
                                } else {
                                    i15 = i14;
                                    G g11 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                                    c0127p2.f0(g11);
                                    objL11 = g11;
                                }
                                AtomicInteger atomicInteger3 = B0.j.f287a;
                                AppendedSemanticsElement appendedSemanticsElement3 = new AppendedSemanticsElement((c) objL11, true);
                                if (!z5) {
                                    z22 = false;
                                } else {
                                    z22 = false;
                                }
                                float f6 = p0.f12567a;
                                if (z22) {
                                    qVarB = V.a.b(nVar2, new o0(abstractC0514p, r8, wVar, j13));
                                } else {
                                    qVarB = nVar2;
                                }
                                zI7 = c0127p2.i(x5);
                                objL12 = c0127p.L();
                                W w8 = w4;
                                if (zI7) {
                                    objL12 = new C0940t(x5, 0);
                                    c0127p2.f0(objL12);
                                } else {
                                    objL12 = new C0940t(x5, 0);
                                    c0127p2.f0(objL12);
                                }
                                C0103d.c(x5, (c) objL12, c0127p2);
                                boolean zI115 = c0127p2.i(r8) | c0127p2.i(xVar);
                                if (i20 == 4) {
                                    z23 = true;
                                } else {
                                    z23 = false;
                                }
                                int i27 = i15;
                                z24 = zI115 | z23 | ((i27 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                                objL13 = c0127p.L();
                                if (z24) {
                                    C0640a c0640a4 = new C0640a(r8, xVar, wVar, mVar, 4);
                                    c0127p2.f0(c0640a4);
                                    objL13 = c0640a4;
                                } else {
                                    C0640a c0640a5 = new C0640a(r8, xVar, wVar, mVar, 4);
                                    c0127p2.f0(c0640a5);
                                    objL13 = c0640a5;
                                }
                                C0103d.c(mVar, (c) objL13, c0127p2);
                                if (i4 == 1) {
                                    z25 = true;
                                } else {
                                    z25 = false;
                                }
                                z26 = true;
                                q qVarB10 = V.a.b(nVar2, new s0(r8, x5, wVar, z28, z25, j13, i1, r8.f12413t, mVar.f2251e));
                                boolean zBooleanValue3 = ((Boolean) interfaceC0102c0R2.getValue()).booleanValue();
                                zI8 = c0127p2.i(r8) | ((i27 <= 32 && c0127p2.g(mVar)) || (i18 & 48) == 32) | c0127p2.i(c0011h);
                                objL14 = c0127p.L();
                                if (zI8) {
                                    objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                                    c0127p2.f0(objL14);
                                } else {
                                    objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                                    c0127p2.f0(objL14);
                                }
                                q qVarB11 = androidx.compose.ui.layout.a.b(V.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.foundation.text.input.internal.a.a(qVar, c0011h, r8, x5).c(androidx.compose.foundation.text.handwriting.a.a((D2.a) objL14, zBooleanValue3)).c(qVarA5), new M(hVar, r8, 10)), new M(r8, x5, 8)).c(qVarB10), new z0(b4, z5, iVar)).c(qVarH3).c(appendedSemanticsElement3), new A((C0914b0) r8, 0));
                                if (z5) {
                                    z26 = false;
                                } else {
                                    z26 = false;
                                }
                                if (z26) {
                                    if (p057p.i0.a()) {
                                        qVarB2 = nVar2;
                                    } else {
                                        qVarB2 = V.a.b(nVar2, new f0(0, x5));
                                    }
                                    nVar2 = qVarB2;
                                }
                                e(qVarB11, x5, R.f.b(-374338080, new C0945y(fVar, r8, j4, i5, i4, b4, wVar, rVar, qVarB, qVarA6, qVarB9, nVar2, cVar5, x5, z26, z6, cVar2, j13, bVar), c0127p), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                            } else {
                                w3 = r5;
                            }
                            w4 = w3;
                            i13 = i12;
                            C0939s c0939s2 = new C0939s(c0914b1, interfaceC0102c0R2, xVar, x5, mVar, null);
                            c0127p2.f0(c0939s2);
                            objL6 = c0939s2;
                            C0103d.g((e) objL6, c0127p2, yVar2);
                            zI2 = c0127p2.i(c0914b1);
                            objL7 = c0127p.L();
                            if (zI2) {
                                objL7 = new A(c0914b1, 1);
                                c0127p2.f0(objL7);
                            } else {
                                objL7 = new A(c0914b1, 1);
                                c0127p2.f0(objL7);
                            }
                            qVarA = p054o0.w.a(nVar2, 8675309, new C.C((c) objL7, null));
                            boolean zI116 = c0127p2.i(c0914b1);
                            if (i11 == 16384) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            boolean z37 = zI116 | z14;
                            if (i10 == 2048) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            j9 = j8;
                            zI3 = z37 | z15 | c0127p2.i(j9) | c0127p2.i(x5);
                            objL8 = c0127p.L();
                            if (zI3) {
                                j10 = j9;
                                E e10 = new E(c0914b1, r3, z6, z5, x5, j10);
                                c0127p2.f0(e10);
                                objL8 = e10;
                            } else {
                                j10 = j9;
                                E e11 = new E(c0914b1, r3, z6, z5, x5, j10);
                                c0127p2.f0(e11);
                                objL8 = e11;
                            }
                            cVar6 = (c) objL8;
                            if (z5) {
                                qVarA = V.a.b(qVarA, new H(cVar6, iVar));
                            }
                            G g12 = x5.f441u;
                            U u7 = x5.f440t;
                            q qVarH4 = p054o0.q.h(qVarA.c(new SuspendPointerInputElement(g12, u7, new C0040y(g12, u7, null), 4)), f12369b);
                            boolean zI117 = c0127p2.i(c0914b1);
                            if (i20 == 4) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            j11 = j10;
                            zI4 = zI117 | z16 | c0127p2.i(j11);
                            objL9 = c0127p.L();
                            if (zI4) {
                                wVar3 = wVar;
                                objL9 = new S.h(c0914b1, wVar3, j11, 11);
                                c0127p2.f0(objL9);
                            } else {
                                wVar3 = wVar;
                                objL9 = new S.h(c0914b1, wVar3, j11, 11);
                                c0127p2.f0(objL9);
                            }
                            q qVarA7 = androidx.compose.ui.draw.a.a(nVar2, (c) objL9);
                            boolean zI118 = c0127p2.i(c0914b1);
                            if (r5 == 2048) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            boolean zG7 = zI118 | z17 | c0127p2.g(t4) | c0127p2.i(x5);
                            if (i20 == 4) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            zI5 = zG7 | z18 | c0127p2.i(j11);
                            objL10 = c0127p.L();
                            if (zI5) {
                                j12 = j11;
                                D d10 = new D(c0914b1, z5, t4, x5, wVar, j12);
                                c0127p2.f0(d10);
                                objL10 = d10;
                            } else {
                                j12 = j11;
                                D d11 = new D(c0914b1, z5, t4, x5, wVar, j12);
                                c0127p2.f0(d11);
                                objL10 = d11;
                            }
                            q qVarB12 = androidx.compose.ui.layout.a.b(nVar2, (c) objL10);
                            boolean zI119 = c0127p2.i(d4);
                            if (r6 == 4) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            boolean z38 = zI119 | z19;
                            if (i10 == 2048) {
                                z20 = true;
                            } else {
                                z20 = false;
                            }
                            boolean zH4 = z38 | z20 | c0127p2.h(false);
                            if (i11 == 16384) {
                                z21 = true;
                            } else {
                                z21 = false;
                            }
                            j13 = j12;
                            i14 = i13;
                            zI6 = zH4 | z21 | c0127p2.i(c0914b1) | c0127p2.i(j13) | c0127p2.i(x5) | ((i14 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                            objL11 = c0127p.L();
                            if (zI6) {
                                i15 = i14;
                                G g13 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                                c0127p2.f0(g13);
                                objL11 = g13;
                            } else {
                                i15 = i14;
                                G g14 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                                c0127p2.f0(g14);
                                objL11 = g14;
                            }
                            AtomicInteger atomicInteger4 = B0.j.f287a;
                            AppendedSemanticsElement appendedSemanticsElement4 = new AppendedSemanticsElement((c) objL11, true);
                            if (!z5) {
                                z22 = false;
                            } else {
                                z22 = false;
                            }
                            float f7 = p0.f12567a;
                            if (z22) {
                                qVarB = V.a.b(nVar2, new o0(abstractC0514p, r8, wVar, j13));
                            } else {
                                qVarB = nVar2;
                            }
                            zI7 = c0127p2.i(x5);
                            objL12 = c0127p.L();
                            W w9 = w4;
                            if (zI7) {
                                objL12 = new C0940t(x5, 0);
                                c0127p2.f0(objL12);
                            } else {
                                objL12 = new C0940t(x5, 0);
                                c0127p2.f0(objL12);
                            }
                            C0103d.c(x5, (c) objL12, c0127p2);
                            boolean zI1110 = c0127p2.i(r8) | c0127p2.i(xVar);
                            if (i20 == 4) {
                                z23 = true;
                            } else {
                                z23 = false;
                            }
                            int i28 = i15;
                            z24 = zI1110 | z23 | ((i28 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                            objL13 = c0127p.L();
                            if (z24) {
                                C0640a c0640a6 = new C0640a(r8, xVar, wVar, mVar, 4);
                                c0127p2.f0(c0640a6);
                                objL13 = c0640a6;
                            } else {
                                C0640a c0640a7 = new C0640a(r8, xVar, wVar, mVar, 4);
                                c0127p2.f0(c0640a7);
                                objL13 = c0640a7;
                            }
                            C0103d.c(mVar, (c) objL13, c0127p2);
                            if (i4 == 1) {
                                z25 = true;
                            } else {
                                z25 = false;
                            }
                            z26 = true;
                            q qVarB13 = V.a.b(nVar2, new s0(r8, x5, wVar, z28, z25, j13, i1, r8.f12413t, mVar.f2251e));
                            boolean zBooleanValue4 = ((Boolean) interfaceC0102c0R2.getValue()).booleanValue();
                            zI8 = c0127p2.i(r8) | ((i28 <= 32 && c0127p2.g(mVar)) || (i18 & 48) == 32) | c0127p2.i(c0011h);
                            objL14 = c0127p.L();
                            if (zI8) {
                                objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                                c0127p2.f0(objL14);
                            } else {
                                objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                                c0127p2.f0(objL14);
                            }
                            q qVarB14 = androidx.compose.ui.layout.a.b(V.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.foundation.text.input.internal.a.a(qVar, c0011h, r8, x5).c(androidx.compose.foundation.text.handwriting.a.a((D2.a) objL14, zBooleanValue4)).c(qVarA5), new M(hVar, r8, 10)), new M(r8, x5, 8)).c(qVarB13), new z0(b4, z5, iVar)).c(qVarH4).c(appendedSemanticsElement4), new A((C0914b0) r8, 0));
                            if (z5) {
                                z26 = false;
                            } else {
                                z26 = false;
                            }
                            if (z26) {
                                if (p057p.i0.a()) {
                                    qVarB2 = nVar2;
                                } else {
                                    qVarB2 = V.a.b(nVar2, new f0(0, x5));
                                }
                                nVar2 = qVarB2;
                            }
                            e(qVarB14, x5, R.f.b(-374338080, new C0945y(fVar, r8, j4, i5, i4, b4, wVar, rVar, qVarB, qVarA7, qVarB12, nVar2, cVar5, x5, z26, z6, cVar2, j13, bVar), c0127p), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                        } else {
                            a3.f2f = new j(c0048g3, j5);
                            z7 = true;
                        }
                        z8 = false;
                        if (i21 == null) {
                            j jVar3 = (j) a3.f2f;
                            jVar3.f2243d = -1;
                            jVar3.f2244e = -1;
                        } else {
                            j6 = i21.f627a;
                            if (!I.b(j6)) {
                                ((j) a3.f2f).e(I.e(j6), I.d(j6));
                            }
                        }
                        if (z7) {
                            j jVar4 = (j) a3.f2f;
                            jVar4.f2243d = -1;
                            jVar4.f2244e = -1;
                            wVarA = J0.w.a(wVar, null, 0L, 3);
                        } else {
                            j jVar5 = (j) a3.f2f;
                            jVar5.f2243d = -1;
                            jVar5.f2244e = -1;
                            wVarA = J0.w.a(wVar, null, 0L, 3);
                        }
                        wVar2 = (J0.w) a3.f1e;
                        a3.f1e = wVarA;
                        if (c4 != null) {
                            c4.a(wVar2, wVarA);
                        }
                        objL = c0127p.L();
                        if (objL == w5) {
                            objL = new I0();
                            c0127p2.f0(objL);
                        }
                        i1 = (I0) objL;
                        jCurrentTimeMillis = System.currentTimeMillis();
                        if (i1.f12328f) {
                            i1.f12327e = Long.valueOf(jCurrentTimeMillis);
                            i1.a(wVar);
                        } else {
                            l4 = i1.f12327e;
                            if (jCurrentTimeMillis > (l4 != null ? l4.longValue() : 0L) + ((long) DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS)) {
                                i1.f12327e = Long.valueOf(jCurrentTimeMillis);
                                i1.a(wVar);
                            }
                        }
                        objL2 = c0127p.L();
                        if (objL2 == w5) {
                            objL2 = new C.X(i1);
                            c0127p2.f0(objL2);
                        }
                        x3 = (C.X) objL2;
                        j7 = d4.f2207b;
                        x3.f422b = j7;
                        x3.f423c = c0914b1.f12413t;
                        x3.f424d = c0914b1;
                        x3.f425e.setValue(wVar);
                        x3.f426f = (InterfaceC0865c0) c0127p2.l(AbstractC0871f0.f11904d);
                        x3.f427g = (K0) c0127p2.l(AbstractC0871f0.f11915o);
                        x3.f428h = (p038k0.a) c0127p2.l(AbstractC0871f0.f11910j);
                        x3.f429i = pVar;
                        boolean z210 = !z6;
                        x3.f430j.setValue(Boolean.valueOf(z210));
                        x3.f431k.setValue(Boolean.valueOf(z5));
                        objL3 = c0127p.L();
                        if (objL3 == w5) {
                            C0144y c0144y2 = new C0144y(C0103d.B(c0127p));
                            c0127p2.f0(c0144y2);
                            objL3 = c0144y2;
                        }
                        cVar3 = ((C0144y) objL3).f2163d;
                        objL4 = c0127p.L();
                        if (objL4 == w5) {
                            objL4 = new p084w.c();
                            c0127p2.f0(objL4);
                        }
                        cVar4 = (p084w.c) objL4;
                        nVar = V.n.f3688a;
                        boolean zI20 = c0127p2.i(c0914b1);
                        i10 = i18 & 7168;
                        if (i10 == 2048) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean z211 = zI20 | z9;
                        i11 = i18 & 57344;
                        if (i11 == 16384) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        boolean zI120 = z211 | z10 | c0127p2.i(xVar);
                        if (i20 == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        boolean z39 = zI120 | z11;
                        i12 = (i18 & 112) ^ 48;
                        if (i12 > 32) {
                        }
                        nVar2 = nVar;
                        if ((i18 & 48) != 32) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        zI = z12 | z39 | c0127p2.i(j7) | c0127p2.i(cVar3) | c0127p2.i(cVar4) | c0127p2.i(x3);
                        objL5 = c0127p.L();
                        if (zI) {
                            cVar5 = cVar4;
                            j8 = j7;
                            x4 = x3;
                            C c8 = new C(c0914b1, z5, z6, xVar, wVar, mVar, j8, x4, cVar3, cVar5);
                            c0127p2.f0(c8);
                            objL5 = c8;
                        } else {
                            cVar5 = cVar4;
                            j8 = j7;
                            x4 = x3;
                            C c9 = new C(c0914b1, z5, z6, xVar, wVar, mVar, j8, x4, cVar3, cVar5);
                            c0127p2.f0(c9);
                            objL5 = c9;
                        }
                        q qVarA8 = androidx.compose.foundation.c.a(androidx.compose.ui.focus.a.b(androidx.compose.ui.focus.a.a(nVar2, r3), (c) objL5), z5, iVar);
                        if (z5) {
                            z13 = false;
                        } else {
                            z13 = false;
                        }
                        InterfaceC0102c0 interfaceC0102c0R3 = C0103d.R(Boolean.valueOf(z13), c0127p2);
                        p064q2.y yVar3 = p064q2.y.f10150a;
                        x5 = x4;
                        zG = c0127p2.g(interfaceC0102c0R3) | c0127p2.i(c0914b1) | c0127p2.i(xVar) | c0127p2.i(x5) | ((i12 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                        objL6 = c0127p.L();
                        if (zG) {
                            w3 = w5;
                            if (objL6 != w3) {
                                i13 = i12;
                                w4 = w3;
                            }
                            C0103d.g((e) objL6, c0127p2, yVar3);
                            zI2 = c0127p2.i(c0914b1);
                            objL7 = c0127p.L();
                            if (zI2) {
                                objL7 = new A(c0914b1, 1);
                                c0127p2.f0(objL7);
                            } else {
                                objL7 = new A(c0914b1, 1);
                                c0127p2.f0(objL7);
                            }
                            qVarA = p054o0.w.a(nVar2, 8675309, new C.C((c) objL7, null));
                            boolean zI1111 = c0127p2.i(c0914b1);
                            if (i11 == 16384) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            boolean z310 = zI1111 | z14;
                            if (i10 == 2048) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            j9 = j8;
                            zI3 = z310 | z15 | c0127p2.i(j9) | c0127p2.i(x5);
                            objL8 = c0127p.L();
                            if (zI3) {
                                j10 = j9;
                                E e12 = new E(c0914b1, r3, z6, z5, x5, j10);
                                c0127p2.f0(e12);
                                objL8 = e12;
                            } else {
                                j10 = j9;
                                E e13 = new E(c0914b1, r3, z6, z5, x5, j10);
                                c0127p2.f0(e13);
                                objL8 = e13;
                            }
                            cVar6 = (c) objL8;
                            if (z5) {
                                qVarA = V.a.b(qVarA, new H(cVar6, iVar));
                            }
                            G g15 = x5.f441u;
                            U u8 = x5.f440t;
                            q qVarH5 = p054o0.q.h(qVarA.c(new SuspendPointerInputElement(g15, u8, new C0040y(g15, u8, null), 4)), f12369b);
                            boolean zI1112 = c0127p2.i(c0914b1);
                            if (i20 == 4) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            j11 = j10;
                            zI4 = zI1112 | z16 | c0127p2.i(j11);
                            objL9 = c0127p.L();
                            if (zI4) {
                                wVar3 = wVar;
                                objL9 = new S.h(c0914b1, wVar3, j11, 11);
                                c0127p2.f0(objL9);
                            } else {
                                wVar3 = wVar;
                                objL9 = new S.h(c0914b1, wVar3, j11, 11);
                                c0127p2.f0(objL9);
                            }
                            q qVarA9 = androidx.compose.ui.draw.a.a(nVar2, (c) objL9);
                            boolean zI1113 = c0127p2.i(c0914b1);
                            if (r5 == 2048) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            boolean zG8 = zI1113 | z17 | c0127p2.g(t4) | c0127p2.i(x5);
                            if (i20 == 4) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            zI5 = zG8 | z18 | c0127p2.i(j11);
                            objL10 = c0127p.L();
                            if (zI5) {
                                j12 = j11;
                                D d12 = new D(c0914b1, z5, t4, x5, wVar, j12);
                                c0127p2.f0(d12);
                                objL10 = d12;
                            } else {
                                j12 = j11;
                                D d13 = new D(c0914b1, z5, t4, x5, wVar, j12);
                                c0127p2.f0(d13);
                                objL10 = d13;
                            }
                            q qVarB15 = androidx.compose.ui.layout.a.b(nVar2, (c) objL10);
                            boolean zI1114 = c0127p2.i(d4);
                            if (r6 == 4) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            boolean z311 = zI1114 | z19;
                            if (i10 == 2048) {
                                z20 = true;
                            } else {
                                z20 = false;
                            }
                            boolean zH5 = z311 | z20 | c0127p2.h(false);
                            if (i11 == 16384) {
                                z21 = true;
                            } else {
                                z21 = false;
                            }
                            j13 = j12;
                            i14 = i13;
                            zI6 = zH5 | z21 | c0127p2.i(c0914b1) | c0127p2.i(j13) | c0127p2.i(x5) | ((i14 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                            objL11 = c0127p.L();
                            if (zI6) {
                                i15 = i14;
                                G g16 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                                c0127p2.f0(g16);
                                objL11 = g16;
                            } else {
                                i15 = i14;
                                G g17 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                                c0127p2.f0(g17);
                                objL11 = g17;
                            }
                            AtomicInteger atomicInteger5 = B0.j.f287a;
                            AppendedSemanticsElement appendedSemanticsElement5 = new AppendedSemanticsElement((c) objL11, true);
                            if (!z5) {
                                z22 = false;
                            } else {
                                z22 = false;
                            }
                            float f8 = p0.f12567a;
                            if (z22) {
                                qVarB = V.a.b(nVar2, new o0(abstractC0514p, r8, wVar, j13));
                            } else {
                                qVarB = nVar2;
                            }
                            zI7 = c0127p2.i(x5);
                            objL12 = c0127p.L();
                            W w10 = w4;
                            if (zI7) {
                                objL12 = new C0940t(x5, 0);
                                c0127p2.f0(objL12);
                            } else {
                                objL12 = new C0940t(x5, 0);
                                c0127p2.f0(objL12);
                            }
                            C0103d.c(x5, (c) objL12, c0127p2);
                            boolean zI1115 = c0127p2.i(r8) | c0127p2.i(xVar);
                            if (i20 == 4) {
                                z23 = true;
                            } else {
                                z23 = false;
                            }
                            int i29 = i15;
                            z24 = zI1115 | z23 | ((i29 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                            objL13 = c0127p.L();
                            if (z24) {
                                C0640a c0640a8 = new C0640a(r8, xVar, wVar, mVar, 4);
                                c0127p2.f0(c0640a8);
                                objL13 = c0640a8;
                            } else {
                                C0640a c0640a9 = new C0640a(r8, xVar, wVar, mVar, 4);
                                c0127p2.f0(c0640a9);
                                objL13 = c0640a9;
                            }
                            C0103d.c(mVar, (c) objL13, c0127p2);
                            if (i4 == 1) {
                                z25 = true;
                            } else {
                                z25 = false;
                            }
                            z26 = true;
                            q qVarB16 = V.a.b(nVar2, new s0(r8, x5, wVar, z210, z25, j13, i1, r8.f12413t, mVar.f2251e));
                            boolean zBooleanValue5 = ((Boolean) interfaceC0102c0R3.getValue()).booleanValue();
                            zI8 = c0127p2.i(r8) | ((i29 <= 32 && c0127p2.g(mVar)) || (i18 & 48) == 32) | c0127p2.i(c0011h);
                            objL14 = c0127p.L();
                            if (zI8) {
                                objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                                c0127p2.f0(objL14);
                            } else {
                                objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                                c0127p2.f0(objL14);
                            }
                            q qVarB17 = androidx.compose.ui.layout.a.b(V.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.foundation.text.input.internal.a.a(qVar, c0011h, r8, x5).c(androidx.compose.foundation.text.handwriting.a.a((D2.a) objL14, zBooleanValue5)).c(qVarA8), new M(hVar, r8, 10)), new M(r8, x5, 8)).c(qVarB16), new z0(b4, z5, iVar)).c(qVarH5).c(appendedSemanticsElement5), new A((C0914b0) r8, 0));
                            if (z5) {
                                z26 = false;
                            } else {
                                z26 = false;
                            }
                            if (z26) {
                                if (p057p.i0.a()) {
                                    qVarB2 = nVar2;
                                } else {
                                    qVarB2 = V.a.b(nVar2, new f0(0, x5));
                                }
                                nVar2 = qVarB2;
                            }
                            e(qVarB17, x5, R.f.b(-374338080, new C0945y(fVar, r8, j4, i5, i4, b4, wVar, rVar, qVarB, qVarA9, qVarB15, nVar2, cVar5, x5, z26, z6, cVar2, j13, bVar), c0127p), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                        } else {
                            w3 = r5;
                        }
                        w4 = w3;
                        i13 = i12;
                        C0939s c0939s3 = new C0939s(c0914b1, interfaceC0102c0R3, xVar, x5, mVar, null);
                        c0127p2.f0(c0939s3);
                        objL6 = c0939s3;
                        C0103d.g((e) objL6, c0127p2, yVar3);
                        zI2 = c0127p2.i(c0914b1);
                        objL7 = c0127p.L();
                        if (zI2) {
                            objL7 = new A(c0914b1, 1);
                            c0127p2.f0(objL7);
                        } else {
                            objL7 = new A(c0914b1, 1);
                            c0127p2.f0(objL7);
                        }
                        qVarA = p054o0.w.a(nVar2, 8675309, new C.C((c) objL7, null));
                        boolean zI1116 = c0127p2.i(c0914b1);
                        if (i11 == 16384) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        boolean z312 = zI1116 | z14;
                        if (i10 == 2048) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        j9 = j8;
                        zI3 = z312 | z15 | c0127p2.i(j9) | c0127p2.i(x5);
                        objL8 = c0127p.L();
                        if (zI3) {
                            j10 = j9;
                            E e14 = new E(c0914b1, r3, z6, z5, x5, j10);
                            c0127p2.f0(e14);
                            objL8 = e14;
                        } else {
                            j10 = j9;
                            E e15 = new E(c0914b1, r3, z6, z5, x5, j10);
                            c0127p2.f0(e15);
                            objL8 = e15;
                        }
                        cVar6 = (c) objL8;
                        if (z5) {
                            qVarA = V.a.b(qVarA, new H(cVar6, iVar));
                        }
                        G g18 = x5.f441u;
                        U u9 = x5.f440t;
                        q qVarH6 = p054o0.q.h(qVarA.c(new SuspendPointerInputElement(g18, u9, new C0040y(g18, u9, null), 4)), f12369b);
                        boolean zI1117 = c0127p2.i(c0914b1);
                        if (i20 == 4) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        j11 = j10;
                        zI4 = zI1117 | z16 | c0127p2.i(j11);
                        objL9 = c0127p.L();
                        if (zI4) {
                            wVar3 = wVar;
                            objL9 = new S.h(c0914b1, wVar3, j11, 11);
                            c0127p2.f0(objL9);
                        } else {
                            wVar3 = wVar;
                            objL9 = new S.h(c0914b1, wVar3, j11, 11);
                            c0127p2.f0(objL9);
                        }
                        q qVarA10 = androidx.compose.ui.draw.a.a(nVar2, (c) objL9);
                        boolean zI1118 = c0127p2.i(c0914b1);
                        if (r5 == 2048) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        boolean zG9 = zI1118 | z17 | c0127p2.g(t4) | c0127p2.i(x5);
                        if (i20 == 4) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        zI5 = zG9 | z18 | c0127p2.i(j11);
                        objL10 = c0127p.L();
                        if (zI5) {
                            j12 = j11;
                            D d14 = new D(c0914b1, z5, t4, x5, wVar, j12);
                            c0127p2.f0(d14);
                            objL10 = d14;
                        } else {
                            j12 = j11;
                            D d15 = new D(c0914b1, z5, t4, x5, wVar, j12);
                            c0127p2.f0(d15);
                            objL10 = d15;
                        }
                        q qVarB18 = androidx.compose.ui.layout.a.b(nVar2, (c) objL10);
                        boolean zI1119 = c0127p2.i(d4);
                        if (r6 == 4) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        boolean z313 = zI1119 | z19;
                        if (i10 == 2048) {
                            z20 = true;
                        } else {
                            z20 = false;
                        }
                        boolean zH6 = z313 | z20 | c0127p2.h(false);
                        if (i11 == 16384) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                        j13 = j12;
                        i14 = i13;
                        zI6 = zH6 | z21 | c0127p2.i(c0914b1) | c0127p2.i(j13) | c0127p2.i(x5) | ((i14 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                        objL11 = c0127p.L();
                        if (zI6) {
                            i15 = i14;
                            G g19 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                            c0127p2.f0(g19);
                            objL11 = g19;
                        } else {
                            i15 = i14;
                            G g110 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                            c0127p2.f0(g110);
                            objL11 = g110;
                        }
                        AtomicInteger atomicInteger6 = B0.j.f287a;
                        AppendedSemanticsElement appendedSemanticsElement6 = new AppendedSemanticsElement((c) objL11, true);
                        if (!z5) {
                            z22 = false;
                        } else {
                            z22 = false;
                        }
                        float f9 = p0.f12567a;
                        if (z22) {
                            qVarB = V.a.b(nVar2, new o0(abstractC0514p, r8, wVar, j13));
                        } else {
                            qVarB = nVar2;
                        }
                        zI7 = c0127p2.i(x5);
                        objL12 = c0127p.L();
                        W w11 = w4;
                        if (zI7) {
                            objL12 = new C0940t(x5, 0);
                            c0127p2.f0(objL12);
                        } else {
                            objL12 = new C0940t(x5, 0);
                            c0127p2.f0(objL12);
                        }
                        C0103d.c(x5, (c) objL12, c0127p2);
                        boolean zI11110 = c0127p2.i(r8) | c0127p2.i(xVar);
                        if (i20 == 4) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        int i210 = i15;
                        z24 = zI11110 | z23 | ((i210 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                        objL13 = c0127p.L();
                        if (z24) {
                            C0640a c0640a10 = new C0640a(r8, xVar, wVar, mVar, 4);
                            c0127p2.f0(c0640a10);
                            objL13 = c0640a10;
                        } else {
                            C0640a c0640a11 = new C0640a(r8, xVar, wVar, mVar, 4);
                            c0127p2.f0(c0640a11);
                            objL13 = c0640a11;
                        }
                        C0103d.c(mVar, (c) objL13, c0127p2);
                        if (i4 == 1) {
                            z25 = true;
                        } else {
                            z25 = false;
                        }
                        z26 = true;
                        q qVarB19 = V.a.b(nVar2, new s0(r8, x5, wVar, z210, z25, j13, i1, r8.f12413t, mVar.f2251e));
                        boolean zBooleanValue6 = ((Boolean) interfaceC0102c0R3.getValue()).booleanValue();
                        zI8 = c0127p2.i(r8) | ((i210 <= 32 && c0127p2.g(mVar)) || (i18 & 48) == 32) | c0127p2.i(c0011h);
                        objL14 = c0127p.L();
                        if (zI8) {
                            objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                            c0127p2.f0(objL14);
                        } else {
                            objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                            c0127p2.f0(objL14);
                        }
                        q qVarB110 = androidx.compose.ui.layout.a.b(V.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.foundation.text.input.internal.a.a(qVar, c0011h, r8, x5).c(androidx.compose.foundation.text.handwriting.a.a((D2.a) objL14, zBooleanValue6)).c(qVarA8), new M(hVar, r8, 10)), new M(r8, x5, 8)).c(qVarB19), new z0(b4, z5, iVar)).c(qVarH6).c(appendedSemanticsElement6), new A((C0914b0) r8, 0));
                        if (z5) {
                            z26 = false;
                        } else {
                            z26 = false;
                        }
                        if (z26) {
                            if (p057p.i0.a()) {
                                qVarB2 = nVar2;
                            } else {
                                qVarB2 = V.a.b(nVar2, new f0(0, x5));
                            }
                            nVar2 = qVarB2;
                        }
                        e(qVarB110, x5, R.f.b(-374338080, new C0945y(fVar, r8, j4, i5, i4, b4, wVar, rVar, qVarB, qVarA10, qVarB18, nVar2, cVar5, x5, z26, z6, cVar2, j13, bVar), c0127p), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                    } else {
                        bVar2 = bVar2;
                    }
                }
                interfaceC0094k = interfaceC0094k2;
                bVar = bVar2;
                c0048g2 = c0048g;
                l0Var = new l0(c0048g5, j4, Log.LOG_LEVEL_OFF, 1, z3, 1, bVar, interfaceC0094k, tVar);
                if (c0914b1.f12394a != l0Var) {
                    c0914b1.f12409p = true;
                }
                c0914b1.f12394a = l0Var;
                c4 = c0914b1.f12398e;
                a3 = c0914b1.f12397d;
                boolean zA3 = E2.l.a(i21, ((j) a3.f2f).c());
                c0048g3 = c0048g2;
                zA = E2.l.a(((J0.w) a3.f1e).f2271a, c0048g3);
                j5 = wVar.f2272b;
                if (zA) {
                    a3.f2f = new j(c0048g3, j5);
                    z7 = true;
                } else {
                    if (I.a(((J0.w) a3.f1e).f2272b, j5)) {
                        ((j) a3.f2f).f(I.e(j5), I.d(j5));
                        z7 = false;
                        z8 = true;
                    } else {
                        z7 = false;
                    }
                    if (i21 == null) {
                        j jVar6 = (j) a3.f2f;
                        jVar6.f2243d = -1;
                        jVar6.f2244e = -1;
                    } else {
                        j6 = i21.f627a;
                        if (!I.b(j6)) {
                            ((j) a3.f2f).e(I.e(j6), I.d(j6));
                        }
                    }
                    if (z7) {
                        j jVar7 = (j) a3.f2f;
                        jVar7.f2243d = -1;
                        jVar7.f2244e = -1;
                        wVarA = J0.w.a(wVar, null, 0L, 3);
                    } else {
                        j jVar8 = (j) a3.f2f;
                        jVar8.f2243d = -1;
                        jVar8.f2244e = -1;
                        wVarA = J0.w.a(wVar, null, 0L, 3);
                    }
                    wVar2 = (J0.w) a3.f1e;
                    a3.f1e = wVarA;
                    if (c4 != null) {
                        c4.a(wVar2, wVarA);
                    }
                    objL = c0127p.L();
                    if (objL == w5) {
                        objL = new I0();
                        c0127p2.f0(objL);
                    }
                    i1 = (I0) objL;
                    jCurrentTimeMillis = System.currentTimeMillis();
                    if (i1.f12328f) {
                        i1.f12327e = Long.valueOf(jCurrentTimeMillis);
                        i1.a(wVar);
                    } else {
                        l4 = i1.f12327e;
                        if (jCurrentTimeMillis > (l4 != null ? l4.longValue() : 0L) + ((long) DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS)) {
                            i1.f12327e = Long.valueOf(jCurrentTimeMillis);
                            i1.a(wVar);
                        }
                    }
                    objL2 = c0127p.L();
                    if (objL2 == w5) {
                        objL2 = new C.X(i1);
                        c0127p2.f0(objL2);
                    }
                    x3 = (C.X) objL2;
                    j7 = d4.f2207b;
                    x3.f422b = j7;
                    x3.f423c = c0914b1.f12413t;
                    x3.f424d = c0914b1;
                    x3.f425e.setValue(wVar);
                    x3.f426f = (InterfaceC0865c0) c0127p2.l(AbstractC0871f0.f11904d);
                    x3.f427g = (K0) c0127p2.l(AbstractC0871f0.f11915o);
                    x3.f428h = (p038k0.a) c0127p2.l(AbstractC0871f0.f11910j);
                    x3.f429i = pVar;
                    boolean z212 = !z6;
                    x3.f430j.setValue(Boolean.valueOf(z212));
                    x3.f431k.setValue(Boolean.valueOf(z5));
                    objL3 = c0127p.L();
                    if (objL3 == w5) {
                        C0144y c0144y3 = new C0144y(C0103d.B(c0127p));
                        c0127p2.f0(c0144y3);
                        objL3 = c0144y3;
                    }
                    cVar3 = ((C0144y) objL3).f2163d;
                    objL4 = c0127p.L();
                    if (objL4 == w5) {
                        objL4 = new p084w.c();
                        c0127p2.f0(objL4);
                    }
                    cVar4 = (p084w.c) objL4;
                    nVar = V.n.f3688a;
                    boolean zI21 = c0127p2.i(c0914b1);
                    i10 = i18 & 7168;
                    if (i10 == 2048) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z213 = zI21 | z9;
                    i11 = i18 & 57344;
                    if (i11 == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean zI121 = z213 | z10 | c0127p2.i(xVar);
                    if (i20 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z314 = zI121 | z11;
                    i12 = (i18 & 112) ^ 48;
                    if (i12 > 32) {
                    }
                    nVar2 = nVar;
                    if ((i18 & 48) != 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    zI = z12 | z314 | c0127p2.i(j7) | c0127p2.i(cVar3) | c0127p2.i(cVar4) | c0127p2.i(x3);
                    objL5 = c0127p.L();
                    if (zI) {
                        cVar5 = cVar4;
                        j8 = j7;
                        x4 = x3;
                        C c10 = new C(c0914b1, z5, z6, xVar, wVar, mVar, j8, x4, cVar3, cVar5);
                        c0127p2.f0(c10);
                        objL5 = c10;
                    } else {
                        cVar5 = cVar4;
                        j8 = j7;
                        x4 = x3;
                        C c11 = new C(c0914b1, z5, z6, xVar, wVar, mVar, j8, x4, cVar3, cVar5);
                        c0127p2.f0(c11);
                        objL5 = c11;
                    }
                    q qVarA11 = androidx.compose.foundation.c.a(androidx.compose.ui.focus.a.b(androidx.compose.ui.focus.a.a(nVar2, r3), (c) objL5), z5, iVar);
                    if (z5) {
                        z13 = false;
                    } else {
                        z13 = false;
                    }
                    InterfaceC0102c0 interfaceC0102c0R4 = C0103d.R(Boolean.valueOf(z13), c0127p2);
                    p064q2.y yVar4 = p064q2.y.f10150a;
                    x5 = x4;
                    zG = c0127p2.g(interfaceC0102c0R4) | c0127p2.i(c0914b1) | c0127p2.i(xVar) | c0127p2.i(x5) | ((i12 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                    objL6 = c0127p.L();
                    if (zG) {
                        w3 = w5;
                        if (objL6 != w3) {
                            i13 = i12;
                            w4 = w3;
                        }
                        C0103d.g((e) objL6, c0127p2, yVar4);
                        zI2 = c0127p2.i(c0914b1);
                        objL7 = c0127p.L();
                        if (zI2) {
                            objL7 = new A(c0914b1, 1);
                            c0127p2.f0(objL7);
                        } else {
                            objL7 = new A(c0914b1, 1);
                            c0127p2.f0(objL7);
                        }
                        qVarA = p054o0.w.a(nVar2, 8675309, new C.C((c) objL7, null));
                        boolean zI11111 = c0127p2.i(c0914b1);
                        if (i11 == 16384) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        boolean z315 = zI11111 | z14;
                        if (i10 == 2048) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        j9 = j8;
                        zI3 = z315 | z15 | c0127p2.i(j9) | c0127p2.i(x5);
                        objL8 = c0127p.L();
                        if (zI3) {
                            j10 = j9;
                            E e16 = new E(c0914b1, r3, z6, z5, x5, j10);
                            c0127p2.f0(e16);
                            objL8 = e16;
                        } else {
                            j10 = j9;
                            E e17 = new E(c0914b1, r3, z6, z5, x5, j10);
                            c0127p2.f0(e17);
                            objL8 = e17;
                        }
                        cVar6 = (c) objL8;
                        if (z5) {
                            qVarA = V.a.b(qVarA, new H(cVar6, iVar));
                        }
                        G g111 = x5.f441u;
                        U u10 = x5.f440t;
                        q qVarH7 = p054o0.q.h(qVarA.c(new SuspendPointerInputElement(g111, u10, new C0040y(g111, u10, null), 4)), f12369b);
                        boolean zI11112 = c0127p2.i(c0914b1);
                        if (i20 == 4) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        j11 = j10;
                        zI4 = zI11112 | z16 | c0127p2.i(j11);
                        objL9 = c0127p.L();
                        if (zI4) {
                            wVar3 = wVar;
                            objL9 = new S.h(c0914b1, wVar3, j11, 11);
                            c0127p2.f0(objL9);
                        } else {
                            wVar3 = wVar;
                            objL9 = new S.h(c0914b1, wVar3, j11, 11);
                            c0127p2.f0(objL9);
                        }
                        q qVarA12 = androidx.compose.ui.draw.a.a(nVar2, (c) objL9);
                        boolean zI11113 = c0127p2.i(c0914b1);
                        if (r5 == 2048) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        boolean zG10 = zI11113 | z17 | c0127p2.g(t4) | c0127p2.i(x5);
                        if (i20 == 4) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        zI5 = zG10 | z18 | c0127p2.i(j11);
                        objL10 = c0127p.L();
                        if (zI5) {
                            j12 = j11;
                            D d16 = new D(c0914b1, z5, t4, x5, wVar, j12);
                            c0127p2.f0(d16);
                            objL10 = d16;
                        } else {
                            j12 = j11;
                            D d17 = new D(c0914b1, z5, t4, x5, wVar, j12);
                            c0127p2.f0(d17);
                            objL10 = d17;
                        }
                        q qVarB111 = androidx.compose.ui.layout.a.b(nVar2, (c) objL10);
                        boolean zI11114 = c0127p2.i(d4);
                        if (r6 == 4) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        boolean z316 = zI11114 | z19;
                        if (i10 == 2048) {
                            z20 = true;
                        } else {
                            z20 = false;
                        }
                        boolean zH7 = z316 | z20 | c0127p2.h(false);
                        if (i11 == 16384) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                        j13 = j12;
                        i14 = i13;
                        zI6 = zH7 | z21 | c0127p2.i(c0914b1) | c0127p2.i(j13) | c0127p2.i(x5) | ((i14 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                        objL11 = c0127p.L();
                        if (zI6) {
                            i15 = i14;
                            G g112 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                            c0127p2.f0(g112);
                            objL11 = g112;
                        } else {
                            i15 = i14;
                            G g113 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                            c0127p2.f0(g113);
                            objL11 = g113;
                        }
                        AtomicInteger atomicInteger7 = B0.j.f287a;
                        AppendedSemanticsElement appendedSemanticsElement7 = new AppendedSemanticsElement((c) objL11, true);
                        if (!z5) {
                            z22 = false;
                        } else {
                            z22 = false;
                        }
                        float f10 = p0.f12567a;
                        if (z22) {
                            qVarB = V.a.b(nVar2, new o0(abstractC0514p, r8, wVar, j13));
                        } else {
                            qVarB = nVar2;
                        }
                        zI7 = c0127p2.i(x5);
                        objL12 = c0127p.L();
                        W w12 = w4;
                        if (zI7) {
                            objL12 = new C0940t(x5, 0);
                            c0127p2.f0(objL12);
                        } else {
                            objL12 = new C0940t(x5, 0);
                            c0127p2.f0(objL12);
                        }
                        C0103d.c(x5, (c) objL12, c0127p2);
                        boolean zI11115 = c0127p2.i(r8) | c0127p2.i(xVar);
                        if (i20 == 4) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        int i211 = i15;
                        z24 = zI11115 | z23 | ((i211 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                        objL13 = c0127p.L();
                        if (z24) {
                            C0640a c0640a12 = new C0640a(r8, xVar, wVar, mVar, 4);
                            c0127p2.f0(c0640a12);
                            objL13 = c0640a12;
                        } else {
                            C0640a c0640a13 = new C0640a(r8, xVar, wVar, mVar, 4);
                            c0127p2.f0(c0640a13);
                            objL13 = c0640a13;
                        }
                        C0103d.c(mVar, (c) objL13, c0127p2);
                        if (i4 == 1) {
                            z25 = true;
                        } else {
                            z25 = false;
                        }
                        z26 = true;
                        q qVarB112 = V.a.b(nVar2, new s0(r8, x5, wVar, z212, z25, j13, i1, r8.f12413t, mVar.f2251e));
                        boolean zBooleanValue7 = ((Boolean) interfaceC0102c0R4.getValue()).booleanValue();
                        zI8 = c0127p2.i(r8) | ((i211 <= 32 && c0127p2.g(mVar)) || (i18 & 48) == 32) | c0127p2.i(c0011h);
                        objL14 = c0127p.L();
                        if (zI8) {
                            objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                            c0127p2.f0(objL14);
                        } else {
                            objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                            c0127p2.f0(objL14);
                        }
                        q qVarB113 = androidx.compose.ui.layout.a.b(V.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.foundation.text.input.internal.a.a(qVar, c0011h, r8, x5).c(androidx.compose.foundation.text.handwriting.a.a((D2.a) objL14, zBooleanValue7)).c(qVarA11), new M(hVar, r8, 10)), new M(r8, x5, 8)).c(qVarB112), new z0(b4, z5, iVar)).c(qVarH7).c(appendedSemanticsElement7), new A((C0914b0) r8, 0));
                        if (z5) {
                            z26 = false;
                        } else {
                            z26 = false;
                        }
                        if (z26) {
                            if (p057p.i0.a()) {
                                qVarB2 = nVar2;
                            } else {
                                qVarB2 = V.a.b(nVar2, new f0(0, x5));
                            }
                            nVar2 = qVarB2;
                        }
                        e(qVarB113, x5, R.f.b(-374338080, new C0945y(fVar, r8, j4, i5, i4, b4, wVar, rVar, qVarB, qVarA12, qVarB111, nVar2, cVar5, x5, z26, z6, cVar2, j13, bVar), c0127p), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                    } else {
                        w3 = r5;
                    }
                    w4 = w3;
                    i13 = i12;
                    C0939s c0939s4 = new C0939s(c0914b1, interfaceC0102c0R4, xVar, x5, mVar, null);
                    c0127p2.f0(c0939s4);
                    objL6 = c0939s4;
                    C0103d.g((e) objL6, c0127p2, yVar4);
                    zI2 = c0127p2.i(c0914b1);
                    objL7 = c0127p.L();
                    if (zI2) {
                        objL7 = new A(c0914b1, 1);
                        c0127p2.f0(objL7);
                    } else {
                        objL7 = new A(c0914b1, 1);
                        c0127p2.f0(objL7);
                    }
                    qVarA = p054o0.w.a(nVar2, 8675309, new C.C((c) objL7, null));
                    boolean zI11116 = c0127p2.i(c0914b1);
                    if (i11 == 16384) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    boolean z317 = zI11116 | z14;
                    if (i10 == 2048) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    j9 = j8;
                    zI3 = z317 | z15 | c0127p2.i(j9) | c0127p2.i(x5);
                    objL8 = c0127p.L();
                    if (zI3) {
                        j10 = j9;
                        E e18 = new E(c0914b1, r3, z6, z5, x5, j10);
                        c0127p2.f0(e18);
                        objL8 = e18;
                    } else {
                        j10 = j9;
                        E e19 = new E(c0914b1, r3, z6, z5, x5, j10);
                        c0127p2.f0(e19);
                        objL8 = e19;
                    }
                    cVar6 = (c) objL8;
                    if (z5) {
                        qVarA = V.a.b(qVarA, new H(cVar6, iVar));
                    }
                    G g114 = x5.f441u;
                    U u11 = x5.f440t;
                    q qVarH8 = p054o0.q.h(qVarA.c(new SuspendPointerInputElement(g114, u11, new C0040y(g114, u11, null), 4)), f12369b);
                    boolean zI11117 = c0127p2.i(c0914b1);
                    if (i20 == 4) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    j11 = j10;
                    zI4 = zI11117 | z16 | c0127p2.i(j11);
                    objL9 = c0127p.L();
                    if (zI4) {
                        wVar3 = wVar;
                        objL9 = new S.h(c0914b1, wVar3, j11, 11);
                        c0127p2.f0(objL9);
                    } else {
                        wVar3 = wVar;
                        objL9 = new S.h(c0914b1, wVar3, j11, 11);
                        c0127p2.f0(objL9);
                    }
                    q qVarA13 = androidx.compose.ui.draw.a.a(nVar2, (c) objL9);
                    boolean zI11118 = c0127p2.i(c0914b1);
                    if (r5 == 2048) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    boolean zG11 = zI11118 | z17 | c0127p2.g(t4) | c0127p2.i(x5);
                    if (i20 == 4) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zI5 = zG11 | z18 | c0127p2.i(j11);
                    objL10 = c0127p.L();
                    if (zI5) {
                        j12 = j11;
                        D d18 = new D(c0914b1, z5, t4, x5, wVar, j12);
                        c0127p2.f0(d18);
                        objL10 = d18;
                    } else {
                        j12 = j11;
                        D d19 = new D(c0914b1, z5, t4, x5, wVar, j12);
                        c0127p2.f0(d19);
                        objL10 = d19;
                    }
                    q qVarB114 = androidx.compose.ui.layout.a.b(nVar2, (c) objL10);
                    boolean zI11119 = c0127p2.i(d4);
                    if (r6 == 4) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    boolean z318 = zI11119 | z19;
                    if (i10 == 2048) {
                        z20 = true;
                    } else {
                        z20 = false;
                    }
                    boolean zH8 = z318 | z20 | c0127p2.h(false);
                    if (i11 == 16384) {
                        z21 = true;
                    } else {
                        z21 = false;
                    }
                    j13 = j12;
                    i14 = i13;
                    zI6 = zH8 | z21 | c0127p2.i(c0914b1) | c0127p2.i(j13) | c0127p2.i(x5) | ((i14 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                    objL11 = c0127p.L();
                    if (zI6) {
                        i15 = i14;
                        G g115 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                        c0127p2.f0(g115);
                        objL11 = g115;
                    } else {
                        i15 = i14;
                        G g116 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                        c0127p2.f0(g116);
                        objL11 = g116;
                    }
                    AtomicInteger atomicInteger8 = B0.j.f287a;
                    AppendedSemanticsElement appendedSemanticsElement8 = new AppendedSemanticsElement((c) objL11, true);
                    if (!z5) {
                        z22 = false;
                    } else {
                        z22 = false;
                    }
                    float f11 = p0.f12567a;
                    if (z22) {
                        qVarB = V.a.b(nVar2, new o0(abstractC0514p, r8, wVar, j13));
                    } else {
                        qVarB = nVar2;
                    }
                    zI7 = c0127p2.i(x5);
                    objL12 = c0127p.L();
                    W w13 = w4;
                    if (zI7) {
                        objL12 = new C0940t(x5, 0);
                        c0127p2.f0(objL12);
                    } else {
                        objL12 = new C0940t(x5, 0);
                        c0127p2.f0(objL12);
                    }
                    C0103d.c(x5, (c) objL12, c0127p2);
                    boolean zI111110 = c0127p2.i(r8) | c0127p2.i(xVar);
                    if (i20 == 4) {
                        z23 = true;
                    } else {
                        z23 = false;
                    }
                    int i212 = i15;
                    z24 = zI111110 | z23 | ((i212 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                    objL13 = c0127p.L();
                    if (z24) {
                        C0640a c0640a14 = new C0640a(r8, xVar, wVar, mVar, 4);
                        c0127p2.f0(c0640a14);
                        objL13 = c0640a14;
                    } else {
                        C0640a c0640a15 = new C0640a(r8, xVar, wVar, mVar, 4);
                        c0127p2.f0(c0640a15);
                        objL13 = c0640a15;
                    }
                    C0103d.c(mVar, (c) objL13, c0127p2);
                    if (i4 == 1) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    z26 = true;
                    q qVarB115 = V.a.b(nVar2, new s0(r8, x5, wVar, z212, z25, j13, i1, r8.f12413t, mVar.f2251e));
                    boolean zBooleanValue8 = ((Boolean) interfaceC0102c0R4.getValue()).booleanValue();
                    zI8 = c0127p2.i(r8) | ((i212 <= 32 && c0127p2.g(mVar)) || (i18 & 48) == 32) | c0127p2.i(c0011h);
                    objL14 = c0127p.L();
                    if (zI8) {
                        objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                        c0127p2.f0(objL14);
                    } else {
                        objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                        c0127p2.f0(objL14);
                    }
                    q qVarB116 = androidx.compose.ui.layout.a.b(V.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.foundation.text.input.internal.a.a(qVar, c0011h, r8, x5).c(androidx.compose.foundation.text.handwriting.a.a((D2.a) objL14, zBooleanValue8)).c(qVarA11), new M(hVar, r8, 10)), new M(r8, x5, 8)).c(qVarB115), new z0(b4, z5, iVar)).c(qVarH8).c(appendedSemanticsElement8), new A((C0914b0) r8, 0));
                    if (z5) {
                        z26 = false;
                    } else {
                        z26 = false;
                    }
                    if (z26) {
                        if (p057p.i0.a()) {
                            qVarB2 = nVar2;
                        } else {
                            qVarB2 = V.a.b(nVar2, new f0(0, x5));
                        }
                        nVar2 = qVarB2;
                    }
                    e(qVarB116, x5, R.f.b(-374338080, new C0945y(fVar, r8, j4, i5, i4, b4, wVar, rVar, qVarB, qVarA13, qVarB114, nVar2, cVar5, x5, z26, z6, cVar2, j13, bVar), c0127p), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                }
                z8 = false;
                if (i21 == null) {
                    j jVar9 = (j) a3.f2f;
                    jVar9.f2243d = -1;
                    jVar9.f2244e = -1;
                } else {
                    j6 = i21.f627a;
                    if (!I.b(j6)) {
                        ((j) a3.f2f).e(I.e(j6), I.d(j6));
                    }
                }
                if (z7) {
                    j jVar10 = (j) a3.f2f;
                    jVar10.f2243d = -1;
                    jVar10.f2244e = -1;
                    wVarA = J0.w.a(wVar, null, 0L, 3);
                } else {
                    j jVar11 = (j) a3.f2f;
                    jVar11.f2243d = -1;
                    jVar11.f2244e = -1;
                    wVarA = J0.w.a(wVar, null, 0L, 3);
                }
                wVar2 = (J0.w) a3.f1e;
                a3.f1e = wVarA;
                if (c4 != null) {
                    c4.a(wVar2, wVarA);
                }
                objL = c0127p.L();
                if (objL == w5) {
                    objL = new I0();
                    c0127p2.f0(objL);
                }
                i1 = (I0) objL;
                jCurrentTimeMillis = System.currentTimeMillis();
                if (i1.f12328f) {
                    i1.f12327e = Long.valueOf(jCurrentTimeMillis);
                    i1.a(wVar);
                } else {
                    l4 = i1.f12327e;
                    if (jCurrentTimeMillis > (l4 != null ? l4.longValue() : 0L) + ((long) DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS)) {
                        i1.f12327e = Long.valueOf(jCurrentTimeMillis);
                        i1.a(wVar);
                    }
                }
                objL2 = c0127p.L();
                if (objL2 == w5) {
                    objL2 = new C.X(i1);
                    c0127p2.f0(objL2);
                }
                x3 = (C.X) objL2;
                j7 = d4.f2207b;
                x3.f422b = j7;
                x3.f423c = c0914b1.f12413t;
                x3.f424d = c0914b1;
                x3.f425e.setValue(wVar);
                x3.f426f = (InterfaceC0865c0) c0127p2.l(AbstractC0871f0.f11904d);
                x3.f427g = (K0) c0127p2.l(AbstractC0871f0.f11915o);
                x3.f428h = (p038k0.a) c0127p2.l(AbstractC0871f0.f11910j);
                x3.f429i = pVar;
                boolean z214 = !z6;
                x3.f430j.setValue(Boolean.valueOf(z214));
                x3.f431k.setValue(Boolean.valueOf(z5));
                objL3 = c0127p.L();
                if (objL3 == w5) {
                    C0144y c0144y4 = new C0144y(C0103d.B(c0127p));
                    c0127p2.f0(c0144y4);
                    objL3 = c0144y4;
                }
                cVar3 = ((C0144y) objL3).f2163d;
                objL4 = c0127p.L();
                if (objL4 == w5) {
                    objL4 = new p084w.c();
                    c0127p2.f0(objL4);
                }
                cVar4 = (p084w.c) objL4;
                nVar = V.n.f3688a;
                boolean zI22 = c0127p2.i(c0914b1);
                i10 = i18 & 7168;
                if (i10 == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z215 = zI22 | z9;
                i11 = i18 & 57344;
                if (i11 == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean zI122 = z215 | z10 | c0127p2.i(xVar);
                if (i20 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z319 = zI122 | z11;
                i12 = (i18 & 112) ^ 48;
                if (i12 > 32) {
                }
                nVar2 = nVar;
                if ((i18 & 48) != 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zI = z12 | z319 | c0127p2.i(j7) | c0127p2.i(cVar3) | c0127p2.i(cVar4) | c0127p2.i(x3);
                objL5 = c0127p.L();
                if (zI) {
                    cVar5 = cVar4;
                    j8 = j7;
                    x4 = x3;
                    C c12 = new C(c0914b1, z5, z6, xVar, wVar, mVar, j8, x4, cVar3, cVar5);
                    c0127p2.f0(c12);
                    objL5 = c12;
                } else {
                    cVar5 = cVar4;
                    j8 = j7;
                    x4 = x3;
                    C c13 = new C(c0914b1, z5, z6, xVar, wVar, mVar, j8, x4, cVar3, cVar5);
                    c0127p2.f0(c13);
                    objL5 = c13;
                }
                q qVarA14 = androidx.compose.foundation.c.a(androidx.compose.ui.focus.a.b(androidx.compose.ui.focus.a.a(nVar2, r3), (c) objL5), z5, iVar);
                if (z5) {
                    z13 = false;
                } else {
                    z13 = false;
                }
                InterfaceC0102c0 interfaceC0102c0R5 = C0103d.R(Boolean.valueOf(z13), c0127p2);
                p064q2.y yVar5 = p064q2.y.f10150a;
                x5 = x4;
                zG = c0127p2.g(interfaceC0102c0R5) | c0127p2.i(c0914b1) | c0127p2.i(xVar) | c0127p2.i(x5) | ((i12 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                objL6 = c0127p.L();
                if (zG) {
                    w3 = w5;
                    if (objL6 != w3) {
                        i13 = i12;
                        w4 = w3;
                    }
                    C0103d.g((e) objL6, c0127p2, yVar5);
                    zI2 = c0127p2.i(c0914b1);
                    objL7 = c0127p.L();
                    if (zI2) {
                        objL7 = new A(c0914b1, 1);
                        c0127p2.f0(objL7);
                    } else {
                        objL7 = new A(c0914b1, 1);
                        c0127p2.f0(objL7);
                    }
                    qVarA = p054o0.w.a(nVar2, 8675309, new C.C((c) objL7, null));
                    boolean zI111111 = c0127p2.i(c0914b1);
                    if (i11 == 16384) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    boolean z3110 = zI111111 | z14;
                    if (i10 == 2048) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    j9 = j8;
                    zI3 = z3110 | z15 | c0127p2.i(j9) | c0127p2.i(x5);
                    objL8 = c0127p.L();
                    if (zI3) {
                        j10 = j9;
                        E e110 = new E(c0914b1, r3, z6, z5, x5, j10);
                        c0127p2.f0(e110);
                        objL8 = e110;
                    } else {
                        j10 = j9;
                        E e111 = new E(c0914b1, r3, z6, z5, x5, j10);
                        c0127p2.f0(e111);
                        objL8 = e111;
                    }
                    cVar6 = (c) objL8;
                    if (z5) {
                        qVarA = V.a.b(qVarA, new H(cVar6, iVar));
                    }
                    G g117 = x5.f441u;
                    U u12 = x5.f440t;
                    q qVarH9 = p054o0.q.h(qVarA.c(new SuspendPointerInputElement(g117, u12, new C0040y(g117, u12, null), 4)), f12369b);
                    boolean zI111112 = c0127p2.i(c0914b1);
                    if (i20 == 4) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    j11 = j10;
                    zI4 = zI111112 | z16 | c0127p2.i(j11);
                    objL9 = c0127p.L();
                    if (zI4) {
                        wVar3 = wVar;
                        objL9 = new S.h(c0914b1, wVar3, j11, 11);
                        c0127p2.f0(objL9);
                    } else {
                        wVar3 = wVar;
                        objL9 = new S.h(c0914b1, wVar3, j11, 11);
                        c0127p2.f0(objL9);
                    }
                    q qVarA15 = androidx.compose.ui.draw.a.a(nVar2, (c) objL9);
                    boolean zI111113 = c0127p2.i(c0914b1);
                    if (r5 == 2048) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    boolean zG12 = zI111113 | z17 | c0127p2.g(t4) | c0127p2.i(x5);
                    if (i20 == 4) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zI5 = zG12 | z18 | c0127p2.i(j11);
                    objL10 = c0127p.L();
                    if (zI5) {
                        j12 = j11;
                        D d110 = new D(c0914b1, z5, t4, x5, wVar, j12);
                        c0127p2.f0(d110);
                        objL10 = d110;
                    } else {
                        j12 = j11;
                        D d111 = new D(c0914b1, z5, t4, x5, wVar, j12);
                        c0127p2.f0(d111);
                        objL10 = d111;
                    }
                    q qVarB117 = androidx.compose.ui.layout.a.b(nVar2, (c) objL10);
                    boolean zI111114 = c0127p2.i(d4);
                    if (r6 == 4) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    boolean z3111 = zI111114 | z19;
                    if (i10 == 2048) {
                        z20 = true;
                    } else {
                        z20 = false;
                    }
                    boolean zH9 = z3111 | z20 | c0127p2.h(false);
                    if (i11 == 16384) {
                        z21 = true;
                    } else {
                        z21 = false;
                    }
                    j13 = j12;
                    i14 = i13;
                    zI6 = zH9 | z21 | c0127p2.i(c0914b1) | c0127p2.i(j13) | c0127p2.i(x5) | ((i14 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                    objL11 = c0127p.L();
                    if (zI6) {
                        i15 = i14;
                        G g118 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                        c0127p2.f0(g118);
                        objL11 = g118;
                    } else {
                        i15 = i14;
                        G g119 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                        c0127p2.f0(g119);
                        objL11 = g119;
                    }
                    AtomicInteger atomicInteger9 = B0.j.f287a;
                    AppendedSemanticsElement appendedSemanticsElement9 = new AppendedSemanticsElement((c) objL11, true);
                    if (!z5) {
                        z22 = false;
                    } else {
                        z22 = false;
                    }
                    float f12 = p0.f12567a;
                    if (z22) {
                        qVarB = V.a.b(nVar2, new o0(abstractC0514p, r8, wVar, j13));
                    } else {
                        qVarB = nVar2;
                    }
                    zI7 = c0127p2.i(x5);
                    objL12 = c0127p.L();
                    W w14 = w4;
                    if (zI7) {
                        objL12 = new C0940t(x5, 0);
                        c0127p2.f0(objL12);
                    } else {
                        objL12 = new C0940t(x5, 0);
                        c0127p2.f0(objL12);
                    }
                    C0103d.c(x5, (c) objL12, c0127p2);
                    boolean zI111115 = c0127p2.i(r8) | c0127p2.i(xVar);
                    if (i20 == 4) {
                        z23 = true;
                    } else {
                        z23 = false;
                    }
                    int i213 = i15;
                    z24 = zI111115 | z23 | ((i213 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                    objL13 = c0127p.L();
                    if (z24) {
                        C0640a c0640a16 = new C0640a(r8, xVar, wVar, mVar, 4);
                        c0127p2.f0(c0640a16);
                        objL13 = c0640a16;
                    } else {
                        C0640a c0640a17 = new C0640a(r8, xVar, wVar, mVar, 4);
                        c0127p2.f0(c0640a17);
                        objL13 = c0640a17;
                    }
                    C0103d.c(mVar, (c) objL13, c0127p2);
                    if (i4 == 1) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    z26 = true;
                    q qVarB118 = V.a.b(nVar2, new s0(r8, x5, wVar, z214, z25, j13, i1, r8.f12413t, mVar.f2251e));
                    boolean zBooleanValue9 = ((Boolean) interfaceC0102c0R5.getValue()).booleanValue();
                    zI8 = c0127p2.i(r8) | ((i213 <= 32 && c0127p2.g(mVar)) || (i18 & 48) == 32) | c0127p2.i(c0011h);
                    objL14 = c0127p.L();
                    if (zI8) {
                        objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                        c0127p2.f0(objL14);
                    } else {
                        objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                        c0127p2.f0(objL14);
                    }
                    q qVarB119 = androidx.compose.ui.layout.a.b(V.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.foundation.text.input.internal.a.a(qVar, c0011h, r8, x5).c(androidx.compose.foundation.text.handwriting.a.a((D2.a) objL14, zBooleanValue9)).c(qVarA14), new M(hVar, r8, 10)), new M(r8, x5, 8)).c(qVarB118), new z0(b4, z5, iVar)).c(qVarH9).c(appendedSemanticsElement9), new A((C0914b0) r8, 0));
                    if (z5) {
                        z26 = false;
                    } else {
                        z26 = false;
                    }
                    if (z26) {
                        if (p057p.i0.a()) {
                            qVarB2 = nVar2;
                        } else {
                            qVarB2 = V.a.b(nVar2, new f0(0, x5));
                        }
                        nVar2 = qVarB2;
                    }
                    e(qVarB119, x5, R.f.b(-374338080, new C0945y(fVar, r8, j4, i5, i4, b4, wVar, rVar, qVarB, qVarA15, qVarB117, nVar2, cVar5, x5, z26, z6, cVar2, j13, bVar), c0127p), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                } else {
                    w3 = r5;
                }
                w4 = w3;
                i13 = i12;
                C0939s c0939s5 = new C0939s(c0914b1, interfaceC0102c0R5, xVar, x5, mVar, null);
                c0127p2.f0(c0939s5);
                objL6 = c0939s5;
                C0103d.g((e) objL6, c0127p2, yVar5);
                zI2 = c0127p2.i(c0914b1);
                objL7 = c0127p.L();
                if (zI2) {
                    objL7 = new A(c0914b1, 1);
                    c0127p2.f0(objL7);
                } else {
                    objL7 = new A(c0914b1, 1);
                    c0127p2.f0(objL7);
                }
                qVarA = p054o0.w.a(nVar2, 8675309, new C.C((c) objL7, null));
                boolean zI111116 = c0127p2.i(c0914b1);
                if (i11 == 16384) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                boolean z3112 = zI111116 | z14;
                if (i10 == 2048) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                j9 = j8;
                zI3 = z3112 | z15 | c0127p2.i(j9) | c0127p2.i(x5);
                objL8 = c0127p.L();
                if (zI3) {
                    j10 = j9;
                    E e112 = new E(c0914b1, r3, z6, z5, x5, j10);
                    c0127p2.f0(e112);
                    objL8 = e112;
                } else {
                    j10 = j9;
                    E e113 = new E(c0914b1, r3, z6, z5, x5, j10);
                    c0127p2.f0(e113);
                    objL8 = e113;
                }
                cVar6 = (c) objL8;
                if (z5) {
                    qVarA = V.a.b(qVarA, new H(cVar6, iVar));
                }
                G g1110 = x5.f441u;
                U u13 = x5.f440t;
                q qVarH10 = p054o0.q.h(qVarA.c(new SuspendPointerInputElement(g1110, u13, new C0040y(g1110, u13, null), 4)), f12369b);
                boolean zI111117 = c0127p2.i(c0914b1);
                if (i20 == 4) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                j11 = j10;
                zI4 = zI111117 | z16 | c0127p2.i(j11);
                objL9 = c0127p.L();
                if (zI4) {
                    wVar3 = wVar;
                    objL9 = new S.h(c0914b1, wVar3, j11, 11);
                    c0127p2.f0(objL9);
                } else {
                    wVar3 = wVar;
                    objL9 = new S.h(c0914b1, wVar3, j11, 11);
                    c0127p2.f0(objL9);
                }
                q qVarA16 = androidx.compose.ui.draw.a.a(nVar2, (c) objL9);
                boolean zI111118 = c0127p2.i(c0914b1);
                if (r5 == 2048) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                boolean zG13 = zI111118 | z17 | c0127p2.g(t4) | c0127p2.i(x5);
                if (i20 == 4) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                zI5 = zG13 | z18 | c0127p2.i(j11);
                objL10 = c0127p.L();
                if (zI5) {
                    j12 = j11;
                    D d112 = new D(c0914b1, z5, t4, x5, wVar, j12);
                    c0127p2.f0(d112);
                    objL10 = d112;
                } else {
                    j12 = j11;
                    D d113 = new D(c0914b1, z5, t4, x5, wVar, j12);
                    c0127p2.f0(d113);
                    objL10 = d113;
                }
                q qVarB1110 = androidx.compose.ui.layout.a.b(nVar2, (c) objL10);
                boolean zI111119 = c0127p2.i(d4);
                if (r6 == 4) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                boolean z3113 = zI111119 | z19;
                if (i10 == 2048) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                boolean zH10 = z3113 | z20 | c0127p2.h(false);
                if (i11 == 16384) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                j13 = j12;
                i14 = i13;
                zI6 = zH10 | z21 | c0127p2.i(c0914b1) | c0127p2.i(j13) | c0127p2.i(x5) | ((i14 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                objL11 = c0127p.L();
                if (zI6) {
                    i15 = i14;
                    G g1111 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                    c0127p2.f0(g1111);
                    objL11 = g1111;
                } else {
                    i15 = i14;
                    G g1112 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                    c0127p2.f0(g1112);
                    objL11 = g1112;
                }
                AtomicInteger atomicInteger10 = B0.j.f287a;
                AppendedSemanticsElement appendedSemanticsElement10 = new AppendedSemanticsElement((c) objL11, true);
                if (!z5) {
                    z22 = false;
                } else {
                    z22 = false;
                }
                float f13 = p0.f12567a;
                if (z22) {
                    qVarB = V.a.b(nVar2, new o0(abstractC0514p, r8, wVar, j13));
                } else {
                    qVarB = nVar2;
                }
                zI7 = c0127p2.i(x5);
                objL12 = c0127p.L();
                W w15 = w4;
                if (zI7) {
                    objL12 = new C0940t(x5, 0);
                    c0127p2.f0(objL12);
                } else {
                    objL12 = new C0940t(x5, 0);
                    c0127p2.f0(objL12);
                }
                C0103d.c(x5, (c) objL12, c0127p2);
                boolean zI1111110 = c0127p2.i(r8) | c0127p2.i(xVar);
                if (i20 == 4) {
                    z23 = true;
                } else {
                    z23 = false;
                }
                int i214 = i15;
                z24 = zI1111110 | z23 | ((i214 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                objL13 = c0127p.L();
                if (z24) {
                    C0640a c0640a18 = new C0640a(r8, xVar, wVar, mVar, 4);
                    c0127p2.f0(c0640a18);
                    objL13 = c0640a18;
                } else {
                    C0640a c0640a19 = new C0640a(r8, xVar, wVar, mVar, 4);
                    c0127p2.f0(c0640a19);
                    objL13 = c0640a19;
                }
                C0103d.c(mVar, (c) objL13, c0127p2);
                if (i4 == 1) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                z26 = true;
                q qVarB1111 = V.a.b(nVar2, new s0(r8, x5, wVar, z214, z25, j13, i1, r8.f12413t, mVar.f2251e));
                boolean zBooleanValue10 = ((Boolean) interfaceC0102c0R5.getValue()).booleanValue();
                zI8 = c0127p2.i(r8) | ((i214 <= 32 && c0127p2.g(mVar)) || (i18 & 48) == 32) | c0127p2.i(c0011h);
                objL14 = c0127p.L();
                if (zI8) {
                    objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                    c0127p2.f0(objL14);
                } else {
                    objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                    c0127p2.f0(objL14);
                }
                q qVarB1112 = androidx.compose.ui.layout.a.b(V.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.foundation.text.input.internal.a.a(qVar, c0011h, r8, x5).c(androidx.compose.foundation.text.handwriting.a.a((D2.a) objL14, zBooleanValue10)).c(qVarA14), new M(hVar, r8, 10)), new M(r8, x5, 8)).c(qVarB1111), new z0(b4, z5, iVar)).c(qVarH10).c(appendedSemanticsElement10), new A((C0914b0) r8, 0));
                if (z5) {
                    z26 = false;
                } else {
                    z26 = false;
                }
                if (z26) {
                    if (p057p.i0.a()) {
                        qVarB2 = nVar2;
                    } else {
                        qVarB2 = V.a.b(nVar2, new f0(0, x5));
                    }
                    nVar2 = qVarB2;
                }
                e(qVarB1112, x5, R.f.b(-374338080, new C0945y(fVar, r8, j4, i5, i4, b4, wVar, rVar, qVarB, qVarA16, qVarB1110, nVar2, cVar5, x5, z26, z6, cVar2, j13, bVar), c0127p), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
            }
            c0048g = c0048g4;
            interfaceC0094k = interfaceC0094k2;
            bVar = bVar2;
            c0048g2 = c0048g;
            l0Var = new l0(c0048g5, j4, Log.LOG_LEVEL_OFF, 1, z3, 1, bVar, interfaceC0094k, tVar);
            if (c0914b1.f12394a != l0Var) {
                c0914b1.f12409p = true;
            }
            c0914b1.f12394a = l0Var;
            c4 = c0914b1.f12398e;
            a3 = c0914b1.f12397d;
            boolean zA4 = E2.l.a(i21, ((j) a3.f2f).c());
            c0048g3 = c0048g2;
            zA = E2.l.a(((J0.w) a3.f1e).f2271a, c0048g3);
            j5 = wVar.f2272b;
            if (zA) {
                a3.f2f = new j(c0048g3, j5);
                z7 = true;
            } else {
                if (I.a(((J0.w) a3.f1e).f2272b, j5)) {
                    ((j) a3.f2f).f(I.e(j5), I.d(j5));
                    z7 = false;
                    z8 = true;
                } else {
                    z7 = false;
                }
                if (i21 == null) {
                    j jVar12 = (j) a3.f2f;
                    jVar12.f2243d = -1;
                    jVar12.f2244e = -1;
                } else {
                    j6 = i21.f627a;
                    if (!I.b(j6)) {
                        ((j) a3.f2f).e(I.e(j6), I.d(j6));
                    }
                }
                if (z7) {
                    j jVar13 = (j) a3.f2f;
                    jVar13.f2243d = -1;
                    jVar13.f2244e = -1;
                    wVarA = J0.w.a(wVar, null, 0L, 3);
                } else {
                    j jVar14 = (j) a3.f2f;
                    jVar14.f2243d = -1;
                    jVar14.f2244e = -1;
                    wVarA = J0.w.a(wVar, null, 0L, 3);
                }
                wVar2 = (J0.w) a3.f1e;
                a3.f1e = wVarA;
                if (c4 != null) {
                    c4.a(wVar2, wVarA);
                }
                objL = c0127p.L();
                if (objL == w5) {
                    objL = new I0();
                    c0127p2.f0(objL);
                }
                i1 = (I0) objL;
                jCurrentTimeMillis = System.currentTimeMillis();
                if (i1.f12328f) {
                    i1.f12327e = Long.valueOf(jCurrentTimeMillis);
                    i1.a(wVar);
                } else {
                    l4 = i1.f12327e;
                    if (jCurrentTimeMillis > (l4 != null ? l4.longValue() : 0L) + ((long) DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS)) {
                        i1.f12327e = Long.valueOf(jCurrentTimeMillis);
                        i1.a(wVar);
                    }
                }
                objL2 = c0127p.L();
                if (objL2 == w5) {
                    objL2 = new C.X(i1);
                    c0127p2.f0(objL2);
                }
                x3 = (C.X) objL2;
                j7 = d4.f2207b;
                x3.f422b = j7;
                x3.f423c = c0914b1.f12413t;
                x3.f424d = c0914b1;
                x3.f425e.setValue(wVar);
                x3.f426f = (InterfaceC0865c0) c0127p2.l(AbstractC0871f0.f11904d);
                x3.f427g = (K0) c0127p2.l(AbstractC0871f0.f11915o);
                x3.f428h = (p038k0.a) c0127p2.l(AbstractC0871f0.f11910j);
                x3.f429i = pVar;
                boolean z216 = !z6;
                x3.f430j.setValue(Boolean.valueOf(z216));
                x3.f431k.setValue(Boolean.valueOf(z5));
                objL3 = c0127p.L();
                if (objL3 == w5) {
                    C0144y c0144y5 = new C0144y(C0103d.B(c0127p));
                    c0127p2.f0(c0144y5);
                    objL3 = c0144y5;
                }
                cVar3 = ((C0144y) objL3).f2163d;
                objL4 = c0127p.L();
                if (objL4 == w5) {
                    objL4 = new p084w.c();
                    c0127p2.f0(objL4);
                }
                cVar4 = (p084w.c) objL4;
                nVar = V.n.f3688a;
                boolean zI23 = c0127p2.i(c0914b1);
                i10 = i18 & 7168;
                if (i10 == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z217 = zI23 | z9;
                i11 = i18 & 57344;
                if (i11 == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean zI123 = z217 | z10 | c0127p2.i(xVar);
                if (i20 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z3114 = zI123 | z11;
                i12 = (i18 & 112) ^ 48;
                if (i12 > 32) {
                }
                nVar2 = nVar;
                if ((i18 & 48) != 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zI = z12 | z3114 | c0127p2.i(j7) | c0127p2.i(cVar3) | c0127p2.i(cVar4) | c0127p2.i(x3);
                objL5 = c0127p.L();
                if (zI) {
                    cVar5 = cVar4;
                    j8 = j7;
                    x4 = x3;
                    C c14 = new C(c0914b1, z5, z6, xVar, wVar, mVar, j8, x4, cVar3, cVar5);
                    c0127p2.f0(c14);
                    objL5 = c14;
                } else {
                    cVar5 = cVar4;
                    j8 = j7;
                    x4 = x3;
                    C c15 = new C(c0914b1, z5, z6, xVar, wVar, mVar, j8, x4, cVar3, cVar5);
                    c0127p2.f0(c15);
                    objL5 = c15;
                }
                q qVarA17 = androidx.compose.foundation.c.a(androidx.compose.ui.focus.a.b(androidx.compose.ui.focus.a.a(nVar2, r3), (c) objL5), z5, iVar);
                if (z5) {
                    z13 = false;
                } else {
                    z13 = false;
                }
                InterfaceC0102c0 interfaceC0102c0R6 = C0103d.R(Boolean.valueOf(z13), c0127p2);
                p064q2.y yVar6 = p064q2.y.f10150a;
                x5 = x4;
                zG = c0127p2.g(interfaceC0102c0R6) | c0127p2.i(c0914b1) | c0127p2.i(xVar) | c0127p2.i(x5) | ((i12 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                objL6 = c0127p.L();
                if (zG) {
                    w3 = w5;
                    if (objL6 != w3) {
                        i13 = i12;
                        w4 = w3;
                    }
                    C0103d.g((e) objL6, c0127p2, yVar6);
                    zI2 = c0127p2.i(c0914b1);
                    objL7 = c0127p.L();
                    if (zI2) {
                        objL7 = new A(c0914b1, 1);
                        c0127p2.f0(objL7);
                    } else {
                        objL7 = new A(c0914b1, 1);
                        c0127p2.f0(objL7);
                    }
                    qVarA = p054o0.w.a(nVar2, 8675309, new C.C((c) objL7, null));
                    boolean zI1111111 = c0127p2.i(c0914b1);
                    if (i11 == 16384) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    boolean z3115 = zI1111111 | z14;
                    if (i10 == 2048) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    j9 = j8;
                    zI3 = z3115 | z15 | c0127p2.i(j9) | c0127p2.i(x5);
                    objL8 = c0127p.L();
                    if (zI3) {
                        j10 = j9;
                        E e114 = new E(c0914b1, r3, z6, z5, x5, j10);
                        c0127p2.f0(e114);
                        objL8 = e114;
                    } else {
                        j10 = j9;
                        E e115 = new E(c0914b1, r3, z6, z5, x5, j10);
                        c0127p2.f0(e115);
                        objL8 = e115;
                    }
                    cVar6 = (c) objL8;
                    if (z5) {
                        qVarA = V.a.b(qVarA, new H(cVar6, iVar));
                    }
                    G g1113 = x5.f441u;
                    U u14 = x5.f440t;
                    q qVarH11 = p054o0.q.h(qVarA.c(new SuspendPointerInputElement(g1113, u14, new C0040y(g1113, u14, null), 4)), f12369b);
                    boolean zI1111112 = c0127p2.i(c0914b1);
                    if (i20 == 4) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    j11 = j10;
                    zI4 = zI1111112 | z16 | c0127p2.i(j11);
                    objL9 = c0127p.L();
                    if (zI4) {
                        wVar3 = wVar;
                        objL9 = new S.h(c0914b1, wVar3, j11, 11);
                        c0127p2.f0(objL9);
                    } else {
                        wVar3 = wVar;
                        objL9 = new S.h(c0914b1, wVar3, j11, 11);
                        c0127p2.f0(objL9);
                    }
                    q qVarA18 = androidx.compose.ui.draw.a.a(nVar2, (c) objL9);
                    boolean zI1111113 = c0127p2.i(c0914b1);
                    if (r5 == 2048) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    boolean zG14 = zI1111113 | z17 | c0127p2.g(t4) | c0127p2.i(x5);
                    if (i20 == 4) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zI5 = zG14 | z18 | c0127p2.i(j11);
                    objL10 = c0127p.L();
                    if (zI5) {
                        j12 = j11;
                        D d114 = new D(c0914b1, z5, t4, x5, wVar, j12);
                        c0127p2.f0(d114);
                        objL10 = d114;
                    } else {
                        j12 = j11;
                        D d115 = new D(c0914b1, z5, t4, x5, wVar, j12);
                        c0127p2.f0(d115);
                        objL10 = d115;
                    }
                    q qVarB1113 = androidx.compose.ui.layout.a.b(nVar2, (c) objL10);
                    boolean zI1111114 = c0127p2.i(d4);
                    if (r6 == 4) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    boolean z3116 = zI1111114 | z19;
                    if (i10 == 2048) {
                        z20 = true;
                    } else {
                        z20 = false;
                    }
                    boolean zH11 = z3116 | z20 | c0127p2.h(false);
                    if (i11 == 16384) {
                        z21 = true;
                    } else {
                        z21 = false;
                    }
                    j13 = j12;
                    i14 = i13;
                    zI6 = zH11 | z21 | c0127p2.i(c0914b1) | c0127p2.i(j13) | c0127p2.i(x5) | ((i14 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                    objL11 = c0127p.L();
                    if (zI6) {
                        i15 = i14;
                        G g1114 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                        c0127p2.f0(g1114);
                        objL11 = g1114;
                    } else {
                        i15 = i14;
                        G g1115 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                        c0127p2.f0(g1115);
                        objL11 = g1115;
                    }
                    AtomicInteger atomicInteger11 = B0.j.f287a;
                    AppendedSemanticsElement appendedSemanticsElement11 = new AppendedSemanticsElement((c) objL11, true);
                    if (!z5) {
                        z22 = false;
                    } else {
                        z22 = false;
                    }
                    float f14 = p0.f12567a;
                    if (z22) {
                        qVarB = V.a.b(nVar2, new o0(abstractC0514p, r8, wVar, j13));
                    } else {
                        qVarB = nVar2;
                    }
                    zI7 = c0127p2.i(x5);
                    objL12 = c0127p.L();
                    W w16 = w4;
                    if (zI7) {
                        objL12 = new C0940t(x5, 0);
                        c0127p2.f0(objL12);
                    } else {
                        objL12 = new C0940t(x5, 0);
                        c0127p2.f0(objL12);
                    }
                    C0103d.c(x5, (c) objL12, c0127p2);
                    boolean zI1111115 = c0127p2.i(r8) | c0127p2.i(xVar);
                    if (i20 == 4) {
                        z23 = true;
                    } else {
                        z23 = false;
                    }
                    int i215 = i15;
                    z24 = zI1111115 | z23 | ((i215 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                    objL13 = c0127p.L();
                    if (z24) {
                        C0640a c0640a110 = new C0640a(r8, xVar, wVar, mVar, 4);
                        c0127p2.f0(c0640a110);
                        objL13 = c0640a110;
                    } else {
                        C0640a c0640a111 = new C0640a(r8, xVar, wVar, mVar, 4);
                        c0127p2.f0(c0640a111);
                        objL13 = c0640a111;
                    }
                    C0103d.c(mVar, (c) objL13, c0127p2);
                    if (i4 == 1) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    z26 = true;
                    q qVarB1114 = V.a.b(nVar2, new s0(r8, x5, wVar, z216, z25, j13, i1, r8.f12413t, mVar.f2251e));
                    boolean zBooleanValue11 = ((Boolean) interfaceC0102c0R6.getValue()).booleanValue();
                    zI8 = c0127p2.i(r8) | ((i215 <= 32 && c0127p2.g(mVar)) || (i18 & 48) == 32) | c0127p2.i(c0011h);
                    objL14 = c0127p.L();
                    if (zI8) {
                        objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                        c0127p2.f0(objL14);
                    } else {
                        objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                        c0127p2.f0(objL14);
                    }
                    q qVarB1115 = androidx.compose.ui.layout.a.b(V.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.foundation.text.input.internal.a.a(qVar, c0011h, r8, x5).c(androidx.compose.foundation.text.handwriting.a.a((D2.a) objL14, zBooleanValue11)).c(qVarA17), new M(hVar, r8, 10)), new M(r8, x5, 8)).c(qVarB1114), new z0(b4, z5, iVar)).c(qVarH11).c(appendedSemanticsElement11), new A((C0914b0) r8, 0));
                    if (z5) {
                        z26 = false;
                    } else {
                        z26 = false;
                    }
                    if (z26) {
                        if (p057p.i0.a()) {
                            qVarB2 = nVar2;
                        } else {
                            qVarB2 = V.a.b(nVar2, new f0(0, x5));
                        }
                        nVar2 = qVarB2;
                    }
                    e(qVarB1115, x5, R.f.b(-374338080, new C0945y(fVar, r8, j4, i5, i4, b4, wVar, rVar, qVarB, qVarA18, qVarB1113, nVar2, cVar5, x5, z26, z6, cVar2, j13, bVar), c0127p), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                } else {
                    w3 = r5;
                }
                w4 = w3;
                i13 = i12;
                C0939s c0939s6 = new C0939s(c0914b1, interfaceC0102c0R6, xVar, x5, mVar, null);
                c0127p2.f0(c0939s6);
                objL6 = c0939s6;
                C0103d.g((e) objL6, c0127p2, yVar6);
                zI2 = c0127p2.i(c0914b1);
                objL7 = c0127p.L();
                if (zI2) {
                    objL7 = new A(c0914b1, 1);
                    c0127p2.f0(objL7);
                } else {
                    objL7 = new A(c0914b1, 1);
                    c0127p2.f0(objL7);
                }
                qVarA = p054o0.w.a(nVar2, 8675309, new C.C((c) objL7, null));
                boolean zI1111116 = c0127p2.i(c0914b1);
                if (i11 == 16384) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                boolean z3117 = zI1111116 | z14;
                if (i10 == 2048) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                j9 = j8;
                zI3 = z3117 | z15 | c0127p2.i(j9) | c0127p2.i(x5);
                objL8 = c0127p.L();
                if (zI3) {
                    j10 = j9;
                    E e116 = new E(c0914b1, r3, z6, z5, x5, j10);
                    c0127p2.f0(e116);
                    objL8 = e116;
                } else {
                    j10 = j9;
                    E e117 = new E(c0914b1, r3, z6, z5, x5, j10);
                    c0127p2.f0(e117);
                    objL8 = e117;
                }
                cVar6 = (c) objL8;
                if (z5) {
                    qVarA = V.a.b(qVarA, new H(cVar6, iVar));
                }
                G g1116 = x5.f441u;
                U u15 = x5.f440t;
                q qVarH12 = p054o0.q.h(qVarA.c(new SuspendPointerInputElement(g1116, u15, new C0040y(g1116, u15, null), 4)), f12369b);
                boolean zI1111117 = c0127p2.i(c0914b1);
                if (i20 == 4) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                j11 = j10;
                zI4 = zI1111117 | z16 | c0127p2.i(j11);
                objL9 = c0127p.L();
                if (zI4) {
                    wVar3 = wVar;
                    objL9 = new S.h(c0914b1, wVar3, j11, 11);
                    c0127p2.f0(objL9);
                } else {
                    wVar3 = wVar;
                    objL9 = new S.h(c0914b1, wVar3, j11, 11);
                    c0127p2.f0(objL9);
                }
                q qVarA19 = androidx.compose.ui.draw.a.a(nVar2, (c) objL9);
                boolean zI1111118 = c0127p2.i(c0914b1);
                if (r5 == 2048) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                boolean zG15 = zI1111118 | z17 | c0127p2.g(t4) | c0127p2.i(x5);
                if (i20 == 4) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                zI5 = zG15 | z18 | c0127p2.i(j11);
                objL10 = c0127p.L();
                if (zI5) {
                    j12 = j11;
                    D d116 = new D(c0914b1, z5, t4, x5, wVar, j12);
                    c0127p2.f0(d116);
                    objL10 = d116;
                } else {
                    j12 = j11;
                    D d117 = new D(c0914b1, z5, t4, x5, wVar, j12);
                    c0127p2.f0(d117);
                    objL10 = d117;
                }
                q qVarB1116 = androidx.compose.ui.layout.a.b(nVar2, (c) objL10);
                boolean zI1111119 = c0127p2.i(d4);
                if (r6 == 4) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                boolean z3118 = zI1111119 | z19;
                if (i10 == 2048) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                boolean zH12 = z3118 | z20 | c0127p2.h(false);
                if (i11 == 16384) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                j13 = j12;
                i14 = i13;
                zI6 = zH12 | z21 | c0127p2.i(c0914b1) | c0127p2.i(j13) | c0127p2.i(x5) | ((i14 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                objL11 = c0127p.L();
                if (zI6) {
                    i15 = i14;
                    G g1117 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                    c0127p2.f0(g1117);
                    objL11 = g1117;
                } else {
                    i15 = i14;
                    G g1118 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                    c0127p2.f0(g1118);
                    objL11 = g1118;
                }
                AtomicInteger atomicInteger12 = B0.j.f287a;
                AppendedSemanticsElement appendedSemanticsElement12 = new AppendedSemanticsElement((c) objL11, true);
                if (!z5) {
                    z22 = false;
                } else {
                    z22 = false;
                }
                float f15 = p0.f12567a;
                if (z22) {
                    qVarB = V.a.b(nVar2, new o0(abstractC0514p, r8, wVar, j13));
                } else {
                    qVarB = nVar2;
                }
                zI7 = c0127p2.i(x5);
                objL12 = c0127p.L();
                W w17 = w4;
                if (zI7) {
                    objL12 = new C0940t(x5, 0);
                    c0127p2.f0(objL12);
                } else {
                    objL12 = new C0940t(x5, 0);
                    c0127p2.f0(objL12);
                }
                C0103d.c(x5, (c) objL12, c0127p2);
                boolean zI11111110 = c0127p2.i(r8) | c0127p2.i(xVar);
                if (i20 == 4) {
                    z23 = true;
                } else {
                    z23 = false;
                }
                int i216 = i15;
                z24 = zI11111110 | z23 | ((i216 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                objL13 = c0127p.L();
                if (z24) {
                    C0640a c0640a112 = new C0640a(r8, xVar, wVar, mVar, 4);
                    c0127p2.f0(c0640a112);
                    objL13 = c0640a112;
                } else {
                    C0640a c0640a113 = new C0640a(r8, xVar, wVar, mVar, 4);
                    c0127p2.f0(c0640a113);
                    objL13 = c0640a113;
                }
                C0103d.c(mVar, (c) objL13, c0127p2);
                if (i4 == 1) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                z26 = true;
                q qVarB1117 = V.a.b(nVar2, new s0(r8, x5, wVar, z216, z25, j13, i1, r8.f12413t, mVar.f2251e));
                boolean zBooleanValue12 = ((Boolean) interfaceC0102c0R6.getValue()).booleanValue();
                zI8 = c0127p2.i(r8) | ((i216 <= 32 && c0127p2.g(mVar)) || (i18 & 48) == 32) | c0127p2.i(c0011h);
                objL14 = c0127p.L();
                if (zI8) {
                    objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                    c0127p2.f0(objL14);
                } else {
                    objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                    c0127p2.f0(objL14);
                }
                q qVarB1118 = androidx.compose.ui.layout.a.b(V.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.foundation.text.input.internal.a.a(qVar, c0011h, r8, x5).c(androidx.compose.foundation.text.handwriting.a.a((D2.a) objL14, zBooleanValue12)).c(qVarA17), new M(hVar, r8, 10)), new M(r8, x5, 8)).c(qVarB1117), new z0(b4, z5, iVar)).c(qVarH12).c(appendedSemanticsElement12), new A((C0914b0) r8, 0));
                if (z5) {
                    z26 = false;
                } else {
                    z26 = false;
                }
                if (z26) {
                    if (p057p.i0.a()) {
                        qVarB2 = nVar2;
                    } else {
                        qVarB2 = V.a.b(nVar2, new f0(0, x5));
                    }
                    nVar2 = qVarB2;
                }
                e(qVarB1118, x5, R.f.b(-374338080, new C0945y(fVar, r8, j4, i5, i4, b4, wVar, rVar, qVarB, qVarA19, qVarB1116, nVar2, cVar5, x5, z26, z6, cVar2, j13, bVar), c0127p), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
            }
            z8 = false;
            if (i21 == null) {
                j jVar15 = (j) a3.f2f;
                jVar15.f2243d = -1;
                jVar15.f2244e = -1;
            } else {
                j6 = i21.f627a;
                if (!I.b(j6)) {
                    ((j) a3.f2f).e(I.e(j6), I.d(j6));
                }
            }
            if (z7) {
                j jVar16 = (j) a3.f2f;
                jVar16.f2243d = -1;
                jVar16.f2244e = -1;
                wVarA = J0.w.a(wVar, null, 0L, 3);
            } else {
                j jVar17 = (j) a3.f2f;
                jVar17.f2243d = -1;
                jVar17.f2244e = -1;
                wVarA = J0.w.a(wVar, null, 0L, 3);
            }
            wVar2 = (J0.w) a3.f1e;
            a3.f1e = wVarA;
            if (c4 != null) {
                c4.a(wVar2, wVarA);
            }
            objL = c0127p.L();
            if (objL == w5) {
                objL = new I0();
                c0127p2.f0(objL);
            }
            i1 = (I0) objL;
            jCurrentTimeMillis = System.currentTimeMillis();
            if (i1.f12328f) {
                i1.f12327e = Long.valueOf(jCurrentTimeMillis);
                i1.a(wVar);
            } else {
                l4 = i1.f12327e;
                if (jCurrentTimeMillis > (l4 != null ? l4.longValue() : 0L) + ((long) DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS)) {
                    i1.f12327e = Long.valueOf(jCurrentTimeMillis);
                    i1.a(wVar);
                }
            }
            objL2 = c0127p.L();
            if (objL2 == w5) {
                objL2 = new C.X(i1);
                c0127p2.f0(objL2);
            }
            x3 = (C.X) objL2;
            j7 = d4.f2207b;
            x3.f422b = j7;
            x3.f423c = c0914b1.f12413t;
            x3.f424d = c0914b1;
            x3.f425e.setValue(wVar);
            x3.f426f = (InterfaceC0865c0) c0127p2.l(AbstractC0871f0.f11904d);
            x3.f427g = (K0) c0127p2.l(AbstractC0871f0.f11915o);
            x3.f428h = (p038k0.a) c0127p2.l(AbstractC0871f0.f11910j);
            x3.f429i = pVar;
            boolean z218 = !z6;
            x3.f430j.setValue(Boolean.valueOf(z218));
            x3.f431k.setValue(Boolean.valueOf(z5));
            objL3 = c0127p.L();
            if (objL3 == w5) {
                C0144y c0144y6 = new C0144y(C0103d.B(c0127p));
                c0127p2.f0(c0144y6);
                objL3 = c0144y6;
            }
            cVar3 = ((C0144y) objL3).f2163d;
            objL4 = c0127p.L();
            if (objL4 == w5) {
                objL4 = new p084w.c();
                c0127p2.f0(objL4);
            }
            cVar4 = (p084w.c) objL4;
            nVar = V.n.f3688a;
            boolean zI24 = c0127p2.i(c0914b1);
            i10 = i18 & 7168;
            if (i10 == 2048) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z219 = zI24 | z9;
            i11 = i18 & 57344;
            if (i11 == 16384) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean zI124 = z219 | z10 | c0127p2.i(xVar);
            if (i20 == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z3119 = zI124 | z11;
            i12 = (i18 & 112) ^ 48;
            if (i12 > 32) {
            }
            nVar2 = nVar;
            if ((i18 & 48) != 32) {
                z12 = true;
            } else {
                z12 = false;
            }
            zI = z12 | z3119 | c0127p2.i(j7) | c0127p2.i(cVar3) | c0127p2.i(cVar4) | c0127p2.i(x3);
            objL5 = c0127p.L();
            if (zI) {
                cVar5 = cVar4;
                j8 = j7;
                x4 = x3;
                C c16 = new C(c0914b1, z5, z6, xVar, wVar, mVar, j8, x4, cVar3, cVar5);
                c0127p2.f0(c16);
                objL5 = c16;
            } else {
                cVar5 = cVar4;
                j8 = j7;
                x4 = x3;
                C c17 = new C(c0914b1, z5, z6, xVar, wVar, mVar, j8, x4, cVar3, cVar5);
                c0127p2.f0(c17);
                objL5 = c17;
            }
            q qVarA110 = androidx.compose.foundation.c.a(androidx.compose.ui.focus.a.b(androidx.compose.ui.focus.a.a(nVar2, r3), (c) objL5), z5, iVar);
            if (z5) {
                z13 = false;
            } else {
                z13 = false;
            }
            InterfaceC0102c0 interfaceC0102c0R7 = C0103d.R(Boolean.valueOf(z13), c0127p2);
            p064q2.y yVar7 = p064q2.y.f10150a;
            x5 = x4;
            zG = c0127p2.g(interfaceC0102c0R7) | c0127p2.i(c0914b1) | c0127p2.i(xVar) | c0127p2.i(x5) | ((i12 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
            objL6 = c0127p.L();
            if (zG) {
                w3 = w5;
                if (objL6 != w3) {
                    i13 = i12;
                    w4 = w3;
                }
                C0103d.g((e) objL6, c0127p2, yVar7);
                zI2 = c0127p2.i(c0914b1);
                objL7 = c0127p.L();
                if (zI2) {
                    objL7 = new A(c0914b1, 1);
                    c0127p2.f0(objL7);
                } else {
                    objL7 = new A(c0914b1, 1);
                    c0127p2.f0(objL7);
                }
                qVarA = p054o0.w.a(nVar2, 8675309, new C.C((c) objL7, null));
                boolean zI11111111 = c0127p2.i(c0914b1);
                if (i11 == 16384) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                boolean z31110 = zI11111111 | z14;
                if (i10 == 2048) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                j9 = j8;
                zI3 = z31110 | z15 | c0127p2.i(j9) | c0127p2.i(x5);
                objL8 = c0127p.L();
                if (zI3) {
                    j10 = j9;
                    E e118 = new E(c0914b1, r3, z6, z5, x5, j10);
                    c0127p2.f0(e118);
                    objL8 = e118;
                } else {
                    j10 = j9;
                    E e119 = new E(c0914b1, r3, z6, z5, x5, j10);
                    c0127p2.f0(e119);
                    objL8 = e119;
                }
                cVar6 = (c) objL8;
                if (z5) {
                    qVarA = V.a.b(qVarA, new H(cVar6, iVar));
                }
                G g1119 = x5.f441u;
                U u16 = x5.f440t;
                q qVarH13 = p054o0.q.h(qVarA.c(new SuspendPointerInputElement(g1119, u16, new C0040y(g1119, u16, null), 4)), f12369b);
                boolean zI11111112 = c0127p2.i(c0914b1);
                if (i20 == 4) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                j11 = j10;
                zI4 = zI11111112 | z16 | c0127p2.i(j11);
                objL9 = c0127p.L();
                if (zI4) {
                    wVar3 = wVar;
                    objL9 = new S.h(c0914b1, wVar3, j11, 11);
                    c0127p2.f0(objL9);
                } else {
                    wVar3 = wVar;
                    objL9 = new S.h(c0914b1, wVar3, j11, 11);
                    c0127p2.f0(objL9);
                }
                q qVarA111 = androidx.compose.ui.draw.a.a(nVar2, (c) objL9);
                boolean zI11111113 = c0127p2.i(c0914b1);
                if (r5 == 2048) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                boolean zG16 = zI11111113 | z17 | c0127p2.g(t4) | c0127p2.i(x5);
                if (i20 == 4) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                zI5 = zG16 | z18 | c0127p2.i(j11);
                objL10 = c0127p.L();
                if (zI5) {
                    j12 = j11;
                    D d118 = new D(c0914b1, z5, t4, x5, wVar, j12);
                    c0127p2.f0(d118);
                    objL10 = d118;
                } else {
                    j12 = j11;
                    D d119 = new D(c0914b1, z5, t4, x5, wVar, j12);
                    c0127p2.f0(d119);
                    objL10 = d119;
                }
                q qVarB1119 = androidx.compose.ui.layout.a.b(nVar2, (c) objL10);
                boolean zI11111114 = c0127p2.i(d4);
                if (r6 == 4) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                boolean z31111 = zI11111114 | z19;
                if (i10 == 2048) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                boolean zH13 = z31111 | z20 | c0127p2.h(false);
                if (i11 == 16384) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                j13 = j12;
                i14 = i13;
                zI6 = zH13 | z21 | c0127p2.i(c0914b1) | c0127p2.i(j13) | c0127p2.i(x5) | ((i14 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                objL11 = c0127p.L();
                if (zI6) {
                    i15 = i14;
                    G g11110 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                    c0127p2.f0(g11110);
                    objL11 = g11110;
                } else {
                    i15 = i14;
                    G g11111 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                    c0127p2.f0(g11111);
                    objL11 = g11111;
                }
                AtomicInteger atomicInteger13 = B0.j.f287a;
                AppendedSemanticsElement appendedSemanticsElement13 = new AppendedSemanticsElement((c) objL11, true);
                if (!z5) {
                    z22 = false;
                } else {
                    z22 = false;
                }
                float f16 = p0.f12567a;
                if (z22) {
                    qVarB = V.a.b(nVar2, new o0(abstractC0514p, r8, wVar, j13));
                } else {
                    qVarB = nVar2;
                }
                zI7 = c0127p2.i(x5);
                objL12 = c0127p.L();
                W w18 = w4;
                if (zI7) {
                    objL12 = new C0940t(x5, 0);
                    c0127p2.f0(objL12);
                } else {
                    objL12 = new C0940t(x5, 0);
                    c0127p2.f0(objL12);
                }
                C0103d.c(x5, (c) objL12, c0127p2);
                boolean zI11111115 = c0127p2.i(r8) | c0127p2.i(xVar);
                if (i20 == 4) {
                    z23 = true;
                } else {
                    z23 = false;
                }
                int i217 = i15;
                z24 = zI11111115 | z23 | ((i217 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
                objL13 = c0127p.L();
                if (z24) {
                    C0640a c0640a114 = new C0640a(r8, xVar, wVar, mVar, 4);
                    c0127p2.f0(c0640a114);
                    objL13 = c0640a114;
                } else {
                    C0640a c0640a115 = new C0640a(r8, xVar, wVar, mVar, 4);
                    c0127p2.f0(c0640a115);
                    objL13 = c0640a115;
                }
                C0103d.c(mVar, (c) objL13, c0127p2);
                if (i4 == 1) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                z26 = true;
                q qVarB11110 = V.a.b(nVar2, new s0(r8, x5, wVar, z218, z25, j13, i1, r8.f12413t, mVar.f2251e));
                boolean zBooleanValue13 = ((Boolean) interfaceC0102c0R7.getValue()).booleanValue();
                zI8 = c0127p2.i(r8) | ((i217 <= 32 && c0127p2.g(mVar)) || (i18 & 48) == 32) | c0127p2.i(c0011h);
                objL14 = c0127p.L();
                if (zI8) {
                    objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                    c0127p2.f0(objL14);
                } else {
                    objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                    c0127p2.f0(objL14);
                }
                q qVarB11111 = androidx.compose.ui.layout.a.b(V.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.foundation.text.input.internal.a.a(qVar, c0011h, r8, x5).c(androidx.compose.foundation.text.handwriting.a.a((D2.a) objL14, zBooleanValue13)).c(qVarA110), new M(hVar, r8, 10)), new M(r8, x5, 8)).c(qVarB11110), new z0(b4, z5, iVar)).c(qVarH13).c(appendedSemanticsElement13), new A((C0914b0) r8, 0));
                if (z5) {
                    z26 = false;
                } else {
                    z26 = false;
                }
                if (z26) {
                    if (p057p.i0.a()) {
                        qVarB2 = nVar2;
                    } else {
                        qVarB2 = V.a.b(nVar2, new f0(0, x5));
                    }
                    nVar2 = qVarB2;
                }
                e(qVarB11111, x5, R.f.b(-374338080, new C0945y(fVar, r8, j4, i5, i4, b4, wVar, rVar, qVarB, qVarA111, qVarB1119, nVar2, cVar5, x5, z26, z6, cVar2, j13, bVar), c0127p), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
            } else {
                w3 = r5;
            }
            w4 = w3;
            i13 = i12;
            C0939s c0939s7 = new C0939s(c0914b1, interfaceC0102c0R7, xVar, x5, mVar, null);
            c0127p2.f0(c0939s7);
            objL6 = c0939s7;
            C0103d.g((e) objL6, c0127p2, yVar7);
            zI2 = c0127p2.i(c0914b1);
            objL7 = c0127p.L();
            if (zI2) {
                objL7 = new A(c0914b1, 1);
                c0127p2.f0(objL7);
            } else {
                objL7 = new A(c0914b1, 1);
                c0127p2.f0(objL7);
            }
            qVarA = p054o0.w.a(nVar2, 8675309, new C.C((c) objL7, null));
            boolean zI11111116 = c0127p2.i(c0914b1);
            if (i11 == 16384) {
                z14 = true;
            } else {
                z14 = false;
            }
            boolean z31112 = zI11111116 | z14;
            if (i10 == 2048) {
                z15 = true;
            } else {
                z15 = false;
            }
            j9 = j8;
            zI3 = z31112 | z15 | c0127p2.i(j9) | c0127p2.i(x5);
            objL8 = c0127p.L();
            if (zI3) {
                j10 = j9;
                E e1110 = new E(c0914b1, r3, z6, z5, x5, j10);
                c0127p2.f0(e1110);
                objL8 = e1110;
            } else {
                j10 = j9;
                E e1111 = new E(c0914b1, r3, z6, z5, x5, j10);
                c0127p2.f0(e1111);
                objL8 = e1111;
            }
            cVar6 = (c) objL8;
            if (z5) {
                qVarA = V.a.b(qVarA, new H(cVar6, iVar));
            }
            G g11112 = x5.f441u;
            U u17 = x5.f440t;
            q qVarH14 = p054o0.q.h(qVarA.c(new SuspendPointerInputElement(g11112, u17, new C0040y(g11112, u17, null), 4)), f12369b);
            boolean zI11111117 = c0127p2.i(c0914b1);
            if (i20 == 4) {
                z16 = true;
            } else {
                z16 = false;
            }
            j11 = j10;
            zI4 = zI11111117 | z16 | c0127p2.i(j11);
            objL9 = c0127p.L();
            if (zI4) {
                wVar3 = wVar;
                objL9 = new S.h(c0914b1, wVar3, j11, 11);
                c0127p2.f0(objL9);
            } else {
                wVar3 = wVar;
                objL9 = new S.h(c0914b1, wVar3, j11, 11);
                c0127p2.f0(objL9);
            }
            q qVarA112 = androidx.compose.ui.draw.a.a(nVar2, (c) objL9);
            boolean zI11111118 = c0127p2.i(c0914b1);
            if (r5 == 2048) {
                z17 = true;
            } else {
                z17 = false;
            }
            boolean zG17 = zI11111118 | z17 | c0127p2.g(t4) | c0127p2.i(x5);
            if (i20 == 4) {
                z18 = true;
            } else {
                z18 = false;
            }
            zI5 = zG17 | z18 | c0127p2.i(j11);
            objL10 = c0127p.L();
            if (zI5) {
                j12 = j11;
                D d1110 = new D(c0914b1, z5, t4, x5, wVar, j12);
                c0127p2.f0(d1110);
                objL10 = d1110;
            } else {
                j12 = j11;
                D d1111 = new D(c0914b1, z5, t4, x5, wVar, j12);
                c0127p2.f0(d1111);
                objL10 = d1111;
            }
            q qVarB11112 = androidx.compose.ui.layout.a.b(nVar2, (c) objL10);
            boolean zI11111119 = c0127p2.i(d4);
            if (r6 == 4) {
                z19 = true;
            } else {
                z19 = false;
            }
            boolean z31113 = zI11111119 | z19;
            if (i10 == 2048) {
                z20 = true;
            } else {
                z20 = false;
            }
            boolean zH14 = z31113 | z20 | c0127p2.h(false);
            if (i11 == 16384) {
                z21 = true;
            } else {
                z21 = false;
            }
            j13 = j12;
            i14 = i13;
            zI6 = zH14 | z21 | c0127p2.i(c0914b1) | c0127p2.i(j13) | c0127p2.i(x5) | ((i14 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
            objL11 = c0127p.L();
            if (zI6) {
                i15 = i14;
                G g11113 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                c0127p2.f0(g11113);
                objL11 = g11113;
            } else {
                i15 = i14;
                G g11114 = new G(d4, wVar, z5, z6, mVar, c0914b1, j13, x5, r3);
                c0127p2.f0(g11114);
                objL11 = g11114;
            }
            AtomicInteger atomicInteger14 = B0.j.f287a;
            AppendedSemanticsElement appendedSemanticsElement14 = new AppendedSemanticsElement((c) objL11, true);
            if (!z5) {
                z22 = false;
            } else {
                z22 = false;
            }
            float f17 = p0.f12567a;
            if (z22) {
                qVarB = V.a.b(nVar2, new o0(abstractC0514p, r8, wVar, j13));
            } else {
                qVarB = nVar2;
            }
            zI7 = c0127p2.i(x5);
            objL12 = c0127p.L();
            W w19 = w4;
            if (zI7) {
                objL12 = new C0940t(x5, 0);
                c0127p2.f0(objL12);
            } else {
                objL12 = new C0940t(x5, 0);
                c0127p2.f0(objL12);
            }
            C0103d.c(x5, (c) objL12, c0127p2);
            boolean zI111111110 = c0127p2.i(r8) | c0127p2.i(xVar);
            if (i20 == 4) {
                z23 = true;
            } else {
                z23 = false;
            }
            int i218 = i15;
            z24 = zI111111110 | z23 | ((i218 <= 32 && c0127p2.g(mVar)) || (r12 & 48) == 32);
            objL13 = c0127p.L();
            if (z24) {
                C0640a c0640a116 = new C0640a(r8, xVar, wVar, mVar, 4);
                c0127p2.f0(c0640a116);
                objL13 = c0640a116;
            } else {
                C0640a c0640a117 = new C0640a(r8, xVar, wVar, mVar, 4);
                c0127p2.f0(c0640a117);
                objL13 = c0640a117;
            }
            C0103d.c(mVar, (c) objL13, c0127p2);
            if (i4 == 1) {
                z25 = true;
            } else {
                z25 = false;
            }
            z26 = true;
            q qVarB11113 = V.a.b(nVar2, new s0(r8, x5, wVar, z218, z25, j13, i1, r8.f12413t, mVar.f2251e));
            boolean zBooleanValue14 = ((Boolean) interfaceC0102c0R7.getValue()).booleanValue();
            zI8 = c0127p2.i(r8) | ((i218 <= 32 && c0127p2.g(mVar)) || (i18 & 48) == 32) | c0127p2.i(c0011h);
            objL14 = c0127p.L();
            if (zI8) {
                objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                c0127p2.f0(objL14);
            } else {
                objL14 = new p053o.I((C0914b0) r8, pVar, mVar, c0011h);
                c0127p2.f0(objL14);
            }
            q qVarB11114 = androidx.compose.ui.layout.a.b(V.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.foundation.text.input.internal.a.a(qVar, c0011h, r8, x5).c(androidx.compose.foundation.text.handwriting.a.a((D2.a) objL14, zBooleanValue14)).c(qVarA110), new M(hVar, r8, 10)), new M(r8, x5, 8)).c(qVarB11113), new z0(b4, z5, iVar)).c(qVarH14).c(appendedSemanticsElement14), new A((C0914b0) r8, 0));
            if (z5) {
                z26 = false;
            } else {
                z26 = false;
            }
            if (z26) {
                if (p057p.i0.a()) {
                    qVarB2 = nVar2;
                } else {
                    qVarB2 = V.a.b(nVar2, new f0(0, x5));
                }
                nVar2 = qVarB2;
            }
            e(qVarB11114, x5, R.f.b(-374338080, new C0945y(fVar, r8, j4, i5, i4, b4, wVar, rVar, qVarB, qVarA112, qVarB11112, nVar2, cVar5, x5, z26, z6, cVar2, j13, bVar), c0127p), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0946z(wVar, cVar, qVar, j4, rVar, cVar2, iVar, abstractC0514p, z3, i4, i5, mVar, z4, z5, z6, fVar, i6, i7);
        }
    }

    public static final void e(q qVar, C.X x3, R.a aVar, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-20551815);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(qVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(x3) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.i(aVar) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            p069s0.H hE = AbstractC0790n.e(V.b.f3661d, true);
            int i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVar);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, hE);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i6))) {
                p046m0.a.h(i6, c0127p, i6, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            c(x3, aVar, c0127p, (i5 >> 3) & 126);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0017a(qVar, x3, aVar, i4, 7);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:235:0x0237 */
    /* JADX WARN: Code duplicated, block: B:169:0x0265  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v27, types: [r2.t] */
    /* JADX WARN: Type inference failed for: r10v28, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v30, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r50v0, types: [J.p] */
    public static final void f(q qVar, C0048g c0048g, c cVar, boolean z3, Map map, J j4, int i4, boolean z4, int i5, int i6, InterfaceC0094k interfaceC0094k, G g4, c cVar2, C0127p c0127p, int i7, int i8) {
        G0 g5;
        D2.a aVar;
        i iVar;
        c cVar3;
        InterfaceC0102c0 interfaceC0102c0;
        c cVar4;
        Object hVar;
        boolean z5;
        boolean z6;
        Object obj;
        Object obj2;
        ?? arrayList;
        c0127p.X(645129368);
        int i9 = (i7 & 6) == 0 ? (c0127p.g(qVar) ? 4 : 2) | i7 : i7;
        if ((i7 & 48) == 0) {
            i9 |= c0127p.g(c0048g) ? 32 : 16;
        }
        if ((i7 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i9 |= c0127p.i(cVar) ? 256 : 128;
        }
        if ((i7 & 3072) == 0) {
            i9 |= c0127p.h(z3) ? 2048 : 1024;
        }
        if ((i7 & 24576) == 0) {
            i9 |= c0127p.i(map) ? 16384 : 8192;
        }
        if ((196608 & i7) == 0) {
            i9 |= c0127p.g(j4) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i7 & 1572864) == 0) {
            i9 |= c0127p.e(i4) ? ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((i7 & 12582912) == 0) {
            i9 |= c0127p.h(z4) ? 8388608 : 4194304;
        }
        if ((i7 & 100663296) == 0) {
            i9 |= c0127p.e(i5) ? C.BUFFER_FLAG_NOT_DEPENDED_ON : 33554432;
        }
        if ((i7 & 805306368) == 0) {
            i9 |= c0127p.e(i6) ? C.BUFFER_FLAG_LAST_SAMPLE : 268435456;
        }
        int i10 = (i8 & 6) == 0 ? i8 | (c0127p.i(interfaceC0094k) ? 4 : 2) : i8;
        if ((i8 & 48) == 0) {
            i10 |= c0127p.i(null) ? 32 : 16;
        }
        if ((i8 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i10 |= c0127p.i(g4) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i10 |= c0127p.i(cVar2) ? 2048 : 1024;
        }
        int i11 = i10;
        if ((i9 & 306783379) == 306783378 && (i11 & 1171) == 1170 && c0127p.C()) {
            c0127p.Q();
        } else {
            boolean zQ = l.Q(c0048g);
            W w3 = C0119l.f2024a;
            if (zQ) {
                c0127p.V(-619323167);
                boolean z7 = (i9 & 112) == 32;
                Object objL = c0127p.L();
                Object obj3 = objL;
                if (z7 || objL == w3) {
                    G0 g6 = new G0(c0048g);
                    c0127p.f0(g6);
                    obj3 = g6;
                }
                g5 = (G0) obj3;
                c0127p.q(false);
            } else {
                c0127p.V(-619265198);
                c0127p.q(false);
                g5 = null;
            }
            if (l.Q(c0048g)) {
                c0127p.V(-619074547);
                boolean zG = ((i9 & 112) == 32) | c0127p.g(g5);
                Object objL2 = c0127p.L();
                Object obj4 = objL2;
                if (zG || objL2 == w3) {
                    c0 c0Var = new c0(g5, c0048g, 14);
                    c0127p.f0(c0Var);
                    obj4 = c0Var;
                }
                aVar = (D2.a) obj4;
                c0127p.q(false);
            } else {
                c0127p.V(-618966357);
                boolean z8 = (i9 & 112) == 32;
                Object objL3 = c0127p.L();
                Object obj5 = objL3;
                if (z8 || objL3 == w3) {
                    K k4 = new K(13, c0048g);
                    c0127p.f0(k4);
                    obj5 = k4;
                }
                aVar = (D2.a) obj5;
                c0127p.q(false);
            }
            if (!z3) {
                iVar = new i(null, null);
            } else if (map != null) {
                i iVar2 = AbstractC0925h.f12443a;
                if (map.isEmpty()) {
                    iVar = AbstractC0925h.f12443a;
                } else {
                    int length = c0048g.f655a.length();
                    List list = c0048g.f658d;
                    if (list != null) {
                        arrayList = new ArrayList(list.size());
                        int size = list.size();
                        int i12 = 0;
                        while (i12 < size) {
                            int i13 = size;
                            Object obj6 = list.get(i12);
                            List list2 = list;
                            C0046e c0046e = (C0046e) obj6;
                            if ((c0046e.f651a instanceof String) && "androidx.compose.foundation.text.inlineContent".equals(c0046e.f654d) && AbstractC0049h.c(0, length, c0046e.f652b, c0046e.f653c)) {
                                arrayList.add(obj6);
                            }
                            i12++;
                            size = i13;
                            list = list2;
                        }
                    } else {
                        arrayList = t.f10570d;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    int size2 = arrayList.size();
                    for (int i14 = 0; i14 < size2; i14++) {
                        if (map.get(((C0046e) arrayList.get(i14)).f651a) != null) {
                            throw new ClassCastException();
                        }
                    }
                    iVar = new i(arrayList2, arrayList3);
                }
            } else {
                iVar = AbstractC0925h.f12443a;
            }
            List list3 = (List) iVar.f10128d;
            List list4 = (List) iVar.f10129e;
            if (z3) {
                c0127p.V(-618671702);
                Object objL4 = c0127p.L();
                if (objL4 == w3) {
                    cVar3 = null;
                    C0116j0 c0116j0N = C0103d.N(null, W.f1975i);
                    c0127p.f0(c0116j0N);
                    obj2 = c0116j0N;
                } else {
                    cVar3 = null;
                    obj2 = objL4;
                }
                interfaceC0102c0 = (InterfaceC0102c0) obj2;
                c0127p.q(false);
            } else {
                cVar3 = null;
                c0127p.V(-618591630);
                c0127p.q(false);
                interfaceC0102c0 = null;
            }
            if (z3) {
                c0127p.V(-618506565);
                boolean zG2 = c0127p.g(interfaceC0102c0);
                Object objL5 = c0127p.L();
                Object obj7 = objL5;
                if (zG2 || objL5 == w3) {
                    C0731p0 c0731p0 = new C0731p0(interfaceC0102c0, 3);
                    c0127p.f0(c0731p0);
                    obj7 = c0731p0;
                }
                c0127p.q(false);
                cVar4 = (c) obj7;
            } else {
                c0127p.V(-618442830);
                c0127p.q(false);
                cVar4 = cVar3;
            }
            q qVarB = a.b(qVar, 0.0f, 0.0f, null, false, 131071);
            C0048g c0048g2 = (C0048g) aVar.a();
            boolean zI = c0127p.i(g5) | ((i9 & 896) == 256);
            Object objL6 = c0127p.L();
            Object obj8 = objL6;
            if (zI || objL6 == w3) {
                C0935n c0935n = new C0935n(g5, cVar, 0);
                c0127p.f0(c0935n);
                obj8 = c0935n;
            }
            q qVarV = v(qVarB, c0048g2, j4, (c) obj8, i4, z4, i5, i6, interfaceC0094k, list3, cVar4, g4, cVar2);
            if (z3) {
                c0127p.V(-617202116);
                boolean zI2 = c0127p.i(g5);
                Object objL7 = c0127p.L();
                Object obj9 = objL7;
                if (zI2 || objL7 == w3) {
                    C0936o c0936o = new C0936o(g5, 1);
                    c0127p.f0(c0936o);
                    obj9 = c0936o;
                }
                D2.a aVar2 = (D2.a) obj9;
                boolean zG3 = c0127p.g(interfaceC0102c0);
                Object objL8 = c0127p.L();
                Object obj10 = objL8;
                if (zG3 || objL8 == w3) {
                    v vVar = new v(interfaceC0102c0, 3);
                    c0127p.f0(vVar);
                    obj10 = vVar;
                }
                hVar = new S0.h(aVar2, (D2.a) obj10, 1);
                c0127p.q(false);
            } else {
                c0127p.V(-617362851);
                boolean zI3 = c0127p.i(g5);
                Object objL9 = c0127p.L();
                if (zI3 || objL9 == w3) {
                    z6 = false;
                    C0936o c0936o2 = new C0936o(g5, false ? 1 : 0);
                    c0127p.f0(c0936o2);
                    obj = c0936o2;
                } else {
                    z6 = false;
                    obj = objL9;
                }
                hVar = new C0918d0((D2.a) obj);
                c0127p.q(z6);
            }
            int i15 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVarV);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, hVar);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i15))) {
                p046m0.a.h(i15, c0127p, i15, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            if (g5 == null) {
                c0127p.V(-515480539);
                z5 = false;
            } else {
                z5 = false;
                c0127p.V(537560924);
                g5.a(c0127p, 0);
            }
            c0127p.q(z5);
            if (list4 == null) {
                c0127p.V(-515428893);
            } else {
                c0127p.V(-515428892);
                AbstractC0925h.a(c0048g, list4, c0127p, (i9 >> 3) & 14);
            }
            c0127p.q(z5);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0937p(qVar, c0048g, cVar, z3, map, j4, i4, z4, i5, i6, interfaceC0094k, g4, cVar2, i7, i8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x011e  */
    public static final void g(C.X x3, C0127p c0127p, int i4) {
        int i5;
        int i6 = 1;
        int i7 = 0;
        c0127p.X(-1436003720);
        int i8 = 6;
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(x3) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i5 & 3) == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            C0914b0 c0914b0 = x3.f424d;
            if (c0914b0 == null || !((Boolean) c0914b0.f12408o.getValue()).booleanValue()) {
                c0127p.V(-284257090);
                c0127p.q(false);
            } else {
                C0914b0 c0914b1 = x3.f424d;
                C0048g c0048g = c0914b1 != null ? c0914b1.f12394a.f12519a : null;
                if (c0048g == null || c0048g.f655a.length() <= 0) {
                    c0127p.V(-284257090);
                    c0127p.q(false);
                } else {
                    c0127p.V(-285446808);
                    boolean zG = c0127p.g(x3);
                    Object objL = c0127p.L();
                    Object obj = C0119l.f2024a;
                    if (zG || objL == obj) {
                        objL = new U(x3, i7);
                        c0127p.f0(objL);
                    }
                    m0 m0Var = (m0) objL;
                    b bVar = (b) c0127p.l(AbstractC0871f0.f11906f);
                    J0 j4 = x3.f422b;
                    long j5 = x3.j().f2272b;
                    int i9 = I.f626c;
                    int i10 = (int) (j5 >> 32);
                    j4.a(i10);
                    C0914b0 c0914b2 = x3.f424d;
                    D0 d0D = c0914b2 != null ? c0914b2.d() : null;
                    E2.l.b(d0D);
                    D0.G g4 = d0D.f12288a;
                    d dVarC = g4.c(E1.b.C(i10, 0, g4.f615a.f605a.f655a.length()));
                    long jP = p000a.a.P((bVar.E(p0.f12567a) / 2) + dVarC.f7062a, dVarC.f7065d);
                    boolean zF = c0127p.f(jP);
                    Object objL2 = c0127p.L();
                    if (zF || objL2 == obj) {
                        objL2 = new I(jP);
                        c0127p.f0(objL2);
                    }
                    InterfaceC0030n interfaceC0030n = (InterfaceC0030n) objL2;
                    V.n nVar = V.n.f3688a;
                    boolean zI = c0127p.i(m0Var) | c0127p.i(x3);
                    Object objL3 = c0127p.L();
                    if (zI || objL3 == obj) {
                        objL3 = new M(m0Var, x3, null);
                        c0127p.f0(objL3);
                    }
                    q qVarA = p054o0.w.a(nVar, m0Var, (e) objL3);
                    boolean zF2 = c0127p.f(jP);
                    Object objL4 = c0127p.L();
                    if (zF2 || objL4 == obj) {
                        objL4 = new C0917d(jP, i6);
                        c0127p.f0(objL4);
                    }
                    AbstractC0921f.a(interfaceC0030n, B0.j.a(qVarA, (c) objL4), 0L, c0127p, 0);
                    c0127p.q(false);
                }
            }
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new S0.q(x3, i4, i8);
        }
    }

    public static final void h(C.X x3, boolean z3, C0127p c0127p, int i4) {
        int i5;
        D0 d0D;
        c0127p.X(626339208);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(x3) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.h(z3) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else if (z3) {
            c0127p.V(-1286242594);
            C0914b0 c0914b0 = x3.f424d;
            D0.G g4 = null;
            if (c0914b0 != null && (d0D = c0914b0.d()) != null) {
                D0.G g5 = d0D.f12288a;
                C0914b0 c0914b1 = x3.f424d;
                if (!(c0914b1 != null ? c0914b1.f12409p : true)) {
                    g4 = g5;
                }
            }
            if (g4 == null) {
                c0127p.V(-1285984396);
            } else {
                c0127p.V(-1285984395);
                if (I.b(x3.j().f2272b)) {
                    c0127p.V(-1679637798);
                    c0127p.q(false);
                } else {
                    c0127p.V(-1680616096);
                    J0 j4 = x3.f422b;
                    int i6 = (int) (x3.j().f2272b >> 32);
                    j4.a(i6);
                    J0 j5 = x3.f422b;
                    int i7 = (int) (x3.j().f2272b & 4294967295L);
                    j5.a(i7);
                    O0.f fVarA = g4.a(i6);
                    O0.f fVarA2 = g4.a(Math.max(i7 - 1, 0));
                    C0914b0 c0914b2 = x3.f424d;
                    if (c0914b2 == null || !((Boolean) c0914b2.f12406m.getValue()).booleanValue()) {
                        c0127p.V(-1679975078);
                        c0127p.q(false);
                    } else {
                        c0127p.V(-1680216289);
                        p3.d.n(true, fVarA, x3, c0127p, ((i5 << 6) & 896) | 6);
                        c0127p.q(false);
                    }
                    C0914b0 c0914b3 = x3.f424d;
                    if (c0914b3 == null || !((Boolean) c0914b3.f12407n.getValue()).booleanValue()) {
                        c0127p.V(-1679655654);
                        c0127p.q(false);
                    } else {
                        c0127p.V(-1679895904);
                        p3.d.n(false, fVarA2, x3, c0127p, ((i5 << 6) & 896) | 6);
                        c0127p.q(false);
                    }
                    c0127p.q(false);
                }
                C0914b0 c0914b4 = x3.f424d;
                if (c0914b4 != null) {
                    boolean zA = E2.l.a(x3.f438r.f2271a.f655a, x3.j().f2271a.f655a);
                    C0116j0 c0116j0 = c0914b4.f12405l;
                    if (!zA) {
                        c0116j0.setValue(Boolean.FALSE);
                    }
                    if (c0914b4.b()) {
                        if (((Boolean) c0116j0.getValue()).booleanValue()) {
                            x3.o();
                        } else {
                            x3.k();
                        }
                    }
                }
            }
            c0127p.q(false);
            c0127p.q(false);
        } else {
            c0127p.V(651305535);
            c0127p.q(false);
            x3.k();
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new H(x3, z3, i4);
        }
    }

    public static final void i(C0914b0 c0914b0) {
        J0.C c4 = c0914b0.f12398e;
        if (c4 != null) {
            c0914b0.f12413t.invoke(J0.w.a((J0.w) c0914b0.f12397d.f1e, null, 0L, 3));
            x xVar = c4.f2204a;
            AtomicReference atomicReference = xVar.f2275b;
            while (!atomicReference.compareAndSet(c4, null)) {
                if (atomicReference.get() != c4) {
                }
            }
            xVar.f2274a.h();
        }
        c0914b0.f12398e = null;
    }

    public static final d j(b bVar, int i4, D d4, D0.G g4, boolean z3, int i5) {
        d dVarC;
        if (g4 != null) {
            d4.f2207b.a(i4);
            dVarC = g4.c(i4);
        } else {
            dVarC = d.f7061e;
        }
        int iS = bVar.S(p0.f12567a);
        float f4 = dVarC.f7062a;
        return new d(z3 ? (i5 - f4) - iS : f4, dVarC.f7063b, z3 ? i5 - f4 : iS + f4, dVarC.f7065d);
    }

    public static final boolean k(KeyEvent keyEvent, int i4) {
        return ((int) (p046m0.d.P(keyEvent) >> 32)) == i4;
    }

    public static final ArrayList l(List list, D2.a aVar) {
        s0 s0Var;
        if (!((Boolean) aVar.a()).booleanValue()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            p069s0.G g4 = (p069s0.G) list.get(i4);
            Object objJ = g4.j();
            E2.l.c("null cannot be cast to non-null type androidx.compose.foundation.text.TextRangeLayoutModifier", objJ);
            androidx.media3.exoplayer.analytics.x xVar = ((H0) objJ).f12321a;
            D0.G g5 = (D0.G) ((G0) xVar.f6459f).f12315b.getValue();
            if (g5 == null) {
                s0Var = new s0(0, 0, F0.f12304e);
            } else {
                P0.i iVarD0 = p046m0.d.d0(g5.j(xVar.f6457d, xVar.f6458e).e());
                s0Var = new s0(iVarD0.f2768c - iVarD0.f2766a, iVarD0.a(), new K(17, iVarD0));
            }
            int i5 = s0Var.f9407d;
            int iMin = Math.min(i5, 262142);
            int iMin2 = Log.LOG_LEVEL_OFF;
            int iMin3 = i5 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i5, 262142);
            int iO = l.o(iMin3 == Integer.MAX_VALUE ? iMin : iMin3);
            int i6 = s0Var.f9408e;
            if (i6 != Integer.MAX_VALUE) {
                iMin2 = Math.min(iO, i6);
            }
            arrayList.add(new i(g4.c(l.d(iMin, iMin3, Math.min(iO, i6), iMin2)), (E2.m) s0Var.f9409f));
        }
        return arrayList;
    }

    public static final void m(x xVar, C0914b0 c0914b0, J0.w wVar, m mVar, J0 j4) {
        E2.w wVar2 = new E2.w();
        S.h hVar = new S.h(c0914b0.f12397d, c0914b0.f12413t, wVar2, 12);
        J0.r rVar = xVar.f2274a;
        rVar.g(wVar, mVar, hVar, c0914b0.f12414u);
        J0.C c4 = new J0.C(xVar, rVar);
        xVar.f2275b.set(c4);
        wVar2.f881d = c4;
        c0914b0.f12398e = c4;
        t(c0914b0, wVar, j4);
    }

    public static final int n(float f4) {
        return Math.round((float) Math.ceil(f4));
    }

    public static final D o(r rVar, C0048g c0048g) {
        rVar.getClass();
        int length = c0048g.f655a.length();
        String str = c0048g.f655a;
        int length2 = str.length();
        int iMin = Math.min(length, 100);
        for (int i4 = 0; i4 < iMin; i4++) {
            x(i4, length2, i4);
        }
        x(length, length2, length);
        int iMin2 = Math.min(length2, 100);
        for (int i5 = 0; i5 < iMin2; i5++) {
            y(i5, length, i5);
        }
        y(length2, length, length2);
        return new D(c0048g, new J0(str.length(), str.length()));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r10v0, resolved type: java.lang.String */
    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final int p(int i4, String str) {
        p047m1.h hVarA;
        int spanEnd;
        Integer num = null;
        if (p047m1.h.c()) {
            hVarA = p047m1.h.a();
            if (hVarA.b() != 1) {
                hVarA = null;
            }
        } else {
            hVarA = null;
        }
        if (hVarA != null) {
            C0091h c0091h = hVarA.f8968e.f8958b;
            c0091h.getClass();
            if (i4 < 0 || i4 >= str.length()) {
                spanEnd = -1;
            } else if (str instanceof Spanned) {
                Spanned spanned = (Spanned) str;
                p047m1.r[] rVarArr = (p047m1.r[]) spanned.getSpans(i4, i4 + 1, p047m1.r.class);
                if (rVarArr.length > 0) {
                    spanEnd = spanned.getSpanEnd(rVarArr[0]);
                } else {
                    spanEnd = ((p047m1.m) c0091h.t(str, Math.max(0, i4 - 16), Math.min(str.length(), i4 + 16), Log.LOG_LEVEL_OFF, true, new p047m1.m(i4))).f8979f;
                }
            } else {
                spanEnd = ((p047m1.m) c0091h.t(str, Math.max(0, i4 - 16), Math.min(str.length(), i4 + 16), Log.LOG_LEVEL_OFF, true, new p047m1.m(i4))).f8979f;
            }
            Integer numValueOf = Integer.valueOf(spanEnd);
            if (spanEnd != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.following(i4);
    }

    public static final int q(CharSequence charSequence, int i4) {
        int length = charSequence.length();
        while (i4 < length) {
            if (charSequence.charAt(i4) == '\n') {
                return i4;
            }
            i4++;
        }
        return charSequence.length();
    }

    public static final int r(CharSequence charSequence, int i4) {
        while (i4 > 0) {
            if (charSequence.charAt(i4 - 1) == '\n') {
                return i4;
            }
            i4--;
        }
        return 0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r12v0, resolved type: java.lang.String */
    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final int s(int i4, String str) {
        p047m1.h hVarA;
        int spanStart;
        Integer num = null;
        if (p047m1.h.c()) {
            hVarA = p047m1.h.a();
            if (hVarA.b() != 1) {
                hVarA = null;
            }
        } else {
            hVarA = null;
        }
        if (hVarA != null) {
            int iMax = Math.max(0, i4 - 1);
            C0091h c0091h = hVarA.f8968e.f8958b;
            c0091h.getClass();
            if (iMax < 0 || iMax >= str.length()) {
                spanStart = -1;
            } else if (str instanceof Spanned) {
                Spanned spanned = (Spanned) str;
                p047m1.r[] rVarArr = (p047m1.r[]) spanned.getSpans(iMax, iMax + 1, p047m1.r.class);
                if (rVarArr.length > 0) {
                    spanStart = spanned.getSpanStart(rVarArr[0]);
                } else {
                    spanStart = ((p047m1.m) c0091h.t(str, Math.max(0, iMax - 16), Math.min(str.length(), iMax + 16), Log.LOG_LEVEL_OFF, true, new p047m1.m(iMax))).f8978e;
                }
            } else {
                spanStart = ((p047m1.m) c0091h.t(str, Math.max(0, iMax - 16), Math.min(str.length(), iMax + 16), Log.LOG_LEVEL_OFF, true, new p047m1.m(iMax))).f8978e;
            }
            Integer numValueOf = Integer.valueOf(spanStart);
            if (spanStart != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i4);
    }

    public static final void t(C0914b0 c0914b0, J0.w wVar, J0 j4) {
        T.i iVarC = u.c();
        c cVarF = iVarC != null ? iVarC.f() : null;
        T.i iVarD = u.d(iVarC);
        try {
            D0 d0D = c0914b0.d();
            if (d0D == null) {
                return;
            }
            J0.C c4 = c0914b0.f12398e;
            if (c4 == null) {
                return;
            }
            p069s0.r rVarC = c0914b0.c();
            if (rVarC == null) {
                return;
            }
            u(wVar, c0914b0.f12394a, d0D.f12288a, rVarC, c4, c0914b0.b(), j4);
        } finally {
            u.f(iVarC, iVarD, cVarF);
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: y.q0.b(D0.J, P0.b, I0.k):long */
    public static void u(J0.w wVar, l0 l0Var, D0.G g4, p069s0.r rVar, J0.C c4, boolean z3, J0 j4) {
        d dVar;
        if (z3) {
            int iD = I.d(wVar.f2272b);
            j4.a(iD);
            if (iD < g4.f615a.f605a.f655a.length()) {
                dVar = g4.b(iD);
            } else if (iD != 0) {
                dVar = g4.b(iD - 1);
            } else {
                dVar = new d(0.0f, 0.0f, 1.0f, (int) (q0.a(l0Var.f12520b, l0Var.f12525g, l0Var.f12526h, q0.f12569a, 1) & 4294967295L));
            }
            long jA0 = rVar.a0(p000a.a.P(dVar.f7062a, dVar.f7063b));
            d dVarK = android.support.v4.media.session.b.k(p000a.a.P(p005b0.c.d(jA0), p005b0.c.e(jA0)), p3.d.m(dVar.c(), dVar.b()));
            if (E2.l.a((J0.C) c4.f2204a.f2275b.get(), c4)) {
                c4.f2205b.c(dVarK);
            }
        }
    }

    public static final q v(q qVar, C0048g c0048g, J j4, c cVar, int i4, boolean z3, int i5, int i6, InterfaceC0094k interfaceC0094k, List list, c cVar2, G g4, c cVar3) {
        return qVar.c(V.n.f3688a).c(new TextAnnotatedStringElement(c0048g, j4, interfaceC0094k, cVar, i4, z3, i5, i6, list, cVar2, g4, cVar3));
    }

    public static final void w(int i4, int i5) {
        if (i4 > 0 && i5 > 0) {
            if (i4 > i5) {
                throw new IllegalArgumentException(p046m0.a.d(i4, i5, "minLines ", " must be less than or equal to maxLines ").toString());
            }
            return;
        }
        throw new IllegalArgumentException(("both minLines " + i4 + " and maxLines " + i5 + " must be greater than zero").toString());
    }

    public static final void x(int i4, int i5, int i6) {
        if (i4 < 0 || i4 > i5) {
            StringBuilder sb = new StringBuilder("OffsetMapping.originalToTransformed returned invalid mapping: ");
            sb.append(i6);
            sb.append(" -> ");
            sb.append(i4);
            sb.append(" is not in range of transformed text [0, ");
            throw new IllegalStateException(B.j.l(sb, i5, ']').toString());
        }
    }

    public static final void y(int i4, int i5, int i6) {
        if (i4 < 0 || i4 > i5) {
            StringBuilder sb = new StringBuilder("OffsetMapping.transformedToOriginal returned invalid mapping: ");
            sb.append(i6);
            sb.append(" -> ");
            sb.append(i4);
            sb.append(" is not in range of original text [0, ");
            throw new IllegalStateException(B.j.l(sb, i5, ']').toString());
        }
    }
}
