.class public final LT2/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT2/g;


# instance fields
.field public final synthetic d:I

.field public final e:Ljava/lang/Object;

.field public final f:Ljava/lang/Object;

.field public final g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LE2/s;LT2/g;LD2/e;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LT2/d;->d:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LT2/d;->f:Ljava/lang/Object;

    iput-object p2, p0, LT2/d;->e:Ljava/lang/Object;

    check-cast p3, Lw2/i;

    iput-object p3, p0, LT2/d;->g:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LT2/g;Lu2/i;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LT2/d;->d:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p2, p0, LT2/d;->f:Ljava/lang/Object;

    .line 5
    invoke-static {p2}, LV2/a;->m(Lu2/i;)Ljava/lang/Object;

    move-result-object p2

    iput-object p2, p0, LT2/d;->g:Ljava/lang/Object;

    .line 6
    new-instance p2, LU2/A;

    const/4 v0, 0x0

    invoke-direct {p2, p1, v0}, LU2/A;-><init>(LT2/g;Lu2/d;)V

    iput-object p2, p0, LT2/d;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, LT2/d;->d:I

    iput-object p1, p0, LT2/d;->f:Ljava/lang/Object;

    iput-object p2, p0, LT2/d;->g:Ljava/lang/Object;

    iput-object p3, p0, LT2/d;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LT2/d;->d:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, LT2/d;->e:Ljava/lang/Object;

    check-cast p1, LJ/c0;

    invoke-interface {p1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LD2/e;

    iget-object p2, p0, LT2/d;->g:Ljava/lang/Object;

    check-cast p2, Lo/h0;

    invoke-virtual {p2}, Lo/h0;->c()Ljava/lang/Object;

    move-result-object v0

    iget-object p2, p2, Lo/h0;->d:LJ/j0;

    invoke-virtual {p2}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object p2

    invoke-interface {p1, v0, p2}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    iget-object p2, p0, LT2/d;->f:Ljava/lang/Object;

    check-cast p2, LJ/o0;

    invoke-virtual {p2, p1}, LJ/o0;->setValue(Ljava/lang/Object;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    iget-object v0, p0, LT2/d;->f:Ljava/lang/Object;

    check-cast v0, Lu2/i;

    iget-object v1, p0, LT2/d;->g:Ljava/lang/Object;

    iget-object v2, p0, LT2/d;->e:Ljava/lang/Object;

    check-cast v2, LU2/A;

    invoke-static {v0, p1, v1, v2, p2}, LU2/c;->a(Lu2/i;Ljava/lang/Object;Ljava/lang/Object;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    if-ne p1, p2, :cond_1

    goto :goto_1

    :cond_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    :goto_1
    return-object p1

    :pswitch_1
    instance-of v0, p2, LT2/m;

    if-eqz v0, :cond_2

    move-object v0, p2

    check-cast v0, LT2/m;

    iget v1, v0, LT2/m;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_2

    sub-int/2addr v1, v2

    iput v1, v0, LT2/m;->h:I

    goto :goto_2

    :cond_2
    new-instance v0, LT2/m;

    invoke-direct {v0, p0, p2}, LT2/m;-><init>(LT2/d;Lu2/d;)V

    :goto_2
    iget-object p2, v0, LT2/m;->f:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, LT2/m;->h:I

    sget-object v3, Lq2/y;->a:Lq2/y;

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-eqz v2, :cond_6

    if-eq v2, v6, :cond_5

    if-eq v2, v5, :cond_4

    if-ne v2, v4, :cond_3

    goto :goto_3

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    iget-object p1, v0, LT2/m;->e:Ljava/lang/Object;

    iget-object v2, v0, LT2/m;->d:LT2/d;

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_5

    :cond_5
    :goto_3
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_4

    :cond_6
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p2, p0, LT2/d;->f:Ljava/lang/Object;

    check-cast p2, LE2/s;

    iget-boolean p2, p2, LE2/s;->d:Z

    if-eqz p2, :cond_8

    iput v6, v0, LT2/m;->h:I

    iget-object p2, p0, LT2/d;->e:Ljava/lang/Object;

    check-cast p2, LT2/g;

    invoke-interface {p2, p1, v0}, LT2/g;->emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_7

    goto :goto_6

    :cond_7
    :goto_4
    move-object v1, v3

    goto :goto_6

    :cond_8
    iput-object p0, v0, LT2/m;->d:LT2/d;

    iput-object p1, v0, LT2/m;->e:Ljava/lang/Object;

    iput v5, v0, LT2/m;->h:I

    iget-object p2, p0, LT2/d;->g:Ljava/lang/Object;

    check-cast p2, Lw2/i;

    invoke-interface {p2, p1, v0}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_9

    goto :goto_6

    :cond_9
    move-object v2, p0

    :goto_5
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_7

    iget-object p2, v2, LT2/d;->f:Ljava/lang/Object;

    check-cast p2, LE2/s;

    iput-boolean v6, p2, LE2/s;->d:Z

    const/4 p2, 0x0

    iput-object p2, v0, LT2/m;->d:LT2/d;

    iput-object p2, v0, LT2/m;->e:Ljava/lang/Object;

    iput v4, v0, LT2/m;->h:I

    iget-object p2, v2, LT2/d;->e:Ljava/lang/Object;

    check-cast p2, LT2/g;

    invoke-interface {p2, p1, v0}, LT2/g;->emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_7

    :goto_6
    return-object v1

    :pswitch_2
    instance-of v0, p2, LT2/c;

    if-eqz v0, :cond_a

    move-object v0, p2

    check-cast v0, LT2/c;

    iget v1, v0, LT2/c;->f:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_a

    sub-int/2addr v1, v2

    iput v1, v0, LT2/c;->f:I

    goto :goto_7

    :cond_a
    new-instance v0, LT2/c;

    invoke-direct {v0, p0, p2}, LT2/c;-><init>(LT2/d;Lu2/d;)V

    :goto_7
    iget-object p2, v0, LT2/c;->d:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, LT2/c;->f:I

    sget-object v3, Lq2/y;->a:Lq2/y;

    const/4 v4, 0x1

    if-eqz v2, :cond_c

    if-ne v2, v4, :cond_b

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_8

    :cond_b
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_c
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p2, p0, LT2/d;->f:Ljava/lang/Object;

    check-cast p2, LT2/e;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p2, p0, LT2/d;->g:Ljava/lang/Object;

    check-cast p2, LE2/w;

    iget-object v2, p2, LE2/w;->d:Ljava/lang/Object;

    sget-object v5, LU2/c;->b:LV2/u;

    if-eq v2, v5, :cond_e

    invoke-static {v2, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_d

    goto :goto_9

    :cond_d
    :goto_8
    move-object v1, v3

    goto :goto_a

    :cond_e
    :goto_9
    iput-object p1, p2, LE2/w;->d:Ljava/lang/Object;

    iput v4, v0, LT2/c;->f:I

    iget-object p2, p0, LT2/d;->e:Ljava/lang/Object;

    check-cast p2, LT2/g;

    invoke-interface {p2, p1, v0}, LT2/g;->emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_d

    :goto_a
    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
