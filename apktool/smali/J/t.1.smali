.class public final LJ/t;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public final e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;

.field public h:Ljava/lang/Object;

.field public i:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ll/C;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LJ/t;->a:I

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, LJ/t;->b:Ljava/lang/Object;

    .line 8
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LJ/t;->c:Ljava/lang/Object;

    .line 9
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LJ/t;->d:Ljava/lang/Object;

    .line 10
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LJ/t;->e:Ljava/lang/Object;

    .line 11
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LJ/t;->f:Ljava/lang/Object;

    .line 12
    new-instance p1, Ll/r;

    invoke-direct {p1}, Ll/r;-><init>()V

    iput-object p1, p0, LJ/t;->h:Ljava/lang/Object;

    .line 13
    new-instance p1, Ll/r;

    invoke-direct {p1}, Ll/r;-><init>()V

    iput-object p1, p0, LJ/t;->i:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lu0/D;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LJ/t;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ/t;->b:Ljava/lang/Object;

    .line 2
    new-instance v0, Lu0/t;

    invoke-direct {v0, p1}, Lu0/t;-><init>(Lu0/D;)V

    iput-object v0, p0, LJ/t;->c:Ljava/lang/Object;

    .line 3
    iput-object v0, p0, LJ/t;->d:Ljava/lang/Object;

    .line 4
    iget-object p1, v0, Lu0/t;->M:Lu0/n0;

    iput-object p1, p0, LJ/t;->e:Ljava/lang/Object;

    .line 5
    iput-object p1, p0, LJ/t;->f:Ljava/lang/Object;

    return-void
.end method

.method public static final a(LJ/t;LV/p;Lu0/Z;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p1, LV/p;->h:LV/p;

    :goto_0
    if-eqz p1, :cond_3

    sget-object v0, Lu0/W;->a:Lu0/V;

    if-ne p1, v0, :cond_1

    iget-object p1, p0, LJ/t;->b:Ljava/lang/Object;

    check-cast p1, Lu0/D;

    invoke-virtual {p1}, Lu0/D;->s()Lu0/D;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p1, p1, Lu0/D;->y:LJ/t;

    iget-object p1, p1, LJ/t;->c:Ljava/lang/Object;

    check-cast p1, Lu0/t;

    goto :goto_1

    :cond_0
    const/4 p1, 0x0

    :goto_1
    iput-object p1, p2, Lu0/Z;->q:Lu0/Z;

    iput-object p2, p0, LJ/t;->d:Ljava/lang/Object;

    goto :goto_2

    :cond_1
    iget v0, p1, LV/p;->f:I

    and-int/lit8 v0, v0, 0x2

    if-eqz v0, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {p1, p2}, LV/p;->H0(Lu0/Z;)V

    iget-object p1, p1, LV/p;->h:LV/p;

    goto :goto_0

    :cond_3
    :goto_2
    return-void
.end method

.method public static b(LV/o;LV/p;)LV/p;
    .locals 2

    instance-of v0, p0, Lu0/S;

    if-eqz v0, :cond_0

    check-cast p0, Lu0/S;

    invoke-virtual {p0}, Lu0/S;->f()LV/p;

    move-result-object p0

    invoke-static {p0}, Lu0/a0;->g(LV/p;)I

    move-result v0

    iput v0, p0, LV/p;->f:I

    goto :goto_0

    :cond_0
    new-instance v0, Lu0/c;

    invoke-direct {v0}, LV/p;-><init>()V

    invoke-static {p0}, Lu0/a0;->e(LV/o;)I

    move-result v1

    iput v1, v0, LV/p;->f:I

    iput-object p0, v0, Lu0/c;->q:LV/o;

    new-instance p0, Ljava/util/HashSet;

    invoke-direct {p0}, Ljava/util/HashSet;-><init>()V

    iput-object p0, v0, Lu0/c;->s:Ljava/util/HashSet;

    move-object p0, v0

    :goto_0
    iget-boolean v0, p0, LV/p;->p:Z

    if-nez v0, :cond_2

    const/4 v0, 0x1

    iput-boolean v0, p0, LV/p;->l:Z

    iget-object v0, p1, LV/p;->i:LV/p;

    if-eqz v0, :cond_1

    iput-object p0, v0, LV/p;->h:LV/p;

    iput-object v0, p0, LV/p;->i:LV/p;

    :cond_1
    iput-object p0, p1, LV/p;->i:LV/p;

    iput-object p1, p0, LV/p;->h:LV/p;

    return-object p0

    :cond_2
    const-string p0, "A ModifierNodeElement cannot return an already attached node from create() "

    invoke-static {p0}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 p0, 0x0

    throw p0
.end method

.method public static c(LV/p;)LV/p;
    .locals 3

    iget-boolean v0, p0, LV/p;->p:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    sget-object v2, Lu0/a0;->a:Ll/x;

    if-eqz v0, :cond_0

    const/4 v0, -0x1

    const/4 v2, 0x2

    invoke-static {p0, v0, v2}, Lu0/a0;->b(LV/p;II)V

    invoke-virtual {p0}, LV/p;->F0()V

    invoke-virtual {p0}, LV/p;->z0()V

    goto :goto_0

    :cond_0
    const-string p0, "autoInvalidateRemovedNode called on unattached node"

    invoke-static {p0}, Ld1/r;->r(Ljava/lang/String;)V

    throw v1

    :cond_1
    :goto_0
    iget-object v0, p0, LV/p;->i:LV/p;

    iget-object v2, p0, LV/p;->h:LV/p;

    if-eqz v0, :cond_2

    iput-object v2, v0, LV/p;->h:LV/p;

    iput-object v1, p0, LV/p;->i:LV/p;

    :cond_2
    if-eqz v2, :cond_3

    iput-object v0, v2, LV/p;->i:LV/p;

    iput-object v1, p0, LV/p;->h:LV/p;

    :cond_3
    invoke-static {v2}, LE2/l;->b(Ljava/lang/Object;)V

    return-object v2
.end method

.method public static l(LV/o;LV/o;LV/p;)V
    .locals 2

    instance-of p0, p0, Lu0/S;

    const/4 v0, 0x1

    if-eqz p0, :cond_1

    instance-of p0, p1, Lu0/S;

    if-eqz p0, :cond_1

    check-cast p1, Lu0/S;

    sget-object p0, Lu0/W;->a:Lu0/V;

    const-string p0, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe"

    invoke-static {p0, p2}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p1, p2}, Lu0/S;->g(LV/p;)V

    iget-boolean p0, p2, LV/p;->p:Z

    if-eqz p0, :cond_0

    invoke-static {p2}, Lu0/a0;->d(LV/p;)V

    goto :goto_0

    :cond_0
    iput-boolean v0, p2, LV/p;->m:Z

    goto :goto_0

    :cond_1
    instance-of p0, p2, Lu0/c;

    if-eqz p0, :cond_5

    move-object p0, p2

    check-cast p0, Lu0/c;

    iget-boolean v1, p0, LV/p;->p:Z

    if-eqz v1, :cond_2

    invoke-virtual {p0}, Lu0/c;->J0()V

    :cond_2
    iput-object p1, p0, Lu0/c;->q:LV/o;

    invoke-static {p1}, Lu0/a0;->e(LV/o;)I

    move-result p1

    iput p1, p0, LV/p;->f:I

    iget-boolean p1, p0, LV/p;->p:Z

    if-eqz p1, :cond_3

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Lu0/c;->I0(Z)V

    :cond_3
    iget-boolean p0, p2, LV/p;->p:Z

    if-eqz p0, :cond_4

    invoke-static {p2}, Lu0/a0;->d(LV/p;)V

    goto :goto_0

    :cond_4
    iput-boolean v0, p2, LV/p;->m:Z

    :goto_0
    return-void

    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Unknown Modifier.Node type"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public d()V
    .locals 3

    iget-object v0, p0, LJ/t;->b:Ljava/lang/Object;

    check-cast v0, Ll/C;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "Compose:abandons"

    invoke-static {v1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {v0}, Ll/C;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    move-object v1, v0

    check-cast v1, LM2/h;

    iget-object v1, v1, LM2/h;->e:Ljava/lang/Object;

    check-cast v1, LM2/k;

    invoke-virtual {v1}, LM2/k;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, LM2/h;

    iget-object v1, v1, LM2/h;->e:Ljava/lang/Object;

    check-cast v1, LM2/k;

    invoke-virtual {v1}, LM2/k;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LJ/A0;

    move-object v2, v0

    check-cast v2, LM2/h;

    invoke-virtual {v2}, LM2/h;->remove()V

    invoke-interface {v1}, LJ/A0;->c()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    invoke-static {}, Landroid/os/Trace;->endSection()V

    goto :goto_2

    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0

    :cond_1
    :goto_2
    return-void
.end method

.method public e()V
    .locals 6

    const/high16 v0, -0x80000000

    invoke-virtual {p0, v0}, LJ/t;->g(I)V

    iget-object v0, p0, LJ/t;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    iget-object v2, p0, LJ/t;->b:Ljava/lang/Object;

    check-cast v2, Ll/C;

    if-nez v1, :cond_4

    const-string v1, "Compose:onForgotten"

    invoke-static {v1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    :try_start_0
    iget-object v1, p0, LJ/t;->g:Ljava/lang/Object;

    check-cast v1, Ll/D;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    :goto_0
    const/4 v4, -0x1

    if-ge v4, v3, :cond_3

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, LJ/A0;

    if-eqz v5, :cond_0

    invoke-virtual {v2, v4}, Ll/C;->remove(Ljava/lang/Object;)Z

    move-object v5, v4

    check-cast v5, LJ/A0;

    invoke-interface {v5}, LJ/A0;->d()V

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_3

    :cond_0
    :goto_1
    instance-of v5, v4, LJ/j;

    if-eqz v5, :cond_2

    if-eqz v1, :cond_1

    invoke-virtual {v1, v4}, Ll/D;->c(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    check-cast v4, LJ/j;

    invoke-interface {v4}, LJ/j;->b()V

    goto :goto_2

    :cond_1
    check-cast v4, LJ/j;

    invoke-interface {v4}, LJ/j;->c()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_2
    :goto_2
    add-int/lit8 v3, v3, -0x1

    goto :goto_0

    :cond_3
    invoke-static {}, Landroid/os/Trace;->endSection()V

    goto :goto_4

    :goto_3
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0

    :cond_4
    :goto_4
    iget-object v0, p0, LJ/t;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_6

    const-string v1, "Compose:onRemembered"

    invoke-static {v1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    :try_start_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v3, 0x0

    :goto_5
    if-ge v3, v1, :cond_5

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LJ/A0;

    invoke-virtual {v2, v4}, Ll/C;->remove(Ljava/lang/Object;)Z

    invoke-interface {v4}, LJ/A0;->a()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    add-int/lit8 v3, v3, 0x1

    goto :goto_5

    :catchall_1
    move-exception v0

    goto :goto_6

    :cond_5
    invoke-static {}, Landroid/os/Trace;->endSection()V

    goto :goto_7

    :goto_6
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0

    :cond_6
    :goto_7
    return-void
.end method

.method public f(I)Z
    .locals 1

    iget-object v0, p0, LJ/t;->f:Ljava/lang/Object;

    check-cast v0, LV/p;

    iget v0, v0, LV/p;->g:I

    and-int/2addr p1, v0

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public g(I)V
    .locals 10

    iget-object v0, p0, LJ/t;->f:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_7

    const/4 v1, 0x0

    const/4 v2, 0x0

    move v5, v1

    move-object v3, v2

    move-object v4, v3

    :goto_0
    iget-object v6, p0, LJ/t;->i:Ljava/lang/Object;

    check-cast v6, Ll/r;

    iget v7, v6, Ll/r;->b:I

    const-string v8, "null cannot be cast to non-null type androidx.collection.MutableIntList"

    if-ge v5, v7, :cond_2

    invoke-virtual {v6, v5}, Ll/r;->c(I)I

    move-result v7

    if-gt p1, v7, :cond_1

    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object v7

    invoke-virtual {v6, v5}, Ll/r;->d(I)I

    move-result v6

    iget-object v9, p0, LJ/t;->h:Ljava/lang/Object;

    check-cast v9, Ll/r;

    invoke-virtual {v9, v5}, Ll/r;->d(I)I

    move-result v9

    if-nez v2, :cond_0

    filled-new-array {v7}, [Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lr2/m;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v2

    new-instance v4, Ll/r;

    invoke-direct {v4}, Ll/r;-><init>()V

    invoke-virtual {v4, v6}, Ll/r;->a(I)V

    new-instance v3, Ll/r;

    invoke-direct {v3}, Ll/r;-><init>()V

    invoke-virtual {v3, v9}, Ll/r;->a(I)V

    goto :goto_0

    :cond_0
    invoke-static {v8, v3}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v8, v4}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v2, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v4, v6}, Ll/r;->a(I)V

    invoke-virtual {v3, v9}, Ll/r;->a(I)V

    goto :goto_0

    :cond_1
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_2
    if-eqz v2, :cond_7

    invoke-static {v8, v3}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v8, v4}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result p1

    add-int/lit8 p1, p1, -0x1

    :goto_1
    if-ge v1, p1, :cond_6

    add-int/lit8 v0, v1, 0x1

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v5

    move v6, v0

    :goto_2
    if-ge v6, v5, :cond_5

    invoke-virtual {v4, v1}, Ll/r;->c(I)I

    move-result v7

    invoke-virtual {v4, v6}, Ll/r;->c(I)I

    move-result v8

    if-lt v7, v8, :cond_3

    if-ne v8, v7, :cond_4

    invoke-virtual {v3, v1}, Ll/r;->c(I)I

    move-result v7

    invoke-virtual {v3, v6}, Ll/r;->c(I)I

    move-result v8

    if-ge v7, v8, :cond_4

    :cond_3
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    invoke-interface {v2, v1, v8}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v2, v6, v7}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v3, v1}, Ll/r;->c(I)I

    move-result v7

    invoke-virtual {v3, v6}, Ll/r;->c(I)I

    move-result v8

    invoke-virtual {v3, v1, v8}, Ll/r;->e(II)V

    invoke-virtual {v3, v6, v7}, Ll/r;->e(II)V

    invoke-virtual {v4, v1}, Ll/r;->c(I)I

    move-result v7

    invoke-virtual {v4, v6}, Ll/r;->c(I)I

    move-result v8

    invoke-virtual {v4, v1, v8}, Ll/r;->e(II)V

    invoke-virtual {v4, v6, v7}, Ll/r;->e(II)V

    :cond_4
    add-int/lit8 v6, v6, 0x1

    goto :goto_2

    :cond_5
    move v1, v0

    goto :goto_1

    :cond_6
    iget-object p1, p0, LJ/t;->d:Ljava/lang/Object;

    check-cast p1, Ljava/util/ArrayList;

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    :cond_7
    return-void
.end method

.method public h(IIILjava/lang/Object;)V
    .locals 0

    invoke-virtual {p0, p1}, LJ/t;->g(I)V

    if-ltz p3, :cond_0

    if-ge p3, p1, :cond_0

    iget-object p1, p0, LJ/t;->f:Ljava/lang/Object;

    check-cast p1, Ljava/util/ArrayList;

    invoke-virtual {p1, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, LJ/t;->h:Ljava/lang/Object;

    check-cast p1, Ll/r;

    invoke-virtual {p1, p2}, Ll/r;->a(I)V

    iget-object p1, p0, LJ/t;->i:Ljava/lang/Object;

    check-cast p1, Ll/r;

    invoke-virtual {p1, p3}, Ll/r;->a(I)V

    goto :goto_0

    :cond_0
    iget-object p1, p0, LJ/t;->d:Ljava/lang/Object;

    check-cast p1, Ljava/util/ArrayList;

    invoke-virtual {p1, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_0
    return-void
.end method

.method public i()V
    .locals 2

    iget-object v0, p0, LJ/t;->f:Ljava/lang/Object;

    check-cast v0, LV/p;

    :goto_0
    if-eqz v0, :cond_2

    invoke-virtual {v0}, LV/p;->E0()V

    iget-boolean v1, v0, LV/p;->l:Z

    if-eqz v1, :cond_0

    invoke-static {v0}, Lu0/a0;->a(LV/p;)V

    :cond_0
    iget-boolean v1, v0, LV/p;->m:Z

    if-eqz v1, :cond_1

    invoke-static {v0}, Lu0/a0;->d(LV/p;)V

    :cond_1
    const/4 v1, 0x0

    iput-boolean v1, v0, LV/p;->l:Z

    iput-boolean v1, v0, LV/p;->m:Z

    iget-object v0, v0, LV/p;->i:LV/p;

    goto :goto_0

    :cond_2
    return-void
.end method

.method public j(ILL/d;LL/d;LV/p;Z)V
    .locals 29

    move-object/from16 v7, p0

    move/from16 v8, p1

    move-object/from16 v9, p2

    move-object/from16 v10, p3

    iget-object v0, v7, LJ/t;->i:Ljava/lang/Object;

    check-cast v0, Lu0/U;

    if-nez v0, :cond_0

    new-instance v11, Lu0/U;

    move-object v0, v11

    move-object/from16 v1, p0

    move-object/from16 v2, p4

    move/from16 v3, p1

    move-object/from16 v4, p2

    move-object/from16 v5, p3

    move/from16 v6, p5

    invoke-direct/range {v0 .. v6}, Lu0/U;-><init>(LJ/t;LV/p;ILL/d;LL/d;Z)V

    iput-object v11, v7, LJ/t;->i:Ljava/lang/Object;

    goto :goto_0

    :cond_0
    move-object/from16 v1, p4

    iput-object v1, v0, Lu0/U;->a:LV/p;

    iput v8, v0, Lu0/U;->b:I

    iput-object v9, v0, Lu0/U;->c:LL/d;

    iput-object v10, v0, Lu0/U;->d:LL/d;

    move/from16 v1, p5

    iput-boolean v1, v0, Lu0/U;->e:Z

    :goto_0
    iget v1, v9, LL/d;->f:I

    sub-int/2addr v1, v8

    iget v2, v10, LL/d;->f:I

    sub-int/2addr v2, v8

    add-int v3, v1, v2

    const/4 v4, 0x1

    add-int/2addr v3, v4

    const/4 v5, 0x2

    div-int/2addr v3, v5

    new-instance v6, LJ/O;

    mul-int/lit8 v8, v3, 0x3

    invoke-direct {v6, v8}, LJ/O;-><init>(I)V

    new-instance v8, LJ/O;

    mul-int/lit8 v9, v3, 0x4

    invoke-direct {v8, v9}, LJ/O;-><init>(I)V

    const/4 v9, 0x0

    invoke-virtual {v8, v9, v1, v9, v2}, LJ/O;->d(IIII)V

    mul-int/2addr v3, v5

    add-int/2addr v3, v4

    new-array v10, v3, [I

    new-array v11, v3, [I

    const/4 v12, 0x5

    new-array v12, v12, [I

    :goto_1
    iget v13, v8, LJ/O;->b:I

    if-eqz v13, :cond_1b

    iget-object v15, v8, LJ/O;->a:[I

    add-int/lit8 v14, v13, -0x1

    iput v14, v8, LJ/O;->b:I

    aget v14, v15, v14

    add-int/lit8 v9, v13, -0x2

    iput v9, v8, LJ/O;->b:I

    aget v9, v15, v9

    add-int/lit8 v5, v13, -0x3

    iput v5, v8, LJ/O;->b:I

    aget v5, v15, v5

    add-int/lit8 v13, v13, -0x4

    iput v13, v8, LJ/O;->b:I

    aget v13, v15, v13

    sub-int v15, v5, v13

    sub-int v7, v14, v9

    if-lt v15, v4, :cond_1

    if-ge v7, v4, :cond_2

    :cond_1
    move/from16 v23, v1

    move/from16 v24, v2

    move/from16 p5, v3

    goto/16 :goto_14

    :cond_2
    add-int v16, v15, v7

    add-int/lit8 v16, v16, 0x1

    const/16 v17, 0x2

    div-int/lit8 v4, v16, 0x2

    div-int/lit8 v16, v3, 0x2

    add-int/lit8 v17, v16, 0x1

    aput v13, v10, v17

    aput v5, v11, v17

    move/from16 p5, v3

    const/4 v3, 0x0

    :goto_2
    if-ge v3, v4, :cond_1a

    sub-int v17, v15, v7

    invoke-static/range {v17 .. v17}, Ljava/lang/Math;->abs(I)I

    move-result v18

    move/from16 v20, v4

    const/16 v19, 0x2

    rem-int/lit8 v4, v18, 0x2

    move/from16 v18, v7

    const/4 v7, 0x1

    if-ne v4, v7, :cond_3

    const/4 v4, 0x1

    goto :goto_3

    :cond_3
    const/4 v4, 0x0

    :goto_3
    neg-int v7, v3

    move/from16 v19, v15

    move v15, v7

    :goto_4
    const/16 v21, 0x4

    if-gt v15, v3, :cond_c

    if-eq v15, v7, :cond_6

    if-eq v15, v3, :cond_4

    add-int/lit8 v22, v15, 0x1

    add-int v22, v22, v16

    move/from16 v23, v1

    aget v1, v10, v22

    add-int/lit8 v22, v15, -0x1

    add-int v22, v22, v16

    move/from16 v24, v2

    aget v2, v10, v22

    if-le v1, v2, :cond_5

    goto :goto_5

    :cond_4
    move/from16 v23, v1

    move/from16 v24, v2

    :cond_5
    add-int/lit8 v1, v15, -0x1

    add-int v1, v1, v16

    aget v1, v10, v1

    add-int/lit8 v2, v1, 0x1

    goto :goto_6

    :cond_6
    move/from16 v23, v1

    move/from16 v24, v2

    :goto_5
    add-int/lit8 v1, v15, 0x1

    add-int v1, v1, v16

    aget v1, v10, v1

    move v2, v1

    :goto_6
    sub-int v22, v2, v13

    add-int v22, v22, v9

    sub-int v22, v22, v15

    if-eqz v3, :cond_8

    if-eq v2, v1, :cond_7

    goto :goto_7

    :cond_7
    add-int/lit8 v25, v22, -0x1

    goto :goto_8

    :cond_8
    :goto_7
    move/from16 v25, v22

    :goto_8
    move/from16 v28, v22

    move-object/from16 v22, v8

    move/from16 v8, v28

    :goto_9
    if-ge v2, v5, :cond_9

    if-ge v8, v14, :cond_9

    invoke-virtual {v0, v2, v8}, Lu0/U;->a(II)Z

    move-result v26

    if-eqz v26, :cond_9

    add-int/lit8 v2, v2, 0x1

    add-int/lit8 v8, v8, 0x1

    goto :goto_9

    :cond_9
    add-int v26, v16, v15

    aput v2, v10, v26

    move/from16 v26, v4

    if-eqz v4, :cond_a

    sub-int v4, v17, v15

    move-object/from16 v27, v6

    add-int/lit8 v6, v7, 0x1

    if-lt v4, v6, :cond_b

    add-int/lit8 v6, v3, -0x1

    if-gt v4, v6, :cond_b

    add-int v4, v16, v4

    aget v4, v11, v4

    if-gt v4, v2, :cond_b

    const/4 v4, 0x0

    aput v1, v12, v4

    const/4 v1, 0x1

    aput v25, v12, v1

    const/4 v1, 0x2

    aput v2, v12, v1

    const/4 v1, 0x3

    aput v8, v12, v1

    aput v4, v12, v21

    move/from16 v25, v5

    move/from16 v26, v14

    const/4 v1, 0x1

    const/4 v2, 0x3

    goto/16 :goto_10

    :cond_a
    move-object/from16 v27, v6

    :cond_b
    add-int/lit8 v15, v15, 0x2

    move-object/from16 v8, v22

    move/from16 v1, v23

    move/from16 v2, v24

    move/from16 v4, v26

    move-object/from16 v6, v27

    goto/16 :goto_4

    :cond_c
    move/from16 v23, v1

    move/from16 v24, v2

    move-object/from16 v27, v6

    move-object/from16 v22, v8

    rem-int/lit8 v1, v17, 0x2

    if-nez v1, :cond_d

    const/4 v1, 0x1

    goto :goto_a

    :cond_d
    const/4 v1, 0x0

    :goto_a
    move v2, v7

    :goto_b
    if-gt v2, v3, :cond_19

    if-eq v2, v7, :cond_f

    if-eq v2, v3, :cond_e

    add-int/lit8 v4, v2, 0x1

    add-int v4, v4, v16

    aget v4, v11, v4

    add-int/lit8 v6, v2, -0x1

    add-int v6, v6, v16

    aget v6, v11, v6

    if-ge v4, v6, :cond_e

    goto :goto_c

    :cond_e
    add-int/lit8 v4, v2, -0x1

    add-int v4, v4, v16

    aget v4, v11, v4

    add-int/lit8 v6, v4, -0x1

    goto :goto_d

    :cond_f
    :goto_c
    add-int/lit8 v4, v2, 0x1

    add-int v4, v4, v16

    aget v4, v11, v4

    move v6, v4

    :goto_d
    sub-int v8, v5, v6

    sub-int/2addr v8, v2

    sub-int v8, v14, v8

    if-eqz v3, :cond_11

    if-eq v6, v4, :cond_10

    goto :goto_e

    :cond_10
    add-int/lit8 v15, v8, 0x1

    goto :goto_f

    :cond_11
    :goto_e
    move v15, v8

    :goto_f
    if-le v6, v13, :cond_12

    if-le v8, v9, :cond_12

    move/from16 v25, v5

    add-int/lit8 v5, v6, -0x1

    move/from16 v26, v14

    add-int/lit8 v14, v8, -0x1

    invoke-virtual {v0, v5, v14}, Lu0/U;->a(II)Z

    move-result v5

    if-eqz v5, :cond_13

    add-int/lit8 v6, v6, -0x1

    add-int/lit8 v8, v8, -0x1

    move/from16 v5, v25

    move/from16 v14, v26

    goto :goto_f

    :cond_12
    move/from16 v25, v5

    move/from16 v26, v14

    :cond_13
    add-int v5, v16, v2

    aput v6, v11, v5

    if-eqz v1, :cond_18

    sub-int v5, v17, v2

    if-lt v5, v7, :cond_18

    if-gt v5, v3, :cond_18

    add-int v5, v16, v5

    aget v5, v10, v5

    if-lt v5, v6, :cond_18

    const/4 v5, 0x0

    aput v6, v12, v5

    const/4 v1, 0x1

    aput v8, v12, v1

    const/4 v2, 0x2

    aput v4, v12, v2

    const/4 v2, 0x3

    aput v15, v12, v2

    aput v1, v12, v21

    :goto_10
    invoke-static {v12}, Lu0/f;->m([I)I

    move-result v3

    if-lez v3, :cond_17

    aget v3, v12, v2

    aget v2, v12, v1

    sub-int/2addr v3, v2

    const/4 v1, 0x2

    aget v4, v12, v1

    const/4 v1, 0x0

    aget v5, v12, v1

    sub-int/2addr v4, v5

    if-eq v3, v4, :cond_16

    aget v1, v12, v21

    if-eqz v1, :cond_14

    invoke-static {v12}, Lu0/f;->m([I)I

    move-result v1

    move-object/from16 v6, v27

    invoke-virtual {v6, v5, v2, v1}, LJ/O;->c(III)V

    goto :goto_11

    :cond_14
    move-object/from16 v6, v27

    if-le v3, v4, :cond_15

    add-int/lit8 v2, v2, 0x1

    invoke-static {v12}, Lu0/f;->m([I)I

    move-result v1

    invoke-virtual {v6, v5, v2, v1}, LJ/O;->c(III)V

    goto :goto_11

    :cond_15
    add-int/lit8 v5, v5, 0x1

    invoke-static {v12}, Lu0/f;->m([I)I

    move-result v1

    invoke-virtual {v6, v5, v2, v1}, LJ/O;->c(III)V

    goto :goto_11

    :cond_16
    move-object/from16 v6, v27

    invoke-virtual {v6, v5, v2, v4}, LJ/O;->c(III)V

    :goto_11
    const/4 v1, 0x0

    goto :goto_12

    :cond_17
    move-object/from16 v6, v27

    goto :goto_11

    :goto_12
    aget v2, v12, v1

    const/4 v1, 0x1

    aget v3, v12, v1

    move-object/from16 v4, v22

    invoke-virtual {v4, v13, v2, v9, v3}, LJ/O;->d(IIII)V

    const/4 v1, 0x2

    aget v2, v12, v1

    const/4 v1, 0x3

    aget v1, v12, v1

    move/from16 v8, v25

    move/from16 v5, v26

    invoke-virtual {v4, v2, v8, v1, v5}, LJ/O;->d(IIII)V

    :goto_13
    const/4 v5, 0x2

    move-object/from16 v7, p0

    move/from16 v3, p5

    move-object v8, v4

    move/from16 v1, v23

    move/from16 v2, v24

    const/4 v9, 0x0

    const/4 v4, 0x1

    goto/16 :goto_1

    :cond_18
    move-object/from16 v4, v22

    move/from16 v8, v25

    move/from16 v5, v26

    move-object/from16 v6, v27

    add-int/lit8 v2, v2, 0x2

    move-object/from16 v22, v4

    move v14, v5

    move-object/from16 v27, v6

    move v5, v8

    goto/16 :goto_b

    :cond_19
    move v8, v5

    move v5, v14

    move-object/from16 v4, v22

    move-object/from16 v6, v27

    add-int/lit8 v3, v3, 0x1

    move v5, v8

    move/from16 v7, v18

    move/from16 v15, v19

    move/from16 v1, v23

    move/from16 v2, v24

    move-object v8, v4

    move/from16 v4, v20

    goto/16 :goto_2

    :cond_1a
    move/from16 v23, v1

    move/from16 v24, v2

    :goto_14
    move-object v4, v8

    goto :goto_13

    :cond_1b
    move/from16 v23, v1

    move/from16 v24, v2

    iget v1, v6, LJ/O;->b:I

    rem-int/lit8 v2, v1, 0x3

    if-nez v2, :cond_27

    const/4 v2, 0x3

    if-le v1, v2, :cond_1c

    sub-int/2addr v1, v2

    const/4 v4, 0x0

    invoke-virtual {v6, v4, v1}, LJ/O;->e(II)V

    :goto_15
    move/from16 v1, v23

    move/from16 v2, v24

    goto :goto_16

    :cond_1c
    const/4 v4, 0x0

    goto :goto_15

    :goto_16
    invoke-virtual {v6, v1, v2, v4}, LJ/O;->c(III)V

    move v1, v4

    move v2, v1

    move v3, v2

    :cond_1d
    iget v5, v6, LJ/O;->b:I

    if-ge v1, v5, :cond_25

    iget-object v5, v6, LJ/O;->a:[I

    aget v7, v5, v1

    add-int/lit8 v8, v1, 0x2

    aget v8, v5, v8

    sub-int/2addr v7, v8

    add-int/lit8 v9, v1, 0x1

    aget v5, v5, v9

    sub-int/2addr v5, v8

    add-int/lit8 v1, v1, 0x3

    :goto_17
    iget-object v9, v0, Lu0/U;->f:LJ/t;

    if-ge v2, v7, :cond_20

    iget-object v10, v0, Lu0/U;->a:LV/p;

    iget-object v10, v10, LV/p;->i:LV/p;

    invoke-static {v10}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v11, v10, LV/p;->f:I

    const/4 v12, 0x2

    and-int/2addr v11, v12

    if-eqz v11, :cond_1f

    iget-object v11, v10, LV/p;->k:Lu0/Z;

    invoke-static {v11}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v13, v11, Lu0/Z;->q:Lu0/Z;

    iget-object v11, v11, Lu0/Z;->p:Lu0/Z;

    invoke-static {v11}, LE2/l;->b(Ljava/lang/Object;)V

    if-nez v13, :cond_1e

    goto :goto_18

    :cond_1e
    iput-object v11, v13, Lu0/Z;->p:Lu0/Z;

    :goto_18
    iput-object v13, v11, Lu0/Z;->q:Lu0/Z;

    iget-object v13, v0, Lu0/U;->a:LV/p;

    invoke-static {v9, v13, v11}, LJ/t;->a(LJ/t;LV/p;Lu0/Z;)V

    :cond_1f
    invoke-static {v10}, LJ/t;->c(LV/p;)LV/p;

    move-result-object v9

    iput-object v9, v0, Lu0/U;->a:LV/p;

    add-int/lit8 v2, v2, 0x1

    goto :goto_17

    :cond_20
    const/4 v12, 0x2

    :goto_19
    if-ge v3, v5, :cond_23

    iget v7, v0, Lu0/U;->b:I

    add-int/2addr v7, v3

    iget-object v10, v0, Lu0/U;->a:LV/p;

    iget-object v11, v0, Lu0/U;->d:LL/d;

    iget-object v11, v11, LL/d;->d:[Ljava/lang/Object;

    aget-object v7, v11, v7

    check-cast v7, LV/o;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7, v10}, LJ/t;->b(LV/o;LV/p;)LV/p;

    move-result-object v7

    iput-object v7, v0, Lu0/U;->a:LV/p;

    iget-boolean v10, v0, Lu0/U;->e:Z

    if-eqz v10, :cond_22

    iget-object v7, v7, LV/p;->i:LV/p;

    invoke-static {v7}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v7, v7, LV/p;->k:Lu0/Z;

    invoke-static {v7}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v10, v0, Lu0/U;->a:LV/p;

    invoke-static {v10}, Lu0/f;->g(LV/p;)Lu0/w;

    move-result-object v10

    if-eqz v10, :cond_21

    new-instance v11, Lu0/y;

    iget-object v13, v9, LJ/t;->b:Ljava/lang/Object;

    check-cast v13, Lu0/D;

    invoke-direct {v11, v13, v10}, Lu0/y;-><init>(Lu0/D;Lu0/w;)V

    iget-object v10, v0, Lu0/U;->a:LV/p;

    invoke-virtual {v10, v11}, LV/p;->H0(Lu0/Z;)V

    iget-object v10, v0, Lu0/U;->a:LV/p;

    invoke-static {v9, v10, v11}, LJ/t;->a(LJ/t;LV/p;Lu0/Z;)V

    iget-object v10, v7, Lu0/Z;->q:Lu0/Z;

    iput-object v10, v11, Lu0/Z;->q:Lu0/Z;

    iput-object v7, v11, Lu0/Z;->p:Lu0/Z;

    iput-object v11, v7, Lu0/Z;->q:Lu0/Z;

    goto :goto_1a

    :cond_21
    iget-object v10, v0, Lu0/U;->a:LV/p;

    invoke-virtual {v10, v7}, LV/p;->H0(Lu0/Z;)V

    :goto_1a
    iget-object v7, v0, Lu0/U;->a:LV/p;

    invoke-virtual {v7}, LV/p;->y0()V

    iget-object v7, v0, Lu0/U;->a:LV/p;

    invoke-virtual {v7}, LV/p;->E0()V

    iget-object v7, v0, Lu0/U;->a:LV/p;

    invoke-static {v7}, Lu0/a0;->a(LV/p;)V

    const/4 v10, 0x1

    goto :goto_1b

    :cond_22
    const/4 v10, 0x1

    iput-boolean v10, v7, LV/p;->l:Z

    :goto_1b
    add-int/lit8 v3, v3, 0x1

    goto :goto_19

    :cond_23
    const/4 v10, 0x1

    :goto_1c
    add-int/lit8 v5, v8, -0x1

    if-lez v8, :cond_1d

    iget-object v7, v0, Lu0/U;->a:LV/p;

    iget-object v7, v7, LV/p;->i:LV/p;

    invoke-static {v7}, LE2/l;->b(Ljava/lang/Object;)V

    iput-object v7, v0, Lu0/U;->a:LV/p;

    iget-object v7, v0, Lu0/U;->c:LL/d;

    iget v8, v0, Lu0/U;->b:I

    add-int v11, v8, v2

    iget-object v7, v7, LL/d;->d:[Ljava/lang/Object;

    aget-object v7, v7, v11

    check-cast v7, LV/o;

    iget-object v11, v0, Lu0/U;->d:LL/d;

    add-int/2addr v8, v3

    iget-object v11, v11, LL/d;->d:[Ljava/lang/Object;

    aget-object v8, v11, v8

    check-cast v8, LV/o;

    invoke-static {v7, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_24

    iget-object v11, v0, Lu0/U;->a:LV/p;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7, v8, v11}, LJ/t;->l(LV/o;LV/o;LV/p;)V

    goto :goto_1d

    :cond_24
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :goto_1d
    add-int/lit8 v2, v2, 0x1

    add-int/lit8 v3, v3, 0x1

    move v8, v5

    goto :goto_1c

    :cond_25
    move-object/from16 v1, p0

    iget-object v0, v1, LJ/t;->e:Ljava/lang/Object;

    check-cast v0, Lu0/n0;

    iget-object v0, v0, LV/p;->h:LV/p;

    move v9, v4

    :goto_1e
    if-eqz v0, :cond_26

    sget-object v2, Lu0/W;->a:Lu0/V;

    if-eq v0, v2, :cond_26

    iget v2, v0, LV/p;->f:I

    or-int/2addr v9, v2

    iput v9, v0, LV/p;->g:I

    iget-object v0, v0, LV/p;->h:LV/p;

    goto :goto_1e

    :cond_26
    return-void

    :cond_27
    move-object/from16 v1, p0

    const-string v0, "Array size not a multiple of 3"

    invoke-static {v0}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public k()V
    .locals 5

    iget-object v0, p0, LJ/t;->e:Ljava/lang/Object;

    check-cast v0, Lu0/n0;

    iget-object v0, v0, LV/p;->h:LV/p;

    iget-object v1, p0, LJ/t;->c:Ljava/lang/Object;

    check-cast v1, Lu0/t;

    :goto_0
    iget-object v2, p0, LJ/t;->b:Ljava/lang/Object;

    check-cast v2, Lu0/D;

    if-eqz v0, :cond_3

    invoke-static {v0}, Lu0/f;->g(LV/p;)Lu0/w;

    move-result-object v3

    if-eqz v3, :cond_2

    iget-object v4, v0, LV/p;->k:Lu0/Z;

    if-eqz v4, :cond_0

    check-cast v4, Lu0/y;

    iget-object v2, v4, Lu0/y;->M:Lu0/w;

    invoke-virtual {v4, v3}, Lu0/y;->s1(Lu0/w;)V

    if-eq v2, v0, :cond_1

    iget-object v2, v4, Lu0/Z;->G:Lu0/e0;

    if-eqz v2, :cond_1

    invoke-interface {v2}, Lu0/e0;->invalidate()V

    goto :goto_1

    :cond_0
    new-instance v4, Lu0/y;

    invoke-direct {v4, v2, v3}, Lu0/y;-><init>(Lu0/D;Lu0/w;)V

    invoke-virtual {v0, v4}, LV/p;->H0(Lu0/Z;)V

    :cond_1
    :goto_1
    iput-object v4, v1, Lu0/Z;->q:Lu0/Z;

    iput-object v1, v4, Lu0/Z;->p:Lu0/Z;

    move-object v1, v4

    goto :goto_2

    :cond_2
    invoke-virtual {v0, v1}, LV/p;->H0(Lu0/Z;)V

    :goto_2
    iget-object v0, v0, LV/p;->h:LV/p;

    goto :goto_0

    :cond_3
    invoke-virtual {v2}, Lu0/D;->s()Lu0/D;

    move-result-object v0

    if-eqz v0, :cond_4

    iget-object v0, v0, Lu0/D;->y:LJ/t;

    iget-object v0, v0, LJ/t;->c:Ljava/lang/Object;

    check-cast v0, Lu0/t;

    goto :goto_3

    :cond_4
    const/4 v0, 0x0

    :goto_3
    iput-object v0, v1, Lu0/Z;->q:Lu0/Z;

    iput-object v1, p0, LJ/t;->d:Ljava/lang/Object;

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    iget v0, p0, LJ/t;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "["

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LJ/t;->f:Ljava/lang/Object;

    check-cast v1, LV/p;

    iget-object v2, p0, LJ/t;->e:Ljava/lang/Object;

    check-cast v2, Lu0/n0;

    const-string v3, "]"

    if-ne v1, v2, :cond_0

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_0
    :goto_0
    if-eqz v1, :cond_2

    if-eq v1, v2, :cond_2

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, v1, LV/p;->i:LV/p;

    if-ne v4, v2, :cond_1

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_1
    const-string v4, ","

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, v1, LV/p;->i:LV/p;

    goto :goto_0

    :cond_2
    :goto_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "StringBuilder().apply(builderAction).toString()"

    invoke-static {v1, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    return-object v0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
