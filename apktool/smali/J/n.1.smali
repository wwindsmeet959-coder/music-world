.class public final LJ/n;
.super LJ/r;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:Z

.field public final c:Z

.field public d:Ljava/util/HashSet;

.field public final e:Ljava/util/LinkedHashSet;

.field public final f:LJ/j0;

.field public final synthetic g:LJ/p;


# direct methods
.method public constructor <init>(LJ/p;IZZLJ/x;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ/n;->g:LJ/p;

    iput p2, p0, LJ/n;->a:I

    iput-boolean p3, p0, LJ/n;->b:Z

    iput-boolean p4, p0, LJ/n;->c:Z

    new-instance p1, Ljava/util/LinkedHashSet;

    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p1, p0, LJ/n;->e:Ljava/util/LinkedHashSet;

    sget-object p1, LR/d;->g:LR/d;

    sget-object p2, LJ/W;->g:LJ/W;

    invoke-static {p1, p2}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, LJ/n;->f:LJ/j0;

    return-void
.end method


# virtual methods
.method public final a(LJ/u;LR/a;)V
    .locals 1

    iget-object v0, p0, LJ/n;->g:LJ/p;

    iget-object v0, v0, LJ/p;->b:LJ/r;

    invoke-virtual {v0, p1, p2}, LJ/r;->a(LJ/u;LR/a;)V

    return-void
.end method

.method public final b()V
    .locals 2

    iget-object v0, p0, LJ/n;->g:LJ/p;

    iget v1, v0, LJ/p;->z:I

    add-int/lit8 v1, v1, -0x1

    iput v1, v0, LJ/p;->z:I

    return-void
.end method

.method public final c()Z
    .locals 1

    iget-object v0, p0, LJ/n;->g:LJ/p;

    iget-object v0, v0, LJ/p;->b:LJ/r;

    invoke-virtual {v0}, LJ/r;->c()Z

    move-result v0

    return v0
.end method

.method public final d()Z
    .locals 1

    iget-boolean v0, p0, LJ/n;->b:Z

    return v0
.end method

.method public final e()Z
    .locals 1

    iget-boolean v0, p0, LJ/n;->c:Z

    return v0
.end method

.method public final f()LJ/n0;
    .locals 1

    iget-object v0, p0, LJ/n;->f:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJ/n0;

    return-object v0
.end method

.method public final g()I
    .locals 1

    iget v0, p0, LJ/n;->a:I

    return v0
.end method

.method public final h()Lu2/i;
    .locals 1

    iget-object v0, p0, LJ/n;->g:LJ/p;

    iget-object v0, v0, LJ/p;->b:LJ/r;

    invoke-virtual {v0}, LJ/r;->h()Lu2/i;

    move-result-object v0

    return-object v0
.end method

.method public final i(LJ/u;)V
    .locals 3

    iget-object v0, p0, LJ/n;->g:LJ/p;

    iget-object v1, v0, LJ/p;->b:LJ/r;

    iget-object v2, v0, LJ/p;->g:LJ/u;

    invoke-virtual {v1, v2}, LJ/r;->i(LJ/u;)V

    iget-object v0, v0, LJ/p;->b:LJ/r;

    invoke-virtual {v0, p1}, LJ/r;->i(LJ/u;)V

    return-void
.end method

.method public final j(Ljava/util/Set;)V
    .locals 1

    iget-object v0, p0, LJ/n;->d:Ljava/util/HashSet;

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, LJ/n;->d:Ljava/util/HashSet;

    :cond_0
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final k(LJ/p;)V
    .locals 1

    iget-object v0, p0, LJ/n;->e:Ljava/util/LinkedHashSet;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final l(LJ/u;)V
    .locals 1

    iget-object v0, p0, LJ/n;->g:LJ/p;

    iget-object v0, v0, LJ/p;->b:LJ/r;

    invoke-virtual {v0, p1}, LJ/r;->l(LJ/u;)V

    return-void
.end method

.method public final m()V
    .locals 2

    iget-object v0, p0, LJ/n;->g:LJ/p;

    iget v1, v0, LJ/p;->z:I

    add-int/lit8 v1, v1, 0x1

    iput v1, v0, LJ/p;->z:I

    return-void
.end method

.method public final n(LJ/p;)V
    .locals 3

    iget-object v0, p0, LJ/n;->d:Ljava/util/HashSet;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Set;

    const-string v2, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl"

    invoke-static {v2, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v2, p1, LJ/p;->c:LJ/F0;

    invoke-interface {v1, v2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    iget-object v0, p0, LJ/n;->e:Ljava/util/LinkedHashSet;

    invoke-static {v0}, LE2/A;->a(Ljava/util/LinkedHashSet;)Ljava/util/Collection;

    invoke-interface {v0, p1}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    return-void
.end method

.method public final o(LJ/u;)V
    .locals 1

    iget-object v0, p0, LJ/n;->g:LJ/p;

    iget-object v0, v0, LJ/p;->b:LJ/r;

    invoke-virtual {v0, p1}, LJ/r;->o(LJ/u;)V

    return-void
.end method

.method public final p()V
    .locals 7

    iget-object v0, p0, LJ/n;->e:Ljava/util/LinkedHashSet;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2

    iget-object v1, p0, LJ/n;->d:Ljava/util/HashSet;

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LJ/p;

    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Set;

    iget-object v6, v3, LJ/p;->c:LJ/F0;

    invoke-interface {v5, v6}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    :cond_2
    return-void
.end method
