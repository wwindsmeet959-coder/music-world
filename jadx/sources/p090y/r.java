package p090y;

import D2.e;
import E2.m;
import J.C0127p;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: loaded from: classes.dex */
public final class r extends m implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f12570e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(int i4) {
        super(2);
        this.f12570e = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        int i4;
        C0127p c0127p = (C0127p) obj;
        ((Number) obj2).intValue();
        c0127p.V(-1451087197);
        int i5 = this.f12570e;
        if (i5 == 0) {
            throw null;
        }
        c0127p.l(AndroidCompositionLocals_androidKt.f5870a);
        Resources resources = ((Context) c0127p.l(AndroidCompositionLocals_androidKt.f5871b)).getResources();
        if (i5 == 1) {
            i4 = R.string.cut;
        } else if (i5 == 2) {
            i4 = R.string.copy;
        } else if (i5 == 3) {
            i4 = R.string.paste;
        } else {
            if (i5 != 4) {
                throw null;
            }
            i4 = R.string.selectAll;
        }
        String string = resources.getString(i4);
        c0127p.q(false);
        return string;
    }
}
