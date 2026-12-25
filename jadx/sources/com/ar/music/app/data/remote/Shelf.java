package com.ar.music.app.data.remote;

import E2.l;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Shelf {
    public static final int $stable = 8;
    private final List<ShelfItem> items;
    private final String title;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends com.ar.music.app.data.remote.ShelfItem> */
    /* JADX WARN: Multi-variable type inference failed */
    public Shelf(String str, List<? extends ShelfItem> list) {
        l.e("title", str);
        l.e("items", list);
        this.title = str;
        this.items = list;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.ar.music.app.data.remote.Shelf */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Shelf copy$default(Shelf shelf, String str, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = shelf.title;
        }
        if ((i4 & 2) != 0) {
            list = shelf.items;
        }
        return shelf.copy(str, list);
    }

    public final String component1() {
        return this.title;
    }

    public final List<ShelfItem> component2() {
        return this.items;
    }

    public final Shelf copy(String str, List<? extends ShelfItem> list) {
        l.e("title", str);
        l.e("items", list);
        return new Shelf(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Shelf)) {
            return false;
        }
        Shelf shelf = (Shelf) obj;
        return l.a(this.title, shelf.title) && l.a(this.items, shelf.items);
    }

    public final List<ShelfItem> getItems() {
        return this.items;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.items.hashCode() + (this.title.hashCode() * 31);
    }

    public String toString() {
        return "Shelf(title=" + this.title + ", items=" + this.items + ")";
    }
}
