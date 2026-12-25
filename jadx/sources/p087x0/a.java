package p087x0;

import E2.l;
import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import o3.g;
import p005b0.d;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ActionMode.Callback2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f12237a;

    public a(g gVar) {
        this.f12237a = gVar;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        g gVar = this.f12237a;
        gVar.getClass();
        l.b(menuItem);
        int itemId = menuItem.getItemId();
        if (itemId == 0) {
            D2.a aVar = (D2.a) gVar.f9622c;
            if (aVar != null) {
                aVar.a();
            }
        } else if (itemId == 1) {
            D2.a aVar2 = (D2.a) gVar.f9623d;
            if (aVar2 != null) {
                aVar2.a();
            }
        } else if (itemId == 2) {
            D2.a aVar3 = (D2.a) gVar.f9624e;
            if (aVar3 != null) {
                aVar3.a();
            }
        } else {
            if (itemId != 3) {
                return false;
            }
            D2.a aVar4 = (D2.a) gVar.f9625f;
            if (aVar4 != null) {
                aVar4.a();
            }
        }
        if (actionMode == null) {
            return true;
        }
        actionMode.finish();
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        g gVar = this.f12237a;
        gVar.getClass();
        if (menu == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null menu");
        }
        if (actionMode == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null mode");
        }
        if (((D2.a) gVar.f9622c) != null) {
            g.a(1, menu);
        }
        if (((D2.a) gVar.f9623d) != null) {
            g.a(2, menu);
        }
        if (((D2.a) gVar.f9624e) != null) {
            g.a(3, menu);
        }
        if (((D2.a) gVar.f9625f) != null) {
            g.a(4, menu);
        }
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        D2.a aVar = (D2.a) this.f12237a.f9620a;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.ActionMode.Callback2
    public final void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
        d dVar = (d) this.f12237a.f9621b;
        if (rect != null) {
            rect.set((int) dVar.f7062a, (int) dVar.f7063b, (int) dVar.f7064c, (int) dVar.f7065d);
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        g gVar = this.f12237a;
        gVar.getClass();
        if (actionMode == null || menu == null) {
            return false;
        }
        g.b(menu, 1, (D2.a) gVar.f9622c);
        g.b(menu, 2, (D2.a) gVar.f9623d);
        g.b(menu, 3, (D2.a) gVar.f9624e);
        g.b(menu, 4, (D2.a) gVar.f9625f);
        return true;
    }
}
