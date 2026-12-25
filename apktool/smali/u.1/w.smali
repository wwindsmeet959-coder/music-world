.class public final Lu/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr/o0;


# static fields
.field public static final x:LA/A;


# instance fields
.field public final a:Lu/a;

.field public b:Z

.field public c:Lu/o;

.field public final d:LF/F;

.field public final e:Lu/e;

.field public final f:LJ/j0;

.field public final g:Ls/i;

.field public h:F

.field public final i:Lr/q;

.field public final j:Z

.field public k:Lu0/D;

.field public final l:Lu/r;

.field public final m:Lv/d;

.field public final n:Landroidx/compose/foundation/lazy/layout/a;

.field public final o:Lo0/h;

.field public final p:Lv/E;

.field public final q:Lu/e;

.field public final r:Lv/B;

.field public final s:LJ/c0;

.field public final t:LJ/j0;

.field public final u:LJ/j0;

.field public final v:LJ/c0;

.field public w:Lo/m;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    sget-object v0, Lu/q;->e:Lu/q;

    sget-object v1, Lu/n;->h:Lu/n;

    new-instance v2, LD0/a;

    invoke-direct {v2, v0}, LD0/a;-><init>(LD2/e;)V

    const/4 v0, 0x1

    invoke-static {v0, v1}, LE2/A;->d(ILjava/lang/Object;)V

    sget-object v0, LS/o;->a:LA/A;

    new-instance v0, LA/A;

    const/4 v3, 0x7

    invoke-direct {v0, v2, v1, v3}, LA/A;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    sput-object v0, Lu/w;->x:LA/A;

    return-void
.end method

.method public constructor <init>(II)V
    .locals 9

    new-instance v0, Lu/a;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Lu/a;-><init>(I)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lu/w;->a:Lu/a;

    new-instance v0, LF/F;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, LJ/d;->M(I)LJ/g0;

    move-result-object v1

    iput-object v1, v0, LF/F;->b:Ljava/lang/Object;

    invoke-static {p2}, LJ/d;->M(I)LJ/g0;

    move-result-object p2

    iput-object p2, v0, LF/F;->c:Ljava/lang/Object;

    new-instance p2, Lv/z;

    invoke-direct {p2, p1}, Lv/z;-><init>(I)V

    iput-object p2, v0, LF/F;->e:Ljava/lang/Object;

    iput-object v0, p0, Lu/w;->d:LF/F;

    new-instance p2, Lu/e;

    invoke-direct {p2, p0}, Lu/e;-><init>(Lu/w;)V

    iput-object p2, p0, Lu/w;->e:Lu/e;

    sget-object p2, Lu/z;->b:Lu/o;

    sget-object v0, LJ/W;->f:LJ/W;

    invoke-static {p2, v0}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p2

    iput-object p2, p0, Lu/w;->f:LJ/j0;

    new-instance p2, Ls/i;

    invoke-direct {p2}, Ls/i;-><init>()V

    iput-object p2, p0, Lu/w;->g:Ls/i;

    new-instance p2, Ls0/A;

    const/4 v1, 0x1

    invoke-direct {p2, v1, p0}, Ls0/A;-><init>(ILjava/lang/Object;)V

    new-instance v1, Lr/q;

    invoke-direct {v1, p2}, Lr/q;-><init>(LD2/c;)V

    iput-object v1, p0, Lu/w;->i:Lr/q;

    const/4 p2, 0x1

    iput-boolean p2, p0, Lu/w;->j:Z

    new-instance p2, Lu/r;

    invoke-direct {p2, p0}, Lu/r;-><init>(Lu/w;)V

    iput-object p2, p0, Lu/w;->l:Lu/r;

    new-instance p2, Lv/d;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lu/w;->m:Lv/d;

    new-instance p2, Landroidx/compose/foundation/lazy/layout/a;

    invoke-direct {p2}, Landroidx/compose/foundation/lazy/layout/a;-><init>()V

    iput-object p2, p0, Lu/w;->n:Landroidx/compose/foundation/lazy/layout/a;

    new-instance p2, Lo0/h;

    const/4 v1, 0x2

    invoke-direct {p2, v1}, Lo0/h;-><init>(I)V

    iput-object p2, p0, Lu/w;->o:Lo0/h;

    new-instance p2, Lv/E;

    new-instance v1, LT/s;

    const/4 v2, 0x2

    invoke-direct {v1, p0, p1, v2}, LT/s;-><init>(Ljava/lang/Object;II)V

    invoke-direct {p2, v1}, Lv/E;-><init>(LT/s;)V

    iput-object p2, p0, Lu/w;->p:Lv/E;

    new-instance p1, Lu/e;

    invoke-direct {p1, p0}, Lu/e;-><init>(Lu/w;)V

    iput-object p1, p0, Lu/w;->q:Lu/e;

    new-instance p1, Lv/B;

    invoke-direct {p1}, Lv/B;-><init>()V

    iput-object p1, p0, Lu/w;->r:Lv/B;

    sget-object p1, Lq2/y;->a:Lq2/y;

    invoke-static {p1, v0}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p2

    iput-object p2, p0, Lu/w;->s:LJ/c0;

    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sget-object v1, LJ/W;->i:LJ/W;

    invoke-static {p2, v1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v2

    iput-object v2, p0, Lu/w;->t:LJ/j0;

    invoke-static {p2, v1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p2

    iput-object p2, p0, Lu/w;->u:LJ/j0;

    invoke-static {p1, v0}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, Lu/w;->v:LJ/c0;

    sget-object v1, Lo/o0;->a:Lo/n0;

    const/4 p1, 0x0

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    new-instance p2, Lo/m;

    new-instance v3, Lo/n;

    invoke-direct {v3, p1}, Lo/n;-><init>(F)V

    const/4 v8, 0x0

    const-wide/high16 v4, -0x8000000000000000L

    const-wide/high16 v6, -0x8000000000000000L

    move-object v0, p2

    invoke-direct/range {v0 .. v8}, Lo/m;-><init>(Lo/n0;Ljava/lang/Object;Lo/r;JJZ)V

    iput-object p2, p0, Lu/w;->w:Lo/m;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    iget-object v0, p0, Lu/w;->u:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final b(Lp/j0;LD2/e;Lw2/c;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p3, Lu/s;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lu/s;

    iget v1, v0, Lu/s;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lu/s;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Lu/s;

    invoke-direct {v0, p0, p3}, Lu/s;-><init>(Lu/w;Lw2/c;)V

    :goto_0
    iget-object p3, v0, Lu/s;->g:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lu/s;->i:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p3}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p2, v0, Lu/s;->f:LD2/e;

    iget-object p1, v0, Lu/s;->e:Lp/j0;

    iget-object v2, v0, Lu/s;->d:Lu/w;

    invoke-static {p3}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p3}, Lq2/a;->e(Ljava/lang/Object;)V

    iput-object p0, v0, Lu/s;->d:Lu/w;

    iput-object p1, v0, Lu/s;->e:Lp/j0;

    iput-object p2, v0, Lu/s;->f:LD2/e;

    iput v4, v0, Lu/s;->i:I

    iget-object p3, p0, Lu/w;->m:Lv/d;

    invoke-virtual {p3, v0}, Lv/d;->f(Lw2/c;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_4

    return-object v1

    :cond_4
    move-object v2, p0

    :goto_1
    iget-object p3, v2, Lu/w;->i:Lr/q;

    const/4 v2, 0x0

    iput-object v2, v0, Lu/s;->d:Lu/w;

    iput-object v2, v0, Lu/s;->e:Lp/j0;

    iput-object v2, v0, Lu/s;->f:LD2/e;

    iput v3, v0, Lu/s;->i:I

    invoke-virtual {p3, p1, p2, v0}, Lr/q;->b(Lp/j0;LD2/e;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    return-object v1

    :cond_5
    :goto_2
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method

.method public final c()Z
    .locals 1

    iget-object v0, p0, Lu/w;->i:Lr/q;

    invoke-virtual {v0}, Lr/q;->c()Z

    move-result v0

    return v0
.end method

.method public final d()Z
    .locals 1

    iget-object v0, p0, Lu/w;->t:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final e(F)F
    .locals 1

    iget-object v0, p0, Lu/w;->i:Lr/q;

    invoke-virtual {v0, p1}, Lr/q;->e(F)F

    move-result p1

    return p1
.end method

.method public final f(Lu/o;ZZ)V
    .locals 9

    if-nez p2, :cond_0

    iget-boolean v0, p0, Lu/w;->b:Z

    if-eqz v0, :cond_0

    iput-object p1, p0, Lu/w;->c:Lu/o;

    goto/16 :goto_9

    :cond_0
    const/4 v0, 0x1

    if-eqz p2, :cond_1

    iput-boolean v0, p0, Lu/w;->b:Z

    :cond_1
    iget-object v1, p1, Lu/o;->a:Lu/p;

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    iget v3, v1, Lu/p;->a:I

    goto :goto_0

    :cond_2
    move v3, v2

    :goto_0
    if-nez v3, :cond_4

    iget v3, p1, Lu/o;->b:I

    if-eqz v3, :cond_3

    goto :goto_1

    :cond_3
    move v3, v2

    goto :goto_2

    :cond_4
    :goto_1
    move v3, v0

    :goto_2
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    iget-object v4, p0, Lu/w;->u:LJ/j0;

    invoke-virtual {v4, v3}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iget-boolean v3, p1, Lu/o;->c:Z

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    iget-object v4, p0, Lu/w;->t:LJ/j0;

    invoke-virtual {v4, v3}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iget v3, p0, Lu/w;->h:F

    iget v4, p1, Lu/o;->d:F

    sub-float/2addr v3, v4

    iput v3, p0, Lu/w;->h:F

    iget-object v3, p0, Lu/w;->f:LJ/j0;

    invoke-virtual {v3, p1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    const/4 v3, 0x0

    const/16 v4, 0x29

    const-string v5, "scrollOffset should be non-negative ("

    const/4 v6, 0x0

    iget-object v7, p0, Lu/w;->d:LF/F;

    if-eqz p3, :cond_6

    iget p3, p1, Lu/o;->b:I

    int-to-float v0, p3

    cmpl-float v0, v0, v6

    if-ltz v0, :cond_5

    iget-object v0, v7, LF/F;->c:Ljava/lang/Object;

    check-cast v0, LJ/g0;

    invoke-virtual {v0, p3}, LJ/g0;->i(I)V

    goto/16 :goto_5

    :cond_5
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_6
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz v1, :cond_7

    iget-object p3, v1, Lu/p;->j:Ljava/lang/Object;

    goto :goto_3

    :cond_7
    move-object p3, v3

    :goto_3
    iput-object p3, v7, LF/F;->d:Ljava/lang/Object;

    iget-boolean p3, v7, LF/F;->a:Z

    if-nez p3, :cond_8

    iget p3, p1, Lu/o;->m:I

    if-lez p3, :cond_a

    :cond_8
    iput-boolean v0, v7, LF/F;->a:Z

    iget p3, p1, Lu/o;->b:I

    int-to-float v8, p3

    cmpl-float v6, v8, v6

    if-ltz v6, :cond_12

    if-eqz v1, :cond_9

    iget v2, v1, Lu/p;->a:I

    :cond_9
    invoke-virtual {v7, v2, p3}, LF/F;->i(II)V

    :cond_a
    iget-boolean p3, p0, Lu/w;->j:Z

    if-eqz p3, :cond_d

    iget-object p3, p0, Lu/w;->a:Lu/a;

    iget v1, p3, Lu/a;->b:I

    const/4 v2, -0x1

    if-eq v1, v2, :cond_d

    iget-object v1, p1, Lu/o;->j:Ljava/lang/Object;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_d

    iget-boolean v4, p3, Lu/a;->d:Z

    if-eqz v4, :cond_b

    invoke-static {v1}, Lr2/l;->N(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lu/p;

    iget v1, v1, Lu/p;->a:I

    add-int/2addr v1, v0

    goto :goto_4

    :cond_b
    invoke-static {v1}, Lr2/l;->H(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lu/p;

    iget v1, v1, Lu/p;->a:I

    sub-int/2addr v1, v0

    :goto_4
    iget v0, p3, Lu/a;->b:I

    if-eq v0, v1, :cond_d

    iput v2, p3, Lu/a;->b:I

    iget-object v0, p3, Lu/a;->c:Lv/D;

    if-eqz v0, :cond_c

    invoke-interface {v0}, Lv/D;->cancel()V

    :cond_c
    iput-object v3, p3, Lu/a;->c:Lv/D;

    :cond_d
    :goto_5
    if-eqz p2, :cond_11

    sget p2, Lu/z;->a:F

    iget-object p3, p1, Lu/o;->h:LP0/b;

    invoke-interface {p3, p2}, LP0/b;->E(F)F

    move-result p2

    iget p3, p1, Lu/o;->e:F

    cmpg-float p2, p3, p2

    if-gtz p2, :cond_e

    goto :goto_9

    :cond_e
    invoke-static {}, LT/u;->c()LT/i;

    move-result-object p2

    if-eqz p2, :cond_f

    invoke-virtual {p2}, LT/i;->f()LD2/c;

    move-result-object v0

    goto :goto_6

    :cond_f
    move-object v0, v3

    :goto_6
    invoke-static {p2}, LT/u;->d(LT/i;)LT/i;

    move-result-object v1

    :try_start_0
    iget-object v2, p0, Lu/w;->w:Lo/m;

    iget-object v2, v2, Lo/m;->e:LJ/j0;

    invoke-virtual {v2}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    iget-object v4, p0, Lu/w;->w:Lo/m;

    iget-boolean v5, v4, Lo/m;->i:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p1, Lu/o;->g:LV2/c;

    const/4 v6, 0x3

    if-eqz v5, :cond_10

    sub-float/2addr v2, p3

    :try_start_1
    invoke-static {v4, v2}, Lo/e;->g(Lo/m;F)Lo/m;

    move-result-object p3

    iput-object p3, p0, Lu/w;->w:Lo/m;

    new-instance p3, Lu/u;

    invoke-direct {p3, p0, v3}, Lu/u;-><init>(Lu/w;Lu2/d;)V

    invoke-static {p1, v3, v3, p3, v6}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    goto :goto_7

    :catchall_0
    move-exception p1

    goto :goto_8

    :cond_10
    new-instance v2, Lo/m;

    sget-object v4, Lo/o0;->a:Lo/n0;

    neg-float p3, p3

    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p3

    const/16 v5, 0x3c

    invoke-direct {v2, v4, p3, v3, v5}, Lo/m;-><init>(Lo/n0;Ljava/lang/Object;Lo/r;I)V

    iput-object v2, p0, Lu/w;->w:Lo/m;

    new-instance p3, Lu/v;

    invoke-direct {p3, p0, v3}, Lu/v;-><init>(Lu/w;Lu2/d;)V

    invoke-static {p1, v3, v3, p3, v6}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_7
    invoke-static {p2, v1, v0}, LT/u;->f(LT/i;LT/i;LD2/c;)V

    goto :goto_9

    :goto_8
    invoke-static {p2, v1, v0}, LT/u;->f(LT/i;LT/i;LD2/c;)V

    throw p1

    :cond_11
    :goto_9
    return-void

    :cond_12
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final g()Lu/o;
    .locals 1

    iget-object v0, p0, Lu/w;->f:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lu/o;

    return-object v0
.end method

.method public final h(FLu/o;)V
    .locals 12

    iget-boolean v0, p0, Lu/w;->j:Z

    if-eqz v0, :cond_7

    iget-object v0, p0, Lu/w;->a:Lu/a;

    iget-object v1, p2, Lu/o;->j:Ljava/lang/Object;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_7

    const/4 v1, 0x0

    cmpg-float v1, p1, v1

    const/4 v2, 0x1

    if-gez v1, :cond_0

    move v1, v2

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    iget-object v3, p2, Lu/o;->j:Ljava/lang/Object;

    if-eqz v1, :cond_1

    invoke-static {v3}, Lr2/l;->N(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lu/p;

    iget v4, v4, Lu/p;->a:I

    add-int/2addr v4, v2

    :goto_1
    move v7, v4

    goto :goto_2

    :cond_1
    invoke-static {v3}, Lr2/l;->H(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lu/p;

    iget v4, v4, Lu/p;->a:I

    sub-int/2addr v4, v2

    goto :goto_1

    :goto_2
    if-ltz v7, :cond_7

    iget v2, p2, Lu/o;->m:I

    if-ge v7, v2, :cond_7

    iget v2, v0, Lu/a;->b:I

    if-eq v7, v2, :cond_5

    iget-boolean v2, v0, Lu/a;->d:Z

    if-eq v2, v1, :cond_2

    iget-object v2, v0, Lu/a;->c:Lv/D;

    if-eqz v2, :cond_2

    invoke-interface {v2}, Lv/D;->cancel()V

    :cond_2
    iput-boolean v1, v0, Lu/a;->d:Z

    iput v7, v0, Lu/a;->b:I

    iget-object v2, p0, Lu/w;->q:Lu/e;

    iget-object v2, v2, Lu/e;->a:Lu/w;

    invoke-static {}, LT/u;->c()LT/i;

    move-result-object v4

    if-eqz v4, :cond_3

    invoke-virtual {v4}, LT/i;->f()LD2/c;

    move-result-object v5

    goto :goto_3

    :cond_3
    const/4 v5, 0x0

    :goto_3
    invoke-static {v4}, LT/u;->d(LT/i;)LT/i;

    move-result-object v6

    :try_start_0
    iget-object v8, v2, Lu/w;->f:LJ/j0;

    invoke-virtual {v8}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lu/o;

    iget-wide v8, v8, Lu/o;->i:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v4, v6, v5}, LT/u;->f(LT/i;LT/i;LD2/c;)V

    iget-object v2, v2, Lu/w;->p:Lv/E;

    iget-object v4, v2, Lv/E;->c:LI0/h;

    if-eqz v4, :cond_4

    new-instance v11, Lv/P;

    iget-object v10, v2, Lv/E;->b:Lv/Q;

    move-object v5, v11

    move-object v6, v4

    invoke-direct/range {v5 .. v10}, Lv/P;-><init>(LI0/h;IJLv/Q;)V

    iget-object v2, v4, LI0/h;->g:Ljava/lang/Object;

    check-cast v2, Lv/S;

    invoke-interface {v2, v11}, Lv/S;->e(Lv/P;)V

    goto :goto_4

    :cond_4
    sget-object v11, Lv/g;->d:Lv/g;

    :goto_4
    iput-object v11, v0, Lu/a;->c:Lv/D;

    goto :goto_5

    :catchall_0
    move-exception p1

    invoke-static {v4, v6, v5}, LT/u;->f(LT/i;LT/i;LD2/c;)V

    throw p1

    :cond_5
    :goto_5
    if-eqz v1, :cond_6

    invoke-static {v3}, Lr2/l;->N(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lu/p;

    iget v2, v1, Lu/p;->m:I

    iget v1, v1, Lu/p;->n:I

    add-int/2addr v2, v1

    iget v1, p2, Lu/o;->p:I

    add-int/2addr v2, v1

    iget p2, p2, Lu/o;->l:I

    sub-int/2addr v2, p2

    int-to-float p2, v2

    neg-float p1, p1

    cmpg-float p1, p2, p1

    if-gez p1, :cond_7

    iget-object p1, v0, Lu/a;->c:Lv/D;

    if-eqz p1, :cond_7

    invoke-interface {p1}, Lv/D;->a()V

    goto :goto_6

    :cond_6
    invoke-static {v3}, Lr2/l;->H(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lu/p;

    iget v1, v1, Lu/p;->m:I

    iget p2, p2, Lu/o;->k:I

    sub-int/2addr p2, v1

    int-to-float p2, p2

    cmpg-float p1, p2, p1

    if-gez p1, :cond_7

    iget-object p1, v0, Lu/a;->c:Lv/D;

    if-eqz p1, :cond_7

    invoke-interface {p1}, Lv/D;->a()V

    :cond_7
    :goto_6
    return-void
.end method

.method public final i(II)V
    .locals 2

    iget-object v0, p0, Lu/w;->d:LF/F;

    iget-object v1, v0, LF/F;->b:Ljava/lang/Object;

    check-cast v1, LJ/g0;

    invoke-virtual {v1}, LJ/g0;->f()I

    move-result v1

    if-ne v1, p1, :cond_0

    iget-object v1, v0, LF/F;->c:Ljava/lang/Object;

    check-cast v1, LJ/g0;

    invoke-virtual {v1}, LJ/g0;->f()I

    move-result v1

    if-eq v1, p2, :cond_1

    :cond_0
    iget-object v1, p0, Lu/w;->n:Landroidx/compose/foundation/lazy/layout/a;

    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/layout/a;->c()V

    :cond_1
    invoke-virtual {v0, p1, p2}, LF/F;->i(II)V

    const/4 p1, 0x0

    iput-object p1, v0, LF/F;->d:Ljava/lang/Object;

    iget-object p1, p0, Lu/w;->k:Lu0/D;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Lu0/D;->k()V

    :cond_2
    return-void
.end method
