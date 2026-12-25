package e3;

import E2.x;
import d3.C0588x;
import d3.M;
import d3.a0;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0588x f7751a = M.a("kotlinx.serialization.json.JsonUnquotedLiteral", a0.f7609a);

    public static final kotlinx.serialization.json.d a(kotlinx.serialization.json.b bVar) {
        kotlinx.serialization.json.d dVar = bVar instanceof kotlinx.serialization.json.d ? (kotlinx.serialization.json.d) bVar : null;
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalArgumentException("Element " + x.a(bVar.getClass()) + " is not a JsonPrimitive");
    }
}
