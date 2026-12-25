package N1;

import E2.l;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import p067r2.u;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable {

    @Deprecated
    public static final Parcelable.Creator<b> CREATOR = new E1.a(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f2597e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b(String str, Map map) {
        this.f2596d = str;
        this.f2597e = map;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (l.a(this.f2596d, bVar.f2596d) && l.a(this.f2597e, bVar.f2597e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f2597e.hashCode() + (this.f2596d.hashCode() * 31);
    }

    public final String toString() {
        return "Key(key=" + this.f2596d + ", extras=" + this.f2597e + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeString(this.f2596d);
        Map map = this.f2597e;
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            parcel.writeString(str);
            parcel.writeString(str2);
        }
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR (r2v0 java.lang.String), (wrap r2.u:0x0000: SGET  A[WRAPPED] (LINE:4) r2.u.d r2.u) A[MD:(java.lang.String, java.util.Map):void (m)] (LINE:5) call: N1.b.<init>(java.lang.String, java.util.Map):void type: THIS */
    public /* synthetic */ b(String str) {
        this(str, u.f10571d);
    }
}
