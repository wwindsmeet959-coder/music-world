.class public final Lv0/V;
.super LQ2/s;
.source "SourceFile"


# static fields
.field public static final p:Lq2/n;

.field public static final q:LI2/b;


# instance fields
.field public final f:Landroid/view/Choreographer;

.field public final g:Landroid/os/Handler;

.field public final h:Ljava/lang/Object;

.field public final i:Lr2/j;

.field public j:Ljava/util/ArrayList;

.field public k:Ljava/util/ArrayList;

.field public l:Z

.field public m:Z

.field public final n:Lv0/U;

.field public final o:LJ/l0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, Lv0/L;->l:Lv0/L;

    invoke-static {v0}, Lq2/a;->d(LD2/a;)Lq2/n;

    move-result-object v0

    sput-object v0, Lv0/V;->p:Lq2/n;

    new-instance v0, LI2/b;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LI2/b;-><init>(I)V

    sput-object v0, Lv0/V;->q:LI2/b;

    return-void
.end method

.method public constructor <init>(Landroid/view/Choreographer;Landroid/os/Handler;)V
    .locals 0

    invoke-direct {p0}, LQ2/s;-><init>()V

    iput-object p1, p0, Lv0/V;->f:Landroid/view/Choreographer;

    iput-object p2, p0, Lv0/V;->g:Landroid/os/Handler;

    new-instance p2, Ljava/lang/Object;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lv0/V;->h:Ljava/lang/Object;

    new-instance p2, Lr2/j;

    invoke-direct {p2}, Lr2/j;-><init>()V

    iput-object p2, p0, Lv0/V;->i:Lr2/j;

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, Lv0/V;->j:Ljava/util/ArrayList;

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, Lv0/V;->k:Ljava/util/ArrayList;

    new-instance p2, Lv0/U;

    invoke-direct {p2, p0}, Lv0/U;-><init>(Lv0/V;)V

    iput-object p2, p0, Lv0/V;->n:Lv0/U;

    new-instance p2, LJ/l0;

    invoke-direct {p2, p1, p0}, LJ/l0;-><init>(Landroid/view/Choreographer;Lv0/V;)V

    iput-object p2, p0, Lv0/V;->o:LJ/l0;

    return-void
.end method

.method public static final V(Lv0/V;)V
    .locals 4

    :cond_0
    iget-object v0, p0, Lv0/V;->h:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lv0/V;->i:Lr2/j;

    invoke-virtual {v1}, Lr2/j;->isEmpty()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    move-object v1, v3

    goto :goto_0

    :cond_1
    invoke-virtual {v1}, Lr2/j;->removeFirst()Ljava/lang/Object;

    move-result-object v1

    :goto_0
    check-cast v1, Ljava/lang/Runnable;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    monitor-exit v0

    :goto_1
    if-eqz v1, :cond_3

    invoke-interface {v1}, Ljava/lang/Runnable;->run()V

    iget-object v0, p0, Lv0/V;->h:Ljava/lang/Object;

    monitor-enter v0

    :try_start_1
    iget-object v1, p0, Lv0/V;->i:Lr2/j;

    invoke-virtual {v1}, Lr2/j;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_2

    move-object v1, v3

    goto :goto_2

    :cond_2
    invoke-virtual {v1}, Lr2/j;->removeFirst()Ljava/lang/Object;

    move-result-object v1

    :goto_2
    check-cast v1, Ljava/lang/Runnable;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v0

    goto :goto_1

    :catchall_0
    move-exception p0

    monitor-exit v0

    throw p0

    :cond_3
    iget-object v0, p0, Lv0/V;->h:Ljava/lang/Object;

    monitor-enter v0

    :try_start_2
    iget-object v1, p0, Lv0/V;->i:Lr2/j;

    invoke-virtual {v1}, Lr2/j;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_4

    const/4 v1, 0x0

    iput-boolean v1, p0, Lv0/V;->l:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception p0

    goto :goto_4

    :cond_4
    const/4 v1, 0x1

    :goto_3
    monitor-exit v0

    if-nez v1, :cond_0

    return-void

    :goto_4
    monitor-exit v0

    throw p0

    :catchall_2
    move-exception p0

    monitor-exit v0

    throw p0
.end method


# virtual methods
.method public final R(Lu2/i;Ljava/lang/Runnable;)V
    .locals 2

    iget-object p1, p0, Lv0/V;->h:Ljava/lang/Object;

    monitor-enter p1

    :try_start_0
    iget-object v0, p0, Lv0/V;->i:Lr2/j;

    invoke-virtual {v0, p2}, Lr2/j;->addLast(Ljava/lang/Object;)V

    iget-boolean p2, p0, Lv0/V;->l:Z

    if-nez p2, :cond_0

    const/4 p2, 0x1

    iput-boolean p2, p0, Lv0/V;->l:Z

    iget-object v0, p0, Lv0/V;->g:Landroid/os/Handler;

    iget-object v1, p0, Lv0/V;->n:Lv0/U;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    iget-boolean v0, p0, Lv0/V;->m:Z

    if-nez v0, :cond_0

    iput-boolean p2, p0, Lv0/V;->m:Z

    iget-object p2, p0, Lv0/V;->f:Landroid/view/Choreographer;

    iget-object v0, p0, Lv0/V;->n:Lv0/U;

    invoke-virtual {p2, v0}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p2

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p1

    return-void

    :goto_1
    monitor-exit p1

    throw p2
.end method
