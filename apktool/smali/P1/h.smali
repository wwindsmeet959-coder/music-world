.class public final LP1/h;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public b:LP1/c;

.field public c:Ljava/lang/Object;

.field public d:LG1/n;

.field public e:LN1/b;

.field public f:Ljava/lang/String;

.field public g:LQ1/d;

.field public final h:Lr2/t;

.field public i:LR1/b;

.field public final j:LE2/z;

.field public final k:Ljava/util/LinkedHashMap;

.field public final l:Z

.field public final m:Z

.field public final n:LP1/n;

.field public o:LQ1/h;

.field public p:LQ1/f;

.field public q:Landroidx/lifecycle/N;

.field public r:LQ1/h;

.field public s:LQ1/f;


# direct methods
.method public constructor <init>(LP1/i;Landroid/content/Context;)V
    .locals 3

    .line 22
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 23
    iput-object p2, p0, LP1/h;->a:Landroid/content/Context;

    .line 24
    iget-object v0, p1, LP1/i;->B:LP1/c;

    .line 25
    iput-object v0, p0, LP1/h;->b:LP1/c;

    .line 26
    iget-object v0, p1, LP1/i;->b:Ljava/lang/Object;

    iput-object v0, p0, LP1/h;->c:Ljava/lang/Object;

    .line 27
    iget-object v0, p1, LP1/i;->c:LG1/n;

    iput-object v0, p0, LP1/h;->d:LG1/n;

    .line 28
    iget-object v0, p1, LP1/i;->d:LN1/b;

    iput-object v0, p0, LP1/h;->e:LN1/b;

    .line 29
    iget-object v0, p1, LP1/i;->e:Ljava/lang/String;

    iput-object v0, p0, LP1/h;->f:Ljava/lang/String;

    .line 30
    iget-object v0, p1, LP1/i;->A:LP1/d;

    .line 31
    iget-object v1, v0, LP1/d;->d:LQ1/d;

    iput-object v1, p0, LP1/h;->g:LQ1/d;

    .line 32
    iget-object v1, p1, LP1/i;->h:Lr2/t;

    iput-object v1, p0, LP1/h;->h:Lr2/t;

    .line 33
    iget-object v1, v0, LP1/d;->c:LR1/b;

    iput-object v1, p0, LP1/h;->i:LR1/b;

    .line 34
    iget-object v1, p1, LP1/i;->j:Lh3/m;

    invoke-virtual {v1}, Lh3/m;->h()LE2/z;

    move-result-object v1

    iput-object v1, p0, LP1/h;->j:LE2/z;

    .line 35
    iget-object v1, p1, LP1/i;->k:LP1/q;

    .line 36
    iget-object v1, v1, LP1/q;->a:Ljava/util/Map;

    invoke-static {v1}, Lr2/x;->t(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v1

    iput-object v1, p0, LP1/h;->k:Ljava/util/LinkedHashMap;

    .line 37
    iget-boolean v1, p1, LP1/i;->l:Z

    iput-boolean v1, p0, LP1/h;->l:Z

    .line 38
    iget-boolean v1, p1, LP1/i;->o:Z

    iput-boolean v1, p0, LP1/h;->m:Z

    .line 39
    iget-object v1, p1, LP1/i;->z:LP1/o;

    .line 40
    new-instance v2, LP1/n;

    invoke-direct {v2, v1}, LP1/n;-><init>(LP1/o;)V

    .line 41
    iput-object v2, p0, LP1/h;->n:LP1/n;

    .line 42
    iget-object v1, v0, LP1/d;->a:LQ1/h;

    iput-object v1, p0, LP1/h;->o:LQ1/h;

    .line 43
    iget-object v0, v0, LP1/d;->b:LQ1/f;

    iput-object v0, p0, LP1/h;->p:LQ1/f;

    .line 44
    iget-object v0, p1, LP1/i;->a:Landroid/content/Context;

    if-ne v0, p2, :cond_0

    .line 45
    iget-object p2, p1, LP1/i;->w:Landroidx/lifecycle/N;

    iput-object p2, p0, LP1/h;->q:Landroidx/lifecycle/N;

    .line 46
    iget-object p2, p1, LP1/i;->x:LQ1/h;

    iput-object p2, p0, LP1/h;->r:LQ1/h;

    .line 47
    iget-object p1, p1, LP1/i;->y:LQ1/f;

    iput-object p1, p0, LP1/h;->s:LQ1/f;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    .line 48
    iput-object p1, p0, LP1/h;->q:Landroidx/lifecycle/N;

    .line 49
    iput-object p1, p0, LP1/h;->r:LQ1/h;

    .line 50
    iput-object p1, p0, LP1/h;->s:LQ1/f;

    :goto_0
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LP1/h;->a:Landroid/content/Context;

    .line 3
    sget-object p1, LS1/d;->a:LP1/c;

    .line 4
    iput-object p1, p0, LP1/h;->b:LP1/c;

    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, LP1/h;->c:Ljava/lang/Object;

    .line 6
    iput-object p1, p0, LP1/h;->d:LG1/n;

    .line 7
    iput-object p1, p0, LP1/h;->e:LN1/b;

    .line 8
    iput-object p1, p0, LP1/h;->f:Ljava/lang/String;

    .line 9
    iput-object p1, p0, LP1/h;->g:LQ1/d;

    .line 10
    sget-object v0, Lr2/t;->d:Lr2/t;

    iput-object v0, p0, LP1/h;->h:Lr2/t;

    .line 11
    iput-object p1, p0, LP1/h;->i:LR1/b;

    .line 12
    iput-object p1, p0, LP1/h;->j:LE2/z;

    .line 13
    iput-object p1, p0, LP1/h;->k:Ljava/util/LinkedHashMap;

    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, LP1/h;->l:Z

    .line 15
    iput-boolean v0, p0, LP1/h;->m:Z

    .line 16
    iput-object p1, p0, LP1/h;->n:LP1/n;

    .line 17
    iput-object p1, p0, LP1/h;->o:LQ1/h;

    .line 18
    iput-object p1, p0, LP1/h;->p:LQ1/f;

    .line 19
    iput-object p1, p0, LP1/h;->q:Landroidx/lifecycle/N;

    .line 20
    iput-object p1, p0, LP1/h;->r:LQ1/h;

    .line 21
    iput-object p1, p0, LP1/h;->s:LQ1/f;

    return-void
.end method


# virtual methods
.method public final a()LP1/i;
    .locals 34

    move-object/from16 v0, p0

    iget-object v1, v0, LP1/h;->c:Ljava/lang/Object;

    if-nez v1, :cond_0

    sget-object v1, LP1/k;->a:LP1/k;

    :cond_0
    move-object v4, v1

    iget-object v5, v0, LP1/h;->d:LG1/n;

    iget-object v6, v0, LP1/h;->e:LN1/b;

    iget-object v7, v0, LP1/h;->f:Ljava/lang/String;

    iget-object v1, v0, LP1/h;->b:LP1/c;

    iget-object v8, v1, LP1/c;->g:Landroid/graphics/Bitmap$Config;

    iget-object v2, v0, LP1/h;->g:LQ1/d;

    if-nez v2, :cond_1

    iget-object v2, v1, LP1/c;->f:LQ1/d;

    :cond_1
    move-object v9, v2

    iget-object v2, v0, LP1/h;->i:LR1/b;

    if-nez v2, :cond_2

    iget-object v1, v1, LP1/c;->e:LR1/b;

    move-object v11, v1

    goto :goto_0

    :cond_2
    move-object v11, v2

    :goto_0
    iget-object v1, v0, LP1/h;->j:LE2/z;

    if-eqz v1, :cond_3

    invoke-virtual {v1}, LE2/z;->e()Lh3/m;

    move-result-object v1

    goto :goto_1

    :cond_3
    const/4 v1, 0x0

    :goto_1
    if-nez v1, :cond_4

    sget-object v1, LS1/e;->b:Lh3/m;

    :goto_2
    move-object v12, v1

    goto :goto_3

    :cond_4
    sget-object v3, LS1/e;->a:Landroid/graphics/Bitmap$Config;

    goto :goto_2

    :goto_3
    iget-object v1, v0, LP1/h;->k:Ljava/util/LinkedHashMap;

    if-eqz v1, :cond_5

    new-instance v3, LP1/q;

    invoke-static {v1}, LG2/a;->N(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v1

    invoke-direct {v3, v1}, LP1/q;-><init>(Ljava/util/Map;)V

    goto :goto_4

    :cond_5
    const/4 v3, 0x0

    :goto_4
    if-nez v3, :cond_6

    sget-object v1, LP1/q;->b:LP1/q;

    move-object v13, v1

    goto :goto_5

    :cond_6
    move-object v13, v3

    :goto_5
    iget-object v1, v0, LP1/h;->b:LP1/c;

    iget-boolean v15, v1, LP1/c;->h:Z

    iget-boolean v3, v1, LP1/c;->i:Z

    iget-object v14, v1, LP1/c;->m:LP1/b;

    iget-object v10, v1, LP1/c;->n:LP1/b;

    iget-object v2, v1, LP1/c;->o:LP1/b;

    move/from16 v18, v15

    iget-object v15, v1, LP1/c;->a:LQ2/s;

    move-object/from16 v19, v15

    iget-object v15, v1, LP1/c;->b:LQ2/s;

    move-object/from16 v20, v15

    iget-object v15, v1, LP1/c;->c:LQ2/s;

    iget-object v1, v1, LP1/c;->d:LQ2/s;

    move-object/from16 v17, v2

    iget-object v2, v0, LP1/h;->q:Landroidx/lifecycle/N;

    move/from16 v21, v3

    iget-object v3, v0, LP1/h;->a:Landroid/content/Context;

    if-nez v2, :cond_a

    move-object v2, v3

    move-object/from16 v22, v10

    :goto_6
    instance-of v10, v2, Landroidx/lifecycle/t;

    if-eqz v10, :cond_7

    check-cast v2, Landroidx/lifecycle/t;

    invoke-interface {v2}, Landroidx/lifecycle/t;->a()Landroidx/lifecycle/N;

    move-result-object v2

    goto :goto_7

    :cond_7
    instance-of v10, v2, Landroid/content/ContextWrapper;

    if-nez v10, :cond_9

    const/4 v2, 0x0

    :goto_7
    if-nez v2, :cond_8

    sget-object v2, LP1/g;->e:LP1/g;

    :cond_8
    :goto_8
    move-object/from16 v25, v2

    goto :goto_9

    :cond_9
    check-cast v2, Landroid/content/ContextWrapper;

    invoke-virtual {v2}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v2

    goto :goto_6

    :cond_a
    move-object/from16 v22, v10

    goto :goto_8

    :goto_9
    iget-object v2, v0, LP1/h;->o:LQ1/h;

    if-nez v2, :cond_c

    iget-object v10, v0, LP1/h;->r:LQ1/h;

    if-nez v10, :cond_b

    new-instance v10, LQ1/c;

    invoke-direct {v10, v3}, LQ1/c;-><init>(Landroid/content/Context;)V

    :cond_b
    move-object/from16 v26, v10

    goto :goto_a

    :cond_c
    move-object/from16 v26, v2

    :goto_a
    iget-object v3, v0, LP1/h;->p:LQ1/f;

    if-nez v3, :cond_f

    iget-object v3, v0, LP1/h;->s:LQ1/f;

    if-nez v3, :cond_f

    instance-of v3, v2, LQ1/i;

    if-eqz v3, :cond_d

    check-cast v2, LQ1/i;

    goto :goto_b

    :cond_d
    const/4 v2, 0x0

    :goto_b
    if-nez v2, :cond_e

    sget-object v2, LQ1/f;->e:LQ1/f;

    move-object/from16 v27, v2

    const/4 v2, 0x0

    goto :goto_c

    :cond_e
    const/4 v2, 0x0

    throw v2

    :cond_f
    const/4 v2, 0x0

    move-object/from16 v27, v3

    :goto_c
    iget-object v3, v0, LP1/h;->n:LP1/n;

    if-eqz v3, :cond_10

    new-instance v2, LP1/o;

    iget-object v3, v3, LP1/n;->a:Ljava/util/LinkedHashMap;

    invoke-static {v3}, LG2/a;->N(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v3

    invoke-direct {v2, v3}, LP1/o;-><init>(Ljava/util/Map;)V

    :cond_10
    if-nez v2, :cond_11

    sget-object v2, LP1/o;->e:LP1/o;

    :cond_11
    move-object/from16 v28, v2

    new-instance v2, LP1/d;

    move-object/from16 v29, v2

    iget-object v3, v0, LP1/h;->o:LQ1/h;

    iget-object v10, v0, LP1/h;->p:LQ1/f;

    move-object/from16 v16, v14

    iget-object v14, v0, LP1/h;->i:LR1/b;

    move-object/from16 v23, v15

    iget-object v15, v0, LP1/h;->g:LQ1/d;

    invoke-direct {v2, v3, v10, v14, v15}, LP1/d;-><init>(LQ1/h;LQ1/f;LR1/b;LQ1/d;)V

    iget-object v2, v0, LP1/h;->b:LP1/c;

    move-object/from16 v30, v2

    new-instance v31, LP1/i;

    move-object/from16 v24, v17

    move-object/from16 v2, v31

    iget-object v10, v0, LP1/h;->h:Lr2/t;

    iget-boolean v14, v0, LP1/h;->l:Z

    move-object/from16 v32, v16

    iget-boolean v3, v0, LP1/h;->m:Z

    move/from16 v17, v3

    iget-object v3, v0, LP1/h;->a:Landroid/content/Context;

    move/from16 v16, v21

    move-object/from16 v21, v19

    move-object/from16 v33, v23

    move-object/from16 v23, v20

    move/from16 v15, v18

    move-object/from16 v18, v32

    move-object/from16 v19, v22

    move-object/from16 v20, v24

    move-object/from16 v22, v23

    move-object/from16 v23, v33

    move-object/from16 v24, v1

    invoke-direct/range {v2 .. v30}, LP1/i;-><init>(Landroid/content/Context;Ljava/lang/Object;LG1/n;LN1/b;Ljava/lang/String;Landroid/graphics/Bitmap$Config;LQ1/d;Lr2/t;LR1/b;Lh3/m;LP1/q;ZZZZLP1/b;LP1/b;LP1/b;LQ2/s;LQ2/s;LQ2/s;LQ2/s;Landroidx/lifecycle/N;LQ1/h;LQ1/f;LP1/o;LP1/d;LP1/c;)V

    return-object v31
.end method

.method public final b(I)V
    .locals 3

    new-instance v0, LQ1/g;

    new-instance v1, LQ1/a;

    invoke-direct {v1, p1}, LQ1/a;-><init>(I)V

    new-instance v2, LQ1/a;

    invoke-direct {v2, p1}, LQ1/a;-><init>(I)V

    invoke-direct {v0, v1, v2}, LQ1/g;-><init>(Landroid/support/v4/media/session/b;Landroid/support/v4/media/session/b;)V

    new-instance p1, LQ1/e;

    invoke-direct {p1, v0}, LQ1/e;-><init>(LQ1/g;)V

    iput-object p1, p0, LP1/h;->o:LQ1/h;

    const/4 p1, 0x0

    iput-object p1, p0, LP1/h;->q:Landroidx/lifecycle/N;

    iput-object p1, p0, LP1/h;->r:LQ1/h;

    iput-object p1, p0, LP1/h;->s:LQ1/f;

    return-void
.end method
