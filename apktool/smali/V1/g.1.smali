.class public final synthetic LV1/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LV1/j4;

.field public final synthetic f:LV1/S2;

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(LV1/j4;LV1/S2;II)V
    .locals 0

    iput p4, p0, LV1/g;->d:I

    iput-object p1, p0, LV1/g;->e:LV1/j4;

    iput-object p2, p0, LV1/g;->f:LV1/S2;

    iput p3, p0, LV1/g;->g:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LV1/g;->d:I

    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    packed-switch v0, :pswitch_data_0

    iget p2, p0, LV1/g;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/g;->e:LV1/j4;

    iget-object v1, p0, LV1/g;->f:LV1/S2;

    invoke-static {v0, v1, p1, p2}, LV1/g4;->f(LV1/j4;LV1/S2;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    iget p2, p0, LV1/g;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/g;->e:LV1/j4;

    iget-object v1, p0, LV1/g;->f:LV1/S2;

    invoke-static {v0, v1, p1, p2}, Lp3/l;->l(LV1/j4;LV1/S2;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    iget p2, p0, LV1/g;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/g;->e:LV1/j4;

    iget-object v1, p0, LV1/g;->f:LV1/S2;

    invoke-static {v0, v1, p1, p2}, Lm0/d;->j(LV1/j4;LV1/S2;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    iget p2, p0, LV1/g;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/g;->e:LV1/j4;

    iget-object v1, p0, LV1/g;->f:LV1/S2;

    invoke-static {v0, v1, p1, p2}, Lm0/d;->j(LV1/j4;LV1/S2;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_3
    iget p2, p0, LV1/g;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/g;->e:LV1/j4;

    iget-object v1, p0, LV1/g;->f:LV1/S2;

    invoke-static {v0, v1, p1, p2}, Lm0/d;->n(LV1/j4;LV1/S2;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_4
    iget p2, p0, LV1/g;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/g;->e:LV1/j4;

    iget-object v1, p0, LV1/g;->f:LV1/S2;

    invoke-static {v0, v1, p1, p2}, Landroid/support/v4/media/session/b;->q(LV1/j4;LV1/S2;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_5
    iget p2, p0, LV1/g;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/g;->e:LV1/j4;

    iget-object v1, p0, LV1/g;->f:LV1/S2;

    invoke-static {v0, v1, p1, p2}, Landroid/support/v4/media/session/b;->q(LV1/j4;LV1/S2;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_6
    iget p2, p0, LV1/g;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/g;->e:LV1/j4;

    iget-object v1, p0, LV1/g;->f:LV1/S2;

    invoke-static {v0, v1, p1, p2}, Landroid/support/v4/media/session/b;->i(LV1/j4;LV1/S2;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_7
    iget p2, p0, LV1/g;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/g;->e:LV1/j4;

    iget-object v1, p0, LV1/g;->f:LV1/S2;

    invoke-static {v0, v1, p1, p2}, Landroid/support/v4/media/session/b;->p(LV1/j4;LV1/S2;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_8
    iget p2, p0, LV1/g;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/g;->e:LV1/j4;

    iget-object v1, p0, LV1/g;->f:LV1/S2;

    invoke-static {v0, v1, p1, p2}, Landroid/support/v4/media/session/b;->q(LV1/j4;LV1/S2;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_9
    iget p2, p0, LV1/g;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/g;->e:LV1/j4;

    iget-object v1, p0, LV1/g;->f:LV1/S2;

    invoke-static {v0, v1, p1, p2}, Landroid/support/v4/media/session/b;->i(LV1/j4;LV1/S2;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_a
    iget p2, p0, LV1/g;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/g;->e:LV1/j4;

    iget-object v1, p0, LV1/g;->f:LV1/S2;

    invoke-static {v0, v1, p1, p2}, La/a;->I(LV1/j4;LV1/S2;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_b
    iget p2, p0, LV1/g;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/g;->e:LV1/j4;

    iget-object v1, p0, LV1/g;->f:LV1/S2;

    invoke-static {v0, v1, p1, p2}, La/a;->I(LV1/j4;LV1/S2;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_c
    iget p2, p0, LV1/g;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/g;->e:LV1/j4;

    iget-object v1, p0, LV1/g;->f:LV1/S2;

    invoke-static {v0, v1, p1, p2}, La/a;->H(LV1/j4;LV1/S2;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_d
    iget p2, p0, LV1/g;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/g;->e:LV1/j4;

    iget-object v1, p0, LV1/g;->f:LV1/S2;

    invoke-static {v0, v1, p1, p2}, La/a;->H(LV1/j4;LV1/S2;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_e
    iget p2, p0, LV1/g;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/g;->e:LV1/j4;

    iget-object v1, p0, LV1/g;->f:LV1/S2;

    invoke-static {v0, v1, p1, p2}, LV1/B1;->d(LV1/j4;LV1/S2;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_f
    iget p2, p0, LV1/g;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/g;->e:LV1/j4;

    iget-object v1, p0, LV1/g;->f:LV1/S2;

    invoke-static {v0, v1, p1, p2}, LV1/B1;->i(LV1/j4;LV1/S2;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_10
    iget p2, p0, LV1/g;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/g;->e:LV1/j4;

    iget-object v1, p0, LV1/g;->f:LV1/S2;

    invoke-static {v0, v1, p1, p2}, LV1/B1;->g(LV1/j4;LV1/S2;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_11
    iget p2, p0, LV1/g;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/g;->e:LV1/j4;

    iget-object v1, p0, LV1/g;->f:LV1/S2;

    invoke-static {v0, v1, p1, p2}, Landroid/support/v4/media/session/b;->h(LV1/j4;LV1/S2;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_12
    iget p2, p0, LV1/g;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/g;->e:LV1/j4;

    iget-object v1, p0, LV1/g;->f:LV1/S2;

    invoke-static {v0, v1, p1, p2}, Landroid/support/v4/media/session/b;->l(LV1/j4;LV1/S2;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_13
    iget p2, p0, LV1/g;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/g;->e:LV1/j4;

    iget-object v1, p0, LV1/g;->f:LV1/S2;

    invoke-static {v0, v1, p1, p2}, LV1/q;->b(LV1/j4;LV1/S2;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_14
    iget p2, p0, LV1/g;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, LV1/g;->e:LV1/j4;

    iget-object v1, p0, LV1/g;->f:LV1/S2;

    invoke-static {v0, v1, p1, p2}, LV1/q;->f(LV1/j4;LV1/S2;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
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
