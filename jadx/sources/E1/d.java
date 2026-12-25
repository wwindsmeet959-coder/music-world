package E1;

import B.j;
import android.os.Parcel;
import android.util.SparseIntArray;
import p041l.C0630e;

/* JADX INFO: loaded from: classes.dex */
public final class d extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f844f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f845g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f846h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f847i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f848j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f849k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public d(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C0630e(0), new C0630e(0), new C0630e(0));
    }

    @Override // E1.c
    public final d a() {
        Parcel parcel = this.f843e;
        int iDataPosition = parcel.dataPosition();
        int i4 = this.f848j;
        if (i4 == this.f844f) {
            i4 = this.f845g;
        }
        return new d(parcel, iDataPosition, i4, j.n(new StringBuilder(), this.f846h, "  "), this.f839a, this.f840b, this.f841c);
    }

    @Override // E1.c
    public final boolean e(int i4) {
        while (this.f848j < this.f845g) {
            int i5 = this.f849k;
            if (i5 == i4) {
                return true;
            }
            if (String.valueOf(i5).compareTo(String.valueOf(i4)) > 0) {
                return false;
            }
            int i6 = this.f848j;
            Parcel parcel = this.f843e;
            parcel.setDataPosition(i6);
            int i7 = parcel.readInt();
            this.f849k = parcel.readInt();
            this.f848j += i7;
        }
        return this.f849k == i4;
    }

    @Override // E1.c
    public final void i(int i4) {
        int i5 = this.f847i;
        SparseIntArray sparseIntArray = this.f842d;
        Parcel parcel = this.f843e;
        if (i5 >= 0) {
            int i6 = sparseIntArray.get(i5);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i6);
            parcel.writeInt(iDataPosition - i6);
            parcel.setDataPosition(iDataPosition);
        }
        this.f847i = i4;
        sparseIntArray.put(i4, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i4);
    }

    public d(Parcel parcel, int i4, int i5, String str, C0630e c0630e, C0630e c0630e2, C0630e c0630e3) {
        super(c0630e, c0630e2, c0630e3);
        this.f842d = new SparseIntArray();
        this.f847i = -1;
        this.f849k = -1;
        this.f843e = parcel;
        this.f844f = i4;
        this.f845g = i5;
        this.f848j = i4;
        this.f846h = str;
    }
}
