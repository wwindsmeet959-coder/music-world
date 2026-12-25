.class public abstract Landroidx/lifecycle/N;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LI0/E;

.field public static final b:LI0/E;

.field public static final c:LI0/E;

.field public static final d:Ls1/c;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, LI0/E;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, LI0/E;-><init>(I)V

    sput-object v0, Landroidx/lifecycle/N;->a:LI0/E;

    new-instance v0, LI0/E;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, LI0/E;-><init>(I)V

    sput-object v0, Landroidx/lifecycle/N;->b:LI0/E;

    new-instance v0, LI0/E;

    const/16 v1, 0x8

    invoke-direct {v0, v1}, LI0/E;-><init>(I)V

    sput-object v0, Landroidx/lifecycle/N;->c:LI0/E;

    new-instance v0, Ls1/c;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Landroidx/lifecycle/N;->d:Ls1/c;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    return-void
.end method

.method public static final b(Landroidx/lifecycle/T;Lx1/e;Landroidx/lifecycle/v;)V
    .locals 1

    const-string v0, "registry"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "lifecycle"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "androidx.lifecycle.savedstate.vm.tag"

    invoke-virtual {p0, v0}, Landroidx/lifecycle/T;->d(Ljava/lang/String;)Ljava/lang/AutoCloseable;

    move-result-object p0

    check-cast p0, Landroidx/lifecycle/L;

    if-eqz p0, :cond_2

    iget-boolean v0, p0, Landroidx/lifecycle/L;->f:Z

    if-nez v0, :cond_2

    invoke-virtual {p0, p2, p1}, Landroidx/lifecycle/L;->k(Landroidx/lifecycle/v;Lx1/e;)V

    iget-object p0, p2, Landroidx/lifecycle/v;->g:Landroidx/lifecycle/o;

    sget-object v0, Landroidx/lifecycle/o;->e:Landroidx/lifecycle/o;

    if-eq p0, v0, :cond_1

    sget-object v0, Landroidx/lifecycle/o;->g:Landroidx/lifecycle/o;

    invoke-virtual {p0, v0}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result p0

    if-ltz p0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p0, Landroidx/lifecycle/g;

    invoke-direct {p0, p2, p1}, Landroidx/lifecycle/g;-><init>(Landroidx/lifecycle/v;Lx1/e;)V

    invoke-virtual {p2, p0}, Landroidx/lifecycle/v;->a(Landroidx/lifecycle/s;)V

    goto :goto_1

    :cond_1
    :goto_0
    invoke-virtual {p1}, Lx1/e;->d()V

    :cond_2
    :goto_1
    return-void
.end method

.method public static c(Landroid/os/Bundle;Landroid/os/Bundle;)Landroidx/lifecycle/K;
    .locals 5

    if-nez p0, :cond_2

    if-nez p1, :cond_0

    new-instance p0, Landroidx/lifecycle/K;

    invoke-direct {p0}, Landroidx/lifecycle/K;-><init>()V

    goto :goto_1

    :cond_0
    new-instance p0, Ljava/util/HashMap;

    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    invoke-virtual {p1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    const-string v2, "key"

    invoke-static {v2, v1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {p0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    new-instance p1, Landroidx/lifecycle/K;

    invoke-direct {p1, p0}, Landroidx/lifecycle/K;-><init>(Ljava/util/HashMap;)V

    move-object p0, p1

    :goto_1
    return-object p0

    :cond_2
    const-class p1, Landroidx/lifecycle/K;

    invoke-virtual {p1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object p1

    invoke-static {p1}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {p0, p1}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    const-string p1, "keys"

    invoke-virtual {p0, p1}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object p1

    const-string v0, "values"

    invoke-virtual {p0, v0}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object p0

    if-eqz p1, :cond_4

    if-eqz p0, :cond_4

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v0

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ne v0, v1, :cond_4

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_2
    if-ge v2, v1, :cond_3

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    const-string v4, "null cannot be cast to non-null type kotlin.String"

    invoke-static {v4, v3}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v3, Ljava/lang/String;

    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    invoke-interface {v0, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_3
    new-instance p0, Landroidx/lifecycle/K;

    invoke-direct {p0, v0}, Landroidx/lifecycle/K;-><init>(Ljava/util/HashMap;)V

    return-object p0

    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Invalid bundle passed as restored state"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final d(Lr1/c;)Landroidx/lifecycle/K;
    .locals 7

    const-string v0, "<this>"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v0, Landroidx/lifecycle/N;->a:LI0/E;

    invoke-virtual {p0, v0}, Lr1/c;->a(Lr1/b;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lx1/f;

    if-eqz v0, :cond_8

    sget-object v1, Landroidx/lifecycle/N;->b:LI0/E;

    invoke-virtual {p0, v1}, Lr1/c;->a(Lr1/b;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/lifecycle/Y;

    if-eqz v1, :cond_7

    sget-object v2, Landroidx/lifecycle/N;->c:LI0/E;

    invoke-virtual {p0, v2}, Lr1/c;->a(Lr1/b;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/os/Bundle;

    sget-object v3, Ls1/c;->d:Ls1/c;

    invoke-virtual {p0, v3}, Lr1/c;->a(Lr1/b;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    if-eqz p0, :cond_6

    check-cast v0, Lc/l;

    iget-object v0, v0, Lc/l;->g:LC/S;

    iget-object v0, v0, LC/S;->d:Ljava/lang/Object;

    check-cast v0, Lx1/e;

    invoke-virtual {v0}, Lx1/e;->b()Lx1/d;

    move-result-object v0

    instance-of v3, v0, Landroidx/lifecycle/O;

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    check-cast v0, Landroidx/lifecycle/O;

    goto :goto_0

    :cond_0
    move-object v0, v4

    :goto_0
    if-eqz v0, :cond_5

    invoke-static {v1}, Landroidx/lifecycle/N;->g(Landroidx/lifecycle/Y;)Landroidx/lifecycle/P;

    move-result-object v1

    iget-object v1, v1, Landroidx/lifecycle/P;->b:Ljava/util/LinkedHashMap;

    invoke-virtual {v1, p0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/lifecycle/K;

    if-nez v3, :cond_4

    sget-object v3, Landroidx/lifecycle/K;->f:[Ljava/lang/Class;

    invoke-virtual {v0}, Landroidx/lifecycle/O;->b()V

    iget-object v3, v0, Landroidx/lifecycle/O;->c:Landroid/os/Bundle;

    if-eqz v3, :cond_1

    invoke-virtual {v3, p0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v3

    goto :goto_1

    :cond_1
    move-object v3, v4

    :goto_1
    iget-object v5, v0, Landroidx/lifecycle/O;->c:Landroid/os/Bundle;

    if-eqz v5, :cond_2

    invoke-virtual {v5, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    :cond_2
    iget-object v5, v0, Landroidx/lifecycle/O;->c:Landroid/os/Bundle;

    if-eqz v5, :cond_3

    invoke-virtual {v5}, Landroid/os/BaseBundle;->isEmpty()Z

    move-result v5

    const/4 v6, 0x1

    if-ne v5, v6, :cond_3

    iput-object v4, v0, Landroidx/lifecycle/O;->c:Landroid/os/Bundle;

    :cond_3
    invoke-static {v3, v2}, Landroidx/lifecycle/N;->c(Landroid/os/Bundle;Landroid/os/Bundle;)Landroidx/lifecycle/K;

    move-result-object v3

    invoke-interface {v1, p0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    return-object v3

    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "enableSavedStateHandles() wasn\'t called prior to createSavedStateHandle() call"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_6
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "CreationExtras must have a value by `VIEW_MODEL_KEY`"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_8
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final e(Landroid/view/View;)Landroidx/lifecycle/t;
    .locals 1

    const-string v0, "<this>"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v0, Landroidx/lifecycle/Z;->f:Landroidx/lifecycle/Z;

    invoke-static {p0, v0}, LM2/l;->f0(Ljava/lang/Object;LD2/c;)LM2/j;

    move-result-object p0

    sget-object v0, Landroidx/lifecycle/Z;->g:Landroidx/lifecycle/Z;

    invoke-static {p0, v0}, LM2/l;->g0(LM2/j;LD2/c;)LM2/g;

    move-result-object p0

    invoke-static {p0}, LM2/l;->e0(LM2/g;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroidx/lifecycle/t;

    return-object p0
.end method

.method public static final g(Landroidx/lifecycle/Y;)Landroidx/lifecycle/P;
    .locals 3

    new-instance v0, Landroidx/lifecycle/M;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    move-object v1, p0

    check-cast v1, Lc/l;

    invoke-virtual {v1}, Lc/l;->d()LP1/n;

    move-result-object v1

    instance-of v2, p0, Landroidx/lifecycle/j;

    if-eqz v2, :cond_0

    check-cast p0, Landroidx/lifecycle/j;

    check-cast p0, Lc/l;

    invoke-virtual {p0}, Lc/l;->c()Lr1/d;

    move-result-object p0

    goto :goto_0

    :cond_0
    sget-object p0, Lr1/a;->b:Lr1/a;

    :goto_0
    const-string v2, "defaultCreationExtras"

    invoke-static {v2, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v2, LI0/h;

    invoke-direct {v2, v1, v0, p0}, LI0/h;-><init>(LP1/n;Landroidx/lifecycle/V;Lr1/c;)V

    const-class p0, Landroidx/lifecycle/P;

    invoke-static {p0}, LE2/x;->a(Ljava/lang/Class;)LE2/f;

    move-result-object p0

    const-string v0, "androidx.lifecycle.internal.SavedStateHandlesVM"

    invoke-virtual {v2, p0, v0}, LI0/h;->p(LE2/f;Ljava/lang/String;)Landroidx/lifecycle/T;

    move-result-object p0

    check-cast p0, Landroidx/lifecycle/P;

    return-object p0
.end method

.method public static final h(Landroidx/lifecycle/T;)Ls1/a;
    .locals 4

    const-string v0, "<this>"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v0, Landroidx/lifecycle/N;->d:Ls1/c;

    monitor-enter v0

    :try_start_0
    const-string v1, "androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY"

    invoke-virtual {p0, v1}, Landroidx/lifecycle/T;->d(Ljava/lang/String;)Ljava/lang/AutoCloseable;

    move-result-object v1

    check-cast v1, Ls1/a;

    if-nez v1, :cond_0

    sget-object v1, Lu2/j;->d:Lu2/j;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    sget-object v2, LQ2/F;->a:LX2/e;

    sget-object v2, LV2/n;->a:LR2/d;

    iget-object v1, v2, LR2/d;->i:LR2/d;
    :try_end_1
    .catch Lq2/h; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catch_0
    :try_start_2
    new-instance v2, Ls1/a;

    invoke-static {}, LQ2/y;->b()LQ2/m0;

    move-result-object v3

    invoke-interface {v1, v3}, Lu2/i;->z(Lu2/i;)Lu2/i;

    move-result-object v1

    invoke-direct {v2, v1}, Ls1/a;-><init>(Lu2/i;)V

    const-string v1, "androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY"

    invoke-virtual {p0, v1, v2}, Landroidx/lifecycle/T;->b(Ljava/lang/String;Ljava/lang/AutoCloseable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move-object v1, v2

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    return-object v1

    :goto_1
    monitor-exit v0

    throw p0
.end method


# virtual methods
.method public abstract a(Landroidx/lifecycle/s;)V
.end method

.method public abstract f()Landroidx/lifecycle/o;
.end method

.method public abstract i(Landroidx/lifecycle/s;)V
.end method
