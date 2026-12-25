package p016e1;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f7690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7691c;

    public a(int i4, d dVar, int i5) {
        this.f7689a = i4;
        this.f7690b = dVar;
        this.f7691c = i5;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f7689a);
        this.f7690b.f7702a.performAction(this.f7691c, bundle);
    }
}
