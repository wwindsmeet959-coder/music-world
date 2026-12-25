.class public final Lo0/C;
.super LV/p;
.source "SourceFile"

# interfaces
.implements LP0/b;
.implements Lu0/k0;


# instance fields
.field public q:Ljava/lang/Object;

.field public r:Ljava/lang/Object;

.field public s:[Ljava/lang/Object;

.field public t:LD2/e;

.field public u:LQ2/B;

.field public v:Lo0/i;

.field public final w:LL/d;

.field public final x:LL/d;

.field public y:Lo0/i;

.field public z:J


# direct methods
.method public constructor <init>(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;LD2/e;)V
    .locals 0

    invoke-direct {p0}, LV/p;-><init>()V

    iput-object p1, p0, Lo0/C;->q:Ljava/lang/Object;

    iput-object p2, p0, Lo0/C;->r:Ljava/lang/Object;

    iput-object p3, p0, Lo0/C;->s:[Ljava/lang/Object;

    iput-object p4, p0, Lo0/C;->t:LD2/e;

    sget-object p1, Lo0/w;->a:Lo0/i;

    iput-object p1, p0, Lo0/C;->v:Lo0/i;

    new-instance p1, LL/d;

    const/16 p2, 0x10

    new-array p3, p2, [Lo0/A;

    invoke-direct {p1, p3}, LL/d;-><init>([Ljava/lang/Object;)V

    iput-object p1, p0, Lo0/C;->w:LL/d;

    new-instance p1, LL/d;

    new-array p2, p2, [Lo0/A;

    invoke-direct {p1, p2}, LL/d;-><init>([Ljava/lang/Object;)V

    iput-object p1, p0, Lo0/C;->x:LL/d;

    const-wide/16 p1, 0x0

    iput-wide p1, p0, Lo0/C;->z:J

    return-void
.end method


# virtual methods
.method public final B0()V
    .locals 0

    invoke-virtual {p0}, Lo0/C;->K0()V

    return-void
.end method

.method public final I0(LD2/e;Lu2/d;)Ljava/lang/Object;
    .locals 4

    new-instance v0, LQ2/h;

    invoke-static {p2}, Ld1/S;->m(Lu2/d;)Lu2/d;

    move-result-object p2

    const/4 v1, 0x1

    invoke-direct {v0, v1, p2}, LQ2/h;-><init>(ILu2/d;)V

    invoke-virtual {v0}, LQ2/h;->r()V

    new-instance p2, Lo0/A;

    invoke-direct {p2, p0, v0}, Lo0/A;-><init>(Lo0/C;LQ2/h;)V

    iget-object v1, p0, Lo0/C;->w:LL/d;

    monitor-enter v1

    :try_start_0
    iget-object v2, p0, Lo0/C;->w:LL/d;

    invoke-virtual {v2, p2}, LL/d;->c(Ljava/lang/Object;)V

    new-instance v2, Lu2/k;

    invoke-static {p1, p2, p2}, Ld1/S;->h(LD2/e;Lu2/d;Lu2/d;)Lu2/d;

    move-result-object p1

    invoke-static {p1}, Ld1/S;->m(Lu2/d;)Lu2/d;

    move-result-object p1

    sget-object v3, Lv2/a;->d:Lv2/a;

    invoke-direct {v2, p1, v3}, Lu2/k;-><init>(Lu2/d;Lv2/a;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    invoke-virtual {v2, p1}, Lu2/k;->resumeWith(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    new-instance p1, LA/J;

    const/16 v1, 0x14

    invoke-direct {p1, v1, p2}, LA/J;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v0, p1}, LQ2/h;->t(LD2/c;)V

    invoke-virtual {v0}, LQ2/h;->q()Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v1

    throw p1
.end method

.method public final J0(Lo0/i;Lo0/j;)V
    .locals 6

    iget-object v0, p0, Lo0/C;->w:LL/d;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lo0/C;->x:LL/d;

    iget-object v2, p0, Lo0/C;->w:LL/d;

    iget v3, v1, LL/d;->f:I

    invoke-virtual {v1, v3, v2}, LL/d;->d(ILL/d;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    monitor-exit v0

    :try_start_1
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    const/4 v2, 0x1

    if-eq v0, v2, :cond_0

    const/4 v2, 0x2

    if-eq v0, v2, :cond_3

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lo0/C;->x:LL/d;

    iget v3, v0, LL/d;->f:I

    if-lez v3, :cond_6

    sub-int/2addr v3, v2

    iget-object v0, v0, LL/d;->d:[Ljava/lang/Object;

    :cond_1
    aget-object v2, v0, v3

    check-cast v2, Lo0/A;

    iget-object v4, v2, Lo0/A;->g:Lo0/j;

    if-ne p2, v4, :cond_2

    iget-object v4, v2, Lo0/A;->f:LQ2/h;

    if-eqz v4, :cond_2

    iput-object v1, v2, Lo0/A;->f:LQ2/h;

    invoke-virtual {v4, p1}, LQ2/h;->resumeWith(Ljava/lang/Object;)V

    :cond_2
    add-int/lit8 v3, v3, -0x1

    if-gez v3, :cond_1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_3
    iget-object v0, p0, Lo0/C;->x:LL/d;

    iget v2, v0, LL/d;->f:I

    if-lez v2, :cond_6

    iget-object v0, v0, LL/d;->d:[Ljava/lang/Object;

    const/4 v3, 0x0

    :cond_4
    aget-object v4, v0, v3

    check-cast v4, Lo0/A;

    iget-object v5, v4, Lo0/A;->g:Lo0/j;

    if-ne p2, v5, :cond_5

    iget-object v5, v4, Lo0/A;->f:LQ2/h;

    if-eqz v5, :cond_5

    iput-object v1, v4, Lo0/A;->f:LQ2/h;

    invoke-virtual {v5, p1}, LQ2/h;->resumeWith(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_5
    add-int/lit8 v3, v3, 0x1

    if-lt v3, v2, :cond_4

    :cond_6
    :goto_0
    iget-object p1, p0, Lo0/C;->x:LL/d;

    invoke-virtual {p1}, LL/d;->h()V

    return-void

    :goto_1
    iget-object p2, p0, Lo0/C;->x:LL/d;

    invoke-virtual {p2}, LL/d;->h()V

    throw p1

    :catchall_1
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public final K0()V
    .locals 4

    iget-object v0, p0, Lo0/C;->u:LQ2/B;

    if-eqz v0, :cond_0

    new-instance v1, LJ/V;

    const-string v2, "Pointer input was reset"

    const/4 v3, 0x4

    invoke-direct {v1, v2, v3}, LJ/V;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v0, v1}, LQ2/f0;->s(Ljava/util/concurrent/CancellationException;)V

    const/4 v0, 0x0

    iput-object v0, p0, Lo0/C;->u:LQ2/B;

    :cond_0
    return-void
.end method

.method public final a()F
    .locals 1

    invoke-static {p0}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object v0

    iget-object v0, v0, Lu0/D;->t:LP0/b;

    invoke-interface {v0}, LP0/b;->a()F

    move-result v0

    return v0
.end method

.method public final a0()V
    .locals 0

    invoke-virtual {p0}, Lo0/C;->K0()V

    return-void
.end method

.method public final f0()V
    .locals 24

    move-object/from16 v0, p0

    iget-object v1, v0, Lo0/C;->y:Lo0/i;

    if-nez v1, :cond_0

    return-void

    :cond_0
    iget-object v1, v1, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    const/4 v3, 0x0

    move v4, v3

    :goto_0
    if-ge v4, v2, :cond_3

    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lo0/s;

    iget-boolean v5, v5, Lo0/s;->d:Z

    if-eqz v5, :cond_2

    new-instance v2, Ljava/util/ArrayList;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v4

    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v4

    :goto_1
    if-ge v3, v4, :cond_1

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lo0/s;

    iget-wide v7, v5, Lo0/s;->a:J

    new-instance v6, Lo0/s;

    iget-boolean v9, v5, Lo0/s;->d:Z

    move/from16 v19, v9

    move/from16 v20, v9

    const/16 v21, 0x1

    iget-wide v9, v5, Lo0/s;->b:J

    move-wide v15, v9

    iget-wide v13, v5, Lo0/s;->c:J

    move-wide v11, v13

    move-wide/from16 v17, v13

    const/4 v13, 0x0

    iget v14, v5, Lo0/s;->e:F

    const-wide/16 v22, 0x0

    move-object v5, v6

    invoke-direct/range {v6 .. v23}, Lo0/s;-><init>(JJJZFJJZZIJ)V

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    new-instance v1, Lo0/i;

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3}, Lo0/i;-><init>(Ljava/util/List;LA/A;)V

    iput-object v1, v0, Lo0/C;->v:Lo0/i;

    sget-object v2, Lo0/j;->d:Lo0/j;

    invoke-virtual {v0, v1, v2}, Lo0/C;->J0(Lo0/i;Lo0/j;)V

    sget-object v2, Lo0/j;->e:Lo0/j;

    invoke-virtual {v0, v1, v2}, Lo0/C;->J0(Lo0/i;Lo0/j;)V

    sget-object v2, Lo0/j;->f:Lo0/j;

    invoke-virtual {v0, v1, v2}, Lo0/C;->J0(Lo0/i;Lo0/j;)V

    iput-object v3, v0, Lo0/C;->y:Lo0/i;

    return-void

    :cond_2
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_3
    return-void
.end method

.method public final j()V
    .locals 0

    invoke-virtual {p0}, Lo0/C;->K0()V

    return-void
.end method

.method public final p()F
    .locals 1

    invoke-static {p0}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object v0

    iget-object v0, v0, Lu0/D;->t:LP0/b;

    invoke-interface {v0}, LP0/b;->p()F

    move-result v0

    return v0
.end method

.method public final t0(Lo0/i;Lo0/j;J)V
    .locals 3

    iput-wide p3, p0, Lo0/C;->z:J

    sget-object p3, Lo0/j;->d:Lo0/j;

    if-ne p2, p3, :cond_0

    iput-object p1, p0, Lo0/C;->v:Lo0/i;

    :cond_0
    iget-object p3, p0, Lo0/C;->u:LQ2/B;

    const/4 p4, 0x0

    if-nez p3, :cond_1

    invoke-virtual {p0}, LV/p;->w0()LQ2/w;

    move-result-object p3

    sget-object v0, LQ2/x;->g:LQ2/x;

    new-instance v1, Lo0/B;

    invoke-direct {v1, p0, p4}, Lo0/B;-><init>(Lo0/C;Lu2/d;)V

    const/4 v2, 0x1

    invoke-static {p3, p4, v0, v1, v2}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    move-result-object p3

    iput-object p3, p0, Lo0/C;->u:LQ2/B;

    :cond_1
    invoke-virtual {p0, p1, p2}, Lo0/C;->J0(Lo0/i;Lo0/j;)V

    iget-object p2, p1, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p3

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p3, :cond_3

    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lo0/s;

    invoke-static {v1}, Lo0/q;->c(Lo0/s;)Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_1

    :cond_2
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_3
    move-object p1, p4

    :goto_1
    iput-object p1, p0, Lo0/C;->y:Lo0/i;

    return-void
.end method
