.class public final Lo/b;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public d:Lo/m;

.field public e:LE2/s;

.field public f:I

.field public final synthetic g:Lo/d;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Lo/Z;

.field public final synthetic j:J

.field public final synthetic k:LD2/c;


# direct methods
.method public constructor <init>(Lo/d;Ljava/lang/Object;Lo/Z;JLD2/c;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lo/b;->g:Lo/d;

    iput-object p2, p0, Lo/b;->h:Ljava/lang/Object;

    iput-object p3, p0, Lo/b;->i:Lo/Z;

    iput-wide p4, p0, Lo/b;->j:J

    iput-object p6, p0, Lo/b;->k:LD2/c;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p7}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Lu2/d;)Lu2/d;
    .locals 9

    new-instance v8, Lo/b;

    iget-object v3, p0, Lo/b;->i:Lo/Z;

    iget-object v1, p0, Lo/b;->g:Lo/d;

    iget-object v2, p0, Lo/b;->h:Ljava/lang/Object;

    iget-wide v4, p0, Lo/b;->j:J

    iget-object v6, p0, Lo/b;->k:LD2/c;

    move-object v0, v8

    move-object v7, p1

    invoke-direct/range {v0 .. v7}, Lo/b;-><init>(Lo/d;Ljava/lang/Object;Lo/Z;JLD2/c;Lu2/d;)V

    return-object v8
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lu2/d;

    invoke-virtual {p0, p1}, Lo/b;->create(Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lo/b;

    sget-object v0, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, v0}, Lo/b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 25

    move-object/from16 v7, p0

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, v7, Lo/b;->f:I

    const/4 v8, 0x1

    iget-object v15, v7, Lo/b;->g:Lo/d;

    if-eqz v1, :cond_1

    if-ne v1, v8, :cond_0

    iget-object v0, v7, Lo/b;->e:LE2/s;

    iget-object v1, v7, Lo/b;->d:Lo/m;

    :try_start_0
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_0

    :catch_0
    move-exception v0

    goto/16 :goto_2

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    :try_start_1
    iget-object v1, v15, Lo/d;->c:Lo/m;

    iget-object v2, v15, Lo/d;->a:Lo/n0;

    iget-object v2, v2, Lo/n0;->a:LD2/c;

    iget-object v3, v7, Lo/b;->h:Ljava/lang/Object;

    invoke-interface {v2, v3}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lo/r;

    iput-object v2, v1, Lo/m;->f:Lo/r;
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    iget-object v2, v7, Lo/b;->i:Lo/Z;

    :try_start_2
    iget-object v1, v2, Lo/Z;->c:Ljava/lang/Object;

    iget-object v3, v15, Lo/d;->e:LJ/j0;

    invoke-virtual {v3, v1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iget-object v3, v15, Lo/d;->d:LJ/j0;

    invoke-virtual {v3, v1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iget-object v1, v15, Lo/d;->c:Lo/m;

    iget-object v3, v1, Lo/m;->e:LJ/j0;

    invoke-virtual {v3}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v18

    iget-object v3, v1, Lo/m;->f:Lo/r;

    invoke-static {v3}, Lo/e;->f(Lo/r;)Lo/r;

    move-result-object v19

    iget-wide v3, v1, Lo/m;->g:J

    iget-boolean v5, v1, Lo/m;->i:Z

    new-instance v6, Lo/m;

    iget-object v1, v1, Lo/m;->d:Lo/n0;

    const-wide/high16 v22, -0x8000000000000000L

    move-object/from16 v16, v6

    move-object/from16 v17, v1

    move-wide/from16 v20, v3

    move/from16 v24, v5

    invoke-direct/range {v16 .. v24}, Lo/m;-><init>(Lo/n0;Ljava/lang/Object;Lo/r;JJZ)V

    new-instance v5, LE2/s;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    iget-wide v3, v7, Lo/b;->j:J

    new-instance v16, Lo/a;

    iget-object v12, v7, Lo/b;->k:LD2/c;

    const/4 v14, 0x0

    move-object/from16 v9, v16

    move-object v10, v15

    move-object v11, v6

    move-object v13, v5

    invoke-direct/range {v9 .. v14}, Lo/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput-object v6, v7, Lo/b;->d:Lo/m;

    iput-object v5, v7, Lo/b;->e:LE2/s;

    iput v8, v7, Lo/b;->f:I

    move-object v1, v6

    move-object v9, v5

    move-object/from16 v5, v16

    move-object v10, v6

    move-object/from16 v6, p0

    invoke-static/range {v1 .. v6}, Lo/e;->c(Lo/m;Lo/i;JLD2/c;Lu2/d;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_2

    return-object v0

    :cond_2
    move-object v0, v9

    move-object v1, v10

    :goto_0
    iget-boolean v0, v0, LE2/s;->d:Z

    if-eqz v0, :cond_3

    goto :goto_1

    :cond_3
    const/4 v8, 0x2

    :goto_1
    invoke-static {v15}, Lo/d;->b(Lo/d;)V

    new-instance v0, LN1/h;

    const/4 v2, 0x6

    invoke-direct {v0, v1, v8, v2}, LN1/h;-><init>(Ljava/lang/Object;II)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0

    return-object v0

    :goto_2
    invoke-static {v15}, Lo/d;->b(Lo/d;)V

    throw v0
.end method
