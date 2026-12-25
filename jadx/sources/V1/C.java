package V1;

import J.InterfaceC0102c0;
import Q2.InterfaceC0178w;
import android.app.Activity;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class C extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f3754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f3755e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(Activity activity, InterfaceC0102c0 interfaceC0102c0, p079u2.d dVar) {
        super(2, dVar);
        this.f3754d = activity;
        this.f3755e = interfaceC0102c0;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new C(this.f3754d, this.f3755e, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        C c4 = (C) create((InterfaceC0178w) obj, (p079u2.d) obj2);
        p064q2.y yVar = p064q2.y.f10150a;
        c4.invokeSuspend(yVar);
        return yVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        Display defaultDisplay;
        Object objB;
        Object objB2;
        Object objB3;
        p064q2.a.e(obj);
        p064q2.y yVar = p064q2.y.f10150a;
        Activity activity = this.f3754d;
        if (activity == null) {
            return yVar;
        }
        InterfaceC0102c0 interfaceC0102c0 = this.f3755e;
        if (!((j4) interfaceC0102c0.getValue()).f4695V.f3591d.f3544e) {
            int i4 = ((j4) interfaceC0102c0.getValue()).f4695V.f3590c;
            if (Build.VERSION.SDK_INT < 30 ? (defaultDisplay = activity.getWindowManager().getDefaultDisplay()) != null : (defaultDisplay = activity.getDisplay()) != null) {
                try {
                    objB = defaultDisplay.getMode();
                } catch (Throwable th) {
                    objB = p064q2.a.b(th);
                }
                Object next = null;
                if (objB instanceof p064q2.k) {
                    objB = null;
                }
                Display.Mode mode = (Display.Mode) objB;
                if (mode != null) {
                    try {
                        Display.Mode[] supportedModes = defaultDisplay.getSupportedModes();
                        objB2 = supportedModes != null ? p067r2.k.K(supportedModes) : null;
                    } catch (Throwable th2) {
                        objB2 = p064q2.a.b(th2);
                    }
                    if (objB2 instanceof p064q2.k) {
                        objB2 = null;
                    }
                    List list = (List) objB2;
                    if (list == null) {
                        list = p067r2.t.f10570d;
                    }
                    if (!list.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list) {
                            Display.Mode mode2 = (Display.Mode) obj2;
                            if (mode2.getPhysicalWidth() == mode.getPhysicalWidth() && mode2.getPhysicalHeight() == mode.getPhysicalHeight()) {
                                arrayList.add(obj2);
                            }
                        }
                        int iC = E1.b.C(i4, 60, 120);
                        if (!arrayList.isEmpty()) {
                            list = arrayList;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj3 : list) {
                            if (((Display.Mode) obj3).getRefreshRate() <= iC + 1.0f) {
                                arrayList2.add(obj3);
                            }
                        }
                        Iterator it = arrayList2.iterator();
                        if (it.hasNext()) {
                            next = it.next();
                            if (it.hasNext()) {
                                float refreshRate = ((Display.Mode) next).getRefreshRate();
                                do {
                                    Object next2 = it.next();
                                    float refreshRate2 = ((Display.Mode) next2).getRefreshRate();
                                    if (Float.compare(refreshRate, refreshRate2) < 0) {
                                        next = next2;
                                        refreshRate = refreshRate2;
                                    }
                                } while (it.hasNext());
                            }
                        }
                        Display.Mode mode3 = (Display.Mode) next;
                        if (mode3 != null && ((mode.getRefreshRate() < iC - 1.0f || Math.abs(mode.getRefreshRate() - mode3.getRefreshRate()) >= 1.0f) && mode3.getModeId() != mode.getModeId())) {
                            try {
                                WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
                                attributes.preferredDisplayModeId = mode3.getModeId();
                                activity.getWindow().setAttributes(attributes);
                                objB3 = Boolean.TRUE;
                            } catch (Throwable th3) {
                                objB3 = p064q2.a.b(th3);
                            }
                            Object obj4 = Boolean.FALSE;
                            if (objB3 instanceof p064q2.k) {
                                objB3 = obj4;
                            }
                        }
                    }
                }
            }
        }
        return yVar;
    }
}
