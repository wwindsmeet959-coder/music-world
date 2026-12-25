package p016e1;

import B.j;
import C.Q;
import C.c0;
import D2.c;
import E2.l;
import J.C0127p;
import J.C0133s0;
import N2.o;
import V.b;
import V.h;
import V.n;
import V.p;
import V.q;
import android.view.View;
import androidx.compose.ui.draw.a;
import androidx.media3.common.C;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.RendererCapabilities;
import h3.m;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import k3.e;
import p013d1.AbstractC0551d;
import p022g.d;
import p064q2.y;
import p065r.C0724m;
import p067r2.x;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.InterfaceC0781e;
import p072t.InterfaceC0783g;
import p072t.Z;
import p076u.w;
import p076u.z;
import p077u0.AbstractC0807f;
import p077u0.InterfaceC0814m;
import p084w.i;
import p088x1.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final void a(q qVar, c cVar, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-932836462);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(qVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(cVar) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            AbstractC0778b.b(c0127p, a.a(qVar, cVar));
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new Q(i4, 6, qVar, cVar);
        }
    }

    public static final void b(q qVar, w wVar, Z z3, boolean z4, InterfaceC0783g interfaceC0783g, V.c cVar, C0724m c0724m, boolean z5, c cVar2, C0127p c0127p, int i4) {
        int i5;
        int i6;
        InterfaceC0783g interfaceC0783g2;
        boolean z6;
        V.c cVar3;
        C0724m c0724mJ;
        boolean z7;
        boolean z8;
        InterfaceC0783g interfaceC0783g3;
        V.c cVar4;
        C0724m c0724m2;
        boolean z9;
        c0127p.X(-740714857);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(qVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(wVar) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.g(z3) ? 256 : 128;
        }
        int i7 = i5 | 3072;
        if ((i4 & 24576) == 0) {
            i7 = i5 | 11264;
        }
        int i8 = 196608 | i7;
        if ((1572864 & i4) == 0) {
            i8 = 720896 | i7;
        }
        int i9 = i8 | 12582912;
        if ((100663296 & i4) == 0) {
            i9 |= c0127p.i(cVar2) ? C.BUFFER_FLAG_NOT_DEPENDED_ON : 33554432;
        }
        if ((38347923 & i9) == 38347922 && c0127p.C()) {
            c0127p.Q();
            z8 = z4;
            interfaceC0783g3 = interfaceC0783g;
            cVar4 = cVar;
            c0724m2 = c0724m;
            z9 = z5;
        } else {
            c0127p.S();
            if ((i4 & 1) == 0 || c0127p.A()) {
                i6 = i9 & (-3727361);
                interfaceC0783g2 = AbstractC0785i.f10861c;
                z6 = true;
                cVar3 = b.f3673p;
                c0724mJ = AbstractC0551d.j(c0127p);
                z7 = false;
            } else {
                c0127p.Q();
                i6 = i9 & (-3727361);
                z7 = z4;
                interfaceC0783g2 = interfaceC0783g;
                cVar3 = cVar;
                c0724mJ = c0724m;
                z6 = z5;
            }
            c0127p.r();
            x.a(qVar, wVar, z3, z7, true, c0724mJ, z6, 0, cVar3, interfaceC0783g2, null, null, cVar2, c0127p, (i6 & 14) | 24576 | (i6 & 112) | (i6 & 896) | (i6 & 7168) | ((i6 >> 3) & 3670016) | ((i6 << 9) & 234881024), (i6 >> 18) & 896, 3200);
            z8 = z7;
            interfaceC0783g3 = interfaceC0783g2;
            cVar4 = cVar3;
            c0724m2 = c0724mJ;
            z9 = z6;
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new p076u.b(qVar, wVar, z3, z8, interfaceC0783g3, cVar4, c0724m2, z9, cVar2, i4, 0);
        }
    }

    public static final void c(q qVar, w wVar, Z z3, boolean z4, InterfaceC0781e interfaceC0781e, h hVar, C0724m c0724m, boolean z5, c cVar, C0127p c0127p, int i4) {
        int i5;
        q qVar2;
        boolean z6;
        w wVarA;
        h hVar2;
        C0724m c0724mJ;
        boolean z7;
        q qVar3;
        w wVar2;
        boolean z8;
        h hVar3;
        C0724m c0724m2;
        boolean z9;
        c0127p.X(-1724297413);
        int i6 = i4 | 6;
        if ((i4 & 48) == 0) {
            i6 = i4 | 22;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= c0127p.g(z3) ? 256 : 128;
        }
        int i7 = i6 | 3072;
        if ((i4 & 24576) == 0) {
            i7 |= c0127p.g(interfaceC0781e) ? 16384 : 8192;
        }
        int i8 = 196608 | i7;
        if ((1572864 & i4) == 0) {
            i8 = 720896 | i7;
        }
        int i9 = 12582912 | i8;
        if ((100663296 & i4) == 0) {
            i9 |= c0127p.i(cVar) ? C.BUFFER_FLAG_NOT_DEPENDED_ON : 33554432;
        }
        if ((38347923 & i9) == 38347922 && c0127p.C()) {
            c0127p.Q();
            qVar3 = qVar;
            wVar2 = wVar;
            z8 = z4;
            hVar3 = hVar;
            c0724m2 = c0724m;
            z9 = z5;
        } else {
            c0127p.S();
            if ((i4 & 1) == 0 || c0127p.A()) {
                i5 = i9 & (-3670129);
                qVar2 = n.f3688a;
                z6 = true;
                wVarA = z.a(c0127p);
                hVar2 = b.f3670m;
                c0724mJ = AbstractC0551d.j(c0127p);
                z7 = false;
            } else {
                c0127p.Q();
                i5 = i9 & (-3670129);
                qVar2 = qVar;
                wVarA = wVar;
                z7 = z4;
                hVar2 = hVar;
                c0724mJ = c0724m;
                z6 = z5;
            }
            c0127p.r();
            x.a(qVar2, wVarA, z3, z7, false, c0724mJ, z6, 0, null, null, hVar2, interfaceC0781e, cVar, c0127p, (i5 & 14) | 24576 | (i5 & 896) | (i5 & 7168) | ((i5 >> 3) & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & 112) | ((i5 >> 18) & 896), 896);
            qVar3 = qVar2;
            wVar2 = wVarA;
            z8 = z7;
            hVar3 = hVar2;
            c0724m2 = c0724mJ;
            z9 = z6;
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new p076u.b(qVar3, wVar2, z3, z8, interfaceC0781e, hVar3, c0724m2, z9, cVar, i4, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0049  */
    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0034 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:18:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:22:0x0053
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object d(p054o0.A r8, w2.a r9) {
        /*
            boolean r0 = r9 instanceof p061q.c
            if (r0 == 0) goto L13
            r0 = r9
            q.c r0 = (p061q.c) r0
            int r1 = r0.f10068f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f10068f = r1
            goto L18
        L13:
            q.c r0 = new q.c
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f10067e
            v2.a r1 = p083v2.a.f12117d
            int r2 = r0.f10068f
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            o0.A r8 = r0.f10066d
            p064q2.a.e(r9)
            goto L41
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            p064q2.a.e(r9)
        L34:
            r0.f10066d = r8
            r0.f10068f = r3
            o0.j r9 = p054o0.j.f9474e
            java.lang.Object r9 = r8.c(r9, r0)
            if (r9 != r1) goto L41
            goto L6e
        L41:
            o0.i r9 = (p054o0.i) r9
            int r2 = r9.f9471b
            r2 = r2 & 66
            if (r2 == 0) goto L34
            java.lang.Object r9 = r9.f9470a
            int r2 = r9.size()
            r4 = 0
            r5 = r4
        L51:
            if (r5 >= r2) goto L6a
            java.lang.Object r6 = r9.get(r5)
            o0.s r6 = (p054o0.s) r6
            boolean r7 = r6.b()
            if (r7 != 0) goto L34
            boolean r7 = r6.f9495h
            if (r7 != 0) goto L34
            boolean r6 = r6.f9491d
            if (r6 == 0) goto L34
            int r5 = r5 + 1
            goto L51
        L6a:
            java.lang.Object r1 = r9.get(r4)
        L6e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p016e1.f.d(o0.A, w2.a):java.lang.Object");
    }

    public static final void e(k3.a aVar, k3.c cVar, String str) {
        e.f8685i.fine(cVar.f8677b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + aVar.f8670a);
    }

    public static p071s2.b f(p071s2.b bVar) {
        bVar.k();
        bVar.f10711f = true;
        return bVar.f10710e > 0 ? bVar : p071s2.b.f10708g;
    }

    public static void g(String str) {
        if (str.length() <= 0) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = str.length();
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = str.charAt(i4);
            if ('!' > cCharAt || cCharAt >= 127) {
                throw new IllegalArgumentException(i3.b.i("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i4), str).toString());
            }
        }
    }

    public static void h(String str, String str2) {
        int length = str.length();
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                StringBuilder sb = new StringBuilder();
                sb.append(i3.b.i("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i4), str2));
                sb.append(i3.b.q(str2) ? "" : ": ".concat(str));
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    public static final String i(long j4) {
        String strH;
        if (j4 <= -999500000) {
            strH = j.h((j4 - ((long) 500000000)) / ((long) 1000000000), " s ", new StringBuilder());
        } else if (j4 <= -999500) {
            strH = j.h((j4 - ((long) 500000)) / ((long) PlaybackException.CUSTOM_ERROR_CODE_BASE), " ms", new StringBuilder());
        } else if (j4 <= 0) {
            strH = j.h((j4 - ((long) 500)) / ((long) 1000), " µs", new StringBuilder());
        } else if (j4 < 999500) {
            strH = j.h((j4 + ((long) 500)) / ((long) 1000), " µs", new StringBuilder());
        } else if (j4 < 999500000) {
            strH = j.h((j4 + ((long) 500000)) / ((long) PlaybackException.CUSTOM_ERROR_CODE_BASE), " ms", new StringBuilder());
        } else {
            strH = j.h((j4 + ((long) 500000000)) / ((long) 1000000000), " s ", new StringBuilder());
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{strH}, 1));
    }

    public static final p088x1.f j(View view) {
        l.e("<this>", view);
        return (p088x1.f) M2.l.e0(M2.l.g0(M2.l.f0(view, g.f12247f), g.f12248g));
    }

    public static String k(d dVar) {
        if (dVar instanceof p022g.c) {
            return "image/*";
        }
        if (dVar instanceof p022g.b) {
            return null;
        }
        throw new B1.c();
    }

    public static List l(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        l.d("singletonList(...)", listSingletonList);
        return listSingletonList;
    }

    public static m m(String... strArr) {
        if (strArr.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
        String[] strArr2 = (String[]) strArr.clone();
        int length = strArr2.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5++) {
            String str = strArr2[i5];
            if (str == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            strArr2[i5] = o.b1(str).toString();
        }
        int iK = x.k(0, strArr2.length - 1, 2);
        if (iK >= 0) {
            while (true) {
                String str2 = strArr2[i4];
                String str3 = strArr2[i4 + 1];
                g(str2);
                h(str3, str2);
                if (i4 == iK) {
                    break;
                }
                i4 += 2;
            }
        }
        return new m(strArr2);
    }

    public static p051n1.b n(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j4;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i4 = byteBufferDuplicate.getShort() & 65535;
        if (i4 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i5 = 0;
        while (true) {
            if (i5 >= i4) {
                j4 = -1;
                break;
            }
            int i6 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j4 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i6) {
                break;
            }
            i5++;
        }
        if (j4 != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j4 - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j5 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            for (int i7 = 0; i7 < j5; i7++) {
                int i8 = byteBufferDuplicate.getInt();
                long j6 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i8 || 1701669481 == i8) {
                    byteBufferDuplicate.position((int) (j6 + j4));
                    p051n1.b bVar = new p051n1.b();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    bVar.f9136g = byteBufferDuplicate;
                    bVar.f9133d = iPosition;
                    int i9 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    bVar.f9134e = i9;
                    bVar.f9135f = ((ByteBuffer) bVar.f9136g).getShort(i9);
                    return bVar;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    public static final Object p(InterfaceC0814m interfaceC0814m, p005b0.d dVar, w2.c cVar) {
        p084w.a aVar;
        Object objP0;
        boolean z3 = ((p) interfaceC0814m).f3689d.f3701p;
        y yVar = y.f10150a;
        if (!z3) {
            return yVar;
        }
        p077u0.Z zU = AbstractC0807f.u(interfaceC0814m);
        if (((p) interfaceC0814m).f3689d.f3701p) {
            p084w.a jVar = (p084w.a) AbstractC0807f.j(interfaceC0814m, i.f12198s);
            if (jVar == null) {
                jVar = new p084w.j(interfaceC0814m);
            }
            aVar = jVar;
        } else {
            aVar = null;
        }
        return (aVar != null && (objP0 = aVar.p0(zU, new c0(dVar, zU, 12), cVar)) == p083v2.a.f12117d) ? objP0 : yVar;
    }

    public static void q(Object[] objArr, int i4) {
        l.e("array", objArr);
        if (i4 < objArr.length) {
            objArr[i4] = null;
        }
    }

    public abstract void o();
}
