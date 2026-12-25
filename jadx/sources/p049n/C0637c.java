package p049n;

import C.O;
import P0.j;
import java.util.ArrayList;
import java.util.List;
import p067r2.m;
import p067r2.u;
import p069s0.G;
import p069s0.H;
import p069s0.I;
import p069s0.InterfaceC0766o;
import p069s0.J;
import p069s0.Q;
import p3.d;

/* JADX INFO: renamed from: n.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0637c implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f9032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9033b;

    public C0637c(j jVar) {
        this.f9032a = jVar;
    }

    @Override // p069s0.H
    public final int a(InterfaceC0766o interfaceC0766o, List list, int i4) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((G) list.get(0)).j0(i4));
            int iT = m.t(list);
            int i5 = 1;
            if (1 <= iT) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((G) list.get(i5)).j0(i4));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i5 == iT) {
                        break;
                    }
                    i5++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // p069s0.H
    public final int b(InterfaceC0766o interfaceC0766o, List list, int i4) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((G) list.get(0)).f0(i4));
            int iT = m.t(list);
            int i5 = 1;
            if (1 <= iT) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((G) list.get(i5)).f0(i4));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i5 == iT) {
                        break;
                    }
                    i5++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // p069s0.H
    public final I e(J j4, List list, long j5) {
        Object obj;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.add(((G) list.get(i4)).c(j5));
        }
        Object obj2 = null;
        if (!arrayList.isEmpty()) {
            obj = arrayList.get(0);
            int i5 = ((Q) obj).f10624d;
            int iT = m.t(arrayList);
            if (1 <= iT) {
                int i6 = 1;
                while (true) {
                    Object obj3 = arrayList.get(i6);
                    int i7 = ((Q) obj3).f10624d;
                    if (i5 < i7) {
                        obj = obj3;
                        i5 = i7;
                    }
                    if (i6 == iT) {
                        break;
                    }
                    i6++;
                }
            }
        } else {
            obj = null;
        }
        Q q4 = (Q) obj;
        int i8 = q4 != null ? q4.f10624d : 0;
        if (!arrayList.isEmpty()) {
            obj2 = arrayList.get(0);
            int i9 = ((Q) obj2).f10625e;
            int iT2 = m.t(arrayList);
            if (1 <= iT2) {
                int i10 = 1;
                while (true) {
                    Object obj4 = arrayList.get(i10);
                    int i11 = ((Q) obj4).f10625e;
                    if (i9 < i11) {
                        obj2 = obj4;
                        i9 = i11;
                    }
                    if (i10 == iT2) {
                        break;
                    }
                    i10++;
                }
            }
        }
        Q q5 = (Q) obj2;
        int i12 = q5 != null ? q5.f10625e : 0;
        boolean zW = j4.w();
        j jVar = this.f9032a;
        if (zW) {
            this.f9033b = true;
            jVar.f9060a.setValue(new j(d.f(i8, i12)));
        } else if (!this.f9033b) {
            jVar.f9060a.setValue(new j(d.f(i8, i12)));
        }
        return j4.R(i8, i12, u.f10571d, new O(2, arrayList));
    }

    @Override // p069s0.H
    public final int f(InterfaceC0766o interfaceC0766o, List list, int i4) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((G) list.get(0)).i0(i4));
            int iT = m.t(list);
            int i5 = 1;
            if (1 <= iT) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((G) list.get(i5)).i0(i4));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i5 == iT) {
                        break;
                    }
                    i5++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // p069s0.H
    public final int j(InterfaceC0766o interfaceC0766o, List list, int i4) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((G) list.get(0)).d(i4));
            int iT = m.t(list);
            int i5 = 1;
            if (1 <= iT) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((G) list.get(i5)).d(i4));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i5 == iT) {
                        break;
                    }
                    i5++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
