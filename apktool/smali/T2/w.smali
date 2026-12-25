.class public final LT2/w;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:LT2/N;

.field public final synthetic f:LT2/f;

.field public final synthetic g:LU2/b;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LT2/N;LT2/f;LT2/x;Ljava/lang/Object;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LT2/w;->e:LT2/N;

    iput-object p2, p0, LT2/w;->f:LT2/f;

    check-cast p3, LU2/b;

    iput-object p3, p0, LT2/w;->g:LU2/b;

    iput-object p4, p0, LT2/w;->h:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 6

    new-instance p1, LT2/w;

    iget-object v3, p0, LT2/w;->g:LU2/b;

    iget-object v4, p0, LT2/w;->h:Ljava/lang/Object;

    iget-object v1, p0, LT2/w;->e:LT2/N;

    iget-object v2, p0, LT2/w;->f:LT2/f;

    move-object v0, p1

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LT2/w;-><init>(LT2/N;LT2/f;LT2/x;Ljava/lang/Object;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LT2/w;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LT2/w;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LT2/w;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    move-object/from16 v0, p0

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, LT2/w;->d:I

    sget-object v3, Lq2/y;->a:Lq2/y;

    iget-object v4, v0, LT2/w;->f:LT2/f;

    iget-object v5, v0, LT2/w;->g:LU2/b;

    const/4 v6, 0x2

    const/4 v7, 0x4

    const/4 v8, 0x3

    const/4 v9, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v9, :cond_2

    if-eq v2, v6, :cond_1

    if-eq v2, v8, :cond_2

    if-ne v2, v7, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    :goto_0
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_3
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    sget-object v2, LT2/J;->a:LT2/K;

    iget-object v10, v0, LT2/w;->e:LT2/N;

    if-ne v10, v2, :cond_4

    iput v9, v0, LT2/w;->d:I

    invoke-interface {v4, v5, v0}, LT2/f;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_9

    return-object v1

    :cond_4
    sget-object v2, LT2/J;->b:LT2/K;

    const/4 v9, 0x0

    if-ne v10, v2, :cond_6

    invoke-virtual {v5}, LU2/b;->f()LU2/z;

    move-result-object v2

    new-instance v7, LT2/u;

    invoke-direct {v7, v6, v9}, Lw2/i;-><init>(ILu2/d;)V

    iput v6, v0, LT2/w;->d:I

    invoke-static {v2, v7, v0}, LT2/F;->i(LT2/f;LD2/e;Lw2/c;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_5

    return-object v1

    :cond_5
    :goto_1
    iput v8, v0, LT2/w;->d:I

    invoke-interface {v4, v5, v0}, LT2/f;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_9

    return-object v1

    :cond_6
    invoke-virtual {v5}, LU2/b;->f()LU2/z;

    move-result-object v12

    new-instance v11, LT2/L;

    invoke-direct {v11, v10, v9}, LT2/L;-><init>(LT2/N;Lu2/d;)V

    sget v2, LT2/q;->a:I

    new-instance v2, LU2/o;

    sget-object v16, Lu2/j;->d:Lu2/j;

    sget-object v18, LS2/a;->d:LS2/a;

    const/4 v14, -0x2

    move-object v10, v2

    move-object/from16 v13, v16

    move-object/from16 v15, v18

    invoke-direct/range {v10 .. v15}, LU2/o;-><init>(LD2/f;LT2/f;Lu2/i;ILS2/a;)V

    new-instance v8, LT2/M;

    invoke-direct {v8, v6, v9}, Lw2/i;-><init>(ILu2/d;)V

    new-instance v6, LA/A;

    const/16 v10, 0xb

    invoke-direct {v6, v2, v8, v10}, LA/A;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {v6}, LT2/F;->g(LT2/f;)LT2/f;

    move-result-object v2

    invoke-static {v2}, LT2/F;->g(LT2/f;)LT2/f;

    move-result-object v15

    new-instance v2, LT2/v;

    iget-object v6, v0, LT2/w;->h:Ljava/lang/Object;

    invoke-direct {v2, v4, v5, v6, v9}, LT2/v;-><init>(LT2/f;LT2/x;Ljava/lang/Object;Lu2/d;)V

    iput v7, v0, LT2/w;->d:I

    new-instance v14, LT2/p;

    invoke-direct {v14, v2, v9}, LT2/p;-><init>(LD2/e;Lu2/d;)V

    new-instance v2, LU2/o;

    const/16 v17, -0x2

    move-object v13, v2

    invoke-direct/range {v13 .. v18}, LU2/o;-><init>(LD2/f;LT2/f;Lu2/i;ILS2/a;)V

    const/4 v4, 0x0

    invoke-static {v2, v4}, LT2/F;->e(LT2/f;I)LT2/f;

    move-result-object v2

    sget-object v4, LU2/s;->d:LU2/s;

    invoke-interface {v2, v4, v0}, LT2/f;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_7

    goto :goto_2

    :cond_7
    move-object v2, v3

    :goto_2
    if-ne v2, v1, :cond_8

    goto :goto_3

    :cond_8
    move-object v2, v3

    :goto_3
    if-ne v2, v1, :cond_9

    return-object v1

    :cond_9
    :goto_4
    return-object v3
.end method
