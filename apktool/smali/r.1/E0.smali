.class public final Lr/E0;
.super Lw2/h;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public e:I

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LQ2/w;

.field public final synthetic h:Lw2/i;

.field public final synthetic i:LE2/m;

.field public final synthetic j:Lr/W;


# direct methods
.method public constructor <init>(LQ2/w;LD2/f;LD2/c;Lr/W;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lr/E0;->g:LQ2/w;

    check-cast p2, Lw2/i;

    iput-object p2, p0, Lr/E0;->h:Lw2/i;

    check-cast p3, LE2/m;

    iput-object p3, p0, Lr/E0;->i:LE2/m;

    iput-object p4, p0, Lr/E0;->j:Lr/W;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lw2/h;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 7

    new-instance v6, Lr/E0;

    iget-object v3, p0, Lr/E0;->i:LE2/m;

    iget-object v4, p0, Lr/E0;->j:Lr/W;

    iget-object v2, p0, Lr/E0;->h:Lw2/i;

    iget-object v1, p0, Lr/E0;->g:LQ2/w;

    move-object v0, v6

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lr/E0;-><init>(LQ2/w;LD2/f;LD2/c;Lr/W;Lu2/d;)V

    iput-object p1, v6, Lr/E0;->f:Ljava/lang/Object;

    return-object v6
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lo0/A;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lr/E0;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lr/E0;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr/E0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lr/E0;->e:I

    iget-object v2, p0, Lr/E0;->j:Lr/W;

    iget-object v3, p0, Lr/E0;->g:LQ2/w;

    const/4 v4, 0x3

    const/4 v5, 0x0

    const/4 v6, 0x2

    const/4 v7, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v7, :cond_1

    if-ne v1, v6, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Lr/E0;->f:Ljava/lang/Object;

    check-cast v1, Lo0/A;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lr/E0;->f:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lo0/A;

    new-instance p1, Lr/A0;

    invoke-direct {p1, v2, v5}, Lr/A0;-><init>(Lr/W;Lu2/d;)V

    invoke-static {v3, v5, v5, p1, v4}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    iput-object v1, p0, Lr/E0;->f:Ljava/lang/Object;

    iput v7, p0, Lr/E0;->e:I

    invoke-static {v1, p0, v4}, Lr/V0;->c(Lo0/A;Lw2/h;I)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    check-cast p1, Lo0/s;

    invoke-virtual {p1}, Lo0/s;->a()V

    sget-object v7, Lr/V0;->a:Lr/O;

    iget-object v8, p0, Lr/E0;->h:Lw2/i;

    if-eq v8, v7, :cond_4

    new-instance v7, Lr/B0;

    invoke-direct {v7, v8, v2, p1, v5}, Lr/B0;-><init>(LD2/f;Lr/W;Lo0/s;Lu2/d;)V

    invoke-static {v3, v5, v5, v7, v4}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    :cond_4
    iput-object v5, p0, Lr/E0;->f:Ljava/lang/Object;

    iput v6, p0, Lr/E0;->e:I

    sget-object p1, Lo0/j;->e:Lo0/j;

    invoke-static {v1, p1, p0}, Lr/V0;->e(Lo0/A;Lo0/j;Lw2/a;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    return-object v0

    :cond_5
    :goto_1
    check-cast p1, Lo0/s;

    if-nez p1, :cond_6

    new-instance p1, Lr/C0;

    invoke-direct {p1, v2, v5}, Lr/C0;-><init>(Lr/W;Lu2/d;)V

    invoke-static {v3, v5, v5, p1, v4}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    goto :goto_2

    :cond_6
    invoke-virtual {p1}, Lo0/s;->a()V

    new-instance v0, Lr/D0;

    invoke-direct {v0, v2, v5}, Lr/D0;-><init>(Lr/W;Lu2/d;)V

    invoke-static {v3, v5, v5, v0, v4}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    iget-object v0, p0, Lr/E0;->i:LE2/m;

    new-instance v1, Lb0/c;

    iget-wide v2, p1, Lo0/s;->c:J

    invoke-direct {v1, v2, v3}, Lb0/c;-><init>(J)V

    invoke-interface {v0, v1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_2
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
