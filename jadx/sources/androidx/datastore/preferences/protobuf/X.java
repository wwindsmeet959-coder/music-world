package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0401u f6039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f6041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6042d;

    public X(AbstractC0401u abstractC0401u, String str, Object[] objArr) {
        this.f6039a = abstractC0401u;
        this.f6040b = str;
        this.f6041c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f6042d = cCharAt;
            return;
        }
        int i4 = cCharAt & 8191;
        int i5 = 1;
        int i6 = 13;
        while (true) {
            int i7 = i5 + 1;
            char cCharAt2 = str.charAt(i5);
            if (cCharAt2 < 55296) {
                this.f6042d = i4 | (cCharAt2 << i6);
                return;
            } else {
                i4 |= (cCharAt2 & 8191) << i6;
                i6 += 13;
                i5 = i7;
            }
        }
    }

    public final AbstractC0381a a() {
        return this.f6039a;
    }

    public final Object[] b() {
        return this.f6041c;
    }

    public final String c() {
        return this.f6040b;
    }

    public final int d() {
        return (this.f6042d & 1) == 1 ? 1 : 2;
    }
}
