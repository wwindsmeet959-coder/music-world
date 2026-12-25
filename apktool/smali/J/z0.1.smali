.class public final LJ/z0;
.super LJ/r;
.source "SourceFile"


# static fields
.field public static final v:LT2/Q;

.field public static final w:Ljava/util/concurrent/atomic/AtomicReference;


# instance fields
.field public final a:LJ/g;

.field public final b:Ljava/lang/Object;

.field public c:LQ2/X;

.field public d:Ljava/lang/Throwable;

.field public final e:Ljava/util/ArrayList;

.field public f:Ljava/lang/Object;

.field public g:Ll/D;

.field public final h:LL/d;

.field public final i:Ljava/util/ArrayList;

.field public final j:Ljava/util/ArrayList;

.field public final k:Ljava/util/LinkedHashMap;

.field public final l:Ljava/util/LinkedHashMap;

.field public m:Ljava/util/ArrayList;

.field public n:Ljava/util/LinkedHashSet;

.field public o:LQ2/h;

.field public p:LA/G;

.field public q:Z

.field public final r:LT2/Q;

.field public final s:LQ2/Z;

.field public final t:Lu2/i;

.field public final u:LJ/W;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, LP/b;->g:LP/b;

    invoke-static {v0}, LT2/F;->b(Ljava/lang/Object;)LT2/Q;

    move-result-object v0

    sput-object v0, LJ/z0;->v:LT2/Q;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    sput-object v0, LJ/z0;->w:Ljava/util/concurrent/atomic/AtomicReference;

    return-void
.end method

.method public constructor <init>(Lu2/i;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LJ/g;

    new-instance v1, LA/z;

    const/16 v2, 0x9

    invoke-direct {v1, v2, p0}, LA/z;-><init>(ILjava/lang/Object;)V

    invoke-direct {v0, v1}, LJ/g;-><init>(LA/z;)V

    iput-object v0, p0, LJ/z0;->a:LJ/g;

    new-instance v1, Ljava/lang/Object;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, p0, LJ/z0;->b:Ljava/lang/Object;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, LJ/z0;->e:Ljava/util/ArrayList;

    new-instance v1, Ll/D;

    invoke-direct {v1}, Ll/D;-><init>()V

    iput-object v1, p0, LJ/z0;->g:Ll/D;

    new-instance v1, LL/d;

    const/16 v2, 0x10

    new-array v2, v2, [LJ/u;

    invoke-direct {v1, v2}, LL/d;-><init>([Ljava/lang/Object;)V

    iput-object v1, p0, LJ/z0;->h:LL/d;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, LJ/z0;->i:Ljava/util/ArrayList;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, LJ/z0;->j:Ljava/util/ArrayList;

    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v1, p0, LJ/z0;->k:Ljava/util/LinkedHashMap;

    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v1, p0, LJ/z0;->l:Ljava/util/LinkedHashMap;

    sget-object v1, LJ/t0;->f:LJ/t0;

    invoke-static {v1}, LT2/F;->b(Ljava/lang/Object;)LT2/Q;

    move-result-object v1

    iput-object v1, p0, LJ/z0;->r:LT2/Q;

    sget-object v1, LQ2/t;->e:LQ2/t;

    invoke-interface {p1, v1}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v1

    check-cast v1, LQ2/X;

    new-instance v2, LQ2/Z;

    invoke-direct {v2, v1}, LQ2/Z;-><init>(LQ2/X;)V

    new-instance v1, LA/J;

    const/4 v3, 0x6

    invoke-direct {v1, v3, p0}, LA/J;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v2, v1}, LQ2/f0;->i(LD2/c;)LQ2/G;

    iput-object v2, p0, LJ/z0;->s:LQ2/Z;

    invoke-interface {p1, v0}, Lu2/i;->z(Lu2/i;)Lu2/i;

    move-result-object p1

    invoke-interface {p1, v2}, Lu2/i;->z(Lu2/i;)Lu2/i;

    move-result-object p1

    iput-object p1, p0, LJ/z0;->t:Lu2/i;

    new-instance p1, LJ/W;

    const/4 v0, 0x7

    invoke-direct {p1, v0}, LJ/W;-><init>(I)V

    iput-object p1, p0, LJ/z0;->u:LJ/W;

    return-void
.end method

.method public static synthetic A(LJ/z0;Ljava/lang/Exception;ZI)V
    .locals 0

    and-int/lit8 p3, p3, 0x4

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    :cond_0
    const/4 p3, 0x0

    invoke-virtual {p0, p1, p3, p2}, LJ/z0;->z(Ljava/lang/Exception;LJ/u;Z)V

    return-void
.end method

.method public static final p(LJ/z0;LJ/u;Ll/D;)LJ/u;
    .locals 5

    iget-object v0, p1, LJ/u;->t:LJ/p;

    iget-boolean v0, v0, LJ/p;->E:Z

    const/4 v1, 0x0

    if-nez v0, :cond_6

    iget-boolean v0, p1, LJ/u;->u:Z

    if-nez v0, :cond_6

    iget-object p0, p0, LJ/z0;->n:Ljava/util/LinkedHashSet;

    const/4 v0, 0x1

    if-eqz p0, :cond_0

    invoke-interface {p0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p0

    if-ne p0, v0, :cond_0

    goto/16 :goto_4

    :cond_0
    new-instance p0, LA/J;

    const/4 v2, 0x7

    invoke-direct {p0, v2, p1}, LA/J;-><init>(ILjava/lang/Object;)V

    new-instance v2, LA/w;

    const/16 v3, 0x8

    invoke-direct {v2, p1, p2, v3}, LA/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {}, LT/p;->k()LT/i;

    move-result-object v3

    instance-of v4, v3, LT/d;

    if-eqz v4, :cond_1

    check-cast v3, LT/d;

    goto :goto_0

    :cond_1
    move-object v3, v1

    :goto_0
    if-eqz v3, :cond_5

    invoke-virtual {v3, p0, v2}, LT/d;->B(LD2/c;LD2/c;)LT/d;

    move-result-object p0

    if-eqz p0, :cond_5

    :try_start_0
    invoke-virtual {p0}, LT/i;->j()LT/i;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    if-eqz p2, :cond_3

    :try_start_1
    invoke-virtual {p2}, Ll/D;->h()Z

    move-result v3

    if-ne v3, v0, :cond_3

    new-instance v3, LC/c0;

    const/4 v4, 0x1

    invoke-direct {v3, p2, p1, v4}, LC/c0;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    iget-object p2, p1, LJ/u;->t:LJ/p;

    iget-boolean v4, p2, LJ/p;->E:Z

    if-nez v4, :cond_2

    iput-boolean v0, p2, LJ/p;->E:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    const/4 v0, 0x0

    :try_start_2
    invoke-virtual {v3}, LC/c0;->a()Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    iput-boolean v0, p2, LJ/p;->E:Z

    goto :goto_1

    :catchall_0
    move-exception p1

    iput-boolean v0, p2, LJ/p;->E:Z

    throw p1

    :cond_2
    const-string p1, "Preparing a composition while composing is not supported"

    invoke-static {p1}, LJ/d;->y(Ljava/lang/String;)V

    throw v1

    :catchall_1
    move-exception p1

    goto :goto_3

    :cond_3
    :goto_1
    invoke-virtual {p1}, LJ/u;->u()Z

    move-result p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    invoke-static {v2}, LT/i;->p(LT/i;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    invoke-static {p0}, LJ/z0;->r(LT/d;)V

    if-eqz p2, :cond_4

    goto :goto_2

    :cond_4
    move-object p1, v1

    :goto_2
    move-object v1, p1

    goto :goto_4

    :goto_3
    :try_start_5
    invoke-static {v2}, LT/i;->p(LT/i;)V

    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :catchall_2
    move-exception p1

    invoke-static {p0}, LJ/z0;->r(LT/d;)V

    throw p1

    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Cannot create a mutable snapshot of an read-only snapshot"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_6
    :goto_4
    return-object v1
.end method

.method public static final q(LJ/z0;)Z
    .locals 8

    iget-object v0, p0, LJ/z0;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LJ/z0;->g:Ll/D;

    invoke-virtual {v1}, Ll/D;->g()Z

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_2

    iget-object v1, p0, LJ/z0;->h:LL/d;

    invoke-virtual {v1}, LL/d;->m()Z

    move-result v1

    if-nez v1, :cond_1

    invoke-virtual {p0}, LJ/z0;->u()Z

    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_5

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    move v2, v3

    :cond_1
    :goto_0
    monitor-exit v0

    goto :goto_3

    :cond_2
    :try_start_1
    iget-object v1, p0, LJ/z0;->g:Ll/D;

    new-instance v4, LL/f;

    invoke-direct {v4, v1}, LL/f;-><init>(Ll/D;)V

    new-instance v1, Ll/D;

    invoke-direct {v1}, Ll/D;-><init>()V

    iput-object v1, p0, LJ/z0;->g:Ll/D;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_5

    monitor-exit v0

    iget-object v0, p0, LJ/z0;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_2
    invoke-virtual {p0}, LJ/z0;->w()Ljava/util/List;

    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    monitor-exit v0

    :try_start_3
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v0

    move v5, v3

    :goto_1
    if-ge v5, v0, :cond_3

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LJ/u;

    invoke-virtual {v6, v4}, LJ/u;->v(LL/f;)V

    iget-object v6, p0, LJ/z0;->r:LT2/Q;

    invoke-virtual {v6}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LJ/t0;

    sget-object v7, LJ/t0;->e:LJ/t0;

    invoke-virtual {v6, v7}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v6

    if-lez v6, :cond_3

    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_4

    :cond_3
    iget-object v0, p0, LJ/z0;->b:Ljava/lang/Object;

    monitor-enter v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    new-instance v1, Ll/D;

    invoke-direct {v1}, Ll/D;-><init>()V

    iput-object v1, p0, LJ/z0;->g:Ll/D;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :try_start_5
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    iget-object v0, p0, LJ/z0;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_6
    invoke-virtual {p0}, LJ/z0;->t()LQ2/f;

    move-result-object v1

    if-nez v1, :cond_6

    iget-object v1, p0, LJ/z0;->h:LL/d;

    invoke-virtual {v1}, LL/d;->m()Z

    move-result v1

    if-nez v1, :cond_5

    invoke-virtual {p0}, LJ/z0;->u()Z

    move-result p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    if-eqz p0, :cond_4

    goto :goto_2

    :cond_4
    move v2, v3

    :cond_5
    :goto_2
    monitor-exit v0

    :goto_3
    return v2

    :cond_6
    :try_start_7
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v1, "called outside of runRecomposeAndApplyChanges"

    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    :catchall_1
    move-exception p0

    monitor-exit v0

    throw p0

    :catchall_2
    move-exception v1

    :try_start_8
    monitor-exit v0

    throw v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    :goto_4
    iget-object v1, p0, LJ/z0;->b:Ljava/lang/Object;

    monitor-enter v1

    :try_start_9
    iget-object p0, p0, LJ/z0;->g:Ll/D;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_7

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {p0, v3}, Ll/D;->d(Ljava/lang/Object;)I

    move-result v4

    iget-object v5, p0, Ll/D;->b:[Ljava/lang/Object;

    aput-object v3, v5, v4
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    goto :goto_5

    :cond_7
    monitor-exit v1

    throw v0

    :catchall_3
    move-exception p0

    monitor-exit v1

    throw p0

    :catchall_4
    move-exception p0

    monitor-exit v0

    throw p0

    :catchall_5
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method public static r(LT/d;)V
    .locals 2

    :try_start_0
    invoke-virtual {p0}, LT/d;->v()LT/u;

    move-result-object v0

    instance-of v0, v0, LT/j;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_0

    invoke-virtual {p0}, LT/d;->c()V

    return-void

    :cond_0
    :try_start_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception v0

    invoke-virtual {p0}, LT/d;->c()V

    throw v0
.end method

.method public static final x(Ljava/util/ArrayList;LJ/z0;LJ/u;)V
    .locals 0

    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    iget-object p0, p1, LJ/z0;->b:Ljava/lang/Object;

    monitor-enter p0

    :try_start_0
    iget-object p1, p1, LJ/z0;->j:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez p2, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LJ/a0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x0

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method


# virtual methods
.method public final B(LJ/u;)V
    .locals 2

    iget-object v0, p0, LJ/z0;->m:Ljava/util/ArrayList;

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LJ/z0;->m:Ljava/util/ArrayList;

    :cond_0
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_1
    iget-object v0, p0, LJ/z0;->e:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    const/4 p1, 0x0

    iput-object p1, p0, LJ/z0;->f:Ljava/lang/Object;

    return-void
.end method

.method public final a(LJ/u;LR/a;)V
    .locals 7

    iget-object v0, p1, LJ/u;->t:LJ/p;

    iget-boolean v0, v0, LJ/p;->E:Z

    const/4 v1, 0x1

    :try_start_0
    new-instance v2, LA/J;

    const/4 v3, 0x7

    invoke-direct {v2, v3, p1}, LA/J;-><init>(ILjava/lang/Object;)V

    new-instance v3, LA/w;

    const/4 v4, 0x0

    const/16 v5, 0x8

    invoke-direct {v3, p1, v4, v5}, LA/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {}, LT/p;->k()LT/i;

    move-result-object v5

    instance-of v6, v5, LT/d;

    if-eqz v6, :cond_0

    check-cast v5, LT/d;

    goto :goto_0

    :cond_0
    move-object v5, v4

    :goto_0
    if-eqz v5, :cond_5

    invoke-virtual {v5, v2, v3}, LT/d;->B(LD2/c;LD2/c;)LT/d;

    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    if-eqz v2, :cond_5

    :try_start_1
    invoke-virtual {v2}, LT/i;->j()LT/i;

    move-result-object v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    :try_start_2
    invoke-virtual {p1, p2}, LJ/u;->i(LR/a;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :try_start_3
    invoke-static {v3}, LT/i;->p(LT/i;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    :try_start_4
    invoke-static {v2}, LJ/z0;->r(LT/d;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    if-nez v0, :cond_1

    invoke-static {}, LT/p;->k()LT/i;

    move-result-object p2

    invoke-virtual {p2}, LT/i;->m()V

    :cond_1
    iget-object p2, p0, LJ/z0;->b:Ljava/lang/Object;

    monitor-enter p2

    :try_start_5
    iget-object v2, p0, LJ/z0;->r:LT2/Q;

    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LJ/t0;

    sget-object v3, LJ/t0;->e:LJ/t0;

    invoke-virtual {v2, v3}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v2

    if-lez v2, :cond_2

    invoke-virtual {p0}, LJ/z0;->w()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    iget-object v2, p0, LJ/z0;->e:Ljava/util/ArrayList;

    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iput-object v4, p0, LJ/z0;->f:Ljava/lang/Object;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_2
    :goto_1
    monitor-exit p2

    :try_start_6
    iget-object p2, p0, LJ/z0;->b:Ljava/lang/Object;

    monitor-enter p2
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1

    :try_start_7
    iget-object v2, p0, LJ/z0;->j:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    const/4 v4, 0x0

    if-gtz v3, :cond_4

    :try_start_8
    monitor-exit p2
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_1

    :try_start_9
    invoke-virtual {p1}, LJ/u;->d()V

    invoke-virtual {p1}, LJ/u;->f()V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_0

    if-nez v0, :cond_3

    invoke-static {}, LT/p;->k()LT/i;

    move-result-object p1

    invoke-virtual {p1}, LT/i;->m()V

    :cond_3
    return-void

    :catch_0
    move-exception p1

    const/4 p2, 0x6

    const/4 v0, 0x0

    invoke-static {p0, p1, v0, p2}, LJ/z0;->A(LJ/z0;Ljava/lang/Exception;ZI)V

    return-void

    :cond_4
    :try_start_a
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJ/a0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    throw v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    :catchall_1
    move-exception v0

    :try_start_b
    monitor-exit p2

    throw v0
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_1

    :catch_1
    move-exception p2

    invoke-virtual {p0, p2, p1, v1}, LJ/z0;->z(Ljava/lang/Exception;LJ/u;Z)V

    return-void

    :goto_2
    monitor-exit p2

    throw p1

    :catch_2
    move-exception p2

    goto :goto_3

    :catchall_2
    move-exception p2

    :try_start_c
    invoke-static {v3}, LT/i;->p(LT/i;)V

    throw p2
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    :catchall_3
    move-exception p2

    :try_start_d
    invoke-static {v2}, LJ/z0;->r(LT/d;)V

    throw p2

    :cond_5
    new-instance p2, Ljava/lang/IllegalStateException;

    const-string v0, "Cannot create a mutable snapshot of an read-only snapshot"

    invoke-direct {p2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_2

    :goto_3
    invoke-virtual {p0, p2, p1, v1}, LJ/z0;->z(Ljava/lang/Exception;LJ/u;Z)V

    return-void
.end method

.method public final c()Z
    .locals 1

    sget-object v0, LJ/z0;->w:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final d()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final e()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final g()I
    .locals 1

    const/16 v0, 0x3e8

    return v0
.end method

.method public final h()Lu2/i;
    .locals 1

    iget-object v0, p0, LJ/z0;->t:Lu2/i;

    return-object v0
.end method

.method public final i(LJ/u;)V
    .locals 2

    iget-object v0, p0, LJ/z0;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LJ/z0;->h:LL/d;

    invoke-virtual {v1, p1}, LL/d;->i(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, p0, LJ/z0;->h:LL/d;

    invoke-virtual {v1, p1}, LL/d;->c(Ljava/lang/Object;)V

    invoke-virtual {p0}, LJ/z0;->t()LQ2/f;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    const/4 p1, 0x0

    :goto_0
    monitor-exit v0

    if-eqz p1, :cond_1

    sget-object v0, Lq2/y;->a:Lq2/y;

    check-cast p1, LQ2/h;

    invoke-virtual {p1, v0}, LQ2/h;->resumeWith(Ljava/lang/Object;)V

    :cond_1
    return-void

    :goto_1
    monitor-exit v0

    throw p1
.end method

.method public final j(Ljava/util/Set;)V
    .locals 0

    return-void
.end method

.method public final l(LJ/u;)V
    .locals 2

    iget-object v0, p0, LJ/z0;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LJ/z0;->n:Ljava/util/LinkedHashSet;

    if-nez v1, :cond_0

    new-instance v1, Ljava/util/LinkedHashSet;

    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v1, p0, LJ/z0;->n:Ljava/util/LinkedHashSet;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    invoke-interface {v1, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0

    throw p1
.end method

.method public final o(LJ/u;)V
    .locals 2

    iget-object v0, p0, LJ/z0;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LJ/z0;->e:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    const/4 v1, 0x0

    iput-object v1, p0, LJ/z0;->f:Ljava/lang/Object;

    iget-object v1, p0, LJ/z0;->h:LL/d;

    invoke-virtual {v1, p1}, LL/d;->n(Ljava/lang/Object;)Z

    iget-object v1, p0, LJ/z0;->i:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public final s()V
    .locals 4

    iget-object v0, p0, LJ/z0;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LJ/z0;->r:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LJ/t0;

    sget-object v2, LJ/t0;->h:LJ/t0;

    invoke-virtual {v1, v2}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v1

    const/4 v2, 0x0

    if-ltz v1, :cond_0

    iget-object v1, p0, LJ/z0;->r:LT2/Q;

    sget-object v3, LJ/t0;->e:LJ/t0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1, v2, v3}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    iget-object v0, p0, LJ/z0;->s:LQ2/Z;

    invoke-virtual {v0, v2}, LQ2/f0;->b(Ljava/util/concurrent/CancellationException;)V

    return-void

    :goto_1
    monitor-exit v0

    throw v1
.end method

.method public final t()LQ2/f;
    .locals 8

    iget-object v0, p0, LJ/z0;->r:LT2/Q;

    invoke-virtual {v0}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LJ/t0;

    sget-object v2, LJ/t0;->e:LJ/t0;

    invoke-virtual {v1, v2}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v1

    iget-object v2, p0, LJ/z0;->j:Ljava/util/ArrayList;

    iget-object v3, p0, LJ/z0;->i:Ljava/util/ArrayList;

    iget-object v4, p0, LJ/z0;->h:LL/d;

    const/4 v5, 0x0

    if-gtz v1, :cond_1

    iget-object v0, p0, LJ/z0;->e:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    sget-object v0, Lr2/t;->d:Lr2/t;

    iput-object v0, p0, LJ/z0;->f:Ljava/lang/Object;

    new-instance v0, Ll/D;

    invoke-direct {v0}, Ll/D;-><init>()V

    iput-object v0, p0, LJ/z0;->g:Ll/D;

    invoke-virtual {v4}, LL/d;->h()V

    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    iput-object v5, p0, LJ/z0;->m:Ljava/util/ArrayList;

    iget-object v0, p0, LJ/z0;->o:LQ2/h;

    if-eqz v0, :cond_0

    invoke-virtual {v0, v5}, LQ2/h;->h(Ljava/lang/Throwable;)Z

    :cond_0
    iput-object v5, p0, LJ/z0;->o:LQ2/h;

    iput-object v5, p0, LJ/z0;->p:LA/G;

    return-object v5

    :cond_1
    iget-object v1, p0, LJ/z0;->p:LA/G;

    sget-object v6, LJ/t0;->i:LJ/t0;

    sget-object v7, LJ/t0;->f:LJ/t0;

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    iget-object v1, p0, LJ/z0;->c:LQ2/X;

    if-nez v1, :cond_3

    new-instance v1, Ll/D;

    invoke-direct {v1}, Ll/D;-><init>()V

    iput-object v1, p0, LJ/z0;->g:Ll/D;

    invoke-virtual {v4}, LL/d;->h()V

    invoke-virtual {p0}, LJ/z0;->u()Z

    move-result v1

    if-eqz v1, :cond_6

    sget-object v7, LJ/t0;->g:LJ/t0;

    goto :goto_1

    :cond_3
    invoke-virtual {v4}, LL/d;->m()Z

    move-result v1

    if-nez v1, :cond_5

    iget-object v1, p0, LJ/z0;->g:Ll/D;

    invoke-virtual {v1}, Ll/D;->h()Z

    move-result v1

    if-nez v1, :cond_5

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-virtual {p0}, LJ/z0;->u()Z

    move-result v1

    if-eqz v1, :cond_4

    goto :goto_0

    :cond_4
    sget-object v7, LJ/t0;->h:LJ/t0;

    goto :goto_1

    :cond_5
    :goto_0
    move-object v7, v6

    :cond_6
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0, v5, v7}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    if-ne v7, v6, :cond_7

    iget-object v0, p0, LJ/z0;->o:LQ2/h;

    iput-object v5, p0, LJ/z0;->o:LQ2/h;

    move-object v5, v0

    :cond_7
    return-object v5
.end method

.method public final u()Z
    .locals 1

    iget-boolean v0, p0, LJ/z0;->q:Z

    if-nez v0, :cond_0

    iget-object v0, p0, LJ/z0;->a:LJ/g;

    iget-object v0, v0, LJ/g;->i:LJ/e;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final v()Z
    .locals 2

    iget-object v0, p0, LJ/z0;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LJ/z0;->g:Ll/D;

    invoke-virtual {v1}, Ll/D;->h()Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p0, LJ/z0;->h:LL/d;

    invoke-virtual {v1}, LL/d;->m()Z

    move-result v1

    if-nez v1, :cond_1

    invoke-virtual {p0}, LJ/z0;->u()Z

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    goto :goto_1

    :catchall_0
    move-exception v1

    goto :goto_2

    :cond_1
    :goto_0
    const/4 v1, 0x1

    :goto_1
    monitor-exit v0

    return v1

    :goto_2
    monitor-exit v0

    throw v1
.end method

.method public final w()Ljava/util/List;
    .locals 2

    iget-object v0, p0, LJ/z0;->f:Ljava/lang/Object;

    if-nez v0, :cond_1

    iget-object v0, p0, LJ/z0;->e:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v0, Lr2/t;->d:Lr2/t;

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    move-object v0, v1

    :goto_0
    iput-object v0, p0, LJ/z0;->f:Ljava/lang/Object;

    :cond_1
    return-object v0
.end method

.method public final y(Ljava/util/List;Ll/D;)Ljava/util/List;
    .locals 17

    move-object/from16 v1, p0

    new-instance v0, Ljava/util/HashMap;

    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    move-result v2

    invoke-direct {v0, v2}, Ljava/util/HashMap;-><init>(I)V

    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    move-result v2

    const/4 v3, 0x0

    move v4, v3

    :goto_0
    if-ge v4, v2, :cond_1

    move-object/from16 v5, p1

    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, LJ/a0;

    const/4 v8, 0x0

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    if-nez v7, :cond_0

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0, v8, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    check-cast v7, Ljava/util/ArrayList;

    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_f

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map$Entry;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LJ/u;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    iget-object v6, v5, LJ/u;->t:LJ/p;

    iget-boolean v6, v6, LJ/p;->E:Z

    xor-int/lit8 v6, v6, 0x1

    invoke-static {v6}, LJ/d;->T(Z)V

    new-instance v6, LA/J;

    const/4 v7, 0x7

    invoke-direct {v6, v7, v5}, LA/J;-><init>(ILjava/lang/Object;)V

    new-instance v7, LA/w;

    const/16 v8, 0x8

    move-object/from16 v9, p2

    invoke-direct {v7, v5, v9, v8}, LA/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {}, LT/p;->k()LT/i;

    move-result-object v8

    instance-of v10, v8, LT/d;

    const/4 v11, 0x0

    if-eqz v10, :cond_2

    check-cast v8, LT/d;

    goto :goto_2

    :cond_2
    move-object v8, v11

    :goto_2
    if-eqz v8, :cond_e

    invoke-virtual {v8, v6, v7}, LT/d;->B(LD2/c;LD2/c;)LT/d;

    move-result-object v6

    if-eqz v6, :cond_e

    :try_start_0
    invoke-virtual {v6}, LT/i;->j()LT/i;

    move-result-object v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    :try_start_1
    iget-object v8, v1, LJ/z0;->b:Ljava/lang/Object;

    monitor-enter v8
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    new-instance v10, Ljava/util/ArrayList;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v12

    invoke-direct {v10, v12}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v12

    move v13, v3

    :goto_3
    if-ge v13, v12, :cond_6

    invoke-interface {v4, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LJ/a0;

    iget-object v15, v1, LJ/z0;->k:Ljava/util/LinkedHashMap;

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v15, v11}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v11, v16

    check-cast v11, Ljava/util/List;

    if-eqz v11, :cond_5

    invoke-interface {v11}, Ljava/util/List;->isEmpty()Z

    move-result v16

    if-nez v16, :cond_4

    invoke-interface {v11, v3}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    move-result-object v16

    invoke-interface {v11}, Ljava/util/List;->isEmpty()Z

    move-result v11

    if-eqz v11, :cond_3

    const/4 v11, 0x0

    invoke-interface {v15, v11}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    :cond_3
    const/4 v11, 0x0

    :goto_4
    move-object/from16 v15, v16

    goto :goto_5

    :cond_4
    new-instance v0, Ljava/util/NoSuchElementException;

    const-string v2, "List is empty."

    invoke-direct {v0, v2}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_5
    const/4 v11, 0x0

    move-object v15, v11

    :goto_5
    new-instance v3, Lq2/i;

    invoke-direct {v3, v14, v15}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v10, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    add-int/lit8 v13, v13, 0x1

    const/4 v3, 0x0

    goto :goto_3

    :catchall_0
    move-exception v0

    goto/16 :goto_c

    :cond_6
    :try_start_3
    monitor-exit v8

    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v3

    const/4 v4, 0x0

    :goto_6
    if-ge v4, v3, :cond_d

    invoke-virtual {v10, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lq2/i;

    iget-object v8, v8, Lq2/i;->e:Ljava/lang/Object;

    if-nez v8, :cond_7

    add-int/lit8 v4, v4, 0x1

    goto :goto_6

    :cond_7
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v3

    const/4 v4, 0x0

    :goto_7
    if-ge v4, v3, :cond_d

    invoke-virtual {v10, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lq2/i;

    iget-object v8, v8, Lq2/i;->e:Ljava/lang/Object;

    if-eqz v8, :cond_8

    add-int/lit8 v4, v4, 0x1

    goto :goto_7

    :cond_8
    new-instance v3, Ljava/util/ArrayList;

    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v4

    const/4 v8, 0x0

    :goto_8
    if-ge v8, v4, :cond_a

    invoke-virtual {v10, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lq2/i;

    iget-object v12, v11, Lq2/i;->e:Ljava/lang/Object;

    if-nez v12, :cond_9

    iget-object v11, v11, Lq2/i;->d:Ljava/lang/Object;

    check-cast v11, LJ/a0;

    goto :goto_9

    :catchall_1
    move-exception v0

    goto :goto_d

    :cond_9
    :goto_9
    add-int/lit8 v8, v8, 0x1

    goto :goto_8

    :cond_a
    iget-object v4, v1, LJ/z0;->b:Ljava/lang/Object;

    monitor-enter v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    iget-object v8, v1, LJ/z0;->j:Ljava/util/ArrayList;

    invoke-static {v3, v8}, Lr2/r;->B(Ljava/lang/Iterable;Ljava/util/AbstractCollection;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :try_start_5
    monitor-exit v4

    new-instance v3, Ljava/util/ArrayList;

    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v4

    const/4 v8, 0x0

    :goto_a
    if-ge v8, v4, :cond_c

    invoke-virtual {v10, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    move-object v12, v11

    check-cast v12, Lq2/i;

    iget-object v12, v12, Lq2/i;->e:Ljava/lang/Object;

    if-eqz v12, :cond_b

    invoke-virtual {v3, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_b
    add-int/lit8 v8, v8, 0x1

    goto :goto_a

    :cond_c
    move-object v10, v3

    goto :goto_b

    :catchall_2
    move-exception v0

    monitor-exit v4

    throw v0

    :cond_d
    :goto_b
    invoke-virtual {v5, v10}, LJ/u;->o(Ljava/util/ArrayList;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :try_start_6
    invoke-static {v7}, LT/i;->p(LT/i;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    invoke-static {v6}, LJ/z0;->r(LT/d;)V

    const/4 v3, 0x0

    goto/16 :goto_1

    :goto_c
    :try_start_7
    monitor-exit v8

    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    :goto_d
    :try_start_8
    invoke-static {v7}, LT/i;->p(LT/i;)V

    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    :catchall_3
    move-exception v0

    invoke-static {v6}, LJ/z0;->r(LT/d;)V

    throw v0

    :cond_e
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "Cannot create a mutable snapshot of an read-only snapshot"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_f
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Lr2/l;->Y(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final z(Ljava/lang/Exception;LJ/u;Z)V
    .locals 3

    const/4 p3, 0x7

    sget-object v0, LJ/z0;->w:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    instance-of v0, p1, LJ/k;

    if-nez v0, :cond_1

    iget-object v0, p0, LJ/z0;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    const-string v1, "Error was captured in composition while live edit was enabled."

    sget v2, LJ/b;->b:I

    const-string v2, "ComposeInternal"

    invoke-static {v2, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    iget-object v1, p0, LJ/z0;->i:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    iget-object v1, p0, LJ/z0;->h:LL/d;

    invoke-virtual {v1}, LL/d;->h()V

    new-instance v1, Ll/D;

    invoke-direct {v1}, Ll/D;-><init>()V

    iput-object v1, p0, LJ/z0;->g:Ll/D;

    iget-object v1, p0, LJ/z0;->j:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    iget-object v1, p0, LJ/z0;->k:Ljava/util/LinkedHashMap;

    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->clear()V

    iget-object v1, p0, LJ/z0;->l:Ljava/util/LinkedHashMap;

    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->clear()V

    new-instance v1, LA/G;

    invoke-direct {v1, p3, p1}, LA/G;-><init>(ILjava/lang/Object;)V

    iput-object v1, p0, LJ/z0;->p:LA/G;

    if-eqz p2, :cond_0

    invoke-virtual {p0, p2}, LJ/z0;->B(LJ/u;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {p0}, LJ/z0;->t()LQ2/f;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0

    throw p1

    :cond_1
    iget-object p2, p0, LJ/z0;->b:Ljava/lang/Object;

    monitor-enter p2

    :try_start_1
    iget-object v0, p0, LJ/z0;->p:LA/G;

    if-nez v0, :cond_2

    new-instance v0, LA/G;

    invoke-direct {v0, p3, p1}, LA/G;-><init>(ILjava/lang/Object;)V

    iput-object v0, p0, LJ/z0;->p:LA/G;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit p2

    throw p1

    :catchall_1
    move-exception p1

    goto :goto_2

    :cond_2
    :try_start_2
    iget-object p1, v0, LA/G;->e:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Exception;

    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :goto_2
    monitor-exit p2

    throw p1
.end method
