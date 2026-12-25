package O;

import J.C0103d;
import J.W;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m f2672e = new m(0, 0, new Object[0], null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Q.b f2675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f2676d;

    public m(int i4, int i5, Object[] objArr, Q.b bVar) {
        this.f2673a = i4;
        this.f2674b = i5;
        this.f2675c = bVar;
        this.f2676d = objArr;
    }

    public static m j(int i4, Object obj, Object obj2, int i5, Object obj3, Object obj4, int i6, Q.b bVar) {
        if (i6 > 30) {
            return new m(0, 0, new Object[]{obj, obj2, obj3, obj4}, bVar);
        }
        int iQ0 = p000a.a.q0(i4, i6);
        int iQ1 = p000a.a.q0(i5, i6);
        if (iQ0 != iQ1) {
            return new m((1 << iQ0) | (1 << iQ1), 0, iQ0 < iQ1 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, bVar);
        }
        return new m(0, 1 << iQ0, new Object[]{j(i4, obj, obj2, i5, obj3, obj4, i6 + 5, bVar)}, bVar);
    }

    public final Object[] a(int i4, int i5, int i6, Object obj, Object obj2, int i7, Q.b bVar) {
        Object obj3 = this.f2676d[i4];
        m mVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i4), i6, obj, obj2, i7 + 5, bVar);
        int iT = t(i5);
        int i8 = iT + 1;
        Object[] objArr = this.f2676d;
        Object[] objArr2 = new Object[objArr.length - 1];
        p067r2.k.C(0, i4, 6, objArr, objArr2);
        p067r2.k.y(i4, i4 + 2, i8, objArr, objArr2);
        objArr2[iT - 1] = mVarJ;
        p067r2.k.y(iT, i8, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public final int b() {
        if (this.f2674b == 0) {
            return this.f2676d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.f2673a);
        int length = this.f2676d.length;
        for (int i4 = iBitCount * 2; i4 < length; i4++) {
            iBitCount += s(i4).b();
        }
        return iBitCount;
    }

    public final boolean c(Object obj) {
        K2.b bVarA0 = E1.b.a0(E1.b.h0(0, this.f2676d.length), 2);
        int i4 = bVarA0.f2462d;
        int i5 = bVarA0.f2463e;
        int i6 = bVarA0.f2464f;
        if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
            while (!E2.l.a(obj, this.f2676d[i4])) {
                if (i4 != i5) {
                    i4 += i6;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(int i4, int i5, Object obj) {
        int iQ0 = 1 << p000a.a.q0(i4, i5);
        if (h(iQ0)) {
            return E2.l.a(obj, this.f2676d[f(iQ0)]);
        }
        if (!i(iQ0)) {
            return false;
        }
        m mVarS = s(t(iQ0));
        return i5 == 30 ? mVarS.c(obj) : mVarS.d(i4, i5 + 5, obj);
    }

    public final boolean e(m mVar) {
        if (this == mVar) {
            return true;
        }
        if (this.f2674b != mVar.f2674b || this.f2673a != mVar.f2673a) {
            return false;
        }
        int length = this.f2676d.length;
        for (int i4 = 0; i4 < length; i4++) {
            if (this.f2676d[i4] != mVar.f2676d[i4]) {
                return false;
            }
        }
        return true;
    }

    public final int f(int i4) {
        return Integer.bitCount((i4 - 1) & this.f2673a) * 2;
    }

    public final Object g(int i4, int i5, Object obj) {
        int iQ0 = 1 << p000a.a.q0(i4, i5);
        if (h(iQ0)) {
            int iF = f(iQ0);
            if (E2.l.a(obj, this.f2676d[iF])) {
                return x(iF);
            }
            return null;
        }
        if (!i(iQ0)) {
            return null;
        }
        m mVarS = s(t(iQ0));
        if (i5 != 30) {
            return mVarS.g(i4, i5 + 5, obj);
        }
        K2.b bVarA0 = E1.b.a0(E1.b.h0(0, mVarS.f2676d.length), 2);
        int i6 = bVarA0.f2462d;
        int i7 = bVarA0.f2463e;
        int i8 = bVarA0.f2464f;
        if ((i8 <= 0 || i6 > i7) && (i8 >= 0 || i7 > i6)) {
            return null;
        }
        while (!E2.l.a(obj, mVarS.f2676d[i6])) {
            if (i6 == i7) {
                return null;
            }
            i6 += i8;
        }
        return mVarS.x(i6);
    }

    public final boolean h(int i4) {
        return (i4 & this.f2673a) != 0;
    }

    public final boolean i(int i4) {
        return (i4 & this.f2674b) != 0;
    }

    public final m k(int i4, R.c cVar) {
        cVar.getClass();
        cVar.e(cVar.f3023h - 1);
        cVar.f3021f = x(i4);
        Object[] objArr = this.f2676d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f2675c != cVar.f3019d) {
            return new m(0, 0, p000a.a.T(objArr, i4), cVar.f3019d);
        }
        this.f2676d = p000a.a.T(objArr, i4);
        return this;
    }

    public final m l(int i4, Object obj, Object obj2, int i5, R.c cVar) {
        m mVarL;
        int iQ0 = 1 << p000a.a.q0(i4, i5);
        boolean zH = h(iQ0);
        Q.b bVar = this.f2675c;
        if (zH) {
            int iF = f(iQ0);
            if (!E2.l.a(obj, this.f2676d[iF])) {
                cVar.getClass();
                cVar.e(cVar.f3023h + 1);
                Q.b bVar2 = cVar.f3019d;
                if (bVar != bVar2) {
                    return new m(this.f2673a ^ iQ0, this.f2674b | iQ0, a(iF, iQ0, i4, obj, obj2, i5, bVar2), bVar2);
                }
                this.f2676d = a(iF, iQ0, i4, obj, obj2, i5, bVar2);
                this.f2673a ^= iQ0;
                this.f2674b |= iQ0;
                return this;
            }
            cVar.f3021f = x(iF);
            if (x(iF) == obj2) {
                return this;
            }
            if (bVar == cVar.f3019d) {
                this.f2676d[iF + 1] = obj2;
                return this;
            }
            cVar.f3022g++;
            Object[] objArr = this.f2676d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            E2.l.d("copyOf(this, size)", objArrCopyOf);
            objArrCopyOf[iF + 1] = obj2;
            return new m(this.f2673a, this.f2674b, objArrCopyOf, cVar.f3019d);
        }
        if (!i(iQ0)) {
            cVar.getClass();
            cVar.e(cVar.f3023h + 1);
            Q.b bVar3 = cVar.f3019d;
            int iF2 = f(iQ0);
            if (bVar != bVar3) {
                return new m(this.f2673a | iQ0, this.f2674b, p000a.a.S(this.f2676d, iF2, obj, obj2), bVar3);
            }
            this.f2676d = p000a.a.S(this.f2676d, iF2, obj, obj2);
            this.f2673a |= iQ0;
            return this;
        }
        int iT = t(iQ0);
        m mVarS = s(iT);
        if (i5 == 30) {
            K2.b bVarA0 = E1.b.a0(E1.b.h0(0, mVarS.f2676d.length), 2);
            int i6 = bVarA0.f2462d;
            int i7 = bVarA0.f2463e;
            int i8 = bVarA0.f2464f;
            if ((i8 <= 0 || i6 > i7) && (i8 >= 0 || i7 > i6)) {
                cVar.getClass();
                cVar.e(cVar.f3023h + 1);
                mVarL = new m(0, 0, p000a.a.S(mVarS.f2676d, 0, obj, obj2), cVar.f3019d);
            } else {
                while (true) {
                    if (!E2.l.a(obj, mVarS.f2676d[i6])) {
                        if (i6 == i7) {
                            break;
                        }
                        i6 += i8;
                    } else {
                        cVar.f3021f = mVarS.x(i6);
                        if (mVarS.f2675c == cVar.f3019d) {
                            mVarS.f2676d[i6 + 1] = obj2;
                            mVarL = mVarS;
                        } else {
                            cVar.f3022g++;
                            Object[] objArr2 = mVarS.f2676d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                            E2.l.d("copyOf(this, size)", objArrCopyOf2);
                            objArrCopyOf2[i6 + 1] = obj2;
                            mVarL = new m(0, 0, objArrCopyOf2, cVar.f3019d);
                        }
                    }
                }
                cVar.getClass();
                cVar.e(cVar.f3023h + 1);
                mVarL = new m(0, 0, p000a.a.S(mVarS.f2676d, 0, obj, obj2), cVar.f3019d);
            }
        } else {
            mVarL = mVarS.l(i4, obj, obj2, i5 + 5, cVar);
        }
        return mVarS == mVarL ? this : r(iT, mVarL, cVar.f3019d);
    }

    public final m m(m mVar, int i4, Q.a aVar, R.c cVar) {
        m mVar2;
        Object[] objArr;
        int i5;
        m mVarJ;
        if (this == mVar) {
            aVar.f2889a += b();
            return this;
        }
        int i6 = 0;
        if (i4 > 30) {
            Q.b bVar = cVar.f3019d;
            int i7 = mVar.f2674b;
            Object[] objArr2 = this.f2676d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + mVar.f2676d.length);
            E2.l.d("copyOf(this, newSize)", objArrCopyOf);
            int length = this.f2676d.length;
            K2.b bVarA0 = E1.b.a0(E1.b.h0(0, mVar.f2676d.length), 2);
            int i8 = bVarA0.f2462d;
            int i9 = bVarA0.f2463e;
            int i10 = bVarA0.f2464f;
            if ((i10 > 0 && i8 <= i9) || (i10 < 0 && i9 <= i8)) {
                while (true) {
                    if (c(mVar.f2676d[i8])) {
                        aVar.f2889a++;
                    } else {
                        Object[] objArr3 = mVar.f2676d;
                        objArrCopyOf[length] = objArr3[i8];
                        objArrCopyOf[length + 1] = objArr3[i8 + 1];
                        length += 2;
                    }
                    if (i8 == i9) {
                        break;
                    }
                    i8 += i10;
                }
            }
            if (length == this.f2676d.length) {
                return this;
            }
            if (length == mVar.f2676d.length) {
                return mVar;
            }
            if (length == objArrCopyOf.length) {
                return new m(0, 0, objArrCopyOf, bVar);
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
            E2.l.d("copyOf(this, newSize)", objArrCopyOf2);
            return new m(0, 0, objArrCopyOf2, bVar);
        }
        int i11 = this.f2674b | mVar.f2674b;
        int i12 = this.f2673a;
        int i13 = mVar.f2673a;
        int i14 = (i12 ^ i13) & (~i11);
        int i15 = i12 & i13;
        int i16 = i14;
        while (i15 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i15);
            if (E2.l.a(this.f2676d[f(iLowestOneBit)], mVar.f2676d[mVar.f(iLowestOneBit)])) {
                i16 |= iLowestOneBit;
            } else {
                i11 |= iLowestOneBit;
            }
            i15 ^= iLowestOneBit;
        }
        if (!((i11 & i16) == 0)) {
            C0103d.Y("Check failed.");
            throw null;
        }
        if (E2.l.a(this.f2675c, cVar.f3019d) && this.f2673a == i16 && this.f2674b == i11) {
            mVar2 = this;
        } else {
            mVar2 = new m(i16, i11, new Object[Integer.bitCount(i11) + (Integer.bitCount(i16) * 2)], null);
        }
        int i17 = i11;
        int i18 = 0;
        while (i17 != 0) {
            int iLowestOneBit2 = Integer.lowestOneBit(i17);
            Object[] objArr4 = mVar2.f2676d;
            int length2 = (objArr4.length - 1) - i18;
            if (i(iLowestOneBit2)) {
                mVarJ = s(t(iLowestOneBit2));
                if (mVar.i(iLowestOneBit2)) {
                    mVarJ = mVarJ.m(mVar.s(mVar.t(iLowestOneBit2)), i4 + 5, aVar, cVar);
                } else if (mVar.h(iLowestOneBit2)) {
                    int iF = mVar.f(iLowestOneBit2);
                    Object obj = mVar.f2676d[iF];
                    Object objX = mVar.x(iF);
                    int i19 = cVar.f3023h;
                    objArr = objArr4;
                    mVarJ = mVarJ.l(obj != null ? obj.hashCode() : i6, obj, objX, i4 + 5, cVar);
                    if (cVar.f3023h == i19) {
                        aVar.f2889a++;
                    }
                    i5 = iLowestOneBit2;
                }
                objArr = objArr4;
                i5 = iLowestOneBit2;
            } else {
                objArr = objArr4;
                i5 = iLowestOneBit2;
                if (mVar.i(i5)) {
                    mVarJ = mVar.s(mVar.t(i5));
                    if (h(i5)) {
                        int iF2 = f(i5);
                        Object obj2 = this.f2676d[iF2];
                        int i20 = i4 + 5;
                        if (mVarJ.d(obj2 != null ? obj2.hashCode() : 0, i20, obj2)) {
                            aVar.f2889a++;
                        } else {
                            mVarJ = mVarJ.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(iF2), i20, cVar);
                        }
                    }
                } else {
                    int iF3 = f(i5);
                    Object obj3 = this.f2676d[iF3];
                    Object objX2 = x(iF3);
                    int iF4 = mVar.f(i5);
                    Object obj4 = mVar.f2676d[iF4];
                    mVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, objX2, obj4 != null ? obj4.hashCode() : 0, obj4, mVar.x(iF4), i4 + 5, cVar.f3019d);
                }
            }
            objArr[length2] = mVarJ;
            i18++;
            i17 ^= i5;
            i6 = 0;
        }
        int i21 = 0;
        while (i16 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i16);
            int i22 = i21 * 2;
            if (mVar.h(iLowestOneBit3)) {
                int iF5 = mVar.f(iLowestOneBit3);
                Object[] objArr5 = mVar2.f2676d;
                objArr5[i22] = mVar.f2676d[iF5];
                objArr5[i22 + 1] = mVar.x(iF5);
                if (h(iLowestOneBit3)) {
                    aVar.f2889a++;
                }
            } else {
                int iF6 = f(iLowestOneBit3);
                Object[] objArr6 = mVar2.f2676d;
                objArr6[i22] = this.f2676d[iF6];
                objArr6[i22 + 1] = x(iF6);
            }
            i21++;
            i16 ^= iLowestOneBit3;
        }
        if (e(mVar2)) {
            return this;
        }
        return mVar.e(mVar2) ? mVar : mVar2;
    }

    public final m n(int i4, Object obj, int i5, R.c cVar) {
        m mVarN;
        int iQ0 = 1 << p000a.a.q0(i4, i5);
        if (h(iQ0)) {
            int iF = f(iQ0);
            return E2.l.a(obj, this.f2676d[iF]) ? p(iF, iQ0, cVar) : this;
        }
        if (!i(iQ0)) {
            return this;
        }
        int iT = t(iQ0);
        m mVarS = s(iT);
        if (i5 == 30) {
            K2.b bVarA0 = E1.b.a0(E1.b.h0(0, mVarS.f2676d.length), 2);
            int i6 = bVarA0.f2462d;
            int i7 = bVarA0.f2463e;
            int i8 = bVarA0.f2464f;
            if ((i8 > 0 && i6 <= i7) || (i8 < 0 && i7 <= i6)) {
                while (true) {
                    if (!E2.l.a(obj, mVarS.f2676d[i6])) {
                        if (i6 == i7) {
                            mVarN = mVarS;
                            break;
                        }
                        i6 += i8;
                    } else {
                        mVarN = mVarS.k(i6, cVar);
                        break;
                    }
                }
            } else {
                mVarN = mVarS;
                break;
            }
        } else {
            mVarN = mVarS.n(i4, obj, i5 + 5, cVar);
        }
        return q(mVarS, mVarN, iT, iQ0, cVar.f3019d);
    }

    public final m o(int i4, Object obj, Object obj2, int i5, R.c cVar) {
        m mVarO;
        int iQ0 = 1 << p000a.a.q0(i4, i5);
        if (h(iQ0)) {
            int iF = f(iQ0);
            return (E2.l.a(obj, this.f2676d[iF]) && E2.l.a(obj2, x(iF))) ? p(iF, iQ0, cVar) : this;
        }
        if (!i(iQ0)) {
            return this;
        }
        int iT = t(iQ0);
        m mVarS = s(iT);
        if (i5 == 30) {
            K2.b bVarA0 = E1.b.a0(E1.b.h0(0, mVarS.f2676d.length), 2);
            int i6 = bVarA0.f2462d;
            int i7 = bVarA0.f2463e;
            int i8 = bVarA0.f2464f;
            if ((i8 > 0 && i6 <= i7) || (i8 < 0 && i7 <= i6)) {
                while (true) {
                    if (!E2.l.a(obj, mVarS.f2676d[i6]) || !E2.l.a(obj2, mVarS.x(i6))) {
                        if (i6 == i7) {
                            mVarO = mVarS;
                            break;
                        }
                        i6 += i8;
                    } else {
                        mVarO = mVarS.k(i6, cVar);
                        break;
                    }
                }
            } else {
                mVarO = mVarS;
                break;
            }
        } else {
            mVarO = mVarS.o(i4, obj, obj2, i5 + 5, cVar);
        }
        return q(mVarS, mVarO, iT, iQ0, cVar.f3019d);
    }

    public final m p(int i4, int i5, R.c cVar) {
        cVar.getClass();
        cVar.e(cVar.f3023h - 1);
        cVar.f3021f = x(i4);
        Object[] objArr = this.f2676d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f2675c != cVar.f3019d) {
            return new m(i5 ^ this.f2673a, this.f2674b, p000a.a.T(objArr, i4), cVar.f3019d);
        }
        this.f2676d = p000a.a.T(objArr, i4);
        this.f2673a ^= i5;
        return this;
    }

    public final m q(m mVar, m mVar2, int i4, int i5, Q.b bVar) {
        Q.b bVar2 = this.f2675c;
        if (mVar2 == null) {
            Object[] objArr = this.f2676d;
            if (objArr.length == 1) {
                return null;
            }
            if (bVar2 != bVar) {
                return new m(this.f2673a, i5 ^ this.f2674b, p000a.a.U(objArr, i4), bVar);
            }
            this.f2676d = p000a.a.U(objArr, i4);
            this.f2674b ^= i5;
        } else if (bVar2 == bVar || mVar != mVar2) {
            return r(i4, mVar2, bVar);
        }
        return this;
    }

    public final m r(int i4, m mVar, Q.b bVar) {
        Object[] objArr = this.f2676d;
        if (objArr.length == 1 && mVar.f2676d.length == 2 && mVar.f2674b == 0) {
            mVar.f2673a = this.f2674b;
            return mVar;
        }
        if (this.f2675c == bVar) {
            objArr[i4] = mVar;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        E2.l.d("copyOf(this, size)", objArrCopyOf);
        objArrCopyOf[i4] = mVar;
        return new m(this.f2673a, this.f2674b, objArrCopyOf, bVar);
    }

    public final m s(int i4) {
        Object obj = this.f2676d[i4];
        E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>", obj);
        return (m) obj;
    }

    public final int t(int i4) {
        return (this.f2676d.length - 1) - Integer.bitCount((i4 - 1) & this.f2674b);
    }

    public final N1.h u(int i4, int i5, Object obj, Object obj2) {
        N1.h hVarU;
        int i6 = 1;
        int iQ0 = 1 << p000a.a.q0(i4, i5);
        int i7 = 0;
        if (h(iQ0)) {
            int iF = f(iQ0);
            if (!E2.l.a(obj, this.f2676d[iF])) {
                return new N1.h(new m(this.f2673a ^ iQ0, this.f2674b | iQ0, a(iF, iQ0, i4, obj, obj2, i5, null), null), i6, 1);
            }
            if (x(iF) == obj2) {
                return null;
            }
            Object[] objArr = this.f2676d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            E2.l.d("copyOf(this, size)", objArrCopyOf);
            objArrCopyOf[iF + 1] = obj2;
            return new N1.h(new m(this.f2673a, this.f2674b, objArrCopyOf, null), i7, 1);
        }
        if (!i(iQ0)) {
            return new N1.h(new m(this.f2673a | iQ0, this.f2674b, p000a.a.S(this.f2676d, f(iQ0), obj, obj2), null), i6, 1);
        }
        int iT = t(iQ0);
        m mVarS = s(iT);
        if (i5 == 30) {
            K2.b bVarA0 = E1.b.a0(E1.b.h0(0, mVarS.f2676d.length), 2);
            int i8 = bVarA0.f2462d;
            int i9 = bVarA0.f2463e;
            int i10 = bVarA0.f2464f;
            if ((i10 > 0 && i8 <= i9) || (i10 < 0 && i9 <= i8)) {
                while (true) {
                    if (!E2.l.a(obj, mVarS.f2676d[i8])) {
                        if (i8 == i9) {
                            hVarU = new N1.h(new m(0, 0, p000a.a.S(mVarS.f2676d, 0, obj, obj2), null), i6, 1);
                            break;
                        }
                        i8 += i10;
                    } else {
                        if (obj2 != mVarS.x(i8)) {
                            Object[] objArr2 = mVarS.f2676d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                            E2.l.d("copyOf(this, size)", objArrCopyOf2);
                            objArrCopyOf2[i8 + 1] = obj2;
                            hVarU = new N1.h(new m(0, 0, objArrCopyOf2, null), i7, 1);
                            break;
                        }
                        hVarU = null;
                        break;
                    }
                }
            } else {
                hVarU = new N1.h(new m(0, 0, p000a.a.S(mVarS.f2676d, 0, obj, obj2), null), i6, 1);
                break;
            }
            if (hVarU == null) {
                return null;
            }
        } else {
            hVarU = mVarS.u(i4, i5 + 5, obj, obj2);
            if (hVarU == null) {
                return null;
            }
        }
        hVarU.f2612f = w(iT, iQ0, (m) hVarU.f2612f);
        return hVarU;
    }

    public final m v(int i4, W w3, int i5) {
        m mVarV;
        int iQ0 = 1 << p000a.a.q0(i4, i5);
        if (h(iQ0)) {
            int iF = f(iQ0);
            if (!E2.l.a(w3, this.f2676d[iF])) {
                return this;
            }
            Object[] objArr = this.f2676d;
            if (objArr.length == 2) {
                return null;
            }
            return new m(this.f2673a ^ iQ0, this.f2674b, p000a.a.T(objArr, iF), null);
        }
        if (!i(iQ0)) {
            return this;
        }
        int iT = t(iQ0);
        m mVarS = s(iT);
        if (i5 == 30) {
            K2.b bVarA0 = E1.b.a0(E1.b.h0(0, mVarS.f2676d.length), 2);
            int i6 = bVarA0.f2462d;
            int i7 = bVarA0.f2463e;
            int i8 = bVarA0.f2464f;
            if ((i8 > 0 && i6 <= i7) || (i8 < 0 && i7 <= i6)) {
                while (true) {
                    if (!E2.l.a(w3, mVarS.f2676d[i6])) {
                        if (i6 == i7) {
                            mVarV = mVarS;
                            break;
                        }
                        i6 += i8;
                    } else {
                        Object[] objArr2 = mVarS.f2676d;
                        if (objArr2.length != 2) {
                            mVarV = new m(0, 0, p000a.a.T(objArr2, i6), null);
                            break;
                        }
                        mVarV = null;
                        break;
                    }
                }
            } else {
                mVarV = mVarS;
                break;
            }
        } else {
            mVarV = mVarS.v(i4, w3, i5 + 5);
        }
        if (mVarV != null) {
            return mVarS != mVarV ? w(iT, iQ0, mVarV) : this;
        }
        Object[] objArr3 = this.f2676d;
        if (objArr3.length == 1) {
            return null;
        }
        return new m(this.f2673a, iQ0 ^ this.f2674b, p000a.a.U(objArr3, iT), null);
    }

    public final m w(int i4, int i5, m mVar) {
        Object[] objArr = mVar.f2676d;
        if (objArr.length != 2 || mVar.f2674b != 0) {
            Object[] objArr2 = this.f2676d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            E2.l.d("copyOf(this, newSize)", objArrCopyOf);
            objArrCopyOf[i4] = mVar;
            return new m(this.f2673a, this.f2674b, objArrCopyOf, null);
        }
        if (this.f2676d.length == 1) {
            mVar.f2673a = this.f2674b;
            return mVar;
        }
        int iF = f(i5);
        Object[] objArr3 = this.f2676d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        E2.l.d("copyOf(this, newSize)", objArrCopyOf2);
        p067r2.k.y(i4 + 2, i4 + 1, objArr3.length, objArrCopyOf2, objArrCopyOf2);
        p067r2.k.y(iF + 2, iF, i4, objArrCopyOf2, objArrCopyOf2);
        objArrCopyOf2[iF] = obj;
        objArrCopyOf2[iF + 1] = obj2;
        return new m(this.f2673a ^ i5, i5 ^ this.f2674b, objArrCopyOf2, null);
    }

    public final Object x(int i4) {
        return this.f2676d[i4 + 1];
    }
}
