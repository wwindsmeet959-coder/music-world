.class public final Lr/l;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:LE2/t;

.field public e:Lo/m;

.field public f:I

.field public final synthetic g:F

.field public final synthetic h:Lr/m;

.field public final synthetic i:Lr/r0;


# direct methods
.method public constructor <init>(FLr/m;Lr/r0;Lu2/d;)V
    .locals 0

    iput p1, p0, Lr/l;->g:F

    iput-object p2, p0, Lr/l;->h:Lr/m;

    iput-object p3, p0, Lr/l;->i:Lr/r0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance p1, Lr/l;

    iget-object v0, p0, Lr/l;->i:Lr/r0;

    iget v1, p0, Lr/l;->g:F

    iget-object v2, p0, Lr/l;->h:Lr/m;

    invoke-direct {p1, v1, v2, v0, p2}, Lr/l;-><init>(FLr/m;Lr/r0;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lr/l;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lr/l;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr/l;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lr/l;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, Lr/l;->e:Lo/m;

    iget-object v1, p0, Lr/l;->d:LE2/t;

    :try_start_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1

    goto/16 :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget p1, p0, Lr/l;->g:F

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    const/high16 v3, 0x3f800000    # 1.0f

    cmpl-float v1, v1, v3

    if-lez v1, :cond_4

    new-instance v1, LE2/t;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput p1, v1, LE2/t;->d:F

    new-instance v4, LE2/t;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    const/16 v3, 0x1c

    invoke-static {p1, v3}, Lo/e;->b(FI)Lo/m;

    move-result-object p1

    :try_start_1
    iget-object v7, p0, Lr/l;->h:Lr/m;

    iget-object v9, v7, Lr/m;->a:Lo/w;

    new-instance v10, Lo/a;

    iget-object v5, p0, Lr/l;->i:Lr/r0;

    const/4 v8, 0x2

    move-object v3, v10

    move-object v6, v1

    invoke-direct/range {v3 .. v8}, Lo/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput-object v1, p0, Lr/l;->d:LE2/t;

    iput-object p1, p0, Lr/l;->e:Lo/m;

    iput v2, p0, Lr/l;->f:I

    iget-object v2, p1, Lo/m;->e:LJ/j0;

    invoke-virtual {v2}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v2

    iget-object v3, p1, Lo/m;->f:Lo/r;

    new-instance v6, Lo/v;

    sget-object v4, Lo/o0;->a:Lo/n0;

    invoke-direct {v6, v9, v4, v2, v3}, Lo/v;-><init>(Lo/w;Lo/n0;Ljava/lang/Object;Lo/r;)V

    const-wide/high16 v7, -0x8000000000000000L

    move-object v5, p1

    move-object v9, v10

    move-object v10, p0

    invoke-static/range {v5 .. v10}, Lo/e;->c(Lo/m;Lo/i;JLD2/c;Lu2/d;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v0, :cond_2

    goto :goto_0

    :cond_2
    sget-object v2, Lq2/y;->a:Lq2/y;
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    :goto_0
    if-ne v2, v0, :cond_3

    return-object v0

    :catch_0
    move-object v0, p1

    :catch_1
    iget-object p1, v0, Lo/m;->d:Lo/n0;

    iget-object p1, p1, Lo/n0;->b:LD2/c;

    iget-object v0, v0, Lo/m;->f:Lo/r;

    invoke-interface {p1, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    iput p1, v1, LE2/t;->d:F

    :cond_3
    :goto_1
    iget p1, v1, LE2/t;->d:F

    :cond_4
    new-instance v0, Ljava/lang/Float;

    invoke-direct {v0, p1}, Ljava/lang/Float;-><init>(F)V

    return-object v0
.end method
