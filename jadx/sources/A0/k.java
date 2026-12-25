package A0;

import E0.A;
import E0.v;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f147c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public k(int i4, g gVar) {
        this.f145a = i4;
        this.f147c = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public float a(int i4, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        int i5 = 1;
        A a3 = (A) this.f147c;
        if (z3) {
            int iC = v.c(a3.f767f, i4, z3);
            int lineStart = a3.f767f.getLineStart(iC);
            int iF = a3.f(iC);
            if (i4 == lineStart || i4 == iF) {
                z6 = true;
            } else {
                z6 = false;
            }
        } else {
            z6 = false;
        }
        int i6 = i4 * 4;
        if (!z5) {
            i5 = z6 ? 2 : 3;
        } else if (z6) {
            i5 = 0;
        }
        int i7 = i6 + i5;
        if (this.f145a == i7) {
            return this.f146b;
        }
        float fH = z5 ? a3.h(i4, z3) : a3.i(i4, z3);
        if (z4) {
            this.f145a = i7;
            this.f146b = fH;
        }
        return fH;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(float f4, w2.c cVar) {
        j jVar;
        k kVar;
        if (cVar instanceof j) {
            jVar = (j) cVar;
            int i4 = jVar.f144g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                jVar.f144g = i4 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, cVar);
            }
        } else {
            jVar = new j(this, cVar);
        }
        Object objInvoke = jVar.f142e;
        p083v2.a aVar = p083v2.a.f12117d;
        int i5 = jVar.f144g;
        if (i5 == 0) {
            p064q2.a.e(objInvoke);
            Float f5 = new Float(f4);
            jVar.f141d = this;
            jVar.f144g = 1;
            objInvoke = ((g) this.f147c).invoke(f5, jVar);
            if (objInvoke == aVar) {
                return aVar;
            }
            kVar = this;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kVar = jVar.f141d;
            p064q2.a.e(objInvoke);
        }
        kVar.f146b += ((Number) objInvoke).floatValue();
        return y.f10150a;
    }

    public k(A a3) {
        this.f147c = a3;
        this.f145a = -1;
    }
}
