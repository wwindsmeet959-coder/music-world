package V2;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class u implements p047m1.l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5134e;

    public /* synthetic */ u(String str, int i4) {
        this.f5133d = i4;
        this.f5134e = str;
    }

    @Override // p047m1.l
    public Object d() {
        return this;
    }

    @Override // p047m1.l
    public boolean k(CharSequence charSequence, int i4, int i5, p047m1.q qVar) {
        if (!TextUtils.equals(charSequence.subSequence(i4, i5), this.f5134e)) {
            return true;
        }
        qVar.f8997c = (qVar.f8997c & 3) | 4;
        return false;
    }

    public String toString() {
        switch (this.f5133d) {
            case 0:
                return B.j.m(new StringBuilder("<"), this.f5134e, '>');
            default:
                return super.toString();
        }
    }
}
