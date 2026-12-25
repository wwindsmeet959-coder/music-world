.class public final LV1/W1;
.super Lw2/h;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public e:I

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LJ/h0;


# direct methods
.method public constructor <init>(LJ/h0;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LV1/W1;->g:LJ/h0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/h;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, LV1/W1;

    iget-object v1, p0, LV1/W1;->g:LJ/h0;

    invoke-direct {v0, v1, p2}, LV1/W1;-><init>(LJ/h0;Lu2/d;)V

    iput-object p1, v0, LV1/W1;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lo0/A;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV1/W1;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV1/W1;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV1/W1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, Lv2/a;->d:Lv2/a;

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LV1/W1;->e:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v1, p0, LV1/W1;->f:Ljava/lang/Object;

    check-cast v1, Lo0/A;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, LV1/W1;->f:Ljava/lang/Object;

    check-cast p1, Lo0/A;

    move-object v1, p1

    :cond_2
    :goto_0
    sget-object p1, Lo0/j;->d:Lo0/j;

    iput-object v1, p0, LV1/W1;->f:Ljava/lang/Object;

    iput v2, p0, LV1/W1;->e:I

    invoke-virtual {v1, p1, p0}, Lo0/A;->c(Lo0/j;Lw2/a;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_1
    check-cast p1, Lo0/i;

    iget v3, p1, Lo0/i;->c:I

    invoke-static {v3, v2}, Lo0/q;->d(II)Z

    move-result v3

    if-nez v3, :cond_4

    iget p1, p1, Lo0/i;->c:I

    const/4 v3, 0x3

    invoke-static {p1, v3}, Lo0/q;->d(II)Z

    move-result p1

    if-eqz p1, :cond_2

    :cond_4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    iget-object p1, p0, LV1/W1;->g:LJ/h0;

    invoke-virtual {p1, v3, v4}, LJ/h0;->i(J)V

    goto :goto_0
.end method
