package N2;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class w extends E2.m implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2646e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f2647f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f2648g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(int i4, Object obj, boolean z3) {
        super(2);
        this.f2646e = i4;
        this.f2648g = obj;
        this.f2647f = z3;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ac A[LOOP:0: B:28:0x0078->B:39:0x00ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:67:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00f7 A[SYNTHETIC] */
    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        int i4;
        int i5;
        boolean z3;
        Object next;
        p064q2.i iVar;
        Object next2;
        String str;
        String str2;
        switch (this.f2646e) {
            case 0:
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue = ((Number) obj2).intValue();
                E2.l.e("$this$$receiver", charSequence);
                int iF0 = o.F0(charSequence, (char[]) this.f2648g, iIntValue, this.f2647f);
                if (iF0 < 0) {
                    return null;
                }
                return new p064q2.i(Integer.valueOf(iF0), 1);
            default:
                CharSequence charSequence2 = (CharSequence) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                E2.l.e("$this$$receiver", charSequence2);
                List list = (List) this.f2648g;
                boolean z4 = this.f2647f;
                if (z4 || list.size() != 1) {
                    if (iIntValue2 < 0) {
                        iIntValue2 = 0;
                    }
                    K2.d dVar = new K2.d(iIntValue2, charSequence2.length(), 1);
                    boolean z5 = charSequence2 instanceof String;
                    int i6 = dVar.f2464f;
                    int i7 = dVar.f2463e;
                    if (z5) {
                        if ((i6 <= 0 || iIntValue2 > i7) && (i6 >= 0 || i7 > iIntValue2)) {
                            iVar = null;
                        } else {
                            while (true) {
                                Iterator it = list.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        str2 = (String) next2;
                                    } else {
                                        next2 = null;
                                    }
                                    str = (String) next2;
                                    if (str != null) {
                                        iVar = new p064q2.i(Integer.valueOf(iIntValue2), str);
                                    } else if (iIntValue2 != i7) {
                                        iIntValue2 += i6;
                                    } else {
                                        iVar = null;
                                    }
                                } while (!v.o0(str2, 0, (String) charSequence2, iIntValue2, str2.length(), z4));
                                str = (String) next2;
                                if (str != null) {
                                    iVar = new p064q2.i(Integer.valueOf(iIntValue2), str);
                                } else if (iIntValue2 != i7) {
                                    iIntValue2 += i6;
                                } else {
                                    iVar = null;
                                }
                            }
                        }
                    } else if ((i6 <= 0 || iIntValue2 > i7) && (i6 >= 0 || i7 > iIntValue2)) {
                        iVar = null;
                    } else {
                        int i8 = iIntValue2;
                        while (true) {
                            Iterator it2 = list.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    String str3 = (String) next;
                                    i4 = i7;
                                    i5 = i6;
                                    z3 = z4;
                                    if (!o.N0(str3, 0, charSequence2, i8, str3.length(), z4)) {
                                        z4 = z3;
                                        i7 = i4;
                                        i6 = i5;
                                    }
                                } else {
                                    i4 = i7;
                                    i5 = i6;
                                    z3 = z4;
                                    next = null;
                                }
                            }
                            String str4 = (String) next;
                            if (str4 != null) {
                                iVar = new p064q2.i(Integer.valueOf(i8), str4);
                            } else if (i8 != i4) {
                                i8 += i5;
                                z4 = z3;
                                i7 = i4;
                                i6 = i5;
                            } else {
                                iVar = null;
                            }
                        }
                    }
                } else {
                    int size = list.size();
                    if (size == 0) {
                        throw new NoSuchElementException("List is empty.");
                    }
                    if (size != 1) {
                        throw new IllegalArgumentException("List has more than one element.");
                    }
                    String str5 = (String) list.get(0);
                    int iE0 = o.E0(charSequence2, str5, iIntValue2, false, 4);
                    if (iE0 < 0) {
                        iVar = null;
                    } else {
                        iVar = new p064q2.i(Integer.valueOf(iE0), str5);
                    }
                }
                if (iVar == null) {
                    return null;
                }
                return new p064q2.i(iVar.f10128d, Integer.valueOf(((String) iVar.f10129e).length()));
        }
    }
}
