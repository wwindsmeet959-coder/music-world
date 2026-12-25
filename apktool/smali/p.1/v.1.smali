.class public final Lp/v;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:I

.field public e:I

.field public synthetic f:Lr/W;

.field public synthetic g:J

.field public final synthetic h:Lp/j;


# direct methods
.method public synthetic constructor <init>(Lp/j;Lu2/d;I)V
    .locals 0

    iput p3, p0, Lp/v;->d:I

    iput-object p1, p0, Lp/v;->h:Lp/j;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, Lp/v;->d:I

    check-cast p1, Lr/W;

    check-cast p2, Lb0/c;

    packed-switch v0, :pswitch_data_0

    iget-wide v0, p2, Lb0/c;->a:J

    check-cast p3, Lu2/d;

    new-instance p2, Lp/v;

    iget-object v2, p0, Lp/v;->h:Lp/j;

    check-cast v2, Lp/A;

    const/4 v3, 0x1

    invoke-direct {p2, v2, p3, v3}, Lp/v;-><init>(Lp/j;Lu2/d;I)V

    iput-object p1, p2, Lp/v;->f:Lr/W;

    iput-wide v0, p2, Lp/v;->g:J

    sget-object p1, Lq2/y;->a:Lq2/y;

    invoke-virtual {p2, p1}, Lp/v;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_0
    iget-wide v0, p2, Lb0/c;->a:J

    check-cast p3, Lu2/d;

    new-instance p2, Lp/v;

    iget-object v2, p0, Lp/v;->h:Lp/j;

    check-cast v2, Lp/w;

    const/4 v3, 0x0

    invoke-direct {p2, v2, p3, v3}, Lp/v;-><init>(Lp/j;Lu2/d;I)V

    iput-object p1, p2, Lp/v;->f:Lr/W;

    iput-wide v0, p2, Lp/v;->g:J

    sget-object p1, Lq2/y;->a:Lq2/y;

    invoke-virtual {p2, p1}, Lp/v;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    iget v0, p0, Lp/v;->d:I

    packed-switch v0, :pswitch_data_0

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lp/v;->e:I

    sget-object v2, Lq2/y;->a:Lq2/y;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object v4, p0, Lp/v;->f:Lr/W;

    iget-wide v5, p0, Lp/v;->g:J

    iget-object p1, p0, Lp/v;->h:Lp/j;

    move-object v8, p1

    check-cast v8, Lp/A;

    iget-boolean p1, v8, Lp/j;->w:Z

    if-eqz p1, :cond_3

    iput v3, p0, Lp/v;->e:I

    iget-object v7, v8, Lp/j;->s:Ls/i;

    if-eqz v7, :cond_2

    new-instance p1, Lp/d;

    const/4 v9, 0x0

    move-object v3, p1

    invoke-direct/range {v3 .. v9}, Lp/d;-><init>(Lr/W;JLs/i;Lp/j;Lu2/d;)V

    invoke-static {p1, p0}, LQ2/y;->e(LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    goto :goto_0

    :cond_2
    move-object p1, v2

    :goto_0
    if-ne p1, v0, :cond_3

    goto :goto_2

    :cond_3
    :goto_1
    move-object v0, v2

    :goto_2
    return-object v0

    :pswitch_0
    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lp/v;->e:I

    sget-object v2, Lq2/y;->a:Lq2/y;

    const/4 v3, 0x1

    if-eqz v1, :cond_5

    if-ne v1, v3, :cond_4

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_4

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object v4, p0, Lp/v;->f:Lr/W;

    iget-wide v5, p0, Lp/v;->g:J

    iget-object p1, p0, Lp/v;->h:Lp/j;

    move-object v8, p1

    check-cast v8, Lp/w;

    iget-boolean p1, v8, Lp/j;->w:Z

    if-eqz p1, :cond_7

    iput v3, p0, Lp/v;->e:I

    iget-object v7, v8, Lp/j;->s:Ls/i;

    if-eqz v7, :cond_6

    new-instance p1, Lp/d;

    const/4 v9, 0x0

    move-object v3, p1

    invoke-direct/range {v3 .. v9}, Lp/d;-><init>(Lr/W;JLs/i;Lp/j;Lu2/d;)V

    invoke-static {p1, p0}, LQ2/y;->e(LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    goto :goto_3

    :cond_6
    move-object p1, v2

    :goto_3
    if-ne p1, v0, :cond_7

    goto :goto_5

    :cond_7
    :goto_4
    move-object v0, v2

    :goto_5
    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
