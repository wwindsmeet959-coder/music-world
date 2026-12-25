package G;

import C.Q;
import D0.C0048g;
import I0.AbstractC0095l;
import J.AbstractC0128p0;
import J.C0103d;
import J.C0127p;
import J.C0133s0;
import J.C0146z;
import J.W;
import androidx.media3.common.util.Log;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import java.util.Map;
import p009c0.C0518u;
import p090y.X;

/* JADX INFO: loaded from: classes.dex */
public abstract class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0146z f1115a = new C0146z(W.f1975i, C0071g.f1211n);

    public static final void a(D0.J j4, R.a aVar, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-460300127);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(j4) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(aVar) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            AbstractC0128p0 abstractC0128p0 = f1115a;
            D0.J j5 = (D0.J) c0127p.l(abstractC0128p0);
            j5.getClass();
            if (j4 != null && !j4.equals(D0.J.f628d)) {
                j5 = new D0.J(j5.f629a.c(j4.f629a), j5.f630b.a(j4.f630b));
            }
            C0103d.a(abstractC0128p0.a(j5), aVar, c0127p, (i5 & 112) | 8);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new Q(i4, 1, j4, aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0133 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:105:0x013a  */
    /* JADX WARN: Code duplicated, block: B:108:0x0146  */
    /* JADX WARN: Code duplicated, block: B:114:0x017a  */
    /* JADX WARN: Code duplicated, block: B:116:0x0184  */
    /* JADX WARN: Code duplicated, block: B:123:0x01b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:125:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:127:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:128:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:130:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:131:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:133:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:134:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:136:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:137:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:139:0x01da  */
    /* JADX WARN: Code duplicated, block: B:140:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:143:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:144:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:146:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:147:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:150:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:152:0x020a  */
    /* JADX WARN: Code duplicated, block: B:155:0x021e  */
    /* JADX WARN: Code duplicated, block: B:156:0x0222  */
    /* JADX WARN: Code duplicated, block: B:159:0x0232  */
    /* JADX WARN: Code duplicated, block: B:163:0x0247  */
    /* JADX WARN: Code duplicated, block: B:164:0x024a  */
    /* JADX WARN: Code duplicated, block: B:168:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:27:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0061  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0084  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:50:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00da  */
    /* JADX WARN: Code duplicated, block: B:71:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:86:0x0106  */
    /* JADX WARN: Code duplicated, block: B:88:0x010b  */
    /* JADX WARN: Code duplicated, block: B:90:0x010f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0117  */
    /* JADX WARN: Code duplicated, block: B:93:0x011a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0124  */
    /* JADX WARN: Code duplicated, block: B:99:0x0128  */
    public static final void b(String str, V.q qVar, long j4, long j5, I0.s sVar, I0.y yVar, AbstractC0095l abstractC0095l, long j6, O0.h hVar, O0.g gVar, long j7, int i4, boolean z3, int i5, int i6, D2.c cVar, D0.J j8, C0127p c0127p, int i7, int i8, int i9) {
        int i10;
        int i11;
        long j9;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        V.q qVar2;
        long j10;
        long j11;
        I0.y yVar2;
        long j12;
        O0.g gVar2;
        long j13;
        boolean z4;
        int i32;
        int i33;
        D0.J j14;
        int i34;
        int i35;
        int i36;
        AbstractC0095l abstractC0095l2;
        O0.h hVar2;
        D2.c cVar2;
        int i37;
        I0.s sVar2;
        long j15;
        long jC;
        boolean z5;
        int i38;
        I0.s sVar3;
        O0.g gVar3;
        I0.y yVar3;
        int i39;
        AbstractC0095l abstractC0095l3;
        long j16;
        int i40;
        long j17;
        boolean z6;
        O0.h hVar3;
        long j18;
        C0133s0 c0133s0U;
        c0127p.X(-2055108902);
        if ((i7 & 6) == 0) {
            i10 = (c0127p.g(str) ? 4 : 2) | i7;
        } else {
            i10 = i7;
        }
        int i41 = i9 & 2;
        if (i41 == 0) {
            if ((i7 & 48) == 0) {
                i10 |= c0127p.g(qVar) ? 32 : 16;
            }
            i11 = i9 & 4;
            if (i11 != 0) {
                if ((i7 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                    j9 = j4;
                    if (c0127p.f(j9)) {
                        i12 = 256;
                    } else {
                        i12 = 128;
                    }
                    i10 |= i12;
                }
                i13 = i9 & 8;
                if (i13 != 0) {
                    i10 |= 3072;
                } else if ((i7 & 3072) == 0) {
                    if (c0127p.f(j5)) {
                        i14 = 2048;
                    } else {
                        i14 = 1024;
                    }
                    i10 |= i14;
                }
                i15 = i10 | 24576;
                i16 = i9 & 32;
                if (i16 != 0) {
                    if ((196608 & i7) == 0) {
                        if (c0127p.g(yVar)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i15 |= i17;
                    }
                    i18 = i15 | 1572864;
                    i19 = i9 & 128;
                    if (i19 != 0) {
                        i18 = i15 | 14155776;
                    } else if ((12582912 & i7) == 0) {
                        if (c0127p.f(j6)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i18 |= i20;
                    }
                    i21 = i18 | 100663296;
                    i22 = i9 & 512;
                    if (i22 != 0) {
                        i21 = i18 | 905969664;
                    } else if ((i7 & 805306368) == 0) {
                        if (c0127p.g(gVar)) {
                            i23 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                        } else {
                            i23 = 268435456;
                        }
                        i21 |= i23;
                    }
                    i24 = i8 | 6;
                    i25 = i9 & 2048;
                    if (i25 != 0) {
                        i24 = i8 | 54;
                    } else if ((i8 & 48) == 0) {
                        if (c0127p.e(i4)) {
                            i26 = 32;
                        } else {
                            i26 = 16;
                        }
                        i24 |= i26;
                    }
                    i27 = i24;
                    i28 = i27 | RendererCapabilities.DECODER_SUPPORT_MASK;
                    i29 = i9 & 8192;
                    if (i29 != 0) {
                        if ((i8 & 3072) == 0) {
                            if (c0127p.e(i5)) {
                                i30 = 2048;
                            } else {
                                i30 = 1024;
                            }
                            i28 |= i30;
                        }
                        i31 = i28 | 221184;
                        if ((i8 & 1572864) != 0) {
                            i31 |= ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0 || !c0127p.g(j8)) ? 524288 : ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        }
                        if ((i21 & 306783379) != 306783378 && (599187 & i31) == 599186 && c0127p.C()) {
                            c0127p.Q();
                            qVar2 = qVar;
                            j17 = j5;
                            sVar3 = sVar;
                            j16 = j6;
                            hVar3 = hVar;
                            gVar3 = gVar;
                            j13 = j7;
                            i39 = i4;
                            z6 = z3;
                            i40 = i5;
                            i36 = i6;
                            cVar2 = cVar;
                            j14 = j8;
                            j18 = j9;
                            yVar3 = yVar;
                            abstractC0095l3 = abstractC0095l;
                        } else {
                            c0127p.S();
                            if ((i7 & 1) != 0 || c0127p.A()) {
                                if (i41 != 0) {
                                    qVar2 = V.n.f3688a;
                                } else {
                                    qVar2 = qVar;
                                }
                                if (i11 != 0) {
                                    j10 = C0518u.f7299h;
                                } else {
                                    j10 = j9;
                                }
                                if (i13 != 0) {
                                    j11 = P0.m.f2776c;
                                } else {
                                    j11 = j5;
                                }
                                if (i16 != 0) {
                                    yVar2 = null;
                                } else {
                                    yVar2 = yVar;
                                }
                                if (i19 != 0) {
                                    j12 = P0.m.f2776c;
                                } else {
                                    j12 = j6;
                                }
                                if (i22 != 0) {
                                    gVar2 = null;
                                } else {
                                    gVar2 = gVar;
                                }
                                j13 = P0.m.f2776c;
                                z4 = true;
                                if (i25 != 0) {
                                    i32 = 1;
                                } else {
                                    i32 = i4;
                                }
                                if (i29 != 0) {
                                    i33 = Log.LOG_LEVEL_OFF;
                                } else {
                                    i33 = i5;
                                }
                                if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                                    i31 &= -3670017;
                                    j14 = (D0.J) c0127p.l(f1115a);
                                } else {
                                    j14 = j8;
                                }
                                i34 = i31;
                                i35 = i33;
                                i36 = 1;
                                abstractC0095l2 = null;
                                hVar2 = null;
                                cVar2 = null;
                                i37 = i32;
                                sVar2 = null;
                            } else {
                                c0127p.Q();
                                if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                                    i31 &= -3670017;
                                }
                                qVar2 = qVar;
                                sVar2 = sVar;
                                yVar2 = yVar;
                                abstractC0095l2 = abstractC0095l;
                                j12 = j6;
                                gVar2 = gVar;
                                j13 = j7;
                                i37 = i4;
                                z4 = z3;
                                i35 = i5;
                                i36 = i6;
                                cVar2 = cVar;
                                j14 = j8;
                                i34 = i31;
                                j10 = j9;
                                j11 = j5;
                                hVar2 = hVar;
                            }
                            c0127p.r();
                            c0127p.V(-1827892941);
                            j15 = j10;
                            if (j10 != 16) {
                                jC = j15;
                                z5 = false;
                            } else {
                                c0127p.V(-1827892168);
                                jC = j14.c();
                                if (jC == 16) {
                                    jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                                }
                                z5 = false;
                                c0127p.q(false);
                            }
                            c0127p.q(z5);
                            if (gVar2 != null) {
                                i38 = gVar2.f2695a;
                            } else {
                                i38 = Integer.MIN_VALUE;
                            }
                            int i42 = i34 << 9;
                            X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i42 & 57344) | (i42 & 458752) | (i42 & 3670016) | (i42 & 29360128), 256);
                            sVar3 = sVar2;
                            gVar3 = gVar2;
                            yVar3 = yVar2;
                            i39 = i37;
                            long j19 = j11;
                            abstractC0095l3 = abstractC0095l2;
                            j16 = j12;
                            i40 = i35;
                            j17 = j19;
                            z6 = z4;
                            hVar3 = hVar2;
                            j18 = j15;
                        }
                        c0133s0U = c0127p.u();
                        if (c0133s0U != null) {
                            c0133s0U.f2101d = new K(str, qVar2, j18, j17, sVar3, yVar3, abstractC0095l3, j16, hVar3, gVar3, j13, i39, z6, i40, i36, cVar2, j14, i7, i8, i9);
                        }
                    }
                    i28 = i27 | 3456;
                    i31 = i28 | 221184;
                    if ((i8 & 1572864) != 0) {
                        i31 |= ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0 || !c0127p.g(j8)) ? 524288 : ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    }
                    if ((i21 & 306783379) != 306783378) {
                        c0127p.S();
                        if ((i7 & 1) != 0) {
                            if (i41 != 0) {
                                qVar2 = V.n.f3688a;
                            } else {
                                qVar2 = qVar;
                            }
                            if (i11 != 0) {
                                j10 = C0518u.f7299h;
                            } else {
                                j10 = j9;
                            }
                            if (i13 != 0) {
                                j11 = P0.m.f2776c;
                            } else {
                                j11 = j5;
                            }
                            if (i16 != 0) {
                                yVar2 = null;
                            } else {
                                yVar2 = yVar;
                            }
                            if (i19 != 0) {
                                j12 = P0.m.f2776c;
                            } else {
                                j12 = j6;
                            }
                            if (i22 != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = gVar;
                            }
                            j13 = P0.m.f2776c;
                            z4 = true;
                            if (i25 != 0) {
                                i32 = 1;
                            } else {
                                i32 = i4;
                            }
                            if (i29 != 0) {
                                i33 = Log.LOG_LEVEL_OFF;
                            } else {
                                i33 = i5;
                            }
                            if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                                i31 &= -3670017;
                                j14 = (D0.J) c0127p.l(f1115a);
                            } else {
                                j14 = j8;
                            }
                            i34 = i31;
                            i35 = i33;
                            i36 = 1;
                            abstractC0095l2 = null;
                            hVar2 = null;
                            cVar2 = null;
                            i37 = i32;
                            sVar2 = null;
                        } else {
                            if (i41 != 0) {
                                qVar2 = V.n.f3688a;
                            } else {
                                qVar2 = qVar;
                            }
                            if (i11 != 0) {
                                j10 = C0518u.f7299h;
                            } else {
                                j10 = j9;
                            }
                            if (i13 != 0) {
                                j11 = P0.m.f2776c;
                            } else {
                                j11 = j5;
                            }
                            if (i16 != 0) {
                                yVar2 = null;
                            } else {
                                yVar2 = yVar;
                            }
                            if (i19 != 0) {
                                j12 = P0.m.f2776c;
                            } else {
                                j12 = j6;
                            }
                            if (i22 != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = gVar;
                            }
                            j13 = P0.m.f2776c;
                            z4 = true;
                            if (i25 != 0) {
                                i32 = 1;
                            } else {
                                i32 = i4;
                            }
                            if (i29 != 0) {
                                i33 = Log.LOG_LEVEL_OFF;
                            } else {
                                i33 = i5;
                            }
                            if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                                i31 &= -3670017;
                                j14 = (D0.J) c0127p.l(f1115a);
                            } else {
                                j14 = j8;
                            }
                            i34 = i31;
                            i35 = i33;
                            i36 = 1;
                            abstractC0095l2 = null;
                            hVar2 = null;
                            cVar2 = null;
                            i37 = i32;
                            sVar2 = null;
                        }
                        c0127p.r();
                        c0127p.V(-1827892941);
                        j15 = j10;
                        if (j10 != 16) {
                            jC = j15;
                            z5 = false;
                        } else {
                            c0127p.V(-1827892168);
                            jC = j14.c();
                            if (jC == 16) {
                                jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                            }
                            z5 = false;
                            c0127p.q(false);
                        }
                        c0127p.q(z5);
                        if (gVar2 != null) {
                            i38 = gVar2.f2695a;
                        } else {
                            i38 = Integer.MIN_VALUE;
                        }
                        int i43 = i34 << 9;
                        X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i43 & 57344) | (i43 & 458752) | (i43 & 3670016) | (i43 & 29360128), 256);
                        sVar3 = sVar2;
                        gVar3 = gVar2;
                        yVar3 = yVar2;
                        i39 = i37;
                        long j110 = j11;
                        abstractC0095l3 = abstractC0095l2;
                        j16 = j12;
                        i40 = i35;
                        j17 = j110;
                        z6 = z4;
                        hVar3 = hVar2;
                        j18 = j15;
                    } else {
                        c0127p.S();
                        if ((i7 & 1) != 0) {
                            if (i41 != 0) {
                                qVar2 = V.n.f3688a;
                            } else {
                                qVar2 = qVar;
                            }
                            if (i11 != 0) {
                                j10 = C0518u.f7299h;
                            } else {
                                j10 = j9;
                            }
                            if (i13 != 0) {
                                j11 = P0.m.f2776c;
                            } else {
                                j11 = j5;
                            }
                            if (i16 != 0) {
                                yVar2 = null;
                            } else {
                                yVar2 = yVar;
                            }
                            if (i19 != 0) {
                                j12 = P0.m.f2776c;
                            } else {
                                j12 = j6;
                            }
                            if (i22 != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = gVar;
                            }
                            j13 = P0.m.f2776c;
                            z4 = true;
                            if (i25 != 0) {
                                i32 = 1;
                            } else {
                                i32 = i4;
                            }
                            if (i29 != 0) {
                                i33 = Log.LOG_LEVEL_OFF;
                            } else {
                                i33 = i5;
                            }
                            if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                                i31 &= -3670017;
                                j14 = (D0.J) c0127p.l(f1115a);
                            } else {
                                j14 = j8;
                            }
                            i34 = i31;
                            i35 = i33;
                            i36 = 1;
                            abstractC0095l2 = null;
                            hVar2 = null;
                            cVar2 = null;
                            i37 = i32;
                            sVar2 = null;
                        } else {
                            if (i41 != 0) {
                                qVar2 = V.n.f3688a;
                            } else {
                                qVar2 = qVar;
                            }
                            if (i11 != 0) {
                                j10 = C0518u.f7299h;
                            } else {
                                j10 = j9;
                            }
                            if (i13 != 0) {
                                j11 = P0.m.f2776c;
                            } else {
                                j11 = j5;
                            }
                            if (i16 != 0) {
                                yVar2 = null;
                            } else {
                                yVar2 = yVar;
                            }
                            if (i19 != 0) {
                                j12 = P0.m.f2776c;
                            } else {
                                j12 = j6;
                            }
                            if (i22 != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = gVar;
                            }
                            j13 = P0.m.f2776c;
                            z4 = true;
                            if (i25 != 0) {
                                i32 = 1;
                            } else {
                                i32 = i4;
                            }
                            if (i29 != 0) {
                                i33 = Log.LOG_LEVEL_OFF;
                            } else {
                                i33 = i5;
                            }
                            if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                                i31 &= -3670017;
                                j14 = (D0.J) c0127p.l(f1115a);
                            } else {
                                j14 = j8;
                            }
                            i34 = i31;
                            i35 = i33;
                            i36 = 1;
                            abstractC0095l2 = null;
                            hVar2 = null;
                            cVar2 = null;
                            i37 = i32;
                            sVar2 = null;
                        }
                        c0127p.r();
                        c0127p.V(-1827892941);
                        j15 = j10;
                        if (j10 != 16) {
                            jC = j15;
                            z5 = false;
                        } else {
                            c0127p.V(-1827892168);
                            jC = j14.c();
                            if (jC == 16) {
                                jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                            }
                            z5 = false;
                            c0127p.q(false);
                        }
                        c0127p.q(z5);
                        if (gVar2 != null) {
                            i38 = gVar2.f2695a;
                        } else {
                            i38 = Integer.MIN_VALUE;
                        }
                        int i44 = i34 << 9;
                        X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i44 & 57344) | (i44 & 458752) | (i44 & 3670016) | (i44 & 29360128), 256);
                        sVar3 = sVar2;
                        gVar3 = gVar2;
                        yVar3 = yVar2;
                        i39 = i37;
                        long j111 = j11;
                        abstractC0095l3 = abstractC0095l2;
                        j16 = j12;
                        i40 = i35;
                        j17 = j111;
                        z6 = z4;
                        hVar3 = hVar2;
                        j18 = j15;
                    }
                    c0133s0U = c0127p.u();
                    if (c0133s0U != null) {
                        c0133s0U.f2101d = new K(str, qVar2, j18, j17, sVar3, yVar3, abstractC0095l3, j16, hVar3, gVar3, j13, i39, z6, i40, i36, cVar2, j14, i7, i8, i9);
                    }
                }
                i15 = i10 | 221184;
                i18 = i15 | 1572864;
                i19 = i9 & 128;
                if (i19 != 0) {
                    i18 = i15 | 14155776;
                } else if ((12582912 & i7) == 0) {
                    if (c0127p.f(j6)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i18 |= i20;
                }
                i21 = i18 | 100663296;
                i22 = i9 & 512;
                if (i22 != 0) {
                    i21 = i18 | 905969664;
                } else if ((i7 & 805306368) == 0) {
                    if (c0127p.g(gVar)) {
                        i23 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                    } else {
                        i23 = 268435456;
                    }
                    i21 |= i23;
                }
                i24 = i8 | 6;
                i25 = i9 & 2048;
                if (i25 != 0) {
                    i24 = i8 | 54;
                } else if ((i8 & 48) == 0) {
                    if (c0127p.e(i4)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i24 |= i26;
                }
                i27 = i24;
                i28 = i27 | RendererCapabilities.DECODER_SUPPORT_MASK;
                i29 = i9 & 8192;
                if (i29 != 0) {
                    if ((i8 & 3072) == 0) {
                        if (c0127p.e(i5)) {
                            i30 = 2048;
                        } else {
                            i30 = 1024;
                        }
                        i28 |= i30;
                    }
                    i31 = i28 | 221184;
                    if ((i8 & 1572864) != 0) {
                        i31 |= ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0 || !c0127p.g(j8)) ? 524288 : ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    }
                    if ((i21 & 306783379) != 306783378) {
                        c0127p.S();
                        if ((i7 & 1) != 0) {
                            if (i41 != 0) {
                                qVar2 = V.n.f3688a;
                            } else {
                                qVar2 = qVar;
                            }
                            if (i11 != 0) {
                                j10 = C0518u.f7299h;
                            } else {
                                j10 = j9;
                            }
                            if (i13 != 0) {
                                j11 = P0.m.f2776c;
                            } else {
                                j11 = j5;
                            }
                            if (i16 != 0) {
                                yVar2 = null;
                            } else {
                                yVar2 = yVar;
                            }
                            if (i19 != 0) {
                                j12 = P0.m.f2776c;
                            } else {
                                j12 = j6;
                            }
                            if (i22 != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = gVar;
                            }
                            j13 = P0.m.f2776c;
                            z4 = true;
                            if (i25 != 0) {
                                i32 = 1;
                            } else {
                                i32 = i4;
                            }
                            if (i29 != 0) {
                                i33 = Log.LOG_LEVEL_OFF;
                            } else {
                                i33 = i5;
                            }
                            if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                                i31 &= -3670017;
                                j14 = (D0.J) c0127p.l(f1115a);
                            } else {
                                j14 = j8;
                            }
                            i34 = i31;
                            i35 = i33;
                            i36 = 1;
                            abstractC0095l2 = null;
                            hVar2 = null;
                            cVar2 = null;
                            i37 = i32;
                            sVar2 = null;
                        } else {
                            if (i41 != 0) {
                                qVar2 = V.n.f3688a;
                            } else {
                                qVar2 = qVar;
                            }
                            if (i11 != 0) {
                                j10 = C0518u.f7299h;
                            } else {
                                j10 = j9;
                            }
                            if (i13 != 0) {
                                j11 = P0.m.f2776c;
                            } else {
                                j11 = j5;
                            }
                            if (i16 != 0) {
                                yVar2 = null;
                            } else {
                                yVar2 = yVar;
                            }
                            if (i19 != 0) {
                                j12 = P0.m.f2776c;
                            } else {
                                j12 = j6;
                            }
                            if (i22 != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = gVar;
                            }
                            j13 = P0.m.f2776c;
                            z4 = true;
                            if (i25 != 0) {
                                i32 = 1;
                            } else {
                                i32 = i4;
                            }
                            if (i29 != 0) {
                                i33 = Log.LOG_LEVEL_OFF;
                            } else {
                                i33 = i5;
                            }
                            if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                                i31 &= -3670017;
                                j14 = (D0.J) c0127p.l(f1115a);
                            } else {
                                j14 = j8;
                            }
                            i34 = i31;
                            i35 = i33;
                            i36 = 1;
                            abstractC0095l2 = null;
                            hVar2 = null;
                            cVar2 = null;
                            i37 = i32;
                            sVar2 = null;
                        }
                        c0127p.r();
                        c0127p.V(-1827892941);
                        j15 = j10;
                        if (j10 != 16) {
                            jC = j15;
                            z5 = false;
                        } else {
                            c0127p.V(-1827892168);
                            jC = j14.c();
                            if (jC == 16) {
                                jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                            }
                            z5 = false;
                            c0127p.q(false);
                        }
                        c0127p.q(z5);
                        if (gVar2 != null) {
                            i38 = gVar2.f2695a;
                        } else {
                            i38 = Integer.MIN_VALUE;
                        }
                        int i45 = i34 << 9;
                        X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i45 & 57344) | (i45 & 458752) | (i45 & 3670016) | (i45 & 29360128), 256);
                        sVar3 = sVar2;
                        gVar3 = gVar2;
                        yVar3 = yVar2;
                        i39 = i37;
                        long j112 = j11;
                        abstractC0095l3 = abstractC0095l2;
                        j16 = j12;
                        i40 = i35;
                        j17 = j112;
                        z6 = z4;
                        hVar3 = hVar2;
                        j18 = j15;
                    } else {
                        c0127p.S();
                        if ((i7 & 1) != 0) {
                            if (i41 != 0) {
                                qVar2 = V.n.f3688a;
                            } else {
                                qVar2 = qVar;
                            }
                            if (i11 != 0) {
                                j10 = C0518u.f7299h;
                            } else {
                                j10 = j9;
                            }
                            if (i13 != 0) {
                                j11 = P0.m.f2776c;
                            } else {
                                j11 = j5;
                            }
                            if (i16 != 0) {
                                yVar2 = null;
                            } else {
                                yVar2 = yVar;
                            }
                            if (i19 != 0) {
                                j12 = P0.m.f2776c;
                            } else {
                                j12 = j6;
                            }
                            if (i22 != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = gVar;
                            }
                            j13 = P0.m.f2776c;
                            z4 = true;
                            if (i25 != 0) {
                                i32 = 1;
                            } else {
                                i32 = i4;
                            }
                            if (i29 != 0) {
                                i33 = Log.LOG_LEVEL_OFF;
                            } else {
                                i33 = i5;
                            }
                            if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                                i31 &= -3670017;
                                j14 = (D0.J) c0127p.l(f1115a);
                            } else {
                                j14 = j8;
                            }
                            i34 = i31;
                            i35 = i33;
                            i36 = 1;
                            abstractC0095l2 = null;
                            hVar2 = null;
                            cVar2 = null;
                            i37 = i32;
                            sVar2 = null;
                        } else {
                            if (i41 != 0) {
                                qVar2 = V.n.f3688a;
                            } else {
                                qVar2 = qVar;
                            }
                            if (i11 != 0) {
                                j10 = C0518u.f7299h;
                            } else {
                                j10 = j9;
                            }
                            if (i13 != 0) {
                                j11 = P0.m.f2776c;
                            } else {
                                j11 = j5;
                            }
                            if (i16 != 0) {
                                yVar2 = null;
                            } else {
                                yVar2 = yVar;
                            }
                            if (i19 != 0) {
                                j12 = P0.m.f2776c;
                            } else {
                                j12 = j6;
                            }
                            if (i22 != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = gVar;
                            }
                            j13 = P0.m.f2776c;
                            z4 = true;
                            if (i25 != 0) {
                                i32 = 1;
                            } else {
                                i32 = i4;
                            }
                            if (i29 != 0) {
                                i33 = Log.LOG_LEVEL_OFF;
                            } else {
                                i33 = i5;
                            }
                            if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                                i31 &= -3670017;
                                j14 = (D0.J) c0127p.l(f1115a);
                            } else {
                                j14 = j8;
                            }
                            i34 = i31;
                            i35 = i33;
                            i36 = 1;
                            abstractC0095l2 = null;
                            hVar2 = null;
                            cVar2 = null;
                            i37 = i32;
                            sVar2 = null;
                        }
                        c0127p.r();
                        c0127p.V(-1827892941);
                        j15 = j10;
                        if (j10 != 16) {
                            jC = j15;
                            z5 = false;
                        } else {
                            c0127p.V(-1827892168);
                            jC = j14.c();
                            if (jC == 16) {
                                jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                            }
                            z5 = false;
                            c0127p.q(false);
                        }
                        c0127p.q(z5);
                        if (gVar2 != null) {
                            i38 = gVar2.f2695a;
                        } else {
                            i38 = Integer.MIN_VALUE;
                        }
                        int i46 = i34 << 9;
                        X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i46 & 57344) | (i46 & 458752) | (i46 & 3670016) | (i46 & 29360128), 256);
                        sVar3 = sVar2;
                        gVar3 = gVar2;
                        yVar3 = yVar2;
                        i39 = i37;
                        long j113 = j11;
                        abstractC0095l3 = abstractC0095l2;
                        j16 = j12;
                        i40 = i35;
                        j17 = j113;
                        z6 = z4;
                        hVar3 = hVar2;
                        j18 = j15;
                    }
                    c0133s0U = c0127p.u();
                    if (c0133s0U != null) {
                        c0133s0U.f2101d = new K(str, qVar2, j18, j17, sVar3, yVar3, abstractC0095l3, j16, hVar3, gVar3, j13, i39, z6, i40, i36, cVar2, j14, i7, i8, i9);
                    }
                }
                i28 = i27 | 3456;
                i31 = i28 | 221184;
                if ((i8 & 1572864) != 0) {
                    i31 |= ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0 || !c0127p.g(j8)) ? 524288 : ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                }
                if ((i21 & 306783379) != 306783378) {
                    c0127p.S();
                    if ((i7 & 1) != 0) {
                        if (i41 != 0) {
                            qVar2 = V.n.f3688a;
                        } else {
                            qVar2 = qVar;
                        }
                        if (i11 != 0) {
                            j10 = C0518u.f7299h;
                        } else {
                            j10 = j9;
                        }
                        if (i13 != 0) {
                            j11 = P0.m.f2776c;
                        } else {
                            j11 = j5;
                        }
                        if (i16 != 0) {
                            yVar2 = null;
                        } else {
                            yVar2 = yVar;
                        }
                        if (i19 != 0) {
                            j12 = P0.m.f2776c;
                        } else {
                            j12 = j6;
                        }
                        if (i22 != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = gVar;
                        }
                        j13 = P0.m.f2776c;
                        z4 = true;
                        if (i25 != 0) {
                            i32 = 1;
                        } else {
                            i32 = i4;
                        }
                        if (i29 != 0) {
                            i33 = Log.LOG_LEVEL_OFF;
                        } else {
                            i33 = i5;
                        }
                        if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                            i31 &= -3670017;
                            j14 = (D0.J) c0127p.l(f1115a);
                        } else {
                            j14 = j8;
                        }
                        i34 = i31;
                        i35 = i33;
                        i36 = 1;
                        abstractC0095l2 = null;
                        hVar2 = null;
                        cVar2 = null;
                        i37 = i32;
                        sVar2 = null;
                    } else {
                        if (i41 != 0) {
                            qVar2 = V.n.f3688a;
                        } else {
                            qVar2 = qVar;
                        }
                        if (i11 != 0) {
                            j10 = C0518u.f7299h;
                        } else {
                            j10 = j9;
                        }
                        if (i13 != 0) {
                            j11 = P0.m.f2776c;
                        } else {
                            j11 = j5;
                        }
                        if (i16 != 0) {
                            yVar2 = null;
                        } else {
                            yVar2 = yVar;
                        }
                        if (i19 != 0) {
                            j12 = P0.m.f2776c;
                        } else {
                            j12 = j6;
                        }
                        if (i22 != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = gVar;
                        }
                        j13 = P0.m.f2776c;
                        z4 = true;
                        if (i25 != 0) {
                            i32 = 1;
                        } else {
                            i32 = i4;
                        }
                        if (i29 != 0) {
                            i33 = Log.LOG_LEVEL_OFF;
                        } else {
                            i33 = i5;
                        }
                        if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                            i31 &= -3670017;
                            j14 = (D0.J) c0127p.l(f1115a);
                        } else {
                            j14 = j8;
                        }
                        i34 = i31;
                        i35 = i33;
                        i36 = 1;
                        abstractC0095l2 = null;
                        hVar2 = null;
                        cVar2 = null;
                        i37 = i32;
                        sVar2 = null;
                    }
                    c0127p.r();
                    c0127p.V(-1827892941);
                    j15 = j10;
                    if (j10 != 16) {
                        jC = j15;
                        z5 = false;
                    } else {
                        c0127p.V(-1827892168);
                        jC = j14.c();
                        if (jC == 16) {
                            jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                        }
                        z5 = false;
                        c0127p.q(false);
                    }
                    c0127p.q(z5);
                    if (gVar2 != null) {
                        i38 = gVar2.f2695a;
                    } else {
                        i38 = Integer.MIN_VALUE;
                    }
                    int i47 = i34 << 9;
                    X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i47 & 57344) | (i47 & 458752) | (i47 & 3670016) | (i47 & 29360128), 256);
                    sVar3 = sVar2;
                    gVar3 = gVar2;
                    yVar3 = yVar2;
                    i39 = i37;
                    long j114 = j11;
                    abstractC0095l3 = abstractC0095l2;
                    j16 = j12;
                    i40 = i35;
                    j17 = j114;
                    z6 = z4;
                    hVar3 = hVar2;
                    j18 = j15;
                } else {
                    c0127p.S();
                    if ((i7 & 1) != 0) {
                        if (i41 != 0) {
                            qVar2 = V.n.f3688a;
                        } else {
                            qVar2 = qVar;
                        }
                        if (i11 != 0) {
                            j10 = C0518u.f7299h;
                        } else {
                            j10 = j9;
                        }
                        if (i13 != 0) {
                            j11 = P0.m.f2776c;
                        } else {
                            j11 = j5;
                        }
                        if (i16 != 0) {
                            yVar2 = null;
                        } else {
                            yVar2 = yVar;
                        }
                        if (i19 != 0) {
                            j12 = P0.m.f2776c;
                        } else {
                            j12 = j6;
                        }
                        if (i22 != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = gVar;
                        }
                        j13 = P0.m.f2776c;
                        z4 = true;
                        if (i25 != 0) {
                            i32 = 1;
                        } else {
                            i32 = i4;
                        }
                        if (i29 != 0) {
                            i33 = Log.LOG_LEVEL_OFF;
                        } else {
                            i33 = i5;
                        }
                        if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                            i31 &= -3670017;
                            j14 = (D0.J) c0127p.l(f1115a);
                        } else {
                            j14 = j8;
                        }
                        i34 = i31;
                        i35 = i33;
                        i36 = 1;
                        abstractC0095l2 = null;
                        hVar2 = null;
                        cVar2 = null;
                        i37 = i32;
                        sVar2 = null;
                    } else {
                        if (i41 != 0) {
                            qVar2 = V.n.f3688a;
                        } else {
                            qVar2 = qVar;
                        }
                        if (i11 != 0) {
                            j10 = C0518u.f7299h;
                        } else {
                            j10 = j9;
                        }
                        if (i13 != 0) {
                            j11 = P0.m.f2776c;
                        } else {
                            j11 = j5;
                        }
                        if (i16 != 0) {
                            yVar2 = null;
                        } else {
                            yVar2 = yVar;
                        }
                        if (i19 != 0) {
                            j12 = P0.m.f2776c;
                        } else {
                            j12 = j6;
                        }
                        if (i22 != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = gVar;
                        }
                        j13 = P0.m.f2776c;
                        z4 = true;
                        if (i25 != 0) {
                            i32 = 1;
                        } else {
                            i32 = i4;
                        }
                        if (i29 != 0) {
                            i33 = Log.LOG_LEVEL_OFF;
                        } else {
                            i33 = i5;
                        }
                        if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                            i31 &= -3670017;
                            j14 = (D0.J) c0127p.l(f1115a);
                        } else {
                            j14 = j8;
                        }
                        i34 = i31;
                        i35 = i33;
                        i36 = 1;
                        abstractC0095l2 = null;
                        hVar2 = null;
                        cVar2 = null;
                        i37 = i32;
                        sVar2 = null;
                    }
                    c0127p.r();
                    c0127p.V(-1827892941);
                    j15 = j10;
                    if (j10 != 16) {
                        jC = j15;
                        z5 = false;
                    } else {
                        c0127p.V(-1827892168);
                        jC = j14.c();
                        if (jC == 16) {
                            jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                        }
                        z5 = false;
                        c0127p.q(false);
                    }
                    c0127p.q(z5);
                    if (gVar2 != null) {
                        i38 = gVar2.f2695a;
                    } else {
                        i38 = Integer.MIN_VALUE;
                    }
                    int i48 = i34 << 9;
                    X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i48 & 57344) | (i48 & 458752) | (i48 & 3670016) | (i48 & 29360128), 256);
                    sVar3 = sVar2;
                    gVar3 = gVar2;
                    yVar3 = yVar2;
                    i39 = i37;
                    long j115 = j11;
                    abstractC0095l3 = abstractC0095l2;
                    j16 = j12;
                    i40 = i35;
                    j17 = j115;
                    z6 = z4;
                    hVar3 = hVar2;
                    j18 = j15;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new K(str, qVar2, j18, j17, sVar3, yVar3, abstractC0095l3, j16, hVar3, gVar3, j13, i39, z6, i40, i36, cVar2, j14, i7, i8, i9);
                }
            }
            i10 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            j9 = j4;
            i13 = i9 & 8;
            if (i13 != 0) {
                i10 |= 3072;
            } else if ((i7 & 3072) == 0) {
                if (c0127p.f(j5)) {
                    i14 = 2048;
                } else {
                    i14 = 1024;
                }
                i10 |= i14;
            }
            i15 = i10 | 24576;
            i16 = i9 & 32;
            if (i16 != 0) {
                if ((196608 & i7) == 0) {
                    if (c0127p.g(yVar)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i15 |= i17;
                }
                i18 = i15 | 1572864;
                i19 = i9 & 128;
                if (i19 != 0) {
                    i18 = i15 | 14155776;
                } else if ((12582912 & i7) == 0) {
                    if (c0127p.f(j6)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i18 |= i20;
                }
                i21 = i18 | 100663296;
                i22 = i9 & 512;
                if (i22 != 0) {
                    i21 = i18 | 905969664;
                } else if ((i7 & 805306368) == 0) {
                    if (c0127p.g(gVar)) {
                        i23 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                    } else {
                        i23 = 268435456;
                    }
                    i21 |= i23;
                }
                i24 = i8 | 6;
                i25 = i9 & 2048;
                if (i25 != 0) {
                    i24 = i8 | 54;
                } else if ((i8 & 48) == 0) {
                    if (c0127p.e(i4)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i24 |= i26;
                }
                i27 = i24;
                i28 = i27 | RendererCapabilities.DECODER_SUPPORT_MASK;
                i29 = i9 & 8192;
                if (i29 != 0) {
                    if ((i8 & 3072) == 0) {
                        if (c0127p.e(i5)) {
                            i30 = 2048;
                        } else {
                            i30 = 1024;
                        }
                        i28 |= i30;
                    }
                    i31 = i28 | 221184;
                    if ((i8 & 1572864) != 0) {
                        i31 |= ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0 || !c0127p.g(j8)) ? 524288 : ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    }
                    if ((i21 & 306783379) != 306783378) {
                        c0127p.S();
                        if ((i7 & 1) != 0) {
                            if (i41 != 0) {
                                qVar2 = V.n.f3688a;
                            } else {
                                qVar2 = qVar;
                            }
                            if (i11 != 0) {
                                j10 = C0518u.f7299h;
                            } else {
                                j10 = j9;
                            }
                            if (i13 != 0) {
                                j11 = P0.m.f2776c;
                            } else {
                                j11 = j5;
                            }
                            if (i16 != 0) {
                                yVar2 = null;
                            } else {
                                yVar2 = yVar;
                            }
                            if (i19 != 0) {
                                j12 = P0.m.f2776c;
                            } else {
                                j12 = j6;
                            }
                            if (i22 != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = gVar;
                            }
                            j13 = P0.m.f2776c;
                            z4 = true;
                            if (i25 != 0) {
                                i32 = 1;
                            } else {
                                i32 = i4;
                            }
                            if (i29 != 0) {
                                i33 = Log.LOG_LEVEL_OFF;
                            } else {
                                i33 = i5;
                            }
                            if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                                i31 &= -3670017;
                                j14 = (D0.J) c0127p.l(f1115a);
                            } else {
                                j14 = j8;
                            }
                            i34 = i31;
                            i35 = i33;
                            i36 = 1;
                            abstractC0095l2 = null;
                            hVar2 = null;
                            cVar2 = null;
                            i37 = i32;
                            sVar2 = null;
                        } else {
                            if (i41 != 0) {
                                qVar2 = V.n.f3688a;
                            } else {
                                qVar2 = qVar;
                            }
                            if (i11 != 0) {
                                j10 = C0518u.f7299h;
                            } else {
                                j10 = j9;
                            }
                            if (i13 != 0) {
                                j11 = P0.m.f2776c;
                            } else {
                                j11 = j5;
                            }
                            if (i16 != 0) {
                                yVar2 = null;
                            } else {
                                yVar2 = yVar;
                            }
                            if (i19 != 0) {
                                j12 = P0.m.f2776c;
                            } else {
                                j12 = j6;
                            }
                            if (i22 != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = gVar;
                            }
                            j13 = P0.m.f2776c;
                            z4 = true;
                            if (i25 != 0) {
                                i32 = 1;
                            } else {
                                i32 = i4;
                            }
                            if (i29 != 0) {
                                i33 = Log.LOG_LEVEL_OFF;
                            } else {
                                i33 = i5;
                            }
                            if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                                i31 &= -3670017;
                                j14 = (D0.J) c0127p.l(f1115a);
                            } else {
                                j14 = j8;
                            }
                            i34 = i31;
                            i35 = i33;
                            i36 = 1;
                            abstractC0095l2 = null;
                            hVar2 = null;
                            cVar2 = null;
                            i37 = i32;
                            sVar2 = null;
                        }
                        c0127p.r();
                        c0127p.V(-1827892941);
                        j15 = j10;
                        if (j10 != 16) {
                            jC = j15;
                            z5 = false;
                        } else {
                            c0127p.V(-1827892168);
                            jC = j14.c();
                            if (jC == 16) {
                                jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                            }
                            z5 = false;
                            c0127p.q(false);
                        }
                        c0127p.q(z5);
                        if (gVar2 != null) {
                            i38 = gVar2.f2695a;
                        } else {
                            i38 = Integer.MIN_VALUE;
                        }
                        int i49 = i34 << 9;
                        X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i49 & 57344) | (i49 & 458752) | (i49 & 3670016) | (i49 & 29360128), 256);
                        sVar3 = sVar2;
                        gVar3 = gVar2;
                        yVar3 = yVar2;
                        i39 = i37;
                        long j116 = j11;
                        abstractC0095l3 = abstractC0095l2;
                        j16 = j12;
                        i40 = i35;
                        j17 = j116;
                        z6 = z4;
                        hVar3 = hVar2;
                        j18 = j15;
                    } else {
                        c0127p.S();
                        if ((i7 & 1) != 0) {
                            if (i41 != 0) {
                                qVar2 = V.n.f3688a;
                            } else {
                                qVar2 = qVar;
                            }
                            if (i11 != 0) {
                                j10 = C0518u.f7299h;
                            } else {
                                j10 = j9;
                            }
                            if (i13 != 0) {
                                j11 = P0.m.f2776c;
                            } else {
                                j11 = j5;
                            }
                            if (i16 != 0) {
                                yVar2 = null;
                            } else {
                                yVar2 = yVar;
                            }
                            if (i19 != 0) {
                                j12 = P0.m.f2776c;
                            } else {
                                j12 = j6;
                            }
                            if (i22 != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = gVar;
                            }
                            j13 = P0.m.f2776c;
                            z4 = true;
                            if (i25 != 0) {
                                i32 = 1;
                            } else {
                                i32 = i4;
                            }
                            if (i29 != 0) {
                                i33 = Log.LOG_LEVEL_OFF;
                            } else {
                                i33 = i5;
                            }
                            if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                                i31 &= -3670017;
                                j14 = (D0.J) c0127p.l(f1115a);
                            } else {
                                j14 = j8;
                            }
                            i34 = i31;
                            i35 = i33;
                            i36 = 1;
                            abstractC0095l2 = null;
                            hVar2 = null;
                            cVar2 = null;
                            i37 = i32;
                            sVar2 = null;
                        } else {
                            if (i41 != 0) {
                                qVar2 = V.n.f3688a;
                            } else {
                                qVar2 = qVar;
                            }
                            if (i11 != 0) {
                                j10 = C0518u.f7299h;
                            } else {
                                j10 = j9;
                            }
                            if (i13 != 0) {
                                j11 = P0.m.f2776c;
                            } else {
                                j11 = j5;
                            }
                            if (i16 != 0) {
                                yVar2 = null;
                            } else {
                                yVar2 = yVar;
                            }
                            if (i19 != 0) {
                                j12 = P0.m.f2776c;
                            } else {
                                j12 = j6;
                            }
                            if (i22 != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = gVar;
                            }
                            j13 = P0.m.f2776c;
                            z4 = true;
                            if (i25 != 0) {
                                i32 = 1;
                            } else {
                                i32 = i4;
                            }
                            if (i29 != 0) {
                                i33 = Log.LOG_LEVEL_OFF;
                            } else {
                                i33 = i5;
                            }
                            if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                                i31 &= -3670017;
                                j14 = (D0.J) c0127p.l(f1115a);
                            } else {
                                j14 = j8;
                            }
                            i34 = i31;
                            i35 = i33;
                            i36 = 1;
                            abstractC0095l2 = null;
                            hVar2 = null;
                            cVar2 = null;
                            i37 = i32;
                            sVar2 = null;
                        }
                        c0127p.r();
                        c0127p.V(-1827892941);
                        j15 = j10;
                        if (j10 != 16) {
                            jC = j15;
                            z5 = false;
                        } else {
                            c0127p.V(-1827892168);
                            jC = j14.c();
                            if (jC == 16) {
                                jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                            }
                            z5 = false;
                            c0127p.q(false);
                        }
                        c0127p.q(z5);
                        if (gVar2 != null) {
                            i38 = gVar2.f2695a;
                        } else {
                            i38 = Integer.MIN_VALUE;
                        }
                        int i410 = i34 << 9;
                        X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i410 & 57344) | (i410 & 458752) | (i410 & 3670016) | (i410 & 29360128), 256);
                        sVar3 = sVar2;
                        gVar3 = gVar2;
                        yVar3 = yVar2;
                        i39 = i37;
                        long j117 = j11;
                        abstractC0095l3 = abstractC0095l2;
                        j16 = j12;
                        i40 = i35;
                        j17 = j117;
                        z6 = z4;
                        hVar3 = hVar2;
                        j18 = j15;
                    }
                    c0133s0U = c0127p.u();
                    if (c0133s0U != null) {
                        c0133s0U.f2101d = new K(str, qVar2, j18, j17, sVar3, yVar3, abstractC0095l3, j16, hVar3, gVar3, j13, i39, z6, i40, i36, cVar2, j14, i7, i8, i9);
                    }
                }
                i28 = i27 | 3456;
                i31 = i28 | 221184;
                if ((i8 & 1572864) != 0) {
                    i31 |= ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0 || !c0127p.g(j8)) ? 524288 : ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                }
                if ((i21 & 306783379) != 306783378) {
                    c0127p.S();
                    if ((i7 & 1) != 0) {
                        if (i41 != 0) {
                            qVar2 = V.n.f3688a;
                        } else {
                            qVar2 = qVar;
                        }
                        if (i11 != 0) {
                            j10 = C0518u.f7299h;
                        } else {
                            j10 = j9;
                        }
                        if (i13 != 0) {
                            j11 = P0.m.f2776c;
                        } else {
                            j11 = j5;
                        }
                        if (i16 != 0) {
                            yVar2 = null;
                        } else {
                            yVar2 = yVar;
                        }
                        if (i19 != 0) {
                            j12 = P0.m.f2776c;
                        } else {
                            j12 = j6;
                        }
                        if (i22 != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = gVar;
                        }
                        j13 = P0.m.f2776c;
                        z4 = true;
                        if (i25 != 0) {
                            i32 = 1;
                        } else {
                            i32 = i4;
                        }
                        if (i29 != 0) {
                            i33 = Log.LOG_LEVEL_OFF;
                        } else {
                            i33 = i5;
                        }
                        if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                            i31 &= -3670017;
                            j14 = (D0.J) c0127p.l(f1115a);
                        } else {
                            j14 = j8;
                        }
                        i34 = i31;
                        i35 = i33;
                        i36 = 1;
                        abstractC0095l2 = null;
                        hVar2 = null;
                        cVar2 = null;
                        i37 = i32;
                        sVar2 = null;
                    } else {
                        if (i41 != 0) {
                            qVar2 = V.n.f3688a;
                        } else {
                            qVar2 = qVar;
                        }
                        if (i11 != 0) {
                            j10 = C0518u.f7299h;
                        } else {
                            j10 = j9;
                        }
                        if (i13 != 0) {
                            j11 = P0.m.f2776c;
                        } else {
                            j11 = j5;
                        }
                        if (i16 != 0) {
                            yVar2 = null;
                        } else {
                            yVar2 = yVar;
                        }
                        if (i19 != 0) {
                            j12 = P0.m.f2776c;
                        } else {
                            j12 = j6;
                        }
                        if (i22 != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = gVar;
                        }
                        j13 = P0.m.f2776c;
                        z4 = true;
                        if (i25 != 0) {
                            i32 = 1;
                        } else {
                            i32 = i4;
                        }
                        if (i29 != 0) {
                            i33 = Log.LOG_LEVEL_OFF;
                        } else {
                            i33 = i5;
                        }
                        if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                            i31 &= -3670017;
                            j14 = (D0.J) c0127p.l(f1115a);
                        } else {
                            j14 = j8;
                        }
                        i34 = i31;
                        i35 = i33;
                        i36 = 1;
                        abstractC0095l2 = null;
                        hVar2 = null;
                        cVar2 = null;
                        i37 = i32;
                        sVar2 = null;
                    }
                    c0127p.r();
                    c0127p.V(-1827892941);
                    j15 = j10;
                    if (j10 != 16) {
                        jC = j15;
                        z5 = false;
                    } else {
                        c0127p.V(-1827892168);
                        jC = j14.c();
                        if (jC == 16) {
                            jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                        }
                        z5 = false;
                        c0127p.q(false);
                    }
                    c0127p.q(z5);
                    if (gVar2 != null) {
                        i38 = gVar2.f2695a;
                    } else {
                        i38 = Integer.MIN_VALUE;
                    }
                    int i411 = i34 << 9;
                    X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i411 & 57344) | (i411 & 458752) | (i411 & 3670016) | (i411 & 29360128), 256);
                    sVar3 = sVar2;
                    gVar3 = gVar2;
                    yVar3 = yVar2;
                    i39 = i37;
                    long j118 = j11;
                    abstractC0095l3 = abstractC0095l2;
                    j16 = j12;
                    i40 = i35;
                    j17 = j118;
                    z6 = z4;
                    hVar3 = hVar2;
                    j18 = j15;
                } else {
                    c0127p.S();
                    if ((i7 & 1) != 0) {
                        if (i41 != 0) {
                            qVar2 = V.n.f3688a;
                        } else {
                            qVar2 = qVar;
                        }
                        if (i11 != 0) {
                            j10 = C0518u.f7299h;
                        } else {
                            j10 = j9;
                        }
                        if (i13 != 0) {
                            j11 = P0.m.f2776c;
                        } else {
                            j11 = j5;
                        }
                        if (i16 != 0) {
                            yVar2 = null;
                        } else {
                            yVar2 = yVar;
                        }
                        if (i19 != 0) {
                            j12 = P0.m.f2776c;
                        } else {
                            j12 = j6;
                        }
                        if (i22 != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = gVar;
                        }
                        j13 = P0.m.f2776c;
                        z4 = true;
                        if (i25 != 0) {
                            i32 = 1;
                        } else {
                            i32 = i4;
                        }
                        if (i29 != 0) {
                            i33 = Log.LOG_LEVEL_OFF;
                        } else {
                            i33 = i5;
                        }
                        if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                            i31 &= -3670017;
                            j14 = (D0.J) c0127p.l(f1115a);
                        } else {
                            j14 = j8;
                        }
                        i34 = i31;
                        i35 = i33;
                        i36 = 1;
                        abstractC0095l2 = null;
                        hVar2 = null;
                        cVar2 = null;
                        i37 = i32;
                        sVar2 = null;
                    } else {
                        if (i41 != 0) {
                            qVar2 = V.n.f3688a;
                        } else {
                            qVar2 = qVar;
                        }
                        if (i11 != 0) {
                            j10 = C0518u.f7299h;
                        } else {
                            j10 = j9;
                        }
                        if (i13 != 0) {
                            j11 = P0.m.f2776c;
                        } else {
                            j11 = j5;
                        }
                        if (i16 != 0) {
                            yVar2 = null;
                        } else {
                            yVar2 = yVar;
                        }
                        if (i19 != 0) {
                            j12 = P0.m.f2776c;
                        } else {
                            j12 = j6;
                        }
                        if (i22 != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = gVar;
                        }
                        j13 = P0.m.f2776c;
                        z4 = true;
                        if (i25 != 0) {
                            i32 = 1;
                        } else {
                            i32 = i4;
                        }
                        if (i29 != 0) {
                            i33 = Log.LOG_LEVEL_OFF;
                        } else {
                            i33 = i5;
                        }
                        if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                            i31 &= -3670017;
                            j14 = (D0.J) c0127p.l(f1115a);
                        } else {
                            j14 = j8;
                        }
                        i34 = i31;
                        i35 = i33;
                        i36 = 1;
                        abstractC0095l2 = null;
                        hVar2 = null;
                        cVar2 = null;
                        i37 = i32;
                        sVar2 = null;
                    }
                    c0127p.r();
                    c0127p.V(-1827892941);
                    j15 = j10;
                    if (j10 != 16) {
                        jC = j15;
                        z5 = false;
                    } else {
                        c0127p.V(-1827892168);
                        jC = j14.c();
                        if (jC == 16) {
                            jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                        }
                        z5 = false;
                        c0127p.q(false);
                    }
                    c0127p.q(z5);
                    if (gVar2 != null) {
                        i38 = gVar2.f2695a;
                    } else {
                        i38 = Integer.MIN_VALUE;
                    }
                    int i412 = i34 << 9;
                    X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i412 & 57344) | (i412 & 458752) | (i412 & 3670016) | (i412 & 29360128), 256);
                    sVar3 = sVar2;
                    gVar3 = gVar2;
                    yVar3 = yVar2;
                    i39 = i37;
                    long j119 = j11;
                    abstractC0095l3 = abstractC0095l2;
                    j16 = j12;
                    i40 = i35;
                    j17 = j119;
                    z6 = z4;
                    hVar3 = hVar2;
                    j18 = j15;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new K(str, qVar2, j18, j17, sVar3, yVar3, abstractC0095l3, j16, hVar3, gVar3, j13, i39, z6, i40, i36, cVar2, j14, i7, i8, i9);
                }
            }
            i15 = i10 | 221184;
            i18 = i15 | 1572864;
            i19 = i9 & 128;
            if (i19 != 0) {
                i18 = i15 | 14155776;
            } else if ((12582912 & i7) == 0) {
                if (c0127p.f(j6)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i18 |= i20;
            }
            i21 = i18 | 100663296;
            i22 = i9 & 512;
            if (i22 != 0) {
                i21 = i18 | 905969664;
            } else if ((i7 & 805306368) == 0) {
                if (c0127p.g(gVar)) {
                    i23 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                } else {
                    i23 = 268435456;
                }
                i21 |= i23;
            }
            i24 = i8 | 6;
            i25 = i9 & 2048;
            if (i25 != 0) {
                i24 = i8 | 54;
            } else if ((i8 & 48) == 0) {
                if (c0127p.e(i4)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i24 |= i26;
            }
            i27 = i24;
            i28 = i27 | RendererCapabilities.DECODER_SUPPORT_MASK;
            i29 = i9 & 8192;
            if (i29 != 0) {
                if ((i8 & 3072) == 0) {
                    if (c0127p.e(i5)) {
                        i30 = 2048;
                    } else {
                        i30 = 1024;
                    }
                    i28 |= i30;
                }
                i31 = i28 | 221184;
                if ((i8 & 1572864) != 0) {
                    i31 |= ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0 || !c0127p.g(j8)) ? 524288 : ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                }
                if ((i21 & 306783379) != 306783378) {
                    c0127p.S();
                    if ((i7 & 1) != 0) {
                        if (i41 != 0) {
                            qVar2 = V.n.f3688a;
                        } else {
                            qVar2 = qVar;
                        }
                        if (i11 != 0) {
                            j10 = C0518u.f7299h;
                        } else {
                            j10 = j9;
                        }
                        if (i13 != 0) {
                            j11 = P0.m.f2776c;
                        } else {
                            j11 = j5;
                        }
                        if (i16 != 0) {
                            yVar2 = null;
                        } else {
                            yVar2 = yVar;
                        }
                        if (i19 != 0) {
                            j12 = P0.m.f2776c;
                        } else {
                            j12 = j6;
                        }
                        if (i22 != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = gVar;
                        }
                        j13 = P0.m.f2776c;
                        z4 = true;
                        if (i25 != 0) {
                            i32 = 1;
                        } else {
                            i32 = i4;
                        }
                        if (i29 != 0) {
                            i33 = Log.LOG_LEVEL_OFF;
                        } else {
                            i33 = i5;
                        }
                        if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                            i31 &= -3670017;
                            j14 = (D0.J) c0127p.l(f1115a);
                        } else {
                            j14 = j8;
                        }
                        i34 = i31;
                        i35 = i33;
                        i36 = 1;
                        abstractC0095l2 = null;
                        hVar2 = null;
                        cVar2 = null;
                        i37 = i32;
                        sVar2 = null;
                    } else {
                        if (i41 != 0) {
                            qVar2 = V.n.f3688a;
                        } else {
                            qVar2 = qVar;
                        }
                        if (i11 != 0) {
                            j10 = C0518u.f7299h;
                        } else {
                            j10 = j9;
                        }
                        if (i13 != 0) {
                            j11 = P0.m.f2776c;
                        } else {
                            j11 = j5;
                        }
                        if (i16 != 0) {
                            yVar2 = null;
                        } else {
                            yVar2 = yVar;
                        }
                        if (i19 != 0) {
                            j12 = P0.m.f2776c;
                        } else {
                            j12 = j6;
                        }
                        if (i22 != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = gVar;
                        }
                        j13 = P0.m.f2776c;
                        z4 = true;
                        if (i25 != 0) {
                            i32 = 1;
                        } else {
                            i32 = i4;
                        }
                        if (i29 != 0) {
                            i33 = Log.LOG_LEVEL_OFF;
                        } else {
                            i33 = i5;
                        }
                        if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                            i31 &= -3670017;
                            j14 = (D0.J) c0127p.l(f1115a);
                        } else {
                            j14 = j8;
                        }
                        i34 = i31;
                        i35 = i33;
                        i36 = 1;
                        abstractC0095l2 = null;
                        hVar2 = null;
                        cVar2 = null;
                        i37 = i32;
                        sVar2 = null;
                    }
                    c0127p.r();
                    c0127p.V(-1827892941);
                    j15 = j10;
                    if (j10 != 16) {
                        jC = j15;
                        z5 = false;
                    } else {
                        c0127p.V(-1827892168);
                        jC = j14.c();
                        if (jC == 16) {
                            jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                        }
                        z5 = false;
                        c0127p.q(false);
                    }
                    c0127p.q(z5);
                    if (gVar2 != null) {
                        i38 = gVar2.f2695a;
                    } else {
                        i38 = Integer.MIN_VALUE;
                    }
                    int i413 = i34 << 9;
                    X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i413 & 57344) | (i413 & 458752) | (i413 & 3670016) | (i413 & 29360128), 256);
                    sVar3 = sVar2;
                    gVar3 = gVar2;
                    yVar3 = yVar2;
                    i39 = i37;
                    long j1110 = j11;
                    abstractC0095l3 = abstractC0095l2;
                    j16 = j12;
                    i40 = i35;
                    j17 = j1110;
                    z6 = z4;
                    hVar3 = hVar2;
                    j18 = j15;
                } else {
                    c0127p.S();
                    if ((i7 & 1) != 0) {
                        if (i41 != 0) {
                            qVar2 = V.n.f3688a;
                        } else {
                            qVar2 = qVar;
                        }
                        if (i11 != 0) {
                            j10 = C0518u.f7299h;
                        } else {
                            j10 = j9;
                        }
                        if (i13 != 0) {
                            j11 = P0.m.f2776c;
                        } else {
                            j11 = j5;
                        }
                        if (i16 != 0) {
                            yVar2 = null;
                        } else {
                            yVar2 = yVar;
                        }
                        if (i19 != 0) {
                            j12 = P0.m.f2776c;
                        } else {
                            j12 = j6;
                        }
                        if (i22 != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = gVar;
                        }
                        j13 = P0.m.f2776c;
                        z4 = true;
                        if (i25 != 0) {
                            i32 = 1;
                        } else {
                            i32 = i4;
                        }
                        if (i29 != 0) {
                            i33 = Log.LOG_LEVEL_OFF;
                        } else {
                            i33 = i5;
                        }
                        if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                            i31 &= -3670017;
                            j14 = (D0.J) c0127p.l(f1115a);
                        } else {
                            j14 = j8;
                        }
                        i34 = i31;
                        i35 = i33;
                        i36 = 1;
                        abstractC0095l2 = null;
                        hVar2 = null;
                        cVar2 = null;
                        i37 = i32;
                        sVar2 = null;
                    } else {
                        if (i41 != 0) {
                            qVar2 = V.n.f3688a;
                        } else {
                            qVar2 = qVar;
                        }
                        if (i11 != 0) {
                            j10 = C0518u.f7299h;
                        } else {
                            j10 = j9;
                        }
                        if (i13 != 0) {
                            j11 = P0.m.f2776c;
                        } else {
                            j11 = j5;
                        }
                        if (i16 != 0) {
                            yVar2 = null;
                        } else {
                            yVar2 = yVar;
                        }
                        if (i19 != 0) {
                            j12 = P0.m.f2776c;
                        } else {
                            j12 = j6;
                        }
                        if (i22 != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = gVar;
                        }
                        j13 = P0.m.f2776c;
                        z4 = true;
                        if (i25 != 0) {
                            i32 = 1;
                        } else {
                            i32 = i4;
                        }
                        if (i29 != 0) {
                            i33 = Log.LOG_LEVEL_OFF;
                        } else {
                            i33 = i5;
                        }
                        if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                            i31 &= -3670017;
                            j14 = (D0.J) c0127p.l(f1115a);
                        } else {
                            j14 = j8;
                        }
                        i34 = i31;
                        i35 = i33;
                        i36 = 1;
                        abstractC0095l2 = null;
                        hVar2 = null;
                        cVar2 = null;
                        i37 = i32;
                        sVar2 = null;
                    }
                    c0127p.r();
                    c0127p.V(-1827892941);
                    j15 = j10;
                    if (j10 != 16) {
                        jC = j15;
                        z5 = false;
                    } else {
                        c0127p.V(-1827892168);
                        jC = j14.c();
                        if (jC == 16) {
                            jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                        }
                        z5 = false;
                        c0127p.q(false);
                    }
                    c0127p.q(z5);
                    if (gVar2 != null) {
                        i38 = gVar2.f2695a;
                    } else {
                        i38 = Integer.MIN_VALUE;
                    }
                    int i414 = i34 << 9;
                    X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i414 & 57344) | (i414 & 458752) | (i414 & 3670016) | (i414 & 29360128), 256);
                    sVar3 = sVar2;
                    gVar3 = gVar2;
                    yVar3 = yVar2;
                    i39 = i37;
                    long j1111 = j11;
                    abstractC0095l3 = abstractC0095l2;
                    j16 = j12;
                    i40 = i35;
                    j17 = j1111;
                    z6 = z4;
                    hVar3 = hVar2;
                    j18 = j15;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new K(str, qVar2, j18, j17, sVar3, yVar3, abstractC0095l3, j16, hVar3, gVar3, j13, i39, z6, i40, i36, cVar2, j14, i7, i8, i9);
                }
            }
            i28 = i27 | 3456;
            i31 = i28 | 221184;
            if ((i8 & 1572864) != 0) {
                i31 |= ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0 || !c0127p.g(j8)) ? 524288 : ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            }
            if ((i21 & 306783379) != 306783378) {
                c0127p.S();
                if ((i7 & 1) != 0) {
                    if (i41 != 0) {
                        qVar2 = V.n.f3688a;
                    } else {
                        qVar2 = qVar;
                    }
                    if (i11 != 0) {
                        j10 = C0518u.f7299h;
                    } else {
                        j10 = j9;
                    }
                    if (i13 != 0) {
                        j11 = P0.m.f2776c;
                    } else {
                        j11 = j5;
                    }
                    if (i16 != 0) {
                        yVar2 = null;
                    } else {
                        yVar2 = yVar;
                    }
                    if (i19 != 0) {
                        j12 = P0.m.f2776c;
                    } else {
                        j12 = j6;
                    }
                    if (i22 != 0) {
                        gVar2 = null;
                    } else {
                        gVar2 = gVar;
                    }
                    j13 = P0.m.f2776c;
                    z4 = true;
                    if (i25 != 0) {
                        i32 = 1;
                    } else {
                        i32 = i4;
                    }
                    if (i29 != 0) {
                        i33 = Log.LOG_LEVEL_OFF;
                    } else {
                        i33 = i5;
                    }
                    if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                        i31 &= -3670017;
                        j14 = (D0.J) c0127p.l(f1115a);
                    } else {
                        j14 = j8;
                    }
                    i34 = i31;
                    i35 = i33;
                    i36 = 1;
                    abstractC0095l2 = null;
                    hVar2 = null;
                    cVar2 = null;
                    i37 = i32;
                    sVar2 = null;
                } else {
                    if (i41 != 0) {
                        qVar2 = V.n.f3688a;
                    } else {
                        qVar2 = qVar;
                    }
                    if (i11 != 0) {
                        j10 = C0518u.f7299h;
                    } else {
                        j10 = j9;
                    }
                    if (i13 != 0) {
                        j11 = P0.m.f2776c;
                    } else {
                        j11 = j5;
                    }
                    if (i16 != 0) {
                        yVar2 = null;
                    } else {
                        yVar2 = yVar;
                    }
                    if (i19 != 0) {
                        j12 = P0.m.f2776c;
                    } else {
                        j12 = j6;
                    }
                    if (i22 != 0) {
                        gVar2 = null;
                    } else {
                        gVar2 = gVar;
                    }
                    j13 = P0.m.f2776c;
                    z4 = true;
                    if (i25 != 0) {
                        i32 = 1;
                    } else {
                        i32 = i4;
                    }
                    if (i29 != 0) {
                        i33 = Log.LOG_LEVEL_OFF;
                    } else {
                        i33 = i5;
                    }
                    if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                        i31 &= -3670017;
                        j14 = (D0.J) c0127p.l(f1115a);
                    } else {
                        j14 = j8;
                    }
                    i34 = i31;
                    i35 = i33;
                    i36 = 1;
                    abstractC0095l2 = null;
                    hVar2 = null;
                    cVar2 = null;
                    i37 = i32;
                    sVar2 = null;
                }
                c0127p.r();
                c0127p.V(-1827892941);
                j15 = j10;
                if (j10 != 16) {
                    jC = j15;
                    z5 = false;
                } else {
                    c0127p.V(-1827892168);
                    jC = j14.c();
                    if (jC == 16) {
                        jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                    }
                    z5 = false;
                    c0127p.q(false);
                }
                c0127p.q(z5);
                if (gVar2 != null) {
                    i38 = gVar2.f2695a;
                } else {
                    i38 = Integer.MIN_VALUE;
                }
                int i415 = i34 << 9;
                X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i415 & 57344) | (i415 & 458752) | (i415 & 3670016) | (i415 & 29360128), 256);
                sVar3 = sVar2;
                gVar3 = gVar2;
                yVar3 = yVar2;
                i39 = i37;
                long j1112 = j11;
                abstractC0095l3 = abstractC0095l2;
                j16 = j12;
                i40 = i35;
                j17 = j1112;
                z6 = z4;
                hVar3 = hVar2;
                j18 = j15;
            } else {
                c0127p.S();
                if ((i7 & 1) != 0) {
                    if (i41 != 0) {
                        qVar2 = V.n.f3688a;
                    } else {
                        qVar2 = qVar;
                    }
                    if (i11 != 0) {
                        j10 = C0518u.f7299h;
                    } else {
                        j10 = j9;
                    }
                    if (i13 != 0) {
                        j11 = P0.m.f2776c;
                    } else {
                        j11 = j5;
                    }
                    if (i16 != 0) {
                        yVar2 = null;
                    } else {
                        yVar2 = yVar;
                    }
                    if (i19 != 0) {
                        j12 = P0.m.f2776c;
                    } else {
                        j12 = j6;
                    }
                    if (i22 != 0) {
                        gVar2 = null;
                    } else {
                        gVar2 = gVar;
                    }
                    j13 = P0.m.f2776c;
                    z4 = true;
                    if (i25 != 0) {
                        i32 = 1;
                    } else {
                        i32 = i4;
                    }
                    if (i29 != 0) {
                        i33 = Log.LOG_LEVEL_OFF;
                    } else {
                        i33 = i5;
                    }
                    if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                        i31 &= -3670017;
                        j14 = (D0.J) c0127p.l(f1115a);
                    } else {
                        j14 = j8;
                    }
                    i34 = i31;
                    i35 = i33;
                    i36 = 1;
                    abstractC0095l2 = null;
                    hVar2 = null;
                    cVar2 = null;
                    i37 = i32;
                    sVar2 = null;
                } else {
                    if (i41 != 0) {
                        qVar2 = V.n.f3688a;
                    } else {
                        qVar2 = qVar;
                    }
                    if (i11 != 0) {
                        j10 = C0518u.f7299h;
                    } else {
                        j10 = j9;
                    }
                    if (i13 != 0) {
                        j11 = P0.m.f2776c;
                    } else {
                        j11 = j5;
                    }
                    if (i16 != 0) {
                        yVar2 = null;
                    } else {
                        yVar2 = yVar;
                    }
                    if (i19 != 0) {
                        j12 = P0.m.f2776c;
                    } else {
                        j12 = j6;
                    }
                    if (i22 != 0) {
                        gVar2 = null;
                    } else {
                        gVar2 = gVar;
                    }
                    j13 = P0.m.f2776c;
                    z4 = true;
                    if (i25 != 0) {
                        i32 = 1;
                    } else {
                        i32 = i4;
                    }
                    if (i29 != 0) {
                        i33 = Log.LOG_LEVEL_OFF;
                    } else {
                        i33 = i5;
                    }
                    if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                        i31 &= -3670017;
                        j14 = (D0.J) c0127p.l(f1115a);
                    } else {
                        j14 = j8;
                    }
                    i34 = i31;
                    i35 = i33;
                    i36 = 1;
                    abstractC0095l2 = null;
                    hVar2 = null;
                    cVar2 = null;
                    i37 = i32;
                    sVar2 = null;
                }
                c0127p.r();
                c0127p.V(-1827892941);
                j15 = j10;
                if (j10 != 16) {
                    jC = j15;
                    z5 = false;
                } else {
                    c0127p.V(-1827892168);
                    jC = j14.c();
                    if (jC == 16) {
                        jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                    }
                    z5 = false;
                    c0127p.q(false);
                }
                c0127p.q(z5);
                if (gVar2 != null) {
                    i38 = gVar2.f2695a;
                } else {
                    i38 = Integer.MIN_VALUE;
                }
                int i416 = i34 << 9;
                X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i416 & 57344) | (i416 & 458752) | (i416 & 3670016) | (i416 & 29360128), 256);
                sVar3 = sVar2;
                gVar3 = gVar2;
                yVar3 = yVar2;
                i39 = i37;
                long j1113 = j11;
                abstractC0095l3 = abstractC0095l2;
                j16 = j12;
                i40 = i35;
                j17 = j1113;
                z6 = z4;
                hVar3 = hVar2;
                j18 = j15;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new K(str, qVar2, j18, j17, sVar3, yVar3, abstractC0095l3, j16, hVar3, gVar3, j13, i39, z6, i40, i36, cVar2, j14, i7, i8, i9);
            }
        }
        i10 |= 48;
        i11 = i9 & 4;
        if (i11 != 0) {
            if ((i7 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                j9 = j4;
                if (c0127p.f(j9)) {
                    i12 = 256;
                } else {
                    i12 = 128;
                }
                i10 |= i12;
            }
            i13 = i9 & 8;
            if (i13 != 0) {
                i10 |= 3072;
            } else if ((i7 & 3072) == 0) {
                if (c0127p.f(j5)) {
                    i14 = 2048;
                } else {
                    i14 = 1024;
                }
                i10 |= i14;
            }
            i15 = i10 | 24576;
            i16 = i9 & 32;
            if (i16 != 0) {
                if ((196608 & i7) == 0) {
                    if (c0127p.g(yVar)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i15 |= i17;
                }
                i18 = i15 | 1572864;
                i19 = i9 & 128;
                if (i19 != 0) {
                    i18 = i15 | 14155776;
                } else if ((12582912 & i7) == 0) {
                    if (c0127p.f(j6)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i18 |= i20;
                }
                i21 = i18 | 100663296;
                i22 = i9 & 512;
                if (i22 != 0) {
                    i21 = i18 | 905969664;
                } else if ((i7 & 805306368) == 0) {
                    if (c0127p.g(gVar)) {
                        i23 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                    } else {
                        i23 = 268435456;
                    }
                    i21 |= i23;
                }
                i24 = i8 | 6;
                i25 = i9 & 2048;
                if (i25 != 0) {
                    i24 = i8 | 54;
                } else if ((i8 & 48) == 0) {
                    if (c0127p.e(i4)) {
                        i26 = 32;
                    } else {
                        i26 = 16;
                    }
                    i24 |= i26;
                }
                i27 = i24;
                i28 = i27 | RendererCapabilities.DECODER_SUPPORT_MASK;
                i29 = i9 & 8192;
                if (i29 != 0) {
                    if ((i8 & 3072) == 0) {
                        if (c0127p.e(i5)) {
                            i30 = 2048;
                        } else {
                            i30 = 1024;
                        }
                        i28 |= i30;
                    }
                    i31 = i28 | 221184;
                    if ((i8 & 1572864) != 0) {
                        i31 |= ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0 || !c0127p.g(j8)) ? 524288 : ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    }
                    if ((i21 & 306783379) != 306783378) {
                        c0127p.S();
                        if ((i7 & 1) != 0) {
                            if (i41 != 0) {
                                qVar2 = V.n.f3688a;
                            } else {
                                qVar2 = qVar;
                            }
                            if (i11 != 0) {
                                j10 = C0518u.f7299h;
                            } else {
                                j10 = j9;
                            }
                            if (i13 != 0) {
                                j11 = P0.m.f2776c;
                            } else {
                                j11 = j5;
                            }
                            if (i16 != 0) {
                                yVar2 = null;
                            } else {
                                yVar2 = yVar;
                            }
                            if (i19 != 0) {
                                j12 = P0.m.f2776c;
                            } else {
                                j12 = j6;
                            }
                            if (i22 != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = gVar;
                            }
                            j13 = P0.m.f2776c;
                            z4 = true;
                            if (i25 != 0) {
                                i32 = 1;
                            } else {
                                i32 = i4;
                            }
                            if (i29 != 0) {
                                i33 = Log.LOG_LEVEL_OFF;
                            } else {
                                i33 = i5;
                            }
                            if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                                i31 &= -3670017;
                                j14 = (D0.J) c0127p.l(f1115a);
                            } else {
                                j14 = j8;
                            }
                            i34 = i31;
                            i35 = i33;
                            i36 = 1;
                            abstractC0095l2 = null;
                            hVar2 = null;
                            cVar2 = null;
                            i37 = i32;
                            sVar2 = null;
                        } else {
                            if (i41 != 0) {
                                qVar2 = V.n.f3688a;
                            } else {
                                qVar2 = qVar;
                            }
                            if (i11 != 0) {
                                j10 = C0518u.f7299h;
                            } else {
                                j10 = j9;
                            }
                            if (i13 != 0) {
                                j11 = P0.m.f2776c;
                            } else {
                                j11 = j5;
                            }
                            if (i16 != 0) {
                                yVar2 = null;
                            } else {
                                yVar2 = yVar;
                            }
                            if (i19 != 0) {
                                j12 = P0.m.f2776c;
                            } else {
                                j12 = j6;
                            }
                            if (i22 != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = gVar;
                            }
                            j13 = P0.m.f2776c;
                            z4 = true;
                            if (i25 != 0) {
                                i32 = 1;
                            } else {
                                i32 = i4;
                            }
                            if (i29 != 0) {
                                i33 = Log.LOG_LEVEL_OFF;
                            } else {
                                i33 = i5;
                            }
                            if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                                i31 &= -3670017;
                                j14 = (D0.J) c0127p.l(f1115a);
                            } else {
                                j14 = j8;
                            }
                            i34 = i31;
                            i35 = i33;
                            i36 = 1;
                            abstractC0095l2 = null;
                            hVar2 = null;
                            cVar2 = null;
                            i37 = i32;
                            sVar2 = null;
                        }
                        c0127p.r();
                        c0127p.V(-1827892941);
                        j15 = j10;
                        if (j10 != 16) {
                            jC = j15;
                            z5 = false;
                        } else {
                            c0127p.V(-1827892168);
                            jC = j14.c();
                            if (jC == 16) {
                                jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                            }
                            z5 = false;
                            c0127p.q(false);
                        }
                        c0127p.q(z5);
                        if (gVar2 != null) {
                            i38 = gVar2.f2695a;
                        } else {
                            i38 = Integer.MIN_VALUE;
                        }
                        int i417 = i34 << 9;
                        X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i417 & 57344) | (i417 & 458752) | (i417 & 3670016) | (i417 & 29360128), 256);
                        sVar3 = sVar2;
                        gVar3 = gVar2;
                        yVar3 = yVar2;
                        i39 = i37;
                        long j1114 = j11;
                        abstractC0095l3 = abstractC0095l2;
                        j16 = j12;
                        i40 = i35;
                        j17 = j1114;
                        z6 = z4;
                        hVar3 = hVar2;
                        j18 = j15;
                    } else {
                        c0127p.S();
                        if ((i7 & 1) != 0) {
                            if (i41 != 0) {
                                qVar2 = V.n.f3688a;
                            } else {
                                qVar2 = qVar;
                            }
                            if (i11 != 0) {
                                j10 = C0518u.f7299h;
                            } else {
                                j10 = j9;
                            }
                            if (i13 != 0) {
                                j11 = P0.m.f2776c;
                            } else {
                                j11 = j5;
                            }
                            if (i16 != 0) {
                                yVar2 = null;
                            } else {
                                yVar2 = yVar;
                            }
                            if (i19 != 0) {
                                j12 = P0.m.f2776c;
                            } else {
                                j12 = j6;
                            }
                            if (i22 != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = gVar;
                            }
                            j13 = P0.m.f2776c;
                            z4 = true;
                            if (i25 != 0) {
                                i32 = 1;
                            } else {
                                i32 = i4;
                            }
                            if (i29 != 0) {
                                i33 = Log.LOG_LEVEL_OFF;
                            } else {
                                i33 = i5;
                            }
                            if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                                i31 &= -3670017;
                                j14 = (D0.J) c0127p.l(f1115a);
                            } else {
                                j14 = j8;
                            }
                            i34 = i31;
                            i35 = i33;
                            i36 = 1;
                            abstractC0095l2 = null;
                            hVar2 = null;
                            cVar2 = null;
                            i37 = i32;
                            sVar2 = null;
                        } else {
                            if (i41 != 0) {
                                qVar2 = V.n.f3688a;
                            } else {
                                qVar2 = qVar;
                            }
                            if (i11 != 0) {
                                j10 = C0518u.f7299h;
                            } else {
                                j10 = j9;
                            }
                            if (i13 != 0) {
                                j11 = P0.m.f2776c;
                            } else {
                                j11 = j5;
                            }
                            if (i16 != 0) {
                                yVar2 = null;
                            } else {
                                yVar2 = yVar;
                            }
                            if (i19 != 0) {
                                j12 = P0.m.f2776c;
                            } else {
                                j12 = j6;
                            }
                            if (i22 != 0) {
                                gVar2 = null;
                            } else {
                                gVar2 = gVar;
                            }
                            j13 = P0.m.f2776c;
                            z4 = true;
                            if (i25 != 0) {
                                i32 = 1;
                            } else {
                                i32 = i4;
                            }
                            if (i29 != 0) {
                                i33 = Log.LOG_LEVEL_OFF;
                            } else {
                                i33 = i5;
                            }
                            if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                                i31 &= -3670017;
                                j14 = (D0.J) c0127p.l(f1115a);
                            } else {
                                j14 = j8;
                            }
                            i34 = i31;
                            i35 = i33;
                            i36 = 1;
                            abstractC0095l2 = null;
                            hVar2 = null;
                            cVar2 = null;
                            i37 = i32;
                            sVar2 = null;
                        }
                        c0127p.r();
                        c0127p.V(-1827892941);
                        j15 = j10;
                        if (j10 != 16) {
                            jC = j15;
                            z5 = false;
                        } else {
                            c0127p.V(-1827892168);
                            jC = j14.c();
                            if (jC == 16) {
                                jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                            }
                            z5 = false;
                            c0127p.q(false);
                        }
                        c0127p.q(z5);
                        if (gVar2 != null) {
                            i38 = gVar2.f2695a;
                        } else {
                            i38 = Integer.MIN_VALUE;
                        }
                        int i418 = i34 << 9;
                        X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i418 & 57344) | (i418 & 458752) | (i418 & 3670016) | (i418 & 29360128), 256);
                        sVar3 = sVar2;
                        gVar3 = gVar2;
                        yVar3 = yVar2;
                        i39 = i37;
                        long j1115 = j11;
                        abstractC0095l3 = abstractC0095l2;
                        j16 = j12;
                        i40 = i35;
                        j17 = j1115;
                        z6 = z4;
                        hVar3 = hVar2;
                        j18 = j15;
                    }
                    c0133s0U = c0127p.u();
                    if (c0133s0U != null) {
                        c0133s0U.f2101d = new K(str, qVar2, j18, j17, sVar3, yVar3, abstractC0095l3, j16, hVar3, gVar3, j13, i39, z6, i40, i36, cVar2, j14, i7, i8, i9);
                    }
                }
                i28 = i27 | 3456;
                i31 = i28 | 221184;
                if ((i8 & 1572864) != 0) {
                    i31 |= ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0 || !c0127p.g(j8)) ? 524288 : ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                }
                if ((i21 & 306783379) != 306783378) {
                    c0127p.S();
                    if ((i7 & 1) != 0) {
                        if (i41 != 0) {
                            qVar2 = V.n.f3688a;
                        } else {
                            qVar2 = qVar;
                        }
                        if (i11 != 0) {
                            j10 = C0518u.f7299h;
                        } else {
                            j10 = j9;
                        }
                        if (i13 != 0) {
                            j11 = P0.m.f2776c;
                        } else {
                            j11 = j5;
                        }
                        if (i16 != 0) {
                            yVar2 = null;
                        } else {
                            yVar2 = yVar;
                        }
                        if (i19 != 0) {
                            j12 = P0.m.f2776c;
                        } else {
                            j12 = j6;
                        }
                        if (i22 != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = gVar;
                        }
                        j13 = P0.m.f2776c;
                        z4 = true;
                        if (i25 != 0) {
                            i32 = 1;
                        } else {
                            i32 = i4;
                        }
                        if (i29 != 0) {
                            i33 = Log.LOG_LEVEL_OFF;
                        } else {
                            i33 = i5;
                        }
                        if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                            i31 &= -3670017;
                            j14 = (D0.J) c0127p.l(f1115a);
                        } else {
                            j14 = j8;
                        }
                        i34 = i31;
                        i35 = i33;
                        i36 = 1;
                        abstractC0095l2 = null;
                        hVar2 = null;
                        cVar2 = null;
                        i37 = i32;
                        sVar2 = null;
                    } else {
                        if (i41 != 0) {
                            qVar2 = V.n.f3688a;
                        } else {
                            qVar2 = qVar;
                        }
                        if (i11 != 0) {
                            j10 = C0518u.f7299h;
                        } else {
                            j10 = j9;
                        }
                        if (i13 != 0) {
                            j11 = P0.m.f2776c;
                        } else {
                            j11 = j5;
                        }
                        if (i16 != 0) {
                            yVar2 = null;
                        } else {
                            yVar2 = yVar;
                        }
                        if (i19 != 0) {
                            j12 = P0.m.f2776c;
                        } else {
                            j12 = j6;
                        }
                        if (i22 != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = gVar;
                        }
                        j13 = P0.m.f2776c;
                        z4 = true;
                        if (i25 != 0) {
                            i32 = 1;
                        } else {
                            i32 = i4;
                        }
                        if (i29 != 0) {
                            i33 = Log.LOG_LEVEL_OFF;
                        } else {
                            i33 = i5;
                        }
                        if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                            i31 &= -3670017;
                            j14 = (D0.J) c0127p.l(f1115a);
                        } else {
                            j14 = j8;
                        }
                        i34 = i31;
                        i35 = i33;
                        i36 = 1;
                        abstractC0095l2 = null;
                        hVar2 = null;
                        cVar2 = null;
                        i37 = i32;
                        sVar2 = null;
                    }
                    c0127p.r();
                    c0127p.V(-1827892941);
                    j15 = j10;
                    if (j10 != 16) {
                        jC = j15;
                        z5 = false;
                    } else {
                        c0127p.V(-1827892168);
                        jC = j14.c();
                        if (jC == 16) {
                            jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                        }
                        z5 = false;
                        c0127p.q(false);
                    }
                    c0127p.q(z5);
                    if (gVar2 != null) {
                        i38 = gVar2.f2695a;
                    } else {
                        i38 = Integer.MIN_VALUE;
                    }
                    int i419 = i34 << 9;
                    X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i419 & 57344) | (i419 & 458752) | (i419 & 3670016) | (i419 & 29360128), 256);
                    sVar3 = sVar2;
                    gVar3 = gVar2;
                    yVar3 = yVar2;
                    i39 = i37;
                    long j1116 = j11;
                    abstractC0095l3 = abstractC0095l2;
                    j16 = j12;
                    i40 = i35;
                    j17 = j1116;
                    z6 = z4;
                    hVar3 = hVar2;
                    j18 = j15;
                } else {
                    c0127p.S();
                    if ((i7 & 1) != 0) {
                        if (i41 != 0) {
                            qVar2 = V.n.f3688a;
                        } else {
                            qVar2 = qVar;
                        }
                        if (i11 != 0) {
                            j10 = C0518u.f7299h;
                        } else {
                            j10 = j9;
                        }
                        if (i13 != 0) {
                            j11 = P0.m.f2776c;
                        } else {
                            j11 = j5;
                        }
                        if (i16 != 0) {
                            yVar2 = null;
                        } else {
                            yVar2 = yVar;
                        }
                        if (i19 != 0) {
                            j12 = P0.m.f2776c;
                        } else {
                            j12 = j6;
                        }
                        if (i22 != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = gVar;
                        }
                        j13 = P0.m.f2776c;
                        z4 = true;
                        if (i25 != 0) {
                            i32 = 1;
                        } else {
                            i32 = i4;
                        }
                        if (i29 != 0) {
                            i33 = Log.LOG_LEVEL_OFF;
                        } else {
                            i33 = i5;
                        }
                        if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                            i31 &= -3670017;
                            j14 = (D0.J) c0127p.l(f1115a);
                        } else {
                            j14 = j8;
                        }
                        i34 = i31;
                        i35 = i33;
                        i36 = 1;
                        abstractC0095l2 = null;
                        hVar2 = null;
                        cVar2 = null;
                        i37 = i32;
                        sVar2 = null;
                    } else {
                        if (i41 != 0) {
                            qVar2 = V.n.f3688a;
                        } else {
                            qVar2 = qVar;
                        }
                        if (i11 != 0) {
                            j10 = C0518u.f7299h;
                        } else {
                            j10 = j9;
                        }
                        if (i13 != 0) {
                            j11 = P0.m.f2776c;
                        } else {
                            j11 = j5;
                        }
                        if (i16 != 0) {
                            yVar2 = null;
                        } else {
                            yVar2 = yVar;
                        }
                        if (i19 != 0) {
                            j12 = P0.m.f2776c;
                        } else {
                            j12 = j6;
                        }
                        if (i22 != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = gVar;
                        }
                        j13 = P0.m.f2776c;
                        z4 = true;
                        if (i25 != 0) {
                            i32 = 1;
                        } else {
                            i32 = i4;
                        }
                        if (i29 != 0) {
                            i33 = Log.LOG_LEVEL_OFF;
                        } else {
                            i33 = i5;
                        }
                        if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                            i31 &= -3670017;
                            j14 = (D0.J) c0127p.l(f1115a);
                        } else {
                            j14 = j8;
                        }
                        i34 = i31;
                        i35 = i33;
                        i36 = 1;
                        abstractC0095l2 = null;
                        hVar2 = null;
                        cVar2 = null;
                        i37 = i32;
                        sVar2 = null;
                    }
                    c0127p.r();
                    c0127p.V(-1827892941);
                    j15 = j10;
                    if (j10 != 16) {
                        jC = j15;
                        z5 = false;
                    } else {
                        c0127p.V(-1827892168);
                        jC = j14.c();
                        if (jC == 16) {
                            jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                        }
                        z5 = false;
                        c0127p.q(false);
                    }
                    c0127p.q(z5);
                    if (gVar2 != null) {
                        i38 = gVar2.f2695a;
                    } else {
                        i38 = Integer.MIN_VALUE;
                    }
                    int i4110 = i34 << 9;
                    X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i4110 & 57344) | (i4110 & 458752) | (i4110 & 3670016) | (i4110 & 29360128), 256);
                    sVar3 = sVar2;
                    gVar3 = gVar2;
                    yVar3 = yVar2;
                    i39 = i37;
                    long j1117 = j11;
                    abstractC0095l3 = abstractC0095l2;
                    j16 = j12;
                    i40 = i35;
                    j17 = j1117;
                    z6 = z4;
                    hVar3 = hVar2;
                    j18 = j15;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new K(str, qVar2, j18, j17, sVar3, yVar3, abstractC0095l3, j16, hVar3, gVar3, j13, i39, z6, i40, i36, cVar2, j14, i7, i8, i9);
                }
            }
            i15 = i10 | 221184;
            i18 = i15 | 1572864;
            i19 = i9 & 128;
            if (i19 != 0) {
                i18 = i15 | 14155776;
            } else if ((12582912 & i7) == 0) {
                if (c0127p.f(j6)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i18 |= i20;
            }
            i21 = i18 | 100663296;
            i22 = i9 & 512;
            if (i22 != 0) {
                i21 = i18 | 905969664;
            } else if ((i7 & 805306368) == 0) {
                if (c0127p.g(gVar)) {
                    i23 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                } else {
                    i23 = 268435456;
                }
                i21 |= i23;
            }
            i24 = i8 | 6;
            i25 = i9 & 2048;
            if (i25 != 0) {
                i24 = i8 | 54;
            } else if ((i8 & 48) == 0) {
                if (c0127p.e(i4)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i24 |= i26;
            }
            i27 = i24;
            i28 = i27 | RendererCapabilities.DECODER_SUPPORT_MASK;
            i29 = i9 & 8192;
            if (i29 != 0) {
                if ((i8 & 3072) == 0) {
                    if (c0127p.e(i5)) {
                        i30 = 2048;
                    } else {
                        i30 = 1024;
                    }
                    i28 |= i30;
                }
                i31 = i28 | 221184;
                if ((i8 & 1572864) != 0) {
                    i31 |= ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0 || !c0127p.g(j8)) ? 524288 : ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                }
                if ((i21 & 306783379) != 306783378) {
                    c0127p.S();
                    if ((i7 & 1) != 0) {
                        if (i41 != 0) {
                            qVar2 = V.n.f3688a;
                        } else {
                            qVar2 = qVar;
                        }
                        if (i11 != 0) {
                            j10 = C0518u.f7299h;
                        } else {
                            j10 = j9;
                        }
                        if (i13 != 0) {
                            j11 = P0.m.f2776c;
                        } else {
                            j11 = j5;
                        }
                        if (i16 != 0) {
                            yVar2 = null;
                        } else {
                            yVar2 = yVar;
                        }
                        if (i19 != 0) {
                            j12 = P0.m.f2776c;
                        } else {
                            j12 = j6;
                        }
                        if (i22 != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = gVar;
                        }
                        j13 = P0.m.f2776c;
                        z4 = true;
                        if (i25 != 0) {
                            i32 = 1;
                        } else {
                            i32 = i4;
                        }
                        if (i29 != 0) {
                            i33 = Log.LOG_LEVEL_OFF;
                        } else {
                            i33 = i5;
                        }
                        if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                            i31 &= -3670017;
                            j14 = (D0.J) c0127p.l(f1115a);
                        } else {
                            j14 = j8;
                        }
                        i34 = i31;
                        i35 = i33;
                        i36 = 1;
                        abstractC0095l2 = null;
                        hVar2 = null;
                        cVar2 = null;
                        i37 = i32;
                        sVar2 = null;
                    } else {
                        if (i41 != 0) {
                            qVar2 = V.n.f3688a;
                        } else {
                            qVar2 = qVar;
                        }
                        if (i11 != 0) {
                            j10 = C0518u.f7299h;
                        } else {
                            j10 = j9;
                        }
                        if (i13 != 0) {
                            j11 = P0.m.f2776c;
                        } else {
                            j11 = j5;
                        }
                        if (i16 != 0) {
                            yVar2 = null;
                        } else {
                            yVar2 = yVar;
                        }
                        if (i19 != 0) {
                            j12 = P0.m.f2776c;
                        } else {
                            j12 = j6;
                        }
                        if (i22 != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = gVar;
                        }
                        j13 = P0.m.f2776c;
                        z4 = true;
                        if (i25 != 0) {
                            i32 = 1;
                        } else {
                            i32 = i4;
                        }
                        if (i29 != 0) {
                            i33 = Log.LOG_LEVEL_OFF;
                        } else {
                            i33 = i5;
                        }
                        if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                            i31 &= -3670017;
                            j14 = (D0.J) c0127p.l(f1115a);
                        } else {
                            j14 = j8;
                        }
                        i34 = i31;
                        i35 = i33;
                        i36 = 1;
                        abstractC0095l2 = null;
                        hVar2 = null;
                        cVar2 = null;
                        i37 = i32;
                        sVar2 = null;
                    }
                    c0127p.r();
                    c0127p.V(-1827892941);
                    j15 = j10;
                    if (j10 != 16) {
                        jC = j15;
                        z5 = false;
                    } else {
                        c0127p.V(-1827892168);
                        jC = j14.c();
                        if (jC == 16) {
                            jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                        }
                        z5 = false;
                        c0127p.q(false);
                    }
                    c0127p.q(z5);
                    if (gVar2 != null) {
                        i38 = gVar2.f2695a;
                    } else {
                        i38 = Integer.MIN_VALUE;
                    }
                    int i4111 = i34 << 9;
                    X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i4111 & 57344) | (i4111 & 458752) | (i4111 & 3670016) | (i4111 & 29360128), 256);
                    sVar3 = sVar2;
                    gVar3 = gVar2;
                    yVar3 = yVar2;
                    i39 = i37;
                    long j1118 = j11;
                    abstractC0095l3 = abstractC0095l2;
                    j16 = j12;
                    i40 = i35;
                    j17 = j1118;
                    z6 = z4;
                    hVar3 = hVar2;
                    j18 = j15;
                } else {
                    c0127p.S();
                    if ((i7 & 1) != 0) {
                        if (i41 != 0) {
                            qVar2 = V.n.f3688a;
                        } else {
                            qVar2 = qVar;
                        }
                        if (i11 != 0) {
                            j10 = C0518u.f7299h;
                        } else {
                            j10 = j9;
                        }
                        if (i13 != 0) {
                            j11 = P0.m.f2776c;
                        } else {
                            j11 = j5;
                        }
                        if (i16 != 0) {
                            yVar2 = null;
                        } else {
                            yVar2 = yVar;
                        }
                        if (i19 != 0) {
                            j12 = P0.m.f2776c;
                        } else {
                            j12 = j6;
                        }
                        if (i22 != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = gVar;
                        }
                        j13 = P0.m.f2776c;
                        z4 = true;
                        if (i25 != 0) {
                            i32 = 1;
                        } else {
                            i32 = i4;
                        }
                        if (i29 != 0) {
                            i33 = Log.LOG_LEVEL_OFF;
                        } else {
                            i33 = i5;
                        }
                        if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                            i31 &= -3670017;
                            j14 = (D0.J) c0127p.l(f1115a);
                        } else {
                            j14 = j8;
                        }
                        i34 = i31;
                        i35 = i33;
                        i36 = 1;
                        abstractC0095l2 = null;
                        hVar2 = null;
                        cVar2 = null;
                        i37 = i32;
                        sVar2 = null;
                    } else {
                        if (i41 != 0) {
                            qVar2 = V.n.f3688a;
                        } else {
                            qVar2 = qVar;
                        }
                        if (i11 != 0) {
                            j10 = C0518u.f7299h;
                        } else {
                            j10 = j9;
                        }
                        if (i13 != 0) {
                            j11 = P0.m.f2776c;
                        } else {
                            j11 = j5;
                        }
                        if (i16 != 0) {
                            yVar2 = null;
                        } else {
                            yVar2 = yVar;
                        }
                        if (i19 != 0) {
                            j12 = P0.m.f2776c;
                        } else {
                            j12 = j6;
                        }
                        if (i22 != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = gVar;
                        }
                        j13 = P0.m.f2776c;
                        z4 = true;
                        if (i25 != 0) {
                            i32 = 1;
                        } else {
                            i32 = i4;
                        }
                        if (i29 != 0) {
                            i33 = Log.LOG_LEVEL_OFF;
                        } else {
                            i33 = i5;
                        }
                        if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                            i31 &= -3670017;
                            j14 = (D0.J) c0127p.l(f1115a);
                        } else {
                            j14 = j8;
                        }
                        i34 = i31;
                        i35 = i33;
                        i36 = 1;
                        abstractC0095l2 = null;
                        hVar2 = null;
                        cVar2 = null;
                        i37 = i32;
                        sVar2 = null;
                    }
                    c0127p.r();
                    c0127p.V(-1827892941);
                    j15 = j10;
                    if (j10 != 16) {
                        jC = j15;
                        z5 = false;
                    } else {
                        c0127p.V(-1827892168);
                        jC = j14.c();
                        if (jC == 16) {
                            jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                        }
                        z5 = false;
                        c0127p.q(false);
                    }
                    c0127p.q(z5);
                    if (gVar2 != null) {
                        i38 = gVar2.f2695a;
                    } else {
                        i38 = Integer.MIN_VALUE;
                    }
                    int i4112 = i34 << 9;
                    X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i4112 & 57344) | (i4112 & 458752) | (i4112 & 3670016) | (i4112 & 29360128), 256);
                    sVar3 = sVar2;
                    gVar3 = gVar2;
                    yVar3 = yVar2;
                    i39 = i37;
                    long j1119 = j11;
                    abstractC0095l3 = abstractC0095l2;
                    j16 = j12;
                    i40 = i35;
                    j17 = j1119;
                    z6 = z4;
                    hVar3 = hVar2;
                    j18 = j15;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new K(str, qVar2, j18, j17, sVar3, yVar3, abstractC0095l3, j16, hVar3, gVar3, j13, i39, z6, i40, i36, cVar2, j14, i7, i8, i9);
                }
            }
            i28 = i27 | 3456;
            i31 = i28 | 221184;
            if ((i8 & 1572864) != 0) {
                i31 |= ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0 || !c0127p.g(j8)) ? 524288 : ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            }
            if ((i21 & 306783379) != 306783378) {
                c0127p.S();
                if ((i7 & 1) != 0) {
                    if (i41 != 0) {
                        qVar2 = V.n.f3688a;
                    } else {
                        qVar2 = qVar;
                    }
                    if (i11 != 0) {
                        j10 = C0518u.f7299h;
                    } else {
                        j10 = j9;
                    }
                    if (i13 != 0) {
                        j11 = P0.m.f2776c;
                    } else {
                        j11 = j5;
                    }
                    if (i16 != 0) {
                        yVar2 = null;
                    } else {
                        yVar2 = yVar;
                    }
                    if (i19 != 0) {
                        j12 = P0.m.f2776c;
                    } else {
                        j12 = j6;
                    }
                    if (i22 != 0) {
                        gVar2 = null;
                    } else {
                        gVar2 = gVar;
                    }
                    j13 = P0.m.f2776c;
                    z4 = true;
                    if (i25 != 0) {
                        i32 = 1;
                    } else {
                        i32 = i4;
                    }
                    if (i29 != 0) {
                        i33 = Log.LOG_LEVEL_OFF;
                    } else {
                        i33 = i5;
                    }
                    if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                        i31 &= -3670017;
                        j14 = (D0.J) c0127p.l(f1115a);
                    } else {
                        j14 = j8;
                    }
                    i34 = i31;
                    i35 = i33;
                    i36 = 1;
                    abstractC0095l2 = null;
                    hVar2 = null;
                    cVar2 = null;
                    i37 = i32;
                    sVar2 = null;
                } else {
                    if (i41 != 0) {
                        qVar2 = V.n.f3688a;
                    } else {
                        qVar2 = qVar;
                    }
                    if (i11 != 0) {
                        j10 = C0518u.f7299h;
                    } else {
                        j10 = j9;
                    }
                    if (i13 != 0) {
                        j11 = P0.m.f2776c;
                    } else {
                        j11 = j5;
                    }
                    if (i16 != 0) {
                        yVar2 = null;
                    } else {
                        yVar2 = yVar;
                    }
                    if (i19 != 0) {
                        j12 = P0.m.f2776c;
                    } else {
                        j12 = j6;
                    }
                    if (i22 != 0) {
                        gVar2 = null;
                    } else {
                        gVar2 = gVar;
                    }
                    j13 = P0.m.f2776c;
                    z4 = true;
                    if (i25 != 0) {
                        i32 = 1;
                    } else {
                        i32 = i4;
                    }
                    if (i29 != 0) {
                        i33 = Log.LOG_LEVEL_OFF;
                    } else {
                        i33 = i5;
                    }
                    if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                        i31 &= -3670017;
                        j14 = (D0.J) c0127p.l(f1115a);
                    } else {
                        j14 = j8;
                    }
                    i34 = i31;
                    i35 = i33;
                    i36 = 1;
                    abstractC0095l2 = null;
                    hVar2 = null;
                    cVar2 = null;
                    i37 = i32;
                    sVar2 = null;
                }
                c0127p.r();
                c0127p.V(-1827892941);
                j15 = j10;
                if (j10 != 16) {
                    jC = j15;
                    z5 = false;
                } else {
                    c0127p.V(-1827892168);
                    jC = j14.c();
                    if (jC == 16) {
                        jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                    }
                    z5 = false;
                    c0127p.q(false);
                }
                c0127p.q(z5);
                if (gVar2 != null) {
                    i38 = gVar2.f2695a;
                } else {
                    i38 = Integer.MIN_VALUE;
                }
                int i4113 = i34 << 9;
                X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i4113 & 57344) | (i4113 & 458752) | (i4113 & 3670016) | (i4113 & 29360128), 256);
                sVar3 = sVar2;
                gVar3 = gVar2;
                yVar3 = yVar2;
                i39 = i37;
                long j11110 = j11;
                abstractC0095l3 = abstractC0095l2;
                j16 = j12;
                i40 = i35;
                j17 = j11110;
                z6 = z4;
                hVar3 = hVar2;
                j18 = j15;
            } else {
                c0127p.S();
                if ((i7 & 1) != 0) {
                    if (i41 != 0) {
                        qVar2 = V.n.f3688a;
                    } else {
                        qVar2 = qVar;
                    }
                    if (i11 != 0) {
                        j10 = C0518u.f7299h;
                    } else {
                        j10 = j9;
                    }
                    if (i13 != 0) {
                        j11 = P0.m.f2776c;
                    } else {
                        j11 = j5;
                    }
                    if (i16 != 0) {
                        yVar2 = null;
                    } else {
                        yVar2 = yVar;
                    }
                    if (i19 != 0) {
                        j12 = P0.m.f2776c;
                    } else {
                        j12 = j6;
                    }
                    if (i22 != 0) {
                        gVar2 = null;
                    } else {
                        gVar2 = gVar;
                    }
                    j13 = P0.m.f2776c;
                    z4 = true;
                    if (i25 != 0) {
                        i32 = 1;
                    } else {
                        i32 = i4;
                    }
                    if (i29 != 0) {
                        i33 = Log.LOG_LEVEL_OFF;
                    } else {
                        i33 = i5;
                    }
                    if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                        i31 &= -3670017;
                        j14 = (D0.J) c0127p.l(f1115a);
                    } else {
                        j14 = j8;
                    }
                    i34 = i31;
                    i35 = i33;
                    i36 = 1;
                    abstractC0095l2 = null;
                    hVar2 = null;
                    cVar2 = null;
                    i37 = i32;
                    sVar2 = null;
                } else {
                    if (i41 != 0) {
                        qVar2 = V.n.f3688a;
                    } else {
                        qVar2 = qVar;
                    }
                    if (i11 != 0) {
                        j10 = C0518u.f7299h;
                    } else {
                        j10 = j9;
                    }
                    if (i13 != 0) {
                        j11 = P0.m.f2776c;
                    } else {
                        j11 = j5;
                    }
                    if (i16 != 0) {
                        yVar2 = null;
                    } else {
                        yVar2 = yVar;
                    }
                    if (i19 != 0) {
                        j12 = P0.m.f2776c;
                    } else {
                        j12 = j6;
                    }
                    if (i22 != 0) {
                        gVar2 = null;
                    } else {
                        gVar2 = gVar;
                    }
                    j13 = P0.m.f2776c;
                    z4 = true;
                    if (i25 != 0) {
                        i32 = 1;
                    } else {
                        i32 = i4;
                    }
                    if (i29 != 0) {
                        i33 = Log.LOG_LEVEL_OFF;
                    } else {
                        i33 = i5;
                    }
                    if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                        i31 &= -3670017;
                        j14 = (D0.J) c0127p.l(f1115a);
                    } else {
                        j14 = j8;
                    }
                    i34 = i31;
                    i35 = i33;
                    i36 = 1;
                    abstractC0095l2 = null;
                    hVar2 = null;
                    cVar2 = null;
                    i37 = i32;
                    sVar2 = null;
                }
                c0127p.r();
                c0127p.V(-1827892941);
                j15 = j10;
                if (j10 != 16) {
                    jC = j15;
                    z5 = false;
                } else {
                    c0127p.V(-1827892168);
                    jC = j14.c();
                    if (jC == 16) {
                        jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                    }
                    z5 = false;
                    c0127p.q(false);
                }
                c0127p.q(z5);
                if (gVar2 != null) {
                    i38 = gVar2.f2695a;
                } else {
                    i38 = Integer.MIN_VALUE;
                }
                int i4114 = i34 << 9;
                X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i4114 & 57344) | (i4114 & 458752) | (i4114 & 3670016) | (i4114 & 29360128), 256);
                sVar3 = sVar2;
                gVar3 = gVar2;
                yVar3 = yVar2;
                i39 = i37;
                long j11111 = j11;
                abstractC0095l3 = abstractC0095l2;
                j16 = j12;
                i40 = i35;
                j17 = j11111;
                z6 = z4;
                hVar3 = hVar2;
                j18 = j15;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new K(str, qVar2, j18, j17, sVar3, yVar3, abstractC0095l3, j16, hVar3, gVar3, j13, i39, z6, i40, i36, cVar2, j14, i7, i8, i9);
            }
        }
        i10 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        j9 = j4;
        i13 = i9 & 8;
        if (i13 != 0) {
            i10 |= 3072;
        } else if ((i7 & 3072) == 0) {
            if (c0127p.f(j5)) {
                i14 = 2048;
            } else {
                i14 = 1024;
            }
            i10 |= i14;
        }
        i15 = i10 | 24576;
        i16 = i9 & 32;
        if (i16 != 0) {
            if ((196608 & i7) == 0) {
                if (c0127p.g(yVar)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i15 |= i17;
            }
            i18 = i15 | 1572864;
            i19 = i9 & 128;
            if (i19 != 0) {
                i18 = i15 | 14155776;
            } else if ((12582912 & i7) == 0) {
                if (c0127p.f(j6)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i18 |= i20;
            }
            i21 = i18 | 100663296;
            i22 = i9 & 512;
            if (i22 != 0) {
                i21 = i18 | 905969664;
            } else if ((i7 & 805306368) == 0) {
                if (c0127p.g(gVar)) {
                    i23 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
                } else {
                    i23 = 268435456;
                }
                i21 |= i23;
            }
            i24 = i8 | 6;
            i25 = i9 & 2048;
            if (i25 != 0) {
                i24 = i8 | 54;
            } else if ((i8 & 48) == 0) {
                if (c0127p.e(i4)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i24 |= i26;
            }
            i27 = i24;
            i28 = i27 | RendererCapabilities.DECODER_SUPPORT_MASK;
            i29 = i9 & 8192;
            if (i29 != 0) {
                if ((i8 & 3072) == 0) {
                    if (c0127p.e(i5)) {
                        i30 = 2048;
                    } else {
                        i30 = 1024;
                    }
                    i28 |= i30;
                }
                i31 = i28 | 221184;
                if ((i8 & 1572864) != 0) {
                    i31 |= ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0 || !c0127p.g(j8)) ? 524288 : ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                }
                if ((i21 & 306783379) != 306783378) {
                    c0127p.S();
                    if ((i7 & 1) != 0) {
                        if (i41 != 0) {
                            qVar2 = V.n.f3688a;
                        } else {
                            qVar2 = qVar;
                        }
                        if (i11 != 0) {
                            j10 = C0518u.f7299h;
                        } else {
                            j10 = j9;
                        }
                        if (i13 != 0) {
                            j11 = P0.m.f2776c;
                        } else {
                            j11 = j5;
                        }
                        if (i16 != 0) {
                            yVar2 = null;
                        } else {
                            yVar2 = yVar;
                        }
                        if (i19 != 0) {
                            j12 = P0.m.f2776c;
                        } else {
                            j12 = j6;
                        }
                        if (i22 != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = gVar;
                        }
                        j13 = P0.m.f2776c;
                        z4 = true;
                        if (i25 != 0) {
                            i32 = 1;
                        } else {
                            i32 = i4;
                        }
                        if (i29 != 0) {
                            i33 = Log.LOG_LEVEL_OFF;
                        } else {
                            i33 = i5;
                        }
                        if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                            i31 &= -3670017;
                            j14 = (D0.J) c0127p.l(f1115a);
                        } else {
                            j14 = j8;
                        }
                        i34 = i31;
                        i35 = i33;
                        i36 = 1;
                        abstractC0095l2 = null;
                        hVar2 = null;
                        cVar2 = null;
                        i37 = i32;
                        sVar2 = null;
                    } else {
                        if (i41 != 0) {
                            qVar2 = V.n.f3688a;
                        } else {
                            qVar2 = qVar;
                        }
                        if (i11 != 0) {
                            j10 = C0518u.f7299h;
                        } else {
                            j10 = j9;
                        }
                        if (i13 != 0) {
                            j11 = P0.m.f2776c;
                        } else {
                            j11 = j5;
                        }
                        if (i16 != 0) {
                            yVar2 = null;
                        } else {
                            yVar2 = yVar;
                        }
                        if (i19 != 0) {
                            j12 = P0.m.f2776c;
                        } else {
                            j12 = j6;
                        }
                        if (i22 != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = gVar;
                        }
                        j13 = P0.m.f2776c;
                        z4 = true;
                        if (i25 != 0) {
                            i32 = 1;
                        } else {
                            i32 = i4;
                        }
                        if (i29 != 0) {
                            i33 = Log.LOG_LEVEL_OFF;
                        } else {
                            i33 = i5;
                        }
                        if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                            i31 &= -3670017;
                            j14 = (D0.J) c0127p.l(f1115a);
                        } else {
                            j14 = j8;
                        }
                        i34 = i31;
                        i35 = i33;
                        i36 = 1;
                        abstractC0095l2 = null;
                        hVar2 = null;
                        cVar2 = null;
                        i37 = i32;
                        sVar2 = null;
                    }
                    c0127p.r();
                    c0127p.V(-1827892941);
                    j15 = j10;
                    if (j10 != 16) {
                        jC = j15;
                        z5 = false;
                    } else {
                        c0127p.V(-1827892168);
                        jC = j14.c();
                        if (jC == 16) {
                            jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                        }
                        z5 = false;
                        c0127p.q(false);
                    }
                    c0127p.q(z5);
                    if (gVar2 != null) {
                        i38 = gVar2.f2695a;
                    } else {
                        i38 = Integer.MIN_VALUE;
                    }
                    int i4115 = i34 << 9;
                    X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i4115 & 57344) | (i4115 & 458752) | (i4115 & 3670016) | (i4115 & 29360128), 256);
                    sVar3 = sVar2;
                    gVar3 = gVar2;
                    yVar3 = yVar2;
                    i39 = i37;
                    long j11112 = j11;
                    abstractC0095l3 = abstractC0095l2;
                    j16 = j12;
                    i40 = i35;
                    j17 = j11112;
                    z6 = z4;
                    hVar3 = hVar2;
                    j18 = j15;
                } else {
                    c0127p.S();
                    if ((i7 & 1) != 0) {
                        if (i41 != 0) {
                            qVar2 = V.n.f3688a;
                        } else {
                            qVar2 = qVar;
                        }
                        if (i11 != 0) {
                            j10 = C0518u.f7299h;
                        } else {
                            j10 = j9;
                        }
                        if (i13 != 0) {
                            j11 = P0.m.f2776c;
                        } else {
                            j11 = j5;
                        }
                        if (i16 != 0) {
                            yVar2 = null;
                        } else {
                            yVar2 = yVar;
                        }
                        if (i19 != 0) {
                            j12 = P0.m.f2776c;
                        } else {
                            j12 = j6;
                        }
                        if (i22 != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = gVar;
                        }
                        j13 = P0.m.f2776c;
                        z4 = true;
                        if (i25 != 0) {
                            i32 = 1;
                        } else {
                            i32 = i4;
                        }
                        if (i29 != 0) {
                            i33 = Log.LOG_LEVEL_OFF;
                        } else {
                            i33 = i5;
                        }
                        if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                            i31 &= -3670017;
                            j14 = (D0.J) c0127p.l(f1115a);
                        } else {
                            j14 = j8;
                        }
                        i34 = i31;
                        i35 = i33;
                        i36 = 1;
                        abstractC0095l2 = null;
                        hVar2 = null;
                        cVar2 = null;
                        i37 = i32;
                        sVar2 = null;
                    } else {
                        if (i41 != 0) {
                            qVar2 = V.n.f3688a;
                        } else {
                            qVar2 = qVar;
                        }
                        if (i11 != 0) {
                            j10 = C0518u.f7299h;
                        } else {
                            j10 = j9;
                        }
                        if (i13 != 0) {
                            j11 = P0.m.f2776c;
                        } else {
                            j11 = j5;
                        }
                        if (i16 != 0) {
                            yVar2 = null;
                        } else {
                            yVar2 = yVar;
                        }
                        if (i19 != 0) {
                            j12 = P0.m.f2776c;
                        } else {
                            j12 = j6;
                        }
                        if (i22 != 0) {
                            gVar2 = null;
                        } else {
                            gVar2 = gVar;
                        }
                        j13 = P0.m.f2776c;
                        z4 = true;
                        if (i25 != 0) {
                            i32 = 1;
                        } else {
                            i32 = i4;
                        }
                        if (i29 != 0) {
                            i33 = Log.LOG_LEVEL_OFF;
                        } else {
                            i33 = i5;
                        }
                        if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                            i31 &= -3670017;
                            j14 = (D0.J) c0127p.l(f1115a);
                        } else {
                            j14 = j8;
                        }
                        i34 = i31;
                        i35 = i33;
                        i36 = 1;
                        abstractC0095l2 = null;
                        hVar2 = null;
                        cVar2 = null;
                        i37 = i32;
                        sVar2 = null;
                    }
                    c0127p.r();
                    c0127p.V(-1827892941);
                    j15 = j10;
                    if (j10 != 16) {
                        jC = j15;
                        z5 = false;
                    } else {
                        c0127p.V(-1827892168);
                        jC = j14.c();
                        if (jC == 16) {
                            jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                        }
                        z5 = false;
                        c0127p.q(false);
                    }
                    c0127p.q(z5);
                    if (gVar2 != null) {
                        i38 = gVar2.f2695a;
                    } else {
                        i38 = Integer.MIN_VALUE;
                    }
                    int i4116 = i34 << 9;
                    X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i4116 & 57344) | (i4116 & 458752) | (i4116 & 3670016) | (i4116 & 29360128), 256);
                    sVar3 = sVar2;
                    gVar3 = gVar2;
                    yVar3 = yVar2;
                    i39 = i37;
                    long j11113 = j11;
                    abstractC0095l3 = abstractC0095l2;
                    j16 = j12;
                    i40 = i35;
                    j17 = j11113;
                    z6 = z4;
                    hVar3 = hVar2;
                    j18 = j15;
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new K(str, qVar2, j18, j17, sVar3, yVar3, abstractC0095l3, j16, hVar3, gVar3, j13, i39, z6, i40, i36, cVar2, j14, i7, i8, i9);
                }
            }
            i28 = i27 | 3456;
            i31 = i28 | 221184;
            if ((i8 & 1572864) != 0) {
                i31 |= ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0 || !c0127p.g(j8)) ? 524288 : ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            }
            if ((i21 & 306783379) != 306783378) {
                c0127p.S();
                if ((i7 & 1) != 0) {
                    if (i41 != 0) {
                        qVar2 = V.n.f3688a;
                    } else {
                        qVar2 = qVar;
                    }
                    if (i11 != 0) {
                        j10 = C0518u.f7299h;
                    } else {
                        j10 = j9;
                    }
                    if (i13 != 0) {
                        j11 = P0.m.f2776c;
                    } else {
                        j11 = j5;
                    }
                    if (i16 != 0) {
                        yVar2 = null;
                    } else {
                        yVar2 = yVar;
                    }
                    if (i19 != 0) {
                        j12 = P0.m.f2776c;
                    } else {
                        j12 = j6;
                    }
                    if (i22 != 0) {
                        gVar2 = null;
                    } else {
                        gVar2 = gVar;
                    }
                    j13 = P0.m.f2776c;
                    z4 = true;
                    if (i25 != 0) {
                        i32 = 1;
                    } else {
                        i32 = i4;
                    }
                    if (i29 != 0) {
                        i33 = Log.LOG_LEVEL_OFF;
                    } else {
                        i33 = i5;
                    }
                    if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                        i31 &= -3670017;
                        j14 = (D0.J) c0127p.l(f1115a);
                    } else {
                        j14 = j8;
                    }
                    i34 = i31;
                    i35 = i33;
                    i36 = 1;
                    abstractC0095l2 = null;
                    hVar2 = null;
                    cVar2 = null;
                    i37 = i32;
                    sVar2 = null;
                } else {
                    if (i41 != 0) {
                        qVar2 = V.n.f3688a;
                    } else {
                        qVar2 = qVar;
                    }
                    if (i11 != 0) {
                        j10 = C0518u.f7299h;
                    } else {
                        j10 = j9;
                    }
                    if (i13 != 0) {
                        j11 = P0.m.f2776c;
                    } else {
                        j11 = j5;
                    }
                    if (i16 != 0) {
                        yVar2 = null;
                    } else {
                        yVar2 = yVar;
                    }
                    if (i19 != 0) {
                        j12 = P0.m.f2776c;
                    } else {
                        j12 = j6;
                    }
                    if (i22 != 0) {
                        gVar2 = null;
                    } else {
                        gVar2 = gVar;
                    }
                    j13 = P0.m.f2776c;
                    z4 = true;
                    if (i25 != 0) {
                        i32 = 1;
                    } else {
                        i32 = i4;
                    }
                    if (i29 != 0) {
                        i33 = Log.LOG_LEVEL_OFF;
                    } else {
                        i33 = i5;
                    }
                    if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                        i31 &= -3670017;
                        j14 = (D0.J) c0127p.l(f1115a);
                    } else {
                        j14 = j8;
                    }
                    i34 = i31;
                    i35 = i33;
                    i36 = 1;
                    abstractC0095l2 = null;
                    hVar2 = null;
                    cVar2 = null;
                    i37 = i32;
                    sVar2 = null;
                }
                c0127p.r();
                c0127p.V(-1827892941);
                j15 = j10;
                if (j10 != 16) {
                    jC = j15;
                    z5 = false;
                } else {
                    c0127p.V(-1827892168);
                    jC = j14.c();
                    if (jC == 16) {
                        jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                    }
                    z5 = false;
                    c0127p.q(false);
                }
                c0127p.q(z5);
                if (gVar2 != null) {
                    i38 = gVar2.f2695a;
                } else {
                    i38 = Integer.MIN_VALUE;
                }
                int i4117 = i34 << 9;
                X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i4117 & 57344) | (i4117 & 458752) | (i4117 & 3670016) | (i4117 & 29360128), 256);
                sVar3 = sVar2;
                gVar3 = gVar2;
                yVar3 = yVar2;
                i39 = i37;
                long j11114 = j11;
                abstractC0095l3 = abstractC0095l2;
                j16 = j12;
                i40 = i35;
                j17 = j11114;
                z6 = z4;
                hVar3 = hVar2;
                j18 = j15;
            } else {
                c0127p.S();
                if ((i7 & 1) != 0) {
                    if (i41 != 0) {
                        qVar2 = V.n.f3688a;
                    } else {
                        qVar2 = qVar;
                    }
                    if (i11 != 0) {
                        j10 = C0518u.f7299h;
                    } else {
                        j10 = j9;
                    }
                    if (i13 != 0) {
                        j11 = P0.m.f2776c;
                    } else {
                        j11 = j5;
                    }
                    if (i16 != 0) {
                        yVar2 = null;
                    } else {
                        yVar2 = yVar;
                    }
                    if (i19 != 0) {
                        j12 = P0.m.f2776c;
                    } else {
                        j12 = j6;
                    }
                    if (i22 != 0) {
                        gVar2 = null;
                    } else {
                        gVar2 = gVar;
                    }
                    j13 = P0.m.f2776c;
                    z4 = true;
                    if (i25 != 0) {
                        i32 = 1;
                    } else {
                        i32 = i4;
                    }
                    if (i29 != 0) {
                        i33 = Log.LOG_LEVEL_OFF;
                    } else {
                        i33 = i5;
                    }
                    if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                        i31 &= -3670017;
                        j14 = (D0.J) c0127p.l(f1115a);
                    } else {
                        j14 = j8;
                    }
                    i34 = i31;
                    i35 = i33;
                    i36 = 1;
                    abstractC0095l2 = null;
                    hVar2 = null;
                    cVar2 = null;
                    i37 = i32;
                    sVar2 = null;
                } else {
                    if (i41 != 0) {
                        qVar2 = V.n.f3688a;
                    } else {
                        qVar2 = qVar;
                    }
                    if (i11 != 0) {
                        j10 = C0518u.f7299h;
                    } else {
                        j10 = j9;
                    }
                    if (i13 != 0) {
                        j11 = P0.m.f2776c;
                    } else {
                        j11 = j5;
                    }
                    if (i16 != 0) {
                        yVar2 = null;
                    } else {
                        yVar2 = yVar;
                    }
                    if (i19 != 0) {
                        j12 = P0.m.f2776c;
                    } else {
                        j12 = j6;
                    }
                    if (i22 != 0) {
                        gVar2 = null;
                    } else {
                        gVar2 = gVar;
                    }
                    j13 = P0.m.f2776c;
                    z4 = true;
                    if (i25 != 0) {
                        i32 = 1;
                    } else {
                        i32 = i4;
                    }
                    if (i29 != 0) {
                        i33 = Log.LOG_LEVEL_OFF;
                    } else {
                        i33 = i5;
                    }
                    if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                        i31 &= -3670017;
                        j14 = (D0.J) c0127p.l(f1115a);
                    } else {
                        j14 = j8;
                    }
                    i34 = i31;
                    i35 = i33;
                    i36 = 1;
                    abstractC0095l2 = null;
                    hVar2 = null;
                    cVar2 = null;
                    i37 = i32;
                    sVar2 = null;
                }
                c0127p.r();
                c0127p.V(-1827892941);
                j15 = j10;
                if (j10 != 16) {
                    jC = j15;
                    z5 = false;
                } else {
                    c0127p.V(-1827892168);
                    jC = j14.c();
                    if (jC == 16) {
                        jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                    }
                    z5 = false;
                    c0127p.q(false);
                }
                c0127p.q(z5);
                if (gVar2 != null) {
                    i38 = gVar2.f2695a;
                } else {
                    i38 = Integer.MIN_VALUE;
                }
                int i4118 = i34 << 9;
                X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i4118 & 57344) | (i4118 & 458752) | (i4118 & 3670016) | (i4118 & 29360128), 256);
                sVar3 = sVar2;
                gVar3 = gVar2;
                yVar3 = yVar2;
                i39 = i37;
                long j11115 = j11;
                abstractC0095l3 = abstractC0095l2;
                j16 = j12;
                i40 = i35;
                j17 = j11115;
                z6 = z4;
                hVar3 = hVar2;
                j18 = j15;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new K(str, qVar2, j18, j17, sVar3, yVar3, abstractC0095l3, j16, hVar3, gVar3, j13, i39, z6, i40, i36, cVar2, j14, i7, i8, i9);
            }
        }
        i15 = i10 | 221184;
        i18 = i15 | 1572864;
        i19 = i9 & 128;
        if (i19 != 0) {
            i18 = i15 | 14155776;
        } else if ((12582912 & i7) == 0) {
            if (c0127p.f(j6)) {
                i20 = 8388608;
            } else {
                i20 = 4194304;
            }
            i18 |= i20;
        }
        i21 = i18 | 100663296;
        i22 = i9 & 512;
        if (i22 != 0) {
            i21 = i18 | 905969664;
        } else if ((i7 & 805306368) == 0) {
            if (c0127p.g(gVar)) {
                i23 = androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE;
            } else {
                i23 = 268435456;
            }
            i21 |= i23;
        }
        i24 = i8 | 6;
        i25 = i9 & 2048;
        if (i25 != 0) {
            i24 = i8 | 54;
        } else if ((i8 & 48) == 0) {
            if (c0127p.e(i4)) {
                i26 = 32;
            } else {
                i26 = 16;
            }
            i24 |= i26;
        }
        i27 = i24;
        i28 = i27 | RendererCapabilities.DECODER_SUPPORT_MASK;
        i29 = i9 & 8192;
        if (i29 != 0) {
            if ((i8 & 3072) == 0) {
                if (c0127p.e(i5)) {
                    i30 = 2048;
                } else {
                    i30 = 1024;
                }
                i28 |= i30;
            }
            i31 = i28 | 221184;
            if ((i8 & 1572864) != 0) {
                i31 |= ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0 || !c0127p.g(j8)) ? 524288 : ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            }
            if ((i21 & 306783379) != 306783378) {
                c0127p.S();
                if ((i7 & 1) != 0) {
                    if (i41 != 0) {
                        qVar2 = V.n.f3688a;
                    } else {
                        qVar2 = qVar;
                    }
                    if (i11 != 0) {
                        j10 = C0518u.f7299h;
                    } else {
                        j10 = j9;
                    }
                    if (i13 != 0) {
                        j11 = P0.m.f2776c;
                    } else {
                        j11 = j5;
                    }
                    if (i16 != 0) {
                        yVar2 = null;
                    } else {
                        yVar2 = yVar;
                    }
                    if (i19 != 0) {
                        j12 = P0.m.f2776c;
                    } else {
                        j12 = j6;
                    }
                    if (i22 != 0) {
                        gVar2 = null;
                    } else {
                        gVar2 = gVar;
                    }
                    j13 = P0.m.f2776c;
                    z4 = true;
                    if (i25 != 0) {
                        i32 = 1;
                    } else {
                        i32 = i4;
                    }
                    if (i29 != 0) {
                        i33 = Log.LOG_LEVEL_OFF;
                    } else {
                        i33 = i5;
                    }
                    if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                        i31 &= -3670017;
                        j14 = (D0.J) c0127p.l(f1115a);
                    } else {
                        j14 = j8;
                    }
                    i34 = i31;
                    i35 = i33;
                    i36 = 1;
                    abstractC0095l2 = null;
                    hVar2 = null;
                    cVar2 = null;
                    i37 = i32;
                    sVar2 = null;
                } else {
                    if (i41 != 0) {
                        qVar2 = V.n.f3688a;
                    } else {
                        qVar2 = qVar;
                    }
                    if (i11 != 0) {
                        j10 = C0518u.f7299h;
                    } else {
                        j10 = j9;
                    }
                    if (i13 != 0) {
                        j11 = P0.m.f2776c;
                    } else {
                        j11 = j5;
                    }
                    if (i16 != 0) {
                        yVar2 = null;
                    } else {
                        yVar2 = yVar;
                    }
                    if (i19 != 0) {
                        j12 = P0.m.f2776c;
                    } else {
                        j12 = j6;
                    }
                    if (i22 != 0) {
                        gVar2 = null;
                    } else {
                        gVar2 = gVar;
                    }
                    j13 = P0.m.f2776c;
                    z4 = true;
                    if (i25 != 0) {
                        i32 = 1;
                    } else {
                        i32 = i4;
                    }
                    if (i29 != 0) {
                        i33 = Log.LOG_LEVEL_OFF;
                    } else {
                        i33 = i5;
                    }
                    if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                        i31 &= -3670017;
                        j14 = (D0.J) c0127p.l(f1115a);
                    } else {
                        j14 = j8;
                    }
                    i34 = i31;
                    i35 = i33;
                    i36 = 1;
                    abstractC0095l2 = null;
                    hVar2 = null;
                    cVar2 = null;
                    i37 = i32;
                    sVar2 = null;
                }
                c0127p.r();
                c0127p.V(-1827892941);
                j15 = j10;
                if (j10 != 16) {
                    jC = j15;
                    z5 = false;
                } else {
                    c0127p.V(-1827892168);
                    jC = j14.c();
                    if (jC == 16) {
                        jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                    }
                    z5 = false;
                    c0127p.q(false);
                }
                c0127p.q(z5);
                if (gVar2 != null) {
                    i38 = gVar2.f2695a;
                } else {
                    i38 = Integer.MIN_VALUE;
                }
                int i4119 = i34 << 9;
                X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i4119 & 57344) | (i4119 & 458752) | (i4119 & 3670016) | (i4119 & 29360128), 256);
                sVar3 = sVar2;
                gVar3 = gVar2;
                yVar3 = yVar2;
                i39 = i37;
                long j11116 = j11;
                abstractC0095l3 = abstractC0095l2;
                j16 = j12;
                i40 = i35;
                j17 = j11116;
                z6 = z4;
                hVar3 = hVar2;
                j18 = j15;
            } else {
                c0127p.S();
                if ((i7 & 1) != 0) {
                    if (i41 != 0) {
                        qVar2 = V.n.f3688a;
                    } else {
                        qVar2 = qVar;
                    }
                    if (i11 != 0) {
                        j10 = C0518u.f7299h;
                    } else {
                        j10 = j9;
                    }
                    if (i13 != 0) {
                        j11 = P0.m.f2776c;
                    } else {
                        j11 = j5;
                    }
                    if (i16 != 0) {
                        yVar2 = null;
                    } else {
                        yVar2 = yVar;
                    }
                    if (i19 != 0) {
                        j12 = P0.m.f2776c;
                    } else {
                        j12 = j6;
                    }
                    if (i22 != 0) {
                        gVar2 = null;
                    } else {
                        gVar2 = gVar;
                    }
                    j13 = P0.m.f2776c;
                    z4 = true;
                    if (i25 != 0) {
                        i32 = 1;
                    } else {
                        i32 = i4;
                    }
                    if (i29 != 0) {
                        i33 = Log.LOG_LEVEL_OFF;
                    } else {
                        i33 = i5;
                    }
                    if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                        i31 &= -3670017;
                        j14 = (D0.J) c0127p.l(f1115a);
                    } else {
                        j14 = j8;
                    }
                    i34 = i31;
                    i35 = i33;
                    i36 = 1;
                    abstractC0095l2 = null;
                    hVar2 = null;
                    cVar2 = null;
                    i37 = i32;
                    sVar2 = null;
                } else {
                    if (i41 != 0) {
                        qVar2 = V.n.f3688a;
                    } else {
                        qVar2 = qVar;
                    }
                    if (i11 != 0) {
                        j10 = C0518u.f7299h;
                    } else {
                        j10 = j9;
                    }
                    if (i13 != 0) {
                        j11 = P0.m.f2776c;
                    } else {
                        j11 = j5;
                    }
                    if (i16 != 0) {
                        yVar2 = null;
                    } else {
                        yVar2 = yVar;
                    }
                    if (i19 != 0) {
                        j12 = P0.m.f2776c;
                    } else {
                        j12 = j6;
                    }
                    if (i22 != 0) {
                        gVar2 = null;
                    } else {
                        gVar2 = gVar;
                    }
                    j13 = P0.m.f2776c;
                    z4 = true;
                    if (i25 != 0) {
                        i32 = 1;
                    } else {
                        i32 = i4;
                    }
                    if (i29 != 0) {
                        i33 = Log.LOG_LEVEL_OFF;
                    } else {
                        i33 = i5;
                    }
                    if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                        i31 &= -3670017;
                        j14 = (D0.J) c0127p.l(f1115a);
                    } else {
                        j14 = j8;
                    }
                    i34 = i31;
                    i35 = i33;
                    i36 = 1;
                    abstractC0095l2 = null;
                    hVar2 = null;
                    cVar2 = null;
                    i37 = i32;
                    sVar2 = null;
                }
                c0127p.r();
                c0127p.V(-1827892941);
                j15 = j10;
                if (j10 != 16) {
                    jC = j15;
                    z5 = false;
                } else {
                    c0127p.V(-1827892168);
                    jC = j14.c();
                    if (jC == 16) {
                        jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                    }
                    z5 = false;
                    c0127p.q(false);
                }
                c0127p.q(z5);
                if (gVar2 != null) {
                    i38 = gVar2.f2695a;
                } else {
                    i38 = Integer.MIN_VALUE;
                }
                int i41110 = i34 << 9;
                X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i41110 & 57344) | (i41110 & 458752) | (i41110 & 3670016) | (i41110 & 29360128), 256);
                sVar3 = sVar2;
                gVar3 = gVar2;
                yVar3 = yVar2;
                i39 = i37;
                long j11117 = j11;
                abstractC0095l3 = abstractC0095l2;
                j16 = j12;
                i40 = i35;
                j17 = j11117;
                z6 = z4;
                hVar3 = hVar2;
                j18 = j15;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new K(str, qVar2, j18, j17, sVar3, yVar3, abstractC0095l3, j16, hVar3, gVar3, j13, i39, z6, i40, i36, cVar2, j14, i7, i8, i9);
            }
        }
        i28 = i27 | 3456;
        i31 = i28 | 221184;
        if ((i8 & 1572864) != 0) {
            i31 |= ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0 || !c0127p.g(j8)) ? 524288 : ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
        }
        if ((i21 & 306783379) != 306783378) {
            c0127p.S();
            if ((i7 & 1) != 0) {
                if (i41 != 0) {
                    qVar2 = V.n.f3688a;
                } else {
                    qVar2 = qVar;
                }
                if (i11 != 0) {
                    j10 = C0518u.f7299h;
                } else {
                    j10 = j9;
                }
                if (i13 != 0) {
                    j11 = P0.m.f2776c;
                } else {
                    j11 = j5;
                }
                if (i16 != 0) {
                    yVar2 = null;
                } else {
                    yVar2 = yVar;
                }
                if (i19 != 0) {
                    j12 = P0.m.f2776c;
                } else {
                    j12 = j6;
                }
                if (i22 != 0) {
                    gVar2 = null;
                } else {
                    gVar2 = gVar;
                }
                j13 = P0.m.f2776c;
                z4 = true;
                if (i25 != 0) {
                    i32 = 1;
                } else {
                    i32 = i4;
                }
                if (i29 != 0) {
                    i33 = Log.LOG_LEVEL_OFF;
                } else {
                    i33 = i5;
                }
                if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                    i31 &= -3670017;
                    j14 = (D0.J) c0127p.l(f1115a);
                } else {
                    j14 = j8;
                }
                i34 = i31;
                i35 = i33;
                i36 = 1;
                abstractC0095l2 = null;
                hVar2 = null;
                cVar2 = null;
                i37 = i32;
                sVar2 = null;
            } else {
                if (i41 != 0) {
                    qVar2 = V.n.f3688a;
                } else {
                    qVar2 = qVar;
                }
                if (i11 != 0) {
                    j10 = C0518u.f7299h;
                } else {
                    j10 = j9;
                }
                if (i13 != 0) {
                    j11 = P0.m.f2776c;
                } else {
                    j11 = j5;
                }
                if (i16 != 0) {
                    yVar2 = null;
                } else {
                    yVar2 = yVar;
                }
                if (i19 != 0) {
                    j12 = P0.m.f2776c;
                } else {
                    j12 = j6;
                }
                if (i22 != 0) {
                    gVar2 = null;
                } else {
                    gVar2 = gVar;
                }
                j13 = P0.m.f2776c;
                z4 = true;
                if (i25 != 0) {
                    i32 = 1;
                } else {
                    i32 = i4;
                }
                if (i29 != 0) {
                    i33 = Log.LOG_LEVEL_OFF;
                } else {
                    i33 = i5;
                }
                if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                    i31 &= -3670017;
                    j14 = (D0.J) c0127p.l(f1115a);
                } else {
                    j14 = j8;
                }
                i34 = i31;
                i35 = i33;
                i36 = 1;
                abstractC0095l2 = null;
                hVar2 = null;
                cVar2 = null;
                i37 = i32;
                sVar2 = null;
            }
            c0127p.r();
            c0127p.V(-1827892941);
            j15 = j10;
            if (j10 != 16) {
                jC = j15;
                z5 = false;
            } else {
                c0127p.V(-1827892168);
                jC = j14.c();
                if (jC == 16) {
                    jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                }
                z5 = false;
                c0127p.q(false);
            }
            c0127p.q(z5);
            if (gVar2 != null) {
                i38 = gVar2.f2695a;
            } else {
                i38 = Integer.MIN_VALUE;
            }
            int i41111 = i34 << 9;
            X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i41111 & 57344) | (i41111 & 458752) | (i41111 & 3670016) | (i41111 & 29360128), 256);
            sVar3 = sVar2;
            gVar3 = gVar2;
            yVar3 = yVar2;
            i39 = i37;
            long j11118 = j11;
            abstractC0095l3 = abstractC0095l2;
            j16 = j12;
            i40 = i35;
            j17 = j11118;
            z6 = z4;
            hVar3 = hVar2;
            j18 = j15;
        } else {
            c0127p.S();
            if ((i7 & 1) != 0) {
                if (i41 != 0) {
                    qVar2 = V.n.f3688a;
                } else {
                    qVar2 = qVar;
                }
                if (i11 != 0) {
                    j10 = C0518u.f7299h;
                } else {
                    j10 = j9;
                }
                if (i13 != 0) {
                    j11 = P0.m.f2776c;
                } else {
                    j11 = j5;
                }
                if (i16 != 0) {
                    yVar2 = null;
                } else {
                    yVar2 = yVar;
                }
                if (i19 != 0) {
                    j12 = P0.m.f2776c;
                } else {
                    j12 = j6;
                }
                if (i22 != 0) {
                    gVar2 = null;
                } else {
                    gVar2 = gVar;
                }
                j13 = P0.m.f2776c;
                z4 = true;
                if (i25 != 0) {
                    i32 = 1;
                } else {
                    i32 = i4;
                }
                if (i29 != 0) {
                    i33 = Log.LOG_LEVEL_OFF;
                } else {
                    i33 = i5;
                }
                if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                    i31 &= -3670017;
                    j14 = (D0.J) c0127p.l(f1115a);
                } else {
                    j14 = j8;
                }
                i34 = i31;
                i35 = i33;
                i36 = 1;
                abstractC0095l2 = null;
                hVar2 = null;
                cVar2 = null;
                i37 = i32;
                sVar2 = null;
            } else {
                if (i41 != 0) {
                    qVar2 = V.n.f3688a;
                } else {
                    qVar2 = qVar;
                }
                if (i11 != 0) {
                    j10 = C0518u.f7299h;
                } else {
                    j10 = j9;
                }
                if (i13 != 0) {
                    j11 = P0.m.f2776c;
                } else {
                    j11 = j5;
                }
                if (i16 != 0) {
                    yVar2 = null;
                } else {
                    yVar2 = yVar;
                }
                if (i19 != 0) {
                    j12 = P0.m.f2776c;
                } else {
                    j12 = j6;
                }
                if (i22 != 0) {
                    gVar2 = null;
                } else {
                    gVar2 = gVar;
                }
                j13 = P0.m.f2776c;
                z4 = true;
                if (i25 != 0) {
                    i32 = 1;
                } else {
                    i32 = i4;
                }
                if (i29 != 0) {
                    i33 = Log.LOG_LEVEL_OFF;
                } else {
                    i33 = i5;
                }
                if ((i9 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                    i31 &= -3670017;
                    j14 = (D0.J) c0127p.l(f1115a);
                } else {
                    j14 = j8;
                }
                i34 = i31;
                i35 = i33;
                i36 = 1;
                abstractC0095l2 = null;
                hVar2 = null;
                cVar2 = null;
                i37 = i32;
                sVar2 = null;
            }
            c0127p.r();
            c0127p.V(-1827892941);
            j15 = j10;
            if (j10 != 16) {
                jC = j15;
                z5 = false;
            } else {
                c0127p.V(-1827892168);
                jC = j14.c();
                if (jC == 16) {
                    jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                }
                z5 = false;
                c0127p.q(false);
            }
            c0127p.q(z5);
            if (gVar2 != null) {
                i38 = gVar2.f2695a;
            } else {
                i38 = Integer.MIN_VALUE;
            }
            int i41112 = i34 << 9;
            X.b(str, qVar2, D0.J.e(j14, jC, j11, yVar2, sVar2, abstractC0095l2, j12, hVar2, i38, j13, 16609104), cVar2, i37, z4, i35, i36, null, c0127p, (i21 & 126) | ((i34 >> 6) & 7168) | (i41112 & 57344) | (i41112 & 458752) | (i41112 & 3670016) | (i41112 & 29360128), 256);
            sVar3 = sVar2;
            gVar3 = gVar2;
            yVar3 = yVar2;
            i39 = i37;
            long j11119 = j11;
            abstractC0095l3 = abstractC0095l2;
            j16 = j12;
            i40 = i35;
            j17 = j11119;
            z6 = z4;
            hVar3 = hVar2;
            j18 = j15;
        }
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new K(str, qVar2, j18, j17, sVar3, yVar3, abstractC0095l3, j16, hVar3, gVar3, j13, i39, z6, i40, i36, cVar2, j14, i7, i8, i9);
        }
    }

    public static final void c(C0048g c0048g, V.q qVar, long j4, long j5, I0.s sVar, I0.y yVar, AbstractC0095l abstractC0095l, long j6, O0.h hVar, O0.g gVar, long j7, int i4, boolean z3, int i5, int i6, Map map, D2.c cVar, D0.J j8, C0127p c0127p, int i7, int i8) {
        int i9;
        V.q qVar2;
        long j9;
        I0.s sVar2;
        long j10;
        long j11;
        Map map2;
        D2.c cVar2;
        int i10;
        boolean z4;
        int i11;
        I0.y yVar2;
        AbstractC0095l abstractC0095l2;
        O0.h hVar2;
        int i12;
        O0.g gVar2;
        long jC;
        boolean z5;
        V.q qVar3;
        long j12;
        I0.y yVar3;
        AbstractC0095l abstractC0095l3;
        I0.s sVar3;
        O0.h hVar3;
        long j13;
        int i13;
        boolean z6;
        Map map3;
        D2.c cVar3;
        c0127p.X(2027001676);
        if ((i7 & 6) == 0) {
            i9 = (c0127p.g(c0048g) ? 4 : 2) | i7;
        } else {
            i9 = i7;
        }
        int i14 = i9 | 48;
        if ((i7 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i14 |= c0127p.f(j4) ? 256 : 128;
        }
        int i15 = i14 | 920349696;
        int i16 = i8 | 1797558;
        if ((i8 & 12582912) == 0) {
            i16 |= c0127p.g(j8) ? 8388608 : 4194304;
        }
        if ((306783379 & i15) == 306783378 && (4793491 & i16) == 4793490 && c0127p.C()) {
            c0127p.Q();
            qVar3 = qVar;
            j12 = j5;
            sVar3 = sVar;
            yVar3 = yVar;
            abstractC0095l3 = abstractC0095l;
            j13 = j6;
            hVar3 = hVar;
            gVar2 = gVar;
            j11 = j7;
            i13 = i4;
            z6 = z3;
            i12 = i5;
            i11 = i6;
            map3 = map;
            cVar3 = cVar;
        } else {
            c0127p.S();
            if ((i7 & 1) == 0 || c0127p.A()) {
                qVar2 = V.n.f3688a;
                j9 = P0.m.f2776c;
                sVar2 = null;
                j10 = j9;
                j11 = j10;
                map2 = p067r2.u.f10571d;
                cVar2 = G.f1066g;
                i10 = 1;
                z4 = true;
                i11 = 1;
                yVar2 = null;
                abstractC0095l2 = null;
                hVar2 = null;
                i12 = Integer.MAX_VALUE;
                gVar2 = null;
            } else {
                c0127p.Q();
                qVar2 = qVar;
                j9 = j5;
                sVar2 = sVar;
                yVar2 = yVar;
                abstractC0095l2 = abstractC0095l;
                j10 = j6;
                hVar2 = hVar;
                gVar2 = gVar;
                j11 = j7;
                i10 = i4;
                z4 = z3;
                i12 = i5;
                i11 = i6;
                map2 = map;
                cVar2 = cVar;
            }
            c0127p.r();
            c0127p.V(-1827697581);
            if (j4 != 16) {
                jC = j4;
                z5 = false;
            } else {
                c0127p.V(-1827696808);
                jC = j8.c();
                if (jC == 16) {
                    jC = ((C0518u) c0127p.l(AbstractC0074j.f1217a)).f7301a;
                }
                z5 = false;
                c0127p.q(false);
            }
            c0127p.q(z5);
            int i17 = i16 << 9;
            X.a(c0048g, qVar2, D0.J.e(j8, jC, j9, yVar2, sVar2, abstractC0095l2, j10, hVar2, gVar2 != null ? gVar2.f2695a : Integer.MIN_VALUE, j11, 16609104), cVar2, i10, z4, i12, i11, map2, null, c0127p, (i15 & 126) | ((i16 >> 9) & 7168) | (57344 & i17) | (458752 & i17) | (3670016 & i17) | (29360128 & i17) | (i17 & 234881024));
            qVar3 = qVar2;
            j12 = j9;
            yVar3 = yVar2;
            abstractC0095l3 = abstractC0095l2;
            sVar3 = sVar2;
            hVar3 = hVar2;
            j13 = j10;
            i13 = i10;
            z6 = z4;
            map3 = map2;
            cVar3 = cVar2;
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new L(c0048g, qVar3, j4, j12, sVar3, yVar3, abstractC0095l3, j13, hVar3, gVar2, j11, i13, z6, i12, i11, map3, cVar3, j8, i7, i8);
        }
    }
}
