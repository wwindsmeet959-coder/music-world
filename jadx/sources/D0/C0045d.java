package D0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: D0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0045d implements Appendable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringBuilder f646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f650e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0045d() {
        this.f646a = new StringBuilder(16);
        this.f647b = new ArrayList();
        this.f648c = new ArrayList();
        this.f649d = new ArrayList();
        this.f650e = new ArrayList();
    }

    public final void a(B b4, int i4, int i5) {
        this.f647b.add(new C0044c(i4, i5, 8, b4));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence instanceof C0048g) {
            b((C0048g) charSequence);
        } else {
            this.f646a.append(charSequence);
        }
        return this;
    }

    public final void b(C0048g c0048g) {
        StringBuilder sb = this.f646a;
        int length = sb.length();
        sb.append(c0048g.f655a);
        List list = c0048g.f656b;
        if (list != null) {
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                C0046e c0046e = (C0046e) list.get(i4);
                a((B) c0046e.f651a, c0046e.f652b + length, c0046e.f653c + length);
            }
        }
        List list2 = c0048g.f657c;
        if (list2 != null) {
            int size2 = list2.size();
            for (int i5 = 0; i5 < size2; i5++) {
                C0046e c0046e2 = (C0046e) list2.get(i5);
                this.f648c.add(new C0044c(c0046e2.f652b + length, c0046e2.f653c + length, 8, (t) c0046e2.f651a));
            }
        }
        List list3 = c0048g.f658d;
        if (list3 != null) {
            int size3 = list3.size();
            for (int i6 = 0; i6 < size3; i6++) {
                C0046e c0046e3 = (C0046e) list3.get(i6);
                this.f649d.add(new C0044c(c0046e3.f651a, c0046e3.f652b + length, c0046e3.f653c + length, c0046e3.f654d));
            }
        }
    }

    public final C0048g c() {
        StringBuilder sb = this.f646a;
        String string = sb.toString();
        ArrayList arrayList = this.f647b;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList2.add(((C0044c) arrayList.get(i4)).a(sb.length()));
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        ArrayList arrayList3 = this.f648c;
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        int size2 = arrayList3.size();
        for (int i5 = 0; i5 < size2; i5++) {
            arrayList4.add(((C0044c) arrayList3.get(i5)).a(sb.length()));
        }
        if (arrayList4.isEmpty()) {
            arrayList4 = null;
        }
        ArrayList arrayList5 = this.f649d;
        ArrayList arrayList6 = new ArrayList(arrayList5.size());
        int size3 = arrayList5.size();
        for (int i6 = 0; i6 < size3; i6++) {
            arrayList6.add(((C0044c) arrayList5.get(i6)).a(sb.length()));
        }
        return new C0048g(string, arrayList2, arrayList4, arrayList6.isEmpty() ? null : arrayList6);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:62:0x00e3 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:66:0x00a9 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i4, int i5) {
        ?? arrayList;
        ?? arrayList2;
        ?? r5;
        boolean z3 = charSequence instanceof C0048g;
        StringBuilder sb = this.f646a;
        if (z3) {
            C0048g c0048g = (C0048g) charSequence;
            int length = sb.length();
            sb.append((CharSequence) c0048g.f655a, i4, i5);
            List listB = AbstractC0049h.b(c0048g, i4, i5);
            if (listB != null) {
                int size = listB.size();
                for (int i6 = 0; i6 < size; i6++) {
                    C0046e c0046e = (C0046e) listB.get(i6);
                    a((B) c0046e.f651a, c0046e.f652b + length, c0046e.f653c + length);
                }
            }
            String str = c0048g.f655a;
            if (i4 == i5 || (arrayList = c0048g.f657c) == 0) {
                arrayList = 0;
            } else if (i4 != 0 || i5 < str.length()) {
                ArrayList arrayList3 = new ArrayList(arrayList.size());
                int size2 = arrayList.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    Object obj = arrayList.get(i7);
                    C0046e c0046e2 = (C0046e) obj;
                    if (AbstractC0049h.c(i4, i5, c0046e2.f652b, c0046e2.f653c)) {
                        arrayList3.add(obj);
                    }
                }
                arrayList = new ArrayList(arrayList3.size());
                int size3 = arrayList3.size();
                for (int i8 = 0; i8 < size3; i8++) {
                    C0046e c0046e3 = (C0046e) arrayList3.get(i8);
                    arrayList.add(new C0046e(c0046e3.f651a, E1.b.C(c0046e3.f652b, i4, i5) - i4, E1.b.C(c0046e3.f653c, i4, i5) - i4));
                }
            }
            if (arrayList != 0) {
                int size4 = arrayList.size();
                for (int i9 = 0; i9 < size4; i9++) {
                    C0046e c0046e4 = (C0046e) arrayList.get(i9);
                    this.f648c.add(new C0044c(c0046e4.f652b + length, c0046e4.f653c + length, 8, (t) c0046e4.f651a));
                }
            }
            if (i4 == i5 || (arrayList2 = c0048g.f658d) == 0) {
                r5 = 0;
            } else {
                if (i4 != 0 || i5 < str.length()) {
                    ArrayList arrayList4 = new ArrayList(arrayList2.size());
                    int size5 = arrayList2.size();
                    for (int i10 = 0; i10 < size5; i10++) {
                        Object obj2 = arrayList2.get(i10);
                        C0046e c0046e5 = (C0046e) obj2;
                        if (AbstractC0049h.c(i4, i5, c0046e5.f652b, c0046e5.f653c)) {
                            arrayList4.add(obj2);
                        }
                    }
                    arrayList2 = new ArrayList(arrayList4.size());
                    int size6 = arrayList4.size();
                    for (int i11 = 0; i11 < size6; i11++) {
                        C0046e c0046e6 = (C0046e) arrayList4.get(i11);
                        arrayList2.add(new C0046e(c0046e6.f651a, E1.b.C(c0046e6.f652b, i4, i5) - i4, E1.b.C(c0046e6.f653c, i4, i5) - i4, c0046e6.f654d));
                    }
                }
                r5 = arrayList2;
            }
            if (r5 != 0) {
                int size7 = r5.size();
                for (int i12 = 0; i12 < size7; i12++) {
                    C0046e c0046e7 = (C0046e) r5.get(i12);
                    this.f649d.add(new C0044c(c0046e7.f651a, c0046e7.f652b + length, c0046e7.f653c + length, c0046e7.f654d));
                }
            }
        } else {
            sb.append(charSequence, i4, i5);
        }
        return this;
    }

    public C0045d(C0048g c0048g) {
        this();
        b(c0048g);
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c4) {
        this.f646a.append(c4);
        return this;
    }
}
