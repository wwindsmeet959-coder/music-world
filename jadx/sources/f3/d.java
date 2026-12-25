package f3;

import p065r.C0709e0;
import p065r.C0744w0;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7909b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public d(N1.h hVar) {
        this.f7909b = hVar;
        this.f7908a = true;
    }

    public void a() {
        this.f7908a = true;
    }

    public void b() {
        this.f7908a = false;
    }

    public void c() {
        this.f7908a = false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object d(long j4, long j5, w2.c cVar) {
        C0709e0 c0709e0;
        long jD;
        if (cVar instanceof C0709e0) {
            c0709e0 = (C0709e0) cVar;
            int i4 = c0709e0.f10385g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0709e0.f10385g = i4 - Integer.MIN_VALUE;
            } else {
                c0709e0 = new C0709e0(this, cVar);
            }
        } else {
            c0709e0 = new C0709e0(this, cVar);
        }
        Object objB = c0709e0.f10383e;
        p083v2.a aVar = p083v2.a.f12117d;
        int i5 = c0709e0.f10385g;
        if (i5 == 0) {
            p064q2.a.e(objB);
            if (this.f7908a) {
                c0709e0.f10382d = j5;
                c0709e0.f10385g = 1;
                objB = ((C0744w0) this.f7909b).b(j5, c0709e0);
                if (objB == aVar) {
                    return aVar;
                }
            } else {
                jD = 0;
            }
            return new P0.o(jD);
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j5 = c0709e0.f10382d;
        p064q2.a.e(objB);
        jD = P0.o.d(j5, ((P0.o) objB).f2779a);
        return new P0.o(jD);
    }

    public void e(byte b4) {
        ((N1.h) this.f7909b).l(String.valueOf(b4));
    }

    public void f(char c4) {
        N1.h hVar = (N1.h) this.f7909b;
        hVar.h(hVar.f2611e, 1);
        char[] cArr = (char[]) hVar.f2612f;
        int i4 = hVar.f2611e;
        hVar.f2611e = i4 + 1;
        cArr[i4] = c4;
    }

    public void g(int i4) {
        ((N1.h) this.f7909b).l(String.valueOf(i4));
    }

    public void h(long j4) {
        ((N1.h) this.f7909b).l(String.valueOf(j4));
    }

    public void i(String str) {
        E2.l.e("v", str);
        ((N1.h) this.f7909b).l(str);
    }

    public void j(short s3) {
        ((N1.h) this.f7909b).l(String.valueOf(s3));
    }

    public void k(String str) {
        byte b4;
        E2.l.e("value", str);
        N1.h hVar = (N1.h) this.f7909b;
        hVar.h(hVar.f2611e, str.length() + 2);
        char[] cArr = (char[]) hVar.f2612f;
        int i4 = hVar.f2611e;
        int i5 = i4 + 1;
        cArr[i4] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i5);
        int i6 = length + i5;
        int i7 = i5;
        while (i7 < i6) {
            char c4 = cArr[i7];
            byte[] bArr = v.f7958b;
            if (c4 < bArr.length && bArr[c4] != 0) {
                int length2 = str.length();
                for (int i8 = i7 - i5; i8 < length2; i8++) {
                    hVar.h(i7, 2);
                    char cCharAt = str.charAt(i8);
                    byte[] bArr2 = v.f7958b;
                    if (cCharAt >= bArr2.length || (b4 = bArr2[cCharAt]) == 0) {
                        int i9 = i7 + 1;
                        ((char[]) hVar.f2612f)[i7] = cCharAt;
                        i7 = i9;
                    } else if (b4 == 1) {
                        String str2 = v.f7957a[cCharAt];
                        E2.l.b(str2);
                        hVar.h(i7, str2.length());
                        str2.getChars(0, str2.length(), (char[]) hVar.f2612f, i7);
                        int length3 = str2.length() + i7;
                        hVar.f2611e = length3;
                        i7 = length3;
                    } else {
                        char[] cArr2 = (char[]) hVar.f2612f;
                        cArr2[i7] = '\\';
                        cArr2[i7 + 1] = (char) b4;
                        i7 += 2;
                        hVar.f2611e = i7;
                    }
                }
                hVar.h(i7, 1);
                ((char[]) hVar.f2612f)[i7] = '\"';
                hVar.f2611e = i7 + 1;
                return;
            }
            i7++;
        }
        cArr[i6] = '\"';
        hVar.f2611e = i6 + 1;
    }

    public void l() {
    }

    public void m() {
    }

    public d(C0744w0 c0744w0, boolean z3) {
        this.f7909b = c0744w0;
        this.f7908a = z3;
    }
}
