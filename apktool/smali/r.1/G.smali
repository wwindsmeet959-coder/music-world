.class public final Lr/G;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lr/n0;

.field public final synthetic g:Lo0/C;

.field public final synthetic h:LC/H;

.field public final synthetic i:LA/w;

.field public final synthetic j:Lr/H;

.field public final synthetic k:Lr/H;

.field public final synthetic l:LG/o;


# direct methods
.method public constructor <init>(Lr/n0;Lo0/C;LC/H;LA/w;Lr/H;Lr/H;LG/o;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lr/G;->f:Lr/n0;

    iput-object p2, p0, Lr/G;->g:Lo0/C;

    iput-object p3, p0, Lr/G;->h:LC/H;

    iput-object p4, p0, Lr/G;->i:LA/w;

    iput-object p5, p0, Lr/G;->j:Lr/H;

    iput-object p6, p0, Lr/G;->k:Lr/H;

    iput-object p7, p0, Lr/G;->l:LG/o;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p8}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 10

    new-instance v9, Lr/G;

    iget-object v6, p0, Lr/G;->k:Lr/H;

    iget-object v7, p0, Lr/G;->l:LG/o;

    iget-object v3, p0, Lr/G;->h:LC/H;

    iget-object v4, p0, Lr/G;->i:LA/w;

    iget-object v5, p0, Lr/G;->j:Lr/H;

    iget-object v1, p0, Lr/G;->f:Lr/n0;

    iget-object v2, p0, Lr/G;->g:Lo0/C;

    move-object v0, v9

    move-object v8, p2

    invoke-direct/range {v0 .. v8}, Lr/G;-><init>(Lr/n0;Lo0/C;LC/H;LA/w;Lr/H;Lr/H;LG/o;Lu2/d;)V

    iput-object p1, v9, Lr/G;->e:Ljava/lang/Object;

    return-object v9
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lr/G;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lr/G;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr/G;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v1, p0

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v2, v1, Lr/G;->d:I

    sget-object v3, Lq2/y;->a:Lq2/y;

    iget-object v4, v1, Lr/G;->f:Lr/n0;

    const/4 v5, 0x1

    if-eqz v2, :cond_1

    if-ne v2, v5, :cond_0

    iget-object v0, v1, Lr/G;->e:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, LQ2/w;

    :try_start_0
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object v2, v1, Lr/G;->e:Ljava/lang/Object;

    check-cast v2, LQ2/w;

    :try_start_1
    iget-object v9, v4, Lr/n0;->s:Lr/T;

    iget-object v15, v1, Lr/G;->g:Lo0/C;

    iget-object v10, v1, Lr/G;->h:LC/H;

    iget-object v13, v1, Lr/G;->i:LA/w;

    iget-object v12, v1, Lr/G;->j:Lr/H;

    iget-object v7, v1, Lr/G;->k:Lr/H;

    iget-object v11, v1, Lr/G;->l:LG/o;

    iput-object v2, v1, Lr/G;->e:Ljava/lang/Object;

    iput v5, v1, Lr/G;->d:I

    sget v5, Lr/F;->a:F

    new-instance v8, LE2/v;

    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    new-instance v5, Lr/B;

    const/4 v14, 0x0

    move-object v6, v5

    invoke-direct/range {v6 .. v14}, Lr/B;-><init>(LD2/a;LE2/v;Lr/T;LD2/f;LD2/e;LD2/a;LD2/c;Lu2/d;)V

    invoke-static {v15, v5, v1}, Lf/b;->d(Lo0/C;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object v2
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    if-ne v2, v0, :cond_2

    goto :goto_0

    :cond_2
    move-object v2, v3

    :goto_0
    if-ne v2, v0, :cond_4

    return-object v0

    :goto_1
    iget-object v4, v4, Lr/n0;->w:LS2/e;

    if-eqz v4, :cond_3

    sget-object v5, Lr/r;->a:Lr/r;

    invoke-interface {v4, v5}, LS2/t;->l(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    invoke-static {v2}, LQ2/y;->n(LQ2/w;)Z

    move-result v2

    if-eqz v2, :cond_5

    :cond_4
    :goto_2
    return-object v3

    :cond_5
    throw v0
.end method
