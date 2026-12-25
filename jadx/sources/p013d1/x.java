package p013d1;

import X0.c;
import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import androidx.media3.exoplayer.source.chunk.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p072t.S;
import p072t.m0;

/* JADX INFO: loaded from: classes.dex */
public final class x extends WindowInsetsAnimation$Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S f7553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f7554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f7555c;

    public x(S s3) {
        super(s3.f10804e);
        this.f7555c = new HashMap();
        this.f7553a = s3;
    }

    public final A a(WindowInsetsAnimation windowInsetsAnimation) {
        A a3 = (A) this.f7555c.get(windowInsetsAnimation);
        if (a3 == null) {
            a3 = new A(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                a3.f7489a = new y(windowInsetsAnimation);
            }
            this.f7555c.put(windowInsetsAnimation, a3);
        }
        return a3;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.f7553a.b(a(windowInsetsAnimation));
        this.f7555c.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        S s3 = this.f7553a;
        a(windowInsetsAnimation);
        s3.f10806g = true;
        s3.f10807h = true;
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.f7554b;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.f7554b = arrayList2;
            Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimationG = w.g(list.get(size));
            A a3 = a(windowInsetsAnimationG);
            a3.f7489a.c(windowInsetsAnimationG.getFraction());
            this.f7554b.add(a3);
        }
        S s3 = this.f7553a;
        N nB = N.b(null, windowInsets);
        m0 m0Var = s3.f10805f;
        m0.a(m0Var, nB);
        if (m0Var.f10901r) {
            nB = N.f7515b;
        }
        return nB.a();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        S s3 = this.f7553a;
        a(windowInsetsAnimation);
        c cVarC = c.c(bounds.getLowerBound());
        c cVarC2 = c.c(bounds.getUpperBound());
        s3.f10806g = false;
        a.s();
        return a.n(cVarC.d(), cVarC2.d());
    }
}
