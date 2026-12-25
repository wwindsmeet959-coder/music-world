.class public final Lr/R0;
.super Lw2/h;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public e:I

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LQ2/w;

.field public final synthetic h:LD2/c;

.field public final synthetic i:LD2/c;

.field public final synthetic j:LE2/w;

.field public final synthetic k:Lr/W;


# direct methods
.method public constructor <init>(LQ2/w;LD2/c;LD2/c;LE2/w;Lr/W;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lr/R0;->g:LQ2/w;

    iput-object p2, p0, Lr/R0;->h:LD2/c;

    iput-object p3, p0, Lr/R0;->i:LD2/c;

    iput-object p4, p0, Lr/R0;->j:LE2/w;

    iput-object p5, p0, Lr/R0;->k:Lr/W;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, Lw2/h;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 8

    new-instance v7, Lr/R0;

    iget-object v4, p0, Lr/R0;->j:LE2/w;

    iget-object v5, p0, Lr/R0;->k:Lr/W;

    iget-object v1, p0, Lr/R0;->g:LQ2/w;

    iget-object v2, p0, Lr/R0;->h:LD2/c;

    iget-object v3, p0, Lr/R0;->i:LD2/c;

    move-object v0, v7

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, Lr/R0;-><init>(LQ2/w;LD2/c;LD2/c;LE2/w;Lr/W;Lu2/d;)V

    iput-object p1, v7, Lr/R0;->f:Ljava/lang/Object;

    return-object v7
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lo0/A;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lr/R0;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lr/R0;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr/R0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lr/R0;->e:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lr/R0;->f:Ljava/lang/Object;

    check-cast p1, Lo0/A;

    iput v2, p0, Lr/R0;->e:I

    sget-object v1, Lo0/j;->e:Lo0/j;

    invoke-static {p1, v1, p0}, Lr/V0;->e(Lo0/A;Lo0/j;Lw2/a;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    check-cast p1, Lo0/s;

    sget-object v0, Lq2/y;->a:Lq2/y;

    iget-object v1, p0, Lr/R0;->k:Lr/W;

    iget-object v2, p0, Lr/R0;->g:LQ2/w;

    const/4 v3, 0x3

    const/4 v4, 0x0

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Lo0/s;->a()V

    new-instance v5, Lr/P0;

    invoke-direct {v5, v1, v4}, Lr/P0;-><init>(Lr/W;Lu2/d;)V

    invoke-static {v2, v4, v4, v5, v3}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    new-instance v1, Lb0/c;

    iget-wide v2, p1, Lo0/s;->c:J

    invoke-direct {v1, v2, v3}, Lb0/c;-><init>(J)V

    iget-object p1, p0, Lr/R0;->h:LD2/c;

    invoke-interface {p1, v1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_3
    new-instance p1, Lr/Q0;

    invoke-direct {p1, v1, v4}, Lr/Q0;-><init>(Lr/W;Lu2/d;)V

    invoke-static {v2, v4, v4, p1, v3}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    iget-object p1, p0, Lr/R0;->i:LD2/c;

    if-eqz p1, :cond_4

    iget-object v1, p0, Lr/R0;->j:LE2/w;

    iget-object v1, v1, LE2/w;->d:Ljava/lang/Object;

    check-cast v1, Lo0/s;

    iget-wide v1, v1, Lo0/s;->c:J

    new-instance v3, Lb0/c;

    invoke-direct {v3, v1, v2}, Lb0/c;-><init>(J)V

    invoke-interface {p1, v3}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_4
    move-object v0, v4

    :goto_1
    return-object v0
.end method
