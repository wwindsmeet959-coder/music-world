.class public final LC/Q;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:I

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LC/Q;->e:I

    iput-object p3, p0, LC/Q;->h:Ljava/lang/Object;

    iput-object p4, p0, LC/Q;->f:Ljava/lang/Object;

    iput p1, p0, LC/Q;->g:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method

.method public constructor <init>(ILjava/lang/Object;Lu/i;)V
    .locals 1

    const/16 v0, 0x9

    iput v0, p0, LC/Q;->e:I

    .line 2
    iput-object p3, p0, LC/Q;->h:Ljava/lang/Object;

    iput p1, p0, LC/Q;->g:I

    iput-object p2, p0, LC/Q;->f:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method

.method public constructor <init>(LR/a;Ljava/lang/Object;I)V
    .locals 1

    const/4 v0, 0x4

    iput v0, p0, LC/Q;->e:I

    .line 3
    iput-object p1, p0, LC/Q;->f:Ljava/lang/Object;

    iput-object p2, p0, LC/Q;->h:Ljava/lang/Object;

    iput p3, p0, LC/Q;->g:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LC/Q;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p2, p0, LC/Q;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LC/Q;->h:Ljava/lang/Object;

    check-cast v0, LC/X;

    iget-object v1, p0, LC/Q;->f:Ljava/lang/Object;

    check-cast v1, LR/a;

    invoke-static {v0, v1, p1, p2}, Ly/X;->c(LC/X;LR/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p2, p0, LC/Q;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LC/Q;->h:Ljava/lang/Object;

    check-cast v0, LD0/g;

    iget-object v1, p0, LC/Q;->f:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    invoke-static {v0, v1, p1, p2}, Ly/h;->a(LD0/g;Ljava/util/List;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p2, p0, LC/Q;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LC/Q;->h:Ljava/lang/Object;

    check-cast v0, Lv0/t;

    iget-object v1, p0, LC/Q;->f:Ljava/lang/Object;

    check-cast v1, LR/a;

    invoke-static {v0, v1, p1, p2}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a(Lv0/t;LR/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    invoke-virtual {p1}, LJ/p;->C()Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, LJ/p;->Q()V

    goto :goto_1

    :cond_1
    :goto_0
    iget-object p2, p0, LC/Q;->h:Ljava/lang/Object;

    check-cast p2, Lu/i;

    iget-object v0, p0, LC/Q;->f:Ljava/lang/Object;

    const/4 v1, 0x0

    iget v2, p0, LC/Q;->g:I

    invoke-virtual {p2, v2, v0, p1, v1}, Lu/i;->a(ILjava/lang/Object;LJ/p;I)V

    :goto_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_3
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p2, p0, LC/Q;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LC/Q;->h:Ljava/lang/Object;

    check-cast v0, LV/q;

    iget-object v1, p0, LC/Q;->f:Ljava/lang/Object;

    check-cast v1, LD2/e;

    invoke-static {v0, v1, p1, p2}, Ls0/W;->b(LV/q;LD2/e;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_4
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p2, p0, LC/Q;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LC/Q;->h:Ljava/lang/Object;

    check-cast v0, Lq/i;

    iget-object v1, p0, LC/Q;->f:Ljava/lang/Object;

    check-cast v1, Lq/b;

    invoke-virtual {v0, v1, p1, p2}, Lq/i;->a(Lq/b;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_5
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p2, p0, LC/Q;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LC/Q;->h:Ljava/lang/Object;

    check-cast v0, LV/q;

    iget-object v1, p0, LC/Q;->f:Ljava/lang/Object;

    check-cast v1, LD2/c;

    invoke-static {v0, v1, p1, p2}, Le1/f;->a(LV/q;LD2/c;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_6
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p2, p0, LC/Q;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LC/Q;->h:Ljava/lang/Object;

    check-cast v0, Lo/h0;

    iget-object v1, p0, LC/Q;->f:Ljava/lang/Object;

    invoke-virtual {v0, v1, p1, p2}, Lo/h0;->a(Ljava/lang/Object;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_7
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p2, p0, LC/Q;->g:I

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    or-int/lit8 p2, p2, 0x1

    iget-object v0, p0, LC/Q;->f:Ljava/lang/Object;

    check-cast v0, LR/a;

    iget-object v1, p0, LC/Q;->h:Ljava/lang/Object;

    invoke-virtual {v0, v1, p1, p2}, LR/a;->d(Ljava/lang/Object;LJ/p;I)Ljava/lang/Object;

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_8
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p2, p0, LC/Q;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LC/Q;->f:Ljava/lang/Object;

    check-cast v0, LR/a;

    iget-object v1, p0, LC/Q;->h:Ljava/lang/Object;

    check-cast v1, LJ/q0;

    invoke-static {v1, v0, p1, p2}, LJ/d;->a(LJ/q0;LR/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_9
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget-object p2, p0, LC/Q;->h:Ljava/lang/Object;

    check-cast p2, [LJ/q0;

    array-length v0, p2

    invoke-static {p2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [LJ/q0;

    iget v0, p0, LC/Q;->g:I

    or-int/lit8 v0, v0, 0x1

    invoke-static {v0}, LJ/d;->Z(I)I

    move-result v0

    iget-object v1, p0, LC/Q;->f:Ljava/lang/Object;

    check-cast v1, LR/a;

    invoke-static {p2, v1, p1, v0}, LJ/d;->b([LJ/q0;LR/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_a
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p2, p0, LC/Q;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LC/Q;->f:Ljava/lang/Object;

    check-cast v0, LR/a;

    iget-object v1, p0, LC/Q;->h:Ljava/lang/Object;

    check-cast v1, LD0/J;

    invoke-static {v1, v0, p1, p2}, LG/M;->a(LD0/J;LR/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_b
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p2, p0, LC/Q;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LC/Q;->f:Ljava/lang/Object;

    check-cast v0, LR/a;

    iget-object v1, p0, LC/Q;->h:Ljava/lang/Object;

    check-cast v1, LV/q;

    invoke-static {v1, v0, p1, p2}, Lm0/d;->o(LV/q;LR/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
