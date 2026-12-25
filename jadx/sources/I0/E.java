package I0;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import p009c0.C0518u;
import p009c0.P;
import u3.C0834h;

/* JADX INFO: loaded from: classes.dex */
public class E implements N1.j, O1.e, p066r1.b, p079u2.h, P {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static E f1707e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1708d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.A.<init>(int):void, A.G.<init>(int):void, I0.h.<init>(int):void, androidx.lifecycle.N.<clinit>():void, c.l.onMultiWindowModeChanged(boolean):void, c.l.onMultiWindowModeChanged(boolean, android.content.res.Configuration):void, c.l.onPictureInPictureModeChanged(boolean):void, c.l.onPictureInPictureModeChanged(boolean, android.content.res.Configuration):void, c0.p.<clinit>():void, d1.r.g(android.content.Context):m1.o, g3.a.<clinit>():void, i0.f.<clinit>():void, m1.h.<init>(m1.o):void, m1.o.<clinit>():void, n1.c.<init>():void] */
    public /* synthetic */ E(int i4) {
        this.f1708d = i4;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0063  */
    public static final String f(byte[] bArr, byte[][] bArr2, int i4) {
        int i5;
        boolean z3;
        int i6;
        int i7;
        int i8 = -1;
        byte[] bArr3 = PublicSuffixDatabase.f9723e;
        int length = bArr.length;
        int i9 = 0;
        while (i9 < length) {
            int i10 = (i9 + length) / 2;
            while (i10 > i8 && bArr[i10] != 10) {
                i10 += i8;
            }
            int i11 = i10 + 1;
            int i12 = 1;
            while (true) {
                i5 = i11 + i12;
                if (bArr[i5] == 10) {
                    break;
                }
                i12++;
            }
            int i13 = i5 - i11;
            int i14 = i4;
            boolean z4 = false;
            int i15 = 0;
            int i16 = 0;
            while (true) {
                if (z4) {
                    i6 = 46;
                    z3 = false;
                } else {
                    byte b4 = bArr2[i14][i15];
                    byte[] bArr4 = i3.b.f8574a;
                    int i17 = b4 & 255;
                    z3 = z4;
                    i6 = i17;
                }
                byte b5 = bArr[i11 + i16];
                byte[] bArr5 = i3.b.f8574a;
                i7 = i6 - (b5 & 255);
                if (i7 != 0) {
                    break;
                }
                i16++;
                i15++;
                if (i16 == i13) {
                    break;
                }
                if (bArr2[i14].length != i15) {
                    z4 = z3;
                } else {
                    if (i14 == bArr2.length - 1) {
                        break;
                    }
                    i14++;
                    z4 = true;
                    i15 = -1;
                }
            }
            if (i7 >= 0) {
                if (i7 <= 0) {
                    int i18 = i13 - i16;
                    int length2 = bArr2[i14].length - i15;
                    int length3 = bArr2.length;
                    for (int i19 = i14 + 1; i19 < length3; i19++) {
                        length2 += bArr2[i19].length;
                    }
                    if (length2 < i18) {
                        length = i10;
                    } else if (length2 <= i18) {
                        Charset charset = StandardCharsets.UTF_8;
                        E2.l.d("UTF_8", charset);
                        return new String(bArr, i11, i13, charset);
                    }
                }
                i9 = i5 + 1;
            } else {
                length = i10;
            }
            i8 = -1;
        }
        return null;
    }

    public static final float g(float f4, float[] fArr, float[] fArr2) {
        float f5;
        float f6;
        float f7;
        float f8;
        float fMax;
        float fAbs = Math.abs(f4);
        float fSignum = Math.signum(f4);
        int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
        if (iBinarySearch >= 0) {
            fMax = fSignum * fArr2[iBinarySearch];
        } else {
            int i4 = -(iBinarySearch + 1);
            int i5 = i4 - 1;
            if (i5 >= fArr.length - 1) {
                float f9 = fArr[fArr.length - 1];
                float f10 = fArr2[fArr.length - 1];
                if (f9 == 0.0f) {
                    return 0.0f;
                }
                return (f10 / f9) * f4;
            }
            if (i5 == -1) {
                float f11 = fArr[0];
                f7 = fArr2[0];
                f8 = f11;
                f6 = 0.0f;
                f5 = 0.0f;
            } else {
                float f12 = fArr[i5];
                float f13 = fArr[i4];
                f5 = fArr2[i5];
                f6 = f12;
                f7 = fArr2[i4];
                f8 = f13;
            }
            fMax = fSignum * (((f7 - f5) * Math.max(0.0f, Math.min(1.0f, f6 == f8 ? 0.0f : (fAbs - f6) / (f8 - f6)))) + f5);
        }
        return fMax;
    }

    public static ArrayList h(List list) {
        E2.l.e("protocols", list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((h3.t) obj) != h3.t.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(p067r2.n.y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((h3.t) it.next()).f8329d);
        }
        return arrayList2;
    }

    public static byte[] i(List list) {
        E2.l.e("protocols", list);
        C0834h c0834h = new C0834h();
        for (String str : h(list)) {
            c0834h.Y(str.length());
            c0834h.c0(str);
        }
        return c0834h.z(c0834h.f11489e);
    }

    public static Typeface j(String str, y yVar, int i4) {
        if (s.a(i4, 0) && E2.l.a(yVar, y.f1772h) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), yVar.f1776d, s.a(i4, 1));
    }

    public static Typeface k(String str, y yVar, int i4) {
        if (s.a(i4, 0) && E2.l.a(yVar, y.f1772h) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int iV = G2.a.v(yVar, i4);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(iV) : Typeface.create(str, iV);
    }

    public static p009c0.C m(List list) {
        return new p009c0.C(list, null, p000a.a.P(0.0f, 0.0f), p000a.a.P(Float.POSITIVE_INFINITY, 0.0f), 0);
    }

    public static boolean n() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    public static p009c0.C p(p064q2.i[] iVarArr, long j4, long j5, int i4) {
        if ((i4 & 2) != 0) {
            j4 = 0;
        }
        long j6 = j4;
        if ((i4 & 4) != 0) {
            j5 = 9187343241974906880L;
        }
        long j7 = j5;
        ArrayList arrayList = new ArrayList(iVarArr.length);
        for (p064q2.i iVar : iVarArr) {
            arrayList.add(new C0518u(((C0518u) iVar.f10129e).f7301a));
        }
        ArrayList arrayList2 = new ArrayList(iVarArr.length);
        for (p064q2.i iVar2 : iVarArr) {
            arrayList2.add(Float.valueOf(((Number) iVar2.f10128d).floatValue()));
        }
        return new p009c0.C(arrayList, arrayList2, j6, j7, 0);
    }

    public static p009c0.J q(List list, long j4, float f4, int i4) {
        if ((i4 & 2) != 0) {
            j4 = 9205357640488583168L;
        }
        long j5 = j4;
        if ((i4 & 4) != 0) {
            f4 = Float.POSITIVE_INFINITY;
        }
        return new p009c0.J(list, j5, f4, 0);
    }

    public static p009c0.C r(List list, float f4, int i4) {
        if ((i4 & 4) != 0) {
            f4 = Float.POSITIVE_INFINITY;
        }
        return new p009c0.C(list, null, p000a.a.P(0.0f, 0.0f), p000a.a.P(0.0f, f4), 0);
    }

    @Override // N1.j
    public N1.c a(N1.b bVar) {
        return null;
    }

    @Override // N1.j
    public void b(int i4) {
    }

    @Override // p009c0.P
    public p009c0.H c(long j4, P0.k kVar, P0.b bVar) {
        return new p009c0.F(android.support.v4.media.session.b.k(0L, j4));
    }

    @Override // N1.j
    public void d(N1.b bVar, Bitmap bitmap, Map map, int i4) {
    }

    @Override // O1.e
    public boolean e() {
        return true;
    }

    public Signature[] l(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public boolean o(CharSequence charSequence) {
        return false;
    }

    @Override // O1.e
    public void shutdown() {
    }

    public String toString() {
        switch (this.f1708d) {
            case 15:
                return "RectangleShape";
            default:
                return super.toString();
        }
    }
}
