package p054o0;

import A.A;
import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f9470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9472c;

    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    public i(List list, A a3) {
        this.f9470a = list;
        MotionEvent motionEvent = a3 != null ? (MotionEvent) ((A) a3.f2f).f2f : null;
        int i4 = 0;
        this.f9471b = motionEvent != null ? motionEvent.getButtonState() : 0;
        MotionEvent motionEvent2 = a3 != null ? (MotionEvent) ((A) a3.f2f).f2f : null;
        if (motionEvent2 != null) {
            motionEvent2.getMetaState();
        }
        MotionEvent motionEvent3 = a3 != null ? (MotionEvent) ((A) a3.f2f).f2f : null;
        int i5 = 1;
        if (motionEvent3 != null) {
            int actionMasked = motionEvent3.getActionMasked();
            if (actionMasked == 0) {
                i4 = 1;
            } else if (actionMasked == 1) {
                i4 = 2;
            } else if (actionMasked != 2) {
                switch (actionMasked) {
                    case 5:
                        i4 = 1;
                        break;
                    case 6:
                        i4 = 2;
                        break;
                    case 7:
                        i4 = 3;
                        break;
                    case 8:
                        i4 = 6;
                        break;
                    case 9:
                        i4 = 4;
                        break;
                    case 10:
                        i4 = 5;
                        break;
                }
            } else {
                i4 = 3;
            }
            i5 = i4;
        } else {
            int size = list.size();
            while (i4 < size) {
                s sVar = (s) list.get(i4);
                if (q.c(sVar)) {
                    i5 = 2;
                } else if (!q.a(sVar)) {
                    i4++;
                }
            }
            i5 = 3;
        }
        this.f9472c = i5;
    }
}
