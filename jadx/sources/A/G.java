package A;

import C.X;
import G.AbstractC0074j;
import G.C0076l;
import I0.C0091h;
import J.C0103d;
import J.C0116j0;
import J.W;
import J.X0;
import T2.C0187a;
import T2.InterfaceC0192f;
import T2.InterfaceC0193g;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.ar.music.app.MainActivity;
import com.ar.music.app.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p009c0.C0518u;
import p013d1.C0555h;
import p077u0.AbstractC0807f;
import p090y.P;

/* JADX INFO: loaded from: classes.dex */
public class G implements N1.i, p044l2.e, InterfaceC0192f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f29d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f30e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ G(int i4, Object obj) {
        this.f29d = i4;
        this.f30e = obj;
    }

    public static P1.p r(K1.j jVar, P1.i iVar, N1.b bVar, N1.c cVar) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(iVar.f2832a.getResources(), cVar.f2598a);
        H1.f fVar = H1.f.f1464d;
        Map map = cVar.f2599b;
        Object obj = map.get("coil#disk_cache_key");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("coil#is_sampled");
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Bitmap.Config config = S1.e.f3160a;
        return new P1.p(bitmapDrawable, iVar, fVar, bVar, str, zBooleanValue, jVar != null && jVar.f2459g);
    }

    /* JADX DEBUG: Duplicate block (B:72:0x015a) to fix multi-entry loop: BACK_EDGE: B:72:0x015a -> B:73:0x015b */
    /* JADX WARN: Code duplicated, block: B:153:0x0280  */
    /* JADX WARN: Code duplicated, block: B:205:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:207:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:209:0x0401  */
    /* JADX WARN: Code duplicated, block: B:211:0x0408  */
    /* JADX WARN: Code duplicated, block: B:215:0x0415  */
    /* JADX WARN: Code duplicated, block: B:361:0x0429 A[ADDED_TO_REGION, EDGE_INSN: B:361:0x0429->B:219:0x0429 BREAK  A[LOOP:4: B:24:0x0053->B:363:0x0053], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x015b, code lost:
    
        r6 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList t(A.G r38, java.lang.String r39) {
        /*
            r0 = r38
            r1 = r39
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r3 = r39.length()
            r5 = 0
        Le:
            r6 = 32
            if (r5 >= r3) goto L1f
            char r7 = r1.charAt(r5)
            int r7 = E2.l.f(r7, r6)
            if (r7 > 0) goto L1f
            int r5 = r5 + 1
            goto Le
        L1f:
            if (r3 <= r5) goto L30
            int r7 = r3 + (-1)
            char r7 = r1.charAt(r7)
            int r7 = E2.l.f(r7, r6)
            if (r7 > 0) goto L30
            int r3 = r3 + (-1)
            goto L1f
        L30:
            r7 = 0
        L31:
            if (r5 >= r3) goto L702
        L33:
            int r8 = r5 + 1
            char r5 = r1.charAt(r5)
            r9 = r5 | 32
            int r10 = r9 + (-97)
            int r11 = r9 + (-122)
            int r11 = r11 * r10
            r10 = 101(0x65, float:1.42E-43)
            if (r11 > 0) goto L47
            if (r9 == r10) goto L47
            goto L4a
        L47:
            if (r8 < r3) goto L6f4
            r5 = 0
        L4a:
            if (r5 == 0) goto L6ec
            r9 = r5 | 32
            r11 = 122(0x7a, float:1.71E-43)
            if (r9 == r11) goto L42b
            r7 = 0
        L53:
            if (r8 >= r3) goto L62
            char r9 = r1.charAt(r8)
            int r9 = E2.l.f(r9, r6)
            if (r9 > 0) goto L62
            int r8 = r8 + 1
            goto L53
        L62:
            r14 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r9 = 2143289344(0x7fc00000, float:NaN)
            if (r8 != r3) goto L7f
            r17 = r5
            long r4 = (long) r8
            long r4 = r4 << r6
            int r8 = java.lang.Float.floatToRawIntBits(r9)
        L73:
            long r8 = (long) r8
            long r8 = r8 & r14
            long r4 = r4 | r8
            r33 = r2
            r9 = r3
            r2 = r6
            r32 = r7
            r7 = r14
            goto L3d7
        L7f:
            r17 = r5
            char r4 = r1.charAt(r8)
            r5 = 45
            if (r4 != r5) goto L8c
            r18 = 1
            goto L8e
        L8c:
            r18 = 0
        L8e:
            r13 = 10
            r11 = 46
            if (r18 == 0) goto Lb2
            int r4 = r8 + 1
            if (r4 != r3) goto L9f
            long r4 = (long) r4
            long r4 = r4 << r6
            int r8 = java.lang.Float.floatToRawIntBits(r9)
            goto L73
        L9f:
            char r12 = r1.charAt(r4)
            int r5 = r12 + (-48)
            char r5 = (char) r5
            if (r5 >= r13) goto La9
            goto Lb4
        La9:
            if (r12 == r11) goto Lb4
            long r4 = (long) r4
            long r4 = r4 << r6
            int r8 = java.lang.Float.floatToRawIntBits(r9)
            goto L73
        Lb2:
            r12 = r4
            r4 = r8
        Lb4:
            int r5 = r39.length()
            r22 = 0
            r10 = r4
            r25 = r22
        Lbd:
            r27 = 10
            if (r10 == r3) goto Ldb
            int r14 = r12 + (-48)
            char r15 = (char) r14
            if (r15 >= r13) goto Ldb
            long r25 = r25 * r27
            long r14 = (long) r14
            long r25 = r25 + r14
            int r10 = r10 + 1
            if (r10 >= r5) goto Ld4
            char r12 = r1.charAt(r10)
            goto Ld5
        Ld4:
            r12 = 0
        Ld5:
            r14 = 4294967295(0xffffffff, double:2.1219957905E-314)
            goto Lbd
        Ldb:
            int r14 = r10 - r4
            r15 = 48
            r29 = 16
            if (r10 == r3) goto L17c
            if (r12 != r11) goto L17c
            int r12 = r10 + 1
            r11 = r12
        Le8:
            int r9 = r3 - r11
            r13 = 4
            if (r9 < r13) goto L14f
            char r9 = r1.charAt(r11)
            r32 = r7
            long r6 = (long) r9
            int r9 = r11 + 1
            char r9 = r1.charAt(r9)
            r33 = r14
            long r13 = (long) r9
            long r13 = r13 << r29
            long r6 = r6 | r13
            int r9 = r11 + 2
            char r9 = r1.charAt(r9)
            long r13 = (long) r9
            r9 = 32
            long r34 = r13 << r9
            long r6 = r6 | r34
            int r9 = r11 + 3
            char r9 = r1.charAt(r9)
            long r13 = (long) r9
            long r13 = r13 << r15
            long r6 = r6 | r13
            r13 = 13511005043687472(0x30003000300030, double:8.90070286343755E-308)
            long r13 = r6 - r13
            r35 = 19703549022044230(0x46004600460046, double:2.447700077935472E-307)
            long r6 = r6 + r35
            long r6 = r6 | r13
            r35 = -35747867511423104(0xff80ff80ff80ff80, double:-1.4920556421249022E306)
            long r6 = r6 & r35
            int r6 = (r6 > r22 ? 1 : (r6 == r22 ? 0 : -1))
            if (r6 == 0) goto L132
            r6 = -1
            goto L13b
        L132:
            r6 = 281475406208040961(0x3e80064000a0001, double:7.696495802097085E-290)
            long r13 = r13 * r6
            long r6 = r13 >>> r15
            int r6 = (int) r6
        L13b:
            if (r6 < 0) goto L153
            r13 = 10000(0x2710, double:4.9407E-320)
            long r25 = r25 * r13
            long r6 = (long) r6
            long r25 = r25 + r6
            int r11 = r11 + 4
            r7 = r32
            r14 = r33
            r6 = 32
            r13 = 10
            goto Le8
        L14f:
            r32 = r7
            r33 = r14
        L153:
            if (r11 >= r5) goto L15a
            char r6 = r1.charAt(r11)
            goto L15b
        L15a:
            r6 = 0
        L15b:
            if (r11 == r3) goto L172
            int r7 = r6 + (-48)
            char r9 = (char) r7
            r13 = 10
            if (r9 >= r13) goto L172
            long r25 = r25 * r27
            long r6 = (long) r7
            long r25 = r25 + r6
            int r11 = r11 + 1
            if (r11 >= r5) goto L15a
            char r6 = r1.charAt(r11)
            goto L15b
        L172:
            int r7 = r12 - r11
            int r14 = r33 - r7
            r37 = r12
            r12 = r6
            r6 = r37
            goto L185
        L17c:
            r32 = r7
            r33 = r14
            r6 = r10
            r11 = r6
            r14 = r33
            r7 = 0
        L185:
            if (r14 != 0) goto L1a4
            long r4 = (long) r11
            r9 = 32
            long r4 = r4 << r9
            r6 = 2143289344(0x7fc00000, float:NaN)
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r6 = (long) r6
            r10 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r10
            long r4 = r4 | r6
            r33 = r2
            r2 = r9
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r9 = r3
            goto L3d7
        L1a4:
            r9 = 32
            r12 = r12 | r9
            r13 = 101(0x65, float:1.42E-43)
            if (r12 != r13) goto L1f9
            int r12 = r11 + 1
            if (r12 >= r5) goto L1b8
            char r24 = r1.charAt(r12)
            r13 = r24
            r9 = 45
            goto L1bb
        L1b8:
            r9 = 45
            r13 = 0
        L1bb:
            if (r13 != r9) goto L1bf
            r9 = 1
            goto L1c0
        L1bf:
            r9 = 0
        L1c0:
            if (r9 != 0) goto L1c6
            r15 = 43
            if (r13 != r15) goto L1c8
        L1c6:
            int r12 = r11 + 2
        L1c8:
            char r13 = r1.charAt(r12)
            r15 = 0
        L1cd:
            if (r12 == r3) goto L1f1
            r31 = 48
            int r13 = r13 + (-48)
            r33 = r2
            char r2 = (char) r13
            r0 = 10
            if (r2 >= r0) goto L1f3
            r2 = 1024(0x400, float:1.435E-42)
            if (r15 >= r2) goto L1e1
            int r15 = r15 * 10
            int r15 = r15 + r13
        L1e1:
            int r12 = r12 + 1
            if (r12 >= r5) goto L1eb
            char r2 = r1.charAt(r12)
            r13 = r2
            goto L1ec
        L1eb:
            r13 = 0
        L1ec:
            r0 = r38
            r2 = r33
            goto L1cd
        L1f1:
            r33 = r2
        L1f3:
            if (r9 == 0) goto L1f7
            int r0 = -r15
            r15 = r0
        L1f7:
            int r7 = r7 + r15
            goto L1fd
        L1f9:
            r33 = r2
            r12 = r11
            r15 = 0
        L1fd:
            r0 = 19
            if (r14 <= r0) goto L280
            char r2 = r1.charAt(r4)
            r9 = r4
        L206:
            if (r12 == r3) goto L225
            r13 = 48
            r0 = 46
            if (r2 == r13) goto L214
            if (r2 != r0) goto L211
            goto L214
        L211:
            r0 = 19
            goto L225
        L214:
            if (r2 != r13) goto L218
            int r14 = r14 + (-1)
        L218:
            r2 = 1
            int r9 = r9 + r2
            if (r9 >= r5) goto L221
            char r2 = r1.charAt(r9)
            goto L222
        L221:
            r2 = 0
        L222:
            r0 = 19
            goto L206
        L225:
            if (r14 <= r0) goto L280
            char r0 = r1.charAt(r4)
            r9 = r3
            r13 = r22
        L22e:
            r2 = 1000000000000000000(0xde0b6b3a7640000, double:7.832953389245686E-242)
            if (r4 == r10) goto L24d
            int r7 = java.lang.Long.compareUnsigned(r13, r2)
            if (r7 >= 0) goto L24d
            long r13 = r13 * r27
            r2 = 48
            int r0 = r0 - r2
            long r2 = (long) r0
            long r13 = r13 + r2
            int r4 = r4 + 1
            if (r4 >= r5) goto L24b
            char r0 = r1.charAt(r4)
            goto L22e
        L24b:
            r0 = 0
            goto L22e
        L24d:
            int r0 = java.lang.Long.compareUnsigned(r13, r2)
            if (r0 < 0) goto L258
            int r10 = r10 - r4
            int r7 = r10 + r15
        L256:
            r0 = 1
            goto L284
        L258:
            char r0 = r1.charAt(r6)
            r4 = r6
        L25d:
            if (r4 == r11) goto L27c
            int r7 = java.lang.Long.compareUnsigned(r13, r2)
            if (r7 >= 0) goto L27c
            long r13 = r13 * r27
            r7 = 48
            int r0 = r0 - r7
            long r2 = (long) r0
            long r13 = r13 + r2
            int r4 = r4 + 1
            if (r4 >= r5) goto L275
            char r0 = r1.charAt(r4)
            goto L276
        L275:
            r0 = 0
        L276:
            r2 = 1000000000000000000(0xde0b6b3a7640000, double:7.832953389245686E-242)
            goto L25d
        L27c:
            int r6 = r6 - r4
            int r7 = r6 + r15
            goto L256
        L280:
            r9 = r3
            r13 = r25
            r0 = 0
        L284:
            r2 = -10
            if (r2 > r7) goto L2c1
            r2 = 11
            if (r7 >= r2) goto L2c1
            if (r0 != 0) goto L2c1
            r2 = 16777216(0x1000000, double:8.289046E-317)
            int r0 = java.lang.Long.compareUnsigned(r13, r2)
            if (r0 > 0) goto L2c1
            float r0 = (float) r13
            float[] r2 = p031i0.AbstractC0617b.f8438a
            if (r7 >= 0) goto L2a1
            int r3 = -r7
            r2 = r2[r3]
            float r0 = r0 / r2
            goto L2a4
        L2a1:
            r2 = r2[r7]
            float r0 = r0 * r2
        L2a4:
            if (r18 == 0) goto L2a7
            float r0 = -r0
        L2a7:
            long r2 = (long) r12
            r4 = 32
            long r2 = r2 << r4
            int r0 = java.lang.Float.floatToRawIntBits(r0)
        L2af:
            long r5 = (long) r0
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r7
            long r2 = r2 | r5
            r4 = r2
        L2b8:
            r2 = 32
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            goto L3d7
        L2c1:
            int r0 = (r13 > r22 ? 1 : (r13 == r22 ? 0 : -1))
            if (r0 != 0) goto L2d4
            if (r18 == 0) goto L2ca
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L2cb
        L2ca:
            r0 = 0
        L2cb:
            long r2 = (long) r12
            r4 = 32
            long r2 = r2 << r4
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            goto L2af
        L2d4:
            r0 = -126(0xffffffffffffff82, float:NaN)
            java.lang.String r2 = "this as java.lang.String…ing(startIndex, endIndex)"
            if (r0 > r7) goto L3ba
            r0 = 128(0x80, float:1.8E-43)
            if (r7 >= r0) goto L3ba
            long[] r0 = p031i0.AbstractC0617b.f8439b
            int r3 = r7 + 325
            r5 = r0[r3]
            int r0 = java.lang.Long.numberOfLeadingZeros(r13)
            long r10 = r13 << r0
            r13 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r25 = r10 & r13
            r3 = 32
            long r10 = r10 >>> r3
            long r27 = r5 & r13
            long r4 = r5 >>> r3
            long r30 = r10 * r4
            long r4 = r4 * r25
            long r10 = r10 * r27
            long r25 = r25 * r27
            long r25 = r25 >>> r3
            long r10 = r10 + r25
            long r25 = r4 & r13
            long r10 = r10 + r25
            long r10 = r10 >>> r3
            long r30 = r30 + r10
            long r4 = r4 >>> r3
            long r30 = r30 + r4
            r4 = 63
            long r5 = r30 >>> r4
            int r5 = (int) r5
            int r6 = r5 + 9
            long r10 = r30 >>> r6
            r6 = 1
            r5 = r5 ^ r6
            int r0 = r0 + r5
            r5 = 511(0x1ff, double:2.525E-321)
            long r13 = r30 & r5
            int r5 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
            if (r5 == 0) goto L32f
            int r5 = (r13 > r22 ? 1 : (r13 == r22 ? 0 : -1))
            r13 = 1
            if (r5 != 0) goto L337
            r5 = 3
            long r5 = r5 & r10
            int r5 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r5 != 0) goto L337
        L32f:
            r3 = 32
            r10 = 4294967295(0xffffffff, double:2.1219957905E-314)
            goto L3a4
        L337:
            long r10 = r10 + r13
            r5 = 1
            long r10 = r10 >>> r5
            r5 = 9007199254740992(0x20000000000000, double:4.450147717014403E-308)
            int r5 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r5 < 0) goto L344
            int r0 = r0 + (-1)
            r10 = 4503599627370496(0x10000000000000, double:2.2250738585072014E-308)
        L344:
            r5 = -4503599627370497(0xffefffffffffffff, double:-1.7976931348623157E308)
            long r5 = r5 & r10
            r10 = 217706(0x3526a, double:1.07561E-318)
            long r13 = (long) r7
            long r13 = r13 * r10
            long r10 = r13 >> r29
            r7 = 1024(0x400, float:1.435E-42)
            long r13 = (long) r7
            long r10 = r10 + r13
            long r13 = (long) r4
            long r10 = r10 + r13
            long r13 = (long) r0
            long r10 = r10 - r13
            r13 = 1
            int r0 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r0 < 0) goto L365
            r13 = 2046(0x7fe, double:1.011E-320)
            int r0 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r0 <= 0) goto L36d
        L365:
            r3 = 32
            r10 = 4294967295(0xffffffff, double:2.1219957905E-314)
            goto L391
        L36d:
            r0 = 52
            long r7 = r10 << r0
            long r4 = r5 | r7
            if (r18 == 0) goto L377
            r22 = -9223372036854775808
        L377:
            long r4 = r4 | r22
            double r4 = java.lang.Double.longBitsToDouble(r4)
            float r0 = (float) r4
            long r4 = (long) r12
            r3 = 32
            long r4 = r4 << r3
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r6 = (long) r0
            r10 = 4294967295(0xffffffff, double:2.1219957905E-314)
        L38c:
            long r6 = r6 & r10
            long r4 = r4 | r6
            r2 = r3
            r7 = r10
            goto L3d7
        L391:
            java.lang.String r0 = r1.substring(r8, r12)
            E2.l.d(r2, r0)
            float r0 = java.lang.Float.parseFloat(r0)
            long r4 = (long) r12
            long r4 = r4 << r3
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r6 = (long) r0
            goto L38c
        L3a4:
            java.lang.String r0 = r1.substring(r8, r12)
            E2.l.d(r2, r0)
            float r0 = java.lang.Float.parseFloat(r0)
            long r4 = (long) r12
            long r4 = r4 << r3
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r6 = (long) r0
            long r6 = r6 & r10
            long r4 = r4 | r6
            goto L2b8
        L3ba:
            java.lang.String r0 = r1.substring(r8, r12)
            E2.l.d(r2, r0)
            float r0 = java.lang.Float.parseFloat(r0)
            long r4 = (long) r12
            r2 = 32
            long r3 = r4 << r2
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r5 = (long) r0
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r7
            long r4 = r3 | r5
        L3d7:
            long r10 = r4 >>> r2
            int r0 = (int) r10
            long r3 = r4 & r7
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            boolean r4 = java.lang.Float.isNaN(r3)
            if (r4 != 0) goto L401
            r4 = r38
            java.lang.Object r5 = r4.f30e
            float[] r5 = (float[]) r5
            int r7 = r32 + 1
            r5[r32] = r3
            int r6 = r5.length
            if (r7 < r6) goto L3ff
            int r6 = r7 * 2
            float[] r6 = new float[r6]
            r4.f30e = r6
            int r8 = r5.length
            r10 = 0
            java.lang.System.arraycopy(r5, r10, r6, r10, r8)
        L3ff:
            r8 = r0
            goto L406
        L401:
            r4 = r38
            r8 = r0
            r7 = r32
        L406:
            if (r8 >= r9) goto L413
            char r0 = r1.charAt(r8)
            r5 = 44
            if (r0 != r5) goto L413
            int r8 = r8 + 1
            goto L406
        L413:
            if (r8 >= r9) goto L429
            boolean r0 = java.lang.Float.isNaN(r3)
            if (r0 == 0) goto L41c
            goto L429
        L41c:
            r6 = r2
            r0 = r4
            r3 = r9
            r5 = r17
            r2 = r33
            r10 = 101(0x65, float:1.42E-43)
            r11 = 122(0x7a, float:1.71E-43)
            goto L53
        L429:
            r5 = r8
            goto L433
        L42b:
            r4 = r0
            r33 = r2
            r9 = r3
            r17 = r5
            r2 = r6
            goto L429
        L433:
            java.lang.Object r0 = r4.f30e
            float[] r0 = (float[]) r0
            r3 = r17
            r6 = 122(0x7a, float:1.71E-43)
            if (r3 != r6) goto L43e
            goto L442
        L43e:
            r6 = 90
            if (r3 != r6) goto L44c
        L442:
            i0.j r0 = p031i0.C0625j.f8520c
            r6 = r33
            r6.add(r0)
        L449:
            r11 = 0
            goto L6cf
        L44c:
            r6 = r33
            r8 = 109(0x6d, float:1.53E-43)
            r10 = 2
            if (r3 != r8) goto L478
            int r3 = r7 + (-2)
            if (r3 < 0) goto L449
            i0.v r8 = new i0.v
            r11 = 0
            r12 = r0[r11]
            r11 = 1
            r11 = r0[r11]
            r8.<init>(r12, r11)
            r6.add(r8)
        L465:
            if (r10 > r3) goto L449
            i0.u r8 = new i0.u
            r11 = r0[r10]
            int r12 = r10 + 1
            r12 = r0[r12]
            r8.<init>(r11, r12)
            r6.add(r8)
            int r10 = r10 + 2
            goto L465
        L478:
            r8 = 77
            if (r3 != r8) goto L4a1
            int r3 = r7 + (-2)
            if (r3 < 0) goto L449
            i0.n r8 = new i0.n
            r11 = 0
            r12 = r0[r11]
            r13 = 1
            r13 = r0[r13]
            r8.<init>(r12, r13)
            r6.add(r8)
        L48e:
            if (r10 > r3) goto L6cf
            i0.m r8 = new i0.m
            r12 = r0[r10]
            int r13 = r10 + 1
            r13 = r0[r13]
            r8.<init>(r12, r13)
            r6.add(r8)
            int r10 = r10 + 2
            goto L48e
        L4a1:
            r11 = 0
            r13 = 1
            r8 = 108(0x6c, float:1.51E-43)
            if (r3 != r8) goto L4bd
            int r3 = r7 + (-2)
            r10 = r11
        L4aa:
            if (r10 > r3) goto L6cf
            i0.u r8 = new i0.u
            r12 = r0[r10]
            int r13 = r10 + 1
            r13 = r0[r13]
            r8.<init>(r12, r13)
            r6.add(r8)
            int r10 = r10 + 2
            goto L4aa
        L4bd:
            r8 = 76
            if (r3 != r8) goto L4d7
            int r3 = r7 + (-2)
            r10 = r11
        L4c4:
            if (r10 > r3) goto L6cf
            i0.m r8 = new i0.m
            r12 = r0[r10]
            int r13 = r10 + 1
            r13 = r0[r13]
            r8.<init>(r12, r13)
            r6.add(r8)
            int r10 = r10 + 2
            goto L4c4
        L4d7:
            r8 = 104(0x68, float:1.46E-43)
            if (r3 != r8) goto L4ed
            int r3 = r7 + (-1)
            r10 = r11
        L4de:
            if (r10 > r3) goto L6cf
            i0.t r8 = new i0.t
            r12 = r0[r10]
            r8.<init>(r12)
            r6.add(r8)
            int r10 = r10 + 1
            goto L4de
        L4ed:
            r8 = 72
            if (r3 != r8) goto L503
            int r3 = r7 + (-1)
            r10 = r11
        L4f4:
            if (r10 > r3) goto L6cf
            i0.l r8 = new i0.l
            r12 = r0[r10]
            r8.<init>(r12)
            r6.add(r8)
            int r10 = r10 + 1
            goto L4f4
        L503:
            r8 = 118(0x76, float:1.65E-43)
            if (r3 != r8) goto L519
            int r3 = r7 + (-1)
            r10 = r11
        L50a:
            if (r10 > r3) goto L6cf
            i0.z r8 = new i0.z
            r12 = r0[r10]
            r8.<init>(r12)
            r6.add(r8)
            int r10 = r10 + 1
            goto L50a
        L519:
            r8 = 86
            if (r3 != r8) goto L52f
            int r3 = r7 + (-1)
            r10 = r11
        L520:
            if (r10 > r3) goto L6cf
            i0.A r8 = new i0.A
            r12 = r0[r10]
            r8.<init>(r12)
            r6.add(r8)
            int r10 = r10 + 1
            goto L520
        L52f:
            r8 = 99
            if (r3 != r8) goto L55a
            int r3 = r7 + (-6)
            r10 = r11
        L536:
            if (r10 > r3) goto L6cf
            i0.s r8 = new i0.s
            r13 = r0[r10]
            int r12 = r10 + 1
            r14 = r0[r12]
            int r12 = r10 + 2
            r15 = r0[r12]
            int r12 = r10 + 3
            r16 = r0[r12]
            int r12 = r10 + 4
            r17 = r0[r12]
            int r12 = r10 + 5
            r18 = r0[r12]
            r12 = r8
            r12.<init>(r13, r14, r15, r16, r17, r18)
            r6.add(r8)
            int r10 = r10 + 6
            goto L536
        L55a:
            r8 = 67
            if (r3 != r8) goto L585
            int r3 = r7 + (-6)
            r10 = r11
        L561:
            if (r10 > r3) goto L6cf
            i0.k r8 = new i0.k
            r13 = r0[r10]
            int r12 = r10 + 1
            r14 = r0[r12]
            int r12 = r10 + 2
            r15 = r0[r12]
            int r12 = r10 + 3
            r16 = r0[r12]
            int r12 = r10 + 4
            r17 = r0[r12]
            int r12 = r10 + 5
            r18 = r0[r12]
            r12 = r8
            r12.<init>(r13, r14, r15, r16, r17, r18)
            r6.add(r8)
            int r10 = r10 + 6
            goto L561
        L585:
            r8 = 115(0x73, float:1.61E-43)
            if (r3 != r8) goto L5a7
            int r3 = r7 + (-4)
            r10 = r11
        L58c:
            if (r10 > r3) goto L6cf
            i0.x r8 = new i0.x
            r12 = r0[r10]
            int r13 = r10 + 1
            r13 = r0[r13]
            int r14 = r10 + 2
            r14 = r0[r14]
            int r15 = r10 + 3
            r15 = r0[r15]
            r8.<init>(r12, r13, r14, r15)
            r6.add(r8)
            int r10 = r10 + 4
            goto L58c
        L5a7:
            r8 = 83
            if (r3 != r8) goto L5c9
            int r3 = r7 + (-4)
            r10 = r11
        L5ae:
            if (r10 > r3) goto L6cf
            i0.p r8 = new i0.p
            r12 = r0[r10]
            int r13 = r10 + 1
            r13 = r0[r13]
            int r14 = r10 + 2
            r14 = r0[r14]
            int r15 = r10 + 3
            r15 = r0[r15]
            r8.<init>(r12, r13, r14, r15)
            r6.add(r8)
            int r10 = r10 + 4
            goto L5ae
        L5c9:
            r8 = 113(0x71, float:1.58E-43)
            if (r3 != r8) goto L5eb
            int r3 = r7 + (-4)
            r10 = r11
        L5d0:
            if (r10 > r3) goto L6cf
            i0.w r8 = new i0.w
            r12 = r0[r10]
            int r13 = r10 + 1
            r13 = r0[r13]
            int r14 = r10 + 2
            r14 = r0[r14]
            int r15 = r10 + 3
            r15 = r0[r15]
            r8.<init>(r12, r13, r14, r15)
            r6.add(r8)
            int r10 = r10 + 4
            goto L5d0
        L5eb:
            r8 = 81
            if (r3 != r8) goto L60d
            int r3 = r7 + (-4)
            r10 = r11
        L5f2:
            if (r10 > r3) goto L6cf
            i0.o r8 = new i0.o
            r12 = r0[r10]
            int r13 = r10 + 1
            r13 = r0[r13]
            int r14 = r10 + 2
            r14 = r0[r14]
            int r15 = r10 + 3
            r15 = r0[r15]
            r8.<init>(r12, r13, r14, r15)
            r6.add(r8)
            int r10 = r10 + 4
            goto L5f2
        L60d:
            r8 = 116(0x74, float:1.63E-43)
            if (r3 != r8) goto L627
            int r3 = r7 + (-2)
            r10 = r11
        L614:
            if (r10 > r3) goto L6cf
            i0.y r8 = new i0.y
            r12 = r0[r10]
            int r13 = r10 + 1
            r13 = r0[r13]
            r8.<init>(r12, r13)
            r6.add(r8)
            int r10 = r10 + 2
            goto L614
        L627:
            r8 = 84
            if (r3 != r8) goto L641
            int r3 = r7 + (-2)
            r10 = r11
        L62e:
            if (r10 > r3) goto L6cf
            i0.q r8 = new i0.q
            r12 = r0[r10]
            int r13 = r10 + 1
            r13 = r0[r13]
            r8.<init>(r12, r13)
            r6.add(r8)
            int r10 = r10 + 2
            goto L62e
        L641:
            r8 = 97
            if (r3 != r8) goto L688
            int r3 = r7 + (-7)
            r10 = r11
        L648:
            if (r10 > r3) goto L6cf
            i0.r r8 = new i0.r
            r20 = r0[r10]
            int r12 = r10 + 1
            r21 = r0[r12]
            int r12 = r10 + 2
            r22 = r0[r12]
            int r12 = r10 + 3
            r12 = r0[r12]
            r14 = 0
            int r12 = java.lang.Float.compare(r12, r14)
            if (r12 == 0) goto L664
            r23 = r13
            goto L666
        L664:
            r23 = r11
        L666:
            int r12 = r10 + 4
            r12 = r0[r12]
            int r12 = java.lang.Float.compare(r12, r14)
            if (r12 == 0) goto L673
            r24 = r13
            goto L675
        L673:
            r24 = r11
        L675:
            int r12 = r10 + 5
            r25 = r0[r12]
            int r12 = r10 + 6
            r26 = r0[r12]
            r19 = r8
            r19.<init>(r20, r21, r22, r23, r24, r25, r26)
            r6.add(r8)
            int r10 = r10 + 7
            goto L648
        L688:
            r8 = 65
            if (r3 != r8) goto L6d8
            int r3 = r7 + (-7)
            r10 = r11
        L68f:
            if (r10 > r3) goto L6cf
            i0.i r8 = new i0.i
            r20 = r0[r10]
            int r12 = r10 + 1
            r21 = r0[r12]
            int r12 = r10 + 2
            r22 = r0[r12]
            int r12 = r10 + 3
            r12 = r0[r12]
            r14 = 0
            int r12 = java.lang.Float.compare(r12, r14)
            if (r12 == 0) goto L6ab
            r23 = r13
            goto L6ad
        L6ab:
            r23 = r11
        L6ad:
            int r12 = r10 + 4
            r12 = r0[r12]
            int r12 = java.lang.Float.compare(r12, r14)
            if (r12 == 0) goto L6ba
            r24 = r13
            goto L6bc
        L6ba:
            r24 = r11
        L6bc:
            int r12 = r10 + 5
            r25 = r0[r12]
            int r12 = r10 + 6
            r26 = r0[r12]
            r19 = r8
            r19.<init>(r20, r21, r22, r23, r24, r25, r26)
            r6.add(r8)
            int r10 = r10 + 7
            goto L68f
        L6cf:
            r0 = r4
            r3 = r9
        L6d1:
            r37 = r6
            r6 = r2
            r2 = r37
            goto L31
        L6d8:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unknown command for: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L6ec:
            r11 = 0
            r37 = r6
            r6 = r2
            r2 = r37
            r5 = r8
            goto L6d1
        L6f4:
            r11 = 0
            r37 = r6
            r6 = r2
            r2 = r37
            r5 = r8
            r37 = r6
            r6 = r2
            r2 = r37
            goto L33
        L702:
            r6 = r2
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: A.G.t(A.G, java.lang.String):java.util.ArrayList");
    }

    public int A() {
        int iIntValue;
        List list = (List) this.f30e;
        if (!(list.size() > 0)) {
            C0103d.y("Set is empty");
            throw null;
        }
        int iIntValue2 = ((Number) list.get(0)).intValue();
        while (!list.isEmpty() && ((Number) list.get(0)).intValue() == iIntValue2) {
            list.set(0, p067r2.l.N(list));
            list.remove(list.size() - 1);
            int size = list.size();
            int size2 = list.size() >>> 1;
            int i4 = 0;
            while (i4 < size2) {
                int iIntValue3 = ((Number) list.get(i4)).intValue();
                int i5 = (i4 + 1) * 2;
                int i6 = i5 - 1;
                int iIntValue4 = ((Number) list.get(i6)).intValue();
                if (i5 < size && (iIntValue = ((Number) list.get(i5)).intValue()) > iIntValue4) {
                    if (iIntValue <= iIntValue3) {
                        break;
                    }
                    list.set(i4, Integer.valueOf(iIntValue));
                    list.set(i5, Integer.valueOf(iIntValue3));
                    i4 = i5;
                } else {
                    if (iIntValue4 <= iIntValue3) {
                        break;
                    }
                    list.set(i4, Integer.valueOf(iIntValue4));
                    list.set(i6, Integer.valueOf(iIntValue3));
                    i4 = i6;
                }
            }
        }
        return iIntValue2;
    }

    public void B(float f4, float f5) {
        ((C0091h) this.f30e).j().j(f4, f5);
    }

    public void C(J0.w wVar, long j4, boolean z3, C.r rVar) {
        ((X) this.f30e).n(D0.I.b(X.a((X) this.f30e, wVar, j4, z3, false, rVar, false)) ? P.f12356f : P.f12355e);
    }

    @Override // N1.i
    public N1.c a(N1.b bVar) {
        return null;
    }

    @Override // N1.i
    public void b(int i4) {
    }

    public void c(int i4) {
        List list = (List) this.f30e;
        if (list.isEmpty() || !(((Number) list.get(0)).intValue() == i4 || ((Number) list.get(list.size() - 1)).intValue() == i4)) {
            int size = list.size();
            list.add(Integer.valueOf(i4));
            while (size > 0) {
                int i5 = ((size + 1) >>> 1) - 1;
                int iIntValue = ((Number) list.get(i5)).intValue();
                if (i4 <= iIntValue) {
                    break;
                }
                list.set(size, Integer.valueOf(iIntValue));
                size = i5;
            }
            list.set(size, Integer.valueOf(i4));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v4, types: [D2.e, w2.i] */
    @Override // T2.InterfaceC0192f
    public Object collect(InterfaceC0193g interfaceC0193g, p079u2.d dVar) throws Throwable {
        C0187a c0187a;
        Throwable th;
        U2.t tVar;
        if (dVar instanceof C0187a) {
            c0187a = (C0187a) dVar;
            int i4 = c0187a.f3458g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0187a.f3458g = i4 - Integer.MIN_VALUE;
            } else {
                c0187a = new C0187a(this, dVar);
            }
        } else {
            c0187a = new C0187a(this, dVar);
        }
        Object obj = c0187a.f3456e;
        p083v2.a aVar = p083v2.a.f12117d;
        int i5 = c0187a.f3458g;
        p064q2.y yVar = p064q2.y.f10150a;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tVar = c0187a.f3455d;
            try {
                p064q2.a.e(obj);
                tVar.releaseIntercepted();
                return yVar;
            } catch (Throwable th2) {
                th = th2;
                tVar.releaseIntercepted();
                throw th;
            }
        }
        p064q2.a.e(obj);
        U2.t tVar2 = new U2.t(interfaceC0193g, c0187a.getContext());
        try {
            c0187a.f3455d = tVar2;
            c0187a.f3458g = 1;
            Object objInvoke = ((w2.i) this.f30e).invoke(tVar2, c0187a);
            if (objInvoke != aVar) {
                objInvoke = yVar;
            }
            if (objInvoke == aVar) {
                return aVar;
            }
            tVar = tVar2;
            tVar.releaseIntercepted();
            return yVar;
        } catch (Throwable th3) {
            th = th3;
            tVar = tVar2;
            tVar.releaseIntercepted();
            throw th;
        }
    }

    public void d(Object obj, Object obj2) {
        p041l.A a3 = (p041l.A) this.f30e;
        int iD = a3.d(obj);
        boolean z3 = iD < 0;
        Object obj3 = z3 ? null : a3.f8697c[iD];
        if (obj3 != null) {
            if (obj3 instanceof p041l.D) {
                ((p041l.D) obj3).a(obj2);
            } else if (obj3 != obj2) {
                p041l.D d4 = new p041l.D();
                d4.a(obj3);
                d4.a(obj2);
                obj2 = d4;
            }
            obj2 = obj3;
        }
        if (!z3) {
            a3.f8697c[iD] = obj2;
            return;
        }
        int i4 = ~iD;
        a3.f8696b[i4] = obj;
        a3.f8697c[i4] = obj2;
    }

    public I1.j f() {
        I1.e eVarF;
        I1.c cVar = (I1.c) this.f30e;
        I1.h hVar = (I1.h) cVar.f1790d;
        synchronized (hVar) {
            cVar.a(true);
            eVarF = hVar.f(((I1.d) cVar.f1788b).f1791a);
        }
        if (eVarF != null) {
            return new I1.j(eVarF);
        }
        return null;
    }

    @Override // N1.i
    public void h(N1.b bVar, Bitmap bitmap, Map map) {
        ((N1.j) this.f30e).d(bVar, bitmap, map, E1.b.I(bitmap));
    }

    public Object i(SerialDescriptor serialDescriptor, f3.m mVar) {
        E2.l.e("descriptor", serialDescriptor);
        Map map = (Map) ((ConcurrentHashMap) this.f30e).get(serialDescriptor);
        Object obj = map != null ? map.get(mVar) : null;
        if (obj == null) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006c  */
    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    public N1.c k(P1.i iVar, N1.b bVar, Q1.g gVar, Q1.f fVar) {
        N1.c cVarA;
        int i4;
        ?? Equals;
        ?? r10;
        if (!iVar.f2847p.f2785d) {
            return null;
        }
        N1.d dVar = (N1.d) ((F1.l) this.f30e).f1040c.getValue();
        if (dVar != null) {
            cVarA = dVar.f2600a.a(bVar);
            if (cVarA == null) {
                cVarA = dVar.f2601b.a(bVar);
            }
        } else {
            cVarA = null;
        }
        if (cVarA != null) {
            Bitmap bitmap = cVarA.f2598a;
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            if (config != Bitmap.Config.HARDWARE || iVar.f2844m) {
                Object obj = cVarA.f2599b.get("coil#is_sampled");
                Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                if (!E2.l.a(gVar, Q1.g.f2907c)) {
                    String str = (String) bVar.f2597e.get("coil#transformation_size");
                    if (str != null) {
                        Equals = str.equals(gVar.toString());
                    } else {
                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        android.support.v4.media.session.b bVar2 = gVar.f2908a;
                        int i5 = bVar2 instanceof Q1.a ? ((Q1.a) bVar2).f2896i : Integer.MAX_VALUE;
                        android.support.v4.media.session.b bVar3 = gVar.f2909b;
                        int i6 = bVar3 instanceof Q1.a ? ((Q1.a) bVar3).f2896i : Integer.MAX_VALUE;
                        double dR = p3.d.r(width, height, i5, i6, fVar);
                        boolean zA = S1.d.a(iVar);
                        if (zA) {
                            double d4 = dR > 1.0d ? 1.0d : dR;
                            if (Math.abs(((double) i5) - (((double) width) * d4)) <= 1.0d || Math.abs(((double) i6) - (d4 * ((double) height))) <= 1.0d) {
                                Equals = 1;
                            } else {
                                i4 = 1;
                            }
                        } else {
                            if (i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE) {
                                i4 = 1;
                            } else {
                                int iAbs = Math.abs(i5 - width);
                                i4 = 1;
                                if (iAbs <= 1) {
                                }
                            }
                            if (i6 != Integer.MIN_VALUE && i6 != Integer.MAX_VALUE && Math.abs(i6 - height) > i4) {
                            }
                            Equals = i4;
                        }
                        if (!(dR == 1.0d || zA) || (dR > 1.0d && zBooleanValue)) {
                            Equals = 0;
                        } else {
                            Equals = i4;
                        }
                    }
                } else if (zBooleanValue) {
                    Equals = 0;
                } else {
                    Equals = 1;
                }
                r10 = Equals;
            } else {
                r10 = 0;
            }
            if (r10 != 0) {
                return cVarA;
            }
        }
        return null;
    }

    public X0 l() {
        p047m1.h hVarA = p047m1.h.a();
        if (hVarA.b() == 1) {
            return new L0.l(true);
        }
        C0116j0 c0116j0N = C0103d.N(Boolean.FALSE, W.f1975i);
        L0.h hVar = new L0.h(c0116j0N, this);
        hVarA.f8964a.writeLock().lock();
        try {
            if (hVarA.f8966c == 1 || hVarA.f8966c == 2) {
                hVarA.f8967d.post(new p047m1.f(Arrays.asList(hVar), hVarA.f8966c, null));
            } else {
                hVarA.f8965b.add(hVar);
            }
            return c0116j0N;
        } finally {
            hVarA.f8964a.writeLock().unlock();
        }
    }

    public void m() {
        View view = (View) this.f30e;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public void n(float f4, float f5, float f6, float f7) {
        C0091h c0091h = (C0091h) this.f30e;
        p009c0.r rVarJ = c0091h.j();
        long jM = p3.d.m(p005b0.f.e(c0091h.o()) - (f6 + f4), p005b0.f.b(c0091h.o()) - (f7 + f5));
        if (p005b0.f.e(jM) < 0.0f || p005b0.f.b(jM) < 0.0f) {
            throw new IllegalArgumentException("Width and height must be greater than or equal to zero");
        }
        c0091h.z(jM);
        rVarJ.j(f4, f5);
    }

    public void o() {
        TypedValue typedValue = new TypedValue();
        Resources.Theme theme = ((MainActivity) this.f30e).getTheme();
        theme.resolveAttribute(R.attr.windowSplashScreenBackground, typedValue, true);
        if (theme.resolveAttribute(R.attr.windowSplashScreenAnimatedIcon, typedValue, true)) {
            theme.getDrawable(typedValue.resourceId);
        }
        theme.resolveAttribute(R.attr.splashScreenIconSize, typedValue, true);
        y(theme, typedValue);
    }

    public long p() {
        switch (this.f29d) {
            case 2:
                C0076l c0076l = (C0076l) this.f30e;
                long j4 = ((G.C) c0076l.f1223v.f30e).f1053c;
                if (j4 != 16) {
                    return j4;
                }
                G.z zVar = (G.z) AbstractC0807f.i(c0076l, G.B.f1048b);
                if (zVar != null) {
                    long j5 = zVar.f1282a;
                    if (j5 != 16) {
                        return j5;
                    }
                }
                return ((C0518u) AbstractC0807f.i(c0076l, AbstractC0074j.f1217a)).f7301a;
            default:
                return ((G.C) this.f30e).f1053c;
        }
    }

    public N1.b q(P1.i iVar, Object obj, P1.m mVar, F1.c cVar) {
        String strA;
        Map map;
        N1.b bVar = iVar.f2835d;
        if (bVar != null) {
            return bVar;
        }
        List list = ((F1.l) this.f30e).f1044g.f1010c;
        int size = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                strA = null;
                break;
            }
            p064q2.i iVar2 = (p064q2.i) list.get(i4);
            L1.b bVar2 = (L1.b) iVar2.f10128d;
            if (((Class) iVar2.f10129e).isAssignableFrom(obj.getClass())) {
                E2.l.c("null cannot be cast to non-null type coil.key.Keyer<kotlin.Any>", bVar2);
                strA = bVar2.a(obj, mVar);
                if (strA != null) {
                    break;
                }
            }
            i4++;
        }
        if (strA == null) {
            return null;
        }
        Map map2 = iVar.f2857z.f2876d;
        if (map2.isEmpty()) {
            map = p067r2.u.f10571d;
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = map2.entrySet().iterator();
            if (it.hasNext()) {
                ((Map.Entry) it.next()).getValue().getClass();
                throw new ClassCastException();
            }
            map = linkedHashMap;
        }
        iVar.f2839h.getClass();
        return map.isEmpty() ? new N1.b(strA) : new N1.b(strA, p067r2.x.t(map));
    }

    public void s() {
    }

    public boolean u(Object obj, Object obj2) {
        p041l.A a3 = (p041l.A) this.f30e;
        Object objE = a3.e(obj);
        if (objE == null) {
            return false;
        }
        if (!(objE instanceof p041l.D)) {
            if (!objE.equals(obj2)) {
                return false;
            }
            a3.g(obj);
            return true;
        }
        p041l.D d4 = (p041l.D) objE;
        boolean zJ = d4.j(obj2);
        if (zJ && d4.g()) {
            a3.g(obj);
        }
        return zJ;
    }

    public void v(Object obj) {
        boolean zG;
        p041l.A a3 = (p041l.A) this.f30e;
        long[] jArr = a3.f8695a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i4 = 0;
        while (true) {
            long j4 = jArr[i4];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8 - ((~(i4 - length)) >>> 31);
                for (int i6 = 0; i6 < i5; i6++) {
                    if ((255 & j4) < 128) {
                        int i7 = (i4 << 3) + i6;
                        Object obj2 = a3.f8696b[i7];
                        Object obj3 = a3.f8697c[i7];
                        if (obj3 instanceof p041l.D) {
                            E2.l.c("null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScope$lambda$3>", obj3);
                            p041l.D d4 = (p041l.D) obj3;
                            d4.j(obj);
                            zG = d4.g();
                        } else {
                            zG = obj3 == obj;
                        }
                        if (zG) {
                            a3.h(i7);
                        }
                    }
                    j4 >>= 8;
                }
                if (i5 != 8) {
                    return;
                }
            }
            if (i4 == length) {
                return;
            } else {
                i4++;
            }
        }
    }

    public void w(float f4, long j4) {
        p009c0.r rVarJ = ((C0091h) this.f30e).j();
        rVarJ.j(p005b0.c.d(j4), p005b0.c.e(j4));
        rVarJ.f(f4);
        rVarJ.j(-p005b0.c.d(j4), -p005b0.c.e(j4));
    }

    public void x(float f4, float f5, long j4) {
        p009c0.r rVarJ = ((C0091h) this.f30e).j();
        rVarJ.j(p005b0.c.d(j4), p005b0.c.e(j4));
        rVarJ.d(f4, f5);
        rVarJ.j(-p005b0.c.d(j4), -p005b0.c.e(j4));
    }

    public void y(Resources.Theme theme, TypedValue typedValue) {
        int i4;
        if (!theme.resolveAttribute(R.attr.postSplashScreenTheme, typedValue, true) || (i4 = typedValue.resourceId) == 0) {
            return;
        }
        ((MainActivity) this.f30e).setTheme(i4);
    }

    public void z() {
        View viewFindViewById;
        View view = (View) this.f30e;
        if (view == null) {
            return;
        }
        if (view.isInEditMode() || view.onCheckIsTextEditor()) {
            view.requestFocus();
            viewFindViewById = view;
        } else {
            viewFindViewById = view.getRootView().findFocus();
        }
        if (viewFindViewById == null) {
            viewFindViewById = view.getRootView().findViewById(android.R.id.content);
        }
        if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
            return;
        }
        viewFindViewById.post(new F.t(9, viewFindViewById));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [L0.j.<clinit>():void, Z.d.c(D2.c):A.G, j0.a.<init>(android.content.res.XmlResourceParser):void] */
    public /* synthetic */ G(int i4, boolean z3) {
        this.f29d = i4;
    }

    public G(int i4) {
        I0.E e4;
        int i5 = 0;
        this.f29d = i4;
        switch (i4) {
            case 6:
                this.f30e = new ArrayList();
                break;
            case 9:
                this.f30e = new SparseArray(10);
                break;
            case 10:
                long[] jArr = p041l.G.f8722a;
                this.f30e = new p041l.A();
                break;
            case 22:
                this.f30e = new CopyOnWriteArrayList();
                new HashMap();
                break;
            case 26:
                this.f30e = new ConcurrentHashMap(16);
                break;
            case 27:
                this.f30e = new AtomicInteger(0);
                break;
            case 28:
                TimeUnit timeUnit = TimeUnit.MINUTES;
                E2.l.e("timeUnit", timeUnit);
                this.f30e = new l3.k(k3.e.f8684h, timeUnit);
                break;
            default:
                if (Build.VERSION.SDK_INT >= 28) {
                    e4 = new I0.E(i5);
                } else {
                    e4 = new I0.E(1);
                }
                this.f30e = e4;
                break;
        }
    }

    public G(F1.l lVar, A a3) {
        this.f29d = 14;
        this.f30e = lVar;
    }

    public G(View view) {
        this.f29d = 24;
        if (Build.VERSION.SDK_INT >= 30) {
            C0555h c0555h = new C0555h(23, view);
            c0555h.f7531f = view;
            this.f30e = c0555h;
            return;
        }
        this.f30e = new G(23, view);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: D2.e */
    /* JADX WARN: Multi-variable type inference failed */
    public G(D2.e eVar) {
        this.f29d = 16;
        this.f30e = (w2.i) eVar;
    }
}
