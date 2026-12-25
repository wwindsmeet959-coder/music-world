package p043l1;

import D2.c;
import E2.l;
import E2.m;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f8822e = new a(1);

    @Override // D2.c
    public final Object invoke(Object obj) {
        String strValueOf;
        Map.Entry entry = (Map.Entry) obj;
        l.e("entry", entry);
        Object value = entry.getValue();
        if (value instanceof byte[]) {
            byte[] bArr = (byte[]) value;
            l.e("<this>", bArr);
            StringBuilder sb = new StringBuilder();
            sb.append((CharSequence) "[");
            int i4 = 0;
            for (byte b4 : bArr) {
                i4++;
                if (i4 > 1) {
                    sb.append((CharSequence) ", ");
                }
                sb.append((CharSequence) String.valueOf((int) b4));
            }
            sb.append((CharSequence) "]");
            strValueOf = sb.toString();
            l.d("toString(...)", strValueOf);
        } else {
            strValueOf = String.valueOf(entry.getValue());
        }
        return "  " + ((e) entry.getKey()).f8829a + " = " + strValueOf;
    }
}
