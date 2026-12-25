.class public final Lv0/c1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/r;


# instance fields
.field public final synthetic d:LV2/c;

.field public final synthetic e:LJ/l0;

.field public final synthetic f:LJ/z0;

.field public final synthetic g:LE2/w;

.field public final synthetic h:Landroid/view/View;


# direct methods
.method public constructor <init>(LV2/c;LJ/l0;LJ/z0;LE2/w;Landroid/view/View;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv0/c1;->d:LV2/c;

    iput-object p2, p0, Lv0/c1;->e:LJ/l0;

    iput-object p3, p0, Lv0/c1;->f:LJ/z0;

    iput-object p4, p0, Lv0/c1;->g:LE2/w;

    iput-object p5, p0, Lv0/c1;->h:Landroid/view/View;

    return-void
.end method


# virtual methods
.method public final f(Landroidx/lifecycle/t;Landroidx/lifecycle/n;)V
    .locals 11

    sget-object v0, Lv0/Z0;->a:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    aget p2, v0, p2

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eq p2, v1, :cond_7

    const/4 p1, 0x2

    if-eq p2, p1, :cond_2

    const/4 p1, 0x3

    if-eq p2, p1, :cond_1

    const/4 p1, 0x4

    if-eq p2, p1, :cond_0

    goto/16 :goto_5

    :cond_0
    iget-object p1, p0, Lv0/c1;->f:LJ/z0;

    invoke-virtual {p1}, LJ/z0;->s()V

    goto/16 :goto_5

    :cond_1
    iget-object p1, p0, Lv0/c1;->f:LJ/z0;

    iget-object p2, p1, LJ/z0;->b:Ljava/lang/Object;

    monitor-enter p2

    :try_start_0
    iput-boolean v1, p1, LJ/z0;->q:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p2

    goto/16 :goto_5

    :catchall_0
    move-exception p1

    monitor-exit p2

    throw p1

    :cond_2
    iget-object p1, p0, Lv0/c1;->e:LJ/l0;

    const/4 p2, 0x0

    if-eqz p1, :cond_5

    iget-object p1, p1, LJ/l0;->f:Ljava/lang/Object;

    check-cast p1, LI1/c;

    iget-object v2, p1, LI1/c;->b:Ljava/lang/Object;

    monitor-enter v2

    :try_start_1
    iget-object v3, p1, LI1/c;->b:Ljava/lang/Object;

    monitor-enter v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    iget-boolean v4, p1, LI1/c;->a:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :try_start_3
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    if-eqz v4, :cond_3

    monitor-exit v2

    goto :goto_2

    :cond_3
    :try_start_4
    iget-object v3, p1, LI1/c;->c:Ljava/lang/Object;

    check-cast v3, Ljava/util/ArrayList;

    iget-object v4, p1, LI1/c;->d:Ljava/lang/Object;

    check-cast v4, Ljava/util/ArrayList;

    iput-object v4, p1, LI1/c;->c:Ljava/lang/Object;

    iput-object v3, p1, LI1/c;->d:Ljava/lang/Object;

    iput-boolean v1, p1, LI1/c;->a:Z

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result p1

    move v1, p2

    :goto_0
    if-ge v1, p1, :cond_4

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lu2/d;

    sget-object v5, Lq2/y;->a:Lq2/y;

    invoke-interface {v4, v5}, Lu2/d;->resumeWith(Ljava/lang/Object;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :catchall_1
    move-exception p1

    goto :goto_1

    :cond_4
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    monitor-exit v2

    goto :goto_2

    :catchall_2
    move-exception p1

    :try_start_5
    monitor-exit v3

    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :goto_1
    monitor-exit v2

    throw p1

    :cond_5
    :goto_2
    iget-object p1, p0, Lv0/c1;->f:LJ/z0;

    iget-object v1, p1, LJ/z0;->b:Ljava/lang/Object;

    monitor-enter v1

    :try_start_6
    iget-boolean v2, p1, LJ/z0;->q:Z

    if-eqz v2, :cond_6

    iput-boolean p2, p1, LJ/z0;->q:Z

    invoke-virtual {p1}, LJ/z0;->t()LQ2/f;

    move-result-object v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    goto :goto_3

    :catchall_3
    move-exception p1

    goto :goto_4

    :cond_6
    :goto_3
    monitor-exit v1

    if-eqz v0, :cond_8

    sget-object p1, Lq2/y;->a:Lq2/y;

    check-cast v0, LQ2/h;

    invoke-virtual {v0, p1}, LQ2/h;->resumeWith(Ljava/lang/Object;)V

    goto :goto_5

    :goto_4
    monitor-exit v1

    throw p1

    :cond_7
    iget-object p2, p0, Lv0/c1;->d:LV2/c;

    sget-object v2, LQ2/x;->g:LQ2/x;

    new-instance v10, Lv0/b1;

    iget-object v4, p0, Lv0/c1;->g:LE2/w;

    iget-object v5, p0, Lv0/c1;->f:LJ/z0;

    iget-object v8, p0, Lv0/c1;->h:Landroid/view/View;

    const/4 v9, 0x0

    move-object v3, v10

    move-object v6, p1

    move-object v7, p0

    invoke-direct/range {v3 .. v9}, Lv0/b1;-><init>(LE2/w;LJ/z0;Landroidx/lifecycle/t;Lv0/c1;Landroid/view/View;Lu2/d;)V

    invoke-static {p2, v0, v2, v10, v1}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    :cond_8
    :goto_5
    return-void
.end method
