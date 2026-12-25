package p067r2;

import D2.e;
import E2.l;
import M2.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.h;

/* JADX INFO: loaded from: classes.dex */
public final class B extends h implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f10551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Iterator f10552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10554h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f10555i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f10556j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f10557k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Iterator f10558l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(int i4, int i5, Iterator it, d dVar) {
        super(2, dVar);
        this.f10556j = i4;
        this.f10557k = i5;
        this.f10558l = it;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        B b4 = new B(this.f10556j, this.f10557k, this.f10558l, dVar);
        b4.f10555i = obj;
        return b4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((B) create((k) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0083  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:60:0x012c  */
    /* JADX WARN: Code duplicated, block: B:62:0x013d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0143  */
    /* JADX WARN: Code duplicated, block: B:69:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x010b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x008c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x007d A[SYNTHETIC] */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        int i4;
        z zVar;
        k kVar;
        Iterator it;
        ArrayList arrayList;
        k kVar2;
        Iterator it2;
        int i5;
        Object next;
        z zVar2;
        k kVar3;
        Object next2;
        int iA;
        int i6;
        Object[] objArr;
        int i7;
        Object[] array;
        a aVar = a.f12117d;
        int i8 = this.f10554h;
        int i9 = this.f10557k;
        int i10 = this.f10556j;
        if (i8 == 0) {
            p064q2.a.e(obj);
            k kVar4 = (k) this.f10555i;
            int i11 = i10 <= 1024 ? i10 : 1024;
            i4 = i9 - i10;
            Iterator it3 = this.f10558l;
            if (i4 >= 0) {
                arrayList = new ArrayList(i11);
                kVar2 = kVar4;
                it2 = it3;
                i5 = 0;
                while (it2.hasNext()) {
                    next = it2.next();
                    if (i5 > 0) {
                        i5--;
                    } else {
                        arrayList.add(next);
                        if (arrayList.size() == i10) {
                            this.f10555i = kVar2;
                            this.f10551e = arrayList;
                            this.f10552f = it2;
                            this.f10553g = i4;
                            this.f10554h = 1;
                            kVar2.b(arrayList, this);
                            return aVar;
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.f10555i = null;
                    this.f10551e = null;
                    this.f10552f = null;
                    this.f10554h = 2;
                    kVar2.b(arrayList, this);
                    return aVar;
                }
            } else {
                zVar = new z(new Object[i11], 0);
                kVar = kVar4;
                it = it3;
                while (it.hasNext()) {
                    next2 = it.next();
                    iA = zVar.a();
                    i6 = zVar.f10581e;
                    if (iA != i6) {
                        throw new IllegalStateException("ring buffer is full");
                    }
                    int i12 = zVar.f10582f;
                    int i13 = zVar.f10583g;
                    objArr = zVar.f10580d;
                    objArr[(i12 + i13) % i6] = next2;
                    zVar.f10583g = i13 + 1;
                    if (zVar.a() != i6) {
                        if (zVar.f10583g < i10) {
                            ArrayList arrayList2 = new ArrayList(zVar);
                            this.f10555i = kVar;
                            this.f10551e = zVar;
                            this.f10552f = it;
                            this.f10554h = 3;
                            kVar.b(arrayList2, this);
                            return aVar;
                        }
                        i7 = i6 + (i6 >> 1) + 1;
                        if (i7 > i10) {
                            i7 = i10;
                        }
                        if (zVar.f10582f == 0) {
                            array = Arrays.copyOf(objArr, i7);
                            l.d("copyOf(...)", array);
                        } else {
                            array = zVar.toArray(new Object[i7]);
                        }
                        zVar = new z(array, zVar.f10583g);
                    }
                }
                zVar2 = zVar;
                kVar3 = kVar;
                if (zVar2.f10583g > i9) {
                    ArrayList arrayList3 = new ArrayList(zVar2);
                    this.f10555i = kVar3;
                    this.f10551e = zVar2;
                    this.f10552f = null;
                    this.f10554h = 4;
                    kVar3.b(arrayList3, this);
                    return aVar;
                }
                if (!zVar2.isEmpty()) {
                    this.f10555i = null;
                    this.f10551e = null;
                    this.f10552f = null;
                    this.f10554h = 5;
                    kVar3.b(zVar2, this);
                    return aVar;
                }
            }
        } else if (i8 != 1) {
            if (i8 != 2) {
                if (i8 == 3) {
                    it = this.f10552f;
                    zVar = (z) this.f10551e;
                    kVar = (k) this.f10555i;
                    p064q2.a.e(obj);
                    zVar.g(i9);
                    while (it.hasNext()) {
                        next2 = it.next();
                        iA = zVar.a();
                        i6 = zVar.f10581e;
                        if (iA != i6) {
                            throw new IllegalStateException("ring buffer is full");
                        }
                        int i14 = zVar.f10582f;
                        int i15 = zVar.f10583g;
                        objArr = zVar.f10580d;
                        objArr[(i14 + i15) % i6] = next2;
                        zVar.f10583g = i15 + 1;
                        if (zVar.a() != i6) {
                            if (zVar.f10583g < i10) {
                                ArrayList arrayList4 = new ArrayList(zVar);
                                this.f10555i = kVar;
                                this.f10551e = zVar;
                                this.f10552f = it;
                                this.f10554h = 3;
                                kVar.b(arrayList4, this);
                                return aVar;
                            }
                            i7 = i6 + (i6 >> 1) + 1;
                            if (i7 > i10) {
                                i7 = i10;
                            }
                            if (zVar.f10582f == 0) {
                                array = Arrays.copyOf(objArr, i7);
                                l.d("copyOf(...)", array);
                            } else {
                                array = zVar.toArray(new Object[i7]);
                            }
                            zVar = new z(array, zVar.f10583g);
                        }
                    }
                    zVar2 = zVar;
                    kVar3 = kVar;
                } else if (i8 == 4) {
                    zVar2 = (z) this.f10551e;
                    kVar3 = (k) this.f10555i;
                    p064q2.a.e(obj);
                    zVar2.g(i9);
                } else if (i8 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (zVar2.f10583g > i9) {
                    ArrayList arrayList5 = new ArrayList(zVar2);
                    this.f10555i = kVar3;
                    this.f10551e = zVar2;
                    this.f10552f = null;
                    this.f10554h = 4;
                    kVar3.b(arrayList5, this);
                    return aVar;
                }
                if (!zVar2.isEmpty()) {
                    this.f10555i = null;
                    this.f10551e = null;
                    this.f10552f = null;
                    this.f10554h = 5;
                    kVar3.b(zVar2, this);
                    return aVar;
                }
            }
            p064q2.a.e(obj);
        } else {
            i5 = this.f10553g;
            it2 = this.f10552f;
            kVar2 = (k) this.f10555i;
            p064q2.a.e(obj);
            arrayList = new ArrayList(i10);
            i4 = i5;
            while (it2.hasNext()) {
                next = it2.next();
                if (i5 > 0) {
                    i5--;
                } else {
                    arrayList.add(next);
                    if (arrayList.size() == i10) {
                        this.f10555i = kVar2;
                        this.f10551e = arrayList;
                        this.f10552f = it2;
                        this.f10553g = i4;
                        this.f10554h = 1;
                        kVar2.b(arrayList, this);
                        return aVar;
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                this.f10555i = null;
                this.f10551e = null;
                this.f10552f = null;
                this.f10554h = 2;
                kVar2.b(arrayList, this);
                return aVar;
            }
        }
        return y.f10150a;
    }
}
