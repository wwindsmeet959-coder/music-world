package E0;

import android.os.Build;
import android.text.StaticLayout;

/* JADX INFO: loaded from: classes.dex */
public final class q implements w {
    @Override // E0.w
    public StaticLayout a(x xVar) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(xVar.f804a, xVar.f805b, xVar.f806c, xVar.f807d, xVar.f808e);
        builderObtain.setTextDirection(xVar.f809f);
        builderObtain.setAlignment(xVar.f810g);
        builderObtain.setMaxLines(xVar.f811h);
        builderObtain.setEllipsize(xVar.f812i);
        builderObtain.setEllipsizedWidth(xVar.f813j);
        builderObtain.setLineSpacing(xVar.f815l, xVar.f814k);
        builderObtain.setIncludePad(xVar.f817n);
        builderObtain.setBreakStrategy(xVar.f819p);
        builderObtain.setHyphenationFrequency(xVar.f822s);
        builderObtain.setIndents(xVar.f823t, xVar.f824u);
        int i4 = Build.VERSION.SDK_INT;
        r.a(builderObtain, xVar.f816m);
        if (i4 >= 28) {
            t.a(builderObtain, xVar.f818o);
        }
        if (i4 >= 33) {
            u.b(builderObtain, xVar.f820q, xVar.f821r);
        }
        return builderObtain.build();
    }
}
