.class public final Landroidx/lifecycle/E;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:LE2/w;

.field public e:LE2/w;

.field public f:I

.field public final synthetic g:Landroidx/lifecycle/N;

.field public final synthetic h:Landroidx/lifecycle/o;

.field public final synthetic i:LQ2/w;

.field public final synthetic j:Lq1/b;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/N;Landroidx/lifecycle/o;LQ2/w;Lq1/b;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Landroidx/lifecycle/E;->g:Landroidx/lifecycle/N;

    iput-object p2, p0, Landroidx/lifecycle/E;->h:Landroidx/lifecycle/o;

    iput-object p3, p0, Landroidx/lifecycle/E;->i:LQ2/w;

    iput-object p4, p0, Landroidx/lifecycle/E;->j:Lq1/b;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 6

    new-instance p1, Landroidx/lifecycle/E;

    iget-object v4, p0, Landroidx/lifecycle/E;->j:Lq1/b;

    iget-object v1, p0, Landroidx/lifecycle/E;->g:Landroidx/lifecycle/N;

    iget-object v2, p0, Landroidx/lifecycle/E;->h:Landroidx/lifecycle/o;

    iget-object v3, p0, Landroidx/lifecycle/E;->i:LQ2/w;

    move-object v0, p1

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Landroidx/lifecycle/E;-><init>(Landroidx/lifecycle/N;Landroidx/lifecycle/o;LQ2/w;Lq1/b;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Landroidx/lifecycle/E;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Landroidx/lifecycle/E;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Landroidx/lifecycle/E;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v1, p0

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v2, v1, Landroidx/lifecycle/E;->f:I

    sget-object v3, Lq2/y;->a:Lq2/y;

    iget-object v5, v1, Landroidx/lifecycle/E;->g:Landroidx/lifecycle/N;

    const/4 v6, 0x1

    if-eqz v2, :cond_1

    if-ne v2, v6, :cond_0

    iget-object v2, v1, Landroidx/lifecycle/E;->e:LE2/w;

    iget-object v6, v1, Landroidx/lifecycle/E;->d:LE2/w;

    :try_start_0
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_2

    :catchall_0
    move-exception v0

    goto/16 :goto_3

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    invoke-virtual {v5}, Landroidx/lifecycle/N;->f()Landroidx/lifecycle/o;

    move-result-object v2

    sget-object v7, Landroidx/lifecycle/o;->d:Landroidx/lifecycle/o;

    if-ne v2, v7, :cond_2

    return-object v3

    :cond_2
    new-instance v2, LE2/w;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    new-instance v7, LE2/w;

    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    :try_start_1
    iget-object v8, v1, Landroidx/lifecycle/E;->h:Landroidx/lifecycle/o;

    iget-object v11, v1, Landroidx/lifecycle/E;->i:LQ2/w;

    iget-object v15, v1, Landroidx/lifecycle/E;->j:Lq1/b;

    iput-object v2, v1, Landroidx/lifecycle/E;->d:LE2/w;

    iput-object v7, v1, Landroidx/lifecycle/E;->e:LE2/w;

    iput v6, v1, Landroidx/lifecycle/E;->f:I

    new-instance v14, LQ2/h;

    invoke-static/range {p0 .. p0}, Ld1/S;->m(Lu2/d;)Lu2/d;

    move-result-object v9

    invoke-direct {v14, v6, v9}, LQ2/h;-><init>(ILu2/d;)V

    invoke-virtual {v14}, LQ2/h;->r()V

    sget-object v6, Landroidx/lifecycle/n;->Companion:Landroidx/lifecycle/l;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v6, "state"

    invoke-static {v6, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    move-result v6

    const/4 v9, 0x2

    if-eq v6, v9, :cond_5

    const/4 v9, 0x3

    if-eq v6, v9, :cond_4

    const/4 v9, 0x4

    if-eq v6, v9, :cond_3

    const/4 v9, 0x0

    goto :goto_1

    :cond_3
    sget-object v6, Landroidx/lifecycle/n;->ON_RESUME:Landroidx/lifecycle/n;

    :goto_0
    move-object v9, v6

    goto :goto_1

    :cond_4
    sget-object v6, Landroidx/lifecycle/n;->ON_START:Landroidx/lifecycle/n;

    goto :goto_0

    :cond_5
    sget-object v6, Landroidx/lifecycle/n;->ON_CREATE:Landroidx/lifecycle/n;

    goto :goto_0

    :goto_1
    invoke-static {v8}, Landroidx/lifecycle/l;->a(Landroidx/lifecycle/o;)Landroidx/lifecycle/n;

    move-result-object v12

    invoke-static {}, LY2/d;->a()LY2/c;

    move-result-object v6

    new-instance v13, Landroidx/lifecycle/D;

    move-object v8, v13

    move-object v10, v2

    move-object v4, v13

    move-object v13, v14

    move-object/from16 v16, v14

    move-object v14, v6

    invoke-direct/range {v8 .. v15}, Landroidx/lifecycle/D;-><init>(Landroidx/lifecycle/n;LE2/w;LQ2/w;Landroidx/lifecycle/n;LQ2/h;LY2/c;Lq1/b;)V

    iput-object v4, v7, LE2/w;->d:Ljava/lang/Object;

    invoke-virtual {v5, v4}, Landroidx/lifecycle/N;->a(Landroidx/lifecycle/s;)V

    invoke-virtual/range {v16 .. v16}, LQ2/h;->q()Ljava/lang/Object;

    move-result-object v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne v4, v0, :cond_6

    return-object v0

    :cond_6
    move-object v6, v2

    move-object v2, v7

    :goto_2
    iget-object v0, v6, LE2/w;->d:Ljava/lang/Object;

    check-cast v0, LQ2/X;

    if-eqz v0, :cond_7

    const/4 v4, 0x0

    invoke-interface {v0, v4}, LQ2/X;->b(Ljava/util/concurrent/CancellationException;)V

    :cond_7
    iget-object v0, v2, LE2/w;->d:Ljava/lang/Object;

    check-cast v0, Landroidx/lifecycle/r;

    if-eqz v0, :cond_8

    invoke-virtual {v5, v0}, Landroidx/lifecycle/N;->i(Landroidx/lifecycle/s;)V

    :cond_8
    return-object v3

    :catchall_1
    move-exception v0

    move-object v6, v2

    move-object v2, v7

    :goto_3
    iget-object v3, v6, LE2/w;->d:Ljava/lang/Object;

    check-cast v3, LQ2/X;

    if-eqz v3, :cond_9

    const/4 v4, 0x0

    invoke-interface {v3, v4}, LQ2/X;->b(Ljava/util/concurrent/CancellationException;)V

    :cond_9
    iget-object v2, v2, LE2/w;->d:Ljava/lang/Object;

    check-cast v2, Landroidx/lifecycle/r;

    if-eqz v2, :cond_a

    invoke-virtual {v5, v2}, Landroidx/lifecycle/N;->i(Landroidx/lifecycle/s;)V

    :cond_a
    throw v0
.end method
